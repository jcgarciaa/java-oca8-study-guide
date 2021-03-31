package oca.chapter2;

import java.io.File;

public class EqualityOperator {

	public static void main(String[] args) {
		// 1. comparing two boolean values
		boolean x = true, y = false;
		System.out.println("x == y: " + (x == y));

		// 2. comparing two numeric values
		int a = 5;
		System.out.println("5 == 5.0: " + (a == 5.0)); // a is promoted to double and then compared to 5.0

		// 3. comparing two objects (actually the references to the objects not the objects itself)
		File file1 = new File("myFile.txt");
		File file2 = new File("myFile.txt");
		File file3 = file1;
		System.out.println("file1 == file2: " + (file1 == file2));
		System.out.println("file1 == file3: " + (file1 == file3));
		/* LESSON: all variables point to the same file, but only file1 and file3 point to the same object */

		byte w = 5, z = 10;
		double o = w + z;
	}
}
