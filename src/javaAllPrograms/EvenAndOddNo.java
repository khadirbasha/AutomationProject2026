package javaAllPrograms;

public class EvenAndOddNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Write java program to print even and odd number from given array

		int a[] = { 1, 2, 3, 4, 5, 6 };

		System.out.println(" Even Number in array.....");

		for (int i = 0; i < a.length; i++) {

			if (a[i]%2 == 0) 
				
				System.out.println(a[i]);

				
			} 
		
			System.out.println(" odd Number in array.....");
			
			for(int i=0;i<a.length;i++) {
				
				if (a[i]%2 != 0) 

					// Odd number

					System.out.println(a[i]);
				} 
				
			}
		

		}

	


