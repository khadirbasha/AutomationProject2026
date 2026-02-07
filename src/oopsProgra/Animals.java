package oopsProgra;

abstract class animal
{
	
	animal()
	{
		System.out.println("All animals.....!");
	}
	public abstract void soud();
}
class Dog extends animal
{
	
	Dog()
	{
		super();
	}
	public void soud() 
	{
		System.out.println("Dog is Barking");	
	}
}
class Lion extends animal
{

   Lion(){
	   
	   super();
   }
	public void soud() 
	{
		System.out.println("Lion is roar");
	}
}
public class Animals {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog d=new Dog();
		Lion l=new Lion();
		d.soud();
		l.soud();
		
		
		

	}

}
