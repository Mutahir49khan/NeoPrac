package com.mutahir.Loop;

import java.util.Scanner;

public class Loop1 {

	public static void main(String[] args) {
		
		//1. Write a program to print the reverse of the String?
		//: Nacre Output: ercaN
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String to reverse: ");
		String str = sc.nextLine();
		for(int i=str.length()-1;i>=0;i--) {
		System.out.print(str.charAt(i));
		}
		sc.close();
		
		
	}

}
