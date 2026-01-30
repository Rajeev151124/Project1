package com.cgsl.neura.configuration;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.OpenClosePostingPeriodsTbl;
import com.cgsl.neura.bean.PostingPeriodTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked"})
public class PostingPeriodDAO {	
	org.apache.log4j.Logger log	=	Logger.getLogger(PostingPeriodDAO.class);
	public boolean checkRecordAvailability(PostingPeriodTbl paramVO ) {
		boolean isexist	=	false;		
		Session session = 	null;		
		try {						
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	
			String description      =   session.createQuery("select description from PostingPeriodTbl where masterFyVariantTbl.fyVariantId ='"+paramVO.getMasterFyVariantTbl().getFyVariantId()+"' and fiscalMonth='"+paramVO.getFiscalMonth()+"' and description='"+paramVO.getDescription()+"'").toString();
						
			if(description == "" && description != null) {
				isexist=true;
			}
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
	public PostingPeriodTbl display(String id) {	
		Session session 			=	null;	
		PostingPeriodTbl bean	=  null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean              				=   (PostingPeriodTbl)session.createQuery(" from PostingPeriodTbl where id = '"+id+"'").uniqueResult();	
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }		
		return bean;
	}	
	public OpenClosePostingPeriodsTbl displayOpenClosePostingPeriods(String id) {	
		Session session 			    =	null;	
		OpenClosePostingPeriodsTbl bean	=   null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean              				=   (OpenClosePostingPeriodsTbl)session.createQuery(" from OpenClosePostingPeriodsTbl where openClosePostingPeriodsId = '"+id+"'").uniqueResult();	
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }		
		return bean;
	}
	
	public EntityWithPageCount searchPP(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<PostingPeriodTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PostingPeriodTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterFyVariantTbl.fyVariantCode) like '%"+searchString+"%') or (UPPER(e.masterLanguageTbl.languageDesc) like '%"+searchString+"%') or (UPPER(e.fiscalMonth) like '%"+searchString+"%') or (UPPER(e.fiscalDay) like '%"+searchString+"%') or (UPPER(e.period) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.yearShift) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterFyVariantTbl.fyVariantCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterLanguageTbl.languageDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.fiscalMonth "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.fiscalDay "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.period "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.yearShift "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.id) from PostingPeriodTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterFyVariantTbl.fyVariantCode) like '%"+searchString+"%') or (UPPER(e.masterLanguageTbl.languageDesc) like '%"+searchString+"%') or (UPPER(e.fiscalMonth) like '%"+searchString+"%') or (UPPER(e.fiscalDay) like '%"+searchString+"%') or (UPPER(e.period) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.yearShift) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<PostingPeriodTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchOpenclosepostingperiod(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<OpenClosePostingPeriodsTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from OpenClosePostingPeriodsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterPostingPeriodVariantTbl.postingPeriodVariantCode) like '%"+searchString+"%') or (UPPER(e.masterAccountTypeTbl.accountTypeDesc) like '%"+searchString+"%') or (UPPER(e.fromAccountNo) like '%"+searchString+"%') or (UPPER(e.toAccountNo) like '%"+searchString+"%') or (UPPER(e.fromPeriod) like '%"+searchString+"%') or (UPPER(e.fromFiscalYear) like '%"+searchString+"%') or (UPPER(e.toPeriod) like '%"+searchString+"%') or (UPPER(e.toFiscalYear) like '%"+searchString+"%') or (UPPER(e.fromPeriod1) like '%"+searchString+"%') or (UPPER(e.fromFiscalYear1) like '%"+searchString+"%') or (UPPER(e.toPeriod1) like '%"+searchString+"%') or (UPPER(e.toFiscalYear1) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.masterPostingPeriodVariantTbl.postingPeriodVariantCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterAccountTypeTbl.accountTypeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.fromAccountNo "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.toAccountNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.fromPeriod "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.fromFiscalYear "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.toPeriod "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.toFiscalYear "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.fromPeriod1 "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.fromFiscalYear1 "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.toPeriod1 "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by e.toFiscalYear1 "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.openClosePostingPeriodsId) from OpenClosePostingPeriodsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.masterPostingPeriodVariantTbl.postingPeriodVariantCode) like '%"+searchString+"%') or (UPPER(e.masterAccountTypeTbl.accountTypeDesc) like '%"+searchString+"%') or (UPPER(e.fromAccountNo) like '%"+searchString+"%') or (UPPER(e.toAccountNo) like '%"+searchString+"%') or (UPPER(e.fromPeriod) like '%"+searchString+"%') or (UPPER(e.fromFiscalYear) like '%"+searchString+"%') or (UPPER(e.toPeriod) like '%"+searchString+"%') or (UPPER(e.toFiscalYear) like '%"+searchString+"%') or (UPPER(e.fromPeriod1) like '%"+searchString+"%') or (UPPER(e.fromFiscalYear1) like '%"+searchString+"%') or (UPPER(e.toPeriod1) like '%"+searchString+"%') or (UPPER(e.toFiscalYear1) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<OpenClosePostingPeriodsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
}
			
			
		
				
						
				