package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.Patientmodel;

public class PatientServices {

String insert ="insert into patienttable(patientname,age,phoneno,"
		+ "problem,doctorname,timing) value(?,?,?,?,?,?)";	
Dbconnection dbconnection= new Dbconnection();
Connection conn= dbconnection.dbconnection();
public String Addappointment(Patientmodel patientmodel) {
	String response=null;
	try {
		PreparedStatement ps= conn.prepareStatement(insert);
		ps.setString(1, patientmodel.getPatientname());
		ps.setByte(2, patientmodel.getAge());
		ps.setLong(3,patientmodel.getPhoneno());
		ps.setString(4, patientmodel.getProblem());
		ps.setString(5, patientmodel.getDoctorname());
		ps.setString(6, patientmodel.getTiming());
		int row=ps.executeUpdate();
		if(row==1) {
			System.out.println("Appointment is added");
			response="Appointment is added";
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		response=e.getMessage();
	}
	return response;
}

String display="select * from patienttable";
public ArrayList<Patientmodel> displayallappoinment() {
	ArrayList<Patientmodel> tranfer= new ArrayList<>();
	try {
		Statement st= conn.createStatement();
	      ResultSet rs       = st.executeQuery(display);
	      while(rs.next()) {
	    	 Patientmodel setdata= new Patientmodel();
	    	 setdata.setToken(rs.getInt("token"));
	    	 setdata.setAge(rs.getByte("age"));
	    	 setdata.setDoctorname(rs.getString("doctorname"));
	    	 setdata.setPatientname(rs.getString("patientname"));
	    	 setdata.setTiming(rs.getString("timing"));
	    	 setdata.setProblem(rs.getString("problem"));
	    	 setdata.setPhoneno(rs.getLong("phoneno"));
	    	 tranfer.add(setdata);  
	      }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
	System.out.println(e.getMessage());
	}
	return tranfer;
}

String updatedetails = "update patienttable set patientname=?,age=?,phoneno=?,problem=?,doctorname=?,"
        + "timing=? where token=?";
	public String appointmentupatelogic(Patientmodel patientmodel) {
		String response = null;
    try {
        PreparedStatement ps = conn.prepareStatement(updatedetails);

        ps.setString(1, patientmodel.getPatientname());
        ps.setByte(2, patientmodel.getAge());
        ps.setLong(3, patientmodel.getPhoneno());
        ps.setString(4, patientmodel.getProblem());
        ps.setString(5, patientmodel.getDoctorname());
        ps.setString(6, patientmodel.getTiming());
        ps.setInt(7, patientmodel.getToken());
        int row = ps.executeUpdate();
        if (row == 1) {
            response = "patient details are updated";
        } else {
            response = "patient token is not found";
        }
    } catch (SQLException e) {
        System.out.println(e.getMessage());
        response = e.getMessage();

    }
    return response;
}

String delete="delete from patienttable where token=?";
public String Deletelogic(Patientmodel patientmodel) {
	String response=null;
	try {
		PreparedStatement ps=conn.prepareStatement(delete);
		ps.setInt(1, patientmodel.getToken());
		int row=ps.executeUpdate();
		if(row==1) {
			response="deleted";
		}else {
			response="token not found in the appointment";
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
	System.out.println(e.getMessage());
	response=e.getMessage();
	}
	
	return response;
}
}