package SimpleJavaProgram;

public class Stringconcept1 {

	public static void main(String[] args) {
		String name="Chandra She78kar";  //string Literal444411
		
		
		//String str= new String("Savita");   ///using constructor
		//String is immutable: once we create the string it , the value of string cannot be changed.
		
		//Find out the lenghth of the string,In string space also behaves as character
		
		System.out.println(name.length());
		//how to find the specific character
		System.out.println(name.charAt(3));
		//Findout substring
		String sub=name.substring(8,13);
		System.out.println(sub);
		
	}
	

}
