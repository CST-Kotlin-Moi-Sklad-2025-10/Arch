package ru.otus.arch.domain.uc

import ru.otus.arch.data.Profile
import ru.otus.arch.data.User

interface AddUser {
    suspend operator fun invoke(profile: Profile): User
}