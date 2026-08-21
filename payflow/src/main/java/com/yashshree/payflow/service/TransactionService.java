package com.yashshree.payflow.service;

import com.yashshree.payflow.entity.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(
            String senderEmail,
            String receiverEmail,
            java.math.BigDecimal amount
    );

    Transaction getTransactionById(Long id);

    List<Transaction> getUserTransactions(String email);
}