package com;

import java.util.Scanner;

public class Operaters {

	public static void main(String[] args) {
		int a = 20;
		
		int b = 7;
		
		System.out.println("Addition : "+ (a+b));
		System.out.println("Division : "+ (a/b));//Gives 2 (quotient)
		System.out.println("Modulus : "+ (a%b));//Gives 6 (Reminder)
		
	// Area of Triangle:
		
		int length = 15;
		int width = 8;
		int base = 12;
		int height = 20;
		
		System.out.println("Area of Triangle : "+ (0.5 * base * height));
		
	//Perimeter of Rectangle:
		
		System.out.println("Perimeter of Rectangle : "+ 2*(length+width));
		
		
		
	// Assignment Operators:
		
		a += 10; //30
		a -= 5; //25
		a *= 2; //50
		a /= 5; //10
		a %= 3; // 1

		System.out.println(a); // 1
		
	// Relational Operators (==, !=, >, <, >=, <=)
		
		System.out.println(a>b); //true
		System.out.println(a==b);//false
		System.out.println(a!=b);//true
		System.out.println(a<=b);//false
		
	// 	Age is greater than or equal to 18.
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age : ");
		int age = sc.nextInt();
		if (age>=18) {
			System.out.println("You are Eligible to vote");	
		} else {
			System.out.println("You are Minor");
		}
		
	// New condition with Logical Operators (&&, ||, !)
		System.out.println("Enter your Age : ");
		int ageInput = sc.nextInt();
		System.out.println("Are you Citizen? true/false : " );
		boolean citizen = sc.nextBoolean();
		if ((ageInput>=18) && (citizen == true)) {
			System.out.println("You are Eligible to vote");	
		} else {
			System.out.println("You are Minor");
		}
		
	//Unary Operators (++, --, +, -)
		
		int c = 10;
		int d = 7;
		
		System.out.println((c)+(++d)-(d--)+(c++)); // 10 + 8 - 8 + 10 = 20
		
		
		
		// Ternary Operator 
		
		int x = 240;
		int y = 380;
		int z = 100;
		
		int largeNum = (x>y) && (x>z) ? x : 
					   (y>z) && (y>x) ? y : z;
					   
		
		System.out.println("LargeNumber : "+ largeNum);
		
		sc.close();
	}
	
}
