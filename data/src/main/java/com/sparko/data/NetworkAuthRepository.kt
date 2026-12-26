package com.sparko.data

import android.provider.ContactsContract
import com.sparko.matule.domain.AuthRepository
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Session
import com.sparko.matule.domain.UserProfile
import com.sparko.network.AuthApi
import com.sparko.network.CredentialsDto
import com.sparko.network.SignUpRequestDto
import kotlinx.atomicfu.traceFormatDefault
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.jsonPrimitive
import retrofit2.HttpException
import java.io.IOException

class NetworkAuthRepository(private val api: AuthApi) : AuthRepository {

    override suspend fun signUp(
        profile: UserProfile,
        password: String,
    ): DataResult<Unit> = try {
        api.signUp(
            SignUpRequestDto(
                email = profile.email,
                password = password,
                data = mapOf(
                    "first_name" to profile.firstName,
                    "middle_name" to profile.middleName,
                    "last_name" to profile.lastName,
                    "birth_date" to profile.birthDate,
                    "gender" to profile.gender,
                ),
            )
        )
        DataResult.Success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(ErrorType.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(e.response()?.errorBody().toAuthErrorType(e.code()))
    } catch (e: Exception) {
        android.util.Log.e("Register", "signUp failed", e)
        DataResult.Error(ErrorType.UNKNOWN)
    }

    override suspend fun signIn(email: String, password: String): DataResult<Session> = try {
        val dto = api.signIn("password", CredentialsDto(email, password))
        DataResult.Success(Session(dto.accessToken, dto.refreshToken, dto.expiresIn))
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(ErrorType.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(e.response()?.errorBody().toAuthErrorType(e.code()))
    } catch (e: Exception) {
        DataResult.Error(ErrorType.UNKNOWN)
    }

    override suspend fun getProfile(accessToken: String): DataResult<UserProfile> = try {
        val user = api.getUser("Bearer $accessToken")
        val meta = user.userMetadata.orEmpty()
        fun field(key: String) = meta[key]?.jsonPrimitive?.content.orEmpty()
        DataResult.Success(
            UserProfile(
                firstName = field("first_name"),
                middleName = field("middle_name"),
                lastName = field("last_name"),
                birthDate = field("birth_date"),
                gender = field("gender"),
                email = user.email.orEmpty(),
            )
        )
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(ErrorType.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(e.response()?.errorBody().toAuthErrorType(e.code()))
    } catch (e: Exception) {
        android.util.Log.e("Profile", "getProfile failed", e)
        DataResult.Error(ErrorType.UNKNOWN)
    }
}