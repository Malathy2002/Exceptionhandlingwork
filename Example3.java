
public class Example3 {

	public static void main(String[] args) {
		String name=null;
		try
		{
			System.out.println(name.toUpperCase());
	
		}
		catch(Exception e)
		
		{
			System.out.println("please  check your input");
			
		}
		System.out.println(name.toUpperCase());
		System.out.println("workagain");
		String name1="HAri";
		System.out.println(name1.toUpperCase());
	}

}
