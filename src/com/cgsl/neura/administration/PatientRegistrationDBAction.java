package com.cgsl.neura.administration;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.bind.DatatypeConverter;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.cgsl.neura.bean.ApiLogsTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.KinAddressTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCardTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDistrictTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterIdCardTbl;
import com.cgsl.neura.bean.MasterInsuranceCompanyTbl;
import com.cgsl.neura.bean.MasterInterPatCategoryTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterNationalityTbl;
import com.cgsl.neura.bean.MasterPatientSourceTbl;
import com.cgsl.neura.bean.MasterPatientTypeTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MasterRelationTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.MessageVO;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientCategoryChangeReportTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDocumentUploadTbl;
import com.cgsl.neura.bean.PatientPrivilegeCardRenewalTbl;
import com.cgsl.neura.bean.PermanentAddressTbl;
import com.cgsl.neura.bean.RegistrationPaymentTbl;
import com.cgsl.neura.bean.TeleConsultationTbl;
import com.cgsl.neura.bean.TemporaryAddressTbl;
import com.cgsl.neura.bean.TemporaryPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.ExcelFileCreation;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * Nov 3, 2012
 * @author anil.kumaro
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class PatientRegistrationDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log			=	Logger.getLogger(PatientRegistrationDBAction.class);
	static Utility util=Utility.getInstance();
	ExcelFileCreation file=ExcelFileCreation.getInstance();
	PatientRegistrationDAO dao=new PatientRegistrationDAO();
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
		ServletContext servletContext 			= 	request.getSession().getServletContext();
		try {
			PatientDetailsTbl bean 				= 	(PatientDetailsTbl) form;
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				MasterTitleTbl title			=	null;
				MasterPatientTypeTbl patType	=	null;
				MasterPatientcategoryTbl patCat	=	null;
				MasterLanguageTbl lang			=	null;
				MasterCountryTbl country		=	null;
				MasterStateTbl state			=	null;
				MasterDistrictTbl district		=	null;
				MasterNationalityTbl nation		=	null;
				MasterReligionTbl religion		=	null;
				EmpDetailsTbl emp				=	null;
				MasterRelationTbl relation		=	null;
				MasterBloodGroupTbl blood		=	null;
				MasterGenderTbl gender			=	null;
				MasterRelationTbl empRelation	=	null;
				MasterInsuranceCompanyTbl ins	=	null;
				MsCustomerSpTbl  msc            =   null;
				MasterPatientSourceTbl patSour	=	null;
				MasterPaymentModeTbl payMode	=	null;
				MasterRelationTbl emgRel		=	null;
				MasterCardTbl card				=	null;
				MasterInterPatCategoryTbl interPatCat=	null;
				MasterBankTbl mban	= null;
				MasterDepartmentTbl deptid      =   null;
				String  doctorId      = "";
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					title						=	new MasterTitleTbl();
					title.setTitleId(Integer.parseInt(request.getParameter("title")));
				}
				bean.setMasterTitleTbl(title);
				//Added by Aswini
				if(request.getParameter("babyBirthTime")!=null && !request.getParameter("babyBirthTime").equals("")){
				bean.setBabyBirthTime(request.getParameter("babyBirthTime"))	;
				}
				if(request.getParameter("motherId")!=null && !request.getParameter("motherId").equals("")){
					bean.setMotherId(request.getParameter("motherId"))	;
					}
				
				//Added by Aswini end
				//Mother Name
				if(request.getParameter("motherName")!=null && !request.getParameter("motherName").equals("")){
					bean.setMotherName(request.getParameter("motherName"));
				}
				//WhiteCardNumber
				if(request.getParameter("whiteCardNumber")!=null && !request.getParameter("whiteCardNumber").equals("")){
					bean.setWhiteCardNumber(request.getParameter("whiteCardNumber"));
				}
				if(request.getParameter("aadharNumber")!=null && !request.getParameter("aadharNumber").equals("")){
					bean.setAadharCard(request.getParameter("aadharNumber"));
				}
				//Abha Address and Number
				
				if(request.getParameter("abhaId")!=null && !request.getParameter("abhaId").equals("")){
					bean.setAbhaAddress(request.getParameter("abhaId"));
				}
				if(request.getParameter("abhaAddress1")!=null && !request.getParameter("abhaAddress1").equals("")){
					bean.setAbhaNumber(request.getParameter("abhaAddress1"));
				}
				//EHSEmployeeId
				if(request.getParameter("ehsEmployeeId")!=null && !request.getParameter("ehsEmployeeId").equals("")){
					bean.setWhiteCardNumber(request.getParameter("ehsEmployeeId"));
				}
				if(request.getParameter("patientType")!=null && !request.getParameter("patientType").equals("")){
					patType						=	new MasterPatientTypeTbl();
					patType.setPatientTypeId(Integer.parseInt(request.getParameter("patientType")));
				}
				bean.setMasterPatientTypeTbl(patType);
				if(request.getParameter("category")!=null && !request.getParameter("category").equals("")){
					patCat						=	new MasterPatientcategoryTbl();
					patCat.setPatientCategoryId(Integer.parseInt(request.getParameter("category")));
				}
				bean.setMasterPatientcategoryTbl(patCat);
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender=new MasterGenderTbl();
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
				}
				bean.setMasterGenderTbl(gender);
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					//bgrp					=	util.getDescFromId("bloodGroupId","bloodGroupDesc", "MasterBloodGroupTbl", Integer.parseInt(request.getParameter("bloodGroup")));
					blood=new MasterBloodGroupTbl();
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
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang=new MasterLanguageTbl();
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
				}
				bean.setMasterLanguageTbl(lang);
				if(request.getParameter("insuranceCompanyId")!=null && !request.getParameter("insuranceCompanyId").equals("")){
					ins						=	new MasterInsuranceCompanyTbl();
					ins.setInsuranceCompanyId(Integer.parseInt(request.getParameter("insuranceCompanyId")));
				}
				bean.setMasterInsuranceCompanyTbl(ins);
				if(request.getParameter("customerSpCode")!=null && !request.getParameter("customerSpCode").equals("")){
					msc						=	new MsCustomerSpTbl();
					msc.setCustomerSpCode(request.getParameter("customerSpCode"));
				}
				bean.setMsCustomerSpTbl(msc);
				if(request.getParameter("patientSourceId")!=null && !request.getParameter("patientSourceId").equals("")){
					patSour						=	new MasterPatientSourceTbl();
					patSour.setPatientSourceId(Integer.parseInt(request.getParameter("patientSourceId")));
				}
				bean.setMasterPatientSourceTbl(patSour);
				if(request.getParameter("emgRelationShip")!=null && !request.getParameter("emgRelationShip").equals("")){
					emgRel=new MasterRelationTbl();
					emgRel.setRelationId(Integer.parseInt(request.getParameter("emgRelationShip")));
				}
				bean.setMasterRelationTbl(emgRel);
				if(request.getParameter("cardId")!=null && !request.getParameter("cardId").equals("")){
					card=new MasterCardTbl();
					card.setCardId(Integer.parseInt(request.getParameter("cardId")));
				}
				bean.setMasterCardTbl(card);
				if(request.getParameter("nextToKeenRelationship")!=null && !request.getParameter("nextToKeenRelationship").equals("")){
					relation=new MasterRelationTbl();
					relation.setRelationId(Integer.parseInt(request.getParameter("nextToKeenRelationship")));
				}
				bean.setMasterRelationTblByNextkinRelationId(relation);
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
				if(request.getParameter("correspondenceDistrict")!=null && !request.getParameter("correspondenceDistrict").equals("")){
					district=new MasterDistrictTbl();
					district.setDistrictId(Integer.parseInt(request.getParameter("correspondenceDistrict")));
				}
				bean.setMasterDistrictTbl(district);
				if(request.getParameter("estimatedAge")!=null && !request.getParameter("estimatedAge").equalsIgnoreCase("") && request.getParameter("estimatedAge").equalsIgnoreCase("estimated")){
					bean.setEstimatedAge((byte)1);
				}else{
					bean.setEstimatedAge((byte)0);
				}
				if(request.getParameter("dueFlag")!=null && !request.getParameter("dueFlag").equalsIgnoreCase("") && request.getParameter("dueFlag").equalsIgnoreCase("true") ){
					//bean.setDueFlag((byte)1);
					if(request.getParameter("rgdiscount")!=null && request.getParameter("rgdiscount").equals("on")){
						bean.setDueFlag((byte)0);
					}else{
						bean.setDueFlag((byte)1);
					}
				}else{
					bean.setDueFlag((byte)0);
				}
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					//dob					=	request.getParameter("dateOfBirth");
					
					
					Date converteddate=util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}else{
					bean.setDob(null);
				}
				if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
					Date time=util.convertStringToDateAndTimeFormat(request.getParameter("time"));
					bean.setStartTime(time);
				}
				if(request.getParameter("deptIdAttending")!=null && !request.getParameter("deptIdAttending").equals("")){
					deptid=new MasterDepartmentTbl();
					//deptid = request.getParameter("deptIdAttending");
					deptid.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending")));
				}
				bean.setMasterDepartmentTbl(deptid);
				
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
					emp					=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
					bean.setEmpDetailsTbl(emp);
				}else if(request.getParameter("authEmployeeId")!=null && !request.getParameter("authEmployeeId").equals("")){
					emp					=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("authEmployeeId")));
					bean.setEmpDetailsTbl(emp);
				}else if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
					emp					=	new EmpDetailsTbl();
					doctorId = request.getParameter("consultingDoctorAttending");
					emp.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					bean.setEmpDetailsTbl(emp);
				}
				if(request.getParameter("empployeeRelationship")!=null && !request.getParameter("empployeeRelationship").equals("")){
					empRelation=new MasterRelationTbl();
					empRelation.setRelationId(Integer.parseInt(request.getParameter("empployeeRelationship")));
				}
				bean.setMasterRelationTblByEmployeeRelationId(empRelation);
				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
					payMode		=	new MasterPaymentModeTbl();
					payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode")));
				}
				bean.setMasterPaymentModeTbl(payMode);
			
				if(request.getParameter("interPatientType")!=null && !request.getParameter("interPatientType").equalsIgnoreCase("")){
					interPatCat		=	new MasterInterPatCategoryTbl();
					interPatCat.setInterPatCategoryId(Integer.parseInt(request.getParameter("interPatientType")));
				}
				if(request.getParameter("registrationFee")!=null && !request.getParameter("registrationFee").equalsIgnoreCase("")){
					bean.setRegistrationFee(Double.parseDouble(request.getParameter("registrationFee").toString()));
				}
				bean.setMasterInterPatCategoryTbl(interPatCat);
				bean.setImmunizationLinked("false");
				//permenant address
				boolean perFlag=false;
				PermanentAddressTbl paddress=new PermanentAddressTbl();
				MasterCountryTbl pcountry=null;
				MasterStateTbl pstate=null;
				MasterDistrictTbl pdistrict=null;
				//permanent address fields
				if(request.getParameter("permanentHouseNo")!=null && !request.getParameter("permanentHouseNo").equals("")){
					paddress.setPerHsno(request.getParameter("permanentHouseNo"));
					perFlag=true;
				}
				if(request.getParameter("permanentStreet")!=null && !request.getParameter("permanentStreet").equals("")){
					paddress.setPerStreet(request.getParameter("permanentStreet"));
					perFlag=true;
				}
				if(request.getParameter("permanentCity")!=null && !request.getParameter("permanentCity").equals("")){
					paddress.setPerCity(request.getParameter("permanentCity"));
					perFlag=true;
				}
				if(request.getParameter("permanentCountry")!=null && !request.getParameter("permanentCountry").equals("")){
					pcountry=new MasterCountryTbl();
					pcountry.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
					perFlag=true;
				}
				paddress.setMasterCountryTbl(pcountry);
				if(request.getParameter("permanentState")!=null && !request.getParameter("permanentState").equals("")){
					pstate=new MasterStateTbl();
					pstate.setStateId(Integer.parseInt(request.getParameter("permanentState")));
					perFlag=true;
				}
				paddress.setMasterStateTbl(pstate);
				if(request.getParameter("permanentDistrict")!=null && !request.getParameter("permanentDistrict").equals("")){
					pdistrict=new MasterDistrictTbl();
					pdistrict.setDistrictId(Integer.parseInt(request.getParameter("permanentDistrict")));
					perFlag=true;
				}
				paddress.setMasterDistrictTbl(pdistrict);
				if(request.getParameter("permanentPinCode")!=null && !request.getParameter("permanentPinCode").equals("")){
					paddress.setPerPincode(request.getParameter("permanentPinCode"));
					perFlag=true;
				}
				if(request.getParameter("permanentPhoneNum")!=null && !request.getParameter("permanentPhoneNum").equals("")){
					paddress.setPerPhone(request.getParameter("permanentPhoneNum"));
					perFlag=true;
				}
				if(perFlag==true){
					bean.setIsPermanentAddress((byte)1);
				}else{
					bean.setIsPermanentAddress((byte)0);
				}
				//Added for Discount
				if(request.getParameter("disAmount")!=null && !request.getParameter("disAmount").equalsIgnoreCase("")){
					bean.setDiscAmount(Double.parseDouble(request.getParameter("disAmount")));
				}
        		if(request.getParameter("disPerc")!=null && !request.getParameter("disPerc").equalsIgnoreCase("")){
        			bean.setDisPerce(Double.parseDouble(request.getParameter("disPerc")));
				}
        		if(request.getParameter("netAmount")!=null && !request.getParameter("netAmount").equalsIgnoreCase("")){
        			bean.setNetAmount(Double.parseDouble(request.getParameter("netAmount")));
        		}
        		if(request.getParameter("discountRemarks")!=null && !request.getParameter("discountRemarks").equalsIgnoreCase("")){
        			bean.setDiscountRemarks(request.getParameter("discountRemarks").toString());
        		}
				bean.setEditFlag((byte)0);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setUserProfilesTbl(user);
				boolean flag=false;
				if(patType.getPatientTypeId()!=1002){
					if(request.getParameter("extPatientId")!=null && !request.getParameter("extPatientId").equals("")){
						flag	=	true;
					}else{
						flag=dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
					}
				}else{
					if(bean.getFirstName()!=null && !bean.getFirstName().equals("") || bean.getLastName()!=null && !bean.getLastName().equals("")){
						if(request.getParameter("extPatientId")!=null && !request.getParameter("extPatientId").equals("")){
							flag	=	true;
						}else{
							flag=dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
						}
					}
				}
				int year = Calendar.getInstance().get(Calendar.YEAR);
				if(flag){
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setUpdatedDate(resultdate);
					bean.setUpdatedBy(genBy);
			    	bean.setGeneratedTime(resultdate);
			    	if(patCat.getPatientCategoryId()!=1004){
			    		Calendar cal = Calendar.getInstance();
				    	cal.setTime(resultdate);
				    	cal.add(Calendar.YEAR, 1);
			    		bean.setCardValidUpto(cal.getTime());
			    	}
			    	String id="";
				    synchronized (this) {
						
						/*if(patCat.getPatientCategoryId()==1004){
							id = util.getCurrentRunningNumberForTemporaryPatRegistration(2400,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(patCat.getPatientCategoryId()==1003){//for international patients
							id = util.getCurrentRunningNumberForForeignNationalPatRegistration(2418,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else{//Normal patient
							id = util.getCurrentRunningNumberForNormalPatRegistration(1001,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}*/
						if (patCat.getPatientCategoryId() == 1009) 
							id = util.getCurrentRunningNumberForExternalPatRegistration(2226, year, user.getMasterServiceEntityTbl().getServiceEntityId());
	                    else 
	                    	id = util.getCurrentRunningNumberForNormalPatRegistration(2648, year, user.getMasterServiceEntityTbl().getServiceEntityId());
						TemporaryPatientTbl tempPat=null;
						if(request.getParameter("temporaryPatient")!=null && !request.getParameter("temporaryPatient").equalsIgnoreCase("")){
				    		tempPat=new TemporaryPatientTbl();
				    		tempPat.setTempPatientId(request.getParameter("temporaryPatient"));
				    		dao.updateTemporaryPatientDetails(request.getParameter("temporaryPatient"));
				    	}
				    	bean.setTemporaryPatientTbl(tempPat);
				    	//corevertion from temp/ext to permanent code
				    	if(request.getParameter("extPatientId")!=null && !request.getParameter("extPatientId").equals("")){
			    	 		bean.setConvertedFlag((byte)1);
			    	 		bean.setExtPatientId(request.getParameter("extPatientId").toString());
			    	 	}else{
			    	 		bean.setConvertedFlag((byte)0);
			    	 	}
						if(id!=null && !id.equalsIgnoreCase("")){
							bean.setPatientId(id);
							
							// added for image uploade in server path 
							final Properties imgProperty = new Properties();
							 final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
							 try {
                                imgProperty.load(inStream);
                            }
                            catch (IOException e) {
                                e.printStackTrace();
                            }
                            final String imgPath = imgProperty.getProperty("imagePath1");
                            final File master = new File(imgPath);
                            if (!master.exists()) {
                                master.mkdir();
                            }
                            final String patPath = imgPath;
                            final File f = new File(patPath);
                            if (!f.exists()) {
                                f.mkdir();
                            }
                          
								final FormFile myFile 					= 	bean.getFile();
								if(myFile != null && !myFile.getFileName().equals("")) {
									
									  final String uploadFileName = myFile.getFileName();
		                                final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
		                                final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
		                                String fileName = "";
		                                if (fileExt2.equals(".jpeg")) {
		                                    fileName = bean.getPatientId() + fileExt2;
		                                }
		                                else {
		                                    fileName = bean.getPatientId() + fileExt;
		                                }
		                                if (!fileName.equals("")) {
		                                    final File fileToCreate = new File(patPath, fileName);
		                                //    fileToCreate.deleteOnExit();
		                                    final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
		                                    fileOutStream.write(myFile.getFileData());
		                                    fileOutStream.flush();
		                                    fileOutStream.close();
		                                }
		                                final String signaturePath = fileName;
		                                bean.setPatientImagePath(signaturePath);
								}     
								 BufferedImage image = null;
								 if(request.getParameter("photVal") != null && !request.getParameter("photVal").equals("")) {
									    final String fileName = bean.getPatientId() + ".jpg";
									    
									    if (!fileName.equals("")) {
									        String photoVal = request.getParameter("photVal");
									        String[] photoValArray = photoVal.split(",");
									        String sp1 = photoValArray[1]; 
									        byte[] data = DatatypeConverter.parseBase64Binary(sp1);
									        ByteArrayInputStream is = new ByteArrayInputStream(data);
									        BufferedImage image5 = ImageIO.read(is);
									        final File fileToCreate2 = new File(patPath, fileName);
									        ImageIO.write(image5, "jpg", fileToCreate2);
									        final String signaturePath = fileName;
									        bean.setPatientImagePath(signaturePath);
									    }
							   }
								 // added by anil kumar for the Aadhaar image 
								 if(request.getParameter("imageFromAadhaar") != null && !request.getParameter("imageFromAadhaar").equals("")) {
									    final String fileName = bean.getPatientId() + ".jpg";
									     if (!fileName.equals("")) {
									        String photoVal = request.getParameter("imageFromAadhaar");
									        String[] photoValArray = photoVal.split(",");
									        if (photoValArray.length > 1) {  
									            String sp1 = photoValArray[1]; 
									            
									            try {
									                byte[] data = DatatypeConverter.parseBase64Binary(sp1);
									                ByteArrayInputStream is = new ByteArrayInputStream(data);
									                BufferedImage image5 = ImageIO.read(is);
									                
									               final File fileToCreate2 = new File(patPath, fileName);
									               ImageIO.write(image5, "jpg", fileToCreate2);
									                final String signaturePath = fileName;
									                bean.setPatientImagePath(signaturePath);
									            } catch (IOException e) {
									                e.printStackTrace();
									            }
									        } else {
									            System.out.println("Error: Invalid base64 string.");
									        }
									    }
							   }
								 /*else if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
								String fileName	="PHOTO.png";	
								String png = new String(request.getParameter("photVal"));
								String s[]=png.split(",");
								png			=	 s[1];
								String decoded = StringUtils.replace(png, "%2F", "/");
								byte[] imgBytes = Base64.decodeBase64(decoded);
								bean.setPhotoIdCard(imgBytes);
								bean.setPatientImagePath(fileName);						
							}*/
							
							String patName		=	"";
							if(bean.getFirstName()!=null){
								patName			=	bean.getFirstName();
							}if(bean.getLastName()!=null){
								patName			=	patName+" "+bean.getLastName();	
							}
													
							
							//QR Code Generation.End..
							//Barcode Generation...
							BitMatrix bitMatrix;
						    bitMatrix = new Code128Writer().encode(bean.getPatientId(), BarcodeFormat.CODE_128, 260, 30, null);
				            MatrixToImageWriter.toBufferedImage(bitMatrix);
				            ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
							ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
							barCodeS.flush();
							byte[] barCodeInByte = barCodeS.toByteArray();
							barCodeS.close();
				            final String imgPath1 = imgProperty.getProperty("imagePath2");
                            final File master1 = new File(imgPath1);
                            if (!master1.exists()) {
                                master1.mkdir();
                            }
                            if (!f.exists()) {
                                f.mkdir();
                            }
                            final File fileToCreate1 = new File(imgPath1 ,bean.getPatientId());
                             //   fileToCreate1.deleteOnExit();
                                final FileOutputStream fileOutStream1 = new FileOutputStream(fileToCreate1);
                                fileOutStream1.write(barCodeInByte);
                                fileOutStream1.flush();
                                fileOutStream1.close();
                                
				            
				            bean.setIpAddress(Utility.getClientIpAddress(request));
				            bean.setInvoiceRefNo(bean.getPatientId()+"DR");
				            bean.setPaymentRefNo(bean.getPatientId()+"DZ");
				            bean.setIsMigreated((byte)0);
				            boolean saveflag=dao.save(bean);
				            if(saveflag){
				            	/*if(patCat.getPatientCategoryId()==1004){
				            		util.updateCurrentRunningNumberForTemporaryPatRegistration(2400,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(patCat.getPatientCategoryId()==1003){
									util.updateCurrentRunningNumberForForeignNationalPatRegistration(2418,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else{
									util.updateCurrentRunningNumberForPatient(1001,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}*/
				            	if (patCat.getPatientCategoryId() == 1009) 
                                    util.updateCurrentRunningNumberForExternalPatient(2226, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
                                else 
                               	 	util.updateCurrentRunningNumberForPatient(2648, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
				            	MessageVO msg=new MessageVO();
				            	msg.setMessageId("Pat"+id);
				            	msg.setMessage("Patient Registration Done For PatientID:"+id);
				            	msg.setFromUserName(user.getUserName());
				            	msg.setSaveTime(new Date());
				            	msg.setStatus(0);
				            	servletContext.setAttribute("Pat"+id,msg);
				            	paddress.setPatientDetailsTbl(bean);
				            	if(bean.getIsPermanentAddress()==1){
				            		dao.save(paddress);
				            	}
				            	RegistrationPaymentTbl reg=null;
				            	EmpDetailsTbl empDetailsTbl = null ;
				      
				            	if(bean.getRegistrationFee()!=0 && ((request.getParameter("rgdiscount")!=null && request.getParameter("rgdiscount").equals("on")) || bean.getDueFlag()!=1)){
				            		reg							=	new RegistrationPaymentTbl();
				            		reg.setPatientDetailsTbl(bean);
				            		reg.setCardHolderName(bean.getCardHolderName());
				            		reg.setCradNo(bean.getCradNo());
				            		reg.setGeneratedBy(genBy);
				            		reg.setPaymentAmount(bean.getRegistrationFee());
				            		reg.setPaymentDate(bean.getGeneratedDate());
				            		reg.setPaymentTime(resultdate);
				            		reg.setMasterPaymentModeTbl(bean.getMasterPaymentModeTbl());
				            //		empDetailsTbl = new EmpDetailsTbl();
				            //		empDetailsTbl.setEmployeeId(Long.parseLong(doctorId));
				            		reg.setEmpDetailsTbl(empDetailsTbl);
				            		
				            		if(request.getParameter("bankName")!=null && !request.getParameter("bankName").equalsIgnoreCase("")){
				    					mban		=	new MasterBankTbl();
				    					mban.setBankId(Integer.parseInt(request.getParameter("bankName")));
				    				}
				            		reg.setMasterBankTbl(mban);
				            		if(request.getParameter("chequeDate1")!=null && !request.getParameter("chequeDate1").equalsIgnoreCase("")){
										reg.setChequeDate(util.convertStringToDateFormat(request.getParameter("chequeDate1").toString()));
									}
				            		if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equalsIgnoreCase("")){
				            			reg.setChequeDate(util.convertStringToDateFormat1(request.getParameter("expiryDate").toString()));
				            		}
				            		if(request.getParameter("chequeNeftRno")!=null && !request.getParameter("chequeNeftRno").equalsIgnoreCase("")){
				            			reg.setChequeNeftRno(request.getParameter("chequeNeftRno"));
				            		}
				            		if(request.getParameter("tidNo")!=null && !request.getParameter("tidNo").equalsIgnoreCase("")){
				            			reg.setTidNo(request.getParameter("tidNo"));
				            		}
				            		if(request.getParameter("approvalNo")!=null && !request.getParameter("approvalNo").equalsIgnoreCase("")){
										reg.setCashReceiptNo(request.getParameter("approvalNo"));
									}
				            		//Added by venky for Discount
				            		if(request.getParameter("disAmount")!=null && !request.getParameter("disAmount").equalsIgnoreCase("")){
										reg.setDiscAmount(Double.parseDouble(request.getParameter("disAmount")));
									}else{
										reg.setDiscAmount(0.00);
									}
				            		if(request.getParameter("disPerc")!=null && !request.getParameter("disPerc").equalsIgnoreCase("")){
										reg.setDisPerce(Double.parseDouble(request.getParameter("disPerc")));
									}else{
										reg.setDisPerce(0.00);
									}
				            		if(request.getParameter("netAmount")!=null && !request.getParameter("netAmount").equalsIgnoreCase("")){
										reg.setNetAmount(Double.parseDouble(request.getParameter("netAmount")));
				            		}else{
										reg.setNetAmount(0.00);
									}
				            		if(request.getParameter("discountRemarks")!=null && !request.getParameter("discountRemarks").equalsIgnoreCase("")){
				            			reg.setDiscountRemarks(request.getParameter("discountRemarks").toString());
				            		}
				            		synchronized(this){
				            			dao.save(reg);
				            		}
				            		request.setAttribute("paymentDone",reg.getRegistrationPaymentId());
				            	}
				            	PatientDocumentUploadTbl upload=null;
				            	MasterIdCardTbl icard			=	null;
				            	List<?> myFiles 			=	(List<?>) bean.getUploads();
				            	if(myFiles.isEmpty()){
				            	util.setUploadFilesWhenDataNotFilledWithPredefinedLibrary(form, bean, myFiles);

				            	}
				            	log.info("files size------"+myFiles.size());

				            	
				            	//((FormFile) myFiles).getFileName();
				            	//myFiles.
				            	//myFiles.get(fileName.to);
				            	//if(!form.getMultipartRequestHandler().getFileElements().isEmpty())
				            	for(int i=0;i<myFiles.size();i++){
				            		upload=new PatientDocumentUploadTbl();
				            		upload.setPatientDetailsTbl(bean);
				            		if(request.getParameter("documentDetail"+i)!=null && !request.getParameter("documentDetail"+i).equalsIgnoreCase("")){
				            			icard=new MasterIdCardTbl();
				            			icard.setIdCardId(Integer.parseInt(request.getParameter("documentDetail"+i)));
				            		}
				            		upload.setMasterIdCardTbl(icard);
				            		if(request.getParameter("documentNo"+i)!=null && !request.getParameter("documentNo"+i).equalsIgnoreCase("")){
				            			upload.setDocumentNumber(request.getParameter("documentNo"+i));
				            		}
				            		if(request.getParameter("expiryDate"+i)!=null && !request.getParameter("expiryDate"+i).equalsIgnoreCase("")){
				            			upload.setExpiryDate(util.convertStringToDateFormat1(request.getParameter("expiryDate"+i).toString()));
				            		}
				            		if(request.getParameter("issueDate"+i)!=null && !request.getParameter("issueDate"+i).equalsIgnoreCase("")){
				            			upload.setIssueDate(util.convertStringToDateFormat(request.getParameter("issueDate"+i).toString()));
				            		}
				            		if(request.getParameter("durationOfStay"+i)!=null && !request.getParameter("durationOfStay"+i).equalsIgnoreCase("")){
				            			upload.setDurationOfStay(Integer.parseInt(request.getParameter("durationOfStay"+i)));
				            		}
				            		upload.setGeneratedBy(genBy);
				            		upload.setGeneratedDate(resultdate);
				            		if(myFiles.get(i)!= null) {
				            			FormFile myImgFile =	(FormFile)myFiles.get(i);
				            			
				            			
				            			if(myImgFile.getFileData().length != 0) {
				            				String uploadFileName 			= 	myImgFile.getFileName();
				            				String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-3),uploadFileName.length());
				            				String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
				            				String fileName					=	"";			   
				            				if(fileExt1.equals("jpeg")) {
				            					fileName					=	fileExt1;
				            				}else {
				            					fileName    				= 	fileExt;
				            				}
				            				upload.setImageType(fileName);
				            				upload.setImage(myImgFile.getFileData());
				            			}
				            		}
				            		if(upload.getDocumentNumber()!=null) {
				            			dao.save(upload);
				            		}          		
				            	}
				            	String patFullName="";
				            	if(bean!=null) {
				            		patFullName = util.getPatientFullName2(bean);
				            	}
				            	String message="Dear "+patFullName+", Welcome to Crane Global Solutions Limited. Your registration ID is "+id+" -CGSL";
				           	    util.smsMethod(bean.getMobile(), message);
				            	bean.getUploads().clear();
				            	request.setAttribute("status","Successfully saved with PatientId:-"+id);
				            	request.setAttribute("patientId",id);
				            	
							}else{
								request.setAttribute("status","Failed to create patient");
								request.setAttribute("patientbean",bean);
								request.setAttribute("paddress",paddress);
							}
						}else{
							request.setAttribute("status","Failed to generate PatientId");
						}
				    }
				}else{
					request.setAttribute("status","Patient already exists with this record");
				}
					
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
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
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward episodeRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String patientId=request.getParameter("printPatientId");
		request.setAttribute("epdPatId",patientId);
		return mapping.findForward("episodeRedirect");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		String PatientId= request.getParameter("patId");
		String MobileNumber= request.getParameter("MobileNumber");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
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
		EntityWithPageCount ep	=	dao.searchPatient(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,PatientId,MobileNumber);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();
			JsonArray row 					=	null;
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int i	=	1;
			for(Object[] l : list) {
				row 				= 	new JsonArray();
				row.add(new JsonPrimitive(i+""));
				/*if(l.length>=11 && l[11]!=null){
					row.add(new JsonPrimitive(l[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				row.add(new JsonPrimitive(l[0].toString()));
				if(l[1]!=null && !l[1].toString().equals("") && l[2]!=null  && !l[2].toString().equals("") && l[3]!=null   && !l[3].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()+" "+l[2].toString()+" "+l[3].toString()));
				}else if(l[1]!=null && !l[1].toString().equals("") && l[2]!=null && !l[2].toString().equals("") ){
					row.add(new JsonPrimitive(l[1].toString()+" "+l[2].toString()));
				}else if(l[1]!=null && !l[1].toString().equals("") && l[3]!=null   && !l[3].toString().equals("") ){
					row.add(new JsonPrimitive(l[1].toString()+" "+l[3].toString()));
				}else if(l[1]!=null && !l[1].toString().equals("") && l[3]!=null   && !l[3].toString().equals("") ){
					row.add(new JsonPrimitive(l[1].toString()+" "+l[3]));
				}else if(l[1]!=null && !l[1].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()));
				}else if(l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString()));
				}else if(l[3]!=null && !l[3].toString().equals("")){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[4]!=null){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[5]!=null){
					String age=util.convertDatetoAge(sdf.format(l[5]));
					row.add(new JsonPrimitive(age));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[7]!=null){
					row.add(new JsonPrimitive(l[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[8]!=null){
					row.add(new JsonPrimitive(l[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>=9 && l[9]!=null){
					row.add(new JsonPrimitive(l[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>=10 && l[10]!=null){
					row.add(new JsonPrimitive(l[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
				data.add(row);
				i++;
			}
			list.clear();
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
			PatientDetailsTbl bean              		=	(PatientDetailsTbl)form;
			bean										=	dao.getPatientDetails(bean);
			PermanentAddressTbl perAddress				=	dao.getPatientPerAddDetails(bean);
			TemporaryAddressTbl temAddress				=	dao.getPatientTempAddDetails(bean);
			KinAddressTbl kinAddress					=	dao.getPatientKinAddDetails(bean);
			ArrayList<PatientDocumentUploadTbl> imageList=(ArrayList<PatientDocumentUploadTbl>)util.tableDetails("PatientDocumentUploadTbl", "patientDetailsTbl.patientId", bean.getPatientId());
			request.setAttribute("patbean",bean);
			request.setAttribute("patPerbean",perAddress);
			request.setAttribute("patTembean",temAddress);
			request.setAttribute("patKinbean",kinAddress);
			request.setAttribute("patImageList",imageList);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return Message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			PatientDetailsTbl bean = (PatientDetailsTbl) form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				MasterTitleTbl title					=	null;
				MasterPatientTypeTbl patType			=	null;
				MasterPatientcategoryTbl patCat			=	null;
				MasterLanguageTbl lang					=	null;
				MasterCountryTbl country				=	null;
				MasterStateTbl state					=	null;
				MasterNationalityTbl nation				=	null;
				MasterReligionTbl religion				=	null;
				EmpDetailsTbl emp						=	null;
				MasterRelationTbl relation				=	null;
				MasterBloodGroupTbl blood				=	null;
				MasterGenderTbl gender					=	null;
				MasterRelationTbl empRelation			=	null;
				MasterInsuranceCompanyTbl ins			=	null;
				MasterPatientSourceTbl patSour			=	null;
				MasterPaymentModeTbl payMode			=	null;
				MasterDistrictTbl district				=	null;
				MasterRelationTbl emgRel				=	null;
				MasterCardTbl card						=	null;
				MasterInterPatCategoryTbl	interPatCat	= 	null;
				MasterDepartmentTbl   deptid            = null;
				if(request.getParameter("title")!=null && !request.getParameter("title").equals("")){
					title							=	new MasterTitleTbl();
					title.setTitleId(Integer.parseInt(request.getParameter("title")));
				}
				bean.setMasterTitleTbl(title);
				//Added Aswini
				if(request.getParameter("babyBirthTime")!=null && !request.getParameter("babyBirthTime").equals("")){
					bean.setBabyBirthTime(request.getParameter("babyBirthTime"));	
				}
				if(request.getParameter("motherId")!=null && !request.getParameter("motherId").equals("")){
					bean.setMotherId(request.getParameter("motherId"));	
				}
				
				//Mother Name
				if(request.getParameter("motherName")!=null && !request.getParameter("motherName").equals("")){
					bean.setMotherName(request.getParameter("motherName"));
				}
				if(request.getParameter("Rtno")!=null && !request.getParameter("Rtno").equals("")){
					bean.setRtNo(request.getParameter("Rtno"));
				}
				//WhiteCardNumber
				if(request.getParameter("whiteCardNumber")!=null && !request.getParameter("whiteCardNumber").equals("")){
					bean.setWhiteCardNumber(request.getParameter("whiteCardNumber"));
				}
				
				if(request.getParameter("aadharNumber")!=null && !request.getParameter("aadharNumber").equals("")){
					bean.setAadharCard(request.getParameter("aadharNumber"));
				}
				//ABHA Address and number
				if(request.getParameter("abhaId")!=null && !request.getParameter("abhaId").equals("")){
					bean.setAbhaAddress(request.getParameter("abhaId"));
				}
				if(request.getParameter("abhaAddress1")!=null && !request.getParameter("abhaAddress1").equals("")){
					bean.setAbhaNumber(request.getParameter("abhaAddress1"));
				}
				//EHSEmployeeId
				if(request.getParameter("ehsEmployeeId")!=null && !request.getParameter("ehsEmployeeId").equals("")){
					bean.setWhiteCardNumber(request.getParameter("ehsEmployeeId"));
				}
				if(request.getParameter("patientType")!=null && !request.getParameter("patientType").equals("")){
					patType		=	new MasterPatientTypeTbl();
					patType.setPatientTypeId(Integer.parseInt(request.getParameter("patientType")));
				}
				bean.setMasterPatientTypeTbl(patType);
				if(request.getParameter("category")!=null && !request.getParameter("category").equals("")){
					patCat		=	new MasterPatientcategoryTbl();
					patCat.setPatientCategoryId(Integer.parseInt(request.getParameter("category")));
				}
				bean.setMasterPatientcategoryTbl(patCat);
				if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
					gender				=	new MasterGenderTbl();
					gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
				}
				bean.setMasterGenderTbl(gender);
				if(request.getParameter("bloodGroup")!=null && !request.getParameter("bloodGroup").equals("")){
					blood				=	new MasterBloodGroupTbl();
					blood.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
				}
				bean.setMasterBloodGroupTbl(blood);
				if(request.getParameter("religion")!=null && !request.getParameter("religion").equals("")){
					religion			=	new MasterReligionTbl();
					religion.setReligionId(Integer.parseInt(request.getParameter("religion")));
				}
				bean.setMasterReligionTbl(religion);
				if(request.getParameter("nationality")!=null && !request.getParameter("nationality").equals("")){
					nation			=	new MasterNationalityTbl();
					nation.setNationalityId(Integer.parseInt(request.getParameter("nationality")));
				}
				bean.setMasterNationalityTbl(nation);
				if(request.getParameter("language")!=null && !request.getParameter("language").equals("")){
					lang				=	new MasterLanguageTbl();
					lang.setLanguageId(Integer.parseInt(request.getParameter("language")));
				}
				bean.setMasterLanguageTbl(lang);
				if(request.getParameter("nextToKeenRelationship")!=null && !request.getParameter("nextToKeenRelationship").equals("")){
					relation			=	new MasterRelationTbl();
					relation.setRelationId(Integer.parseInt(request.getParameter("nextToKeenRelationship")));
				}
				bean.setMasterRelationTblByNextkinRelationId(relation);
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					country			=	new MasterCountryTbl();
					country.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
				}
				bean.setMasterCountryTbl(country);
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state				=	new MasterStateTbl();
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
				}
				bean.setMasterStateTbl(state);
				if(request.getParameter("insuranceCompanyId")!=null && !request.getParameter("insuranceCompanyId").equals("")){
					ins						=	new MasterInsuranceCompanyTbl();
					ins.setInsuranceCompanyId(Integer.parseInt(request.getParameter("insuranceCompanyId")));
				}
				bean.setMasterInsuranceCompanyTbl(ins);
				if(request.getParameter("patientSourceId")!=null && !request.getParameter("patientSourceId").equals("")){
					patSour						=	new MasterPatientSourceTbl();
					patSour.setPatientSourceId(Integer.parseInt(request.getParameter("patientSourceId")));
				}
				bean.setMasterPatientSourceTbl(patSour);
				if(request.getParameter("emgRelationShip")!=null && !request.getParameter("emgRelationShip").equals("")){
					emgRel=new MasterRelationTbl();
					emgRel.setRelationId(Integer.parseInt(request.getParameter("emgRelationShip")));
				}
				bean.setMasterRelationTbl(emgRel);
				if(request.getParameter("cardId")!=null && !request.getParameter("cardId").equals("")){
					card=new MasterCardTbl();
					card.setCardId(Integer.parseInt(request.getParameter("cardId")));
				}
				bean.setMasterCardTbl(card);
				if(request.getParameter("correspondenceDistrict")!=null && !request.getParameter("correspondenceDistrict").equals("")){
					district=new MasterDistrictTbl();
					district.setDistrictId(Integer.parseInt(request.getParameter("correspondenceDistrict")));
				}
				bean.setMasterDistrictTbl(district);
				bean.setImmunizationLinked("false");
				Date converteddate      = 	null;
				if(request.getParameter("dateOfBirth")!=null && !request.getParameter("dateOfBirth").equals("")){
					converteddate		=	util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
					bean.setDob(converteddate);
				}else{
					bean.setDob(null);
				}
				if(request.getParameter("employeeId")!=null && !request.getParameter("employeeId").equals("")){
					emp					=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("employeeId")));
					bean.setEmpDetailsTbl(emp);
				}else if(request.getParameter("authEmployeeId")!=null && !request.getParameter("authEmployeeId").equals("")){
					emp					=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("authEmployeeId")));
					bean.setEmpDetailsTbl(emp);
				}else if(request.getParameter("consultingDoctorAttending")!=null && !request.getParameter("consultingDoctorAttending").equals("")){
					emp					=	new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					bean.setEmpDetailsTbl(emp);
				} else {
					bean.setEmpDetailsTbl(null);  
				}
				if(request.getParameter("deptIdAttending")!=null && !request.getParameter("deptIdAttending").equals("")){
					deptid=new MasterDepartmentTbl();
					deptid.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending")));
				}
			 	  bean.setMasterDepartmentTbl(deptid);
				if(request.getParameter("empployeeRelationship")!=null && !request.getParameter("empployeeRelationship").equals("")){
					empRelation		=	new MasterRelationTbl();
					empRelation.setRelationId(Integer.parseInt(request.getParameter("empployeeRelationship")));
					bean.setMasterRelationTblByEmployeeRelationId(empRelation);
				} else {
					bean.setMasterRelationTblByEmployeeRelationId(null);
				}
				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
					payMode		=	new MasterPaymentModeTbl();
					payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode")));
					bean.setMasterPaymentModeTbl(payMode);
				}else{
					bean.setMasterPaymentModeTbl(null);
				}
				if(request.getParameter("estimatedAge")!=null && !request.getParameter("estimatedAge").equalsIgnoreCase("") && request.getParameter("estimatedAge").equalsIgnoreCase("estimated")){
					bean.setEstimatedAge((byte)1);
				}else{
					bean.setEstimatedAge((byte)0);
				}
				if(request.getParameter("dueFlag")!=null && !request.getParameter("dueFlag").equalsIgnoreCase("") && request.getParameter("dueFlag").equalsIgnoreCase("true")){
					bean.setDueFlag((byte)1);
				}else{
					bean.setDueFlag((byte)0);
				}
				if(request.getParameter("interPatientType")!=null && !request.getParameter("interPatientType").equalsIgnoreCase("")){
					interPatCat		=	new MasterInterPatCategoryTbl();
					interPatCat.setInterPatCategoryId(Integer.parseInt(request.getParameter("interPatientType")));
					bean.setMasterInterPatCategoryTbl(interPatCat);
				}else{
					interPatCat		=	new MasterInterPatCategoryTbl();
					interPatCat.setInterPatCategoryId(1);//manual put 1 (means india patient)  when getting null value
					bean.setMasterInterPatCategoryTbl(interPatCat);
				}
				//permenant address
				boolean perFlag=false;
				PermanentAddressTbl paddress=new PermanentAddressTbl();
				MasterCountryTbl pcountry					=	null;
				MasterStateTbl pstate						=	null;
				MasterDistrictTbl pdistrict=null;
				//permanent address fields
				if(request.getParameter("permanentAddressId")!=null && !request.getParameter("permanentAddressId").equals("")){
					paddress.setPermanentAddressId(Integer.parseInt(request.getParameter("permanentAddressId")));
					perFlag=true;
				}
				if(request.getParameter("permanentHouseNo")!=null && !request.getParameter("permanentHouseNo").equals("")){
					paddress.setPerHsno(request.getParameter("permanentHouseNo"));
					perFlag=true;
				}
				if(request.getParameter("permanentStreet")!=null && !request.getParameter("permanentStreet").equals("")){
					paddress.setPerStreet(request.getParameter("permanentStreet"));
					perFlag=true;
				}
				if(request.getParameter("permanentCity")!=null && !request.getParameter("permanentCity").equals("")){
					paddress.setPerCity(request.getParameter("permanentCity"));
					perFlag=true;
				}
				if(request.getParameter("permanentCountry")!=null && !request.getParameter("permanentCountry").equals("")){
					pcountry=new MasterCountryTbl();
					pcountry.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
					perFlag=true;
				}
				paddress.setMasterCountryTbl(pcountry);
				if(request.getParameter("permanentState")!=null && !request.getParameter("permanentState").equals("")){
					pstate=new MasterStateTbl();
					pstate.setStateId(Integer.parseInt(request.getParameter("permanentState")));
					perFlag=true;
				}
				paddress.setMasterStateTbl(pstate);
				if(request.getParameter("permanentDistrict")!=null && !request.getParameter("permanentDistrict").equals("")){
					pdistrict=new MasterDistrictTbl();
					pdistrict.setDistrictId(Integer.parseInt(request.getParameter("permanentDistrict")));
					perFlag=true;
				}
				paddress.setMasterDistrictTbl(pdistrict);
				if(request.getParameter("permanentPinCode")!=null && !request.getParameter("permanentPinCode").equals("")){
					paddress.setPerPincode(request.getParameter("permanentPinCode"));
					perFlag=true;
				}
				if(request.getParameter("permanentPhoneNum")!=null && !request.getParameter("permanentPhoneNum").equals("")){
					paddress.setPerPhone(request.getParameter("permanentPhoneNum"));
					perFlag=true;
				}
				if(perFlag==true){
					bean.setIsPermanentAddress((byte)1);
				}else{
					bean.setIsPermanentAddress((byte)0);
				}
				bean.setEditFlag((byte)0);
				PatientDetailsTbl updateBean=dao.getPatientDetails(bean);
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
				bean.setUserProfilesTbl(user);
				boolean flag=true;
				if(patType.getPatientTypeId()!=1002){
					if(request.getParameter("externalPatient")!=null && !request.getParameter("externalPatient").equals("")){
						flag	=	true;
					}else{
						flag=dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
					}
				}else{
					if(bean.getFirstName()!=null && !bean.getFirstName().equals("") || bean.getLastName()!=null && !bean.getLastName().equals("")){
						if(request.getParameter("externalPatient")!=null && !request.getParameter("externalPatient").equals("")){
							flag	=	true;
						}else{
							flag=dao.checkPatientAvailability(bean,util.getDateFunction(),util.getDateFormat());
						}
					}
				}
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				bean.setDepEmpId(updateBean.getDepEmpId());           
				bean.setGeneratedDate(updateBean.getGeneratedDate()); 
		    	bean.setGeneratedTime(updateBean.getGeneratedTime());
		    	bean.setGeneratedBy(updateBean.getGeneratedBy());
		    	bean.setStartTime(updateBean.getStartTime());
		    	bean.setPaymentNo(updateBean.getPaymentNo());
		    	bean.setInvoiceNo(updateBean.getInvoiceNo());
		    	bean.setClearanceNo(updateBean.getClearanceNo());
		    	bean.setUpdatedDate(resultdate);
		    	bean.setUpdatedBy(genBy);
		    	bean.setPatientRefNo(updateBean.getPatientRefNo());
		    	bean.setIpAddress(updateBean.getIpAddress());
		    	bean.setInvoiceRefNo(updateBean.getInvoiceRefNo());
		    	bean.setPaymentRefNo(updateBean.getPaymentRefNo());
		    	bean.setDiscAmount(updateBean.getDiscAmount());
		    	if(updateBean.getCardValidUpto()!=null){
		    		bean.setCardValidUpto(updateBean.getCardValidUpto());
		    	}
		    	TemporaryPatientTbl tempPat=null;
				if(request.getParameter("temporaryPatient")!=null && !request.getParameter("temporaryPatient").equalsIgnoreCase("")){
		    		tempPat=new TemporaryPatientTbl();
		    		tempPat.setTempPatientId(request.getParameter("temporaryPatient"));
		    	}
		    	bean.setTemporaryPatientTbl(tempPat);
		    	if(request.getParameter("externalPatient")!=null && !request.getParameter("externalPatient").equalsIgnoreCase("")){
		    		bean.setExtPatientId(request.getParameter("externalPatient"));
		    		bean.setConvertedFlag((byte)1);
		    	}
		    	
				if(flag){
					final Properties imgProperty = new Properties();
					 final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					 try {
                       imgProperty.load(inStream);
                   }
                   catch (IOException e) {
                       e.printStackTrace();
                   }
                   final String imgPath = imgProperty.getProperty("imagePath1");
                   final File master = new File(imgPath);
                   if (!master.exists()) {
                       master.mkdir();
                   }
                   final String patPath = imgPath;
                   final File f = new File(patPath);
                   if (!f.exists()) {
                       f.mkdir();
                   }
                 
						final FormFile myFile 					= 	bean.getFile();
						BufferedImage image = null;
						if(myFile != null && !myFile.getFileName().equals("")) {
							 final String uploadFileName = myFile.getFileName();
                               final String fileExt = uploadFileName.substring(uploadFileName.length() - 4, uploadFileName.length());
                               final String fileExt2 = uploadFileName.substring(uploadFileName.length() - 5, uploadFileName.length());
                               String fileName = "";
                               if (fileExt2.equals(".jpeg")) {
                                   fileName = bean.getPatientId() + fileExt2;
                               }
                               else {
                                   fileName = bean.getPatientId() + fileExt;
                               }
                               if (!fileName.equals("")) {
                                   final File fileToCreate = new File(patPath, fileName);
                             //      fileToCreate.deleteOnExit();
                                   final FileOutputStream fileOutStream = new FileOutputStream(fileToCreate);
                                   fileOutStream.write(myFile.getFileData());
                                   fileOutStream.flush();
                                   fileOutStream.close();
                               }
						   String signaturePath			=	fileName;
						   bean.setPatientImagePath(signaturePath);
					}else if(request.getParameter("photVal")!=null && !request.getParameter("photVal").equals("")){
						/*String fileName	="PHOTO.png";	
						String png = new String(request.getParameter("photVal"));
						String s[]=png.split(",");
						png			=	 s[1];
						String decoded = StringUtils.replace(png, "%2F", "/");
						byte[] imgBytes = Base64.decodeBase64(decoded);
						bean.setPhotoIdCard(imgBytes);
						bean.setPatientImagePath(fileName);	*/
						final String fileName = bean.getPatientId()+".jpg";
                        if (!fileName.equals("")) {
                        	String photoVal = request.getParameter("photVal");
                        	String photoValArray[]=photoVal.split(",");
                        	String sp1 =photoValArray[1];
                        	byte[] data = DatatypeConverter.parseBase64Binary(sp1);
                        	 ByteArrayInputStream is = new ByteArrayInputStream(data);
                        	 image = ImageIO.read(is);
                            final File fileToCreate2 = new File(patPath, fileName);
                            fileToCreate2.deleteOnExit();
                          ImageIO.write(image, "jpg", fileToCreate2);
                        }
                        final String signaturePath = fileName;
                        bean.setPatientImagePath(signaturePath);
					}else if(updateBean.getPatientImagePath()!=null && ! updateBean.getPatientImagePath().equals("")){
						bean.setPatientImagePath(updateBean.getPatientImagePath());
					}else{
						bean.setPatientImagePath("");
					}    // added by the anil kumar for the update the aadhaar images 
						 if(request.getParameter("imageFromAadhaar") != null && !request.getParameter("imageFromAadhaar").equals("")) {
							    final String fileName = bean.getPatientId() + ".jpg";
							     if (!fileName.equals("")) {
							        String photoVal = request.getParameter("imageFromAadhaar");
							        String[] photoValArray = photoVal.split(",");
							        if (photoValArray.length > 1) {  
							            String sp1 = photoValArray[1]; 
							            
							            try {
							                byte[] data = DatatypeConverter.parseBase64Binary(sp1);
							                ByteArrayInputStream is = new ByteArrayInputStream(data);
							                BufferedImage image5 = ImageIO.read(is);
							                
							               final File fileToCreate2 = new File(patPath, fileName);
							               ImageIO.write(image5, "jpg", fileToCreate2);
							                final String signaturePath = fileName;
							                bean.setPatientImagePath(signaturePath);
							            } catch (IOException e) {
							                e.printStackTrace();
							            }
							        } else {
							            System.out.println("Error: Invalid base64 string.");
							        }
							    }
					   }
                         // added for the aadhaar image 
						if(request.getParameter("imageFromAadhaar") != null && !request.getParameter("imageFromAadhaar").equals("")) {
						    final String fileName = bean.getPatientId() + ".jpg";
						     if (!fileName.equals("")) {
						        String photoVal = request.getParameter("imageFromAadhaar");
						        String[] photoValArray = photoVal.split(",");
						        if (photoValArray.length > 1) {  
						            String sp1 = photoValArray[1]; 
						            
						            try {
						                byte[] data = DatatypeConverter.parseBase64Binary(sp1);
						                ByteArrayInputStream is = new ByteArrayInputStream(data);
						                BufferedImage image5 = ImageIO.read(is);
						                
						               final File fileToCreate2 = new File(patPath, fileName);
						               ImageIO.write(image5, "jpg", fileToCreate2);
						                final String signaturePath = fileName;
						                bean.setPatientImagePath(signaturePath);
						            } catch (IOException e) {
						                e.printStackTrace();
						            }
						        } else {
						            System.out.println("Error: Invalid base64 string.");
						        }
						    }
				   }
						
					String patName		=	"";
					if(bean.getFirstName()!=null){
						patName			=	bean.getFirstName();
					}if(bean.getLastName()!=null){
						patName			=	patName+" "+bean.getLastName();	
					}
					//QR Code Generation.End..
					bean.setBarcode(updateBean.getBarcode());
					//bean.setIsMigreated(Byte.parseByte((request.getParameter("isMigreated"))));
		            bean.setIsMigreated((byte)0);
		            
		          //added by sohaib  for pat cat  change category desc
		            String patCategoryDesc = util.getMasterpatcatDescFromId(Integer.valueOf(request.getParameter("category")));
		            String patCategory = request.getParameter("category");
		          if (!(updateBean.getMasterPatientcategoryTbl().getPatientCategoryId().toString().equals(request.getParameter("category")))){
		        	  PatientCategoryChangeReportTbl patientCategoryChangeReportTbl = new PatientCategoryChangeReportTbl();
		        	  patientCategoryChangeReportTbl.setPatientDetailsTbl(updateBean);
		        	  patientCategoryChangeReportTbl.setPatientName(updateBean.getFirstName());
		        	  patientCategoryChangeReportTbl.setFromCategory(updateBean.getMasterPatientcategoryTbl().getPatientCategoryDesc());
		        	  patientCategoryChangeReportTbl.setToCategory(patCategoryDesc);
		        	  patientCategoryChangeReportTbl.setAliasName(request.getParameter("alias"));
		        	  patientCategoryChangeReportTbl.setGeneratedBy(genBy);
		        	  patientCategoryChangeReportTbl.setGeneratedDate(resultdate);
		        	  patientCategoryChangeReportTbl.setGeneratedTime(resultdate);
		        	 
		        	  util.save(patientCategoryChangeReportTbl);
		        	  
		          }
		          
					boolean updateflag=util.update(bean);
					if(updateflag){
						paddress.setPatientDetailsTbl(bean);
						if(bean.getIsPermanentAddress()==1){
							if(updateBean.getIsPermanentAddress()==1){
								util.update(paddress);
							}else{
								dao.save(paddress);
							}
						}
						PatientDocumentUploadTbl upload=null;
						MasterIdCardTbl icard			=	null;
						//List myFiles 			=	(List) bean.getUploads();
						List<?> myFiles 			=	(List<?>) bean.getUploads();
		            	if(myFiles.isEmpty()){
		            	util.setUploadFilesWhenDataNotFilledWithPredefinedLibrary(form, bean, myFiles);

		            	}
						for(int i=0;i<myFiles.size();i++){
							upload=new PatientDocumentUploadTbl();
							upload.setPatientDetailsTbl(bean);
							if(request.getParameter("documentDetail"+i)!=null && !request.getParameter("documentDetail"+i).equalsIgnoreCase("")){
								icard=new MasterIdCardTbl();
								icard.setIdCardId(Integer.parseInt(request.getParameter("documentDetail"+i)));
							}
							upload.setMasterIdCardTbl(icard);
							if(request.getParameter("documentNo"+i)!=null && !request.getParameter("documentNo"+i).equalsIgnoreCase("")){
								upload.setDocumentNumber(request.getParameter("documentNo"+i));
							}
							if(request.getParameter("expiryDate"+i)!=null && !request.getParameter("expiryDate"+i).equalsIgnoreCase("")){
								upload.setExpiryDate(util.convertStringToDateFormat1(request.getParameter("expiryDate"+i)));
							}
							if(request.getParameter("issueDate"+i)!=null && !request.getParameter("issueDate"+i).equalsIgnoreCase("")){
								upload.setIssueDate(util.convertStringToDateFormat(request.getParameter("issueDate"+i)));
							}
							if(request.getParameter("durationOfStay"+i)!=null && !request.getParameter("durationOfStay"+i).equalsIgnoreCase("")){
		            			upload.setDurationOfStay(Integer.parseInt(request.getParameter("durationOfStay"+i)));
		            		}
							upload.setGeneratedBy(genBy);
							upload.setGeneratedDate(resultdate);
							if(myFiles.get(i)!= null) {
								FormFile myImgFile =	(FormFile)myFiles.get(i);
								
								
								if(myImgFile.getFileData().length != 0) {
									String uploadFileName 			= 	myImgFile.getFileName();
								    String fileExt 					= 	uploadFileName.substring((uploadFileName.length()-3),uploadFileName.length());
								    String fileExt1					= 	uploadFileName.substring((uploadFileName.length()-4),uploadFileName.length());
								    String fileName					=	"";			   
								    if(fileExt1.equals("jpeg")) {
								    	fileName					=	fileExt1;
								    }else {
								    	fileName    				= 	fileExt;
								    }
								    upload.setImageType(fileName);
								    upload.setImage(myImgFile.getFileData());
								}
							}
							if(upload.getMasterIdCardTbl()!=null && upload.getDocumentNumber()!=null && !upload.getDocumentNumber().equals("")){
								dao.save(upload);
							}
						}
						bean.getUploads().clear();
						request.setAttribute("status","Successfully updated with PatientId:-"+bean.getPatientId());
						request.setAttribute("patientId",bean.getPatientId());
						request.setAttribute("update","update");
					}else{
						request.setAttribute("patientbean",bean);
						request.setAttribute("paddress",paddress);
					}
				}else{
					request.setAttribute("status","Patient already exists with this record");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}

		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient ID
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward print(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			PatientDetailsTbl bean = new PatientDetailsTbl();
			String patientId = request.getParameter("printPatientId");
			
			bean.setPatientId(patientId);
			bean = dao.getPatientDetails(bean);
			util.updateEditFlag("PatientDetailsTbl","patientId", patientId, 0, 0, 0, "");
			Utility util = Utility.getInstance();
			String state="";
			String country="";
			String type="";
			String category="";
			String age = "";
			try{
				category = bean.getMasterPatientcategoryTbl().getPatientCategoryDesc();
				if(bean.getMasterStateTbl()!=null)
					state = bean.getMasterStateTbl().getStateDesc();
				if(bean.getMasterCountryTbl()!=null)
					country = bean.getMasterCountryTbl().getCountryDesc();
				if(bean.getMasterPatientTypeTbl()!=null)
					type = bean.getMasterPatientTypeTbl().getPatientTypeDesc();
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
			str = str+"/Prints/PatientReport"+bean.getPatientId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			PdfPTable table=new PdfPTable(2);
			Rectangle pageSize = new Rectangle(1200,800);
			pageSize.setBackgroundColor(new Color(120,100,140));
			int a[] = {190,190};
			table.setWidths(a);
			Chunk chunk = new Chunk("PATIENT REGISTRATION CARD");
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
			PdfPCell cell12 = new PdfPCell (new Paragraph("                    ",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				cell.setHorizontalAlignment (com.lowagie.text.Element.ALIGN_CENTER);
				cell11.setBackgroundColor (new Color (128, 200, 128));
				table.addCell(cell12);
			PdfPCell cell1 = new PdfPCell (new Paragraph("Registration No",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell1);
			PdfPCell c = new PdfPCell (new Paragraph(""+patientId,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(c);
			PdfPCell cell2 = new PdfPCell (new Paragraph("Patient Category",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell2);
			PdfPCell d = new PdfPCell (new Paragraph(""+category,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(d);
			PdfPCell cell3 = new PdfPCell (new Paragraph("Patient Type",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell3);
			PdfPCell e = new PdfPCell (new Paragraph(""+type,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(e);
			PdfPCell cell4 = new PdfPCell (new Paragraph("Patient Name",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell4);
			String midnam ="";
			if(bean.getMiddleName()!=null && !bean.getMiddleName().equals("")){
				midnam	 =	bean.getMiddleName();
			}
			PdfPCell f = new PdfPCell (new Paragraph(""+title+"."+bean.getFirstName()+" "+midnam+" "+bean.getLastName(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(f);
			PdfPCell cell5 = new PdfPCell (new Paragraph("Alias",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell5);
			String alias ="";
			if(bean.getAlias()!=null && !bean.getAlias().equals("")){
				alias	 =	bean.getAlias();
			}
			PdfPCell g = new PdfPCell (new Paragraph(""+alias,FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(g);
			PdfPCell cell6 = new PdfPCell (new Paragraph("Age/Sex",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell6);
			PdfPCell h = new PdfPCell (new Paragraph(""+age+"/"+bean.getMasterGenderTbl().getGenderDesc().substring(0,1),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(h);
			PdfPCell cell7 = new PdfPCell (new Paragraph("Address",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell7);
			PdfPCell i = new PdfPCell (new Paragraph(""+bean.getCorrHsno()+" "+bean.getCorrStreet()+" "+bean.getCorrCity(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(i);
			PdfPCell cell8 = new PdfPCell (new Paragraph("Contact number",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell8);
			PdfPCell j = new PdfPCell (new Paragraph(""+bean.getMobile(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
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
			PdfPCell cell14 =new PdfPCell (new Paragraph("Registration Fee",FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(cell14);
			PdfPCell n =new PdfPCell (new Paragraph(""+bean.getRegistrationFee(),FontFactory.getFont(FontFactory.COURIER,9,Font.NORMAL,Color.BLACK)));
				table.addCell(n);
				document.add(table);
				document.close();
				request.setAttribute("PrintPatientId",patientId);
			} catch (Exception e) { 
				log.error(e);
			}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward receiptSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		//SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<RegistrationPaymentTbl> list	=	new ArrayList<RegistrationPaymentTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.receiptSearch(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 				=null;
			if(list!=null && list.size()>0){
				for(RegistrationPaymentTbl l : list) {
					row 				= 	new JsonArray();
					row.add(new JsonPrimitive(l.getRegistrationPaymentId()));
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
					String patName="";
					if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getMasterTitleTbl()!=null){
						patName=l.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getFirstName()!=null){
						patName=patName+" "+l.getPatientDetailsTbl().getFirstName();
					}
					if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getMiddleName()!=null){
						patName=patName+" "+l.getPatientDetailsTbl().getMiddleName();
					}
					if(l.getPatientDetailsTbl()!=null && l.getPatientDetailsTbl().getLastName()!=null){
						patName=patName+" "+l.getPatientDetailsTbl().getLastName();
					}
					row.add(new JsonPrimitive(patName));
					row.add(new JsonPrimitive(l.getPaymentAmount()));
					row.add(new JsonPrimitive(l.getRegistrationPaymentId()));
					row.add(new JsonPrimitive(l.getRegistrationPaymentId()));
					row.add(new JsonPrimitive(l.getRegistrationPaymentId()));
					data.add(row);
				}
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward privilegeCardRenewalSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.privilegeCardRenewalSearch(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 				=null;
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					row 				= 	new JsonArray();
					row.add(new JsonPrimitive(l[0].toString()));
					row.add(new JsonPrimitive(l[1].toString()));
					row.add(new JsonPrimitive(l[2].toString()));
					if(l[3]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)l[3])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					data.add(row);
				}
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward displayPatientPrivilegeCardDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			PatientDetailsTbl bean = null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				bean = new PatientDetailsTbl();
				bean.setPatientId(request.getParameter("patientId"));
			}
			bean = dao.getPatientDetails(bean);
			request.setAttribute("patbean",bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("displayPrivilegeCard");
	}
	public ActionForward savePrivilegeCardRenewal(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			TokenProcessor tp =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientPrivilegeCardRenewalTbl bean = new PatientPrivilegeCardRenewalTbl();
				PatientDetailsTbl patBean = null;
				String patientId = "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					patBean = new PatientDetailsTbl();
					patBean.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(patBean);
				if(request.getParameter("cardExpiry")!=null && !request.getParameter("cardExpiry").equals("")){
					bean.setCardExpiredOn(util.convertStringToDateFormat(request.getParameter("cardExpiry")));
				}
				if(request.getParameter("validUpto1")!=null && !request.getParameter("validUpto1").equals("")){
					bean.setValidUpto(util.convertStringToDateFormat(request.getParameter("validUpto1")));
				}
				if(request.getParameter("renewalCharge")!=null && !request.getParameter("renewalCharge").equals("")){
					bean.setRenewalCharge(Double.parseDouble(request.getParameter("renewalCharge")));
				}
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy = user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				Date genDate = new Date(System.currentTimeMillis());
				bean.setGeneratedDate(genDate);
				bean.setGeneratedTime(genDate);
				MasterPaymentModeTbl mode = null;
				if(request.getParameter("paymentMode2")!=null && !request.getParameter("paymentMode2").equals("")){
					mode = new MasterPaymentModeTbl();
					mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode2")));
				}
				bean.setMasterPaymentModeTbl(mode);
				if(request.getParameter("holderName2")!=null && !request.getParameter("holderName2").equals("")){
					bean.setCardHolderName(request.getParameter("holderName2"));	
				}
				if(request.getParameter("cardNumber2")!=null && !request.getParameter("cardNumber2").equals("")){
					bean.setCardNo(request.getParameter("cardNumber2"));
				}
				MasterBankTbl bank = null;
				if(request.getParameter("bank2")!=null && !request.getParameter("bank2").equals("")){
					bank = new MasterBankTbl();
					bank.setBankId(Integer.parseInt(request.getParameter("bank2")));
				}
				bean.setMasterBankTbl(bank);
				if(request.getParameter("cardType2")!=null && !request.getParameter("cardType2").equals("")){
					bean.setCardType(request.getParameter("cardType2"));
				}
				if(request.getParameter("batchNo2")!=null && !request.getParameter("batchNo2").equals("")){
					bean.setBatchNo(request.getParameter("batchNo2"));
				}
				if(request.getParameter("approvalNo2")!=null && !request.getParameter("approvalNo2").equals("")){
					bean.setApprovalNo(request.getParameter("approvalNo2"));
				}
				if(request.getParameter("tid2")!=null && !request.getParameter("tid2").equals("")){
					bean.setTidNo(Long.parseLong(request.getParameter("tid2")));
				}
				if(request.getParameter("chequeDate2")!=null && !request.getParameter("chequeDate2").equals("")){
					bean.setChequeDate(util.convertStringToDateFormat(request.getParameter("chequeDate2")));
				}
				if(request.getParameter("chequeNeftRno2")!=null && !request.getParameter("chequeNeftRno2").equals("")){
					bean.setChequeNeftRno(request.getParameter("chequeNeftRno2"));	
				}
				if(request.getParameter("remarks2")!=null && !request.getParameter("remarks2").equals("")){
					bean.setRemarks(request.getParameter("remarks2"));	
				}
				boolean flag = dao.savePrivilegeCardRenewal(bean);
				if(flag){
					request.setAttribute("status","Validity Changed Successfully.");
					request.setAttribute("patientId",patientId);
				}else{
					request.setAttribute("status","Transaction Failed.");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	//Rahiman New patient list get start here
	
			public ActionForward getTreatmentHistoryData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				try {
					String sbxAdd=request.getParameter("sbxAdd");
					JsonArray array 				= 	new JsonArray();
					org.hibernate.classic.Session session  				=	HibernateUtil.getSessionFactory().openSession();
					List<ApiLogsTbl> vitalsList =	null;	
					JsonObject row = null;
					try{
						session.beginTransaction();
						vitalsList = session.createQuery("from ApiLogsTbl where onconfirmrequest like '%"+sbxAdd+"%'").list();
						
						if(vitalsList!=null && vitalsList.size()>0){
							
							for (ApiLogsTbl th : vitalsList) {
								if(th!=null){
								row 		= 	new JsonObject();
								if(th.getOnconfirmrequest()!=null){
									row.addProperty("dataConfirm",th.getOnconfirmrequest());
								}else{
								}
								
								array.add(row);
							}
								}
							
							}
						vitalsList.clear();
						session.getTransaction().commit();
					} catch (Exception e) {
						util.printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){session.close();}
					}
					response.setContentType("text/html");
					response.getWriter().print("{\"TreatmentData\":"+array.toString()+"}");
				    PrintWriter out 				= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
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
			
			
			public ActionForward getTreatmentHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				try {
					JsonArray array 				= 	new JsonArray();
					org.hibernate.classic.Session session  				=	HibernateUtil.getSessionFactory().openSession();
					List<ApiLogsTbl> vitalsList =	null;	
					JsonObject row = null;
					try{
						session.beginTransaction();
						vitalsList = session.createQuery("from ApiLogsTbl ").list();
						
						if(vitalsList!=null && vitalsList.size()>0){
							
							for (ApiLogsTbl th : vitalsList) {
								if(th!=null){
								row 		= 	new JsonObject();
								if(th.getProfilesharerequestbody()!=null){
									row.addProperty("dataConfirm",th.getProfilesharerequestbody());
								}else{
								}
								
								array.add(row);
							}
								}
							
							}
						vitalsList.clear();
						session.getTransaction().commit();
					} catch (Exception e) {
						util.printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){session.close();}
					}
					response.setContentType("text/html");
					response.getWriter().print("{\"Treatment\":"+array.toString()+"}");
				    PrintWriter out 				= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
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
			
			//Rahiman New patient list get end here
			
			/**
			 * @author venkat
			 * 
			 * This method is used to save CGSL registration API response into our neura patient database
		     */
			public ActionForward saveOrUpdateApiResponse(ActionMapping mapping, ActionForm form, HttpServletRequest request,
					HttpServletResponse response) throws IOException, ServletException {
				ServletContext servletContext = request.getSession().getServletContext();
				try {
					PatientDetailsTbl bean = (PatientDetailsTbl) form;
//					TokenProcessor tp = TokenProcessor.getInstance();
					// if(tp.isTokenValid(request,true)) {
					String fullAPIUrl = null;
					if(request.getParameter("apiUrl")!=null && !request.getParameter("apiUrl").equals("")) {
						fullAPIUrl = request.getParameter("apiUrl");
					}
					if(fullAPIUrl!=null && !fullAPIUrl.equals("")) {
						if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")) {
							DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
					        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					        LocalDate date = LocalDate.parse(request.getParameter("fromDate"), inputFormatter);
					        String formattedDate = date.format(outputFormatter);
					        LocalDateTime dateTime = LocalDateTime.parse(formattedDate + "T00:00:00");
					        long unixTimestamp = dateTime.toEpochSecond(ZoneOffset.UTC);
					        System.out.println("Unix Timestamp: " + unixTimestamp);
//				            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//				            Date date = dateFormat.parse(request.getParameter("fromDate"));
//				            long unixTimestamp = date.getTime() / 1000; // Convert milliseconds to seconds
				            fullAPIUrl = fullAPIUrl +"&Date="+unixTimestamp;
				            log.info("Unicode format: " + unixTimestamp);
						}
						log.info("API URL : " + fullAPIUrl);
						// "https://workflow-api.iitm.ac.in/HMISpatientdetails?token=9IHGxdjfsHiWz5S&Date=";
//						String apiUrl = "http://localhost:9999/mock/patientRegistrationAPI";
						HttpClient httpClient = new HttpClient();
						GetMethod getMethod = new GetMethod(fullAPIUrl);
						try {
							Map<String, Boolean> recordsInsertionStatusMap = new HashMap<>();
							int statusCode = httpClient.executeMethod(getMethod);
							JSONParser parser = new JSONParser();
							if (statusCode == 200) {
//								sendMsg();
								String responseBody = getMethod.getResponseBodyAsString();
								Object obj = parser.parse(responseBody);
								JSONObject responseJson = (JSONObject) obj;
								JSONObject data = (JSONObject) responseJson.get("Data");
								JSONArray recordsArray = (JSONArray) data.get("Records");
								if(recordsArray!=null) {
									for (int i = 0; i < recordsArray.size(); i++) {
										JSONObject patientData = (JSONObject) recordsArray.get(i);
										PatientDetailsTbl patTbl = new PatientDetailsTbl();
										if(patientData.get("Patient_ID")!=null && !patientData.get("Patient_ID").equals("")) {
											patTbl.setPatientId(patientData.get("Patient_ID").toString());
											bean.setPatientId(patientData.get("Patient_ID").toString());
//											if (StringUtils.isNotEmpty(patientData.get("DEP_EMP_ID").toString())) {
//												deptid.setDeptId(Integer.parseInt(patientData.get("DEP_EMP_ID").toString()));
//												patTbl.setMasterDepartmentTbl(deptid);
//											}
											Map<String, Consumer<String>> setters = new HashMap<>();
											Optional.ofNullable(patientData.get("Username")).map(Object::toString).ifPresent(patTbl::setUserName);

											Optional.ofNullable(patientData.get("Status")).map(Object::toString)
													.ifPresent(status -> patTbl.setPatientStatus(
															status.equalsIgnoreCase("Active") ? "normal" : "BlackList"));

											Optional.ofNullable(patientData.get("TITLE_DESC")).map(Object::toString)
													.ifPresent(titleDesc -> {
														MasterTitleTbl title = new MasterTitleTbl();
														title.setTitleId(1019);
														patTbl.setMasterTitleTbl(title);
													});
											Optional.ofNullable(patientData.get("PATIENT_SOURCE_NAME")).map(Object::toString)
											.ifPresent(titleDesc -> {
												MasterPatientSourceTbl patSource = new MasterPatientSourceTbl();
												patSource.setPatientSourceId(6);
												patTbl.setMasterPatientSourceTbl(patSource);
											});
											Optional.ofNullable(patientData.get("FIRST_NAME")).map(Object::toString)
											.filter(firstName -> !firstName.isEmpty()).ifPresent(patTbl::setFirstName);

											String middleName = Optional.ofNullable(patientData.get("MIDDLE_NAME"))
													.map(Object::toString)
													.map(name -> name.equals("NA") ? "" : name)
													.orElse("");
											if (!middleName.isEmpty()) {
												patTbl.setMiddleName(middleName);
											}else {
												patTbl.setMiddleName("");
											}
											String lastName = Optional.ofNullable(patientData.get("LAST_NAME"))
							                          .map(Object::toString)
							                          .map(name -> name.equals("NA") ? "." : name)
							                          .orElse(".");
											if (!lastName.isEmpty()) {
												patTbl.setLastName(lastName);
											}else {
												patTbl.setLastName("");
											}

											Optional.ofNullable(patientData.get("GENDER")).map(Object::toString).filter(gender -> !gender.isEmpty())
										    .ifPresent(genderDesc -> {
										        MasterGenderTbl gender = new MasterGenderTbl();
										        Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("genderList");
										        Integer key = getIdByDescription(ht, genderDesc);
										        if (key != null) {
										            gender.setGenderId(key);
										            patTbl.setMasterGenderTbl(gender);
										        } else {
										            log.info("No key found for GENDER for patient id : " + patientData.get("Patient_ID"));
										        }
										    });


											Optional.ofNullable(patientData.get("DOB")).map(Object::toString)
										    .ifPresent(dob -> {
										        Date convertedDate = util.convertStringToDateFormatYYYYMMDD(dob);
										        patTbl.setDob(convertedDate);
										    });

										Optional.ofNullable(patientData.get("BLOOD_GROUP")).map(Object::toString)
										    .ifPresent(bloodGroup -> {
										        MasterBloodGroupTbl blood = new MasterBloodGroupTbl();
										        Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("bloodGroupList");
										        Integer key = getIdByDescription(ht, bloodGroup);
										        if (key != null) {
										            blood.setBloodGroupId(key);
										            patTbl.setMasterBloodGroupTbl(blood);
										        } else {
										            log.info("No key found for BLOOD_GROUP for patient id : " + patientData.get("Patient_ID").toString());
										        }
										    });

										Optional.ofNullable(patientData.get("Nationality")).map(Object::toString)
									    .ifPresent(nationality -> {
									        MasterNationalityTbl nation = new MasterNationalityTbl();
									        Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("nationalityList");
									        Integer key = getIdByDescription(ht, nationality);
									        if (key != null) {
									            nation.setNationalityId(key);
									            patTbl.setMasterNationalityTbl(nation);
									        } else {
									            log.info("No key found for Nationality for patient id : " + patientData.get("Patient_ID").toString());
									        }
									    });

										Optional.ofNullable(patientData.get("PATIENT_CATEGORY_DESC")).map(Object::toString)
									    .ifPresent(categoryDesc -> {
									        MasterPatientcategoryTbl catTbl = new MasterPatientcategoryTbl();
									        Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("patientCategoryList");
									        Integer key = getIdByDescription(ht, categoryDesc);
									        if (key != null) {
									            catTbl.setPatientCategoryId(key);
									            patTbl.setMasterPatientcategoryTbl(catTbl);
									        } else {
									            log.info("No key found for PATIENT_CATEGORY_DESC for patient id : " + patientData.get("Patient_ID").toString());
									        }
									    });

										Optional.ofNullable(patientData.get("PATIENT_TYPE")).map(Object::toString)
										    .ifPresent(type -> {
										        MasterPatientTypeTbl patType = new MasterPatientTypeTbl();
										        patType.setPatientTypeId(1001); // Always Patient type is normal confirmed by CGSL
										        patTbl.setMasterPatientTypeTbl(patType);
										      
										    });
	                                      
										MasterInterPatCategoryTbl interPatCat		=	new MasterInterPatCategoryTbl();
										interPatCat.setInterPatCategoryId(1); // Normal
										patTbl.setMasterInterPatCategoryTbl(interPatCat);
										
										Optional.ofNullable(patientData.get("MOBILE")).map(Object::toString)
										    .ifPresent(patTbl::setMobile);
										
										if(patientData.get("MARITAL_STATUS")!=null && !patientData.get("MARITAL_STATUS").equals("")) {
											String maritalStauts = patientData.get("MARITAL_STATUS").toString();
											if(maritalStauts.equalsIgnoreCase("Unmarried") || maritalStauts.equalsIgnoreCase("Single")) {
												patTbl.setMaritalStatus("Single");
											}else {
												patTbl.setMaritalStatus(maritalStauts);
											}
										}

										Optional.ofNullable(patientData.get("Email")).map(Object::toString)
										    .ifPresent(patTbl::setEmail);
										setters.put("PATIENT_SOURCE_NAME", patTbl::setPatientSourceName);
//										setters.put("MARITAL_STATUS", patTbl::setMaritalStatus);
										setters.put("FatherOrHusbandName", patTbl::setFatherName);
										setters.put("MOTHER_NAME", patTbl::setMotherName);

										Optional.ofNullable(patientData.get("RELIGION_DESC"))
									    .map(Object::toString) .filter(relDec -> !relDec.isEmpty()) .ifPresent(religionDesc -> {
									        MasterReligionTbl religion = new MasterReligionTbl();
									        Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("religionList");
									        Integer key = getIdByDescription(ht, religionDesc);
									        if (key != null) {
									            religion.setReligionId(key);
									            patTbl.setMasterReligionTbl(religion);
									        } else {
									            log.info("No key found for RELIGION_DESC for patient id : " + patientData.get("Patient_ID"));
									        }
									    });

										Optional.ofNullable(patientData.get("EMPLOYEE_RELATION"))
								        .map(Object::toString).filter(employ -> !employ.isEmpty())
								        .ifPresent(relationDesc -> {
								            MasterRelationTbl empRelation = new MasterRelationTbl();
								            Hashtable<Integer, String> ht = (Hashtable<Integer, String>) servletContext.getAttribute("relationList");
								            Integer key = getIdByDescription(ht, relationDesc);
								            if (key != null) {
								                empRelation.setRelationId(key);
								                patTbl.setMasterRelationTblByEmployeeRelationId(empRelation);
								            } else {
								                log.info("No key found for EMPLOYEE_RELATION for patient id: " + patientData.get("Patient_ID"));
								            }
								        });
								                
								              //permenant address
												boolean perFlag=false;
												MasterCountryTbl pcountry=null;
												MasterStateTbl pstate=null;
												MasterDistrictTbl pdistrict=null;
												setters.put("OCCUPATION_DESC", patTbl::setOccupationDesc);
												setters.put("CurrentAddress1", patTbl::setCorrHsno);
												setters.put("CurrentAddress2", patTbl::setCorrStreet);
												setters.put("CurrentCity", patTbl::setCorrCity);
												setters.put("CurrentPinCode", patTbl::setCorrPincode);
												PermanentAddressTbl paddress=new PermanentAddressTbl();
												if(patientData.get("PermanentAddress1")!=null && !patientData.get("PermanentAddress1").toString().equals("")){
													paddress.setPerHsno(patientData.get("PermanentAddress1").toString());
													perFlag=true;
												}
												if(patientData.get("PermanentAddress2")!=null &&  !patientData.get("PermanentAddress2").toString().equals("")){
													paddress.setPerStreet(patientData.get("PermanentAddress2").toString());
													perFlag=true;
												}
												if(patientData.get("PermanentCity")!=null && !patientData.get("PermanentCity").toString().equals("") ){
													paddress.setPerCity(patientData.get("PermanentCity").toString());
													perFlag=true;
												}
												Integer countryId = null;
												Optional<String> permanentCountryOpt = Optional.ofNullable(patientData.get("PermanentCountry")).map(Object::toString);
												Optional<String> currentCountryOpt = Optional.ofNullable(patientData.get("CurrentCountry")).map(Object::toString);

												if (permanentCountryOpt.isPresent() && currentCountryOpt.isPresent()) {
												    String permanentCountry = permanentCountryOpt.get();
												    String currentCountry = currentCountryOpt.get();
												    if (permanentCountry.equalsIgnoreCase(currentCountry)) {
												    	Hashtable<Integer, String> countryList = (Hashtable<Integer, String>) servletContext.getAttribute("countryList");
												        countryId = getIdByDescription(countryList, currentCountry);
												        pcountry = new MasterCountryTbl();
												        pcountry.setCountryId(countryId);
												        paddress.setMasterCountryTbl(pcountry);
												        patTbl.setMasterCountryTbl(pcountry);
												        perFlag = true;
												    }
												} else if (permanentCountryOpt.isPresent() || currentCountryOpt.isPresent()) {
													String selectedCountry = permanentCountryOpt.orElse(currentCountryOpt.orElse(""));
												    // Logic for handling when either permanentCountry or currentCountry is present
												    Hashtable<Integer, String> countryList = (Hashtable<Integer, String>) servletContext.getAttribute("countryList");
												    countryId = getIdByDescription(countryList, selectedCountry);
												    pcountry = new MasterCountryTbl();
												    pcountry.setCountryId(countryId);
												    if (permanentCountryOpt.isPresent()) {
												        paddress.setMasterCountryTbl(pcountry);
												    }
												    if (currentCountryOpt.isPresent()) {
												        patTbl.setMasterCountryTbl(pcountry);
												    }
												} else {
												    log.info("No key found for Country for patient id : " + patientData.get("Patient_ID").toString());
												}
												if(countryId == null) {
													countryId = 1001; // if no country save india as default as per CGSL
													pcountry = new MasterCountryTbl();
											        pcountry.setCountryId(countryId);
											        patTbl.setMasterCountryTbl(pcountry);
												}
												if(countryId!=null && !countryId.equals("")) {
													Optional<String> currentStateOpt = Optional.ofNullable(patientData.get("CurrentState")).map(Object::toString);
													Optional<String> permanentStateOpt = Optional.ofNullable(patientData.get("PermanentState")).map(Object::toString);

													if (currentStateOpt.isPresent() && permanentStateOpt.isPresent()) {
													    String currentState = currentStateOpt.get();
													    String permanentState = permanentStateOpt.get();
													    if (permanentState.equalsIgnoreCase(currentState)) {
													    	Hashtable ht = util.getStatesListForPatReg(countryId.toString());
															Integer key = getStateIdByDescription(ht, patientData.get("PermanentState").toString());
													        pstate=new MasterStateTbl();
													        pstate.setStateId(key);
													        paddress.setMasterStateTbl(pstate);
													        patTbl.setMasterStateTbl(pstate);
													        perFlag = true;
													    }
													} else if (currentStateOpt.isPresent() || permanentStateOpt.isPresent()) {
													    String selectedState = currentStateOpt.orElse(permanentStateOpt.orElse(""));
													    // Logic for handling when either currentState or permanentState is present
													    Hashtable ht = util.getStatesListForPatReg(countryId.toString());
													    Integer key = getStateIdByDescription(ht, selectedState);
													    pstate=new MasterStateTbl();
													    pstate.setStateId(key);
													    if (currentStateOpt.isPresent()) {
													        patTbl.setMasterStateTbl(pstate);
													    }
													    if (permanentStateOpt.isPresent()) {
													        paddress.setMasterStateTbl(pstate);
													        perFlag=true;
													    }
													} else {
													    log.warn("No key found for State for patient id : " + patientData.get("Patient_ID").toString());
													}
												}else {
													log.warn("Country key not found so state data will not fetch for patient id: " + patientData.get("Patient_ID").toString());
												}

												if(patientData.get("PermanentPinCode")!=null && !patientData.get("PermanentPinCode").equals("")){
													paddress.setPerPincode(patientData.get("PermanentPinCode").toString());
													perFlag=true;
												}
												if(perFlag==true){
													patTbl.setIsPermanentAddress((byte)1);
												}else{
													patTbl.setIsPermanentAddress((byte)0);
												}
												setters.put("ADHAR_NO", patTbl::setAadharCard);
												//setters.put("EMPLOYEE_STATUS", patTbl::setEmployeeStatus);
												
								                if(patientData.get("ModifiedDate")!=null && !patientData.get("ModifiedDate").equals("")){
								                	Date updatedDate=util.convertStringToDateFormatYYYYMMDD(patientData.get("ModifiedDate").toString());
									                patTbl.setUpdatedDate(updatedDate);
												}
								                HttpSession sess						=	request.getSession(false);
//								                PatientDetailsTbl updateBean=dao.getPatientDetails(bean);
												UserProfilesTbl user	=	(UserProfilesTbl)sess.getAttribute("LoginDetails");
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
												long serverTime 					=	System.currentTimeMillis(); // Get current server time.
												java.util.Date resultdate 			=	new java.util.Date(serverTime);
												patTbl.setGeneratedDate(resultdate);
												patTbl.setGeneratedBy("ERP System");
												patTbl.setUpdatedDate(resultdate);
												patTbl.setUpdatedBy("ERP System");
												patTbl.setGeneratedTime(resultdate);
										    	
//										    	bean.setGeneratedDate(updateBean.getGeneratedDate());
//										    	bean.setGeneratedTime(updateBean.getGeneratedTime());
//										    	bean.setGeneratedBy(updateBean.getGeneratedBy());
//										    	bean.setStartTime(updateBean.getStartTime());
//										    	bean.setPaymentNo(updateBean.getPaymentNo());
//										    	bean.setUpdatedDate(resultdate);
//										    	bean.setUpdatedBy(genBy);
												setters.forEach((key, setter) -> {
												    Optional.ofNullable(patientData.get(key)).map(Object::toString)
												    .filter(str -> !str.isEmpty()).ifPresent(setter);
												});
												PatientDetailsTbl updateBean=dao.getPatientDetails(bean);
												if(updateBean==null) { // Send SMS to first time registered mobile numbers
													if(patTbl.getMobile()!=null && !patTbl.getMobile().isEmpty()) {
														disableSSLValidationAndSendSMS(patTbl);
													}
												}
												
								                boolean saveflag=dao.saveOrUpdate(patTbl);
								                String patentId=patTbl.getPatientId();
								            	recordsInsertionStatusMap.put(patentId, saveflag);
									            if(saveflag){
									            	log.info("Patient Registration Done For PatientID:"+patentId);
									            	paddress.setPatientDetailsTbl(patTbl);
													if(patTbl.getIsPermanentAddress()==1){
														if(updateBean.getIsPermanentAddress()==1){
															PermanentAddressTbl perAddress				=	dao.getPatientPerAddDetails(bean);
															if(perAddress!=null) {
																paddress.setPermanentAddressId(perAddress.getPermanentAddressId());
															}
															util.update(paddress);
														}else{
															dao.save(paddress);
														}
													}
									            }
										}else {
											log.warn("Patient id is null so can't process for insertion:");
										}
										
							                
									}// for end
									int successCount = (int) recordsInsertionStatusMap.values().stream()
											.filter(Boolean::booleanValue).count();
									int failCount = recordsInsertionStatusMap.size() - successCount;
									String message = String.format(
											"Total records processed: %d. Successful records: %d. Failed records: %d.   See log for detailed information",
											recordsInsertionStatusMap.size(), successCount, failCount);
									request.setAttribute("status", message);
									log.info(message);
									String msg = "Patient Id created successfully with ID : 0001.";
									if (failCount > 0) {
										List<String> failedRecords = recordsInsertionStatusMap.entrySet().stream()
												.filter(entry -> !entry.getValue()) // Filter out successful records
												.map(Map.Entry::getKey).collect(Collectors.toList());

										// Display failed records in log
										failedRecords
												.forEach(patientId -> log.info("Failed records patient Id's : " + patientId));
									}
								}else {
									request.setAttribute("status", "No records found with this input");
								}
							} else { // display error message other than success case
								displayErrorResponseMessage(request, statusCode);
							}
						} catch (ParseException | IOException e) {
							e.printStackTrace();
						} finally {
							if (getMethod != null) {
					            getMethod.releaseConnection();
					        }
						}
					} else {
						request.setAttribute("status", "Please enter API URL");
					}
//					}
//					else{
//						request.setAttribute("status","resubmit");
//						return mapping.findForward("reSubmit");
//					}
				} catch (Exception e) {
					e.printStackTrace();
					log.error(e);
				}
				response.setHeader("Cache-Control", "no-cache"); 
				return mapping.findForward("success");
			}
			
			private void disableSSLValidationAndSendSMS(PatientDetailsTbl patTbl) {
				String mobileNumber = patTbl.getMobile().trim();
				mobileNumber = "9866379872"; // hardcoding maheshwari num temporarly
				try {
					TrustManager[] trustAllCerts = new TrustManager[]{
				            new X509TrustManager() {
				                public X509Certificate[] getAcceptedIssuers() {
				                    return null;
				                }

				                public void checkClientTrusted(X509Certificate[] certs, String authType) {
				                }

				                public void checkServerTrusted(X509Certificate[] certs, String authType) {
				                }
				            }
				        };

				        SSLContext sslContext = SSLContext.getInstance("SSL");
				        sslContext.init(null, trustAllCerts, new SecureRandom());
				        HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
					    HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
					
				        URL url = new URL("https://enterprise.smsgupshup.com/GatewayAPI/rest?v=1.1&method=SendMessage&msg_type=TEXT&userid=2000230894&auth_scheme=plain&password=z6eucW@q%20&format=text&msg="+URLEncoder.encode("Dear "+patTbl.getFirstName()+", Welcome to Crane Global Solutions Limited. Your registration ID is "+patTbl.getPatientId()+" -CGSL", "UTF-8")+"&send_to="+mobileNumber);
				        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				        connection.setRequestMethod("GET");
				        int responseCode = connection.getResponseCode();
				        if (responseCode == HttpURLConnection.HTTP_OK) {
				            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				            String inputLine;
				            StringBuffer resp = new StringBuffer();
				            while ((inputLine = in.readLine()) != null) {
				            	resp.append(inputLine);
				            }
				            in.close();
				            log.info("Registarion msg sent : " + resp.toString());
				        } else {
				        	log.error("Failed to send SMS. Response Code: " + responseCode);
				        }
				        connection.disconnect();
				} catch (Exception e) {
				    e.printStackTrace();
				    log.error(e);
				}
			}


			private void displayErrorResponseMessage(HttpServletRequest request, int statusCode) {
				switch (statusCode) {
				case 400:
					request.setAttribute("status", "Invalid_Key");
					break;
				case 401:
					request.setAttribute("status", "Invalid_ApiName");
					break;
				case 402:
					request.setAttribute("status", "Invalid_Ipaddress");
					break;
				case 403:
					request.setAttribute("status", "Inactive_ApiName");
					break;
				case 404:
					request.setAttribute("status", "Inactive_Vendor");
					break;
				case 405:
					request.setAttribute("status", "Inactive_Ipaddress");
					break;
				case 406:
					request.setAttribute("status", "Unauthorizeduser");
					break;
				default:
				}
			}
			
			public <V> Integer getIdByDescription(Hashtable<Integer, V> hashtable, String valueToCompare) {
			    // Check if the valueToCompare is present in the Ids list
			    if (hashtable.containsKey("Ids")) {
			        ArrayList<Integer> idsList = (ArrayList<Integer>) hashtable.get("Ids");
			        for (Integer id : idsList) {
			            String description = hashtable.get(id).toString();
			            if (description.equalsIgnoreCase(valueToCompare)) {
			                return id;
			            }
			        }
			    }

			    // If not found in the Ids list, search through other values
			    return hashtable.entrySet().stream()
			            .filter(entry -> entry.getValue().toString().equalsIgnoreCase(valueToCompare))
			            .map(Map.Entry::getKey)
			            .findFirst()
			            .orElse(null);
			}
			
			public <V> Integer getStateIdByDescription(Hashtable<Integer, V> hashtable, String valueToCompare) {
				// Check if the valueToCompare is present in the Ids list
				if (hashtable.containsKey("Ids")) {
					ArrayList<Integer> idsList = (ArrayList<Integer>) hashtable.get("Ids");
					for (Integer id : idsList) {
						String description = hashtable.get(id).toString();
						String[] stateArr = description.split("@");
						if (stateArr != null) {
							String trimmedState = stateArr[0].toString().replaceAll("\\s", "");
							String trimmedValue = valueToCompare.trim().replaceAll("\\s", "");
							if (trimmedState.equalsIgnoreCase(trimmedValue)) {
								return id;
							}
						} else {
							log.warn("State master data not found in master state tbl for state: " + valueToCompare);
						}

					}
				}
				return null;
			}
	public ActionForward patientRedirect(final ActionMapping mapping, final ActionForm form, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
		        return mapping.findForward("patientRedirect");
	}
	public ActionForward updateTeleFlag(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			String episodeId="",flag="";
			 if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				 episodeId = request.getParameter("episodeId");
		     }
			 if(request.getParameter("flag")!=null && !request.getParameter("flag").equals("")){
				 flag = request.getParameter("flag");
		     }
		    util.updateTeleConsultation(episodeId,flag);
			
			response.getWriter().print("");
			
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}
	}
}