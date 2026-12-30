package example;

public class StringMethods {

	public static void main(String[] args) {
		String name = "Rushi";
		//System.out.println(name);
		int value = name.length();   //Length of charters
		System.out.println(value);
		
		String lstring = name.toLowerCase(); //Used to convert string into uppercase and lowercase
		String ustring = name.toUpperCase();
		System.out.println(ustring);
		System.out.println(lstring);
		
		String str = "   Hello Java   ";  //Remove space
		System.out.println(str.trim());
		
		System.out.println(name.substring(3));  //return from given index value
		System.out.println(name.substring(2,4)); //gives start and end index value
		
		System.out.println(name.replace('R', 'i')); //replace word in string
		
		System.out.println(name.startsWith("Ru")); //check true or false
		System.out.println(name.endsWith("ii"));
		
		System.out.println(name.charAt(2)); //gives value based on index
		System.out.println(name.indexOf("s")); //gives index value based on string
		System.out.println(name.lastIndexOf("R"));//search from last index to first

		System.out.println(name.equals("Rushi"));  //compare string
		System.out.println(name.equalsIgnoreCase("rushi")); // does not affect the uppercase and lowerrcase for result
		
		
		
	}

}
