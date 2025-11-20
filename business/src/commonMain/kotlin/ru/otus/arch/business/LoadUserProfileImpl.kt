package ru.otus.arch.business

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.otus.arch.data.Profile
import ru.otus.arch.domain.uc.LoadUserProfile

internal class LoadUserProfileImpl(private val api: UsersApi) : LoadUserProfile {
    override fun invoke(id: Int): Flow<Profile> = flow {
        emit(api.loadUserProfile(id))
    }
}
