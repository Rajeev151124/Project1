/*package com.cgsl.neura.configuration;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterDietItemTbl;
import com.cgsl.neura.bean.MasterDietServiceTimeTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes", "unchecked"})
public class DietMaterialSerTimeAssgnDBAction extends DispatchAction {	
	DietMaterialSerTimeAssgntDAO dao     					=   new DietMaterialSerTimeAssgntDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(DietMaterialSerTimeAssgnDBAction.class);
	
	*//**
	 * To Save material to Service Time Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 *//*
	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterDietItemTbl 				bean	= 	(MasterDietItemTbl) form;
				MasterDietServiceTimeTbl		dst 	= 	new MasterDietServiceTimeTbl();
				MasterMaterialServiceHeaderTbl  mat 	=	new MasterMaterialServiceHeaderTbl();
				String desc								=	"";
				if(request.getParameter("materialId") != null && request.getParameter("materialId") != "") {
					mat.setMaterialServiceId(Integer.parseInt(request.getParameter("materialId")));
					desc	=	util.getMaterialNameFromMaterialId(Integer.parseInt(request.getParameter("materialId")));
					bean.setServiceMaterialDesc(desc);
					bean.setMasterMaterialServiceHeaderTbl(mat);
				}
				boolean isAvail 					   = 	dao.checkRecordAvailability(bean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
				if(!isAvail) {
					String values[] 			       =	request.getParameterValues("serviceTime");
					if(values.length > 0 ) {
						for(int i=0;i<values.length;i++) {
							dst.setServiceTimeId(Integer.parseInt(values[i]));
							bean.setMasterDietServiceTimeTbl(dst);
							util.save(bean);
						}
						request.setAttribute("status","Successfully Assigned Service Times to Material :"+desc);	
					}
				}else {
					request.setAttribute("status","Service Times Exist for this Material : "+desc);
					request.setAttribute("formBean",bean);	 
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to assign Sercice Time");	
		}
		return mapping.findForward("success");
	}

	*//**
	 * To Search Service Time to Material Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 *//*
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			MasterDietItemTbl bean	= 	(MasterDietItemTbl) form;
			MasterMaterialServiceHeaderTbl se 		=	new MasterMaterialServiceHeaderTbl();
			if(request.getParameter("materialId") != null && request.getParameter("materialId") != "") {
				se.setMaterialServiceId(Integer.parseInt(request.getParameter("materialId")));
				bean.setMasterMaterialServiceHeaderTbl(se);
			}
			String listOfLocations			=	dao.searchSerTimeToMat(bean);
			if(!listOfLocations.equals("")) {
				request.setAttribute("ListOfParameters",listOfLocations);
				request.setAttribute("update","update");
			} else {
				request.setAttribute("status","Service Times are not Assigned for this Material");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	*//**
	 * To Update Service Time to Material Assignment.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 *//*
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterDietItemTbl 				bean	= 	(MasterDietItemTbl) form;
				MasterDietServiceTimeTbl		dst 	= 	new MasterDietServiceTimeTbl();
				MasterMaterialServiceHeaderTbl  mat 	=	new MasterMaterialServiceHeaderTbl();
				String desc								=	"";
				if(request.getParameter("materialId") != null && request.getParameter("materialId") != "") {
					mat.setMaterialServiceId(Integer.parseInt(request.getParameter("materialId")));
					desc	=	util.getMaterialNameFromMaterialId(Integer.parseInt(request.getParameter("materialId")));
					bean.setServiceMaterialDesc(desc);
					bean.setMasterMaterialServiceHeaderTbl(mat);
				}
				boolean isServiceAvail =false;
				String values[] 			       =	request.getParameterValues("serviceTime");
				dao.deleteDietItemAssign(bean);
				if(values.length > 0 && isServiceAvail == false) {
					for(int i=0;i<values.length;i++) {
						dst.setServiceTimeId(Integer.parseInt(values[i]));
						bean.setMasterDietServiceTimeTbl(dst);
						util.save(bean);
					}
					request.setAttribute("status","Successfully updated Service Times to Material :"+desc);	
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Failed to update Service Time");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
}*/