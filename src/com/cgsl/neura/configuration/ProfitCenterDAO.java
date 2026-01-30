package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterProfitCenterGroupTbl;
import com.cgsl.neura.bean.MasterProfitCenterHierarchyTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.ProfitCenterAssignmentTbl;
import com.cgsl.neura.bean.ProfitCenterGroupAssignmentTbl;
import com.cgsl.neura.bean.ProfitCenterHierarchyAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class ProfitCenterDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(ProfitCenterDAO.class);
	
	// Profit Center Hierarchy

	/**
     * To Check Profit Center Hierarchy Available with code and description
     * @param bean MasterProfitCenterHierarchyTbl
     * @return ArrayList.
     */
	public  boolean checkAvailableProfitCenterHierarchy(MasterProfitCenterHierarchyTbl bean) {
		
		boolean flag     =   false;
		Session session  =   null;
		ArrayList list 	 = 	new ArrayList();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getProfitCenterHierarchyCode().toUpperCase();
			String description		= 	bean.getProfitCenterHierarchyDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getProfitCenterHierarchyId()!= null){
                 qry.append(" select profitCenterHierarchyId from MasterProfitCenterHierarchyTbl e where ((UPPER(e.profitCenterHierarchyCode)='"+ code+"') or (UPPER(e.profitCenterHierarchyDesc)='"+description+"')) and e.profitCenterHierarchyId !="+bean.getProfitCenterHierarchyId()+" ");		
			}else{
			     qry.append("select profitCenterHierarchyId from MasterProfitCenterHierarchyTbl e where (UPPER(e.profitCenterHierarchyCode)='"+ code+"') or (UPPER(e.profitCenterHierarchyDesc)='"+description+"') ");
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
     * To Display ProfitCenterHierarchy based on profitCenterHierarchyId
     * @param profitCenterHierarchyId integer
     * @return ArrayList.
     */
	public ArrayList<MasterProfitCenterHierarchyTbl> displayProfitCenterHierarchy(int profitCenterHierarchyId)	{
		
		ArrayList<MasterProfitCenterHierarchyTbl> list 	=	new ArrayList<MasterProfitCenterHierarchyTbl>();
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterProfitCenterHierarchyTbl where profitCenterHierarchyId='"+profitCenterHierarchyId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterProfitCenterHierarchyTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * To get ProfitCenterHierarchy details from Audit using Profit Center Hierarchy code
     * @param profitCenterHierarchyCode String .
     * @return Object.
     */
	public Object[] getProfitCenterHierarchyDetailsAudit(String profitCenterHierarchyCode) {
		
		ArrayList<MasterProfitCenterHierarchyTbl> list 	= 	null;
		Object[] bean 									= 	null;
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select p.profitCenterHierarchyCode,p.profitCenterHierarchyDesc from MasterProfitCenterHierarchyTbl p where p.profitCenterHierarchyCode='"+profitCenterHierarchyCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
		return bean;
	}
	
	// Profit Center Hierarchy to Group Assignment Methods
	
	/**
	 * To Search Profit Center Hierarchies assigned to Group
     * @param assignBean ProfitCenterHierarchyAssignmentTbl .
     * @return String.
     */
	public String searchPchToGroupAssign(ProfitCenterHierarchyAssignmentTbl assignBean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfPchs 		= 	"";
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId from ProfitCenterHierarchyAssignmentTbl p where p.masterGroupTbl.groupId = "+assignBean.getMasterGroupTbl().getGroupId()+"").list();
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
		}catch(Exception e){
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
	 * To delete the Assignment from table
	 * @param assignBean ProfitCenterHierarchyAssignmentTbl .
     */
	public void deletePchToGroupAssign(ProfitCenterHierarchyAssignmentTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from ProfitCenterHierarchyAssignmentTbl p where p.masterGroupTbl.groupId = "+assignBean.getMasterGroupTbl().getGroupId()+"");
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

	// Profit Center Group
	
	/**
     * To Check Profit Center Group Available with code and description
     * @param bean MasterProfitCenterGroupTbl
     * @return ArrayList.
     */
	public ArrayList<MasterProfitCenterGroupTbl> checkAvailableProfitCenterGroup(MasterProfitCenterGroupTbl bean) {
		
		ArrayList<MasterProfitCenterGroupTbl> list 	= 	new ArrayList<MasterProfitCenterGroupTbl>();
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String pcgDesc 		= 	bean.getProfitCenterGroupDesc().toUpperCase();
			String qry			=	"";
			if(bean.getProfitCenterGroupId() != null && bean.getProfitCenterGroupId() != 0) {
				qry				=	"from MasterProfitCenterGroupTbl where (UPPER(profitCenterGroupDesc)='"+pcgDesc+"') and profitCenterGroupId !="+bean.getProfitCenterGroupId()+"";
			} else {
				qry				=	"from MasterProfitCenterGroupTbl where profitCenterGroupCode='"+bean.getProfitCenterGroupCode()+"' or (UPPER(profitCenterGroupDesc)='"+pcgDesc+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterProfitCenterGroupTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
     * To Display ProfitCenterGroup based on profitCenterGroupId
     * @param profitCenterHierarchyId integer
     * @return ArrayList.
     */
	public ArrayList<MasterProfitCenterGroupTbl> displayProfitCenterGroup(int profitCenterGroupId)	{
		
		ArrayList<MasterProfitCenterGroupTbl> list 	=	new ArrayList<MasterProfitCenterGroupTbl>();
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterProfitCenterGroupTbl where profitCenterGroupId='"+profitCenterGroupId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterProfitCenterGroupTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * To get ProfitCenterGroup details from Audit using Profit Center Group code
     * @param profitCenterGroupCode String .
     * @return Object.
     */
	public Object[] getProfitCenterGroupDetailsAudit(String profitCenterGroupCode) {
		
		ArrayList<MasterProfitCenterGroupTbl> list 	= 	null;
		Object[] bean 								= 	null;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select p.profitCenterGroupCode,p.profitCenterGroupDesc from MasterProfitCenterGroupTbl p where p.profitCenterGroupCode='"+profitCenterGroupCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
		return bean;
	}
	
	// Profit Center Group to Profit Center Hierarchy Assignment Methods

	/**
	 * To check whether the Profit Center Group is assigned to Profit Center Hierarchy or not
     * @param assignBean ProfitCenterHierarchyAssignmentTbl .
     * @return boolean.
     */
	public boolean isPcgAssignedToPch(ProfitCenterGroupAssignmentTbl assignBean) {
		
		boolean isAssign		=	false;
		ArrayList<ProfitCenterGroupAssignmentTbl> list 	= 	new ArrayList<ProfitCenterGroupAssignmentTbl>();
		Session session  								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from ProfitCenterGroupAssignmentTbl p where p.masterProfitCenterGroupTbl.profitCenterGroupId="+assignBean.getMasterProfitCenterGroupTbl().getProfitCenterGroupId()+"";
			Query objqry	 	= 	session.createQuery(qry);
			list 				=	(ArrayList<ProfitCenterGroupAssignmentTbl>) objqry.list();
			if(list.size() > 0) {
				isAssign 		= 	true;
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
		return isAssign;
	}
	
	/**
	 * To Search Profit Center Groups assigned to Profit Center Hierarchy 
     * @param assignBean ProfitCenterGroupAssignmentTbl .
     * @return String.
     */
	public String searchPcgToPchAssign(ProfitCenterGroupAssignmentTbl assignBean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfPchs 		= 	"";
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select p.masterProfitCenterGroupTbl.profitCenterGroupId from ProfitCenterGroupAssignmentTbl p where p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId = "+assignBean.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()+"").list();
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
		}catch(Exception e){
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
	 * To delete the Assignment from table
	 * @param assignBean ProfitCenterGroupAssignmentTbl .
     */
	public void deletePcgToPchAssign(ProfitCenterGroupAssignmentTbl assignBean) {
		
		Session session 		= 	null;
		try {
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from ProfitCenterGroupAssignmentTbl p where p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId = "+assignBean.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()+"");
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
	// Profit Center 	
		/**
	     * To Check Profit Center Available with code and description
	     * @param bean MasterProfitCenterTbl
	     * @return ArrayList.
	     */
		public ArrayList<MasterProfitCenterTbl> checkAvailableProfitCenter(MasterProfitCenterTbl bean) {
			
			ArrayList<MasterProfitCenterTbl> list 	= 	new ArrayList<MasterProfitCenterTbl>();
			Session session  						=	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String pcShortDesc 		= 	bean.getProfitCenterShortDesc().toUpperCase();
				String qry			=	"";
				if(bean.getProfitCenterId() != null && bean.getProfitCenterId() != 0) {
					qry				=	"from MasterProfitCenterTbl where (UPPER(profitCenterShortDesc)='"+pcShortDesc+"') and profitCenterId !="+bean.getProfitCenterId()+"";
				} else {
					qry				=	"from MasterProfitCenterTbl where profitCenterCode='"+bean.getProfitCenterCode()+"' or (UPPER(profitCenterShortDesc)='"+pcShortDesc+"')";
				}
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterProfitCenterTbl>) objqry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return list;	
		}
		public ArrayList<MasterProfitCenterTbl> displayProfitCenter(int profitCenterId)	{
			
			ArrayList<MasterProfitCenterTbl> list 	=	new ArrayList<MasterProfitCenterTbl>();
			Session session  						=	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				String qry 			= 	"from MasterProfitCenterTbl where profitCenterId='"+profitCenterId+"'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterProfitCenterTbl>) objqry.list();
				session.getTransaction().commit();
			} catch (Exception e) {	
				e.printStackTrace();
				log.error(e);
			}
			return list;	
		}
		
		public boolean checkRecordAvailability(ProfitCenterAssignmentTbl paramVO ) {
			ArrayList list= null;
			Session session = null;
			boolean isexist=false;
			try {
			 session = HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();	
			 list=(ArrayList)session.createQuery("from  ProfitCenterAssignmentTbl p where p.masterProfitCenterGroupTbl.profitCenterGroupId="+paramVO.getMasterProfitCenterGroupTbl().getProfitCenterGroupId()+"and p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId="+paramVO.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()+" and p.masterServiceEntityTbl.serviceEntityId="+paramVO.getMasterServiceEntityTbl().getServiceEntityId()+" and p.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+"").list();
			 if(list.size()>0)
	                isexist=true;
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
		public String searchPcToPcgAssign(ProfitCenterAssignmentTbl bean) {
			
			ArrayList<Object> list 	= 	new ArrayList<Object>();
			String listOfPchs 		= 	"";
			Session session  		=	HibernateUtil.getSessionFactory().openSession();
			try {	
				session.beginTransaction();
				list				=	(ArrayList<Object>)session.createQuery("select p.masterProfitCenterTbl.profitCenterId from ProfitCenterAssignmentTbl p where p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId = "+bean.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()+" and p.masterProfitCenterGroupTbl.profitCenterGroupId="+bean.getMasterProfitCenterGroupTbl().getProfitCenterGroupId()+" and p.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and p.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+"").list();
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
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return listOfPchs;
		}
		public boolean deleteProfitCenterAssign(ProfitCenterAssignmentTbl paramVO) {
			boolean flag=false;
			Session session = null;
			try{
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();	
				session.createQuery("delete from  ProfitCenterAssignmentTbl p where p.masterProfitCenterGroupTbl.profitCenterGroupId="+paramVO.getMasterProfitCenterGroupTbl().getProfitCenterGroupId()+"and p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId="+paramVO.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()+" and p.masterServiceEntityTbl.serviceEntityId="+paramVO.getMasterServiceEntityTbl().getServiceEntityId()+" and p.masterLocationTbl.locationId="+paramVO.getMasterLocationTbl().getLocationId()+" ").executeUpdate();
				flag=true;
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
				flag	=	false;
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return flag;
		}
		
		public EntityWithPageCount searchPCG(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterProfitCenterGroupTbl> screeningList 	= 	null;
			int size										=	0;
			Session session  								=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterProfitCenterGroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.profitCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.profitCenterGroupDesc) like '%"+searchString+"%') ");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.profitCenterGroupCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.profitCenterGroupDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by e.generatedBy "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.updatedBy "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.profitCenterGroupId) from MasterProfitCenterGroupTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.profitCenterGroupCode) like '%"+searchString+"%') or (UPPER(e.profitCenterGroupDesc) like '%"+searchString+"%') ");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterProfitCenterGroupTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return new EntityWithPageCount(screeningList,size);
		}
		
		public EntityWithPageCount searchPCH(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterProfitCenterHierarchyTbl> screeningList 	= 	null;
			int size											=	0;
			Session session  									=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterProfitCenterHierarchyTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.profitCenterHierarchyCode) like '%"+searchString+"%') or (UPPER(e.profitCenterHierarchyDesc) like '%"+searchString+"%') ");
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.profitCenterHierarchyCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.profitCenterHierarchyDesc "+sortDirection+"");
						break;
					case 3:
						queryBuf.append(" order by e.generatedBy "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.updatedBy "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.profitCenterHierarchyId) from MasterProfitCenterHierarchyTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.profitCenterHierarchyCode) like '%"+searchString+"%') or (UPPER(e.profitCenterHierarchyDesc) like '%"+searchString+"%') ");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterProfitCenterHierarchyTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				e.printStackTrace();
				log.error(e);
			}
			return new EntityWithPageCount(screeningList, size);
		}
		
		public EntityWithPageCount searchPC(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			
			List<MasterProfitCenterTbl> screeningList 	= 	null;
			int size									=	0;
			Session session  							=	HibernateUtil.getSessionFactory().openSession();
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterProfitCenterTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" (UPPER(e.profitCenterCode) like '%"+searchString+"%') or (UPPER(e.profitCenterShortDesc) like '%"+searchString+"%')");// or (UPPER(e.profitCenterLongDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterControlAreaTbl.controlAreaDesc) like '%"+searchString+"%')
					firstClause 		= 	false;
				}
				
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.profitCenterId desc "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.profitCenterShortDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.profitCenterCode "+sortDirection+"");
						break;						
				}
				StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.profitCenterId) from MasterProfitCenterTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					queryBuf1.append(" (UPPER(e.profitCenterCode) like '%"+searchString+"%') or (UPPER(e.profitCenterShortDesc) like '%"+searchString+"%')");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				String query	=	queryBuf.toString();
				Query qry		=	session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList 	= 	(List<MasterProfitCenterTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e){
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