package com.cgsl.neura.complaintTrackingSystem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ComplaintRecordingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class ComplaintTrackingDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(ComplaintTrackingDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	
		public boolean save(Object crt) {
			log.info("-----: SAVE :-------");
			boolean flag 					= 	false;
			Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				session.save(crt);
				session.getTransaction().commit();
				flag 						= 	true;
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
	            session.getTransaction().rollback();			
			}
			finally{
				 if(session.isOpen()){session.clear();session.close();}
			}
			return flag;
		}		
		@SuppressWarnings("rawtypes")
		public Long fetch() {
			log.info("-----: fetch Method :-----");
			ArrayList list              			 =   null;
			Long comNo=0l;
			Long comNo1=0l;
			try{
				Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				log.info("......................................");
			    list			    =   (ArrayList)session.createQuery("select max(c.complaintNo) from ComplaintRecordingTbl c").list();
			     comNo1 =  (Long) list.get(0);
			     if(comNo1!=null){
			    	 comNo =  (Long) list.get(0);
			     }else{
			    	 comNo =  0l;
			     }
			    session.getTransaction().commit();
			} catch(Exception e) {
				e.printStackTrace();
				log.error(e);
			}
			return comNo;
		}
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchComplaintRecordingDetails(Date fromDate,Date toDate,String fromDept,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchComplaintRecordingDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize						=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.complaintNo,m.complaintDesc,m.fromDeptId.departmentDesc,m.toDeptId.departmentDesc,m.equipmentName,m.status,m.remarks,m.complaintGivenBy,m.complaintDateTime,m.complaintReportedToTechnician,m.suggestionsOfVendor from ComplaintRecordingTbl m where m.fromDeptId.deptId='"+fromDept+"' ");
						
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					
				}else{
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					
				}
				if(searchString!=null && !searchString.equals("")) {					
					queryBuf.append(" and ( (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.remarks) like '%"+searchString+"%') or (UPPER(m.fromDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(to_char(m.complaintNo)) like '%"+searchString+"%') or (UPPER(m.complaintDesc) like '%"+searchString+"%') or (UPPER(m.complaintGivenBy) like '%"+searchString+"%') or (UPPER(m.toDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(m.equipmentName) like '%"+searchString+"%') or (UPPER(to_char(m.complaintDateTime)) like '%"+searchString+"%') )");
				}
				switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.complaintNo "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.complaintDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.fromDeptId.departmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.complaintGivenBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.complaintDateTime "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.toDeptId.departmentDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by m.equipmentName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by m.status "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by m.remarks "+sortDirection+"");
					break;
			}
				  StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.complaintNo) from ComplaintRecordingTbl m where m.fromDeptId.deptId='"+fromDept+"'" );
					 
					  if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						  queryBuf1.append(" and ");
						  queryBuf1.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
						 
						}else{
							  queryBuf1.append(" and ");
							queryBuf1.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
							
						}
						
						if(searchString!=null && !searchString.equals("")) {
							queryBuf1.append(" and ( (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.remarks) like '%"+searchString+"%') or (UPPER(m.toDeptId.departmentDesc) like '%"+searchString+"%'))");

							}
						Long size				=   (Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
						if(size!=null){
							listSize			=	size.intValue();
						}
						String query			=	queryBuf.toString();
						Query qry = session.createQuery(query).setMaxResults(pageSize);
						qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
						screeningList = (List<Object[]>) qry.list();
						session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList,listSize);
		}
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchComplaintDetails(Date fromDate,Date toDate,String toDept,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer deptID) {
			log.info("-----: searchComplaintDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize									=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				
				StringBuffer queryBuf = new StringBuffer("select m.complaintNo,m.complaintDesc,m.equipmentName,m.fromDeptId.departmentDesc,m.toDeptId.departmentDesc,m.status,m.statusRemarks,m.complaintGivenBy,m.complaintDateTime from ComplaintRecordingTbl m where m.status not in ('Cancel') and  m.toDeptId.deptId='"+toDept+"' ");
						
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					
				}else{
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ( (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.statusRemarks) like '%"+searchString+"%') or (UPPER(m.fromDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(to_char(m.complaintNo)) like '%"+searchString+"%') or (UPPER(m.complaintDesc) like '%"+searchString+"%') or (UPPER(m.complaintGivenBy) like '%"+searchString+"%') or (UPPER(m.toDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(m.equipmentName) like '%"+searchString+"%') or (UPPER(to_char(m.complaintDateTime)) like '%"+searchString+"%') )");

				}
				
				switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.complaintNo "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.complaintDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.fromDeptId.departmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.complaintGivenBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.complaintDateTime "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.toDeptId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by m.equipmentName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by m.status "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by m.statusRemarks "+sortDirection+"");
					break;
			}
				
				 StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.complaintNo) from ComplaintRecordingTbl m where m.status not in ('Cancel') and  m.toDeptId.deptId='"+toDept+"'" );
				  if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					  queryBuf1.append(" and ");
					  queryBuf1.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					}else{
						queryBuf1.append(" and ");
						queryBuf1.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					}
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ( (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.statusRemarks) like '%"+searchString+"%') or (UPPER(m.fromDeptId.departmentDesc) like '%"+searchString+"%') )");
					}
					Long size				=   (Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
					if(size!=null){
						listSize			=	size.intValue();
					}
					String query			=	queryBuf.toString();
					Query qry = session.createQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
					screeningList = (List<Object[]>) qry.list();
					session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
       	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList,listSize);
	}
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchComplaintRoleDetails(Date fromDate,Date toDate,String toDept,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer deptID) {
			log.info("-----: searchComplaintRoleDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize									=	0;
		
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				
				StringBuffer queryBuf = new StringBuffer("select m.complaintNo,m.complaintDesc,m.equipmentName,m.fromDeptId.departmentDesc,m.toDeptId.departmentDesc,m.status,m.statusRemarks,m.complaintGivenBy,m.complaintDateTime from ComplaintRecordingTbl m where m.status not in ('Cancel') ");
						
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					
				}else{
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					
				}
				if(toDept!=null && !toDept.equals("") && !toDept.equals("0")){
					queryBuf.append(" and ");
					queryBuf.append(" m.toDeptId.deptId='"+toDept+"' ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and (("+util.getTimeFunction()+"(m.complaintNo) like '%"+searchString+"%') or (UPPER(m.complaintDesc) like '%"+searchString+"%') or (UPPER(m.equipmentName) like '%"+searchString+"%') or (UPPER(m.complaintGivenBy) like '%"+searchString+"%') or (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.statusRemarks) like '%"+searchString+"%') or (UPPER(m.fromDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(m.toDeptId.departmentDesc) like '%"+searchString+"%'))");

				}
				
				switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.complaintNo "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.complaintDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.fromDeptId.departmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.complaintGivenBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.complaintDateTime "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.toDeptId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by m.equipmentName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by m.status "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by m.statusRemarks "+sortDirection+"");
					break;
			}
				
				 StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.complaintNo) from ComplaintRecordingTbl m where m.status not in ('Cancel') " );
				  if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					  queryBuf1.append(" and ");
					  queryBuf1.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					}else{
						queryBuf1.append(" and ");
						queryBuf1.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					}
				  if(toDept!=null && !toDept.equals("") && !toDept.equals("0")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.toDeptId.deptId='"+toDept+"' ");
					}
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and (("+util.getTimeFunction()+"(m.complaintNo) like '%"+searchString+"%') or (UPPER(m.complaintDesc) like '%"+searchString+"%') or (UPPER(m.equipmentName) like '%"+searchString+"%') or (UPPER(m.complaintGivenBy) like '%"+searchString+"%') or (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.statusRemarks) like '%"+searchString+"%') or (UPPER(m.fromDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(m.toDeptId.departmentDesc) like '%"+searchString+"%'))");

					}
					Long size				=   (Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
					if(size!=null){
						listSize			=	size.intValue();
					}
					String query			=	queryBuf.toString();
					Query qry = session.createQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
					screeningList = (List<Object[]>) qry.list();
					session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
       	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList,listSize);
	}
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public ComplaintRecordingTbl getComplaintDetails(ComplaintRecordingTbl code) {
			ArrayList<ComplaintRecordingTbl> li = null;
			ComplaintRecordingTbl bean = null;
			Session session 					= 	null;
			try {
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"from ComplaintRecordingTbl where complaintNo='"+code.getComplaintNo()+"'";
				Query query                     =  session.createQuery(qry); 
				query.setMaxResults(1).uniqueResult();
				 li = (ArrayList)query.list();
				 Iterator it = li.iterator();			 
				 if(it.hasNext()) {
					 bean =(ComplaintRecordingTbl)it.next();	
			  	 }
				 session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.clear();session.close();
				}
			}
			return bean;
		}
	
}
