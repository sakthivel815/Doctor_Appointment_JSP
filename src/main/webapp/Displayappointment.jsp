<%@page import="model.Patientmodel"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display appointment</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body>
<div class="p-5">
<a href="Addappointment.jsp" class="btn btn-success mb-2">Add appointment</a>
<a href="Patientupdate.jsp" class="btn btn-warning mb-2 ms-2">All Update appointment</a>
<a href="Adminlogin.jsp" class="btn btn-danger ms-2 mb-2">Logout</a>
<table class="table border border-primary table-bordered">
<tr>
<th>Token no</th>
<th>Patient name</th>
<th>Age</th>
<th>Phone no</th>
<th>problem</th>
<th>Doctor name</th>
<th>Timing</th>
</tr>
<%ArrayList<Patientmodel>  displaydata=(ArrayList<Patientmodel>) request.getAttribute("display"); %>

<%for(Patientmodel displaydatas:displaydata) {%>
<tr>
<td><%=displaydatas.getToken() %></td>
<td><%=displaydatas.getPatientname() %></td>
<td><%=displaydatas.getAge() %></td>
<td><%=displaydatas.getPhoneno() %></td>
<td><%=displaydatas.getProblem() %></td>
<td><%=displaydatas.getDoctorname() %></td>
<td><%=displaydatas.getTiming() %></td>
</tr>
<%} %>


</table>
</div>
</body>
</html>