package SimpleJavaProgram;

import java.util.Scanner;

public class Scc {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.println("enter your name");
		String name=sc.next();
		
		System.out.println("enter your address");
		String address=sc.next();
		System.out.println("enter your Email");
		String Email=sc.next();
		System.out.println("enter your Phone");
		int phone=sc.nextInt();
		
		System.out.println(age);
		
		System.out.println(name);
		System.out.println(address);
		System.out.println(Email);
		System.out.println(phone);
	}

}
