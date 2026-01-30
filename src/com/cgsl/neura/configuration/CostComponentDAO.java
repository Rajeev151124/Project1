package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignCostComponentValuationClassTbl;
import com.cgsl.neura.bean.CcGlAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterCostComponentStructureTbl;
import com.cgsl.neura.bean.MasterCostComponentTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * 
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class CostComponentDAO{
	org.apache.log4j.Logger log	=	Logger.getLogger(CostComponentDAO.class);
	/**
     * @param check avalability of department for not allowing duplicate code and description .
     * @return boolean flag.
     */
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkCostComponentStructureAvailability(MasterCostComponentStructureTbl bean) {
		
		ArrayList<MasterCostComponentStructureTbl> list		=	new ArrayList<MasterCostComponentStructureTbl>();
		boolean flag=false;
		Session session = null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			if(bean.getCostComponentStructureId() != null && bean.getCostComponentStructureId()!=0){
				list		=	(ArrayList<MasterCostComponentStructureTbl>)session.createQuery("from MasterCostComponentStructureTbl m where (UPPER(m.costComponentStructureDesc)='"+bean.getCostComponentStructureDesc()+"') and m.costComponentStructureId!="+bean.getCostComponentStructureId()+"").list();
				if(list.size()>0){
					flag=true;
				}
		    }else{
		    	list			=	(ArrayList<MasterCostComponentStructureTbl>)session.createQuery("from MasterCostComponentStructureTbl m where m.costComponentStructureCode='"+bean.getCostComponentStructureCode()+"' or (UPPER(m.costComponentStructureDesc)='"+bean.getCostComponentStructureDesc()+"')").list();
				if(list.size()>0){
			    	flag=true;
			    }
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
		return flag;
	}
	/**
	 * @param vo
	 * @return MasterCostComponentStructureTbl
	 */
	public MasterCostComponentStructureTbl getCostComponentStructureDetails(MasterCostComponentStructureTbl vo){
		
		Session session  = 		null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();	
			 vo			=		(MasterCostComponentStructureTbl)session.createQuery("from MasterCostComponentStructureTbl d where d.costComponentStructureId="+vo.getCostComponentStructureId()+"").uniqueResult();
			 session.getTransaction().commit();
		}
		catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	
	/**
	 * @param code
	 * @return object
	 */
	public Object[] getCostComponentStructureDetailsAudit(String code) {
		
		ArrayList<MasterDepartmentTbl> li 	= null;
		Object[] bean 			= 	null;
		Session session 		= 	null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select d.costComponentStructureCode,d.costComponentStructureDesc from MasterCostComponentStructureTbl d where d.costComponentStructureCode='"+code+"'";
			Query query         = 	session.createQuery(qry);
			query.uniqueResult();
			li 				= 	(ArrayList)query.list();
			Iterator it 		= 	li.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
	
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkCostComponentAvailability(MasterCostComponentTbl bean) {
		
		ArrayList<MasterCostComponentTbl> list		=	new ArrayList<MasterCostComponentTbl>();
		boolean flag=false;
		Session session = null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			if(bean.getCostComponentId() != null && bean.getCostComponentId()!=0){
				list		=	(ArrayList<MasterCostComponentTbl>)session.createQuery("from MasterCostComponentTbl m where (UPPER(m.costComponentDesc)='"+bean.getCostComponentDesc()+"') and m.costComponentId!="+bean.getCostComponentId()+"").list();
				if(list.size()>0){
					flag=true;
				}
			}else{
				list			=	(ArrayList<MasterCostComponentTbl>)session.createQuery("from MasterCostComponentTbl m where m.costComponentCode='"+bean.getCostComponentCode()+"' or (UPPER(m.costComponentDesc)='"+bean.getCostComponentDesc()+"')").list();
				if(list.size()>0){
					flag=true;
				}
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
		return flag;
	}
	/**
	 * @param vo
	 * @return MasterCostComponentTbl object
	 */
	public MasterCostComponentTbl getCostComponentDetails(MasterCostComponentTbl vo){
		
		Session session  = 		null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			vo			=		(MasterCostComponentTbl)session.createQuery("from MasterCostComponentTbl d where d.costComponentId="+vo.getCostComponentId()+"").uniqueResult();
			session.getTransaction().commit();
		}
		catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	
	/**
	 * @param code
	 * @return object
	 */
	public Object[] getCostComponentDetailsAudit(String code) {
		
		ArrayList<MasterDepartmentTbl> li 	= null;
		Object[] bean 			= 	null;
		Session session 		= 	null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       	= 	"select d.masterCostComponentStructureTbl.costComponentStructureId,d.costComponentCode,d.costComponentDesc from MasterCostComponentTbl d where d.costComponentCode='"+code+"'";
			Query query         = 	session.createQuery(qry);
			query.uniqueResult();
			li 				= 	(ArrayList)query.list();
			Iterator it 		= 	li.iterator();			 
			if(it.hasNext()) {
				bean 			=	(Object[])it.next();	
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
	
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkCostCompToGLAccAssignAvailability(CcGlAccountAssignmentTbl bean) {
		
		ArrayList<CcGlAccountAssignmentTbl> list		=	new ArrayList<CcGlAccountAssignmentTbl>();
		boolean flag=false;
		Session session = null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list			=	(ArrayList<CcGlAccountAssignmentTbl>)session.createQuery("from CcGlAccountAssignmentTbl m where m.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"'").list();
			if(list.size()>0){
				flag=true;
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
		return flag;
	}
	/**
	 * @param vo
	 * @return CcGlAccountAssignmentTbl object
	 */
	public CcGlAccountAssignmentTbl getCostComponentToGlAccAssignDetails(CcGlAccountAssignmentTbl vo){
		
		Session session  = 		null;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			vo			=		(CcGlAccountAssignmentTbl)session.createQuery("from CcGlAccountAssignmentTbl d where d.ccGlAccountAssignmentId="+vo.getCcGlAccountAssignmentId()+"").uniqueResult();
			session.getTransaction().commit();
		}
		catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	/**
	 * @param vo
	 * @return flag
	 */
	public boolean checkRecordAvailability(AssignCostComponentValuationClassTbl vo){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		Session session = null;
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry		=	"from AssignCostComponentValuationClassTbl m where m.masterValuationClassTbl.valuationClassId="+vo.getMasterValuationClassTbl().getValuationClassId()+" and m.masterCostComponentTbl.costComponentId="+vo.getMasterCostComponentTbl().getCostComponentId()+" ";
			list				=	(ArrayList)session.createQuery(qry).list();
			if(list!=null && list.size()>0){
				flag=false;
			}
		}catch (Exception e){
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
	 * @param bean
	 * @return AssignCostComponentValuationClassTbl object
	 */
	public AssignCostComponentValuationClassTbl displayCostCompTOValAssign(AssignCostComponentValuationClassTbl bean){
		
		Session session = null;
		AssignCostComponentValuationClassTbl vo	=	new AssignCostComponentValuationClassTbl();
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			vo					=	(AssignCostComponentValuationClassTbl)session.createQuery(" from AssignCostComponentValuationClassTbl m where m.assignCostComponentValuationId="+bean.getAssignCostComponentValuationId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	
	public EntityWithPageCount searchCCP(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<MasterCostComponentTbl> screeningList = 	null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = 	HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostComponentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costComponentDesc) like '%"+searchString+"%') or (UPPER(e.costComponentCode) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.costComponentCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.costComponentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterCostComponentStructureTbl.costComponentStructureDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costComponentId) from MasterCostComponentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costComponentDesc) like '%"+searchString+"%') or (UPPER(e.costComponentCode) like '%"+searchString+"%') ");
				firstClause1		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostComponentTbl>) qry.list();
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
	
	public EntityWithPageCount searchCCPStructure(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterCostComponentStructureTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = 	HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCostComponentStructureTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.costComponentStructureCode) like '%"+searchString+"%') or (UPPER(e.costComponentStructureDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.costComponentStructureCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.costComponentStructureDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.costComponentStructureId) from MasterCostComponentStructureTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.costComponentStructureCode) like '%"+searchString+"%') or (UPPER(e.costComponentStructureDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCostComponentStructureTbl>) qry.list();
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
	
	public EntityWithPageCount searchCCPToGL(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<CcGlAccountAssignmentTbl> screeningList = 	null;
		Session session = null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = 	HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CcGlAccountAssignmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterCostComponentTbl.costComponentDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.masterCostComponentTbl.costComponentDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.ccGlAccountAssignmentId) from CcGlAccountAssignmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterCostComponentTbl.costComponentDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<CcGlAccountAssignmentTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	
	public EntityWithPageCount searchCCTOValAssign(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		//List<AssignCostComponentValuationClassTbl> screeningList = 	null;
		List<AssignCostComponentValuationClassTbl> screeningList = 	null;
		List<AssignCostComponentValuationClassTbl> screeningListSize = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = 	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from AssignCostComponentValuationClassTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterGlAccountTblByValuationGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByValuationGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterValuationClassTbl.valuationClassDesc) like '%"+searchString+"%') or (UPPER(e.masterCostComponentTbl.costComponentDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCostComponentGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCostComponentGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterValuationClassTbl.valuationClassDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterGlAccountTblByValuationGlAccountId.glAccountShortDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterGlAccountTblByValuationGlAccountId.glAccountCode "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterCostComponentTbl.costComponentDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterGlAccountTblByCostComponentGlAccountId.glAccountShortDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterGlAccountTblByCostComponentGlAccountId.glAccountCode "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("from AssignCostComponentValuationClassTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterGlAccountTblByValuationGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByValuationGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterValuationClassTbl.valuationClassDesc) like '%"+searchString+"%') or (UPPER(e.masterCostComponentTbl.costComponentDesc) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCostComponentGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCostComponentGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			/*Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<AssignCostComponentValuationClassTbl>) qry.list();
			session.getTransaction().commit();*/
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AssignCostComponentValuationClassTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}