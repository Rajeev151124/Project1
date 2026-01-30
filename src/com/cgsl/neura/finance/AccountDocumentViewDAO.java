package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.AccountDocumentVO;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.TransactionHeaderTbl;
import com.cgsl.neura.bean.TransactionItemTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
/**
 * Feb 6, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class AccountDocumentViewDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(AccountDocumentViewDAO.class);
	Utility   util                				= 	Utility.getInstance();
	/**
	 * @param dfromDate
	 * @param dtoDate
	 * @param pfromDate
	 * @param ptoDate
	 * @return list
	 */
	public ArrayList search(Date dfromDate,Date dtoDate,Date pfromDate,Date ptoDate,String dateFormat){
		
		ArrayList list							=	new ArrayList();
		ArrayList tranList						=	new ArrayList();
		ArrayList mmfiList						=	new ArrayList();		 
		boolean firstClause 					= 	true;
		SimpleDateFormat sdf					=	new SimpleDateFormat(dateFormat);
		SimpleDateFormat dsdf					=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat tsdf					=	new SimpleDateFormat("dd/MM/yyyy");
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("from TransactionHeaderTbl c");
			if(dfromDate!=null && dtoDate!=null){
				queryBuf.append(" where c.documentDate between '"+sdf.format(dfromDate)+"' and '"+sdf.format(dtoDate)+"'");
			    firstClause 					= 	false;
			}
			if(pfromDate!=null && ptoDate!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.postingDate between '"+sdf.format(pfromDate)+"' and '"+sdf.format(ptoDate)+"'");
				firstClause 					= 	false;
			}
			String hqlQuery 					= 	queryBuf.toString();
			tranList							=	(ArrayList)session.createQuery(hqlQuery).list();
			Iterator it							=	tranList.iterator();
			while(it.hasNext()){
				TransactionHeaderTbl tran		=	(TransactionHeaderTbl)it.next();
				AccountDocumentVO vo			=	new AccountDocumentVO();
				vo.setDocumentNo(tran.getDocumentNo());
				vo.setFiscalYear(tran.getFiscalYear());
				vo.setServiceEntityName(tran.getMasterServiceEntityTbl().getServiceEntityDesc());
				vo.setPostingDateFrom(tsdf.format(tran.getPostingDate()));
				vo.setDocumentDateFrom(tsdf.format(tran.getDocumentDate()));
				list.add(vo);
			}
			boolean secondClause 				= 	true;
			StringBuffer query  				= 	new StringBuffer("select c.documentId,c.fiscalYear,c.documentDate,c.postingDate,c.masterServiceEntityTbl.serviceEntityDesc from MmfiTransactionPostingTbl c");
			if(dfromDate!=null && dtoDate!=null){
				query.append(" where c.documentDate between '"+sdf.format(dfromDate)+"' and '"+sdf.format(dtoDate)+"'");
				secondClause 					= 	false;
			}
			if(pfromDate!=null && ptoDate!=null){
				query.append(secondClause ? " where " : " and ");
				query.append(" c.postingDate between '"+sdf.format(pfromDate)+"' and '"+sdf.format(ptoDate)+"'");
				secondClause 					= 	false;
			}
			query.append(" group by c.documentId,c.fiscalYear,c.documentDate,c.postingDate,c.masterServiceEntityTbl.serviceEntityDesc");
			String hQuery 						= 	query.toString();
			mmfiList							=	(ArrayList)session.createQuery(hQuery).list();
			Iterator mit=mmfiList.iterator();
			while(mit.hasNext()){
				Object[] mmfi	=	(Object[])mit.next();
				AccountDocumentVO vo			=	new AccountDocumentVO();
				vo.setDocumentNo(mmfi[0].toString());
				vo.setFiscalYear(Integer.parseInt(mmfi[1].toString()));
				if(mmfi[4]!=null){
					vo.setServiceEntityName(mmfi[4].toString());
				}
				vo.setPostingDateFrom(tsdf.format(dsdf.parse(mmfi[3].toString())));
				vo.setDocumentDateFrom(tsdf.format(dsdf.parse(mmfi[2].toString())));
				list.add(vo);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}	
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList getDetailsForTransaction(AccountDocumentVO bean){
		
		SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
		ArrayList list							=	new ArrayList();
		ArrayList tranList						=	new ArrayList();
		ArrayList mmfiList						=	new ArrayList();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			tranList							=	(ArrayList)session.createQuery("from TransactionItemTbl a where a.transactionHeaderTbl.documentNo='"+bean.getDocumentNo()+"'").list();
			Iterator it							=	tranList.iterator();
			while(it.hasNext()){
				TransactionItemTbl vo			=	(TransactionItemTbl)it.next();
				AccountDocumentVO cbean			=	new AccountDocumentVO();
				cbean.setSeviceEntityId(vo.getTransactionHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId());
				cbean.setServiceEntityName(vo.getTransactionHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc());
				cbean.setDocumentNo(vo.getTransactionHeaderTbl().getDocumentNo());
				cbean.setFiscalYear(vo.getTransactionHeaderTbl().getFiscalYear());
				cbean.setDocumentDateFrom(sdf.format(vo.getTransactionHeaderTbl().getDocumentDate()));
				cbean.setPostingDateFrom(sdf.format(vo.getTransactionHeaderTbl().getPostingDate()));
				cbean.setPeriod(vo.getTransactionHeaderTbl().getPeriod());
				cbean.setCurrency(vo.getTransactionHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc());
				cbean.setPostingKey(vo.getCreditPostingKey());
				cbean.setGlAcName(vo.getMasterGlAccountTblByCreditGlAccountId().getGlAccountLongDesc());
				cbean.setAmount(vo.getCreditAmount());
				cbean.setAccountNo(vo.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId());
				cbean.setCostCenterName("");
				list.add(cbean);
				AccountDocumentVO dbean			=	new AccountDocumentVO();
				dbean.setSeviceEntityId(vo.getTransactionHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId());
				dbean.setServiceEntityName(vo.getTransactionHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc());
				dbean.setDocumentNo(vo.getTransactionHeaderTbl().getDocumentNo());
				dbean.setFiscalYear(vo.getTransactionHeaderTbl().getFiscalYear());
				dbean.setDocumentDateFrom(sdf.format(vo.getTransactionHeaderTbl().getDocumentDate()));
				dbean.setPostingDateFrom(sdf.format(vo.getTransactionHeaderTbl().getPostingDate()));
				dbean.setPeriod(vo.getTransactionHeaderTbl().getPeriod());
				dbean.setCurrency(vo.getTransactionHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc());
				dbean.setPostingKey(vo.getDebitPostingKey());
				dbean.setGlAcName(vo.getMasterGlAccountTblByDebitGlAccountId().getGlAccountLongDesc());
				dbean.setAmount(vo.getDebitAmount());
				dbean.setAccountNo(vo.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId());
				dbean.setCostCenterName("");
				list.add(dbean);
			}
			mmfiList							=	(ArrayList)session.createQuery("from MmfiTransactionPostingTbl m where m.documentId='"+bean.getDocumentNo()+"'").list();
			Iterator mit						=	mmfiList.iterator();
			while(mit.hasNext()){
				MmfiTransactionPostingTbl vo	=	(MmfiTransactionPostingTbl)mit.next();
				AccountDocumentVO cbean			=	new AccountDocumentVO();
				cbean.setSeviceEntityId(vo.getMasterServiceEntityTbl().getServiceEntityId());
				cbean.setServiceEntityName(vo.getMasterServiceEntityTbl().getServiceEntityDesc());
				cbean.setDocumentNo(vo.getDocumentId());
				cbean.setFiscalYear(vo.getFiscalYear());
				cbean.setDocumentDateFrom(sdf.format(vo.getDocumentDate()));
				cbean.setPostingDateFrom(sdf.format(vo.getPostingDate()));
				cbean.setPeriod(vo.getPeriod());
				cbean.setCurrency(vo.getMasterCurrencyTbl().getCurrencyDesc());
				cbean.setPostingKey(vo.getCreditPostingKey());
				cbean.setGlAcName(vo.getMasterGlAccountTblByCreditGlAccountId().getGlAccountLongDesc());
				cbean.setAmount(vo.getCreditAmount());
				cbean.setAccountNo(vo.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId());
				if(vo.getMasterCostCenterTbl()!=null){
					cbean.setCostCenterName(vo.getMasterCostCenterTbl().getCostCenterLongDesc());
				}else{
					cbean.setCostCenterName("");
				}
				list.add(cbean);
				AccountDocumentVO dbean			=	new AccountDocumentVO();
				dbean.setSeviceEntityId(vo.getMasterServiceEntityTbl().getServiceEntityId());
				dbean.setServiceEntityName(vo.getMasterServiceEntityTbl().getServiceEntityDesc());
				dbean.setDocumentNo(vo.getDocumentId());
				dbean.setFiscalYear(vo.getFiscalYear());
				dbean.setDocumentDateFrom(sdf.format(vo.getDocumentDate()));
				dbean.setPostingDateFrom(sdf.format(vo.getPostingDate()));
				dbean.setPeriod(vo.getPeriod());
				dbean.setCurrency(vo.getMasterCurrencyTbl().getCurrencyDesc());
				dbean.setPostingKey(vo.getDebitPostingKey());
				dbean.setGlAcName(vo.getMasterGlAccountTblByDebitGlAccountId().getGlAccountLongDesc());
				dbean.setAmount(vo.getDebitAmount());
				dbean.setAccountNo(vo.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId());
				if(vo.getMasterCostCenterTbl()!=null){
					dbean.setCostCenterName(vo.getMasterCostCenterTbl().getCostCenterLongDesc());
				}else{
					dbean.setCostCenterName("");
				}
				list.add(dbean);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
}