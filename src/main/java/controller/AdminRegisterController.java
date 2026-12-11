package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Adminmodel;
import service.AdminService;

@WebServlet("/Adminregister") 
public class AdminRegisterController extends HttpServlet{
	AdminService adminService= new AdminService();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
	String id=	 request.getParameter("id");
	String name=request.getParameter("name");
	String role=request.getParameter("role");
	String password=request.getParameter("password");
	Adminmodel adminmodel= new Adminmodel(id, name, role, password);
	String result	=adminService.adminregisterlogic(adminmodel);

if(result.equals("Staff register successfull")) {
	response.sendRedirect("Adminlogin.jsp"); 
}else {

	response.setContentType("text/html"); 
	PrintWriter out=response.getWriter();
	out.println("<h1 style='color:green'>"+result+"</h1>");
	
}
	}
}