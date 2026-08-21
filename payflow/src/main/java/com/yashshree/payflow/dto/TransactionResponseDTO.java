package com.yashshree.payflow.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponseDTO {

    private Long id;

    private String senderEmail;

    private String receiverEmail;

    private BigDecimal amount;

    private String status;

    private String transactionReference;

    private LocalDateTime createdAt;
}