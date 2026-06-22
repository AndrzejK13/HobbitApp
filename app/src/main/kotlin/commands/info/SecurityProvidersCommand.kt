package commands.info

import components.command.Command
import components.display.DisplayApi
import java.security.Security

class SecurityProvidersCommand(
    private val displayApi: DisplayApi
) : Command {
    override suspend fun execute() {
        val providers = Security.getProviders()
        displayApi.displayMessage("-----------------------")
        providers.forEach { provider -> displayApi.displayProvider(provider) }
        displayApi.displayMessage("-----------------------")
    }
}