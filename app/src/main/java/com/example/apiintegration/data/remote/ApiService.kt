package com.example.apiintegration.data.remote

import com.example.apiintegration.data.model.Post
import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<Post>
}