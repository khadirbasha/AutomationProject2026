package oopsprogram;

class Parent{
	
	void display(int a) {
		
		System.out.println(a);
	}
}

class child1 extends Parent{
	
	//Having 2 methods in class common method is display coming from Parent class
	
	void show(int b) {
		
		System.out.println(b);
	}
}

class child2 extends Parent {
	
	//Having 2 methods in class common method is display coming from Parent class
	
	void show2(int c) 
	{
		
		System.out.println(c);
	}
}

public class HierarchyInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//one parent can have multiple child class
		
		child1 ch = new child1();
		ch.display(100);
		ch.show(300);
		
		child2 ch2 = new child2();
		
		ch2.show2(200);
		ch2.display(300);
		
		
		

	}

}
