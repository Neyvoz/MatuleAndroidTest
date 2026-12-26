package com.sparko.matule.domain

data class UserProfile(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val birthDate: String,
    val gender: String,
    val email: String,
)