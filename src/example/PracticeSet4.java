package example;

import java.util.Scanner;

public class PracticeSet4 {

	public static void main(String[] args) {
		
		//Question 1
		Scanner sc = new Scanner(System.in);
//		byte m1;
//		byte p1;
//		byte c1;
//		System.out.println("Caluculate Marks");
//		System.out.println("Enter Your Math Marks ");
//		m1 = sc.nextByte();
//		System.out.println("Enter Your physics Marks");
//		p1 = sc.nextByte();
//		System.out.println("Enter Your Chemistry marks");
//		c1 = sc.nextByte();
//		
//		double avg = (m1+c1+p1)/3.0;
//		System.out.println("Total Average of 3 subject is : " + avg);
//		if(avg>=40 && m1>=33 && p1>=33 && c1>=33) {
//			System.out.println("Congrats, You have been Promoted");
//		}
//		else {
//			System.out.println("You are not promoted ! Please try again!!!");
//		}
//		
		//Question2
		System.out.println("Enter Your Income in Lakhs");
		float tax=0;
		float income =sc.nextFloat();
		
		if(income<2.5) {
			tax = tax+0;
			
		}
		else if(income>2.5f && income <5f) {
			tax = tax + 0.05f*(income -2.5f);
		}
		else if (income>5f && income <10f) {
			tax = tax +0.05f * (5f- 2.5f);
			tax = tax +0.2f * (income - 5f);
		}
		else if (income>10.0f) {
			tax = tax +0.05f * (5f- 2.5f);
			tax = tax +0.2f * (10f- 5f);
			tax = tax + 0.3f * (income - 10f);
		}
	
			System.out.println("Total Paid tax :" + tax);
		
	}

}
