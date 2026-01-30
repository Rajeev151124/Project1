package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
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

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterCategoryTbl;
import com.cgsl.neura.bean.MasterClinicTypeTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMedicalDisciplineTbl;
import com.cgsl.neura.bean.MasterOpDocConsDetailTbl;
import com.cgsl.neura.bean.MasterRateTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterTpaCorporateTbl;
import com.cgsl.neura.bean.MasterWardOccupancyTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Govindaraju V
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class ServicePackageRateDBAction  extends DispatchAction{
	ServicePackageRateDAO dao     			=    new ServicePackageRateDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(ServicePackageRateDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	// ADDED BY ANIL KUMAR
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		MsServicePackRateTbl bean		=  	null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				boolean saveFlag 					=	false;
				MsMatServiceHeaderSpTbl msht 		=	null;
				MasterRateTbl mrt					=	null;
				EmpDetailsTbl empt					=	null;
				MasterRateTypeTbl mrtt				=	null;
				MasterWardOccupancyTypeTbl mwot		=	null;
				MasterClinicTypeTbl mctt			=	null;
				MasterTpaCorporateTbl mtct			=	null;
				MasterCategoryTbl mcat				=	null;
				MasterDepartmentTbl mdept			=	null;
				MsCustomerSpTbl mcust				=	null;
				MasterMedicalDisciplineTbl med      =   null;
				MasterOpDocConsDetailTbl masterOpDocConsDetailTbl=null;
				UserProfilesTbl user=null;
				String genBy="";
				Date date=null;
				date				=	new Date();
				HttpSession userSession	=	request.getSession(false);
				user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
                genBy				=	user.getUserName()+"-";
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
				synchronized (this) {
					for(int i=1;i<=totRows;i++) {
						bean	=	new 	MsServicePackRateTbl();
						if(request.getParameter("materialServiceSpId") != null && !request.getParameter("materialServiceSpId").equals("")) {
							msht 			=	new MsMatServiceHeaderSpTbl();
							msht.setMaterialServiceSpId(request.getParameter("materialServiceSpId"));
							bean.setMsMatServiceHeaderSpTbl(msht);
						}
						if(request.getParameter("alias") != null && !request.getParameter("alias").equals("")) {
							bean.setServicePackageAlias(request.getParameter("alias"));
						}
						if(request.getParameter("serviceCode") != null && !request.getParameter("serviceCode").equals("")) {
							bean.setServiceCode(request.getParameter("serviceCode"));
						}else{
							bean.setServiceCode(null);
						}
						if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("rateId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("payerId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("tpaCorporateId") != null && !request.getParameter("tpaCorporateId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("tpaCorporateId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("doctorId") != null && !request.getParameter("doctorId").equals("") && !request.getParameter("doctorId").equals("Select")) {
							empt	=	new EmpDetailsTbl();
							empt.setEmployeeId((long)(Integer.parseInt(request.getParameter("doctorId"))));
							bean.setEmpDetailsTbl(empt);
						}
						if(request.getParameter("medicalDiscipline") != null && !request.getParameter("medicalDiscipline").equals("")) {
							med	=	new MasterMedicalDisciplineTbl();
							med.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline")));
							bean.setMedicalDisciplineId(med);
						}
						
						if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("") && !request.getParameter("deptId").equals("Select")) {
							mdept	=	new MasterDepartmentTbl();
							mdept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
							bean.setMasterDepartmentTbl(mdept);
						}
						if(request.getParameter("rateTypeId"+i) != null && !request.getParameter("rateTypeId"+i).equals("")) {
							mrtt			=	new MasterRateTypeTbl();
							mrtt.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId"+i)));
							bean.setMasterRateTypeTbl(mrtt);
						}
						if(request.getParameter("charge"+i) != null && !request.getParameter("charge"+i).equals("")) {
							bean.setCharge(Double.parseDouble(request.getParameter("charge"+i)));
						}
						
						if(request.getParameter("fromDate"+i) != null && !request.getParameter("fromDate"+i).equals("")) {
							bean.setValidFrom(formatter.parse(request.getParameter("fromDate"+i)));
						}
						if(request.getParameter("toDate"+i) != null && !request.getParameter("toDate"+i).equals("")) {
							bean.setValidTo(formatter.parse(request.getParameter("toDate"+i)));
						}
						
						if(request.getParameter("roomCharges"+i) != null && !request.getParameter("roomCharges"+i).equals("")) {
							bean.setRoomCharges(Double.parseDouble(request.getParameter("roomCharges"+i)));
						}
						if(request.getParameter("nurCare"+i) != null && !request.getParameter("nurCare"+i).equals("")) {
							bean.setNursingCare(Double.parseDouble(request.getParameter("nurCare"+i)));
						}
						if(request.getParameter("medSupport"+i) != null && !request.getParameter("medSupport"+i).equals("")) {
							bean.setMedicalSupportFacility(Double.parseDouble(request.getParameter("medSupport"+i)));
						}
						if(request.getParameter("additionalNurCare"+i) != null && !request.getParameter("additionalNurCare"+i).equals("")) {
							bean.setAddnlNursingCare(Double.parseDouble(request.getParameter("additionalNurCare"+i)));
						}
						if(request.getParameter("addtionalMedSupport"+i) != null && !request.getParameter("addtionalMedSupport"+i).equals("")) {
							bean.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("addtionalMedSupport"+i)));
						}
						if(request.getParameter("luxuryTaxPer"+i) != null && !request.getParameter("luxuryTaxPer"+i).equals("")) {
							bean.setLuxuryTaxPercentage(Double.parseDouble(request.getParameter("luxuryTaxPer"+i)));
						}
						//Aravind Adding start
						if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")&& mrtt.getRateTypeId()==1013){// && mrtt.getRateTypeId()==1027
							masterOpDocConsDetailTbl= new MasterOpDocConsDetailTbl();
							if(request.getParameter("flow_up_visit_amount") != null && !request.getParameter("flow_up_visit_amount").equals("")) {
								masterOpDocConsDetailTbl.setDiscount(Integer.parseInt(request.getParameter("flow_up_visit_amount")));
							}
							if(request.getParameter("flow_up_visit_validity") != null && !request.getParameter("flow_up_visit_validity").equals("")) {
								masterOpDocConsDetailTbl.setValidityLimit(Integer.parseInt(request.getParameter("flow_up_visit_validity")));
							}
							if(request.getParameter("flow_up_visit_count") != null && !request.getParameter("flow_up_visit_count").equals("")) {
								masterOpDocConsDetailTbl.setNoOfConsultationLinit(Integer.parseInt(request.getParameter("flow_up_visit_count")));
							}
							if(bean.getMsCustomerSpTbl().getCustomerSpCode() != null){
								masterOpDocConsDetailTbl.setMsCustomerSpTbl(bean.getMsCustomerSpTbl());
							}
							if(bean.getEmpDetailsTbl() != null){
								masterOpDocConsDetailTbl.setEmpDetailsTbl(bean.getEmpDetailsTbl());
							}
							if(genBy!=null && !genBy.equals("")){
								masterOpDocConsDetailTbl.setGeneratedBy(genBy);
							}
							masterOpDocConsDetailTbl.setGeneratedDate(date);
							if(request.getParameter("medicalDiscipline") != null && !request.getParameter("medicalDiscipline").equals("")) {
							masterOpDocConsDetailTbl.setMasterMedicalDisciplineTbl(med);
							}
						}
						//end
						ArrayList<MsServicePackRateTbl> plist=null;
						log.info("***************---"+bean.getValidFrom());
						if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
							plist=dao.checkAvailableServPackDet(bean);
						}else{
							 plist	=  	dao.checkAvailabilityWithMedicalDisciplineOnly(bean);
						}
						
						Iterator it		=	plist.iterator();
						boolean flag 	=	true;
						while (it.hasNext()) {
							MsServicePackRateTbl type 	=	 (MsServicePackRateTbl) it.next();
							if (type.getValidTo()!=null) {
								if(bean.getValidFrom().before(type.getValidTo()) || bean.getValidFrom().equals(type.getValidTo())){
									flag	=	false;
									request.setAttribute("status","Service Package Rate Details Already Exist");
									break;
								}
							}else {
								flag	=	false;
								request.setAttribute("status","Service Package Rate Details Already Exist");
								break;
							}
						}
						if (flag) {
							saveFlag			 =	dao.save(bean);
							if(saveFlag) {  
								if(masterOpDocConsDetailTbl != null){
									dao.save(masterOpDocConsDetailTbl);
								}
								request.setAttribute("status","Service Package Rate Details Created Successfully");
							} else {
								request.setAttribute("status","Failed To Create Service Package Rate Details");
							}
						}
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchDoctorFeeService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MsServicePackRateTbl> list			=	new ArrayList<MsServicePackRateTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDoctorFeeService(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MsServicePackRateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				//row.add(new JsonPrimitive(l.getServicePackRateId()));
				if(l.getMsMatServiceHeaderSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getCustomerSpCode().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTbl()!= null) {
					row.add(new JsonPrimitive(l.getEmpDetailsTbl().getEmployeeId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTbl() != null && l.getEmpDetailsTbl().getFirstName() != null) {
					
					if(l.getEmpDetailsTbl().getLastName() != null && !l.getEmpDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getEmpDetailsTbl().getFirstName()+" "+l.getEmpDetailsTbl().getLastName().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(l.getEmpDetailsTbl().getFirstName().toUpperCase()));
					}
					
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchAllServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<MsServicePackRateTbl> list			=	new ArrayList<MsServicePackRateTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchAllServices(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MsServicePackRateTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				//row.add(new JsonPrimitive(l.getServicePackRateId()));
				if(l.getMsMatServiceHeaderSpTbl() != null && l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null) {
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getCustomerSpCode()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl() != null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null) {
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMedicalDisciplineId() != null && l.getMedicalDisciplineId().getMedicalDisciplineDesc() != null) {
					row.add(new JsonPrimitive(l.getMedicalDisciplineId().getMedicalDisciplineDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMedicalDisciplineId()!= null && l.getMedicalDisciplineId().getMedicalDisciplineId()!=null) {
					row.add(new JsonPrimitive(l.getMedicalDisciplineId().getMedicalDisciplineId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<MsServicePackRateTbl> list	=	new ArrayList<MsServicePackRateTbl>();
			if(request.getParameter("servicePackageRateMatId") != null && !request.getParameter("servicePackageRateMatId").equals("") && request.getParameter("servicePackagePayer") != null && !request.getParameter("servicePackagePayer").equals("") && request.getParameter("employeeId") != null && !request.getParameter("employeeId").equals("")) {
				list	=	(ArrayList<MsServicePackRateTbl>)dao.getServiceRateDetails(request.getParameter("servicePackageRateMatId"), request.getParameter("servicePackagePayer"),Long.parseLong(request.getParameter("employeeId")));
			}else{
				if(request.getParameter("servicePackageRateMatId") != null && !request.getParameter("servicePackageRateMatId").equals("") && request.getParameter("servicePackagePayer") != null && !request.getParameter("servicePackagePayer").equals("")
						&& request.getParameter("mediDisciplineId") != null && !request.getParameter("mediDisciplineId").equals("")) {
					list	=	(ArrayList<MsServicePackRateTbl>)dao.getServiceRateDocDetails(request.getParameter("servicePackageRateMatId"), request.getParameter("servicePackagePayer"),Integer.parseInt(request.getParameter("mediDisciplineId")));
				}else {
					if(request.getParameter("servicePackageRateMatId") != null && !request.getParameter("servicePackageRateMatId").equals("") && request.getParameter("servicePackagePayer") != null && !request.getParameter("servicePackagePayer").equals("")){
						list	=	(ArrayList<MsServicePackRateTbl>)dao.getServiceRateDocDetails(request.getParameter("servicePackageRateMatId"), request.getParameter("servicePackagePayer"),0);
					}
				}
			}
			request.setAttribute("formBeanList", list);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
//	
//	/**
//	 * Update the service package details.
//	 * @param mapping
//	 * @param form
//	 * @param request
//	 * @param response
//	 * @return
//	 * @throws Exception
//	 */
//	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MsServicePackRateTbl bean		=  	null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				boolean updateFlag 					=	false;
				MsMatServiceHeaderSpTbl msht 		=	null;
				EmpDetailsTbl empt					=	null;
				MasterRateTypeTbl mrtt				=	null;
				MasterDepartmentTbl mdept			=	null;
				MsCustomerSpTbl mcust				=	null;
				MasterMedicalDisciplineTbl med      =   null;
				synchronized (this) {
					for(int i=1;i<=totRows;i++) {
						bean	=	new MsServicePackRateTbl();
						if(request.getParameter("servicePackageRateId"+i) != null && !request.getParameter("servicePackageRateId"+i).equals("")) {
							bean.setServicePackRateId(Integer.parseInt(request.getParameter("servicePackageRateId"+i)));
						}
						if(request.getParameter("materialServiceSpId") != null && !request.getParameter("materialServiceSpId").equals("")) {
							msht 			=	new MsMatServiceHeaderSpTbl();
							msht.setMaterialServiceSpId(request.getParameter("materialServiceSpId"));
							bean.setMsMatServiceHeaderSpTbl(msht);
						}
						if(request.getParameter("alias") != null && !request.getParameter("alias").equals("")) {
							bean.setServicePackageAlias(request.getParameter("alias"));
						}else{
							bean.setServicePackageAlias(null);
						}
						if(request.getParameter("serviceCode") != null && !request.getParameter("serviceCode").equals("")) {
							bean.setServiceCode(request.getParameter("serviceCode"));
						}else{
							bean.setServiceCode(null);
						}
						if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("rateId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("payerId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("tpaCorporateId") != null && !request.getParameter("tpaCorporateId").equals("")) {
							mcust	=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("tpaCorporateId"));
							bean.setMsCustomerSpTbl(mcust);
						}
						if(request.getParameter("doctorId") != null && !request.getParameter("doctorId").equals("")) {
							empt	=	new EmpDetailsTbl();
							empt.setEmployeeId((long)(Integer.parseInt(request.getParameter("doctorId"))));
							bean.setEmpDetailsTbl(empt);
						}else{
							bean.setEmpDetailsTbl(null);
						}
						
						if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
							mdept	=	new MasterDepartmentTbl();
							mdept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
							bean.setMasterDepartmentTbl(mdept);
						}else{
							bean.setMasterDepartmentTbl(null);
						}
						if(request.getParameter("rateTypeId"+i) != null && !request.getParameter("rateTypeId"+i).equals("")) {
							mrtt			=	new MasterRateTypeTbl();
							mrtt.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId"+i)));
							bean.setMasterRateTypeTbl(mrtt);
						}else{
							bean.setMasterRateTypeTbl(null);
						}
						if(request.getParameter("charge"+i) != null && !request.getParameter("charge"+i).equals("")) {
							bean.setCharge(Double.parseDouble(request.getParameter("charge"+i)));
						}else{
							bean.setCharge(null);
						}
						
						if(request.getParameter("fromDate"+i) != null && !request.getParameter("fromDate"+i).equals("")) {
							bean.setValidFrom(formatter.parse(request.getParameter("fromDate"+i)));
						}else{
							bean.setValidFrom(null);
						}
						if(request.getParameter("toDate"+i) != null && !request.getParameter("toDate"+i).equals("")) {
							bean.setValidTo(formatter.parse(request.getParameter("toDate"+i)));
						}else{
							bean.setValidTo(null);
						}
						if(request.getParameter("roomCharges"+i) != null && !request.getParameter("roomCharges"+i).equals("")) {
							bean.setRoomCharges(Double.parseDouble(request.getParameter("roomCharges"+i)));
						}else{
							bean.setRoomCharges(null);
						}
						if(request.getParameter("nurCare"+i) != null && !request.getParameter("nurCare"+i).equals("")) {
							bean.setNursingCare(Double.parseDouble(request.getParameter("nurCare"+i)));
						}else{
							bean.setNursingCare(null);
						}
						if(request.getParameter("medSupport"+i) != null && !request.getParameter("medSupport"+i).equals("")) {
							bean.setMedicalSupportFacility(Double.parseDouble(request.getParameter("medSupport"+i)));
						}else{
							bean.setMedicalSupportFacility(null);
						}
						if(request.getParameter("additionalNurCare"+i) != null && !request.getParameter("additionalNurCare"+i).equals("")) {
							bean.setAddnlNursingCare(Double.parseDouble(request.getParameter("additionalNurCare"+i)));
						}else{
							bean.setAddnlNursingCare(null);
						}
						if(request.getParameter("addtionalMedSupport"+i) != null && !request.getParameter("addtionalMedSupport"+i).equals("")) {
							bean.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("addtionalMedSupport"+i)));
						}else{
							bean.setAddnlMedicalSupportFacility(null);
						}
						if(request.getParameter("luxuryTaxPer"+i) != null && !request.getParameter("luxuryTaxPer"+i).equals("")) {
							bean.setLuxuryTaxPercentage(Double.parseDouble(request.getParameter("luxuryTaxPer"+i)));
						}else{
							bean.setLuxuryTaxPercentage(null);
						}
						if(request.getParameter("medicalDiscipline") != null && !request.getParameter("medicalDiscipline").equals("")) {
							med	=	new MasterMedicalDisciplineTbl();
							med.setMedicalDisciplineId(Integer.parseInt(request.getParameter("medicalDiscipline")));
							bean.setMedicalDisciplineId(med);
						}
						if(bean.getServicePackRateId()!=null && !bean.getServicePackRateId().equals("")){

								updateFlag						    =	util.update(bean);
								
								if(updateFlag) {
										
											request.setAttribute("status","Service Package Rate Details Updated Successfully");
								} else {
									request.setAttribute("status","Failed To Update Service Package Rate Details");
								}
						}else {//Save in Updation
							boolean saveFlag	=	false;
							
							ArrayList<MsServicePackRateTbl> plist	=  	dao.checkAvailableServPackDet(bean);
							
							Iterator it		=	plist.iterator();
							boolean flag 	=	true;
							while (it.hasNext()) {
								MsServicePackRateTbl type 	=	 (MsServicePackRateTbl) it.next();
								//  changed by anil kumar. 
								if( type.getValidTo() != null && bean.getValidFrom().before(type.getValidTo()) || bean.getValidFrom().equals(type.getValidTo())){
										flag	=	false;
										request.setAttribute("status","Service Package Rate Details Already Exist");
										break;
									}
							}
							if (flag) {
								saveFlag			 =	dao.save(bean);
								if(saveFlag) {
									request.setAttribute("status","Service Package Rate Details Updated Successfully");
								} else {
									request.setAttribute("status","Failed To Update Service Package Rate Details");
								}
							}
						}
					}//for end
			}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
