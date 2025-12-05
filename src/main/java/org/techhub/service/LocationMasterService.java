package org.techhub.service;

import java.util.List;

import org.techhub.model.LocationModel;

public interface LocationMasterService
{
	boolean isSaveAddLocation(LocationModel model);
	 public List<LocationModel> viewLocationsByBranch();
	 boolean isDeleteLocation(int lid);
	 public  LocationModel updateAllLocation(LocationModel model);
	 public  LocationModel showAllLocation(LocationModel model);
	  
}
