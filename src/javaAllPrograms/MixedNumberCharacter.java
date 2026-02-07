 package javaAllPrograms;

public class MixedNumberCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Write a java program integer given String 
		
		String str="a1b2c3n4r1";
		
		for(int i=0;i<str.length();i++) {
			
			if(Character.isAlphabetic(str.charAt(i))) {
				
				System.out.print(str.charAt(i));
			}
			else{
				
				int x=Character.getNumericValue(str.charAt(i));
				
				for(int j=1;j<x;j++) {
					
					System.out.print(str.charAt(i-1));
				}
			}
		}

	}

}
