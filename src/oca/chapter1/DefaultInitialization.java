package oca.chapter1;

public class DefaultInitialization {
	// instance variables (aka. fields) don't require initialization, they are given a default value upon declaration
	private String name;	 // defaults to 'null'
	private int age;		 // defaults to '0' (same as byte, short and long)
	private char gender;	 // defaults to '\u0000' (NUL)
	private boolean isAlive; // defaults to 'false'
	private double amount;	 // defaults to '0.0' (same as float)

	// class variables (aka. static fields) don't require initialization either, they are given a default value upon declaration
	public static String version;

	public int someMethod() {
		// local variables must be initialized; the compiler throws a 'Variable might not been initialized' error otherwise
		int x = 1;
		int y = 2;
		return x + y;
	}
}
