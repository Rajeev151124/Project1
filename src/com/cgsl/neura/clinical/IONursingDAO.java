package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PatientIoDetailsTbl;
import com.cgsl.neura.bean.PatientIoTimingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class IONursingDAO {
	org.apache.log4j.Logger log					=	Logger.getLogger(IONursingDAO.class);	
	public ArrayList getisBedBooked(String patientId,String epiId) {
		
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		ArrayList list                          = 	new  ArrayList();
		try {						
			session.beginTransaction();
			String hql                          =  	" from BookBedTbl t where  patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+epiId+"'";
			list                                = 	(ArrayList) session.createQuery(hql).list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list;
	}
	
	public boolean checkRecordStatus(PatientIoDetailsTbl bean) {
		
		boolean flag 							=	false;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		ArrayList list                          =  	new  ArrayList();
		Utility util				=	Utility.getInstance();
		try{
			
			session.beginTransaction();
			//Added by spandana for date validation
			long serverTime							=	System.currentTimeMillis();
			Date date								=	new Date(serverTime);
			String hql                          =   " from PatientIoDetailsTbl e where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and fromTime='"+bean.getFromTime()+"' and toTime='"+bean.getToTime()+"'"
													+ "and generatedDate = '"+util.getCurrentServerDate()+"'";
			list                                = 	(ArrayList) session.createQuery(hql).list();
			session.getTransaction().commit();
			if(list!=null){
				if(list.size()>0){
					flag = true;
				}
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
	public ArrayList<PatientIoDetailsTbl> search(Date fromDate,Date toDate){
		
		ArrayList<PatientIoDetailsTbl> list=new ArrayList<PatientIoDetailsTbl>();
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		try{
						
			session.beginTransaction();
			String qry="from PatientIoDetailsTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.recordingDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			list=(ArrayList<PatientIoDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list;
	}

	public ArrayList getDisplayPatientIoDetailsTbl(String Id){
		
		ArrayList<PatientIoDetailsTbl> nurseIOtList		=	null;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();	
		try	{			
			session.beginTransaction();
			String hql                      =  "from  PatientIoDetailsTbl t where t.ioId = '"+Id+"'";             
			nurseIOtList 					=  (ArrayList<PatientIoDetailsTbl>) session.createQuery(hql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return nurseIOtList;
	} 
	
	public ArrayList<PatientIoTimingTbl> getDisplayPatientIoTimingTbl(String id) {
	    ArrayList<PatientIoTimingTbl> nurseIOTimeList = new ArrayList<>();
	    Session session = HibernateUtil.getSessionFactory().openSession();	
	    try {
	        session.beginTransaction();
	        String hql = "from PatientIoTimingTbl t where t.patientIoDetailsTbl.ioId = :ioId order by id";
	        List<PatientIoTimingTbl> resultList = session.createQuery(hql) .setParameter("ioId", id) .list();
	        nurseIOTimeList = new ArrayList<>(resultList);

	        // Log the fetched data for debugging purposes
	        log.info("Fetched nurseIOTimeList: " + nurseIOTimeList);

	        session.getTransaction().commit();
	    } catch (Exception e) {
	        session.getTransaction().rollback();
	        log.error("Error fetching data: ", e);
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return nurseIOTimeList;
	}

	public boolean getDeletePatientIoTimingTbl(String Id){
		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		boolean flag                        = 	false;
		try	{			
			session.beginTransaction();
			Query qry						=	session.createQuery(" delete from  PatientIoTimingTbl t where t.patientIoDetailsTbl.ioId = '"+Id+"'");                     ;
			qry.executeUpdate();
			session.getTransaction().commit();		
			flag                        	=	true;
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
	public EntityWithPageCount searchIOChart(Date fromDate,Date toDate,String patientId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<PatientIoDetailsTbl> screeningList = 	null;
		List<PatientIoDetailsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientIoDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.recordingDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId ='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByNurseId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByDoctorId.firstName) like '%"+searchString+"%') or (UPPER(e.ioId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.ioId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.empDetailsTblByNurseId.firstName "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientIoDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
 }