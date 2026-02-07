package javaAllPrograms;

public class RemoveSpacesCharacter {

	public static void main(String[] args) {
		
		 String str="B A S H A";
	        // String rep=str.replaceAll(" ","");
	        // System.out.println(rep);
	      
	        StringBuilder sb=new StringBuilder();
	        for(int i=0;i<str.length();i++){
	            char ch=str.charAt(i);
	            if(ch!=' '){
	                sb.append(ch);
	                
	            }
	            
	        }
	        System.out.println(sb);
		
		
	}

}
