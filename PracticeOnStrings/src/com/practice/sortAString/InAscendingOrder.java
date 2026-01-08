package com.practice.sortAString;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
public class InAscendingOrder {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a String");
	String s=sc.nextLine().toLowerCase();
	
	//approach 1
	char[] ch=s.toCharArray();
	Arrays.sort(ch);
	
	System.out.println("Sorted string is: "+new String(ch));
	
	//approach 2
	String string=s.chars().mapToObj(c -> (char)c)
			.sorted((a,b)-> Character.compare(a,b))
			.map(String::valueOf)
			.collect(Collectors.joining());
	System.out.println("Sorted string is: "+string);
	
	//approach 3
	String sorted = s.chars()
            .sorted()
            .collect(StringBuilder::new, 
                     StringBuilder::appendCodePoint, 
                     StringBuilder::append)
            .toString();
	System.out.println("Sorted string is: "+sorted);
}
}
