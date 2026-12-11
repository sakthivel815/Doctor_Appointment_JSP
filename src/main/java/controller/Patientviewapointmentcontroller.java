package controller;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Patientmodel;

import service.PatientServices;

@WebServlet("/displaybooking")
public class Patientviewapointmentcontroller extends HttpServlet {
	PatientServices patientServices= new PatientServices();
@Override
	public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
ArrayList<Patientmodel>	view =patientServices.displayallappoinment();
request.setAttribute("display", view);

		request.getRequestDispatcher("Displayappointment.jsp").forward(request, response);
	}
}