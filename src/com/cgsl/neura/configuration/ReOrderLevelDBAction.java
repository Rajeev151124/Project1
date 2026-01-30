package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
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

import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.ReOrderLevelTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.autoPoIndentVO;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class ReOrderLevelDBAction extends DispatchAction{
	ReOrderLevelDAO dao     			=    new ReOrderLevelDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(ServicePackageRateDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf		     =	new SimpleDateFormat("yyyy-MM-dd");
	
	@SuppressWarnings("rawtypes")
	public ActionForward saveReOrderLevel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		ReOrderLevelTbl bean		=  	null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				boolean saveFlag 					=	true;
				MsMatServiceHeaderSpTbl msht 		=	null;
				MasterStoreTbl mst					=	null;
				synchronized (this) {
					String materialServiceSpId = "";
					bean	=	new 	ReOrderLevelTbl();
					if(request.getParameter("materialServiceSpId") != null && !request.getParameter("materialServiceSpId").equals("")) {
						materialServiceSpId = request.getParameter("materialServiceSpId");
						msht 			=	new MsMatServiceHeaderSpTbl();
						msht.setMaterialServiceSpId(request.getParameter("materialServiceSpId"));
						bean.setMsMatServiceHeaderSpTbl(msht);
						
						ArrayList<ReOrderLevelTbl> plist	=  	dao.checkAvailableForReorderSave(bean,materialServiceSpId);
						if(plist.size()>0){
						Iterator it		=	plist.iterator();
						while (it.hasNext()) {
								saveFlag	=	false;
								request.setAttribute("status","Reorder Level Details Already Exist");
								break;
							 }
							}else{
					for(int i=1;i<=totRows;i++) {
						if(request.getParameter("storeId"+i) != null && !request.getParameter("storeId"+i).equals("")) {
							mst 			=	new MasterStoreTbl();
							mst.setStoreId(Integer.parseInt(request.getParameter("storeId"+i)));
							bean.setMasterStoreTbl(mst);
						}
						if(request.getParameter("minQty"+i) != null && !request.getParameter("minQty"+i).equals("")) {
							bean.setMinQty(Integer.parseInt(request.getParameter("minQty"+i)));
						}
						if(request.getParameter("maxQty"+i) != null && !request.getParameter("maxQty"+i).equals("")) {
							bean.setMaxQty(Integer.parseInt(request.getParameter("maxQty"+i)));
						}
						if(request.getParameter("fromDate"+i) != null && !request.getParameter("fromDate"+i).equals("")) {
							bean.setFromDate(formatter.parse(request.getParameter("fromDate"+i)));
						}
						if(request.getParameter("toDate"+i) != null && !request.getParameter("toDate"+i).equals("")) {
							bean.setToDate(formatter.parse(request.getParameter("toDate"+i)));
						}
						
						HttpSession session			    =	request.getSession(false);
						UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
						java.util.Date resultdate 	    =	new java.util.Date();
						
						bean.setGeneratedBy(genBy);
						bean.setGeneratedDateTime(resultdate);
						bean.setDeleteFlag("0");
						
						if (saveFlag) {
							saveFlag			 =	dao.save(bean);
							if(saveFlag) {    
								request.setAttribute("status","Reorder Level Details Created Successfully");
							} else {
								request.setAttribute("status","Failed To Create Reorder Level Details");
							}
						}
					}//for end
					 }//else end
					
					}
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward searchReOrderLevel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchReOrderLevel(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				//materialServiceSpId
				if(l[0] != null) {
					row.add(new JsonPrimitive(l[0].toString()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//material desc
				if(l[1] != null) {
					row.add(new JsonPrimitive(l[1].toString()));
				} else {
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

	public ActionForward displayReOrderLevel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<ReOrderLevelTbl> list	=	new ArrayList<ReOrderLevelTbl>();
			if(request.getParameter("materialServiceSpId") != null && !request.getParameter("materialServiceSpId").equals("")) {
				list	=	(ArrayList<ReOrderLevelTbl>)dao.getReOrderLevelDetails(request.getParameter("materialServiceSpId"));
			}
			request.setAttribute("formBeanList", list);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	@SuppressWarnings("rawtypes")
	public ActionForward updateReOrderLevel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		ReOrderLevelTbl bean		=  	null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				boolean updateFlag 					=	false;
				MsMatServiceHeaderSpTbl msht 		=	null;
				MasterStoreTbl mst					=	null;
				synchronized (this) {
					for(int i=1;i<=totRows;i++) {
						bean	=	new ReOrderLevelTbl();
						if(request.getParameter("reOrderLevelId"+i) != null && !request.getParameter("reOrderLevelId"+i).equals("")) {
							bean = (ReOrderLevelTbl)util.getObject("ReOrderLevelTbl", "reOrderLevelId", request.getParameter("reOrderLevelId"+i), 0, 0l);
							bean.setReOrderLevelId(Integer.parseInt(request.getParameter("reOrderLevelId"+i)));
						}
						if(request.getParameter("materialServiceSpId") != null && !request.getParameter("materialServiceSpId").equals("")) {
							msht 			=	new MsMatServiceHeaderSpTbl();
							msht.setMaterialServiceSpId(request.getParameter("materialServiceSpId"));
							bean.setMsMatServiceHeaderSpTbl(msht);
						}
						
						if(request.getParameter("storeId"+i) != null && !request.getParameter("storeId"+i).equals("")) {
							mst 			=	new MasterStoreTbl();
							mst.setStoreId(Integer.parseInt(request.getParameter("storeId"+i)));
							bean.setMasterStoreTbl(mst);
						}
						if(request.getParameter("minQty"+i) != null && !request.getParameter("minQty"+i).equals("")) {
							bean.setMinQty(Integer.parseInt(request.getParameter("minQty"+i)));
						}
						if(request.getParameter("maxQty"+i) != null && !request.getParameter("maxQty"+i).equals("")) {
							bean.setMaxQty(Integer.parseInt(request.getParameter("maxQty"+i)));
						}
						if(request.getParameter("fromDate"+i) != null && !request.getParameter("fromDate"+i).equals("")) {
							bean.setFromDate(formatter.parse(request.getParameter("fromDate"+i)));
						}
						if(request.getParameter("toDate"+i) != null && !request.getParameter("toDate"+i).equals("")) {
							bean.setToDate(formatter.parse(request.getParameter("toDate"+i)));
						}
						
						HttpSession session			    =	request.getSession(false);
						UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
						
						if(bean.getReOrderLevelId()!=null && !bean.getReOrderLevelId().equals("")){
							
							String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
							long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
							java.util.Date resultdate 	    =	new java.util.Date(serverTime);
							
							bean.setUpdatedBy(genBy);
							bean.setUpdatedDateTime(resultdate);
							bean.setDeleteFlag("0");
							
								updateFlag						    =	util.update(bean);
								
								if(updateFlag) {
											request.setAttribute("status","Reorder Level Details Updated Successfully");
								} else {
									request.setAttribute("status","Failed To Update Reorder Level Details");
								}
						}else {//Save in Updation
							boolean saveFlag	=	false;
							
							ArrayList<ReOrderLevelTbl> plist	=  	dao.checkAvailableForReorderUpdate(bean);
							
							Iterator it		=	plist.iterator();
							boolean flag 	=	true;
							while (it.hasNext()) {
									flag	=	false;
									request.setAttribute("status","Reorder Level Details Already Exist");
									break;
							}
							if (flag) {
								String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
								long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
								java.util.Date resultdate 	    =	new java.util.Date(serverTime);
								
								bean.setGeneratedBy(genBy);
								bean.setGeneratedDateTime(resultdate);
								
								saveFlag			 =	dao.save(bean);
								if(saveFlag) {
									request.setAttribute("status","Reorder Level Details Updated Successfully");
								} else {
									request.setAttribute("status","Failed To Update Reorder Level Details");
								}
							}
						}
					}//for end
			}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ActionForward SearchReOrderLevelCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		String storeId             = "";
		String materialServiceSpId			  =	"";
		Date fromDate			  = null;
		Date toDate			  = null;
		String minQty               = "";
		String maxQty               = "";
		
		ArrayList<ReOrderLevelTbl> list  =	new ArrayList();
		try{
			if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
				   storeId		  =	request.getParameter("storeId");
			}
			if(request.getParameter("materialServiceSpId")!=null && !request.getParameter("materialServiceSpId").equals("")){
				materialServiceSpId		  =	request.getParameter("materialServiceSpId");
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate		  =	formatter.parse(request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				toDate		  =	formatter.parse(request.getParameter("toDate"));
			}
			if(request.getParameter("minQty")!=null && !request.getParameter("minQty").equals("")){
				minQty	  =	request.getParameter("minQty");
			}
			if(request.getParameter("maxQty")!=null && !request.getParameter("maxQty").equals("")){
				maxQty		  =	request.getParameter("maxQty");
			}
			
			list        =      dao.reOrderLevelCheckList(storeId,materialServiceSpId,fromDate,toDate,minQty,maxQty);
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
				request.setAttribute("selectedDate", fromDate);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	public ActionForward saveAutoPo(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		autoPoIndentVO bean		=  	null;
		ArrayList<autoPoIndentVO>	al	= new ArrayList<autoPoIndentVO>();
		HttpSession session			    =	request.getSession(false);
		UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
		long serverTime 			    =	System.currentTimeMillis();
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				synchronized (this) {
					
						if(totRows != 0) {
						for(int i=1;i<=totRows;i++) {
							bean	=	new 	autoPoIndentVO();
							if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
								
								if(request.getParameter("materialId"+i) != null && !request.getParameter("materialId"+i).equals("")) {
									bean.setMaterialServiceSpId(request.getParameter("materialId"+i));
								}
								if(request.getParameter("materialDesc"+i) != null && !request.getParameter("materialDesc"+i).equals("")) {
									bean.setMaterialDesc(request.getParameter("materialDesc"+i));
								}
								if(request.getParameter("uom"+i) != null && !request.getParameter("uom"+i).equals("")) {
									bean.setUomDesc(request.getParameter("uom"+i));
								}
								if(request.getParameter("actualQty"+i) != null && !request.getParameter("actualQty"+i).equals("")) {
									bean.setTotInventoryQty(request.getParameter("actualQty"+i));
								}
								if(request.getParameter("minQty"+i) != null && !request.getParameter("minQty"+i).equals("")) {
									bean.setMinQtyInReOrder(request.getParameter("minQty"+i));
									int a=0;
									int b=0;
									int c=0;
									a=Integer.parseInt(request.getParameter("minQty"+i));
									b=Integer.parseInt(request.getParameter("actualQty"+i));
									c=a-b;
									bean.setReqQtyCalu(c);
								}
								bean.setLocationId(request.getParameter("location"));
								bean.setStoreId(request.getParameter("store"));
								al.add(bean);
								}
							}
						}
					}
				}
			if(al!=null && al.size()>0){
				request.setAttribute("autoListOfPoItems",al);
				request.setAttribute("autoPoUserName",genBy);
				request.setAttribute("autoPoGenDate",resultdate);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("poRedirect");
	}
}
