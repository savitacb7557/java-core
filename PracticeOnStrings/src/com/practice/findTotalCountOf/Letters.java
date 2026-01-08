package com.practice.findTotalCountOf;

import java.util.Scanner;
public class Letters {

	public static void main(String[] words) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		int totalLetters = 0;
		
		
		for(char ch:s.toCharArray()) {
			if(Character.isLetter(ch)) {
				totalLetters++;	
			}
		}
		System.out.println("Total Count of letters in a string is: "+totalLetters);
		
	}
}

