package dev.stefano.storanew.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import dev.stefano.storanew.data.local.dao.UserDao
import dev.stefano.storanew.data.local.entity.UserEntity
import dev.stefano.storanew.domain.model.User
import dev.stefano.storanew.domain.repository.UserRepository

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }

    override suspend fun getUserByUsername(username: String): UserEntity? {
        return userDao.getUserByUsername(username)
    }

    override suspend fun registerUser(username: String, email: String, passwordHash: String): Long {
        val entity = UserEntity(
            username = username,
            email = email,
            passwordHash = passwordHash
        )
        return userDao.insertUser(entity)
    }
}
