package javaPrograms;

public class NumberofVowelsnConsonents {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		String str="Iwanttogetjobsson";
		int Vcount=0;
		int Ccount=0;
		int len=str.length();
		
	for(int i=0; i<=len-1; i++) {
		
		if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u') {
			
			Vcount++;
		}
		
		else {
			
			Ccount++;
		}
	}
	  System.out.println("Number of Vowels" +Vcount);
	  System.out.println("Number of Consonents" +Ccount);
	}
}
