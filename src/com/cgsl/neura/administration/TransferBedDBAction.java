package com.cgsl.neura.administration;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedManagementReasonTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.bean.TransferBedTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes"})
public class TransferBedDBAction extends DispatchAction{
	org.apache.log4j.Logger log	= Logger.getLogger(TransferBedDBAction.class);
	Utility util = 	Utility.getInstance();
	UtilityDAO utilDao = UtilityDAO.getInstance();
	TransferBedDAO dao = new TransferBedDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list of booked beds
	 * @throws IOException
	 * @throws ServletException
	 */
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SearchBedInputVO vo = (SearchBedInputVO)form;
			ArrayList list  = 	dao.search(vo);
			if(list!=null && list.size()>0 ){
				request.setAttribute("TransferBedList",list);
				request.setAttribute("TransferBedFormBean", vo);
			}else{
				request.setAttribute("status","No records Found");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns list of booked bed and searched input vo
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward transferRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			SearchBedInputVO vo = (SearchBedInputVO)form;
			ArrayList tlist = dao.search(vo);
			String s[] = request.getParameter("selectedBookingID").split(";");
			vo.setSelectedBookingID(s[0]);
			vo.setLineID(Integer.parseInt(s[1]));
			ArrayList list = dao.getBookingIDDetails(vo);
			BookBedTbl bvo = null;
			for(int i=0;i<list.size();i++){
				bvo = (BookBedTbl)list.get(i);
				request.setAttribute("BookBedInputVO", bvo);
				request.setAttribute("TransferBedFormBean", vo);
				request.setAttribute("TransferBedList",tlist);
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns message of bed transfer
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward transferbed(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		Session hibernateSession = null;
		try{
			// INSERTING INTO tbl_transfer_bed
			int bedId = 0;
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Date resultdate 	=	new Date(System.currentTimeMillis());
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			SearchBedInputVO vo = new SearchBedInputVO();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			if(request.getParameter("bookingId")!=null && !request.getParameter("bookingId").equals("")){
				vo.setSelectedBookingID(request.getParameter("bookingId"));
			}
			if(request.getParameter("lineId")!=null && !request.getParameter("lineId").equals("")){
				vo.setLineID(Integer.parseInt(request.getParameter("lineId")));
			}
			if(request.getParameter("reasonId")!=null && !request.getParameter("reasonId").equals("")){
				vo.setReasonID(Integer.parseInt(request.getParameter("reasonId")));
			}
			TransferBedDAO tdao	= new TransferBedDAO();
			BookBedDAO bdao	= new BookBedDAO();				
			TransferBedTbl tvo	= new TransferBedTbl();
			MasterBedTbl bed = null;
			MasterRateTypeTbl rate = null;
			MasterBedManagementReasonTbl reason	=	null;
			MasterDepartmentTbl dept = null;
			MasterMaterialGroupSpTbl mmgrp = null;
			String patientId="";
			String episodeId="";
			String patId="";
			String epiId="";
			String rateTypeCode = "";
			String oldRateTypeCode = "";
			String oldBedStatus = "";
			int previousRateTypeId = 0;
			if(request.getParameter("bedID")!=null && !request.getParameter("bedID").equals("")){
				bed = new MasterBedTbl();
				bedId = Integer.parseInt(request.getParameter("bedID"));
				bed.setBedId(bedId);
			}
			if(request.getParameter("catCode")!=null && !request.getParameter("catCode").equals("")){
				rateTypeCode = request.getParameter("catCode");
			}
			BookBedTbl bb=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "bookingId", vo.getSelectedBookingID(), "lineId", request.getParameter("lineId"));
			if(bb!=null && bb.getPatientDetailsTbl()!=null &&bb.getPatientDetailsTbl().getPatientId()!=null) {
			          patId=bb.getPatientDetailsTbl().getPatientId();
			}
			if(bb!=null && bb.getEpisodeDetailsTbl()!=null &&bb.getEpisodeDetailsTbl().getEpisodeId()!=null) {
				epiId=bb.getEpisodeDetailsTbl().getEpisodeId();
		    }
			
			String donotAssignBed = util.getSingleColumnFromTblWithTwoConditions("donotAssignBed", "SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId", epiId, "patientDetailsTbl.patientId",patId);
			if(!donotAssignBed.equals("1")){
			boolean bedFlag = dao.checkBedStatus(bedId);
			if(bedFlag){
				ArrayList blist 			= 	tdao.getBookingIDDetails(vo);
				BookBedTbl bvo 				= 	null;
				for(int i=0;i<blist.size();i++){
					bvo 					= 	(BookBedTbl)blist.get(i);
				}
				/*oldBedStatus = bvo.getMasterBedTbl().getCurrentStatus();
				MasterBedTbl	bedBean	=	(MasterBedTbl)util.getObject("MasterBedTbl", "bedId", "", bedId, 0);
				if(bedBean!=null){
					bedBean.setCurrentStatus(oldBedStatus);
					util.update(bedBean);
				}*/
				
					tvo.setBookBedTbl(bvo);						
					tvo.setPatientDetailsTbl(bvo.getPatientDetailsTbl());
					tvo.setEpisodeDetailsTbl(bvo.getEpisodeDetailsTbl());
					tvo.setDateFrom(bvo.getDateFrom());
					tvo.setDateTo(resultdate);
					tvo.setMasterBedTbl(bvo.getMasterBedTbl());
					tvo.setEmpDetailsTbl(bvo.getEmpDetailsTbl());
					tvo.setGeneratedBy(genBy);
					tvo.setGeneratedDate(resultdate);
					tvo.setGeneratedTime(resultdate);
					reason	=	new MasterBedManagementReasonTbl();
					reason.setReasonId(vo.getReasonID());
					oldBedStatus = bvo.getMasterBedTbl().getCurrentStatus();
					int oldBedId = bvo.getMasterBedTbl().getBedId();
					previousRateTypeId = bvo.getMasterRateTypeTbl().getRateTypeId();
					oldRateTypeCode = bvo.getMasterRateTypeTbl().getRateTypeCode();
					tvo.setMasterBedManagementReasonTbl(reason);
					patientId = bvo.getPatientDetailsTbl().getPatientId();
					episodeId = bvo.getEpisodeDetailsTbl().getEpisodeId();
					//Payer getting
					EpisodePayerPlanTbl epPlan = util.getActivePayerPlanForPatient(patientId,episodeId);	
					String payer	=	"";
					String cusAcGrp	=	"";
					Double interPatCat	=0.00;
					String payerTarrif	=	"";
					int rateType		=0;
					MsCustomerSpTbl custObj=new MsCustomerSpTbl();
					if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
						interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
					}
					if(epPlan!=null){
						custObj		=	epPlan.getMsCustomerSpTbl();
						payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
						cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
						payerTarrif	=	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
					}
					if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("") && request.getParameter("checkUnAvailability").equals("on")){
						if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
							rateType = Integer.parseInt(request.getParameter("rateTypeId"));
						}
				}else{
					rateType = Integer.parseInt(request.getParameter("catID"));
					
				}
					//Checked whether price is defined or not
					ArrayList list = new ArrayList();
					list	= utilDao.getBedPriceForService(cusAcGrp, "BEDC000001",payer,payerTarrif, "",rateType,interPatCat,custObj);
					if(list!=null && list.size()>0){
						String cid = util.getCurrentRunningNumber(1015,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(cid!=null && cid!=""){
							tvo.setTransferingId(cid);
							hibernateSession = HibernateUtil.getSessionFactory().openSession();
							hibernateSession.beginTransaction();
						//	tvo.setFromBedId(bedBean);
							boolean flag = util.saveWithOutCommit(tvo,hibernateSession);
							if(flag){
								util.updateCurrentRunningNumber(1015,year,user.getMasterServiceEntityTbl().getServiceEntityId(),cid);
								request.setAttribute("transferStatus",cid);
								SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
								Calendar cal 	= 	Calendar.getInstance();
								cal.setTime(new Date(System.currentTimeMillis()));
								cal.add(Calendar.DAY_OF_YEAR, 1);
								String fromDate=sdf.format(new Date(System.currentTimeMillis()));
								String toDate=sdf.format(cal.getTime());
								int rateTypeId = 0;
								if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
									bvo.setCheckUnAvailability("1");
									rate = new MasterRateTypeTbl();
									rateTypeId = Integer.parseInt(request.getParameter("rateTypeId"));
									rate.setRateTypeId(rateTypeId);
									if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
										bvo.setRemarks(request.getParameter("remarks"));
									}
								}else{
									if(request.getParameter("catID")!=null && !request.getParameter("catID").equals("")){
										bvo.setCheckUnAvailability("0");
										rate = new MasterRateTypeTbl();
										rateTypeId = Integer.parseInt(request.getParameter("catID"));
										rate.setRateTypeId(rateTypeId);
									}
								}
								bvo.setMasterRateTypeTbl(rate);
								bvo.setMasterBedTbl(bed);
								bvo.setDateFrom(sdf.parse(fromDate));
								bvo.setDateTo(sdf.parse(toDate));
								bvo.setLineId(2);
								boolean upflag = util.updateWithOutCommit(bvo, hibernateSession);
								if(upflag){
									bdao.updateEpisodePayerPlan(patientId, episodeId, rateTypeId,hibernateSession);//updating ratetype in Episode PayerPlanTbl
									if(previousRateTypeId != rateTypeId){//uncomment by varshini for same rate type scenario
										//deleting old bed on current date 
										dao.updateDeleteFlagOfPreviousBed(episodeId,hibernateSession);
										if(oldRateTypeCode.equals("ICU") && !oldRateTypeCode.equals(rateTypeCode)){
											dao.updateDeleteFlagOfCommonServices(episodeId,hibernateSession);
										}
										//inserting record into EpisodeServiceRenderdTbl
										Iterator it			=	list.iterator();
										while (it.hasNext()) {
											MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
											EpisodeServiceRenderedTbl epiSrvRndr = new EpisodeServiceRenderedTbl();
											PatientServiceWiseGstTbl epiSrvRndrGst = new PatientServiceWiseGstTbl();
											if(con!=null){
												epiSrvRndr.setMsServicePackRateTbl(con);
											}
											if(con.getMsMatServiceHeaderSpTbl()!=null){
												epiSrvRndr.setMsMatServiceHeaderSpTbl(con.getMsMatServiceHeaderSpTbl());
											}
											if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
												dept 	=	new MasterDepartmentTbl();
												dept.setDeptId(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId());
											}
											epiSrvRndr.setMasterDepartmentTbl(dept);
											if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null ){
												mmgrp = new MasterMaterialGroupSpTbl();
												mmgrp.setMaterialGroupSpId(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
											}
											epiSrvRndr.setMasterMaterialGroupSpTbl(mmgrp);
											if(con.getCharge()!=null){
												epiSrvRndr.setServicePrice(con.getCharge());
											}
											if(con.getMsCustomerSpTbl()!=null){
												epiSrvRndr.setMsCustomerSpTbl(con.getMsCustomerSpTbl());
											}
											String matSerDesc="";
											if(con.getServicePackageAlias()!=null && !con.getServicePackageAlias().equals("")){
												matSerDesc		=	con.getServicePackageAlias();
											}else{
												if(con.getMsMatServiceHeaderSpTbl()!=null){
													matSerDesc		= con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
												}
											}
											if(epiSrvRndr.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && con.getCharge()>4999 && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("ICU")
													&& !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
													!epiSrvRndr.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
												epiSrvRndrGst.setCgstPercentage(con.getCharge()*0.025);
												epiSrvRndrGst.setSgstPercentage(con.getCharge()*0.025);
											}else{
												epiSrvRndrGst.setCgstPercentage(0);
												epiSrvRndrGst.setSgstPercentage(0);
											}
											epiSrvRndr.setServiceAlias(matSerDesc);
											epiSrvRndr.setBomId(0);
											epiSrvRndr.setQuantity(1);
											epiSrvRndr.setDeleteFlag((byte)1);
											epiSrvRndr.setPatientDetailsTbl(bvo.getPatientDetailsTbl());
											epiSrvRndr.setEpisodeDetailsTbl(bvo.getEpisodeDetailsTbl());
											epiSrvRndr.setMasterBedTbl(bed);
											epiSrvRndr.setEmpDetailsTblOnBehalfOrderBy(bvo.getEpisodeDetailsTbl().getEmpDetailsTbl());
											epiSrvRndr.setServiceAvail((byte)1);
											epiSrvRndr.setCaptureFrom("TransferBed");
											epiSrvRndr.setProcessId(episodeId);
											epiSrvRndr.setGeneratedBy(genBy);
											epiSrvRndr.setGeneratedDate(resultdate);
											epiSrvRndr.setGeneratedTime(resultdate);
											epiSrvRndrGst.setGeneratedBy(genBy);
											epiSrvRndrGst.setGeneratedDate(resultdate);
											epiSrvRndrGst.setGeneratedTime(resultdate);
											epiSrvRndr.setServiceStatus((byte)0);
											epiSrvRndr.setIsCompletelyPaid((byte)0);
											epiSrvRndr.setPriority((byte)0);
											epiSrvRndr.setConfirmedQty(1);
											epiSrvRndr.setDiscountFlag((byte)0);
											epiSrvRndr.setPaymentFlag((byte)0);
											epiSrvRndr.setAuthorizeFlag((byte)0);
											epiSrvRndr.setRoomCharges(con.getRoomCharges());
											epiSrvRndr.setNursingCare(con.getNursingCare());
											epiSrvRndr.setMedicalSupportFacility(con.getMedicalSupportFacility());
											epiSrvRndr.setAddnlNursingCare(con.getAddnlNursingCare());
											epiSrvRndr.setAddnlMedicalSupportFacility(con.getAddnlMedicalSupportFacility());
											epiSrvRndr.setLuxuryTaxAmount(con.getLuxuryTaxAmount());
											boolean epiSrvRndrFlag	=	util.saveWithOutCommit(epiSrvRndr,hibernateSession);
											if(epiSrvRndrFlag){
												epiSrvRndrGst.setEpisodeServiceRenderedTbl(epiSrvRndr);
												util.saveWithOutCommit(epiSrvRndrGst,hibernateSession);
											}
										}//while
									}else{ // added by varshini for same rate tye
										//updating record in EpisodeServiceRenderdTbl
										String prevservRendId = tdao.getOldBedBookingDetailsId(patientId,episodeId);
										tdao.updatePreviousBedDetails(patientId,episodeId,bedId,genBy,resultdate);
									}
								//	}//if(ratetype comparision)
									//Change the bed Status(bed color)
									dao.updateBedStatus(bedId,oldBedStatus,hibernateSession);
									dao.updateBedStatus(oldBedId,"A",hibernateSession);//Transfering old bed to Room Cleaning
									hibernateSession.getTransaction().commit();
									//getting Current Bed and Room Details
									String currentBedAndRoom = util.getTwoColumnsFromTblWithTwoConditions("masterBedTbl.bedName", "masterRateTypeTbl.rateTypeDesc", "BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
									if(currentBedAndRoom!=null && !currentBedAndRoom.equals("")){
										String[] splited = currentBedAndRoom.split(",");
										if(splited[0]!=null && splited[1]!=null){
											currentBedAndRoom = "";
											currentBedAndRoom = splited[0]+"/"+splited[1];
										}
									}
									
								   	String  docName = "";
									if(tvo.getEmpDetailsTbl()!=null){
					            		  if(tvo.getEmpDetailsTbl().getFirstName()!=null && !tvo.getEmpDetailsTbl().getFirstName().equals("")){
			    		            			docName         = tvo.getEmpDetailsTbl().getFirstName();
			    		            		}
			    		            		if(tvo.getEmpDetailsTbl().getMiddleName()!=null && !tvo.getEmpDetailsTbl().getMiddleName().equals("")){
			    		            			docName= docName+" "+tvo.getEmpDetailsTbl().getMiddleName();
			    		            		}
			    		            		if(tvo.getEmpDetailsTbl().getLastName()!=null && !tvo.getEmpDetailsTbl().getLastName().equals("")){
			    		            			docName= docName+" "+tvo.getEmpDetailsTbl().getLastName();
			    		            		}
					            	}
									request.setAttribute("status","Bed Transfered Successfully");
								}else{
									request.setAttribute("status","Bed Status Update failed");
								}
							}else{
								request.setAttribute("status","Bed Transfer failed");
							}
						}else{
							request.setAttribute("status","Bed Transfer number generation failed");
						}
				}else{
					String rateTypeDesc = util.getDescFromId("rateTypeId", "rateTypeDesc", "MasterRateTypeTbl", rateType);
					request.setAttribute("status","Bed Price is not defined for "+rateTypeDesc+" ");
				}
			}else{
				request.setAttribute("status","Bed is already booked by another person.");
			}}else {
				request.setAttribute("status","Bed is Not assigned to patient.");
			}
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			hibernateSession.getTransaction().rollback();
			log.error(e);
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
	 * @return empty
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
	
}