# Mini-Wallet & Ledger Core

## System Architecture (UML)

```mermaid
classDiagram
    class TransactionType {
        <<enumeration>>
        DEPOSIT
        WITHDRAW
        TRANSFER
    }

    class TransactionStatus {
        <<enumeration>>
        COMPLETED
        FAILED
    }

    class User {
        -String id
        -String name
        -String phoneNumber
        +User(id, name, phoneNumber)
        +getId() String
        +getName() String
        +getPhoneNumber() String
    }

    class Wallet {
        -String walletId
        -User owner
        -BigDecimal balance
        -List~Transaction~ transactions
        +Wallet(walletId, owner)
        +deposit(amount) void
        +withdraw(amount) void
        +addTransaction(tx) void
        +getWalletId() String
        +getOwner() User
        +getBalance() BigDecimal
        +getTransactions() List~Transaction~
    }

    class Transaction {
        -String id
        -String fromWalletId
        -String toWalletId
        -BigDecimal amount
        -BigDecimal fee
        -TransactionType type
        -TransactionStatus status
        -LocalDateTime timestamp
    }

    class FeeStrategy {
        <<interface>>
        +calculateFee(amount) BigDecimal
    }

    class StandardFee {
        -BigDecimal rate
        +calculateFee(amount) BigDecimal
    }

    class VipFee {
        +calculateFee(amount) BigDecimal
    }

    class WalletRepository {
        <<interface>>
        +save(wallet) void
        +findById(walletId) Optional~Wallet~
        +findAll() List~Wallet~
    }

    class InMemoryWalletRepository {
        -Map~String, Wallet~ storage
    }

    class TransferService {
        -WalletRepository walletRepository
        -FeeStrategy feeStrategy
        +deposit(walletId, amount) Transaction
        +withdraw(walletId, amount) Transaction
        +transfer(fromId, toId, amount) Transaction
    }

    User "1" *-- "1" Wallet : owns
    Wallet "1" o-- "0..*" Transaction : history
    Transaction --> TransactionType
    Transaction --> TransactionStatus
    FeeStrategy <|.. StandardFee
    FeeStrategy <|.. VipFee
    WalletRepository <|.. InMemoryWalletRepository
    TransferService --> WalletRepository : depends on
    TransferService --> FeeStrategy : depends on
    TransferService ..> Transaction : creates
```