package com.Mybank;
import java.util.Scanner;


public class AtmUi {
	
	public static void main(String[] args) {
		 Scanner sc= new Scanner(System.in);
		 
		 BankImplementation imp = new BankImplementation();
		 
		 int BankAtmCard = 123456;
		 int BankPin = 1234;
		 System.out.println("Enter UserCardNumber");
		 int userCardNumber = sc.nextInt();
		 System.out.println("Enter userPin");
		 int userPin = sc.nextInt();
		 
		 if(BankAtmCard == userCardNumber && BankPin == userPin) {
		 
		 while(true) {
			 
				 System.out.println("Choose options: \n 1.viewBalance \n 2.Deposit \n 3.withdraw \n 4.ministatement \n 5.exit");
				 
				 int options = sc.nextInt();
			 
			 if(options == 1) {
				 imp.viewBalance();
				 
			 }
			 
			 else if(options == 2) {
				 System.out.println("Enter the deposit");
				 int d = sc.nextInt();
				 imp.depositAmount(d);
			 }
			 
			 else if(options == 3) {
				 System.out.println("Enter the withdrawAmount");
				 int w = sc.nextInt();
				 imp.withdrawAmount(w);
			 }
			 
			 else if(options == 4) {
				 imp.miniStatement();
			 }
			 
			 else if(options == 5) {
				 System.out.println("Thank you ! Visit Again");
				 imp.exitTransaction();
				 
			 }
			 
		 }
		 
		 }
		 else {
			 System.out.println("Retry with Correct Details");
		 }
	}
	

	}
	
	

