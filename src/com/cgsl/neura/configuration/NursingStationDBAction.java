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
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})

	public class NursingStationDBAction extends DispatchAction {
		org.apache.log4j.Logger log = Logger.getLogger(NursingStationDBAction.class);
		NursingStationDAO nudao =    new NursingStationDAO();
		Utility util			= 	 Utility.getInstance();
		public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			try{
				MasterNursingStationTbl bean		=			(MasterNursingStationTbl)form;
				TokenProcessor tp					=			TokenProcessor.getInstance();
				MasterFloorTbl floor 				= 	new 	MasterFloorTbl();
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					floor.setFloorId(Integer.parseInt(request.getParameter("floorId")));
					bean.setMasterFloorTbl(floor);
				}
				
				if(tp.isTokenValid(request,true)) {
					boolean flag1 = false;//deleted condition for restricting 2 nursing stations on Dec-25th-2014 (CHL people requiremnt)
					if(flag1==false){//if less than or equal to 2 nursing stations
						boolean flag = nudao.getSaveValidation(bean);
						bean.setNursingStationCode(bean.getNursingStationCode().toUpperCase());
						bean.setNursingStationDesc(bean.getNursingStationDesc().toUpperCase());
						if(flag==false){   
							request.setAttribute("status","This Nursing Station Code Record already exist");						
						}else{
							bean.setNursingStationCode(bean.getNursingStationCode().toUpperCase());
							bean.setNursingStationDesc(bean.getNursingStationDesc().toUpperCase());
							util.save(bean);
							request.setAttribute("status","Nursing Station Code created successfully "+ bean.getNursingStationCode());		
						}
					}else{//More than 2 nursing stations
						request.setAttribute("status","Each Floor Can not Allow More Than 2 Nursing Stations");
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

	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterNursingStationTbl> nurseCodeList		=	new ArrayList<MasterNursingStationTbl>();
		JQueryDataTableParamModel param 						= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nudao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		nurseCodeList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
				
				for(MasterNursingStationTbl c : nurseCodeList){
					JsonArray row = new JsonArray();
						row.add(new JsonPrimitive(c.getNursingStationId()));
					if(c.getNursingStationCode() !=null ){
						row.add(new JsonPrimitive(c.getNursingStationCode().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getNursingStationDesc() !=null ){
						row.add(new JsonPrimitive(c.getNursingStationDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterFloorTbl() !=null && c.getMasterFloorTbl().getFloorDesc() !=null ){
						row.add(new JsonPrimitive(c.getMasterFloorTbl().getFloorDesc().toUpperCase()));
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
				//e.printStackTrace();
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterNursingStationTbl bean			=	(MasterNursingStationTbl)form;
		String nursingStationId							=	request.getParameter("nursingStationId");
		ArrayList arrayList 	=	util.tableDetails("MasterNursingStationTbl", "nursingStationId",nursingStationId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(MasterNursingStationTbl)it.next();
		}
		request.setAttribute("nurseCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterNursingStationTbl 	nurseBean		=	(MasterNursingStationTbl)form;
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList oldList					=	new ArrayList();
				ArrayList newList					=	new ArrayList();
				String nursingStationId             =   request.getParameter("nursingStationId");
				nurseBean.setNursingStationId(Integer.parseInt(nursingStationId));
				MasterFloorTbl floor 				= 	new MasterFloorTbl();
				nurseBean.setNursingStationCode(nurseBean.getNursingStationCode().toUpperCase());
				nurseBean.setNursingStationDesc(nurseBean.getNursingStationDesc().toUpperCase());
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					floor.setFloorId(Integer.parseInt(request.getParameter("floorId")));
					nurseBean.setMasterFloorTbl(floor);
				}
				String document_ID                      =   nurseBean.getNursingStationCode();  
				Object[] bean							=	nudao.getMasterRSCTblDetailsAudit(document_ID);
				ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterNursingStationTbl.class);
				oldList 								= 	util.getValuesByTableName("MasterNursingStationTbl",bean,hibernateMetadata);	
				boolean isUpdate 						=	util.update(nurseBean);
				if(isUpdate) {
					Object[] bean1						=	nudao.getMasterRSCTblDetailsAudit(document_ID);
					newList 							= 	util.getValuesByTableName("MasterNursingStationTbl",bean1,hibernateMetadata);
					ArrayList updateList				=	new ArrayList();			
					int length							=	0;
					if(oldList.size()>=newList.size()) {
						length							=	oldList.size();
					}if(oldList.size()<newList.size()) {
						length							=	newList.size();
					}
					AuditHeaderConfigTbl  audit =  new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList			=	(ArrayList)oldList.get(j);
						ArrayList newtableList			=	(ArrayList)newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(document_ID);
							UserProfilesTbl user=null;
							HttpSession userSession				=	request.getSession(false);
							if(userSession.getAttribute("LoginUser")!=null){
								user							=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
						util.updateAudit(audit,updateList,request,"master_nursing_station_tbl");
					}
					request.setAttribute("status","Nursing Station Updated successfully with Code : "+ nurseBean.getNursingStationCode());
				}else{
					request.setAttribute("status","Failed To Update Nursing Station");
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
}