package com.hcl.NewBankingApi.Exception;

public class AccountException extends  RuntimeException{


    public AccountException(String message)
    {
        super("Account does not exist");
    }
}
