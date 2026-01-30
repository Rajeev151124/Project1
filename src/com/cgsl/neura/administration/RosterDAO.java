package com.cgsl.neura.administration;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.RosterHeaderTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * Nov 12, 2012
 * @author Jayasree.Y
 * @version
 * 
 * FEB 20,2013
 * @author Phanikumar Pullabhatla
 * Bug Fixing
 */
@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class RosterDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(RosterDAO.class);	
	Utility	util							=	Utility.getInstance();
	/**
	 * @param roastervo
	 * @param day
	 * @param fDate
	 * @param tDate
	 * @param detail
	 * @return
	 */
	public int checkingRosterNew1(RosterHeaderTbl roastervo,String day,String fDate,String tDate,RosterDetailedTbl detail) {
		SimpleDateFormat sdfd	=	new SimpleDateFormat(util.getDateFormat());
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		int val  				= 	0;
		try {	
			session.beginTransaction();
	     	String arrFrom[] 	= fDate.split("/");
			String arrTo[]   	= tDate.split("/");					
			
			Calendar from 		= Calendar.getInstance();
			Calendar to 		= Calendar.getInstance();
			from.set(Integer.parseInt(arrFrom[2]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[0]));
			to.set(Integer.parseInt(arrTo[2]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[0]));			
			to.add(Calendar.DATE, 1);
			
			Date dFrom	=	from.getTime();
			Date dTo	=	to.getTime();
			
			Long size  = (Long)session.createQuery("select count(rosterDetailedId) from RosterDetailedTbl b where b.rosterHeaderTbl.empDetailsTbl.employeeId ="+roastervo.getEmpDetailsTbl().getEmployeeId()+" and b.date >= '"+sdfd.format(dFrom)+"' and b.date < '"+sdfd.format(dTo)+"' and dayId='"+day+"' ").uniqueResult();
			
			if(size!=null && size.longValue()>0l) {
				val = 1;
			}
			session.getTransaction().commit();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return val;		
	}
	
	/**
	 * @param date1
	 * @param date2
	 * @return
	 */
	public  long TwodatesDifference(Date date1,Date date2) {
		long diffDays = 0L;
		Format formatter;
		try {
			Calendar calendar1 = Calendar.getInstance();
			Calendar calendar2 = Calendar.getInstance();
			if (date1 != null && date2!=null) {	            	
				formatter = new SimpleDateFormat("yyyy");
				int year = Integer.parseInt(formatter.format(date2));
				formatter = new SimpleDateFormat("MM");
				int month = Integer.parseInt(formatter.format(date2));
				formatter = new SimpleDateFormat("dd");
				int day = Integer.parseInt(formatter.format(date2));	            	
				formatter = new SimpleDateFormat("yyyy");
				int year1 = Integer.parseInt(formatter.format(date1));
				formatter = new SimpleDateFormat("MM");
				int month1 = Integer.parseInt(formatter.format(date1));
				formatter = new SimpleDateFormat("dd");
				int day1 = Integer.parseInt(formatter.format(date1));
				calendar1.set(year, month, day);
				calendar2.set(year1, month1, day1);
				long milliseconds1 = calendar1.getTimeInMillis();
				long milliseconds2 = calendar2.getTimeInMillis();
				long diff = milliseconds1 - milliseconds2;
				diffDays = diff / (24 * 60 * 60 * 1000);	               
			}
			return diffDays;
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
	        return 0;
		}
	}
	
	 /**
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList getDates(String fromDate,String toDate) {
		 ArrayList list=new ArrayList();
		 String arrFrom[] =fromDate.split("/");
		 String arrTo[] = toDate.split("/");
		 Calendar from = Calendar.getInstance();
		 Calendar to = Calendar.getInstance();
		 from.set(Integer.parseInt(arrFrom[2]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[0]));
		 to.set(Integer.parseInt(arrTo[2]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[0]));			
		 long days = util.getDateDiffInDays(from.getTimeInMillis(),to.getTimeInMillis());
		 					
		 Date dt=from.getTime();
		 int ii = 0;					
		 for(int i=0; i<=days;i++){
			 RosterHeaderTbl vo=new RosterHeaderTbl();
			 String DATE_FORMAT = "dd-MM-yyyy";
			 java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
			 sdf.format(dt);
			 vo.setDate(dt);										
			 list.add(ii,vo);					
			 Calendar c = Calendar.getInstance();
			 c.setTime(dt);
			 c.add(Calendar.DATE,1);
			 dt = c.getTime();					
		 }
		 return list;		
	}
	 
	/**
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<RosterDetailedTbl> search(Date fromDate,Date toDate){
		ArrayList<RosterDetailedTbl> list	=	new ArrayList<RosterDetailedTbl>();
		Session session 					= 	null;			
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from RosterDetailedTbl p ";
			qry = qry+" where '"+sdf.format(date)+"' <= p.date ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")) {					
				qry= qry+" and p.date between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry = qry+" order by p.date";
			list=(ArrayList<RosterDetailedTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			//log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}		
		
	/**
	 * @param rosterId
	 * @return
	 */
	public RosterDetailedTbl getRosterDetails(String rosterId) {
		RosterDetailedTbl    bean  = new RosterDetailedTbl();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(rosterId!=null && !rosterId.equals("")){
				bean  = (RosterDetailedTbl)session.createQuery("from RosterDetailedTbl p where p.rosterHeaderTbl.rosterId='"+rosterId+"' and p.rosterHeaderTbl.empDetailsTbl.employementStatus='active'").uniqueResult();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	public EntityWithPageCount searchRoster(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		Date date = new Date();
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select e.rosterHeaderTbl.rosterId,concat(e.rosterHeaderTbl.empDetailsTbl.firstName,concat(' ',e.rosterHeaderTbl.empDetailsTbl.lastName)),e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc,(select pa.rosterHeaderTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from RosterDetailedTbl pa where pa.rosterDetailedId=e.rosterDetailedId)," +
											" (select pa1.rosterHeaderTbl.masterWardTbl.wardName from RosterDetailedTbl pa1 where pa1.rosterDetailedId=e.rosterDetailedId),(select pa2.rosterHeaderTbl.masterActivityAreaTbl.activityAreaDesc from RosterDetailedTbl pa2 where pa2.rosterDetailedId=e.rosterDetailedId),e.date from RosterDetailedTbl e where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(e.date) and e.rosterHeaderTbl.empDetailsTbl.employementStatus='active'");
			*/
			StringBuffer queryBuf  		= 	new StringBuffer("select e.rosterHeaderTbl.rosterId,concat(e.rosterHeaderTbl.empDetailsTbl.firstName,concat(' ',e.rosterHeaderTbl.empDetailsTbl.lastName)),e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc,(select pa.rosterHeaderTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from RosterDetailedTbl pa where pa.rosterDetailedId=e.rosterDetailedId)," +
					" e.date,fromTime,toTime from RosterDetailedTbl e where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(e.date) and e.rosterHeaderTbl.empDetailsTbl.employementStatus='active'");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.date >= '"+sdf.format(fromDate)+"' and e.date < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.rosterId) like '%"+searchString+"%'))");
			}
			//queryBuf.append(" order by e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc,e.fromTime,e.date asc");
			switch(sortColumn) {
				
				case 1:
					queryBuf.append(" order by e.rosterHeaderTbl.empDetailsTbl.firstName "+sortDirection+" ");
					break;	
				case 2:
					queryBuf.append(" order by e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;	
				/*case 4:
					queryBuf.append(" order by e.rosterHeaderTbl.masterWardTbl.wardName "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.rosterHeaderTbl.masterActivityAreaTbl.activityAreaDesc "+sortDirection+"");
					break;*/
				case 4:
					queryBuf.append(" order by e.date "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.date "+sortDirection+" ,e.rosterHeaderTbl.empDetailsTbl.firstName "+sortDirection+"  ");
					break;
				
				default:
					queryBuf.append(" order by e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc,e.fromTime,e.date asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.rosterDetailedId) from RosterDetailedTbl e where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(e.date) and e.rosterHeaderTbl.empDetailsTbl.employementStatus='active'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.date >= '"+sdf.format(fromDate)+"' and e.date < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.rosterId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry 		= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchLeaveRoster(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		Date date = new Date();
		List<Object[]> screeningList = 	null;
		int size 	=	0;
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.rosterHeaderTbl.rosterId,concat(e.rosterHeaderTbl.empDetailsTbl.firstName,concat(' ',e.rosterHeaderTbl.empDetailsTbl.middleName),concat(' ',e.rosterHeaderTbl.empDetailsTbl.lastName)),(select pa.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc from RosterDetailedTbl pa where pa.rosterDetailedId=e.rosterDetailedId),(select pa.rosterHeaderTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from RosterDetailedTbl pa where pa.rosterDetailedId=e.rosterDetailedId)," +
										" (select pa1.rosterHeaderTbl.masterWardTbl.wardName from RosterDetailedTbl pa1 where pa1.rosterDetailedId=e.rosterDetailedId),(select pa2.rosterHeaderTbl.masterActivityAreaTbl.activityAreaDesc from RosterDetailedTbl pa2 where pa2.rosterDetailedId=e.rosterDetailedId),e.date,e.fullLeave,e.plFromTime,e.plToTime from RosterDetailedTbl e where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(e.date) and (e.fullLeave='1' or e.plFromTime is not null or e.plToTime is not null)  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(e.date) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.rosterId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.rosterHeaderTbl.rosterId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.rosterHeaderTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.rosterHeaderTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.rosterHeaderTbl.masterWardTbl.wardName "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.rosterHeaderTbl.masterActivityAreaTbl.activityAreaDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.date "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.rosterDetailedId) from RosterDetailedTbl e where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(e.date) and (e.fullLeave='1' or e.plFromTime is not null or e.plToTime is not null)  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and ("+util.getDateFunction()+"(e.date) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.rosterHeaderTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc) like '%"+searchString+"%') or (UPPER(e.rosterHeaderTbl.rosterId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry 		= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList<RosterDetailedTbl> searchRosterForLeave(RosterDetailedTbl bean,Date fromDate,Date toDate,int empType){
		ArrayList<RosterDetailedTbl> list	=	new ArrayList<RosterDetailedTbl>();
		Session session 					= 	null;			
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());		
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from RosterDetailedTbl p where p.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empTypeId="+empType+"" +
					" and p.rosterHeaderTbl.empDetailsTbl.employeeId="+bean.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId()+" and p.fullLeave='0'";
			if(toDate==null){//For partial day leaves
				qry = qry+" and '"+sdf.format(fromDate)+"' = "+util.getDateFunction()+"(p.date)";
			}else if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")) {//for full day leaves					
				qry= qry+" and "+util.getDateFunction()+"(p.date) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			
			list=(ArrayList<RosterDetailedTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/*public ArrayList scheduleTimeDetails(Date frmDte,Date toDte,long s1,String frmTime,String toTime) {
		ArrayList list					=	new ArrayList();
		Session session 				= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 			= 	new SimpleDateFormat("HH:mm");
			String qry	=	"";
			if(!frmTime.equals("") && !toTime.equals("")){//for partial leave on same day
				//String fTime	=	sdf1.format(sdf1.parse(frmTime));
				//String tTime	=	sdf1.format(sdf1.parse(toTime));
				String fTime	=	frmTime;
				String tTime	=	toTime;
				qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId="+s1+" and "+util.getDateFunction()+" (p.shedulingDate) = '"+sdf.format(frmDte)+"' and p.fromTime>='"+fTime+"' and p.toTime<='"+tTime+"' and p.shedulingStatus!='Cancel'";
			}else{//for full day leaves
				qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId="+s1+" and "+util.getDateFunction()+" (p.shedulingDate) between '"+sdf.format(frmDte)+"' and '"+sdf.format(toDte)+"' and p.shedulingStatus!='Cancel'";
			}
			
			list=(ArrayList<ShedulingDetailsTbl>)session.createQuery(qry).list();	
			session.getTransaction().commit();		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}*/
	public ArrayList scheduleTimeDetails(Date frmDte, Date toDte, long s1, String frmTime, String toTime) {
	    ArrayList list = new ArrayList();
	    Session session = null;
	    try {
	        session = HibernateUtil.getSessionFactory().openSession();
	        session.beginTransaction();

	        SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
	        SimpleDateFormat sdf24 = new SimpleDateFormat("HH:mm");
	        SimpleDateFormat sdf12 = new SimpleDateFormat("hh:mm a");
	        String fTime = "";
	        String tTime = "";
	        if (!frmTime.equals("") && !toTime.equals("")) {
	            fTime = sdf24.format(sdf24.parse(frmTime));
	            tTime = sdf24.format(sdf24.parse(toTime));
	            String qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId = " + s1 +
	                         " and " + util.getDateFunction() + "(p.shedulingDate) = '" + sdf.format(frmDte) + "' " +
	                         " and p.fromTime >= '" + fTime + "' and p.toTime <= '" + tTime + "' " +
	                         " and p.shedulingStatus != 'Cancel'";
	            // Execute the query
	            list = (ArrayList<ShedulingDetailsTbl>) session.createQuery(qry).list();
	        } else { // For full day leave
	            String qry = "from ShedulingDetailsTbl p where p.empDetailsTbl.employeeId = " + s1 +
	                         " and " + util.getDateFunction() + "(p.shedulingDate) between '" + sdf.format(frmDte) +
	                         "' and '" + sdf.format(toDte) + "' and p.shedulingStatus != 'Cancel'";

	            list = (ArrayList<ShedulingDetailsTbl>) session.createQuery(qry).list();
	        }

	        session.getTransaction().commit();
	    } catch (Exception e) {
	        util.printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return list;
	}
	
	public ArrayList<String> getRosterIdList(Date frmDte,Date toDte,long s1) {
		ArrayList<String> list			=	new ArrayList<String>();
		Session session 				= 	null;
		SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			if(toDte!=null){
				Calendar cal			=	Calendar.getInstance();
				cal.setTime(toDte);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate	=	cal.getTime();
				String qry	=	"select rosterHeaderTbl.rosterId from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.employeeId="+s1+" and r.date >= '"+sdf.format(frmDte)+"' and r.date < '"+sdf.format(tDate)+"' ";
				list		=	(ArrayList<String>)session.createQuery(qry).list();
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
		return list;
	}
	
	public boolean deleteRoster(String rosterId) {
		boolean headerFlag	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer query	=	new StringBuffer("delete from RosterDetailedTbl r where r.rosterHeaderTbl.rosterId in ('"+rosterId+"') ");
			Integer itemCount	=	session.createQuery(query.toString()).executeUpdate();
			if(itemCount!=null && itemCount.intValue()>0){
				StringBuffer query1	=	new StringBuffer("delete from RosterHeaderTbl r where r.rosterId in ('"+rosterId+"') ");
				Integer headerCount	=	session.createQuery(query1.toString()).executeUpdate();
				if(headerCount!=null && headerCount.intValue()>0){
					headerFlag		=	true;
					session.getTransaction().commit();
				}else{
					session.getTransaction().rollback();
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return headerFlag;
	}
	
	public boolean updateRoster(String rosterId,RosterDetailedTbl bean) {
		boolean headerFlag		=	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat()+" HH:mm:ss");
		try {
			session.beginTransaction();	
			StringBuffer query	=	new StringBuffer("update RosterDetailedTbl r set r.fromTime='"+sdf.format(bean.getFromTime())+"',r.toTime='"+sdf.format(bean.getToTime())+"',r.maxPatients='"+bean.getMaxPatients()+"' ");
			if(bean.getBreak1FromTime()!=null && bean.getBreak1ToTime()!=null){
				query.append(" ,r.break1FromTime='"+sdf.format(bean.getBreak1FromTime())+"',r.break1ToTime='"+sdf.format(bean.getBreak1ToTime())+"' ");
			}else{
				query.append(" ,r.break1FromTime="+null+",r.break1ToTime="+null+" ");
			}
			if(bean.getBreak2FromTime()!=null && bean.getBreak2ToTime()!=null){
				query.append(" ,r.break2FromTime='"+sdf.format(bean.getBreak2FromTime())+"',r.break2ToTime='"+sdf.format(bean.getBreak2ToTime())+"' ");
			}else{
				query.append(" ,r.break2FromTime="+null+",r.break2ToTime="+null+" ");
			}
			if(bean.getBreak3FromTime()!=null && bean.getBreak3ToTime()!=null){
				query.append(" ,r.break3FromTime='"+sdf.format(bean.getBreak3FromTime())+"',r.break3ToTime='"+sdf.format(bean.getBreak3ToTime())+"' ");
			}else{
				query.append(" ,r.break3FromTime="+null+",r.break3ToTime="+null+" ");
			}
			query.append(" where r.rosterHeaderTbl.rosterId in ('"+rosterId+"') ");

			Integer itemCount	=	session.createQuery(query.toString()).executeUpdate();
			if(itemCount!=null && itemCount.intValue()>0){
				StringBuffer query1	=	new StringBuffer("update RosterHeaderTbl r set r.fromTime='"+sdf.format(bean.getFromTime())+"',r.toTime='"+sdf.format(bean.getToTime())+"',r.maxPatients='"+bean.getMaxPatients()+"' where r.rosterId in ('"+rosterId+"') ");
				Integer headerCount	=	session.createQuery(query1.toString()).executeUpdate();
				if(headerCount!=null && headerCount.intValue()>0){
					headerFlag		=	true;
					session.getTransaction().commit();
				}else{
					session.getTransaction().rollback();
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return headerFlag;
	}
	//added by varshini
	public ArrayList<Object> getRosterDetailsList(Date frmDte,Date toDte,long s1) {
		ArrayList<Object> list			=	new ArrayList<Object>();
		Session session 				= 	null;
		SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			if(toDte!=null){
				Calendar cal			=	Calendar.getInstance();
				cal.setTime(toDte);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate	=	cal.getTime();
				String qry	=	"select fromTime,toTime,rosterHeaderTbl.rosterId from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.employeeId="+s1+" and r.date >= '"+sdf.format(frmDte)+"' and r.date < '"+sdf.format(tDate)+"' ";
				list		=	(ArrayList<Object>)session.createQuery(qry).list();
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
		return list;
	}
	public ArrayList<Object> getRosterDetailsListWithDay(Date frmDte,Date toDte,long s1,String day) {
		ArrayList<Object> list			=	new ArrayList<Object>();
		Session session 				= 	null;
		SimpleDateFormat sdf 			= 	new SimpleDateFormat(util.getDateFormat());
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			if(toDte!=null){
				Calendar cal			=	Calendar.getInstance();
				cal.setTime(toDte);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate	=	cal.getTime();
				String qry = "select fromTime, toTime, rosterHeaderTbl.rosterId from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.employeeId = " + s1 + " and r.date >= '" + sdf.format(frmDte) + "' and r.date < '" + sdf.format(tDate) + "' and dayId = '" + day + "' and not exists (select 1 from RosterDetailedTbl rd where rd.rosterHeaderTbl.empDetailsTbl.employeeId = " + s1 + " and rd.date > '" + sdf.format(frmDte) + "' and rd.date < '" + sdf.format(tDate) + "' and rd.dayId = '" + day + "')";
			list		=	(ArrayList<Object>)session.createQuery(qry).list();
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
		return list;
	}
	// Added by Anilkumar for the multiple roster restriction...
	
	public boolean isRosterExistsForDoctorAndDate(Long doctorId, Date date, String fromTime, String toTime) {
	    Session session = null;
	    try {
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	        String formattedDate = dateFormat.format(date);  
	        fromTime = formatTimeString(fromTime);
	        toTime = formatTimeString(toTime);
	        Date parsedFromTime = timeFormat.parse(fromTime); 
	        Date parsedToTime = timeFormat.parse(toTime); 
	        session = HibernateUtil.getSessionFactory().openSession();
	        session.beginTransaction();
	        String hql = "SELECT COUNT(r) FROM RosterDetailedTbl r WHERE r.rosterHeaderTbl.empDetailsTbl.employeeId = :doctorId AND r.date = :date AND ((r.fromTime <= :toTime AND r.toTime >= :fromTime))";
	        Query query = session.createQuery(hql);
	        query.setParameter("doctorId", doctorId);
	        query.setParameter("date", date);  
	        query.setParameter("fromTime", parsedFromTime); 
	        query.setParameter("toTime", parsedToTime);  

	        // Execute the query and get the result
	        Long count = (Long) query.uniqueResult();
	        session.getTransaction().commit();
	        return count > 0;

	    } catch (Exception e) {
	        if (session != null) {
	            session.getTransaction().rollback(); 
	        }
	        e.printStackTrace();
	        return false;
	    } finally {
	        if (session != null) {
	            session.close(); 
	        }
	    }
	}
   // Added by Anilkumar
	
	private String formatTimeString(String time) {
	    String[] parts = time.split(":");
	    if (parts.length == 3) {
	        String hour = parts[0].length() == 1 ? "0" + parts[0] : parts[0];
	        String minute = parts[1].length() == 1 ? "0" + parts[1] : parts[1]; 
	        String second = parts[2].length() == 1 ? "0" + parts[2] : parts[2]; 

	        return "1970-01-01 " + hour + ":" + minute + ":" + second + ".0"; 
	    } else {
	        return time; 
	    }
	}

}