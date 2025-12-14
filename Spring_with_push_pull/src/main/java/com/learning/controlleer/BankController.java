package com.learning.controlleer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.learning.serviceI.BankService;

@RestController
public class BankController {
	
	@Autowired
	BankService bService;
	

}
