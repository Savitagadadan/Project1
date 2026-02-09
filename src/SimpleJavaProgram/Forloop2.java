package SimpleJavaProgram;

public class Forloop2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int row=6;
		//for loop for row
		for(int i=1;i<=row;i++)
		{
			//to provide space in pyaramid
			for(int j=1;j<=row-i;j++)
			{
				System.out.print(" ");
			}
			for( int j=1;j<=(2*i-1);j++)
			{
				if(j==1||j==(2*i-1)||i==row)
				{
					System.out.print("*");
				}else
				{
					System.out.print(" ");
				}
			}
		
			System.out.println();
			}
		}

	}


