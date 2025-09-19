<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		String name=(String)request.getAttribute("name");
		Integer id=(Integer)request.getAttribute("id");
		ArrayList <String> student=(ArrayList)request.getAttribute("student");
		
		
	%>
	Welcome=<%=name %>
	Id=<%=id %>
	Student=<%=student%>
</body>
</html>