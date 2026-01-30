package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterPaymentTermsHeaderTbl;
import com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class PaymentTermsDBAction extends DispatchAction {
	PaymentTermsDAO dao 							= 	new PaymentTermsDAO();
	Utility util 									= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		Integer totRows = 0;
		boolean saveflag=false;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				MasterPaymentTermsHeaderTbl bean	=	(MasterPaymentTermsHeaderTbl)form;
				bean.setPaymentTermsId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				if(request.getParameter("payTermsTbllength")!=null && !request.getParameter("payTermsTbllength").equals("")) {
					totRows					=	Integer.parseInt(request.getParameter("payTermsTbllength"));
				}
				
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setPaymentTermsCode(bean.getPaymentTermsCode().toUpperCase());
				saveflag       	= 	util.save(bean);
				
				boolean flag 			    = 	dao.checkRecordAvailability(bean);
				if(flag) {
					
					MasterPaymentTermsLineitemTbl mptl = null;
					for(int i=1;i<=totRows;i++) {
						if(request.getParameter("checkBtn"+i) != null && !request.getParameter("checkBtn"+i).equals("")) {
						mptl			=	new MasterPaymentTermsLineitemTbl();
						if(request.getParameter("paymentDays"+i) != null && !request.getParameter("paymentDays"+i).equals("")) {
							mptl.setPaymentDays(Integer.parseInt((request.getParameter("paymentDays"+i))));
							
						}
						
						if(request.getParameter("paymentDiscountPercentage"+i) != null && !request.getParameter("paymentDiscountPercentage"+i).equals("")) {
						
							mptl.setPaymentDiscountPercentage(Double.parseDouble((request.getParameter("paymentDiscountPercentage"+i))));
							
						}
						if(bean.getPaymentTermsId()!=null && !bean.getPaymentTermsId().equals("")){
							mptl.setMasterPaymentTermsHeaderTbl(bean);
						}
						if(request.getParameter("paymentTermsDesc"+i) != null && !request.getParameter("paymentTermsDesc"+i).equals("")) {
						
							mptl.setPaymentTermsDesc((request.getParameter("paymentTermsDesc"+i)));
							
						}
						util.save(mptl);
						}
					}
					 
					
					if(saveflag) {
						request.setAttribute("status","Payment Term created successfully with Code : "+bean.getPaymentTermsCode());
					}else{
						request.setAttribute("status","Failed To Create Payment Term");
					}
				 }else{
					request.setAttribute("status","Payment TermCode/Description Already Exist");
				 }	
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		return mapping.findForward("success");
	}
	
	/**
	 * To search Payment term details 
     * @return list.
     */ 
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		 	
			
		Collection<MasterPaymentTermsLineitemTbl> list	 =	new ArrayList<MasterPaymentTermsLineitemTbl>();
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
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
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterPaymentTermsLineitemTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMasterPaymentTermsHeaderTbl().getPaymentTermsId()));
				
				if(l.getPaymentTermsDesc()!=null){
					row.add(new JsonPrimitive(l.getPaymentTermsDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPaymentDays()!=null){
					row.add(new JsonPrimitive(l.getPaymentDays()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPaymentDiscountPercentage()!=null){
					row.add(new JsonPrimitive(l.getPaymentDiscountPercentage()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterPaymentTermsHeaderTbl().getPaymentTermsCode()!=null){
					row.add(new JsonPrimitive(l.getMasterPaymentTermsHeaderTbl().getPaymentTermsCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterPaymentTermsHeaderTbl().getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getMasterPaymentTermsHeaderTbl().getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterPaymentTermsHeaderTbl().getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getMasterPaymentTermsHeaderTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterPaymentTermsHeaderTbl().getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getMasterPaymentTermsHeaderTbl().getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterPaymentTermsHeaderTbl().getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getMasterPaymentTermsHeaderTbl().getUpdatedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String	paymentTermsId	=	"";
		if(request.getParameter("paymentTermsId")!=null && !request.getParameter("paymentTermsId").equals("")){
			paymentTermsId	=	request.getParameter("paymentTermsId");
		}
		if(request.getParameter("paymentTermsCode")!=null && !request.getParameter("paymentTermsCode").equals("")){
		}
		MasterPaymentTermsHeaderTbl mpth=(MasterPaymentTermsHeaderTbl)util.getObject("MasterPaymentTermsHeaderTbl", "paymentTermsId", paymentTermsId, 0, 0l);
		
		
	ArrayList<MasterPaymentTermsLineitemTbl> list		= 	util.tableDetailsOrderById("MasterPaymentTermsLineitemTbl", "masterPaymentTermsHeaderTbl.paymentTermsId", mpth.getPaymentTermsId().toString(),"termsLineitemId");
	if(list.size()>0){
		
	
		request.setAttribute("PaymentTermsList", list);
	}
		request.setAttribute("code", mpth.getPaymentTermsCode());
		request.setAttribute("Id", mpth.getPaymentTermsId());
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		
		try{
			MasterPaymentTermsHeaderTbl bean			   =  	(MasterPaymentTermsHeaderTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				 Integer totRows = 0;
				if(request.getParameter("paymentTermsId") != null && !request.getParameter("paymentTermsId").equals("")) {
					bean.setPaymentTermsId(Integer.parseInt(request.getParameter("paymentTermsId")));
				}
				if(request.getParameter("payTermsTbllength")!=null && !request.getParameter("payTermsTbllength").equals("")){
					totRows					=	Integer.parseInt(request.getParameter("payTermsTbllength"));
				}else if(request.getParameter("newLength")!=null && !request.getParameter("newLength").equals("")) {
					totRows					=	Integer.parseInt(request.getParameter("newLength"));
				}
				MasterPaymentTermsHeaderTbl mpht=(MasterPaymentTermsHeaderTbl)util.getObject("MasterPaymentTermsHeaderTbl", "paymentTermsId", bean.getPaymentTermsId().toString(), 0, 0l);
				boolean flag	=  	dao.checkRecordAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					MasterPaymentTermsLineitemTbl mptl = null;
				    if(request.getParameter("paymentTermsId") != null && !request.getParameter("paymentTermsId").equals("")) {
					    bean.setPaymentTermsId(Integer.parseInt(request.getParameter("paymentTermsId")));
				      }
				    if(request.getParameter("paymentTermsCode")!=null && !request.getParameter("paymentTermsCode").equals("")){
					}
				  
				   
					for(int i=1;i<=totRows;i++) {
						if(request.getParameter("checkBtn"+i) != null && !request.getParameter("checkBtn"+i).equals("")) {
			MasterPaymentTermsLineitemTbl mptl2=(MasterPaymentTermsLineitemTbl)util.getObject("MasterPaymentTermsLineitemTbl", "termsLineitemId", request.getParameter("termsLineitemId"+i), 0, 0l);
						mptl			=	new MasterPaymentTermsLineitemTbl();
						if(mptl2!=null && !mptl2.equals("")){
						if(request.getParameter("paymentDays"+i) != null && !request.getParameter("paymentDays"+i).equals("")) {
							mptl2.setPaymentDays(Integer.parseInt((request.getParameter("paymentDays"+i))));
							
						}
						
						if(request.getParameter("paymentDiscountPercentage"+i) != null && !request.getParameter("paymentDiscountPercentage"+i).equals("")) {
						
							mptl2.setPaymentDiscountPercentage(Double.parseDouble((request.getParameter("paymentDiscountPercentage"+i))));
							
						}
						if(bean.getPaymentTermsId()!=null && !bean.getPaymentTermsId().equals("")){
							mptl2.setMasterPaymentTermsHeaderTbl(bean);
						}
						if(request.getParameter("paymentTermsDesc"+i) != null && !request.getParameter("paymentTermsDesc"+i).equals("")) {
						
							mptl2.setPaymentTermsDesc((request.getParameter("paymentTermsDesc"+i)));
							
						}
						 bean.setGeneratedBy(mpht.getGeneratedBy());
						 bean.setGeneratedDate(mpht.getGeneratedDate());
						util.update(mptl2);
						}else{
							if(request.getParameter("paymentDays"+i) != null && !request.getParameter("paymentDays"+i).equals("")) {
								mptl.setPaymentDays(Integer.parseInt((request.getParameter("paymentDays"+i))));
								
							}
							
							if(request.getParameter("paymentDiscountPercentage"+i) != null && !request.getParameter("paymentDiscountPercentage"+i).equals("")) {
							
								mptl.setPaymentDiscountPercentage(Double.parseDouble((request.getParameter("paymentDiscountPercentage"+i))));
								
							}
							if(bean.getPaymentTermsId()!=null && !bean.getPaymentTermsId().equals("")){
								mptl.setMasterPaymentTermsHeaderTbl(bean);
							}
							if(request.getParameter("paymentTermsDesc"+i) != null && !request.getParameter("paymentTermsDesc"+i).equals("")) {
							
								mptl.setPaymentTermsDesc((request.getParameter("paymentTermsDesc"+i)));
								
							}
							util.save(mptl);
						}
						
						}
					}
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Payment Term Updated succesfully with Code : "+bean.getPaymentTermsCode());
					}else{
						request.setAttribute("status","Payment Term TO Update");
					}
				} else {
					
					request.setAttribute("status","Payment Term");
				} 
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			     }
		}catch(Exception e){
             util.printStackTraceMessage(e);
             log.error(e);
		}
		return mapping.findForward("success");
	}
}