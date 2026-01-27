package com.hcl.NewBankingApi.Controller;

import com.hcl.NewBankingApi.Dto.AccountDto;
import com.hcl.NewBankingApi.Service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount( @RequestBody AccountDto accountDto)
    {
        AccountDto account = accountService.createAccount(accountDto);

        return new ResponseEntity<>(account,HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public  ResponseEntity<AccountDto> getAccountByID(@PathVariable Long id)
    {
        AccountDto accountByID = accountService.getAccountByID(id);

        return new ResponseEntity<>(accountByID, HttpStatus.OK);
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit( @PathVariable Long id ,
                                               @RequestBody Map<String, Double> request)
    {
            Double amount = request.get("amount");
        AccountDto deposit = accountService.deposit(id, amount);

        return  new ResponseEntity<>(deposit, HttpStatus.OK);
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id ,
                                               @RequestBody Map<String, Double> request)
    {
        Double amount = request.get("amount");

        AccountDto withdraw = accountService.withdraw(id, amount);

        return  new ResponseEntity<>(withdraw, HttpStatus.OK);
    }

    @GetMapping("/allAccount")
    public  ResponseEntity<List<AccountDto>> getAllAccount()
    {
        List<AccountDto> allAccount = accountService.getAllAccount();

        return new ResponseEntity<>(allAccount, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id )
    {
        accountService.deleteAccount(id);

        return ResponseEntity.ok("Your account is deleted successfully");
    }
}
