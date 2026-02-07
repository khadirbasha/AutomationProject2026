package radioButtons;

public class Reveser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="my name is raju";
		
		String[]  word=str.split(" ");
		
		String reverseString=" ";
		
		for(String w:word) {
			
			
			String reversewords="";
			
			
			for(int i=w.length()-1;i>=0;i--) {
				
				reversewords=reversewords+w.charAt(i);
				
			}
			
			reverseString=reverseString+reversewords+" ";
		}
		
   System.out.println(reverseString);
	}

}
