package com.cgsl.neura.clinical;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CancerDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class TnmDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(TnmDAO.class);	
    public ArrayList getTnmPrefixSearchFromAjax() {
		ArrayList list				=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf	 =	new StringBuffer(" from MasterCancerPrefixTbl p ");
			list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
    public ArrayList getTnmStagingSearchFromAjax(String cancerId) {
		ArrayList list				=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf	 =	new StringBuffer(" from MasterCancerStagingTbl p where p.cancerId="+cancerId+"");
			list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
    public EntityWithPageCount searchCancerDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId,String episodeId) {
		
		List<CancerDetailsTbl> screeningList = 	null;
		List<CancerDetailsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select c.patientDetailsTbl.patientId,c.episodeDetailsTbl.episodeId,c.masterCancerTypesTbl.displayDesc,c.cancerDesc,c.prefixDesc,c.TDesc,c.NDesc,c.MDesc,c.stagingDesc,c.generatedBy,c.generatedTime  from CancerDetailsTbl c ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.patientDetailsTbl.patientId='"+patientId+"'"+" and c.episodeDetailsTbl.episodeId ='"+episodeId+"'");
				firstClause 		= 	false;
			}			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(c.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(c.cancerDesc) like '%"+searchString+"%') or (UPPER(c.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(c.masterCancerTypesTbl.displayDesc) like '%"+searchString+"%') or (UPPER(c.generatedBy) like '%"+searchString+"%')   (UPPER(c.prefixDesc) like '%"+searchString+"%')(UPPER(c.stagingDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by c.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by c.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CancerDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
