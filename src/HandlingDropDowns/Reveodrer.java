package HandlingDropDowns;

public class Reveodrer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//write a java program each word is reverse
		
		String str="my name is basha";
		
		String[] word=str.split(" ");
		
		String rev="";
		
		for(String w:word) {
			
			String reverseword="";
			
			for(int i=w.length()-1;i>=0;i--) {
				
				
				reverseword=reverseword+w.charAt(i);
				
				
			}
			
			rev=rev+reverseword+" ";
		}
		System.out.println("print each word is reverse:"+ rev);
		
	}

}
