package commands.keygen

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class KeyGenCommandTest {

    private val displayApi = mockk<DisplayApi>(relaxed = true)

    @Test
    fun testExecute_displayBothKeys() = runTest {
        val command = KeyGenCommand(
            displayApi = displayApi,
            algorithm = "RSA"
        )

        command.execute()

        val messages = mutableListOf<String>()

        coVerify(exactly = 2) {
            displayApi.displayMessage(capture(messages))
        }

        assertTrue(messages.any { it.startsWith("PRIVATE KEY: ") })
        assertTrue(messages.any { it.startsWith("PUBLIC KEY: ") })
    }

    @Test
    fun testExecute_messagesContainValidBase64() = runTest {
        val command = KeyGenCommand(
            displayApi = displayApi,
            algorithm = "RSA"
        )

        command.execute()

        val messages = mutableListOf<String>()

        coVerify(exactly = 2) {
            displayApi.displayMessage(capture(messages))
        }

        val privateKey = messages.first { it.startsWith("PRIVATE KEY: ") }
            .removePrefix("PRIVATE KEY: ")

        val publicKey = messages.first { it.startsWith("PUBLIC KEY: ") }
            .removePrefix("PUBLIC KEY: ")

        // Basic sanity check: Base64 should decode without exception
        java.util.Base64.getDecoder().decode(privateKey)
        java.util.Base64.getDecoder().decode(publicKey)
    }

    @Test
    fun testExecute_invalidAlgorithm_throwsException() = runTest {
        val command = KeyGenCommand(
            displayApi = displayApi,
            algorithm = "INVALID_ALGO"
        )

        try {
            command.execute()
            fail("Expected IllegalStateException was not thrown")
        } catch (e: IllegalStateException) {
            // expected
        }
    }
}