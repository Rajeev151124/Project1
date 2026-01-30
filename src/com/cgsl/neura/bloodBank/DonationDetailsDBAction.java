package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.BbComponentSplittingTbl;
import com.cgsl.neura.bean.DonationDetailsTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterRefridgeratorTbl;
import com.cgsl.neura.bean.MasterShelfTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.ScreeningDetailsTbl;
import com.cgsl.neura.bean.DonorRegTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterBloodReactionTbl;
import com.cgsl.neura.bean.MasterBloodVolTypeTbl;
import com.cgsl.neura.bean.MasterBloodbagTypeTbl;
import com.cgsl.neura.bean.PreDonorDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

public class DonationDetailsDBAction extends DispatchAction{
	DonationDetailsDAO dao     			=   new DonationDetailsDAO();
	Utility util 						= 	Utility.getInstance();
	org.apache.log4j.Logger log			=	Logger.getLogger(DonationDetailsDBAction.class);
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			DonationDetailsTbl bean    		  =	(DonationDetailsTbl)form;
			DonorRegTbl donorreg			  =	null;
			PreDonorDetailsTbl predonordet	  =	null;
			MasterBloodVolTypeTbl mstrblodvol =	null;
			MasterBloodbagTypeTbl mstrblodbag =	null;
			MasterBloodReactionTbl mstrblodrectn	=	null;
			MasterBloodGroupTbl mbgt		  =	null;
			String donorRegId = "";
			if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
				donorreg						=	new DonorRegTbl();
				donorRegId = request.getParameter("donorId");
				donorreg.setDonorId(donorRegId);
			}
			bean.setDonorRegTbl(donorreg);
			if(request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
				predonordet						=	new PreDonorDetailsTbl();
				predonordet.setPreDonorId(request.getParameter("preDonorId"));
			}
			bean.setPreDonorDetailsTbl(predonordet);
			if(request.getParameter("bloodGrpType")!=null && !request.getParameter("bloodGrpType").equals("")){
				mbgt						=	new MasterBloodGroupTbl();
				mbgt.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGrpType")));
			}
			bean.setMasterBloodGroupTbl(mbgt);
			if(request.getParameter("bagTypeId")!=null && !request.getParameter("bagTypeId").equals("")){
				mstrblodbag						=	new MasterBloodbagTypeTbl();
				mstrblodbag.setBagTypeId(Long.parseLong(request.getParameter("bagTypeId")));
			}
			bean.setMasterBloodbagTypeTbl(mstrblodbag);
			if(request.getParameter("volTypeId")!=null && !request.getParameter("volTypeId").equals("")){
				mstrblodvol						=	new MasterBloodVolTypeTbl();
				mstrblodvol.setVolTypeId(Long.parseLong(request.getParameter("volTypeId")));
			}
			bean.setMasterBloodVolTypeTbl(mstrblodvol);
			if(request.getParameter("collectStartDate1")!=null && !request.getParameter("collectStartDate1").equals("")){
				Date converteddate=util.convertStringToDateFormat(request.getParameter("collectStartDate1"));
				bean.setCollectStartDate(converteddate);
			}
			if(request.getParameter("collectEndDate2")!=null && !request.getParameter("collectEndDate2").equals("")){
				Date converteddate=util.convertStringToDateFormat(request.getParameter("collectEndDate2"));
				bean.setCollectEndDate(converteddate);
			}
			if(request.getParameter("isAnyReactionDurDon")!=null && request.getParameter("isAnyReactionDurDon").equals("yes")){
				bean.setIsAnyReactionDurDon("1");
			}else{
				bean.setIsAnyReactionDurDon("0");
			}
			if(request.getParameter("reactionNotes")!=null && !request.getParameter("reactionNotes").equals("")){
				mstrblodrectn						=	new MasterBloodReactionTbl();
				mstrblodrectn.setReactionId(Long.parseLong(request.getParameter("reactionNotes")));
			}
			bean.setMasterBloodReactionTbl(mstrblodrectn);
			EmpDetailsTbl emp	=	null;
			
			if(request.getParameter("collectedById")!=null && !request.getParameter("collectedById").equals("")){
				emp						=	new EmpDetailsTbl();
				emp.setEmployeeId(Long.parseLong(request.getParameter("collectedById")));
			}
			bean.setEmpDetailsTbl(emp);
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				bean.setStatus(request.getParameter("status"));
			}
			HttpSession session		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl()); 
			bean.setGeneratedBy(genBy);
			java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
			bean.setGeneratedDate(resultdate);
			bean.setGeneratedTime(resultdate);
			bean.setDonationId(null);
			boolean saveflag = util.save(bean);
			if(saveflag){
				dao.updateBloodGroup(Integer.parseInt(request.getParameter("bloodGrpType")),request.getParameter("donorId"));
				request.setAttribute("donorId", request.getParameter("donorId"));
				request.setAttribute("donorRegId",donorRegId);
				request.setAttribute("preDonorId", request.getParameter("preDonorId"));
				request.setAttribute("status","Successfully Donation Details Saved");
			}else{
				request.setAttribute("status","Transaction Failed");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To create Donation Details");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward getDonationRegDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			DonorRegTbl dreg              	=	new DonorRegTbl();
			if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
				dreg		=	(DonorRegTbl) util.getObject("DonorRegTbl", "donorId", request.getParameter("donorId"), 0, 0);
			}
			request.setAttribute("donorBean", dreg);
			request.setAttribute("preDonorId", request.getParameter("preDonorId"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward getPreDonationRegDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			ScreeningDetailsTbl sdt			 =		null;
			DonationDetailsTbl dd    		 =		new DonationDetailsTbl();
			
			if(request.getParameter("donationId")!=null && !request.getParameter("donationId").equals("") && request.getParameter("preDonorId")!=null && !request.getParameter("preDonorId").equals("")){
				sdt		=	(ScreeningDetailsTbl) util.getObjectWithTwoConditions("ScreeningDetailsTbl", "donationDetailsTbl.donationId", request.getParameter("donationId"), "donationDetailsTbl.preDonorDetailsTbl.preDonorId",request.getParameter("preDonorId"));
			}
			if(sdt!=null){
				request.setAttribute("screeningBean", sdt);
				request.setAttribute("buttonText","close");	
			}else{
				dd		=	(DonationDetailsTbl) util.getObject("DonationDetailsTbl", "donationId", request.getParameter("donationId"), 0, 0);
				request.setAttribute("donationBean", dd);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}	
		return mapping.findForward("success");
	}
	
	public ActionForward getDonationRegDetailsForComponent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			DonationDetailsTbl dd    		 =		new DonationDetailsTbl();
			if(request.getParameter("donationId")!=null && !request.getParameter("donationId").equals("")){
				dd		=	(DonationDetailsTbl) util.getObject("DonationDetailsTbl", "donationId", request.getParameter("donationId"), 0, 0);
			}
			request.setAttribute("donationBean", dd);
			request.setAttribute("preDonorId", request.getParameter("preDonorId"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward displayDonationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			DonationDetailsTbl dreg              	=	new DonationDetailsTbl();
			if(request.getParameter("donationId")!=null && !request.getParameter("donationId").equals("")){
				dreg		=	(DonationDetailsTbl) util.getObject("DonationDetailsTbl", "donationId", request.getParameter("donationId"), 0, 0);
			}
			request.setAttribute("donationBean", dreg);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward screeningDetailsSave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			ScreeningDetailsTbl bean    	  =	(ScreeningDetailsTbl)form;
			DonationDetailsTbl ddt			  =	null;
			MasterBloodGroupTbl mbgt		  =	null;
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session					=	request.getSession(false);
				if(request.getParameter("donationId")!=null && !request.getParameter("donationId").equals("")){
					ddt						=	new DonationDetailsTbl();
					ddt.setDonationId(Long.parseLong(request.getParameter("donationId")));
					bean.setDonationDetailsTbl(ddt);	
				}
				if(request.getParameter("bloodGrpType")!=null && !request.getParameter("bloodGrpType").equals("")){
					mbgt						=	new MasterBloodGroupTbl();
					mbgt.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGrpType")));
					bean.setMasterBloodGroupTbl(mbgt);
				}
				if(request.getParameter("hiv")!=null && request.getParameter("hiv").equals("yes")){
					bean.setHiv("yes");
				}else if(request.getParameter("hiv")!=null && request.getParameter("hiv").equals("no")){
					bean.setHiv("no");
				}else{
					bean.setHiv("borderLine");
				}
				if(request.getParameter("hbsAg")!=null && request.getParameter("hbsAg").equals("yes")){
					bean.setHbsag("yes");
				}else if(request.getParameter("hbsAg")!=null && request.getParameter("hbsAg").equals("no")){
					bean.setHbsag("no");
				}else{
					bean.setHbsag("borderLine");
				}
				if(request.getParameter("hbs")!=null && request.getParameter("hbs").equals("yes")){
					bean.setHbs("yes");
				}else if(request.getParameter("hbs")!=null && request.getParameter("hbs").equals("no")){
					bean.setHbs("no");
				}else{
					bean.setHbs("borderLine");
				}
				if(request.getParameter("antiHcv")!=null && request.getParameter("antiHcv").equals("yes")){
					bean.setHcv("Yes");
				}else if(request.getParameter("antiHcv")!=null && request.getParameter("antiHcv").equals("no")){
					bean.setHcv("no");
				}else{
					bean.setHcv("borderLine");
				}
				if(request.getParameter("vdrl")!=null && request.getParameter("vdrl").equals("yes")){
					bean.setVdrl("yes");
				}else if(request.getParameter("vdrl")!=null && request.getParameter("vdrl").equals("no")){
					bean.setVdrl("no");
				}else{
					bean.setVdrl("borderLine");
				}
				if(request.getParameter("malprst")!=null && request.getParameter("malprst").equals("yes")){
					bean.setMp("yes");
				}else if(request.getParameter("malprst")!=null && request.getParameter("malprst").equals("no")){
					bean.setMp("no");
				}else{
					bean.setMp("borderLine");
				}
				if(request.getParameter("ackType")!=null && !request.getParameter("ackType").equals("")){
					bean.setSampleAckStatus(request.getParameter("ackType"));
				}
				if(request.getParameter("discardReason")!=null && !request.getParameter("discardReason").equals("")){
					bean.setDiscardReason(request.getParameter("discardReason"));
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl()); 
				bean.setGeneratedBy(genBy);
				java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
				
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedTime(resultdate);
				boolean saveflag = util.save(bean);
				if(saveflag){
					if(request.getParameter("ackType").equalsIgnoreCase("discard")){
						dao.updateStatusInStockTblForDiscard(request.getParameter("donationId"),request.getParameter("ackType"),request.getParameter("discardReason"));
					}else{
						dao.updateStatusInStockTbl(request.getParameter("donationId"),request.getParameter("status"),"");
					}
					dao.updateStatus(request.getParameter("status"),request.getParameter("donationId"));
					request.setAttribute("status","Successfully Screening Details Saved");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To create Screening Details");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward componentDetailsSave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{

				if(request.getParameter("compTblLength")!=null && !request.getParameter("compTblLength").equals("")){
					int length	=	Integer.parseInt(request.getParameter("compTblLength"));
					
					for(int i =1;i<=length;i++){
						BbComponentSplittingTbl bean    	  =	(BbComponentSplittingTbl)form;
						DonationDetailsTbl ddt			  	  =	null;
						
						if(request.getParameter("donationId")!=null && !request.getParameter("donationId").equals("")){
							ddt						=	new DonationDetailsTbl();
							ddt.setDonationId(Long.parseLong(request.getParameter("donationId")));
							bean.setDonationDetailsTbl(ddt);
						}
						if(request.getParameter("componentId"+i)!=null && !request.getParameter("componentId"+i).equals("")){
							MsMatServiceHeaderSpTbl bct			  =	new MsMatServiceHeaderSpTbl();
							bct.setMaterialServiceSpId(request.getParameter("componentId"+i));
							bean.setMsMatServiceHeaderSpTbl(bct);
						}
						if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
							bean.setQuantity(Long.parseLong(request.getParameter("quantity"+i)));
						}
						if(request.getParameter("volume"+i)!=null && !request.getParameter("volume"+i).equals("")){
							bean.setVolume(Long.parseLong(request.getParameter("volume"+i)));
						}
						if(request.getParameter("shelfLife"+i)!=null && !request.getParameter("shelfLife"+i).equals("")){
							bean.setShelf(request.getParameter("shelfLife"+i));
						}
						if(request.getParameter("dateOfCollection"+i)!=null && !request.getParameter("dateOfCollection"+i).equals("")){
							bean.setDateOfCollection(util.convertStringToDateFormat(request.getParameter("dateOfCollection"+i)));
						}
						if(request.getParameter("dateOfExpiry"+i)!=null && !request.getParameter("dateOfExpiry"+i).equals("")){
							bean.setDateOfExpiry(util.convertStringToDateFormat(request.getParameter("dateOfExpiry"+i)));
						}
						if(request.getParameter("refrigerator"+i)!=null && !request.getParameter("refrigerator"+i).equals("")){
							MasterRefridgeratorTbl mrt			  =	new MasterRefridgeratorTbl();
							mrt.setFridgeId(Long.parseLong(request.getParameter("refrigerator"+i)));
							bean.setMasterRefridgeratorTbl(mrt);
						}
						if(request.getParameter("rack"+i)!=null && !request.getParameter("rack"+i).equals("")){
							MasterShelfTbl mst			  =	new MasterShelfTbl();
							mst.setShelfId(Long.parseLong(request.getParameter("rack"+i)));
							bean.setMasterShelfTbl(mst);
						}
						if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
							bean.setStatus(request.getParameter("status"));
						}
						HttpSession session		=	request.getSession(false);
						UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl()); 
						bean.setGeneratedBy(genBy);
						java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
						java.sql.Timestamp sq = new java.sql.Timestamp(resultdate.getTime());
						bean.setGeneratedDate(resultdate);
						bean.setGeneratedTime(sq);
						boolean saveflag = util.save(bean);
						if(saveflag){
							request.setAttribute("status","Successfully Component Details Saved");
						}else{
							request.setAttribute("status","Transaction Failed");
						}
						
					}
				}
					
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To create Component Details");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
