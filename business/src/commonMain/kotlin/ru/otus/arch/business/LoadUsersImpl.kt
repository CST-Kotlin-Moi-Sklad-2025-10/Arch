package ru.otus.arch.business

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.otus.arch.data.User
import ru.otus.arch.domain.uc.LoadUsers

internal class LoadUsersImpl(private val api: UsersApi) : LoadUsers {
    override fun invoke(): Flow<List<User>> = flow {
        emit(api.loadUsers())
    }
}