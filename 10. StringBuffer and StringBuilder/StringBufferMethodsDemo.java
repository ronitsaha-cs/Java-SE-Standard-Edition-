// Author: Ronit Saha 
// To compose full name of person
import java.io.*;
class Full{
	public static void main(String [] args)
	throws IOException{
		// Create empty string buffer object
		StringBuffer sb = new StringBuffer();
		
		// to accept data from keyboard
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		//accept surname
		System.out.println("Enter Firstname:");
		String fir = br.readLine();
		
		//accept middlename
		System.out.println("Enter middlename:");
		String mid = br.readLine();
		
		//accept lastname
		System.out.println("Enter lastname:");
		String last = br.readLine();
		
		// append fir to sb
		sb.append(fir);
		
		// append last to sb
		sb.append(last);
		
		// display the name till now
		System.out.println("Name = "+ sb);
		
		// Insert mid after sur name in sb
		int n = fir.length(); // n represents no. of chars in sur name
		sb.insert(n, mid); // insert mid name after nth charcter
		
		// display full name
		System.out.println("Full name: "+sb);
		
		// reverse and display the name
		System.out.println("In reverse= "+sb.reverse());
	}
}
