package dev.stefano.storanew.domain.repository

import dev.stefano.storanew.data.local.entity.UserEntity
import dev.stefano.storanew.domain.model.User

interface UserRepository {
    suspend fun getUserByEmail(email: String): UserEntity?
    suspend fun getUserByUsername(username: String): UserEntity?
    suspend fun registerUser(username: String, email: String, passwordHash: String): Long
}
