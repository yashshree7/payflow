package com.yashshree.payflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who sends the money
    @NotBlank(message = "Sender email is required")
    @Column(nullable = false)
    private String senderEmail;

    // User who receives the money
    @NotBlank(message = "Receiver email is required")
    @Column(nullable = false)
    private String receiverEmail;

    // Transaction amount
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    // Transaction status
    @Column(nullable = false)
    private String status;

    // Unique reference for the transaction
    @Column(nullable = false, unique = true)
    private String transactionReference;

    // Time when transaction was created
    @Column(nullable = false)
    private LocalDateTime createdAt;
}