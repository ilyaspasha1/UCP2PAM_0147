package com.ilyas.ternakku

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith
import java.net.HttpURLConnection
import java.net.URL
import java.io.BufferedReader
import java.io.InputStreamReader

@RunWith(AndroidJUnit4::class)
class NetworkTest {
    @Test
    fun testNetworkConnection() {
        try {
            val url = URL("http://10.0.2.2:3000/health")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            val responseCode = connection.responseCode
            println("Response Code: $responseCode")
            val inputStream = connection.inputStream
            val reader = BufferedReader(InputStreamReader(inputStream))
            val response = reader.readText()
            println("Response: $response")
            reader.close()
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
