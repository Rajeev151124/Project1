package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.NumberRangesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked"})
public class NumberRangeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(NumberRangeDAO.class);
	
	/**
	 * To Check Number Ranges Available with prefix
	 * @param bean
	 * @return
	 */
	public ArrayList<NumberRangesTbl> checkAvailableNumberRange(NumberRangesTbl bean) {
		
		ArrayList<NumberRangesTbl> list 	= 	new ArrayList<NumberRangesTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String prefix 		= 	bean.getPrefix().toUpperCase();
			String qry			=	"";
			if(bean.getNumberRangesId() != null && bean.getNumberRangesId() != 0) {
				qry				=	"from NumberRangesTbl where (UPPER(prefix)='"+prefix+"') and currentNo <= "+bean.getCurrentNo();
			} else {
				qry				=	"from NumberRangesTbl where (UPPER(prefix)='"+prefix+"')";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<NumberRangesTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}

	/**
	 * To Display NumberRanges based on numberrangeid
	 * @param numberRangesId
	 * @return
	 */
	public ArrayList<NumberRangesTbl> displayNumberRanges(int numberRangesId)	{
		
		ArrayList<NumberRangesTbl> list 	= 	new ArrayList<NumberRangesTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry 			= 	"from NumberRangesTbl where numberRangesId='"+numberRangesId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<NumberRangesTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<NumberRangesTbl> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from NumberRangesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(e.masterDocumentTypeTbl.documentTypeId) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityId) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.currentNo) like '%"+searchString+"%') or (UPPER(e.numberRangesId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterDocumentTypeTbl.documentTypeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.prefix "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.currentNo "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.numberRangesId) from NumberRangesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("(UPPER(e.masterDocumentTypeTbl.documentTypeId) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityId) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.currentNo) like '%"+searchString+"%') or (UPPER(e.numberRangesId) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<NumberRangesTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList,size);
	}
	
}