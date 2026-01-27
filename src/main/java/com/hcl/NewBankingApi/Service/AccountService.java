package com.hcl.NewBankingApi.Service;


import com.hcl.NewBankingApi.Dto.AccountDto;

import java.util.List;

public interface AccountService {


    public AccountDto createAccount(AccountDto accountDto);

    public AccountDto getAccountByID(Long id);

    public AccountDto deposit(Long id , double amount);

    public AccountDto withdraw(Long id , double amount);

    public List<AccountDto> getAllAccount();

    public AccountDto deleteAccount(Long id);




}