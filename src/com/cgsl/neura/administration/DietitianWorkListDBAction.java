package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DieticianWorklistOpdTbl;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FoodBeveragesTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietConfTbl;
import com.cgsl.neura.bean.MasterDietModifierTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class DietitianWorkListDBAction extends DispatchAction {
	DietitianWorkListDAO  dao  	= 	new DietitianWorkListDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(DietitianWorkListDBAction.class);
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
		Collection<DieticianWorklistTbl> list	=	new ArrayList<DieticianWorklistTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDWL(nursingId,floorId,patientID,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			int i=1;
			for(DieticianWorklistTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				
				//Dietitian WorkList Id
				if(ed.getDieticianWorklistId()!=null ){
					row.add(new JsonPrimitive(ed.getDieticianWorklistId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Doctor Name
				String docName="";
				if(ed.getEpisodeDetailsTbl()!=null){
					 EpisodeDetailsTbl edc = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl" , "episodeId", ed.getEpisodeDetailsTbl().getEpisodeId(), 0, 0L);
				  if(edc!=null && !edc.equals("") && edc.getEmpDetailsTbl()!=null && !edc.getEmpDetailsTbl().equals("")){
							docName = util.getDoctorFullName(edc.getEmpDetailsTbl());
							row.add(new JsonPrimitive(docName));
				  }
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Diet Plan
				if(ed.getMasterDietTypeTbl()!=null && ed.getMasterDietTypeTbl().getDietTypeDesc()!=null){
					row.add(new JsonPrimitive(ed.getMasterDietTypeTbl().getDietTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Meal timings
				if(ed.getMealType() != null) {
					row.add(new JsonPrimitive(ed.getMealType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Dietitian selecteditems 
				if(ed.getSelectedItems()!=null && !ed.getSelectedItems().equals("")){
					row.add(new JsonPrimitive(ed.getSelectedItems()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Date of Admission
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Ward No-Nursing Station
				if(ed.getNursingStation()!=null) {
					row.add(new JsonPrimitive(ed.getNursingStation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Room No
				/*if(bedDetails!=null && !bedDetails.equals("") && bed[2] != null) {
					row.add(new JsonPrimitive(bed[2]));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				if(ed.getRoom()!=null) {
					row.add(new JsonPrimitive(ed.getRoom()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Bed No
				if(ed.getBed()!=null) {
					row.add(new JsonPrimitive(ed.getBed()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Requested Room
				if(ed.getReqRateType()!=null){
					row.add(new JsonPrimitive(ed.getReqRateType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Reason For change
				if(ed.getReasonForChange() != null) {
					row.add(new JsonPrimitive(ed.getReasonForChange()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
               //Remarks_rx
				if(ed.getRemarks_rx() != null && !ed.getRemarks_rx().equals("")) {
					row.add(new JsonPrimitive(ed.getRemarks_rx()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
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
		String dieticianWorklistId							=	 request.getParameter("dieticianWorklistId");
		String dietitianWLId								=	 request.getParameter("dietitianWLId");	
		String  reasonForChange   = "";
		String dietModifier ="";
		if(request.getParameter("reasonForChange")!=null && !request.getParameter("reasonForChange").equals("")) {
			reasonForChange=request.getParameter("reasonForChange");
		}
		if(request.getParameter("dietModifier")!=null && !request.getParameter("dietModifier").equals("")) {
			dietModifier=request.getParameter("dietModifier");
		}
		try{
			/* -------------------Coming from Dietiticain Worklist page------------------ */
			if(dieticianWorklistId != null && dieticianWorklistId != "") {
				ArrayList<DieticianWorklistTbl> list			=	dao.display(Integer.parseInt(dieticianWorklistId));
				Iterator<DieticianWorklistTbl> it				=	list.iterator();
				while(it.hasNext()) {
					DieticianWorklistTbl vo						=	(DieticianWorklistTbl) it.next();
					int dietTypeId								=	vo.getMasterDietTypeTbl().getDietTypeId();
					ArrayList<MasterDietConfTbl> dietList		=	dao.getDietItems(dietTypeId);
					if(dietTypeId==1004){
						request.setAttribute("liquidDiet", "yes");
					}
					request.setAttribute("formBean", vo);
					
					request.setAttribute("itemList",dietList);
				}
			}
			/* ----------------------Request for change of diet Type from diet plan page----------------------- */
			if(dietitianWLId != null && dietitianWLId != "") {
				MasterDietTypeTbl dietType			            =	new MasterDietTypeTbl();
				ArrayList<DieticianWorklistTbl> list			=	dao.display(Integer.parseInt(dietitianWLId));
				Iterator<DieticianWorklistTbl> it				=	list.iterator();
				while(it.hasNext()) {
					DieticianWorklistTbl vo						=	(DieticianWorklistTbl) it.next();
					int dietTypeId								=	Integer.parseInt(request.getParameter("dietType"));
					dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietType")));
					vo.setMasterDietTypeTbl(dietType);
					ArrayList<MasterDietConfTbl> dietList		=	dao.getDietItems(dietTypeId);
					if(dietTypeId==1004){
						request.setAttribute("liquidDiet", "yes");
					}
					request.setAttribute("formBean", vo);
					request.setAttribute("dietChanged","true");
					request.setAttribute("itemList",dietList);
				}
			}
			request.setAttribute("reasonForChange", reasonForChange);
			request.setAttribute("dietModifier", dietModifier);
			return mapping.findForward("display");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("display");
		}
	}
	
	public ActionForward confirmOrder(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		DieticianWorklistTbl bean					=  	new DieticianWorklistTbl();
		EpisodeDetailsTbl episodeDetailsTbl			=	null;
		PatientDetailsTbl patientDetailsTbl			=	null;
		MasterDietModifierTbl dietModifierTbl		=	null;
		MasterDietTypeTbl dietTypeTbl				=	null;
		HttpSession session							=	request.getSession(false);
		TokenProcessor tp							=	TokenProcessor.getInstance();
		boolean updateFlag							=	false;
		try{
			if(tp.isTokenValid(request,true)) {
				//Episode Id
				if(request.getParameter("hvisit")!=null && !request.getParameter("hvisit").equals("") ){
					episodeDetailsTbl				=	new EpisodeDetailsTbl();
					episodeDetailsTbl.setEpisodeId(request.getParameter("hvisit"));
					bean.setEpisodeDetailsTbl(episodeDetailsTbl);
				}
				//Patient Id
				if(request.getParameter("hpatientId")!=null && !request.getParameter("hpatientId").equals("") ){
					patientDetailsTbl				=	new PatientDetailsTbl();
					patientDetailsTbl.setPatientId(request.getParameter("hpatientId"));
					bean.setPatientDetailsTbl(patientDetailsTbl);
				}
				//Line item change
				if(request.getParameter("changeItem")!=null && !request.getParameter("changeItem").equals("") ){
					String reason=request.getParameter("reasonForChange");     //sohaib
					String rfc=reason.replaceAll("\\s+"," ");
					bean.setReasonForChange(rfc);
				}
				//new change for diet Type
				if(request.getParameter("dietTypeId")!=null && !request.getParameter("dietTypeId").equals("")){
					dietTypeTbl		=	new MasterDietTypeTbl();
					dietTypeTbl.setDietTypeId(Integer.parseInt(request.getParameter("dietTypeId")));
					bean.setMasterDietTypeTbl(dietTypeTbl);
				}
				//diet type change
				if(request.getParameter("changeType")!=null && !request.getParameter("changeType").equals("") ){
					String reason=request.getParameter("reasonForChange");    
					String rfc=reason.replaceAll("\\s+"," ");
					bean.setReasonForChange(rfc);
				}
				//diet specification
				
				if(request.getParameter("dietModifier")!=null && !request.getParameter("dietModifier").equals("") ){
					dietModifierTbl	=	new MasterDietModifierTbl();
					dietModifierTbl.setDietModifierId(Integer.parseInt(request.getParameter("dietModifier")));
					bean.setMasterDietModifierTbl(dietModifierTbl);
				}
				//Diet Items
				if(request.getParameter("tablelength")!=null && Integer.parseInt(request.getParameter("tablelength"))!=0){
					int dietItemTbl	=	Integer.parseInt(request.getParameter("tablelength"));
					int i=0;
					String dietItems	=	"";
					for(i=1;i<=dietItemTbl;i++){
						String dietGrp	=	request.getParameter("dietGroupName"+i);
						if(!dietGrp.equalsIgnoreCase("others") && request.getParameter("default"+i)!=null && Integer.parseInt(request.getParameter("default"+i))==1){
							if(dietItems.equals("")){
								dietItems	=	request.getParameter("dietItemName"+i);
							}else
								dietItems	=	dietItems+","+request.getParameter("dietItemName"+i);
						}else if (dietGrp.equalsIgnoreCase("others")){
							if(dietItems.equals("")){
								dietItems	=	request.getParameter("dietItemName"+i);
							}else
								dietItems	=	dietItems+","+request.getParameter("dietItemName"+i);
						}
					}
					bean.setSelectedItems(dietItems);
				}
				//Liquid Diet Items
				if(request.getParameter("liqTablelength")!=null && Integer.parseInt(request.getParameter("liqTablelength"))!=0){
					int dietItemTbl	=	Integer.parseInt(request.getParameter("liqTablelength"));
					int i=0;
					String dietItems	=	"";
					String dietTime		=	"";
					for(i=1;i<=dietItemTbl;i++){
						if(request.getParameter("dietItemName"+i)!=null && !request.getParameter("dietItemName"+i).equals("")){
							if(dietItems.equals("")){
								dietItems	=	request.getParameter("dietItemName"+i);
							}else
								dietItems	=	dietItems+","+request.getParameter("dietItemName"+i);
						}
						if(request.getParameter("time"+i)!=null && !request.getParameter("time"+i).equals("")){
							if(dietTime.equals("")){
								dietTime	=	request.getParameter("time"+i);
							}else
								dietTime	=	dietTime+","+request.getParameter("time"+i);
						}
					}
					bean.setSelectedItems(dietItems);
					bean.setDietIntakeTime(dietTime);
				}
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
						bean.setExtraOrder(extraItems);
					}
				}
				//Feed Type
				if(request.getParameter("feed")!=null && !request.getParameter("feed").equals("") ){
					if(request.getParameter("feed").equalsIgnoreCase("Kitchen")){
						bean.setFeedFlag("k");
					}else if(request.getParameter("feed").equalsIgnoreCase("Commercial")){
						bean.setFeedFlag("c");
					}else{
						bean.setFeedFlag("m");
					}
				}
				//Remarks
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("") ){
					String r=request.getParameter("remarks");     
					String remarks=r.replaceAll("\\s+"," ");
					bean.setRemarks(remarks);
				}
				
				
				
				if(request.getParameter("remarks_rx")!=null && !request.getParameter("remarks_rx").equals("") ){
					bean.setRemarks_rx(request.getParameter("remarks_rx"));
				}
				DieticianWorklistTbl dietWlTbl = null;
				//set Dietitian Work List Id
				if(request.getParameter("dietitianWLId")!=null && !request.getParameter("dietitianWLId").equals("")){
					bean.setDieticianWorklistId(Integer.parseInt(request.getParameter("dietitianWLId")));
					dietWlTbl = (DieticianWorklistTbl)util.getObject("DieticianWorklistTbl", "dieticianWorklistId", request.getParameter("dietitianWLId"), 0, 0);
					if(dietWlTbl!=null){
						if(dietWlTbl.getGeneratedBy()!=null){
							bean.setGeneratedBy(dietWlTbl.getGeneratedBy());
						}
						if(dietWlTbl.getGeneratedDate()!=null){
							bean.setGeneratedDate(dietWlTbl.getGeneratedDate());
						}
						if(dietWlTbl.getEmpDetailsTblOnBehalfOrderBy()!=null){
							bean.setEmpDetailsTblOnBehalfOrderBy(dietWlTbl.getEmpDetailsTblOnBehalfOrderBy());
						}
					}
				}
				//REMARKS_RX
				if(dietWlTbl!=null && dietWlTbl.getRemarks_rx()!=null && !dietWlTbl.getRemarks_rx().equals("")){
					bean.setRemarks_rx(dietWlTbl.getRemarks_rx());
				}
				/*To be changed later*/
				if(request.getParameter("clinicalId")!=null && !request.getParameter("clinicalId").equals("")){
					bean.setClinicalId(request.getParameter("clinicalId"));
				}
				if(request.getParameter("wardNo")!=null && !request.getParameter("wardNo").equals("")){
					bean.setWardId(Integer.parseInt(request.getParameter("wardNo")));
				}
				if(request.getParameter("roomNo")!=null && !request.getParameter("roomNo").equals("")){
					bean.setRoomNo(Integer.parseInt(request.getParameter("roomNo")));
				}
				if(request.getParameter("bedNo")!=null && !request.getParameter("bedNo").equals("")){
					bean.setBedNo(Integer.parseInt(request.getParameter("bedNo")));
				}
				if(request.getParameter("timing")!=null && !request.getParameter("timing").equals("")){
					bean.setMealType(request.getParameter("timing"));
				}
				//updated by
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				bean.setUpdatedBy(user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl()));
				//updated time
				java.util.Date resultdate 			=	new java.util.Date(System.currentTimeMillis());
				bean.setUpdatedTime(resultdate);
				//Is Delivered
				bean.setIsDelivered("0");
				//Transfer the order to Food and Beverage
				updateFlag	=	util.update(bean);
				if(bean.getDieticianWorklistId()!=null){
					FoodBeveragesTbl foodBean	=	new FoodBeveragesTbl();
					ArrayList foodList			=	dao.checkFoodId(bean.getDieticianWorklistId());
					if(foodList.size()>0){
						foodBean.setFoodBeveragesId(Integer.parseInt(foodList.get(0).toString()));
						foodBean.setDieticianWorklistTbl(bean);
						foodBean.setStatus("Undelivered");
						util.update(foodBean);
					}else{
						foodBean.setDieticianWorklistTbl(bean);
						foodBean.setStatus("Undelivered");
						util.save(foodBean);
					}
				}
				if(updateFlag){
					request.setAttribute("status","Diet Ordered To Food And Beverage Department");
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
	
	/*--------------------------Start of Dietitian OPD Worklist-------------------------------*/
	public ActionForward searchDietOPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<DieticianWorklistOpdTbl> list	=	new ArrayList<DieticianWorklistOpdTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOPD(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//Dietitian WorkList Id
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//S.No
					row.add(new JsonPrimitive(i));
					//Patient Id
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name-3
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Id-4
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Referred by
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Department
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Comments
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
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
		    	return mapping.findForward("opDSuccess");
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
	public ActionForward displayOPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String dieticianWorklistId							=	 request.getParameter("dieticianOPDId");
		try{
			/* -------------------Coming from Dietitian Worklist page------------------ */
			if(dieticianWorklistId != null && dieticianWorklistId != "") {
				ArrayList<DieticianWorklistOpdTbl> list			=	dao.displayOPD(Integer.parseInt(dieticianWorklistId));
				Iterator<DieticianWorklistOpdTbl> it			=	list.iterator();
				while(it.hasNext()) {
					DieticianWorklistOpdTbl vo					=	(DieticianWorklistOpdTbl) it.next();
					request.setAttribute("formBean", vo);
				}
			}
			return mapping.findForward("displayOPD");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("display");
		}
	}
	
	public ActionForward saveDietOPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		DieticianWorklistOpdTbl bean				=  	new DieticianWorklistOpdTbl();
		EpisodeDetailsTbl episodeDetailsTbl			=	null;
		PatientDetailsTbl patientDetailsTbl			=	null;
		EmpDetailsTbl empDetailsTbl					=	null;
		MasterDepartmentTbl masterDepartmentTbl		=	null;
		TokenProcessor tp							=	TokenProcessor.getInstance();
		boolean updateFlag							=	false;
		try{
			if(tp.isTokenValid(request,true)) {
				//Episode Id
				if(request.getParameter("hvisit")!=null && !request.getParameter("hvisit").equals("") ){
					episodeDetailsTbl				=	new EpisodeDetailsTbl();
					episodeDetailsTbl.setEpisodeId(request.getParameter("hvisit"));
					bean.setEpisodeDetailsTbl(episodeDetailsTbl);
				}
				//Patient Id
				if(request.getParameter("hpatientId")!=null && !request.getParameter("hpatientId").equals("") ){
					patientDetailsTbl				=	new PatientDetailsTbl();
					patientDetailsTbl.setPatientId(request.getParameter("hpatientId"));
					bean.setPatientDetailsTbl(patientDetailsTbl);
				}
				//Employee Id
				if(request.getParameter("hdoctor")!=null && !request.getParameter("hdoctor").equals("") ){
					empDetailsTbl				=	new EmpDetailsTbl();
					empDetailsTbl.setEmployeeId(Long.parseLong(request.getParameter("hdoctor")));
					bean.setEmpDetailsTbl(empDetailsTbl);
				}
				//Department
				if(request.getParameter("hdept")!=null && !request.getParameter("hdept").equals("") ){
					masterDepartmentTbl				=	new MasterDepartmentTbl();
					masterDepartmentTbl.setDeptId(Integer.parseInt(request.getParameter("hdept")));
					bean.setMasterDepartmentTbl(masterDepartmentTbl);
				}
				//Diagnosis
				if(request.getParameter("hdiagnosis")!=null && !request.getParameter("hdiagnosis").equals("") ){
					bean.setDiagnosis(request.getParameter("hdiagnosis"));
				}
				//Remarks
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("") ){
					bean.setComments(request.getParameter("comments"));
				}
				if(request.getParameter("dietitianOPDId")!=null && !request.getParameter("dietitianOPDId").equals("") ){
					bean.setDieticianWorklistOpdId(Integer.parseInt(request.getParameter("dietitianOPDId")));
				}
				updateFlag	=	util.update(bean);
				if(updateFlag){
					request.setAttribute("status","Diet Prescribed Successfully");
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
	//new
		public ActionForward latest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			try{
				Integer floorId 		= null;
				Integer nursingId 		= null;
				String patientID	= "";
				ArrayList list = new ArrayList();
				if(request.getParameter("nursingStationId")!=null && !request.getParameter("nursingStationId").equals("")){
					nursingId = Integer.parseInt(request.getParameter("nursingStationId"));
				}
				if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
					floorId = Integer.parseInt(request.getParameter("floorId"));
				}
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
					patientID = request.getParameter("patientID");
				}
				list	=	dao.searchDWLLatest(nursingId,floorId,patientID);
				request.setAttribute("patientId", patientID);
				request.setAttribute("floorId", floorId);
				request.setAttribute("nursingId", nursingId);
				request.setAttribute("list", list);
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			
			return mapping.findForward("success");
		}
		
		
		//ajay
		public ActionForward displayDailyDietSheet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			try{
				Integer floorId 		= null;
				Integer nursingId 		= null;
				ArrayList list			=	null;
				if(request.getParameter("nursingStationId")!=null && !request.getParameter("nursingStationId").equals("")){
					nursingId = Integer.parseInt(request.getParameter("nursingStationId"));
				}
				if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
					floorId = Integer.parseInt(request.getParameter("floorId"));
				}
				list	=	dao.searchDailyDietSheet(nursingId,floorId);
				if(list!=null && list.size()>0){
				request.setAttribute("dailydietsheet", list);
				request.setAttribute("nursingStationId", nursingId);
				request.setAttribute("floorId", floorId);
				}else{
					request.setAttribute("status","No data available");	
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			
			return mapping.findForward("success");
		}
		public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			 try{
			          HttpSession session		 	  =    request.getSession(false);
			          request.setAttribute("formBean",null);
			          session.setAttribute("itemList",null);
				 }catch (Exception e) {
					e.printStackTrace();
				 }
			  return mapping.findForward("success");
		}
}