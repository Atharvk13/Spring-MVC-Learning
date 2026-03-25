<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>About Page</title>
</head>
<body>
	<%
	/* String name = (String) request.getAttribute("name");
	Integer id=(Integer) request.getAttribute("Id"); */
	%>
	<%-- <h1>This is About <%=name %> and Id = <%=id %>!!!</h1> --%>
	<h1>This is About ${name}</h1>
</body>
</html>