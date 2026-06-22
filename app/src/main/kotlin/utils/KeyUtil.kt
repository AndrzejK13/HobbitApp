package utils

import java.security.KeyFactory
import java.security.PrivateKey
import java.security.PublicKey
import java.security.spec.PKCS8EncodedKeySpec
import java.security.spec.X509EncodedKeySpec
import java.util.*

fun createPublicKeyFromString(str: String, algorithm: String): PublicKey {
    val decodedStr = Base64.getDecoder().decode(str)
    return KeyFactory.getInstance(algorithm)
        .generatePublic(X509EncodedKeySpec(decodedStr))
}

fun createPrivateKeyFromString(str: String, algorithm: String): PrivateKey {
    val decodedStr = Base64.getDecoder().decode(str)
    return KeyFactory.getInstance(algorithm)
        .generatePrivate(PKCS8EncodedKeySpec(decodedStr))
}
