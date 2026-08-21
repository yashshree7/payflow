package com.yashshree.payflow.service.impl;

import com.yashshree.payflow.entity.Transaction;
import com.yashshree.payflow.entity.Wallet;
import com.yashshree.payflow.repository.TransactionRepository;
import com.yashshree.payflow.repository.WalletRepository;
import com.yashshree.payflow.service.TransactionService;
import com.yashshree.payflow.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;

    public TransactionServiceImpl(
            TransactionRepository transactionRepository,
            WalletRepository walletRepository) {

        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
    }

    @Override
    @Transactional
    public Transaction createTransaction(
            String senderEmail,
            String receiverEmail,
            BigDecimal amount) {

        // Prevent self-transfer
        if (senderEmail.equalsIgnoreCase(receiverEmail)) {
            throw new IllegalArgumentException(
                    "Cannot transfer money to yourself"
            );
        }

        // Find sender wallet
        Wallet senderWallet = walletRepository
                .findByUserEmail(senderEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sender wallet not found for user: "
                                        + senderEmail
                        )
                );

        // Find receiver wallet
        Wallet receiverWallet = walletRepository
                .findByUserEmail(receiverEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Receiver wallet not found for user: "
                                        + receiverEmail
                        )
                );

        // Check sufficient balance
        if (senderWallet.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                    "Insufficient wallet balance"
            );
        }

        // Deduct from sender
        senderWallet.setBalance(
                senderWallet.getBalance().subtract(amount)
        );

        // Add to receiver
        receiverWallet.setBalance(
                receiverWallet.getBalance().add(amount)
        );

        // Save updated wallets
        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        // Generate transaction reference
        String transactionReference =
                "TXN-" + UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        // Create transaction record
        Transaction transaction = Transaction.builder()
                .senderEmail(senderEmail)
                .receiverEmail(receiverEmail)
                .amount(amount)
                .status("SUCCESS")
                .transactionReference(transactionReference)
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction getTransactionById(Long id) {

        return transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Transaction not found with ID: " + id
                        )
                );
    }

    @Override
    public List<Transaction> getUserTransactions(String email) {

        return transactionRepository
                .findBySenderEmailOrReceiverEmail(email, email);
    }
}