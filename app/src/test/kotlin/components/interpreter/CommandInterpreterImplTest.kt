package components.interpreter

import commands.decryption.DecryptionCommand
import commands.encryption.EncryptionCommand
import commands.help.HelpCommand
import commands.info.SecurityAlgoCommand
import commands.info.SecurityProvidersCommand
import commands.keygen.KeyGenCommand
import commands.openid.ClientOpenIdGenerator
import commands.openid.OpenIdCommand
import commands.openid.OpenIdFactory
import components.display.DisplayApi
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CommandInterpreterImplTest {

    private val mockDisplayApi: DisplayApi = mockk(relaxed = true)
    private val mockOpenIdFactory: OpenIdFactory = mockk()
    private val mockOpenIdGenerator: ClientOpenIdGenerator = mockk()

    private val commandInterpreter: CommandInterpreter = CommandInterpreterImpl(
        displayApi = mockDisplayApi,
        openIdFactory = mockOpenIdFactory
    )

    @Before
    fun setUp() {
        every { mockOpenIdFactory.produceOpenIdGenerator() }.returns(mockOpenIdGenerator)
    }

    @Test
    fun testInterpretExit() = runTest {
        val simpleExitCmd = listOf("exit")
        var cmd = commandInterpreter.interpret(simpleExitCmd)
        assertNull(cmd)

        val exitCmd = listOf("ht", "exit")
        cmd = commandInterpreter.interpret(exitCmd)
        assertNull(cmd)
    }

    @Test
    fun testInterpret_InvalidHtCmd() = runTest {
        val invalidStartCmd = listOf("hello")
        val hasException = try {
            commandInterpreter.interpret(invalidStartCmd)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)
    }

    @Test
    fun testInterpret_InvalidCmd() = runTest {
        val invalidStartCmd = listOf("ht")
        val hasException = try {
            commandInterpreter.interpret(invalidStartCmd)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)
    }

    @Test
    fun testInterpretHelpCmd() = runTest {
        val helpCmd = listOf("ht", "help")
        val cmd = commandInterpreter.interpret(helpCmd)
        assertTrue(cmd is HelpCommand)
    }

    @Test
    fun testInterpretOpenIdCmd() = runTest {
        val openIdTokens = listOf(
            "ht", "openid", "-package", "test", "-ssh", "test_ssh", "-domain", "test.com"
        )
        val cmd = commandInterpreter.interpret(openIdTokens)
        assertTrue(cmd is OpenIdCommand)
    }

    @Test
    fun testInterpretOpenIdCmd_Invalid() = runTest {
        var openIdTokens = listOf("ht", "openid")
        val hasException = try {
            commandInterpreter.interpret(openIdTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)

        openIdTokens = listOf("ht", "openid", "-package", "test", "-ssh")
        val noCompleteCmdException = try {
            commandInterpreter.interpret(openIdTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(noCompleteCmdException)
    }

    @Test
    fun testInterpretProvidersCmd() = runTest {
        val helpCmd = listOf("ht", "providers")
        val cmd = commandInterpreter.interpret(helpCmd)
        assertTrue(cmd is SecurityProvidersCommand)
    }

    @Test
    fun testInterpretAlgoCmd() = runTest {
        val helpCmd = listOf("ht", "algo")
        val cmd = commandInterpreter.interpret(helpCmd)
        assertTrue(cmd is SecurityAlgoCommand)
    }

    @Test
    fun testInterpret_NoCmd() = runTest {
        val invalidStartCmd = listOf("")
        val hasException = try {
            commandInterpreter.interpret(invalidStartCmd)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)
    }

    @Test
    fun testInterpretKeygenCmd() = runTest {
        val keygenTokens = listOf(
            "ht", "keygen", "-provider", "PC12", "-algo", "RSA"
        )
        val cmd = commandInterpreter.interpret(keygenTokens)
        assertTrue(cmd is KeyGenCommand)
    }

    @Test
    fun testInterpretKeygenCmd_Invalid() = runTest {
        var keygenTokens = listOf(
            "ht", "keygen"
        )
        val hasException = try {
            commandInterpreter.interpret(keygenTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)

        keygenTokens = listOf(
            "ht", "keygen", "-provider", "PC12", "-algorithm", "RSA"
        )
        val noCompleteCmdException = try {
            commandInterpreter.interpret(keygenTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(noCompleteCmdException)
    }

    @Test
    fun testInterpretEncryptCmd() = runTest {
        val encryptTokens = listOf(
            "ht", "encrypt", "-algo", "RSA", "-key", "123", "text"
        )
        val cmd = commandInterpreter.interpret(encryptTokens)
        assertTrue(cmd is EncryptionCommand)
    }

    @Test
    fun testInterpretEncryptCmd_Invalid() = runTest {
        var encryptTokens = listOf(
            "ht", "encrypt"
        )
        val hasException = try {
            commandInterpreter.interpret(encryptTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)

        encryptTokens = listOf(
            "ht", "encrypt", "-algo", "RSA", "-keygen", "RSA"
        )
        val noCompleteCmdException = try {
            commandInterpreter.interpret(encryptTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(noCompleteCmdException)
    }

    @Test
    fun testInterpretDecryptCmd() = runTest {
        val decryptTokens = listOf(
            "ht", "decrypt", "-algo", "RSA", "-key", "123", "text"
        )
        val cmd = commandInterpreter.interpret(decryptTokens)
        assertTrue(cmd is DecryptionCommand)

    }

    @Test
    fun testInterpretDecryptCmd_Invalid() = runTest {
        var decryptTokens = listOf(
            "ht", "decrypt"
        )
        val hasException = try {
            commandInterpreter.interpret(decryptTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(hasException)

        decryptTokens = listOf(
            "ht", "decrypt", "-algo", "RSA", "-keygen", "RSA", "text"
        )
        val noCompleteCmdException = try {
            commandInterpreter.interpret(decryptTokens)
            false
        } catch (e: IllegalStateException) {
            true
        }
        assertTrue(noCompleteCmdException)
    }
}