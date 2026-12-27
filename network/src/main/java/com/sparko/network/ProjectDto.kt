package com.sparko.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

@Serializable
data class ProjectDto(
    val id: Long? = null,
    val name: String,
    val type: String,
    @SerialName("start_date") val startDate: String,
    @SerialName("end_date") val endDate: String,
    val assignee: String,
    val source: String,
    val category: String,
    val email: String,
    @SerialName("photo_uri") val photoUri: String? = null,
)

interface ProjectApi {
    @POST("projects")
    suspend fun createProject(@Body project: ProjectDto, @Header("Prefer") prefer: String)

    @GET("projects")
    suspend fun getProjects(): List<ProjectDto>
}