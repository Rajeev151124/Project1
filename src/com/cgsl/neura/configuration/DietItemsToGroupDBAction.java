package com.cgsl.neura.configuration;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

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

import com.cgsl.neura.bean.MasterDietGrpTbl;
import com.cgsl.neura.bean.MasterItemDietTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.DietitemAssignmentTbl;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;

public class DietItemsToGroupDBAction extends DispatchAction {	
	DietItemsToGroupDAO dao     			=   new DietItemsToGroupDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DietItemsToGroupDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * Save Diet items to Group.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				MasterItemDietTbl bean 				= 	(MasterItemDietTbl) form;
				MasterDietGrpTbl dietGrp 			= 	new MasterDietGrpTbl();
				DietitemAssignmentTbl diat          = new DietitemAssignmentTbl();
				String	msg							=	"";
				if(request.getParameter("dietGrp") != null && request.getParameter("dietGrp") != "") {
					dietGrp.setDietGrpId(Integer.parseInt(request.getParameter("dietGrp")));
					diat.setMasterDietGrpTbl(dietGrp);
			   	}
				boolean flag 								= 	dao.checkAssignRecordAvailability(diat);
				HttpSession session			=	request.getSession(false);
			   	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");	
			   	String genBy				=	user.getUserName()+"-";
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
				 if(!flag){
					 String values[] 				=	request.getParameterValues("serviceMaterialId");
						if(values.length>0){
					    	for(int i=0;i<values.length;i++){
					    		bean.setItemDietId(Long.parseLong(values[i]));
					    		diat.setMasterItemDietTbl(bean);
					    		diat.setGeneratedBy(genBy);
								util.save(diat);
							}
					    	msg 								= 	util.getTestDescFromdietGrp(dietGrp.getDietGrpId());
							request.setAttribute("status","Diet Items Saved Successfully to Diet Group");
							request.setAttribute("formBean",bean);	 
						}
				   	}else{
						request.setAttribute("status","Diet Items already assigned for Diet Group");
						request.setAttribute("formBean",bean);	 
				   	}
			}
				   }catch(Exception e){request.setAttribute("Success","FCR");}
			    return mapping.findForward("success");
			}
	/**
	 * Search Diet ITems.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			MasterItemDietTbl bean 			= 	(MasterItemDietTbl) form;
			MasterDietGrpTbl dietGrp		= 	new MasterDietGrpTbl();
			if(request.getParameter("dietGrp") != null && request.getParameter("dietGrp") != "") {
				dietGrp.setDietGrpId(Integer.parseInt(request.getParameter("dietGrp")));
				bean.setMasterDietGroupTbl(dietGrp);
			}
			String listOfItems 			=	dao.search(bean);
			if(!listOfItems.equals("")) {
				request.setAttribute("listOfItems",listOfItems);
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Items are not Assigned for this Diet Group");	
			}
			request.setAttribute("formBean",bean);
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp						=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				MasterItemDietTbl bean 				= 	(MasterItemDietTbl) form;
				MasterDietGrpTbl dietGrp 			= 	new MasterDietGrpTbl();
				DietitemAssignmentTbl diat          = new DietitemAssignmentTbl();
				String	msg							=	"";
				if(request.getParameter("dietGrp") != null && request.getParameter("dietGrp") != "") {
					dietGrp.setDietGrpId(Integer.parseInt(request.getParameter("dietGrp")));
					diat.setMasterDietGrpTbl(dietGrp);
			   	}
				 dao.delete(diat);
				boolean flag 								= 	dao.checkAssignRecordAvailability(diat);
				HttpSession session			=	request.getSession(false);
			   	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");	
			   	String genBy				=	user.getUserName()+"-";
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
				 if(!flag){
					 String values[] 				=	request.getParameterValues("serviceMaterialId");
						if(values.length>0){
					    	for(int i=0;i<values.length;i++){
					    		bean.setItemDietId(Long.parseLong(values[i]));
					    		diat.setMasterItemDietTbl(bean);
					    		diat.setGeneratedBy(genBy);
								util.save(diat);
							}
					    	msg 								= 	util.getTestDescFromdietGrp(dietGrp.getDietGrpId());
							request.setAttribute("status","Diet Items Updated Successfully to Diet Group");
							request.setAttribute("formBean",bean);	 
						}
				   	}/*else{
						request.setAttribute("status","Diet Items already assigned for Diet Group");
						request.setAttribute("formBean",bean);	 
				   	}*/
			}
				   }catch(Exception e){request.setAttribute("Success","FCR");}
			    return mapping.findForward("success");
			}
	/**
	 * To Reset the Patient Category.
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