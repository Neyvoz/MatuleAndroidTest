package com.sparko.data

import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Project
import com.sparko.matule.domain.ProjectRepository
import com.sparko.network.ProjectApi
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class NetworkProjectRepository(private val api: ProjectApi) : ProjectRepository {
    override suspend fun createProject(project: Project): DataResult<Unit> {
        return try {
            api.createProject(project.toDto(), PREFER_RETURN_MINIMAL)
            DataResult.Success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            DataResult.Error(ErrorType.NETWORK)
        } catch (e: HttpException) {
            val type = if (e.code() == 401 || e.code() == 403) {
                ErrorType.UNAUTHORIZED
            } else {
                ErrorType.SERVER
            }
            DataResult.Error(type)
        } catch (e: Exception) {
            DataResult.Error(ErrorType.UNKNOWN)
        }
    }

    override suspend fun getProjects(): DataResult<List<Project>> = try {
        DataResult.Success(api.getProjects().map { it.toDomain() })
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(ErrorType.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(
            if (e.code() == 401 || e.code() == 403) ErrorType.UNAUTHORIZED else ErrorType.SERVER
        )
    } catch (e: Exception) {
        DataResult.Error(ErrorType.UNKNOWN)
    }

    companion object {
        const val PREFER_RETURN_MINIMAL = "return=minimal"
    }
}