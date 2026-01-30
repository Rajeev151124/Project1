package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterSchemeServicePackTbl;
import com.cgsl.neura.bean.MasterSchemeSpDtlsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author Anil Kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class SchemeServicePackageDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(SchemeServicePackageDAO.class);
	Utility			util		=	Utility.getInstance();
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList<MasterSchemeServicePackTbl> checkSchemeServicePackageDetails(MasterSchemeServicePackTbl bean) {
		
		SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
		ArrayList<MasterSchemeServicePackTbl> list	= 	new ArrayList<MasterSchemeServicePackTbl>();
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				if(bean.getMsCustomerSpTbl()!=null &&  bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
					queryBuf.append("from MasterSchemeServicePackTbl p  where p.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
				}if(bean.getMasterSchemeDetailsTbl()!=null && bean.getMasterSchemeDetailsTbl().getSchemeDetailsId()!=null){
					queryBuf.append("  and p.masterSchemeDetailsTbl.schemeDetailsId="+bean.getMasterSchemeDetailsTbl().getSchemeDetailsId());
				}if(bean.getMasterPayerCategoryTbl()!=null && bean.getMasterPayerCategoryTbl().getPayerCategoryId()!=null){
					queryBuf.append("  and p.masterPayerCategoryTbl.payerCategoryId="+bean.getMasterPayerCategoryTbl().getPayerCategoryId());
				}if(bean.getValidityFrom()!=null && !bean.getValidityFrom().equals("")){
					queryBuf.append("  and  "+util.getDateFunction()+"(p.validityFrom)='"+sdf.format(bean.getValidityFrom())+"'");
				}if(bean.getValidityTo()!=null && !bean.getValidityTo().equals("")){
					queryBuf.append("  and  "+util.getDateFunction()+"(p.validityTo)='"+sdf.format(bean.getValidityTo())+"'");
				}if(bean.getSchemeServicePackId()!=null){
					queryBuf.append("  and  p.schemeServicePackId!="+bean.getSchemeServicePackId()+"");
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
		return list;	
	}
	
	/**
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return EntityWithPageCount
	 */
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterSchemeSpDtlsTbl> screeningList = 	null;
		int size	=	0;
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterSchemeSpDtlsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterSchemeServicePackTbl.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterSchemeServicePackTbl.masterPayerCategoryTbl.payerCategoryDesc) like '%"+searchString+"%') or (UPPER(e.masterSchemeServicePackTbl.masterSchemeDetailsTbl.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterSchemeServicePackTbl.masterSchemeDetailsTbl.masterSchemeTbl.schemeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterSchemeServicePackTbl.masterPayerCategoryTbl.payerCategoryDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterSchemeServicePackTbl.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.schemeSpDtlsId) from MasterSchemeSpDtlsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterSchemeServicePackTbl.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterSchemeServicePackTbl.masterPayerCategoryTbl.payerCategoryDesc) like '%"+searchString+"%') or (UPPER(e.masterSchemeServicePackTbl.masterSchemeDetailsTbl.masterSchemeTbl.schemeDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterSchemeSpDtlsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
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
