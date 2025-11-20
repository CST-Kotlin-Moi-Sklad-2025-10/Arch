package ru.otus.arch.di

import kotlinx.serialization.json.Json
import org.kodein.di.DI
import org.kodein.di.bindProvider
import org.kodein.di.instance
import ru.otus.arch.Model
import ru.otus.arch.basicauth.di.basicAuthModule
import ru.otus.arch.business.businessModule
import ru.otus.arch.state.di.stateModule

val sharedModule = DI.Module("shared") {
    bindProvider<Json> { Json { prettyPrint = true } }

    import(businessModule)
    import(basicAuthModule)
    import(stateModule)

    bindProvider { Model(instance()) }
}
