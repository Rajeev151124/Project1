package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MsGlAccountSpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class PaymentModeDBAction extends DispatchAction {	
	PaymentModeDAO dao     					=   new PaymentModeDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PaymentModeDBAction.class);
	
	/**
	 * Save Payment mode Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPaymentModeTbl bean	=  	(MasterPaymentModeTbl) form;
		MsGlAccountSpTbl glAccountSp				=	null;
		TokenProcessor tp			=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterPaymentModeTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				if(request.getParameter("glAccountSpDesc")!=null && !request.getParameter("glAccountSpDesc").equals("")){
					glAccountSp				=	new MsGlAccountSpTbl();
					glAccountSp.setGlAccountSpId(Integer.parseInt(request.getParameter("glAccountSpDesc")));
					bean.setMsGlAccountSpTbl(glAccountSp);
				}
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Payment Mode Created Successfully With Code: "+bean.getPaymentModeCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Payment Mode Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Payment mode.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterPaymentModeTbl> list		=	new ArrayList<MasterPaymentModeTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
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
			
			for(MasterPaymentModeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPaymentModeId()));
				row.add(new JsonPrimitive(l.getPaymentModeCode()));
				row.add(new JsonPrimitive(l.getPaymentModeDesc()));
				if(l.getMsGlAccountSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsGlAccountSpTbl().getGlAccountSpDesc()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * Display Payment mode.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String paymentModeId					=	 request.getParameter("paymentModeId");
		if(paymentModeId != null && paymentModeId != "") {
			ArrayList<MasterPaymentModeTbl> list	=	dao.display(Integer.parseInt(paymentModeId));
			Iterator<MasterPaymentModeTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterPaymentModeTbl vo			=	(MasterPaymentModeTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Payment Mode.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterPaymentModeTbl paymentModeBean			=	(MasterPaymentModeTbl)form;
		MsGlAccountSpTbl glAccountSp					=	null;
		TokenProcessor tp									=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList								=	new ArrayList();
			ArrayList newList								=	new ArrayList();
			String paymentModeId                     	=   request.getParameter("paymentModeId");
			paymentModeBean.setPaymentModeId(Integer.parseInt(paymentModeId));
			if(request.getParameter("glAccountSpDesc")!=null && !request.getParameter("glAccountSpDesc").equals("")){
				glAccountSp				=	new MsGlAccountSpTbl();
				glAccountSp.setGlAccountSpId(Integer.parseInt(request.getParameter("glAccountSpDesc")));
				paymentModeBean.setMsGlAccountSpTbl(glAccountSp);
			}
			String document_ID                      =   paymentModeBean.getPaymentModeCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterPaymentModeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterPaymentModeTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(paymentModeBean);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterPaymentModeTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit 		=  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(document_ID);
						UserProfilesTbl user=null;
						HttpSession userSession							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);	
						if(oldtableList.get(0).equals(newtableList.get(0))) {						
							if(!oldtableList.get(k).equals(newtableList.get(k))) {							
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+document_ID+"#Update";	 
								updateList.add(detailDesc);
							}
						}else {						
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
							updateList.add(detailDesc);
						}
					}
				}					
				if(updateList.size()>0) {
					util.updateAudit(audit,updateList,request,"master_payment_mode_tbl");
				}
				request.setAttribute("status","Payment Mode Updated successfully with ID : "+ paymentModeBean.getPaymentModeCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the Payment mode.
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