package com.AddressService.AddressService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AddressService.AddressService.Entity.AddressResponse;
import com.AddressService.AddressService.Service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {

	@Autowired
	private AddressService addressService;

	@GetMapping("/{employeeId}")
	public ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable int employeeId) {
		AddressResponse addressResponse = addressService.findAddressByEmployeeId(employeeId);
		return new ResponseEntity<>(addressResponse, HttpStatus.OK);
	}
}
