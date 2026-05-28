package dev.stefano.storanew.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.stefano.storanew.domain.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val username: String,
    val email: String,
    val passwordHash: String
) {
    fun toDomain(): User = User(
        id = id,
        username = username,
        email = email
    )
}
