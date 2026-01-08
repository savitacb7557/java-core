package com.practice.findAllCharareUniqueorNot;

import java.util.Scanner;

public class FindAllCharactersinStringUniqueorNot {

	public static boolean checkChar(String s) {
		s=s.toLowerCase();
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			
			for(int j=i+1;j<s.length();j++){
				if(ch == s.charAt(j)) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		
		if(checkChar(s)) {
			System.out.println("all characters in a string are unique");
		}else {
			System.out.println("all characters in a string are not unique");
		}
	}
}
