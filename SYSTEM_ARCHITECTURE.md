# System Architecture

The following is a conceptual architecture reconstructed from team-provided details, not a source-code-derived diagram.

```mermaid
flowchart LR
    U[User / Browser] --> UI[Web Application UI]
    UI --> AUTH[Credential Authentication Layer]
    UI --> WALLET[MetaMask Wallet Connector]
    AUTH --> SESSION[Chat / Session Management]
    WALLET --> WEB3[Web3 Provider]
    SESSION --> CRYPTO[Cryptographic Protection]
    CRYPTO --> MSG[Messaging / Delivery Layer]
    SESSION --> HASH[Chat & Session Hashing]
    WEB3 --> ETH[Ethereum Sepolia Network]
    ETH --> TX[Transactions / Gas]
```

## Components
- **Browser UI:** User-facing layer for account access, wallet connection, and chat interactions. Exact frontend framework is unknown.
- **Authentication layer:** Conceptual identity-checking component using government-certified credentials. Provider and assurance level are not preserved.
- **Wallet connector:** MetaMask provides wallet connection and signing capabilities. Wallet connection alone does not prove real-world identity.
- **Cryptographic layer:** Public/private-key cryptography was reported as part of encryption/decryption. Exact protocol and key lifecycle are unknown.
- **Session and hashing layer:** Chat/session-related hashes were described as identification or integrity support. Hashes are not encryption keys.
- **Messaging/delivery layer:** Original transport, relay, storage, and decentralized delivery mechanisms are unknown.
- **Blockchain layer:** Ethereum Sepolia was associated with test transactions and gas-related interactions. Contract code is unavailable.

## Known Unknowns
Frontend framework, smart-contract language, message delivery/persistence, cryptographic algorithms, credential provider, on-chain transaction purpose, and deployment environment.
