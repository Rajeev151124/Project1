package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.IpdPacBedTypeCustTbl;
import com.cgsl.neura.bean.IpdPacBedTypeTbl;
import com.cgsl.neura.bean.IpdPacBillHeadsCustTbl;
import com.cgsl.neura.bean.IpdPacBillHeadsTbl;
import com.cgsl.neura.bean.IpdPacExcludeServicesCustTbl;
import com.cgsl.neura.bean.IpdPacExcludeServicesTbl;
import com.cgsl.neura.bean.IpdPacServiceAssgnTbl;
import com.cgsl.neura.bean.IpdPacServicePackCustTbl;
import com.cgsl.neura.bean.IpdPacServicePackageTbl;
import com.cgsl.neura.bean.IpdPackageHdrCustTbl;
import com.cgsl.neura.bean.IpdPackageHdrTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Anil Kumar
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes","unlikely-arg-type"})
public class IPDPackageDBAction  extends DispatchAction {
	IPDPackageDAO dao     							=   new IPDPackageDAO();
	Utility	util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(IPDPackageDBAction.class);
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
					request.setAttribute("status","IPD Package Done Successfully");
				}else {
					request.setAttribute("status","Failed To Create IPD Package Details");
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
	public ActionForward saveIPDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrTbl bean					=  	(IpdPackageHdrTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				MsMatServiceHeaderSpTbl matSer		=	null;
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					matSer 							=	new MsMatServiceHeaderSpTbl();
					matSer.setMaterialServiceSpId(request.getParameter("service").toUpperCase());
					bean.setMsMatServiceHeaderSpTbl(matSer);
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				ArrayList<IpdPackageHdrTbl> plist	=  	dao.checkIPDPackageDetails(bean);
				Iterator it		=	plist.iterator();
				boolean checkflag 	=	true;
				while (it.hasNext()) {
					IpdPackageHdrTbl type 	=	 (IpdPackageHdrTbl) it.next();
					if (type.getValidityTo()!=null) {
						if(bean.getValidityFrom().before(type.getValidityTo()) || bean.getValidityFrom().equals(type.getValidityTo())){
							checkflag	=	false;
							request.setAttribute("status","IPD Package Already Exist");
							break;
						}
					}else {
						checkflag	=	false;
						request.setAttribute("status","IPD Package Already Exist");
						break;
					}
				}
				if(checkflag) {
					flag							=	util.save(bean);
					if(flag) {
						//Bed Type Save
						int totBedRows				=	0;
						if(request.getParameter("bedDetailsTblLength")!=null && !request.getParameter("bedDetailsTblLength").equals("")){
							totBedRows				=	Integer.parseInt(request.getParameter("bedDetailsTblLength"));		
						}	
						IpdPacBedTypeTbl ipBed		=	null;
						for(int i=1;i<=totBedRows;i++) {
							ipBed					=	new IpdPacBedTypeTbl();
							ipBed.setIpdPackageHdrTbl(bean);
							MasterRateTypeTbl	 bedCat	=	null;
							if(request.getParameter("bedTypeId"+i) != null && !request.getParameter("bedTypeId"+i).equals("")) {
								bedCat				=	new MasterRateTypeTbl();
								bedCat.setRateTypeId(Integer.parseInt(request.getParameter("bedTypeId"+i)));
								ipBed.setMasterRateTypeTbl(bedCat);
							}
							if(request.getParameter("bedQuantity"+i) != null && !request.getParameter("bedQuantity"+i).equals("")) {
								ipBed.setQuantity(Integer.parseInt(request.getParameter("bedQuantity"+i)));
							}
							util.save(ipBed);
						}
						//Bill Head Save
						int totBillHRows			=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						IpdPacBillHeadsTbl ipBillHead		=	null;
						for(int i=1;i<=totBillHRows;i++) {
							ipBillHead				=	new IpdPacBillHeadsTbl();
							ipBillHead.setIpdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								ipBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								ipBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							util.save(ipBillHead);
						}
						
						//Bill Sub Head Save
						int totBillSubHRows			=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						IpdPacBillHeadsTbl ipBillSubHead		=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							ipBillSubHead			=	new IpdPacBillHeadsTbl();
							ipBillSubHead.setIpdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								ipBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								ipBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							util.save(ipBillSubHead);
						}
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						IpdPacServicePackageTbl ipSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							ipSer					=	new IpdPacServicePackageTbl();
							ipSer.setIpdPackageHdrTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Integer.parseInt(request.getParameter("serviceQty"+i)));
							}
							util.save(ipSer);
						}
						
						//Exclude Services Save
						int totExcludeSerRows				=	0;
						if(request.getParameter("excludeSerDetailsTblLength")!=null && !request.getParameter("excludeSerDetailsTblLength").equals("")){
							totExcludeSerRows				=	Integer.parseInt(request.getParameter("excludeSerDetailsTblLength"));
							IpdPacExcludeServicesTbl ipExSer	=	null;
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;
							for(int i=1;i<=totExcludeSerRows;i++) {
								ipExSer					=	new IpdPacExcludeServicesTbl();
								ipExSer.setIpdPackageHdrTbl(bean);
								ipMatser = null;
								if(request.getParameter("excludeServicesId"+i) != null && !request.getParameter("excludeServicesId"+i).equals("")) {
									ipMatser			=	new MsMatServiceHeaderSpTbl();
									ipMatser.setMaterialServiceSpId(request.getParameter("excludeServicesId"+i));
								}
								ipExSer.setMsMatServiceHeaderSpTbl(ipMatser);
								util.save(ipExSer);
							}
						}	
						
						if(flag){
							request.setAttribute("status","IPD Package saved successfully");
						}else{
							request.setAttribute("status","Failed to save IPD Package Details");
						}
					}else{
						request.setAttribute("status","Failed to save IPD Package Header");
					}
				}else{
					request.setAttribute("status","IPD Package Already Exist");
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
	public ActionForward searchIPDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<IpdPackageHdrTbl> list1		=	new ArrayList<IpdPackageHdrTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 							= 	param.sEcho;
		long pageNo								=	0;
		if(param.iDisplayStart==0){
			pageNo								=	1;
		}else{
			pageNo								=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep					=	dao.searchIPDPackage(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(IpdPackageHdrTbl l : list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getIpdPackageHdrId()));
				if(l.getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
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
	public ActionForward displayIPDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrTbl bean							= 	new IpdPackageHdrTbl();
			ArrayList<IpdPacBedTypeTbl> bedTypeDetails		=	null;
			ArrayList<IpdPacServicePackageTbl> billHDetails =	null;
			ArrayList<IpdPacServicePackageTbl> billSHDetails=	null;
			ArrayList<IpdPacServicePackageTbl> serDetails 	=	null;
			ArrayList<IpdPacExcludeServicesTbl> excludeSerDetails 	=	null;
			String ipdPackageHdrId							=	"";
			if(request.getParameter("ipdPackageHdrId")!=null && !request.getParameter("ipdPackageHdrId").equals("")){
				ipdPackageHdrId								=	request.getParameter("ipdPackageHdrId");
				bean										=	(IpdPackageHdrTbl)util.getObject("IpdPackageHdrTbl", "ipdPackageHdrId", ipdPackageHdrId, 0,0);
				bedTypeDetails								=	util.tableDetails("IpdPacBedTypeTbl", "ipdPackageHdrTbl.ipdPackageHdrId", ipdPackageHdrId);
				serDetails									=	util.tableDetails("IpdPacServicePackageTbl", "ipdPackageHdrTbl.ipdPackageHdrId", ipdPackageHdrId);
				excludeSerDetails							=	util.tableDetails("IpdPacExcludeServicesTbl", "ipdPackageHdrTbl.ipdPackageHdrId", ipdPackageHdrId);
				billHDetails								=	dao.getBillHeadAndSubHeaddetails(ipdPackageHdrId, "billHeads");
				billSHDetails								=	dao.getBillHeadAndSubHeaddetails(ipdPackageHdrId, "billSubHeads");
				request.setAttribute("ipdPacHeader", bean);
				request.setAttribute("bedTypeDetails", bedTypeDetails);
				request.setAttribute("serDetails", serDetails);
				request.setAttribute("excludeSerDetails", excludeSerDetails);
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
	public ActionForward updateIPDPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrTbl bean						=  	(IpdPackageHdrTbl) form;	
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
				ArrayList<IpdPackageHdrTbl> plist		=  	dao.checkIPDPackageDetails(bean);
				if(plist.size() == 0) {
					flag								=	util.update(bean);
					if(flag) {
						//Bed Type Save
						int totBedRows					=	0;
						if(request.getParameter("bedDetailsTblLength")!=null && !request.getParameter("bedDetailsTblLength").equals("")){
							totBedRows					=	Integer.parseInt(request.getParameter("bedDetailsTblLength"));		
						}	
						IpdPacBedTypeTbl ipBed			=	null;
						for(int i=1;i<=totBedRows;i++) {
							ipBed						=	new IpdPacBedTypeTbl();
							ipBed.setIpdPackageHdrTbl(bean);
							MasterRateTypeTbl	 bedCat	=	null;
							if(request.getParameter("ipdPacBedTypeId"+i) != null && !request.getParameter("ipdPacBedTypeId"+i).equals("")){
								ipBed.setIpdPacBedTypeId(Integer.parseInt(request.getParameter("ipdPacBedTypeId"+i)));
							}
							if(request.getParameter("bedTypeId"+i) != null && !request.getParameter("bedTypeId"+i).equals("")) {
								bedCat					=	new MasterRateTypeTbl();
								bedCat.setRateTypeId(Integer.parseInt(request.getParameter("bedTypeId"+i)));
								ipBed.setMasterRateTypeTbl(bedCat);
							}
							if(request.getParameter("bedQuantity"+i) != null && !request.getParameter("bedQuantity"+i).equals("")) {
								ipBed.setQuantity(Integer.parseInt(request.getParameter("bedQuantity"+i)));
							}
							if(ipBed.getIpdPacBedTypeId()!=null){
								util.update(ipBed);
							}else{
								util.save(ipBed);
							}
							
						}
						//Bill Head Save
						int totBillHRows							=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows								=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						IpdPacBillHeadsTbl ipBillHead	=	null;
						for(int i=1;i<=totBillHRows;i++) {
							ipBillHead					=	new IpdPacBillHeadsTbl();
							ipBillHead.setIpdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("ipdPacBillHeadsId"+i) != null && !request.getParameter("ipdPacBillHeadsId"+i).equals("")){
								ipBillHead.setIpdPacBillHeadsId(Integer.parseInt(request.getParameter("ipdPacBillHeadsId"+i)));
							}
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead				=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								ipBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								ipBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							if(ipBillHead.getIpdPacBillHeadsId()!=null){
								util.update(ipBillHead);
							}else{
								util.save(ipBillHead);
							}
						}
						
						//Bill Sub Head Save
						int totBillSubHRows				=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows				=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						IpdPacBillHeadsTbl ipBillSubHead=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							ipBillSubHead				=	new IpdPacBillHeadsTbl();
							ipBillSubHead.setIpdPackageHdrTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("ipdPacBillSubHeadsId"+i) != null && !request.getParameter("ipdPacBillSubHeadsId"+i).equals("")){
								ipBillSubHead.setIpdPacBillHeadsId(Integer.parseInt(request.getParameter("ipdPacBillSubHeadsId"+i)));
							}
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead				=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								ipBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								ipBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							if(ipBillSubHead.getIpdPacBillHeadsId()!=null){
								util.update(ipBillSubHead);
							}else{
								util.save(ipBillSubHead);
							}
						}
						
						//Service Package Save
						int totSerRows					=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows								=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						IpdPacServicePackageTbl ipSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							ipSer						=	new IpdPacServicePackageTbl();
							ipSer.setIpdPackageHdrTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("ipdPacServicePackId"+i) != null && !request.getParameter("ipdPacServicePackId"+i).equals("")){
								ipSer.setIpdPacServicePackId(Integer.parseInt(request.getParameter("ipdPacServicePackId"+i)));
							}
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser				=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Integer.parseInt(request.getParameter("serviceQty"+i)));
							}
							if(ipSer.getIpdPacServicePackId()!=null){
								util.update(ipSer);
							}else{
								util.save(ipSer);
							}
						}
						//Exclude Services Save/Update
						int totExcludeSerRows					=	0;
						if(request.getParameter("excludeSerDetailsTblLength")!=null && !request.getParameter("excludeSerDetailsTblLength").equals("")){
							totExcludeSerRows =	Integer.parseInt(request.getParameter("excludeSerDetailsTblLength"));
							IpdPacExcludeServicesTbl ipExcSer	=	null;
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							for(int i=1;i<=totExcludeSerRows;i++) {
								ipExcSer						=	new IpdPacExcludeServicesTbl();
								ipExcSer.setIpdPackageHdrTbl(bean);
								ipMatser	=	null;
								if(request.getParameter("ipdPacExcludeServicePackId"+i) != null && !request.getParameter("ipdPacExcludeServicePackId"+i).equals("")){
									ipExcSer.setIpdPacExcludeServiceId(Integer.parseInt(request.getParameter("ipdPacExcludeServicePackId"+i)));
								}
								if(request.getParameter("excludeServicesId"+i) != null && !request.getParameter("excludeServicesId"+i).equals("")) {
									ipMatser				=	new MsMatServiceHeaderSpTbl();
									ipMatser.setMaterialServiceSpId(request.getParameter("excludeServicesId"+i));
								}
								ipExcSer.setMsMatServiceHeaderSpTbl(ipMatser);
								
								if(ipExcSer.getIpdPacExcludeServiceId()!=null){
									util.update(ipExcSer);
								}else{
									util.save(ipExcSer);
								}
							}
						}	
						
						if(flag){
							request.setAttribute("status","IPD Package updated successfully");
						}else{
							request.setAttribute("status","Failed to update IPD Package Details");
						}
					}else{
						request.setAttribute("status","Failed to Update IPD Package Header");
					}
				}else{
					request.setAttribute("status","IPD Package Already Exist");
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
	public ActionForward saveIPDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrCustTbl bean					=  	(IpdPackageHdrCustTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				MasterRateTypeTbl category			=	null;
				MsCustomerSpTbl    customer			=	null;
				IpdPackageHdrTbl ipdHdr				= 	null;
				
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					customer 						=	new MsCustomerSpTbl();
					customer.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(customer);
				}
				
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					ipdHdr 						=	new IpdPackageHdrTbl();
					ipdHdr.setIpdPackageHdrId(Integer.parseInt(request.getParameter("service")));
					bean.setIpdPackageHdrTbl(ipdHdr);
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
				
				ArrayList<IpdPackageHdrCustTbl> plist	=  	dao.checkIPDPackagePayerRateDetails(bean);
				Iterator it		=	plist.iterator();
				boolean checkflag 	=	true;
				while (it.hasNext()) {
					IpdPackageHdrCustTbl type 	=	 (IpdPackageHdrCustTbl) it.next();
					if (type.getValidityTo()!=null) {
						if(bean.getValidityFrom().before(type.getValidityTo()) || bean.getValidityFrom().equals(type.getValidityTo())){
							checkflag	=	false;
							request.setAttribute("status","Ipd Package Already Exist");
							break;
						}
					}else {
						checkflag	=	false;
						request.setAttribute("status","Ipd Package Already Exist");
						break;
					}
				}
				if(checkflag) { 
					flag							=	util.save(bean);
					if(flag) {
						//Bed Type Save
						int totBedRows				=	0;
						if(request.getParameter("bedDetailsTblLength")!=null && !request.getParameter("bedDetailsTblLength").equals("")){
							totBedRows				=	Integer.parseInt(request.getParameter("bedDetailsTblLength"));		
						}	
						IpdPacBedTypeCustTbl ipBed		=	null;
						for(int i=1;i<=totBedRows;i++) {
							
							ipBed					=	new IpdPacBedTypeCustTbl();
							ipBed.setIpdPackageHdrCustTbl(bean);
							MasterRateTypeTbl	 bedCat	=	null;
							if(request.getParameter("bedTypeId"+i) != null && !request.getParameter("bedTypeId"+i).equals("")) {
								bedCat				=	new MasterRateTypeTbl();
								bedCat.setRateTypeId(Integer.parseInt(request.getParameter("bedTypeId"+i)));
								ipBed.setMasterRateTypeTbl(bedCat);
							}
							if(request.getParameter("bedQuantity"+i) != null && !request.getParameter("bedQuantity"+i).equals("")) {
								ipBed.setQuantity(Integer.parseInt(request.getParameter("bedQuantity"+i)));
							}
							util.save(ipBed);
						}
						//Bill Head Save
						int totBillHRows			=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						IpdPacBillHeadsCustTbl ipBillHead		=	null;
						for(int i=1;i<=totBillHRows;i++) {
							
							ipBillHead				=	new IpdPacBillHeadsCustTbl();
							ipBillHead.setIpdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								ipBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								ipBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							util.save(ipBillHead);
						}
						
						//Bill Sub Head Save
						int totBillSubHRows			=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						IpdPacBillHeadsCustTbl ipBillSubHead		=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							
							ipBillSubHead			=	new IpdPacBillHeadsCustTbl();
							ipBillSubHead.setIpdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								ipBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								ipBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							util.save(ipBillSubHead);
						}
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						IpdPacServicePackCustTbl ipSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							
							ipSer					=	new IpdPacServicePackCustTbl();
							ipSer.setIpdPackageHdrCustTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Integer.parseInt(request.getParameter("serviceQty"+i)));
							}
							util.save(ipSer);
						}
						//Exclude Service Package Save
						int totExcSerRows				=	0;
						if(request.getParameter("excSerDetailsTblLength")!=null && !request.getParameter("excSerDetailsTblLength").equals("")){
							totExcSerRows				=	Integer.parseInt(request.getParameter("excSerDetailsTblLength"));		
						}	
						IpdPacExcludeServicesCustTbl ipExcSer	=	null;
						MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
						for(int i=1;i<=totExcSerRows;i++) {
							
							ipExcSer					=	new IpdPacExcludeServicesCustTbl();
							ipExcSer.setIpdPackageHdrCustTbl(bean);
							ipMatser	=	null;	
							if(request.getParameter("excServicesId"+i) != null && !request.getParameter("excServicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("excServicesId"+i));
								ipExcSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							util.save(ipExcSer);
						}
						if(flag){
							request.setAttribute("status","IPD Package Payer Rate saved successfully");
						}else{
							request.setAttribute("status","Failed to save Package Payer Rate Details");
						}
					}else{
						request.setAttribute("status","Failed to save IPD Package Payer Rate Header");
					}
				}else{
					request.setAttribute("status","IPD Package Payer Rate Already Exist");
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
	public ActionForward searchIPDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<IpdPackageHdrCustTbl> list1		=	new ArrayList<IpdPackageHdrCustTbl>();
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
			for(IpdPackageHdrCustTbl l: list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getIpdPackageHdrCustId()));
				if(l.getMsCustomerSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterRateTypeTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterRateTypeTbl().getRateTypeDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIpdPackageHdrTbl()!=null){
					row.add(new JsonPrimitive(l.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc().toUpperCase()));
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
	public ActionForward displayIPDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrCustTbl bean							= 	new IpdPackageHdrCustTbl();
			ArrayList<IpdPacBedTypeCustTbl> bedTypeDetails		=	null;
			ArrayList<IpdPacBillHeadsCustTbl> billHDetails =	null;
			ArrayList<IpdPacBillHeadsCustTbl> billSHDetails=	null;
			ArrayList<IpdPacServicePackCustTbl> serDetails 	=	null;
			ArrayList<IpdPacExcludeServicesCustTbl> excSerDetails 	=	null;
			String ipdPackageHdrCustId						=	"";
			if(request.getParameter("ipdPackageHdrCustId")!=null && !request.getParameter("ipdPackageHdrCustId").equals("")){
				ipdPackageHdrCustId								=	request.getParameter("ipdPackageHdrCustId");
				bean										=	(IpdPackageHdrCustTbl)util.getObject("IpdPackageHdrCustTbl", "ipdPackageHdrCustId", ipdPackageHdrCustId, 0,0);
				bedTypeDetails								=	util.tableDetails("IpdPacBedTypeCustTbl", "ipdPackageHdrCustTbl.ipdPackageHdrCustId", ipdPackageHdrCustId);
				serDetails									=	util.tableDetails("IpdPacServicePackCustTbl", "ipdPackageHdrCustTbl.ipdPackageHdrCustId", ipdPackageHdrCustId);
				excSerDetails								=	util.tableDetails("IpdPacExcludeServicesCustTbl", "ipdPackageHdrCustTbl.ipdPackageHdrCustId", ipdPackageHdrCustId);
				billHDetails								=	dao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPackageHdrCustId, "billHeads");
				billSHDetails								=	dao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPackageHdrCustId, "billSubHeads");
				request.setAttribute("ipdPacPayerRateHeader", bean);
				request.setAttribute("bedTypeDetails", bedTypeDetails);
				request.setAttribute("serDetails", serDetails);
				request.setAttribute("excSerDetails", excSerDetails);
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
	public ActionForward updateIPDPackagePayerRate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrCustTbl bean					=  	(IpdPackageHdrCustTbl) form;	
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				MsMatServiceHeaderSpTbl matSer		=	null;
				MsCustomerSpTbl    customer			=	null;
				IpdPackageHdrTbl ipdHdr				= 	null;
				MasterRateTypeTbl category			=	null;
				
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					customer 						=	new MsCustomerSpTbl();
					customer.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(customer);
				}
				
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					ipdHdr 						=	new IpdPackageHdrTbl();
					ipdHdr.setIpdPackageHdrId(Integer.parseInt(request.getParameter("service")));
					bean.setIpdPackageHdrTbl(ipdHdr);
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
				
				ArrayList<IpdPackageHdrCustTbl> plist	=  	dao.checkIPDPackagePayerRateDetails(bean);
				if(plist.size() == 0) { 
					flag							=	util.update(bean);
					if(flag) {
						//Bed Type Save
						int totBedRows				=	0;
						if(request.getParameter("bedDetailsTblLength")!=null && !request.getParameter("bedDetailsTblLength").equals("")){
							totBedRows				=	Integer.parseInt(request.getParameter("bedDetailsTblLength"));		
						}	
						IpdPacBedTypeCustTbl ipBed		=	null;
						for(int i=1;i<=totBedRows;i++) {
							
							ipBed					=	new IpdPacBedTypeCustTbl();
							ipBed.setIpdPackageHdrCustTbl(bean);
							MasterRateTypeTbl	 bedCat	=	null;
							if(request.getParameter("ipdPacBedTypeId"+i) != null && !request.getParameter("ipdPacBedTypeId"+i).equals("")){
								ipBed.setIpdPacBedTypeCustId(Integer.parseInt(request.getParameter("ipdPacBedTypeId"+i)));
							}
							if(request.getParameter("bedTypeId"+i) != null && !request.getParameter("bedTypeId"+i).equals("")) {
								bedCat				=	new MasterRateTypeTbl();
								bedCat.setRateTypeId(Integer.parseInt(request.getParameter("bedTypeId"+i)));
								ipBed.setMasterRateTypeTbl(bedCat);
							}
							if(request.getParameter("bedQuantity"+i) != null && !request.getParameter("bedQuantity"+i).equals("")) {
								ipBed.setQuantity(Integer.parseInt(request.getParameter("bedQuantity"+i)));
							}
							if(ipBed.getIpdPacBedTypeCustId()!=null){
								util.update(ipBed);
							}else{
								util.save(ipBed);
							}
						}
						//Bill Head Save
						int totBillHRows			=	0;
						if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
							totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
						}	
						IpdPacBillHeadsCustTbl ipBillHead		=	null;
						for(int i=1;i<=totBillHRows;i++) {
							
							ipBillHead				=	new IpdPacBillHeadsCustTbl();
							ipBillHead.setIpdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("ipdPacBillHeadsId"+i) != null && !request.getParameter("ipdPacBillHeadsId"+i).equals("")){
								ipBillHead.setIpdPacBillHeadsCustId(Integer.parseInt(request.getParameter("ipdPacBillHeadsId"+i)));
							}
							if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								ipBillHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
								ipBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
							}
							if(ipBillHead.getIpdPacBillHeadsCustId()!=null){
								util.update(ipBillHead);
							}else{
								util.save(ipBillHead);
							}
						}
						
						//Bill Sub Head Save
						int totBillSubHRows			=	0;
						if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
							totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
						}	
						IpdPacBillHeadsCustTbl ipBillSubHead		=	null;
						for(int i=1;i<=totBillSubHRows;i++) {
							
							ipBillSubHead			=	new IpdPacBillHeadsCustTbl();
							ipBillSubHead.setIpdPackageHdrCustTbl(bean);
							MasterBillHeadsTbl	 billHead	=	null;	
							if(request.getParameter("ipdPacBillSubHeadsId"+i) != null && !request.getParameter("ipdPacBillSubHeadsId"+i).equals("")){
								ipBillSubHead.setIpdPacBillHeadsCustId(Integer.parseInt(request.getParameter("ipdPacBillSubHeadsId"+i)));
							}
							if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
								billHead			=	new MasterBillHeadsTbl();
								billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								ipBillSubHead.setMasterBillHeadsTbl(billHead);
							}
							if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
								ipBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
							}
							if(ipBillSubHead.getIpdPacBillHeadsCustId()!=null){
								util.update(ipBillSubHead);
							}else{
								util.save(ipBillSubHead);
							}
						}
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						IpdPacServicePackCustTbl ipSer	=	null;
						for(int i=1;i<=totSerRows;i++) {
							
							ipSer					=	new IpdPacServicePackCustTbl();
							ipSer.setIpdPackageHdrCustTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("ipdPacServicePackId"+i) != null && !request.getParameter("ipdPacServicePackId"+i).equals("")){
								ipSer.setIpdPacServicePackCustId(Integer.parseInt(request.getParameter("ipdPacServicePackId"+i)));
							}
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Integer.parseInt(request.getParameter("serviceQty"+i)));
							}
							if(ipSer.getIpdPacServicePackCustId()!=null){
								util.update(ipSer);
							}else{
								util.save(ipSer);
							}
							
						}
						//Exclude Service Package Save
						int totExcSerRows				=	0;
						if(request.getParameter("excSerDetailsTblLength")!=null && !request.getParameter("excSerDetailsTblLength").equals("")){
							totExcSerRows				=	Integer.parseInt(request.getParameter("excSerDetailsTblLength"));		
						}	
						IpdPacExcludeServicesCustTbl ipExcSer	=	null;
						MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
						for(int i=1;i<=totExcSerRows;i++) {
							ipExcSer					=	new IpdPacExcludeServicesCustTbl();
							ipExcSer.setIpdPackageHdrCustTbl(bean);
							ipMatser	=	null;	
							if(request.getParameter("ipdPacExcServicePackId"+i) != null && !request.getParameter("ipdPacExcServicePackId"+i).equals("")){
								ipExcSer.setIpdPacExcludeServiceCustId(Integer.parseInt(request.getParameter("ipdPacExcServicePackId"+i)));
							}
							if(request.getParameter("excServicesId"+i) != null && !request.getParameter("excServicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("excServicesId"+i));
								ipExcSer.setMsMatServiceHeaderSpTbl(ipMatser);
							}
							if(ipExcSer.getIpdPacExcludeServiceCustId()!=null){
								util.update(ipExcSer);
							}else{
								util.save(ipExcSer);
							}
							
						}
						if(flag){
							request.setAttribute("status","IPD Package Payer Rate Updated successfully");
						}else{
							request.setAttribute("status","Failed to Update Package Payer Rate Details");
						}
					}else{
						request.setAttribute("status","Failed to Update IPD Package Payer Rate Header");
					}
				}else{
					request.setAttribute("status","IPD Package Payer Rate Already Exist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			//e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	public ActionForward assignServtoPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPacServiceAssgnTbl bean	= new IpdPacServiceAssgnTbl();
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
			IpdPacServiceAssgnTbl bean	= 	new IpdPacServiceAssgnTbl();
			String packageId = "";
			if(request.getParameter("package") != null && !request.getParameter("package").equals("")) {
				packageId = request.getParameter("package");
			}
			bean = dao.getServByPackageId(packageId);
			if(bean!=null){
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Service is not assigned to this IPD Package");	
			}
		} catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("assignServToPack");
	}
	public ActionForward updateServtoPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPacServiceAssgnTbl bean	= new IpdPacServiceAssgnTbl();
			MsMatServiceHeaderSpTbl service = null;
			String packageId = "";
			if(request.getParameter("assgnServId")!=null && !request.getParameter("assgnServId").equals("")){
				bean.setIpdPacServiceAssgnId(Long.parseLong(request.getParameter("assgnServId")));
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