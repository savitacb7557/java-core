package com.practice.findTotalCountOfWordsInString;

import java.util.Scanner;
public class FindTotalCountOfWordsInString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		
		String[] words=s.split("\\s");
		
		System.out.println("Total count of words in a string is : "+words.length);
	}
}
