package javaAllPrograms;

public class CopyArrayAnotherArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//write a java program replace array to another array
		
		int [] original= {10,30,89,50,90};
		
		int [] copy= original;
		System.out.println("Original Array is:");
		
		original[2]=500;//replace array for 2th palace
		
		for(int i=0; i<original.length;i++) {
			
			//System.out.print(original[i]+"\t");
			System.out.print(original[i]+" ");
			
		}

	}

}
