package oca.chapter3;

public class InOutParameter {

	public static void main(String[] args) {
		String roar1 = "roar";
		StringBuilder roar2 = new StringBuilder("roar");
		new Lion().roar(roar1, roar2);
		System.out.println(roar1 +" "+ roar2);
	}
}

class Lion {
	public void roar(String arg1, StringBuilder arg2) {
		arg1.concat("!!!");
		arg2.append("!!!");
	}
}