package commands.openid

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import java.security.MessageDigest
import java.util.Base64

@Suppress("SameParameterValue")
class ClientOpenIdGeneratorTest {

    private val generator = ClientOpenIdGenerator()

    @Test
    fun testGenerateClientID_returnGeneratedClientIdAndRedirectUri() {
        val packageName = "com.example.app"
        val sha1 = "AA:BB:CC:DD:EE:FF"
        val domain = "example.com"

        val result = generator.generateClientID(
            packageName = packageName,
            appSha1 = sha1,
            appDomain = domain
        )

        val expectedClientId = generateExpectedClientId(packageName, sha1)
        val expectedResult = "$expectedClientId.apps.$domain"
        val expectedRedirectUri =
            "$packageName.apps.$expectedClientId:/oauth2redirect".lowercase()

        assertNotNull(result)
        assertEquals(expectedResult, result!!.first)
        assertEquals(expectedRedirectUri, result.second)
    }

    @Test
    fun testGenerateClientID_normalizeSha1BeforeGeneratingClientId() {
        val packageName = "com.example.app"
        val domain = "example.com"

        val resultWithNormalizedSha1 = generator.generateClientID(
            packageName = packageName,
            appSha1 = "aabbccddeeff",
            appDomain = domain
        )

        val resultWithFormattedSha1 = generator.generateClientID(
            packageName = packageName,
            appSha1 = "AA:BB:CC:DD:EE:FF",
            appDomain = domain
        )

        assertEquals(resultWithNormalizedSha1, resultWithFormattedSha1)
    }

    private fun generateExpectedClientId(
        packageName: String,
        appSha1: String,
    ): String {
        val normalizedSha1 = appSha1.replace(":", "").lowercase()
        val input = "$packageName:$normalizedSha1"

        val digest = MessageDigest.getInstance("SHA-256")
        val encodedHash = digest.digest(input.encodeToByteArray())

        return Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString(encodedHash)
            .substring(0, 16)
            .lowercase()
    }
}