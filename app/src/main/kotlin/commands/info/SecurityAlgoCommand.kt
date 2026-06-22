package commands.info

import components.command.Command
import components.display.DisplayApi
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import java.security.Security

class SecurityAlgoCommand(
    private val displayApi: DisplayApi,
    private val services: List<String>
) : Command {
    override suspend fun execute() = coroutineScope {
        if (services.isEmpty())
            error("services hasn't been defined or empty. Please see `ht help` for more details")
        services.map { service ->
            async {
                val algorithms = Security.getAlgorithms(service)
                service to algorithms
            }
        }.awaitAll().forEach { (service, algorithms) ->
            displayApi.displayMessage("#### $service")
            if (algorithms.isEmpty()) {
                displayApi.displayMessage("There are no algorithms defined for this service")
            } else {
                algorithms.forEachIndexed { index, value ->
                    displayApi.displayMessage("${index+1} $value")
                }
            }
            displayApi.displayMessage("")
        }
    }
}