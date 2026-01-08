package com.practice.findTotalCountOf;

import java.util.Scanner;
public class Space {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		int totalSpace=0;
		for(char ch:s.toCharArray()) {
			if(ch == ' ') {
				totalSpace++;
			}
		}
		System.out.println("Total count of space in given string is: "+totalSpace);
	}
}
