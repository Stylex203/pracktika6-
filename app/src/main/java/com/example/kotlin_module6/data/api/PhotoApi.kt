package com.example.kotlin_module6.data.api

import com.example.kotlin_module6.data.model.PhotoDto
import retrofit2.http.GET

interface PhotoApi {

    @GET("v2/list")
    suspend fun getPhotos(): List<PhotoDto>
}