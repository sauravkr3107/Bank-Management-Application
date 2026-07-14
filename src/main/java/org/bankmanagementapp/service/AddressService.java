package org.bankmanagementapp.service;

import java.util.List;
import java.util.Map;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.entity.Address;
import org.springframework.http.ResponseEntity;

public interface AddressService {

	ResponseEntity<ResponseStructure<Address>> getAddressById(Integer addressId);
	
	ResponseEntity<ResponseStructure<Address>> updateAddress(Integer addressId, Map<String, Object> map);
	
	ResponseEntity<ResponseStructure<Address>> getAddressByBankId(Integer bankId);
	
	ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(String city);
	
	ResponseEntity<ResponseStructure<Address>> getAddressByCityAndStreet(String city, String street);
	
	ResponseEntity<ResponseStructure<List<Address>>> getAddressByPincode(String pincode);
}
