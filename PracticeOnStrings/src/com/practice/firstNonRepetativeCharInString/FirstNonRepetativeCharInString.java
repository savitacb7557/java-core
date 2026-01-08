package com.practice.firstNonRepetativeCharInString;

import java.util.Scanner;
public class FirstNonRepetativeCharInString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		s=s.toLowerCase();
		
		
		boolean flag=true;
		
		for(char ch:s.toCharArray()) {
			if(s.indexOf(ch) == s.lastIndexOf(ch)) {
				System.out.println("First non-repetative char in String is: "+ch);
				flag=false;
				break;
			}
		}
		if(flag==true) {
			System.out.println("There is no non-repetative char in String");
		}
		
	}
}
