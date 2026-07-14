package org.bankmanagementapp.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.bankmanagementapp.dto.ResponseStructure;
import org.bankmanagementapp.entity.Address;
import org.bankmanagementapp.exceptions.IdNotFoundException;
import org.bankmanagementapp.exceptions.NoRecordAvailableException;
import org.bankmanagementapp.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	private AddressRepository addressRepository;
	
	@Override
	public ResponseEntity<ResponseStructure<Address>> getAddressById(Integer addressId) {
		
		Optional<Address> address = addressRepository.findById(addressId);
		ResponseStructure<Address> response = new ResponseStructure<Address>();
		
		if (address.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(address.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Address>> updateAddress(Integer addressId, Map<String, Object> map) {
		
		Optional<Address> opt = addressRepository.findById(addressId);
		ResponseStructure<Address> response = new ResponseStructure<Address>();
		
		if (opt.isPresent()) {
			Address address = opt.get();
			for (Map.Entry<String, Object> entry : map.entrySet()) {
				String key = entry.getKey();
				Object value = entry.getValue();
				
				switch (key) {
				case "street":
					address.setStreet((String) value);
					break;
				case "city":
					address.setCity((String) value);
					break;
				case "state":
					address.setState((String) value);
					break;
				case "pincode":
					address.setPincode((String) value);
					break;
				default:
					System.out.println(key + " is not available");
					break;
				}
			}
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Address record with " + addressId + " updated");
			response.setData(addressRepository.save(address));
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Address>> getAddressByBankId(Integer bankId) {
		
		Optional<Address> address = addressRepository.findByBankBankId(bankId);
		ResponseStructure<Address> response = new ResponseStructure<Address>();
		
		if (address.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(address.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Bank Id not found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(String city) {
		
		List<Address> address = addressRepository.findByCity(city);
		ResponseStructure<List<Address>> response = new ResponseStructure<List<Address>>();
		
		if (!address.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(address);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found exception");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<Address>> getAddressByCityAndStreet(String city, String street) {
		
		Optional<Address> address = addressRepository.findByCityAndStreet(city, street);
		ResponseStructure<Address> response = new ResponseStructure<Address>();
		
		if (address.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(address.get());
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found in Database");
		}
	}

	@Override
	public ResponseEntity<ResponseStructure<List<Address>>> getAddressByPincode(String pincode) {
		
		List<Address> address = addressRepository.findByPincode(pincode);
		ResponseStructure<List<Address>> response = new ResponseStructure<List<Address>>();
		
		if (!address.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data retrieved successfully");
			response.setData(address);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No record found exception");
		}
	}
	
}
