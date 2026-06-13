package com.oracle.digitalbankappbackend.web;

import com.oracle.digitalbankappbackend.dtos.AccountHistoryDTO;
import com.oracle.digitalbankappbackend.dtos.AccountOperationDTO;
import com.oracle.digitalbankappbackend.dtos.BankAccountDTO;
import com.oracle.digitalbankappbackend.entities.AccountOperation;
import com.oracle.digitalbankappbackend.entities.BankAccount;
import com.oracle.digitalbankappbackend.services.BankAccountService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author {ANAS DR}
 **/

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class BankAccountRestController {
    private BankAccountService bankAccountService;

    @GetMapping("/accounts/{accountId}")
    public BankAccountDTO getBankAccount (@PathVariable Long accountId) {
        return bankAccountService.getBankAccount(accountId);
    }

    @GetMapping("/accounts")
    public List<BankAccountDTO> listBankAccounts() {
        return bankAccountService.bankAccountList();
    }

    @GetMapping("/accounts/{accountId}/operations")
    public List<AccountOperationDTO> getHistory(@PathVariable Long accountId) {
        return bankAccountService.accountHistory(accountId);
    }

    @GetMapping("/accounts/{accountId}/pageOperations")
    public AccountHistoryDTO getHistory(@PathVariable Long accountId, @RequestParam(name = "page",defaultValue = "0") int page, @RequestParam(name = "size", defaultValue = "5") int size) {
        return bankAccountService.getAccountHistory(accountId,page,size);

    }

}
