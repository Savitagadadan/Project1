package Methods;

public class Methodse {

//no parameter no return	
void add()
{
	int a=70;
	int b=90;
	int sum=a+b;
	System.out.println(sum);
	return;
}

//with parameter no return	
void intro(String name, int age)
{
	System.out.println(name);
	System.out.println(age);
}
void addr(String name,int age,String address,long phone)
{
	System.out.println(name);
	System.out.println(age);
	System.out.println(address);
	System.out.println(phone);
}
//no parameter with return
String Description()
{
	System.out.println("It's a software testing course");
	return "method is complete";
	
}
int batch_student(int girl_stu,int boy_stu)
{
	System.out.println("number of girls is:" + girl_stu);
	System.out.println("number of boys is:" + boy_stu);
	return 345;
}
}
