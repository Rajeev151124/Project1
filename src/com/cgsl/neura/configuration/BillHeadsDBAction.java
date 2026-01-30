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
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class BillHeadsDBAction extends DispatchAction {	
	BillHeadsDAO dao     					=   new BillHeadsDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(BillHeadsDBAction.class);
	
	/**
	 * Save Bill Heads.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterBillHeadsTbl bean			=  	(MasterBillHeadsTbl) form;
		TokenProcessor tp				=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			bean.setBillHeadsId(null);
			boolean flag	=  	dao.checkAvailable(bean);
			if(flag) {
				bean.setBillHeadsCode(bean.getBillHeadsCode().toUpperCase());
				bean.setBillHeadsDesc(bean.getBillHeadsDesc().toUpperCase());
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Bill Heads Created Successfully With Code: "+bean.getBillHeadsCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Bill Heads Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Search Bill heads.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterBillHeadsTbl> list		=	new ArrayList<MasterBillHeadsTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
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
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterBillHeadsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getBillHeadsCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getBillHeadsDesc().toUpperCase()));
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
	 * Display Bill Heads.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String billHeadsId					=	 request.getParameter("billHeadsId");
		try {
			if(billHeadsId != null && billHeadsId != "") {
				ArrayList<MasterBillHeadsTbl> list	=	dao.display(billHeadsId);
				Iterator<MasterBillHeadsTbl> it		=	list.iterator();
				while(it.hasNext()) {
					MasterBillHeadsTbl vo			=	(MasterBillHeadsTbl) it.next();
					request.setAttribute("formBean", vo);
					request.setAttribute("buttonText","update");
				}
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Bill Heads.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try {
			MasterBillHeadsTbl bean			=	(MasterBillHeadsTbl)form;
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("billHeadsId") != null && !request.getParameter("billHeadsId").equals("")) {
					bean.setBillHeadsId(Long.parseLong(request.getParameter("billHeadsId")));
				}
				boolean flag	=  	dao.checkAvailable(bean);
				
				/*ArrayList oldList						=	new ArrayList();
				ArrayList newList						=	new ArrayList();
				String billHeadsId                     	=   request.getParameter("billHeadsId");
				billHeadsbean.setBillHeadsCode(billHeadsId);
				String document_ID                      =   billHeadsbean.getBillHeadsCode();  
				Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
				ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterBillHeadsTbl.class);
				oldList 								= 	util.getValuesByTableName("MasterBillHeadsTbl",bean,hibernateMetadata);	
				boolean isUpdate 						=	util.update(billHeadsbean);
				if(isUpdate) {
					Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
					newList 							= 	util.getValuesByTableName("MasterBillHeadsTbl",bean1,hibernateMetadata);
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
						util.updateAudit(audit,updateList,request,"master_bill_heads_tbl");
					}
					request.setAttribute("status","Bill Heads Updated successfully with ID : "+ billHeadsbean.getBillHeadsCode());
				}*/
				if(flag) {
					bean.setBillHeadsCode(bean.getBillHeadsCode().toUpperCase());
					bean.setBillHeadsDesc(bean.getBillHeadsDesc().toUpperCase());
					
					boolean updateFlag			=	util.update(bean);
					
					if(updateFlag) {
						request.setAttribute("status","Bill Heads Updated successfully with ID : "+bean.getBillHeadsCode());
					}else{
						request.setAttribute("status","Bill Heads Failed TO Update");
					}
				} else {
					request.setAttribute("status","Bill Heads Already Exist");
				}
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * To Reset the rate.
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