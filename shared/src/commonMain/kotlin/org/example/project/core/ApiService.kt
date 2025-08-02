package org.example.project.core

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


class ApiService {
     val httpClient = HttpClient()
     {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    suspend inline fun <reified T> get(endPoint :String):T{
        val response = httpClient.get("https://randomuser.me/"+endPoint)
        return response.body()
    }
}