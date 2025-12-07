package weekendbatch.methods;

public class MethodCall {

	public static void main(String[] args) {
		System.out.println(sum(4));
	}
	public static int sum(int num) {
		if(num==1) {
			return 1;
		}
		return num+sum(num-1);
	}
	
	
}
