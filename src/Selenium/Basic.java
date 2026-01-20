package Selenium;



public class Basic {
	
	public static void main(String[] args) {
		
		String S = "Nithish";
		String P = S;
		System.out.println(S);
		System.out.println(P);
		System.out.println(S==P);
		S="mandayan"; 
		System.out.println(S);
		System.out.println(P);
		System.out.println(S==P); 
		
		String A = new String("Karthik");     
		String B = new String("karthik");
		System.out.println(A);
		System.out.println(B);
		System.out.println(A==B);
		System.out.println(A.equals(B));
		System.out.println(A.equalsIgnoreCase(B));
		
		
		
		
		
		

	}
	
	

}
