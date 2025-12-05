package org.techhub.service;
import java.util.*;

import org.techhub.model.BranchModel;

public interface BranchMasterService
{
	 boolean isSaveAddBranch(BranchModel model);
	 public List<BranchModel> getAllBranch();
	 public BranchModel updateBranch(BranchModel model);
	 public boolean isDeleteOperation(int bid);
	
	

}
