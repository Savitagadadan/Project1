//package Simpleconcepts;
package ProgramOnArray;

public class jumping_statements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//break:is used to terminate that complete block of code.
		//continue: we use continue statement to skip any specific iteration
		
		for(int i=0;i<=10;i++)
		{
		if(i==5)
		{
			break;
		}
		
System.out.println(i);
	}
System.out.println("print after break or after completion of loop");
for(int i=0;i<=10;i++)
{
	if(i==5)
	{continue;
	}
	System.out.println(i);
	}
}

}
//}
