package Assignment;

public class Question_7 {

	public static void main(String[] args) {

		int A = 10;
		int B = 20;

		System.out.println(A > B ? B++ : ++A); // 1
		System.out.println(A >= B ? A-- : B++); // 2
		System.out.println(A != B ? A : ++B); // 3
		System.out.println(A <= 10 ? --B : --A); // 4
		System.out.println(A); // 5
		System.out.println(B); //6

	}

}
