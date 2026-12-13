package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.CallableStatement;


public class Testdemojdbc implements StudentDAOinterface{
	Connection con = null;
	String status="fail";

        public String insertStudent(Model m) {
        	try {
        		con = DBconnection.getConnection();
        		PreparedStatement ps=con.prepareStatement("insert into students values(?,?,?,?)");
        		ps.setInt(1,m.getId());
        		ps.setString(2,m.getName());
        		ps.setInt(3,m.getAge());
        		ps.setString(4,m.getCourse());
        		int n=ps.executeUpdate();
        		if(n>0) {
        			status = "success";
        		}
        		
        	}
        	catch(Exception e) {
        		System.out.println(e);
        	}
        	return status;
        	
        }
        public void getAllStudents() {
        	try {
        		con = DBconnection.getConnection();
        		PreparedStatement ps=con.prepareStatement("select * from students");
        		ResultSet rs=ps.executeQuery();
        		while(rs.next()){
        			System.out.println(rs.getInt(1) + ":"+ rs.getString(2) + ":" + rs.getInt(3) + ":" + rs.getString(4));
        		
        		}
        		
        	}
        	catch(Exception e) {
        		System.out.println(e);
        	}
        }
//        public String getStudentById(int id) {
//        	try {
//        		con = DBconnection.getConnection();
//        		PreparedStatement ps=con.prepareStatement("select * from students where id=?");
//        		ps.setInt(1,id);
//        		ResultSet rs=ps.executeQuery();
//        		while(rs.next()){
//        			System.out.println(rs.getInt(1) + ":"+ rs.getString(2) + ":" + rs.getInt(3) + ":" + rs.getString(4));
//        		
//        		
//        	}
//        	}
//        	catch(Exception e) {
//        		System.out.println(e);
//        	}
//        	return null;
//        }
        public String DeleteStudentById(int id) {
        	try {
        		con = DBconnection.getConnection();
        		PreparedStatement ps=con.prepareStatement("delete from students where id=?");
        		ps.setInt(1,id);
        		int n=ps.executeUpdate();
        		if(n>0){
        			status="success";
        		}
        		
        	}
        	catch (Exception e) {
				System.out.println(e);
			}
        	return status;
        

   }
        public String getStudentById(int id) {
        	try {
        		con = DBconnection.getConnection();
        		PreparedStatement ps=con.prepareStatement("select * from students where id=?");
        		ps.setInt(1,id);
        		ResultSet rs=ps.executeQuery();
        		int count=0;
        		while(rs.next()) {
        			count++;
        	}
        		if(count>0) {
        			status="success";
        		}
        	}
        	catch(Exception e) {
        		System.out.println(e);
        	}
        	return status;
        }
        public String updateStudentById(int id,Model m) {
        	try {
        		con = DBconnection.getConnection();
        		PreparedStatement ps=con.prepareStatement("update students set name=?,age=? where id=?");
        		ps.setString(1,m.getName());
        		ps.setInt(2,m.getAge());
        		ps.setInt(3, id);
        		int n=ps.executeUpdate();
        		if(n>0) {
        			status="success";
        	}
        	}
        	catch(Exception e) {
        		System.out.println(e);
        	}
        	return status;
        } 	
        public String insertStudentProcedure() {
        	try {
        		con = DBconnection.getConnection();
        		CallableStatement cs=(CallableStatement) con.prepareCall("{call new_procedure(?,?,?,?)}");
        		cs.setInt(1,7);
        		cs.setString(2,"sravan");
        		cs.setInt(3,22);
        		cs.setString(4,"MPC");
        		cs.execute();
        		cs.close();
        		System.out.println("inserted");
        	}
        	catch(Exception e) {
        		System.out.println(e);
        	}
        	
        	
        	return null;
        }
}
