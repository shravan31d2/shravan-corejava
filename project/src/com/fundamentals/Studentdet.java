package com.fundamentals;

public class Studentdet {
	String studentid;
	String studentname;
	Character gender;
	String branchname;
	String collegename;
	
	void displaystudentdetails() {
		System.out.println("StudentID:"+studentid);
		System.out.println("StudentName:"+studentname);
		System.out.println("Gender:"+gender);
		System.out.println("BranchName:"+branchname);
		System.out.println("CollegeName:"+collegename);
	}

	public static void main(String[] args) {
		Studentdet s1=new Studentdet();
		Studentdet s2=new Studentdet();
		
		System.out.println("**************student details 1***************");
		
		s1.studentid="225D1A0514";
		s1.studentname="shravan";
		s1.gender='M';
		s1.branchname="computer science and engineering";
		s1.collegename="JNTUH";
		s1.displaystudentdetails();
		
		System.out.println("****************student details 2************");
		
		s2.studentid="225D1A0514";
		s2.studentname="sandhya";
		s2.gender='F';
		s2.branchname="Bpharma";
		s2.collegename="kakatiya University";
		s2.displaystudentdetails();

	}

}
