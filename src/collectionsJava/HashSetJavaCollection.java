package collectionsJava;

import java.util.*;

public class HashSetJavaCollection {
	
	
	public static void main(String args) {
		
//		HashSet<Integer> number=HashSet<Integer>();
		
		HashSet<Integer> number= new HashSet<Integer>();
		
		number.add(4);
		number.add(7);
		number.add(9);
		
		for(int i=1;i<=10;i++) {
			
			if(number.contains(i)) {
				
				System.out.println(i+":was found in the set");
			}
			else {
				System.out.println(i +": was not foud in the set");
			}
		}
		
	}

}
