<%@page import="com.pack1.ProductBean"%>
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
				ProductBean bean=(ProductBean)session.getAttribute("filterProductBean");
			
				out.println("Product Code : "+bean.getP_code()+"<br>");
				out.println("Product Name : "+bean.getP_name()+"<br>");
				out.println("Product Company : "+bean.getP_company()+"<br>");
				out.println("Product Price : "+bean.getP_price()+"<br>");
				out.println("Product Quantity : "+bean.getP_qty()+"<br>");
			%>
			<form action="buyproduct" method="post">
				Product Quantity: <input type="text" name="pqty" placeholder="Enter Product Quantity"><br><br>
				<input type="hidden" name="pcode" value="<%=bean.getP_code()%>"/>
				<input type="hidden" name="pprice" value="<%=bean.getP_price()%>"/>
				<input type="Submit" value="Buy"/>
			</form>
		</h1>
</body>
</html>