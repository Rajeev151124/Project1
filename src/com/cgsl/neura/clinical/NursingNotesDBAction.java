package com.cgsl.neura.clinical;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCareTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NurseWorkListVO;
import com.cgsl.neura.bean.NursingNotesTbl;
import com.cgsl.neura.bean.PatientCareTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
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
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class NursingNotesDBAction extends DispatchAction{
	org.apache.log4j.Logger	log 	=	Logger.getLogger(NursingNotesDBAction.class);
	NursingNotesDAO 	nurseDao 	= 	new NursingNotesDAO();
	Utility 			util 		= 	Utility.getInstance();
	public ActionForward fetch(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		
		try{
			resetDetails(request);
			NursingNotesTbl nurseVo = (NursingNotesTbl)form;
			PatientDetailsTbl pat	=	new PatientDetailsTbl();
		    if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
		    	pat.setPatientId(request.getParameter("patientID"));
		    	nurseVo.setPatientDetailsTbl(pat);
		    }
		    Hashtable ht = nurseDao.getPatientDetails(nurseVo);
		    if(ht.get("FormBean")!=null){
		    	nurseVo = (NursingNotesTbl)ht.get("FormBean");
		    }
		    
		    ArrayList list	  = 	nurseDao.getCareDoneValues(nurseVo.getPatientDetailsTbl().getPatientId(),nurseVo.getEpisodeDetailsTbl().getEpisodeId());
		    
		    ArrayList listDue = 	nurseDao.getCareDueValues(nurseVo.getPatientDetailsTbl().getPatientId(),nurseVo.getEpisodeDetailsTbl().getEpisodeId());
		    
		    resetDetails(request);
		    if(ht.get("FormBean")!=null){
			     request.setAttribute("PatientInformation",nurseVo);	
				 request.setAttribute("ListOfNurseCares",list);
				 request.setAttribute("ListOfNurseCareDues",listDue);
		    }else {
			   if(ht.get("PatientExist")!=null){
				   request.setAttribute("status","Patient not Exist!");	
			   }
			   if(ht.get("EpisodeOpen")!=null){
				   request.setAttribute("status","Episode not open for this Patient");	
			   }
			   if(ht.get("BedList")!=null){
				   request.setAttribute("status","No Bed Details for this Patient, Please Book Bed.");	
			   }
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		resetDetails(request);
		
		return mapping.findForward("success");
	}
	/**
	 * @param request
	 */
	private void resetDetails(HttpServletRequest request) {
		
		HttpSession sess = request.getSession(false);
		sess.setAttribute("PatientInformation", null);
		sess.setAttribute("ListOfNurseCares", null);
		request.setAttribute("PatientInformation", null);
		request.setAttribute("ListOfNurseCares", null); 
		request.setAttribute("ListOfNurseCareDues", null); 
		sess.setAttribute("ListOfNurseCareDues", null);
		sess.setAttribute("BannerList", null);
	}
	
	/**
	 * @param nurseVo
	 * @param nurseDao
	 * @param request
	 */
	@SuppressWarnings("unused")
	private void setNurseInfo(NursingNotesTbl nurseVo, NursingNotesDAO nurseDao, HttpServletRequest request) {
		
		try{  
			Hashtable ht = nurseDao.getPatientDetails(nurseVo);
			if(ht.get("FormBean")!=null){
				nurseVo = (NursingNotesTbl)ht.get("FormBean");
			}
			ArrayList list = nurseDao.getCareDoneValues(nurseVo.getPatientDetailsTbl().getPatientId(),nurseVo.getEpisodeDetailsTbl().getEpisodeId());
			ArrayList listDue = nurseDao.getCareDueValues(nurseVo.getPatientDetailsTbl().getPatientId(),nurseVo.getEpisodeDetailsTbl().getEpisodeId());
			resetDetails(request);
			if(ht.get("FormBean")!=null){
				request.setAttribute("PatientInformation",nurseVo);	
				request.setAttribute("ListOfNurseCares",list);
				request.setAttribute("ListOfNurseCareDues",listDue);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward searchCareDue(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		int nursingId = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		if(request.getParameter("nursingCategoryAssgnId")!=null && !request.getParameter("nursingCategoryAssgnId").equals("")){
			nursingId = Integer.parseInt(request.getParameter("nursingCategoryAssgnId"));
		}
		Collection<NurseWorkListVO> list	=	new ArrayList<NurseWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		EntityWithPageCount ep	=	nurseDao.searchCareDuePatients(nursingId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId,fromDate,toDate,util.getDateFormat());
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
			if(list!=null && list.size()>0) {
				for(NurseWorkListVO ed : list) {
					JsonArray row 	= 	new JsonArray();
					row.add(new JsonPrimitive(ed.getId()));
					row.add(new JsonPrimitive(ed.getPatientId()));
					String patName="";
					if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
						patName=ed.getFirstName();
					}
					if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
						if(patName.equalsIgnoreCase("")){
							patName=ed.getLastName();
						}else{
							patName=patName+" "+ed.getLastName();
						}
					}
					row.add(new JsonPrimitive(patName));
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					row.add(new JsonPrimitive(ed.getDueInst()));
					row.add(new JsonPrimitive(ed.getUom()));
					if(ed.getMaterialDesc()!=null && !ed.getMaterialDesc().equals("")){
					    row.add(new JsonPrimitive(ed.getMaterialDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getInstructions()!=null && !ed.getInstructions().equals("")){
					    row.add(new JsonPrimitive(ed.getInstructions()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getRouteOfAdm()!=null && !ed.getRouteOfAdm().equals("")){
					    row.add(new JsonPrimitive(ed.getRouteOfAdm()));
					}else{
					    row.add(new JsonPrimitive(""));
					}
					if(ed.getDosage()!=null && !ed.getDosage().equals("")){
						   row.add(new JsonPrimitive(ed.getDosage()));
					}else{
							row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(ed.getIntervel()));
					row.add(new JsonPrimitive(ed.getNoOfEntry()));
					row.add(new JsonPrimitive(ed.getInstBy()));
					if(ed.getCareGiveDate() != null ){
					row.add(new JsonPrimitive(sdf1.format(ed.getCareGiveDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(sdf.format(ed.getDateNTime())));
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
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
	public ActionForward searchCareDone(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		int nursingId = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		MasterLocationTbl mlt =null;
		Integer locId=0;
		if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}
		if(request.getParameter("nursingCategoryAssgnId")!=null && !request.getParameter("nursingCategoryAssgnId").equals("")){
			nursingId = Integer.parseInt(request.getParameter("nursingCategoryAssgnId"));
		}
		Collection<NurseWorkListVO> list	=	new ArrayList<NurseWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		EntityWithPageCount ep	=	nurseDao.searchCareDonePatients(nursingId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId,fromDate,toDate,util.getDateFormat());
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
			for(NurseWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getPatientId()));
				String patName="";
				if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
					patName=ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed.getLastName();
					}else{
						patName=patName+" "+ed.getLastName();
					}
				}
				row.add(new JsonPrimitive(patName));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getNurseActId()));
				row.add(new JsonPrimitive(ed.getDoneInst()));
				row.add(new JsonPrimitive(ed.getInstDesc()));
				if(ed.getMaterialDesc()!=null && !ed.getMaterialDesc().equals("")){
				    row.add(new JsonPrimitive(ed.getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getInstructions()!=null && !ed.getInstructions().equals("")){
				    row.add(new JsonPrimitive(ed.getInstructions()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getRouteOfAdm()!=null && !ed.getRouteOfAdm().equals("")){
				    row.add(new JsonPrimitive(ed.getRouteOfAdm()));
				}else{
				    row.add(new JsonPrimitive(""));
				}
				if(ed.getDosage()!=null && !ed.getDosage().equals("")){
					   row.add(new JsonPrimitive(ed.getDosage()));
				}else{
						row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(ed.getIntervel()));
				row.add(new JsonPrimitive(ed.getNoOfEntry()));
				row.add(new JsonPrimitive(ed.getInstBy()));
				row.add(new JsonPrimitive(ed.getUserName()));
				row.add(new JsonPrimitive(sdf.format(ed.getDateNTime())));
				row.add(new JsonPrimitive(ed.getEvaluation()));
				row.add(new JsonPrimitive(sdf1.format(ed.getCareGiveDate())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward dueSearchUpdate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			BookBedTbl	bookBed	=	null;
			MasterBedTbl masterBed = null;
			EmpDetailsTbl consultingId = null;
			EmpDetailsTbl nursingingId = null;
			String message = "failure";
			String patId=""; 
			String epiId="";
			Date evaDate=null;
			int id = Integer.parseInt(request.getParameter("id"));
			if(id!=0){
				NurseIpInstructionTbl nurseIpInst2 = (NurseIpInstructionTbl)util.getObject("NurseIpInstructionTbl","id","", id, 0);
				evaDate=nurseIpInst2.getCareGiveDate();
			}
			
			    Date date2 = new Date();  
			    
			if(!evaDate.after(date2)){
			if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
				//String action = request.getParameter("value");
				//
				NurseIpInstructionTbl nurseIpInst = (NurseIpInstructionTbl)util.getObject("NurseIpInstructionTbl","id","", id, 0);
				if(nurseIpInst!=null && nurseIpInst.getPatientDetailsTbl()!=null){
					patId = nurseIpInst.getPatientDetailsTbl().getPatientId();
				}
				if(nurseIpInst!=null && nurseIpInst.getEpisodeDetailsTbl()!=null){
					epiId = nurseIpInst.getEpisodeDetailsTbl().getEpisodeId();
				}
				
				bookBed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epiId);
				//inserting record into NursingNotesTbl
				NursingNotesTbl nurseVo = new NursingNotesTbl();
				pat = new PatientDetailsTbl();
				pat.setPatientId(patId);
				nurseVo.setPatientDetailsTbl(pat);
				
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(epiId);
				nurseVo.setEpisodeDetailsTbl(episode);
				
				if(bookBed!=null && bookBed.getEmpDetailsTbl()!=null){
					consultingId = new EmpDetailsTbl();
					consultingId.setEmployeeId(bookBed.getEmpDetailsTbl().getEmployeeId());
				}
				nurseVo.setEmpDetailsTblByConsultantId(consultingId);
				if(bookBed!=null && bookBed.getMasterBedTbl()!=null){
					masterBed = new MasterBedTbl();
					masterBed.setBedId(bookBed.getMasterBedTbl().getBedId());
				}
				nurseVo.setMasterBedTbl(masterBed);
				
				if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
					nurseVo.setNursingNotesDesc(request.getParameter("value"));
				}
				HttpSession session1			=	request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
				Date date	=	new Date();
			    Calendar cal = Calendar.getInstance();
				cal.getTime();
				nurseVo.setCreatedDate(date);
				nurseVo.setCreatedTime(cal.getTime());
				nurseVo.setCreatedBy(genBy);
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null && !user.getEmpDetailsTbl().getEmployeeId().equals("") ){
					nursingingId = new EmpDetailsTbl();
					nursingingId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//Nurse Id
				}
				nurseVo.setEmpDetailsTblByNurseId(nursingingId);
				String nid=null;
				nid = util.getCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(nid!=null && nid!="") {
					nurseVo.setNursingNotesId(nid);
				}
				boolean saveflag = util.save(nurseVo);	
				if(saveflag){
					util.updateCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId(),nid);
					//inserting record into PatientCareTbl
					if(nurseIpInst!=null && !nurseIpInst.equals("")){
						HttpSession session				=	request.getSession(false);
						UserProfilesTbl user1			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						MasterLocationTbl mlt =null;
										Integer locId=0;
										if(user1!=null && user1.getMasterLocationTbl()!=null && user1.getMasterLocationTbl().getLocationId()!=null){
										locId=user1.getMasterLocationTbl().getLocationId();
										}
						PatientCareTbl careVo = new PatientCareTbl();
						NurseIpInstructionTbl niit = new NurseIpInstructionTbl();
						niit.setId(nurseIpInst.getId());
						careVo.setNurseIpInstructionTbl(niit);
						careVo.setProcessId(nurseVo.getNursingNotesId());
						PatientDetailsTbl npat= new PatientDetailsTbl();
						npat.setPatientId(nurseVo.getPatientDetailsTbl().getPatientId());
						careVo.setPatientDetailsTbl(npat);
						EpisodeDetailsTbl nepisode  = new EpisodeDetailsTbl();
						nepisode.setEpisodeId(nurseVo.getEpisodeDetailsTbl().getEpisodeId());
						careVo.setEpisodeDetailsTbl(nepisode);
						careVo.setEmpDetailsTblByDoctor(consultingId);
						careVo.setEmpDetailsTblByNurse(nursingingId);
						careVo.setNurseIpInstructionTbl(nurseIpInst);
		                careVo.setInstDesc(nurseIpInst.getDescription());
		                careVo.setInstDate(nurseIpInst.getCareGiveDate());
						careVo.setPatientCareDate(date);
						careVo.setStartDate(date);
						careVo.setEndDate(date);
						careVo.setCareGiveDate(nurseIpInst.getCareGiveDate());						careVo.setCareGiveDate(date);
						careVo.setGeneratedTime(date);						careVo.setCaptureFrom("Nursing Notes");
						careVo.setNoOfEntries(nurseIpInst.getNoOfEntries());
						careVo.setIntervals(nurseIpInst.getIntervals());
						if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
							careVo.setDescription(request.getParameter("value"));
						}
						MasterCareTypeTbl ctype= new MasterCareTypeTbl();
						ctype.setCareId(nurseIpInst.getMasterCareTypeTbl().getCareId());
						careVo.setMasterCareTypeTbl(ctype);
						
						careVo.setIsCareGiven((byte)1);
						if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
							mlt=new MasterLocationTbl();
							mlt.setLocationId(locId);
							careVo.setMasterLocationTbl(mlt);
						}
		                careVo.setLineItemId(1);
						util.save(careVo);
					}
					//Updating caregiven value in NurseIpInstructionTbl
					nurseDao.updateCareDueValues(nurseIpInst.getId());
					//inserting record into NurseActivityTbl
					NurseActivityTbl nactivity = new NurseActivityTbl();
					EmpDetailsTbl emp = new EmpDetailsTbl();
					emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//this is nurse id
					nactivity.setEmpDetailsTbl(emp);
					nactivity.setNurseAtivityName("Nursing Notes");
					nactivity.setProcessId(nid);
					util.save(nactivity);
					message = "Saved Successfully";
				}else{
					message = "Failed To Create Nursing Notes ";
				}
			}else{
				message = "Evaluation is Required";
			}}else{
				message = "Evaluation cannot be Confirmed for future Date";
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(message);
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
	public ActionForward saveCareGiven(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		
		
		String msg="";
		try{
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date resultDate		 			=	new Date(serverTime);
				NursingNotesTbl nurseVo = (NursingNotesTbl)form;
				PatientDetailsTbl pat	=	null;
				EpisodeDetailsTbl episode = new EpisodeDetailsTbl();
				MasterBedTbl bed = null;
				EmpDetailsTbl consultingid = null;
				MasterCareTypeTbl mct = null;
				BookBedTbl bookBedBean = null;
				EmpDetailsTbl nursingingid = new EmpDetailsTbl();
				if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
					bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
				}
				//Inserting record into NursingNotes Table
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				nurseVo.setPatientDetailsTbl(pat);
				if(bookBedBean!=null && bookBedBean.getEpisodeDetailsTbl()!=null){
					episode = new EpisodeDetailsTbl();
					episode.setEpisodeId(bookBedBean.getEpisodeDetailsTbl().getEpisodeId());
				}
				nurseVo.setEpisodeDetailsTbl(episode);
				if(bookBedBean!=null && bookBedBean.getEmpDetailsTbl()!=null){
					consultingid = new EmpDetailsTbl();
					consultingid.setEmployeeId(bookBedBean.getEmpDetailsTbl().getEmployeeId());
				}
				nurseVo.setEmpDetailsTblByConsultantId(consultingid);
				if(bookBedBean!=null && bookBedBean.getMasterBedTbl()!=null){
					bed = new MasterBedTbl();
					bed.setBedId(bookBedBean.getMasterBedTbl().getBedId());
				}
				nurseVo.setMasterBedTbl(bed);
				HttpSession session			=	request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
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
				Date date	=	new Date();
			    Calendar cal = Calendar.getInstance();
				cal.getTime();
				
				nurseVo.setCreatedDate(date);
				nurseVo.setCreatedTime(cal.getTime());
				nurseVo.setCreatedBy(genBy);
				nursingingid.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
				nurseVo.setEmpDetailsTblByNurseId(nursingingid);
				
				int tcount=0;
				String count1 = request.getParameter("ipinsttablelength");
				if(!count1.equals("")){
					int length1 = Integer.parseInt(count1);
					if(length1>0)
						tcount++;		
				}
				String nid=null;
				if(tcount>0){
					nid = util.getCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(nid!=null && nid!="") {
						nurseVo.setNursingNotesId(nid);
					}
					boolean saveflag = util.save(nurseVo);	
					if(saveflag){
						util.updateCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId(),nid);
						String count = request.getParameter("ipinsttablelength");
						
						int row=1;
						if(!count.equals("")){
							int length = Integer.parseInt(count);
							for(int i=1;i<=length;i++){
								try{
									//Inserting into Patient Care Table
									MasterLocationTbl mlt =null;
									Integer locId=0;
									if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
										locId=user.getMasterLocationTbl().getLocationId();
									}
									PatientCareTbl careVo = new PatientCareTbl();
									careVo.setProcessId(nurseVo.getNursingNotesId());
									careVo.setPatientDetailsTbl(pat);
									careVo.setEpisodeDetailsTbl(episode);
									careVo.setEmpDetailsTblByDoctor(consultingid);
									careVo.setEmpDetailsTblByNurse(nursingingid);
					                careVo.setUomId("Days");
									careVo.setPatientCareDate(date);
					                careVo.setGeneratedTime(resultDate);
									careVo.setStartDate(date);
									careVo.setEndDate(date);
									careVo.setInstDesc("Days");
									careVo.setCareGiveDate(date);
									careVo.setCaptureFrom("Nursing Notes Care Given");
									careVo.setNoOfEntries(new Integer(request.getParameter("noOfEntries"+i)).intValue());
									careVo.setIntervals(new Integer(request.getParameter("intraval"+i)).intValue());
									if(request.getParameter("plannedCare"+i)!=null && !request.getParameter("plannedCare"+i).equals("")){
										mct = new MasterCareTypeTbl();
										mct.setCareId(Integer.parseInt(request.getParameter("plannedCare"+i)));
									}
									if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
										mlt=new MasterLocationTbl();
										mlt.setLocationId(locId);
										careVo.setMasterLocationTbl(mlt);
									}
									careVo.setMasterCareTypeTbl(mct);
									careVo.setIsCareGiven((byte)1);
					                careVo.setLineItemId(row++);
					                careVo.setDescription(request.getParameter("evaluation"+i));
									 util.save(careVo);
								}catch(Exception e){
									e.printStackTrace();
								}
							}
						}
						if(tcount>0){
							//Inserting record into NurseActivityTbl
							NurseActivityTbl nactivity = new NurseActivityTbl();
							nactivity.setEmpDetailsTbl(nursingingid);
							nactivity.setNurseAtivityName("Nursing Notes Care Given");
							nactivity.setProcessId(nid);
							util.save(nactivity);
						}
						response.getWriter().print("Nursing Notes Created Successfully with id : "+nid);
					}else{
						response.getWriter().print("Failed To Create Nursing Notes");
					}
				}else{
					response.getWriter().print("Please provide Planned Care Information");
				}
				request.setAttribute("Success",msg);
				response.setContentType("text/html");
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
public ActionForward dueSearchUpdateOp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl episode = null;
			BookBedTbl	bookBed	=	null;
			MasterBedTbl masterBed = null;
			EmpDetailsTbl consultingId = null;
			EmpDetailsTbl nursingingId = null;
			String message = "failure";
			String patId=""; 
			String epiId="";
			Date evaDate=null;
			int id = Integer.parseInt(request.getParameter("id"));
			if(id!=0){
				NurseIpInstructionTbl nurseIpInst2 = (NurseIpInstructionTbl)util.getObject("NurseIpInstructionTbl","id","", id, 0);
				evaDate=nurseIpInst2.getCareGiveDate();
			}
			
			    Date date2 = new Date();  
			    
			if(!evaDate.after(date2)){
			if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
				NurseIpInstructionTbl nurseIpInst = (NurseIpInstructionTbl)util.getObject("NurseIpInstructionTbl","id","", id, 0);
				if(nurseIpInst!=null && nurseIpInst.getPatientDetailsTbl()!=null){
					patId = nurseIpInst.getPatientDetailsTbl().getPatientId();
				}
				if(nurseIpInst!=null && nurseIpInst.getEpisodeDetailsTbl()!=null){
					epiId = nurseIpInst.getEpisodeDetailsTbl().getEpisodeId();
				}
				
				bookBed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epiId);
				//inserting record into NursingNotesTbl
				NursingNotesTbl nurseVo = new NursingNotesTbl();
				pat = new PatientDetailsTbl();
				pat.setPatientId(patId);
				nurseVo.setPatientDetailsTbl(pat);
				
				episode = new EpisodeDetailsTbl();
				episode.setEpisodeId(epiId);
				nurseVo.setEpisodeDetailsTbl(episode);
				
				if(bookBed!=null && bookBed.getEmpDetailsTbl()!=null){
					consultingId = new EmpDetailsTbl();
					consultingId.setEmployeeId(bookBed.getEmpDetailsTbl().getEmployeeId());
				}
				nurseVo.setEmpDetailsTblByConsultantId(consultingId);
				if(bookBed!=null && bookBed.getMasterBedTbl()!=null){
					masterBed = new MasterBedTbl();
					masterBed.setBedId(bookBed.getMasterBedTbl().getBedId());
				}
				nurseVo.setMasterBedTbl(masterBed);
				
				if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
					nurseVo.setNursingNotesDesc(request.getParameter("value"));
				}
				HttpSession session1			=	request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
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
				Date date	=	new Date();
			    Calendar cal = Calendar.getInstance();
				cal.getTime();
				nurseVo.setCreatedDate(date);
				nurseVo.setCreatedTime(cal.getTime());
				nurseVo.setCreatedBy(genBy);
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null && !user.getEmpDetailsTbl().getEmployeeId().equals("") ){
					nursingingId = new EmpDetailsTbl();
					nursingingId.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//Nurse Id
				}
				nurseVo.setEmpDetailsTblByNurseId(nursingingId);
				String nid = util.getCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(nid!=null && nid!="") {
					nurseVo.setNursingNotesId(nid);
				}
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date resultDate		 			=	new Date(serverTime);
				boolean saveflag = util.save(nurseVo);	
				if(saveflag){
					util.updateCurrentRunningNumber(1044,year,user.getMasterServiceEntityTbl().getServiceEntityId(),nid);
					//inserting record into PatientCareTbl
					if(nurseIpInst!=null && !nurseIpInst.equals("")){
						HttpSession session				=	request.getSession(false);
						UserProfilesTbl user1			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						MasterLocationTbl mlt =null;
										Integer locId=0;
										if(user1!=null && user1.getMasterLocationTbl()!=null && user1.getMasterLocationTbl().getLocationId()!=null){
										locId=user1.getMasterLocationTbl().getLocationId();
										}
						PatientCareTbl careVo = new PatientCareTbl();
						NurseIpInstructionTbl niit = new NurseIpInstructionTbl();
						niit.setId(nurseIpInst.getId());
						careVo.setNurseIpInstructionTbl(niit);
						careVo.setProcessId(nurseVo.getNursingNotesId());
						PatientDetailsTbl npat= new PatientDetailsTbl();
						npat.setPatientId(nurseVo.getPatientDetailsTbl().getPatientId());
						careVo.setPatientDetailsTbl(npat);
						EpisodeDetailsTbl nepisode  = new EpisodeDetailsTbl();
						nepisode.setEpisodeId(nurseVo.getEpisodeDetailsTbl().getEpisodeId());
						careVo.setEpisodeDetailsTbl(nepisode);
						careVo.setEmpDetailsTblByDoctor(consultingId);
						careVo.setEmpDetailsTblByNurse(nursingingId);
						careVo.setInstDesc(nurseIpInst.getDescription());
			            careVo.setInstDate(nurseIpInst.getCareGiveDate());
						careVo.setPatientCareDate(date);
						careVo.setStartDate(date);
						careVo.setEndDate(date);
						careVo.setCareGiveDate(resultDate);
						
						careVo.setCaptureFrom("Nursing Notes");
						careVo.setNoOfEntries(nurseIpInst.getNoOfEntries());
						careVo.setIntervals(nurseIpInst.getIntervals());
						if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
							careVo.setDescription(request.getParameter("value"));
						}
						MasterCareTypeTbl ctype= new MasterCareTypeTbl();
						ctype.setCareId(nurseIpInst.getMasterCareTypeTbl().getCareId());
						careVo.setMasterCareTypeTbl(ctype);
						if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
							mlt=new MasterLocationTbl();
							mlt.setLocationId(locId);
							careVo.setMasterLocationTbl(mlt);
						}
						careVo.setIsCareGiven((byte)1);
				
		                careVo.setLineItemId(1);
						util.save(careVo);
					}
					//Updating caregiven value in NurseIpInstructionTbl
					nurseDao.updateCareDueValues(nurseIpInst.getId());
					//inserting record into NurseActivityTbl
					NurseActivityTbl nactivity = new NurseActivityTbl();
					EmpDetailsTbl emp = new EmpDetailsTbl();
					emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//this is nurse id
					nactivity.setEmpDetailsTbl(emp);
					nactivity.setNurseAtivityName("Nursing Notes");
					nactivity.setProcessId(nid);
					util.save(nactivity);
					message = "Saved Successfully";
				}else{
					message = "Failed To Create Nursing Notes ";
				}
			}else{
				message = "Evaluation is Required";
			}}else{
				message = "Evaluation cannot be Confirmed for future Date";
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(message);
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
	public ActionForward searchNurseWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		int floorId = 0;
		int nursingId = 0;
		String patientID	=	"";
		String deptArr1	= "1282,1278,1010,1011,1012";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat dateAndTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		if(request.getParameter("nursingId")!=null && !request.getParameter("nursingId").equals("Select") && !request.getParameter("nursingId").equals("")){
			nursingId = Integer.parseInt(request.getParameter("nursingId"));
		}
		if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
			floorId = Integer.parseInt(request.getParameter("floorId"));
		}
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientID = request.getParameter("patientId");
		}
		String epiPayer ="";
		
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nurseDao.searchNurseWL(nursingId,floorId,patientID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		Collection<Object[]> list	=	ep.getObjects();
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
			String status = "";
			if(list!=null && list.size()>0){
				for(Object[] bookBed : list) {
					Integer departIdOfEncounter=0;
					if(bookBed[0] !=null){						
						departIdOfEncounter	=	Integer.parseInt(bookBed[0].toString());		//dept id				
					}
					JsonArray row 	= 	new JsonArray();
					
					
					if(bookBed[1] !=null){
						row.add(new JsonPrimitive(bookBed[1].toString()));                                  //tat nurse id
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					
					if(bookBed[2] !=null){
						row.add(new JsonPrimitive(bookBed[2].toString()));                                  // patient id
					}else{
						row.add(new JsonPrimitive(""));
					}
					String patName="";
					if(bookBed[3] !=null){
						patName = bookBed[3].toString();                         							//title desc 
					}
					if(bookBed[4] !=null){
						patName = patName+" "+bookBed[4].toString();												//first name
					}
					if(bookBed[5] !=null){
						patName = patName+" "+bookBed[5].toString();														//middle name
					}
					if(bookBed[6] !=null){
						patName = patName+" "+bookBed[6].toString();														//last name
					}						
					row.add(new JsonPrimitive(patName));
					

					if(bookBed[7] !=null){																				//age
						String str = util.convertDatetoAge(sdf.format((Date)bookBed[7]));
						
						if(deptArr1.contains(departIdOfEncounter.toString())){
							row.add(new JsonPrimitive(str));
						}else{
							String[] splited = str.split("\\s+");
							if(splited.length>=2){
								row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
							}else {
								row.add(new JsonPrimitive("0 yrs"));
							}
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					if(bookBed[8] !=null){
						row.add(new JsonPrimitive(bookBed[8].toString()));																//gender 
					}else{
						row.add(new JsonPrimitive(""));					}
					
					
					if(bookBed[9] !=null) {
						row.add(new JsonPrimitive(bookBed[9].toString()));																	//episode id 
						if(bookBed[10] !=null){
							row.add(new JsonPrimitive(bookBed[10].toString()));																	//department desc
						}else{
							row.add(new JsonPrimitive(""));	
						}
						String docName="";
						if(bookBed[11] !=null){ 
							docName = bookBed[11].toString();                                                                           //employee title desc
						}
						if(bookBed[12] !=null){
							docName = docName+" "+bookBed[12].toString();                                                               // first name
						}
						if(bookBed[13] !=null){
							docName = docName+" "+bookBed[13].toString(); 																	//middle name
						}
						if(bookBed[14] !=null){
							docName = docName+" "+bookBed[14].toString();                                                                // last name 
						}
						if(bookBed[15] !=null){
							docName = docName+"( "+bookBed[15].toString()+")"; 																//qualification  
						}
						row.add(new JsonPrimitive(docName));	
						}else{
							row.add(new JsonPrimitive(""));	
							row.add(new JsonPrimitive(""));	
							row.add(new JsonPrimitive(""));	
					}
					
					
					if(bookBed[16]!=null){
						row.add(new JsonPrimitive(dateAndTime.format((Date)bookBed[16])));		//	generated time
					}else{
						row.add(new JsonPrimitive(""));	
					}
																		
					if(bookBed[17] != null){
						row.add(new JsonPrimitive(bookBed[17].toString()));																				//bed name
					}else{
						row.add(new JsonPrimitive(""));	
					}
					if(bookBed[18] !=null){
						row.add(new JsonPrimitive(bookBed[18].toString()));																					//rate type desc
					}else{
						row.add(new JsonPrimitive(""));	
					}
					if(bookBed[19] != null){
						if(bookBed[19].toString().equalsIgnoreCase("Prepare Discharge Advices")){				
							row.add(new JsonPrimitive("Prepare Discharge Advice"));																					//tat status
						}else{
							row.add(new JsonPrimitive(bookBed[19].toString()));
						}
					}else{
						row.add(new JsonPrimitive(""));	
					}
					if(bookBed[20] != null){
						row.add(new JsonPrimitive(bookBed[20].toString()));																					//episode type
					}else{
						row.add(new JsonPrimitive(""));	
					}
					
					
					status = nurseDao.getOtDetails(bookBed[9].toString());
					if(status!=null && !status.equalsIgnoreCase("")){
						row.add(new JsonPrimitive(status));
					}else{
						row.add(new JsonPrimitive(""));	
					}
					if(bookBed[21] != null){
						row.add(new JsonPrimitive(bookBed[21].toString()));																						//bed id
					}else{
						row.add(new JsonPrimitive(""));	
					}
				
					String financeStatus = nurseDao.getFinanceStatus(bookBed[9].toString());
					if(financeStatus!=null && !financeStatus.equalsIgnoreCase("")){
						row.add(new JsonPrimitive(financeStatus));
					}else{
						row.add(new JsonPrimitive(""));	
					}
					if(bookBed[9]!=null && bookBed[2]!=null){
						epiPayer= util.getPatientPayerType(bookBed[2].toString(),bookBed[9].toString());
						row.add(new JsonPrimitive(epiPayer));
					}else{
						row.add(new JsonPrimitive(""));	
					}
					
					row.add(new JsonPrimitive("Rx"));	
					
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
	public ActionForward searchErToIpWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		Collection<BookBedTbl> list	=	new ArrayList<BookBedTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nurseDao.searchErToIpWL(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//Tat Id
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Id
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient  name
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Age
					if(obj.length>=4 && obj[3]!=null){
						String[] splited = util.convertDatetoAge(sdf1.format((Date) obj[3])).split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//EpisodeId-5
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Speciality
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Doctor Name
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Adm Date-8
					if(obj.length>=9 && obj[8]!=null){
						row.add(new JsonPrimitive(util.convertDateFormat((Date)obj[8])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Bed Name
					if(obj.length>=10 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room Name
					if(obj.length>=11 && obj[10]!=null){
						row.add(new JsonPrimitive(obj[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//TAT Status
					if(obj.length>=12 && obj[11]!=null){
						row.add(new JsonPrimitive(obj[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Episode Type
					if(obj.length>=13 && obj[12]!=null){
						row.add(new JsonPrimitive(obj[12].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Bed Id
					if(obj.length>=14 && obj[13]!=null){
						row.add(new JsonPrimitive(obj[13].toString()));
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
	
	
	public ActionForward updateTurnAroundStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			int tatNurseId = 0;
			String action = "";
			String episodeId = "";
			String patientId = "";
			String episodeType = "";
			int bedId = 0;
			String currentAction="";
			EpisodeDetailsTbl epi = null;
			PatientDetailsTbl pat = null;
			if(request.getParameter("id")!=null && !request.getParameter("id").equals("")){
				tatNurseId = Integer.parseInt(request.getParameter("id"));
			}
			if(request.getParameter("value")!=null && !request.getParameter("value").equals("")){
				action = request.getParameter("value");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				epi = new EpisodeDetailsTbl();
				epi.setEpisodeId(episodeId);
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType = request.getParameter("episodeType");
			}
			if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
				bedId = Integer.parseInt(request.getParameter("bedId"));
			}
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			TurnAroundNurseTbl turn				=	(TurnAroundNurseTbl)util.getObject("TurnAroundNurseTbl","tatNurseId","", tatNurseId, 0);
			if(turn!=null){
				if(action.equalsIgnoreCase("occupiedNArrived")){
					currentAction="Arrived and Occupied";
					turn.setArrviedTime(resultdate);
					HttpSession session1			=	request.getSession(false);
					UserProfilesTbl user = (UserProfilesTbl)session1.getAttribute("LoginDetails");
					String genBy = user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					NurseActivityTbl nbean = new NurseActivityTbl();
					nbean.setEmpDetailsTbl(user.getEmpDetailsTbl());
					nbean.setNurseAtivityName("IP Nursing WorkList");
					nbean.setProcessId(String.valueOf(tatNurseId));//TurnAroundNurseId
					
					util.save(nbean);
					nurseDao.updateMasterBed(bedId,null);
					nurseDao.conformService(patientId,episodeId,null);
					
					if(episodeType!=null && episodeType.equalsIgnoreCase("ipd")){
						EpisodePayerPlanTbl  epPlan=util.getActivePayerPlanForPatient(patientId, episodeId);
						String payer	=	"";
						String cusAcGrp	=	"";
						int ratetype	=	0;
						String payerTarrif="";
						Double interPatCat	=	0.00;
						byte isCommonServicesFeeApplicable = 0;
						MsCustomerSpTbl custObj=new MsCustomerSpTbl();
						if(epPlan!=null){
							custObj		=	epPlan.getMsCustomerSpTbl();
							if(custObj!=null && custObj.getIsCommonServicesFeeApplicable()!=null){
								isCommonServicesFeeApplicable = custObj.getIsCommonServicesFeeApplicable();
							}
							payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
							cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
							ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
							payerTarrif =	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
							if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
								interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
							}
						}
						ArrayList<MsServicePackRateTbl> mrdList = util.getPriceForService(cusAcGrp,"MRDC00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
						if(mrdList!=null && mrdList.size()>0){
							for(MsServicePackRateTbl ms:mrdList){
								
								EpisodeServiceRenderedTbl ep1=new EpisodeServiceRenderedTbl();
								ep1.setGeneratedDate(new Date(System.currentTimeMillis()));
								ep1.setGeneratedTime(new Date(System.currentTimeMillis()));
								ep1.setGeneratedBy(genBy);
								ep1.setServiceAvail((byte)1);
								ep1.setConfirmedQty(1);
								ep1.setQuantity(1);
								ep1.setDeleteFlag((byte)1);
								ep1.setMasterDepartmentTbl(ms.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
								ep1.setMasterMaterialGroupSpTbl(ms.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
								ep1.setMsMatServiceHeaderSpTbl(ms.getMsMatServiceHeaderSpTbl());
								ep1.setMsCustomerSpTbl(ms.getMsCustomerSpTbl());
								ep1.setServicePrice(ms.getCharge());
								if(ms.getServicePackageAlias()!=null){
									ep1.setServiceAlias(ms.getServicePackageAlias());
								}else{
									ep1.setServiceAlias(ms.getMsMatServiceHeaderSpTbl().getMaterialDesc());
								}
								ep1.setAuthorizeFlag((byte)0);
								ep1.setIsCompletelyPaid((byte)0);
								ep1.setProcessId(episodeId);
								ep1.setPatientDetailsTbl(pat);
								ep1.setEpisodeDetailsTbl(epi);
								ep1.setServiceStatus((byte)0);
								ep1.setPaymentFlag((byte)0);
								ep1.setDiscountFlag((byte)0);
								ep1.setBomId(0);
								ep1.setPriority((byte)0);
								ep1.setCaptureFrom("IP Nursing Worklist");
								ep1.setMsServicePackRateTbl(ms);
								ep1.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
								util.save(ep1);
								
							}
						}
						if(epPlan.getMasterRateTypeTbl().getRateTypeCode()!=null && (epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU") || epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU NO COVID")) && isCommonServicesFeeApplicable==1){//ICU Patients only
							//Intensivist Fee
							ArrayList<MsServicePackRateTbl> intvList = util.getPriceForService(cusAcGrp,"INTV00001",payer,payerTarrif, "",ratetype,interPatCat,custObj);
							if(intvList!=null && intvList.size()>0){
								for(MsServicePackRateTbl ms:intvList){
									
									EpisodeServiceRenderedTbl ep1=new EpisodeServiceRenderedTbl();
									ep1.setGeneratedDate(new Date(System.currentTimeMillis()));
									ep1.setGeneratedTime(new Date(System.currentTimeMillis()));
									ep1.setGeneratedBy(genBy);
									ep1.setServiceAvail((byte)1);
									ep1.setConfirmedQty(1);
									ep1.setQuantity(1);
									ep1.setDeleteFlag((byte)1);
									ep1.setMasterDepartmentTbl(ms.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
									ep1.setMasterMaterialGroupSpTbl(ms.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
									ep1.setMsMatServiceHeaderSpTbl(ms.getMsMatServiceHeaderSpTbl());
									ep1.setMsCustomerSpTbl(ms.getMsCustomerSpTbl());
									ep1.setServicePrice(ms.getCharge());
									if(ms.getServicePackageAlias()!=null){
										ep1.setServiceAlias(ms.getServicePackageAlias());
									}else{
										ep1.setServiceAlias(ms.getMsMatServiceHeaderSpTbl().getMaterialDesc());
									}
									ep1.setAuthorizeFlag((byte)0);
									ep1.setIsCompletelyPaid((byte)0);
									ep1.setProcessId(episodeId);
									ep1.setPatientDetailsTbl(pat);
									ep1.setEpisodeDetailsTbl(epi);
									ep1.setServiceStatus((byte)0);
									ep1.setPaymentFlag((byte)0);
									ep1.setDiscountFlag((byte)0);
									ep1.setBomId(0);
									ep1.setPriority((byte)0);
									ep1.setCaptureFrom("IP Nursing Worklist");
									ep1.setMsServicePackRateTbl(ms);
									ep1.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
									util.save(ep1);
								}
							}
							//Electrode Charge
							ArrayList<MsServicePackRateTbl> dmList= util.getPriceForService(cusAcGrp,"FEES00055",payer,payerTarrif,"",ratetype,interPatCat,custObj);
							if(dmList!=null && dmList.size()>0){
								for(MsServicePackRateTbl dep:dmList){
									
									EpisodeServiceRenderedTbl dp=new EpisodeServiceRenderedTbl();
									dp.setGeneratedDate(new Date(System.currentTimeMillis()));
									dp.setGeneratedTime(new Date(System.currentTimeMillis()));
									dp.setGeneratedBy(genBy);
									dp.setServiceAvail((byte)1);
									dp.setConfirmedQty(1);
									dp.setQuantity(1);
									dp.setDeleteFlag((byte)1);
									if(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
										dp.setMasterDepartmentTbl(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
									}
									dp.setMasterMaterialGroupSpTbl(dep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
									dp.setMsMatServiceHeaderSpTbl(dep.getMsMatServiceHeaderSpTbl());
									dp.setMsCustomerSpTbl(dep.getMsCustomerSpTbl());
									dp.setServicePrice(dep.getCharge());
									if(dep.getServicePackageAlias()!=null){
										dp.setServiceAlias(dep.getServicePackageAlias());
									}else{
										dp.setServiceAlias(dep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
									}
									dp.setAuthorizeFlag((byte)0);
									dp.setIsCompletelyPaid((byte)0);
									dp.setProcessId(episodeId);
									dp.setPatientDetailsTbl(pat);
									dp.setEpisodeDetailsTbl(epi);
									dp.setServiceStatus((byte)0);
									dp.setPaymentFlag((byte)0);
									dp.setDiscountFlag((byte)0);
									dp.setBomId(0);
									dp.setCaptureFrom("IP Nursing Worklist");
									dp.setMsServicePackRateTbl(dep);
									dp.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
									util.save(dp);
								}
							}
						}//For ICU Ratetypes nly
						
					}//For IPD Patients only
				}else if(action.equalsIgnoreCase("prepareDischargeAdv")){
					currentAction="Prepare Discharge Advices";
					turn.setPrepareDischargeTime(resultdate);
				}else if(action.equalsIgnoreCase("discharge")){
					currentAction="Discharge";
					turn.setDischargeTime(resultdate);
				}
				turn.setStatus(currentAction);
				util.update(turn);
				response.setContentType("text/html");
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				response.getWriter().print("success");
			}else{
				response.setContentType("text/html");
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				response.getWriter().print("failure");
			}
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
		}finally{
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
	public ActionForward searchOPNurseWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		HttpSession session		=	request.getSession(false);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Collection<TurnAroundConsTbl> list	=	new ArrayList<TurnAroundConsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	nurseDao.searchOPNurseWL(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(TurnAroundConsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null &&  ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("") && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName() != null && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()+" "+ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getFirstName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl() != null && ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()!=null  && !ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				//Age
				if(ed.getPatientDetailsTbl().getDob()!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(ed.getPatientDetailsTbl().getDob().toString())));
					String[] splited = str.split("\\s+");//Split the string by Spaces
					if(splited.length>=2){
						row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Gender
				if(ed.getPatientDetailsTbl().getMasterGenderTbl()!=null && !ed.getPatientDetailsTbl().getMasterGenderTbl().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeId()));
				//Consulting Doctor
				if(ed.getEmpDetailsTbl()!=null){
					row.add(new JsonPrimitive(ed.getEmpDetailsTbl().getFirstName()+" "+ed.getEmpDetailsTbl().getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Visit Date
				row.add(new JsonPrimitive(util.convertDateFormat(ed.getEpisodeDetailsTbl().getGeneratedDate())));
				// Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episodetype
				if(ed.getEpisodeDetailsTbl()!=null && ed.getEpisodeDetailsTbl().getEpisodeType()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeType()));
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
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward checkFinanceStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			String financeDischargeId = "";
			if(request.getParameter("id")!=null && request.getParameter("episodeId")!=null && !request.getParameter("id").equals("") && !request.getParameter("episodeId").equals("")){
				financeDischargeId = util.getSingleColumnFromTblWithTwoConditions("financialDischargeId","FinancialDischargeTbl","patientDetailsTbl.patientId", request.getParameter("id"), "episodeDetailsTbl.episodeId", request.getParameter("episodeId"));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(financeDischargeId!=null && !financeDischargeId.equalsIgnoreCase("")){
				response.getWriter().print("success");
			}else{
				response.getWriter().print("failure");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("nursingWorkListDef");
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
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward checkDischageCheckListStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String dischargeId = "";
		Session session =null;
		try{
			if(request.getParameter("id")!=null && request.getParameter("episodeId")!=null && !request.getParameter("id").equals("") && !request.getParameter("episodeId").equals("")){
				 session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				dischargeId =	(String)session.createQuery("select  dischargeCheckListId from DischargeCheckListTbl where episodeDetailsTbl.episodeId='"+request.getParameter("episodeId")+"' and patientDetailsTbl.patientId='"+request.getParameter("id")+"' and checkOut='1' ").uniqueResult();
				session.getTransaction().commit();
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(dischargeId!=null && !dischargeId.equals("")){
				response.getWriter().print("success");
			}else{
				response.getWriter().print("failure");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("nursingWorkListDef");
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
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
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
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("encSuccess");
	}
	
	protected ActionForward unspecified(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		return mapping.findForward("noDispatchMethod");
	}
public ActionForward opSearchCareDue(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat	sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		
		Collection<NurseWorkListVO> list	=	new ArrayList<NurseWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		EntityWithPageCount ep	=	nurseDao.searchCareDuePatientsOp( pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId,fromDate,toDate,util.getDateFormat());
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
			if(list != null && list.size() > 0) {
				for(NurseWorkListVO ed : list) {
					JsonArray row 	= 	new JsonArray();
					row.add(new JsonPrimitive(ed.getId()));
					row.add(new JsonPrimitive(ed.getPatientId()));
					String patName="";
					if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
						patName=ed.getFirstName();
					}
					if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
						if(patName.equalsIgnoreCase("")){
							patName=ed.getLastName();
						}else{
							patName=patName+" "+ed.getLastName();
						}
					}
					row.add(new JsonPrimitive(patName));
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					row.add(new JsonPrimitive(ed.getDueInst()));
					row.add(new JsonPrimitive(ed.getUom()));
					if(ed.getMaterialDesc()!=null && !ed.getMaterialDesc().equals("")){
					    row.add(new JsonPrimitive(ed.getMaterialDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getInstructions()!=null && !ed.getInstructions().equals("")){
					    row.add(new JsonPrimitive(ed.getInstructions()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getRouteOfAdm()!=null && !ed.getRouteOfAdm().equals("")){
					    row.add(new JsonPrimitive(ed.getRouteOfAdm()));
					}else{
					    row.add(new JsonPrimitive(""));
					}
					if(ed.getDosage()!=null && !ed.getDosage().equals("")){
						   row.add(new JsonPrimitive(ed.getDosage()));
					}else{
							row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(ed.getIntervel()));
					row.add(new JsonPrimitive(ed.getNoOfEntry()));
					row.add(new JsonPrimitive(ed.getInstBy()));
					row.add(new JsonPrimitive(sdf1.format(ed.getCareGiveDate())));
					row.add(new JsonPrimitive(sdf.format(ed.getDateNTime())));
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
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
public ActionForward opSearchCareDone(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session				=	request.getSession(false);
	UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					Integer locId=0;
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
					locId=user.getMasterLocationTbl().getLocationId();
					}
	
	Collection<NurseWorkListVO> list	=	new ArrayList<NurseWorkListVO>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	Date fromDate			=	null;
	Date toDate				=	null;
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1 != null && !toDate1.equals("")) {
		toDate				=	util.convertStringToDateFormat(toDate1);
	}
	EntityWithPageCount ep	=	nurseDao.searchCareDonePatientsOp(fromDate,toDate,util.getDateFormat(),pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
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
		for(NurseWorkListVO ed : list) {
			JsonArray row 	= 	new JsonArray();
			row.add(new JsonPrimitive(ed.getPatientId()));
			String patName="";
			if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
				patName=ed.getFirstName();
			}
			if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
				if(patName.equalsIgnoreCase("")){
					patName=ed.getLastName();
				}else{
					patName=patName+" "+ed.getLastName();
				}
			}
			row.add(new JsonPrimitive(patName));
			row.add(new JsonPrimitive(ed.getEpisodeId()));
			row.add(new JsonPrimitive(ed.getNurseActId()));
			row.add(new JsonPrimitive(ed.getDoneInst()));
			if(ed.getInstDesc()!=null) {
			     row.add(new JsonPrimitive(ed.getInstDesc()));
			}else {
				 row.add(new JsonPrimitive(""));
			}
			if(ed.getMaterialDesc()!=null && !ed.getMaterialDesc().equals("")){
			    row.add(new JsonPrimitive(ed.getMaterialDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getInstructions()!=null && !ed.getInstructions().equals("")){
			    row.add(new JsonPrimitive(ed.getInstructions()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.getRouteOfAdm()!=null && !ed.getRouteOfAdm().equals("")){
			    row.add(new JsonPrimitive(ed.getRouteOfAdm()));
			}else{
			    row.add(new JsonPrimitive(""));
			}
			if(ed.getDosage()!=null && !ed.getDosage().equals("")){
				   row.add(new JsonPrimitive(ed.getDosage()));
			}else{
					row.add(new JsonPrimitive(""));
			}
			row.add(new JsonPrimitive(ed.getIntervel()));
			row.add(new JsonPrimitive(ed.getNoOfEntry()));
			row.add(new JsonPrimitive(ed.getInstBy()));
			row.add(new JsonPrimitive(ed.getUserName()));
			row.add(new JsonPrimitive(sdf.format(ed.getDateNTime())));
			row.add(new JsonPrimitive(ed.getEvaluation()));
			row.add(new JsonPrimitive(sdf2.format(ed.getCareDate())));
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
		e.printStackTrace();
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
 }
