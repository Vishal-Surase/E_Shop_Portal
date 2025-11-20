<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
		<h1>
			<%
				CustomerBean cbean=(CustomerBean)session.getAttribute("CustomerBean");
				String data=(String)request.getAttribute("msg");
				out.println(" Mr."+data+"<br><br>");
				
			%>
			<a href="view2">view Product</a><br><br>
			<a href="logout">Logout</a>
		</h1>
</body>
</html>