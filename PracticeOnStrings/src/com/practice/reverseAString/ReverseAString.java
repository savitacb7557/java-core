package com.practice.reverseAString;

import java.util.Scanner;
public class ReverseAString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		//s=s.toLowerCase();
		
		//approach 1
		StringBuffer str=new StringBuffer(s);
		str=str.reverse();
		System.out.println("Reversed String by using StringBuffer is: "+str);
		
		//approach 2
		StringBuilder strb = new StringBuilder(s);
		strb=strb.reverse();
		System.out.println("Reversed string by using StringBuilder is: "+strb);
		
		
		//approach 3
		String reversed="";
		for(int i=0;i<str.length();i++) {
			reversed=s.charAt(i)+reversed;
		}
		System.out.println("Reversed string by using charAt method is: "+reversed);

	}
}
