package com.practice.firstRepetativeCharInString;

import java.util.Scanner;
public class FindFirstRepetativeCharInString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		s=s.toLowerCase();
		boolean flag=true;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			
			if(s.indexOf(ch) != s.lastIndexOf(ch) && s.indexOf(ch) == i) {
				System.out.println("First repetative char in a String is : "+ch);
				flag=false;
				break;
				
			}			
			
		}
		
		if(flag) {
			System.out.println("There is no repetative char in a String");
		}
	}
}
