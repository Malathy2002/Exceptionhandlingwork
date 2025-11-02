import java.util.Scanner;

class AgeNotValidException extends RuntimeException
{
	AgeNotValidException(String message)
	{
		super(message);
	}
}
public class AgeExmaple {

	public static void main(String[] args)throws AgeNotValidException {
		int age;
		Scanner din=new Scanner(System.in);
System.out.println("Enter ypur age:");
age=din.nextInt();
if(age>=18) //20>=18
{
	System.out.println("valid age");

}
else
{
	throw new AgeNotValidException("Age not valid");
	
}
	}

}
