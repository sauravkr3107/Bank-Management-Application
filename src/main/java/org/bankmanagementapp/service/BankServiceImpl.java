package org.bankmanagementapp.service;

import java.util.List;
import java.util.Optional;

import org.bankmanagementapp.dto.ResponseStructure;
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

@Service
public class BankServiceImpl implements BankService {
	
	@Autowired
	private BankRepository bankRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Override
	public ResponseEntity<ResponseStructure<Bank>> saveBank(Bank bank) {
		
		if (bankRepository.existsByIfsc(bank.getIfsc())) {
			throw new DuplicateRecordException("IFSC code already exists");
		}
		
		if (bankRepository.existsByContact(bank.getContact())) {
			throw new DuplicateRecordException("Contact number already exists");
		}
		
		if (bank.getContact() == null || !bank.getContact().matches("\\d{10}")) {
			throw new IllegalArgumentException("Contact number must be exactly 10 digits");
		}
		
		if (bank.getAddress() == null) {
			throw new IllegalArgumentException("Address is mandatory");
		}
		
		if (bank.getAddress().getPincode() == null || !bank.getAddress().getPincode().matches("\\d{6}")) {
			throw new IllegalArgumentException("Pincode must be exactly 6 digits");
		}
		
		Bank savedBank = bankRepository.save(bank);
		
		ResponseStructure<Bank> response = new ResponseStructure<Bank>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Bank created successfully");
		response.setData(savedBank);
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Bank>>> getAllBanks() {
		
		List<Bank> banks = bankRepository.findAll();
		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();
		
		if (!banks.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All records retrieved from Database");
			response.setData(banks);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Bank>> getBankById(Integer bankId) {
	    
		Optional<Bank> bank = bankRepository.findById(bankId);
		ResponseStructure<Bank> response = new ResponseStructure<Bank>();
		
		if (bank.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank record found successfully");
			response.setData(bank.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Bank Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<String>> deleteBank(Integer bankId) {
		
		Optional<Bank> bank = bankRepository.findById(bankId);
		ResponseStructure<String> response = new ResponseStructure<String>();
		
		if (bank.isPresent()) {
			
			if (accountRepository.existsByBankBankId(bankId)) {
				throw new IllegalArgumentException("Bank cannot be deleted because account already exists");
			}
			
			bankRepository.delete(bank.get());
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank record deleted successfully");
			response.setData("Success");
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Bank Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Page<Bank>>> getBankByPaginationAndSorting(Integer pageNumber,
			Integer pageSize, String fieldName) {
		
		Page<Bank> pages = bankRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(fieldName).descending()));
		ResponseStructure<Page<Bank>> response = new ResponseStructure<Page<Bank>>();
		
		if (!pages.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved from the respective Database");
			response.setData(pages);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Bank>> getBankByIfsc(String ifsc) {
		
		Optional<Bank> bank = bankRepository.findByIfsc(ifsc);
		ResponseStructure<Bank> response = new ResponseStructure<Bank>();
		
		if (bank.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Bank record found successfully");
			response.setData(bank.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByAddressId(Integer addressId) {
		
		List<Bank> bank = bankRepository.findByAddressAddressId(addressId);
		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();
		
		if (!bank.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(bank);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Address Id not found in Database");
		}
		
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByCity(String city) {
		
		List<Bank> bank = bankRepository.findByAddressCity(city);
		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();
		
		if (!bank.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(bank);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByContact(String contact) {
		
		List<Bank> bank = bankRepository.findByContact(contact);
		ResponseStructure<List<Bank>> response = new ResponseStructure<List<Bank>>();
		
		if (!bank.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(bank);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}
}
