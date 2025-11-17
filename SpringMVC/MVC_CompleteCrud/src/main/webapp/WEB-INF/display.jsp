<%@page import="com.entity.Book"%>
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
<h1>Here are the list of books</h1>
<%

 List<Book> books =(List<Book>) request.getAttribute("books");
String path = request.getContextPath();
%>

<table border = "1">
<caption>All Books Records</caption>
<tr>
	<th> Book Id</th>
	<th> Book Name</th>
	<th> Book Author</th>
	<th> Book Price</th>
	<th> Book Description</th>
	<th>Delete</th>
	<th>Update</th>
</tr>
<% for(Book book:books){ %>
<tr>
	<td><%= book.getBookId() %></td>
	<td><%= book.getBookName() %></td>
	<td><%= book.getBookAuthor() %></td>
	<td><%= book.getBookPrice() %></td>
	<td><%= book.getBookDescription() %></td>
	<td><a href="<%=path %>/delete/<%=book.getBookId() %>">Delete</a></td>
	<td><a href="<%= path%>/update/<%=book.getBookId()%>">Update</a></td>
</tr>
<%} %>
</table>
</body>
</html>