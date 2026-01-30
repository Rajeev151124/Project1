package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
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

import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Jan 1, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked"})
public class MMFIIntegrationDBAction extends DispatchAction{
	Utility util 									= 	Utility.getInstance();
	MMFIIntegrationDAO dao							=	new MMFIIntegrationDAO();
	org.apache.log4j.Logger log						=	Logger.getLogger(MMFIIntegrationDBAction.class);
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveMMFIIntegration(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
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
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag=false;
				int genRows								=	0;
				if(!request.getParameter("mmfiTablelength").equals("")) {
					genRows								=	Integer.parseInt(request.getParameter("mmfiTablelength"));
				}
				if(genRows!=0){
					for(int i=0;i<genRows;i++) {
						MasterMmfiIntegrationTbl bean	=	new MasterMmfiIntegrationTbl();
						MasterGroupTbl group			=	new MasterGroupTbl();
						MasterServiceEntityTbl ser		=	new MasterServiceEntityTbl();
						MasterLocationTbl loc			=	new MasterLocationTbl();
						MasterValuationClassTbl val		=	new MasterValuationClassTbl();
						MasterMovementTypeTbl move		=	new MasterMovementTypeTbl();
						MasterAccountKeyTbl accK		=	new MasterAccountKeyTbl();
						MasterTransactionTypesTbl trans =	new MasterTransactionTypesTbl();
						MasterGlAccountTbl cgl			=	new MasterGlAccountTbl();
						MasterGlAccountTbl dgl			=	new MasterGlAccountTbl();
						if(request.getParameter("txtRow"+i)!=null && !request.getParameter("txtRow"+i).equals("")){
							if(request.getParameter("groupId"+i)!=null && !request.getParameter("groupId"+i).equals("")){
								group.setGroupId(Integer.parseInt(request.getParameter("groupId"+i)));
								bean.setMasterGroupTbl(group);
							}
							if(request.getParameter("serviceEntityId"+i)!=null && !request.getParameter("serviceEntityId"+i).equals("")){
								ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId"+i)))	;
								bean.setMasterServiceEntityTbl(ser);
							}
							if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
								loc.setLocationId(Integer.parseInt(request.getParameter("locationId"+i)));
								bean.setMasterLocationTbl(loc);
							}
							if(request.getParameter("valuationClassId"+i)!=null && !request.getParameter("valuationClassId"+i).equals("")){
								val.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+i)));
								bean.setMasterValuationClassTbl(val);
							}
							if(request.getParameter("movementTypeId"+i)!=null && !request.getParameter("movementTypeId"+i).equals("")){
								move.setMovementTypeId(Integer.parseInt(request.getParameter("movementTypeId"+i)));
								bean.setMasterMovementTypeTbl(move);
							}
							if(request.getParameter("accountKeyId"+i)!=null && !request.getParameter("accountKeyId"+i).equals("")){
								accK.setAccountKeyId(Integer.parseInt(request.getParameter("accountKeyId"+i)));
								bean.setMasterAccountKeyTbl(accK);
							}
							if(request.getParameter("transactionTypeId"+i)!=null && !request.getParameter("transactionTypeId"+i).equals("")){
								trans.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeId"+i)));
								bean.setMasterTransactionTypesTbl(trans);
							}
							if(request.getParameter("credit"+i)!=null && !request.getParameter("credit"+i).equals("")){
								bean.setCreditPostingKey(request.getParameter("credit"+i));
							}
							if(request.getParameter("creditacc"+i)!=null && !request.getParameter("creditacc"+i).equals("")){
								cgl.setGlAccountId(Long.parseLong(request.getParameter("creditacc"+i)));
								bean.setMasterGlAccountTblByCreditGlAccountId(cgl);
							}
							if(request.getParameter("debit"+i)!=null && !request.getParameter("debit"+i).equals("")){
								bean.setDebitPostingKey(request.getParameter("debit"+i));
							}
							if(request.getParameter("debitacc"+i)!=null && !request.getParameter("debitacc"+i).equals("")){
								dgl.setGlAccountId(Long.parseLong(request.getParameter("debitacc"+i)));
								bean.setMasterGlAccountTblByDebitGlAccountId(dgl);
							}
							boolean flag			=	dao.checkRecordAvailability(bean);
							if(flag){
								bean.setGeneratedBy(genBy);
								saveFlag			=	util.save(bean);
							}
						}
					}
					if(saveFlag){
						request.setAttribute("status","Saved Successfully all records");
					}else{
						request.setAttribute("status","Failed to save");
					}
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchMMFIIntegration(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterMmfiIntegrationTbl> list	=	new ArrayList<MasterMmfiIntegrationTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned

		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterMmfiIntegrationTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getMmfiIntegrationId()));
				row.add(new JsonPrimitive(c.getMasterGroupTbl().getGroupDesc()));
				row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc()));
				row.add(new JsonPrimitive(c.getMasterLocationTbl().getLocationDesc()));
				row.add(new JsonPrimitive(c.getMasterValuationClassTbl().getValuationClassDesc()));
				row.add(new JsonPrimitive(c.getMasterMovementTypeTbl().getMovementTypeDesc()));
				row.add(new JsonPrimitive(c.getMasterAccountKeyTbl().getAccountKeyDesc()));
				row.add(new JsonPrimitive(c.getMasterTransactionTypesTbl().getTransactionTypeDesc()));
				row.add(new JsonPrimitive(c.getCreditPostingKey()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()));
				row.add(new JsonPrimitive(c.getDebitPostingKey()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()));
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
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return  MasterMmfiIntegrationTbl object
	 * @throws Exception
	 */
	public ActionForward displayMMFIIntegration(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterMmfiIntegrationTbl bean	=	(MasterMmfiIntegrationTbl)form;
			bean							=	dao.displayMMFIIntegration(bean);
			request.setAttribute("formBean",bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateMMFIIntegration(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			MasterMmfiIntegrationTbl bean		=	(MasterMmfiIntegrationTbl)form;	
			TokenProcessor tp					=	TokenProcessor.getInstance();
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
			if(tp.isTokenValid(request,true)) {
				boolean updateFlag					=	false;
				MasterGroupTbl group				=	new MasterGroupTbl();
				MasterServiceEntityTbl ser			=	new MasterServiceEntityTbl();
				MasterLocationTbl loc				=	new MasterLocationTbl();
				MasterValuationClassTbl val			=	new MasterValuationClassTbl();
				MasterMovementTypeTbl move			=	new MasterMovementTypeTbl();
				MasterAccountKeyTbl accK			=	new MasterAccountKeyTbl();
				MasterTransactionTypesTbl trans 	=	new MasterTransactionTypesTbl();
				MasterGlAccountTbl cgl				=	new MasterGlAccountTbl();
				MasterGlAccountTbl dgl				=	new MasterGlAccountTbl();
				if(request.getParameter("groupId")!=null && !request.getParameter("groupId").equals("")){
					group.setGroupId(Integer.parseInt(request.getParameter("groupId")));
					bean.setMasterGroupTbl(group);
				}
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")))	;
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("valuationClassId")!=null && !request.getParameter("valuationClassId").equals("")){
					val.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId")));
					bean.setMasterValuationClassTbl(val);
				}
				if(request.getParameter("movementTypeId")!=null && !request.getParameter("movementTypeId").equals("")){
					move.setMovementTypeId(Integer.parseInt(request.getParameter("movementTypeId")));
					bean.setMasterMovementTypeTbl(move);
				}
				if(request.getParameter("accountKeyId")!=null && !request.getParameter("accountKeyId").equals("")){
					accK.setAccountKeyId(Integer.parseInt(request.getParameter("accountKeyId")));
					bean.setMasterAccountKeyTbl(accK);
				}
				if(request.getParameter("transactionTypeId")!=null && !request.getParameter("transactionTypeId").equals("")){
					trans.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeId")));
					bean.setMasterTransactionTypesTbl(trans);
				}
				if(request.getParameter("credit")!=null && !request.getParameter("credit").equals("")){
					bean.setCreditPostingKey(request.getParameter("credit"));
				}
				if(request.getParameter("creditacc")!=null && !request.getParameter("creditacc").equals("")){
					cgl.setGlAccountId(Long.parseLong(request.getParameter("creditacc")));
					bean.setMasterGlAccountTblByCreditGlAccountId(cgl);
				}
				if(request.getParameter("debit")!=null && !request.getParameter("debit").equals("")){
					bean.setDebitPostingKey(request.getParameter("debit"));
				}
				if(request.getParameter("debitacc")!=null && !request.getParameter("debitacc").equals("")){
					dgl.setGlAccountId(Long.parseLong(request.getParameter("debitacc")));
					bean.setMasterGlAccountTblByDebitGlAccountId(dgl);
				}
				bean.setGeneratedBy(genBy);
				updateFlag						=	util.update(bean);
				if(updateFlag){
					request.setAttribute("status","Updated Successfully");
				}else{
					request.setAttribute("status","Failed to update");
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