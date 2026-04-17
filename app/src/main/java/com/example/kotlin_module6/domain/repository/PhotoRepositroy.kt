package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}