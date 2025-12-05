package org.techhub.repository;
import java.util.ArrayList;
import java.util.List;
import org.techhub.model.*;
import org.techhub.config.DBInitialize;

public class EmpMasterRepoImp extends DBInitialize  implements EmpMasterRepo
{

	@Override
	public boolean isAddEmpbranchcategory(EmpMasterModel model) {
		try
		{
			stmt=conn.prepareStatement("insert into Employee(bid,lid,cid,ename,phone) values(?,?,?,?,?)");
			
			
			stmt.setInt(1,model.getBid());
			stmt.setInt(2,model.getLid());
			stmt.setInt(3,model.getCid());
			stmt.setString(4,model.getEname());
			stmt.setString(5,model.getPhone());
			
			int value=stmt.executeUpdate();
			
			if(value>0)
			{
				return true;
			}
			else
			{
				return false;
			}
			
			
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return false;
	}

	@Override
	public List<EmpMasterModel> getAllEmpByBranch() {
		List<EmpMasterModel>list=new ArrayList<EmpMasterModel>();
		try
		{
			stmt=conn.prepareStatement("select b.bname as 'bname',e.eid as 'eid' ,e.bid as 'bid',e.lid as 'lid',e.cid as 'cid',e.ename as'ename' ,e.phone as 'phone' from BankBranch b left join Employee e on b.bid=e.bid order by b.bname");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpMasterModel e=new EmpMasterModel();
				e.setBname(rs.getString(1));
				e.setEid(rs.getInt(2));
				e.setBid(rs.getInt(3));
				e.setLid(rs.getInt(4));
				e.setCid(rs.getInt(5));
				e.setEname(rs.getString(6));
				e.setPhone(rs.getString(7));
				
				list.add(e);
				
			}
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return list;
	}

	@Override
	public List<EmpMasterModel> getAllEmpByLocation() {

		List<EmpMasterModel>list=new ArrayList<EmpMasterModel>();
		try
		{
			stmt=conn.prepareStatement("select l.lname as 'lname',     e.eid as 'eid',     e.bid as 'bid',    e.lid as 'lid',  e.cid as 'cid',e.ename as 'ename',e.phone as 'phone' from blocation l left join Employee e on l.lid=e.lid order by lname");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpMasterModel e=new EmpMasterModel();
				e.setLname(rs.getString(1));
				e.setEid(rs.getInt(2));
				e.setBid(rs.getInt(3));
				e.setCid(rs.getInt(4));
				e.setEname(rs.getString(5));
				e.setPhone(rs.getString(6));
				
				list.add(e);
			}
		
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return list;
	}

	@Override
	public List<EmpMasterModel> getAllEmpByCategory() {
		List<EmpMasterModel>list=new ArrayList<EmpMasterModel>();
		try
		{
			stmt=conn.prepareStatement("select c.cname as 'cname', e.eid as 'eid',e.bid as bid,e.lid as 'lid',e.cid as 'cid',e.ename as 'ename',e.phone as 'phone' from EmpCategory c left join Employee e on c.cid=e.cid order by c.cname");
			rs=stmt.executeQuery();
			while(rs.next())
			{
				EmpMasterModel e=new EmpMasterModel();
				
				e.setCname(rs.getString(1));
				e.setEid(rs.getInt(2));
				e.setBid(rs.getInt(3));
				e.setLid(rs.getInt(4));
				e.setCid(rs.getInt(5));
				e.setEname(rs.getString(6));
				e.setPhone(rs.getString(7));
				
				list.add(e);
				
			}
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return list;
	}

	@Override
	public boolean isDeleteEmp(int eid) 
	{
		try
		{
			stmt=conn.prepareStatement("delete from Employee where eid=?");
			
		stmt.setInt(1, eid);
		
		int value=stmt.executeUpdate();
		
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		return false;
	}
	@Override
	public EmpMasterModel updateEmp(EmpMasterModel model)
	 {
		try
		{
			stmt=conn.prepareStatement("update Employee set bid=?,lid=?,cid=?,ename=?,phone=?  where eid=?");
			stmt.setInt(1,model.getBid());
			stmt.setInt(2,model.getLid());
			stmt.setInt(3,model.getCid());
			stmt.setString(4,model.getEname());
			stmt.setString(5,model.getPhone());
			stmt.setInt(6,model.getEid());
			
			
			int value=stmt.executeUpdate();
			
			return value>0?model:null;
		}
		catch(Exception ex)
		{
			System.out.println("error is"+ex);
		}
		
	
		return null;
	}

	
}
