<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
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
			ProductBean cbean=(ProductBean)session.getAttribute("ProductBean");
			ArrayList<ProductBean> al=(ArrayList<ProductBean>)session.getAttribute("CustomerList");
			out.println("<u>Hello these are your product details</u><br><br>");
			if(al.size()==0)
			{
				out.println("Customer Inventory is Empty : ");
			}
			else
			{
				Iterator<ProductBean> i=al.iterator();
				while(i.hasNext())
				{
					ProductBean cb=i.next();
					out.println(
						    cb.getP_code() + " " +
						    cb.getP_name() + " " +
						    cb.getP_company() + " " +
						    cb.getP_price() + " " +
						    cb.getP_qty() + " " +
						    "<a href='buy?pcode=" + cb.getP_code() + "'>Buy</a><br><br>"
						);

				}
			}
			%>
		</h1>
</body>
</html>