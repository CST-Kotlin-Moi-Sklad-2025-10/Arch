package ru.otus.arch.domain.uc

import kotlinx.coroutines.flow.Flow
import ru.otus.arch.data.User

interface LoadUsers {
    operator fun invoke(): Flow<List<User>>
}