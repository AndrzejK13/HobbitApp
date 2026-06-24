package commands.decryption

import components.display.DisplayApi
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.security.KeyPairGenerator
import java.security.PublicKey
import java.util.Base64
import javax.crypto.Cipher

class DecryptionCommandTest {

    private val displayApi = mockk<DisplayApi>(relaxed = true)

    @Test
    fun testExecute_displayStartMessage() = runTest {
        val keyPair = generateKeyPair()
        val encryptedText = encrypt("secret message", keyPair.public)

        val command = DecryptionCommand(
            text = encryptedText,
            privateKey = Base64.getEncoder().encodeToString(keyPair.private.encoded),
            algorithm = "RSA",
            displayApi = displayApi
        )

        command.execute()

        coVerify {
            displayApi.displayMessage("Start decrypting ...")
        }
    }

    @Test
    fun testExecute_displayDecryptedText() = runTest {
        val expectedText = "secret msg"

        val keyPair = generateKeyPair()
        val encryptedText = encrypt(expectedText, keyPair.public)

        val command = DecryptionCommand(
            text = encryptedText,
            privateKey = Base64.getEncoder().encodeToString(keyPair.private.encoded),
            algorithm = "RSA",
            displayApi = displayApi
        )

        command.execute()

        coVerify {
            displayApi.displayMessage(expectedText)
        }
    }

    private fun generateKeyPair() =
        KeyPairGenerator.getInstance("RSA").apply {
            initialize(2048)
        }.generateKeyPair()

    private fun encrypt(
        text: String,
        publicKey: PublicKey,
    ): String {
        val cipher = Cipher.getInstance("RSA")
        cipher.init(Cipher.ENCRYPT_MODE, publicKey)

        val encryptedBytes = cipher.doFinal(text.toByteArray(Charsets.UTF_8))

        return Base64.getEncoder().encodeToString(encryptedBytes)
    }
}