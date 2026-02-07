package collectionsJava;

import java.util.HashSet;
import java.util.Iterator;

public class TableValuestorHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> name= new HashSet<String>();
		
		name.add("pinjari");
		name.add("khadir");
		name.add("moula");
		name.add("khadir");
		name.add("mouila");
		
		System.out.println(name);
		name.remove("pinjari");
		System.out.println(name);
		
		Iterator<String> it=name.iterator();
		System.out.println(it.next());
		
		for(String names:name) {
			
			System.out.println(names);
			if(names.contains("moula")) {
				
				names.charAt(1);
				
			}
		}

	}

}
