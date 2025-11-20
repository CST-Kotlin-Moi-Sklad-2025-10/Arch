package ru.otus.arch.business

import ru.otus.arch.data.Profile
import ru.otus.arch.data.User
import ru.otus.arch.domain.uc.AddUser

internal class AddUserImpl(private val api: UsersApi) : AddUser {
    override suspend fun invoke(profile: Profile): User = api.addUser(profile)
}