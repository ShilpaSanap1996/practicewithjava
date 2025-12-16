package com.learning.controlleer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.learning.model.Bank;
import com.learning.serviceI.BankService;

@RestController
public class BankController {
	
	@Autowired
	BankService bService;
	
	@PostMapping("/insertt")
	public String addAll(@RequestBody Bank bank) {
		bService.addData(bank);
		return "inserted";
		
	}
	

}
