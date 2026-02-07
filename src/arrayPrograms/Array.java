package arrayPrograms;

import java.util.ArrayList;
import java.util.Collections;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> fruits = new ArrayList<String>();
		fruits.add("Orange");
		fruits.add("Apple");
		fruits.add("Mongo");
		fruits.add("Banana");
		fruits.add("papaya");
		fruits.add("morevoed fruits");
		fruits.remove(5);
		
		boolean search=fruits.contains("morevoed fruits");
		System.out.println(search);
		boolean search1=fruits.contains("Banana");
		System.out.println(search1);
		
		System.out.println("Printl all fruits name:"+fruits);
		
		ArrayList<String> color=new ArrayList<String>();
		
		color.add("Orange");
		color.add("Red");
		color.add("Yellow");
		color.add("Yellow");
		color.add("pink");
		System.out.println("Println colors:"+color);
		
		Collections.sort(fruits);
		System.out.println("Printls after sort value:"+fruits);
		
//		Collections.copy(fruits, color);
//		System.out.println("after all fruits name:"+fruits);
//		System.out.println("after colors:"+color);
//		
//		color.addAll(fruits);
//		color.sort(fruis);
		
		

	}

}
