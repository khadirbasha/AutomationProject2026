package javaPrograms;

public class EachWordCapital {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name="my name is khadir basha";
		
		String str="";
		
		String[] arr=name.split(" ");
		
		for(int i=0;i<arr.length;i++) {
			
			char ch=arr[i].charAt(0);
			
			String s1=String.valueOf(ch).toUpperCase();
			
			String sub=arr[i].substring(1);
			
			str=str+s1+sub+ " ";
			
		}
		
		System.out.println(str.trim());

	}

}
