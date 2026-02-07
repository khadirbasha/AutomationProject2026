package javaAllPrograms;

public class OccuranceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="Java Program Java Oops";
		
		int countvalue=str.length();
		
		int totalcount=str.replace("a", "").length();
		
		int count=countvalue-totalcount;
		
		System.out.println("Number of occurance 'a' is:"+ count);
		
	}

}
