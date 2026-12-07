package com.example.proyecto_tercer_semestre_backend.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate
import java.time.OffsetDateTime

@Entity
@Table(name = "projects")
class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    var id: Long? = null

    @Column(nullable = false, length = 150)
    var title: String? = null

    @Column(nullable = false, precision = 12, scale = 2)
    var estimate: BigDecimal = BigDecimal.ZERO

    @Column(columnDefinition = "TEXT")
    var description: String? = null

    @Column(name = "estimated_time")
    var estimatedTime: LocalDate? = null

    @Column(name = "work_level", length = 50)
    var workLevel: String? = null

    @Column(name = "type_work", length = 50)
    var typeWork: String? = null

    @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
    var createdAt: OffsetDateTime? = null
}