<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<body>
<%String name= (String)request.getAttribute("name"); %>
	<h1>Hi <%=name %>!!</h1>
	<h1>Called from Home Controller</h1>
</body>
</html>