package com.practice.findTotalCountOf;

import java.util.Scanner;
public class Digits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		
		int totalDigits=0;
		
		for(char ch:s.toCharArray()) {
			if(Character.isDigit(ch)) {
				totalDigits++;	
			}
		}
		System.out.println("Total count of digits present in string is: "+totalDigits);
		
		
	}
}
