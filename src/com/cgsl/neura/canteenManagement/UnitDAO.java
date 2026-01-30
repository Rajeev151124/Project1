 package com.cgsl.neura.canteenManagement;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterUnitTbl;
import com.cgsl.neura.hr.EducationTypeDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
 

 public class UnitDAO {
	 org.apache.log4j.Logger log	=	Logger.getLogger(EducationTypeDAO.class);
	 Utility	util							=	new Utility();
		@SuppressWarnings("unchecked")	
		public boolean checkRecordAvailability(String unitCode,String unitDesc){
			log.info("-----: checkRecordAvailability Method :-----");
			boolean flag=true;  		
			MasterUnitTbl eduTbl=new MasterUnitTbl();
			 Session session = 	HibernateUtil.getSessionFactory().openSession();
			  try{
				  session.beginTransaction();
				  String qry		=	"from MasterUnitTbl e where (UPPER(e.unitCode))='"+unitCode.toUpperCase()+"'  ";
				  eduTbl				=	(MasterUnitTbl)session.createQuery(qry).uniqueResult();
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
		
	//search
		@SuppressWarnings("unchecked")
		public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			log.info("-----: search Method :-----");
			Session session = null;
			List<MasterUnitTbl> screeningList = 	null;
			int size = 0;
			try{
				boolean firstClause 		= 	true;
				boolean firstClause1 		= 	true;
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("from MasterUnitTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" ( ("+util.getTimeFunction()+"(e.unitId) like '%"+searchString+"%') or (UPPER(e.unitDesc) like '%"+searchString+"%') or (UPPER(e.unitCode) like '%"+searchString+"%') )");
					firstClause 		= 	false;
				}
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.unitCode "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.unitDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.unitId asc");
						break;
				}
				String query			=	queryBuf.toString();
				StringBuffer queryBuf1	= 	new StringBuffer("select count(e.unitId) from MasterUnitTbl e ");
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause1 ? " where " : " and ");
					//queryBuf1.append(" (UPPER(p.productCategoryDesc) like '%"+searchString+"%')");
					queryBuf1.append(" ( ("+util.getTimeFunction()+"(e.unitId) like '%"+searchString+"%') or (UPPER(e.unitDesc) like '%"+searchString+"%') or (UPPER(e.unitCode) like '%"+searchString+"%') )");
					firstClause1 		= 	false;
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<MasterUnitTbl>) qry.list();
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
	 
	//display
		@SuppressWarnings("unchecked")
		public ArrayList<MasterUnitTbl> display(int unitId)	{
			log.info("-----: display Method :-----");
			Session session = null;
			ArrayList<MasterUnitTbl> list 	=	new ArrayList<MasterUnitTbl>();
			try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();	
				String qry 			= 	"from MasterUnitTbl e where e.unitId='"+unitId+"'";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterUnitTbl>) objqry.list();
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