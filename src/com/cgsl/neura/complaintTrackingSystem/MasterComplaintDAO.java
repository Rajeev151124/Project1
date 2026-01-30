package com.cgsl.neura.complaintTrackingSystem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterComplaintTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class MasterComplaintDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(MasterComplaintDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	
		public boolean save(Object mct) {
			log.info("-----: SAVE :-------");
			boolean flag 					= 	false;
			Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				session.save(mct);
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
			Long equipNo=0l;
			Long equipNo1=0l;
			try{
				Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				log.info("......................................");
			    list			    =   (ArrayList)session.createQuery("select max(c.equipmentId) from MasterComplaintTbl c").list();
			     equipNo1 =  (Long) list.get(0);
			     if(equipNo1!=null){
			    	 equipNo =  (Long) list.get(0);
			     }else{
			    	 equipNo =  0l;
			     }
			    session.getTransaction().commit();
			} catch(Exception e) {
				e.printStackTrace();
				log.error(e);
			}
			return equipNo;
		}
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchEquipmentMasterDetails(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchEquipmentMasterDetails Method :-----");
			List<Object[]> screeningList		= 	null;
			int listSize									=	0;
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.equipmentId,m.equipmentDesc,m.deptId.departmentDesc,m.manufacturer,m.model,m.status,m.insurance from MasterComplaintTbl m ");
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" where ( (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.deptId.departmentDesc) like '%"+searchString+"%') or (UPPER(m.equipmentDesc) like '%"+searchString+"%') or (UPPER(to_char(m.equipmentId)) like '%"+searchString+"%') or (UPPER(m.manufacturer) like '%"+searchString+"%') or (UPPER(m.model) like '%"+searchString+"%') )");

				}
				
				switch(sortColumn) {
				case 0:
					queryBuf.append(" order by m.equipmentId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by m.equipmentDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.deptId.departmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.manufacturer "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.locationId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.status "+sortDirection+"");
					break;
			}
				
				 StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.equipmentId) from MasterComplaintTbl m " );
				 if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" where (("+util.getTimeFunction()+"(m.equipmentId) like '%"+searchString+"%') or (UPPER(m.equipmentDesc) like '%"+searchString+"%') or (UPPER(m.manufacturer) like '%"+searchString+"%') or (UPPER(m.model) like '%"+searchString+"%') or (UPPER(m.status) like '%"+searchString+"%') or (UPPER(m.deptId.departmentDesc) like '%"+searchString+"%'))");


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
		
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public MasterComplaintTbl getEquipmentMasterDetails(MasterComplaintTbl code) {
			ArrayList<MasterComplaintTbl> li = null;
			MasterComplaintTbl bean = null;
			Session session 					= 	null;
			try {
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"from MasterComplaintTbl where equipmentId='"+code.getEquipmentId()+"'";
				Query query                     =  session.createQuery(qry); 
				query.setMaxResults(1).uniqueResult();
				 li = (ArrayList)query.list();
				 Iterator it = li.iterator();			 
				 if(it.hasNext()) {
					 bean =(MasterComplaintTbl)it.next();	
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
