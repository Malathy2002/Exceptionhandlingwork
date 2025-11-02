import java.net.InetAddress;
import java.net.UnknownHostException;

public class Checking {

	public static void main(String[] args) {
		try {
			InetAddress check = InetAddress.getLocalHost();
			System.out.println()
		} catch (UnknownHostException e) {
			
			e.printStackTrace();
		}
		

	}

}
