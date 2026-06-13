package com.oracle.digitalbankappbackend.dtos;


import com.oracle.digitalbankappbackend.enums.AccountStatus;

import lombok.Data;

import java.util.Date;


/**
 * @author {ANAS DR}
 **/

@Data
public class SavingBankAccountDTO extends BankAccountDTO{

    private Long id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;
    private double interestRate;
}
