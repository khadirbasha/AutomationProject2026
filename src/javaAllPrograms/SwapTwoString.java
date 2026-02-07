package javaAllPrograms;

public class SwapTwoString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Write a java program swap two String without third variable 
	
		String a="Hello";
		String b="Bye";
		
		System.out.println("before swapping");
		System.out.println("the value of a is:"+ a);
		System.out.println("the value of b is:"+ b);
		
		//1. append a and b:
		a=a+b; //HelloBye
		
		//2 Store initial string a in String b
		
		b= a.substring(0,a.length()-b.length());
		
		//3 Store initial string b in String a;
		
		a=a.substring(b.length());
		System.out.println("the value of a and b after swpping");
		
		System.out.println("the value of a is :"+ a);
		System.out.println("the value of b is :"+ b);
		
	}

}
