package com.yashshree.payflow.controller;

import com.yashshree.payflow.dto.TransactionRequestDTO;
import com.yashshree.payflow.dto.TransactionResponseDTO;
import com.yashshree.payflow.entity.Transaction;
import com.yashshree.payflow.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService) {

        this.transactionService = transactionService;
    }

    // ==========================================
    // CREATE TRANSACTION
    // ==========================================

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> createTransaction(
            @Valid @RequestBody TransactionRequestDTO request,
            Authentication authentication) {

        // Sender is taken from the logged-in user's JWT
        String senderEmail = authentication.getName();

        Transaction transaction =
                transactionService.createTransaction(
                        senderEmail,
                        request.getReceiverEmail(),
                        request.getAmount()
                );

        return ResponseEntity.ok(
                convertToResponse(transaction)
        );
    }

    // ==========================================
    // GET TRANSACTION BY ID
    // ==========================================

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> getTransactionById(
            @PathVariable Long id) {

        Transaction transaction =
                transactionService.getTransactionById(id);

        return ResponseEntity.ok(
                convertToResponse(transaction)
        );
    }

    // ==========================================
    // GET MY TRANSACTION HISTORY
    // ==========================================

    @GetMapping("/history")
    public ResponseEntity<List<TransactionResponseDTO>> getMyTransactions(
            Authentication authentication) {

        String email = authentication.getName();

        List<TransactionResponseDTO> transactions =
                transactionService
                        .getUserTransactions(email)
                        .stream()
                        .map(this::convertToResponse)
                        .toList();

        return ResponseEntity.ok(transactions);
    }

    // ==========================================
    // CONVERT ENTITY → RESPONSE DTO
    // ==========================================

    private TransactionResponseDTO convertToResponse(
            Transaction transaction) {

        return TransactionResponseDTO.builder()
                .id(transaction.getId())
                .senderEmail(transaction.getSenderEmail())
                .receiverEmail(transaction.getReceiverEmail())
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .transactionReference(
                        transaction.getTransactionReference()
                )
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}