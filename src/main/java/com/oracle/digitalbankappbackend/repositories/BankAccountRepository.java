package com.oracle.digitalbankappbackend.repositories;

import com.oracle.digitalbankappbackend.entities.BankAccount;
import org.hibernate.boot.jaxb.mapping.spi.JaxbPersistentAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author {ANAS DR}
 **/
public interface BankAccountRepository extends JpaRepository<BankAccount,Long> {

}
