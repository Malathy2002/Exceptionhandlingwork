
public class Exampleerrorhandling {

	public static void main(String[] args) {
		String[] name= {"Malathy","Naveen"};
		try
		{
			System.out.println(name[0].toUpperCase());
			
		}
		catch(Exception e)
		{
			System.out.println(e);
			
		}
		finally
		{
			System.out.println("Bala");
			
		}
		System.out.println("hi");
		

	}

}


