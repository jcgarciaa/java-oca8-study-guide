package oca.chapter3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListManipulation {

	public static void main(String[] args) {
		// pre Java 5 constructors (default type for content is Object)
		ArrayList list1 = new ArrayList();		// default capacity (10) but doesn't fill any
		ArrayList list2 = new ArrayList(5);		// specific capacity but doesn't fill any
		ArrayList list3 = new ArrayList(list2);	// copy size and contents of the given list

		// post Java 5 constructors (introducing generics)
		ArrayList<String> list4 = new ArrayList<String>();

		// post Java 7 constructors
		ArrayList<String> list5 = new ArrayList<>(); // Java already know it's a list of strings (left) so it's redundant specify it (right)

		// add to the end of the list (it always returns true)
		list1.add("hawk");
		list1.add(Boolean.TRUE);
		list1.add(1); // prior to Java 5 this would cause an exception since '1' is not an object; because of the autoboxing feature '1' is converted to Integer.valueOf(1)

		// add to a specific position (it doesn't return anything)
		list5.add(0, "hawk");
		list5.add(1, "robin");
		list5.add(0, "blue jay");
		list5.add(1, "cardinal");

		// ArrayList implements toString() so it prints the content of the list instead of [Ljava.lang.Object@12345
		System.out.println(list1);
		System.out.println(list5);

		// remove the first matching value (it returns whether it removes something)
		System.out.println("was 'owl' removed?: "+ list5.remove("owl"));
		System.out.println("was 'robin' removed?: "+ list5.remove("robin"));

		// remove the element at a specific position (it returns the removed element)
		System.out.println("remove the first element: "+ list5.remove(0));
		System.out.println(list5);

		// replace the element at a specific position (it returns the old element)
		list5.set(0, "owl");
		System.out.println(list5);

		// verify if a element is contained in the list
		System.out.println("is 'cardinal' on the list?: "+list5.contains("cardinal"));
		System.out.println("is 'hawk' on the list?: "+list5.contains("hawk"));

		// two ArrayList are equal if they have the same elements and in the same order
		System.out.println(list2.equals(list4));
		list2.add("a");
		System.out.println(list2.equals(list4));
		list4.add("a");
		System.out.println(list2.equals(list4));
		list2.add("b");		// a, b
		list4.add(0, "b");	// b, a
		System.out.println(list2.equals(list4));

		// ArrayList doesn't have a length as arrays but it has a size
		// if size is 0 the ArrayList is empty
		System.out.println("is empty?: "+ list3.isEmpty());
		System.out.println("size: "+ list3.size());
		System.out.println("is empty?: "+ list5.isEmpty());
		System.out.println("size: "+ list5.size());

		// discard all the elements of the list
		list1.clear();
		list2.clear();
		list3.clear();
		list4.clear();
		list5.clear();

		/* LESSON: take special care when autoboxing into Integer */
		List<Integer> ints = new ArrayList<>();
		ints.add(1);	// autoboxed to Integer.valueOf(1)
		ints.add(2);	// autoboxed to Integer.valueOf(2)
		ints.remove(1);	// not autoboxed because there is a method with an int argument so it calls it removing position '1' instead of object '1'
						// it could be overrided by using ints.remove(new Integer(1)) forcing Java to use the wrapper class
		System.out.println(ints);

		// Java provides a method to sort lists (very similar to sort arrays)
		List<Integer> numbers = new ArrayList<>();
		numbers.add(99);
		numbers.add(5);
		numbers.add(81);
		Collections.sort(numbers);
		System.out.println(numbers);
	}
}
