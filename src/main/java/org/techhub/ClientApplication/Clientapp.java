package org.techhub.ClientApplication;
import org.techhub.model.*;
import org.techhub.service.*;

import BankHelper.BankHelper;

import java.util.*;
public class Clientapp 
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("1.Admin login");
			System.out.println("** enter your choice **");
			 int ch =sc.nextInt();
			
			 switch(ch)
			 { 
			 case 1:
			       sc.nextLine();
			       System.out.println("enter username  and password");
			       String username=sc.nextLine();
			       String password=sc.nextLine();
			       
			       ValidateAdminService validService=new ValidateAdminServiceImp();
			      
			       BankModel bmodel=new BankModel();
			       
			       bmodel.setUsername(username);
			       bmodel.setPassword(password);
			       
			      boolean b= validService.verifyAdminlogin(bmodel);
			      
			      if(b)
			      {
			    	  System.out.println("login succesfully");
			    	  BankHelper.startWorking();
			      }
			      else
			      {
			    	  System.out.println("login not succesfully");
			      }
			      break;
			 }
			
			
		}
		while(true);
		
	}
	

}
