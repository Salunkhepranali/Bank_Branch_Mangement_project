package org.techhub.service;
import java.util.List;
import org.techhub.model.LocationModel;
import org.techhub.repository.LocationMasterRepo;
import org.techhub.repository.LocationMasterRepoImp;

public class LocationMasterServiceImp implements LocationMasterService
{
	LocationMasterRepo bRepo=new  LocationMasterRepoImp();

	@Override
	public boolean isSaveAddLocation(LocationModel model) {
		boolean b=bRepo.isSaveAddLocation(model);
		return b;
		
	}

	@Override
	public List<LocationModel> viewLocationsByBranch() {
		return bRepo.viewLocationsByBranch();
	}

	@Override
	public boolean isDeleteLocation(int lid) {
		
		return  bRepo.isDeleteLocation(lid);
	}

	@Override
	public LocationModel updateAllLocation(LocationModel model) {
		return bRepo.updateAllLocation(model);
	}

	@Override
	public LocationModel showAllLocation(LocationModel model) {
		return bRepo.showAllLocation(model);
	}
	

}
