package org.techhub.service;

import java.util.ArrayList;
import java.util.List;
import org.techhub.repository.*;
import org.techhub.model.BranchModel;


public class BranchMasterServiceImp implements BranchMasterService {

	BranchMasterRepo bRepo=new BranchMasterRepoImp();
	
	@Override
	public boolean isSaveAddBranch(BranchModel model) {
		
		boolean b=bRepo.isSaveAddBranch(model);
		
		return b;
	}

	@Override
	public List<BranchModel> getAllBranch() {
		return bRepo.getAllBranch();

	}
	@Override
	public BranchModel updateBranch(BranchModel model) {
		return bRepo.updateBranch(model);
		
	}


	@Override
	public boolean isDeleteOperation(int bid) {
		return bRepo.isDeleteOperation(bid);
	}

	
}
