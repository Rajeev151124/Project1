package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSchemeStructureTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class SchemeRateTypeStructureDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SchemeRateTypeStructureDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	public ArrayList<MasterSchemeStructureTbl> checkAvailableSchemeStructureDetails(MasterSchemeStructureTbl bean) {
		
		ArrayList<MasterSchemeStructureTbl> list= 	new ArrayList<MasterSchemeStructureTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				if(bean.getMasterSchemeDetailsTbl()!=null){
					queryBuf.append("from MasterSchemeStructureTbl s where s.schemeStructureId='"+bean.getMasterSchemeDetailsTbl().getSchemeDetailsId()+"'");
				}
				if(bean.getMasterPayerCategoryTbl()!=null){
					queryBuf.append(" and s.masterPayerCategoryTbl.payerCategoryId='"+bean.getMasterPayerCategoryTbl().getPayerCategoryId()+"'");
				}
				if(bean.getMsCustomerSpTbl()!=null){
					queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
				}
				if(bean.getValidityFrom()!=null){
					queryBuf.append(" and "+util.getDateFunction()+"(s.validityFrom)='"+sdf.format(bean.getValidityFrom())+"'");
				}
				if(bean.getValidityTo()!=null){
					queryBuf.append(" and "+util.getDateFunction()+"(s.validityTo)='"+sdf.format(bean.getValidityTo())+"'");
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
	public EntityWithPageCount searchSchemeRateTypeStructure(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSchemeStructureTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSchemeStructureTbl e ");

			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(concat(e.masterSchemeDetailsTbl.masterSchemeTbl.schemeDesc,'--',e.masterSchemeDetailsTbl.masterRateTypeTbl.rateTypeDesc)) like '%"+searchString+"%') or  (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')");
				firstClause 			= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.schemeStructureId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterPayerCategoryTbl.payerCategoryDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.schemeStructureId) from MasterSchemeStructureTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(concat(e.masterSchemeDetailsTbl.masterSchemeTbl.schemeDesc,'--',e.masterSchemeDetailsTbl.masterRateTypeTbl.rateTypeDesc)) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')");
				firstClause1 			= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterSchemeStructureTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<MasterSchemeStructureTbl> checkAvailableSchemeStructureUpdateDetails(MasterSchemeStructureTbl bean) {
		
		ArrayList<MasterSchemeStructureTbl> list 	= 	new ArrayList<MasterSchemeStructureTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null && bean.getSchemeStructureId()!=null){
				queryBuf.append("from MasterSchemeStructureTbl s where s.schemeStructureId!='"+bean.getSchemeStructureId()+"'");
				
				if(bean.getMasterPayerCategoryTbl()!=null && bean.getMasterPayerCategoryTbl().getPayerCategoryId()!=null){
					queryBuf.append(" and s.masterPayerCategoryTbl.payerCategoryId="+bean.getMasterPayerCategoryTbl().getPayerCategoryId());
				}
				if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
					queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
				}
				if(bean.getValidityFrom()!=null){
					queryBuf.append(" and "+util.getDateFunction()+"(s.validityFrom)='"+sdf.format(bean.getValidityFrom())+"'");
				}
				if(bean.getValidityTo()!=null){
					queryBuf.append(" and "+util.getDateFunction()+"(s.validityTo)='"+sdf.format(bean.getValidityTo())+"'");
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;	
	}
}
