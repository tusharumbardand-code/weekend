package weekendbatch.methods;

public class IntroToMethods {

	public static void main(String[] args) {
		
	if(isArmstrong(5)) {
		System.out.println("num is Armstrong");
	}else {
		System.out.println("num is not armstrong");
	}

	}

	public static int pow(int b, int e) {

		int res = 1;
		while (e > 0) {
			res = res * b;
			e--;
		}
		return res;

	}
	
	public static int countDigits(int num) {
		int count = 0;
		while(num!=0) {
			num/=10;
			count++;
		}
		return count;
	}
	
	
	
	public static boolean isArmstrong(int num) {//24---2---0
		int sum = 0;//0---16---20
		int copy = num;//24
		int digitCount = countDigits(num);//2
		while(num!=0) {
			sum += pow(num%10,digitCount);//0+16---16+4
			num/=10;
		}
		return sum==copy;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
