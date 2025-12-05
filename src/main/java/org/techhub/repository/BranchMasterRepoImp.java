package org.techhub.repository;

import java.util.ArrayList;
import java.util.List;
import org.techhub.config.*;

import org.techhub.model.*;

public class BranchMasterRepoImp  extends DBInitialize implements   BranchMasterRepo{

	//add branch
	@Override
	public boolean isSaveAddBranch(BranchModel model) {
		
      try
      {
    	  stmt=conn.prepareStatement("insert into BankBranch(bid,bname,city,contact) values (0,?,?,?)");
    	  stmt.setString(1, model.getBname());
    	  stmt.setString(2,model.getCity());
    	  stmt.setString(3, model.getContact());
    	  
    	  int value=stmt.executeUpdate();
    	  
    	  return value>0 ?true:false;
    	 
      }
      
      catch(Exception ex)
      {
    	 System.out.println("Eroor is :"+ex); 
      }
      
		return false;
	}

	//view branch
	@Override
	public List<BranchModel> getAllBranch() {
		List<BranchModel> list=new ArrayList<BranchModel>();
		try
		{
			
			stmt=conn.prepareStatement("select * from BankBranch");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				BranchModel model=new BranchModel();
				model.setBid(rs.getInt(1));
				model.setBname(rs.getString(2));
				model.setCity(rs.getString(3));
				model.setContact(rs.getString(4));
				list.add(model);
			}
		}
		catch(Exception ex)
		{
			System.out.println("error is :"+ex);
		}
		return list;
}
	//update branch
	@Override
	public BranchModel updateBranch(BranchModel model) 
	{
		try
		{
			stmt=conn.prepareStatement("update BankBranch set bname=? , city=? ,contact=? where bid=?");
			
			stmt.setString(1,model.getBname());
			stmt.setString(2,model.getCity());
			stmt.setString(3,model.getContact());
			stmt.setInt(4, model.getBid());
			
			int value=stmt.executeUpdate();
			return value>0 ?model:null;
			
			
		}
		catch(Exception ex)
		{
			System.out.println("Error is :"+ex);
		}

		return null;
	}

	//delete branch using id
	@Override
	public boolean isDeleteOperation(int bid) {
		try
		{
			stmt=conn.prepareStatement("delete from BankBranch where bid=?");
			stmt.setInt(1,bid);
			
			int value=stmt.executeUpdate();
			
			return value>0 ?true:false;
			
		}
		
		catch(Exception ex)
		{
			System.out.println("exception ex"+ex);
		}
		return false;
	}

	

	
}
