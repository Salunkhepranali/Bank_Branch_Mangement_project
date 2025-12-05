package org.techhub.repository;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import org.techhub.config.*;

import org.techhub.model.LocationModel;

public class LocationMasterRepoImp  extends DBInitialize implements LocationMasterRepo
{

	

	@Override
	public boolean isSaveAddLocation(LocationModel model) {
		try {
			 /*PreparedStatement ps = conn.prepareStatement(
				    "select bid from BankBranch where bname=? and city=?"
				);
				ps.setString(1, model.getBname());
				ps.setString(2, model.getCity());
				ResultSet rs = ps.executeQuery();

				if(!rs.next()) {
				    System.out.println("Invalid branch: No branch found with that name in that city.");
				    return false;
				}

				int bid = rs.getInt("bid");  

			*/
			    stmt=conn.prepareStatement("insert into blocation(lname,pincode,bid) select ?,?,b.bid from BankBranch b where b.bname=? and b.city=?");
			   
			    stmt.setString(1,model.getLname());
			    stmt.setString(2,model.getPincode());
			    stmt.setString(3, model.getBname());
			    stmt.setString(4, model.getCity());
			    
			    int value=stmt.executeUpdate();
			    if(value>0)
			    {
			    	return true;
			    }
			    else
			    {
			    	return false;
			    }
		}
		   catch(Exception ex)
		  {
			  System.out.println("error is "+ex);
		  }
		return false;
	}

	@Override
	public List<LocationModel> viewLocationsByBranch() {
		List<LocationModel> list=new ArrayList<LocationModel>();
		try
		{
			stmt=conn.prepareStatement("select b.bname as 'bname',l.lid as 'lid',l.lname as 'lname',l.pincode as 'pincode' from BankBranch b left join blocation l on b.bid=l.bid order by b.bname");
			
			rs=stmt.executeQuery();
			
			while(rs.next())
			{
				LocationModel m= new LocationModel();
				
				m.setBname(rs.getString("bname"));
				m.setLid(rs.getInt("lid"));
				m.setLname(rs.getString("lname"));
				m.setPincode(rs.getString("pincode"));
				
				list.add(m);
				
			}
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return list;
	}

	@Override
	public boolean isDeleteLocation(int lid) {
		try
		{
			stmt=conn.prepareStatement("delete from blocation where lid=?");
			stmt.setInt(1, lid);
			int value=stmt.executeUpdate();
			if(value>0)
			{
				return true;
			}
			else
			{
				return false;

			}
			
		}
		catch(Exception ex)
		{
			System.out.println("Exception is :"+ex);
		}
		
		return false;
	}

	@Override
	public LocationModel updateAllLocation(LocationModel model) {
		try
		{
			stmt=conn.prepareStatement("update blocation set lname=?,pincode=? where lid=?");
			
			stmt.setString(1,model.getLname());
			stmt.setString(2,model.getPincode());
			stmt.setInt(3,model.getLid());
			
			int value=stmt.executeUpdate();
	
			return value >0 ? model:null;

		}
		catch(Exception ex)
		{
			System.out.println("Error is"+ex);
		}
		return null;
	}

	@Override
	public LocationModel  showAllLocation(LocationModel model) {
		try {
		    stmt=conn.prepareStatement("select l.lid as'lid',l.lname as'lname',l.pincode as'pincode' from BankBranch b left join blocation l On b.bid=l.bid where b.bname=? and b.city=?");
		    
		    stmt.setString(1,model.getBname());
		    stmt.setString(2,model.getCity());
		    
		    rs=stmt.executeQuery();
		    
		    boolean found=false;
		    
		    while(rs.next())
		    {
		    	found=true;
		    	System.out.println("Location id:"+rs.getInt("lid"));
		    	System.out.println("Location name:"+rs.getString("lname"));
		    	System.out.println("Pincode:"+rs.getString("pincode"));
		    }
		    if(!found)
		    {
		    	System.out.println("location not found");
		    }
	    }
		catch(Exception ex)
		{
			System.out.println("Exception ex:"+ex);
		}
		return null;
	}
	
	
}
