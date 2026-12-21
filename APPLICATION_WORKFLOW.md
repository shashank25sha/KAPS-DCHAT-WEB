# Application Workflow

This is a conceptual outline based on team recollection.

```mermaid
flowchart TD
    A[Open KAPS DCHAT WEB] --> B[Authenticate user]
    B --> C{Credential validation}
    C -->|Failed| D[Show error / retry]
    C -->|Passed| E[Connect MetaMask]
    E --> F[Create or join chat]
    F --> G[Prepare session cryptographic material]
    G --> H[Encrypt message]
    H --> I[Deliver message through messaging layer]
    I --> J[Create/check chat or session hash]
    J --> K[Blockchain transaction if needed]
    K --> L[Handle Sepolia confirmation and gas]
    L --> M[Continue session]
```

## Notes
- The exact original sequence is not verified.
- Message transport and persistence are unknown.
- Hashing and blockchain transactions do not provide message confidentiality by themselves.
- Wallet signing and credential verification are separate trust mechanisms.
