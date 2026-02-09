package Oopsconcepts;

import java.util.Scanner;

public class ExceptionH {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
				int age=0;
				try {
				System.out.println("enter your age");
				age=sc.nextInt();
				
				}
				catch(Exception e)
				{
					System.out.println("Enter your age");
					sc.nextInt();
					System.out.println("Enter your name");
					sc.nextLine();
				}
				
				System.out.println("Enter your name");
				sc.nextLine();
				String name
	}

}
