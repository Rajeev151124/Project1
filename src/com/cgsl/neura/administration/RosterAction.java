package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.RosterHeaderTbl;
import com.cgsl.neura.bean.RsnCancelSchDocTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Nov 12, 2012
 * @author Jayasree.Y
 * @version
 * 
 * FEB 20,2013
 * @author Phanikumar Pullabhatla
 * Bug Fixing
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation"})
public class RosterAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(RosterAction.class);	
	Utility	util							=	Utility.getInstance();
	RosterDAO dao     					    =   new RosterDAO();	
	
	public ActionForward addRows(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromMin 						=	"";
		String toMin 						=   "";
		String fromHour                     =   "";
		String toHour                       =   ""; 
		
		String b1FrmHr="",b2FrmHr="",b3FrmHr="";
		String b1FrmMin="",b2FrmMin="",b3FrmMin="";//For recording break Times
		String b1ToHr="",b2ToHr="",b3ToHr="";
		String b1ToMin="",b2ToMin="",b3ToMin="";
		String b1FrmTime="",b2FrmTime="",b3FrmTime="";
		String b1ToTime="",b2ToTime="",b3ToTime="";
		
		SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");		
		ArrayList rList  = null;
		ArrayList rList1 = new ArrayList();
		ArrayList daysList = new ArrayList();
		ArrayList duplicateList = new ArrayList();
		int day = 0;		
		try {
			RosterDetailedTbl rvo			=  	(RosterDetailedTbl) form;	
			RosterHeaderTbl   beanheader    =   new  RosterHeaderTbl();
			MasterDepartmentTbl  masterBean =   new MasterDepartmentTbl();
			MasterWardTbl      wardBean     =   new MasterWardTbl();
			EmpDetailsTbl      empBean      =   new EmpDetailsTbl();
			MasterEmpTypeTbl   empTypeBean  =   new MasterEmpTypeTbl();
			MasterActivityAreaTbl  activityBean = new  MasterActivityAreaTbl();
			SimpleDateFormat sdf=new SimpleDateFormat("HH:mm:ss");
			if(request.getParameter("department")!= null && !request.getParameter("department").equalsIgnoreCase("")) {
				masterBean.setDeptId(Integer.parseInt(request.getParameter("department")));
				beanheader.setMasterDepartmentTbl(masterBean);
			} if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equalsIgnoreCase("")) {
				empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
				empBean.setMasterEmpTypeTbl(empTypeBean);
			} if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
				empBean.setEmployeeId(Long.parseLong(request.getParameter("resource")));				
				beanheader.setEmpDetailsTbl(empBean);
			} if(request.getParameter("roomtype")!= null && !request.getParameter("roomtype").equalsIgnoreCase("")) {
				wardBean.setWardId(Integer.parseInt(request.getParameter("roomtype")));
				beanheader.setMasterWardTbl(wardBean);
			} if(request.getParameter("activityArea")!= null && !request.getParameter("activityArea").equalsIgnoreCase("")) {
				activityBean.setActivityAreaId(Integer.parseInt(request.getParameter("activityArea")));
				beanheader.setMasterActivityAreaTbl(activityBean);
			} if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equalsIgnoreCase("")) {
				 fromHour 					= 	request.getParameter("fromHour");
			} if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equalsIgnoreCase("")) {
				fromMin 					=	request.getParameter("fromMin");
			} else {
				fromMin 					=	"0";
			} if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equalsIgnoreCase("")) {
				toHour 						=	request.getParameter("toHour");
			} if (request.getParameter("toMin") != null && !request.getParameter("toHour").equalsIgnoreCase("")) {
				toMin 						=	request.getParameter("toMin");
			} else {
				toMin 						=	"0";
			}	
			String fDate   =  "";
			String tDate   =  "";Date frmDate=null; Date  toDate =null;;
			if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
				fDate       =    request.getParameter("fromDate");
				frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));    //   setFromDate((Date)formatter.parse(request.getParameter("fromDate")));
			} if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				tDate       =    request.getParameter("toDate");
				toDate	=	formatter.parse(request.getParameter("toDate"));
				beanheader.setToDate((Date)formatter.parse(request.getParameter("toDate")));
			} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
				beanheader.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
			} 	
			//by Akshat(Break1)
			if(request.getParameter("firstFromHour")!= null && !request.getParameter("firstFromHour").equalsIgnoreCase("")) {
				 b1FrmHr 					= 	request.getParameter("firstFromHour");
			} if (request.getParameter("firstFromMin") != null && !request.getParameter("firstFromMin").equalsIgnoreCase("")) {
				b1FrmMin 					=	request.getParameter("firstFromMin");
			} else {
				b1FrmMin 					=	"0";
			} if(request.getParameter("firstToHour")!= null && !request.getParameter("firstToHour").equalsIgnoreCase("")) {
				b1ToHr 						=	request.getParameter("firstToHour");
			} if (request.getParameter("firstToMin") != null && !request.getParameter("firstToMin").equalsIgnoreCase("")) {
				b1ToMin 					=	request.getParameter("firstToMin");
			} else {
				b1ToMin 					=	"0";
			}
			if(!b1FrmHr.equals("") && !b1FrmMin.equals("") && !b1ToHr.equals("") && !b1ToMin.equals("")){
				b1FrmTime=b1FrmHr.concat(":").concat(b1FrmMin).concat(":").concat("00");
				b1ToTime=b1ToHr.concat(":").concat(b1ToMin).concat(":").concat("00");

				rvo.setBreak1FromTime(sdf.parse(b1FrmTime));
				rvo.setBreak1ToTime(sdf.parse(b1ToTime));
			}else{
				rvo.setBreak1FromTime(null);
				rvo.setBreak1ToTime(null);
			}
			//(Break2)
			if(request.getParameter("secndFromHour")!= null && !request.getParameter("secndFromHour").equalsIgnoreCase("")) {
				 b2FrmHr 					= 	request.getParameter("secndFromHour");
			} if (request.getParameter("secndFromMin") != null && !request.getParameter("secndFromMin").equalsIgnoreCase("")) {
				b2FrmMin 					=	request.getParameter("secndFromMin");
			} else {
				b2FrmMin 					=	"0";
			} if(request.getParameter("secndToHour")!= null && !request.getParameter("secndToHour").equalsIgnoreCase("")) {
				b2ToHr 						=	request.getParameter("secndToHour");
			} if (request.getParameter("secndToMin") != null && request.getParameter("secndToMin")!= "") {
				b2ToMin 					=	request.getParameter("secndToMin");
			} else {
				b2ToMin 					=	"0";
			}
			if(!b2FrmHr.equals("") && !b2FrmMin.equals("") && !b2ToHr.equals("") && !b2ToMin.equals("")){
				b2FrmTime=b2FrmHr.concat(":").concat(b2FrmMin).concat(":").concat("00");
				b2ToTime=b2ToHr.concat(":").concat(b2ToMin).concat(":").concat("00");

				rvo.setBreak2FromTime(sdf.parse(b2FrmTime));
				rvo.setBreak2ToTime(sdf.parse(b2ToTime));
			}else{
				rvo.setBreak2FromTime(null);
				rvo.setBreak2ToTime(null);
			}
			//(Break3)
			if(request.getParameter("thirdFromHour")!= null && !request.getParameter("thirdFromHour").equalsIgnoreCase("")) {
				 b3FrmHr 					= 	request.getParameter("thirdFromHour");
			} if (request.getParameter("thirdFromMin") != null && !request.getParameter("thirdFromMin").equalsIgnoreCase("")) {
				b3FrmMin 					=	request.getParameter("thirdFromMin");
			} else {
				b3FrmMin 					=	"0";
			} if(request.getParameter("thirdToHour")!= null && !request.getParameter("thirdToHour").equalsIgnoreCase("")) {
				b3ToHr 						=	request.getParameter("thirdToHour");
			} if (request.getParameter("thirdToMin") != null && !request.getParameter("thirdToMin").equalsIgnoreCase("")) {
				b3ToMin 					=	request.getParameter("thirdToMin");
			} else {
				b3ToMin 					=	"0";
			}
			if(!b3FrmHr.equals("") && !b3FrmMin.equals("") && !b3ToHr.equals("") && !b3ToMin.equals("")){
				b3FrmTime=b3FrmHr.concat(":").concat(b3FrmMin).concat(":").concat("00");
				b3ToTime=b3ToHr.concat(":").concat(b3ToMin).concat(":").concat("00");

				rvo.setBreak3FromTime(sdf.parse(b3FrmTime));
				rvo.setBreak3ToTime(sdf.parse(b3ToTime));
			}else{
				rvo.setBreak3FromTime(null);
				rvo.setBreak3ToTime(null);
			}
			// Force Book
			if(request.getParameter("forceBookAllowed")!=null && request.getParameter("forceBookAllowed").equalsIgnoreCase("on")){
				rvo.setIsForceBookAllowed("1");
			}else{
				rvo.setIsForceBookAllowed("0");
			}
			rvo.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
			rvo.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
			
			rvo.setFromTime(sdf.parse(rvo.getFTime()));
			rvo.setToTime(sdf.parse(rvo.getTTime()));
			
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
				empBean.setEmployeeId(Long.parseLong(values[resLen]));				
				beanheader.setEmpDetailsTbl(empBean);
				rvo.setRosterHeaderTbl(beanheader);
				for (int ch = 0; ch < yd.length; ch++) {
					//this is used for already that roster is created on that particular day
					if(!yd[ch].equals("8")){
					//int check = dao.checkingRosterNew1(beanheader, yd[ch],fDate,tDate,rvo);
						int check=0;
					//added by varshini
     				ArrayList<Object> rosterlist	=	dao.getRosterDetailsListWithDay(frmDate, toDate, empBean.getEmployeeId(),yd[ch]);
     				/*ArrayList<Object> rosterlist	=	dao.getRosterDetailsList(frmDate, toDate, empBean.getEmployeeId(),yd[ch]);
					*/
					SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm");
					
					if(rosterlist!=null && rosterlist.size()>0){
						Iterator it			       = rosterlist.iterator();
						String currentFromTime     = fromHour +":"+ fromMin;
						String currentToTime 	   = toHour +":"+ toMin;
						Date convertedFromTime 	   = sdf1.parse(currentFromTime);
						Date convertedToTime 	   = sdf1.parse(currentToTime);
						Date rosterFromTime	       =	null;
						Date rosterToTime		   =	null;
						String finalrosterFromTime = "";
						String finalrosterToTime   = "";
						Date fmRosterTime 		   = null;
						Date toRosterTime 		   = null;
						while(it.hasNext()){
							Object[] rosterBean = (Object[])it.next();
							if(rosterBean[0]!=null) {
								rosterFromTime = (Date)rosterBean[0];
								finalrosterFromTime = sdf1.format(rosterFromTime);
								fmRosterTime  = sdf1.parse(finalrosterFromTime);
							}
							if(rosterBean[1]!=null) {
								rosterToTime  = (Date)rosterBean[1];
								finalrosterToTime = sdf1.format(rosterToTime);
								toRosterTime  = sdf1.parse(finalrosterToTime);
							}
							//if(convertedFromTime.after(doctorFromTime) && currrentTime.before(doctorToTime) || ((doctorFromTime.compareTo(currrentTime)==0)|| (doctorToTime.compareTo(currrentTime)==0))) {
							if((convertedFromTime.after(fmRosterTime) || (convertedFromTime.compareTo(fmRosterTime)==0)) && (convertedToTime.before(toRosterTime) || (convertedToTime.compareTo(toRosterTime)==0)) ) {
								check = 1;
						    }	
							if(((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && convertedToTime.after(fmRosterTime)) 
									&& ((convertedToTime.after(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0)) && convertedFromTime.compareTo(toRosterTime)==0)) {
								check = 1;
						    }else if(((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && convertedToTime.after(fmRosterTime)) && (convertedToTime.before(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0)) ) {
								check = 1;
						    }
							if((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && (convertedToTime.after(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0))) {
								check = 1;
							}
							if(((fmRosterTime.before(convertedFromTime) || (fmRosterTime.compareTo(convertedFromTime)==0)) && (convertedFromTime.before(toRosterTime) ))
									&&(convertedToTime.after(toRosterTime) || (convertedToTime.compareTo(toRosterTime)==0))) {
								check = 1;
							} 
						}
					}
					//varshini end
					if (check >= 1) {
						rvo.setDayId(Integer.parseInt(yd[ch]));
						request.setAttribute("roster", rvo);
						RosterDetailedTbl dayVO			=  	new RosterDetailedTbl();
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
									RosterDetailedTbl rvo1 = new RosterDetailedTbl();								
									RosterHeaderTbl   beanheader1    =   new  RosterHeaderTbl();
									EmpDetailsTbl empBean1			 =	 new EmpDetailsTbl();
									MasterDepartmentTbl	masterBean1	 =	 new MasterDepartmentTbl();
									MasterEmpTypeTbl empTypeBean1	 =	 new MasterEmpTypeTbl();
									MasterWardTbl wardBean1						=	new MasterWardTbl();
									MasterActivityAreaTbl activityBean1			=	new MasterActivityAreaTbl();
									day = Integer.parseInt(d[ch]);
									rvo.setDayId(day);
									Iterator itRos = rList1.iterator();
									while (itRos.hasNext()) {
										RosterDetailedTbl rost = (RosterDetailedTbl) itRos.next();
										flag =	(rost.getDayId() == rvo.getDayId());									
										flag2 =	rost.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId() == rvo.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId();								
										flag7 = (rost.getFromTime() == rvo.getFromTime());									
										flag10 = (rost.getToTime() == rvo.getToTime());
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
											masterBean1.setDeptId(Integer.parseInt(request.getParameter("department")));
											beanheader1.setMasterDepartmentTbl(masterBean1);
										} if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equalsIgnoreCase("")) {
											empTypeBean1.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
											empBean1.setMasterEmpTypeTbl(empTypeBean1);
										} if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
											empBean1.setEmployeeId(Long.parseLong(values[resLen]));				
											beanheader1.setEmpDetailsTbl(empBean1);
										} if(request.getParameter("roomtype")!= null && !request.getParameter("roomtype").equalsIgnoreCase("")) {
											wardBean1.setWardId(Integer.parseInt(request.getParameter("roomtype")));
											beanheader1.setMasterWardTbl(wardBean1);
										} if(request.getParameter("activityArea")!= null && !request.getParameter("activityArea").equalsIgnoreCase("")) {
											activityBean1.setActivityAreaId(Integer.parseInt(request.getParameter("activityArea")));
											beanheader1.setMasterActivityAreaTbl(activityBean1);
										} if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
											fDate       =    request.getParameter("fromDate");
											beanheader1.setFromDate(formatter.parse(request.getParameter("fromDate")));
										} if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
											tDate       =    request.getParameter("toDate");
											beanheader1.setToDate((Date)formatter.parse(request.getParameter("toDate")));
										} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
											beanheader1.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
										} 	
										rvo1.setRosterHeaderTbl(beanheader1);
										rvo1.setEmpId(Long.parseLong(values[resLen]));
										rvo1.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
										rvo1.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
										if(!b1FrmTime.equals("") && !b1ToTime.equals("")){
											rvo1.setBreak1FromTime(sdf.parse(b1FrmTime));
											rvo1.setBreak1ToTime(sdf.parse(b1ToTime));
										}
										if(!b2FrmTime.equals("") && !b2ToTime.equals("")){
											rvo1.setBreak2FromTime(sdf.parse(b2FrmTime));
											rvo1.setBreak2ToTime(sdf.parse(b2ToTime));
										}
										if(!b3FrmTime.equals("") && !b3ToTime.equals("")){
											rvo1.setBreak3FromTime(sdf.parse(b3FrmTime));
											rvo1.setBreak3ToTime(sdf.parse(b3ToTime));
										}
										rvo.setDayId(Integer.parseInt((yd[ch])));
										// Force Book
										if(request.getParameter("forceBookAllowed")!=null && request.getParameter("forceBookAllowed").equalsIgnoreCase("on")){
											rvo1.setIsForceBookAllowed("1");
										}else{
											rvo1.setIsForceBookAllowed("0");
										}
										
										rList.add(rvo1);
										RosterDetailedTbl dayVO			=  	new RosterDetailedTbl();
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
									RosterDetailedTbl rvo1 = new RosterDetailedTbl();								
									RosterHeaderTbl   beanheader1    =   new  RosterHeaderTbl();
									EmpDetailsTbl empBean1			 =	 new EmpDetailsTbl();
									MasterDepartmentTbl	masterBean1	 =	 new MasterDepartmentTbl();
									MasterEmpTypeTbl empTypeBean1	 =	 new MasterEmpTypeTbl();
									MasterWardTbl wardBean1						=	new MasterWardTbl();
									MasterActivityAreaTbl activityBean1			=	new MasterActivityAreaTbl();
									day = Integer.parseInt(d[ch]);
									rvo1.setDayId(day);
									if(request.getParameter("department")!= null && !request.getParameter("department").equalsIgnoreCase("")) {
										masterBean1.setDeptId(Integer.parseInt(request.getParameter("department")));
										beanheader1.setMasterDepartmentTbl(masterBean1);
									} if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equalsIgnoreCase("")) {
										empTypeBean1.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
										empBean1.setMasterEmpTypeTbl(empTypeBean1);
									} if(request.getParameter("resource")!= null && !request.getParameter("resource").equalsIgnoreCase("")) {
										empBean1.setEmployeeId(Long.parseLong(values[resLen]));				
										beanheader1.setEmpDetailsTbl(empBean1);
									} if(request.getParameter("roomtype")!= null && !request.getParameter("roomtype").equalsIgnoreCase("")) {
										wardBean1.setWardId(Integer.parseInt(request.getParameter("roomtype")));
										beanheader1.setMasterWardTbl(wardBean1);
									} if(request.getParameter("activityArea")!= null && !request.getParameter("activityArea").equalsIgnoreCase("")) {
										activityBean1.setActivityAreaId(Integer.parseInt(request.getParameter("activityArea")));
										beanheader1.setMasterActivityAreaTbl(activityBean1);
									} if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
										fDate       =    request.getParameter("fromDate");
										beanheader1.setFromDate(formatter.parse(request.getParameter("fromDate")));    //   setFromDate((Date)formatter.parse(request.getParameter("fromDate")));
									} if(request.getParameter("toDate")!= null &&! request.getParameter("toDate").equalsIgnoreCase("")) {
										tDate       =    request.getParameter("toDate");
										beanheader1.setToDate((Date)formatter.parse(request.getParameter("toDate")));
									} if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
										beanheader1.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
									} 	
									rvo1.setRosterHeaderTbl(beanheader1);
									rvo1.setFTime(fromHour.concat(":").concat(fromMin).concat(":").concat("00"));
									rvo1.setTTime(toHour.concat(":").concat(toMin).concat(":").concat("00")); 
									if(!b1FrmTime.equals("") && !b1ToTime.equals("")){
										rvo1.setBreak1FromTime(sdf.parse(b1FrmTime));
										rvo1.setBreak1ToTime(sdf.parse(b1ToTime));
									}
									if(!b2FrmTime.equals("") && !b2ToTime.equals("")){
										rvo1.setBreak2FromTime(sdf.parse(b2FrmTime));
										rvo1.setBreak2ToTime(sdf.parse(b2ToTime));
									}
									if(!b3FrmTime.equals("") && !b3ToTime.equals("")){
										rvo1.setBreak3FromTime(sdf.parse(b3FrmTime));
										rvo1.setBreak3ToTime(sdf.parse(b3ToTime));
									}
									// Force Book
									if(request.getParameter("forceBookAllowed")!=null && request.getParameter("forceBookAllowed").equalsIgnoreCase("on")){
										rvo1.setIsForceBookAllowed("1");
									}else{
										rvo1.setIsForceBookAllowed("0");
									}
									rvo1.setEmpId(Long.parseLong(values[resLen]));
									rvo.setDayId(Integer.parseInt(d[ch]));
									rList.add(rvo1);
									RosterDetailedTbl dayVO			=  	new RosterDetailedTbl();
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
			if(request.getParameter("isAdded")!=null && request.getParameter("isAdded").equalsIgnoreCase("Y")){
				request.setAttribute("isAdded", "Y");
			}else{
				request.setAttribute("isAdded", "N");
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
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			RosterDetailedTbl bean			=  	null;
			HttpSession session				=	request.getSession(false);
			RosterHeaderTbl   beanheader    =   new  RosterHeaderTbl();
			MasterDepartmentTbl   masterBean =  null;
			MasterWardTbl      wardBean     =   null;
			MasterActivityAreaTbl  activityBean = null;
			EmpDetailsTbl      empBean      =   null;
			MasterEmpTypeTbl   empTypeBean  =   null;
			boolean saveFlag1				=	false;
			DateFormat timeFormatter		=	new SimpleDateFormat("HH:mm:ss");
			SimpleDateFormat formatter 	 	= 	new SimpleDateFormat("dd/MM/yyyy");			
			String s4						=	"";	
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null && !user.getEmpDetailsTbl().getMiddleName().equals("")){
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
			int i 							= 	Integer.parseInt(request.getParameter("table123"));
			int k 							=	1;
			//for (k = 1; k <= i; k++) {}
			for (k = 1; k <= i; k++) {
			    bean = new RosterDetailedTbl();
			    if (request.getParameter("department1" + k) != null && !request.getParameter("department1" + k).equals("")) {
			        masterBean = new MasterDepartmentTbl();
			        masterBean.setDeptId(Integer.parseInt(request.getParameter("department1" + k)));
			        beanheader.setMasterDepartmentTbl(masterBean);
			    }
			    if (request.getParameter("resourceType1" + k) != null && !request.getParameter("resourceType1" + k).equals("")) {
			        empTypeBean = new MasterEmpTypeTbl();
			        empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType1" + k)));
			    }
			    if (request.getParameter("resource1" + k) != null && !request.getParameter("resource1" + k).equals("")) {
			        empBean = new EmpDetailsTbl();
			        empBean.setEmployeeId(Long.parseLong(request.getParameter("resource1" + k)));
			        beanheader.setEmpDetailsTbl(empBean);

			        if (beanheader.getMasterDepartmentTbl() == null) {
			            int deptId = util.getDepartmentIdFromEmpId(Integer.parseInt(request.getParameter("resource1" + k)));

			            if (deptId != 0) {
			                masterBean = new MasterDepartmentTbl();
			                masterBean.setDeptId(deptId);
			                beanheader.setMasterDepartmentTbl(masterBean);
			            }
			        }
			    }
			    if (request.getParameter("max1" + k) != null && !request.getParameter("max1" + k).equals("")) {
			        s4 = request.getParameter("max1" + k);
			        beanheader.setMaxPatients(Integer.parseInt(request.getParameter("max1" + k)));
			    }
			    if (request.getParameter("roomType1" + k) != null && !request.getParameter("roomType1" + k).equals("")) {
			        wardBean = new MasterWardTbl();
			        wardBean.setWardId(Integer.parseInt(request.getParameter("roomType1" + k)));
			        beanheader.setMasterWardTbl(wardBean);
			    }
			    if (request.getParameter("activity1" + k) != null && !request.getParameter("activity1" + k).equals("")) {
			        activityBean = new MasterActivityAreaTbl();
			        activityBean.setActivityAreaId(Integer.parseInt(request.getParameter("activity1" + k)));
			        beanheader.setMasterActivityAreaTbl(activityBean);
			    }
			    beanheader.setFromTime(timeFormatter.parse(request.getParameter("fromTime1" + k)));
			    String  dateFromtime= request.getParameter("fromTime1" + k);
			    beanheader.setToTime(timeFormatter.parse(request.getParameter("toTime1" + k)));
			    String  dateTotime= request.getParameter("fromTime1" + k);
			    String s9 = request.getParameter("fromDate1" + k);
			    beanheader.setFromDate(formatter.parse(request.getParameter("fromDate1" + k)));
			    String s10 = request.getParameter("toDate1" + k);
			    beanheader.setToDate(formatter.parse(request.getParameter("toDate1" + k)));
			    ArrayList list = new ArrayList();
			    list = dao.getDates(s9, s10);

			    if (request.getParameter("check123" + k) != null && Integer.parseInt(request.getParameter("check123" + k)) == k) {
			        for (int m = list.size() - 1; m >= 0; m--) {
			            RosterHeaderTbl roster = (RosterHeaderTbl) list.get(m);
			            Date dd = roster.getDate();
			            bean.setDate(dd);

			            int n = Integer.parseInt(request.getParameter("day1" + k));
			            // (Added By anilkumar )Check if the roster already exists for this doctor and date  
			            boolean isRosterExists = dao.isRosterExistsForDoctorAndDate(beanheader.getEmpDetailsTbl().getEmployeeId(), dd , dateFromtime,dateTotime);
			            if (isRosterExists) {
			                System.out.println("Skipping roster creation for date: " + dd + " as it already exists.");
			                continue; // Skip to the next date
			            }

			            if (dd.getDay() == n) {
			                String id = util.getCurrentRunningNumber(1003, year, user.getMasterServiceEntityTbl().getServiceEntityId());
			                if (id != null) {
			                    beanheader.setRosterId(id);
			                    boolean saveFlag = util.save(beanheader);
			                    if (saveFlag) {
			                        util.updateCurrentRunningNumber(1003, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
			                    }
			                }
			                bean.setRosterHeaderTbl(beanheader);
			                bean.setDayId(n);
			                bean.setFromTime(beanheader.getFromTime());
			                bean.setToTime(beanheader.getToTime());
			                bean.setMaxPatients(Integer.parseInt(s4));
			                bean.setStatus("Available");
			                if (request.getParameter("break1FrmTime" + k) != null && !request.getParameter("break1FrmTime" + k).equals("") && !request.getParameter("break1FrmTime" + k).equals("00:00:00")) {
			                    bean.setBreak1FromTime(timeFormatter.parse(request.getParameter("break1FrmTime" + k)));
			                }
			                if (request.getParameter("break1ToTime" + k) != null && !request.getParameter("break1ToTime" + k).equals("") && !request.getParameter("break1ToTime" + k).equals("00:00:00")) {
			                    bean.setBreak1ToTime(timeFormatter.parse(request.getParameter("break1ToTime" + k)));
			                }
			                if(request.getParameter("break2FrmTime"+k)!=null && !request.getParameter("break2FrmTime"+k).equals("")&& !request.getParameter("break2FrmTime"+k).equals("00:00:00")){
								 bean.setBreak2FromTime(timeFormatter.parse(request.getParameter("break2FrmTime"+k)));
							 }
							 if(request.getParameter("break2ToTime"+k)!=null && !request.getParameter("break2ToTime"+k).equals("") && !request.getParameter("break2ToTime"+k).equals("00:00:00")){
								 bean.setBreak2ToTime(timeFormatter.parse(request.getParameter("break2ToTime"+k)));
							 }
							 if(request.getParameter("break3FrmTime"+k)!=null && !request.getParameter("break3FrmTime"+k).equals("") && !request.getParameter("break3FrmTime"+k).equals("00:00:00")){
								 bean.setBreak3FromTime(timeFormatter.parse(request.getParameter("break3FrmTime"+k)));
							 }
							 if(request.getParameter("break3ToTime"+k)!=null && !request.getParameter("break3ToTime"+k).equals("") && !request.getParameter("break3ToTime"+k).equals("00:00:00")){
								 bean.setBreak3ToTime(timeFormatter.parse(request.getParameter("break3ToTime"+k)));
							 }

			                if (request.getParameter("forceBook" + k) != null && request.getParameter("forceBook" + k).equalsIgnoreCase("1")) {
			                    bean.setIsForceBookAllowed(request.getParameter("forceBook" + k));
			                } else {
			                    bean.setIsForceBookAllowed("0");
			                }
			                if (request.getParameter("forceBookAllowed") != null && request.getParameter("forceBookAllowed").equalsIgnoreCase("on")) {
			                    bean.setIsForceBookAllowed("1");
			                } else {
			                    bean.setIsForceBookAllowed("0");
			                }
			                bean.setFullLeave("0");
			                saveFlag1 = util.save(bean);
			            }
			        }
			    }
			}
			if (saveFlag1) {
			    request.setAttribute("status", "Roster Successfully Created");
			} else {
			    request.setAttribute("status", "Failed To Create Roster");
			}
			session.setAttribute("ros", null);

			}
		 }catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}
			return mapping.findForward("success");
	}
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm a");
		SimpleDateFormat sdft = new SimpleDateFormat("HH:mm");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRoster(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.length>0&& l[0]!=null){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));	
				}
				//Emp Full Name
				
				if(l.length>1&& l[1]!=null && !l[1].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>2&& l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>3&& l[3]!=null && !l[3].toString().equals("")){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>4&& l[4]!=null && !l[4].toString().equals("")){
					row.add(new JsonPrimitive(sdf.format((Date) l[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				Date fromtime=null;
				Date totime  = null;
				if(l.length>5 && l[5]!=null && !l[5].toString().equals("")){
					 fromtime  = (Date) l[5];
					//row.add(new JsonPrimitive(sdf1.format(fromtime)));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
					
				if(l.length>6 && l[6]!=null && !l[6].toString().equals("") && fromtime!=null){
					totime  = (Date) l[6];
					row.add(new JsonPrimitive((sdft.format(fromtime)+ " - " +sdft.format(totime))));	
				}else{
					row.add(new JsonPrimitive(""));	
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	*/
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		RosterDetailedTbl bean           =	  	new RosterDetailedTbl();		
		String rosterId  				 = 		request.getParameter("rosterId");
		String rosterslot	             =      request.getParameter("rosterSlotTime");
		SimpleDateFormat sdf 			 = 		new SimpleDateFormat("HH:mm");
		SimpleDateFormat sdf1 			 = 		new SimpleDateFormat("hh:mm a");
		String args[] 		 			 =      rosterslot.split("-");
		Date fromTime  				 	 = 		sdf.parse(args[0]);
		Date toTime  					 = 		sdf.parse(args[1]);
		String rosFrmTime				 = 		sdf.format(fromTime);
		String rosToTime				 = 		sdf.format(toTime);
		ArrayList daysList 				 = 	    new ArrayList();
		bean							 =		dao.getRosterDetails(rosterId);	
		daysList.add(bean);
		
		ArrayList	schList				 =		dao.scheduleTimeDetails(bean.getDate(), bean.getDate(), bean.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(), rosFrmTime, rosToTime);
		if(schList.size()>0){
			request.setAttribute("scheduled", "1");
		}
		request.setAttribute("roster",bean);
		request.setAttribute("daysList",daysList);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");		
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	*/
	@SuppressWarnings("unlikely-arg-type")
	public ActionForward updateRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String fromMin 						=	"";
			String toMin 						=   "";
			String fromHour                     =   "";
			String toHour                       =   ""; 
			RosterDetailedTbl rvo				=  	(RosterDetailedTbl) form;	
			RosterHeaderTbl   beanheader    	=   new  RosterHeaderTbl();
			MasterDepartmentTbl  masterBean		=   new MasterDepartmentTbl();
			MasterWardTbl      wardBean     	=   new MasterWardTbl();
			EmpDetailsTbl      empBean      	=   new EmpDetailsTbl();
			MasterEmpTypeTbl   empTypeBean  	=   new MasterEmpTypeTbl();
			SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
			DateFormat timeFormatter			=	new SimpleDateFormat("HH:mm:ss");
			
			String b1FrmHr="",b2FrmHr="",b3FrmHr="";
			String b1FrmMin="",b2FrmMin="",b3FrmMin="";//For recording break Times
			String b1ToHr="",b2ToHr="",b3ToHr="";
			String b1ToMin="",b2ToMin="",b3ToMin="";
			String b1FrmTime="",b2FrmTime="",b3FrmTime="";
			String b1ToTime="",b2ToTime="",b3ToTime="";
			String FromTime1 ="", toTime1="";
			String  FromTime2="", Totime2="";
			String FromTime3= "", Totime3="";
			
			Date frmDate						=	null;
			Date toDate							=	null;
			if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
				beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
				frmDate	=	formatter.parse(request.getParameter("fromDate"));    
			}
			if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
				toDate	=	formatter.parse(request.getParameter("toDate"));
			}
			if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equals("")) {
				 fromHour 					= 	request.getParameter("fromHour");
			} 
			if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equals("")) {
				fromMin 					=	request.getParameter("fromMin");
			} else {
				fromMin 					=	"0";
			}
			if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equals("")) {
				toHour 						=	request.getParameter("toHour");
			} 
			if (request.getParameter("toMin") != null && !request.getParameter("toHour").equals("")) {
				toMin 						=	request.getParameter("toMin");
			} else {
				toMin 						=	"0";
			}
			String frmHrMin = "";
			if(!fromHour.equals("")){
				frmHrMin = fromHour+":"+fromMin;
			}
			String toHrMin  = "";
			if(!toHour.equals("")){
				toHrMin = toHour+":"+toMin;
			}
			Long empId = Long.parseLong(request.getParameter("resource"));
			RosterDetailedTbl bean           =	  	new RosterDetailedTbl();		
			String rosterId  				 = 		request.getParameter("rosterId");
			ArrayList daysList 				 = 	    new ArrayList();
			bean							 =		dao.getRosterDetails(rosterId);
			//ArrayList<Object> rosterlist	=	dao.getRosterDetailsList(frmDate, toDate, empId);
			ArrayList list	=	dao.scheduleTimeDetails(bean.getDate(), bean.getDate(), empId,frmHrMin,toHrMin);
			
			if(list!=null && list.size()>0){//Patients are Scheduled
				Iterator it						=	list.iterator();
				ShedulingDetailsTbl	schBean		=	null;	
				String schDates					=	"";
				while(it.hasNext()){
					schBean						=	(ShedulingDetailsTbl)it.next();
					if(schDates!=null && !schDates.equals("")){
						schDates				=	schDates+ ", "+formatter.format(schBean.getShedulingDate());
					}else{
						schDates				=	formatter.format(schBean.getShedulingDate());
					}
				}
				request.setAttribute("status", "Patients are Scheduled for this Doctor.");
					
				daysList.add(bean);
				
				ArrayList	schList				 =		dao.scheduleTimeDetails(bean.getDate(), bean.getDate(), bean.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(), "", "");
				if(schList.size()>0){
					request.setAttribute("scheduled", "1");
				}
				request.setAttribute("roster",bean);
				request.setAttribute("daysList",daysList);
				request.setAttribute("buttonText","update");
				return mapping.findForward("display");
				}else{
					MasterActivityAreaTbl  activityBean = new  MasterActivityAreaTbl();	
					if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equals("")) {
						 fromHour 					= 	request.getParameter("fromHour");
					} 
					if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equals("")) {
						fromMin 					=	request.getParameter("fromMin");
					} else {
						fromMin 					=	"0";
					}
					if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equals("")) {
						toHour 						=	request.getParameter("toHour");
					} 
					if (request.getParameter("toMin") != null && !request.getParameter("toHour").equals("")) {
						toMin 						=	request.getParameter("toMin");
					} else {
						toMin 						=	"0";
					}
				
					
					if(request.getParameter("department")!= null && !request.getParameter("department").equals("")) {
						masterBean.setDeptId(Integer.parseInt(request.getParameter("department")));
						beanheader.setMasterDepartmentTbl(masterBean);
					} 
					if(request.getParameter("resourceType")!= null && !request.getParameter("resourceType").equals("")) {
						empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
					} 
					if(request.getParameter("resource")!= null && !request.getParameter("resource").equals("")) {
						empBean.setEmployeeId(Long.parseLong(request.getParameter("resource")));				
						beanheader.setEmpDetailsTbl(empBean);
					} 
					if(request.getParameter("roomtype")!= null && !request.getParameter("roomtype").equals("")) {
						wardBean.setWardId(Integer.parseInt(request.getParameter("roomtype")));
						beanheader.setMasterWardTbl(wardBean);
					} 
					if(request.getParameter("activityArea")!= null && !request.getParameter("activityArea").equals("")) {
						activityBean.setActivityAreaId(Integer.parseInt(request.getParameter("activityArea")));
						beanheader.setMasterActivityAreaTbl(activityBean);
					}			
					if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equals("")) {
						beanheader.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
						rvo.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
					}			
					if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equals("")) {
						beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));    //   setFromDate((Date)formatter.parse(request.getParameter("fromDate")));
					}
					if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equals("")) {
						beanheader.setToDate((Date)formatter.parse(request.getParameter("toDate")));
					}
					beanheader.setFromTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					beanheader.setToTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	user.getUserName()+"-";
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					beanheader.setUpdatedDate(resultdate);
					
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null && !user.getEmpDetailsTbl().getMiddleName().equals("")){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
						genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
					}
					beanheader.setUpdatedBy(genBy);
					beanheader.setGeneratedBy(genBy);
					Date date				=	new Date();			
					Calendar cal 			= 	Calendar.getInstance();
					beanheader.setGeneratedDate(date);
					beanheader.setGeneratedTime(cal.getTime());
					beanheader.setRosterId(request.getParameter("rosterId"));   
					rvo.setRosterHeaderTbl(beanheader);				
					rvo.setFromTime(timeFormatter.parse(fromHour.concat(":").concat(fromMin).concat(":").concat("00")));
					rvo.setToTime(timeFormatter.parse(toHour.concat(":").concat(toMin).concat(":").concat("00")));  
					rvo.setRosterDetailedId(Integer.parseInt(request.getParameter("rosterLineId")));
					if(request.getParameter("maxPatients")!= null && request.getParameter("maxPatients")!= "") {				
						rvo.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
					}	
					if(request.getParameter("cDate")!= null && !request.getParameter("cDate").equals("")) {
						rvo.setDate((Date)formatter.parse(request.getParameter("cDate")));
					}	
					if(request.getParameter("day")!= null && !request.getParameter("day").equals("")) {								
						rvo.setDayId(Integer.parseInt(request.getParameter("day")));
					}
					rvo.setStatus("Available");
					//by Akshat(Break1)
					if(request.getParameter("firstFromHour")!= null && !request.getParameter("firstFromHour").equals("") && !request.getParameter("firstFromHour").equals("0")) {
						 b1FrmHr 					= 	request.getParameter("firstFromHour");
					} if (request.getParameter("firstFromMin") != null && !request.getParameter("firstFromMin").equals("")) {
						b1FrmMin 					=	request.getParameter("firstFromMin");
					} else {
						b1FrmMin 					=	"0";
					} if(request.getParameter("firstToHour")!= null && !request.getParameter("firstToHour").equals("") && !request.getParameter("firstToHour").equals("0")) {
						b1ToHr 						=	request.getParameter("firstToHour");
					} if (request.getParameter("firstToMin") != null && !request.getParameter("firstToMin").equals("")) {
						b1ToMin 					=	request.getParameter("firstToMin");
					} else {
						b1ToMin 					=	"0";
					}
					if(!b1FrmHr.equals("") && !b1FrmMin.equals("") && !b1ToHr.equals("") && !b1ToMin.equals("")){
						b1FrmTime=b1FrmHr.concat(":").concat(b1FrmMin).concat(":").concat("00");
						b1ToTime=b1ToHr.concat(":").concat(b1ToMin).concat(":").concat("00");
		
						rvo.setBreak1FromTime(timeFormatter.parse(b1FrmTime));
						rvo.setBreak1ToTime(timeFormatter.parse(b1ToTime));
					}else{
						rvo.setBreak1FromTime(null);
						rvo.setBreak1ToTime(null);
					}
					//(Break2)
					if(request.getParameter("secndFromHour")!= null && !request.getParameter("secndFromHour").equals("")&& !request.getParameter("secndFromHour").equals("0")) {
						 b2FrmHr 					= 	request.getParameter("secndFromHour");
					} if (request.getParameter("secndFromMin") != null && !request.getParameter("secndFromMin").equals("")) {
						b2FrmMin 					=	request.getParameter("secndFromMin");
					} else {
						b2FrmMin 					=	"0";
					} if(request.getParameter("secndToHour")!= null && !request.getParameter("secndToHour").equals("") && !request.getParameter("secndToHour").equals("0")) {
						b2ToHr 						=	request.getParameter("secndToHour");
					} if (request.getParameter("secndToMin") != null && !request.getParameter("secndToMin").equals("")) {
						b2ToMin 					=	request.getParameter("secndToMin");
					} else {
						b2ToMin 					=	"0";
					}
					if(!b2FrmHr.equals("") && !b2FrmMin.equals("") && !b2ToHr.equals("") && !b2ToMin.equals("")){
						b2FrmTime=b2FrmHr.concat(":").concat(b2FrmMin).concat(":").concat("00");
						b2ToTime=b2ToHr.concat(":").concat(b2ToMin).concat(":").concat("00");
		
						rvo.setBreak2FromTime(timeFormatter.parse(b2FrmTime));
						rvo.setBreak2ToTime(timeFormatter.parse(b2ToTime));
					}else{
						rvo.setBreak2FromTime(null);
						rvo.setBreak2ToTime(null);
					}
					//(Break3)
					if(request.getParameter("thirdFromHour")!= null && !request.getParameter("thirdFromHour").equals("") && !request.getParameter("thirdFromHour").equals("0")) {
						 b3FrmHr 					= 	request.getParameter("thirdFromHour");
					} if (request.getParameter("thirdFromMin") != null && !request.getParameter("thirdFromMin").equals("")) {
						b3FrmMin 					=	request.getParameter("thirdFromMin");
					} else {
						b3FrmMin 					=	"0";
					} if(request.getParameter("thirdToHour")!= null && !request.getParameter("thirdToHour").equals("")&& !request.getParameter("thirdToHour").equals("0")) {
						b3ToHr 						=	request.getParameter("thirdToHour");
					} if (request.getParameter("thirdToMin") != null && !request.getParameter("thirdToMin").equals("")) {
						b3ToMin 					=	request.getParameter("thirdToMin");
					} else {
						b3ToMin 					=	"0";
					}
					if(!b3FrmHr.equals("") && !b3FrmMin.equals("") && !b3ToHr.equals("") && !b3ToMin.equals("")){
						b3FrmTime=b3FrmHr.concat(":").concat(b3FrmMin).concat(":").concat("00");
						b3ToTime=b3ToHr.concat(":").concat(b3ToMin).concat(":").concat("00");
		
						rvo.setBreak3FromTime(timeFormatter.parse(b3FrmTime));
						rvo.setBreak3ToTime(timeFormatter.parse(b3ToTime));
					}else{
						rvo.setBreak3FromTime(null);
						rvo.setBreak3ToTime(null);
					}
					
					if(request.getParameter("forceBookAllowed")!=null && request.getParameter("forceBookAllowed").equalsIgnoreCase("on")){
						rvo.setIsForceBookAllowed("1");
					}else{
						rvo.setIsForceBookAllowed("0");
					}
					if(request.getParameter("fullLeave")!=null && !request.getParameter("fullLeave").equalsIgnoreCase("")){
						rvo.setFullLeave(request.getParameter("fullLeave"));
					}
					if(request.getParameter("plFromTime")!=null && !request.getParameter("plFromTime").equalsIgnoreCase("")){
						rvo.setPlFromTime(request.getParameter("plFromTime"));
					} else {
						rvo.setPlFromTime(null);  
					}
					if(request.getParameter("plToTime")!=null && !request.getParameter("plToTime").equalsIgnoreCase("")){
						rvo.setPlToTime(request.getParameter("plToTime"));
					}else {
						rvo.setPlToTime(null);  
					}
					RosterDetailedTbl rtdo=(RosterDetailedTbl)util.getObject("RosterDetailedTbl", "rosterHeaderTbl.rosterId", request.getParameter("rosterId"), 0, 0l);
					if(rtdo.getRsnCancelSchDocTbl()!=null && rtdo.getRsnCancelSchDocTbl().getRsnCancelSchDocId()!=null && !rtdo.getRsnCancelSchDocTbl().getRsnCancelSchDocId().equals("")){
						RsnCancelSchDocTbl rsw=new RsnCancelSchDocTbl();
						rsw.setRsnCancelSchDocId(rtdo.getRsnCancelSchDocTbl().getRsnCancelSchDocId());
						rvo.setRsnCancelSchDocTbl(rsw);
					}
					SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm");
					Date convertedFromTime 	   = sdf1.parse(frmHrMin);
					Date convertedToTime 	   = sdf1.parse(toHrMin);
					boolean flag  = false;
					boolean flag1 = false;
					boolean updateFlag = true;
					/*if(rosterlist!=null && rosterlist.size()>0){
						Iterator it			       = rosterlist.iterator();
						Date rosterFromTime	       =	null;
						Date rosterToTime		   =	null;
						String finalrosterFromTime = "";
						String finalrosterToTime   = "";
						Date fmRosterTime 		   = null;
						Date toRosterTime 		   = null;
						
						while(it.hasNext()){
							Object[] rosterBean = (Object[])it.next();
							if(rosterBean[0]!=null) {
								rosterFromTime = (Date)rosterBean[0];
								finalrosterFromTime = sdf1.format(rosterFromTime);
								fmRosterTime  = sdf1.parse(finalrosterFromTime);
							}
							if(rosterBean[1]!=null) {
								rosterToTime  = (Date)rosterBean[1];
								finalrosterToTime = sdf1.format(rosterToTime);
								toRosterTime  = sdf1.parse(finalrosterToTime);
							}
							if(convertedFromTime.compareTo(fmRosterTime)==0 && convertedToTime.compareTo(toRosterTime)==0 ) {
								updateFlag  = false;
							}
							if((convertedFromTime.after(fmRosterTime) || (convertedFromTime.compareTo(fmRosterTime)==0)) && (convertedToTime.before(toRosterTime) || (convertedToTime.compareTo(toRosterTime)==0)) ) {
								updateFlag  = false;
						    }	
							if(((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && convertedToTime.after(fmRosterTime)) 
									&& ((convertedToTime.after(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0)) && convertedFromTime.compareTo(toRosterTime)==0)) {
								updateFlag  = false;
						    }else if(((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && convertedToTime.after(fmRosterTime)) && (convertedToTime.before(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0)) ) {
						    	updateFlag  = false;
						    }
							if((convertedFromTime.before(fmRosterTime)||(convertedFromTime.compareTo(fmRosterTime)==0)) && (convertedToTime.after(toRosterTime)||(convertedToTime.compareTo(toRosterTime)==0))) {
								updateFlag  = false;
							}
							if(((fmRosterTime.before(convertedFromTime) || (fmRosterTime.compareTo(convertedFromTime)==0)) && (convertedFromTime.before(toRosterTime) ))
									&&(convertedToTime.after(toRosterTime) || (convertedToTime.compareTo(toRosterTime)==0))) {
								updateFlag  = false;
							} 
						 }
						if(updateFlag) {
							flag  = util.update(beanheader);
							flag1 = util.update(rvo);
						}
						
					}*/
					flag  = util.update(beanheader);
					flag1 = util.update(rvo);
					if(flag == true && flag1 == true) {				
						request.setAttribute("status", "Roster Updated Successfully with id : "+request.getParameter("rosterId"));				
					}
					else {				
						request.setAttribute("status", "Failed To Update Roster");
					}
			}
		}
		 catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward delete(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		String s = request.getParameter("check123");
		RosterDetailedTbl rvo = (RosterDetailedTbl) form;
		String fromMin = "", toMin = "";
		String fromHour = request.getParameter("fromHour");
		try {
			if (request.getParameter("fromMin") != null) {
				fromMin = request.getParameter("fromMin");
			} else {
				fromMin = "0";
			}
			String toHour = request.getParameter("toHour");
			if (request.getParameter("toMin") != null) {
				toMin = request.getParameter("toMin");
			} else {
				toMin = "0";
			}				
			fromHour = fromHour.concat(":");
			rvo.setFTime(fromHour.concat(fromMin));
			toHour = toHour.concat(":");
			rvo.setTTime(toHour.concat(toMin));				
			ArrayList rosList = new ArrayList();
			HttpSession sess = request.getSession(false);
			if (sess.getAttribute("ros") != null) {
				rosList = (ArrayList) sess.getAttribute("ros");
				int i = Integer.parseInt(s);
				rosList.remove(i - 1);
				sess.setAttribute("ros", rosList);
				request.setAttribute("roster", rvo);
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		HttpSession session				=	request.getSession(false);
		session.setAttribute("ros", null); 
		return mapping.findForward("success");
	}
	
	public ActionForward createLeaveSlots(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			RosterDetailedTbl bean				=  	new RosterDetailedTbl();
			MasterDepartmentTbl   masterBean 	=  	null;
			RosterHeaderTbl beanheader			=	new RosterHeaderTbl();
			EmpDetailsTbl      empBean      	=   null;
			MasterEmpTypeTbl   empTypeBean  	=   null;
			RsnCancelSchDocTbl	canRsn			=	null;
			SimpleDateFormat dtFormatter		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");			
			boolean updateFlag					=	false;
			boolean partialLeave				=	false;
			int empType							=	0;
			String fromHour	= "",toHour = "";
			String fromMin = "",toMin = "";

			SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm");

			HttpSession userSession				=	request.getSession(false);
			if(userSession.getAttribute("LoginUser") != null) {
			}
			
			Date frmDate	=	null;
			Date toDate		=	null;
			String FromDate1  = null; 
			String Todate1  = null;
			String FromDate2  = null; 
			String Todate2  = null;
			String FromDate3  = null; 
			String Todate3  = null;
			
			if(request.getParameter("resourceType")!=null && !request.getParameter("resourceType").equals("")){
				empTypeBean	=	new MasterEmpTypeTbl();
				empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
				empType		=	Integer.parseInt(request.getParameter("resourceType"));
			}
			if(request.getParameter("resource")!=null && !request.getParameter("resource").equals("")){
				empBean	=	new EmpDetailsTbl();
				empBean.setEmployeeId(Long.parseLong(request.getParameter("resource")));
				if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
					masterBean	=	new MasterDepartmentTbl();
					masterBean.setDeptId(Integer.parseInt(request.getParameter("department")));
					empBean.setMasterDepartmentTblByDeptId(masterBean);
				}
				empBean.setMasterEmpTypeTbl(empTypeBean);
				beanheader.setEmpDetailsTbl(empBean);
			}
			if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
				beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
				frmDate	=	formatter.parse(request.getParameter("fromDate"));    
			}
			if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
				toDate	=	formatter.parse(request.getParameter("toDate"));
			}
			if(request.getParameter("partialFromDate")!= null && !request.getParameter("partialFromDate").equalsIgnoreCase("")) {
				beanheader.setFromDate(formatter.parse(request.getParameter("partialFromDate")));
				frmDate	=	formatter.parse(request.getParameter("partialFromDate"));    
			}
			if(request.getParameter("condition")!= null && !request.getParameter("condition").equalsIgnoreCase("")) {
				if(request.getParameter("condition").equalsIgnoreCase("Partial")){
					partialLeave	=	true;
				}
				request.setAttribute("leaveType",request.getParameter("condition"));
			}
			if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equalsIgnoreCase("")) {
				 fromHour 					= 	request.getParameter("fromHour");
			} 
			if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equalsIgnoreCase("")) {
				fromMin 					=	request.getParameter("fromMin");
			} else {
				fromMin 					=	"00";
			}
			if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equalsIgnoreCase("")) {
				toHour 						=	request.getParameter("toHour");
			}
			if (request.getParameter("toMin") != null && !request.getParameter("toHour").equalsIgnoreCase("")) {
				toMin 						=	request.getParameter("toMin");
			} else {
				toMin 						=	"00";
			}
			
			bean.setRosterHeaderTbl(beanheader);
			ArrayList list	=	dao.searchRosterForLeave(bean, frmDate, toDate,empType);
			if(list.size()>0){//Employee is rostered
				ArrayList schList	= 	new ArrayList();	
				if(frmDate!=null && toDate!=null){
					schList	=	dao.scheduleTimeDetails(frmDate, toDate, empBean.getEmployeeId(),"","");
				}else{
					String frmTime	=	fromHour+":"+fromMin;
					String toTime	=	toHour+":"+toMin;
					bean.setFTime(frmTime);
					bean.setTTime(toTime);
					if(request.getParameter("blckReason")!=null && !request.getParameter("blckReason").equals("")){
						canRsn	=	new RsnCancelSchDocTbl();
						canRsn.setRsnCancelSchDocId(Integer.parseInt(request.getParameter("blckReason")));
						bean.setRsnCancelSchDocTbl(canRsn);
					}else {
						bean.setRsnCancelSchDocTbl(null);  
					}
					schList	=	dao.scheduleTimeDetails(frmDate, frmDate, empBean.getEmployeeId(),frmTime,toTime);
				}
				if(schList.size()>0){//Patient Are scheduled
					request.setAttribute("status", "Patients Are Scheduled on These Days. Kindly Reschedule Them.");
					request.setAttribute("formBean", bean);
					return mapping.findForward("failure");
				}else{
					RosterDetailedTbl sdt =(RosterDetailedTbl)util.getObject("RosterDetailedTbl","rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empTypeId","",empType,0);
					if(sdt!=null) {
						if( sdt.getBreak1FromTime()!=null &&   sdt.getBreak1ToTime()!=null && sdt.getBreak2FromTime()!=null && sdt.getBreak2ToTime()!=null && sdt.getBreak3FromTime()!=null && sdt.getBreak3ToTime()!=null) {
						FromDate1=    sdt.getBreak1FromTime().toString();
						Todate1 =  sdt.getBreak1ToTime().toString();
						FromDate2= sdt.getBreak2FromTime().toString();
						Todate2=  sdt.getBreak2ToTime().toString();
						FromDate3= sdt.getBreak3FromTime().toString();
						Todate3=  sdt.getBreak3ToTime().toString();
						} else if( sdt.getBreak1FromTime()!=null &&   sdt.getBreak1ToTime()!=null && sdt.getBreak2FromTime()!=null && sdt.getBreak2ToTime()!=null) {
							FromDate1=    sdt.getBreak1FromTime().toString();
							Todate1 =  sdt.getBreak1ToTime().toString();
							FromDate2= sdt.getBreak2FromTime().toString();
							Todate2=  sdt.getBreak2ToTime().toString();
						}else if(sdt.getBreak1FromTime()!=null &&   sdt.getBreak1ToTime()!=null ){
							FromDate1=    sdt.getBreak1FromTime().toString();
							Todate1 =  sdt.getBreak1ToTime().toString();
						}
                    	   }
                       
 					if(partialLeave){//It is a partial Day Leave
						String leaveFrmTime	=	fromHour+":"+fromMin;
						String leaveToTime	=	toHour+":"+toMin;
						String D1 =null;
						String D2 =null;
						String D3 =null;
						String PartialDate =null;			
			            ArrayList slot	=	new ArrayList();
						Iterator it	=	list.iterator();
						while(it.hasNext()){
							RosterDetailedTbl rosterBean	=	(RosterDetailedTbl)it.next();
							int i=Integer.parseInt(rosterBean.getRosterHeaderTbl().getMaxPatients().toString());
							SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
							String frTime = sdf.format(rosterBean.getFromTime());
							String tTime = sdf.format(rosterBean.getToTime());
							String recfromdate=formatter.format(frmDate)+" "+frTime;
						 	String rectodate=formatter.format(frmDate)+" "+tTime; 
						 	Date fromDateTime=dtFormatter.parse(recfromdate);
						 	Date toDateTime=dtFormatter.parse(rectodate);
						 	slot.add(sdf.format(fromDateTime));
					 		while(fromDateTime.before(toDateTime)){
					 			Calendar cal=Calendar.getInstance();
					 			cal.setTime(fromDateTime);
					 			cal.add(cal.MINUTE, i);
					 			fromDateTime=cal.getTime();
					 			if(fromDateTime.before(toDateTime) || fromDateTime.equals(toDateTime))
					 				slot.add(sdf.format(fromDateTime));
					 		}
					 		leaveFrmTime	=	sdf.format(sdf.parse(leaveFrmTime));
					 		leaveToTime		=	sdf.format(sdf.parse(leaveToTime));
							if(slot.contains(leaveFrmTime) && slot.contains(leaveToTime) ){//Acc to Time slots
								rosterBean.setPlFromTime(leaveFrmTime);
								rosterBean.setPlToTime(leaveToTime);
								if(request.getParameter("blckReason")!=null && !request.getParameter("blckReason").equals("")){
									canRsn	=	new RsnCancelSchDocTbl();
									canRsn.setRsnCancelSchDocId(Integer.parseInt(request.getParameter("blckReason")));
									rosterBean.setRsnCancelSchDocTbl(canRsn); 
								}else {
									rosterBean.setRsnCancelSchDocTbl(null);  
								}
								if(FromDate1!=null  &&  Todate1!=null && Todate1.equals("") &&  !FromDate1.equals("") ) {
								  D1 =	String.valueOf(sdf1.format((sdt.getBreak1FromTime()))) +"-"+ String.valueOf(sdf1.format((sdt.getBreak1ToTime())));
                                  PartialDate=	 leaveFrmTime +"-"+	 leaveToTime;							
								}
								if(FromDate2!=null && !Todate2.equals("") &&  Todate2!=null && FromDate2.equals("") ) {
									  D2 =	String.valueOf(sdf1.format((sdt.getBreak2FromTime()))) +"-"+ String.valueOf(sdf1.format((sdt.getBreak2ToTime())));
	                                  							
									}
								if(FromDate3!=null && !Todate3.equals("")  &&  Todate3!=null && !FromDate3.equals("") ) {
									  D3 =	String.valueOf(sdf1.format((sdt.getBreak3FromTime()))) +"-"+ String.valueOf(sdf1.format((sdt.getBreak3ToTime())));
	                               }
								    if(D1!=null && D2!=null && D3!=null) {
								   if(!D1.equals(PartialDate)) {
									   updateFlag	=	util.update(rosterBean);
								   }else if(!D2.equals(PartialDate)) {
									   updateFlag	=	util.update(rosterBean);   
								   }else if(!D3.equals(PartialDate)) {
									   updateFlag	=	util.update(rosterBean);
								   }else {
									   request.setAttribute("status", "Slots are already blocked for this time.");  
								   }
								 } else {
									 updateFlag	=	util.update(rosterBean);
								 }
								if(updateFlag){
									request.setAttribute("status", "Slots Blocked Successfully");
								}else{
									request.setAttribute("status", "Failure to Block Slots");
								}
								
							}else{
								String propFrmTime	=	"";
								String propEndTime	=	"";
								for(int j = 0; j < slot.size(); j++){
									if(sdf.parse(slot.get(j).toString()).before(sdf.parse(leaveFrmTime)) || sdf.parse(slot.get(j).toString()).equals(sdf.parse(leaveFrmTime))){
										propFrmTime	=	slot.get(j).toString();
									}else{
										break;
									}
								}
								int k	=	0;
								for(k = 0; k < slot.size(); k++){
									if(sdf.parse(slot.get(k).toString()).after(sdf.parse(leaveToTime)) || sdf.parse(slot.get(k).toString()).equals(sdf.parse(leaveToTime))){
										break;
									}
								}if(k>0){
									if(k==slot.size()){
										propEndTime	=	slot.get(k-1).toString();
									}else{
										propEndTime	=	slot.get(k).toString();
									}
								}
								request.setAttribute("status", "Select Proper Time Slots as "+propFrmTime+" to "+propEndTime);
								request.setAttribute("formBean", bean);
								return mapping.findForward("failure");
							}
						}//end of while loop
					}else{//It is a full day Leave
						Iterator it =	list.iterator();
						while(it.hasNext()){
							RosterDetailedTbl rosterBean	=	(RosterDetailedTbl)it.next();
							rosterBean.setFullLeave("1");
							updateFlag	=	util.update(rosterBean);
							if(updateFlag){
								request.setAttribute("status", "Leave Applied For The Days");
							}else{
								request.setAttribute("status", "Failure to Apply Leave");
							}
							
						}
					}
				}
			}else{//Employee is not rostered
				request.setAttribute("status", "Employee Is Not Rostered For Particular Days");
				request.setAttribute("formBean", bean);
				return mapping.findForward("failure");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			//log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchLeaveRosters(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchLeaveRoster(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.length>0 && l[0]!=null){
				row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>1 && l[1]!=null && !l[1].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>2 && l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.length>3 && l[3]!=null && !l[3].toString().equals("")){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.length>4 && l[4]!=null && !l[4].toString().equals("")){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.length>5 && l[5]!=null && !l[5].toString().equals("")){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l[6]!=null){
					SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
					Date getDate = (Date) l[6];
					row.add(new JsonPrimitive(sdf.format(getDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//row.add(new JsonPrimitive(util.convertDateFormat(l.getDate())));
				
				if(l[7]!=null && l[7].toString().equals("1")){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("-"));
				}
				
				if(l[8]!=null && l[9]!=null){
					row.add(new JsonPrimitive(l[8].toString()+"-"+l[9].toString()));
				}else{
					row.add(new JsonPrimitive("-"));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			//log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward displayLeaveRosters(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		RosterDetailedTbl bean           =	  	new RosterDetailedTbl();		
		String rosterId  				 = 		request.getParameter("rosterId");
		ArrayList daysList 				 = 	    new ArrayList();
		bean							 =		dao.getRosterDetails(rosterId);	
		daysList.add(bean);
		
		request.setAttribute("roster",bean);
		request.setAttribute("daysList",daysList);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");		
	}
	
	public ActionForward updateLeaveRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			
			RsnCancelSchDocTbl	canRsn			=	null;
			SimpleDateFormat dtFormatter		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");	
			boolean updateFlag					=	false;
			String fromHour	= "",toHour = "";
			String fromMin = "",toMin = "";
			
			String rosterId						=	request.getParameter("rosterHeaderId");
			RosterDetailedTbl bean				=  	dao.getRosterDetails(rosterId);
			if(bean.getFullLeave()!=null && bean.getFullLeave().equals("1")){//Update full Leave
				if(request.getParameter("fullLeave")!=null && request.getParameter("fullLeave").equalsIgnoreCase("on")){
					bean.setFullLeave("1");
				}else{
					bean.setFullLeave("0");
				}
				updateFlag	=	util.update(bean);
				if(updateFlag){
					request.setAttribute("status", "Leave Updated Successfully");
				}else{
					request.setAttribute("status", "Failure to Update Leave");
				}
			}else{//Update Partial Slots
				if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equalsIgnoreCase("")) {
					 fromHour 					= 	request.getParameter("fromHour");
				} 
				if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equalsIgnoreCase("")) {
					fromMin 					=	request.getParameter("fromMin");
				} else {
					fromMin 					=	"00";
				}
				if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equalsIgnoreCase("")) {
					toHour 						=	request.getParameter("toHour");
				}
				if (request.getParameter("toMin") != null && !request.getParameter("toMin").equalsIgnoreCase("")) {
					toMin 						=	request.getParameter("toMin");
				} else {
					toMin 						=	"00";
				}
				String leaveFrmTime	=	fromHour+":"+fromMin;
				String leaveToTime	=	toHour+":"+toMin;
				ArrayList schList	=	dao.scheduleTimeDetails(bean.getDate(), bean.getDate(), bean.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(),leaveFrmTime,leaveToTime);
				if(schList.size()>0){//Patients Are Scheduled
					bean.setPlFromTime(leaveFrmTime);
					bean.setPlToTime(leaveToTime);
					request.setAttribute("status", "Patients Are Scheduled on These Time Slots. Kindly Reschedule Them.");
					request.setAttribute("roster", bean);
					request.setAttribute("buttonText","update");
					return mapping.findForward("failure");
				}else{
					int i=Integer.parseInt(bean.getRosterHeaderTbl().getMaxPatients().toString());
					ArrayList slot	=	new ArrayList();
					
					SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
					
					String frTime = sdf.format(bean.getFromTime());
					String tTime = sdf.format(bean.getToTime());
					String recfromdate=formatter.format(bean.getDate())+" "+frTime;
				 	String rectodate=formatter.format(bean.getDate())+" "+tTime; 
				 	Date fromDateTime=dtFormatter.parse(recfromdate);
				 	Date toDateTime=dtFormatter.parse(rectodate);
				 	
				 	slot.add(sdf.format(fromDateTime));
			 		while(fromDateTime.before(toDateTime)){
			 			Calendar cal=Calendar.getInstance();
			 			cal.setTime(fromDateTime);
			 			cal.add(cal.MINUTE, i);
			 			fromDateTime=cal.getTime();
			 			if(fromDateTime.before(toDateTime) || fromDateTime.equals(toDateTime))
			 				slot.add(sdf.format(fromDateTime));
			 		}
			 		
			 		leaveFrmTime	=	sdf.format(sdf.parse(leaveFrmTime));
			 		leaveToTime		=	sdf.format(sdf.parse(leaveToTime));
					if(slot.contains(leaveFrmTime) && slot.contains(leaveToTime) ){//Acc to Time slots
						bean.setPlFromTime(leaveFrmTime);
						bean.setPlToTime(leaveToTime);
						if(request.getParameter("blckReason")!=null && !request.getParameter("blckReason").equals("")){
							canRsn	=	new RsnCancelSchDocTbl();
							canRsn.setRsnCancelSchDocId(Integer.parseInt(request.getParameter("blckReason")));
							bean.setRsnCancelSchDocTbl(canRsn);
						}else {
							bean.setRsnCancelSchDocTbl(null);  
						}
						updateFlag	=	util.update(bean);
						if(updateFlag){
							request.setAttribute("status", "Blocked Slots Updated Successfully");
						}else{
							request.setAttribute("status", "Failure to Update Blocked Slots");
						}
						
					}else{
						String propFrmTime	=	"";
						String propEndTime	=	"";
						for(int j = 0; j < slot.size(); j++){
							if(sdf.parse(slot.get(j).toString()).before(sdf.parse(leaveFrmTime)) || sdf.parse(slot.get(j).toString()).equals(sdf.parse(leaveFrmTime))){
								propFrmTime	=	slot.get(j).toString();
							}else{
								break;
							}
						}
						int k	=	0;
						for(k = 0; k < slot.size(); k++){
							if(sdf.parse(slot.get(k).toString()).after(sdf.parse(leaveToTime)) || sdf.parse(slot.get(k).toString()).equals(sdf.parse(leaveToTime))){
								break;
							}
						}if(k>0){
							propEndTime	=	slot.get(k).toString();	
						}
						request.setAttribute("status", "Select Proper Time Slots as "+propFrmTime+" to "+propEndTime);
						request.setAttribute("roster", bean);
						request.setAttribute("buttonText","update");
						return mapping.findForward("failure");
					}
				}
			}//End of Main Else
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			//log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward cancelRoster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				RosterDetailedTbl bean				=  	new RosterDetailedTbl();
				MasterDepartmentTbl masterBean 		=  	null;
				RosterHeaderTbl beanheader			=	new RosterHeaderTbl();
				EmpDetailsTbl empBean      			=   null;
				MasterEmpTypeTbl empTypeBean  		=   null;
				SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");		
				SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm");
				Date frmDate						=	null;
				Date toDate							=	null;
				String fromMin 						=	"";
				String toMin 						=   "";
				String fromHour                     =   "";
				String toHour                       =   ""; 
				Date frmTime						=	null;
				Date toTime						    =	null;
				
				boolean deleteFlag					=	false;
				
				if(request.getParameter("resourceType")!=null && !request.getParameter("resourceType").equals("")){
					empTypeBean	=	new MasterEmpTypeTbl();
					empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
				}
				if(request.getParameter("resource")!=null && !request.getParameter("resource").equals("")){
					empBean	=	new EmpDetailsTbl();
					empBean.setEmployeeId(Long.parseLong(request.getParameter("resource")));
					if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						masterBean	=	new MasterDepartmentTbl();
						masterBean.setDeptId(Integer.parseInt(request.getParameter("department")));
						empBean.setMasterDepartmentTblByDeptId(masterBean);
					}
					empBean.setMasterEmpTypeTbl(empTypeBean);
					beanheader.setEmpDetailsTbl(empBean);
				}
				if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
					frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				}
				if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
					beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
					toDate	=	formatter.parse(request.getParameter("toDate"));
				}
				if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
					frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				}
				if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
				beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
					toDate	=	formatter.parse(request.getParameter("toDate"));
				}

				if(request.getParameter("fromDate1")!= null && !request.getParameter("fromDate1").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate1")));
					frmDate	=	formatter.parse(request.getParameter("fromDate1"));    
				}
				if(request.getParameter("fromDate1")!= null && !request.getParameter("fromDate1").equalsIgnoreCase("")) {
					beanheader.setToDate(formatter.parse(request.getParameter("fromDate1")));
					toDate	=	formatter.parse(request.getParameter("fromDate1"));
				}
				/*if(request.getParameter("fromDate1")!= null && !request.getParameter("fromDate1").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate1")));
					frmDate	=	formatter.parse(request.getParameter("fromDate1"));    
				}
				if(request.getParameter("toDate1")!= null && !request.getParameter("toDate1").equalsIgnoreCase("")) {
					beanheader.setToDate(formatter.parse(request.getParameter("toDate1")));
					toDate	=	formatter.parse(request.getParameter("toDate1"));
				}*/
				if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equalsIgnoreCase("")) {
					 fromHour 					= 	request.getParameter("fromHour");
				} /*if (request.getParameter("fromMin") != null && !request.getParameter("fromMin").equalsIgnoreCase("")) {
					fromMin 					=	request.getParameter("fromMin");
				} else {
					fromMin 					=	"0";
				} if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equalsIgnoreCase("")) {
					toHour 						=	request.getParameter("toHour");
				} if (request.getParameter("toMin") != null && !request.getParameter("toHour").equalsIgnoreCase("")) {
					toMin 						=	request.getParameter("toMin");
				} else {
					toMin 						=	"0";
				}	*/
				String[] timeArry;
				String frmHrMin = "";
				String toHrMin  = "";
				if(fromHour!=null && !fromHour.equals("")) {
					timeArry = fromHour.split("-");
					frmHrMin = timeArry[0];
					toHrMin  = timeArry[1];
				}
				
				/*if(!fromHour.equals("")){
					frmHrMin = fromHour+":"+fromMin;
				}
				
				if(!toHour.equals("")){
					toHrMin = toHour+":"+toMin;
				}*/
				
				bean.setRosterHeaderTbl(beanheader);
				ArrayList list	=	dao.scheduleTimeDetails(frmDate, toDate, empBean.getEmployeeId(),frmHrMin,toHrMin);
				if(list!=null && list.size()>0){//Patients are Scheduled
					Iterator it						=	list.iterator();
					ShedulingDetailsTbl	schBean		=	null;	
					String schDates					=	"";
					while(it.hasNext()){
						schBean						=	(ShedulingDetailsTbl)it.next();
						if(schDates!=null && !schDates.equals("")){
							schDates				=	schDates+ ", "+formatter.format(schBean.getShedulingDate());
						}else{
							schDates				=	formatter.format(schBean.getShedulingDate());
						}
					}
					request.setAttribute("status", "Patients are Scheduled for "+schDates);
					request.setAttribute("formBean", bean);
					return mapping.findForward("failure");
				}else{
					if(!frmHrMin.equals("")&& !toHrMin.equals("")) {
						ArrayList<Object> rosterlist	=	dao.getRosterDetailsList(frmDate, toDate, empBean.getEmployeeId());
						if(rosterlist!=null && rosterlist.size()>0){
							Iterator it			       = rosterlist.iterator();
							Date convertedFromTime 	   = sdf1.parse(frmHrMin);
							Date convertedToTime 	   = sdf1.parse(toHrMin);
							Date rosterFromTime	       =	null;
							Date rosterToTime		   =	null;
							String finalrosterFromTime = "";
							String finalrosterToTime   = "";
							Date fmRosterTime 		   = null;
							Date toRosterTime 		   = null;
							String rosterId		=	"";
							boolean flag = true;
							while(it.hasNext()){
								Object[] rosterBean = (Object[])it.next();
								if(rosterBean[0]!=null) {
									rosterFromTime = (Date)rosterBean[0];
									finalrosterFromTime = sdf1.format(rosterFromTime);
									fmRosterTime  = sdf1.parse(finalrosterFromTime);
								}
								if(rosterBean[1]!=null) {
									rosterToTime  = (Date)rosterBean[1];
									finalrosterToTime = sdf1.format(rosterToTime);
									toRosterTime  = sdf1.parse(finalrosterToTime);
								}
								if(convertedFromTime.compareTo(fmRosterTime)==0 && convertedToTime.compareTo(toRosterTime)==0 ) {
									rosterId		=	rosterBean[2].toString();
								
							    }
								
							}
							deleteFlag			=	dao.deleteRoster(rosterId);
							if(deleteFlag){
								request.setAttribute("status", "Roster cancelled Successfully ");
								return mapping.findForward("success");
							}else{
								request.setAttribute("status", "Roster is not created for the employee in this Slot");
								return mapping.findForward("failure");
							}
							
						}else{
							request.setAttribute("status", "Roster is not created for the employee. ");
							request.setAttribute("formBean", bean);
							return mapping.findForward("failure");
						}
					}else{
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
							
							deleteFlag			=	dao.deleteRoster(rosterId);
							if(deleteFlag){
								request.setAttribute("status", "Roster(s) cancelled Successfully ");
								return mapping.findForward("success");
							}else{
								request.setAttribute("status", "Failure in cancelling Roster(s) ");
								return mapping.findForward("failure");
							}
							
						}else{
							request.setAttribute("status", "Roster is not created for the employee. ");
							request.setAttribute("formBean", bean);
							return mapping.findForward("failure");
						}
					}
					
					
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward mutlipleRosterUpdates(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				RosterDetailedTbl bean				=  	new RosterDetailedTbl();
				MasterDepartmentTbl masterBean 		=  	null;
				RosterHeaderTbl beanheader			=	new RosterHeaderTbl();
				EmpDetailsTbl empBean      			=   null;
				MasterEmpTypeTbl empTypeBean  		=   null;
				SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat timeformatter 	 	= 	new SimpleDateFormat("HH:mm:ss");
				Date frmDate						=	null;
				Date toDate							=	null;
				boolean updateFlag					=	false;
				String fromTime="",toTime="";
				
				String b1FrmHr="",b2FrmHr="",b3FrmHr="";
				String b1FrmMin="",b2FrmMin="",b3FrmMin="";//For recording break Times
				String b1ToHr="",b2ToHr="",b3ToHr="";
				String b1ToMin="",b2ToMin="",b3ToMin="";
				String b1FrmTime="",b2FrmTime="",b3FrmTime="";
				String b1ToTime="",b2ToTime="",b3ToTime="";
				
				if(request.getParameter("resourceType")!=null && !request.getParameter("resourceType").equals("")){
					empTypeBean	=	new MasterEmpTypeTbl();
					empTypeBean.setEmpTypeId(Integer.parseInt(request.getParameter("resourceType")));
				}
				if(request.getParameter("resource")!=null && !request.getParameter("resource").equals("")){
					empBean	=	new EmpDetailsTbl();
					empBean.setEmployeeId(Long.parseLong(request.getParameter("resource")));
					if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						masterBean	=	new MasterDepartmentTbl();
						masterBean.setDeptId(Integer.parseInt(request.getParameter("department")));
						empBean.setMasterDepartmentTblByDeptId(masterBean);
					}
					empBean.setMasterEmpTypeTbl(empTypeBean);
					beanheader.setEmpDetailsTbl(empBean);
				}
				if(request.getParameter("fromDate")!= null && !request.getParameter("fromDate").equalsIgnoreCase("")) {
					beanheader.setFromDate(formatter.parse(request.getParameter("fromDate")));
					frmDate	=	formatter.parse(request.getParameter("fromDate"));    
				}
				if(request.getParameter("toDate")!= null && !request.getParameter("toDate").equalsIgnoreCase("")) {
					beanheader.setToDate(formatter.parse(request.getParameter("toDate")));
					toDate	=	formatter.parse(request.getParameter("toDate"));
				}
				if(request.getParameter("fromHour")!= null && !request.getParameter("fromHour").equalsIgnoreCase("")) {
					if(Integer.parseInt(request.getParameter("fromHour"))<10){
						fromTime		=	"0"+request.getParameter("fromHour");
					}else{
						fromTime		=	request.getParameter("fromHour");
					}
					if(request.getParameter("fromMin")!= null && !request.getParameter("fromMin").equalsIgnoreCase("")) {
						if(Integer.parseInt(request.getParameter("fromMin"))<10){
							fromTime	=	fromTime+":"+"0"+request.getParameter("fromMin")+":00";
						}else{
							fromTime	=	fromTime+":"+request.getParameter("fromMin")+":00";
						}
					}else{
						fromTime		=	fromTime+":"+"00"+":00";
					}
					bean.setFromTime(timeformatter.parse(fromTime));
				}
				
				if(request.getParameter("toHour")!= null && !request.getParameter("toHour").equalsIgnoreCase("")) {
					if(Integer.parseInt(request.getParameter("toHour"))<10){
						toTime			=	"0"+request.getParameter("toHour");
					}else{
						toTime			=	request.getParameter("toHour");
					}
					if(request.getParameter("toMin")!= null && !request.getParameter("toMin").equalsIgnoreCase("")) {
						if(Integer.parseInt(request.getParameter("toMin"))<10){
							toTime		=	toTime+":"+"0"+request.getParameter("toMin")+":00";
						}else{
							toTime		=	toTime+":"+request.getParameter("toMin")+":00";
						}
					}else{
						fromTime		=	toTime+":"+"00"+":00";
					}
					bean.setToTime(timeformatter.parse(toTime));
				}
				
				if(request.getParameter("maxPatients")!= null && !request.getParameter("maxPatients").equalsIgnoreCase("")) {
					bean.setMaxPatients(Integer.parseInt(request.getParameter("maxPatients")));
				}
				bean.setRosterHeaderTbl(beanheader);
				
				//(Break1)
				if(request.getParameter("firstFromHour")!= null && !request.getParameter("firstFromHour").equalsIgnoreCase("")) {
					 b1FrmHr 					= 	request.getParameter("firstFromHour");
				} if (request.getParameter("firstFromMin") != null && !request.getParameter("firstFromMin").equalsIgnoreCase("")) {
					b1FrmMin 					=	request.getParameter("firstFromMin");
				} else {
					b1FrmMin 					=	"0";
				} if(request.getParameter("firstToHour")!= null && !request.getParameter("firstToHour").equalsIgnoreCase("")) {
					b1ToHr 						=	request.getParameter("firstToHour");
				} if (request.getParameter("firstToMin") != null && !request.getParameter("firstToMin").equalsIgnoreCase("")) {
					b1ToMin 					=	request.getParameter("firstToMin");
				} else {
					b1ToMin 					=	"0";
				}
				if(!b1FrmHr.equals("") && !b1FrmMin.equals("") && !b1ToHr.equals("") && !b1ToMin.equals("")){
					b1FrmTime=b1FrmHr.concat(":").concat(b1FrmMin).concat(":").concat("00");
					b1ToTime=b1ToHr.concat(":").concat(b1ToMin).concat(":").concat("00");

					bean.setBreak1FromTime(timeformatter.parse(b1FrmTime));
					bean.setBreak1ToTime(timeformatter.parse(b1ToTime));
				}else{
					bean.setBreak1FromTime(null);
					bean.setBreak1ToTime(null);
				}
				//(Break2)
				if(request.getParameter("secndFromHour")!= null && !request.getParameter("secndFromHour").equalsIgnoreCase("")) {
					 b2FrmHr 					= 	request.getParameter("secndFromHour");
				} if (request.getParameter("secndFromMin") != null && !request.getParameter("secndFromMin").equalsIgnoreCase("")) {
					b2FrmMin 					=	request.getParameter("secndFromMin");
				} else {
					b2FrmMin 					=	"0";
				} if(request.getParameter("secndToHour")!= null && !request.getParameter("secndToHour").equalsIgnoreCase("")) {
					b2ToHr 						=	request.getParameter("secndToHour");
				} if (request.getParameter("secndToMin") != null && request.getParameter("secndToMin")!= "") {
					b2ToMin 					=	request.getParameter("secndToMin");
				} else {
					b2ToMin 					=	"0";
				}
				if(!b2FrmHr.equals("") && !b2FrmMin.equals("") && !b2ToHr.equals("") && !b2ToMin.equals("")){
					b2FrmTime=b2FrmHr.concat(":").concat(b2FrmMin).concat(":").concat("00");
					b2ToTime=b2ToHr.concat(":").concat(b2ToMin).concat(":").concat("00");

					bean.setBreak2FromTime(timeformatter.parse(b2FrmTime));
					bean.setBreak2ToTime(timeformatter.parse(b2ToTime));
				}else{
					bean.setBreak2FromTime(null);
					bean.setBreak2ToTime(null);
				}
				//(Break3)
				if(request.getParameter("thirdFromHour")!= null && !request.getParameter("thirdFromHour").equalsIgnoreCase("")) {
					 b3FrmHr 					= 	request.getParameter("thirdFromHour");
				} if (request.getParameter("thirdFromMin") != null && !request.getParameter("thirdFromMin").equalsIgnoreCase("")) {
					b3FrmMin 					=	request.getParameter("thirdFromMin");
				} else {
					b3FrmMin 					=	"0";
				} if(request.getParameter("thirdToHour")!= null && !request.getParameter("thirdToHour").equalsIgnoreCase("")) {
					b3ToHr 						=	request.getParameter("thirdToHour");
				} if (request.getParameter("thirdToMin") != null && !request.getParameter("thirdToMin").equalsIgnoreCase("")) {
					b3ToMin 					=	request.getParameter("thirdToMin");
				} else {
					b3ToMin 					=	"0";
				}
				if(!b3FrmHr.equals("") && !b3FrmMin.equals("") && !b3ToHr.equals("") && !b3ToMin.equals("")){
					b3FrmTime=b3FrmHr.concat(":").concat(b3FrmMin).concat(":").concat("00");
					b3ToTime=b3ToHr.concat(":").concat(b3ToMin).concat(":").concat("00");

					bean.setBreak3FromTime(timeformatter.parse(b3FrmTime));
					bean.setBreak3ToTime(timeformatter.parse(b3ToTime));
				}else{
					bean.setBreak3FromTime(null);
					bean.setBreak3ToTime(null);
				}
				
				ArrayList list	=	dao.scheduleTimeDetails(frmDate, toDate, empBean.getEmployeeId(),"","");
				if(list!=null && list.size()>0){//Patients are Scheduled
					Iterator it						=	list.iterator();
					ShedulingDetailsTbl	schBean		=	null;	
					String schDates					=	"";
					while(it.hasNext()){
						schBean						=	(ShedulingDetailsTbl)it.next();
						if(schDates!=null && !schDates.equals("")){
							schDates				=	schDates+ ", "+formatter.format(schBean.getShedulingDate());
						}else{
							schDates				=	formatter.format(schBean.getShedulingDate());
						}
					}
					request.setAttribute("status", "Patients are Scheduled on "+schDates);
					request.setAttribute("formBean", bean);
					return mapping.findForward("failure");
				}else{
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