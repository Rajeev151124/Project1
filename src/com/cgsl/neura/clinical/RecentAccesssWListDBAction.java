package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.administration.DoctorWorkListDAO;
import com.cgsl.neura.bean.PatientAccessTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})

public class RecentAccesssWListDBAction extends DispatchAction {
	org.apache.log4j.Logger	log 	=	Logger.getLogger(NursingNotesDBAction.class);
	NursingNotesDAO 	nurseDao 	= 	new NursingNotesDAO();
	DoctorWorkListDAO dao = new DoctorWorkListDAO();
	Utility 			util 		= 	Utility.getInstance();
	
	public ActionForward recentList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		int floorId = 0;
		int nursingId = 0;
		String patientID	=	"";
		String deptArr1	= "1282,1278,1010,1011,1012";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		if(request.getParameter("nursingId")!=null && !request.getParameter("nursingId").equals("")){
			nursingId = Integer.parseInt(request.getParameter("nursingId"));
		}
		if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
			floorId = Integer.parseInt(request.getParameter("floorId"));
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientID = request.getParameter("patientId");
		}
		
		Collection<PatientAccessTbl> list	=	new ArrayList<PatientAccessTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		EntityWithPageCount ep	=	nurseDao.searchRecentPatientWLForAllUsers(user.getUserId(),nursingId,floorId,patientID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				for(PatientAccessTbl pat : list) {
					Integer departIdOfEncounter=0;
					if(pat.getBookBedTbl().getEpisodeDetailsTbl()!=null && pat.getBookBedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
						if(pat.getBookBedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId()!=null){
							departIdOfEncounter	=	pat.getBookBedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId();
						}
					}
					JsonArray row 	= 	new JsonArray();
					if(pat.getBookBedTbl().getTurnAroundNurseTbl()!=null){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getTurnAroundNurseTbl().getTatNurseId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patName="";
					if(pat.getBookBedTbl().getPatientDetailsTbl()!=null){
						//Patient Id
						row.add(new JsonPrimitive(pat.getBookBedTbl().getPatientDetailsTbl().getPatientId()));
						//Patient Name
						if(pat.getBookBedTbl().getPatientDetailsTbl().getMasterTitleTbl()!=null && pat.getBookBedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							patName = pat.getBookBedTbl().getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(pat.getBookBedTbl().getPatientDetailsTbl().getFirstName()!=null){
							patName = patName+" "+pat.getBookBedTbl().getPatientDetailsTbl().getFirstName();
						}
						if(pat.getBookBedTbl().getPatientDetailsTbl().getMiddleName()!=null){
							patName = patName+" "+pat.getBookBedTbl().getPatientDetailsTbl().getMiddleName();
						}
						if(pat.getBookBedTbl().getPatientDetailsTbl().getLastName()!=null){
							patName = patName+" "+pat.getBookBedTbl().getPatientDetailsTbl().getLastName();
						}
						row.add(new JsonPrimitive(patName));
						//Age
						if(pat.getBookBedTbl().getPatientDetailsTbl().getDob()!=null){
							String str = util.convertDatetoAge(sdf1.format(sdf.parse(pat.getBookBedTbl().getPatientDetailsTbl().getDob().toString())));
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
						if(pat.getBookBedTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && !pat.getBookBedTbl().getPatientDetailsTbl().getMasterGenderTbl().equals("")){
							row.add(new JsonPrimitive(pat.getBookBedTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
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
					if(pat.getBookBedTbl().getEpisodeDetailsTbl()!=null){
						//EpisodeId
						row.add(new JsonPrimitive(pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeId()));
						//Speciality
						if(pat.getBookBedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
							row.add(new JsonPrimitive(pat.getBookBedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && !pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().equals("")){
							if(pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								docName = pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
								docName = docName+" "+pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
							}
							if(pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null){
								docName = docName+" "+pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
							}
							if(pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
								docName = docName+" "+pat.getBookBedTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							//Doctor Name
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
					row.add(new JsonPrimitive(util.convertDateFormat(pat.getBookBedTbl().getGeneratedDate())));
					//Bed Name
					if(pat.getBookBedTbl().getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getMasterBedTbl().getBedName()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room Name
					if(pat.getBookBedTbl().getMasterRateTypeTbl()!=null){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getMasterRateTypeTbl().getRateTypeDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Tat Status
					if(pat.getBookBedTbl().getTurnAroundNurseTbl()!=null && pat.getBookBedTbl().getTurnAroundNurseTbl().getStatus()!=null && !pat.getBookBedTbl().getTurnAroundNurseTbl().getStatus().equals("") ){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getTurnAroundNurseTbl().getStatus()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//EpisodeType
					if(pat.getBookBedTbl()!=null && pat.getBookBedTbl().getEpisodeDetailsTbl()!=null){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeType()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Ot Status
					String status = nurseDao.getOtDetails(pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeId());
					if(status!=null && !status.equalsIgnoreCase("")){
						row.add(new JsonPrimitive(status));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//bedId
					if(pat.getBookBedTbl().getMasterBedTbl()!=null){
						row.add(new JsonPrimitive(pat.getBookBedTbl().getMasterBedTbl().getBedId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//financeDischargeStatus
					if(pat.getBookBedTbl().getEpisodeDetailsTbl()!=null && pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeType()!=null && !pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
						String financeStatus = nurseDao.getFinanceStatus(pat.getBookBedTbl().getEpisodeDetailsTbl().getEpisodeId());
						if(financeStatus!=null && !financeStatus.equalsIgnoreCase("")){
							row.add(new JsonPrimitive(financeStatus));
						}else{
							row.add(new JsonPrimitive(""));
						}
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward recentPaSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session		=	request.getSession(false);
		SimpleDateFormat timeFr	=	new SimpleDateFormat("HH:mm");
		int deptId=0;
		int docId=0;
		if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
			deptId=Integer.parseInt(request.getParameter("deptId"));
		}
		if(request.getParameter("docId")!=null && !request.getParameter("docId").equalsIgnoreCase("")){
			docId=Integer.parseInt(request.getParameter("docId"));
		}
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<PatientAccessTbl> list	=	new ArrayList<PatientAccessTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRecentPRAWL(user,deptId,docId,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(PatientAccessTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getTatId()));
				if(ed.getTurnAroundConsTbl().getTokenNo()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getTokenNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null &&  ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null  && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null  && !ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTurnAroundConsTbl().getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEmpDetailsTbl().getFirstName()+" "+ed.getTurnAroundConsTbl().getEmpDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Action
				if(ed.getTurnAroundConsTbl().getAction() != null) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getAction()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// 
				if(ed.getTurnAroundConsTbl().getStatus() != null) {
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Episode Status
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//appointment time
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl()!=null){
					String time	=	"";
					if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime()!=null){
						time	=	ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getShedulingDetailsTbl().getFromTime() ;
					}
					row.add(new JsonPrimitive(time));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode generated time
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null && ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime()!=null){
					row.add(new JsonPrimitive(timeFr.format(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getGeneratedTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive(""));
				row.add(new JsonPrimitive(""));
				if(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDeptId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getTurnAroundConsTbl().getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getTurnAroundConsTbl().getEmpDetailsTbl().getEmployeeId()));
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

}
