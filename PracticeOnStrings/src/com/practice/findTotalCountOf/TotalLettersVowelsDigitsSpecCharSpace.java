package com.practice.findTotalCountOf;

import java.util.Scanner;
public class TotalLettersVowelsDigitsSpecCharSpace {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		s=s.toLowerCase();
		int totalLetters=0,totalVowels=0,totalDigits=0,totalSpeChar=0,totalSpace=0;
		
		for(char ch:s.toCharArray()) {
			if(Character.isLetter(ch)) {
				totalLetters++;
				
				if("[aeiou]".indexOf(ch) != -1) {
					totalVowels++;
				}
			}else if(Character.isDigit(ch)) {
				totalDigits++;
			}else if(Character.isSpace(ch)) {
				totalSpace++;
			}
			else {
				totalSpeChar++;
			}
		}
		System.out.println("Total count of letters in string is: "+totalLetters);
		System.out.println("Total count of vowels in string is: "+totalVowels);
		System.out.println("Total count of digits in string is: "+totalDigits);
		System.out.println("Total count of special char in string is: "+totalSpeChar);
		System.out.println("Total count of space in string is: "+totalSpace);
	}
}
