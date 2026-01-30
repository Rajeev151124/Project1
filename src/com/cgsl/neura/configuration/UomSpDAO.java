package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterUomSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})

public class UomSpDAO  {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(UomSpDAO.class);
	public boolean checkAvailability(MasterUomSpTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getUomSpCode().toUpperCase();
			String description		= 	bean.getUomSpDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getUomSpId()!= null){
                 qry.append(" select uomSpId from MasterUomSpTbl e where ((UPPER(e.uomSpCode)='"+ code+"') or (UPPER(e.uomSpDesc)='"+description+"')) and e.uomSpId !="+bean.getUomSpId()+" ");		
			}else{
			     qry.append("select uomSpId from MasterUomSpTbl e where (UPPER(e.uomSpCode)='"+ code+"') or (UPPER(e.uomSpDesc)='"+description+"') ");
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
		
		List<MasterUomSpTbl> screeningList      = 	null;
		List<MasterUomSpTbl> screeningListSize  = 	null;
		Session session                         =  null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterUomSpTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.uomSpCode) like '%"+searchString+"%') or (UPPER(e.uomSpDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause  = 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
					break;
				case 1:
					queryBuf.append(" order by e.uomSpCode "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.uomSpDesc "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;			
				case 6:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					break;					
			}
			String query       =	queryBuf.toString();
			screeningListSize  =    session.createQuery(query).list();
			Query qry          =    session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList      = (List<MasterUomSpTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
