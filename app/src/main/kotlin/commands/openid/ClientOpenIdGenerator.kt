package commands.openid

import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.*

class ClientOpenIdGenerator {

    fun generateClientID(
        packageName: String,
        appSha1: String,
        appDomain: String
    ): Pair<String, String>? {
        val normalizedSha1 = appSha1.replace(DIVIDER, "").lowercase()
        val input = packageName + DIVIDER + normalizedSha1
        try {
            val digest = MessageDigest.getInstance(ENCODED_ALGORITHM)
            val encodedHash = digest.digest(input.encodeToByteArray())

            val encodedClientId = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(encodedHash)
            val finalClientId = encodedClientId.substring(0, ENC_ID_SIZE).lowercase()
            val redirectURI = generateRedirectedURI(finalClientId, packageName).lowercase()

            return Pair(prepareResult(finalClientId, appDomain), redirectURI)
        } catch (e: NoSuchAlgorithmException) {
            return null
        }
    }

    private fun generateRedirectedURI(
        clientId: String,
        packageName: String
    ) = packageName + APPS_SUFFIX + clientId + REDIRECT_SUFFIX

    private fun prepareResult(
        hash16Chars: String,
        domain: String
    ) = hash16Chars + APPS_SUFFIX + domain

    private companion object {
        const val DIVIDER = ":"
        const val APPS_SUFFIX = ".apps."
        const val REDIRECT_SUFFIX = ":/oauth2redirect"
        const val ENCODED_ALGORITHM = "SHA-256"
        const val ENC_ID_SIZE = 16
    }
}