package com.elmaghraby.wallet;

import com.elmaghraby.wallet.exception.InsufficientBalanceException;
import com.elmaghraby.wallet.exception.WalletNotFoundException;
import com.elmaghraby.wallet.model.Money;
import com.elmaghraby.wallet.model.Transaction;
import com.elmaghraby.wallet.model.User;
import com.elmaghraby.wallet.model.Wallet;
import com.elmaghraby.wallet.repository.InMemoryWalletRepository;
import com.elmaghraby.wallet.repository.WalletRepository;
import com.elmaghraby.wallet.service.TransferService;
import com.elmaghraby.wallet.strategy.FeeStrategy;
import com.elmaghraby.wallet.strategy.StandardFee;

import java.math.BigDecimal;

/**
 * Entry point demonstrating end-to-end wallet operations, fee calculation,
 * audit trail logging, and business exception handling.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Wire dependencies (Dependency Injection into TransferService)
        WalletRepository repository = new InMemoryWalletRepository();
        FeeStrategy standardFee = new StandardFee(new BigDecimal("0.01")); // 1% fee
        TransferService transferService = new TransferService(repository, standardFee);

        // 2. Create users and their corresponding wallets
        User alice = new User("U-1", "Alice", "01000000001");
        User bob = new User("U-2", "Bob", "01000000002");

        Wallet aliceWallet = new Wallet("W-101", alice);
        Wallet bobWallet = new Wallet("W-102", bob);

        repository.save(aliceWallet);
        repository.save(bobWallet);

        System.out.println("=== Initial State ===");
        printBalances(aliceWallet, bobWallet);

        // 3. Deposit funds into Alice's wallet
        System.out.println("\n=== 1. Deposit 1000.00 to Alice ===");
        transferService.deposit("W-101", Money.of(new BigDecimal("1000.00")) );
        printBalances(aliceWallet, bobWallet);

        // 4. Transfer 200.00 from Alice to Bob (200.00 + 2.00 fee = 202.00 debited from Alice)
        System.out.println("\n=== 2. Transfer 200.00 from Alice to Bob (1% Fee) ===");
        Transaction transferTx = transferService.transfer("W-101", "W-102", Money.of(new BigDecimal("200.00")) );
        System.out.println("Completed: " + transferTx);
        printBalances(aliceWallet, bobWallet);

        // 5. Withdraw 50.00 from Bob's wallet
        System.out.println("\n=== 3. Withdraw 50.00 from Bob ===");
        transferService.withdraw("W-102", Money.of(new BigDecimal("50.00")) );
         printBalances(aliceWallet, bobWallet);

        // 6. Edge Case 1: Insufficient balance (must throw and log a FAILED transaction)
        System.out.println("\n=== 4. Edge Case: Overdraft Attempt from Bob ===");
        try {
            transferService.withdraw("W-102", Money.of(new BigDecimal("5000.00")) );
        } catch (InsufficientBalanceException e) {
            System.out.println("Blocked as expected -> " + e.getMessage());
        }

        // 7. Edge Case 2: Non-existent wallet ID
        System.out.println("\n=== 5. Edge Case: Unknown Wallet Lookup ===");
        try {
            transferService.deposit("W-999", Money.of(new BigDecimal("100.00")) );
        } catch (WalletNotFoundException e) {
            System.out.println("Blocked as expected -> " + e.getMessage());
        }

        // 8. Print immutable audit logs for both wallets
        System.out.println("\n=== Alice's Transaction Ledger ===");
        aliceWallet.getTransactions().forEach(System.out::println);

        System.out.println("\n=== Bob's Transaction Ledger (Notice the FAILED attempt) ===");
        bobWallet.getTransactions().forEach(System.out::println);
    }

    private static void printBalances(Wallet w1, Wallet w2) {
        System.out.println(w1);
        System.out.println(w2);
    }
}