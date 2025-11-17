<%@page import="com.entity.Book"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% Book book  =(Book) request.getAttribute("books"); %>
	<form action="updateSucess" method="Post">
	<input type="text" placeholder="Enter book Id" name="bookId" value ="<%=book.getBookId()%>" readonly><br></br>
	<input type="text" placeholder="Enter book name" name="bookName" value ="<%=book.getBookName()%>"><br></br>
	<input type="text" placeholder="Enter book Author" name="bookAuthor" value="<%= book.getBookAuthor()%>"><br></br>
	<input type="text" placeholder="Enter book Price" name="bookPrice" value = "<%= book.getBookPrice()  %>"><br></br>
	<input type="text" placeholder="Enter book Description" name="bookDescription" value="<%= book.getBookDescription() %>"><br></br>
	<button type="submit">Update Book</button>
	</form>
</body>
</html>																																																										