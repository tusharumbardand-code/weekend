package part2;

public class Test {

	public static int a = 50;
	
	static {
		System.out.println("static block 1");
	}

	public static void main(String[] args) {
		System.out.println("main start");
		System.out.println(Test.a);
		System.out.println("main end");
	}
	static {
		System.out.println("static block 2");
	}
	
	static {
		System.out.println("static block 3");
	}

}
