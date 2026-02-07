package javaAllPrograms;

public class ReverseParticularString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//write a java program to Reverse Particular string  
		
		String str="hi how are you Automation selenium";
		
		String rev="Automation";
		
		// check if the word is exist in the string  
		 if(str.contains(rev)) {
			
			//find the start index of the word
			int startIndex=str.indexOf(rev);
			int endindex=startIndex+ rev.length();
				
			//Reverse the word
			StringBuilder sb= new StringBuilder(rev).reverse();
			
			//Replace original word with the reversed  word in the string 
			String result=str.substring(0,startIndex) + sb.toString() + str.substring(endindex);
			
			System.out.println(result);
			
		}

	}

}
