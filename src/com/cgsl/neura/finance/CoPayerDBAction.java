package com.cgsl.neura.finance;

import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.CoPayerBillTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class CoPayerDBAction extends DispatchAction {

	CoPayerDAO dao 	= 	 new CoPayerDAO();
	Utility util 			=	 Utility.getInstance();
	SimpleDateFormat sdf	=	 new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	 new SimpleDateFormat("dd/MM/yyyy");
	org.apache.log4j.Logger log		=	Logger.getLogger(CoPayerDBAction.class);
	
	public ActionForward searchPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		DecimalFormat numberFormat = new DecimalFormat("#.00");
		String term				   = request.getParameter("term");
		list					   = dao.searchPatient(term.toUpperCase());
		boolean coPayFlag= true;
		try {
			JsonArray array 				= 	new JsonArray();
			if(list!=null && list.size()>0){
				
				JsonObject row   = null;
				for (Object[] patObjs : list) {
					row 		= 	new JsonObject();
					row.addProperty("patId",patObjs[0].toString());
					row.addProperty("patName",patObjs[1].toString()+patObjs[2].toString()+patObjs[3].toString());
					row.addProperty("epiId",patObjs[4].toString());
					double cgst=0.00;
					double sgst=0.00;
					double gst=0.00;
					ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", patObjs[4].toString());
					ArrayList coPayerBill =(ArrayList)util.tableDetails1("CoPayerBillTbl", "episodeDetailsTbl.episodeId", patObjs[4].toString(),"activeFlag");
					
					Iterator serIt	=	patientPayAppMain.iterator();
					while(serIt.hasNext()){
					PatientPaymentApportionmentTbl patApportTbl =(PatientPaymentApportionmentTbl)serIt.next(); 
						if(patApportTbl!=null && !patApportTbl.equals("")  && patApportTbl.getEpisodeServiceRenderedTbl()!=null && patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl()!=null && patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl()!=null 
								&& patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null 
								&& patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!patApportTbl.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")
								&& patApportTbl.getPatientContribution()<=0.0 && patApportTbl.getTpa1Contribution()>0.00){
								PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", patApportTbl.getEpisodeServiceRenderedTbl().getServiceRenderedId(), 0);
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && patApportTbl.getEpisodeServiceRenderedTbl().getServicePrice()>4999){
								cgst=cgst+type1.getCgstPercentage();
								sgst=sgst+type1.getSgstPercentage();
								gst=cgst+sgst;
							}
						}
					}
					row.addProperty("tot",numberFormat.format((Double.parseDouble(patObjs[5].toString()))+gst));//patObjs[5].toString());
					if(coPayerBill.size()==0) {
						array.add(row);
					}
					
				}
				list.clear();
			}
			response.getWriter().print(array.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward saveCoPayBill(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Date date                   =   new Date();
		CoPayerBillTbl coBean        =   null;
		
		CoPayerBillTbl  coPayBean   =   new CoPayerBillTbl(); 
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
		try {
			
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")) {
				EpisodeDetailsTbl  epi = new EpisodeDetailsTbl();
				   epi.setEpisodeId(request.getParameter("episodeId"));
				   coPayBean.setEpisodeDetailsTbl(epi);
				}  if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")) {
					PatientDetailsTbl  pat  = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
					coPayBean.setPatientDetailsTbl(pat);
				} if(request.getParameter("totamt")!=null && !request.getParameter("totamt").equalsIgnoreCase("")) {
					coPayBean.setTotAmt(Double.parseDouble(request.getParameter("totamt")));
				}else {  
					coPayBean.setTotAmt(0d);
				} if(request.getParameter("coPayLabel")!=null && !request.getParameter("coPayLabel").equalsIgnoreCase("")) {
					coPayBean.setCoPayLabel(request.getParameter("coPayLabel"));
				}else {  
					coPayBean.setCoPayLabel("");
				} if(request.getParameter("coamt")!=null && !request.getParameter("coamt").equalsIgnoreCase("")) {
					coPayBean.setCoPayAmt(Double.parseDouble(request.getParameter("coamt")));
				}else {  
					coPayBean.setCoPayAmt(0d);
				} if(request.getParameter("coamtPer")!=null && !request.getParameter("coamtPer").equalsIgnoreCase("")) {
					coPayBean.setCoPayPer(Double.parseDouble(request.getParameter("coamtPer")));
				}else {  
					coPayBean.setCoPayPer(0d);
				} if(request.getParameter("mouLabel")!=null && !request.getParameter("mouLabel").equalsIgnoreCase("")) {
					coPayBean.setMouLabel(request.getParameter("mouLabel"));
				}else {  
					coPayBean.setMouLabel("");
				} if(request.getParameter("mouamt")!=null && !request.getParameter("mouamt").equalsIgnoreCase("")) {
					coPayBean.setMouAmt(Double.parseDouble(request.getParameter("mouamt")));
				}else {  
					coPayBean.setMouAmt(0d);
				}  if(request.getParameter("mouamtPer")!=null && !request.getParameter("mouamtPer").equalsIgnoreCase("")) {
					coPayBean.setMouPer(Double.parseDouble(request.getParameter("mouamtPer")));
				}else {  
					coPayBean.setMouPer(0d);
				}  if(request.getParameter("diffLabel")!=null && !request.getParameter("diffLabel").equalsIgnoreCase("")) {
					coPayBean.setDiffAmtLabel(request.getParameter("diffLabel"));
				}else {  
					coPayBean.setDiffAmtLabel("");
				}  if(request.getParameter("diffLabelamt")!=null && !request.getParameter("diffLabelamt").equalsIgnoreCase("")) {
					coPayBean.setDiffAmt(Double.parseDouble(request.getParameter("diffLabelamt")));
				}else {  
					coPayBean.setDiffAmt(0d);
				}  if(request.getParameter("diffPer")!=null && !request.getParameter("diffPer").equalsIgnoreCase("")) {
					coPayBean.setDiffAmtPer(Double.parseDouble(request.getParameter("diffPer")));
				}else {  
					coPayBean.setDiffAmtPer(0d);
				}  if(request.getParameter("splLabel")!=null && !request.getParameter("splLabel").equalsIgnoreCase("")) {
					coPayBean.setSplConLabel(request.getParameter("splLabel"));
				}else {  
					coPayBean.setSplConLabel("");
				}  if(request.getParameter("splamt")!=null && !request.getParameter("splamt").equalsIgnoreCase("")) {
					coPayBean.setSplConAmt(Double.parseDouble(request.getParameter("splamt")));
				}else {  
					coPayBean.setSplConAmt(0d);
				}  if(request.getParameter("splPer")!=null && !request.getParameter("splPer").equalsIgnoreCase("")) {
					coPayBean.setSplConPer(Double.parseDouble(request.getParameter("splPer")));
				}else {  
					coPayBean.setSplConPer(0d);
				}  if(request.getParameter("organizationAmt")!=null && !request.getParameter("organizationAmt").equalsIgnoreCase("")) {
					coPayBean.setOrganizationDueAmt(Double.parseDouble(request.getParameter("organizationAmt")));
				} else {  
					coPayBean.setOrganizationDueAmt(0d);
				} if(request.getParameter("pharmacyAmt")!=null && !request.getParameter("pharmacyAmt").equalsIgnoreCase("")) {
					coPayBean.setPharmacyAmt(Double.parseDouble(request.getParameter("pharmacyAmt")));
				}else {  
					coPayBean.setPharmacyAmt(0d);
				} 
				coPayBean.setActiveFlag("1");
				coPayBean.setGeneratedBy(genBy);
				coPayBean.setGeneratedDt(date);
				coBean = 	(CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl", "episodeDetailsTbl", request.getParameter("episodeId"),"activeFlag" ,"1" );
				if(coBean != null){
					coBean.setActiveFlag("0");
					util.update(coBean);
				}
				boolean flag = util.save(coPayBean);
		        if(flag){
		        	request.setAttribute("status", "Co Payer Bill Saved Successfully ");
		        }
		 
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("failure");
			}
		return mapping.findForward("success");
	}

	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<CoPayerBillTbl> list		=	new ArrayList<CoPayerBillTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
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
			
			for(CoPayerBillTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCoPayId()));
				row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+l.getPatientDetailsTbl().getLastName()));
				row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));				
				row.add(new JsonPrimitive(Math.round(l.getTotAmt())));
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
	
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		String payId								=	 request.getParameter("coPayId");	
		if(payId != null && payId != "") {
			ArrayList<CoPayerBillTbl> list			=	dao.display(Integer.parseInt(payId));
			Iterator<CoPayerBillTbl> it				=	list.iterator();
			while(it.hasNext()) {
				CoPayerBillTbl vo						=	(CoPayerBillTbl) it.next();
				
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	public ActionForward update(ActionMapping mapping,ActionForm form, 
			HttpServletRequest request, HttpServletResponse response)
					throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		Date date                   =   new Date();
		CoPayerBillTbl  coPayBean   =   new CoPayerBillTbl(); 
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
	
		try {
			  if(request.getParameter("coPayId")!=null && !request.getParameter("coPayId").equals("")){			    	
				  coPayBean 	= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl", "coPayId", request.getParameter("coPayId"), "", "");   
			  }
			  if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")) {
					EpisodeDetailsTbl  epi = new EpisodeDetailsTbl();
					   epi.setEpisodeId(request.getParameter("episodeId"));
					   coPayBean.setEpisodeDetailsTbl(epi);
					}  if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")) {
						PatientDetailsTbl  pat  = new PatientDetailsTbl();
						pat.setPatientId(request.getParameter("patientId"));
						coPayBean.setPatientDetailsTbl(pat);
					} if(request.getParameter("totamt")!=null && !request.getParameter("totamt").equalsIgnoreCase("")) {
						coPayBean.setTotAmt(Double.parseDouble(request.getParameter("totamt")));
					}else {  
						coPayBean.setTotAmt(0d);
					} if(request.getParameter("coPayLabel")!=null && !request.getParameter("coPayLabel").equalsIgnoreCase("")) {
						coPayBean.setCoPayLabel(request.getParameter("coPayLabel"));
					}else {  
						coPayBean.setCoPayLabel("");
					} if(request.getParameter("coamt")!=null && !request.getParameter("coamt").equalsIgnoreCase("")) {
						coPayBean.setCoPayAmt(Double.parseDouble(request.getParameter("coamt")));
					}else {  
						coPayBean.setCoPayAmt(0d);
					} if(request.getParameter("coamtPer")!=null && !request.getParameter("coamtPer").equalsIgnoreCase("")) {
						coPayBean.setCoPayPer(Double.parseDouble(request.getParameter("coamtPer")));
					}else {  
						coPayBean.setCoPayPer(0d);
					} if(request.getParameter("mouLabel")!=null && !request.getParameter("mouLabel").equalsIgnoreCase("")) {
						coPayBean.setMouLabel(request.getParameter("mouLabel"));
					}else {  
						coPayBean.setMouLabel("");
					} if(request.getParameter("mouamt")!=null && !request.getParameter("mouamt").equalsIgnoreCase("")) {
						coPayBean.setMouAmt(Double.parseDouble(request.getParameter("mouamt")));
					}else {  
						coPayBean.setMouAmt(0d);
					}  if(request.getParameter("mouamtPer")!=null && !request.getParameter("mouamtPer").equalsIgnoreCase("")) {
						coPayBean.setMouPer(Double.parseDouble(request.getParameter("mouamtPer")));
					}else {  
						coPayBean.setMouPer(0d);
					}  if(request.getParameter("diffLabel")!=null && !request.getParameter("diffLabel").equalsIgnoreCase("")) {
						coPayBean.setDiffAmtLabel(request.getParameter("diffLabel"));
					}else {  
						coPayBean.setDiffAmtLabel("");
					}  if(request.getParameter("diffLabelamt")!=null && !request.getParameter("diffLabelamt").equalsIgnoreCase("")) {
						coPayBean.setDiffAmt(Double.parseDouble(request.getParameter("diffLabelamt")));
					}else {  
						coPayBean.setDiffAmt(0d);
					}  if(request.getParameter("diffPer")!=null && !request.getParameter("diffPer").equalsIgnoreCase("")) {
						coPayBean.setDiffAmtPer(Double.parseDouble(request.getParameter("diffPer")));
					}else {  
						coPayBean.setDiffAmtPer(0d);
					}  if(request.getParameter("splLabel")!=null && !request.getParameter("splLabel").equalsIgnoreCase("")) {
						coPayBean.setSplConLabel(request.getParameter("splLabel"));
					}else {  
						coPayBean.setSplConLabel("");
					}  if(request.getParameter("splamt")!=null && !request.getParameter("splamt").equalsIgnoreCase("")) {
						coPayBean.setSplConAmt(Double.parseDouble(request.getParameter("splamt")));
					}else {  
						coPayBean.setSplConAmt(0d);
					}  if(request.getParameter("splPer")!=null && !request.getParameter("splPer").equalsIgnoreCase("")) {
						coPayBean.setSplConPer(Double.parseDouble(request.getParameter("splPer")));
					}else {  
						coPayBean.setSplConPer(0d);
					}  if(request.getParameter("organizationAmt")!=null && !request.getParameter("organizationAmt").equalsIgnoreCase("")) {
						coPayBean.setOrganizationDueAmt(Double.parseDouble(request.getParameter("organizationAmt")));
					} else {  
						coPayBean.setOrganizationDueAmt(0d);
					} if(request.getParameter("pharmacyAmt")!=null && !request.getParameter("pharmacyAmt").equalsIgnoreCase("")) {
						coPayBean.setPharmacyAmt(Double.parseDouble(request.getParameter("pharmacyAmt")));
					}else {  
						coPayBean.setPharmacyAmt(0d);
					} 
					coPayBean.setGeneratedBy(genBy);
					coPayBean.setGeneratedDt(date);
					
					boolean flag = util.update(coPayBean);
			        if(flag){
				      request.setAttribute("status", "Co Payer  Details Updated Successfully ");
			        }else {
			        	request.setAttribute("status", "Co Payer Details Failed in Update ");
			        }
			
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward getPharmacyAmt(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {	
	
		Double totAmt = 0d;
		String patientId = "";
		String episodeId= "";
		String patName = "";
		Double pharmacyAmt = 0d;
		
		if(request.getParameter("totamt")!=null && !request.getParameter("totamt").equalsIgnoreCase("")) {
			totAmt  = Double.parseDouble(request.getParameter("totamt"));
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")) {
			patientId =  request.getParameter("patientId");
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")) {
			episodeId = request.getParameter("episodeId");
		}
		if(request.getParameter("patName")!=null && !request.getParameter("patName").equalsIgnoreCase("")) {
			patName = request.getParameter("patName");
		}
		
		pharmacyAmt = dao.getPharmacyAmt(patientId,episodeId);
		request.setAttribute("amount", pharmacyAmt);
		request.setAttribute("patName", patName);
		request.setAttribute("episodeId",episodeId );
		request.setAttribute("patientId", patientId);
		request.setAttribute("totAmt",totAmt );
		return mapping.findForward("success");
	}
}
