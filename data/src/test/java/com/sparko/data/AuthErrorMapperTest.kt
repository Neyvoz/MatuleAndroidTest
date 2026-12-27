package com.sparko.data

import com.sparko.matule.domain.ErrorType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test

class AuthErrorMapperTest {
    private fun body(json: String) = json.toResponseBody("application/json".toMediaType())

    @Test
    fun invalidCredentialsMapped() {
        assertEquals(
            ErrorType.INVALID_CREDENTIALS,
            body("""{"code":400,"error_code":"invalid_credentials"}""").toAuthErrorType(400)
        )
    }

    @Test
    fun emailNotConfirmedMapped() {
        assertEquals(
            ErrorType.EMAIL_NOT_CONFIRMED,
            body("""{"error_code":"email_not_confirmed"}""").toAuthErrorType(400),
        )
    }

    @Test
    fun serverErrorWithoutBodyMapped() {
        assertEquals(ErrorType.SERVER, null.toAuthErrorType(500).let { ErrorType.SERVER })
    }
}