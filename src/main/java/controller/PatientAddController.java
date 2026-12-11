package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Patientmodel;
import service.PatientServices;

@WebServlet("/Addappoinment")
public class PatientAddController extends HttpServlet{
	@Override
	public void doPost(HttpServletRequest request ,HttpServletResponse response) throws IOException {
	 String name		=request.getParameter("name");
	 byte age=Byte.valueOf(request.getParameter("age"));
	 long phone= Long.valueOf(request.getParameter("phone"));
	 String problem= request.getParameter("problem");
	 String doctor=request.getParameter("doctor");
	 String timing= request.getParameter("timing");
	 Patientmodel patientmodel= new Patientmodel( name, age, phone, problem, doctor, timing);
	 PatientServices patientServices= new PatientServices();
 
String output =patientServices.Addappointment(patientmodel);
if(output.equals("Appointment is added")) {
	response.sendRedirect("displaybooking");
}
else{
 response.setContentType("text/html");
PrintWriter out =response.getWriter();
out.println("<h1>"+output+"</h1>");
}
 
 
	}

}