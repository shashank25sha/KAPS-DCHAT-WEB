# Java Demonstration — KAPS DCHAT WEB

This folder contains a small, reconstructed Java demonstration related to concepts described in the KAPS DCHAT WEB project documentation.

## What it demonstrates
- Base64 message encoding and decoding for a simple representation example.
- SHA-256 hashing to produce a message fingerprint for integrity-oriented concepts.

## Run locally
Requires a JDK (Java 8 or later).

```bash
cd demo/java
javac ChatCryptoDemo.java
java ChatCryptoDemo
```

## Important scope note
The original project source code is unavailable. This is an educational demonstration created for this documentation repository; it is **not** recovered original code and does not claim to reproduce the original application.

Base64 is encoding, not encryption. SHA-256 does not encrypt messages or authenticate a sender. This demo is not production-ready cryptography and does not implement wallet authentication, a smart contract, or a secure chat protocol.
