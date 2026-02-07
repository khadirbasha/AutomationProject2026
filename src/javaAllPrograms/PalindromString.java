package javaAllPrograms;

import java.util.Scanner;

public class PalindromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a strign");
		
		String str=sc.next();
		
		String orig=str;
		
		int len=str.length();
		String rev="";
		
		for(int i=len-1;i>=0;i--) {
			
			rev=rev+str.charAt(i);
		}
		
		if(orig.equals(rev)) {
			
			System.out.println("is palindrome string");
		}
		else {
			
			System.out.println("is not palindrome number");
		}

	}

}
