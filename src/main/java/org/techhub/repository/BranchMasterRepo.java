package org.techhub.repository;

import java.util.List;

import org.techhub.model.BranchModel;

public interface BranchMasterRepo 
{
	public boolean isSaveAddBranch(BranchModel model);
	 public List<BranchModel> getAllBranch();
	 public BranchModel updateBranch(BranchModel model);
	 public boolean isDeleteOperation(int bid);
	

}
