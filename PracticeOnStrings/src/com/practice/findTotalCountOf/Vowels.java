package com.practice.findTotalCountOf;

import java.util.Scanner;
public class Vowels {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		s=s.toLowerCase();//is we convert given string to lowercase/uppercase then we dont have to include that commented code
		//if you not convert given string to lowercase or uppercase instead of using "[aeiou]".indexOf(ch) !=-1 in your if condition you should have to use "[aeiou][AEIOU]".indexOf(ch) != -1 in the if condition  
		int totalVowels = 0;
		
		for(char ch:s.toCharArray()) {
				if("[aeiou]".indexOf(ch) !=-1) {
					totalVowels++;
				}
			/*if("[aeiou][AEIOU]".indexOf(ch) != -1) {
				totalVowels++;	
			}*/
		}
		System.out.println("Total count of vowels in string is : "+totalVowels);
	}
}
