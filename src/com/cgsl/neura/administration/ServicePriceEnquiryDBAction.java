package com.cgsl.neura.administration;


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.login.LoginUserInfo;

import com.cgsl.neura.utility.Utility;

public class ServicePriceEnquiryDBAction  extends DispatchAction {
	
	Utility	util			= new Utility();
	ServicePriceEnquiryDAO dao	= new ServicePriceEnquiryDAO();
	org.apache.log4j.Logger log	= Logger.getLogger(ServicePriceEnquiryDBAction.class);
	
	public ActionForward searchServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: searchServices Method in Action :-----"+LoginUserInfo.getUserInfo(request));
		String serviceId	=	"";
		String rateId		=	"";
		String payerId		=	"";
		int billHead		=	0;		
		int roomId			=   0;
		int speciality      =   0;
		int superSpeciality =   0;
		String serviceName  =   "";
		ArrayList<MsServicePackRateTbl> list = null;
	    try{
	    	if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
	    		serviceId		=	request.getParameter("serviceId");
	    	}
	    	if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
	    		serviceName		=	request.getParameter("serviceName");
	    	}
	    	if(request.getParameter("rateId")!=null && !request.getParameter("rateId").equals("")){
	    		rateId			=	request.getParameter("rateId");
	    	}
	    	if(request.getParameter("payerId")!=null && !request.getParameter("payerId").equals("")){
	    		payerId=request.getParameter("payerId");
	    	}   		    	
	    	if(request.getParameter("billHead")!=null && !request.getParameter("billHead").equals("")){
	    		billHead			=	Integer.parseInt(request.getParameter("billHead"));
	    	}
	    	if(request.getParameter("roomId")!=null && !request.getParameter("roomId").equals("")){
	    		roomId=Integer.parseInt(request.getParameter("roomId"));
	    	}
	    	if(request.getParameter("speciality")!=null && !request.getParameter("speciality").equals("")){
	    		speciality			=	Integer.parseInt(request.getParameter("speciality"));
	    	}
	    	if(request.getParameter("superSpeciality")!=null && !request.getParameter("superSpeciality").equals("")){
	    		superSpeciality=Integer.parseInt(request.getParameter("superSpeciality"));
	    	}
	    	
	    	list = dao.getservices(serviceId,rateId,payerId,billHead,roomId,speciality,superSpeciality);
	    	
	    	
	    	
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
	    	log.error(e);
		}
	    request.setAttribute("serviceNames", list);	    
	    request.setAttribute("serviceId", serviceId);
	    request.setAttribute("rateId", rateId);
	    request.setAttribute("payerId", payerId);
	    request.setAttribute("billHead", billHead);
	    request.setAttribute("roomId", roomId);
	    request.setAttribute("speciality", speciality);
	    request.setAttribute("serviceName", serviceName);
	    request.setAttribute("superSpeciality", superSpeciality);
	    
	    
	    return mapping.findForward("success");
	}
	
}
