package com.Fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {
	
	private static final long serialVersionUID = 1L;
	String username = "shravan";
	transient String password = "shravan@123";
}

public class Testserializationdemo {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		Employee emp = new Employee();
		
        File f = new File("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1\\Employee.ser");
		FileOutputStream fos = new FileOutputStream(f);
		try(ObjectOutputStream ooS= new ObjectOutputStream(fos)){
			ooS.writeObject(emp);
			
		}
	
     }

}
