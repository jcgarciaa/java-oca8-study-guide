package oca.chapter2;

public class OperatorPrecedence {
/*
	1.	post-unary operators (x++, y--)
	2.	pre-unary operators (++x, --y)
	3.	other unary operators (+, -, !) (positive, negative)
	4.	multiplication, division, modulus (*, /, %)
	5.	addition, subtraction (+, -)
	6.	shift operators (<<, >>, >>>)
	7.	relational operators (<, >, <=, >=, instanceof)
	8.	equal, not equal (==, !=)
	9.	logical operators (&, ^, |) (and, exclusive or, inclusive or)
	10.	short-circuit logical operators (&&, ||)
	11.	ternary operators (someBoolean ? b : c)
*/

	public static void main(String[] args) {
		int x = 2 * 5 + 3 * 4 - 8; // 2*5, 3*4, 10+12, 22-8
		System.out.println("x = " + x);

		int y = 2 * ((5 + 3) * 4 - 8); // 5+3, 8*4, 32-8, 2*24
		System.out.println("y = " + y);

		System.out.println("x++ = " + x++); // increments after evaluation
		System.out.println("--y = " + --y); // decrements before evaluation

	}
}
