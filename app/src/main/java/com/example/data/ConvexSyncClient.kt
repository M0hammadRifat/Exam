package com.example.data

import android.content.Context
import android.provider.Settings
import android.util.Log
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

object ConvexSyncClient {
    private const val CONVEX_URL = "https://festive-stoat-486.convex.cloud"
    private const val TAG = "ConvexSyncClient"
    private val executor = Executors.newSingleThreadExecutor()

    fun getDeviceId(context: Context): String {
        return Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            ?: "default_android_device"
    }

    fun pushStateAsync(context: Context, key: String, valueJson: String) {
        val deviceId = getDeviceId(context)
        executor.execute {
            try {
                val url = URL("$CONVEX_URL/api/mutation")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    setRequestProperty("Content-Type", "application/json")
                    connectTimeout = 8000
                    readTimeout = 8000
                    doOutput = true
                }

                val args = JSONObject().apply {
                    put("deviceId", deviceId)
                    put("key", key)
                    put("valueJson", valueJson)
                }
                val body = JSONObject().apply {
                    put("path", "sync:upsertState")
                    put("args", args)
                    put("format", "json")
                }

                OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                    writer.write(body.toString())
                    writer.flush()
                }

                val code = conn.responseCode
                if (code !in 200..299) {
                    Log.w(TAG, "Convex sync ($key) returned HTTP $code")
                }
                conn.disconnect()
            } catch (e: Exception) {
                Log.w(TAG, "Convex sync ($key) skipped/failed: ${e.message}")
            }
        }
    }
}
