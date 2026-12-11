package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Adminmodel;

public class AdminService {

String insert="insert into admintable(staffid,staffname,staffrole,staffpassword)"
		+ "value(?,?,?,?)";
Dbconnection calldb=new Dbconnection();
Connection conn=calldb.dbconnection();
public String adminregisterlogic(Adminmodel adminmodel) {
	String result=null;
	try {
		PreparedStatement ps=conn.prepareStatement(insert);
		ps.setString(1, adminmodel.getStaffid());
		ps.setString(2, adminmodel.getStaffname());
		ps.setString(3, adminmodel.getStaffrole());
		ps.setString(4,adminmodel.getStaffpassword());
		   int row    =ps.executeUpdate();
		   
		   if(row==1) {
			   System.out.println("admin register successfull");
			   result="Staff register successfull";
			   
		   }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		result=e.getMessage();
	}
	return result;
}

String login="select * from admintable where staffid =? and staffpassword=?";

public String loginlogic(Adminmodel adminmodel) {
	String response=null;
	try {
		PreparedStatement ps= conn.prepareStatement(login);
		ps.setString(1, adminmodel.getStaffid());
		ps.setString(2, adminmodel.getStaffpassword());
	ResultSet rs	=ps.executeQuery();

	if(rs.next())  
	{
		response="login successfull";
	}else {
		response="login failed";
	}
	
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
	   response=e.getMessage();
	}
return response;
}
}