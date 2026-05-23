package com.Mybank;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class BankImplementation implements BankInterface{
	
	Bank b = new Bank();
	//Create a map object to store pair of values
	Map<Integer, String> ministatement = new HashMap<>();

	@Override
	public void viewBalance() {
		System.out.println(" Current Balance "+b.getBalance());
		
	}

	@Override
	public void depositAmount(int d) {
		
		b.setBalance(b.getBalance() + d);
		viewBalance();
		ministatement.put(d, " is deposited");
		
		
	}

	@Override
	public void withdrawAmount(int w) {
		if(b.getBalance() >= w) {
			
			if(w % 100 == 0) {
				System.out.println(" WithDraw of " + w + " is suucessfull ");
				b.setBalance(b.getBalance() - w);
				viewBalance();
				ministatement.put(w, " is withdrawn");
			}
			
			else {
				System.out.println(" Enter only multiples of 100 ");
			}
			
		}
		
		else {
			System.out.println("Insufficient Funds");
		}
		
	}

	@Override
	public void miniStatement() {
		for(Entry<Integer, String> m : ministatement.entrySet()) {
			System.out.println(m.getKey() + " : " + m.getValue());
		}
		
	}

	@Override
	public void exitTransaction() {
		System.exit(0);
	}

}
