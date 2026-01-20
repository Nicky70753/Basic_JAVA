package Assignment;

public class Question_6 {
	
	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		System.out.println(a++);  //10
		System.out.println(b--);  //20
		System.out.println(--a);  //10
		int c = b++;              //19
		System.out.println(c++);  //20
		System.out.println(b++);  //11
		System.out.println(++a);  //
		System.out.println(--c);  //
		System.out.println(--b);  //20
		System.out.println(a);    //11
		System.out.println(b);    //20
		System.out.println(c);    //19
	}
	

}
