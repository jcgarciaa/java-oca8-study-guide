package oca.chapter1;

// rules for legal identifiers:
// * the name must begin with a letter or a symbol (never with a number)
// * can contain numbers, symbols and non-english characters as ñ or ç
// * the only allowed symbols are dollar ($) and underscore (_)
// * the name can't be in the list of Java's reserved words

// by Java convention, class names should begin with a uppercase letter and use CamelCase
public class ValidIdentifier {
	// they are all valid but doesn't follow the Java conventions
	class iPad {}
	class $someclass {}
	class _anotherClass {}

	// by Java convention, variables names should begin with a lowercase letter and use CamelCase...
	String validIdentifier;
	String ñandu;

	// ... but class variables names should be in capital letters separated by an underscore
	static long MAX_VALUE;

	// they are all valid but doesn't follow the Java conventions
	String pão_de_açúcar;
	String $OK2Identifier;
	String _alsoOK1d3ntifi3r;

	// by Java convention, method names should begin with a lowercase letter and use CamelCase
	public void aReallyLongMethodName() {}

	// Java is case sensitive
	public void areallylongmethodname() {}

	// they are all valid but doesn't follow the Java conventions
	public void __SStillOkbutKnotsonice$() {}
}

