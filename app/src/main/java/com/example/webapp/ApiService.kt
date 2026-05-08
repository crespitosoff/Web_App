package com.example.webapp

import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getPosts(): List<Post>
}