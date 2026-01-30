package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FoodBeveragesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class FoodAndBeverageDBAction extends DispatchAction {
	FoodAndBeverageDAO  dao  	= 	new FoodAndBeverageDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(FoodAndBeverageDBAction.class);
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		int floorId 		= 0;
		int nursingId 		= 0;
		String patientID	= "";
		if(request.getParameter("nursingId")!=null && !request.getParameter("nursingId").equals("")){
			nursingId = Integer.parseInt(request.getParameter("nursingId"));
		}
		if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
			floorId = Integer.parseInt(request.getParameter("floorId"));
		}
		if(request.getParameter("ipdPatientId")!=null && !request.getParameter("ipdPatientId").equals("")){
			patientID = request.getParameter("ipdPatientId");
		}
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		Collection<FoodBeveragesTbl> list	=	new ArrayList<FoodBeveragesTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFWL(nursingId,floorId,patientID,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			int i=iTotalRecords;
			for(FoodBeveragesTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getFoodBeveragesId()!=null ){
					row.add(new JsonPrimitive(ed.getFoodBeveragesId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getPatientDetailsTbl() != null && !ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//Doctor Name
				String docName="";
				if(ed.getDieticianWorklistTbl()!=null && !ed.getDieticianWorklistTbl().equals("") ){
					EpisodeDetailsTbl edc = (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", ed.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEpisodeId(), 0, 0l);
					if(edc!=null && !edc.equals("") && edc.getEmpDetailsTbl()!=null && !edc.getEmpDetailsTbl().equals("")){
						docName = util.getDoctorFullName(edc.getEmpDetailsTbl());
						row.add(new JsonPrimitive(docName));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Diet Plan
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getMasterDietTypeTbl()!=null && !ed.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeDesc().equals("")){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Meal timings
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getMealType() != null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getMealType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Diet Specification
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getMasterDietModifierTbl()!= null && ed.getDieticianWorklistTbl().getMasterDietModifierTbl().getDietModifierDesc()!=null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getMasterDietModifierTbl().getDietModifierDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Food Items
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getSelectedItems()!=null && !ed.getDieticianWorklistTbl().getSelectedItems().equals("")) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getSelectedItems()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Time Last Updated
				
				// Date of Admission
				if(ed.getDieticianWorklistTbl().getEpisodeDetailsTbl()!=null && ed.getDieticianWorklistTbl().getEpisodeDetailsTbl().getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(ed.getDieticianWorklistTbl().getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDieticianWorklistTbl().getNursingStation()!=null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getNursingStation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDieticianWorklistTbl().getRoom()!=null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getRoom()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getDieticianWorklistTbl().getBed()!=null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getBed()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Requested room type
				if(ed.getDieticianWorklistTbl().getReqRateType()!=null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getReqRateType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Remarks
				if(ed.getDieticianWorklistTbl()!=null  && ed.getDieticianWorklistTbl().getRemarks() != null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getRemarks()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Remarks
				if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getReasonForChange() != null) {
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getReasonForChange()));
					if(ed.getDieticianWorklistTbl()!=null && ed.getDieticianWorklistTbl().getUpdatedBy()!=null){
						row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getUpdatedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
				}
			//Remarks_rx
				if(ed.getDieticianWorklistTbl().getRemarks_rx()!=null && !ed.getDieticianWorklistTbl().getRemarks_rx().equals("")){
					row.add(new JsonPrimitive(ed.getDieticianWorklistTbl().getRemarks_rx()));
				}else{
					row.add(new JsonPrimitive(""));
				}
		
				data.add(row);
				i--;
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
	
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String foodBeveragesId							=	 request.getParameter("foodBeveragesId");
		try{
			/* -------------------Coming from Food and Beverage WorkList page------------------ */
			if(foodBeveragesId != null && foodBeveragesId != "") {
				ArrayList<FoodBeveragesTbl> list			=	dao.display(Integer.parseInt(foodBeveragesId));
				Iterator<FoodBeveragesTbl> it				=	list.iterator();
				while(it.hasNext()) {
					FoodBeveragesTbl vo						=	(FoodBeveragesTbl) it.next();
					request.setAttribute("formBean", vo);
				}
			}
			return mapping.findForward("display");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward confirmOrder(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		FoodBeveragesTbl bean						=	new FoodBeveragesTbl();
		DieticianWorklistTbl diet					=	null;
		TokenProcessor tp							=	TokenProcessor.getInstance();
		boolean updateFlag							=	false;
		
		String remarks = "";
		try{
			if(tp.isTokenValid(request,true)) {
				String pid	=	request.getParameter("hpatientId");
				//extra items
				if(request.getParameter("extraItem")!=null && !request.getParameter("extraItem").equals("") ){
					if(request.getParameter("extraTableLength")!=null && Integer.parseInt(request.getParameter("extraTableLength"))!=0){
						int length	=	Integer.parseInt(request.getParameter("extraTableLength"));
						String extraItems	=	"";
						for(int j=1;j<=length;j++){
							if(extraItems.equals("")){
								extraItems	=	request.getParameter("extraDietItemName"+j);
							}else
								extraItems	=	extraItems+","+request.getParameter("extraDietItemName"+j);
						}
						bean.setExtraOrderAtt(extraItems);
					}
				}
				bean.setStatus("Ordered");
				//Remarks
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					diet =	new DieticianWorklistTbl();      //sohaib
					String r=request.getParameter("remarks");     
					String remark=r.replaceAll("\\s+"," ");
					diet.setRemarks(remark);
					bean.setDieticianWorklistTbl(diet);
				}
				//Dietitian Id
				if(request.getParameter("dietitianId")!=null && !request.getParameter("dietitianId").equals("")){
					diet =	new DieticianWorklistTbl();
					diet.setDieticianWorklistId(Integer.parseInt(request.getParameter("dietitianId")));
					bean.setDieticianWorklistTbl(diet);
				}
				//set Food and Beverage Work List Id
				if(request.getParameter("foodBeveragesId")!=null && !request.getParameter("foodBeveragesId").equals("")){
					bean.setFoodBeveragesId(Integer.parseInt(request.getParameter("foodBeveragesId")));
				}
				//Transfer the order to Food and Beverage
			   remarks = request.getParameter("remarks");
				updateFlag	=	util.update(bean);
				if(updateFlag){
					int id	=	Integer.parseInt(request.getParameter("dietitianId"));
					DieticianWorklistTbl dietUpdate	=	(DieticianWorklistTbl)util.getObject("DieticianWorklistTbl","dieticianWorklistId","", id, 0);
					dietUpdate.setIsDelivered("1"); 
					String getRemarks =  dietUpdate.getRemarks();
					String Remarks ="";
					if(remarks!=null && !remarks.equals("") && getRemarks!=null&& !getRemarks.equals("")) {//added by saipriya
						Remarks =   getRemarks+","+ remarks;	
					}else if(getRemarks!=null&& !getRemarks.equals("")){
						Remarks =   getRemarks;
					}
					else if(remarks!=null && !remarks.equals("")) {
						Remarks =   remarks;
					}
					
					dietUpdate.setRemarks(Remarks);
					 
					util.update(dietUpdate);
					request.setAttribute("status","Diet Ordered Successfully For Patient Id:-"+pid);
					request.setAttribute("foodBeverageId",Integer.parseInt(request.getParameter("foodBeveragesId")));
					return mapping.findForward("success");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
}