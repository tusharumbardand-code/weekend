package array;

public class IntroToArray {
	public static void main(String[] args) {

		int[] arr = { 10, 20, 300, 40, 50, 60,100 };
        int key = 500;
        
        System.out.println(secondMax(arr));
		

	}
	public static int secondMax(int [] arr) {
		int max = Integer.MIN_VALUE;
		int sMax = Integer.MIN_VALUE;
		for(int i = 0 ; i<arr.length;i++) {
			if(arr[i]>max) {
				sMax = max;
				max = arr[i];
			}else if(arr[i]>sMax) {
				sMax = arr[i];
			}
		}
		return sMax; 
	}
	public static int maxEle(int [] arr) {
		int max = Integer.MIN_VALUE;
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		return max;
	}

	public static int search(int[] array, int key) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == key) {
				return i;
			}
		}
		return -1;
	}

	public static void printData(int[] array) {
		System.out.print("[");
		for (int i = 0; i < array.length - 1; i++) {
			System.out.print(array[i] + ", ");
		}

		System.out.println(array[array.length - 1] + "]");

	}
}
