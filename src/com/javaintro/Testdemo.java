package com.javaintro;

public class Testdemo {
	
	
	
	
	void meth1() 							//main meth
	
	{
		Testdemo bobj = new Testdemo();
		bobj.meth2();
		System.out.println("Method1 called");
	}
	
	void meth2() 							//meth1
	{
		System.out.println("Method 2 called");
		meth4();
		
	}
	
	 static void meth4() { 					//meth5
		 
		meth5();
		System.out.println("Method 3 called");
	}
	 
	 static void meth5() {
		 
		 
		 System.out.println("Meth 5 called");
		 
	 }

	public static void main(String[] args) {	
		
		System.out.println("Main method started");
		Testdemo aobj = new Testdemo();
		aobj.meth1();
		
		

	}

}
