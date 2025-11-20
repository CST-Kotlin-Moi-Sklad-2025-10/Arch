package ru.otus.arch.business

import ru.otus.arch.domain.uc.DeleteUser

internal class DeleteUserImpl(private val api: UsersApi) : DeleteUser {
    override suspend fun invoke(id: Int) = api.deleteUser(id)
}