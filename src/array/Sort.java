package array;

public class Sort {
	public static void main(String[] args) {
		int[] a = { 4,3,2,1 };
		IntroToArray.printData(a);
		mergeSort(a);
		IntroToArray.printData(a);
	}

	public static void mergeSort(int[] arr) {
		if (arr.length == 1) {
			return;
		}
		int mid = arr.length / 2;
		int[] arr1 = new int[mid];
		int[] arr2 = new int[arr.length - mid];
		for (int i = 0; i < arr1.length; i++) {
			arr1[i] = arr[i];
		}
		for (int i = 0; i < arr2.length; i++) {
			arr2[i] = arr[mid + i];
		}
		mergeSort(arr1);
		mergeSort(arr2);
		addTwoArrays(arr1, arr2, arr);

	}

	public static void addTwoArrays(int[] arr1, int[] arr2, int[] newArray) {

		int p1 = 0;
		int p2 = 0;
		int p3 = 0;
		while (p1 < arr1.length && p2 < arr2.length) {
			if (arr1[p1] < arr2[p2]) {
				newArray[p3] = arr1[p1];
				p1++;
				p3++;
			} else {
				newArray[p3] = arr2[p2];
				p2++;
				p3++;
			}
		}
		while (p2 < arr2.length) {
			newArray[p3] = arr2[p2];
			p3++;
			p2++;
		}

		while (p1 < arr1.length) {
			newArray[p3] = arr1[p1];
			p1++;
			p3++;
		}
		
	}

}
