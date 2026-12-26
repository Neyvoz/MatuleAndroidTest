package com.sparko.data

import com.sparko.matule.domain.Project
import com.sparko.network.ProjectDto

fun Project.toDto(): ProjectDto = ProjectDto(
    name = name,
    type = type,
    startDate = startDate,
    endDate = endDate,
    assignee = assignee,
    source = source,
    category = category,
    email = email,
    photoUri = photoUri,
)
fun ProjectDto.toDomain(): Project = Project(
    id = System.currentTimeMillis(),
    name = name,
    type = type,
    startDate = startDate,
    endDate = endDate,
    assignee = assignee,
    source = source,
    category = category,
    email = email,
    photoUri = photoUri.orEmpty(),
)