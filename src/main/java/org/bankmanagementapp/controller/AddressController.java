package org.bankmanagementapp.controller;

import java.util.List;
import java.util.Map;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.entity.Address;
import org.bankmanagementapp.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/address")
public class AddressController {

	@Autowired
	private AddressService addressService;
	
	@GetMapping("/addressId/{addressId}")
	public ResponseEntity<ResponseStructure<Address>> getAddressById(@PathVariable Integer addressId) {
		return addressService.getAddressById(addressId);
	}
	
	@PatchMapping("/addressId/{addressId}")
	public ResponseEntity<ResponseStructure<Address>> updateAddress(@PathVariable Integer addressId, @RequestBody Map<String, Object> map) {
		return addressService.updateAddress(addressId, map);
	}
	
	@GetMapping("/bankId/{bankId}")
	public ResponseEntity<ResponseStructure<Address>> getAddressByBankId(@PathVariable Integer bankId) {
		return addressService.getAddressById(bankId);
	}
	
	@GetMapping("/city/{city}")
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(@PathVariable String city) {
		return addressService.getAddressByCity(city);
	}
	
	@GetMapping("/city/{city}/street/{street}")
	public ResponseEntity<ResponseStructure<Address>> getAddressByCityAndStreet(@PathVariable String city, @PathVariable String street) {
		return addressService.getAddressByCityAndStreet(city, street);
	}
	
	@GetMapping("/pincode/{pincode}")
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByPincode(@PathVariable String pincode) {
		return addressService.getAddressByPincode(pincode);
	}
}
