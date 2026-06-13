package com.oracle.digitalbankappbackend.repositories;

import com.oracle.digitalbankappbackend.entities.AccountOperation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
public interface AccountOperationRepository extends JpaRepository<AccountOperation,Long> {
    List<AccountOperation> findByBankAccountId(Long accountId);
    Page<AccountOperation> findByBankAccountId(Long accountId, Pageable pageable);
}
