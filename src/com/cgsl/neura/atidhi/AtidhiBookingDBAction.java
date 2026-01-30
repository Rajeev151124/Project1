package com.cgsl.neura.atidhi;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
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

import com.cgsl.neura.bean.AtidhiBookRoomTbl;
import com.cgsl.neura.bean.AtidhiDetailsTbl;
import com.cgsl.neura.bean.AtidhiMultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.AtidhiMultiModeRefundDetailsTbl;
import com.cgsl.neura.bean.AtidhiPaymentDetailsTbl;
import com.cgsl.neura.bean.AtidhiRefundDetailsTbl;
import com.cgsl.neura.bean.AtidhiTransferRoomTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterBedManagementReasonTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author rajababu and sandy
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type","static-access"})
public class AtidhiBookingDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(AtidhiBookingDBAction.class);
	Utility	util					=	Utility.getInstance();
	AtidhiBookingDAO dao            =  new AtidhiBookingDAO();
	SimpleDateFormat sdf2			=	new SimpleDateFormat(util.getDateFormat());	
	SimpleDateFormat sdf		    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1			=	new SimpleDateFormat("dd/MM/yyyy");	
	SimpleDateFormat sdf3           =   new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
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
			String noOfDays = "";
			if(request.getParameter("noOfDays")!=null){
				noOfDays = request.getParameter("noOfDays");
			}
			String floorId = request.getParameter("floorId");
			String Id = request.getParameter("Id");
			ArrayList list				=	dao.searchBedView(floorId,Id);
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
						//bedObject.addProperty("bedCode", bed.getBedCode());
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
			request.setAttribute("noOfDays",noOfDays);
			request.setAttribute("floorId",floorId);
			request.setAttribute("buildingId",Id);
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
	 * @return message for book bed 
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward bookRoom(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName();
			int year = 	Calendar.getInstance().get(Calendar.YEAR);
			java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
			AtidhiBookRoomTbl room 		= 	new AtidhiBookRoomTbl();
			PatientDetailsTbl pat 		= 	null;
			EpisodeDetailsTbl episode = null;
			EmpDetailsTbl emp 			= 	null;
			MasterBedTbl mbt 			= 	null;
			MasterRateTypeTbl	mrt		=	null;
			String patId = "";
			String episodeId = "";
			String fromDate = "";
			String toDate = "";
			Integer rateType = 0;
			int bedId = 0;
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				bedId = Integer.parseInt(request.getParameter("bedID"));
				mbt = new MasterBedTbl();
				mbt.setBedId(bedId);
			}
			boolean bedFlag = dao.checkBedStatus(bedId);
			if(bedFlag){
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
					pat 	=	new PatientDetailsTbl();
					patId	=	request.getParameter("patientID");
					pat.setPatientId(patId);
				}
				room.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode = new EpisodeDetailsTbl();
					episodeId	=	request.getParameter("episodeId");
					episode.setEpisodeId(episodeId);
				}
				room.setEpisodeDetailsTbl(episode);
				
				
				if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
					fromDate = request.getParameter("fromDate");
					room.setDateFrom(sdf.parse(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
					toDate = request.getParameter("toDate");
					room.setDateTo(sdf.parse(request.getParameter("toDate")));
				}
				if(request.getParameter("noOfDays")!=null && !request.getParameter("noOfDays").equals("")){
					room.setNoOfDays(Integer.parseInt(request.getParameter("noOfDays")));
				}
				if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
				}
				room.setEmpDetailsTbl(emp);
				room.setMasterBedTbl(mbt);
				
				if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("")){
					room.setCheckUnAvailability("1");
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						room.setRemarks(request.getParameter("remarks"));
					}
					if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
						mrt = new MasterRateTypeTbl();
						rateType = Integer.parseInt(request.getParameter("rateTypeId"));
						mrt.setRateTypeId(rateType);
						room.setMasterRateTypeTbl(mrt);
					}
				}else{
					room.setCheckUnAvailability("0");
					mrt = new MasterRateTypeTbl();
					rateType = Integer.parseInt(request.getParameter("catID"));
					mrt.setRateTypeId(rateType);
					room.setMasterRateTypeTbl(mrt);
				}
				room.setLineId(1);
				room.setCancelledFlag((byte)0);
				room.setStatus("Open");
				room.setGeneratedBy(genBy);
				room.setGeneratedDate(genDate);
				room.setGeneratedTime(genDate);
				//Checking wheather the bed is booked for this encounter already or not
				boolean flag = dao.checkingPatientID(fromDate,toDate,patId,"AtidhiBookRoomTbl");
				if(flag){
					request.setAttribute("status","For this patient Room is already booked in this range");
				}else{	
					//checking servicePrice is defined or not
					ArrayList priceList = util.getRoomPriceForAtidhi(rateType, "ATI000001");
					if(priceList!=null && priceList.size()>0){
						String id = util.getCurrentRunningNumber(2421,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						boolean saveflag = false;
						if(id!=null && !id.equals("")){
							room.setBookingId(id);
							saveflag = util.save(room);
							if(saveflag){
								util.updateCurrentRunningNumber(2421,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				    			request.setAttribute("status","Room booked successfully with id:-"+id);
				    			request.setAttribute("bookingID",id);
				    			dao.updateBedStatus(bedId,"B"); 
				    			
							}else{
								request.setAttribute("status","Room booking failed");
				    		}
						}	
					}else{
						String rateTypeDesc = util.getDescFromId("rateTypeId", "rateTypeDesc", "MasterRateTypeTbl", rateType);
						request.setAttribute("status","Room Price is not defined for "+rateTypeDesc+" ");
					}
				}
			}else{
				request.setAttribute("status","Room is already booked by another person");
			}
		}catch(Exception e){
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */

	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String patientId                    =  "";
			String totalAmount                  =  "";
			String id	                        =	"";
			Long    tidNo		                =	0l;
			Integer payModeTblLength		    =	0;
			AtidhiDetailsTbl Atidhi				=	new AtidhiDetailsTbl() ;
			MasterPaymentModeTbl paym           =   new MasterPaymentModeTbl();
			AtidhiPaymentDetailsTbl pbean	    =   new AtidhiPaymentDetailsTbl();
			PatientDetailsTbl    patient        =   null;
			EpisodeDetailsTbl episode			=	null;
			AtidhiBookRoomTbl room           	=   null;
			HttpSession session					=	 request.getSession(false);
			UserProfilesTbl user			    =  (UserProfilesTbl)session.getAttribute("LoginDetails");
			ArrayList	dzList			=	new		ArrayList();
			ArrayList	payModeList		=	new		ArrayList();
		    int year = Calendar.getInstance().get(Calendar.YEAR);
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}	
			//MR/TR/CL No
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient   = new PatientDetailsTbl();
				patient.setPatientId(request.getParameter("patientId"));
				Atidhi.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode   = new EpisodeDetailsTbl();
				episode.setEpisodeId(request.getParameter("episodeId"));
				Atidhi.setEpisodeDetailsTbl(episode);
			}
			//Attendant Name
			if(request.getParameter("atname")!=null && !request.getParameter("atname").equals("")){
				Atidhi.setAttendName(request.getParameter("atname"));
			}
			//Roomno
			if(request.getParameter("room")!=null && !request.getParameter("room").equals("")){
				Atidhi.setRoomNo(request.getParameter("room"));
			}
			//No of days to stay
			if(request.getParameter("nods")!=null && !request.getParameter("nods").equals("")){
				Atidhi.setNoDaysStay(Integer.parseInt(request.getParameter("nods")));
			}
			//Advance to be paid
			if(request.getParameter("adv")!=null && !request.getParameter("adv").equals("")){
				Atidhi.setAdvanceToPaid(Double.parseDouble(request.getParameter("adv")));
			}
			//Total amt
			if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
				totalAmount = request.getParameter("amount").toString();
				Atidhi.setTotalAmt(Double.parseDouble(totalAmount));
			}
			//Advance paid
			if(request.getParameter("keyCharge")!=null && !request.getParameter("keyCharge").equals("")){
				Atidhi.setAdvancePaid(Double.parseDouble(request.getParameter("keyCharge")));
			}
			//Mode of Payment
			if(request.getParameter("mop")!=null && !request.getParameter("mop").equals("")){
				paym.setPaymentModeId(Integer.parseInt(request.getParameter("mop")));
				Atidhi.setMasterPaymentModeTbl(paym);
			}
			//bookingId
			if(request.getParameter("bookingId")!=null && !request.getParameter("bookingId").equals("")){
				room  = new AtidhiBookRoomTbl();
				room.setBookingId(request.getParameter("bookingId"));
				Atidhi.setAtidhiBookRoomTbl(room);
			}
			//room charge
			if(request.getParameter("roomCharge")!=null && !request.getParameter("roomCharge").equals("")){
				Atidhi.setRoomCharge(Double.parseDouble(request.getParameter("roomCharge")));
			}
			//Discount Amount
			if(request.getParameter("discountPercentage")!=null && !request.getParameter("discountPercentage").equals("")){
				Atidhi.setDiscount(Double.parseDouble(request.getParameter("discountPercentage")));
			}
			
			//Discount Percentage
			if(request.getParameter("discount")!=null && !request.getParameter("discount").equals("")){
				Atidhi.setDiscountInPercentage(Double.parseDouble(request.getParameter("discount")));
			}
			//Generated time
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			Atidhi.setGeneratedTime(resultdate);
			//Status
			Atidhi.setStatus("Open");
			Atidhi.setGeneratedBy(genBy);
			Atidhi.setGeneratedDate(new Date(System.currentTimeMillis()));
			//save the payment details tbl
		    pbean.setGeneratedDate(new Date(System.currentTimeMillis()));
		    pbean.setGeneratedTime(new Date(System.currentTimeMillis()));
			pbean.setGeneratedBy(genBy);
		    pbean.setTotalAmount(Double.parseDouble(totalAmount));	
			pbean.setPatientDetailsTbl(patient);
			pbean.setEpisodeDetailsTbl(episode);
		    if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
				payModeTblLength = Integer.parseInt(request.getParameter("paymentTblLength"));
		    }
			if(payModeTblLength >= 2){
					for(int i=2; i<=payModeTblLength;i++){
						PaymentInvoiceVO	paymentVO2	                    =	new PaymentInvoiceVO();
						AtidhiMultiModePaymentDetailsTbl multiModePay		=	new AtidhiMultiModePaymentDetailsTbl();
						MasterPaymentModeTbl		payMode			        =	new  MasterPaymentModeTbl();
						Double	amt			                                =	0.0;
						paymentVO2.setPatientId(patientId);
						paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
						paymentVO2.setGenerateDate(resultdate);
						paymentVO2.setPayingAmount(Double.parseDouble(totalAmount));
						paymentVO2.setDisAmount(0.0);//discount is zero in dz
						paymentVO2.setDisByService(0.0);
						paymentVO2.setUserName(genBy);
						paymentVO2.setIpNumber(util.getClientIpAddress(request));
						if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
							if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setRemarks(request.getParameter("remarks"+i));
							}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								tidNo		    =	Long.parseLong(request.getParameter("tid"+i));
						
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								multiModePay.setTidNo(tidNo);
								//added for remarks and chequeNeftRno
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
							}else{
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								//added for remarks and chequeNeftRno
								multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
												
							}
							multiModePay.setAmount(amt);
							multiModePay.setGeneratedBy(genBy);
							multiModePay.setGeneratedDate(resultdate);
							payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							multiModePay.setMasterPaymentModeTbl(payMode);
						}
						dzList.add(paymentVO2);
						payModeList.add(multiModePay);
					}
				}
				id = util.getCurrentRunningNumberAndUpdateWithYear(1023,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!=null && !id.equals("")){
					util.save(Atidhi);
					pbean.setReceiptId(id);
					pbean.setAtidhiDetailsTbl(Atidhi);
					util.save(pbean);
					if(payModeList.size()>0){
						AtidhiMultiModePaymentDetailsTbl	bean	=	new AtidhiMultiModePaymentDetailsTbl();
						Iterator payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							bean	=	(AtidhiMultiModePaymentDetailsTbl)payModeIt.next();
							bean.setAtidhiPaymentDetailsTbl(pbean);
							util.save(bean);
						}
					}
					String pdfId =  dao.getAtidhiPaymentBill(id,request);
					request.setAttribute("pdfId",pdfId);
					request.setAttribute("status","Successfully Saved");
				}else{
					 request.setAttribute("status","Transaction Failed");
				}
				//end by rajababu for payment details tbl
				response.getWriter();
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    return mapping.findForward("display");
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("display");
			} 
    	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String patientId                    =  "";
			String totalAmount                  =  "";
			String noOfDaysToStay               =  "";
			String id	                        =	"";
			Integer payModeTblLength		    =	0;
			AtidhiDetailsTbl Atidhi				=	null ;
			AtidhiPaymentDetailsTbl pbean	    =   new AtidhiPaymentDetailsTbl();
			PatientDetailsTbl    patient        =   null;
			EpisodeDetailsTbl episode			=	null;
			AtidhiBookRoomTbl room           	=   null;
			HttpSession session					=	 request.getSession(false);
			UserProfilesTbl user			    =  (UserProfilesTbl)session.getAttribute("LoginDetails");
			ArrayList	dzList			=	new		ArrayList();
			ArrayList	payModeList		=	new		ArrayList();
		    int year = Calendar.getInstance().get(Calendar.YEAR);
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}	
			//MR/TR/CL No
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient   = new PatientDetailsTbl();
				patient.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode   = new EpisodeDetailsTbl();
				episode.setEpisodeId(request.getParameter("episodeId"));
			}
			
			if(request.getParameter("atidhiDetailsId")!=null && !request.getParameter("atidhiDetailsId").equals("")){
				Atidhi = (AtidhiDetailsTbl)util.getObject("AtidhiDetailsTbl", "atidhiBookedId", request.getParameter("atidhiDetailsId"), 0, 0);
			}
			if(request.getParameter("amountToPay")!=null && !request.getParameter("amountToPay").equals("")){
				totalAmount = request.getParameter("amountToPay");
			}
			if(request.getParameter("noOfDaysToStay")!=null && !request.getParameter("noOfDaysToStay").equals("")){
				noOfDaysToStay = request.getParameter("noOfDaysToStay");
			}
			
			//Generated time
			java.util.Date resultdate 			=	new java.util.Date(System.currentTimeMillis());
			//save the payment details tbl
		    pbean.setGeneratedDate(new Date());
			pbean.setGeneratedBy(genBy);
			pbean.setGeneratedTime(resultdate);
		    pbean.setTotalAmount(Double.parseDouble(totalAmount));
		    pbean.setPatientDetailsTbl(patient);
		    pbean.setEpisodeDetailsTbl(episode);
		    pbean.setAtidhiDetailsTbl(Atidhi);
		    if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
				payModeTblLength = Integer.parseInt(request.getParameter("paymentTblLength"));
		    }
			if(payModeTblLength >= 2){
					for(int i=2; i<=payModeTblLength;i++){
						PaymentInvoiceVO	paymentVO2	                    =	new PaymentInvoiceVO();
						AtidhiMultiModePaymentDetailsTbl multiModePay		=	new AtidhiMultiModePaymentDetailsTbl();
						MasterPaymentModeTbl		payMode			        =	new  MasterPaymentModeTbl();
						Double	amt			                                =	0.0;
						paymentVO2.setPatientId(patientId);
						paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
						paymentVO2.setGenerateDate(resultdate);
						paymentVO2.setPayingAmount(Double.parseDouble(totalAmount));
						paymentVO2.setDisAmount(0.0);//discount is zero in dz
						paymentVO2.setDisByService(0.0);
						paymentVO2.setUserName(genBy);
						paymentVO2.setIpNumber(util.getClientIpAddress(request));
						if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
							if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setRemarks(request.getParameter("remarks"+i));
							}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								multiModePay.setTidNo(Long.parseLong(request.getParameter("tid"+i)));
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
							}else{
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
							}
							multiModePay.setAmount(amt);
							multiModePay.setGeneratedBy(genBy);
							multiModePay.setGeneratedDate(resultdate);
							payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							multiModePay.setMasterPaymentModeTbl(payMode);
						}
						dzList.add(paymentVO2);
						payModeList.add(multiModePay);
					}
				}
				id = util.getCurrentRunningNumberAndUpdateWithYear(1023,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!=null && !id.equals("")){
					pbean.setReceiptId(id);
					util.save(pbean);
					if(Atidhi!=null){
						Atidhi.setTotalAmt(Atidhi.getTotalAmt()+Double.parseDouble(totalAmount));
						Atidhi.setNoDaysStay(Atidhi.getNoDaysStay()+Integer.parseInt(noOfDaysToStay));
						Atidhi.setAdvanceToPaid(Atidhi.getAdvanceToPaid()+Double.parseDouble(totalAmount));
						room = Atidhi.getAtidhiBookRoomTbl();
						if(room!=null){
							room.setNoOfDays(room.getNoOfDays()+Integer.parseInt(noOfDaysToStay));
							Calendar cal =Calendar.getInstance();
							cal.setTime(room.getDateTo());
							cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(noOfDaysToStay));
							room.setDateTo(cal.getTime());
							util.update(room);
						}
						util.update(Atidhi);
					}
					if(payModeList.size()>0){
						AtidhiMultiModePaymentDetailsTbl	bean	=	new AtidhiMultiModePaymentDetailsTbl();
						Iterator payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							bean	=	(AtidhiMultiModePaymentDetailsTbl)payModeIt.next();
							bean.setAtidhiPaymentDetailsTbl(pbean);
							util.save(bean);
						}
					}
					String pdfId =  dao.getAtidhiPaymentBill(id,request);
					request.setAttribute("pdfId",pdfId);
					request.setAttribute("status","Updated Successfully");
				}else{
					 request.setAttribute("status","Transaction Failed");
				}
				response.getWriter();
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    return mapping.findForward("display");
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("display");
			} 
    	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward cancel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	     try{
	    	 String atidhiDetailsId = "";
	    	 String totalAmount = "";
	    	 String cancelledReason = "";
	    	 AtidhiBookRoomTbl bookRoom = null;
	    	 AtidhiRefundDetailsTbl refund = null;
	    	 int payModeTblLength = 0;
	    	 ArrayList dzList = new ArrayList();
	    	 ArrayList payModeList = new ArrayList();
	    	 HttpSession session = request.getSession(false);
	 		 UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
	 		 String genBy = user.getUserName()+"-";
	 		 if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	 		 }
	 		java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
	    	 if(request.getParameter("atidhiDetailsId")!=null &&  !request.getParameter("atidhiDetailsId").equals("")){
	    		 atidhiDetailsId  = request.getParameter("atidhiDetailsId");	 
	    	 }
	    	 if(request.getParameter("bookingId")!=null &&  !request.getParameter("bookingId").equals("")){	 
	    	 }
	    	 if(request.getParameter("cancelledReason")!=null &&  !request.getParameter("cancelledReason").equals("")){
	    		 cancelledReason  = request.getParameter("cancelledReason");	 
	    	 }
	    	 AtidhiDetailsTbl atidhiDetails = null;
	    	 AtidhiPaymentDetailsTbl payment = (AtidhiPaymentDetailsTbl)util.getObject("AtidhiPaymentDetailsTbl", "atidhiDetailsTbl.atidhiBookedId", atidhiDetailsId, 0, 0);
	    	 if(payment!=null){
    		 	atidhiDetails = payment.getAtidhiDetailsTbl();
	    		 if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength = Integer.parseInt(request.getParameter("paymentTblLength"));
			    }
    		 	if(request.getParameter("totalAmount")!=null && !request.getParameter("totalAmount").equals("")){
					totalAmount = request.getParameter("totalAmount");
			    }
				if(payModeTblLength >= 2 && !totalAmount.equals("")){
					for(int i=2; i<=payModeTblLength;i++){
						PaymentInvoiceVO	paymentVO2	                    =	new PaymentInvoiceVO();
						AtidhiMultiModeRefundDetailsTbl multiModePay		=	new AtidhiMultiModeRefundDetailsTbl();
						MasterPaymentModeTbl		payMode			        =	new  MasterPaymentModeTbl();
						Double	amt			                                =	0.0;
						paymentVO2.setPatientId(atidhiDetails.getPatientDetailsTbl().getPatientId());
						paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
						paymentVO2.setGenerateDate(genDate);
						paymentVO2.setPayingAmount(Double.parseDouble(totalAmount));
						paymentVO2.setDisAmount(0.0);//discount is zero in dz
						paymentVO2.setDisByService(0.0);
						paymentVO2.setUserName(genBy);
						paymentVO2.setIpNumber(util.getClientIpAddress(request));
						if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
							if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setRemarks(request.getParameter("remarks"+i));
							}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								multiModePay.setTidNo(Long.parseLong(request.getParameter("tid"+i)));
								//added for remarks and chequeNeftRno
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
							}else{
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								paymentVO2.setGlAccount(patPayGlAccCode);
								multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								multiModePay.setCardNo(request.getParameter("cardNumber"+i));
								multiModePay.setCardType(request.getParameter("cardType"+i));
								multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
								multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
								multiModePay.setRemarks(request.getParameter("remarks"+i));
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								multiModePay.setMasterBankTbl(bank1);
												
							}
							multiModePay.setAmount(amt);
							multiModePay.setGeneratedBy(genBy);
							multiModePay.setGeneratedDate(genDate);
							payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							multiModePay.setMasterPaymentModeTbl(payMode);
						}
						dzList.add(paymentVO2);
						payModeList.add(multiModePay);
					}
					if(payment.getReceiptId()!=null){
						refund = new AtidhiRefundDetailsTbl();
						refund.setAtidhiPaymentDetailsTbl(payment);
						refund.setAtidhiDetailsTbl(atidhiDetails);
						refund.setPatientDetailsTbl(atidhiDetails.getPatientDetailsTbl());
						refund.setEpisodeDetailsTbl(atidhiDetails.getEpisodeDetailsTbl());
						refund.setTotalRefundAmount(Double.parseDouble(totalAmount));
						refund.setGeneratedBy(genBy);
						refund.setGeneratedDate(genDate);
						refund.setGeneratedTime(genDate);
						util.save(refund);
						if(payModeList.size()>0){
							AtidhiMultiModeRefundDetailsTbl	bean	=	new AtidhiMultiModeRefundDetailsTbl();
							Iterator payModeIt	=	payModeList.iterator();
							while(payModeIt.hasNext()){
								bean	=	(AtidhiMultiModeRefundDetailsTbl)payModeIt.next();
								bean.setAtidhiRefundDetailsTbl(refund);
								util.save(bean);
							}
						}
					}
				}
	    		bookRoom = atidhiDetails.getAtidhiBookRoomTbl();
	    		 if(bookRoom!=null){
	    			 bookRoom.setCancelledFlag((byte)1);
	    			 bookRoom.setCancelledBy(genBy);
	    			 bookRoom.setCancelledReason(cancelledReason);
	    			 bookRoom.setCancelledTime(new Date(System.currentTimeMillis()));
	    			 bookRoom.setStatus("Cancelled");
	    		 }
	    		 atidhiDetails.setStatus("Cancelled");
	    		 dao.updateRoomStatus(bookRoom.getMasterBedTbl().getBedId(), "A"); 
	    		 util.update(bookRoom);
	    		 util.update(atidhiDetails);
	    		 request.setAttribute("status", "Room Cancelled Successfully.");
	    		 int pdfId = dao.printForAtidhiRefund(refund.getAtidhiRefundId(),request,request.getRealPath("/"));
	    		 request.setAttribute("pdfAtidhiReturnedId", pdfId);
	    	 }else{
	    		 request.setAttribute("status", "Room is not Booked");
	    	 }	
	    	 return mapping.findForward("success");	 
	    
         }catch(Exception e){
        	 e.printStackTrace();
        	 log.error(e);
        	 request.setAttribute("status", "Cancel failed");
        	 return mapping.findForward("failure");	
         }					
	}
	public ActionForward searchAtidhi(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		EntityWithPageCount ep	=	dao.searchAtidhi(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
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
			int k=1;
			if(list!=null && list.size()>0){
				for(Object[] ed : list) {
					Double totalAmount	=	0.0;
					JsonArray row 	= 	new JsonArray();
					//atidhi Id
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//bookingId
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// patientId
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//name
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//attendant Name
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//roomno
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//days
					if(ed[6]!=null && !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//room amount
					if(ed[7]!=null && !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
						totalAmount	=	Double.valueOf(ed[7].toString());
					}else{
						row.add(new JsonPrimitive(""));
					}
					//kye amount
					if(ed[8]!=null && !ed[8].equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
						totalAmount	+=Double.valueOf(ed[8].toString());
					}else{
						row.add(new JsonPrimitive(""));
					}
					//total amount
					if(totalAmount!=null && totalAmount>0){
						row.add(new JsonPrimitive(totalAmount.toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//room charge
					if(ed[10]!=null && !ed[10].equals("")){
						row.add(new JsonPrimitive(ed[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// generated date
					if(ed[11] != null && !ed[11].equals("")) {
						row.add(new JsonPrimitive(sdf.format((Date)ed[11])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					k++;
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
	 public ActionForward displayAtidhi(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				AtidhiDetailsTbl atidhibooked = null;
				if(request.getParameter("atidhiId")!=null && !request.getParameter("atidhiId").equals("")){
					atidhibooked		=	(AtidhiDetailsTbl) util.getObject("AtidhiDetailsTbl", "atidhiBookedId", request.getParameter("atidhiId"), 0, 0);
				}
				request.setAttribute("atidhiBean", atidhibooked);
			}catch(Exception e){
				log.error(e);
				return mapping.findForward("display");
			}
			return mapping.findForward("display");
	 }
	 public ActionForward checkOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				Double refundAmount = 0d;
				Double refundKeyCharge = 0d;
				AtidhiDetailsTbl atidhi = null;
				AtidhiBookRoomTbl bookRoom = null;
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}	
				Date genDate = new Date(System.currentTimeMillis());
				if(request.getParameter("refundAmount")!=null && !request.getParameter("refundAmount").equals("")){
					refundAmount = Double.parseDouble(request.getParameter("refundAmount"));
				}
				if(request.getParameter("refundKeyCharge")!=null && !request.getParameter("refundKeyCharge").equals("")){
					refundKeyCharge = Double.parseDouble(request.getParameter("refundKeyCharge").toString());
				}
				Double totalRefoundAmt = refundAmount+refundKeyCharge;
				if(request.getParameter("atidhiDetailsId")!=null && !request.getParameter("atidhiDetailsId").equals("")){
					atidhi = (AtidhiDetailsTbl)util.getObject("AtidhiDetailsTbl", "atidhiBookedId", request.getParameter("atidhiDetailsId"), 0, 0);
					if(atidhi!=null){
						bookRoom = atidhi.getAtidhiBookRoomTbl();
						if(bookRoom!=null){
							bookRoom.setStatus("Close");
							dao.updateRoomStatus(bookRoom.getMasterBedTbl().getBedId(), "M");
							util.update(bookRoom);
						}
						atidhi.setRefundAmount(refundAmount);
						atidhi.setRefundKeycharge(refundKeyCharge);
						atidhi.setStatus("Close");
						atidhi.setCheckOutBy(genBy);
						atidhi.setCheckOutDate(genDate);
						atidhi.setCheckOutTime(genDate);
						util.update(atidhi);
						//insert into RefundTbl
						if(totalRefoundAmt>0){
							AtidhiRefundDetailsTbl refund = new AtidhiRefundDetailsTbl();
							String receiptId = dao.getReceiptId(atidhi.getAtidhiBookedId());
							if(receiptId!=null && !receiptId.equals("")){
								AtidhiPaymentDetailsTbl payment = new AtidhiPaymentDetailsTbl();
								payment.setReceiptId(receiptId);
								refund.setAtidhiPaymentDetailsTbl(payment);
							}
							refund.setPatientDetailsTbl(atidhi.getPatientDetailsTbl());
							refund.setEpisodeDetailsTbl(atidhi.getEpisodeDetailsTbl());
							refund.setAtidhiDetailsTbl(atidhi);
							refund.setTotalRefundAmount(totalRefoundAmt);
							refund.setGeneratedBy(genBy);
							refund.setGeneratedDate(genDate);
							refund.setGeneratedTime(genDate);
							boolean refundFlag = util.save(refund);
							if(refundFlag){
								AtidhiMultiModeRefundDetailsTbl multiModeRefund = new AtidhiMultiModeRefundDetailsTbl();
								multiModeRefund.setAmount(totalRefoundAmt);
								multiModeRefund.setGeneratedBy(genBy);
								multiModeRefund.setGeneratedDate(genDate);
								MasterPaymentModeTbl payMode = new MasterPaymentModeTbl();
								payMode.setPaymentModeId(1001);//Cash
								multiModeRefund.setMasterPaymentModeTbl(payMode);
								multiModeRefund.setAtidhiRefundDetailsTbl(refund);
								util.save(multiModeRefund);
								int pdfId = dao.printForAtidhiRefund(refund.getAtidhiRefundId(),request,request.getRealPath("/"));
					    		request.setAttribute("pdfAtidhiReturnedId", pdfId);
							}
						}
					}
					request.setAttribute("status", "Room check out successfully");
				}
				
			}catch(Exception e){
				log.error(e);
				return mapping.findForward("success");
			}
			return mapping.findForward("display");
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
	public ActionForward getRoomChargeByRateTypeId(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String bedValue = "0,0";
			String serPrice = "";
			ArrayList alist	= null;
			if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
				alist	=	dao.getRoomChargeByRateTypeId("Z010", "ATI000001","0110000006", "", "",Integer.parseInt(request.getParameter("rateTypeId")),0.0,null);
				if(alist!=null && alist.size()>0){
					Iterator ita			=	alist.iterator();
					while (ita.hasNext()) {
						MsServicePackRateTbl con = 	(MsServicePackRateTbl)ita.next();
						String serPackId	=	con.getServicePackRateId().toString();
						Long grpId		=	null;
						String grpDesc		=	"";
						String deptId		=	"";
						String deptDesc		=	"";
						String matSerDesc	=	"";
						String uomDesc		=	"";
						String empId		=	"";
						String cusCode		=	"";
						String matId		=	"";
						String serCode		=	"";
						//Bed Components
						String roomCharge				=	"";
						String nursingCare				=	"";
						String medicalSupportFacility	=	"";
						String addnlNursingCare			=	"";
						String addnlMedicalSupportFacility=	"";
						String luxuryTaxAmt		=	"";
						if(con.getMsMatServiceHeaderSpTbl()!=null){
							matId			=	con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							if(con.getServiceCode()!=null ){
								serCode	=	con.getServiceCode();
							}
							matSerDesc		=	con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
							if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null){
								grpId		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
								grpDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
							}
							if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
								deptId		=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString();
								deptDesc	=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc();
							}
							if(con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl()!=null){
								uomDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc();
							}
							if(con.getEmpDetailsTbl()!=null){
								empId		=	con.getEmpDetailsTbl().getEmployeeId().toString();
							}
							if(con.getMsCustomerSpTbl()!=null){
								cusCode		=	con.getMsCustomerSpTbl().getCustomerSpCode();
							}
							if(con.getRoomCharges()!=null){
								roomCharge=con.getRoomCharges().toString();
							}
							if(con.getNursingCare()!=null){
								nursingCare=con.getNursingCare().toString();
							}
							if(con.getMedicalSupportFacility()!=null){
								medicalSupportFacility=con.getMedicalSupportFacility().toString();
							}
							if(con.getAddnlNursingCare()!=null){
								addnlNursingCare=con.getAddnlNursingCare().toString();
							}
							if(con.getAddnlMedicalSupportFacility()!=null){
								addnlMedicalSupportFacility=con.getAddnlMedicalSupportFacility().toString();
							}
							if(con.getLuxuryTaxAmount()!=null){
								luxuryTaxAmt=con.getLuxuryTaxAmount().toString();
							}
						}
						if(serPrice.equals("")) {	
							serPrice	=	grpId
											+ "#" + grpDesc 
											+ "#" + deptId 
											+ "#" + deptDesc
									 		+ "#" + matId
									 		+ "#" + matSerDesc
									 		+ "#" + uomDesc
									 		+ "#" + con.getCharge()
											+ "#" + empId
											+ "#" + cusCode
											+ "#" + serCode
											+ "#" + serPackId
											+ "#" + roomCharge
											+ "#" +nursingCare
											+ "#" + medicalSupportFacility
											+ "#" + addnlNursingCare
											+ "#" + addnlMedicalSupportFacility
											+ "#" + luxuryTaxAmt;
						} else {
							serPrice	=	serPrice+"@"+	grpId
											+ "#" + grpDesc 
											+ "#" + deptId 
											+ "#" + deptDesc
									 		+ "#" + matId
									 		+ "#" + matSerDesc
									 		+ "#" + uomDesc
									 		+ "#" + con.getCharge()
									 		+ "#" + empId
											+ "#" + cusCode
											+ "#" + serCode
											+ "#" + serPackId
											+ "#" + roomCharge
											+ "#" +nursingCare
											+ "#" + medicalSupportFacility
											+ "#" + addnlNursingCare
											+ "#" + addnlMedicalSupportFacility
											+ "#" + luxuryTaxAmt;
						}
					}//while
				}// if(alist)
				if(!serPrice.equals("")){
					bedValue=request.getParameter("rateTypeId")+","+serPrice;
				}else{
					bedValue=request.getParameter("rateTypeId")+","+"0";
				}
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(bedValue);
			if(!response.isCommitted()) {
				return mapping.findForward("transfer");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("transfer");
		}
	}
	 public ActionForward transferRoom(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String patientId = "";
			String atidhiDetailsId = "";
			String bookingId = "";
			String reasonForTransfer = "";
			String catId = "";
			String totalAmount = "";
			String previousRoomCharge = "";
			String currentRoomCharge = "";
			int payModeTblLength = 0;
			int oldBedId = 0;
			int currentBedId = 0;
			AtidhiDetailsTbl atidhi = null;
			AtidhiBookRoomTbl bookRoom = null;
			MasterBedTbl bed = null;
			MasterRateTypeTbl rateType = null;
			MasterBedManagementReasonTbl reason = null;
			AtidhiPaymentDetailsTbl pbean   = new AtidhiPaymentDetailsTbl();
			AtidhiRefundDetailsTbl refund = new AtidhiRefundDetailsTbl();
			AtidhiTransferRoomTbl transfer = new AtidhiTransferRoomTbl();
			ArrayList dzList = new ArrayList();
			ArrayList payModeList = new ArrayList();
			
			HttpSession session = request.getSession(false);
			int year = Calendar.getInstance().get(Calendar.YEAR);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}	
			java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			}
			if(request.getParameter("atidhiDetailsId")!=null && !request.getParameter("atidhiDetailsId").equals("")){
				atidhiDetailsId = request.getParameter("atidhiDetailsId");
				atidhi = new AtidhiDetailsTbl();
				atidhi.setAtidhiBookedId(Integer.parseInt(atidhiDetailsId));
			}
			if(request.getParameter("bookingId")!=null && !request.getParameter("bookingId").equals("")){
				bookingId = request.getParameter("bookingId");
				bookRoom = (AtidhiBookRoomTbl)util.getObject("AtidhiBookRoomTbl", "bookingId", bookingId, 0, 0);
			}
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				currentBedId = Integer.parseInt(request.getParameter("bedID"));
				bed = new MasterBedTbl();
				bed.setBedId(currentBedId);
			}
			if(request.getParameter("catID")!=null && !request.getParameter("catID").equals("")){
				catId = request.getParameter("catID");
				rateType = new MasterRateTypeTbl();
				rateType.setRateTypeId(Integer.parseInt(catId));
			}
			if(request.getParameter("reasonForTransfer")!=null && !request.getParameter("reasonForTransfer").equals("")){
				reasonForTransfer = request.getParameter("reasonForTransfer");
				reason = new MasterBedManagementReasonTbl();
				reason.setReasonId(Integer.parseInt(reasonForTransfer));
			}
			if(request.getParameter("roomCharge")!=null && !request.getParameter("roomCharge").equals("")){
				previousRoomCharge = request.getParameter("roomCharge");
			}
			if(request.getParameter("currentRoomCharge")!=null && !request.getParameter("currentRoomCharge").equals("")){
				currentRoomCharge = request.getParameter("currentRoomCharge");
			}
			if(bookRoom!=null){
				oldBedId = bookRoom.getMasterBedTbl().getBedId();
				//Inserting into AtidhiTransferRoomTbl
				transfer.setAtidhiBookRoomTbl(bookRoom);
				transfer.setDateFrom(bookRoom.getDateFrom());
				transfer.setDateTo(genDate);
				transfer.setPatientDetailsTbl(bookRoom.getPatientDetailsTbl());
				transfer.setEpisodeDetailsTbl(bookRoom.getEpisodeDetailsTbl());
				transfer.setMasterBedTbl(bookRoom.getMasterBedTbl());
				transfer.setMasterRateTypeTbl(bookRoom.getMasterRateTypeTbl());
				transfer.setMasterBedManagementReasonTbl(reason);
				transfer.setGeneratedBy(genBy);
				transfer.setGeneratedDate(genDate);
				transfer.setGeneratedTime(genDate);
				transfer.setCurrentRoomCharge(Double.parseDouble(currentRoomCharge));
				transfer.setPreviousRoomCharge(Double.parseDouble(previousRoomCharge));
				boolean transferFlag = util.save(transfer);
				if(transferFlag){
					bookRoom.setMasterBedTbl(bed);
					bookRoom.setMasterRateTypeTbl(rateType);
					bookRoom.setLineId(bookRoom.getLineId()+1);
					boolean updateFlag = util.update(bookRoom);
					if(updateFlag){
						dao.updateBedStatus(oldBedId, "M");
						dao.updateBedStatus(currentBedId, "B");
						if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
							payModeTblLength = Integer.parseInt(request.getParameter("paymentTblLength"));
					    }
						if(request.getParameter("totalAmount")!=null && !request.getParameter("totalAmount").equals("")){
							totalAmount = request.getParameter("totalAmount");
					    }
						//start ramu.s
						String bedName	=	(String)util.getSingleColumnFromTblWithTwoConditions("bedName", "MasterBedTbl", "bedId", bed.getBedId().toString(), "", "");
						String AdvPaidAmt	=	(String)util.getSingleColumnFromTblWithTwoConditions("advanceToPaid", "AtidhiDetailsTbl", "atidhiBookedId", atidhi.getAtidhiBookedId().toString(), "", "");
						//in athidiDetails tbl we are updating bedname,currentRoom cgarges and adv amt paid
						Double AdvTotalAmt	=	Double.valueOf(AdvPaidAmt)+Double.valueOf(totalAmount);
						dao.updateAtidhiDetails(atidhi.getAtidhiBookedId(),bedName,currentRoomCharge,AdvTotalAmt);
						//end ramu.s
						if(payModeTblLength >= 2 && Double.parseDouble(totalAmount)>0){
							for(int i=2; i<=payModeTblLength;i++){
								PaymentInvoiceVO	paymentVO2	                    =	new PaymentInvoiceVO();
								AtidhiMultiModePaymentDetailsTbl multiModePay		=	new AtidhiMultiModePaymentDetailsTbl();
								MasterPaymentModeTbl		payMode			        =	new  MasterPaymentModeTbl();
								Double	amt			                                =	0.0;
								paymentVO2.setPatientId(patientId);
								paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO2.setGenerateDate(genDate);
								paymentVO2.setPayingAmount(Double.parseDouble(totalAmount));
								paymentVO2.setDisAmount(0.0);//discount is zero in dz
								paymentVO2.setDisByService(0.0);
								paymentVO2.setUserName(genBy);
								paymentVO2.setIpNumber(util.getClientIpAddress(request));
								if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
									if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setRemarks(request.getParameter("remarks"+i));
									}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setCardHolderName(request.getParameter("holderName"+i));
										multiModePay.setCardNo(request.getParameter("cardNumber"+i));
										multiModePay.setCardType(request.getParameter("cardType"+i));
										multiModePay.setBatchNo(request.getParameter("batchNo"+i));
										multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
										multiModePay.setTidNo(Long.parseLong(request.getParameter("tid"+i)));
										//added for remarks and chequeNeftRno
										multiModePay.setRemarks(request.getParameter("remarks"+i));
										MasterBankTbl bank1	= new MasterBankTbl();
										bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
										multiModePay.setMasterBankTbl(bank1);
									}else{
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setCardHolderName(request.getParameter("holderName"+i));
										multiModePay.setCardNo(request.getParameter("cardNumber"+i));
										multiModePay.setCardType(request.getParameter("cardType"+i));
										multiModePay.setBatchNo(request.getParameter("batchNo"+i));
										multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
										multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
										multiModePay.setRemarks(request.getParameter("remarks"+i));
										MasterBankTbl bank1	= new MasterBankTbl();
										bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
										multiModePay.setMasterBankTbl(bank1);
														
									}
									multiModePay.setAmount(amt);
									multiModePay.setGeneratedBy(genBy);
									multiModePay.setGeneratedDate(genDate);
									payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
									multiModePay.setMasterPaymentModeTbl(payMode);
								}
								dzList.add(paymentVO2);
								payModeList.add(multiModePay);
							}
							String id = util.getCurrentRunningNumberAndUpdateWithYear(1023,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							if(id!=null && !id.equals("")){
								pbean.setReceiptId(id);
								pbean.setGeneratedDate(genDate);
							    pbean.setGeneratedTime(genDate);
								pbean.setGeneratedBy(genBy);
							    pbean.setTotalAmount(Double.parseDouble(totalAmount));	
								pbean.setPatientDetailsTbl(bookRoom.getPatientDetailsTbl());
								pbean.setEpisodeDetailsTbl(bookRoom.getEpisodeDetailsTbl());
								pbean.setAtidhiDetailsTbl(atidhi);
								util.save(pbean);
								if(payModeList.size()>0){
									AtidhiMultiModePaymentDetailsTbl	bean	=	new AtidhiMultiModePaymentDetailsTbl();
									Iterator payModeIt	=	payModeList.iterator();
									while(payModeIt.hasNext()){
										bean	=	(AtidhiMultiModePaymentDetailsTbl)payModeIt.next();
										bean.setAtidhiPaymentDetailsTbl(pbean);
										util.save(bean);
									}
								}
								String pdfId =  dao.getAtidhiPaymentBill(id,request);
								request.setAttribute("pdfId",pdfId);
								request.setAttribute("status","Transfered Successfully");
							}else{
								 request.setAttribute("status","Transfered Failed");
							}
						}else if(payModeTblLength >= 2 && Double.parseDouble(totalAmount)<0){
							//Saving Refund Amount
							Double totalAmount1 = Math.abs(Double.parseDouble(totalAmount));//Converting negative to positive
							for(int i=2; i<=payModeTblLength;i++){
								PaymentInvoiceVO	paymentVO2	                    =	new PaymentInvoiceVO();
								AtidhiMultiModeRefundDetailsTbl multiModePay		=	new AtidhiMultiModeRefundDetailsTbl();
								MasterPaymentModeTbl		payMode			        =	new  MasterPaymentModeTbl();
								Double	amt			                                =	0.0;
								paymentVO2.setPatientId(patientId);
								paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO2.setGenerateDate(genDate);
								paymentVO2.setPayingAmount(totalAmount1);
								paymentVO2.setDisAmount(0.0);//discount is zero in dz
								paymentVO2.setDisByService(0.0);
								paymentVO2.setUserName(genBy);
								paymentVO2.setIpNumber(util.getClientIpAddress(request));
								if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
									if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setRemarks(request.getParameter("remarks"+i));
									}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setCardHolderName(request.getParameter("holderName"+i));
										multiModePay.setCardNo(request.getParameter("cardNumber"+i));
										multiModePay.setCardType(request.getParameter("cardType"+i));
										multiModePay.setBatchNo(request.getParameter("batchNo"+i));
										multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
										multiModePay.setTidNo(Long.parseLong(request.getParameter("tid"+i)));
										//added for remarks and chequeNeftRno
										multiModePay.setRemarks(request.getParameter("remarks"+i));
										MasterBankTbl bank1	= new MasterBankTbl();
										bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
										multiModePay.setMasterBankTbl(bank1);
									}else{
										int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
										amt				=	Double.parseDouble(request.getParameter("amt"+i));
										paymentVO2.setAmountByPayMode(amt);
										paymentVO2.setGlAccount(patPayGlAccCode);
										multiModePay.setCardHolderName(request.getParameter("holderName"+i));
										multiModePay.setCardNo(request.getParameter("cardNumber"+i));
										multiModePay.setCardType(request.getParameter("cardType"+i));
										multiModePay.setBatchNo(request.getParameter("batchNo"+i));
										multiModePay.setApprovalNo(request.getParameter("approvalNo"+i));
										multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
										multiModePay.setRemarks(request.getParameter("remarks"+i));
										MasterBankTbl bank1	= new MasterBankTbl();
										bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
										multiModePay.setMasterBankTbl(bank1);
														
									}
									multiModePay.setAmount(amt);
									multiModePay.setGeneratedBy(genBy);
									multiModePay.setGeneratedDate(genDate);
									payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
									multiModePay.setMasterPaymentModeTbl(payMode);
								}
								dzList.add(paymentVO2);
								payModeList.add(multiModePay);
							}
							String receiptId = dao.getReceiptId(atidhi.getAtidhiBookedId());
							if(receiptId!=null && !receiptId.equals("")){
								AtidhiPaymentDetailsTbl payment = new AtidhiPaymentDetailsTbl();
								payment.setReceiptId(receiptId);
								refund.setAtidhiPaymentDetailsTbl(payment);
							}
							refund.setPatientDetailsTbl(bookRoom.getPatientDetailsTbl());
							refund.setEpisodeDetailsTbl(bookRoom.getEpisodeDetailsTbl());
							refund.setAtidhiDetailsTbl(atidhi);
							refund.setTotalRefundAmount(totalAmount1);
							refund.setGeneratedBy(genBy);
							refund.setGeneratedDate(genDate);
							refund.setGeneratedTime(genDate);
							boolean refundFlag = util.save(refund);
							if(refundFlag){
								if(payModeList.size()>0){
									AtidhiMultiModeRefundDetailsTbl	bean	=	new AtidhiMultiModeRefundDetailsTbl();
									Iterator payModeIt	=	payModeList.iterator();
									while(payModeIt.hasNext()){
										bean	=	(AtidhiMultiModeRefundDetailsTbl)payModeIt.next();
										bean.setAtidhiRefundDetailsTbl(refund);
										util.save(bean);
									}
								}
								request.setAttribute("status","Transfered Successfully");
								request.setAttribute("AtidhiRefundID",refund.getAtidhiRefundId());
								int pdfId = dao.printForAtidhiRefund(refund.getAtidhiRefundId(),request,request.getRealPath("/"));
								request.setAttribute("pdfAtidhiReturnedId", pdfId);
							}else{
								 request.setAttribute("status","Transfered Failed");
							}
							//end by rajababu for Saving Refund Amount
						}else{
							request.setAttribute("status","Transfered Successfully");
						}
					}
				}
			}
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("transfer");
		}
		return mapping.findForward("transfer");
	}
	//added by varshini
	 public ActionForward searchPreBookingCanceledBed(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat dateAndTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			Collection<AtidhiBookRoomTbl> list	=	new ArrayList<AtidhiBookRoomTbl>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchPreBookingBedsForCancel(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
					for(AtidhiBookRoomTbl bookBed : list) {
						JsonArray row 	= 	new JsonArray();
						//Booking ID
						row.add(new JsonPrimitive(bookBed.getBookingId()));
						if(bookBed.getPatientDetailsTbl()!=null){
							//Patient Id
							row.add(new JsonPrimitive(bookBed.getPatientDetailsTbl().getPatientId()));
							//Patient Name
							row.add(new JsonPrimitive(util.getPatientFullName(bookBed.getPatientDetailsTbl())));
							//Age
							if(bookBed.getPatientDetailsTbl().getDob()!=null){
								String[] splited = util.convertDatetoAge(sdf1.format(sdf.parse(bookBed.getPatientDetailsTbl().getDob().toString()))).split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									row.add(new JsonPrimitive(splited[0]+" "+splited[1]));
								}else {
									row.add(new JsonPrimitive("0 yrs"));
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
						//Bed Booking Date
						row.add(new JsonPrimitive(dateAndTime.format(bookBed.getGeneratedTime())));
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
						//Floor
						if(bookBed.getMasterBedTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
							row.add(new JsonPrimitive(bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()+"/"+bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(bookBed.getEpisodeDetailsTbl()!=null){
							row.add(new JsonPrimitive(bookBed.getEpisodeDetailsTbl().getEpisodeId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//Cancel Button
						row.add(new JsonPrimitive(""));
						//BedId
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
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	 public ActionForward cancelPreBookingBed(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
	    	try{
	    		HttpSession session			=	request.getSession(false);
	    		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	    		String genBy				=	user.getUserName()+"-";
	    		if(user.getEmpDetailsTbl()!=null){
	    			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	    		}
	    		java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
	    		MasterBedTbl bed = null;
	    		String bookingId = "";
	    		String message = "";
	    		bookingId = request.getParameter("bookingId");
	    		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
	    		}
	    		String remarks = request.getParameter("reasonForCancellation");
	    		AtidhiBookRoomTbl bookBed = (AtidhiBookRoomTbl)util.getObjectWithTwoConditions("AtidhiBookRoomTbl", "bookingId", bookingId, "", "");
	    		if(bookBed!=null){
	    			if(bookBed.getMasterBedTbl()!=null){
	    				bed = bookBed.getMasterBedTbl();
	    			}
	    			bookBed.setCancelledFlag((byte)1);
	    			bookBed.setRemarks(remarks);
	    			bookBed.setCancelledBy(genBy);
	    			bookBed.setCancelledTime(resultdate);
	    			bookBed.setStatus("Cancelled");
	    			util.update(bookBed);
	    			if(bed!=null){
		    			bed.setCurrentStatus("A");
		    			util.update(bed);
		    		}
		    		message = "Bed Cancelled Successfully";
		    		request.setAttribute("status",message);
	    		}
	    	}catch(Exception e){
	    		util.printStackTraceMessage(e);
	    		log.error(e);
	    	}
			return mapping.findForward("success");
		} 
	 	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			return mapping.findForward("success");
		}
}
