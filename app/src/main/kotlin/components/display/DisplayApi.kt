package components.display

import java.security.Provider

interface DisplayApi {
    suspend fun displayWelcomeScreen()
    suspend fun displayMessage(msg: String)
    suspend fun displayProvider(provider: Provider)
}