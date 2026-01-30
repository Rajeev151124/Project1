package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.MasterOrganismTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class OrganismDAO  {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(OrganismDAO.class);
	public boolean checkAvailability(MasterOrganismTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getOrganismCode().toUpperCase();
			String description		= 	bean.getOrganismDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getOrganismId()!= null){
                 qry.append("select organismId from MasterOrganismTbl e where ((UPPER(e.organismCode)='"+ code+"') or (UPPER(e.organismDesc)='"+description+"')) and e.organismId !="+bean.getOrganismId()+" ");		
			}else{
			     qry.append("select organismId from MasterOrganismTbl e where (UPPER(e.organismCode)='"+ code+"') or (UPPER(e.organismDesc)='"+description+"') ");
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
		
		List<MasterOrganismTbl> screeningList      = 	null;
		List<MasterOrganismTbl> screeningListSize  = 	null;
		Session session                         =  null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterOrganismTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.organismCode) like '%"+searchString+"%') or (UPPER(e.organismDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(to_char(e.organismId)) like '%"+searchString+"%')");
				firstClause  = 	false;
			}
			switch(sortColumn) {
				case 0: 
					queryBuf.append(" order by e.generatedTime desc ");
					break;
				case 1:
					queryBuf.append(" order by e.organismId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.organismCode "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.organismDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;			
				case 6:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					break;
			}
			String query       =	queryBuf.toString();
			screeningListSize  =    session.createQuery(query).list();
			Query qry          =    session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList      = (List<MasterOrganismTbl>) qry.list();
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

