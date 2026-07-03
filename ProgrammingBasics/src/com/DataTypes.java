package com;

public class DataTypes {
	public static void main(String[] args) {
		
		String name = "Naveen";
		
		int age = 26;
		
		float height = 5.10f;
		
		boolean isEmployed = true;
		
		char grade = 'A';
		
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Height : "+height);
		System.out.println("IsEmployed : "+isEmployed);
		System.out.println("Grade : "+grade);
		
		// We can also print by using placeholder:
		System.out.printf(
			    "Name : %s, Age : %d, Height : %.2f%n",
			    name,
			    age,
			    height
			);
	}
	
}
/*
Common Format Specifiers

Specifier	Used For	                       Example
%s	        String	                           "Naveen"
%d	        Integer (byte, short, int, long)	26
%f	        Decimal (float, double)	            5.10
%c	        Character	                        'A'
%b	        Boolean	                            true
%n	        New line	                        Moves to next line
%%	        Prints %	                        50%% → 50%

*/