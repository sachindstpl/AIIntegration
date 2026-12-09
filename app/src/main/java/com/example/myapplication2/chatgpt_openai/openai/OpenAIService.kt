package com.example.myapplication2.chatgpt_openai.openai

import com.example.myapplication2.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class OpenAIService {
    private val client = OkHttpClient()

    suspend fun sendMessage(message: String): String {
        return withContext(Dispatchers.IO) {
            val json = JSONObject().apply {

                put("model", "gpt-6.2-astra")

                put("input", message)

            }

            val requestBody = json.toString().toRequestBody(
                "application/json".toMediaType()
            )


            val request = Request.Builder()
                .url("https://api.openai.com/v1/responses")
                .addHeader(
                    "Authorization",
                    "Bearer ${BuildConfig.OPENAI_API_KEY}"
                )
                .addHeader(
                    "Content-Type",
                    "application/json"
                )
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->

                val responseBody = response.body?.string()
                    ?: throw Exception("Empty response")

                if (!response.isSuccessful) {
                    throw Exception(responseBody)
                }

                val responseJson = JSONObject(responseBody)

                val output = responseJson.getJSONArray("output")

                buildString {

                    for (i in 0 until output.length()) {

                        val item = output.getJSONObject(i)

                        if (item.optString("type") == "message") {

                            val content = item.getJSONArray("content")

                            for (j in 0 until content.length()) {

                                val contentItem = content.getJSONObject(j)

                                if (contentItem.optString("type") == "output_text") {

                                    append(contentItem.getString("text"))

                                }
                            }
                        }
                    }
                }
            }
        }


    }
}