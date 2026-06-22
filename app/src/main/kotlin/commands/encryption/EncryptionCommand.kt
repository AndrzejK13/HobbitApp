package commands.encryption

import components.command.Command
import components.display.DisplayApi
import utils.createPublicKeyFromString
import java.util.*
import javax.crypto.Cipher

class EncryptionCommand(
    private val text: String,
    private val publicKey: String,
    private val algorithm: String,
    private val displayApi: DisplayApi,
) : Command {

    override suspend fun execute() {
        displayApi.displayMessage("Start encrypting ...")
        val cipher = Cipher.getInstance(algorithm)
        val key = createPublicKeyFromString(publicKey, algorithm)
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val bytes = cipher.doFinal(text.toByteArray())
        val encryptedBase64 = Base64.getEncoder().encodeToString(bytes)
        displayApi.displayMessage(encryptedBase64)
    }
}