package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LocationModel
{
	private int lid;
	private  int bid;
	private String lname;
	private String pincode;
	private String bname;
	private String city;

}
