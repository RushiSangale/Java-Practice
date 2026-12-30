package example;

public class PracticeSet3 {

	public static void main(String[] args) {
		
		//Question1
		String name = "Rushikesh";
		name =name.toLowerCase();
		System.out.println(name);
		
		//Question2
		String text = "To Lower Case";
		text = text.replace(" ", "_");
		System.out.println(text);
		
		//Question3
		String letter = "Dear <name>,Thanks a lot!";
		letter = letter.replaceAll("<name>", "Peter");
		System.out.println(letter);
		
		//question4
		String str = "This String contains        double and triple spaces";
		System.out.println(str.indexOf("  ")); //Check where is double space in string
		
		//Question5
		String dear = "Dear Gaura, loving my life with you";
		System.out.println(dear);
		
	}

}
