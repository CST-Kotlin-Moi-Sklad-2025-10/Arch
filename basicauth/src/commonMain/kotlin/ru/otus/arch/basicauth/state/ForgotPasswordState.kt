package ru.otus.arch.basicauth.state

import ru.otus.arch.basicauth.data.BasicAuthGesture
import ru.otus.arch.basicauth.data.BasicAuthUiState

internal class ForgotPasswordState(
    context: BasicAuthContext,
    private val error: Throwable?
) : BasicAuthState(context) {

    override fun doProcess(gesture: BasicAuthGesture) {
        when(gesture) {
            BasicAuthGesture.Action -> {
                setMachineState(factory.start(error))
            }
            BasicAuthGesture.Back -> {
                setMachineState(factory.start(error))
            }
            else -> super.doProcess(gesture)
        }
    }

    override fun doStart() {
        render()
    }

    class Factory {
        operator fun invoke(context: BasicAuthContext, error: Throwable?) = ForgotPasswordState(
            context,
            error
        )
    }

    private fun render() {
        setUiState(BasicAuthUiState.ForgotPassword(
            username = "admin",
            password = "password"
        ));
    }
}