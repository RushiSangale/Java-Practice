package example;
import java.util.Scanner;

public class PercentageCalculation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Percentage Calculation");
		
		System.out.println("Enter Marathi Marks");
		int marathi = sc.nextInt();
		System.out.println("Enter English Marks");
		int english = sc.nextInt();
		System.out.println("Enter Hindi Marks");
		int hindi = sc.nextInt();
		System.out.println("Enter Math Marks");
		int math = sc.nextInt();
		System.out.println("Enter Science Marks");
		int Science = sc.nextInt();
		int total = marathi+english+hindi+math+Science;
		double percentage = (total/500.0)*100;
		System.out.println("Total Marks = " + total);
		System.out.println("Percentage = " + percentage + "%");

	}
	
}
