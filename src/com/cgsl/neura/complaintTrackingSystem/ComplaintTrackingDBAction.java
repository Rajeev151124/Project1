package com.cgsl.neura.complaintTrackingSystem;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.ComplaintRecordingTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class ComplaintTrackingDBAction  extends DispatchAction{
	ComplaintTrackingDAO dao     			=    new ComplaintTrackingDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(ComplaintTrackingDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				boolean saveFlag 					=	false;
				ComplaintRecordingTbl crt              		=	null;
				MasterDepartmentTbl mdt=null;
				MasterDepartmentTbl mdt1=null;
				java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				synchronized (this) {
					mdt =   new MasterDepartmentTbl();
					mdt1=   new MasterDepartmentTbl();
					crt =   new ComplaintRecordingTbl();
					String values[] 				=	request.getParameterValues("toDept");
					String mobileNumber="";
					if(request.getParameter("yes")!=null && !request.getParameter("yes").equalsIgnoreCase("on")){
						
					if(values.length > 0 ) {
					   	for(int i=0;i<values.length;i++) {
					   		mdt1.setDeptId(Integer.parseInt(values[i]));
					   		crt.setToDeptId(mdt1);
					   		
					if(request.getParameter("fromDept") != null && !request.getParameter("fromDept").equals("")) {
							mdt.setDeptId(Integer.parseInt(request.getParameter("fromDept")));
							crt.setFromDeptId(mdt);
						}else{
							mdt.setDeptId(0);
							crt.setFromDeptId(mdt);
						}
					String deptDesc="";
					MasterDepartmentTbl md=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", request.getParameter("fromDept"), 0, 0l);
					if(md!=null){
						 deptDesc=md.getDepartmentDesc();
					}
					MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", values[i], 0, 0l);
					if(md1!=null){
						 mobileNumber=md1.getMobileNumber(); 						 
					}
						String ceId="";
						String serial="";
						if(request.getParameter("ceid")!=null && !request.getParameter("ceid").equals("")){
							ceId=(request.getParameter("ceid"));
						}
						if(request.getParameter("serialNo")!=null && !request.getParameter("serialNo").equals("")){
							serial=(request.getParameter("serialNo"));
						}
						if(values[i].equals("1208")){
					      if(request.getParameter("equipmentName") != null && !request.getParameter("equipmentName").equals("")){
						     if(ceId!=null && !ceId.equals("") && serial!=null && !serial.equals("")){
							String a=request.getParameter("equipmentName");
							String a1=ceId;
							String a2=serial;
							String a3=a+ "-" +(a1)+ "-" +(a2);
							crt.setEquipmentName(a3);
						    }else{
							   crt.setEquipmentName(request.getParameter("equipmentName"));
						  }
					    }else{
						crt.setEquipmentName("");
					    }
				       }else{
				    	   crt.setEquipmentName("");
				       }
						if(request.getParameter("complaintReportedTech") != null && !request.getParameter("complaintReportedTech").equals("")) {
							crt.setComplaintReportedToTechnician(request.getParameter("complaintReportedTech"));
						}else{
							crt.setComplaintReportedToTechnician("");
						}
						String compDesc="";
						compDesc=request.getParameter("complaintDesc");
						String cutCompDescString="";
						if(compDesc.length()>50){
							cutCompDescString = compDesc.substring(0, 50);	
							cutCompDescString=cutCompDescString+"....";
						}else{
							cutCompDescString=compDesc;
						}
					
						if(request.getParameter("complaintDesc") != null && !request.getParameter("complaintDesc").equals("")) {
						crt.setComplaintDesc(request.getParameter("complaintDesc"));
						}else{
							crt.setComplaintDesc("");
						}
						if(request.getParameter("username") != null && !request.getParameter("username").equals("")) {
						crt.setComplaintGivenBy(request.getParameter("username"));
						}else{
							crt.setComplaintGivenBy("");
						}
						if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
						crt.setRemarks(request.getParameter("remarks"));
						}else{
							crt.setRemarks("");
						}
						
						if(request.getParameter("suggestions") != null && !request.getParameter("suggestions").equals("")) {
							crt.setSuggestionsOfVendor(request.getParameter("suggestions"));
						}else{
							crt.setSuggestionsOfVendor("");
						}
						crt.setStatus("Open");
						crt.setComplaintType("1");
						crt.setGeneratedDate(resultdate);
						crt.setComplaintDateTime(resultdate);
					    saveFlag=	util.save(crt);
						if(saveFlag){
							try{
							String 	msg  =   "";
							msg  =   "Complaint : "+" "+cutCompDescString+" "+" with Complaint no. "+" "+crt.getComplaintNo()+" "+" from "+" "+deptDesc+" "+"is registered. Please attend immediately. - BIACHR";
							
							String tempId ="1407159870254513190";
								util.smsMethodWithTemplateId1(mobileNumber, msg, tempId);
							//util.smsMethod(mobileNumber, msg);
							}catch(Exception e){
								e.printStackTrace();
							}
						
					   	}
					   	}
					   	request.setAttribute("status","Complaint Created Successfully");
					}
			     }else{
			    	 if(values.length > 0 ) {
						   	for(int i=0;i<values.length;i++) {
						   		mdt1.setDeptId(Integer.parseInt(values[i]));
						   		crt.setToDeptId(mdt1);
						   		
						if(request.getParameter("fromDept") != null && !request.getParameter("fromDept").equals("")) {
								mdt.setDeptId(Integer.parseInt(request.getParameter("fromDept")));
								crt.setFromDeptId(mdt);
							}else{
								mdt.setDeptId(0);
								crt.setFromDeptId(mdt);
							}
						String deptDesc="";
						MasterDepartmentTbl md=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", request.getParameter("fromDept"), 0, 0l);
						if(md!=null){
							 deptDesc=md.getDepartmentDesc();
						}
						MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", values[i], 0, 0l);
						if(md1!=null){
							 mobileNumber=md1.getMobileNumber();
							 
						}
							String ceId="";
							String serial="";
							if(request.getParameter("ceid")!=null && !request.getParameter("ceid").equals("")){
								ceId=(request.getParameter("ceid"));
							}
							if(request.getParameter("serialNo")!=null && !request.getParameter("serialNo").equals("")){
								serial=(request.getParameter("serialNo"));
							}
							if(values[i].equals("1208")){
						      if(request.getParameter("equipmentName") != null && !request.getParameter("equipmentName").equals("")){
							     if(ceId!=null && !ceId.equals("") && serial!=null && !serial.equals("")){
								String a=request.getParameter("equipmentName");
								String a1=ceId;
								String a2=serial;
								String a3=a+ "-" +(a1)+ "-" +(a2);
								crt.setEquipmentName(a3);
							    }else{
								   crt.setEquipmentName(request.getParameter("equipmentName"));
							  }
						    }else{
							crt.setEquipmentName("");
						    }
					       }else{
					    	   crt.setEquipmentName("");
					       }
							if(request.getParameter("complaintReportedTech") != null && !request.getParameter("complaintReportedTech").equals("")) {
								crt.setComplaintReportedToTechnician(request.getParameter("complaintReportedTech"));
							}else{
								crt.setComplaintReportedToTechnician("");
							}
							String compDesc="";
							compDesc=request.getParameter("complaintDesc");
							String cutCompDescString="";
							if(compDesc.length()>50){
								cutCompDescString = compDesc.substring(0, 50);	
								cutCompDescString=cutCompDescString+"....";
							}else{
								cutCompDescString=compDesc;
							}
						
							if(request.getParameter("complaintDesc") != null && !request.getParameter("complaintDesc").equals("")) {
							crt.setComplaintDesc(request.getParameter("complaintDesc"));
							}else{
								crt.setComplaintDesc("");
							}
							if(request.getParameter("username") != null && !request.getParameter("username").equals("")) {
							crt.setComplaintGivenBy(request.getParameter("username"));
							}else{
								crt.setComplaintGivenBy("");
							}
							if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
							crt.setRemarks(request.getParameter("remarks"));
							}else{
								crt.setRemarks("");
							}
							
							if(request.getParameter("suggestions") != null && !request.getParameter("suggestions").equals("")) {
								crt.setSuggestionsOfVendor(request.getParameter("suggestions"));
							}else{
								crt.setSuggestionsOfVendor("");
							}
							crt.setStatus("Close");
							crt.setComplaintType("0");
							crt.setGeneratedDate(resultdate);
							crt.setComplaintDateTime(resultdate);
							crt.setResolvedDateTime(resultdate);
							crt.setTatDiff("0");
							crt.setCloseBy(genBy);
						    saveFlag=	util.save(crt);
							if(saveFlag){
								try{
								String 	msg  =   "";
								msg  =   "Complaint : "+" "+cutCompDescString+" "+" with Complaint no. "+" "+crt.getComplaintNo()+" "+" from "+" "+deptDesc+" "+"is registered. Please attend immediately. - BIACHR";
								
								String tempId ="1407159870254513190";
								util.smsMethodWithTemplateId1(mobileNumber, msg, tempId);
								//util.smsMethod(mobileNumber, msg);
								}catch(Exception e){
									e.printStackTrace();
								}
							
						   	}
						   	}
						   	request.setAttribute("status","Complaint Created Successfully");
						}
				     }
			     }
				
			}
			else{
				//request.setAttribute("status","resubmit");
				//return mapping.findForward("reSubmit");
				return mapping.findForward("success");   //If we refresh the page using F5 page is redirecting to login screen - sohaib
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward searchComplaintRecordingDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchComplaintRecordingDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		String fromDept="";
		if(request.getParameter("fromDept")!=null && !request.getParameter("fromDept").equals("")){
			fromDept = request.getParameter("fromDept");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchComplaintRecordingDetails(fromDate, toDate,fromDept, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					//row.add(new JsonPrimitive(ed[8].toString()));   //sohaib
					row.add(new JsonPrimitive(sdf.format(ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(""));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(""));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	@SuppressWarnings("unchecked")
	public ActionForward searchComplaintDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchComplaintDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		String toDept="";
		if(request.getParameter("toDept")!=null && !request.getParameter("toDept").equals("")){
			toDept = request.getParameter("toDept");
		}
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer deptID 				=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		Integer roleId 				=	user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId();
		if(roleId!=1332){
		EntityWithPageCount ep	=	dao.searchComplaintDetails(fromDate, toDate,toDept,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),deptID);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}

				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				if(ed.length>8 && ed[8]!=null){
					//row.add(new JsonPrimitive(ed[8].toString()));
					row.add(new JsonPrimitive(sdf.format(ed[8])));  //sohaib
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}else{
		EntityWithPageCount ep	=	dao.searchComplaintRoleDetails(fromDate, toDate,toDept,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),deptID);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}

				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	
	}
}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		ComplaintRecordingTbl gvo              		=	(ComplaintRecordingTbl)form;
		gvo										=	dao.getComplaintDetails(gvo);		
		request.setAttribute("groupbean", gvo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	public ActionForward updateComplaintDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: updateComplaintDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		
		try{
				HttpSession session							=	request.getSession(false);
				long serverTime 							=	System.currentTimeMillis(); 
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				boolean flag= false;
				SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String currentDate					=	sdf1.format(resultdate);
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				synchronized (this) {
					ComplaintRecordingTbl bean	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",(request.getParameter("complaintNo")),"",""); 
					if(bean.getComplaintNo()!=null){
							if(request.getParameter("complaintDesc")!=null && !request.getParameter("complaintDesc").equals("")){
							bean.setComplaintDesc(request.getParameter("complaintDesc"));
						    }else{
						    	bean.setComplaintDesc("");
						    }
							if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
								bean.setRemarks(request.getParameter("remarks"));
							}else{
								bean.setRemarks("");
							}
							if(request.getParameter("suggestions")!=null && !request.getParameter("suggestions").equals("")){
								bean.setSuggestionsOfVendor(request.getParameter("suggestions"));
							}else{
								bean.setSuggestionsOfVendor("");
							}
							if(request.getParameter("complaintReportedTech")!=null && !request.getParameter("complaintReportedTech").equals("")){
								bean.setComplaintReportedToTechnician(request.getParameter("complaintReportedTech"));
							}else{
								bean.setComplaintReportedToTechnician("");
							}
							bean.setUpdatedBy(genBy);
							bean.setUpdateDateTime(sdf1.parse(currentDate));
					}
					flag	=util.update(bean);
				
		}
				if(flag){
					request.setAttribute("status", "Complaint Details updated successfully");
				}else{
					request.setAttribute("status", "failed to update");
				}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success1");
	}
	public ActionForward complaintCancel(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: complaintCancel :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String CancelReason	=	request.getParameter("CancelReason");
			ComplaintRecordingTbl eps	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",(request.getParameter("complaintId")),"",""); 
			if(eps!=null){
			eps.setCancelledRemarks(CancelReason);
			eps.setStatus("Cancel");
			eps.setCancelledBy(genBy);
			eps.setCancelledDate(resultdate);
			eps.setComplaintCancelDate(resultdate);
			flag=	util.update(eps);
			}
			
			if(flag){
				response.getWriter().print("Complaint Cancelled succesfully");
			}else{
				response.getWriter().print("Failed to Cancel Complaint");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward statusRemarks(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: complaintCancel :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String statusremarks	=	request.getParameter("statusremarks");
			ComplaintRecordingTbl eps	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",(request.getParameter("complaintId")),"",""); 
			if(eps!=null){
			eps.setStatusRemarks(statusremarks);
			flag=	util.update(eps);
			}
			
			if(flag){
				response.getWriter().print("Remarks Saved succesfully");
			}else{
				response.getWriter().print("Failed to Save Remarks");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward getStatusDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			log.info("-----: getStatusDetails :-----");
			boolean flag=false;
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String resolveDate=sdf.format(resultdate);
			Date resolvedDateTime=sdf.parse(resolveDate);
			String action = "";
			Date comDt=null;
			if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
				action = request.getParameter("value");
			}
			String complaintId="";
			if(request.getParameter("complaintId")!=null && !request.getParameter("complaintId").equals("")){
				 complaintId	=	(request.getParameter("complaintId"));
			}
			
			ComplaintRecordingTbl eps	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",complaintId,"",""); 
			if(eps!=null){
				 comDt=eps.getComplaintDateTime();
			}
			if(eps!=null && action.equalsIgnoreCase("InProcess")){
			       eps.setStatus("In Process");
			       eps.setInprocessBy(genBy);
			       flag=	util.update(eps);
			}else if(eps!=null && action.equalsIgnoreCase("Pending")){
				    eps.setStatus("Pending");
				    eps.setPendingBy(genBy);
				    eps.setPendingDate(resultdate);
				    eps.setPendingFlag("P");
				    flag=	util.update(eps);
			}else if(eps!=null &&  action.equalsIgnoreCase("Close")){
				eps.setStatus("Close");
				eps.setCloseBy(genBy);
				eps.setResolvedDateTime(resolvedDateTime);
				long diff = resolvedDateTime.getTime() - comDt.getTime(); 
				long daysBetween = (diff / (1000 * 60 * 60 * 24));
				long diffHours = diff / (60 * 60 * 1000) % 24;
				long diffMinutes = diff / (60 * 1000) % 60;
				String db=String.valueOf(daysBetween);
				String dh=String.valueOf(diffHours);
				String dm=String.valueOf(diffMinutes);
				String a=db.concat("days");
				String s=dh.concat("hrs");
				String s1=dm.concat("mins");
				String s2=a.concat(s).concat(s1);
				eps.setTatDiff(s2);
			    flag=	util.update(eps);
			}
			else if(eps!=null &&  action.equalsIgnoreCase("PendingWithVendor")){
				eps.setStatus("Pending With Vendor");
				eps.setPendingWithVendorBy(genBy);
				eps.setPendingVendorDate(resultdate);
				 eps.setPendingVendorFlag("P");
			    flag=	util.update(eps);
			}
			if(flag){
				response.getWriter().print("Complaint Status Changed succesfully");
			}else{
				response.getWriter().print("Failed to Change Complaint Status");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	public ActionForward transferToOtherDept(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: transferToOtherDept Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				boolean flag=false;
			
				java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				synchronized (this) {
					 Integer toDept=0;
					 MasterDepartmentTbl mdt1=new MasterDepartmentTbl();
					ComplaintRecordingTbl eps	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",(request.getParameter("complaintNo")),"",""); 
					if(eps!=null){
						if(request.getParameter("toDept")!=null && !request.getParameter("toDept").equals("")){
							toDept = Integer.parseInt(request.getParameter("toDept"));
					        mdt1.setDeptId(toDept);
					   		eps.setToDeptId(mdt1);
						}
						String ceId="";
						String serial="";
						if(request.getParameter("ceid")!=null && !request.getParameter("ceid").equals("")){
							ceId=(request.getParameter("ceid"));
						}
						if(request.getParameter("serialNo")!=null && !request.getParameter("serialNo").equals("")){
							serial=(request.getParameter("serialNo"));
						}
						if(request.getParameter("toDept")!=null && request.getParameter("toDept").equals("1208")){
							 if(request.getParameter("equipmentName") != null && !request.getParameter("equipmentName").equals("")){
							     if(ceId!=null && !ceId.equals("") && serial!=null && !serial.equals("")){
								String a=request.getParameter("equipmentName");
								String a1=ceId;
								String a2=serial;
								String a3=a+ "-" +(a1)+ "-" +(a2);
								eps.setEquipmentName(a3);
							    }else{
							    	eps.setEquipmentName(request.getParameter("equipmentName"));
							  }
						    }else{
						    	eps.setEquipmentName("");
						    }
					       }else{
					    	   eps.setEquipmentName("");
					       }
						if(request.getParameter("transferRemarks")!=null && !request.getParameter("transferRemarks").equals("")){
							String transferRemarks=(request.getParameter("transferRemarks"));
							eps.setTransferRemarks(transferRemarks);
						}
						if(request.getParameter("username")!=null && !request.getParameter("username").equals("")){
							String transferBy=request.getParameter("username");
							eps.setTransferBy(transferBy);
						}
						eps.setTransferDateTime(resultdate);
					    flag=	util.update(eps);
					
					}
					if(flag){
						request.setAttribute("status","Complaint Transferred To Other Department succesfully");
					}else{
						request.setAttribute("status","Failed to Transfer Complaint To Other Department");
					}
			}
		}
			
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("transfer");
	}
}