package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterMoleculeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class MoleculeDAO {
	Utility util 				   = 	Utility.getInstance();
	org.apache.log4j.Logger log	   =	Logger.getLogger(MoleculeDAO.class);
	public boolean checkAvailability(MasterMoleculeTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String description		= 	bean.getMoleculeDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getMoleculeId()!= null){
                 qry.append(" select moleculeId from MasterMoleculeTbl m where  (UPPER(m.moleculeDesc)='"+description+"')) and m.moleculeId !="+bean.getMoleculeId()+" ");		
			}else{
			     qry.append("select moleculeId from MasterMoleculeTbl m where  (UPPER(m.moleculeDesc)='"+description+"') ");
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
		
		List<MasterMoleculeTbl> screeningList      = 	null;
		List<MasterMoleculeTbl> screeningListSize  = 	null;
		Session session                         =  null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterMoleculeTbl m ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(m.moleculeDesc) like '%"+searchString+"%') or (UPPER(m.generatedBy) like '%"+searchString+"%') or (UPPER(m.updatedBy) like '%"+searchString+"%')");
				firstClause  = 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by m.moleculeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.generatedBy "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by m.generatedTime "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.updatedBy "+sortDirection+"");
					break;	
							
				case 5:
					queryBuf.append(" order by m.updatedTime "+sortDirection+"");
					break;					
			}
			String query       =	queryBuf.toString();
			screeningListSize  =    session.createQuery(query).list();
			Query qry          =    session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList      = (List<MasterMoleculeTbl>) qry.list();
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
