package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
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

import com.cgsl.neura.bean.MasterAccountTypeTbl;
import com.cgsl.neura.bean.MasterFyVariantTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterPostingPeriodVariantTbl;
import com.cgsl.neura.bean.OpenClosePostingPeriodsTbl;
import com.cgsl.neura.bean.PostingPeriodTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class PostingPeriodDBAction  extends DispatchAction  {
	Utility util 			= 	Utility.getInstance(); 
	PostingPeriodDAO dao	=	new PostingPeriodDAO();	
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			PostingPeriodTbl periodBean				= 	 (PostingPeriodTbl)form;
			int totRows								=	 0;
			if(!request.getParameter("tablelength").equals("")) {
				totRows		=	Integer.parseInt(request.getParameter("tablelength"));
						
				boolean flag = dao.checkRecordAvailability(periodBean);						
				if(flag	==	false) {									
					for(int i=1;i<=totRows;i++) {	
						PostingPeriodTbl bean		 = 	 	new PostingPeriodTbl();
						MasterFyVariantTbl  fy   	 =   	new MasterFyVariantTbl();
						MasterLanguageTbl   language =      new MasterLanguageTbl();
						String fId                   =      request.getParameter("fiscalYearVariantId");
						String lanId            	 =   	request.getParameter("languageId" + i);
						fy.setFyVariantId(Integer.parseInt(fId));
						bean.setMasterFyVariantTbl(fy);
						language.setLanguageId(Integer.parseInt(lanId));
						bean.setMasterLanguageTbl(language);					
						bean.setFiscalMonth(request.getParameter("fiscalMonth" + i));	
						bean.setFiscalDay(request.getParameter("fiscalDay" + i));	
						bean.setPeriod(Integer.parseInt(request.getParameter("period" + i)));
						bean.setDescription(request.getParameter("description" + i));
						bean.setYearShift(request.getParameter("yearShift" + i));
						util.save(bean);
					}
				}				
				request.setAttribute("status","Successfully created Posting Periods.");			
			}else {			   
				request.setAttribute("status","Already Exists Posting Periods.");	
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<PostingPeriodTbl> postingList				=	new ArrayList<PostingPeriodTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPP(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		postingList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(PostingPeriodTbl c : postingList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getId()));
				if(c.getMasterFyVariantTbl()!=null){
					row.add(new JsonPrimitive(c.getMasterFyVariantTbl().getFyVariantCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterLanguageTbl()!=null){
					row.add(new JsonPrimitive(c.getMasterLanguageTbl().getLanguageDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(c.getFiscalMonth()));
				row.add(new JsonPrimitive(c.getFiscalDay()));
				row.add(new JsonPrimitive(c.getPeriod()));
				row.add(new JsonPrimitive(c.getDescription()));
				row.add(new JsonPrimitive(c.getYearShift()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		 
		try {		 
		 	 String id     						=        request.getParameter("postingId");	 	
		 	 PostingPeriodTbl PostingFormBean	=		 dao.display(id);	 	
		 	 request.setAttribute("buttonText","update");
			 request.setAttribute("PostingFormBean",PostingFormBean);	
		    }catch(Exception e){
		    	log.error(e);
		    }
			return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			PostingPeriodTbl periodBean				= 	 (PostingPeriodTbl)form;
			int totRows								=	 0;
			if(!request.getParameter("tablelength").equals("")) {
				totRows		=	Integer.parseInt(request.getParameter("tablelength"));
						
				boolean flag = dao.checkRecordAvailability(periodBean);						
				if(flag	==	false) {									
					for(int i=1;i<=totRows;i++) {	
						PostingPeriodTbl bean		 = 	 	(PostingPeriodTbl)form;
						MasterFyVariantTbl  fy   	 =   	new MasterFyVariantTbl();
						MasterLanguageTbl   language =      new MasterLanguageTbl();
						String fId                   =      request.getParameter("fiscalYearVariantId");
						String lanId            	 =   	request.getParameter("languageId" + i);
						fy.setFyVariantId(Integer.parseInt(fId));
						bean.setMasterFyVariantTbl(fy);
						language.setLanguageId(Integer.parseInt(lanId));
						bean.setMasterLanguageTbl(language);					
						bean.setFiscalMonth(request.getParameter("fiscalMonth" + i));	
						bean.setId(Integer.parseInt(request.getParameter("id")));	
						bean.setFiscalDay(request.getParameter("fiscalDay" + i));	
						bean.setPeriod(Integer.parseInt(request.getParameter("period" + i)));
						bean.setDescription(request.getParameter("description" + i));
						bean.setYearShift(request.getParameter("yearShift" + i));
						util.update(bean);
					}
				 }				
				 request.setAttribute("status","Successfully Updated Posting Periods.");			
			 }else {			   
				request.setAttribute("status","Already Exists Posting Periods.");	
			 }
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
//	Open & Close Posting Periods
	public ActionForward saveOpenclosepostingperiod(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
			
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy							=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			int totRows								=	 0;
			if(!request.getParameter("tablelength").equals("")) {
				totRows		=	Integer.parseInt(request.getParameter("tablelength"));
																	
				for(int i=1;i<=totRows;i++) {	
					OpenClosePostingPeriodsTbl bean		 = 	 	new OpenClosePostingPeriodsTbl();
					MasterPostingPeriodVariantTbl  ppv   =   	new MasterPostingPeriodVariantTbl();
					MasterAccountTypeTbl           acc   =      new MasterAccountTypeTbl();
					String pId                   		 =      request.getParameter("postingPeriodVariant"+i);
					String accType            	 		 = 	    request.getParameter("accountType" + i);
					ppv.setPostingPeriodVariantId(Integer.parseInt(pId));
					bean.setMasterPostingPeriodVariantTbl(ppv);
					acc.setAccountTypeId(Integer.parseInt(accType));
					bean.setMasterAccountTypeTbl(acc);					
					bean.setFromAccountNo(Integer.parseInt(request.getParameter("fromAccountNo" + i)));	
					bean.setToAccountNo(Integer.parseInt(request.getParameter("toAccountNo" + i)));	
					bean.setFromPeriod(Integer.parseInt(request.getParameter("fromPeriod" + i)));
					bean.setFromFiscalYear(Integer.parseInt(request.getParameter("fromFiscalYear" + i)));
					bean.setToPeriod(Integer.parseInt(request.getParameter("toPeriod" + i)));
					bean.setToFiscalYear(Integer.parseInt(request.getParameter("toFiscalYear" + i)));
					bean.setFromPeriod1(Integer.parseInt(request.getParameter("fromPeriod1" + i)));			
					bean.setFromFiscalYear1(Integer.parseInt(request.getParameter("fromFiscalYear1" + i)));
					bean.setToPeriod1(Integer.parseInt(request.getParameter("toPeriod1" + i)));
					bean.setToFiscalYear1(Integer.parseInt(request.getParameter("toFiscalYear1" + i)));
					bean.setGeneratedBy(genBy);
					util.save(bean);
				}
			}				
			request.setAttribute("status","Successfully Created Open Close Posting Periods.");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchOpenclosepostingperiod(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<OpenClosePostingPeriodsTbl> postingList				=	new ArrayList<OpenClosePostingPeriodsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOpenclosepostingperiod(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		postingList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(OpenClosePostingPeriodsTbl c : postingList){				
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getOpenClosePostingPeriodsId()));
				row.add(new JsonPrimitive(c.getMasterPostingPeriodVariantTbl().getPostingPeriodVariantCode()));
				row.add(new JsonPrimitive(c.getMasterAccountTypeTbl().getAccountTypeDesc()));
				row.add(new JsonPrimitive(c.getFromAccountNo()));
				row.add(new JsonPrimitive(c.getToAccountNo()));
				row.add(new JsonPrimitive(c.getFromPeriod()));
				row.add(new JsonPrimitive(c.getFromFiscalYear()));
				row.add(new JsonPrimitive(c.getToPeriod()));
				row.add(new JsonPrimitive(c.getToFiscalYear()));
				row.add(new JsonPrimitive(c.getFromPeriod1()));
				row.add(new JsonPrimitive(c.getFromFiscalYear1()));
				row.add(new JsonPrimitive(c.getToPeriod1()));
				row.add(new JsonPrimitive(c.getToFiscalYear1()));				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward displayOpenclosepostingperiod(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {		 
		 	 String id     						        =        request.getParameter("openClosePostingPeriodsId");	 	
		 	OpenClosePostingPeriodsTbl FormBean	=		 dao.displayOpenClosePostingPeriods(id);	 	
		 	 request.setAttribute("buttonText","update");
			 request.setAttribute("FormBean",FormBean);	
		    }catch(Exception e){
		    	log.error(e);
		    }
			return mapping.findForward("display");   
	}
	public ActionForward updateOpenclosepostingperiod(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			int totRows								=	 0;
			if(!request.getParameter("tablelength").equals("")) {
				totRows		=	Integer.parseInt(request.getParameter("tablelength"));
				HttpSession session						=	request.getSession(false);
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				for(int i=1;i<=totRows;i++) {	
					OpenClosePostingPeriodsTbl bean		 = 	 	new OpenClosePostingPeriodsTbl();
					MasterPostingPeriodVariantTbl  ppv   =   	new MasterPostingPeriodVariantTbl();
					MasterAccountTypeTbl           acc   =      new MasterAccountTypeTbl();
					String pId                   		 =      request.getParameter("postingPeriodVariant"+i);
					String accType            	 		 = 	    request.getParameter("accountType" + i);
					ppv.setPostingPeriodVariantId(Integer.parseInt(pId));
					bean.setMasterPostingPeriodVariantTbl(ppv);
					acc.setAccountTypeId(Integer.parseInt(accType));
					bean.setMasterAccountTypeTbl(acc);					
					bean.setFromAccountNo(Integer.parseInt(request.getParameter("fromAccountNo" + i)));	
					bean.setOpenClosePostingPeriodsId(Integer.parseInt(request.getParameter("openClosePostingPeriodsId" + i)));	
					bean.setToAccountNo(Integer.parseInt(request.getParameter("toAccountNo" + i)));	
					bean.setFromPeriod(Integer.parseInt(request.getParameter("fromPeriod" + i)));
					bean.setFromFiscalYear(Integer.parseInt(request.getParameter("fromFiscalYear" + i)));
					bean.setToPeriod(Integer.parseInt(request.getParameter("toPeriod" + i)));
					bean.setToFiscalYear(Integer.parseInt(request.getParameter("toFiscalYear" + i)));
					bean.setFromPeriod1(Integer.parseInt(request.getParameter("fromPeriod1" + i)));			
					bean.setFromFiscalYear1(Integer.parseInt(request.getParameter("fromFiscalYear1" + i)));
					bean.setToPeriod1(Integer.parseInt(request.getParameter("toPeriod1" + i)));
					bean.setToFiscalYear1(Integer.parseInt(request.getParameter("toFiscalYear1" + i)));
					bean.setGeneratedBy(genBy);
					util.update(bean);
				}
			}			
			request.setAttribute("status","Successfully Updated Open Close Posting Periods.");		
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
}