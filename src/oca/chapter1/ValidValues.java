package oca.chapter1;

public class ValidValues {
	int intValue;
	long longValue;
	double doubleValue;
	float floatValue;

	{
		// number literals can be splitted with underscores for readability (underscores can be only between digits)
		intValue = 1_234_567_890;

		// non-decimal literals are taken as int, so for numbers beyond int's threshold a suffix must be used
		longValue = 999_999_999_999_999_999L;

		// number literals can be written in decimal, octal, hexadecimal or binary systems
		doubleValue = 15.0;	  // decimal
		doubleValue = 017.0;  // octal (prefixed with '0')
		doubleValue = 0xF;	  // hexadecimal (prefixed with '0x') -- no case sensitive
		doubleValue = 0b1111; // binary (prefixed with '0b') -- no case sensitive
		/* LESSON: binary and hexadecimal literals can't be floating point */

		// decimal literals are taken as double, so for float numbers a suffix must be used
		floatValue = 0.0F;
		floatValue = 0.0f;
	}

}
