package com.practice.freqOfEachCharInString;

import java.util.HashMap;
import java.util.Scanner;

public class FindFrequOfEachCharInString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.nextLine();
		s=s.toLowerCase();
		
		
		HashMap<Character,Integer> map = new HashMap<Character,Integer>();
		
		for(char ch:s.toCharArray()) {
		
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		System.out.println("appearance of each character in a string is: "+map);

	}
}
