package org.bankmanagementapp.repository;

import java.util.List;
import java.util.Optional;

import org.bankmanagementapp.entity.Account;
import org.bankmanagementapp.entity.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {

	Optional<Account> findByAccountNumber(String senderAccountNumber);

	List<Account> findByBankBankId(Integer bankId);

	List<Account> findByAccountType(AccountType accountType);

	List<Account> findByBalanceGreaterThan(Double amount);

	boolean existsByBankBankId(Integer bankId);

	boolean existsByAccountNumber(String accountNumber);

}
