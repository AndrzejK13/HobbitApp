package commands.encryption

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.security.KeyPairGenerator
import java.security.PrivateKey
import java.util.Base64
import javax.crypto.Cipher

class EncryptionCommandTest {

    private val displayApi = mockk<DisplayApi>(relaxed = true)

    @Test
    fun testExecute_displayStartMessage() = runTest {
        val keyPair = generateKeyPair()

        val command = EncryptionCommand(
            text = "secret message",
            publicKey = Base64.getEncoder()
                .encodeToString(keyPair.public.encoded),
            algorithm = "RSA",
            displayApi = displayApi
        )

        command.execute()

        coVerify {
            displayApi.displayMessage("Start encrypting ...")
        }
    }

    @Test
    fun testExecute_displayEncryptedText() = runTest {
        val plaintext = "secret message"
        val keyPair = generateKeyPair()

        val command = EncryptionCommand(
            text = plaintext,
            publicKey = Base64.getEncoder()
                .encodeToString(keyPair.public.encoded),
            algorithm = "RSA",
            displayApi = displayApi
        )

        command.execute()

        val messages = mutableListOf<String>()

        coVerify(exactly = 2) {
            displayApi.displayMessage(capture(messages))
        }

        assertEquals("Start encrypting ...", messages[0])

        val decryptedText = decrypt(
            messages[1],
            keyPair.private,
        )

        assertEquals(plaintext, decryptedText)
    }

    private fun generateKeyPair() =
        KeyPairGenerator.getInstance("RSA").apply {
            initialize(2048)
        }.generateKeyPair()

    private fun decrypt(
        encryptedText: String,
        privateKey: PrivateKey,
    ): String {
        val cipher = Cipher.getInstance("RSA")
        cipher.init(Cipher.DECRYPT_MODE, privateKey)

        val decryptedBytes = cipher.doFinal(
            Base64.getDecoder().decode(encryptedText)
        )

        return String(decryptedBytes, Charsets.UTF_8)
    }
}