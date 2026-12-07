package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UsersService {

    @Autowired
    lateinit var usersRepository: UsersRepository

    fun list(): List<Users> {
        return usersRepository.findAll()
    }

    fun save(users: Users): Users {
        return usersRepository.save(users)
    }

    fun update(users: Users): Users {
        val id = users.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        if (!usersRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Id no existe")
        }
        return usersRepository.save(users)
    }

    fun updateData(users: Users): Users {
        val id = users.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        val response = usersRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "ID no existe") }

        response.apply {
            fullname = users.fullname
            email = users.email
            contact = users.contact
            state = users.state
        }
        return usersRepository.save(response)
    }
}