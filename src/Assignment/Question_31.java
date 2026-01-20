package Assignment;

public class Question_31 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		String s = "hello";
		String s1 = "Hello";
		int c = a + b;  // 10 + 20 = 30 c = 30 
		int d = 30;
		a = --a;  // a = 9
		a += b;   // += compound assignment operator  a = a+b a = 9+20 a = 29
		String s2 = new String("hello"); // 
		String s3 = new String("hello");
		System.out.println(a == b);   // False
		System.out.println(b < a++);  // 20 < 29 True
		System.out.println(c == d);  // 30 == 30  True
		System.out.println(a > --b);  // b-- = 19 b=19  30 > 19 True
		System.out.println(s == s1);  //  "hello"  == "Hello"  False
		System.out.println(s2 == s3); // "hello" == "hello"
		System.out.println(s2.equals(s3));  // True
		System.out.println(s.equalsIgnoreCase(s1));  // True
		System.out.println(s.equals(s3));  // true
		System.out.println(s1.equals(s));  // False
		System.out.println(a);  // 30
		System.out.println(b);  //19
	}

}
