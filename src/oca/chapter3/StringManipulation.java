package oca.chapter3;

public class StringManipulation {

	public static void main(String[] args) {
		String start = "AniMal   ";
		String trimmed = start.trim();
		String lowercase = trimmed.toLowerCase();
		String result = lowercase.replace('a', 'A');
		System.out.println(result);

		// StingBuilder and StringBuffer do the same thing but StringBuilder is faster because is not thread safe
		StringBuilder alphabet = new StringBuilder();
		for (char i = 'a'; i <= 'z'; i++)
			alphabet.append(i);
		System.out.println(alphabet);
	}
}
