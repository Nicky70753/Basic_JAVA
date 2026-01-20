package Assignment;

import java.util.Scanner;

public class Question_28 {

	public static void Check(int num) {

		if (num % 2 == 0) {
			System.out.println(num + " is even");

		} else {
			System.out.println(num + " is odd");
		}

	}
	public static void main(String[] args) {
		Scanner A = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int num = A.nextInt();
		
		Check(num);
		
		
	}

}
