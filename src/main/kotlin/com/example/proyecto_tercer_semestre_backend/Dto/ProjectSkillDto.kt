package com.example.proyecto_tercer_semestre_backend.Dto

import java.math.BigDecimal
import java.time.LocalDate

data class ProjectDTO(
    val id: Long? = null,
    val title: String? = null,
    val estimate: BigDecimal? = null,
    val description: String? = null,
    val estimatedTime: LocalDate? = null,
    val workLevel: String? = null,
    val typeWork: String? = null,
    val skills: List<SkillDTO> = emptyList()
)

data class SkillDTO(
    val id: Long? = null,
    val projectId: Long? = null,
    val description: String? = null,
    val users: List<UsersDTO> = emptyList()
)

data class UsersDTO(
    val id: Long? = null,
    val fullname: String? = null,
    val email: String? = null,
    val contact: String? = null,
    val state: String? = null,
    val skillId: Long? = null
)