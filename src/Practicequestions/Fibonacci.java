
package Practicequestions;

public class Fibonacci {

	public static void main(String[] args) 
	{
		int n=8;
		int fib0=0;
		int fib1=1;
		int fib3;
		System.out.println("the fibonacci series below:");
		
		for(int i=1;i<=n;i++)
		{
			System.out.println(fib0);
			fib3=fib0+fib1;
			fib0=fib1;
			fib1=fib3;
			
			
		}

	}

}
