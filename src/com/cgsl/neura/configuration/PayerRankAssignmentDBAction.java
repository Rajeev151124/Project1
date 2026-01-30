package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PayerRankAssignmentTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class PayerRankAssignmentDBAction  extends DispatchAction {
	PayerRankAssignmentDAO dao     			=   new PayerRankAssignmentDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PayerRankAssignmentDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat(util.getDateFormat());
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			String tpa="";
			if(request.getParameter("cghs")!=null && !request.getParameter("cghs").equals("")){
				tpa		=	request.getParameter("cghs");
			}
			Integer	 length	=	0;
			if(request.getParameter("tbllength")!=null && !request.getParameter("tbllength").equals("")){
				length	=	Integer.parseInt(request.getParameter("tbllength"));
			}
			boolean	flag=false;
			
			for(int i=0;i<length;i++){
				PayerRankAssignmentTbl	bean =	new PayerRankAssignmentTbl();
				MsCustomerSpTbl			tap  =	new	MsCustomerSpTbl();
				MsCustomerSpTbl			payer  =	new	MsCustomerSpTbl();
				tap.setCustomerSpCode(tpa);
				if(request.getParameter("payerRankAssignmentId"+i)!=null && !request.getParameter("payerRankAssignmentId"+i).equals("")){
					bean.setPayerRankAssignmentId(Long.parseLong(request.getParameter("payerRankAssignmentId"+i)));
					
				}
				
				if(request.getParameter("payer"+i)!=null && !request.getParameter("payer"+i).equals("")){
					payer.setCustomerSpCode(request.getParameter("payer"+i));
					
				}
				if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
					bean.setRank(Integer.parseInt(request.getParameter("rank"+i)));
				}
				bean.setMsCustomerSpTblByMainCustomerSpCode(tap);
				bean.setMsCustomerSpTblBySubCustomerSpCode(payer);
				flag	=	util.update(bean);
			}
			if(flag){
				request.setAttribute("status", "Successfully Saved");
			}else{
				request.setAttribute("status", "Saving Failed");
			}
		}catch(Exception e){
			log.error(e);
		}
			return mapping.findForward("success");
	}
}