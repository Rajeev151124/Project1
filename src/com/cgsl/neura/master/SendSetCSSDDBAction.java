package com.cgsl.neura.master;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.CssdSendSetDetailsTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


@SuppressWarnings({"unchecked"})

public class SendSetCSSDDBAction extends DispatchAction{
	SendSetCSSDDAO dao     				=   new SendSetCSSDDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(SendSetCSSDDBAction.class);
	//pallavi
	public ActionForward saveSendSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Date date                                   = 	new Date();
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String currentDate                          = 	sdf.format(date);
			CssdSendSetDetailsTbl cssdsend				=	new CssdSendSetDetailsTbl() ;
			MasterSetTbl			msset				=	new MasterSetTbl();
			MasterNursingStationTbl		msfromstr			=	new MasterNursingStationTbl();
			MasterSterilizationTbl  msteril				=	new MasterSterilizationTbl();
			String setName								= 	"";
			String setId								= 	"";
			int deptId								= 	0;
			String typeSterilization					=	"";
			String quantity								=	"";
			String comments								=	"";
			String sentBy								=	"";
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(currentDate!=null && currentDate!=""){
				cssdsend.setDateOfRequest(sdf.parse(currentDate));	
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				setName = request.getParameter("setName");
				msset.setSetDesc(setName);
				cssdsend.setMasterSetTbl(msset);
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				msset.setSetId(Long.parseLong(setId));
				cssdsend.setMasterSetTbl(msset);
			}
			if(request.getParameter("departmentName")!=null && !request.getParameter("departmentName").equals("")){
				deptId = Integer.parseInt(request.getParameter("departmentName"));
				msfromstr.setNursingStationId(deptId);
				cssdsend.setMasterNursingStationTbl(msfromstr);
			}
			
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				cssdsend.setSendSetId(Long.parseLong(request.getParameter("sendsetId")));
			}
			if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
				typeSterilization = request.getParameter("typeSterilization");
				msteril.setSterlId(Long.parseLong(typeSterilization));
				cssdsend.setMasterSterilizationTbl(msteril);
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				quantity = request.getParameter("quantity");
				cssdsend.setRequestQty(Long.parseLong(quantity));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				comments = request.getParameter("comments");    //sohaib
				String newcom=comments.replaceAll("\\s+", " ");
				cssdsend.setComments(newcom);
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				sentBy = request.getParameter("loginBy");
				cssdsend.setSentBy(sentBy);
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				cssdsend.setBatchNo(request.getParameter("batchNo"));
			}
			cssdsend.setStatus("Pending");
			cssdsend.setCaptureFrom("SendSet");
			cssdsend.setIsExpired((byte)0);
			cssdsend.setGeneratedBy(genBy);
			cssdsend.setGeneratedDate(new Date(System.currentTimeMillis()));
			 boolean update = util.save(cssdsend);
			 if(update) {
	        request.setAttribute("status","Successfully SendSet Cssd Details Saved ");
					return mapping.findForward("success");
				}
			 else {
				request.setAttribute("status","Transaction Failed");
			}
			return mapping.findForward("failure");
		}catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		}
	
	//shravani
	
	public ActionForward resendSet(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			CssdSendSetDetailsTbl sendbean		=   null;
			boolean update 					=   false;
		
			if(request.getParameter("sendSetId")!=null && !request.getParameter("sendSetId").equals("")){
				//indentbean.setIndentHeaderId(Long.parseLong(request.getParameter("indentHeaderId")));
				sendbean		= (CssdSendSetDetailsTbl) util.getObject("CssdSendSetDetailsTbl", "sendSetId", "", 0, Long.parseLong(request.getParameter("sendSetId")));
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					sendbean.setSentBy(request.getParameter("loginBy"));
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					String comments = request.getParameter("comments");    //sohaib
					String newcom=comments.replaceAll("\\s+", " ");
					sendbean.setComments(newcom);
				}
				sendbean.setStatus("Resent");
				update = util.update(sendbean);
				if(update){
					request.setAttribute("status","Successfully  Resent");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
			return mapping.findForward("success");
		}
	
	 public ActionForward searchCssdMaterials(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 
         Collection<Object[]> list	=	new ArrayList<Object[]>();
         String setId		=	request.getParameter("setId");
         String setCode		=	request.getParameter("setCode");
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchCssdMaterilas(setId,setCode,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
				list					=	ep.getObjects();
				int iTotalRecords; 
				int iTotalDisplayRecords;
				JsonArray data 			= 	new JsonArray(); 
				iTotalRecords 			= 	ep.getPageCount();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					int k=1;
					for(Object[] ed : list) {
						JsonArray row 	= 	new JsonArray();
						//sno
						row.add(new JsonPrimitive(k));
						//item desc
						if(ed[0]!=null && !ed[0].equals("")){
							row.add(new JsonPrimitive(ed[0].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						// reference
						if(ed[1]!=null && !ed[1].equals("")){
							row.add(new JsonPrimitive(ed[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//quality
						if(ed[2]!=null){
							row.add(new JsonPrimitive(ed[2].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
						k++;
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
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
				}
      }

	 public ActionForward saveDecontamination(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try{
				Date date                                   = 	new Date();
				SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				String currentDate                          = 	sdf.format(date);
				CssdSendSetDetailsTbl cssdsend				=	new CssdSendSetDetailsTbl() ;
				MasterSetTbl			msset				=	new MasterSetTbl();
				MasterNursingStationTbl		msfromstr			=	new MasterNursingStationTbl();
				String setName								= 	"";
				String setId								= 	"";
				int deptId								= 	0;
				String typeSterilization					=	"";
				String quantity								=	"";
				String comments								=	"";
				String sentBy								=	"";
				HttpSession session							=	request.getSession(false);
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(currentDate!=null && currentDate!=""){
					cssdsend.setDateOfRequest(sdf.parse(currentDate));	
				}
				if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
					setName = request.getParameter("setName");
					cssdsend.setSetName(setName);
				}
				if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
					setId = request.getParameter("setId");
					msset.setSetId(Long.parseLong(setId));
					cssdsend.setMasterSetTbl(msset);
				}
				if(request.getParameter("departmentName")!=null && !request.getParameter("departmentName").equals("")){
					deptId = Integer.parseInt(request.getParameter("departmentName"));
					msfromstr.setNursingStationId(deptId);
					cssdsend.setMasterNursingStationTbl(msfromstr);
				}
				if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
					typeSterilization = request.getParameter("typeSterilization");
					cssdsend.setTypeOfSterilization(typeSterilization);
				}
				if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
					quantity = request.getParameter("quantity");
					cssdsend.setRequestQty(Long.parseLong(quantity));
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments = request.getParameter("comments");
					cssdsend.setComments(comments);
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					sentBy = request.getParameter("loginBy");
					cssdsend.setSentBy(sentBy);
				}
				cssdsend.setStatus("Pending");
				 boolean update = util.save(cssdsend);
				 if(update) {
		        request.setAttribute("status","Successfully SendSet Cssd Details Saved ");
						return mapping.findForward("success");
					}
				 else {
					request.setAttribute("status","Sterilization Group Already Exist");
				}
				return mapping.findForward("failure");
			}catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
			}
	 
}