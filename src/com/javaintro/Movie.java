package com.javaintro;

public class Movie {
	
	
	static String industryName;
	
	int movieId;
	String movieName;

	public static void main(String[] args) {
		
		
		System.out.println("Welcome to TFI");
		
		Movie.industryName = "Tollywood";
		
		
		Movie obj = new Movie();
		obj.movieId=01;
		obj.movieName="Devara";
		
		System.out.println(Movie.industryName);
		System.out.println("MovieId:"+obj.movieId);
		System.out.println("MovieName:"+obj.movieName);
		
		
		
		
		Movie obj1 = new Movie();
		obj1.movieId=02;
		obj1.movieName="Pushpa";
		System.out.println(Movie.industryName);
		System.out.println("MovieId:"+obj1.movieId);
		System.out.println("MovieName:"+obj1.movieName);
		
		
		
		
	
		
		

	}

}
