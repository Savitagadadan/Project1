package Oopsconcepts;
//Encapsulation refers to the binding of fieldsand the methods inside a single classand tryto preventthe access of
//properties in another class with the help of multiple access modifiers..with the help of enca[sulation we  are able to
//achieve data hiding.
class batch8
{
	public int age=20;
	private String name="Savita";
	public void setname(String naam)
	{
		if(age>25)
		{
			name=naam;
		}
	}
	public String getname()
	{
		return name;
	}
}

public class Encapse {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		batch8 b8=new batch8();
		b8.setname("Sudha");
		System.out.println("Print the name as:" + b8.getname());

	}

}
