package com.Exception;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class TestcheckedDemo {

	public static void main(String[] args) throws IOException, InterruptedException { 
	File f = new File("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1\\sandhya.txt");
		
		FileReader fr = new FileReader(f);
		int i = fr.read();// reads a single character
	//	System.out.println((char)i);
		while(i != -1) {
			Thread.sleep(100);
			System.out.print((char)i);
		
			i = fr.read();
		}

	}

}
