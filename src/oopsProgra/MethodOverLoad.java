package oopsProgra;

public class MethodOverLoad {
	
	int sum(int a, int b) {
		
		System.out.println(a+b);
		return (a+b);
	}
	
	int sum(int a,int b, int c) {
		
		System.out.println(a+b+c);
		return(a+b+c);
	}
	
	double sum(double a, double b) {
		
		System.out.println(a+b);
		return(a+b);
	}
	public static void main(String args[]) {
		
		MethodOverLoad ml=new MethodOverLoad();
		
		ml.sum(10, 20);
		ml.sum(10, 20, 30);
		ml.sum(10.50, 4.60);
	}

}
