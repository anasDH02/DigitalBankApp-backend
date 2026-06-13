package com.oracle.digitalbankappbackend.services;

import com.oracle.digitalbankappbackend.dtos.*;
import com.oracle.digitalbankappbackend.entities.BankAccount;
import com.oracle.digitalbankappbackend.entities.CurrentAccount;
import com.oracle.digitalbankappbackend.entities.Customer;
import com.oracle.digitalbankappbackend.entities.SavingAccount;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
public interface BankAccountService {
    CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId);
    SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId);
    List<CustomerDTO> listCustomers();
    BankAccountDTO getBankAccount(Long accountId);
    void debit(Long accountId, double amount, String description);
    void credit(Long accountId, double amount, String description);
    void transfer(Long accountIdSource, Long accountIdDestination, double amount);
    List<BankAccountDTO> bankAccountList();

    CustomerDTO getCustomer(Long customerId);

    CustomerDTO updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(Long customerId);

    List<AccountOperationDTO> accountHistory(Long accountId);

    AccountHistoryDTO getAccountHistory(Long accountId, int page, int size);


    List<CustomerDTO> searchCustomers(String keyword);
}
