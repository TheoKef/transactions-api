package com.agileactors.transaction_api.repository;

import com.agileactors.transaction_api.entity.Account;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, UUID> {
}
