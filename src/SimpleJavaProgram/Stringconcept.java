package SimpleJavaProgram;

public class Stringconcept {

	public static void main(java.lang.String[] args) 
	{
		String name="It is software testing class";
		String namereplace=name.replace('s','p');
		String name2[]=namereplace.split(" ")	;
		
		for(int i=name2.length-1;i>=0;i--)
		{
			System.out.print(name2[i] +" ");
		}
	}

}






/*lass Main {
    public static void main(String[] args) {
  String name="Namesh Joshi"
  
  String name2[]=name.split(" ");
  for(int i=name2.length-1;i>=0;i--)
  {
     System.out.println(name2[i]+" "); 
  }
    }*/