package com.fundamentals;

import java.util.Scanner;

public class Librarybook {
	int bookid;
	String booktitle;
	String authorname;
	int availablecopies;
	static String libraryname="Central Library";
	static String librarianname="B.Shravan";
	
	void displaybookdetails() {
		System.out.println("BookId:"+bookid);
		System.out.println("BookTitle:"+booktitle);
		System.out.println("AuthorName:"+authorname);
		System.out.println("AvaibleCopies:"+availablecopies);
		System.out.println("LibraryName:"+libraryname);
		System.out.println("LibrarianName:"+librarianname);
		

	}
	void issuebook() {
		availablecopies--;
	}
	void displaylibrarydetails() {
		System.out.println("LibraryName:"+libraryname);
		System.out.println("LibrarianName:"+librarianname);
		
	}
	void changelibrarian() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a name:");
		String newlibrarianname=sc.nextLine();
		librarianname=newlibrarianname;
		System.out.println("newlibrarianname:"+librarianname);
		displaybookdetails();
		
		
		
	}
	
	

	public static void main(String[] args) {
		Librarybook bi=new Librarybook();
		Librarybook bj=new Librarybook();
		bi.bookid=1221;
		bi.booktitle="Atomic Habits";
		bi.authorname="James Clear";
		bi.availablecopies=10;
		bi.displaybookdetails();
		bi.issuebook();
		bi.changelibrarian();
		
		
		bj.bookid=1222;
		bj.booktitle="Deep Work";
		bj.authorname="Cal Newport";
		bj.availablecopies=8;
		bj.displaybookdetails();
		bj.issuebook();
	    bj.changelibrarian();
		
		

	}

}
