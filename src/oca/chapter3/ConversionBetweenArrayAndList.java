package oca.chapter3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConversionBetweenArrayAndList {

	public static void main(String[] args) {
		// conversion from List to array
		ArrayList<String> list = new ArrayList<>();
		list.add("hawk");
		list.add("robin");

		// ArrayList knows how to convert itself to an array, but it defaults the type to Object
		Object[] objectArray = list.toArray();
		System.out.println(objectArray.length);

		// it is possible to specify the type of the array to override that
		// the advantage of specify a size of '0' is that Java will create a new array of the proper size
		String[] stringArray = list.toArray(new String[0]);
		System.out.println(stringArray.length);

		// conversion from array to List
		// in this case the array and the List are linked, so changes in one collection affects the other
		String[] array = {"hawk", "robin"};
		List<String> arrayList = Arrays.asList(array);	// returns a fixed size list so it can't be modified (in size)
		for (String s : array) System.out.print(s + " "); System.out.println();
		System.out.println(arrayList);

		arrayList.set(1, "test");
		for (String s : array) System.out.print(s + " "); System.out.println();
		System.out.println(arrayList);

		array[0] = "new";
		for (String s : array) System.out.print(s + " "); System.out.println();
		System.out.println(arrayList);

		arrayList.remove(1); // throws UnsupportedOperationException at runtime because you are not allowed to change the size of the list

		// cool trick with varargs
		// this is handy when testing because it allows to create a list and populated in one line
		List<String> stringList = Arrays.asList("one", "two");
	}
}
