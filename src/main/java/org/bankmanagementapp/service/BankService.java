package org.bankmanagementapp.service;

import java.util.List;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.entity.Bank;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface BankService {

	ResponseEntity<ResponseStructure<Bank>> saveBank(Bank bank);
	
	ResponseEntity<ResponseStructure<List<Bank>>> getAllBanks();
	
	ResponseEntity<ResponseStructure<Bank>> getBankById(Integer bankId);
	
	ResponseEntity<ResponseStructure<String>> deleteBank(Integer bankId);
	
	ResponseEntity<ResponseStructure<Page<Bank>>> getBankByPaginationAndSorting(Integer pageNumber, Integer pageSize, String fieldName);
	
	ResponseEntity<ResponseStructure<Bank>> getBankByIfsc(String ifsc);
	
	ResponseEntity<ResponseStructure<List<Bank>>> getBankByAddressId(Integer addressId);
	
	ResponseEntity<ResponseStructure<List<Bank>>> getBankByCity(String city);
	
	ResponseEntity<ResponseStructure<List<Bank>>> getBankByContact(String contact);
}
