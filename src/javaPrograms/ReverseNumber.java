package javaPrograms;

import java.util.Iterator;
import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter No");
		int num=sc.nextInt();
		int rev=0;
		while (num!=0) {
			rev=rev*10+num%10;
			num=num/10;
		}
		System.out.println("Reverse Number is" +rev);
		  
		
//	  ReverseString	
		
		String str="ResBas";
		String revrs="  ";
		int ln=str.length();
		for(int i=ln-1; i>=0; i--) {
			
			revrs=revrs+str.charAt(i);
		}
		
		System.out.println(revrs);
		
//	Using StringBuffer class
		
		String st="Raisu";
		StringBuffer s=new StringBuffer(st);
		System.out.println(s.reverse());
		
		
	}
}

