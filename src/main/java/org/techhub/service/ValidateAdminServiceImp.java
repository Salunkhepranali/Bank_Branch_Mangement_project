package org.techhub.service;
import org.techhub.model.*;
import org.techhub.repository.*;
public class ValidateAdminServiceImp  implements   ValidateAdminService{
	ValidateAdminRepo validrepo=new ValidateAdminRepoImp();
	@Override
	public boolean verifyAdminlogin(BankModel model) {
		boolean b= validrepo.validateAdminlogin(model);
				
		return b;
	}

	
		
	}


