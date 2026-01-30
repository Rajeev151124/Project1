package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;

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

import com.cgsl.neura.bean.DischargeCheckListTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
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

@SuppressWarnings({"unchecked","rawtypes"})
public class DischargeCheckListFormDBAction extends DispatchAction{
	Utility util 				= 	Utility.getInstance();	
	DischargeCheckListDAO dao 	= 	new DischargeCheckListDAO();
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log	=	Logger.getLogger(DischargeCheckListFormDBAction.class);
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		DischargeCheckListTbl bean = (DischargeCheckListTbl)form;
		try{
			PatientDetailsTbl pat	=	null;
			EpisodeDetailsTbl epi = null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				pat	=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
				epi	=	new EpisodeDetailsTbl();
				epi.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(epi);
			}
		    Hashtable ht			=	dao.searchFromDb1(bean);
		    if(ht!=null && ht.get("FormBean")!=null){ 
		    	bean = (DischargeCheckListTbl)ht.get("FormBean");
		    	bean.setIsFetch(true);
		    	request.setAttribute("nursedischargeCheckList", bean);
		    } else {
		    	request.setAttribute("status","Patient record not found");
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    return mapping.findForward("success");
	}

	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Session hibernateSession = null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DischargeCheckListTbl bean  =	(DischargeCheckListTbl)form;
				PatientDetailsTbl pat	 	=	 null;
				EpisodeDetailsTbl episode   = 	 null;
				MasterDepartmentTbl dept	= 	 null;
				MasterBedTbl bed 			= 	 new MasterBedTbl();
				EmpDetailsTbl doctor 		= 	 null;
				int bedId = 0;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode = new EpisodeDetailsTbl(); 
					episode.setEpisodeId(request.getParameter("episodeId"));
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					doctor = new EmpDetailsTbl();
					doctor.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
				}
				bean.setEmpDetailsTblByConsultantId(doctor);
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept = new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
				}
				bean.setMasterDepartmentTbl(dept);
				if(request.getParameter("bedNumber")!=null && !request.getParameter("bedNumber").equals("")){
					bed.setBedId(Integer.parseInt(request.getParameter("bedNumber")));
				}else{
					bedId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.bedId", "BookBedTbl", "episodeDetailsTbl.episodeId",request.getParameter("episodeId"),"",""));
					if(bedId>0){
						bed.setBedId(bedId);
						
					}
				}
				bean.setMasterBedTbl(bed);
				 boolean flag = dao.checkRecordAvailability(bean);
				 if(!flag){
					 	hibernateSession = HibernateUtil.getSessionFactory().openSession();
					 	hibernateSession.beginTransaction();
					 	HttpSession session1			=	request.getSession(false);
					   int year = Calendar.getInstance().get(Calendar.YEAR);
					   UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
					   String genBy				=	user.getUserName()+"-";
					   if(user.getEmpDetailsTbl()!=null){
							genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					   }
					   Date date=new Date();
				       Calendar cal = Calendar.getInstance();
					   bean.setCreatedDate(date);
					   bean.setDischargeDate(date);
					   bean.setCreatedTime(cal.getTime());
					   bean.setCreatedBy(genBy);
					   EmpDetailsTbl empnur = new EmpDetailsTbl();
					   empnur.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
					   bean.setEmpDetailsTblByNurseId(empnur);
					   String id = util.getCurrentRunningNumber(1049,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					   if(id!=null && !id.equals("")) {
						  bean.setDischargeCheckListId(id);
					   }
					   boolean saveflag = util.saveWithOutCommit(bean,hibernateSession);
					 
					   if(saveflag){
							util.updateCurrentRunningNumber(1049,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							request.setAttribute("status","Discharge Check List succesfully saved with Id:"+id);
				    	    NurseActivityTbl nbean=new NurseActivityTbl();
				    	    EmpDetailsTbl emp = new EmpDetailsTbl();
						    emp.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());//this is nurse id
				    	    nbean.setEmpDetailsTbl(emp);
						    if(request.getParameter("processName")!=null){
								 nbean.setNurseAtivityName(request.getParameter("processName"));
						    }
						    nbean.setProcessId(id);
						     util.saveWithOutCommit(nbean,hibernateSession);
						    if(bean.getCheckOut()==1){
						    	 dao.updateMasterBed(bean,hibernateSession);
						    }
						    hibernateSession.getTransaction().commit();//Commit all the transactions at a time 
						    
					   }else{
						   request.setAttribute("status","Discharge Check List failed to this patient");
					   }
				 }else {
					  request.setAttribute("status","Patient Details already exits");
				 }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			hibernateSession.getTransaction().rollback();
		}finally{
			if(hibernateSession!=null && hibernateSession.isOpen()){
				hibernateSession.close();
			}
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
		String fromDate1=request.getParameter("fromDate1");
		String toDate1=request.getParameter("toDate1");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("HH:mm:ss");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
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
		EntityWithPageCount ep	=	dao.searchDCL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				if(l.length>0 && l[0]!=null){
					row.add(new JsonPrimitive(l[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>1 && l[1]!=null){
						row.add(new JsonPrimitive(l[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					if(l.length>2 && l[2]!=null && !l[2].toString().equals("")){
						row.add(new JsonPrimitive(l[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>3 && l[3]!=null && !l[3].toString().equals("")){
						if(l[3]!=null){
							row.add(new JsonPrimitive(l[3].toString()));
						}
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>4 && l[4]!=null){
						row.add(new JsonPrimitive(l[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>5 && l[5]!=null && !l[5].toString().equals("")){
						row.add(new JsonPrimitive(l[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>6 && l[6]!=null && !l[6].toString().equals("")){
						row.add(new JsonPrimitive(l[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>7 && l[7]!=null && !l[7].toString().equals("")){
						row.add(new JsonPrimitive(l[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>8 && l[8]!=null && !l[8].toString().equals("")){
						row.add(new JsonPrimitive(l[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					
					if(l.length>9 && l[9]!=null && !l[9].toString().equals("")){
						row.add(new JsonPrimitive(l[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
									
					if(l.length>10 && l[10]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)l[10])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>11 && l[11]!=null){
						row.add(new JsonPrimitive(sdf1.format(l[11])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.length>12 && l[12]!=null && !l[12].toString().equals("")){
						row.add(new JsonPrimitive(l[12].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
									
					if(l.length>13 && l[13]!=null){
						row.add(new JsonPrimitive(sdf2.format((Date)l[13])));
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
		
		DischargeCheckListTbl dvo			=	(DischargeCheckListTbl)form;
		try{
			String dischargeCheckListId							=	request.getParameter("dischargeCheckListId");
			dvo =(DischargeCheckListTbl)util.getObject("DischargeCheckListTbl", "dischargeCheckListId",dischargeCheckListId,0,0 );
			
			byte i=dao.getPatientDeathInfo(dvo);
			if(i==1){
				dvo.setIsDeath(true);
			}else
				dvo.setIsDeath(false);
			request.setAttribute("nursedischargeCheckList", dvo);
			request.setAttribute("buttonText",new String("update"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DischargeCheckListTbl bean  =	(DischargeCheckListTbl)form;
				PatientDetailsTbl pat	 	=	 new PatientDetailsTbl();
				EpisodeDetailsTbl episode   = 	 new EpisodeDetailsTbl();
				MasterDepartmentTbl dept	= 	 new MasterDepartmentTbl();
				MasterBedTbl bed 			= 	 new MasterBedTbl();
				EmpDetailsTbl doctor 		= 	 new EmpDetailsTbl();
				SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");	
				DateFormat timeFormatter				=	new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
				
				String 		id			    = 	"";
				int bedId = 0;
				if(request.getParameter("dischargeCheckListId")!=null && !request.getParameter("dischargeCheckListId").equals("")){
					id=request.getParameter("dischargeCheckListId");
					bean.setDischargeCheckListId(id);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					bean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					doctor.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					doctor.setFirstName(request.getParameter("doctorName"));
					bean.setEmpDetailsTblByConsultantId(doctor);
				}
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
					dept.setDepartmentDesc(request.getParameter("deptName"));
					bean.setMasterDepartmentTbl(dept);
				}
				if(request.getParameter("bedNumber")!=null && !request.getParameter("bedNumber").equals("")){
					bed.setBedId(Integer.parseInt(request.getParameter("bedNumber")));
					bed.setBedName(request.getParameter("bedName"));
					bean.setMasterBedTbl(bed);
				}else{
					bedId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.bedId", "BookBedTbl", "episodeDetailsTbl.episodeId",request.getParameter("episodeId"),"",""));
					if(bedId>0){
						bed.setBedId(bedId);
						bean.setMasterBedTbl(bed);
					}
				}
				 if(request.getParameter("dischargeDate1")!=null && !request.getParameter("dischargeDate1").equals("")){
					  Date converteddate=util.convertStringToDateFormat(request.getParameter("dischargeDate1"));
						bean.setDischargeDate(converteddate);
				 }
				 if(request.getParameter("createdDate1")!=null && !request.getParameter("createdDate1").equals("")){
					 bean.setCreatedDate(sdf.parse(request.getParameter("createdDate1")));
				 }
				 if(request.getParameter("createdTime1")!=null && !request.getParameter("createdTime1").equals("")){
					 bean.setCreatedTime(timeFormatter.parse(request.getParameter("createdTime1")));
				 }
				 dao.checkRecordAvailability(bean);
					 HttpSession session1			=	request.getSession(false);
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
					 bean.setCreatedBy(genBy);
					 EmpDetailsTbl empnur = new EmpDetailsTbl();
					 empnur.setEmployeeId(user.getEmpDetailsTbl().getEmployeeId());
					 bean.setEmpDetailsTblByNurseId(empnur);
					 long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(resultdate);
					 boolean updateflag = util.update(bean);
					 if(updateflag){
						 if(bean.getCheckOut()==1){
					    	 dao.updateMasterBed(bean,null);
					    }
						 request.setAttribute("status","Discharge Check List Succesfully Updated with Id:"+id);
					 }else{
						 request.setAttribute("status","Discharge Check List updation failed to this patient");
					 }
					 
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

	/**
	 * To Search IPD Episode Closed
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward searchPatientClosed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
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
		EntityWithPageCount ep	=	dao.searchClose(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse	 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(EpisodeDetailsTbl ed : list) {
				JsonArray row 				= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMiddleName()!=null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null  && ed.getPatientDetailsTbl().getLastName()!=null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				// Episode Type
				if(ed.getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 			= 	response.getWriter();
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
