package Practicequestions;

public class VowelinString {

	public static void main(String[] args) 
	{
		 String str="I am a automation tester";
		 int count=0;
		 
		 str=str.toLowerCase();
		 
		 for(int i=0;i<str.length();i++)
		 {
			 char ch=str.charAt(i);
			 
			 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			 {
				 count++;
			 }
		 }
System.out.println("The number of vowels in a string is " +  count);
	}

}
