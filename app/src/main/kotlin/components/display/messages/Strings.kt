package components.display.messages

const val H_STR_WELCOME = """
         _   _       _     _     _ _
        | | | | ___ | |__ | |__ (_) |_
        | |_| |/ _ \| '_ \| '_ \| | __|
        |  _  | (_) | |_) | |_) | | |_
        |_| |_|\___/|_.__/|_.__/|_|\__|

        Hobbit :: Cryptography Console Toolkit
        Version 0.1.0
"""

const val H_STR_HELP_CONTENT = """
==================================================
        Hobbit :: Cryptography Console Toolkit
==================================================

USAGE

  ht <command> [options]

AVAILABLE COMMANDS

  help
      Show this help message.

  providers
      List all available security providers.

  algorithms [service...]
      List supported cryptographic algorithms.
      The service parameter is required and must be
      a valid Java Security service type such as:

        Cipher
        Signature
        MessageDigest
        Mac
        KeyFactory
        KeyPairGenerator
        KeyGenerator
        KeyStore
        SecureRandom
        CertificateFactory

      Note:
        Service types are NOT provider names.
        Values such as SUN, SunJCE, SunEC, BC, etc.
        are providers and cannot be used here.

  keygen -algo <algorithm>
  keygen -algo <algorithm> -provider <provider>
      Generate a key pair using the selected algorithm.

  encrypt -algo <algorithm> -key <publicKey> <text>
      Encrypt text using the provided public key.

  decrypt -algo <algorithm> -key <privateKey> <ciphertext>
      Decrypt text using the provided private key.

  openid -pkg <packageName> -ssh <sha1Fingerprint> -domain <domain>
      Generate OpenID / Digital Asset Links configuration.

  exit
      Exit Hobbit.

OPTIONS

  -algo
      Cryptographic algorithm name.

  -provider
      Security provider name.

  -key
      Public or private key depending on operation.

  -pkg
      Android application package name.

  -ssh
      SHA1 certificate fingerprint.

  -domain
      Associated website domain.

EXAMPLES

  ht providers

  ht algorithms

  ht algorithms MessageDigest

  ht keygen -algo RSA

  ht keygen -algo RSA -provider BC

  ht encrypt -algo RSA -key MIIBIjANBg... "Hello World"

  ht decrypt -algo RSA -key MIIEvQIBAD... "EncryptedText"

  ht openid \
      -pkg com.example.app \
      -ssh AB:CD:EF:12:34:56 \
      -domain example.com

TIPS

  • Commands are case-sensitive.
  • Use quotes for values containing spaces.
  • Run 'ht help' at any time to display this screen.
  • Use 'ht providers' before selecting a provider.
  • Use 'ht algorithms' to discover supported algorithms.

==================================================
"""