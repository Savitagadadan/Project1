package ProgramOnArray;

public class SingleArray {

	public static void main(String[] args) 
	{
		int[]  num=new int[] {3,4,5,61,7,8,2,9,};
		
		for(int i=0;i<num.length;i++)
		{
			System.out.println(num[i]);
		}
//max value of array
		int max=num[0];
		for (int i=1;i<num.length;i++)
		{
			if(max<num[i])
			{
				max=num[i];
				
			}
			
		}
		System.out.print(" max number is :");
		System.out.println(max);
		
		//min value of array
		int minvalue=num[0];
		for(int i=1;i<num.length;i++)
		{
			if(num[i]<minvalue)
			{
				minvalue=num[i];
		}
				
		}
		System.out.print(" min number is :");
		
		System.out.println(minvalue);	
		
		//sum of array
		int sum=0;
		float avg=0;
		for(int i=0;i<num.length;i++)
		{
		sum=sum+num[i];
		avg=sum/(num.length);
		}
		System.out.println("the sum of array is:" + sum);
		System.out.println("the avg of array is:" + avg);
		System.out.println("the length of array is :"+ num.length);
		//print sorted array
	}

}
