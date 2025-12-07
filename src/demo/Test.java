package demo;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 ");
		int num1 = sc.nextInt();
		System.out.println("Enter num2 ");
		int num2 = sc.nextInt();
		System.out.println("Enter Operator");
		char op = sc.next().charAt(0);
		switch (op) {

		case '+': {
			System.out.println(num1 + num2);
			break;
		}

		case '-': {
			System.out.println(num1 - num2);
			break;
		}
		case '*': {
			System.out.println(num1 * num2);
			break;
		}
		case '/': {
			System.out.println(num1 / num2);
			break;
		}
		case '%': {
			System.out.println(num1 % num2);
			break;
		}
		case '^': {
			System.out.println(Math.pow(num1, num2));
			break;
		}
		default: {
			System.out.println("Invalid Operator");
		}

		}
	}
}