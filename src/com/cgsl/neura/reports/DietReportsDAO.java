package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;


@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class DietReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(DietReportsDAO.class);
	Utility util						=	Utility.getInstance();
	public ArrayList searchPatientExtraRoomServicesReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId," +
															 " e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
															 " e.msMatServiceHeaderSpTbl.materialDesc,"+util.getDateFunction()+"(e.generatedDate)," +
															 " e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.servicePrice,e.quantity" +
															 " from EpisodeServiceRenderedTbl e where e.masterMaterialGroupSpTbl.materialGroupSpId='172' and e.deleteFlag='1'");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
							" e.msMatServiceHeaderSpTbl.materialDesc,"+util.getDateFunction()+"(e.generatedDate),e.empDetailsTblOnBehalfOrderBy.firstName," +
							" e.empDetailsTblOnBehalfOrderBy.lastName,e.servicePrice,e.quantity order by e.patientDetailsTbl.patientId desc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object[]	obj	=	(Object[]) it.next();
				String patId		=	"";
				String epId			=	"";
				BookBedTbl	bookbed	=	null;
				String	roomNo		=	"";	
				
				if(obj!=null){
					if(obj.length>0 && obj[0]!=null){
						patId	=	obj[0].toString();
					}
					if(obj.length>1 && obj[1]!=null){
						epId	=	obj[1].toString();
					}

					if(!patId.equals("") && !epId.equals("")){
						bookbed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId",epId);
					}
					if(bookbed!=null){
						if(bookbed.getMasterRateTypeTbl()!=null){
							roomNo	=	bookbed.getMasterRateTypeTbl().getRateTypeDesc();
						}
						if(!roomNo.equals("")){
							obj[1]	=	roomNo;
						}else{
							obj[1]	=	"";
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){
				session.close();
        	}
		}
		return list;
	}
	
	public ArrayList dietReport(Date fromDate, Date toDate) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> list = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1 =	sdf.format(fromDate);
				String S2 = sdf.format(toDate);
				session.beginTransaction();
				list = (ArrayList)session.createSQLQuery("select * from table(diet_break_report('"+S1+"','"+S2+"'))").list();
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList snacksreport(Date fromDate, Date toDate) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> list = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1 =	sdf.format(fromDate);
				String S2 = sdf.format(toDate);
				session.beginTransaction();
				list = (ArrayList)session.createSQLQuery("select * from table(diet_snacks_report('"+S1+"','"+S2+"'))").list();
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
public ArrayList getDietDesc(String  episodeId,String dat){
	ArrayList list 				= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		String qry				=	" select  m.masterDietTypeTbl.dietTypeId,m.masterDietTypeTbl.dietTypeDesc,m.mealType from DieticianWorklistTbl m where  m.episodeDetailsTbl.episodeId='"+episodeId+"' and m.generatedDate='"+dat+"' ";
		list					=	(ArrayList)session.createQuery(qry).list();
		
		session.getTransaction().commit();
	} catch (Exception e) {
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}
}
