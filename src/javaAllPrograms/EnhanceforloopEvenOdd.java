package javaAllPrograms;

public class EnhanceforloopEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3, 4, 5, 6 };

		System.out.println("print even number ");

		for (int value : a) {

			if (value % 2 == 0) {

				System.out.println(value);
			}
		}
		System.out.println("odd even number ");

		for (int value : a) {

			if (value % 2 != 0) {

				System.out.println(value);
			}
		}

	}

}
