package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.BankAccount;
import com.nt.service.IBankAccountMgmtService;

@Component
public class VersioningAndTimestampTestRunner implements CommandLineRunner{

	@Autowired
	private IBankAccountMgmtService accountService;
	
	@Override
	public void run(String... args) throws Exception {
		
//		try {
//			String msg = accountService.openAccount(new BankAccount("Piku","savings",50000.0));
//			System.out.println(msg);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			BankAccount account = accountService.showAccountById(1000000000L);
			System.out.println(account);
			System.out.println("--------------------");
			String withdrawAmount = accountService.withdrawAmount(1000000000L, 1000);
			System.out.println(withdrawAmount);
			account = accountService.showAccountById(1000000000L);
			System.out.println(account);
			System.out.println("Account Modify for::"+account.getUpdateCount()+" times, Opened at::"+account.getCreatedOn()+" Last Update At::"+account.getLastUpdatedOn());
			System.out.println("--------------------");
			String depositeAmount = accountService.depositeAmount(1000000000L, 500);
			System.out.println(depositeAmount);
			account = accountService.showAccountById(1000000000L);
			System.out.println("Account Modify for::"+account.getUpdateCount()+" times, Opened at::"+account.getCreatedOn()+" Last Update At::"+account.getLastUpdatedOn());
			System.out.println(account);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
