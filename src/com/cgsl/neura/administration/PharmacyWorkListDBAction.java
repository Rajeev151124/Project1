package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Random;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.MasterPricingMatrixItemTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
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
import com.cgsl.neura.dao.UtilityDAO;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class PharmacyWorkListDBAction extends DispatchAction {
	PharmacyWorkListDAO  dao  	= 	new PharmacyWorkListDAO();
	
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyWorkListDBAction.class);
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdfTime1			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	String highRiskColor		=	"Red";
	String laslColor			=	"Blue";
	String antiBioColor			=	"Orange";
	String narcoticColor		=	"Green";
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<PatientPrescribeDrugsTbl> list	=	new ArrayList<PatientPrescribeDrugsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
		}
		EntityWithPageCount ep	=	dao.searchPWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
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
			int i=1;
			for(Object obj : list) {
				JsonArray row 	= 	new JsonArray();
				
				//S No
				PatientPrescribeDrugsTbl ed = new PatientPrescribeDrugsTbl();
				EpisodeServiceRenderedTbl eps = new EpisodeServiceRenderedTbl();
				
				 if(obj instanceof  PatientPrescribeDrugsTbl) {
					  ed = (PatientPrescribeDrugsTbl) obj;
					  row.add(new JsonPrimitive(i));//0
						
						//Generated Date 1
						
						if(ed.getGeneratedTime() != null && !ed.getGeneratedTime().equals("")) {
							row.add(new JsonPrimitive(sdfTime1.format(ed.getGeneratedTime())));
						}else{
							row.add(new JsonPrimitive(""));
						}
						String patientId="",patCatgeoryDesc="",patCatgeoryId="",billingType="";
						//patient Id 2
						if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
							patientId = ed.getPatientDetailsTbl().getPatientId();
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//patient Name 3
						if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null  && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
						} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
						} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
						} else {
							row.add(new JsonPrimitive(""));
						}
						// Episode Id 4
						String episodeId="";
						if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null && !ed.getEpisodeDetailsTbl().getEpisodeId().equals("")){
							episodeId = ed.getEpisodeDetailsTbl().getEpisodeId();
							row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
						}
						//  prescribedBy 5
						if(ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null && !ed.getEmpDetailsTblOnBehalfOrderBy().getLastName().equals("") && !ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName().equals("")){
							row.add(new JsonPrimitive(ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()+ " " +ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()));
						}else if (ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null && !ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName().equals("")){
							row.add(new JsonPrimitive(ed.getEmpDetailsTblOnBehalfOrderBy().getFirstName()));
						}else if (ed.getEmpDetailsTblOnBehalfOrderBy()!=null && ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null && !ed.getEmpDetailsTblOnBehalfOrderBy().getLastName().equals("")){
							row.add(new JsonPrimitive(ed.getEmpDetailsTblOnBehalfOrderBy().getLastName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//IndentedBy 6
						if(ed.getGeneratedBy()!=null && !ed.getGeneratedBy().equals("")){
							row.add(new JsonPrimitive(ed.getGeneratedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//pat catgeory 7
						if(patientId!=null && !patientId.equals("")) {
							PatientDetailsTbl p = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0l);
							if(p!=null && p.getMasterPatientcategoryTbl()!=null && p.getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null && !p.getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")) {
								patCatgeoryDesc = p.getMasterPatientcategoryTbl().getPatientCategoryDesc();
							}if(p!=null && p.getMasterPatientcategoryTbl()!=null && p.getMasterPatientcategoryTbl().getPatientCategoryId()!=null && !p.getMasterPatientcategoryTbl().getPatientCategoryId().equals("")) {
								patCatgeoryId = p.getMasterPatientcategoryTbl().getPatientCategoryId().toString();
							}
						}
						if(patCatgeoryDesc!=null && !patCatgeoryDesc.equals("")){
							row.add(new JsonPrimitive(patCatgeoryDesc));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//order Id 8
						if(ed.getOrderId()!=null && !ed.getOrderId().equals("")){
							row.add(new JsonPrimitive(ed.getOrderId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//patient Status 9
			
						if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientStatus() !=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientStatus()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//Remarks 10
						
						if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getRemarks() !=null){
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getRemarks()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(ed.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId()!=null){ //11
							row.add(new JsonPrimitive(ed.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						row.add(new JsonPrimitive("")); //12
						Integer rateTypeId=0;
						EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
						if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
							rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
						}
						if(patCatgeoryId!=null && !patCatgeoryId.equals("")){
							MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCatgeoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
					        if(mpmi!=null && mpmi.getBillingType()!=null) {
					        	billingType = mpmi.getBillingType();
					        }
						}
						if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) { //13
							row.add(new JsonPrimitive("1"));
						}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
							row.add(new JsonPrimitive("0"));
						}else{
							row.add(new JsonPrimitive("1"));
						}
						row.add(new JsonPrimitive("")); //14
						if(ed.getPatientDetailsTbl().getDob()!=null) {
							row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getDob().toString()));
						}
						data.add(row);
				 }else {
					 eps = (EpisodeServiceRenderedTbl) obj; 
					 row.add(new JsonPrimitive(i)); //0
						
						//Generated Date 1
						
						if(eps.getGeneratedTime() != null && !eps.getGeneratedTime().equals("")) {
							row.add(new JsonPrimitive(sdfTime1.format(eps.getGeneratedTime())));
						}else{
							row.add(new JsonPrimitive(""));
						}
						String patientId="",patCatgeoryDesc="",patCatgeoryId="",billingType="";
						//patient Id  2
						if(eps.getPatientDetailsTbl()!=null && eps.getPatientDetailsTbl().getPatientId() !=null){
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getPatientId()));
							patientId = eps.getPatientDetailsTbl().getPatientId();
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//patient Name 3
						if(eps.getPatientDetailsTbl() != null && eps.getPatientDetailsTbl().getFirstName()!=null  && !eps.getPatientDetailsTbl().getFirstName().equals("")
								&& eps.getPatientDetailsTbl().getLastName() != null && !eps.getPatientDetailsTbl().getLastName().equals("")) {
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getFirstName()+" "+eps.getPatientDetailsTbl().getLastName()));
						} else if(eps.getPatientDetailsTbl() != null && eps.getPatientDetailsTbl().getFirstName()!=null
								&& !eps.getPatientDetailsTbl().getFirstName().equals("")){
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getFirstName()));
						} else if(eps.getPatientDetailsTbl() != null && eps.getPatientDetailsTbl().getLastName()!=null 
								&& !eps.getPatientDetailsTbl().getLastName().equals("")){
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getLastName()));
						} else {
							row.add(new JsonPrimitive(""));
						}
						
						// Episode Id 4
						String episodeId="";
						if(eps.getEpisodeDetailsTbl()!=null && eps.getEpisodeDetailsTbl().getEpisodeId()!=null && !eps.getEpisodeDetailsTbl().getEpisodeId().equals("")){
							episodeId = eps.getEpisodeDetailsTbl().getEpisodeId();
							row.add(new JsonPrimitive(eps.getEpisodeDetailsTbl().getEpisodeId()));
						}
						//  prescribedBy 5
						if(eps.getEmpDetailsTblOnBehalfOrderBy()!=null) {
							if(eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null && eps.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null && !eps.getEmpDetailsTblOnBehalfOrderBy().getLastName().equals("") && !eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName().equals("")){
								row.add(new JsonPrimitive(eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName()+ " " +eps.getEmpDetailsTblOnBehalfOrderBy().getLastName()));
						}else if (eps.getEmpDetailsTblOnBehalfOrderBy()!=null && eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null && !eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName().equals("")){
							row.add(new JsonPrimitive(eps.getEmpDetailsTblOnBehalfOrderBy().getFirstName()));
						}else if (eps.getEmpDetailsTblOnBehalfOrderBy()!=null && eps.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null && !eps.getEmpDetailsTblOnBehalfOrderBy().getLastName().equals("")){
							row.add(new JsonPrimitive(eps.getEmpDetailsTblOnBehalfOrderBy().getLastName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//IndentedBy 6
						if(eps.getGeneratedBy()!=null && !eps.getGeneratedBy().equals("")){
							row.add(new JsonPrimitive(eps.getGeneratedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(patientId!=null && !patientId.equals("")) {
							PatientDetailsTbl p = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0l);
							if(p!=null && p.getMasterPatientcategoryTbl()!=null && p.getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null && !p.getMasterPatientcategoryTbl().getPatientCategoryDesc().equals("")) {
								patCatgeoryDesc = p.getMasterPatientcategoryTbl().getPatientCategoryDesc();
							}if(p!=null && p.getMasterPatientcategoryTbl()!=null && p.getMasterPatientcategoryTbl().getPatientCategoryId()!=null && !p.getMasterPatientcategoryTbl().getPatientCategoryId().equals("")) {
								patCatgeoryId = p.getMasterPatientcategoryTbl().getPatientCategoryId().toString();
							}
						}	
						if(patCatgeoryDesc!=null && !patCatgeoryDesc.equals("")){ //7
							row.add(new JsonPrimitive(patCatgeoryDesc));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//order Id
						if(eps.getOrderId()!=null && !eps.getOrderId().equals("")){ //8
							row.add(new JsonPrimitive(eps.getOrderId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//patient Status 9
			
					
						if(eps.getPatientDetailsTbl()!=null && eps.getPatientDetailsTbl().getPatientStatus() !=null){
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getPatientStatus()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//Remarks 10
						
						if(eps.getPatientDetailsTbl()!=null && eps.getPatientDetailsTbl().getRemarks() !=null){
							row.add(new JsonPrimitive(eps.getPatientDetailsTbl().getRemarks()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(eps.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId()!=null){ //11
							row.add(new JsonPrimitive(eps.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(eps.getMasterMaterialGroupSpTbl()!=null && eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() !=null){ //12
							row.add(new JsonPrimitive(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						Integer rateTypeId=0;
						EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
						if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
							rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
						}
						if(patCatgeoryId!=null && !patCatgeoryId.equals("")){
							MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCatgeoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
					        if(mpmi!=null && mpmi.getBillingType()!=null) {
					        	billingType = mpmi.getBillingType();
					        }
						}
						if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {//13
							row.add(new JsonPrimitive("1"));
						}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
							row.add(new JsonPrimitive("0"));
						}else{
							row.add(new JsonPrimitive("1"));
						}
						if(eps.getPriority()!=null){ //14
							row.add(new JsonPrimitive(eps.getPriority()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
				 }
				 
				}
				 i++;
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
		    	return mapping.findForward("opsuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			//return mapping.findForward("failure");
			return mapping.findForward("opsuccess");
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
	public ActionForward confirmdrugs(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId	=	request.getParameter("episodeId");
			String remarks		=	request.getParameter("remarks");
			String processId	=	request.getParameter("processId");
			boolean flag		=	dao.confirmdrugs(episodeId,processId,remarks);
			if(flag){
				request.setAttribute("status","Confirmed Successfully");
			}else{
				request.setAttribute("status","Failed to Confirm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		PatientPrescribeDrugsTbl bean	=	null;
		EpisodeServiceRenderedTbl epsbean	=	null;
		String patientId				=	request.getParameter("patientId");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		
		DrugsVo	drugsVO					=	null;
		ArrayList<DrugsVo> listOfIDs	=	null;
		ArrayList<DrugsVo> drugsList	=	new ArrayList<DrugsVo>();
		ArrayList payerList 			= 	new ArrayList();
		String payerName				=	"";
		String materialGrpSpID   = "";
		try{
			//add code for Payer Type
			payerList = dao.getEpiosdePayerPlanDetails(patientId, episodeId);
			Iterator itr= payerList.iterator();
			while(itr.hasNext()){
				EpisodePayerPlanTbl episodePayer = (EpisodePayerPlanTbl)itr.next();
				payerName= episodePayer.getMsCustomerSpTbl().getName2();
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("") ){
				if(request.getParameter("materialGrpSPID")!=null && !request.getParameter("materialGrpSPID").equals("")){
					materialGrpSpID = request.getParameter("materialGrpSPID");
				}
				 //if( materialGrpSpID.equals("")) {
					ArrayList arrayList 	=	util.tableDetailsList("PatientPrescribeDrugsTbl", "patientDetailsTbl.patientId",patientId,"orderId",request.getParameter("orderID"),"isDeleted","0" );
					Iterator it				=	arrayList.iterator();
					String age = "";
					String FullYear = "";
					String abhaNumber = "";
					String abhaAddress = "";
					String gender = "";
					String phoneNo = "";
					while(it.hasNext()) {
						
						String drugsId	=	null;
						bean			=	(PatientPrescribeDrugsTbl)it.next();
						int issuedQty	=	0;
						if(bean.getChangeQuantity()!=null){
							issuedQty	=	bean.getChangeQuantity();
						}
						if(age!=null && age.equals("") && bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getDob()!=null){
							request.setAttribute("age", util.convertDatetoAge(new SimpleDateFormat("yyyy-MM-dd").format(bean.getPatientDetailsTbl().getDob())));
						}
						
						
						
						if(bean.getQuantity()>issuedQty){
							if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
								drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
							}
							if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
								request.setAttribute("status","User is not Assigned a Store");
								return mapping.findForward("display");
							}
							int pendingQuantity			=	bean.getQuantity() - (issuedQty);        
							listOfIDs		=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
							if(listOfIDs.size()>0){
								DrugsVo ed		=	null;
								for(int i=0 ; i<listOfIDs.size() ; i++){
									ed		=	(DrugsVo)listOfIDs.get(i);
									if(ed.getQuantity()!=null && ed.getQuantity()>0){
										drugsVO	=	new DrugsVo();
										
										if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
											drugsVO.setMaterialNo(ed.getMaterialNo());
										}
										if(ed.getPrice()!=null && !ed.getPrice().equals("")){
											drugsVO.setPrice(ed.getPrice());
										}
										if(ed.getUom()!=null && !ed.getUom().equals("")){
											drugsVO.setUom(ed.getUom());
										}
										if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
											drugsVO.setBatchNo(ed.getBatchNo());
										}
										if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
											drugsVO.setVatPer(ed.getVatPer());
										}else{
											drugsVO.setVatPer("");
										}
										if(ed.getPlant()!=null && !ed.getPlant().equals("")){
											drugsVO.setPlant(ed.getPlant());
										}
										if(ed.getLocation()!=null && !ed.getLocation().equals("")){
											drugsVO.setLocation(ed.getLocation());
										}
										if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
											drugsVO.setStorageLoc(ed.getStorageLoc());
										}
										if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//Stock
											drugsVO.setQuantity(ed.getQuantity());
											if(pendingQuantity>=ed.getQuantity().intValue()){
												drugsVO.setConfirmQty(ed.getQuantity().intValue());
											}else{
												drugsVO.setConfirmQty(pendingQuantity);
											}
											pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();
										}
										if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
											drugsVO.setExpDate(ed.getExpDate());
										}
										if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
											drugsVO.setMfgDate(ed.getMfgDate());
										}
										
										if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
											drugsVO.setCompanyCode(ed.getCompanyCode());
										}					
										if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
											drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
										}
										
										if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
											String dateTime	=	sdf.format(bean.getGeneratedDate());
											drugsVO.setDate(dateTime);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(bean.getDescription()!=null && !bean.getDescription().equals("")){
											drugsVO.setDescription(bean.getDescription());
										}
										if(bean.getChangeQuantity()!=null && !bean.getChangeQuantity().equals("")){//issued
											drugsVO.setChangedQty(bean.getChangeQuantity());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else if(bean.getDosage().equals("ADVBYDOC")){
												Dosage	=	"";
											}
											else{
												Dosage	=	"5";
											}
											drugsVO.setDosage(bean.getDosage());
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom();
											}
										}else {
												dosageDetails = " As advised by doctor "+concatDosageDetails+" Dose(s) for "+bean.getDuration()+" "+bean.getDurationUom();
										}
										
										
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										//for payerName
										drugsVO.setPayerName(payerName);
										drugsList.add(drugsVO);
										if(pendingQuantity<=0){
											break;
										}
									}
								}//end of for loop
						
						}else{
							drugsVO	=	new DrugsVo();
							if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
								drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							}
							if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
								drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							
							if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
								drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
							}
							if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
								drugsVO.setQuantityOrdered(bean.getQuantity());
							}
							if(bean.getDescription()!=null && !bean.getDescription().equals("")){
								drugsVO.setDescription(bean.getDescription());
							}
							drugsVO.setFullYear(((Date)bean.getPatientDetailsTbl().getDob()).toString());
							drugsVO.setAbhaNumber(bean.getPatientDetailsTbl().getAbhaNumber());
							drugsVO.setAbhaAddress(bean.getPatientDetailsTbl().getAbhaAddress());
							drugsVO.setGender(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
							drugsVO.setPhoneNo(bean.getPatientDetailsTbl().getMobile());
							//Rahiman 
							
							
							String Dosage	=	"";
							if(bean.getDosage()!=null){
								if(bean.getDosage().equals("OD")){
									Dosage	=	"1";
								}
								else if(bean.getDosage().equals("BD")){
									Dosage	=	"2";
								}
								else if(bean.getDosage().equals("TD")){
									Dosage	=	"3";
								}
								else if(bean.getDosage().equals("QD")){
									Dosage	=	"4";
								}
								else if(bean.getDosage().equals("ADVBYDOC")){
									Dosage	=	"";
								}
								else{
									Dosage	=	"5";
								}
								drugsVO.setDosage(bean.getDosage());
							}
							String concatDosageDetails	=	"0";
							String dosageDetails		=	"";
							if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
								concatDosageDetails	=	bean.getDosageQuantity();
							}
							if(!Dosage.equals("")){
								if(Dosage.equals("5")){
									dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
								}
								else{
									dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom();
								}
							}else {
									dosageDetails = " As advised by doctor "+concatDosageDetails+" Dose(s) for "+bean.getDuration()+" "+bean.getDurationUom();
							}
							
							
							if(dosageDetails!=null && !dosageDetails.equals("")){
								drugsVO.setDosageDetails(dosageDetails);
							}
							if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
								drugsVO.setRowColor(highRiskColor);
							}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
								drugsVO.setRowColor(laslColor);
							}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
								drugsVO.setRowColor(narcoticColor);
							}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
								drugsVO.setRowColor(antiBioColor);
							}else{
								drugsVO.setRowColor("");
							}
							drugsList.add(drugsVO);
						}
							
					}//end of while loop
				}
			  //}//mat grp id	
			  if(materialGrpSpID.equals("166")) {
					ArrayList arrayList1 	=	util.tableDetailsList("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId",patientId,"orderId",request.getParameter("orderID"),"","" );
					Iterator it1				=	arrayList1.iterator();
					String age1 = "";
					while(it1.hasNext()) {
						String drugsId	=	null;
						epsbean			=	(EpisodeServiceRenderedTbl)it1.next();
						int issuedQty	=	0;
						if(epsbean.getChangeQuantity()!=null){
							issuedQty	=	Integer.parseInt(epsbean.getChangeQuantity());
						}
						if(age1!=null && age1.equals("") && epsbean.getPatientDetailsTbl()!=null && epsbean.getPatientDetailsTbl().getDob()!=null){
							request.setAttribute("age", util.convertDatetoAge(new SimpleDateFormat("yyyy-MM-dd").format(epsbean.getPatientDetailsTbl().getDob())));
						}
						if(epsbean.getQuantity()>issuedQty){
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
								drugsId	= epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
							}
							if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
								request.setAttribute("status","User is not Assigned a Store");
								return mapping.findForward("display");
							}
							int pendingQuantity			=	epsbean.getQuantity() - (issuedQty);        
							listOfIDs		=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
							if(listOfIDs.size()>0){
								DrugsVo ed		=	null;
								for(int i=0 ; i<listOfIDs.size() ; i++){
									ed		=	(DrugsVo)listOfIDs.get(i);
									if(ed.getQuantity()!=null && ed.getQuantity()>0){
										drugsVO	=	new DrugsVo();
										
										if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
											drugsVO.setMaterialNo(ed.getMaterialNo());
										}
										if(ed.getPrice()!=null && !ed.getPrice().equals("")){
											drugsVO.setPrice(ed.getPrice());
										}
										if(ed.getUom()!=null && !ed.getUom().equals("")){
											drugsVO.setUom(ed.getUom());
										}
										if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
											drugsVO.setBatchNo(ed.getBatchNo());
										}
										if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
											drugsVO.setVatPer(ed.getVatPer());
										}else{
											drugsVO.setVatPer("");
										}
										if(ed.getPlant()!=null && !ed.getPlant().equals("")){
											drugsVO.setPlant(ed.getPlant());
										}
										if(ed.getLocation()!=null && !ed.getLocation().equals("")){
											drugsVO.setLocation(ed.getLocation());
										}
										if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
											drugsVO.setStorageLoc(ed.getStorageLoc());
										}
										if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//Stock
											drugsVO.setQuantity(ed.getQuantity());
											if(pendingQuantity>=ed.getQuantity().intValue()){
												drugsVO.setConfirmQty(ed.getQuantity().intValue());
											}else{
												drugsVO.setConfirmQty(pendingQuantity);
											}
											pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();
										}
										if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
											drugsVO.setExpDate(ed.getExpDate());
										}
										if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
											drugsVO.setMfgDate(ed.getMfgDate());
										}
										
										if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
											drugsVO.setCompanyCode(ed.getCompanyCode());
										}					
										if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
											drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
										}
										
										if(epsbean.getGeneratedDate()!=null && !epsbean.getGeneratedDate().equals("")){
											String dateTime	=	sdf.format(epsbean.getGeneratedDate());
											drugsVO.setDate(dateTime);
										}
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
											drugsVO.setMaterialName(epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(epsbean.getRemarks()!=null && !epsbean.getRemarks().equals("")){
											drugsVO.setDescription(epsbean.getRemarks());
										}
										if(epsbean.getChangeQuantity()!=null && !epsbean.getChangeQuantity().equals("")){//issued
											drugsVO.setChangedQty(Integer.parseInt(epsbean.getChangeQuantity()));
										}
										String Dosage	=	"";
										if(epsbean.getDosage()!=null){
											if(epsbean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(epsbean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(epsbean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(epsbean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else if(epsbean.getDosage().equals("ADVBYDOC")){
												Dosage	=	"";
											}
											else{
												Dosage	=	"5";
											}
											drugsVO.setDosage(epsbean.getDosage());
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(epsbean.getDosageQuantity()!=null && !epsbean.getDosageQuantity().equals("")){
											concatDosageDetails	=	epsbean.getDosageQuantity();
										}
										/*if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Tab(s) 1 time(s) in a day for "+epsbean.getDuration()+" "+epsbean.getDurationUom()+" - "+epsbean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Tab(s) "+Dosage+" time(s) in a day for "+epsbean.getDuration()+" "+epsbean.getDurationUom();
											}
										}
										
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}*/
										
										if(epsbean.getQuantity()!=null && !epsbean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(epsbean.getQuantity());
										}
										
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										//for payerName
										drugsVO.setPayerName(payerName);
										drugsList.add(drugsVO);
										if(pendingQuantity<=0){
											break;
										}
									}
								}//end of for loop
						
						}else{
							drugsVO	=	new DrugsVo();
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
								drugsVO.setMaterialNo(epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							}
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
								drugsVO.setMaterialName(epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
								drugsVO.setGenericName(epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
							}
							if(epsbean.getQuantity()!=null && !epsbean.getQuantity().equals("")){
								drugsVO.setQuantityOrdered(epsbean.getQuantity());
							}
							if(epsbean.getRemarks()!=null && !epsbean.getRemarks().equals("")){
								drugsVO.setDescription(epsbean.getRemarks());
							}
							String Dosage	=	"";
							if(epsbean.getDosage()!=null){
								if(epsbean.getDosage().equals("OD")){
									Dosage	=	"1";
								}
								else if(epsbean.getDosage().equals("BD")){
									Dosage	=	"2";
								}
								else if(epsbean.getDosage().equals("TD")){
									Dosage	=	"3";
								}
								else if(epsbean.getDosage().equals("QD")){
									Dosage	=	"4";
								}
								else if(epsbean.getDosage().equals("ADVBYDOC")){
									Dosage	=	"";
								}
								else{
									Dosage	=	"5";
								}
								drugsVO.setDosage(epsbean.getDosage());
							}
							if(Dosage!=null && !Dosage.equals("")){
								drugsVO.setDosageDetails(Dosage);
							}
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
								drugsVO.setRowColor(highRiskColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
								drugsVO.setRowColor(laslColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
								drugsVO.setRowColor(narcoticColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
								drugsVO.setRowColor(antiBioColor);
							}else{
								drugsVO.setRowColor("");
							}
							drugsList.add(drugsVO);
						}
							
					}//end of while loop
				 }
				}  
			  
			}else{
				return mapping.findForward("failure");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		request.setAttribute("patientStatus", request.getParameter("patientStatus"));
		request.setAttribute("remarks", request.getParameter("remarks"));
		request.setAttribute("doctorId", request.getParameter("doctorId"));
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("display");
	}
	
	//OPD
	
	public ActionForward searchIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
	}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		
		System.out.println("testing the values...........");
		String abhaNumber="";
		String abhaAddress="";
		String phoneNo ="";
		String gender="";
	
		String pat= 	request.getParameter("patientId");
		PatientDetailsTbl patdetails= (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId" , pat, 0, 0l);
		if(patdetails!=null) {
		abhaNumber = patdetails.getAbhaNumber();
		abhaAddress =patdetails.getAbhaAddress();
		phoneNo = patdetails.getMobile();
		gender= patdetails.getMasterGenderTbl().getGenderDesc();
		}
		
		
		Collection<IPDPharmacyWorkListVO> list	=	new ArrayList<IPDPharmacyWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIPDPWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			String epiPayer ="";
			int i=list.size();
			for(IPDPharmacyWorkListVO es : list) {
				JsonArray row 	= 	new JsonArray();
				if(es!=null){
					row.add(new JsonPrimitive(i));
					if(es.getPatientId()!=null && !es.getPatientId().equals("")){
						row.add(new JsonPrimitive(es.getPatientId()));
						
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(es.getPatientId()!=null && !es.getPatientId().equals("") && es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						epiPayer= util.getPatientPayerType(es.getPatientId(),es.getEpisodeId());
					}
					//
					//patient Name2
					String patientName	=	"";
					if(es.getFirstName()!=null && !es.getFirstName().equals("")){
						patientName	=	es.getFirstName();
					}
					if(es.getLastName()!=null && !es.getLastName().equals("")){
						patientName	=	patientName +" "+ es.getLastName();
					}
					row.add(new JsonPrimitive(patientName));
					
					// Episode Id 3
					String episodeId="";
					if(es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						episodeId = es.getEpisodeId();
						row.add(new JsonPrimitive(es.getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// indented by 4
					if(es.getIndentedBy()!=null && !es.getIndentedBy().equals("")){
						row.add(new JsonPrimitive(es.getIndentedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// prescribedBy 5
					if(es.getGeneratedBy()!=null && !es.getGeneratedBy().equals("")){
						row.add(new JsonPrimitive(es.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient category 6
					if(es.getPatientCategory() != null && !es.getPatientCategory().equals("")) {
						row.add(new JsonPrimitive(es.getPatientCategory()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//Floor/Nursing Station 7
					String floorNS="";
					if(es.getFloor()!=null && !es.getFloor().equals("")){
						floorNS	=	es.getFloor();
					}
					if(es.getNursinStationName()!=null && !es.getNursinStationName().equals("")){
						floorNS	=	floorNS + " / "+es.getNursinStationName();
					}
					row.add(new JsonPrimitive(floorNS));
					
					//Room/Bed 8
					String roomBed="";
					if(es.getRoomName()!=null && !es.getRoomName().equals("")){
						roomBed	=	es.getRoomName();
					}
					if(es.getBedName()!=null && !es.getBedName().equals("")){
						roomBed	=	roomBed + " / "+es.getBedName();
					}
					row.add(new JsonPrimitive(roomBed));
					
					// Pharmacy generated Time -9
					String dateTime	=		"";
					if(es.getGeneratedTime() != null && !es.getGeneratedTime().equals("")) {
						dateTime	=	sdfTime1.format(es.getGeneratedTime());
					}
					
					row.add(new JsonPrimitive(dateTime));
					
					//DOB -Age-10
					if(es.getDob()!=null && !es.getDob().equals("")){
						row.add(new JsonPrimitive(es.getDob()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//OrderId-11
					if(es.getOrderId()!=null && !es.getOrderId().equals("")){
						row.add(new JsonPrimitive(es.getOrderId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//PharmacyStatus-12
					if(es.getPharmacyIssueStatus()!=null && es.getPharmacyIssueStatus().equals("PARCIAL")){
						row.add(new JsonPrimitive(es.getPharmacyIssueStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Active Payer -13
					if(epiPayer!=null && !epiPayer.equals("")){
						row.add(new JsonPrimitive(epiPayer));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//sos -14
					
					if(es.getDosage()!=null && !es.getDosage().equals("")){ 
						row.add(new JsonPrimitive(es.getDosage()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patCategoryId="",billingType="";
					Integer rateTypeId=0;
					EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
					if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
						rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
					}
					if(es.getPatientCategoryId()!=null && !es.getPatientCategoryId().equals("")){
						patCategoryId = es.getPatientCategoryId();
						MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
				        if(mpmi!=null && mpmi.getBillingType()!=null) {
				        	billingType = mpmi.getBillingType();
				        }
					}
					if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) { //15
						row.add(new JsonPrimitive("1"));
					}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
						row.add(new JsonPrimitive("0"));
					}else{
						row.add(new JsonPrimitive("1"));
					}
					data.add(row);
					i--;
				}
			}
			
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("ipsuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("ipsuccess");
		}
	}
	
	//searchEmg
	

	public ActionForward searchEmg(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<IPDPharmacyWorkListVO> list	=	new ArrayList<IPDPharmacyWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchEmgPWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			int i=list.size();
			for(IPDPharmacyWorkListVO es : list) {
				JsonArray row 	= 	new JsonArray();
				if(es!=null){
					row.add(new JsonPrimitive(i));
					if(es.getPatientId()!=null && !es.getPatientId().equals("")){
						row.add(new JsonPrimitive(es.getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//patient Name2
					String patientName	=	"";
					if(es.getFirstName()!=null && !es.getFirstName().equals("")){
						patientName	=	es.getFirstName();
					}
					if(es.getLastName()!=null && !es.getLastName().equals("")){
						patientName	=	patientName +" "+ es.getLastName();
					}
					row.add(new JsonPrimitive(patientName));
					
					// Episode Id 33
					String episodeId="";
					if(es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						episodeId = es.getEpisodeId();
						row.add(new JsonPrimitive(es.getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// prescribedBy 4
					
					if(es.getGeneratedBy()!=null && !es.getGeneratedBy().equals("")){
						row.add(new JsonPrimitive(es.getIndentedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					// indented by5
					if(es.getIndentedBy()!=null && !es.getIndentedBy().equals("")){
						row.add(new JsonPrimitive(es.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}

					//patient category 6
					if(es.getPatientCategory() != null && !es.getPatientCategory().equals("")) {
						row.add(new JsonPrimitive(es.getPatientCategory()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//Floor/Nursing Station 7
					String floorNS="";
					if(es.getFloor()!=null && !es.getFloor().equals("")){
						floorNS	=	es.getFloor();
					}
					if(es.getNursinStationName()!=null && !es.getNursinStationName().equals("")){
						floorNS	=	floorNS + " / "+es.getNursinStationName();
					}
					row.add(new JsonPrimitive(floorNS));
					
					//Room/Bed 8
					String roomBed="";
					if(es.getRoomName()!=null && !es.getRoomName().equals("")){
						roomBed	=	es.getRoomName();
					}
					if(es.getBedName()!=null && !es.getBedName().equals("")){
						roomBed	=	roomBed + " / "+es.getBedName();
					}
					row.add(new JsonPrimitive(roomBed));
					
					// Pharmacy generated Date 9 
					String dateTime="";
					if(es.getGeneratedDate() != null && !es.getGeneratedDate().equals("")) {
						String date1	=	util.convertDateFormat(es.getGeneratedDate());
						dateTime		=	date1;
					}
					if(es.getGeneratedTime() != null && !es.getGeneratedTime().equals("")) {
						String time1	=	timeFormatter.format(es.getGeneratedTime());
						dateTime = dateTime+" "+time1;
					}
					row.add(new JsonPrimitive(dateTime));
					
					//DOB -Age-10
					if(es.getDob()!=null && !es.getDob().equals("")){
						row.add(new JsonPrimitive(es.getDob()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//ServiceRenderId 11
					if(es.getOrderId()!=null && !es.getOrderId().equals("")){
						row.add(new JsonPrimitive(es.getOrderId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patCategoryId="",billingType="";
					Integer rateTypeId=0;
					EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
					if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
						rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
					}
					if(es.getPatientCategoryId()!=null && !es.getPatientCategoryId().equals("")){
						patCategoryId = es.getPatientCategoryId();
						MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
				        if(mpmi!=null && mpmi.getBillingType()!=null) {
				        	billingType = mpmi.getBillingType();
				        }
					}
					if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
						row.add(new JsonPrimitive("1"));
					}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
						row.add(new JsonPrimitive("0"));
					}else{
						row.add(new JsonPrimitive("1"));//12
					}
					if(es.getPharmacyIssueStatus()!=null && es.getPharmacyIssueStatus().equals("PARCIAL")){//13
						row.add(new JsonPrimitive(es.getPharmacyIssueStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					i--;
				}
			}
			
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	//return mapping.findForward("success");
		    	return mapping.findForward("ersuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("ersuccess");
		}
	}
	
	public ActionForward displayIPD(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
		String orderId					=	request.getParameter("orderID");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		ArrayList<DrugsVo> listOfIDs	=	null;
		ArrayList list 					= 	new ArrayList();
		ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
		DrugsVo	drugsVO					=	null;
		try{
			if(orderId!=null && !orderId.equals("")){
				list 	= (ArrayList) session.createQuery("from  EpisodeServiceRenderedTbl e where e.orderId='"+orderId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag='1' and e.confirmedQty<=e.quantity").list(); 	
				
				Iterator it						=	list.iterator();
				while(it.hasNext()) {
					String drugsId				=	null;
					bean						=	(EpisodeServiceRenderedTbl)it.next();
					if(bean!=null){
						int returnedQuant	=	0;
						if(bean.getPharmacyConfirmQuantity()!=null){
							returnedQuant	=	bean.getPharmacyConfirmQuantity();
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
								if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
									drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
									if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
										request.setAttribute("status","User is not Assigned a Store");
										return mapping.findForward("displayIPD");
									}
									int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
									listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
									if(listOfIDs.size()>0){
										DrugsVo ed	=	null;
										for(int i=0 ; i<listOfIDs.size() ; i++){
											ed	=	(DrugsVo)listOfIDs.get(i);
											if(ed.getQuantity()!=null && ed.getQuantity()>0){
												drugsVO	=	new DrugsVo();
												if(ed.getPlant()!=null && !ed.getPlant().equals("")){
													drugsVO.setPlant(ed.getPlant());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStorageLoc(ed.getStorageLoc());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStoreId(ed.getStorageLoc());
												}
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
													drugsVO.setMaterialNo(ed.getMaterialNo());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
													drugsVO.setBatchNo(ed.getBatchNo());
												}
												if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
													drugsVO.setExpDate(ed.getExpDate());
												}
												if(ed.getPrice()!=null && !ed.getPrice().equals("")){
													drugsVO.setPrice(ed.getPrice());
												}
												if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
													drugsVO.setVatPer(ed.getVatPer());
												}else{
													drugsVO.setVatPer("");
												}
												if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
													drugsVO.setQuantity(ed.getQuantity());
													if(pendingQuantity>=ed.getQuantity().intValue()){
														drugsVO.setConfirmQty(ed.getQuantity().intValue());
													}else{
														drugsVO.setConfirmQty(pendingQuantity);
													}
													pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
													drugsVO.setReasonForChange(bean.getReasonForChange());
												}
												if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
													String dateTime	=	sdfDate.format(bean.getGeneratedDate());
													drugsVO.setDate(dateTime);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												
												if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
													drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
												}
												if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
													drugsVO.setCompanyCode(ed.getCompanyCode());
												}					
												if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
													drugsVO.setMfgDate(ed.getMfgDate());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												if(ed.getCgstId()!=null && !ed.getCgstId().equals("")){
													drugsVO.setCgstId(ed.getCgstId());
												}
												if(ed.getSgstId()!=null && !ed.getSgstId().equals("")){
													drugsVO.setSgstId(ed.getSgstId());
												}
												if(ed.getIgstId()!=null && !ed.getIgstId().equals("")){
													drugsVO.setIgstId(ed.getIgstId());
												}
												if(ed.getCgstPer()!=null && !ed.getCgstPer().equals("")){
													drugsVO.setCgstPer(ed.getCgstPer());
												}else{
													drugsVO.setCgstPer(0.0);
												}
												if(ed.getSgstPer()!=null && !ed.getSgstPer().equals("")){
													drugsVO.setSgstPer(ed.getSgstPer());
												}else{
													drugsVO.setSgstPer(0.0);
												}
												if(ed.getIgstPer()!=null && !ed.getIgstPer().equals("")){
													drugsVO.setIgstPer(ed.getIgstPer());
												}else{
													drugsVO.setIgstPer(0.0);
												}
												drugsList.add(drugsVO);
												if(pendingQuantity<=0){
													break;
												}
											}	
											
										}//end of for loop
				
									}//end of list size if
									else{
										drugsVO	=	new DrugsVo();
										if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
											drugsVO.setServiceRenderId(bean.getServiceRenderedId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
											int confrmdQuant	=	bean.getConfirmedQty();
											if(bean.getPharmacyConfirmQuantity()!=null){														
												confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
											}
											drugsVO.setChangedQty(confrmdQuant);
										}
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
										}
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else{
												Dosage	=	"5";
											}
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
											}
										}
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
								}
							}
						}
					}
				}//end of while loop
			}else{
				return mapping.findForward("failure");
			}
			
		}
		catch(Exception e){
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayIPD");	
	}	
	
	//emergency 
	
	public ActionForward displayEmg(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
		String orderId					=	request.getParameter("orderID");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		ArrayList<DrugsVo> listOfIDs	=	null;
		
		ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
		DrugsVo	drugsVO					=	null;
		try{
			if(orderId!=null && !orderId.equals("")){
				ArrayList arrayList 			=	util.tableDetailsList("EpisodeServiceRenderedTbl", "orderId", orderId, "episodeDetailsTbl.episodeId", episodeId, "msMatServiceHeaderSpTbl.mtposMara", "NORM");
				Iterator it						=	arrayList.iterator();
				while(it.hasNext()) {
					String drugsId				=	null;
					bean						=	(EpisodeServiceRenderedTbl)it.next();
					if(bean!=null){
						int returnedQuant	=	0;
						if(bean.getPharmacyConfirmQuantity()!=null){
							returnedQuant	=	bean.getPharmacyConfirmQuantity();
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
								if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
									drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
									if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
										request.setAttribute("status","User is not Assigned a Store");
										return mapping.findForward("displayEMG");
									}
									int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
									listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
									if(listOfIDs.size()>0){
										boolean isStock	=	false;
										DrugsVo ed	=	null;
										for(int i=listOfIDs.size()-1; i>=0;i--) {
											ed	=	(DrugsVo)listOfIDs.get(i);
											if(ed.getQuantity()!=null && ed.getQuantity()>0){
												isStock	=	true;
												drugsVO	=	new DrugsVo();
												if(ed.getPlant()!=null && !ed.getPlant().equals("")){
													drugsVO.setPlant(ed.getPlant());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStorageLoc(ed.getStorageLoc());
												}
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
													drugsVO.setMaterialNo(ed.getMaterialNo());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
													drugsVO.setBatchNo(ed.getBatchNo());
												}
												if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
													drugsVO.setExpDate(ed.getExpDate());
												}
												if(ed.getPrice()!=null && !ed.getPrice().equals("")){
													drugsVO.setPrice(ed.getPrice());
												}
												if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
													String vatString	=	util.getIDFromDesc("vatCode", "vatDesc", "MasterVatTbl", ed.getVatPer());
													if(vatString!=null && !vatString.equals("")){
														drugsVO.setVatPer(vatString);
													}else{
														drugsVO.setVatPer("");
													}
												}
												if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
													drugsVO.setQuantity(ed.getQuantity());
													if(pendingQuantity>=ed.getQuantity().intValue()){
														drugsVO.setConfirmQty(ed.getQuantity().intValue());
													}else{
														drugsVO.setConfirmQty(pendingQuantity);
													}
													pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
													drugsVO.setReasonForChange(bean.getReasonForChange());
												}
												if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
													String dateTime	=	sdfDate.format(bean.getGeneratedDate());
													drugsVO.setDate(dateTime);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												
												if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
													drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
												}
												if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
													drugsVO.setCompanyCode(ed.getCompanyCode());
												}					
												if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
													drugsVO.setMfgDate(ed.getMfgDate());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												drugsList.add(drugsVO);
												if(pendingQuantity<=0){
													break;
												}
											}	
											
										}//end of for loop
										if(!isStock){//there is no stock
											drugsVO	=	new DrugsVo();
											if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
												drugsVO.setServiceRenderId(bean.getServiceRenderedId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
												drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
												drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
											}
										
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
												drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
											}
											if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
												int confrmdQuant	=	bean.getConfirmedQty();
												if(bean.getPharmacyConfirmQuantity()!=null){														
													confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
												}
												drugsVO.setChangedQty(confrmdQuant);
											}
											if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
												drugsVO.setQuantityOrdered(bean.getQuantity());
											}
											if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
												drugsVO.setDescription(bean.getRemarks());
											}
											String Dosage	=	"";
											if(bean.getDosage()!=null){
												if(bean.getDosage().equals("OD")){
													Dosage	=	"1";
												}
												else if(bean.getDosage().equals("BD")){
													Dosage	=	"2";
												}
												else if(bean.getDosage().equals("TD")){
													Dosage	=	"3";
												}
												else if(bean.getDosage().equals("QD")){
													Dosage	=	"4";
												}
												else{
													Dosage	=	"5";
												}
											}
											String concatDosageDetails	=	"0";
											String dosageDetails		=	"";
											if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
												concatDosageDetails	=	bean.getDosageQuantity();
											}
											if(!Dosage.equals("")){
												if(Dosage.equals("5")){
													dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
												}
												else{
													dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
												}
											}
											if(dosageDetails!=null && !dosageDetails.equals("")){
												drugsVO.setDosageDetails(dosageDetails);
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
												drugsVO.setRowColor(highRiskColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
												drugsVO.setRowColor(laslColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
												drugsVO.setRowColor(narcoticColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
												drugsVO.setRowColor(antiBioColor);
											}else{
												drugsVO.setRowColor("");
											}
											drugsList.add(drugsVO);
										}//end of stock condition
									}//end of list size if
									else{
										drugsVO	=	new DrugsVo();
										if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
											drugsVO.setServiceRenderId(bean.getServiceRenderedId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
											int confrmdQuant	=	bean.getConfirmedQty();
											if(bean.getPharmacyConfirmQuantity()!=null){														
												confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
											}
											drugsVO.setChangedQty(confrmdQuant);
										}
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
										}
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else{
												Dosage	=	"5";
											}
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
											}
										}
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
								}
							}
						}
					}
				}//end of while loop
			}else{
				return mapping.findForward("failure");
			}
			
		}
		catch(Exception e){
			log.error(e);
		}
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayEMG");	
	}
	protected ActionForward unspecified(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		return mapping.findForward("noDispatchMethod");
	}
	public ActionForward searchIPConsumables(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<IPDPharmacyWorkListVO> list	=	new ArrayList<IPDPharmacyWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIPConsumablesWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(IPDPharmacyWorkListVO es : list) {
				JsonArray row 	= 	new JsonArray();
				if(es!=null){
					if(es.getPatientId()!=null && !es.getPatientId().equals("")){
						row.add(new JsonPrimitive(es.getPatientId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//patient Name1
					String patientName	=	"";
					if(es.getFirstName()!=null && !es.getFirstName().equals("")){
						patientName	=	es.getFirstName();
					}
					if(es.getLastName()!=null && !es.getLastName().equals("")){
						patientName	=	patientName +" "+ es.getLastName();
					}
					row.add(new JsonPrimitive(patientName));
					
					// Episode Id 2
					String episodeId="";
					if(es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						 episodeId = es.getEpisodeId();
						row.add(new JsonPrimitive(es.getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// indented by 3
					if(es.getIndentedBy()!=null && !es.getIndentedBy().equals("")){
						row.add(new JsonPrimitive(es.getIndentedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// prescribedBy 4
					if(es.getGeneratedBy()!=null && !es.getGeneratedBy().equals("")){
						row.add(new JsonPrimitive(es.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient category 5
					if(es.getPatientCategory() != null && !es.getPatientCategory().equals("")) {
						row.add(new JsonPrimitive(es.getPatientCategory()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//Floor/Nursing Station 6
					String floorNS="";
					if(es.getFloor()!=null && !es.getFloor().equals("")){
						floorNS	=	es.getFloor();
					}
					if(es.getNursinStationName()!=null && !es.getNursinStationName().equals("")){
						floorNS	=	floorNS + " / "+es.getNursinStationName();
					}
					row.add(new JsonPrimitive(floorNS));
					
					//Room/Bed 7
					String roomBed="";
					if(es.getRoomName()!=null && !es.getRoomName().equals("")){
						roomBed	=	es.getRoomName();
					}
					if(es.getBedName()!=null && !es.getBedName().equals("")){
						roomBed	=	roomBed + " / "+es.getBedName();
					}
					row.add(new JsonPrimitive(roomBed));
					
					
					// Pharmacy generated Time -8
					if(es.getGeneratedTime() != null && !es.getGeneratedTime().equals("")) {
						row.add(new JsonPrimitive(sdfTime1.format(es.getGeneratedTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					
					//DOB -Age-9
					if(es.getDob()!=null && !es.getDob().equals("")){
						row.add(new JsonPrimitive(es.getDob()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//OrderId-10
					if(es.getOrderId()!=null && !es.getOrderId().equals("")){
						row.add(new JsonPrimitive(es.getOrderId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//PharmacyStatus-11
					if(es.getPharmacyIssueStatus()!=null && es.getPharmacyIssueStatus().equals("PARCIAL")){
						row.add(new JsonPrimitive(es.getPharmacyIssueStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String epiPayer ="";
					if(es.getPatientId()!=null && !es.getPatientId().equals("") && es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						epiPayer= util.getPatientPayerType(es.getPatientId(),es.getEpisodeId());
					}
					//Active Payer -12
					if(epiPayer!=null && !epiPayer.equals("")){
						row.add(new JsonPrimitive(epiPayer));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patCategoryId="",billingType="";
					Integer rateTypeId=0;
					EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
					if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
						rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
					}
					if(es.getPatientCategoryId()!=null && !es.getPatientCategoryId().equals("")){
						patCategoryId = es.getPatientCategoryId();
						MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
				        if(mpmi!=null && mpmi.getBillingType()!=null) {
				        	billingType = mpmi.getBillingType();
				        }
					}
					if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) { //13
						row.add(new JsonPrimitive("1"));
					}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
						row.add(new JsonPrimitive("0"));
					}else{
						row.add(new JsonPrimitive("1"));
					}
					data.add(row);
					//i--;
				}
			}
			
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("ipsuccess");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("ipsuccess");
		}
	}
	
	public ActionForward displayIPConsumables(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
		String orderId					=	request.getParameter("orderID");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		ArrayList<DrugsVo> listOfIDs	=	null;
		ArrayList list 					= 	new ArrayList();
		ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
		DrugsVo	drugsVO					=	null;

		try{
			if(orderId!=null && !orderId.equals("")){
				list 	= (ArrayList) session.createQuery("from  EpisodeServiceRenderedTbl e where e.orderId='"+orderId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId=1002 and e.deleteFlag='1'").list(); 	
				Iterator it						=	list.iterator();
				while(it.hasNext()) {
					String drugsId				=	null;
					bean						=	(EpisodeServiceRenderedTbl)it.next();
					if(bean!=null){
						int returnedQuant	=	0;
						if(bean.getPharmacyConfirmQuantity()!=null){
							returnedQuant	=	bean.getPharmacyConfirmQuantity();
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
								if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
									drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
									if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
										request.setAttribute("status","User is not Assigned a Store");
										return mapping.findForward("displayIPD");
									}
									int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
									listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
									if(listOfIDs!=null && listOfIDs.size()>0){
										DrugsVo ed	=	null;
										for(int i=0 ; i<listOfIDs.size() ; i++){
											ed	=	(DrugsVo)listOfIDs.get(i);
											if(ed.getQuantity()!=null && ed.getQuantity()>0){
												drugsVO	=	new DrugsVo();
												if(ed.getPlant()!=null && !ed.getPlant().equals("")){
													drugsVO.setPlant(ed.getPlant());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStorageLoc(ed.getStorageLoc());
													drugsVO.setStoreId(ed.getStorageLoc());
												}
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
													drugsVO.setMaterialNo(ed.getMaterialNo());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
													drugsVO.setBatchNo(ed.getBatchNo());
												}
												if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
													drugsVO.setExpDate(ed.getExpDate());
												}
												if(ed.getPrice()!=null && !ed.getPrice().equals("")){
													drugsVO.setPrice(ed.getPrice());
												}
												if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
													drugsVO.setVatPer(ed.getVatPer());
												}else{
													drugsVO.setVatPer("");
												}
												if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
													drugsVO.setQuantity(ed.getQuantity());
													if(pendingQuantity>=ed.getQuantity().intValue()){
														drugsVO.setConfirmQty(ed.getQuantity().intValue());
													}else{
														drugsVO.setConfirmQty(pendingQuantity);
													}
													pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
													drugsVO.setReasonForChange(bean.getReasonForChange());
												}
												if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
													String dateTime	=	sdfDate.format(bean.getGeneratedDate());
													drugsVO.setDate(dateTime);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												
												if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
													drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
												}
												if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
													drugsVO.setCompanyCode(ed.getCompanyCode());
												}					
												if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
													drugsVO.setMfgDate(ed.getMfgDate());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												if(ed.getCgstId()!=null && !ed.getCgstId().equals("")){
													drugsVO.setCgstId(ed.getCgstId());
												}
												if(ed.getSgstId()!=null && !ed.getSgstId().equals("")){
													drugsVO.setSgstId(ed.getSgstId());
												}
												if(ed.getIgstId()!=null && !ed.getIgstId().equals("")){
													drugsVO.setIgstId(ed.getIgstId());
												}
												if(ed.getCgstPer()!=null && !ed.getCgstPer().equals("")){
													drugsVO.setCgstPer(ed.getCgstPer());
												}else{
													drugsVO.setCgstPer(0.0);
												}
												if(ed.getSgstPer()!=null && !ed.getSgstPer().equals("")){
													drugsVO.setSgstPer(ed.getSgstPer());
												}else{
													drugsVO.setSgstPer(0.0);
												}
												if(ed.getIgstPer()!=null && !ed.getIgstPer().equals("")){
													drugsVO.setIgstPer(ed.getIgstPer());
												}else{
													drugsVO.setIgstPer(0.0);
												}
												drugsList.add(drugsVO);
												if(pendingQuantity<=0){
													break;
												}
											}	
											
										}//end of for loop
									}//end of list size if
									else{
										drugsVO	=	new DrugsVo();
										if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
											drugsVO.setServiceRenderId(bean.getServiceRenderedId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
											int confrmdQuant	=	bean.getConfirmedQty();
											if(bean.getPharmacyConfirmQuantity()!=null){														
												confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
											}
											drugsVO.setChangedQty(confrmdQuant);
										}
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
										}
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else{
												Dosage	=	"5";
											}
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
											}
										}
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
								}
							}
						}
					}
				}//end of while loop
			}else{
				return mapping.findForward("failure");
			}
			
		}
		catch(Exception e){
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayIPD");	
	}	
	//added by varshini
	public ActionForward displayForOutPatient(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		PatientPrescribeDrugsTbl bean	=	null;
		EpisodeServiceRenderedTbl epsbean	=	null;
		String patientId				=	request.getParameter("patientId");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		DrugsVo	drugsVO					=	null;
		ArrayList<DrugsVo> listOfIDs	=	null;
		ArrayList<DrugsVo> drugsList	=	new ArrayList<DrugsVo>();
		ArrayList payerList 			= 	new ArrayList();
		String payerName				=	"";
		String materialGrpSpID   = "";
		try{
			//add code for Payer Type
			payerList = dao.getEpiosdePayerPlanDetails(patientId, episodeId);
			
			Iterator itr= payerList.iterator();
			while(itr.hasNext()){
				EpisodePayerPlanTbl episodePayer = (EpisodePayerPlanTbl)itr.next();
				payerName= episodePayer.getMsCustomerSpTbl().getName2();
			}
			if(request.getParameter("materialGrpSPID")!=null && !request.getParameter("materialGrpSPID").equals("")){
				materialGrpSpID = request.getParameter("materialGrpSPID");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("") ){
				ArrayList arrayList 	=	util.tableDetailsList("PatientPrescribeDrugsTbl", "patientDetailsTbl.patientId",patientId,"orderId",request.getParameter("orderID"),"isDeleted","0" );
				Iterator it				=	arrayList.iterator();
				String age = "";
				while(it.hasNext()) {
					String drugsId	=	null;
					bean			=	(PatientPrescribeDrugsTbl)it.next();
					int issuedQty	=	0;
					if(bean.getChangeQuantity()!=null){
						issuedQty	=	bean.getChangeQuantity();
					}
					if(age!=null && age.equals("") && bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getDob()!=null){
						request.setAttribute("age", util.convertDatetoAge(new SimpleDateFormat("yyyy-MM-dd").format(bean.getPatientDetailsTbl().getDob())));
					}
					if(bean.getQuantity()>issuedQty){
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
							drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
						}
						int pendingQuantity			=	bean.getQuantity() - (issuedQty);        
						listOfIDs		=	util.getDrugsForOutPatient(drugsId);
						if(listOfIDs.size()>0){
							DrugsVo ed		=	null;
							for(int i=0 ; i<listOfIDs.size() ; i++){
								ed		=	(DrugsVo)listOfIDs.get(i);
								if(ed.getQuantity()!=null && ed.getQuantity()>0){
									drugsVO	=	new DrugsVo();
									if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
										drugsVO.setMaterialNo(ed.getMaterialNo());
									}
									if(ed.getPrice()!=null && !ed.getPrice().equals("")){
										drugsVO.setPrice(ed.getPrice());
									}
									if(ed.getUom()!=null && !ed.getUom().equals("")){
										drugsVO.setUom(ed.getUom());
									}
									if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
										drugsVO.setBatchNo(ed.getBatchNo());
									}
									if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
										
										drugsVO.setVatPer(ed.getVatPer());
									}else{
										drugsVO.setVatPer("");
									}
									if(ed.getPlant()!=null && !ed.getPlant().equals("")){
										drugsVO.setPlant(ed.getPlant());
									}
									if(ed.getLocation()!=null && !ed.getLocation().equals("")){
										drugsVO.setLocation(ed.getLocation());
									}
									if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
										drugsVO.setStorageLoc(ed.getStorageLoc());
									}
									if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//Stock
										drugsVO.setQuantity(ed.getQuantity());
										/*if(pendingQuantity>=ed.getQuantity().intValue()){
											drugsVO.setConfirmQty(ed.getQuantity().intValue());
										}else{*/
											drugsVO.setConfirmQty(pendingQuantity);
										//}
										pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();
									}
									if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
										drugsVO.setExpDate(ed.getExpDate());
									}
									if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
										drugsVO.setMfgDate(ed.getMfgDate());
									}
									
									if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
										drugsVO.setCompanyCode(ed.getCompanyCode());
									}					
									if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
										drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
									}
									
									if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
										String dateTime	=	sdf.format(bean.getGeneratedDate());
										drugsVO.setDate(dateTime);
									}
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
										drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
									}
									
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
										drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
									}
									if(bean.getDescription()!=null && !bean.getDescription().equals("")){
										drugsVO.setDescription(bean.getDescription());
									}
									if(bean.getChangeQuantity()!=null && !bean.getChangeQuantity().equals("")){//issued
										drugsVO.setChangedQty(bean.getChangeQuantity());
									}
									
									
									String Dosage	=	"";
									if(bean.getDosage()!=null){
										if(bean.getDosage().equals("OD")){
											Dosage	=	"1";
										}
										else if(bean.getDosage().equals("BD")){
											Dosage	=	"2";
										}
										else if(bean.getDosage().equals("TD")){
											Dosage	=	"3";
										}
										else if(bean.getDosage().equals("QD")){
											Dosage	=	"4";
										}
										else if(bean.getDosage().equals("ADVBYDOC")){
											Dosage	=	"";
										}
										else{
											Dosage	=	"5";
										}
										drugsVO.setDosage(bean.getDosage());
									}
									String concatDosageDetails	=	"0";
									String dosageDetails		=	"";
									if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
										concatDosageDetails	=	bean.getDosageQuantity();
									}
									if(!Dosage.equals("")){
										if(Dosage.equals("5")){
											dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
										}
										else{
											dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom();
										}
									}else {
										dosageDetails = " As advised by doctor "+concatDosageDetails+" Dose(s) for "+bean.getDuration()+" "+bean.getDurationUom();
									}
									
									if(dosageDetails!=null && !dosageDetails.equals("")){
										drugsVO.setDosageDetails(dosageDetails);
									}
									
									if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
										drugsVO.setQuantityOrdered(bean.getQuantity());
									}
									
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
										drugsVO.setRowColor(highRiskColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
										drugsVO.setRowColor(laslColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
										drugsVO.setRowColor(narcoticColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
										drugsVO.setRowColor(antiBioColor);
									}else{
										drugsVO.setRowColor("");
									}
									//for payerName
									drugsVO.setPayerName(payerName);
									drugsList.add(drugsVO);
									if(pendingQuantity<=0){
										break;
									}
								}else{ //no stock
									drugsVO	=	new DrugsVo();
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
										drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
									}
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
										drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
									}
									
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
										drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
									}
									if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
										drugsVO.setQuantityOrdered(bean.getQuantity());
										drugsVO.setConfirmQty(pendingQuantity);
										drugsVO.setChangedQty(issuedQty);
									}
									if(bean.getDescription()!=null && !bean.getDescription().equals("")){
										drugsVO.setDescription(bean.getDescription());
									}
									String s1 = new String("B0001");
									drugsVO.setBatchNo(s1);
									drugsVO.setPrice(String.valueOf("0.0"));
									
									String s2 = new String("1003");
									drugsVO.setStorageLoc(s2);
									String s3 = new String("31/12/2060");
									drugsVO.setExpDate(s3);
									drugsVO.setPayerName(payerName);
									String Dosage	=	"";
									if(bean.getDosage()!=null){
										if(bean.getDosage().equals("OD")){
											Dosage	=	"1";
										}
										else if(bean.getDosage().equals("BD")){
											Dosage	=	"2";
										}
										else if(bean.getDosage().equals("TD")){
											Dosage	=	"3";
										}
										else if(bean.getDosage().equals("QD")){
											Dosage	=	"4";
										}
										else if(bean.getDosage().equals("ADVBYDOC")){
											Dosage	=	"";
										}
										else{
											Dosage	=	"5";
										}
										drugsVO.setDosage(bean.getDosage());
									}
									String concatDosageDetails	=	"0";
									String dosageDetails		=	"";
									if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
										concatDosageDetails	=	bean.getDosageQuantity();
									}
									if(!Dosage.equals("")){
										if(Dosage.equals("5")){
											dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
										}
										else{
											dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom();
										}
									}else {
										dosageDetails = " As advised by doctor "+concatDosageDetails+" Dose(s) for "+bean.getDuration()+" "+bean.getDurationUom();
									}
									
									if(dosageDetails!=null && !dosageDetails.equals("")){
										drugsVO.setDosageDetails(dosageDetails);
									}
									if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
										drugsVO.setRowColor(highRiskColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
										drugsVO.setRowColor(laslColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
										drugsVO.setRowColor(narcoticColor);
									}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
										drugsVO.setRowColor(antiBioColor);
									}else{
										drugsVO.setRowColor("");
									}
									drugsList.add(drugsVO);
								}
								
								
							}//end of for loop
						
						
					}else{
						drugsVO	=	new DrugsVo();
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
							drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						}
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
							drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
							drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							drugsVO.setQuantityOrdered(bean.getQuantity());
							drugsVO.setConfirmQty(pendingQuantity);
							drugsVO.setChangedQty(issuedQty);
						}
						if(bean.getDescription()!=null && !bean.getDescription().equals("")){
							drugsVO.setDescription(bean.getDescription());
						}
						String s1 = new String("B0001");
						drugsVO.setBatchNo(s1);
						drugsVO.setPrice(String.valueOf("0.0"));
						
						String s2 = new String("1003");
						drugsVO.setStorageLoc(s2);
						String s3 = new String("31/12/2060");
						drugsVO.setExpDate(s3);
						drugsVO.setPayerName(payerName);
						
						String Dosage	=	"";
						if(bean.getDosage()!=null){
							if(bean.getDosage().equals("OD")){
								Dosage	=	"1";
							}
							else if(bean.getDosage().equals("BD")){
								Dosage	=	"2";
							}
							else if(bean.getDosage().equals("TD")){
								Dosage	=	"3";
							}
							else if(bean.getDosage().equals("QD")){
								Dosage	=	"4";
							}
							else if(bean.getDosage().equals("ADVBYDOC")){
								Dosage	=	"";
							}
							else{
								Dosage	=	"5";
							}
							drugsVO.setDosage(bean.getDosage());
						}
						String concatDosageDetails	=	"0";
						String dosageDetails		=	"";
						if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
							concatDosageDetails	=	bean.getDosageQuantity();
						}
						if(!Dosage.equals("")){
							if(Dosage.equals("5")){
								dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
							}
							else{
								dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getDuration()+" "+bean.getDurationUom();
							}
						}else {
							dosageDetails = " As advised by doctor "+concatDosageDetails+" Dose(s) for "+bean.getDuration()+" "+bean.getDurationUom();
						}
						
						if(dosageDetails!=null && !dosageDetails.equals("")){
							drugsVO.setDosageDetails(dosageDetails);
						}
						
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
							drugsVO.setRowColor(highRiskColor);
						}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
							drugsVO.setRowColor(laslColor);
						}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
							drugsVO.setRowColor(narcoticColor);
						}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
							drugsVO.setRowColor(antiBioColor);
						}else{
							drugsVO.setRowColor("");
						}
						drugsList.add(drugsVO);
					}
						
				}//end of while loop
			  }
				if(materialGrpSpID.equals("166")) {

					ArrayList arrayList1 	=	util.tableDetailsList("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId",patientId,"orderId",request.getParameter("orderID"),"","" );
					Iterator it1				=	arrayList1.iterator();
					String age1 = "";
					while(it1.hasNext()) {
						String drugsId	=	null;
						epsbean			=	(EpisodeServiceRenderedTbl)it1.next();
						int issuedQty	=	0;
						if(epsbean.getChangeQuantity()!=null){
							issuedQty	=	Integer.parseInt(epsbean.getChangeQuantity());
						}
						if(age1!=null && age1.equals("") && epsbean.getPatientDetailsTbl()!=null && epsbean.getPatientDetailsTbl().getDob()!=null){
							request.setAttribute("age", util.convertDatetoAge(new SimpleDateFormat("yyyy-MM-dd").format(epsbean.getPatientDetailsTbl().getDob())));
						}
						if(epsbean.getQuantity()>issuedQty){
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
								drugsId	= epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
							}
							int pendingQuantity			=	epsbean.getQuantity() - (issuedQty);        
							listOfIDs		=	util.getDrugsForOutPatient(drugsId);
							if(listOfIDs.size()>0){
								DrugsVo ed		=	null;
								for(int i=0 ; i<listOfIDs.size() ; i++){
									ed		=	(DrugsVo)listOfIDs.get(i);
									if(ed.getQuantity()!=null && ed.getQuantity()>0){
										drugsVO	=	new DrugsVo();
										if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
											drugsVO.setMaterialNo(ed.getMaterialNo());
										}
										if(ed.getPrice()!=null && !ed.getPrice().equals("")){
											drugsVO.setPrice(ed.getPrice());
										}
										if(ed.getUom()!=null && !ed.getUom().equals("")){
											drugsVO.setUom(ed.getUom());
										}
										if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
											drugsVO.setBatchNo(ed.getBatchNo());
										}
										if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
											
											drugsVO.setVatPer(ed.getVatPer());
										}else{
											drugsVO.setVatPer("");
										}
										if(ed.getPlant()!=null && !ed.getPlant().equals("")){
											drugsVO.setPlant(ed.getPlant());
										}
										if(ed.getLocation()!=null && !ed.getLocation().equals("")){
											drugsVO.setLocation(ed.getLocation());
										}
										if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
											drugsVO.setStorageLoc(ed.getStorageLoc());
										}
										if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//Stock
											drugsVO.setQuantity(ed.getQuantity());
											if(pendingQuantity>=ed.getQuantity().intValue()){
												drugsVO.setConfirmQty(ed.getQuantity().intValue());
											}else{
												drugsVO.setConfirmQty(pendingQuantity);
											}
											pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();
										}
										if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
											drugsVO.setExpDate(ed.getExpDate());
										}
										if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
											drugsVO.setMfgDate(ed.getMfgDate());
										}
										
										if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
											drugsVO.setCompanyCode(ed.getCompanyCode());
										}					
										if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
											drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
										}
										
										if(epsbean.getGeneratedDate()!=null && !epsbean.getGeneratedDate().equals("")){
											String dateTime	=	sdf.format(epsbean.getGeneratedDate());
											drugsVO.setDate(dateTime);
										}
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
											drugsVO.setMaterialName(epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										/*if(epsbean.getDescription()!=null && !epsbean.getDescription().equals("")){
											drugsVO.setDescription(epsbean.getDescription());
										}*/
										if(epsbean.getChangeQuantity()!=null && !epsbean.getChangeQuantity().equals("")){//issued
											drugsVO.setChangedQty(Integer.parseInt(epsbean.getChangeQuantity()));
										}
										if(epsbean.getRemarks()!=null && !epsbean.getRemarks().equals("")){
											drugsVO.setDescription(epsbean.getRemarks());
										}
										
										String Dosage	=	"";
										if(epsbean.getDosage()!=null){
											if(epsbean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(epsbean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(epsbean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(epsbean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else if(epsbean.getDosage().equals("ADVBYDOC")){
												Dosage	=	"";
											}
											else{
												Dosage	=	"5";
											}
											drugsVO.setDosage(epsbean.getDosage());
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(epsbean.getDosageQuantity()!=null && !epsbean.getDosageQuantity().equals("")){
											concatDosageDetails	=	epsbean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom()+" - "+epsbean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom();
											}
										}
										
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										
										if(epsbean.getQuantity()!=null && !epsbean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(epsbean.getQuantity());
										}
										
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										//for payerName
										drugsVO.setPayerName(payerName);
										drugsList.add(drugsVO);
										if(pendingQuantity<=0){
											break;
										}
									}else{ //no stock
										drugsVO	=	new DrugsVo();
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
										if(epsbean.getQuantity()!=null && !epsbean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(epsbean.getQuantity());
											drugsVO.setConfirmQty(pendingQuantity);
											drugsVO.setChangedQty(issuedQty);
										}
										if(epsbean.getRemarks()!=null && !epsbean.getRemarks().equals("")){
											drugsVO.setDescription(epsbean.getRemarks());
										}
										String s1 = new String("B0001");
										drugsVO.setBatchNo(s1);
										drugsVO.setPrice(String.valueOf("0.0"));
										
										String s2 = new String("1003");
										drugsVO.setStorageLoc(s2);
										String s3 = new String("31/12/2060");
										drugsVO.setExpDate(s3);
										drugsVO.setPayerName(payerName);
										String Dosage	=	"";
										if(epsbean.getDosage()!=null){
											if(epsbean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(epsbean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(epsbean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(epsbean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else if(epsbean.getDosage().equals("ADVBYDOC")){
												Dosage	=	"";
											}
											else{
												Dosage	=	"5";
											}
											drugsVO.setDosage(epsbean.getDosage());
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(epsbean.getDosageQuantity()!=null && !epsbean.getDosageQuantity().equals("")){
											concatDosageDetails	=	epsbean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom()+" - "+epsbean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom();
											}
										}
										
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
									
									
								}//end of for loop
							
							
						}else{
							drugsVO	=	new DrugsVo();
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
								drugsVO.setMaterialNo(epsbean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							}
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
								drugsVO.setMaterialName(epsbean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
								drugsVO.setGenericName(epsbean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
							}
							if(epsbean.getQuantity()!=null && !epsbean.getQuantity().equals("")){
								drugsVO.setQuantityOrdered(epsbean.getQuantity());
								drugsVO.setConfirmQty(pendingQuantity);
								drugsVO.setChangedQty(issuedQty);
							}
							
							String s1 = new String("B0001");
							drugsVO.setBatchNo(s1);
							drugsVO.setPrice(String.valueOf("0.0"));
							
							String s2 = new String("1003");
							drugsVO.setStorageLoc(s2);
							String s3 = new String("31/12/2060");
							drugsVO.setExpDate(s3);
							drugsVO.setPayerName(payerName);
							if(epsbean.getRemarks()!=null && !epsbean.getRemarks().equals("")){
								drugsVO.setDescription(epsbean.getRemarks());
							}
							String Dosage	=	"";
							if(epsbean.getDosage()!=null){
								if(epsbean.getDosage().equals("OD")){
									Dosage	=	"1";
								}
								else if(epsbean.getDosage().equals("BD")){
									Dosage	=	"2";
								}
								else if(epsbean.getDosage().equals("TD")){
									Dosage	=	"3";
								}
								else if(epsbean.getDosage().equals("QD")){
									Dosage	=	"4";
								}
								else if(epsbean.getDosage().equals("ADVBYDOC")){
									Dosage	=	"";
								}
								else{
									Dosage	=	"5";
								}
								drugsVO.setDosage(epsbean.getDosage());
							}
							String concatDosageDetails	=	"0";
							String dosageDetails		=	"";
							if(epsbean.getDosageQuantity()!=null && !epsbean.getDosageQuantity().equals("")){
								concatDosageDetails	=	epsbean.getDosageQuantity();
							}
							if(!Dosage.equals("")){
								if(Dosage.equals("5")){
									dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom()+" - "+epsbean.getDosage();
								}
								else{
									dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+epsbean.getPharmacyDuration()+" "+epsbean.getDurationUom();
								}
							}
							
							if(dosageDetails!=null && !dosageDetails.equals("")){
								drugsVO.setDosageDetails(dosageDetails);
							}
							if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
								drugsVO.setRowColor(highRiskColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
								drugsVO.setRowColor(laslColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && epsbean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
								drugsVO.setRowColor(narcoticColor);
							}else if(epsbean.getMsMatServiceHeaderSpTbl()!=null && epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !epsbean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
								drugsVO.setRowColor(antiBioColor);
							}else{
								drugsVO.setRowColor("");
							}
							drugsList.add(drugsVO);
						}
							
					}//end of while loop
				}
				
				}
			}else{
				return mapping.findForward("failure");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		request.setAttribute("patientStatus", request.getParameter("patientStatus"));
		request.setAttribute("remarks", request.getParameter("remarks"));
		request.setAttribute("doctorId", request.getParameter("doctorId"));
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayForOutPatient");
	}
	//varshini 
	public ActionForward displayExternalIPD(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
		String orderId					=	request.getParameter("orderID");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		ArrayList<DrugsVo> listOfIDs	=	null;
		ArrayList list 					= 	new ArrayList();
		ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
		DrugsVo	drugsVO					=	null;
		try{
			if(orderId!=null && !orderId.equals("")){
				list 	= (ArrayList) session.createQuery("from  EpisodeServiceRenderedTbl e where e.orderId='"+orderId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag='1' and e.confirmedQty<=e.quantity").list(); 	
				
				Iterator it						=	list.iterator();
				while(it.hasNext()) {
					String drugsId				=	null;
					bean						=	(EpisodeServiceRenderedTbl)it.next();
					if(bean!=null){
						int returnedQuant	=	0;
						if(bean.getPharmacyConfirmQuantity()!=null){
							returnedQuant	=	bean.getPharmacyConfirmQuantity();
						}
						Integer issuedQty=0;
						if(bean.getChangeQuantity()!=null){
							issuedQty	=	Integer.parseInt(bean.getChangeQuantity());
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
								if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
									drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
								/*	if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
										request.setAttribute("status","User is not Assigned a Store");
										return mapping.findForward("displayIPD");
									}*/
									int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
									//listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
									listOfIDs		=	util.getDrugsForOutPatient(drugsId);
									if(listOfIDs.size()>0){
										DrugsVo ed	=	null;
										for(int i=0 ; i<listOfIDs.size() ; i++){
											ed	=	(DrugsVo)listOfIDs.get(i);
											if(ed.getQuantity()!=null && ed.getQuantity()>0){
												drugsVO	=	new DrugsVo();
												if(ed.getPlant()!=null && !ed.getPlant().equals("")){
													drugsVO.setPlant(ed.getPlant());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStorageLoc(ed.getStorageLoc());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStoreId(ed.getStorageLoc());
												}
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
													drugsVO.setMaterialNo(ed.getMaterialNo());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
													drugsVO.setBatchNo(ed.getBatchNo());
												}
												if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
													drugsVO.setExpDate(ed.getExpDate());
												}
												if(ed.getPrice()!=null && !ed.getPrice().equals("")){
													drugsVO.setPrice(ed.getPrice());
												}
												if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
													drugsVO.setVatPer(ed.getVatPer());
												}else{
													drugsVO.setVatPer("");
												}
												if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
													drugsVO.setQuantity(ed.getQuantity());
													/*if(pendingQuantity>=ed.getQuantity().intValue()){
														drugsVO.setConfirmQty(ed.getQuantity().intValue());
													}else{*/
														drugsVO.setConfirmQty(pendingQuantity);
												//	}
													pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
													drugsVO.setReasonForChange(bean.getReasonForChange());
												}
												if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
													String dateTime	=	sdfDate.format(bean.getGeneratedDate());
													drugsVO.setDate(dateTime);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												
												if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
													drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
												}
												if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
													drugsVO.setCompanyCode(ed.getCompanyCode());
												}					
												if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
													drugsVO.setMfgDate(ed.getMfgDate());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												if(ed.getCgstId()!=null && !ed.getCgstId().equals("")){
													drugsVO.setCgstId(ed.getCgstId());
												}
												if(ed.getSgstId()!=null && !ed.getSgstId().equals("")){
													drugsVO.setSgstId(ed.getSgstId());
												}
												if(ed.getIgstId()!=null && !ed.getIgstId().equals("")){
													drugsVO.setIgstId(ed.getIgstId());
												}
												if(ed.getCgstPer()!=null && !ed.getCgstPer().equals("")){
													drugsVO.setCgstPer(ed.getCgstPer());
												}else{
													drugsVO.setCgstPer(0.0);
												}
												if(ed.getSgstPer()!=null && !ed.getSgstPer().equals("")){
													drugsVO.setSgstPer(ed.getSgstPer());
												}else{
													drugsVO.setSgstPer(0.0);
												}
												if(ed.getIgstPer()!=null && !ed.getIgstPer().equals("")){
													drugsVO.setIgstPer(ed.getIgstPer());
												}else{
													drugsVO.setIgstPer(0.0);
												}
												drugsList.add(drugsVO);
												if(pendingQuantity<=0){
													break;
												}
											}else{//no stock
												drugsVO	=	new DrugsVo();
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
													drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
											
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
													drugsVO.setQuantityOrdered(bean.getQuantity());
													drugsVO.setConfirmQty(pendingQuantity);
												    drugsVO.setChangedQty(issuedQty);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String s1 = new String("B0001");
												drugsVO.setBatchNo(s1);
												drugsVO.setPrice(String.valueOf("0.0"));
												
												String s2 = new String("1003");
												drugsVO.setStorageLoc(s2);
												String s3 = new String("31/12/2060");
												drugsVO.setExpDate(s3);
												
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												drugsList.add(drugsVO);
											}	
											
										}//end of for loop
				
									}//end of list size if
									else{ //without grn 
										drugsVO	=	new DrugsVo();
										if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
											drugsVO.setServiceRenderId(bean.getServiceRenderedId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
									
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
											drugsVO.setConfirmQty(pendingQuantity);
										    drugsVO.setChangedQty(issuedQty);
										}
										
										String s1 = new String("B0001");
										drugsVO.setBatchNo(s1);
										drugsVO.setPrice(String.valueOf("0.0"));
										
										String s2 = new String("1003");
										drugsVO.setStorageLoc(s2);
										String s3 = new String("31/12/2060");
										drugsVO.setExpDate(s3);
										
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else{
												Dosage	=	"5";
											}
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
											}
										}
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
								}
							}
						}
					}
				}//end of while loop
			}else{
				return mapping.findForward("failure");
			}
			
		}
		catch(Exception e){
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayExternalIPD");	
	}
	//added by varshini
	public ActionForward displayExternalEmg(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
		String orderId					=	request.getParameter("orderID");
		String episodeId				=	request.getParameter("episodeId");
		SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		ArrayList<DrugsVo> listOfIDs	=	null;
		
		ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
		DrugsVo	drugsVO					=	null;
		try{
			if(orderId!=null && !orderId.equals("")){
				ArrayList arrayList 			=	util.tableDetailsList("EpisodeServiceRenderedTbl", "orderId", orderId, "episodeDetailsTbl.episodeId", episodeId, "msMatServiceHeaderSpTbl.mtposMara", "NORM");
				Iterator it						=	arrayList.iterator();
				while(it.hasNext()) {
					String drugsId				=	null;
					bean						=	(EpisodeServiceRenderedTbl)it.next();
					if(bean!=null){
						int returnedQuant	=	0;
						if(bean.getPharmacyConfirmQuantity()!=null){
							returnedQuant	=	bean.getPharmacyConfirmQuantity();
						}
						Integer issuedQty=0;
						if(bean.getChangeQuantity()!=null){
							issuedQty	=	Integer.parseInt(bean.getChangeQuantity());
						}
						if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
							if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
								if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
									drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
									/*if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
										request.setAttribute("status","User is not Assigned a Store");
										return mapping.findForward("displayEMG");
									}*/
									int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
									
									//listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
									listOfIDs		=	util.getDrugsForOutPatient(drugsId);
									if(listOfIDs.size()>0){
										boolean isStock	=	false;
										DrugsVo ed	=	null;
										for(int i=listOfIDs.size()-1; i>=0;i--) {
											ed	=	(DrugsVo)listOfIDs.get(i);
											if(ed.getQuantity()!=null && ed.getQuantity()>0){
												isStock	=	true;
												drugsVO	=	new DrugsVo();
												if(ed.getPlant()!=null && !ed.getPlant().equals("")){
													drugsVO.setPlant(ed.getPlant());
												}
												if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
													drugsVO.setStorageLoc(ed.getStorageLoc());
												}
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
													drugsVO.setMaterialNo(ed.getMaterialNo());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
													drugsVO.setBatchNo(ed.getBatchNo());
												}
												if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
													drugsVO.setExpDate(ed.getExpDate());
												}
												if(ed.getPrice()!=null && !ed.getPrice().equals("")){
													drugsVO.setPrice(ed.getPrice());
												}
												if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
													String vatString	=	util.getIDFromDesc("vatCode", "vatDesc", "MasterVatTbl", ed.getVatPer());
													if(vatString!=null && !vatString.equals("")){
														drugsVO.setVatPer(vatString);
													}else{
														drugsVO.setVatPer("");
													}
												}
												if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
													drugsVO.setQuantity(ed.getQuantity());
													/*if(pendingQuantity>=ed.getQuantity().intValue()){
														drugsVO.setConfirmQty(ed.getQuantity().intValue());
													}else{*/
														drugsVO.setConfirmQty(pendingQuantity);
												//	}
													pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
													drugsVO.setReasonForChange(bean.getReasonForChange());
												}
												if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
													String dateTime	=	sdfDate.format(bean.getGeneratedDate());
													drugsVO.setDate(dateTime);
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												
												if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
													drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
												}
												if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
													drugsVO.setCompanyCode(ed.getCompanyCode());
												}					
												if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
													drugsVO.setMfgDate(ed.getMfgDate());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												drugsList.add(drugsVO);
												if(pendingQuantity<=0){
													break;
												}
											}	
											
										}//end of for loop
										if(!isStock){//there is no stock
											drugsVO	=	new DrugsVo();
											if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
												drugsVO.setServiceRenderId(bean.getServiceRenderedId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
												drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
												drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
											}
										
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
												drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
											}
											/*if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
												int confrmdQuant	=	bean.getConfirmedQty();
												if(bean.getPharmacyConfirmQuantity()!=null){														
													confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
												}
												drugsVO.setChangedQty(confrmdQuant);
											}*/
											if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
												drugsVO.setQuantityOrdered(bean.getQuantity());
												drugsVO.setConfirmQty(pendingQuantity);
											    drugsVO.setChangedQty(issuedQty);
											}
											String s1 = new String("B0001");
											drugsVO.setBatchNo(s1);
											drugsVO.setPrice(String.valueOf("0.0"));
											
											String s2 = new String("1003");
											drugsVO.setStorageLoc(s2);
											String s3 = new String("31/12/2060");
											drugsVO.setExpDate(s3);
											if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
												drugsVO.setDescription(bean.getRemarks());
											}
											if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
												drugsVO.setQuantityOrdered(bean.getQuantity());
											}
											if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
												drugsVO.setDescription(bean.getRemarks());
											}
											String Dosage	=	"";
											if(bean.getDosage()!=null){
												if(bean.getDosage().equals("OD")){
													Dosage	=	"1";
												}
												else if(bean.getDosage().equals("BD")){
													Dosage	=	"2";
												}
												else if(bean.getDosage().equals("TD")){
													Dosage	=	"3";
												}
												else if(bean.getDosage().equals("QD")){
													Dosage	=	"4";
												}
												else{
													Dosage	=	"5";
												}
											}
											String concatDosageDetails	=	"0";
											String dosageDetails		=	"";
											if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
												concatDosageDetails	=	bean.getDosageQuantity();
											}
											if(!Dosage.equals("")){
												if(Dosage.equals("5")){
													dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
												}
												else{
													dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
												}
											}
											if(dosageDetails!=null && !dosageDetails.equals("")){
												drugsVO.setDosageDetails(dosageDetails);
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
												drugsVO.setRowColor(highRiskColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
												drugsVO.setRowColor(laslColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
												drugsVO.setRowColor(narcoticColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
												drugsVO.setRowColor(antiBioColor);
											}else{
												drugsVO.setRowColor("");
											}
											drugsList.add(drugsVO);
										}//end of stock condition
									}//end of list size if
									else{ //without grn only drug creation scenario
										drugsVO	=	new DrugsVo();
										if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
											drugsVO.setServiceRenderId(bean.getServiceRenderedId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
											drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
											drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										}
										
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
											drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
										}
									/*	if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
											int confrmdQuant	=	bean.getConfirmedQty();
											if(bean.getPharmacyConfirmQuantity()!=null){														
												confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
											}
											drugsVO.setChangedQty(confrmdQuant);
										}
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
										}*/
										if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
											drugsVO.setQuantityOrdered(bean.getQuantity());
											drugsVO.setConfirmQty(pendingQuantity);
										    drugsVO.setChangedQty(issuedQty);
										}
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String s1 = new String("B0001");
										drugsVO.setBatchNo(s1);
										drugsVO.setPrice(String.valueOf("0.0"));
										
										String s2 = new String("1003");
										drugsVO.setStorageLoc(s2);
										String s3 = new String("31/12/2060");
										drugsVO.setExpDate(s3);
										if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
											drugsVO.setDescription(bean.getRemarks());
										}
										String Dosage	=	"";
										if(bean.getDosage()!=null){
											if(bean.getDosage().equals("OD")){
												Dosage	=	"1";
											}
											else if(bean.getDosage().equals("BD")){
												Dosage	=	"2";
											}
											else if(bean.getDosage().equals("TD")){
												Dosage	=	"3";
											}
											else if(bean.getDosage().equals("QD")){
												Dosage	=	"4";
											}
											else{
												Dosage	=	"5";
											}
										}
										String concatDosageDetails	=	"0";
										String dosageDetails		=	"";
										if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
											concatDosageDetails	=	bean.getDosageQuantity();
										}
										if(!Dosage.equals("")){
											if(Dosage.equals("5")){
												dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
											}
											else{
												dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
											}
										}
										if(dosageDetails!=null && !dosageDetails.equals("")){
											drugsVO.setDosageDetails(dosageDetails);
										}
										if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
											drugsVO.setRowColor(highRiskColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
											drugsVO.setRowColor(laslColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
											drugsVO.setRowColor(narcoticColor);
										}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
											drugsVO.setRowColor(antiBioColor);
										}else{
											drugsVO.setRowColor("");
										}
										drugsList.add(drugsVO);
									}
								}
							}
						}
					}
				}//end of while loop
			}else{
				return mapping.findForward("failure");
			}
			
		}
		catch(Exception e){
			log.error(e);
		}
		request.setAttribute("formBeanDetails", drugsList);
		return mapping.findForward("displayExternalEmg");	
	}
	//added by varshini
		public ArrayList<EpisodeServiceRenderedTbl> getMedicationList(String episodeId,String patientId,String orderId){
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			ArrayList<EpisodeServiceRenderedTbl> list = new ArrayList<EpisodeServiceRenderedTbl>();
			try{
				session.beginTransaction();
				
				String query ="from  EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"'and e.patientDetailsTbl.patientId='"+patientId+"' and orderId='"+orderId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId=166  or e.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsId=8)";				
				list = (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(query).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public ArrayList<PatientPrescribeDrugsTbl> getOPMedicationList(String episodeId,String patientId,String orderId){
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			ArrayList<PatientPrescribeDrugsTbl> list = new ArrayList<PatientPrescribeDrugsTbl>();
			try{
				session.beginTransaction();
				
				String query ="from  PatientPrescribeDrugsTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"'and e.patientDetailsTbl.patientId='"+patientId+"' and orderId='"+orderId+"' and e.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId=166  or e.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsId=8)";				
				list = (ArrayList<PatientPrescribeDrugsTbl>)session.createQuery(query).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public static String findFilePathWithDetails(String directoryPath , String PatientID) {
		        File directory = new File(directoryPath);
		        File[] files = directory.listFiles();
		        if (files != null) {
		            for (File file : files) {
		                if (file.isDirectory()) {
		                    String result = findFilePathWithDetails(file.getAbsolutePath(), PatientID);
		                    if (result != null) {
		                        return result;
		                    }
		                } else {
		                	   if (file.getName().substring(4).contains("Pharmacy"+PatientID +".pdf")) {
		                           return file.getAbsolutePath();
		                       }
		                }
		            }
		        }
		        return null;
		    }
		  public static void deletePDF(String filePath) {
		        File file = new File(filePath);
		        if (file.exists()) {
		            if (file.delete()) {
		                System.out.println("Deleted the file: " + filePath);
		            } else {
		                System.out.println("Failed to delete the file: " + filePath);
		            }
		        } else {
		            System.out.println("File does not exist: " + filePath);
		        }
		    }
		public ActionForward printforPharInvestigtion(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{

			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;
			HttpSession userSession = request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			ArrayList<EpisodeServiceRenderedTbl> medicationList= new ArrayList<EpisodeServiceRenderedTbl>();
			ArrayList<PatientPrescribeDrugsTbl> opMedicationList= new ArrayList<PatientPrescribeDrugsTbl>();
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			SimpleDateFormat sdfH	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
			String patientId		=	request.getParameter("patientId");
			String episodeId		=	request.getParameter("episodeId");
			String orderId		=	request.getParameter("orderId");
			String generatedDate		=	request.getParameter("generatedDate");
			
			medicationList  = getMedicationList(episodeId,patientId,orderId);
			opMedicationList = getOPMedicationList(episodeId,patientId,orderId);
			try{
			String patientName = "";
			
			String age = "";			
			String doctorName = "";
			String AgeOrGender="";
			String location ="";
			String bedName  ="";
			String orderedDate ="";
			Date Date		 			=	new Date(serverTime);
			orderedDate= sdfH.format(Date);
			String DrugName2="";
			
			//ArrayList<EpisodeServiceRenderedTbl> consumableList = new ArrayList<EpisodeServiceRenderedTbl>();
		
			ArrayList<EpisodeServiceRenderedTbl> serviceList1 = new ArrayList<EpisodeServiceRenderedTbl>();
			if(medicationList!=null &&  medicationList.size()>0){
				for (EpisodeServiceRenderedTbl object : medicationList) {
				
					if (object.getMsMatServiceHeaderSpTbl()!=null &&  object.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && object.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId()==8){
						serviceList1.add(object);
					}
					BookBedTbl bed 	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patientId,"episodeDetailsTbl.episodeId",episodeId);
					if(bed!=null){
					if(bed.getMasterBedTbl()!=null &&bed.getMasterBedTbl().getNursingCategoryTbl()!=null &&bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
					location=bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
					bedName		=	bed.getMasterBedTbl().getBedName();
					}
					}
					if(patientId!=null){
						patientName = util.getPatientFullName(object.getPatientDetailsTbl());
						if(object.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAgeNew(sdf.format(object.getPatientDetailsTbl().getDob()));
						}
						if(object.getPatientDetailsTbl().getCorrHsno()!=null && object.getPatientDetailsTbl().getCorrStreet()!=null && object.getPatientDetailsTbl().getCorrCity()!=null){
						}
						}
					if(object.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
						
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							doctorName = object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getQualification()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelHsno()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelCity()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelPincode()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelPhone()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmail()!=null){
						}
					}
					
				}
				
			}
			ArrayList<PatientPrescribeDrugsTbl> pharmacyList = new ArrayList<PatientPrescribeDrugsTbl>();
			if(opMedicationList!=null &&  opMedicationList.size()>0){
				for (PatientPrescribeDrugsTbl object : opMedicationList) {
				
					if (object.getMsMatServiceHeaderSpTbl()!=null &&  object.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && object.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId()==8){
						pharmacyList.add(object);
					}
					
					if(patientId!=null){
						patientName = util.getPatientFullName(object.getPatientDetailsTbl());
						if(object.getPatientDetailsTbl().getDob()!=null){
						age = util.convertDatetoAgeNew(sdf.format(object.getPatientDetailsTbl().getDob()));
						}
						if(object.getPatientDetailsTbl().getCorrHsno()!=null && object.getPatientDetailsTbl().getCorrStreet()!=null && object.getPatientDetailsTbl().getCorrCity()!=null){
						}
						}
					if(object.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
						
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							doctorName = object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
							doctorName = doctorName+" "+object.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getQualification()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelHsno()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelCity()!=null && object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelPincode()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getRelPhone()!=null){
						}
						if(object.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmail()!=null){
						}
					}
					
				}
				
			}
			String userName = "";
			String date="";
			String time="";
			if(user!=null && user.getEmpDetailsTbl()!=null){
				userName = user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			//mpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			String gender="";
			gender=UtilityDAO.getInstance().getGenderOPPharmacy(patientId);
			AgeOrGender=age;
			String category="";
			category = util.getPatientPayerType(patientId, episodeId);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String directoryPath = request.getRealPath("/") + "/Prints"; 
			String existingFilePath = findFilePathWithDetails(directoryPath,patientId);
	        if (existingFilePath != null) {
	            deletePDF(existingFilePath); // Delete the existing PDF file
	        }
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+random4Digits+"Pharmacy"+patientId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			String subHeader	=	"REQUISITION SLIP";
			float[] widths1={0.24f,0.04f,0.35f,0.24f,0.04f,0.35f};
			PdfPCell  a11 = new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a12 = new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a13 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  a14 = new PdfPCell(new Paragraph("Patient Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a15 = new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  a16 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			a11.disableBorderSide(Rectangle.BOX);
			a12.disableBorderSide(Rectangle.BOX);
			a13.disableBorderSide(Rectangle.BOX);
			a14.disableBorderSide(Rectangle.BOX);
			a15.disableBorderSide(Rectangle.BOX);
			a16.disableBorderSide(Rectangle.BOX);
						
			PdfPCell  b11 = new PdfPCell(new Paragraph("Age/sex" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b12 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b13 = new PdfPCell(new Paragraph(""+AgeOrGender+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  b14 = new PdfPCell(new Paragraph("Episode Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b15 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b16 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b12.disableBorderSide(Rectangle.BOX);
			b13.disableBorderSide(Rectangle.BOX);
			b14.disableBorderSide(Rectangle.BOX);
			b15.disableBorderSide(Rectangle.BOX);
			b16.disableBorderSide(Rectangle.BOX);
			
			PdfPCell  c11 = new PdfPCell(new Paragraph("Ordered Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c12 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c13 = new PdfPCell(new Paragraph(""+orderedDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  c14 = new PdfPCell(new Paragraph("Doctor Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c15 = new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c16 = new PdfPCell(new Paragraph(""+doctorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			c15.disableBorderSide(Rectangle.BOX);
			c16.disableBorderSide(Rectangle.BOX);
						
			
			PdfPCell  d14 = new PdfPCell(new Paragraph("Ward/Bed" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d15 = new PdfPCell(new Paragraph(":" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d16 = new PdfPCell(new Paragraph(location+"/"+bedName,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			PdfPCell  d17 = new PdfPCell(new Paragraph("Category" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d18 = new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  d19 = new PdfPCell(new Paragraph(""+category,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
			
			d14.disableBorderSide(Rectangle.BOX);
			d15.disableBorderSide(Rectangle.BOX);
			d16.disableBorderSide(Rectangle.BOX);
			d17.disableBorderSide(Rectangle.BOX);
			d18.disableBorderSide(Rectangle.BOX);
			d19.disableBorderSide(Rectangle.BOX);
			
			
			
			 PdfPTable   htable = null;
			 float[] hwidths={1f};
			 PdfPTable table1 = null;
			 htable = new PdfPTable(hwidths);
			 htable.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			 htable.getDefaultCell().setBorderWidth(0f);
			 htable.setWidthPercentage(100);
			 table1 = new PdfPTable(widths1);
			 table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			 table1.setWidthPercentage(100);
			 
			 PdfPTable   htable2 = null;
			 htable2 = new PdfPTable(hwidths);
			 htable2.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			 htable2.getDefaultCell().setBorderWidth(0f);
			 htable2.setWidthPercentage(100);
			 	

			Paragraph hdrnew			=	new Paragraph(subHeader,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			hdrnew.setAlignment(Paragraph.ALIGN_CENTER);
			PdfPCell p81	=	new PdfPCell(hdrnew);
			p81.disableBorderSide(Rectangle.LEFT);
			p81.disableBorderSide(Rectangle.RIGHT);
			p81.disableBorderSide(Rectangle.TOP);
			p81.setHorizontalAlignment(Rectangle.ALIGN_CENTER);
			htable.addCell(p81);
			
			
			table1.addCell(a11);
			table1.addCell(a12);
			table1.addCell(a13);
			table1.addCell(a14);
			table1.addCell(a15);
			table1.addCell(a16);
		
			table1.addCell(b11);
			table1.addCell(b12);
			table1.addCell(b13);
			table1.addCell(b14);
			table1.addCell(b15);
			table1.addCell(b16);
			
			table1.addCell(c11);
			table1.addCell(c12);
			table1.addCell(c13);
			table1.addCell(c14);
			table1.addCell(c15);
			table1.addCell(c16);
			
			
			table1.addCell(d14);
			table1.addCell(d15);
			table1.addCell(d16);
			table1.addCell(d17);
			table1.addCell(d18);
			table1.addCell(d19);

			PdfPCell p1	=	new PdfPCell(table1);
			p1.setPadding(0);
			p1.setBorderWidth(1f);
			p1.setLeading(0f, 0f);
			p1.disableBorderSide(Rectangle.LEFT);
			p1.disableBorderSide(Rectangle.RIGHT);
			htable.addCell(p1);
			htable.setHeaderRows(1);
			document.add(htable);
			float[] widths3={0.1f,0.35f,0.24f,0.24f,0.24f,0.24f,0.30f};
			PdfPTable table4 = new PdfPTable(widths3);
			
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			PdfPCell  n1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n3  =new PdfPCell(new Paragraph("Route",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n4  =new PdfPCell(new Paragraph("Frequency",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n5  =new PdfPCell(new Paragraph("Dosage Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n6  =new PdfPCell(new Paragraph("Duration",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  n7  =new PdfPCell(new Paragraph("DurationUOM",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			n1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			n7.disableBorderSide(Rectangle.BOX);
			n6.disableBorderSide(Rectangle.BOX);
			n5.disableBorderSide(Rectangle.BOX);
			n4.disableBorderSide(Rectangle.BOX);
			n3.disableBorderSide(Rectangle.BOX);
			n2.disableBorderSide(Rectangle.BOX);
			n1.disableBorderSide(Rectangle.BOX);
			table4.addCell(n1);
			table4.addCell(n2);
			table4.addCell(n3);
			table4.addCell(n4);
			table4.addCell(n5);
			table4.addCell(n6);
			table4.addCell(n7);		
			PdfPCell p4	=	new PdfPCell(table4);
			table4.setWidthPercentage(100);
			p4.setPadding(0);
			p4.setBorderWidth(1f);
			p4.setLeading(0f, 0f);
			p4.disableBorderSide(Rectangle.LEFT);
			p4.disableBorderSide(Rectangle.RIGHT);
			htable2.addCell(p4);
			
			PdfPTable table6 = new PdfPTable(widths3);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			//added by varshini
			PdfPTable table5 = new PdfPTable(widths3);
			table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table5.setWidthPercentage(100);
			
			
			Iterator pList = pharmacyList.iterator();
			if(pharmacyList.size()>0){
				float[] hwidths12={1f};
				PdfPTable htable12 = new PdfPTable(hwidths12);
		        htable12.getDefaultCell().setBorder(Rectangle.NO_BORDER);
		        htable12.getDefaultCell().setBorderWidth(0f);
		        htable12.setWidthPercentage(100);
				Paragraph hdrnew1			=	new Paragraph("PHARMACY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				hdrnew.setAlignment(Paragraph.ALIGN_CENTER);
				PdfPCell p8	=	new PdfPCell(hdrnew1);
				p8.disableBorderSide(Rectangle.LEFT);
				p8.disableBorderSide(Rectangle.RIGHT);
				p8.disableBorderSide(Rectangle.TOP);
				p8.setHorizontalAlignment(Rectangle.ALIGN_CENTER);
				htable12.addCell(p8);
				
				document.add(htable12);
				document.add(htable2);
			//sagar123
			int i=1;
			while(pList.hasNext()){
				EpisodeServiceRenderedTbl eptbl  = (EpisodeServiceRenderedTbl)pList.next();
				if(eptbl.getMsMatServiceHeaderSpTbl()!=null && eptbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
					DrugName2=eptbl.getMsMatServiceHeaderSpTbl().getMaterialDesc();
				}
				PdfPCell o0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o1 =	new PdfPCell(new  Paragraph(""+DrugName2,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o2 =	new PdfPCell(new  Paragraph(""+eptbl.getMasterRouteTbl().getRouteCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o3 =	new PdfPCell(new  Paragraph(""+eptbl.getDosage(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o4 =	new PdfPCell(new  Paragraph(""+eptbl.getDosageQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o5 =	new PdfPCell(new  Paragraph(""+eptbl.getPharmacyDuration(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				PdfPCell o6 =	new PdfPCell(new  Paragraph(""+eptbl.getDurationUom(),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
				o0.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o0.disableBorderSide(Rectangle.BOX);
				o1.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o3.disableBorderSide(Rectangle.BOX);
				o4.disableBorderSide(Rectangle.BOX);
				o5.disableBorderSide(Rectangle.BOX);
				o6.disableBorderSide(Rectangle.BOX);
				table5.addCell(o0);
				table5.addCell(o1);
				table5.addCell(o2);
				table5.addCell(o3);
				table5.addCell(o4);
				table5.addCell(o5);
				table5.addCell(o6);
				i++;
			}
			//	document.add(htable12);
				document.add(table5);
			}
			//sagar investgation
				Iterator sList = serviceList1.iterator();
				PdfPTable table7 = new PdfPTable(widths3);
				table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table6.setWidthPercentage(100);
				if(serviceList1.size()>0){
				float[] hwidths11={1f};
					PdfPTable htable3 = new PdfPTable(hwidths11);
					htable3.getDefaultCell().setBorder(Rectangle.NO_BORDER);
					htable3.getDefaultCell().setBorderWidth(0f);
					htable3.setWidthPercentage(100);
			        document.add(new Paragraph("\n"));
			        Paragraph hdrnew1			=	new Paragraph("INVESTIGATION" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					hdrnew.setAlignment(Paragraph.ALIGN_CENTER);
					PdfPCell p8	=	new PdfPCell(hdrnew1);
					p8.disableBorderSide(Rectangle.LEFT);
					p8.disableBorderSide(Rectangle.RIGHT);
					p8.disableBorderSide(Rectangle.TOP);
					p8.setHorizontalAlignment(Rectangle.ALIGN_CENTER);
					htable3.addCell(p8);
					int i2=1;
					while(sList.hasNext()){
					EpisodeServiceRenderedTbl eptbl  = (EpisodeServiceRenderedTbl)sList.next();
					if(eptbl.getMsMatServiceHeaderSpTbl()!=null && eptbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
						DrugName2=eptbl.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
				if(!eptbl.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString().equals("1285")){
					PdfPCell o0 =	new PdfPCell(new  Paragraph(""+i2,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o1 =	new PdfPCell(new  Paragraph(""+DrugName2,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o2 =	new PdfPCell(new  Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o3 =	new PdfPCell(new  Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o4 =	new PdfPCell(new  Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o5 =	new PdfPCell(new  Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell o6 =	new PdfPCell(new  Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					o0.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					o0.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o3.disableBorderSide(Rectangle.BOX);
					o4.disableBorderSide(Rectangle.BOX);
					o5.disableBorderSide(Rectangle.BOX);
					o6.disableBorderSide(Rectangle.BOX);
					table7.addCell(o0);
					table7.addCell(o1);
					table7.addCell(o2);
					table7.addCell(o3);
					table7.addCell(o4);
					table7.addCell(o5);
					table7.addCell(o6);
					i2++;
				}
			}
			table7.setWidthPercentage(100);
			document.add(htable3);
			document.add(table7);
			}
			document.add(new Paragraph("\n"));	
			document.add(new Paragraph("\n"));
			float[] widthsDR12={0.07f,0.13f,0.07f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r01 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r02 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r03 =new  Paragraph("Patient History:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r04 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table22.addCell(r01);
			table22.addCell(r02);
			table22.addCell(r03);
			table22.addCell(r04);
			Paragraph r1 =new  Paragraph("Printed By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph(""+request.getSession(false).getAttribute("LoginUser").toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph("Generated By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r4 =new  Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			
			
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			table22.addCell(r4);
			Paragraph r11 =new  Paragraph("Print Date :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r22 =new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph r33 =new  Paragraph("Generated Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph r44 =new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			
			table22.addCell(r11);
			table22.addCell(r22);
			table22.addCell(r33);
			table22.addCell(r44);
			document.add(table22);
			document.close();
			request.setAttribute("PrintPatientId", random4Digits+"Pharmacy"+patientId);
			}//end try
			catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				
			}
			return mapping.findForward("success");
		}
}