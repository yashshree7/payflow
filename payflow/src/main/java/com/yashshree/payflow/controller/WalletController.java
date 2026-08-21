package com.yashshree.payflow.controller;

import com.yashshree.payflow.entity.Wallet;
import com.yashshree.payflow.service.WalletService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    // ==========================================
    // CREATE WALLET
    // ==========================================

    @PostMapping
    public ResponseEntity<Wallet> createWallet(
            @Valid @RequestBody CreateWalletRequest request) {

        Wallet wallet = walletService.createWallet(
                request.getUserEmail()
        );

        return ResponseEntity.ok(wallet);
    }

    // ==========================================
    // GET WALLET / BALANCE
    // ==========================================

    @GetMapping("/{userEmail}")
    public ResponseEntity<Wallet> getWallet(
            @PathVariable String userEmail) {

        Wallet wallet = walletService.getWalletByUserEmail(userEmail);

        return ResponseEntity.ok(wallet);
    }

    // ==========================================
    // ADD BALANCE
    // ==========================================

    @PutMapping("/{userEmail}/add")
    public ResponseEntity<Wallet> addBalance(
            @PathVariable String userEmail,
            @Valid @RequestBody AmountRequest request) {

        Wallet wallet = walletService.addBalance(
                userEmail,
                request.getAmount()
        );

        return ResponseEntity.ok(wallet);
    }

    // ==========================================
    // DEDUCT BALANCE
    // ==========================================

    @PutMapping("/{userEmail}/deduct")
    public ResponseEntity<Wallet> deductBalance(
            @PathVariable String userEmail,
            @Valid @RequestBody AmountRequest request) {

        Wallet wallet = walletService.deductBalance(
                userEmail,
                request.getAmount()
        );

        return ResponseEntity.ok(wallet);
    }

    // ==========================================
    // CREATE WALLET REQUEST
    // ==========================================

    public static class CreateWalletRequest {

        @NotBlank(message = "User email is required")
        private String userEmail;

        public String getUserEmail() {
            return userEmail;
        }

        public void setUserEmail(String userEmail) {
            this.userEmail = userEmail;
        }
    }

    // ==========================================
    // AMOUNT REQUEST
    // ==========================================

    public static class AmountRequest {

        @DecimalMin(
                value = "0.01",
                message = "Amount must be greater than 0"
        )
        private BigDecimal amount;

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }
}