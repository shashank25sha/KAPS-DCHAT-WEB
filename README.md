# KAPS DCHAT WEB

### Web3 Decentralized Messaging Project | Hack-A-Sol 3.0 Web3 Track Winner

KAPS DCHAT WEB is a browser-based decentralized messaging project associated with Team Run(g)ta and the Web3 track at **Hack-A-Sol 3.0, organized by IIIT Naya Raipur in September 2024**. It explored Web3-oriented communication, cryptographic protection, trusted identity authentication, wallet integration, and blockchain transaction workflows.

> **Documentation status:** This repository documents the project using team recollections and details shared after the original source code was lost. It is not a recovered application codebase. Specific implementation claims should be checked against surviving demos, screenshots, or team records.

## 🏆 Hackathon Achievement

**Winner — Web3 Track, Hack-A-Sol 3.0 | IIIT Naya Raipur**

<p align="left">
  <img src="./hackathon-winner.webp" width="350" alt="Team Run(g)ta - Hack-A-Sol 3.0 Web3 Track Winner">
</p>

The Run(g)ta team earned Web3 track winner recognition at Hack-A-Sol 3.0. This repository preserves the project concept, technical notes, team information, and achievement for portfolio and learning purposes.

## 📌 Project at a Glance

| Field | Details |
|---|---|
| Project | KAPS DCHAT WEB |
| Category | Web3 / Decentralized Messaging |
| Application concept | Browser-based decentralized chat dApp |
| Team | Run(g)ta |
| Hackathon | Hack-A-Sol 3.0 |
| Track | Web3 |
| Organizer | IIIT Naya Raipur |
| Event | September 2024 |
| Achievement | Web3 Track Winner |
| Original source code | No longer available; repository is documentation-focused |

## 🎯 Problem Statement

Conventional messaging systems typically rely on centralized services for account management, message routing, and data storage. This raises design challenges around trust, privacy, service availability, and user control.

KAPS DCHAT WEB explored a Web3-oriented messaging approach using cryptographic concepts, authenticated digital identities, wallet connectivity, and blockchain interactions.

## 💡 Project Goals

- Explore decentralized messaging concepts in a browser-based application.
- Apply public/private-key cryptography concepts to message protection.
- Use trusted credential-based authentication as an identity layer.
- Integrate a Web3 wallet for blockchain interactions.
- Explore chat/session hashing and integrity-oriented workflows.
- Demonstrate blockchain transaction concepts using Ethereum Sepolia.

## ✨ Reported Concepts and Features

- **Identity authentication:** Government-certified credentials were part of the reported authentication concept. The exact provider and verification method are not documented.
- **Cryptographic protection:** Public/private-key cryptography was described as part of the encryption/decryption workflow. Exact algorithms and key management are not independently verified.
- **Chat/session hashing:** Hashes were described as being used for chat or session-related data. A hash is not encryption and does not itself hide message content.
- **Wallet integration:** MetaMask was associated with wallet connectivity and Web3 interactions.
- **Testnet transactions:** Ethereum Sepolia and test ETH were associated with transaction and gas-fee experimentation.
- **Decentralized messaging:** The project explored messaging beyond a conventional centralized application model. Exact message transport and storage are not preserved.

## 🧭 Documentation Map

| Document | Description |
|---|---|
| [Project Overview](docs/PROJECT_OVERVIEW.md) | Motivation, problem, objectives, scope |
| [System Architecture](docs/SYSTEM_ARCHITECTURE.md) | High-level component architecture |
| [Security Architecture](docs/SECURITY_ARCHITECTURE.md) | Trust boundaries and security considerations |
| [Authentication](docs/AUTHENTICATION.md) | Credential-based identity concept |
| [Cryptography](docs/CRYPTOGRAPHY.md) | Key-based cryptography, hashing, integrity |
| [Blockchain Integration](docs/BLOCKCHAIN_INTEGRATION.md) | MetaMask, Sepolia, transactions, gas |
| [Application Workflow](docs/APPLICATION_WORKFLOW.md) | Conceptual end-to-end workflow |
| [Challenges & Learnings](docs/CHALLENGES_AND_LEARNINGS.md) | Hackathon experience and technical learning |
| [Future Scope](docs/FUTURE_SCOPE.md) | Potential improvements |
| [Team](team/TEAM.md) | Run(g)ta team and event information |

## 🏗️ High-Level Workflow

```mermaid
flowchart TD
    A[Open browser application] --> B[User identity authentication]
    B --> C{Credential check}
    C -->|Unsuccessful| D[Reject or retry authentication]
    C -->|Successful| E[Connect MetaMask wallet]
    E --> F[Create or join chat session]
    F --> G[Prepare cryptographic session data]
    G --> H[Encrypt and exchange messages]
    H --> I[Generate or verify chat/session hashes]
    I --> J[Blockchain interaction on Sepolia, if required]
    J --> K[Transaction and gas handling]
    K --> L[Continue chat session]
```

*Conceptual workflow based on project details shared. It is not a verified trace of the original source code.*

## ⚙️ Technology and Concepts

| Area | Reported technology / concept | Notes |
|---|---|---|
| Application | Browser-based dApp | Original framework is not preserved |
| Blockchain | Ethereum Sepolia testnet | Test network, not mainnet |
| Wallet | MetaMask | Wallet connection / Web3 interaction |
| Cryptography | Public/private-key cryptography | Exact algorithm and protocol unknown |
| Authentication | Government-certified credentials | Exact provider and verification flow unknown |
| Integrity | Chat/session hashing | Hash function and data format unknown |
| Transactions | Sepolia test ETH and gas | Exact contract and transaction purpose unknown |

## 🔒 Security Notes

- Never publish private keys, wallet seed phrases, passwords, API secrets, or personal identity documents.
- A public key can be shared; a private key must remain secret.
- Hashing is a one-way integrity primitive, not a replacement for encryption.
- Government credentials should be verified through a trusted provider, with data minimization. Avoid storing raw identity records on public chains.
- Sepolia ETH is testnet currency and is not intended to have real-world monetary value.
- This documentation does not claim that the original application underwent a security audit.

## 👥 Team Run(g)ta

KAPS represents the initials of the team members:

- **K** — Karan Singh Kalsi
- **A** — Anurag Shrivastava
- **P** — Prabhat Raj Rai
- **S** — Shashank Shrivastava

Institution: Rungta College of Engineering & Technology, Bhilai.

See [team/TEAM.md](team/TEAM.md) for team and event details.

## 🚀 Running the Project

The original source code and dependency files are unavailable, so this documentation repository does **not** contain a runnable application or verified installation commands. If source code, a demo link, or build instructions are recovered, add them here.

## 🔭 Future Scope

- Privacy-preserving digital identity verification
- Secure key exchange and authenticated encryption
- Forward secrecy and key rotation
- Reliable decentralized or peer-to-peer message delivery
- Minimal on-chain data with privacy-preserving off-chain messaging
- Wallet UX, transaction clarity, and gas-fee handling
- Threat modeling, security testing, and independent audit
- Responsive UI, accessibility, and deployment documentation

## 🙏 Acknowledgements

Developed by Team Run(g)ta for the Web3 track at **Hack-A-Sol 3.0, IIIT Naya Raipur**.

---

**Portfolio note:** This is a documentation archive of a past hackathon project. It should not be presented as a currently running product or a verified reconstruction of the original code.
