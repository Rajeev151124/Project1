package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.text.DateFormat;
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
import org.hibernate.Session;

import com.cgsl.neura.bean.CssdRequestDetailsTbl;
import com.cgsl.neura.bean.CssdSendSetDetailsTbl;
import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.bean.DecontaminationZoneTbl;
import com.cgsl.neura.bean.EtoProcessingZoneTbl;
import com.cgsl.neura.bean.InspectionAssemblyZoneTbl;
import com.cgsl.neura.bean.MasterCleaningTbl;
import com.cgsl.neura.bean.MasterIndicatorsTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterPackagingTbl;
import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.bean.ProcessingAutoclaveTbl;
import com.cgsl.neura.bean.ProcessingAutoclaverecentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class CssdWLDBAction extends DispatchAction {
	
		CssdWLDAO  dao  			= 	new CssdWLDAO();
		Utility	util				=	Utility.getInstance();
		org.apache.log4j.Logger log	=	Logger.getLogger(CssdWLDBAction.class);
		DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
	 public ActionForward searchCssdWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			Date fromDate				=	null;
			Date toDate					=	null;
			String setName				=	"";
			Long setId					=	0l;
			String setCode1				=	"";
			String deptId 				= 	"";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate1 = request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				toDate1 = request.getParameter("toDate");
			}
			if(request.getParameter("setName1")!=null && !request.getParameter("setName1").equals("")){
				setName = request.getParameter("setName1");
			}
			if(request.getParameter("setId1")!=null && !request.getParameter("setId1").equals("")){
				setId =Long.parseLong( request.getParameter("setId1"));
			}
			if(request.getParameter("setCode1")!=null && !request.getParameter("setCode1").equals("")){
				setCode1 =request.getParameter("setCode1");
			}
			if(request.getParameter("deptId1")!=null && !request.getParameter("deptId1").equals("")){
				deptId = request.getParameter("deptId1");
			}
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
			EntityWithPageCount ep	=	dao.searchCssdWL(fromDate,toDate,setName,setId,setCode1,deptId,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(Object[] ed : list) {
						JsonArray row 	= 	new JsonArray();
						//DeptName
						if(ed[0]!=null && !ed[0].equals("")){
							row.add(new JsonPrimitive(ed[0].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Name
						if(ed[1]!=null && !ed[1].equals("")){
							row.add(new JsonPrimitive(ed[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Id
						if(ed[2]!=null && !ed[2].equals("")){
							row.add(new JsonPrimitive(ed[2].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(ed[9]!=null && !ed[9].equals("")){
							row.add(new JsonPrimitive(ed[9].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Quantity
						if(ed[3]!=null && !ed[3].equals("")){
							row.add(new JsonPrimitive(ed[3].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//RequestBy
						if(ed[4]!=null && !ed[4].equals("")){
							row.add(new JsonPrimitive(ed[4].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//D&T Request
						if(ed[5]!=null && !ed[5].equals("")){
							row.add(new JsonPrimitive(sdf.format(ed[5])));
						}else{
							row.add(new JsonPrimitive(""));
						}
						// date if issue
						if(ed[6]!=null && !ed[6].equals("")){
							row.add(new JsonPrimitive(sdf.format(ed[6])));
						}else{
							row.add(new JsonPrimitive(""));
						} 
						//Status
						if(ed[7]!=null && !ed[7].equals("")){
							row.add(new JsonPrimitive(ed[7].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//requestId
						if(ed[8]!=null && !ed[8].equals("")){
							row.add(new JsonPrimitive(ed[8].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//check Flag
						if(ed[10]!=null && !ed[10].equals("")){
							row.add(new JsonPrimitive(ed[10].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//issued quantity
						if(ed[11]!=null && !ed[11].equals("")){
							row.add(new JsonPrimitive(ed[11].toString()));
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			} 
		}
	
		//ashok
	public ActionForward searchRejectedSets(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		String setName 			=	"";
		Long setId 				=	0l;
		String setCode3 		=	"";
		String deptId3 ="";
		String status = "";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("setName3")!=null && !request.getParameter("setName3").equals("")){
			setName = request.getParameter("setName3");
		}
		if(request.getParameter("setId3")!=null && !request.getParameter("setId3").equals("")){
			setId = Long.parseLong(request.getParameter("setId3"));
		}
		if(request.getParameter("setCode3")!=null && !request.getParameter("setCode3").equals("")){
			setCode3 = request.getParameter("setCode3");
		}
		if(request.getParameter("deptId3")!=null && !request.getParameter("deptId3").equals("")){
			deptId3 = request.getParameter("deptId3");
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchRejectedSets(fromDate, toDate,setName,setId,setCode3,deptId3,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				
				//departmentName
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//set Name
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Set ID
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//set Code
				if(ed[10]!=null && !ed[10].equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//request ID
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Quantity
				if(ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//RejectedBy
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Reason
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Date of req
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[7])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//steriliztn
				if(ed[8]!=null && !ed[8].equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Status
				if(ed[9]!=null && !ed[9].equals("")){
					row.add(new JsonPrimitive(ed[9].toString()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//rajababu
	public ActionForward displayRequestCssd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String buttonText = "";
		try{
			ArrayList<CssdRequestDetailsTbl> list		=	new ArrayList<CssdRequestDetailsTbl>();
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				list = util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
				if(list!=null && list.size()>0){
					for (CssdRequestDetailsTbl bean : list) {
						if(bean.getStatus()!=null){
							buttonText = bean.getStatus();
						}
					}
				}
			}
			request.setAttribute("requestCssdDisplay", list);
			request.setAttribute("buttonText",buttonText);
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("success");
		}
		return mapping.findForward("display");
	  }
	 //shravani
	public ActionForward displayDecontamination(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			ArrayList<CssdRequestDetailsTbl> reqstList = null;
			String requestFrom				= "";
			try{
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqstList = (ArrayList<CssdRequestDetailsTbl> )util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
					if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
						requestFrom = request.getParameter("requestFrom");
					}
					if(reqstList!=null && reqstList.size()>0){
						request.setAttribute("itemBean", reqstList);
					}
				}
				request.setAttribute("requestFrom",requestFrom);
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("displayDecontamination");
		}
	 //shravani
	public ActionForward displayAutoClaveProcess(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			InspectionAssemblyZoneTbl inspection =	new InspectionAssemblyZoneTbl();
			try{
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					
					ProcessingAutoclaveTbl autoClave = (ProcessingAutoclaveTbl)util.getObjectWithTwoConditions("ProcessingAutoclaveTbl", "cssdRequestDetailsTbl.requestId", request.getParameter("requestId"), "", "");
					if(autoClave!=null){
						request.setAttribute("autoclaveBean1", autoClave);
					}else{
						inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdRequestDetailsTbl.requestId",  request.getParameter("requestId"),"","");
						request.setAttribute("inspectionBean1", inspection);
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("displayAutoClaveProcess");
		}
					
	 //shravani
	 public ActionForward displayInspection(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			String batchNo = "";
			try{
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				InspectionAssemblyZoneTbl inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdRequestDetailsTbl.requestId", request.getParameter("requestId"), "", "");
				batchNo = (String)util.getSingleColumnFromTblWithTwoConditions("batchNo", "CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"), "", "");
				if(inspection!=null){
					
					request.setAttribute("inspectionBean", inspection);
				}else{
					
					DecontaminationZoneTbl decontamination = (DecontaminationZoneTbl)util.getObjectWithTwoConditions("DecontaminationZoneTbl", "cssdRequestDetailsTbl.requestId", request.getParameter("requestId"), "", "");
					request.setAttribute("decontaminationBean", decontamination);
				}
			}
			request.setAttribute("setId",request.getParameter("requestId"));
			request.setAttribute("batchNo",batchNo);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("displayInspection");
		}
	//shravani
	public ActionForward displayETOProcess(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			ArrayList<InspectionAssemblyZoneTbl> reqstList = null;
			try{
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqstList = util.tableDetails("InspectionAssemblyZoneTbl", "cssdRequestDetailsTbl.requestId", request.getParameter("requestId"));
					if(reqstList!=null && reqstList.size()>0){
						request.setAttribute("etoBean", reqstList);
					}
				}
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("displayETOProcess");
		}
	 //shravani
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
				EntityWithPageCount ep	=	dao.searchCssdMaterilas(setId,setCode, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
	 
	//shravani  decontaminationSave
	public ActionForward decontaminationSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			try{
				CssdRequestDetailsTbl reqsttbl =  new CssdRequestDetailsTbl() ;
				DecontaminationZoneTbl decntaminationbean		= null;
				MasterCleaningTbl cleaningtbl 					= new MasterCleaningTbl() ;
				MasterSetTbl msset								=	new MasterSetTbl();
				String decontId									=	"";
				String comments									="";
				boolean update 									=   false;
				HttpSession session							=	request.getSession(false);
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("decontId")!=null && !request.getParameter("decontId").equals("")){
					decontId = request.getParameter("decontId");
					decntaminationbean = (DecontaminationZoneTbl)util.getObjectWithTwoConditions("DecontaminationZoneTbl", "decontId", decontId, "", "");
				}
				if(decntaminationbean==null){
					decntaminationbean	=	new DecontaminationZoneTbl();
				}
				if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
					msset.setSetDesc(request.getParameter("setName"));
					reqsttbl.setMasterSetTbl(msset);
					decntaminationbean.setCssdRequestDetailsTbl(reqsttbl);
				}
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqsttbl.setRequestId(Long.parseLong(request.getParameter("requestId")));
					decntaminationbean.setCssdRequestDetailsTbl(reqsttbl);
				}
				if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
					msset.setSetId(Long.parseLong(request.getParameter("setId")));
					decntaminationbean.setMasterSetTbl(msset);
				}
				if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
					//cssdsend.setRequestQty(Long.parseLong(quantity));
					decntaminationbean.setQty(Long.parseLong(request.getParameter("quantity")));
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments = request.getParameter("comments");    //sohaib
					String newcomm=comments.replaceAll("\\s+", " ");
					decntaminationbean.setComments(newcomm);
				}
				if(request.getParameter("receivedBy")!=null && !request.getParameter("receivedBy").equals("")){
					decntaminationbean.setSentBy(request.getParameter("receivedBy"));
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					decntaminationbean.setOperatedBy(request.getParameter("loginBy"));
				}
				if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
					decntaminationbean.setNote(request.getParameter("note"));
				}
				if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
					decntaminationbean.setOperatedDate(sdf.parse(request.getParameter("operatedDate")));
				}
				if(request.getParameter("cleaningprocess")!=null && !request.getParameter("cleaningprocess").equals("")){
					cleaningtbl.setCleaningId(Long.parseLong(request.getParameter("cleaningprocess")));
					decntaminationbean.setMasterCleaningTbl(cleaningtbl);
				}
				if(request.getParameter("startTime")!=null && !request.getParameter("startTime").equals("")){
					decntaminationbean.setStartTime(request.getParameter("startTime"));
				}
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					decntaminationbean.setEndTime(request.getParameter("endTime"));
				}
				decntaminationbean.setGeneratedBy(genBy);
				decntaminationbean.setGeneratedDate(new Date(System.currentTimeMillis()));
				decntaminationbean.setStatus("Decontamination");
					update = util.update(decntaminationbean);
					if(update){
						CssdRequestDetailsTbl requestSet = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"), "", "");
							if(requestSet!=null){
								requestSet.setStatus("Decontamination");
								util.update(requestSet);
							}
						request.setAttribute("status","Deconaminated saved Successfully");
					}else{
						request.setAttribute("status","Transaction Failed");
					}
				}catch(Exception e){
					util.printStackTraceMessage(e);
					request.setAttribute("status","Failed To Update");
					log.error(e);
				}
				return mapping.findForward("success");
			}
//shravani  
	public ActionForward saveAutoclave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			String batchNo  						= "";
			String setId  						= "";
			String 		batchWiseQty				=	"";
			try{
				SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				SimpleDateFormat sdf1						=	new SimpleDateFormat("dd/MM/yyyy");
				MasterSetTbl			msset				=	new MasterSetTbl();
				CssdRequestDetailsTbl reqsttbl				=	new CssdRequestDetailsTbl();
				ProcessingAutoclaveTbl process				=	null;
				String requestId							=	"";
				String autoClaveId							=	"";
				String failComments							=	"";
				String bowieTickTest						=	"";
				Long quantity								=	0l;
				Date expiryDate								=	null;
				String bmsPcd								=	"";
				String biIndicator							=	"";
				String machineName							= 	"";
				String plasmaSterilization					=	"";
				String typeOfCycle							=	"";
				String autoClave							=	"";
				String loadNo								=	"";
				boolean update 								=   false;
				HttpSession session							=	request.getSession(false);
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("autoClaveId")!=null && !request.getParameter("autoClaveId").equals("")){
					autoClaveId = request.getParameter("autoClaveId");
					process = (ProcessingAutoclaveTbl)util.getObjectWithTwoConditions("ProcessingAutoclaveTbl", "autoId", autoClaveId, "", "");
				}
				if(process==null){
					process = new ProcessingAutoclaveTbl();
					if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
						msset.setSetDesc(request.getParameter("setName"));
						reqsttbl.setMasterSetTbl(msset);
						process.setCssdRequestDetailsTbl(reqsttbl);
					}if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
						requestId=request.getParameter("requestId");
						reqsttbl.setRequestId(Long.parseLong(requestId));
						process.setCssdRequestDetailsTbl(reqsttbl);
					}if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
						setId = request.getParameter("setId");
						msset.setSetId(Long.parseLong(setId));
						process.setMasterSetTbl(msset);
					}if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
						String comments = request.getParameter("comments");    //sohaib
						String newcom=comments.replaceAll("\\s+", " ");
						process.setComments(newcom);
					}if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
						process.setPerformedBy(request.getParameter("loginBy"));
					}if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
						process.setGeneratedBy(request.getParameter("loginBy"));
					}if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
						process.setNote(request.getParameter("note"));
					}if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
						batchNo = request.getParameter("batchNo");//Extra Added 
						process.setBatchNo(request.getParameter("batchNo"));
					}if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
						process.setOperatedDate(sdf.parse(request.getParameter("operatedDate")));
					}if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
						process.setGeneratedDate(sdf.parse(request.getParameter("operatedDate")));
					}if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
						expiryDate=sdf1.parse(request.getParameter("expiryDate"));
						process.setExpiryDate(expiryDate);
					}if(request.getParameter("qty")!=null && !request.getParameter("qty").equals("")){
						quantity=Long.parseLong(request.getParameter("qty"));
						process.setQty(quantity);
					}
					if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
						process.setPerformedBy(genBy);
					}
					if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
						process.setGeneratedBy(genBy);
					}
				}else{
					requestId = process.getCssdRequestDetailsTbl().getRequestId().toString();
					setId = process.getMasterSetTbl().getSetId().toString();
					batchNo = process.getBatchNo();//Extra Added 
					quantity=process.getQty();
				}
				if(request.getParameter("bowieTickTest")!=null && !request.getParameter("bowieTickTest").equals("") && request.getParameter("bowieTickTest").equalsIgnoreCase("Pass")){
					bowieTickTest = request.getParameter("bowieTickTest");
					
					process.setBowieTickTest(bowieTickTest);
				}else{
					bowieTickTest = "Fail";
					
					process.setBowieTickTest(bowieTickTest);
				}
				if(request.getParameter("bmsPcd")!=null && !request.getParameter("bmsPcd").equals("")){
					bmsPcd=request.getParameter("bmsPcd");
					process.setBmsPcd(bmsPcd);
					
				}
				else{
					bmsPcd = "Fail";
					
					process.setBmsPcd(bmsPcd);
				}
				if(request.getParameter("bIIndicator")!=null && !request.getParameter("bIIndicator").equals("")){
					biIndicator=request.getParameter("bIIndicator");
					process.setBiIndicator(biIndicator);
					
				}
				else{
					biIndicator = "Fail";
					
					process.setBiIndicator(biIndicator);
				}
				if(request.getParameter("isPass1")!=null && !request.getParameter("isPass1").equals("")){
					process.setIsPass1((byte)1);
					process.setPass1Time(new Date(System.currentTimeMillis()));
				}else{
					process.setIsPass1((byte)0);
				}
				if(request.getParameter("isPass2")!=null && !request.getParameter("isPass2").equals("")){
					process.setIsPass2((byte)1);
					process.setPass2Time(new Date(System.currentTimeMillis()));
				}else{
					process.setIsPass2((byte)0);
				}
				if(request.getParameter("isPass3")!=null && !request.getParameter("isPass3").equals("")){
					process.setIsPass3((byte)1);
					process.setPass3Time(new Date(System.currentTimeMillis()));
				}else{
					process.setIsPass3((byte)0);
				}
				if(request.getParameter("multipleButtonComments")!=null && !request.getParameter("multipleButtonComments").equals("")){
					process.setMultipleButtonComments(request.getParameter("multipleButtonComments"));
				}
				if(request.getParameter("failComments")!=null && !request.getParameter("failComments").equals("")){
					failComments=request.getParameter("failComments");
					process.setFailComments(failComments);
				}
				
				if(request.getParameter("machineNo")!=null && !request.getParameter("machineNo").equals("")){
					process.setMachineNo(request.getParameter("machineNo"));
					process.setBowieTickTest("Pass");
					bowieTickTest = "Pass";
				}
				if(request.getParameter("cycleNo")!=null && !request.getParameter("cycleNo").equals("")){
					process.setCycleNo(request.getParameter("cycleNo"));
				}
				if(request.getParameter("temperature")!=null && !request.getParameter("temperature").equals("")){
					String temparature1 = request.getParameter("temperature")+" "+ request.getParameter("temperature1");
					process.setTemperature(temparature1);	
				}
				if(request.getParameter("sterileHoldingtime")!=null && !request.getParameter("sterileHoldingtime").equals("")){
					process.setSterileHoldTime(request.getParameter("sterileHoldingtime"));
				}
				if(request.getParameter("dryingTime")!=null && !request.getParameter("dryingTime").equals("")){
					process.setDryingTime(request.getParameter("dryingTime"));
				}if(request.getParameter("machineName")!=null && !request.getParameter("machineName").equals("")){
					machineName = request.getParameter("machineName");
					
					process.setMachineName(machineName);
					process.setBowieTickTest("Pass");
					bowieTickTest = "Pass";
				}
				if(request.getParameter("autoclaveRow")!=null && !request.getParameter("autoclaveRow").equals("")){
					autoClave = request.getParameter("autoclaveRow");
					
					process.setAutoClave(autoClave);
				}
				if(request.getParameter("typeofcycle")!=null && !request.getParameter("typeofcycle").equals("")){
					typeOfCycle = request.getParameter("typeofcycle");
					
					process.setTypeOfCycle(typeOfCycle);
				}
				if(request.getParameter("loadNo")!=null && !request.getParameter("loadNo").equals("")){
					loadNo = request.getParameter("loadNo");
					
					process.setLoadNo(loadNo);
				}
				if(request.getParameter("plasmaRow")!=null && !request.getParameter("plasmaRow").equals("")){
					plasmaSterilization = request.getParameter("plasmaRow");
					
					process.setPlasmaSterilization(plasmaSterilization);
				}
				if(request.getParameter("startTime")!=null && !request.getParameter("startTime").equals("")){
					process.setStartTime(request.getParameter("startTime"));
				}
				if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
					process.setEndTime(request.getParameter("endTime"));
				}
				process.setStatus("AutoClaveProcess");
					update = util.update(process);
					if(update){
						if(bowieTickTest.equalsIgnoreCase("pass") && biIndicator.equalsIgnoreCase("pass1")  && bmsPcd.equalsIgnoreCase("pass2")){
						CssdRequestDetailsTbl requestSet = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", requestId, "", "");
						if(requestSet!=null){
							if(!batchNo.equals("")){
				  				String lines[] = batchNo.split("\\r?\\n");
				  				for (int i = 0; i < lines.length; i++) {
				  					
				  					String spaces[] = lines[i].split("-");
				  					batchNo = spaces[0].toString();
				  					
				  					batchWiseQty = spaces[1].toString();
				  					
				  					CssdStoreTbl store = dao.getStoreByBatchNoAndQtyWhileStockUpdate(setId,batchNo,batchWiseQty);
				  					if(store!=null){
				  						store.setQuantity(store.getQuantity()+Long.parseLong(batchWiseQty));//updating qty in Store
				  						util.update(store);
				  					}
								}
				  			}
							requestSet.setStatus("AutoClaveProcess");
							util.update(requestSet);
						}
					}
						request.setAttribute("status"," AutoClave Details saved Successfully  ");
					}else{
						request.setAttribute("status","Transaction Failed");
					}
				}catch(Exception e){
					util.printStackTraceMessage(e);
					request.setAttribute("status","Failed To Update");
					log.error(e);
				}
				return mapping.findForward("success");
			}
	//shravani  saveInspection
	public ActionForward saveInspection(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
	  		HttpSession	session					=	request.getSession(false);
	  		try{
				CssdRequestDetailsTbl reqsttbl =  new CssdRequestDetailsTbl();
				InspectionAssemblyZoneTbl inspctntbl		=  null;
				MasterPackagingTbl packageatypetbl 			= new MasterPackagingTbl();
				MasterIndicatorsTbl indicatortbl 			= new MasterIndicatorsTbl() ;
				MasterSetTbl msset							=new MasterSetTbl();
				boolean update 								=   false;
				String inspId								=	"";
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("inspectionId")!=null && !request.getParameter("inspectionId").equals("")){
					inspId = request.getParameter("inspectionId");
					
					inspctntbl = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "inspId", inspId, "", "");
				}
				if(inspctntbl==null){
					inspctntbl		=  new 	InspectionAssemblyZoneTbl();
				}
				
				if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
					msset.setSetDesc(request.getParameter("setName"));
					reqsttbl.setMasterSetTbl(msset);
					inspctntbl.setCssdRequestDetailsTbl(reqsttbl);
				}
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqsttbl.setRequestId(Long.parseLong(request.getParameter("requestId")));
					inspctntbl.setCssdRequestDetailsTbl(reqsttbl);
				}
				if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
					msset.setSetId(Long.parseLong(request.getParameter("setId")));
					inspctntbl.setMasterSetTbl(msset);
				}
				if(request.getParameter("qty")!=null && !request.getParameter("qty").equals("")){
					//cssdsend.setRequestQty(Long.parseLong(quantity));
					inspctntbl.setQty(Long.parseLong(request.getParameter("qty")));
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					String comments = request.getParameter("comments");    //sohaib
					String newcomm=comments.replaceAll("\\s+", " ");
					inspctntbl.setComments(newcomm);
				}
				if(request.getParameter("receivedBy")!=null && !request.getParameter("receivedBy").equals("")){
					inspctntbl.setSentBy(request.getParameter("receivedBy"));
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					inspctntbl.setPerformBy(request.getParameter("loginBy"));
				}
				if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
					inspctntbl.setNote(request.getParameter("note"));
				}
				if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
					inspctntbl.setOperatedDate(sdf.parse(request.getParameter("operatedDate")));
				}
				if(request.getParameter("qtyIndicator")!=null && !request.getParameter("qtyIndicator").equals("")){
					indicatortbl.setIndicatorId(Long.parseLong(request.getParameter("qtyIndicator")));
					inspctntbl.setMasterIndicatorsTbl(indicatortbl);
				}
				if(request.getParameter("packageType")!=null && !request.getParameter("packageType").equals("")){
					packageatypetbl.setPackId(Long.parseLong(request.getParameter("packageType")));
					inspctntbl.setMasterPackagingTbl(packageatypetbl);
				}
				if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
					inspctntbl.setExpiryDate(sdf.parse(request.getParameter("expiryDate")));
				}
				if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
					inspctntbl.setBatchNo(request.getParameter("batchNo"));
				}
				inspctntbl.setGeneratedBy(genBy);
				inspctntbl.setGeneratedDate(new Date(System.currentTimeMillis()));
				long id=0;
				if(inspctntbl.getInspId()!=null){
					 util.update(inspctntbl);
				 id=inspctntbl.getInspId();
				}else{
					inspctntbl.setStatus("Inspection");
					util.save(inspctntbl);
					id=inspctntbl.getInspId();
				
				}
					update = util.update(inspctntbl);
					
					if(update){
						
						if(request.getParameter("status")!=null && !request.getParameter("status").equals("") && request.getParameter("status").equalsIgnoreCase("yes") ){
						CssdRequestDetailsTbl requestSet = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"), "", "");
							if(requestSet!=null){
								
								requestSet.setStatus("Inspection");
								util.update(requestSet);
							}
						}
						request.setAttribute("status","Successfully  Inspected");
						
						request.setAttribute("inspectionIds",id);
					}else{
						request.setAttribute("status","Transaction Failed");
					}
				
			}catch(Exception e){
					util.printStackTraceMessage(e);
					request.setAttribute("status","Failed To Update");
					log.error(e);
				}
				return mapping.findForward("success");
			}
	public ActionForward saveETOprocessing(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
  		
  		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
  		HttpSession	session					=	request.getSession(false);
  		String 		batchWiseQty			=	"";
  		Long setId							=	0l;
  		String batchNo  					= "";
		UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy = user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
  		try{
			CssdRequestDetailsTbl reqsttbl =  new CssdRequestDetailsTbl();
			EtoProcessingZoneTbl etotbl		= null;
			MasterPackagingTbl packageatypetbl = new MasterPackagingTbl();
			MasterIndicatorsTbl indicatortbl = new MasterIndicatorsTbl() ;
			MasterSetTbl msset				=new MasterSetTbl();
			boolean update 					=   false;
			String etoId					=	"";
			Date expiryDate					=	null;
			long quantity = 0l;
			
			if(request.getParameter("etoId")!=null && !request.getParameter("etoId").equals("")){
				etoId = request.getParameter("etoId");
				etotbl = (EtoProcessingZoneTbl)util.getObjectWithTwoConditions("EtoProcessingZoneTbl", "etoId", etoId, "", "");
			}
			if(etotbl==null){
				etotbl = new EtoProcessingZoneTbl();
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				msset.setSetDesc(request.getParameter("setName"));
				reqsttbl.setMasterSetTbl(msset);
				etotbl.setCssdRequestDetailsTbl(reqsttbl);
			}
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				reqsttbl.setRequestId(Long.parseLong(request.getParameter("requestId")));
				etotbl.setCssdRequestDetailsTbl(reqsttbl);
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = Long.parseLong(request.getParameter("setId"));
				msset.setSetId(setId);
				etotbl.setMasterSetTbl(msset);
			}
			if(request.getParameter("qty")!=null && !request.getParameter("qty").equals("")){
				quantity=Long.parseLong(request.getParameter("qty"));
				etotbl.setQty(quantity);
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				String comm=request.getParameter("comments");   //sohaib
				String newcom=comm.replaceAll("\\s+", " ");
				etotbl.setComments(newcom);
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				etotbl.setTechnician(request.getParameter("loginBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				etotbl.setGeneratedBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
				etotbl.setNote(request.getParameter("note"));
			}
			if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
				etotbl.setOperatedTime(sdf.parse(request.getParameter("operatedDate")));
			}
			if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
				etotbl.setGeneratedDate(sdf.parse(request.getParameter("operatedDate")));
			}
			if(request.getParameter("qtyIndicator")!=null && !request.getParameter("qtyIndicator").equals("")){
				indicatortbl.setIndicatorId(Long.parseLong(request.getParameter("qtyIndicator")));
				etotbl.setMasterIndicatorsTbl(indicatortbl);
			}
			if(request.getParameter("packageType")!=null && !request.getParameter("packageType").equals("")){
				packageatypetbl.setPackId(Long.parseLong(request.getParameter("packageType")));
				etotbl.setMasterPackagingTbl(packageatypetbl);
			}
			if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
				expiryDate=sdf.parse(request.getParameter("expiryDate"));
				etotbl.setExpiryDate(expiryDate);
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				batchNo = request.getParameter("batchNo");
				etotbl.setBatchNo(request.getParameter("batchNo"));
			}
			etotbl.setStatus("ETO");
				update = util.update(etotbl);
				if(update){
						CssdRequestDetailsTbl requestSet = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"), "", "");
						if(requestSet!=null){
							requestSet.setStatus("ETO");
							if(!batchNo.equals("")){
				  				String lines[] = batchNo.split("\\r?\\n");
				  				for (int i = 0; i < lines.length; i++) {
				  					
				  					String spaces[] = lines[i].split("-");
				  					batchNo = spaces[0].toString();
				  					
				  					batchWiseQty = spaces[1].toString();
				  					
				  					CssdStoreTbl store = dao.getStoreByBatchNoAndQtyWhileStockUpdate(request.getParameter("setId"),batchNo,batchWiseQty);
				  					if(store!=null){
				  						store.setQuantity(store.getQuantity()+Long.parseLong(batchWiseQty));//updating qty in Store
				  						util.update(store);
				  					}
								}
				  			}
							util.update(requestSet);
						}
					request.setAttribute("status","Successfully  processed");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
			return mapping.findForward("success");
		}
	
	//pallavi searchSetCssdsWL
	
	public ActionForward searchSetCssdsWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		Date fromDate				=	null;
		Date toDate					=	null;
		String setName				=	"";
		Long setId					=	0l;
		String setCode2				=	"";
		String deptId2				=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate1 = request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate1 = request.getParameter("toDate");
		}
		if(request.getParameter("setName2")!=null && !request.getParameter("setName2").equals("")){
			setName = request.getParameter("setName2");
		}
		if(request.getParameter("setId2")!=null && !request.getParameter("setId2").equals("")){
			setId =Long.parseLong( request.getParameter("setId2"));
		}
		if(request.getParameter("setCode2")!=null && !request.getParameter("setCode2").equals("")){
			setCode2 = request.getParameter("setCode2");
		}
		if(request.getParameter("deptId2")!=null && !request.getParameter("deptId2").equals("")){
			deptId2 = request.getParameter("deptId2");
		}
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchSetCssdsWL(fromDate,toDate,setName,setId,setCode2,deptId2,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//DeptName
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Set Name
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// SetId
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//set Code
				if(ed[9]!=null && !ed[9].equals("")){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Send Set Id
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Quantity
				if(ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//RequestBy
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//D&T Request
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Type of Sterilization
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Status
				if(ed[8]!=null && !ed[8].equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//batchNo
				if(ed[10]!=null && !ed[10].equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//pallavi  displayrejected method
	public ActionForward displayrejected(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<CssdSendSetDetailsTbl> List		=	new ArrayList<CssdSendSetDetailsTbl>();
			String SetName			= "";
			String setId			= "";
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				setId = request.getParameter("sendsetId");
				List = util.tableDetails("CssdSendSetDetailsTbl", "sendSetId", setId);
			}
			request.setAttribute("sendSetList", List);
			request.setAttribute("SetName",SetName);
			request.setAttribute("setId",setId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("displayReject");
	}
	public ActionForward accept(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		CssdSendSetDetailsTbl cssdsend = null;
		try{
			String currentAction = "";
			String sendsetId	= "";
			boolean updateFlag = false;
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				sendsetId = request.getParameter("sendsetId");
				cssdsend = (CssdSendSetDetailsTbl)util.getObjectWithTwoConditions("CssdSendSetDetailsTbl", "sendSetId", sendsetId, "", "");
			}
			if(cssdsend!=null){
				if(request.getParameter("rejectBy")!=null && !request.getParameter("rejectBy").equals("")){
						cssdsend.setRejectedBy(request.getParameter("rejectBy"));
				}
				if(request.getParameter("rejectReason")!=null && !request.getParameter("rejectReason").equals("")){
					String comments =request.getParameter("rejectReason"); //sohaib
					String newcom=comments.replaceAll("\\s+", " ");
					cssdsend.setRejectedReason(newcom);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					String comments =request.getParameter("comments");  //sohaib
					String newcom=comments.replaceAll("\\s+", " ");
					cssdsend.setComments(newcom);
				}
				if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
					cssdsend.setNote(request.getParameter("note"));
				}
				if(request.getParameter("status")!=null && !request.getParameter("status").equals("") && request.getParameter("status").equalsIgnoreCase("Accept")){
					currentAction = "Accepted";
					cssdsend.setRejectedFlag("0");
					cssdsend.setRejectedDate(new java.util.Date(System.currentTimeMillis()));
				}else{
					currentAction = "Rejected";
					cssdsend.setRejectedFlag("1");
					cssdsend.setRejectedDate(new java.util.Date(System.currentTimeMillis()));
				}
				cssdsend.setStatus(currentAction);
			
				updateFlag = util.update(cssdsend);
				
			}
			if(updateFlag){
				request.setAttribute("status","Saved successfully");
			}else{
				request.setAttribute("status","Failure");
			}
		}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
		}
		return mapping.findForward("displayReject");
	}
	//pallavi
	public ActionForward displayDecontaminationSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<CssdSendSetDetailsTbl> List		=	new ArrayList<CssdSendSetDetailsTbl>();
			String sendsetId				= "";
			String requestFrom				= "";
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				sendsetId = request.getParameter("sendsetId");
				List = (ArrayList<CssdSendSetDetailsTbl>)util.tableDetails("CssdSendSetDetailsTbl", "sendSetId", sendsetId);
			}
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
				requestFrom = request.getParameter("requestFrom");
				
			}
			request.setAttribute("decontaminationList", List);
			request.setAttribute("setId",sendsetId);
			request.setAttribute("requestFrom",requestFrom);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("decontamination");
	}
	//pallavi
	public ActionForward saveDecontaminationSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String redirect = "success";
		try{
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			DecontaminationZoneTbl deconzone			=	null;
			MasterCleaningTbl      clean				=	new MasterCleaningTbl();
			MasterSetTbl			msset				=	new MasterSetTbl();
			String setName								= 	"";
			String setId								= 	"";
			String sendsetId							=	"";
			String decontId								=	"";
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
			if(request.getParameter("decontId")!=null && !request.getParameter("decontId").equals("")){
				decontId = request.getParameter("decontId");
				deconzone = (DecontaminationZoneTbl)util.getObjectWithTwoConditions("DecontaminationZoneTbl", "decontId", decontId, "", "");
			}
			if(deconzone==null){
				deconzone	=	new DecontaminationZoneTbl();
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				setName = request.getParameter("setName");
				msset.setSetDesc(setName);
				cssdsend.setMasterSetTbl(msset);
				deconzone.setCssdSendSetDetailsTbl(cssdsend);
			}
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				sendsetId = request.getParameter("sendsetId");
				cssdsend.setSendSetId(Long.parseLong(sendsetId));
				deconzone.setCssdSendSetDetailsTbl(cssdsend);
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				msset.setSetId(Long.parseLong(setId));
				deconzone.setMasterSetTbl(msset);
			}
			if(request.getParameter("sentBy")!=null && !request.getParameter("sentBy").equals("")){
				deconzone.setSentBy(request.getParameter("sentBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				deconzone.setOperatedBy(genBy);
			}
			if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
				deconzone.setNote(request.getParameter("note"));
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				deconzone.setQty(Long.parseLong(request.getParameter("quantity")));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				String comments = request.getParameter("comments");    //sohaib
				String newcomm=comments.replaceAll("\\s+", " ");
				deconzone.setComments(newcomm);
			}
			if(request.getParameter("currenttime")!=null && !request.getParameter("currenttime").equals("")){
				deconzone.setOperatedDate(sdf.parse(request.getParameter("currenttime")));
			}
			if(request.getParameter("cleaningprocess")!=null && !request.getParameter("cleaningprocess").equals("")){
				clean.setCleaningId(Long.parseLong(request.getParameter("cleaningprocess")));
				deconzone.setMasterCleaningTbl(clean);
			}
			if(request.getParameter("startTime")!=null && !request.getParameter("startTime").equals("")){
				deconzone.setStartTime(request.getParameter("startTime"));
			}
			if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
				deconzone.setEndTime(request.getParameter("endTime"));
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				deconzone.setBatchNo(request.getParameter("batchNo"));
			}
			deconzone.setGeneratedBy(genBy);
			deconzone.setGeneratedDate(new Date(System.currentTimeMillis()));
			deconzone.setStatus("Decontamination");
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
				redirect = "success1";
				deconzone.setIsExpired((byte)1);
			}else{
				deconzone.setIsExpired((byte)0);
			}
			 boolean update = util.update(deconzone);
			 if(update) {
				 CssdSendSetDetailsTbl sendSet = (CssdSendSetDetailsTbl)util.getObjectWithTwoConditions("CssdSendSetDetailsTbl", "sendSetId", sendsetId, "", "");
					if(sendSet!=null){
						sendSet.setStatus("Decontamination");
						if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") ){
							sendSet.setIsExpired((byte)1);
						}
						util.update(sendSet);
					}
					request.setAttribute("status","Decontamination details saved successfully");
			}else {
				request.setAttribute("status","Transaction Failed");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward(redirect);
		}
	
	//pallavi 
	public ActionForward displayETO(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			ArrayList<InspectionAssemblyZoneTbl> List		=	new ArrayList<InspectionAssemblyZoneTbl>();
			String SetName				= "";
			String sendsetId			= "";
			String requestFrom = "";
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
				requestFrom = request.getParameter("requestFrom");
				if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
					sendsetId = request.getParameter("sendsetId");
					List = util.tableDetailsList("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId,"isExpired", "1","","");
				}
			}else{
				if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
					sendsetId = request.getParameter("sendsetId");
					List = util.tableDetailsList("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId,"isExpired", "0","","");
				}
			}
			
			request.setAttribute("requestFrom",requestFrom);
			request.setAttribute("sendBean", cssdsend);
			request.setAttribute("etoList", List);
			request.setAttribute("SetName",SetName);
			request.setAttribute("setId",sendsetId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("eto");
	}
	// sunayana
	public ActionForward saveInspectionSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String redirect = "success";
		try{
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf1						=	new SimpleDateFormat("dd/MM/yyyy");
			MasterSetTbl			msset				=	new MasterSetTbl();
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			InspectionAssemblyZoneTbl inspeczone		=	null;
			MasterIndicatorsTbl   indicator				=	new MasterIndicatorsTbl();
			MasterPackagingTbl	 packaging				=	new MasterPackagingTbl();
			String setName								= 	"";
			String setId								= 	"";
			String mssetId								=	"";
			String inspId								=	"";
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
			if(request.getParameter("inspectionId")!=null && !request.getParameter("inspectionId").equals("")){
				inspId = request.getParameter("inspectionId");
				
				inspeczone = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "inspId", inspId, "", "");
			}
			if(inspeczone==null){
				
				inspeczone= new InspectionAssemblyZoneTbl();
			}
		
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				setName = request.getParameter("setName");
				msset.setSetDesc(setName);
				cssdsend.setMasterSetTbl(msset);
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				cssdsend.setSendSetId(Long.parseLong(setId));
				inspeczone.setCssdSendSetDetailsTbl(cssdsend);
			}
			
			if(request.getParameter("msSetId")!=null && !request.getParameter("msSetId").equals("")){
				mssetId = request.getParameter("msSetId");
				msset.setSetId(Long.parseLong(mssetId));
				inspeczone.setMasterSetTbl(msset);
			}
			if(request.getParameter("sentBy")!=null && !request.getParameter("sentBy").equals("")){
				inspeczone.setSentBy(request.getParameter("sentBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				inspeczone.setPerformBy(genBy);
			}
			if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
				inspeczone.setNote(request.getParameter("note"));
			}
			if(request.getParameter("qty")!=null && !request.getParameter("qty").equals("")){
				inspeczone.setQty(Long.parseLong(request.getParameter("qty")));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				String comments = request.getParameter("comments");    //sohaib
				String newcomm=comments.replaceAll("\\s+", " ");
				inspeczone.setComments(newcomm);
			}
			if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
				inspeczone.setOperatedDate(sdf.parse(request.getParameter("operatedDate")));
			}
			
			if(request.getParameter("qtyIndicator")!=null && !request.getParameter("qtyIndicator").equals("")){
				indicator.setIndicatorId(Long.parseLong(request.getParameter("qtyIndicator")));
				inspeczone.setMasterIndicatorsTbl(indicator);
			}
			if(request.getParameter("packageType")!=null && !request.getParameter("packageType").equals("")){
				packaging.setPackId(Long.parseLong(request.getParameter("packageType")));
				inspeczone.setMasterPackagingTbl(packaging);
			}
			if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
				inspeczone.setExpiryDate(sdf1.parse(request.getParameter("expiryDate")));
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				inspeczone.setBatchNo(request.getParameter("batchNo"));
			}
			inspeczone.setGeneratedBy(genBy);
			inspeczone.setGeneratedDate(new Date(System.currentTimeMillis()));
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
				redirect = "success1";
				inspeczone.setIsExpired((byte)1);
			}else{
				inspeczone.setIsExpired((byte)0);
			}
			boolean updateFlag=false;
			long id			=0;
			if(inspeczone.getInspId()!=null){
				updateFlag = util.update(inspeczone);
				id=inspeczone.getInspId();
			}else{
				inspeczone.setStatus("Inspection");
				updateFlag=util.save(inspeczone);
				id=inspeczone.getInspId();
			
			}
					
			 if(updateFlag) {
				 
				 if(request.getParameter("status")!=null && !request.getParameter("status").equals("") && request.getParameter("status").equalsIgnoreCase("yes") ){
				 CssdSendSetDetailsTbl sendSet = (CssdSendSetDetailsTbl)util.getObjectWithTwoConditions("CssdSendSetDetailsTbl", "sendSetId", setId, "", "");
				
				 if(sendSet!=null){
					 
						sendSet.setStatus("Inspection");
						util.update(sendSet);
						
						
					}
				 }
				 
		        request.setAttribute("status","Successfully Inspection details Updated ");
		        
				request.setAttribute("inspectionId",id);
			} else {
				request.setAttribute("status","Transaction Failed");
			}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		
		return mapping.findForward(redirect);
		}
	 
	//sunayana
	public ActionForward displayInspectionSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		try{
			String sendsetId			= "";
			String requestFrom = "";
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
				requestFrom = request.getParameter("requestFrom");
				
				if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
					sendsetId = request.getParameter("sendsetId");
					InspectionAssemblyZoneTbl inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId, "isExpired", "1");
					if(inspection!=null){
						
						request.setAttribute("inspectionBean", inspection);
					}else{
						DecontaminationZoneTbl decontamination = (DecontaminationZoneTbl)util.getObjectWithTwoConditions("DecontaminationZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId, "isExpired", "1");
						request.setAttribute("decontaminationBean", decontamination);
					}
				}
			}else{
				
				if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
					sendsetId = request.getParameter("sendsetId");
					InspectionAssemblyZoneTbl inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId, "isExpired", "0");
					if(inspection!=null){
						request.setAttribute("inspectionBean", inspection);
					}else{
						DecontaminationZoneTbl decontamination = (DecontaminationZoneTbl)util.getObjectWithTwoConditions("DecontaminationZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId, "isExpired", "0");
						request.setAttribute("decontaminationBean", decontamination);
					}
				}
			}
			request.setAttribute("requestFrom",requestFrom);
			request.setAttribute("setId",sendsetId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("inspection");
	}
	//Sunayana
	public ActionForward displayAutoClave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		try{
			
			InspectionAssemblyZoneTbl inspection =	new InspectionAssemblyZoneTbl();
			String SetName			= "";
			String sendsetId			= "";
			String requestFrom = "";
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
				requestFrom = request.getParameter("requestFrom");
				if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
					sendsetId = request.getParameter("sendsetId");
					
					ProcessingAutoclaveTbl autoClave = (ProcessingAutoclaveTbl)util.getObjectWithTwoConditions("ProcessingAutoclaveTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId, "isExpired", "1");
					
					if(autoClave!=null){
						request.setAttribute("autoclaveBean", autoClave);
					}else{
						inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId,"isExpired", "1");
						request.setAttribute("inspectionBean", inspection);
					}
				}
			}else{
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				sendsetId = request.getParameter("sendsetId");
				
				ProcessingAutoclaveTbl autoClave = (ProcessingAutoclaveTbl)util.getObjectWithTwoConditions("ProcessingAutoclaveTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId,"isExpired", "0");
				
				if(autoClave!=null){
					request.setAttribute("autoclaveBean", autoClave);
				}else{
					inspection = (InspectionAssemblyZoneTbl)util.getObjectWithTwoConditions("InspectionAssemblyZoneTbl", "cssdSendSetDetailsTbl.sendSetId", sendsetId,"isExpired", "0");
					request.setAttribute("inspectionBean", inspection);
				}
			}
			}
			request.setAttribute("requestFrom",requestFrom);
			request.setAttribute("SetName",SetName);
			request.setAttribute("setId",sendsetId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("autoclave");
	}
	//pallavi
	public ActionForward saveCssdEto(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String redirect = "success";
		try{
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf1						=	new SimpleDateFormat("dd/MM/yyyy");
			MasterSetTbl			msset				=	new MasterSetTbl();
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			EtoProcessingZoneTbl etozone				=	null;
			MasterIndicatorsTbl   indicator				=	new MasterIndicatorsTbl();
			MasterPackagingTbl	 packaging				=	new MasterPackagingTbl();
			String setName								= 	"";
			String sendsetId								= 	"";
			String setId								=	"";
			long quantity = 0l;
			Date expiryDate = null;
			String batchNo = "";
			String etoId								=	"";
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("etoId")!=null && !request.getParameter("etoId").equals("")){
				etoId = request.getParameter("etoId");
				etozone = (EtoProcessingZoneTbl)util.getObjectWithTwoConditions("EtoProcessingZoneTbl", "etoId", etoId, "", "");
			}
			if(etozone==null){
				etozone =	new EtoProcessingZoneTbl();
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				setName = request.getParameter("setName");
				msset.setSetDesc(setName);
				cssdsend.setMasterSetTbl(msset);
				etozone.setCssdSendSetDetailsTbl(cssdsend);
			}
			if(request.getParameter("sendsetId")!=null && !request.getParameter("sendsetId").equals("")){
				sendsetId = request.getParameter("sendsetId");
				cssdsend.setSendSetId(Long.parseLong(sendsetId));
				etozone.setCssdSendSetDetailsTbl(cssdsend);
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				msset.setSetId(Long.parseLong(setId));
				etozone.setMasterSetTbl(msset);
			}
			
			if(request.getParameter("sentBy")!=null && !request.getParameter("sentBy").equals("")){
				etozone.setSentBy(request.getParameter("sentBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				etozone.setTechnician(genBy);
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				etozone.setGeneratedBy(genBy);
			}
			if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
				etozone.setNote(request.getParameter("note"));
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				quantity = Long.parseLong(request.getParameter("quantity"));
				etozone.setQty(quantity);
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				etozone.setComments(request.getParameter("comments"));
			}
			if(request.getParameter("currenttime")!=null && !request.getParameter("currenttime").equals("")){
				etozone.setOperatedTime(sdf.parse(request.getParameter("currenttime")));
			}
			if(request.getParameter("currenttime")!=null && !request.getParameter("currenttime").equals("")){
				etozone.setGeneratedDate(sdf.parse(request.getParameter("currenttime")));
			}
			if(request.getParameter("qtyIndicator")!=null && !request.getParameter("qtyIndicator").equals("")){
				indicator.setIndicatorId(Long.parseLong(request.getParameter("qtyIndicator")));
				etozone.setMasterIndicatorsTbl(indicator);
			}
			if(request.getParameter("packageType")!=null && !request.getParameter("packageType").equals("")){
				packaging.setPackId(Long.parseLong(request.getParameter("packageType")));
				etozone.setMasterPackagingTbl(packaging);
			}
			if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
				expiryDate = sdf1.parse(request.getParameter("expiryDate"));
				etozone.setExpiryDate(sdf1.parse(request.getParameter("expiryDate")));
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				batchNo = request.getParameter("batchNo");
				etozone.setBatchNo(batchNo);
			}
			etozone.setStatus("ETO");
			
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
				
				redirect = "success1";
				etozone.setIsExpired((byte)1);
			}else{
				etozone.setIsExpired((byte)0);
			}
			 boolean update = util.update(etozone);
			 if(update) {
				 
				 CssdSendSetDetailsTbl sendSet = (CssdSendSetDetailsTbl)util.getObjectWithTwoConditions("CssdSendSetDetailsTbl", "sendSetId", sendsetId, "", "");
					if(sendSet!=null){
						if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
							sendSet.setStatus("ExpiredETO");
							sendSet.setIsExpired((byte)0);//Removing from Expired set of CSSD Store Wl
						}else{
							sendSet.setStatus("ETO");
						}
						
						CssdStoreTbl store = dao.getStoreByBatchAndExpDate(setId,batchNo,expiryDate);
						if(store!=null){
							
							store.setQuantity(store.getQuantity()+quantity);
							util.update(store);
						}else{
							CssdStoreTbl storeBean = new CssdStoreTbl();
							storeBean.setMasterSetTbl(msset);
							storeBean.setBatchNo(batchNo);
							storeBean.setQuantity(quantity);
							storeBean.setExpiryDate(expiryDate);
							storeBean.setGeneratedBy(genBy);
							storeBean.setGeneratedDate(new Date(System.currentTimeMillis()));
							util.save(storeBean);
						}
						util.update(sendSet);
					}
	        request.setAttribute("status"," ETO details Saved Successfully ");
				} else {
				request.setAttribute("status","Transaction Failed");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward(redirect);
		}
	
	//pallavi
	public ActionForward saveAutoClaveProcess(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String redirect = "success";
		try{
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf1						=	new SimpleDateFormat("dd/MM/yyyy");
			MasterSetTbl			msset				=	new MasterSetTbl();
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			ProcessingAutoclaveTbl process				= 	null;
			String sendsetId							= 	"";
			String setId								=	"";
			Date expiryDate 							= null;
			String batchNo								=	"";
			String biIndicator							=	"";
			String endTime								=	"";
			String failComments							=	"";
			String autoClaveId							=	"";
			String bowieTickTest						= 	"";
			String bmsPcd								=	"";
			long quantity 								= 	0l;
			String machineName							= 	"";
			String plasmaSterilization					=	"";
			String typeOfCycle							=	"";
			String autoClave							=	"";
			String loadNo								=	"";
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("autoClaveId")!=null && !request.getParameter("autoClaveId").equals("")){
				autoClaveId = request.getParameter("autoClaveId");
				process = (ProcessingAutoclaveTbl)util.getObjectWithTwoConditions("ProcessingAutoclaveTbl", "autoId", autoClaveId, "", "");
			}
			if(process==null){
				process = new ProcessingAutoclaveTbl();
				if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
					msset.setSetDesc(request.getParameter("setName"));
					cssdsend.setMasterSetTbl(msset);
					process.setCssdSendSetDetailsTbl(cssdsend);
				}
				if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
					sendsetId = request.getParameter("setId");
					cssdsend.setSendSetId(Long.parseLong(sendsetId));
					process.setCssdSendSetDetailsTbl(cssdsend);
				}
				if(request.getParameter("msSetId")!=null && !request.getParameter("msSetId").equals("")){
					setId = request.getParameter("msSetId");
					msset.setSetId(Long.parseLong(setId));
					process.setMasterSetTbl(msset);
				}
				if(request.getParameter("sentBy")!=null && !request.getParameter("sentBy").equals("")){
					process.setSentBy(request.getParameter("sentBy"));
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					process.setPerformedBy(genBy);
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					process.setGeneratedBy(genBy);
				}
				if(request.getParameter("note")!=null && !request.getParameter("note").equals("")){
					process.setNote(request.getParameter("note"));
				}
				if(request.getParameter("qty")!=null && !request.getParameter("qty").equals("")){
					quantity=Long.parseLong(request.getParameter("qty"));
					process.setQty(quantity);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					String comments = request.getParameter("comments");    //sohaib
					String newcom=comments.replaceAll("\\s+", " ");
					process.setComments(newcom);
				}
				if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
					process.setOperatedDate(sdf.parse(request.getParameter("operatedDate")));
				}
				if(request.getParameter("operatedDate")!=null && !request.getParameter("operatedDate").equals("")){
					process.setGeneratedDate(sdf.parse(request.getParameter("operatedDate")));
				}
				if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
					expiryDate = (sdf1.parse(request.getParameter("expiryDate")));
					process.setExpiryDate(expiryDate);
				}
				if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
					batchNo = request.getParameter("batchNo");
					process.setBatchNo(request.getParameter("batchNo"));
				}
			}else{
				sendsetId = process.getCssdSendSetDetailsTbl().getSendSetId().toString();
				setId	=	process.getCssdSendSetDetailsTbl().getMasterSetTbl().getSetId().toString();
				msset.setSetId(Long.parseLong(setId));
				batchNo	=	process.getBatchNo();
				expiryDate	=	process.getExpiryDate();
				quantity	= process.getQty();
			}
			if(request.getParameter("bowieTickTest")!=null && !request.getParameter("bowieTickTest").equals("") && request.getParameter("bowieTickTest").equalsIgnoreCase("Pass")){
				bowieTickTest = request.getParameter("bowieTickTest");
				
				process.setBowieTickTest(bowieTickTest);
			}else{
				bowieTickTest = "Fail";
				
				process.setBowieTickTest(bowieTickTest);
			}
			
			if(request.getParameter("bmsPcd")!=null && !request.getParameter("bmsPcd").equals("")){
				bmsPcd=request.getParameter("bmsPcd");
				process.setBmsPcd(bmsPcd);
				
			}
			else{
				bmsPcd = "Fail";
				
				process.setBmsPcd(bmsPcd);
			}
			if(request.getParameter("bIIndicator")!=null && !request.getParameter("bIIndicator").equals("")){
				biIndicator=request.getParameter("bIIndicator");
				process.setBiIndicator(biIndicator);
				
			}
			else{
				biIndicator = "Fail";
				
				process.setBiIndicator(biIndicator);
			}
			if(request.getParameter("isPass1")!=null && !request.getParameter("isPass1").equals("")){
				process.setIsPass1((byte)1);
				process.setPass1Time(new Date(System.currentTimeMillis()));
			}else{
				process.setIsPass1((byte)0);
			}
			if(request.getParameter("isPass2")!=null && !request.getParameter("isPass2").equals("")){
				process.setIsPass2((byte)1);
				process.setPass2Time(new Date(System.currentTimeMillis()));
			}else{
				process.setIsPass2((byte)0);
			}
			if(request.getParameter("isPass3")!=null && !request.getParameter("isPass3").equals("")){
				process.setIsPass3((byte)1);
				process.setPass3Time(new Date(System.currentTimeMillis()));
			}else{
				process.setIsPass3((byte)0);
			}
			if(request.getParameter("multipleButtonComments")!=null && !request.getParameter("multipleButtonComments").equals("")){
				process.setMultipleButtonComments(request.getParameter("multipleButtonComments"));
			}
			if(request.getParameter("failComments")!=null && !request.getParameter("failComments").equals("")){
				failComments = request.getParameter("failComments");
				process.setFailComments(failComments);
			}
			
			if(request.getParameter("machineNo")!=null && !request.getParameter("machineNo").equals("")){
				process.setMachineNo(request.getParameter("machineNo"));
				
			}
						
			if(request.getParameter("cycleNo")!=null && !request.getParameter("cycleNo").equals("")){
				process.setCycleNo(request.getParameter("cycleNo"));
			}
			if(request.getParameter("temperature")!=null && !request.getParameter("temperature").equals("")){
				 String temparature1 = request.getParameter("temperature")+" "+ request.getParameter("temperature1");
				process.setTemperature(temparature1);
			}
			if(request.getParameter("sterileHoldingtime")!=null && !request.getParameter("sterileHoldingtime").equals("")){
				process.setSterileHoldTime(request.getParameter("sterileHoldingtime"));
			}
			if(request.getParameter("dryingTime")!=null && !request.getParameter("dryingTime").equals("")){
				process.setDryingTime(request.getParameter("dryingTime"));
			}
			if(request.getParameter("machineName")!=null && !request.getParameter("machineName").equals("")){
				machineName = request.getParameter("machineName");
				
				process.setMachineName(machineName);
				process.setBowieTickTest("Pass");
				bowieTickTest = "Pass";
			}
			if(request.getParameter("autoclaveRow")!=null && !request.getParameter("autoclaveRow").equals("")){
				autoClave = request.getParameter("autoclaveRow");
				
				process.setAutoClave(autoClave);
			}
			if(request.getParameter("typeofcycle")!=null && !request.getParameter("typeofcycle").equals("")){
				typeOfCycle = request.getParameter("typeofcycle");
				
				process.setTypeOfCycle(typeOfCycle);
			}
			if(request.getParameter("loadNo")!=null && !request.getParameter("loadNo").equals("")){
				loadNo = request.getParameter("loadNo");
				
				process.setLoadNo(loadNo);
			}
			if(request.getParameter("plasmaRow")!=null && !request.getParameter("plasmaRow").equals("")){
				plasmaSterilization = request.getParameter("plasmaRow");
				
				process.setPlasmaSterilization(plasmaSterilization);
			}
			
			if(request.getParameter("startTime")!=null && !request.getParameter("startTime").equals("")){
				process.setStartTime(request.getParameter("startTime"));
				
			}
			if(request.getParameter("endTime")!=null && !request.getParameter("endTime").equals("")){
				endTime=request.getParameter("endTime");
				process.setEndTime(endTime);
			}
			process.setStatus("AutoClaveProcess");
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
				redirect = "success1";
				process.setIsExpired((byte)1);
			}else{
				process.setIsExpired((byte)0);
			}
			boolean update = util.update(process);
			if(update) {
				if(bowieTickTest.equalsIgnoreCase("pass") && biIndicator.equalsIgnoreCase("pass1")  && bmsPcd.equalsIgnoreCase("pass2") ){
					CssdSendSetDetailsTbl sendSet = (CssdSendSetDetailsTbl)util.getObjectWithTwoConditions("CssdSendSetDetailsTbl", "sendSetId", sendsetId, "", "");
					if(sendSet!=null){
						if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("expiredSet")){
							sendSet.setStatus("ExpiredAutoClaveProcess");
							sendSet.setIsExpired((byte)0);//Removing from Expired set of CSSD Store Wl
						}else{
							sendSet.setStatus("AutoClaveProcess");
						}
						
						CssdStoreTbl store = dao.getStoreByBatchAndExpDate(setId,batchNo,expiryDate);
						if(store!=null){
							
							store.setQuantity(store.getQuantity()+quantity);
							util.update(store);
						}else{
							CssdStoreTbl storeBean = new CssdStoreTbl();
							storeBean.setMasterSetTbl(msset);
							storeBean.setBatchNo(batchNo);
							storeBean.setQuantity(quantity);
							storeBean.setExpiryDate(expiryDate);
							storeBean.setGeneratedBy(genBy);
							storeBean.setGeneratedDate(new Date(System.currentTimeMillis()));
							util.save(storeBean);
						}
						util.update(sendSet);
					}
				}
				request.setAttribute("status","AutoClave Details saved Successfully");
			} else {
				request.setAttribute("status","Transaction Failed");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward(redirect);
		}
	
	
	public ActionForward displaymscellaneouseto(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			ArrayList<CssdSendSetDetailsTbl> List		=	new ArrayList<CssdSendSetDetailsTbl>();
			String SetName			= "";
			String setId			= "";
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				List = util.tableDetails("CssdSendSetDetailsTbl", "sendSetId", setId);
			}
			request.setAttribute("sendBean", cssdsend);
			request.setAttribute("etoList", List);
			request.setAttribute("SetName",SetName);
			request.setAttribute("setId",setId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("miscellaneouseto");
	}
	public ActionForward dsplaymiscellaneousautoclave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			CssdSendSetDetailsTbl cssdsend             	=	new CssdSendSetDetailsTbl();
			ArrayList<CssdSendSetDetailsTbl> List		=	new ArrayList<CssdSendSetDetailsTbl>();
			String SetName			= "";
			String setId			= "";
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId = request.getParameter("setId");
				List = util.tableDetails("CssdSendSetDetailsTbl", "sendSetId", setId);
			}
			request.setAttribute("sendBean", cssdsend);
			request.setAttribute("etoList", List);
			request.setAttribute("SetName",SetName);
			request.setAttribute("setId",setId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("miscellaneousautoclave");
	}
	//Pallavi
	public ActionForward searchExpCssdStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		Date fromDate				=	null;
		Date toDate					=	null;
		String setName2				=	"";
		Long setId2					=	0l;
		String setCode2				=	"";
		String batchNo				=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate1 = request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate1 = request.getParameter("toDate");
		}
		if(request.getParameter("setName2")!=null && !request.getParameter("setName2").equals("")){
			setName2 = request.getParameter("setName2");
		}
		if(request.getParameter("setId2")!=null && !request.getParameter("setId2").equals("")){
			setId2 =Long.parseLong( request.getParameter("setId2"));
		}
		if(request.getParameter("setCode2")!=null && !request.getParameter("setCode2").equals("")){
			setCode2 =request.getParameter("setCode2");
		}
		if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
			batchNo = request.getParameter("batchNo");
		}
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchExpCssdStore(fromDate,toDate,setName2,setId2,setCode2,batchNo,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
				JsonObject jsonResponse = 	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					
					//Set Name
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Set Id
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Set Code
					if(ed[7]!=null && !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//SendSetId
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Quantity
					if(ed[8]!=null && !ed[8].equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//BatchNo
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Expiry Date
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(sdf1.format(ed[4])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//type of strilization
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Status
					if(ed[6]!=null && !ed[6].equals("")){
						if(ed[6].toString().equalsIgnoreCase("AutoClaveProcess") || ed[6].toString().equalsIgnoreCase("ETO")){
							row.add(new JsonPrimitive("ReSterilization"));
						}else{
							row.add(new JsonPrimitive(ed[6].toString()));
						}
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		} 
	}
	
	 //Pallavi
	 public ActionForward searchExpRejectCssdStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			Date fromDate				=	null;
			Date toDate					=	null;
			String setName3				=	"";
			Long setId3					=	0l;
			String setCode3				=	"";
			String batchNo				=	"";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate1 = request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				toDate1 = request.getParameter("toDate");
			}
			if(request.getParameter("setName3")!=null && !request.getParameter("setName3").equals("")){
				setName3 = request.getParameter("setName3");
			}
			if(request.getParameter("setId3")!=null && !request.getParameter("setId3").equals("")){
				setId3 =Long.parseLong( request.getParameter("setId3"));
			}
			if(request.getParameter("setCode3")!=null && !request.getParameter("setCode3").equals("")){
				setCode3 =request.getParameter("setCode3");
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				batchNo = request.getParameter("batchNo");
			}
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
			EntityWithPageCount ep	=	dao.searchExpRejectCssdStore(fromDate,toDate,setName3,setId3,setCode3,batchNo,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(Object[] ed : list) {
						JsonArray row 	= 	new JsonArray();
						
						//Set Name
						if(ed[0]!=null && !ed[0].equals("")){
							row.add(new JsonPrimitive(ed[0].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Id
						if(ed[1]!=null && !ed[1].equals("")){
							row.add(new JsonPrimitive(ed[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Code
						if(ed[2]!=null && !ed[2].equals("")){
							row.add(new JsonPrimitive(ed[2].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//reqId
						if(ed[3]!=null && !ed[3].equals("")){
							row.add(new JsonPrimitive(ed[3].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//batch no
						if(ed[4]!=null && !ed[4].equals("")){
							row.add(new JsonPrimitive(ed[4].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Expiry Date
						if(ed[5]!=null && !ed[5].equals("")){
							row.add(new JsonPrimitive(sdf.format(ed[5])));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//type of strilization
						if(ed[6]!=null && !ed[6].equals("")){
							row.add(new JsonPrimitive(ed[6].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Status
						if(ed[7]!=null && !ed[7].equals("")){
							if(ed[7].toString().equalsIgnoreCase("AutoClaveProcess") || ed[7].toString().equalsIgnoreCase("ETO")){
								row.add(new JsonPrimitive("ReSterilization"));
							}else{
								row.add(new JsonPrimitive(ed[7].toString()));
							}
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			} 
		}
	 //Pallavi
	 public ActionForward searchCssdStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			Date fromDate				=	null;
			Date toDate					=	null;
			String batchNo				=	"";
			Long setId1					=	0l;
			String setCode1				= "";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate1 = request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				toDate1 = request.getParameter("toDate");
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
			}
			if(request.getParameter("setId1")!=null && !request.getParameter("setId1").equals("")){
				setId1 =Long.parseLong( request.getParameter("setId1"));
			}
			if(request.getParameter("setCode1")!=null && !request.getParameter("setCode1").equals("")){
				setCode1 =request.getParameter("setCode1");
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
				batchNo = request.getParameter("batchNo");
			}
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
			EntityWithPageCount ep	=	dao.searchCssdStore(fromDate,toDate,setId1,setCode1,batchNo,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(Object[] ed : list) {
						JsonArray row 	= 	new JsonArray();
						//Set Id
						if(ed[0]!=null && !ed[0].equals("")){
							row.add(new JsonPrimitive(ed[0].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Name
						if(ed[1]!=null && !ed[1].equals("")){
							row.add(new JsonPrimitive(ed[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Set Code
						if(ed[2]!=null && !ed[2].equals("")){
							row.add(new JsonPrimitive(ed[2].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//quantity
						if(ed[3]!=null && !ed[3].equals("")){
							row.add(new JsonPrimitive(ed[3].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//BatchNo
						if(ed[4]!=null && !ed[4].equals("")){
							row.add(new JsonPrimitive(ed[4].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Expiry Date
						if(ed[5]!=null && !ed[5].equals("")){
							row.add(new JsonPrimitive(sdf1.format(ed[5])));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//TypeOfSterilization
						if(ed[6]!=null && !ed[6].equals("")){
							row.add(new JsonPrimitive(ed[6].toString()));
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			} 
		}
	 public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			return mapping.findForward("success");
		}
	 public ProcessingAutoclaveTbl getRecentAutoClaveDetails(String generatedDate){
		ProcessingAutoclaveTbl autoClave = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ProcessingAutoclaverecentTbl autoClaveRecent = (ProcessingAutoclaverecentTbl) session.createQuery("from  ProcessingAutoclaverecentTbl p where "+util.getDateFunction()+"(p.generatedDate)= '"+generatedDate+"' order by recentId desc ").setMaxResults(1).uniqueResult();
			
			if(autoClaveRecent!=null){
				autoClave = (ProcessingAutoclaveTbl) session.createQuery("from  ProcessingAutoclaveTbl p where  p.autoId="+autoClaveRecent.getProcessingAutoclaveTbl().getAutoId()+" ").setMaxResults(1).uniqueResult();
				
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return autoClave;
	 }
	public String getRecentCycleNo(String generatedDate){
			String cycleNo="";
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				cycleNo =  (String) session.createQuery("select p.processingAutoclaveTbl.cycleNo from ProcessingAutoclaverecentTbl p where p.processingAutoclaveTbl.cycleNo!=null and "+util.getDateFunction()+"(p.generatedDate)= '"+generatedDate+"' order by recentId desc ").setMaxResults(1).uniqueResult();
				
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return cycleNo;
		 }
	
	public ActionForward displayrecallset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		try{
			ArrayList<CssdRequestDetailsTbl> List		=	new ArrayList<CssdRequestDetailsTbl>();
			String reqId			= "";
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				List = util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
				
			}
			request.setAttribute("requestCssdDisplay", List);
			request.setAttribute("requestId",reqId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("displayrecall");
	}
	 public ActionForward saveRecallSet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		  
		  
		  	try{
		  		CssdRequestDetailsTbl cssdreq				=	new CssdRequestDetailsTbl() ;
		  		MasterSetTbl msset                          =   new MasterSetTbl();
		  		MasterNursingStationTbl		fromstore			=	new MasterNursingStationTbl();
		  		String requestId							=	"";
				String setId								= 	"";
				String setCode								=	"";
				int deptId								= 	0;
				String comments								=	"";
				String recallComments						=	"";
				String issuedBy								=	"";
				String batchno								= "";
				boolean update = false;
				Date date                                   = new Date();
				SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				String currentDate                          = sdf.format(date);
				HttpSession session							=	request.getSession(false);
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(currentDate!=null && currentDate!=""){
					cssdreq.setDateOfRequest(sdf.parse(currentDate));	
				}
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					requestId = request.getParameter("requestId");
					
					cssdreq = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", requestId, "", "");
				}
				if(cssdreq!=null){
				if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
					cssdreq.setSetName(request.getParameter("setName"));
				}
				if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
					setId=request.getParameter("setId");
					msset.setSetId(Long.parseLong( setId));
					cssdreq.setMasterSetTbl(msset);
				}
				if(request.getParameter("setCode")!=null && !request.getParameter("setCode").equals("")){
					setCode=request.getParameter("setCode");
					msset.setSetCode( setCode);
					cssdreq.setMasterSetTbl(msset);
				}
				if(request.getParameter("departmentName")!=null && !request.getParameter("departmentName").equals("")){
					deptId = Integer.parseInt(request.getParameter("departmentName"));
					fromstore.setNursingStationId(deptId);
					cssdreq.setMasterNursingStationTbl(fromstore);
					
				}
				
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments = request.getParameter("comments");
					cssdreq.setComments(comments);
				}
				if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
					batchno = request.getParameter("batchNo");
					cssdreq.setBatchNo(batchno);
				}
				if(request.getParameter("issuedBy")!=null && !request.getParameter("issuedBy").equals("")){
					issuedBy = request.getParameter("issuedBy");
					cssdreq.setIssuedBy(issuedBy);
				}
				if(request.getParameter("recallComments")!=null && !request.getParameter("recallComments").equals("")){
					recallComments = request.getParameter("recallComments");
					cssdreq.setRecallComments(recallComments);
				}
				cssdreq.setStatus("Recall");
				 update = util.update(cssdreq);
				 
				}
				 if(update) {
				        request.setAttribute("status","Successfully Recall the Set  ");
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
	 public String getLoadNo(String generatedDate){
			String loadNo="";
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				loadNo =  (String) session.createQuery("select p.processingAutoclaveTbl.loadNo from ProcessingAutoclaverecentTbl p where p.processingAutoclaveTbl.loadNo!=null and "+util.getDateFunction()+"(p.generatedDate)= '"+generatedDate+"' order by recentId desc ").setMaxResults(1).uniqueResult();
				
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return loadNo;
		 }
}
