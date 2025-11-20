package ru.otus.arch.business

import io.ktor.client.HttpClient
import org.kodein.di.DI
import org.kodein.di.bindProvider
import org.kodein.di.instance
import ru.otus.arch.domain.uc.AddUser
import ru.otus.arch.domain.uc.DeleteUser
import ru.otus.arch.domain.uc.LoadUserProfile
import ru.otus.arch.domain.uc.LoadUsers

val businessModule = DI.Module("business") {
    bindProvider<HttpClient> { ktorHttpClient(instance(), instance()) }
    bindProvider<UsersApi> { UsersApiImpl(instance()) }
    bindProvider<LoadUsers> { LoadUsersImpl(instance()) }
    bindProvider<LoadUserProfile> { LoadUserProfileImpl(instance()) }
    bindProvider<AddUser> { AddUserImpl(instance()) }
    bindProvider<DeleteUser> { DeleteUserImpl(instance()) }
}
