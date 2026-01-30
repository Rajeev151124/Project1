package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class EmergenyWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger	log 	=	Logger.getLogger(NursingNotesDBAction.class);
	NursingNotesDAO 	nurseDao 	= 	new NursingNotesDAO();
	Utility 			util 		= 	Utility.getInstance();
	public ActionForward erlist(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String requestFrom	=	"";
		String deptArr1	= "1282,1278,1010,1011,1012";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		
		if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("")){
			requestFrom = request.getParameter("requestFrom");
		}
		Collection<BookBedTbl> list	=	new ArrayList<BookBedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nurseDao.searchERWL(pageNo, requestFrom,param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for(BookBedTbl bookBed : list) {
					Integer departIdOfEncounter=0;
					if(bookBed.getEpisodeDetailsTbl()!=null && bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
						if(bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
							departIdOfEncounter	=	bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
						}
					}
					JsonArray row 	= 	new JsonArray();
					if(bookBed.getTurnAroundNurseTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getTurnAroundNurseTbl().getTatNurseId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patName="";
					if(bookBed.getPatientDetailsTbl()!=null){
						//Patient Id
						row.add(new JsonPrimitive(bookBed.getPatientDetailsTbl().getPatientId()));
						//Patient Name
						patName = util.getPatientFullName(bookBed.getPatientDetailsTbl());
						row.add(new JsonPrimitive(patName));
						//Age
						if(bookBed.getPatientDetailsTbl().getDob()!=null){
							String str = util.convertDatetoAge(sdf1.format(sdf.parse(bookBed.getPatientDetailsTbl().getDob().toString())));
							//full age if it contains in it String deptArr1	= "1282,1278,1010,1011,1012";
							if(deptArr1.contains(departIdOfEncounter.toString())){
								row.add(new JsonPrimitive(str));
							}else{
								String[] splited = str.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
								}else {
									row.add(new JsonPrimitive("0 yrs"));
								}
							}
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Gender
						if(bookBed.getPatientDetailsTbl().getMasterGenderTbl()!=null && !bookBed.getPatientDetailsTbl().getMasterGenderTbl().equals("")){
							row.add(new JsonPrimitive(bookBed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
					}
					String docName = "";
					if(bookBed.getEpisodeDetailsTbl()!=null){
						//EpisodeId
						row.add(new JsonPrimitive(bookBed.getEpisodeDetailsTbl().getEpisodeId()));
						//Speciality
						if(bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
							row.add(new JsonPrimitive(bookBed.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(bookBed.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null ){
							//Doctor Name
							docName = util.getDoctorFullName(bookBed.getEpisodeDetailsTbl().getEmpDetailsTbl());
							row.add(new JsonPrimitive(docName));
						}else{
							row.add(new JsonPrimitive(""));
						}
					}else{
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
						row.add(new JsonPrimitive(""));
					}
					//Admission Date
					row.add(new JsonPrimitive(util.convertDateTimeFormat(bookBed.getGeneratedTime())));
					//Bed Name
					if(bookBed.getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getBedName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room Name
					if(bookBed.getMasterRateTypeTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterRateTypeTbl().getRateTypeDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Tat Status
					if(bookBed.getTurnAroundNurseTbl()!=null && bookBed.getTurnAroundNurseTbl().getStatus()!=null && !bookBed.getTurnAroundNurseTbl().getStatus().equals("") ){
						row.add(new JsonPrimitive(bookBed.getTurnAroundNurseTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//EpisodeType
					if(bookBed!=null && bookBed.getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Ot Status
					String status = nurseDao.getOtDetails(bookBed.getEpisodeDetailsTbl().getEpisodeId());
					if(status!=null && !status.equalsIgnoreCase("")){
						row.add(new JsonPrimitive(status));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//bedId
					if(bookBed.getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getBedId()));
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
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}		
	}
	
	public ActionForward transferERToIp(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			String patientId			=	request.getParameter("patientId");
			String episodeId			=	request.getParameter("episodeId");
			String tatId				=	request.getParameter("trTatId");
			PatientDetailsTbl patient	=	 null;
			
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				patient	=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0);
				if(patient!=null){
					request.setAttribute("patientDetails", patient);
					request.setAttribute("transferEpisode", episodeId);
					request.setAttribute("trTatId", tatId);
				}
				request.setAttribute("epsiodeTypeAtReload","IPD");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("encSuccess");
	}
}
