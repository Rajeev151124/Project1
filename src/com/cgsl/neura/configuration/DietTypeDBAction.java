package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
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
import com.cgsl.neura.bean.MasterDietGrpTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterItemDietTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked",	"rawtypes","unlikely-arg-type"})
public class DietTypeDBAction extends DispatchAction {	
	DietTypeDAO dao     					=   new DietTypeDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DietTypeDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd-MM-yyyy");
	SimpleDateFormat sdf 	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfP 	=	new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * Save Diet type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterDietTypeTbl bean				=  	(MasterDietTypeTbl) form;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterDietTypeTbl> list	=  	dao.checkAvailable(bean);
			bean.setDietTypeCode(bean.getDietTypeCode().toUpperCase());
			bean.setDietTypeDesc(bean.getDietTypeDesc().toUpperCase());
			if(list.size() == 0) {
				if(request.getParameter("breakfast")!=null && request.getParameter("breakfast").equalsIgnoreCase("on")){
					bean.setIsBreakFast((byte)1);
				}else
					bean.setIsBreakFast((byte)0);
				
				if(request.getParameter("Status")!=null && request.getParameter("Status").equals("active")){
					bean.setActiveStatus((byte)1);
				}else{
					bean.setActiveStatus((byte)0);
				}
				boolean saveFlag			=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Diet Type Created Successfully With Code: "+bean.getDietTypeCode());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Diet Type Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	
	/**
	 * Save Diet item.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterItemDietTbl bean				=  	(MasterItemDietTbl) form;  
		MasterDietGrpTbl  bean1    =   null;
		boolean saveFlag = false;
		try{
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				boolean flag 	=	true;
				bean.setGeneratedBy(genBy);
				String itemCode="";
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDate(null);
				if(request.getParameter("itemCode")!=null && !request.getParameter("itemCode").equals("")){
					bean.setItemCode(request.getParameter("itemCode").toUpperCase());
					itemCode = request.getParameter("itemCode").toUpperCase();
				}
				
				if(request.getParameter("itemDesc")!=null && !request.getParameter("itemDesc").equals("")){
					bean.setItemDesc(request.getParameter("itemDesc").toUpperCase());
				}
				if(request.getParameter("dietGroup")!=null && !request.getParameter("dietGroup").equals("")){
					bean1    =   new MasterDietGrpTbl();
					bean1.setDietGrpId(Integer.parseInt(request.getParameter("dietGroup")));
				}
				bean.setMasterDietGroupTbl(bean1);
				MasterItemDietTbl m =(MasterItemDietTbl)util.getObject("MasterItemDietTbl", "itemCode", itemCode, 0, 0l);
				if(m!=null) {
					flag =false;
				}
				if(flag) {
				ArrayList<MasterItemDietTbl> plist = dao.checkRecordAvailability(bean);
				    Iterator it		=	plist.iterator();
					while (it.hasNext()) {
							flag	=	false;
							request.setAttribute("status","Service Package Rate Details Already Exist");
							break;
					}
				}
				if(flag){
			      saveFlag			=	util.save(bean);
					if(saveFlag) {
						request.setAttribute("status","Diet Item Created Successfully With Code: "+bean.getItemDietId());
						return mapping.findForward("success");
					}
				  } else {
					request.setAttribute("status","Diet item already exist");
				  }
				request.setAttribute("DietItemId",bean.getItemDietId());
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
	
	/**
	 * Search Diet Type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterDietTypeTbl> list				=	new ArrayList<MasterDietTypeTbl>();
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
			
			for(MasterDietTypeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getDietTypeId()));
				row.add(new JsonPrimitive(l.getDietTypeCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getDietTypeDesc().toUpperCase()));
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
	 * Display Diet Types.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String dietTypeId								=	 request.getParameter("dietTypeId");
		if(dietTypeId != null && dietTypeId != "") {
			ArrayList<MasterDietTypeTbl> list			=	dao.display(Integer.parseInt(dietTypeId));
			Iterator<MasterDietTypeTbl> it				=	list.iterator();
			while(it.hasNext()) {
				MasterDietTypeTbl vo						=	(MasterDietTypeTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Display Diet Types.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String dietItemId								=	 request.getParameter("itemDietId");
		if(dietItemId != null && dietItemId != "") {
			ArrayList<MasterItemDietTbl> list			=	dao.displayItem(Long.parseLong(dietItemId));
			Iterator<MasterItemDietTbl> it				=	list.iterator();
			while(it.hasNext()) {
				MasterItemDietTbl vo						=	(MasterItemDietTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the Diet type.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterDietTypeTbl dietTypeBean				=	(MasterDietTypeTbl)form;
		TokenProcessor tp							=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterDietTypeTbl> list	=  	dao.checkAvailable(dietTypeBean);
			if(list.size() == 0) {

			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String dietTypeId           			=   request.getParameter("dietTypeId");
			dietTypeBean.setDietTypeId(Integer.parseInt(dietTypeId));
			String document_ID                      =   dietTypeBean.getDietTypeCode();  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterDietTypeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterDietTypeTbl",bean,hibernateMetadata);	
			if(request.getParameter("breakfast")!=null && request.getParameter("breakfast").equalsIgnoreCase("on")){
				dietTypeBean.setIsBreakFast((byte)1);
			}else{
				dietTypeBean.setIsBreakFast((byte)0);
			}
			
			if(request.getParameter("Status")!=null && request.getParameter("Status").equals("active")){
				dietTypeBean.setActiveStatus((byte)1);
			}else{
				dietTypeBean.setActiveStatus((byte)0);
			}
			dietTypeBean.setDietTypeCode(dietTypeBean.getDietTypeCode().toUpperCase());
			dietTypeBean.setDietTypeDesc(dietTypeBean.getDietTypeDesc().toUpperCase());
			boolean isUpdate 						=	util.update(dietTypeBean);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterDietTypeTbl",bean1,hibernateMetadata);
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
					util.updateAudit(audit,updateList,request,"master_diet_type_tbl");
				}
				request.setAttribute("status","Diet Type Updated successfully with Code : "+ dietTypeBean.getDietTypeCode());
			}
			}
			else {
				request.setAttribute("status","Diet Type Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward updateItem(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterItemDietTbl bean			   =  	(MasterItemDietTbl) form;
			MasterDietGrpTbl  bean1            =  null;
			boolean dublicateFlag    = true;
			String itemId										=	request.getParameter("itemDietId");
			String itemDesc										=	request.getParameter("itemDesc");
			String itemCode										=	request.getParameter("itemCode");
			MasterItemDietTbl midt = (MasterItemDietTbl)util.getObject("MasterItemDietTbl", "itemDietId", itemId.toString(), 0, 0l);//Ashok
			if(request.getParameter("dietGroup")!=null && !request.getParameter("dietGroup").equals("")){
				
				bean1    =   new MasterDietGrpTbl();
				bean1.setDietGrpId(Integer.parseInt(request.getParameter("dietGroup").toUpperCase()));
				
			}
			bean.setMasterDietGroupTbl(bean1);
			
			bean.setItemDesc(bean.getItemDesc().toUpperCase());
			ArrayList<MasterItemDietTbl> plist = dao.checkRecordAvailability(bean);
			Iterator it		=	plist.iterator();
			boolean flag 	=	true;
			while (it.hasNext()) {
					flag	=	false;
					request.setAttribute("status","Service Package Rate Details Already Exist");
					break;
				
			}
				if(flag ) {			
					HttpSession userSession					=	request.getSession(false);
					UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
					String genBy1				=	user.getUserName()+"-"+genBy;
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					//Added By Ashok
					String generate=midt.getGeneratedBy();
					bean.setGeneratedBy(generate);
					java.util.Date generateDate=midt.getGeneratedDate();
					bean.setGeneratedDate(generateDate);
					bean.setUpdatedBy(genBy1);
					bean.setUpdatedDate(resultdate);
					if(request.getParameter("itemCode")!=null && !request.getParameter("itemCode").equals(""))
					{
						bean.setItemCode(request.getParameter("itemCode").toUpperCase());
					}
					if(request.getParameter("itemDesc")!=null && !request.getParameter("itemDesc").equals(""))
					{
					bean.setItemDesc(request.getParameter("itemDesc").toUpperCase());
					}
					if(request.getParameter("dietGroup")!=null && !request.getParameter("dietGroup").equals("")){
						bean1    =   new MasterDietGrpTbl();
						bean1.setDietGrpId(Integer.parseInt(request.getParameter("dietGroup").toUpperCase()));
					}
					bean.setMasterDietGroupTbl(bean1);
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Diet Item Updated Successfully With diet Item Id: "+bean.getItemDietId());
					}else{
						request.setAttribute("status","Diet Item Failed TO Update");
					}
				} else {
					request.setAttribute("status","Diet item already exist");
				}
				return mapping.findForward("failure");
			}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	
	public ActionForward searchDietItems(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterItemDietTbl> storeList									=	new ArrayList<MasterItemDietTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDietItem(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		storeList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MasterItemDietTbl l : storeList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(l.getItemDietId()));
				if(l.getItemCode()!=null){
					row.add(new JsonPrimitive(l.getItemCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemDesc()!=null){
					row.add(new JsonPrimitive(l.getItemDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterDietGroupTbl().getDietGrpDesc()!=null){
					
					row.add(new JsonPrimitive(l.getMasterDietGroupTbl().getDietGrpDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(formatter.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(formatter.format(l.getUpdatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * To Reset the Diet Type.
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