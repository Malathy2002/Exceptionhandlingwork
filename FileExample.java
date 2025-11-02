import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileExample {

	public static void main(String[] args) {
		File f=new File("Welcome.text");
		try {
			FileWriter fw=new FileWriter(f);
			fw.write("hi programers");
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		try {
			if(f.createNewFile())
			{
				System.out.println("File created sucess");
			}
			else
			{
				System.out.println("File not created");
			}
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		finally
		{
			System.out.println("file Closed");
		}

	}

}
