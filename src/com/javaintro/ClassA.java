package com.javaintro;

public class ClassA {

	public static void main(String[] args) throws ClassNotFoundException {

		String car = "BMW";
		int car_no = 1234;
		String brand = "BMW";

		System.out.println("Main method started");
		Class c1 = Class.forName("com.javaintro.ClassA");
		Class c2 = Class.forName("java.lang.String");
		Class c3 = Class.forName("java.lang.System");
		Class c4 = Class.forName("com.mysql.cj.jdbc.Driver");
		Class c5 = Class.forName("java.lang.Object");
		System.out.println(c5);
		System.out.println(c4);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

		System.out.println("Car name:" + car);
		System.out.println("Car No:" + car_no);
		System.out.println("Brand:" + brand);

	}

}
