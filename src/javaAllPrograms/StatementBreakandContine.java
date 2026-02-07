package javaAllPrograms;

public class StatementBreakandContine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<=10;i++) {
			
			
			if(i>5) {
				
				// If we want skip the for look or want skip the iteration 
				//we can use continue
//				continue;
				
				break;
				// break will break the loop it will not allowed any further the statement to be executed
				
			}
			
			System.out.println("value "+i);
		}

	}

}
