package ru.otus.arch.domain.uc

import kotlinx.coroutines.flow.Flow
import ru.otus.arch.data.Profile

interface LoadUserProfile {
    operator fun invoke(id: Int): Flow<Profile>
}