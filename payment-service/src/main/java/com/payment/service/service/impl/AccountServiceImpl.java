package com.payment.service.service.impl;

import org.springframework.stereotype.Service;

import com.payment.service.dto.AccountRequestDTO;
import com.payment.service.repository.AccountRepository;
import com.payment.service.service.IAccountService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private final AccountRepository accountRepository;

    @Override
    public void createAccount(AccountRequestDTO accountRequestDTO) {
        var account = new com.payment.service.model.Account(accountRequestDTO);
        accountRepository.save(account);
    }
    
}
