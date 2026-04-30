package com.example.apiintegration.data.repository

import com.example.apiintegration.data.model.Post
import com.example.apiintegration.data.remote.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): List<Post> {
        return RetrofitInstance.api.getPosts()
    }
}