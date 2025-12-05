package org.techhub.service;

import java.util.List;
import org.techhub.repository.*;
import org.techhub.config.DBInitialize;
import org.techhub.model.EmpCategoryModel;
import org.techhub.repository.EmpCategoryRepo;

public class EmpCategoryServiceImp  implements EmpCategoryService
{
	EmpCategoryRepo bRepo=new EmpCategoryRepoImp();

	@Override
	public boolean isAddCategory(EmpCategoryModel model) {
		boolean b= bRepo.isAddCategory(model);
		return b;
	}

	@Override
	public List<EmpCategoryModel> getAllCategory() {
		
		return bRepo.getAllCategory();
	}

	@Override
	public boolean isDeleteCategory(int cid) {
		
		return bRepo.isDeleteCategory(cid);
	}

	@Override
	public EmpCategoryModel Update(EmpCategoryModel model) {
		
		return bRepo.Update(model);
	}

}
