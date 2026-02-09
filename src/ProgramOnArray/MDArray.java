package ProgramOnArray;

public class MDArray {

	public static void main(String[] args)
	{
		int [][] mulDimen= {{2,5,8,4,5},{6,7,9,1},{3,0,4}};
		System.out.println(mulDimen[1][3]); //1
		System.out.println(mulDimen[2][0]);//3
		System.out.println("to print the multidimensitional array");
	/* 	for(int[] k:mulDimen)
		{
			for(int S:k )
			{ 
			System.out.println(S);
			} 
		}*/
		
		
		
for(int row=0;row<mulDimen.length;row++)
{
	for(int col=0;col<mulDimen[row].length;col++)
	{
		//System.out.println(mulDimen[row][col]);
		//System.out.println();
		System.out.println("mulDimen[" + row + "][" + col + "]=" + mulDimen[row][col]);
	}
}


	}

}
