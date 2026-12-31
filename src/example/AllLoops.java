package example;

public class AllLoops {
	
	public static void main(String[] args) {
		
//		//While Loop
//		System.out.println("While Loop");
//		int i = 1;
//		while (i<=3) {
//			System.out.println(i);
//			i++;
//		}
//		
//		//Do-While Loop
//		System.out.println("Do-while Loop");
//		int b =6;
//		do {
//			System.out.println(b);
//			b++;
//		}while(b<5);
//		
//		//For Loop
//		System.out.println("For Loop");
//		for (i=1; i>5; i++) {
//			System.out.println(i);
//		}
//		
//		//For Odd numbers 2n+1
//		//For Sum numbers 2n
//		
//		int n =10;
//		for (i=0; i<6; i++) {
//			System.out.println(2*i+1);
//		}
		
//		for (int i=10; i>=0; i--) {
//			System.out.println(i);
//		}
//		
		
		//Break using loops
//		for (int i=1; i<5; i++) {
//			System.out.println(i);
//			System.out.println("Java is great");
//			if(i==2) {
//				System.out.println("End the loop");
//				break;
//			}
//		}
//		
		// Continue using loops
		for (int i=0; i<55; i++) {
			if(i==2) {
				System.out.println("End the loop");
				continue;
			}
			System.out.println(i);
			System.out.println("Java is great");
		}
	}
}
