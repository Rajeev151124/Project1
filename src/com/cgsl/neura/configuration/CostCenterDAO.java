package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CcGroupHierarchyAssignmentTbl;
import com.cgsl.neura.bean.CcHierarchyGroupAssignmentTbl;
import com.cgsl.neura.bean.CostCenterAssignmentTbl;
import com.cgsl.neura.bean.MasterCostCenterGroupTbl;
import com.cgsl.neura.bean.MasterCostCenterHierarchyTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class CostCenterDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CostCenterDAO.class);
	Utility util 							= 	Utility.getInstance();
	// Cost Center Hierarchy

	/**
     * To Check Cost Center Hierarchy Available with code and description
     * @param bean MasterCostCenterHierarchyTbl
     * @return ArrayList.
     */
	public ArrayList<MasterCostCenterHierarchyTbl> checkAvailableCostCenterHierarchy(MasterCostCenterHierarchyTbl bean) {
		
		Session session = null;
		ArrayList<MasterCostCenterHierarchyTbl> list 	= 	new ArrayList<MasterCostCenterHierarchyTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String cchDesc 		= 	bean.getCostCenterHierarchyDesc().toUpperCase();
			String qry			=	"";
			if(bean.getCostCenterHierarchyId() != null && bean.getCostCenterHierarchyId() != 0) {
				qry				=	"from MasterCostCenterHierarchyTbl where (UPPER(costCenterHierarchyDesc)='"+cchDesc+"') and costCenterHierarchyId !="+bean.getCostCenterHierarchyId()+"";
			} else {
				qry				=	"from MasterCostCenterHierarchyTbl where costCenterHierarchyCode='"+bean.getCostCenterHierarchyCode()+"' or (UPPER(costCenterHierarchyDesc)='"+cchDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCostCenterHierarchyTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
     * To Display CostCenterHierarchy based on costCenterHierarchyId
     * @param costCenterHierarchyId integer
     * @return ArrayList.
     */
	public ArrayList<MasterCostCenterHierarchyTbl> displayCostCenterHierarchy(int costCenterHierarchyId)	{
		
		Session session = null;
		ArrayList<MasterCostCenterHierarchyTbl> list 	=	new ArrayList<MasterCostCenterHierarchyTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterCostCenterHierarchyTbl where costCenterHierarchyId='"+costCenterHierarchyId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCostCenterHierarchyTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To get CostCenterHierarchy details from Audit using Cost Center Hierarchy code
     * @param costCenterHierarchyCode String .
     * @return Object.
     */
	public Object[] getCostCenterHierarchyDetailsAudit(String costCenterHierarchyCode) {
		
		ArrayList<MasterCostCenterHierarchyTbl> list 	= null;
		Object[] bean 			= 	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select c.costCenterHierarchyCode,c.costCenterHierarchyDesc from MasterCostCenterHierarchyTbl c where c.costCenterHierarchyCode='"+costCenterHierarchyCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	// Cost Center Hierarchy to Group Assignment Methods
	
	/**
	 * To Search Cost Center Hierarchies assigned to Group
     * @param assignBean CcHierarchyGroupAssignmentTbl .
     * @return String.
     */
	public String searchCchToGroupAssign(CcHierarchyGroupAssignmentTbl assignBean) {
		
		Session session = null;
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfCchs 		= 	"";
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select c.masterCostCenterHierarchyTbl.costCenterHierarchyId from CcHierarchyGroupAssignmentTbl c where c.masterGroupTbl.groupId = "+assignBean.getMasterGroupTbl().getGroupId()+"").list();
			if(list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0) {
						listOfCchs	= 	list.get(i).toString();
					} else {
						listOfCchs = 	listOfCchs+","+list.get(i).toString();  
					}
				}
			}
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfCchs;
	}
	
	/**
	 * To delete the Assignment from table
	 * @param assignBean CcHierarchyGroupAssignmentTbl .
     */
	public void deleteCchToGroupAssign(CcHierarchyGroupAssignmentTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from CcHierarchyGroupAssignmentTbl c where c.masterGroupTbl.groupId = "+assignBean.getMasterGroupTbl().getGroupId()+"");
			qry.executeUpdate();
			session.getTransaction().commit();		
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	} 

	// Cost Center Group
	
	/**
     * To Check Cost Center Group Available with code and description
     * @param bean MasterCostCenterGroupTbl
     * @return ArrayList.
     */
	public boolean checkAvailableCostCenterGroup(MasterCostCenterGroupTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getCostCenterGroupCode().toUpperCase();
			String description		= 	bean.getCostCenterGroupDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getCostCenterGroupId()!= null){
                 qry.append(" select costCenterGroupId from MasterCostCenterGroupTbl e where ((UPPER(e.costCenterGroupCode)='"+ code+"') or (UPPER(e.costCenterGroupDesc)='"+description+"')) and e.costCenterGroupId !="+bean.getCostCenterGroupId()+" ");		
			}else{
			     qry.append("select costCenterGroupId from MasterCostCenterGroupTbl e where (UPPER(e.costCenterGroupCode)='"+ code+"') or (UPPER(e.costCenterGroupDesc)='"+description+"') ");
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
     * To Display CostCenterGroup based on costCenterGroupId
     * @param costCenterHierarchyId integer
     * @return ArrayList.
     */
	public ArrayList<MasterCostCenterGroupTbl> displayCostCenterGroup(int costCenterGroupId)	{
		
		Session session = null;
		ArrayList<MasterCostCenterGroupTbl> list 	=	new ArrayList<MasterCostCenterGroupTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterCostCenterGroupTbl where costCenterGroupId='"+costCenterGroupId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCostCenterGroupTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To get CostCenterGroup details from Audit using Cost Center Group code
     * @param costCenterGroupCode String .
     * @return Object.
     */
	public Object[] getCostCenterGroupDetailsAudit(String costCenterGroupCode) {
		
		ArrayList<MasterCostCenterGroupTbl> list 	= null;
		Session session = null;
		Object[] bean 			= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select c.costCenterGroupCode,c.costCenterGroupDesc from MasterCostCenterGroupTbl c where c.costCenterGroupCode='"+costCenterGroupCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	// Cost Center Group to Cost Center Hierarchy Assignment Methods

	/**
	 * To check whether the Cost Center Group is assigned to Cost Center Hierarchy or not
     * @param assignBean CcHierarchyGroupAssignmentTbl .
     * @return boolean.
     */
	public boolean isCcgAssignedToCch(CcGroupHierarchyAssignmentTbl assignBean) {
		
		Session session = null;
		boolean isAssign		=	false;
		ArrayList<CcGroupHierarchyAssignmentTbl> list 	= 	new ArrayList<CcGroupHierarchyAssignmentTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from CcGroupHierarchyAssignmentTbl c where c.masterCostCenterGroupTbl.costCenterGroupId="+assignBean.getMasterCostCenterGroupTbl().getCostCenterGroupId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<CcGroupHierarchyAssignmentTbl>) objqry.list();
			if(list.size() > 0) {
				isAssign 		= 	true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return isAssign;
	}
	
	/**
	 * To Search Cost Center Groups assigned to Cost Center Hierarchy 
     * @param assignBean CcGroupHierarchyAssignmentTbl .
     * @return String.
     */
	public String searchCcgToCchAssign(CcGroupHierarchyAssignmentTbl assignBean) {
		
		Session session = null;
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfCchs 		= 	"";
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select c.masterCostCenterGroupTbl.costCenterGroupId from CcGroupHierarchyAssignmentTbl c where c.masterCostCenterHierarchyTbl.costCenterHierarchyId = "+assignBean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()+"").list();
			if(list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0) {
						listOfCchs	= 	list.get(i).toString();
					} else {
						listOfCchs = 	listOfCchs+","+list.get(i).toString();  
					}
				}
			}
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfCchs;
	}
	
	/**
	 * To delete the Assignment from table
	 * @param assignBean CcGroupHierarchyAssignmentTbl .
     */
	public void deleteCcgToCchAssign(CcGroupHierarchyAssignmentTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from CcGroupHierarchyAssignmentTbl c where c.masterCostCenterHierarchyTbl.costCenterHierarchyId = "+assignBean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()+"");
			qry.executeUpdate();
			session.getTransaction().commit();		
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	
	
	// Cost Center Methods
	
	/**
	 * author Anil Kumar.T
	 * @param bean
	 * @return list
	 */
	public ArrayList<MasterCostCenterTbl> checkAvailableCostCenter(MasterCostCenterTbl bean) {
		
		Session session = null;
		ArrayList<MasterCostCenterTbl> list 	= 	new ArrayList<MasterCostCenterTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String cchDesc 		= 	bean.getCostCenterShortDesc().toUpperCase();
			String qry			=	"";
			if(bean.getCostCenterId() != null && bean.getCostCenterId() != 0) {
				qry				=	"from MasterCostCenterTbl where (UPPER(costCenterShortDesc)='"+cchDesc+"') and costCenterId !="+bean.getCostCenterId()+"";
			} else {
				qry				=	"from MasterCostCenterTbl where costCenterCode='"+bean.getCostCenterCode()+"' or (UPPER(costCenterShortDesc)='"+cchDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCostCenterTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	/**
	 * author Anil Kumar.T
	 * @param costCenterId
	 * @return cost center object
	 */
	public MasterCostCenterTbl displayCostCenter(int costCenterId)	{
		
		Session session = null;
		MasterCostCenterTbl cost 	=	new MasterCostCenterTbl();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			cost				=	(MasterCostCenterTbl)session.createQuery("from MasterCostCenterTbl where costCenterId='"+costCenterId+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return cost;	
	}
	//Cost Center to Cost Center group Assignment
	/**
	 *  author Anil Kumar.T
	 * @param bean
	 * @return isExist
	 */
	public boolean checkRecordAvailabilityForCostCenterAssignment(CostCenterAssignmentTbl bean ) {
		ArrayList list			= 	null;
		Session session 		= 	null;
		boolean isexist			=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry			=	"from CostCenterAssignmentTbl c where c.masterCostCenterHierarchyTbl.costCenterHierarchyId="+bean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()+" and c.masterCostCenterGroupTbl.costCenterGroupId="+bean.getMasterCostCenterGroupTbl().getCostCenterGroupId()+" and c.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and c.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+"";
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list.size()>0)
				isexist=true;
			session.getTransaction().commit();  
		}catch(Exception e){
			isexist=false;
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
	 *  author Anil Kumar.T
	 * @param bean
	 * @return list
	 */
	public String searchCostCenterToCcGroupgAssign(CostCenterAssignmentTbl bean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		Session session = null;
		String listOfPchs 		= 	"";
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select c.masterCostCenterTbl.costCenterId from CostCenterAssignmentTbl c where c.masterCostCenterHierarchyTbl.costCenterHierarchyId="+bean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()+" and c.masterCostCenterGroupTbl.costCenterGroupId="+bean.getMasterCostCenterGroupTbl().getCostCenterGroupId()+" and c.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and c.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+"").list();
			if(list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0) {
						listOfPchs	= 	list.get(i).toString();
					} else {
						listOfPchs = 	listOfPchs+","+list.get(i).toString();  
					}
				}
			}
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfPchs;
	}
	/**
	 *  author Anil Kumar.T
	 * @param bean
	 * @return
	 */
	public boolean deleteCostCenterAssign(CostCenterAssignmentTbl bean) {
		
		boolean flag			=	false;
		Session session			= 	null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from  CostCenterAssignmentTbl c where c.masterCostCenterHierarchyTbl.costCenterHierarchyId="+bean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()+" and c.masterCostCenterGroupTbl.costCenterGroupId="+bean.getMasterCostCenterGroupTbl().getCostCenterGroupId()+" and c.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and c.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+" ").executeUpdate();
			flag				=	true;
			session.getTransaction().commit();
		}catch(Exception e){
			flag				=	false;
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public EntityWithPageCount searchCCG(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterCostCenterGroupTbl> screeningList = 	null;
		Session session = null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostCenterGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.costCenterGroupDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.costCenterGroupCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.costCenterGroupDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costCenterGroupId) from MasterCostCenterGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.costCenterGroupDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostCenterGroupTbl>) qry.list();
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
	
	public EntityWithPageCount searchCCH(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<MasterCostCenterHierarchyTbl> screeningList = 	null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostCenterHierarchyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costCenterHierarchyCode) like '%"+searchString+"%') or (UPPER(e.costCenterHierarchyDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.costCenterHierarchyCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.costCenterHierarchyDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costCenterHierarchyId) from MasterCostCenterHierarchyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costCenterHierarchyCode) like '%"+searchString+"%') or (UPPER(e.costCenterHierarchyDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostCenterHierarchyTbl>) qry.list();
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
	public EntityWithPageCount searchCC1(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<MasterCostCenterTbl> screeningList = 	null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostCenterTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costCenterCode) like '%"+searchString+"%') or (UPPER(e.costCenterShortDesc) like '%"+searchString+"%')"); // or (UPPER(e.masterCostCenterHierarchyTbl.costCenterHierarchyDesc) like '%"+searchString+"%') or (UPPER(e.masterProfitCenterTbl.profitCenterShortDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%')
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.costCenterId desc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.costCenterShortDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterControlAreaTbl.controlAreaDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterCostCenterHierarchyTbl.costCenterHierarchyDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterProfitCenterTbl.profitCenterShortDesc "+sortDirection+"");
					break;
				default :
					queryBuf.append(" order by e.costCenterId desc "+sortDirection+"");
					break;
					
						
					
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costCenterId) from MasterCostCenterTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costCenterCode) like '%"+searchString+"%') or (UPPER(e.costCenterShortDesc) like '%"+searchString+"%')"); // or (UPPER(e.masterCostCenterHierarchyTbl.costCenterHierarchyDesc) like '%"+searchString+"%') or (UPPER(e.masterProfitCenterTbl.profitCenterShortDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%')
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostCenterTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchCCG1(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterCostCenterGroupTbl> screeningList = 	null;
		Session session = null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostCenterGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.costCenterGroupDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.costCenterGroupCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.costCenterGroupDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costCenterGroupId) from MasterCostCenterGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.costCenterGroupDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostCenterGroupTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
}