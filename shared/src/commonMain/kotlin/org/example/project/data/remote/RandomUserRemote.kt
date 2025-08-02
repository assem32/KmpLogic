package org.example.project.data.remote

import org.example.project.core.ApiService
import org.example.project.data.model.RandomUserModel

class RandomUserRemote {
    val api: ApiService = ApiService()

    suspend fun getUser(): RandomUserModel{
        val response = api.get<RandomUserModel>(endPoint = "api/")
        return response
    }

}