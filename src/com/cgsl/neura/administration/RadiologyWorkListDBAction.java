package com.cgsl.neura.administration;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;



@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class RadiologyWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(RadiologyWorkListDBAction.class);
	RadiologyWorkListDAO  dao  	= 	new RadiologyWorkListDAO();
	Utility	util				=	Utility.getInstance();
	
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	
	public ActionForward searchAcknowledgeFromWL(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try{
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
			String patID	=	"";
			String episodeID = "";
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patID		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeID		=	request.getParameter("episodeId");
			}
			
			sampleradiologyList = dao.searchPendingRad(patID,episodeID );
			
			if(sampleradiologyList!=null && sampleradiologyList.size()>0){
				request.setAttribute("radiologySampList", sampleradiologyList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("PatId",patID);
			
			request.setAttribute("ACK","ACK");
			request.setAttribute("statusType","Pending");
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("radack");
	}
	
	/*Added from Laboratory*/
	public ActionForward searchOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				/*row.add(new JsonPrimitive(ed.getServiceRenderedId()));*/
				row.add(new JsonPrimitive(k));
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//episode id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[5]!=null){
					String age = util.convertDatetoAge(sdf2.format((Date)ed[5]));
					int age3=0;
					int age4=0;
					int age5=0;
					if(age.contains("Yrs")){
						String age2[]= age.split("Yrs");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Yrs"));
					}else if(age.contains("Yr")){
						String age2[]= age.split("Yr");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Yr"));
				    }else if(age.contains("Mons")){
						String age2[]= age.split("Mons");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"Mons"));
					}else if(age.contains("Mon")){
						String age2[]= age.split("Mon");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"Mon"));
					}else if(age.contains("Days")){
						String age2[]= age.split("Days");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"Days"));
					}else if(age.contains("Day")){
						String age2[]= age.split("Day");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"Day"));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//service Name
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//doctor Name
				String docName="";
				if(ed[12]!=null){
					docName=ed[12].toString();
				}
				if(ed[13]!=null){
					if(docName.equalsIgnoreCase("")){
						docName=ed[13].toString();
					}else{
						docName=docName+" "+ed[13].toString();
					}
				}
				if(ed[14]!=null){
					if(docName.equalsIgnoreCase("")){
						docName=ed[14].toString();
					}else{
						docName=docName+" "+ed[14].toString();
					}
				}
				row.add(new JsonPrimitive(docName));
				//generated By
				if(ed[7]!=null && !ed[7].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
				row.add(new JsonPrimitive("0"));
				}				
				
				// Episode generated Time
				if(ed[8] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Status
				if(ed[9] != null) {
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive("Pending"));
				}
				
				//ServiceRenderedID
				if(ed[10] != null) {
					row.add(new JsonPrimitive(ed[10].toString()));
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
	
	public ActionForward searchIpdEmgDac(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIpdEmgDac(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				String patientId="";
				String episodeId="";
				row.add(new JsonPrimitive(k));
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
					patientId=ed[0].toString();
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
					episodeId=ed[6].toString();
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[5]!=null){
					String str = util.convertDatetoAge(sdf2.format((Date)ed[5]));
					if(str!=null && !str.equals("") && str.contains("Yr")){
						String[] splited = str.split("Yr");//Split the string by spaces
						if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
							row.add(new JsonPrimitive(splited[0]+" Yrs"));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//service Name
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//doctor Name
				String docName="";
				if(ed[12]!=null){
					docName=ed[12].toString();
				}
				if(ed[13]!=null){
					if(docName.equalsIgnoreCase("")){
						docName=ed[13].toString();
					}else{
						docName=docName+" "+ed[13].toString();
					}
				}
				if(ed[14]!=null){
					if(docName.equalsIgnoreCase("")){
						docName=ed[14].toString();
					}else{
						docName=docName+" "+ed[14].toString();
					}
				}
				if(ed[15]!=null){
					if(docName.equalsIgnoreCase("")){
						docName=ed[15].toString();
					}else{
						docName=docName+" "+ed[15].toString();
					}
				}
				row.add(new JsonPrimitive(docName));
				//generated By
				if(ed[7]!=null && !ed[7].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
				row.add(new JsonPrimitive("0"));
				}
				
				// Episode generated Time
				if(ed[8] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				BookBedTbl bookBedBean	= null;
					if(patientId!=null && !patientId.equals("") && episodeId!=null && !episodeId.equals("")){										
						bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
					}
				
				if(bookBedBean!=null && bookBedBean.getMasterBedTbl()!=null && bookBedBean.getMasterBedTbl().getBedName()!=null){
					row.add(new JsonPrimitive(bookBedBean.getMasterBedTbl().getBedName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(bookBedBean!=null && bookBedBean.getMasterBedTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
					row.add(new JsonPrimitive( bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(bookBedBean!=null && bookBedBean.getMasterBedTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
					row.add(new JsonPrimitive(bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Status
				if(ed[9] != null) {
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive("Pending"));
				}
				
				//ServiceRenderedID
				if(ed[10] != null) {
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[16] != null) {
					row.add(new JsonPrimitive(ed[16].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
				k++;
			}
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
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
	
	public ActionForward actionUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			int id = Integer.parseInt(request.getParameter("id"));
			String action = request.getParameter("value");
			EpisodeServiceRenderedTbl episode	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl","serviceRenderedId","", id, 0);
			episode.setAction(action);
			util.update(episode);
			
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(action);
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward ackfnowledgeSample(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String redirect		=	"";
		try{
			String episodeId	=	request.getParameter("episodeId");
			String patientId	=	request.getParameter("patientId");
			String generateddate=	request.getParameter("generatedDate");
			request.setAttribute("radSampleCollect", "radSample");
			request.setAttribute("radPatId", patientId);
			request.setAttribute("radEpdId", episodeId);
			request.setAttribute("radGenDate", generateddate);
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				redirect		=	"sampleCollect";
			}else{
				redirect		=	"failure";
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward(redirect);
	}
	public ActionForward search1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)	throws IOException, ServletException {
		try{
			String fromDate1=request.getParameter("fromDate");
			String toDate1=request.getParameter("toDate");
			String fromDate=null;
			String toDate=null;
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate1!=null && !fromDate1.equals("")){
				fromDate=sdf.format(util.convertStringToDateFormat(fromDate1));
			}
			if(toDate1!=null && !toDate1.equals("")){
				toDate=sdf.format(util.convertStringToDateFormat(toDate1));
			}
			CashierWorkListVO cvo 							= 	new CashierWorkListVO();
			cvo.setFromDate(fromDate);
			cvo.setToDate(toDate);
			CashierWorkListVO cwvo 							= 	new CashierWorkListVO();
			CashierWorkListVO cwvo1 						= 	new CashierWorkListVO();
			CashierWorkListVO cwv 							= 	new CashierWorkListVO();
			ArrayList caList 								= 	new ArrayList();
			ArrayList list2 								= 	new ArrayList();
			CashierWorkListVO cash 							= 	new CashierWorkListVO();
			ArrayList cashierList 							= 	new ArrayList();
			ArrayList patientList 							= 	new ArrayList();
			String serviceGroup 							= 	request.getParameter("serviceGroup");
			cvo.setServiceGroup(serviceGroup);
			String department 								= 	request.getParameter("department");
			cvo.setDepartment(department);
			ArrayList list1 								= 	new ArrayList();
			String dd = "", mm = "";
			ArrayList list 									= 	new ArrayList();
			ArrayList paymentList								=	new ArrayList();
			
			request.setAttribute("cashierbean", cvo);
			patientList 									= 	dao.getPateintDetails(cvo);
			Iterator it12 									= 	patientList.iterator();
			while (it12.hasNext()) {
				CashierWorkListVO cashier 					= 	(CashierWorkListVO) it12.next();
				
				if (!cashier.getPatientID().equalsIgnoreCase(cash.getPatientID())) {
					
					list 									= 	dao.getServiceRender(cashier);
					cash.setPatientID(cashier.getPatientID());
					cashierList.add(cash);
					
					
					Iterator it 							= 	list.iterator();
					while (it.hasNext()) {
						double totalamount = 0,	creditLimit = 0,amount1 = 0,payerAmount = 0,amount2 = 0;
						CashierWorkListVO cvo1 				= 	(CashierWorkListVO) it.next();
						
						if ((!cwvo.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))&& (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))) {
							totalamount 					=	dao.getPayment(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getConfirmedQty(),cvo1.getMinAmount());
							amount1 						= 	amount1 + totalamount;
							cwvo.setPatientID(cvo1.getPatientID());
							list1.add(cwvo);
						}
						if ((!cwvo1	.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) && (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))) {
							amount1 						= 	amount1 + creditLimit;
							cwvo1.setPatientID(cvo1.getPatientID());
							list2.add(cwvo1);
						}
						if (cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
							amount1 						= 	cwv.getTotalAmount();
						}
						double amountpaid = 0, amount = 0;
						if (!cwv.getServiceRenderId().equalsIgnoreCase(cvo1.getServiceRenderId())) {
							payerAmount 					=	dao.getPayerContribution(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
							amountpaid 						= 	amountpaid + payerAmount;
							
							cvo1.setAmountPaid(amountpaid);
						}
						dd 									=	dao.getDiscountHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
						if (!dd.equalsIgnoreCase("")) {
							String temp[] = dd.split(",");
							if (temp[1].equalsIgnoreCase("0")) {
								if (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
									amount1 				= 	amount1 + Double.parseDouble(temp[0]);
									
								}
							} else if (temp[1].equalsIgnoreCase("1")) {
								if (!cwv.getServiceID().equalsIgnoreCase(cvo1.getServiceID())) {
									double sda 				=	dao.getDiscountDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceID());
									amountpaid 				= 	amountpaid + sda;
									cvo1.setAmountPaid(amountpaid);
								}
							}
						}
						mm 									=	dao.getRefundHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
						if (!mm.equalsIgnoreCase("")) {
							String ff[] 					= 	mm.split(",");
							if (ff[1].equalsIgnoreCase("0")) {
								if (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
									amount1 				=	amount1 + Double.parseDouble(ff[0]);
								}
							} else if (ff[1].equalsIgnoreCase("1")) {
								double srm 					=	dao.getRefundDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
								amountpaid 					= 	amountpaid + srm;
								cvo1.setAmountPaid(amountpaid);
							}
						}
						if (cvo1.getEpisodeType().equalsIgnoreCase("ipd") || (cvo1.getEpisodeType().equalsIgnoreCase("dac"))|| (cvo1.getEpisodeType().equalsIgnoreCase("emg"))) {
							if (cvo1.getConfirmedQty() >= 1) {
								amount1 					= 	amount1 - cvo1.getMinAmount();
								amount2 					= 	cvo1.getMinAmount();
								cvo1.setAmountPaid(cvo1.getMinAmount());
							}
							if (cvo1.getMinAmount() > cvo1.getAmountPaid()) {
								amount = cvo1.getMinAmount() - cvo1.getAmountPaid();
								if (amount < amount1) {
									amount1 				= 	amount1 - amount;
									amount2 				= 	amount + cvo1.getAmountPaid();
									cvo1.setBalance(amount2);
								} else if (amount >= amount1 && amount1 != 0) {
									amount2 = amount1 + cvo1.getAmountPaid();
									amount1 				= 	0;
								} else if (amount1 == 0 && amount != 0) {
									amount2 				= 	cvo1.getAmountPaid();
								}
							}
							if (cvo1.getMinAmount() <= cvo1.getAmountPaid()) {
								amount2 					= 	cvo1.getMinAmount();
							}
							cvo1.setAmountPaid(amount2);
							paymentList.add(cvo1);
							cwv.setTotalAmount(amount1);
							cwv.setPatientID(cvo1.getPatientID());
							cwv.setServiceRenderId(cvo1.getServiceRenderId());
							cwv.setServiceID(cvo1.getServiceID());
							
							
							
							caList.add(cwv);
						} else if (cvo1.getEpisodeType().equalsIgnoreCase("opd") || cvo1.getEpisodeType().equalsIgnoreCase("diag") ||  cvo1.getEpisodeType().equalsIgnoreCase("hlck") ||  cvo1.getEpisodeType().equalsIgnoreCase("proc")) {
							if (cvo1.getConfirmedQty() >= 1) {
								cvo1.setAmountPaid(cvo1.getServicePrice());
								amount2 					= 	cvo1.getServicePrice();
								amount1 					= 	amount1 - cvo1.getServicePrice();
							}
							if (cvo1.getServicePrice() > cvo1.getAmountPaid()) {
								amount =cvo1.getServicePrice() - cvo1.getAmountPaid();
								if (amount < amount1) {
									amount1 				= 	amount1 - amount;
									amount2 				= 	amount + cvo1.getAmountPaid();
								} else if (amount >= amount1 && amount1 != 0) {
									amount2 				= 	amount1 + cvo1.getAmountPaid();
									amount1 				= 	0;
								} else if (amount1 == 0 && amount != 0) {
									amount2 				= 	cvo1.getAmountPaid();
								}
							}
							if (cvo1.getServicePrice() <= cvo1.getAmountPaid()) {
								cvo1.setAmountPaid(cvo1.getServicePrice());
							}
							cvo1.setAmountPaid(amount2);
							paymentList.add(cvo1);
							cwv.setTotalAmount(amount1);
							cwv.setPatientID(cvo1.getPatientID());
							cwv.setServiceRenderId(cvo1.getServiceRenderId());
							cwv.setServiceID(cvo1.getServiceID());
							caList.add(cwv);
						}
					}
				}
			}
			if (paymentList.size() != 0) {
				request.setAttribute("cashierlist", paymentList);
			} else {
				request.setAttribute("status", "No Record Found ");
			}
		}catch(Exception e){
			log.error(e);
		}
		return null;
	}
	
	boolean createRadiologyXMLFile(EpisodeServiceRenderedTbl episode) {
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);
 
		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("CGSL-NueraHMIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);
	
			Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CH"));
			SendingFacilities.appendChild(SendingFacility);
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("GERIS"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode("CH"));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("001"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("p"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.3.1"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			
			Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype);
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);
	
			Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);
	
			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);
		
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			
	
			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			String id		=	"GK0000"+patId.substring(4);
			HISIDOFPATIENT.appendChild(doc.createTextNode(id));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(Familyname);
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				givenname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getFirstName()));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}
			Patientaddress.appendChild(Streetandnumber);
			
			Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");
			
			Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(Maritalstatus);
			
			Element religion = doc.createElement("PID.17");
			if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);
	
			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		
	
					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);
					
	
			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);
	
			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
	
			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			Patientclassv.appendChild(doc.createTextNode("O"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
			Patientclass.appendChild(Patientclassv);
	
			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
			Element Referralsource = doc.createElement("PV1.3.1");
			Referralsource.appendChild(doc.createTextNode(""));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
			Assignedpatientlocation.appendChild(Referralsource);
	
			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);
	
			Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);
	
			Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);
	
			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);
	
			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);
	
			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			Priorpatientlocationv.appendChild(doc.createTextNode(""));//dynamic length=12//Not required(W)
			Priorpatientlocation.appendChild(Priorpatientlocationv);
	
			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);
	
	
			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);
	
	
			Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);
	
			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);
	
			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);
	
			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);
	
			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);
	
			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);
	
			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);
	
			Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);
	
			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);
	
			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);
	
			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			Element Financialclassv = doc.createElement("PV1.20.1");
			Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);
	
	
			Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);
	
			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);
	
			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);
	
			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);
	
			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);
	
			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);
	
			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);
			
			
			Element ORC = doc.createElement("ORC");
			HL7Message.appendChild(ORC);

			Element Ordercontrol= doc.createElement("ORC.1");
			ORC.appendChild(Ordercontrol);
			
			Element ORDERCODE = doc.createElement("ORC.1.1");
			ORDERCODE.appendChild(doc.createTextNode("NW"));
			Ordercontrol.appendChild(ORDERCODE);
			
			
			Element Placerordernumber = doc.createElement("ORC.2");
			ORC.appendChild(Placerordernumber);
			Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			Placerordernumber.appendChild(Placerordernumberv);
			
			Element Fillerordernumber= doc.createElement("ORC.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Fillerordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Fillerordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			ORC.appendChild(Fillerordernumber);
			
			Element Placergroupnumber= doc.createElement("ORC.4");
			ORC.appendChild(Placergroupnumber);

			Element Orderstatus= doc.createElement("ORC.5");
			ORC.appendChild(Orderstatus);
			Element Orderstatusv = doc.createElement("ORC.5.1");
			Orderstatusv.appendChild(doc.createTextNode("REG"));//have to change depends on status//
			Orderstatus.appendChild(Orderstatusv);
			
			Element Responseflag= doc.createElement("ORC.6");
			ORC.appendChild(Responseflag);
			Element Responseflagv = doc.createElement("ORC.6.1");
			Responseflagv.appendChild(doc.createTextNode("D"));
			Responseflag.appendChild(Responseflagv);
			
			Element Quantitytiming= doc.createElement("ORC.7");
			ORC.appendChild(Quantitytiming);
			
			Element Quantitytiming1= doc.createElement("ORC.7.1");
			Quantitytiming.appendChild(Quantitytiming1);
			
			Element Quantitytiming2= doc.createElement("ORC.7.2");
			Quantitytiming.appendChild(Quantitytiming2);
			
			Element Quantitytiming3= doc.createElement("ORC.7.3");
			Quantitytiming.appendChild(Quantitytiming3);
			
			Element Desiredappointmentdate = doc.createElement("ORC.7.4");
			Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
			Quantitytiming.appendChild(Desiredappointmentdate);
							
			Element Quantitytiming5= doc.createElement("ORC.7.5");
			Quantitytiming.appendChild(Quantitytiming5);
			
			Element Priority = doc.createElement("ORC.7.6");
			Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
			Quantitytiming.appendChild(Priority);

			Element Parent= doc.createElement("ORC.8");
			ORC.appendChild(Parent);

			
			Element Datetimeoftransaction= doc.createElement("ORC.9");
			ORC.appendChild(Datetimeoftransaction);
			Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
			if(episode.getGeneratedDate()!=null){
				Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
			}else{
				Datetimeoftransactionv.appendChild(doc.createTextNode(""));
			}
			Datetimeoftransaction.appendChild(Datetimeoftransactionv);
			
			Element Enteredby= doc.createElement("ORC.10");
			ORC.appendChild(Enteredby);
			
			Element Verifiedby= doc.createElement("ORC.11");
			ORC.appendChild(Verifiedby);
			
			
			Element Orderingprovider= doc.createElement("ORC.12");
			ORC.appendChild(Orderingprovider);
			
			Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){
				StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId().toString()));
			}else{
				StaffIDoftherequestor.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(StaffIDoftherequestor);
			
			Element familyname = doc.createElement("ORC.12.2");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				familyname.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(familyname);
			
			Element Entererslocation= doc.createElement("ORC.13");
			ORC.appendChild(Entererslocation);
			
			Element Callbackphonenumber= doc.createElement("ORC.14");
			ORC.appendChild(Callbackphonenumber);
			
			
			Element Ordereffectivedatetime= doc.createElement("ORC.15");
			ORC.appendChild(Ordereffectivedatetime);
			
			Element Ordercontrolcodereason= doc.createElement("ORC.16");
			ORC.appendChild(Ordercontrolcodereason);
			Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
			if(episode.getReasonForProcedures()!=null){
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
			}else{
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
			}
			Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);
			
			
			Element Enteringorganization= doc.createElement("ORC.17");
			ORC.appendChild(Enteringorganization);
			Element Enteringorganizationv = doc.createElement("ORC.17.1");
			Enteringorganizationv.appendChild(doc.createTextNode("CH"));
			Enteringorganization.appendChild(Enteringorganizationv);
			
			Element Enteringdevice= doc.createElement("ORC.18");
			ORC.appendChild(Enteringdevice);
			Element Enteringdevicev = doc.createElement("ORC.18.1");
			Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
			Enteringdevice.appendChild(Enteringdevicev);
			

			Element OBR = doc.createElement("OBR");
			HL7Message.appendChild(OBR);

			Element SetIDobservationrequest= doc.createElement("OBR.1");
			OBR.appendChild(SetIDobservationrequest);
			Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
			SetIDobservationrequestv.appendChild(doc.createTextNode("1"));
			SetIDobservationrequest.appendChild(SetIDobservationrequestv);

			Element Placeordernumber= doc.createElement("OBR.2");
			OBR.appendChild(Placeordernumber);
			
			
			Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				HISprocedureID.appendChild(doc.createTextNode(orderNo));
			}else{
				HISprocedureID.appendChild(doc.createTextNode(""));
			}
			Placeordernumber.appendChild(HISprocedureID);
			
											
			Element Filleordernumber= doc.createElement("OBR.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Filleordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			OBR.appendChild(Filleordernumber);
			
			
			Element UniversalserviceID= doc.createElement("OBR.4");
			OBR.appendChild(UniversalserviceID);
			Element Procedurecode = doc.createElement("OBR.4.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
				Procedurecode.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));//dynamic//material id
			}else{
				Procedurecode.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Procedurecode);
			Element Proceduredescription = doc.createElement("OBR.4.2");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
				Proceduredescription.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()));//dynamic//material id
			}else{
				Proceduredescription.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Proceduredescription);
			
			
			
			Element Priority5= doc.createElement("OBR.5");
			OBR.appendChild(Priority5);
			
							
			Element Requesteddatetime= doc.createElement("OBR.6");
			OBR.appendChild(Requesteddatetime);	
			
			Element Requesteddatetimev = doc.createElement("OBR.6.1");
			Requesteddatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			Requesteddatetime.appendChild(Requesteddatetimev);
			
			
			
			Element observationdatetime= doc.createElement("OBR.7");
			OBR.appendChild(observationdatetime);	
			
			Element observationdatetimev = doc.createElement("OBR.7.1");
			observationdatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//empty(20140211218000)
			observationdatetime.appendChild(observationdatetimev);
			
			
			
			Element observationenddatetime= doc.createElement("OBR.8");
			OBR.appendChild(observationenddatetime);
			
			Element Collectionvolume= doc.createElement("OBR.9");
			OBR.appendChild(Collectionvolume);
			
			Element Collectoridentifier= doc.createElement("OBR.10");
			OBR.appendChild(Collectoridentifier);
			
			
			Element Specimenactioncode= doc.createElement("OBR.11");
			OBR.appendChild(Specimenactioncode);
			
			Element Dangercode= doc.createElement("OBR.12");
			OBR.appendChild(Dangercode);	
			
			Element RISKS = doc.createElement("OBR.12.1");
			if(episode.getRemarks()!=null){
				RISKS.appendChild(doc.createTextNode(episode.getRemarks()));//dynamic//remarks
			}else{
				RISKS.appendChild(doc.createTextNode(""));
			}
			Dangercode.appendChild(RISKS);
			
			
			Element Relevantclinicalinformation= doc.createElement("OBR.13");
			OBR.appendChild(Relevantclinicalinformation);	
			Element suspecteddiagnosis = doc.createElement("OBR.13.1");
			suspecteddiagnosis.appendChild(doc.createTextNode(""));//dynamic//empty(Positive)
			Relevantclinicalinformation.appendChild(suspecteddiagnosis);
			
			
			Element Specimenreceiveddatetime= doc.createElement("OBR.14");
			OBR.appendChild(Specimenreceiveddatetime);
			
			Element Specimensource= doc.createElement("OBR.15");
			OBR.appendChild(Specimensource);
			
			Element Orderingprovider1= doc.createElement("OBR.16");
			OBR.appendChild(Orderingprovider1);
			
			Element Ordercallbackphonenumber= doc.createElement("OBR.17");
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Placerfield1= doc.createElement("OBR.18");
			OBR.appendChild(Placerfield1);
			
			Element Placerfield2= doc.createElement("OBR.19");
			OBR.appendChild(Placerfield2);
			
			Element Fillerfield1= doc.createElement("OBR.20");
			OBR.appendChild(Fillerfield1);
			
			Element Fillerfield2= doc.createElement("OBR.21");
			OBR.appendChild(Fillerfield2);
			
			Element Resultsreport= doc.createElement("OBR.22");
			OBR.appendChild(Resultsreport);
			
			Element Chargetopractice= doc.createElement("OBR.23");
			OBR.appendChild(Chargetopractice);
			
			Element DiagnosticservicesectionID= doc.createElement("OBR.24");
			OBR.appendChild(DiagnosticservicesectionID);
			
			Element Resultstatus= doc.createElement("OBR.25");
			OBR.appendChild(Resultstatus);
			
			Element Parentresult= doc.createElement("OBR.26");
			OBR.appendChild(Parentresult);
			
			Element Quantityortiming= doc.createElement("OBR.27");//dynamic//empty
			OBR.appendChild(Quantityortiming);
				
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			//transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	sdf2.format(currDate).concat(".txt");//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

	        transformer.transform(source, result);
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
	        FileInputStream fis = null;
	        try {
	            client.connect("10.10.15.10");//FTP URL
	            boolean login	=	client.login("mirthftp", "mirthftp123");//FTP loginId,Password
	            if(login){
	            	//
	                // Create an InputStream of the file to be uploaded
	                //
	            	String OS = System.getProperty("os.name", "generic").toLowerCase();
	            	String filePath="";
	            	if(OS.indexOf("nux") >= 0){
	            		filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
	            	}else{
	            		filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
	            	}
	                fis = new FileInputStream(filePath);
	                //
	                // Store file to server
	                //
	                boolean uploaded	=	client.storeFile(uploadFileName, fis);
	                if (uploaded) {  
	                	fis.close();
	                	File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
	                	boolean delFlag	=	del.delete();
	                	if(delFlag){
	                	}else{
	                	}
	                } else {  
	                }
	            }
	            client.logout();
	        } catch (IOException ioe) {
	        	log.error(ioe);
	        } finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	                client.disconnect();
	            } catch (IOException e) {
	                log.error(e);
	            }
	        }
 
		 } catch (Exception e) {
			log.error(e);
		 } 
		 return true;
	}
	
}