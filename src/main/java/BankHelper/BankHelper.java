package BankHelper;
import java.util.*;
import org.techhub.service.*;
import org.techhub.model.*;

public class BankHelper
{

    public static void startWorking() {
        Scanner sc = new Scanner(System.in);

        while(true) {
            // ===== Main Menu =====
            System.out.println("===== Main Menu =====");
            System.out.println("1. Branch Master");
            System.out.println("2. Location Master");
            System.out.println("3. Employee Category Master");
            System.out.println("4. Employee Master");
            System.out.println("5. Exit");
            
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch(choice) {
                case 1: 
                	branchMenu(sc);
                break;
                case 2: 
                	locationMenu(sc);
                break;
                case 3: 
                	employeeCategoryMenu(sc);
                break;
                case 4:
                	employeeMenu(sc);
                break;
                
                case 5: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }

    // ===== Branch Master Menu =====
    private static void branchMenu(Scanner sc)
    {
        while(true) {
            System.out.println("===== Branch Master =====");
            System.out.println("1. Add Branch");
            System.out.println("2. View Branch");
            System.out.println("3. Update Branch by ID");
            System.out.println("4. Delete Branch by ID");
            System.out.println("5. Back to Main Menu");
            
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            String bname;
			String city;
			switch(ch) {
                case 1: 
                	sc.nextLine();
    				System.out.println("enter name,city,contact");
    				String name=sc.nextLine();
    				String City=sc.nextLine();
    				String  contact=sc.nextLine();
    				
    				BranchModel bm=new BranchModel();
    				
    				bm.setBname(name);
    				bm.setCity(City);
    				bm.setContact(contact);
    				
    				boolean b=ServiceHelper.Bservice.isSaveAddBranch(bm);
    				
    				
    				if(b)
    				{
    					System.out.println("branch added successfully");
    				}
    				else
    				{
    					System.out.println("branch  not added ");
    				}
    				break;

                	
                case 2: 
                	   List<BranchModel> list= ServiceHelper.Bservice.getAllBranch();
    				   
   					list.forEach((model)->System.out.println(model.getBid()+"\t"+model.getBname()+"\t"+model.getCity()+"\t"+model.getContact()));
   					 break;
   					 
                case 3: 
                	
                	sc.nextLine();
 				   System.out.println("enter  name,city,contact and id");
 				   
 					 bname=sc.nextLine();
 					  city=sc.nextLine();
 					String Contact=sc.nextLine();
 					
 					int bid=sc.nextInt();
 					sc.nextLine();
 					BranchModel model=new BranchModel();
 					
 					model.setBname(bname);
 					model.setCity(city);
 					model.setContact(Contact);
 					
 					model.setBid(bid);
 					BranchModel B=ServiceHelper.Bservice.updateBranch(model);
 					if(B!=null)
 					{
 						System.out.println("updated  data");
 						System.out.println(B.getBid()+"\t"+B.getBname()+"\t"+B.getCity()+"\t"+B.getContact());
 					}
 					else
 					{
 						System.out.println("branch not updated");
 					}
 					
 					break;
 				   

                case 4:  
                	
                	   sc.nextLine();
    				   System.out.println("enter branch id for delete property");
    				   
    					 bid=sc.nextInt();
    					
    					
    					boolean d=ServiceHelper.Bservice.isDeleteOperation(bid);
    					if(d)
    					{
    						System.out.println("branch delete successfull........");
    					}
    					else
    					{
    						System.out.println("branch not present for delete : "+bid);
    					}
    					break;

                case 5: return; // Back to main menu
                default: System.out.println("Wrong choice");
            }
        }
    }

    // ===== Location Master Menu =====
    private static void locationMenu(Scanner sc) 
    {
        while(true) {
            System.out.println("===== Location Master =====");
            System.out.println("1. Add Location");
            System.out.println("2. View Locations by Branchwise");
            System.out.println("3. Delete Location by ID");
            System.out.println("4. update Location by ID");
            System.out.println("5.  View Locations by Branch name");

            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            String City;
			switch(ch) {
            case 1:
				 
            	sc.nextLine();   // buffer clear
                System.out.println("Enter Location Name:");
                
                String lname = sc.nextLine();

                System.out.println("Enter Pincode:");
                String pincode = sc.nextLine();

                System.out.println("Enter City:");
                String city = sc.nextLine();

                System.out.println("Enter Branch Name:");
                String bname = sc.nextLine();

                LocationModel model = new LocationModel();
                model.setLname(lname);
                model.setPincode(pincode);
                model.setCity(city);
                model.setBname(bname);

                boolean res = ServiceHelper.Lservice.isSaveAddLocation(model);

                if (res)
                {
                    System.out.println("Location added successfully!");
                } else
                {
                    System.out.println("Failed to add location.");
                }
                break;

 	       
			   case 2:
				 List<LocationModel> li=ServiceHelper.Lservice.viewLocationsByBranch();
				  li.forEach(ul->System.out.println(ul.getBname()+"\t"+ul.getLid()+"\t"+ul.getLname()+"\t"+ul.getPincode()));
				break;
				  
			   case 3:
				   sc.nextLine();
				   
				   System.out.println("delete location using lid");
				  int lid=sc.nextInt();
				   
				  boolean del=ServiceHelper.Lservice.isDeleteLocation( lid);
				  if(del)
				  {
					  System.out.println("location delete successfull...................");
				  }
				  else
				  {
					  System.out.println("location not  delete");
				  }
				   
				   break;
				   
			   case 4:
				   sc.nextLine();
				   System.out.println("enter lname,pincode,lid");
				   lname=sc.nextLine();
				   pincode=sc.nextLine();
				   int Lid=sc.nextInt();
				   
				   sc.nextLine();
				   
				   LocationModel ml=new LocationModel();
				   
				  ml.setLname(lname);
				  ml.setPincode(pincode);
				  ml.setLid(Lid);
				  
				   LocationModel l=ServiceHelper.Lservice.updateAllLocation( ml);
				   
				   if(l!=null)
				   {
					   System.out.println("update data successfull.......");
				   }
				   else
				   {
					   System.out.println("not updated data");
				   }
				   break;
				   
				   
			   case 5:
				   
				  
				   sc.nextLine();
					  System.out.println("Enter branch name and city");
					  bname=sc.nextLine();
					  City=sc.nextLine();
					  
					  LocationModel m=new LocationModel();
					  
					  m.setBname(bname);
					  m.setCity(City);
					  
					  ServiceHelper.Lservice.showAllLocation(m);
					  
					  break;
				   

                case 6: return;
                default: System.out.println("Wrong choice");
            }
        }
    }

    // ===== Employee Category Menu =====
    private static void employeeCategoryMenu(Scanner sc) {
        while(true) {
            System.out.println("===== Employee Category Master =====");
            System.out.println("1. Add Category");
            System.out.println("2. View All Categories");
            System.out.println("3. Update Category by ID");
            System.out.println("4. Delete Category by ID");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
            case 1:
				   sc.nextLine();
				   System.out.println("enter empcategory name ");
				   
				   String cName=sc.nextLine();
				   
				   EmpCategoryModel md=new EmpCategoryModel();
				   
				   
				   md.setCName(cName);
				   
				   boolean emp=ServiceHelper.Eservice.isAddCategory(md);
				   
				   if(emp)
				   {
					 System.out.println("Emp Category added scuccessfully....");  
				   }
				   else
				   {
					   System.out.println("Emp Category not added");   
				   }
				   
				   break;
				   
			   case 2:
				List<EmpCategoryModel> li1=ServiceHelper.Eservice.getAllCategory();
				li1.forEach(mo-> System.out.println(mo.getCid()+"\t"+mo.getCName()));
				   
				   break;
				   
				   
			   case 3:
			   
				   sc.nextLine();
				   System.out.println("enter emp category for delete");
				   
				   int cid=sc.nextInt();
				  
				  EmpCategoryModel em=new EmpCategoryModel();
				  em.setCid(cid);
				   
				   boolean c=ServiceHelper.Eservice.isDeleteCategory(cid);
				   
				   if(c)
				   {
					 System.out.println("delete category successful............");  
				   }
				   else
				   {
					   System.out.println(" category not deleted");  
				   }
				   
				  
			   case 4:
				    sc.nextLine();
				    System.out.println("enter name,cid");
				    String cname=sc.nextLine();
				    int  cId=sc.nextInt();
				    
				    EmpCategoryModel Em=new EmpCategoryModel();
				    
				   Em.setCName(cname);
				   Em.setCid(cId);
				   
				   EmpCategoryModel mo=ServiceHelper.Eservice.Update(Em);
				   
				    if(mo!=null)
				    {
				    	System.out.println("update category successful............"); 
				    }
				    else
				    {
				    	System.out.println(" category not updated"); 
				    }


                case 5: return;
                default: System.out.println("Wrong choice");
            }
        }
    }

    // ===== Employee Menu =====
    private static void employeeMenu(Scanner sc) {
        while(true) {
            System.out.println("===== Employee Master =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees by Branch");
            System.out.println("3. View Employees by Location");
            System.out.println("4. View Employees by Category");
            System.out.println("5. Update Employee by ID");
            System.out.println("6. Delete Employee by ID");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            int bid;
			int cid;
			int lid;
			switch(ch)
            {
            case 1:
				   sc.nextLine();
				   System.out.println("enter bid,lid,cid,name ,phone");
				   
				   bid=sc.nextInt();
				   lid=sc.nextInt();
				   cid=sc.nextInt();
				   
				   sc.nextLine();
				   String ename=sc.nextLine();
				   String phone=sc.nextLine();

				   EmpMasterModel empl=new EmpMasterModel();
				   
				   empl.setBid(bid);
				   empl.setLid(lid);
				   empl.setCid(cid);
				   empl.setEname(ename);
				   empl.setPhone(phone);
				   
				   boolean bi=ServiceHelper.Pservice.isAddEmpbranchcategory(empl);
				   if(bi)
				   {
					  System.out.println("new employee add under branch"); 
				   }
				   else
				   {
					   System.out.println(" employee not added under branch"); 
				   }
				   break;
				   
			   case 2:
				   List<EmpMasterModel> l2=ServiceHelper.Pservice.getAllEmpByBranch();
				   l2.forEach(e->System.out.println(e.getBname()+"\t"+e.getEid()+"\t"+e.getBid()+"\t"+e.getLid()+"\t"+e.getCid()+"\t"+e.getEname()+"\t"+e.getPhone()));
				    break;
				    
			   case 3:
				   List<EmpMasterModel> l3=ServiceHelper.Pservice.getAllEmpByLocation();
				   l3.forEach(vi->System.out.println(vi.getLname()+"\t"+vi.getEid()+"\t"+vi.getBid()+"\t"+vi.getLid()+"\t"+vi.getCid()+"\t"+vi.getEname()+"\t"+vi.getPhone()));
				   break;
				  
			   case 4:
				   List<EmpMasterModel> l4=ServiceHelper.Pservice.getAllEmpByCategory();
				   l4.forEach(ca->System.out.println(ca.getCname()+"\t"+ca.getEid()+"\t"+ca.getBid()+"\t"+ca.getLid()+"\t"+ca.getCid()+"\t"+ca.getEname()+"\t"+ca.getPhone()));
				   break;
				 
			   case 5:
				   
				  sc.nextLine();
				  System.out.println("enter eid");
				  int eid=sc.nextInt();
				  
				 EmpMasterModel mn=new EmpMasterModel();
				  mn.setEid(eid);
				  boolean dl=ServiceHelper.Pservice.isDeleteEmp(eid);
				  if(dl)
				  {
					  System.out.println("delete emp by id");
				  }
				  else
				  {
					  System.out.println("not delete  emp");
				  }
				  
				   break;
				   
				   
			   case 6:
				   sc.nextLine();
				  System.out.println("enter bid,lid,cid,emp name,phone,eid");
				  bid=sc.nextInt();
				  lid=sc.nextInt();
				  cid=sc.nextInt();
				  sc.nextLine();
				  String Ename=sc.nextLine();
				  
				  String Phone=sc.nextLine();
				  
				  int eid1=sc.nextInt();
				  
				  EmpMasterModel ma=new  EmpMasterModel();
				  
				  ma.setBid(bid);
				  ma.setLid(lid);
				  ma.setCid(cid);
				  ma.setEname(Ename);
				  ma.setPhone(Phone);
				  ma.setEid(eid1);
				  
				  EmpMasterModel mad=ServiceHelper.Pservice.updateEmp(ma);
				  
				    if(mad!=null)
				    {
				    	System.out.println("update category successful............"); 
				    }
				    else
				    {
				    	System.out.println(" category not updated"); 
				    }
				   break;
				   
			   
				   
				   

                case 7: return;
                default: System.out.println("Wrong choice");
            }
        }
    }

    
}
