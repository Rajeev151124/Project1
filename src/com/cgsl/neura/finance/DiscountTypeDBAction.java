package com.cgsl.neura.finance;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDiscountTypeTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.RtDiscountServiceDetailsTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})

public class DiscountTypeDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(DiscountTypeDBAction.class);
	DiscountTypeDao pDao = new DiscountTypeDao();
	
	Utility util		=	Utility.getInstance();
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {

		String success	=	"";
		try{
			ArrayList<DiscountServiceDetailsTbl> 			list		= 	new ArrayList<DiscountServiceDetailsTbl>();
			ArrayList<PatientPaymentApportionmentTbl>		appList		=	new ArrayList<PatientPaymentApportionmentTbl>();
			Hashtable<String, ArrayList<String>> ht  = new  Hashtable<String,ArrayList<String>>();
			

			String patId    	=  	request.getParameter("patientId");	
			String epiId    	=  	request.getParameter("episodeId");
			String episodeType 	=  	pDao.selectEpisodeType(patId, epiId);
			String payer	=	"";
			String cusAcGrp	=	"";
			EpisodePayerPlanTbl  epPlan=util.getActivePayerPlanForPatient(patId, epiId);
			if(epPlan!=null){
				payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
				cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
			}
			String discId		=	request.getParameter("discount");
			//code for billhead wise discount
			ht	=	pDao.getDiscountList(patId,epiId,payer);
			request.setAttribute("ht", ht);
			request.setAttribute("episodeType", episodeType);
			
			if(episodeType.equalsIgnoreCase("opd")|| episodeType.equalsIgnoreCase("proc")||episodeType.equalsIgnoreCase("diag")||episodeType.equalsIgnoreCase("hlck")){
				appList		=	pDao.getPatientApportionmentList(patId, epiId);
			}else{ 
				appList		=	util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", epiId);
			}
			
			if(patId != null && !patId.equals("") && epiId != null && !epiId.equals("")){
				if(appList.size()>0){
					list	=	pDao.getDataFromApportionmentTbl(appList, episodeType);
				}else{
					if(episodeType.equalsIgnoreCase("rtd")){
						RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", epiId, "cancelPackageFlag","0");
						if(rtPack!=null){   //for ipd package patients 
							ArrayList<EpisodeServiceRenderedTbl> epi	=	util.getTotalRtdPackageService(rtPack);

								list	=	pDao.getDataFromEpisodeServiceList(epi);
						}else{
							list = pDao.selectFromDb(patId,epiId);
							Integer patientTypeId = pDao.getPatientType(patId);
							String  cardTypeId    = pDao.getCardTypeId(patId);
							
							request.setAttribute("patientTypeId", patientTypeId);
							request.setAttribute("cardTypeId", cardTypeId);
							
						}
					}else{

						ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = pDao.getIpdPackageHdrList(epiId);
						if(ipPackHdrList!=null && ipPackHdrList.size()>0){   //for ipd package patients 
							ArrayList<EpisodeServiceRenderedTbl> epi	=	util.getTotalIpdPackageService(ipPackHdrList);
							list	=	pDao.getDataFromEpisodeServiceList(epi);
						}else{
							list = pDao.selectFromDb(patId,epiId);
							Integer patientTypeId = pDao.getPatientType(patId);
							String cardTypeId  	= pDao.getCardTypeId(patId);
							
							request.setAttribute("patientTypeId", patientTypeId);
							request.setAttribute("cardTypeId", cardTypeId);
							
						}
					}
					
				}
				success = "success";		 			
			}else if(discId != null && !discId.equals("") ){
				list = pDao.fetchDataFromDB(discId);
				success = "discount";		 			
			}else {
				success = "failure";
			}
			DiscountServiceDetailsTbl  dvo 	= 	null;
			if (list.size() != 0) {
				request.setAttribute("list", list);			
				Iterator listit = list.iterator();
				while(listit.hasNext()){
					dvo = (DiscountServiceDetailsTbl)listit.next();
					if(request.getAttribute("list1") == null) {
						request.setAttribute("list1", dvo);
						request.setAttribute("DiscountON",dvo.getDiscountOn());
					}else {
						break;
					}
					//flag = true;
				}
				request.setAttribute("SearchBy",success);
			} else {	
				request.setAttribute("status","There is No Record With This Search Criteria");
			}
			Iterator itr = list.iterator();
			while (itr.hasNext()) {
				DiscountServiceDetailsTbl discount = (DiscountServiceDetailsTbl)itr.next();	
				request.setAttribute("list1", discount);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}		
		return mapping.findForward(success);
	}
	
	//for post bill discount Search
	public ActionForward postBillSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)){
				
				ArrayList<PatientPaymentHeaderTbl> postBillList = new ArrayList<PatientPaymentHeaderTbl>();
				PatientPaymentHeaderTbl pay	= new  PatientPaymentHeaderTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new EpisodeDetailsTbl();
				String patientId		=	"";
				String episodeId		=	"";
				String billType = "";
				
				if(request.getParameter("billType")!= null && !request.getParameter("billType").equals("")){
					billType = request.getParameter("billType");
				}
				
				if(request.getParameter("patientId2")!=null && !request.getParameter("patientId2").equals("")){
					patientId		=	request.getParameter("patientId2");
					pat.setPatientId(patientId);
					pay.setPatientDetailsTbl(pat);
				}
				
				if(request.getParameter("episodeId2")!=null && !request.getParameter("episodeId2").equals("")){
					episodeId		=	request.getParameter("episodeId2");
					epi.setEpisodeId(episodeId);
					pay.setEpisodeDetailsTbl(epi);
				}
				
				postBillList = pDao.getClosedBillAmount(pay);
				
				if(postBillList!= null && postBillList.size()>0){
					request.setAttribute("list2", postBillList);
					request.setAttribute("billType", billType);
					
				}else{
					request.setAttribute("status", "No Record With The Search Criteria");
				}
			}else{
				request.setAttribute("status","failure");
			}
		}catch(Exception e){
			
		}
		return mapping.findForward("success");
	}
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {		
		
		Utility util 			= 	Utility.getInstance();
		ArrayList a2 			= 	new ArrayList();	
		boolean flag2           =   false;
		int totRows 			= 	0;
		ArrayList serList 		= 	new ArrayList();
		boolean updFlag 		= 	false;
		String id               =   "";
		EpisodeServiceRenderedTbl desrVO 	= 	new EpisodeServiceRenderedTbl();
		HttpSession session		=	request.getSession(false);
		int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				
				if(request.getParameter("allow").equalsIgnoreCase("TotalBillAmount")) {				
					DiscountServiceDetailsTbl divo 	= 	new DiscountServiceDetailsTbl();
					DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
					String patientId 		= 	request.getParameter("patientId");
					PatientDetailsTbl pat 	=	new PatientDetailsTbl();
					pat.setPatientId(patientId);
					discvo.setPatientDetailsTbl(pat);
					
							// saving code
							String genBy				=	user.getUserName()+"-";
							if(user.getEmpDetailsTbl()!=null){
								genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
							}
							
							discvo.setGeneratedBy(genBy);
							Date date				=	new Date();					
							Calendar cal 			= 	Calendar.getInstance();
							discvo.setGeneratedDate(date);
							discvo.setGeneratedTime(cal.getTime());
							double discAmt1 		=	Double.parseDouble(request.getParameter("discAmt"));					
							
							double pdisc1 			=   Double.parseDouble(request.getParameter("pdisc"));				
							String authorised 		= 	request.getParameter("authorizedby");
							String remarks 			= 	request.getParameter("remarks");
							discvo.setTotalDiscountAmount(discAmt1);				
							discvo.setAuthorisedBy(authorised);
							discvo.setRemarks(remarks);
							discvo.setIsMultipleDiscount((byte)0);			
							String episodeId 		= 	request.getParameter("episodeId");	
							EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
							epi.setEpisodeId(episodeId);
							discvo.setEpisodeDetailsTbl(epi);
						    discvo.setDiscountOn("TBA");
						    discvo.setBillFlag("prebill");
							id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
							discvo.setDiscountId(id);	
							boolean flag  			= 	pDao.insertintoDischeader(discvo);
							if(flag) {
								util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);						
							}
							divo.setDiscountHeaderTbl(discvo);
							divo.setDiscountAmount(discAmt1);
							divo.setDiscountPercentage(pdisc1);
							divo.setDiscountOn("TBA");
							pDao.insertintodiscService(divo);
							desrVO.setDiscountHeaderTbl(discvo);
							desrVO.setDiscountFlag((byte)1);
							serList 				= 	util.getServiceList(patientId,episodeId);
							Integer s 				=	0;
		                    for(int i=0; i<serList.size();i++) {
		                    	 s 					= 	(Integer)serList.get(i);
								 pDao.updateServiceRenderedTable(s,desrVO);
		                    }
							request.setAttribute("status","Saved Successfully with id:-"+id);
						
				}else { // for Service wise discount 	
					if(request.getParameter("tablelength1")!=null && !request.getParameter("tablelength1").equals("")){
							totRows 	= 	Integer.parseInt(request.getParameter("tablelength1"));
							
					}
					
					DiscountHeaderTbl discvo 		=	new DiscountHeaderTbl();
					String patientId 				= 	request.getParameter("patientId");
					PatientDetailsTbl pat 			= 	new PatientDetailsTbl();
					pat.setPatientId(patientId);
					discvo.setPatientDetailsTbl(pat);
					
							// saving code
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
							discvo.setGeneratedBy(genBy);
							Date date				=	new Date();					
							Calendar cal 			= 	Calendar.getInstance();
							discvo.setGeneratedDate(date);
							discvo.setGeneratedTime(cal.getTime());
							double discAmt1 =Double.parseDouble(request.getParameter("dtotal"));
							discvo.setTotalDiscountAmount(discAmt1);
							String episodeId 		= 	request.getParameter("episodeId");	
							EpisodeDetailsTbl epi 	= 	new EpisodeDetailsTbl();
							epi.setEpisodeId(episodeId);
							discvo.setEpisodeDetailsTbl(epi);
							String authorised 		= 	request.getParameter("authorizedby");
							String remarks 			= 	request.getParameter("remarks");
							discvo.setIsMultipleDiscount((byte)1);
							discvo.setAuthorisedBy(authorised);
							discvo.setRemarks(remarks);					
							discvo.setDiscountOn("SDS");
							discvo.setBillFlag("prebill");
							id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
							discvo.setDiscountId(id);	
							boolean flag = pDao.insertintoDischeader(discvo);	
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							if(flag) {
								request.setAttribute("status", "Saved Sucessfully "+id);	
							}
							serList = util.getServiceList(patientId,episodeId);					
							if(flag) {	
								EpisodeServiceRenderedTbl desrVO1 	= 	new EpisodeServiceRenderedTbl();
								for(int i =1; i<=totRows; i++) {
									DiscountServiceDetailsTbl cc 		= 	new DiscountServiceDetailsTbl();						
											
									cc.setDiscountHeaderTbl(discvo);
									if(request.getParameter("discType"+i)!=null && !request.getParameter("discType"+i).equalsIgnoreCase("")){
										MasterDiscountTypeTbl  disType = new MasterDiscountTypeTbl();
										disType.setDiscountTypeId(Integer.parseInt(request.getParameter("discType"+i)));
										cc.setMasterDiscountTypeTbl(disType);
									}
									if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equalsIgnoreCase("")){
										MasterMaterialGroupSpTbl	group	= new MasterMaterialGroupSpTbl();
										group.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroup"+i)));
									}
									if(request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equalsIgnoreCase("")){
										MasterDepartmentTbl  dept1    = new MasterDepartmentTbl();
										dept1.setDeptId(Integer.parseInt(request.getParameter("department"+i)));
										cc.setMasterDepartmentTbl(dept1);
									}
									if(request.getParameter("serName"+i)!=null && !request.getParameter("serName"+i).equalsIgnoreCase("")){
										MsMatServiceHeaderSpTbl	service	=	new MsMatServiceHeaderSpTbl();
										service.setMaterialServiceSpId(request.getParameter("serName"+i));
										cc.setMsMatServiceHeaderSpTbl(service);
										
									}
									if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equalsIgnoreCase("")){
										cc.setDiscountAmount(Double.parseDouble(request.getParameter("discAmt"+i)));
									}
									if(request.getParameter("pdisc"+i)!=null && !request.getParameter("pdisc"+i).equalsIgnoreCase("")){
										cc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
									}
									if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equalsIgnoreCase("") && request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equalsIgnoreCase("") && request.getParameter("serName"+i)!=null && !request.getParameter("serName"+i).equalsIgnoreCase("")){
										cc.setDiscountOn("SR");
									}else if(request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equalsIgnoreCase("") && request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equalsIgnoreCase("")){
										cc.setDiscountOn("DT");
									}else if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equalsIgnoreCase("")){
										cc.setDiscountOn("SG");
									}
									desrVO1.setDiscountFlag((byte)1);
									desrVO1.setDiscountHeaderTbl(discvo);						 	
									a2.add(cc);					  
									if(!updFlag){
										updFlag = pDao.updateServRenderedTable(serList,desrVO1);
									}					   
								}
								flag2 = pDao.insertIntoDb(a2);
								
							} 	// End of saving Code
					
					if(flag2) {				
						request.setAttribute("status", "Saved Sucessfully "+id);				
					}else{
						request.setAttribute("status", "Saving Failed "+id);
					}
				} //end of radio button else
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward saveDiscount(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {		
		
		Utility util 			= 	Utility.getInstance();
		boolean flag2           =   false;
		int noServices 			= 	0;
		ArrayList serList 		= 	new ArrayList();
		boolean updFlag 		= 	false;
		String id               =   "";
		String patientId		=	"";
		String episodeId		=	"";
		Double bhDiscount 		= 	0.00;
		Double bhDiscAmount 	= 	0.00;
		Double bhDiscPer 		= 	0.00;
		HttpSession session		=	request.getSession(false);
		int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				synchronized (this) {
					if(request.getParameter("allow").equalsIgnoreCase("TotalBillAmount")) {				
						DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
						patientId 				= 	request.getParameter("patientId");
						PatientDetailsTbl pat 	=	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						discvo.setPatientDetailsTbl(pat);
						String genBy				=	user.getUserName()+"-";
						if(user.getEmpDetailsTbl()!=null){
							genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
					
						discvo.setGeneratedBy(genBy);
						Date date				=	new Date();					
						Calendar cal 			= 	Calendar.getInstance();
						discvo.setGeneratedDate(date);
						discvo.setGeneratedTime(cal.getTime());
						double amount			=	Double.parseDouble(request.getParameter("amount"));
						double discAmt1 		=	Double.parseDouble(request.getParameter("discAmt"));
						double tempDiscAmt		=	discAmt1;
						
						String authorised 		= 	request.getParameter("authorizedby");
						String remarks 			= 	request.getParameter("remarks");
						discvo.setTotalDiscountAmount(discAmt1);				
						discvo.setAuthorisedBy(authorised);
						
						if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
							discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
						}
						discvo.setRemarks(remarks);
						discvo.setIsMultipleDiscount((byte)0);			
						episodeId 		= 	request.getParameter("episodeId");	
						EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						discvo.setEpisodeDetailsTbl(epi);
					    discvo.setDiscountOn("TBA");
					    discvo.setBillFlag("prebill");
						id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
						discvo.setDiscountId(id);	
						boolean flag  			= 	pDao.insertintoDischeader(discvo);
						if(flag) {
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						}
						if(flag) {	
							if(request.getParameter("serviceLength")!=null && !request.getParameter("serviceLength").equals("")){
								noServices 	= 	Integer.parseInt(request.getParameter("serviceLength"));
								
							}
							EpisodeServiceRenderedTbl desrVO1 	= 	new EpisodeServiceRenderedTbl();
							Double totalFinalDisAmt		=	0.00;
							for(int i =1; i<=noServices; i++) {
								EpisodeServiceRenderedTbl  episode    = new EpisodeServiceRenderedTbl();
								DiscountServiceDetailsTbl cc 		= 	new DiscountServiceDetailsTbl();
								cc.setDiscountHeaderTbl(discvo);
								if(request.getParameter("materialGroupSpId"+i)!=null && !request.getParameter("materialGroupSpId"+i).equalsIgnoreCase("")){
									MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
									maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupSpId"+i)));
									cc.setMasterMaterialGroupSpTbl(maGroup);
									
								}
								if(request.getParameter("materialServiceSpId"+i)!=null && !request.getParameter("materialServiceSpId"+i).equalsIgnoreCase("")){
									MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
									service.setMaterialServiceSpId(request.getParameter("materialServiceSpId"+i));
									cc.setMsMatServiceHeaderSpTbl(service);
									
								}
								if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
									episode.setServiceRenderedId(Integer.parseInt(request.getParameter("episodeServiecId"+i)));
									cc.setEpisodeServiceRenderedTbl(episode);
									
								}
								Double price=0.00;
								Integer qty	=0;
								if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
									price	=	Double.parseDouble(request.getParameter("servicePrice"+i));
									
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									qty	=	Integer.parseInt(request.getParameter("quantity"+i));
									
								}
								double percentage	=	((price*qty)/amount)*100;//discount calculation
								double disc			=	(discAmt1*percentage)/100;
								double roundOffDis	=	 Math.round(disc*100.0)/100.0;
								
								tempDiscAmt			=	tempDiscAmt	-	roundOffDis;
								
								if(i==noServices){
									tempDiscAmt		=	 Math.round(tempDiscAmt*100.0)/100.0;
									
									roundOffDis		=	roundOffDis + tempDiscAmt;
								}
								totalFinalDisAmt	=	totalFinalDisAmt	+ roundOffDis;
								cc.setDiscountPercentage(percentage);
								cc.setDiscountAmount(roundOffDis);//discount per service
								desrVO1.setDiscountFlag((byte)1);
								desrVO1.setDiscountHeaderTbl(discvo);						 	
								updFlag	=	pDao.save(cc);
								serList.add(episode);
							}
							
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
							
						} 	
					}else if(request.getParameter("allow").equalsIgnoreCase("billHead")){
						//code for billHead wise discount
						
						DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
						patientId 				= 	request.getParameter("patientId");
						episodeId 		= 	request.getParameter("episodeId");	
						
						PatientDetailsTbl pat 	=	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						discvo.setPatientDetailsTbl(pat);
						
						EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						discvo.setEpisodeDetailsTbl(epi);
						int bhLen = 0;
						if(request.getParameter("billHeadCount")!= null && !request.getParameter("billHeadCount").equals("")){
							bhLen = Integer.parseInt(request.getParameter("billHeadCount"));
						}
						for(int i=1;i<=bhLen;i++){
							if(request.getParameter("bhDiscAmt"+i)!=null && !request.getParameter("bhDiscAmt"+i).equals("") && Double.parseDouble(request.getParameter("bhDiscAmt"+i))>0){
								bhDiscount 	= bhDiscount +	Double.parseDouble(request.getParameter("bhDiscAmt"+i));
								
							}
						}
						
						discvo.setTotalDiscountAmount(bhDiscount);
						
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
						discvo.setGeneratedBy(genBy);
						Date date				=	new Date();					
						Calendar cal 			= 	Calendar.getInstance();
						discvo.setGeneratedDate(date);
						discvo.setGeneratedTime(cal.getTime());
						discvo.setDiscountOn("BHW");
						discvo.setBillFlag("prebill");
						String remarks 			= 	request.getParameter("remarks");
						discvo.setRemarks(remarks);
						String authorised 		= 	request.getParameter("authorizedby");
						discvo.setAuthorisedBy(authorised);
						if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
							discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
						}
						discvo.setIsMultipleDiscount((byte)0);
						id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
						discvo.setDiscountId(id);	
						boolean flag  			= 	pDao.insertintoDischeader(discvo);
						if(flag) {
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						}
						
						if(flag){
							
							if(request.getParameter("serLength1")!=null && !request.getParameter("serLength1").equals("")){
								noServices 	= 	Integer.parseInt(request.getParameter("serLength1"));
								
							}
							EpisodeServiceRenderedTbl desrVO1 	=	new EpisodeServiceRenderedTbl();
							for(int i=1;i<=noServices;i++){
								//if(request.getParameter("serDiscAmnt"+i)!=null && !request.getParameter("serDiscAmnt"+i).equalsIgnoreCase("") && Double.parseDouble(request.getParameter("serDiscAmnt"+i)) >0 ){
									
									EpisodeServiceRenderedTbl episode   =	new EpisodeServiceRenderedTbl();
									DiscountServiceDetailsTbl cc	=	new DiscountServiceDetailsTbl();						
									cc.setDiscountHeaderTbl(discvo);
									
									if(request.getParameter("matGroupSpId"+i)!=null && !request.getParameter("matGroupSpId"+i).equalsIgnoreCase("")){
										MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
										maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGroupSpId"+i)));
										cc.setMasterMaterialGroupSpTbl(maGroup);
									}
									if(request.getParameter("matSerSpId"+i)!=null && !request.getParameter("matSerSpId"+i).equalsIgnoreCase("")){
										MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
										service.setMaterialServiceSpId(request.getParameter("matSerSpId"+i));
										cc.setMsMatServiceHeaderSpTbl(service);
									}
									if(request.getParameter("serviceId"+i)!=null && !request.getParameter("serviceId"+i).equalsIgnoreCase("")){
										episode.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceId"+i)));
										cc.setEpisodeServiceRenderedTbl(episode);
									}
									//serDiscAmnt  serDisc
									if(request.getParameter("serDiscAmnt"+i)!=null && !request.getParameter("serDiscAmnt"+i).equalsIgnoreCase("")){
										bhDiscAmount = Double.parseDouble(request.getParameter("serDiscAmnt"+i)); 
										cc.setDiscountAmount(bhDiscAmount);
									}else{
										cc.setDiscountAmount(0.00);
									}
									
									if(request.getParameter("serDisc"+i)!=null && !request.getParameter("serDisc"+i).equalsIgnoreCase("")){
										bhDiscPer = Double.parseDouble(request.getParameter("serDisc"+i));
										cc.setDiscountPercentage(bhDiscPer);
									}
									
									desrVO1.setDiscountFlag((byte)1);
									desrVO1.setDiscountHeaderTbl(discvo);
									updFlag	=	pDao.save(cc);								
									serList.add(episode);
								//}
							}
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
						}
						
					}else { // for Service wise discount
						Double totalFinalDisAmt		=	0.00;
						if(request.getParameter("serviceLength")!=null && !request.getParameter("serviceLength").equals("")){
							noServices 	= 	Integer.parseInt(request.getParameter("serviceLength"));
							
						}
						
						DiscountHeaderTbl discvo 		=	new DiscountHeaderTbl();
						patientId 				= 	request.getParameter("patientId");
						PatientDetailsTbl pat 			= 	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						discvo.setPatientDetailsTbl(pat);
						episodeId 		= 	request.getParameter("episodeId");	
						EpisodeDetailsTbl epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						discvo.setEpisodeDetailsTbl(epi);
							// saving code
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
						discvo.setGeneratedBy(genBy);
						Date date				=	new Date();					
						Calendar cal 			= 	Calendar.getInstance();
						discvo.setGeneratedDate(date);
						discvo.setGeneratedTime(cal.getTime());
							double	discAmt	=	0.0;
						for(int i=1;i<=noServices;i++){
							if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equals("")){
								discAmt		=	discAmt	+	Double.parseDouble(request.getParameter("discAmt"+i));
								totalFinalDisAmt	=	totalFinalDisAmt	+ Math.round(Double.parseDouble(request.getParameter("discAmt"+i)));
							}
						}
						discvo.setTotalDiscountAmount(totalFinalDisAmt);
						String authorised 		= 	request.getParameter("authorizedby");
						discvo.setIsMultipleDiscount((byte)1);
						discvo.setAuthorisedBy(authorised);
						
						if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
							discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
						}
						discvo.setDiscountOn("SDS");
						discvo.setBillFlag("prebill");
						id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
						discvo.setDiscountId(id);	
						boolean flag = pDao.insertintoDischeader(discvo);	
						util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						if(flag) {
							request.setAttribute("status", "Saved Sucessfully "+id);	
						}
						if(flag) {	
							EpisodeServiceRenderedTbl desrVO1 	=	new EpisodeServiceRenderedTbl();
							for(int i =1; i<=noServices; i++) {
								EpisodeServiceRenderedTbl episode   =	new EpisodeServiceRenderedTbl();
								DiscountServiceDetailsTbl cc	=	new DiscountServiceDetailsTbl();						
										
								cc.setDiscountHeaderTbl(discvo);
								if(request.getParameter("materialGroupSpId"+i)!=null && !request.getParameter("materialGroupSpId"+i).equalsIgnoreCase("")){
									MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
									maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupSpId"+i)));
									cc.setMasterMaterialGroupSpTbl(maGroup);
								}
								if(request.getParameter("materialServiceSpId"+i)!=null && !request.getParameter("materialServiceSpId"+i).equalsIgnoreCase("")){
									MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
									service.setMaterialServiceSpId(request.getParameter("materialServiceSpId"+i));
									cc.setMsMatServiceHeaderSpTbl(service);
								}
								if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
									episode.setServiceRenderedId(Integer.parseInt(request.getParameter("episodeServiecId"+i)));
									cc.setEpisodeServiceRenderedTbl(episode);
								}
								if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equalsIgnoreCase("")){
									double dis			=	Double.parseDouble(request.getParameter("discAmt"+i));
									double roundOffDis	=	Math.round(dis);
									cc.setDiscountAmount(roundOffDis);
								}else{
									cc.setDiscountAmount(0.00);
								}
								if(request.getParameter("pdisc"+i)!=null && !request.getParameter("pdisc"+i).equalsIgnoreCase("")){
									cc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
								}
								if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equalsIgnoreCase("")){
									cc.setRemarks(request.getParameter("remarks"+i));
								}
								desrVO1.setDiscountFlag((byte)1);
								desrVO1.setDiscountHeaderTbl(discvo);
								updFlag	=	pDao.save(cc);
								serList.add(episode);
							}
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
							
						} 	
					} //end of radio button else
					if(flag2) {				
						request.setAttribute("status", "Saved Sucessfully "+id);
						request.setAttribute("payDivPatientId",patientId);
						request.setAttribute("payDivEpisodeId",episodeId);
					}else{
						request.setAttribute("status", "Saving Failed "+id);
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	//added method for PostBillDiscount
	/*
	 * author: uday
	 * Dt: 06-07-2015
	 * **/
	public ActionForward savePostBillDiscount(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response){
		
		
		Utility util 					= 	Utility.getInstance();
		HttpSession session				=	request.getSession(false);
		int year 						=	Calendar.getInstance().get(Calendar.YEAR);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String patientId				=	"";
		String episodeId				=	"";
		String billNo 					=	"";
		Double postBillDiscount 		= 	0.00;
		String postbillremarks          =	"";
		DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
		PatientDetailsTbl pat			=	null;
		EpisodeDetailsTbl epi			= 	null;
		PatientPaymentHeaderTbl patPay	= 	null;
				
		try{
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				synchronized (this) {
					
					String genBy			=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					
					if(request.getParameter("patientId2")!= null && !request.getParameter("patientId2").equals("")){
						patientId = request.getParameter("patientId2");
						pat = new PatientDetailsTbl();
						pat.setPatientId(patientId);
					}
					
					if(request.getParameter("episodeId2")!= null && !request.getParameter("episodeId2").equals("")){
						episodeId = request.getParameter("episodeId2");
						epi = new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
					}
					
					if(request.getParameter("postBillDiscount")!= null && !request.getParameter("postBillDiscount").equals("")){
						postBillDiscount = Double.parseDouble(request.getParameter("postBillDiscount"));
					}
					
					if(request.getParameter("billNo")!= null && !request.getParameter("billNo").equals("")){
						billNo = request.getParameter("billNo");
						patPay = new PatientPaymentHeaderTbl();
						patPay.setBillNo(billNo);
					}
					if(request.getParameter("postbillremarks")!= null && !request.getParameter("postbillremarks").equals("")){
						postbillremarks = (request.getParameter("postbillremarks"));
					}
					
					//added code
					discvo.setRemarks(postbillremarks);
					discvo.setPatientDetailsTbl(pat);
					discvo.setEpisodeDetailsTbl(epi);
					discvo.setPatientPaymentHeaderTbl(patPay);
					discvo.setGeneratedBy(genBy);
					Date date				=	new Date();					
					Calendar cal 			= 	Calendar.getInstance();
					discvo.setGeneratedDate(date);
					discvo.setGeneratedTime(cal.getTime());
				    discvo.setDiscountOn("TBA");
				    discvo.setBillFlag("post");
				    discvo.setTotalDiscountAmount(postBillDiscount);
					
				    String id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
					discvo.setDiscountId(id);	
					boolean flag  			= 	pDao.insertintoDischeader(discvo);
					if(flag) {
						util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);						
					}
					
					if(flag== true && id!= null && !id.equals("")){
						request.setAttribute("status","Post Bill Discount generated with discount id:-"+id);
						request.setAttribute("discountCreditId",id);
						
					}else{
						request.setAttribute("status","Post Bill Discount Failed");
					}	
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Discount Transaction Failed");
		}
		
		return mapping.findForward("success");
	}
	
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) {
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward paymentRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			String patientId	=	request.getParameter("payDivPatientId");
			request.setAttribute("patientId",patientId);
			String episodeId	=	request.getParameter("payDivEpisodeId");
			request.setAttribute("episodeId",episodeId);
			if(episodeId.contains("RT")){
				return mapping.findForward("paymentRTRedirect");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("paymentRedirect");
	}
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward postDiscountPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String discountCreditId 							= 	request.getParameter("tempId");
			// Getting the post bill discount details
			DiscountHeaderTbl discountBean	 					= 	new DiscountHeaderTbl();
			discountBean.setDiscountId(discountCreditId);
			DiscountHeaderTbl vo 								= 	(DiscountHeaderTbl)util.getObject("DiscountHeaderTbl","discountId",discountBean.getDiscountId(),0,0);
			Document document 									= 	new Document(PageSize.A4, 50, 50, 30, 30);
			String str 											= 	request.getRealPath("/");
			NumberFormat n										= 	NumberFormat.getInstance();
			n.setMaximumFractionDigits(2);
			n.setMinimumFractionDigits(2);
			str 												= 	str+"/Prints/PostBillDiscount"+discountCreditId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t  " +
						"PostBill Discount CREDIT NOTE",FontFactory.getFont(FontFactory.COURIER_BOLD,14,Font.BOLD)));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("PostBill Discount Credit Note No: "+discountCreditId+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
								"Date:"+util.convertDateFormat(new Date()),FontFactory.getFont(FontFactory.COURIER_BOLD,12,Font.BOLD)));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Patient ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getPatientDetailsTbl().getPatientId()));
			String patName										=	"";
			if(vo.getPatientDetailsTbl().getFirstName()!=null){
				patName											=	vo.getPatientDetailsTbl().getFirstName();
			}
			if(vo.getPatientDetailsTbl().getLastName()!=null){
				patName											=	patName+" "+vo.getPatientDetailsTbl().getFirstName();
			}
			document.add(new Paragraph("Patient Name: \t\t\t\t\t\t\t\t\t\t\t"+patName));
			document.add(new Paragraph("Episode ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getEpisodeDetailsTbl().getEpisodeId()));
			document.add(new Paragraph("Refund Amount After PostBill Discount: \t\t\t\t\t\t\t\t\t\t"+n.format(vo.getTotalDiscountAmount())));
			
			document.add(new Paragraph("Post Bill Remarks: \t\t\t\t\t\t\t\t\t\t\t"+vo.getRemarks()));
			
			document.close();
		    response.setContentType("APPLICATION/pdf");
		    request.setAttribute("printCrId",discountCreditId);
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward rtsearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String success	=	"";
		try{
			ArrayList<DiscountServiceDetailsTbl> 			list		= 	new ArrayList<DiscountServiceDetailsTbl>();
			ArrayList<PatientPaymentApportionmentTbl>		appList		=	new ArrayList<PatientPaymentApportionmentTbl>();
			Hashtable<String, ArrayList<String>> ht  = new  Hashtable<String,ArrayList<String>>();
			
			String patId    	=  	request.getParameter("patientId");	
			String epiId    	=  	request.getParameter("episodeId");
			String episodeType 	=  	pDao.selectEpisodeType(patId, epiId);
			String discId		=	request.getParameter("discount");
			ht	=	pDao.getDiscountList(patId,epiId,"");
			request.setAttribute("ht", ht);
			request.setAttribute("episodeType", episodeType);
			
			if(episodeType.equalsIgnoreCase("opd")|| episodeType.equalsIgnoreCase("proc")||episodeType.equalsIgnoreCase("diag")||episodeType.equalsIgnoreCase("hlck")){
				appList		=	pDao.getPatientApportionmentList(patId, epiId);
			}else{ 
				appList		=	util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", epiId);
			}
			if(patId != null && !patId.equals("") && epiId != null && !epiId.equals("")){
				if(appList.size()>0){
					list	=	pDao.getDataFromApportionmentTbl(appList, episodeType);
				}else{
					if(episodeType.equalsIgnoreCase("rtd")){
						RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", epiId, "cancelPackageFlag","0");
						if(rtPack!=null){  
							ArrayList<EpisodeServiceRenderedTbl> epi	=	util.getRtTotalRtdPackageService(rtPack);
								
								list	=	pDao.getrtDataFromEpisodeServiceList(epi);
						}else{
							list = pDao.rtselectFromDb(patId,epiId);
							Integer patientTypeId = pDao.getPatientType(patId);
							String  cardTypeId    = pDao.getCardTypeId(patId);
							
							request.setAttribute("patientTypeId", patientTypeId);
							request.setAttribute("cardTypeId", cardTypeId);
						
						}
					}
					
					}
				success = "success";		 			
			}else if(discId != null && !discId.equals("") ){
				list = pDao.fetchDataFromDB(discId);
				success = "discount";		 			
			}else {
				success = "failure";
			}
			DiscountServiceDetailsTbl  dvo 	= 	null;
			if (list.size() != 0) {
				request.setAttribute("list", list);			
				Iterator listit = list.iterator();
				while(listit.hasNext()){
					dvo = (DiscountServiceDetailsTbl)listit.next();
					if(request.getAttribute("list1") == null) {
						request.setAttribute("list1", dvo);
						request.setAttribute("DiscountON",dvo.getDiscountOn());
					}else {
						break;
					}
					
				}
				request.setAttribute("SearchBy",success);
			} else {			
				request.setAttribute("status","There is No Record With This Search Criteria");
			}
			Iterator itr = list.iterator();
			while (itr.hasNext()) {
				DiscountServiceDetailsTbl discount = (DiscountServiceDetailsTbl)itr.next();	
				request.setAttribute("list1", discount);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}		
		return mapping.findForward(success);
	}
	public ActionForward rtsaveDiscount(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response) throws IOException,ServletException {		
		
		Utility util 			= 	Utility.getInstance();
		boolean flag2           =   false;
		int noServices 			= 	0;
		ArrayList serList 		= 	new ArrayList();
		boolean updFlag 		= 	false;
		String id               =   "";
		String patientId		=	"";
		String episodeId		=	"";
		Double bhDiscount 		= 	0.00;
		Double bhDiscAmount 	= 	0.00;
		Double bhDiscPer 		= 	0.00;
		double percentage1 		= 	0.00;
		HttpSession session		=	request.getSession(false);
		int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {	
				synchronized (this) {
					if(request.getParameter("allow").equalsIgnoreCase("TotalBillAmount")) {				
						DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
						patientId 				= 	request.getParameter("patientId");
						PatientDetailsTbl pat 	=	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						discvo.setPatientDetailsTbl(pat);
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
						discvo.setGeneratedBy(genBy);
						Date date				=	new Date();					
						Calendar cal 			= 	Calendar.getInstance();
						discvo.setGeneratedDate(date);
						discvo.setGeneratedTime(cal.getTime());
						double amount			=	Double.parseDouble(request.getParameter("amount"));
						double discAmt1 		=	Double.parseDouble(request.getParameter("discAmt"));
						double tempDiscAmt		=	discAmt1;
						
						String authorised 		= 	request.getParameter("authorizedby");
						String remarks 			= 	request.getParameter("remarks");
						discvo.setTotalDiscountAmount(discAmt1);				
						discvo.setAuthorisedBy(authorised);
						if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
							discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
						}
						discvo.setRemarks(remarks);
						discvo.setIsMultipleDiscount((byte)0);			
						episodeId 		= 	request.getParameter("episodeId");	
						EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						discvo.setEpisodeDetailsTbl(epi);
					    discvo.setDiscountOn("TBA");
					    discvo.setBillFlag("prebill");
						id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
						discvo.setDiscountId(id);	
						boolean flag  			= 	pDao.insertintoDischeader(discvo);
						if(flag) {
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);						
						}
						if(flag) {	
							if(request.getParameter("serviceLength")!=null && !request.getParameter("serviceLength").equals("")){
								noServices 	= 	Integer.parseInt(request.getParameter("serviceLength"));
								
							}
							EpisodeServiceRenderedTbl desrVO1 	= 	new EpisodeServiceRenderedTbl();
							Double totalFinalDisAmt		=	0.00;
							for(int i =1; i<=noServices; i++) {
								EpisodeServiceRenderedTbl  episode    = new EpisodeServiceRenderedTbl();
								DiscountServiceDetailsTbl cc 		= 	new DiscountServiceDetailsTbl();
								cc.setDiscountHeaderTbl(discvo);
								if(request.getParameter("materialGroupSpId"+i)!=null && !request.getParameter("materialGroupSpId"+i).equalsIgnoreCase("")){
									MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
									maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupSpId"+i)));
									cc.setMasterMaterialGroupSpTbl(maGroup);
									
								}
								if(request.getParameter("materialServiceSpId"+i)!=null && !request.getParameter("materialServiceSpId"+i).equalsIgnoreCase("")){
									MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
									service.setMaterialServiceSpId(request.getParameter("materialServiceSpId"+i));
									cc.setMsMatServiceHeaderSpTbl(service);
									
								}
								if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
									episode.setServiceRenderedId(Integer.parseInt(request.getParameter("episodeServiecId"+i)));
									cc.setEpisodeServiceRenderedTbl(episode);
									
								}
								Double price=0.00;
								Integer qty	=0;
								if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
									price	=	Double.parseDouble(request.getParameter("servicePrice"+i));
									
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									qty	=	Integer.parseInt(request.getParameter("quantity"+i));
									
								}
								double percentage	=	((price*qty)/amount)*100;//discount calculation
								double disc			=	(discAmt1*percentage)/100;
								double roundOffDis	=	 Math.round(disc*100.0)/100.0;
								if(percentage > 0){
									percentage1 = Math.round(percentage*100.0)/100.0;
								}
								tempDiscAmt			=	tempDiscAmt	-	roundOffDis;
								if(i==noServices){
									tempDiscAmt		=	 Math.round(tempDiscAmt*100.0)/100.0;
									roundOffDis		=	roundOffDis + tempDiscAmt;
								}
								totalFinalDisAmt	=	totalFinalDisAmt	+ roundOffDis;
								cc.setDiscountPercentage(percentage1);
								cc.setDiscountAmount(roundOffDis);//discount per service
								desrVO1.setDiscountFlag((byte)1);
								desrVO1.setDiscountHeaderTbl(discvo);						 	
								updFlag	=	pDao.save(cc);
								serList.add(episode);
							}
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
							
							
							
						} 
						}else if(request.getParameter("allow").equalsIgnoreCase("billHead")){
						
						DiscountHeaderTbl discvo 		= 	new DiscountHeaderTbl();
						patientId 				= 	request.getParameter("patientId");
						episodeId 		= 	request.getParameter("episodeId");	
						
						PatientDetailsTbl pat 	=	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						discvo.setPatientDetailsTbl(pat);
						
						EpisodeDetailsTbl  epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						discvo.setEpisodeDetailsTbl(epi);
						int bhLen = 0;
						if(request.getParameter("billHeadCount")!= null && !request.getParameter("billHeadCount").equals("")){
							bhLen = Integer.parseInt(request.getParameter("billHeadCount"));
						}
						for(int i=1;i<=bhLen;i++){
							if(request.getParameter("bhDiscAmt"+i)!=null && !request.getParameter("bhDiscAmt"+i).equals("") && Double.parseDouble(request.getParameter("bhDiscAmt"+i))>0){
								bhDiscount 	= bhDiscount +	Double.parseDouble(request.getParameter("bhDiscAmt"+i));
								
							}
						}
						
						discvo.setTotalDiscountAmount(bhDiscount);
						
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
						discvo.setGeneratedBy(genBy);
						Date date				=	new Date();					
						Calendar cal 			= 	Calendar.getInstance();
						discvo.setGeneratedDate(date);
						discvo.setGeneratedTime(cal.getTime());
						discvo.setDiscountOn("BHW");
						discvo.setBillFlag("prebill");
						String remarks 			= 	request.getParameter("remarks");
						discvo.setRemarks(remarks);
						String authorised 		= 	request.getParameter("authorizedby");
						discvo.setAuthorisedBy(authorised);
						if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
							discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
						}
						discvo.setIsMultipleDiscount((byte)0);
						id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
						discvo.setDiscountId(id);	
						boolean flag  			= 	pDao.insertintoDischeader(discvo);
						if(flag) {
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);						
						}
						
						if(flag){
							
							if(request.getParameter("serLength1")!=null && !request.getParameter("serLength1").equals("")){
								noServices 	= 	Integer.parseInt(request.getParameter("serLength1"));
								
							}
							EpisodeServiceRenderedTbl desrVO1 	=	new EpisodeServiceRenderedTbl();
							for(int i=1;i<=noServices;i++){
								if(request.getParameter("serDiscAmnt"+i)!=null && !request.getParameter("serDiscAmnt"+i).equalsIgnoreCase("") && Double.parseDouble(request.getParameter("serDiscAmnt"+i)) >0 ){
									
									EpisodeServiceRenderedTbl episode   =	new EpisodeServiceRenderedTbl();
									DiscountServiceDetailsTbl cc	=	new DiscountServiceDetailsTbl();						
									cc.setDiscountHeaderTbl(discvo);
									
									if(request.getParameter("matGroupSpId"+i)!=null && !request.getParameter("matGroupSpId"+i).equalsIgnoreCase("")){
										MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
										maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGroupSpId"+i)));
										cc.setMasterMaterialGroupSpTbl(maGroup);
									}
									if(request.getParameter("matSerSpId"+i)!=null && !request.getParameter("matSerSpId"+i).equalsIgnoreCase("")){
										MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
										service.setMaterialServiceSpId(request.getParameter("matSerSpId"+i));
										cc.setMsMatServiceHeaderSpTbl(service);
									}
									if(request.getParameter("serviceId"+i)!=null && !request.getParameter("serviceId"+i).equalsIgnoreCase("")){
										episode.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceId"+i)));
										cc.setEpisodeServiceRenderedTbl(episode);
									}
									if(request.getParameter("serDiscAmnt"+i)!=null && !request.getParameter("serDiscAmnt"+i).equalsIgnoreCase("")){
										bhDiscAmount = Double.parseDouble(request.getParameter("serDiscAmnt"+i)); 
										cc.setDiscountAmount(bhDiscAmount);
									}else{
										cc.setDiscountAmount(0.00);
									}
									
									if(request.getParameter("serDisc"+i)!=null && !request.getParameter("serDisc"+i).equalsIgnoreCase("")){
										bhDiscPer = Double.parseDouble(request.getParameter("serDisc"+i));
										cc.setDiscountPercentage(bhDiscPer);
									}
									
									desrVO1.setDiscountFlag((byte)1);
									desrVO1.setDiscountHeaderTbl(discvo);
									updFlag	=	pDao.save(cc);								
									serList.add(episode);
								}
							}
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
						}
						
					}else { 
						Double totalFinalDisAmt		=	0.00;
						if(request.getParameter("serviceLength")!=null && !request.getParameter("serviceLength").equals("")){
							noServices 	= 	Integer.parseInt(request.getParameter("serviceLength"));
							
						}
						
						DiscountHeaderTbl discvo 		=	null;
						patientId 				= 		request.getParameter("patientId");
						PatientDetailsTbl pat 			= 	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						
						episodeId 		= 	request.getParameter("episodeId");	
						EpisodeDetailsTbl epi 	= 	new EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						
						boolean flag=false;
						discvo	=	(DiscountHeaderTbl)util.getObjectWithTwoConditions("DiscountHeaderTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
						
						if(discvo!=null && !discvo.equals("") && discvo.getDiscountId()!=null){
							
							discvo.setEpisodeDetailsTbl(epi);
							discvo.setPatientDetailsTbl(pat);
							String remark = discvo.getRemarks();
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
							discvo.setGeneratedBy(genBy);
							Date date				=	new Date();					
							Calendar cal 			= 	Calendar.getInstance();
							discvo.setGeneratedDate(date);
							discvo.setGeneratedTime(cal.getTime());
								double	discAmt	=	0.0;
							for(int i=1;i<=noServices;i++){
								if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equals("")){
									discAmt		=	discAmt	+	Double.parseDouble(request.getParameter("discAmt"+i));
									totalFinalDisAmt	=	totalFinalDisAmt	+ Math.round(Double.parseDouble(request.getParameter("discAmt"+i)));
								}
							}
							Double rDisc=pDao.getRtDiscAmounts(episodeId)+totalFinalDisAmt;
							discvo.setTotalDiscountAmount(rDisc);
							String authorised 		= 	request.getParameter("authorizedby");
							String remarks 			= 	remark+","+request.getParameter("remarkss");
							discvo.setIsMultipleDiscount((byte)1);
							discvo.setAuthorisedBy(authorised);
							if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
								discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
							}
							discvo.setRemarks(remarks);					
							discvo.setDiscountOn("SDS");
							discvo.setBillFlag("prebill");
							discvo.setDiscountId(discvo.getDiscountId());	
							flag = util.update(discvo);	
							
						}
						else{
							discvo = new DiscountHeaderTbl();
							discvo.setEpisodeDetailsTbl(epi);
							discvo.setPatientDetailsTbl(pat);
							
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
							discvo.setGeneratedBy(genBy);
							Date date				=	new Date();					
							Calendar cal 			= 	Calendar.getInstance();
							discvo.setGeneratedDate(date);
							discvo.setGeneratedTime(cal.getTime());
							double	discAmt	=	0.0;
							for(int i=1;i<=noServices;i++){
								if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equals("")){
									discAmt		=	discAmt	+	Double.parseDouble(request.getParameter("discAmt"+i));
									totalFinalDisAmt	=	totalFinalDisAmt	+ Math.round(Double.parseDouble(request.getParameter("discAmt"+i)));
								}
							}
							
							discvo.setTotalDiscountAmount(totalFinalDisAmt);
							String authorised 		= 	request.getParameter("authorizedby");
							String remarks 			= 	request.getParameter("remarkss");
							discvo.setIsMultipleDiscount((byte)1);
							discvo.setAuthorisedBy(authorised);
							if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
								discvo.setAuthorisedUser(request.getParameter("authenticatedBy"));
							}
							discvo.setRemarks(remarks);					
							discvo.setDiscountOn("SDS");
							discvo.setBillFlag("prebill");
							id = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
							discvo.setDiscountId(id);	
							flag = pDao.insertintoDischeader(discvo);	
							util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						}
						
						if(flag) {
							request.setAttribute("status", "Saved Sucessfully "+id);	
						}
						if(flag) {	
							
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
							Date date				=	new Date();					
							Integer serviceId=0;
							EpisodeServiceRenderedTbl desrVO1 	=	new EpisodeServiceRenderedTbl();
							for(int i =1; i<=noServices; i++) {
								EpisodeServiceRenderedTbl episode   =	new EpisodeServiceRenderedTbl();
								DiscountServiceDetailsTbl cc	=	null;						
										
								RtDiscountServiceDetailsTbl	rtcc = null;
								if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
									
									serviceId=Integer.parseInt(request.getParameter("episodeServiecId"+i));
								}
								cc				=	(DiscountServiceDetailsTbl)util.getObject("DiscountServiceDetailsTbl","episodeServiceRenderedTbl.serviceRenderedId","", serviceId, 0);
								rtcc 			= new RtDiscountServiceDetailsTbl();
								if(cc!=null&&!cc.equals("")&&cc.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null){
								if(request.getParameter("materialGroupSpId"+i)!=null && !request.getParameter("materialGroupSpId"+i).equalsIgnoreCase("")){
									MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
									maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupSpId"+i)));
									cc.setMasterMaterialGroupSpTbl(maGroup);
								}
								if(request.getParameter("materialServiceSpId"+i)!=null && !request.getParameter("materialServiceSpId"+i).equalsIgnoreCase("")){
									MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
									service.setMaterialServiceSpId(request.getParameter("materialServiceSpId"+i));
									cc.setMsMatServiceHeaderSpTbl(service);
									rtcc.setMsMatServiceHeaderSpTbl(service);
								}
								if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
									episode.setServiceRenderedId(Integer.parseInt(request.getParameter("episodeServiecId"+i)));
									cc.setEpisodeServiceRenderedTbl(episode);
									rtcc.setEpisodeServiceRenderedTbl(episode);
								}
								Double prevAmount=0.00;
								if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equalsIgnoreCase("")){
									double dis			=	Double.parseDouble(request.getParameter("discAmt"+i));
									prevAmount 	=   pDao.getRtDiscAmount(serviceId);
									double roundOffDis	=	Math.round(dis)+Math.round(prevAmount);
									cc.setDiscountAmount(roundOffDis);
									rtcc.setDiscountAmount(dis);
								}else{
									cc.setDiscountAmount(prevAmount);
									rtcc.setDiscountAmount(0.00);
								}
								if(request.getParameter("pdisc"+i)!=null && !request.getParameter("pdisc"+i).equalsIgnoreCase("")){
									cc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
									rtcc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
								}
								if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equalsIgnoreCase("")){
									cc.setRemarks(request.getParameter("remarks"+i));
									rtcc.setRemarks(request.getParameter("remarks"+i));
								}
								rtcc.setEpisodeDetailsTbl(epi);
								rtcc.setPatientDetailsTbl(pat);
								rtcc.setGeneratedBy(genBy);
								rtcc.setGeneratedDate(date);
								cc.setDiscountHeaderTbl(discvo);
								rtcc.setDiscountHeaderTbl(discvo);
								desrVO1.setDiscountFlag((byte)1);
								desrVO1.setDiscountHeaderTbl(discvo);
								updFlag	=util.update(cc);
								util.save(rtcc);
								serList.add(episode);
							}
								else{
									cc=new DiscountServiceDetailsTbl();
									rtcc 			= new RtDiscountServiceDetailsTbl();
									if(request.getParameter("materialGroupSpId"+i)!=null && !request.getParameter("materialGroupSpId"+i).equalsIgnoreCase("")){
										MasterMaterialGroupSpTbl  maGroup	=	new MasterMaterialGroupSpTbl();
										maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupSpId"+i)));
										cc.setMasterMaterialGroupSpTbl(maGroup);
									}
									if(request.getParameter("materialServiceSpId"+i)!=null && !request.getParameter("materialServiceSpId"+i).equalsIgnoreCase("")){
										MsMatServiceHeaderSpTbl	service	=	new	MsMatServiceHeaderSpTbl();
										service.setMaterialServiceSpId(request.getParameter("materialServiceSpId"+i));
										cc.setMsMatServiceHeaderSpTbl(service);
										rtcc.setMsMatServiceHeaderSpTbl(service);
									}
									if(request.getParameter("episodeServiecId"+i)!=null && !request.getParameter("episodeServiecId"+i).equalsIgnoreCase("")){
										episode.setServiceRenderedId(Integer.parseInt(request.getParameter("episodeServiecId"+i)));
										cc.setEpisodeServiceRenderedTbl(episode);
										rtcc.setEpisodeServiceRenderedTbl(episode);
									}
									if(request.getParameter("discAmt"+i)!=null && !request.getParameter("discAmt"+i).equalsIgnoreCase("")){
										double dis			=	Double.parseDouble(request.getParameter("discAmt"+i));
										double roundOffDis	=	Math.round(dis);
										cc.setDiscountAmount(roundOffDis);
										rtcc.setDiscountAmount(dis);
									}else{
										cc.setDiscountAmount(0.00);
										rtcc.setDiscountAmount(0.00);
									}
									if(request.getParameter("pdisc"+i)!=null && !request.getParameter("pdisc"+i).equalsIgnoreCase("")){
										cc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
										rtcc.setDiscountPercentage(Double.parseDouble(request.getParameter("pdisc"+i)));
									}
									if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equalsIgnoreCase("")){
										cc.setRemarks(request.getParameter("remarks"+i));
										rtcc.setRemarks(request.getParameter("remarks"+i));
									}
									rtcc.setEpisodeDetailsTbl(epi);
									rtcc.setPatientDetailsTbl(pat);
									rtcc.setGeneratedBy(genBy);
									rtcc.setGeneratedDate(date);
									rtcc.setDiscountHeaderTbl(discvo);
									cc.setDiscountHeaderTbl(discvo);
									desrVO1.setDiscountFlag((byte)1);
									desrVO1.setDiscountHeaderTbl(discvo);
									updFlag	=pDao.save(cc);
									util.save(rtcc);
									serList.add(episode);
								
									}
							}
							if(updFlag){
								flag2 = pDao.updateServRenderedTable(serList,desrVO1);
							}
							
						} 	

					} 
					if(flag2) {				
						request.setAttribute("status", "Saved Sucessfully "+id);
						request.setAttribute("payDivPatientId",patientId);
						request.setAttribute("payDivEpisodeId",episodeId);
					}else{
						request.setAttribute("status", "Saving Failed "+id);
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
