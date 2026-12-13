package com.jdbc;

public interface StudentDAOinterface {
	
	public String insertStudent(Model m);
	public void getAllStudents();
	public String DeleteStudentById(int id);
	public String getStudentById(int id);
	public String updateStudentById(int id,Model m);
	public String insertStudentProcedure();

}
