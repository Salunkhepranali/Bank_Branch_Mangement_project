package org.techhub.repository;
import java.util.List;
import org.techhub.config.*;
import org.techhub.model.EmpMasterModel;

public interface EmpMasterRepo
{
	boolean isAddEmpbranchcategory(EmpMasterModel model);
    public List<EmpMasterModel> getAllEmpByBranch();
    public List<EmpMasterModel> getAllEmpByLocation();
    public List<EmpMasterModel> getAllEmpByCategory();
    boolean isDeleteEmp(int eid);
    public EmpMasterModel updateEmp(EmpMasterModel model);

}
