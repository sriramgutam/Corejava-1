package com.javaintro;

public class BankManagementSystem {
	static int accno_generator = 1001;
	{
		accno = accno_generator++;
	}
	
	int accno;
	double bankbal;
	String cus_name;
	
	void display() {
		
		
		System.out.println("Account Number:"+ accno);
		System.out.println("Customer Name:"+ cus_name);
		System.out.println("Bank Balance:"+ bankbal);
		System.out.println("***********************");

		
	}
	
	
	
	
	public static void main(String[] args) {
		
		BankManagementSystem c1 = new BankManagementSystem();
		c1.cus_name = "Shiva";
		c1.bankbal = 50000;
		
		BankManagementSystem c2 = new BankManagementSystem();
		c2.cus_name = "Surya";
		c2.bankbal = 6500000;
		
		BankManagementSystem c3 = new BankManagementSystem();
		c3.cus_name = "Sriram";
		c3.bankbal = 75000;

		c1.display();
		c2.display();
		c3.display();
		

	}

}
