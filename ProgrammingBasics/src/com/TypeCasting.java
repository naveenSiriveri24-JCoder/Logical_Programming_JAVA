package com;

public class TypeCasting {

	public static void main(String[] args) {
	
//Implicit: 
		
	int num = 567;
	
	long castToLongNum = num;
	
	float castToFloatNum = num;
	
	double castToDouble = num;
	
	System.out.printf("Long : %d%nFloat : %.2f%nDouble : %.2f%n", 
						castToLongNum, castToFloatNum, castToDouble);
	
	
	
	
	char grade = 'A';
	
	int charAsignedToInt = grade;
	
	System.out.println("CharAsignedToInt : "+charAsignedToInt);// Gives ASCII Code
	
	
//Explicit:
	
	double price = 199.99;
	
	int doubleToInt = (int)price;
	
	System.out.println("DoubleToInt : "+ doubleToInt);
	
	long population = 9876543210L;
	
	int longToInt = (int)population;
	
	System.out.println("LongToInt : "+ longToInt);
	
	int ascii = 66;
	
	char intoToChar = (char)ascii;
	
	System.out.println("IntToChar : "+intoToChar);
	
	
//Q. Predict the output before running:
	
	double d = 25.75;
	int i = (int) d;

	System.out.println("Answer : "+i); //Ans: 25
	
	
	}	
}
