package com.sparko.matule.domain

interface ProjectRepository {
    suspend fun createProject(project: Project): DataResult<Unit>

    suspend fun getProjects(): DataResult<List<Project>>
}