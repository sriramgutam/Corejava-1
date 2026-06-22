package com.javaintro;

public class Employee {

	 static String organization;

	int empId;
	String empName;
	String dept;
	int empSalary;

	public void meth1() {
		System.out.println("Employee ID:" + empId);
		System.out.println("Employee Name:" + empName);
		System.out.println("Employee Department:" + dept);
		System.out.println("Employee Salary:" + empSalary);

	}

	public static void main(String[] args) {
		
		

		System.out.println("Welcome");
		organization = "Vcube";
		System.out.println("Organization Name:" + organization);
		
		Employee aobj = new Employee();
		aobj.empId = 1;
		aobj.empName = "Sriram";
		aobj.dept = "CSE";
		aobj.empSalary = 80000;
		aobj.meth1();
		
		System.out.println("-----------------------------" );
		aobj.empId = 2;
		aobj.empName = "Ram";
		aobj.dept = "EEE";
		aobj.empSalary = 60000;
		aobj.meth1();
		
	}

}
