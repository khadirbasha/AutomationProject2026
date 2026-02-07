package javaAllPrograms;

public class EchawordReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Write a java program each word is reverse
		// O/p  ih woh era uoy 

		String str = "hi how are you";

		String[] word = str.split(" ");

		String rev = "";

		for (String w : word) {

			String reverser = "";

			for (int i = w.length() - 1; i >= 0; i--) {

				reverser = reverser + w.charAt(i);
			}

			//rev = rev + reverser + ""; if your not declare space get out put like this "ihwoherauoy"
			rev = rev + reverser + " ";

		}
		System.out.println(rev);
	}

}
