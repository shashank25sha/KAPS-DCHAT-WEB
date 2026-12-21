# Cryptography: Encryption, Decryption, and Hashing

## Public/Private-Key Cryptography
Asymmetric cryptography uses a key pair:
- **Public key:** can be shared.
- **Private key:** must remain secret and is used for operations such as decryption or signing, depending on the algorithm.

The project was described as using public/private-key cryptography for encryption/decryption. The exact algorithm and protocol are unknown.

## Practical Messaging Design
A secure chat system commonly uses asymmetric cryptography to authenticate or establish a session key, then uses symmetric authenticated encryption for message payloads. This is generally more efficient than encrypting every message directly with asymmetric cryptography.

## Hashing
A cryptographic hash maps input data to a fixed-length digest. Hashes may support chat/session identifiers, change detection, or integrity workflows. A hash is not reversible encryption, does not conceal the original data, and is not a secret key by itself.

## Security Practices
- Use reviewed cryptographic libraries rather than custom algorithms.
- Never hard-code private keys or secrets.
- Use authenticated encryption and correct nonce/IV handling.
- Plan for key rotation, recovery, device changes, and lost keys.
- Avoid publishing message contents or personal information in on-chain transactions.

## Historical Caveat
This file explains concepts associated with the project; it does not verify the algorithms or implementation used in the original application.
