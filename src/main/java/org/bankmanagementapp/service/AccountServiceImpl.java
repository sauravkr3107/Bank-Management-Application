package org.bankmanagementapp.service;

import java.util.List;
import java.util.Optional;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.dto.TransferRequest;
import org.bankmanagementapp.entity.Account;
import org.bankmanagementapp.entity.AccountType;
import org.bankmanagementapp.entity.Bank;
import org.bankmanagementapp.exceptions.DuplicateRecordException;
import org.bankmanagementapp.exceptions.IdNotFoundException;
import org.bankmanagementapp.exceptions.NoRecordAvailableException;
import org.bankmanagementapp.repository.AccountRepository;
import org.bankmanagementapp.repository.BankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private BankRepository bankRepository;
	
	@Override
	public ResponseEntity<ResponseStructure<Account>> saveAccount(Account account) {
		if (account.getBank() == null || account.getBank().getBankId() == null) {
			throw new IllegalArgumentException("Bank ID is required");
		}
		if (account.getAccountNumber() == null || account.getAccountNumber().isBlank()
				|| account.getAccountType() == null || account.getBalance() == null || !Double.isFinite(account.getBalance())) {
			throw new IllegalArgumentException("Account number, account type and a valid balance are required");
		}
		
		if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
			throw new DuplicateRecordException("Account number already exists");
		}
		
		Integer bankId = account.getBank().getBankId();
		
		Optional<Bank> bank = bankRepository.findById(bankId);
		
	    if (bank.isPresent()) {
	    	account.setBank(bank.get());
	    }
	    else {
			throw new IdNotFoundException("Bank not found");
	    }
	    
	    if (account.getAccountType() == AccountType.SAVINGS && account.getBalance() < 1000) {
			throw new IllegalArgumentException("Minimum balance for Saving Account is 1000");
	    }
	    
	    if (account.getAccountType() == AccountType.CURRENT && account.getBalance() < 5000) {
			throw new IllegalArgumentException("Minimum balance for Current Account is 5000");
	    }
		
		Account savedAccount = accountRepository.save(account);
		ResponseStructure<Account> response = new ResponseStructure<Account>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Account created successfully");
		response.setData(savedAccount);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Account>>> getAllAccounts() {
		
		List<Account> accounts = accountRepository.findAll();
		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();
		
		if (!accounts.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(accounts);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Account>> getAccountById(Integer accountId) {
		
		Optional<Account> account = accountRepository.findById(accountId);
		ResponseStructure<Account> response = new ResponseStructure<Account>();
		
		if (account.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(account.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Account Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<String>> deleteAccount(Integer accountId) {
		
		Optional<Account> account = accountRepository.findById(accountId);
		ResponseStructure<String> response = new ResponseStructure<String>();
		
		if (account.isPresent()) {
			accountRepository.delete(account.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account record deleted successfully");
			response.setData("Success");
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Account Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Account>> depositAmount(String accountNumber, Double amount) {
		
		Optional<Account> opt = accountRepository.findByAccountNumber(accountNumber);
		ResponseStructure<Account> response = new ResponseStructure<Account>();
		
		if (!Double.isFinite(amount) || amount <= 0.0) {
			throw new IllegalArgumentException("Deposit amount must be greater than zero");
		}
		
		if (opt.isPresent()) {
			
			Account account = opt.get();
			account.setBalance(account.getBalance() + amount);
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Amount deposited successfully");
			response.setData(accountRepository.save(account));
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Account Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Account>> withdrawAmount(String accountNumber, Double amount) {
		
		Optional<Account> opt = accountRepository.findByAccountNumber(accountNumber);
		ResponseStructure<Account> response = new ResponseStructure<Account>();
		
		if (!Double.isFinite(amount) || amount <= 0.0) {
			throw new IllegalArgumentException("Withdraw amount must be greater than zero");
		}
		
		if (opt.isPresent()) {
			
			Account account = opt.get();
			
			if (account.getBalance() < amount) {
				throw new IllegalArgumentException("Insufficient balance");
			}
			
			account.setBalance(account.getBalance() - amount);
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Amount deducted successfully");
			response.setData(accountRepository.save(account));
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
		
	}

	@Transactional
	@Override
	public ResponseEntity<ResponseStructure<Account>> transferAmount(TransferRequest request) {
		
		if (request.getSenderAccountNumber() == null || request.getReceiverAccountNumber() == null) {
			throw new IllegalArgumentException("Sender and receiver account numbers are required");
		}
		if (request.getSenderAccountNumber().equals(request.getReceiverAccountNumber())) {
			throw new IllegalArgumentException("Sender and receiver accounts must be different");
		}
		Optional<Account> sender = accountRepository.findByAccountNumber(request.getSenderAccountNumber());
		
		Optional<Account> receiver = accountRepository.findByAccountNumber(request.getReceiverAccountNumber());
		
		ResponseStructure<Account> response = new ResponseStructure<Account>();
		
		if (request.getAmount() == null || !Double.isFinite(request.getAmount()) || request.getAmount() <= 0.0) {
			throw new IllegalArgumentException("Transfer amount should be greater than zero");
		}
		
		if (sender.isEmpty() || receiver.isEmpty()) {
			throw new NoRecordAvailableException("No record found in Database");
		}

		if (sender.get().getBalance() < request.getAmount()) {
			throw new IllegalArgumentException("Insufficient balance");
		}
		
		sender.get().setBalance(sender.get().getBalance() - request.getAmount());
		receiver.get().setBalance(receiver.get().getBalance() + request.getAmount());

		accountRepository.save(sender.get());
		accountRepository.save(receiver.get());

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Amount transferred successfully");
		response.setData(sender.get());

		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBankId(Integer bankId) {
		
		List<Account> account = accountRepository.findByBankBankId(bankId);
		
		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();
		
		if (!account.isEmpty()) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account retrieved successfully");
			response.setData(account);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByType(AccountType accountType) {
		
		List<Account> account = accountRepository.findByAccountType(accountType);
		
		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();
		
		if (!account.isEmpty()) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account retrieved successfully");
			response.setData(account);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
		
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBalanceGreaterThanValue(Double amount) {
		
		List<Account> account = accountRepository.findByBalanceGreaterThan(amount);
		
		ResponseStructure<List<Account>> response = new ResponseStructure<List<Account>>();
		
		if (!account.isEmpty()) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Account retrieved successfully");
			response.setData(account);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Page<Account>>> getAccountByPaginationAndSorting(Integer pageNumber, Integer pageSize,
			String fieldName) {
		
		Page<Account> page = accountRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName).descending()));
		
		ResponseStructure<Page<Account>> response = new ResponseStructure<Page<Account>>();
		
		if (!page.isEmpty()) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved from the respective page");
			response.setData(page);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Data not available to be displayed");
		}
	}

}
