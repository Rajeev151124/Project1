package com.cgsl.neura.administration;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterPatientStatusTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.MedicalDischargeProcedurePerformedTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.OtPoaTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.SurgeonNotesTbl;
import com.cgsl.neura.bean.TurnAroundDischargeTbl;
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
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class MedicalDischargeDBAction extends DispatchAction{
	org.apache.log4j.Logger log=Logger.getLogger(MedicalDischargeDBAction.class);
	Utility util = Utility.getInstance();	
	MedicalDischargeDAO dao=new MedicalDischargeDAO();
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchInitiatePatients(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInitiatePatients(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				for(IPDWorkListVO ed : list) {
					JsonArray row 	= 	new JsonArray();
					//GeneratedDate
					row.add(new JsonPrimitive(ed.getGeneratedDate()));
					//EpisodeId
					row.add(new JsonPrimitive(ed.getEpisodeId()));
					//patientId
					row.add(new JsonPrimitive(ed.getPatientId()));
					//patientName
					String patName="";
					if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
						patName=ed.getFirstName();
					}
					if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
						if(patName.equalsIgnoreCase("")){
							patName=ed.getLastName();
						}else{
							patName = patName+" "+ed.getLastName();
						}
					}
					row.add(new JsonPrimitive(patName));
					//Gender
					row.add(new JsonPrimitive(ed.getGender()));
					//Doc Name
					String docName="";
					if(ed.getDoctorFirstName()!=null && !ed.getDoctorFirstName().equalsIgnoreCase("")){
						docName=ed.getDoctorFirstName();
					}
					if(ed.getDoctorLastName()!=null && !ed.getDoctorLastName().equalsIgnoreCase("")){
						if(docName.equalsIgnoreCase("")){
							docName=ed.getDoctorLastName();
						}else{
							docName=docName+" "+ed.getDoctorLastName();
						}
					}
					row.add(new JsonPrimitive(docName));
					//Department
					row.add(new JsonPrimitive(ed.getDepartmentDesc()));
					//Nursing Station
					row.add(new JsonPrimitive(ed.getNursinStationName()));
					//Room
					row.add(new JsonPrimitive(ed.getRoomName()));
					//Bed
					row.add(new JsonPrimitive(ed.getBedName()));
					//MedicalDischarge
					if(ed.getMedicalDischargeId()!=null && !ed.getMedicalDischargeId().equalsIgnoreCase("")){
						row.add(new JsonPrimitive(ed.getMedicalDischargeId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.getDischargeDate()!=null){
						row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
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

			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	public ActionForward searchDischargeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success="";
		try{
			ArrayList list=new ArrayList();
			MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
			PatientDetailsTbl pat = new PatientDetailsTbl();
			String pid="";
			String episode= "";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				pid=request.getParameter("patientId");
				pat.setPatientId("pid");
				bean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
				episode=request.getParameter("episodeId");
			}
			String medicaldischarge	=	request.getParameter("medicaldischarge");
			//commented  for multiple encounters
			EpisodeDetailsTbl epd = dao.getEpisodeIdForMd(pid,episode);
			BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
			if(book!=null){
				epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
				epd.setBedName(book.getMasterBedTbl().getBedName());
				epd.setMasterBedTbl(book.getMasterBedTbl());
			}
			String epid = epd.getEpisodeId();
			ArrayList unConfirmedList = dao.checkAndGetUnConfirmedServices(pid,epid);
			ArrayList returnUnConfirmedList = dao.checkAndGetReturnUnConfirmedServices(pid,epid);
			if(unConfirmedList.size()==0){
				list=dao.selectFromDb1(pid,epid);
				request.setAttribute("FormBean",list);
				if(list.size()>0){
					Iterator iterator = list.iterator();
					while (iterator.hasNext()) {
						MedicalDischargeDetailsTbl bean1 = (MedicalDischargeDetailsTbl)iterator.next();
						bean1.setEpisodeDetailsTbl(epd);
						bean1.setPatientDetailsTbl(epd.getPatientDetailsTbl());
						bean1.setMedicaldischarge(medicaldischarge);
						request.setAttribute("searchmedicalbean", bean1);
						success="success";
					}
				}
			}else{
				request.setAttribute("ServiceNotConfirmed","service");
				request.setAttribute("patientID", pid);
				request.setAttribute("episodeID", epid);
				request.setAttribute("unConfirmedServicesList", unConfirmedList);
				request.setAttribute("returnUnConfirmedServicesList", returnUnConfirmedList);
				success="pending";
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

			success="failure";
		}
		return mapping.findForward(success);
	}
	
	
	
	public ActionForward saveInitiateDischarge(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MedicalDischargeDetailsTbl bean	=	(MedicalDischargeDetailsTbl)form;
				SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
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
				PatientDetailsTbl pat 			= 	null;
				EpisodeDetailsTbl episode 		= 	null;
				String patientId = "";
				String episodeId = "";
				int bedId = 0;
				String dates="";
				String ddate="";
				String time="";
				String timeMin="";
				String dateTime="";
				SimpleDateFormat sdf2 = null;
				SimpleDateFormat sdf3=null;
				bean.setIsConfirmDeath((byte) 0);//setting zero because of the value will update on confirmDeath.jsp
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					patientId = request.getParameter("patientId");
					pat = new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					episode 	= 	new EpisodeDetailsTbl();
					episode.setEpisodeId(episodeId);
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("admDate")!=null && !request.getParameter("admDate").equals("")){
					bean.setAdmissionDate(sdf.parse(request.getParameter("admDate")));
				}
				if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
					 bedId = Integer.parseInt(request.getParameter("bedId"));
				}
				if(request.getParameter("deathDate1")!=null && !request.getParameter("deathDate1").equals("")){
					bean.setDeathDate(new SimpleDateFormat("dd/MM/yyyy").parse(request.getParameter("deathDate1")));
				}
				//added by Bimal Kumar sahu for restricting the number format exception & DateParse Exception
				sdf2 = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
				if(bean.getDischargeStatus()!=null && !bean.getDischargeStatus().equals("") && bean.getDischargeStatus().equals("Death")) {
				if(request.getParameter("fromHour")!=null && !request.getParameter("fromHour").equals("")&& request.getParameter("fromMin")!=null && !request.getParameter("fromMin").equals("")){
					sdf3 = new SimpleDateFormat("dd-MM-yyyy");
					dates = request.getParameter("deathDate1");
					Date date = sdf.parse(dates);
					ddate = sdf3.format(date);
			 		time  = request.getParameter("fromHour");
			 		timeMin  = request.getParameter("fromMin");
					dateTime = ddate+" "+time+":"+timeMin+":00.0";
			 		bean.setDeathTime(sdf2.parse(dateTime));
				}
				}
				bean.setDischargeDate(new Date(System.currentTimeMillis()));
				bean.setGeneratedDate(new Date(System.currentTimeMillis()));
				bean.setGeneratedTime(new Date(System.currentTimeMillis()));
				bean.setGeneratedBy(genBy);
				bean.setCancelFlag((byte)0);
				bean.setStatus("Advised");
				bean.setStatusUpdatedBy(genBy);
				 Vector vec =  dao.checkServiceCofirmation(request.getParameter("patientId"),request.getParameter("episodeId"));
 		  	 	if(vec.size()==0){
 		  	 		synchronized (this) {
 		  	 			boolean checkFlag=dao.checkMedicalDischarge(request.getParameter("patientId"),request.getParameter("episodeId"));
 		  	 			if(checkFlag){
	 		  	 			int year = Calendar.getInstance().get(Calendar.YEAR);
		 		  	 		String id = util.getCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId());
		 		  	 		if(id!=null && id!="") {
		 		  	 			bean.setDischargeId(id);
		 		  	 		}
		 		  	 		boolean saveflag = dao.save(bean);
		 		  	 		if(saveflag){
		 		  	 			TurnAroundDischargeTbl discharge=new TurnAroundDischargeTbl();
		 		  	 			discharge.setGeneratedDate(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setGeneratedTime(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setMedicalDischargeDetailsTbl(bean);
		 		  	 			discharge.setStatus("Advised");
		 		  	 			discharge.setUserProfilesTbl(user);
		 		  	 			dao.save(discharge);
		 		  	 			 util.updateCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
		 		  	 			 TurnAroundNurseTbl turn = (TurnAroundNurseTbl)util.getObjectWithTwoConditions("TurnAroundNurseTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId);
		 		  	 			 if(turn!=null){
		 		  	 				turn.setStatus("Prepare Discharge Advices");
		 		  	 				turn.setPrepareDischargeTime(new Date(System.currentTimeMillis()));
		 		  	 				util.update(turn);
		 		  	 			 }
		 		  	 			 dao.updateBedStatus(bedId,"MD");//Change Bed status to MD it  means completed Medical Discharge
		 		  	 			 request.setAttribute("status","Initiated Discharge Succesfully with Id:"+id);
		 		  	 		}else{
		 		  	 			request.setAttribute("status","Failed to initiate discharge for patient");
		 		  	 		}
 		  	 			}else{
 		  	 				request.setAttribute("status","Discharge is already Initiated for this patient");
 		  	 			}
					}
 		  	 	}else{
 		  	 	request.setAttribute("status","Services are pending");
 		  	 	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}  catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("success");
	}
	
	public ActionForward calcelInitiateDischarge(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			int bedId = 0;
			if(tp.isTokenValid(request,true)) {
				MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
				HttpSession session=request.getSession(false);
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				MedicalDischargeDetailsTbl mbean=(MedicalDischargeDetailsTbl)util.getObject("MedicalDischargeDetailsTbl", "dischargeId",bean.getDischargeId(), 0,0);
				mbean.setCancelFlag((byte)1);
				mbean.setReasonForCancellation(bean.getReasonForCancellation());
				mbean.setCancelBy(user.getUserName());
				mbean.setCancelDate(new Date(System.currentTimeMillis()));
				boolean saveflag = util.update(mbean);
	  	 		if(saveflag){
	  	 		
	  	 			BookBedTbl bookBed = (BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", mbean.getPatientDetailsTbl().getPatientId(), "episodeDetailsTbl.episodeId", mbean.getEpisodeDetailsTbl().getEpisodeId());
	  	 			if(bookBed!=null){
	  	 				bedId = bookBed.getMasterBedTbl().getBedId();
	  	 				TurnAroundNurseTbl turn = bookBed.getTurnAroundNurseTbl();
	  	 				turn.setStatus("Arrived and Occupied");
		  	 			turn.setArrviedTime(new Date(System.currentTimeMillis()));
		  	 			util.update(turn);
		  	 			dao.updateBedStatus(bedId, "O");
	  	 			}
	  	 			request.setAttribute("status","Cancelled Initiated Discharge Succesfully ");
	  	 		}else{
	  	 			request.setAttribute("status","Failed to cancel intiate discharge for patient");
	  	 		}
 		  	}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}  catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchInitiateDischargeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success="";
		try{
			MedicalDischargeDetailsTbl bean=new MedicalDischargeDetailsTbl();
			bean						=	dao.getMedicalDischareDetails(request.getParameter("dischargeId"));
			EpisodeDetailsTbl epd=bean.getEpisodeDetailsTbl();
			BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
			if(book!=null){
				epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
				epd.setBedName(book.getMasterBedTbl().getBedName());
			}
			bean.setEpisodeDetailsTbl(epd);
			request.setAttribute("buttonText","update");
			request.setAttribute("searchmedicalbean", bean);	
			success="success";
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

			success="failure";
		}
		return mapping.findForward(success);
	}
	public ActionForward search1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success="";
		try{
			ArrayList list=new ArrayList();
			MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
			PatientDetailsTbl pat = new PatientDetailsTbl();
			String pid="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				pid=request.getParameter("patientId");
				pat.setPatientId("pid");
				bean.setPatientDetailsTbl(pat);
			}
			String medicaldischarge	=	request.getParameter("medicaldischarge");
			EpisodeDetailsTbl epd=dao.getEpisodeId(pid);
			BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
			if(book!=null){
				epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
				epd.setBedName(book.getMasterBedTbl().getBedName());
			}
			String epid = epd.getEpisodeId();
			
			Vector vec =  dao.checkServiceCofirmation(pid,epid);
			if(vec.size()==0){
				list=dao.selectFromDb1(pid,epid);
				request.setAttribute("FormBean",list);
				if(list.size()>0){
					Iterator iterator = list.iterator();
					while (iterator.hasNext()) {
						MedicalDischargeDetailsTbl bean1 = (MedicalDischargeDetailsTbl)iterator.next();
						bean1.setEpisodeDetailsTbl(epd);
						bean1.setPatientDetailsTbl(epd.getPatientDetailsTbl());
						bean1.setMedicaldischarge(medicaldischarge);
						request.setAttribute("searchmedicalbean", bean1);
						success="success";
					}
				}
			}else{
				request.setAttribute("ServiceNotConfirmed","service");
				Hashtable ht = new Hashtable();
				ht.put("DeptList",vec);
				ht.put("PatientID",pid);
				ht.put("EpisodeID",epid);
				HttpSession sess = request.getSession(true);
				sess.setAttribute("ServiceDeptList",ht);
				success="pending";
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

			success="failure";
		}
		return mapping.findForward(success);
	}
	public ActionForward savedeath(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	= 	new EpisodeDetailsTbl();
				EmpDetailsTbl primaryConsul = 	new EmpDetailsTbl();
				EmpDetailsTbl secondConsul	= 	new EmpDetailsTbl();
				MasterPatientStatusTbl status= new MasterPatientStatusTbl();
				String pid="";
				String epid ="";
				bean.setIsConfirmDeath((byte) 0);//setting zero because of the value will update on confirmDeath.jsp
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					pid=request.getParameter("patientId");
					pat.setPatientId(pid);
					bean.setPatientDetailsTbl(pat);
				}else{
					bean.setPatientDetailsTbl(null);
				}
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					epid=request.getParameter("episodeID");
					episode.setEpisodeId(epid);
					bean.setEpisodeDetailsTbl(episode);
				}else{
					bean.setEpisodeDetailsTbl(null);
				}
				if(request.getParameter("admissionDate2")!=null && !request.getParameter("admissionDate2").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("admissionDate2"));
					bean.setAdmissionDate(converteddate);
				}else{
					bean.setAdmissionDate(null);
				}
				if(request.getParameter("deathDate1")!=null && !request.getParameter("deathDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("deathDate1"));
					bean.setDeathDate(converteddate);
				}else{
					bean.setDeathDate(null);
				}
				if(request.getParameter("Time3")!=null && !request.getParameter("Time3").equals("")){
					bean.setDeathTime(util.convertStringToDateFormat(request.getParameter("Time3")));
				}else{
					bean.setDeathTime(null);
				}
				if(request.getParameter("primaryConsultant2")!=null && !request.getParameter("primaryConsultant2").equals("")){
					primaryConsul.setEmployeeId(Long.parseLong(request.getParameter("primaryConsultant2")));
					primaryConsul.setFirstName(request.getParameter("primaryConsultantD"));
					bean.setEmpDetailsTblByPrimaryConsultantId(primaryConsul);
				}else{
					bean.setEmpDetailsTblByPrimaryConsultantId(null);
				}
				if(request.getParameter("secondaryConsultant1")!=null && !request.getParameter("secondaryConsultant1").equals("")){
					secondConsul.setEmployeeId(Long.parseLong(request.getParameter("secondaryConsultant1")));
					bean.setEmpDetailsTblBySecondaryConsultantId(secondConsul);
				}else{
					bean.setEmpDetailsTblBySecondaryConsultantId(null);
				}
				if(request.getParameter("patientStatus1")!=null && !request.getParameter("patientStatus1").equals("")){
					status.setPatientStatusId(Integer.parseInt(request.getParameter("patientStatus1")));
					bean.setMasterPatientStatusTbl(status);
				}else{
					bean.setMasterPatientStatusTbl(null);
				}
				if(request.getParameter("progressOfStay1")!=null && !request.getParameter("progressOfStay1").equals("")){
					bean.setProgressOfStay(request.getParameter("progressOfStay1"));
				}else{
					bean.setProgressOfStay(null);
				}
				if(request.getParameter("causeOfDeath")!=null && !request.getParameter("causeOfDeath").equals("")){
					bean.setCauseOfDeath(request.getParameter("causeOfDeath").trim());
				}else{
					bean.setCauseOfDeath(null);
				}
				if(request.getParameter("deathNotes")!=null && !request.getParameter("deathNotes").equals("")){
					bean.setDeathNotes(request.getParameter("deathNotes").trim());
				}else{
					bean.setDeathNotes(null);
				}
				bean.setDischargeDate(null);
				bean.setDischargeTime(null);
				boolean flag = dao.getDischateStatus(pid,epid);
				if(flag==false){
					Vector vec =  dao.checkServiceCofirmation(pid,epid);
					if(vec.size()==0){
						HttpSession session			=	request.getSession(false);
						int year = Calendar.getInstance().get(Calendar.YEAR);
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
						Date date=new Date();
						Calendar cal = Calendar.getInstance();
						cal.getTime();
						bean.setGeneratedBy(genBy);
						bean.setGeneratedDate(date);
						bean.setGeneratedTime(cal.getTime());
						String id = util.getCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && id!="") {
							bean.setDischargeId(id);
						}
						boolean saveflag = util.save(bean);
						if(saveflag){
							util.updateCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							request.setAttribute("status","Medical Discharge Check List succesfully saved with Id:"+id);	
							
							//Procedure code
							String strP=request.getParameter("procedure2");
							if(strP!=null && !strP.equals("") && !strP.equals("null")){
								StringTokenizer st = new StringTokenizer(strP,",");
								while(st.hasMoreTokens()) {
									MedicalDischargeProcedurePerformedTbl proce = new MedicalDischargeProcedurePerformedTbl();
									MasterMaterialServiceHeaderTbl vo = new MasterMaterialServiceHeaderTbl();
									MedicalDischargeDetailsTbl discharge= new MedicalDischargeDetailsTbl();
									EpisodeDetailsTbl episodevo = new EpisodeDetailsTbl();
									PatientDetailsTbl patvo= new PatientDetailsTbl();
									String id2=st.nextToken();
									patvo.setPatientId(pid);
									episodevo.setEpisodeId(epid);
									discharge.setDischargeId(id);
									vo.setMaterialServiceId(Integer.parseInt(id2));
									proce.setMasterMaterialServiceHeaderTbl(vo);
									proce.setPatientDetailsTbl(patvo);
									proce.setEpisodeDetailsTbl(episodevo);
									proce.setMedicalDischargeDetailsTbl(discharge);
									proce.setCaptureFrom("Medical Discharge");
									 util.save(proce);
								}
							}
							request.setAttribute("dischargeid",id);
						}else{
							request.setAttribute("status","Patient Already Discharged ");
						}
					}else{
						request.setAttribute("ServiceNotConfirmed","service");
						Hashtable ht = new Hashtable();
						ht.put("DeptList",vec);
						ht.put("PatientID",pid);
						ht.put("EpisodeID",epid);
						HttpSession sess = request.getSession(true);
						sess.setAttribute("ServiceDeptList",ht);
					}	
				}else{
					request.setAttribute("status","Patient Already Discharged");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}  catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("success");
	}

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	= 	new EpisodeDetailsTbl();
				EmpDetailsTbl primaryConsul = 	new EmpDetailsTbl();
				EmpDetailsTbl secondConsul	= 	new EmpDetailsTbl();
				MasterPatientStatusTbl status= new MasterPatientStatusTbl();
				String pid="";
				String epid ="";
				bean.setIsConfirmDeath((byte) 0);
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					pid=request.getParameter("patientId");
					pat.setPatientId(pid);
					bean.setPatientDetailsTbl(pat);
				}else{
					bean.setPatientDetailsTbl(null);
	
				}
				if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
					epid=request.getParameter("episodeID");
					episode.setEpisodeId(epid);
					bean.setEpisodeDetailsTbl(episode);
				}else{
					bean.setEpisodeDetailsTbl(null);
				}
				if(request.getParameter("admissionDate1")!=null && !request.getParameter("admissionDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("admissionDate1"));
					bean.setAdmissionDate(converteddate);
				}else{
					bean.setAdmissionDate(null);
				}
				if(request.getParameter("dischargeDate1")!=null && !request.getParameter("dischargeDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dischargeDate1"));
					bean.setDischargeDate(converteddate);
				}else{
					bean.setDischargeDate(null);
				}
				if(request.getParameter("Time2")!=null && !request.getParameter("Time2").equals("")){
					bean.setDischargeTime(request.getParameter("Time2"));
				}else{
					bean.setDischargeTime(null);
				}
				if(request.getParameter("primaryConsultant")!=null && !request.getParameter("primaryConsultant").equals("")){
					primaryConsul.setEmployeeId(Long.parseLong(request.getParameter("primaryConsultant")));
					primaryConsul.setFirstName(request.getParameter("primaryConsultant1"));
					bean.setEmpDetailsTblByPrimaryConsultantId(primaryConsul);
				}else{
					bean.setEmpDetailsTblByPrimaryConsultantId(null);
				}
				if(request.getParameter("secondaryConsultant")!=null && !request.getParameter("secondaryConsultant").equals("")){
					secondConsul.setEmployeeId(Long.parseLong(request.getParameter("secondaryConsultant")));
					bean.setEmpDetailsTblBySecondaryConsultantId(secondConsul);
				}else{
					bean.setEmpDetailsTblBySecondaryConsultantId(null);
				}
				if(request.getParameter("patientStatus")!=null && !request.getParameter("patientStatus").equals("")){
					status.setPatientStatusId(Integer.parseInt(request.getParameter("patientStatus")));
					bean.setMasterPatientStatusTbl(status);
				}else{
					bean.setMasterPatientStatusTbl(null);
				}
				if(request.getParameter("appointmentDate1")!=null && !request.getParameter("appointmentDate1").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("appointmentDate1"));
					bean.setAppointmentDate(converteddate);
				}else{
					bean.setAppointmentDate(null);
				}
				if(request.getParameter("hospitalCourse")!=null && !request.getParameter("hospitalCourse").equals("")){
					bean.setHospitalCourse(request.getParameter("hospitalCourse").trim());
				}else{
					bean.setHospitalCourse(null);
				}
				if(request.getParameter("advice")!=null && !request.getParameter("advice").equals("")){
					bean.setAdvice(request.getParameter("advice").trim());
				}else{
					bean.setAdvice(null);
				}
				if(request.getParameter("duration")!=null && !request.getParameter("duration").equals("")){
					bean.setDuration(Integer.parseInt(request.getParameter("duration")));
				}else{
					bean.setDuration(null);
				}
				bean.setDeathNotes("");
				bean.setDeathDate(null);
				bean.setDeathTime(null);
				bean.setCancelFlag((byte)1);
		        boolean flag = dao.getDischateStatus(pid,epid);
		        	  if(flag==false){
		        		  	 Vector vec =  dao.checkServiceCofirmation(pid,epid);
		        		  	 	if(vec.size()==0){
		        		  	 		HttpSession session			=	request.getSession(false);
		        		  	 		int year = Calendar.getInstance().get(Calendar.YEAR);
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
		        		  	 		Date date=new Date();
		        		  	 		Calendar cal = Calendar.getInstance();
		        		  	 		cal.getTime();
		        		  	 		bean.setGeneratedBy(genBy);
		        		  	 		bean.setGeneratedDate(date);
		        		  	 		bean.setGeneratedTime(cal.getTime());
		        		  	 		String id = util.getCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId());
		        		  	 		if(id!=null && id!="") {
		        		  	 			bean.setDischargeId(id);
		        		  	 		}
		  						    boolean saveflag = util.save(bean);
		        		  	 		if(saveflag){
		        		  	 			 util.updateCurrentRunningNumber(1054,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
										 request.setAttribute("status","Medical Discharge Check List succesfully saved with Id:"+id);	
										 
										  //Procedure code
										 String strP=request.getParameter("procedure");
										 if(strP!=null && !strP.equals("") && !strP.equals("null")){
											     StringTokenizer st = new StringTokenizer(strP,",");
											     while(st.hasMoreTokens()) {
											    	MedicalDischargeProcedurePerformedTbl proce = new MedicalDischargeProcedurePerformedTbl();
											    	MasterMaterialServiceHeaderTbl vo = new MasterMaterialServiceHeaderTbl();
													MedicalDischargeDetailsTbl discharge= new MedicalDischargeDetailsTbl();
													EpisodeDetailsTbl episodevo = new EpisodeDetailsTbl();
													PatientDetailsTbl patvo= new PatientDetailsTbl();
													String id2=st.nextToken();
													patvo.setPatientId(pid);
													episodevo.setEpisodeId(epid);
													discharge.setDischargeId(id);
													vo.setMaterialServiceId(Integer.parseInt(id2));
													proce.setMasterMaterialServiceHeaderTbl(vo);
													proce.setPatientDetailsTbl(patvo);
													proce.setEpisodeDetailsTbl(episodevo);
													proce.setMedicalDischargeDetailsTbl(discharge);
													proce.setCaptureFrom("Medical Discharge");
						                            util.save(proce);
											    }
										}
										 ArrayList a2=new ArrayList();
										 int totRows=0;
										 if(request.getParameter("drugstablelength")!=null && !request.getParameter("drugstablelength").equals("")){
											 totRows=Integer.parseInt(request.getParameter("drugstablelength"));
										 } 
										 if(request.getParameter("drugs")!=null && !request.getParameter("drugs").equals("") ) {
											 for(int i=1;i<=totRows;i++) {
												  PatientPrescribeDrugsTbl cc1 = new PatientPrescribeDrugsTbl(); 
												  MsMatServiceHeaderSpTbl header1 = new MsMatServiceHeaderSpTbl();
												  header1.setMaterialServiceSpId(request.getParameter("hdrugss"+i));
													  cc1.setMsMatServiceHeaderSpTbl(header1);
													  PatientDetailsTbl prePat1= new PatientDetailsTbl();
													  prePat1.setPatientId(pid);
													  cc1.setPatientDetailsTbl(prePat1);
													  EpisodeDetailsTbl preEpi1 = new EpisodeDetailsTbl();
													  preEpi1.setEpisodeId(epid);
													  cc1.setEpisodeDetailsTbl(preEpi1);
													  cc1.setProcessId(id);
													  cc1.setDurationUom(request.getParameter("durationUom"+i));
													  cc1.setDuration(request.getParameter("duration"+i));
													  cc1.setCaptureFrom("Medical Discharge");
											  a2.add(cc1);
											 }
											 Iterator it=a2.iterator();
											 while (it.hasNext()) {
												 PatientPrescribeDrugsTbl type = (PatientPrescribeDrugsTbl)it.next();
												 util.save(type);
											}
									    }
										int fdaigRows=0;
										if(request.getParameter("finaltablelength")!=null && !request.getParameter("finaltablelength").equals("")){  
											fdaigRows=Integer.parseInt(request.getParameter("finaltablelength"));
										}
										ArrayList finDiagList = new ArrayList();
										for(int i=1;i<=fdaigRows;i++){
											PatientDiagnosisTbl diavo  = new PatientDiagnosisTbl();
											PatientDetailsTbl patDiag = new PatientDetailsTbl();
											EpisodeDetailsTbl epiDiag = new EpisodeDetailsTbl();
											MasterIcdCodesTbl icd		=new MasterIcdCodesTbl();
											patDiag.setPatientId(pid);
											epiDiag.setEpisodeId(epid);
											diavo.setPatientDetailsTbl(patDiag);
											diavo.setEpisodeDetailsTbl(epiDiag);
											diavo.setProcessId(id);
											icd.setIcdCodeId(Integer.parseInt(request.getParameter("hfinalDiagnosiss"+i)));
											diavo.setMasterIcdCodesTbl(icd);
											diavo.setDiagnosisType("Final");
											diavo.setDescription(request.getParameter("hfinalDiagnosiss1"+i));
											diavo.setCaptureFrom("Medical Discharge");
											finDiagList.add(diavo);
										}
										Iterator it=finDiagList.iterator();
										while (it.hasNext()) {
											PatientDiagnosisTbl diag = (PatientDiagnosisTbl)it.next();
											 util.save(diag);
										}
										int actRows=0;
										if(request.getParameter("activetablelength")!=null && !request.getParameter("activetablelength").equals("")){  
											actRows=Integer.parseInt(request.getParameter("activetablelength"));
										}
										ArrayList actList = new ArrayList();
										for(int i=1;i<=actRows;i++){
											PatientDiagnosisTbl diavo  = new PatientDiagnosisTbl();
											PatientDetailsTbl patDiag = new PatientDetailsTbl();
											EpisodeDetailsTbl epiDiag = new EpisodeDetailsTbl();
											MasterIcdCodesTbl icd		=new MasterIcdCodesTbl();
											patDiag.setPatientId(pid);
											epiDiag.setEpisodeId(epid);
											diavo.setPatientDetailsTbl(patDiag);
											diavo.setEpisodeDetailsTbl(epiDiag);
											diavo.setProcessId(id);
											icd.setIcdCodeId(Integer.parseInt(request.getParameter("hActiveDiagnosiss"+i)));
											diavo.setMasterIcdCodesTbl(icd);
											diavo.setDiagnosisType("ActiveProblem");
											diavo.setDescription(request.getParameter("hActiveDiagnosiss1"+i));
											diavo.setCaptureFrom("Medical Discharge");
											actList.add(diavo);
										}
										Iterator itt=actList.iterator();
										while (itt.hasNext()) {
											PatientDiagnosisTbl diag = (PatientDiagnosisTbl)itt.next();
											 util.save(diag);
										}		 
										request.setAttribute("dischargeid",id);
		        		  	 		}else{
		        		  	 			request.setAttribute("status","Patient Already Discharged with id :"+id);
		        		  	 		}
		        		  	 	}else{
		 						   request.setAttribute("ServiceNotConfirmed","service");
								   Hashtable ht = new Hashtable();
								   ht.put("DeptList",vec);
								   ht.put("PatientID",pid);
								   ht.put("EpisodeID",epid);
								   HttpSession sess = request.getSession(true);
								   sess.setAttribute("ServiceDeptList",ht);
								}	
		        	  }else{
		        		   request.setAttribute("status","Patient Already Discharged");
		        	  }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}  catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("success");	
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
		Collection<Object[]> list	=	new ArrayList<Object[]>();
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
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMedDischarge(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l[0].toString()));
				if(l[1]!=null){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[2]!=null){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[3]!=null){
					String date=util.convertDateFormat((Date)l[3]);
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[4]!=null){
					String date=util.convertDateFormat((Date)l[4]);
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[5]!=null){
					row.add(new JsonPrimitive(l[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[6]!=null){
					String date=util.convertDateFormat((Date)l[6]);
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[7]!=null){
					row.add(new JsonPrimitive(l[7].toString()));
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

			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			MedicalDischargeDetailsTbl med			=	(MedicalDischargeDetailsTbl)form;
			String dischargeId							=	request.getParameter("dischargeId");
			ArrayList arrayList =util.tableDetails("MedicalDischargeDetailsTbl", "dischargeId",dischargeId );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				med					=	(MedicalDischargeDetailsTbl)it.next();
			}
			if(med.getDeathDate()!=null && !med.getDeathDate().equals("")){
				med.setMedicaldischarge("No");
			}
			if(med.getDischargeDate()!=null && !med.getDischargeDate().equals("")){
				med.setMedicaldischarge("Yes");
			}
			ArrayList arrayList1 =	null;
			if(request.getParameter("dischargeId")!=null && !request.getParameter("dischargeId").equals("")){
				arrayList1	 =	util.tableDetails("PatientPrescribeDrugsTbl", "processId",dischargeId );
			}
			ArrayList arrayListAct =	null;
			if(request.getParameter("dischargeId")!=null && !request.getParameter("dischargeId").equals("")){
				arrayListAct	 =	util.tableDetails("MedicalDischargeActiveProblemsTbl", "medicalDischargeDetailsTbl.dischargeId",dischargeId );
			}
			ArrayList arrayListProcedure =	null;
			if(request.getParameter("dischargeId")!=null && !request.getParameter("dischargeId").equals("")){
				arrayListProcedure	 =	util.tableDetails("MedicalDischargeProcedurePerformedTbl", "medicalDischargeDetailsTbl.dischargeId",dischargeId );
			}
			ArrayList arrayListFinalDiag =	null;
			if(request.getParameter("dischargeId")!=null && !request.getParameter("dischargeId").equals("")){
				arrayListFinalDiag	 =	util.tableDetails("PatientDiagnosisTbl", "processId",dischargeId );
			}
			request.setAttribute("arrayListFinalDiag", arrayListFinalDiag);
			request.setAttribute("arrayListProcedure", arrayListProcedure);
			request.setAttribute("activeprob", arrayListAct);
			request.setAttribute("drugList", arrayList1);
			request.setAttribute("buttonText", new String("update"));
			request.setAttribute("searchmedicalbean",med);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("display");
	}
 	
	public ActionForward confirm(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		MedicalDischargeDetailsTbl upvo= new MedicalDischargeDetailsTbl();
		Session session 	=	null;
		Integer i=	0	;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("dischargeId")!=null && !request.getParameter("dischargeId").equals("")){
					 upvo.setDischargeId(request.getParameter("dischargeId"));
				}else{
					upvo.setDischargeId(null);
				}
				if(request.getParameter("confirmDeath")!=null && !request.getParameter("confirmDeath").equals("")){
					 upvo.setIsConfirmDeath((byte)1);
				} else {
					 upvo.setIsConfirmDeath((byte) 0);
				}
				if(request.getParameter("deathNotes")!=null && !request.getParameter("deathNotes").equals("")){
					 upvo.setDeathNotes(request.getParameter("deathNotes").trim());
				}else{
					upvo.setDeathNotes(null);
				}
				session	=	HibernateUtil.getSessionFactory().getCurrentSession();
				session.beginTransaction();
				String hql="update  MedicalDischargeDetailsTbl  set isConfirmDeath="+upvo.getIsConfirmDeath()+" , deathNotes='"+upvo.getDeathNotes()+"' where dischargeId='"+upvo.getDischargeId()+"'";
				i	=(Integer)session.createQuery(hql).executeUpdate();
				if(i!=null && i>0){
					 request.setAttribute("status", "Confirm Death Done");
				}else{
					 request.setAttribute("status", "Confirm Death Failed To Create");
				}
			    session.getTransaction().commit();   
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}  
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("success");
	}	
	
	public ActionForward printPrescription(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			MedicalDischargeDetailsTbl med			=	new MedicalDischargeDetailsTbl();
			String dischargeId							=	request.getParameter("dischargeId");
			SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sd	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat time	=	new SimpleDateFormat("HH:mm:ss");
			
			ArrayList arrayList =util.tableDetails("MedicalDischargeDetailsTbl", "dischargeId",dischargeId );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				med					=	(MedicalDischargeDetailsTbl)it.next();
			}
			String patientid		=	"";
			String patientName		=	"";
			String age				=	"";
			String gender			=	"";
			String contactNo		=	"";
			String episodeid		=	"";
			String ward				=	"";	
			String bed				=	"";
			String consultantName	=	"";
			String secondaryConsul	=	"";
			String hospitalCourse	=	"";	
			String advice			=	"";
			String reviewPeriod		=	"";//appointment date
			String referalDoctor	=	"";//follow up
			String patientStatus	=	"";
			String progresStay		=	"";
			String chiefcom 		=	"";
			String hno				=	"";
			String locSt			=	"";
			String state			=	"";
			String country			=	"";
			String pinCode			=	"";
			String city				=	"";
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			
			if(med!=null && med.getPatientDetailsTbl().getCorrHsno()!=null && !med.getPatientDetailsTbl().getCorrHsno().equals("")){
				hno					=	med.getPatientDetailsTbl().getCorrHsno()+",";
			}
			if(med!=null && med.getPatientDetailsTbl().getCorrStreet()!=null && !med.getPatientDetailsTbl().getCorrStreet().equals("")){
				locSt				=	med.getPatientDetailsTbl().getCorrStreet()+",";
			}
			if(med!=null && med.getPatientDetailsTbl().getCorrCity()!=null && !med.getPatientDetailsTbl().getCorrCity().equals("")){
				city				=	med.getPatientDetailsTbl().getCorrCity()+",";
			}
			if(med!=null && med.getPatientDetailsTbl().getCorrPincode()!=null && !med.getPatientDetailsTbl().getCorrPincode().equals("")){
				pinCode				=	med.getPatientDetailsTbl().getCorrPincode();
			}
			if(med!=null && med.getPatientDetailsTbl().getMasterStateTbl()!=null){
				state				=	med.getPatientDetailsTbl().getMasterStateTbl().getStateDesc()+",";
			}
			if(med!=null && med.getPatientDetailsTbl().getMasterCountryTbl()!=null){
				country					=	med.getPatientDetailsTbl().getMasterCountryTbl().getCountryDesc()+",";
			}
			if(med!=null && med.getPatientDetailsTbl()!=null && med.getPatientDetailsTbl().getFirstName()!=null){
				patientName			=	med.getPatientDetailsTbl().getFirstName();
			}
			if(med!=null && med.getPatientDetailsTbl()!=null && med.getPatientDetailsTbl().getDob()!=null){
				age 				= util.convertDatetoAge(sdf.format(med.getPatientDetailsTbl().getDob()));
			}
			if(med!=null && med.getPatientDetailsTbl()!=null){
				if(med.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					gender			=	med.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
				}
			}
			if(med!=null && med.getPatientDetailsTbl()!=null){
				if(med.getPatientDetailsTbl().getMobile()!=null){
					contactNo		=	med.getPatientDetailsTbl().getMobile();
				}
			}
			if(med!=null && med.getPatientDetailsTbl()!=null){
				patientid			=	med.getPatientDetailsTbl().getPatientId();
			}
			if(med!=null && med.getEpisodeDetailsTbl()!=null){
				episodeid			=	med.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(med!=null && med.getEpisodeDetailsTbl()!=null){
				if(med.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && med.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					consultantName	=	med.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
				}
			}
			if(med!=null && med.getEmpDetailsTblBySecondaryConsultantId()!=null && med.getEmpDetailsTblBySecondaryConsultantId().getFirstName()!=null){
				secondaryConsul		=	med.getEmpDetailsTblBySecondaryConsultantId().getFirstName();
			}
			if(med.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && med.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= med.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(med.getEpisodeDetailsTbl().getRefDoctor()!=null && !med.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
				refSourceName		= med.getEpisodeDetailsTbl().getRefDoctor();
			}
			BookBedTbl book			=	null;
			book					=	(BookBedTbl)dao.getAnyObject("BookBedTbl", patientid, episodeid);
			if(book!=null && book.getMasterBedTbl()!=null){
				if(book.getMasterBedTbl()!=null && book.getMasterBedTbl().getBedName()!=null){
					bed				=	 book.getMasterBedTbl().getBedName();
				}
			}
			/*if(book!=null && book.getMasterWardTbl()!=null){
				ward				=	 book.getMasterWardTbl().getWardName();
			}*/
			Date 		date		=	 new Date();
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			String curentDate		=	 sd.format(date);
			String curTime			=    time.format(cal.getTime());	
			Document document 		=	 new Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/Prescription"+dischargeId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			//n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph mds			=	new Paragraph("DISCHARGE SUMMARY",FontFactory.getFont(FontFactory.COURIER_BOLD,16,Font.UNDERLINE));
			mds.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(mds);
			document.add(new Paragraph("\n"));
			
			Paragraph cdate = new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
            Paragraph ccdate= new Paragraph(": "+curentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
            Paragraph cTime = new Paragraph("Time",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
            Paragraph ccTime= new Paragraph(": "+curTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			
            float[] widDT={0.3f,0.5f};
            PdfPTable tableDT = new PdfPTable(widDT);
            
            tableDT.setHorizontalAlignment(Element.ALIGN_RIGHT);
            tableDT.setWidthPercentage(30);
            tableDT.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
            tableDT.addCell(cdate);
            tableDT.addCell(ccdate);
            tableDT.addCell(cTime);
            tableDT.addCell(ccTime);
            document.add(tableDT);
			document.add(new Paragraph("Particulars of the Patient	:",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
            float[] widths={0.3f,0.3f,0.3f,0.3f};
            PdfPTable table = new PdfPTable(widths);
            table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
            table.setWidthPercentage(100);
			
			Paragraph p1 = new Paragraph("Registration No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p2 =new  Paragraph(": "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p3 =new  Paragraph("Episode ID",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p4 =new  Paragraph(": "+episodeid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(": "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Ward Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(": "+ward,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Age" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 =new Paragraph(": "+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 =new Paragraph("Bed Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =new Paragraph(": "+bed,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph g1 = new Paragraph("Gender" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g2 =new Paragraph(": "+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g3 =new Paragraph("Primary Consultant",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph g4 =new Paragraph(": "+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(g1);
			table.addCell(g2);
			table.addCell(g3);
			table.addCell(g4);
			Paragraph c1 = new Paragraph("Contact No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new Paragraph(": "+contactNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new Paragraph("Secondary Consultant",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new Paragraph(": "+secondaryConsul,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			
			document.add(table);
			//Govind
			float[] widADD={0.3f,0.3f,0.3f,0.3f};
            PdfPTable tableADT = new PdfPTable(widADD);
            tableADT.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
            tableADT.setWidthPercentage(100);
            
			Paragraph add = new Paragraph("Address",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            Paragraph strLoc= new Paragraph(": "+hno+locSt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            tableADT.addCell(add);
            tableADT.addCell(strLoc);
            if(med.getDischargeDate()!=null && !med.getDischargeDate().equals("")){
            	String disdate	=  util.convertDateFormat(med.getDischargeDate());
            	Paragraph disDate = new Paragraph("Discharge Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            	Paragraph disval= new Paragraph(": "+disdate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            	tableADT.addCell(disDate);
                tableADT.addCell(disval);
            }else{
            	if(med.getDeathDate()!=null && !med.getDeathDate().equals("")){
	            	String 	deathdate	=	util.convertDateFormat(med.getDeathDate());
	            	Paragraph deathDate = new Paragraph("Death Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	            	Paragraph deaVal= new Paragraph(": "+deathdate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	            	tableADT.addCell(deathDate);
	                tableADT.addCell(deaVal);
            	}else{
            		Paragraph deathDate = new Paragraph("");
            		tableADT.addCell(deathDate);
            		Paragraph deaVal = new Paragraph("");
            		tableADT.addCell(deaVal);
            	}
            }
            Paragraph add1 = new Paragraph("       ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            Paragraph citState= new Paragraph(" "+city+state,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            tableADT.addCell(add1);
            tableADT.addCell(citState);
            if(med.getDischargeTime()!=null && !med.getDischargeTime().equals("")){
            	String distime	=	med.getDischargeTime();
            	Paragraph disTime = new Paragraph("Discharge Time",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            	Paragraph disTval= new Paragraph(": "+distime,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            	tableADT.addCell(disTime);
                tableADT.addCell(disTval);
            }else{
            	if(med.getDeathTime()!=null && !med.getDeathTime().equals("")){
	            	//String deathtime	=	med.getDeathTime();
            		String deathtime	=	new SimpleDateFormat("HH:mm").format(med.getDeathTime());
	            	Paragraph deathTime = new Paragraph("Death Time",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	            	Paragraph deaTVal= new Paragraph(": "+deathtime,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	            	tableADT.addCell(deathTime);
	                tableADT.addCell(deaTVal);
            	}else{
            		Paragraph deathTime = new Paragraph("");
            		tableADT.addCell(deathTime);
            		Paragraph deaVal = new Paragraph("");
            		tableADT.addCell(deaVal);
            	}
            }
            Paragraph add2 = new Paragraph("        ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            Paragraph cutpin= new Paragraph(" "+country+pinCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            Paragraph add3 = new Paragraph("     ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
            Paragraph cutpin3= new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
           
            tableADT.addCell(add2);
            tableADT.addCell(cutpin);
            tableADT.addCell(add3);
            tableADT.addCell(cutpin3);
            document.add(tableADT);
           
			document.add(new Paragraph("Particulars of Clinical  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
			ArrayList cclist	=	dao.getObjectList("PatientCheifComplaintsTbl", patientid, episodeid);
			if(cclist!=null && cclist.size()>0 ){
				float[] widthsC={0.2f,0.5f};
				PdfPTable table1 = new PdfPTable(widthsC);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				Iterator itr = cclist.iterator();
				while(itr.hasNext()){
					PatientCheifComplaintsTbl addVO = (PatientCheifComplaintsTbl)itr.next();
					if(addVO.getMasterCheifComplaintsTbl()!=null && addVO.getMasterCheifComplaintsTbl().getChiefComplaintId()!=null){
						chiefcom =	 chiefcom + addVO.getMasterCheifComplaintsTbl().getChiefComplaintDesc()+",";
					}
				}
				Paragraph ch1 = new Paragraph("Chief Complaints",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph ch2 = new Paragraph(":  "+chiefcom,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table1.addCell(ch1);
				table1.addCell(ch2);
				document.add(table1);
			}
			
			ArrayList plist= dao.getObjectList("PatientDiagnosisTbl", patientid, episodeid);
			if(plist!=null && plist.size()>0 ){
				float[] widthsP={0.1f,0.5f};
				PdfPTable table2 = new PdfPTable(widthsP);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				Iterator itp = plist.iterator();
				int k=0;
				while(itp.hasNext()){
					PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)itp.next();
					if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("Provisional")){
						k++;
						if(k==1){
							document.add(new Paragraph("Provisional Diagnosis  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
							document.add(new Paragraph("\n"));
							Paragraph h = new Paragraph("Code",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							Paragraph hh = new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							table2.addCell(h);
							table2.addCell(hh);
						}
						String prgdesc	=	"";
						if(addVO.getDescription()!=null && !addVO.getDescription().equals("")){
							prgdesc		=	addVO.getDescription();
						}
						String proDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
						Paragraph h1 = new Paragraph(proDiag,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph h2 = new Paragraph(prgdesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table2.addCell(h1);
						table2.addCell(h2);
					}
				}
				document.add(table2);
			}	

			ArrayList flist= dao.getObjectList("PatientDiagnosisTbl", patientid, episodeid);
			if(flist!=null && flist.size()>0 ){
				float[] widthsF={0.1f,0.5f};
				PdfPTable table3 = new PdfPTable(widthsF);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				Iterator itf = flist.iterator();
				int f=0;
				while(itf.hasNext()){
					PatientDiagnosisTbl addVO = (PatientDiagnosisTbl)itf.next();
					if(addVO.getCaptureFrom()!=null && !addVO.getCaptureFrom().equalsIgnoreCase("") && !addVO.getCaptureFrom().equalsIgnoreCase("ClinicalRecord")){
						if(addVO.getDiagnosisType()!=null && addVO.getDiagnosisType().equalsIgnoreCase("Final")){
							f++;
							if(f==1){
								document.add(new Paragraph("Final Diagnosis  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
								document.add(new Paragraph("\n"));
								Paragraph ff = new Paragraph("Code",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
								Paragraph fff = new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
								table3.addCell(ff);
								table3.addCell(fff);
							}
							String figdesc	=	"";
							if(addVO.getDescription()!=null && !addVO.getDescription().equals("")){
								figdesc	=	addVO.getDescription();
							}
							String finDiag = util.getICDDescFromId(addVO.getMasterIcdCodesTbl().getIcdCodeId());
							Paragraph ff1 = new Paragraph(finDiag,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							Paragraph ff2 = new Paragraph(figdesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							table3.addCell(ff1);
							table3.addCell(ff2);
						}
					}
				}
				document.add(table3);
			}
			ArrayList deptSer= dao.getObjectList("EpisodeServiceRenderedTbl", patientid, episodeid);
			if(deptSer!=null && deptSer.size()>0 ){
				float[] widthsCC={0.25f,0.5f};
				PdfPTable table4 = new PdfPTable(widthsCC);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				document.add(table4);
			}
			int i=0;
			int j=0;
			String labSer	=	"";
			String redSer	=	"";
			
			if(i>0||j>0){
				document.add(new Paragraph("Investigations Done  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
				document.add(new Paragraph("\n"));
				if(i>0){
					float[] widthsL={0.2f,0.5f};
					PdfPTable table5 = new PdfPTable(widthsL);
					table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table5.setWidthPercentage(100);
					
					Paragraph ll = new Paragraph("Laboratory",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph lll = new Paragraph(":  "+labSer,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table5.addCell(ll);
					table5.addCell(lll);
					document.add(table5);
				}
				if(j>0){
					float[] widthsR={0.2f,0.5f};
					PdfPTable table6 = new PdfPTable(widthsR);
					table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table6.setWidthPercentage(100);
					
					Paragraph rr = new Paragraph("Radiology",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph rrr = new Paragraph(":  "+redSer,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table6.addCell(rr);
					table6.addCell(rrr);
					document.add(table6);
				}
			}
			document.add(new Paragraph("\n"));
			if(deptSer!=null && deptSer.size()>0 ){
				float[] widthsFR={0.2f,0.5f};
				PdfPTable table7 = new PdfPTable(widthsFR);
				table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table7.setWidthPercentage(100);
				
				String procedure	=	"";
				Paragraph pr1 = new Paragraph(procedure,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table7.addCell(pr1);
				document.add(table7);
			}
			document.add(new Paragraph("\n"));
			OtPoaTbl 	otpoa	= (OtPoaTbl)dao.getAnyObject("OtPoaTbl", patientid, episodeid);
			String surgeryDate	=	"";
			String surgenName	=	"";
			String anaesthetist	=	"";
			String anaesthesiaType="";
			String optFingdings	=	"";
			String prorDone		=	"";
			
			if(otpoa!=null && !otpoa.equals("")){
				float[] widthsAN={0.2f,0.5f};
				PdfPTable table8 = new PdfPTable(widthsAN);
				table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table8.setWidthPercentage(100);
				
				document.add(new Paragraph("Surgical Details  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
				if(otpoa.getOperationDate()!=null){
					surgeryDate		=	util.convertDateFormat(otpoa.getOperationDate());
				}
				if(otpoa.getEmpDetailsTblBySurgeonId()!=null && otpoa.getEmpDetailsTblBySurgeonId().getFirstName()!=null){
					surgenName		=	otpoa.getEmpDetailsTblBySurgeonId().getFirstName();
				}
				if(otpoa.getMasterAnesthesiaPlanTbl()!=null && otpoa.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanDesc()!=null){
					anaesthesiaType		=	otpoa.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanDesc();
				}
				if(otpoa.getEmpDetailsTblByAnesthetistId()!=null && otpoa.getEmpDetailsTblByAnesthetistId().getFirstName()!=null){
					anaesthetist		=	otpoa.getEmpDetailsTblByAnesthetistId().getFirstName();
				}
				if(otpoa.getMasterMaterialServiceHeaderTbl()!=null && otpoa.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()!=null){
					prorDone		=	otpoa.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc();
				}
				SurgeonNotesTbl 	sur	= (SurgeonNotesTbl)dao.getAnyObject("SurgeonNotesTbl", patientid, episodeid);
				if(sur!=null && sur.getSurgeonNoteDesc()!=null){
					optFingdings	=	sur.getSurgeonNoteDesc();
				}
				
				Paragraph s1 = new Paragraph("Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s2 =new  Paragraph(": "+surgeryDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s3 =new  Paragraph("Surgen Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s4 =new  Paragraph(": "+surgenName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s5 = new Paragraph("Anaesthetist" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s6 =new  Paragraph(": "+anaesthetist,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s7 =new  Paragraph("AnaesthesiaType",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s8 =new  Paragraph(": "+anaesthesiaType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s9 = new Paragraph("Operative Findings" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s10 =new  Paragraph(": "+optFingdings,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s11 =new  Paragraph("Procedure Done",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(": "+prorDone,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table8.addCell(s1);
				table8.addCell(s2);
				table8.addCell(s3);
				table8.addCell(s4);
				table8.addCell(s5);
				table8.addCell(s6);
				table8.addCell(s7);
				table8.addCell(s8);
				table8.addCell(s9);
				table8.addCell(s10);
				table8.addCell(s11);
				table8.addCell(s12);
				document.add(table8);
				document.add(new Paragraph("\n"));
			}
			
			ArrayList diag= dao.getObjectList("PatientPrescribeDrugsTbl", patientid, episodeid);
			if(diag!=null && diag.size()>0 ){
				float[] widthsDR={0.3f,0.25f,0.15f,0.1f,0.15f,0.15f};
				PdfPTable table9 = new PdfPTable(widthsDR);
				table9.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table9.setWidthPercentage(100);
				document.add(new Paragraph("Discharge Medicine and Instructions  :",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
				document.add(new Paragraph("\n"));
				Paragraph m1 = new Paragraph("Drugs",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph m2 = new Paragraph("Molecule",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph m3 = new Paragraph("Route",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph m4 = new Paragraph("Dosage",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph m5 = new Paragraph("UOM",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph m6 = new Paragraph("Duration",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table9.addCell(m1);
				table9.addCell(m2);
				table9.addCell(m3);
				table9.addCell(m4);
				table9.addCell(m5);
				table9.addCell(m6);
				Iterator itd = diag.iterator();
				while(itd.hasNext()){
					PatientPrescribeDrugsTbl ppd = (PatientPrescribeDrugsTbl)itd.next(); 
					String drug		=	"";
					String molecule	=	"";
					String route	=	"";
					String dosage	=	"";
					String uom		=	"";
					String duration	=	"";
					String desc		=	"";	
					if(ppd.getMsMatServiceHeaderSpTbl()!=null && !ppd.getMsMatServiceHeaderSpTbl().equals("")){
						desc		=	util.getMasterPharmacyMedical(ppd.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						String[] arr	=	desc.split(",");	
						if(arr[0]!=null){
							drug		=	arr[0];
						}
						if(arr[1]!=null){
							dosage		=	arr[1];
						}
						if(arr[2]!=null){
							molecule	=	arr[2];
						}
						if(arr[3]!=null){
							route		=	arr[3];	
						}
					}
					if(ppd.getDurationUom()!=null){
						uom			=	ppd.getDurationUom();
					}
					if(ppd.getDuration()!=null){
						duration	=	ppd.getDuration();
					}	
					Paragraph t1 = new Paragraph(drug,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph t2 = new Paragraph(molecule,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph t3 = new Paragraph(route,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph t4 = new Paragraph(dosage,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph t5 = new Paragraph(uom,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph t6 = new Paragraph(duration,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table9.addCell(t1);
					table9.addCell(t2);
					table9.addCell(t3);
					table9.addCell(t4);
					table9.addCell(t5);
					table9.addCell(t6);
				} 
				document.add(table9);
				document.add(new Paragraph("\n"));
			}
			
			float[] widthsF={0.2f,0.4f};
			PdfPTable table10 = new PdfPTable(widthsF);
			table10.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table10.setWidthPercentage(100);
			
			if(med.getHospitalCourse()!=null && !med.getHospitalCourse().equals("")){
				hospitalCourse	=	med.getHospitalCourse();
				Paragraph hp = new Paragraph("Course in Hospital",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph hp1 = new Paragraph(":  "+hospitalCourse,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(hp);
				table10.addCell(hp1);
			}
			if(med!=null && med.getMasterPatientStatusTbl()!=null && !med.getMasterPatientStatusTbl().equals("")){
				patientStatus		=	med.getMasterPatientStatusTbl().getPatientStatusDesc();
				Paragraph x7 = new Paragraph("Patient Status",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph x8 = new Paragraph(":  "+patientStatus,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(x7);
				table10.addCell(x8);
			}
			if(med!=null && med.getProgressOfStay()!=null &&  !med.getProgressOfStay().equals("")){
				progresStay		=	med.getProgressOfStay();
				Paragraph x5 = new Paragraph("Progress of Stay",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph x6 = new Paragraph(":  "+progresStay,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(x5);
				table10.addCell(x6);
			}
			if(med.getAdvice()!=null && !med.getAdvice().equals("")){
				advice			=	med.getAdvice();
				Paragraph hp = new Paragraph("Advice  at Discharge",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph hp1 = new Paragraph(":  "+advice,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(hp);
				table10.addCell(hp1);
			}
			if(med.getAppointmentDate()!=null && !med.getAppointmentDate().equals("")){
				reviewPeriod	=	util.convertDateFormat(med.getAppointmentDate());
				Paragraph x3 = new Paragraph("Review Period",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph x4 = new Paragraph(":  "+reviewPeriod,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(x3);
				table10.addCell(x4);
			}
			if(med.getReferalDoctor()!=null && !med.getReferalDoctor().equals("")){
				referalDoctor	=	med.getReferalDoctor();
				Paragraph x1 = new Paragraph("Follow up with",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph x2 = new Paragraph(":  "+referalDoctor,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table10.addCell(x1);
				table10.addCell(x2);
			}
			document.add(table10);
			document.close();
			
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("Printdischargeid",med.getDischargeId());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
			return mapping.findForward("success");
		}
	
	public ActionForward reset(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		return mapping.findForward("success");
	}
}