package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.NonMedicalServicesTbl;
import com.cgsl.neura.bean.ServicesRestrictionTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;

public class NonMedicalServicesDBAction extends DispatchAction {
	
	Utility    util                         =   Utility.getInstance();
	org.apache.log4j.Logger	log			    =   Logger.getLogger(DoctorWiseTokenMangementDBAction.class);	
	NonMedicalServicesDAO dao				=	new NonMedicalServicesDAO();

	public ActionForward saveNonMedicalServices(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(" ------- saveNonMedicalServices --------- "+LoginUserInfo.getUserInfo(request));
		try {
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	=   new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 	=   new SimpleDateFormat("dd/MM/yyyy");
			int tableLength			=	0;
			boolean flag 			= false;
			String discDate         =   "";
  			if(tp.isTokenValid(request,true)) {
  				HttpSession session						=	request.getSession(false);
  				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				 			=	user.getUserName()+"-";
				NonMedicalServicesTbl medicalServ 		=   new NonMedicalServicesTbl();
				MsMatServiceHeaderSpTbl mmsh            =   null;
				MsCustomerSpTbl         mcust			=	null;
				long serverTime 						=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 				=	new java.util.Date(serverTime);
  				if(user.getEmpDetailsTbl()!=null ){
  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
  				}
  				medicalServ.setGeneratedTime(resultdate);
  				medicalServ.setGeneratedBy(genBy);
  				if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equalsIgnoreCase("") ){
  					medicalServ.setCustomerGroup(request.getParameter("customerGroup"));
				}	
  				tableLength  = Integer.parseInt(request.getParameter("serviceTblLength"));
  				String values[] 				=	request.getParameterValues("payerPlan");
  				if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		mcust = new MsCustomerSpTbl();
				   		mcust.setCustomerSpCode(values[i]);
				   		medicalServ.setMsCustomerSpTbl(mcust);
				   		for(int j=1;j<=tableLength;j++){
				   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
					   				mmsh = new MsMatServiceHeaderSpTbl();
					   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
								}	
					   			medicalServ.setMsMatServiceHeaderSpTbl(mmsh);
					   			medicalServ.setIsDelete((byte)0);
					   			NonMedicalServicesTbl medical = new NonMedicalServicesTbl();
					   			medical = dao.isRecordInMedicalServices(request.getParameter("materialId" + j),values[i],request.getParameter("customerGroup"));
								if(medical!=null){
									flag = util.update(medical);
								  }else{
									flag = util.save(medicalServ);
							    }
					   		}
					}
				}
				if(flag){
					 request.setAttribute("mess","Created Successfully ");
				}
  			}
  		}catch(Exception e){
  		    util.printStackTraceMessage(e);
 			log.error(e);	
		}
		return mapping.findForward("success");
		
	}
	
	 public ActionForward searchNonMedicalServices(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		 log.info(" ------- searchNonMedicalServices --------- "+LoginUserInfo.getUserInfo(request));
		 	ArrayList list        =  null;
	  		String custGroup      = "";
	  		String mess = "";
	  		try {
		  		if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equals("")){
		  			custGroup     = request.getParameter("customerGroup");
		  		}
		  		String values[]       =	request.getParameterValues("payerPlan");
		  		String payerNames = "";
		  		String payerNameList = "";
		  		if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		if(payerNames.equals("")){
				   			payerNames = values[i];
				   			payerNameList = values[i];
						}else{
							payerNames = payerNames+"','"+values[i];
							payerNameList = payerNameList+","+values[i];
						}
				   		list = dao.getPayerServicesList(payerNames);
				   		if(list.size()>0){
				   			mess = "";
				   			request.setAttribute("searchButtonClicked","searchButton");
				  		}else{
				  			mess = "There is No Services for this Payer ";
				  		}
				   	}
			   	}
		  		request.setAttribute("servicesList",list);
				request.setAttribute("custGroup",custGroup);
				request.setAttribute("payername",payerNameList);
				request.setAttribute("mess",mess);
	  		}catch(Exception e){
		  		    util.printStackTraceMessage(e);
		 			log.error(e);	
			}
			return mapping.findForward("success");
		  		
	 }
	public ActionForward updateNonMedicalServices(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(" ------- updateNonMedicalServices --------- "+LoginUserInfo.getUserInfo(request));
		try {
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
  			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			int tableLength			=	0;
			boolean flag 			= false;
			String discDate         =   "";
  			if(tp.isTokenValid(request,true)) {
  				HttpSession session						=	request.getSession(false);
  				NonMedicalServicesTbl medicalServ 		=   null;
				MsMatServiceHeaderSpTbl mmsh            =   null;
				MsCustomerSpTbl         mcust			=	null;
				MsCustomerSpTbl mcust1 					= null;
  				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
  				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				/*medicalServ.setUpdatedBy(genBy);
				medicalServ.setUpdatedTime(resultdate);*/
			    Integer medicalId = 0;
				tableLength         = Integer.parseInt(request.getParameter("serviceTblLength"));
				String values[] 	=	request.getParameterValues("payerPlan");
  				if(values !=null &&values.length > 0 ) {
					for(int i=0;i<values.length;i++) {
						mcust = new MsCustomerSpTbl();
				   		mcust.setCustomerSpCode(values[i]);
				   		for(int j=1;j<=tableLength;j++){
					   		 if (request.getParameter("sno" + j)!= null && request.getParameter("sno" + j).equals("on")){
						   		medicalServ 		=   new NonMedicalServicesTbl();
					   			mcust = new MsCustomerSpTbl();
					   			medicalServ.setMsCustomerSpTbl(mcust);
					   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
					   				mmsh = new MsMatServiceHeaderSpTbl();
					   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
								}	
					   			if(request.getParameter("genTime"+ j) != null && !request.getParameter("genTime"+ j).equals("")) {
									medicalServ.setGeneratedTime(sdft.parse(request.getParameter("genTime"+ j)));
								}
								if(request.getParameter("genBy"+ j)!=null && !request.getParameter("genBy"+ j).equals("")){
									medicalServ.setGeneratedBy(request.getParameter("genBy"+ j));
								}
								if(request.getParameter("customerGroup"+j)!=null && !request.getParameter("customerGroup"+ j).equalsIgnoreCase("") ){
				  					medicalServ.setCustomerGroup(request.getParameter("customerGroup"+ j));
								}
				  				if(request.getParameter("payerPlan"+ j)!=null && !request.getParameter("payerPlan"+ j).equalsIgnoreCase("") ){
				  					mcust1 = new MsCustomerSpTbl();
				  					mcust1.setCustomerSpCode(request.getParameter("payerPlan"+ j));
								}
					   			medicalServ.setMsMatServiceHeaderSpTbl(mmsh);
					   			medicalServ.setMsCustomerSpTbl(mcust1);
					   			medicalServ.setUpdatedBy(genBy);
								medicalServ.setUpdatedTime(resultdate);
								medicalServ.setIsDelete((byte)0);
					   		    flag = util.update(medicalServ);
					   		 }else{
						   			medicalServ 		=   new NonMedicalServicesTbl();
						   			mcust = new MsCustomerSpTbl();
						   			medicalServ.setMsCustomerSpTbl(mcust);
						   			medicalServ.setIsDelete((byte)1);
						   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
						   				mmsh = new MsMatServiceHeaderSpTbl();
						   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
									}	
						   			if(request.getParameter("genTime"+ j) != null && !request.getParameter("genTime"+ j).equals("")) {
										medicalServ.setGeneratedTime(sdft.parse(request.getParameter("genTime"+ j)));
									}
									if(request.getParameter("genBy"+ j)!=null && !request.getParameter("genBy"+ j).equals("")){
										medicalServ.setGeneratedBy(request.getParameter("genBy"+ j));
									}
									if(request.getParameter("customerGroup"+j)!=null && !request.getParameter("customerGroup"+ j).equalsIgnoreCase("") ){
					  					medicalServ.setCustomerGroup(request.getParameter("customerGroup"+ j));
									}
					  				if(request.getParameter("payerPlan"+ j)!=null && !request.getParameter("payerPlan"+ j).equalsIgnoreCase("") ){
					  					mcust1 = new MsCustomerSpTbl();
					  					mcust1.setCustomerSpCode(request.getParameter("payerPlan"+ j));
									}
						   			medicalServ.setMsMatServiceHeaderSpTbl(mmsh);
						   			medicalServ.setMsCustomerSpTbl(mcust1);
						   			medicalServ.setUpdatedBy(genBy);
									medicalServ.setUpdatedTime(resultdate);
						   		    flag = util.update(medicalServ);
						   	 }//line no
				   	  }
					}
				}
  				if(flag){
					 request.setAttribute("mess","Updated Successfully");
				}
  			}
  		}catch(Exception e){
  		    util.printStackTraceMessage(e);
 			log.error(e);	
		}
		return mapping.findForward("success");
		
	}
	
	//Services Restriction
	public ActionForward saveServicesRestriction(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(" ------- saveServicesRestriction --------- "+LoginUserInfo.getUserInfo(request));
		try {
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	=   new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 	=   new SimpleDateFormat("dd/MM/yyyy");
			int tableLength			=	0;
			boolean flag 			= false;
			String discDate         =   "";
  			if(tp.isTokenValid(request,true)) {
  				HttpSession session						=	request.getSession(false);
  				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				 			=	user.getUserName()+"-";
				ServicesRestrictionTbl servRest 		=   new ServicesRestrictionTbl();
				MsMatServiceHeaderSpTbl mmsh            =   null;
				MsCustomerSpTbl         mcust			=	null;
				long serverTime 						=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 				=	new java.util.Date(serverTime);
  				if(user.getEmpDetailsTbl()!=null ){
  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
  				}
  				servRest.setGeneratedTime(resultdate);
  				servRest.setGeneratedBy(genBy);
  				if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equalsIgnoreCase("") ){
  					servRest.setCustomerGroup(request.getParameter("customerGroup"));
				}	
  				tableLength  = Integer.parseInt(request.getParameter("serviceTblLength"));
  				String values[] 				=	request.getParameterValues("payerPlan");
  				if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		mcust = new MsCustomerSpTbl();
				   		mcust.setCustomerSpCode(values[i]);
				   		servRest.setMsCustomerSpTbl(mcust);
				   		for(int j=1;j<=tableLength;j++){
				   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
				   				mmsh = new MsMatServiceHeaderSpTbl();
				   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
							}	
				   			servRest.setMsMatServiceHeaderSpTbl(mmsh);
				   			ServicesRestrictionTbl restriction = new ServicesRestrictionTbl();
				   			restriction = dao.isRecordInServiceRestriction(request.getParameter("materialId" + j),values[i],request.getParameter("customerGroup"));
							    if(restriction!=null){
							    		util.update(restriction);
								  }else{
							    	 flag = util.save(servRest);
							    }
				   			}
					}
				}
				if(flag){
					 request.setAttribute("mess","Successfully Created");
				}
  			}
  		}catch(Exception e){
  		    util.printStackTraceMessage(e);
 			log.error(e);	
		}
		return mapping.findForward("success");
		
	}
	
	 public ActionForward searchServicesRestriction(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		 log.info(" ------- searchServicesRestriction --------- "+LoginUserInfo.getUserInfo(request));
		 	ArrayList list        =  null;
	  		String custGroup      = "";
	  		String mess = "";
	  		try{
		  		if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equals("")){
		  			custGroup     = request.getParameter("customerGroup");
		  		}
		  		String values[]       =	request.getParameterValues("payerPlan");
		  		String payerNames = "";
		  		String payerNameList = "";
		  		if(values.length > 0 ) {
				   	for(int i=0;i<values.length;i++) {
				   		if(payerNames.equals("")){
				   			payerNames = values[i];
				   			payerNameList = values[i];
						}else{
							payerNames = payerNames+"','"+values[i];
							payerNameList = payerNameList+","+values[i];
						}
				   		list = dao.getServicesRestrictionList(payerNames);
				   		if(list.size()>0){
				   			mess = "";
				   			request.setAttribute("searchButtonClicked","searchButton");
				  		}else{
				  			mess = "There is No Services for this Payer ";
				  		}
				   	}
			   	}
		  		
				request.setAttribute("servicesList",list);
				request.setAttribute("custGroup",custGroup);
				request.setAttribute("payername",payerNameList);
				request.setAttribute("mess",mess);
		 }catch(Exception e){
			    util.printStackTraceMessage(e);
				log.error(e);	
			}
		return mapping.findForward("success");
	}
	public ActionForward updateServicesRestriction(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(" ------- updateServicesRestriction --------- "+LoginUserInfo.getUserInfo(request));
		try {
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
  			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			int tableLength			=	0;
			boolean flag 			= false;
			String discDate         =   "";
  			if(tp.isTokenValid(request,true)) {
  				HttpSession session						=	request.getSession(false);
  				ServicesRestrictionTbl servRest 		=   null;
				MsMatServiceHeaderSpTbl mmsh            =   null;
				MsCustomerSpTbl         mcust			=	null;
				MsCustomerSpTbl mcust1 					=   null;
  				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
  				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
			    Integer medicalId = 0;
				tableLength         = Integer.parseInt(request.getParameter("serviceTblLength"));
  				String values[] 	=	request.getParameterValues("payerPlan");
  				if(values !=null &&values.length > 0 ) {
					for(int i=0;i<values.length;i++) {
				   		mcust = new MsCustomerSpTbl();
				   		mcust.setCustomerSpCode(values[i]);
				   		for(int j=1;j<=tableLength;j++){
				   		 if (request.getParameter("sno" + j)!= null && request.getParameter("sno" + j).equals("on")){
					   			 servRest = new ServicesRestrictionTbl();
					   			 mcust = new MsCustomerSpTbl();
					   			servRest.setMsCustomerSpTbl(mcust);
					   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
					   				mmsh = new MsMatServiceHeaderSpTbl();
					   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
								}	
				  				if(request.getParameter("customerGroup"+ j)!=null && !request.getParameter("customerGroup"+ j).equalsIgnoreCase("") ){
				  					servRest.setCustomerGroup(request.getParameter("customerGroup"+ j));
								}
				  				if(request.getParameter("payerPlan"+ j)!=null && !request.getParameter("payerPlan"+ j).equalsIgnoreCase("") ){
				  					mcust1 = new MsCustomerSpTbl();
				  					mcust1.setCustomerSpCode(request.getParameter("payerPlan"+ j));
								}
				  				servRest.setMsMatServiceHeaderSpTbl(mmsh);
					   			if(request.getParameter("genTime"+ j) != null && !request.getParameter("genTime"+ j).equals("")) {
					   				servRest.setGeneratedTime(sdft.parse(request.getParameter("genTime"+ j)));
								}
								if(request.getParameter("genBy"+ j)!=null && !request.getParameter("genBy"+ j).equals("")){
									servRest.setGeneratedBy(request.getParameter("genBy"+ j));
								}
								//servRest.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
								//servRest.setGeneratedBy(request.getParameter("genBy"));
				  				servRest.setMsCustomerSpTbl(mcust1);
				  				servRest.setUpdatedBy(genBy);
				  				servRest.setUpdatedTime(resultdate);
				  				servRest.setIsDelete((byte)0);
					   		    flag = util.update(servRest);
				   		 }else{
				   			 servRest = new ServicesRestrictionTbl();
				   			 mcust = new MsCustomerSpTbl();
				   			servRest.setMsCustomerSpTbl(mcust);
				   			if(request.getParameter("materialId" + j)!=null && !request.getParameter("materialId" + j).equalsIgnoreCase("") ){
				   				mmsh = new MsMatServiceHeaderSpTbl();
				   				mmsh.setMaterialServiceSpId((request.getParameter("materialId" + j)));
							}	
			  				if(request.getParameter("customerGroup"+ j)!=null && !request.getParameter("customerGroup"+ j).equalsIgnoreCase("") ){
			  					servRest.setCustomerGroup(request.getParameter("customerGroup"+ j));
							}
			  				if(request.getParameter("payerPlan"+ j)!=null && !request.getParameter("payerPlan"+ j).equalsIgnoreCase("") ){
			  					mcust1 = new MsCustomerSpTbl();
			  					mcust1.setCustomerSpCode(request.getParameter("payerPlan"+ j));
							}
			  				servRest.setMsMatServiceHeaderSpTbl(mmsh);
				   			if(request.getParameter("genTime"+ j) != null && !request.getParameter("genTime"+ j).equals("")) {
				   				servRest.setGeneratedTime(sdft.parse(request.getParameter("genTime"+ j)));
							}
							if(request.getParameter("genBy"+ j)!=null && !request.getParameter("genBy"+ j).equals("")){
								servRest.setGeneratedBy(request.getParameter("genBy"+ j));
							}
							//servRest.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
							//servRest.setGeneratedBy(request.getParameter("genBy"));
			  				servRest.setMsCustomerSpTbl(mcust1);
			  				servRest.setUpdatedBy(genBy);
			  				servRest.setUpdatedTime(resultdate);
			  				servRest.setIsDelete((byte)1);
				   		    flag = util.update(servRest);
				   		 }
				   			   
				   		}
					}
				}
  				if(flag){
					 request.setAttribute("mess","Updated Successfully ");
				}
  			}
  		}catch(Exception e){
  		    util.printStackTraceMessage(e);
 			log.error(e);	
		}
		return mapping.findForward("success");
		
	}
	
}
