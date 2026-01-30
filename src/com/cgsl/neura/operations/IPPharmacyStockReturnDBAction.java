package com.cgsl.neura.operations;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.IpReturnDrugTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacySaleGstTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.EpisodeDAO;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Jan 24, 2013
 * @author anil.kumar
 * @version
 */
/**
 * @author anil.kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class IPPharmacyStockReturnDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(IPPharmacyStockReturnDBAction.class);
	IPPharmacyStockReturnDAO dao				=	new IPPharmacyStockReturnDAO();
	Utility util = Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchDrugs(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			 List<PharmacyStockIssueItemTbl> screeningList                =         null;
		
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				EpisodeDAO edao			=	new EpisodeDAO();	
				EpisodeDetailsTbl epBean		=	new EpisodeDetailsTbl();
				PatientDetailsTbl pd			=	new PatientDetailsTbl();
				
				pd.setPatientId(request.getParameter("patientId"));
				epBean.setPatientDetailsTbl(pd);
				
				epBean.setEpisodeId(request.getParameter("episodeId"));
				epBean					=	dao.getEpisodeDetails(epBean);
				if(epBean!=null){
					BookBedTbl book			=	edao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"), "");
					if(book!=null){
						epBean.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
						epBean.setRoomName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
						epBean.setBedName(book.getMasterBedTbl().getBedName());
					}
					ArrayList<PharmacyStockIssueItemTbl> pharmacyList=dao.getPharmacyItemsForReturn(epBean);
							StringBuffer queryBuf                  =         new StringBuffer("from PharmacyStockIssueItemTbl e where e.returnFlag=0 and  e.returnQuantity!=0 and e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeType in ('ipd','dac','emg') and e.pharStockIssueHeaderTbl.episodeDetailsTbl.status='open' and e.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId='"+request.getParameter("episodeId")+"'  ");
							 Query qry = session.createQuery(queryBuf.toString());
							   screeningList = (List<PharmacyStockIssueItemTbl>) qry.list();
							   	if(screeningList!=null && !screeningList.equals("") && screeningList.size()>0){
							        request.setAttribute("status","Please confirm the previous drugs ");
							    }else if(pharmacyList.size()>0){
									request.setAttribute("drugsList",pharmacyList);
									request.setAttribute("episodeBean",epBean);
								}else{
									request.setAttribute("status","No drugs to return for this patient");
								}
				}else{
					request.setAttribute("status","Drugs cant be returned as Encounter is closed.");
				}
			}else{
				request.setAttribute("status","Patient ID and Episode ID are mandatory.");
			}
			return mapping.findForward("success");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
			return mapping.findForward("failure");
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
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
	public ActionForward returnDrugs(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			int drugTblLength=0;
			if(request.getParameter("drugTblLength")!=null && !request.getParameter("drugTblLength").equalsIgnoreCase("")){
				drugTblLength=Integer.parseInt(request.getParameter("drugTblLength"));
			}
			String patientId = "";
			String episodeId = "";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			boolean flag=false;
			ArrayList<IPDPharmacyWorkListVO> list = null;
			if(drugTblLength>0){
				list = new ArrayList<IPDPharmacyWorkListVO>();
				IPDPharmacyWorkListVO vo = null;
				String stockIssueId="";
				int lineNo=0;
				int returnQty=0;
				for(int i=1;i<=drugTblLength;i++){
					stockIssueId="";
					lineNo=0;
					returnQty=0;
					if (request.getParameter("drugCheck" + i) != null && !request.getParameter("drugCheck" + i).equals("")) {
						if(request.getParameter("stockIssueId"+i)!=null && !request.getParameter("stockIssueId"+i).equalsIgnoreCase("")){
							stockIssueId=request.getParameter("stockIssueId"+i);
						}
						if(request.getParameter("lineItemId"+i)!=null && !request.getParameter("lineItemId"+i).equalsIgnoreCase("")){
							lineNo=Integer.parseInt(request.getParameter("lineItemId"+i));
						}
						if(request.getParameter("returnQty"+i)!=null && !request.getParameter("returnQty"+i).equalsIgnoreCase("")){
							returnQty=Integer.parseInt(request.getParameter("returnQty"+i));
						}
						if(returnQty>0){
							vo = new IPDPharmacyWorkListVO();
							vo.setStockIssueId(stockIssueId);
							vo.setLineItemNo(lineNo);
							vo.setReturnQty(returnQty);
							list.add(vo);
						}
						if(!stockIssueId.equalsIgnoreCase("") && lineNo!=0 && returnQty!=0){
							flag=dao.updateReturnQuantity(stockIssueId,lineNo,returnQty);
						}
					
				   }
				}
			}
			if(flag){
				String pdfId = dao.printForIPDPharmacyStockReturnRequest(patientId,episodeId,list, request);
				request.setAttribute("pdfId", pdfId);
				request.setAttribute("status","Pharmacy returning placed successfully");
			}else{
				request.setAttribute("status","Failed to place pharmacy returning");
			}
			return mapping.findForward("success");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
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
	public ActionForward resetDrugs(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			return mapping.findForward("success");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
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
	public ActionForward searchPharmacyStockReturnConfirm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<PharmacyStockIssueItemTbl> list	=	new ArrayList<PharmacyStockIssueItemTbl>();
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
		EntityWithPageCount ep	=	dao.searchPharmacyStockReturnConfirm(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			String rendId	=	"";
			String lineNo	=	"";
			String stockId	=	"";
			String drugId	=	"";
			String batchNo	=	"";
			for(PharmacyStockIssueItemTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				rendId			=	"";
				lineNo			=	"";
				stockId			=	"";
				drugId			=	"";
				batchNo			=	"";
				
				//StockId
				if(ed.getPharStockIssueHeaderTbl() != null) {
					stockId		=	ed.getPharStockIssueHeaderTbl().getStockIssueId();
				}
				//Line No
				if(ed.getLineItemNo() != null) {
					lineNo		=	ed.getLineItemNo().toString();
				}
				//Rendered Id
				if(ed.getEpisodeServiceRenderedTbl() != null) {
					rendId		=	ed.getEpisodeServiceRenderedTbl().getServiceRenderedId().toString();
				}
				// drug id
				if(ed.getMsMatServiceHeaderSpTbl() != null) {
					drugId		=	ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}
				// batch No
				if(ed.getBatchNo() != null) {
					batchNo		=	ed.getBatchNo();
				}
				
				//id
				
				//patient Id
				if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl()!=null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName() != null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName() != null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName() != null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl() != null  && ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName()!=null && !ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()));
				// drug name
				if(ed.getMsMatServiceHeaderSpTbl() != null) {
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// batch No
				row.add(new JsonPrimitive(batchNo));
				
				// Confirm Qty
				if(ed.getConfirmQuantity() != null) {
					row.add(new JsonPrimitive(ed.getConfirmQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Return Qty
				if(ed.getReturnQuantity() != null) {
					row.add(new JsonPrimitive(ed.getReturnQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Confirm button
				row.add(new JsonPrimitive(""));
				
				//Cancell button
				row.add(new JsonPrimitive(""));
				
				//Stock IssueId
				row.add(new JsonPrimitive(stockId));
				
				//Line No
				row.add(new JsonPrimitive(lineNo));
				
				//Rendered Id
				row.add(new JsonPrimitive(rendId));

				// drug id
				row.add(new JsonPrimitive(drugId));
				
				//storeId
				if(ed.getPharStockIssueHeaderTbl()!= null && ed.getPharStockIssueHeaderTbl().getMasterStoreTbl()!= null) {
				   row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getMasterStoreTbl().getStoreId()));
				}else{
				   row.add(new JsonPrimitive(""));
				}
				//locationID
				if(ed.getPharStockIssueHeaderTbl()!= null &&  ed.getPharStockIssueHeaderTbl().getMasterLocationTbl()!= null) {
				   row.add(new JsonPrimitive(ed.getPharStockIssueHeaderTbl().getMasterLocationTbl().getLocationId()));
				}else{
				   row.add(new JsonPrimitive(""));
				}
				//exp date
				if(ed.getExpDate() != null) {
					row.add(new JsonPrimitive(ed.getExpDate().toString()));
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
			util.printStackTraceMessage(e);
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
	public ActionForward confirmReturn(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			boolean flag		=	false;
			boolean multiRetflag=	false;
			ArrayList list		=	new ArrayList();
			String stockIssueId	=	"";
			int lineNo			=	0;
			int returnQty		=	0;
			int renderedId		=	0;
			DrugsReturnVO drug	=	new DrugsReturnVO();
			Object[] obj		=	null;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName();
			long serverTime 			=   System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate   =   new java.util.Date(serverTime);
			
			if(request.getParameter("stockid")!=null && !request.getParameter("stockid").equalsIgnoreCase("")){
				stockIssueId=request.getParameter("stockid");
				drug.setStockReductionRefNo(stockIssueId+"IPSA");
				obj	=	(Object[])dao.getHeaderDetails(stockIssueId);
			}
			if(request.getParameter("lineNo")!=null && !request.getParameter("lineNo").equalsIgnoreCase("")){
				lineNo=Integer.parseInt(request.getParameter("lineNo"));
			}
			if(request.getParameter("retQty")!=null && !request.getParameter("retQty").equalsIgnoreCase("")){
				returnQty=Integer.parseInt(request.getParameter("retQty"));
				drug.setReturningQuantity(returnQty);
			}
			if(request.getParameter("renId")!=null && !request.getParameter("renId").equalsIgnoreCase("")){
				renderedId=Integer.parseInt(request.getParameter("renId"));
			}
			if(request.getParameter("matId")!=null && !request.getParameter("matId").equalsIgnoreCase("")){
				drug.setMaterialDocumentId(request.getParameter("matId"));
			}
			if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equalsIgnoreCase("")){
				drug.setBatchNo(request.getParameter("batchNo"));
			}
			//Added by rajababu for pharmacy ipd
			if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equalsIgnoreCase("")){
				drug.setStorageLoc(request.getParameter("storeId"));
			}
			if(request.getParameter("locId")!=null && !request.getParameter("locId").equalsIgnoreCase("")){
				drug.setLocationCode(request.getParameter("locId"));
			}
			if(request.getParameter("expDt")!=null && !request.getParameter("expDt").equalsIgnoreCase("")){
				drug.setExpDate(request.getParameter("expDt"));
			}
			//end by rajababu for pharmacy ipd
			if(obj!=null && obj.length>0){
				if(obj.length>0 && obj[0]!=null){
					drug.setPlant(obj[0].toString());
				}
				if(drug.getStorageLoc()!=null && !drug.getStorageLoc().equals("") && obj.length>1 && obj[1]!=null){
					drug.setStorageLoc(obj[1].toString());
				}
				if(obj.length>2 && obj[2]!=null){
					drug.setPatientId(obj[2].toString());
				}
				if(obj.length>3 && obj[3]!=null){
					drug.setEpisodeId(obj[3].toString());
				}
				
				String costCenter	=	util.getCostCenter().trim();
				drug.setCostCenter(costCenter);
			}
			list.add(drug);
			dao.updateStockAndPrice(list);
			synchronized (this) {
				boolean returnFlag	=	dao.checkeReturnQuantity(stockIssueId,lineNo);
				if(!returnFlag){
					
						if(!stockIssueId.equalsIgnoreCase("") && lineNo!=0 && returnQty!=0 && renderedId!=0){
							flag=dao.updateReturnQuantityConfirm(stockIssueId,lineNo,returnQty,renderedId,stockIssueId,resultdate);
							
							EpisodeServiceRenderedTbl eps=(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", renderedId, 0);
							if(eps!=null){
								IpReturnDrugTbl irDrug = new IpReturnDrugTbl();
								PharStockIssueHeaderTbl psh = new PharStockIssueHeaderTbl();
								psh.setStockIssueId(stockIssueId);
								irDrug.setPharStockIssueHeaderTbl(psh);
								irDrug.setPatientDetailsTbl(eps.getPatientDetailsTbl());
								irDrug.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
								irDrug.setEpisodeServiceRenderedTbl(eps);
								irDrug.setIpAddress(Utility.getClientIpAddress(request));
								irDrug.setGeneratedTime(resultdate);
								irDrug.setGeneratedBy(genBy);
								irDrug.setReturnQty(returnQty);
								irDrug.setLineItemNo(lineNo);
								util.save(irDrug);
							}
								if(eps!=null && eps.getPharmacySaleGstTbl()!=null ){
								PharmacySaleGstTbl psgt= (PharmacySaleGstTbl)util.getObject("PharmacySaleGstTbl", "pharSaleGstId", eps.getPharmacySaleGstTbl().getPharSaleGstId().toString(), 0, 0l);
								if(psgt!=null){
									Double rateWithoutGst=0.0;
									Double cgPer=0.0;
									Double sgPer=0.0;
									Double igPer=0.0;
									Integer patQty=0;//Remaining Qty with patient
									Double cgAmt=0.0;
									Double sgAmt=0.0;
									Double igAmt=0.0;
									if(psgt.getCgstTaxId()!=null){
										cgPer = psgt.getCgstTaxId().getTaxRate();
									}
									if(psgt.getSgstTaxId()!=null){
										sgPer = psgt.getSgstTaxId().getTaxRate();
									}
									if(psgt.getIgstTaxId()!=null){
										igPer = psgt.getIgstTaxId().getTaxRate();
									}
									if(psgt.getRateWithOutGst()!=null){
										rateWithoutGst=psgt.getRateWithOutGst();
									}
									
									patQty = eps.getConfirmedQty()-returnQty;
									cgAmt= (rateWithoutGst*cgPer/100)*patQty;
									sgAmt= (rateWithoutGst*sgPer/100)*patQty;
									igAmt= (rateWithoutGst*igPer/100)*patQty;
									psgt.setCgstItemAmt(cgAmt);
									psgt.setSgstItemAmt(sgAmt);
									psgt.setIgstItemAmt(igAmt);
									util.update(psgt);
								}
							}
							int qty=eps.getConfirmedQty()-returnQty;
							int retqty=eps.getPharmacyConfirmQuantity()+returnQty;
							eps.setConfirmedQty(qty);
							eps.setPharmacyConfirmQuantity(retqty);
							flag=util.update(eps);
						}
					}else{
						multiRetflag	=	true;
					}
			}
			if(multiRetflag){
				response.getWriter().print("Drug(s) Already Returned. ");
			}else{
				if(flag){
					response.getWriter().print("Drug(s) returned successfully");
				}else{
					response.getWriter().print("Failed to returned drug(s)");
				}
			}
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
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward checkMedicalDischargeStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String dischargeId = "";
		try{
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				dischargeId = dao.checkMedicalDischargeStatus(request.getParameter("episodeId"));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(dischargeId!=null && !dischargeId.equals("")){
				response.getWriter().print("Available");
			}else{
				response.getWriter().print("NotAvailable");
			}
			if(!response.isCommitted()) {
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
	//Added By Bimal
	public ActionForward cancellipPharamcyDrugReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			if(request.getParameter("stockId")!=null && !request.getParameter("stockId").equals("") && request.getParameter("lineNo")!=null){
				
				 dao.updateIPpharmacyReturn(request.getParameter("stockId").toString(),Integer.parseInt(request.getParameter("lineNo")));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			
			if(!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				response.getWriter().print("Cancell Return Sucessfull");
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