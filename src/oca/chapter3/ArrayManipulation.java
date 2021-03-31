package oca.chapter3;

import java.util.Arrays;

public class ArrayManipulation {

	public static void main(String[] args) {
		// on declaration capacity must be specified either way
		int[] a = new int[3];		 // explicitly - specified capacity, initialized to default values
		int[] b = new int[] {1,2,3}; // implicitly - calculated capacity, array of N elements initialized to given values
		int[] c = {1,2,3};			 // implicitly (enhanced) - calculated capacity, array of N elements initialized to given values

		// for multidimensional arrays only the main dimension it's required on declaration
		int[][] d = new int[3][];
		int[][] e = new int[3][2];
		int[][] f = {new int[2], new int[4], new int[3]}; // arrays doesn't have to be rectangular
		int[][] g = {{1}, {3,4,5}, {7,8}}; // arrays doesn't have to be rectangular

		// length prints the capacity of the array not the number of elements it contains
		String[] mammals = {"monkey", "chimp", "donkey"};
		System.out.println(mammals.length);

		String[] birds = new String[6];
		System.out.println(birds.length);

		// Java provides a method to sort arrays
		int[] numbers = {6, 9, 1};
		Arrays.sort(numbers);
		for (int i = 0; i < numbers.length; i++)
			System.out.print(numbers[i] + " "); // the result is 1 6 9 as expected
		System.out.println();

		// strings are sorted alphabetically (first numbers, then uppercase letters and then lowercase letters)
		String[] strings = {"10", "9", "100"};
		Arrays.sort(strings);
		for (String string : strings)
			System.out.print(string + " "); // the result is 10 100 9
		System.out.println();

		// Java also provides a method to search elements within an already sorted array
		// if target element is found then it returns the index of the element
		// if the target element is not found it returns one less than the index where it should be (but negated) to maintain the order (-1 * i -1)
		int[] moreNumbers = {2, 4, 6, 8};
		System.out.println(Arrays.binarySearch(moreNumbers, 2)); // 0
		System.out.println(Arrays.binarySearch(moreNumbers, 4)); // 1
		System.out.println(Arrays.binarySearch(moreNumbers, 1)); // -1 (-1 * 0 -1)
		System.out.println(Arrays.binarySearch(moreNumbers, 3)); // -2 (-1 * 1 -1)
		System.out.println(Arrays.binarySearch(moreNumbers, 9)); // -5 (-1 * 4 -1)

		// if the array is not sorted the result is not predictable
		int[] otherNumbers = {3, 2, 1};
		System.out.println(Arrays.binarySearch(otherNumbers, 2)); // 1
		System.out.println(Arrays.binarySearch(otherNumbers, 3)); // ?

	}
}
