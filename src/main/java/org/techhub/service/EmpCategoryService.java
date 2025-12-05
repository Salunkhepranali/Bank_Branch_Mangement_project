package org.techhub.service;
import java.util.List;
import org.techhub.model.EmpCategoryModel;

public interface EmpCategoryService 
{
	public boolean isAddCategory(EmpCategoryModel model);
	public List<EmpCategoryModel> getAllCategory();
	public boolean isDeleteCategory(int cid);
	public EmpCategoryModel Update(EmpCategoryModel model);

}
