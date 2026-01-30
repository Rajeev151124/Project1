package com.cgsl.neura.configuration;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterOtDocFeesTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class OTDoctorFeeDBAction extends DispatchAction{
	Utility util=Utility.getInstance();
	OTDoctorFeeDAO dao = new OTDoctorFeeDAO();
	org.apache.log4j.Logger log				=	Logger.getLogger(OTDoctorFeeDBAction.class);
	/**
     * @param Insert values into MasterBedTbl Table .
     * @return None.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean checkAvailFlag=true;
				boolean flag		= false;
				String[] procedures=request.getParameterValues("otProcedureId");
				String materialId="";
				if(procedures!=null && procedures.length>0){
					for(int i=0;i<procedures.length;i++){
						List list=dao.checkAvailability(procedures[i]);
						if(list.size()>0){
							materialId=procedures[i];
							checkAvailFlag=false;
							break;
						}
					}
				}
				MasterOtDocFeesTbl bean		=	null;
				if(checkAvailFlag){
						bean=new MasterOtDocFeesTbl();
						if(request.getParameter("surgeonFeePercentage")!=null && !request.getParameter("surgeonFeePercentage").equalsIgnoreCase("")){
							bean.setSurgeonPer(Double.parseDouble(request.getParameter("surgeonFeePercentage")));
						}
						if(request.getParameter("anaesthetistFeePercentage")!=null && !request.getParameter("anaesthetistFeePercentage").equalsIgnoreCase("")){
							bean.setAnesthetistPer(Double.parseDouble(request.getParameter("anaesthetistFeePercentage")));						
						}
						if(request.getParameter("asstSurgeonFeePercentage")!=null && !request.getParameter("asstSurgeonFeePercentage").equalsIgnoreCase("")){
							bean.setAsstsurgeonPer(Double.parseDouble(request.getParameter("asstSurgeonFeePercentage")));
						}
						
						//Surgeon
						MsMatServiceHeaderSpTbl surg=null;
						if(request.getParameter("surgeonFeeId")!=null && !request.getParameter("surgeonFeeId").equalsIgnoreCase("")){
							surg=new MsMatServiceHeaderSpTbl();
							surg.setMaterialServiceSpId(request.getParameter("surgeonFeeId"));
						}
						bean.setMsMatServiceHeaderSpTblByMaterialSurgeonSpId(surg);
						//Ansthetist
						MsMatServiceHeaderSpTbl anesth=null;
						if(request.getParameter("anaesthetistFeeId")!=null && !request.getParameter("anaesthetistFeeId").equalsIgnoreCase("")){
							anesth=new MsMatServiceHeaderSpTbl();
							anesth.setMaterialServiceSpId(request.getParameter("anaesthetistFeeId"));
						}
						bean.setMsMatServiceHeaderSpTblByMaterialAnesthetistSpId(anesth);
						//Assistant Surgeon
						MsMatServiceHeaderSpTbl astSurg=null;
						if(request.getParameter("asstSurgeonFeeId")!=null && !request.getParameter("asstSurgeonFeeId").equalsIgnoreCase("")){
							astSurg=new MsMatServiceHeaderSpTbl();
							astSurg.setMaterialServiceSpId(request.getParameter("asstSurgeonFeeId"));
						}
						bean.setMsMatServiceHeaderSpTblByMaterialAsstsurgeonSpId(astSurg);
						
						//new changes by akshat
						if(dao.checkAvailabilityForFees()){
							flag=util.save(bean);
						}
						if(procedures!=null){
							for(int i=0;i<procedures.length;i++){
								MsMatServiceHeaderSpTbl proc=null;
								proc=new MsMatServiceHeaderSpTbl();
								proc.setMaterialServiceSpId(procedures[i]);
								bean.setMsMatServiceHeaderSpTblByMaterialProcedureSpId(proc);
							}
						}
						
					if(flag){
						request.setAttribute("status","OT Doctor fee configuration done successfully");
					}else{
						request.setAttribute("status","Configuration already defined");
					}
				}else{
					request.setAttribute("status","Configuration already defined for procedure:-"+materialId);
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
	
	public ActionForward searchOTDoctorFee(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterOtDocFeesTbl> list		=	new ArrayList<MasterOtDocFeesTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOTDoctorFee(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterOtDocFeesTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getOtDocFeesId()));
				if(l.getMsMatServiceHeaderSpTblByMaterialProcedureSpId()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTblByMaterialProcedureSpId().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSurgeonPer()!=null){
					row.add(new JsonPrimitive(l.getSurgeonPer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAnesthetistPer()!=null){
					row.add(new JsonPrimitive(l.getAnesthetistPer()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getAsstsurgeonPer()!=null){
					row.add(new JsonPrimitive(l.getAsstsurgeonPer()));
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
		
		String otDocFeeId					=	 request.getParameter("otDocFeeId");
		if(otDocFeeId != null && otDocFeeId != "") {
			ArrayList<MasterOtDocFeesTbl> list	=	dao.display(otDocFeeId);
			Iterator<MasterOtDocFeesTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterOtDocFeesTbl vo			=	(MasterOtDocFeesTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String otDocFeeId					=	request.getParameter("assignmentId");
		boolean flag						=	false;
		if(otDocFeeId != null && otDocFeeId != "") {
			MasterOtDocFeesTbl bean			=	(MasterOtDocFeesTbl)util.getObject("MasterOtDocFeesTbl", "otDocFeesId", "", Integer.parseInt(otDocFeeId), 0);
			if(request.getParameter("anaesthetistFeePercentage")!=null && !request.getParameter("anaesthetistFeePercentage").equalsIgnoreCase("")){
				bean.setAnesthetistPer(Double.parseDouble(request.getParameter("anaesthetistFeePercentage")));						
			}
			if(request.getParameter("asstSurgeonFeePercentage")!=null && !request.getParameter("asstSurgeonFeePercentage").equalsIgnoreCase("")){
				bean.setAsstsurgeonPer(Double.parseDouble(request.getParameter("asstSurgeonFeePercentage")));
			}
			flag	=	util.update(bean);
			if(flag){
				request.setAttribute("status","OT Doctor fee configuration Updated successfully");
			}else{
				request.setAttribute("status","Failure To Update OT Doctor fee configuration");
			}
		}else{
			request.setAttribute("status","Failure To Update OT Doctor fee configuration");
		}
		return mapping.findForward("success");
	}
	
	
	/**
     * @param Reset values into Group Table .
     * @return None.
     */
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		request.setAttribute("bedbean",null);
		request.setAttribute("list",null);
		return mapping.findForward("success");
	}
	/**
     * To Search MasterBedTbl.
     * @return Action Forward object.
     */
	public ActionForward searchBed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterBedTbl> bedList	 =	new ArrayList<MasterBedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		bedList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse      =	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterBedTbl c : bedList){
				JsonArray row  =  new JsonArray();
				row.add(new JsonPrimitive(c.getBedId()));
				row.add(new JsonPrimitive(c.getBedCode()));
				row.add(new JsonPrimitive(c.getBedName()));
				StringBuffer strBuff = new StringBuffer("");
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterFloorTbl()!=null && c.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()+"-->");
				}
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterNursingStationTbl()!=null && c.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+"-->");
				}
				if(c.getNursingCategoryTbl()!=null && c.getNursingCategoryTbl().getMasterRateTypeTbl()!=null && c.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc()!=null){
					strBuff = strBuff.append(c.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
				}
				if(strBuff != null ){
					row.add(new JsonPrimitive(strBuff.toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out   =	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    }else{
		    	return null;
		    }
		}catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
} 
