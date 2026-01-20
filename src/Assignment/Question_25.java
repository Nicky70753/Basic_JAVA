package Assignment;

import java.util.Scanner;

public class Question_25 {
	
	public static void main(String[] args) {
		
		Scanner A  = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int num = A.nextInt(); 
		
		int Name  = num ;
		int Rev = 0 ; 
		
		for (int tem = num ; tem != 0; tem /= 10 ) { // Last digit will remove by dviding 10
			int digit = tem % 10;
			Rev = Rev * 10 + digit;
			
			
		}
		
		if (Name == Rev) {
			System.out.println(num + "is a palindrome");
		}else {
			System.out.println(num + "is not a palindrome ");
		}
		
		A.close();
	}

}
