package com.cgsl.neura.configuration;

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

import com.cgsl.neura.bean.MasterInterPatCategoryTbl;
import com.cgsl.neura.utility.Utility;
public class InterPatCategoryDBAction extends DispatchAction {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(InterPatCategoryDBAction.class);
	public ActionForward saveCategory(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
			int tableLength	=	0;
			if(request.getParameter("interTblLength")!=null && !request.getParameter("interTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("interTblLength"));
			}
			boolean flag	=	false;
			MasterInterPatCategoryTbl mip	=	null;
			for(int i=1;i<=tableLength;i++){
				mip	=	new MasterInterPatCategoryTbl();
				if(request.getParameter("interId"+i)!=null && !request.getParameter("interId"+i).equals("")){
					mip.setInterPatCategoryId(Integer.parseInt(request.getParameter("interId"+i)));
				}
				if(request.getParameter("interCategory"+i)!=null && !request.getParameter("interCategory"+i).equals("")){
					mip.setInterPatCategoryDesc(request.getParameter("interCategory"+i).toUpperCase());
				}
				if(request.getParameter("interPercentage"+i)!=null && !request.getParameter("interPercentage"+i).equals("")){
					mip.setInterPatCategoryPer(Double.parseDouble(request.getParameter("interPercentage"+i)));
				}
				flag	=	util.update(mip);
			}
			if(flag){
				request.setAttribute("status","International Category saved successfully");
			}else{
				request.setAttribute("status","International Category not saved");
			}
			}else{
				return mapping.findForward("success");
			}}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	}
	

