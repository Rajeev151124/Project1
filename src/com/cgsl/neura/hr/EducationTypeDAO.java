package com.cgsl.neura.hr;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.MasterHrEducationTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class EducationTypeDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(EducationTypeDAO.class);
	
	public boolean checkRecordAvailability(String eduCode1){
		
		
		boolean flag=true;  		
		MasterHrEducationTypeTbl eduTbl=new MasterHrEducationTypeTbl();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from MasterHrEducationTypeTbl e where (UPPER(e.eduCode))='"+eduCode1.toUpperCase()+"'";
			  
			  eduTbl				=	(MasterHrEducationTypeTbl)session.createQuery(qry).uniqueResult();
			  
			  if(eduTbl!=null && !eduTbl.equals("")){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
			if(session.isOpen()){
				session.close();
			}
		  }
		  return flag;
	}
	
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<MasterHrEducationTypeTbl> screeningList = 	null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterHrEducationTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.eduDesc) like '%"+searchString+"%') or (UPPER(e.eduCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.eduCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.eduDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.eduCode asc");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1	= 	new StringBuffer("select count(e.eduId) from MasterHrEducationTypeTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterHrEducationTypeTbl>) qry.list();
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
	
	public ArrayList<MasterHrEducationTypeTbl> display(int edcId)	{
		
		Session session = null;
		ArrayList<MasterHrEducationTypeTbl> list 	=	new ArrayList<MasterHrEducationTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterHrEducationTypeTbl e where e.eduId='"+edcId+"'";
			Query objqry 		= 	session.createQuery(qry);
			
			list 				=	(ArrayList<MasterHrEducationTypeTbl>) objqry.list();
			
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
