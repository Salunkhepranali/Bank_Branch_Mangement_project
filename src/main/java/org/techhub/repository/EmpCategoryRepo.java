package org.techhub.repository;

import java.util.List;

import org.techhub.model.EmpCategoryModel;

public interface EmpCategoryRepo
{
	public boolean isAddCategory(EmpCategoryModel model);
	public List<EmpCategoryModel> getAllCategory();
	public boolean isDeleteCategory(int cid);
	public EmpCategoryModel Update(EmpCategoryModel model);

}
