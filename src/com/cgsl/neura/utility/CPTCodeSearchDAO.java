package com.cgsl.neura.utility;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCptCodeTbl;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"unchecked"})
public class CPTCodeSearchDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CPTCodeSearchDAO.class);
	Utility util				=	Utility.getInstance();
	public EntityWithPageCount searchCPTCodes(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<MasterCptCodeTbl> screeningList = 	null;
		List<MasterCptCodeTbl> screeningListSize = 	null;
		Session session	=	null;
		try{
			boolean firstClause 		= 	true;
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCptCodeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.cptCodeId) like '%"+searchString+"%') or (UPPER(e.cptCodeDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.cptCodeId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.cptCodeDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterCptCodeTbl>) qry.list();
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
