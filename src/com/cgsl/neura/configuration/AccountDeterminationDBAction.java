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

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterAccountDeterminationTbl;
import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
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
 * Jan 1, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked"})

public class AccountDeterminationDBAction extends DispatchAction{
	Utility util 									= 	Utility.getInstance();
	AccountDeterminationDAO dao						=	new AccountDeterminationDAO();
	org.apache.log4j.Logger log						=	Logger.getLogger(AccountDeterminationDBAction.class);
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveAccountDetermination(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			HttpSession session								=	request.getSession(false);
			UserProfilesTbl user							=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy									=	user.getUserName()+"-";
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
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag=false;
				int genRows								=	0;
				if(!request.getParameter("acDtTablelength").equals("")) {
					genRows								=	Integer.parseInt(request.getParameter("acDtTablelength"));
				}
				if(genRows!=0){
					for(int i=0;i<genRows;i++) {
						MasterAccountDeterminationTbl bean	=	new MasterAccountDeterminationTbl();
						MasterGroupTbl group				=	new MasterGroupTbl();
						MasterServiceEntityTbl ser			=	new MasterServiceEntityTbl();
						MasterLocationTbl loc				=	new MasterLocationTbl();
						ChartOfAccountsTbl coa				=	new ChartOfAccountsTbl();
						MasterPatientcategoryTbl cat		=	new MasterPatientcategoryTbl();
						MasterTransactionTypesTbl trans 	=	new MasterTransactionTypesTbl();
						MasterDocumentTypeTbl doc			=	new MasterDocumentTypeTbl(); 
						MasterGlAccountTbl cgl				=	new MasterGlAccountTbl();
						MasterGlAccountTbl dgl				=	new MasterGlAccountTbl();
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
							if(request.getParameter("coaId"+i)!=null && !request.getParameter("coaId"+i).equals("")){
								coa.setChartOfAccountsId(Integer.parseInt(request.getParameter("coaId"+i)));
								bean.setChartOfAccountsTbl(coa);
							}
							if(request.getParameter("patientCatId"+i)!=null && !request.getParameter("patientCatId"+i).equals("")){
								cat.setPatientCategoryId(Integer.parseInt(request.getParameter("patientCatId"+i)));
								bean.setMasterPatientcategoryTbl(cat);
							}
							if(request.getParameter("transactionTypeId"+i)!=null && !request.getParameter("transactionTypeId"+i).equals("")){
								trans.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeId"+i)));
								bean.setMasterTransactionTypesTbl(trans);
							}
							if(request.getParameter("documentTypeId"+i)!=null && !request.getParameter("documentTypeId"+i).equals("")){
								doc.setDocumentTypeId(Integer.parseInt(request.getParameter("documentTypeId"+i)));
								bean.setMasterDocumentTypeTbl(doc);
							}
							if(request.getParameter("credit"+i)!=null && !request.getParameter("credit"+i).equals("")){
								bean.setCreditPostingKey(request.getParameter("credit"+i));
								if(bean.getCreditPostingKey().equalsIgnoreCase("credit")){
									if(request.getParameter("creditacc"+i)!=null && !request.getParameter("creditacc"+i).equals("")){
										cgl.setGlAccountId(Long.parseLong(request.getParameter("creditacc"+i)));
										bean.setMasterGlAccountTblByCreditGlAccountId(cgl);
									}
								}else{
									if(request.getParameter("creditacc"+i)!=null && !request.getParameter("creditacc"+i).equals("")){
										dgl.setGlAccountId(Long.parseLong(request.getParameter("creditacc"+i)));
										bean.setMasterGlAccountTblByDebitGlAccountId(cgl);
									}
								}
							}
							if(request.getParameter("debit"+i)!=null && !request.getParameter("debit"+i).equals("")){
								bean.setDebitPostingKey(request.getParameter("debit"+i));
								if(bean.getDebitPostingKey().equalsIgnoreCase("debit")){
									if(request.getParameter("debitacc"+i)!=null && !request.getParameter("debitacc"+i).equals("")){
										dgl.setGlAccountId(Long.parseLong(request.getParameter("debitacc"+i)));
										bean.setMasterGlAccountTblByDebitGlAccountId(dgl);
									}
								}else{
									if(request.getParameter("debitacc"+i)!=null && !request.getParameter("debitacc"+i).equals("")){
										cgl.setGlAccountId(Long.parseLong(request.getParameter("debitacc"+i)));
										bean.setMasterGlAccountTblByCreditGlAccountId(dgl);
									}
								}
							}
							if(request.getParameter("groupId"+i)!=null && !request.getParameter("groupId"+i).equals("") && request.getParameter("serviceEntityId"+i)!=null && !request.getParameter("serviceEntityId"+i).equals("") && request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("") && 
									request.getParameter("coaId"+i)!=null && !request.getParameter("coaId"+i).equals("") && request.getParameter("patientCatId"+i)!=null && !request.getParameter("patientCatId"+i).equals("") && request.getParameter("transactionTypeId"+i)!=null && !request.getParameter("transactionTypeId"+i).equals("") &&
									request.getParameter("documentTypeId"+i)!=null && !request.getParameter("documentTypeId"+i).equals("") && request.getParameter("creditacc"+i)!=null && !request.getParameter("creditacc"+i).equals("") && 
									request.getParameter("creditacc"+i)!=null && !request.getParameter("creditacc"+i).equals("") && request.getParameter("debit"+i)!=null && !request.getParameter("debit"+i).equals("") && request.getParameter("debitacc"+i)!=null && !request.getParameter("debitacc"+i).equals("")){
								boolean flag			=	dao.checkRecordAvailability(bean);
								if(flag){
									bean.setGeneratedBy(genBy);
									saveFlag			=	util.save(bean);
								}
							}
						}
					}
					if(saveFlag){
						request.setAttribute("status","Saved Successfully ");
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
	public ActionForward searchAccountDetermination(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		Collection<MasterAccountDeterminationTbl> list	=	new ArrayList<MasterAccountDeterminationTbl>();
		/*
		String fromDate1		=	request.getParameter("fromDate1");
		String toDate1			=	request.getParameter("toDate1");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		 */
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
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size();
		
		
		/*
		List<MasterAccountDeterminationTbl> mmfiList	= 	new LinkedList<MasterAccountDeterminationTbl>();
		
		for(MasterAccountDeterminationTbl c : list) {
			if(	(c.getMasterGroupTbl()!=null && c.getMasterGroupTbl().getGroupDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterServiceEntityTbl()!=null && c.getMasterServiceEntityTbl().getServiceEntityDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				||(c.getMasterLocationTbl()!=null && c.getMasterLocationTbl().getLocationDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getChartOfAccountsTbl()!=null && c.getChartOfAccountsTbl().getChartOfAccountsDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterPatientcategoryTbl()!=null && c.getMasterPatientcategoryTbl().getPatientCategoryDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterDocumentTypeTbl()!=null && c.getMasterDocumentTypeTbl().getDocumentTypeDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterTransactionTypesTbl()!=null && c.getMasterTransactionTypesTbl().getTransactionTypeDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| c.getCreditPostingKey().toLowerCase().contains(param.sSearch.toLowerCase())
				|| (c.getMasterGlAccountTblByCreditGlAccountId() !=null && c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterGlAccountTblByCreditGlAccountId() !=null &&c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| c.getDebitPostingKey().toLowerCase().contains(param.sSearch.toLowerCase())
				|| (c.getMasterGlAccountTblByDebitGlAccountId() !=null &&c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode().toLowerCase().contains(param.sSearch.toLowerCase()))
				|| (c.getMasterGlAccountTblByDebitGlAccountId()!=null && c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountLongDesc().toLowerCase().contains(param.sSearch.toLowerCase()))) {
				mmfiList.add(c); // add Cost Center Hierarchies that matches given search criterion
			}
		}
		iTotalDisplayRecords 					= 	mmfiList.size(); // number of mmfiList that match search criterion should be returned
		final int sortColumnIndex 				= 	param.iSortColumnIndex;
		final int sortDirection 				= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(mmfiList, new Comparator<MasterAccountDeterminationTbl>() {
			//@Override
			public int compare(MasterAccountDeterminationTbl p1, MasterAccountDeterminationTbl p2) {	
				switch(sortColumnIndex) {
					case 1:
						return p1.getMasterGroupTbl().getGroupDesc().compareTo(p2.getMasterGroupTbl().getGroupDesc())*sortDirection;
					case 2:
						return p1.getMasterServiceEntityTbl().getServiceEntityDesc().compareTo(p2.getMasterServiceEntityTbl().getServiceEntityDesc()) * sortDirection;
					case 3:
						return p1.getMasterLocationTbl().getLocationDesc().compareTo(p2.getMasterLocationTbl().getLocationDesc()) * sortDirection;
					case 4:
						return p1.getChartOfAccountsTbl().getChartOfAccountsDesc().compareTo(p2.getChartOfAccountsTbl().getChartOfAccountsDesc()) * sortDirection;
					case 5:
						return p1.getMasterPatientcategoryTbl().getPatientCategoryDesc().compareTo(p2.getMasterPatientcategoryTbl().getPatientCategoryDesc()) * sortDirection;
					case 6:
						return p1.getMasterTransactionTypesTbl().getTransactionTypeDesc().compareTo(p2.getMasterTransactionTypesTbl().getTransactionTypeDesc()) * sortDirection;
					case 7:
						return p1.getMasterDocumentTypeTbl().getDocumentTypeDesc().compareTo(p2.getMasterDocumentTypeTbl().getDocumentTypeDesc()) * sortDirection;
					case 8:
						return p1.getCreditPostingKey().compareTo(p2.getCreditPostingKey()) * sortDirection;
					case 9:
						return p1.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode().compareTo(p2.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode()) * sortDirection;
					case 10:
						return p1.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc().compareTo(p2.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()) * sortDirection;
					case 11:
						return p1.getDebitPostingKey().compareTo(p2.getDebitPostingKey()) * sortDirection;
					case 12:
						return p1.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode().compareTo(p2.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode()) * sortDirection;
					case 13:
						return p1.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc().compareTo(p2.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()) * sortDirection;
				}
				return 0;
			}
		});
		if(mmfiList.size() < param.iDisplayStart + param.iDisplayLength) {
			mmfiList 			= 	mmfiList.subList(param.iDisplayStart, mmfiList.size());
		} else {
			mmfiList 			= 	mmfiList.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}*/
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterAccountDeterminationTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				if(c.getMasterAccountDeterminationId()!=null){
					row.add(new JsonPrimitive(c.getMasterAccountDeterminationId()));
				}else{
					row.add(new JsonPrimitive(0));
				}
				if(c.getMasterGroupTbl()!=null && c.getMasterGroupTbl().getGroupDesc()!=null && !c.getMasterGroupTbl().getGroupDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterGroupTbl().getGroupDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterServiceEntityTbl()!=null && c.getMasterServiceEntityTbl()!=null && !c.getMasterServiceEntityTbl().getServiceEntityDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterLocationTbl()!=null && c.getMasterLocationTbl().getLocationDesc()!=null && !c.getMasterLocationTbl().getLocationDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getChartOfAccountsTbl()!=null && c.getChartOfAccountsTbl().getChartOfAccountsDesc()!=null && !c.getChartOfAccountsTbl().getChartOfAccountsDesc().equals("")){
					row.add(new JsonPrimitive(c.getChartOfAccountsTbl().getChartOfAccountsDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterPatientcategoryTbl()!=null && c.getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null && !c.getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterPatientcategoryTbl().getPatientCategoryDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterTransactionTypesTbl()!=null && c.getMasterTransactionTypesTbl().getTransactionTypeDesc()!=null && !c.getMasterTransactionTypesTbl().getTransactionTypeDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterTransactionTypesTbl().getTransactionTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterDocumentTypeTbl()!=null && c.getMasterDocumentTypeTbl().getDocumentTypeDesc()!=null && !c.getMasterDocumentTypeTbl().getDocumentTypeDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterDocumentTypeTbl().getDocumentTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getCreditPostingKey()!=null && !c.getCreditPostingKey().equals("")){
					row.add(new JsonPrimitive(c.getCreditPostingKey()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterGlAccountTblByCreditGlAccountId()!=null && c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode()!=null && !c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode().equals("")){
					row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterGlAccountTblByCreditGlAccountId()!=null && c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()!=null && !c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getDebitPostingKey()!=null && !c.getDebitPostingKey().equals("")){
					row.add(new JsonPrimitive(c.getDebitPostingKey()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterGlAccountTblByDebitGlAccountId()!=null && c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode()!=null && !c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode().equals("")){
					row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterGlAccountTblByDebitGlAccountId()!=null && c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()!=null && !c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc().equals("")){
					row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()));
				
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*row.add(new JsonPrimitive(c.getMasterAccountDeterminationId()));
				row.add(new JsonPrimitive(c.getMasterGroupTbl().getGroupDesc()));
				row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc()));
				row.add(new JsonPrimitive(c.getMasterLocationTbl().getLocationDesc()));
				row.add(new JsonPrimitive(c.getChartOfAccountsTbl().getChartOfAccountsDesc()));
				row.add(new JsonPrimitive(c.getMasterPatientcategoryTbl().getPatientCategoryDesc()));
				row.add(new JsonPrimitive(c.getMasterTransactionTypesTbl().getTransactionTypeDesc()));
				row.add(new JsonPrimitive(c.getMasterDocumentTypeTbl().getDocumentTypeDesc()));
				row.add(new JsonPrimitive(c.getCreditPostingKey()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountCode()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()));
				row.add(new JsonPrimitive(c.getDebitPostingKey()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountCode()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()));*/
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
	public ActionForward displayAccountDetermination(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterAccountDeterminationTbl bean	=	(MasterAccountDeterminationTbl)form;
			bean								=	dao.displayAccountDetermination(bean);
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
	
	public ActionForward updateAccountDetermination(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			MasterAccountDeterminationTbl bean	=	(MasterAccountDeterminationTbl)form;	
			TokenProcessor tp					=	TokenProcessor.getInstance();
			HttpSession session					=	request.getSession(false);
			UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy						=	user.getUserName()+"-";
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
				ChartOfAccountsTbl coa				=	new ChartOfAccountsTbl();
				MasterPatientcategoryTbl cat		=	new MasterPatientcategoryTbl();
				MasterTransactionTypesTbl trans 	=	new MasterTransactionTypesTbl();
				MasterDocumentTypeTbl doc			=	new MasterDocumentTypeTbl(); 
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
				if(request.getParameter("coaId")!=null && !request.getParameter("coaId").equals("")){
					coa.setChartOfAccountsId(Integer.parseInt(request.getParameter("coaId")));
					bean.setChartOfAccountsTbl(coa);
				}
				if(request.getParameter("patientCatId")!=null && !request.getParameter("patientCatId").equals("")){
					cat.setPatientCategoryId(Integer.parseInt(request.getParameter("patientCatId")));
					bean.setMasterPatientcategoryTbl(cat);
				}
				if(request.getParameter("transactionTypeId")!=null && !request.getParameter("transactionTypeId").equals("")){
					trans.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeId")));
					bean.setMasterTransactionTypesTbl(trans);
				}
				if(request.getParameter("documentTypeId")!=null && !request.getParameter("documentTypeId").equals("")){
					doc.setDocumentTypeId(Integer.parseInt(request.getParameter("documentTypeId")));
					bean.setMasterDocumentTypeTbl(doc);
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
				/*if(request.getParameter("groupId")!=null && !request.getParameter("groupId").equals("") && request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("") && request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("") && 
						request.getParameter("coaId")!=null && !request.getParameter("coaId").equals("") && request.getParameter("patientCatId")!=null && !request.getParameter("patientCatId").equals("") && request.getParameter("transactionTypeId")!=null && !request.getParameter("transactionTypeId").equals("") &&
						request.getParameter("documentTypeId")!=null && !request.getParameter("documentTypeId").equals("") && request.getParameter("creditacc")!=null && !request.getParameter("creditacc").equals("") && 
						request.getParameter("creditacc")!=null && !request.getParameter("creditacc").equals("") && request.getParameter("debit")!=null && !request.getParameter("debit").equals("") && request.getParameter("debitacc")!=null && !request.getParameter("debitacc").equals("")){
					*/bean.setGeneratedBy(genBy);
					updateFlag						=	util.update(bean);
					if(updateFlag){
						request.setAttribute("status","Updated Successfully");
					}else{
						request.setAttribute("status","Failed to update");
					}
				/*}else{
					request.setAttribute("status","Failed to update");
				}*/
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