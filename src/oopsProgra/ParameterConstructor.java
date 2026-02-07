package oopsProgra;


class Student2{
	
	int id;
	String name;
	double marks;
	
	
	Student2(int i,String n,double m)
	{
		
		id =i;
		name=n;
		marks =m;
		
		
	}
	
	void Display()
	{
		System.out.println("print id and name");
	}
}

public class ParameterConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student2 st = new Student2(4312,"basha",346.3);
		st.Display();
		

	}

}
