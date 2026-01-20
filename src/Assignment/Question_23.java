package Assignment;

import java.util.Iterator;

public class Question_23 {

	public static void main(String[] args) {

		for (int i = 1; i <= 4; i++) {    
			for (int j = 1; j <= 4; j++) {

				if (i == 1) {                     // 1 , 2, 3 , 4
					System.out.print(j + " ");

				}
				else if (i ==2) {
					System.out.print((j ==3 ? 0 : j + 4)+ " ");
					
					
 				}
				else if (i == 3) {
					System.out.print((j+1)+" ");
				}
				else if (i == 4) {
					System.out.print((j == 1 ? 6 : j - 2) + " ");
					
				}

			}
			System.out.println();

		}

	}
}
