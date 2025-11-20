package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO 
{
	public CustomerBean checkCustomerLogin(String cuname,String cpwd)
	{
		CustomerBean cbean=null;
		try
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("select * from customer where uname=? and pword=?");
			pstmt.setString(1,cuname);
			pstmt.setString(2,cpwd);
			ResultSet rs=pstmt.executeQuery();
			
			while(rs.next()) 
			{
				cbean=new CustomerBean();
				cbean.setC_uname(rs.getString(1));
				cbean.setC_pwd(rs.getString(2));
				cbean.setC_fname(rs.getString(3));
				cbean.setC_lname(rs.getString(4));
				cbean.setC_addr(rs.getString(5));
				cbean.setC_mail(rs.getString(6));
				cbean.setC_phno(rs.getString(7));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return cbean;
	}
}
