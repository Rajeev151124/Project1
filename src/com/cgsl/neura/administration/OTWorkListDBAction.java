package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.cgsl.neura.bean.AldreteScoreOtTbl;
import com.cgsl.neura.bean.BldTransRecFrmOtTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.IntraOpAnesNotesOtTbl;
import com.cgsl.neura.bean.IntraOpNurNotesOtTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterOtProcedureFeesTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.OtRequestDetailsTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.OtWorklistTbl;
import com.cgsl.neura.bean.PostAnesNotesOtTbl;
import com.cgsl.neura.bean.PostOpChecklistTbl;
import com.cgsl.neura.bean.PostOpNurNotesOtTbl;
import com.cgsl.neura.bean.PostOpOtTbl;
import com.cgsl.neura.bean.PreAnesthesiaNotesTbl;
import com.cgsl.neura.bean.PreOpChecklistTbl;
import com.cgsl.neura.bean.PreOpNotesOtTbl;
import com.cgsl.neura.bean.PreOpNurNotesOtTbl;
import com.cgsl.neura.bean.SurgeonNotesOtTbl;
import com.cgsl.neura.bean.SurgerySafetyChecklistTbl;
import com.cgsl.neura.bean.SwabCountOtTbl;
import com.cgsl.neura.bean.TurnAroundOtTbl;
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
public class OTWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(OTWorkListDBAction.class);
	OTWorkListDAO  dao  		= 	new OTWorkListDAO();
	Utility	util				=	Utility.getInstance();
	SimpleDateFormat sdft = new SimpleDateFormat("HH:mm:ss") ;
	SimpleDateFormat inputFormat = new SimpleDateFormat("HH:mm:ss"); 
	SimpleDateFormat outputFormat = new SimpleDateFormat("HH:mm");

	SimpleDateFormat sdfTime1	=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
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
	public ActionForward otWorklistSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<OtWorklistTbl> list	=	new ArrayList<OtWorklistTbl>();
		String genBy =	user.getUserName()+"-";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		int workListId = 0;
		String value="";
		String time = "",time1="",time2="",time3="";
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
		EntityWithPageCount ep	=	dao.searchWL(fromDate, toDate, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//OtWorklistId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
						workListId = Integer.parseInt(obj[0].toString());
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient Id
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name-3
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Id-4
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//age-5
					if(obj.length>4 && obj[4]!=null){
						String age = util.convertDatetoAge(sdfDate2.format((Date)obj[4]));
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
					//gender-6
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis-7
					if(obj.length>6 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Procedure-8
					if(obj.length>7 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Specialty-9
					if(obj.length>8 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon-10
					if(obj.length>9 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//anesthesia type-12
					if(obj.length>11 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist
					if(obj.length>10 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Estimated time-13
					time = "";
					String d	=	"";
//					if(obj.length>12 && obj[12]!=null){
//						time = obj[12].toString()+"-";
//					}
//					if(obj.length>13 && obj[13]!=null){
//						time = time+obj[13].toString();
//					}
					//Added By Ashok to hide seconds in time
					if (obj.length > 12 && obj[12] != null) {
				        Date parsedTime = inputFormat.parse(obj[12].toString());
				        time = outputFormat.format(parsedTime) + "-";
				    }
				    if (obj.length > 13 && obj[13] != null) {
				        Date parsedTime = inputFormat.parse(obj[13].toString());
				        time += outputFormat.format(parsedTime);
				    }
					if(obj.length>20 && obj[20]!=null){
						d = sdf.format((Date)obj[20]);
					}
					row.add(new JsonPrimitive(d+" "+time));
					// Episode Action
					if(obj.length>14 && obj[14]!=null){
						row.add(new JsonPrimitive(obj[14].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Status
					if(obj.length>15 && obj[15]!=null){
						row.add(new JsonPrimitive(obj[15].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Status
					if(obj.length>16 && obj[16]!=null){
						row.add(new JsonPrimitive(obj[16].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					value="";
					time1="";
					time2="";
					time3="";
					if(obj.length>17 && obj[17]!=null && obj[17].toString().equals("1")){
						time1	=	dao.getGeneratedTimeForSurgeonNotes("PreOpNotesOtTbl", workListId,genBy);
						if(!time1.equals("")){
							value	=	time1;
						}else{
							value="empty";
						}
					}else{
						value="empty";
					}
					if(obj.length>18 && obj[18]!=null && obj[18].toString().equals("1")){
						time2	=	dao.getGeneratedTimeForSurgeonNotes1("SurgeonNotesOtTbl", workListId,genBy);
						if(!time2.equals("")){
							value	=	value+","+time2;
						}else{
							value=value+","+"empty";
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>19 && obj[19]!=null && obj[19].toString().equals("1")){
						time3	=	dao.getGeneratedTimeForSurgeonNotes("PostOpOtTbl", workListId,genBy);
						if(!time3.equals("")){
							value	=	value+","+time3;
						}else{
							value=value+","+"empty";
						}
					}else{
						value=value+","+"empty";
					}
					row.add(new JsonPrimitive(value));
					if(obj[21]!=null){
						row.add(new JsonPrimitive(obj[21].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj[22]!=null){
						row.add(new JsonPrimitive(obj[22].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Added by rajababu for multi Additional surgeon
					//surgeon2
					if(obj[23]!=null){
						row.add(new JsonPrimitive(obj[23].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist2
					if(obj[24]!=null){
						row.add(new JsonPrimitive(obj[24].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon3
					if(obj[25]!=null){
						row.add(new JsonPrimitive(obj[25].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist3
					if(obj[26]!=null){
						row.add(new JsonPrimitive(obj[26].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon4
					if(obj[27]!=null){
						row.add(new JsonPrimitive(obj[27].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist4
					if(obj[28]!=null){
						row.add(new JsonPrimitive(obj[28].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon5
					if(obj[29]!=null){
						row.add(new JsonPrimitive(obj[29].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist5
					if(obj[30]!=null){
						row.add(new JsonPrimitive(obj[30].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//end by rajababu for multi Additional surgeon
					data.add(row);
				}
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward otWorklistSearchForAnesthetist(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		int workListId = 0;
		String value="";
		String time = "",time2="",time3="";
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<OtWorklistTbl> list	=	new ArrayList<OtWorklistTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForAns(fromDate, toDate, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//OtWorklistId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
						workListId = Integer.parseInt(obj[0].toString());
					}else{
						row.add(new JsonPrimitive(""));
					}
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
					//age-5
					if(obj.length>=5 && obj[4]!=null){
					
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
						String age = util.convertDatetoAge(sdfDate2.format((Date)obj[4]));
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
					//gender-6
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis-7
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Procedure-8
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Specialty-9
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon-10
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//anesthesia type-12
					if(obj.length>=12 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Estimated time-13
					time = "";
					String d	=	"";
//					if(obj.length>=13 && obj[12]!=null){
//						time = obj[12].toString()+"-";
//					}
//					if(obj.length>=14 && obj[13]!=null){
//						time = time+obj[13].toString();
//					}
					//Added By Ashok to hide seconds in time
					if (obj.length > 12 && obj[12] != null) {
				        Date parsedTime = inputFormat.parse(obj[12].toString());
				        time = outputFormat.format(parsedTime) + "-";
				    }
				    if (obj.length > 13 && obj[13] != null) {
				        Date parsedTime = inputFormat.parse(obj[13].toString());
				        time += outputFormat.format(parsedTime);
				    }
					if(obj.length>=20 && obj[19]!=null){
						d = sdf.format((Date)obj[19]);
					}
					row.add(new JsonPrimitive(d+" "+time));
					// Episode Action
					if(obj.length>=15 && obj[14]!=null){
						row.add(new JsonPrimitive(obj[14].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Status
					if(obj.length>=16 && obj[15]!=null){
						row.add(new JsonPrimitive(obj[15].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Status
					if(obj.length>=17 && obj[16]!=null){
						row.add(new JsonPrimitive(obj[16].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				
					value="";
					time2="";
					time3="";
					if(obj.length>=18 && obj[17]!=null && obj[17].toString().equals("1")){
						time2	=	dao.getGeneratedTime("IntraOpAnesNotesOtTbl", workListId);
						if(!time2.equals("")){
							//value	=	value+","+time2;
							value	=	time2;
						}
					}else{
						//value=value+","+"empty";
						value="empty";
					}
					if(obj.length>=19 && obj[18]!=null && obj[18].toString().equals("1")){
						time3	=	dao.getGeneratedTime("PostAnesNotesOtTbl", workListId);
						if(!time3.equals("")){
							value	=	value+","+time3;
						}
					}else{
						value=value+","+"empty";
					}
					row.add(new JsonPrimitive(value));
					if(obj[20]!=null){
						row.add(new JsonPrimitive(obj[20].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj[21]!=null){
						row.add(new JsonPrimitive(obj[21].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward pacSearchForAnesthetist(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	
		String time = "";
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		
		Collection<OtRequestDetailsTbl> list	=	new ArrayList<OtRequestDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForPAC(fromDate,toDate,user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//OtReqId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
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
					//age-4
					if(obj.length>=4 && obj[3]!=null){
						Date createdDate = (Date) obj[3];
						row.add(new JsonPrimitive(util.convertDatetoAge(sdfDate2.format(createdDate))));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender-5
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis-6
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Procedure-7
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Specialty-8
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon-9
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist-10
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//anesthesia type-11
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Estimated Date-12
					if(obj.length>=12 && obj[11]!=null){
						Date estimatedDate = (Date)obj[11];
						row.add(new JsonPrimitive(sdf.format(estimatedDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Estimated time-13
					time = "";
//					if(obj.length>=13 && obj[12]!=null){
//						time = obj[12].toString()+"-";
//					}
//					if(obj.length>=14 && obj[13]!=null){
//						time = time+obj[13].toString();
//					}
					
					//Estimated time-13
					//Added By Ashok to hide seconds in time
					if (obj.length > 12 && obj[12] != null) {
				        Date parsedTime = inputFormat.parse(obj[12].toString());
				        time = outputFormat.format(parsedTime) + "-";
				    }
				    if (obj.length > 13 && obj[13] != null) {
				        Date parsedTime = inputFormat.parse(obj[13].toString());
				        time += outputFormat.format(parsedTime);
				    }
					row.add(new JsonPrimitive(time));
					data.add(row);
				}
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
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward otWorklistSearchForOTNurse(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		int workListId = 0;
		String value="";
		String time = "",time1="",time2="",time3="",time4="";
		String time5="",time6="",time7="",time8="",time9="";
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		
		Collection<OtWorklistTbl> list	=	new ArrayList<OtWorklistTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForOTNurse(fromDate, toDate, user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//OtWorklistId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
						workListId = Integer.parseInt(obj[0].toString());
					}else{
						row.add(new JsonPrimitive(""));
					}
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
					//age-5
					if(obj.length>=5 && obj[4]!=null){
						
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
						String age = util.convertDatetoAge(sdfDate2.format((Date)obj[4]));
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
					//gender-6
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis-7
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Procedure-8
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Specialty-9
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon-10
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//anesthesia type-12
					if(obj.length>=12 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Estimated time-13
					time = "";
					String d	=	"";
//					if(obj.length>=13 && obj[12]!=null){
//						time = obj[12].toString()+"-";
//					}
//					if(obj.length>=14 && obj[13]!=null){
//						time = time+obj[13].toString();
//					}
					//Added By Ashok to hide seconds in time
					if (obj.length > 12 && obj[12] != null) {
				        Date parsedTime = inputFormat.parse(obj[12].toString());
				        time = outputFormat.format(parsedTime) + "-";
				    }
				    if (obj.length > 13 && obj[13] != null) {
				        Date parsedTime = inputFormat.parse(obj[13].toString());
				        time += outputFormat.format(parsedTime);
				    }
					if(obj.length>=25 && obj[26]!=null){
						d = sdf.format((Date)obj[26]);
					}
					row.add(new JsonPrimitive(d+" "+time));
					// Episode Action
					if(obj.length>=15 && obj[14]!=null){
						row.add(new JsonPrimitive(obj[14].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Status
					if(obj.length>=16 && obj[15]!=null){
						row.add(new JsonPrimitive(obj[15].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Status
					if(obj.length>=17 && obj[16]!=null){
						row.add(new JsonPrimitive(obj[16].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					value="";time = "";time1="";time2="";time3="";time4="";time5="";time6="";time7="";time8="";time9="";
					if(obj.length>=18 && obj[17]!=null && obj[17].toString().equals("1")){
						time1	=	dao.getGeneratedTime("PreOpChecklistTbl", workListId);
						if(!time1.equals("")){
							value	=	time1;
						}
					}else{
						value="empty";
					}
					if(obj.length>=19 && obj[18]!=null && obj[18].toString().equals("1")){
						time2	=	dao.getGeneratedTime("PreOpNurNotesOtTbl", workListId);
						if(!time2.equals("")){
							value	=	value+","+time2;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=20 && obj[19]!=null && Integer.parseInt(obj[19].toString())==4){
						time3	=	dao.getSwabCountGeneratedTime("SwabCountOtTbl", workListId);
						if(!time3.equals("")){
							value	=	value+","+time3;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=21 && obj[20]!=null && obj[20].toString().equals("1")){
						time4	=	dao.getGeneratedTime("SurgerySafetyChecklistTbl", workListId);
						if(!time4.equals("")){
							value	=	value+","+time4;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=22 && obj[21]!=null && obj[21].toString().equals("1")){
						time5	=	dao.getGeneratedTime("IntraOpNurNotesOtTbl", workListId);
						if(!time5.equals("")){
							value	=	value+","+time5;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=23 && obj[22]!=null && obj[22].toString().equals("1")){
						time6	=	dao.getGeneratedTime("PostOpChecklistTbl", workListId);
						if(!time6.equals("")){
							value	=	value+","+time6;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=24 && obj[23]!=null && obj[23].toString().equals("1")){
						time7	=	dao.getGeneratedTime("PostOpNurNotesOtTbl", workListId);
						if(!time7.equals("")){
							value	=	value+","+time7;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=25 && obj[24]!=null && obj[24].toString().equals("1")){
						time8	=	dao.getGeneratedTime("AldreteScoreOtTbl", workListId);
						if(!time8.equals("")){
							value	=	value+","+time8;
						}
					}else{
						value=value+","+"empty";
					}
					if(obj.length>=26 && obj[25]!=null){
						time9	=	dao.getGeneratedTimeForBloodTransfusion("BldTransRecFrmOtTbl", workListId);
						if(!time9.equals("")){
							value	=	value+","+time9;
						}
					}else{
						value=value+","+"empty";
					}
					row.add(new JsonPrimitive(value));
					if(obj[27]!=null){
						row.add(new JsonPrimitive(obj[27].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj[28]!=null){
						row.add(new JsonPrimitive(obj[28].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward otWorklistSearchForWardNurse(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<OtWorklistTbl> list	=	new ArrayList<OtWorklistTbl>();
		String time = "";
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchWLForWardNurse(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//OtWorklistId
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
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
					//age-5
					if(obj.length>=5 && obj[4]!=null){
						Date createdDate = (Date) obj[4];
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
						row.add(new JsonPrimitive(util.convertDatetoAge(sdfDate2.format(createdDate))));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender-6
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Diagnosis-7
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Procedure-8
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Specialty-9
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//surgeon-10
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Anesthesiologist
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//anesthesia type-12
					if(obj.length>=12 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					time = "";
//					if(obj.length>=13 && obj[12]!=null){
//						time = obj[12].toString()+"-";
//					}
//					if(obj.length>=14 && obj[13]!=null){
//						time = time+obj[13].toString();
//					}
					//Estimated time-13
					//Added By Ashok to hide seconds in time
					if (obj.length > 12 && obj[12] != null) {
				        Date parsedTime = inputFormat.parse(obj[12].toString());
				        time = outputFormat.format(parsedTime) + "-";
				    }
				    if (obj.length > 13 && obj[13] != null) {
				        Date parsedTime = inputFormat.parse(obj[13].toString());
				        time += outputFormat.format(parsedTime);
				    }
					
					row.add(new JsonPrimitive(time));
					// Episode Action
					if(obj.length>=15 && obj[14]!=null){
						row.add(new JsonPrimitive(obj[14].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Status
					if(obj.length>=16 && obj[15]!=null){
						row.add(new JsonPrimitive(obj[15].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Status
					if(obj.length>=17 && obj[16]!=null){
						row.add(new JsonPrimitive(obj[16].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj[17]!=null){
						row.add(new JsonPrimitive(obj[17].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj[18]!=null){
						row.add(new JsonPrimitive(obj[18].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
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
	
	public ActionForward paSearchUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			int id 						= 	Integer.parseInt(request.getParameter("id"));
			String action 				=	request.getParameter("value");
			String message				=	"";
			String alertMsg				=	"";
			String episodeId			=	"";
			int temp					=	0;
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	=	new java.util.Date(serverTime);
			TurnAroundOtTbl turn		=	(TurnAroundOtTbl)util.getObject("TurnAroundOtTbl", "otWorklistTbl.otWorklistId", "", id, 0);
			OtWorklistTbl otWorklist	=	(OtWorklistTbl)util.getObject("OtWorklistTbl","otWorklistId","", id, 0);
			if(otWorklist!=null && otWorklist.getOtShedulingTbl()!=null && otWorklist.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
				episodeId = otWorklist.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
			}
			if(otWorklist!=null && otWorklist.getOtShedulingTbl()!=null && otWorklist.getOtShedulingTbl().getPatientDetailsTbl()!=null){
				if(otWorklist.getOtShedulingTbl().getPatientDetailsTbl().getMobile()!=null){
				}
			}
			if(action.equalsIgnoreCase("OT Initiated")){//case 1
				message="Case Called";
				turn.setOtInitiatedTat(resultdate);
			}else if(action.equalsIgnoreCase("Patient Arrived")){//case 2
				message="Check-In ";
				turn.setPatArrivedTat(resultdate);
			}else if(action.equalsIgnoreCase("Nursing Documentation")){//case 3
				message="In Pre-Op Holding Area";
				turn.setNursingDocTat(resultdate);
			}else if(action.equalsIgnoreCase("Check In OR")){//case 4
					EpisodeServiceRenderedTbl eps	=	(EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId, "msMatServiceHeaderSpTbl.materialServiceSpId", otWorklist.getOtShedulingTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					message="In OT";
					turn.setCheckInOrTat(resultdate);
					eps.setServiceAvail((byte)1);
					eps.setConfirmedQty(1);
					util.update(eps);
			}else if(action.equalsIgnoreCase("Check Out From OR")){//case 5
				if(alertMsg.equals("")){
					message="In Recovery Room";
					turn.setCheckOutOrTat(resultdate);
				}
			}else if(action.equalsIgnoreCase("Check Out From Recovery Room")){//case 6
				String bedAndRoom = util.getTwoColumnsFromTblWithTwoConditions("masterBedTbl.bedName", "masterRateTypeTbl.rateTypeDesc", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
				if(bedAndRoom!=null && !bedAndRoom.equals("")){
					String[] splited = bedAndRoom.split(",");
					if(splited[0]!=null && splited[1]!=null){
						bedAndRoom = "";
						bedAndRoom = splited[0]+"/"+splited[1];
					}
				}
				if(alertMsg.equals("")){
					message="Check Out/Document Complete";
					turn.setCheckOutRecoveryTat(resultdate);
				}else{
					temp=1;
					action		=	"Check Out From OR";
					message		=	"In Recovery Room";
					alertMsg	=	alertMsg+" "+"Not Done";
				}
				
			}
			otWorklist.setStatus(message);
			otWorklist.setAction(action);
			if(temp==0){
				util.update(turn);
			}
			util.update(otWorklist);
			
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(temp==1){
				response.getWriter().print(alertMsg);
			}else{
				response.getWriter().print(action);
			}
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
	
	// Pre Operative CheckList
	
	public ActionForward displayPreOpCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession	session							=	request.getSession(false);
		UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String otWorklistId							=	request.getParameter("otWorklistId");
		String category                             =   "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
				ArrayList<PreOpChecklistTbl> list1	=	dao.getPreOpCheckList(Integer.parseInt(otWorklistId));
				if(list1!=null && list1.size()>0){
					Iterator<PreOpChecklistTbl>	it1		=	list1.iterator();
					while(it1.hasNext()) {
						PreOpChecklistTbl vo			=	(PreOpChecklistTbl) it1.next();
						if(vo.getIsWardNurse()!=null && vo.getIsWardNurse().equals("1") && vo.getIsOtNurse()!=null && vo.getIsOtNurse().equals("1")){
							// ************Filled by both**************
							request.setAttribute("formBean", vo);
							if(vo.getOtSignOff()!=null && vo.getOtSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}else if(vo.getIsWardNurse()!=null && vo.getIsWardNurse().equals("1")){
							// *************Ward Nurse done**********************
							request.setAttribute("wardFormBean", vo);
							if(user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1049){
								//If it is ward nurse show him its filled value with OT fields disabled
								request.setAttribute("wardNurse","Yes");
								if(vo.getWardSignOff()!=null && vo.getWardSignOff().equals("1")){
									request.setAttribute("buttonText","close");
								}
							}
						}
					}
					list1.clear();
				}
				
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it	     	=	otlist.iterator();
				while(it.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it.next();
					request.setAttribute("otBean", vo1);
					category = util.getPatientPayerType(vo1.getOtShedulingTbl().getPatientDetailsTbl().getPatientId(), vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());						
					
				}
				otlist.clear();
			}
			request.setAttribute("patientCategory", category);
			return mapping.findForward("displayPreOpChecklist");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}	
	public ActionForward savePreOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PreOpChecklistTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
		boolean updateFlag							=	false;
		try{
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				int otId	=	Integer.parseInt(request.getParameter("otWorklistId"));
				bean		=	(PreOpChecklistTbl)util.getObject("PreOpChecklistTbl", "otWorklistTbl.otWorklistId", "", otId, 0);
				if(bean==null){
					bean	=	new PreOpChecklistTbl();
				}
				otWorklistTbl.setOtWorklistId(otId);
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(request.getParameter("idBand")!=null && !request.getParameter("idBand").equals("")){
				if(!request.getParameter("idBand").equalsIgnoreCase("Yes")){
					bean.setIsBandOnDesc(request.getParameter("idBandNotes"));
				}else{
					bean.setIsBandOnDesc(null);
				}
				bean.setIsBandOn(request.getParameter("idBand"));
			}
			if(request.getParameter("pac")!=null && !request.getParameter("pac").equals("")){
				if(!request.getParameter("pac").equalsIgnoreCase("Yes")){
					bean.setIsPacDesc(request.getParameter("pacNotes"));
				}else{
					bean.setIsPacDesc(null);
				}
				bean.setIsPac(request.getParameter("pac"));
			}
			if(request.getParameter("phyClearance")!=null && !request.getParameter("phyClearance").equals("")){
				if(!request.getParameter("phyClearance").equalsIgnoreCase("Done")){
					bean.setPhysicianClearanceDesc(request.getParameter("phyClearanceNotes"));
				}else{
					bean.setPhysicianClearanceDesc(null);
				}
				bean.setPhysicianClearance(request.getParameter("phyClearance"));
			}
			if(request.getParameter("consent")!=null && !request.getParameter("consent").equals("")){
				if(!request.getParameter("consent").equalsIgnoreCase("Taken")){
					bean.setConsentForSurgeryDesc(request.getParameter("consentNotes"));
				}else{
					bean.setConsentForSurgeryDesc(null);
				}
				bean.setConsentForSurgery(request.getParameter("consent"));
			}
			if(request.getParameter("idForSite")!=null && !request.getParameter("idForSite").equals("")){
				if(!request.getParameter("idForSite").equalsIgnoreCase("Done")){
					bean.setIdentificationOfSiteDesc(request.getParameter("idForSiteNotes"));
				}else{
					bean.setIdentificationOfSiteDesc(null);
				}
				bean.setIdentificationOfSite(request.getParameter("idForSite"));
			}
			if(request.getParameter("skin")!=null && !request.getParameter("skin").equals("")){
				if(!request.getParameter("skin").equalsIgnoreCase("Yes")){
					bean.setIsSkinPrepDesc(request.getParameter("skinNotes"));
				}else{
					bean.setIsSkinPrepDesc(null);
				}
				bean.setIsSkinPrep(request.getParameter("skin"));
			}
			if(request.getParameter("nbm")!=null && !request.getParameter("nbm").equals("")){
				if(!request.getParameter("nbm").equalsIgnoreCase("Last Midnight")){
					bean.setNbmSinceDesc(request.getParameter("nbmNotes"));
				}else{
					bean.setNbmSinceDesc(null);
				}
				bean.setNbmSince(request.getParameter("nbm"));
			}
			if(request.getParameter("allergies")!=null && !request.getParameter("allergies").equals("")){
				if(!request.getParameter("allergies").equalsIgnoreCase("No")){
					bean.setIsAllergiesDesc(request.getParameter("allergiesNotes"));
				}else{
					bean.setIsAllergiesDesc(null);
				}
				bean.setIsAllergies(request.getParameter("allergies"));
			}
			if(request.getParameter("preMed")!=null && !request.getParameter("preMed").equals("")){
				if(!request.getParameter("preMed").equalsIgnoreCase("No")){
					bean.setIsPreOpMedicationsDesc(request.getParameter("preMedNotes"));
				}else{
					bean.setIsPreOpMedicationsDesc(null);
				}
				bean.setIsPreOpMedications(request.getParameter("preMed"));
			}
			if(request.getParameter("platelet")!=null && !request.getParameter("platelet").equals("")){
				if(!request.getParameter("platelet").equalsIgnoreCase("No")){
					bean.setIsAntiplateletsGivenDesc(request.getParameter("plateletNotes"));
				}else{
					bean.setIsAntiplateletsGivenDesc(null);
				}
				bean.setIsAntiplateletsGiven(request.getParameter("platelet"));
			}
			if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
				if(!request.getParameter("temp").equalsIgnoreCase("Normal")){
					bean.setTempDesc(request.getParameter("tempNotes"));
				}else{
					bean.setTempDesc(null);
				}
				bean.setTemp(request.getParameter("temp"));
			}
			if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
				if(!request.getParameter("pulse").equalsIgnoreCase("Normal")){
					bean.setPulseDesc(request.getParameter("pulseNotes"));
				}else{
					bean.setPulseDesc(null);
				}
				bean.setPulse(request.getParameter("pulse"));
			}
			if(request.getParameter("respRate")!=null && !request.getParameter("respRate").equals("")){
				if(!request.getParameter("respRate").equalsIgnoreCase("Normal")){
					bean.setRespRateDesc(request.getParameter("respRateNotes"));
				}else{
					bean.setRespRateDesc(null);
				}
				bean.setRespRate(request.getParameter("respRate"));
			}
			if(request.getParameter("bp")!=null && !request.getParameter("bp").equals("")){
				if(!request.getParameter("bp").equalsIgnoreCase("Normal")){
					bean.setBpDesc(request.getParameter("bpNotes"));
				}else{
					bean.setBpDesc(null);
				}
				bean.setBp(request.getParameter("bp"));
			}
			if(request.getParameter("bladder")!=null && !request.getParameter("bladder").equals("")){
				if(!request.getParameter("bladder").equalsIgnoreCase("Voided")){
					bean.setBladderDesc(request.getParameter("bladderNotes"));
				}else{
					bean.setBladderDesc(null);
				}
				bean.setBladder(request.getParameter("bladder"));
			}
			if(request.getParameter("otDress")!=null && !request.getParameter("otDress").equals("")){
				if(!request.getParameter("otDress").equalsIgnoreCase("Yes")){
					bean.setOtDressOnDesc(request.getParameter("otDressNotes"));
				}else{
					bean.setOtDressOnDesc(null);
				}
				bean.setOtDressOn(request.getParameter("otDress"));
			}
			if(request.getParameter("jewel")!=null && !request.getParameter("jewel").equals("")){
				if(!request.getParameter("jewel").equalsIgnoreCase("Nil")){
					bean.setJewellaryDesc(request.getParameter("jewelNotes"));
				}else{
					bean.setJewellaryDesc(null);
				}
				bean.setJewellary(request.getParameter("jewel"));
			}
			if(request.getParameter("prosethesis")!=null && !request.getParameter("prosethesis").equals("")){
				if(!request.getParameter("prosethesis").equalsIgnoreCase("Nil")){
					bean.setProsthesisDesc(request.getParameter("prosethesisNotes"));
				}else{
					bean.setProsthesisDesc(null);
				}
				bean.setProsthesis(request.getParameter("prosethesis"));
			}
			if(request.getParameter("dentures")!=null && !request.getParameter("dentures").equals("")){
				if(!request.getParameter("dentures").equalsIgnoreCase("Nil")){
					bean.setDenturesDesc(request.getParameter("denturesNotes"));
				}else{
					bean.setDenturesDesc(null);
				}
				bean.setDentures(request.getParameter("dentures"));
			}
			if(request.getParameter("pacemaker")!=null && !request.getParameter("pacemaker").equals("")){
				if(!request.getParameter("pacemaker").equalsIgnoreCase("Absent")){
					bean.setPacemakerDesc(request.getParameter("pacemakerNotes"));
				}else{
					bean.setPacemakerDesc(null);
				}
				bean.setPacemaker(request.getParameter("pacemaker"));
			}
			if(request.getParameter("avFistula")!=null && !request.getParameter("avFistula").equals("")){
				if(!request.getParameter("avFistula").equalsIgnoreCase("Nil")){
					bean.setAvFistulaOnHandDesc(request.getParameter("avFistulaNotes"));
				}else{
					bean.setAvFistulaOnHandDesc(null);
				}
				bean.setAvFistulaOnHand(request.getParameter("avFistula"));
			}
			if(request.getParameter("hiv")!=null && !request.getParameter("hiv").equals("")){
				if(!request.getParameter("hiv").equalsIgnoreCase("Non Reactive")){
					bean.setHivDesc(request.getParameter("hivNotes"));
				}else{
					bean.setHivDesc(null);
				}
				bean.setHiv(request.getParameter("hiv"));
			}
			if(request.getParameter("hbsAg")!=null && !request.getParameter("hbsAg").equals("")){
				if(!request.getParameter("hbsAg").equalsIgnoreCase("Negative")){
					bean.setHbsAgDesc(request.getParameter("hbsAgNotes"));
				}else{
					bean.setHbsAgDesc(null);
				}
				bean.setHbsAg(request.getParameter("hbsAg"));
			}
			if(request.getParameter("hcv")!=null && !request.getParameter("hcv").equals("")){
				if(!request.getParameter("hcv").equalsIgnoreCase("Non Reactive")){
					bean.setHcvDesc(request.getParameter("hcvNotes"));
				}else{
					bean.setHcvDesc(null);
				}
				bean.setHcv(request.getParameter("hcv"));
			}
			if(request.getParameter("blood")!=null && !request.getParameter("blood").equals("")){
				if(!request.getParameter("blood").equalsIgnoreCase("O")){
					bean.setBloodGroupingDesc(request.getParameter("bloodNotes"));
				}else{
					bean.setBloodGroupingDesc(null);
				}
				bean.setBloodGrouping(request.getParameter("blood"));
			}
			if(request.getParameter("rhType")!=null && !request.getParameter("rhType").equals("")){
				if(!request.getParameter("rhType").equalsIgnoreCase("Positive")){
					bean.setRhTypingDesc(request.getParameter("rhTypeNotes"));
				}else{
					bean.setRhTypingDesc(null);
				}
				bean.setRhTyping(request.getParameter("rhType"));
			}
			if(request.getParameter("bloodProduct")!=null && !request.getParameter("bloodProduct").equals("")){
				if(!request.getParameter("bloodProduct").equalsIgnoreCase("No")){
					bean.setBldProductsReservedDesc(request.getParameter("bloodProductNotes"));
				}else{
					bean.setBldProductsReservedDesc(null);
				}
				bean.setBldProductsReserved(request.getParameter("bloodProduct"));
			}
			if(request.getParameter("frozen")!=null && !request.getParameter("frozen").equals("")){
				if(!request.getParameter("frozen").equalsIgnoreCase("No")){
					bean.setFrozenBiopsyReqDesc(request.getParameter("frozenNotes"));
				}else{
					bean.setFrozenBiopsyReqDesc(null);
				}
				bean.setFrozenBiopsyReq(request.getParameter("frozen"));
			}
			if(request.getParameter("radiology")!=null && !request.getParameter("radiology").equals("")){
				if(!request.getParameter("radiology").equalsIgnoreCase("No")){
					bean.setRadiologyFilmsReqDesc(request.getParameter("radiologyNotes"));
				}else{
					bean.setRadiologyFilmsReqDesc(null);
				}
				bean.setRadiologyFilmsReq(request.getParameter("radiology"));
			}
			if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equals("")){
				if(!request.getParameter("painScore").equalsIgnoreCase("0")){
					bean.setPainScoreDesc(request.getParameter("painScoreNotes"));
				}else{
					bean.setPainScoreDesc(null);
				}
				bean.setPainScore(request.getParameter("painScore"));
			}
			if(request.getParameter("surProfile")!=null && !request.getParameter("surProfile").equals("")){
				if(!request.getParameter("surProfile").equalsIgnoreCase("Done")){
					bean.setSurgicalProfileDesc(request.getParameter("surProfileNotes"));
				}else{
					bean.setSurgicalProfileDesc(null);
				}
				bean.setSurgicalProfile(request.getParameter("surProfile"));
			}
			if(user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1049 || (bean.getWardSignOff()==null || bean.getWardSignOff().equals("0"))){
				int id1=otWorklistTbl.getOtWorklistId();
				bean.setIsWardNurse("1");
				bean.setGeneratedByWn(genBy);
				Date date	=	new Date();
				bean.setGeneratedDateWn(date);
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setWardSignOff("1");
					if(bean.getPreOpChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id1, "isPreOpChecklist", "0");
					}
					if(updateFlag){
						request.setAttribute("status","Pre Operative Checklist Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setWardSignOff("0");
					if(bean.getPreOpChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id1, "isPreOpChecklist", "0");
					}
					request.setAttribute("status","Pre Operative Checklist Successfully Recorded.");
				}
				return mapping.findForward("displayPreOpChecklist");
			}
			
			/* --------------------For OT Nurse --------------------- */
			if(bean.getWardSignOff()!=null && bean.getWardSignOff().equals("1")){
				if(request.getParameter("idBandOT")!=null && !request.getParameter("idBandOT").equals("")){
					if(!request.getParameter("idBandOT").equalsIgnoreCase("Yes")){
						bean.setIsBandOnDescOt(request.getParameter("idBandOTNotes"));
					}else{
						bean.setIsBandOnDescOt(null);
					}
					bean.setIsBandOnOt(request.getParameter("idBandOT"));
				}
				if(request.getParameter("pacOT")!=null && !request.getParameter("pacOT").equals("")){
					if(!request.getParameter("pacOT").equalsIgnoreCase("Yes")){
						bean.setIsPacDescOt(request.getParameter("pacOTNotes"));
					}else{
						bean.setIsPacDescOt(null);
					}
					bean.setIsPacOt(request.getParameter("pacOT"));
				}
				if(request.getParameter("phyClearanceOT")!=null && !request.getParameter("phyClearanceOT").equals("")){
					if(!request.getParameter("phyClearanceOT").equalsIgnoreCase("Done")){
						bean.setPhysicianClearanceDescOt(request.getParameter("phyClearanceOTNotes"));
					}else{
						bean.setPhysicianClearanceDescOt(null);
					}
					bean.setPhysicianClearanceOt(request.getParameter("phyClearanceOT"));
				}
				if(request.getParameter("consentOT")!=null && !request.getParameter("consentOT").equals("")){
					if(!request.getParameter("consentOT").equalsIgnoreCase("Taken")){
						bean.setConsentForSurgeryDescOt(request.getParameter("consentOTNotes"));
					}else{
						bean.setConsentForSurgeryDescOt(null);
					}
					bean.setConsentForSurgeryOt(request.getParameter("consentOT"));
				}
				if(request.getParameter("idForSiteOT")!=null && !request.getParameter("idForSiteOT").equals("")){
					if(!request.getParameter("idForSiteOT").equalsIgnoreCase("Done")){
						bean.setIdentificationOfSiteDescOt(request.getParameter("idForSiteOTNotes"));
					}else{
						bean.setIdentificationOfSiteDescOt(null);
					}
					bean.setIdentificationOfSiteOt(request.getParameter("idForSiteOT"));
				}
				if(request.getParameter("skinOT")!=null && !request.getParameter("skinOT").equals("")){
					if(!request.getParameter("skinOT").equalsIgnoreCase("Yes")){
						bean.setIsSkinPrepDescOt(request.getParameter("skinOTNotes"));
					}else{
						bean.setIsSkinPrepDescOt(null);
					}
					bean.setIsSkinPrepOt(request.getParameter("skinOT"));
				}
				if(request.getParameter("nbmOT")!=null && !request.getParameter("nbmOT").equals("")){
					if(!request.getParameter("nbmOT").equalsIgnoreCase("Last Midnight")){
						bean.setNbmSinceDescOt(request.getParameter("nbmOTNotes"));
					}else{
						bean.setNbmSinceDescOt(null);
					}
					bean.setNbmSinceOt(request.getParameter("nbmOT"));
				}
				if(request.getParameter("allergiesOT")!=null && !request.getParameter("allergiesOT").equals("")){
					if(!request.getParameter("allergiesOT").equalsIgnoreCase("No")){
						bean.setIsAllergiesDescOt(request.getParameter("allergiesOTNotes"));
					}else{
						bean.setIsAllergiesDescOt(null);
					}
					bean.setIsAllergiesOt(request.getParameter("allergiesOT"));
				}
				if(request.getParameter("preMedOT")!=null && !request.getParameter("preMedOT").equals("")){
					if(!request.getParameter("preMedOT").equalsIgnoreCase("No")){
						bean.setIsPreOpMedicationsDescOt(request.getParameter("preMedOTNotes"));
					}else{
						bean.setIsPreOpMedicationsDescOt(null);
					}
					bean.setIsPreOpMedicationsOt(request.getParameter("preMedOT"));
				}
				if(request.getParameter("plateletOT")!=null && !request.getParameter("plateletOT").equals("")){
					if(!request.getParameter("plateletOT").equalsIgnoreCase("No")){
						bean.setIsAntiplateletsGivenDescOt(request.getParameter("plateletOTNotes"));
					}else{
						bean.setIsAntiplateletsGivenDescOt(null);
					}
					bean.setIsAntiplateletsGivenOt(request.getParameter("plateletOT"));
				}
				if(request.getParameter("tempOT")!=null && !request.getParameter("tempOT").equals("")){
					if(!request.getParameter("tempOT").equalsIgnoreCase("Normal")){
						bean.setTempDescOt(request.getParameter("tempOTNotes"));
					}else{
						bean.setTempDescOt(null);
					}
					bean.setTempOt(request.getParameter("tempOT"));
				}
				if(request.getParameter("pulseOT")!=null && !request.getParameter("pulseOT").equals("")){
					if(!request.getParameter("pulseOT").equalsIgnoreCase("Normal")){
						bean.setPulseDescOt(request.getParameter("pulseOTNotes"));
					}else{
						bean.setPulseDescOt(null);
					}
					bean.setPulseOt(request.getParameter("pulseOT"));
				}
				if(request.getParameter("respRateOT")!=null && !request.getParameter("respRateOT").equals("")){
					if(!request.getParameter("respRateOT").equalsIgnoreCase("Normal")){
						bean.setRespRateDescOt(request.getParameter("respRateOTNotes"));
					}else{
						bean.setRespRateDescOt(null);
					}
					bean.setRespRateOt(request.getParameter("respRateOT"));
				}
				if(request.getParameter("bpOT")!=null && !request.getParameter("bpOT").equals("")){
					if(!request.getParameter("bpOT").equalsIgnoreCase("Normal")){
						bean.setBpDescOt(request.getParameter("bpOTNotes"));
					}else{
						bean.setBpDescOt(null);
					}
					bean.setBpOt(request.getParameter("bpOT"));
				}
				if(request.getParameter("bladderOT")!=null && !request.getParameter("bladderOT").equals("")){
					if(!request.getParameter("bladderOT").equalsIgnoreCase("Voided")){
						bean.setBladderDescOt(request.getParameter("bladderOTNotes"));
					}else{
						bean.setBladderDescOt(null);
					}
					bean.setBladderOt(request.getParameter("bladderOT"));
				}
				if(request.getParameter("otDressOT")!=null && !request.getParameter("otDressOT").equals("")){
					if(!request.getParameter("otDressOT").equalsIgnoreCase("Yes")){
						bean.setOtDressOnDescOt(request.getParameter("otDressOTNotes"));
					}else{
						bean.setOtDressOnDescOt(null);
					}
					bean.setOtDressOnOt(request.getParameter("otDress"));
				}
				if(request.getParameter("jewelOT")!=null && !request.getParameter("jewelOT").equals("")){
					if(!request.getParameter("jewelOT").equalsIgnoreCase("Nil")){
						bean.setJewellaryDescOt(request.getParameter("jewelOTNotes"));
					}else{
						bean.setJewellaryDescOt(null);
					}
					bean.setJewellaryOt(request.getParameter("jewelOT"));
				}
				if(request.getParameter("prosethesisOT")!=null && !request.getParameter("prosethesisOT").equals("")){
					if(!request.getParameter("prosethesisOT").equalsIgnoreCase("Nil")){
						bean.setProsthesisDescOt(request.getParameter("prosethesisOTNotes"));
					}else{
						bean.setProsthesisDescOt(null);
					}
					bean.setProsthesisOt(request.getParameter("prosethesisOT"));
				}
				if(request.getParameter("denturesOT")!=null && !request.getParameter("denturesOT").equals("")){
					if(!request.getParameter("denturesOT").equalsIgnoreCase("Nil")){
						bean.setDenturesDescOt(request.getParameter("denturesOTNotes"));
					}else{
						bean.setDenturesDescOt(null);
					}
					bean.setDenturesOt(request.getParameter("denturesOT"));
				}
				if(request.getParameter("pacemakerOT")!=null && !request.getParameter("pacemakerOT").equals("")){
					if(!request.getParameter("pacemakerOT").equalsIgnoreCase("Absent")){
						bean.setPacemakerDescOt(request.getParameter("pacemakerOTNotes"));
					}else{
						bean.setPacemakerDescOt(null);
					}
					bean.setPacemakerOt(request.getParameter("pacemakerOT"));
				}
				if(request.getParameter("avFistulaOT")!=null && !request.getParameter("avFistulaOT").equals("")){
					if(!request.getParameter("avFistulaOT").equalsIgnoreCase("Nil")){
						bean.setAvFistulaOnHandDescOt(request.getParameter("avFistulaOTNotes"));
					}else{
						bean.setAvFistulaOnHandDescOt(null);
					}
					bean.setAvFistulaOnHandOt(request.getParameter("avFistulaOT"));
				}
				if(request.getParameter("hivOT")!=null && !request.getParameter("hivOT").equals("")){
					if(!request.getParameter("hivOT").equalsIgnoreCase("Non Reactive")){
						bean.setHivDescOt(request.getParameter("hivOTNotes"));
					}else{
						bean.setHivDescOt(null);
					}
					bean.setHivOt(request.getParameter("hivOT"));
				}
				if(request.getParameter("hbsAgOT")!=null && !request.getParameter("hbsAgOT").equals("")){
					if(!request.getParameter("hbsAgOT").equalsIgnoreCase("Negative")){
						bean.setHbsAgDescOt(request.getParameter("hbsAgOTNotes"));
					}else{
						bean.setHbsAgDescOt(null);
					}
					bean.setHbsAgOt(request.getParameter("hbsAgOT"));
				}
				if(request.getParameter("hcvOT")!=null && !request.getParameter("hcvOT").equals("")){
					if(!request.getParameter("hcvOT").equalsIgnoreCase("Non Reactive")){
						bean.setHcvDescOt(request.getParameter("hcvOTNotes"));
					}else{
						bean.setHcvDescOt(null);
					}
					bean.setHcvOt(request.getParameter("hcvOT"));
				}
				if(request.getParameter("bloodOT")!=null && !request.getParameter("bloodOT").equals("")){
					if(!request.getParameter("bloodOT").equalsIgnoreCase("O")){
						bean.setBloodGroupingDescOt(request.getParameter("bloodOTNotes"));
					}else{
						bean.setBloodGroupingDescOt(null);
					}
					bean.setBloodGroupingOt(request.getParameter("bloodOT"));
				}
				if(request.getParameter("rhTypeOT")!=null && !request.getParameter("rhTypeOT").equals("")){
					if(!request.getParameter("rhTypeOT").equalsIgnoreCase("Positive")){
						bean.setRhTypingDescOt(request.getParameter("rhTypeOTNotes"));
					}else{
						bean.setRhTypingDescOt(null);
					}
					bean.setRhTypingOt(request.getParameter("rhTypeOT"));
				}
				if(request.getParameter("bloodProductOT")!=null && !request.getParameter("bloodProductOT").equals("")){
					if(!request.getParameter("bloodProductOT").equalsIgnoreCase("No")){
						bean.setBldProductsReservedDescOt(request.getParameter("bloodProductOTNotes"));
					}else{
						bean.setBldProductsReservedDescOt(null);
					}
					bean.setBldProductsReservedOt(request.getParameter("bloodProductOT"));
				}
				if(request.getParameter("frozenOT")!=null && !request.getParameter("frozenOT").equals("")){
					if(!request.getParameter("frozenOT").equalsIgnoreCase("No")){
						bean.setFrozenBiopsyReqDescOt(request.getParameter("frozenOTNotes"));
					}else{
						bean.setFrozenBiopsyReqDescOt(null);
					}
					bean.setFrozenBiopsyReqOt(request.getParameter("frozenOT"));
				}
				if(request.getParameter("radiologyOT")!=null && !request.getParameter("radiologyOT").equals("")){
					if(!request.getParameter("radiologyOT").equalsIgnoreCase("No")){
						bean.setRadiologyFilmsReqDescOt(request.getParameter("radiologyOTNotes"));
					}else{
						bean.setRadiologyFilmsReqDescOt(null);
					}
					bean.setRadiologyFilmsReqOt(request.getParameter("radiologyOT"));
				}
				if(request.getParameter("painScoreOT")!=null && !request.getParameter("painScoreOT").equals("")){
					if(!request.getParameter("painScoreOT").equalsIgnoreCase("0")){
						bean.setPainScoreDescOt(request.getParameter("painScoreOTNotes"));
					}else{
						bean.setPainScoreDescOt(null);
					}
					bean.setPainScoreOt(request.getParameter("painScoreOT"));
				}
				if(request.getParameter("surProfileOT")!=null && !request.getParameter("surProfileOT").equals("")){
					if(!request.getParameter("surProfileOT").equalsIgnoreCase("Done")){
						bean.setSurgicalProfileDescOt(request.getParameter("surProfileOTNotes"));
					}else{
						bean.setSurgicalProfileDescOt(null);
					}
					bean.setSurgicalProfileOt(request.getParameter("surProfileOT"));
				}
				if(user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1078){
					bean.setIsOtNurse("1");
					bean.setGeneratedBy(genBy);
					Date date	=	new Date();
					bean.setGeneratedDate(date);
					int id=otWorklistTbl.getOtWorklistId();
					
					if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
						bean.setOtSignOff("1");
						if(bean.getPreOpChecklistId()!=null){
							updateFlag	=	util.update(bean);
						}else{
							updateFlag	=	util.save(bean);
						}
						if(updateFlag){
							util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPreOpChecklist", "1");
							request.setAttribute("status","Pre Operative Checklist Successfully Saved.");
						}else{
							request.setAttribute("status","Failure in Saving Notes.");
						}
					}else{
						bean.setOtSignOff("0");
						if(bean.getPreOpChecklistId()!=null){
							updateFlag	=	util.update(bean);
						}else{
							updateFlag	=	util.save(bean);
						}
						request.setAttribute("status","Pre Operative Checklist Successfully Recorded.");
					}
				}
			}
			
			return mapping.findForward("displayPreOpChecklist");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	// Post Operative CheckList
	public ActionForward displayPostOpCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PostOpChecklistTbl> list	=	dao.getPostOpCheckList(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PostOpChecklistTbl>	it	=	list.iterator();
						while(it.hasNext()) {
							PostOpChecklistTbl vo			=	(PostOpChecklistTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPostOpChecklist");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}	
	public ActionForward savePostOPCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PostOpChecklistTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPostOpChecklist");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PostOpChecklistTbl)util.getObject("PostOpChecklistTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PostOpChecklistTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
					if(!request.getParameter("temp").equalsIgnoreCase("Normal")){
						bean.setTempDesc(request.getParameter("tempNotes"));
					}else{
						bean.setTempDesc(null);
					}
					bean.setTemp(request.getParameter("temp"));
				}else{
					bean.setTemp(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					if(!request.getParameter("pulse").equalsIgnoreCase("Normal")){
						bean.setPulseDesc(request.getParameter("pulseNotes"));
					}else{
						bean.setPulseDesc(null);
					}
					bean.setPulse(request.getParameter("pulse"));
				}else{
					bean.setPulse(null);
				}
				if(request.getParameter("respRate")!=null && !request.getParameter("respRate").equals("")){
					if(!request.getParameter("respRate").equalsIgnoreCase("Normal")){
						bean.setRespRateDesc(request.getParameter("respRateNotes"));
					}else{
						bean.setRespRateDesc(null);
					}
					bean.setRespRate(request.getParameter("respRate"));
				}else{
					bean.setRespRate(null);
				}
				if(request.getParameter("bp")!=null && !request.getParameter("bp").equals("")){
					if(!request.getParameter("bp").equalsIgnoreCase("Normal")){
						bean.setBpDesc(request.getParameter("bpNotes"));
					}else{
						bean.setBpDesc(null);
					}
					bean.setBp(request.getParameter("bp"));
				}else{
					bean.setBp(null);
				}
				if(request.getParameter("antibiotics")!=null && !request.getParameter("antibiotics").equals("")){
					if(!request.getParameter("antibiotics").equalsIgnoreCase("No")){
						bean.setPreOpAntibioticsGivenDesc(request.getParameter("antibioticsNotes"));
					}else{
						bean.setPreOpAntibioticsGivenDesc(null);
					}
					bean.setPreOpAntibioticsGiven(request.getParameter("antibiotics"));
				}else{
					bean.setPreOpAntibioticsGiven(null);
				}
				if(request.getParameter("anesthesiaType")!=null && !request.getParameter("anesthesiaType").equals("")){
					bean.setTypeOfAnesthesia(request.getParameter("anesthesiaType"));
				}else{
					bean.setTypeOfAnesthesia(null);
				}
				if(request.getParameter("conciousness")!=null && !request.getParameter("conciousness").equals("")){
					bean.setConciousness(request.getParameter("conciousness"));
				}else{
					bean.setConciousness(null);
				}
				if(request.getParameter("etTube")!=null && !request.getParameter("etTube").equals("")){
					bean.setEtTube(request.getParameter("etTube"));
				}else{
					bean.setEtTube(null);
				}
				if(request.getParameter("o2Suppli")!=null && !request.getParameter("o2Suppli").equals("")){
					if(!request.getParameter("o2Suppli").equalsIgnoreCase("Nil")){
						bean.setO2SupplimentDesc(request.getParameter("o2SuppliNotes"));
					}else{
						bean.setO2SupplimentDesc(null);
					}
					bean.setO2Suppliment(request.getParameter("o2Suppli"));
				}else{
					bean.setO2Suppliment(null);
				}
				if(request.getParameter("airway")!=null && !request.getParameter("airway").equals("")){
					if(!request.getParameter("airway").equalsIgnoreCase("Patent")){
						bean.setAirwayDesc(request.getParameter("airwayNotes"));
					}else{
						bean.setAirwayDesc(null);
					}
					bean.setAirway(request.getParameter("airway"));
				}else{
					bean.setAirway(null);
				}
				if(request.getParameter("ivFluid")!=null && !request.getParameter("ivFluid").equals("")){
					if(!request.getParameter("ivFluid").equalsIgnoreCase("Nil")){
						bean.setIvFluidDesc(request.getParameter("ivFluidNotes"));
					}else{
						bean.setIvFluidDesc(null);
					}
					bean.setIvFluid(request.getParameter("ivFluid"));
				}else{
					bean.setIvFluid(null);
				}
				if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equals("")){
					if(!request.getParameter("painScore").equalsIgnoreCase("0")){
						bean.setPainScoreDesc(request.getParameter("painScoreNotes"));
					}else{
						bean.setPainScoreDesc(null);
					}
					bean.setPainScore(request.getParameter("painScore"));
				}else{
					bean.setPainScore(null);
				}
				if(request.getParameter("drain")!=null && !request.getParameter("drain").equals("")){
					if(!request.getParameter("drain").equalsIgnoreCase("Absent")){
						bean.setDrainsOrTubesDesc(request.getParameter("drainNotes"));
					}else{
						bean.setDrainsOrTubesDesc(null);
					}
					bean.setDrainsOrTubes(request.getParameter("drain"));
				}else{
					bean.setDrainsOrTubes(null);
				}
				if(request.getParameter("foleys")!=null && !request.getParameter("foleys").equals("")){
					if(!request.getParameter("foleys").equalsIgnoreCase("Absent")){
						bean.setFoleysCatheterDesc(request.getParameter("foleysNotes"));
					}else{
						bean.setFoleysCatheterDesc(null);
					}
					bean.setFoleysCatheter(request.getParameter("foleys"));
				}else{
					bean.setFoleysCatheter(null);
				}
				if(request.getParameter("skinIntact")!=null && !request.getParameter("skinIntact").equals("")){
					if(!request.getParameter("skinIntact").equalsIgnoreCase("Yes")){
						bean.setSkinIntactDesc(request.getParameter("skinIntactNotes"));
					}else{
						bean.setSkinIntactDesc(null);
					}
					bean.setSkinIntact(request.getParameter("skinIntact"));
				}else{
					bean.setSkinIntact(null);
				}
				if(request.getParameter("analgesics")!=null && !request.getParameter("analgesics").equals("")){
					if(!request.getParameter("analgesics").equalsIgnoreCase("Not Given")){
						bean.setPostOpAnalgesicsDesc(request.getParameter("analgesicsNotes"));
					}else{
						bean.setPostOpAnalgesicsDesc(null);
					}
					bean.setPostOpAnalgesics(request.getParameter("analgesics"));
				}else{
					bean.setPostOpAnalgesics(null);
				}
				if(request.getParameter("epidural")!=null && !request.getParameter("epidural").equals("")){
					if(!request.getParameter("epidural").equalsIgnoreCase("Absent")){
						bean.setEpiduralCatheterDesc(request.getParameter("epiduralNotes"));
					}else{
						bean.setEpiduralCatheterDesc(null);
					}
					bean.setEpiduralCatheter(request.getParameter("epidural"));
				}else{
					bean.setEpiduralCatheter(null);
				}
				
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPostOpChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpChecklist", "1");
						request.setAttribute("status","Post Operative Checklist Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPostOpChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpChecklist", "0");
					}
					request.setAttribute("status","Post Operative Checklist Successfully Recorded.");
				}
				return mapping.findForward("displayPostOpChecklist");
			}else{
				request.setAttribute("status","Post Operative Checklist Already Saved.");
				return mapping.findForward("displayPostOpChecklist");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Pre Anaesthesia Notes
	public ActionForward displayPreAnesNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String category = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PreAnesthesiaNotesTbl> list	=	dao.getPreAnesthesiaNotes(otWorklistId);//otRequestId
					if(list!=null && list.size()>0){
						Iterator<PreAnesthesiaNotesTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							PreAnesthesiaNotesTbl vo			=	(PreAnesthesiaNotesTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtRequestDetailsTbl> otlist		=	dao.getOtRequestDetails(otWorklistId);
				Iterator<OtRequestDetailsTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtRequestDetailsTbl vo1					=	(OtRequestDetailsTbl) it1.next();
					OtShedulingTbl otShedule = (OtShedulingTbl)util.getObjectWithTwoConditions("OtShedulingTbl", "otRequestDetailsTbl.otRequestId", otWorklistId, "status", "Booked");
				    if(otShedule!=null){
				    	FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",otShedule.getEpisodeDetailsTbl().getEpisodeId() , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					    vo1.setEpisodeId(otShedule.getEpisodeDetailsTbl().getEpisodeId());
					    vo1.setOtSchedulingId(otShedule.getOtShedulingId());
					    request.setAttribute("otSheduleBean", otShedule);
				    }
				    request.setAttribute("otBean", vo1);
				    
				    if(otShedule != null){
				    	category = util.getPatientPayerType(otShedule.getPatientDetailsTbl().getPatientId(), otShedule.getEpisodeDetailsTbl().getEpisodeId());	
				    }
				}
				otlist.clear();
			}
			request.setAttribute("patientCategory", category);
			return mapping.findForward("displayPreAnesNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward savePreAnaesthesiaNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PreAnesthesiaNotesTbl bean					=	null;
		OtRequestDetailsTbl otRequestDetailsTbl		=	new OtRequestDetailsTbl();
		HttpSession session							=	request.getSession(false);
		boolean updateFlag							=	false;
		try{
			ArrayList<PreAnesthesiaNotesTbl> list	=	dao.getPreAnesthesiaNotesAfterSignOff(request.getParameter("otWorklistId").toString());//otRequestId
			if(list!=null && list.size()>0){
				request.setAttribute("status","Pre Anaesthesia Notes Already Saved.");
				list.clear();
				return mapping.findForward("displayPreAnesNotes");
			}else{
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PreAnesthesiaNotesTbl)util.getObject("PreAnesthesiaNotesTbl", "otRequestDetailsTbl.otRequestId", request.getParameter("otWorklistId"), 0, 0);
					if(bean==null){
						bean	=	new PreAnesthesiaNotesTbl();
					}
					otRequestDetailsTbl.setOtRequestId(request.getParameter("otWorklistId"));
					bean.setOtRequestDetailsTbl(otRequestDetailsTbl);
				}
				if(request.getParameter("opDiag")!=null && !request.getParameter("opDiag").equals("")){
					String opDiag =request.getParameter("opDiag");
                    String newcom=opDiag.replaceAll("\n", "");
					bean.setOperativeDiagnosis(newcom);
				}else{
					bean.setOperativeDiagnosis(null);
				}
				if(request.getParameter("proc")!=null && !request.getParameter("proc").equals("")){
					bean.setProcedures(request.getParameter("proc"));
				}else{
					bean.setProcedures(null);
				}
				if(request.getParameter("allergy")!=null && !request.getParameter("allergy").equals("")){
					String allergy =request.getParameter("allergy");
                    String newcom=allergy.replaceAll("\n", "");
					bean.setAllergies(newcom);
				}else{
					bean.setAllergies(null);
				}
				if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
					bean.setTemp(Double.parseDouble(request.getParameter("temp")));
				}else{
					bean.setTemp(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulse(Double.parseDouble(request.getParameter("pulse")));
				}else{
					bean.setPulse(null);
				}
				if(request.getParameter("respRate")!=null && !request.getParameter("respRate").equals("")){
					bean.setRespRate(Double.parseDouble(request.getParameter("respRate")));
				}else{
					bean.setRespRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBp(Double.parseDouble(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Long.parseLong(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("height")!=null && !request.getParameter("height").equals("")){
					bean.setHeight(Double.parseDouble(request.getParameter("height")));
				}else{
					bean.setHeight(null);
				}
				if(request.getParameter("weight")!=null && !request.getParameter("weight").equals("")){
					bean.setWeight(Double.parseDouble(request.getParameter("weight")));
				}else{
					bean.setWeight(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Double.parseDouble(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("smoking")!=null && !request.getParameter("smoking").equals("")){
					bean.setSmoking("1");
				}else{
					bean.setSmoking("0");
				}
				if(request.getParameter("drugsUse")!=null && !request.getParameter("drugsUse").equals("")){
					bean.setDrugUse("1");
				}else{
					bean.setDrugUse("0");
				}
				if(request.getParameter("alcohol")!=null && !request.getParameter("alcohol").equals("")){
					bean.setAlcohol("1");
				}else{
					bean.setAlcohol("0");
				}
				if(request.getParameter("specifySH")!=null && !request.getParameter("specifySH").equals("")){
					bean.setSpecify(request.getParameter("specifySH"));
				}else{
					bean.setSpecify(null);
				}
				if(request.getParameter("cardio")!=null && !request.getParameter("cardio").equals("")){
					String values[] 				=	request.getParameterValues("cardio");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setCardiovascularSys(msg);
					}   	
				}else{
					bean.setCardiovascularSys(null);
				}
				if(request.getParameter("cardioNotes")!=null && !request.getParameter("cardioNotes").equals("")){
					String cardioNotes =request.getParameter("cardioNotes");
                    String newcom=cardioNotes.replaceAll("\n", "");
					bean.setCardiovascularSysRemarks(newcom);
				}else{
					bean.setCardiovascularSysRemarks(null);
				}
				if(request.getParameter("gastro")!=null && !request.getParameter("gastro").equals("")){
					String values[] 				=	request.getParameterValues("gastro");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setGastrointestinalSystem(msg);
					} 
				}else{
					bean.setGastrointestinalSystem(null);
				}
				if(request.getParameter("gastroNotes")!=null && !request.getParameter("gastroNotes").equals("")){
					String gastroNotes =request.getParameter("gastroNotes");
                    String newcom=gastroNotes.replaceAll("\n", "");
					bean.setGastrointestinalSysRemarks(newcom);
				}else{
					bean.setGastrointestinalSysRemarks(null);
				}
				if(request.getParameter("respSys")!=null && !request.getParameter("respSys").equals("")){
					String values[] 				=	request.getParameterValues("respSys");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setRespiratorySys(msg);
					} 
				}else{
					bean.setRespiratorySys(null);
				}
				if(request.getParameter("respSysNotes")!=null && !request.getParameter("respSysNotes").equals("")){
					String respSysNotes =request.getParameter("respSysNotes");
                    String newcom=respSysNotes.replaceAll("\n", "");
					bean.setRespiratorySysRemarks(newcom);
				}else{
					bean.setRespiratorySysRemarks(null);
				}
				if(request.getParameter("muscSys")!=null && !request.getParameter("muscSys").equals("")){
					String values[] 				=	request.getParameterValues("muscSys");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setMuscleSkeletonSys(msg);
					} 
				}else{
					bean.setMuscleSkeletonSys(null);
				}
				if(request.getParameter("muscSysNotes")!=null && !request.getParameter("muscSysNotes").equals("")){
					String muscSysNotes =request.getParameter("muscSysNotes");
                    String newcom=muscSysNotes.replaceAll("\n", "");
					bean.setMuscleSkeletonSysRemarks(newcom);
				}else{
					bean.setMuscleSkeletonSysRemarks(null);
				}
				if(request.getParameter("geniSys")!=null && !request.getParameter("geniSys").equals("")){
					String values[] 				=	request.getParameterValues("geniSys");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setGenitourinarySys(msg);
					} 
				}else{
					bean.setGenitourinarySys(null);
				}
				if(request.getParameter("geniSysNotes")!=null && !request.getParameter("geniSysNotes").equals("")){
					String geniSysNotes =request.getParameter("geniSysNotes");
                    String newcom=geniSysNotes.replaceAll("\n", "");
					bean.setGenitourinarySysRemarks(newcom);
				}else{
					bean.setGenitourinarySysRemarks(null);
				}
				if(request.getParameter("centralSys")!=null && !request.getParameter("centralSys").equals("")){
					String values[] 				=	request.getParameterValues("centralSys");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setCentralNervousSys(msg);
					} 
				}else{
					bean.setCentralNervousSys(null);
				}
				if(request.getParameter("centralSysNotes")!=null && !request.getParameter("centralSysNotes").equals("")){
					String centralSysNotes =request.getParameter("centralSysNotes");
                    String newcom=centralSysNotes.replaceAll("\n", "");
					bean.setCentralNervousSysRemarks(newcom);
				}else{
					bean.setCentralNervousSysRemarks(null);
				}
				if(request.getParameter("endocrineSys")!=null && !request.getParameter("endocrineSys").equals("")){
					String values[] 				=	request.getParameterValues("endocrineSys");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setEndocrineSystem(msg);
					} 
				}else{
					bean.setEndocrineSystem(null);
				}
				if(request.getParameter("endocrineSysNotes")!=null && !request.getParameter("endocrineSysNotes").equals("")){
					String endocrineSysNotes =request.getParameter("endocrineSysNotes");
                    String newcom=endocrineSysNotes.replaceAll("\n", "");
					bean.setEndocrineSystemRemarks(newcom);
				}else{
					bean.setEndocrineSystemRemarks(null);
				}
				
				if(request.getParameter("medHistory")!=null && !request.getParameter("medHistory").equals("")){
					String medHistory =request.getParameter("medHistory");
                    String newcom=medHistory.replaceAll("\n", "");
					bean.setOtherMedicalHistory(newcom);
				}else{
					bean.setOtherMedicalHistory(null);
				}
				if(request.getParameter("medication")!=null && !request.getParameter("medication").equals("")){
					String values[] 				=	request.getParameterValues("medication");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setMedicationDesc(msg);
					}
				}else{
					bean.setMedicationDesc(null);
				}
				if(request.getParameter("medicationNotes")!=null && !request.getParameter("medicationNotes").equals("")){
					String medicationNotes =request.getParameter("medicationNotes");
                    String newcom=medicationNotes.replaceAll("\n", "");
					bean.setMedicationRemarks(newcom);
				}else{
					bean.setMedicationRemarks(null);
				}
				if(request.getParameter("prevAnesthetics")!=null && !request.getParameter("prevAnesthetics").equals("")){
					String values[] 				=	request.getParameterValues("prevAnesthetics");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setPrevAnestheticsDesc(msg);
					}
				}else{
					bean.setPrevAnestheticsDesc(null);
				}
				if(request.getParameter("prevAnestheticsNotes")!=null && !request.getParameter("prevAnestheticsNotes").equals("")){
					String prevAnestheticsNotes =request.getParameter("prevAnestheticsNotes");
                    String newcom=prevAnestheticsNotes.replaceAll("\n", "");
					bean.setPrevAnestheticsRemarks(newcom);
				}else{
					bean.setPrevAnestheticsRemarks(null);
				}
				if(request.getParameter("cns")!=null && !request.getParameter("cns").equals("")){
					String cns =request.getParameter("cns");
                    String newcom=cns.replaceAll("\n", "");
					bean.setCns(newcom);
				}else{
					bean.setCvs(null);
				}
				if(request.getParameter("cvs")!=null && !request.getParameter("cvs").equals("")){
					String cvs =request.getParameter("cvs"); //ashok
                    String newcom=cvs.replaceAll("\n", "");
					bean.setCvs(newcom);
				}else{
					bean.setCvs(null);
				}
				if(request.getParameter("rs")!=null && !request.getParameter("rs").equals("")){
					String rs =request.getParameter("rs");
                    String newcom=rs.replaceAll("\n", "");
					bean.setRs(newcom);
				}else{
					bean.setRs(null);
				}
				if(request.getParameter("gi")!=null && !request.getParameter("gi").equals("")){
					String gi =request.getParameter("gi");
                    String newcom=gi.replaceAll("\n", "");
					bean.setGi(newcom);
				}else{
					bean.setGi(null);
				}
				if(request.getParameter("gu")!=null && !request.getParameter("gu").equals("")){
					String gu =request.getParameter("gu");
                    String newcom=gu.replaceAll("\n", "");
					bean.setGu(newcom);
				}else{
					bean.setGu(null);
				}
				if(request.getParameter("endoSys")!=null && !request.getParameter("endoSys").equals("")){
					String endoSys =request.getParameter("endoSys");
                    String newcom=endoSys.replaceAll("\n", "");
					bean.setPhyEndocrineSys(newcom);
				}else{
					bean.setPhyEndocrineSys(null);
				}
				if(request.getParameter("others")!=null && !request.getParameter("others").equals("")){
					String others =request.getParameter("others");
                    String newcom=others.replaceAll("\n", "");
					bean.setOthers(newcom);
				}else{
					bean.setOthers(null);
				}
				if(request.getParameter("airway")!=null && !request.getParameter("airway").equals("")){
					String values[] 				=	request.getParameterValues("airway");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setAirwayDesc(msg);
					}
				}else{
					bean.setAirwayDesc(null);
				}
				if(request.getParameter("airwayNotes")!=null && !request.getParameter("airwayNotes").equals("")){
					String airwayNotes =request.getParameter("airwayNotes");
                    String newcom=airwayNotes.replaceAll("\n", "");
					bean.setAirwayRemarks(newcom);
				}else{
					bean.setAirwayRemarks(null);
				}
				/*Added By Anil*/
				if(request.getParameter("spine")!=null && !request.getParameter("spine").equals("")){
					String values[] 				=	request.getParameterValues("spine");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setSpineDesc(msg);
					}
				}else{
					bean.setSpineDesc(null);
				}
				if(request.getParameter("spineNotes")!=null && !request.getParameter("spineNotes").equals("")){
					String spineNotes =request.getParameter("spineNotes");
                    String newcom=spineNotes.replaceAll("\n", "");
					bean.setSpineRemarks(newcom);
				}else{
					bean.setSpineRemarks(null);
				}
				/*End Added By Anil*/
				if(request.getParameter("cardiac")!=null && !request.getParameter("cardiac").equals("")){
					String values[] 				=	request.getParameterValues("cardiac");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setCardiacDesc(msg);
					}
				}else{
					bean.setCardiacDesc(null);
				}
				if(request.getParameter("cardiacNotes")!=null && !request.getParameter("cardiacNotes").equals("")){
					String cardiacNotes =request.getParameter("cardiacNotes");
                    String newcom=cardiacNotes.replaceAll("\n", "");
					bean.setCardiacRemarks(newcom);
				}else{
					bean.setCardiacRemarks(null);
				}
				if(request.getParameter("lungs")!=null && !request.getParameter("lungs").equals("")){
					String values[] 				=	request.getParameterValues("lungs");
					String msg						=	"";
					if(values.length > 0) {
					   	for(int i=0;i<values.length;i++) {
					   		if(i==0){
					   			msg		=	values[i];
					   		}else{
					   			msg		=	msg	+","+ values[i];
					   		}
					   	}
					   	bean.setLungsDesc(msg);
					}
				}else{
					bean.setLungsDesc(null);
				}
				if(request.getParameter("lungsNotes")!=null && !request.getParameter("lungsNotes").equals("")){
					String lungsNotes =request.getParameter("lungsNotes");
                    String newcom=lungsNotes.replaceAll("\n", "");
					bean.setLungsRemarks(newcom);
				}else{
					bean.setLungsRemarks(null);
				}
				if(request.getParameter("othersFindings")!=null && !request.getParameter("othersFindings").equals("")){
					String othersFindings =request.getParameter("othersFindings");
                    String newcom=othersFindings.replaceAll("\n", "");
					bean.setOtherFindings(newcom);
				}else{
					bean.setOtherFindings(null);
				}
				if(request.getParameter("lab")!=null && !request.getParameter("lab").equals("")){
					String lab =request.getParameter("lab");
                    String newcom=lab.replaceAll("\n", "");
					bean.setLaboratory(newcom);
				}else{
					bean.setLaboratory(null);
				}
				if(request.getParameter("radio")!=null && !request.getParameter("radio").equals("")){
					String radio =request.getParameter("radio");
                    String newcom=radio.replaceAll("\n", "");
					bean.setRadiology(newcom);
				}else{
					bean.setRadiology(null);
				}
				if(request.getParameter("dept")!=null && !request.getParameter("dept").equals("")){
					String dept =request.getParameter("dept");
                    String newcom=dept.replaceAll("\n", "");
					bean.setDepartmentResults(newcom);
				}else{
					bean.setDepartmentResults(null);
				}
				if(request.getParameter("treatment")!=null && !request.getParameter("treatment").equals("")){
					String treatment =request.getParameter("treatment");
                    String newcom=treatment.replaceAll("\n", "");
					bean.setTreatmentProcRes(newcom);
				}else{
					bean.setTreatmentProcRes(null);
				}
				if(request.getParameter("ptAdvise")!=null && !request.getParameter("ptAdvise").equals("")){
					bean.setPtAdvisedRegBt("1");
				}else{
					bean.setPtAdvisedRegBt("0");
				}
				if(request.getParameter("abts")!=null && !request.getParameter("abts").equals("")){
					bean.setAbtsForExcDon("1");
				}else{
					bean.setAbtsForExcDon("0");
				}
				if(request.getParameter("th")!=null && !request.getParameter("th").equals("")){
					bean.setTH("1");
				}else{
					bean.setTH("0");
				}
				if(request.getParameter("tc")!=null && !request.getParameter("tc").equals("")){
					bean.setTC("1");
				}else{
					bean.setTC("0");
				}
				if(request.getParameter("units")!=null && !request.getParameter("units").equals("")){
					bean.setUnits(request.getParameter("units"));
				}else{
					bean.setUnits(null);
				}
				if(request.getParameter("preMed")!=null && !request.getParameter("preMed").equals("")){
					String preMed =request.getParameter("preMed");
                    String newcom=preMed.replaceAll("\n", "");
					bean.setPreMedication(preMed);
				}else{
					bean.setPreMedication(null);
				}
				if(request.getParameter("npoStatus")!=null && !request.getParameter("npoStatus").equals("")){
					String npoStatus =request.getParameter("npoStatus");
                    String newcom=npoStatus.replaceAll("\n", "");
					bean.setNpoStatus(newcom);
				}else{
					bean.setNpoStatus(null);
				}
				if(request.getParameter("otherOrder")!=null && !request.getParameter("otherOrder").equals("")){
					String otherOrder =request.getParameter("otherOrder");
                    String newcom=otherOrder.replaceAll("\n", "");
					bean.setPreOpOthers(newcom);
				}else{
					bean.setPreOpOthers(null);
				}
				if(request.getParameter("general")!=null && !request.getParameter("general").equals("")){
					bean.setGeneral("1");
				}else{
					bean.setGeneral("0");
				}
				if(request.getParameter("regional")!=null && !request.getParameter("regional").equals("")){
					bean.setRegional("1");
				}else{
					bean.setRegional("0");
				}
				if(request.getParameter("mac")!=null && !request.getParameter("mac").equals("")){
					bean.setMac("1");
				}else{
					bean.setMac("0");
				}
				if(request.getParameter("spinal")!=null && !request.getParameter("spinal").equals("")){
					bean.setSpinal("1");
				}else{
					bean.setSpinal("0");
				}
				if(request.getParameter("epidural")!=null && !request.getParameter("epidural").equals("")){
					bean.setEpidural("1");
				}else{
					bean.setEpidural("0");
				}
				if(request.getParameter("local")!=null && !request.getParameter("local").equals("")){
					bean.setLocal("1");
				}else{
					bean.setLocal("0");
				}
				if(request.getParameter("pnb")!=null && !request.getParameter("pnb").equals("")){
					bean.setPnb("1");
				}else{
					bean.setPnb("0");
				}
				if(request.getParameter("othersAnesthesia")!=null && !request.getParameter("othersAnesthesia").equals("")){
					bean.setAnesOthers("1");
				}else{
					bean.setAnesOthers("0");
				}
				if(request.getParameter("specify")!=null && !request.getParameter("specify").equals("")){
					bean.setAnesSpecify(request.getParameter("specify"));
				}else{
					bean.setAnesSpecify(null);
				}
				if(request.getParameter("i")!=null && !request.getParameter("i").equals("")){
					bean.setAsaClassI("1");
				}else{
					bean.setAsaClassI("0");
				}
				if(request.getParameter("ii")!=null && !request.getParameter("ii").equals("")){
					bean.setAsaClassIi("1");
				}else{
					bean.setAsaClassIi("0");
				}
				if(request.getParameter("iii")!=null && !request.getParameter("iii").equals("")){
					bean.setAsaClassIii("1");
				}else{
					bean.setAsaClassIii("0");
				}
				if(request.getParameter("iv")!=null && !request.getParameter("iv").equals("")){
					bean.setAsaClassIv("1");
				}else{
					bean.setAsaClassIv("0");
				}
				if(request.getParameter("v")!=null && !request.getParameter("v").equals("")){
					bean.setAsaClassV("1");
				}else{
					bean.setAsaClassV("0");
				}
				if(request.getParameter("6E")!=null && !request.getParameter("6E").equals("")){
					bean.setAsaClass6e("1");
				}else{
					bean.setAsaClass6e("0");
				}
				if(request.getParameter("ventilate")!=null && !request.getParameter("ventilate").equals("") && request.getParameter("ventilate").equalsIgnoreCase("on")){
					bean.setVentilate("1");
				}else{
					bean.setVentilate("0");
				}
				if(request.getParameter("ansPlan")!=null && !request.getParameter("ansPlan").equals("")){
					bean.setAnaestehsiaPlanDisPt("1");
				}else{
					bean.setAnaestehsiaPlanDisPt("0");
				}
				if(request.getParameter("risk")!=null && !request.getParameter("risk").equals("")){
					bean.setRisksAndBenefitsDis("1");
				}else{
					bean.setRisksAndBenefitsDis("0");
				}
				if(request.getParameter("allQues")!=null && !request.getParameter("allQues").equals("")){
					bean.setAllQuestionsAns("1");
				}else{
					bean.setAllQuestionsAns("0");
				}
				if(request.getParameter("invasive")!=null && !request.getParameter("invasive").equals("")){
					bean.setInvasiveMonitExp("1");
				}else{
					bean.setInvasiveMonitExp("0");
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					String comments =request.getParameter("comments");
                    String newcom=comments.replaceAll("\n", "");
					bean.setComments(newcom);
				}else{
					bean.setComments(null);
				}
				// Added by Pallavi
				if(request.getParameter("htn")!=null && !request.getParameter("htn").equals("") && request.getParameter("htn").equalsIgnoreCase("on")){
					bean.setHtn("1");
				}else{
					bean.setHtn("0");
				}
				if(request.getParameter("dm")!=null && !request.getParameter("dm").equals("") &&request.getParameter("dm").equalsIgnoreCase("on") ){
					bean.setDm("1");
				}else{
					bean.setDm("0");
				}
				if(request.getParameter("cad")!=null && !request.getParameter("cad").equals("") && request.getParameter("cad").equalsIgnoreCase("on") ){
					bean.setCad("1");
				}else{
					bean.setCad("0");
				}
				if(request.getParameter("asthma")!=null && !request.getParameter("asthma").equals("") && request.getParameter("asthma").equalsIgnoreCase("on")){
					bean.setAsthma("1");
				}else{
					bean.setAsthma("0");
				}
				if(request.getParameter("epilepsy")!=null && !request.getParameter("epilepsy").equals("") && request.getParameter("epilepsy").equalsIgnoreCase("on")){
					bean.setEpilepsy("1");
				}else{
					bean.setEpilepsy("0");
				}
				if(request.getParameter("cva")!=null && !request.getParameter("cva").equals("") && request.getParameter("cva").equalsIgnoreCase("on")){
					bean.setCva("1");
				}else{
					bean.setCva("0");
				}
				if(request.getParameter("statusIcterus")!=null && !request.getParameter("statusIcterus").equals("") && request.getParameter("statusIcterus").equalsIgnoreCase("Yes")){
					bean.setIcterus("yes");
				}else if(request.getParameter("statusIcterus")!=null && !request.getParameter("statusIcterus").equals("") && request.getParameter("statusIcterus").equalsIgnoreCase("No")){
					bean.setIcterus("no");
				}
				if(request.getParameter("statusPallor")!=null && !request.getParameter("statusPallor").equals("") && request.getParameter("statusPallor").equalsIgnoreCase("Yes")){
					bean.setPallor("yes");
				}else if(request.getParameter("statusPallor")!=null && !request.getParameter("statusPallor").equals("") && request.getParameter("statusPallor").equalsIgnoreCase("No")){
					bean.setPallor("no");
				}
				if(request.getParameter("statusLymphadenopathy")!=null && !request.getParameter("statusLymphadenopathy").equals("") && request.getParameter("statusLymphadenopathy").equalsIgnoreCase("Yes")){
					bean.setLymphadenopathy("yes");
				}else if(request.getParameter("statusLymphadenopathy")!=null && !request.getParameter("statusLymphadenopathy").equals("") && request.getParameter("statusLymphadenopathy").equalsIgnoreCase("No")){
					bean.setLymphadenopathy("no");
				}
				if(request.getParameter("statusEdema")!=null && !request.getParameter("statusEdema").equals("") && request.getParameter("statusEdema").equalsIgnoreCase("Yes")){
					bean.setEdema("yes");
				}else if(request.getParameter("statusEdema")!=null && !request.getParameter("statusEdema").equals("") && request.getParameter("statusEdema").equalsIgnoreCase("No")){
					bean.setEdema("no");
				}
				if(request.getParameter("statusa")!=null && !request.getParameter("statusa").equals("")){
					bean.setSga("a");
				}else if(request.getParameter("statusb")!=null && !request.getParameter("statusb").equals("")){
					bean.setSga("b");
				}else if(request.getParameter("statusc")!=null && !request.getParameter("statusc").equals("")){
					bean.setSga("c");
				}else{
					bean.setSga(null);
				}
				
				if(request.getParameter("wtloss")!=null && !request.getParameter("wtloss").equals("")){
					bean.setWeightLoss(request.getParameter("wtloss"));
				}else{
					bean.setWeightLoss(null);
				}
				if(request.getParameter("months")!=null && !request.getParameter("months").equals("")){
					bean.setMonths(request.getParameter("months"));
				}else{
					bean.setMonths(null);
				}
				if(request.getParameter("ecogStatus")!=null && !request.getParameter("ecogStatus").equals("")){
					bean.setEcogStatus(request.getParameter("ecogStatus"));
				}else{
					bean.setEcogStatus(null);
				}
				if(request.getParameter("airwayNotes1")!=null && !request.getParameter("airwayNotes1").equals("")){
					String airwayNotes1 =request.getParameter("airwayNotes1");
                    String newcom=airwayNotes1.replaceAll("\n", "");
					bean.setAirway(newcom);
				}else{
					bean.setAirway(null);
				}
				if(request.getParameter("investigations")!=null && !request.getParameter("investigations").equals("")){
					String investigations =request.getParameter("investigations");
                    String newcom=investigations.replaceAll("\n", "");
					bean.setInvestigations(newcom);
				}else{
					bean.setInvestigations(null);
				}
				if(request.getParameter("problems")!=null && !request.getParameter("problems").equals("")){
					String problems =request.getParameter("problems");
                    String newcom=problems.replaceAll("\n", "");
					bean.setProblems(newcom);
				}else{
					bean.setProblems(null);
				}
				if(request.getParameter("advice")!=null && !request.getParameter("advice").equals("")){
					String advice =request.getParameter("advice");
                    String newcom=advice.replaceAll("\n", "");
					bean.setAdvice(newcom);
				}else{
					bean.setAdvice(null);
				}
				if(request.getParameter("risks")!=null && !request.getParameter("risks").equals("")){
					String risks =request.getParameter("risks");
                    String newcom=risks.replaceAll("\n", "");
					bean.setRisksSpecificPatient(newcom);
				}else{
					bean.setRisksSpecificPatient(null);
				}
				if(request.getParameter("risksExp")!=null && !request.getParameter("risksExp").equals("")){
					bean.setRisksExplained(request.getParameter("risksExp"));
				}else{
					bean.setRisksExplained(null);
				}
				if(request.getParameter("anaesthesia")!=null && !request.getParameter("anaesthesia").equals("")){
					String anaesthesia =request.getParameter("anaesthesia");
                    String newcom=anaesthesia.replaceAll("\n", "");
					bean.setAnaesthesiaCarePlan(newcom);
				}else{
					bean.setAnaesthesiaCarePlan(null);
				}
				if(request.getParameter("statusAnaesthesia")!=null && !request.getParameter("statusAnaesthesia").equals("") && request.getParameter("statusAnaesthesia").equalsIgnoreCase("Yes")){
					bean.setAnaesthesiaRiskInformationGiven("yes");
				}else{
					bean.setAnaesthesiaRiskInformationGiven("no");
				}
				if(request.getParameter("statusConsent")!=null && !request.getParameter("statusConsent").equals("") && request.getParameter("statusConsent").equalsIgnoreCase("Yes")){
					bean.setConsentGiven("yes");
				}else{
					bean.setConsentGiven("no");
				}
				if(request.getParameter("telugu")!=null && !request.getParameter("telugu").equals("")){
					bean.setTelugu("1");
				}else{
					bean.setTelugu("0");
				}
				if(request.getParameter("english")!=null && !request.getParameter("english").equals("")){
					bean.setEnglish("1");
				}else{
					bean.setEnglish("0");
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					Date date1 = util.convertStringToDateFormat(request.getParameter("toDate"));
					bean.setDate(date1);
				}else{
					bean.setDate(null);
				}
				if(request.getParameter("startTime")!=null && !request.getParameter("startTime").equals("")){
					bean.setTime(request.getParameter("startTime"));
				}else{
					bean.setTime(null);
				}
				if(request.getParameter("doctorname")!=null && !request.getParameter("doctorname").equals("")){
					bean.setDoctorname(request.getParameter("doctorname"));
				}else{
					bean.setDoctorname(null);
				}
				if(request.getParameter("specificInevestigation")!=null && !request.getParameter("specificInevestigation").equals("")){
					String specificInevestigation =request.getParameter("specificInevestigation");
                    String newcom=specificInevestigation.replaceAll("\n", "");
					bean.setOtherspecificinvest(newcom);
				}else {
					bean.setOtherspecificinvest(null);
				}
				if(request.getParameter("inr")!=null && !request.getParameter("inr").equals("")){
					String inr =request.getParameter("inr");
                    String newcom=inr.replaceAll("\n", "");
					bean.setInr(newcom);
				}else{
					bean.setInr(null);
				}
				if(request.getParameter("ptt")!=null && !request.getParameter("ptt").equals("")){
					String ptt =request.getParameter("ptt");
                    String newcom=ptt.replaceAll("\n", "");
					bean.setPtt(newcom);
				}else{
					bean.setPtt(null);
				}
				if(request.getParameter("hb")!=null && !request.getParameter("hb").equals("")){
					bean.setHb(request.getParameter("hb"));
				}else{
					bean.setHb(null);
				}
				if(request.getParameter("wbc")!=null && !request.getParameter("wbc").equals("")){
					String wbc =request.getParameter("wbc");
                    String newcom=wbc.replaceAll("\n", "");
					bean.setWbc(newcom);
				}else{
					bean.setWbc(null);
				}
				if(request.getParameter("platelets")!=null && !request.getParameter("platelets").equals("")){
					String platelets =request.getParameter("platelets");
                    String newcom=platelets.replaceAll("\n", "");
					bean.setPlatelets(newcom);
				}else{
					bean.setPlatelets(null);
				}
				if(request.getParameter("bloodgroup")!=null && !request.getParameter("bloodgroup").equals("")){
					String bloodgroup =request.getParameter("bloodgroup");
                    String newcom=bloodgroup.replaceAll("\n", "");
                    bean.setBloodgroup(newcom);
				//	bean.setBloodgroup(request.getParameter("bloodgroup"));
				}else{
					bean.setBloodgroup(null);
				}
				if(request.getParameter("cue")!=null && !request.getParameter("cue").equals("")){
					String cue =request.getParameter("cue");
                    String newcom=cue.replaceAll("\n", "");
					bean.setCue(newcom);
				}else{
					bean.setCue(null);
				}
				if(request.getParameter("bloodurea")!=null && !request.getParameter("bloodurea").equals("")){
					String bloodurea =request.getParameter("bloodurea");
                    String newcom=bloodurea.replaceAll("\n", "");
					bean.setBloodurea(newcom);
				}else{
					bean.setBloodurea(null);
				}
				if(request.getParameter("serumcreatinine")!=null && !request.getParameter("serumcreatinine").equals("")){
					String serumcreatinine =request.getParameter("serumcreatinine");
                    String newcom=serumcreatinine.replaceAll("\n", "");
					bean.setSerumcreatinine(newcom);
				}else{
					bean.setSerumcreatinine(null);
				}
				if(request.getParameter("serumelectrolytes")!=null && !request.getParameter("serumelectrolytes").equals("")){
					String serumelectrolytes =request.getParameter("serumelectrolytes");
                    String newcom=serumelectrolytes.replaceAll("\n", "");
					bean.setSerumelectrolytes(newcom);
				}else{
					bean.setSerumelectrolytes(null);
				}
				if(request.getParameter("hbsag")!=null && !request.getParameter("hbsag").equals("")){
					String hbsag =request.getParameter("hbsag");
                    String newcom=hbsag.replaceAll("\n", "");
					bean.setHbsag(newcom);
				}else{
					bean.setHbsag(null);
				}
				if(request.getParameter("hiv")!=null && !request.getParameter("hiv").equals("")){
					String hiv =request.getParameter("hiv");
                    String newcom=hiv.replaceAll("\n", "");
					bean.setHiv(newcom);
				}else{
					bean.setHiv(null);
				}
				if(request.getParameter("hcv")!=null && !request.getParameter("hcv").equals("")){
					String hcv =request.getParameter("hcv");
                    String newcom=hcv.replaceAll("\n", "");
					bean.setHcv(newcom);
				}else{
					bean.setHcv(null);
				}
				if(request.getParameter("ecg")!=null && !request.getParameter("ecg").equals("")){
					String ecg =request.getParameter("ecg");
                    String newcom=ecg.replaceAll("\n", "");
					bean.setEcg(newcom);
				}else{
					bean.setEcg(null);
				}
				if(request.getParameter("echo")!=null && !request.getParameter("echo").equals("")){
					String echo =request.getParameter("echo");
                    String newcom=echo.replaceAll("\n", "");
					bean.setEcho(newcom);
				}else{
					bean.setEcho(null);
				}
				if(request.getParameter("lft")!=null && !request.getParameter("lft").equals("")){
					String lft =request.getParameter("lft");
                    String newcom=lft.replaceAll("\n", "");
					bean.setLft(newcom);
				}else{
					bean.setLft(null);
				}
				if(request.getParameter("tsh")!=null && !request.getParameter("tsh").equals("")){
					String tsh =request.getParameter("tsh");
                    String newcom=tsh.replaceAll("\n", "");
					bean.setTsh(newcom);
				}else{
					bean.setTsh(null);
				}
				if(request.getParameter("xraychest")!=null && !request.getParameter("xraychest").equals("")){
					bean.setXraychest(request.getParameter("xraychest"));
				}else{
					bean.setXraychest(null);
				}
				//pallavi
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPreAnesthesiaNotesId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						request.setAttribute("status","Pre Anaesthesia Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPreAnesthesiaNotesId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					request.setAttribute("status","Pre Anaesthesia Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPreAnesNotes");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Surgical Safety checkList
	
	public ActionForward displaySurgicalSafetyCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<SurgerySafetyChecklistTbl> list	=	dao.getSurgicalSafetyCheck(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<SurgerySafetyChecklistTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							SurgerySafetyChecklistTbl vo			=	(SurgerySafetyChecklistTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displaySurSafety");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}	
	
	public ActionForward saveSurgicalSafetyCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		SurgerySafetyChecklistTbl bean				=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isSurgSafChecklist");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(SurgerySafetyChecklistTbl)util.getObject("SurgerySafetyChecklistTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new SurgerySafetyChecklistTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("patConfirm")!=null && !request.getParameter("patConfirm").equals("")){
					bean.setPatientConfirmed(request.getParameter("patConfirm"));
				}else{
					bean.setPatientConfirmed(null);
				}
				if(request.getParameter("siteMark")!=null && !request.getParameter("siteMark").equals("")){
					bean.setSiteMarked(request.getParameter("siteMark"));
				}else{
					bean.setSiteMarked(null);
				}
				if(request.getParameter("machineCheck")!=null && !request.getParameter("machineCheck").equals("")){
					bean.setAnesMachineMedChk(request.getParameter("machineCheck"));
				}else{
					bean.setAnesMachineMedChk(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setIsPulseOximeter(request.getParameter("pulse"));
				}else{
					bean.setIsPulseOximeter(null);
				}
				if(request.getParameter("allergy")!=null && !request.getParameter("allergy").equals("")){
					bean.setKnownPatientAllergy(request.getParameter("allergy"));
				}else{
					bean.setKnownPatientAllergy(null);
				}
				if(request.getParameter("airway")!=null && !request.getParameter("airway").equals("")){
					bean.setAirwayRisk(request.getParameter("airway"));
				}else{
					bean.setAirwayRisk(null);
				}
				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					bean.setAnesRemarks(request.getParameter("remarks"));
				}else{
					bean.setAnesRemarks(null);
				}
				
				if(request.getParameter("teamCnfrm")!=null && !request.getParameter("teamCnfrm").equals("")){
					bean.setSkinIncisionTeamIntro(request.getParameter("teamCnfrm"));
				}else{
					bean.setSkinIncisionTeamIntro(null);
				}
				if(request.getParameter("patCnfrm")!=null && !request.getParameter("patCnfrm").equals("")){
					bean.setSkinIncisionPatConfirm(request.getParameter("patCnfrm"));
				}else{
					bean.setSkinIncisionPatConfirm(null);
				}
				if(request.getParameter("antibiotic")!=null && !request.getParameter("antibiotic").equals("")){
					bean.setAntibioticProphylaxisGiven(request.getParameter("antibiotic"));
				}else{
					bean.setAntibioticProphylaxisGiven(null);
				}
				if(request.getParameter("remarks1")!=null && !request.getParameter("remarks1").equals("")){
					bean.setSkinIncisionRemarks(request.getParameter("remarks1"));
				}else{
					bean.setSkinIncisionRemarks(null);
				}
				
				if(request.getParameter("criticalStep")!=null && !request.getParameter("criticalStep").equals("")){
					bean.setCriticalRoutineSteps(request.getParameter("criticalStep"));
				}else{
					bean.setCriticalRoutineSteps(null);
				}
				if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
					bean.setCauseTimeTaken(request.getParameter("time"));
				}else{
					bean.setCauseTimeTaken(null);
				}
				if(request.getParameter("bloodLoss")!=null && !request.getParameter("bloodLoss").equals("")){
					bean.setAnticipatedBloodLoss(request.getParameter("bloodLoss"));
				}else{
					bean.setAnticipatedBloodLoss(null);
				}
				
				if(request.getParameter("patConcerns")!=null && !request.getParameter("patConcerns").equals("")){
					bean.setPatientSpecificConcerns(request.getParameter("patConcerns"));
				}else{
					bean.setPatientSpecificConcerns(null);
				}
				if(request.getParameter("sterility")!=null && !request.getParameter("sterility").equals("")){
					bean.setSterilityConfirmed("1");
				}else{
					bean.setSterilityConfirmed("0");
				}
				if(request.getParameter("equipIssue")!=null && !request.getParameter("equipIssue").equals("")){
					bean.setEquipmentIssues("1");
				}else{
					bean.setEquipmentIssues("0");
				}
				if(request.getParameter("imgDisp")!=null && !request.getParameter("imgDisp").equals("")){
					bean.setEssentialMappingDisplayed("1");
				}else{
					bean.setEssentialMappingDisplayed("0");
				}
				if(request.getParameter("name")!=null && !request.getParameter("name").equals("")){
					bean.setProcedureName("1");
				}else{
					bean.setProcedureName("0");
				}
				if(request.getParameter("count")!=null && !request.getParameter("count").equals("")){
					bean.setCountsInstruments("1");
				}else{
					bean.setCountsInstruments("0");
				}
				if(request.getParameter("specLabel")!=null && !request.getParameter("specLabel").equals("")){
					bean.setSpecimenLabelling("1");
				}else{
					bean.setSpecimenLabelling("0");
				}
				if(request.getParameter("equiProblm")!=null && !request.getParameter("equiProblm").equals("")){
					bean.setEquipmentPrblmsAddressed("1");
				}else{
					bean.setEquipmentPrblmsAddressed("0");
				}
				if(request.getParameter("recoveryConcern")!=null && !request.getParameter("recoveryConcern").equals("")){
					bean.setKeyConcernsRecovMgmnt(request.getParameter("recoveryConcern"));
				}else{
					bean.setKeyConcernsRecovMgmnt(null);
				}
				if(request.getParameter("remarks2")!=null && !request.getParameter("remarks2").equals("")){
					bean.setOrRemarks(request.getParameter("remarks2"));
				}else{
					bean.setOrRemarks(null);
				}

				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getSurgerySafetyChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isSurgSafChecklist", "1");
						request.setAttribute("status","Surgical Safety Checklist Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getSurgerySafetyChecklistId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isSurgSafChecklist", "0");
					}
					request.setAttribute("status","Surgical Safety Checklist Successfully Recorded.");
				}
				return mapping.findForward("displaySurSafety");
			}else{
				request.setAttribute("status","Surgical Safety Checklist Already Saved.");
				return mapping.findForward("displaySurSafety");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Pre Operative Nursing Notes
	
	public ActionForward displayPreOpNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PreOpNurNotesOtTbl> list	=	dao.getPreOpNurNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PreOpNurNotesOtTbl>	it	=	list.iterator();
						while(it.hasNext()) {
							PreOpNurNotesOtTbl vo			=	(PreOpNurNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPreOpNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}		
	public ActionForward savePreOPNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PreOpNurNotesOtTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPreOpNurNote");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PreOpNurNotesOtTbl)util.getObject("PreOpNurNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PreOpNurNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPreOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPreOpNurNote", "1");
						request.setAttribute("status","Pre Operative Nursing Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPreOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPreOpNurNote", "0");
					}
					request.setAttribute("status","Pre Operative Nursing Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPreOpNotes");
			}else{
				request.setAttribute("status","Pre Operative Nursing Notes Already Saved.");
				return mapping.findForward("displayPreOpNotes");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Intra Operative Nursing Notes
	
	public ActionForward displayIntraOpNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<IntraOpNurNotesOtTbl> list	=	dao.getIntraOpNurNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<IntraOpNurNotesOtTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							IntraOpNurNotesOtTbl vo			=	(IntraOpNurNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayIntraOpNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveIntraOPNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		IntraOpNurNotesOtTbl bean					=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isIntraOpNurNote");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(IntraOpNurNotesOtTbl)util.getObject("IntraOpNurNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new IntraOpNurNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
				
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getIntraOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isIntraOpNurNote", "1");
						request.setAttribute("status","Intra Operative Nursing Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getIntraOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isIntraOpNurNote", "0");
					}
					request.setAttribute("status","Intra Operative Nursing Notes Successfully Recorded.");
				}
				return mapping.findForward("displayIntraOpNotes");
			}else{
				request.setAttribute("status","Intra Operative Nursing Notes Already Saved");
				return mapping.findForward("displayIntraOpNotes");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Post Operative Nursing Notes
	
	public ActionForward displayPostOpNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PostOpNurNotesOtTbl> list	=	dao.getPostOpNurNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PostOpNurNotesOtTbl>	it	=	list.iterator();
						while(it.hasNext()) {
							PostOpNurNotesOtTbl vo			=	(PostOpNurNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPostOpNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}	
	
	public ActionForward savePostOPNursingNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PostOpNurNotesOtTbl bean					=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPostOpNurNote");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PostOpNurNotesOtTbl)util.getObject("PostOpNurNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PostOpNurNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
				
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPostOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpNurNote", "1");
						request.setAttribute("status","Post Operative Nursing Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPostOpNurNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpNurNote", "0");
					}
					request.setAttribute("status","Post Operative Nursing Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPostOpNotes");
			}else{
				request.setAttribute("status","Post Operative Nursing Notes Already Saved");
				return mapping.findForward("displayPostOpNotes");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Intra Operative Anesthesia Notes 
	public ActionForward displayIntraOpAnesthesiaNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<IntraOpAnesNotesOtTbl> list	=	dao.getIntraOpAnesNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<IntraOpAnesNotesOtTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							IntraOpAnesNotesOtTbl vo			=	(IntraOpAnesNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}	
				otlist.clear();
			}
			return mapping.findForward("displayIntraAnesNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveIntraOpAnesthesiaNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		IntraOpAnesNotesOtTbl bean					=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isIntraOpAnesNotes");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(IntraOpAnesNotesOtTbl)util.getObject("IntraOpAnesNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new IntraOpAnesNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getIntraOpAnesNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isIntraOpAnesNotes", "1");
						request.setAttribute("status","Intra Operative Anesthesia Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getIntraOpAnesNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isIntraOpAnesNotes", "0");
					}
					request.setAttribute("status","Intra Operative Anesthesia Notes Successfully Recorded.");
				}
				return mapping.findForward("displayIntraAnesNotes");
			}else{
				request.setAttribute("status","Intra Operative Anesthesia Notes Already Saved");
				return mapping.findForward("displayIntraAnesNotes");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Post Anesthesia Notes 
	public ActionForward displayPostAnesthesiaNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PostAnesNotesOtTbl> list	=	dao.getPostAnesNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PostAnesNotesOtTbl>	it	=	list.iterator();
						while(it.hasNext()) {
							PostAnesNotesOtTbl vo			=	(PostAnesNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPostAnesNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward savePostAnesthesiaNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PostAnesNotesOtTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPostAnesNotes");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PostAnesNotesOtTbl)util.getObject("PostAnesNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PostAnesNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPostAnesNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostAnesNotes", "1");
						request.setAttribute("status","Post Anesthesia Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPostAnesNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostAnesNotes", "0");
					}
					request.setAttribute("status","Post Anesthesia Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPostAnesNotes");
			}else{
				request.setAttribute("status","Post Anesthesia Notes Already Saved");
				return mapping.findForward("displayPostAnesNotes");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Pre Operative Notes
	
	public ActionForward displayPreOperativeNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PreOpNotesOtTbl> list	=	dao.getPreOpNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PreOpNotesOtTbl>	it	=	list.iterator();
						while(it.hasNext()) {
							PreOpNotesOtTbl vo			=	(PreOpNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPreOpNotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}		
	public ActionForward savePreOperativeNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PreOpNotesOtTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPreOpNote");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PreOpNotesOtTbl)util.getObject("PreOpNotesOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PreOpNotesOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPreOpNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPreOpNote", "1");
						request.setAttribute("status","Pre Operative Notes Successfully Saved");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPreOpNotesOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPreOpNote", "0");
					}
					request.setAttribute("status","Pre Operative Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPreOpNotes");
			}else{
				request.setAttribute("status","Pre Operative Notes Already Saved");
				return mapping.findForward("displayPreOpNotes");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Surgeon Notes
	
	
	public ActionForward displaySurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String genBy = "";
		String episodeId = "";
		HttpSession	session							=	request.getSession(false);
		UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		try{
			if(otWorklistId != null && otWorklistId != "") {
					if(request.getParameter("generatedBy")!=null && !request.getParameter("generatedBy").equals("")){
						genBy = request.getParameter("generatedBy");
					}else{
						genBy				=	user.getUserName()+"-";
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
					}
					ArrayList<SurgeonNotesOtTbl> list	=	dao.getSurgeonNotes(Integer.parseInt(otWorklistId),genBy);
					if(list!=null && list.size()>0){
						Iterator<SurgeonNotesOtTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							SurgeonNotesOtTbl vo			=	(SurgeonNotesOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				
			}
			return mapping.findForward("display");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}			
	
	public ActionForward saveSurgeonNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		SurgeonNotesOtTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 					=	new java.util.Date(serverTime);
		try{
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
			
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isSurgeonNote");
			if(availFlag){
				ArrayList<SurgeonNotesOtTbl> list	=	dao.getSurgeonNotesAfterSignOff(Integer.parseInt(request.getParameter("otWorklistId")),genBy);
				if(list!=null && list.size()>0){
					request.setAttribute("status","Surgeon Notes Already Saved");
					list.clear();
					return mapping.findForward("display");
				}
			}
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				bean	=	(SurgeonNotesOtTbl)util.getObjectWithTwoConditions("SurgeonNotesOtTbl", "otWorklistTbl.otWorklistId", request.getParameter("otWorklistId"), "generatedBy", genBy);
				if(bean==null){
					bean	=	new SurgeonNotesOtTbl();
				}
				otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
				bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
			}
			if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
				bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
			}
			if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
				bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
			}
			if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
				bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
			}
			if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
				bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
			}
			if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
				bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
			}
			if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
				bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
			}
			if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
				bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
			}
			if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
				bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				bean.setComments(request.getParameter("comments"));
			}else{
				bean.setComments(null);
			}
			if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
				bean.setDiagnosis(request.getParameter("diagnosis"));
			}else{
				bean.setDiagnosis(null);
			}
			if(request.getParameter("procedureDone")!=null && !request.getParameter("procedureDone").equals("")){
				bean.setProcedureDone(request.getParameter("procedureDone"));
			}else{
				bean.setProcedureDone(null);
			}
			if(request.getParameter("findings")!=null && !request.getParameter("findings").equals("")){
				bean.setFindings(request.getParameter("findings"));
			}else{
				bean.setFindings(null);
			}
			if(request.getParameter("operativeSteps")!=null && !request.getParameter("operativeSteps").equals("")){
				bean.setOperativeSteps(request.getParameter("operativeSteps"));
			}else{
				bean.setOperativeSteps(null);
			}
			
			bean.setGeneratedBy(genBy);
			//Date date	=	new Date();
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
				bean.setGeneratedDate(sdf.parse(request.getParameter("date")));
			}
			bean.setGeneratedTime(resultdate);
			//setting Flag for OtWorklistTbl
			int id=otWorklistTbl.getOtWorklistId();
			
			if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
				bean.setSignOff("1");
				if(bean.getSurgeonNotesOtId()!=null){
					updateFlag	=	util.update(bean);
				}else{
					updateFlag	=	util.save(bean);
				}
				if(updateFlag){
					util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isSurgeonNote", "1");
					request.setAttribute("status","Surgeon Notes Successfully Saved");
				}else{
					request.setAttribute("status","Failure in Saving Notes.");
				}
			}else{
				bean.setSignOff("0");
				if(bean.getSurgeonNotesOtId()!=null){
					updateFlag	=	util.update(bean);
				}else{
					updateFlag	=	util.save(bean);
					util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isSurgeonNoteRecorded", "0");
				}
				request.setAttribute("status","Surgeon Notes Successfully Recorded.");
			}
			return mapping.findForward("display");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Post Operative Notes
	public ActionForward displayPostOperativeNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		String episodeId = "";
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<PostOpOtTbl> list		=	dao.getPostOperativeNotes(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<PostOpOtTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							PostOpOtTbl vo				=	(PostOpOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					if(vo1!=null && vo1.getOtShedulingTbl()!=null && vo1.getOtShedulingTbl().getEpisodeDetailsTbl()!=null){
						episodeId = vo1.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId();
						FinancialDischargeTbl finance = (FinancialDischargeTbl)util.getObject("FinancialDischargeTbl", "episodeDetailsTbl.episodeId",episodeId , 0, 0);
						if(finance!=null){
							vo1.setFinanceDischargeDate(finance.getGeneratedTime());
						}
					}
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayPONotes");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward savePostOperativeNotes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		PostOpOtTbl bean							=	new PostOpOtTbl();
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isPostOpNote");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(PostOpOtTbl)util.getObject("PostOpOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new PostOpOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("hh")!=null && !request.getParameter("hh").equals("")){
					bean.setVitalHours(Integer.parseInt(request.getParameter("hh")));
				}else{
					bean.setVitalHours(null);
				}
				if(request.getParameter("mm")!=null && !request.getParameter("mm").equals("")){
					bean.setVitalMins(Integer.parseInt(request.getParameter("mm")));
				}else{
					bean.setVitalMins(null);
				}
				if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equals("")){
					bean.setHeartRate(Integer.parseInt(request.getParameter("heartRate")));
				}else{
					bean.setHeartRate(null);
				}
				if(request.getParameter("temperatureC")!=null && !request.getParameter("temperatureC").equals("")){
					bean.setTemperatureCel(Float.parseFloat(request.getParameter("temperatureC")));
				}else{
					bean.setTemperatureCel(null);
				}
				if(request.getParameter("pulse")!=null && !request.getParameter("pulse").equals("")){
					bean.setPulseRate(Integer.parseInt(request.getParameter("pulse")));
				}else{
					bean.setPulseRate(null);
				}
				if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equals("")){
					bean.setSpo2(Integer.parseInt(request.getParameter("spo2")));
				}else{
					bean.setSpo2(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespiratoryRate(Integer.parseInt(request.getParameter("respiration")));
				}else{
					bean.setRespiratoryRate(null);
				}
				if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equals("")){
					bean.setBpSbp(Integer.parseInt(request.getParameter("bloodPressureSBP")));
				}else{
					bean.setBpSbp(null);
				}
				if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equals("")){
					bean.setBpDbp(Integer.parseInt(request.getParameter("bloodPressureDBP")));
				}else{
					bean.setBpDbp(null);
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					bean.setComments(request.getParameter("comments"));
				}else{
					bean.setComments(null);
				}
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getPostOpOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpNote", "1");
						request.setAttribute("status","Post Operative Notes Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getPostOpOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isPostOpNote", "0");
					}
					request.setAttribute("status","Post Operative Notes Successfully Recorded.");
				}
				return mapping.findForward("displayPONotes");
			}else{
				request.setAttribute("status","Post Operative Notes Already Saved");
				return mapping.findForward("displayPONotes");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Aldrete Score
	public ActionForward displayAldreteScore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		try{
			if(otWorklistId != null && otWorklistId != "") {
					ArrayList<AldreteScoreOtTbl> list	=	dao.getAldreteScore(Integer.parseInt(otWorklistId));
					if(list!=null && list.size()>0){
						Iterator<AldreteScoreOtTbl>	it		=	list.iterator();
						while(it.hasNext()) {
							AldreteScoreOtTbl vo				=	(AldreteScoreOtTbl) it.next();
							request.setAttribute("formBean", vo);
							if(vo.getSignOff()!=null && vo.getSignOff().equals("1")){
								request.setAttribute("buttonText", "close");
							}
						}
						list.clear();
					}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displayAldScore");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveAldreteScore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		AldreteScoreOtTbl bean						=	null;
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		boolean availFlag							=	false;
		try{
			availFlag	=	dao.checkNotes(Integer.parseInt(request.getParameter("otWorklistId")),"isAldreteScore");
			if(!availFlag){
				if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
					bean	=	(AldreteScoreOtTbl)util.getObject("AldreteScoreOtTbl", "otWorklistTbl.otWorklistId", "", Integer.parseInt(request.getParameter("otWorklistId")), 0);
					if(bean==null){
						bean	=	new AldreteScoreOtTbl();
					}
					otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
					bean.setOtWorklistTbl(otWorklistTbl);
				}
				if(request.getParameter("activity")!=null && !request.getParameter("activity").equals("")){
					bean.setActivityTask(request.getParameter("activity"));
				}else{
					bean.setActivityTask(null);
				}
				if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equals("")){
					bean.setRespirationTask(request.getParameter("respiration"));
				}else{
					bean.setRespirationTask(null);
				}
				if(request.getParameter("circulation")!=null && !request.getParameter("circulation").equals("")){
					bean.setCirculationTask(request.getParameter("circulation"));
				}else{
					bean.setCirculationTask(null);
				}
				if(request.getParameter("consciousness")!=null && !request.getParameter("consciousness").equals("")){
					bean.setConsciousnessTask(request.getParameter("consciousness"));
				}else{
					bean.setConsciousnessTask(null);
				}
				if(request.getParameter("o2Sat")!=null && !request.getParameter("o2Sat").equals("")){
					bean.setO2SaturationTask(request.getParameter("o2Sat"));
				}else{
					bean.setO2SaturationTask(null);
				}
				if(request.getParameter("activityScore")!=null && !request.getParameter("activityScore").equals("")){
					bean.setActivityScore(Integer.parseInt(request.getParameter("activityScore")));
				}else{
					bean.setActivityScore(null);
				}
				if(request.getParameter("respirationScore")!=null && !request.getParameter("respirationScore").equals("")){
					bean.setRespirationScore(Integer.parseInt(request.getParameter("respirationScore")));
				}else{
					bean.setRespirationScore(null);
				}
				if(request.getParameter("circulationScore")!=null && !request.getParameter("circulationScore").equals("")){
					bean.setCirculationScore(Integer.parseInt(request.getParameter("circulationScore")));
				}else{
					bean.setCirculationScore(null);
				}
				if(request.getParameter("consciousnessScore")!=null && !request.getParameter("consciousnessScore").equals("")){
					bean.setConsciousnessScore(Integer.parseInt(request.getParameter("consciousnessScore")));
				}else{
					bean.setConsciousnessScore(null);
				}
				if(request.getParameter("o2SatScore")!=null && !request.getParameter("o2SatScore").equals("")){
					bean.setO2SaturationScore(Integer.parseInt(request.getParameter("o2SatScore")));
				}else{
					bean.setO2SaturationScore(null);
				}
				if(request.getParameter("totalScore")!=null && !request.getParameter("totalScore").equals("")){
					bean.setTotalScore(Integer.parseInt(request.getParameter("totalScore")));
				}else{
					bean.setTotalScore(null);
				}
				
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
				bean.setGeneratedBy(genBy);
				Date date	=	new Date();
				bean.setGeneratedDate(date);
				//setting Flag for OtWorklistTbl
				int id=otWorklistTbl.getOtWorklistId();
				
				if(request.getParameter("signOff")!=null && request.getParameter("signOff").equals("1") ){
					bean.setSignOff("1");
					if(bean.getAldreteScoreOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
					}
					if(updateFlag){
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isAldreteScore", "1");
						request.setAttribute("status","Aldrete Score Successfully Saved.");
					}else{
						request.setAttribute("status","Failure in Saving Notes.");
					}
				}else{
					bean.setSignOff("0");
					if(bean.getAldreteScoreOtId()!=null){
						updateFlag	=	util.update(bean);
					}else{
						updateFlag	=	util.save(bean);
						util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isAldreteScore", "0");
					}
					request.setAttribute("status","Aldrete Score Successfully Recorded.");
				}
				return mapping.findForward("displayAldScore");
			}else{
				request.setAttribute("status","Aldrete Score Already Saved");
				return mapping.findForward("displayAldScore");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Blood Transfusion Record Form
	public ActionForward displayBloodTransfusionForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		boolean availFlag							=	false;
		String otWorklistId							=	request.getParameter("otWorklistId");
		try{
			if(otWorklistId != null && otWorklistId != "") {
				availFlag	=	dao.checkNotes(Integer.parseInt(otWorklistId),"isBloodTransfusion");
				if(availFlag){
					ArrayList<BldTransRecFrmOtTbl> list		=	dao.getBloodTransForm(Integer.parseInt(otWorklistId));
					Iterator<BldTransRecFrmOtTbl>	it		=	list.iterator();
					while(it.hasNext()) {
						BldTransRecFrmOtTbl vo				=	(BldTransRecFrmOtTbl) it.next();
						request.setAttribute("formBean", vo);
						request.setAttribute("buttonText", "update");
					}
				}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					request.setAttribute("otBean", vo1);
				}	
			}
			return mapping.findForward("displayBldTransForm");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveBloodTransfusionForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		long serverTime 				=	System.currentTimeMillis(); // Get current server time.
		Date resultDate		 			=	new Date(serverTime);
		BldTransRecFrmOtTbl bean					=	new BldTransRecFrmOtTbl();
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
		String time									=	"";
		String endTime								=	"";
		boolean updateFlag							=	false;
		try{
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(request.getParameter("bloodBag")!=null && !request.getParameter("bloodBag").equals("")){
				bean.setBloodBagNo(request.getParameter("bloodBag"));
			}
			if(request.getParameter("blGrp")!=null && !request.getParameter("blGrp").equals("")){
				bean.setBldgrpRdhType(request.getParameter("blGrp"));
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				bean.setQtyBlood(request.getParameter("quantity"));
			}
			if(request.getParameter("volume")!=null && !request.getParameter("volume").equals("")){
				bean.setInfusedVol(request.getParameter("volume"));
			}
			if(request.getParameter("expDate")!=null && !request.getParameter("expDate").equals("")){
				bean.setExpiryDate(sdf.parse(request.getParameter("expDate")));
			}
			if(request.getParameter("preTransfusion")!=null && !request.getParameter("preTransfusion").equals("")){
				bean.setPreTransfusion(request.getParameter("preTransfusion"));
			}
			if(request.getParameter("startDate")!=null && !request.getParameter("startDate").equals("")){
				bean.setStartDate(sdf.parse(request.getParameter("startDate")));
			}
			if(request.getParameter("startHH")!=null && !request.getParameter("startHH").equals("")){
				time	=	request.getParameter("startHH");
			}
			if(request.getParameter("startMM")!=null && !request.getParameter("startMM").equals("")){
				time	=	time+":"+request.getParameter("startMM");
			}
			if(!time.equals("")){
				bean.setStartTime(time);
			}
			if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
				bean.setTemperature(request.getParameter("temp"));
			}
			if(request.getParameter("hr")!=null && !request.getParameter("hr").equals("")){
				bean.setHr(request.getParameter("hr"));
			}
			if(request.getParameter("rr")!=null && !request.getParameter("rr").equals("")){
				bean.setRr(request.getParameter("rr"));
			}
			if(request.getParameter("bpSbp")!=null && !request.getParameter("bpSbp").equals("")){
				bean.setBpSbp(request.getParameter("bpSbp"));
			}
			if(request.getParameter("bpDbp")!=null && !request.getParameter("bpDbp").equals("")){
				bean.setBpDbp(request.getParameter("bpDbp"));
			}
			if(request.getParameter("spO2")!=null && !request.getParameter("spO2").equals("")){
				bean.setSpo2(request.getParameter("spO2"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setRemarks(request.getParameter("remarks"));
			}
			if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
				bean.setSymptomTime(request.getParameter("time"));
			}
			if(request.getParameter("signsSymp")!=null && !request.getParameter("signsSymp").equals("")){
				bean.setSymptomsSigns(request.getParameter("signsSymp"));
			}
			if(request.getParameter("signRemarks")!=null && !request.getParameter("signRemarks").equals("")){
				bean.setSymptomRemarks(request.getParameter("signRemarks"));
			}
			if(request.getParameter("endDate")!=null && !request.getParameter("endDate").equals("")){
				bean.setDateCompletion(sdf.parse(request.getParameter("endDate")));
			}
			if(request.getParameter("endHH")!=null && !request.getParameter("endHH").equals("")){
				endTime	=	request.getParameter("endHH");
			}
			if(request.getParameter("endMM")!=null && !request.getParameter("endMM").equals("")){
				endTime	=	endTime+":"+request.getParameter("endMM");
			}
			if(!endTime.equals("")){
				bean.setTimeCompeltion(endTime);
			}
			if(request.getParameter("endRemarks")!=null && !request.getParameter("endRemarks").equals("")){
				bean.setFinalRemarks(request.getParameter("endRemarks"));
			}
			if(request.getParameter("nurseName")!=null && !request.getParameter("nurseName").equals("")){
				bean.setStaffNurseName(request.getParameter("nurseName"));
			}
			if(request.getParameter("docName")!=null && !request.getParameter("docName").equals("")){
				bean.setDoctorsName(request.getParameter("docName"));
			}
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
			bean.setGeneratedBy(genBy);
			bean.setGeneratedTime(resultDate);
			bean.getOtWorklistTbl().setIsBloodTransfusion("1");
			//setting Flag for OtWorklistTbl
			int id=otWorklistTbl.getOtWorklistId();
			
			updateFlag	=	util.save(bean);
			if(updateFlag){
				util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isBloodTransfusion", "1");
				request.setAttribute("status","Blood Transfusion Form Successfully Saved");
				return mapping.findForward("displayBldTransForm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward updateBloodTransfusionForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		BldTransRecFrmOtTbl bean					=	new BldTransRecFrmOtTbl();
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
		String time									=	"";
		String endTime								=	"";
		boolean updateFlag							=	false;
		try{
			if(request.getParameter("bldTransRecId")!=null && !request.getParameter("bldTransRecId").equals("")){
				bean.setBldTransRecFrmOtId(Integer.parseInt(request.getParameter("bldTransRecId")));
			}
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(request.getParameter("bloodBag")!=null && !request.getParameter("bloodBag").equals("")){
				bean.setBloodBagNo(request.getParameter("bloodBag"));
			}
			if(request.getParameter("blGrp")!=null && !request.getParameter("blGrp").equals("")){
				bean.setBldgrpRdhType(request.getParameter("blGrp"));
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				bean.setQtyBlood(request.getParameter("quantity"));
			}
			if(request.getParameter("volume")!=null && !request.getParameter("volume").equals("")){
				bean.setInfusedVol(request.getParameter("volume"));
			}
			if(request.getParameter("expDate")!=null && !request.getParameter("expDate").equals("")){
				bean.setExpiryDate(sdf.parse(request.getParameter("expDate")));
			}
			if(request.getParameter("preTransfusion")!=null && !request.getParameter("preTransfusion").equals("")){
				bean.setPreTransfusion(request.getParameter("preTransfusion"));
			}
			if(request.getParameter("startDate")!=null && !request.getParameter("startDate").equals("")){
				bean.setStartDate(sdf.parse(request.getParameter("startDate")));
			}
			if(request.getParameter("startHH")!=null && !request.getParameter("startHH").equals("")){
				time	=	request.getParameter("startHH");
			}
			if(request.getParameter("startMM")!=null && !request.getParameter("startMM").equals("")){
				time	=	time+":"+request.getParameter("startMM");
			}
			if(!time.equals("")){
				bean.setStartTime(time);
			}
			if(request.getParameter("temp")!=null && !request.getParameter("temp").equals("")){
				bean.setTemperature(request.getParameter("temp"));
			}
			if(request.getParameter("hr")!=null && !request.getParameter("hr").equals("")){
				bean.setHr(request.getParameter("hr"));
			}
			if(request.getParameter("rr")!=null && !request.getParameter("rr").equals("")){
				bean.setRr(request.getParameter("rr"));
			}
			if(request.getParameter("bpSbp")!=null && !request.getParameter("bpSbp").equals("")){
				bean.setBpSbp(request.getParameter("bpSbp"));
			}
			if(request.getParameter("bpDbp")!=null && !request.getParameter("bpDbp").equals("")){
				bean.setBpDbp(request.getParameter("bpDbp"));
			}
			if(request.getParameter("spO2")!=null && !request.getParameter("spO2").equals("")){
				bean.setSpo2(request.getParameter("spO2"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				bean.setRemarks(request.getParameter("remarks"));
			}
			if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
				bean.setSymptomTime(request.getParameter("time"));
			}
			if(request.getParameter("signsSymp")!=null && !request.getParameter("signsSymp").equals("")){
				bean.setSymptomsSigns(request.getParameter("signsSymp"));
			}
			if(request.getParameter("signRemarks")!=null && !request.getParameter("signRemarks").equals("")){
				bean.setSymptomRemarks(request.getParameter("signRemarks"));
			}
			if(request.getParameter("endDate")!=null && !request.getParameter("endDate").equals("")){
				bean.setDateCompletion(sdf.parse(request.getParameter("endDate")));
			}
			if(request.getParameter("endHH")!=null && !request.getParameter("endHH").equals("")){
				endTime	=	request.getParameter("endHH");
			}
			if(request.getParameter("endMM")!=null && !request.getParameter("endMM").equals("")){
				endTime	=	endTime+":"+request.getParameter("endMM");
			}
			if(!endTime.equals("")){
				bean.setTimeCompeltion(endTime);
			}
			if(request.getParameter("endRemarks")!=null && !request.getParameter("endRemarks").equals("")){
				bean.setFinalRemarks(request.getParameter("endRemarks"));
			}
			if(request.getParameter("nurseName")!=null && !request.getParameter("nurseName").equals("")){
				bean.setStaffNurseName(request.getParameter("nurseName"));
			}
			if(request.getParameter("docName")!=null && !request.getParameter("docName").equals("")){
				bean.setDoctorsName(request.getParameter("docName"));
			}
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
			bean.setGeneratedBy(genBy);
			Date date	=	new Date();
			bean.setGeneratedTime(date);
			bean.getOtWorklistTbl().setIsBloodTransfusion("1");
			//setting Flag for OtWorklistTbl
			int id=otWorklistTbl.getOtWorklistId();
			
			updateFlag	=	util.update(bean);
			if(updateFlag){
				util.updateColumn("OtWorklistTbl", "otWorklistId", id, "isBloodTransfusion", "1");
				request.setAttribute("status","Blood Transfusion Form Successfully Updated");
				return mapping.findForward("displayBldTransForm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Swab Count Form
	public ActionForward displaySwabCount(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		int availFlag								=	0;
		String otWorklistId							=	request.getParameter("otWorklistId");
		try{
			if(otWorklistId != null && otWorklistId != "") {
				availFlag	=	dao.checkSwabCountForm(Integer.parseInt(otWorklistId),"isSwabCount");
				if(availFlag>0 && availFlag<=4){
					ArrayList<SwabCountOtTbl> list		=	dao.getSwabCountForm(Integer.parseInt(otWorklistId));
					Iterator<SwabCountOtTbl>	it		=	list.iterator();
					while(it.hasNext()) {
						SwabCountOtTbl vo				=	(SwabCountOtTbl) it.next();
						request.setAttribute("formBean", vo);
						request.setAttribute("count", availFlag);
					}
					if(availFlag==4){
						request.setAttribute("buttonText", "close");
					}else{
						request.setAttribute("buttonText", "update");
					}
				}
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					request.setAttribute("otBean", vo1);
				}
				otlist.clear();
			}
			return mapping.findForward("displaySwabCountForm");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveSwabCount(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		SwabCountOtTbl bean							=	new SwabCountOtTbl();
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		try{
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(request.getParameter("gauze1")!=null && !request.getParameter("gauze1").equals("")){
				bean.setGauzeOneCnt(Integer.parseInt(request.getParameter("gauze1")));
			}
			if(request.getParameter("rayGauze1")!=null && !request.getParameter("rayGauze1").equals("")){
				bean.setRaytecGauzeOneCnt(Integer.parseInt(request.getParameter("rayGauze1")));
			}
			if(request.getParameter("rayAbd1")!=null && !request.getParameter("rayAbd1").equals("")){
				bean.setRaytecAbdOneCnt(Integer.parseInt(request.getParameter("rayAbd1")));
			}
			if(request.getParameter("raySpnge1")!=null && !request.getParameter("raySpnge1").equals("")){
				bean.setRaytecSpongeOneCnt(Integer.parseInt(request.getParameter("raySpnge1")));
			}
			if(request.getParameter("ribGauze1")!=null && !request.getParameter("ribGauze1").equals("")){
				bean.setRibbonGauzeOneCnt(Integer.parseInt(request.getParameter("ribGauze1")));
			}
			if(request.getParameter("peanuts1")!=null && !request.getParameter("peanuts1").equals("")){
				bean.setPeanutsOneCnt(Integer.parseInt(request.getParameter("peanuts1")));
			}
			if(request.getParameter("cotton1")!=null && !request.getParameter("cotton1").equals("")){
				bean.setCottonoidsOneCnt(Integer.parseInt(request.getParameter("cotton1")));
			}
			if(request.getParameter("patties1")!=null && !request.getParameter("patties1").equals("")){
				bean.setPattiesOneCnt(Integer.parseInt(request.getParameter("patties1")));
			}
			if(request.getParameter("blades1")!=null && !request.getParameter("blades1").equals("")){
				bean.setBladesOneCnt(Integer.parseInt(request.getParameter("blades1")));
			}
			if(request.getParameter("needles1")!=null && !request.getParameter("needles1").equals("")){
				bean.setNeedlesOneCnt(Integer.parseInt(request.getParameter("needles1")));
			}
			if(request.getParameter("atrNeedles1")!=null && !request.getParameter("atrNeedles1").equals("")){
				bean.setAtrNeedlesOneCnt(Integer.parseInt(request.getParameter("atrNeedles1")));
			}
			if(request.getParameter("vessel1")!=null && !request.getParameter("vessel1").equals("")){
				bean.setVlOneCnt(Integer.parseInt(request.getParameter("vessel1")));
			}
			if(request.getParameter("bullDog1")!=null && !request.getParameter("bullDog1").equals("")){
				bean.setBulldogsOneCnt(Integer.parseInt(request.getParameter("bullDog1")));
			}
			//Added by raunak
			if(request.getParameter("instruments1")!=null && !request.getParameter("instruments1").equals("")){
				bean.setInstrumentsOneCnt(Integer.parseInt(request.getParameter("instruments1")));
			}
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			bean.setEmpDetailsTbl(user.getEmpDetailsTbl());
			//bean.setGeneratedBy(user.getUserName());
			Date date	=	new Date();
			bean.setGenerateDate(date);
			
			//setting Flag for OtWorklistTbl
			int id=otWorklistTbl.getOtWorklistId();
			
			updateFlag	=	util.save(bean);
			if(updateFlag){
				util.updateIntColumn("OtWorklistTbl", "otWorklistId", id, "isSwabCount", 1);
				request.setAttribute("status","Swab Count Form Successfully Saved");
				return mapping.findForward("displaySwabCountForm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward updateSwabCount(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		OtWorklistTbl otWorklistTbl					=	new OtWorklistTbl();
		HttpSession	session							=	request.getSession(false);
		boolean updateFlag							=	false;
		int count									=	Integer.parseInt(request.getParameter("count"));
		try{
			int id1	=Integer.parseInt(request.getParameter("swabCountId"));;	
			SwabCountOtTbl bean	=	(SwabCountOtTbl)util.getObject("SwabCountOtTbl","swabCountOtId","", id1, 0);
			if(request.getParameter("swabCountId")!=null && !request.getParameter("swabCountId").equals("")){
				bean.setSwabCountOtId(Integer.parseInt(request.getParameter("swabCountId")));
			}
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				otWorklistTbl.setOtWorklistId(Integer.parseInt(request.getParameter("otWorklistId")));
				bean.setOtWorklistTbl(otWorklistTbl);
			}
			if(count==1){
				//Saving first addition
				if(request.getParameter("gauze2")!=null && !request.getParameter("gauze2").equals("")){
					bean.setGauzeOneAdditions(Integer.parseInt(request.getParameter("gauze2")));
				}
				if(request.getParameter("rayGauze2")!=null && !request.getParameter("rayGauze2").equals("")){
					bean.setRaytecGauzeOneAdditions(Integer.parseInt(request.getParameter("rayGauze2")));
				}
				if(request.getParameter("rayAbd2")!=null && !request.getParameter("rayAbd2").equals("")){
					bean.setRaytecAbdOneAdditions(Integer.parseInt(request.getParameter("rayAbd2")));
				}
				if(request.getParameter("raySpnge2")!=null && !request.getParameter("raySpnge2").equals("")){
					bean.setRaytecSpongeOneAdditions(Integer.parseInt(request.getParameter("raySpnge2")));
				}
				if(request.getParameter("ribGauze2")!=null && !request.getParameter("ribGauze2").equals("")){
					bean.setRibbonGauzeOneAdditions(Integer.parseInt(request.getParameter("ribGauze2")));
				}
				if(request.getParameter("peanuts2")!=null && !request.getParameter("peanuts2").equals("")){
					bean.setPeanutsOneAdditions(Integer.parseInt(request.getParameter("peanuts2")));
				}
				if(request.getParameter("cotton2")!=null && !request.getParameter("cotton2").equals("")){
					bean.setCottonoidsOneAdditions(Integer.parseInt(request.getParameter("cotton2")));
				}
				if(request.getParameter("patties2")!=null && !request.getParameter("patties2").equals("")){
					bean.setPattiesOneAdditions(Integer.parseInt(request.getParameter("patties2")));
				}
				if(request.getParameter("blades2")!=null && !request.getParameter("blades2").equals("")){
					bean.setBladesOneAdditions(Integer.parseInt(request.getParameter("blades2")));
				}
				if(request.getParameter("needles2")!=null && !request.getParameter("needles2").equals("")){
					bean.setNeedlesOneAdditions(Integer.parseInt(request.getParameter("needles2")));
				}
				if(request.getParameter("atrNeedles2")!=null && !request.getParameter("atrNeedles2").equals("")){
					bean.setAtrNeedlesOneAdditions(Integer.parseInt(request.getParameter("atrNeedles2")));
				}
				if(request.getParameter("vessel2")!=null && !request.getParameter("vessel2").equals("")){
					bean.setVlOneAdditions(Integer.parseInt(request.getParameter("vessel2")));
				}
				if(request.getParameter("bullDog2")!=null && !request.getParameter("bullDog2").equals("")){
					bean.setBulldogsOneAdditions(Integer.parseInt(request.getParameter("bullDog2")));
				}
				if(request.getParameter("instruments2")!=null && !request.getParameter("instruments2").equals("")){
					bean.setInstrumentsOneAdditions(Integer.parseInt(request.getParameter("instruments2")));
				}
			}else if(count==2){
				//save second count
				if(request.getParameter("gauze3")!=null && !request.getParameter("gauze3").equals("")){
					bean.setGauzeTwoCnt(Integer.parseInt(request.getParameter("gauze3")));
				}
				if(request.getParameter("rayGauze3")!=null && !request.getParameter("rayGauze3").equals("")){
					bean.setRaytecGauzeTwoCnt(Integer.parseInt(request.getParameter("rayGauze3")));
				}
				if(request.getParameter("rayAbd3")!=null && !request.getParameter("rayAbd3").equals("")){
					bean.setRaytecAbdTwoCnt(Integer.parseInt(request.getParameter("rayAbd3")));
				}
				if(request.getParameter("raySpnge3")!=null && !request.getParameter("raySpnge3").equals("")){
					bean.setRaytecSpongeTwoCnt(Integer.parseInt(request.getParameter("raySpnge3")));
				}
				if(request.getParameter("ribGauze3")!=null && !request.getParameter("ribGauze3").equals("")){
					bean.setRibbonGauzeTwoCnt(Integer.parseInt(request.getParameter("ribGauze3")));
				}
				if(request.getParameter("peanuts3")!=null && !request.getParameter("peanuts3").equals("")){
					bean.setPeanutsTwoCnt(Integer.parseInt(request.getParameter("peanuts3")));
				}
				if(request.getParameter("cotton3")!=null && !request.getParameter("cotton3").equals("")){
					bean.setCottonoidsTwoCnt(Integer.parseInt(request.getParameter("cotton3")));
				}
				if(request.getParameter("patties3")!=null && !request.getParameter("patties3").equals("")){
					bean.setPattiesTwoCnt(Integer.parseInt(request.getParameter("patties3")));
				}
				if(request.getParameter("blades3")!=null && !request.getParameter("blades3").equals("")){
					bean.setBladesTwoCnt(Integer.parseInt(request.getParameter("blades3")));
				}
				if(request.getParameter("needles3")!=null && !request.getParameter("needles3").equals("")){
					bean.setNeedlesTwoCnt(Integer.parseInt(request.getParameter("needles3")));
				}
				if(request.getParameter("atrNeedles3")!=null && !request.getParameter("atrNeedles3").equals("")){
					bean.setAtrNeedlesTwoCnt(Integer.parseInt(request.getParameter("atrNeedles3")));
				}
				if(request.getParameter("vessel3")!=null && !request.getParameter("vessel3").equals("")){
					bean.setVlTwoCnt(Integer.parseInt(request.getParameter("vessel3")));
				}
				if(request.getParameter("bullDog3")!=null && !request.getParameter("bullDog3").equals("")){
					bean.setBulldogsTwoCnt(Integer.parseInt(request.getParameter("bullDog3")));
				}
				if(request.getParameter("instruments3")!=null && !request.getParameter("instruments3").equals("")){
					bean.setInstrumentsTwoCnt(Integer.parseInt(request.getParameter("instruments3")));
				}
			}else if(count==3){
				//save second addition
				if(request.getParameter("gauze4")!=null && !request.getParameter("gauze4").equals("")){
					bean.setGauzeTwoAdditions(Integer.parseInt(request.getParameter("gauze4")));
				}
				if(request.getParameter("rayGauze4")!=null && !request.getParameter("rayGauze4").equals("")){
					bean.setRaytecGauzeTwoAdditions(Integer.parseInt(request.getParameter("rayGauze4")));
				}
				if(request.getParameter("rayAbd4")!=null && !request.getParameter("rayAbd4").equals("")){
					bean.setRaytecAbdTwoAdditions(Integer.parseInt(request.getParameter("rayAbd4")));
				}
				if(request.getParameter("raySpnge4")!=null && !request.getParameter("raySpnge4").equals("")){
					bean.setRaytecSpongeTwoAdditions(Integer.parseInt(request.getParameter("raySpnge4")));
				}
				if(request.getParameter("ribGauze4")!=null && !request.getParameter("ribGauze4").equals("")){
					bean.setRibbonGauzeTwoAdditions(Integer.parseInt(request.getParameter("ribGauze4")));
				}
				if(request.getParameter("peanuts4")!=null && !request.getParameter("peanuts4").equals("")){
					bean.setPeanutsTwoAdditions(Integer.parseInt(request.getParameter("peanuts4")));
				}
				if(request.getParameter("cotton4")!=null && !request.getParameter("cotton4").equals("")){
					bean.setCottonoidsTwoAdditions(Integer.parseInt(request.getParameter("cotton4")));
				}
				if(request.getParameter("patties4")!=null && !request.getParameter("patties4").equals("")){
					bean.setPattiesTwoAdditions(Integer.parseInt(request.getParameter("patties4")));
				}
				if(request.getParameter("blades4")!=null && !request.getParameter("blades4").equals("")){
					bean.setBladesTwoAdditions(Integer.parseInt(request.getParameter("blades4")));
				}
				if(request.getParameter("needles4")!=null && !request.getParameter("needles4").equals("")){
					bean.setNeedlesTwoAdditions(Integer.parseInt(request.getParameter("needles4")));
				}
				if(request.getParameter("atrNeedles4")!=null && !request.getParameter("atrNeedles4").equals("")){
					bean.setAtrNeedlesTwoAdditions(Integer.parseInt(request.getParameter("atrNeedles4")));
				}
				if(request.getParameter("vessel4")!=null && !request.getParameter("vessel4").equals("")){
					bean.setVlTwoAdditions(Integer.parseInt(request.getParameter("vessel4")));
				}
				if(request.getParameter("bullDog4")!=null && !request.getParameter("bullDog4").equals("")){
					bean.setBulldogsTwoAdditions(Integer.parseInt(request.getParameter("bullDog4")));
				}
				if(request.getParameter("instruments4")!=null && !request.getParameter("instruments4").equals("")){
					bean.setInstrumentsTwoAdditions(Integer.parseInt(request.getParameter("instruments4")));
				}
				//setting Final Count
				if(request.getParameter("gauzeFinal")!=null && !request.getParameter("gauzeFinal").equals("")){
					bean.setGauzeFinalCnt(Integer.parseInt(request.getParameter("gauzeFinal")));
				}
				if(request.getParameter("rayGauzeFinal")!=null && !request.getParameter("rayGauzeFinal").equals("")){
					bean.setRaytecGauzeFinalCnt(Integer.parseInt(request.getParameter("rayGauzeFinal")));
				}
				if(request.getParameter("rayAbdFinal")!=null && !request.getParameter("rayAbdFinal").equals("")){
					bean.setRaytecAbdFinalCnt(Integer.parseInt(request.getParameter("rayAbdFinal")));
				}
				if(request.getParameter("raySpngeFinal")!=null && !request.getParameter("raySpngeFinal").equals("")){
					bean.setRaytecSpongeFinalCnt(Integer.parseInt(request.getParameter("raySpngeFinal")));
				}
				if(request.getParameter("ribGauzeFinal")!=null && !request.getParameter("ribGauzeFinal").equals("")){
					bean.setRibbonGauzeFinalCnt(Integer.parseInt(request.getParameter("ribGauzeFinal")));
				}
				if(request.getParameter("peanutsFinal")!=null && !request.getParameter("peanutsFinal").equals("")){
					bean.setPeanutsFinalCnt(Integer.parseInt(request.getParameter("peanutsFinal")));
				}
				if(request.getParameter("cottonFinal")!=null && !request.getParameter("cottonFinal").equals("")){
					bean.setCottonoidsFinalCnt(Integer.parseInt(request.getParameter("cottonFinal")));
				}
				if(request.getParameter("pattiesFinal")!=null && !request.getParameter("pattiesFinal").equals("")){
					bean.setPattiesFinalCnt(Integer.parseInt(request.getParameter("pattiesFinal")));
				}
				if(request.getParameter("bladesFinal")!=null && !request.getParameter("bladesFinal").equals("")){
					bean.setBladesFinalCnt(Integer.parseInt(request.getParameter("bladesFinal")));
				}
				if(request.getParameter("needlesFinal")!=null && !request.getParameter("needlesFinal").equals("")){
					bean.setNeedlesFinalCnt(Integer.parseInt(request.getParameter("needlesFinal")));
				}
				if(request.getParameter("atrNeedlesFinal")!=null && !request.getParameter("atrNeedlesFinal").equals("")){
					bean.setAtrNeedlesFinalCnt(Integer.parseInt(request.getParameter("atrNeedlesFinal")));
				}
				if(request.getParameter("vesselFinal")!=null && !request.getParameter("vesselFinal").equals("")){
					bean.setVlFinalCnt(Integer.parseInt(request.getParameter("vesselFinal")));
				}
				if(request.getParameter("bullDogFinal")!=null && !request.getParameter("bullDogFinal").equals("")){
					bean.setBulldogsFinalCnt(Integer.parseInt(request.getParameter("bullDogFinal")));
				}
				if(request.getParameter("instrumentsFinal")!=null && !request.getParameter("instrumentsFinal").equals("")){
					bean.setInstrumentsFinalCnt(Integer.parseInt(request.getParameter("instrumentsFinal")));
				}
				/* -----Newly added-------- */
				//Setting Actual count
				if(request.getParameter("gauzeActual")!=null && !request.getParameter("gauzeActual").equals("")){
					bean.setGauzeActualCnt(Integer.parseInt(request.getParameter("gauzeActual")));
				}
				if(request.getParameter("rayGauzeActual")!=null && !request.getParameter("rayGauzeActual").equals("")){
					bean.setRaytecGauzeActualCnt(Integer.parseInt(request.getParameter("rayGauzeActual")));
				}
				if(request.getParameter("rayAbdActual")!=null && !request.getParameter("rayAbdActual").equals("")){
					bean.setRaytecAbdActualCnt(Integer.parseInt(request.getParameter("rayAbdActual")));
				}
				if(request.getParameter("raySpngeActual")!=null && !request.getParameter("raySpngeActual").equals("")){
					bean.setRaytecSpongeActualCnt(Integer.parseInt(request.getParameter("raySpngeActual")));
				}
				if(request.getParameter("ribGauzeActual")!=null && !request.getParameter("ribGauzeActual").equals("")){
					bean.setRibbonGauzeActualCnt(Integer.parseInt(request.getParameter("ribGauzeActual")));
				}
				if(request.getParameter("peanutsActual")!=null && !request.getParameter("peanutsActual").equals("")){
					bean.setPeanutsActualCnt(Integer.parseInt(request.getParameter("peanutsActual")));
				}
				if(request.getParameter("cottonActual")!=null && !request.getParameter("cottonActual").equals("")){
					bean.setCottonoidsActualCnt(Integer.parseInt(request.getParameter("cottonActual")));
				}
				if(request.getParameter("pattiesActual")!=null && !request.getParameter("pattiesActual").equals("")){
					bean.setPattiesActualCnt(Integer.parseInt(request.getParameter("pattiesActual")));
				}
				if(request.getParameter("bladesActual")!=null && !request.getParameter("bladesActual").equals("")){
					bean.setBladesActualCnt(Integer.parseInt(request.getParameter("bladesActual")));
				}
				if(request.getParameter("needlesActual")!=null && !request.getParameter("needlesActual").equals("")){
					bean.setNeedlesActualCnt(Integer.parseInt(request.getParameter("needlesActual")));
				}
				if(request.getParameter("atrNeedlesActual")!=null && !request.getParameter("atrNeedlesActual").equals("")){
					bean.setAtrNeedlesActualCnt(Integer.parseInt(request.getParameter("atrNeedlesActual")));
				}
				if(request.getParameter("vesselActual")!=null && !request.getParameter("vesselActual").equals("")){
					bean.setVlActualCnt(Integer.parseInt(request.getParameter("vesselActual")));
				}
				if(request.getParameter("bullDogActual")!=null && !request.getParameter("bullDogActual").equals("")){
					bean.setBulldogsActualCnt(Integer.parseInt(request.getParameter("bullDogActual")));
				}
				if(request.getParameter("instrumentsActual")!=null && !request.getParameter("instrumentsActual").equals("")){
					bean.setInstrumentsActualCnt(Integer.parseInt(request.getParameter("instrumentsActual")));
					
				}
				
				//setting remarks
				if(request.getParameter("gauzeReamrks")!=null && !request.getParameter("gauzeReamrks").equals("")){
					bean.setGauzeRemarks(request.getParameter("gauzeReamrks"));
				}
				if(request.getParameter("rayGauzeReamrks")!=null && !request.getParameter("rayGauzeReamrks").equals("")){
					bean.setRaytecGauzeRemarks(request.getParameter("rayGauzeReamrks"));
				}
				if(request.getParameter("rayAbdReamrks")!=null && !request.getParameter("rayAbdReamrks").equals("")){
					bean.setRaytecAbdRemarks(request.getParameter("rayAbdReamrks"));
				}
				if(request.getParameter("raySpngeReamrks")!=null && !request.getParameter("raySpngeReamrks").equals("")){
					bean.setRaytecSpongeRemarks(request.getParameter("raySpngeReamrks"));
				}
				if(request.getParameter("ribGauzeReamrks")!=null && !request.getParameter("ribGauzeReamrks").equals("")){
					bean.setRibbonGauzeRemarks(request.getParameter("ribGauzeReamrks"));
				}
				if(request.getParameter("peanutsReamrks")!=null && !request.getParameter("peanutsReamrks").equals("")){
					bean.setPeanutsRemarks(request.getParameter("peanutsReamrks"));
				}
				if(request.getParameter("cottonReamrks")!=null && !request.getParameter("cottonReamrks").equals("")){
					bean.setCottonoidsRemarks(request.getParameter("cottonReamrks"));
				}
				if(request.getParameter("pattiesReamrks")!=null && !request.getParameter("pattiesReamrks").equals("")){
					bean.setPattiesRemarks(request.getParameter("pattiesReamrks"));
				}
				if(request.getParameter("bladesReamrks")!=null && !request.getParameter("bladesReamrks").equals("")){
					bean.setBladesRemarks(request.getParameter("bladesReamrks"));
				}
				if(request.getParameter("needlesReamrks")!=null && !request.getParameter("needlesReamrks").equals("")){
					bean.setNeedlesRemarks(request.getParameter("needlesReamrks"));
				}
				if(request.getParameter("atrNeedlesReamrks")!=null && !request.getParameter("atrNeedlesReamrks").equals("")){
					bean.setAtrNeedlesRemarks(request.getParameter("atrNeedlesReamrks"));
				}
				if(request.getParameter("vesselReamrks")!=null && !request.getParameter("vesselReamrks").equals("")){
					bean.setVlRemarks(request.getParameter("vesselReamrks"));
				}
				if(request.getParameter("bullDogReamrks")!=null && !request.getParameter("bullDogReamrks").equals("")){
					bean.setBulldogsRemarks(request.getParameter("bullDogReamrks"));
				}
				if(request.getParameter("instrumentsReamrks")!=null && !request.getParameter("instrumentsReamrks").equals("")){
					bean.setInstrumentsRemarks(request.getParameter("instrumentsReamrks"));
					
				}
			}else if(count==4){
				
			}
			
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			bean.setEmpDetailsTbl(user.getEmpDetailsTbl());
			Date date	=	new Date();
			bean.setGenerateDate(date);
			//setting Flag for OtWorklistTbl
			int id=otWorklistTbl.getOtWorklistId();
			
			updateFlag	=	util.update(bean);
			if(updateFlag){
				util.updateIntColumn("OtWorklistTbl", "otWorklistId", id, "isSwabCount", count+1);
				request.setAttribute("status","Swab Count Form Successfully Updated");
				return mapping.findForward("displaySwabCountForm");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Aldrete Score
	public ActionForward displayContinuousProcedureForm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String otWorklistId							=	request.getParameter("otWorklistId");
		try{
			if(otWorklistId != null && otWorklistId != "") {
				ArrayList<OtWorklistTbl> otlist		=	dao.getOtWorklistDetails(Integer.parseInt(otWorklistId));
				Iterator<OtWorklistTbl>	it1	     	=	otlist.iterator();
				while(it1.hasNext()) {
					OtWorklistTbl vo1				=	(OtWorklistTbl) it1.next();
					request.setAttribute("otBean", vo1);
				}	
			}
			return mapping.findForward("displayContinuousOtProc");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveContinuousProcedure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		OtWorklistTbl otWorklistTbl					=	null;
		MsMatServiceHeaderSpTbl matSer				=	null;
		MasterMaterialGroupSpTbl matSergrp			=	null;
		MasterDepartmentTbl dept					=	null;
		EmpDetailsTbl emp							=	null;
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date resultDate		 						=	new Date(serverTime);
		HttpSession	session							=	request.getSession(false);
		UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
		boolean updateFlag							=	false;
		int serRows									=	0;
		int procCount								=	0;
		try{
			if(request.getParameter("otWorklistId")!=null && !request.getParameter("otWorklistId").equals("")){
				otWorklistTbl						=	(OtWorklistTbl)util.getObject("OtWorklistTbl", "otWorklistId","",Integer.parseInt(request.getParameter("otWorklistId")),0);
				if(otWorklistTbl!=null){
					if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
						serRows					=	Integer.parseInt(request.getParameter("serviceTblLength"));
					}
					if(otWorklistTbl.getOtShedulingTbl()!=null && otWorklistTbl.getOtShedulingTbl().getProcedureCount()!=null){
						procCount				=	otWorklistTbl.getOtShedulingTbl().getProcedureCount();
					}
					if(procCount<3){
						EpisodePayerPlanTbl epPlan		=	util.getActivePayerPlanForPatient(otWorklistTbl.getOtShedulingTbl().getPatientDetailsTbl().getPatientId(),otWorklistTbl.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());
						MasterOtProcedureFeesTbl otPer	=	(MasterOtProcedureFeesTbl)util.getObjectWithTwoConditions("MasterOtProcedureFeesTbl", "", "", "", "");
						for(int i=1;i<=serRows;i++){
							if(request.getParameter("surgeonID"+i)!=null && !request.getParameter("surgeonID"+i).equals("")){
								emp		=	new EmpDetailsTbl();
								emp.setEmployeeId(Long.parseLong(request.getParameter("surgeonID"+i)));
							}
							
							EpisodeServiceRenderedTbl  esr  = new EpisodeServiceRenderedTbl();
							esr.setPatientDetailsTbl(otWorklistTbl.getOtShedulingTbl().getPatientDetailsTbl());
							esr.setEpisodeDetailsTbl(otWorklistTbl.getOtShedulingTbl().getEpisodeDetailsTbl());
							esr.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
							
							if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equals("")){
								matSergrp=new MasterMaterialGroupSpTbl();
								matSergrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroup"+i)));
							}esr.setMasterMaterialGroupSpTbl(matSergrp);

							if(request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equals("")){
								dept=new MasterDepartmentTbl();
								dept.setDeptId(Integer.parseInt(request.getParameter("department"+i)));
							}esr.setMasterDepartmentTbl(dept);
							
							if(request.getParameter("service"+i)!=null && !request.getParameter("service"+i).equals("")){
								matSer=new MsMatServiceHeaderSpTbl();
								matSer.setMaterialServiceSpId(request.getParameter("service"+i));
							}esr.setMsMatServiceHeaderSpTbl(matSer);
							
							MsServicePackRateTbl serPack=null;
							if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
								serPack=new MsServicePackRateTbl();
								serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
							}esr.setMsServicePackRateTbl(serPack);
							
							if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
								Double per		=	0.0;
								if(procCount==0 && otPer!=null){
									per			=	otPer.getFirstProcPer();
								}else if(procCount==1 && otPer!=null){
									per			=	otPer.getSecondProcPer();
								}else if(procCount==2 && otPer!=null){
									per			=	otPer.getThirdProcPer();
								}
								Double price	=	(Double.parseDouble(request.getParameter("servicePrice"+i))*(100-per))/100;
								esr.setServicePrice(price);
							}else{
								esr.setServicePrice(0d);
							}
							
							if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
								esr.setDosage(request.getParameter("frequency"+i));  
							}
							
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								esr.setDurationUom(request.getParameter("uom"+i));
							}
							
							if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
								esr.setPharmacyDuration(request.getParameter("duration"+i)); 
							}
							
							if(request.getParameter("serReasons"+i)!=null && !request.getParameter("serReasons"+i).equals("")){
								esr.setReasonForProcedures(request.getParameter("serReasons"+i)); 
							}
							
							if(request.getParameter("serComments"+i)!=null && !request.getParameter("serComments"+i).equals("")){
								esr.setRemarks(request.getParameter("serComments"+i)); 
							}
							
							if(request.getParameter("serPriority"+i)!=null && !request.getParameter("serPriority"+i).equals("")){
								esr.setPriority((byte)1); 
							}else{
								esr.setPriority((byte)0); 
							}
							
							if(request.getParameter("serviceAlias"+i)!=null && !request.getParameter("serviceAlias"+i).equals("")){
								 esr.setServiceAlias(request.getParameter("serviceAlias"+i));
							}
							
							if(request.getParameter("serviceCode"+i)!=null && !request.getParameter("serviceCode"+i).equals("")){
								 esr.setServiceCode(request.getParameter("serviceCode"+i));
							}
							
							esr.setServiceAvail((byte)1);
							esr.setConfirmedQty(1);
							esr.setQuantity(1);
							esr.setDeleteFlag((byte)1);
							
							esr.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
							esr.setGeneratedTime(resultDate);
							
							esr.setPharmacyConfirmQuantity(0);
							esr.setDiscountFlag((byte)0);
							esr.setPaymentFlag((byte)0);
							esr.setDeleteFlag((byte)1);
							esr.setBomId(0);
							esr.setServiceStatus((byte)0);
							esr.setCaptureFrom("OT Nurse Worklist");
							esr.setGeneratedBy(genBy);
							esr.setGeneratedDate(resultDate);
							esr.setIsCompletelyPaid((byte)0);
							esr.setProcessId(otWorklistTbl.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());
							esr.setAuthorizeFlag((byte)0);
							esr.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
							synchronized (this) {
								boolean flag=dao.save(esr);
								if(flag){
									if(procCount==0){
										updateFlag	=	dao.updateContinuosProceduresDetails(otWorklistTbl.getOtShedulingTbl().getOtShedulingId(),"empDetailsTblBySurgeonTwo.employeeId","msMatServiceHeaderSpTblByMatSurgeonTwoId.materialServiceSpId",esr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),procCount+1,emp.getEmployeeId());
									}else if(procCount==1){
										updateFlag	=	dao.updateContinuosProceduresDetails(otWorklistTbl.getOtShedulingTbl().getOtShedulingId(),"empDetailsTblBySurgeonThree.employeeId","msMatServiceHeaderSpTblByMatSurgeonThreeId.materialServiceSpId",esr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),procCount+1,emp.getEmployeeId());
									}else if(procCount==2){
										updateFlag	=	dao.updateContinuosProceduresDetails(otWorklistTbl.getOtShedulingTbl().getOtShedulingId(),"empDetailsTblBySurgeonFour.employeeId","msMatServiceHeaderSpTblByMatSurgeonFourId.materialServiceSpId",esr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),procCount+1,emp.getEmployeeId());
									}
								}else{
									request.setAttribute("status","Failed To order OT Procedures");
									request.setAttribute("otBean", otWorklistTbl);
									return mapping.findForward("displayContinuousOtProc");
								}
							}//end of Synchronized	
						}//end of for loop
					}else{
						request.setAttribute("status","You can Order Maximum of three OT Procedures");
						request.setAttribute("otBean", otWorklistTbl);
						return mapping.findForward("displayContinuousOtProc");
					}
				}//end of otWorklist null cond
			}
			if(updateFlag){
				request.setAttribute("status","New Procedure Ordered Successfully");
				request.setAttribute("otBean", otWorklistTbl);
				return mapping.findForward("displayContinuousOtProc");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	//Added by Ravi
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
		Collection<IPDPharmacyWorkListVO> list	=	new ArrayList<IPDPharmacyWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOTPWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
					if(es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
						row.add(new JsonPrimitive(es.getEpisodeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// prescribedBy 3
					
					if(es.getGeneratedBy()!=null && !es.getGeneratedBy().equals("")){
						row.add(new JsonPrimitive(es.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					// indented by 4
					if(es.getIndentedBy()!=null && !es.getIndentedBy().equals("")){
						row.add(new JsonPrimitive(es.getIndentedBy()));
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
					
					// Pharmacy generated Date 
					String date	=	"";
					if(es.getGeneratedDate() != null && !es.getGeneratedDate().equals("")) {
						date	=	util.convertDateFormat(es.getGeneratedDate());
					}
					// Pharmacy generated Time -8
					String dateTime	=		"";
					if(es.getGeneratedTime() != null && !es.getGeneratedTime().equals("")) {
						dateTime	=	sdfTime1.format(es.getGeneratedTime());
					}
					row.add(new JsonPrimitive(dateTime));
					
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
	
}