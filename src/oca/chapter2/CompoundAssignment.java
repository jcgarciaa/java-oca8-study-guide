package oca.chapter2;

public class CompoundAssignment {

	public static void main(String[] args) {
		long x = 10;
		int y = 5;

		y = (int)(y * x);
		y *= x; // Java casts y to long then do the arithmetic operation and then cast the result back to int

		String s = "";
		s += 2;
		s += 'c';
		s += false;
		System.out.println(s);
	}
}
