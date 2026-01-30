package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PayerWiseServicesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerWiseServiceDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PayerWiseServiceDAO.class);
	
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<PayerWiseServicesTbl> screeningList = 	null;
		List<PayerWiseServicesTbl> screeningListSize = 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" from PayerWiseServicesTbl p ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  (UPPER(p.masterBillHeadsTbl.billHeadsDesc) like '%"+searchString+"%') or (UPPER(p.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(p.serviceAliasCode) like '%"+searchString+"%') or (UPPER(p.serviceAliasName) like '%"+searchString+"%') or (UPPER(p.msCustomerSpTbl.name1) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				
				case 1:
					queryBuf.append(" order by p.masterBillHeadsTbl.billHeadsDesc "+sortDirection+"");
					break;
				
				case 2:
					queryBuf.append(" order by p.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.serviceAliasCode "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.serviceAliasName "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by p.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by p.masterBillHeadsTbl.billHeadsId asc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PayerWiseServicesTbl>) qry.list();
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
	
	
	public ArrayList<PayerWiseServicesTbl> display(String billHeadsId ,String billHeadsService,String serviceCodeId,String serviceNameId,String AliasserviceCode,String AliasserviceName)	{
		
		ArrayList<PayerWiseServicesTbl> list 	=	new ArrayList<PayerWiseServicesTbl>();
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from PayerWiseServicesTbl e where e.masterBillHeadsTbl.billHeadsId='"+billHeadsId+"' and e.masterBillHeadsTbl.billHeadsDesc='"+billHeadsService+"' and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceCodeId+"' and e.msMatServiceHeaderSpTbl.materialDesc='"+serviceNameId+"' and e.serviceAliasCode='"+AliasserviceCode+"' and e.serviceAliasName='"+AliasserviceName+"' ";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<PayerWiseServicesTbl>) objqry.list();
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
	
	public boolean getUpdate(PayerWiseServicesTbl updateBean) {	
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code	   		="";
			String description	="";
			String AliasCode	="";
			String AliasName	="";
		if(updateBean!=null  && updateBean.getMasterBillHeadsTbl().getBillHeadsDesc()!=null && !updateBean.getMasterBillHeadsTbl().getBillHeadsDesc().equals("")){
			code				= 	updateBean.getMasterBillHeadsTbl().getBillHeadsDesc().toUpperCase();
			}
		if(updateBean!=null && updateBean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !updateBean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
			 description		= 	updateBean.getMsMatServiceHeaderSpTbl().getMaterialDesc().toUpperCase();
		}
		if(updateBean!=null && updateBean.getServiceAliasCode()!=null &&!updateBean.getServiceAliasCode().equals("")){
			 AliasCode		= 	updateBean.getServiceAliasCode().toUpperCase();
		}
		if(updateBean!=null && updateBean.getServiceAliasName()!=null && !updateBean.getServiceAliasName().equals("")){
			 AliasName		= 	updateBean.getServiceAliasName().toUpperCase();
		}
			StringBuffer qry		=   new StringBuffer();
			if(updateBean.getPayerWiseServicesId()!= null){
				qry.append(" select p.payerWiseServicesId from PayerWiseServicesTbl p where ((UPPER(p.masterBillHeadsTbl.billHeadsDesc)='"+ code+"') or (UPPER(p.msMatServiceHeaderSpTbl.materialDesc)='"+description+"')) or (UPPER(p.serviceAliasCode)='"+AliasCode+"')) or (UPPER(p.serviceAliasName)='"+AliasName+"')) and p.payerWiseServicesId ="+updateBean.getPayerWiseServicesId()+"");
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
	  
	

}
