<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add appointment</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body>
<a href="displaybooking" class="btn btn-warning">Back</a>
<form method="post" action="Addappoinment"  class="container border border-warning mt-3 p-3 rounded-2 " style="width: 350px">
<p class="h4 text-center">Add Doctor Appointment</p>

<input class="form-control mt-2" type="text" placeholder="Enter your name" name="name">
<input class="form-control mt-2"  type="number" min="1" max="100" placeholder="Enter your age" name="age">
<input class="form-control mt-2"  type="number" maxlength="10" placeholder="Enter your phone no"  name="phone">
<input class="form-control mt-2"  type="text"   placeholder="Enter your problem" name="problem">
<input class="form-control mt-2"  type="text" placeholder="Enter your doctor name" name="doctor">
<input class="form-control mt-2"  type="text" placeholder="Enter your timing" name="timing">
<button type="submit" class="btn btn-success mt-2 w-100">Add Appointment</button>

</form>
</body>
</html>