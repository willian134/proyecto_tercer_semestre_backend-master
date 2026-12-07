package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class SkillsService {

    @Autowired
    lateinit var skillsRepository: SkillsRepository

    fun list(): List<Skills> {
        return skillsRepository.findAll()
    }

    fun save(skills: Skills): Skills {
        return skillsRepository.save(skills)
    }

    fun update(skills: Skills): Skills {
        val id = skills.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        if (!skillsRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Id no existe")
        }
        return skillsRepository.save(skills)
    }

    fun updateData(skills: Skills): Skills {
        val id = skills.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        val response = skillsRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "ID no existe") }

        response.apply {
            description = skills.description
        }
        return skillsRepository.save(response)
    }
}