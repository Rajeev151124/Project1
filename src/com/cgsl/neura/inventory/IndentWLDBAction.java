package com.cgsl.neura.inventory;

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
import org.hibernate.Session;

import com.cgsl.neura.bean.IndentHeaderTbl;
import com.cgsl.neura.bean.IndentIssueHeaderTbl;
import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.IndentItemTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.StockReturnHeaderTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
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
@SuppressWarnings({"unchecked","rawtypes"})
public class IndentWLDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(IndentWLDBAction.class);
	Utility util						=	Utility.getInstance();
	IndentWLDAO dao						=	new IndentWLDAO();
	SimpleDateFormat sdf2 				= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT				=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf3				=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward searchIndentWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer loginUserStoreCode	=	0;
		if( user.getMasterStoreTbl()!=null){
		loginUserStoreCode      = user.getMasterStoreTbl().getStoreId();
		}
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String fromStore		=	"";
		String toStore			=	"";
		Long indentID			=	null;
		String status			=	"";
		
		if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
			fromDate1 = request.getParameter("fromDate");
			
		}
		if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
			toDate1 = request.getParameter("toDate");
			
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
			
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
			
		}
		if(request.getParameter("indentID")!=null && !request.getParameter("indentID").equals("")){
			indentID = Long.parseLong(request.getParameter("indentID"));
			
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
			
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
		
		EntityWithPageCount ep	=	dao.searchIndentWL(fromDate,toDate,fromStore,toStore,indentID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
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
				//Indent Id
				
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//from store desc
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//To store desc
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Login By
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Approved By
				if(ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//generated Time
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Status
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//IssuedQty
				if(ed[10]!=null && !ed[10].equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Rejected Reason
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Issued Date & Time
				if(ed[8]!=null && !ed[8].equals("")){
					row.add(new JsonPrimitive(sdf.format(ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Remarks by Sub Store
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
	public ActionForward getIssueIndentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			IndentHeaderTbl ihbean             				=	new IndentHeaderTbl();
			ArrayList<IndentIssueItemTbl> indenIssueListBean=	new ArrayList<IndentIssueItemTbl>();
			String indentHeaderId 							= 	"";
			String fromStore 								= 	"";
			String toStore 									= 	"";
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore = request.getParameter("toStore");
			}
			if(request.getParameter("indentHeaderId")!=null && !request.getParameter("indentHeaderId").equals("")){
				indentHeaderId = request.getParameter("indentHeaderId");
				indenIssueListBean = util.tableDetails("IndentItemTbl", "indentHeaderTbl.indentHeaderId", indentHeaderId);
			}
			request.setAttribute("issueIndentBean", ihbean);
			request.setAttribute("issueBeanList", indenIssueListBean);
			request.setAttribute("fromStoreDesc",fromStore);
			request.setAttribute("toStoreDesc",toStore);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("issueIndent");
	}
	public ActionForward displayIssueIndentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			ArrayList<IndentIssueItemTbl> indenIssueListBean		=	new ArrayList<IndentIssueItemTbl>();
			ArrayList<IndentIssueItemTbl> indenIssueListBean1		=	new ArrayList<IndentIssueItemTbl>();
			String indentHeaderId 									= 	"";
			String fromStore 										= 	"";
			String toStore 											= 	"";
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore = request.getParameter("toStore");
			}
			if(request.getParameter("indentHeaderId")!=null && !request.getParameter("indentHeaderId").equals("")){
				indentHeaderId = request.getParameter("indentHeaderId");
				indenIssueListBean = util.tableDetails("IndentItemTbl", "indentHeaderTbl.indentHeaderId", indentHeaderId);
			}
			
			if(request.getParameter("indentHeaderId")!=null && !request.getParameter("indentHeaderId").equals("")){
				indentHeaderId = request.getParameter("indentHeaderId");
				indenIssueListBean1 = util.tableDetails("IndentIssueItemTbl", "indentIssueHeaderTbl.indentHeaderTbl.indentHeaderId", indentHeaderId);
			}
			
			request.setAttribute("issueBeanList", indenIssueListBean);
			request.setAttribute("indenIssueListBean", indenIssueListBean1);
			request.setAttribute("fromStoreDesc",fromStore);
			request.setAttribute("toStoreDesc",toStore);
			request.setAttribute("buttonText", "Issued");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("issueIndent");
	}
	public ActionForward getReturnsReceiveDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			StockReturnHeaderTbl sRetHeadbean             	=	new StockReturnHeaderTbl();
			ArrayList<StockReturnItemTbl> list				=	null;
			String returnHeaderId 							= 	"";
			String fromStore 								= 	"";
			String toStore 									= 	"";
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore = request.getParameter("toStore");
			}
			if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
				returnHeaderId = request.getParameter("returnHeaderId");
				if(returnHeaderId != null && !returnHeaderId.equals("")) {
					list	=	dao.getReturnsReceiveDetails(Long.parseLong(returnHeaderId));
				}
			}
			request.setAttribute("returnIndentBean", sRetHeadbean);
			request.setAttribute("returnBeanList", list);
			request.setAttribute("fromStoreDesc",fromStore);
			request.setAttribute("toStoreDesc",toStore);
			request.setAttribute("buttontext", "Accepted");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("returndisplay");
	}
	public ActionForward displayCreateIndentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String indentHeaderId					=	 request.getParameter("indentHeaderId");
		ArrayList<IndentItemTbl> list			=	null;
		if(indentHeaderId != null && !indentHeaderId.equals("")) {
			list	=	dao.getCreateIndentDetails(Long.parseLong(indentHeaderId));
		}
		request.setAttribute("itemBean2", list);
		request.setAttribute("indentHeaderId", indentHeaderId);
		request.setAttribute("buttonText","Accept");
		return mapping.findForward("display");
	}
	
	public ActionForward searchReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer loginUserStoreCode	=	0;
		if(user.getMasterStoreTbl()!=null){
			loginUserStoreCode          = user.getMasterStoreTbl().getStoreId();
		}
		
		Date fromDate				=	null;
		Date toDate					=	null;
		Long returnID 				=	0l;
		String status 				= 	"";
		
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
			
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
			
		}
		if(request.getParameter("returnID")!=null && !request.getParameter("returnID").equals("")){
			returnID = Long.parseLong(request.getParameter("returnID"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
		}
		Collection<Object[]> list		=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param = 	DataTablesParamUtility.getParam(request);
		String sEcho 					= 	param.sEcho;
		long pageNo						=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchReturn(fromDate,toDate,request.getParameter("fromStore"),request.getParameter("toStore"),returnID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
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
				//return Id
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//return by
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//approved By
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//from store
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//to store
				if(ed[4]!=null&& !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//  date & time
				if(ed[5]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks by SubStore
				if(ed[6] !=null&& !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks by mainstore
				if(ed[7] !=null&& !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//status
				if(ed[8]!= null && !ed[8].equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//substore Status
				if(ed[9]!= null && !ed[9].equals("")){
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
	
	public ActionForward saveIssueIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<IndentIssueItemTbl> list			=	new ArrayList<IndentIssueItemTbl>();
		ArrayList<IndentItemTbl> listItemTbl		=	new ArrayList<IndentItemTbl>();
		try{
			int tableLength							=	0;
			IndentIssueItemTbl itemBean				=	null;
			IndentIssueHeaderTbl headerBean			=	new IndentIssueHeaderTbl();
			MsMatServiceHeaderSpTbl mmserhead		=	null;
			IndentHeaderTbl indenhead				=	new IndentHeaderTbl();
			MasterStoreTbl masterstoretbl			=	null;
			IndentItemTbl itemTbl 					= 	null;
			boolean updateitem						=	false;
			String 	returnStr						=	"";
			String indentHeaderId					= 	"";
			long totalReqQty						=	0l;
			long totalIssuedQty						=	0l;
			long approvedQty						=	0l;
			String itemId							=	"";
			int 	movType							=	303;
			String toStoreId						=	"";
			String date								=	"";
			String dateTime							=	"";
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=   (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy 							=   user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("indentId")!=null && !request.getParameter("indentId").equals("")){
				indentHeaderId = request.getParameter("indentId");
				indenhead.setIndentHeaderId(Long.parseLong(indentHeaderId));
				headerBean.setIndentHeaderTbl(indenhead);
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				masterstoretbl						=	new MasterStoreTbl();
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
				headerBean.setMasterStoreTblforfromstore(masterstoretbl);
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStoreId			=	request.getParameter("toStore");
				masterstoretbl						=	new MasterStoreTbl();
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("toStore")));
				headerBean.setMasterStoreTblfortostore(masterstoretbl);
			}
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
				 SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				 date = request.getParameter("date");
				 dateTime = request.getParameter("date")+" "+ request.getParameter("time");
				 headerBean.setGeneratedTime(sd.parse(dateTime));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				headerBean.setLoginBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				headerBean.setRemarks(request.getParameter("remarks"));
			}
			headerBean.setGeneratedBy(genBy);
			headerBean.setGeneratedDate(new Date(System.currentTimeMillis()));
			
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("matTblLength"));
				for(int i=1; i<=tableLength; i++) {
					itemBean				=	new IndentIssueItemTbl() ;
					if(request.getParameter("requiredQty"+i)!=null && !request.getParameter("requiredQty"+i).equals("")){
						itemBean.setRequestQty(Long.parseLong(request.getParameter("requiredQty"+i)));
						totalReqQty=totalReqQty+Long.parseLong(request.getParameter("requiredQty"+i));
					}
					if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
						if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
							mmserhead		=	new MsMatServiceHeaderSpTbl();
							mmserhead.setMaterialServiceSpId(request.getParameter("materialID"+i));
							itemBean.setMsMatServiceHeaderSpTbl(mmserhead);
						}
						if(request.getParameter("indentItemId"+i)!=null && !request.getParameter("indentItemId"+i).equals("")){
							itemId=request.getParameter("indentItemId"+i);
							itemTbl = (IndentItemTbl)util.getObjectWithTwoConditions("IndentItemTbl", "indentItemId", request.getParameter("indentItemId"+i), "", "");
							itemBean.setIndentItemTbl(itemTbl);
						}
						if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
							itemBean.setUom(request.getParameter("uom"+i));
						}
						if(request.getParameter("QtyonHand"+i)!=null && !request.getParameter("QtyonHand"+i).equals("")){
							itemBean.setQuantityOnHand(Long.parseLong(request.getParameter("QtyonHand"+i)));
						}
						if(request.getParameter("requiredQty"+i)!=null && !request.getParameter("requiredQty"+i).equals("")){
							itemBean.setRequestQty(Long.parseLong(request.getParameter("requiredQty"+i)));
						}
						
						//sending Main store to SAP
						if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
							itemBean.setStore(request.getParameter("toStore"));
						}
						if(request.getParameter("plant")!=null && !request.getParameter("plant").equals("")){
							itemBean.setPlant(request.getParameter("plant"));
						}
						if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
							SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
							String batchWithqtyMrp = request.getParameter("batchNo"+i);
						    String batchWithQtyMrpMfgDate[] = batchWithqtyMrp.split(",");
						    
						    String batchNo = batchWithQtyMrpMfgDate[0].toString();
						    String quantity = batchWithQtyMrpMfgDate[1].toString();
						    String mrp = batchWithQtyMrpMfgDate[2].toString();
						    String mfgDate=batchWithQtyMrpMfgDate[3].toString();
						    
						    itemBean.setStock(Double.parseDouble(quantity));
						    itemBean.setBatchNum(batchNo);
						    itemBean.setMrp((Double.parseDouble(mrp)));
						    itemBean.setMfgDate(mfgDateFmt.parse(mfgDate));  
						    
						    itemTbl.setBatchNum(batchNo);
						    itemTbl.setMfgDate(mfgDateFmt.parse(mfgDate));	
						    String expDate = dao.getExpiryDate(itemBean);
						    itemBean.setExpiryDate(mfgDateFmt.parse(expDate));
							itemTbl.setExpiryDate(mfgDateFmt.parse(expDate));
							
						}
						
						if(request.getParameter("issuedQty"+i)!=null && !request.getParameter("issuedQty"+i).equals("")){
							itemTbl.setIssueQty(Long.parseLong(request.getParameter("issuedQty"+i)));
							itemBean.setIssueQty(Long.parseLong(request.getParameter("issuedQty"+i)));
							itemTbl.setTotalapproveQty(approvedQty);
						}
						listItemTbl.add(itemTbl);
						list.add(itemBean);
					}
				}
			}
			synchronized (this) {
				if(movType==303){
					if(! itemId.equals(null) && !itemId.equals("")){
						returnStr	=	util.issueIndent(list,toStoreId,genBy,date,dateTime,user.getMasterServiceEntityTbl().getServiceEntityId());
					}
				}
				if(returnStr!=null && returnStr.contains("Fail")){
					request.setAttribute("status",returnStr);
				}else if(returnStr!=null && returnStr.contains("Success")){
					IndentIssueItemTbl	itembeantbl	=	null;
					if(listItemTbl!=null && listItemTbl.size()>0){
						for(IndentItemTbl i:listItemTbl){
							i.setIndentClearenceNo(returnStr);
							util.update(i);
						}
					}
					if(list!=null && list.size()>0){
						boolean save = util.save(headerBean);
						if(save){
							for(int i=0; i<list.size(); i++) {
								Long indentIssueHeaderId=headerBean.getIndentIssueHeaderId();
								if(indentIssueHeaderId!=null && indentIssueHeaderId>0){
									itembeantbl	=	(IndentIssueItemTbl)list.get(i);
									headerBean.setIndentIssueHeaderId(indentIssueHeaderId);
									itembeantbl.setIndentIssueHeaderTbl(headerBean);
									itembeantbl.setIndentClearenceNo(returnStr);
								}
								updateitem = util.save(itembeantbl);
								totalIssuedQty	=	totalIssuedQty+itembeantbl.getIssueQty();
							}
							if(updateitem){
								if(indentHeaderId!=null && !indentHeaderId.equals("")){
									IndentHeaderTbl header = (IndentHeaderTbl)util.getObjectWithTwoConditions("IndentHeaderTbl", "indentHeaderId", indentHeaderId, "", "");
									if(header!=null){
										if(totalIssuedQty==totalReqQty){
											header.setStatus("Issued");
										}else if(totalReqQty>totalIssuedQty){
											header.setStatus("Partial Issued");
										}
										util.update(header);
										request.setAttribute("status","Successfully Issue Indent Details Saved");
									}	
								}
							}
						}else{
							request.setAttribute("status","Transaction Failed");
						}
					}
				}
				list.clear();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward savePartialIssueIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<IndentIssueItemTbl> list							=	new ArrayList<IndentIssueItemTbl>();
		ArrayList<IndentItemTbl> listItemTbl						=	new ArrayList<IndentItemTbl>();
		try{
			int tableLength							= 0;
			IndentIssueItemTbl itemBean				=	null;
			MsMatServiceHeaderSpTbl mmserhead		=	null;
			IndentIssueHeaderTbl headerBean			=	null;
			IndentHeaderTbl indenhead				=	new IndentHeaderTbl();
			MasterStoreTbl masterstoretbl			=	null;
			IndentItemTbl itemTbl 					= 	null;
			String 	returnStr						=	"";
			String indentHeaderId					= 	"";
			long totalReqQty						=	0l;
			String itemId							=	"";
			int 	movType							=	303;
			String toStoreId						=	"";
			String date								=	"";
			String dateTime							=	"";
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+user.getEmpDetailsTbl();
			}
			if(request.getParameter("indentId")!=null && !request.getParameter("indentId").equals("")){
				indentHeaderId = request.getParameter("indentId");
				headerBean		=	(IndentIssueHeaderTbl)util.getObjectWithTwoConditions("IndentIssueHeaderTbl", "indentHeaderTbl.indentHeaderId", indentHeaderId, "", "");
				indenhead.setIndentHeaderId(Long.parseLong(indentHeaderId));
				headerBean.setIndentHeaderTbl(indenhead);
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				masterstoretbl						=	new MasterStoreTbl();
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
				headerBean.setMasterStoreTblforfromstore(masterstoretbl);
			}
			
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				masterstoretbl				=	new MasterStoreTbl();
				toStoreId					=	request.getParameter("toStore");
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("toStore")));
				headerBean.setMasterStoreTblfortostore(masterstoretbl);
			}
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
				 SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				 date = request.getParameter("date");
				 dateTime = request.getParameter("date")+" "+ request.getParameter("time");
				 headerBean.setGeneratedTime(sd.parse(dateTime));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				headerBean.setLoginBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				headerBean.setRemarks(request.getParameter("remarks"));
			}
			headerBean.setGeneratedBy(genBy);
			headerBean.setGeneratedDate(new Date(System.currentTimeMillis()));			
			
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("matTblLength"));
				for(int i=1; i<=tableLength; i++) {
					itemBean				=	new IndentIssueItemTbl() ;
					if(request.getParameter("requiredQty"+i)!=null && !request.getParameter("requiredQty"+i).equals("")){
						itemBean.setRequestQty(Long.parseLong(request.getParameter("requiredQty"+i)));
						totalReqQty=totalReqQty+Long.parseLong(request.getParameter("requiredQty"+i));
					}
					if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
						if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
							mmserhead		=	new MsMatServiceHeaderSpTbl();
							mmserhead.setMaterialServiceSpId(request.getParameter("materialID"+i));
							itemBean.setMsMatServiceHeaderSpTbl(mmserhead);
						}
						if(request.getParameter("indentItemId"+i)!=null && !request.getParameter("indentItemId"+i).equals("")){
							itemId=request.getParameter("indentItemId"+i);
							itemTbl = (IndentItemTbl)util.getObjectWithTwoConditions("IndentItemTbl", "indentItemId", request.getParameter("indentItemId"+i), "", "");
							itemTbl.setIndentItemId(Long.parseLong(itemId));
							itemBean.setIndentItemTbl(itemTbl);
						}
						if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
							itemBean.setUom(request.getParameter("uom"+i));
						}
						if(request.getParameter("QtyonHand"+i)!=null && !request.getParameter("QtyonHand"+i).equals("")){
							itemBean.setQuantityOnHand(Long.parseLong(request.getParameter("QtyonHand"+i)));
						}
						if(request.getParameter("requiredQty"+i)!=null && !request.getParameter("requiredQty"+i).equals("")){
							itemBean.setRequestQty(Long.parseLong(request.getParameter("requiredQty"+i)));
						}
						
						//sending Main store to SAP
						if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
							itemBean.setStore(request.getParameter("toStore"));
						}
						if(request.getParameter("plant")!=null && !request.getParameter("plant").equals("")){
							itemBean.setPlant(request.getParameter("plant"));
						}
						if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
							SimpleDateFormat mfgDateFmt				=	new SimpleDateFormat("dd/MM/yyyy");
							String batchWithqtyMrp = request.getParameter("batchNo"+i);
						    String batchWithQtyMrpMfgDate[] = batchWithqtyMrp.split(",");
						    String batchNo = batchWithQtyMrpMfgDate[0].toString();
						    String quantity = batchWithQtyMrpMfgDate[1].toString();
						    String mrp = batchWithQtyMrpMfgDate[2].toString();
						    String mfgDate=batchWithQtyMrpMfgDate[3].toString();
						    itemBean.setStock(Double.parseDouble(quantity));
						    itemBean.setBatchNum(batchNo);
						    itemBean.setMrp((Double.parseDouble(mrp)));
						    itemBean.setMfgDate(mfgDateFmt.parse(mfgDate));
						    itemTbl.setBatchNum(batchNo);
						    itemTbl.setMfgDate(mfgDateFmt.parse(mfgDate));
						    String expDate = dao.getExpiryDate(itemBean);
						    itemBean.setExpiryDate(mfgDateFmt.parse(expDate));
							itemTbl.setExpiryDate(mfgDateFmt.parse(expDate));
						}
						if(request.getParameter("issuedQty"+i)!=null && !request.getParameter("issuedQty"+i).equals("")){
							long itemsId=Long.parseLong(request.getParameter("indentItemId"+i));
	 						Long issueQty=getIssueQty(itemsId);
							if(issueQty!=null && issueQty>0){
								itemTbl.setIssueQty(issueQty+Long.parseLong(request.getParameter("issuedQty"+i)));
								itemBean.setIssueQty(Long.parseLong(request.getParameter("issuedQty"+i)));
							}else{
								issueQty=0l;
								itemTbl.setIssueQty(issueQty+Long.parseLong(request.getParameter("issuedQty"+i)));
								itemBean.setIssueQty(Long.parseLong(request.getParameter("issuedQty"+i)));
							}}
							listItemTbl.add(itemTbl);
							list.add(itemBean);
						}
				}
				if(movType==303){
					if(! itemId.equals(null) && !itemId.equals("")){
						returnStr	=	util.issueIndent(list,toStoreId,genBy,date,dateTime,user.getMasterServiceEntityTbl().getServiceEntityId());
					}
				}
			}
			synchronized (this) {
				if(!returnStr.equals("")){
					if(returnStr!=null && returnStr.contains("Fail")){
						request.setAttribute("status",returnStr);
					}else if(returnStr!=null && returnStr.contains("Success")){
						IndentIssueItemTbl	itembeantbl	=	null;
						long totalIssuedQty						=	0l;
						if(listItemTbl!=null && listItemTbl.size()>0){
							for(IndentItemTbl i:listItemTbl){
								i.setIndentClearenceNo(returnStr);
								util.update(i);
							}
						}
						if(list!=null && list.size()>0){
							boolean update = util.update(headerBean);
							if(update){
								for(int i=0; i<list.size(); i++) {
									Long indentIssueHeaderId=headerBean.getIndentIssueHeaderId();
									if(indentIssueHeaderId!=null && indentIssueHeaderId>0){
										itembeantbl	=	(IndentIssueItemTbl)list.get(i);
										headerBean.setIndentIssueHeaderId(indentIssueHeaderId);
										itembeantbl.setIndentIssueHeaderTbl(headerBean);
										itembeantbl.setIndentClearenceNo(returnStr);
									}
									 util.update(itembeantbl);
									long itemsId=itembeantbl.getIndentItemTbl().getIndentItemId();
									Long issueQty	=	getIssueQty(itemsId);	
									totalIssuedQty	=	totalIssuedQty+issueQty;
								}
								if(indentHeaderId!=null && !indentHeaderId.equals("")){
									IndentHeaderTbl header = (IndentHeaderTbl)util.getObjectWithTwoConditions("IndentHeaderTbl", "indentHeaderId", indentHeaderId, "", "");
									if(header!=null){
										if(totalIssuedQty==totalReqQty){
											header.setStatus("Issued");
										}else if(totalReqQty>totalIssuedQty){
											header.setStatus("Partial Issued");
										}
										util.update(header);
										request.setAttribute("status","Successfully Issue Indent Details Saved");
									}	
								}	
							}else{
								request.setAttribute("status","Transaction Failed");
							}
						}
						
					}
					list.clear();
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public Long getIssueQty(long itemsId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select i.issueQty from IndentItemTbl i WHERE i.indentItemId='"+itemsId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
		
	//new
	public ActionForward updateReturnsReceive(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		int tableLength							= 0;
		String 	returnStr						=	"";
		ArrayList list							=	new ArrayList();
		try{
			StockReturnHeaderTbl indentStockbean=   null;
			StockReturnItemTbl stockItembean	=	null;
			boolean update 						=   false;
			String returnHeaderId				= 	"";
			long sentQty						=	0l;
			long totalSentQty					=	0l;
			long ReceivedQty					=	0l;
			String returnItemId					=	"";
			String fromStoreId					=	"";
			   if(request.getParameter("returnId")!=null && !request.getParameter("returnId").equals("")){
				   returnHeaderId	= request.getParameter("returnId");
				indentStockbean		= (StockReturnHeaderTbl) util.getObject("StockReturnHeaderTbl", "returnHeaderId", "", 0, Long.parseLong(request.getParameter("returnId")));
			    }
				if(request.getParameter("remarks1")!=null && !request.getParameter("remarks1").equals("")){
					indentStockbean.setRemarksByMainStore(request.getParameter("remarks1"));
				}
				
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("matTblLength"));
					for(int i=1; i<=tableLength; i++) {
						long receivedQty				=	0l;
						
						if(request.getParameter("sentQty"+i)!=null && !request.getParameter("sentQty"+i).equals("")){
							sentQty = Long.parseLong(request.getParameter("sentQty"+i));
							totalSentQty=totalSentQty+Long.parseLong(request.getParameter("sentQty"+i));
						}
						if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){
							if(request.getParameter("returnItemId"+i)!=null && !request.getParameter("returnItemId"+i).equals("")){
								returnItemId=request.getParameter("returnItemId"+i);
								stockItembean		= (StockReturnItemTbl) util.getObjectForIndent("StockReturnItemTbl", "returnItemId", "", 0, Long.parseLong(request.getParameter("returnItemId"+i)));
							}	
							if(request.getParameter("ReceivedQty"+i)!=null && !request.getParameter("ReceivedQty"+i).equals("")){
								stockItembean.setRecievedQty(Long.parseLong(request.getParameter("ReceivedQty"+i)));
								receivedQty	=	Long.parseLong(request.getParameter("ReceivedQty"+i));
							}
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								fromStoreId		=	request.getParameter("fromStore");
								stockItembean.setStore(request.getParameter("toStore"));
							}
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								stockItembean.setPlant(request.getParameter("matPlant"+i));
							}
							if(Long.parseLong(returnHeaderId)!=0){
								indentStockbean.setReturnHeaderId(Long.parseLong(returnHeaderId));
								stockItembean.setStockReturnHeaderTbl(indentStockbean);
							}
							if(sentQty==receivedQty){
								stockItembean.setAcceptFlag("1");
							}else{
								stockItembean.setAcceptFlag("0");
							}
							list.add(stockItembean);
						}
					}
					if(! returnItemId.equals(null) && !returnItemId.equals("")){
						returnStr	=	util.updateReturnsReceive(list, fromStoreId);
					}
				}
				synchronized (this) {
					if(returnStr!=null && returnStr.contains("Fail")){
						request.setAttribute("status",returnStr);
					}else{
						StockReturnItemTbl	stockRetunItembean	=	null;
						if(list!=null && list.size()>0){
							boolean updateIndentBean = util.update(indentStockbean);
							if(updateIndentBean){
								for(int i=0; i<list.size(); i++) {
									stockRetunItembean	=	(StockReturnItemTbl)list.get(i);
									update = util.update(stockRetunItembean);
									String retunItemId=stockRetunItembean.getReturnItemId().toString();
									if(update){
										totalSentQty	=	getTotalSentQty(Long.parseLong(returnHeaderId));
									    ReceivedQty		=	getTotalReceivedQtyForAccept(Long.parseLong(returnHeaderId));
									    stockItembean = (StockReturnItemTbl)util.getObjectWithTwoConditions("StockReturnItemTbl", "returnItemId", retunItemId, "", "");
									}
								}
								if(returnHeaderId!=null && !returnHeaderId.equals("")){
									StockReturnHeaderTbl header = (StockReturnHeaderTbl)util.getObjectWithTwoConditions("StockReturnHeaderTbl", "returnHeaderId", returnHeaderId, "", "");
									if(header!=null){
										if(totalSentQty==ReceivedQty){
											header.setMainstoreStatus("Accepted");
										}else if(totalSentQty>ReceivedQty){
											header.setMainstoreStatus("Partial Accepted");
										}
										util.update(header);
										request.setAttribute("status","Successfully Accepted");
									}
								}
							}
						}else{
							request.setAttribute("status","Failed To Accept");
						}
					}
					list.clear();
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
			return mapping.findForward("success");
		}

	public ActionForward rejected(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		IndentHeaderTbl indntHdrTbl = null;
		try{
			String currentAction 	= 	"";
			String indentHeaderId 	= 	"";
			String message 			= 	"";
			boolean updateFlag 		= 	false;
			if(request.getParameter("indentID")!=null && !request.getParameter("indentID").equals("")){
				indentHeaderId = request.getParameter("indentID");
				indntHdrTbl = (IndentHeaderTbl)util.getObjectWithTwoConditions("IndentHeaderTbl", "indentHeaderId", indentHeaderId, "", "");
			}
			if(indntHdrTbl!=null){
				currentAction  = "Rejected";
				indntHdrTbl.setStatus(currentAction);
				updateFlag 	   = util.update(indntHdrTbl);
			}
			if(updateFlag){
				message = "success";
			}else{
				message = "failure";
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(message);
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
		}
		return mapping.findForward("success");
	}
	//sunayana
	
	//new
	public ActionForward returnrejected(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		int tableLength						= 	0;
		String 	returnStr					=	"";
		ArrayList list						=	new ArrayList();
		try{
			StockReturnHeaderTbl indentStockbean	=   null;
			StockReturnItemTbl stockItembean		=	null;
			boolean update 							=   false;
			boolean updateIndentBean				=	false;
			String returnHeaderId					= 	"";
			long totalSentQty						=	0l;
			long totalReceiveQty					=	0l;
			long ReceivedQty						=	0l;
			String returnItemId						=	"";
			String fromStoreId						=	"";
			   if(request.getParameter("returnId")!=null && !request.getParameter("returnId").equals("")){
				   returnHeaderId	= request.getParameter("returnId");
				indentStockbean		= (StockReturnHeaderTbl) util.getObject("StockReturnHeaderTbl", "returnHeaderId", "", 0, Long.parseLong(request.getParameter("returnId")));
			    }
				if(request.getParameter("rejectReason")!=null && !request.getParameter("rejectReason").equals("")){
					indentStockbean.setRejectedReason(request.getParameter("rejectReason"));
				}
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					tableLength = Integer.parseInt(request.getParameter("matTblLength"));
					for(int i=1; i<=tableLength; i++) {
						if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){
							if(request.getParameter("returnItemId"+i)!=null && !request.getParameter("returnItemId"+i).equals("")){
								returnItemId=request.getParameter("returnItemId"+i);
								stockItembean		= (StockReturnItemTbl) util.getObjectForIndent("StockReturnItemTbl", "returnItemId", "", 0, Long.parseLong(request.getParameter("returnItemId"+i)));
							}	
							if(request.getParameter("ReceivedQty"+i)!=null && !request.getParameter("ReceivedQty"+i).equals("")){
								stockItembean.setRecievedQty(Long.parseLong(request.getParameter("ReceivedQty"+i)));
							}
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								fromStoreId			=	request.getParameter("fromStore");
								stockItembean.setStore(request.getParameter("fromStore"));
							}
							if(Long.parseLong(returnHeaderId)!=0){
								indentStockbean.setReturnHeaderId(Long.parseLong(returnHeaderId));
								stockItembean.setStockReturnHeaderTbl(indentStockbean);
							}
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								stockItembean.setPlant(request.getParameter("matPlant"+i));
							}
							stockItembean.setDeleteFlag("1");
							list.add(stockItembean);
						}
					}
					if(! returnItemId.equals(null) && !returnItemId.equals("")){
						returnStr	=	util.updateReturnsReceive(list, fromStoreId);
					}
				}
				if(returnStr!=null && returnStr.contains("Fail")){
					request.setAttribute("status",returnStr);
				}else{
					StockReturnItemTbl	stockRetunItembean	=	null;
					if(list!=null && list.size()>0){
						updateIndentBean = util.update(indentStockbean);
						if(updateIndentBean){
							for(int i=0; i<list.size(); i++) {
								stockRetunItembean	=	(StockReturnItemTbl)list.get(i);
								update = util.update(stockRetunItembean);
								String retunItemId=stockRetunItembean.getReturnItemId().toString();
								if(update){
									totalSentQty	=	getTotalSentQty(Long.parseLong(returnHeaderId));
								    ReceivedQty		=	getTotalReceivedQtyForReject(Long.parseLong(returnHeaderId));
								    stockItembean = (StockReturnItemTbl)util.getObjectWithTwoConditions("StockReturnItemTbl", "returnItemId", retunItemId, "", "");
								}
							}
							if(returnHeaderId!=null && !returnHeaderId.equals("")){
								StockReturnHeaderTbl header = (StockReturnHeaderTbl)util.getObjectWithTwoConditions("StockReturnHeaderTbl", "returnHeaderId", returnHeaderId, "", "");
								if(header!=null){
									if(totalSentQty==ReceivedQty){
										header.setMainstoreStatus("Rejected");
									}else if(totalSentQty>ReceivedQty){
										header.setMainstoreStatus("Partial Accepted");
									}
									util.update(header);
									request.setAttribute("status","Successfully Rejected");
								}
							}
						}
					}else{
						request.setAttribute("status","Failed To Reject");
					}
				}
				if(updateIndentBean){
					StockReturnHeaderTbl item = (StockReturnHeaderTbl)util.getObjectWithTwoConditions("StockReturnHeaderTbl", "returnHeaderId", returnHeaderId, "", "");
				    totalSentQty	=	getTotalSentQty(Long.parseLong(returnHeaderId));
				    ReceivedQty		=	getTotalReceivedQty(Long.parseLong(returnHeaderId));
					if(item!=null){
						if(totalSentQty==ReceivedQty){
							item.setMainstoreStatus("Rejected");
						}else if(totalReceiveQty<totalSentQty){
							item.setMainstoreStatus("Partial Accepted");
						}
						util.update(item);
					}
					request.setAttribute("status","Successfully  Rejected");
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
	
	public ActionForward returnIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		try{
			    StockReturnHeaderTbl  returnheader		= new StockReturnHeaderTbl();
			    MasterStoreTbl masterstoretbl           =  null;
			    MasterStoreTbl masterstoretbl1          =  null; 
				StockReturnItemTbl returnItem           =  null;
				MsMatServiceHeaderSpTbl msserviceheadersp= new MsMatServiceHeaderSpTbl();
				int countrows=Integer.parseInt(request.getParameter("matTblLength"));
				if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
					masterstoretbl = new MasterStoreTbl();
					masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
					 returnheader.setMasterStoreTblforfromstore(masterstoretbl);
				}
				if(request.getParameter("date")!=null && !request.getParameter("date").equals("") && request.getParameter("time")!=null ){
					String dateTime = request.getParameter("date")+" "+ request.getParameter("time");
					returnheader.setGeneratedTime(sdf.parse(dateTime));
				}
				if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
					masterstoretbl1=new MasterStoreTbl();
					masterstoretbl1.setStoreId(Integer.parseInt(request.getParameter("toStore")));
					returnheader.setMasterStoreTblfortostore(masterstoretbl1);
				}
				if(request.getParameter("username")!=null && !request.getParameter("username").equals("")){
					returnheader.setLoginBy(request.getParameter("username"));
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					returnheader.setRemarks(request.getParameter("remarks"));
				}
				    util.save(returnheader);
					Long returnHeaderId=returnheader.getReturnHeaderId();
				for(int i=1;i<=countrows;i++){
					returnItem=new StockReturnItemTbl();
					if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
						msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialName"+i));
						returnItem.setMsMatServiceHeaderSpTbl(msserviceheadersp);
					}
					if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
						returnItem.setDescription(request.getParameter("materialDesc"+i));
					}
					if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
						returnItem.setUom(request.getParameter("UOM"+i));
					}
					if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
						returnItem.setQuantityOnHand(Long.parseLong(request.getParameter("quantOnHand"+i)));
					}
					if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
						returnItem.setRemarks(request.getParameter("remarks"+i));
					}
					if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
						returnItem.setReturnQuantity(Long.parseLong(request.getParameter("reqdQuant"+i)));
					}
					if(request.getParameter("batchNo"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
						SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
					    String batchWithexpDate = request.getParameter("batchNo"+i);
					    String batchWithExpDate[] = batchWithexpDate.split(",");
					    String batchNo = batchWithExpDate[0].toString();
					    String expDate = batchWithExpDate[1].toString();
					    returnItem.setBatchNo(batchNo);
					    returnItem.setExpiryDate(expiryDate.parse(expDate));
					}
					   returnItem.setStatus("pending");
					if(returnHeaderId!=0){
						returnheader.setReturnHeaderId(returnHeaderId);
						returnItem.setStockReturnHeaderTbl(returnheader);
					}
					 util.save(returnItem);
					
				 }
			       response.getWriter().print(String.valueOf(returnHeaderId));
			       response.setContentType("text/html");
		           PrintWriter out 				= 	response.getWriter();
		           out.flush();
		           if(!response.isCommitted()){
		    	      return mapping.findForward("success");
		           } else {
		    	    return null;
		          }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("failure");
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String indentHeaderId					=	 request.getParameter("indentHeaderId");
		ArrayList<IndentItemTbl> list			=	null;
		if(indentHeaderId != null && !indentHeaderId.equals("")) {
			list	=	dao.display(Long.parseLong(indentHeaderId));
			
		}
		request.setAttribute("itemBean1", list);
		return mapping.findForward("display");
	}
	public ActionForward returndisplay(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String returnHeaderId						=	 request.getParameter("returnHeaderId");
		ArrayList<StockReturnItemTbl> list			=	null;
		if(returnHeaderId != null && !returnHeaderId.equals("")) {
			list	=	dao.returndisplay(Long.parseLong(returnHeaderId));
			
		}
		request.setAttribute("itemBean1", list);
		return mapping.findForward("returndisplay");
	}
	
	public Long getTotalSentQty(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(s.returnQuantity) from StockReturnItemTbl s where s.stockReturnHeaderTbl.returnHeaderId="+itemId+" group by (s.stockReturnHeaderTbl.returnHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getTotalReceivedQty(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(s.recievedQty) from StockReturnItemTbl s where s.stockReturnHeaderTbl.returnHeaderId="+itemId+" group by (s.stockReturnHeaderTbl.returnHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getTotalReceivedQtyForAccept(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(s.recievedQty) from StockReturnItemTbl s where s.stockReturnHeaderTbl.returnHeaderId="+itemId+" and s.acceptFlag=1 group by (s.stockReturnHeaderTbl.returnHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getTotalReceivedQtyForReject(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(s.recievedQty) from StockReturnItemTbl s where s.stockReturnHeaderTbl.returnHeaderId="+itemId+" and s.deleteFlag=1 group by (s.stockReturnHeaderTbl.returnHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public ActionForward getUOM(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			String materialId		=	request.getParameter("materialId");
			String columns = util.getTwoColumnsFromTblWithTwoConditions("masterBaseUnitTbl.baseUnitId", "masterBaseUnitTbl.baseUnitDesc", "MsMatServiceHeaderSpTbl", "materialServiceSpId", materialId, "deleteFlag", "0");
			if(columns!=null && !columns.equals("")){
				String[] splited = columns.split(",");
				ccRow			=	new JsonObject();
				if(splited.length>=1 && splited[0]!=null){
					ccRow.addProperty("uom",splited[0].toString());
				}else{
					ccRow.addProperty("uom","");
				}
				if(splited.length>=2 && splited[1]!=null){
					ccRow.addProperty("uomDesc",splited[1].toString());
				}else{
					ccRow.addProperty("uomDesc","");
				}
				ccArray.add(ccRow);
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
}
