package com.hcl.NewBankingApi.Service;


import com.hcl.NewBankingApi.AccountMapper.AccountMapper;
import com.hcl.NewBankingApi.Dto.AccountDto;
import com.hcl.NewBankingApi.Entity.Account;
import com.hcl.NewBankingApi.Exception.AccountException;
import com.hcl.NewBankingApi.Repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImp implements AccountService{


    private AccountRepository accountRepository;

    public AccountServiceImp(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {

        Account account = AccountMapper.mapToEntity(accountDto);
        Account  createAccount = accountRepository.save(account);
        return AccountMapper.mapToDto(createAccount);
    }

    @Override
    public AccountDto getAccountByID(Long id) {


        Account getAccount = accountRepository.findById(id)
                .orElseThrow(() -> new AccountException("Account Does not exist"));


        return AccountMapper.mapToDto(getAccount);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountException("Account Does not exist"));

      Double total =   account.getBalance() + amount;
      account.setBalance(total);

        Account saveAccount = accountRepository.save(account);

        return AccountMapper.mapToDto(saveAccount);


    }




    @Override
    public AccountDto withdraw(Long id, double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountException("Account Does Not Exist"));

        if(account.getBalance() < amount)
        {
            throw  new RuntimeException("Insufficent Balance");
        }


       Double total =  account.getBalance() -amount ;

       account.setBalance(total);

        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccount() {

        List<Account> allAccount = accountRepository.findAll();

     return allAccount.stream().map(account -> AccountMapper.mapToDto(account))
                .collect(Collectors.toList());

    }

    @Override
    public AccountDto deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountException("Account Does not Exist"));

          accountRepository.deleteById(id);

          return AccountMapper.mapToDto(account);
    }
}
