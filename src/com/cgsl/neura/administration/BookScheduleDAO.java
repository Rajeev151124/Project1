package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Nov 12, 2012
 * @author Jayasree.Y
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked","deprecation"})
public class BookScheduleDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(BookScheduleDAO.class);
	Utility util					=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	 /**
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	public ArrayList<RosterDetailedTbl> search(Date fromDate,Date toDate){
		ArrayList<RosterDetailedTbl> list	=	new ArrayList<RosterDetailedTbl>();
		Session session 					= 	null;			
		Date date = new Date();		
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {			
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from RosterDetailedTbl p ";
			qry = qry+" where '"+sdf.format(date)+"' <= "+util.getDateFunction()+" (p.date) ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")) {					
				qry= qry+" and p.rosterHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and p.rosterHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'";
			}
			qry = qry+" order by p.rosterHeaderTbl.generatedDate";
			
			list=(ArrayList<RosterDetailedTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList scheduledates1(int m,int n) {
		
		ArrayList list	=	new ArrayList();
		try{
			String endDate	=	"";
			String month[] 	= 	{"31", "29", "31", "30", "31", "30", "31", "31", "30", "31", "30", "31"};
			String[] days 	= 	{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
			endDate			=	month[n-1];
			int endDate1	=	Integer.parseInt(endDate);
			Calendar from 	= 	Calendar.getInstance();
			Calendar to 	= 	Calendar.getInstance();
			from.set(m,n-1,1);
			to.set(m,n-1,endDate1);
			int daysDiff 	= 	(int)util.getDateDiffInDays(from.getTimeInMillis(),to.getTimeInMillis());	
			
			Date d = from.getTime();
			String UI_DATE_FORMAT = "dd/MM/yyyy";				
			for(int i=0;i<=daysDiff;i++){	
				ShedulingDetailsTbl vo = new ShedulingDetailsTbl();
				Calendar c = Calendar.getInstance();
				c.setTime(d);
				java.text.SimpleDateFormat sqlsdf =new java.text.SimpleDateFormat(UI_DATE_FORMAT);						
				vo.setDate(sqlsdf.format(c.getTime()));
				
				vo.setDay(days[d.getDay()]);
				list.add(vo);
				c.add(Calendar.DATE,1);
				d = c.getTime();
			}
		}catch(Exception e){
			log.error(e);
			util.printStackTraceMessage(e);
		}
		
		return list;
	}	
	public ArrayList scheduleTimeDetailsforGeneralSchedule(String s,long s1,int a1,String rosterID) {
		ArrayList list					=	new ArrayList();
		Session session 				= 	null;
		try {
			SimpleDateFormat sdf2 			=   new SimpleDateFormat("dd/MM/yyyy");	
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();		
			String shedulingDate   			=  sdf.format((Date)sdf2.parse(s));		
			String qry	=	"";
			if(a1==0){
				qry = "from RosterDetailedTbl b where b.rosterHeaderTbl.empDetailsTbl.employeeId="+s1+" and b.rosterHeaderTbl.rosterId ='"+rosterID+"' and "+util.getDateFunction()+"(b.date)='"+shedulingDate+"'";
			}else{
				qry = "from RosterDetailedTbl b where b.rosterHeaderTbl.empDetailsTbl.employeeId="+s1+" and b.rosterHeaderTbl.masterActivityAreaTbl.activityAreaId="+a1+" and b.rosterHeaderTbl.rosterId ='"+rosterID+"' and "+util.getDateFunction()+"(b.date)='"+shedulingDate+"'";
			}
			list=(ArrayList<RosterDetailedTbl>)session.createQuery(qry).list();		
			session.getTransaction().commit();			
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}	
	public ArrayList scheduleTimeDetailsforSchedule(String s,long s1,int a1) {
		ArrayList list					=	new ArrayList();
		Session session 				= 	null;
		try {
			SimpleDateFormat sdf1 			= 	new SimpleDateFormat("dd/MM/yyyy");
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String shedulingDate   			= 	sdf.format((Date)sdf1.parse(s));	
			String qry	=	"";
			if(a1==0){
				qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId="+s1+" and "+util.getDateFunction()+" (p.shedulingDate)='"+shedulingDate+"' and p.shedulingStatus!='Cancel'";
			}else{
				qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId="+s1+" and p.masterActivityAreaTbl.activityAreaId="+a1+" and "+util.getDateFunction()+" (p.shedulingDate)='"+shedulingDate+"' and p.shedulingStatus!='Cancel'";
			}
			list=(ArrayList<ShedulingDetailsTbl>)session.createQuery(qry).list();	
			session.getTransaction().commit();		
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public ArrayList slotListforGeneralSchedule(String from,String to,int i) {
		ArrayList list	=	new ArrayList();
		try {			
			SimpleDateFormat sdf=new SimpleDateFormat("HH:mm");
			SimpleDateFormat sdf1=new SimpleDateFormat("HH:mm");
			SimpleDateFormat sdf2=new SimpleDateFormat("HH:mm");				
			String stime=from;				
			String etime=to;				
            String mm ="";
			sdf.applyPattern("HH:mm");
			sdf1.applyPattern("HH:mm");
			sdf2.applyPattern("HH:mm");			
			Date d1=sdf.parse(stime);			
			Date d3=sdf2.parse(stime);			
			Date d2=sdf1.parse(etime);			
			long diff=d2.getTime()-d1.getTime();
			diff=diff/1000;		
			long timeInSeconds=diff;
			long hours=timeInSeconds/3600;		
			timeInSeconds=timeInSeconds-(hours*3600);
			long minutes=timeInSeconds/60;
			timeInSeconds=timeInSeconds-(minutes*60);
			long seconds=timeInSeconds;
			long minutes1=hours*60+minutes+seconds/60;
			long minutes2=(d3.getHours()*60)+d3.getMinutes();				
			long  slot=minutes1/i;			
			for(int k=0;k<=i;k++) {
			    int k1=(int)Math.floor(minutes2/60);
				int s23=(int)minutes2%60;				
				if(s23==0){
				  mm= "0"+s23;	
				}else{
					if(s23<10){
						mm= "0"+s23;
					}else{
					   mm= ""+s23;	
					}
				}				
				minutes2=minutes2+slot;
			    if(k1>12)  {		
			    	String time11=(k1-12)+":"+mm+" pm";				
			    	list.add(time11);			    	
			    } else if(k1==12){
			    	String time11=k1+":"+mm+" pm";				
			    	list.add(time11);
			    } else  {
			    	String time2=(k1)+":"+mm+" am";				
			    	list.add(time2);			    	
			    }
			}		 
		}catch(Exception e) { 
			log.error(e);
			util.printStackTraceMessage(e);
		}		
		return list;	
	}
	public int checkScheduleDetails(ShedulingDetailsTbl vo) {
		int count	=	0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());	
			StringBuffer queryBuf  	= 	new StringBuffer();
			if(vo.getMasterActivityAreaTbl()!=null && vo.getMasterActivityAreaTbl().getActivityAreaId()!=null ){
				queryBuf.append(" from ShedulingDetailsTbl s where s.masterActivityAreaTbl='"+vo.getMasterActivityAreaTbl().getActivityAreaId()+"'" +							
		                " and s.empDetailsTbl='"+vo.getEmpDetailsTbl().getEmployeeId()+"'" +
						" and "+util.getDateFunction()+"(s.shedulingDate)='"+sdf.format(vo.getShedulingDate())+"'" +
						"and s.fromTime='"+vo.getFromTime()+"' and s.toTime='"+vo.getToTime()+"' and s.shedulingStatus!='Cancel'");
			}else{
				queryBuf.append(" from ShedulingDetailsTbl s where " +							
		                " s.empDetailsTbl='"+vo.getEmpDetailsTbl().getEmployeeId()+"'" +
						" and "+util.getDateFunction()+"(s.shedulingDate)='"+sdf.format(vo.getShedulingDate())+"'" +
						"and s.fromTime='"+vo.getFromTime()+"' and s.toTime='"+vo.getToTime()+"' and s.shedulingStatus!='Cancel'");
			}
			
			if(vo.getPatientDetailsTbl()!=null && vo.getPatientDetailsTbl().getPatientId()!=null){
				queryBuf.append(" and s.patientDetailsTbl='"+vo.getPatientDetailsTbl().getPatientId()+"'");
			}else if(vo.getTemporaryPatientTbl()!=null && vo.getTemporaryPatientTbl().getTempPatientId()!=null){
				queryBuf.append(" and s.temporaryPatientTbl.tempPatientId='"+vo.getTemporaryPatientTbl().getTempPatientId()+"'");
			}
			ArrayList valList  = (ArrayList<ShedulingDetailsTbl>)session.createQuery(queryBuf.toString()).list();
			 
			if(valList.size() != 0) {
				count = 1;
			}
			
         session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return count;
	}
	//started by spandana(fix for allowing force booking for same slot)
	public int checkScheduleDetailsForForceBooking(ShedulingDetailsTbl vo) {
		int count	=	0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());	
			StringBuffer queryBuf  	= 	new StringBuffer();
			if(vo.getMasterActivityAreaTbl()!=null && vo.getMasterActivityAreaTbl().getActivityAreaId()!=null ){
				queryBuf.append(" from ShedulingDetailsTbl s where s.masterActivityAreaTbl='"+vo.getMasterActivityAreaTbl().getActivityAreaId()+"'" +							
		                " and s.empDetailsTbl='"+vo.getEmpDetailsTbl().getEmployeeId()+"'" +
						" and "+util.getDateFunction()+"(s.shedulingDate)='"+sdf.format(vo.getShedulingDate())+"'" +
						"and s.fromTime='"+vo.getFromTime()+"' and s.toTime='"+vo.getToTime()+"' and s.shedulingStatus!='Cancel'");
			}else{
				queryBuf.append(" from ShedulingDetailsTbl s where " +							
		                " s.empDetailsTbl='"+vo.getEmpDetailsTbl().getEmployeeId()+"'" +
						" and "+util.getDateFunction()+"(s.shedulingDate)='"+sdf.format(vo.getShedulingDate())+"'" +
						"and s.fromTime='"+vo.getFromTime()+"' and s.toTime='"+vo.getToTime()+"' and s.shedulingStatus!='Cancel'");
			}
			ArrayList valList  = (ArrayList<ShedulingDetailsTbl>)session.createQuery(queryBuf.toString()).list();
			 
			if(valList.size() > 0) {
				count = valList.size();
			}
			
         session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return count;
	}
	//ended by spandana
	public boolean bookGeneralSchedule(ShedulingDetailsTbl otVO){
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			session.save(otVO);
			session.getTransaction().commit();
			flag=true;	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	
	
	public void cancelSlot(String id,String remarks,String status,String cancedBy){
		UtilityDAO utilityDao= UtilityDAO.getInstance();
		String currentDate= utilityDao.getCurrentServerDate();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy hh:mm:ss aaa");
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		String todayTime=sdf.format(resultdate);
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update ShedulingDetailsTbl r set r.shedulingStatus='"+status+"',r.generatedBy='"+cancedBy+"',r.generatedDate='"+currentDate+"',r.generatedTime='"+todayTime+"',r.reasonForCancellation='"+remarks+"' where r.shedulingId='"+id+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	}
	
	public String  getScheduleIdUsingPatOrTempId(String id,String date){
		String scheduleID	=	"";
		SimpleDateFormat sdf1 			= 	new SimpleDateFormat("dd/MM/yyyy");
		Session session = HibernateUtil.getSessionFactory().openSession();
		Date currentDate = new Date();	
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select s.shedulingId from ShedulingDetailsTbl s where UPPER (s.shedulingStatus)!='CANCEL' and ("+util.getDateFunction()+"(s.shedulingDate)>='"+sdf.format(sdf1.parse(date))+"' or "
					+ "                          "+util.getDateFunction()+"(s.shedulingDate)>='"+sdf.format(currentDate)+"' and "+util.getDateFunction()+"(s.shedulingDate)<='"+sdf.format(sdf1.parse(date))+"')");
		    if(id!=null && !id.equals("")){
		    	if(id.contains("TP")){
		    		queryBuf.append(" and s.temporaryPatientTbl.tempPatientId='"+id+"'");
		    	}else {
		    		queryBuf.append(" and s.patientDetailsTbl.patientId='"+id+"'");
		    	}
		    	List list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
		    	if(list!=null && list.size()>0){
		    		for (int i = 0; i < list.size(); i++) {
		    			scheduleID	=	(String)list.get(i);
		    		}
		    	}
		    }
		    session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return scheduleID;
	}
	
	public EntityWithPageCount searchSchedule(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList = 	null;
		List screeningListSize =  null;
		List screeningListTemp = 	null;
		String sql ="";
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				 sql 		= "select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no, rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time,emp.employee_id \r\n" + 
				 		"from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0 and rdt.roster_date between    '"+sdf.format(fromDate)+"' and  '"+sdf.format(tDate)+"' and rdt.full_leave !=1 and emp.employement_status='active' order by department_desc,roster_from_time asc ";
				}else{
					 sql  		= "select rdt.roster_id,mdt.department_desc,  emp.first_name, emp.middle_name, emp.last_name, qualification, rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no, rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time,emp.employee_id from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0  and rdt.roster_date between today and today  and rdt.full_leave !=1 and emp.employement_status='active'   order by department_desc,roster_from_time asc" ;
					 
				}
				if(searchString!=null && !searchString.equals("")){
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					sql="select rdt.roster_id,mdt.department_desc,  emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no, rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time,emp.employee_id from master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and emp.employement_status='active' and ( UPPER(mdt.department_desc )like '%"+searchString+"%'  or UPPER(emp.first_name) like '%"+searchString+"%'  or UPPER(emp.last_name) like '%"+searchString+"%' or UPPER(emp.room_no) like '%"+searchString+"%' ) and rdt.roster_date between  '"+sdf.format(fromDate)+"' and  '"+sdf.format(tDate)+"' order by department_desc,rdt.roster_from_time asc ";
				}else{
					sql="select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no, rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time,emp.employee_id from master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and emp.employement_status='active' and ( UPPER(mdt.department_desc )like '%"+searchString+"%'  or UPPER(emp.first_name) like '%"+searchString+"%'  or UPPER(emp.last_name) like '%"+searchString+"%'  or UPPER(emp.room_no) like '%"+searchString+"%' ) and rdt.roster_date between today and today order by department_desc,rdt.roster_from_time asc ";
				}
					String query			=	sql.toString();
					screeningListSize=session.createSQLQuery(query).list();
					Query qry = session.createSQLQuery(query).setMaxResults(pageSize);
					qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
					screeningListTemp = (List) qry.list();
					screeningList = new ArrayList();
					for(Object serachArray: screeningListTemp) {
						
						Object[] searchArray1 = (Object[]) serachArray;
						
						Object[] serachArrayTemp = new Object[22];
						
						//String docName = "Dr."+searchArray1[2].toString()+" " + searchArray1[3].toString()+ " " +searchArray1[4].toString()+" " +searchArray1[5].toString();
						String docName = "Dr.";
						
						if(searchArray1[2].toString()!=null && !"".equals(searchArray1[2].toString())) {
							docName = docName +"  " +searchArray1[2].toString();
						}
						if(searchArray1[3].toString()!=null && !"".equals(searchArray1[3].toString())) {
							docName = docName +"  " +searchArray1[3].toString();
						}
						if(searchArray1[4].toString()!=null && !"".equals(searchArray1[4].toString())) {
							docName = docName +"  " +searchArray1[4].toString();
						}
						if(searchArray1[5].toString()!=null && !"".equals(searchArray1[5].toString())) {
							docName = docName +"  " +searchArray1[5].toString();
						}
						//searchArray1[2] = docName;
						serachArrayTemp[0] = searchArray1[0];
						serachArrayTemp[1] = searchArray1[1];
						serachArrayTemp[2] = docName;
						serachArrayTemp[3] = searchArray1[6];
						serachArrayTemp[4] = searchArray1[7];
						serachArrayTemp[5] = searchArray1[8];
						serachArrayTemp[6] = searchArray1[9];
						serachArrayTemp[7] = searchArray1[10];
						serachArrayTemp[8] = searchArray1[11];
						serachArrayTemp[9] = searchArray1[12];
						serachArrayTemp[10]= searchArray1[13];	
						serachArrayTemp[11] = searchArray1[14];
						serachArrayTemp[12] = searchArray1[15];
						serachArrayTemp[13] = searchArray1[16];	
						serachArrayTemp[14] = searchArray1[17];	
						serachArrayTemp[15] = searchArray1[18];	
						serachArrayTemp[16] = searchArray1[19];	
						serachArrayTemp[17] = searchArray1[20];	
						serachArrayTemp[18] = searchArray1[21];	
						screeningList.add(serachArrayTemp);
					}
					session.getTransaction().commit();
			}
            
			else{
				String query			=	sql.toString();
			
				 screeningListSize = session.createSQLQuery(query).list();
				Query qry 		= 	session.createSQLQuery(query).setMaxResults(pageSize);
				
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningListTemp 	= 	(List) qry.list();
				screeningList = new ArrayList();
				for(Object serachArray: screeningListTemp) {
					
					Object[] searchArray1 = (Object[]) serachArray;
					
					Object[] serachArrayTemp = new Object[22];
					
					String docName = "Dr.";
					//Removed toString() for getting null pointer exception
					if(searchArray1[2]!=null && !"".equals(searchArray1[2].toString())) {
						docName = docName +"  " +searchArray1[2].toString();
					}
					if(searchArray1[3]!=null && !"".equals(searchArray1[3].toString())) {
						docName = docName +"  " +searchArray1[3].toString();
					}
					if(searchArray1[4]!=null && !"".equals(searchArray1[4].toString())) {
						docName = docName +"  " +searchArray1[4].toString();
					}
					if(searchArray1[5]!=null && !"".equals(searchArray1[5].toString())) {
						docName = docName +"  " +searchArray1[5].toString();
					}
					//searchArray1[2] = docName;
					serachArrayTemp[0] = searchArray1[0];
					serachArrayTemp[1] = searchArray1[1];
					serachArrayTemp[2] = docName;
					serachArrayTemp[3] = searchArray1[6];
					serachArrayTemp[4] = searchArray1[7];
					serachArrayTemp[5] = searchArray1[8];
					serachArrayTemp[6] = searchArray1[9];
					serachArrayTemp[7] = searchArray1[10];
					serachArrayTemp[8] = searchArray1[11];
					serachArrayTemp[9] = searchArray1[12];				
					serachArrayTemp[10]= searchArray1[13];	
					serachArrayTemp[11] = searchArray1[14];
					serachArrayTemp[12] = searchArray1[15];
					serachArrayTemp[13] = searchArray1[16];	
					serachArrayTemp[14] = searchArray1[17];	
					serachArrayTemp[15] = searchArray1[18];
					serachArrayTemp[16] = searchArray1[19];	
					serachArrayTemp[17] = searchArray1[20];	
					serachArrayTemp[18] = searchArray1[21];	
					screeningList.add(serachArrayTemp);
				}
				session.getTransaction().commit();
			}
			
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPreviousEncounters(String patientID,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<EpisodeDetailsTbl> screeningList = 	null;
		List<EpisodeDetailsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientID+"' and e.status='close' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				default: 
					queryBuf.append(" order by e.generatedDate desc ");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public EntityWithPageCount searchPreviousEncounters2(String patientID,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<EpisodeServiceRenderedTbl> screeningList = 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl es where es.patientDetailsTbl.patientId='"+patientID+"' and es.paymentFlag=1 and es.deleteFlag!=0 and es.episodeDetailsTbl.episodeType='opd' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(es.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(es.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by es.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by es.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				default: 
					queryBuf.append(" order by es.episodeDetailsTbl.generatedDate desc ");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
// added for fetcing the 
	public ArrayList<RosterDetailedTbl> digitalScreanSearch(){
		Date currentDate = new Date();
		 SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
	       String formattedDate = dateFormat.format(currentDate);
		ArrayList list			=	null;
		String sql ="";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			if(formattedDate != null && !formattedDate.equals("") && formattedDate != null && !formattedDate.equals("")) {
				 sql 		= "select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no,emp.employee_id,rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0 and  mdt.department_desc  like 'GENERAL%' and rdt.roster_date between    '"+formattedDate+"' and  '"+formattedDate+"' and rdt.full_leave='0' and emp.employement_status='active' order by department_desc asc ";
			}
				String query			=	sql.toString();
				Query qry = session.createSQLQuery(query).setMaxResults(50);
				list = (ArrayList<RosterDetailedTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return list;
	}	
	
	
	
	public ArrayList<RosterDetailedTbl> digitalScreanForSpecilitySearch(){
		Date currentDate = new Date();
		 SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
	       String formattedDate = dateFormat.format(currentDate);
		ArrayList list			=	null;
		String sql ="";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			if(formattedDate != null && !formattedDate.equals("") && formattedDate != null && !formattedDate.equals("")) {
				 /* sql 		= "select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no,emp.employee_id,rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time,rht.resource_id  "
						  + "from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0  and  rdt.roster_date between    '"+formattedDate+"' and  '"+formattedDate+"' and rdt.full_leave='0' and emp.emp_type_id in ('1086','1106') and emp.employement_status='active' order by department_desc asc "; //and  mdt.department_desc  not like 'GENERAL%'
					*/ //sql 		= "select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no,emp.employee_id,rdt.break1_from_time ,rdt.break1_to_time,rdt.break2_from_time,rdt.break2_to_time,rdt.break3_from_time,rdt.break3_to_time,rdt.pl_from_time,rdt.pl_to_time  from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0  and  rdt.roster_date between    '"+formattedDate+"' and  '"+formattedDate+"' and rdt.full_leave='0' order by department_desc asc ";
				 sql 		= "select rdt.roster_id,mdt.department_desc, emp.first_name, emp.middle_name, emp.last_name, qualification,rdt.roster_date,rdt.full_leave,rdt.roster_from_time,rdt.roster_to_time,rdt.max_patients,rdt.day_id,emp.room_no,emp.employee_id,emp.doctor_details  "
						  + "from  master_department_tbl mdt,roster_detailed_tbl rdt,emp_details_tbl emp,roster_header_tbl rht where rht.dept_id = mdt.dept_id and rht.resource_id = emp.employee_id and rht.roster_id = rdt.roster_id and rht.max_patients > 0  and  rdt.roster_date between  '"+formattedDate+"' and  '"+formattedDate+"' "
						  		+ "and rdt.full_leave='0' and emp.emp_type_id in ('1086','1106') and emp.employement_status='active'"
						  		+ "  order by emp.first_name asc "; //and  mdt.department_desc  not like 'GENERAL%'
				
			}
				String query			=	sql.toString();
				Query qry = session.createSQLQuery(query).setMaxResults(50);
				list = (ArrayList<RosterDetailedTbl>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			util.printStackTraceMessage(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	private String getEmployeeIds(ArrayList<RosterDetailedTbl> roasterList) {
		
		List<String> roasterEmpIds = new ArrayList<>();
		if(roasterList != null && roasterList.size() >0 ) {
		for(RosterDetailedTbl roasterDetail:roasterList) {
			if(roasterDetail != null && roasterDetail.getRosterHeaderTbl() != null
					&& roasterDetail.getRosterHeaderTbl().getEmpDetailsTbl() != null &&  roasterDetail.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId() !=null) {
				roasterEmpIds.add(roasterDetail.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().toString());
			}
			
			return String.join(",", roasterEmpIds);
		}
		
	  }
		return "";
	}	
	
	
	
	
}