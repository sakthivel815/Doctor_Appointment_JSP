package controller;

import java.io.IOException;
import java.io.PrintWriter;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Adminmodel;
import service.AdminService;

@WebServlet("/login")
public class AdminLoginController extends HttpServlet{
	Adminmodel adminmodel= new Adminmodel();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String id=request.getParameter("id");
		String password= request.getParameter("password");
		
		adminmodel.setStaffid(id);
		adminmodel.setStaffpassword(password);
		
		AdminService adminService= new AdminService();
String	result	=adminService.loginlogic(adminmodel);


if(result.equals("login successfull")) {
	response.sendRedirect("displaybooking");
	
}else {
	response.setContentType("text/html");
PrintWriter out	=response.getWriter();
out.println("<h1>"+result+"</h1>");
}
		
	}

}