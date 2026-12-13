package com.jdbc;

public class Controller {

	public static void main(String[] args) {
		Testdemojdbc ts= new Testdemojdbc();
		Model m = new Model();
//		m.setId(7);
//		m.setName("shiva kumar");
//		m.setAge(16);
//		m.setCourse("inter");
//	String status =	ts.insertStudent(m);
//	if (status.equals("status")) {
//		System.out.println("row inserted successfully");
//	}else {
//		System.out.println("something went wrong");
//	}
//	//ts.getAllStudents();
		//ts.g etStudentById(4);
	//	ts.DeleteStudentById(9);
//     ts.updateStudentById(6, m);
//     ts.getAllStudents();
		ts.insertStudentProcedure();
	}

}
