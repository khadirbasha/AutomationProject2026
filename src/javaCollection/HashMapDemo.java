package javaCollection;

import java.util.Collections;
import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		HashMap<String, Integer> emp=new HashMap<>();
		
		emp.put("Pinjari", 1234);
		emp.put("Khadir", 7353);
		
		emp.put("Raisonbee", 80101);
		
		System.out.println(emp);
		
		System.out.println(emp.containsKey("Khadir"));
		System.out.println(emp.containsKey("moula"));
		System.out.println(emp.containsValue("Pinjari"));
		emp.get("Raisonbee");
		System.out.println(emp);
		HashMap<String, Integer> map= new HashMap<>();
		
		map.put("noorbasha", 7777);
		map.put("Alam Basha", 2121);
		
		map.putAll(emp);
		System.out.println(map);
		
		map.remove("Alam Basha");
		System.out.println(map);
		
		
		
		

	}

}
