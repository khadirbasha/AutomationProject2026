package javaAllPrograms;

import java.util.HashSet;

public class RemoveDuplicatenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Write a java program remove duplicate integer by using HashSet
		//int a[] = {1, 2, 3, 1, 2, 3};
		
		int a[]= {1,2,3,1,2,3,4,8};
		
		 HashSet<Integer> set = new HashSet<>();
		 
		 for (int i : a) {
	            set.add(i);
	        }
		 System.out.println("Array after removing duplicates:");
	        for (int num : set) {
	            //System.out.print(num + " ");
	            System.out.print(num + " ");
	        }
	}

}
