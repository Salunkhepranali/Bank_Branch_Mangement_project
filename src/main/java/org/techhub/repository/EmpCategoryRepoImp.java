package org.techhub.repository;

import java.util.List;
import java.util.*;
import org.techhub.config.DBInitialize;
import org.techhub.model.EmpCategoryModel;

public class EmpCategoryRepoImp extends DBInitialize implements EmpCategoryRepo {

	@Override
	public boolean isAddCategory(EmpCategoryModel model) {
		try
		{
			stmt=conn.prepareStatement("insert into EmpCategory(cid,cName) values(0,?)");
			stmt.setString(1, model.getCName());
			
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
			System.out.println("Error is"+ex);
		}
		return false;
	}

	@Override
	public List<EmpCategoryModel> getAllCategory() {
		List<EmpCategoryModel> list=new ArrayList<>();
       try
       {
    	  stmt=conn.prepareStatement("select * from EmpCategory");
    	  rs=stmt.executeQuery();
    	  while(rs.next())
    	  {
    		 EmpCategoryModel md=new  EmpCategoryModel();
    		 md.setCid(rs.getInt(1));
    		 md.setCName(rs.getString(2));
    		 
    		 list.add(md);
    		 
    	  }
       }
       catch(Exception ex)
       {
    	   
       }

		return list;
	}

	@Override
	public boolean isDeleteCategory(int cid) {
		try
		{
			stmt=conn.prepareStatement("delete  from EmpCategory where cid=?");
			stmt.setInt(1,cid);
			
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
			System.out.println("Error is:"+ex);
		}

		return false;
	}

	@Override
	public EmpCategoryModel Update(EmpCategoryModel model) {
		try
		{
			stmt=conn.prepareStatement("update EmpCategory set cname=? where  cid=? ");
			stmt.setString(1,model.getCName());
			stmt.setInt(2,model.getCid());
			
			int value=stmt.executeUpdate();
			return value>0 ? model:null;
					
					
		}
		catch(Exception ex)
		{
			System.out.println("error is :"+ex);
		}
		return null;
	}

}
