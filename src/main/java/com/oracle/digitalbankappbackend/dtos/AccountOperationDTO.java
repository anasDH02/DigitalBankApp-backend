package com.oracle.digitalbankappbackend.dtos;

import com.oracle.digitalbankappbackend.entities.BankAccount;
import com.oracle.digitalbankappbackend.enums.OperationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author {ANAS DR}
 **/

@Data
public class AccountOperationDTO {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date operationDate;
    private double amount;
    private OperationType type;
    private String description;

}
