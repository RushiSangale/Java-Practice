package example;
import java.util.Scanner;

public class TakingInput {

	public static void main(String[] args) {
		System.out.println("Taking Input from the user");
		Scanner scanner = new Scanner(System.in);
		
//		System.out.println("Enter Number 1");
//		int a = scanner.nextInt();
//		System.out.println("Enter number 2");
//		int b = scanner.nextInt();
//		int sum = a+b;
		
		String str = scanner.nextLine();
		System.out.println(str);
		
	}
}
