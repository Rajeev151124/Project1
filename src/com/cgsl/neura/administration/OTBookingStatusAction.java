package com.cgsl.neura.administration;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EquipmentDetailsTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl;
import com.cgsl.neura.bean.OTRoasterVO;
import com.cgsl.neura.bean.OTSchedulingSlotVO;
import com.cgsl.neura.bean.OtEquipmentDetailsTbl;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.OtWorklistTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.TurnAroundOtTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class OTBookingStatusAction extends DispatchAction {	
	Utility util 				= 	Utility.getInstance();
	OTBookingStatusDAO otDao	=	new OTBookingStatusDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(OTBookingStatusAction.class);
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
		ArrayList list					=	new ArrayList();
		OtRequestDetailsTbl requestvo	=	new OtRequestDetailsTbl();
		
		String patientId				=	request.getParameter("patientId");
		if(patientId  != null && !patientId.equalsIgnoreCase("")) {
			PatientDetailsTbl pat			=	new PatientDetailsTbl();
			pat.setPatientId(patientId);
			requestvo.setPatientDetailsTbl(pat);
		}
		
		String requestedDepartment		=	request.getParameter("requestedDepartment");
		if(requestedDepartment  != null && !requestedDepartment.equalsIgnoreCase("")) {
			MasterDepartmentTbl dept 		= 	new MasterDepartmentTbl();	
			dept.setDeptId(Integer.parseInt(requestedDepartment));
			requestvo.setMasterDepartmentTblByReqDepartmentId(dept);
		}
		
		String activityArea				=	request.getParameter("activityArea");
		if(activityArea  != null && !activityArea.equalsIgnoreCase("")) {
			MasterActivityAreaTbl activity	=	new MasterActivityAreaTbl();
			activity.setActivityAreaId(Integer.parseInt(activityArea));
			requestvo.setMasterActivityAreaTbl(activity);
		}
		
		if(request.getParameter("otrequestId")!=null && !request.getParameter("otrequestId").equals("")){
			String otrequestId				=	request.getParameter("otrequestId");
			requestvo.setOtRequestId(otrequestId);
		}
		
		String fromDate1				=	request.getParameter("fromDate");
		String toDate1					=	request.getParameter("toDate");
		SimpleDateFormat formatter		=	new SimpleDateFormat("dd/MM/yyyy");
		if(fromDate1!=null && !fromDate1.equals("")){
			requestvo.setDateFrom(formatter.parse(fromDate1));
		}
		if(toDate1!=null && !toDate1.equals("")){
			requestvo.setDateTo(formatter.parse(toDate1));
		}
		
		String status 					=	request.getParameter("status");
		requestvo.setStatus(status);
		list							=	otDao.bookingSearch(requestvo);
		request.setAttribute("searchVO",requestvo);	
		if(list.size()!=0) {
			request.setAttribute("searchList",list);
			request.setAttribute("saveDisable",new String("disabled"));
		}else {
			request.setAttribute("Message",new String("No record exists"));
		}
		} catch (Exception e) {	
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	public ActionForward showOTSchedule(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		ArrayList list	=	new ArrayList();
		String s		=	request.getParameter("requestID");
		list			=	otDao.findOTRequestDetails(s);
		HttpSession session=request.getSession(false);
		session.setAttribute("showOtRoomVO",list);
		return mapping.findForward("success");
	}
	public ActionForward showOTScheduleDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String s		=	request.getParameter("scheduleId");
			OtShedulingTbl vo=(OtShedulingTbl)util.getObject("OtShedulingTbl","otShedulingId",s,0,0);
			request.setAttribute("scheduleDetails",vo);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("scheduleDetails");
	}
	public ActionForward showCalender(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			HttpSession session = request.getSession(false);
			session.removeAttribute("requestList");
			session.removeAttribute("roasterDetails");
			ArrayList dateList	=	new ArrayList();
			String s			=	request.getParameter("cal");
			request.setAttribute("activityArea",s);
			String d21			=	util.getCurrentDate();
			String d2[]			=	d21.split("-");
			dateList			=	otDao.dates1(Integer.parseInt(d2[0]),Integer.parseInt(d2[1]));
			request.setAttribute("dateList",dateList);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("successcal");
	}
	public ActionForward getSlotDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList dateList		=	new ArrayList();
			ArrayList slot			=	new ArrayList();
			ArrayList timeList		=	new ArrayList();
			String activityAreas	=	"";String status	=	"";
			HttpSession activity	=	request.getSession(false);
			HttpSession activityA	=	request.getSession(false);
			HttpSession oRequestId	=	request.getSession(false);
			if(activity.getAttribute("activityArea")!=null) {
				activityAreas		=	(String)activity.getAttribute("activityArea");
				OtRequestDetailsTbl reqVO	=	new OtRequestDetailsTbl();
				reqVO						=	(OtRequestDetailsTbl)oRequestId.getAttribute("otRequestId");
				OTSchedulingSlotVO outputVO	=	new OTSchedulingSlotVO();
				outputVO.setOtRequestID(reqVO.getOtRequestId());
				outputVO.setActivityArea(activityAreas);
				if(reqVO.getEmpDetailsTbl()!=null){
					outputVO.setSurgeonName(util.getDoctorFullName(reqVO.getEmpDetailsTbl()));
				}
				if(reqVO.getEmpDetailsTblByAnesthesiologistId()!=null){
					outputVO.setAnesthetisticName(reqVO.getEmpDetailsTblByAnesthesiologistId().getFirstName().toString());
				}
				outputVO.setPatientId(reqVO.getPatientDetailsTbl().getPatientId());
				outputVO.setRequestedDepartment(reqVO.getMasterDepartmentTblByReqDepartmentId().getDeptId().toString());			
				outputVO.setServiceName(reqVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
			    
			    outputVO.setSlotTime(reqVO.getEstimatedTime());
			    outputVO.setFromTime(reqVO.getReqTime());
				activityA.setAttribute("requestList",outputVO);
			}		
			String slotDate		=	request.getParameter("slotDate");
			request.setAttribute("sloDate123",slotDate);
			// Getting roaster details based on slotdate and activityArea 
			OTRoasterVO rvo		=	otDao.roasterDetails(slotDate,activityAreas);
			
			HttpSession session	=	request.getSession(false);
		   	session.setAttribute("roasterDetails",rvo);
			String d2[]			=	slotDate.split("/");
			dateList			=	otDao.dates1(Integer.parseInt(d2[2]),Integer.parseInt(d2[1]));
			request.setAttribute("dateList",dateList);
			// Getting all slots
			slot				=	otDao.slotList("06:00 am","11:00 pm");
			/*Akshat*/
			String date						=	request.getParameter("slotDate");
			// To get schedule records on that selected slot date
			//timeList			=	otDao.scheduleTimeDetails(date,pid);
			timeList			=	otDao.scheduleTimeDetailsForActivityArea(date,activityAreas);
			Hashtable ht 		= 	new Hashtable();
			ArrayList listOfFromTimes = new ArrayList();
			for(int ki=0;ki<slot.size()-1;ki++){
				String fromTime	=	"";
				String status1	=	"";
				if(timeList!=null && timeList.size()>0){
					Iterator statusList	=	timeList.iterator();
					while(statusList.hasNext()){
						OtShedulingTbl time	=	(OtShedulingTbl)statusList.next();
						status1				=	time.getStatus();
						String fArr[]		=	time.getStartTime().split(":");
						int ft 				= 	Integer.parseInt(fArr[0]);
						if(ft>12){
							fromTime 		= 	""+(ft-12)+":00 pm";
						} else{
							if(ft==12){
								fromTime 		= 	""+ft+":00 pm";	
							}else{
								fromTime 		= 	""+ft+":00 am";	
							}
						}
						String tArr[]		=	time.getEndTime().split(":");
						int tt 				= 	Integer.parseInt(tArr[0]);
						if(tt>12){
						} else{
							if(tt==12){	
							}else{	
							}
						}
						for(int dft=ft;dft<tt;dft++) { 
							if(dft>12){
								fromTime 	= 	""+(dft-12)+":00 pm";
							} else{
								if(dft==12){
									fromTime 	= 	""+dft+":00 pm";
								}else{
									fromTime 	= 	""+dft+":00 am";
								}
							}
							if((slot.get(ki).toString()).equalsIgnoreCase(fromTime) ){
								if(status1.equalsIgnoreCase("cancel"))
									status	=	"Available";
								else
									status	=	status1;
								listOfFromTimes.add(slot.get(ki).toString());
								ht.put(slot.get(ki).toString(),status);
							}
							else{
								status		=	"Available";
							}
						}
					}
				}
			}
			request.setAttribute("slots",slot);
			session.setAttribute("slots",slot);
			ht.put("FromTimes",listOfFromTimes);
			HttpSession checkSession	=	request.getSession(false);
			checkSession.setAttribute("checkTimeList",timeList);
			checkSession.setAttribute("scheduledHT",ht);
			request.setAttribute("disabled","");
		}catch(Exception e){
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	public ActionForward book(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			HttpSession session=request.getSession(false);
			UserProfilesTbl user1=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String  msg="";
			int count=0;
			String fromTime="",toTime="";
			OtShedulingTbl otVO	=	new OtShedulingTbl();
			OtWorklistTbl  otWorklistTbl	=	new OtWorklistTbl();
			TurnAroundOtTbl turn			=	new TurnAroundOtTbl();
			MultiSurAnestOtShedulingTbl multiSurgeon = new MultiSurAnestOtShedulingTbl();
			EpisodeDetailsTbl epi		= 	new EpisodeDetailsTbl();
			epi.setEpisodeId(request.getParameter("episodeId"));
			otVO.setEpisodeDetailsTbl(epi);
			PatientDetailsTbl pat		=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patient"));
			otVO.setPatientDetailsTbl(pat);
			MasterActivityAreaTbl area	=	new MasterActivityAreaTbl();
			area.setActivityAreaId(Integer.parseInt(request.getParameter("activityAreaID")));
			otVO.setMasterActivityAreaTbl(area);
			MasterDepartmentTbl  dept  = new MasterDepartmentTbl();
			dept.setDeptId(Integer.parseInt(request.getParameter("requestedDepartmentId")));
			otVO.setMasterDepartmentTbl(dept);
			EmpDetailsTbl emp  = new EmpDetailsTbl();
			EmpDetailsTbl emp1 = new EmpDetailsTbl();
			EmpDetailsTbl emp2 = new EmpDetailsTbl();
			EmpDetailsTbl emp3 = new EmpDetailsTbl();
			emp.setEmployeeId(Long.parseLong(request.getParameter("surgeonName")));
			otVO.setEmpDetailsTblBySurgeonId(emp);
			multiSurgeon.setEmpDetailsTblBySurgeonId(emp);
			emp1.setEmployeeId(Long.parseLong(request.getParameter("nurseName")));
			otVO.setEmpDetailsTblByNurseId(emp1);
			emp2.setEmployeeId(Long.parseLong(request.getParameter("anesthetisticName")));
			otVO.setEmpDetailsTblByAnesthetisticId(emp2);
			multiSurgeon.setEmpDetailsTblByAnesthetisticId(emp2);
			emp3.setEmployeeId(Long.parseLong(request.getParameter("technicianName")));
			otVO.setEmpDetailsTblByTechnicianId(emp3);
			//Added by rajababu for multi surgeon and Anaesthetist
			int countSurgeon      = Integer.parseInt(request.getParameter("multiSurgeonTbllength"));
			int countAnaesthetist = Integer.parseInt(request.getParameter("multiAnaesthetistTbllength"));
			multiSurgeon.setEpisodeDetailsTbl(epi);
			multiSurgeon.setPatientDetailsTbl(pat);
			multiSurgeon.setStatus("0");
			//end by rajababu for multi surgeon and Anaesthetist
			//end extra new
			SimpleDateFormat formatter 	 	= 	new SimpleDateFormat("dd/MM/yyyy");	
			otVO.setOperationDate(formatter.parse(request.getParameter("slotDate")));
			MsMatServiceHeaderSpTbl   service = new  MsMatServiceHeaderSpTbl();
			service.setMaterialServiceSpId(request.getParameter("serviceName"));
			otVO.setMsMatServiceHeaderSpTbl(service);
			OtRequestDetailsTbl    detail   = new  OtRequestDetailsTbl();
			detail.setOtRequestId(request.getParameter("otRequestId"));
			otVO.setOtRequestDetailsTbl(detail);
			String episodeType		=	util.getIDFromDesc("episodeId", "episodeType", "EpisodeDetailsTbl", epi.getEpisodeId());
			if(episodeType!=null && !episodeType.equals("opd")){
				boolean checkFlag=otDao.checkServiceOrdered(otVO,user1);
				if(checkFlag){
					if(session.getAttribute("slots")!=null) {
						ArrayList list=(ArrayList)session.getAttribute("slots");
						int size = list.size();
						String cb[] = new String[size]; 
						ArrayList listofToTimes = new ArrayList();
						for(int i=0;i<size;i++){
							cb[i]="cb"+i;
							if(request.getParameter(cb[i])!=null){
								String sa[]=request.getParameter(cb[i]).split("to");
								String farr[]=sa[0].split(":");
								String fary[]=farr[1].split(" ");
								if(fary[1].equalsIgnoreCase("am"))
									fromTime = farr[0]+":00:00";
								else{
									if(Integer.parseInt(farr[0])==12){
										fromTime = farr[0]+":00:00";
									}else{	
										int ft = Integer.parseInt(farr[0])+12;
										fromTime = ft+":00:00";
									}	
								}	
								otVO.setStartTime(fromTime);
								break;
							}
						}			
						//  Getting to time
						for(int i=0;i<size;i++){
							cb[i]="cb"+i;
							if(request.getParameter(cb[i])!=null){
								String sa[]=request.getParameter(cb[i]).split("to");
								listofToTimes.add(sa[1]);
							}
						}
						if(listofToTimes.size()!=0){
							String tarr[]=listofToTimes.get(listofToTimes.size()-1).toString().split(":");
							String tary[]=tarr[1].split(" ");
							if(tary[1].equalsIgnoreCase("am")) {
								toTime = tarr[0]+":00:00";
							} else {
								int tt =0;
								if(Integer.parseInt(tarr[0]) == 12){
									tt = Integer.parseInt(tarr[0]);
								} else {
									tt =  Integer.parseInt(tarr[0])+12;
								}
								toTime = tt+":00:00";
							}
							otVO.setEndTime(toTime);
						}
					}
					count	=	otDao.checkRequestDetails(otVO);
					if(count>0) {
						msg="S";
						request.setAttribute("status",msg);
					}else {
						otVO.setStatus("Booked");
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy				=	user.getUserName()+"-";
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
						if(countSurgeon>0 || countAnaesthetist>0 ){
							for(int i=1;i<=countSurgeon;i++){
								 if(request.getParameter("additionalsurgeonName"+i)!=null && !request.getParameter("additionalsurgeonName"+i).equals("")){
									 EmpDetailsTbl additionalSurgn1 = new EmpDetailsTbl();
									 additionalSurgn1.setEmployeeId(Long.parseLong(request.getParameter("additionalsurgeonName"+i)));
									 multiSurgeon.setEmpDetailsTblByAdditionalSurgeonId1(additionalSurgn1);
									if(i==1){
										otVO.setEmpDetailsTblByAdditionalSurgeonId2(additionalSurgn1);
										 }
									if(i==2){
										otVO.setEmpDetailsTblByAdditionalSurgeonId3(additionalSurgn1);
										 }
									if(i==3){
										otVO.setEmpDetailsTblByAdditionalSurgeonId4(additionalSurgn1);
										 }
								    if(i==4){
								    	otVO.setEmpDetailsTblByAdditionalSurgeonId5(additionalSurgn1);
										 }
									if(i==5){
										otVO.setEmpDetailsTblByAdditionalSurgeonId6(additionalSurgn1);
										 } 
								 	}
								}
							for(int i=1;i<=countAnaesthetist;i++){
								 if(request.getParameter("additionalAnaesthetist"+i)!=null && !request.getParameter("additionalAnaesthetist"+i).equals("")){
									 EmpDetailsTbl additionalAnasthitic1 = new EmpDetailsTbl();
									 additionalAnasthitic1.setEmployeeId(Long.parseLong(request.getParameter("additionalAnaesthetist"+i)));
									 multiSurgeon.setEmpDetailsTblByAdditionalAnesthetisticId1(additionalAnasthitic1);
									 if(i==1){
										 otVO.setEmpDetailsTblByAdditionalAnesthetisticId2(additionalAnasthitic1);
										 }
									 if(i==2){
										 otVO.setEmpDetailsTblByAdditionalAnesthetisticId3(additionalAnasthitic1);
										 }
									 if(i==3){
										 otVO.setEmpDetailsTblByAdditionalAnesthetisticId4(additionalAnasthitic1);
										 }
									 if(i==4){
										 otVO.setEmpDetailsTblByAdditionalAnesthetisticId5(additionalAnasthitic1);
										 }
									 if(i==5){
										 otVO.setEmpDetailsTblByAdditionalAnesthetisticId6(additionalAnasthitic1);
										 } 
									  }	
								}
							}
						otVO.setGeneratedBy(genBy);
						Date date				=	new Date();
						int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
						Calendar cal 			= 	Calendar.getInstance();
						otVO.setGeneratedDate(date);
						otVO.setGeneratedTime(cal.getTime());
						String id = util.getCurrentRunningNumber(1043,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						otVO.setOtShedulingId(id);
						multiSurgeon.setGeneratedDate(date);
						multiSurgeon.setGeneratedTime(cal.getTime());
						multiSurgeon.setOtShedulingTbl(otVO);
						boolean flag = util.save(otVO);
						//save for main surgeon and anaesthetist
						if(request.getParameter("surgeonName")!=null && !request.getParameter("surgeonName").equals("")){
							EmpDetailsTbl emp4  = new EmpDetailsTbl();
							emp4.setEmployeeId(Long.parseLong(request.getParameter("surgeonName")));
							multiSurgeon.setEmpDetailsTblByAdditionalSurgeonId1(emp4);
							multiSurgeon.setMsMatServiceHeaderSpTbl(service);
							multiSurgeon.setEmpDesc("Main Sur");
							util.save(multiSurgeon);
						}
						if(request.getParameter("anesthetisticName")!=null && !request.getParameter("anesthetisticName").equals("")){
							EmpDetailsTbl emp5  = new EmpDetailsTbl();
						    MsMatServiceHeaderSpTbl   aeservice = new  MsMatServiceHeaderSpTbl();
						    aeservice.setMaterialServiceSpId("ANS00001");
							emp5.setEmployeeId(Long.parseLong(request.getParameter("anesthetisticName")));
							multiSurgeon.setEmpDetailsTblByAdditionalSurgeonId1(emp5);
							multiSurgeon.setEmpDesc("Main Anst");
							multiSurgeon.setMsMatServiceHeaderSpTbl(aeservice);
							util.save(multiSurgeon);
						}
						for(int i=1;i<=countSurgeon;i++){
							if(request.getParameter("additionalsurgeonName"+i)!=null && !request.getParameter("additionalsurgeonName"+i).equals("")){
								MsMatServiceHeaderSpTbl   msService = new  MsMatServiceHeaderSpTbl();
								EmpDetailsTbl additionalSurgn1 = new EmpDetailsTbl();
								additionalSurgn1.setEmployeeId(Long.parseLong(request.getParameter("additionalsurgeonName"+i)));
								multiSurgeon.setEmpDetailsTblByAdditionalSurgeonId1(additionalSurgn1);
								multiSurgeon.setEmpDesc("Surgeon");
								msService.setMaterialServiceSpId("SUR00001");
								multiSurgeon.setMsMatServiceHeaderSpTbl(msService);
								util.save(multiSurgeon);
								}
						}for(int i=1;i<=countAnaesthetist;i++){
							if(request.getParameter("additionalAnaesthetist"+i)!=null && !request.getParameter("additionalAnaesthetist"+i).equals("")){
								MsMatServiceHeaderSpTbl   anaeService = new  MsMatServiceHeaderSpTbl();
								anaeService.setMaterialServiceSpId("ANS00001");
								EmpDetailsTbl additionalAnasthitic1 = new EmpDetailsTbl();
								additionalAnasthitic1.setEmployeeId(Long.parseLong(request.getParameter("additionalAnaesthetist"+i)));
								multiSurgeon.setEmpDetailsTblByAdditionalSurgeonId1(additionalAnasthitic1);
								multiSurgeon.setEmpDesc("Anaesthetist");
								multiSurgeon.setMsMatServiceHeaderSpTbl(anaeService);
								util.save(multiSurgeon);
							  }	
						}
						if(flag) {
							util.updateCurrentRunningNumber(1043,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							//akshat 
							//save into otWorklistTbl
							otWorklistTbl.setOtShedulingTbl(otVO);
							 util.saveForID(otWorklistTbl);
							//save into turnAroundtbl
							turn.setOtWorklistTbl(otWorklistTbl);
							util.save(turn);
							request.setAttribute("OTBookingID",otVO.getOtShedulingId());
							//	Updating status as Booked in tbl_ot_request_details
							otDao.deleteBook(otVO.getOtRequestDetailsTbl().getOtRequestId(),"Booked");
							if(request.getParameterValues("equpimentName")!=null){
								String equipment[]=request.getParameterValues("equpimentName");
								EquipmentDetailsTbl eqp		=	null;
								OtEquipmentDetailsTbl oteVO	=	null;
								for(int k=0;k<equipment.length;k++){
									if(equipment[k]!=null && !equipment[k].equals("")){
										oteVO = new OtEquipmentDetailsTbl();
										oteVO.setOtShedulingTbl(otVO);
										eqp		=	new EquipmentDetailsTbl();
										eqp.setEquipmentId(equipment[k]);
										oteVO.setEquipmentDetailsTbl(eqp);
										util.save(oteVO);
									}
								}
							}
						}
					}
				}else{
					msg="F";
					request.setAttribute("status",msg);
				}
			}else{
				msg="A";
				request.setAttribute("status",msg);
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward dispalyOTSchedule(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList list	=	new ArrayList();
	    	String s		=	request.getParameter("check123");
			list			=	otDao.findOTRequestDetails(s);
			Iterator iterator=list.iterator();
			while(iterator.hasNext()){
				OtRequestDetailsTbl ouputVO=(OtRequestDetailsTbl)iterator.next();
				HttpSession session=request.getSession(false);
				session.setAttribute("outputVO",ouputVO);
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward deleteBooking(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			if(request.getParameter("selectedotrequestId")!=null) {
				String id	=	request.getParameter("selectedotrequestId");
					otDao.deleteBook(id,"Cancel");
			}
			if(request.getParameter("selectedotschedulingId")!=null) {
				String bid	=	request.getParameter("selectedotschedulingId");
					otDao.deleteScheduleBook(bid,"cancel");
			}
			request.setAttribute("Message","Record Has Been Cancelled.");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		resetDetails(request);
		return mapping.findForward("success");
	}
	private void resetDetails(HttpServletRequest request) {
		request.setAttribute("searchList",null);
		request.setAttribute("searchVO",null);
	}
	public ActionForward normalCalendar(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList dateList	=	new ArrayList();
			String s			=	request.getParameter("date");
			String date[]		=	s.split(",");
			int m				=	Integer.parseInt(date[0])+1;
			if(m	==	13) {
				m	=	1;
				dateList	=	otDao.dates1(Integer.parseInt(date[1])+1,m);
			}else {			
				dateList	=	otDao.dates1(Integer.parseInt(date[1]),m);
			}
			request.setAttribute("dateList",dateList);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward nextCalendar(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList dateList	=	new ArrayList();
			String s			=	request.getParameter("date");
			String date[]		=	s.split(",");
			int m				=	Integer.parseInt(date[0])-1;
			if(m==0) {
					m	=	12;
				int mn	=	Integer.parseInt(date[1]);
				dateList	= 	otDao.dates1((mn-1),m);	
			} else {
				dateList	=	otDao.dates1(Integer.parseInt(date[1]),m);		
			}
			request.setAttribute("dateList",dateList);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
