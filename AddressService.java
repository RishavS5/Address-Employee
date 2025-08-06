package com.AddressService.AddressService.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AddressService.AddressService.Entity.Address;
import com.AddressService.AddressService.Entity.AddressResponse;
import com.AddressService.AddressService.Repository.AddressRepository;

@Service
public class AddressService {
	
	@Autowired
	private AddressRepository addressRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	public AddressResponse findAddressByEmployeeId(int employeeId) {
		Optional<Address> address = addressRepo.findAddressByEmployeeId(employeeId);
		AddressResponse addressResponse = mapper.map(address, AddressResponse.class);
		return addressResponse;
	}
}
