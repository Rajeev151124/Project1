package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterBuildingTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
	public class NursingStationCategoryDBAction extends DispatchAction {
		org.apache.log4j.Logger log = Logger.getLogger(NursingStationCategoryDBAction.class);
		NursingStationCategoryDAO nsdao	=	 new NursingStationCategoryDAO();
		Utility util			= 	Utility.getInstance();
		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			try{
				NursingCategoryAssgnTbl bean			=			(NursingCategoryAssgnTbl)form;
				TokenProcessor tp		=	TokenProcessor.getInstance();
				MasterServiceEntityTbl 	ser 	= 	new 	MasterServiceEntityTbl();
				MasterLocationTbl 		loc 	= 	new 	MasterLocationTbl();
				MasterBuildingTbl 		build 	= 	new 	MasterBuildingTbl();
				MasterFloorTbl			floor	= 	new 	MasterFloorTbl();
				MasterNursingStationTbl	nurse	= 	new 	MasterNursingStationTbl();
				MasterRateTypeTbl		rate	=	new 	MasterRateTypeTbl();
				if(request.getParameter("serviceEntityId") != null && !request.getParameter("serviceEntityId").equals("")) {
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("buildingId") != null && !request.getParameter("buildingId").equals("")) {
					build.setBuildingId(Integer.parseInt(request.getParameter("buildingId")));
					bean.setMasterBuildingTbl(build);
				}
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					floor.setFloorId(Integer.parseInt(request.getParameter("floorId")));
					bean.setMasterFloorTbl(floor);
				}
				if(request.getParameter("nursingStationId") != null && !request.getParameter("nursingStationId").equals("")) {
					nurse.setNursingStationId(Integer.parseInt(request.getParameter("nursingStationId")));
					bean.setMasterNursingStationTbl(nurse);
				}
				if(request.getParameter("rateTypeId") != null && !request.getParameter("rateTypeId").equals("")) {
					rate.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
					bean.setMasterRateTypeTbl(rate);
				}
				if(tp.isTokenValid(request,true)) {
					boolean flag								=			nsdao.getSaveValidation(bean);
					if(flag==false){   
						request.setAttribute("status"," This Rate Type already assign to nursing station ");						
					}else{
						util.save(bean);
						request.setAttribute("status","This Rate Type successfully assign to nursing station ");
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

	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<NursingCategoryAssgnTbl> nurseAssignList		=	new ArrayList<NursingCategoryAssgnTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nsdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		nurseAssignList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
				JsonObject jsonResponse		= 	new 	JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				
				for(NursingCategoryAssgnTbl c : nurseAssignList){
					JsonArray row = new JsonArray();
						row.add(new JsonPrimitive(c.getNursingCategoryAssgnId()));
					if(c.getMasterServiceEntityTbl()!=null && c.getMasterServiceEntityTbl().getServiceEntityDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterLocationTbl()!=null && c.getMasterLocationTbl().getLocationDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterLocationTbl().getLocationDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterBuildingTbl()!=null && c.getMasterBuildingTbl().getBuildingDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterBuildingTbl().getBuildingDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterFloorTbl()!=null && c.getMasterFloorTbl().getFloorDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterFloorTbl().getFloorDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterNursingStationTbl()!=null && c.getMasterNursingStationTbl().getNursingStationDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterNursingStationTbl().getNursingStationDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterRateTypeTbl()!=null && c.getMasterRateTypeTbl().getRateTypeDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterRateTypeTbl().getRateTypeDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted())
			    	return mapping.findForward("success");
			    else
			    	return null;
		 } catch (JsonIOException e) {
			 	log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		NursingCategoryAssgnTbl bean			=	(NursingCategoryAssgnTbl)form;
		String nursingCategoryAssgnId							=	request.getParameter("nursingCategoryAssgnId");
		ArrayList arrayList =util.tableDetails("NursingCategoryAssgnTbl", "nursingCategoryAssgnId",nursingCategoryAssgnId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(NursingCategoryAssgnTbl)it.next();
		}
		request.setAttribute("assignNurseToRateBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			NursingCategoryAssgnTbl 	bean		=	(NursingCategoryAssgnTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String nursingCategoryAssgnId           =   request.getParameter("nursingCategoryAssgnId");
				bean.setNursingCategoryAssgnId(Integer.parseInt(nursingCategoryAssgnId));
				MasterServiceEntityTbl 	ser 	= 	new 	MasterServiceEntityTbl();
				MasterLocationTbl 		loc 	= 	new 	MasterLocationTbl();
				MasterBuildingTbl 		build 	= 	new 	MasterBuildingTbl();
				MasterFloorTbl			floor	= 	new 	MasterFloorTbl();
				MasterNursingStationTbl	nurse 	= 	new 	MasterNursingStationTbl();
				MasterRateTypeTbl		rate	=	new 	MasterRateTypeTbl();
				if(request.getParameter("serviceEntityId") != null && !request.getParameter("serviceEntityId").equals("")) {
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("buildingId") != null && !request.getParameter("buildingId").equals("")) {
					build.setBuildingId(Integer.parseInt(request.getParameter("buildingId")));
					bean.setMasterBuildingTbl(build);
				}
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					floor.setFloorId(Integer.parseInt(request.getParameter("floorId")));
					bean.setMasterFloorTbl(floor);
				}
				if(request.getParameter("nursingStationId") != null && !request.getParameter("nursingStationId").equals("")) {
					nurse.setNursingStationId(Integer.parseInt(request.getParameter("nursingStationId")));
					bean.setMasterNursingStationTbl(nurse);
				}
				if(request.getParameter("rateTypeId") != null && !request.getParameter("rateTypeId").equals("")) {
					rate.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
					bean.setMasterRateTypeTbl(rate);
				}
				boolean isUpdate 						=	util.update(bean);
				if(isUpdate) {
					request.setAttribute("status","Rate Type assign To Nursing Station Updated successfully ");
				}else{
					request.setAttribute("status","Failed Rate Type assign To Nursing Station Update ");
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