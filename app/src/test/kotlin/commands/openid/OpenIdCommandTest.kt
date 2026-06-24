package commands.openid

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class OpenIdCommandTest {

    private val displayApi = mockk<DisplayApi>(relaxed = true)
    private val openIdFactory = mockk<OpenIdFactory>()
    private val openIdGenerator = mockk<ClientOpenIdGenerator>()

    @Test
    fun testExecute_displayHeaderMessage() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns Pair("client-id", "redirect-uri")

        val command = createCommand()

        command.execute()

        coVerify {
            displayApi.displayMessage("------------ Client Open ID Generator ------------")
        }
    }

    @Test
    fun testExecute_displayStartGeneratingMessage() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns Pair("client-id", "redirect-uri")

        val command = createCommand()

        command.execute()

        coVerify {
            displayApi.displayMessage("Starts generating id ... ...")
        }
    }

    @Test
    fun testExecute_displayProvidedParameters() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns Pair("client-id", "redirect-uri")

        val command = createCommand()

        command.execute()

        coVerify {
            displayApi.displayMessage("Package Name ... ... com.example.app")
            displayApi.displayMessage("App's SHA-1 ... ... AA:BB:CC")
            displayApi.displayMessage("App's Domain ... ... example.com")
        }
    }

    @Test
    fun testExecute_generateClientIdUsingProvidedParameters() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns Pair("client-id", "redirect-uri")

        val command = createCommand()

        command.execute()

        io.mockk.verify {
            openIdGenerator.generateClientID(
                packageName = "com.example.app",
                appSha1 = "AA:BB:CC",
                appDomain = "example.com"
            )
        }
    }

    @Test
    fun testExecute_displayGeneratedClientIdAndRedirectUri() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns Pair("client-id", "redirect-uri")

        val command = createCommand()

        command.execute()

        coVerify {
            displayApi.displayMessage("Android OAuth Client ID: client-id")
            displayApi.displayMessage("Android OAuth Redirect URI: redirect-uri")
        }
    }

    @Test
    fun testExecute_throwExceptionWhenPackageNameIsEmpty() = runTest {
        val command = OpenIdCommand(
            displayApi = displayApi,
            openIdFactory = openIdFactory,
            packageName = "",
            domain = "example.com",
            sha1 = "AA:BB:CC"
        )

        val exception = kotlin.runCatching {
            command.execute()
        }.exceptionOrNull()

        assertEquals(
            "Information is not complete, some of parameters are empty. Please see `ht help`",
            exception?.message
        )
    }

    @Test
    fun testExecute_throwExceptionWhenGeneratorReturnsNull() = runTest {
        every { openIdFactory.produceOpenIdGenerator() } returns openIdGenerator
        every {
            openIdGenerator.generateClientID(any(), any(), any())
        } returns null

        val command = createCommand()

        val exception = kotlin.runCatching {
            command.execute()
        }.exceptionOrNull()

        assertEquals(
            "Generating client id and redirect Uri failed",
            exception?.message
        )
    }

    private fun createCommand() = OpenIdCommand(
        displayApi = displayApi,
        openIdFactory = openIdFactory,
        packageName = "com.example.app",
        domain = "example.com",
        sha1 = "AA:BB:CC"
    )
}