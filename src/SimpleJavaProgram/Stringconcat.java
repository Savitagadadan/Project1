package SimpleJavaProgram;

public class Stringconcat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String Firstname="Chandra";
		String middlename="Shekar";
		String Lastname= "Sharma";
// first method
		String Fullname=Firstname.concat(Lastname);
		System.out.println(Fullname);
		
//second method
		String completename=Firstname+ " " +middlename + " " +Lastname ;
		System.out.println(completename);
	}

}
