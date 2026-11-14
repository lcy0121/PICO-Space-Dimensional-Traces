package com.lcy.spatiallearning

import android.app.Activity
import android.app.Instrumentation
import android.os.Bundle
import android.util.AtomicFile
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import java.io.File

/** Real Android storage regression, confined to filesDir/p05-storage-probe. No production progress hooks. */
class P05StorageProbe : Instrumentation() {
    private lateinit var arguments: Bundle
    override fun onCreate(arguments: Bundle?) { super.onCreate(arguments);this.arguments=arguments ?: Bundle();start() }
    override fun onStart() {
        val result=Bundle()
        try {
            runBlocking { probe(arguments.getString("mode") ?: "verify") }
            result.putString("result","PASS:${arguments.getString("mode")}")
            finish(Activity.RESULT_OK,result)
        } catch(e: Throwable) {
            result.putString("result","FAIL:${e.stackTraceToString()}")
            finish(Activity.RESULT_CANCELED,result)
        }
    }
    private suspend fun probe(mode: String) {
        val directory=File(targetContext.filesDir,"p05-storage-probe").apply { mkdirs() }
        if(mode=="cleanup") { check(directory.deleteRecursively());return }
        val reducer=LearningReducer(ContentRepository { name->targetContext.assets.open("content/$name").bufferedReader().use { it.readText() } }.loadCatalog())
        val codec=ProgressCodec(reducer)
        val file=File(directory,"progress.json")
        fun storage()=AndroidProgressStorage(file)
        fun repository()=ProgressRepository(storage(),codec)
        val expected=File(directory,"expected.json")
        when(mode) {
            "seed" -> {
                directory.listFiles()!!.forEach { check(it.delete()) }
                val service=LearningService(reducer,repository());service.initialize()
                check(service.status.value is LearningStatus.Ready)
                service.dispatch(LearningAction.Enter(LessonId.MAPPING,"mapping.transfer"))
                service.dispatch(LearningAction.SetParameters(Parameters(amount=0.7,height=2.0)))
                service.dispatch(LearningAction.Configure(Settings(false,true)))
                service.dispatch(LearningAction.OpenArchiveClue("mapping.annotation_01"))
                service.dispatch(LearningAction.DiscoverClue("mapping.annotation_01",true))
                service.dispatch(LearningAction.Observe(30.0,20.0))
                expected.writeBytes(codec.encode(SavedProgress.from(service.state.value)))
                check(file.readBytes().contentEquals(expected.readBytes()))
            }
            "verify", "verify-interruption" -> {
                val restored=repository().load() as LoadResult.Restored
                val wanted=(codec.decode(expected.readBytes()) as DecodedProgress.Ready).progress
                check(restored.progress==wanted)
                val service=LearningService(reducer,repository());service.initialize()
                check(service.state.value.currentLesson==null && service.state.value.observation==ObservationState())
                service.dispatch(LearningAction.Continue())
                check(service.state.value.currentLesson==LessonId.MAPPING)
                check(service.state.value.lessons.getValue(LessonId.MAPPING).parameters.amount==0.7)
                check(!service.state.value.settings.audioEnabled && service.state.value.clues["mapping.annotation_01"]==true)
                expected.writeBytes(codec.encode(SavedProgress.from(service.state.value)))
                if(mode=="verify-interruption") check(!File(file.path+".new").exists())
            }
            "prepare-interruption" -> {
                check(repository().load() is LoadResult.Restored)
                // Intentionally leave the transaction unfinished, then the host force-stops this process.
                AtomicFile(file).startWrite().apply { write("{incomplete".toByteArray());flush();fd.sync();close() }
                check(File(file.path+".new").exists())
                check(file.readBytes().contentEquals(expected.readBytes()))
            }
            "abnormal" -> {
                val original=file.readBytes()
                try {
                    val corrupt=byteArrayOf(0,-1,4)
                    storage().write(corrupt)
                    val recovered=repository().load() as LoadResult.Recovered
                    check(recovered.notices.isNotEmpty())
                    check(File(file.path+".recovery").readBytes().contentEquals(corrupt))
                    check(file.readBytes().contentEquals(corrupt))
                    val future="{\"schemaVersion\":99,\"untouched\":true}".toByteArray()
                    storage().write(future)
                    check(repository().load()==LoadResult.UnsupportedVersion(99))
                    try { repository().save(SavedProgress.from(reducer.initial()));error("Future save overwritten") } catch(_:UnsupportedProgressVersion) { }
                    check(file.readBytes().contentEquals(future))
                    storage().write(original)
                    val service=LearningService(reducer,repository());service.initialize()
                    coroutineScope { (1..20).map { i->async(Dispatchers.Default) { service.dispatch(LearningAction.Configure(Settings(i%2==0,true))) } }.awaitAll() }
                    check((repository().load() as LoadResult.Restored).progress==SavedProgress.from(service.state.value))
                } finally { storage().write(original) }
            }
            else -> error("Unknown probe mode $mode")
        }
    }
}
