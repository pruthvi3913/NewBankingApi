package com.hcl.NewBankingApi.Dto;


import lombok.*;


public record AccountDto(Long id,
                         String accountHolderName,
                         Double balance)
{

}



