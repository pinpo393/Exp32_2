
public class Main {

	public static void main(String[] args) {

		Calculator c1 = new Calculator();

		System.out.println(c1.add(2, 3));
		System.out.println(c1.add(1, 2, 3));
		System.out.println(c1.add(10, 20, 30, 40, 50));
		System.out.println(c1.add());
	}
}
