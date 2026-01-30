package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.OTRoasterVO;
import com.cgsl.neura.bean.OTSchedulingSlotVO;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","deprecation"})
public class OTBookingStatusDAO {
	Utility util 						= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(OTBookingStatusDAO.class);
	public ArrayList bookingSearch(OtRequestDetailsTbl vo) {		
		ArrayList<OtRequestDetailsTbl> list		=	new ArrayList<OtRequestDetailsTbl>();
		Session session 						= 	null;	
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		try {			
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();				
			if(!vo.getStatus().equalsIgnoreCase("")){				
				String query = "from OtRequestDetailsTbl r where r.status='"+vo.getStatus()+"'";				
				if(vo.getPatientDetailsTbl() != null) {					
					query = query + " and r.patientDetailsTbl.patientId = '"+vo.getPatientDetailsTbl().getPatientId()+"'";					
				}
				if(vo.getDateFrom() != null && vo.getDateTo() != null) {					
					Date   tDate 		= 	null;
					Calendar cal2		=	Calendar.getInstance();
					cal2.setTime(vo.getDateTo());
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
					query = query + " and r.reqDate >= '"+sdf.format(vo.getDateFrom())+"' and r.reqDate < '"+sdf.format(tDate)+"'";					
				}
				if(vo.getMasterDepartmentTblByReqDepartmentId() != null) {					
					query = query + " and r.masterDepartmentTblByReqDepartmentId.deptId = "+vo.getMasterDepartmentTblByReqDepartmentId().getDeptId()+"";
									}
				if(vo.getOtRequestId() != null && !vo.getOtRequestId().equals("")) {					
					query = query + " and r.otRequestId='"+vo.getOtRequestId()+"'";					
				}
				if(vo.getMasterActivityAreaTbl() != null) {					
					query = query + " and r.masterActivityAreaTbl.activityAreaId = "+vo.getMasterActivityAreaTbl().getActivityAreaId()+"";					
				}
				query = query +"order by r.otRequestId desc";
				list  = (ArrayList)session.createQuery(query).list();
				Iterator it=list.iterator();
				while(it.hasNext()){
					OtRequestDetailsTbl ot=(OtRequestDetailsTbl)it.next();
					if(!vo.getStatus().equals("Pending")){
						List sList=session.createQuery("from OtShedulingTbl where otRequestDetailsTbl.otRequestId='"+ot.getOtRequestId()+"'").list();
						Iterator sit=sList.iterator();
						while(sit.hasNext()){
							OtShedulingTbl ots=(OtShedulingTbl)sit.next();
							ot.setOperationDate(ots.getOperationDate());
							ot.setStartTime(ots.getStartTime());
							ot.setEndTime(ots.getEndTime());
							ot.setOtSchedulingId(ots.getOtShedulingId());
							ot.setEpisodeId(ots.getEpisodeDetailsTbl().getEpisodeId());
							ot.setScheduledSurgeon(util.getDoctorFullName(ots.getEmpDetailsTblBySurgeonId()));
							ot.setScheduledAnesthetist(util.getDoctorFullName(ots.getEmpDetailsTblByAnesthetisticId()));
						}
					}
				}				
			}
			session.getTransaction().commit();
		}
		catch(Exception e){ 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;
	}	
	public ArrayList findOTRequestDetails(String requestId) {		
		ArrayList<OtRequestDetailsTbl> list		=	new ArrayList<OtRequestDetailsTbl>();
		Session session 						= 	null;	
		try {			
			session  							=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	
			String query = "from OtRequestDetailsTbl r where r.otRequestId='"+requestId+"'";
			list  = (ArrayList)session.createQuery(query).list();				
			session.getTransaction().commit();						
		}
		catch(Exception e){ 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;
	}
	public ArrayList dates1(int m,int n) {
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
			Date d 			= 	from.getTime();
			String UI_DATE_FORMAT = "dd/MM/yyyy";					
			for(int i=0;i<=daysDiff;i++) {	
				OTSchedulingSlotVO    outputVO  = new OTSchedulingSlotVO();
				Calendar c = Calendar.getInstance();
				c.setTime(d);
				java.text.SimpleDateFormat sqlsdf =new java.text.SimpleDateFormat(UI_DATE_FORMAT);							
				outputVO.setDate(sqlsdf.format(c.getTime()));
				outputVO.setDay(days[d.getDay()]);
				list.add(outputVO);
				c.add(Calendar.DATE,1);
				d = c.getTime();
			}
		}catch(Exception e){
			log.error(e);
		}
		return list;
	}
	public ArrayList slotList(String from,String to) {
		ArrayList list		=	new ArrayList();
		try {
			String s1time	=	from;
			String e1time	=	to;
			String temp5[]=null;
			String o="";
			int m=0; 
			String temp[]	=	s1time.split(" ");
			String temp2	=	temp[1];
			String temp6[]	=	e1time.split(" ");
			if(temp2.equalsIgnoreCase("pm")) {
			}else {
				if(temp2.equalsIgnoreCase("am")) {
				}
						
			}if(temp6[1].equalsIgnoreCase("pm")) {
				 temp5		=	temp6[0].split(":");
				 String f	=	temp5[0];
				 m			=	Integer.parseInt(f)+12;
				 o			=	(m+":"+temp5[1]);								
			}else {
				if(temp6[1].equalsIgnoreCase("am")) {
					 temp5		=	temp6[0].split(":");
					 String f	=	temp5[0];
					 m			=	Integer.parseInt(f);
					 o			=	(m+":"+temp5[1]);
			     }	
			 }
			 String etime			=	o;			
			 int count				=	0;
			 String time1[]			=	etime.split(":");
			 for(int k=0;k<=Integer.parseInt(time1[0]);k++) {				
				 if(count!=Integer.parseInt(time1[0])) {
					count	=	count+1;				
					if(count>=12)  {
						int ss=count;
						int frmTime = 12;
						if(ss-12 != 0){
							frmTime = (ss-12);
						}	
						String time2	=	frmTime+":"+"00 pm";
						OtShedulingTbl osVO	=	new OtShedulingTbl();
						osVO.setSlotTime(time2);
						list.add(time2);
					} else {					
						String time2			=	count+":"+"00 am";				
						OtShedulingTbl osVO	=	new OtShedulingTbl();
						osVO.setSlotTime(time2);
						list.add(time2);
					}
				}else{
					if(count>=12)  {
						int ss=count;
						int frmTime = 12;
						if(ss-12 != 0){
							frmTime = (ss-12);
						}	
						String time2	=	frmTime+":"+"59 pm";
						OtShedulingTbl osVO	=	new OtShedulingTbl();
						osVO.setSlotTime(time2);
						list.add(time2);
					}
				}
			}
		}catch(Exception e){
			log.error(e);
		}			
		return list;
	}
	
	public ArrayList slotListWith24HrsFormat(String from,String to) {
		ArrayList list		=	new ArrayList();
		try {
			String e1time	=	to;
			String temp5[]=null;
			String o="";
			int m=0; 
			String temp6[]	=	e1time.split(" ");
			if(temp6[1].equalsIgnoreCase("pm")) {
				 temp5		=	temp6[0].split(":");
				 String f	=	temp5[0];
				 m			=	Integer.parseInt(f)+12;
				 o			=	(m+":"+temp5[1]);								
			}else {
				if(temp6[1].equalsIgnoreCase("am")) {
					 temp5		=	temp6[0].split(":");
					 String f	=	temp5[0];
					 m			=	Integer.parseInt(f);
					 o			=	(m+":"+temp5[1]);
			     }	
			 }
			 String etime			=	o;			
			 int count				=	0;
			 String time1[]			=	etime.split(":");
			 for(int k=0;k<=Integer.parseInt(time1[0]);k++) {				
				if(count!=Integer.parseInt(time1[0])) {
					count	=	count+1;				
					if(count>=12)  {
						String time2	=	count+":"+"00 ";
						OtShedulingTbl osVO	=	new OtShedulingTbl();
						osVO.setSlotTime(time2);
						list.add(time2);
					} else {					
						String time2			=	count+":"+"00 ";				
						OtShedulingTbl osVO	=	new OtShedulingTbl();
						osVO.setSlotTime(time2);
						list.add(time2);
					}
				}				
			}
		}catch(Exception e){
			log.error(e);
		}			
		return list;
	}
	public ArrayList scheduleTimeDetails(String s,String s1) {
		ArrayList<OtShedulingTbl> list		=	new ArrayList<OtShedulingTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String query	=   "from OtShedulingTbl t where "+util.getDateFunction()+"(t.operationDate)='"+sdf.format(sdf1.parse(s))+"' ";
			list  = (ArrayList<OtShedulingTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}				
		return list;
	}
	
	public ArrayList scheduleTimeDetailsForActivityArea(String s,String s1) {
		ArrayList<OtShedulingTbl> list		=	new ArrayList<OtShedulingTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			Date   tDate 		= 	null;
			Calendar cal2		=	Calendar.getInstance();
			cal2.setTime(sdf1.parse(s));
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			
			String query	=   "from OtShedulingTbl t where t.operationDate >= '"+sdf.format(sdf1.parse(s))+"' and t.operationDate < '"+sdf.format(tDate)+"' and t.masterActivityAreaTbl.activityAreaId="+s1;	
			list  = (ArrayList<OtShedulingTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}				
		return list;
	}
	
	public OTRoasterVO roasterDetails(String s,String reqDept) {
		OTRoasterVO rvo 	= 	new OTRoasterVO();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
			Date date = new Date();
			// Populating Surgeon's list
			ArrayList surgeonList=new ArrayList();
		    String surgeonQuery="from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empFlag='Surgeon' and r.date='"+sdf.format(date)+"' and r.rosterHeaderTbl.masterActivityAreaTbl="+reqDept+"" +
		    		" and r.rosterHeaderTbl.empDetailsTbl.employeeId not in (select distinct s.empDetailsTblBySurgeonId.employeeId from OtShedulingTbl s where s.operationDate='"+sdf.format(date)+"')";
		    ArrayList   list  = (ArrayList<OtShedulingTbl>)session.createQuery(surgeonQuery).list();		
		    Iterator it       =  list.iterator();			
			while(it.hasNext()) {
				OTSchedulingSlotVO otvo	    =		new OTSchedulingSlotVO();
				RosterDetailedTbl  vo    	= 		(RosterDetailedTbl)it.next();
				if(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Surgeon")) {						
					otvo.setSurgeonName(vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().toString());								
					otvo.setResourceDesc(vo.getRosterHeaderTbl().getEmpDetailsTbl().getFirstName());
					otvo.setEmpFlag(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag());
					otvo.setSlotDate(s);
					surgeonList.add(otvo);
				}
			}
			rvo.setSurgeonList(surgeonList);			
			// Populating Nurse's list
			ArrayList nurseList=new ArrayList();
			String nurseQuery="from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empFlag='Nurse' and r.date='"+sdf.format(date)+"' and r.rosterHeaderTbl.masterActivityAreaTbl="+reqDept+"" +
		    		" and r.rosterHeaderTbl.empDetailsTbl.employeeId  not in (select distinct s.empDetailsTblBySurgeonId.employeeId from OtShedulingTbl s where s.operationDate='"+sdf.format(date)+"')";
		    ArrayList   list1  = (ArrayList<OtShedulingTbl>)session.createQuery(nurseQuery).list();		
		    Iterator 	it1    =  list1.iterator();			
		    while(it1.hasNext()) {
				OTSchedulingSlotVO otvo	    =		new OTSchedulingSlotVO();
				RosterDetailedTbl  vo    	= 		(RosterDetailedTbl)it1.next();
				if(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Nurse")){
					otvo.setNurseName(vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().toString());
					otvo.setResourceDesc(vo.getRosterHeaderTbl().getEmpDetailsTbl().getFirstName());
					otvo.setEmpFlag(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag());
					otvo.setSlotDate(s);
					nurseList.add(otvo);
				}
			}
			rvo.setNurseList(nurseList);

			// Populating OT Technican's list
			ArrayList otTechnicanList=new ArrayList();
			String otTechnicanQuery="from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empFlag='OT Technician' and r.date='"+sdf.format(date)+"' and r.rosterHeaderTbl.masterActivityAreaTbl="+reqDept+"" +
		    		" and r.rosterHeaderTbl.empDetailsTbl.employeeId  not in (select distinct s.empDetailsTblBySurgeonId.employeeId from OtShedulingTbl s where s.operationDate='"+sdf.format(date)+"')";
		    ArrayList   list2  = (ArrayList<OtShedulingTbl>)session.createQuery(otTechnicanQuery).list();		
		    Iterator 	it2       =  list2.iterator();			
		    while(it2.hasNext()) {
				OTSchedulingSlotVO otvo	    =		new OTSchedulingSlotVO();
				RosterDetailedTbl  vo    	= 		(RosterDetailedTbl)it2.next();
				if(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("OT Technician")){
					otvo.setTechnicianName(vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().toString());
					otvo.setResourceDesc(vo.getRosterHeaderTbl().getEmpDetailsTbl().getFirstName());
					otvo.setEmpFlag(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag());
					otvo.setSlotDate(s);
					otTechnicanList.add(otvo);
				}
			}
			rvo.setOtTechnicanList(otTechnicanList);
				
			// Populating Anesthetist's list
			ArrayList anesthetistList=new ArrayList();
			String anesthetistQuery="from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empFlag='Anesthetist' and r.date='"+sdf.format(date)+"' and r.rosterHeaderTbl.masterActivityAreaTbl="+reqDept+"" +
		    		" and r.rosterHeaderTbl.empDetailsTbl.employeeId  not in (select distinct s.empDetailsTblBySurgeonId.employeeId from OtShedulingTbl s where s.operationDate='"+sdf.format(date)+"')";
		    ArrayList   list3  = (ArrayList<OtShedulingTbl>)session.createQuery(anesthetistQuery).list();		
		    Iterator 	it3       =  list3.iterator();			
		    while(it3.hasNext()) {
				OTSchedulingSlotVO otvo	    =		new OTSchedulingSlotVO();
				RosterDetailedTbl  vo    	= 		(RosterDetailedTbl)it3.next();				
				if(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Anesthetist")){
					otvo.setAnesthetisticName(vo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().toString());
					otvo.setResourceDesc(vo.getRosterHeaderTbl().getEmpDetailsTbl().getFirstName());
					otvo.setEmpFlag(vo.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag());
					otvo.setSlotDate(s);
					anesthetistList.add(otvo);
				}
			}
			rvo.setAnesthetistList(anesthetistList);
			session.getTransaction().commit();		
		}
		catch(Exception e){
			log.error(e);
			session.getTransaction().rollback(); 
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return rvo;
	}
	public int checkRequestDetails(OtShedulingTbl vo) {
		String Id   =  "";
		int count = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {	
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String convertedDate=null;
			if(vo.getOperationDate()!=null){
							convertedDate = sdf.format(vo.getOperationDate());
						}
			session.beginTransaction();				
			String query =  "select s.otShedulingId from OtShedulingTbl s where s.patientDetailsTbl.patientId='"+vo.getPatientDetailsTbl().getPatientId()+"' " +
							"and s.episodeDetailsTbl.episodeId='"+vo.getEpisodeDetailsTbl().getEpisodeId()+"' and s.masterActivityAreaTbl.activityAreaId="+vo.getMasterActivityAreaTbl().getActivityAreaId()+" "+
							"and s.masterDepartmentTbl.deptId='"+vo.getMasterDepartmentTbl().getDeptId()+"'and s.empDetailsTblBySurgeonId.employeeId="+vo.getEmpDetailsTblBySurgeonId().getEmployeeId()+" "+
							"and s.empDetailsTblByNurseId.employeeId="+vo.getEmpDetailsTblByNurseId().getEmployeeId()+" and s.empDetailsTblByAnesthetisticId.employeeId="+vo.getEmpDetailsTblByAnesthetisticId().getEmployeeId()+" " +
							"and s.empDetailsTblByTechnicianId.employeeId="+vo.getEmpDetailsTblByTechnicianId().getEmployeeId()+" and s.operationDate='"+convertedDate+"' " +
							"and s.startTime ='"+vo.getStartTime()+"' and s.endTime='"+vo.getEndTime()+"' and s.status!='cancel'";						
			Id  = (String)session.createQuery(query).uniqueResult();
			if(Id!=null && !Id.equals("")) {
				count  = 1;
			}
			session.getTransaction().commit();
		}
		catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}
	public int deleteBook(String reqID,String status) {	
		int i  = 0;		
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			i			=	(int)session.createQuery("update OtRequestDetailsTbl r set r.status='"+status+"' where r.otRequestId='"+reqID+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public int deleteScheduleBook(String reqID,String status) {	
		int i  = 0;	
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			i			=	(int)session.createQuery("update OtShedulingTbl r set r.status='"+status+"' where r.otShedulingId='"+reqID+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return i;
	}
	public boolean checkServiceOrdered(OtShedulingTbl bean,UserProfilesTbl user){
		boolean flag=false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List priceList	=	null;
			EpisodeServiceRenderedTbl orderVO	=	null;
			Date d = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Long listSize = (Long)session.createQuery("select count(serviceRenderedId) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and e.generatedDate='"+sdf.format(d)+"' ").uniqueResult();
			session.getTransaction().commit();
			if(listSize!=null && listSize.intValue()>0){
				flag=true;
			}else{//ordering the requested service
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				Date resultDate		 		=	new Date(serverTime);
				EpisodePayerPlanTbl epPlan	=	util.getActivePayerPlanForPatient(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
				String payer		=	"";
				String cusAcGrp		=	"";
				Double interPatCat	=	0.0;
				int ratetype		=	0;
				String payerTarrif	=	"";
				MsCustomerSpTbl custObj=new MsCustomerSpTbl();
				if(epPlan!=null){
					if(epPlan.getMsCustomerSpTbl()!=null){
						custObj		=	epPlan.getMsCustomerSpTbl();	
						payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
						if(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null){
							cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
						}
					}
					if(epPlan.getMasterRateTypeTbl()!=null){
						ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
					}
					if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null){
						interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
					}
					if(epPlan.getMsCustomerSpTblByTariff()!=null){
						payerTarrif	=	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
					}
				}
				String genBy				= 	"";
				if(user!=null){
					genBy					=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
					}
				}
				String orderId = null;
				String matGrade = "";
				priceList		=	util.getPriceForService(cusAcGrp,bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),payer,payerTarrif, "",ratetype,interPatCat,custObj);
				if(priceList!=null && priceList.size()>0){
					Iterator it	=	priceList.iterator();
					while (it.hasNext()) {
						MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
						if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getGrade()!=null){
							matGrade = con.getMsMatServiceHeaderSpTbl().getGrade();
						}
						orderVO		=	new EpisodeServiceRenderedTbl();
						orderVO.setMasterMaterialGroupSpTbl(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
						orderVO.setBomId(0);
						orderVO.setMasterDepartmentTbl(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						orderVO.setMsMatServiceHeaderSpTbl(bean.getMsMatServiceHeaderSpTbl());
						orderVO.setMsServicePackRateTbl(con);
						orderVO.setServicePrice(con.getCharge());
						orderVO.setQuantity(1);
						orderVO.setDeleteFlag((byte)1);
						orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
						orderVO.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
						orderVO.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
						orderVO.setServiceAvail((byte)0);
						orderVO.setCaptureFrom("OT Scheduling");
						orderVO.setProcessId(bean.getEpisodeDetailsTbl().getEpisodeId());
						orderVO.setGeneratedBy(genBy);
						orderVO.setGeneratedDate(resultDate);
						orderVO.setGeneratedTime(resultDate);
						orderVO.setServiceStatus((byte)0);
						orderVO.setIsCompletelyPaid((byte)0);
						orderVO.setPriority((byte)1);
						orderVO.setConfirmedQty(0);
						orderVO.setDiscountFlag((byte)0);
						orderVO.setPaymentFlag((byte)0);
						orderVO.setPharmacyConfirmQuantity(0);
						orderVO.setAuthorizeFlag((byte)0);
						if(epPlan!=null){
							if(epPlan.getEpisodeDetailsTbl()!=null && epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								orderVO.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
							}
						}
						int year 		= 	Calendar.getInstance().get(Calendar.YEAR);
						orderId	=	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						if(orderId!=null && !orderId.equals("")){
							orderVO.setOrderId(orderId);
						}
						
						flag=util.save(orderVO);
					}
				}
				if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("A")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("B")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00002",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("C")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00003",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("D")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00004",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("E")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00005",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("F")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00006",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("SPL")){
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00007",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else{
					priceList		=	util.getPriceForService(cusAcGrp,"SUR00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				if(priceList!=null && priceList.size()>0){
					Iterator it	=	priceList.iterator();
					while (it.hasNext()) {
						MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
						orderVO		=	new EpisodeServiceRenderedTbl();
						orderVO.setMasterMaterialGroupSpTbl(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
						orderVO.setBomId(0);
						orderVO.setMasterDepartmentTbl(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						orderVO.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
						orderVO.setMsServicePackRateTbl(con);
						orderVO.setServicePrice(con.getCharge());
						orderVO.setQuantity(1);
						orderVO.setDeleteFlag((byte)1);
						orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
						orderVO.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
						orderVO.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
						orderVO.setServiceAvail((byte)0);
						orderVO.setCaptureFrom("OT Scheduling");
						orderVO.setProcessId(bean.getEpisodeDetailsTbl().getEpisodeId());
						orderVO.setGeneratedBy(genBy);
						orderVO.setGeneratedDate(resultDate);
						orderVO.setGeneratedTime(resultDate);
						orderVO.setServiceStatus((byte)0);
						orderVO.setIsCompletelyPaid((byte)0);
						orderVO.setPriority((byte)1);
						orderVO.setConfirmedQty(0);
						orderVO.setDiscountFlag((byte)0);
						orderVO.setPaymentFlag((byte)0);
						orderVO.setPharmacyConfirmQuantity(0);
						orderVO.setAuthorizeFlag((byte)0);
						orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTblBySurgeonId());
						
						orderVO.setOrderId(orderId);
						}
						flag=util.save(orderVO);
				}
				if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("A")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("B")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00002",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("C")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00003",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("D")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00004",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("E")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00005",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("F")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00006",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				else if(matGrade!=null && !matGrade.equals("") && matGrade.trim().equalsIgnoreCase("SPL")){
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00007",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}else{
					priceList		=	util.getPriceForService(cusAcGrp,"ANS00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
				}
				
				if(priceList!=null && priceList.size()>0){
					Iterator it	=	priceList.iterator();
					while (it.hasNext()) {
						MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
						
						orderVO		=	new EpisodeServiceRenderedTbl();
						orderVO.setMasterMaterialGroupSpTbl(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
						orderVO.setBomId(0);
						orderVO.setMasterDepartmentTbl(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						orderVO.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
						orderVO.setMsServicePackRateTbl(con);
						orderVO.setServicePrice(con.getCharge());
						orderVO.setQuantity(1);
						orderVO.setDeleteFlag((byte)1);
						orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
						orderVO.setEpisodeDetailsTbl(bean.getEpisodeDetailsTbl());
						orderVO.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
						orderVO.setServiceAvail((byte)0);
						orderVO.setCaptureFrom("OT Scheduling");
						orderVO.setProcessId(bean.getEpisodeDetailsTbl().getEpisodeId());
						orderVO.setGeneratedBy(genBy);
						orderVO.setGeneratedDate(resultDate);
						orderVO.setGeneratedTime(resultDate);
						orderVO.setServiceStatus((byte)0);
						orderVO.setIsCompletelyPaid((byte)0);
						orderVO.setPriority((byte)1);
						orderVO.setConfirmedQty(0);
						orderVO.setDiscountFlag((byte)0);
						orderVO.setPaymentFlag((byte)0);
						orderVO.setPharmacyConfirmQuantity(0);
						orderVO.setAuthorizeFlag((byte)0);
						orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTblByAnesthetisticId());
						orderVO.setOrderId(orderId);
						flag=util.save(orderVO);
					}
				}
				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public List getOtEqipmentList(String s) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List list	=	null;
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from OtEquipmentDetailsTbl o where o.otShedulingTbl.otShedulingId='"+s+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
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