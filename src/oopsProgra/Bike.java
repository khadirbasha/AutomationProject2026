package oopsProgra;


class NewBike
{
	static String name="basha";
	
	public void NewBike()
	{
		System.out.println("print new bike");
		
	}
class HondaBike extends NewBike
{
	
	public void AllBike()
	{
		
		System.out.println("println all bike news");
	}
}
}

public class Bike {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NewBike b1= new NewBike();
		System.out.println(b1);
		
		System.out.println(NewBike.name);
		System.out.println();
		
		

	}

}
