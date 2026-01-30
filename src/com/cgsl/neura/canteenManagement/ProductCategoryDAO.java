package com.cgsl.neura.canteenManagement;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import java.util.Date;

import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.bean.MasterProductCategoryTbl;
import com.cgsl.neura.canteenManagement.ProductCategoryDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class ProductCategoryDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ProductCategoryDAO.class);
	Utility	util							=	new Utility();
	public ArrayList<MasterProductCategoryTbl> checkAvailable(MasterProductCategoryTbl bean) {
		log.info("-----: checkAvailable Method :-----");
		ArrayList<MasterProductCategoryTbl> list 	= 	new ArrayList<MasterProductCategoryTbl>();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();	
			    Integer productCategoryId   =   bean.getProductCategoryId();
			    String productCategoryCode 	= 	bean.getProductCategoryCode();
				String productCategoryDesc	=	bean.getProductCategoryDesc().toUpperCase();
			    String qry			=	"";
				//qry					=	"from MasterProductCategoryTbl p where  UPPER(p.productCategoryDesc)='"+productCategoryDesc+"' or UPPER(p.productCategoryCode)='"+productCategoryCode+"' ";
			    qry					=	"from MasterProductCategoryTbl p where  UPPER(p.productCategoryCode)='"+productCategoryCode+"' ";
				Query objqry 		= 	session.createQuery(qry);
				list 				=	(ArrayList<MasterProductCategoryTbl>) objqry.list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
		     }finally{
				if(session.isOpen()){
					session.close();
				}
		     }
			return list;	
		}
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		List<MasterProductCategoryTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterProductCategoryTbl p ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ( ("+util.getTimeFunction()+"(p.productCategoryCode) like '%"+searchString+"%') or (UPPER(p.productCategoryDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by p.productCategoryId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by p.productCategoryCode"+sortDirection);
					break;
				case 3:
					queryBuf.append(" order by p.productCategoryDesc "+sortDirection);
					break;
				case 4:
					queryBuf.append(" order by p.generatedBy "+sortDirection);
					break;
				case 5:
					queryBuf.append(" order by p.updatedBy "+sortDirection);
					break;
				case 6:
					queryBuf.append(" order by p.generatedDateTime "+sortDirection);
					break;								
				case 7:
					queryBuf.append(" order by p.updatedDateTime "+sortDirection);
					break;								
				
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(p.productCategoryId) from MasterProductCategoryTbl p ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				//queryBuf1.append(" (UPPER(p.productCategoryDesc) like '%"+searchString+"%')");
				queryBuf1.append(" ( ("+util.getTimeFunction()+"(p.productCategoryCode) like '%"+searchString+"%') or (UPPER(p.productCategoryDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterProductCategoryTbl>) qry.list();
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
	public ArrayList<MasterProductCategoryTbl> display(int productCategoryId)	{
		log.info("-----: display Method :-----");
		Session session = null;
		ArrayList<MasterProductCategoryTbl> list 	=	new ArrayList<MasterProductCategoryTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterProductCategoryTbl e where e.productCategoryId='"+productCategoryId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterProductCategoryTbl>) objqry.list();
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
