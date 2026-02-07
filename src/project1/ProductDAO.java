package project1;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO extends DBconnection
{
    
	 public ProductDAO() throws SQLException 
	 {
	        super();
	 }
	//Add product
	    public void addProduct(Product p) 
	    {
	    	try {
	        String q = "insert into products(product_1name, brand, price, qty) values (?, ?, ?, ?)";
	        PreparedStatement pst = con.prepareStatement(q);
	        pst.setString(1, p.product_name);
	        pst.setString(2, p.brand);
	        pst.setDouble(3, p.price);
	        pst.setInt(4, p.qty);
	        pst.executeUpdate();
	        System.out.println("Product Added");
	    	}
	    	catch(Exception e) 
	    	{
	    		System.out.println(e);
	    	}
    }
    //view products
    public void viewProducts()
    {
    	try
    	{
        String vq="select * from products";
        PreparedStatement pst=con.prepareStatement(vq);
        ResultSet rs=pst.executeQuery();
        System.out.println("ID\tNAME\tBRAND\tPRICE\tqty");
               while(rs.next()) 
               {
                    System.out.println       (
            		rs.getInt(1)+"\t"+
                    rs.getString(2)+"\t"+
                    rs.getString(3)+"\t"+
                    rs.getDouble(4)+"\t"+
                    rs.getInt(5)             );
                }
        }
        catch(Exception e)
        {
        	System.out.println();
        }
  }
    //update product
    public void updateProduct(int id, double price) {
        try {
            String uq = "UPDATE products SET price=? WHERE product_id=?";
            PreparedStatement pst = con.prepareStatement(uq);
            pst.setDouble(1, price);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Product price updated");
            else
                System.out.println("Product not found");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    //delete product
    public void deleteProduct(int pid)
    {
    	try 
    	{
        String dq="delete from products where pid=?";
        PreparedStatement pst=con.prepareStatement(dq);
        pst.setInt(1,pid);
        pst.executeUpdate();
        System.out.println("Product Deleted");
        }
    	catch(Exception e) 
    	{
    		System.out.println(e);
    	}
    }
    //customer Buy product
    public void buyproduct(int pid,int qty)
    {
    	try 
    	{
        String q="update products set qty=qty-? where pid=? and qty>=?";
        PreparedStatement pst=con.prepareStatement(q);
        pst.setInt(1,qty);
        pst.setInt(2,pid);
        pst.setInt(3,qty );
        int rows=pst.executeUpdate();
           if(rows>0) 
            {
            System.out.println("purchase Successful");
            }
            else
            {
            System.out.println("Insufficient Stock!!!");
            }
        }
    	catch(Exception e) 
    	{
    		System.out.println(e);
    	}
       
    }
}