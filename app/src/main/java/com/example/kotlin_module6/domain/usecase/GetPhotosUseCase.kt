package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.PhotoRepository

class GetPhotosUseCase(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke() = repository.getPhotos()
}