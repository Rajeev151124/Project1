package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;

import com.cgsl.neura.bean.BarcodeTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.DonorDetailsTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabResultTbl;
import com.cgsl.neura.bean.LabSampleTbl;
import com.cgsl.neura.bean.LabTestTbl;
import com.cgsl.neura.bean.MasterCollectionMethodTbl;
import com.cgsl.neura.bean.MasterCollectionRouteTbl;
import com.cgsl.neura.bean.MasterCollectionSiteTbl;
import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterSpecimenSpTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SampleCollectionSearchInputVO;
import com.cgsl.neura.bean.SampleCollectionSearchOutputVO;
import com.cgsl.neura.bean.SaveAcknowledgeSampleVO;
import com.cgsl.neura.bean.UploadVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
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

/**
 * Nov 26, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation"})

public class LabDBAction extends DispatchAction {
	LabDAO dao = new LabDAO();
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	org.apache.log4j.Logger log	=	Logger.getLogger(LabDBAction.class);
	//Start of Sample Collection
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward samplesearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		try{
			ArrayList samplePendingSearchList 				= 	new ArrayList();
			ArrayList sampleCollectedSearchList 			= 	new ArrayList();
			ArrayList sampleSearchList 						= 	new ArrayList();
			SampleCollectionSearchInputVO inputVO 			=	(SampleCollectionSearchInputVO) form;
			String colorCode	=	"";
			if(request.getParameter("color")!=null && !request.getParameter("color").equals("")){
				colorCode	=	request.getParameter("color");
			}
			request.setAttribute("colorCode", colorCode);
			if (inputVO.getStatus().equalsIgnoreCase("Pending")) {
				samplePendingSearchList 					=	dao.sampleSearchPending(inputVO, request);
				sampleSearchList 							= 	samplePendingSearchList;
				
			} else {
				if (inputVO.getStatus().equalsIgnoreCase("Collected")) {
					sampleCollectedSearchList				=	dao.sampleCollectedSearch(inputVO, request);
					sampleSearchList = sampleCollectedSearchList;
				} else {
					if (inputVO.getStatus().equalsIgnoreCase("All")) {
						samplePendingSearchList 			=	dao.sampleSearchPending(inputVO, request);
						sampleCollectedSearchList 			=	dao.sampleCollectedSearch(inputVO, request);
						Iterator it 						= 	samplePendingSearchList.iterator();
						while (it.hasNext()) {
							SampleCollectionSearchOutputVO sampleVO =(SampleCollectionSearchOutputVO) it.next();
							sampleVO.setStatus("Pending");
							sampleSearchList.add(sampleVO);
						}
						Iterator it1 						= 	sampleCollectedSearchList.iterator();
						while (it1.hasNext()) {
							SampleCollectionSearchOutputVO sampleVO =(SampleCollectionSearchOutputVO) it1.next();
							sampleVO.setStatus("Collected");
							sampleSearchList.add(sampleVO);
						}
					}
				}
			}
			request.setAttribute("searchCriteria", inputVO);
			if (sampleSearchList.size() != 0) {
				request.setAttribute("sampleSearchList", sampleSearchList);
			} else {
				request.setAttribute("empty", "empty");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return null
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)	throws IOException, ServletException {
		
		try{
			SampleCollectionSearchInputVO inputVO 			=	(SampleCollectionSearchInputVO) form;	
			CashierWorkListVO cvo 							= 	new CashierWorkListVO();
			cvo.setEpisodeType(inputVO.getEpisodeType());
			cvo.setFromDate(inputVO.getDateFrom());
			cvo.setToDate(inputVO.getDateTo());
			CashierWorkListVO cwvo 							= 	new CashierWorkListVO();
			CashierWorkListVO cwvo1 						= 	new CashierWorkListVO();
			CashierWorkListVO cwv 							= 	new CashierWorkListVO();
			ArrayList caList 								= 	new ArrayList();
			ArrayList list2 								= 	new ArrayList();
			CashierWorkListVO cash 							= 	new CashierWorkListVO();
			ArrayList cashierList 							= 	new ArrayList();
			ArrayList patientList 							= 	new ArrayList();
			String serviceGroup 							= 	request.getParameter("serviceGroup");
			cvo.setServiceGroup(serviceGroup);
			String department 								= 	request.getParameter("department");
			cvo.setDepartment(department);
			ArrayList list1 								= 	new ArrayList();
			String dd = "", mm = "";
			ArrayList list 									= 	new ArrayList();
			ArrayList paymentList								=	new ArrayList();
			
			request.setAttribute("cashierbean", cvo);
			patientList 									= 	dao.getPateintDetails1(cvo);
			Iterator it12 									= 	patientList.iterator();
			while (it12.hasNext()) {
				CashierWorkListVO cashier 					= 	(CashierWorkListVO) it12.next();
				if (!cashier.getPatientID().equalsIgnoreCase(cash.getPatientID())) {
					list 									= 	dao.getServiceRender2(cashier);
					cash.setPatientID(cashier.getPatientID());
					cashierList.add(cash);
					
					Iterator it 							= 	list.iterator();
					while (it.hasNext()) {
						double totalamount = 0,	creditLimit = 0,amount1 = 0,payerAmount = 0,amount2 = 0;
						CashierWorkListVO cvo1 				= 	(CashierWorkListVO) it.next();
						if ((!cwvo.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))&& (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))) {
							totalamount 					=	dao.getPayment1(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getConfirmedQty(),cvo1.getMinAmount());
							amount1 						= 	amount1 + totalamount;
							cwvo.setPatientID(cvo1.getPatientID());
							list1.add(cwvo);
						}
						if ((!cwvo1	.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) && (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID()))) {
							creditLimit 					=	dao.getCreditLimt1(cvo1.getPatientID(),cvo1.getEpisodeID());
							amount1 						= 	amount1 + creditLimit;
							cwvo1.setPatientID(cvo1.getPatientID());
							list2.add(cwvo1);
						}
						if (cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
							amount1 						= 	cwv.getTotalAmount();
						}
						double amountpaid = 0, amount = 0;
						if (!cwv.getServiceRenderId().equalsIgnoreCase(cvo1.getServiceRenderId())) {
							payerAmount 					=	dao.getPayerContribution(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
							amountpaid 						= 	amountpaid + payerAmount;
							cvo1.setAmountPaid(amountpaid);
						}
						dd 									=	dao.getDiscountHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
						if (!dd.equalsIgnoreCase("")) {
							String temp[] = dd.split(",");
							if (temp[1].equalsIgnoreCase("0")) {
								if (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
									amount1 				= 	amount1 + Double.parseDouble(temp[0]);
									
								}
							} else if (temp[1].equalsIgnoreCase("1")) {
								if (!cwv.getServiceID().equalsIgnoreCase(cvo1.getServiceID())) {
									double sda 				=	dao.getDiscountDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceID());
									amountpaid 				= 	amountpaid + sda;
									cvo1.setAmountPaid(amountpaid);
								}
							}
						}
						mm 									=	dao.getRefundHeader(cvo1.getPatientID(),cvo1.getEpisodeID());
						if (!mm.equalsIgnoreCase("")) {
							String ff[] 					= 	mm.split(",");
							if (ff[1].equalsIgnoreCase("0")) {
								if (!cwv.getPatientID().equalsIgnoreCase(cvo1.getPatientID())) {
									amount1 				=	amount1 + Double.parseDouble(ff[0]);
								}
							} else if (ff[1].equalsIgnoreCase("1")) {
								double srm 					=	dao.getRefundDetailed(cvo1.getPatientID(),cvo1.getEpisodeID(),cvo1.getServiceRenderId());
								amountpaid 					= 	amountpaid + srm;
								cvo1.setAmountPaid(amountpaid);
							}
						}
						if (cvo1.getEpisodeType().equalsIgnoreCase("ipd") || (cvo1.getEpisodeType().equalsIgnoreCase("dac"))|| (cvo1.getEpisodeType().equalsIgnoreCase("emg"))) {
							
							if (cvo1.getConfirmedQty() >= 1) {
								amount1 					= 	amount1 - cvo1.getMinAmount();
								amount2 					= 	cvo1.getMinAmount();
								cvo1.setAmountPaid(cvo1.getMinAmount());
							}
							if (cvo1.getMinAmount() > cvo1.getAmountPaid()) {
								amount = cvo1.getMinAmount() - cvo1.getAmountPaid();
								if (amount < amount1) {
									amount1 				= 	amount1 - amount;
									amount2 				= 	amount + cvo1.getAmountPaid();
									cvo1.setBalance(amount2);
								} else if (amount >= amount1 && amount1 != 0) {
									amount2 = amount1 + cvo1.getAmountPaid();
									amount1 				= 	0;
								} else if (amount1 == 0 && amount != 0) {
									amount2 				= 	cvo1.getAmountPaid();
								}
							}
							if (cvo1.getMinAmount() <= cvo1.getAmountPaid()) {
								amount2 					= 	cvo1.getMinAmount();
							}
							cvo1.setAmountPaid(amount2);
							paymentList.add(cvo1);
							cwv.setTotalAmount(amount1);
							cwv.setPatientID(cvo1.getPatientID());
							cwv.setServiceRenderId(cvo1.getServiceRenderId());
							cwv.setServiceID(cvo1.getServiceID());
							caList.add(cwv);
						} else if (cvo1.getEpisodeType().equalsIgnoreCase("opd") || cvo1.getEpisodeType().equalsIgnoreCase("diag") || cvo1.getEpisodeType().equalsIgnoreCase("hlck") || cvo1.getEpisodeType().equalsIgnoreCase("proc")) {
							
							if (cvo1.getConfirmedQty() >= 1) {
								cvo1.setAmountPaid(cvo1.getServicePrice());
								amount2 					= 	cvo1.getServicePrice();
								amount1 					= 	amount1 - cvo1.getServicePrice();
							}
							if (cvo1.getServicePrice() > cvo1.getAmountPaid()) {
								amount =cvo1.getServicePrice() - cvo1.getAmountPaid();
								if (amount < amount1) {
									amount1 				= 	amount1 - amount;
									amount2 				= 	amount + cvo1.getAmountPaid();
								} else if (amount >= amount1 && amount1 != 0) {
									amount2 				= 	amount1 + cvo1.getAmountPaid();
									amount1 				= 	0;
								} else if (amount1 == 0 && amount != 0) {
									amount2 				= 	cvo1.getAmountPaid();
								}
							}
							if (cvo1.getServicePrice() <= cvo1.getAmountPaid()) {
								cvo1.setAmountPaid(cvo1.getServicePrice());
							}
							cvo1.setAmountPaid(amount2);
							paymentList.add(cvo1);
							cwv.setTotalAmount(amount1);
							cwv.setPatientID(cvo1.getPatientID());
							cwv.setServiceRenderId(cvo1.getServiceRenderId());
							cwv.setServiceID(cvo1.getServiceID());
							caList.add(cwv);
						}
					}
				}
			}
			if (paymentList.size() != 0) {
				request.setAttribute("cashierlist", paymentList);
			} else {
				request.setAttribute("status", "No Record Found ");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return null;
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return string
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveSample(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			LabSampleTbl bean 							= 	(LabSampleTbl) form;
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			int year 									=	Calendar.getInstance().get(Calendar.YEAR);
			SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");								
			EpisodeServiceRenderedTbl ep				=	new EpisodeServiceRenderedTbl();
			EmpDetailsTbl emp							=	new EmpDetailsTbl();
			MasterCollectionRouteTbl route				=	new MasterCollectionRouteTbl();
			MasterCollectionSiteTbl site				=	new MasterCollectionSiteTbl();
			MasterCollectionMethodTbl method			=	new MasterCollectionMethodTbl(); 			
			MasterContainerTypeTbl cont					=	new MasterContainerTypeTbl();
			MasterTestTbl test							=	new MasterTestTbl();
			MasterTestgroupTbl tg						=	new MasterTestgroupTbl();
			EpisodeDetailsTbl episode					=	new EpisodeDetailsTbl();
			MasterSpecimenSpTbl sample					=   new MasterSpecimenSpTbl();
			PatientDetailsTbl pat						=	new PatientDetailsTbl();
			DonorDetailsTbl donor						=	new DonorDetailsTbl();
			String patientId                            =   "";
			String patientName                          =   "";
			String testType								=	"";
			String testid								=	"";
			String testName								=	"";
			String patAge								=	"";
			
			if(request.getParameter("testype")!=null && !request.getParameter("testype").equals("")){
				
				testType	=	request.getParameter("testype");
			}
			if(request.getParameter("uniqueID")!=null && !request.getParameter("uniqueID").equals("")){
				ep.setServiceRenderedId(Integer.parseInt(request.getParameter("uniqueID")));
				bean.setEpisodeServiceRenderedTbl(ep);
			}
			if(request.getParameter("personID")!=null &&  !request.getParameter("personID").equals("")){
				emp.setEmployeeId(Long.parseLong(request.getParameter("personID")));
				bean.setEmpDetailsTbl(emp);
			}
			if(request.getParameter("collectionRouteID")!=null &&  !request.getParameter("collectionRouteID").equals("")){
				route.setCollectionRouteId(Integer.parseInt(request.getParameter("collectionRouteID")));
				bean.setMasterCollectionRouteTbl(route);
			}
			if(request.getParameter("collectionSiteID")!=null &&  !request.getParameter("collectionSiteID").equals("")){
				site.setCollectionSiteId(Integer.parseInt(request.getParameter("collectionSiteID")));
				bean.setMasterCollectionSiteTbl(site);
			}
			if(request.getParameter("collectionMethodID")!=null &&  !request.getParameter("collectionMethodID").equals("")){
				method.setCollectionMethodId(Integer.parseInt(request.getParameter("collectionMethodID")));
				bean.setMasterCollectionMethodTbl(method);
			}
			if(request.getParameter("containerType")!=null &&  !request.getParameter("containerType").equals("")){
				cont.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
				bean.setMasterContainerTypeTbl(cont);
			}
			if(request.getParameter("episodeID")!=null &&  !request.getParameter("episodeID").equals("")){
				episode.setEpisodeId(request.getParameter("episodeID"));
				bean.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("sampleTypeID")!=null &&  !request.getParameter("sampleTypeID").equals("")){
				bean.setMasterSpecimenSpTbl(sample);
			}
			if(request.getParameter("patientID")!=null &&  !request.getParameter("patientID").equals("")){
					String patId	=	request.getParameter("patientID");
					if(patId.contains("CH") || patId.contains("EXT")){
						patientId  =  request.getParameter("patientID");
						pat.setPatientId(request.getParameter("patientID"));
						bean.setPatientDetailsTbl(pat);
					}else if(patId.equals("DRGN")){
						patientId   =   request.getParameter("patientID");
						donor.setDonarId(request.getParameter("patientID"));
						bean.setDonorDetailsTbl(donor);
					}
				}
			if(request.getParameter("date")!=null &&  !request.getParameter("date").equals("")){
				bean.setDateOfCollection(sdf.parse(request.getParameter("date")));
			}
			if(request.getParameter("date")!=null &&  !request.getParameter("date").equals("")){
				bean.setTimeOfCollection(new Date());
			}
			if(request.getParameter("volumeRequired")!=null &&  !request.getParameter("volumeRequired").equals("")){
				bean.setVolumeRequried(request.getParameter("volumeRequired"));
			}
			if(request.getParameter("volumeCollected")!=null &&  !request.getParameter("volumeCollected").equals("")){
				bean.setVolumeCollected(request.getParameter("volumeCollected"));
			}
			if(request.getParameter("testID")!=null &&  !request.getParameter("testID").equals("")){
				testid = request.getParameter("testID");
				
				
				if(request.getParameter("testype").equals("ZER1")){
					
					tg.setTestgroupId(Integer.parseInt(testid));
					bean.setMasterTestgroupTbl(tg);
					bean.setTest_group_ID(testid);
					bean.setTestID("0");
				}else{
					
					test.setTestId(Integer.parseInt(request.getParameter("testID")));
					bean.setMasterTestTbl(test);
					bean.setTest_group_ID("0");
					bean.setTestID(request.getParameter("testID"));
				}
			}
			if(request.getParameter("patientName")!= null){
				patientName  =  request.getParameter("patientName");
				
			}
			if(request.getParameter("tname")!= null){
				testName  =  request.getParameter("tname");
				
			}
			if(request.getParameter("age")!= null){
				patAge  = request.getParameter("age");
			}
			
			synchronized (this) {
				String id 									= 	util.getCurrentRunningNumber(1026,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				
				if(id!=null && id!=""){
					bean.setSampleId(id);
					
					String filename1="//10.10.15.10/sharing";
					File master	=	new File(filename1);
					if(!master.exists()) {
						master.mkdir();
					}
					
					BitMatrix bitMatrix;
					bitMatrix = new Code128Writer().encode(id, BarcodeFormat.CODE_128, 400, 110, null);
		            MatrixToImageWriter.toBufferedImage(bitMatrix);
		            ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
					ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
					barCodeS.flush();
					byte[] barCodeInByte = barCodeS.toByteArray();
					barCodeS.close();
		            bean.setBarcodeImage(barCodeInByte);
					boolean flag							=	util.save(bean);
					
					BarcodeTbl barCode	=	new BarcodeTbl();
					barCode.setBarcodeId(1);
					barCode.setPatientName(patientName);
					pat.setPatientId(patientId);
					barCode.setPatientDetailsTbl(pat);
					barCode.setTestName(testName);
					test.setTestId(Integer.parseInt(testid));
					barCode.setMasterTestTbl(test);
					barCode.setBarcodeNum(id);
					barCode.setAge(patAge);
					barCode.setText("R");
					barCode.setNum1(1410019844);
					barCode.setFlg(1);
					
					 util.update(barCode);
					
					if(flag){
						util.updateCurrentRunningNumber(1026,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						MasterDepartmentTbl dept			=	new MasterDepartmentTbl();
						LabTestTbl savetest 				= 	new LabTestTbl();
						String test_id 						= 	"";
						if(bean.getTest_group_ID()!=null){
							if(bean.getTest_group_ID().equals("0") || bean.getTest_group_ID().equals("")){
								
								test_id = bean.getTestID();
							}else{
								
								test_id= bean.getTest_group_ID();
							}
						}
						
						String arr[] 						= 	test_id.split(",");
						String uniqarr[] = bean.getUniqueID().split(",");
						
						Integer  deptid = util.getIdFromDescForInt("serviceRenderedId", "msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId", "EpisodeServiceRenderedTbl", bean.getEpisodeServiceRenderedTbl().getServiceRenderedId());
						
						if(deptid!=null ){
							dept.setDeptId(deptid);
						}
						savetest.setLabSampleTbl(bean);
						savetest.setMasterDepartmentTbl(dept);
						for (int i = 0; i < arr.length; i++) {
							savetest.setUniqueID(uniqarr[i]);
							savetest.setTestID(arr[i]);
							dao.insertdbTest(savetest,user,testType);
						}
						request.setAttribute("sampleId",id);
						request.setAttribute("status","Sample ID " + bean.getSampleId() + " created successfully.");
						request.setAttribute("save","successfull");
						
						
						try {
							FileOutputStream fileOut1	=	null;
							String OS = System.getProperty("os.name", "generic").toLowerCase();
							
							if(OS.indexOf("nux") >= 0){
							fileOut1 =  new FileOutputStream("/sharing/nextpart.txt");
							
							fileOut1.close();
							
							}else if(OS.indexOf("win") >= 0){
								fileOut1 =  new FileOutputStream(filename1+"/nextpart.txt");
								fileOut1.close();
							}
						} catch (Exception e) {
							
							e.printStackTrace();
						}
					}else{
						request.setAttribute("status","Failed to create lab sample");
						request.setAttribute("save","failed");
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward acknowledgesearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList acknowledgeSearchList 							=	new ArrayList();
			ArrayList acknowledgeWaitingList 							= 	new ArrayList();
			ArrayList acknowledgeAcknowledgeList 						= 	new ArrayList();
			ArrayList acknowledgeRejectedList 							= 	new ArrayList();
			SampleCollectionSearchInputVO inputVO 						=	(SampleCollectionSearchInputVO) form;
			if (inputVO.getStatus().equalsIgnoreCase("Waiting")) {
				acknowledgeWaitingList 									=	dao.acknowledgewaitingsearch(inputVO, request);
				acknowledgeSearchList 									= 	acknowledgeWaitingList;
			} else {
				if (inputVO.getStatus().equalsIgnoreCase("Acknowledge")) {
					acknowledgeAcknowledgeList 							=	dao.acknowledgeacknowledgesearch(inputVO, request);
					acknowledgeSearchList 								= 	acknowledgeAcknowledgeList;
				} else {
					if (inputVO.getStatus().equalsIgnoreCase("Rejected")) {
						acknowledgeRejectedList 						=	dao.acknowledgerejectedsearch(inputVO, request);
						acknowledgeSearchList 							= 	acknowledgeRejectedList;
					}
					if (inputVO.getStatus().equalsIgnoreCase("Outsourced")) {
						acknowledgeRejectedList 						=	dao.acknowledgeoutsourcesearch(inputVO, request);
						acknowledgeSearchList 							= 	acknowledgeRejectedList;
					}
					if (inputVO.getStatus().equalsIgnoreCase("All")) {
						acknowledgeWaitingList 							=	dao.acknowledgewaitingsearch(inputVO, request);
						acknowledgeAcknowledgeList 						=	dao.acknowledgeacknowledgesearch(inputVO, request);
						acknowledgeRejectedList 						=	dao.acknowledgerejectedsearch(inputVO, request);
						Iterator it 									= 	acknowledgeWaitingList.iterator();
						while (it.hasNext()) {
							SaveAcknowledgeSampleVO acknowledgeVO 		=	(SaveAcknowledgeSampleVO) it.next();
							acknowledgeSearchList.add(acknowledgeVO);
						}
						Iterator it1 = acknowledgeAcknowledgeList.iterator();
						while (it1.hasNext()) {
							SaveAcknowledgeSampleVO acknowledgeVO 		=	(SaveAcknowledgeSampleVO) it1.next();
							acknowledgeSearchList.add(acknowledgeVO);
						}
						Iterator it2 									= 	acknowledgeRejectedList.iterator();
						while (it2.hasNext()) {
							SaveAcknowledgeSampleVO acknowledgeVO 		=	(SaveAcknowledgeSampleVO) it2.next();
							acknowledgeSearchList.add(acknowledgeVO);
						}
					}
				}
			}
			request.setAttribute("searchCriteria", inputVO);
			if (acknowledgeSearchList.size() != 0) {
				request.setAttribute("acknowledgeSearchList",acknowledgeSearchList);
			} else {
				request.setAttribute("empty", "empty");
				request.setAttribute("status","No Records Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward saveAcknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList list 													= 	new ArrayList();
			boolean ack = false, rej = false, outsource = false;
			int i 															= 	0;
			String vendorid 												= 	"";
			
			HttpSession session 											= 	request.getSession(false);
			if (session.getAttribute("acknowledgeSearchList") != null) {
				list 														= (	ArrayList) session.getAttribute("acknowledgeSearchList");
				if (list.size() > 0) {
					Iterator it 											= 	list.iterator();
					while (it.hasNext()) {
						SaveAcknowledgeSampleVO acknowledgeOutput 			=	(SaveAcknowledgeSampleVO) it.next();
						String uniqueID 									= 	acknowledgeOutput.getUniqueID();
						String sampleId										=	acknowledgeOutput.getSampleID();
						if (!request.getParameter("ack" + uniqueID).equals("wait")) {
							if (request.getParameter("ack" + uniqueID).equalsIgnoreCase("yes")) {
									ack 									= 	true;
								} else if (	request.getParameter("ack" + uniqueID).equalsIgnoreCase("no")) {
									rej 									= 	true;
								} else {
									ack 									= 	false;
									rej 									= 	false;
								}
							if (request.getParameter("outSource" + uniqueID)!= null) {
								outsource 									= 	true;
							} else {
								outsource 									= 	false;
							}
							if (request.getParameter("vendor" + uniqueID)!= null) {
									vendorid 								=	request.getParameter("vendor" + uniqueID);
							}
							acknowledgeOutput.setUniqueID(uniqueID);
							acknowledgeOutput.setAcknowledge(ack);
							acknowledgeOutput.setRejection(rej);
							acknowledgeOutput.setOutsourcing(outsource);
							acknowledgeOutput.setVendorid(vendorid);
							//here we are confirming service 
							if(!rej){
								dao.updateServiceConfirmation(sampleId);
							}
							acknowledgeOutput.setReason(request.getParameter("reason" + uniqueID));
							i 												= 	dao.updateDb(acknowledgeOutput);
						}
					}
				}
				list.clear();
				if (i > 0) {
					request.setAttribute("status", "Details saved successfully");
				}else{
					request.setAttribute("status", "Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	//End of Sample Acknowledgement
	
	public ActionForward saveRejectionAfterAcknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList list 													= 	new ArrayList();
			boolean outsource = false;
			int i 															= 	0;
			String vendorid 												= 	"";
			HttpSession session 											= 	request.getSession(false);
			if (session.getAttribute("acknowledgeSearchList") != null) {
				list 														= (	ArrayList) session.getAttribute("acknowledgeSearchList");
				if (list.size() > 0) {
					Iterator it 											= 	list.iterator();
					while (it.hasNext()) {
						SaveAcknowledgeSampleVO acknowledgeOutput 			=	(SaveAcknowledgeSampleVO) it.next();
						String uniqueID 									= 	acknowledgeOutput.getUniqueID();
						if (request.getParameter("outSource" + uniqueID)!= null) {
							outsource 									= 	true;
						} else {
							outsource 									= 	false;
						}
						if (request.getParameter("vendor" + uniqueID)!= null) {
							vendorid 								=	request.getParameter("vendor" + uniqueID);
						}
						acknowledgeOutput.setUniqueID(uniqueID);
						acknowledgeOutput.setOutsourcing(outsource);
						acknowledgeOutput.setVendorid(vendorid);
						acknowledgeOutput.setReason(request.getParameter("reason" + uniqueID));
						i 	= 	dao.updateDb(acknowledgeOutput);
					}
				}
				list.clear();
				if (i > 0) {
					request.setAttribute("status", "Details saved successfully");
				}else{
					request.setAttribute("status", "Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
		
	//Strat of Result Entry
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return returns list
	 * @throws Exception
	 */
	public ActionForward resultentrysearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList resultSearchList 						=	new ArrayList();
			ArrayList resultAcknowledgeList 				= 	new ArrayList();
			ArrayList resultEnteredList 					= 	new ArrayList();
			ArrayList resultReverified 					    = 	new ArrayList();
			
			SampleCollectionSearchInputVO inputVO 			=	new SampleCollectionSearchInputVO();
			inputVO.setPatientID(request.getParameter("patientID"));
			inputVO.setDateFrom(request.getParameter("dateFrom"));
			inputVO.setDateTo(request.getParameter("dateTo"));
			inputVO.setTestID(request.getParameter("testID"));
			inputVO.setDeptId(request.getParameter("deptId"));
			inputVO.setStatus(request.getParameter("status"));
			if (inputVO.getStatus().equalsIgnoreCase("Acknowledged")) {
				resultAcknowledgeList 						= 	dao.resultacknowledgesearch(inputVO,0);
				resultSearchList 							= 	resultAcknowledgeList;
			} else {
				if (inputVO.getStatus().equalsIgnoreCase("ResultEntered")) {
					resultEnteredList 						= 	dao.resultenteredsearch(inputVO);
					resultSearchList 						= 	resultEnteredList;
				} else if (inputVO.getStatus().equalsIgnoreCase("ReVerification")) {
					resultReverified						= 	dao.resulReverifiedsearch(inputVO);
					resultSearchList 						= 	resultReverified;
				}else {
					if (inputVO.getStatus().equalsIgnoreCase("All")) {
						resultAcknowledgeList 				=	dao.resultacknowledgesearch(inputVO,1);
						resultEnteredList 					= 	dao.resultenteredsearch(inputVO);
						resultReverified					= 	dao.resulReverifiedsearch(inputVO);
						Iterator it 						= 	resultAcknowledgeList.iterator();
						while (it.hasNext()) {
							LabResultTbl resultVO 			= 	(LabResultTbl) it.next();
							resultSearchList.add(resultVO);
						}
						Iterator it1 						= 	resultEnteredList.iterator();
						while (it1.hasNext()) {
							LabResultTbl resultVO 			= 	(LabResultTbl) it1.next();
							resultSearchList.add(resultVO);
						}
						Iterator it2 						= 	resultReverified.iterator();
						while (it2.hasNext()) {
							LabResultTbl resultVO 			= 	(LabResultTbl) it2.next();
							resultSearchList.add(resultVO);
						}
						
					}
				}
			}
			request.setAttribute("searchCriteria", inputVO);
			if (resultSearchList.size() != 0) {
				request.setAttribute("resultSearchList", resultSearchList);
			} else {
				request.setAttribute("Message", "No Records found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward upload(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String a[] 									=	request.getParameter("id").split("_");
			String pid 									= 	a[0];
			String eid 									= 	a[1];
			String sid 									= 	a[2];
			String tid 									= 	a[3];
			String testid 								= 	a[4];
			boolean flag 								= 	false;
			int no 										= 	dao.selectImage(pid, eid, sid,tid,testid);
			no 											= 	no + 1;
			UploadVO myRequestForm 						= 	(UploadVO) form;
			FormFile f 									= 	myRequestForm.getMyRequestFile();
		
			byte buf[] 									= 	new byte[1024 * 4];
			
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {  
				util.printStackTraceMessage(e);
				log.error(e);
					e.printStackTrace();    
			} 
			String jboss_home							=	System.getenv("JBOSS_HOME");
			String imgPath								=	jboss_home+imgProperty.getProperty("imagePath");
			File master									=	new File(imgPath);
			if(!master.exists()) {
				master.mkdir();
			}
			String imagePath							=	imgPath+"/LabImages";
			File dir									=	new File(imagePath);
			if(!dir.exists()) {
				dir.mkdir();
			}
			String name 								= 	request.getParameter("id") + "_" + no + ".jpg";
			String path 								= 	name;
			File file 									= 	new File(dir, name);
			FileOutputStream output 					= 	new FileOutputStream(file);
			try {
				InputStream input	 					= 	f.getInputStream();
				try {
					while (true) {
						int count 						= 	input.read(buf);
						if (count == -1)
							break;
						output.write(buf, 0, count);
					}
				} finally {
					input.close();
				}
			} finally {
				output.close();
			}
			flag 										= 	dao.updateImage(pid, eid, sid, no, path,tid,testid);
			if(flag){
				request.setAttribute("Message","Image uploaded successfully");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			
			String test_grp_id 							= 	"";
			String test_id 								= 	"";
			String pat_id 								= 	"";
			String samp_id 								= 	"";
			String episodeID 							= 	"";
			//String labID 								= 	"";
			String criteria 							= 	"";
			//String  ageArray[]						=	"";
			int age										=	0;
			String gender								=	"";
			Date patient_dob                            =   null;
			HttpSession testsess 						= 	request.getSession(true);
			ArrayList testList 							= 	new ArrayList();
			String tgrpdesc 							=	"";
			if(request.getParameter("tgrpID")!=null){
				test_grp_id 								= 	request.getParameter("tgrpID");
				tgrpdesc 									= 	util.getTestGroupNameFromTestGroupId(Integer.parseInt(test_grp_id));
				request.setAttribute("TGRPDESC",tgrpdesc);
			}
			if(request.getParameter("testID")!=null){
				test_id 									= 	request.getParameter("testID");
			}
			if(request.getParameter("patientID")!=null){
				pat_id 										= 	request.getParameter("patientID");
			}
			if(request.getParameter("sampleID")!=null){
				samp_id 									= 	request.getParameter("sampleID");
			}
			if(request.getParameter("episodeID")!=null){
				episodeID 									= 	request.getParameter("episodeID");
			}
			
			if(request.getParameter("patientDOB")!=null && !request.getParameter("patientDOB").equals("")){
				//patient_dob 								= 	sdf.format(sdf1.parse(request.getParameter("patientDOB")));
				patient_dob                                 =   sdf1.parse(request.getParameter("patientDOB"));
			}
			
			if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
				String  ageArray[]							= 	request.getParameter("age").split(",");
				age 										=	Integer.parseInt(ageArray[0].toString());
			}
		
			if(request.getParameter("gender")!=null){
				gender 									= request.getParameter("gender");
			}
			if(request.getParameter("criteria")!=null){
				criteria 									= 	request.getParameter("criteria");
			}
			criteria 										= 	"0";
			testList 										= 	dao.getTestDetails(test_grp_id,test_id,pat_id,samp_id,episodeID,gender,age,patient_dob);
			if(criteria.equals("1")){
			}
			ArrayList test_List 							=	dao.testRenderedList(pat_id,samp_id,test_grp_id,test_id,episodeID);
			testsess.setAttribute("RenderList",test_List);
			request.setAttribute("ResultSaveList",testList);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward saveResultEntry(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		HttpSession session 								= 	request.getSession(false);
		UserProfilesTbl user								=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		int year 											=	Calendar.getInstance().get(Calendar.YEAR);
		ArrayList list 										= 	new ArrayList();
		boolean flag 										= 	false;
		String testID 										= 	"";
		if(request.getParameter("patientID")!=null){
		}
		
		if(request.getParameter("testID")!=null){
			testID 											= 	request.getParameter("testID");
		}
		
		if(request.getParameter("patientName")!=null){
		}
		if(request.getParameter("testnameTest")!=null){
		}
		if(request.getParameter("docphoneno")!=null){
			
		}
		
		ArrayList testList 									= 	new ArrayList();
		HttpSession testsess 								= 	request.getSession(false);
		if(testsess.getAttribute("RenderList")!=null){
			testList 										= 	(ArrayList)testsess.getAttribute("RenderList");
		}
		int i 												= 	0;
		int k 												= 	0;
		int count 											= 	0;
		String test_ren_id									=	"";
		if (session.getAttribute("ResultSaveList") != null) {
			list 											= 	(ArrayList) session.getAttribute("ResultSaveList");
			if (list.size() > 0) {
				Iterator it 								= 	list.iterator();
				while (it.hasNext()) {
					LabResultTbl resultVO 					= 	(LabResultTbl) it.next();
					PatientDetailsTbl pat					=	new PatientDetailsTbl();
					LabSampleTbl labs						=	new LabSampleTbl();
					MasterTestgroupTbl tg					=	new MasterTestgroupTbl();
					EpisodeDetailsTbl epd					=	new EpisodeDetailsTbl();
					LabTestTbl lt							=	new LabTestTbl();
					if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
						pat.setPatientId(request.getParameter("patientID"));
						resultVO.setPatientDetailsTbl(pat);
					}
					if(request.getParameter("sampleID")!=null && !request.getParameter("sampleID").equals("")){
						labs.setSampleId(request.getParameter("sampleID"));
						resultVO.setLabSampleTbl(labs);
					}
					if(request.getParameter("testgroupID")!=null && !request.getParameter("testgroupID").equals("0")){
						tg.setTestgroupId(Integer.parseInt(request.getParameter("testgroupID")));
						resultVO.setMasterTestgroupTbl(tg);
					}
					if(request.getParameter("testID")!=null){
						MasterTestTbl mtl  = new MasterTestTbl();
						mtl.setTestId(Integer.parseInt(testID));
						resultVO.setMasterTestTbl(mtl);
					}
					if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
						epd.setEpisodeId(request.getParameter("episodeID"));
						resultVO.setEpisodeDetailsTbl(epd);
					}
					if(request.getParameter("uniqueID")!=null && !request.getParameter("uniqueID").equals("")){
						lt.setTestRenderedId(request.getParameter("uniqueID"));
					}
					if (request.getParameter("result" + i)!=null && !request.getParameter("result" + i).equals("")) {
						if (!resultVO.getNo_image().equals("")) {
							resultVO.setIsImageLoaded(true);
						}
						resultVO.setResult(request.getParameter("result" + i));
						
						resultVO.setComments(request.getParameter("comment" + i));
						resultVO.setGeneratedDate(new Date());
						resultVO.setGeneratedTime(new Date());
						if (request.getParameter("sensitiveResult" + i)!= null) {
							resultVO.setIsSensitiveResult(true);
						} else {
							resultVO.setIsSensitiveResult(false);
						}
						MasterTestTbl test					=	new MasterTestTbl();
						test.setTestId(Integer.parseInt(request.getParameter("test_ID"+i)));
						resultVO.setMasterTestTbl(test);
						if(testList!=null){
							if(testList.size()>0 && count<testList.size()){
								test_ren_id 				= 	testList.get(i).toString();
								count++;
							}
						}
						
						//new code to store normal,critical,abnormal
						if(request.getParameter("prefixtype1"+i) != null && !request.getParameter("prefixtype1"+i).equals("")){
							resultVO.setPrefixType1(request.getParameter("prefixtype1"+i));
						}
						LabTestTbl tst						=	new LabTestTbl();
						tst.setTestRenderedId(test_ren_id);
						resultVO.setLabTestTbl(tst);
						resultVO.setStatus("Pending");
						resultVO.setAuthorization(false);
						resultVO.setOnHold(false);
						resultVO.setDeAuthorization(false);
						resultVO.setGeneratedBy(user.getUserName());
						String id 							= 	util.getCurrentRunningNumber(1028,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && id!=""){
							resultVO.setResultId(id);
							flag							=	util.save(resultVO);
							if(flag){
								util.updateCurrentRunningNumber(1028,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								dao.getUpdateLabTestDetails(resultVO);
							}
						}
					}
					i++;
				}
			}
		}
		if (k > 0) {
			request.setAttribute("Message", "Result entered successfully");
		}
		if (flag) {
			request.setAttribute("Message", "Result entered successfully");
		}
		return mapping.findForward("savesuccess");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward displayResult(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			
			String test_grp_id 						= 	"";
			String test_id 							= 	"";
			String pat_id 							= 	"";
			String samp_id 							= 	"";
			String episodeID 						= 	"";
			String resultid							=	"";
			ArrayList testList						= 	new ArrayList();
			if(request.getParameter("tgrpID")!=null){
			  test_grp_id 							= 	request.getParameter("tgrpID");
			}
			if(request.getParameter("testID")!=null){
			  test_id 								= 	request.getParameter("testID");
			}
			if(request.getParameter("patientID")!=null){
			  pat_id 								= 	request.getParameter("patientID");
			}
			if(request.getParameter("sampleID")!=null){
			  samp_id 								= 	request.getParameter("sampleID");
			}
			if(request.getParameter("episodeID")!=null){
			  episodeID 							= 	request.getParameter("episodeID");
			}
			if(request.getParameter("resultid")!=null){
				resultid 							= 	request.getParameter("resultid");
			}
			testList 								= 	dao.showTestDetails(test_grp_id,test_id,pat_id,samp_id,episodeID,resultid);
		   request.setAttribute("ResultSaveList",testList);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	//End of Sample Result Entry
	//Start of result authorization
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return result entered list
	 * @throws Exception
	 */
	public ActionForward resultauthorisedsearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try {
			ArrayList resultAuthSearchList 				= 	new ArrayList();
			ArrayList resultEnteredList 				= 	new ArrayList();
			ArrayList resultAuthorisedList 				= 	new ArrayList();
			ArrayList resultUnAuthorisedList 			= 	new ArrayList();
			SampleCollectionSearchInputVO inputVO 		=	(SampleCollectionSearchInputVO) form;
			if (inputVO.getStatus().equalsIgnoreCase("ResultEntered")) {
				resultEnteredList 						= 	dao.resultauthorisedenteredsearch(inputVO);
				resultAuthSearchList 					= 	resultEnteredList;
			} else {
				if (inputVO.getStatus().equalsIgnoreCase("ResultAuthorised")) {
					resultAuthorisedList 				= 	dao.resultauthorised(inputVO);
				if (resultAuthorisedList.size() > 0)
					resultAuthSearchList 				= 	resultAuthorisedList;
				} else {
					if (inputVO	.getStatus().equalsIgnoreCase("ResultUnAuthorised")) {
						resultUnAuthorisedList 			= 	dao.resultunauthorised(inputVO);
						resultAuthSearchList 			= 	resultUnAuthorisedList;
					}
					if (inputVO.getStatus().equalsIgnoreCase("All")) {
						resultEnteredList 				=	dao.resultauthorisedenteredsearch(inputVO);
						resultAuthorisedList 			= 	dao.resultauthorised(inputVO);
						resultUnAuthorisedList 			= 	dao.resultunauthorised(inputVO);
						Iterator it 					= 	resultEnteredList.iterator();
						while (it.hasNext()) {
							LabResultTbl resultVO 		= 	(LabResultTbl) it.next();
							resultAuthSearchList.add(resultVO);
						}
						Iterator it1 					= 	resultAuthorisedList.iterator();
						while (it1.hasNext()) {
							LabResultTbl resultVO 		= 	(LabResultTbl) it1.next();
							resultAuthSearchList.add(resultVO);
						}
						Iterator it2 					= 	resultUnAuthorisedList.iterator();
						while (it2.hasNext()) {
							LabResultTbl resultVO 		= 	(LabResultTbl) it2.next();
							resultAuthSearchList.add(resultVO);
						}
					}
				}
			}
			request.setAttribute("searchCriteria", inputVO);
			if (resultAuthSearchList.size() != 0) {
				request.setAttribute("resultAuthSearchList", resultAuthSearchList);
			} else {
				request.setAttribute("empty", "empty");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward displayResultAuthorization(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String test_grp_id 						= 	"";
			String test_id 							= 	"";
			String pat_id 							= 	"";
			String samp_id 							= 	"";
			String episodeID 						= 	"";
			String resultid							=	"";
			String status							=	"";
			int age									=	0;
			Date  patient_dob                       =   null;
			String gender                           =   null;
			HttpSession testsess 					= 	request.getSession(true);
			ArrayList testList 						= 	new ArrayList();
			if(request.getParameter("tgrpID")!=null && !request.getParameter("tgrpID").equals("")){
			  test_grp_id 							= 	request.getParameter("tgrpID");
			}
			if(request.getParameter("testID")!=null  && !request.getParameter("testID").equals("")){
			  test_id 								= 	request.getParameter("testID");
			}
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			  pat_id 								= 	request.getParameter("patientID");
			}
			if(request.getParameter("sampleID")!=null && !request.getParameter("sampleID").equals("")){
			  samp_id 								= 	request.getParameter("sampleID");
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
			  episodeID 							= 	request.getParameter("episodeID");
			}
			if(request.getParameter("patientDOB")!=null && !request.getParameter("patientDOB").equals("") ){
				patient_dob                                 =   sdf1.parse(request.getParameter("patientDOB"));
			}
			if(request.getParameter("resultid")!=null){
				resultid 							= 	request.getParameter("resultid");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equalsIgnoreCase("")){
				status 								= 	request.getParameter("status");
			}
			if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
				String  ageArray[]							= 	request.getParameter("age").split(",");
				age 										=	Integer.parseInt(ageArray[0].toString());
			}
			
			if(request.getParameter("gender")!=null){
				gender 									= request.getParameter("gender");
			}
			testList 								= 	dao.getlabResultEntryDetais(pat_id,episodeID,samp_id,test_grp_id,test_id,resultid,age,gender,patient_dob);
			ArrayList test_List 					=	dao.testRenderedList(pat_id,samp_id,test_grp_id,test_id,episodeID);
			testsess.setAttribute("RenderList",test_List);
			if(status.equalsIgnoreCase("Pending")){
				ArrayList finalList =	new ArrayList();
				Iterator it =	testList.iterator();
				while(it.hasNext()){
					LabResultTbl lab=(LabResultTbl)it.next();
					lab.setAuthorization(true);
					finalList.add(lab);
				}
				request.setAttribute("ResultSaveList",finalList);
			}else{
				request.setAttribute("ResultSaveList",testList);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward displayResultAuthorizationForAuthorized(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String test_grp_id 						= 	"";
			String test_id 							= 	"";
			String pat_id 							= 	"";
			String samp_id 							= 	"";
			String episodeID 						= 	"";
			String resultid							=	"";
			String status							=	"";
			int age									=	0;
			Date  patient_dob                       =   null;
			String gender                           =   null;
			HttpSession testsess 					= 	request.getSession(true);
			ArrayList testList 						= 	new ArrayList();
			if(request.getParameter("tgrpID")!=null && !request.getParameter("tgrpID").equals("")){
			  test_grp_id 							= 	request.getParameter("tgrpID");
			}
			if(request.getParameter("testID")!=null  && !request.getParameter("testID").equals("")){
			  test_id 								= 	request.getParameter("testID");
			}
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			  pat_id 								= 	request.getParameter("patientID");
			}
			if(request.getParameter("sampleID")!=null && !request.getParameter("sampleID").equals("")){
			  samp_id 								= 	request.getParameter("sampleID");
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
			  episodeID 							= 	request.getParameter("episodeID");
			}
			if(request.getParameter("patientDOB")!=null && !request.getParameter("patientDOB").equals("") ){
				patient_dob                                 =   sdf1.parse(request.getParameter("patientDOB"));
			}
			
			if(request.getParameter("resultid")!=null){
				resultid 							= 	request.getParameter("resultid");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equalsIgnoreCase("")){
				status 								= 	request.getParameter("status");
			}
			if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
				String  ageArray[]							= 	request.getParameter("age").split(",");
				age 										=	Integer.parseInt(ageArray[0].toString());
			}
			
			if(request.getParameter("gender")!=null){
				gender 									= request.getParameter("gender");
			}
			testList 								= 	dao.displayResultAuthorizationForAuthorized(pat_id,episodeID,samp_id,test_grp_id,test_id,resultid,age,gender,patient_dob);
			ArrayList test_List 					=	dao.testRenderedList(pat_id,samp_id,test_grp_id,test_id,episodeID);
			testsess.setAttribute("RenderList",test_List);
			if(status.equalsIgnoreCase("Pending")){
				ArrayList finalList =	new ArrayList();
				Iterator it =	testList.iterator();
				while(it.hasNext()){
					LabResultTbl lab=(LabResultTbl)it.next();
					lab.setAuthorization(true);
					finalList.add(lab);
				}
				request.setAttribute("ResultSaveList",finalList);
			}else{
				request.setAttribute("ResultSaveList",testList);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward displayResultUnAuthorizationForAuthorized(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String test_grp_id 						= 	"";
			String test_id 							= 	"";
			String pat_id 							= 	"";
			String samp_id 							= 	"";
			String episodeID 						= 	"";
			String resultid							=	"";
			String status							=	"";
			int age									=	0;
			Date  patient_dob                       =   null;
			String gender                           =   null;
			HttpSession testsess 					= 	request.getSession(true);
			ArrayList testList 						= 	new ArrayList();
			if(request.getParameter("tgrpID")!=null && !request.getParameter("tgrpID").equals("")){
			  test_grp_id 							= 	request.getParameter("tgrpID");
			}
			if(request.getParameter("testID")!=null  && !request.getParameter("testID").equals("")){
			  test_id 								= 	request.getParameter("testID");
			}
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			  pat_id 								= 	request.getParameter("patientID");
			}
			if(request.getParameter("sampleID")!=null && !request.getParameter("sampleID").equals("")){
			  samp_id 								= 	request.getParameter("sampleID");
			}
			if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
			  episodeID 							= 	request.getParameter("episodeID");
			}
			if(request.getParameter("patientDOB")!=null && !request.getParameter("patientDOB").equals("") ){
				patient_dob                                 =   sdf1.parse(request.getParameter("patientDOB"));
			}
			if(request.getParameter("resultid")!=null){
				resultid 							= 	request.getParameter("resultid");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equalsIgnoreCase("")){
				status 								= 	request.getParameter("status");
			}
			if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
				String  ageArray[]							= 	request.getParameter("age").split(",");
				age 										=	Integer.parseInt(ageArray[0].toString());
			}
			
			if(request.getParameter("gender")!=null){
				gender 									= request.getParameter("gender");
			}
			testList 								= 	dao.displayResultUnAuthorizationForAuthorized(pat_id,episodeID,samp_id,test_grp_id,test_id,resultid,age,gender,patient_dob);
			ArrayList test_List 					=	dao.testRenderedList(pat_id,samp_id,test_grp_id,test_id,episodeID);
			testsess.setAttribute("RenderList",test_List);
			if(status.equalsIgnoreCase("Pending")){
				ArrayList finalList =	new ArrayList();
				Iterator it =	testList.iterator();
				while(it.hasNext()){
					LabResultTbl lab=(LabResultTbl)it.next();
					lab.setAuthorization(true);
					finalList.add(lab);
				}
				request.setAttribute("ResultSaveList",finalList);
			}else{
				request.setAttribute("ResultSaveList",testList);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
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
	public ActionForward resultAuthorisedSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			ArrayList list 								= 	new ArrayList();
			HttpSession session 						= 	request.getSession(false);
			boolean authorise = false, deauthorise = false,reverified	= false;
			ArrayList testrenList 						= 	new ArrayList();
			if(session.getAttribute("RenderList")!=null){
				testrenList 							= 	(ArrayList)session.getAttribute("RenderList");
			}
			int i = 0,count=0;
			String test_ren_id 							=	"";
			boolean flag 								= 	false;
			if (session.getAttribute("resultAuthSearchList") != null) {
				list 									= 	(ArrayList) session.getAttribute("resultAuthSearchList");
				if (list.size() > 0) {
					Iterator it 						= 	list.iterator();
					while (it.hasNext()) {
						LabResultTbl resultVO 			= 	(LabResultTbl) it.next();
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("result"+i)!=null && !request.getParameter("result"+i).equals("")){
								resultVO.setResult(request.getParameter("result"+i));
							}
							resultVO.setAuthorizedBy(request.getParameter("authoriseBy"));
							resultVO.setFinalComments(request.getParameter("comment"));
							if(request.getParameter("auth1"+i).equals("authorize")){
								authorise 					= 	true;
								deauthorise 				= 	false;
								resultVO.setStatus("Authorised");
							}else if(request.getParameter("auth1"+i).equals("ReVerification")){
								reverified 					= 	true;
								resultVO.setStatus("ReVerification");
								dao.updateLabSampleAck(resultVO);
							}else{
								deauthorise 				= 	true;
								authorise 					= 	false;
								resultVO.setStatus("De-Authorised");
							}
							if(request.getParameter("resultID"+i)!=null){
								resultVO.setResultId(request.getParameter("resultID"+i));
							}
							resultVO.setAuthorization(authorise);
							resultVO.setDeAuthorization(deauthorise);
							resultVO.setReVerification(reverified);
							if(testrenList!=null){
								if(testrenList.size()>0 && count<testrenList.size()){
									test_ren_id 			= 	testrenList.get(i).toString();
									count++;
								}
							}	
							flag 							= 	util.update(resultVO);//dao.insertResultAuthDb(resultVO);
							LabTestTbl test					=	dao.getTestDetails(test_ren_id);
							if(test!=null){
								test.setResultFlag(true);
							}
							util.update(test);
							i++;
						}
					}
				}
			}
			if(flag == true  && authorise ==  true){
				request.setAttribute("Message","Result Authorized successfully ");
				request.setAttribute("resetPage","resetPage");
			}
			if(flag == true && deauthorise == true){
				request.setAttribute("Message","Result De-Authorized successfully ");
				request.setAttribute("resetPage","resetPage");
			}
			if(flag == true && reverified == true){
				request.setAttribute("Message"," Result sent to Reverification successfully ");
				request.setAttribute("resetPage","resetPage");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward printresultsearch(	ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try {
			ArrayList printResultList = new ArrayList();
			SampleCollectionSearchInputVO inputVO =	(SampleCollectionSearchInputVO) form;
			printResultList = dao.printresultsearch(inputVO);
			
			request.setAttribute("searchCriteria", inputVO);
			if (printResultList.size() != 0) {
				request.setAttribute("printResultList", printResultList);
			} else {
				request.setAttribute("empty", "empty");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward delete(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			dao.delete(request.getParameter("path"));
			request.setAttribute("status", "Image Deleted Successfully");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			request.setAttribute("status", "Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward samplePrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
			SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			HttpSession session 	= 	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String patientId		=	"";
			String episodeId		=	"";
			String sampleId			=	"";
			String testGroupId		=	"";
			String testId			=	"";
			String resultId			=	"";
			int age					=	0;
			String gender			=	"";
			Date patientDob			=	null;
			int printCount			=	0;
					
			if(request.getParameter("pCount")!=null && !request.getParameter("pCount").equals("")){
				printCount	=	Integer.parseInt(request.getParameter("pCount"));
				
			}
			if(request.getParameter("PrpatId")!=null && !request.getParameter("PrpatId").equals("")){
				patientId	=	request.getParameter("PrpatId");
			}
			if(request.getParameter("PrEpisodeIdd")!=null && !request.getParameter("PrEpisodeIdd").equals("")){
				episodeId	=	request.getParameter("PrEpisodeIdd");
			}
			if(request.getParameter("PrSampleId")!=null && !request.getParameter("PrSampleId").equals("")){
				sampleId	=	request.getParameter("PrSampleId");
			}
			if(request.getParameter("PrTestGroupId")!=null && !request.getParameter("PrTestGroupId").equals("")){
				testGroupId	=	request.getParameter("PrTestGroupId");
			}
			if(request.getParameter("PrTestId")!=null && !request.getParameter("PrTestId").equals("")){
				testId	=	request.getParameter("PrTestId");
			}
			if(request.getParameter("PrResultid")!=null && !request.getParameter("PrResultid").equals("")){
				resultId	=	request.getParameter("PrResultid");
			}
			
			if(request.getParameter("PrAge")!=null && !request.getParameter("PrAge").equals("")){
				String  ageArray[]		= 	request.getParameter("PrAge").split(",");
				age 					=	Integer.parseInt(ageArray[0].toString());
			}
			if(request.getParameter("PrGender")!=null && !request.getParameter("PrGender").equals("")){
				gender	=	request.getParameter("PrGender");
				
			}
			if(request.getParameter("PrPatientDOB")!=null){
				try {
					patientDob	=	sdf.parse(request.getParameter("PrPatientDOB"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
			
			 if(printCount == 0){
				   printCount++;
			 }else{
				   printCount++;
			 }
			 dao.updatePrintCount(printCount,sampleId);
			
			ArrayList list= dao.getPatientPrintDetails(patientId,episodeId,sampleId,testGroupId,testId,resultId,age,gender,patientDob);
			
			Iterator it				=	list.iterator();
			String patId="";
			String patName="";
			String episodeid="";
			String testName="";
			String uom="--";
			String quResult="";
			String deptName="";
			String genderDesc="";
			String dob="";
			String sampleDate="";
			String authDate="";
			String refDr="";
			String consDr="";
			String finalComents="";
			String sampleTimeCollection="";
			String authTime="";
			Date currentDateTime	=	new Date();
			String resultType="";
			String tempData="";
			String testGroupname="";
			String hodName="";
			String ResultEnteredBy="";
			String methodolgy	="";
			String dateOfAck	="";
			byte[] hodSignature	=	null;
			
			Document document 		=	 new Document(PageSize.A4, 50, 50, 30, 30);
			
			int i 	=	1;
			while(it.hasNext()) {
				ArrayList diag	= null;
				
				
					
					String fName="";
					String lName="";
					String testResult="";
					LabResultTbl resultVO= (LabResultTbl)it.next();
					//authorization time
					authDate=sdf1.format(resultVO.getGeneratedDate());
					authTime=sdf2.format(resultVO.getGeneratedDate());
					if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
						resultType=resultVO.getMasterTestParametersTbl().getResultType();
					}
					if(resultVO.getMasterTestTbl()!=null){
						testName=resultVO.getMasterTestTbl().getTestDesc();
					}
					if(resultVO.getResult()!=null && !resultVO.getResult().equals("")){
						tempData=resultVO.getResult();
					}
					if(resultVO.getResult()!=null && !resultVO.getResult().equals("")){
						quResult=resultVO.getResult();
					}
					
					if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
						uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
					}
					if(resultVO.getPrefixType1()!=null && !resultVO.getPrefixType1().equals("")){
						testResult	=	resultVO.getPrefixType1();
						
					}
					if(resultVO.getMasterMethodologySpTbl()!=null && resultVO.getMasterMethodologySpTbl().getMethodologySpDesc()!=null && !resultVO.getMasterMethodologySpTbl().getMethodologySpDesc().equals("")){
						methodolgy	=	resultVO.getMasterMethodologySpTbl().getMethodologySpDesc();
						
					}
					if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getDateOfAck()!=null){
						dateOfAck	=	sdf3.format(resultVO.getLabSampleTbl().getDateOfAck());
						
					}
					diag	= resultVO.getParamValuesList();
					if(i==1){
						if(resultVO.getPatientDetailsTbl()!=null){
							patId=resultVO.getPatientDetailsTbl().getPatientId();
							if(resultVO.getPatientDetailsTbl().getFirstName()!=null && !resultVO.getPatientDetailsTbl().getFirstName().equals("")){
								fName	=	resultVO.getPatientDetailsTbl().getFirstName();
							}
							if( resultVO.getPatientDetailsTbl().getLastName()!=null &&  !resultVO.getPatientDetailsTbl().getLastName().equals("")){
								lName	=	 resultVO.getPatientDetailsTbl().getLastName();
							}
							patName	=	fName+" "+lName;
							if(resultVO.getPatientDetailsTbl().getDob()!=null){
								dob=util.convertDatetoAge(sdf.format(resultVO.getPatientDetailsTbl().getDob()));
							}
							if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
								genderDesc=resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
							}
						}
						if(resultVO.getFinalComments()!=null){
							finalComents	=	resultVO.getFinalComments();
						}
						if(resultVO.getGeneratedBy()!=null && !resultVO.getGeneratedBy().equals("")){
							ResultEnteredBy	=	resultVO.getGeneratedBy();
						}
						
						if(resultVO.getEpisodeDetailsTbl()!=null && resultVO.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl()!=null){
							if(resultVO.getEpisodeDetailsTbl().getPrimaryEmpDetailsTbl().getDigitalSignature() != null){
				                
								
							}
			                
					    }
						if(resultVO.getEpisodeDetailsTbl()!=null){
							episodeid=resultVO.getEpisodeDetailsTbl().getEpisodeId();
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								consDr=resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if(resultVO.getEpisodeDetailsTbl().getRefDoctor()!=null){
								refDr=resultVO.getEpisodeDetailsTbl().getRefDoctor();
							}
						}
						if(resultVO.getLabTestTbl() != null && resultVO.getLabTestTbl().getMasterDepartmentTbl() !=null && resultVO.getLabTestTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null){
							deptName=resultVO.getLabTestTbl().getMasterDepartmentTbl().getDepartmentDesc();
							resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl().getFirstName();
						}
						if(resultVO.getLabTestTbl() != null && resultVO.getLabTestTbl().getMasterDepartmentTbl() !=null && resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl()!=null &&  resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl().getFirstName()!=null &&  !resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl().getFirstName().equals("")){
							hodName	=	resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl().getFirstName();
							hodSignature	=	resultVO.getLabTestTbl().getMasterDepartmentTbl().getEmpDetailsTbl().getDigitalSignature();
							
						}
						if(resultVO.getLabSampleTbl()!=null){
							sampleId=resultVO.getLabSampleTbl().getSampleId();
							sampleDate=sdf1.format(resultVO.getLabSampleTbl().getDateOfCollection());
							sampleTimeCollection=sdf2.format(resultVO.getLabSampleTbl().getTimeOfCollection());
						}
						if(resultVO.getMasterTestTbl()!=null){
						}
						
						if(resultVO.getMasterTestgroupTbl()!=null){
							testGroupname=resultVO.getMasterTestgroupTbl().getTestGroupDesc();
							//testGroupId=Integer.parseInt(resultVO.getMasterTestgroupTbl().getTestgroupId());
						} 
						
				String str 				=	 request.getRealPath("/");
				str 					=	 str+"/Prints/labPrint"+patId+".pdf";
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
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
				if(deptName!=null && !deptName.equals("")){
					Paragraph pForm			=	new Paragraph("Department of "+deptName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			        pForm.setAlignment(Paragraph.ALIGN_CENTER);
			        document.add(pForm);
			        document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
				}
				
				 float[] widths={0.28f,0.35f,0.25f,0.35f};
			        PdfPTable table = new PdfPTable(widths);
			        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			        table.setWidthPercentage(100);
			        Paragraph a1 = new Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a2 =new  Paragraph(":"+patId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a3 = new Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a4 =new  Paragraph(":"+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(a1);
					table.addCell(a2);
					table.addCell(a3);
					table.addCell(a4);
					Paragraph b1 =new  Paragraph("Episode ID",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b2 =new  Paragraph(":"+episodeid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b3 =new  Paragraph("Gender",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b4 =new  Paragraph(":"+genderDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(b1);
					table.addCell(b2);
					table.addCell(b3);
					table.addCell(b4);
					Paragraph c1 =new  Paragraph("Age",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c2 =new  Paragraph(":"+dob,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c3 =new  Paragraph("Received On",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c4 =new  Paragraph(":"+sampleDate+" "+sampleTimeCollection,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(c1);
					table.addCell(c2);
					table.addCell(c3);
					table.addCell(c4);
					Paragraph d1 = new Paragraph("Sample ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d2 =new  Paragraph(":"+sampleId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d3 =new  Paragraph("Reported On",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d4 =new  Paragraph(":"+authDate+" "+authTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(d1);
					table.addCell(d2);
					table.addCell(d3);
					table.addCell(d4);
					Paragraph e1 =new  Paragraph("Refering Dr",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e2 =new  Paragraph(":"+refDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e3 =new  Paragraph("Printed On",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e4 =new  Paragraph(":"+sdf1.format(currentDateTime)+" "+sdf2.format(currentDateTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(e1);
					table.addCell(e2);
					table.addCell(e3);
					table.addCell(e4);
					Paragraph f1 =new  Paragraph("Consultant Dr",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph f2 =new  Paragraph(":"+consDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph f3 =new  Paragraph("Registered",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph f4 =new  Paragraph(":"+dateOfAck,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(f1);
					table.addCell(f2);
					table.addCell(f3);
					table.addCell(f4);
					document.add(table);
					document.add(new Paragraph("______________________________________________________________________"));
					float[] width={0.30f,0.30f,0.30f,0.40f};
					PdfPTable table1 = new PdfPTable(width);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					Paragraph k1 = new Paragraph("Tests",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.UNDERLINE,Color.BLACK));
					Paragraph k2 = new Paragraph("Results",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.UNDERLINE,Color.BLACK));
					Paragraph k3 = new Paragraph("Units",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.UNDERLINE,Color.BLACK));
					Paragraph k4 = new Paragraph("Reference Range",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.UNDERLINE,Color.BLACK));
					table1.addCell(k1);
					table1.addCell(k2);
					table1.addCell(k3);
					table1.addCell(k4);
					document.add(table1);
					
					if(!testGroupname.equals("")){
						document.add(new Paragraph("\n"));
						Paragraph pForm1			=	new Paragraph(""+testGroupname ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.UNDERLINE,Color.BLACK));
						pForm1.setAlignment(Paragraph.ALIGN_LEFT);
				        document.add(pForm1);
					}
					document.add(new Paragraph("\n"));
				}	
				if(resultType.equalsIgnoreCase("Value")){
					
					if(diag!=null && diag.size()>0 ){
						float[] widthsDR={0.30f,0.30f,0.30f,0.40f};
						PdfPTable table1 = new PdfPTable(widthsDR);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						Paragraph h1 = new Paragraph(testName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph h2 = new Paragraph(quResult,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph h3 = new Paragraph(uom,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table1.addCell(h1);
						table1.addCell(h2);
						table1.addCell(h3);
						Iterator itd = diag.iterator();
						float[] widthsInner3={0.01f,0.03f};
						PdfPTable table3 = new PdfPTable(widthsInner3);
						table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table3.setWidthPercentage(100);
						while(itd.hasNext()){
							ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
							Paragraph i1	=	null;
							if(testResult.equals("H") || testResult.equals("L")){
								 i1 = new Paragraph(testResult+" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							}else{
								 i1 = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							}
							Paragraph i2 = new Paragraph("("+paramObj.getValue1()+"-"+paramObj.getValue2()+")",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							table3.addCell(i1);
							table3.addCell(i2);
						} 
						table1.addCell(table3);
						document.add(table1);
					}
				}else if(resultType.equalsIgnoreCase("Fixed")){
					
					float[] widthsDR={0.30f,0.30f,0.30f,0.40f};
					PdfPTable table1 = new PdfPTable(widthsDR);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					Paragraph h1 = new Paragraph(testName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph h2 = new Paragraph(quResult,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table1.addCell(h1);
					table1.addCell(h2);
					table1.addCell("---");
					table1.addCell("---");
					document.add(table1);
				}else{
					
					float[] widthsDR={0.30f,0.30f,0.30f,0.40f};
					PdfPTable table4 = new PdfPTable(widthsDR);
					table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table4.setWidthPercentage(100);
					Paragraph n1 = new Paragraph(testName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph n2 = new Paragraph(tempData.replace("&nbsp;","").replaceAll("<br>","\n"),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table4.addCell(n1);
					table4.addCell(n2);
					table4.addCell("---");
					table4.addCell("---");
					document.add(table4);
					
				}
				
				i++;
			}	
				document.add(new Paragraph("\n"));
				float[] width7={0.3f};
				PdfPTable table8 = new PdfPTable(width7);
				table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table8.setWidthPercentage(100);
				Paragraph paraMethology =new  Paragraph("Methodology : "+methodolgy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				paraMethology.setAlignment(Paragraph.ALIGN_LEFT);
				table8.addCell(paraMethology);
				document.add(table8);
				document.add(new Paragraph("\n"));
								
				float[] width={0.3f,0.85f,0.3f};
				PdfPTable table4 = new PdfPTable(width);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				Paragraph j1 =new  Paragraph("Comments :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph j2 =new  Paragraph(finalComents,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph j3 =new  Paragraph("Signature",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table4.addCell(j1);
				table4.addCell(j2);
				table4.addCell(j3);
				document.add(table4);
				document.add(new Paragraph("\n"));							
				if(hodSignature != null){
					try{
						Image qrimg	    					=	Image.getInstance(hodSignature);
						qrimg.setAlignment(Image.RIGHT);
						float[] widths123						=	{0.3f,0.3f,0.3f,0.2f};
					
						PdfPTable table5 					= 	new PdfPTable(widths123);
						table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table5.setWidthPercentage(100);
						table5.addCell("Authorized By :");
						table5.addCell(""+ResultEnteredBy);
						table5.addCell("");
						table5.addCell(qrimg);
						
						table5.addCell("");
						table5.addCell("");
						table5.addCell("");
						Paragraph n1 =new  Paragraph("This is digitally Signed By "+hodName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table5.addCell(n1);
						document.add(table5);
					}catch(Exception e){
						e.printStackTrace();
					}
				}
				String username			=	(user.getEmpDetailsTbl().getEmpCode());
				                                 
				if(printCount>1){
					float[] width2={0.3f};
					PdfPTable table6 = new PdfPTable(width2);
					table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table6.setWidthPercentage(100);
					Paragraph l1 =new  Paragraph("Printed By :"+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph k1 =new  Paragraph("Duplicate prints :"+(printCount-1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table6.addCell(l1);
					table6.addCell(k1);
					document.add(table6);
				}
		        document.close();
		        response.setContentType("APPLICATION/pdf");
				request.setAttribute("printFormId",patId);
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
					e.printStackTrace();
				}
				return mapping.findForward("success");
			}
}