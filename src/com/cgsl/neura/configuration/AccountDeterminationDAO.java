package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterAccountDeterminationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Jan 1, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})

public class AccountDeterminationDAO {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(AccountDeterminationDAO.class);
	/**
	 * @param vo
	 * @return flag
	 */
	public boolean checkRecordAvailability(MasterAccountDeterminationTbl vo){
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from MasterAccountDeterminationTbl m where m.masterTransactionTypesTbl.transactionTypeId="+vo.getMasterTransactionTypesTbl().getTransactionTypeId()+" and m.masterGroupTbl.groupId="+vo.getMasterGroupTbl().getGroupId()+" and m.masterServiceEntityTbl.serviceEntityId="+vo.getMasterServiceEntityTbl().getServiceEntityId()+" and m.masterLocationTbl.locationId="+vo.getMasterLocationTbl().getLocationId()+" and m.chartOfAccountsTbl.chartOfAccountsId="+vo.getChartOfAccountsTbl().getChartOfAccountsId()+" and m.masterPatientcategoryTbl.patientCategoryId="+vo.getMasterPatientcategoryTbl().getPatientCategoryId()+" and m.masterDocumentTypeTbl.documentTypeId="+vo.getMasterDocumentTypeTbl().getDocumentTypeId()+"";
		  	  
			  list				=	(ArrayList)session.createQuery(qry).list();
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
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
	 * @param bean
	 * @return MasterAccountDeterminationTbl object
	 */
	public MasterAccountDeterminationTbl displayAccountDetermination(MasterAccountDeterminationTbl bean){
		
		MasterAccountDeterminationTbl vo	=	new MasterAccountDeterminationTbl();
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			  session.beginTransaction();
			  vo					=	(MasterAccountDeterminationTbl)session.createQuery(" from MasterAccountDeterminationTbl m where m.masterAccountDeterminationId="+bean.getMasterAccountDeterminationId()+"").uniqueResult();
			  session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			 session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vo;
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterAccountDeterminationTbl> screeningList = 	null;
		int size	=	0;
		Session session  =	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterAccountDeterminationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterGroupTbl.groupDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.chartOfAccountsTbl.chartOfAccountsDesc) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.masterDocumentTypeTbl.documentTypeDesc) like '%"+searchString+"%')or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%')or (UPPER(e.creditPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.debitPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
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
					queryBuf.append(" order by e.chartOfAccountsTbl.chartOfAccountsDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterDocumentTypeTbl.documentTypeDesc "+sortDirection+"");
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
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.masterAccountDeterminationId) from MasterAccountDeterminationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%') or (UPPER(e.masterGroupTbl.groupDesc) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%') or (UPPER(e.chartOfAccountsTbl.chartOfAccountsDesc) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.masterDocumentTypeTbl.documentTypeDesc) like '%"+searchString+"%')or (UPPER(e.masterTransactionTypesTbl.transactionTypeDesc) like '%"+searchString+"%')or (UPPER(e.creditPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByCreditGlAccountId.glAccountShortDesc) like '%"+searchString+"%') or (UPPER(e.debitPostingKey) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountCode) like '%"+searchString+"%') or (UPPER(e.masterGlAccountTblByDebitGlAccountId.glAccountShortDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterAccountDeterminationTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
}