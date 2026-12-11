package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Patientmodel;
import service.PatientServices;

@WebServlet("/deleteappointment")
public class PatientdeleteController extends HttpServlet{
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
	 int token	=Integer.valueOf(request.getParameter("token"));
	 Patientmodel patientmodel= new Patientmodel();
	 patientmodel.setToken(token);
	 PatientServices patientServices= new PatientServices();
	String result	= patientServices.Deletelogic(patientmodel);
	HttpSession session =request.getSession();
	if(result.equals("deleted")) {
		response.sendRedirect("displaybooking");
	}else {
	
	session.setAttribute("message",result);
	response.sendRedirect("Responsedelete.jsp");
	}
			
	}

}