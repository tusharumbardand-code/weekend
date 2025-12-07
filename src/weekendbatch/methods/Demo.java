package weekendbatch.methods;

public class Demo {

	public static void add(int a, int b) {
		System.out.println(a + b);
	}

	public static void add(int a, int b, int c) {
		System.out.println(a + b + c);
	}

	public static void add(int a, int b, int c, int d) {
		System.out.println(a + b + c + d);
	}

	public static void main(String[] args) {
		add(50, 30);
		add(50, 80, 1, 2);
	}
}
