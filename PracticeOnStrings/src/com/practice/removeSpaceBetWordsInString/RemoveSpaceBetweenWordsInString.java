package com.practice.removeSpaceBetWordsInString;

import java.util.Scanner;
public class RemoveSpaceBetweenWordsInString {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a string");
	String s=sc.nextLine();
	
	System.out.println("Updated string is: "+s.replaceAll("\\s",""));
	
}
}
