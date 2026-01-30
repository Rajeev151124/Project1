package com.cgsl.neura.environmentIncidents;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.SwabCollectionHeaderTbl;
import com.cgsl.neura.bean.SwabCollectionResultTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class InfectionMonitoringDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(InfectionMonitoringDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		Session session = null;
		List<SwabCollectionHeaderTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from SwabCollectionHeaderTbl e ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" where (UPPER(to_char(e.swabCollectionHdrId)) like '%"+searchString+"%') or (UPPER(e.collectedBy) like '%"+searchString+"%') or (UPPER(e.swabCollectionArea) like '%"+searchString+"%')   or (UPPER(e.containerType) like '%"+searchString+"%') or (UPPER(e.investigationArea) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.swabCollectionHdrId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.swabCollectionArea "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.containerType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.investigationArea "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.swabCollectionHdrId asc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.collectedBy) from SwabCollectionHeaderTbl e ");
			if(searchString!=null && !searchString.equals("")){

			//	queryBuf1.append(firstClause ? " where " : " and ");
				queryBuf1.append(" where (UPPER(to_char(e.swabCollectionHdrId)) like '%"+searchString+"%') or (UPPER(e.collectedBy) like '%"+searchString+"%') or (UPPER(e.swabCollectionArea) like '%"+searchString+"%')   or (UPPER(e.containerType) like '%"+searchString+"%') or (UPPER(e.investigationArea) like '%"+searchString+"%')or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				

				firstClause 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SwabCollectionHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<SwabCollectionHeaderTbl> display(int swabHdrId)	{
		log.info("-----: display Method :-----");
		Session session = null;
		ArrayList<SwabCollectionHeaderTbl> list 	=	new ArrayList<SwabCollectionHeaderTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from SwabCollectionHeaderTbl e where e.swabCollectionHdrId='"+swabHdrId+"'";
			Query objqry 		= 	session.createQuery(qry);
			System.out.println("-------objqry---------"+objqry);
			list 				=	(ArrayList<SwabCollectionHeaderTbl>) objqry.list();
			System.out.println("------list-------"+list);
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	
	public EntityWithPageCount searchResultEntry(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		Session session = null;
		List<SwabCollectionHeaderTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			int approvedFlag = 2;
			StringBuffer queryBuf  		= 	new StringBuffer("from SwabCollectionResultTbl e where e.approvedFlag='"+approvedFlag+"' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ( (UPPER(to_char(e.swabCollectionResultId)) like '%"+searchString+"%') or (UPPER(e.swabCollectionHeaderTbl.collectedBy) like '%"+searchString+"%') or (UPPER(e.swabCollectionHeaderTbl.swabCollectionArea) like '%"+searchString+"%')   or (UPPER(e.masterOrganisumTbl.organisumDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
			case 1:
				queryBuf.append(" order by e.swabCollectionResultId "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.swabCollectionHeaderTbl.swabCollectionArea "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.swabCollectionHeaderTbl.collectedBy "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by e.swabCollectionHeaderTbl.collectionDate "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.investDate "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.masterOrganisumTbl.organisumDesc "+sortDirection+"");
				break;
			default:
				queryBuf.append(" order by e.swabCollectionResultId asc");
				break;
		}
			String query			=	queryBuf.toString();
			//StringBuffer queryBuf1	= 	new StringBuffer("select count(e.swabCollectionResultId) from SwabCollectionResultTbl e where  e.approvedFlag=2 )");
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.swabCollectionResultId) from SwabCollectionResultTbl e where  e.approvedFlag=2 ");
			if(searchString!=null && !searchString.equals("")){

				queryBuf1.append(" and ( (UPPER(to_char(e.swabCollectionResultId)) like '%"+searchString+"%') or (UPPER(e.swabCollectionHeaderTbl.collectedBy) like '%"+searchString+"%') or (UPPER(e.swabCollectionHeaderTbl.swabCollectionArea) like '%"+searchString+"%')   or (UPPER(e.masterOrganisumTbl.organisumDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SwabCollectionHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public ArrayList<SwabCollectionResultTbl> displayResultEntry(int swabCollectionResultId)	{
		log.info("-----: display Method :-----");
		Session session = null;
		ArrayList<SwabCollectionResultTbl> list 	=	new ArrayList<SwabCollectionResultTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from SwabCollectionResultTbl e where e.approvedFlag=2 and e.swabCollectionResultId='"+swabCollectionResultId+"'";
			Query objqry 		= 	session.createQuery(qry);
			System.out.println("-------objqry---------"+objqry);
			list 				=	(ArrayList<SwabCollectionResultTbl>) objqry.list();
			System.out.println("------list-------"+list);
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
}
