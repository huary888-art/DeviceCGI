package com.huary.manager

import okio.ByteString.Companion.encode
import java.io.File
import java.nio.charset.Charset

object ConfigManager {
     const val path = "."
//        val path: String = System.getProperty("compose.application.resources.dir")


    private var map: HashMap<String, String>? = null


    private val file by lazy {
        val f =
            File("$path/config.ini")
        if (!f.exists())
            f.createNewFile()
        f
    }

    fun saveConfig(key: String, value: String) {
        map ?: readMap()
        map!![key] = value
        file.writer().use { os ->
            map!!.forEach {
                os.write("${it.key}==${it.value}\n")
            }
            os.flush()
        }
    }

    fun getConfig(key: String): String? {
        map ?: readMap()
        return map!![key]
    }

    private fun readMap() {
        map = HashMap()
        file.reader().forEachLine {
            val array = it.split("==")
            map!![array[0]] = array[1]
        }
    }

    fun getBooleanConfig(s: String): Boolean {
        return getBooleanConfig(s, false)
    }

    fun getBooleanConfig(s: String, default: Boolean): Boolean {
        val value = getConfig(s)
        return try {
            value?.toBoolean() ?: default
        } catch (e: Exception) {
            default
        }
    }


    fun getToken(username: String, password: String): String {
        val usernameAndPassword = "$username:$password"
        val encoded = usernameAndPassword.encode(Charset.defaultCharset()).base64()
        return "Basic $encoded"

    }
}