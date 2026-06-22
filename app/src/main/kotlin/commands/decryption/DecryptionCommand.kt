package commands.decryption

import components.command.Command
import components.display.DisplayApi
import utils.createPrivateKeyFromString
import java.util.*
import javax.crypto.Cipher

class DecryptionCommand(
    private val text: String,
    private val privateKey: String,
    private val algorithm: String,
    private val displayApi: DisplayApi,
) : Command {

    override suspend fun execute() {
        displayApi.displayMessage("Start decrypting ...")
        val cipher = Cipher.getInstance(algorithm)
        val key = createPrivateKeyFromString(privateKey, algorithm)
        cipher.init(Cipher.DECRYPT_MODE, key)
        val encryptedBytes = Base64.getDecoder().decode(text)
        val bytes = cipher.doFinal(encryptedBytes)
        displayApi.displayMessage(String(bytes, Charsets.UTF_8))
    }
}