package programtopicInheritance;

public class Admin extends Developer{
	
	public void Manage() {
		
		super.read();//super key word refer to the parent variable
		write();
		
		System.out.println("Manage code");
	}
	
	public void read() {
		System.out.println("admin Read code");
	}

}
