package javaAllPrograms;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Write a java program remove duplicate given string
		String str="abbadacdcd";
		
		StringBuilder sb= new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
			
			
		  char ch=str.charAt(i);
		  
		  int idx=str.indexOf(ch,i+1);
		  
		  if(idx==-1) {
			  
			  sb.append(ch);
		  }
		}
		System.out.println(sb);
	     

	}

}

