package com.cgsl.neura.administration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterRoleTbl;
import com.cgsl.neura.bean.ReportsUserAssgnTbl;
import com.cgsl.neura.bean.RoleAssignmentHeaderTbl;
import com.cgsl.neura.bean.StoreAssignmentTbl;
import com.cgsl.neura.bean.UserProfileRolesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class UserRoleDAO {
	 Utility util 									= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(UserRoleDAO.class);
	
	// Role
	
	/**
	 * To check Role available or not
	 * @param bean
	 * @return
	 */
	public boolean checkRoleAvailability(MasterRoleTbl bean) {
		ArrayList<MasterBillHeadsTbl> list 	= 	new ArrayList<MasterBillHeadsTbl>();
		boolean flag   = false;
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer qry			=	new StringBuffer();
			if(bean.getRoleId() != null && !bean.getRoleId().equals("")) {
				qry.append("from MasterRoleTbl d where roleId != '"+bean.getRoleId()+"' and (UPPER(roleDesc)='"+bean.getRoleDesc().toUpperCase()+"')");
			} else {
				qry.append("from MasterRoleTbl d where (UPPER(d.roleDesc)='"+bean.getRoleDesc().toUpperCase()+"')");
			}	
			Query objqry 		= 	session.createQuery(qry.toString());
			list 				=	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	= 	false; 
			}else{
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			flag   	= 	false; 
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;	
		
	}
	
	/**
	 * To display Role
	 * @param bean
	 * @return
	 */
	public MasterRoleTbl displayRole(MasterRoleTbl bean) {
		MasterRoleTbl vo		=	new MasterRoleTbl();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			vo						=	(MasterRoleTbl)session.createQuery(" from MasterRoleTbl where roleId='"+bean.getRoleId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	
	// Role Assign
	
	
	public boolean checkAvailabilityForRoleAssignment(RoleAssignmentHeaderTbl head){
		boolean flag=true;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list				=	session.createQuery("from RoleAssignmentHeaderTbl where masterRoleTbl.roleId="+head.getMasterRoleTbl().getRoleId()+" and masterServiceEntityTbl.serviceEntityId="+head.getMasterServiceEntityTbl().getServiceEntityId()+" and masterLocationTbl.locationId="+head.getMasterLocationTbl().getLocationId()+"").list();
			if(list!=null && list.size()>0){
				flag=false;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * To search Role Assignment
	 * @param header
	 * @return
	 */
	public ArrayList searchRoleAssign(RoleAssignmentHeaderTbl header) {
		ArrayList noOfLine		=	null;			
		Session session 		= 	null;
		try {			
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	
			noOfLine 			= 	(ArrayList) session.createQuery(" from RoleAssignmentItemsTbl i where  i.roleAssignmentHeaderTbl.assignmentRoleId=(select r.assignmentRoleId from  RoleAssignmentHeaderTbl r where r.masterRoleTbl.roleId='"+header.getMasterRoleTbl().getRoleId()+"' and r.masterServiceEntityTbl.serviceEntityId='"+header.getMasterServiceEntityTbl().getServiceEntityId()+"' and r.masterLocationTbl.locationId='"+header.getMasterLocationTbl().getLocationId()+"')").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return noOfLine;		
	}
	
	// Employee
	
	/**
	 * To check Employee available or not
	 * @param bean
	 * @return flag
	 */
	public boolean checkEmployeeAvailability(EmpDetailsTbl bean){
		boolean flag			=	true;
		Session session 		= 	null;
		ArrayList list			=	new ArrayList();
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"";
			if(bean.getEmpCode()!=null && !bean.getEmpCode().equals("")){
				qry				=	"from EmpDetailsTbl e where (UPPER(e.empCode)='"+bean.getEmpCode().toUpperCase()+"') ";	
			}
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list.size()>0) {
		  		flag			=	false;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			flag				=	false;
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 *  to check Employee availability while update
	 * @param bean
	 * @return
	 */
	public boolean checkEmployeeAvailabilityUpdate(EmpDetailsTbl bean){
		boolean flag			=	true;
		Session session 		= 	null;
		ArrayList list			=	new ArrayList();
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"";
			if(bean.getEmpCode()!=null && !bean.getEmpCode().equals("")){
				qry				=	"from EmpDetailsTbl e where e.employeeId!="+bean.getEmployeeId()+" and (UPPER(e.empCode)='"+bean.getEmpCode().toUpperCase()+"') ";	
			}
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list.size()>0) {
		  		flag			=	false;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			flag				=	false;
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * search for Employee
	 * @return
	 */
	public ArrayList<EmpDetailsTbl> searchEmployee(){
		ArrayList<EmpDetailsTbl> list	=	new ArrayList<EmpDetailsTbl>();
		Session session 		= 	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list				=	(ArrayList<EmpDetailsTbl>)session.createQuery("from EmpDetailsTbl").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	// User Profile
	
	/**
	 * To check User available or not
	 * @param bean
	 * @return flag
	 */
	public boolean checkUserAvailability(UserProfilesTbl bean){
		boolean flag			=	true;
		Session session 		= 	null;
		ArrayList list			=	new ArrayList();
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"";
			if(bean.getUserName()!=null && !bean.getUserName().equals("")){
				qry				=	"from UserProfilesTbl u where (UPPER(u.userName)='"+bean.getUserName().toUpperCase()+"') ";	
			}
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list.size()>0) {
		  		flag			=	false;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			flag				=	false;
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * search User Profile
	 * @return
	 */
	public ArrayList<UserProfilesTbl> searchUserProfile(){
		ArrayList<UserProfilesTbl> list	=	new ArrayList<UserProfilesTbl>();
		Session session 		= 	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list				=	(ArrayList<UserProfilesTbl>)session.createQuery("from UserProfilesTbl").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * To get User Roles
	 * @param userId
	 * @return
	 */
	public ArrayList getUserRoles(String userId){
		Session session 		=	null;
		ArrayList<UserProfileRolesTbl> list =	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hql			=	"from UserProfileRolesTbl u where u.userProfilesTbl.userId ='"+userId+"'";
			list				=	(ArrayList<UserProfileRolesTbl>)session.createQuery(hql).list();
			session.getTransaction().commit();   
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 *  to check User availability while update
	 * @param bean
	 * @return
	 */
	public boolean checkUserAvailabilityUpdate(UserProfilesTbl bean){
		boolean flag			=	true;
		Session session 		= 	null;
		ArrayList list			=	new ArrayList();
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"";
			if(bean.getUserName()!=null && !bean.getUserName().equals("")){
				qry				=	"from UserProfilesTbl u where u.userId!="+bean.getUserId()+" and (UPPER(u.userName)='"+bean.getUserName().toUpperCase()+"') ";	
			}
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list.size()>0) {
		  		flag			=	false;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			flag				=	false;
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		int 	size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.roleId,e.roleDesc from MasterRoleTbl e ");			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.roleDesc) like '%"+searchString+"%') or (UPPER(to_char(e.roleId)) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 0:
			    	String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			    	queryBuf.append(" order by e.roleId "+sortD+"");
				    break;
				case 1:
					queryBuf.append(" order by e.roleId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.roleDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.roleId) from MasterRoleTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.roleDesc) like '%"+searchString+"%') or (UPPER(to_char(e.roleId)) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry 		= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchEmployee(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeId, e.empCode, e.firstName, e.middleName, e.lastName, e.masterEmpTypeTbl.empDesc, e.masterRoleTbl.roleDesc, e.masterDepartmentTblByDeptId.departmentDesc, e.masterGenderTbl.genderDesc, e.doj, e.emergencyNo,e.employementStatus from EmpDetailsTbl e ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(to_char(e.emergencyNo)) like '%"+searchString+"%') or (UPPER(e.empCode) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(to_char(e.employeeId)) like '%"+searchString+"%') or (UPPER(e.masterRoleTbl.roleDesc) like '%"+searchString+"%') or (UPPER(e.employementStatus) like '%"+searchString+"%') )");

				
				firstClause 		= 	false;
			}
			
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.employeeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.empCode "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.firstName "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterEmpTypeTbl.empDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterRoleTbl.roleDesc "+sortD+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterDepartmentTblByDeptId.departmentDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.doj "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.emergencyNo "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.employementStatus "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.employeeId) from EmpDetailsTbl e ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(to_char(e.emergencyNo)) like '%"+searchString+"%') or (UPPER(e.empCode) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(to_char(e.employeeId)) like '%"+searchString+"%') or (UPPER(e.masterRoleTbl.roleDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
				
			}
	
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchUser(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		int size	=	0;
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			
			/* Changed query by raunak */
			StringBuffer queryBuf  		= 	new StringBuffer("select e.userId, e.userName, e.empDetailsTbl.firstName,(select pa.empDetailsTbl.middleName from UserProfilesTbl pa where pa.userId=e.userId), e.empDetailsTbl.lastName, e.masterServiceEntityTbl.serviceEntityDesc, e.masterLocationTbl.locationDesc,(select pa.masterStoreTbl.storeDesc from UserProfilesTbl pa where pa.userId=e.userId), e.status from UserProfilesTbl e ");
			
			/*if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				  queryBuf.append("where e.status='Active'");
			}*/
			if(searchString!=null && !searchString.equals("")){
				   //queryBuf.append(" and ");
				  queryBuf.append(firstClause ? " where " : " and ");
				  queryBuf.append("((UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%')  or (UPPER(e.userName) like '%"+searchString+"%'))");
				  firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.userId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.userName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterStoreTbl.storeDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.userId) from UserProfilesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%' or UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%' or UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%' or UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%'  or UPPER(e.status) like '%"+searchString+"%'   or UPPER(e.userName) like '%"+searchString+"%'");				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	/**
	 * To Search Reports assigned to User
	 * @param assignBean
	 * @return
	 */
	public String searchReportsToUserAssign(ReportsUserAssgnTbl assignBean) {	
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfReports 	= 	"";
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterReportsTbl.reportsCode from ReportsUserAssgnTbl l where l.userProfilesTbl.userId="+assignBean.getUserProfilesTbl().getUserId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfReports	=	list.get(i).toString();
				   } else {
					   listOfReports 	= 	listOfReports+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfReports;
	}
	/**
	 * To delete the Reports from table
	 * @param assignBean
	 */
	public void deleteReportsToUserAssign(ReportsUserAssgnTbl assignBean) {
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from ReportsUserAssgnTbl l where l.userProfilesTbl.userId="+assignBean.getUserProfilesTbl().getUserId()+" ");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	
	/**
	 * @param bean
	 * @return emp details
	 */
	public EmpDetailsTbl getEmployeeDetails(EmpDetailsTbl bean) {
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean=(EmpDetailsTbl)session.createQuery("from EmpDetailsTbl p where p.employeeId="+bean.getEmployeeId()+" ").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	public boolean checkRecordAvailability(ReportsUserAssgnTbl bean ) {
		 ArrayList list 					= 	null;
		 Session session					= 	null;
		 boolean isexist					=	false;
		 try {
			  session						= 	HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();	
			  list							=	(ArrayList)session.createQuery("from ReportsUserAssgnTbl s where s.userProfilesTbl.userId="+bean.getUserProfilesTbl().getUserId()+"").list();
			  if(list.size()>0){				
				 isexist					=	true;
			  }	 
			  session.getTransaction().commit();  
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return isexist;
	}
public EntityWithPageCount searchDocForReportsSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String sfsType,Integer locationId,String vendorType) {
		
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
            boolean firstClause = true;
            boolean firstClause2 = true;
            session.beginTransaction();
            
             final StringBuffer queryBuf = new StringBuffer("select distinct p.employeeId,p.firstName,p.middleName,p.lastName from  EmpDetailsTbl p ");
            
            //firstClause = false;
            if (searchString != null && !searchString.equals("")) {
                queryBuf.append(firstClause ? " where " : " and ");
                queryBuf.append(" (  (UPPER(p.firstName) like '%" + searchString + "%') or (UPPER(p.middleName) like '%" + searchString + "%') or (UPPER(p.lastName) like '%" + searchString + "%') or (UPPER(to_char(p.employeeId)) like '%"+searchString+"%'))");
                firstClause = false;
            }
            String sortD=sortDirection.equals("asc") ? "desc" : "asc";
            switch (sortColumn) {
                case 0: {
                	//String sortD=sortDirection.equals("asc") ? "desc" : "asc";
                    queryBuf.append(" order by p.employeeId " + sortD + "");
                    break;
                }
                case 1: {
                	//queryBuf.append(" order by p.employeeId " + sortDirection + "");
                   queryBuf.append(" order by p.firstName " + sortDirection + "");
                    break;
                }
                case 2: {
                //	queryBuf.append(" order by p.firstName " + sortDirection + "");
                    queryBuf.append(" order by p.middleName " + sortDirection + "");
                    break;
                }
                case 3: {
                	// queryBuf.append(" order by p.middleName " + sortDirection + "");
                    queryBuf.append(" order by p.lastName " + sortDirection + "");
                    break;
                }
               
            }
            final StringBuffer queryBuf2 = new StringBuffer("select  count(distinct p.employeeId) from  EmpDetailsTbl p ");
            if (searchString != null && !searchString.equals("")) {
            	queryBuf2.append(firstClause2 ? " where " : " and ");
            	queryBuf2.append(" ((UPPER(p.firstName) like '%" + searchString + "%') or (UPPER(p.middleName) like '%" + searchString + "%') or (UPPER(p.lastName) like '%" + searchString + "%') or (UPPER(to_char(p.employeeId)) like '%"+searchString+"%') )");
                 firstClause2 = false;
            }
            
            final String query1 = queryBuf2.toString();
            final Long sizeOfList = (Long)session.createQuery(query1).uniqueResult();
            if (sizeOfList != null) {
                size = sizeOfList.intValue();
            }
            final String query2 = queryBuf.toString();
            final Query qry = session.createQuery(query2).setMaxResults(pageSize);
            qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
            screeningList = (List<Object[]>)qry.list();
            session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
public EntityWithPageCount PatientSFSForReports(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String sfsType,Integer locationId) {
	
	List<Object[]> screeningList = 	null;
	int size	=	0;
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{
        session.beginTransaction();
        
         final StringBuffer queryBuf = new StringBuffer("select v.patientId,v.firstName,v.middleName,v.lastName,v.depEmpId from PatientDetailsTbl v");
        
        if (searchString != null && !searchString.equals("")) {
            queryBuf.append(" where ((UPPER(v.patientId) like '%" + searchString + "%') or (UPPER(v.firstName) like '%" + searchString + "%') or (UPPER(v.middleName) like '%" + searchString + "%') or (UPPER(v.lastName) like '%" + searchString + "%') or (UPPER(v.depEmpId) like '%" + searchString + "%'))");
        }
        final StringBuffer queryBuf2 = new StringBuffer("select count(v.patientId) from PatientDetailsTbl v ");
        if (searchString != null && !searchString.equals("")) {
            queryBuf2.append(" where ((UPPER(v.patientId)) like '%" + searchString + "%') or (UPPER(v.firstName) like '%" + searchString + "%') or (UPPER(v.middleName) like '%" + searchString + "%') or (UPPER(v.lastName) like '%" + searchString + "%')or (UPPER(v.depEmpId) like '%" + searchString + "%') )");
        }
        switch (sortColumn) {
            case 0: {
            	String sortD=sortDirection.equals("asc") ? "desc" : "asc";
                queryBuf.append(" order by v.patientId " + sortD + "");
                break;
            }
            case 1: {
               queryBuf.append(" order by v.firstName " + sortDirection + "");
                break;
            }
            case 2: {
                queryBuf.append(" order by v.middleName " + sortDirection + "");
                break;
            }
            case 3: {
                queryBuf.append(" order by v.lastName " + sortDirection + "");
                break;
            }
            case 4: {
                queryBuf.append(" order by v.masterDepartmentTbl.departmentDesc " + sortDirection + "");
                break;
            }
        }
        final String query1 = queryBuf2.toString();
        final Long sizeOfList = (Long)session.createQuery(query1).uniqueResult();
        if (sizeOfList != null) {
            size = sizeOfList.intValue();
        }
        final String query2 = queryBuf.toString();
        final Query qry = session.createQuery(query2).setMaxResults(pageSize);
        qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
        screeningList = (List<Object[]>)qry.list();
        session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return new EntityWithPageCount(screeningList, size);
}	
public EmpDetailsTbl getEmpDetailsById(long employeeId) {
	log.info("-----: getEmpDetailsById  Method :-----");
    Session session = null;
    EmpDetailsTbl empDetails = null;
    
    try {
        session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
  
        empDetails = (EmpDetailsTbl) session.createQuery("from EmpDetailsTbl where employeeId = " + employeeId).uniqueResult();
        session.getTransaction().commit();
    } catch (Exception e) {	
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
    
    return empDetails;
}
}