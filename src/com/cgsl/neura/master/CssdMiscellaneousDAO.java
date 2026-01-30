package com.cgsl.neura.master;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class CssdMiscellaneousDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(CssdMiscellaneousDAO.class);
	Utility 	util				=	Utility.getInstance();
	public EntityWithPageCount searchCssdMaterilas(String setId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		List<Object[]> screeningList		= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.referenceNo,p.quantity from MasterItemTbl p ");
			if(setId != null && !setId.equals("")) {
				queryBuf.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.itemDesc) like '%"+searchString+"%'))" );
			 }
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by p.itemDesc "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by p.itemDesc "+sortDirection+"");
				break;	
			case 2:
				queryBuf.append(" order by p.referenceNo "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by p.quantity "+sortDirection+"");
				break;
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,screeningList.size());
	}

}
