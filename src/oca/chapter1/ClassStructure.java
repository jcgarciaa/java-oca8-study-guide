// 1° ---- package declaration (not required)
package oca.chapter1;

// 2° ---- import statements (not required)
// import java.lang.String
// import java.lang.System

// 3° ---- class declaration (required)
public class ClassStructure {

	// 4° ---- field declarations (not required)
	// 4° ---- method declarations (not required)

	// method signature: access modifier + ... + return type + method name + parameters list
	// parameters list: compiler accepts any of: String[] args, String args[] or String... args
	// '...' are called varargs (variable argument lists)
	public static void main(String[] args) {
		System.out.println("Welcome!");
		System.out.println(args[0]);
		System.out.println(args[1]);
	}
}
