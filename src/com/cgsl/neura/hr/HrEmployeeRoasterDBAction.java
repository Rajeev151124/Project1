package com.cgsl.neura.hr;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.administration.RosterAction;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.cgsl.neura.hrBean.HrEmpRoasterDetailTbl;
import com.cgsl.neura.hrBean.HrEmpRoasterHeaderTbl;
import com.cgsl.neura.hrBean.MasterHrDepartmentTbl;
import com.cgsl.neura.hrBean.MasterHrEmpTypeTbl;
import com.cgsl.neura.hrBean.MasterShiftTimingTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","deprecation"})
public class HrEmployeeRoasterDBAction  extends DispatchAction{
	org.apache.log4j.Logger log				=	Logger.getLogger(RosterAction.class);	
	Utility	util							=	Utility.getInstance();
	HrEmployeeRoasterDAO dao     			=   new HrEmployeeRoasterDAO();
	DateFormat timeFormatter				=	new SimpleDateFormat("HH:mm:ss");
	
	public ActionForward addRows(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromTime						=	"";
		String toTime						=	"";
		String breakFromTime				=	"";
		String breakToTime					=	"";
		String fromMin 						=	"";
		String toMin 						=   "";
		String fromHour                     =   "";
		String toHour                       =   ""; 
		
		String breakFromHr					=	"";
		String breakFromMin					=	"";
		String breakToHr					=	"";
		String breakToMin					=	"";
		
		String bFrmTime						=	"";
		String bToTime						=	"";
		
		SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");		
		ArrayList rList  = null;
		ArrayList rList1 = new ArrayList();
		ArrayList daysList = new ArrayList();
		ArrayList duplicateList = new ArrayList();
		int day = 0;		
		try {
			HrEmpRoasterDetailTbl rvo				=  	(HrEmpRoasterDetailTbl) form;
			HrEmpRoasterHeaderTbl   beanheader      =   new  HrEmpRoasterHeaderTbl();
			MasterHrDepartmentTbl  masterBean 		=   null;
			MasterShiftTimingTbl	shiftBean		=	null;
			EmployeeProfDetailsTbl      empBean     =   new EmployeeProfDetailsTbl();
			SimpleDateFormat sdf					=	new SimpleDateFormat("HH:mm:ss");
			if(request.getParameter("department")!= null && !request.getParameter("department").equalsIgnoreCase("")) {
				masterBean 		=   new MasterHrDepartmentTbl();
				masterBean.setDeptHrId(Integer.parseInt(request.getParameter("department")));
				beanheader.setMasterHrDepartmentTbl(masterBean);
			} 
			if(request.getParameter("shift")!= null && !request.getParameter("shift").equalsIgnoreCase("")) {
				shiftBean	=	new MasterShiftTimingTbl();
				shiftBean.setEmpShiftId(Integer.parseInt(request.getParameter("shift")));
			} 
			beanheader.setMasterShiftTimingTbl(shiftBean);
			if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
				empBean.setEmployeeId(request.getParameter("resource"));				     
				beanheader.setEmployeeProfDetailsTbl(empBean);
			} 
			String fDate   =  "";
			String tDate   =  "";
			if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
				fDate       =    request.getParameter("fromDate");
				beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));    //   setFromDate((Date)formatter.parse(request.getParameter("fromDate")));
			} if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				tDate       =    request.getParameter("toDate");
				beanheader.setToDate((Date)formatter.parse(request.getParameter("toDate")));
			} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
				beanheader.setMaxPatients(Long.parseLong(request.getParameter("maxPatients")));
			} 
			shiftBean		=	(MasterShiftTimingTbl)util.getObjectWithTwoConditions("MasterShiftTimingTbl", "empShiftId", request.getParameter("shift"), "", "");
			if(shiftBean!=null) {
				fromTime		=	shiftBean.getFromTime();
				toTime			=	shiftBean.getToTime();
				breakFromTime	=	shiftBean.getBreakFrom();
				breakToTime		=	shiftBean.getBreakTo();
				
				String fromVal[]= 	fromTime.split(":");
				String toVal[] 	= 	toTime.split(":");
				String breakFromVal[]	=	breakFromTime.split(":");
				String breakToval[]		=	breakToTime.split(":");
				
				fromHour 		= 	fromVal[0];
				fromMin			=	fromVal[1];
				toHour			=	toVal[0];
				toMin			=	toVal[1];
				breakFromHr		=	breakFromVal[0];
				breakFromMin	=	breakFromVal[1];
				breakToHr		=	breakToval[0];
				breakToMin		=	breakToval[1];				
				
			} else{
				fromHour		=	"0";
				fromMin 		=	"0";
				toHour			=	"0";
				toMin 			=	"0";
				breakFromHr		=	"0";
				breakFromMin	=	"0";
				breakToHr		=	"0";
				breakToMin		=	"0";
			}	
				
			if(!breakFromHr.equals("") && !breakFromMin.equals("") && !breakToHr.equals("") && !breakToMin.equals("")){	
				bFrmTime=breakFromHr.concat(":").concat(breakFromMin).concat(":").concat("00");
				bToTime=breakToHr.concat(":").concat(breakToMin).concat(":").concat("00");
				rvo.setBreakFromTime(sdf.parse(bFrmTime));
				rvo.setBreakToTime(sdf.parse(bToTime));
			}else{
				rvo.setBreakFromTime(null);
				rvo.setBreakFromTime(null);
			}
			
			rvo.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
			rvo.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
			
			rvo.setRosterFromTime(sdf.parse(rvo.getFTime()));
			rvo.setRosterToTime(sdf.parse(rvo.getTTime()));
			
			String yd[] 				    =	request.getParameterValues("day");
			String row 						= 	request.getParameter("checkRow");
			boolean flag = false;
			boolean flag2 = false;
			boolean flag7 = false;
			boolean flag10 = false;
			boolean flag11 = false;
			
			String values[] 				=	request.getParameterValues("resource");
			String empList	=	"";
			for(int resLen=0;resLen<values.length;resLen++){//Added to have multiple doctors for rostering
				if(empList.equals("")){
					empList	=	values[resLen];
				}else{
					empList	=	empList+","+values[resLen];
				}
				empBean.setEmployeeId(values[resLen]);				
				beanheader.setEmployeeProfDetailsTbl(empBean);
				rvo.setHrEmpRoasterHeaderTbl(beanheader);
				for (int ch = 0; ch < yd.length; ch++) {
					//this is used for already that roster is created on that particular day
					if(!yd[ch].equals("8")){
					int check = dao.checkingRosterNew1(beanheader, yd[ch],fDate,tDate,rvo);
					if (check >= 1) {
						
						rvo.setDayId(Integer.parseInt(yd[ch]));
						request.setAttribute("roster", rvo);
						HrEmpRoasterDetailTbl dayVO			=  	new HrEmpRoasterDetailTbl();
						dayVO.setDayId(Integer.parseInt(yd[ch]));
						daysList.add(dayVO);
						request.setAttribute("daysList", daysList);
						request.setAttribute("status", "Already Roster Created For This Resource For This Time and This Day ");
					} else {
						//add the roster we are using 
						if (request != null) {
							rList = (ArrayList) request.getAttribute("ros");
							rList1 = (ArrayList) request.getAttribute("ros");
							//already some rosters added then we will use this list for adding the roster
							if (rList1 != null) {
								if ((row != null) && (!row.equalsIgnoreCase(""))) {
									rList.remove(Integer.parseInt(row) - 1);
								}
								if (request.getParameterValues("day") != null) {
									String d[] = request.getParameterValues("day");
									HrEmpRoasterDetailTbl rvo1 = new HrEmpRoasterDetailTbl();								
									HrEmpRoasterHeaderTbl   beanheader1    =     new  HrEmpRoasterHeaderTbl();
									EmployeeProfDetailsTbl empBean1		   =	 new EmployeeProfDetailsTbl();
									MasterHrDepartmentTbl	masterBean1	   =	 new MasterHrDepartmentTbl();
									MasterHrEmpTypeTbl empTypeBean1	 	   =	 new MasterHrEmpTypeTbl();
									day = Integer.parseInt(d[ch]);
									rvo.setDayId(day);
									Iterator itRos = rList1.iterator();
									while (itRos.hasNext()) {
										HrEmpRoasterDetailTbl rost = (HrEmpRoasterDetailTbl) itRos.next();
										flag =	(rost.getDayId() == rvo.getDayId());									
										flag2 =	rost.getHrEmpRoasterHeaderTbl().getEmployeeProfDetailsTbl().getEmployeeId() == rvo.getHrEmpRoasterHeaderTbl().getEmployeeProfDetailsTbl().getEmployeeId();								
										flag7 = (rost.getRosterFromTime() == rvo.getRosterFromTime());									
										flag10 = (rost.getRosterToTime() == rvo.getRosterToTime());
										duplicateList.add(rost);
										//this is used for already we added some rosters if we want add another roster then we will check if it is already exists or not that purpose we will use this if
										if (flag2 == true && flag7 == true && flag10 == true && flag == true) {										
											flag11 = true;
											request.setAttribute("status", "Roaster Already Existed");
											break;
										}
									}
									if (flag11 == false) {
										rvo1.setDayId(day);									
										if(request.getParameter("department")!= null && !request.getParameter("department").equalsIgnoreCase("")) {
											masterBean1.setDeptHrId(Integer.parseInt(request.getParameter("department")));
											beanheader1.setMasterHrDepartmentTbl(masterBean1);
										} if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equalsIgnoreCase("")) {
											empTypeBean1.setEmpHrId(Integer.parseInt(request.getParameter("resourceType")));
											empBean1.setMasterHrEmpTypeTbl(empTypeBean1);
										} if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
											empBean1.setEmployeeId(values[resLen]);				
											beanheader1.setEmployeeProfDetailsTbl(empBean1);
										}  if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
											fDate       =    request.getParameter("fromDate");
											beanheader1.setFromDate(formatter.parse(request.getParameter("fromDate")));
										} if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
											tDate       =    request.getParameter("toDate");
											beanheader1.setToDate((Date)formatter.parse(request.getParameter("toDate")));
										} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
											beanheader1.setMaxPatients(Long.parseLong(request.getParameter("maxPatients")));
										} 	
										rvo1.setHrEmpRoasterHeaderTbl(beanheader1);
										rvo1.setEmpId(values[resLen]);
										rvo1.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
										rvo1.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
										if(!breakFromTime.equals("") && !breakToTime.equals("")){
											rvo1.setBreakFromTime(sdf.parse(bFrmTime));
											rvo1.setBreakToTime(sdf.parse(bToTime));
										}
										rvo.setDayId(Integer.parseInt((yd[ch])));
										
										rList.add(rvo1);
										HrEmpRoasterDetailTbl dayVO			=  	new HrEmpRoasterDetailTbl();
										dayVO.setDayId(Integer.parseInt(yd[ch]));
										daysList.add(dayVO);
									}
									request.setAttribute("roster", rvo);
									request.setAttribute("rrr", rvo1);
									request.setAttribute("ros", rList);
									request.setAttribute("daysList", daysList);
								}	//if close			
							} //if list close		
							// for first time add the roster in list
							else {
								rList = new ArrayList();
								if (request.getParameterValues("day") != null) {
									String d[] = request.getParameterValues("day");
									HrEmpRoasterDetailTbl rvo1 = new HrEmpRoasterDetailTbl();								
									HrEmpRoasterHeaderTbl   beanheader1    =   new  HrEmpRoasterHeaderTbl();
									EmployeeProfDetailsTbl empBean1			 =	 new EmployeeProfDetailsTbl();
									MasterHrDepartmentTbl	masterBean1	 =	 new MasterHrDepartmentTbl();
									MasterHrEmpTypeTbl empTypeBean1	 =	 new MasterHrEmpTypeTbl();
									day = Integer.parseInt(d[ch]);
									rvo1.setDayId(day);
									if(request.getParameter("department")!= null && !request.getParameter("department").equalsIgnoreCase("")) {
										masterBean1.setDeptHrId(Integer.parseInt(request.getParameter("department")));
										beanheader1.setMasterHrDepartmentTbl(masterBean1);
									} if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equalsIgnoreCase("")) {
										empTypeBean1.setEmpHrId(Integer.parseInt(request.getParameter("resourceType")));
										empBean1.setMasterHrEmpTypeTbl(empTypeBean1);
									} if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
										empBean1.setEmployeeId(values[resLen]);				
										beanheader1.setEmployeeProfDetailsTbl(empBean1);
									} if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
										fDate       =    request.getParameter("fromDate");
										beanheader1.setFromDate(formatter.parse(request.getParameter("fromDate")));    //   setFromDate((Date)formatter.parse(request.getParameter("fromDate")));
									} if(request.getParameter("toDate")!= null &&! request.getParameter("toDate").equalsIgnoreCase("")) {
										tDate       =    request.getParameter("toDate");
										beanheader1.setToDate((Date)formatter.parse(request.getParameter("toDate")));
									} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
										beanheader1.setMaxPatients(Long.parseLong(request.getParameter("maxPatients")));
									} 	
									rvo1.setHrEmpRoasterHeaderTbl(beanheader1);
									rvo1.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
									rvo1.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
									if(!breakFromTime.equals("") && !breakToTime.equals("")){
										rvo1.setBreakFromTime(sdf.parse(bFrmTime));
										rvo1.setBreakToTime(sdf.parse(bToTime));
									}
									
									rvo1.setEmpId(values[resLen]);
									rvo.setDayId(Integer.parseInt(d[ch]));
									rList.add(rvo1);
									HrEmpRoasterDetailTbl dayVO			=  	new HrEmpRoasterDetailTbl();
									dayVO.setDayId(Integer.parseInt(d[ch]));
									daysList.add(dayVO);
									request.setAttribute("roster", rvo);
									request.setAttribute("ros", rList);
									request.setAttribute("daysList", daysList);
								} //if loop close
							} //else close
						}
						if (request.getAttribute("ros") != null) {
							rList = (ArrayList) request.getAttribute("ros");
						}//if ros  close
					} //main else close
					request.setAttribute("roster", rvo);
				  }//for loop close	
			   }
			}
			request.setAttribute("empList", empList);
			request.setAttribute("rosterType", request.getParameter("condition"));
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward createRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			HrEmpRoasterDetailTbl bean			=  	null;
			HttpSession session					=	request.getSession(false);
			HrEmpRoasterHeaderTbl   beanheader  =   new  HrEmpRoasterHeaderTbl();
			MasterHrDepartmentTbl   masterBean  =  null;
			EmployeeProfDetailsTbl      empBean =   null;
			MasterShiftTimingTbl	shiftBean	=	null;
			boolean saveFlag1					=	false;
			
			SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");			
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy						=	user.getUserName()+"-";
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
			beanheader.setGeneratedBy(genBy);
			Date date				=	new Date();
			int year 				= 	Calendar.getInstance().get(Calendar.YEAR);			
			Calendar cal 			= 	Calendar.getInstance();
			beanheader.setGeneratedDate(date);
			beanheader.setGeneratedTime(cal.getTime());
			if(request.getParameter("shift")!=null && !request.getParameter("shift").equals("")){
				shiftBean	=	new MasterShiftTimingTbl();
				shiftBean.setEmpShiftId(Integer.parseInt(request.getParameter("shift")));
				beanheader.setMasterShiftTimingTbl(shiftBean);
			}
			int i 							= 	Integer.parseInt(request.getParameter("table123"));
			int k 							=	1;
			for (k = 1; k <= i; k++) {
				bean	=	new HrEmpRoasterDetailTbl();
				if(request.getParameter("department1" + k)!=null && !request.getParameter("department1"+k).equals("")){
					masterBean	=	new MasterHrDepartmentTbl();
					masterBean.setDeptHrId(Integer.parseInt(request.getParameter("department1" + k)));
					beanheader.setMasterHrDepartmentTbl(masterBean);
				}
				if(request.getParameter("resource1" + k)!=null && !request.getParameter("resource1" + k).equals("")){
					empBean	=	new EmployeeProfDetailsTbl();
					empBean.setEmployeeId(request.getParameter("resource1" + k));
					beanheader.setEmployeeProfDetailsTbl(empBean);
					if(beanheader.getMasterHrDepartmentTbl()==null){
						int deptId	=	util.getDepartmentIdFromEmpId(Integer.parseInt(request.getParameter("resource1"+k)));
						
						if(deptId!=0){
							masterBean	=	new MasterHrDepartmentTbl();
							masterBean.setDeptHrId(deptId);
							beanheader.setMasterHrDepartmentTbl(masterBean);
						}
					}
				}
				
				beanheader.setFromTime(timeFormatter.parse(request.getParameter("fromTime1" + k)));
				beanheader.setToTime(timeFormatter.parse(request.getParameter("toTime1" + k)));
				String s9 = request.getParameter("fromDate1" + k);
				beanheader.setFromDate(formatter.parse(request.getParameter("fromDate1" + k)));
				String s10 = request.getParameter("toDate1" + k);
				beanheader.setToDate(formatter.parse(request.getParameter("toDate1" + k)));	
				ArrayList list = new ArrayList();				
				list =  dao.getDates(s9,s10);				
				
				if(request.getParameter("check123" + k)!=null && Integer.parseInt(request.getParameter("check123" + k))==k){
					for (int m = list.size() - 1; m >= 0; m--) {
						String dayid 	=	 request.getParameter("day1" + k);
						
						for (int j = 1; j <= dayid.length(); j++) {
							
							HrEmpRoasterHeaderTbl roster =	(HrEmpRoasterHeaderTbl) list.get(m);
							Date dd 			    =	roster. getDate();
							bean.setRosterDate(dd);						
							int n =  Integer.parseInt(request.getParameter("day1" + k));
							if (dd.getDay() == n) {
								 String id = util.getCurrentRunningNumber(2487,year,user.getMasterServiceEntityTbl().getServiceEntityId());
								 if(id!=null && id!=null){
										beanheader.setRosterId(id);
										boolean saveflag=util.save(beanheader);
									if(saveflag){
										util.updateCurrentRunningNumber(2487,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
								}
								 if(request.getParameter("shift")!=null && !request.getParameter("shift").equals("")){
									shiftBean	=	new MasterShiftTimingTbl();
									shiftBean.setEmpShiftId(Integer.parseInt(request.getParameter("shift")));
									bean.setMasterShiftTimingTbl(shiftBean);
								}
								 bean.setHrEmpRoasterHeaderTbl(beanheader); 
								 bean.setDayId(n); 
								 bean.setRosterFromTime(beanheader.getFromTime());
								 bean.setRosterToTime(beanheader.getToTime());
								 bean.setStatus("Available");
								 if(request.getParameter("breakFrmTime"+k)!=null && !request.getParameter("breakFrmTime"+k).equals("")){
									 bean.setBreakFromTime(timeFormatter.parse(request.getParameter("breakFrmTime"+k).concat(":").concat("00")));
								 }
								 if(request.getParameter("breakToTime"+k)!=null && !request.getParameter("breakToTime"+k).equals("")){
									 bean.setBreakToTime(timeFormatter.parse(request.getParameter("breakToTime"+k).concat(":").concat("00")));
								 }
								 bean.setFullLeave("0");
								 saveFlag1	=	util.save(bean);							
							}
						}
					}
				}
			}
			if(saveFlag1){
				request.setAttribute("status", "Roster Successfully Created ");
			} else {
				request.setAttribute("status", "Failed To Create Roster");
			}
			session.setAttribute("ros", null); 
		 }catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}
			return mapping.findForward("success");
	}
	
	public ActionForward searchRosterDtsForSingleEmployee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String empId						=	"";
		    ArrayList<HrEmpRoasterDetailTbl> list					=	   new ArrayList<HrEmpRoasterDetailTbl>();
		    if(request.getParameter("empId")!=null && !request.getParameter("empId").equals("")){
		    	empId	=	request.getParameter("empId");
		    }
		    String fromDate1		=	request.getParameter("fromDate");
			String toDate1			=	request.getParameter("toDate");
			Date fromDate			=	null;
			Date toDate				=	null;
			String fromDateOriginal	=	null;
			String toDateOriginal		=	null;
			SimpleDateFormat originalFormat = new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd" );
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate = originalFormat.parse(fromDate1);
				fromDateOriginal =targetFormat.format(fromDate);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate         = originalFormat.parse(toDate1);
				toDateOriginal = targetFormat.format(toDate);
			}
		    list	=	dao.getRosterDtsForSingleUpdate(empId,fromDateOriginal,toDateOriginal,util.getDateFormat());
		    if(list.size()==0){
		    	request.setAttribute("status", "No Rostering in between these Dates");
		    }
		    
			request.setAttribute("RosterDtsList",list);
			request.setAttribute("empId", empId);
			request.setAttribute("fromDate", fromDate1);
			request.setAttribute("toDate", toDate1);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updateRosterDtsForSingleEmployee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			HrEmpRoasterDetailTbl rstBean 		= 	null;
			HrEmpRoasterHeaderTbl headerBean	=	null;
			MasterShiftTimingTbl	shiftBean	=	null;
			MasterShiftTimingTbl	shiftBean1	=	null;
			boolean	updateFlag					=	false;
			boolean updateHeaderFlag			=	false;
		    int tableLength						=	0;
		    String fromTime						=	"";
			String toTime						=	"";
			String breakFromTime				=	"";
			String breakToTime					=	"";    
		    
		    if(request.getParameter("empId")!=null && !request.getParameter("empId").equals("")){
		    }
		    if(request.getParameter("mainTableLength")!=null && !request.getParameter("mainTableLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("mainTableLength"));
								
				for(int i=1; i<=tableLength; i++) {
					rstBean		= (HrEmpRoasterDetailTbl) util.getObject("HrEmpRoasterDetailTbl", "rosterDetailId", "", 0, Integer.parseInt(request.getParameter("rosterDetailId"+i)));
					headerBean	=	(HrEmpRoasterHeaderTbl) util.getObjectWithTwoConditions("HrEmpRoasterHeaderTbl", "rosterId", rstBean.getHrEmpRoasterHeaderTbl().getRosterId(), "", "");
										
					
					if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
						
						if(request.getParameter("shiftId"+i)!=null && !request.getParameter("shiftId"+i).equals("")){
							shiftBean	=	(MasterShiftTimingTbl) util.getObject("MasterShiftTimingTbl", "empShiftId", "", 0, Integer.parseInt(request.getParameter("shiftId"+i)));
							
						}
						
						if(shiftBean!=null) {
							fromTime		=	shiftBean.getFromTime();
							toTime			=	shiftBean.getToTime();
							breakFromTime	=	shiftBean.getBreakFrom();
							breakToTime		=	shiftBean.getBreakTo();
						}
						if(request.getParameter("shiftId"+i)!=null && !request.getParameter("shiftId"+i).equals("")){
							shiftBean1	=	new MasterShiftTimingTbl();
							shiftBean1.setEmpShiftId(Integer.parseInt(request.getParameter("shiftId"+i)));
							rstBean.setMasterShiftTimingTbl(shiftBean1);
							headerBean.setMasterShiftTimingTbl(shiftBean1);
						}
						rstBean.setRosterFromTime(timeFormatter.parse(fromTime.concat(":").concat("00")));
						rstBean.setRosterToTime(timeFormatter.parse(toTime.concat(":").concat("00")));
						rstBean.setBreakFromTime(timeFormatter.parse(breakFromTime.concat(":").concat("00")));
						rstBean.setBreakToTime(timeFormatter.parse(breakToTime.concat(":").concat("00")));
						headerBean.setFromTime(timeFormatter.parse(fromTime.concat(":").concat("00")));
						headerBean.setToTime(timeFormatter.parse(toTime.concat(":").concat("00")));
						updateFlag			=	util.update(rstBean);
						updateHeaderFlag	=	util.update(headerBean);
						if(updateFlag && updateHeaderFlag){
							request.setAttribute("status", "Roster Details Successfully Updated");
						}else{
							request.setAttribute("status", "Failed To Update Roster Details");
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward mutlipleRosterUpdates(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HrEmpRoasterDetailTbl bean			=  	new HrEmpRoasterDetailTbl();
				MasterHrDepartmentTbl masterBean 	=  	null;
				HrEmpRoasterHeaderTbl beanheader	=	new HrEmpRoasterHeaderTbl();
				EmployeeProfDetailsTbl empBean   	=   null;
				MasterShiftTimingTbl	shiftBean	=	null;
				SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat timeformatter 	 	= 	new SimpleDateFormat("HH:mm:ss");
				Date frmDate						=	null;
				Date toDate							=	null;
				boolean updateFlag					=	false;
				String fromTime="",toTime="";
				String breakFromTime="";
				String breakToTime="";
				
				if(request.getParameter("resource")!=null && !request.getParameter("resource").equals("")){
					empBean	=	new EmployeeProfDetailsTbl();
					empBean.setEmployeeId(request.getParameter("resource"));
					if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						masterBean	=	new MasterHrDepartmentTbl();
						masterBean.setDeptHrId(Integer.parseInt(request.getParameter("department")));
						empBean.setMasterHrDepartmentTbl(masterBean);
					}
					beanheader.setEmployeeProfDetailsTbl(empBean);
				}
				if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
					frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				}
				if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
					beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
					toDate	=	formatter.parse(request.getParameter("toDate"));
				}
				if(request.getParameter("shift")!= null && !request.getParameter("shift").equalsIgnoreCase("")) {
					shiftBean	=	new MasterShiftTimingTbl();
					shiftBean.setEmpShiftId(Integer.parseInt(request.getParameter("shift")));
					beanheader.setMasterShiftTimingTbl(shiftBean);
					bean.setMasterShiftTimingTbl(shiftBean);
				}
				shiftBean		=	(MasterShiftTimingTbl)util.getObjectWithTwoConditions("MasterShiftTimingTbl", "empShiftId", request.getParameter("shift"), "", "");
				
				if(shiftBean!=null){
					
					String OfromTime		=	shiftBean.getFromTime();
					String OtoTime			=	shiftBean.getToTime().concat(":00");
					String ObreakFromTime	=	shiftBean.getBreakFrom().concat(":00");
					String ObreakToTime		=	shiftBean.getBreakTo().concat(":00");
					
					
					String fromVal[]= 	OfromTime.split(":");
					String toVal[] 	= 	OtoTime.split(":");
					String breakFromVal[]	=	ObreakFromTime.split(":");
					String breakToval[]		=	ObreakToTime.split(":");
					
					fromTime 		= 	fromVal[0].concat(":").concat(fromVal[1]).concat(":00");
					toTime			=	toVal[0].concat(":").concat(toVal[1]).concat(":00");
					breakFromTime	=	breakFromVal[0].concat(":").concat(breakFromVal[1]).concat(":00");
					breakToTime	=	breakToval[0].concat(":").concat(breakToval[1]).concat(":00");
					
					bean.setRosterFromTime(timeformatter.parse(fromTime));
					bean.setRosterToTime(timeformatter.parse(toTime));
					bean.setBreakFromTime(timeformatter.parse(breakFromTime));
					bean.setBreakToTime(timeformatter.parse(breakToTime));
				}else{
					bean.setRosterFromTime(null);
					bean.setRosterToTime(null);
					bean.setBreakFromTime(null);
					bean.setBreakToTime(null);
				}
				
				bean.setHrEmpRoasterHeaderTbl(beanheader);
				ArrayList<String> rosterlist	=	dao.getRosterIdList(frmDate, toDate, empBean.getEmployeeId());
				if(rosterlist!=null && rosterlist.size()>0){
					Iterator it			=	rosterlist.iterator();
					String rosterId		=	"";
					while(it.hasNext()){
						if(rosterId!=null && !rosterId.equals("")){
							rosterId	=	rosterId+"','"+(String)it.next();
						}else{
							rosterId	=	(String)it.next();
						}
					}
					updateFlag			=	dao.updateRoster(rosterId,bean);
					if(updateFlag){
						request.setAttribute("status", "Roster(s) Updated Successfully ");
						return mapping.findForward("success");
					}else{
						request.setAttribute("status", "Failure in Updating Roster(s) ");
						return mapping.findForward("failure");
					}
				}else{
					request.setAttribute("status", "Roster is not created for the employee. ");
					request.setAttribute("formBean", bean);
					return mapping.findForward("failure");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
