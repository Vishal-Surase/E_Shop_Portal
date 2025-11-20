package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BuyIntiProductDAO 
{
	public int BuyIntiProduct(String pcode,int qty)
	{
		int rc=0;
		try
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("update product set pqty=pqty-? where pcode=? and pqty>0");
			pstmt.setInt(1, qty);
			pstmt.setString(2, pcode);
			rc=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rc;
	}
}
