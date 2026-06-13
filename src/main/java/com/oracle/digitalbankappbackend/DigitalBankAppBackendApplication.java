package com.oracle.digitalbankappbackend;

import com.oracle.digitalbankappbackend.entities.AccountOperation;
import com.oracle.digitalbankappbackend.entities.CurrentAccount;
import com.oracle.digitalbankappbackend.entities.Customer;
import com.oracle.digitalbankappbackend.entities.SavingAccount;
import com.oracle.digitalbankappbackend.enums.AccountStatus;
import com.oracle.digitalbankappbackend.enums.OperationType;
import com.oracle.digitalbankappbackend.repositories.AccountOperationRepository;
import com.oracle.digitalbankappbackend.repositories.BankAccountRepository;
import com.oracle.digitalbankappbackend.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.stream.Stream;

@SpringBootApplication
public class DigitalBankAppBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigitalBankAppBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository customerRepository, BankAccountRepository bankAccountRepository, AccountOperationRepository accountOperationRepository) {
        return args -> {
            Stream.of("hassan","yassine","aicha").forEach(name -> {
                Customer customer = new Customer();
                customer.setName(name);
                customer.setEmail(name+"@gmail.com");
                customerRepository.save(customer);
            });
            customerRepository.findAll().forEach(cust->{
                CurrentAccount currentAccount =new CurrentAccount();
                currentAccount.setBalance(Math.random()*90000);
                currentAccount.setCreatedAt(new Date());
                currentAccount.setStatus(AccountStatus.CREATED);
                currentAccount.setCustomer(cust);
                currentAccount.setOverDraft(90000);
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount =new SavingAccount();
                savingAccount.setBalance(Math.random()*90000);
                savingAccount.setCreatedAt(new Date());
                savingAccount.setStatus(AccountStatus.CREATED);
                savingAccount.setCustomer(cust);
                savingAccount.setInterestRate(5.5);
                bankAccountRepository.save(savingAccount);
            });

            bankAccountRepository.findAll().forEach(acc->{
                for(int i =0; i<10; i++) {
                    AccountOperation accountOperation = new AccountOperation();
                    accountOperation.setOperationDate(new Date());
                    accountOperation.setAmount(Math.random()*12000);
                    accountOperation.setType(OperationType.DEBIT);
                    accountOperation.setBankAccount(acc);
                    accountOperation.setDescription("débit");
                    accountOperationRepository.save(accountOperation);
                }
            });
        };

    }
}
