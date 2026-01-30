package com.cgsl.neura.configuration;

import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.HsnGstMappingTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.utility.Utility;

public class HsnGstMappingDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(HsnGstMappingDBAction.class);
	HsnGstMappingDAO dao		    		= 	new HsnGstMappingDAO();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
     * @param saving HSN GST Mapping .
     * @return String message.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		           =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HsnGstMappingTbl bean   	   =	(HsnGstMappingTbl)form;
				MasterHsnGroupTbl mhg		=	null;
				MasterGstTaxTbl mgtcgst = null;
				MasterGstTaxTbl mgtsgst = null;
				MasterGstTaxTbl mgtigst = null;
				String sgst = request.getParameter("sgst");
				sgst = Integer.parseInt(sgst) - 5 + "";
				if(sgst != null && !sgst.equals("") && request.getParameter("cgst") != null && !request.getParameter("cgst").equals("")) {
					if(!request.getParameter("cgst").equals(sgst)) {
						request.setAttribute("status","CGST and SGST should be equal.");
						return mapping.findForward("failure");
					}
				}
				if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {
					mhg	=	new MasterHsnGroupTbl();
					mhg.setHsnGrpId(Integer.parseInt(request.getParameter("hsnGrpId")));
					bean.setMasterHsnGroupTbl(mhg);
				}
				
				if(request.getParameter("sgst") != null && !request.getParameter("sgst").equals("")) {
					mgtsgst = new MasterGstTaxTbl();
					mgtsgst.setGstTaxId(Integer.parseInt(request.getParameter("sgst")));
					bean.setMasterSgstTaxTbl(mgtsgst);
				}	
				
				if(request.getParameter("cgst") != null && !request.getParameter("cgst").equals("")) {
					mgtcgst = new MasterGstTaxTbl();
					mgtcgst.setGstTaxId(Integer.parseInt(request.getParameter("cgst")));
					bean.setMasterCgstTaxTbl(mgtcgst);
				}
				
				if(request.getParameter("igst") != null && !request.getParameter("igst").equals("")) {
					mgtigst  = new MasterGstTaxTbl();
					mgtigst.setGstTaxId(Integer.parseInt(request.getParameter("igst")));
					bean.setMasterIgstTaxTbl(mgtigst);
				}
				
				boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						request.setAttribute("status","HSN GST Mapping created successfully with Code : "+bean.getHsnGstId());
					}else{
						request.setAttribute("status","Failed To Create HSN GST Mapping");
					}
				 }else{
					request.setAttribute("status","HSN GST Mapping  Already Exist");
				 }	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			request.setAttribute("Success","Transaction Failed");
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");	
				
		}
	
	/**
	 * Search Hsn Gst Mapping Configuration.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			HsnGstMappingTbl bean   	   =	new  HsnGstMappingTbl();
			String  hsnGrpId  = "";
			if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {
				hsnGrpId =  request.getParameter("hsnGrpId");
			}	
			bean =(HsnGstMappingTbl) util.getObject("HsnGstMappingTbl", "masterHsnGroupTbl",hsnGrpId , 0, 0l);
				if(bean!=null) {
					request.setAttribute("formBean",bean);
					request.setAttribute("buttonText","update");
				} else {
					request.setAttribute("status","No Mapping found for this HSN Group");	
				}
			}
		 catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
     * @param updating Hsn Gst Mapping .
     * @return String message.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {

				HsnGstMappingTbl bean   	   = null;
				MasterGstTaxTbl mgtcgst = null;
				MasterGstTaxTbl mgtsgst = null;
				MasterGstTaxTbl mgtigst = null;
				boolean saveFlag = false;
				String sgst = request.getParameter("sgst");
				sgst = Integer.parseInt(sgst) - 5 + "";
				if(sgst != null && !sgst.equals("") && request.getParameter("cgst") != null && !request.getParameter("cgst").equals("")) {
					if(!request.getParameter("cgst").equals(sgst)) {
						request.setAttribute("status","CGST and SGST should be equal.");
						return mapping.findForward("failure");
					}
				}
				if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {
					bean = (HsnGstMappingTbl)util.getObject("HsnGstMappingTbl", "masterHsnGroupTbl.hsnGrpId", request.getParameter("hsnGrpId"), 0, 0l);
				}
				if(bean!=null) {
					if(request.getParameter("sgst") != null && !request.getParameter("sgst").equals("")) {
						mgtsgst = new MasterGstTaxTbl();
						mgtsgst.setGstTaxId(Integer.parseInt(request.getParameter("sgst")));
					}	
					bean.setMasterSgstTaxTbl(mgtsgst);
					if(request.getParameter("cgst") != null && !request.getParameter("cgst").equals("")) {
						mgtcgst = new MasterGstTaxTbl();
						mgtcgst.setGstTaxId(Integer.parseInt(request.getParameter("cgst")));
					}
					bean.setMasterCgstTaxTbl(mgtcgst);
					if(request.getParameter("igst") != null && !request.getParameter("igst").equals("")) {
						mgtigst  = new MasterGstTaxTbl();
						mgtigst.setGstTaxId(Integer.parseInt(request.getParameter("igst")));
					}
					bean.setMasterIgstTaxTbl(mgtigst);
					saveFlag			=	util.update(bean);
				}
				
				if(saveFlag) {
					request.setAttribute("status","Hsn Gst Mapping Updated Successfully With Hsn Group : "+bean.getMasterHsnGroupTbl().getHsnGrpId());
				}else{
					request.setAttribute("status","Hsn Gst Mapping Failed TO Update");
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		 }
	   
	   }catch(Exception e){		
		log.error(e);
		return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the HSN GST .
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
