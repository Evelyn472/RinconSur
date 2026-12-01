package com.example.rinconsur.data.repository

import com.example.rinconsur.data.remote.RetrofitInstance
import com.example.rinconsur.model.Post

class PostRepository {

    suspend fun obtenerPosts(): List<Post> {
        return RetrofitInstance.api.obtenerPosts()
    }
}