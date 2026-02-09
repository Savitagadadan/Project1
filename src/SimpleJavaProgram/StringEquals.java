package SimpleJavaProgram;

public class StringEquals {

	public static void main(String[] args) 
	{
		String Firstname="Chandra";
		String middlename="Shekar";
		String Lastname= "chandra";
		
		String firstletter="A";
		String Lastletter="B";
		int A=80;
		int B=60;
		
		boolean ans=Firstname.equals(Lastname);
		System.out.println(ans);
		boolean ans1=Firstname.equalsIgnoreCase(Lastname);
		System.out.println(ans1);
		
		int comp=Firstname.compareTo(Lastletter);
		System.out.println(comp);
		
		System.out.println(B+A + "It is sum of a and b");
		
		int firstappearance=middlename.indexOf("a");
		System.out.println(firstappearance);
		
		int lastappearance=middlename.lastIndexOf("a");
		System.out.println(lastappearance);
		
		String upper=middlename.toUpperCase();
		System.out.println(upper);
		String lower=upper.toLowerCase();
		
		System.out.println(lower);
		
		//replace character with anyother
		String replace=middlename.replace("a", "d");
		System.out.println(replace);
		
		String name="Savita";
		boolean ans2=name.contains("vi");
		System.out.println(ans2);
	boolean ans3=	name.startsWith("C");
		System.out.println(ans3);
		System.out.println(name.split(name));

	}

}
