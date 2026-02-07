package javaAllPrograms;

import java.util.HashMap;

class HashMapDemo{
	
	public static void main(String args[]) {
		
		
		
//		HashMap<String,Integer> map= new HashMap<String, Integer>();
		
		HashMap<String,Integer> map= new HashMap<>();
		
		map.put("John", 12345);
		
		map.put("Basha", 2181);
		map.put("reshu", 12345);
		
		System.out.println(map);
		
		System.out.println(map.get("Basha"));
		
		System.out.println(map.containsKey("moula"));
		
		System.out.println(map.containsValue(12345));
		
		map.put("Basha", 7353);
		System.out.println(map);
		
		map.replace("Basha", 73530);
		System.out.println(map);
		
		map.putIfAbsent("Basha", 775);
		System.out.println(map);
		map.remove("John");
		System.out.println(map);
	}
	
	
	
}