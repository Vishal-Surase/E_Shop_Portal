package com.pack1;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/buy")
public class BuyProductServlet extends HttpServlet
{	
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		HttpSession session=req.getSession(false);
		
		String pcode=req.getParameter("pcode");
		System.out.print(pcode);
		if(session==null)
		{
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}
		else
		{
			ProductBean pb=new BuyProductDAO().buyProduct(pcode);
			System.out.print(pb.getP_name());
			session.setAttribute("filterProductBean", pb);
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		}
		
	}
}
