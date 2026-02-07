package project1;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoginDAO  extends DBconnection
{
	 public LoginDAO() throws SQLException
	    {
	        super();
	    }
    public boolean checkLogin(String table,String u,String p) throws SQLException
    {
        String q="select * FROM "+table+" where username=? and password=?";
        PreparedStatement pst=con.prepareStatement(q);
           pst.setString(1, u);
           pst.setString(2, p);
           return pst.executeQuery().next();
    }
   
    public boolean adminLogin(String u, String p) throws SQLException
    {
        return checkLogin("admin", u, p);
    }

    public boolean customerLogin(String u, String p) throws SQLException
    {
        return checkLogin("customer", u, p);
    }
}
