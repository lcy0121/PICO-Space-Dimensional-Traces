package com.lcy.spatiallearning.data

import android.util.AtomicFile
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException

/** Android-private single-file transaction. AtomicFile syncs before rename; verify before acknowledgement. */
class AndroidProgressStorage(private val file: File): ProgressStorage {
    private val atomic=AtomicFile(file)
    override fun read(): ByteArray? = try {
        atomic.openRead().use { input ->
            val bytes=input.readNBytes(1_048_577)
            if(bytes.size>1_048_576) throw IOException("Oversized save preserved without overwrite")
            bytes
        }
    } catch(e: FileNotFoundException) {
        if(file.exists() || File(file.path+".bak").exists()) throw e else null
    }
    override fun write(bytes: ByteArray) { writeAtomic(atomic,bytes) }
    override fun backup(bytes: ByteArray) { writeAtomic(AtomicFile(File(file.path+".recovery")),bytes) }
    private fun writeAtomic(target: AtomicFile,bytes: ByteArray) {
        val output=target.startWrite()
        try {
            output.write(bytes)
            target.finishWrite(output)
            if(!target.openRead().use { it.readBytes() }.contentEquals(bytes)) throw IOException("Atomic write verification failed")
        } catch(e: Throwable) { target.failWrite(output);throw e }
    }
}
