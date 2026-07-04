package com;

import java.util.Scanner;

public class ConditionalStatements {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int num = sc.nextInt();
		
		if (num > 0) {
		    System.out.println("Positive Number");
		} else if (num < 0) {
		    System.out.println("Negative Number");
		} else {
		    System.out.println("Zero");
		}
		
		//Even or odd:
		System.out.println("Enter the Number : ");
		int number = sc.nextInt();
		
		if(number %2 == 0) {
			System.out.println("Even Number");
		} else {
			System.out.println("Odd Number");
		}
		
		//Vowel or Consonant:
		
		System.out.println("Eneter a Character : " );
		char ch = sc.next().toLowerCase().charAt(0);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
		
        
        //Week Name printing By Day Number:
        
        System.out.println("Enter the Number (1-7) : ");
        int dayNum = sc.nextInt();
        
        switch (dayNum) {
		case 1: {
			
			System.out.println("SunDay");
			break;	
		}
		case 2: {
					
					System.out.println("MonDay");
					break;	
				}
		case 3: {
			
			System.out.println("TuesDay");
			break;
		}
		case 4: {
			
			System.out.println("WednesDay");
			break;
		}
		case 5: {
			
			System.out.println("ThursDay");
			break;
		}
		case 6: {
			
			System.out.println("FriDay");
			break;
		}
		
		case 7: {
			
			System.out.println("SaturDay");
			break;
		}
		
		 default :{
			 System.out.println("Enter Valied Input from 1-7 only ");
		 }
		
	}
        sc.close();
}
}