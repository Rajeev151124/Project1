
package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.DocumentTransactionTbl;
import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})

 public class TransactionTypeDBAction extends DispatchAction {
	 TransactionTypeDAO dao 				=	new TransactionTypeDAO();
	 Utility util 							=	Utility.getInstance();
	 SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	 SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	 /**
	 * To save transaction type details 
     * @param code object .
     * @return string.
     */
	 public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		 
		 try{
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				MasterTransactionTypesTbl bean			    =	(MasterTransactionTypesTbl)form;
				HttpSession session			        		=	request.getSession(false);
				bean.setTransactionTypeId(null);
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy								=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 							=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				boolean flag								=	dao.checkTransactionAvailability(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					
					if(saveflag) {
						
						request.setAttribute("status","Transaction Type created successfully with Code : "+bean.getTransactionTypeCode());
					}else{
						
						request.setAttribute("status","Failed To Create Transaction Type");
					}
				 }else{
					 
					request.setAttribute("status","Transaction Type Code/Description Already Exist");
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

	 /**
	 * To search transaction type details 
     * @return list.
     */
	 public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		 
		 Collection<MasterTransactionTypesTbl> list	 =	new ArrayList<MasterTransactionTypesTbl>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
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
				JsonObject jsonResponse      =	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(MasterTransactionTypesTbl l : list){
					JsonArray row  =  new JsonArray();
					row.add(new JsonPrimitive(l.getTransactionTypeId()));
					if(l.getTransactionTypeCode()!=null){
						row.add(new JsonPrimitive(l.getTransactionTypeCode().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getTransactionTypeDesc()!=null){
						row.add(new JsonPrimitive(l.getTransactionTypeDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(l.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getUpdatedBy()!=null){
						row.add(new JsonPrimitive(l.getUpdatedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getUpdatedDateTime()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out   =	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    }else{
			    	return null;
			    }
			}catch (JsonIOException e) {
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
	 }
	 /**
	 * To display transaction type details by sending transaction typeId 
     * @param code integer .
     * @return string.
     */
	 public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	
		 try{
	 		MasterTransactionTypesTbl  vo				=	(MasterTransactionTypesTbl)form;
			vo									 		=	dao. getTransactionDetails(vo);
			request.setAttribute("transactionlist",vo);
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("FormBean",vo);
	 	}catch(Exception e){
	 		e.printStackTrace();
	 	}
		return mapping.findForward("display");
	 }
	 /**
	 * To update transaction type details  
     * @param code object .
     * @return string.
     */
	 public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException{
		 
		 try{
			 MasterTransactionTypesTbl bean			   =  	(MasterTransactionTypesTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("uomSpId") != null && !request.getParameter("uomSpId").equals("")) {
					bean.setTransactionTypeId(Integer.parseInt(request.getParameter("uomSpId")));
				}
				boolean flag	=  	dao.checkTransactionAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDateTime(resultdate);
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						
						request.setAttribute("status","Transaction Type Updated Successfully With Transaction Type code: "+bean.getTransactionTypeCode());
					}else{
						
						request.setAttribute("status","Transaction Type Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Transaction Type Already Exist");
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
		
	 /*Transaction type and document type assignment*/
	 /**
	 * To save Document transaction type details 
     * @param code object .
     * @return string.
     */
	 public ActionForward saveAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
		 boolean flag2=false;
			int flag3=0;
			try{
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					DocumentTransactionTbl bean = (DocumentTransactionTbl)form;
					MasterTransactionTypesTbl trantbl			=	new MasterTransactionTypesTbl();
					MasterDocumentTypeTbl docTbl				=	new MasterDocumentTypeTbl();
					MasterServiceEntityTbl serTbl				=	new MasterServiceEntityTbl();
					MasterLocationTbl locTbl					=	new MasterLocationTbl();
					Integer serviceEntityId						=	0;
					Integer locationId							=	0;
					Integer docTypeId							=	0;
					if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
						serviceEntityId							=	Integer.parseInt(request.getParameter("serviceEntityId"));
						serTbl.setServiceEntityId(serviceEntityId);
					}
					if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
						locationId								=	Integer.parseInt(request.getParameter("locationId"));
						locTbl.setLocationId(locationId);
					}
					if(request.getParameter("documentTypeId")!=null && !request.getParameter("documentTypeId").equals("")){
						docTypeId								=	Integer.parseInt(request.getParameter("documentTypeId"));
						docTbl.setDocumentTypeId(docTypeId);
					}
					bean.setMasterServiceEntityTbl(serTbl);
					bean.setMasterLocationTbl(locTbl);
					bean.setMasterDocumentTypeTbl(docTbl);
					boolean flag 								=	dao.checkAssignRecordAvailability(bean);
				   	if(!flag){
						String values[] 						=	request.getParameterValues("transactionTypeId");
						if(values.length>0){
					    	for(int i=0;i<values.length;i++){
					    		trantbl.setTransactionTypeId(Integer.parseInt(values[i]));
					    		bean.setMasterTransactionTypesTbl(trantbl);
							    flag2							=	dao.checkTransactionPreviousAssignment(bean);
								if(!flag2){
									flag3							=	1;
									util.save(bean);
								}else{
									flag3=2;
									break;
								}
							}
							if(flag3==1){
								request.setAttribute("Success","Successfully assigned Transaction types to Document Types : ");
								String desc = util.getDocumentTypeNameFromId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
								request.setAttribute("LocationID",desc);
								request.setAttribute("DivisionAssignBean",null);	 
							}else{
								request.setAttribute("Success","Transaction Type already assigned to another Document Type");
								String desc= util.getTransactionTypeNameFromId(bean.getMasterTransactionTypesTbl().getTransactionTypeId());
								request.setAttribute("LocationID",desc);
							}
						}
				   	}else{
				   		request.setAttribute("Success","Transaction types Exist for this Document Types : ");
						String desc = util.getDocumentTypeNameFromId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
						request.setAttribute("LocationID",desc);
						request.setAttribute("DivisionAssignBean",null);	 
				   	}
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch(Exception e){
				request.setAttribute("Success","Fail to assign Transaction Types");
			}
			return mapping.findForward("success");
	 }
	 /**
	 * To search transaction type details 
     * @return list.
     */
	 public ActionForward searchAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 try{ 
			 DocumentTransactionTbl bean = (DocumentTransactionTbl)form;
			 MasterDocumentTypeTbl docTbl				=	new MasterDocumentTypeTbl();
			 MasterServiceEntityTbl serTbl				=	new MasterServiceEntityTbl();
			 MasterLocationTbl locTbl					=	new MasterLocationTbl();
			 Integer serviceEntityId						=	0;
			 Integer locationId							=	0;
			 Integer docTypeId							=	0;
			 if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
				 serviceEntityId							=	Integer.parseInt(request.getParameter("serviceEntityId"));
				 serTbl.setServiceEntityId(serviceEntityId);
				 bean.setMasterServiceEntityTbl(serTbl);
			 }
			 if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
				 locationId								=	Integer.parseInt(request.getParameter("locationId"));
				 locTbl.setLocationId(locationId);
				 bean.setMasterLocationTbl(locTbl);
			 }
			 if(request.getParameter("documentTypeId")!=null && !request.getParameter("documentTypeId").equals("")){
				 docTypeId								=	Integer.parseInt(request.getParameter("documentTypeId"));
				 docTbl.setDocumentTypeId(docTypeId);
				 bean.setMasterDocumentTypeTbl(docTbl);
			 }
			 String listOfParameters = dao.searchAssign(bean);
			 if(!listOfParameters.equals("")){
				 request.setAttribute("ListOfDivisions",listOfParameters);
				 request.setAttribute("update","update");
			 }else{
				 request.setAttribute("Success","There are no Transaction Types assigned to Document Types  : ");
				 String desc = util.getDocumentTypeNameFromId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
				 request.setAttribute("LocationID",desc);
			 }
			 request.setAttribute("DivisionAssignBean",bean);
		 }catch(Exception e){}
		 return mapping.findForward("success");
	 } 
	 public ActionForward resetAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 try{ 
			 request.setAttribute("DivisionAssignBean",null);
		 }catch(Exception e){}
		 return mapping.findForward("success");
	 }
	 /**
	  * To update DocumentTransactionTbl details  
	  * @param code object .
	  * @return string.
	  */
	 public ActionForward updateAssignment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		 
		 boolean flag2=false;
		 int flag3=0;
		 try{ 
			 TokenProcessor tp		=	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) { 
				 DocumentTransactionTbl bean 				= 	(DocumentTransactionTbl)form;
				 MasterTransactionTypesTbl trantbl			=	new MasterTransactionTypesTbl();
				 MasterDocumentTypeTbl docTbl				=	new MasterDocumentTypeTbl();
				 MasterServiceEntityTbl serTbl				=	new MasterServiceEntityTbl();
				 MasterLocationTbl locTbl					=	new MasterLocationTbl();
				 Integer serviceEntityId						=	0;
				 Integer locationId							=	0;
				 Integer docTypeId							=	0;
				 if(request.getParameter("tempServiceEntity")!=null && !request.getParameter("tempServiceEntity").equals("")){
					 serviceEntityId							=	Integer.parseInt(request.getParameter("tempServiceEntity"));
					 serTbl.setServiceEntityId(serviceEntityId);
				 }
				 if(request.getParameter("tempLocation")!=null && !request.getParameter("tempLocation").equals("")){
					 locationId								=	Integer.parseInt(request.getParameter("tempLocation"));
					 locTbl.setLocationId(locationId);
				 }
				 if(request.getParameter("tempDocument")!=null && !request.getParameter("tempDocument").equals("")){
					 docTypeId								=	Integer.parseInt(request.getParameter("tempDocument"));
					 docTbl.setDocumentTypeId(docTypeId);
				 }
				 bean.setMasterServiceEntityTbl(serTbl);
				 bean.setMasterLocationTbl(locTbl);
				 bean.setMasterDocumentTypeTbl(docTbl);
				 ArrayList oldList							=	dao.getDocTypetoTransTypeDetailsAudit(bean);
				 dao.deleteAssignment(bean);
				 String values[] 							=	request.getParameterValues("transactionTypeId");
				 if(values.length>0){
					 for(int i=0;i<values.length;i++){
						 trantbl.setTransactionTypeId(Integer.parseInt(values[i]));
						 bean.setMasterTransactionTypesTbl(trantbl);
						 flag2								=	dao.checkTransactionPreviousAssignment(bean);
						 if(!flag2){
							 flag3							=	1;
							 util.save(bean);
						 }else{
							 flag3							=	2;
							 break;
						 }
					 }
					 ArrayList newList						=	dao.getDocTypetoTransTypeDetailsAudit(bean);
					AuditHeaderAssignmentTbl assign 		=   new AuditHeaderAssignmentTbl();						
					for(int j=0;j<oldList.size();j++) {								
						Integer oldValue		    		=	(Integer)oldList.get(j);
						if(!newList.contains(oldValue)) {
							assign.setDocumentId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
							String deptName					=	util.getDocumentTypeNameFromId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
							assign.setDocumentDesc(deptName);
							//assign.setColumnId(oldValue);
							String wardName					=	util.getTransactionTypeNameFromId(oldValue);
							assign.setColumnName(wardName);
							assign.setAssigmentDesc("TransactionTypeName");
							UserProfilesTbl user			=	null;
							HttpSession userSession			=	request.getSession(false);
							if(userSession.getAttribute("LoginUser")!=null){
								user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
							assign.setUserProfilesTbl(user);
							long serverTime 				= 	System.currentTimeMillis(); // Get current server time.
							Date resultdate 				= 	new Date(serverTime);
							assign.setGeneratedDate(resultdate);
							util.save(assign);
						}								
					}
					 if(flag3==1){	      
						 request.setAttribute("Success","Successfully assigned updated Transaction types to Document Types : ");
						 String desc 						= 	util.getDocumentTypeNameFromId(bean.getMasterDocumentTypeTbl().getDocumentTypeId());
						 request.setAttribute("LocationID",desc);	 
					 }else{
						 request.setAttribute("Success","Transaction Type is already assigned to another Document Type");
						 String desc						= 	util.getTransactionTypeNameFromId(bean.getMasterTransactionTypesTbl().getTransactionTypeId());
						 request.setAttribute("LocationID",desc);
					 }	
				 }	
				 request.setAttribute("DivisionAssignBean",null);
			 }else{
				 request.setAttribute("status","resubmit");
				 return mapping.findForward("reSubmit");
			 }	 
		 }catch(Exception e){
			 request.setAttribute("Success","Fail to update the Assignment Transaction Types to Document Types : ");
		 }
		 return mapping.findForward("success");
	 }
 }