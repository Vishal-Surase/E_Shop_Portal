package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/creg")
public class CustomerRegistrationServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		HttpSession session=req.getSession();
		if(session==null)
		{
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}
		else
		{
			CustomerBean cb=new CustomerBean();
			cb.setC_uname(req.getParameter("cname"));
			cb.setC_pwd(req.getParameter("cpwd"));
			cb.setC_fname(req.getParameter("fname"));
			cb.setC_lname(req.getParameter("lname"));
			cb.setC_addr(req.getParameter("add"));
			cb.setC_mail(req.getParameter("mail"));
			cb.setC_phno(req.getParameter("phno"));
			
			int rowCount=new CustomerRegistrationDAO().addCustomer(cb);
			
			if(rowCount>0)
			{
				req.setAttribute("msg","Customer Registration Successfully!!!");
				req.getRequestDispatcher("AddCustomer.jsp").forward(req, res);
			}
			else
			{
				throw new RuntimeException("Something went wrong please try again!!!");
			}
		}
	}
}
