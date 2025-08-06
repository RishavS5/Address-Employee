package com.EmployeeService.EmployeeService.Configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.EmployeeService.EmployeeService.Service.EmployeeService;

@Configuration
public class EmployeeConfig {

	@Bean
	public EmployeeService employeeService() {
		return new EmployeeService();
	}

	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}
}
