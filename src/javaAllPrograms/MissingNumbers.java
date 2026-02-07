package javaAllPrograms;

public class MissingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Array should not have duplicates
		//Array No need to be sorted order
		//Values should be in range
		int a[]= {1,2,4,5};
		
		//1+2+4+5= 12  sum1
		//1+2+3+4+5=15-12=3 sum2
		//sum2-sum1=15-12=3 is missing number
		int sum1=0;
		
		for(int i=0;i<a.length;i++) 
		{
			
			sum1=sum1+a[i];
		}
		System.out.println("sum of range of elements in array:"+sum1);
		int sum2=0;
		for(int i=1;i<=5;i++) {
			
			sum2=sum2+i;
		}
		System.out.println("sum of range of elements in array:"+sum2);
		
		System.out.println("Missing number is:"+(sum2-sum1));
	}

}
