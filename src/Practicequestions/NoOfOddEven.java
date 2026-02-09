package Practicequestions;

public class NoOfOddEven {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
int a[]= {1,2,6,7};
int even=0,odd=0;
for(int i=0;i<a.length;i++)
{
	
	if(a[i]%2==0)
	{
		System.out.println("then number is even"+ even++);
		even++;
	}
	else
	{
		System.out.println("the number is odd"+ odd++);
		odd++;
	}
	System.out.println(even);
	System.out.println(odd);
}

	}

}
