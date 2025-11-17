<%@page import="com.entity.Login"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Login Sucesss</h1>

<%
 List<Login> listOfLogin = ( List<Login>)request.getAttribute("logindetails");

%>
<h3>List Of Login Credentials</h3>
<% for( Login login :listOfLogin){ %>

<h3><%= login.getUsername() %></h3>
<h3><%= login.getPassword() %></h3>
<%} %>
</body>
</html>