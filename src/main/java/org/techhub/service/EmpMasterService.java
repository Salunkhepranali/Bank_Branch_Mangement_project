package org.techhub.service;

import java.util.List;

import org.techhub.model.EmpMasterModel;

public interface EmpMasterService 
{
	boolean isAddEmpbranchcategory(EmpMasterModel model);
    public List<EmpMasterModel> getAllEmpByBranch();
    public List<EmpMasterModel> getAllEmpByLocation();
    public List<EmpMasterModel> getAllEmpByCategory();
    boolean isDeleteEmp(int eid);
    public EmpMasterModel updateEmp(EmpMasterModel model);

}
