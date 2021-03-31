package oca.chapter2;

// logical operators (&, |, ^) may be applied to boolean and numeric data types
public class LogicalOperator {

	public static void main(String[] args) {
		// when they're applied to boolean data types they're called logical operators
		System.out.println("true  & true  : " + (true & true));
		System.out.println("true  & false : " + (true & false));
		System.out.println("false & true  : " + (false & true));
		System.out.println("false & false : " + (false & false));

		System.out.println("true  | true  : " + (true | true));
		System.out.println("true  | false : " + (true | false));
		System.out.println("false | true  : " + (false | true));
		System.out.println("false | false : " + (false | false));

		System.out.println("true  ^ true  : " + (true ^ true));
		System.out.println("true  ^ false : " + (true ^ false));
		System.out.println("false ^ true  : " + (false ^ true));
		System.out.println("false ^ false : " + (false ^ false));

		// when they're applied to numeric data types they're called bitwise operators
	}
}
