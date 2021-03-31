package oca.chapter2;

// conditional operator (&&, ||) (aka. short-circuit operators) are nearly identical as logical operators
// except that the right hand of the expression may never be evaluated if the final result can be determined by the left hand of the expression
public class ConditionalOperator {

	public static void main(String[] args) {
		int x = 6;
		boolean y = (x >= 6) || (++x <= 7);
		// because x >= 6 is true, the increment operator on the right hand is never evaluated
		System.out.println(x);

		// with logical operators both sides of the expression are always evaluated
		boolean z = (x >= 6) | (++x <= 7);
		System.out.println(x);
	}
}
