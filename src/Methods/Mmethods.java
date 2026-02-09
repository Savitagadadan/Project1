package Methods;

import java.util.Scanner;

public class Mmethods {
	static void intro()
	{
		System.out.println("My name is savita i am a software test engineer");
		System.out.println("I have 8 years of experience");
	}
	
	static int add()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value of a and b");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int Sum=a+b;
		System.out.println(Sum);
		return 50;
				
	}

	public static void main(String[] args)
	{
		intro();
	 add();
	 add();
	 
	

	}

}
