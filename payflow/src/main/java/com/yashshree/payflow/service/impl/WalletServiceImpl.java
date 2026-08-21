package com.yashshree.payflow.service.impl;

import com.yashshree.payflow.entity.Wallet;
import com.yashshree.payflow.exception.DuplicateResourceException;
import com.yashshree.payflow.exception.ResourceNotFoundException;
import com.yashshree.payflow.repository.WalletRepository;
import com.yashshree.payflow.service.WalletService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    // ==========================================
    // CREATE WALLET
    // ==========================================

    @Override
    public Wallet createWallet(String userEmail) {

        if (walletRepository.existsByUserEmail(userEmail)) {
            throw new DuplicateResourceException(
                    "Wallet already exists for user: " + userEmail
            );
        }

        Wallet wallet = Wallet.builder()
                .userEmail(userEmail)
                .balance(BigDecimal.ZERO)
                .build();

        return walletRepository.save(wallet);
    }

    // ==========================================
    // GET WALLET
    // ==========================================

    @Override
    public Wallet getWalletByUserEmail(String userEmail) {

        return walletRepository.findByUserEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Wallet not found for user: " + userEmail
                        )
                );
    }

    // ==========================================
    // ADD BALANCE
    // ==========================================

    @Override
    @Transactional
    public Wallet addBalance(
            String userEmail,
            BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        Wallet wallet = getWalletByUserEmail(userEmail);

        wallet.setBalance(
                wallet.getBalance().add(amount)
        );

        return walletRepository.save(wallet);
    }

    // ==========================================
    // DEDUCT BALANCE
    // ==========================================

    @Override
    @Transactional
    public Wallet deductBalance(
            String userEmail,
            BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        Wallet wallet = getWalletByUserEmail(userEmail);

        // Check sufficient balance
        if (wallet.getBalance().compareTo(amount) < 0) {

            throw new IllegalArgumentException(
                    "Insufficient wallet balance"
            );
        }

        wallet.setBalance(
                wallet.getBalance().subtract(amount)
        );

        return walletRepository.save(wallet);
    }
}