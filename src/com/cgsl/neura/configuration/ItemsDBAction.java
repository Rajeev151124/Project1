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

import com.cgsl.neura.bean.MasterItemTbl;
import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author shravani
 *
 */
public class ItemsDBAction extends DispatchAction {	
	ItemsDAO dao     						=   new ItemsDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(ItemsDBAction.class);
	
	/**
	 * Save set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		MasterItemTbl bean			=  	(MasterItemTbl) form;
	    String setId = request.getParameter("setId");
	    
	    MasterSetTbl masterset = new MasterSetTbl();
	    masterset.setSetId(Long.parseLong(setId));
	    bean.setMasterSetTbl(masterset);
	    bean.setItemCode(bean.getItemCode().toUpperCase());
	    bean.setItemDesc(bean.getItemDesc().toUpperCase());
		TokenProcessor tp			=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				ArrayList<MasterItemTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() == 0) {
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status"," Item Created Successfully ");
					}else {
						request.setAttribute("status","Item Already Exist");
					}
					} else {
					request.setAttribute("status","Item Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * Search set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterItemTbl> list		=	new ArrayList<MasterItemTbl>();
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
			
			for(MasterItemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getItemId()!=null){
					row.add(new JsonPrimitive(l.getItemId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterSetTbl().getSetDesc()!=null && !l.getMasterSetTbl().getSetDesc().equals("")){
					row.add(new JsonPrimitive(l.getMasterSetTbl().getSetDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemDesc()!=null && !l.getItemDesc().equals("")){
					row.add(new JsonPrimitive(l.getItemDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getReferenceNo()!=null){
					row.add(new JsonPrimitive(l.getReferenceNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getQuantity()!=null){
					row.add(new JsonPrimitive(l.getQuantity()));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
		/**
	 * Update set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterItemTbl bean			=  	(MasterItemTbl) form;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		String setId = request.getParameter("setId");
		
		MasterSetTbl masterset = new MasterSetTbl();
		masterset.setSetId(Long.parseLong(setId));
		bean.setMasterSetTbl(masterset);
		 bean.setItemCode(bean.getItemCode().toUpperCase());
		    bean.setItemDesc(bean.getItemDesc().toUpperCase());
		if(tp.isTokenValid(request,true)) {
			
			ArrayList<MasterItemTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				
				boolean saveFlag			=	util.update(bean);
				if(saveFlag) {
					request.setAttribute("status","Material Updated Successfully With  Id: "+bean.getItemId());
					return mapping.findForward("success");
				}
			}else {
				request.setAttribute("status","Material Set Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("resubmit");
		}
	}
	/**
	 * Display set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
		public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String itemId						=	 request.getParameter("itemId");
		if(itemId != null && itemId != "") {
			ArrayList<MasterItemTbl> list	=	dao.display(Integer.parseInt(itemId));
			Iterator<MasterItemTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterItemTbl vo			=	(MasterItemTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	/**
	 * To Reset the set.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
}

	