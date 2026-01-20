package Assignment;

import java.util.Iterator;

public class Question_22 {

	public static void main(String[] args) {

		for (int i = 1; i <= 4; i++) {

			if (i % 2 == 1) {
				for (int j = 1; j <=4 ; j++){
					System.out.print(j+ " ");
					
				}

			}
			
			else {
				for (char ch = 'a'; ch <= 'd' ; ch++) {
					System.out.print(ch + " ");
				}
				
			}
			System.out.println();

		}

	}
}
