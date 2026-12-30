package example;

public class LogicalOperators {

	public static void main(String[] args) {
		
		//And Operators need all condition must be true
		System.out.println("AND Operator");
		boolean a = true;
		boolean b = true;
		boolean c = true;
		
		if (a && b && c) {
			System.out.println("Yes");
		}
		else {
			System.out.println("N0");
		}
		
		//OR operators needs only one condition true
		System.out.println("OR Operator");
		boolean A = true;
		boolean B = false;
		boolean C = false;
		
		if (A || B || C) {
			System.out.println("Yes");
		}
		else {
			System.out.println("N0");
		}
		
	}

}
