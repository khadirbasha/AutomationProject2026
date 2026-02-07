package javaAllPrograms;

import java.util.ArrayList;
import java.util.Collections;

public class SortArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> al=new ArrayList<String>();
		
		al.add("mukesh");
		al.add("prakash");
		al.add("Gowri");
		al.add("bujji");
		al.add("Apple");
		
		Collections.sort(al);
		System.out.println(al);
	}

}
