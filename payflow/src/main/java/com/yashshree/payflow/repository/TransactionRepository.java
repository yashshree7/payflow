package com.yashshree.payflow.repository;

import com.yashshree.payflow.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySenderEmail(String senderEmail);

    List<Transaction> findByReceiverEmail(String receiverEmail);

    List<Transaction> findBySenderEmailOrReceiverEmail(
            String senderEmail,
            String receiverEmail
    );

    boolean existsByTransactionReference(String transactionReference);
}