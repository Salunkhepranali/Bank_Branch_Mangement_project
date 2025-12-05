package BankHelper;

import org.techhub.service.BranchMasterService;
import org.techhub.service.BranchMasterServiceImp;
import org.techhub.service.EmpCategoryService;
import org.techhub.service.EmpCategoryServiceImp;
import org.techhub.service.EmpMasterService;
import org.techhub.service.EmpMasterServiceImp;
import org.techhub.service.LocationMasterServiceImp;
import org.techhub.service.LocationMasterService;

public class ServiceHelper 
{
	 static BranchMasterService Bservice=new BranchMasterServiceImp();
	 static LocationMasterService Lservice=new LocationMasterServiceImp();
	 static EmpCategoryService Eservice=new EmpCategoryServiceImp();
	 static EmpMasterService Pservice=new EmpMasterServiceImp();
}
