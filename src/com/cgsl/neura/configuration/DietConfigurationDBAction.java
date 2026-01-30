package com.cgsl.neura.configuration;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterDietConfTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterItemDietTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked"})
public class DietConfigurationDBAction extends DispatchAction {	
	DietConfigurationDAO dao     			=   new DietConfigurationDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DietConfigurationDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * Save Diet Plan Configuration.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterDietConfTbl bean				=  	(MasterDietConfTbl) form;
		MasterDietTypeTbl dietType			=	null;
		MasterItemDietTbl dietItem			=	null;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		try{
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("dietTypeDesc")!=null && !request.getParameter("dietTypeDesc").equals("") ){
					dietType	=	new MasterDietTypeTbl();
					dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietTypeDesc")));
					bean.setMasterDietTypeTbl(dietType);
				}
				ArrayList<MasterDietConfTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() == 0) {
					int tableLength	=	Integer.parseInt(request.getParameter("tablelength"));
					for(int i=1;i<=tableLength;i++){
						if(request.getParameter("hdietItemName"+i)!=null && !request.getParameter("hdietItemName"+i).equals("")){
							dietItem	=	new MasterItemDietTbl();
							dietItem.setItemDietId(Long.parseLong(request.getParameter("hdietItemName"+i)));
							bean.setMasterItemDietTbl(dietItem);
						}
						if(request.getParameter("default"+i)!=null && Integer.parseInt(request.getParameter("default"+i))==1){
							bean.setDefaultFlag(1);
						}else {
							bean.setDefaultFlag(0);
						}
						saveFlag			=	util.save(bean);
					}
					if(saveFlag) {
						request.setAttribute("status","Diet Plan Configuration Created Successfully With Id: "+bean.getDietConfId());
						return mapping.findForward("success");
					}
				} else {
					request.setAttribute("status","Diet Plan Configuration Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	/**
	 * Search Diet Configuration.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			MasterDietConfTbl bean 				= 	(MasterDietConfTbl) form;
			MasterDietTypeTbl dietType			=	new MasterDietTypeTbl();	
			ArrayList<MasterDietConfTbl> list	=	null;
			if(request.getParameter("dietTypeDesc") != null && request.getParameter("dietTypeDesc") != "") {
				dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietTypeDesc")));
				bean.setMasterDietTypeTbl(dietType);
				list	=	dao.search(bean);
				if(list!=null && list.size()>0) {
					request.setAttribute("formBean",list);
					request.setAttribute("buttonText","update");
				} else {
					request.setAttribute("status","Items are not Assigned for this Diet Group");	
				}
			}else{
				request.setAttribute("status","Please Select Diet Type");
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * Update the Diet Plan Configuration.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterDietConfTbl bean				=  	(MasterDietConfTbl) form ;
		MasterDietTypeTbl dietType			=	null;
		MasterItemDietTbl dietItem			=	null;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean updateFlag					=	false;
		try{
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("dietTypeDesc")!=null && !request.getParameter("dietTypeDesc").equals("") ){
					dietType	=	new MasterDietTypeTbl();
					dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietTypeDesc")));
					bean.setMasterDietTypeTbl(dietType);
				}
				ArrayList<MasterDietConfTbl> list	=  	dao.checkAvailable(bean);
				if(list.size() > 0) {
					int tableLength	=	Integer.parseInt(request.getParameter("tablelength"));
					
					for(int i=1;i<=tableLength;i++){
						if(request.getParameter("hdietItemName"+i)!=null && !request.getParameter("hdietItemName"+i).equals("")){
							dietItem	=	new MasterItemDietTbl();
							dietItem.setItemDietId(Long.parseLong(request.getParameter("hdietItemName"+i)));
							bean.setMasterItemDietTbl(dietItem);
						}
						if(request.getParameter("default"+i)!=null && Integer.parseInt(request.getParameter("default"+i))==1){
							bean.setDefaultFlag(1);
						}else {
							bean.setDefaultFlag(0);
						}
						if(request.getParameter("hdietConfigId"+i)!=null && !request.getParameter("hdietConfigId"+i).equals("")){
							bean.setDietConfId(Integer.parseInt(request.getParameter("hdietConfigId"+i)));
						}else{
							bean.setDietConfId(null);
						}
						if(bean.getDietConfId()!=null){
							updateFlag						=	util.update(bean);
						}else{
							
							updateFlag						=	util.save(bean);
						}
					}
					if(updateFlag) {
						request.setAttribute("status","Diet Plan Configuration Updated Successfully For Id: "+bean.getMasterDietTypeTbl().getDietTypeId());
						return mapping.findForward("success");
					}
				} else {
					request.setAttribute("status","Diet Plan Configuration Does Not Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}

	/**
	 * To Reset the Diet Type.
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