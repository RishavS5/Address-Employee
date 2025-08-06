package com.EmployeeService.EmployeeService.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.EmployeeService.EmployeeService.Entity.AddressResponse;
import com.EmployeeService.EmployeeService.Entity.Employee;
import com.EmployeeService.EmployeeService.Entity.EmployeeResponse;
import com.EmployeeService.EmployeeService.Repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepo;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private RestTemplate restTemplate;

	public EmployeeResponse getEmployeeById(int id) {
		Optional<Employee> employee = employeeRepo.findById(id);
		EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);

		AddressResponse addressResponse = restTemplate.getForObject("http://localhost:8081/address/{employeeId}",
				AddressResponse.class, id);
		employeeResponse.setAddResponse(addressResponse);
		return employeeResponse;
	}
}
