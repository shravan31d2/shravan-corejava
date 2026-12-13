package com.Fileio;

import java.io.File;

public class FileIOlist {

	public static void main(String[] args) {
		File f = new File("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1");
		String[] name = f.list();
		
		int count = 0;
		 
		for (String names:name) {
			System.out.println(names);
			count++;
			
		}
		System.out.println("total files inside the directory:"+count);

	}

}
