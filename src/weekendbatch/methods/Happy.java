package weekendbatch.methods;

public class Happy {
	public static void main(String[] args) {
       System.out.println(isHappy(123456789));
	}
	public static boolean isHappy(int num) {
		int res = srtSum(num);
		while(res!=1&&res!=4) {
			res = srtSum(res);
		}
		return res == 1;	
	}
	public static int srtSum(int num) {
		int sum = 0;
		while(num!=0) {
			int last = num%10;
			sum += last*last;
			num/=10;
		}
		return sum;
	}
}
