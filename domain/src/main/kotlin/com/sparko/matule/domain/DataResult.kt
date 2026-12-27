package com.sparko.matule.domain


sealed interface DataResult<out T> {
    data class Success<T> (val data: T): DataResult<T>
    data class Error (val type: ErrorType): DataResult<Nothing>
}

enum class ErrorType {
    NETWORK,
    UNAUTHORIZED,
    SERVER,
    UNKNOWN,
    INVALID_CREDENTIALS,
    EMAIL_NOT_CONFIRMED,
    EMAIL_ALREADY_EXISTS,
}