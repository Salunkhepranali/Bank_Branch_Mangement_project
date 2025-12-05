package org.techhub.service;

import java.util.List;

import org.techhub.model.EmpMasterModel;
import org.techhub.repository.EmpMasterRepo;
import org.techhub.repository.EmpMasterRepoImp;

public class EmpMasterServiceImp implements EmpMasterService
{
	EmpMasterRepo bRepo=new EmpMasterRepoImp();
	@Override
	public boolean isAddEmpbranchcategory(EmpMasterModel model) {
		boolean b=bRepo.isAddEmpbranchcategory(model);
		return b;
	}

	@Override
	public List<EmpMasterModel> getAllEmpByBranch() {
		
		return bRepo.getAllEmpByBranch();
	}

	@Override
	public List<EmpMasterModel> getAllEmpByLocation() {
		
		return bRepo.getAllEmpByLocation();
	}

	@Override
	public List<EmpMasterModel> getAllEmpByCategory() {
		
		return bRepo.getAllEmpByCategory();
	}

	@Override
	public boolean isDeleteEmp(int eid) {
		
		return bRepo.isDeleteEmp(eid);
	}

	@Override
	public EmpMasterModel updateEmp(EmpMasterModel model) {
		
		return bRepo.updateEmp(model);
	}

}
