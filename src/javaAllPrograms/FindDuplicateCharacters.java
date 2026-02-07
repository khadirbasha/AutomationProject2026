package javaAllPrograms;

public class FindDuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//find the duplicate character 
		
		String str="bassha";
		
		char ch[]=str.toCharArray();
		System.out.println("Find duplicate character in");
		for(int i=0;i<ch.length;i++) {
			
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j])
				{
				
				System.out.print(ch[i]);
			}
		}			
	
	}

	}
}