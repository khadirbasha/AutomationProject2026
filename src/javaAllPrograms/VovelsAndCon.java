  package javaAllPrograms;

public class VovelsAndCon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Write a java program count vowels and cons given String 
		
		String str="Selenium and Java";
		
		
		int Vowel=0;
		int cons =0;
		
		for(int i=0;i<=str.length()-1;i++) {
			
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u') {
				
				Vowel++;
			}
			else {
				
				cons++;
				
			}
		}
		
		System.out.println("No of Vowels:" +Vowel);
		System.out.println("Print no of consonate:" +cons);

	}

}
