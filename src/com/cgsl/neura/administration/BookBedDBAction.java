package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;

/**
 * Nov 10, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class BookBedDBAction extends DispatchAction{
	org.apache.log4j.Logger	log			=  Logger.getLogger(BookBedDBAction.class);	
	Utility util 						= 	Utility.getInstance();
	BookBedDAO dao 						= 	new BookBedDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns available bed list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SearchBedInputVO bean 		= 	(SearchBedInputVO)form;
			HttpSession session			=	request.getSession(false);
			session.setAttribute("savevo",bean);
			ArrayList list				=	dao.searchBedView(bean);
			JsonArray array=new JsonArray();
			Iterator it=list.iterator();
			while(it.hasNext()){
				JsonObject nurseObject	=	new JsonObject();
				MasterNursingStationTbl nurse = (MasterNursingStationTbl)it.next();
				nurseObject.addProperty("nuractivityId", nurse.getNursingStationId());
				nurseObject.addProperty("nuractivityDesc",nurse.getNursingStationDesc());
				JsonArray cArray = new JsonArray();
				ArrayList catSet = nurse.getNurseCat();
				ArrayList catList = new ArrayList(catSet);
				Iterator catIt = catList.iterator();
				while(catIt.hasNext()){
					JsonObject catObject = new JsonObject();
					NursingCategoryAssgnTbl nur = (NursingCategoryAssgnTbl)catIt.next();
					catObject.addProperty("catId", nur.getMasterRateTypeTbl().getRateTypeId());
					catObject.addProperty("catDesc", nur.getMasterRateTypeTbl().getRateTypeDesc());
					if(nur.getMasterRateTypeTbl().getRateTypeCode()!=null){
						catObject.addProperty("catCode", nur.getMasterRateTypeTbl().getRateTypeCode());
					}else{
						catObject.addProperty("catCode", "");
					}
					catObject.addProperty("floorDesc", nur.getMasterFloorTbl().getFloorDesc());
					cArray.add(catObject);
					JsonArray bedArray = new JsonArray();
					ArrayList bedSet = nur.getBed();
					ArrayList bedList = new ArrayList(bedSet);
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						JsonObject bedObject = new JsonObject();
						MasterBedTbl bed = (MasterBedTbl)bedIt.next();
						bedObject.addProperty("bedId",bed.getBedId());
						bedObject.addProperty("bedName",bed.getBedName());
						bedObject.addProperty("bedStatus",bed.getCurrentStatus());
						if(bed.getPat()!=null && bed.getPat().getFirstName()!=null){
							bedObject.addProperty("patName",bed.getPat().getFirstName()+"/");
						}else{
							bedObject.addProperty("patName","");
						}
						if(bed.getPat()!=null && bed.getPat().getPatientId()!=null){
							bedObject.addProperty("patId",bed.getPat().getPatientId()+"/");
						}else{
							bedObject.addProperty("patId","");
						}
						if(bed.getPat()!=null && bed.getPat().getMasterGenderTbl()!=null){
							bedObject.addProperty("gender",bed.getPat().getMasterGenderTbl().getGenderDesc());
						}else{
							bedObject.addProperty("gender","");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							bedObject.addProperty("episodeId",bed.getEpisode().getEpisodeId());
						}else{
							bedObject.addProperty("episodeId","");
						}
						bedArray.add(bedObject);
					}
					catObject.add("bedArray", bedArray);
				}
				nurseObject.add("catArray", cArray);
				array.add(nurseObject);
			}
			request.setAttribute("patientID",bean.getPatientID());
			request.setAttribute("list",array);
			request.setAttribute("searchBean",bean);
			if(list.size()==0){
				request.setAttribute("status","No records Found");
			}
			if(request.getParameter("fromTransfer")!=null){
				return mapping.findForward("transfer");
			}
			else{
				return mapping.findForward("success");	
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
			return mapping.findForward("failure");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns available bed list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward bedGraphicalSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SearchBedInputVO bean 		= 	(SearchBedInputVO)form;
			HttpSession session			=	request.getSession(false);
			session.setAttribute("savevo",bean);
			ArrayList list				=	dao.searchBedView(bean);
			JsonArray array=new JsonArray();
			Iterator it = list.iterator();
			while(it.hasNext()){
				JsonObject nurseObject	=	new JsonObject();
				MasterNursingStationTbl nurse=(MasterNursingStationTbl)it.next();
				nurseObject.addProperty("nuractivityId", nurse.getNursingStationId());
				nurseObject.addProperty("nuractivityDesc",nurse.getNursingStationDesc());
				JsonArray cArray=new JsonArray();
				ArrayList catSet=nurse.getNurseCat();
				ArrayList catList=new ArrayList(catSet);
				Iterator catIt=catList.iterator();
				while(catIt.hasNext()){
					JsonObject catObject=new JsonObject();
					NursingCategoryAssgnTbl nur=(NursingCategoryAssgnTbl)catIt.next();
					catObject.addProperty("catId", nur.getMasterRateTypeTbl().getRateTypeId());
					catObject.addProperty("catDesc", nur.getMasterRateTypeTbl().getRateTypeDesc());
					catObject.addProperty("floorDesc", nur.getMasterFloorTbl().getFloorDesc());
					cArray.add(catObject);
					JsonArray bedArray =new JsonArray();
					ArrayList bedSet = nur.getBed();
					ArrayList bedList=new ArrayList(bedSet);
					Iterator bedIt=bedList.iterator();
					while(bedIt.hasNext()){
						JsonObject bedObject=new JsonObject();
						MasterBedTbl bed=(MasterBedTbl)bedIt.next();
						bedObject.addProperty("bedId",bed.getBedId());
						bedObject.addProperty("bedName",bed.getBedName());
						bedObject.addProperty("bedStatus",bed.getCurrentStatus());
						if(bed.getPat()!=null && bed.getPat().getFirstName()!=null){
							bedObject.addProperty("patName",bed.getPat().getFirstName()+"/");
						}else if(!bed.getCurrentStatus().equalsIgnoreCase("A")){
							bedObject.addProperty("patName","No Name");
						}else{
							bedObject.addProperty("patName","");
						}
						if(bed.getPat()!=null && bed.getPat().getPatientId()!=null){
							bedObject.addProperty("patId",bed.getPat().getPatientId());
						}else{
							bedObject.addProperty("patId","");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							bedObject.addProperty("episodeId",bed.getEpisode().getEpisodeId());
						}else{
							bedObject.addProperty("episodeId","");
						}
						if(bed.getPat()!=null && bed.getPat().getMasterGenderTbl()!=null){
							bedObject.addProperty("gender",bed.getPat().getMasterGenderTbl().getGenderDesc());
						}else{
							bedObject.addProperty("gender","");
						}
						
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean labFlag = dao.getLabDetails(bed.getEpisode().getEpisodeId());
							if(labFlag)
								bedObject.addProperty("lab","collected");
							else
								bedObject.addProperty("lab","pending");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean medicalDischargeFlag = dao.getMedicalDischargeDetails(bed.getEpisode().getEpisodeId());
							if(medicalDischargeFlag)
								bedObject.addProperty("medicalDischarge","active");
							else
								bedObject.addProperty("medicalDischarge","inActive");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							ArrayList<AllergyDetailsTbl> allergiesList=util.tableDetails("AllergyDetailsTbl", "episodeDetailsTbl.episodeId", bed.getEpisode().getEpisodeId());
							if(allergiesList!=null && allergiesList.size()>0){
								bedObject.addProperty("allergies","open");
							}else{
								bedObject.addProperty("allergies","close");
							}
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean medicationFlag = dao.checkMedicationOrder(bed.getEpisode().getEpisodeId());
							if(medicationFlag){
								bedObject.addProperty("medication","yes");
							}else{
								bedObject.addProperty("medication","no");
							}
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean pendingServFlag = dao.checkPendingServices(bed.getEpisode().getEpisodeId());
							if(pendingServFlag){
								bedObject.addProperty("pendingServices","notConfirmed");
							}else{
								bedObject.addProperty("pendingServices","confirmed");
							}
						}
						bedArray.add(bedObject);
					}
					catObject.add("bedArray", bedArray);
				}
				nurseObject.add("catArray", cArray);
				array.add(nurseObject);
			}
			String pid 					= 	bean.getPatientID();
			request.setAttribute("patientID",pid);
			request.setAttribute("list",array);
			request.setAttribute("searchBean",bean);
			if(list.size()==0){
				request.setAttribute("status","No records Found");
			}
			return mapping.findForward("bedView");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("bedView");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns available bed list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward emergencyBedSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			int treatmentId = 0;
			String pZone = "";
			if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
				treatmentId = Integer.parseInt(request.getParameter("treatmentId"));
			}
			if(request.getParameter("priorityZone")!=null && !request.getParameter("priorityZone").equals("")){
				pZone = request.getParameter("priorityZone");
			}
			ArrayList<Object[]> list				=	dao.searchEmergencyBedView(treatmentId,pZone);
			JsonArray bedArray = new JsonArray();
			Iterator bedIt = list.iterator();
			while(bedIt.hasNext()){
				JsonObject bedObject = new JsonObject();
				Object[] bed = (Object[])bedIt.next();
				if(bed[0]!=null){
					bedObject.addProperty("bedId",Integer.parseInt(bed[0].toString()));
				}else{
					bedObject.addProperty("bedId",0);
				}
				if(bed[1]!=null){
					bedObject.addProperty("bedName",bed[1].toString());
				}else{
					bedObject.addProperty("bedName","");
				}
				if(bed[2]!=null){
					bedObject.addProperty("bedStatus",bed[2].toString());
				}else{
					bedObject.addProperty("bedStatus","");
				}
				bedArray.add(bedObject);
			}
			request.setAttribute("list",bedArray);
			if(list.size()==0){
				request.setAttribute("status","No records Found");
			}
			
		}catch(Exception e){
			log.error(e);
		}
		if(request.getParameter("fromSndryTriage")!=null && !request.getParameter("fromSndryTriage").equals("") && request.getParameter("fromSndryTriage").equalsIgnoreCase("secondaryTriage")){
			return mapping.findForward("scndryEmg");	
		}else{
			return mapping.findForward("primaryEmg");
		}
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message for book bed 
	 * @throws IOException
	 * @throws ServletException
	 */
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message for book bed 
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward bookbedInEpisode(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			int year = 	Calendar.getInstance().get(Calendar.YEAR);
			java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
			BookBedTbl bed 				= 	new BookBedTbl();
			TurnAroundNurseTbl	tn		=	new TurnAroundNurseTbl();		
			PatientDetailsTbl pat 		= 	null;
			EmpDetailsTbl emp 			= 	null;
			MasterBedTbl mbt 			= 	null;
			MasterRateTypeTbl	mrt		=	null;
			String patId = "";
			String fromDate = "";
			String toDate = "";
			String payer = "";
			String customerGrp = "";
			Integer rateType = 0;
			int bedId = 0;
			String payerTarrif="";
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				bedId = Integer.parseInt(request.getParameter("bedID"));
				mbt = new MasterBedTbl();
				mbt.setBedId(bedId);
				mbt.setSaveFlag((byte)0);
				
			}
			boolean bedFlag = dao.checkBedStatus(bedId);
			if(bedFlag){
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
					pat 	=	new PatientDetailsTbl();
					patId	=	request.getParameter("patientID");
					pat.setPatientId(patId);
				}
				tn.setPatientDetailsTbl(pat);
				tn.setBedAssignedTime(genDate);
				tn.setStatus("Bed Assigned");
				if(request.getParameter("payer")!=null && !request.getParameter("payer").equals("")){
					payer = request.getParameter("payer");
				}
				if(request.getParameter("payerTarrif")!=null && !request.getParameter("payerTarrif").equals("")){
					payerTarrif = request.getParameter("payerTarrif");
				}
				if(request.getParameter("customerGrp")!=null && !request.getParameter("customerGrp").equals("")){
					customerGrp = request.getParameter("customerGrp");
				}
				bed.setPatientDetailsTbl(pat);
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					fromDate = request.getParameter("fromDate");
					bed.setDateFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					toDate = request.getParameter("toDate");
					bed.setDateTo(sdf.parse(request.getParameter("toDate")));
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					bed.setDateToDate(sdf.parse(toDate));
				}
				if(request.getParameter("consultingDoctor")!=null && !request.getParameter("consultingDoctor").equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
				}
				bed.setEmpDetailsTbl(emp);
				bed.setMasterBedTbl(mbt);
				
				if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
					bed.setCheckUnAvailability("0");
					mrt = new MasterRateTypeTbl();
					rateType = Integer.parseInt(request.getParameter("treatmentId"));
					mrt.setRateTypeId(rateType);
					bed.setMasterRateTypeTbl(mrt);
					
				}else{
					if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("")){
						bed.setCheckUnAvailability("1");
						if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							bed.setRemarks(request.getParameter("remarks"));
						}
						if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
							mrt = new MasterRateTypeTbl();
							rateType = Integer.parseInt(request.getParameter("rateTypeId"));
							mrt.setRateTypeId(rateType);
							bed.setMasterRateTypeTbl(mrt);
						}
					}else{
						bed.setCheckUnAvailability("0");
						mrt = new MasterRateTypeTbl();
						rateType = Integer.parseInt(request.getParameter("catID"));
						mrt.setRateTypeId(rateType);
						bed.setMasterRateTypeTbl(mrt);
					}
				}
				bed.setLineId(1);
				bed.setCancelFlag((byte)0);// for cancel bed
				bed.setGeneratedBy(genBy);
				bed.setGeneratedDate(genDate);
				bed.setGeneratedTime(genDate);
				//Checking wheather the bed is booked for this encounter already or not
				boolean flag = dao.checkingPatientID(fromDate,toDate,patId,"BookBedTbl");
				if(flag){
					request.setAttribute("status","For this patient bed is already booked in this range");
				}else{	
					//checking servicePrice is defined or not
					MsCustomerSpTbl custObj = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", payer, 0,0);
					ArrayList priceList = util.getPriceForService(customerGrp, "BEDC000001", payer,payerTarrif,"", rateType,0.00,custObj);
					if(priceList!=null && priceList.size()>0){
						util.save(tn);
						String id = util.getCurrentRunningNumber(1010,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						boolean saveflag = false;
						if(id!=null && !id.equals("")){
							bed.setTurnAroundNurseTbl(tn);
							bed.setBookingId(id);
							saveflag = util.save(bed);
							if(saveflag){
								util.updateCurrentRunningNumber(1010,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				    			request.setAttribute("status","Bed booked successfully with id:-"+id);
				    			request.setAttribute("bookingID",id);
				    			dao.updateBedStatus(bedId,"B"); 
				    			BookBedTbl smsObj 	=	(BookBedTbl)util.getObject("BookBedTbl", "bookingId", id, 0, 0);
								if(smsObj!=null){
									
									if(smsObj.getPatientDetailsTbl()!=null && smsObj.getEmpDetailsTbl()!=null){
										String empName = "";
										String patientId= "";
										if(smsObj.getEmpDetailsTbl().getMasterTitleTbl()!=null){
											empName = smsObj.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
										}
										if(smsObj.getEmpDetailsTbl().getFirstName()!=null){
											empName = empName+" "+smsObj.getEmpDetailsTbl().getFirstName();
										}
										if(smsObj.getEmpDetailsTbl().getLastName()!=null){
											empName = empName+" "+smsObj.getEmpDetailsTbl().getLastName();
										}
										
										if(smsObj.getPatientDetailsTbl().getPatientId()!=null){
											patientId = patientId+" "+smsObj.getPatientDetailsTbl().getPatientId();
										}
										
									}
								}
							}else{
								request.setAttribute("status","Bed booking failed");
				    		}
						}	
					}else{
						String rateTypeDesc = util.getDescFromId("rateTypeId", "rateTypeDesc", "MasterRateTypeTbl", rateType);
						request.setAttribute("status","Bed Price is not defined for "+rateTypeDesc+" ");
					}
				}
			}else{
				request.setAttribute("status","Bed is already booked by another person");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		if(request.getParameter("bookEmg")!=null && !request.getParameter("bookEmg").equals("") && request.getParameter("bookEmg").equalsIgnoreCase("Emergency")){
			return mapping.findForward("primaryEmg");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message for book bed 
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateBedInScndryTriage(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String bookingId="";
		MasterBedTbl bed = null;
		MasterRateTypeTbl rate = null;
		String patientId="";
		String episodeId="";
		int rateTypeId = 0;
		if(request.getParameter("bookingId")!=null && !request.getParameter("bookingId").equals("")){
			bookingId = request.getParameter("bookingId");
		}
		try{
			SearchBedInputVO vo = new SearchBedInputVO();
			vo.setBookingID(bookingId);
			ArrayList oldBedBean =  dao.getBookingIDDetails(vo);
			BookBedTbl bvo 				= 	null;
			for(int i=0; i<oldBedBean.size(); i++){
				bvo = (BookBedTbl)oldBedBean.get(i);
			}
			if(bvo!=null &&bvo.getPatientDetailsTbl()!=null){
				patientId = bvo.getPatientDetailsTbl().getPatientId();
			}
			if(bvo!=null &&bvo.getEpisodeDetailsTbl()!=null){
				episodeId = bvo.getEpisodeDetailsTbl().getEpisodeId();
			}
			int oldBedId = bvo.getMasterBedTbl().getBedId();
			int currentBedId = 0;
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				currentBedId = Integer.parseInt(request.getParameter("bedID"));
				bed = new MasterBedTbl();
				bed.setBedId(currentBedId);
			}
			bvo.setMasterBedTbl(bed);
			if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
				rateTypeId = Integer.parseInt(request.getParameter("treatmentId"));
				rate = new MasterRateTypeTbl();
				rate.setRateTypeId(rateTypeId);
			}
			bvo.setMasterRateTypeTbl(rate);
			bvo.setLineId(2);
			
			//Payer Getting
			EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(patientId,episodeId);	
			String payer	=	"";
			String cusAcGrp	=	"";
			String payerTarrif	=	"";
			MsCustomerSpTbl custObj = null;
			if(epPlan!=null){
				custObj		=	epPlan.getMsCustomerSpTbl();
				payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
				cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
				payerTarrif =	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
			}
			ArrayList list = new ArrayList();
			list	=	util.getPriceForService(cusAcGrp,"BEDC000001",payer,payerTarrif, "",rateTypeId,0.00,custObj);
			if(list!=null && list.size()>0){
				boolean updateFlag = util.update(bvo);
				if(updateFlag){
					request.setAttribute("status"," Bed Booked successfully");
					dao.updateBedStatus(currentBedId, "O");
					dao.updateEpisodePayerPlan(patientId,episodeId,rateTypeId,null);//updating ratetype in EpisodePayerPlanTbl
					dao.updateBedStatus(oldBedId, "A");
				}else{
					request.setAttribute("status","Bed Booking failed");
				}
			}else{
				request.setAttribute("status","Bed Price Not Defined ");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("scndryEmg");
	}
	public ActionForward getLabDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			String episodeId = request.getParameter("episodeId");
			JsonArray finArray 				= 	new JsonArray();
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			ArrayList<Object[]> resultList = (ArrayList)session.createQuery("select lr.masterTestTbl.testDesc,lr.masterTestParametersTbl.resultType,lr.manualResult,lr.prefixType from LabResultMcTbl lr where lr.episodeDetailsTbl.episodeId='"+episodeId+"' ").list();
			JsonObject row1 = null;
			if(resultList!=null && resultList.size()>0){
				Iterator resIt = resultList.iterator();
				while(resIt.hasNext()){
					Object[] result = (Object[])resIt.next();
					row1 = new JsonObject();
					if(result[0]!=null){
						row1.addProperty("testDesc",result[0].toString());
					}else{
						row1.addProperty("testDesc","");
					}
					if(result[1]!=null && result[2]!=null){
						if(result[1].toString().equalsIgnoreCase("Value") || result[1].toString().equalsIgnoreCase("Fixed")){
							row1.addProperty("result", result[2].toString());
						}else{
							row1.addProperty("result", "Template");
						}
					}else{
						row1.addProperty("result", "");
					}
					if(result[3]!=null){
						if(result[3].toString().equalsIgnoreCase("HA")){
							row1.addProperty("status","Higher");
						}else if(result[3].toString().equalsIgnoreCase("LA")){
							row1.addProperty("status","Lower");
						}else{
							row1.addProperty("status","Normal");
						}
					}else{
						row1.addProperty("status","Normal");
					}
					finArray.add(row1);
				}
			}
			
			ArrayList samplelist = (ArrayList)session.createQuery("select s.masterTestTbl.testDesc from LabSampleMcTbl s where s.episodeDetailsTbl.episodeId='"+episodeId+"' and  s.isAcknowledged=1 and s.sampleId not in (select r.labSampleMcTbl.sampleId from  LabResultMcTbl r where r.episodeDetailsTbl.episodeId='"+episodeId+"')").list();
			if(samplelist!=null && samplelist.size()>0){
				Iterator sampleIt = samplelist.iterator();
				while(sampleIt.hasNext()){
					String testDesc = (String)sampleIt.next();
					row1 = new JsonObject();
					row1.addProperty("testDesc", testDesc);
					row1.addProperty("result", "");
					row1.addProperty("status", "Acknowledged");
					finArray.add(row1);
				}
			}else{
				ArrayList samplelist1 = (ArrayList)session.createQuery("select s.masterTestTbl.testDesc from LabSampleMcTbl s where s.episodeDetailsTbl.episodeId='"+episodeId+"' and  s.isAcknowledged=0   and s.sampleId not in (select r.labSampleMcTbl.sampleId from  LabResultMcTbl r where r.episodeDetailsTbl.episodeId='"+episodeId+"')").list();
				Iterator sampleIt1 = samplelist1.iterator();
				while(sampleIt1.hasNext()){
					String testDesc = (String)sampleIt1.next();
					row1 = new JsonObject();
					row1.addProperty("testDesc", testDesc);
					row1.addProperty("result", "");
					row1.addProperty("status", "Sample Collected");
					finArray.add(row1);
				}
			}
			ArrayList<String> episodelist = (ArrayList<String>)session.createQuery(" select ed.serviceAlias from EpisodeServiceRenderedTbl ed where ed.episodeDetailsTbl.episodeId='"+episodeId+"' and  ed.masterMaterialGroupSpTbl.materialGroupSpId = '29' and ed.msMatServiceHeaderSpTbl.materialServiceSpId not in(select l.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId from LabSampleMcTbl l where l.episodeDetailsTbl.episodeId='"+episodeId+"')").list();
			if(episodelist!=null && episodelist.size()>0){
				Iterator episodeIt = episodelist.iterator();
				Object servAlias = null;
				while(episodeIt.hasNext()){
					servAlias = episodeIt.next();
					if(servAlias!=null){
						row1 = new JsonObject();
						row1.addProperty("testDesc", servAlias.toString());
						row1.addProperty("result", "");
						row1.addProperty("status", "Pending");
						finArray.add(row1);
					}
				}
			}
			session.getTransaction().commit();
			response.setContentType("text/html");
			response.getWriter().print("{\"lab\":"+finArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward getAllergies(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			String episodeId = request.getParameter("episodeId");
			JsonArray finArray 				= 	new JsonArray();
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			ArrayList allergyList = (ArrayList)session.createQuery("from AllergyDetailsTbl ad where ad.episodeDetailsTbl.episodeId='"+episodeId+"')").list();
			JsonObject row = null;
			Iterator it = allergyList.iterator();
			while(it.hasNext()){
				AllergyDetailsTbl allergy = (AllergyDetailsTbl)it.next();
				row = new JsonObject();
				if(allergy.getMasterAllergyCategoryTbl()!=null){
					row.addProperty("allergy",allergy.getMasterAllergyCategoryTbl().getAllergyCategoryDesc());
				}else{
					row.addProperty("allergy","");
				}
				if(allergy.getMasterAllergenTbl()!=null){
					row.addProperty("allergen",allergy.getMasterAllergenTbl().getAllergenDesc());
				}else{
					row.addProperty("allergen","");
				}
				if(allergy.getMasterAllergyReactionsTbl()!=null){
					row.addProperty("reaction",allergy.getMasterAllergyReactionsTbl().getReactionDesc());
				}else{
					row.addProperty("reaction","");
				}
				if(allergy.getStatus()!=null){
					row.addProperty("status",allergy.getStatus());
				}else{
					row.addProperty("status","");
				}
				finArray.add(row);
			}
			session.getTransaction().commit();
			response.setContentType("text/html");
			response.getWriter().print("{\"allergies\":"+finArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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

	public ActionForward getMedicationOrders(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			String episodeId = request.getParameter("episodeId");
			String status = "";
			JsonArray finArray = new JsonArray();
			ArrayList medicationList = dao.getMedicationOrder(episodeId);
			JsonObject row = null;
			if(medicationList!=null && medicationList.size()>0){
				Iterator it = medicationList.iterator();
				while(it.hasNext()){
					Object[] obj = (Object[])it.next();
					row = new JsonObject();
					if(obj.length>=1 && obj[0]!=null){
						row.addProperty("drugName",obj[0].toString());
					}else{
						row.addProperty("drugName","");
					}
					if(obj.length>=2 && obj[1]!=null){
						if(Integer.parseInt(obj[1].toString())==0){
							status = "Pending";
						}else{
							status = "Issued";
						}
					}else{
						status = "";
					}
					row.addProperty("status",status);
					finArray.add(row);
				}
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"medication\":"+finArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward getPendingServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			String episodeId = request.getParameter("episodeId");
			JsonArray finArray = new JsonArray();
			finArray = dao.getPendingServices(episodeId);
			response.setContentType("text/html");
			response.getWriter().print("{\"pendingServices\":"+finArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchBedView(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			String patId = "";
			int floorId = 0;
			SearchBedInputVO vo = new SearchBedInputVO();
			JsonArray array = new JsonArray();
			if(request.getParameter("floorId")!=null && !request.getParameter("floorId").equals("")){
				floorId = Integer.parseInt(request.getParameter("floorId"));
				vo.setFloorId(floorId);
			}else{
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patId =	request.getParameter("patientId");
					floorId = dao.getCurrentFloorIdByPatientId(patId);
					vo.setFloorId(floorId);
				}
			}
			if(vo.getFloorId()!=null && vo.getFloorId()>0){
				ArrayList list = dao.searchBedViewForEditBed(vo);
				Iterator it=list.iterator();
				JsonObject nurseObject 			= 	null;
				MasterNursingStationTbl nurse 	=  	null;
				JsonObject catObject 			= 	null;
				NursingCategoryAssgnTbl nur 	= 	null;
				JsonObject bedObject			= 	null;
				MasterBedTbl bed 				=   null;
				while(it.hasNext()){
					nurseObject	=	new JsonObject();
					nurse = (MasterNursingStationTbl)it.next();
					nurseObject.addProperty("nuractivityId", nurse.getNursingStationId());
					nurseObject.addProperty("nuractivityDesc",nurse.getNursingStationDesc());
					JsonArray cArray = new JsonArray();
					ArrayList catSet = nurse.getNurseCat();
					ArrayList catList = new ArrayList(catSet);
					Iterator catIt = catList.iterator();
					while(catIt.hasNext()){
						catObject = new JsonObject();
						nur = (NursingCategoryAssgnTbl)catIt.next();
						catObject.addProperty("catId", nur.getMasterRateTypeTbl().getRateTypeId());
						catObject.addProperty("catDesc", nur.getMasterRateTypeTbl().getRateTypeDesc());
						catObject.addProperty("floorDesc", nur.getMasterFloorTbl().getFloorDesc());
						cArray.add(catObject);
						JsonArray bedArray = new JsonArray();
						ArrayList bedSet = nur.getBed();
						ArrayList bedList = new ArrayList(bedSet);
						Iterator bedIt = bedList.iterator();
						while(bedIt.hasNext()){
							bedObject = new JsonObject();
							bed = (MasterBedTbl)bedIt.next();
							bedObject.addProperty("bedId",bed.getBedId());
							bedObject.addProperty("bedName",bed.getBedName());
							bedObject.addProperty("bedStatus",bed.getCurrentStatus());
							if(bed.getPat()!=null && bed.getPat().getFirstName()!=null && bed.getPat().getLastName()!=null){
								bedObject.addProperty("patName",bed.getPat().getFirstName()+" "+bed.getPat().getLastName()+"/");
							}else{
								bedObject.addProperty("patName","");
							}
							if(bed.getPat()!=null && bed.getPat().getPatientId()!=null){
								bedObject.addProperty("patId",bed.getPat().getPatientId()+"/");
							}else{
								bedObject.addProperty("patId","");
							}
							if(bed.getPat()!=null && bed.getPat().getMasterGenderTbl()!=null){
								bedObject.addProperty("gender",bed.getPat().getMasterGenderTbl().getGenderDesc());
							}else{
								bedObject.addProperty("gender","");
							}
							bedArray.add(bedObject);
						}
						catObject.add("bedArray", bedArray);
					}
					nurseObject.add("catArray", cArray);
					array.add(nurseObject);
				}
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
			
	}
	public ActionForward updateBedInEncounter(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String bookingId="";
			MasterBedTbl bed = null;
			MasterRateTypeTbl rate = null;
			BookBedTbl bookBed  = null;
			ArrayList oldBedBean = null;
			String patientId="";
			int rateTypeId = 0;
			String payer = "";
			String customerGrp = "";
			String payerTarrif="";
			SearchBedInputVO vo = new SearchBedInputVO();
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patientId = request.getParameter("patientID");
			}
			if(request.getParameter("payer")!=null && !request.getParameter("payer").equals("")){
				payer = request.getParameter("payer");
			}
			if(request.getParameter("payerTarrif")!=null && !request.getParameter("payerTarrif").equals("")){
				payerTarrif = request.getParameter("payerTarrif");
			}
			if(request.getParameter("customerGrp")!=null && !request.getParameter("customerGrp").equals("")){
				customerGrp = request.getParameter("customerGrp");
			}
			if(request.getParameter("bookingId")!=null && !request.getParameter("bookingId").equals("")){
				bookingId = request.getParameter("bookingId");
				vo.setBookingID(bookingId);
				oldBedBean = dao.getBookingIDDetails(vo);
			}else{
				bookBed = dao.getBookBedDetailsByPatientId(patientId);
			}
			if(oldBedBean!=null && oldBedBean.size()>0){
				for(int i=0; i<oldBedBean.size(); i++){
					bookBed = (BookBedTbl)oldBedBean.get(i);
				}
			}
			if(bookBed!=null){
				int oldBedId = bookBed.getMasterBedTbl().getBedId();
				int currentBedId = 0;
				if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
					currentBedId = Integer.parseInt(request.getParameter("bedID"));
					bed = new MasterBedTbl();
					bed.setBedId(currentBedId);
				}
				bookBed.setMasterBedTbl(bed);
				if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("")){
					bookBed.setCheckUnAvailability("1");
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						bookBed.setRemarks(request.getParameter("remarks"));
					}
					if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
						rate = new MasterRateTypeTbl();
						rateTypeId = Integer.parseInt(request.getParameter("rateTypeId"));
						rate.setRateTypeId(rateTypeId);
					}
				}else{
					bookBed.setCheckUnAvailability("0");
					if(request.getParameter("catID")!=null && !request.getParameter("catID").equals("")){
						rateTypeId = Integer.parseInt(request.getParameter("catID"));
						rate = new MasterRateTypeTbl();
						rate.setRateTypeId(rateTypeId);
					}
				}
				bookBed.setMasterRateTypeTbl(rate);
				bookBed.setLineId(2);
				MsCustomerSpTbl custObj = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", payer, 0,0);
				ArrayList priceList = util.getPriceForService(customerGrp, "BEDC000001", payer,payerTarrif,"", rateTypeId,0.00,custObj);
				if(priceList!=null && priceList.size()>0){
					boolean updateFlag = util.update(bookBed);
					if(updateFlag){
						request.setAttribute("status"," Bed Updated successfully");
						dao.updateBedStatus(currentBedId, "B");
						dao.updateBedStatus(oldBedId, "A");
					}else{
						request.setAttribute("status","Bed Booking failed");
					}
				}else{
					request.setAttribute("status","Bed Price Not Defined ");
				}
			}else{
				request.setAttribute("status","Bed is not Booked in this range for this Patient");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("editBed");
	}
/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return waiting bed details
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward bedGraphical(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SearchBedInputVO bean 		= 	(SearchBedInputVO)form;
			HttpSession session			=	request.getSession(false);
			session.setAttribute("savevo",bean);
			ArrayList list				=	dao.searchBed(bean);
			JsonArray array=new JsonArray();
			Iterator it = list.iterator();
			while(it.hasNext()){
				JsonObject nurseObject	=	new JsonObject();
				MasterNursingStationTbl nurse=(MasterNursingStationTbl)it.next();
				nurseObject.addProperty("nuractivityId", nurse.getNursingStationId());
				JsonArray cArray=new JsonArray();
				ArrayList catSet=nurse.getNurseCat();
				ArrayList catList=new ArrayList(catSet);
				Iterator catIt=catList.iterator();
				while(catIt.hasNext()){
					JsonObject catObject=new JsonObject();
					NursingCategoryAssgnTbl nur=(NursingCategoryAssgnTbl)catIt.next();
					catObject.addProperty("catId", nur.getMasterRateTypeTbl().getRateTypeId());
					catObject.addProperty("catDesc", nur.getMasterRateTypeTbl().getRateTypeDesc());
					catObject.addProperty("floorDesc", nur.getMasterFloorTbl().getFloorDesc());
					cArray.add(catObject);
					
					ArrayList bedSet = nur.getBed();
					ArrayList bedList=new ArrayList(bedSet);
					Iterator bedIt=bedList.iterator();
					JsonArray bedArray =new JsonArray();
					while(bedIt.hasNext()){
						JsonObject bedObject=new JsonObject();
						MasterBedTbl bed=(MasterBedTbl)bedIt.next();
						bedObject.addProperty("bedId",bed.getBedId());
						bedObject.addProperty("bedName",bed.getBedName());
						bedObject.addProperty("bedStatus",bed.getCurrentStatus());
						if(bed.getPat()!=null && bed.getPat().getFirstName()!=null){
							bedObject.addProperty("patName",bed.getPat().getFirstName()+"/");
						}else if(!bed.getCurrentStatus().equalsIgnoreCase("A")){
							bedObject.addProperty("patName","No Name");
						}else{
							bedObject.addProperty("patName","");
						}
						if(bed.getPat()!=null && bed.getPat().getPatientId()!=null){
							bedObject.addProperty("patId",bed.getPat().getPatientId());
						}else{
							bedObject.addProperty("patId","");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							bedObject.addProperty("episodeId",bed.getEpisode().getEpisodeId());
						}else{
							bedObject.addProperty("episodeId","");
						}
						if(bed.getPat()!=null && bed.getPat().getMasterGenderTbl()!=null){
							bedObject.addProperty("gender",bed.getPat().getMasterGenderTbl().getGenderDesc());
						}else{
							bedObject.addProperty("gender","");
						}
						
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean labFlag = dao.getLabDetails(bed.getEpisode().getEpisodeId());
							if(labFlag)
								bedObject.addProperty("lab","collected");
							else
								bedObject.addProperty("lab","pending");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean medicalDischargeFlag = dao.getMedicalDischargeDetails(bed.getEpisode().getEpisodeId());
							if(medicalDischargeFlag)
								bedObject.addProperty("medicalDischarge","active");
							else
								bedObject.addProperty("medicalDischarge","inActive");
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							ArrayList<AllergyDetailsTbl> allergiesList=util.tableDetails("AllergyDetailsTbl", "episodeDetailsTbl.episodeId", bed.getEpisode().getEpisodeId());
							if(allergiesList!=null && allergiesList.size()>0){
								bedObject.addProperty("allergies","open");
							}else{
								bedObject.addProperty("allergies","close");
							}
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean medicationFlag = dao.checkMedicationOrder(bed.getEpisode().getEpisodeId());
							if(medicationFlag){
								bedObject.addProperty("medication","yes");
							}else{
								bedObject.addProperty("medication","no");
							}
						}
						if(bed.getEpisode()!=null && bed.getEpisode().getEpisodeId()!=null){
							boolean pendingServFlag = dao.checkPendingServices(bed.getEpisode().getEpisodeId());
							if(pendingServFlag){
								bedObject.addProperty("pendingServices","notConfirmed");
							}else{
								bedObject.addProperty("pendingServices","confirmed");
							}
						}
						bedArray.add(bedObject);
					
					}
					catObject.add("bedArray", bedArray);
				}
				nurseObject.add("catArray", cArray);
				array.add(nurseObject);
			}
				String pid 					= 	bean.getPatientID();
				request.setAttribute("patientID",pid);
				request.setAttribute("list",array);
				request.setAttribute("searchBean",bean);
				if(list.size()==0){
					request.setAttribute("status","No records Found");
				}
				return mapping.findForward("bedView1");
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("bedView1");
		}
	}
}
