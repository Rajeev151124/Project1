package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DepartmentDivisionAssignmentTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author Anil Kumar T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class DepartmentDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(DepartmentDAO.class);
	/**
     * @param check avalability of department for not allowing duplicate code and description .
     * @return boolean flag.
     */
	public boolean checkAvailability(MasterDepartmentTbl bean) {
		
		Utility util 					= 	Utility.getInstance();
		ArrayList list					=	new ArrayList();
		boolean flag					=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getDepartmentCode().toUpperCase();
			String description		= 	bean.getDepartmentDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getDeptId()!= null){
                 qry.append(" select deptId from MasterDepartmentTbl e where ((UPPER(e.departmentCode)='"+ code+"') or (UPPER(e.departmentDesc)='"+description+"')) and e.deptId !="+bean.getDeptId()+" ");		
			}else{
			     qry.append("select deptId from MasterDepartmentTbl e where (UPPER(e.departmentCode)='"+ code+"') or (UPPER(e.departmentDesc)='"+description+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
		
	}

	 /**
		 * To get Department details from Audit using department code
	     * @param code String .
	     * @return Object.
	     */
		public Object[] getDepartmentDetailsAudit(String code) {
			
			ArrayList<MasterDepartmentTbl> li 	= null;
			Object[] bean 				= 	null;
			Session session 			= 	null;
			try {
				session = HibernateUtil.getSessionFactory().openSession();		
				session.beginTransaction();
				String qry       		= 	"select d.empDetailsTbl.employeeId,d.departmentCode,d.departmentDesc,d.isBedAvaliable,d.flag from MasterDepartmentTbl d where d.departmentCode='"+code+"'";
				Query query         	= 	session.createQuery(qry);
				query.uniqueResult();
				 li 					= 	(ArrayList)query.list();
				 Iterator it 			= 	li.iterator();			 
				 if(it.hasNext()) {
					 bean 				=	(Object[])it.next();	
			  	 }
				 session.getTransaction().commit();
			}catch (Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return bean;
		}
	/*Department division assignment methods*/
	 /**
	 * @param paramVO
	 * returns boolean
	 */
	public boolean checkRecordAvailability(DepartmentDivisionAssignmentTbl paramVO ) {
		
		ArrayList list					=	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from DepartmentDivisionAssignmentTbl d where d.masterDivisionTbl.divisionId="+paramVO.getMasterDivisionTbl().getDivisionId()+" and d.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+" and d.masterServiceEntityTbl.serviceEntityId="+paramVO.getMasterServiceEntityTbl().getServiceEntityId()+"").list();
			if(list.size()>0)
				isexist					=	true;
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return isexist;
	}
	/**
	 * @param paramVO
	 * @return String
	 */
	public String search(DepartmentDivisionAssignmentTbl paramVO) {
		
		ArrayList list 					    = 	null;
		String listOfParameters 			= 	"";
		Session session 					= 	null;
		try{	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("select d.masterDepartmentTbl.deptId from DepartmentDivisionAssignmentTbl d where d.masterDivisionTbl.divisionId="+paramVO.getMasterDivisionTbl().getDivisionId()+" and d.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+" and d.masterServiceEntityTbl.serviceEntityId="+paramVO.getMasterServiceEntityTbl().getServiceEntityId()+"").list();
			if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters 	= 	list.get(i).toString();
					else
						listOfParameters 	= 	listOfParameters+","+list.get(i).toString();  
				}
			}	
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfParameters;
	}
	/**
	 * @param paramVO
	 */
	 public void delete(DepartmentDivisionAssignmentTbl paramVO) {
		 
		 Session session = null;
		 try{
			 session = HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 Query qry					=	session.createQuery("delete from DepartmentDivisionAssignmentTbl d where d.masterDivisionTbl.divisionId="+paramVO.getMasterDivisionTbl().getDivisionId()+" and d.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+" and d.masterServiceEntityTbl.serviceEntityId="+paramVO.getMasterServiceEntityTbl().getServiceEntityId()+"");
			 qry.executeUpdate();
			 session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	 /**
		 * To get dept id from DepartmentDivisionAssignmentTbl details with serviceEntity   
	     * @param code object .
	     * @return list.
	     */
	 public ArrayList getDivtoDeptDetailsAudit(DepartmentDivisionAssignmentTbl vo) {
		 
		 ArrayList li = null;			
		 Session session 			= 	null;
		 try {
			 session = HibernateUtil.getSessionFactory().openSession();		
			 session.beginTransaction();
			 String qry       		= 	"select a.masterDepartmentTbl.deptId from DepartmentDivisionAssignmentTbl a where a.masterServiceEntityTbl.serviceEntityId ="+vo.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterLocationTbl.locationId="+vo.getMasterLocationTbl().getLocationId()+" and a.masterDivisionTbl.divisionId="+vo.getMasterDivisionTbl().getDivisionId()+"";
			 Query query            = 	session.createQuery(qry); 				
			 li 					= 	(ArrayList)query.list();
			 session.getTransaction().commit();
		 }catch (Exception e) {
			 session.getTransaction().rollback();
			 log.error(e);
		 }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return li;
	 }
	 public EntityWithPageCount searchDept(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterDepartmentTbl> screeningList = 	null;
			int size	=	0;
			Session session = null;
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterDepartmentTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.departmentCode) like '%"+searchString+"%') or (UPPER(e.departmentDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%')");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.deptId desc "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.departmentCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.departmentDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
						break;	
					case 4:
						queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.generatedBy "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.updatedBy "+sortDirection+"");
						break;	
					case 7:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;			
					case 8:
						queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
						break;
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.deptId) from MasterDepartmentTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.departmentCode) like '%"+searchString+"%') or (UPPER(e.departmentDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%')");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterDepartmentTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return new EntityWithPageCount(screeningList, size);
		}
}