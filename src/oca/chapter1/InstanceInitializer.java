package oca.chapter1;

public class InstanceInitializer {
	// ---- 1° ----
	// field and instance initializer blocks run in the same order they appear in the file
	// meaning that you can't refer to a variable that has not been declared yet from an instance initializer block
	private String name = "aaaa";
	{
		System.out.println("before instance initializer: " + name);
		name = "bbbb";
		System.out.println("after instance initializer: " + name);
	}

	// ---- 2° ----
	// constructor runs after ALL field and instance initializer blocks
	public InstanceInitializer() {
		System.out.println("before constructor initializer: " + name);
		name = "cccc";
		System.out.println("after constructor initializer: " + name);
	}

	public InstanceInitializer(String name) {
		this();
		this.name = name;
		System.out.println("after constructor initializer: " + name);
	}

	public static void main(String[] args) {
		InstanceInitializer test = new InstanceInitializer("xxxx");
		System.out.println("after object creation: " + test.name);
	}

	{
		System.out.println("before another instance initializer: " + name);
		name = "dddd";
		System.out.println("after another instance initializer: " + name);
	}
}
