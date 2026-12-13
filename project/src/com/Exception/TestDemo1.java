package com.Exception;

import java.io.File;
import java.io.IOException;

public class TestDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f = new File("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1\\sandhya.txt");
		boolean status = f.createNewFile();
	
			
		if(status) {
			System.out.println("file has been created successfully");
		}else {
			System.out.println("something went wrong");
		}
		System.out.println("main method ended");
	}

}
