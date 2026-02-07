package javaAllPrograms;

import java.util.LinkedHashSet;

public class RemDuplicatChAndSpeciaLCh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1 = "bash@a#&ba";
        String output = removeDuplicatesAndSpecialCharacters(s1);
        System.out.println(output);  // Expected output: "bash"
    }

    public static String removeDuplicatesAndSpecialCharacters(String input) {
        // Using LinkedHashSet to maintain the order and remove duplicates
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        
        // Iterate through each character in the string
        for (char c : input.toCharArray()) {
            // Add only alphabetic characters to the set
            if (Character.isLetter(c)) {
                set.add(c);
            }
        }

        // Building the result string from the LinkedHashSet
        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }

        return result.toString();
    }
}
