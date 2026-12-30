package example;

import java.util.Scanner;

public class ConditionalsStatement {

	public static void main(String[] args) {
//		int age = 21;
//		if(age>18) {
//			System.out.println("yes you can drive ");
//		}
//		else {
//			System.out.println("you can't drive");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		int name;
		name = sc.nextInt();
		if (name>25) {
			System.out.println("You are chutiya");
		}else if(name<30) {
			System.out.println("You Are MahaChutiya");
			
		}else {
			System.out.println("You are Good guy");
		}
		
	}

}
