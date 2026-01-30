package com.cgsl.neura.canteenManagement;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCanteenCustomerTbl;
import com.cgsl.neura.hr.EducationTypeDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class CanteenCustomerDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(EducationTypeDAO.class);

	public boolean checkRecordAvailability(String customerCode){
		log.info("-----: checkRecordAvailability Method :-----");
		boolean flag=true;  		
		MasterCanteenCustomerTbl eduTbl = new MasterCanteenCustomerTbl();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry		=	"from MasterCanteenCustomerTbl e where (UPPER(e.customerCode))='"+customerCode.toUpperCase()+"'";
			  eduTbl				=	(MasterCanteenCustomerTbl)session.createQuery(qry).uniqueResult();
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
				List<MasterCanteenCustomerTbl> screeningList = 	null;
				Utility util 							= 	Utility.getInstance();
				int size = 0;
				try{
					boolean firstClause 		= 	true;
					session = HibernateUtil.getSessionFactory().openSession();			
					session.beginTransaction();
					StringBuffer queryBuf  		= 	new StringBuffer("from MasterCanteenCustomerTbl e ");
					if(searchString!=null && !searchString.equals("")){
						queryBuf.append(firstClause ? " where " : " and ");
						queryBuf.append(" (UPPER(e.customerCode) like '%"+searchString+"%') or (UPPER(e.custmorName) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(e.mobileNumber) like '%"+searchString+"%')  or (UPPER(e.emailId) like '%"+searchString+"%')or (UPPER(e.address) like '%"+searchString+"%')");
						firstClause 		= 	false;
					}
					switch(sortColumn) {
						case 1:
							queryBuf.append(" order by e.customerCode "+sortDirection+"");
							break;
						case 2:
							queryBuf.append(" order by e.custmorName "+sortDirection+"");
							break;
						case 3:
							queryBuf.append(" order by e.mobileNumber "+sortDirection+"");
							break;
						case 4:
							queryBuf.append(" order by e.emailId "+sortDirection+"");
							break;
						case 5:
							queryBuf.append(" order by e.address "+sortDirection+"");
							break;
						default:
							queryBuf.append(" order by e.customerId asc");
							break;
					}
					String query			=	queryBuf.toString();
					StringBuffer queryBuf1	= 	new StringBuffer("select count(e.customerId) from MasterCanteenCustomerTbl e ");
					Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
					if(listSize!=null){
						size	=	listSize.intValue();
					}
					Query qry = session.createQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
					screeningList = (List<MasterCanteenCustomerTbl>) qry.list();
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
			public ArrayList<MasterCanteenCustomerTbl> display(int customerId)	{
				log.info("-----: display Method :-----");
				Session session = null;
				ArrayList<MasterCanteenCustomerTbl> list 	=	new ArrayList<MasterCanteenCustomerTbl>();
				try {
					session = HibernateUtil.getSessionFactory().openSession();
					session.beginTransaction();	
					String qry 			= 	"from MasterCanteenCustomerTbl e where e.customerId='"+customerId+"'";
					Query objqry 		= 	session.createQuery(qry);
					list 				=	(ArrayList<MasterCanteenCustomerTbl>) objqry.list();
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