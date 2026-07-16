package org.bankmanagementapp.service;

import java.util.List;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.dto.TransferRequest;
import org.bankmanagementapp.entity.Account;
import org.bankmanagementapp.entity.AccountType;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface AccountService {

	ResponseEntity<ResponseStructure<Account>> saveAccount(Account account);
	
	ResponseEntity<ResponseStructure<List<Account>>> getAllAccounts();
	
	ResponseEntity<ResponseStructure<Account>> getAccountById(Integer accountId);
	
	ResponseEntity<ResponseStructure<String>> deleteAccount(Integer accountId);
	
	ResponseEntity<ResponseStructure<Account>> depositAmount(String accountNumber, Double amount);
	
	ResponseEntity<ResponseStructure<Account>> withdrawAmount(String accountNumber, Double amount);
	
	ResponseEntity<ResponseStructure<Account>> transferAmount(TransferRequest request);
	
	ResponseEntity<ResponseStructure<List<Account>>> getAccountByBankId(Integer bankId);
	
	ResponseEntity<ResponseStructure<List<Account>>> getAccountByType(AccountType accounttype);
	
	ResponseEntity<ResponseStructure<List<Account>>> getAccountByBalanceGreaterThanValue(Double amount);
	
	ResponseEntity<ResponseStructure<Page<Account>>> getAccountByPaginationAndSorting(Integer pageNumber, Integer pageSize, String fieldName);
}
