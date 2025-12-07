package weekendbatch.methods;

public class CheckTheNumber {

	public static void main(String[] args) {
		System.out.println(checkNum(51));

	}
	
	public static String checkNum(int num) {
		if(num%2==0) {
			return "Even";
		}else {
			return "Odd";
		}
	}

}
