package serialization;

import java.io.Serializable;

public class Serial implements Serializable{
	
	// Serialization is mainly like converting the java object into the byte stream
	
	// we have to use serializable interface it is a marker interface

//	here  we will take the data from the user
	String serialName;
	int timing;
	
	Serial(String serialName, int timing){
		super();
		
		this.serialName = serialName;
		this.timing = timing;
		
	}
}
