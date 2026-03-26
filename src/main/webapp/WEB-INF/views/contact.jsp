<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Info</title>
</head>
<body>
	<h1>Register Here!</h1>
	<form action="processform" method="POST">
		<label>Name:</label> <input type="Name"
			placeholder="Enter your Full name here!!" name="name"> <br>
		<br> <label>Email:</label> <input type="Email"
			placeholder="Enter your Email here!!" name="email"> <br>
		<br> <label>Password:</label> <input type="password"
			placeholder="Enter your password here!!" name="password"> <br>
		<br>
		<button type="submit">Submit</button>
	</form>
</body>
</html>