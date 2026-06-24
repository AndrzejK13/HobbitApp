package commands.help

import components.display.DisplayApi
import components.display.messages.H_STR_HELP_CONTENT
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class HelpCommandTest {

    private val displayApi = mockk<DisplayApi>()

    @Test
    fun testHelpCommandExecute() = runTest {
        coEvery { displayApi.displayMessage(any()) }.returns(Unit)
        val helpCommand = HelpCommand(displayApi)
        helpCommand.execute()
        coVerify { displayApi.displayMessage(H_STR_HELP_CONTENT) }
    }
}