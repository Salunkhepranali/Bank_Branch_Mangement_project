package org.techhub.repository;
import org.techhub.config.DBInitialize;
import org.techhub.model.*;
public class ValidateAdminRepoImp extends DBInitialize implements ValidateAdminRepo
{

	
	
		@Override
		public boolean validateAdminlogin(BankModel model)
	    {
			try
			{
				stmt=conn.prepareStatement("select *from adminlogin where username=? and password=?");
				stmt.setString(1,model.getUsername());
				stmt.setString(2, model.getPassword());
				
				rs=stmt.executeQuery();
				
				if(rs.next())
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
				System.out.println("Exception is:"+ex);
			}
			return false;
	
		}

}