package com.cgsl.neura.bloodBank;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DonorRegTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterNationalityTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.sun.enterprise.util.StringUtils;

/**
 * Nov 3, 2012
 * @author anil.kumaro
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class DonorRegDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(DonorRegDBAction.class);
	Utility util						=	Utility.getInstance();
	DonorRegDAO dao						=	new DonorRegDAO();
	DonorRegServiceAction service		=	new DonorRegServiceAction();
	SimpleDateFormat sdf2				=	new SimpleDateFormat(util.getDateFormat());	
	SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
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
		try {
			DonorRegTbl bean 					= 	(DonorRegTbl) form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				MasterTitleTbl title			=	null;
				MasterCountryTbl country		=	null;
				MasterStateTbl state			=	null;
				MasterNationalityTbl nation		=	null;
				MasterReligionTbl religion		=	null;
				MasterBloodGroupTbl blood		=	null;
				MasterGenderTbl gender			=	null;
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					title						=	new MasterTitleTbl();
					title.setTitleId(Integer.parseInt(request.getParameter("title")));
				}
				bean.setMasterTitleTbl(title);
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender=new MasterGenderTbl();
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
				}
				bean.setMasterGenderTbl(gender);
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood	=	new MasterBloodGroupTbl();
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
				}
				bean.setMasterBloodGroupTbl(blood);
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion=new MasterReligionTbl();
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
				}
				bean.setMasterReligionTbl(religion);
				if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
					nation=new MasterNationalityTbl();
					nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
				}
				bean.setMasterNationalityTbl(nation);
				
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					country=new MasterCountryTbl();
					country.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
				}
				bean.setMasterCountryTbl(country);
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state=new MasterStateTbl();
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
				}
				bean.setMasterStateTbl(state);
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}else{
					bean.setDob(null);
				}
				if(request.getParameter("isNeedBlood")!=null && request.getParameter("isNeedBlood").equals("yes")){
					bean.setIsNeedBlood("1");
				}else{
					bean.setIsNeedBlood("0");
				}
				if(request.getParameter("isDonateprv")!=null && request.getParameter("isDonateprv").equals("yes")){
					bean.setIsDonatedPreviously("1");
				}else{
					bean.setIsDonatedPreviously("0");
				}
				if(request.getParameter("isDiscomfort")!=null && request.getParameter("isDiscomfort").equals("yes")){
					bean.setIsDiscomfortDonate("1");
				}else{
					bean.setIsDiscomfortDonate("0");
				}
				if(request.getParameter("remrks")!=null && !request.getParameter("remrks").equals("")){
					bean.setRemarks(request.getParameter("remrks"));
				}else{
					bean.setRemarks(null);
				}
				if(request.getParameter("occassions")!=null && !request.getParameter("occassions").equals("")){
					bean.setNumOfOccations(Integer.parseInt(request.getParameter("occassions")));
				}
				if(request.getParameter("occassion")!=null && !request.getParameter("occassion").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("occassion"));
					bean.setLastDonatedDate(converteddate);
				}
				if(request.getParameter("fax")!=null && !request.getParameter("fax").equals("")){
					bean.setFax(Long.parseLong(request.getParameter("fax")));
				}

				
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
		    	
				if(bean.getFile()!=null && !bean.getFile().equals("")){
					
					FormFile myFile 					= 	bean.getFile();
					if(myFile != null && !myFile.getFileName().equals("")) {
					    String uploadFileName 			= 	myFile.getFileName();
					    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
					    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
					    String fileName					=	"";			   
					    if(fileExt1.equals(".jpeg")) {
					    	fileName					=	"PHOTO"+fileExt1;
					    }else {
					    	fileName    				= 	"PHOTO"+fileExt;
					    }
					    String signaturePath			=	fileName;
					    bean.setDonorImagePath(signaturePath);
					    bean.setDonorImage(myFile.getFileData());
					    bean.getFile().destroy();
					}
				}else{
					bean.setFile(null);
				}
				
		    	//Added by venky
				if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
					String fileName	="PHOTO.png";	
					String png = new String(request.getParameter("photVal"));
					String s[]=png.split(",");
					png			=	 s[1];
					String decoded = StringUtils.replace(png, "%2F", "/");
					byte[] imgBytes = Base64.decodeBase64(decoded);
					bean.setDonorImage(imgBytes);
					bean.setDonorImagePath(fileName);
				}
		    	
		    	String id			=	"";
		    	boolean checkFlag	=	false;
		    	boolean saveflag	=	false;
			    synchronized (this) {
			    	int year = Calendar.getInstance().get(Calendar.YEAR);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					checkFlag	=	dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
					if(checkFlag){
			    		id =  service.getCurrentRunningNumberDonorReg(1002,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			    		if(id!=null && !id.equals("")){
							bean.setDonorId(id);
				            saveflag	=	dao.save(bean);
				            if(saveflag){
				            	service.updateCurrentRunningNumberDonorReg(1002,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				            	request.setAttribute("status","Successfully Generated  DonorID "+id);
				            }else{
								request.setAttribute("status","Failed to do Donor Registration");
							}
						}else{
							request.setAttribute("status","Failed to generate DonorID");
						}
			    	}else{
						request.setAttribute("status","Donor already exists with this record");
					}
			    }//syncronize.....
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		response.setHeader("Cache-Control", "no-cache"); 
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
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			DonorRegTbl bean 					= 	(DonorRegTbl) form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				MasterTitleTbl title			=	null;
				MasterCountryTbl country		=	null;
				MasterStateTbl state			=	null;
				MasterNationalityTbl nation		=	null;
				MasterReligionTbl religion		=	null;
				MasterBloodGroupTbl blood		=	null;
				MasterGenderTbl gender			=	null;
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					title						=	new MasterTitleTbl();
					title.setTitleId(Integer.parseInt(request.getParameter("title")));
				}
				bean.setMasterTitleTbl(title);
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender=new MasterGenderTbl();
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
				}
				bean.setMasterGenderTbl(gender);
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood	=	new MasterBloodGroupTbl();
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
				}
				bean.setMasterBloodGroupTbl(blood);
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion=new MasterReligionTbl();
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
				}
				bean.setMasterReligionTbl(religion);
				if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
					nation=new MasterNationalityTbl();
					nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
				}
				bean.setMasterNationalityTbl(nation);
				
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					country=new MasterCountryTbl();
					country.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
				}
				bean.setMasterCountryTbl(country);
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state=new MasterStateTbl();
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
				}
				bean.setMasterStateTbl(state);
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}else{
					bean.setDob(null);
				}
				if(request.getParameter("isNeedBlood")!=null && request.getParameter("isNeedBlood").equals("yes")){
					bean.setIsNeedBlood("1");
				}else{
					bean.setIsNeedBlood("0");
				}
				if(request.getParameter("isDonateprv")!=null && request.getParameter("isDonateprv").equals("yes")){
					bean.setIsDonatedPreviously("1");
				}else{
					bean.setIsDonatedPreviously("0");
				}
				if(request.getParameter("isDiscomfort")!=null && request.getParameter("isDiscomfort").equals("yes")){
					bean.setIsDiscomfortDonate("1");
				}else{
					bean.setIsDiscomfortDonate("0");
				}
				if(request.getParameter("remrks")!=null && !request.getParameter("remrks").equals("")){
					bean.setRemarks(request.getParameter("remrks"));
				}else{
					bean.setRemarks(null);
				}
			
				if(request.getParameter("occassions")!=null && !request.getParameter("occassions").equals("")){
					bean.setNumOfOccations(Integer.parseInt(request.getParameter("occassions")));
				}
				if(request.getParameter("occassion")!=null && !request.getParameter("occassion").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("occassion"));
					bean.setLastDonatedDate(converteddate);
				}
				if(request.getParameter("fax")!=null && !request.getParameter("fax").equals("")){
					bean.setFax(Long.parseLong(request.getParameter("fax")));
				}
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdfdate.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					bean.setGeneratedTime(sdf.parse(request.getParameter("genTime")));
				}
				
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	util.getDoctorFullName(user.getEmpDetailsTbl());
				DonorRegTbl updateBean=dao.getDonorDetails(bean);
				boolean flag=true;
				if(flag){
					FormFile myFile 					= 	bean.getFile();
					if(myFile != null && !myFile.getFileName().equals("")) {
						String uploadFileName 			= 	myFile.getFileName();
						String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
						String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
						String fileName					=	"";			   
						if(fileExt1.equals(".jpeg")) {
							fileName					=	"PHOTO"+fileExt1;
						}else {
							fileName    				= 	"PHOTO"+fileExt;
						}
						bean.setDonorImage(myFile.getFileData());
						String signaturePath			=	fileName;
						bean.setDonorImagePath(signaturePath);
					}else if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
						String fileName	="PHOTO.png";	
						String png = new String(request.getParameter("photVal"));
						String s[]=png.split(",");
						png			=	 s[1];
						String decoded = StringUtils.replace(png, "%2F", "/");
						byte[] imgBytes = Base64.decodeBase64(decoded);
						bean.setDonorImage(imgBytes);
						bean.setDonorImagePath(fileName);						
					}else if(updateBean!=null && updateBean.getDonorImagePath()!=null && ! updateBean.getDonorImagePath().equals("")){
						bean.setDonorImagePath(updateBean.getDonorImagePath());
						bean.setDonorImage(updateBean.getDonorImage());
					}else{
						bean.setDonorImagePath("");
					}
				}
		    	boolean checkFlag	=	false;
		    	boolean saveflag	=	false;
		    	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		    	java.util.Date resultdate 			=	new java.util.Date(serverTime);
		    	bean.setUpdatedBy(genBy);
		    	bean.setUpdatedTime(resultdate);
		    	checkFlag	=	dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
		    	if(checkFlag){
		    		saveflag	=	util.update(bean);
		    		if(saveflag){
		    			request.setAttribute("status","Successfully Updated  DonorID "+bean.getDonorId());
		    		}else{
		    			request.setAttribute("status","Failed to Update Donor Registration");
		    		}
		    	}else{
		    		request.setAttribute("status","Donor already exists with this record");
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		response.setHeader("Cache-Control", "no-cache"); 
		return mapping.findForward("success");
	}
	public ActionForward searchDonorReg(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		EntityWithPageCount ep	=	dao.searchDonorReg(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//donor Id
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//donor name
				String donorName="";
				if(ed[1]!=null){
					donorName =ed[1].toString();
				}
				if(ed[2]!=null){
					if(donorName.equalsIgnoreCase("")){
						donorName=ed[2].toString();
					}else{
						donorName=donorName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(donorName));
						
				//patient age
				if(ed[3]!=null){
					String age = util.convertDatetoAge(sdf2.format((Date)ed[3]));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient gender
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//blood group
				if(ed[5] !=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//mobile number
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// telephone number
				if(ed[7] != null) {
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// IsNeedOfBlood
				if(ed[8] != null) {
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Address
				if(ed[9] != null) {
					
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				k++;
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
		    String donorID						=	"";
		    if(request.getParameter("donorId")!=null && !request.getParameter("donorId").equals("")){
		    	donorID	=	request.getParameter("donorId");
		    }
		    DonorRegTbl bean	=	(DonorRegTbl)util.getObject("DonorRegTbl","donorId",donorID,0,0);
			request.setAttribute("bean",bean); 
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}

}