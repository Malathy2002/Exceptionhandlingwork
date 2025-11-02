import java.util.Scanner;

public class UnderstandingException {
	Scanner din=new Scanner(System.in);
	void Rohit()
	{
		try
		{
			int n;
			System.out.println("Rohit- Enter Nth Term: even number:");
			n=din.nextInt();
			for(int i=0;i<=n;i++)
			{
				if(i%2==0) {
					System.out.println(i+" ");
					
				}
			}
		}
		

		catch(Exception e)
		{
			System.out.println("please Check your input");
		}
		
	}
	void Kholi()
	{
		int n;
		System.out.println("Kohli- Enter Nth Term: odd number");
		din.nextLine();
	
		n=din.nextInt();
	
		for(int i=0;i<n;i++)
		{
			if(i%2==1) {
				System.out.println(i+" ");
				
			}
		}
	}
	public static void main(String[] args) {
	UnderstandingException us	=new UnderstandingException();
	us.Rohit();
	us.Kholi();

	}

}
