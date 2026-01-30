package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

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

import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.RtdPacBedTypeTbl;
import com.cgsl.neura.bean.RtdPacBillHeadsCustTbl;
import com.cgsl.neura.bean.RtdPacBillHeadsTbl;
import com.cgsl.neura.bean.RtdPacServiceAssgnTbl;
import com.cgsl.neura.bean.RtdPacServicePackCustTbl;
import com.cgsl.neura.bean.RtdPacServicePackageTbl;
import com.cgsl.neura.bean.RtdPackageHdrCustTbl;
import com.cgsl.neura.bean.RtdPackageHdrTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Pallavi
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class RTDPackageDBAction extends DispatchAction{

	RTDPackageDAO dao     							=   new RTDPackageDAO();
	Utility	util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(RTDPackageDBAction.class);
	SimpleDateFormat 		formatter 				=	 new SimpleDateFormat(util.getDateFormat());
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateMasters(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				if(request.getParameter("schemeServicePackLength")!=null && !request.getParameter("schemeServicePackLength").equals("")){
					totRows							=	Integer.parseInt(request.getParameter("schemeServicePackLength"));		
				}
				MsMatServiceHeaderSpTbl bean		=	null;
				for(int i=1;i<=totRows;i++) {
					bean							=	new MsMatServiceHeaderSpTbl();
					if(request.getParameter("serviceId"+i)!=null && !request.getParameter("serviceId"+i).equalsIgnoreCase("")){
						bean.setMaterialServiceSpId(request.getParameter("serviceId"+i));
					}
					if(request.getParameter("cardiacIn"+i)!=null && !request.getParameter("cardiacIn"+i).equalsIgnoreCase("")){
						bean.setCardiacIn(request.getParameter("cardiacIn"+i));
					}
					flag							=	dao.updateMasters(bean);
				}
				if(flag){
					request.setAttribute("status","RTD Package Done Successfully");
				}else {
					request.setAttribute("status","Failed To Create RTD Package Details");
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveRTDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrTbl bean					=  	(RtdPackageHdrTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			HttpSession	session						=	request.getSession(false);
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(new Date(System.currentTimeMillis()));
				MsMatServiceHeaderSpTbl	 mmsht	=	null;
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					mmsht= new MsMatServiceHeaderSpTbl();
					mmsht.setMaterialServiceSpId(request.getParameter("service"));
					bean.setMsMatServiceHeaderSpTbl(mmsht);
				}
				ArrayList<RtdPackageHdrTbl> plist	=  	dao.checkRTDPackageDetails(bean);
				Iterator it		=	plist.iterator();
				boolean checkflag 	=	true;
				while (it.hasNext()) {
					RtdPackageHdrTbl type 	=	 (RtdPackageHdrTbl) it.next();
					if (type.getValidityTo()!=null) {
						if(bean.getValidityFrom().before(type.getValidityTo()) || bean.getValidityFrom().equals(type.getValidityTo())){
							checkflag	=	false;
							request.setAttribute("status","RTD Package Already Exist");
							break;
						}
					}else {
						checkflag	=	false;
						request.setAttribute("status","RTD Package Already Exist");
						break;
					}
				}
				if(checkflag) {
					flag							=	util.save(bean);
					if(flag) {
						
						//Bill Head Save
						int totBillHRows			=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						RtdPacBillHeadsTbl rtdBillHead		=	null;
						for(int i=1;i<=totBillHRows;i++) {
							rtdBillHead				=	new RtdPacBillHeadsTbl();
							rtdBillHead.setRtdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								rtdBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								
								rtdBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							util.save(rtdBillHead);
						}
						
						//Bill Sub Head Save
						int totBillSubHRows			=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						RtdPacBillHeadsTbl rtdBillSubHead		=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							rtdBillSubHead			=	new RtdPacBillHeadsTbl();
							rtdBillSubHead.setRtdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								rtdBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								rtdBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							util.save(rtdBillSubHead);
						}
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						RtdPacServicePackageTbl rtdSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							rtdSer					=	new RtdPacServicePackageTbl();
							rtdSer.setRtdPackageHdrTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								rtdSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								rtdSer.setQuantity(Double.parseDouble(request.getParameter("serviceQty"+i)));
							}
							util.save(rtdSer);
						}
						if(flag){
							request.setAttribute("status","RTD Package saved successfully");
						}else{
							request.setAttribute("status","Failed to save RTD Package Details");
						}
					}else{
						request.setAttribute("status","Failed to save RTD Package Header");
					}
				}else{
					request.setAttribute("status","RTD Package Already Exist");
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRTDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<RtdPackageHdrTbl> list1		=	new ArrayList<RtdPackageHdrTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 							= 	param.sEcho;
		long pageNo								=	0;
		if(param.iDisplayStart==0){
			pageNo								=	1;
		}else{
			pageNo								=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep					=	dao.searchRTDPackage(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list1									=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 							= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 							= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 					= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(RtdPackageHdrTbl l : list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getRtdPackageHdrId()));
				if(l.getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getNoOfDaysStay()!=null){
					row.add(new JsonPrimitive(l.getNoOfDaysStay()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getValidityFrom()!= null && !l.getValidityFrom().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null && !l.getValidityTo().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityTo())));
				} else {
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
			//e.printStackTrace();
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
	public ActionForward displayRTDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrTbl bean							= 	new RtdPackageHdrTbl();
			ArrayList<RtdPacBedTypeTbl> bedTypeDetails		=	null;
			ArrayList<RtdPacServicePackageTbl> billHDetails =	null;
			ArrayList<RtdPacServicePackageTbl> billSHDetails=	null;
			ArrayList<RtdPacServicePackageTbl> serDetails 	=	null;
			String rtdPackageHdrId							=	"";
			if(request.getParameter("rtdPackageHdrId")!=null && !request.getParameter("rtdPackageHdrId").equals("")){
				rtdPackageHdrId								=	request.getParameter("rtdPackageHdrId");
				bean										=	(RtdPackageHdrTbl)util.getObject("RtdPackageHdrTbl", "rtdPackageHdrId", rtdPackageHdrId, 0,0);
				
				serDetails									=	util.tableDetails("RtdPacServicePackageTbl", "rtdPackageHdrTbl.rtdPackageHdrId", rtdPackageHdrId);
				billHDetails								=	dao.getBillHeadAndSubHeaddetails(rtdPackageHdrId, "billHeads");
				billSHDetails								=	dao.getBillHeadAndSubHeaddetails(rtdPackageHdrId, "billSubHeads");
				
				request.setAttribute("rtdPacHeader", bean);
				
				request.setAttribute("bedTypeDetails", bedTypeDetails);
				
				request.setAttribute("serDetails", serDetails);
				
				request.setAttribute("billHDetails", billHDetails);
				
				request.setAttribute("billSHDetails", billSHDetails);
				request.setAttribute("buttonText","update");
			}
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateRTDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrTbl bean						=  	(RtdPackageHdrTbl) form;	
			TokenProcessor tp							=	TokenProcessor.getInstance();
			boolean flag								=	false;
			if(tp.isTokenValid(request,true)) {
				MsMatServiceHeaderSpTbl matSer			=	null;
				
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					matSer 								=	new MsMatServiceHeaderSpTbl();
					matSer.setMaterialServiceSpId(request.getParameter("service"));
					bean.setMsMatServiceHeaderSpTbl(matSer);
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				ArrayList<RtdPackageHdrTbl> plist		=  	dao.checkRTDPackageDetails(bean);
				if(plist.size() == 0) {
					flag								=	util.update(bean);
					if(flag) {
						
						int totBillHRows							=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows								=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						RtdPacBillHeadsTbl rtdBillHead	=	null;
						for(int i=1;i<=totBillHRows;i++) {
							rtdBillHead					=	new RtdPacBillHeadsTbl();
							rtdBillHead.setRtdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("rtdPacBillHeadsId"+i) != null && !request.getParameter("rtdPacBillHeadsId"+i).equals("")){
								rtdBillHead.setRtdPacBillHeadsId(Long.parseLong(request.getParameter("rtdPacBillHeadsId"+i)));
							}
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead				=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								rtdBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								rtdBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							if(rtdBillHead.getRtdPacBillHeadsId()!=null){
								util.update(rtdBillHead);
							}else{
								util.save(rtdBillHead);
							}
						}
						
						//Bill Sub Head Save
						int totBillSubHRows				=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows				=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						RtdPacBillHeadsTbl rtdBillSubHead=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							rtdBillSubHead				=	new RtdPacBillHeadsTbl();
							rtdBillSubHead.setRtdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("rtdPacBillSubHeadsId"+i) != null && !request.getParameter("rtdPacBillSubHeadsId"+i).equals("")){
								rtdBillSubHead.setRtdPacBillHeadsId(Long.parseLong(request.getParameter("rtdPacBillSubHeadsId"+i)));
							}
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead				=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								rtdBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								rtdBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							if(rtdBillSubHead.getRtdPacBillHeadsId()!=null){
								util.update(rtdBillSubHead);
							}else{
								util.save(rtdBillSubHead);
							}
						}
						
						//Service Package Save
						int totSerRows					=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows								=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						RtdPacServicePackageTbl rtdSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							rtdSer						=	new RtdPacServicePackageTbl();
							rtdSer.setRtdPackageHdrTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("rtdPacServicePackId"+i) != null && !request.getParameter("rtdPacServicePackId"+i).equals("")){
								rtdSer.setRtdPacServicePackId(Long.parseLong(request.getParameter("rtdPacServicePackId"+i)));
							}
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser				=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								rtdSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								rtdSer.setQuantity(Double.parseDouble(request.getParameter("serviceQty"+i)));
							}
							if(rtdSer.getRtdPacServicePackId()!=null){
								util.update(rtdSer);
							}else{
								util.save(rtdSer);
							}
						}
						if(flag){
							request.setAttribute("status","RTD Package updated successfully");
						}else{
							request.setAttribute("status","Failed to update RTD Package Details");
						}
					}else{
						request.setAttribute("status","Failed to Update RTD Package Header");
					}
				}else{
					request.setAttribute("status","RTD Package Already Exist");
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
	
	/*
	 * Ipd Package Payer Rate
	 * author Govind 
	 */
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveRTDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrCustTbl bean					=  	(RtdPackageHdrCustTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				MasterRateTypeTbl category			=	null;
				MsCustomerSpTbl    customer			=	null;
				RtdPackageHdrTbl rtdHdr				= 	null;
				
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					customer 						=	new MsCustomerSpTbl();
					customer.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(customer);
				}
				
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					rtdHdr 						=	new RtdPackageHdrTbl();
					rtdHdr.setRtdPackageHdrId(Long.parseLong(request.getParameter("service")));
					bean.setRtdPackageHdrTbl(rtdHdr);
				}
				if(request.getParameter("category") != null && !request.getParameter("category").equals("")) {
					category 						=	new MasterRateTypeTbl();
					category.setRateTypeId(Integer.parseInt(request.getParameter("category")));
					bean.setMasterRateTypeTbl(category);
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				
				ArrayList<RtdPackageHdrCustTbl> plist	=  	dao.checkRTDPackagePayerRateDetails(bean);
				Iterator it		=	plist.iterator();
				boolean checkflag 	=	true;
				while (it.hasNext()) {
					RtdPackageHdrCustTbl type 	=	 (RtdPackageHdrCustTbl) it.next();
					if (type.getValidityTo()!=null) {
						if(bean.getValidityFrom().before(type.getValidityTo()) || bean.getValidityFrom().equals(type.getValidityTo())){
							checkflag	=	false;
							request.setAttribute("status","RTD Package Already Exist");
							break;
						}
					}else {
						checkflag	=	false;
						request.setAttribute("status","RTD Package Already Exist");
						break;
					}
				}
				if(checkflag) { 
					flag							=	util.save(bean);
					if(flag) {
						
						int totBillHRows			=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						RtdPacBillHeadsCustTbl rtdBillHead		=	null;
						for(int i=1;i<=totBillHRows;i++) {
							
							rtdBillHead				=	new RtdPacBillHeadsCustTbl();
							rtdBillHead.setRtdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								rtdBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								rtdBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							util.save(rtdBillHead);
						}
						
						//Bill Sub Head Save
						int totBillSubHRows			=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						RtdPacBillHeadsCustTbl rtdBillSubHead		=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							
							rtdBillSubHead			=	new RtdPacBillHeadsCustTbl();
							rtdBillSubHead.setRtdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								rtdBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								rtdBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							util.save(rtdBillSubHead);
						}
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						RtdPacServicePackCustTbl rtdSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							
							rtdSer					=	new RtdPacServicePackCustTbl();
							rtdSer.setRtdPackageHdrCustTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								rtdSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								rtdSer.setQuantity(Double.parseDouble(request.getParameter("serviceQty"+i)));
							}
							util.save(rtdSer);
						}
						if(flag){
							request.setAttribute("status","RTD Package Payer Rate saved successfully");
						}else{
							request.setAttribute("status","Failed to save Package Payer Rate Details");
						}
					}else{
						request.setAttribute("status","Failed to save RTD Package Payer Rate Header");
					}
				}else{
					request.setAttribute("status","RTD Package Payer Rate Already Exist");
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRTDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<RtdPackageHdrCustTbl> list1		=	new ArrayList<RtdPackageHdrCustTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 							= 	param.sEcho;
		long pageNo								=	0;
		if(param.iDisplayStart==0){
			pageNo								=	1;
		}else{
			pageNo								=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep					=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list1									=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 							= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 							= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 					= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(RtdPackageHdrCustTbl l: list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getRtdPackageHdrCustId()));
				if(l.getMsCustomerSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterRateTypeTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterRateTypeTbl().getRateTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRtdPackageHdrTbl()!=null){
					row.add(new JsonPrimitive(l.getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNoOfDaysStay()!=null){
					row.add(new JsonPrimitive(l.getNoOfDaysStay()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPackageAmount()!=null){
					row.add(new JsonPrimitive(l.getPackageAmount()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityFrom()!= null && !l.getValidityFrom().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null && !l.getValidityTo().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityTo())));
				} else {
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
			//e.printStackTrace();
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
	public ActionForward displayRTDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		try{
			RtdPackageHdrCustTbl bean							= 	new RtdPackageHdrCustTbl();
			ArrayList<RtdPacServicePackCustTbl> serDetails 	=	null;
			String rtdPackageHdrCustId						=	"";
			
			if(request.getParameter("rtdPackageHdrCustId")!=null && !request.getParameter("rtdPackageHdrCustId").equals("")){
				
				rtdPackageHdrCustId								=	request.getParameter("rtdPackageHdrCustId");
				bean										=	(RtdPackageHdrCustTbl)util.getObject("RtdPackageHdrCustTbl", "rtdPackageHdrCustId", rtdPackageHdrCustId, 0,0);
				
				serDetails									=	util.tableDetails("RtdPacServicePackCustTbl", "rtdPackageHdrCustTbl.rtdPackageHdrCustId", rtdPackageHdrCustId);
				
				
				request.setAttribute("serDetails", serDetails);
				
				request.setAttribute("rtdPacPayerRateHeader", bean);
				
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			//e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateRTDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrCustTbl bean					=  	(RtdPackageHdrCustTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				MsCustomerSpTbl    customer			=	null;
				RtdPackageHdrTbl ipdHdr				= 	null;
				MasterRateTypeTbl category			=	null;
				
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					customer 						=	new MsCustomerSpTbl();
					customer.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(customer);
				}
				
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					ipdHdr 						=	new RtdPackageHdrTbl();
					ipdHdr.setRtdPackageHdrId(Long.parseLong(request.getParameter("service")));
					bean.setRtdPackageHdrTbl(ipdHdr);
				}
				if(request.getParameter("category") != null && !request.getParameter("category").equals("")) {
					category 						=	new MasterRateTypeTbl();
					category.setRateTypeId(Integer.parseInt(request.getParameter("category")));
					bean.setMasterRateTypeTbl(category);
				}
				
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				
				ArrayList<RtdPackageHdrCustTbl> plist	=  	dao.checkRTDPackagePayerRateDetails(bean);
				if(plist.size() == 0) { 
					flag							=	util.update(bean);
					if(flag) {
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						RtdPacServicePackCustTbl ipSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							
							ipSer					=	new RtdPacServicePackCustTbl();
							ipSer.setRtdPackageHdrCustTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("rtdPacServicePackId"+i) != null && !request.getParameter("rtdPacServicePackId"+i).equals("")){
								ipSer.setRtdPacServicePackCustId(Long.parseLong(request.getParameter("rtdPacServicePackId"+i)));
							}
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Double.parseDouble(request.getParameter("serviceQty"+i)));
							}
							if(ipSer.getRtdPacServicePackCustId()!=null){
								util.update(ipSer);
							}else{
								util.save(ipSer);
							}
							
						}
						if(flag){
							request.setAttribute("status","RTD Package Payer Rate Updated successfully");
						}else{
							request.setAttribute("status","Failed to Update Package Payer Rate Details");
						}
					}else{
						request.setAttribute("status","Failed to Update RTD Package Payer Rate Header");
					}
				}else{
					request.setAttribute("status","RTD Package Payer Rate Already Exist");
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
	public ActionForward assignServtoPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPacServiceAssgnTbl bean	= new RtdPacServiceAssgnTbl();
			MsMatServiceHeaderSpTbl service = null;
			String packageId = "";
			if(request.getParameter("package")!=null && !request.getParameter("package").equals("")){
				service = new MsMatServiceHeaderSpTbl();
				packageId = request.getParameter("package");
				service.setMaterialServiceSpId(packageId);
			}
			bean.setMsMatServiceHeaderSpTblByMaterialPackageSpId(service);
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				service = new MsMatServiceHeaderSpTbl();
				service.setMaterialServiceSpId(request.getParameter("serviceId"));
			}
			bean.setMsMatServiceHeaderSpTblByMaterialServiceSpId(service);
			boolean flag = dao.checkIsIPDPackageAssigned(packageId);
			if(flag){
				boolean saveFlag = util.save(bean);
				if(saveFlag){
					request.setAttribute("status","Service assigned successfully");
				}else{
					request.setAttribute("status","Service assignment failed");
				}
			}else{
				request.setAttribute("status","Service is already assigned");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("assignServToPack");
	}
	
	public ActionForward searchServtoPackage(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			RtdPacServiceAssgnTbl bean	= 	new RtdPacServiceAssgnTbl();
			String packageId = "";
			if(request.getParameter("package") != null && !request.getParameter("package").equals("")) {
				packageId = request.getParameter("package");
			}
			bean = dao.getServByPackageId(packageId);
			if(bean!=null){
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Service is not assigned to this RTD Package");	
			}
		} catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("assignServToPack");
	}
	public ActionForward updateServtoPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPacServiceAssgnTbl bean	= new RtdPacServiceAssgnTbl();
			MsMatServiceHeaderSpTbl service = null;
			String packageId = "";
			if(request.getParameter("assgnServId")!=null && !request.getParameter("assgnServId").equals("")){
				bean.setRtdPacServiceAssgnId(Long.parseLong(request.getParameter("assgnServId")));
			}
			if(request.getParameter("package")!=null && !request.getParameter("package").equals("")){
				service = new MsMatServiceHeaderSpTbl();
				packageId = request.getParameter("package");
				service.setMaterialServiceSpId(packageId);
			}
			bean.setMsMatServiceHeaderSpTblByMaterialPackageSpId(service);
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				service = new MsMatServiceHeaderSpTbl();
				service.setMaterialServiceSpId(request.getParameter("serviceId"));
			}
			bean.setMsMatServiceHeaderSpTblByMaterialServiceSpId(service);
			boolean updateFlag = util.update(bean);
			if(updateFlag){
				request.setAttribute("status","Updated successfully");
			}else{
				request.setAttribute("status","Failed to update");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("assignServToPack");
	}
	

}
