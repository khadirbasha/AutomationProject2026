package javaAllPrograms;

public class FindduplicateNUmber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// write a java program to find duplicate value
		
		
		//int a[] = new int[] {1,2,3,1,4,4};
		//int a[] ={1,2,3,1,4,4};
		
		int a[]= {1,2,3,1,2,3,4,8};
		
		System.out.println("Duplicate value");
		
	for(int i=0;i<a.length;i++) {
		
		
		for(int j=i+1;j<a.length;j++) {
			
			if(a[i]==a[j]){
				
				System.out.println(a[i]);
				
			}
		}
	}
	}

}
