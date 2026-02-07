 package javaAllPrograms;

public class SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int number[]= {500,230,213,234,30};
		
		int smallnumber=number[0];
		
		for(int i=1;i<number.length;i++) {
			
			if(number[i]<smallnumber) {
				
				smallnumber=number[i];
			}
		}
		
		System.out.println(smallnumber);
		
	}

}
