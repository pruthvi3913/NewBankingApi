package com.hcl.NewBankingApi.AccountMapper;

import com.hcl.NewBankingApi.Dto.AccountDto;
import com.hcl.NewBankingApi.Entity.Account;

public class AccountMapper {


    public  static  Account mapToEntity(AccountDto accountDto)
    {
        Account account = new Account(

               accountDto.id(),
                accountDto.accountHolderName(),
                accountDto.balance()
        );

        return account;
    }

    public  static  AccountDto mapToDto(Account account)
    {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );

        return accountDto;
    }

}
