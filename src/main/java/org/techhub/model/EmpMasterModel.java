package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmpMasterModel
{
	private int eid;
	private int bid;
	private int lid;
	private int cid;
	private String ename;
	private String phone;
	private String bname;
	private String cname;
	private String lname;
	
}
