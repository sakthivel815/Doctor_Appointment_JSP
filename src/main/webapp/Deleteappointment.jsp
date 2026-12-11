<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Appointment</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body >
<a href="displaybooking" class="btn btn-success">Back</a>
<div class="p-5">
<form class="container border border-primary p-3 rounded-2" style="width: 300px" method="post" action="deleteappointment">
<h4 class="text-center h5 mt-2">Delete Doctor Appointment</h4>
<input type="number" class="form-control mt-2" placeholder="Enter token no" name="token">
<button type="submit" class="btn btn-danger mt-2 w-100">Delete Appointment</button>

</form>
</div>
</body>
</html>