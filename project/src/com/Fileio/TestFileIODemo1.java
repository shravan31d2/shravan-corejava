package com.Fileio;

import java.io.File;
import java.io.IOException;

public class TestFileIODemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f = new File("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1\\hello.pdf");
		f.createNewFile();
		
		System.out.println("main method ended");

	}

}
