<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Add New Book</h1>
<form action="bookAddedSucess" method="Post">
<input type="text" placeholder="Enter book name" name="bookName"><br></br>
<input type="text" placeholder="Enter book Author" name="bookAuthor"><br></br>
<input type="text" placeholder="Enter book Price" name="bookPrice"><br></br>
<input type="text" placeholder="Enter book Description" name="bookDescription"><br></br>
<button type="submit">Add new Book</button>
</form>
</body>
</html>