package com.cgsl.neura.finance;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;
@SuppressWarnings("rawtypes")
public class UpdateServiceAliasDBAction extends DispatchAction {
	 Utility util 									= 	Utility.getInstance();
	 UpdateServiceAliasDAO dao						=   new UpdateServiceAliasDAO();
	 org.apache.log4j.Logger log					=	Logger.getLogger(UpdateServiceAliasDBAction.class);
	 int totRows=0;
	 
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		 try{
			 ArrayList payerList			=	null;
				String patId				=	"";
				String episodeId			= 	"";
				String cusSpcode			=	"";
				String patientName			=   "";
				String payerName			=   "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patId					=	request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId				=	request.getParameter("episodeId");
				}
				if(request.getParameter("customerspCode")!=null && !request.getParameter("customerspCode").equals("")){
					cusSpcode				=	request.getParameter("customerspCode");
				}
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					patientName				=	request.getParameter("patientName");
				}
				if(request.getParameter("payerName")!=null && !request.getParameter("payerName").equals("")){
					payerName				=	request.getParameter("payerName");
				}
				
				payerList= dao.selectPayerType(patId, episodeId, cusSpcode);
				request.setAttribute("servicesList", payerList);
				request.setAttribute("patientId", patId);
				request.setAttribute("episodeId", episodeId);
				request.setAttribute("patientName", patientName);
				request.setAttribute("payerName", payerName);
				
		 }
		 catch(Exception e){
				log.error(e);
			}
		 return mapping.findForward("success"); 
	 }
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			boolean saveflag=false;
			if(request.getParameter("TotalRows")!=null && !request.getParameter("TotalRows").equals("")) {
				totRows					=	Integer.parseInt(request.getParameter("TotalRows"));
			}
			String servCode = null;
			String servAlias = null;
			for(int i=1;i<=totRows;i++) {
				servCode = "";
				servAlias = "";
				if(request.getParameter("serviceAliasCode"+i)!=null && !request.getParameter("serviceAliasCode"+i).equals("")) {
					servCode = request.getParameter("serviceAliasCode"+i);
				}
				else {
					servCode = request.getParameter("serviceCode"+i);
				}
				if(request.getParameter("serviceAliasName"+i)!=null && !request.getParameter("serviceAliasName"+i).equals("")) {
					servAlias = request.getParameter("serviceAliasName"+i);
				}
				else {
					servAlias = request.getParameter("serviceAlias"+i);
				}
				if(request.getParameter("servicerenderedId"+i)!=null && !request.getParameter("servicerenderedId"+i).equals("")) {
					saveflag = dao.updateServAlias(request.getParameter("servicerenderedId"+i),servCode,servAlias);
				}
			}
			
			if(saveflag) {
				request.setAttribute("status","Payerwise service alias updated sucessfully");
			}else{
				request.setAttribute("status","Failed To update  alias name");
			}
			
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	
	return mapping.findForward("success"); 
	}
	
	
	
}
