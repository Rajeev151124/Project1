package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.EquipmentDetailsTbl;
import com.cgsl.neura.bean.MasterAbcIndicatorTbl;
import com.cgsl.neura.bean.MasterActivityAreaTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEquipmentTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class EquipmentAction extends DispatchAction{
	EquipmentDAO 	dao		= 	new EquipmentDAO();
	Utility util	 		= 	Utility.getInstance();
	public ActionForward saveEquipment(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		EquipmentDetailsTbl bean	=(EquipmentDetailsTbl)form;
		MasterEquipmentTypeTbl equiptType= new MasterEquipmentTypeTbl();
		MasterServiceEntityTbl service	= new MasterServiceEntityTbl();
		MasterAbcIndicatorTbl abcIdi	=new MasterAbcIndicatorTbl();
		MasterLocationTbl loc= new MasterLocationTbl();
		MasterUomTbl uom=new MasterUomTbl();
		MasterDepartmentTbl dept= new MasterDepartmentTbl();
		MasterCostCenterTbl cost	=new MasterCostCenterTbl();
		MasterActivityAreaTbl acArea = new MasterActivityAreaTbl();
		HttpSession session			=	request.getSession(false);
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("equipCategory")!=null && !request.getParameter("equipCategory").equals("")){
					equiptType.setEquipmentTypeId(Integer.parseInt(request.getParameter("equipCategory")));
					bean.setMasterEquipmentTypeTbl(equiptType);
				 } if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(service);
				 } if(request.getParameter("abcInd")!=null && !request.getParameter("abcInd").equals("")){
					abcIdi.setAbcIndicatorId(Integer.parseInt(request.getParameter("abcInd")));
					bean.setMasterAbcIndicatorTbl(abcIdi);
				 } if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						loc.setLocationId(Integer.parseInt(request.getParameter("location")));
						bean.setMasterLocationTbl(loc);
				 } if(request.getParameter("unitOfMeas")!=null && !request.getParameter("unitOfMeas").equals("")){
						uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas")));
						bean.setMasterUomTbl(uom);
				 } if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						dept.setDeptId(Integer.parseInt(request.getParameter("department")));
						bean.setMasterDepartmentTbl(dept);
				 } if(request.getParameter("costCentre")!=null && !request.getParameter("costCentre").equals("")){
						cost.setCostCenterId(Integer.parseInt(request.getParameter("costCentre")));
						bean.setMasterCostCenterTbl(cost);
				 } if(request.getParameter("actiArea")!=null && !request.getParameter("actiArea").equals("")){
						acArea.setActivityAreaId(Integer.parseInt(request.getParameter("actiArea")));
						bean.setMasterActivityAreaTbl(acArea);
				 } if(request.getParameter("acquisitionDate1")!=null && !request.getParameter("acquisitionDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("acquisitionDate1"));
						bean.setAcquisitionDate(converteddate);
				 }
				 Boolean check =false;
				 if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						bean.setFromDate(converteddate);
						check=true;
				 } if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						bean.setToDate(converteddate);
						check=true;
				 }
				if(check==true){
					bean.setWarranty((byte) 1);
				}else{
					bean.setWarranty((byte) 0);
				}
			 	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				boolean flag=dao.checkAssetAvailability(bean);
				Date date=new Date();
				int year = Calendar.getInstance().get(Calendar.YEAR);
				Calendar cal = Calendar.getInstance();
		    	cal.getTime();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
				if(flag==false){
					String id = util.getCurrentRunningNumber(1008,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!=""){
						bean.setEquipmentId(id);
						boolean saveflag=util.save(bean);
						if(saveflag){
							util.updateCurrentRunningNumber(1008,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							request.setAttribute("status","Successfully saved with AssetId:-"+id);
						}else{
							request.setAttribute("equipmentBean",bean);
							request.setAttribute("status","Failed to create Asset ");
						}
					}
				}else{
					request.setAttribute("equipmentBean",bean);
					request.setAttribute("exist","exist");
					request.setAttribute("status","Asset already exists with this record");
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
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		EquipmentDetailsTbl bean	=(EquipmentDetailsTbl)form;
		MasterEquipmentTypeTbl equiptType= new MasterEquipmentTypeTbl();
		MasterServiceEntityTbl service	= new MasterServiceEntityTbl();
		MasterAbcIndicatorTbl abcIdi	=new MasterAbcIndicatorTbl();
		MasterLocationTbl loc= new MasterLocationTbl();
		MasterUomTbl uom=new MasterUomTbl();
		MasterDepartmentTbl dept= new MasterDepartmentTbl();
		MasterCostCenterTbl cost	=new MasterCostCenterTbl();
		MasterActivityAreaTbl acArea = new MasterActivityAreaTbl();
		HttpSession session			=	request.getSession(false);
		ArrayList oldList				=	new ArrayList();
		ArrayList newList				=	new ArrayList();
		String documentId				=	bean.getEquipmentId();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("equipmentId")!=null && !request.getParameter("equipmentId").equals("")){
					bean.setEquipmentId(request.getParameter("equipmentId"));
				}if(request.getParameter("equipCategory")!=null && !request.getParameter("equipCategory").equals("")){
					equiptType.setEquipmentTypeId(Integer.parseInt(request.getParameter("equipCategory")));
					bean.setMasterEquipmentTypeTbl(equiptType);
				 } if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(service);
				 } if(request.getParameter("abcInd")!=null && !request.getParameter("abcInd").equals("")){
					abcIdi.setAbcIndicatorId(Integer.parseInt(request.getParameter("abcInd")));
					bean.setMasterAbcIndicatorTbl(abcIdi);
				 } if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
						loc.setLocationId(Integer.parseInt(request.getParameter("location")));
						bean.setMasterLocationTbl(loc);
				 } if(request.getParameter("unitOfMeas")!=null && !request.getParameter("unitOfMeas").equals("")){
						uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas")));
						bean.setMasterUomTbl(uom);
				 } if(request.getParameter("department")!=null && !request.getParameter("department").equals("")){
						dept.setDeptId(Integer.parseInt(request.getParameter("department")));
						bean.setMasterDepartmentTbl(dept);
				 } if(request.getParameter("costCentre")!=null && !request.getParameter("costCentre").equals("")){
						cost.setCostCenterId(Integer.parseInt(request.getParameter("costCentre")));
						bean.setMasterCostCenterTbl(cost);
				 } if(request.getParameter("actiArea")!=null && !request.getParameter("actiArea").equals("")){
						acArea.setActivityAreaId(Integer.parseInt(request.getParameter("actiArea")));
						bean.setMasterActivityAreaTbl(acArea);
				 } if(request.getParameter("acquisitionDate1")!=null && !request.getParameter("acquisitionDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("acquisitionDate1"));
						bean.setAcquisitionDate(converteddate);
				 }
				 Boolean check =false;
				 if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						bean.setFromDate(converteddate);
						check=true;
				 } if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
					 	Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						bean.setToDate(converteddate);
						check=true;
				 }
				 if(check==true){
					 bean.setWarranty((byte) 1);
					}else{
						 bean.setWarranty((byte) 0);
				    }
				 	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
					boolean flag=dao.checkAssetAvailability(bean);			
					Date date=new Date();
					Calendar cal = Calendar.getInstance();
			    	cal.getTime();
			    	bean.setGeneratedDate(date);
			    	bean.setGeneratedTime(cal.getTime());
					if(!flag) {
					    Object[] obj					=	dao.getAssetDetailsAudit(documentId);
					    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(EquipmentDetailsTbl.class);
					    oldList 						= 	util.getValuesByTableName("EquipmentDetailsTbl",obj,hibernateMetadata);		
					    boolean isUpdate       			= 	util.update(bean);
					    if(isUpdate) {
					    	Object[] obj1				=	dao.getAssetDetailsAudit(documentId);
					    	newList 					= 	util.getValuesByTableName("EquipmentDetailsTbl",obj1,hibernateMetadata);
					    	ArrayList updateList		=	new ArrayList();			
							int length					=	0;
							if(oldList.size() >= newList.size()) {
								length					=	oldList.size();
							} if(oldList.size() < newList.size()) {
								length					=	newList.size();
							}
							AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
							for(int j=0;j<length;j++) {
								ArrayList oldtableList	=	(ArrayList)oldList.get(j);
								ArrayList newtableList	=	(ArrayList)newList.get(j);
								for(int k=0;k<newtableList.size();k++) {					
								    audit.setDocumentId(documentId);
									if(session.getAttribute("LoginUser") != null) {
										user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
									}
									audit.setUserProfilesTbl(user);
									long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
									Date resultDate 	= 	new Date(serverTime);
									audit.setGeneratedDate(resultDate);	
									if(oldtableList.get(4).equals(newtableList.get(4))) {						
										if(!oldtableList.get(k).equals(newtableList.get(k))) {							
											String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
											String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";	 
											updateList.add(detailDesc);
										}
									} else {						
										String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
										updateList.add(detailDesc);
									}
								}
							}
							if(updateList.size() > 0) {
								util.updateAudit(audit,updateList,request,"equipment_details_tbl");
							}
							request.setAttribute("status","Asset Updated succesfully with Id : "+bean.getEquipmentId());	
						}
					} else {
				    	request.setAttribute("status","Asset Description Already Exist");
						request.setAttribute("equipmentBean",bean);
						request.setAttribute("buttonText","update");
						return mapping.findForward("failure");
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
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EquipmentDetailsTbl> list	=	new ArrayList<EquipmentDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchAM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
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
			for(EquipmentDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getEquipmentId()));
				if(l.getEquipmentDesc()!=null && !l.getEquipmentDesc().equals("")){
					row.add(new JsonPrimitive(l.getEquipmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterEquipmentTypeTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterEquipmentTypeTbl().getEquipmentTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getManufacturerBy()!=null){
					row.add(new JsonPrimitive(l.getManufacturerBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterActivityAreaTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterActivityAreaTbl().getActivityAreaDesc()));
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
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		EquipmentDetailsTbl dvo				= null;  //	(EquipmentDetailsTbl)form;
		String eqmp_id						=	request.getParameter("equipmentId");
		ArrayList arrayList				    =	util.tableDetails("EquipmentDetailsTbl", "equipmentId",eqmp_id );
		Iterator it							=	arrayList.iterator();
		while(it.hasNext()) {
			dvo								=	(EquipmentDetailsTbl)it.next();
		}
		request.setAttribute("equipmentBean", dvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
}