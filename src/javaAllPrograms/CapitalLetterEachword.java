 package javaAllPrograms;

public class CapitalLetterEachword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Write a java program each letter should Capital letter given a string 
		
		String name="my name is khadar basha";
		
		String str="";
		
		String[] arr=name.split(" "); 
		//if " " provide space then you get out only first character UpperCase
		//if "" not provided space will get complete string UpperCase's
		
		for(int i=0;i<arr.length;i++) {
			
			char ch=arr[i].charAt(0);
			
			String c1=String.valueOf(ch).toUpperCase();
			
			String sub=arr[i].substring(1);//instead of 1 you provided 0 out put like this "Mmy Nname Iis Bbasha"
			
			str=str+c1+sub+" ";
			
		}
		System.out.println(str.trim());

	}

}
