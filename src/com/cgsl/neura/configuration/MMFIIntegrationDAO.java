package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Jan 1, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class MMFIIntegrationDAO {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MMFIIntegrationDAO.class);
	/**
	 * @param vo
	 * @return flag
	 */
	public boolean checkRecordAvailability(MasterMmfiIntegrationTbl vo){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		Session session = null;
		  try{
			  session = HibernateUtil.getSessionFactory().openSession();
			  session.beginTransaction();
			  String qry		=	"from MasterMmfiIntegrationTbl m where m.masterTransactionTypesTbl.transactionTypeId="+vo.getMasterTransactionTypesTbl().getTransactionTypeId()+" and m.masterGroupTbl.groupId="+vo.getMasterGroupTbl().getGroupId()+" and m.masterLocationTbl.locationId="+vo.getMasterLocationTbl().getLocationId()+" and m.masterMovementTypeTbl.movementTypeId="+vo.getMasterMovementTypeTbl().getMovementTypeId()+" and m.masterAccountKeyTbl.accountKeyId="+vo.getMasterAccountKeyTbl().getAccountKeyId()+"";
		  	  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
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
	 * @return MasterMmfiIntegrationTbl object
	 */
	public MasterMmfiIntegrationTbl displayMMFIIntegration(MasterMmfiIntegrationTbl bean){
		
		MasterMmfiIntegrationTbl vo	=	new MasterMmfiIntegrationTbl();
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			vo					=	(MasterMmfiIntegrationTbl)session.createQuery(" from MasterMmfiIntegrationTbl m where m.mmfiIntegrationId="+bean.getMmfiIntegrationId()+"").uniqueResult();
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterMmfiIntegrationTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMmfiIntegrationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterGroupTbl.groupDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterValuationClassTbl.valuationClassDesc) like '%"+searchString+"%') or (UPPER(e.masterMovementTypeTbl.movementTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountKeyTbl.accountKeyDesc) like '%"+searchString+"%')or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%')or (UPPER(e.creditPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.debitPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterGroupTbl.groupDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterValuationClassTbl.valuationClassDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterMovementTypeTbl.movementTypeDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterAccountKeyTbl.accountKeyDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.masterTransactionTypesTbl.transactionTypeDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.creditPostingKey "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.masterGlAccountTblByCreditGlAccountId.glAccountCode "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.masterGlAccountTblByCreditGlAccountId.glAccountShortDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.debitPostingKey "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by e.masterGlAccountTblByDebitGlAccountId.glAccountCode "+sortDirection+""); 
					break;
				case 13:
					queryBuf.append(" order by e.masterGlAccountTblByDebitGlAccountId.glAccountShortDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.mmfiIntegrationId) from MasterMmfiIntegrationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterGroupTbl.groupDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.masterValuationClassTbl.valuationClassDesc) like '%"+searchString+"%') or (UPPER(e.masterMovementTypeTbl.movementTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterAccountKeyTbl.accountKeyDesc) like '%"+searchString+"%')or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%')or (UPPER(e.creditPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.debitPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterMmfiIntegrationTbl>) qry.list();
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