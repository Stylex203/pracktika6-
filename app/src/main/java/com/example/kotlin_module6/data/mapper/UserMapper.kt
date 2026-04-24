package com.example.kotlin_module6.data.mapper

import com.example.kotlin_module6.data.dto.UserDto
import com.example.kotlin_module6.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        image = image
    )
}