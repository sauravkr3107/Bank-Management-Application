package org.bankmanagementapp.repository;

import java.util.List;
import java.util.Optional;

import org.bankmanagementapp.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository extends JpaRepository<Bank, Integer>{

	Optional<Bank> findByIfsc(String ifsc);

	List<Bank> findByAddressAddressId(Integer addressId);
	
	List<Bank> findByAddressCity(String city);
	
	List<Bank> findByContact(String contact);
	
	boolean existsByIfsc(String ifsc);
	
	boolean existsByContact(String contact);
}
