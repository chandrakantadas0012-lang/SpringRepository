package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BankAccount;
import com.nt.repository.IBankAccountRepository;

@Service
public class bankMgmtServiceImpl implements IBankAccountMgmtService {

	@Autowired
	private IBankAccountRepository accountRepo;
	
	@Override
	public String openAccount(BankAccount account) {
		account.setCreatedBy(System.getProperty("user.name"));
		Long acno = accountRepo.save(account).getAcno();
		return "Account is Opened having acno ::"+acno;
	}

	@Override
	public String withdrawAmount(long acno, double amount) {
		BankAccount account=accountRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("Invalid Account No"));
		account.setBalance(account.getBalance()-amount);
		account.setUpdatedBy(System.getProperty("user.name"));
		accountRepo.save(account);
		return amount+" is withdraw from account "+acno;
	}

	@Override
	public String depositeAmount(long acno, double amount) {
		BankAccount account=accountRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("Invalid Account No"));
		account.setBalance(account.getBalance()+amount);
		accountRepo.save(account);
		return amount+" is deposite to account "+acno;
	}

	@Override
	public BankAccount showAccountById(long acno) {
		BankAccount account = accountRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("Invalid Account No"));
		
		return account;
	}

}
