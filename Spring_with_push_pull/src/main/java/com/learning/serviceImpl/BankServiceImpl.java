package com.learning.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.model.Bank;
import com.learning.repo.BankRepo;
import com.learning.serviceI.BankService;

@Service
public class BankServiceImpl implements BankService{
	
	@Autowired
	BankRepo brepo;

	@Override
	public void addData(Bank bank) {
		brepo.save(bank);
		
	}
	

}
