package org.bankmanagementapp.repository;

import java.util.List;
import java.util.Optional;

import org.bankmanagementapp.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Integer>{

	Optional<Address> findByBankBankId(Integer bankId);

	List<Address> findByCity(String city);

	Optional<Address> findByCityAndStreet(String city, String street);

	List<Address> findByPincode(String pincode);

}
