package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterAntibioticsTbl;
import com.cgsl.neura.bean.OrgmsAntibioticsCnfgTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class AntibioticDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(AntibioticDAO.class);
	public boolean checkAvailability(MasterAntibioticsTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getAntibioticsCode().toUpperCase();
			String description		= 	bean.getAntibioticsDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getAntibioticsId()!= null){
                 qry.append(" select antibioticsId from MasterAntibioticsTbl e where ((UPPER(e.antibioticsCode)='"+ code+"') or (UPPER(e.antibioticsDesc)='"+description+"')) and e.antibioticsId !="+bean.getAntibioticsId()+" ");		
			}else{
			     qry.append("select antibioticsId from MasterAntibioticsTbl e where (UPPER(e.antibioticsCode)='"+ code+"') or (UPPER(e.antibioticsDesc)='"+description+"') ");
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
		
		List<MasterAntibioticsTbl> screeningList      = 	null;
		List<MasterAntibioticsTbl> screeningListSize  = 	null;
		Session session                         =  null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterAntibioticsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.antibioticsCode) like '%"+searchString+"%') or (UPPER(e.antibioticsDesc) like '%"+searchString+"%')or (UPPER(to_char(e.antibioticsId)) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause  = 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
					break;
				case 1:
					queryBuf.append(" order by e.antibioticsId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.antibioticsCode "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.antibioticsDesc "+sortDirection+"");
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
			screeningList      = (List<MasterAntibioticsTbl>) qry.list();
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
	public String searchOrgToAntiAssign(OrgmsAntibioticsCnfgTbl assignBean) {
		
		ArrayList list 	= 	null;
		String listOfDivisions 	= 	"";
		Session session = null;
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList)session.createQuery("select l.masterAntibioticsTbl.antibioticsId from OrgmsAntibioticsCnfgTbl l where l.masterOrganismTbl.organismId="+assignBean.getMasterOrganismTbl().getOrganismId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfDivisions	= 	list.get(i).toString();
				   } else {
					   listOfDivisions	= 	listOfDivisions+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return listOfDivisions;
	}
	public void deleteOrgToAntiAssign(OrgmsAntibioticsCnfgTbl assignBean) {
		
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from OrgmsAntibioticsCnfgTbl l where l.masterOrganismTbl.organismId="+assignBean.getMasterOrganismTbl().getOrganismId()+" ");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	
	/*Test parameters assign to test methods*/
	/**
	 * To check test parameter details with test   
     * @param code object .
     * @return boolean.
     */
	public boolean checkAssignRecordAvailability(OrgmsAntibioticsCnfgTbl bean ) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  OrgmsAntibioticsCnfgTbl a where a.masterOrganismTbl.organismId="+bean.getMasterOrganismTbl().getOrganismId()+" ").list();
			if(list.size()>0)
				isexist					=	true;
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return isexist;
	}
}
