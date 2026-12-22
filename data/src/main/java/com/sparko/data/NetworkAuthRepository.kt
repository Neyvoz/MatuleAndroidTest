package com.sparko.data

import com.sparko.matule.domain.AuthRepository
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Session
import com.sparko.network.AuthApi
import com.sparko.network.CredentialsDto
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

class NetworkAuthRepository(private val api: AuthApi) : AuthRepository {

    override suspend fun signUp(email: String, password: String): DataResult<Unit> = try {
        api.signUp(CredentialsDto(email, password))
        DataResult.Success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(ErrorType.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(e.response()?.errorBody().toAuthErrorType(e.code()))
    } catch (e: Exception) {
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
}