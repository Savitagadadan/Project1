package Practicequestions;

public class Sumofarray {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int num[]= {2,6,8,5,9};
		int sum=0;

		for(int i=0;i<num.length;i++)
		{
			sum=sum+num[i];
		}
		
		System.out.println("the sum of array is:" +sum);
	}

}
