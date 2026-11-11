package com.lcy.spatiallearning.content

import kotlinx.serialization.json.*

internal class Fields(val value: JsonObject,val path: String,allowed: Set<String>) {
    init { if(value.keys.any { it !in allowed }) bad("Unknown fields: ${value.keys-allowed}") }
    fun bad(message: String): Nothing = throw ContentException(path,message)
    fun node(key: String): JsonElement = value[key] ?: bad("Missing $key")
    fun text(key: String): String = node(key).let { if(it is JsonPrimitive && it.isString) it.content else bad("$key must be text") }
    fun optionalText(key: String): String? = if(key in value) text(key) else null
    fun number(key: String): Double = number(node(key),"$path.$key")
    fun integer(key: String): Int = node(key).let { if(it is JsonPrimitive && !it.isString) it.intOrNull ?: bad("$key must be integer") else bad("$key must be integer") }
    fun bool(key: String): Boolean = boolean(node(key),"$path.$key")
    fun array(key: String): JsonArray = node(key) as? JsonArray ?: bad("$key must be an array")
}
internal fun fields(node: JsonElement,path: String,vararg allowed: String) = Fields(node as? JsonObject ?: throw ContentException(path,"Expected object"),path,allowed.toSet())
internal fun number(node: JsonElement,path: String): Double {
    val n=if(node is JsonPrimitive && !node.isString) node.doubleOrNull else null
    if(n==null || !n.isFinite()) throw ContentException(path,"Expected finite number")
    return n
}
internal fun boolean(node: JsonElement,path: String): Boolean =
    (node as? JsonPrimitive)?.takeUnless { it.isString }?.booleanOrNull ?: throw ContentException(path,"Expected boolean")
internal inline fun <reified T: Enum<T>> enumValue(value: String,path: String): T = enumValues<T>().firstOrNull { it.name==value } ?: throw ContentException(path,"Unknown type $value")
internal fun parse(text: String,path: String): JsonElement {
    if(text.length>1_048_576) throw ContentException(path,"Document exceeds 1 MiB")
    return try { Json.parseToJsonElement(text) } catch(e: Exception) { throw ContentException(path,"Malformed JSON: ${e.message}") }
}
