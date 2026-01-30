package com.cgsl.neura.canteenManagement;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterItemCreationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class ItemCreationDAO {

	org.apache.log4j.Logger log			=	Logger.getLogger(ItemCreationDAO.class);
	Utility	util							=	new Utility();
	public boolean checkAvailability(MasterItemCreationTbl bean) {
		log.info("-----: checkAvailability :-----");
		 util 					= 	Utility.getInstance();
		ArrayList<MasterItemCreationTbl> list 	= 	new ArrayList<MasterItemCreationTbl>();
		boolean flag					=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			Integer itemId    = bean.getItemId();
			Integer itemCode	  = bean.getItemCode();
			String itemDesc   = bean.getItemDesc() ; 
			String hsnCode    = bean.getHsnCode();
			Double price      = bean.getPrice();
			Double cgstAmt    = bean.getCgstAmt();
			Double sgstAmt    = bean.getSgstAmt();
			byte   isActive   = bean.getIsActive();
			byte   isFavourite   = bean.getIsFavorite();
			String qry		= "";
			qry					=	"from MasterItemCreationTbl m where  UPPER(m.itemDesc)='"+itemDesc+"'";
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				=	(ArrayList<MasterItemCreationTbl>) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}			
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
		
	}
	
	/*public ArrayList<MasterItemCreationTbl> checkAvailable(MasterItemCreationTbl bean) {
		log.info("-----: checkAvailable Method :-----");
		ArrayList<MasterItemCreationTbl> list 	= 	new ArrayList<MasterItemCreationTbl>();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();	
				Integer itemId    = bean.getItemId();
				Integer itemCode	  = bean.getItemCode();
				String itemDesc   = bean.getItemDesc() ; 
				String hsnCode    = bean.getHsnCode();
				Double price      = bean.getPrice();
				Double cgstAmt    = bean.getCgstAmt();
				Double sgstAmt    = bean.getSgstAmt();
				String qry		= "";
				qry					=	"from MasterItemCreationTbl m where  UPPER(m.itemDesc)='"+itemDesc+"'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterItemCreationTbl>) objqry.list();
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
		}*/
	public Integer fetchItemCode() {
		log.info("-----: fetch Method :-----");
		ArrayList list              			 =   null;
		Integer comNo=null;
		//Long comNo1=0l;
		try{/*
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			log.info("......................................");
		    list			    =   (ArrayList)session.createQuery("select max(m.itemCode) from MasterItemCreationTbl m").list();
		     comNo1 =  (Long) list.get(0);
		     if(comNo1!=null){
		    	 comNo =  (Long) list.get(0);
		     }else{
		    	 comNo =  0l;
		     }
		    session.getTransaction().commit();
		*/
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 comNo =	 (Integer) session.createQuery("select max(b.itemCode) from MasterItemCreationTbl b").uniqueResult();
			 if(comNo==null){
				 comNo=101;
			 }else{
				 comNo=comNo+1;
			 }
			 session.close();} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return comNo;
	}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		List<MasterItemCreationTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterItemCreationTbl m ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				//queryBuf.append(" (UPPER(m.itemDesc) like '%"+searchString+"%')");
				queryBuf.append(" ( ("+util.getTimeFunction()+"(m.itemId) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(m.itemCode) like '%"+searchString+"%') or (UPPER(m.itemDesc) like '%"+searchString+"%') or (UPPER(m.masterProductCategoryTbl.productCategoryDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by m.itemId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by m.itemCode "+sortDirection);
					break;
				case 3:
					queryBuf.append(" order by m.itemDesc "+sortDirection);
					break;
				case 4:
					queryBuf.append(" order by m.hsnCode "+sortDirection);
					break;
				case 5:
					queryBuf.append(" order by m.masterProductCategoryTbl.productCategoryId "+sortDirection);
					break;
				case 6:
					queryBuf.append(" order by m.masterUnitTbl.unitId "+sortDirection);
					break;
				case 7:
					queryBuf.append(" order by m.price "+sortDirection);
					break;
				case 8:
					queryBuf.append(" order by m.cgstAmt "+sortDirection);
					break;
				case 9:
					queryBuf.append(" order by m.sgstAmt "+sortDirection);
					break;
				case 10:
					queryBuf.append(" order by m.generatedBy "+sortDirection);
					break;
				case 11:
					queryBuf.append(" order by m.updatedBy "+sortDirection);
					break;
				case 12:
					queryBuf.append(" order by m.generatedDateTime "+sortDirection);
					break;								
				case 13:
					queryBuf.append(" order by m.updatedDateTime "+sortDirection);
					break;								
				
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(m.itemId) from MasterItemCreationTbl m ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ( ("+util.getTimeFunction()+"(m.itemId) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(m.itemCode) like '%"+searchString+"%') or (UPPER(m.itemDesc) like '%"+searchString+"%') or (UPPER(m.masterProductCategoryTbl.productCategoryDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterItemCreationTbl>) qry.list();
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
	
	public ArrayList<MasterItemCreationTbl> display(int itemId)	{
		log.info("-----: display Method :-----");
		Session session = null;
		ArrayList<MasterItemCreationTbl> list 	=	new ArrayList<MasterItemCreationTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterItemCreationTbl m where m.itemId='"+itemId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterItemCreationTbl>) objqry.list();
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
}
