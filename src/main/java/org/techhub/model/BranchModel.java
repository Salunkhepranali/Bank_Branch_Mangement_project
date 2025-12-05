package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BranchModel 
{
	private int bid;
	private String bname;
	private String city;
	private String contact;

}
