package serialization;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

public class Serialization {
	
	public static void main(String[] args) throws Exception {
		
		
		// for serialization 1 st to create the object of the child class which implements the Serializable interface
		
		Serial s = new Serial("Radha", 8);
		
		// now we have to store this data into the file first give the file location
		
//		use FileoutputStream class
		
		FileOutputStream ff = new FileOutputStream("D:\\4th year\\Serialdata.txt");
		
		// Address and nameof the file is given
		
		// now to convert the data in to byte stream
		
		ObjectOutputStream os = new ObjectOutputStream(ff);
		// we pass the reference of the file here ie the object of file
		
		os.writeObject(s);  // performed the operation of conversion
		
		os.close();
		ff.close();
		// closed every thing.
		
		// The file is successfully created.
		
	}

}
