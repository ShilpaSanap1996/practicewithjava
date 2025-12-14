package com.learning.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learning.model.Bank;
@Repository
public interface BankRepo extends JpaRepository<Bank, Integer>{

}
