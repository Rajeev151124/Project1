package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterFloorTbl;
//import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class FloorDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(FloorDAO.class);
	public boolean getSaveValidation(MasterFloorTbl floorBean) {	
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Utility	util							=	Utility.getInstance();
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	floorBean.getFloorCode().toUpperCase();
			String description		= 	floorBean.getFloorDesc().toUpperCase();	
			StringBuffer qry		=   new StringBuffer();
			if(floorBean.getFloorId()!= null){
				qry.append(" select floorId from MasterFloorTbl e where ((UPPER(e.floorCode)='"+ code+"') or (UPPER(e.floorDesc)='"+description+"')) and floorId !="+floorBean.getFloorId()+"");
			}else{
				qry.append("select floorCode from MasterFloorTbl e where (UPPER(e.floorCode)='"+ code+"') or (UPPER(e.floorDesc)='"+description+"') ");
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterFloorTbl> screeningList = 	null;
		List<MasterFloorTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterFloorTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.masterBuildingTbl.buildingDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			queryBuf.append(" order by e.generatedDate "+sortD+"");
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.floorCode "+sortD+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.floorDesc "+sortD+"");
				    break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortD+"");
					break;
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortD+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedDatetime "+sortD+"");
			        break;
				case 7:
					queryBuf.append(" order by e.buildingDesc "+sortD+"");
			        break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterFloorTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		
		ArrayList<MasterFloorTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.floorCode,a.floorDesc,a.masterBuildingTbl.buildingId from MasterFloorTbl a where a.floorCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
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
}