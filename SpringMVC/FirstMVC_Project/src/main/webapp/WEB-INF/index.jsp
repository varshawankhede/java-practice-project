<%@page import="com.controller.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>This is index file</title>
</head>
	<body>
		<h1>Hello this is index page</h1>
		<h1>My name is joy</h1>
		
		<%
		String name =(String) request.getAttribute("name");
		int pincode = (int)request.getAttribute("pincode");
		Student student = (Student)request.getAttribute("StudentData");
		%>
		<h1>
		My name is <%=name %>
		</h1>
		<h1>
		My Pincode is <%= pincode %>
		</h1>
		<h1>
		Student Record
		<%=student.getId() %>
		<%=student.getName() %>
		
		</h1>
	</body>
</html>