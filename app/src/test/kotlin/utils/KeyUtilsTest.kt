package utils

import org.junit.Assert.*
import java.security.KeyPairGenerator
import java.security.interfaces.RSAPrivateKey
import java.security.interfaces.RSAPublicKey
import java.util.Base64
import org.junit.Test

class KeyUtilsTest {

    @Test
    fun createPublicKeyFromStringTest() {
        val keyPair = KeyPairGenerator.getInstance("RSA").apply {
            initialize(2048)
        }.generateKeyPair()

        val publicKeyString = Base64.getEncoder()
            .encodeToString(keyPair.public.encoded)

        val publicKey = createPublicKeyFromString(
            publicKeyString,
            "RSA"
        )

        assertNotNull(publicKey)
        assertTrue(publicKey is RSAPublicKey)
        assertArrayEquals(
            keyPair.public.encoded,
            publicKey.encoded
        )
    }

    @Test
    fun createPrivateKeyFromStringTest() {
        val keyPair = KeyPairGenerator.getInstance("RSA").apply {
            initialize(2048)
        }.generateKeyPair()

        val privateKeyString = Base64.getEncoder()
            .encodeToString(keyPair.private.encoded)

        val privateKey = createPrivateKeyFromString(
            privateKeyString,
            "RSA"
        )

        assertNotNull(privateKey)
        assertTrue(privateKey is RSAPrivateKey)
        assertArrayEquals(
            keyPair.private.encoded,
            privateKey.encoded
        )
    }

    @Test
    fun createPublicKeyFromString_InvalidKey() {
        assertThrows(Exception::class.java) {
            createPublicKeyFromString(
                "not-a-valid-key",
                "RSA"
            )
        }
    }
}