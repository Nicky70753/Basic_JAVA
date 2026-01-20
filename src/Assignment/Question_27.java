package Assignment;

import java.lang.foreign.AddressLayout;

import java.util.Scanner;

public class Question_27 {

	public static void Numbers(int num1, int num2) {
		int sum = num1+num2;
		System.out.println("The sum is "+ sum);
		
	}

	public static void main(String[] args) {
		Scanner A = new Scanner(System.in);
	

		System.out.println("Enter the first num : ");
		int num1 = A.nextInt();

		System.out.println("Enter the second num : ");
		int num2 = A.nextInt();
		
	
		Numbers(num1, num2);




	A.close();

	}

}
