package com.cgsl.neura.login;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.LoginRevenueDashBoardVo;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class DashBoardDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(DashBoardDBAction.class);
	DashBoardDAO  dao  	= 	new DashBoardDAO();
	Utility	util				=	Utility.getInstance();
	
	
public ActionForward searchAllDashBoardValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromDate1				=	"";
		String toDate1					=	"";
		Date dateFinal        			=	null;
		Date dateFinal2        			=	null;
	    Date fromDate					=	null;
		Date toDate						=	null;
		JsonArray finalArray 			= 	null;
		JsonObject object				= 	null;
		SimpleDateFormat sdf1			=	new SimpleDateFormat("dd/MM/yyyy");
		boolean flagCheckForCurrentDate =   true;
		try {
			
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate1		=	request.getParameter("fromDate");
				dateFinal	    =	util.convertStringToDateFormat(fromDate1);
			}
			if(request.getParameter("toDate")!=null &&  !request.getParameter("fromDate").equals("")){
				toDate1			=	request.getParameter("toDate");
				dateFinal2 		=   util.convertStringToDateFormat(toDate1);
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			 finalArray 		= 	new JsonArray();
			 object				= 	new JsonObject();
			 
			 double discountValue     = 0.0;
			 //double refundValue       = 0.0;
			// double cancelledValue    = 0.0;
			 //double outStanding       = 0.0;
			 double  outstandamt         = 0.0; 	//  first dash board values 
			 double  discountAmt      = 0.0;	//  first dash board values 
			 double  refundAmt        = 0.0;	//  first dash board values 
			 double  cancellationAmt  = 0.0;	//  first dash board values 
			 double  authorizeAmt     = 0.0;	//  first dash board values 
			// double discPercentage 	= 0.0;		//  first dash board values 
			 
			 double regcollect			 = 0.0;   	//  second dash board values  
			 double opcollect		=  0.0;  	//   second dash board values
			 double ipcollect 	=  0.0;  	//   second dash board values
			 double deposite =0.0;
			 
			 double  ipAmt           = 0.0;     // for  3rd dash board values 
			 double  opAmt           = 0.0;     // for  3rd dash board values
			 double  opPharmacyAmt   = 0.0;     // for  3rd dash board values
			 double  diagnosticsAmt  = 0.0;     // for  3rd dash board values
			 double  registrationAmt = 0.0;     // for  3rd dash board values
			 
			 double  oppatientcount        = 0.0;     // for  4th dash board values 
			 double  ippatientcount      = 0.0;     // for  4th dash board values
			 double  daycarepat   = 0.0;  
			 double diagpatcount =0.0;
			 double healthCheckct=0.0;
			 double emgpatcount=0.0;
			 double procpatcount=0.0;
			 double radthpatcount=0.0;
			 
			 String discountDesc     = "";
			 String amtCategory   	 = "";
			 String cashCategory 	 = "" ;
			 String netCategory 	 = "" ;
			 String patientCategory 	 = "" ;
			 //String creditAmnt       = "Credit";
			// String cashAmnt		 = "Cash"; 
			
			 JsonArray amtCategoryItr			=	new JsonArray();
			 JsonArray amtCashItr				=	new JsonArray();			
			 JsonArray netCategoryItr			=	new JsonArray();
			 JsonArray patientCategoryItr			=	new JsonArray();
			
			
			 
			 ArrayList opDiscountsCollection		=	dao.getOPNetCollection(fromDate,toDate);  // op discount ,refund,cancelled, out standing amt  
			 ArrayList cashCollection				=	dao.getCashCollectionByCashCredit(fromDate,toDate);   // cash ,credit amt collect from the patient 
			 ArrayList netCollection				=	dao.getDailyNetCollection(fromDate,toDate);   // Daily Net Collection from the patient 
			 ArrayList ipPatientCount				=	dao.getIPPatientCount(fromDate,toDate);  
			 // long dateDiff1      = 0l;
			// long dateDiff    				=   0l;
			 /*if(fromDate!=null){
				dateDiff                    =  ExpiryDateCheck.dateDifferenceWithOrderDate(fromDate, new Date(System.currentTimeMillis()));
			 }
			 if(toDate!=null){
				dateDiff1                    =  ExpiryDateCheck.dateDifferenceWithOrderDate(toDate, new Date(System.currentTimeMillis()));
			 }*/
				/*if(dateDiff1>0){
					flagCheckForCurrentDate 	= false;
				}*/
			
				if(opDiscountsCollection != null ){
					Iterator itr					=	opDiscountsCollection.iterator();
					while(itr.hasNext()) {
						Object[] obj 	= 	(Object[])itr.next();
						
						
						if(obj[0]!=null){
							amtCategory 	= 	obj[0].toString();
							amtCategoryItr.add(new JsonPrimitive(obj[0].toString()));
							if(amtCategory.equals("OUTSTANDING AMOUNT") && obj[1].toString()!=null) {
								outstandamt 	= 	outstandamt+Double.parseDouble((obj[1].toString()));
							} else if(amtCategory.equals("REFUND AMOUNT") && obj[1].toString()!=null) {
								refundAmt 	= 	refundAmt+Double.parseDouble((obj[1].toString()));
							}
						}
					}				
				}
				
				if(cashCollection != null ) {
					Iterator itr					=	cashCollection.iterator();
					while(itr.hasNext()) {
						Object[] obj 	= 	(Object[])itr.next();
						if(obj[0]!=null){
							cashCategory 	= 	obj[0].toString();
							amtCashItr.add(new JsonPrimitive(obj[0].toString()));
							if(cashCategory.equals("REGISTRATION AMOUNT") && obj[1].toString()!=null) {
								regcollect 	= 	regcollect+Double.parseDouble((obj[1].toString()));
							} else if(cashCategory.equals("OP") && obj[1].toString()!=null) {
								opcollect 	= 	opcollect+Double.parseDouble((obj[1].toString()));
							} else if(cashCategory.equals("IP") && obj[1].toString()!=null) {
								ipcollect 	= 	ipcollect+Double.parseDouble((obj[1].toString()));
							} else if(cashCategory.equals("DEPOSITE") && obj[1].toString()!=null) {
								deposite 	= 	deposite+Double.parseDouble((obj[1].toString()));
							} 
													
						}
					}				
				}
				
				
				if(netCollection != null ){
					Iterator itr					=	netCollection.iterator();
					while(itr.hasNext()) {
						Object[] obj 	= 	(Object[])itr.next();
						
						if(obj[0]!=null){
							netCategory 	= 	obj[0].toString();
							netCategoryItr.add(new JsonPrimitive(obj[0].toString()));
							if(netCategory.equals("IP") && obj[1].toString()!=null) {
								ipAmt 	= 	ipAmt+Double.parseDouble((obj[1].toString()));
							} else if(netCategory.equals("OP") && obj[1].toString()!=null) {
								opAmt 	= 	opAmt+Double.parseDouble((obj[1].toString()));
							} else if(netCategory.equals("DIAGNOSTICS") && obj[1].toString()!=null) {
								diagnosticsAmt 	= 	diagnosticsAmt+Double.parseDouble((obj[1].toString()));
							} else if(netCategory.equals("OP PHARMACY") && obj[1].toString()!=null) {
								opPharmacyAmt 	= 	opPharmacyAmt+Double.parseDouble((obj[1].toString()));
							}else if(netCategory.equals("REGISTRATION AMOUNT") && obj[1].toString()!=null) {
								registrationAmt 	= 	registrationAmt+Double.parseDouble((obj[1].toString()));
							}						
						}
					}				
				}
				
				if(ipPatientCount != null ){
					Iterator itr					=	ipPatientCount.iterator();
					while(itr.hasNext()) {
						Object[] obj 	= 	(Object[])itr.next();
						if(obj[0]!=null){
							patientCategory 	= 	obj[0].toString();
							patientCategoryItr.add(new JsonPrimitive(obj[0].toString()));
							if(patientCategory.equals("OP PATIENT COUNT") && obj[1].toString()!=null) {
								oppatientcount 	= 	oppatientcount+Double.parseDouble((obj[1].toString()));
							} else if(patientCategory.equals("IP PATIENT COUNT") && obj[1].toString()!=null) {
								ippatientcount 	= 	ippatientcount+Double.parseDouble((obj[1].toString()));
							} else if(patientCategory.equals("DAYCARE PATIENT COUNT") && obj[1].toString()!=null) {
								daycarepat 	= 	daycarepat+Double.parseDouble((obj[1].toString()));
							}else if(patientCategory.equals("DIAGNOSTICS PATIENT COUNT") && obj[1].toString()!=null) {
								diagpatcount 	= 	diagpatcount+Double.parseDouble((obj[1].toString()));
							}else if(patientCategory.equals("HEALTH CHECK PATIENT COUNT") && obj[1].toString()!=null) {
								healthCheckct 	= 	healthCheckct+Double.parseDouble((obj[1].toString()));
							}else if(patientCategory.equals("EMERGENCY PATIENT COUNT") && obj[1].toString()!=null) {
								emgpatcount 	= 	emgpatcount+Double.parseDouble((obj[1].toString()));
							}else if(patientCategory.equals("PROCEDURES PATIENT COUNT") && obj[1].toString()!=null) {
								procpatcount 	= 	procpatcount+Double.parseDouble((obj[1].toString()));
							}else if(patientCategory.equals("RADIOTHERAPHY PATIENT COUNT") && obj[1].toString()!=null) {
								radthpatcount 	= 	radthpatcount+Double.parseDouble((obj[1].toString()));
							}													
						}
					}				
				}
				
				
				object.addProperty("grossAmt",outstandamt );	
				object.addProperty("discountAmt",discountAmt );	
				object.addProperty("refundAmt",refundAmt );	
				object.addProperty("cancellationAmt",cancellationAmt );	
				object.addProperty("authorizeAmt",authorizeAmt );
				
				object.addProperty("cashAmt",regcollect );	
				object.addProperty("creditAmt",opcollect );	
				object.addProperty("insuranceAmt",ipcollect );	
				object.addProperty("deposite",deposite );	
				//object.addProperty("Credit",creditAmnt );	
				
				object.addProperty("ipAmt",ipAmt );	
				object.addProperty("opAmt",opAmt );	
				object.addProperty("diagnosticsAmt",diagnosticsAmt );	
				object.addProperty("opPharmacyAmt",opPharmacyAmt );	
				object.addProperty("registrationAmt",registrationAmt );
				
				object.addProperty("cashPatient",oppatientcount );	
				object.addProperty("creditPatient",ippatientcount );	
				object.addProperty("insurancePatient",daycarepat );	
				object.addProperty("diagpatcount",diagpatcount );	
				object.addProperty("healthCheckct",healthCheckct);
				object.addProperty("emgpatcount", emgpatcount);
				object.addProperty("procpatcount", procpatcount);
				object.addProperty("radthpatcount", radthpatcount);
				
				
			object.addProperty("discountDesc",discountDesc );	
			object.addProperty("discountValue",discountValue );
			
			object.add("amtCategoryItr",amtCategoryItr);     // Iterator value for first ceo dash board
			object.add("amtCashItr",amtCashItr );           // Iterator value for second ceo dash board
			object.add("netCategoryItr",netCategoryItr );     // Iterator value for third ceo dash board
			object.add("patientCategoryItr",patientCategoryItr );  // Iterator value for 4th ceo dash board
			
			finalArray.add(object);
			response.setContentType("text/html");
			response.getWriter().print("{\"Dashboard\":"+finalArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush(); 
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
	}catch (Exception e) {
		e.printStackTrace();
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
	}
	//varshini added 
	

	public ActionForward searchLoginRevenueDashBoardValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1				=	"";
		String toDate1					=	"";
		Date fromDate					=	null;
		Date toDate						=	null;
		try {
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate1		=	request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null &&  !request.getParameter("fromDate").equals("")){
				toDate1			=	request.getParameter("toDate");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			 ArrayList<Object[]> list	=	new ArrayList<Object[]>();
			 list				=	dao.getLoginRevenueDashBoardReport(fromDate,toDate);   
			 ArrayList<LoginRevenueDashBoardVo> finalList	=	 new ArrayList<LoginRevenueDashBoardVo>();
				
			 Iterator it	=	list.iterator();
				
			 while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					LoginRevenueDashBoardVo vo	=	 new LoginRevenueDashBoardVo();
					if(obj.length>0 && obj[0]!=null ){
						vo.setDoctorName(obj[0].toString());
					}else{
						vo.setDoctorName("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setDepartment(obj[1].toString());
					}else{
						vo.setDepartment("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setGross(Integer.parseInt(obj[2].toString()));
					}else{
						vo.setGross(0);
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setRevenue(Double.parseDouble(obj[3].toString()));
					}else{
						vo.setRevenue(0.00);
					}
					finalList.add(vo);
					
				}
				
				
			}
			 if(finalList.size()==0){
				 LoginRevenueDashBoardVo vo1 = new LoginRevenueDashBoardVo();
				 finalList.add(vo1);			
			}
			  request.setAttribute("fromDate", fromDate);
		      request.setAttribute("toDate", toDate);
		      request.setAttribute("revenueList", finalList);
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	//varshini added 
	
	
}
