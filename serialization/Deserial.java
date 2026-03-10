package serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class Deserial {
	
	// using deserial we get the actual data
	
	public static void main(String[] args) throws Exception {
		
//		same process like serializatioin just reverse and differtent class used
		
		FileInputStream fi = new FileInputStream("D:\\\\4th year\\\\Serialdata.txt");
		ObjectInputStream oi = new ObjectInputStream(fi);
		
		Serial s = (Serial) oi.readObject();
		
		// we have to print the data to show on the console
		
		System.out.println("Serial Name : "+s.serialName);
		System.out.println("Timing : "+ s.timing);
		
		// we got the data , to show on the console we have to print it 
		oi.close();
		fi.close();
		
	}

}
