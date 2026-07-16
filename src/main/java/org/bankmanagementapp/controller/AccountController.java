package org.bankmanagementapp.controller;

import java.util.List;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.dto.TransferRequest;
import org.bankmanagementapp.entity.Account;
import org.bankmanagementapp.entity.AccountType;
import org.bankmanagementapp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {

	@Autowired
	private AccountService accountService;

	@PostMapping
	public ResponseEntity<ResponseStructure<Account>> saveAccount(@RequestBody Account account) {
		return accountService.saveAccount(account);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Account>>> getAllAccounts() {
		return accountService.getAllAccounts();
	}

	@GetMapping("/accountId/{accountId}")
	public ResponseEntity<ResponseStructure<Account>> getAccountById(@PathVariable Integer accountId) {
		return accountService.getAccountById(accountId);
	}

	@DeleteMapping("/accountId/{accountId}")
	public ResponseEntity<ResponseStructure<String>> deleteAccount(@PathVariable Integer accountId) {
		return accountService.deleteAccount(accountId);
	}

	@PostMapping("/accountNumber/{accountNumber}/deposit/{amount}")
	public ResponseEntity<ResponseStructure<Account>> depositAmount(@PathVariable String accountNumber,
			@PathVariable Double amount) {
		return accountService.depositAmount(accountNumber, amount);
	}

	@PostMapping("/accountNumber/{accountNumber}/withdraw/{amount}")
	public ResponseEntity<ResponseStructure<Account>> withdrawAmount(@PathVariable String accountNumber,
			@PathVariable Double amount) {
		return accountService.withdrawAmount(accountNumber, amount);
	}

	@PostMapping("/transfer")
	public ResponseEntity<ResponseStructure<Account>> transferAmount(@RequestBody TransferRequest request) {
		return accountService.transferAmount(request);
	}

	@GetMapping("/bankId/{bankId}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBankId(@PathVariable Integer bankId) {
		return accountService.getAccountByBankId(bankId);
	}

	@GetMapping("/type/{accountType}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByType(@PathVariable AccountType accountType) {
		return accountService.getAccountByType(accountType);
	}

	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBalanceGreaterThanValue(@PathVariable Double amount) {
		return accountService.getAccountByBalanceGreaterThanValue(amount);
	}

	@GetMapping("/page/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Account>>> getAccountByPaginationAndSorting(@PathVariable Integer pageNumber,
			@PathVariable Integer pageSize, @PathVariable String fieldName) {
		return accountService.getAccountByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
}
