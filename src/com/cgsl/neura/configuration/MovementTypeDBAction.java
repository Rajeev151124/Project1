package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AuditHeaderAssignmentTbl;
import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MovementTypeAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class MovementTypeDBAction extends DispatchAction {
			MovementTypeDAO dao				=	new MovementTypeDAO();
			Utility   util 					=	Utility.getInstance();
			SimpleDateFormat sdf	        =	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdft		    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			org.apache.log4j.Logger log		=	Logger.getLogger(MovementTypeDBAction.class);
/**
 * To Save MovementType
 * @return Action Forward object.
 */
	public ActionForward saveMovementType(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
			try{
				if(tp.isTokenValid(request,true)) {
					HttpSession session			=	request.getSession(false);
					MasterMovementTypeTbl bean	=	(MasterMovementTypeTbl)form;
					bean.setMovementTypeId(null);
					UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 	=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					bean.setUpdatedBy(null);
					bean.setUpdatedDatetime(null);
					bean.setBlocked(bean.getBlocked());
					if(request.getParameter("checkVal") != null && !request.getParameter("checkVal").equals("0") && !request.getParameter("checkVal").equals("")){
						bean.setBlocked((byte)1);
					}else{
						bean.setBlocked((byte)0);
					}
					boolean flag 			    = 	dao.checkAvailability(bean);
					if(flag) {
						bean.setMovementTypeCode(bean.getMovementTypeCode().toUpperCase());
						bean.setMovementTypeDesc(bean.getMovementTypeDesc().toUpperCase());
						boolean saveflag       	= 	util.save(bean);
						
						if(saveflag) {
							request.setAttribute("status","MovementType created successfully with MovementType Code : "+bean.getMovementTypeCode());
						}else{
							request.setAttribute("status","Failed To Create MovementType");
						}
					 }else{
						request.setAttribute("status","MovementType Code/Description Already Exist");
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
  * To Search MasterMovementTypeTbl.
  * @return Action Forward object.
  */
 public ActionForward searchMovementType(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterMovementTypeTbl> list	=	new ArrayList<MasterMovementTypeTbl>();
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
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterMovementTypeTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMovementTypeId()));
				if(l.getMovementTypeCode()!=null){
					row.add(new JsonPrimitive(l.getMovementTypeCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMovementTypeDesc()!=null){
					row.add(new JsonPrimitive(l.getMovementTypeDesc().toUpperCase()));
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
				if(l.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDatetime())));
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
 * @param  display into table.
 * @return ActionForward.
 */
 public ActionForward displayMovementType(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 	
	 MasterMovementTypeTbl bean 		   =    new MasterMovementTypeTbl();
	    try{
	    	 String movementID	 		   =	request.getParameter("movementTypeId");
	    	 bean            		       =	dao.getMasterMovementTypeDetails(movementID);
	    	 request.setAttribute("buttonText",new String("update"));
			 request.setAttribute("FormBean",bean);
	      }catch (Exception e) {
	    	  log.error(e);
		}
	    return mapping.findForward("display");
	 }
 /**
  * @param Update values into MasterMovementTypeTbl Table .
  * @return None.
  */
 	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
 		try{
 			MasterMovementTypeTbl bean			   =  	(MasterMovementTypeTbl) form;
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("movementTypeId") != null && !request.getParameter("movementTypeId").equals("")) {
					bean.setMovementTypeId(Integer.parseInt(request.getParameter("movementTypeId")));
				}
				
				boolean flag	=  	dao.checkAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDatetime(resultdate);
					bean.setMovementTypeCode(bean.getMovementTypeCode().toUpperCase());
					bean.setMovementTypeDesc(bean.getMovementTypeDesc().toUpperCase());
					
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("checkVal") != null && !request.getParameter("checkVal").equals("0") && !request.getParameter("checkVal").equals("")) {
						bean.setBlocked((byte)1);
					}else{
						bean.setBlocked((byte)0);
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Movement Type Updated Successfully With Movement Type code: "+bean.getMovementTypeCode());
					}else{
						request.setAttribute("status","Movement Type Failed TO Update");
					}
				} else {
					
					request.setAttribute("status","Movement Type Already Exist");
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
 	/**
 	 * To Reset movement Type.
 	 * @return Action Forward object.
 	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	return mapping.findForward("success");
 }
	/**
     * To Save movement Type to Account Key Assignment.
     * @return Action Forward object.
     */
  public ActionForward saveMovementTypeAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  		
	  MasterServiceEntityTbl  mst     		=	new MasterServiceEntityTbl();
	  		MasterAccountKeyTbl     mat     		=	new MasterAccountKeyTbl();
	  		MasterMovementTypeTbl   mmt    			=	new MasterMovementTypeTbl();
	  		ArrayList  list                         =	null;
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) {
			  boolean flag 							=	false;
			  MovementTypeAssignmentTbl bean         	=	(MovementTypeAssignmentTbl)form;
			  if(request.getParameter("serviceEntity") != null && !request.getParameter("serviceEntity").equals("")) {
				  mst.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				  bean.setMasterServiceEntityTbl(mst);
			  }if(request.getParameter("accountKey") != null && !request.getParameter("accountKey").equals("")) {
				   mat.setAccountKeyId(Integer.parseInt(request.getParameter("accountKey")));
				   bean.setMasterAccountKeyTbl(mat);
			  }if(request.getParameter("movementID") != null && !request.getParameter("movementID").equals("")) {
				   mmt.setMovementTypeId(Integer.parseInt(request.getParameter("movementID")));
				   bean.setMasterMovementTypeTbl(mmt);
			  } 
			  list						               =	dao.checkMovementTypeAssignAvailability(bean);
			  if(list.size()==0){
				  flag 							   =	util.save(bean); // saving masterServiceEntityTbl
			  }else{
				  request.setAttribute("message","This Movement Type Record already exist");						
			  }if(flag==true){
				  request.setAttribute("message","Movement Type Created Successfully");						
			  }
		  }else{
			  request.setAttribute("status","resubmit");
			  return mapping.findForward("reSubmit");
		  }
	  }catch (Exception e) {
		  log.error(e);
	  }
	  return mapping.findForward("success");
  }
	
  /**
   * To Search movement Type To account Type Assignment.
   * @return Action Forward object.
   */
  public ActionForward searchMovementTypeAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
	  Collection<MovementTypeAssignmentTbl> movementList	 =	new ArrayList<MovementTypeAssignmentTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMTAssign(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		movementList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse      					 =	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MovementTypeAssignmentTbl c : movementList){
				JsonArray row  =  new JsonArray();
				row.add(new JsonPrimitive(c.getMovementTypeAssignmentId()));
				row.add(new JsonPrimitive(c.getMasterMovementTypeTbl().getMovementTypeCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterMovementTypeTbl().getMovementTypeDesc().toUpperCase()));
				row.add(new JsonPrimitive(c. getMasterServiceEntityTbl().getServiceEntityCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterAccountKeyTbl().getAccountKeyCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterAccountKeyTbl().getAccountKeyDesc().toUpperCase()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
 
  
  /**
   * To Display  movement Type To account Type Assignment.
   * @return Action Forward object.
   */
  public ActionForward displayMovementTypeAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  
	  MovementTypeAssignmentTbl bean 		    =	new MovementTypeAssignmentTbl();
	    try{
	    	 String movementAssignID	 		=	request.getParameter("movementTypeID");
	    	 bean            		      		=	dao.getMasterMovementTypeAssignDetails(movementAssignID);
	    	 request.setAttribute("buttonText",new String("update"));
			 request.setAttribute("FormBean",bean);
	     }catch (Exception e) {
	    	 log.error(e);
		}
	    return mapping.findForward("display");
	 }

  	/**
  	 * To Update  movement Type To account Type Assignment.
  	 * @return Action Forward object.
  	 */
  	public ActionForward updateMovementTypeAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws ServletException{
  		
  		try{
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			if(tp.isTokenValid(request,true)) {
  				ArrayList list                   =	null;
				MovementTypeAssignmentTbl bean	 =	(MovementTypeAssignmentTbl)form;
				MasterServiceEntityTbl  mst      =	new MasterServiceEntityTbl();
		  		MasterAccountKeyTbl     mat      =	new MasterAccountKeyTbl();
		  		MasterMovementTypeTbl   mmt    	 =	new MasterMovementTypeTbl();
		  		if(request.getParameter("tempServiceEntity") != null && !request.getParameter("tempServiceEntity").equals("")) {
		  			mst.setServiceEntityId(Integer.parseInt(request.getParameter("tempServiceEntity")));
		  			bean.setMasterServiceEntityTbl(mst);
		  		}if(request.getParameter("accountKey") != null && !request.getParameter("accountKey").equals("")) {
		  			mat.setAccountKeyId(Integer.parseInt(request.getParameter("accountKey")));
		  			bean.setMasterAccountKeyTbl(mat);
		  		}if(request.getParameter("movementID") != null && !request.getParameter("movementID").equals("")) {
		  			mmt.setMovementTypeId(Integer.parseInt(request.getParameter("movementID")));
		  			bean.setMasterMovementTypeTbl(mmt);
		  		} 
		  		list							 =	dao.checkMovementAssignAvailability(bean);
		  		if(list.size()!=0){
		  			request.setAttribute("message","This Movement Type Record already Assigned/Exist");
		  		} else {
		  			ArrayList oldList		     =	dao.getMovementTypeAssignDetailsAudit(bean); 
		  			util.update(bean);
		  			ArrayList newList	             =	dao.getMovementTypeAssignDetailsAudit(bean);
		  			AuditHeaderAssignmentTbl assign =	new AuditHeaderAssignmentTbl();	
		  			for(int j=0;j<oldList.size();j++) {								
		  				Integer oldValue		     =	(Integer)oldList.get(j);
						if(!newList.contains(oldValue)) {
							assign.setDocumentId(bean.getMasterAccountKeyTbl().getAccountKeyId());
							String accountKeyDesc	 =	util.getAccountKeyDescFromAccountKeyId(bean.getMasterAccountKeyTbl().getAccountKeyId());
							assign.setDocumentDesc(accountKeyDesc);
							String bedName  		 =	util.getMovementTypeDescFromID(oldValue);
							assign.setColumnName(bedName);
							assign.setAssigmentDesc("movementType");
							UserProfilesTbl user     =	null;
							HttpSession userSession	 =	request.getSession(false);
							if(userSession.getAttribute("LoginUser")!=null) {
								user				 =	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
							assign.setUserProfilesTbl(user);
							long serverTime 		 =	System.currentTimeMillis(); // Get current server time.
							Date resultdate 			= 	new Date(serverTime);
							assign.setGeneratedDate(resultdate);
							util.save(assign);
						}								
		  			}
		  			request.setAttribute("message"," Movement Type Account Key Updated successfully ");
		  		}
  			}else{
  				request.setAttribute("status","resubmit");
  				return mapping.findForward("reSubmit");
  			}
  		}catch (Exception e) {
  			log.error(e);
  		}
  		return mapping.findForward("success");
  	}
}//End class.