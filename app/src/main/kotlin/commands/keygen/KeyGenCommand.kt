package commands.keygen

import components.command.Command
import components.display.DisplayApi
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import java.security.KeyPairGenerator
import java.util.Base64

class KeyGenCommand(
    private val displayApi: DisplayApi,
    private val algorithm: String,
    private val provider: String? = null
) : Command {

    override suspend fun execute() = coroutineScope {
        try {
            val keyPairGenerator = when {
                !provider.isNullOrEmpty() && algorithm.isNotEmpty() -> KeyPairGenerator.getInstance(algorithm, provider)
                algorithm.isNotEmpty() -> KeyPairGenerator.getInstance(algorithm)
                else -> error("Algorithm must be provided to generate key pair")
            }
            val keyPair = keyPairGenerator.genKeyPair()
            val privateKeyDeferred = async { keyPair.private.encoded }
            val publicKeyDeferred = async { keyPair.public.encoded }

            privateKeyDeferred.await()?.let {
                val prvKey = Base64.getEncoder().encodeToString(it)
                displayApi.displayMessage("PRIVATE KEY: $prvKey")
            } ?: displayApi.displayMessage("Private key doesn't support encoding")

            publicKeyDeferred.await()?.let {
                val pubKey = Base64.getEncoder().encodeToString(it)
                displayApi.displayMessage("PUBLIC KEY: $pubKey")
            } ?: displayApi.displayMessage("Public key doesn't support encoding")
        } catch (e: Exception) {
            error(e.message ?: "Keygen unknown error")
        }
    }
}