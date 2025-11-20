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
				String msg=(String)session.getAttribute("msg");
			double pprice = (double)request.getAttribute("pprice");
			int qty = (int)request.getAttribute("pqty");
			double totalCharged = qty * pprice;	
			out.println(msg);
			out.println("Total Paying Amount : "+totalCharged);
			%>
			<br><br>
			<a href="ViewCustomer.jsp"><button>More Shopping...</button></a><br><br>
			<a href="logout"><button>Logout</button></a>
		</h1>
</body>
</html>