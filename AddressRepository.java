package com.AddressService.AddressService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.AddressService.AddressService.Entity.Address;

@Repository
public interface AddressRepository {

	@Query(nativeQuery = true, value = "SELECT ea.id, ea.city, ea.state FROM test.address ea join test.employee e on e.id = ea.employee_id where ea.employee_id=:employeeId")
	public Optional<Address> findAddressByEmployeeId(@Param("employeeId") int employeeId);
}
