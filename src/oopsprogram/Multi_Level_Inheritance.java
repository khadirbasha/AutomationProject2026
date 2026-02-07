package oopsprogram;

class D{
	
	int a;
	void display() {
		
		System.out.println(a);
	}
}

class T extends D{
	
	int b;
	void show() {
		
		System.out.println(b);
	}
}

class C extends T{
	
	int c;
	void print() {
		
		System.out.println(c);
	}
}

public class Multi_Level_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		C obj = new C();
		
//		obj.a=100;
//		obj.b=300;
//		obj.c=400;
		
//		obj.display();
//		obj.show();
//		obj.print();

	}

}
