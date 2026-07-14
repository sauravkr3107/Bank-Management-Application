package org.bankmanagementapp.controller;

import java.util.List;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.entity.Bank;
import org.bankmanagementapp.service.BankService;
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
@RequestMapping("/bank")
public class BankController {

	@Autowired
	private BankService bankService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Bank>> saveBank(@RequestBody Bank bank) {
		return bankService.saveBank(bank);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Bank>>> getAllBanks() {
		return bankService.getAllBanks();
	}
	
	@GetMapping("/bankId/{bankId}")
	public ResponseEntity<ResponseStructure<Bank>> getBankById(@PathVariable Integer bankId) {
		return bankService.getBankById(bankId);
	}
	
	@DeleteMapping("/bankId/{bankId}")
	public ResponseEntity<ResponseStructure<String>> deleteBank(@PathVariable Integer bankId) {
		return bankService.deleteBank(bankId);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{fieldName}")
	public ResponseEntity<ResponseStructure<Page<Bank>>> getBankByPaginationAndSorting(@PathVariable Integer pageNumber,
			@PathVariable Integer pageSize,@PathVariable String fieldName) {
		return bankService.getBankByPaginationAndSorting(pageNumber, pageSize, fieldName);
	}
	
	@GetMapping("/ifsc/{ifsc}")
	public ResponseEntity<ResponseStructure<Bank>> getBankByIfsc(@PathVariable String ifsc) {
		return bankService.getBankByIfsc(ifsc);
	}
	
	@GetMapping("/address/{addressId}")
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByAddressId(@PathVariable Integer addressId) {
		return bankService.getBankByAddressId(addressId);
	}
	
	@GetMapping("/city/{city}")
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByCity(@PathVariable String city) {
		return bankService.getBankByCity(city);
	}
	
	@GetMapping("/contact/{contact}")
	public ResponseEntity<ResponseStructure<List<Bank>>> getBankByContact(@PathVariable String contact) {
		return bankService.getBankByContact(contact);
	}
}
