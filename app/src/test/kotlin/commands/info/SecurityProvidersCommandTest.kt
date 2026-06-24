package commands.info

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.Security

class SecurityProvidersCommandTest {
    private val displayApi = mockk<DisplayApi>(relaxed = true)

    @Test
    fun testExecute_displaySeparators() = runTest {
        val command = SecurityProvidersCommand(
            displayApi = displayApi
        )
        command.execute()
        coVerify(atLeast = 2) {
            displayApi.displayMessage("-----------------------")
        }
    }

    @Test
    fun testExecute_displayAllProviders() = runTest {
        val expectedProviders = Security.getProviders()

        // Guard against unusual JVMs with no providers
        assertTrue(
            "Expected security providers to exist",
            expectedProviders.isNotEmpty()
        )
        val command = SecurityProvidersCommand(
            displayApi = displayApi
        )
        command.execute()

        expectedProviders.forEach { provider ->
            coVerify {
                displayApi.displayProvider(provider)
            }
        }
    }

    @Test
    fun testExecute_displayOpeningAndClosingSeparators() = runTest {
        val command = SecurityProvidersCommand(
            displayApi = displayApi
        )

        command.execute()

        coVerify(exactly = 2) {
            displayApi.displayMessage("-----------------------")
        }
    }
}