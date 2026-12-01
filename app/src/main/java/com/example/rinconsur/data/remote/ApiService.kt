
package com.example.rinconsur.data.remote

import com.example.rinconsur.model.Post
import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun obtenerPosts(): List<Post>
}
