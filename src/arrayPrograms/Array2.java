package arrayPrograms;

import java.util.ArrayList;
import java.util.Collections;

public class Array2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> fruit= new ArrayList<String>();
		
		fruit.add("Mengo");
		fruit.add("Banana");
		fruit.add("Banana");
		fruit.add("Orange");
		fruit.add("");
		
		boolean b1=fruit.isEmpty();
		System.out.println(b1);
		
//		fruit.add("remove all the fruits name");
//		
//		fruit.removeAll(fruit);
//		System.out.println(fruit);
		
		fruit.remove(3);
		System.out.println(fruit);
		
		boolean value=fruit.contains("Orange");
		
		if(value) 
		{
			System.out.println("Apple is available");
		}
		else {
			System.out.println("is not available");
		}
		
		
		ArrayList<String> name= new ArrayList<String>();
		name.add("Basha");
		name.add("khadir");
		name.add("Pinjari");
		
		fruit.addAll(name);
		System.out.println(fruit);
		System.out.println(name);
		Collections.sort(fruit);
		
		
	}

}
