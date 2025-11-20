package ru.otus.arch.domain.uc

interface DeleteUser {
    suspend operator fun invoke(id: Int)
}