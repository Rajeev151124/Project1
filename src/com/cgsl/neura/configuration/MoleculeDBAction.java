package com.cgsl.neura.configuration;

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

import com.cgsl.neura.bean.MasterMoleculeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class MoleculeDBAction extends DispatchAction  {
	
	MoleculeDAO dao					=	new MoleculeDAO();	
	Utility util 					= 	Utility.getInstance();
	SimpleDateFormat sdf	        =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat  sdf2          =   new SimpleDateFormat("dd/MM/yyyy HH:mm");
	org.apache.log4j.Logger log	    =	Logger.getLogger(MoleculeDBAction.class);
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterMoleculeTbl bean	    =	(MasterMoleculeTbl)form;
				bean.setMoleculeId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedTime(null);
				boolean flag 			    = 	dao.checkAvailability(bean);
				Integer moleculeMaxId =0;
				if(flag) {
					moleculeMaxId = util.getMaxId("MasterMoleculeTbl","moleculeId");
					if(moleculeMaxId>=1)
						moleculeMaxId = moleculeMaxId+1;
					else
						moleculeMaxId = 1;
					bean.setMoleculeId(moleculeMaxId);
					bean.setMoleculeDesc(bean.getMoleculeDesc().toUpperCase());
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","Molecule created successfully with Desc : "+bean.getMoleculeDesc());
						request.setAttribute("moleculeBean", null);
					}else{
						request.setAttribute("status","Failed To Create Molecule");
					}
				 }else{
					request.setAttribute("status","Molecule Description Already Exist");
				 }
			}else{
				request.setAttribute("status","resubmit");
				
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("moleculeBean",null);
		return mapping.findForward("success");
	}
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterMoleculeTbl> list	 =	new ArrayList<MasterMoleculeTbl>();
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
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
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterMoleculeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMoleculeId()));
				
				if(l.getMoleculeDesc()!=null && !l.getMoleculeDesc().equals("")){
					row.add(new JsonPrimitive(l.getMoleculeDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null &&! l.getGeneratedBy().equals("")){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedTime()!=null){
					row.add(new JsonPrimitive(sdf2.format(l.getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null && !l.getUpdatedBy().equals("")){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedTime()!=null){
					row.add(new JsonPrimitive(sdf2.format(l.getUpdatedTime())));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterMoleculeTbl bean	=  null;
		if(request.getParameter("moleculeId")	 != null && !request.getParameter("moleculeId").equals("")) {
			 bean	=	(MasterMoleculeTbl) util.getObject("MasterMoleculeTbl","moleculeId", "", Integer.parseInt(request.getParameter("moleculeId")), 0);
		}
		request.setAttribute("moleculeBean", bean);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterMoleculeTbl bean			   =  	(MasterMoleculeTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("moleculeId") != null && !request.getParameter("moleculeId").equals("")) {
					bean.setMoleculeId(Integer.parseInt(request.getParameter("moleculeId")));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				boolean flag	=  	dao.checkAvailability(bean);
				bean.setMoleculeDesc(bean.getMoleculeDesc().toUpperCase());
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedTime(resultdate);
					
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Molecule Updated Successfully With moleculeDesc: "+bean.getMoleculeDesc());
						request.setAttribute("moleculeBean", null);
					}else{
						request.setAttribute("status","Molecule Failed TO Update");
					}
				} else {
					request.setAttribute("buttonText","update");
					request.setAttribute("status","Molecule Already Exist");
				} 
				return mapping.findForward("failure");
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

}
