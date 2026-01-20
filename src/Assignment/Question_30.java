package Assignment;

import java.util.Scanner;

public class Question_30 {

	public static void Large_Numbers(int num1, int num2) {

		if (num1 > num2) {
			System.out.println(num1 + "is the largest number.");

		} else if (num2 > num1) {
			System.out.println(num2 + "is the largest number.");

		} else {
			System.out.println("Both numbers are equal");
		}

	}
	public static void main(String[] args) {
	     Scanner A = new Scanner(System.in);
	     
	     System.out.println("Enter the first number :");
	     int number1 = A .nextInt();
	     
	     System.out.println("Enter the second number : ");
	     int number2 = A .nextInt();
	     
	     Large_Numbers(number1, number2);
	     
	     A.close();
	}

}
