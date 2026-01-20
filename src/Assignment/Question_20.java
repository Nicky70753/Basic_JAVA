package Assignment;

public class Question_20 {

	public static void main(String[] args) {

		for (int i = 1; i <= 2; i++) { // 1 // 2

			for (int j = 1; j <= 4; j++) { // 1
				System.out.print(i + " ");

			}
			System.out.println();

			char ch = (char)('a'+i-1); // a = 97 b =98 ('a' + (i - 1 ))
			for (int j = 1; j <= 4; j++) {
				System.out.print(ch+" "); 
			} // i = 1 [97 + (1-1)] i = 97 which means 'a '
			System.out.println();

		}
	}
}
