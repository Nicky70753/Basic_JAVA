package Assignment;

import javax.print.attribute.standard.PrinterName;

public class Question_26 {
	
	public static void name(String name) {
		for (int i = 1; i <=10 ; i++) {
			System.out.println(i + ". " + name);
		}
		
	}
	public static void main(String[] args) {
		String Nam = "Nithish";
		name(Nam);
	}

}
