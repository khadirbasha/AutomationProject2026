package javaAllPrograms;

public class ElementIpresentArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a java Program to check whether an element is present in array or not
		
		int a[]= {10,20,40,50,30};
		int search_ele=30;
		
//		boolean flag= false;
		
		for(int i=0;i<a.length;i++) {
			
			if(search_ele==a[i]) {
				
				System.out.println("Element is found at: " +1);
				
//				flag= true;
				break;
			}
			
			if(search_ele!=a[i]) {
				System.out.println("Element is not found");
			}
			
		}
		
//		if(flag==false) {
//			System.out.println("Element not found");
//		}

	}

}
