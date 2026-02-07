package javaAllPrograms;

import java.util.ArrayList;
import java.util.Collections;

public class Array2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stubr
		
		ArrayList<String> l1= new ArrayList<>();
		
		l1.add("A");
		l1.add("D");
		l1.add("C");
		l1.add("B");
		l1.add("B");
		Collections.sort(l1);
		System.out.println("Print l1: " + l1);
		
		ArrayList<String> l2= new ArrayList<>();
		
		l2.add("G");
		l2.add("J");
		l2.add("L");
		Collections.sort(l2);
		
		System.out.println("Println l1: "+l2);
		
		l1.addAll(l2);
		
		

	}

}
