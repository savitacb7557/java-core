package com.practice.findFreqOfWordsInString;

import java.util.Scanner;
import java.util.HashMap;
public class FindFreqOfWordsInString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		s=s.toLowerCase();
		
		String[] words=s.split("\\s");
		HashMap<String,Integer> map = new HashMap<String,Integer>();
		
		for(String word:words) {
			map.put(word,map.getOrDefault(word,0)+1);
		}
		System.out.println("occurance of each word in given string is: "+map);
	}
}
