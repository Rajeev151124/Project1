package com.cgsl.neura.clinical;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DietPlanTbl;
import com.cgsl.neura.bean.DietServicePlanMaterialTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietModifierTbl;
import com.cgsl.neura.bean.MasterDietPreferenceTbl;
import com.cgsl.neura.bean.MasterDietProfileTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})

public class DietPlanDBAction extends DispatchAction{
	private boolean updateStatus = false;	
	Utility util = Utility.getInstance();
	public ActionForward getDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			DietPlanTbl dietVo = (DietPlanTbl)form;
			String pId=request.getParameter("patientID");
			PatientDetailsTbl pat= new PatientDetailsTbl();
			pat.setPatientId(pId);
			dietVo.setPatientDetailsTbl(pat);
			String eId = request.getParameter("episodeID");
			EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
			epi.setEpisodeId(eId);
			dietVo.setEpisodeDetailsTbl(epi);
			DietPlanDao dao = new DietPlanDao();
			dietVo = dao.getPatientDetails(dietVo,true);
			if(dietVo.isPatientExist()==false)
				request.setAttribute("patientNotExist","No");
			else if(dietVo.isEpisodeOpenStatus()==false){	
				request.setAttribute("EpisodeOpen","No");
				request.setAttribute("DietPlanFormBean",null);
			}else{
				if(dietVo.isBedStatus()==false){
					request.setAttribute("BedDetails","No"); 
					request.setAttribute("DietPlanFormBean",null);
				}else{
					request.setAttribute("DietPlanFormBean",dietVo);
					request.setAttribute("Banner","DietPlanOrder");
					Utility util = Utility.getInstance();
					ArrayList bannerList = util.getBannerDetails(dietVo.getPatientDetailsTbl().getPatientId(),dietVo.getEpisodeDetailsTbl().getEpisodeId());
					javax.servlet.http.HttpSession sess = request.getSession(true);
					sess.setAttribute("BannerList",bannerList);
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				DietPlanTbl dietVo = (DietPlanTbl)form;
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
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
				DietPlanDao dao = new DietPlanDao();
				String dietId =null;
				if(request.getParameter("npo")!=null){
					dietVo.setSetNPOStatus(true);
				}
				if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
					dietVo.setFromDate(converteddate);
				}
				if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
					dietVo.setToDate(converteddate);
				}
				dietVo.setGeneratedBy(genBy);
				boolean flag	= dao.checkExistRecord(dietVo);
				if(flag==false){
					PatientDetailsTbl pat 		=	 new  PatientDetailsTbl();
					EpisodeDetailsTbl epi			=	 new  EpisodeDetailsTbl();
					MasterDepartmentTbl dept	    =	 new  MasterDepartmentTbl();
					MasterWardTbl ward 			= 	 new  MasterWardTbl();
					MasterBedTbl bed		   	    =	 new  MasterBedTbl();
					PatientDiagnosisTbl diagnosis =    new  PatientDiagnosisTbl();
					MasterDietProfileTbl profile 		 = 	new MasterDietProfileTbl();
					MasterDietPreferenceTbl preference =  new MasterDietPreferenceTbl();
					MasterDietTypeTbl dietType		 =  new MasterDietTypeTbl();
					MasterDietModifierTbl modifier 	 =  new MasterDietModifierTbl();
				  
					if(request.getParameter("deptTypeid")!=null && !request.getParameter("deptTypeid").equals("") ){
						dept.setDeptId(Integer.parseInt(request.getParameter("deptTypeid")));
						dietVo.setMasterDepartmentTbl(dept);
					}
					if(request.getParameter("bedTypeid")!=null && !request.getParameter("bedTypeid").equals("") ){
						bed.setBedId(Integer.parseInt(request.getParameter("bedTypeid")));
						dietVo.setMasterBedTbl(bed);
					}
					if(request.getParameter("roomTypeid")!=null && !request.getParameter("roomTypeid").equals("") ){
						ward.setWardId(Integer.parseInt(request.getParameter("roomTypeid")));
						dietVo.setMasterWardTbl(ward);
					}
					if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") ){
						pat.setPatientId(request.getParameter("patientID"));
						dietVo.setPatientDetailsTbl(pat);
					}
					if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("") ){
						epi.setEpisodeId(request.getParameter("episodeID"));
						dietVo.setEpisodeDetailsTbl(epi);
					}
					if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						dietVo.setFromDate(converteddate);
					}
					if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						dietVo.setToDate(converteddate);
					}
					if(request.getParameter("dietProfile")!=null && !request.getParameter("dietProfile").equals("") ){
						profile.setDietProfileId(Integer.parseInt(request.getParameter("dietProfile")));
						dietVo.setMasterDietProfileTbl(profile);
					}
					if(request.getParameter("dietType")!=null && !request.getParameter("dietType").equals("") ){
						dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietType")));
						dietVo.setMasterDietTypeTbl(dietType);
				  }
				  if(request.getParameter("dietPreference")!=null && !request.getParameter("dietPreference").equals("") ){
					  preference.setDietPreferenceId(Integer.parseInt(request.getParameter("dietPreference")));
					  dietVo.setMasterDietPreferenceTbl(preference);
				  }
				  if(request.getParameter("dietModifier")!=null && !request.getParameter("dietModifier").equals("") ){
					  modifier.setDietModifierId(Integer.parseInt(request.getParameter("dietModifier")));
					  dietVo.setMasterDietModifierTbl(modifier);
				  }
				  if(request.getParameter("pdiaId")!=null && !request.getParameter("pdiaId").equals("") && !request.getParameter("pdiaId").equalsIgnoreCase("0")  ){
					  diagnosis.setId(Long.parseLong(request.getParameter("pdiaId")));
					  dietVo.setPatientDiagnosisTbl(diagnosis);
				  }else {
					  if(dietVo.getPatientDiagnosisTbl() != null) {
						  dietVo.setPatientDiagnosisTbl(null);				 
					  }
				  }
				  int year = Calendar.getInstance().get(Calendar.YEAR);
				  String id = util.getCurrentRunningNumber(1031,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				  if(id!=null && id!="") {
					  dietVo.setDietPlanId(id);
				  }
				  boolean saveflag = util.save(dietVo);		
				  if(saveflag){				
					  dietId=id;
					  util.updateCurrentRunningNumber(1031,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				  }
				  if(request.getParameter("npo")!=null){
				  }else{
					  setDietMaterialInformation(request,dietId,dao,dietVo,true);
				  }
				  String s ="";
				  if (dietId != null) {
					  s =	"SCR";
				  }else {
					  s = "FCR";
				  }
				  request.setAttribute("Success", s);
				  request.setAttribute("DietID", dietId);
				}else{ 
					request.setAttribute("FromDate", dietVo.getFromDate());
					request.setAttribute("ToDate", dietVo.getToDate());
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
	/**
	 * @param request
	 * @param b
	 */
	private void setDietMaterialInformation(HttpServletRequest request, String dietId, DietPlanDao dao, DietPlanTbl dietVo, boolean isSave) {
		
		try{
			if(dietId!=null){
				Hashtable ht = null;
				if(request.getParameter("morning")!=null){
					ht =getFoodDetails(request,"amFoodItem","amQuantity","amCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1004",dietVo,isSave);
						String count = request.getParameter("amSnacksCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"amFoodItem"+i,"amQuantity"+i,"amCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1004",dietVo,isSave);
							}	
						}
					}
				}
				if(request.getParameter("breakFast")!=null){
					ht =getFoodDetails(request,"bkFoodItem","bkQuantity","bkCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1001",dietVo,isSave);
						String count = request.getParameter("breakFastCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"bkFoodItem"+i,"bkQuantity"+i,"bkCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1001",dietVo,isSave);
							}	
						}
					}
				}
				if(request.getParameter("afterNoon")!=null){
					ht =getFoodDetails(request,"anFoodItem","anQuantity","anCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1006",dietVo,isSave);
						String count = request.getParameter("afterNoonCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"anFoodItem"+i,"anQuantity"+i,"anCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1006",dietVo,isSave);
							}	
						}	
					}
				}
				if(request.getParameter("lunch")!=null){
					ht =getFoodDetails(request,"lunchFoodItem","lunchQuantity","lunchCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1002",dietVo,isSave);
						String count = request.getParameter("lunchCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"lunchFoodItem"+i,"lunchQuantity"+i,"lunchCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1002",dietVo,isSave);
							}	
						}		
					}	
				}
				if(request.getParameter("evening")!=null){
					ht =getFoodDetails(request,"esFoodItem","esQuantity","esCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1005",dietVo,isSave);
						String count = request.getParameter("eveningCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"esFoodItem"+i,"esQuantity"+i,"esCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1005",dietVo,isSave);
							}	
						}
					}	
				}
				if(request.getParameter("dinner")!=null){
					ht =getFoodDetails(request,"dinnerFoodItem","dinnerQuantity","dinnerCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1003",dietVo,isSave);
						String count = request.getParameter("dinnerCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"dinnerFoodItem"+i,"dinnerQuantity"+i,"dinnerCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1003",dietVo,isSave);
							}	
						}
					}
				}
				if(request.getParameter("night")!=null){
					ht =getFoodDetails(request,"nsFoodItem","nsQuantity","nsCalories");
					if(ht!=null && ht.size()>0){
						dao.saveDietPlanMaterials(dietId,ht,"1007",dietVo,isSave);
						String count = request.getParameter("nightCount");
						if(!count.equals("")){
							int c = Integer.parseInt(count);	
							for(int i=1;i<=c;i++){
								ht =getFoodDetails(request,"nsFoodItem"+i,"nsQuantity"+i,"nsCalories"+i);
								if(ht!=null && ht.size()>0)
									dao.saveDietPlanMaterials(dietId,ht,"1007",dietVo,isSave);
							}	
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
	}
	/**
	 * @param request
	 * @param string
	 * @param string2
	 * @param string3
	 * @return
	 */
	private Hashtable getFoodDetails(HttpServletRequest request, String food, String qty, String calories) {
		
		Hashtable ht =null;
		try{
			ht = new Hashtable();	
			String foodValue = request.getParameter(food);	
			if(foodValue!=null && !foodValue.equals("")){
				ht.put("Food",foodValue);
 				String qtyValue = request.getParameter(qty);
 				if(qtyValue!=null && !qtyValue.equals("")){
 					ht.put("Qty",qtyValue);
 				}
 				String caloriesValue = request.getParameter(calories);	
 				if(caloriesValue!=null && !caloriesValue.equals("")){
 					ht.put("Calories",caloriesValue);
 				}			  
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
 		return ht;
	}
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<DietPlanTbl> list	=	new ArrayList<DietPlanTbl>();
		DietPlanDao dao = new DietPlanDao();
		String fromDate1=request.getParameter("fromDate1");
		String toDate1=request.getParameter("toDate1");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDiet(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(DietPlanTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getDietPlanId()));
				if(l.getPatientDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName()!=null  && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") ){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()));
				}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("") ){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getLastName()));
				}else if(l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName()!=null   && !l.getPatientDetailsTbl().getLastName().equals("") ){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				}else if(l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
				}else if(l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()));
				}else if(l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterWardTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterWardTbl().getWardName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterBedTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterBedTbl().getBedName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientDiagnosisTbl()!=null){
					if(l.getPatientDiagnosisTbl().getMasterIcdCodesTbl()!=null){
						row.add(new JsonPrimitive(l.getPatientDiagnosisTbl().getMasterIcdCodesTbl().getIcdCodeLongDesc()));
					}else {
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl()!=null){
					String date=util.convertDateFormat(l.getEpisodeDetailsTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFromDate()!=null){
					String date=util.convertDateFormat(l.getFromDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getToDate()!=null){
					String date=util.convertDateFormat(l.getToDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			
			DietPlanDao dao				=	new DietPlanDao();
			DietPlanTbl dvo				=	(DietPlanTbl)form;
			String diet_id							=	request.getParameter("dietPlanId");
			ArrayList arrayList =util.tableDetails("DietPlanTbl", "dietPlanId",diet_id );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				dvo				=	(DietPlanTbl)it.next();
			}
			ArrayList<DietServicePlanMaterialTbl> dietservice				=	new ArrayList<DietServicePlanMaterialTbl>();
			dietservice				=	dao.getDietServicePlanMatrl(dvo);
			if(dietservice.size()>0){
				request.setAttribute("DietMaterialsList",dietservice);
			}
			updateStatus = true;
			dvo.setUpdateFlag(this.updateStatus);
			request.setAttribute("DietPlanFormBean", dvo);
			request.setAttribute("buttonText",new String("update"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DietPlanTbl dietVo = (DietPlanTbl)form;
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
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
				DietPlanDao dao = new DietPlanDao();
			    PatientDetailsTbl pat 		=	 new  PatientDetailsTbl();
				EpisodeDetailsTbl epi		=	 new  EpisodeDetailsTbl();
				String dietID = "";
				if(request.getParameter("npo")!=null){
					dietVo.setSetNPOStatus(true);
				}
				if(request.getParameter("dietPlanID")!=null && !request.getParameter("dietPlanID").equals("")){
					dietVo.setDietPlanId(request.getParameter("dietPlanID"));
					dietID = request.getParameter("dietPlanID");
				}
				 if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") ){
					  pat.setPatientId(request.getParameter("patientID"));
					  dietVo.setPatientDetailsTbl(pat);
				  }
				  if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("") ){
					  epi.setEpisodeId(request.getParameter("episodeID"));
					  dietVo.setEpisodeDetailsTbl(epi);
				  }
				  if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						dietVo.setFromDate(converteddate);
				}
				 if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						dietVo.setToDate(converteddate);
				}
				 dietVo.setGeneratedBy(genBy);
			    boolean flag	= dao.checkExistRecord(dietVo);
				if(flag==false){
					  MasterDepartmentTbl dept	    =	 new  MasterDepartmentTbl();
					  MasterWardTbl ward 			= 	 new  MasterWardTbl();
					  MasterBedTbl bed		   	    =	 new  MasterBedTbl();
					  PatientDiagnosisTbl diagnosis =    new  PatientDiagnosisTbl();
					  MasterDietProfileTbl profile 		 = 	new MasterDietProfileTbl();
					  MasterDietPreferenceTbl preference =  new MasterDietPreferenceTbl();
					  MasterDietTypeTbl dietType		 =  new MasterDietTypeTbl();
					  MasterDietModifierTbl modifier 	 =  new MasterDietModifierTbl();
					  
					  if(request.getParameter("deptTypeid")!=null && !request.getParameter("deptTypeid").equals("") ){
						  dept.setDeptId(Integer.parseInt(request.getParameter("deptTypeid")));
						  dietVo.setMasterDepartmentTbl(dept);
					  }
					  if(request.getParameter("bedTypeid")!=null && !request.getParameter("bedTypeid").equals("") ){
						  bed.setBedId(Integer.parseInt(request.getParameter("bedTypeid")));
						  dietVo.setMasterBedTbl(bed);
					  }
					  if(request.getParameter("roomTypeid")!=null && !request.getParameter("roomTypeid").equals("") ){
						  ward.setWardId(Integer.parseInt(request.getParameter("roomTypeid")));
						  dietVo.setMasterWardTbl(ward);
					  }
					  if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") ){
						  pat.setPatientId(request.getParameter("patientID"));
						  dietVo.setPatientDetailsTbl(pat);
					  }
					  if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("") ){
						  epi.setEpisodeId(request.getParameter("episodeID"));
						  dietVo.setEpisodeDetailsTbl(epi);
					  }
			
					  if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
							Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
							dietVo.setFromDate(converteddate);
						}
					  if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
							Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
							dietVo.setToDate(converteddate);
						}
					  if(request.getParameter("dietProfile")!=null && !request.getParameter("dietProfile").equals("") ){
						  profile.setDietProfileId(Integer.parseInt(request.getParameter("dietProfile")));
						  dietVo.setMasterDietProfileTbl(profile);
					  }
					  if(request.getParameter("dietType")!=null && !request.getParameter("dietType").equals("") ){
						  dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietType")));
						  dietVo.setMasterDietTypeTbl(dietType);
					  }
					  if(request.getParameter("dietPreference")!=null && !request.getParameter("dietPreference").equals("") ){
						  preference.setDietPreferenceId(Integer.parseInt(request.getParameter("dietPreference")));
						  dietVo.setMasterDietPreferenceTbl(preference);
					  }
					  if(request.getParameter("dietModifier")!=null && !request.getParameter("dietModifier").equals("") ){
						  modifier.setDietModifierId(Integer.parseInt(request.getParameter("dietModifier")));
						  dietVo.setMasterDietModifierTbl(modifier);
					  }
					  if(request.getParameter("pdiaId")!=null && !request.getParameter("pdiaId").equals("") && !request.getParameter("pdiaId").equalsIgnoreCase("0")  ){
						  diagnosis.setId(Long.parseLong(request.getParameter("pdiaId")));
						  dietVo.setPatientDiagnosisTbl(diagnosis);
					  }else {
						  if(dietVo.getPatientDiagnosisTbl() != null) {
							  dietVo.setPatientDiagnosisTbl(null);				 
						  }
					  }
					  boolean status =util.update(dietVo);
				      boolean flag1= dao.deleteDietPlanMaterial(dietVo);
				      String s ="";
				      if(status && flag1){
				    	  setDietMaterialInformation(request,dietID,dao,dietVo,false);
				    	  s =	"SUR";
				    	  request.setAttribute("Success", s);
				      }else{
				    	  s =	"FUR";
				    	  request.setAttribute("Success", s);
				      }
				      request.setAttribute("DietID", dietID);  
				}else{ 
					request.setAttribute("FromDate", dietVo.getFromDate());
					request.setAttribute("ToDate", dietVo.getToDate());
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		 
	return mapping.findForward("success");
	}
	
}
