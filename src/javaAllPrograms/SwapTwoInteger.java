package javaAllPrograms;

public class SwapTwoInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Write a java program to swap two numbers without using third variable 
		
		int a=10, b=20;
		
		System.out.println("Before swapping values are.." + a +" "+b);
		// Logic - user & - without using third variable 
		
		a=a+b; //10+20=30
		
		b=a-b; //30-20=10;
		
		a=a-b; //30-10=20;
		
		System.out.println("After swapping values are.."+ a +" "+b);
		

	}

}
