package com.example.webapp

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val apiService = RetrofitInstance.apiService

    val postsLiveData = mutableStateOf<List<Post>>(emptyList())

    fun fetchPosts() {
        viewModelScope.launch {
            try {
                val response = apiService.getPosts()
                if (response.isNotEmpty()) {
                    postsLiveData.value = response
                }
            } catch (e: Exception) {
                Log.e("MainViewModel", "Error fetching posts: ${e.message}", e)
            }
        }
    }
}