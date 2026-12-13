package com.Fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;



public class Fileiodemo3 {

	public static void main(String[] args) throws IOException {
	try(FileWriter fw = new FileWriter("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1//sandhya.txt")){
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write("40");
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write('B');
		bw.flush(); // sends buffered data to the file immediately
	}
	PrintWriter pw = new PrintWriter("C:\\Users\\shravan\\OneDrive\\Desktop\\sra1\\shravan.txt");
	pw.println("Good Morning !!!");
	pw.println("go to hell");
    pw.flush();
	
	}

}
