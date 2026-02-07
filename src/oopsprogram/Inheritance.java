package oopsprogram;

class A {

	int a = 100;

	void display() {

		System.out.println(a);
	}

}

class B extends A {

	int a = 200;

	void show() {

		System.out.println(a);
	}
}

public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		B obj = new B();
		System.out.println(obj.a);

		System.out.println(obj.a);
		
		obj.display();
		obj.show();

	}

}
