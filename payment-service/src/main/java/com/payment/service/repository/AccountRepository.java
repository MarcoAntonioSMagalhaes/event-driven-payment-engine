package com.payment.service.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.payment.service.model.Account;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    
    Account findByAccountNumber(String accountNumber);
    
}
