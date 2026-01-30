package com.cgsl.neura.complaintTrackingSystem;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterComplaintTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class MasterComplaintDBAction  extends DispatchAction{
	MasterComplaintDAO dao     			=    new MasterComplaintDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(MasterComplaintDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag 					=	false;
				MasterComplaintTbl mct=null;
				MasterDepartmentTbl mdt=null;
				
				synchronized (this) {
					mdt =   new MasterDepartmentTbl();   
					mct =   new MasterComplaintTbl();
						if(request.getParameter("equipmentDesc") != null && !request.getParameter("equipmentDesc").equals("")) {
							mct.setEquipmentDesc(request.getParameter("equipmentDesc"));
						}else{
							mct.setEquipmentDesc("");
						}
						if(request.getParameter("equipmentClass") != null && !request.getParameter("equipmentClass").equals("")) {
							mct.setEquipmentClass(request.getParameter("equipmentClass"));
						}else{
							mct.setEquipmentClass("");
						}
						if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
							mdt.setDeptId(Integer.parseInt(request.getParameter("deptId")));
							mct.setDeptId(mdt);
						}else{
							mdt.setDeptId(0);
							mct.setDeptId(mdt);
						}
						if(request.getParameter("manufacturer") != null && !request.getParameter("manufacturer").equals("")) {
							mct.setManufacturer(request.getParameter("manufacturer"));
						}else{
							mct.setManufacturer("");

						}
						if(request.getParameter("location") != null && !request.getParameter("location").equals("")) {
						mct.setLocationId(request.getParameter("location"));
						}else{
							mct.setLocationId("");

						}
						if(request.getParameter("model")!=null && !request.getParameter("model").equals("")){
							mct.setModel(request.getParameter("model"));
						}else{
							mct.setModel("");

						}
						if(request.getParameter("ceid") != null && !request.getParameter("ceid").equals("")) {
						mct.setCeId(request.getParameter("ceid"));
						}else{
							mct.setCeId("");

						}
						if(request.getParameter("serialNo") != null && !request.getParameter("serialNo").equals("")) {
						mct.setSerialNo(request.getParameter("serialNo"));
						}else{
							mct.setSerialNo("");

						}
						if(request.getParameter("status") != null && !request.getParameter("status").equals("")) {
							mct.setStatus(request.getParameter("status"));
						}else{
							mct.setStatus("");

						}	
						if(request.getParameter("yes")!=null && !request.getParameter("yes").equalsIgnoreCase("on")){
							mct.setInsurance("YES");
						}else{
							mct.setInsurance("NO");
						}
						if(request.getParameter("insuranceCost")!=null && !request.getParameter("insuranceCost").equals("")){
							mct.setInsuranceCost(Double.parseDouble(request.getParameter("insuranceCost")));
						}else{
							mct.setInsuranceCost(0.0);
						}
						if(request.getParameter("insuranceCompany")!=null && !request.getParameter("insuranceCompany").equals("")){
							mct.setInsuranceCompany(request.getParameter("insuranceCompany"));
						}else{
							mct.setInsuranceCompany("");
						}
						if(request.getParameter("maintainBy")!=null && !request.getParameter("maintainBy").equals("")){
							mct.setMaintainBy(request.getParameter("maintainBy"));
						}else{
							mct.setMaintainBy("");
						}
						saveFlag			 =	dao.save(mct);
						if(saveFlag) {    
							request.setAttribute("status","Master Equipment Details Saved Successfully");
					     }else{
							request.setAttribute("status","Failed To Save Master Equipment Details");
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
		return mapping.findForward("success");
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward searchEquipmentMasterDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchEquipmentMasterDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEquipmentMasterDetails(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		MasterComplaintTbl gvo              		=	(MasterComplaintTbl)form;
		gvo										=	dao.getEquipmentMasterDetails(gvo);		
		request.setAttribute("groupbean", gvo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	
	public ActionForward updateMasterEquipmentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: updateMasterEquipmentDetails Method :-----"+LoginUserInfo.getUserInfo(request));
		
		try{
				boolean flag= false;
				MasterDepartmentTbl mdt=null;
				synchronized (this) {
					mdt =   new MasterDepartmentTbl();
					MasterComplaintTbl bean	= (MasterComplaintTbl)util.getObjectWithTwoConditions("MasterComplaintTbl", "equipmentId",(request.getParameter("equipmentId")),"",""); 
					if(bean.getEquipmentId()!=null){
							if(request.getParameter("equipmentDesc")!=null && !request.getParameter("equipmentDesc").equals("")){
							bean.setEquipmentDesc(request.getParameter("equipmentDesc"));
						    }else{
						    	bean.setEquipmentDesc("");
						    }
							if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
								mdt.setDeptId(Integer.parseInt(request.getParameter("deptId")));
								bean.setDeptId(mdt);
							 }else{
								 mdt.setDeptId(0);
								 bean.setDeptId(mdt);
							 }
							if(request.getParameter("equipmentClass")!=null && !request.getParameter("equipmentClass").equals("")){
								bean.setEquipmentClass(request.getParameter("equipmentClass"));
							    }else{
							    	bean.setEquipmentClass("");
							    }
							if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
								bean.setStatus(request.getParameter("status"));
							    }else{
							    	bean.setStatus("");
							    }
							if(request.getParameter("manufacturer")!=null && !request.getParameter("manufacturer").equals("")){
								bean.setManufacturer(request.getParameter("manufacturer"));
							    }else{
							    	bean.setManufacturer("");
							    }
							if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
								bean.setLocationId(request.getParameter("location"));
							    }else{
							    	bean.setLocationId("");
							    }
							if(request.getParameter("model")!=null && !request.getParameter("model").equals("")){
								bean.setModel(request.getParameter("model"));
							    }else{
							    	bean.setModel("");
							    }
							if(request.getParameter("ceid")!=null && !request.getParameter("ceid").equals("")){
								bean.setCeId(request.getParameter("ceid"));
							    }else{
							    	bean.setCeId("");
							    }
							if(request.getParameter("serialNo")!=null && !request.getParameter("serialNo").equals("")){
								bean.setSerialNo(request.getParameter("serialNo"));
							    }else{
							    	bean.setSerialNo("");
							    }
							if(request.getParameter("no")!=null && request.getParameter("no").equalsIgnoreCase("on")){
								bean.setInsurance("NO");
							}if(request.getParameter("yes")!=null && request.getParameter("yes").equalsIgnoreCase("on")){
								bean.setInsurance("YES");
							}
							if(request.getParameter("insuranceCost")!=null && !request.getParameter("insuranceCost").equals("")){
								bean.setInsuranceCost(Double.parseDouble(request.getParameter("insuranceCost")));
							}else{
								bean.setInsuranceCost(0.0);
							}
							if(request.getParameter("insuranceCompany")!=null && !request.getParameter("insuranceCompany").equals("")){
								bean.setInsuranceCompany(request.getParameter("insuranceCompany"));
							}else{
								bean.setInsuranceCompany("");
							}
							if(request.getParameter("maintainBy")!=null && !request.getParameter("maintainBy").equals("")){
								bean.setMaintainBy(request.getParameter("maintainBy"));
							}else{
								bean.setMaintainBy("");
							}
					}
					flag	=util.update(bean);
				
		}
				if(flag){
					request.setAttribute("status", "Master Equipment Details updated successfully");
				}else{
					request.setAttribute("status", "failed to update");
				}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}