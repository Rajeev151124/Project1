package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientIoDetailsTbl;
import com.cgsl.neura.bean.PatientIoTimingTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class IONursingDBAction  extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(IONursingDBAction.class);	
	IONursingDAO dao 					=	new IONursingDAO();
	Utility util						=	Utility.getInstance();
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list 					=	new ArrayList();
		PatientIoDetailsTbl bean		=	new PatientIoDetailsTbl();
		boolean isOpen                  =   false; 
		try{
			PatientDetailsTbl pdt       = 	new PatientDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				isOpen                  =	util. getEpisodeStatus(request.getParameter("patientId")); 
				pdt.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pdt);
			}
			EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				epi.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(epi);
			}
			if(request.getParameter("recfromdate")!=null && !request.getParameter("recfromdate").equalsIgnoreCase("") ){
				bean.setFromDate(request.getParameter("recfromdate"));
			}
			if(request.getParameter("rectodate")!=null && !request.getParameter("rectodate").equalsIgnoreCase("") ){
				bean.setToDate(request.getParameter("rectodate"));
			}
			Date date					=	new Date();
			SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
			if(isOpen){
				list                    = 	dao.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
				if(list!=null && list.size()!=0){
					Iterator it       	=	list.iterator();
					BookBedTbl bbt    	= 	null;
					while(it.hasNext()){
						bbt          	= 	(BookBedTbl)it.next();
					}
					bean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
					bean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
					bean.setMasterBedTbl(bbt.getMasterBedTbl());
					bean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
					bean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
					bean.setRecordingDate( sdf1.parse( util.convertDateFormat(date)  )); 
					request.setAttribute("nurseio", bean);
				}else{
					request.setAttribute("Status","NoBed");
				}
			}else{
				request.setAttribute("Status","NotOpen");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	
	public ActionForward displayInterval(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list					=	new ArrayList();
		ArrayList booklist					=	new ArrayList();
		PatientIoDetailsTbl bean		=	new PatientIoDetailsTbl();
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
		SimpleDateFormat sdfd			=	new SimpleDateFormat("dd/MM/yyyy");
		try{
			String timeFrom             = "";
	 		String timeTo               = "";
	 		String recIntrl             = "";
	 		String recfromdate				= "";
	 		String rectodate				= "";
	 		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
	 			PatientDetailsTbl pdt       = 	new PatientDetailsTbl(); 
	 			pdt.setPatientId(request.getParameter("patientId"));
	 			bean.setPatientDetailsTbl(pdt);
	 		}
	 		EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
	 		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
	 			epi.setEpisodeId(request.getParameter("episodeId"));
	 			bean.setEpisodeDetailsTbl(epi);
	 		}
	 		booklist                    = 	dao.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
	 		if(booklist!=null && booklist.size()!=0){
	 			Iterator it       	=	booklist.iterator();
	 			BookBedTbl bbt    	= 	null;
	 			while(it.hasNext()){
	 				bbt          	= 	(BookBedTbl)it.next();
	 			}
	 			bean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
	 			bean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
	 			bean.setMasterBedTbl(bbt.getMasterBedTbl());
	 			bean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
	 			bean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
	 		}
	 		
	 		if(request.getParameter("frmTime")!=null && !request.getParameter("frmTime").equalsIgnoreCase("") ){
	 			timeFrom=request.getParameter("frmTime");
	 			
	 			bean.setFromTime(timeFrom);
	 		}
	 		if(request.getParameter("toTim")!=null && !request.getParameter("toTim").equalsIgnoreCase("") ){
	 			timeTo=request.getParameter("toTim");
	 			
	 			bean.setToTime(timeTo);
	 		}	
	 		if(request.getParameter("recIntr")!=null && !request.getParameter("recIntr").equalsIgnoreCase("") && !request.getParameter("recIntr").equalsIgnoreCase("stat")){
	 			recIntrl=request.getParameter("recIntr");
	 			
	 			bean.setRecordingInterval(recIntrl);
	 		} 
	 		if(request.getParameter("recfromdate")!=null && !request.getParameter("recfromdate").equalsIgnoreCase("") ){
	 			recfromdate=request.getParameter("recfromdate");
	 			
	 			bean.setRecordingDate(sdfd.parse(request.getParameter("recfromdate")));
	 			bean.setFromDate(recfromdate);
	 		}
	 		if(request.getParameter("rectodate")!=null && !request.getParameter("rectodate").equalsIgnoreCase("") ){
	 			rectodate=request.getParameter("rectodate");
	 			
	 			bean.setRecordingEndDate(sdfd.parse(request.getParameter("rectodate")));
	 			bean.setToDate(rectodate);
	 		}
	 		request.setAttribute("nurseio", bean);
	 		recfromdate=recfromdate+" "+timeFrom;
	 		rectodate=rectodate+" "+timeTo; 
	 		
	 		
	 		Date fromDateTime=sdf.parse(recfromdate);
	 		Date toDateTime=sdf.parse(rectodate);
	 		PatientIoTimingTbl ioTime=	null;
	 		ioTime=new PatientIoTimingTbl();
	 		ioTime.setIoTakenTime(sdf.format(fromDateTime));
	 		list.add(ioTime);
	 		if(request.getParameter("recIntr")!=null &&  !request.getParameter("recIntr").equalsIgnoreCase("stat")){
	 			while(fromDateTime.before(toDateTime)){
	 				ioTime=	new PatientIoTimingTbl();
	 				Calendar cal=Calendar.getInstance();
	 				cal.setTime(fromDateTime);
	 				cal.add(cal.MINUTE, Integer.parseInt(bean.getRecordingInterval()));
	 				fromDateTime=cal.getTime();
	 				ioTime.setIoTakenTime(sdf.format(fromDateTime));
	 				list.add(ioTime);
	 			}
	 		}
	 		request.setAttribute("List",list);	
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) { 
				PatientIoDetailsTbl savebean 				=  (PatientIoDetailsTbl)form;
				PatientDetailsTbl  pdt                     =   null;
				EpisodeDetailsTbl epd						=	null;
				EmpDetailsTbl emp							=	null;
				MasterBedTbl bed							=	null;
				int count                                  =   0;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
					pdt                     =   new PatientDetailsTbl();
					pdt.setPatientId(request.getParameter("patientId"));
					savebean.setPatientDetailsTbl(pdt);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
					epd=new EpisodeDetailsTbl();
					epd.setEpisodeId(request.getParameter("episodeId"));
				}
				savebean.setEpisodeDetailsTbl(epd);
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equalsIgnoreCase("") ){
					emp=new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
				}
				savebean.setEmpDetailsTblByDoctorId(emp);
				if(request.getParameter("bed")!=null && !request.getParameter("bed").equalsIgnoreCase("") ){
					bed=new MasterBedTbl();
					bed.setBedId(Integer.parseInt(request.getParameter("bed")));
				}
				savebean.setMasterBedTbl(bed);
				if(request.getParameter("recFromTime")!=null && !request.getParameter("recFromTime").equalsIgnoreCase("") ){
					savebean.setFromTime(request.getParameter("recFromTime"));	
				}	
				if(request.getParameter("recToTime")!=null && !request.getParameter("recToTime").equalsIgnoreCase("") ){
					savebean.setToTime(request.getParameter("recToTime"));
				}	
				if(request.getParameter("recFromDate")!=null && !request.getParameter("recFromDate").equalsIgnoreCase("") ){
					savebean.setRecordingDate(util.convertStringToDateFormat(request.getParameter("recFromDate")));
				}
				if(request.getParameter("recToDate")!=null && !request.getParameter("recToDate").equalsIgnoreCase("") ){
					savebean.setRecordingEndDate(util.convertStringToDateFormat(request.getParameter("recToDate")));
				}
				if(request.getParameter("count1")!=null && !request.getParameter("count1").equalsIgnoreCase("")){
					count    = Integer.parseInt(request.getParameter("count1"));
				}
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equalsIgnoreCase("") ){
					savebean.setComments(request.getParameter("comments"));	
				}
				if(request.getParameter("recInterval")!=null && !request.getParameter("recInterval").equalsIgnoreCase("")){
					savebean.setRecordingInterval(request.getParameter("recInterval"));
				}
				HttpSession userSession					=	request.getSession(false);
				
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
				long serverTime							=	System.currentTimeMillis();
				Date date								=	new Date(serverTime);
				boolean flag                            =   dao.checkRecordStatus(savebean);
				if(flag==false){
					savebean.setGeneratedBy(genBy);
					savebean.setGeneratedDate(date);
					savebean.setGeneratedTime(date);
					int year 								=	Calendar.getInstance().get(Calendar.YEAR);
					savebean.setEmpDetailsTblByNurseId(user.getEmpDetailsTbl());
					String id 								=	util.getCurrentRunningNumber(1046,year,user.getMasterServiceEntityTbl().getServiceEntityId());  
					if(id!=null && !id.equalsIgnoreCase("")){
						savebean.setIoId(id);
						boolean saveflag						=	util.save(savebean); 
						if(saveflag){
							util.updateCurrentRunningNumber(1046,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							// saving chile table patient io timing tables...
							if(count>0 ){
								for(int i=1;i<=count;i++){
									if((request.getParameter("infusion"+i)!=null && !request.getParameter("infusion"+i).equalsIgnoreCase("")) || 
											(request.getParameter("infVol"+i)!=null && !request.getParameter("infVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("feed"+i)!=null && !request.getParameter("feed"+i).equalsIgnoreCase(""))  || 
											(request.getParameter("feedVol"+i)!=null && !request.getParameter("feedVol"+i).equalsIgnoreCase("")) ||
											(request.getParameter("oralIntake"+i)!=null && !request.getParameter("oralIntake"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("orlVol"+i)!=null  && !request.getParameter("orlVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("bloodProd"+i)!=null  && !request.getParameter("bloodProd"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("bldVol"+i)!=null && !request.getParameter("bldVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("othersInput"+i)!=null && !request.getParameter("othersInput"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("othersInputVol"+i)!=null && !request.getParameter("othersInputVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("inputText"+i)!=null &&  !request.getParameter("inputText"+i).equalsIgnoreCase("")) || 
											(request.getParameter("urine"+i)!=null  && !request.getParameter("urine"+i).equalsIgnoreCase(""))||
											(request.getParameter("urineVol"+i)!=null  && !request.getParameter("urineVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("stools"+i)!=null && !request.getParameter("stools"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("stoolsVol"+i)!=null && !request.getParameter("stoolsVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("vomitus"+i)!=null && !request.getParameter("vomitus"+i).equalsIgnoreCase("")) || 
											(request.getParameter("vomitusVol"+i)!=null && !request.getParameter("vomitusVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("drain"+i)!=null && !request.getParameter("drain"+i).equalsIgnoreCase("")) || 
											(request.getParameter("drnVol"+i)!=null && !request.getParameter("drnVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("rtAspirate"+i)!=null && !request.getParameter("rtAspirate"+i).equalsIgnoreCase("")) || 
											(request.getParameter("rtaspVol"+i)!=null && !request.getParameter("rtaspVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("othersOutput"+i)!=null && !request.getParameter("othersOutput"+i).equalsIgnoreCase("")) || 
											(request.getParameter("othersOutputVol"+i)!=null && !request.getParameter("othersOutputVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("outputText"+i)!=null && !request.getParameter("outputText"+i).equalsIgnoreCase(""))){
										PatientIoTimingTbl  childBean              =   new PatientIoTimingTbl();
										childBean.setPatientIoDetailsTbl(savebean);
										if(request.getParameter("fromTime"+i)!=null && !request.getParameter("fromTime"+i).equalsIgnoreCase("") ){
											childBean.setIoTakenTime (request.getParameter("fromTime"+i));
										}
										if(request.getParameter("infusion"+i)!=null && !request.getParameter("infusion"+i).equalsIgnoreCase("") ){
											childBean.setInfusion(request.getParameter("infusion"+i));
										}
										if(request.getParameter("infVol"+i)!=null && !request.getParameter("infVol"+i).equalsIgnoreCase("") ){
											childBean.setInflusionVolume(Integer.parseInt(request.getParameter("infVol"+i)));
										}
										if(request.getParameter("feed"+i)!=null && !request.getParameter("feed"+i).equalsIgnoreCase("") ){
											childBean.setEnteralFeeds(request.getParameter("feed"+i));
										}
										if(request.getParameter("feedVol"+i)!=null && !request.getParameter("feedVol"+i).equalsIgnoreCase("") ){
											childBean.setFeedVolume(Integer.parseInt(request.getParameter("feedVol"+i)));
										}
										if(request.getParameter("oralIntake"+i)!=null && !request.getParameter("oralIntake"+i).equalsIgnoreCase("") ){
											childBean.setOralIntake(request.getParameter("oralIntake"+i));   
										}
										
										if(request.getParameter("orlVol"+i)!=null && !request.getParameter("orlVol"+i).equalsIgnoreCase("") ){
					 						childBean.setOralIntakeVolume(Integer.parseInt(request.getParameter("orlVol"+i)));
					 					}
										if(request.getParameter("bloodProd"+i)!=null && !request.getParameter("bloodProd"+i).equalsIgnoreCase("") ){
											childBean.setBloodProducts(request.getParameter("bloodProd"+i));   
										}
										
										if(request.getParameter("bldVol"+i)!=null && !request.getParameter("bldVol"+i).equalsIgnoreCase("") ){
					 						childBean.setBloodProductsVolume(Integer.parseInt(request.getParameter("bldVol"+i)));
					 					}
										if(request.getParameter("othersInput"+i)!=null && !request.getParameter("othersInput"+i).equalsIgnoreCase("") ){
											childBean.setOthersIntakes(request.getParameter("othersInput"+i));   
										}
										
										if(request.getParameter("othersInputVol"+i)!=null && !request.getParameter("othersInputVol"+i).equalsIgnoreCase("") ){
											childBean.setOthersIntakesVolume(Integer.parseInt(request.getParameter("othersInputVol"+i)));
										}
										if(request.getParameter("inputText"+i)!=null && !request.getParameter("inputText"+i).equalsIgnoreCase("") ){
											childBean.setInputRemarks(request.getParameter("inputText"+i));
										}
										if(request.getParameter("urine"+i)!=null && !request.getParameter("urine"+i).equalsIgnoreCase("") ){
											childBean.setUrineOutput(request.getParameter("urine"+i)); 
										}
										if(request.getParameter("urineVol"+i)!=null && !request.getParameter("urineVol"+i).equalsIgnoreCase("") ){
											childBean.setUrineOutputVolume(Integer.parseInt(request.getParameter("urineVol"+i)));
										}
										if(request.getParameter("stools"+i)!=null && !request.getParameter("stools"+i).equalsIgnoreCase("") ){
											childBean.setLooseStools(request.getParameter("stools"+i)); 
										}
										if(request.getParameter("stoolsVol"+i)!=null && !request.getParameter("stoolsVol"+i).equalsIgnoreCase("") ){
											childBean.setLooseStoolsVolume(Integer.parseInt(request.getParameter("stoolsVol"+i)));
										}
										if(request.getParameter("vomitus"+i)!=null && !request.getParameter("vomitus"+i).equalsIgnoreCase("") ){
											childBean.setVomits(request.getParameter("vomitus"+i)); 
										}
										if(request.getParameter("vomitusVol"+i)!=null && !request.getParameter("vomitusVol"+i).equalsIgnoreCase("") ){
											childBean.setVomitsVolume(Integer.parseInt(request.getParameter("vomitusVol"+i)));
										}
										if(request.getParameter("drain"+i)!=null && !request.getParameter("drain"+i).equalsIgnoreCase("") ){
											childBean.setDrains(request.getParameter("drain"+i)); 
										}
										if(request.getParameter("drnVol"+i)!=null && !request.getParameter("drnVol"+i).equalsIgnoreCase("") ){
											childBean.setDrainsVolume(Integer.parseInt(request.getParameter("drnVol"+i)));
										}
										if(request.getParameter("rtAspirate"+i)!=null && !request.getParameter("rtAspirate"+i).equalsIgnoreCase("") ){
											childBean.setAspirate(request.getParameter("rtAspirate"+i));  
										}
										if(request.getParameter("rtaspVol"+i)!=null && !request.getParameter("rtaspVol"+i).equalsIgnoreCase("") ){
											childBean.setRtAspirateVolume(Integer.parseInt(request.getParameter("rtaspVol"+i)));
										}
										if(request.getParameter("othersOutput"+i)!=null && !request.getParameter("othersOutput"+i).equalsIgnoreCase("") ){
											childBean.setOthersOutputs(request.getParameter("othersOutput"+i));
										}
										if(request.getParameter("othersOutputVol"+i)!=null && !request.getParameter("othersOutputVol"+i).equalsIgnoreCase("") ){
											childBean.setOthersOutputsVolume(Integer.parseInt(request.getParameter("othersOutputVol"+i)));
										}
										if(request.getParameter("outputText"+i)!=null && !request.getParameter("outputText"+i).equalsIgnoreCase("") ){
											childBean.setOutputRemarks(request.getParameter("outputText"+i));
										}
										util.save(childBean);
									}
									request.setAttribute("Status","Saved Succesfully");
									request.setAttribute("ID",savebean.getIoId());
								}
							}
						}
					}
				}else{
					//started by spandana(IO Chart alert for same time slot)
					request.setAttribute("Status","IO Chart for same time already exist");
					//ended by spandana
				}
			}else{
				request.setAttribute("Status","resubmit");
				return mapping.findForward("reSubmit");
			}
			PatientIoDetailsTbl dbean		=	new PatientIoDetailsTbl();
			PatientDetailsTbl pdt       = 	new PatientDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				pdt.setPatientId(request.getParameter("patientId"));
				dbean.setPatientDetailsTbl(pdt);
			}	
			EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				epi.setEpisodeId(request.getParameter("episodeId"));
				dbean.setEpisodeDetailsTbl(epi);
			}
			if(request.getParameter("recfromdate")!=null && !request.getParameter("recfromdate").equalsIgnoreCase("") ){
				dbean.setFromDate(request.getParameter("recfromdate"));
			}
			if(request.getParameter("rectodate")!=null && !request.getParameter("rectodate").equalsIgnoreCase("") ){
				dbean.setToDate(request.getParameter("rectodate"));
			}
			Date date					=	new Date();
			SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
			ArrayList list                    = 	dao.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
			if(list!=null && list.size()!=0){
				Iterator it       	=	list.iterator();
				BookBedTbl bbt    	= 	null;
				while(it.hasNext()){
					bbt          	= 	(BookBedTbl)it.next();
				}
				dbean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
				dbean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
				dbean.setMasterBedTbl(bbt.getMasterBedTbl());
				dbean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
				dbean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
				dbean.setRecordingDate( sdf1.parse( util.convertDateFormat(date)  )); 
				request.setAttribute("nurseio", dbean);
			}else{
				request.setAttribute("Status","NoBed");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	} 
 
	public ActionForward searchIONursing(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientIoDetailsTbl> list	=	new ArrayList<PatientIoDetailsTbl>();
		String fromDate1						=	request.getParameter("fromDate");
		String toDate1							=	request.getParameter("toDate");
		String patientId						=	request.getParameter("patientId");
		Date fromDate							=	null;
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
		EntityWithPageCount ep	=	dao.searchIOChart(fromDate, toDate,patientId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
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
			for(PatientIoDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getIoId()));
				if(l.getEpisodeDetailsTbl()!=null && l.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterBedTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRecordingDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getRecordingDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRecordingEndDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getRecordingEndDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFromTime()!=null){
					row.add(new JsonPrimitive(l.getFromTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getToTime()!=null){
					row.add(new JsonPrimitive(l.getToTime()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTblByDoctorId() !=null){
					row.add(new JsonPrimitive(l.getEmpDetailsTblByDoctorId().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getEmpDetailsTblByNurseId() !=null){
					row.add(new JsonPrimitive(l.getEmpDetailsTblByNurseId().getFirstName()));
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
 
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		ArrayList list 					=	new ArrayList();
		ArrayList list1 				=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdfd			=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
		try{
			if(request.getParameter("ioId")!=null && !request.getParameter("ioId").equalsIgnoreCase("")){
				list 	 					=	dao.getDisplayPatientIoDetailsTbl(request.getParameter("ioId"));
				list1                     =   dao.getDisplayPatientIoTimingTbl(request.getParameter("ioId"));
			}
			PatientIoDetailsTbl addVo 	= 	new PatientIoDetailsTbl();
			if(list.size()>0){
				Iterator it               =  list.iterator();
				while(it.hasNext()){
					addVo                 = (PatientIoDetailsTbl)it.next();
					long days=ExpiryDateCheck.dateDifference(addVo.getRecordingEndDate());
					addVo.setDiffDays(days);
				}
			}
			String startTime="";
			if(list1!=null && list1.size()>0){
				Iterator lit=list1.iterator();
				while(lit.hasNext()){
					PatientIoTimingTbl ioTime=(PatientIoTimingTbl)lit.next();
					startTime=ioTime.getIoTakenTime();
				}
			}
			if(startTime==null || startTime.equalsIgnoreCase("")){
				startTime=sdf.format(addVo.getRecordingDate())+" "+addVo.getFromTime();
			}
			String endDate=sdf.format(addVo.getRecordingEndDate())+" "+addVo.getToTime();
			Date fromDate=sdfd.parse(startTime);
			Date toDate=sdfd.parse(endDate);
			PatientIoTimingTbl ioTime=null;
			while(fromDate.before(toDate)){
				ioTime=	new PatientIoTimingTbl();
				Calendar cal=Calendar.getInstance();
				cal.setTime(fromDate);
				if(addVo.getRecordingInterval()!=null){
					cal.add(cal.MINUTE, Integer.parseInt(addVo.getRecordingInterval()));
				}
				fromDate=cal.getTime();
				ioTime.setIoTakenTime(sdfd.format(fromDate));
				list1.add(ioTime);
			}
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("nurseio",addVo);
			request.setAttribute("List",list1);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientIoDetailsTbl savebean 				=  (PatientIoDetailsTbl)form;
				int count                                  =   0;
				boolean flag                               = 	false;
				if(request.getParameter("ioId")!=null && !request.getParameter("ioId").equalsIgnoreCase("")){
					savebean=(PatientIoDetailsTbl)util.getObject("PatientIoDetailsTbl", "ioId", request.getParameter("ioId"), 0, 0);
					if(request.getParameter("recInterval")!=null && !request.getParameter("recInterval").equalsIgnoreCase("")){
						savebean.setRecordingInterval(request.getParameter("recInterval"));
		  		  	} 		
					flag= util.update(savebean);
					if(flag){
						if(request.getParameter("count1")!=null && !request.getParameter("count1").equalsIgnoreCase("")){
							count    = Integer.parseInt(request.getParameter("count1"));	
						}
						// saving chile table patient io timing tables...
						PatientIoTimingTbl  childBean              =null;
						if(count>0 ){
							for(int i=1;i<=count;i++){
								if(request.getParameter("lineId"+i)==null || request.getParameter("lineId"+i).equalsIgnoreCase("") ){
									if((request.getParameter("infusion"+i)!=null && !request.getParameter("infusion"+i).equalsIgnoreCase("")) || 
											(request.getParameter("infVol"+i)!=null && !request.getParameter("infVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("feed"+i)!=null && !request.getParameter("feed"+i).equalsIgnoreCase(""))  || 
											(request.getParameter("feedVol"+i)!=null && !request.getParameter("feedVol"+i).equalsIgnoreCase("")) ||
											(request.getParameter("oralIntake"+i)!=null && !request.getParameter("oralIntake"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("orlVol"+i)!=null  && !request.getParameter("orlVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("bloodProd"+i)!=null  && !request.getParameter("bloodProd"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("bldVol"+i)!=null && !request.getParameter("bldVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("othersInput"+i)!=null && !request.getParameter("othersInput"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("othersInputVol"+i)!=null && !request.getParameter("othersInputVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("inputText"+i)!=null &&  !request.getParameter("inputText"+i).equalsIgnoreCase("")) || 
											(request.getParameter("urine"+i)!=null  && !request.getParameter("urine"+i).equalsIgnoreCase(""))||
											(request.getParameter("urineVol"+i)!=null  && !request.getParameter("urineVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("stools"+i)!=null && !request.getParameter("stools"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("stoolsVol"+i)!=null && !request.getParameter("stoolsVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("vomitus"+i)!=null && !request.getParameter("vomitus"+i).equalsIgnoreCase("")) || 
											(request.getParameter("vomitusVol"+i)!=null && !request.getParameter("vomitusVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("drain"+i)!=null && !request.getParameter("drain"+i).equalsIgnoreCase("")) || 
											(request.getParameter("drnVol"+i)!=null && !request.getParameter("drnVol"+i).equalsIgnoreCase(""))|| 
											(request.getParameter("rtAspirate"+i)!=null && !request.getParameter("rtAspirate"+i).equalsIgnoreCase("")) || 
											(request.getParameter("rtaspVol"+i)!=null && !request.getParameter("rtaspVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("othersOutput"+i)!=null && !request.getParameter("othersOutput"+i).equalsIgnoreCase("")) || 
											(request.getParameter("othersOutputVol"+i)!=null && !request.getParameter("othersOutputVol"+i).equalsIgnoreCase("")) || 
											(request.getParameter("outputText"+i)!=null && !request.getParameter("outputText"+i).equalsIgnoreCase(""))){
										
										
										childBean              =   new PatientIoTimingTbl();
										childBean.setPatientIoDetailsTbl(savebean);
										if(request.getParameter("fromTime"+i)!=null && !request.getParameter("fromTime"+i).equalsIgnoreCase("") ){
											childBean.setIoTakenTime (request.getParameter("fromTime"+i));
										}
			  		 					if(request.getParameter("infusion"+i)!=null && !request.getParameter("infusion"+i).equalsIgnoreCase("") ){
					 						childBean.setInfusion(request.getParameter("infusion"+i));
					 					}
					 					if(request.getParameter("infVol"+i)!=null && !request.getParameter("infVol"+i).equalsIgnoreCase("") ){
					 						childBean.setInflusionVolume(Integer.parseInt(request.getParameter("infVol"+i)));
					 					}
					 					if(request.getParameter("feed"+i)!=null && !request.getParameter("feed"+i).equalsIgnoreCase("") ){
					 						childBean.setEnteralFeeds(request.getParameter("feed"+i));
					 					}
					 					if(request.getParameter("feedVol"+i)!=null && !request.getParameter("feedVol"+i).equalsIgnoreCase("") ){
					 						childBean.setFeedVolume(Integer.parseInt(request.getParameter("feedVol"+i)));
					 					}
					 					if(request.getParameter("oralIntake"+i)!=null && !request.getParameter("oralIntake"+i).equalsIgnoreCase("") ){
					 						childBean.setOralIntake(request.getParameter("oralIntake"+i));   
					 					}
					 					if(request.getParameter("orlVol"+i)!=null && !request.getParameter("orlVol"+i).equalsIgnoreCase("") ){
					 						childBean.setOralIntakeVolume(Integer.parseInt(request.getParameter("orlVol"+i)));
					 					}
					 					if(request.getParameter("bloodProd"+i)!=null && !request.getParameter("bloodProd"+i).equalsIgnoreCase("") ){
					 						childBean.setBloodProducts(request.getParameter("bloodProd"+i));   
					 					}
					 					if(request.getParameter("bldVol"+i)!=null && !request.getParameter("bldVol"+i).equalsIgnoreCase("") ){
					 						childBean.setBloodProductsVolume(Integer.parseInt(request.getParameter("bldVol"+i)));
					 					}
					 					if(request.getParameter("othersInput"+i)!=null && !request.getParameter("othersInput"+i).equalsIgnoreCase("") ){
					 						childBean.setOthersIntakes(request.getParameter("othersInput"+i));   
					 					}
					 					if(request.getParameter("othersInputVol"+i)!=null && !request.getParameter("othersInputVol"+i).equalsIgnoreCase("") ){
					 						childBean.setOthersIntakesVolume(Integer.parseInt(request.getParameter("othersInputVol"+i)));
					 					}
					 					if(request.getParameter("inputText"+i)!=null && !request.getParameter("inputText"+i).equalsIgnoreCase("") ){
					 						childBean.setInputRemarks(request.getParameter("inputText"+i));
					 					}
					 					
					 					if(request.getParameter("urine"+i)!=null && !request.getParameter("urine"+i).equalsIgnoreCase("") ){
					 						childBean.setUrineOutput(request.getParameter("urine"+i)); 
					 					}
					 					if(request.getParameter("urineVol"+i)!=null && !request.getParameter("urineVol"+i).equalsIgnoreCase("") ){
					 						childBean.setUrineOutputVolume(Integer.parseInt(request.getParameter("urineVol"+i)));
					 					}
					 					if(request.getParameter("stools"+i)!=null && !request.getParameter("stools"+i).equalsIgnoreCase("") ){
					 						childBean.setLooseStools(request.getParameter("stools"+i)); 
					 					}
					 					if(request.getParameter("stoolsVol"+i)!=null && !request.getParameter("stoolsVol"+i).equalsIgnoreCase("") ){
					 						childBean.setLooseStoolsVolume(Integer.parseInt(request.getParameter("stoolsVol"+i)));
					 					}
					 					if(request.getParameter("vomitus"+i)!=null && !request.getParameter("vomitus"+i).equalsIgnoreCase("") ){
					 						childBean.setVomits(request.getParameter("vomitus"+i)); 
					 					}
					 					if(request.getParameter("vomitusVol"+i)!=null && !request.getParameter("vomitusVol"+i).equalsIgnoreCase("") ){
					 						childBean.setVomitsVolume(Integer.parseInt(request.getParameter("vomitusVol"+i)));
					 					}
					 					if(request.getParameter("drain"+i)!=null && !request.getParameter("drain"+i).equalsIgnoreCase("") ){
					 						childBean.setDrains(request.getParameter("drain"+i)); 
					 					}
					 					if(request.getParameter("drnVol"+i)!=null && !request.getParameter("drnVol"+i).equalsIgnoreCase("") ){
					 						childBean.setDrainsVolume(Integer.parseInt(request.getParameter("drnVol"+i)));
					 					}
					 					if(request.getParameter("rtAspirate"+i)!=null && !request.getParameter("rtAspirate"+i).equalsIgnoreCase("") ){
					 						childBean.setAspirate(request.getParameter("rtAspirate"+i));  
					 					}
					 					if(request.getParameter("rtaspVol"+i)!=null && !request.getParameter("rtaspVol"+i).equalsIgnoreCase("") ){
					 						childBean.setRtAspirateVolume(Integer.parseInt(request.getParameter("rtaspVol"+i)));
					 					}
					 					if(request.getParameter("othersOutput"+i)!=null && !request.getParameter("othersOutput"+i).equalsIgnoreCase("") ){
											childBean.setOthersOutputs(request.getParameter("othersOutput"+i));
										}
										if(request.getParameter("othersOutputVol"+i)!=null && !request.getParameter("othersOutputVol"+i).equalsIgnoreCase("") ){
											childBean.setOthersOutputsVolume(Integer.parseInt(request.getParameter("othersOutputVol"+i)));
										}
					 					if(request.getParameter("outputText"+i)!=null && !request.getParameter("outputText"+i).equalsIgnoreCase("") ){
					 						childBean.setOutputRemarks(request.getParameter("outputText"+i));
					 					}
			  		 					util.save(childBean);
									}
								}
							}
							request.setAttribute("Status","Saved Succesfully");
							request.setAttribute("ID",savebean.getIoId());
						}
					}
				}
				PatientIoDetailsTbl dbean		=	new PatientIoDetailsTbl();
				PatientDetailsTbl pdt       = 	new PatientDetailsTbl();
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
					pdt.setPatientId(request.getParameter("patientId"));
					dbean.setPatientDetailsTbl(pdt);
				}	
				EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
					epi.setEpisodeId(request.getParameter("episodeId"));
					dbean.setEpisodeDetailsTbl(epi);
				}
				ArrayList list                    = 	dao.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
				if(list!=null && list.size()!=0){
					Iterator it       	=	list.iterator();
					BookBedTbl bbt    	= 	null;
					while(it.hasNext()){
						bbt          	= 	(BookBedTbl)it.next();
					}
					dbean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
					dbean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
					dbean.setMasterBedTbl(bbt.getMasterBedTbl());
					dbean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
					dbean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
					request.setAttribute("nurseio", dbean);
				}else{
					request.setAttribute("Status","NoBed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	 
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	public ActionForward displayUpdateInterval(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list					=	new ArrayList();
		ArrayList booklist					=	new ArrayList();
		PatientIoDetailsTbl bean		=	new PatientIoDetailsTbl();
		SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
		SimpleDateFormat sdfd			=	new SimpleDateFormat("dd/MM/yyyy");
		try{
			String timeFrom             = "";
			String timeTo               = "";
			String recIntrl             = "";
			String recfromdate				= "";
			String rectodate				= "";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				PatientDetailsTbl pdt       = 	new PatientDetailsTbl(); 
				pdt.setPatientId(request.getParameter("patientId"));
				bean.setPatientDetailsTbl(pdt);
			}
			EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				epi.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(epi);
			}
			booklist                    = 	dao.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
			if(booklist!=null && booklist.size()!=0){
				Iterator it       	=	booklist.iterator();
				BookBedTbl bbt    	= 	null;
				while(it.hasNext()){
					bbt          	= 	(BookBedTbl)it.next();
				}
				bean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
				bean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
				bean.setMasterBedTbl(bbt.getMasterBedTbl());
				bean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
				bean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
			}
			if(request.getParameter("frmTime")!=null && !request.getParameter("frmTime").equalsIgnoreCase("") ){
				timeFrom=request.getParameter("frmTime");
				
				bean.setFromTime(timeFrom);
			}
			if(request.getParameter("toTim")!=null && !request.getParameter("toTim").equalsIgnoreCase("") ){
				timeTo=request.getParameter("toTim");
				
				bean.setToTime(timeTo);
			}	
			if(request.getParameter("recIntr")!=null && !request.getParameter("recIntr").equalsIgnoreCase("") && !request.getParameter("recIntr").equalsIgnoreCase("stat")){
				recIntrl=request.getParameter("recIntr");
				
				bean.setRecordingInterval(recIntrl);
			} 
			if(request.getParameter("recfromdate")!=null && !request.getParameter("recfromdate").equalsIgnoreCase("") ){
				recfromdate=request.getParameter("recfromdate");
				
				bean.setFromDate(recfromdate);
				bean.setRecordingDate(sdfd.parse(request.getParameter("recfromdate")));
			}
			if(request.getParameter("rectodate")!=null && !request.getParameter("rectodate").equalsIgnoreCase("") ){
				rectodate=request.getParameter("rectodate");
				
				bean.setToDate(rectodate);
				bean.setRecordingEndDate(sdfd.parse(request.getParameter("rectodate")));
			}
			request.setAttribute("nurseio", bean);
			if(request.getParameter("ioDId")!=null && !request.getParameter("ioDId").equalsIgnoreCase("")){
				bean.setIoId(request.getParameter("ioDId"));
				list=dao.getDisplayPatientIoTimingTbl(request.getParameter("ioDId"));
			}
			String startTime="";
			if(list!=null && list.size()>0){
				Iterator lit=list.iterator();
				while(lit.hasNext()){
					PatientIoTimingTbl ioTime=(PatientIoTimingTbl)lit.next();
					startTime=ioTime.getIoTakenTime();
					
				}
			}
			recfromdate=recfromdate+" "+timeFrom;
			rectodate=rectodate+" "+timeTo;
			if(startTime==null || startTime.equalsIgnoreCase("")){
				startTime=recfromdate;
			}
			
			
			Date fromDateTime=sdf.parse(startTime);
			Date toDateTime=sdf.parse(rectodate);
			PatientIoTimingTbl ioTime=	null;
			if(request.getParameter("recIntr")!=null &&  !request.getParameter("recIntr").equalsIgnoreCase("stat")){
				while(fromDateTime.before(toDateTime)){
					ioTime=	new PatientIoTimingTbl();
					Calendar cal=Calendar.getInstance();
					cal.setTime(fromDateTime);
					cal.add(cal.MINUTE, Integer.parseInt(bean.getRecordingInterval()));
					fromDateTime=cal.getTime();
					ioTime.setIoTakenTime(sdf.format(fromDateTime));
					list.add(ioTime);
				}
			}
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("List",list);	
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}	
		return mapping.findForward("success");	
	} 
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		request.setAttribute("nurseio", null);
		return mapping.findForward("success");
	}
 	
}