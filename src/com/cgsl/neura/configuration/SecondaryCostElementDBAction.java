package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterControlAreaTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCostEltCategoryTbl;
import com.cgsl.neura.bean.MasterSecCostElementTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Dec 28, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings("unchecked")
public class SecondaryCostElementDBAction  extends DispatchAction {
	SecondaryCostElementDAO dao  				= 	new SecondaryCostElementDAO();
	Utility util								= 	Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward saveSecondaryCostElement(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterSecCostElementTbl bean			=	(MasterSecCostElementTbl)form;
				MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
				MasterCostEltCategoryTbl costel			=	new MasterCostEltCategoryTbl();
				MasterControlAreaTbl cont				=	new MasterControlAreaTbl();
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				if(request.getParameter("controlAreaID")!=null && !request.getParameter("controlAreaID").equals("")){
					cont.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
					bean.setMasterControlAreaTbl(cont);
				}
				if(request.getParameter("categoryId")!=null && !request.getParameter("categoryId").equals("")){
					costel.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
					bean.setMasterCostEltCategoryTbl(costel);
				}
				if(request.getParameter("costCenterId")!=null && !request.getParameter("costCenterId").equals("")){
					cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId")));
					bean.setMasterCostCenterTbl(cost);
				}
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					bean.setValidTo(sdf.parse(request.getParameter("toDate")));
				}
				boolean isPCAvail 						= 	dao.checkPCCodeAvailability(bean);
				if(!isPCAvail) {
					boolean insert 		 				= 	util.save(bean);
					if(insert) {
						request.setAttribute("status","Secondary Cost Element created succesfully with Code : "+bean.getSecCostEltCode());
					}else {
						request.setAttribute("status","Failed to Create Secondary Cost Element");
						request.setAttribute("formBean",bean);
					}
				}else {
					request.setAttribute("status","Secondary Cost Element ID Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
	/**
	 * author Anil Kumar.T
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Secondary Cost Element list
	 * @throws Exception
	 */
	public ActionForward searchSecondaryCostElement(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterSecCostElementTbl> list	=	new ArrayList<MasterSecCostElementTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterSecCostElementTbl p : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(p.getSecCostEltId()));
				row.add(new JsonPrimitive(p.getSecCostEltCode()));
				row.add(new JsonPrimitive(p.getSecCostEltDesc()));
				row.add(new JsonPrimitive(p.getMasterControlAreaTbl().getControlAreaDesc()));
				row.add(new JsonPrimitive(p.getMasterCostEltCategoryTbl().getCategoryDesc()));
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
			e.printStackTrace();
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
	 * @return Secondary Cost Element Object
	 * @throws Exception
	 */
	public ActionForward displaySeCostElement(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterSecCostElementTbl bean			=	(MasterSecCostElementTbl)form;
			bean									=	dao.getSeCostElDetails(bean);
			request.setAttribute("formBean", bean);
			request.setAttribute("buttonText",new String("update"));
			return mapping.findForward("display");
		}catch(Exception e){
			e.printStackTrace();
			return mapping.findForward("failure");
		}
		
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateSecondaryCostElement(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterSecCostElementTbl bean			=	(MasterSecCostElementTbl)form;
				MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
				MasterCostEltCategoryTbl costel			=	new MasterCostEltCategoryTbl();
				MasterControlAreaTbl cont				=	new MasterControlAreaTbl();
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				if(request.getParameter("controlAreaID")!=null && !request.getParameter("controlAreaID").equals("")){
					cont.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaID")));
					bean.setMasterControlAreaTbl(cont);
				}
				if(request.getParameter("categoryId")!=null && !request.getParameter("categoryId").equals("")){
					costel.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
					bean.setMasterCostEltCategoryTbl(costel);
				}
				if(request.getParameter("costCenterId")!=null && !request.getParameter("costCenterId").equals("")){
					cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId")));
					bean.setMasterCostCenterTbl(cost);
				}
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					bean.setValidFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					bean.setValidTo(sdf.parse(request.getParameter("toDate")));
				}
				boolean update 		 					= 	util.update(bean);
				if(update) {
					request.setAttribute("status","Secondary Cost Element updated succesfully with Desc : "+bean.getSecCostEltCode());
				}else {
					request.setAttribute("status","Failed to Update Secondary Cost Element");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
}