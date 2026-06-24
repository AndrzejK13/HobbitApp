package commands.info

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.Security

class SecurityAlgoCommandTest {

    private val displayApi = mockk<DisplayApi>(relaxed = true)

    @Test(expected = IllegalStateException::class)
    fun testExecute_servicesListEmpty() = runTest {
        val command = SecurityAlgoCommand(
            displayApi = displayApi,
            services = emptyList()
        )

        command.execute()
    }

    @Test
    fun testExecute_displayHeaderAndEmptyLine() = runTest {
        val service = "MessageDigest"

        val command = SecurityAlgoCommand(
            displayApi = displayApi,
            services = listOf(service)
        )

        command.execute()

        coVerify { displayApi.displayMessage("#### $service") }
        coVerify { displayApi.displayMessage("") }
    }

    @Test
    fun testExecute_displayAllAlgorithms() = runTest {
        val service = "MessageDigest"

        val expectedAlgorithms = Security.getAlgorithms(service)

        // Guard against unusual JVMs with no algorithms
        assertTrue(
            "Expected MessageDigest algorithms to exist",
            expectedAlgorithms.isNotEmpty()
        )

        val command = SecurityAlgoCommand(
            displayApi = displayApi,
            services = listOf(service)
        )

        command.execute()

        coVerify { displayApi.displayMessage("#### $service") }

        expectedAlgorithms.forEachIndexed { index, algorithm ->
            coVerify { displayApi.displayMessage("${index + 1} $algorithm") }
        }
    }
}