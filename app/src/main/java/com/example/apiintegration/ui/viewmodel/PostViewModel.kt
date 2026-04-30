package com.example.apiintegration.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiintegration.data.model.Post
import com.example.apiintegration.data.repository.PostRepository
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class PostViewModel : ViewModel() {

    private val repository = PostRepository()

    var postList by mutableStateOf<List<Post>>(emptyList())
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf("")

    fun fetchPosts() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = ""

            try {
                postList = repository.getPosts()
            } catch (e: IOException) {
                errorMessage = "No Internet Connection"
            } catch (e: HttpException) {
                errorMessage = "Server Error"
            } catch (e: Exception) {
                errorMessage = "Unexpected Error"
            } finally {
                isLoading = false
            }
        }
    }
}