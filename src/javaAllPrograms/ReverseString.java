
package javaAllPrograms;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//write java program to reverse order
		
		String str ="Basha";
		
		String rev=" ";
		
		//count number of Character or length of the character
		
		int len=str.length();//5
		
		for(int i=len-1;i>=0;i--) {
			
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
		
		//approach 2
		
		String name="Basha";
		
		StringBuffer sb= new StringBuffer(name);
		System.out.println(sb.reverse());
		

	}

}
