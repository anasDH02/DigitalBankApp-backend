package com.oracle.digitalbankappbackend.dtos;

import lombok.Data;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
@Data
public class AccountHistoryDTO {
    private Long accountId;
    private double balance;
    private int currentPage;
    private int totalPages;
    private int pageSize;
    private List<AccountOperationDTO> accountOperationDTOS;
}
