package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ReOrderLevelTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class ReOrderLevelDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(ServicePackageRateDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	java.util.Date serDate = new java.util.Date(System.currentTimeMillis());
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList<ReOrderLevelTbl> checkAvailableForReorderSave(ReOrderLevelTbl bean, String materialServiceSpId) {
		
		ArrayList<ReOrderLevelTbl> list 	= 	new ArrayList<ReOrderLevelTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf     			= 	new StringBuffer();
			
			if(bean!=null){
					
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append("from ReOrderLevelTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList<ReOrderLevelTbl> checkAvailableForReorderUpdate(ReOrderLevelTbl bean) {
		
		ArrayList<ReOrderLevelTbl> list 	= 	new ArrayList<ReOrderLevelTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf     			= 	new StringBuffer();
			
			if(bean!=null){
				
				if(bean.getReOrderLevelId()!=null && !bean.getReOrderLevelId().equals("")){ //for Update
					
					queryBuf.append("from ReOrderLevelTbl s where s.reOrderLevelId = '"+bean.getReOrderLevelId()+"'");
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append(" and s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMasterStoreTbl()!=null && bean.getMasterStoreTbl().getStoreId()!=null){
						queryBuf.append(" and s.masterStoreTbl.storeId='"+bean.getMasterStoreTbl().getStoreId()+"'");
					}
				}else{ //for Save
					
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append("from ReOrderLevelTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMasterStoreTbl()!=null && bean.getMasterStoreTbl().getStoreId()!=null){
						queryBuf.append(" and s.masterStoreTbl.storeId='"+bean.getMasterStoreTbl().getStoreId()+"'");
					}
				}
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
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
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	@SuppressWarnings("rawtypes")
	public EntityWithPageCount searchReOrderLevel(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List screeningList 			= 	null;
		int size					=	0;
		Session session				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc from ReOrderLevelTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where ( (UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') ) ");
			}
			queryBuf.append(" group by b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer hql1  		= 	new StringBuffer("select count( distinct b.msMatServiceHeaderSpTbl.materialServiceSpId) from ReOrderLevelTbl b ");
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where  ( (UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') ) ");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
		
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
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
	
	@SuppressWarnings("unchecked")
	public ArrayList<ReOrderLevelTbl> getReOrderLevelDetails(String matId) {
		
		ArrayList<ReOrderLevelTbl> list 	= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Query objqry 						= 	session.createQuery("from ReOrderLevelTbl  where msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' order by msMatServiceHeaderSpTbl.materialServiceSpId");
			list 								=	(ArrayList<ReOrderLevelTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			log.error(e);
		}
		return list;	
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList reOrderLevelCheckList(String storeId,String materialServiceSpId,Date userEneteredFrmDate,Date userEneteredToDate,String minQty,String maxQty){
		ArrayList<ReOrderLevelTbl> list	= 	new ArrayList<ReOrderLevelTbl>();
		Session session 			        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			Date today = sdf.parse(sdf.format(serDate));
			session.beginTransaction();
			StringBuffer queryBuf  = new StringBuffer("");
			
			Calendar cal1 = Calendar.getInstance();
	        cal1.setTime(today);
					queryBuf  	= 	queryBuf.append("select r.masterStoreTbl.storeDesc,r.msMatServiceHeaderSpTbl.materialServiceSpId,r.msMatServiceHeaderSpTbl.materialDesc,r.minQty,r.maxQty,( select sum(inv.quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=r.msMatServiceHeaderSpTbl.materialServiceSpId and inv.masterStoreTbl.storeId=r.masterStoreTbl.storeId and expDate > '"+util.getCurrentServerDate()+"'),r.generatedBy,r.generatedDateTime from ReOrderLevelTbl r"
							+ " where r.minQty > ( select sum(inv.quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=r.msMatServiceHeaderSpTbl.materialServiceSpId and inv.masterStoreTbl.storeId=r.masterStoreTbl.storeId and expDate > '"+util.getCurrentServerDate()+"' )");
				if(storeId !=null && !storeId.equals("")){
					queryBuf.append(" and r.masterStoreTbl.storeId='"+storeId+"'");
				}
				if(materialServiceSpId !=null && !materialServiceSpId.equals("")){
					queryBuf.append(" and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceSpId+"'");
				}
				
				if(minQty !=null && !minQty.equals("") && maxQty !=null && !maxQty.equals("")){
					queryBuf.append(" and ( r.minQty >= '"+minQty+"' and r.maxQty <='"+maxQty+"') ");
				}
				if(userEneteredFrmDate != null && !userEneteredFrmDate.equals("") && userEneteredToDate != null && !userEneteredToDate.equals("")) {
					queryBuf.append(" and ( to_char(r.generatedDateTime) between '"+sdf.format(userEneteredFrmDate)+"' and '"+sdf.format(userEneteredToDate)+"') ");
				}
				queryBuf.append(" order by r.reOrderLevelId desc ");
		
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
}
