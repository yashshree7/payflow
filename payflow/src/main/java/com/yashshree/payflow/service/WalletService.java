package com.yashshree.payflow.service;

import com.yashshree.payflow.entity.Wallet;

import java.math.BigDecimal;

public interface WalletService {

    Wallet createWallet(String userEmail);

    Wallet getWalletByUserEmail(String userEmail);

    Wallet addBalance(String userEmail, BigDecimal amount);

    Wallet deductBalance(String userEmail, BigDecimal amount);
}