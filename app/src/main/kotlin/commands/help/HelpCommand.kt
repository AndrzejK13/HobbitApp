package commands.help

import components.command.Command
import components.display.DisplayApi
import components.display.messages.H_STR_HELP_CONTENT

class HelpCommand(
    private val displayApi: DisplayApi,
) : Command {

    override suspend fun execute() {
        displayApi.displayMessage(H_STR_HELP_CONTENT)
    }
}