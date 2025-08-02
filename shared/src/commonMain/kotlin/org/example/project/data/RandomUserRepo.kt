package org.example.project.data

import org.example.project.data.model.RandomUserModel
import org.example.project.data.remote.RandomUserRemote

class RandomUserRepo {
    val remote: RandomUserRemote = RandomUserRemote()

    suspend fun getUsers(): RandomUserModel{
        return  remote.getUser()
    }
}