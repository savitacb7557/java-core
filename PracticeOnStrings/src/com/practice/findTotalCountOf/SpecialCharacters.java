package com.practice.findTotalCountOf;

import java.util.Scanner;
public class SpecialCharacters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		
		int totalSpeChar=0;
		
		for(char ch:s.toCharArray()) {
			if(!Character.isLetter(ch) && !("[aeiou][AEIOU]".indexOf(ch) != -1) && !(Character.isDigit(ch)) && !(Character.isSpace(ch))) {
				totalSpeChar++;
			}
		}
		System.out.println("Total count of special characters in given string is: "+totalSpeChar);
	}
}
