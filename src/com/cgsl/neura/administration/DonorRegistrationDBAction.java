package com.cgsl.neura.administration;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.DonorDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDonorTypeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterNationalityTbl;
import com.cgsl.neura.bean.MasterOrganTypeTbl;
import com.cgsl.neura.bean.MasterRelationTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.QRCodeGenerator;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * @author Govindaraju
 *
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class DonorRegistrationDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(DonorRegistrationDBAction.class);
	Utility util =Utility.getInstance();
	DonorRegistrationDAO dao	=	new DonorRegistrationDAO();
	public ActionForward donarSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DonorDetailsTbl bean 		=   (DonorDetailsTbl)form;
				MasterReligionTbl religion	=	new MasterReligionTbl();
				MasterOrganTypeTbl organ	=	new MasterOrganTypeTbl();
				MasterGenderTbl gender		=	new MasterGenderTbl();
				EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
				MasterStateTbl state		=	new MasterStateTbl();
				MasterRelationTbl relation	=	new MasterRelationTbl();
				MasterDonorTypeTbl donortype=	new MasterDonorTypeTbl();
				MasterCountryTbl country	=	new MasterCountryTbl();
				PatientDetailsTbl patDetails=   new PatientDetailsTbl();
				MasterLanguageTbl lang 		=	new MasterLanguageTbl();
				MasterNationalityTbl nation =	new MasterNationalityTbl();
				MasterTitleTbl tiles		=	new MasterTitleTbl();
				MasterBloodGroupTbl blood   =	new MasterBloodGroupTbl();
				HttpSession session			=	request.getSession(false);
				
				if(request.getParameter("donorTypeId")!=null && !request.getParameter("donorTypeId").equals("")){
					donortype.setDonorTypeId(Integer.parseInt(request.getParameter("donorTypeId")));
					bean.setMasterDonorTypeTbl(donortype);
				}
				if(request.getParameter("organTypeId")!=null && !request.getParameter("organTypeId").equals("")){
					organ.setOrganTypeId(Integer.parseInt(request.getParameter("organTypeId")));
					bean.setMasterOrganTypeTbl(organ);
				}
				if(request.getParameter("donarDetails")!=null && !request.getParameter("donarDetails").equals("")){
					bean.setDonarDetails(request.getParameter("donarDetails"));
				}
				
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					tiles.setTitleId(Integer.parseInt(request.getParameter("title")));
					bean.setMasterTitleTbl(tiles);
				}
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
					bean.setMasterGenderTbl(gender);
				}
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
					bean.setMasterBloodGroupTbl(blood);
				}
				if(request.getParameter("maritalStatus")!=null && !request.getParameter("maritalStatus").equals("")){
					bean.setMaritalStatus(request.getParameter("maritalStatus"));
				}
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
					bean.setMasterReligionTbl(religion);
				}
				if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
					nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
					bean.setMasterNationalityTbl(nation);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
					bean.setMasterLanguageTbl(lang);
				}
				if(request.getParameter("phone")!=null && !request.getParameter("phone").equals("")){
					bean.setPhone(Long.parseLong(request.getParameter("phone")));
				}			
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					country.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
					bean.setMasterCountryTbl(country);
				}
				
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
					bean.setMasterStateTbl(state);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					bean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patDetails.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(patDetails);
				}
				if(request.getParameter("relationId")!=null && !request.getParameter("relationId").equals("")){
					relation.setRelationId(Integer.parseInt(request.getParameter("relationId")));
					bean.setMasterRelationTbl(relation);
				}
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}
				if(request.getParameter("donorHistory")!=null && !request.getParameter("donorHistory").equals("")){
					bean.setDonorHistory(request.getParameter("donorHistory"));
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				boolean flag=dao.checkPatientAvailability(bean,util.getDateFormat());
				Date date=new Date();
				int year = Calendar.getInstance().get(Calendar.YEAR);
				Calendar cal = Calendar.getInstance();
		    	cal.getTime();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
				if(flag==false){
					String id = util.getCurrentRunningNumber(1002,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && id!=""){
						bean.setDonarId(id);
						Properties imgProperty  = new Properties(); 
						InputStream inStream = Thread.currentThread().getContextClassLoader()
				                .getResourceAsStream("MailProperties.properties");
						try {     
							imgProperty.load(inStream);   
						} catch (IOException e) {    
								log.error(e);    
						} 
						String jboss_home					=	System.getenv("JBOSS_HOME");
						String imgPath						=	jboss_home+imgProperty.getProperty("imagePath");
						File master							=	new File(imgPath);
						if(!master.exists()) {
							master.mkdir();
						}
						String patPath						=	imgPath+"/"+bean.getDonarId();
						File f								=	new File(patPath);
						if(!f.exists()) {
							f.mkdir();
						}
						FormFile myFile 					= 	bean.getFile();
						if(myFile != null && !myFile.getFileName().equals("")) {
						    String uploadFileName 			= 	myFile.getFileName();
						    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
						    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
						    String fileName					=	"";			   
						    if(fileExt1.equals(".jpeg")) {
						    	fileName					=	"LOGO"+fileExt1;
						    }else {
						    	fileName    				= 	"LOGO"+fileExt;
						    }
						    if(!fileName.equals("")) {  
					            File fileToCreate 			= 	new File(patPath, fileName);
					         //   fileToCreate.deleteOnExit();
					            FileOutputStream fileOutStream 	= 	new FileOutputStream(fileToCreate);
					            fileOutStream.write(myFile.getFileData());
					            fileOutStream.flush();
					            fileOutStream.close();
					        }
						    String signaturePath			=	fileName;
						    bean.setDonorImagePath(signaturePath);
						}
						BufferedImage image = null;
						if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
							String str	=request.getRealPath("/");	
							String filePath=str+"/Prints/"+request.getParameter("photVal")+".png";
							String fileName	="LOGO.png";	
							 if(!fileName.equals("")) { 
								 File imagefile = new File(filePath);
								 image = ImageIO.read(imagefile);
								 File fileToCreate 			= 	new File(patPath, fileName);
							//	 fileToCreate.deleteOnExit();
								 ImageIO.write(image, "png",fileToCreate);
							 }
							 String signaturePath			=	fileName;
							 bean.setDonorImagePath(signaturePath);
						}
						//QR Code Generation....
						String qrFileName					=	bean.getDonarId()+".jpeg";
						QRCodeGenerator.getQRCode(bean.getDonarId(),patPath,qrFileName);
						//QR Code Generation.End..
						bean.setGeneratedBy(genBy);
						boolean saveflag=util.save(bean);
						if(saveflag){
							util.updateCurrentRunningNumber(1002,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							if(request.getParameter("bldGrp")!=null && !request.getParameter("bldGrp").equals("") && request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								dao.updatePatientBloodGroup(request.getParameter("patientId"),Integer.parseInt(request.getParameter("bldGrp")));
							}
							request.setAttribute("status","Successfully saved with DonarId:-"+id);
							request.setAttribute("tempDonarId", id);
						}else{
							request.setAttribute("donorbean",bean);
							request.setAttribute("status","Failed Donar Registration");
						}
					}
				}else{
					request.setAttribute("donorbean",bean);
					request.setAttribute("status","Donor already exists with this record");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward donarUpdate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				DonorDetailsTbl bean 		=   (DonorDetailsTbl)form;
				MasterReligionTbl religion	=	new MasterReligionTbl();
				MasterOrganTypeTbl organ	=	new MasterOrganTypeTbl();
				MasterGenderTbl gender		=	new MasterGenderTbl();
				EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
				MasterStateTbl state		=	new MasterStateTbl();
				MasterRelationTbl relation	=	new MasterRelationTbl();
				MasterDonorTypeTbl donortype=	new MasterDonorTypeTbl();
				MasterCountryTbl country	=	new MasterCountryTbl();
				PatientDetailsTbl patDetails=   new PatientDetailsTbl();
				MasterLanguageTbl lang 		=	new MasterLanguageTbl();
				MasterNationalityTbl nation =	new MasterNationalityTbl();
				MasterTitleTbl tiles		=	new MasterTitleTbl();
				MasterBloodGroupTbl blood   =	new MasterBloodGroupTbl();
				HttpSession session			=	request.getSession(false);
				if(request.getParameter("donarId")!=null && !request.getParameter("donarId").equals("")){
					bean.setDonarId(request.getParameter("donarId"));
				}
				if(request.getParameter("donorTypeId")!=null && !request.getParameter("donorTypeId").equals("")){
					donortype.setDonorTypeId(Integer.parseInt(request.getParameter("donorTypeId")));
					bean.setMasterDonorTypeTbl(donortype);
				}
				if(request.getParameter("organTypeId")!=null && !request.getParameter("organTypeId").equals("")){
					organ.setOrganTypeId(Integer.parseInt(request.getParameter("organTypeId")));
					bean.setMasterOrganTypeTbl(organ);
				}
				if(request.getParameter("donarDetails")!=null && !request.getParameter("donarDetails").equals("")){
					bean.setDonarDetails(request.getParameter("donarDetails"));
				}
				
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					tiles.setTitleId(Integer.parseInt(request.getParameter("title")));
					bean.setMasterTitleTbl(tiles);
				}
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
					bean.setMasterGenderTbl(gender);
				}
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
					bean.setMasterBloodGroupTbl(blood);
				}
				if(request.getParameter("maritalStatus")!=null && !request.getParameter("maritalStatus").equals("")){
					bean.setMaritalStatus(request.getParameter("maritalStatus"));
				}
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
					bean.setMasterReligionTbl(religion);
				}
				if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
					nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
					bean.setMasterNationalityTbl(nation);
				}
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
					bean.setMasterLanguageTbl(lang);
				}
				if(request.getParameter("phone")!=null && !request.getParameter("phone").equals("")){
					bean.setPhone(Long.parseLong(request.getParameter("phone")));
				}			
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					country.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
					bean.setMasterCountryTbl(country);
				}
				
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
					bean.setMasterStateTbl(state);
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patDetails.setPatientId(request.getParameter("patientId"));
					bean.setPatientDetailsTbl(patDetails);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					bean.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("relationId")!=null && !request.getParameter("relationId").equals("")){
					relation.setRelationId(Integer.parseInt(request.getParameter("relationId")));
					bean.setMasterRelationTbl(relation);
				}
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}
				if(request.getParameter("donorHistory")!=null && !request.getParameter("donorHistory").equals("")){
					String donorHistory = request.getParameter("donorHistory").replace("\\r","\\n");
					bean.setDonorHistory(donorHistory);
				}
				DonorDetailsTbl updateBEan=dao.getDonarDetails(bean);
			    Properties imgProperty  = new Properties(); 
				InputStream inStream = Thread.currentThread().getContextClassLoader()
						.getResourceAsStream("MailProperties.properties");
				try {     
					imgProperty.load(inStream);   
				} catch (IOException e) {    
						log.error(e);    
				} 
				String jboss_home					=	System.getenv("JBOSS_HOME");
				String imgPath						=	jboss_home+imgProperty.getProperty("imagePath");
				File master							=	new File(imgPath);
				if(!master.exists()) {
					master.mkdir();
				}
				String patPath						=	imgPath+"/"+bean.getDonarId();
				File f								=	new File(patPath);
				if(!f.exists()) {
					f.mkdir();
				}
				FormFile myFile 					= 	bean.getFile();
				if(myFile != null && !myFile.getFileName().equals("")) {
				    String uploadFileName 			= 	myFile.getFileName();
				    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
				    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-5),uploadFileName.length());
				    String fileName					=	"";			   
				    if(fileExt1.equals(".jpeg")) {
				    	fileName					=	"LOGO"+fileExt1;
				    }else {
				    	fileName    				= 	"LOGO"+fileExt;
				    }
				    if(!fileName.equals("")) {  
			            File fileToCreate 			= 	new File(patPath, fileName);
			        //    fileToCreate.deleteOnExit();
			            FileOutputStream fileOutStream 	= 	new FileOutputStream(fileToCreate);
			            fileOutStream.write(myFile.getFileData());
			            fileOutStream.flush();
			            fileOutStream.close();
			        }
				    String signaturePath			=	fileName;
				    bean.setDonorImagePath(signaturePath);
				}else if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
					BufferedImage image = null;
					String str	=request.getRealPath("/");	
					String filePath=str+"/Prints/"+request.getParameter("photVal")+".png";
					String fileName	="LOGO.png";	
					 if(!fileName.equals("")) { 
						 File imagefile = new File(filePath);
						 image = ImageIO.read(imagefile);
						 File fileToCreate 			= 	new File(patPath, fileName);
					//	 fileToCreate.deleteOnExit();
						 ImageIO.write(image, "png",fileToCreate);
					 }
					 String signaturePath			=	fileName;
					 bean.setDonorImagePath(signaturePath);
				}else if(updateBEan.getDonorImagePath()!=null && ! updateBEan.getDonorImagePath().equals("")){
					bean.setDonorImagePath(updateBEan.getDonorImagePath());
				}else{
					bean.setDonorImagePath("");
				}
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				boolean flag=dao.checkPatientAvailability(bean,util.getDateFormat());
				Date date=new Date();
				Calendar cal = Calendar.getInstance();
		    	cal.getTime();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
				if(flag==false){
						bean.setGeneratedBy(genBy);
						boolean saveflag=util.update(bean);
						if(saveflag){
							if(request.getParameter("bldGrp")!=null && !request.getParameter("bldGrp").equals("") && request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								dao.updatePatientBloodGroup(request.getParameter("patientId"),Integer.parseInt(request.getParameter("bldGrp")));
							}
							request.setAttribute("status","Successfully updated  Donar");
							request.setAttribute("tempDonarId",bean.getDonarId());
						}else{
							request.setAttribute("donorbean",bean);
							request.setAttribute("status","Failed to create donor");
						}
				}else{
					request.setAttribute("donorbean",bean);
					request.setAttribute("status","Donor already exists with this record");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<DonorDetailsTbl> list	=	new ArrayList<DonorDetailsTbl>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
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
		EntityWithPageCount ep	=	dao.searchDonor(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(DonorDetailsTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getDonarId()));
				
				if(l.getFirstName()!=null && !l.getFirstName().equals("") && l.getMiddleName()!=null  && !l.getMiddleName().equals("") && l.getLastName()!=null   && !l.getLastName().equals("")){
					row.add(new JsonPrimitive(l.getFirstName()+" "+l.getMiddleName()+" "+l.getLastName()));
				}else if(l.getFirstName()!=null && !l.getFirstName().equals("") && l.getMiddleName()!=null && !l.getMiddleName().equals("") ){
					row.add(new JsonPrimitive(l.getFirstName()+" "+l.getMiddleName()));
				}else if(l.getFirstName()!=null && !l.getFirstName().equals("") && l.getLastName()!=null   && !l.getLastName().equals("") ){
					row.add(new JsonPrimitive(l.getFirstName()+" "+l.getLastName()));
				}else if(l.getMiddleName()!=null && !l.getMiddleName().equals("") && l.getLastName()!=null   && !l.getLastName().equals("") ){
					row.add(new JsonPrimitive(l.getMiddleName()+" "+l.getLastName()));
				}else if(l.getFirstName()!=null && !l.getFirstName().equals("")){
					row.add(new JsonPrimitive(l.getFirstName()));
				}else if(l.getMiddleName()!=null && !l.getMiddleName().equals("")){
					row.add(new JsonPrimitive(l.getMiddleName()));
				}else if(l.getLastName()!=null && !l.getLastName().equals("")){
					row.add(new JsonPrimitive(l.getLastName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterGenderTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterGenderTbl().getGenderDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterBloodGroupTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterBloodGroupTbl().getBloodGroupDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDob()!=null){
					String date=util.convertDateFormat(l.getDob());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPhone().toString()!=null){
					row.add(new JsonPrimitive(l.getPhone().toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCity()!=null){
					row.add(new JsonPrimitive(l.getCity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCountryTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterCountryTbl().getCountryDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStateTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterStateTbl().getStateDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPincode()!=null){
					row.add(new JsonPrimitive(l.getPincode()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			DonorDetailsTbl dvo				=	(DonorDetailsTbl)form;
			String donar_id							=	request.getParameter("donarId");
			ArrayList arrayList =util.tableDetails("DonorDetailsTbl", "donarId",donar_id );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				dvo				=	(DonorDetailsTbl)it.next();
			}
			request.setAttribute("donorbean", dvo);
			request.setAttribute("buttonText",new String("update"));
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward print(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			DonorDetailsTbl bean = new DonorDetailsTbl();
			String donarId = request.getParameter("tempdonarId");
			bean.setDonarId(donarId);
			bean = dao.getDonarDetails(bean);
			Utility util = Utility.getInstance();
			String state="";
			String country="";
			String age= "";
			try{
				if(bean.getMasterStateTbl()!=null)
					state = bean.getMasterStateTbl().getStateDesc();
				if(bean.getMasterCountryTbl()!=null)
					country = bean.getMasterCountryTbl().getCountryDesc();
				if(bean.getDob()!=null && !bean.getDob().equals("") && !bean.getDob().equals("null")){
					SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
					String dob=sdf.format(bean.getDob());
					age = util.convertDatetoAge(dob);
				}	
			}catch(Exception e){
				log.error(e);
			}
			String date = "";
			String title="";
			try{
				date = util.convertDateFormat(bean.getGeneratedDate());
				title = bean.getMasterTitleTbl().getTitleDesc();//util.getTitleDescFromId(regform.getTitle());
			}catch(Exception e){
				log.error(e);
			}
			Document document = new Document(PageSize.A4, 7, 7, 10, 10);
			String str = request.getRealPath("/");
			str = str+"/Prints/PatientReport"+bean.getDonarId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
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
			PdfPTable table=new PdfPTable(2);
			Rectangle pageSize = new Rectangle(1200,800);
			pageSize.setBackgroundColor(new Color(120,100,140));
			int a[] = {190,190};
			table.setWidths(a);
			Chunk chunk = new Chunk("DONOR REGISTRATION CARD");
			chunk.setTextRenderMode(PdfContentByte.TEXT_RENDER_MODE_FILL_STROKE, 0.3f, new Color(0xFc, 0x00, 0x00));
			PdfPCell cell = new PdfPCell (new Paragraph(chunk));
				cell.setColspan(2);
				cell.setHorizontalAlignment (com.lowagie.text.Element.ALIGN_CENTER);
				cell.setBackgroundColor (new Color (168, 126, 218));
				table.addCell(cell);
			PdfPCell cell11 = new PdfPCell (new Paragraph("                    ",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				cell.setHorizontalAlignment (com.lowagie.text.Element.ALIGN_CENTER);
				cell11.setBackgroundColor (new Color (128, 200, 128));
				table.addCell(cell11);
			cell.setHorizontalAlignment (com.lowagie.text.Element.ALIGN_CENTER);
				cell11.setBackgroundColor (new Color (128, 200, 128));
				table.addCell(cell11);
			PdfPCell cell1 = new PdfPCell (new Paragraph("Registration No",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell1);
			PdfPCell c = new PdfPCell (new Paragraph(""+donarId,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(c);
			PdfPCell cell4 = new PdfPCell (new Paragraph("Donar Name",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell4);
			PdfPCell f = new PdfPCell (new Paragraph(""+title+"."+bean.getFirstName()+"  "+bean.getMiddleName()+"  "+bean.getLastName(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(f);
			PdfPCell cell5 = new PdfPCell (new Paragraph("Age/Sex",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell5);
			PdfPCell g = new PdfPCell (new Paragraph(""+age+"/"+bean.getMasterGenderTbl().getGenderDesc().substring(0,1),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(g);
			PdfPCell cell6 = new PdfPCell (new Paragraph("Blood Group",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell6);
			PdfPCell h = new PdfPCell (new Paragraph(""+bean.getMasterBloodGroupTbl().getBloodGroupDesc(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(h);	
			PdfPCell cell7 = new PdfPCell (new Paragraph("Address",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell7);
			PdfPCell i = new PdfPCell (new Paragraph(""+bean.getHsno()+", "+bean.getStreet()+", "+bean.getCity(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(i);
			PdfPCell cell8 = new PdfPCell (new Paragraph("Contact number",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell8);
			PdfPCell j = new PdfPCell (new Paragraph(""+bean.getPhone(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(j);
			PdfPCell cell9 = new PdfPCell (new Paragraph("State",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell9);
			PdfPCell k = new PdfPCell (new Paragraph(""+state,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(k);
			PdfPCell cell0= new PdfPCell (new Paragraph("Country",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell0);
			PdfPCell l= new PdfPCell (new Paragraph(""+country,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(l);
			PdfPCell cell13 =new PdfPCell (new Paragraph("Registration Date",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell13);
			PdfPCell m =new PdfPCell (new Paragraph(""+date,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(m);
				document.add(table);
				document.close();
				request.setAttribute("PrintPatientId",donarId);
			} catch (Exception e) { 
				log.error(e);
			}
		return mapping.findForward("success");
	}
	
	public ActionForward DonorSearchReset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		request.setAttribute("dvo",null);
		return mapping.findForward("success");
	}
    
	/**
	 * To Search IPD Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */	
	public ActionForward searchPatientIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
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
		list					=	dao.searchEpisodeIPD(fromDate,toDate);
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	list.size();
		List<EpisodeDetailsTbl> episode 	= 	new LinkedList<EpisodeDetailsTbl>();
		for(EpisodeDetailsTbl ed : list){
			if((ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getPatientId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getEpisodeId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getEpisodeType().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getStatus().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId().toString().toLowerCase().contains(param.sSearch.toLowerCase()))) {
				episode.add(ed); // add episode that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	episode.size(); // number of episodes that match search criterion should be returned
		final int sortColumnIndex			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(episode, new Comparator<EpisodeDetailsTbl>() {
			//@Override
			public int compare(EpisodeDetailsTbl ed1, EpisodeDetailsTbl ed2) {	
				switch(sortColumnIndex) {
					case 0:
						return ed1.getPatientDetailsTbl().getPatientId().compareTo(ed2.getPatientDetailsTbl().getPatientId()) * sortDirection;
					case 2:
						return ed1.getEpisodeId().compareTo(ed2.getEpisodeId()) * sortDirection;
					case 3:
						return ed1.getEpisodeType().compareTo(ed2.getEpisodeType()) * sortDirection;
					case 4:
						return ed1.getGeneratedDate().compareTo(ed2.getGeneratedDate()) * sortDirection;
					case 5:
						return ed1.getStatus().compareTo(ed2.getStatus()) * sortDirection;
				}
				return 0;
			}
		});
		if(episode.size() < param.iDisplayStart + param.iDisplayLength) {
			episode 						= 	episode.subList(param.iDisplayStart, episode.size());
		} else {
			episode 						= 	episode.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse	 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(EpisodeDetailsTbl ed : episode) {
				JsonArray row 				= 	new JsonArray();
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				// Episode Type
				if(ed.getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 			= 	response.getWriter();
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
	
}