# Hobbit

A lightweight command-line cryptography toolkit written in Kotlin.

```
 _   _       _     _     _ _
| | | | ___ | |__ | |__ (_) |_
| |_| |/ _ \| '_ \| '_ \| | __|
|  _  | (_) | |_) | |_) | | |_
|_| |_|\___/|_.__/|_.__/|_|\__|

Hobbit :: Cryptography Console Toolkit
Version 0.1.0
```

## Overview

Hobbit is a Windows-based command-line application designed to simplify cryptographic and identity-related operations for developers.

The tool provides a unified interface for working with Java Security APIs, generating cryptographic keys, inspecting security providers, performing encryption/decryption operations, and generating OpenID Connect (OIDC) configuration data.

The primary goal is to reduce the complexity of using Java cryptography while providing secure defaults and a simple developer experience.

---

## Features

### Available in Version 0.1

* List available Java security providers
* List supported cryptographic algorithms
* Generate public/private key pairs
* Encrypt data using public keys
* Decrypt data using private keys
* Generate OpenID / Digital Asset Links configuration
* Built-in help system
* Consistent command-line interface

### Planned for Version 0.2

* Keystore creation and management
* Certificate generation and management
* Additional cryptographic utilities
* Cross-platform support

---

## Technology Stack

| Component   | Version                     |
|-------------|-----------------------------|
| Language    | Kotlin 2.0.21               |
| Runtime     | Java                        |
| Concurrency | Kotlin Coroutines           |
| Crypto APIs | java.security, javax.crypto |
| Build Tool  | Gradle                      |

---

## Installation

### Requirements

* Java Runtime Environment (JRE)
* Windows operating system

### Build

```bash
git clone <repository-url>
cd hobbit
gradlew build
```

---

## Usage

All commands start with:

```bash
ht <command> [options]
```

### Help

```bash
ht help
```

### List Security Providers

```bash
ht providers
```

### List Supported Algorithms

Show all services:

```bash
ht algorithms
```

Show algorithms for a specific service:

```bash
ht algorithms MessageDigest
```

Example services:

* Cipher
* Signature
* MessageDigest
* Mac
* KeyFactory
* KeyPairGenerator
* KeyGenerator
* KeyStore
* SecureRandom
* CertificateFactory

---

## Key Generation

Generate an RSA key pair:

```bash
ht keygen -algo RSA
```

Generate a key pair using a specific provider:

```bash
ht keygen -algo RSA -provider BC
```

---

## Encryption

Encrypt text using a public key:

```bash
ht encrypt -algo RSA -key MIIBIjANBg... "Hello World"
```

---

## Decryption

Decrypt ciphertext using a private key:

```bash
ht decrypt -algo RSA -key MIIEvQIBAD... "EncryptedText"
```

---

## OpenID Configuration Generation

Generate OpenID / Digital Asset Links configuration:

```bash
ht openid \
    -pkg com.example.app \
    -ssh AB:CD:EF:12:34:56 \
    -domain example.com
```

Parameters:

| Option  | Description                      |
|---------|----------------------------------|
| -pkg    | Android application package name |
| -ssh    | SHA1 certificate fingerprint     |
| -domain | Associated website domain        |

---

## Command Reference

| Command    | Description                       |
|------------|-----------------------------------|
| help       | Show help information             |
| providers  | List available security providers |
| algorithms | List supported algorithms         |
| keygen     | Generate key pairs                |
| encrypt    | Encrypt text                      |
| decrypt    | Decrypt text                      |
| openid     | Generate OpenID configuration     |
| exit       | Exit the application              |

---

## Architecture

The project follows a simple modular architecture with dependency management provided by a lightweight custom DI approach.

---

## Project Goals

* Provide a lightweight cryptography toolkit for developers
* Simplify interaction with Java Security APIs
* Enable rapid OIDC configuration generation
* Encourage secure cryptographic practices
* Provide a clean and consistent CLI experience

---

## Development

Git strategy:

* `stable` — production-ready code
* `work` — active development

---

## License

This project is provided for educational and development purposes.

Use at your own risk and always review cryptographic implementations before using them in production environments.
