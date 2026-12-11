package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patientmodel;
import service.PatientServices;

@WebServlet("/patientupdate")
public class PatientappointmentupdateController extends HttpServlet{
	//doPost =>new store, update ,delete
	//doGet=>display
	
	PatientServices patientServices= new PatientServices();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		int oldtoken=Integer.valueOf(request.getParameter("old"));
		String patientname=request.getParameter("name");
		byte age= Byte.valueOf(request.getParameter("age"));
	   long	phoneno= Long.valueOf(request.getParameter("phone"));
	String problem=request.getParameter("problem");
	String doctorname=request.getParameter("doctor");
	String timing=request.getParameter("timing");
	Patientmodel patientmodel= new Patientmodel(oldtoken, patientname, age, phoneno, problem, doctorname, timing);
	String result =patientServices.appointmentupatelogic(patientmodel);
	if(result.equals("patient appointment is updated")) {
		response.sendRedirect("displaybooking");
	}else {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h1>"+result+"</h1>");
	}
		
		
	}

}