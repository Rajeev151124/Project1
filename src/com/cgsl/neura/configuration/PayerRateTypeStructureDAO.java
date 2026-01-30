package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPayerRtStrucTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PayerRateTypeStructureDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PayerRateTypeStructureDAO.class);
	Utility			util		=	Utility.getInstance();
	public ArrayList<MasterPayerRtStrucTbl> checkPayerStructureDetails(MasterPayerRtStrucTbl bean) {
		
		ArrayList<MasterPayerRtStrucTbl> list	= 	new ArrayList<MasterPayerRtStrucTbl>();
		Session session					    	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				if(bean.getMsCustomerSpTbl()!=null &&  bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
					queryBuf.append("from MasterPayerRtStrucTbl p  where p.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
				}
				if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){
					queryBuf.append("  and p.masterRateTypeTbl.rateTypeId="+bean.getMasterRateTypeTbl().getRateTypeId());
				}else{
					queryBuf.append("  and p.masterRateTypeTbl.rateTypeId is null");
				}
				
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
		return list;	
	}
	public ArrayList<MasterPayerRtStrucTbl> checkPayerStructureDetailsUpdate(MasterPayerRtStrucTbl bean) {
		
		SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
		ArrayList<MasterPayerRtStrucTbl> list	= 	new ArrayList<MasterPayerRtStrucTbl>();
		Session session					    	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null && bean.getPayerRtStrucId()!=null){
				queryBuf.append("from MasterPayerRtStrucTbl p  where p.payerRtStrucId!='"+bean.getPayerRtStrucId()+"'");
				if(bean.getMsCustomerSpTbl()!=null &&  bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
					queryBuf.append(" and  p.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
				}if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){
					queryBuf.append("  and p.masterRateTypeTbl.rateTypeId="+bean.getMasterRateTypeTbl().getRateTypeId());
				}if(bean.getValidityFrom()!=null && !bean.getValidityFrom().equals("")){
					queryBuf.append("  and  "+util.getDateFunction()+"(p.validityFrom)='"+sdf.format(bean.getValidityFrom())+"'");
				}if(bean.getValidityTo()!=null && !bean.getValidityTo().equals("")){
					queryBuf.append("  and  "+util.getDateFunction()+"(p.validityTo)='"+sdf.format(bean.getValidityTo())+"'");
				}
				list						=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
		return list;	
	}
	
	public ArrayList getBillHeadAndSubHeaddetails(String payerRateHeadId,String condition){
		ArrayList list					=	null;
		Session session					    	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(condition.equalsIgnoreCase("billHeads")){
				list					=	(ArrayList)session.createQuery("from MasterPayerRtDtlsTbl where masterPayerRtStrucTbl.payerRtStrucId='"+payerRateHeadId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from MasterPayerRtDtlsTbl where masterPayerRtStrucTbl.payerRtStrucId='"+payerRateHeadId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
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
		return list;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPayerRtStrucTbl> screeningList 	= 	null;
		int size									=	0;
		Session session					    		=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPayerRtStrucTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterRateTypeTbl.rateTypeDesc "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.validityFrom "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.validityTo "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.payerRtStrucId) from MasterPayerRtStrucTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPayerRtStrucTbl>) qry.list();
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
