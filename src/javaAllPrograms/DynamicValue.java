package javaAllPrograms;

public class DynamicValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number=1;
		
		for(int i=1;i<=5;i++) {
			
			for(int j=1;j<=i;j++) {
				
				System.out.print(number + " ");
				
				number +=(i==2 || i==4)? 2:1;
			}
			System.out.println();
		}
  
	}

}
