package components.display

import components.display.messages.H_STR_WELCOME
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.Provider

class DisplayManager(
    private val displayDispatcher: CoroutineDispatcher = Dispatchers.IO
) : DisplayApi {

    override suspend fun displayWelcomeScreen() = withContext(displayDispatcher) {
        println(H_STR_WELCOME.trimIndent())
    }

    override suspend fun displayMessage(msg: String) {
        println(msg)
    }

    override suspend fun displayProvider(provider: Provider) {
        println("${provider.name} (version: ${provider.versionStr}) - ${provider.info}")
    }
}