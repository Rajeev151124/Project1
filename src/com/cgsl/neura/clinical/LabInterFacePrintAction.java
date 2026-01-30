package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import com.cgsl.neura.bean.BookBedMultiLocationTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.LabCommentsTbl;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.GlobalConstants;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Chunk;
//import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;
import com.lowagie.text.pdf.PdfWriter;
/**
 * Nov 26, 2014
 * 
 * @author Govindaraju V
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})

public class LabInterFacePrintAction {
	Utility util = Utility.getInstance();
	UtilityDAO udao = UtilityDAO.getInstance();
	LabInterFaceDAO ldao = new LabInterFaceDAO();
	SimpleDateFormat sdfGlobal = new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy HH:mm");
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	org.apache.log4j.Logger log = Logger
			.getLogger(LabInterFacePrintAction.class);

	// Lab Print

	public void getLabPrint(ArrayList listObj, String patientId,String episodeId, String orderId, String barcodeId,String serRenId, String issuedTo, HttpServletRequest request,HttpServletResponse response, String logoStatus,String deptIDMiCro2) {
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try {
			ArrayList<LabResultMcTbl> list = null;
			ArrayList deptList = null;
			byte[] barcode1;
            String barCodeConvert =null;
			SimpleDateFormat sdfH = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            SimpleDateFormat sdfH1 = new SimpleDateFormat("dd/MM/yyyy hh:mm aa");
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
			Iterator listIT = listObj.iterator();
			String genderSingleL = "";
			com.lowagie.text.Document document = new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30); // left,right,top,bottom
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			  String directoryPath = request.getRealPath("/") ;
			 /* String existingFilePath = findFilePathWithDetails(directoryPath,patientId, serRenId );
		        if (existingFilePath != null) {
		            deletePDF(existingFilePath); // Delete the existing PDF file
		        }*/
			String str = request.getRealPath("/");
			str = str + "/Prints/"+random4Digits+"labPrint" + patientId + "" + serRenId + ".pdf";
			File tmpDir = new File(str);
			boolean exists = tmpDir.exists();
			if (!exists){
				PdfWriter.getInstance(document, new FileOutputStream(str));
			}
			
			document.open();
			// logo and address by varshini
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			//Added for barcode by srikar
			 //barcode start here 
                  
                   if(episodeDetailsTbl!=null){
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){
                	   float[] widthBar={1f};
                       PdfPTable tableBar = new PdfPTable(widthBar);
                       tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                       tableBar.setWidthPercentage(100);
                       
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				document.add(tableBar);
                }
              }   
		
               //barcode end here
// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
			tableH.getDefaultCell().setBorder(Rectangle.BOX);

			if (logoStatus.equals("")	&& logoStatus.equalsIgnoreCase("withoutLogo")) {
				
			} else {
				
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
       	    	//tableH.addCell(n11HHImg);
				
		    	Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa1.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);
				n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
			    document.add(tableH); 

	            
			}
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session
					.getAttribute("LoginDetails");
			Long printCount = 1l;
			int patCount = 0;
			while (listIT.hasNext()) {
				Object[] object = (Object[]) listIT.next();
				patientId = object[0].toString();
				episodeId = object[1].toString();
				orderId = object[2].toString();
				serRenId = object[3].toString();
				issuedTo = object[4].toString();

				deptList = ldao.getDepartmentsFromServiceList(patientId,
						episodeId, orderId, null, serRenId);

				patCount++;
				if (patCount > 1) {
					document.newPage();
				}
				if (deptList != null && deptList.size() > 0) {//deptList = 2
					String deptIDMiCro = "";
					String deptID = "";
					for (int i = 0; i < deptList.size(); i++) {
						if (i > 0) {
						deptIDMiCro = deptList.get(i).toString();
						deptID = deptList.get(i).toString();
						

							document.newPage();
						}
					}
						if (deptIDMiCro != null && deptIDMiCro.equals("1222")) {// Histopathology
							float[] hwidths = { 1f };
							PdfPTable htable = new PdfPTable(hwidths);
							htable.getDefaultCell().setBorder(0);
							htable.getDefaultCell().setBorderWidth(0f);
							htable.setWidthPercentage(100);
							

							list = ldao.getServiceListByDept(patientId,episodeId, orderId, barcodeId, serRenId,deptID);
							if (list != null && list.size() > 0) {

								
								int index = 1;
								int jTest = 1;
								String panelID = "";
								String groupID = "";
								String authorizedBy = "";
								String empCode = "";
								String checkedBy = "";
								String recordedBy = "";
								String reprintedBy = "";
								String authorizedDate = "";
								String reprintedDate = "";
								String hodName = "";
								String finalComments = "";
								String machineName = "";
								byte[] hodSignature = null;
								byte[] checkedBySignature = null;
								// newly added
								String checkEmpID = "";
								String checkDesig = "";
								String authQfn = "";
								String authDesig = "";
								String groupMethodName = "";
								String regNum = "";
								String secAuthRegNum = "";
								byte[] secLvlAuthSig = null;
								String secLvlAuthBy = "";
								String secLvlAuthDesig = "";
								String secLvlAuthDate = "";
								String ammendum = "";
								String ammendumBy = "";
								String ammendByDesig = "";
								String ammendByRegNum = "";
								byte[] ammendBySig = null;
								String ammendDate = "";
								String finalRemarks = "";
								String interpretation = "";
								String drQualification = "";

								float[] widthgs = { 0.35f, 0.25f, 0.15f, 0.25f };
								PdfPTable table1 = new PdfPTable(widthgs);
								table1.getDefaultCell().setBorder(
										Rectangle.NO_BORDER);
								table1.setWidthPercentage(100);

								float[] widthHead = { 0.55f, 0.3f, 0.15f,
										0.25f, 0.15f };
								PdfPTable table1Head = new PdfPTable(widthHead);
								table1Head.getDefaultCell().setBorder(
										Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);

								float[] widthsDRgs = { 0.3f, 0.3f };
								PdfPTable table4gs = new PdfPTable(widthsDRgs);
								table4gs.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4gs.setWidthPercentage(100);
								boolean nablLogoFlag = false;
								for (LabResultMcTbl resultVO : list) {
									if (resultVO.getMasterTestParametersTbl()
											.getNablValue() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 1) {
										nablLogoFlag = true;
										break;
									}
								}
								int img=0;			
								for (LabResultMcTbl resultVO : list) {
									img=img+1;
									ArrayList<ParametersValueTbl> diag = null;
									String pId = "";
									String eId = "";
									String orderID = "";
									String pTitle = "";
									String dTitle = "";
									String fName = "";
									String mName = "";
									String lName = "";
									String patName = "";
									String testResult = "";
									String age = "";
									String genderDesc = "";
									String resultType = "";
									String specimanNo = "";
									String specimanType = "";
									String specimanTypeFianl = "";
									String nationality = "";
									String consDr = "";
									String location = "";
									String bedName = "";
									String categoryNo = "";
									String clinicalComments = "";
									String orderedDate = "";
									String registeredDate = "";
									String collectedDate = "";
									String receivedDate = "";
									Integer servicRenId = null;
									String reportedDate = null;
									String category = "";
									String RefDoctor = "";// aded by sagar
									if (index == 1) {
										if (resultVO.getPatientDetailsTbl() != null) {
											pId = resultVO
													.getPatientDetailsTbl()
													.getPatientId();
											if (resultVO.getPatientDetailsTbl()
													.getMasterTitleTbl() != null
													&& resultVO
															.getPatientDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												pTitle = resultVO
														.getPatientDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
											}
											if (resultVO.getPatientDetailsTbl()
													.getFirstName() != null) {
												fName = resultVO
														.getPatientDetailsTbl()
														.getFirstName();
												fName = Character
														.toUpperCase(fName
																.charAt(0))
														+ fName.substring(1);
											}
											if (resultVO.getPatientDetailsTbl()
													.getMiddleName() != null) {
												mName = resultVO
														.getPatientDetailsTbl()
														.getMiddleName();
											}
											if (resultVO.getPatientDetailsTbl()
													.getLastName() != null) {
												lName = resultVO
														.getPatientDetailsTbl()
														.getLastName();
											}
											patName = pTitle + " " + fName
													+ " " + lName;
											if(mName!=null && !mName.equals(""))
												patName = pTitle + " " + fName + " " + mName + " " + lName;
												
											if (resultVO.getPatientDetailsTbl()
													.getDob() != null) {
												String agefull = util
														.convertDatetoAge(sdfGlobal
																.format(resultVO
																		.getPatientDetailsTbl()
																		.getDob()));
												if (agefull != null
														&& !agefull.equals("")
														&& agefull
																.contains("Y")) {
													String[] splited = agefull
															.split("Y");// Split
																		// the
																		// string
																		// by
																		// spaces
													if (splited.length > 0
															&& splited[0]
																	.trim() != null
															&& !splited[0]
																	.trim()
																	.equals("")) {
														age = splited[0] + "Y";
													}
												} else {
													age = agefull;
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterGenderTbl() != null) {
												genderDesc = resultVO
														.getPatientDetailsTbl()
														.getMasterGenderTbl()
														.getGenderDesc();
												if (genderDesc
														.equalsIgnoreCase("Male")) {
													genderSingleL = "Male";
												} else {
													genderSingleL = "Female";
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterNationalityTbl() != null) {
												nationality = resultVO
														.getPatientDetailsTbl()
														.getMasterNationalityTbl()
														.getNationalityDesc();
											}

										}
										if (resultVO.getMachineName() != null) {
											machineName = resultVO
													.getMachineName();
										}
										if (resultVO.getGeneratedBy() != null) {
											checkedBy = resultVO
													.getGeneratedBy();
										}
										if (resultVO.getRecordedBy() != null) {
											recordedBy = resultVO
													.getRecordedBy();
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											authorizedBy = "Dr. "
													+ resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
											empCode = resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getEmpCode();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											secLvlAuthBy = "Dr. "
													+ resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO.getFinalComments() != null) {
											finalComments = resultVO
													.getFinalComments();
										}
										if (resultVO.getFinalRemarks() != null) {
											finalRemarks = resultVO
													.getFinalRemarks();
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
										}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
										}
										if (resultVO.getGeneratedDate() != null) {
											authorizedDate = sdfH
													.format(resultVO
															.getGeneratedDate());
										}
										if (resultVO.getSecondAuthTime() != null) {
											secLvlAuthDate = sdfH
													.format(resultVO
															.getSecondAuthTime());
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											secLvlAuthSig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											secLvlAuthDesig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}

										// ammendum
										if (resultVO.getAmmendumResult() != null
												&& !resultVO
														.getAmmendumResult()
														.equals("")) {
											ammendum = resultVO
													.getAmmendumResult();
										}
										if (resultVO.getAmmendumTime() != null) {
											ammendDate = sdfH.format(resultVO
													.getAmmendumTime());
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											ammendumBy = "Dr. "
													+ resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											ammendByDesig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
											ammendByRegNum = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getEmpRegNum().toString();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											ammendBySig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}

										if (resultVO.getPrintCount() != null
												&& resultVO.getPrintCount() > 0
												) {
											printCount = resultVO
													.getPrintCount() + 1;
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserGeneratedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
													checkedBySignature = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													checkedBy = Character
															.toUpperCase(checkedBy
																	.charAt(0))
															+ checkedBy
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													checkedBy = checkedBy
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserGeneratedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + checkedBy;
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getEmpCode() != null) {
													checkEmpID = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getEmpCode();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserGeneratedBy()
																.getEmpDetailsTbl()
																.getDesigation() != null) {
													checkDesig = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getDigitalSignature() != null) {
													hodSignature = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													hodName = Character
															.toUpperCase(hodName
																	.charAt(0))
															+ hodName
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													hodName = hodName
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserAuthorizedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + hodName;
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
													authDesig = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getQualification() != null) {
													authQfn = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getQualification();
												}
											}
										}
										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											servicRenId = resultVO
													.getEpisodeServiceRenderedTbl()
													.getServiceRenderedId();
										}
										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											orderID = resultVO
													.getEpisodeServiceRenderedTbl()
													.getOrderId();
										}

										if (resultVO.getGeneratedTime() != null) {
											reportedDate = sdfH1.format(resultVO
													.getGeneratedTime());

										}
										//if (i == 0) {
											ldao.updatePrintCount(printCount,
													servicRenId, issuedTo);
										//}

										if (resultVO.getMasterTestTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl()
														.getMasterSpecimenSpTbl() != null) {
											specimanType = resultVO
													.getMasterTestTbl()
													.getMsMatServiceHeaderSpTbl()
													.getMasterSpecimenSpTbl()
													.getSpecimenSpDesc();
											if (!specimanTypeFianl
													.contains(specimanType)) {
												if (specimanTypeFianl
														.equals("")) {
													specimanTypeFianl = specimanType;
												} else {
													specimanTypeFianl = specimanTypeFianl
															+ ","
															+ specimanType;
												}
											}
										}
										if (resultVO.getEpisodeDetailsTbl() != null) {
											eId = resultVO
													.getEpisodeDetailsTbl()
													.getEpisodeId();
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null) {
												consDr = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getFirstName()
														+ " "
														+ resultVO
																.getEpisodeDetailsTbl()
																.getEmpDetailsTbl()
																.getLastName();
											}
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												dTitle = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
												if (consDr != null
														&& !consDr.equals("")) {
													consDr = dTitle + " "
															+ consDr;
												}
											}
											// added by sagar
											if (resultVO.getEpisodeDetailsTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl() != null) {
												RefDoctor = resultVO
														.getEpisodeDetailsTbl()
														.getRefDoctor().trim();
											}
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null) {
												RefDoctor = resultVO.getEpisodeDetailsTbl()
														.getEmpDetailsTbl().getFirstName()
														+ " "
														+ resultVO.getEpisodeDetailsTbl()
																.getEmpDetailsTbl()
																.getLastName();
											}
											if (resultVO
													.getEpisodeServiceRenderedTbl() != null
													&& resultVO
															.getEpisodeServiceRenderedTbl()
															.getGeneratedTime() != null) {
												orderedDate = sdfH
														.format(resultVO
																.getEpisodeServiceRenderedTbl()
																.getGeneratedTime());
											}
										}
										if (!pId.equals("") && !eId.equals("")) {
											BookBedTbl bed = (BookBedTbl) util
													.getObjectWithTwoConditions(
															"BookBedTbl",
															"patientDetailsTbl.patientId",
															pId,
															"episodeDetailsTbl.episodeId",
															eId);
											if (bed != null) {
												if (bed.getMasterBedTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl()
																.getMasterFloorTbl() != null) {
													location = bed
															.getMasterBedTbl()
															.getNursingCategoryTbl()
															.getMasterFloorTbl()
															.getFloorDesc();
													bedName = bed
															.getMasterBedTbl()
															.getBedName();
												}
											}
											category = util
													.getPatientPayerType(pId,
															eId);
										}
										if (resultVO.getLabSampleMcTbl() != null) {
											collectedDate = sdfH1
													.format(resultVO
															.getLabSampleMcTbl()
															.getTimeOfCollection());
										}
										if (resultVO.getLabSampleMcTbl() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null) {
											receivedDate = sdfH1.format(resultVO
													.getLabSampleMcTbl()
													.getDateOfAck());
										}
										// added by sagar for doctor
										// qualification
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getQualification() != null
												&& !resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getQualification()
														.equals("")) {
											drQualification = resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getQualification();
										} else {
											drQualification = "";
										}
										
										if(img==1 && nablLogoFlag){

											// logo and address by Rahiman 
			 float[] widthsH2={1f};
       	        PdfPTable tableH2 = new PdfPTable(widthsH2);
       	     tableH2.getDefaultCell().setBorder(Rectangle.BOX);
       	  tableH2.setWidthPercentage(105);
	    	Image qrimgH;
	    
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	   
			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(95f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH2.addCell(n11HHImg);
											htable.addCell(tableH2);
											
										}
										else 
										{
														// logo and address by Rahiman 
			 float[] widthsH1={1f};
       	        PdfPTable tableH1 = new PdfPTable(widthsH1);
       	     tableH1.getDefaultCell().setBorder(Rectangle.BOX);
       	  tableH1.setWidthPercentage(105);
	    	Image qrimgH;
	    
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	   
			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(95f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH1.addCell(n11HHImg);
											htable.addCell(tableH1);
										}
										
										float[] widths = { 0.20f, 0.20f, 0.20f, 0.20f };

										PdfPTable table = new PdfPTable(widths);
										table.getDefaultCell().setBorder(
												Rectangle.BOX);
										table.setWidthPercentage(100);

										PdfPCell a1 = new PdfPCell(
												new Paragraph("Patient Name",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a2 = new PdfPCell(
												new Paragraph(" " + patName,
														FontFactory.getFont(
																"Calibri", 11,
																Font.BOLD,
																Color.BLACK)));
										PdfPCell a3 = new PdfPCell(
												new Paragraph("Age/Sex",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a4 = new PdfPCell(
												new Paragraph(" " + age + " / "
														+ genderSingleL,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										a1.disableBorderSide(Rectangle.BOX);
										a2.disableBorderSide(Rectangle.BOX);
										a3.disableBorderSide(Rectangle.BOX);
										a4.disableBorderSide(Rectangle.BOX);
										table.addCell(a1);
										table.addCell(a2);
										table.addCell(a3);
										table.addCell(a4);

										PdfPCell b1 = new PdfPCell(
												new Paragraph("Patient ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b2 = new PdfPCell(
												new Paragraph(" " + pId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b3 = new PdfPCell(
												new Paragraph("Episode ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b4 = new PdfPCell(
												new Paragraph(" " + eId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										b1.disableBorderSide(Rectangle.BOX);
										b2.disableBorderSide(Rectangle.BOX);
										b3.disableBorderSide(Rectangle.BOX);
										b4.disableBorderSide(Rectangle.BOX);
										table.addCell(b1);
										table.addCell(b2);
										table.addCell(b3);
										table.addCell(b4);

										String epType = "IP,ER,DC";
										if (epType
												.contains(eId.substring(0, 2))) {
											PdfPCell c11 = new PdfPCell(
													new Paragraph(
															"Location",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c12 = new PdfPCell(
													new Paragraph(
															" " + location,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c13 = new PdfPCell(
													new Paragraph(
															"Bed No",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c14 = new PdfPCell(
													new Paragraph(
															" " + bedName,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											c11.disableBorderSide(Rectangle.BOX);
											c12.disableBorderSide(Rectangle.BOX);
											c13.disableBorderSide(Rectangle.BOX);
											c14.disableBorderSide(Rectangle.BOX);
											table.addCell(c11);
											table.addCell(c12);
											table.addCell(c13);
											table.addCell(c14);
										}

										PdfPCell d2 = null;
										PdfPCell d1 = new PdfPCell(
												new Paragraph("Ref.Doctor",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										if (consDr != null
												&& !consDr.equals("")) {
											d2 = new PdfPCell(new Paragraph(" "
													+ consDr,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
										} else {
											d2 = new PdfPCell(new Paragraph(" "
													+ "",
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
										}
										PdfPCell d3 = new PdfPCell(
												new Paragraph("Category",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell d4 = new PdfPCell(
												new Paragraph(" " + category,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										d1.disableBorderSide(Rectangle.BOX);
										d2.disableBorderSide(Rectangle.BOX);
										d3.disableBorderSide(Rectangle.BOX);
										d4.disableBorderSide(Rectangle.BOX);
										table.addCell(d1);
										table.addCell(d2);
										table.addCell(d3);
										table.addCell(d4);

										PdfPCell e1 = new PdfPCell(
												new Paragraph("Sample Coll.On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e2 = new PdfPCell(
												new Paragraph(" "
														+ collectedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e3 = new PdfPCell(
												new Paragraph(
														"Sample Received",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e4 = new PdfPCell(
												new Paragraph(" "
														+ receivedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));

										e1.disableBorderSide(Rectangle.BOX);
										e2.disableBorderSide(Rectangle.BOX);
										e3.disableBorderSide(Rectangle.BOX);
										e4.disableBorderSide(Rectangle.BOX);
										table.addCell(e1);
										table.addCell(e2);
										table.addCell(e3);
										table.addCell(e4);
										PdfPCell f1 = new PdfPCell(
												new Paragraph("Reported On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f2 = new PdfPCell(
												new Paragraph(" "
														+ reportedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f3 = new PdfPCell(
												new Paragraph("",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f4 = new PdfPCell(
												new Paragraph("",
														FontFactory.getFont(
																"Calibri", 11,
																Font.BOLD,
																Color.BLACK)));

										f1.disableBorderSide(Rectangle.BOX);
										f2.disableBorderSide(Rectangle.BOX);
										f3.disableBorderSide(Rectangle.BOX);
										f4.disableBorderSide(Rectangle.BOX);
										table.addCell(f1);
										table.addCell(f2);
										table.addCell(f3);
										table.addCell(f4);
										PdfPCell p1 = new PdfPCell(table);
										p1.setPadding(0);
										p1.setBorderWidth(1f);
										p1.setLeading(0f, 0f);
										htable.addCell(p1);
									}
									if (resultVO.getPrefixType() != null) {
										testResult = resultVO.getPrefixType();
									}
									if (resultVO.getPatientDetailsTbl() != null
											&& resultVO.getPatientDetailsTbl()
													.getMasterGenderTbl() != null) {
										genderDesc = resultVO
												.getPatientDetailsTbl()
												.getMasterGenderTbl()
												.getGenderDesc();
									}
									if (resultVO.getMasterTestParametersTbl() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getResultType() != null) {
										resultType = resultVO
												.getMasterTestParametersTbl()
												.getResultType();
									}

									String testDesc = resultVO
											.getMasterTestTbl().getTestDesc();
									if (resultVO.getMasterTestParametersTbl()
											.getNablValue() == 0) {
										testDesc = testDesc;
									}
									PdfPCell n1 = new PdfPCell(new Paragraph(
											testDesc, FontFactory.getFont(
													"Calibri", 10, Font.BOLD,
													Color.BLACK)));
									n1.setColspan(2);
									n1.disableBorderSide(Rectangle.BOX);
									n1.setBorder(PdfPCell.NO_BORDER);
									table4gs.addCell(n1);

									byte[] image1 = null;
									byte[] image2 = null;
									if (resultVO.getImage1() != null) {
										image1 = resultVO.getImage1();

									}
									if (resultVO.getImage2() != null) {
										image2 = resultVO.getImage2();

									}
									if (image1 != null && image1.length > 0) {
										Image qrimg = Image.getInstance(image1);
										qrimg.setAlignment(Image.MIDDLE);
										qrimg.scalePercent(40f);
										table4gs.addCell(qrimg);
									} else {
										table4gs.addCell("");
									}
									if (image2 != null && image2.length > 0) {
										Image qrimg = Image.getInstance(image2);
										qrimg.setAlignment(Image.MIDDLE);
										qrimg.scalePercent(40f);
										table4gs.addCell(qrimg);
									} else {
										table4gs.addCell("");
									}

									PdfPCell n11 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
									n11.setColspan(2);
									n11.disableBorderSide(Rectangle.BOX);
									n11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									n11.setBorder(PdfPCell.NO_BORDER);
									table4gs.addCell(n11);
									index++;
								}// For

								PdfPCell p12 = new PdfPCell(table4gs);
								p12.setPadding(0);
								p12.setBorderWidth(0f);
								p12.disableBorderSide(Rectangle.LEFT);
								p12.disableBorderSide(Rectangle.RIGHT);
								p12.disableBorderSide(Rectangle.BOTTOM);
								htable.addCell(p12);
								htable.setHeaderRows(2);

								float[] width = { 0.3f, 0.8f, 0.3f };
								PdfPTable table4 = new PdfPTable(width);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								
								if (machineName != null
										&& !machineName.equals("")) {
									PdfPCell j1g = new PdfPCell(new Paragraph(
											"This Test is Performed on "
													+ machineName,
											FontFactory.getFont("Calibri", 9,
													Font.BOLD, Color.BLACK)));
									j1g.setColspan(3);
									j1g.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1g);
								}
								if (finalRemarks != null && !finalRemarks.trim().equals("")) {
								    float[] widths = {0.22f, 0.78f};
								    PdfPTable interpretationTable = new PdfPTable(widths);
								    interpretationTable.setWidthPercentage(100f);
								    Paragraph label = new Paragraph("Interpretation",
								            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
								    PdfPCell labelCell = new PdfPCell(label);
								    labelCell.setBorder(Rectangle.BOX);
								    labelCell.setPadding(6f);
								    Paragraph value = new Paragraph(finalRemarks,
								            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
								    PdfPCell valueCell = new PdfPCell(value);
								    valueCell.setBorder(Rectangle.BOX);
								    valueCell.setPadding(6f);
								    interpretationTable.addCell(labelCell);
								    interpretationTable.addCell(valueCell);
								    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
								    wrapperCell.setBorder(PdfPCell.NO_BORDER);
								    wrapperCell.setColspan(3);
								    table4.addCell(wrapperCell);
								}else{
									  float[] widths = {0.22f, 0.78f};
									    PdfPTable interpretationTable = new PdfPTable(widths);
									    interpretationTable.setWidthPercentage(100f);
									    Paragraph label = new Paragraph("Interpretation",
									            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
									    PdfPCell labelCell = new PdfPCell(label);
									    labelCell.setBorder(Rectangle.BOX);
									    labelCell.setPadding(6f);
									    Paragraph value = new Paragraph(interpretation,
									            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
									    PdfPCell valueCell = new PdfPCell(value);
									    valueCell.setBorder(Rectangle.BOX);
									    valueCell.setPadding(6f);
									    interpretationTable.addCell(labelCell);
									    interpretationTable.addCell(valueCell);
									    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
									    wrapperCell.setBorder(PdfPCell.NO_BORDER);
									    wrapperCell.setColspan(3);
									    table4.addCell(wrapperCell);
								}
								// test
								PdfPCell p12L = new PdfPCell(table4);
								p12L.disableBorderSide(Rectangle.LEFT);
								p12L.disableBorderSide(Rectangle.RIGHT);
								p12L.disableBorderSide(Rectangle.BOTTOM);
								p12L.disableBorderSide(Rectangle.TOP);
								p12L.setLeading(0f, 0f);
								htable.addCell(p12L);

								// end of report department wise should come
								// that's way written here
								float[] wg = { 1f };
								PdfPTable gg = new PdfPTable(wg);
								gg.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(
										new Paragraph(
												"-----------: End of Report :------------",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								gg.addCell(sg);
								PdfPCell eor = new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								// test
								float[] widthsDR1 = { 0.7f, 0.3f };
								PdfPTable table41 = new PdfPTable(widthsDR1);
								table41.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table41.setWidthPercentage(100);
								float[] widthsDR2 = { 0.5f };
								PdfPTable table411 = new PdfPTable(widthsDR2);
								table411.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table411.setWidthPercentage(50);
								if (secLvlAuthSig != null
										&& secLvlAuthSig.length > 0) {

									Image qrimg = Image
											.getInstance(secLvlAuthSig);
									qrimg.scaleToFit(80, 70);
									qrimg.setAlignment(Image.ALIGN_LEFT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(85f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else {
									table41.addCell("");
								}
								final Properties imgProperty = new Properties();
								final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
								try {
									imgProperty.load(inStream);
				                }
				                catch (IOException e) {
				                    e.printStackTrace();
				                }
								final String imgPath = imgProperty.getProperty("imagePath3");
								final String patPath = imgPath;
				                File f = new File(patPath);
				                String imagepath = patPath+ "/EmpSignature_"+empCode+ ".png";
				                File f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpg";
				                f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpeg";
								if (hodSignature != null
										&& hodSignature.length > 0) {

									Image qrimg = Image
											.getInstance(hodSignature);
									qrimg.scaleToFit(80, 70);
									qrimg.setAlignment(Image.ALIGN_RIGHT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(85f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else if(f1.exists()){
									Image qrimgH = Image.getInstance(imagepath);
									qrimgH.scaleToFit(90, 70);
									qrimgH.setAlignment(Image.ALIGN_CENTER);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(50f);
									n11HHImg.setPaddingBottom(30);
									n11HHImg.addElement(qrimgH);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									table411.addCell(n11HHImg);
								}else {
									table411.addCell("");
								}
								PdfPCell n1GN1 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n1GN1.setBorder(PdfPCell.NO_BORDER);
								n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table411.addCell(n1GN1);
								PdfPCell n21g = new PdfPCell(new Paragraph(
										"Dated : " + authorizedDate,
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n21g.setBorder(PdfPCell.NO_BORDER);
								n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table411.addCell("");
								PdfPCell n1GN = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 13,
												Font.BOLD, Color.BLACK)));
								n1GN.setBorder(PdfPCell.NO_BORDER);
								n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table411.addCell(n1GN);
								PdfPCell n1GN11 = null;
								if (secLvlAuthBy != null
										&& !secLvlAuthBy.equals("")) {
									n1GN11 = new PdfPCell(new Paragraph(
											secLvlAuthBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
								} else {
									n1GN11 = new PdfPCell(new Paragraph(
											authorizedBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
								}
								if(f1.exists())
								n1GN11.setPaddingTop(30);
								n1GN11.setBorder(PdfPCell.NO_BORDER);
								n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n1GN11);
								PdfPCell n111gn = new PdfPCell(new Paragraph(
										secLvlAuthDesig, FontFactory.getFont(
												"Calibri", 12, Font.BOLD,
												Color.BLACK)));
								n111gn.setBorder(PdfPCell.NO_BORDER);
								n111gn.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n111gn);
								PdfPCell n111gn1 = new PdfPCell(new Paragraph(
										authDesig, FontFactory.getFont(
												"Calibri", 12, Font.BOLD,
												Color.BLACK)));
								n111gn1.setBorder(PdfPCell.NO_BORDER);
								n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n111gn1);
								PdfPCell slrgn = new PdfPCell(new Paragraph(
										secAuthRegNum, FontFactory.getFont(
												"Calibri", 8, Font.NORMAL,
												Color.BLACK)));
								slrgn.setBorder(PdfPCell.NO_BORDER);
								slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table411.addCell(slrgn);
								PdfPCell slrgn1 = new PdfPCell(new Paragraph(
										regNum, FontFactory.getFont("Calibri",
												8, Font.NORMAL, Color.BLACK)));
								slrgn1.setBorder(PdfPCell.NO_BORDER);
								slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table411.addCell(slrgn1);
								// NOTES
								PdfPCell NOTE1 = new PdfPCell(
										new Paragraph(
												"Note: Clinically correlate.Kindly discuss if necessary",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE1.setColspan(2);
								NOTE1.setBorder(PdfPCell.NO_BORDER);
								NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE1);
								PdfPCell NOTE3 = new PdfPCell(new Paragraph(
										"Typed By:" + recordedBy
												+ ";     Checked By:"
												+ checkedBy,
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE3.setColspan(2);
								NOTE3.setBorder(PdfPCell.NO_BORDER);
								NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE3);
								PdfPCell NOTE2 = new PdfPCell(
										new Paragraph(
												"This report relates to the material submitted in the Lab",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE2.setColspan(2);
								NOTE2.setBorder(PdfPCell.NO_BORDER);
								NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE2);
								PdfPCell NOTE4 = new PdfPCell(
										new Paragraph(
												"TEST MARKED WITH * ARE OUTSIDE THE ACCREDITED SCOPE OF THE LABORATORY",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								NOTE4.setColspan(2);
								NOTE4.setBorder(PdfPCell.NO_BORDER);
								NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell("                                     ");
								// test 2
								PdfPCell p12LH = new PdfPCell(table41);
								p12LH.disableBorderSide(Rectangle.LEFT);
								p12LH.disableBorderSide(Rectangle.RIGHT);
								p12LH.disableBorderSide(Rectangle.BOTTOM);
								p12LH.disableBorderSide(Rectangle.TOP);
								p12LH.setLeading(0f, 0f);
								htable.addCell(p12LH);

								if (!ammendum.equals("")) {
									float[] wg1 = { 1f };
									PdfPTable gg1 = new PdfPTable(wg1);
									gg1.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									gg1.setWidthPercentage(100);
									PdfPCell sgh = new PdfPCell(new Paragraph(
											"AMMENDUM", FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
									sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									sgh.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sgh);

									PdfPCell sg1 = new PdfPCell(new Paragraph(
											ammendum, FontFactory.getFont(
													"Calibri", 9, Font.NORMAL,
													Color.BLACK)));
									sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									sg1.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sg1);

									if (ammendBySig != null
											&& ammendBySig.length > 0) {

										Image qrimg = Image
												.getInstance(ammendBySig);
										qrimg.scaleToFit(80, 70);
										qrimg.setAlignment(Image.ALIGN_RIGHT);
										PdfPCell n11HHImg = new PdfPCell();
										n11HHImg.setBorder(PdfPCell.NO_BORDER);
										n11HHImg.setFixedHeight(85f);
										n11HHImg.addElement(qrimg);
										n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n11HHImg);
									} else {
										gg1.addCell("");
									}
									PdfPCell n21 = new PdfPCell(new Paragraph(
											ammendDate, FontFactory.getFont(
													"Calibri", 8, Font.NORMAL,
													Color.BLACK)));
									n21.setBorder(PdfPCell.NO_BORDER);
									n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n21);
									PdfPCell n1G = new PdfPCell(new Paragraph(
											ammendumBy, FontFactory.getFont(
													"Calibri", 12, Font.BOLD,
													Color.BLACK)));
									n1G.setBorder(PdfPCell.NO_BORDER);
									n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n1G);
									PdfPCell n111g = new PdfPCell(
											new Paragraph(ammendByDesig,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
									n111g.setBorder(PdfPCell.NO_BORDER);
									n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n111g);
									PdfPCell slrg = new PdfPCell(new Paragraph(
											ammendByRegNum,
											FontFactory.getFont("Calibri", 8,
													Font.NORMAL, Color.BLACK)));
									slrg.setBorder(PdfPCell.NO_BORDER);
									slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(slrg);

									PdfPCell eor1 = new PdfPCell(gg1);
									eor1.setPadding(0);
									eor1.setBorderWidth(0f);
									htable.addCell(eor1);
								}
								list.clear();
							}// if list

							document.add(htable);

						} else if (deptIDMiCro != null
								&& !deptIDMiCro.equals("1226")) {// Not
																	// Microbiology
																	// and
																	// histopathology
																	// wont come
																	// here
							float[] hwidths = { 1f };
							PdfPTable htable = new PdfPTable(hwidths);
							htable.getDefaultCell().setBorderWidth(0f);
							htable.setWidthPercentage(100);
							//String deptID = deptList.get(i).toString();

							list = ldao.getServiceListByDept(patientId,
									episodeId, orderId, barcodeId, serRenId,
									deptID);

							if (list != null && list.size() > 0) {

								//if (i > 0) {
									document.newPage();
								//}
								int index = 1;
								int jTest = 1;
								String panelID = "";
								String groupID = "";
								String authorizedBy = "";
								String empCode = "";
								String secLvlAuthBy = "";
								String checkedBy = "";
								String recordedBy = "";
								String reprintedBy = "";
								String authorizedDate = "";
								String reprintedDate = "";
								String hodName = "";
								String finalComments = "";
								String machineName = "";
								byte[] hodSignature = null;
								byte[] secLvlAuthSig = null;
								byte[] checkedBySignature = null;
								// newly added
								String checkEmpID = "";
								String checkDesig = "";
								String authQfn = "";
								String authDesig = "";
								String secLvlAuthDesig = "";
								String groupMethodName = "";
								String regNum = "";
								String secAuthRegNum = "";
								String secLvlAuthDate = "";
								String ammendum = "";
								String ammendumBy = "";
								String ammendByDesig = "";
								String ammendByRegNum = "";
								byte[] ammendBySig = null;
								String ammendDate = "";
								String finalRemarks = "";
								String interpretation = "";
								String drQualification = "";

								float[] widthgs = { 0.35f, 0.15f, 0.15f, 0.35f };
								PdfPTable table1 = new PdfPTable(widthgs);
								table1.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);

								String groupSubHead = "";
								String groupSubHeadTemp = "";
								boolean nablLogoFlag = false;
								int img1=0;
								
								for (LabResultMcTbl resultVO : list) {
                                           img1=img1+1;
									ArrayList<ParametersValueTbl> diag = null;
									String pId = "";
									String eId = "";
									String pTitle = "";
									String dTitle = "";
									String fName = "";
									String mName = "";
									String lName = "";
									String patName = "";
									String testResult = "";
									String age = "";
									String genderDesc = "";
									String resultType = "";
									String specimanNo = "";
									String specimanType = "";
									String specimanTypeFianl = "";
									String nationality = "";
									String consDr = "";
									String location = "";
									String bedName = "";
									String categoryNo = "";
									String clinicalComments = "";
									String orderedDate = "";
									String collectedDate = "";
									String receivedDate = "";
									String registeredDate = "";
									Integer servicRenId = null;
									String orderID = null;
									String reportedDate = null;
									String category = "";
									String RefDoctor = "";
									if (index == 1) {
											if (resultVO != null && resultVO.getPatientDetailsTbl() != null) {
											pId = resultVO
													.getPatientDetailsTbl()
													.getPatientId();
											if (resultVO.getPatientDetailsTbl()
													.getMasterTitleTbl() != null
													&& resultVO
															.getPatientDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												pTitle = resultVO
														.getPatientDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
											}
											if (resultVO.getPatientDetailsTbl()
													.getFirstName() != null) {
												fName = resultVO
														.getPatientDetailsTbl()
														.getFirstName();
												fName = Character
														.toUpperCase(fName
																.charAt(0))
														+ fName.substring(1);
											}
											if (resultVO.getPatientDetailsTbl()
													.getMiddleName() != null) {
												mName = resultVO
														.getPatientDetailsTbl()
														.getMiddleName();
											}
											if (resultVO.getPatientDetailsTbl()
													.getLastName() != null) {
												lName = resultVO
														.getPatientDetailsTbl()
														.getLastName();
											}
											patName = pTitle + " " + fName
													+ " " + lName;
											if(mName!=null && !mName.equals(""))
												patName = pTitle + " " + fName + " " + mName + " " + lName;
											if (resultVO.getPatientDetailsTbl()
													.getDob() != null) {
												String agefull = util
														.convertDatetoAge(sdfGlobal
																.format(resultVO
																		.getPatientDetailsTbl()
																		.getDob()));
												if (agefull != null
														&& !agefull.equals("")
														&& agefull
																.contains("Y")) {
													String[] splited = agefull
															.split("Y");// Split
																		// the
																		// string
																		// by
																		// spaces
													if (splited.length > 0
															&& splited[0]
																	.trim() != null
															&& !splited[0]
																	.trim()
																	.equals("")) {
														age = splited[0] + "Y";
													}
												} else {
													age = agefull;
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterGenderTbl() != null) {
												genderDesc = resultVO
														.getPatientDetailsTbl()
														.getMasterGenderTbl()
														.getGenderDesc();
												if (genderDesc
														.equalsIgnoreCase("Male")) {
													genderSingleL = "Male";
												} else {
													genderSingleL = "Female";
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterNationalityTbl() != null) {
												nationality = resultVO
														.getPatientDetailsTbl()
														.getMasterNationalityTbl()
														.getNationalityDesc();
											}

										}
										if (resultVO.getMachineName() != null) {
											machineName = resultVO
													.getMachineName();
										}
										if (resultVO.getGeneratedBy() != null) {
											checkedBy = resultVO
													.getGeneratedBy();
										}
										if (resultVO.getRecordedBy() != null) {
											recordedBy = resultVO
													.getRecordedBy();
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
										
											authorizedBy = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
											empCode = resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getEmpCode();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											secLvlAuthBy =  resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO.getFinalComments() != null) {
											finalComments = resultVO
													.getFinalComments();
										}
										if (resultVO.getFinalRemarks() != null) {
											finalRemarks = resultVO
													.getFinalRemarks();
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
										}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
										}
										if (resultVO.getGeneratedDate() != null) {
											authorizedDate = sdfH
													.format(resultVO
															.getGeneratedTime());
										}
										if (resultVO.getSecondAuthTime() != null) {
											secLvlAuthDate = sdfH
													.format(resultVO
															.getSecondAuthTime());
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											secLvlAuthSig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											secLvlAuthDesig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}

										// ammendum
										if (resultVO.getAmmendumResult() != null
												&& !resultVO
														.getAmmendumResult()
														.equals("")) {
											ammendum = resultVO
													.getAmmendumResult();
										}
										if (resultVO.getAmmendumTime() != null) {
											ammendDate = sdfH.format(resultVO
													.getAmmendumTime());
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											ammendumBy = "Dr. "
													+ resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											ammendByDesig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
											ammendByRegNum = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getEmpRegNum().toString();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											ammendBySig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}

										if (resultVO.getPrintCount() != null
												&& resultVO.getPrintCount() > 0
												) {
											printCount = resultVO
													.getPrintCount() + 1;
										}

										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											orderID = resultVO
													.getEpisodeServiceRenderedTbl()
													.getOrderId();
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserGeneratedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
													checkedBySignature = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													checkedBy = Character
															.toUpperCase(checkedBy
																	.charAt(0))
															+ checkedBy
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													checkedBy = checkedBy
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserGeneratedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + checkedBy;
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getEmpCode() != null) {
													checkEmpID = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getEmpCode();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserGeneratedBy()
																.getEmpDetailsTbl()
																.getDesigation() != null) {
													checkDesig = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getDigitalSignature() != null) {
													hodSignature = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													hodName = Character
															.toUpperCase(hodName
																	.charAt(0))
															+ hodName
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													hodName = hodName
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserAuthorizedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + hodName;
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
													authDesig = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getQualification() != null) {
													authQfn = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getQualification();
												}
											}
										}
										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											servicRenId = resultVO
													.getEpisodeServiceRenderedTbl()
													.getServiceRenderedId();
										}
										//if (i == 0) {
											ldao.updatePrintCount(printCount,
													servicRenId, issuedTo);
										//}

										if (resultVO.getMasterTestTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl()
														.getMasterSpecimenSpTbl() != null) {
											specimanType = resultVO
													.getMasterTestTbl()
													.getMsMatServiceHeaderSpTbl()
													.getMasterSpecimenSpTbl()
													.getSpecimenSpDesc();
											if (!specimanTypeFianl
													.contains(specimanType)) {
												if (specimanTypeFianl
														.equals("")) {
													specimanTypeFianl = specimanType;
												} else {
													specimanTypeFianl = specimanTypeFianl
															+ ","
															+ specimanType;
												}
											}
										}
										if (resultVO.getEpisodeDetailsTbl() != null) {
											eId = resultVO
													.getEpisodeDetailsTbl()
													.getEpisodeId();
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null) {
												consDr = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getFirstName()
														+ " "
														+ resultVO
																.getEpisodeDetailsTbl()
																.getEmpDetailsTbl()
																.getLastName();
											}
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												dTitle = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
												if (consDr != null
														&& !consDr.equals("")) {
													consDr = dTitle + " "
															+ consDr;
												}
											}

											if (resultVO
													.getEpisodeServiceRenderedTbl() != null
													&& resultVO
															.getEpisodeServiceRenderedTbl()
															.getGeneratedTime() != null) {
												orderedDate = sdfH
														.format(resultVO
																.getEpisodeServiceRenderedTbl()
																.getGeneratedTime());
											}
										}

										// added by sagar
										if (resultVO.getEpisodeDetailsTbl() != null
												&& resultVO
														.getEpisodeDetailsTbl() != null) {
											RefDoctor = resultVO
													.getEpisodeDetailsTbl()
													.getRefDoctor();
										}
										if (resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl() != null) {
											RefDoctor = resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl().getFirstName()
													+ " "
													+ resultVO.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getLastName();
										}
										if (!pId.equals("") && !eId.equals("")) {
											BookBedTbl bed = (BookBedTbl) util
													.getObjectWithTwoConditions(
															"BookBedTbl",
															"patientDetailsTbl.patientId",
															pId,
															"episodeDetailsTbl.episodeId",
															eId);
											if (bed != null) {
												if (bed.getMasterBedTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl()
																.getMasterFloorTbl() != null) {
													location = bed
															.getMasterBedTbl()
															.getNursingCategoryTbl()
															.getMasterFloorTbl()
															.getFloorDesc();
													bedName = bed
															.getMasterBedTbl()
															.getBedName();
												}
											}
											category = util
													.getPatientPayerType(pId,
															eId);
										}
										if (resultVO.getLabSampleMcTbl() != null) {
											collectedDate = sdfH1
													.format(resultVO
															.getLabSampleMcTbl()
															.getTimeOfCollection());
										}
										if (resultVO.getLabSampleMcTbl() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null) {
											receivedDate = sdfH1.format(resultVO
													.getLabSampleMcTbl()
													.getDateOfAck());
										}
										if (resultVO.getGeneratedTime() != null) {
											reportedDate = sdfH1.format(resultVO
													.getGeneratedTime());

										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getQualification() != null
												&& !resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getQualification()
														.equals("")) {
											drQualification = resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getQualification();
										}
										
									   if(img1==1 && nablLogoFlag){
										   // logo and address by Rahiman 
			 float[] widthsH1={1f};
       	        PdfPTable tableH1 = new PdfPTable(widthsH1);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	   
			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH1.addCell(n11HHImg);
											htable.addCell(tableH1);
									   }
									   else {
										  // logo and address by Rahiman 
			 float[] widthsH1={1f};
       	        PdfPTable tableH1 = new PdfPTable(widthsH1);
       	     tableH1.getDefaultCell().setBorder(Rectangle.BOX);
       	  tableH1.setWidthPercentage(105);
	    	Image qrimgH;
	    
            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
	 	   
			qrimgH.scaleToFit(500, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(95f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH1.addCell(n11HHImg);
											htable.addCell(tableH1);
									   }
										   
									   
										
										float[] widths = { 0.20f, 0.20f, 0.20f, 0.20f };
										PdfPTable table = new PdfPTable(widths);
										table.getDefaultCell().setBorder(
												Rectangle.BOX);
										table.setWidthPercentage(100);

										PdfPCell a1 = new PdfPCell(
												new Paragraph("Patient Name",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a2 = new PdfPCell(
												new Paragraph(" " + patName,
														FontFactory.getFont(
																"Calibri", 11,
																Font.BOLD,
																Color.BLACK)));
										PdfPCell a3 = new PdfPCell(
												new Paragraph("Age/Sex",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a4 = new PdfPCell(
												new Paragraph(" " + age + " / "
														+ genderSingleL,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										a1.disableBorderSide(Rectangle.BOX);
										a2.disableBorderSide(Rectangle.BOX);
										a3.disableBorderSide(Rectangle.BOX);
										a4.disableBorderSide(Rectangle.BOX);
										table.addCell(a1);
										table.addCell(a2);
										table.addCell(a3);
										table.addCell(a4);

										PdfPCell b1 = new PdfPCell(
												new Paragraph("Patient ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b2 = new PdfPCell(
												new Paragraph(" " + pId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b3 = new PdfPCell(
												new Paragraph("Episode ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b4 = new PdfPCell(
												new Paragraph(" " + eId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										b1.disableBorderSide(Rectangle.BOX);
										b2.disableBorderSide(Rectangle.BOX);
										b3.disableBorderSide(Rectangle.BOX);
										b4.disableBorderSide(Rectangle.BOX);
										table.addCell(b1);
										table.addCell(b2);
										table.addCell(b3);
										table.addCell(b4);

										String epType = "IP,ER,DC";
										if (epType
												.contains(eId.substring(0, 2))) {
											PdfPCell c11 = new PdfPCell(
													new Paragraph(
															"Location",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c12 = new PdfPCell(
													new Paragraph(
															" " + location,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c13 = new PdfPCell(
													new Paragraph(
															"Bed No",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c14 = new PdfPCell(
													new Paragraph(
															" " + bedName,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											c11.disableBorderSide(Rectangle.BOX);
											c12.disableBorderSide(Rectangle.BOX);
											c13.disableBorderSide(Rectangle.BOX);
											c14.disableBorderSide(Rectangle.BOX);
											table.addCell(c11);
											table.addCell(c12);
											table.addCell(c13);
											table.addCell(c14);
										}

										PdfPCell d2 = null;
										PdfPCell d1 = new PdfPCell(
												new Paragraph("Ref.Doctor",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										if (consDr != null
												&& !consDr.equals("")) {
											d2 = new PdfPCell(new Paragraph(" "
													+ consDr,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
										} else {
											d2 = new PdfPCell(new Paragraph(" "
													+ "",
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
										}
										PdfPCell d3 = new PdfPCell(
												new Paragraph("Category",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell d4 = new PdfPCell(
												new Paragraph(" " + category,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										d1.disableBorderSide(Rectangle.BOX);
										d2.disableBorderSide(Rectangle.BOX);
										d3.disableBorderSide(Rectangle.BOX);
										d4.disableBorderSide(Rectangle.BOX);
										table.addCell(d1);
										table.addCell(d2);
										table.addCell(d3);
										table.addCell(d4);
										PdfPCell e1 = new PdfPCell(
												new Paragraph("Sample Coll.On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e2 = new PdfPCell(
												new Paragraph(" "
														+ collectedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e3 = new PdfPCell(
												new Paragraph(
														"Sample Received",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e4 = new PdfPCell(
												new Paragraph(" "
														+ receivedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										e1.disableBorderSide(Rectangle.BOX);
										e2.disableBorderSide(Rectangle.BOX);
										e3.disableBorderSide(Rectangle.BOX);
										e4.disableBorderSide(Rectangle.BOX);
										table.addCell(e1);
										table.addCell(e2);
										table.addCell(e3);
										table.addCell(e4);
										PdfPCell f1 = new PdfPCell(
												new Paragraph("Reported On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f2 = new PdfPCell(
												new Paragraph(
														" " + reportedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f3 = new PdfPCell(
												new Paragraph("",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell f4 = new PdfPCell(
												new Paragraph(" ",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										f1.disableBorderSide(Rectangle.BOX);
										f2.disableBorderSide(Rectangle.BOX);
										f3.disableBorderSide(Rectangle.BOX);
										f4.disableBorderSide(Rectangle.BOX);
										table.addCell(f1);
										table.addCell(f2);
										table.addCell(f3);
										table.addCell(f4);

										PdfPCell p1 = new PdfPCell(table);
										p1.setPadding(5);
										p1.setBorderWidth(2f);
										p1.setLeading(0f, 0f);
										htable.addCell(p1);
									}
									if (resultVO.getPrefixType() != null) {
										testResult = resultVO.getPrefixType();
									}
									if (resultVO.getPatientDetailsTbl() != null
											&& resultVO.getPatientDetailsTbl()
													.getMasterGenderTbl() != null) {
										genderDesc = resultVO
												.getPatientDetailsTbl()
												.getMasterGenderTbl()
												.getGenderDesc();
									}
									if (resultVO.getMasterTestParametersTbl() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getResultType() != null) {
										resultType = resultVO
												.getMasterTestParametersTbl()
												.getResultType();
									}
									if (resultVO
											.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null) { // service
																										// is
																										// panel
										if (resultVO
												.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
												&& panelID.equals("")) {
											panelID = resultVO
													.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
													.getMaterialDesc();
											/*PdfPCell k2p = new PdfPCell(
													new Paragraph(
															""
																	+ resultVO
																			.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
																			.getMaterialDesc(),
															FontFactory
																	.getFont(
																			"Calibri",
																			12,
																			Font.BOLD,
																			Color.BLACK)));
											k2p.setColspan(5);
											k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										
											table1.addCell(k2p);*/
										}
										/*if (resultVO
												.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
												&& resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) { // group
																													// under
																													// panel
											if (groupID.equals("")
													|| groupID
															.equals(resultVO
																	.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																	.getMaterialDesc())) { // group
																							// under
																							// panel
												if (groupID.equals("")) {
													groupID = resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMaterialDesc();
													if(groupID!=null && !groupID.equals("")) {
													PdfPCell k2p = new PdfPCell(
															new Paragraph(
																	""
																			+ groupID,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k2p.setColspan(4);
													
													table1.addCell(k2p);
													}
												}
											} else { // under panel group
														// different
												groupID = resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
														.getMaterialDesc();
												if(groupID!=null && !groupID.equals("")) {
												PdfPCell k2p = new PdfPCell(
														new Paragraph(
																"" + groupID,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
												
												k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												k2p.setColspan(4);
												
												table1.addCell(k2p);
												}
											}
										} else {
											// Added by Sandeep for End border
											// after test group(It will come
											// only if any Direct test is there
											// after group)
											if(groupID!=null && !groupID.equals("")) {
											if (!groupID.equals("")) {
												PdfPCell k2p = new PdfPCell(
														new Paragraph(
																"",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
												k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												k2p.setColspan(4);
												k2p.disableBorderSide(Rectangle.LEFT);
												k2p.disableBorderSide(Rectangle.RIGHT);
												k2p.disableBorderSide(Rectangle.BOTTOM);
												k2p.disableBorderSide(Rectangle.TOP);
												table1.addCell(k2p);
											}
											}
											groupID = "";
										}*/
										if (index == 1) {
											String deptname = "";
											String materialDesc = null;
											if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
											    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
											}
											if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
											    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
											}
											if (materialDesc == null) {
											    materialDesc = "";
											}
											String combinedText = "";
											if(materialDesc!=null && !materialDesc.equals(""))
												combinedText = ( materialDesc + " (" + deptname + ")");
											if(panelID!=null && !panelID.equals(""))
												combinedText = ( panelID + " (" + deptname + ")");
											else if(materialDesc==null || materialDesc.equals(""))
												combinedText = deptname;
											float[] wg = {1f};
											PdfPTable gg = new PdfPTable(wg);
											gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											gg.setWidthPercentage(100);
											Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
											PdfPCell sg = new PdfPCell(combinedParagraph);
											sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											sg.setBorder(PdfPCell.NO_BORDER);
											sg.disableBorderSide(Rectangle.BOX);
											gg.addCell(sg);
											PdfPCell eor = new PdfPCell(gg);
											eor.setPadding(0);
											eor.setBorderWidth(0f);
											htable.addCell(eor);
											PdfPCell k1t = new PdfPCell(
													new Paragraph(
															"Test Name",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k1t.disableBorderSide(Rectangle.BOX);
											PdfPCell k2t = new PdfPCell(
													new Paragraph(
															"Results",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k2t.disableBorderSide(Rectangle.BOX);
											PdfPCell k3t = new PdfPCell(
													new Paragraph(
															"Units",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k3t.disableBorderSide(Rectangle.BOX);
											PdfPCell k4t = new PdfPCell(
													new Paragraph(
															"Biological Ref.Interval",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k4t.disableBorderSide(Rectangle.BOX);
											PdfPCell k11 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k12 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k13 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k14 = new PdfPCell(
													new Paragraph(""));
											
											k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											
											k11.disableBorderSide(Rectangle.BOX);
											k12.disableBorderSide(Rectangle.BOX);
											k13.disableBorderSide(Rectangle.BOX);
											k14.disableBorderSide(Rectangle.BOX);

											table1.addCell(k1t);
											table1.addCell(k2t);
											table1.addCell(k3t);
											table1.addCell(k4t);
											table1.addCell(k11);
											table1.addCell(k12);
											table1.addCell(k13);
											table1.addCell(k14);

										}
										// start sub head
										if (groupSubHead != null) {
											if (resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
													&& resultVO
															.getMasterTestTbl() != null) {
												groupSubHead = ldao
														.getGroupSubHeading(
																resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																		.getMaterialServiceSpId(),
																resultVO.getMasterTestTbl()
																		.getTestId());
											}
											if (groupSubHead != null
													&& groupSubHead.equals("")
													|| groupSubHeadTemp
															.equalsIgnoreCase(groupSubHead)) {
												groupSubHeadTemp = groupSubHead;
												if (groupSubHead.equals("")) {
													PdfPCell k1tgg = new PdfPCell(
															new Paragraph(
																	groupSubHead,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k1tgg.setColspan(5);
													
													k1tgg.disableBorderSide(Rectangle.BOX);

													table1.addCell(k1tgg);
												}
											} else {
												groupSubHeadTemp = groupSubHead;
												PdfPCell k1tg = new PdfPCell(
														new Paragraph(
																groupSubHead,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
												k1tg.setColspan(5);
												k1tg.disableBorderSide(Rectangle.BOX);
												table1.addCell(k1tg);
											}
										} else {
											groupSubHead = "";
											groupSubHeadTemp = "";

										}
										// end sub head
										if (resultType
												.equalsIgnoreCase("Value")) {
											Session session2 = HibernateUtil
													.getSessionFactory()
													.openSession();
											try {
												//session2.beginTransaction();

												diag = ldao
														.getParameterValues(
																resultVO.getMasterTestParametersTbl()
																		.getTestParamId(),
																genderDesc,
																resultVO.getPatientDetailsTbl()
																		.getDob(),
																session2,
																resultVO.getEpisodeServiceRenderedTbl()
																		.getGeneratedDate());
												//session2.getTransaction().commit();

											} catch (Exception e) {
												util.printStackTraceMessage(e);
												log.error(e);
											} finally {
												if (session2.isOpen()) {
													session2.close();
												}
											}

											if (diag != null && diag.size() > 0) {
												float[] widthsDR = { 0.55f,
														0.1f, 0.07f, 0.35f };
												PdfPTable table12 = new PdfPTable(
														widthsDR);
												table12.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												float[] widthsDRgg = { 1f };
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell h1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												// Method For PdfPtable
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}

												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}

												PdfPCell h2 = null;
												String resultUom = "";
												if (resultVO
														.getMasterTestParametersTbl() != null
														&& resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl() != null) {
													resultUom = resultVO
															.getMasterTestParametersTbl()
															.getMasterUomSpTbl()
															.getUomSpDesc();
												}
												PdfPCell h3 = new PdfPCell(
														new Paragraph(
																resultUom,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												Iterator itd = diag.iterator();
												Double val1 = 0.0d, val2 = 0.0d;
												float[] widthsInner3 = { 1f };
												PdfPTable table3 = new PdfPTable(
														widthsInner3);
												table3.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												boolean fontForManualResult = true;
												while (itd.hasNext()) {
													ParametersValueTbl paramObj = (ParametersValueTbl) itd
															.next();
													if (paramObj.getPrefix() != null
															&& !paramObj
																	.getPrefix()
																	.equals("critical")) {

														if (paramObj
																.getValue1() != null) {
															val1 = paramObj
																	.getValue1();
														}
														if (paramObj
																.getValue2() != null) {
															val2 = paramObj
																	.getValue2();
														}

														String operator1 = "", operator2 = "", prefix = "", sufix = "";
														if (paramObj
																.getOperator3() != null) {
															operator1 = paramObj
																	.getOperator3();
														}
														if (paramObj
																.getOperator4() != null) {
															operator2 = paramObj
																	.getOperator4();
														}
														if (paramObj
																.getPrefixDesc() != null
																&& !paramObj
																		.getPrefixDesc()
																		.equals("")) {
															prefix = paramObj
																	.getPrefixDesc();
														}
														if (paramObj
																.getSuffix() != null
																&& !paramObj.getSuffix().equals("NULL") && !paramObj
																		.getSuffix()
																		.equals("")) {
															sufix = paramObj
																	.getSuffix();
														}
														PdfPCell i2 = null;
														if (val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ "0.0"
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")){
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ operator1
																					+ val1
																					+ " "
																					+ operator2
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));
															i2.disableBorderSide(Rectangle.BOX);
														}
														if(i2!=null)
														table3.addCell(i2);
													}
													fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
												}

												if (resultVO.getManualResult() != null) {
													String text = resultVO.getManualResult();
													text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
													if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
															&& resultVO.getPrefixType()
																	.equalsIgnoreCase("N")) {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.NORMAL,
																						Color.BLACK)));
													} else {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
													}
													if(fontForManualResult) {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.NORMAL,Color.BLACK)));
													}else {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.BOLD,Color.BLACK)));
													}
												}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);
												// modify by sagar for
												// sampleName adding
												PdfPCell sample = null;
												PdfPCell meth1 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth1 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth1 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");

												diag.clear();
											} else {
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										} else if (resultType
												.equalsIgnoreCase("Fixed")) {
											float[] widthsDR = { 0.55f, 0.3f,
													0.10f, 0.35f };
											PdfPTable table13 = new PdfPTable(
													widthsDR);
											table13.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											float[] widthsDRgg = { 1f };
											String testDesc = resultVO
													.getMasterTestTbl()
													.getTestDesc();
											if (resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 0) {
												testDesc = testDesc;
											}
											PdfPCell h1 = new PdfPCell(
													new Paragraph(
															testDesc,
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);

											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											Paragraph meth1 = new Paragraph(
													methodName,
													FontFactory.getFont(
															"Calibri", 9,
															Font.NORMAL,
															Color.BLACK));
											PdfPCell h2 = new PdfPCell(
													new Paragraph(
															resultVO.getManualResult(),
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											table1.addCell(h1);
											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
											PdfPCell sample = null;
											PdfPCell meth11 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"" ,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth11 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth11 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth11.setPaddingTop(0f);
											meth11.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth11);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
												} else {
											float[] widthsDR = { 0.55f, 0.3f,
													0.10f, 0.35f };
											PdfPTable table4 = new PdfPTable(
													widthsDR);
											table4.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table4.setWidthPercentage(100);
											String testDesc = resultVO
													.getMasterTestTbl()
													.getTestDesc();
											if (resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 0) {
												testDesc = testDesc;
											}
											PdfPCell n1 = new PdfPCell(
													new Paragraph(
															testDesc,
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											n1.disableBorderSide(Rectangle.BOX);
											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											PdfPCell n2 = null;
											if (resultVO.getManualResult() != null) {
												Document  manualResult = Jsoup.parse(resultVO.getManualResult());
												n2 = new PdfPCell(
														new Paragraph(
																manualResult.text()
																		.replace(
																				"&nbsp;",
																				"")
																		.replaceAll(
																				"<br>",
																				"\n")
																		.replace(
																				"&lt;",
																				"<")
																		.replace(
																				"&gt;",
																				">")
																		.replaceAll(
																				"<br/>",
																				"\n"),
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											} else {
												n2 = new PdfPCell(
														new Paragraph(
																"",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											}
											if (n2 != null) {
												n2.disableBorderSide(Rectangle.BOX);
											}
											table1.addCell(n1);
											table1.addCell(n2);
											table1.addCell(" ");
											table1.addCell(" ");
											/*if (methodName != null
													&& !methodName
															.equalsIgnoreCase("")) {
												PdfPCell meth1 = new PdfPCell(
														new Paragraph(
																"Method:    "
																		+ methodName,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.ITALIC,
																				Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}*/
											PdfPCell sample = null;
											PdfPCell meth1 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth1 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth1 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth1.setPaddingTop(0f);
											meth1.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth1);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
}												

									} else if (resultVO
											.getMsMatServiceHeaderSpTblByMaterialPanelSpId() == null
											&& resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) { // Direct
																												// Group

										if (resultVO
												.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
												&& groupID.equals("")) {
											groupID = resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
													.getMaterialServiceSpId();
											/*PdfPCell k2g = new PdfPCell(
													new Paragraph(
															""
																	+ resultVO
																			.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																			.getMaterialDesc(),
															FontFactory
																	.getFont(
																			"Calibri",
																			12,
																			Font.BOLD,
																			Color.BLACK)));
											k2g.setColspan(5);
											k2g.setBorder(PdfPCell.NO_BORDER);
											k2g.disableBorderSide(Rectangle.BOX);
											k2g.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											table1.addCell(k2g);*/
											if (resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
													&& resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												groupMethodName = resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
										}

										if (index == 1) {
											String deptname = "";
											String materialDesc = null;
											if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
											    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
											}
											if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
											    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
											}
											if (materialDesc == null) {
											    materialDesc = "";
											}
											/*String combinedText = deptname + (materialDesc.isEmpty() ? "" : " (" + materialDesc + ")");
											if(panelID!=null && !panelID.equals(""))
												combinedText = deptname + (panelID.isEmpty() ? "" : " (" + panelID + ")");*/
											String combinedText = "";
											if(materialDesc!=null && !materialDesc.equals(""))
												combinedText = ( materialDesc + " (" + deptname + ")");
											if(panelID!=null && !panelID.equals(""))
												combinedText = ( panelID + " (" + deptname + ")");
											else if(materialDesc==null || materialDesc.equals(""))
												combinedText = deptname;
											float[] wg = {1f};
											PdfPTable gg = new PdfPTable(wg);
											gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											gg.setWidthPercentage(100);
											Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
											PdfPCell sg = new PdfPCell(combinedParagraph);
											sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											sg.setBorder(PdfPCell.NO_BORDER);
											sg.disableBorderSide(Rectangle.BOX);
											gg.addCell(sg);
											PdfPCell eor = new PdfPCell(gg);
											eor.setPadding(0);
											eor.setBorderWidth(0f);
											htable.addCell(eor);

											PdfPCell k1t = new PdfPCell(
													new Paragraph(
															"Test Name",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k1t.disableBorderSide(Rectangle.BOX);
											PdfPCell k2t = new PdfPCell(
													new Paragraph(
															"Results",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k2t.disableBorderSide(Rectangle.BOX);
											PdfPCell k3t = new PdfPCell(
													new Paragraph(
															"Units",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k3t.disableBorderSide(Rectangle.BOX);
											PdfPCell k4t = new PdfPCell(
													new Paragraph(
															"Biological Ref.Intervals",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k4t.disableBorderSide(Rectangle.BOX);
											PdfPCell k11 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k12 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k13 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k14 = new PdfPCell(
													new Paragraph(""));

											k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

											k11.disableBorderSide(Rectangle.BOX);
											k12.disableBorderSide(Rectangle.BOX);
											k13.disableBorderSide(Rectangle.BOX);
											k14.disableBorderSide(Rectangle.BOX);

											table1.addCell(k1t);
											table1.addCell(k2t);
											table1.addCell(k3t);
											table1.addCell(k4t);
											table1.addCell(k11);
											table1.addCell(k12);
											table1.addCell(k13);
											table1.addCell(k14);
										}
										// start sub head
										if (resultVO
												.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
												&& resultVO.getMasterTestTbl() != null) {

											groupSubHead = ldao
													.getGroupSubHeading(
															resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																	.getMaterialServiceSpId(),
															resultVO.getMasterTestTbl()
																	.getTestId());
										}
										if (groupSubHead != null) {
											if (groupSubHead.equals("")
													|| groupSubHeadTemp
															.equalsIgnoreCase(groupSubHead)) {
												groupSubHeadTemp = groupSubHead;
												if (groupSubHead.equals("")) {
													PdfPCell k1tgg = new PdfPCell(
															new Paragraph(
																	groupSubHead,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k1tgg.setColspan(4);
													k1tgg.disableBorderSide(Rectangle.BOX);

													table1.addCell(k1tgg);
												}
											} else {
												groupSubHeadTemp = groupSubHead;
												PdfPCell k1tg = new PdfPCell(
														new Paragraph(
																groupSubHead,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
												k1tg.setColspan(4);
												k1tg.disableBorderSide(Rectangle.BOX);

												table1.addCell(k1tg);
											}
										} else {
											groupSubHead = "";
											groupSubHeadTemp = "";
										}
										// end sub head

										if (resultType
												.equalsIgnoreCase("Value")) {
											Session session2 = HibernateUtil
													.getSessionFactory()
													.openSession();
											try {
												//session2.beginTransaction();
												diag = ldao
														.getParameterValues(
																resultVO.getMasterTestParametersTbl()
																		.getTestParamId(),
																genderDesc,
																resultVO.getPatientDetailsTbl()
																		.getDob(),
																session2,
																resultVO.getEpisodeServiceRenderedTbl()
																		.getGeneratedDate());
												//session2.getTransaction()
														//.commit();
											} catch (Exception e) {
												util.printStackTraceMessage(e);
												log.error(e);
											} finally {
												if (session2.isOpen()) {
													session2.close();
												}
											}
											if (diag != null && diag.size() > 0) {
												float[] widthsDR = { 0.55f,
														0.1f, 0.001f, 0.55f };
												PdfPTable table12 = new PdfPTable(
														widthsDR);
												table12.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell h1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												PdfPCell h2 = null;
												
												String resultUom = "";
												if (resultVO
														.getMasterTestParametersTbl() != null
														&& resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl() != null) {
													resultUom = resultVO
															.getMasterTestParametersTbl()
															.getMasterUomSpTbl()
															.getUomSpDesc();
												}
												PdfPCell h3 = new PdfPCell(
														new Paragraph(
																resultUom,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												// added by sagar2
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}

												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}

												Iterator itd = diag.iterator();
												Double val1 = 0.0d, val2 = 0.0d;
												float[] widthsInner3 = { 1f };
												PdfPTable table3 = new PdfPTable(
														widthsInner3);
												table3.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												table3.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
												boolean fontForManualResult = true;
												while (itd.hasNext()) {
													ParametersValueTbl paramObj = (ParametersValueTbl) itd
															.next();
													/*if (paramObj.getPrefix() != null
															&& !paramObj
																	.getPrefix()
																	.equals("critical")) {*/

														if (paramObj
																.getValue1() != null) {
															val1 = paramObj
																	.getValue1();
														}

														if (paramObj
																.getValue2() != null) {
															val2 = paramObj
																	.getValue2();
														}
														String operator1 = "", operator2 = "", prefix = "", sufix = "";
														if (paramObj
																.getOperator3() != null) {
															operator1 = paramObj
																	.getOperator3();
														}
														if (paramObj
																.getOperator4() != null) {
															operator2 = paramObj
																	.getOperator4();
														}
														if (paramObj
																.getPrefixDesc() != null
																&& !paramObj
																		.getPrefixDesc()
																		.equals("")) {
															prefix = paramObj
																	.getPrefixDesc();
														}
														if (paramObj
																.getSuffix() != null
																&& !paramObj.getSuffix().equals("NULL") && !paramObj
																		.getSuffix()
																		.equals("")) {
															sufix = paramObj
																	.getSuffix();
														}
														PdfPCell i2 = null;
														if (val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ "0.0"
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")){
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ operator1
																					+ val1
																					+ " "
																					+ operator2
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}
														if(i2!=null)
														table3.addCell(i2);
													//}
													fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
												}
												if (resultVO.getManualResult() != null) {
													
													String text = resultVO.getManualResult();
													text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*]", "");
													if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
															&& resultVO.getPrefixType()
																	.equalsIgnoreCase("N")) {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.NORMAL,
																						Color.BLACK)));
													} else {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
													}
													if(fontForManualResult) {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.NORMAL,Color.BLACK)));
													}else {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.BOLD,Color.BLACK)));
													}
												}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"" ,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");

												diag.clear();
											} else {
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										} else if (resultType
												.equalsIgnoreCase("Fixed")) {
											float[] widthsDR = { 0.55f, 0.3f,
													0.10f, 0.35f };
											PdfPTable table13 = new PdfPTable(
													widthsDR);
											table13.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											String testDesc = resultVO
													.getMasterTestTbl()
													.getTestDesc();
											if (resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 0) {
												testDesc = testDesc;
											}
											PdfPCell h1 = new PdfPCell(
													new Paragraph(
															testDesc,
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);
											PdfPCell h2 = new PdfPCell(
													new Paragraph(
															resultVO.getManualResult(),
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											table1.addCell(h1);
											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
											/*if (methodName != null
													&& !methodName
															.equalsIgnoreCase("")) {
												PdfPCell meth1 = new PdfPCell(
														new Paragraph(
																"Method:    "
																		+ methodName,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.ITALIC,
																				Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}*/
											PdfPCell sample = null;
											PdfPCell meth11 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth11 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth11 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth11.setPaddingTop(0f);
											meth11.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth11);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
										} else {
											float[] widthsDR = { 0.55f, 0.3f,
													0.10f, 0.35f };
											PdfPTable table4 = new PdfPTable(
													widthsDR);
											table4.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table4.setWidthPercentage(100);
											String testDesc = resultVO
													.getMasterTestTbl()
													.getTestDesc();
											if (resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 0) {
												testDesc = testDesc;
											}
											PdfPCell n1 = new PdfPCell(
													new Paragraph(
															testDesc,
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											n1.disableBorderSide(Rectangle.BOX);
											PdfPCell n2 = null;
											String manulRes="";String finalManResult="";
											if (resultVO.getManualResult() != null) {
												Document  manualResult = Jsoup.parse(resultVO.getManualResult());
												manulRes = manualResult.text().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;","<").replace("&gt;",">");
												finalManResult= removeHtmlTags(manulRes);
												n2 = new PdfPCell(
														new Paragraph(finalManResult,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											} else {
												n2 = new PdfPCell(
														new Paragraph(
																"",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											}
											if (n2 != null) {
												n2.disableBorderSide(Rectangle.BOX);
											}
											table1.addCell(n1);
											table1.addCell(n2);
											table1.addCell(" ");
											table1.addCell(" ");
											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											/*if (methodName != null
													&& !methodName
															.equalsIgnoreCase("")) {
												PdfPCell meth1 = new PdfPCell(
														new Paragraph(
																"Method:    "
																		+ methodName,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.ITALIC,
																				Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}*/
											PdfPCell sample = null;
											PdfPCell meth11 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth11 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth11 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth11.setPaddingTop(0f);
											meth11.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth11);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
										}
									} else { // Direct Test

										if (index == 1) {
											String deptname = "";
											String materialDesc = null;
											if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
											    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
											}
											if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
											    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
											}
											/*if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getServiceAlias() != null) {
											    materialDesc = resultVO.getEpisodeServiceRenderedTbl().getServiceAlias();
											}*/
											if (materialDesc == null) {
											    materialDesc = "";
											}
											/*String combinedText = deptname + (materialDesc.isEmpty() ? "" : " (" + materialDesc + ")");
											if(panelID!=null && !panelID.equals(""))
												combinedText = deptname + (panelID.isEmpty() ? "" : " (" + panelID + ")");*/
											String combinedText = "";
											if(materialDesc!=null && !materialDesc.equals(""))
												combinedText = ( materialDesc + " (" + deptname + ")");
											if(panelID!=null && !panelID.equals(""))
												combinedText = ( panelID + " (" + deptname + ")");
											else if(materialDesc==null || materialDesc.equals(""))
												combinedText = deptname;
											float[] wg = {1f};
											PdfPTable gg = new PdfPTable(wg);
											gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											gg.setWidthPercentage(100);
											Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
											PdfPCell sg = new PdfPCell(combinedParagraph);
											sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											sg.setBorder(PdfPCell.NO_BORDER);
											sg.disableBorderSide(Rectangle.BOX);
											gg.addCell(sg);
											PdfPCell eor = new PdfPCell(gg);
											eor.setPadding(0);
											eor.setBorderWidth(0f);
											htable.addCell(eor);

											PdfPCell k1t = new PdfPCell(
													new Paragraph(
															"Test Name",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k1t.disableBorderSide(Rectangle.BOX);
											PdfPCell k2t = new PdfPCell(
													new Paragraph(
															"Results",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k2t.disableBorderSide(Rectangle.BOX);
											PdfPCell k3t = new PdfPCell(
													new Paragraph(
															"Units",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k3t.disableBorderSide(Rectangle.BOX);
											PdfPCell k4t = new PdfPCell(
													new Paragraph(
															"Biological Ref.Intervals",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k4t.disableBorderSide(Rectangle.BOX);
											PdfPCell k11 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k12 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k13 = new PdfPCell(
													new Paragraph(""));
											PdfPCell k14 = new PdfPCell(
													new Paragraph(""));

											k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

											k11.disableBorderSide(Rectangle.BOX);
											k12.disableBorderSide(Rectangle.BOX);
											k13.disableBorderSide(Rectangle.BOX);
											k14.disableBorderSide(Rectangle.BOX);

											table1.addCell(k1t);
											table1.addCell(k2t);
											table1.addCell(k3t);
											table1.addCell(k4t);
											table1.addCell(k11);
											table1.addCell(k12);
											table1.addCell(k13);
											table1.addCell(k14);
										}
										if (resultType
												.equalsIgnoreCase("Value")) {
											Session session2 = HibernateUtil
													.getSessionFactory()
													.openSession();
											try {
												//session2.beginTransaction();
												diag = ldao
														.getParameterValues(
																resultVO.getMasterTestParametersTbl()
																		.getTestParamId(),
																genderDesc,
																resultVO.getPatientDetailsTbl()
																		.getDob(),
																session2,
																resultVO.getEpisodeServiceRenderedTbl()
																		.getGeneratedDate());
												//session2.getTransaction()
														//.commit();
											} catch (Exception e) {
												util.printStackTraceMessage(e);
												log.error(e);
											} finally {
												if (session2.isOpen()) {
													session2.close();
												}
											}

											if (diag != null && diag.size() > 0) {
												float[] widthsDR = { 0.55f,
														0.1f, 0.001f, 0.55f };
												PdfPTable table12 = new PdfPTable(
														widthsDR);
												table12.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												table12.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
												float[] widthsDRgg = { 1f };
												PdfPTable table4g = new PdfPTable(
														widthsDRgg);
												table4g.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);

												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell h1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												PdfPCell h2 = null;
												
												String resultUom = "";
												if (resultVO
														.getMasterTestParametersTbl() != null
														&& resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl() != null) {
													resultUom = resultVO
															.getMasterTestParametersTbl()
															.getMasterUomSpTbl()
															.getUomSpDesc();
												}
												PdfPCell h3 = new PdfPCell(
														new Paragraph(
																resultUom,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												Iterator itd = diag.iterator();
												Double val1 = 0.0d, val2 = 0.0d;
												float[] widthsInner3 = { 1f };
												PdfPTable table3 = new PdfPTable(
														widthsInner3);
												table3.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												boolean fontForManualResult = true;
												while (itd.hasNext()) {
													ParametersValueTbl paramObj = (ParametersValueTbl) itd
															.next();
													/*if (paramObj.getPrefix() != null
															&& !paramObj
																	.getPrefix()
																	.equals("critical")) {*/

														if (paramObj
																.getValue1() != null) {
															val1 = paramObj
																	.getValue1();
														}
														if (paramObj
																.getValue2() != null) {
															val2 = paramObj
																	.getValue2();
														}

														String operator1 = "", operator2 = "", prefix = "", sufix = "";
														if (paramObj
																.getOperator3() != null) {
															operator1 = paramObj
																	.getOperator3();
														}
														if (paramObj
																.getOperator4() != null) {
															operator2 = paramObj
																	.getOperator4();
														}
														if (paramObj
																.getPrefixDesc() != null
																&& !paramObj
																		.getPrefixDesc()
																		.equals("")) {
															prefix = paramObj
																	.getPrefixDesc();
														}
														if (paramObj
																.getSuffix() != null
																&& !paramObj.getSuffix().equals("NULL") && !paramObj
																		.getSuffix()
																		.equals("")) {
															sufix = paramObj
																	.getSuffix();
														}
														PdfPCell i2 = null;
														if (val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ "0.0"
																					+ " - "
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																&& !val2.equals("")) {
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ val1,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																&& !val2.equals("")){
															i2 = new PdfPCell(
																	new Paragraph(
																			prefix
																					+ operator1
																					+ val1
																					+ " "
																					+ operator2
																					+ val2
																					+ sufix,
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));

															i2.disableBorderSide(Rectangle.BOX);
														}
														if(i2!=null)
														table3.addCell(i2);
													//}
													fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
												}
												if (resultVO.getManualResult() != null) {
													String text = resultVO.getManualResult();
													text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
													if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
															&& resultVO.getPrefixType()
																	.equalsIgnoreCase("N")) {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.NORMAL,
																						Color.BLACK)));
													} else {
														h2 = new PdfPCell(
																new Paragraph(
																		resultVO.getManualResult(),
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
													}
													if(fontForManualResult) {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.NORMAL,Color.BLACK)));
													}else {
														h2 = new PdfPCell(
															new Paragraph(resultVO.getManualResult(),
																FontFactory.getFont("Calibri",10,
																	Font.BOLD,Color.BLACK)));
													}
														
												}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);

												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");
												diag.clear();
											} else {
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										} else if (resultType
												.equalsIgnoreCase("Fixed")) {

											float[] widthsDR = { 0.7f, 0.1f,
													0.07f, 0.35f };
											PdfPTable table13 = new PdfPTable(
													widthsDR);
											table13.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											float[] widthsDRgg = { 1f };
											PdfPTable table4g = new PdfPTable(
													widthsDRgg);
											table4g.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table4g.setWidthPercentage(100);
											String testDesc = resultVO
													.getMasterTestTbl()
													.getTestDesc();
											if (resultVO
													.getMasterTestParametersTbl()
													.getNablValue() == 0) {
												testDesc = testDesc;
											}
											PdfPCell h1 = new PdfPCell(
													new Paragraph(
															testDesc,
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.NORMAL,
																			Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);
											table1.addCell(h1);
											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											Paragraph h2 = new Paragraph(
													resultVO.getManualResult(),
													FontFactory.getFont(
															"Calibri", 10,
															Font.NORMAL,
															Color.BLACK));

											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
											/*if (methodName != null
													&& !methodName
															.equalsIgnoreCase("")) {
												PdfPCell meth1 = new PdfPCell(
														new Paragraph(
																"Method:    "
																		+ methodName,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.ITALIC,
																				Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}*/
											PdfPCell sample = null;
											PdfPCell meth11 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth11 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth11 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth11.setPaddingTop(0f);
											meth11.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth11);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
											} else {

											float[] widthsDR = { 0.7f, 0.1f,
													0.07f, 0.35f };
											PdfPTable table4 = new PdfPTable(
													widthsDR);
											table4.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table4.setWidthPercentage(100);
											float[] widthsDRgg = { 1f };
											PdfPTable table4g = new PdfPTable(
													widthsDRgg);
											table4g.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											table4g.setWidthPercentage(100);
											String testDesc = resultVO .getMasterTestTbl().getTestDesc();
											
											PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
											n1.disableBorderSide(Rectangle.BOX);
											table1.addCell(n1);
											String methodName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc() != null) {
												methodName = resultVO
														.getMasterTestTbl()
														.getMasterMethodologySpTbl()
														.getMethodologySpDesc();
											}
											String sampleName = "";
											if (resultVO.getMasterTestTbl() != null
													&& resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl() != null) {
												sampleName = resultVO
														.getMasterTestTbl()
														.getMasterSampleTypeTbl()
														.getSampleTypeDesc();
											}
											PdfPCell n2 = null;
											if (resultVO.getManualResult() != null) {
												Document  manualResult = Jsoup.parse(resultVO.getManualResult());
												n2 = new PdfPCell(
														new Paragraph(
																manualResult.text()
																		.replace(
																				"&nbsp;",
																				"")
																		.replaceAll(
																				"<br>",
																				"\n")
																		.replace(
																				"&lt;",
																				"<")
																		.replace(
																				"&gt;",
																				">"),
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											} else {
												n2 = new PdfPCell(
														new Paragraph(
																"",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
											}
											n2.disableBorderSide(Rectangle.BOX);
											table1.addCell(n2);
											table1.addCell(" ");
											table1.addCell(" ");
											/*if (methodName != null
													&& !methodName
															.equalsIgnoreCase("")) {
												PdfPCell meth1 = new PdfPCell(
														new Paragraph(
																"Method:    "
																		+ methodName,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.ITALIC,
																				Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}*/
											PdfPCell sample = null;
											PdfPCell meth11 = null;
											if (sampleName != null
													&& !sampleName.equalsIgnoreCase("")) {
												sample = new PdfPCell(new Paragraph(
														"",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												sample = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											if (methodName != null
													&& !methodName.equalsIgnoreCase("")) {
												meth11 = new PdfPCell(new Paragraph(
														"Method: " + methodName,
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											} else {
												meth11 = new PdfPCell(new Paragraph("",
														FontFactory.getFont("Calibri",
																10, Font.ITALIC,
																Color.BLACK)));
											}
											sample.setPaddingTop(0f);
											sample.disableBorderSide(Rectangle.BOX);
											meth11.setPaddingTop(0f);
											meth11.disableBorderSide(Rectangle.BOX);
											table1.addCell(meth11);
											table1.addCell(sample);
											table1.addCell(" ");
											table1.addCell(" ");
										}
									}
									
									index++;
								}// For
								PdfPCell p12 = new PdfPCell(table1);
								p12.setPadding(5);
								p12.setBorderWidth(0f);
								htable.addCell(p12);
								htable.setHeaderRows(2);

								float[] width = { 0.3f, 0.8f, 0.3f };
								PdfPTable table4 = new PdfPTable(width);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								PdfPCell tt = new PdfPCell(new Paragraph(""));
								tt.setColspan(3);
								tt.disableBorderSide(Rectangle.TOP);
								tt.disableBorderSide(Rectangle.LEFT);
								tt.disableBorderSide(Rectangle.RIGHT);
								tt.disableBorderSide(Rectangle.BOTTOM);
								table4.addCell(tt);
								if (machineName != null
										&& !machineName.equals("")) {
									PdfPCell j1g = new PdfPCell(new Paragraph(
											"This Test is Performed on "
													+ machineName,
											FontFactory.getFont("Calibri", 9,
													Font.BOLD, Color.BLACK)));
									j1g.setColspan(3);
									j1g.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1g);
								}
								if (finalRemarks != null && !finalRemarks.trim().equals("")) {
								    float[] widths = {0.22f, 0.78f};
								    PdfPTable interpretationTable = new PdfPTable(widths);
								    interpretationTable.setWidthPercentage(100f);
								    Paragraph label = new Paragraph("Interpretation",
								            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
								    PdfPCell labelCell = new PdfPCell(label);
								    labelCell.setBorder(Rectangle.BOX);
								    labelCell.setPadding(6f);
								    Paragraph value = new Paragraph(finalRemarks,
								            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
								    PdfPCell valueCell = new PdfPCell(value);
								    valueCell.setBorder(Rectangle.BOX);
								    valueCell.setPadding(6f);
								    interpretationTable.addCell(labelCell);
								    interpretationTable.addCell(valueCell);
								    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
								    wrapperCell.setBorder(PdfPCell.NO_BORDER);
								    wrapperCell.setColspan(3);
								    table4.addCell(wrapperCell);
								}else{
									  float[] widths = {0.22f, 0.78f};
									    PdfPTable interpretationTable = new PdfPTable(widths);
									    interpretationTable.setWidthPercentage(100f);
									    Paragraph label = new Paragraph("Interpretation",
									            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
									    PdfPCell labelCell = new PdfPCell(label);
									    labelCell.setBorder(Rectangle.BOX);
									    labelCell.setPadding(6f);
									    Paragraph value = new Paragraph(interpretation,
									            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
									    PdfPCell valueCell = new PdfPCell(value);
									    valueCell.setBorder(Rectangle.BOX);
									    valueCell.setPadding(6f);
									    interpretationTable.addCell(labelCell);
									    interpretationTable.addCell(valueCell);
									    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
									    wrapperCell.setBorder(PdfPCell.NO_BORDER);
									    wrapperCell.setColspan(3);
									    table4.addCell(wrapperCell);
								}if (finalComments != null && !finalComments.trim().equals("")) {
								    Paragraph label = new Paragraph("Comments :", 
									        FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
									    Paragraph value = new Paragraph(finalComments,
									        FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
									    value.setIndentationLeft(55f); 
									    PdfPCell labelCell = new PdfPCell(label);
									    labelCell.setBorder(PdfPCell.NO_BORDER);
									    labelCell.setVerticalAlignment(Element.ALIGN_TOP);
									    labelCell.setPadding(6f);
									    PdfPCell valueCell = new PdfPCell(value);
									    valueCell.setBorder(PdfPCell.NO_BORDER);
									    valueCell.setPadding(6f);
									    PdfPTable commentsTable = new PdfPTable(new float[] {0.22f, 0.78f});
									    commentsTable.setWidthPercentage(100f);
									    commentsTable.addCell(labelCell);
									    commentsTable.addCell(valueCell);
									    PdfPCell wrapperCell = new PdfPCell(commentsTable);
									    wrapperCell.setBorder(PdfPCell.NO_BORDER);
									    wrapperCell.setColspan(3);
									    table4.addCell(wrapperCell);
									}
								// test
								PdfPCell p12L = new PdfPCell(table4);
								p12L.disableBorderSide(Rectangle.LEFT);
								p12L.disableBorderSide(Rectangle.RIGHT);
								p12L.disableBorderSide(Rectangle.BOTTOM);
								p12L.disableBorderSide(Rectangle.TOP);
								p12L.setLeading(0f, 0f);
								htable.addCell(p12L);

								// end of report department wise should come
								// that's way written here
								float[] wg = { 1f };
								PdfPTable gg = new PdfPTable(wg);
								gg.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(
										new Paragraph(
												"-----------: End of Report :------------",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								gg.addCell(sg);
								PdfPCell eor = new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								// test

								float[] widthsDR1 = { 0.9f, 0.1f };
								PdfPTable table41 = new PdfPTable(widthsDR1);
								table41.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table41.setWidthPercentage(100);
								float[] widthsDR2 = { 0.5f, 0.5f };
								PdfPTable table411 = new PdfPTable(widthsDR2);
								table411.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table411.setWidthPercentage(40);
								
								// NOTES
								PdfPCell NOTE1 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE1.setColspan(2);
								NOTE1.setBorder(PdfPCell.NO_BORDER);
								NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE1);
								PdfPCell NOTE3 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE3.setColspan(2);
								NOTE3.setBorder(PdfPCell.NO_BORDER);
								NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE3);
								PdfPCell NOTE2 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE2.setColspan(2);
								NOTE2.setBorder(PdfPCell.NO_BORDER);
								NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE2);
								PdfPCell NOTE4 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 9,
												Font.NORMAL, Color.BLACK)));
								NOTE4.setColspan(2);
								NOTE4.setBorder(PdfPCell.NO_BORDER);
								NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE4);
								PdfPCell NOTE5 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE5.setColspan(2);
								NOTE5.setBorder(PdfPCell.NO_BORDER);
								NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE5);
								PdfPCell NOTE6 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE6.setColspan(2);
								NOTE6.setBorder(PdfPCell.NO_BORDER);
								NOTE6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE6);
								PdfPCell NOTE7 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE7.setColspan(2);
								NOTE7.setBorder(PdfPCell.NO_BORDER);
								NOTE7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE7);
								PdfPCell NOTE8 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 9,
												Font.NORMAL, Color.BLACK)));
								NOTE8.setColspan(2);
								NOTE8.setBorder(PdfPCell.NO_BORDER);
								NOTE8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE8);
								PdfPCell NOTE9 = new PdfPCell(
										new Paragraph(
												"Note: Clinically correlate.Kindly discuss if necessary",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE9.setColspan(2);
								NOTE9.setBorder(PdfPCell.NO_BORDER);
								NOTE9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE9);
								PdfPCell NOTE10 = new PdfPCell(new Paragraph(
										"Typed By:" + recordedBy
												+ ";     Checked By:"
												+ checkedBy,
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE10.setColspan(2);
								NOTE10.setBorder(PdfPCell.NO_BORDER);
								NOTE10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE10);
								PdfPCell NOTE11 = new PdfPCell(
										new Paragraph(
												"This report relates to the material submitted in the Lab",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE11.setColspan(2);
								NOTE11.setBorder(PdfPCell.NO_BORDER);
								NOTE11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE11);
								PdfPCell NOTE12 = new PdfPCell(
										new Paragraph(
												"TEST MARKED WITH * ARE OUTSIDE THE ACCREDITED SCOPE OF THE LABORATORY",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								NOTE12.setColspan(2);
								NOTE12.setBorder(PdfPCell.NO_BORDER);
								NOTE12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell("");
								PdfPCell n1GN1 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n1GN1.setBorder(PdfPCell.NO_BORDER);
								n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(n1GN1);
								PdfPCell n21g = new PdfPCell(new Paragraph(
										"Dated : " + authorizedDate,
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n21g.setBorder(PdfPCell.NO_BORDER);
								n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table41.addCell(" ");
								
								if (secLvlAuthSig != null
										&& secLvlAuthSig.length > 0) {
									Image qrimg = Image
											.getInstance(secLvlAuthSig);
									qrimg.scaleToFit(80, 70);
									qrimg.setAlignment(Image.ALIGN_LEFT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(85f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else {
									table41.addCell("");
								}
								final Properties imgProperty = new Properties();
								final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
								try {
									imgProperty.load(inStream);
				                }
				                catch (IOException e) {
				                    e.printStackTrace();
				                }
								final String imgPath = imgProperty.getProperty("imagePath3");
								final String patPath = imgPath;
				                File f = new File(patPath);
				                String imagepath = patPath+ "/EmpSignature_"+empCode+ ".png";
				                File f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpg";
				                f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpeg";
								if (hodSignature != null
										&& hodSignature.length > 0) {

									Image qrimg = Image
											.getInstance(hodSignature);
									qrimg.scaleToFit(90, 70);
									qrimg.setAlignment(Image.ALIGN_RIGHT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(50f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else if(f1.exists()){
									Image qrimgH = Image.getInstance(imagepath);
									qrimgH.scaleToFit(90, 70);
									qrimgH.setAlignment(Image.ALIGN_CENTER);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(50f);
									n11HHImg.setPaddingBottom(30);
									n11HHImg.addElement(qrimgH);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									table411.addCell(" ");
									table411.addCell(n11HHImg);
								}else {
									table41.addCell("");
								}
								/*PdfPCell n1GN14 = new PdfPCell(new Paragraph(
										"\n"));
								n1GN14.setBorder(PdfPCell.NO_BORDER);
								n1GN14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table41.addCell(n1GN14);*/

								PdfPCell n1GN11 = null;
								PdfPCell n1GN12 = new PdfPCell();
								PdfPCell n1GN13 = new PdfPCell();
								if (secLvlAuthBy != null
										&& !secLvlAuthBy.equals("")) {
									n1GN11 = new PdfPCell(new Paragraph(
											secLvlAuthBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
								} else {
									n1GN11 = new PdfPCell(new Paragraph(
											authorizedBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
									n1GN13 = new PdfPCell(new Paragraph("\n"));
									n1GN12 = new PdfPCell(new Paragraph(
											drQualification,
											FontFactory.getFont("Calibri", 13,
													Font.BOLD, Color.BLACK)));
								}
								if(f1.exists())
								n1GN11.setPaddingTop(30);
								n1GN11.setBorder(PdfPCell.NO_BORDER);
								n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(" ");
								table411.addCell(n1GN11);
								/*n1GN13.setBorder(PdfPCell.NO_BORDER);
								n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n1GN13);*/
								if(drQualification!=null && !drQualification.equals("")) {
									table411.addCell(" ");
								n1GN12.setBorder(PdfPCell.NO_BORDER);
								n1GN12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n1GN12);
								}
								if(secLvlAuthDesig!=null && !secLvlAuthDesig.equals("")) {
									table411.addCell(" ");
								PdfPCell n111gn = new PdfPCell(new Paragraph(
										secLvlAuthDesig, FontFactory.getFont(
												"Calibri", 12, Font.BOLD,
												Color.BLACK)));
								n111gn.setBorder(PdfPCell.NO_BORDER);
								n111gn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table411.addCell(n111gn);
								}
								if(authDesig!=null && !authDesig.equals("")) {
									table411.addCell(" ");
								PdfPCell n111gn1 = new PdfPCell(new Paragraph(
										authDesig, FontFactory.getFont(
												"Calibri", 12, Font.BOLD,
												Color.BLACK)));
								n111gn1.setBorder(PdfPCell.NO_BORDER);
								n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n111gn1);
								}
								PdfPCell slrgn = new PdfPCell(new Paragraph(
										secAuthRegNum, FontFactory.getFont(
												"Calibri", 8, Font.NORMAL,
												Color.BLACK)));
								slrgn.setBorder(PdfPCell.NO_BORDER);
								slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(slrgn);
								PdfPCell slrgn1 = new PdfPCell(new Paragraph(
										regNum, FontFactory.getFont("Calibri",
												8, Font.NORMAL, Color.BLACK)));
								slrgn1.setBorder(PdfPCell.NO_BORDER);
								slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table41.addCell(slrgn1);

								// test 2
								PdfPCell p12LH = new PdfPCell(table41);
								p12LH.disableBorderSide(Rectangle.LEFT);
								p12LH.disableBorderSide(Rectangle.RIGHT);
								p12LH.disableBorderSide(Rectangle.BOTTOM);
								p12LH.disableBorderSide(Rectangle.TOP);
								p12LH.setLeading(0f, 0f);
								htable.addCell(p12LH);
								PdfPCell p12LH1 = new PdfPCell(table411);
								p12LH1.disableBorderSide(Rectangle.LEFT);
								p12LH1.disableBorderSide(Rectangle.RIGHT);
								p12LH1.disableBorderSide(Rectangle.BOTTOM);
								p12LH1.disableBorderSide(Rectangle.TOP);
								p12LH1.setLeading(0f, 0f);
								htable.addCell(p12LH1);

								if (!ammendum.equals("")) {
									float[] wg1 = { 1f };
									PdfPTable gg1 = new PdfPTable(wg1);
									gg1.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									gg1.setWidthPercentage(100);
									PdfPCell sgh = new PdfPCell(new Paragraph(
											"AMMENDUM", FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
									sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									sgh.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sgh);

									PdfPCell sg1 = new PdfPCell(new Paragraph(
											ammendum, FontFactory.getFont(
													"Calibri", 9, Font.NORMAL,
													Color.BLACK)));
									sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									sg1.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sg1);

									if (ammendBySig != null
											&& ammendBySig.length > 0) {
										Image qrimg = Image
												.getInstance(ammendBySig);
										qrimg.scaleToFit(80, 70);
										qrimg.setAlignment(Image.ALIGN_RIGHT);
										PdfPCell n11HHImg = new PdfPCell();
										n11HHImg.setBorder(PdfPCell.NO_BORDER);
										n11HHImg.setFixedHeight(85f);
										n11HHImg.addElement(qrimg);
										n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n11HHImg);
									} else {
										gg1.addCell("");
									}
									PdfPCell n21 = new PdfPCell(new Paragraph(
											ammendDate, FontFactory.getFont(
													"Calibri", 8, Font.NORMAL,
													Color.BLACK)));
									n21.setBorder(PdfPCell.NO_BORDER);
									n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n21);
									PdfPCell n1G = new PdfPCell(new Paragraph(
											ammendumBy, FontFactory.getFont(
													"Calibri", 12, Font.BOLD,
													Color.BLACK)));
									n1G.setBorder(PdfPCell.NO_BORDER);
									n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n1G);
									PdfPCell n111g = new PdfPCell(
											new Paragraph(ammendByDesig,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
									n111g.setBorder(PdfPCell.NO_BORDER);
									n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n111g);
									PdfPCell slrg = new PdfPCell(new Paragraph(
											ammendByRegNum,
											FontFactory.getFont("Calibri", 8,
													Font.NORMAL, Color.BLACK)));
									slrg.setBorder(PdfPCell.NO_BORDER);
									slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(slrg);

									PdfPCell eor1 = new PdfPCell(gg1);
									eor1.setPadding(0);
									eor1.setBorderWidth(0f);
									htable.addCell(eor1);
								}

								list.clear();
							}// if list

							document.add(htable);
							// end of dept For normal tests
						} else { // Microbiology only

							float[] hwidths = { 1f };
							PdfPTable htable = new PdfPTable(hwidths);
							htable.getDefaultCell().setBorderWidth(0f);
							htable.setWidthPercentage(100);
							//String deptID = deptList.get(i).toString();

							list = ldao.getServiceListByDept(patientId,
									episodeId, orderId, barcodeId, serRenId,
									deptID);
							if (list != null && list.size() > 0) {

								//if (i > 0) {
									document.newPage();
								//}
								String microCheck = "";
								int gs = 0;
								int index = 1;
								int jTest = 1;
								String panelID = "";
								String groupID = "";
								String authorizedBy = "";
								String empCode = "";
								String checkedBy = "";
								String recordedBy = "";
								String reprintedBy = "";
								String authorizedDate = "";
								String reprintedDate = "";
								String hodName = "";
								String finalComments = "";
								String machineName = "";
								byte[] hodSignature = null;
								byte[] checkedBySignature = null;
								// newly added
								String checkEmpID = "";
								String checkDesig = "";
								String authQfn = "";
								String authDesig = "";
								String groupMethodName = "";
								String regNum = "";
								String secAuthRegNum = "";
								byte[] secLvlAuthSig = null;
								String secLvlAuthBy = "";
								String secLvlAuthDesig = "";
								String secLvlAuthDate = "";
								String ammendum = "";
								String ammendumBy = "";
								String ammendByDesig = "";
								String ammendByRegNum = "";
								byte[] ammendBySig = null;
								String ammendDate = "";
								String finalRemarks = "";
								String interpretation = "";
								float[] widthgs = { 0.35f, 0.25f, 0.15f, 0.25f };
								PdfPTable table1 = new PdfPTable(widthgs);
								table1.getDefaultCell().setBorder(
										Rectangle.NO_BORDER);
								table1.setWidthPercentage(100);

								float[] widthgsMI = { 0.3f, 0.3f, 0.3f };
								PdfPTable table1MI = new PdfPTable(widthgsMI);
								table1MI.getDefaultCell().setBorder(
										Rectangle.BOX);
								table1MI.setWidthPercentage(100);

								float[] widthHead = { 0.55f, 0.3f, 0.25f, 0.25f };
								PdfPTable table1Head = new PdfPTable(widthHead);
								table1Head.getDefaultCell().setBorder(
										Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);

								String groupSubHead = "";
								String groupSubHeadTemp = "";
								
								int img2=0;
								for (LabResultMcTbl resultVO : list) {
									if (gs > 0) {
										document.newPage();
									}
									gs++;
									img2=img2+1;
									ArrayList<ParametersValueTbl> diag = null;
									String pId = "";
									String eId = "";
									String pTitle = "";
									String dTitle = "";
									String fName = "";
									String mName = "";
									String lName = "";
									String patName = "";
									String testResult = "";
									String age = "";
									String genderDesc = "";
									//String genderSingleL = "";
									String resultType = "";
									String specimanNo = "";
									String specimanType = "";
									String specimanTypeFianl = "";
									String nationality = "";
									String consDr = "";
									String location = "";
									String bedName = "";
									String categoryNo = "";
									String clinicalComments = "";
									String orderedDate = "";
									String collectedDate = "";
									String receivedDate = "";
									String registeredDate = "";
									Integer servicRenId = null;
									String orderID = null;
									String reportedDate = null;
									String category = "";
									String RefDoctor = "";

									microCheck = "";
									if (resultVO != null
											&& resultVO.getMicrocheck() != null
											&& (byte) resultVO.getMicrocheck() == 1) {
										microCheck = "Micro";
									}

									if (index == 1) {
										if (resultVO.getPatientDetailsTbl() != null) {
											pId = resultVO
													.getPatientDetailsTbl()
													.getPatientId();
											if (resultVO.getPatientDetailsTbl()
													.getMasterTitleTbl() != null
													&& resultVO
															.getPatientDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												pTitle = resultVO
														.getPatientDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
											}
											if (resultVO.getPatientDetailsTbl()
													.getFirstName() != null) {
												fName = resultVO
														.getPatientDetailsTbl()
														.getFirstName();
												fName = Character
														.toUpperCase(fName
																.charAt(0))
														+ fName.substring(1);
											}
											if (resultVO.getPatientDetailsTbl()
													.getMiddleName() != null) {
												mName = resultVO
														.getPatientDetailsTbl()
														.getMiddleName();
											}
											if (resultVO.getPatientDetailsTbl()
													.getLastName() != null) {
												lName = resultVO
														.getPatientDetailsTbl()
														.getLastName();
											}
											patName = pTitle + " " + fName
													+ " " + lName;
											if(mName!=null && !mName.equals(""))
												patName = pTitle + " " + fName + " " + mName + " " + lName;
											if (resultVO.getPatientDetailsTbl()
													.getDob() != null) {
												String agefull = util
														.convertDatetoAgeWithSingleLetter(sdfGlobal
																.format(resultVO
																		.getPatientDetailsTbl()
																		.getDob()));
												if (agefull != null
														&& !agefull.equals("")
														&& agefull
																.contains("Y")) {
													String[] splited = agefull
															.split("Y");
													if (splited.length > 0
															&& splited[0]
																	.trim() != null
															&& !splited[0]
																	.trim()
																	.equals("")) {
														age = splited[0] + "Y";
													}
												} else {
													age = agefull;
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterGenderTbl() != null) {
												genderDesc = resultVO
														.getPatientDetailsTbl()
														.getMasterGenderTbl()
														.getGenderDesc();
												if (genderDesc
														.equalsIgnoreCase("Male")) {
													genderSingleL = "Male";
												} else {
													genderSingleL = "Female";
												}
											}
											if (resultVO.getPatientDetailsTbl()
													.getMasterNationalityTbl() != null) {
												nationality = resultVO
														.getPatientDetailsTbl()
														.getMasterNationalityTbl()
														.getNationalityDesc();
											}

										}
										if (resultVO.getMachineName() != null) {
											machineName = resultVO
													.getMachineName();
										}
										if (resultVO.getGeneratedBy() != null) {
											checkedBy = resultVO
													.getGeneratedBy();
										}
										if (resultVO.getRecordedBy() != null) {
											recordedBy = resultVO
													.getRecordedBy();
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											//authorizedBy = "Dr. "
											authorizedBy =  resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												authorizedBy = authorizedBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
											empCode = resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getEmpCode();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											//secLvlAuthBy = "Dr. "
											secLvlAuthBy =  resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserSecondAuthBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												secLvlAuthBy = secLvlAuthBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserSecondAuthBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO.getFinalComments() != null) {
											finalComments = resultVO
													.getFinalComments();
										}
										if (resultVO.getFinalRemarks() != null) {
											finalRemarks = resultVO
													.getFinalRemarks();
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
										}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
											interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
										}
										if (resultVO.getGeneratedDate() != null) {
											authorizedDate = sdfH
													.format(resultVO
															.getGeneratedTime());
										}
										if (resultVO.getSecondAuthTime() != null) {
											secLvlAuthDate = sdfH
													.format(resultVO
															.getSecondAuthTime());
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											secLvlAuthSig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											secLvlAuthDesig = resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}

										if (resultVO.getAmmendumResult() != null
												&& !resultVO
														.getAmmendumResult()
														.equals("")) {
											ammendum = resultVO
													.getAmmendumResult();
										}
										if (resultVO.getAmmendumTime() != null) {
											ammendDate = sdfH.format(resultVO
													.getAmmendumTime());
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName() != null
												&& !resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getFirstName()
														.equals("")) {
											ammendumBy =  resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getFirstName();
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getMiddleName();
											}
											if (resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName() != null
													&& !resultVO
															.getUserProfilesTblByUserAmmendumBy()
															.getEmpDetailsTbl()
															.getLastName()
															.equals("")) {
												ammendumBy = ammendumBy
														+ " "
														+ resultVO
																.getUserProfilesTblByUserAmmendumBy()
																.getEmpDetailsTbl()
																.getLastName();
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
											ammendByDesig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDesigation();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
											ammendByRegNum = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getEmpRegNum().toString();
										}
										if (resultVO
												.getUserProfilesTblByUserAmmendumBy() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAmmendumBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
											ammendBySig = resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getDigitalSignature();
										}

										if (resultVO.getPrintCount() != null
												&& resultVO.getPrintCount() > 0
												) {
											printCount = resultVO
													.getPrintCount() + 1;
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserSecondAuthBy() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl() != null
												&& resultVO
														.getUserProfilesTblByUserSecondAuthBy()
														.getEmpDetailsTbl()
														.getEmpRegNum() != null) {
										}
										if (resultVO
												.getUserProfilesTblByUserGeneratedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getDigitalSignature() != null) {
													checkedBySignature = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													checkedBy = Character
															.toUpperCase(checkedBy
																	.charAt(0))
															+ checkedBy
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													checkedBy = checkedBy
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserGeneratedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													checkedBy = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + checkedBy;
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getEmpCode() != null) {
													checkEmpID = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getEmpCode();
												}
												if (resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserGeneratedBy()
																.getEmpDetailsTbl()
																.getDesigation() != null) {
													checkDesig = resultVO
															.getUserProfilesTblByUserGeneratedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
											}
										}
										if (resultVO
												.getUserProfilesTblByUserAuthorizedBy() != null) {
											if (resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null) {
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl() != null
														&& resultVO
																.getUserProfilesTblByUserAuthorizedBy()
																.getEmpDetailsTbl()
																.getDigitalSignature() != null) {
													hodSignature = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDigitalSignature();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getFirstName() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getFirstName();
													hodName = Character
															.toUpperCase(hodName
																	.charAt(0))
															+ hodName
																	.substring(1);
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName() != null) {
													hodName = hodName
															+ " "
															+ resultVO
																	.getUserProfilesTblByUserAuthorizedBy()
																	.getEmpDetailsTbl()
																	.getLastName();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getMasterTitleTbl() != null) {
													hodName = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc()
															+ " " + hodName;
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getDesigation() != null) {
													authDesig = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getDesigation();
												}
												if (resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getQualification() != null) {
													authQfn = resultVO
															.getUserProfilesTblByUserAuthorizedBy()
															.getEmpDetailsTbl()
															.getQualification();
												}
											}
										}
										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											servicRenId = resultVO
													.getEpisodeServiceRenderedTbl()
													.getServiceRenderedId();
										}
										if (resultVO
												.getEpisodeServiceRenderedTbl() != null) {
											orderID = resultVO
													.getEpisodeServiceRenderedTbl()
													.getOrderId();
										}
										//if (i == 0) {
											ldao.updatePrintCount(printCount,
													servicRenId, issuedTo);
										//}

										if (resultVO.getMasterTestTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl() != null
												&& resultVO
														.getMasterTestTbl()
														.getMsMatServiceHeaderSpTbl()
														.getMasterSpecimenSpTbl() != null) {
											specimanType = resultVO
													.getMasterTestTbl()
													.getMsMatServiceHeaderSpTbl()
													.getMasterSpecimenSpTbl()
													.getSpecimenSpDesc();
											if (!specimanTypeFianl
													.contains(specimanType)) {
												if (specimanTypeFianl
														.equals("")) {
													specimanTypeFianl = specimanType;
												} else {
													specimanTypeFianl = specimanTypeFianl
															+ ","
															+ specimanType;
												}
											}
										}
										if (resultVO.getEpisodeDetailsTbl() != null) {
											eId = resultVO
													.getEpisodeDetailsTbl()
													.getEpisodeId();
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null) {
												consDr = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getFirstName()
														+ " "
														+ resultVO
																.getEpisodeDetailsTbl()
																.getEmpDetailsTbl()
																.getLastName();
											}
											if (resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl() != null
													&& resultVO
															.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getMasterTitleTbl()
															.getTitleDesc() != null) {
												dTitle = resultVO
														.getEpisodeDetailsTbl()
														.getEmpDetailsTbl()
														.getMasterTitleTbl()
														.getTitleDesc();
												if (consDr != null
														&& !consDr.equals("")) {
													consDr = dTitle + " "
															+ consDr;
												}
											}

											if (resultVO
													.getEpisodeServiceRenderedTbl() != null
													&& resultVO
															.getEpisodeServiceRenderedTbl()
															.getGeneratedTime() != null) {
												orderedDate = sdfH
														.format(resultVO
																.getEpisodeServiceRenderedTbl()
																.getGeneratedTime());
											}
										}
										// added by sagar
										if (resultVO.getEpisodeDetailsTbl() != null
												&& resultVO
														.getEpisodeDetailsTbl() != null) {
											RefDoctor = resultVO
													.getEpisodeDetailsTbl()
													.getRefDoctor();
										}
										if (resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl() != null) {
											RefDoctor = resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl().getFirstName()
													+ " "
													+ resultVO.getEpisodeDetailsTbl()
															.getEmpDetailsTbl()
															.getLastName();
										}
										if (!pId.equals("") && !eId.equals("")) {
											BookBedTbl bed = (BookBedTbl) util
													.getObjectWithTwoConditions(
															"BookBedTbl",
															"patientDetailsTbl.patientId",
															pId,
															"episodeDetailsTbl.episodeId",
															eId);
											if (bed != null) {
												if (bed.getMasterBedTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl() != null
														&& bed.getMasterBedTbl()
																.getNursingCategoryTbl()
																.getMasterFloorTbl() != null) {
													location = bed
															.getMasterBedTbl()
															.getNursingCategoryTbl()
															.getMasterFloorTbl()
															.getFloorDesc();
													bedName = bed
															.getMasterBedTbl()
															.getBedName();
												}
											}
											category = util
													.getPatientPayerType(pId,
															eId);
										}
										if (resultVO.getLabSampleMcTbl() != null) {
											collectedDate = sdfH1
													.format(resultVO
															.getLabSampleMcTbl()
															.getTimeOfCollection());
										}
										if (resultVO.getLabSampleMcTbl() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null
												&& resultVO.getLabSampleMcTbl()
														.getDateOfAck() != null) {
											receivedDate = sdfH1.format(resultVO
													.getLabSampleMcTbl()
													.getDateOfAck());
										}
										if (resultVO.getGeneratedTime() != null) {
											reportedDate = sdfH1.format(resultVO
													.getGeneratedTime());

										}
										if (resultVO
												.getMasterTestParametersTbl()
												.getNablValue() != null
												&& !resultVO
														.getMasterTestParametersTbl()
														.getNablValue()
														.equals("")
												&& resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 1) {
										}
										//Hospital logo
										else
										{
											
										}
										
				 float[] widthsH1={1f};
	       	        PdfPTable tableH1 = new PdfPTable(widthsH1);
	       	     tableH1.getDefaultCell().setBorder(Rectangle.BOX);
	       	  tableH1.setWidthPercentage(105);
		    	Image qrimgH;
		    
	            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
		 	   
				qrimgH.scaleToFit(500, 720);
	       			qrimgH.setAbsolutePosition(10, 500); 
	       			qrimgH.setLeft(0f);
	       			qrimgH.setAlignment(Image.ALIGN_LEFT);
	       			PdfPCell n11HHImg = new PdfPCell();
	       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
	       	    	n11HHImg.setFixedHeight(95f);
	       	    	n11HHImg.addElement(qrimgH);
	       	    	tableH1.addCell(n11HHImg);
												htable.addCell(tableH1);
										/*if(img2==1 && resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 1)
										{
											Image qrimg = Image
													.getInstance(request
															.getRealPath("/")
															+ "/images/NABL_LOGO_NEW.jpg");
											Image qrimga = Image
													.getInstance(request
															.getRealPath("/")
															+ "/images/CH_LogoJPG.jpg");
											float[] widths11 = { 1.0f, 1.0f };
											PdfPTable table5 = new PdfPTable(
													widths11);
											table5.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											qrimg.scaleToFit(160, 140);
											qrimg.setAlignment(Image.ALIGN_LEFT);
											qrimga.scaleToFit(160, 140);
											qrimga.setAlignment(Image.ALIGN_RIGHT);
											PdfPCell n11HHImg = new PdfPCell();
											n11HHImg.setBorder(PdfPCell.NO_BORDER);
											n11HHImg.addElement(qrimg);
											table5.addCell(n11HHImg);
											
											PdfPCell n11HHImgZ = new PdfPCell();
											n11HHImgZ.setBorder(PdfPCell.NO_BORDER);
											n11HHImgZ.addElement(qrimga);
											table5.addCell(n11HHImgZ);
											PdfPCell z1 = new PdfPCell(table5);
											z1.setPadding(0);
											z1.setBorderWidth(0f);
											z1.setLeading(0f, 0f);
											z1.disableBorderSide(Rectangle.LEFT);
											z1.disableBorderSide(Rectangle.RIGHT);
											z1.disableBorderSide(Rectangle.BOTTOM);
											z1.disableBorderSide(Rectangle.TOP);
											htable.addCell(z1);
										}
										else{
											Image qrimga = Image
													.getInstance(request
															.getRealPath("/")
															+ "/images/CH_LogoJPG.jpg");
											float[] width = { 1.0f };
											PdfPTable tab = new PdfPTable(
													width);
											tab.getDefaultCell().setBorder(
													PdfPCell.NO_BORDER);
											qrimga.scaleToFit(160, 140);
											qrimga.setAlignment(Image.ALIGN_RIGHT);
											PdfPCell n11HHImgZ = new PdfPCell();
											n11HHImgZ.setBorder(PdfPCell.NO_BORDER);
											n11HHImgZ.addElement(qrimga);
											tab.addCell(n11HHImgZ);
											// document.add(table5);
											PdfPCell z1AA = new PdfPCell(tab);
											z1AA.setPadding(0);
											z1AA.setBorderWidth(0f);
											z1AA.setLeading(0f, 0f);
											z1AA.disableBorderSide(Rectangle.LEFT);
											z1AA.disableBorderSide(Rectangle.RIGHT);
											z1AA.disableBorderSide(Rectangle.BOTTOM);
											z1AA.disableBorderSide(Rectangle.TOP);
											htable.addCell(z1AA);
											
										}*/
										
										float[] widths = { 0.20f, 0.20f, 0.20f, 0.20f };
										PdfPTable table = new PdfPTable(widths);
										table.getDefaultCell().setBorder(
												Rectangle.BOX);
										table.setWidthPercentage(100);

										PdfPCell a1 = new PdfPCell(
												new Paragraph("Patient Name",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a2 = new PdfPCell(
												new Paragraph(" " + patName,
														FontFactory.getFont(
																"Calibri", 11,
																Font.BOLD,
																Color.BLACK)));
										PdfPCell a3 = new PdfPCell(
												new Paragraph("Age/Sex",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell a4 = new PdfPCell(
												new Paragraph(" " + age + " / "
														+ genderSingleL,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										a1.disableBorderSide(Rectangle.BOX);
										a2.disableBorderSide(Rectangle.BOX);
										a3.disableBorderSide(Rectangle.BOX);
										a4.disableBorderSide(Rectangle.BOX);
										table.addCell(a1);
										table.addCell(a2);
										table.addCell(a3);
										table.addCell(a4);

										PdfPCell b1 = new PdfPCell(
												new Paragraph("Patient ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b2 = new PdfPCell(
												new Paragraph(" " + pId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b3 = new PdfPCell(
												new Paragraph("Episode ID",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell b4 = new PdfPCell(
												new Paragraph(" " + eId,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										b1.disableBorderSide(Rectangle.BOX);
										b2.disableBorderSide(Rectangle.BOX);
										b3.disableBorderSide(Rectangle.BOX);
										b4.disableBorderSide(Rectangle.BOX);
										table.addCell(b1);
										table.addCell(b2);
										table.addCell(b3);
										table.addCell(b4);

										String epType = "IP,ER,DC";
										if (epType
												.contains(eId.substring(0, 2))) {
											PdfPCell c11 = new PdfPCell(
													new Paragraph(
															"Location",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c12 = new PdfPCell(
													new Paragraph(
															" " + location,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c13 = new PdfPCell(
													new Paragraph(
															"Bed No",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											PdfPCell c14 = new PdfPCell(
													new Paragraph(
															" " + bedName,
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.NORMAL,
																			Color.BLACK)));
											c11.disableBorderSide(Rectangle.BOX);
											c12.disableBorderSide(Rectangle.BOX);
											c13.disableBorderSide(Rectangle.BOX);
											c14.disableBorderSide(Rectangle.BOX);
											table.addCell(c11);
											table.addCell(c12);
											table.addCell(c13);
											table.addCell(c14);
										}

										PdfPCell d2 = null;
										PdfPCell d1 = new PdfPCell(
												new Paragraph("Ref.Doctor",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										if (consDr != null
												&& !consDr.equals("")) {
											d2 = new PdfPCell(new Paragraph(" "
													+ consDr,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));

										} else {
											d2 = new PdfPCell(new Paragraph(" "
													+ "",
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
										}
										PdfPCell d3 = new PdfPCell(
												new Paragraph("Category",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell d4 = new PdfPCell(
												new Paragraph(" " + category,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										d1.disableBorderSide(Rectangle.BOX);
										d2.disableBorderSide(Rectangle.BOX);
										d3.disableBorderSide(Rectangle.BOX);
										d4.disableBorderSide(Rectangle.BOX);
										table.addCell(d1);
										table.addCell(d2);
										table.addCell(d3);
										table.addCell(d4);

										PdfPCell e1 = new PdfPCell(
												new Paragraph("Sample Coll.On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e2 = new PdfPCell(
												new Paragraph(" "
														+ collectedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e3 = new PdfPCell(
												new Paragraph(
														"Sample Received",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell e4 = new PdfPCell(
												new Paragraph(" "
														+ receivedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										e1.disableBorderSide(Rectangle.BOX);
										e2.disableBorderSide(Rectangle.BOX);
										e3.disableBorderSide(Rectangle.BOX);
										e4.disableBorderSide(Rectangle.BOX);
										table.addCell(e1);
										table.addCell(e2);
										table.addCell(e3);
										table.addCell(e4);

										PdfPCell g3 = new PdfPCell(
												new Paragraph("Reported On",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell g4 = new PdfPCell(
												new Paragraph(" "
														+ reportedDate,
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell g1 = new PdfPCell(
												new Paragraph("",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										PdfPCell g2 = new PdfPCell(
												new Paragraph("",
														FontFactory.getFont(
																"Calibri", 11,
																Font.NORMAL,
																Color.BLACK)));
										g1.disableBorderSide(Rectangle.BOX);
										g2.disableBorderSide(Rectangle.BOX);
										g3.disableBorderSide(Rectangle.BOX);
										g4.disableBorderSide(Rectangle.BOX);
										table.addCell(g1);
										table.addCell(g2);
										table.addCell(g3);
										table.addCell(g4);
										PdfPCell p1 = new PdfPCell(table);
										p1.setPadding(0);
										p1.setBorderWidth(1f);
										p1.setLeading(0f, 0f);
										htable.addCell(p1);
									}

									if (resultVO != null
											&& resultVO.getMicrocheck() != null
											&& (byte) resultVO.getMicrocheck() == 0) {
										if (resultVO.getPrefixType() != null) {
											testResult = resultVO
													.getPrefixType();
										}
										if (resultVO.getPatientDetailsTbl() != null
												&& resultVO
														.getPatientDetailsTbl()
														.getMasterGenderTbl() != null) {
											genderDesc = resultVO
													.getPatientDetailsTbl()
													.getMasterGenderTbl()
													.getGenderDesc();
										}
										if (resultVO
												.getMasterTestParametersTbl() != null
												&& resultVO
														.getMasterTestParametersTbl()
														.getResultType() != null) {
											resultType = resultVO
													.getMasterTestParametersTbl()
													.getResultType();
										}
										if (resultVO
												.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null) { // service
																											// is
																											// panel
											if (resultVO
													.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
													&& panelID.equals("")) {
												panelID = resultVO
														.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
														.getMaterialDesc();
												PdfPCell k2p = new PdfPCell(
														new Paragraph(
																""
																		+ resultVO
																				.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
																				.getMaterialDesc(),
																FontFactory
																		.getFont(
																				"Calibri",
																				12,
																				Font.BOLD,
																				Color.BLACK)));
												k2p.setColspan(5);
												k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												k2p.setBorder(PdfPCell.NO_BORDER);
												k2p.disableBorderSide(Rectangle.LEFT);
												k2p.disableBorderSide(Rectangle.RIGHT);
												table1Head.addCell(k2p);
											}
											/*if (resultVO
													.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
													&& resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) { // group
																														// under
																														// panel
												if (groupID.equals("")
														|| groupID
																.equals(resultVO
																		.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																		.getMaterialDesc())) { // group
																								// under
																								// panel
													if (groupID.equals("")) {
														groupID = resultVO
																.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																.getMaterialDesc();
														if(groupID!=null && !groupID.equals("")) {
														PdfPCell k2p = new PdfPCell(
																new Paragraph(
																		""
																				+ groupID,
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
														k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
														k2p.setColspan(4);
														k2p.disableBorderSide(Rectangle.LEFT);
														k2p.disableBorderSide(Rectangle.RIGHT);
														k2p.disableBorderSide(Rectangle.BOTTOM);
														k2p.disableBorderSide(Rectangle.TOP);
														table1.addCell(k2p);
													}
													}
												} else { // under panel group
															// different
													if(groupID!=null && !groupID.equals("")) {
													groupID = resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMaterialDesc();
													PdfPCell k2p = new PdfPCell(
															new Paragraph(
																	""
																			+ groupID,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													
													k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k2p.setColspan(4);
													k2p.disableBorderSide(Rectangle.LEFT);
													k2p.disableBorderSide(Rectangle.RIGHT);
													k2p.disableBorderSide(Rectangle.BOTTOM);
													k2p.disableBorderSide(Rectangle.TOP);
													table1.addCell(k2p);
													}
												}
											} else {
												if(groupID!=null && !groupID.equals("")) {
												if (!groupID.equals("")) {
													PdfPCell k2p = new PdfPCell(
															new Paragraph(
																	"",
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k2p.setColspan(4);
													k2p.disableBorderSide(Rectangle.LEFT);
													k2p.disableBorderSide(Rectangle.RIGHT);
													k2p.disableBorderSide(Rectangle.BOTTOM);
													// k2p.disableBorderSide(Rectangle.TOP);
													table1.addCell(k2p);
												}
												}
												groupID = "";
											}*/
											if (index == 1) {
												String deptname = "";
												String materialDesc = null;
												if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
												    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
												}
												if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
												    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
												}
												if (materialDesc == null) {
												    materialDesc = "";
												}
												/*String combinedText = deptname + (materialDesc.isEmpty() ? "" : " (" + materialDesc + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = deptname + (panelID.isEmpty() ? "" : " (" + panelID + ")");*/
												
												String combinedText = "";
												if(materialDesc!=null && !materialDesc.equals(""))
													combinedText = ( materialDesc + " (" + deptname + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = ( panelID + " (" + deptname + ")");
												else if(materialDesc==null || materialDesc.equals(""))
													combinedText = deptname;
												float[] wg = {1f};
												PdfPTable gg = new PdfPTable(wg);
												gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												gg.setWidthPercentage(100);
												Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
												PdfPCell sg = new PdfPCell(combinedParagraph);
												sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												sg.setBorder(PdfPCell.NO_BORDER);
												sg.disableBorderSide(Rectangle.BOX);
												gg.addCell(sg);
												PdfPCell eor = new PdfPCell(gg);
												eor.setPadding(0);
												eor.setBorderWidth(0f);
												htable.addCell(eor);

												PdfPCell k1t = new PdfPCell(
														new Paragraph(
																"Test Name",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k1t.disableBorderSide(Rectangle.BOX);
												PdfPCell k2t = new PdfPCell(
														new Paragraph(
																"Results",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k2t.disableBorderSide(Rectangle.BOX);
												PdfPCell k3t = new PdfPCell(
														new Paragraph(
																"Units",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k3t.disableBorderSide(Rectangle.BOX);
												PdfPCell k4t = new PdfPCell(
														new Paragraph(
																"Ref.Range",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k4t.disableBorderSide(Rectangle.BOX);
												PdfPCell k11 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k12 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k13 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k14 = new PdfPCell(
														new Paragraph(""));

												k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k11.disableBorderSide(Rectangle.BOX);
												k12.disableBorderSide(Rectangle.BOX);
												k13.disableBorderSide(Rectangle.BOX);
												k14.disableBorderSide(Rectangle.BOX);

												table1.addCell(k1t);
												// table1.addCell(k1tM);
												table1.addCell(k2t);
												table1.addCell(k3t);
												table1.addCell(k4t);
												table1.addCell(k11);
												table1.addCell(k12);
												table1.addCell(k13);
												table1.addCell(k14);

											}
											// start sub head
											if (resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
													&& resultVO
															.getMasterTestTbl() != null) {
												groupSubHead = ldao
														.getGroupSubHeading(
																resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																		.getMaterialServiceSpId(),
																resultVO.getMasterTestTbl()
																		.getTestId());
											}
											if (groupSubHead != null) {
												if (groupSubHead.equals("")
														|| groupSubHeadTemp
																.equalsIgnoreCase(groupSubHead)) {
													groupSubHeadTemp = groupSubHead;
													if (groupSubHead.equals("")) {
														PdfPCell k1tgg = new PdfPCell(
																new Paragraph(
																		groupSubHead,
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
														k1tgg.setColspan(4);
														k1tgg.disableBorderSide(Rectangle.BOX);
														table1.addCell(k1tgg);
													}
												} else {
													groupSubHeadTemp = groupSubHead;
													PdfPCell k1tg = new PdfPCell(
															new Paragraph(
																	groupSubHead,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k1tg.setColspan(4);
													k1tg.disableBorderSide(Rectangle.BOX);
													table1.addCell(k1tg);
												}
											} else {
												groupSubHead = "";
												groupSubHeadTemp = "";
											}
											// end sub head
											if (index == 1) {
												// document.add(new
												// Paragraph("\n"));
											}
											if (resultType
													.equalsIgnoreCase("Value")) {
												Session session2 = HibernateUtil
														.getSessionFactory()
														.openSession();
												try {
													//session2.beginTransaction();
													diag = ldao
															.getParameterValues(
																	resultVO.getMasterTestParametersTbl()
																			.getTestParamId(),
																	genderDesc,
																	resultVO.getPatientDetailsTbl()
																			.getDob(),
																	session2,
																	resultVO.getEpisodeServiceRenderedTbl()
																			.getGeneratedDate());
													//session2.getTransaction()
															//.commit();
												} catch (Exception e) {
													util.printStackTraceMessage(e);
													log.error(e);
												} finally {
													if (session2.isOpen()) {
														session2.close();
													}
												}

												if (diag != null
														&& diag.size() > 0) {
													float[] widthsDR = { 0.55f,
															0.1f, 0.001f, 0.55f };
													PdfPTable table12 = new PdfPTable(
															widthsDR);
													table12.getDefaultCell()
															.setBorder(
																	Rectangle.BOX);
													table12.setWidthPercentage(100);
													float[] widthsDRgg = { 1f };
													String testDesc = resultVO
															.getMasterTestTbl()
															.getTestDesc();
													if (resultVO
															.getMasterTestParametersTbl()
															.getNablValue() == 0) {
														testDesc = testDesc;
													}
													PdfPCell h1 = new PdfPCell(
															new Paragraph(
																	testDesc,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													String methodName = "";
													if (resultVO
															.getMasterTestTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl()
																	.getMethodologySpDesc() != null) {
														methodName = resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc();
													}
													PdfPCell h2 = null;

													String resultUom = "";
													if (resultVO
															.getMasterTestParametersTbl() != null
															&& resultVO
																	.getMasterTestParametersTbl()
																	.getMasterUomSpTbl() != null) {
														resultUom = resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl()
																.getUomSpDesc();
													}
													PdfPCell h3 = new PdfPCell(
															new Paragraph(
																	resultUom,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);
													Iterator itd = diag
															.iterator();
													Double val1 = 0.0d, val2 = 0.0d;
													float[] widthsInner3 = { 1f };
													PdfPTable table3 = new PdfPTable(
															widthsInner3);
													table3.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													boolean fontForManualResult = true;
													while (itd.hasNext()) {
														ParametersValueTbl paramObj = (ParametersValueTbl) itd
																.next();
														if (paramObj
																.getPrefix() != null
																&& !paramObj
																		.getPrefix()
																		.equals("critical")) {

															if (paramObj
																	.getValue1() != null) {
																val1 = paramObj
																		.getValue1();
															}
															if (paramObj
																	.getValue2() != null) {
																val2 = paramObj
																		.getValue2();
															}
															String operator1 = "", operator2 = "", prefix = "", sufix = "";
															if (paramObj
																	.getOperator3() != null) {
																operator1 = paramObj
																		.getOperator3();
															}
															if (paramObj
																	.getOperator4() != null) {
																operator2 = paramObj
																		.getOperator4();
															}
															if (paramObj
																	.getPrefixDesc() != null
																	&& !paramObj
																			.getPrefixDesc()
																			.equals("")) {
																prefix = paramObj
																		.getPrefixDesc();
															}
															if (paramObj
																	.getSuffix() != null
																	&& !paramObj.getSuffix().equals("NULL") && !paramObj
																			.getSuffix()
																			.equals("")) {
																sufix = paramObj
																		.getSuffix();
															}
															PdfPCell i2 = null;
															if (val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ "0.0"
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")){
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ operator1
																						+ val1
																						+ " "
																						+ operator2
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}
															if(i2!=null)
															table3.addCell(i2);
														}
														fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
													}
													if (resultVO
															.getManualResult() != null) {
														String text = resultVO.getManualResult();
														text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
														if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
																&& resultVO.getPrefixType()
																		.equalsIgnoreCase("N")) {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));
														} else {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.BOLD,
																							Color.BLACK)));
														}
														if(fontForManualResult) {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.NORMAL,Color.BLACK)));
														}else {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.BOLD,Color.BLACK)));
														}
													}
													h2.disableBorderSide(Rectangle.BOX);
													table1.addCell(h1);
													table1.addCell(h2);
													table1.addCell(h3);
													table1.addCell(table3);


													diag.clear();
												} else {
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											} else if (resultType
													.equalsIgnoreCase("Fixed")) {

												float[] widthsDR = { 0.55f,
														0.3f, 0.12f, 0.15f,
														0.25f };
												PdfPTable table13 = new PdfPTable(
														widthsDR);
												table13.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												float[] widthsDRgg = { 1f };
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												Paragraph h1 = new Paragraph(
														testDesc,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												Paragraph meth1 = new Paragraph(
														methodName,
														FontFactory.getFont(
																"Calibri", 9,
																Font.NORMAL,
																Color.BLACK));
												Paragraph h2 = new Paragraph(
														resultVO.getManualResult(),
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
												table1.addCell(h1);
												table1.addCell(meth1);
												table1.addCell(h2);
												table1.addCell("---");
												table1.addCell("---");

											} else {

												float[] widthsDR = { 0.7f,
														0.45f, 0.15f, 0.15f };
												PdfPTable table4 = new PdfPTable(
														widthsDR);
												table4.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												Paragraph n1 = new Paragraph(
														testDesc,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												PdfPCell n2 = null;
												 
												if (resultVO.getManualResult() != null) {
													Document  manualResult = Jsoup.parse(resultVO.getManualResult());
													String	manulRes = manualResult.text().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
												  String	finalManResult= removeHtmlTags(manulRes);
													n2 = new PdfPCell(
															new Paragraph(manulRes,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												} else {
													n2 = new PdfPCell(
															new Paragraph(
																	"",
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												}
												n2.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");

												/*if (methodName != null
														&& !methodName
																.equalsIgnoreCase("")) {
													PdfPCell meth1 = new PdfPCell(
															new Paragraph(
																	"Method:    "
																			+ methodName,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.ITALIC,
																					Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}*/
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");
											}

										} else if (resultVO
												.getMsMatServiceHeaderSpTblByMaterialPanelSpId() == null
												&& resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) { // Direct
																													// Group
											if (resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
													&& groupID.equals("")) {
												if(groupID!=null && !groupID.equals("")) {
												groupID = resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
														.getMaterialServiceSpId();
												PdfPCell k2g = new PdfPCell(
														new Paragraph(
																""
																		+ resultVO
																				.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																				.getMaterialDesc(),
																FontFactory
																		.getFont(
																				"Calibri",
																				12,
																				Font.BOLD,
																				Color.BLACK)));
												k2g.setColspan(5);
												k2g.setBorder(PdfPCell.NO_BORDER);
												k2g.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												table1Head.addCell(k2g);
												}
												if (resultVO
														.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
														&& resultVO
																.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													groupMethodName = resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
											}
											if (index == 1) {
												String deptname = "";
												String materialDesc = null;
												if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
												    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
												}
												if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
												    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
												}
												if (materialDesc == null) {
												    materialDesc = "";
												}
												/*String combinedText = deptname + (materialDesc.isEmpty() ? "" : " (" + materialDesc + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = deptname + (panelID.isEmpty() ? "" : " (" + panelID + ")");*/
												String combinedText = "";
												if(materialDesc!=null && !materialDesc.equals(""))
													combinedText = ( materialDesc + " (" + deptname + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = ( panelID + " (" + deptname + ")");
												else if(materialDesc==null || materialDesc.equals(""))
													combinedText = deptname;
												float[] wg = {1f};
												PdfPTable gg = new PdfPTable(wg);
												gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												gg.setWidthPercentage(100);
												Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
												PdfPCell sg = new PdfPCell(combinedParagraph);
												sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												sg.setBorder(PdfPCell.NO_BORDER);
												sg.disableBorderSide(Rectangle.BOX);
												gg.addCell(sg);
												PdfPCell eor = new PdfPCell(gg);
												eor.setPadding(0);
												eor.setBorderWidth(0f);
												htable.addCell(eor);

												PdfPCell k1t = new PdfPCell(
														new Paragraph(
																"Test Name",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k1t.disableBorderSide(Rectangle.BOX);
												PdfPCell k2t = new PdfPCell(
														new Paragraph(
																"Results",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k2t.disableBorderSide(Rectangle.BOX);
												PdfPCell k3t = new PdfPCell(
														new Paragraph(
																"Units",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k3t.disableBorderSide(Rectangle.BOX);
												PdfPCell k4t = new PdfPCell(
														new Paragraph(
																"Ref.Range",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k4t.disableBorderSide(Rectangle.BOX);
												PdfPCell k11 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k12 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k13 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k14 = new PdfPCell(
														new Paragraph(""));

												k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k11.disableBorderSide(Rectangle.BOX);
												k12.disableBorderSide(Rectangle.BOX);
												k13.disableBorderSide(Rectangle.BOX);
												k14.disableBorderSide(Rectangle.BOX);

												table1.addCell(k1t);
												table1.addCell(k2t);
												table1.addCell(k3t);
												table1.addCell(k4t);
												table1.addCell(k11);
												table1.addCell(k12);
												table1.addCell(k13);
												table1.addCell(k14);
											}
											// start sub head
											if (resultVO
													.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
													&& resultVO
															.getMasterTestTbl() != null) {
												groupSubHead = ldao
														.getGroupSubHeading(
																resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
																		.getMaterialServiceSpId(),
																resultVO.getMasterTestTbl()
																		.getTestId());
											}
											if (groupSubHead != null) {
												if (groupSubHead.equals("")
														|| groupSubHeadTemp
																.equalsIgnoreCase(groupSubHead)) {
													groupSubHeadTemp = groupSubHead;
													if (groupSubHead.equals("")) {
														PdfPCell k1tgg = new PdfPCell(
																new Paragraph(
																		groupSubHead,
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
														k1tgg.setColspan(4);
														k1tgg.disableBorderSide(Rectangle.BOX);
														table1.addCell(k1tgg);
													}
												} else {
													groupSubHeadTemp = groupSubHead;
													PdfPCell k1tg = new PdfPCell(
															new Paragraph(
																	groupSubHead,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													k1tg.setColspan(4);
													k1tg.disableBorderSide(Rectangle.BOX);
													table1.addCell(k1tg);
												}
											} else {
												groupSubHead = "";
												groupSubHeadTemp = "";
											}
											// end sub head
											if (resultType
													.equalsIgnoreCase("Value")) {
												Session session2 = HibernateUtil
														.getSessionFactory()
														.openSession();
												try {
													//session2.beginTransaction();
													diag = ldao
															.getParameterValues(
																	resultVO.getMasterTestParametersTbl()
																			.getTestParamId(),
																	genderDesc,
																	resultVO.getPatientDetailsTbl()
																			.getDob(),
																	session2,
																	resultVO.getEpisodeServiceRenderedTbl()
																			.getGeneratedDate());
													//session2.getTransaction()
															//.commit();
												} catch (Exception e) {
													util.printStackTraceMessage(e);
													log.error(e);
												} finally {
													if (session2.isOpen()) {
														session2.close();
													}
												}
												if (diag != null
														&& diag.size() > 0) {
													float[] widthsDR = { 0.55f,
															0.3f, 0.1f, 0.08f,
															0.35f };
													PdfPTable table12 = new PdfPTable(
															widthsDR);
													table12.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table12.setWidthPercentage(100);
													String testDesc = resultVO
															.getMasterTestTbl()
															.getTestDesc();
													if (resultVO
															.getMasterTestParametersTbl()
															.getNablValue() == 0) {
														testDesc = testDesc;
													}
													PdfPCell h1 = new PdfPCell(
															new Paragraph(
																	testDesc,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													PdfPCell h2 = null;
													
													String resultUom = "";
													if (resultVO
															.getMasterTestParametersTbl() != null
															&& resultVO
																	.getMasterTestParametersTbl()
																	.getMasterUomSpTbl() != null) {
														resultUom = resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl()
																.getUomSpDesc();
													}
													PdfPCell h3 = new PdfPCell(
															new Paragraph(
																	resultUom,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);

													String methodName = "";
													if (resultVO
															.getMasterTestTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl()
																	.getMethodologySpDesc() != null) {
														methodName = resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc();
													}
													String sampleName = "";
													if (resultVO.getMasterTestTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterSampleTypeTbl() != null) {
														sampleName = resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl()
																.getSampleTypeDesc();
													}
													Iterator itd = diag
															.iterator();
													Double val1 = 0.0d, val2 = 0.0d;
													float[] widthsInner3 = { 1f };
													PdfPTable table3 = new PdfPTable(
															widthsInner3);
													table3.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													table3.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
													boolean fontForManualResult = true;
													while (itd.hasNext()) {
														ParametersValueTbl paramObj = (ParametersValueTbl) itd
																.next();
														if (paramObj
																.getPrefix() != null
																&& !paramObj
																		.getPrefix()
																		.equals("critical")) {

															if (paramObj
																	.getValue1() != null) {
																val1 = paramObj
																		.getValue1();
															}
															if (paramObj
																	.getValue2() != null) {
																val2 = paramObj
																		.getValue2();
															}
															String operator1 = "", operator2 = "", prefix = "", sufix = "";
															if (paramObj
																	.getOperator3() != null) {
																operator1 = paramObj
																		.getOperator3();
															}
															if (paramObj
																	.getOperator4() != null) {
																operator2 = paramObj
																		.getOperator4();
															}
															if (paramObj
																	.getPrefixDesc() != null
																	&& !paramObj
																			.getPrefixDesc()
																			.equals("")) {
																prefix = paramObj
																		.getPrefixDesc();
															}
															if (paramObj
																	.getSuffix() != null
																	&& !paramObj.getSuffix().equals("NULL") && !paramObj
																			.getSuffix()
																			.equals("")) {
																sufix = paramObj
																		.getSuffix();
															}
															// Paragraph i2 =
															// null;
															PdfPCell i2 = null;
															if (val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ "0.0"
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")){
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ operator1
																						+ val1
																						+ " "
																						+ operator2
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));
																i2.disableBorderSide(Rectangle.BOX);
															}
															if(i2!=null)
															table3.addCell(i2);
														}
														fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
													}
													if (resultVO
															.getManualResult() != null) {
														String text = resultVO.getManualResult();
														text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
														if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
																&& resultVO.getPrefixType()
																		.equalsIgnoreCase("N")) {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));
														} else {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.BOLD,
																							Color.BLACK)));
														}
														if(fontForManualResult) {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.NORMAL,Color.BLACK)));
														}else {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.BOLD,Color.BLACK)));
														}
													}
													h2.disableBorderSide(Rectangle.BOX);
													table1.addCell(h1);
													table1.addCell(h2);
													table1.addCell(h3);
													table1.addCell(table3);

													/*if (methodName != null
															&& !methodName
																	.equalsIgnoreCase("")) {
														PdfPCell meth1 = new PdfPCell(
																new Paragraph(
																		"Method:    "
																				+ methodName,
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.ITALIC,
																						Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
													}*/
													PdfPCell sample = null;
													PdfPCell meth11 = null;
													if (sampleName != null
															&& !sampleName.equalsIgnoreCase("")) {
														sample = new PdfPCell(new Paragraph(
																"",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													} else {
														sample = new PdfPCell(new Paragraph("",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													}
													if (methodName != null
															&& !methodName.equalsIgnoreCase("")) {
														meth11 = new PdfPCell(new Paragraph(
																"Method: " + methodName,
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													} else {
														meth11 = new PdfPCell(new Paragraph("",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													}
													sample.setPaddingTop(0f);
													sample.disableBorderSide(Rectangle.BOX);
													meth11.setPaddingTop(0f);
													meth11.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth11);
													table1.addCell(sample);
													table1.addCell(" ");
													table1.addCell(" ");

													diag.clear();
												} else {
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											} else if (resultType
													.equalsIgnoreCase("Fixed")) {
												float[] widthsDR = { 0.55f,
														0.3f, 0.12f, 0.18f,
														0.25f };
												PdfPTable table13 = new PdfPTable(
														widthsDR);
												table13.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell h1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												PdfPCell h2 = new PdfPCell(
														new Paragraph(
																resultVO.getManualResult(),
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												h2.disableBorderSide(Rectangle.BOX);
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell("---");
												table1.addCell("---");
												/*if (methodName != null
														&& !methodName
																.equalsIgnoreCase("")) {
													PdfPCell meth1 = new PdfPCell(
															new Paragraph(
																	"Method:    "
																			+ methodName,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.ITALIC,
																					Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}*/
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");
											} else {
												float[] widthsDR = { 0.55f,
														0.3f, 0.12f, 0.18f,
														0.25f };
												PdfPTable table4 = new PdfPTable(
														widthsDR);
												table4.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell n1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												PdfPCell n2 = null;
												if (resultVO.getManualResult() != null) {
													Document  manualResult = Jsoup.parse(resultVO.getManualResult());
													String manulRes = manualResult.text().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													String finalManResult= removeHtmlTags(manulRes);
													n2 = new PdfPCell(
															new Paragraph(manulRes,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												} else {
													n2 = new PdfPCell(
															new Paragraph(
																	"",
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												}
												n2.disableBorderSide(Rectangle.BOX);
												table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												/*if (methodName != null
														&& !methodName
																.equalsIgnoreCase("")) {
													PdfPCell meth1 = new PdfPCell(
															new Paragraph(
																	"Method:    "
																			+ methodName,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.ITALIC,
																					Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}*/
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");
											}
										} else { // Direct Test
											if (index == 1) {
												String deptname = "";
												String materialDesc = null;
												if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
												    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
												}
												if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
												    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
												}
												if (materialDesc == null) {
												    materialDesc = "";
												}
												/*String combinedText = deptname + (materialDesc.isEmpty() ? "" : " (" + materialDesc + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = deptname + (panelID.isEmpty() ? "" : " (" + panelID + ")");*/
												String combinedText = "";
												if(materialDesc!=null && !materialDesc.equals(""))
													combinedText = ( materialDesc + " (" + deptname + ")");
												if(panelID!=null && !panelID.equals(""))
													combinedText = ( panelID + " (" + deptname + ")");
												else if(materialDesc==null || materialDesc.equals(""))
													combinedText = deptname;
												float[] wg = {1f};
												PdfPTable gg = new PdfPTable(wg);
												gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												gg.setWidthPercentage(100);
												Paragraph combinedParagraph = new Paragraph(combinedText, FontFactory.getFont("Calibri", 12, Font.BOLD, Color.BLACK));
												PdfPCell sg = new PdfPCell(combinedParagraph);
												sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
												sg.setBorder(PdfPCell.NO_BORDER);
												sg.disableBorderSide(Rectangle.BOX);
												gg.addCell(sg);
												PdfPCell eor = new PdfPCell(gg);
												eor.setPadding(0);
												eor.setBorderWidth(0f);
												htable.addCell(eor);

												PdfPCell k1t = new PdfPCell(
														new Paragraph(
																"Test Name",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k1t.disableBorderSide(Rectangle.BOX);
												PdfPCell k2t = new PdfPCell(
														new Paragraph(
																"Results",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k2t.disableBorderSide(Rectangle.BOX);
												PdfPCell k3t = new PdfPCell(
														new Paragraph(
																"Units",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k3t.disableBorderSide(Rectangle.BOX);
												PdfPCell k4t = new PdfPCell(
														new Paragraph(
																"Ref.Range",
																FontFactory
																		.getFont(
																				"Calibri",
																				11,
																				Font.BOLD,
																				Color.BLACK)));
												k4t.disableBorderSide(Rectangle.BOX);
												PdfPCell k11 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k12 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k13 = new PdfPCell(
														new Paragraph(""));
												PdfPCell k14 = new PdfPCell(
														new Paragraph(""));

												k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

												k11.disableBorderSide(Rectangle.BOX);
												k12.disableBorderSide(Rectangle.BOX);
												k13.disableBorderSide(Rectangle.BOX);
												k14.disableBorderSide(Rectangle.BOX);

												table1.addCell(k1t);
												table1.addCell(k2t);
												table1.addCell(k3t);
												table1.addCell(k4t);
												table1.addCell(k11);
												table1.addCell(k12);
												table1.addCell(k13);
												table1.addCell(k14);
											}
											if (resultType
													.equalsIgnoreCase("Value")) {
												Session session2 = HibernateUtil
														.getSessionFactory()
														.openSession();
												try {
													//session2.beginTransaction();
													diag = ldao
															.getParameterValues(
																	resultVO.getMasterTestParametersTbl()
																			.getTestParamId(),
																	genderDesc,
																	resultVO.getPatientDetailsTbl()
																			.getDob(),
																	session2,
																	resultVO.getEpisodeServiceRenderedTbl()
																			.getGeneratedDate());
													//session2.getTransaction()
															//.commit();
												} catch (Exception e) {
													util.printStackTraceMessage(e);
													log.error(e);
												} finally {
													if (session2.isOpen()) {
														session2.close();
													}
												}
												if (diag != null
														&& diag.size() > 0) {
													float[] widthsDR = { 0.55f,
															0.1f, 0.001f, 0.55f };
													PdfPTable table12 = new PdfPTable(
															widthsDR);
													table12.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table12.setWidthPercentage(100);
													table12.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
													float[] widthsDRgg = { 1f };
													PdfPTable table4g = new PdfPTable(
															widthsDRgg);
													table4g.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table4g.setWidthPercentage(100);
													String testDesc = resultVO
															.getMasterTestTbl()
															.getTestDesc();

													if (resultVO
															.getMasterTestParametersTbl()
															.getNablValue() == 0) {
														testDesc = testDesc;
													}
													PdfPCell h1 = new PdfPCell(
															new Paragraph(
																	testDesc,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													String methodName = "";
													if (resultVO
															.getMasterTestTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterMethodologySpTbl()
																	.getMethodologySpDesc() != null) {
														methodName = resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc();
													}
													String sampleName = "";
													if (resultVO.getMasterTestTbl() != null
															&& resultVO
																	.getMasterTestTbl()
																	.getMasterSampleTypeTbl() != null) {
														sampleName = resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl()
																.getSampleTypeDesc();
													}
													PdfPCell h2 = null;
																										String resultUom = "";
													if (resultVO
															.getMasterTestParametersTbl() != null
															&& resultVO
																	.getMasterTestParametersTbl()
																	.getMasterUomSpTbl() != null) {
														resultUom = resultVO
																.getMasterTestParametersTbl()
																.getMasterUomSpTbl()
																.getUomSpDesc();
													}
													PdfPCell h3 = new PdfPCell(
															new Paragraph(
																	resultUom,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);

													Iterator itd = diag
															.iterator();
													Double val1 = 0.0d, val2 = 0.0d;
													float[] widthsInner3 = { 1f };
													PdfPTable table3 = new PdfPTable(
															widthsInner3);
													table3.getDefaultCell()
															.setBorder(
																	PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													boolean fontForManualResult = true;
													while (itd.hasNext()) {
														ParametersValueTbl paramObj = (ParametersValueTbl) itd
																.next();
														if (paramObj
																.getPrefix() != null
																&& !paramObj
																		.getPrefix()
																		.equals("critical")) {

															if (paramObj
																	.getValue1() != null) {
																val1 = paramObj
																		.getValue1();
															}
															if (paramObj
																	.getValue2() != null) {
																val2 = paramObj
																		.getValue2();
															}
															String operator1 = "", operator2 = "", prefix = "", sufix = "";
															if (paramObj
																	.getOperator3() != null) {
																operator1 = paramObj
																		.getOperator3();
															}
															if (paramObj
																	.getOperator4() != null) {
																operator2 = paramObj
																		.getOperator4();
															}
															if (paramObj
																	.getPrefixDesc() != null
																	&& !paramObj
																			.getPrefixDesc()
																			.equals("")) {
																prefix = paramObj
																		.getPrefixDesc();
															}
															if (paramObj
																	.getSuffix() != null
																	&& !paramObj.getSuffix().equals("NULL") && !paramObj
																			.getSuffix()
																			.equals("")) {
																sufix = paramObj
																		.getSuffix();
															}
															PdfPCell i2 = null;
															if (val1 > 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 <= 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ "0.0"
																						+ " - "
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															}else if (val1 > 0 && val2 <= 0 && !val1.equals("")
																	&& !val2.equals("")) {
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ val1,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));

																i2.disableBorderSide(Rectangle.BOX);
															} else if (val1 > 0 && val2 > 0 && !val1.equals("")
																	&& !val2.equals("")){
																i2 = new PdfPCell(
																		new Paragraph(
																				prefix
																						+ operator1
																						+ val1
																						+ " "
																						+ operator2
																						+ val2
																						+ sufix,
																				FontFactory
																						.getFont(
																								"Calibri",
																								10,
																								Font.NORMAL,
																								Color.BLACK)));
																i2.disableBorderSide(Rectangle.BOX);

															}
															if(i2!=null)
															table3.addCell(i2);
														}
														fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
													}
													if (resultVO
															.getManualResult() != null) {
														String text = resultVO.getManualResult();
														text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
														if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
																&& resultVO.getPrefixType()
																		.equalsIgnoreCase("N")) {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.NORMAL,
																							Color.BLACK)));
														} else {
															h2 = new PdfPCell(
																	new Paragraph(
																			resultVO.getManualResult(),
																			FontFactory
																					.getFont(
																							"Calibri",
																							10,
																							Font.BOLD,
																							Color.BLACK)));
														}
														if(fontForManualResult) {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.NORMAL,Color.BLACK)));
														}else {
															h2 = new PdfPCell(
																new Paragraph(resultVO.getManualResult(),
																	FontFactory.getFont("Calibri",10,
																		Font.BOLD,Color.BLACK)));
														}
													}
													h2.disableBorderSide(Rectangle.BOX);

													table1.addCell(h1);
													table1.addCell(h2);
													table1.addCell(h3);
													table1.addCell(table3);

													/*if (methodName != null
															&& !methodName
																	.equalsIgnoreCase("")) {
														PdfPCell meth1 = new PdfPCell(
																new Paragraph(
																		"Method:    "
																				+ methodName,
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.ITALIC,
																						Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
													}*/
													PdfPCell sample = null;
													PdfPCell meth11 = null;
													if (sampleName != null
															&& !sampleName.equalsIgnoreCase("")) {
														sample = new PdfPCell(new Paragraph(
																"",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													} else {
														sample = new PdfPCell(new Paragraph("",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													}
													if (methodName != null
															&& !methodName.equalsIgnoreCase("")) {
														meth11 = new PdfPCell(new Paragraph(
																"Method: " + methodName,
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													} else {
														meth11 = new PdfPCell(new Paragraph("",
																FontFactory.getFont("Calibri",
																		10, Font.ITALIC,
																		Color.BLACK)));
													}
													sample.setPaddingTop(0f);
													sample.disableBorderSide(Rectangle.BOX);
													meth11.setPaddingTop(0f);
													meth11.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth11);
													table1.addCell(sample);
													table1.addCell(" ");
													table1.addCell(" ");
													diag.clear();

												} else {
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											} else if (resultType
													.equalsIgnoreCase("Fixed")) {
												float[] widthsDR = { 0.7f,
														0.15f, 0.30f, 0.30f };
												PdfPTable table13 = new PdfPTable(
														widthsDR);
												table13.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												float[] widthsDRgg = { 1f };
												PdfPTable table4g = new PdfPTable(
														widthsDRgg);
												table4g.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell n1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												PdfPCell n2 = new PdfPCell(
														new Paragraph(
																resultVO.getManualResult(),
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												n2.disableBorderSide(Rectangle.BOX);
												table1.addCell(n2);
												table1.addCell("---");
												table1.addCell("---");

												/*if (methodName != null
														&& !methodName
																.equalsIgnoreCase("")) {
													PdfPCell meth1 = new PdfPCell(
															new Paragraph(
																	"Method:    "
																			+ methodName,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.ITALIC,
																					Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}*/
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");

											} else {
												float[] widthsDR = { 0.7f,
														0.15f, 0.30f, 0.30f };
												PdfPTable table4 = new PdfPTable(
														widthsDR);
												table4.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												float[] widthsDRgg = { 1f };
												PdfPTable table4g = new PdfPTable(
														widthsDRgg);
												table4g.getDefaultCell()
														.setBorder(
																PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												String testDesc = resultVO
														.getMasterTestTbl()
														.getTestDesc();
												if (resultVO
														.getMasterTestParametersTbl()
														.getNablValue() == 0) {
													testDesc = testDesc;
												}
												PdfPCell n1 = new PdfPCell(
														new Paragraph(
																testDesc,
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.NORMAL,
																				Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												String methodName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterMethodologySpTbl()
																.getMethodologySpDesc() != null) {
													methodName = resultVO
															.getMasterTestTbl()
															.getMasterMethodologySpTbl()
															.getMethodologySpDesc();
												}
												String sampleName = "";
												if (resultVO.getMasterTestTbl() != null
														&& resultVO
																.getMasterTestTbl()
																.getMasterSampleTypeTbl() != null) {
													sampleName = resultVO
															.getMasterTestTbl()
															.getMasterSampleTypeTbl()
															.getSampleTypeDesc();
												}
												PdfPCell n2 = null;
												if (resultVO.getManualResult() != null) {
													Document  manualResult = Jsoup.parse(resultVO.getManualResult());
													String manulRes = manualResult.text().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													String finalManResult= removeHtmlTags(manulRes);
													
													n2 = new PdfPCell(
															new Paragraph(manulRes,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												} else {
													n2 = new PdfPCell(
															new Paragraph(
																	"",
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.NORMAL,
																					Color.BLACK)));
												}
												n2.disableBorderSide(Rectangle.BOX);
												table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
												/*if (methodName != null
														&& !methodName
																.equalsIgnoreCase("")) {
													PdfPCell meth1 = new PdfPCell(
															new Paragraph(
																	"Method:    "
																			+ methodName,
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.ITALIC,
																					Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}*/
												PdfPCell sample = null;
												PdfPCell meth11 = null;
												if (sampleName != null
														&& !sampleName.equalsIgnoreCase("")) {
													sample = new PdfPCell(new Paragraph(
															"",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													sample = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												if (methodName != null
														&& !methodName.equalsIgnoreCase("")) {
													meth11 = new PdfPCell(new Paragraph(
															"Method: " + methodName,
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												} else {
													meth11 = new PdfPCell(new Paragraph("",
															FontFactory.getFont("Calibri",
																	10, Font.ITALIC,
																	Color.BLACK)));
												}
												sample.setPaddingTop(0f);
												sample.disableBorderSide(Rectangle.BOX);
												meth11.setPaddingTop(0f);
												meth11.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth11);
												table1.addCell(sample);
												table1.addCell(" ");
												table1.addCell(" ");
											}
										}
									} else {
										Chunk c1MGS = new Chunk(""
												+ resultVO.getMasterTestTbl()
														.getTestDesc(),
												FontFactory.getFont("Calibri",
														12, Font.BOLD,
														Color.BLACK));
										Paragraph chkPgh = new Paragraph("",
												FontFactory.getFont("Calibri",
														12, Font.UNDERLINE,
														Color.BLACK));
										chkPgh.add(c1MGS);
										PdfPCell k2p = new PdfPCell(chkPgh);
										k2p.setColspan(3);
										k2p.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										k2p.disableBorderSide(Rectangle.TOP);
										k2p.disableBorderSide(Rectangle.LEFT);
										k2p.disableBorderSide(Rectangle.RIGHT);
										k2p.disableBorderSide(Rectangle.BOTTOM);
										table1MI.addCell(k2p);

										Chunk reMal1 = new Chunk(""
												+ "Oragnism Isolated : ",
												FontFactory.getFont("Calibri",
														12, Font.UNDERLINE,
														Color.BLACK));
										Chunk reMal2 = new Chunk(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.BOLD,
														Color.BLACK));
										Paragraph remalPgh = new Paragraph();
										remalPgh.add(reMal1);
										remalPgh.add(reMal2);
										PdfPCell n11k = new PdfPCell(remalPgh);

										n11k.setColspan(3);
										n11k.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										n11k.setBorder(PdfPCell.NO_BORDER);
										n11k.disableBorderSide(Rectangle.LEFT);
										n11k.disableBorderSide(Rectangle.RIGHT);
										table1MI.addCell(n11k);
										ArrayList<LabOrganResultTbl> labOrgList = util
												.tableDetailsOrderById(
														"LabOrganResultTbl",
														"labResultMcTbl.resultId",
														resultVO.getResultId()
																.toString(),
														"masterOrganismTbl.organismId");

										if (labOrgList != null
												&& labOrgList.size() > 0) {
											Iterator itLab = labOrgList
													.iterator();
											int orgIntCount = 1;
											String organismName = "";
											while (itLab.hasNext()) {
												LabOrganResultTbl rLabOrg = (LabOrganResultTbl) itLab
														.next();
												if (organismName.equals("")
														|| (!organismName
																.equals("") && !organismName
																.equals(rLabOrg
																		.getMasterOrganismTbl()
																		.getOrganismDesc()))) {
													organismName = rLabOrg
															.getMasterOrganismTbl()
															.getOrganismDesc();
													PdfPCell n1M1 = new PdfPCell(
															new Paragraph(
																	"Susceptibility report for  : "
																			+ rLabOrg
																					.getMasterOrganismTbl()
																					.getOrganismDesc(),
																	FontFactory
																			.getFont(
																					"Calibri",
																					10,
																					Font.BOLD,
																					Color.BLACK)));
													n1M1.setColspan(3);
													n1M1.setBorder(PdfPCell.NO_BORDER);
													table1MI.addCell(n1M1);
													PdfPCell n1M1b = new PdfPCell();
													n1M1b.setColspan(3);
													n1M1b.setBorder(PdfPCell.NO_BORDER);
													table1MI.addCell(n1M1b);
													PdfPCell k1t = new PdfPCell(
															new Paragraph(
																	"Antibiotics",
																	FontFactory
																			.getFont(
																					"Calibri",
																					11,
																					Font.BOLD,
																					Color.BLACK)));
													PdfPCell k1tM = new PdfPCell(
															new Paragraph(
																	"Susceptibility",
																	FontFactory
																			.getFont(
																					"Calibri",
																					11,
																					Font.BOLD,
																					Color.BLACK)));
													PdfPCell k2t = new PdfPCell(
															new Paragraph(
																	"MIC Value (µg/ml)",
																	FontFactory
																			.getFont(
																					"Calibri",
																					11,
																					Font.BOLD,
																					Color.BLACK)));
													k1t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k1tM.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k2t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													table1MI.addCell(k1t);
													table1MI.addCell(k1tM);
													table1MI.addCell(k2t);
												}
												// added by varshini for result
												// dropdown
												PdfPCell n3M = null;
												if (rLabOrg.getResult() != null) {
													if (rLabOrg.getResult()
															.equalsIgnoreCase(
																	"S")) {
														n3M = new PdfPCell(
																new Paragraph(
																		"Sensitive",
																		FontFactory
																				.getFont(
																						"Calibri",
																						10,
																						Font.BOLD,
																						Color.BLACK)));
													} else if (rLabOrg
															.getResult()
															.equalsIgnoreCase(
																	"MS")) {
														n3M = new PdfPCell(
																new Paragraph(
																		"Moderately Sensitive",
																		FontFactory
																				.getFont(
																						"Calibri",
																						9,
																						Font.NORMAL,
																						Color.BLACK)));
													} else if (rLabOrg
															.getResult()
															.equalsIgnoreCase(
																	"R")) {
														n3M = new PdfPCell(
																new Paragraph(
																		"Resistant",
																		FontFactory
																				.getFont(
																						"Calibri",
																						9,
																						Font.NORMAL,
																						Color.BLACK)));
													}
												} // end

												PdfPCell n2M = new PdfPCell(
														new Paragraph(
																rLabOrg.getMasterAntibioticsTbl()
																		.getAntibioticsDesc(),
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));

												PdfPCell n4M = new PdfPCell(
														new Paragraph(
																rLabOrg.getMic(),
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));
												table1MI.addCell(n2M);
												table1MI.addCell(n3M);
												table1MI.addCell(n4M);
											}
											PdfPCell staticData1 = new PdfPCell(
													new Paragraph(
															"Test done by BD Phoenix/Kirby Bauer disc diffusion method ",
															FontFactory
																	.getFont(
																			"italic",
																			9,
																			Font.BOLD,
																			Color.BLACK)));
											staticData1.setColspan(3);
											staticData1
													.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData1
													.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData1);
											
											Paragraph a1M = new Paragraph();
											PdfPCell staticData3 = new PdfPCell(
													a1M);
											staticData3.setColspan(3);
											staticData3
													.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData3
													.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData3);

											Paragraph a1M2 = new Paragraph();
											PdfPCell staticData4 = new PdfPCell(
													a1M2);
											staticData4.setColspan(3);
											staticData4
													.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData4
													.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData4);

											Paragraph a1M3 = new Paragraph();
											PdfPCell staticData5 = new PdfPCell(
													a1M3);
											staticData5.setColspan(3);
											staticData5
													.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData5
													.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData5);
											labOrgList.clear();
										}
									}
									index++;
								}
								if (microCheck.equals("Micro")) {
									PdfPCell p12MH = new PdfPCell(table1MI);
									p12MH.setPadding(0);
									p12MH.setBorder(PdfPCell.NO_BORDER);
									p12MH.setBorderWidth(0f);
									htable.addCell(p12MH);

								} else {
									PdfPCell p12H = new PdfPCell(table1Head);
									p12H.disableBorderSide(Rectangle.LEFT);
									p12H.disableBorderSide(Rectangle.RIGHT);
									p12H.setBorderWidth(1f);
									htable.addCell(p12H);
									PdfPCell p12 = new PdfPCell(table1);
									p12.setPadding(5);
									p12.setBorderWidth(0f);
									htable.addCell(p12);
								}
								htable.setHeaderRows(2);

								float[] width = { 0.3f, 0.8f, 0.3f };
								PdfPTable table4 = new PdfPTable(width);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								PdfPCell tt = new PdfPCell(new Paragraph(""));
								tt.setColspan(3);
								tt.disableBorderSide(Rectangle.TOP);
								tt.disableBorderSide(Rectangle.LEFT);
								tt.disableBorderSide(Rectangle.RIGHT);
								tt.disableBorderSide(Rectangle.BOTTOM);
								table4.addCell(tt);
								if (machineName != null
										&& !machineName.equals("")) {
									PdfPCell j1g = new PdfPCell(new Paragraph(
											"This Test is Performed on "
													+ machineName,
											FontFactory.getFont("Calibri", 9,
													Font.BOLD, Color.BLACK)));
									j1g.setColspan(3);
									j1g.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1g);
								}
								if (finalRemarks != null && !finalRemarks.trim().equals("")) {
								    float[] widths = {0.22f, 0.78f};
								    PdfPTable interpretationTable = new PdfPTable(widths);
								    interpretationTable.setWidthPercentage(100f);
								    Paragraph label = new Paragraph("Interpretation",
								            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
								    PdfPCell labelCell = new PdfPCell(label);
								    labelCell.setBorder(Rectangle.BOX);
								    labelCell.setPadding(6f);
								    Paragraph value = new Paragraph(finalRemarks,
								            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
								    PdfPCell valueCell = new PdfPCell(value);
								    valueCell.setBorder(Rectangle.BOX);
								    valueCell.setPadding(6f);
								    interpretationTable.addCell(labelCell);
								    interpretationTable.addCell(valueCell);
								    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
								    wrapperCell.setBorder(PdfPCell.NO_BORDER);
								    wrapperCell.setColspan(3);
								    table4.addCell(wrapperCell);
								}else{
									  float[] widths = {0.22f, 0.78f};
									    PdfPTable interpretationTable = new PdfPTable(widths);
									    interpretationTable.setWidthPercentage(100f);
									    Paragraph label = new Paragraph("Interpretation",
									            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
									    PdfPCell labelCell = new PdfPCell(label);
									    labelCell.setBorder(Rectangle.BOX);
									    labelCell.setPadding(6f);
									    Paragraph value = new Paragraph(interpretation,
									            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
									    PdfPCell valueCell = new PdfPCell(value);
									    valueCell.setBorder(Rectangle.BOX);
									    valueCell.setPadding(6f);
									    interpretationTable.addCell(labelCell);
									    interpretationTable.addCell(valueCell);
									    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
									    wrapperCell.setBorder(PdfPCell.NO_BORDER);
									    wrapperCell.setColspan(3);
									    table4.addCell(wrapperCell);
								}
								// test
								PdfPCell p12L = new PdfPCell(table4);
								p12L.disableBorderSide(Rectangle.LEFT);
								p12L.disableBorderSide(Rectangle.RIGHT);
								p12L.disableBorderSide(Rectangle.BOTTOM);
								p12L.disableBorderSide(Rectangle.TOP);
								p12L.setLeading(0f, 0f);
								htable.addCell(p12L);

								// end of report department wise should come
								// that's way written here
								float[] wg = { 1f };
								PdfPTable gg = new PdfPTable(wg);
								gg.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(
										new Paragraph(
												"-----------: End of Report :------------",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								// document.add(s1);
								gg.addCell(sg);
								PdfPCell eor = new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								float[] widthsDR1 = { 0.9f, 0.1f };
								PdfPTable table41 = new PdfPTable(widthsDR1);
								table41.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table41.setWidthPercentage(100);
								float[] widthsDR2 = { 0.5f };
								PdfPTable table411 = new PdfPTable(widthsDR2);
								table411.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table411.setWidthPercentage(50);
								// NOTES
								PdfPCell NOTE1 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE1.setColspan(2);
								NOTE1.setBorder(PdfPCell.NO_BORDER);
								NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE1);
								PdfPCell NOTE3 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE3.setColspan(2);
								NOTE3.setBorder(PdfPCell.NO_BORDER);
								NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE3);
								PdfPCell NOTE2 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE2.setColspan(2);
								NOTE2.setBorder(PdfPCell.NO_BORDER);
								NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE2);
								PdfPCell NOTE4 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 9,
												Font.NORMAL, Color.BLACK)));
								NOTE4.setColspan(2);
								NOTE4.setBorder(PdfPCell.NO_BORDER);
								NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE4);
								PdfPCell NOTE5 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE5.setColspan(2);
								NOTE5.setBorder(PdfPCell.NO_BORDER);
								NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE5);
								PdfPCell NOTE6 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE6.setColspan(2);
								NOTE6.setBorder(PdfPCell.NO_BORDER);
								NOTE6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE6);
								PdfPCell NOTE7 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								NOTE7.setColspan(2);
								NOTE7.setBorder(PdfPCell.NO_BORDER);
								NOTE7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE7);
								PdfPCell NOTE8 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 9,
												Font.NORMAL, Color.BLACK)));
								NOTE8.setColspan(2);
								NOTE8.setBorder(PdfPCell.NO_BORDER);
								NOTE8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE8);
								PdfPCell NOTE9 = new PdfPCell(
										new Paragraph(
												"Note: Clinically correlate.Kindly discuss if necessary",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE9.setColspan(2);
								NOTE9.setBorder(PdfPCell.NO_BORDER);
								NOTE9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE9);
								PdfPCell NOTE10 = new PdfPCell(new Paragraph(
										"Typed By:" + recordedBy
												+ "; Checked By:" + checkedBy,
										FontFactory.getFont("Calibri", 7,
												Font.NORMAL, Color.BLACK)));
								NOTE10.setColspan(2);
								NOTE10.setBorder(PdfPCell.NO_BORDER);
								NOTE10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE10);
								PdfPCell NOTE11 = new PdfPCell(
										new Paragraph(
												"This report relates to the material submitted in the Lab",
												FontFactory.getFont("Calibri",
														8, Font.NORMAL,
														Color.BLACK)));
								NOTE11.setColspan(2);
								NOTE11.setBorder(PdfPCell.NO_BORDER);
								NOTE11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(NOTE11);
								PdfPCell NOTE12 = new PdfPCell(
										new Paragraph(
												"TEST MARKED WITH * ARE OUTSIDE THE ACCREDITED SCOPE OF THE LABORATORY",
												FontFactory.getFont("Calibri",
														9, Font.NORMAL,
														Color.BLACK)));
								NOTE12.setColspan(2);
								NOTE12.setBorder(PdfPCell.NO_BORDER);
								NOTE12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell("");
								PdfPCell n1GN1 = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n1GN1.setBorder(PdfPCell.NO_BORDER);
								n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(n1GN1);
								PdfPCell n21g = new PdfPCell(new Paragraph(
										"Dated : " + authorizedDate,
										FontFactory.getFont("Calibri", 8,
												Font.NORMAL, Color.BLACK)));
								n21g.setBorder(PdfPCell.NO_BORDER);
								n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table41.addCell("");
								PdfPCell n1GN = new PdfPCell(new Paragraph("",
										FontFactory.getFont("Calibri", 13,
												Font.BOLD, Color.BLACK)));
								n1GN.setBorder(PdfPCell.NO_BORDER);
								n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table41.addCell(n1GN);
								if (secLvlAuthSig != null
										&& secLvlAuthSig.length > 0) {
									Image qrimg = Image
											.getInstance(secLvlAuthSig);
									qrimg.scaleToFit(80, 70);
									qrimg.setAlignment(Image.ALIGN_LEFT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(85f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else {
									table41.addCell("");
								}
								final Properties imgProperty = new Properties();
								final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
								try {
									imgProperty.load(inStream);
				                }
				                catch (IOException e) {
				                    e.printStackTrace();
				                }
								final String imgPath = imgProperty.getProperty("imagePath3");
								final String patPath = imgPath;
				                File f = new File(patPath);
				                String imagepath = patPath+ "/EmpSignature_"+empCode+ ".png";
				                File f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpg";
				                f1 = new File(imagepath);
				                if(!f1.exists()) 
				                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpeg";
								if (hodSignature != null
										&& hodSignature.length > 0) {
									Image qrimg = Image
											.getInstance(hodSignature);
									qrimg.scaleToFit(90, 70);
									qrimg.setAlignment(Image.ALIGN_RIGHT);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(85f);
									n11HHImg.addElement(qrimg);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table41.addCell(n11HHImg);
								} else if(f1.exists()){
									Image qrimgH = Image.getInstance(imagepath);
									qrimgH.scaleToFit(90, 70);
									qrimgH.setAlignment(Image.ALIGN_CENTER);
									PdfPCell n11HHImg = new PdfPCell();
									n11HHImg.setBorder(PdfPCell.NO_BORDER);
									n11HHImg.setFixedHeight(50f);
									n11HHImg.setPaddingBottom(30);
									n11HHImg.addElement(qrimgH);
									n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									table411.addCell(n11HHImg);
								}else {
									table411.addCell("");
								}
								
								
								PdfPCell n1GN11 = null;
								PdfPCell n1GN12 = new PdfPCell();
								PdfPCell n1GN13 = new PdfPCell();

								if (secLvlAuthBy != null
										&& !secLvlAuthBy.equals("")) {
									n1GN11 = new PdfPCell(new Paragraph(
											secLvlAuthBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
								} else {
									n1GN11 = new PdfPCell(new Paragraph(
											authorizedBy, FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
									n1GN13 = new PdfPCell(new Paragraph("\n"));
									n1GN12 = new PdfPCell(new Paragraph(
											authDesig,
											FontFactory.getFont("Calibri", 13,
													Font.BOLD, Color.BLACK)));
								}
								if(f1.exists())
								n1GN11.setPaddingTop(30);
								n1GN11.setBorder(PdfPCell.NO_BORDER);
								n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n1GN11);
								/*n1GN13.setBorder(PdfPCell.NO_BORDER);
								n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table41.addCell(n1GN13);*/
								n1GN12.setBorder(PdfPCell.NO_BORDER);
								n1GN12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								table411.addCell(n1GN12);
								
								
								PdfPCell slrgn = new PdfPCell(new Paragraph(
										secAuthRegNum, FontFactory.getFont(
												"Calibri", 8, Font.NORMAL,
												Color.BLACK)));
								slrgn.setBorder(PdfPCell.NO_BORDER);
								slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table411.addCell(slrgn);
								PdfPCell slrgn1 = new PdfPCell(new Paragraph(
										regNum, FontFactory.getFont("Calibri",
												8, Font.NORMAL, Color.BLACK)));
								slrgn1.setBorder(PdfPCell.NO_BORDER);
								slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table411.addCell(slrgn1);
								// test 2
								PdfPCell p12LH = new PdfPCell(table41);
								p12LH.disableBorderSide(Rectangle.LEFT);
								p12LH.disableBorderSide(Rectangle.RIGHT);
								p12LH.disableBorderSide(Rectangle.BOTTOM);
								p12LH.disableBorderSide(Rectangle.TOP);
								p12LH.setLeading(0f, 0f);
								htable.addCell(p12LH);
								PdfPCell p12LH1 = new PdfPCell(table411);
								p12LH1.disableBorderSide(Rectangle.LEFT);
								p12LH1.disableBorderSide(Rectangle.RIGHT);
								p12LH1.disableBorderSide(Rectangle.BOTTOM);
								p12LH1.disableBorderSide(Rectangle.TOP);
								p12LH1.setLeading(0f, 0f);
								htable.addCell(p12LH1);

								if (!ammendum.equals("")) {
									float[] wg1 = { 1f };
									PdfPTable gg1 = new PdfPTable(wg1);
									gg1.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									gg1.setWidthPercentage(100);
									PdfPCell sgh = new PdfPCell(new Paragraph(
											"AMMENDUM", FontFactory.getFont(
													"Calibri", 13, Font.BOLD,
													Color.BLACK)));
									sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									sgh.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sgh);

									PdfPCell sg1 = new PdfPCell(new Paragraph(
											ammendum, FontFactory.getFont(
													"Calibri", 9, Font.NORMAL,
													Color.BLACK)));
									sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									sg1.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sg1);

									if (ammendBySig != null
											&& ammendBySig.length > 0) {
										Image qrimg = Image
												.getInstance(ammendBySig);
										qrimg.scaleToFit(80, 70);
										qrimg.setAlignment(Image.ALIGN_RIGHT);
										PdfPCell n11HHImg = new PdfPCell();
										n11HHImg.setBorder(PdfPCell.NO_BORDER);
										n11HHImg.setFixedHeight(85f);
										n11HHImg.addElement(qrimg);
										n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n11HHImg);
									} else {
										gg1.addCell("");
									}
									PdfPCell n21 = new PdfPCell(new Paragraph(
											ammendDate, FontFactory.getFont(
													"Calibri", 8, Font.NORMAL,
													Color.BLACK)));
									n21.setBorder(PdfPCell.NO_BORDER);
									n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n21);
									PdfPCell n1G = new PdfPCell(new Paragraph(
											ammendumBy, FontFactory.getFont(
													"Calibri", 12, Font.BOLD,
													Color.BLACK)));
									n1G.setBorder(PdfPCell.NO_BORDER);
									n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n1G);
									PdfPCell n111g = new PdfPCell(
											new Paragraph(ammendByDesig,
													FontFactory.getFont(
															"Calibri", 11,
															Font.BOLD,
															Color.BLACK)));
									n111g.setBorder(PdfPCell.NO_BORDER);
									n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n111g);
									PdfPCell slrg = new PdfPCell(new Paragraph(
											ammendByRegNum,
											FontFactory.getFont("Calibri", 8,
													Font.NORMAL, Color.BLACK)));
									slrg.setBorder(PdfPCell.NO_BORDER);
									slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(slrg);

									PdfPCell eor1 = new PdfPCell(gg1);
									eor1.setPadding(0);
									eor1.setBorderWidth(0f);
									htable.addCell(eor1);

								}

								list.clear();
							}
							document.add(htable);
						}
					//}
					deptList.clear();
				}

			}
			document.close();
			PdfReader reader = new PdfReader(str);
			String str1 = request.getRealPath("/") + "/Prints/"+random4Digits+"labPrint"+ patientId + "" + serRenId + "CHL" + ".pdf";
			PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(
					str1));
			PdfContentByte under = null;
			int totalPages = reader.getNumberOfPages();
			for (int page = 1; page <= totalPages; page++) {
				under = stamper.getUnderContent(page);
				String pageXofY = String.format("Page %d of %d", page,
						totalPages);
				Phrase explanation3 = new Phrase(pageXofY, new Font(Font.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				ColumnText.showTextAligned(under,com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500,70, 0);
			}
			reader.close();
			stamper.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printFormId", random4Digits+"labPrint" + patientId + ""+ serRenId + "CHL");
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}

	// directTestPrint
	public void directTestPrint(ArrayList<Integer> listObj, String patientId,
			String episodeId, String orderId, String barcodeId,
			String serRenId, String issuedTo, HttpServletRequest request,
			HttpServletResponse response, String directPrintlogoStatus) {
		
		try {
			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;
			ArrayList<LabResultMcTbl> list = null;
			ArrayList deptList = null;
			SimpleDateFormat sdfH = new SimpleDateFormat("dd/MM/yyyy hh:mm aa");
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
			com.lowagie.text.Document document = new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			String str = request.getRealPath("/");
			str = str + "/Prints/"+random4Digits+"labPrint" + patientId + "" + serRenId + ".pdf";
			File tmpDir = new File(str);
			boolean exists = tmpDir.exists();
			if (!exists){
				PdfWriter.getInstance(document, new FileOutputStream(str));
			}
			String microCheck	=	"";
			boolean fontForManualResult = true;
			String finalRemarks = "";
			String interpretation = "";
			String finalComments = "";
			document.open();
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
			if (!directPrintlogoStatus.equals("")	&& directPrintlogoStatus .equalsIgnoreCase("directPrintwithoutLogo")) {
			} else {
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

				Paragraph pa = new Paragraph(util.getHospitalFullName(),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 16,
								Font.BOLD, Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);

				Paragraph pa11 = new Paragraph(util.getStreetAddress(),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.NORMAL, Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);

				Paragraph pa12 = new Paragraph(util.getMainAddress(),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.NORMAL, Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);

				PdfPCell n1M1 = new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);
				n1M1.addElement(pa11);
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg11 = new PdfPCell();
				n11HHImg11.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg11);
				document.add(tableH);
				document.add(new Paragraph("\n"));
			}
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session
					.getAttribute("LoginDetails");
			Long printCount = 1l;
			int patCount = 0;
			if (listObj != null && listObj.size() > 0) {
				list = getDirectServiceList(listObj);
				float[] hwidths = { 1f };
				PdfPTable htable = new PdfPTable(hwidths);
				htable.getDefaultCell().setBorder(0);
				htable.getDefaultCell().setBorderWidth(0f);
				htable.setWidthPercentage(100);
				if (list != null && list.size() > 0) {

					int index = 1;
					String groupID = "";
					String authorizedBy = "";
					String empCode = "";
					String secLvlAuthBy = "";
					String checkedBy = "";
					String recordedBy = "";
					String hodName = "";
					String machineName = "";
					byte[] hodSignature = null;
					byte[] secLvlAuthSig = null;
					String authDesig = "";
					String secLvlAuthDesig = "";
					String regNum = "";
					String secAuthRegNum = "";
					String ammendum = "";
					String ammendumBy = "";
					String ammendByDesig = "";
					String ammendByRegNum = "";
					byte[] ammendBySig = null;
					String ammendDate = "";
					String drQualification = "";

					float[] widthgs = { 0.30f, 0.30f, 0.10f, 0.30f };
					PdfPTable table1 = new PdfPTable(widthgs);
					table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
					table1.setWidthPercentage(100);
					float[] widthgsMI = { 0.3f, 0.3f, 0.3f };
					PdfPTable table1MI = new PdfPTable(widthgsMI);
					table1MI.getDefaultCell().setBorder(
							Rectangle.BOX);
					table1MI.setWidthPercentage(100);

					float[] widthHead = { 0.55f, 0.3f, 0.15f, 0.25f, 0.15f };
					PdfPTable table1Head = new PdfPTable(widthHead);
					table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
					table1Head.setWidthPercentage(100);

						String groupSubHead = "";
					String groupSubHeadTemp = "";
					int i = 0;
					boolean nablLogoFlag = false;
					int img=0;
					for (LabResultMcTbl resultVO : list) {
						img=img+1;
						ArrayList<ParametersValueTbl> diag = null;
						String pId = "";
						String eId = "";
						String reportedDate = "";
						String pTitle = "";
						String dTitle = "";
						String fName = "";
						String mName = "";
						String lName = "";
						String patName = "";
						String age = "";
						String genderDesc = "";
						String genderSingleL = "";
						String resultType = "";
						String specimanType = "";
						String specimanTypeFianl = "";
						String consDr = "";
						String location = "";
						String bedName = "";
						String collectedDate = "";
						String receivedDate = "";
						Integer servicRenId = null;
						String category = "";
						String RefDoctor = "";

						if (index == 1) {
							if (resultVO.getPatientDetailsTbl() != null) {
								pId = resultVO.getPatientDetailsTbl()
										.getPatientId();
								if (resultVO.getPatientDetailsTbl()
										.getMasterTitleTbl() != null
										&& resultVO.getPatientDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									pTitle = resultVO.getPatientDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
								}
								if (resultVO.getPatientDetailsTbl()
										.getFirstName() != null) {
									fName = resultVO.getPatientDetailsTbl()
											.getFirstName();
									fName = Character.toUpperCase(fName
											.charAt(0)) + fName.substring(1);
								}
								if (resultVO.getPatientDetailsTbl()
										.getMiddleName() != null) {
									mName = resultVO.getPatientDetailsTbl()
											.getMiddleName();
								}
								if (resultVO.getPatientDetailsTbl()
										.getLastName() != null) {
									lName = resultVO.getPatientDetailsTbl()
											.getLastName();
								}
								patName = pTitle + " " + fName + " " + lName;
								if(mName!=null && !mName.equals(""))
									patName = pTitle + " " + fName + " " + mName + " " + lName;
								if (resultVO.getPatientDetailsTbl().getDob() != null) {
									String agefull = util
											.convertDatetoAge(sdfGlobal
													.format(resultVO
															.getPatientDetailsTbl()
															.getDob()));
									if (agefull != null && !agefull.equals("")
											&& agefull.contains("Y")) {
										String[] splited = agefull.split("Y");// Split
																				// the
																				// string
																				// by
																				// spaces
										if (splited.length > 0
												&& splited[0].trim() != null
												&& !splited[0].trim()
														.equals("")) {
											age = splited[0] + "Y";
										}
									} else {
										age = agefull;
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
									genderDesc = resultVO
											.getPatientDetailsTbl()
											.getMasterGenderTbl()
											.getGenderDesc();
									if (genderDesc.equalsIgnoreCase("Male")) {
										genderSingleL = "Male";
									} else {
										genderSingleL = "Female";
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterNationalityTbl() != null) {
								}

							}
							if (resultVO.getMachineName() != null) {
								machineName = resultVO.getMachineName();
							}
							if (resultVO.getGeneratedBy() != null) {
								checkedBy = resultVO.getGeneratedBy();
							}
							if (resultVO.getRecordedBy() != null) {
								recordedBy = resultVO.getRecordedBy();
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								authorizedBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
								empCode = resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl()
										.getEmpCode();
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								secLvlAuthBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getFinalComments() != null) {
								finalComments = resultVO
										.getFinalComments();
							}
							if (resultVO.getFinalRemarks() != null) {
							}
							if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
							}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
							}
							if (resultVO.getGeneratedDate() != null) {
							}
							if (resultVO.getSecondAuthTime() != null) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								secLvlAuthSig = resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getDesigation() != null) {
								secLvlAuthDesig = resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getDesigation();
							}

							// ammendum
							if (resultVO.getAmmendumResult() != null
									&& !resultVO.getAmmendumResult().equals("")) {
								ammendum = resultVO.getAmmendumResult();
							}
							if (resultVO.getAmmendumTime() != null) {
								ammendDate = sdfH.format(resultVO
										.getAmmendumTime());
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								ammendumBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getDesigation() != null) {
								ammendByDesig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getDesigation();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
								ammendByRegNum = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getEmpRegNum()
										.toString();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								ammendBySig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}

							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserGeneratedBy() != null) {
								if (resultVO
										.getUserProfilesTblByUserGeneratedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										checkedBy = Character
												.toUpperCase(checkedBy
														.charAt(0))
												+ checkedBy.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										checkedBy = checkedBy
												+ " "
												+ resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + checkedBy;
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getEmpCode() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl()
													.getDesigation() != null) {
									}
								}
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null) {
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getDigitalSignature() != null) {
										hodSignature = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDigitalSignature();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										hodName = Character.toUpperCase(hodName
												.charAt(0))
												+ hodName.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										hodName = hodName
												+ " "
												+ resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + hodName;
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getDesigation() != null) {
										authDesig = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDesigation();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getQualification() != null) {
									}
								}
							}

							if (resultVO.getEpisodeServiceRenderedTbl() != null) {
							}
							if (resultVO.getGeneratedTime() != null) {
								reportedDate = sdfH.format(resultVO
										.getGeneratedTime());

							}

							if (resultVO.getMasterTestTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl()
											.getMasterSpecimenSpTbl() != null) {
								specimanType = resultVO.getMasterTestTbl()
										.getMsMatServiceHeaderSpTbl()
										.getMasterSpecimenSpTbl()
										.getSpecimenSpDesc();
								if (!specimanTypeFianl.contains(specimanType)) {
									if (specimanTypeFianl.equals("")) {
										specimanTypeFianl = specimanType;
									} else {
										specimanTypeFianl = specimanTypeFianl
												+ "," + specimanType;
									}
								}
							}
							if (resultVO.getEpisodeDetailsTbl() != null) {
								eId = resultVO.getEpisodeDetailsTbl()
										.getEpisodeId();
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null) {
									consDr = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl().getFirstName()
											+ " "
											+ resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl()
													.getLastName();
								}
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									dTitle = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
									if (consDr != null && !consDr.equals("")) {
										consDr = dTitle + " " + consDr;
									}
								}

								if (resultVO.getEpisodeServiceRenderedTbl() != null
										&& resultVO
												.getEpisodeServiceRenderedTbl()
												.getGeneratedTime() != null) {
								}
							}
							// aded by sagr in directive prints
							if (resultVO.getEpisodeDetailsTbl() != null
									&& resultVO.getEpisodeDetailsTbl() != null) {
								RefDoctor = resultVO.getEpisodeDetailsTbl()
										.getRefDoctor();
							}
							/*if (resultVO.getEpisodeDetailsTbl()
									.getEmpDetailsTbl() != null) {
								RefDoctor = resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl().getFirstName()
										+ " "
										+ resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getLastName();
							}
							if (resultVO.getEpisodeDetailsTbl()
									.getEmpDetailsTbl() != null
									&& resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null
									&& resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl()
											.getMasterTitleTbl()
											.getTitleDesc() != null) {
								dTitle = resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl()
										.getMasterTitleTbl().getTitleDesc();
								if (RefDoctor != null && !RefDoctor.equals("")) {
									RefDoctor = dTitle + " " + consDr;
								}
							}*/
							if (!pId.equals("") && !eId.equals("")) {
								BookBedTbl bed = (BookBedTbl) util
										.getObjectWithTwoConditions(
												"BookBedTbl",
												"patientDetailsTbl.patientId",
												pId,
												"episodeDetailsTbl.episodeId",
												eId);
								if (bed != null) {
									if (bed.getMasterBedTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl()
													.getMasterFloorTbl() != null) {
										location = bed.getMasterBedTbl()
												.getNursingCategoryTbl()
												.getMasterFloorTbl()
												.getFloorDesc();
										bedName = bed.getMasterBedTbl()
												.getBedName();
									}
								}
								category = util.getPatientPayerType(pId, eId);
							}
							if (resultVO.getLabSampleMcTbl() != null) {
								collectedDate = sdfH.format(resultVO
										.getLabSampleMcTbl()
										.getTimeOfCollection());
							}
							if (resultVO.getLabSampleMcTbl() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null) {
								receivedDate = sdfH.format(resultVO
										.getLabSampleMcTbl().getDateOfAck());
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy()
									.getEmpDetailsTbl().getQualification() != null
									&& !resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getQualification().equals("")) {
								drQualification = resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getQualification();
							} else {
								drQualification = "";
							}

							if (nablLogoFlag && img==1) {
								// logo and address by Rahiman 
			 float[] widthsH1={1f};
       	        PdfPTable tableH1 = new PdfPTable(widthsH1);
       	     tableH1.getDefaultCell().setBorder(Rectangle.BOX);
       	  tableH1.setWidthPercentage(105);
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
       	    	tableH1.addCell(n11HHImg);
								document.add(tableH1);
								
							}
							//HOSPITAL LOGO
							else
							{
									// logo and address by Rahiman 
			 float[] widthsH2={1f};
       	        PdfPTable tableH2 = new PdfPTable(widthsH2);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH.scaleToFit(500, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(95f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH2.addCell(n11HHImg);
								//document.add(tableH2);
								htable.addCell(tableH2);
							}
							

							float[] widths = { 0.20f, 0.20f, 0.20f, 0.20f };
							PdfPTable table = new PdfPTable(widths);
							table.getDefaultCell().setBorder(Rectangle.BOX);
							table.setWidthPercentage(100);

							PdfPCell a1 = new PdfPCell(new Paragraph(
									"Patient Name", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell a2 = new PdfPCell(new Paragraph(" "
									+ patName, FontFactory.getFont("Calibri",
									11, Font.BOLD, Color.BLACK)));
							PdfPCell a3 = new PdfPCell(new Paragraph("Age/Sex",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell a4 = new PdfPCell(new Paragraph(" " + age
									+ " / " + genderSingleL,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							a1.disableBorderSide(Rectangle.BOX);
							a2.disableBorderSide(Rectangle.BOX);
							a3.disableBorderSide(Rectangle.BOX);
							a4.disableBorderSide(Rectangle.BOX);
							table.addCell(a1);
							table.addCell(a2);
							table.addCell(a3);
							table.addCell(a4);

							PdfPCell b1 = new PdfPCell(new Paragraph(
									"Patient ID", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell b2 = new PdfPCell(new Paragraph(" " + pId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell b3 = new PdfPCell(new Paragraph(
									"Episode ID", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell b4 = new PdfPCell(new Paragraph(" " + eId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							b1.disableBorderSide(Rectangle.BOX);
							b2.disableBorderSide(Rectangle.BOX);
							b3.disableBorderSide(Rectangle.BOX);
							b4.disableBorderSide(Rectangle.BOX);
							table.addCell(b1);
							table.addCell(b2);
							table.addCell(b3);
							table.addCell(b4);

							String epType = "IP,ER,DC";
							if (epType.contains(eId.substring(0, 2))) {
								PdfPCell c11 = new PdfPCell(new Paragraph(
										"Location", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c12 = new PdfPCell(new Paragraph(" "
										+ location,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell c13 = new PdfPCell(new Paragraph(
										"Bed No", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c14 = new PdfPCell(new Paragraph(" "
										+ bedName,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								c11.disableBorderSide(Rectangle.BOX);
								c12.disableBorderSide(Rectangle.BOX);
								c13.disableBorderSide(Rectangle.BOX);
								c14.disableBorderSide(Rectangle.BOX);
								table.addCell(c11);
								table.addCell(c12);
								table.addCell(c13);
								table.addCell(c14);
							}

							PdfPCell d2 = null;
							PdfPCell d1 = new PdfPCell(new Paragraph(
									"Ref.Doctor", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							if (consDr != null && !consDr.equals("")) {
								d2 = new PdfPCell(new Paragraph(
										" " + consDr, FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
							} else {
								d2 = new PdfPCell(new Paragraph(" " + "",
										FontFactory.getFont("Calibri", 11,
												Font.BOLD, Color.BLACK)));
							}
							PdfPCell d3 = new PdfPCell(new Paragraph(
									"Category", FontFactory.getFont("Calibri",
											11, Font.NORMAL, Color.BLACK)));
							PdfPCell d4 = new PdfPCell(new Paragraph(" "
									+ category, FontFactory.getFont("Calibri",
									11, Font.NORMAL, Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOX);
							d2.disableBorderSide(Rectangle.BOX);
							d3.disableBorderSide(Rectangle.BOX);
							d4.disableBorderSide(Rectangle.BOX);
							table.addCell(d1);
							table.addCell(d2);
							table.addCell(d3);
							table.addCell(d4);

							PdfPCell e1 = new PdfPCell(new Paragraph(
									"Sample Coll.On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e2 = new PdfPCell(new Paragraph(" "
									+ collectedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell e3 = new PdfPCell(new Paragraph(
									"Sample Received", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e4 = new PdfPCell(new Paragraph(" "
									+ receivedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							e1.disableBorderSide(Rectangle.BOX);
							e2.disableBorderSide(Rectangle.BOX);
							e3.disableBorderSide(Rectangle.BOX);
							e4.disableBorderSide(Rectangle.BOX);
							table.addCell(e1);
							table.addCell(e2);
							table.addCell(e3);
							table.addCell(e4);
							PdfPCell f1 = new PdfPCell(new Paragraph(
									"Reported On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell f2 = new PdfPCell(new Paragraph(" "
									+ reportedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell f3 = new PdfPCell(new Paragraph("",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell f4 = new PdfPCell(new Paragraph(" ",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							f1.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f3.disableBorderSide(Rectangle.BOX);
							f4.disableBorderSide(Rectangle.BOX);
							table.addCell(f1);
							table.addCell(f2);
							table.addCell(f3);
							table.addCell(f4);

							PdfPCell p1 = new PdfPCell(table);
							p1.setPadding(0);
							p1.setBorderWidth(1f);
							p1.setLeading(0f, 0f);
							htable.addCell(p1);

						}

						if (resultVO.getEpisodeServiceRenderedTbl() != null) {
							servicRenId = resultVO
									.getEpisodeServiceRenderedTbl()
									.getServiceRenderedId();
						}
						if (resultVO.getPrefixType() != null) {
						}
						if (resultVO.getPatientDetailsTbl() != null
								&& resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
							genderDesc = resultVO.getPatientDetailsTbl()
									.getMasterGenderTbl().getGenderDesc();
						}
						if (resultVO.getMasterTestParametersTbl() != null
								&& resultVO.getMasterTestParametersTbl()
										.getResultType() != null) {
							resultType = resultVO.getMasterTestParametersTbl()
									.getResultType();
						}

						if (resultVO.getPrintCount() != null
								&& resultVO.getPrintCount() > 0 && i == 0) {
							printCount = resultVO.getPrintCount() + 1;
						}
						if (i == 0) {
							ldao.updatePrintCount(printCount, servicRenId,
									issuedTo);
						}
						if (resultVO != null) { // Direct Test
							if (index == 1) {
								String deptname = "";
								String panelID = "";
								String materialDesc = null;
								if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
								    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
								}
								if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
								    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
								}
								if (materialDesc == null) {
								    materialDesc = "";
								}
								if (resultVO
										.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
										&& panelID.equals("")) {
									panelID = resultVO
											.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
											.getMaterialDesc();
								}
								String combinedText = "";
								if(materialDesc!=null && !materialDesc.equals(""))
									combinedText = ( materialDesc + " (" + deptname + ")");
								if(panelID!=null && !panelID.equals(""))
									combinedText = ( panelID + " (" + deptname + ")");
								else if(materialDesc==null || materialDesc.equals(""))
									combinedText = deptname;
								
								//String deptname=resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
								float[] wg	=	{1f};
								PdfPTable gg 		= 	new PdfPTable(wg);
								gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(new Paragraph(combinedText,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								gg.addCell(sg);
								PdfPCell eor =	new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								PdfPCell k1t = new PdfPCell(new Paragraph(
										"Test Name", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k1t.disableBorderSide(Rectangle.BOX);
								PdfPCell k2t = new PdfPCell(new Paragraph(
										"Results", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k2t.disableBorderSide(Rectangle.BOX);
								PdfPCell k3t = new PdfPCell(new Paragraph(
										"Units", FontFactory.getFont("Calibri",
												11, Font.BOLD, Color.BLACK)));
								k3t.disableBorderSide(Rectangle.BOX);
								PdfPCell k4t = new PdfPCell(new Paragraph(
										"Biological Ref.Intervals",
										FontFactory.getFont("Calibri", 11,
												Font.BOLD, Color.BLACK)));
								k4t.disableBorderSide(Rectangle.BOX);
								PdfPCell k11 = new PdfPCell(new Paragraph(""));
								PdfPCell k12 = new PdfPCell(new Paragraph(""));
								PdfPCell k13 = new PdfPCell(new Paragraph(""));
								PdfPCell k14 = new PdfPCell(new Paragraph(""));

								k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

								k11.disableBorderSide(Rectangle.BOX);
								k12.disableBorderSide(Rectangle.BOX);
								k13.disableBorderSide(Rectangle.BOX);
								k14.disableBorderSide(Rectangle.BOX);

								table1.addCell(k1t);
								table1.addCell(k2t);
								table1.addCell(k3t);
								table1.addCell(k4t);
								table1.addCell(k11);
								table1.addCell(k12);
								table1.addCell(k13);
								table1.addCell(k14);
							}
							Double val1 = 0.0d, val2 = 0.0d;
							if (resultVO.getFinalRemarks() != null) {
								finalRemarks = resultVO.getFinalRemarks();
							}
							if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
							}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
							}

							if (resultType.equalsIgnoreCase("Value")) {
								Session session2 = HibernateUtil
										.getSessionFactory().openSession();
								try {
									//session2.beginTransaction();
									diag = ldao
											.getParameterValues(
													resultVO.getMasterTestParametersTbl()
															.getTestParamId(),
													genderDesc,
													resultVO.getPatientDetailsTbl()
															.getDob(),
													session2,
													resultVO.getEpisodeServiceRenderedTbl()
															.getGeneratedDate());
									//session2.getTransaction().commit();
								} catch (Exception e) {
									util.printStackTraceMessage(e);
									log.error(e);
								} finally {
									if (session2.isOpen()) {
										session2.close();
									}
								}
								if (diag != null && diag.size() > 0) {
									float[] widthsDR = { 0.55f, 0.1f, 0.001f,
											0.55f };
									PdfPTable table12 = new PdfPTable(widthsDR);
									table12.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table12.setWidthPercentage(100);
									
									String testDesc = resultVO
											.getMasterTestTbl().getTestDesc();
									String remarks1 = resultVO
											.getFinalRemarks();
									String remarks2 = "";
									if (remarks1 != null
											&& !remarks1.equals("")) {
										remarks2 = remarks1;
									}
									if (resultVO.getMasterTestParametersTbl()
											.getNablValue() == 0) {
										testDesc = testDesc;
									}
									PdfPCell h1 = new PdfPCell(new Paragraph(
											testDesc, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h1.disableBorderSide(Rectangle.BOX);
									
									// sagar end
									String methodName = "";
									if (resultVO.getMasterTestTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl()
													.getMethodologySpDesc() != null) {
										methodName = resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc();
									}
									String sampleName = "";
									if (resultVO.getMasterTestTbl() != null
											&& resultVO.getMasterTestTbl()
													.getMasterSampleTypeTbl() != null) {
										sampleName = resultVO
												.getMasterTestTbl()
												.getMasterSampleTypeTbl()
												.getSampleTypeDesc();
									}

									PdfPCell h2 = null;

									//Double val1 = 0.0d, val2 = 0.0d;
									Iterator itd = diag.iterator();
									float[] widthsInner3 = { 1f };
									PdfPTable table3 = new PdfPTable(
											widthsInner3);
									table3.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table3.setWidthPercentage(100);
									
									while (itd.hasNext()) {
										ParametersValueTbl paramObj = (ParametersValueTbl) itd
												.next();
										/*if (paramObj.getPrefix() != null
												&& !paramObj.getPrefix()
														.equals("critical")) {*/

											if (paramObj.getValue1() != null) {
												val1 = paramObj.getValue1();
											}
											if (paramObj.getValue2() != null) {
												val2 = paramObj.getValue2();
											}
											String operator1 = "", operator2 = "", prefix = "", sufix = "";
											if (paramObj.getOperator3() != null) {
												operator1 = paramObj
														.getOperator3();
											}
											if (paramObj.getOperator4() != null) {
												operator2 = paramObj
														.getOperator4();
											}
											if (paramObj.getPrefixDesc() != null
													&& !paramObj
															.getPrefixDesc()
															.equals("")) {
												prefix = paramObj
														.getPrefixDesc();
											}
											if (paramObj.getSuffix() != null
													&& !paramObj.getSuffix().equals("")
													&& !paramObj.getSuffix().equals("NULL")) {
												sufix = paramObj.getSuffix();
											}
											Paragraph i2 = null;
											if (val2 > 0 && !val1.equals("")
													&& !val2.equals("")) {
												i2 = new Paragraph(prefix
														+ val1 + " - " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											} else if (val1 <= 0 && val2 > 0 && !val1.equals("")
													&& !val2.equals("")) {
												i2 = new Paragraph(prefix
														+ "0.0" + " - " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}else if (val1 > 0 && val2 <= 0){
												i2 = new Paragraph(prefix + val1,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}else if (val1 > 0 && val2 > 0 && !val1.equals("")
													&& !val2.equals("")){
												i2 = new Paragraph(prefix
														+ operator1 + val1
														+ " " + operator2
														+ val2 + sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}
											if(i2!=null)
											table3.addCell(i2);
											fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
									}
									if (resultVO.getManualResult() != null) {
										String text = resultVO.getManualResult();
										text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*,-]", "");
										
										/*boolean numeric = true;

								        try {
								            Double num = Double.parseDouble(text);
								        } catch (NumberFormatException e) {
								            numeric = false;
								        }

								        if(numeric) {
								        	if (fontForManualResult && Double.parseDouble(text) <= val1
													&& Double.parseDouble(text) >= val2) {
												h2 = new PdfPCell(new Paragraph(
														resultVO.getManualResult(),
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK)));
											} else {
												if(val1 != null && val2 != null && val1 > 0 && val2 > 0
														&& !val1.equals("") && !val2.equals("") ) {
													h2 = new PdfPCell(new Paragraph(
															resultVO.getManualResult(),
															FontFactory.getFont(
																	"Calibri", 10,
																	Font.BOLD,
																	Color.BLACK)));
												}else if(fontForManualResult){
													h2 = new PdfPCell(new Paragraph(
															resultVO.getManualResult(),
															FontFactory.getFont("Calibri",
																	10, Font.NORMAL,
																	Color.BLACK)));
												}
											}
								        }*/
										
										if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
												&& resultVO.getPrefixType()
														.equalsIgnoreCase("N")) {
											h2 = new PdfPCell(new Paragraph(
													resultVO.getManualResult(),
													FontFactory.getFont("Calibri", 10,
															Font.NORMAL, Color.BLACK)));
										}
										if(fontForManualResult) {
											h2 = new PdfPCell(
												new Paragraph(resultVO.getManualResult(),
													FontFactory.getFont("Calibri",10,
														Font.NORMAL,Color.BLACK)));
										}else {
											h2 = new PdfPCell(
												new Paragraph(resultVO.getManualResult(),
													FontFactory.getFont("Calibri",10,
														Font.BOLD,Color.BLACK)));
										}
										h2.disableBorderSide(Rectangle.BOX);
									}
									String resultUom = "";
									if (resultVO.getMasterTestParametersTbl() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getMasterUomSpTbl() != null) {
										resultUom = resultVO
												.getMasterTestParametersTbl()
												.getMasterUomSpTbl()
												.getUomSpDesc();
									}
									PdfPCell h3 = new PdfPCell(new Paragraph(
											resultUom, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h3.disableBorderSide(Rectangle.BOX);
									table1.addCell(h1);
									// table1.addCell(j1);
									table1.addCell(h2);
									table1.addCell(h3);
									table1.addCell(table3);
									//PdfPCell remarks = null;
									// modified by sagr for sample method and
									// remarks
									PdfPCell sample = null;
									PdfPCell meth1 = null;
									PdfPCell remarks = null;
									if (sampleName != null
											&& !sampleName.equalsIgnoreCase("")) {
										sample = new PdfPCell(new Paragraph(
												"" ,
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									} else {
										sample = new PdfPCell(new Paragraph("",
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									}
									if (methodName != null
											&& !methodName.equalsIgnoreCase("")) {
										meth1 = new PdfPCell(new Paragraph(
												"Method: " + methodName,
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									} else {
										meth1 = new PdfPCell(new Paragraph("",
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									}
									sample.setPaddingTop(0f);
									sample.disableBorderSide(Rectangle.BOX);
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(sample);
									table1.addCell(" ");
									table1.addCell(" ");
									
									diag.clear();
								} else {
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
								}
							} else if (resultType.equalsIgnoreCase("Fixed")) {
								float[] widthsDR = { 0.55f, 0.1f, 0.001f, 0.55f };
								PdfPTable table13 = new PdfPTable(widthsDR);
								table13.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table13.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl()
										.getTestDesc();
								if (resultVO.getMasterTestParametersTbl()
										.getNablValue() == 0) {
									testDesc = testDesc;
								}
								PdfPCell h1 = new PdfPCell(new Paragraph(
										testDesc, FontFactory.getFont(
												"Calibri", 10, Font.NORMAL,
												Color.BLACK)));
								h1.disableBorderSide(Rectangle.BOX);
								table1.addCell(h1);
								String methodName = "";
								
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								String sampleName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO.getMasterTestTbl()
												.getMasterSampleTypeTbl() != null) {
									sampleName = resultVO
											.getMasterTestTbl()
											.getMasterSampleTypeTbl()
											.getSampleTypeDesc();
								}
								
								PdfPCell h2 = null; // new PdfPCell(new
								if (resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
										&& resultVO.getPrefixType()
												.equalsIgnoreCase("N")) {
									h2 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								} else {
									if(val1 != null && val2 != null && val1 > 0 && val2 > 0
											&& !val1.equals("") && !val2.equals("")) {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.BOLD,
														Color.BLACK)));
									}else {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.NORMAL,
														Color.BLACK)));
									}
								}
								/*if(fontForManualResult) {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.NORMAL,Color.BLACK)));
								}else {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.BOLD,Color.BLACK)));
								}*/
								h2.disableBorderSide(Rectangle.BOX);
								table1.addCell(h2);
								table1.addCell("---");
								table1.addCell("---");

								/*if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									//meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
								}*/
								PdfPCell sample = null;
								PdfPCell meth1 = null;
								PdfPCell remarks = null;
								if (sampleName != null
										&& !sampleName.equalsIgnoreCase("")) {
									sample = new PdfPCell(new Paragraph(
											"",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									sample = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									meth1 = new PdfPCell(new Paragraph(
											"Method: " + methodName,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									meth1 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								sample.setPaddingTop(0f);
								sample.disableBorderSide(Rectangle.BOX);
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(sample);
								table1.addCell(" ");
								table1.addCell(" ");
							} else {
								float[] widthsDR = { 0.7f, 0.45f, 0.15f, 0.15f };
								PdfPTable table4 = new PdfPTable(widthsDR);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl()
										.getTestDesc();
								if (resultVO.getMasterTestParametersTbl()
										.getNablValue() == 0) {
									testDesc = testDesc;
								}
								PdfPCell n1 = new PdfPCell(new Paragraph(
										testDesc, FontFactory.getFont(
												"Calibri", 10, Font.NORMAL,
												Color.BLACK)));
								n1.disableBorderSide(Rectangle.BOX);
								table1.addCell(n1);
								String methodName = "";
								
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								String sampleName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO.getMasterTestTbl()
												.getMasterSampleTypeTbl() != null) {
									sampleName = resultVO
											.getMasterTestTbl()
											.getMasterSampleTypeTbl()
											.getSampleTypeDesc();
								}
								
								PdfPCell n2 = null;
								if (resultVO.getManualResult() != null) {
									Document  manualResult = Jsoup.parse(resultVO.getManualResult());
									n2 = new PdfPCell(new Paragraph(manualResult.text(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));

								} else {
									n2 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								}
								// n2.setColspan(3);
								if (n2 != null) {
									n2.disableBorderSide(Rectangle.BOX);
								}
								table1.addCell(n2);
								table1.addCell(" ");
								table1.addCell(" ");
								/*if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									//meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
								}*/
								PdfPCell sample = null;
								PdfPCell meth1 = null;
								PdfPCell remarks = null;
								if (sampleName != null
										&& !sampleName.equalsIgnoreCase("")) {
									sample = new PdfPCell(new Paragraph(
											"" ,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									sample = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									meth1 = new PdfPCell(new Paragraph(
											"Method: " + methodName,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									meth1 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								sample.setPaddingTop(0f);
								sample.disableBorderSide(Rectangle.BOX);
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(sample);
								table1.addCell(" ");
								table1.addCell(" ");
								
							}
							
							if (resultVO != null && resultVO.getMicrocheck() != null && (byte) resultVO.getMicrocheck() == 1) {
								
								ArrayList<LabOrganResultTbl> labOrgList = util
										.tableDetailsOrderById(
												"LabOrganResultTbl",
												"labResultMcTbl.resultId",
												resultVO.getResultId()
														.toString(),
												"masterOrganismTbl.organismId");
									microCheck	=	"Micro";
								if (labOrgList != null
										&& labOrgList.size() > 0) {
									Iterator itLab = labOrgList
											.iterator();
									int orgIntCount = 1;
									String organismName = "";
									while (itLab.hasNext()) {
										LabOrganResultTbl rLabOrg = (LabOrganResultTbl) itLab
												.next();
										if (organismName.equals("")
												|| (!organismName
														.equals("") && !organismName
														.equals(rLabOrg
																.getMasterOrganismTbl()
																.getOrganismDesc()))) {
											organismName = rLabOrg
													.getMasterOrganismTbl()
													.getOrganismDesc();
											PdfPCell n1M1 = new PdfPCell(
													new Paragraph(
															"Susceptibility report for  : "
																	+ rLabOrg
																			.getMasterOrganismTbl()
																			.getOrganismDesc(),
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.BOLD,
																			Color.BLACK)));
											n1M1.setColspan(3);
											n1M1.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(n1M1);
											PdfPCell n1M1b = new PdfPCell();
											n1M1b.setColspan(3);
											n1M1b.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(n1M1b);
											PdfPCell k1t = new PdfPCell(
													new Paragraph(
															"Antibiotics",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											PdfPCell k1tM = new PdfPCell(
													new Paragraph(
															"Susceptibility",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											PdfPCell k2t = new PdfPCell(
													new Paragraph(
															"MIC Value (µg/ml)",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k1t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											k1tM.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											k2t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											table1MI.addCell(k1t);
											table1MI.addCell(k1tM);
											table1MI.addCell(k2t);
										}
										// added by varshini for result
										// dropdown
										PdfPCell n3M = null;
										if (rLabOrg.getResult() != null) {
											if (rLabOrg.getResult()
													.equalsIgnoreCase(
															"S")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Sensitive",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
											} else if (rLabOrg
													.getResult()
													.equalsIgnoreCase(
															"MS")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Moderately Sensitive",
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));
											} else if (rLabOrg
													.getResult()
													.equalsIgnoreCase(
															"R")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Resistant",
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));
											}
										} // end

										PdfPCell n2M = new PdfPCell(
												new Paragraph(
														rLabOrg.getMasterAntibioticsTbl()
																.getAntibioticsDesc(),
														FontFactory
																.getFont(
																		"Calibri",
																		9,
																		Font.NORMAL,
																		Color.BLACK)));

										PdfPCell n4M = new PdfPCell(
												new Paragraph(
														rLabOrg.getMic(),
														FontFactory
																.getFont(
																		"Calibri",
																		9,
																		Font.NORMAL,
																		Color.BLACK)));
										if(n2M != null)
											table1MI.addCell(n2M);
										else
											table1MI.addCell("");
										if(n3M != null)
											table1MI.addCell(n3M);
										else
											table1MI.addCell("");
										if(n4M != null)
											table1MI.addCell(n4M);
										else
											table1MI.addCell("");
									}
									PdfPCell staticData1 = new PdfPCell(
											new Paragraph(
													"Test done by BD Phoenix/Kirby Bauer disc diffusion method ",
													FontFactory
															.getFont(
																	"italic",
																	9,
																	Font.BOLD,
																	Color.BLACK)));
									staticData1.setColspan(3);
									staticData1
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData1
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData1);
									
									Paragraph a1M = new Paragraph();
									PdfPCell staticData3 = new PdfPCell(
											a1M);
									staticData3.setColspan(3);
									staticData3
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData3
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData3);

									Paragraph a1M2 = new Paragraph();
									PdfPCell staticData4 = new PdfPCell(
											a1M2);
									staticData4.setColspan(3);
									staticData4
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData4
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData4);

									Paragraph a1M3 = new Paragraph();
									PdfPCell staticData5 = new PdfPCell(
											a1M3);
									staticData5.setColspan(3);
									staticData5
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData5
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData5);
									labOrgList.clear();
								}
							}
							index++;
						}
					}
					// For
					PdfPCell p12H = new PdfPCell(table1Head);
					p12H.disableBorderSide(Rectangle.LEFT);
					p12H.disableBorderSide(Rectangle.RIGHT);
					p12H.setBorderWidth(0f);
					htable.addCell(p12H);

					PdfPCell p12 = new PdfPCell(table1);
					p12.setPadding(4);
					p12.setBorderWidth(0f);
					htable.addCell(p12);

					htable.setHeaderRows(2);

					float[] width = { 0.3f, 0.8f, 0.3f };
					PdfPTable table4 = new PdfPTable(width);
					table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table4.setWidthPercentage(100);
					PdfPCell tt = new PdfPCell(new Paragraph(""));
					tt.setColspan(3);
					tt.disableBorderSide(Rectangle.TOP);
					tt.disableBorderSide(Rectangle.LEFT);
					tt.disableBorderSide(Rectangle.RIGHT);
					tt.disableBorderSide(Rectangle.BOTTOM);
					table4.addCell(tt);
					if (microCheck.equals("Micro")) {
						PdfPCell p12MH = new PdfPCell(table1MI);
						p12MH.setPadding(0);
						p12MH.setBorder(PdfPCell.NO_BORDER);
						p12MH.setBorderWidth(0f);
						htable.addCell(p12MH);
					}
					if (machineName != null && !machineName.equals("")) {
						PdfPCell j1g = new PdfPCell(new Paragraph(
								"This Test is Performed on " + machineName,
								FontFactory.getFont("Calibri", 9, Font.BOLD,
										Color.BLACK)));
						j1g.setColspan(3);
						j1g.setBorder(PdfPCell.NO_BORDER);
						table4.addCell(j1g);
					}
					
					if (finalRemarks != null && !finalRemarks.trim().equals("")) {
					    float[] widths = {0.22f, 0.78f};
					    PdfPTable interpretationTable = new PdfPTable(widths);
					    interpretationTable.setWidthPercentage(100f);
					    Paragraph label = new Paragraph("Interpretation",
					            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
					    PdfPCell labelCell = new PdfPCell(label);
					    labelCell.setBorder(Rectangle.BOX);
					    labelCell.setPadding(6f);
					    Paragraph value = new Paragraph(finalRemarks,
					            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
					    PdfPCell valueCell = new PdfPCell(value);
					    valueCell.setBorder(Rectangle.BOX);
					    valueCell.setPadding(6f);
					    interpretationTable.addCell(labelCell);
					    interpretationTable.addCell(valueCell);
					    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
					    wrapperCell.setBorder(PdfPCell.NO_BORDER);
					    wrapperCell.setColspan(3);
					    table4.addCell(wrapperCell);
					}else{
						  float[] widths = {0.22f, 0.78f};
						    PdfPTable interpretationTable = new PdfPTable(widths);
						    interpretationTable.setWidthPercentage(100f);
						    Paragraph label = new Paragraph("Interpretation",
						            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
						    PdfPCell labelCell = new PdfPCell(label);
						    labelCell.setBorder(Rectangle.BOX);
						    labelCell.setPadding(6f);
						    Paragraph value = new Paragraph(interpretation,
						            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
						    PdfPCell valueCell = new PdfPCell(value);
						    valueCell.setBorder(Rectangle.BOX);
						    valueCell.setPadding(6f);
						    interpretationTable.addCell(labelCell);
						    interpretationTable.addCell(valueCell);
						    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
						    wrapperCell.setBorder(PdfPCell.NO_BORDER);
						    wrapperCell.setColspan(3);
						    table4.addCell(wrapperCell);
					}
					if (finalComments != null && !finalComments.trim().equals("")) {
					    Paragraph label = new Paragraph("Comments :", 
					        FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
					    Paragraph value = new Paragraph(finalComments,
					        FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
					    value.setIndentationLeft(55f); 
					    PdfPCell labelCell = new PdfPCell(label);
					    labelCell.setBorder(PdfPCell.NO_BORDER);
					    labelCell.setVerticalAlignment(Element.ALIGN_TOP);
					    labelCell.setPadding(6f);
					    PdfPCell valueCell = new PdfPCell(value);
					    valueCell.setBorder(PdfPCell.NO_BORDER);
					    valueCell.setPadding(6f);
					    PdfPTable commentsTable = new PdfPTable(new float[] {0.22f, 0.78f});
					    commentsTable.setWidthPercentage(100f);
					    commentsTable.addCell(labelCell);
					    commentsTable.addCell(valueCell);
					    PdfPCell wrapperCell = new PdfPCell(commentsTable);
					    wrapperCell.setBorder(PdfPCell.NO_BORDER);
					    wrapperCell.setColspan(3);
					    table4.addCell(wrapperCell);
					}
					// test
					PdfPCell p12L = new PdfPCell(table4);
					p12L.disableBorderSide(Rectangle.LEFT);
					p12L.disableBorderSide(Rectangle.RIGHT);
					p12L.disableBorderSide(Rectangle.BOTTOM);
					p12L.disableBorderSide(Rectangle.TOP);
					p12L.setLeading(0f, 0f);
					htable.addCell(p12L);

					// end of report department wise should come that's way
					// written here
					float[] wg = { 1f };
					PdfPTable gg = new PdfPTable(wg);
					gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					gg.setWidthPercentage(100);
					PdfPCell sg = new PdfPCell(new Paragraph(
							"-----------: End of Report :------------",
							FontFactory.getFont("Calibri", 9, Font.NORMAL,
									Color.BLACK)));
					sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					sg.disableBorderSide(Rectangle.BOX);
					gg.addCell(sg);
					PdfPCell eor = new PdfPCell(gg);
					eor.setPadding(0);
					eor.setBorderWidth(0f);
					htable.addCell(eor);

					float[] widthsDR1 = { 0.9f, 0.1f };
					PdfPTable table41 = new PdfPTable(widthsDR1);
					table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table41.setWidthPercentage(100);
					float[] widthsDR2 = { 0.5f };
					PdfPTable table411 = new PdfPTable(widthsDR2);
					table411.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table411.setWidthPercentage(50);
					// NOTES
					PdfPCell NOTE1 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					NOTE1.setColspan(2);
					NOTE1.setBorder(PdfPCell.NO_BORDER);
					NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE1);
					PdfPCell NOTE3 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 7, Font.NORMAL,
									Color.BLACK)));
					NOTE3.setColspan(2);
					NOTE3.setBorder(PdfPCell.NO_BORDER);
					NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE3);
					PdfPCell NOTE2 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					NOTE2.setColspan(2);
					NOTE2.setBorder(PdfPCell.NO_BORDER);
					NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE2);
					PdfPCell NOTE4 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 9, Font.NORMAL,
									Color.BLACK)));
					NOTE4.setColspan(2);
					NOTE4.setBorder(PdfPCell.NO_BORDER);
					NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE4);
					PdfPCell NOTE5 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					NOTE5.setColspan(2);
					NOTE5.setBorder(PdfPCell.NO_BORDER);
					NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE5);
					PdfPCell NOTE6 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 7, Font.NORMAL,
									Color.BLACK)));
					NOTE6.setColspan(2);
					NOTE6.setBorder(PdfPCell.NO_BORDER);
					NOTE6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE6);
					PdfPCell NOTE7 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					NOTE7.setColspan(2);
					NOTE7.setBorder(PdfPCell.NO_BORDER);
					NOTE7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE7);
					PdfPCell NOTE8 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 9, Font.NORMAL,
									Color.BLACK)));
					NOTE8.setColspan(2);
					NOTE8.setBorder(PdfPCell.NO_BORDER);
					NOTE8.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE8);
					PdfPCell NOTE9 = new PdfPCell(
							new Paragraph(
									"Note: Clinically correlate.Kindly discuss if necessary",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE9.setColspan(2);
					NOTE9.setBorder(PdfPCell.NO_BORDER);
					NOTE9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE9);
					PdfPCell NOTE10 = new PdfPCell(new Paragraph("Typed By:"
							+ recordedBy + ";     Checked By:" + checkedBy,
							FontFactory.getFont("Calibri", 7, Font.NORMAL,
									Color.BLACK)));
					NOTE10.setColspan(2);
					NOTE10.setBorder(PdfPCell.NO_BORDER);
					NOTE10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE10);
					PdfPCell NOTE11 = new PdfPCell(
							new Paragraph(
									"This report relates to the material submitted in the Lab",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE11.setColspan(2);
					NOTE11.setBorder(PdfPCell.NO_BORDER);
					NOTE11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE11);
					PdfPCell NOTE12 = new PdfPCell(
							new Paragraph(
									"TEST MARKED WITH * ARE OUTSIDE THE ACCREDITED SCOPE OF THE LABORATORY",
									FontFactory.getFont("Calibri", 9,
											Font.NORMAL, Color.BLACK)));
					NOTE12.setColspan(2);
					NOTE12.setBorder(PdfPCell.NO_BORDER);
					NOTE12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(" ");
					PdfPCell n1GN1 = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					n1GN1.setBorder(PdfPCell.NO_BORDER);
					n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(n1GN1);
					PdfPCell n21g = new PdfPCell(new Paragraph("",
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					n21g.setBorder(PdfPCell.NO_BORDER);
					n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n21g);
					
					// added by sagar for sign
					if (secLvlAuthSig != null && secLvlAuthSig.length > 0) {
						Image qrimg = Image.getInstance(secLvlAuthSig);
						qrimg.scaleToFit(60, 70);
						qrimg.setAlignment(Image.ALIGN_LEFT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(85f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n11HHImg);
					} else {
						table41.addCell("");
					}
					final Properties imgProperty = new Properties();
					final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					try {
						imgProperty.load(inStream);
	                }
	                catch (IOException e) {
	                    e.printStackTrace();
	                }
					final String imgPath = imgProperty.getProperty("imagePath3");
					final String patPath = imgPath;
	                File f = new File(patPath);
	                String imagepath = patPath+ "/EmpSignature_"+empCode+ ".png";
	                File f1 = new File(imagepath);
	                if(!f1.exists()) 
	                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpg";
	                f1 = new File(imagepath);
	                if(!f1.exists()) 
	                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpeg";
					if (hodSignature != null && hodSignature.length > 0) {
						Image qrimg = Image.getInstance(hodSignature);
						qrimg.scaleToFit(90, 70);
						qrimg.setAlignment(Image.ALIGN_RIGHT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(50f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n11HHImg);
					} else if(f1.exists()){
						Image qrimgH = Image.getInstance(imagepath);
						qrimgH.scaleToFit(90, 70);
						qrimgH.setAlignment(Image.ALIGN_CENTER);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(50f);
						n11HHImg.setPaddingBottom(30);
						n11HHImg.addElement(qrimgH);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(n11HHImg);
					}else {
						table41.addCell("");
					}
					PdfPCell n1GN13 = new PdfPCell(new Paragraph("\n"));
					n1GN13.setBorder(PdfPCell.NO_BORDER);
					n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n1GN13);
					PdfPCell n1GN = null;
					PdfPCell n1GN12 = new PdfPCell();
					PdfPCell n1GN14 = new PdfPCell();
					if (secLvlAuthBy != null && !secLvlAuthBy.equals("")) {
						n1GN = new PdfPCell(new Paragraph(secLvlAuthBy,
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
					} else {
						n1GN = new PdfPCell(new Paragraph(authorizedBy,
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN14 = new PdfPCell(new Paragraph("\n"));
						n1GN12 = new PdfPCell(new Paragraph(drQualification,
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
					}
					if(f1.exists())
						n1GN.setPaddingTop(30);
					n1GN.setBorder(PdfPCell.NO_BORDER);
					n1GN.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(n1GN);
					/*if(drQualification != null && !drQualification.equals("")) {
					n1GN14.setBorder(PdfPCell.NO_BORDER);
					n1GN14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(n1GN14);
					}*/
					n1GN12.setBorder(PdfPCell.NO_BORDER);
					n1GN12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(n1GN12);

					PdfPCell n111gn = new PdfPCell(new Paragraph(
							secLvlAuthDesig, FontFactory.getFont("Calibri", 12,
									Font.BOLD, Color.BLACK)));
					n111gn.setBorder(PdfPCell.NO_BORDER);
					n111gn.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(n111gn);
					PdfPCell n111gn1 = new PdfPCell(new Paragraph(authDesig,
							FontFactory.getFont("Calibri", 12, Font.BOLD,
									Color.BLACK)));
					n111gn1.setBorder(PdfPCell.NO_BORDER);
					n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(n111gn1);
					PdfPCell slrgn = new PdfPCell(new Paragraph(secAuthRegNum,
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					slrgn.setBorder(PdfPCell.NO_BORDER);
					slrgn.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(slrgn);
					PdfPCell slrgn1 = new PdfPCell(new Paragraph(regNum,
							FontFactory.getFont("Calibri", 8, Font.NORMAL,
									Color.BLACK)));
					slrgn1.setBorder(PdfPCell.NO_BORDER);
					slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table411.addCell(slrgn1);
					// test 2
					PdfPCell p12LH = new PdfPCell(table41);
					p12LH.disableBorderSide(Rectangle.LEFT);
					p12LH.disableBorderSide(Rectangle.RIGHT);
					p12LH.disableBorderSide(Rectangle.BOTTOM);
					p12LH.disableBorderSide(Rectangle.TOP);
					p12LH.setLeading(0f, 0f);
					htable.addCell(p12LH);
					PdfPCell p12LH1 = new PdfPCell(table411);
					p12LH1.setPaddingLeft(300f);
					p12LH1.setFixedHeight(200f);
					p12LH1.disableBorderSide(Rectangle.LEFT);
					p12LH1.disableBorderSide(Rectangle.RIGHT);
					p12LH1.disableBorderSide(Rectangle.BOTTOM);
					p12LH1.disableBorderSide(Rectangle.TOP);
					htable.addCell(p12LH1);

					if (!ammendum.equals("")) {
						float[] wg1 = { 1f };
						PdfPTable gg1 = new PdfPTable(wg1);
						gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						gg1.setWidthPercentage(100);
						PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						sgh.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sgh);

						PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,
								FontFactory.getFont("Calibri", 9, Font.NORMAL,
										Color.BLACK)));
						sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						sg1.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sg1);

						if (ammendBySig != null && ammendBySig.length > 0) {
							Image qrimg = Image.getInstance(ammendBySig);
							qrimg.scaleToFit(80, 70);
							qrimg.setAlignment(Image.ALIGN_RIGHT);
							PdfPCell n11HHImg = new PdfPCell();
							n11HHImg.setBorder(PdfPCell.NO_BORDER);
							n11HHImg.setFixedHeight(85f);
							n11HHImg.addElement(qrimg);
							n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							gg1.addCell(n11HHImg);
						} else {
							gg1.addCell("");
						}
						PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						n21.setBorder(PdfPCell.NO_BORDER);
						n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n21);
						PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,
								FontFactory.getFont("Calibri", 12, Font.BOLD,
										Color.BLACK)));
						n1G.setBorder(PdfPCell.NO_BORDER);
						n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1G);
						PdfPCell n111g = new PdfPCell(new Paragraph(
								ammendByDesig, FontFactory.getFont("Calibri",
										11, Font.BOLD, Color.BLACK)));
						n111g.setBorder(PdfPCell.NO_BORDER);
						n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n111g);
						PdfPCell slrg = new PdfPCell(new Paragraph(
								ammendByRegNum, FontFactory.getFont("Calibri",
										8, Font.NORMAL, Color.BLACK)));
						slrg.setBorder(PdfPCell.NO_BORDER);
						slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(slrg);

						PdfPCell eor1 = new PdfPCell(gg1);
						eor1.setPadding(0);
						eor1.setBorderWidth(0f);
						htable.addCell(eor1);

						Paragraph pa = new Paragraph(util.getHospitalFullName()
								+ "PVT. LTD", FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 16, Font.BOLD,
								Color.BLACK));
						pa.setAlignment(Element.ALIGN_CENTER);

						Paragraph pa11 = new Paragraph(util.getStreetAddress(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
										Font.NORMAL, Color.BLACK));
						pa11.setAlignment(Element.ALIGN_CENTER);

						Paragraph pa12 = new Paragraph(util.getMainAddress(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
										Font.NORMAL, Color.BLACK));
						pa12.setAlignment(Element.ALIGN_CENTER);

						PdfPCell n1M11 = new PdfPCell();
						n1M11.setBorder(PdfPCell.NO_BORDER);
						n1M11.addElement(pa);
						n1M11.addElement(pa11);
						n1M11.addElement(pa12);
						tableH.addCell(n1M11);
						PdfPCell n11HHImg2 = new PdfPCell();
						n11HHImg2.setBorder(PdfPCell.NO_BORDER);
						tableH.addCell(n11HHImg2);
						document.add(tableH);
					}
					list.clear();
				}// if list
				document.add(htable);

			}// main list
			document.close();
			PdfReader reader = new PdfReader(str);
			String str1 = request.getRealPath("/") + "/Prints/"+random4Digits+"labPrint"
					+ patientId + "" + serRenId + "CHL" + ".pdf";
			PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(
					str1));
			PdfContentByte under = null;
			int totalPages = reader.getNumberOfPages();
			for (int page = 1; page <= totalPages; page++) {
				under = stamper.getUnderContent(page);
				String pageXofY = String.format("Page %d of %d", page,
						totalPages);
				Phrase explanation3 = new Phrase(pageXofY, new Font(
						Font.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				ColumnText.showTextAligned(under,
						com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500,
						70, 0);
			}
			reader.close();
			stamper.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printFormId", random4Digits+"labPrint" + patientId + ""
					+ serRenId + "CHL");
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}

	// Direct services
	public ArrayList getDirectServiceList(ArrayList<Integer> listSer) {
		ArrayList<LabResultMcTbl> list = null;
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if (listSer != null && listSer.size() > 0) {
				StringBuffer queryBuf = new StringBuffer(
						"from LabResultMcTbl e where e.episodeServiceRenderedTbl.serviceRenderedId in (:groupIds)");
				list = (ArrayList<LabResultMcTbl>) session
						.createQuery(queryBuf.toString())
						.setParameterList("groupIds", listSer).list();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public void directTestPrintPreview(ArrayList<Integer> listObj,
			String patientId, String episodeId, String orderId,
			String barcodeId, String serRenId, String issuedTo,
			HttpServletRequest request, HttpServletResponse response) {
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		boolean fontForManualResult = true;
		
		try {
			ArrayList<LabResultMcTbl> list = null;
			SimpleDateFormat sdfH = new SimpleDateFormat("dd/MM/yyyy hh:mm aa");
			com.lowagie.text.Document document = new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			String str = request.getRealPath("/");
			str = str + "/Prints/"+random4Digits+"+labPrint" + patientId + "" + serRenId + ".pdf";
			FileOutputStream ouputstream1 = new FileOutputStream(str);
			PdfWriter.getInstance(document, ouputstream1);
			document.open();
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session
					.getAttribute("LoginDetails");
			int patCount = 0;
			boolean critical = false;
			String microCheck	=	"";
			ArrayList<String> critList = new ArrayList<String>();
			if (listObj != null && listObj.size() > 0) {
				list = getDirectServiceList(listObj);
				float[] hwidths = { 1f };
				PdfPTable htable = new PdfPTable(hwidths);
				htable.getDefaultCell().setBorder(0);
				htable.getDefaultCell().setBorderWidth(0f);
				htable.setWidthPercentage(100);
				if (list != null && list.size() > 0) {
					try {
						LabResultMcTbl lr = (LabResultMcTbl) list.get(0);
						if (lr.getEpisodeServiceRenderedTbl()
								.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId().equals("PA0023")
								&& list.size() >= 8) {
							double tot = 0.0;
							for (int t = 4; t <= 8; t++) {
								LabResultMcTbl lrm = (LabResultMcTbl) list
										.get(t);
								if (lrm.getManualResult() != null
										&& !lrm.getManualResult()
												.equalsIgnoreCase("")) {
									String text = lrm.getManualResult();
									text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*]", "");
									tot = tot
											+ Double.parseDouble(text);
								}
							}
							if (tot < 50) {
								critical = true;
								critList.add("PA0589");
								critList.add("PA0590");
								critList.add("PA0591");
								critList.add("PA0592");
								critList.add("PA0593");
							}
						}
					} catch (Exception e) {
						util.printStackTraceMessage(e);
						log.error(e);
					}
					int index = 1;
					int jTest = 1;
					String groupID = "";
					String authorizedBy = "";
					String empCode = "";
					String secLvlAuthBy = "";
					String checkedBy = "";
					String recordedBy = "";
					String authorizedDate = "";
					String hodName = "";
					String machineName = "";
					byte[] hodSignature = null;
					byte[] secLvlAuthSig = null;
					String authDesig = "";
					String regNum = "";
					String secAuthRegNum = "";
					String ammendum = "";
					String ammendumBy = "";
					String ammendByDesig = "";
					String ammendByRegNum = "";
					byte[] ammendBySig = null;
					String ammendDate = "";
					String finalRemarks = "";
					String finalComments = "";
					String interpretation  = "";
					String drQualification = "";

					float[] widthgs = { 0.35f, 0.25f, 0.15f, 0.25f };
					PdfPTable table1 = new PdfPTable(widthgs);
					table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
					table1.setWidthPercentage(100);
					
					float[] widthgsMI = { 0.3f, 0.3f, 0.3f };
					PdfPTable table1MI = new PdfPTable(widthgsMI);
					table1MI.getDefaultCell().setBorder(
							Rectangle.BOX);
					table1MI.setWidthPercentage(100);

					String groupSubHead = "";
					String groupSubHeadTemp = "";
					int i = 0;
					String testtemp = "";
					String man = "";
					String temp = "";
					boolean nablLogoFlag = false;
					
					for (LabResultMcTbl resultVO : list) {
						String matTestId = resultVO.getMasterTestTbl()
								.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId();
						ArrayList<ParametersValueTbl> diag = null;
						String pId = "";
						String eId = "";
						String uniqueID = "";
						String reportedDate = "";
						String pTitle = "";
						String dTitle = "";
						String fName = "";
						String mName = "";
						String lName = "";
						String patName = "";
						String testResult = "";
						String age = "";
						String genderDesc = "";
						String genderSingleL = "";
						String resultType = "";
						String specimanType = "";
						String specimanTypeFianl = "";
						String consDr = "";
						String location = "";
						String bedName = "";
						String collectedDate = "";
						String receivedDate = "";
						String category = "";

						if (index == 1) {
							if (resultVO.getPatientDetailsTbl() != null) {
								pId = resultVO.getPatientDetailsTbl()
										.getPatientId();
								if (resultVO.getPatientDetailsTbl()
										.getMasterTitleTbl() != null
										&& resultVO.getPatientDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									pTitle = resultVO.getPatientDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
								}
								if (resultVO.getPatientDetailsTbl()
										.getFirstName() != null) {
									fName = resultVO.getPatientDetailsTbl()
											.getFirstName();
									fName = Character.toUpperCase(fName
											.charAt(0)) + fName.substring(1);
								}
								if (resultVO.getPatientDetailsTbl()
										.getMiddleName() != null) {
									mName = resultVO.getPatientDetailsTbl()
											.getMiddleName();
								}
								if (resultVO.getPatientDetailsTbl()
										.getLastName() != null) {
									lName = resultVO.getPatientDetailsTbl()
											.getLastName();
								}
								patName = pTitle + " " + fName + " " + lName;
								if(mName!=null && !mName.equals(""))
									patName = pTitle + " " + fName + " " + mName + " " + lName;
								if (resultVO.getPatientDetailsTbl().getDob() != null) {
									String agefull = util
											.convertDatetoAge(sdfGlobal
													.format(resultVO
															.getPatientDetailsTbl()
															.getDob()));
									if (agefull != null && !agefull.equals("")
											&& agefull.contains("Y")) {
										String[] splited = agefull.split("Y");// Split
																				// the
																				// string
																				// by
																				// spaces
										if (splited.length > 0
												&& splited[0].trim() != null
												&& !splited[0].trim()
														.equals("")) {
											age = splited[0] + "Y";
										}
									} else {
										age = agefull;
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
									genderDesc = resultVO
											.getPatientDetailsTbl()
											.getMasterGenderTbl()
											.getGenderDesc();
									if (genderDesc.equalsIgnoreCase("Male")) {
										genderSingleL = "Male";
									} else {
										genderSingleL = "Female";
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterNationalityTbl() != null) {
								}

							}
							if (resultVO.getMachineName() != null) {
								machineName = resultVO.getMachineName();
							}
							if (resultVO.getGeneratedBy() != null) {
								checkedBy = resultVO.getGeneratedBy();
							}
							if (resultVO.getRecordedBy() != null) {
								recordedBy = resultVO.getRecordedBy();
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								authorizedBy = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
								empCode = resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl()
										.getEmpCode();
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")
									&& !resultVO.getSecondAuthBy().equals("")) {
								secLvlAuthBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getFinalComments() != null) {
								finalComments = resultVO
										.getFinalComments();
							}
							if (resultVO.getFinalRemarks() != null) {
								finalRemarks = resultVO.getFinalRemarks();
							}
							if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation()!=null){
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getInterpretation();
							}else if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation()!=null) {
								interpretation = resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getInterpretation();
							}

							if (resultVO.getSecondAuthTime() != null
									&& !resultVO.getSecondAuthBy().equals("")) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO.getAuthorization() != null
									&& resultVO.getAuthorization() == 1l
									&& !resultVO.getSecondAuthBy().equals("")
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								secLvlAuthSig = resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getDesigation() != null) {
							}

							// ammendum
							if (resultVO.getAmmendumResult() != null
									&& !resultVO.getAmmendumResult().equals("")) {
								ammendum = resultVO.getAmmendumResult();
							}
							if (resultVO.getAmmendumTime() != null) {
								ammendDate = sdfH.format(resultVO
										.getAmmendumTime());
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								ammendumBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getDesigation() != null) {
								ammendByDesig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getDesigation();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
								ammendByRegNum = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getEmpRegNum()
										.toString();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								ammendBySig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}

							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserGeneratedBy() != null) {
								if (resultVO
										.getUserProfilesTblByUserGeneratedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										checkedBy = Character
												.toUpperCase(checkedBy
														.charAt(0))
												+ checkedBy.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										checkedBy = checkedBy
												+ " "
												+ resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + checkedBy;
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getEmpCode() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl()
													.getDesigation() != null) {
									}
								}
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO.getAuthorization() != null
									&& resultVO.getAuthorization() == 1l) {
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getDigitalSignature() != null) {
										hodSignature = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDigitalSignature();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										hodName = Character.toUpperCase(hodName
												.charAt(0))
												+ hodName.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										hodName = hodName
												+ " "
												+ resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + hodName;
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getDesigation() != null) {
										authDesig = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDesigation();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getQualification() != null) {
									}
								}
							}
							if (resultVO.getGeneratedTime() != null) {
								reportedDate = sdfH.format(resultVO
										.getGeneratedTime());
							}

							if (resultVO.getMasterTestTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl()
											.getMasterSpecimenSpTbl() != null) {
								specimanType = resultVO.getMasterTestTbl()
										.getMsMatServiceHeaderSpTbl()
										.getMasterSpecimenSpTbl()
										.getSpecimenSpDesc();
								if (!specimanTypeFianl.contains(specimanType)) {
									if (specimanTypeFianl.equals("")) {
										specimanTypeFianl = specimanType;
									} else {
										specimanTypeFianl = specimanTypeFianl
												+ "," + specimanType;
									}
								}
							}
							if (resultVO.getEpisodeDetailsTbl() != null) {
								eId = resultVO.getEpisodeDetailsTbl()
										.getEpisodeId();
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null) {
									consDr = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl().getFirstName()
											+ " "
											+ resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl()
													.getLastName();
								}
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									dTitle = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
									if (consDr != null && !consDr.equals("")) {
										consDr = dTitle + " " + consDr;
									}
								}

								if (resultVO.getEpisodeServiceRenderedTbl() != null
										&& resultVO
												.getEpisodeServiceRenderedTbl()
												.getGeneratedTime() != null) {
								}
							}
							if (!pId.equals("") && !eId.equals("")) {
								BookBedTbl bed = (BookBedTbl) util
										.getObjectWithTwoConditions(
												"BookBedTbl",
												"patientDetailsTbl.patientId",
												pId,
												"episodeDetailsTbl.episodeId",
												eId);
								if (bed != null) {
									if (bed.getMasterBedTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl()
													.getMasterFloorTbl() != null) {
										location = bed.getMasterBedTbl()
												.getNursingCategoryTbl()
												.getMasterFloorTbl()
												.getFloorDesc();
										bedName = bed.getMasterBedTbl()
												.getBedName();
									}
								}
								category = util.getPatientPayerType(pId, eId);
							}
							if (resultVO.getLabSampleMcTbl() != null) {
								collectedDate = sdfH.format(resultVO
										.getLabSampleMcTbl()
										.getTimeOfCollection());
							}
							if (resultVO.getLabSampleMcTbl() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null) {
								receivedDate = sdfH.format(resultVO
										.getLabSampleMcTbl().getDateOfAck());
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy()!=null && resultVO.getUserProfilesTblByUserAuthorizedBy()
									.getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAuthorizedBy()
									.getEmpDetailsTbl().getQualification() != null
									&& !resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getQualification().equals("")) {
								drQualification = resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getQualification();
							} else {
								drQualification = "";
							}

							if (nablLogoFlag) {
								Image qrimg = Image.getInstance(request
										.getRealPath("/")
										+ "/images/NABL_LOGO_NEW.jpg");
								float[] widths11 = { 0.35f };
								PdfPTable table5 = new PdfPTable(widths11);
								table5.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								qrimg.scaleToFit(80, 70);
								qrimg.setAlignment(Image.ALIGN_LEFT);
								PdfPCell n11HHImg = new PdfPCell();
								n11HHImg.setBorder(PdfPCell.NO_BORDER);
								n11HHImg.addElement(qrimg);
								table5.addCell(n11HHImg);
								// document.add(table5);
								PdfPCell z1 = new PdfPCell(table5);
								z1.setPadding(0);
								z1.setBorderWidth(0f);
								z1.setLeading(0f, 0f);
								z1.disableBorderSide(Rectangle.LEFT);
								z1.disableBorderSide(Rectangle.RIGHT);
								z1.disableBorderSide(Rectangle.BOTTOM);
								z1.disableBorderSide(Rectangle.TOP);
								htable.addCell(z1);
							}
							float[] widths = { 0.20f, 0.20f, 0.20f, 0.20f };
							PdfPTable table = new PdfPTable(widths);
							table.getDefaultCell().setBorder(Rectangle.BOX);
							table.setWidthPercentage(100);

							if (!uniqueID.equals("")) {
								PdfPCell f1 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f2 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f3 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f4 = new PdfPCell(new Paragraph(""
										+ uniqueID,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								f1.disableBorderSide(Rectangle.BOX);
								f2.disableBorderSide(Rectangle.BOX);
								f3.disableBorderSide(Rectangle.BOX);
								f4.disableBorderSide(Rectangle.BOX);
								table.addCell(f1);
								table.addCell(f2);
								table.addCell(f3);
								table.addCell(f4);
							}

							PdfPCell a1 = new PdfPCell(new Paragraph(
									"Patient Name", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell a2 = new PdfPCell(new Paragraph(" "
									+ patName, FontFactory.getFont("Calibri",
									11, Font.BOLD, Color.BLACK)));
							PdfPCell a3 = new PdfPCell(new Paragraph("Age/Sex",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell a4 = new PdfPCell(new Paragraph(" " + age
									+ " / " + genderSingleL,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							a1.disableBorderSide(Rectangle.BOX);
							a2.disableBorderSide(Rectangle.BOX);
							a3.disableBorderSide(Rectangle.BOX);
							a4.disableBorderSide(Rectangle.BOX);
							table.addCell(a1);
							table.addCell(a2);
							table.addCell(a3);
							table.addCell(a4);

							PdfPCell b1 = new PdfPCell(new Paragraph(
									"Patient ID", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell b2 = new PdfPCell(new Paragraph(" " + pId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell b3 = new PdfPCell(new Paragraph(
									"Visit ID", FontFactory.getFont("Calibri",
											11, Font.NORMAL, Color.BLACK)));
							PdfPCell b4 = new PdfPCell(new Paragraph(" " + eId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							b1.disableBorderSide(Rectangle.BOX);
							b2.disableBorderSide(Rectangle.BOX);
							b3.disableBorderSide(Rectangle.BOX);
							b4.disableBorderSide(Rectangle.BOX);
							table.addCell(b1);
							table.addCell(b2);
							table.addCell(b3);
							table.addCell(b4);

							String epType = "IP,ER,DC";
							if (epType.contains(eId.substring(0, 2))) {
								PdfPCell c11 = new PdfPCell(new Paragraph(
										"Location", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c12 = new PdfPCell(new Paragraph(" "
										+ location,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell c13 = new PdfPCell(new Paragraph(
										"Bed No", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c14 = new PdfPCell(new Paragraph(" "
										+ bedName,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								c11.disableBorderSide(Rectangle.BOX);
								c12.disableBorderSide(Rectangle.BOX);
								c13.disableBorderSide(Rectangle.BOX);
								c14.disableBorderSide(Rectangle.BOX);
								table.addCell(c11);
								table.addCell(c12);
								table.addCell(c13);
								table.addCell(c14);
							}

							PdfPCell d1 = new PdfPCell(new Paragraph(
									"Ref.Doctor", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell d2 = new PdfPCell(new Paragraph(" "
									+ consDr, FontFactory.getFont("Calibri",
									11, Font.BOLD, Color.BLACK)));
							PdfPCell d3 = new PdfPCell(new Paragraph(
									"Category", FontFactory.getFont("Calibri",
											11, Font.NORMAL, Color.BLACK)));
							PdfPCell d4 = new PdfPCell(new Paragraph(" "
									+ category, FontFactory.getFont("Calibri",
									11, Font.NORMAL, Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOX);
							d2.disableBorderSide(Rectangle.BOX);
							d3.disableBorderSide(Rectangle.BOX);
							d4.disableBorderSide(Rectangle.BOX);
							table.addCell(d1);
							table.addCell(d2);
							table.addCell(d3);
							table.addCell(d4);

							PdfPCell e1 = new PdfPCell(new Paragraph(
									"Sample Coll.On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e2 = new PdfPCell(new Paragraph(" "
									+ collectedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell e3 = new PdfPCell(new Paragraph(
									"Sample Received", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e4 = new PdfPCell(new Paragraph(" "
									+ receivedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							e1.disableBorderSide(Rectangle.BOX);
							e2.disableBorderSide(Rectangle.BOX);
							e3.disableBorderSide(Rectangle.BOX);
							e4.disableBorderSide(Rectangle.BOX);
							table.addCell(e1);
							table.addCell(e2);
							table.addCell(e3);
							table.addCell(e4);
							PdfPCell f1 = new PdfPCell(new Paragraph(
									"Reported On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell f2 = new PdfPCell(new Paragraph(" "
									+ reportedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell f3 = new PdfPCell(new Paragraph("",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell f4 = new PdfPCell(new Paragraph(" ",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							f1.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f3.disableBorderSide(Rectangle.BOX);
							f4.disableBorderSide(Rectangle.BOX);
							table.addCell(f1);
							table.addCell(f2);
							table.addCell(f3);
							table.addCell(f4);

							PdfPCell p1 = new PdfPCell(table);
							p1.setPadding(0);
							p1.setBorderWidth(1f);
							p1.setLeading(0f, 0f);
							htable.addCell(p1);
						}

						if (resultVO.getEpisodeServiceRenderedTbl() != null) {
						}
						if (resultVO.getPrefixType() != null) {
							testResult = resultVO.getPrefixType();
						}
						if (resultVO.getPatientDetailsTbl() != null
								&& resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
							genderDesc = resultVO.getPatientDetailsTbl()
									.getMasterGenderTbl().getGenderDesc();
						}
						if (resultVO.getMasterTestParametersTbl() != null
								&& resultVO.getMasterTestParametersTbl()
										.getResultType() != null) {
							resultType = resultVO.getMasterTestParametersTbl()
									.getResultType();
						}

						/*if (resultVO
								.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
								&& groupID.equals("")) {
							groupID = resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
									.getMaterialServiceSpId();
							PdfPCell k2g = new PdfPCell(
									new Paragraph(
											""
													+ resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMaterialDesc(),
											FontFactory.getFont("Calibri", 12,
													Font.BOLD, Color.BLACK)));
							k2g.setColspan(5);
							k2g.setBorder(PdfPCell.NO_BORDER);
							k2g.disableBorderSide(Rectangle.BOX);
							k2g.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							table1.addCell(k2g);
							if (resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
									&& resultVO
											.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
											.getMasterMethodologySpTbl() != null
									&& resultVO
											.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc() != null) {
							}
						}*/

						if (resultVO != null) { // Direct Test
							if (index == 1) {
								String deptname = "";
								String panelID = "";
								String materialDesc = null;
								if (resultVO != null && resultVO.getEpisodeServiceRenderedTbl() != null && resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl() != null) {
								    deptname = resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
								}
								if (resultVO != null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null) {
								    materialDesc = resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
								}
								if (materialDesc == null) {
								    materialDesc = "";
								}
								if (resultVO
										.getMsMatServiceHeaderSpTblByMaterialPanelSpId() != null
										&& panelID.equals("")) {
									panelID = resultVO
											.getMsMatServiceHeaderSpTblByMaterialPanelSpId()
											.getMaterialDesc();
								}
								String combinedText = "";
								if(materialDesc!=null && !materialDesc.equals(""))
									combinedText = ( materialDesc + " (" + deptname + ")");
								if(panelID!=null && !panelID.equals(""))
									combinedText = ( panelID + " (" + deptname + ")");
								else if(materialDesc==null || materialDesc.equals(""))
									combinedText = deptname;
								
								//String deptname=resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
								float[] wg	=	{1f};
								PdfPTable gg 		= 	new PdfPTable(wg);
								gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(new Paragraph(combinedText,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								gg.addCell(sg);
								PdfPCell eor =	new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								PdfPCell k1t = new PdfPCell(new Paragraph(
										"Test Name", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k1t.disableBorderSide(Rectangle.BOX);
								PdfPCell k2t = new PdfPCell(new Paragraph(
										"Results", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k2t.disableBorderSide(Rectangle.BOX);
								PdfPCell k3t = new PdfPCell(new Paragraph(
										"Units", FontFactory.getFont("Calibri",
												11, Font.BOLD, Color.BLACK)));
								k3t.disableBorderSide(Rectangle.BOX);
								PdfPCell k4t = new PdfPCell(new Paragraph(
										"Ref.Range", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k4t.disableBorderSide(Rectangle.BOX);
								k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(k1t);
								table1.addCell(k2t);
								table1.addCell(k3t);
								table1.addCell(k4t);
							}
							if (resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
									&& resultVO.getMasterTestTbl() != null) {
								groupSubHead = ldao
										.getGroupSubHeading(
												resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
														.getMaterialServiceSpId(),
												resultVO.getMasterTestTbl()
														.getTestId());
							}
							if (groupSubHead != null) {
								if (groupSubHead.equals("")
										|| groupSubHeadTemp
												.equalsIgnoreCase(groupSubHead)) {
									groupSubHeadTemp = groupSubHead;
									if (groupSubHead.equals("")) {
										PdfPCell k1tgg = new PdfPCell(
												new Paragraph(groupSubHead,
														FontFactory.getFont(
																"Calibri", 10,
																Font.BOLD,
																Color.BLACK)));
										k1tgg.setColspan(4);
										k1tgg.disableBorderSide(Rectangle.BOX);

										table1.addCell(k1tgg);
									}
								} else {
									groupSubHeadTemp = groupSubHead;
									PdfPCell k1tg = new PdfPCell(new Paragraph(
											groupSubHead, FontFactory.getFont(
													"Calibri", 10, Font.BOLD,
													Color.BLACK)));
									k1tg.setColspan(4);
									k1tg.disableBorderSide(Rectangle.BOX);

									table1.addCell(k1tg);
								}
							} else {
								groupSubHead = "";
								groupSubHeadTemp = "";
							}

							if (resultType.equalsIgnoreCase("Value")) {
								Session session2 = HibernateUtil
										.getSessionFactory().openSession();
								try {
									//session2.beginTransaction();
									diag = ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
									//session2.getTransaction().commit();
								} catch (Exception e) {
									util.printStackTraceMessage(e);
									log.error(e);
								} finally {
									if (session2.isOpen()) {
										session2.close();
									}
								}
								if (diag != null && diag.size() > 0) {
									float[] widthsDR = { 0.55f, 0.12f, 0.28f,
											0.15f };
									PdfPTable table12 = new PdfPTable(widthsDR);
									table12.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table12.setWidthPercentage(100);

									String testDesc = resultVO
											.getMasterTestTbl().getTestDesc();
									if (resultVO.getMasterTestParametersTbl()
											.getNablValue() == 0) {
										testDesc = testDesc;
									}
									PdfPCell h1 = new PdfPCell(new Paragraph(
											testDesc, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h1.disableBorderSide(Rectangle.BOX);
									String methodName = "";
									if (resultVO.getMasterTestTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl()
													.getMethodologySpDesc() != null) {
										methodName = resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc();
									}
									String sampleName = "";
									if (resultVO.getMasterTestTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterSampleTypeTbl() != null) {
										sampleName = resultVO
												.getMasterTestTbl()
												.getMasterSampleTypeTbl()
												.getSampleTypeDesc();
									}

									PdfPCell h2 = null;
									if (resultVO.getManualResult() != null  && resultVO.getPrefixType() != null 
											&& resultVO.getPrefixType()
													.equalsIgnoreCase("N")) {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.NORMAL,
														Color.BLACK)));
									} else {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.BOLD,
														Color.BLACK)));
									}
									float[] widthsInner3 = { 1f };
									PdfPTable table3 = new PdfPTable(
											widthsInner3);
									table3.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table3.setWidthPercentage(100);
									Iterator itd = diag.iterator();
									while (itd.hasNext()) {
										ParametersValueTbl paramObj = (ParametersValueTbl) itd
												.next();
										/*if (paramObj.getPrefix() != null
												&& !paramObj.getPrefix()
														.equals("critical")) {*/
										Double val1 = 0.0d, val2 = 0.0d;
											
											if (paramObj.getValue1() != null) {
												if (testtemp
														.equalsIgnoreCase("No of cells counted")
														&& temp.length() <= 50) {
													val1 = 0d;
												} else {
													val1 = paramObj.getValue1();
												}
											}
											if (paramObj.getValue2() != null) {
												if (testtemp
														.equalsIgnoreCase("No of cells counted")
														&& temp.length() <= 50) {
													val2 = 0d;
												} else {
													val2 = paramObj.getValue2();
												}
											}
											if (resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
													&& resultVO.getPrefixType()
															.equalsIgnoreCase("N")) {
												h2 = new PdfPCell(new Paragraph(
														resultVO.getManualResult(),
														FontFactory.getFont("Calibri",
																10, Font.NORMAL,
																Color.BLACK)));
											} else {
												if(paramObj.getValue1() != null && paramObj.getValue2() != null
														&& !paramObj.getValue1().equals("") && !paramObj.getValue2().equals("")) {
													h2 = new PdfPCell(new Paragraph(
															resultVO.getManualResult(),
															FontFactory.getFont("Calibri",
																	10, Font.BOLD,
																	Color.BLACK)));
												}else {
													h2 = new PdfPCell(new Paragraph(
															resultVO.getManualResult(),
															FontFactory.getFont("Calibri",
																	10, Font.NORMAL,
																	Color.BLACK)));
												}
											}
											String prefix = "", sufix = "";
											if (paramObj.getPrefixDesc() != null
													&& !paramObj
															.getPrefixDesc()
															.equals("")) {
												prefix = paramObj
														.getPrefixDesc();
											}
											if (paramObj.getSuffix() != null
													&& !paramObj.getSuffix().equals("")
													&& !paramObj.getSuffix().equals("NULL")) {
												sufix = paramObj.getSuffix();
											}
											Paragraph i2 = null;
											if (val2 > 0 && !val1.equals("")
													&& !val2.equals("")) {
												i2 = new Paragraph(prefix
														+ val1 + " - " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											} else if (val1 <= 0 && val2 > 0 && !val1.equals("")
													&& !val2.equals("")) {
												i2 = new Paragraph(prefix
														+ "0.0" + " - " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}else if (val1 > 0 && val2 <= 0){
												i2 = new Paragraph(prefix + val1,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}else if (val1 > 0 && val2 > 0 && !val1.equals("")
													&& !val2.equals("")){
												i2 = new Paragraph(prefix
														+ val1 + " " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											}

											if(i2!=null)
											table3.addCell(i2);
											if (resultVO.getManualResult() != null) {
												if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
														&& resultVO.getPrefixType()
																.equalsIgnoreCase("N")) {
													h2 = new PdfPCell(new Paragraph(
															resultVO.getManualResult(),
															FontFactory.getFont("Calibri",
																	10, Font.NORMAL,
																	Color.BLACK)));
												} else {
													if(paramObj.getValue1() != null && paramObj.getValue2() != null
															&& !paramObj.getValue1().equals("") && !paramObj.getValue2().equals("")) {
														h2 = new PdfPCell(new Paragraph(
																resultVO.getManualResult(),
																FontFactory.getFont("Calibri",
																		10, Font.BOLD,
																		Color.BLACK)));
													}else if(fontForManualResult){
														h2 = new PdfPCell(new Paragraph(
																resultVO.getManualResult(),
																FontFactory.getFont("Calibri",
																		10, Font.NORMAL,
																		Color.BLACK)));
													}
												}
												
												fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
												if(fontForManualResult) {
													h2 = new PdfPCell(
														new Paragraph(resultVO.getManualResult(),
															FontFactory.getFont("Calibri",10,
																Font.NORMAL,Color.BLACK)));
												}else {
													h2 = new PdfPCell(
														new Paragraph(resultVO.getManualResult(),
															FontFactory.getFont("Calibri",10,
																Font.BOLD,Color.BLACK)));
												}
												h2.disableBorderSide(Rectangle.BOX);
											}
											
									}
									
									h2.disableBorderSide(Rectangle.BOX);
									String resultUom = "";
									if (resultVO.getMasterTestParametersTbl() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getMasterUomSpTbl() != null) {
										resultUom = resultVO
												.getMasterTestParametersTbl()
												.getMasterUomSpTbl()
												.getUomSpDesc();
									}
									PdfPCell h3 = new PdfPCell(new Paragraph(
											resultUom, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h3.disableBorderSide(Rectangle.BOX);
									//Iterator itd = diag.iterator();
									/*float[] widthsInner3 = { 1f };
									PdfPTable table3 = new PdfPTable(
											widthsInner3);*/
									/*table3.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table3.setWidthPercentage(100);*/
									if (resultVO.getManualResult() != null
											&& !resultVO.getManualResult()
													.equalsIgnoreCase("")) {
										man = resultVO.getManualResult();
									} else {
										man = "";
									}
									if (testDesc
											.equalsIgnoreCase("No of cells counted")) {
										testtemp = testDesc;
										temp = man;
									}
									table1.addCell(h1);
									table1.addCell(h2);
									if (critical
											&& critList.contains(matTestId)) {
										table1.addCell(" ");
										table1.addCell(" ");
									} else {
										table1.addCell(h3);
										table1.addCell(table3);
									}

									/*if (methodName != null
											&& !methodName.equalsIgnoreCase("")) {
										PdfPCell meth1 = new PdfPCell(
												new Paragraph("Method:    "
														+ methodName,
														FontFactory.getFont(
																"Calibri", 10,
																Font.ITALIC,
																Color.BLACK)));
										meth1.setPaddingTop(0f);
										meth1.disableBorderSide(Rectangle.BOX);
										table1.addCell(meth1);
										table1.addCell(" ");
										table1.addCell(" ");
										table1.addCell(" ");
									}*/
									
									/*if (methodName != null
											&& !methodName
													.equalsIgnoreCase("")) {
										PdfPCell meth11 = new PdfPCell(
												new Paragraph(
														"Method:    "
																+ methodName,
														FontFactory
																.getFont(
																		"Calibri",
																		10,
																		Font.ITALIC,
																		Color.BLACK)));
										meth11.setPaddingTop(0f);
										meth11.disableBorderSide(Rectangle.BOX);
										table1.addCell(meth11);
									}
									if (sampleName != null
											&& !sampleName
													.equalsIgnoreCase("")) {
										PdfPCell sample11 = new PdfPCell(
												new Paragraph(
														"Sample:    "
																+ sampleName,
														FontFactory
																.getFont(
																		"Calibri",
																		10,
																		Font.ITALIC,
																		Color.BLACK)));
										sample11.setPaddingTop(0f);
										sample11.disableBorderSide(Rectangle.BOX);
										table1.addCell(sample11);
										table1.addCell(" ");
									}
									table1.addCell(" ");*/
									PdfPCell sample = null;
									PdfPCell meth1 = null;
									if (sampleName != null
											&& !sampleName.equalsIgnoreCase("")) {
										sample = new PdfPCell(new Paragraph(
												"" ,
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									} else {
										sample = new PdfPCell(new Paragraph("",
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									}
									if (methodName != null
											&& !methodName.equalsIgnoreCase("")) {
										meth1 = new PdfPCell(new Paragraph(
												"Method: " + methodName,
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									} else {
										meth1 = new PdfPCell(new Paragraph("",
												FontFactory.getFont("Calibri",
														10, Font.ITALIC,
														Color.BLACK)));
									}
									sample.setPaddingTop(0f);
									sample.disableBorderSide(Rectangle.BOX);
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(sample);
									table1.addCell(" ");
									table1.addCell(" ");
									diag.clear();
								} else {
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
								}
							} else if (resultType.equalsIgnoreCase("Fixed")) {
								float[] widthsDR = { 0.7f, 0.15f, 0.30f, 0.30f };
								PdfPTable table13 = new PdfPTable(widthsDR);
								table13.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table13.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl()
										.getTestDesc();
								if (resultVO.getMasterTestParametersTbl()
										.getNablValue() == 0) {
									testDesc = testDesc;
								}
								PdfPCell h1 = new PdfPCell(new Paragraph(
										testDesc, FontFactory.getFont(
												"Calibri", 10, Font.NORMAL,
												Color.BLACK)));
								h1.disableBorderSide(Rectangle.BOX);
								table1.addCell(h1);
								String methodName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								String sampleName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterSampleTypeTbl() != null) {
									sampleName = resultVO
											.getMasterTestTbl()
											.getMasterSampleTypeTbl()
											.getSampleTypeDesc();
								}
								
								PdfPCell h2 = null;

								if (resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
										&& resultVO.getPrefixType()
												.equalsIgnoreCase("N")) {
									h2 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								} else {
									h2 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.BOLD, Color.BLACK)));
								}
								if(fontForManualResult) {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.NORMAL,Color.BLACK)));
								}else {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.BOLD,Color.BLACK)));
								}
								h2.disableBorderSide(Rectangle.BOX);
								table1.addCell(h2);
								table1.addCell("---");
								table1.addCell("---");

								/*if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									//table1.addCell(" ");
								}*/
								PdfPCell sample = null;
								PdfPCell meth1 = null;
								if (sampleName != null
										&& !sampleName.equalsIgnoreCase("")) {
									sample = new PdfPCell(new Paragraph(
											"" ,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									sample = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									meth1 = new PdfPCell(new Paragraph(
											"Method: " + methodName,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									meth1 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								sample.setPaddingTop(0f);
								sample.disableBorderSide(Rectangle.BOX);
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(sample);
								table1.addCell(" ");
								table1.addCell(" ");
							} else {
								float[] widthsDR = { 0.7f, 0.45f, 0.15f, 0.15f };
								PdfPTable table4 = new PdfPTable(widthsDR);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl().getTestDesc();
								PdfPCell n1 = new PdfPCell(new Paragraph(testDesc, FontFactory.getFont("Calibri", 10, Font.NORMAL,Color.BLACK)));
								n1.disableBorderSide(Rectangle.BOX);
								table1.addCell(n1);
								String methodName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								String sampleName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterSampleTypeTbl() != null) {
									sampleName = resultVO
											.getMasterTestTbl()
											.getMasterSampleTypeTbl()
											.getSampleTypeDesc();
								}
								PdfPCell n2 = null;
								if (resultVO.getManualResult() != null) {
									Document  manualResult = Jsoup.parse(resultVO.getManualResult());
									String manResult = manualResult.text()
											.replace("&nbsp;", "")
											.replaceAll("<br>", "\n")
											.replace("&lt;", "<")
											.replace("&gt;", ">");
									String finalManResult = removeHtmlTags(manResult);
									n2 = new PdfPCell(new Paragraph(finalManResult,
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));

								} else {
									n2 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								}
								if (n2 != null) {
									n2.disableBorderSide(Rectangle.BOX);
								}
								table1.addCell(n2);
								table1.addCell(" ");
								table1.addCell(" ");
								/*if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
								}*/
								PdfPCell sample = null;
								PdfPCell meth1 = null;
								if (sampleName != null
										&& !sampleName.equalsIgnoreCase("")) {
									sample = new PdfPCell(new Paragraph(
											"" ,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									sample = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									meth1 = new PdfPCell(new Paragraph(
											"Method: " + methodName,
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								} else {
									meth1 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri",
													10, Font.ITALIC,
													Color.BLACK)));
								}
								sample.setPaddingTop(0f);
								sample.disableBorderSide(Rectangle.BOX);
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(sample);
								table1.addCell(" ");
								table1.addCell(" ");
							}
							if (resultVO != null && resultVO.getMicrocheck() != null && (byte) resultVO.getMicrocheck() == 1) {
								
								ArrayList<LabOrganResultTbl> labOrgList = util
										.tableDetailsOrderById(
												"LabOrganResultTbl",
												"labResultMcTbl.resultId",
												resultVO.getResultId()
														.toString(),
												"masterOrganismTbl.organismId");
									microCheck	=	"Micro";
								if (labOrgList != null
										&& labOrgList.size() > 0) {
									Iterator itLab = labOrgList
											.iterator();
									int orgIntCount = 1;
									String organismName = "";
									while (itLab.hasNext()) {
										LabOrganResultTbl rLabOrg = (LabOrganResultTbl) itLab
												.next();
										if (organismName.equals("")
												|| (!organismName
														.equals("") && !organismName
														.equals(rLabOrg
																.getMasterOrganismTbl()
																.getOrganismDesc()))) {
											organismName = rLabOrg
													.getMasterOrganismTbl()
													.getOrganismDesc();
											PdfPCell n1M1 = new PdfPCell(
													new Paragraph(
															"Susceptibility report for  : "
																	+ rLabOrg
																			.getMasterOrganismTbl()
																			.getOrganismDesc(),
															FontFactory
																	.getFont(
																			"Calibri",
																			10,
																			Font.BOLD,
																			Color.BLACK)));
											n1M1.setColspan(3);
											n1M1.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(n1M1);
											PdfPCell n1M1b = new PdfPCell();
											n1M1b.setColspan(3);
											n1M1b.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(n1M1b);
											PdfPCell k1t = new PdfPCell(
													new Paragraph(
															"Antibiotics",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											PdfPCell k1tM = new PdfPCell(
													new Paragraph(
															"Susceptibility",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											PdfPCell k2t = new PdfPCell(
													new Paragraph(
															"MIC Value (µg/ml)",
															FontFactory
																	.getFont(
																			"Calibri",
																			11,
																			Font.BOLD,
																			Color.BLACK)));
											k1t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											k1tM.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											k2t.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											table1MI.addCell(k1t);
											table1MI.addCell(k1tM);
											table1MI.addCell(k2t);
										}
										// added by varshini for result
										// dropdown
										PdfPCell n3M = null;
										if (rLabOrg.getResult() != null) {
											if (rLabOrg.getResult()
													.equalsIgnoreCase(
															"S")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Sensitive",
																FontFactory
																		.getFont(
																				"Calibri",
																				10,
																				Font.BOLD,
																				Color.BLACK)));
											} else if (rLabOrg
													.getResult()
													.equalsIgnoreCase(
															"MS")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Moderately Sensitive",
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));
											} else if (rLabOrg
													.getResult()
													.equalsIgnoreCase(
															"R")) {
												n3M = new PdfPCell(
														new Paragraph(
																"Resistant",
																FontFactory
																		.getFont(
																				"Calibri",
																				9,
																				Font.NORMAL,
																				Color.BLACK)));
											}
										} // end

										PdfPCell n2M = new PdfPCell(
												new Paragraph(
														rLabOrg.getMasterAntibioticsTbl()
																.getAntibioticsDesc(),
														FontFactory
																.getFont(
																		"Calibri",
																		9,
																		Font.NORMAL,
																		Color.BLACK)));

										PdfPCell n4M = new PdfPCell(
												new Paragraph(
														rLabOrg.getMic(),
														FontFactory
																.getFont(
																		"Calibri",
																		9,
																		Font.NORMAL,
																		Color.BLACK)));
										if(n2M != null)
											table1MI.addCell(n2M);
										else
											table1MI.addCell("");
										if(n2M != null)
											table1MI.addCell(n3M);
										else
											table1MI.addCell("");
										if(n2M != null)
											table1MI.addCell(n4M);
										else
											table1MI.addCell("");
									}
									PdfPCell staticData1 = new PdfPCell(
											new Paragraph(
													"Test done by BD Phoenix/Kirby Bauer disc diffusion method ",
													FontFactory
															.getFont(
																	"italic",
																	9,
																	Font.BOLD,
																	Color.BLACK)));
									staticData1.setColspan(3);
									staticData1
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData1
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData1);
									
									Paragraph a1M = new Paragraph();
									PdfPCell staticData3 = new PdfPCell(
											a1M);
									staticData3.setColspan(3);
									staticData3
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData3
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData3);

									Paragraph a1M2 = new Paragraph();
									PdfPCell staticData4 = new PdfPCell(
											a1M2);
									staticData4.setColspan(3);
									staticData4
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData4
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData4);

									Paragraph a1M3 = new Paragraph();
									PdfPCell staticData5 = new PdfPCell(
											a1M3);
									staticData5.setColspan(3);
									staticData5
											.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									staticData5
											.setBorder(PdfPCell.NO_BORDER);
									table1MI.addCell(staticData5);
									labOrgList.clear();
								}
							}
							index++;
						}
					}
					htable.setHeaderRows(2);
					// For
					PdfPCell p12 = new PdfPCell(table1);
					p12.setPadding(4);
					p12.setBorderWidth(0f);
					htable.addCell(p12);
					htable.setHeaderRows(1);

					float[] width = { 0.3f, 0.8f, 0.3f };
					PdfPTable table4 = new PdfPTable(width);
					table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table4.setWidthPercentage(100);
					PdfPCell tt = new PdfPCell(new Paragraph(""));
					tt.setColspan(3);
					tt.disableBorderSide(Rectangle.TOP);
					tt.disableBorderSide(Rectangle.LEFT);
					tt.disableBorderSide(Rectangle.RIGHT);
					tt.disableBorderSide(Rectangle.BOTTOM);
					table4.addCell(tt);
					
					if (microCheck.equals("Micro")) {
						PdfPCell p12MH = new PdfPCell(table1MI);
						p12MH.setPadding(0);
						p12MH.setBorder(PdfPCell.NO_BORDER);
						p12MH.setBorderWidth(0f);
						htable.addCell(p12MH);
					}
					
					if (machineName != null && !machineName.equals("")) {
						PdfPCell j1g = new PdfPCell(new Paragraph(
								"This Test is Performed on " + machineName,
								FontFactory.getFont("Calibri", 9, Font.BOLD,
										Color.BLACK)));
						j1g.setColspan(3);
						j1g.setBorder(PdfPCell.NO_BORDER);
						table4.addCell(j1g);
					}
					if (finalRemarks != null && !finalRemarks.trim().equals("")) {
					    float[] widths = {0.22f, 0.78f};
					    PdfPTable interpretationTable = new PdfPTable(widths);
					    interpretationTable.setWidthPercentage(100f);
					    Paragraph label = new Paragraph("Interpretation",
					            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
					    PdfPCell labelCell = new PdfPCell(label);
					    labelCell.setBorder(Rectangle.BOX);
					    labelCell.setPadding(6f);
					    Paragraph value = new Paragraph(finalRemarks,
					            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
					    PdfPCell valueCell = new PdfPCell(value);
					    valueCell.setBorder(Rectangle.BOX);
					    valueCell.setPadding(6f);
					    interpretationTable.addCell(labelCell);
					    interpretationTable.addCell(valueCell);
					    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
					    wrapperCell.setBorder(PdfPCell.NO_BORDER);
					    wrapperCell.setColspan(3);
					    table4.addCell(wrapperCell);
					}else{
						  float[] widths = {0.22f, 0.78f};
						    PdfPTable interpretationTable = new PdfPTable(widths);
						    interpretationTable.setWidthPercentage(100f);
						    Paragraph label = new Paragraph("Interpretation",
						            FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
						    PdfPCell labelCell = new PdfPCell(label);
						    labelCell.setBorder(Rectangle.BOX);
						    labelCell.setPadding(6f);
						    Paragraph value = new Paragraph(interpretation,
						            FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
						    PdfPCell valueCell = new PdfPCell(value);
						    valueCell.setBorder(Rectangle.BOX);
						    valueCell.setPadding(6f);
						    interpretationTable.addCell(labelCell);
						    interpretationTable.addCell(valueCell);
						    PdfPCell wrapperCell = new PdfPCell(interpretationTable);
						    wrapperCell.setBorder(PdfPCell.NO_BORDER);
						    wrapperCell.setColspan(3);
						    table4.addCell(wrapperCell);
					}
					if (finalComments != null && !finalComments.trim().equals("")) {
					    Paragraph label = new Paragraph("Comments :", 
					        FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
					    Paragraph value = new Paragraph(finalComments,
					        FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
					    value.setIndentationLeft(55f); 
					    PdfPCell labelCell = new PdfPCell(label);
					    labelCell.setBorder(PdfPCell.NO_BORDER);
					    labelCell.setVerticalAlignment(Element.ALIGN_TOP);
					    labelCell.setPadding(6f);
					    PdfPCell valueCell = new PdfPCell(value);
					    valueCell.setBorder(PdfPCell.NO_BORDER);
					    valueCell.setPadding(6f);
					    PdfPTable commentsTable = new PdfPTable(new float[] {0.22f, 0.78f});
					    commentsTable.setWidthPercentage(100f);
					    commentsTable.addCell(labelCell);
					    commentsTable.addCell(valueCell);
					    PdfPCell wrapperCell = new PdfPCell(commentsTable);
					    wrapperCell.setBorder(PdfPCell.NO_BORDER);
					    wrapperCell.setColspan(3);
					    table4.addCell(wrapperCell);
					}
					// test
					PdfPCell p12L = new PdfPCell(table4);
					p12L.disableBorderSide(Rectangle.LEFT);
					p12L.disableBorderSide(Rectangle.RIGHT);
					p12L.disableBorderSide(Rectangle.BOTTOM);
					p12L.disableBorderSide(Rectangle.TOP);
					p12L.setLeading(0f, 0f);
					htable.addCell(p12L);

					// end of report department wise should come that's way
					// written here
					float[] wg = { 1f };
					PdfPTable gg = new PdfPTable(wg);
					gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					gg.setWidthPercentage(100);
					PdfPCell sg = new PdfPCell(new Paragraph(
							"-----------: End of Report :------------",
							FontFactory.getFont("Calibri", 9, Font.NORMAL,
									Color.BLACK)));
					sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					sg.disableBorderSide(Rectangle.BOX);
					gg.addCell(sg);
					PdfPCell eor = new PdfPCell(gg);
					eor.setPadding(0);
					eor.setBorderWidth(0f);
					htable.addCell(eor);

					float[] widthsDR1 = { 0.5f, 0.5f };
					PdfPTable table41 = new PdfPTable(widthsDR1);
					table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table41.setWidthPercentage(100);
					float[] widthsDR2 = { 0.5f };
					PdfPTable table411 = new PdfPTable(widthsDR2);
					table411.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table411.setWidthPercentage(50);
					
					// NOTES
					PdfPCell NOTE1 = new PdfPCell(
							new Paragraph(
									"Note: Clinically correlate.Kindly discuss if necessary",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE1.setColspan(2);
					NOTE1.setBorder(PdfPCell.NO_BORDER);
					NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE1);
					PdfPCell NOTE3 = new PdfPCell(new Paragraph("Typed By:"
							+ recordedBy + ";   Checked By:" + checkedBy,
							FontFactory.getFont("Calibri", 7, Font.NORMAL,
									Color.BLACK)));
					NOTE3.setColspan(2);
					NOTE3.setBorder(PdfPCell.NO_BORDER);
					NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE3);
					PdfPCell NOTE2 = new PdfPCell(
							new Paragraph(
									"This report relates to the material submitted in the Lab",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE2.setColspan(2);
					NOTE2.setBorder(PdfPCell.NO_BORDER);
					NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE2);
					PdfPCell NOTE4 = new PdfPCell(
							new Paragraph(
									"IF TEST MARKED WITH * ARE NOT IN THE ACCREDITED SCOPE OF THE LABORATORY",
									FontFactory.getFont("Calibri", 7,
											Font.NORMAL, Color.BLACK)));
					NOTE4.setColspan(2);
					NOTE4.setBorder(PdfPCell.NO_BORDER);
					NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell("");
					// test 2
					PdfPCell p12LH = new PdfPCell(table41);
					p12LH.disableBorderSide(Rectangle.LEFT);
					p12LH.disableBorderSide(Rectangle.RIGHT);
					p12LH.disableBorderSide(Rectangle.BOTTOM);
					p12LH.disableBorderSide(Rectangle.TOP);
					p12LH.setLeading(0f, 0f);
					htable.addCell(p12LH);

					if (!ammendum.equals("")) {
						float[] wg1 = { 1f };
						PdfPTable gg1 = new PdfPTable(wg1);
						gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						gg1.setWidthPercentage(100);
						PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						sgh.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sgh);

						PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,
								FontFactory.getFont("Calibri", 9, Font.NORMAL,
										Color.BLACK)));
						sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						sg1.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sg1);

						if (ammendBySig != null && ammendBySig.length > 0) {
							Image qrimg = Image.getInstance(ammendBySig);
							qrimg.scaleToFit(80, 70);
							qrimg.setAlignment(Image.ALIGN_RIGHT);
							PdfPCell n11HHImg = new PdfPCell();
							n11HHImg.setBorder(PdfPCell.NO_BORDER);
							n11HHImg.setFixedHeight(85f);
							n11HHImg.addElement(qrimg);
							n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							gg1.addCell(n11HHImg);
						} else {
							gg1.addCell("");
						}
						PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						n21.setBorder(PdfPCell.NO_BORDER);
						n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n21);
						PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,
								FontFactory.getFont("Calibri", 12, Font.BOLD,
										Color.BLACK)));
						n1G.setBorder(PdfPCell.NO_BORDER);
						n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1G);
						PdfPCell n111g = new PdfPCell(new Paragraph(
								ammendByDesig, FontFactory.getFont("Calibri",
										11, Font.BOLD, Color.BLACK)));
						n111g.setBorder(PdfPCell.NO_BORDER);
						n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n111g);
						PdfPCell slrg = new PdfPCell(new Paragraph(
								ammendByRegNum, FontFactory.getFont("Calibri",
										8, Font.NORMAL, Color.BLACK)));
						slrg.setBorder(PdfPCell.NO_BORDER);
						slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(slrg);

						PdfPCell eor1 = new PdfPCell(gg1);
						eor1.setPadding(0);
						eor1.setBorderWidth(0f);
						htable.addCell(eor1);
					}

					if (secLvlAuthSig != null && secLvlAuthSig.length > 0) {
						Image qrimg = Image.getInstance(secLvlAuthSig);
						qrimg.scaleToFit(80, 70);
						qrimg.setAlignment(Image.ALIGN_LEFT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(85f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n11HHImg);
					} else {
						table41.addCell("");
					}
					final Properties imgProperty = new Properties();
					final InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");                           
					try {
						imgProperty.load(inStream);
	                }
	                catch (IOException e) {
	                    e.printStackTrace();
	                }
					final String imgPath = imgProperty.getProperty("imagePath3");
					final String patPath = imgPath;
	                File f = new File(patPath);
	                String imagepath = patPath+ "/EmpSignature_"+empCode+ ".png";
	                File f1 = new File(imagepath);
	                if(!f1.exists()) 
	                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpg";
	                f1 = new File(imagepath);
	                if(!f1.exists()) 
	                	imagepath = patPath+ "/EmpSignature_"+empCode+ ".jpeg";
					if (hodSignature != null && hodSignature.length > 0) {
						Image qrimg = Image.getInstance(hodSignature);
						qrimg.scaleToFit(80, 70);
						qrimg.setAlignment(Image.ALIGN_LEFT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(85f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n11HHImg);
					} else if(f1.exists()){
						Image qrimgH = Image.getInstance(imagepath);
						qrimgH.scaleToFit(80, 70);
						qrimgH.setAlignment(Image.ALIGN_CENTER);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(50f);
						n11HHImg.setPaddingBottom(10);
						n11HHImg.addElement(qrimgH);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(n11HHImg);
					}else {
						table41.addCell("");
					}
					if (hodName != null && !hodName.equals("")) {
						PdfPCell n1GN1 = new PdfPCell(new Paragraph("    ",
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						n1GN1.setBorder(PdfPCell.NO_BORDER);
						n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n1GN1);
						PdfPCell n21g = new PdfPCell(new Paragraph("Dated : "
								+ authorizedDate, FontFactory.getFont(
								"Calibri", 8, Font.NORMAL, Color.BLACK)));
						n21g.setBorder(PdfPCell.NO_BORDER);
						n21g.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell("");
						PdfPCell n1GN = new PdfPCell(new Paragraph("      ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN.setBorder(PdfPCell.NO_BORDER);
						n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n1GN);
						PdfPCell n1GN11a = new PdfPCell(new Paragraph("     ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN11a.setBorder(PdfPCell.NO_BORDER);
						n1GN11a.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN11a);
						PdfPCell n1GN11 = new PdfPCell(new Paragraph("",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN11.setBorder(PdfPCell.NO_BORDER);
						n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n1GN11);
						PdfPCell n111gn11 = new PdfPCell(new Paragraph("    ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n111gn11.setBorder(PdfPCell.NO_BORDER);
						n111gn11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n111gn11);
						PdfPCell n111gn = null;
						PdfPCell n1GN13 = new PdfPCell();
						PdfPCell n1GN131 = new PdfPCell();
						PdfPCell n1GN12 = new PdfPCell();
						if (secLvlAuthBy != null && !secLvlAuthBy.equals("")) {
							n111gn = new PdfPCell(new Paragraph("    "
									+ secLvlAuthBy + "    ",
									FontFactory.getFont("Calibri", 12,
											Font.BOLD, Color.BLACK)));
						} else {
							n111gn = new PdfPCell(new Paragraph("    "
									+ authorizedBy + "    ",
									FontFactory.getFont("Calibri", 12,
											Font.BOLD, Color.BLACK)));
							n1GN13 = new PdfPCell(new Paragraph("\n"));
							n1GN12 = new PdfPCell(new Paragraph(
									drQualification, FontFactory.getFont(
											"Calibri", 13, Font.BOLD,
											Color.BLACK)));
							n1GN131 = new PdfPCell(new Paragraph("\n"));

						}
						n111gn.setBorder(PdfPCell.NO_BORDER);
						if(f1.exists())
						n111gn.setPaddingTop(10);
						n111gn.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						n1GN13.setBorder(PdfPCell.NO_BORDER);
						n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(n1GN13);
						table411.addCell(n111gn);
						/*if(drQualification != null && !drQualification.equals("")) {
						n1GN13.setBorder(PdfPCell.NO_BORDER);
						n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN13);
						}*/
						n1GN12.setBorder(PdfPCell.NO_BORDER);
						n1GN12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(n1GN12);
						if(authDesig != null && !authDesig.equals("")) 
							authDesig = authDesig.trim();
						PdfPCell n111gn1 = new PdfPCell(new Paragraph(
								authDesig, FontFactory.getFont("Calibri", 12,
										Font.BOLD, Color.BLACK)));
						n111gn1.setBorder(PdfPCell.NO_BORDER);
						n111gn1.setPadding(0);
						n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(n111gn1);
						PdfPCell slrgn = new PdfPCell(new Paragraph(
								secAuthRegNum, FontFactory.getFont("Calibri",
										8, Font.NORMAL, Color.BLACK)));
						slrgn.setBorder(PdfPCell.NO_BORDER);
						slrgn.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(slrgn);
						PdfPCell slrgn1 = new PdfPCell(new Paragraph(regNum,
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						slrgn1.setBorder(PdfPCell.NO_BORDER);
						slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table411.addCell(slrgn1);
					} else {
						table411.addCell("");
					}
					PdfPCell p12LH1 = new PdfPCell(table411);
					p12LH1.setPaddingLeft(300f);
					p12LH1.setFixedHeight(200f);
					p12LH1.disableBorderSide(Rectangle.LEFT);
					p12LH1.disableBorderSide(Rectangle.RIGHT);
					p12LH1.disableBorderSide(Rectangle.BOTTOM);
					p12LH1.disableBorderSide(Rectangle.TOP);
					htable.addCell(p12LH1);
					list.clear();
				}// if list

				document.add(htable);

			}// main list
			document.close();
			PdfReader reader = new PdfReader(str);
			String str1 = request.getRealPath("/") + "/Prints/"+random4Digits+"labPrint"	+ patientId + "" + serRenId + "CHL" + ".pdf";
			FileOutputStream outputStream2 = new FileOutputStream(str1);
			PdfStamper stamper = new PdfStamper(reader, outputStream2);

			PdfContentByte under = null;
			int totalPages = reader.getNumberOfPages();

			for (int page = 1; page <= totalPages; page++) {
				under = stamper.getUnderContent(page);
				String pageXofY = String.format("Page %d of %d", page,
						totalPages);
				Phrase explanation3 = new Phrase(pageXofY, new Font(
						Font.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				ColumnText.showTextAligned(under,
						com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500,
						55, 0);
			}
			ouputstream1.flush();
			outputStream2.flush();
			reader.close();
			stamper.close();
			ouputstream1.close();
			outputStream2.close();
			response.setContentType("APPLICATION/pdf");

			request.setAttribute("printFormId", random4Digits+"labPrint" + patientId + ""+ serRenId + "CHL");
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}

	public void directUnauthorizedTestPrintPreview(ArrayList<Integer> listObj,
			String patientId, String episodeId, String orderId,
			String barcodeId, String serRenId, String issuedTo,
			HttpServletRequest request, HttpServletResponse response) {

		
		try {
			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;
			ArrayList<LabResultMcTbl> list = null;
			ArrayList deptList = null;
			SimpleDateFormat sdfH = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
			com.lowagie.text.Document document = new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			String str = request.getRealPath("/");
			//str = str + "/Prints/labPrint" + patientId + "" + serRenId + ".pdf";
			str = str + "/Prints/"+random4Digits+"labPrint" + patientId + "" + serRenId + ".pdf";
			//FileOutputStream ouputstream1 = new FileOutputStream(str);
			
			File tmpDir = new File(str);
			boolean exists = tmpDir.exists();
			if (!exists){
				PdfWriter.getInstance(document, new FileOutputStream(str));
			}
			
			document.open();
			HttpSession session = request.getSession(false);
			int patCount = 0;
			boolean critical = false;
			ArrayList<String> critList = new ArrayList<String>();
			boolean fontForManualResult = true;
			if (listObj != null && listObj.size() > 0) {
				list = getDirectServiceList(listObj);
				float[] hwidths = { 1f };
				PdfPTable htable = new PdfPTable(hwidths);
				htable.getDefaultCell().setBorder(0);
				htable.getDefaultCell().setBorderWidth(0f);
				htable.setWidthPercentage(100);
				if (list != null && list.size() > 0) {
					try {
						LabResultMcTbl lr = (LabResultMcTbl) list.get(0);
						if (lr.getEpisodeServiceRenderedTbl()
								.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId().equals("PA0023")
								&& list.size() >= 8) {
							double tot = 0.0;
							for (int t = 4; t <= 8; t++) {
								LabResultMcTbl lrm = (LabResultMcTbl) list
										.get(t);
								if (lrm.getManualResult() != null
										&& !lrm.getManualResult()
												.equalsIgnoreCase("")) {
									String text = lrm.getManualResult();
									text = text.replaceAll("[<,>,',!,@,#,$,%,^,&,*]", "");
									tot = tot
											+ Double.parseDouble(text);
								}
							}
							if (tot < 50) {
								critical = true;
								critList.add("PA0589");
								critList.add("PA0590");
								critList.add("PA0591");
								critList.add("PA0592");
								critList.add("PA0593");
							}
						}
					} catch (Exception e) {
						util.printStackTraceMessage(e);
						log.error(e);
					}
					int index = 1;
					int jTest = 1;
					String panelID = "";
					String groupID = "";
					String authorizedBy = "";
					String secLvlAuthBy = "";
					String checkedBy = "";
					String recordedBy = "";
					String authorizedDate = "";
					String hodName = "";
					String machineName = "";
					byte[] hodSignature = null;
					byte[] secLvlAuthSig = null;
					String authDesig = "";
					String regNum = "";
					String secAuthRegNum = "";
					String ammendum = "";
					String ammendumBy = "";
					String ammendByDesig = "";
					String ammendByRegNum = "";
					byte[] ammendBySig = null;
					String ammendDate = "";
					String finalRemarks = "";
					String finalComments = "";
					String drQualification = "";

					float[] widthgs = { 0.35f, 0.30f, 0.15f, 0.20f };
					PdfPTable table1 = new PdfPTable(widthgs);
					table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
					table1.setWidthPercentage(100);

					String groupSubHead = "";
					String groupSubHeadTemp = "";
					int i = 0;
					String testtemp = "";
					String man = "";
					String temp = "";
					boolean nablLogoFlag = false;
					for (LabResultMcTbl resultVO : list) {
						if (resultVO.getMasterTestParametersTbl()
								.getNablValue() != null
								&& resultVO.getMasterTestParametersTbl()
										.getNablValue() == 1) {
							nablLogoFlag = true;
							break;
						}
					}
					for (LabResultMcTbl resultVO : list) {
						String matTestId = resultVO.getMasterTestTbl()
								.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId();
						ArrayList<ParametersValueTbl> diag = null;
						String pId = "";
						String eId = "";
						String uniqueID = "";
						String reportedDate = "";
						String pTitle = "";
						String dTitle = "";
						String fName = "";
						String mName = "";
						String lName = "";
						String patName = "";
						String age = "";
						String genderDesc = "";
						String genderSingleL = "";
						String resultType = "";
						String specimanType = "";
						String specimanTypeFianl = "";
						String consDr = "";
						String location = "";
						String bedName = "";
						String collectedDate = "";
						String receivedDate = "";
						String category = "";

						if (index == 1) {
							if (resultVO.getPatientDetailsTbl() != null) {
								pId = resultVO.getPatientDetailsTbl()
										.getPatientId();
								if (resultVO.getPatientDetailsTbl()
										.getMasterTitleTbl() != null
										&& resultVO.getPatientDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									pTitle = resultVO.getPatientDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
								}
								if (resultVO.getPatientDetailsTbl()
										.getFirstName() != null) {
									fName = resultVO.getPatientDetailsTbl()
											.getFirstName();
									fName = Character.toUpperCase(fName
											.charAt(0)) + fName.substring(1);
								}
								if (resultVO.getPatientDetailsTbl()
										.getLastName() != null) {
									lName = resultVO.getPatientDetailsTbl()
											.getLastName();
								}
								if (resultVO.getPatientDetailsTbl()
										.getMiddleName() != null) {
									mName = resultVO.getPatientDetailsTbl()
											.getMiddleName();
								}
								patName = pTitle + " " + fName + " " + lName;
								if(mName!=null && !mName.equals(""))
									patName = pTitle + " " + fName + " " + mName + " " + lName;
								if (resultVO.getPatientDetailsTbl().getDob() != null) {
									String agefull = util
											.convertDatetoAgeWithSingleLetter(sdfGlobal
													.format(resultVO
															.getPatientDetailsTbl()
															.getDob()));
									if (agefull != null && !agefull.equals("")
											&& agefull.contains("Y")) {
										String[] splited = agefull.split("Y");// Split
																				// the
																				// string
																				// by
																				// spaces
										if (splited.length > 0
												&& splited[0].trim() != null
												&& !splited[0].trim()
														.equals("")) {
											age = splited[0] + "Y";
										}
									} else {
										age = agefull;
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
									genderDesc = resultVO
											.getPatientDetailsTbl()
											.getMasterGenderTbl()
											.getGenderDesc();
									if (genderDesc.equalsIgnoreCase("Male")) {
										genderSingleL = "M";
									} else {
										genderSingleL = "F";
									}
								}
								if (resultVO.getPatientDetailsTbl()
										.getMasterNationalityTbl() != null) {
								}

							}
							if (resultVO.getMachineName() != null) {
								machineName = resultVO.getMachineName();
							}
							if (resultVO.getGeneratedBy() != null && resultVO.getIsRecord()!=null && resultVO.getIsRecord().equals("0")) {
								checkedBy = resultVO.getGeneratedBy();
							}
							if (resultVO.getRecordedBy() != null) {
								recordedBy = resultVO.getRecordedBy();
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								authorizedBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									authorizedBy = authorizedBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")
									&& !resultVO.getSecondAuthBy().equals("")) {
								secLvlAuthBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserSecondAuthBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									secLvlAuthBy = secLvlAuthBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserSecondAuthBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getFinalComments() != null) {
								finalComments = resultVO
										.getFinalComments();
							}

							if (resultVO.getFinalRemarks() != null) {
								finalRemarks = resultVO.getFinalRemarks();
							}
							// }
							if (resultVO.getSecondAuthTime() != null
									&& !resultVO.getSecondAuthBy().equals("")) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO.getAuthorization() != null
									&& resultVO.getAuthorization() == 1l
									&& !resultVO.getSecondAuthBy().equals("")
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								secLvlAuthSig = resultVO
										.getUserProfilesTblByUserSecondAuthBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getDesigation() != null) {
							}

							// ammendum
							if (resultVO.getAmmendumResult() != null
									&& !resultVO.getAmmendumResult().equals("")) {
								ammendum = resultVO.getAmmendumResult();
							}
							if (resultVO.getAmmendumTime() != null) {
								ammendDate = sdfH.format(resultVO
										.getAmmendumTime());
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName() != null
									&& !resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getFirstName()
											.equals("")) {
								ammendumBy = "Dr. "
										+ resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getFirstName();
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getMiddleName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getMiddleName();
								}
								if (resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getLastName() != null
										&& !resultVO
												.getUserProfilesTblByUserAmmendumBy()
												.getEmpDetailsTbl()
												.getLastName().equals("")) {
									ammendumBy = ammendumBy
											+ " "
											+ resultVO
													.getUserProfilesTblByUserAmmendumBy()
													.getEmpDetailsTbl()
													.getLastName();
								}
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getDesigation() != null) {
								ammendByDesig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getDesigation();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
								ammendByRegNum = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl().getEmpRegNum()
										.toString();
							}
							if (resultVO.getUserProfilesTblByUserAmmendumBy() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAmmendumBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
								ammendBySig = resultVO
										.getUserProfilesTblByUserAmmendumBy()
										.getEmpDetailsTbl()
										.getDigitalSignature();
							}

							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserSecondAuthBy() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl() != null
									&& resultVO
											.getUserProfilesTblByUserSecondAuthBy()
											.getEmpDetailsTbl().getEmpRegNum() != null) {
							}
							if (resultVO.getUserProfilesTblByUserGeneratedBy() != null && resultVO.getIsRecord()!=null && resultVO.getIsRecord().equals("0")) {
								if (resultVO
										.getUserProfilesTblByUserGeneratedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getDigitalSignature() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										checkedBy = Character
												.toUpperCase(checkedBy
														.charAt(0))
												+ checkedBy.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										checkedBy = checkedBy
												+ " "
												+ resultVO
														.getUserProfilesTblByUserGeneratedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										checkedBy = resultVO
												.getUserProfilesTblByUserGeneratedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + checkedBy;
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl().getEmpCode() != null) {
									}
									if (resultVO
											.getUserProfilesTblByUserGeneratedBy()
											.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserGeneratedBy()
													.getEmpDetailsTbl()
													.getDesigation() != null) {
									}
								}
							}
							if (resultVO.getUserProfilesTblByUserAuthorizedBy() != null
									&& resultVO.getAuthorization() != null
									&& resultVO.getAuthorization() == 1l) {
								if (resultVO
										.getUserProfilesTblByUserAuthorizedBy()
										.getEmpDetailsTbl() != null) {
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl() != null
											&& resultVO
													.getUserProfilesTblByUserAuthorizedBy()
													.getEmpDetailsTbl()
													.getDigitalSignature() != null) {
										hodSignature = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDigitalSignature();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getFirstName() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getFirstName();
										hodName = Character.toUpperCase(hodName
												.charAt(0))
												+ hodName.substring(1);
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getLastName() != null) {
										hodName = hodName
												+ " "
												+ resultVO
														.getUserProfilesTblByUserAuthorizedBy()
														.getEmpDetailsTbl()
														.getLastName();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getMasterTitleTbl() != null) {
										hodName = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc()
												+ " " + hodName;
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl().getDesigation() != null) {
										authDesig = resultVO
												.getUserProfilesTblByUserAuthorizedBy()
												.getEmpDetailsTbl()
												.getDesigation();
									}
									if (resultVO
											.getUserProfilesTblByUserAuthorizedBy()
											.getEmpDetailsTbl()
											.getQualification() != null) {
									}
								}
							}
							if (resultVO.getGeneratedTime() != null) {
								reportedDate = sdfH.format(resultVO
										.getGeneratedTime());
							}

							if (resultVO.getMasterTestTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl() != null
									&& resultVO.getMasterTestTbl()
											.getMsMatServiceHeaderSpTbl()
											.getMasterSpecimenSpTbl() != null) {
								specimanType = resultVO.getMasterTestTbl()
										.getMsMatServiceHeaderSpTbl()
										.getMasterSpecimenSpTbl()
										.getSpecimenSpDesc();
								if (!specimanTypeFianl.contains(specimanType)) {
									if (specimanTypeFianl.equals("")) {
										specimanTypeFianl = specimanType;
									} else {
										specimanTypeFianl = specimanTypeFianl
												+ "," + specimanType;
									}
								}
							}
							if (resultVO.getEpisodeDetailsTbl() != null) {
								eId = resultVO.getEpisodeDetailsTbl()
										.getEpisodeId();
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null) {
									consDr = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl().getFirstName()
											+ " "
											+ resultVO.getEpisodeDetailsTbl()
													.getEmpDetailsTbl()
													.getLastName();
								}
								if (resultVO.getEpisodeDetailsTbl()
										.getEmpDetailsTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl() != null
										&& resultVO.getEpisodeDetailsTbl()
												.getEmpDetailsTbl()
												.getMasterTitleTbl()
												.getTitleDesc() != null) {
									dTitle = resultVO.getEpisodeDetailsTbl()
											.getEmpDetailsTbl()
											.getMasterTitleTbl().getTitleDesc();
									if (consDr != null && !consDr.equals("")) {
										consDr = dTitle + " " + consDr;
									}
								}

								if (resultVO.getEpisodeServiceRenderedTbl() != null
										&& resultVO
												.getEpisodeServiceRenderedTbl()
												.getGeneratedTime() != null) {
								}
							}
							if (!pId.equals("") && !eId.equals("")) {
								BookBedTbl bed = (BookBedTbl) util
										.getObjectWithTwoConditions(
												"BookBedTbl",
												"patientDetailsTbl.patientId",
												pId,
												"episodeDetailsTbl.episodeId",
												eId);
								if (bed != null) {
									if (bed.getMasterBedTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl() != null
											&& bed.getMasterBedTbl()
													.getNursingCategoryTbl()
													.getMasterFloorTbl() != null) {
										location = bed.getMasterBedTbl()
												.getNursingCategoryTbl()
												.getMasterFloorTbl()
												.getFloorDesc();
										bedName = bed.getMasterBedTbl()
												.getBedName();
									}
								}
								category = util.getPatientPayerType(pId, eId);
							}
							if (resultVO.getLabSampleMcTbl() != null) {
								collectedDate = sdfH.format(resultVO
										.getLabSampleMcTbl()
										.getTimeOfCollection());
							}
							if (resultVO.getLabSampleMcTbl() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null
									&& resultVO.getLabSampleMcTbl()
											.getDateOfAck() != null) {
								receivedDate = sdfH.format(resultVO
										.getLabSampleMcTbl().getDateOfAck());
							}

							if (nablLogoFlag) {
								Image qrimg = Image.getInstance(request
										.getRealPath("/")
										+ "/images/NABL_LOGO_NEW.jpg");
								Image logoAndAddress = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
								logoAndAddress.scaleToFit(420, 820);
								logoAndAddress.setAbsolutePosition(450, 700); 
								logoAndAddress.setAlignment(Image.ALIGN_RIGHT);
								logoAndAddress.setWidthPercentage(80);
								float[] widths11 = { 1f };
								PdfPTable table5 = new PdfPTable(widths11);
								table5.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								qrimg.scaleToFit(80, 80);
								qrimg.setAbsolutePosition(10, 95); 
								qrimg.setWidthPercentage(20);
								qrimg.setAlignment(Image.ALIGN_LEFT);
								PdfPCell n11HHImg = new PdfPCell();
								n11HHImg.setBorder(PdfPCell.NO_BORDER);
								Paragraph p = new Paragraph();
								p.add(new Chunk(logoAndAddress, 0, 0));
								p.add(new Chunk(qrimg, 0, 0));
								n11HHImg.addElement(p);
								table5.addCell(n11HHImg);
								PdfPCell z1 = new PdfPCell(table5);
								z1.setPadding(0);
								z1.setBorderWidth(0f);
								z1.setLeading(0f, 0f);
								z1.disableBorderSide(Rectangle.LEFT);
								z1.disableBorderSide(Rectangle.RIGHT);
								z1.disableBorderSide(Rectangle.BOTTOM);
								z1.disableBorderSide(Rectangle.TOP);
								htable.addCell(z1);
							}
							float[] widths = { 0.25f, 0.45f, 0.20f, 0.3f };
							PdfPTable table = new PdfPTable(widths);
							table.getDefaultCell().setBorder(Rectangle.BOX);
							table.setWidthPercentage(100);

							if (!uniqueID.equals("")) {
								PdfPCell f1 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f2 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f3 = new PdfPCell(new Paragraph(" ",
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell f4 = new PdfPCell(new Paragraph(""
										+ uniqueID,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								f1.disableBorderSide(Rectangle.BOX);
								f2.disableBorderSide(Rectangle.BOX);
								f3.disableBorderSide(Rectangle.BOX);
								f4.disableBorderSide(Rectangle.BOX);
								table.addCell(f1);
								table.addCell(f2);
								table.addCell(f3);
								table.addCell(f4);
							}

							PdfPCell a1 = new PdfPCell(new Paragraph(
									"Patient Name", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell a2 = new PdfPCell(new Paragraph(" "
									+ patName, FontFactory.getFont("Calibri",
									11, Font.BOLD, Color.BLACK)));
							PdfPCell a3 = new PdfPCell(new Paragraph("Age/Sex",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell a4 = new PdfPCell(new Paragraph(" " + age
									+ " / " + genderSingleL,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							a1.disableBorderSide(Rectangle.BOX);
							a2.disableBorderSide(Rectangle.BOX);
							a3.disableBorderSide(Rectangle.BOX);
							a4.disableBorderSide(Rectangle.BOX);
							table.addCell(a1);
							table.addCell(a2);
							table.addCell(a3);
							table.addCell(a4);

							PdfPCell b1 = new PdfPCell(new Paragraph(
									"Patient ID", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell b2 = new PdfPCell(new Paragraph(" " + pId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell b3 = new PdfPCell(new Paragraph(
									"Visit ID", FontFactory.getFont("Calibri",
											11, Font.NORMAL, Color.BLACK)));
							PdfPCell b4 = new PdfPCell(new Paragraph(" " + eId,
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							b1.disableBorderSide(Rectangle.BOX);
							b2.disableBorderSide(Rectangle.BOX);
							b3.disableBorderSide(Rectangle.BOX);
							b4.disableBorderSide(Rectangle.BOX);
							table.addCell(b1);
							table.addCell(b2);
							table.addCell(b3);
							table.addCell(b4);

							String epType = "IP,ER,DC";
							if (epType.contains(eId.substring(0, 2))) {
								PdfPCell c11 = new PdfPCell(new Paragraph(
										"Location", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c12 = new PdfPCell(new Paragraph(" "
										+ location,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								PdfPCell c13 = new PdfPCell(new Paragraph(
										"Bed No", FontFactory.getFont(
												"Calibri", 11, Font.NORMAL,
												Color.BLACK)));
								PdfPCell c14 = new PdfPCell(new Paragraph(" "
										+ bedName,
										FontFactory.getFont("Calibri", 11,
												Font.NORMAL, Color.BLACK)));
								c11.disableBorderSide(Rectangle.BOX);
								c12.disableBorderSide(Rectangle.BOX);
								c13.disableBorderSide(Rectangle.BOX);
								c14.disableBorderSide(Rectangle.BOX);
								table.addCell(c11);
								table.addCell(c12);
								table.addCell(c13);
								table.addCell(c14);
							}

							PdfPCell d1 = new PdfPCell(new Paragraph(
									"Ref.Doctor", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell d2 = new PdfPCell(new Paragraph(" "
									+ consDr, FontFactory.getFont("Calibri",
									11, Font.BOLD, Color.BLACK)));
							PdfPCell d3 = new PdfPCell(new Paragraph(
									"Category", FontFactory.getFont("Calibri",
											11, Font.NORMAL, Color.BLACK)));
							PdfPCell d4 = new PdfPCell(new Paragraph(" "
									+ category, FontFactory.getFont("Calibri",
									11, Font.NORMAL, Color.BLACK)));
							d1.disableBorderSide(Rectangle.BOX);
							d2.disableBorderSide(Rectangle.BOX);
							d3.disableBorderSide(Rectangle.BOX);
							d4.disableBorderSide(Rectangle.BOX);
							table.addCell(d1);
							table.addCell(d2);
							table.addCell(d3);
							table.addCell(d4);

							PdfPCell e1 = new PdfPCell(new Paragraph(
									"Sample Coll.On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e2 = new PdfPCell(new Paragraph(" "
									+ collectedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell e3 = new PdfPCell(new Paragraph(
									"Sample Received", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell e4 = new PdfPCell(new Paragraph(" "
									+ receivedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							e1.disableBorderSide(Rectangle.BOX);
							e2.disableBorderSide(Rectangle.BOX);
							e3.disableBorderSide(Rectangle.BOX);
							e4.disableBorderSide(Rectangle.BOX);
							table.addCell(e1);
							table.addCell(e2);
							table.addCell(e3);
							table.addCell(e4);
							PdfPCell f1 = new PdfPCell(new Paragraph(
									"Reported On", FontFactory.getFont(
											"Calibri", 11, Font.NORMAL,
											Color.BLACK)));
							PdfPCell f2 = new PdfPCell(new Paragraph(""
									+ reportedDate, FontFactory.getFont(
									"Calibri", 11, Font.NORMAL, Color.BLACK)));
							PdfPCell f3 = new PdfPCell(new Paragraph("",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							PdfPCell f4 = new PdfPCell(new Paragraph(" ",
									FontFactory.getFont("Calibri", 11,
											Font.NORMAL, Color.BLACK)));
							f1.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f3.disableBorderSide(Rectangle.BOX);
							f4.disableBorderSide(Rectangle.BOX);
							table.addCell(f1);
							table.addCell(f2);
							table.addCell(f3);
							table.addCell(f4);

							PdfPCell p1 = new PdfPCell(table);
							p1.setPadding(0);
							p1.setBorderWidth(1f);
							p1.setLeading(0f, 0f);
							htable.addCell(p1);
						}

						if (resultVO.getEpisodeServiceRenderedTbl() != null) {
						}
						if (resultVO.getPrefixType() != null) {
						}
						if (resultVO.getPatientDetailsTbl() != null
								&& resultVO.getPatientDetailsTbl()
										.getMasterGenderTbl() != null) {
							genderDesc = resultVO.getPatientDetailsTbl()
									.getMasterGenderTbl().getGenderDesc();
						}
						if (resultVO.getMasterTestParametersTbl() != null
								&& resultVO.getMasterTestParametersTbl()
										.getResultType() != null) {
							resultType = resultVO.getMasterTestParametersTbl()
									.getResultType();
						}

						if (resultVO
								.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
								&& groupID.equals("")) {
							groupID = resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
									.getMaterialServiceSpId();
							PdfPCell k2g = new PdfPCell(
									new Paragraph(
											""
													+ resultVO
															.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
															.getMaterialDesc(),
											FontFactory.getFont("Calibri", 12,
													Font.BOLD, Color.BLACK)));
							k2g.setColspan(5);
							k2g.setBorder(PdfPCell.NO_BORDER);
							k2g.disableBorderSide(Rectangle.BOX);
							k2g.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							table1.addCell(k2g);
							if (resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
									&& resultVO
											.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
											.getMasterMethodologySpTbl() != null
									&& resultVO
											.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc() != null) {
							}
						}

						if (resultVO != null) { // Direct Test
							if (index == 1) {
								String deptname=resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
								float[] wg	=	{1f};
								PdfPTable gg 		= 	new PdfPTable(wg);
								gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								gg.setWidthPercentage(100);
								PdfPCell sg = new PdfPCell(new Paragraph(deptname,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
								sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								sg.disableBorderSide(Rectangle.BOX);
								gg.addCell(sg);
								PdfPCell eor =	new PdfPCell(gg);
								eor.setPadding(0);
								eor.setBorderWidth(0f);
								htable.addCell(eor);
								PdfPCell k1t = new PdfPCell(new Paragraph(
										"Test Name", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k1t.disableBorderSide(Rectangle.BOX);
								PdfPCell k2t = new PdfPCell(new Paragraph(
										"Results", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k2t.disableBorderSide(Rectangle.BOX);
								PdfPCell k3t = new PdfPCell(new Paragraph(
										"Units", FontFactory.getFont("Calibri",
												11, Font.BOLD, Color.BLACK)));
								k3t.disableBorderSide(Rectangle.BOX);
								PdfPCell k4t = new PdfPCell(new Paragraph(
										"Ref.Range", FontFactory.getFont(
												"Calibri", 11, Font.BOLD,
												Color.BLACK)));
								k4t.disableBorderSide(Rectangle.BOX);
								k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(k1t);
								table1.addCell(k2t);
								table1.addCell(k3t);
								table1.addCell(k4t);
							}
							if (resultVO
									.getMsMatServiceHeaderSpTblByMatTestGroupSpId() != null
									&& resultVO.getMasterTestTbl() != null) {
								groupSubHead = ldao
										.getGroupSubHeading(
												resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()
														.getMaterialServiceSpId(),
												resultVO.getMasterTestTbl()
														.getTestId());
							}
							if (groupSubHead != null) {
								if (groupSubHead.equals("")
										|| groupSubHeadTemp
												.equalsIgnoreCase(groupSubHead)) {
									groupSubHeadTemp = groupSubHead;
									if (groupSubHead.equals("")) {
										PdfPCell k1tgg = new PdfPCell(
												new Paragraph(groupSubHead,
														FontFactory.getFont(
																"Calibri", 10,
																Font.BOLD,
																Color.BLACK)));
										k1tgg.setColspan(4);
										k1tgg.disableBorderSide(Rectangle.BOX);

										table1.addCell(k1tgg);
									}
								} else {
									groupSubHeadTemp = groupSubHead;
									PdfPCell k1tg = new PdfPCell(new Paragraph(
											groupSubHead, FontFactory.getFont(
													"Calibri", 10, Font.BOLD,
													Color.BLACK)));
									k1tg.setColspan(4);
									
									k1tg.disableBorderSide(Rectangle.BOX);

									table1.addCell(k1tg);
								}
							} else {
								groupSubHead = "";
								groupSubHeadTemp = "";
							}
							if (resultType.equalsIgnoreCase("Value")) {
								Session session2 = HibernateUtil
										.getSessionFactory().openSession();
								try {
									//session2.beginTransaction();
									diag = ldao
											.getParameterValues(
													resultVO.getMasterTestParametersTbl()
															.getTestParamId(),
													genderDesc,
													resultVO.getPatientDetailsTbl()
															.getDob(),
													session2,
													resultVO.getEpisodeServiceRenderedTbl()
															.getGeneratedDate());
									//session2.getTransaction().commit();
								} catch (Exception e) {
									util.printStackTraceMessage(e);
									log.error(e);
								} finally {
									if (session2.isOpen()) {
										session2.close();
									}
								}
							//}
							Iterator itd = diag.iterator();
							float[] widthsInner3 = { 1f };
							PdfPTable table3 = new PdfPTable(
									widthsInner3);
							table3.getDefaultCell().setBorder(
									PdfPCell.NO_BORDER);
							table3.setWidthPercentage(100);
							while (itd.hasNext()) {
								ParametersValueTbl paramObj = (ParametersValueTbl) itd
										.next();
								/*if (paramObj.getPrefix() != null
										&& !paramObj.getPrefix()
												.equals("critical")) {*/
								Double val1 = 0.0d, val2 = 0.0d;
									
									if (paramObj.getValue1() != null) {
										if (testtemp
												.equalsIgnoreCase("No of cells counted")
												&& temp.length() <= 50) {
											val1 = 0d;
										} else {
											val1 = paramObj.getValue1();
										}
									}
									if (paramObj.getValue2() != null) {
										if (testtemp
												.equalsIgnoreCase("No of cells counted")
												&& temp.length() <= 50) {
											val2 = 0d;
										} else {
											val2 = paramObj.getValue2();
										}
									}
									String prefix = "", sufix = "";
									
									if (paramObj.getPrefixDesc() != null
											&& !paramObj
													.getPrefixDesc()
													.equals("")) {
										prefix = paramObj
												.getPrefixDesc();
									}
									if (paramObj.getSuffix() != null
											&& !paramObj.getSuffix().equals("NULL") && !paramObj.getSuffix()
													.equals("")) {
										sufix = paramObj.getSuffix();
									}
									
									Paragraph i2 = null;
									if (val2 > 0 && !val1.equals("")
											&& !val2.equals("")) {
										i2 = new Paragraph(prefix
												+ val1 + " - " + val2
												+ sufix,
												FontFactory.getFont(
														"Calibri", 10,
														Font.NORMAL,
														Color.BLACK));
									} else if (val1 <= 0 && val2 > 0 && !val1.equals("")
											&& !val2.equals("")) {
										i2 = new Paragraph(prefix
												+ "0.0" + " - " + val2
												+ sufix,
												FontFactory.getFont(
														"Calibri", 10,
														Font.NORMAL,
														Color.BLACK));
									}else if (val1 > 0 && val2 <= 0){
										i2 = new Paragraph(prefix + val1,
												FontFactory.getFont(
														"Calibri", 10,
														Font.NORMAL,
														Color.BLACK));
									}else if (val1 > 0 && val2 > 0 && !val1.equals("")
											&& !val2.equals("")){
										i2 = new Paragraph(prefix
												+ val1 + " " + val2 + sufix,
												FontFactory.getFont(
														"Calibri", 10,
														Font.NORMAL,
														Color.BLACK));
									}
									fontForManualResult = util.getFontForManualResult(paramObj, patientId, genderSingleL, resultVO.getManualResult());
									if(i2!=null)
									table3.addCell(i2);
								//}
							}
							//if (resultType.equalsIgnoreCase("Value")) {
								
								if (diag != null && diag.size() > 0) {
									float[] widthsDR = { 0.55f, 0.12f, 0.28f,
											0.15f };
									PdfPTable table12 = new PdfPTable(widthsDR);
									table12.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table12.setWidthPercentage(100);

									String testDesc = resultVO
											.getMasterTestTbl().getTestDesc();
									if (resultVO.getMasterTestParametersTbl()
											.getNablValue() == 0) {
										testDesc = testDesc;
									}
									PdfPCell h1 = new PdfPCell(new Paragraph(
											testDesc, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h1.disableBorderSide(Rectangle.BOX);
									String methodName = "";
									if (resultVO.getMasterTestTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl() != null
											&& resultVO
													.getMasterTestTbl()
													.getMasterMethodologySpTbl()
													.getMethodologySpDesc() != null) {
										methodName = resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc();
									}

									PdfPCell h2 = null;
									if (fontForManualResult && resultVO.getManualResult() != null
											&& resultVO.getPrefixType() != null
											&& resultVO.getPrefixType()
													.equalsIgnoreCase("N")) {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.NORMAL,
														Color.BLACK)));
									} else {
										h2 = new PdfPCell(new Paragraph(
												resultVO.getManualResult(),
												FontFactory.getFont("Calibri",
														10, Font.BOLD,
														Color.BLACK)));
									}
									if(fontForManualResult) {
										h2 = new PdfPCell(
											new Paragraph(resultVO.getManualResult(),
												FontFactory.getFont("Calibri",10,
													Font.NORMAL,Color.BLACK)));
									}else {
										h2 = new PdfPCell(
											new Paragraph(resultVO.getManualResult(),
												FontFactory.getFont("Calibri",10,
													Font.BOLD,Color.BLACK)));
									}
									h2.disableBorderSide(Rectangle.BOX);
									String resultUom = "";
									if (resultVO.getMasterTestParametersTbl() != null
											&& resultVO
													.getMasterTestParametersTbl()
													.getMasterUomSpTbl() != null) {
										resultUom = resultVO
												.getMasterTestParametersTbl()
												.getMasterUomSpTbl()
												.getUomSpDesc();
									}
									PdfPCell h3 = new PdfPCell(new Paragraph(
											resultUom, FontFactory.getFont(
													"Calibri", 10, Font.NORMAL,
													Color.BLACK)));
									h3.disableBorderSide(Rectangle.BOX);
									/*Iterator itd = diag.iterator();
									float[] widthsInner3 = { 1f };
									PdfPTable table3 = new PdfPTable(
											widthsInner3);
									table3.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table3.setWidthPercentage(100);*/
									if (resultVO.getManualResult() != null
											&& !resultVO.getManualResult()
													.equalsIgnoreCase("")) {
										man = resultVO.getManualResult();
									} else {
										man = "";
									}
									if (testDesc
											.equalsIgnoreCase("No of cells counted")) {
										testtemp = testDesc;
										temp = man;
									}
									/*while (itd.hasNext()) {
										ParametersValueTbl paramObj = (ParametersValueTbl) itd
												.next();
										if (paramObj.getPrefix() != null
												&& !paramObj.getPrefix()
														.equals("critical")) {
											String val1 = "", val2 = "";
											
											if (paramObj.getValue1() != null) {
												if (testtemp
														.equalsIgnoreCase("No of cells counted")
														&& temp.length() <= 50) {
													val1 = "";
												} else {
													val1 = paramObj.getValue1()
															.toString();
												}
											}
											if (paramObj.getValue2() != null) {
												if (testtemp
														.equalsIgnoreCase("No of cells counted")
														&& temp.length() <= 50) {
													val2 = "";
												} else {
													val2 = paramObj.getValue2()
															.toString();
												}
											}
											String prefix = "", sufix = "";
											
											if (paramObj.getPrefixDesc() != null
													&& !paramObj
															.getPrefixDesc()
															.equals("")) {
												prefix = paramObj
														.getPrefixDesc();
											}
											if (paramObj.getSuffix() != null
													&& !paramObj.getSuffix().equals("NULL") && !paramObj.getSuffix()
															.equals("")) {
												sufix = paramObj.getSuffix();
											}
											Paragraph i2 = null;
											if (!val1.equals("")
													&& !val2.equals("")) {
												i2 = new Paragraph(prefix
														+ val1 + " - " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));
											} else {
												i2 = new Paragraph(prefix
														+ val1 + " " + val2
														+ sufix,
														FontFactory.getFont(
																"Calibri", 10,
																Font.NORMAL,
																Color.BLACK));

											}

											table3.addCell(i2);
										}
									}*/
									table1.addCell(h1);
									table1.addCell(h2);
									if (critical
											&& critList.contains(matTestId)) {
										table1.addCell(" ");
										table1.addCell(" ");
									} else {
										table1.addCell(h3);
										table1.addCell(table3);
									}

									if (methodName != null
											&& !methodName.equalsIgnoreCase("")) {
										PdfPCell meth1 = new PdfPCell(
												new Paragraph("Method:    "
														+ methodName,
														FontFactory.getFont(
																"Calibri", 10,
																Font.ITALIC,
																Color.BLACK)));
										meth1.setPaddingTop(0f);
										meth1.disableBorderSide(Rectangle.BOX);
										table1.addCell(meth1);
										table1.addCell(" ");
										table1.addCell(" ");
										table1.addCell(" ");
									}

									diag.clear();
								} else {
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
									table1.addCell("");
								}
							} else if (resultType.equalsIgnoreCase("Fixed")) {
								float[] widthsDR = { 0.7f, 0.15f, 0.30f, 0.30f };
								PdfPTable table13 = new PdfPTable(widthsDR);
								table13.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table13.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl()
										.getTestDesc();
								if (resultVO.getMasterTestParametersTbl()
										.getNablValue() == 0) {
									testDesc = testDesc;
								}
								PdfPCell h1 = new PdfPCell(new Paragraph(
										testDesc, FontFactory.getFont(
												"Calibri", 10, Font.NORMAL,
												Color.BLACK)));
								h1.disableBorderSide(Rectangle.BOX);
								table1.addCell(h1);
								String methodName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								PdfPCell h2 = null;// new PdfPCell(new
								if (fontForManualResult && resultVO.getManualResult() != null && resultVO.getPrefixType() != null 
										&& resultVO.getPrefixType()
												.equalsIgnoreCase("N")) {
									h2 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								} else {
									h2 = new PdfPCell(new Paragraph(
											resultVO.getManualResult(),
											FontFactory.getFont("Calibri", 10,
													Font.BOLD, Color.BLACK)));
								}
								if(fontForManualResult) {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.NORMAL,Color.BLACK)));
								}else {
									h2 = new PdfPCell(
										new Paragraph(resultVO.getManualResult(),
											FontFactory.getFont("Calibri",10,
												Font.BOLD,Color.BLACK)));
								}
								h2.disableBorderSide(Rectangle.BOX);
								table1.addCell(h2);
								table1.addCell("---");
								table1.addCell("---");

								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
								}
							} else {
								float[] widthsDR = { 0.7f, 0.45f, 0.15f, 0.15f };
								PdfPTable table4 = new PdfPTable(widthsDR);
								table4.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								float[] widthsDRgg = { 1f };
								PdfPTable table4g = new PdfPTable(widthsDRgg);
								table4g.getDefaultCell().setBorder(
										PdfPCell.NO_BORDER);
								table4g.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl()
										.getTestDesc();
								if (resultVO.getMasterTestParametersTbl()
										.getNablValue() == 0) {
									testDesc = testDesc;
								}
								PdfPCell n1 = new PdfPCell(new Paragraph(
										testDesc, FontFactory.getFont(
												"Calibri", 10, Font.NORMAL,
												Color.BLACK)));
								n1.disableBorderSide(Rectangle.BOX);
								table1.addCell(n1);
								String methodName = "";
								if (resultVO.getMasterTestTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl() != null
										&& resultVO
												.getMasterTestTbl()
												.getMasterMethodologySpTbl()
												.getMethodologySpDesc() != null) {
									methodName = resultVO
											.getMasterTestTbl()
											.getMasterMethodologySpTbl()
											.getMethodologySpDesc();
								}
								PdfPCell n2 = null;
								if (resultVO.getManualResult() != null) {
									Document  manualResult = Jsoup.parse(resultVO.getManualResult());
									n2 = new PdfPCell(new Paragraph(manualResult.text(),
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));

								} else {
									n2 = new PdfPCell(new Paragraph("",
											FontFactory.getFont("Calibri", 10,
													Font.NORMAL, Color.BLACK)));
								}
								if (n2 != null) {
									n2.disableBorderSide(Rectangle.BOX);
								}
								table1.addCell(n2);
								table1.addCell(" ");
								table1.addCell(" ");
								if (methodName != null
										&& !methodName.equalsIgnoreCase("")) {
									PdfPCell meth1 = new PdfPCell(
											new Paragraph("Method:    "
													+ methodName,
													FontFactory.getFont(
															"Calibri", 10,
															Font.ITALIC,
															Color.BLACK)));
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
								}
							}
							index++;
						}
					}
					// For
					PdfPCell p12 = new PdfPCell(table1);
					p12.setPadding(4);
					p12.setBorderWidth(0f);
					htable.addCell(p12);
					htable.setHeaderRows(1);

					// document.add(new
					float[] width = { 0.3f, 0.8f, 0.3f };
					PdfPTable table4 = new PdfPTable(width);
					table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table4.setWidthPercentage(100);
					PdfPCell tt = new PdfPCell(new Paragraph(""));
					tt.setColspan(3);
					tt.disableBorderSide(Rectangle.TOP);
					tt.disableBorderSide(Rectangle.LEFT);
					tt.disableBorderSide(Rectangle.RIGHT);
					tt.disableBorderSide(Rectangle.BOTTOM);
					table4.addCell(tt);
					if (machineName != null && !machineName.equals("")) {
						PdfPCell j1g = new PdfPCell(new Paragraph(
								"This Test is Performed on " + machineName,
								FontFactory.getFont("Calibri", 9, Font.BOLD,
										Color.BLACK)));
						j1g.setColspan(3);
						j1g.setBorder(PdfPCell.NO_BORDER);
						table4.addCell(j1g);
					}
					if (finalComments != null && !finalComments.trim().equals("")) {
					    Paragraph label = new Paragraph("Comments :", 
					        FontFactory.getFont("Calibri", 10, Font.NORMAL, Color.BLACK));
					    Paragraph value = new Paragraph(finalComments,
					        FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.NORMAL, Color.BLACK));
					    value.setIndentationLeft(55f); 
					    PdfPCell labelCell = new PdfPCell(label);
					    labelCell.setBorder(PdfPCell.NO_BORDER);
					    labelCell.setVerticalAlignment(Element.ALIGN_TOP);
					    labelCell.setPadding(6f);
					    PdfPCell valueCell = new PdfPCell(value);
					    valueCell.setBorder(PdfPCell.NO_BORDER);
					    valueCell.setPadding(6f);
					    PdfPTable commentsTable = new PdfPTable(new float[] {0.22f, 0.78f});
					    commentsTable.setWidthPercentage(100f);
					    commentsTable.addCell(labelCell);
					    commentsTable.addCell(valueCell);
					    PdfPCell wrapperCell = new PdfPCell(commentsTable);
					    wrapperCell.setBorder(PdfPCell.NO_BORDER);
					    wrapperCell.setColspan(3);
					    table4.addCell(wrapperCell);
					}
					// test
					PdfPCell p12L = new PdfPCell(table4);
					p12L.disableBorderSide(Rectangle.LEFT);
					p12L.disableBorderSide(Rectangle.RIGHT);
					p12L.disableBorderSide(Rectangle.BOTTOM);
					p12L.disableBorderSide(Rectangle.TOP);
					p12L.setLeading(0f, 0f);
					htable.addCell(p12L);

					// end of report department wise should come that's way
					// written here
					float[] wg = { 1f };
					PdfPTable gg = new PdfPTable(wg);
					gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					gg.setWidthPercentage(100);
					PdfPCell sg = new PdfPCell(new Paragraph(
							"-----------: End of Report :------------",
							FontFactory.getFont("Calibri", 9, Font.NORMAL,
									Color.BLACK)));
					sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					sg.disableBorderSide(Rectangle.BOX);
					gg.addCell(sg);
					PdfPCell eor = new PdfPCell(gg);
					eor.setPadding(0);
					eor.setBorderWidth(0f);
					htable.addCell(eor);

					float[] widthsDR1 = { 0.5f, 0.5f };
					PdfPTable table41 = new PdfPTable(widthsDR1);
					table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table41.setWidthPercentage(100);
					
					// NOTES
					PdfPCell NOTE1 = new PdfPCell(
							new Paragraph(
									"Note: Clinically correlate.Kindly discuss if necessary",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE1.setColspan(2);
					NOTE1.setBorder(PdfPCell.NO_BORDER);
					NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE1);
					PdfPCell NOTE3 = new PdfPCell(new Paragraph("Typed By:"
							+ recordedBy + ";   Checked By:" + checkedBy,
							FontFactory.getFont("Calibri", 7, Font.NORMAL,
									Color.BLACK)));
					NOTE3.setColspan(2);
					NOTE3.setBorder(PdfPCell.NO_BORDER);
					NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE3);
					PdfPCell NOTE2 = new PdfPCell(
							new Paragraph(
									"This report relates to the material submitted in the Lab",
									FontFactory.getFont("Calibri", 8,
											Font.NORMAL, Color.BLACK)));
					NOTE2.setColspan(2);
					NOTE2.setBorder(PdfPCell.NO_BORDER);
					NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE2);
					PdfPCell NOTE4 = new PdfPCell(
							new Paragraph(
									"IF TEST MARKED WITH * ARE NOT IN THE ACCREDITED SCOPE OF THE LABORATORY",
									FontFactory.getFont("Calibri", 7,
											Font.NORMAL, Color.BLACK)));
					NOTE4.setColspan(2);
					NOTE4.setBorder(PdfPCell.NO_BORDER);
					NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell("");
					// test 2
					PdfPCell p12LH = new PdfPCell(table41);
					p12LH.disableBorderSide(Rectangle.LEFT);
					p12LH.disableBorderSide(Rectangle.RIGHT);
					p12LH.disableBorderSide(Rectangle.BOTTOM);
					p12LH.disableBorderSide(Rectangle.TOP);
					p12LH.setLeading(0f, 0f);
					htable.addCell(p12LH);

					if (!ammendum.equals("")) {
						float[] wg1 = { 1f };
						PdfPTable gg1 = new PdfPTable(wg1);
						gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						gg1.setWidthPercentage(100);
						PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						sgh.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sgh);

						PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,
								FontFactory.getFont("Calibri", 9, Font.NORMAL,
										Color.BLACK)));
						sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						sg1.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sg1);

						if (ammendBySig != null && ammendBySig.length > 0) {
							Image qrimg = Image.getInstance(ammendBySig);
							qrimg.scaleToFit(80, 70);
							qrimg.setAlignment(Image.ALIGN_RIGHT);
							PdfPCell n11HHImg = new PdfPCell();
							n11HHImg.setBorder(PdfPCell.NO_BORDER);
							n11HHImg.setFixedHeight(85f);
							n11HHImg.addElement(qrimg);
							n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							gg1.addCell(n11HHImg);
						} else {
							gg1.addCell("");
						}
						PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						n21.setBorder(PdfPCell.NO_BORDER);
						n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n21);
						PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,
								FontFactory.getFont("Calibri", 12, Font.BOLD,
										Color.BLACK)));
						n1G.setBorder(PdfPCell.NO_BORDER);
						n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1G);
						PdfPCell n111g = new PdfPCell(new Paragraph(
								ammendByDesig, FontFactory.getFont("Calibri",
										11, Font.BOLD, Color.BLACK)));
						n111g.setBorder(PdfPCell.NO_BORDER);
						n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n111g);
						PdfPCell slrg = new PdfPCell(new Paragraph(
								ammendByRegNum, FontFactory.getFont("Calibri",
										8, Font.NORMAL, Color.BLACK)));
						slrg.setBorder(PdfPCell.NO_BORDER);
						slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(slrg);

						PdfPCell eor1 = new PdfPCell(gg1);
						eor1.setPadding(0);
						eor1.setBorderWidth(0f);
						htable.addCell(eor1);
					}

					if (secLvlAuthSig != null && secLvlAuthSig.length > 0) {
						Image qrimg = Image.getInstance(secLvlAuthSig);
						qrimg.scaleToFit(80, 70);
						qrimg.setAlignment(Image.ALIGN_LEFT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(85f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n11HHImg);
					} else {
						table41.addCell("");
					}
					if (hodSignature != null && hodSignature.length > 0) {
						Image qrimg = Image.getInstance(hodSignature);
						qrimg.scaleToFit(80, 70);
						qrimg.setAlignment(Image.ALIGN_RIGHT);
						PdfPCell n11HHImg = new PdfPCell();
						n11HHImg.setBorder(PdfPCell.NO_BORDER);
						n11HHImg.setFixedHeight(85f);
						n11HHImg.addElement(qrimg);
						n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n11HHImg);
					} else {
						table41.addCell("");
					}
					if (hodName != null && !hodName.equals("")) {
						PdfPCell n1GN1 = new PdfPCell(new Paragraph("    ",
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						n1GN1.setBorder(PdfPCell.NO_BORDER);
						n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n1GN1);
						PdfPCell n21g = new PdfPCell(new Paragraph("Dated : "
								+ authorizedDate, FontFactory.getFont(
								"Calibri", 8, Font.NORMAL, Color.BLACK)));
						n21g.setBorder(PdfPCell.NO_BORDER);
						n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell("");
						PdfPCell n1GN = new PdfPCell(new Paragraph("      ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN.setBorder(PdfPCell.NO_BORDER);
						n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(n1GN);
						PdfPCell n1GN11a = new PdfPCell(new Paragraph("     ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN11a.setBorder(PdfPCell.NO_BORDER);
						n1GN11a.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN11a);
						PdfPCell n1GN11 = new PdfPCell(new Paragraph("",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n1GN11.setBorder(PdfPCell.NO_BORDER);
						n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN11);
						PdfPCell n111gn11 = new PdfPCell(new Paragraph("    ",
								FontFactory.getFont("Calibri", 13, Font.BOLD,
										Color.BLACK)));
						n111gn11.setBorder(PdfPCell.NO_BORDER);
						n111gn11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n111gn11);
						PdfPCell n111gn = null;
						PdfPCell n1GN13 = null;
						PdfPCell n1GN12 = null;
						if (secLvlAuthBy != null && !secLvlAuthBy.equals("")) {
							n111gn = new PdfPCell(new Paragraph("    "
									+ secLvlAuthBy + "    ",
									FontFactory.getFont("Calibri", 12,
											Font.BOLD, Color.BLACK)));
						} else {
							n111gn = new PdfPCell(new Paragraph("    "
									+ authorizedBy + "    ",
									FontFactory.getFont("Calibri", 12,
											Font.BOLD, Color.BLACK)));
							n1GN13 = new PdfPCell(new Paragraph("\n"));
							n1GN12 = new PdfPCell(new Paragraph(
									drQualification, FontFactory.getFont(
											"Calibri", 13, Font.BOLD,
											Color.BLACK)));

						}
						n111gn.setBorder(PdfPCell.NO_BORDER);
						n111gn.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n111gn);
						n1GN13.setBorder(PdfPCell.NO_BORDER);
						n1GN13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN13);
						n1GN12.setBorder(PdfPCell.NO_BORDER);
						n1GN12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n1GN12);
						PdfPCell n111gn1 = new PdfPCell(new Paragraph(
								authDesig, FontFactory.getFont("Calibri", 12,
										Font.BOLD, Color.BLACK)));
						n111gn1.setBorder(PdfPCell.NO_BORDER);
						n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(n111gn1);
						PdfPCell slrgn = new PdfPCell(new Paragraph(
								secAuthRegNum, FontFactory.getFont("Calibri",
										8, Font.NORMAL, Color.BLACK)));
						slrgn.setBorder(PdfPCell.NO_BORDER);
						slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						table41.addCell(slrgn);
						PdfPCell slrgn1 = new PdfPCell(new Paragraph(regNum,
								FontFactory.getFont("Calibri", 8, Font.NORMAL,
										Color.BLACK)));
						slrgn1.setBorder(PdfPCell.NO_BORDER);
						slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table41.addCell(slrgn1);
					} else {
						table41.addCell("");
					}

					list.clear();
				}// if list

				document.add(htable);

			}// main list
			document.close();
			PdfReader reader = new PdfReader(str);
			/*String str1 = request.getRealPath("/") + "/Prints/labPrint"
					+ patientId + "" + serRenId + "CHL" + ".pdf";*/
			String str1 = request.getRealPath("/") + "/Prints/"+random4Digits+"labPrint"
					+ patientId + "" + serRenId + "CHL" + ".pdf";
			/*FileOutputStream outputStream2 = new FileOutputStream(str1);
			PdfStamper stamper = new PdfStamper(reader, outputStream2);*/
			PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(
					str1));
			PdfContentByte under = null;
			int totalPages = reader.getNumberOfPages();

			for (int page = 1; page <= totalPages; page++) {
				under = stamper.getUnderContent(page);
				String pageXofY = String.format("Page %d of %d", page,
						totalPages);
				Phrase explanation3 = new Phrase(pageXofY, new Font(
						Font.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				ColumnText.showTextAligned(under,
						com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500,
						55, 0);
			}
			// --
			int i = 0;
			String str2 = request.getRealPath("/")
					+ "/images/unauthorized_watermark3.jpg";
			Image waterMarkImage = Image.getInstance(str2);
			waterMarkImage.setAbsolutePosition(30f, 180f);
			waterMarkImage.scalePercent(30f);
			PdfContentByte add_watermark;
			while (i < totalPages) {
				i++;
				add_watermark = stamper.getUnderContent(i);
				add_watermark.addImage(waterMarkImage);
			}
			// ---
			//ouputstream1.flush();
			//outputStream2.flush();
			reader.close();
			stamper.close();
			//ouputstream1.close();
			//outputStream2.close();
			response.setContentType("APPLICATION/pdf");

			request.setAttribute("printFormId", random4Digits+"labPrint" + patientId + ""
					+ serRenId + "CHL");

		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	public void getLabPrintServerReportsSave(ArrayList listObj, String patientId,String episodeId, String orderId, String barcodeId,String serRenId, String issuedTo, HttpServletRequest request,HttpServletResponse response, String logoStatus,LabResultMcTbl loc) {
		try {
			int index	=	1;
			String microCheck	=	"";
			String panelID 				=	"";
			String groupID				=	"";
			String authorizedBy			=	"";
			String checkedBy			=	"";
			String hodName				=	"";
			String finalComments		=	"";
			String machineName			=	"";
			byte[] hodSignature			=	null;
			String secLvlAuthBy			=	"";
			String ammendum  = "";
			String ammendumBy = "";
			String ammendByDesig = "";
			String ammendByRegNum = "";
			byte[] ammendBySig		=	null;
			String ammendDate = ""; 
			String finalRemarks = "";
			String deptIDMiCro	=	"";
			Boolean banner=true;
			String deptNameCompare="";
			float[] hwidths={1f};
	        PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
			String deptID	=	"";
			ArrayList<LabResultMcTbl> list 		=	null;
			ArrayList deptList 	=	null;
			SimpleDateFormat sdfH	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Iterator listIT = listObj.iterator();
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);// left,right,top,bottom PageSize.A4, 40,12, 115, 10) 
			document.setMarginMirroring(true);
			document.setMarginMirroringTopBottom(true);
			String empId 			 = "";
			String str ="";
			String alias=loc.getEpisodeServiceRenderedTbl().getServiceAlias();
			
			episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(loc.getEpisodeDetailsTbl().getGeneratedDate());
			String envPath=System.getenv(GlobalConstants.HMIS_REPORTS_LOC);
			Path path = Paths.get(envPath+"/");
			Path path1 = Paths.get(envPath+"/"+patientId);
			Path path2 = Paths.get(envPath+"/"+patientId+"/"+episodeId);
			Path path3 = Paths.get(envPath+"/"+patientId+"/"+episodeId+"/Lab Reports");
			if (!Files.exists(path)) {
				Files.createDirectory(path);
			}else{
				System.out.println("REPORTS DIRECTORY ELSE 1");
			} 
			if(!Files.exists(path1)) {
				Files.createDirectory(path1);
			}else{
				System.out.println("REPORTS DIRECTORY ELSE 2");
			}
			if(!Files.exists(path2)){
	        	Files.createDirectory(path2);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 3");
	        }
			if(!Files.exists(path3)){
				Files.createDirectory(path3);
			}else{
				System.out.println("REPORTS DIRECTORY ELSE 4");
			}
			str = path3 + "/"+alias+"_"+serRenId+".pdf";
			PdfWriter.getInstance(document, new FileOutputStream(str));
			document.open();
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        }else{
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
			PdfPCell n1M11 	= 	new PdfPCell();
			n1M11.setBorder(PdfPCell.NO_BORDER);
			
			tableH.addCell(n1M11);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			tableH.setHeaderRows(1);
		    document.add(tableH);
		    
	        }
	        float[] headWidths={1f};
			PdfPTable taHead = new PdfPTable(headWidths);
			taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			taHead.setWidthPercentage(105);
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
	    	//tableH.addCell(n11HHImg1);
			
	    	Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			PdfPCell n1M11 	= 	new PdfPCell();
			n1M11.setBorder(PdfPCell.NO_BORDER);
			n1M11.addElement(pa);
			n1M11.addElement(pa1);	
			n1M11.addElement(pa11);	
			n1M11.addElement(pa12);
			//tableH.addCell(n1M11);
			PdfPCell n11HHImg12 = new PdfPCell();
			n11HHImg12.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg12);
		    document.add(tableH);
	    	
			float[] widthss={1f};
	        PdfPTable tableAdd = new PdfPTable(widthss);
	        tableAdd.getDefaultCell().setBorder(Rectangle.BOX);
	        tableAdd.setWidthPercentage(100);
			
			float[] widths={0.20f,0.03f,0.45f,0.19f,0.03f,0.20f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(Rectangle.BOX);
	        table.setWidthPercentage(100);
			
			HttpSession session 	= 	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Long	printCount		=	1l;
			int 	patCount		=	0;
			while (listIT.hasNext()) {
				Object[] object = (Object[]) listIT.next(); 
				patientId		=	object[0].toString();
				episodeId		=	object[1].toString();
				orderId			=	object[2].toString();
				serRenId		=	object[3].toString();
				if(object[4]!=null && !object[4].equals(""))
					issuedTo        =   object[4].toString();
				
				deptList				=	ldao.getDepartmentsFromServiceList(patientId, episodeId,orderId, null,serRenId);
				groupID = "";
				patCount++;
				
				Boolean deptNameFlag=false;
				ArrayList<ParametersValueTbl> diag	= null;
				String pId			=	"";
				String eId			=	"";
				String pTitle		=	"";
				String dTitle		=	"";
				String fName		=	"";
				String lName		=	"";
				String patName		=	"";
				String age			=	"";
				String genderDesc	=	"";
				String genderSingleL=	"";
				String resultType	=	"";
				String specimanType	=	"";
				String specimanTypeFianl =	"";
				String consDr		=	"";
				String location		=	"";
				String bedName		=	"";
				String collectedDate=	"";
				String receivedDate =	"";
				Integer	servicRenId		=  null;
				String reportedDate		=  null;
				String category     	 =  "";
				int i=0;
				if(deptList!=null && deptList.size()>0){
					for(i=0;i<deptList.size();i++){
						deptIDMiCro	=	deptList.get(i).toString();
						deptID	=	deptList.get(i).toString();
							list			=	ldao.getServiceListByDeptWithEditor(patientId, episodeId, orderId, barcodeId, serRenId,deptID);
					}
				}
				//Banner patient
				for (LabResultMcTbl resultVO	:list) {
					
					if(index==1 && banner){
						banner=false;
						if(resultVO.getPatientDetailsTbl()!=null){
							pId=resultVO.getPatientDetailsTbl().getPatientId();
							if(resultVO.getPatientDetailsTbl().getMasterTitleTbl()!=null && resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								pTitle	=	resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(resultVO.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	resultVO.getPatientDetailsTbl().getFirstName();
								fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
							}if( resultVO.getPatientDetailsTbl().getLastName()!=null){
								lName	=	 resultVO.getPatientDetailsTbl().getLastName();
							}
							patName	=	pTitle+" "+fName+" "+lName;
							if(resultVO.getPatientDetailsTbl().getDob()!=null){
								String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(resultVO.getPatientDetailsTbl().getDob()));
								if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
									String[] splited = agefull.split("Y");//Split the string by spaces
									if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
										age	=	splited[0]+"Y";
									}
									if(splited.length>0 &&  splited[1].trim()!=null && !splited[1].trim().equals("") ){
										String  splited1=splited[1];
										String[] splte={};
										if(splited1!=null && !splited1.equals("") && splited1.contains("M")){
											splte=splited1.split("M");
										}
										if(splte.length>0 &&  splte[0].trim()!=null && !splte[0].trim().equals("") ){
											age	=	age+" "+splte[0]+"M";
										}
									}
								}else{
									age	=	agefull;
								}
							}
							if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
								genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								if(genderDesc.equalsIgnoreCase("Male")){
									genderSingleL	=	"M";
								}else{
									genderSingleL	=	"F";
								}
							}
							if(resultVO.getPatientDetailsTbl().getMasterNationalityTbl()!=null){
							}
							
						}
						if(resultVO.getMachineName()!=null){
							machineName	=	resultVO.getMachineName();
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null) {											
							empId	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
							empId = empId + " "+ resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName() + " " + resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
							empId = empId + ", " +resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification();											
						}
						
						if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null) {											
						}
						
						if(resultVO.getGeneratedBy()!=null){
							checkedBy		=	resultVO.getGeneratedBy();	
						}
						if(resultVO.getRecordedBy()!=null){	
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName().equals("") ){
							authorizedBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName().equals("") ){
							secLvlAuthBy	=	"Dr. "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName();
							}
					    }
						
						if(resultVO.getGeneratedDate()!=null){
						}
						if(resultVO.getSecondAuthTime()!=null){
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation()!=null){
						}
						
						//ammendum 
						if(resultVO.getAmmendumResult()!=null&&!resultVO.getAmmendumResult().equals("")){
							ammendum = resultVO.getAmmendumResult();
						}
						if(resultVO.getAmmendumTime()!=null){
							ammendDate = sdfH.format(resultVO.getAmmendumTime());
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName().equals("") ){
							ammendumBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation()!=null){
							ammendByDesig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum()!=null){
							ammendByRegNum = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature()!=null){
							ammendBySig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature();
						}
						
						if(resultVO.getPrintCount()!=null && resultVO.getPrintCount()>0 && i==0){
							printCount	=	resultVO.getPrintCount()+1;
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum()!=null){
						}
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum()!=null){
						}
						if(resultVO.getUserProfilesTblByUserGeneratedBy()!=null){
							if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl()!=null){
								
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName();
									checkedBy	=	Character.toUpperCase(checkedBy.charAt(0)) + checkedBy.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName()!=null){
									checkedBy	=	checkedBy+" "+ resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+checkedBy;
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getEmpCode()!=null){
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getDesigation()!=null ){
								}
							}
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null){
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null){
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null){
									hodName		=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
									hodName		=	Character.toUpperCase(hodName.charAt(0)) + hodName.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null){
									hodName	=	hodName+" "+ resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									hodName	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+hodName;
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation()!=null){
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null){
								}
							}
						}
						if(resultVO.getEpisodeServiceRenderedTbl()!=null){
							servicRenId	=	resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId();
						}
						if(resultVO.getEpisodeServiceRenderedTbl()!=null){
						}
						
						if(resultVO.getGeneratedTime()!=null){
							reportedDate=sdfH.format(resultVO.getGeneratedTime());
							
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification().equals("")){
						}
						if(i==0){
							ldao.updatePrintCount(printCount, servicRenId,issuedTo);
						}
						
						if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl()!=null){
							specimanType 	=	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc();
							if(!specimanTypeFianl.contains(specimanType)){
						    	if(specimanTypeFianl.equals("")){
						    		specimanTypeFianl = specimanType;
						    	}else{
						    		specimanTypeFianl = specimanTypeFianl+","+specimanType;
						    	}
						    }
						}
						if(resultVO.getEpisodeDetailsTbl()!=null){
							eId		=	resultVO.getEpisodeDetailsTbl().getEpisodeId();
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								consDr	=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							
							}
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								dTitle		=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
								if(consDr!=null && !consDr.equals("")){
									consDr	=	dTitle+" "+consDr;
								}
							}
							
							if(resultVO.getEpisodeServiceRenderedTbl()!=null &&  resultVO.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null){
							}
						}
						if(!pId.equals("") && !eId.equals("")){
							BookBedTbl bed 	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", pId,"episodeDetailsTbl.episodeId",eId);
							if(bed!=null){
								if(bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
									location	=	bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
									bedName		=	bed.getMasterBedTbl().getBedName();
								}
							}
							category = util.getPatientPayerType(pId, eId);
						}
						if(resultVO.getLabSampleMcTbl()!=null){
							collectedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getTimeOfCollection());
						}
						if(resultVO.getLabSampleMcTbl()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null){
							receivedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getDateOfAck());
						}
						//added by sagar for doctor qualification
						if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification().equals("")){
						}
						else{
						}
						
						PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell aDot1 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new  Paragraph(patName,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell a3 =	new PdfPCell(new  Paragraph("Age/Sex",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell aDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell a4 =	new PdfPCell(new  Paragraph(age+" / "+genderSingleL,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						a1.disableBorderSide(Rectangle.BOX);
						aDot1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						aDot2.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						table.addCell(a1);
						table.addCell(aDot1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(aDot2);
						table.addCell(a4);
						
						PdfPCell b1 = new PdfPCell(new Paragraph("Patient ID" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell bDot1 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell b2 =new PdfPCell(new  Paragraph(pId,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell b3 = new PdfPCell(new Paragraph("Episode ID" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell bDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell b4 =new PdfPCell(new  Paragraph(eId,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						b1.disableBorderSide(Rectangle.BOX);
						bDot1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						bDot2.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						table.addCell(b1);
						table.addCell(bDot1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(bDot2);
						table.addCell(b4);
						
						String epType	= "IP,ER,DC";	
						if(epType.contains(eId.substring(0, 2))) {
							PdfPCell c11 =new PdfPCell(new  Paragraph("Location",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell cDot1 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell c12 =new PdfPCell(new  Paragraph(location,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell c13 =new PdfPCell(new  Paragraph("Bed No",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell cDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							PdfPCell c14 =new PdfPCell(new  Paragraph(bedName,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
							c11.disableBorderSide(Rectangle.BOX);
							cDot1.disableBorderSide(Rectangle.BOX);
							c12.disableBorderSide(Rectangle.BOX);
							c13.disableBorderSide(Rectangle.BOX);
							cDot2.disableBorderSide(Rectangle.BOX);
							c14.disableBorderSide(Rectangle.BOX);
							table.addCell(c11);
							table.addCell(cDot1);
							table.addCell(c12);
							table.addCell(c13);
							table.addCell(cDot2);
							table.addCell(c14);
						}
						
						PdfPCell d1 = new PdfPCell(new Paragraph("Ref.Doctor" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell dDot1 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =new PdfPCell(new  Paragraph(consDr,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell d3 =new PdfPCell(new  Paragraph("Category",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell dDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =new PdfPCell(new  Paragraph(category,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						d1.disableBorderSide(Rectangle.BOX);
						dDot1.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						d3.disableBorderSide(Rectangle.BOX);
						dDot2.disableBorderSide(Rectangle.BOX);
						d4.disableBorderSide(Rectangle.BOX);
						table.addCell(d1);
						table.addCell(dDot1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(dDot2);
						table.addCell(d4);
						PdfPCell e1 =new PdfPCell(new  Paragraph("Sample Received",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell eDot1 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell e2 =new PdfPCell(new  Paragraph(receivedDate,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell e3 =new PdfPCell(new  Paragraph("Sample Coll.On",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell eDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell e4 =new PdfPCell(new  Paragraph(collectedDate,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						e1.disableBorderSide(Rectangle.BOX);
						eDot1.disableBorderSide(Rectangle.BOX);
						e2.disableBorderSide(Rectangle.BOX);
						e3.disableBorderSide(Rectangle.BOX);
						eDot2.disableBorderSide(Rectangle.BOX);
						e4.disableBorderSide(Rectangle.BOX);
						table.addCell(e1);
						table.addCell(eDot1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(eDot2);
						table.addCell(e4);
						PdfPCell f1 = new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell fDot1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell f2 =new PdfPCell(new  Paragraph("",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell f3 =new PdfPCell(new  Paragraph("Reported On",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell fDot2 =	new PdfPCell(new Paragraph(":" ,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						PdfPCell f4 =new PdfPCell(new  Paragraph(reportedDate,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						fDot1.disableBorderSide(Rectangle.BOX);
						f1.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f3.disableBorderSide(Rectangle.BOX);
						fDot2.disableBorderSide(Rectangle.BOX);
						f4.disableBorderSide(Rectangle.BOX);
						table.addCell(f1);
						table.addCell(fDot1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(fDot2);
						table.addCell(f4);
						// test name related 
						float[] widthgTs={0.45f,0.50f,0.18f,0.30f};
						PdfPTable table1Test = new PdfPTable(widthgTs);
						table1Test.getDefaultCell().setBorder(Rectangle.NO_BORDER);
						table1Test.setWidthPercentage(100);
						PdfPCell k1t = new PdfPCell(new Paragraph("Test Name",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell k2t = new PdfPCell(new Paragraph("Results",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell k3t = new PdfPCell(new Paragraph("Units",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell k4t = new PdfPCell(new Paragraph("Biological Ref. Interval",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
						PdfPCell k11 = new PdfPCell(new Paragraph(""));
						PdfPCell k12 = new PdfPCell(new Paragraph(""));
						PdfPCell k13 = new PdfPCell(new Paragraph(""));
						PdfPCell k14 = new PdfPCell(new Paragraph(""));
						k1t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						k2t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						k4t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						k3t.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						k11.disableBorderSide(Rectangle.BOX);
						k12.disableBorderSide(Rectangle.BOX);											
						k13.disableBorderSide(Rectangle.BOX);
						k14.disableBorderSide(Rectangle.BOX);
						
						table1Test.addCell(k1t);
						table1Test.addCell(k2t);											
						table1Test.addCell(k3t);
						table1Test.addCell(k4t);
						table1Test.addCell(k11);
						table1Test.addCell(k12);
						table1Test.addCell(k13);
						table1Test.addCell(k14);
						
						PdfPCell pHead	=	new PdfPCell(taHead);
						pHead.disableBorderSide(Rectangle.BOX);
						pHead.setPaddingBottom(10);
						PdfPCell p1	=	new PdfPCell(table);
						PdfPCell p2	=	new PdfPCell(table1Test);
						p1.setPaddingTop(5);
						p1.setLeading(0f, 0f);
						p2.setPaddingTop(5);
						p2.disableBorderSide(Rectangle.BOX);
						tableAdd.addCell(pHead);
						tableAdd.addCell(p1);
						if(!resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
							tableAdd.addCell(p2);
						}						
						PdfPCell addBanner = new PdfPCell(tableAdd);
						addBanner.disableBorderSide(Rectangle.BOX);
						htable.addCell(addBanner);
						htable.setHeaderRows(1);
					}
				}
				
				if(deptList!=null && deptList.size()>0){
					for(i=0;i<deptList.size();i++){
						deptIDMiCro	=	deptList.get(i).toString();
						deptID	=	deptList.get(i).toString();
						
						if(deptIDMiCro!=null && deptIDMiCro.equals("1222")){//Histopathology
							deptID	=	deptList.get(i).toString();
							list			=	ldao.getServiceListByDeptWithEditor(patientId, episodeId, orderId, barcodeId, serRenId,deptID);
							if(list!=null && list.size()>0){
								if(i>0){
									document.newPage();
								}
								float[] widthHead={0.55f,0.3f,0.15f,0.25f,0.15f};
								PdfPTable table1Head = new PdfPTable(widthHead);
								table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);
								
								float[] widthsDRgs={0.3f,0.3f};
								PdfPTable table4gs = new PdfPTable(widthsDRgs);
								table4gs.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table4gs.setWidthPercentage(100);
								
						        for (LabResultMcTbl resultVO	:list) {
									
						        	if(resultVO.getFinalComments()!=null  ){
										finalComments	=	resultVO.getFinalComments();
									}else if(resultVO.getComments() != null){
										finalComments	=	resultVO.getComments();
									}
									
									if(resultVO.getFinalRemarks()!=null  ){
										finalRemarks = resultVO.getFinalRemarks();
									}else if( resultVO.getRemarks()!=null) {
										finalRemarks = resultVO.getRemarks();
									}
									if(resultVO.getPrefixType()!=null){
									}
									if(resultVO.getPatientDetailsTbl()!=null && resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
										genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}
									if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
										resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
									}
									String testDesc = resultVO.getMasterTestTbl().getTestDesc();
									if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
										testDesc = "*"+testDesc;
									}
									PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
									n1.setColspan(2);
									n1.disableBorderSide(Rectangle.BOX);
									n1.setBorder(PdfPCell.NO_BORDER);
									table4gs.addCell(n1);
									
									byte[] image1			=	null;
									byte[] image2			=	null;
									if(resultVO.getImage1()!=null){
										image1	=	resultVO.getImage1();
										
									}
									if(resultVO.getImage2()!=null){
										image2	=	resultVO.getImage2();
										
									}
									if(image1 != null && image1.length>0){
										Image qrimg	    					=	Image.getInstance(image1);
										qrimg.setAlignment(Image.MIDDLE);
										qrimg.scalePercent(40f);
										table4gs.addCell(qrimg);
									}else{
										table4gs.addCell("");
									}
									if(image2 != null && image2.length>0){
										Image qrimg	    					=	Image.getInstance(image2);
										qrimg.setAlignment(Image.MIDDLE);
										qrimg.scalePercent(40f);
										table4gs.addCell(qrimg);
									}else{
										table4gs.addCell("");
									}
									
									PdfPCell n11 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
									n11.setColspan(2);
									n11.disableBorderSide(Rectangle.BOX);
									n11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									n11.setBorder(PdfPCell.NO_BORDER);
									table4gs.addCell(n11);
								index++;	
								}//For
						        PdfPCell p12	=	new PdfPCell(table4gs);
								p12.setPadding(0);
								p12.setBorderWidth(0f);
								p12.disableBorderSide(Rectangle.LEFT);
								p12.disableBorderSide(Rectangle.RIGHT);
								p12.disableBorderSide(Rectangle.BOTTOM);
								htable.addCell(p12);
								
								float[] width={0.30f,0.35f,0.30f,0.30f};
								PdfPTable table4 = new PdfPTable(width);
								table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								if(machineName!=null && !machineName.equals("")){
									PdfPCell j1g =  new PdfPCell(new Paragraph("This Test is Performed on "+machineName,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
									j1g.setColspan(4);
									j1g.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1g);
								}
								if(finalComments!=null && !finalComments.equals("")){
									Paragraph cm1 =new  Paragraph("Comments ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
									PdfPCell cm2 = new PdfPCell(new Paragraph(": "+finalComments,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
									cm2.setColspan(3);
									cm2.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(cm1);
									table4.addCell(cm2);
								}
								if(finalRemarks!=null && !finalRemarks.equals("")){
									Paragraph j1 =new  Paragraph("Remarks ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
									PdfPCell j2 = new PdfPCell(new Paragraph(": "+finalRemarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
									j2.setColspan(3);
									j2.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1);
									table4.addCell(j2);
								}
								//test
								 PdfPCell p12L =	new PdfPCell(table4);
								 p12L.disableBorderSide(Rectangle.LEFT);
								 p12L.disableBorderSide(Rectangle.RIGHT);
								 p12L.disableBorderSide(Rectangle.BOTTOM);
								 p12L.disableBorderSide(Rectangle.TOP);
								 htable.addCell(p12L);
								 if(!ammendum.equals("")){
									float[] wg1	=	{1f};
									PdfPTable gg1 		= 	new PdfPTable(wg1);
									gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
									gg1.setWidthPercentage(100);
									PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
									sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									sgh.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sgh);
									
									PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
									sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									sg1.disableBorderSide(Rectangle.BOX);
									gg1.addCell(sg1);
									
									if(ammendBySig != null && ammendBySig.length>0){
										
										Image qrimg	    					=	Image.getInstance(ammendBySig);
										qrimg.scaleToFit(80, 70);
										qrimg.setAlignment(Image.ALIGN_RIGHT);
										PdfPCell n11HHImg1211 = new PdfPCell();
										n11HHImg1211.setBorder(PdfPCell.NO_BORDER);
										n11HHImg1211.setFixedHeight(70f);
										n11HHImg1211.addElement(qrimg);
										n11HHImg1211.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								    	gg1.addCell(n11HHImg1211);
									}else{
										gg1.addCell("");
									}
									PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
									n21.setBorder(PdfPCell.NO_BORDER);
									n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n21);
									PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
									n1G.setBorder(PdfPCell.NO_BORDER);
									n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n1G);
									PdfPCell n111g = new PdfPCell(new Paragraph(ammendByDesig,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
									n111g.setBorder(PdfPCell.NO_BORDER);
									n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(n111g);
									PdfPCell slrg = new PdfPCell(new Paragraph(ammendByRegNum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
									slrg.setBorder(PdfPCell.NO_BORDER);
									slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									gg1.addCell(slrg);
									
									PdfPCell eor1 =	new PdfPCell(gg1);
									eor1.setPadding(0);
									eor1.setBorderWidth(0f);
									htable.addCell(eor1);
							    } 
								 list.clear();
							}
						} else if(deptIDMiCro!=null && !deptIDMiCro.equals("1226")){//Not Microbiology and histopathology wont come here
							
					        deptID	=	deptList.get(i).toString();
							list			=	ldao.getServiceListByDeptWithEditor(patientId, episodeId, orderId, barcodeId, serRenId,deptID);
							if(list!=null && list.size()>0){
								if(i>0){
									document.newPage();
								}
								float[] widthgs={0.45f,0.50f,0.18f,0.30f};
								PdfPTable table1 = new PdfPTable(widthgs);
								table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table1.setWidthPercentage(100);
								
								float[] widthHead={0.55f,0.3f,0.15f,0.25f,0.15f};
								PdfPTable table1Head = new PdfPTable(widthHead);
								table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);
								
								float[] widthgsEditor={1f};
								PdfPTable tableEditor = new PdfPTable(widthgsEditor);
								tableEditor.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								tableEditor.setWidthPercentage(100);
								
								String groupSubHead		=	"";
								String groupSubHeadTemp = 	"";
						        for (LabResultMcTbl resultVO	:list) {
									
						        	if(resultVO.getFinalComments()!=null  ){
										finalComments	=	resultVO.getFinalComments();
									}else if(resultVO.getComments() != null){
										finalComments	=	resultVO.getComments();
									}
									
									if(resultVO.getFinalRemarks()!=null  ){
										finalRemarks = resultVO.getFinalRemarks();
									}else if( resultVO.getRemarks()!=null) {
										finalRemarks = resultVO.getRemarks();
									}
									if(resultVO.getPrefixType()!=null){
									}
									if(resultVO.getPatientDetailsTbl()!=null && resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
										genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}
									if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
										resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
									}
									if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null){ //service is panel
									//Department Name
									MasterDepartmentTbl masDepTbl = null;
											if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
												masDepTbl=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
									if(masDepTbl!=null && !masDepTbl.equals("") && !deptNameFlag){
										
										PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
										deptName.setColspan(5);
										deptName.disableBorderSide(Rectangle.BOX);
										if(deptNameCompare.length()<=0 ||( deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl.getDepartmentDesc()))){
											table1.addCell(deptName);
											deptNameCompare=masDepTbl.getDepartmentDesc();
										}else{
											deptNameCompare=masDepTbl.getDepartmentDesc();
										}
										deptNameFlag=true;
									}
									
										if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && panelID.equals("")){
											panelID	=	resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getMaterialDesc();
											PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getMaterialDesc(),FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
											k2p.setColspan(5);
											k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k2p.disableBorderSide(Rectangle.BOX);
											table1.addCell(k2p);
										}
										
									//start sub head
									if(groupSubHead!=null && !groupSubHead.equalsIgnoreCase("")){
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMasterTestTbl()!=null){
											groupSubHead = ldao.getGroupSubHeading(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId(), resultVO.getMasterTestTbl().getTestId());
										}
										if(groupSubHead.equals("") || groupSubHeadTemp.equalsIgnoreCase(groupSubHead)){
											groupSubHeadTemp	=	groupSubHead;
											if(groupSubHead.equals("")){ 
												PdfPCell k1tgg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
												k1tgg.setColspan(5);
												k1tgg.disableBorderSide(Rectangle.BOX);														
												table1.addCell(k1tgg);
											}
										}else{
											groupSubHeadTemp	=	groupSubHead;	
											PdfPCell k1tg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
											k1tg.setColspan(5);
											k1tg.disableBorderSide(Rectangle.BOX);
											table1.addCell(k1tg);
										}
									}else{
										groupSubHead	= "";
										groupSubHeadTemp = "";
									}
									//Gopi
									if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null){ // group under  panel
										if(groupID.equals("") ||  groupID.equals(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc())){ // group under  panel
											if(groupID.equals("")){
												groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
												PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+groupID,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
												k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												k2p.setColspan(4);
												k2p.disableBorderSide(Rectangle.BOX);
												table1.addCell(k2p);
											}
										}else{
											groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
											PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+groupID,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
											k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											k2p.setColspan(4);
											k2p.disableBorderSide(Rectangle.BOX);
											table1.addCell(k2p);
										}
									}else{
										groupID	=	"";
									}
									//end sub head	
										
										if(resultType.equalsIgnoreCase("Value")){
											Session session2	=	HibernateUtil.getSessionFactory().openSession();
											try{
												//session2.beginTransaction();
												diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
												//session2.getTransaction().commit();
											}catch(Exception e){
												util.printStackTraceMessage(e);
												log.error(e);
											}finally{
												if(session2.isOpen()){
													session2.close();
												}
											}
										
											if(diag!=null && diag.size()>0 ){
												float[] widthsDR={0.55f,0.1f,0.07f,0.35f};
												PdfPTable table12 = new PdfPTable(widthsDR);
												table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												} 
												PdfPCell h2=null;
												String resultUom =	"";
												if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
													resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
												}
												PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												Iterator itd = diag.iterator();
												
												float[] widthsInner3={1f};
												PdfPTable table3 = new PdfPTable(widthsInner3);
												table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												String val1	= "",val2="";
												while(itd.hasNext()){
													ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
													if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
														
														if(paramObj.getValue1()!=null){
															val1	=	paramObj.getValue1().toString();
														}else{
															val1="";
														}
														if(paramObj.getValue2()!=null){
															val2	=	paramObj.getValue2().toString();
														}else{
															val2="";
														}
														
														String operator1="",operator2="",prefix="",sufix="";
														if(paramObj.getOperator3()!=null){
															operator1=paramObj.getOperator3();
														}
														if(paramObj.getOperator4()!=null){
															operator2=paramObj.getOperator4();
														}
														if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
															prefix=paramObj.getPrefixDesc();
														}
														if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
															sufix=paramObj.getSuffix();
														}
														PdfPCell i2=null;
														if(!val1.equals("") && !val2.equals("")){
															i2=	new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															i2.disableBorderSide(Rectangle.BOX);
														}else{
															i2=	new PdfPCell(new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															i2.disableBorderSide(Rectangle.BOX);
														}
														table3.addCell(i2);
													}
													if(resultVO.getManualResult()!=null && !resultVO.getManualResult().equals("")){
														if(isNumber(resultVO.getManualResult())){
															if(!val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())<=Double.parseDouble(val1) || !val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())>=Double.parseDouble(val2)){
																h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
																h2.disableBorderSide(Rectangle.BOX);
															}else{
																h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
																h2.disableBorderSide(Rectangle.BOX);
															}
														}else{
															h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
															h2.disableBorderSide(Rectangle.BOX);
														}
													}
												} 
												
												if(resultVO.getManualResult() != null && resultVO.getPrefixType()!=null &&resultVO.getPrefixType().equalsIgnoreCase("N")) {		
													h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}
												if(isNumber(resultVO.getManualResult())){
													if(!val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())<=Double.parseDouble(val1) || !val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())>=Double.parseDouble(val2)){
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}
												}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);
												
												if(methodName!=null && !methodName.equalsIgnoreCase("")){
													PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
													}												
												
												diag.clear();	
											}else{
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										}else if(resultType.equalsIgnoreCase("Fixed")){
											float[] widthsDR={0.55f,0.3f,0.10f,0.35f};
											PdfPTable table13 = new PdfPTable(widthsDR);
											table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											String testDesc = resultVO.getMasterTestTbl().getTestDesc();
											if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
												testDesc = "*"+testDesc;
											}
											PdfPCell h1 = 	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);
											
											PdfPCell h2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											table1.addCell(h1);
											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
										
										}else{
											float[] widthsDR={0.55f,0.3f,0.10f,0.35f};
											PdfPTable table4 = new PdfPTable(widthsDR);
											table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table4.setWidthPercentage(100);
											String testDesc = resultVO.getMasterTestTbl().getTestDesc();
											if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
												testDesc = "*"+testDesc;
											}
											PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
											n1.disableBorderSide(Rectangle.BOX);
											String methodName	=	"";
											if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
												methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
											}
											PdfPCell n2 = null;											
											if(resultVO.getManualResult()!=null){
												String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
														.replaceAll("<br>","\n")
														.replaceAll("&lt;", "<")
														.replaceAll("&gt;", ">")
														.replaceAll("<b>","")
														.replaceAll("</b>","")
														.replaceAll("<u>","")
														.replaceAll("</u>","")
														.replaceAll("<p>","\n")
														.replaceAll("</p>","\n")
														.replace("<p align=center>","")
														.replaceAll("<p align=left>","")
														.replaceAll("<p align=right>","")
														.replaceAll("<span>","")
														.replaceAll("</span>","")
														.replaceAll("</br>","\n");
												for(int ii=1;ii<manulRes.length();ii++){
												    if(manulRes.contains("<")){
														int a=manulRes.indexOf("<");
														int b=manulRes.indexOf(">"); 
														String ab="";
														if(b!=-1){
														    ab=manulRes.substring(a,b+1);
														    manulRes=manulRes.replace(ab, " ");
														}
													}
												}
											
											    //String finalManResult= removeHtmlTags(manulRes);
												//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												if(manulRes!=null) {
													String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
													for(String resVal:resArrayValues) {				
														resVal+="\n";
														n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														table1.addCell(n2);
													}			
												}
											}else{
												n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												table1.addCell(n2);
											}
											if(n2!=null){
												n2.disableBorderSide(Rectangle.BOX);
											}
											table1.addCell(n1);
											//table1.addCell(n2);
											table1.addCell(" ");
											table1.addCell(" ");
											if(methodName!=null && !methodName.equalsIgnoreCase("")){
												PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}
										}
									}else if( resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()==null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null  ){ //Direct Group
										//Department Name
										MasterDepartmentTbl masDepTbl1 = null;
												if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
													masDepTbl1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
										if(masDepTbl1!=null && !masDepTbl1.equals("") && !deptNameFlag){
											PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl1.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
											deptName.setColspan(5);
											deptName.disableBorderSide(Rectangle.BOX);
											if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl1.getDepartmentDesc()))){
												table1.addCell(deptName);
												deptNameCompare=masDepTbl1.getDepartmentDesc();
											}else{
												deptNameCompare=masDepTbl1.getDepartmentDesc();
											}
											deptNameFlag=true;
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && groupID.equals("") ){
											groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId();
											PdfPCell k2g =  new PdfPCell(new Paragraph(""+resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc(),FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
											k2g.setColspan(5);
											k2g.setBorder(PdfPCell.NO_BORDER);
											k2g.disableBorderSide(Rectangle.BOX);
											k2g.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											table1.addCell(k2g);
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
											}	
										}
										//start sub head
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMasterTestTbl()!=null){
											groupSubHead = ldao.getGroupSubHeading(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId(), resultVO.getMasterTestTbl().getTestId());
										}
										if(groupSubHead!=null){
											if(groupSubHead.equals("") || groupSubHeadTemp.equalsIgnoreCase(groupSubHead)){
												groupSubHeadTemp	=	groupSubHead;
												if(groupSubHead.equals("")){ 
													PdfPCell k1tgg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
													k1tgg.setColspan(4);
													k1tgg.disableBorderSide(Rectangle.BOX);
	
													table1.addCell(k1tgg);
												}
											}else{
												groupSubHeadTemp	=	groupSubHead;	
												PdfPCell k1tg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
												k1tg.setColspan(4);
												k1tg.disableBorderSide(Rectangle.BOX);
												
												table1.addCell(k1tg);
											}
										}else{
											groupSubHead	= "";
											groupSubHeadTemp = "";
										}
										//end sub head
										if(resultType.equalsIgnoreCase("Value")){
											Session session2	=	HibernateUtil.getSessionFactory().openSession();
											try{
												//session2.beginTransaction();
												diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
												//session2.getTransaction().commit();
											}catch(Exception e){
												util.printStackTraceMessage(e);
												log.error(e);
											}finally{
												if(session2.isOpen()){
													session2.close();
												}
											}
												if(diag!=null && diag.size()>0 ){
												float[] widthsDR={0.55f,0.1f,0.001f,0.55f};
												PdfPTable table12 = new PdfPTable(widthsDR);
												table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
											
												String resultUom =	"";
												if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
													resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
												}
												PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												
												Iterator itd = diag.iterator();
												float[] widthsInner3={1f};
												PdfPTable table3 = new PdfPTable(widthsInner3);
												table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												table3.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
												String val1	= "0",val2="0";
												while(itd.hasNext()){
													ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
													if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
														if(paramObj.getValue1()!=null){
															val1	=	paramObj.getValue1().toString();
														}else{
															val1="";
														}
														
														if(paramObj.getValue2()!=null){
															val2	=	paramObj.getValue2().toString();
														}else{
															val2="";
														}
														String operator1="",operator2="",prefix="",sufix="";
														if(paramObj.getOperator3()!=null){
															operator1=paramObj.getOperator3();
														}
														if(paramObj.getOperator4()!=null){
															operator2=paramObj.getOperator4();
														}
														if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
															prefix=paramObj.getPrefixDesc();
														}
														if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
															sufix=paramObj.getSuffix();
														}
														PdfPCell i2=null;
														if(!val1.equals("") && !val2.equals("")){
															i2=new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															
															i2.disableBorderSide(Rectangle.BOX);
														}else{
															i2=new PdfPCell(new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															
															i2.disableBorderSide(Rectangle.BOX);
														}
														table3.addCell(i2);
														}
												} 
												PdfPCell h2 = new PdfPCell();
												if(resultVO.getManualResult()!=null && !resultVO.getManualResult().equals("") && isNumber(resultVO.getManualResult())){
													if(!val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())<=Double.parseDouble(val1) || !val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())>=Double.parseDouble(val2)){
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}else {
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
													}
												}else {
													h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
												}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);
												if(methodName!=null && !methodName.equalsIgnoreCase("")){	
													PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
													}
												
												
												diag.clear();	
											}else{
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										}else if(resultType.equalsIgnoreCase("Fixed")){
											float[] widthsDR={0.55f,0.3f,0.10f,0.35f};
											PdfPTable table13 = new PdfPTable(widthsDR);
											table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											String testDesc = resultVO.getMasterTestTbl().getTestDesc();
											if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
												testDesc = "*"+testDesc;
											}
											PdfPCell h1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);
											PdfPCell h2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											String methodName	=	"";
											if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
												methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
											}
											
											table1.addCell(h1);
											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
											if(methodName!=null && !methodName.equalsIgnoreCase("")){	
												PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}
										}else{
											float[] widthsDR={0.55f,0.3f,0.10f,0.35f};
											PdfPTable table4 = new PdfPTable(widthsDR);
											table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table4.setWidthPercentage(100);
											String testDesc = resultVO.getMasterTestTbl().getTestDesc();
											if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
												testDesc = "*"+testDesc;
											}
											PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											n1.disableBorderSide(Rectangle.BOX);
											PdfPCell n2 = null;
											if(resultVO.getManualResult()!=null){
												String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
														.replaceAll("<br>","\n")
														.replaceAll("&lt;", "<")
														.replaceAll("&gt;", ">")
														.replaceAll("<b>","")
														.replaceAll("</b>","")
														.replaceAll("<u>","")
														.replaceAll("</u>","")
														.replaceAll("<p>","\n")
														.replaceAll("</p>","\n")
														.replace("<p align=center>","")
														.replaceAll("<p align=left>","")
														.replaceAll("<p align=right>","")
														.replaceAll("<span>","")
														.replaceAll("</span>","")
														.replaceAll("</br>","\n");
												for(int ii=1;ii<manulRes.length();ii++){
												    if(manulRes.contains("<")){
														int a=manulRes.indexOf("<");
														int b=manulRes.indexOf(">"); 
														String ab="";
														if(b!=-1){
														    ab=manulRes.substring(a,b+1);
														    manulRes=manulRes.replace(ab, " ");
														}
													}
												}
												//String finalManResult= removeHtmlTags(manulRes);
												//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												if(manulRes!=null) {
													String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
													for(String resVal:resArrayValues) {				
														resVal+="\n";
														n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														table1.addCell(n2);
													}			
												}
											}else{
												n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												table1.addCell(n2);
											}
											if(n2!=null){
												n2.disableBorderSide(Rectangle.BOX);
											}
											table1.addCell(n1);
											//table1.addCell(n2);
											table1.addCell(" ");
											table1.addCell(" ");
											String methodName	=	"";
											if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
												methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
											}
											
											if(methodName!=null && !methodName.equalsIgnoreCase("")){
												PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}
										}
									}else { 
										//Department Name
										MasterDepartmentTbl masDepTbl2 = null;
												if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
													masDepTbl2=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
										if(masDepTbl2!=null && !masDepTbl2.equals("") && !deptNameFlag){
											PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl2.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
											deptName.setColspan(5);
											deptName.disableBorderSide(Rectangle.BOX);														
											if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl2.getDepartmentDesc()))){
												table1.addCell(deptName);
												deptNameCompare=masDepTbl2.getDepartmentDesc();
											}else{
												deptNameCompare=masDepTbl2.getDepartmentDesc();
											}
											deptNameFlag=true;
										}
										if(resultType.equalsIgnoreCase("Value")){
											Session session2	=	HibernateUtil.getSessionFactory().openSession();
											try{
												//session2.beginTransaction();
												diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
												//session2.getTransaction().commit();
											}catch(Exception e){
												util.printStackTraceMessage(e);
												log.error(e);
											}finally{
												if(session2.isOpen()){
													session2.close();
												}
											}
											
											if(diag!=null && diag.size()>0 ){
												float[] widthsDR={0.55f,0.1f,0.001f,0.55f};
												PdfPTable table12 = new PdfPTable(widthsDR);
												table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table12.setWidthPercentage(100);
												table12.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
												float[] widthsDRgg={1f};
												PdfPTable table4g = new PdfPTable(widthsDRgg);
												table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												PdfPCell h2=null;
												String resultUom 	=	"";
												if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
													resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
												}
												PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h3.disableBorderSide(Rectangle.BOX);
												Iterator itd = diag.iterator();
												float[] widthsInner3={1f};
												PdfPTable table3 = new PdfPTable(widthsInner3);
												table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table3.setWidthPercentage(100);
												String val1	= "0",val2="0";
													while(itd.hasNext()){
													ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
													if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
														
														if(paramObj.getValue1()!=null){
															val1	=	paramObj.getValue1().toString();
														}else{
															val1="";
														}
														if(paramObj.getValue2()!=null){
															val2	=	paramObj.getValue2().toString();
														}else{
															val2="";
														}
														
														String operator1="",operator2="",prefix="",sufix="";
														if(paramObj.getOperator3()!=null){
															operator1=paramObj.getOperator3();
														}
														if(paramObj.getOperator4()!=null){
															operator2=paramObj.getOperator4();
														}
														if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
															prefix=paramObj.getPrefixDesc();
														}
														if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
															sufix=paramObj.getSuffix();
														}
														PdfPCell i2=null;
														if(!val1.equals("") && !val2.equals("")){
															i2 =	new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														
															i2.disableBorderSide(Rectangle.BOX);
														}else{
															i2 =	new PdfPCell(new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															
															i2.disableBorderSide(Rectangle.BOX);
														}
														table3.addCell(i2);
													}
												} 
												
													if(isNumber(resultVO.getManualResult())){
														if(!val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())<=Double.parseDouble(val1) || !val1.equals("") && !val2.equals("") && Double.parseDouble(resultVO.getManualResult())>=Double.parseDouble(val2)){
															h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
														}else {
															h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
														}
													}else {
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
													}
												h2.disableBorderSide(Rectangle.BOX);
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell(h3);
												table1.addCell(table3);
												
												if(methodName!=null && !methodName.equalsIgnoreCase("")){
												PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
												}
												diag.clear();	
											}else{
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
												table1.addCell("");
											}
										}else if(resultType.equalsIgnoreCase("Fixed")){
										
											float[] widthsDR={0.7f,0.1f,0.07f,0.35f};
											PdfPTable table13 = new PdfPTable(widthsDR);
											table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table13.setWidthPercentage(100);
											float[] widthsDRgg={1f};
											PdfPTable table4g = new PdfPTable(widthsDRgg);
											table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
											table4g.setWidthPercentage(100);
											String testDesc = resultVO.getMasterTestTbl().getTestDesc();
											if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
												testDesc = "*"+testDesc;
											}
											PdfPCell h1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
											h1.disableBorderSide(Rectangle.BOX);
											table1.addCell(h1);
											String methodName	=	"";
											if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
												methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
											}
											Paragraph h2 = new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
											
											table1.addCell(h2);
											table1.addCell("---");
											table1.addCell("---");
											if(methodName!=null && !methodName.equalsIgnoreCase("")){	
												PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
												meth1.setPaddingTop(0f);
												meth1.disableBorderSide(Rectangle.BOX);
												table1.addCell(meth1);
												table1.addCell(" ");
												table1.addCell(" ");
												table1.addCell(" ");
											}
										}else{
											
											if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
												PdfPCell n2 = null;
												if(resultVO.getManualResult()!=null){
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													//String finalManResult= removeHtmlTags(manulRes);
													//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
													if(manulRes!=null) {
														String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
														for(String resVal:resArrayValues) {				
															resVal+="\n";
															n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
															n2.disableBorderSide(Rectangle.BOX);
															tableEditor.addCell(n2);
														}			
													}
												}else{
													n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													n2.disableBorderSide(Rectangle.BOX);
													tableEditor.addCell(n2);
												}
												//n2.disableBorderSide(Rectangle.BOX);
												//tableEditor.addCell(n2);
											}else{
												float[] widthsDR={0.7f,0.1f,0.07f,0.35f};
												PdfPTable table4 = new PdfPTable(widthsDR);
												table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												float[] widthsDRgg={1f};
												PdfPTable table4g = new PdfPTable(widthsDRgg);
												table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												PdfPCell n2 = null;
												if(resultVO.getManualResult()!=null){
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													
													String	finalManResult= removeHtmlTags(manulRes);
													//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
													if(manulRes!=null) {
														String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
														for(String resVal:resArrayValues) {				
															resVal+="\n";
															n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															n2.disableBorderSide(Rectangle.BOX);
															table1.addCell(n2);
														}			
													}
													//n2 =	new PdfPCell( new Paragraph(resultVO.getManualResult().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;", "<").replace("&gt;", ">"),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
												}else{
													n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}
												//n2.disableBorderSide(Rectangle.BOX);
												//table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
												if(methodName!=null && !methodName.equalsIgnoreCase("")){
													PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}
											
											}
										}
									}
								index++;	
								}//For
						        PdfPCell p12H	=	new PdfPCell(table1Head);
						        p12H.disableBorderSide(Rectangle.LEFT);
						        p12H.disableBorderSide(Rectangle.RIGHT);
						        p12H.setBorderWidth(0f);
								htable.addCell(p12H);
						        PdfPCell p12	=	new PdfPCell(table1);
								p12.setPaddingTop(5);
								p12.setBorderWidth(0f);
								htable.addCell(p12);
								
								PdfPCell p12Editor	=	new PdfPCell(tableEditor);
								p12Editor.setPaddingTop(5);
								p12Editor.setBorderWidth(0f);
								htable.addCell(p12Editor);
								
								float[] width={0.30f,0.35f,0.30f,0.30f};
								PdfPTable table4 = new PdfPTable(width);
								table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table4.setWidthPercentage(100);
								PdfPCell tt =  new PdfPCell(new Paragraph(""));
								tt.setColspan(4);
								tt.disableBorderSide(Rectangle.TOP);
								tt.disableBorderSide(Rectangle.LEFT);
								tt.disableBorderSide(Rectangle.RIGHT);
								tt.disableBorderSide(Rectangle.BOTTOM);
								table4.addCell(tt);
								if(machineName!=null && !machineName.equals("")){
									PdfPCell j1g =  new PdfPCell(new Paragraph("This Test is Performed on "+machineName,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
									j1g.setColspan(4);
									j1g.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1g);
								}
								if(finalComments!=null && !finalComments.equals("")){
									Paragraph cm1 =new  Paragraph("Comments ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
									PdfPCell cm2 = new PdfPCell(new Paragraph(": "+finalComments,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
									cm2.setColspan(3);
									cm2.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(cm1);
									table4.addCell(cm2);
								}
								if(finalRemarks!=null && !finalRemarks.equals("")){
									Paragraph j1 =new  Paragraph("Remarks ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
									PdfPCell j2 = new PdfPCell(new Paragraph(": "+finalRemarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
									j2.setColspan(3);
									j2.setBorder(PdfPCell.NO_BORDER);
									table4.addCell(j1);
									table4.addCell(j2);
								}
								//test
								 PdfPCell p12L =	new PdfPCell(table4);
								 p12L.disableBorderSide(Rectangle.LEFT);
								 p12L.disableBorderSide(Rectangle.RIGHT);
								 p12L.disableBorderSide(Rectangle.BOTTOM);
								 p12L.disableBorderSide(Rectangle.TOP);
								 htable.addCell(p12L);
								 if(!ammendum.equals("")){
										float[] wg1	=	{1f};
										PdfPTable gg1 		= 	new PdfPTable(wg1);
										gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
										gg1.setWidthPercentage(100);
										PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
										sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										sgh.disableBorderSide(Rectangle.BOX);
										gg1.addCell(sgh);
										
										PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
										sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										sg1.disableBorderSide(Rectangle.BOX);
										gg1.addCell(sg1);
										
										if(ammendBySig != null && ammendBySig.length>0){
											Image qrimg	    					=	Image.getInstance(ammendBySig);
											qrimg.scaleToFit(80, 70);
											qrimg.setAlignment(Image.ALIGN_RIGHT);
											PdfPCell n11HHImg12321 = new PdfPCell();
											n11HHImg12321.setBorder(PdfPCell.NO_BORDER);
											n11HHImg12321.setFixedHeight(70f);
											n11HHImg12321.addElement(qrimg);
											n11HHImg12321.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									    	gg1.addCell(n11HHImg12321);
										}else{
											gg1.addCell("");
										}
										PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
										n21.setBorder(PdfPCell.NO_BORDER);
										n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n21);
										PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
										n1G.setBorder(PdfPCell.NO_BORDER);
										n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n1G);
										PdfPCell n111g = new PdfPCell(new Paragraph(ammendByDesig,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
										n111g.setBorder(PdfPCell.NO_BORDER);
										n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(n111g);
										PdfPCell slrg = new PdfPCell(new Paragraph(ammendByRegNum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
										slrg.setBorder(PdfPCell.NO_BORDER);
										slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										gg1.addCell(slrg);
										
										PdfPCell eor1 =	new PdfPCell(gg1);
										eor1.setPadding(0);
										eor1.setBorderWidth(0f);
										htable.addCell(eor1);
								    } 
								 
								 list.clear();
							}
								
						} else { //Microbiology only
							
							list			=	ldao.getServiceListByDeptWithEditor(patientId, episodeId, orderId, barcodeId, serRenId,deptID);
							if(list!=null && list.size()>0){
								
								if(i>0){
									document.newPage();
								}
								
								float[] widthgs={0.45f,0.50f,0.18f,0.30f};
								PdfPTable table1 = new PdfPTable(widthgs);
								table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
								table1.setWidthPercentage(100);
								
								float[] widthgsMI={0.3f,0.3f,0.3f};
								PdfPTable table1MI = new PdfPTable(widthgsMI);
								table1MI.getDefaultCell().setBorder(Rectangle.BOX);
								table1MI.setWidthPercentage(100);
								 
								float[] widthHead={0.55f,0.3f,0.25f,0.25f};
								PdfPTable table1Head = new PdfPTable(widthHead);
								table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);
								
								float[] widthHeadEditor={1f};
								PdfPTable tableEditor = new PdfPTable(widthHeadEditor);
								table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
								table1Head.setWidthPercentage(100);
								
								String groupSubHead		=	"";
								String groupSubHeadTemp = 	"";
						        for (LabResultMcTbl resultVO	:list) {
						        	if(resultVO.getFinalComments()!=null  ){
										finalComments	=	resultVO.getFinalComments();
									}else if(resultVO.getComments() != null){
										finalComments	=	resultVO.getComments();
									}
									
									if(resultVO.getFinalRemarks()!=null  ){
										finalRemarks = resultVO.getFinalRemarks();
									}else if( resultVO.getRemarks()!=null) {
										finalRemarks = resultVO.getRemarks();
									}
						        	
						        	microCheck	=	"";
									if(resultVO!=null && resultVO.getMicrocheck()!=null && (byte)resultVO.getMicrocheck()==1){
										microCheck	=	"Micro";
									}
									
						        	if(resultVO!=null && resultVO.getMicrocheck()!=null && (byte)resultVO.getMicrocheck()==0){
										if(resultVO.getPrefixType()!=null){
										}
										if(resultVO.getPatientDetailsTbl()!=null && resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
											genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										}
										if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
											resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null){ //service is panel
										
											//Department Name
											MasterDepartmentTbl masDepTbl = null;
													if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
														masDepTbl=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
											if(masDepTbl!=null && !masDepTbl.equals("") && !deptNameFlag){
												PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
												deptName.setColspan(5);
												deptName.disableBorderSide(Rectangle.BOX);														
												if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl.getDepartmentDesc()))){
													table1.addCell(deptName);
													deptNameCompare=masDepTbl.getDepartmentDesc();
												}else{
													deptNameCompare=masDepTbl.getDepartmentDesc();
												}
												deptNameFlag=true;
											}
											
												if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && panelID.equals("")){
													panelID	=	resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getMaterialDesc();
													PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId().getMaterialDesc(),FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
													k2p.setColspan(5);
													k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
													
													k2p.disableBorderSide(Rectangle.BOX);
													table1Head.addCell(k2p);
												}
												
												if(resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null){ // group under  panel
													if(groupID.equals("") ||  groupID.equals(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc())){ // group under  panel
														if(groupID.equals("")){
															groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
															PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+groupID,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
															k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
															k2p.setColspan(4);
															
															k2p.disableBorderSide(Rectangle.BOX);
															table1.addCell(k2p);
														}
													}else{
														groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc();
														PdfPCell k2p 	= new PdfPCell(new  Paragraph(""+groupID,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
														k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
														k2p.setColspan(4);
														
														k2p.disableBorderSide(Rectangle.BOX);
														table1.addCell(k2p);
													}
												}else{
													groupID	=	"";
												}
											
											//start sub head
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMasterTestTbl()!=null){
												groupSubHead = ldao.getGroupSubHeading(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId(), resultVO.getMasterTestTbl().getTestId());
											}
											if(groupSubHead!=null){
												if(groupSubHead.equals("") || groupSubHeadTemp.equalsIgnoreCase(groupSubHead)){
													groupSubHeadTemp	=	groupSubHead;
													if(groupSubHead.equals("")){ 
														PdfPCell k1tgg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
														k1tgg.setColspan(4);
														k1tgg.disableBorderSide(Rectangle.BOX);
														table1.addCell(k1tgg);
													}
												}else{
													groupSubHeadTemp	=	groupSubHead;	
													PdfPCell k1tg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													k1tg.setColspan(4);
													k1tg.disableBorderSide(Rectangle.BOX);
													table1.addCell(k1tg);
												}
											}else{
												groupSubHead	= "";
												groupSubHeadTemp = "";
											}
											//end sub head
											if(resultType.equalsIgnoreCase("Value")){
												Session session2	=	HibernateUtil.getSessionFactory().openSession();
												try{
													//session2.beginTransaction();
													diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
													//session2.getTransaction().commit();
												}catch(Exception e){
													util.printStackTraceMessage(e);
													log.error(e);
												}finally{
													if(session2.isOpen()){
														session2.close();
													}
												}
											
												if(diag!=null && diag.size()>0 ){
													float[] widthsDR={0.55f,0.1f,0.001f,0.55f};
													PdfPTable table12 = new PdfPTable(widthsDR);
													table12.getDefaultCell().setBorder(Rectangle.BOX);
													table12.setWidthPercentage(100);
													String testDesc = resultVO.getMasterTestTbl().getTestDesc();
													if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
														testDesc = "*"+testDesc;
													}
													PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													
													PdfPCell h2=null;
													String resultUom =	"";
													if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
													PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);
													Iterator itd = diag.iterator();
													float[] widthsInner3={1f};
													PdfPTable table3 = new PdfPTable(widthsInner3);
													table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													while(itd.hasNext()){
														ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
														if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
															String val1	= "0",val2="0";
															if(paramObj.getValue1()!=null){
																val1	=	paramObj.getValue1().toString();
															}else{
																val1="";
															}
															if(paramObj.getValue2()!=null){
																val2	=	paramObj.getValue2().toString();
															}else{
																val2="";
															}
															String operator1="",operator2="",prefix="",sufix="";
															if(paramObj.getOperator3()!=null){
																operator1=paramObj.getOperator3();
															}
															if(paramObj.getOperator4()!=null){
																operator2=paramObj.getOperator4();
															}
															if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
																prefix=paramObj.getPrefixDesc();
															}
															if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
																sufix=paramObj.getSuffix();
															}
															PdfPCell i2=null;
															if(!val1.equals("") && !val2.equals("")){
																i2=	new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																
																i2.disableBorderSide(Rectangle.BOX);
															}else{
																i2=	new PdfPCell(new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															
																i2.disableBorderSide(Rectangle.BOX);
															}
															table3.addCell(i2);
														}
													} 
													if(resultVO.getManualResult() != null && resultVO.getPrefixType()!=null && resultVO.getPrefixType().equalsIgnoreCase("N")) {
													h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}else {
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}
													h2.disableBorderSide(Rectangle.BOX);
													table1.addCell(h1);
													table1.addCell(h2);													
													table1.addCell(h3);
													table1.addCell(table3);
													diag.clear();
												}else{
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											}else if(resultType.equalsIgnoreCase("Fixed")){
												
												float[] widthsDR={0.55f,0.3f,0.12f,0.15f,0.25f};
												PdfPTable table13 = new PdfPTable(widthsDR);
												table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												Paragraph h1 = new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												Paragraph meth1 = new Paragraph(methodName,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
												Paragraph h2 = new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
												table1.addCell(h1);
												table1.addCell(meth1);
												table1.addCell(h2);
												table1.addCell("---");
												table1.addCell("---");
												
											}else{
												if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
													PdfPCell n2 = null;
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													String	finalManResult= removeHtmlTags(manulRes);
													if(resultVO.getManualResult()!=null){
														//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
														if(manulRes!=null) {
															String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
															for(String resVal:resArrayValues) {				
																resVal+="\n";
																n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
																n2.disableBorderSide(Rectangle.BOX);
																tableEditor.addCell(n2);
															}			
														}
													}else{
														n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														n2.disableBorderSide(Rectangle.BOX);
														tableEditor.addCell(n2);
													}
													//n2.disableBorderSide(Rectangle.BOX);
													//tableEditor.addCell(n2);
												}else{
												float[] widthsDR={0.7f,0.45f,0.15f,0.15f};
												PdfPTable table4 = new PdfPTable(widthsDR);
												table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												Paragraph n1 = new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												table1.addCell(n1);
												PdfPCell n2 = null;
												if(resultVO.getManualResult()!=null){
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													
													String	finalManResult= removeHtmlTags(manulRes);
													//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
													if(manulRes!=null) {
														String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
														for(String resVal:resArrayValues) {				
															resVal+="\n";
															n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															n2.disableBorderSide(Rectangle.BOX);
															table1.addCell(n2);
														}			
													}
													//n2 =	new PdfPCell( new Paragraph(resultVO.getManualResult().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;", "<").replace("&gt;", ">").replaceAll("<br/>","\n"),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}else{
													n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}
												//n2.disableBorderSide(Rectangle.BOX);
												//table1.addCell(n1);
												//table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
												
													if(methodName!=null && !methodName.equalsIgnoreCase("")){
														PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
													}
												}
											}
										}else if( resultVO.getMsMatServiceHeaderSpTblByMaterialPanelSpId()==null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null  ){ //Direct Group
											//Department Name
											MasterDepartmentTbl masDepTbl3 = null;
													if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
														masDepTbl3=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
											if(masDepTbl3!=null && !masDepTbl3.equals("") && !deptNameFlag){
												PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl3.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
												deptName.setColspan(5);
												deptName.disableBorderSide(Rectangle.BOX);														
												if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl3.getDepartmentDesc()))){
													table1.addCell(deptName);
													deptNameCompare=masDepTbl3.getDepartmentDesc();
												}else{
													deptNameCompare=masDepTbl3.getDepartmentDesc();
												}
												deptNameFlag=true;
											}
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && groupID.equals("") ){
												groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId();
												PdfPCell k2g =  new PdfPCell(new Paragraph(""+resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc(),FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
												k2g.setColspan(5);
												k2g.setBorder(PdfPCell.NO_BORDER);
												k2g.disableBorderSide(Rectangle.BOX);
												k2g.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
												table1.addCell(k2g);
												if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
												}	
											}
											//start sub head
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMasterTestTbl()!=null){
												groupSubHead = ldao.getGroupSubHeading(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId(), resultVO.getMasterTestTbl().getTestId());
											}
											if(groupSubHead!=null){
												if(groupSubHead.equals("") || groupSubHeadTemp.equalsIgnoreCase(groupSubHead)){
													groupSubHeadTemp	=	groupSubHead;
													if(groupSubHead.equals("")){ 
														PdfPCell k1tgg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
														k1tgg.disableBorderSide(Rectangle.BOX);
														table1.addCell(k1tgg);
													}
												}else{
													groupSubHeadTemp	=	groupSubHead;	
													PdfPCell k1tg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
													k1tg.setColspan(4);
													k1tg.disableBorderSide(Rectangle.BOX);
													table1.addCell(k1tg);
												}
											}else{
												groupSubHead	= "";
												groupSubHeadTemp = "";
											}
											//end sub head
											if(resultType.equalsIgnoreCase("Value")){
												Session session2	=	HibernateUtil.getSessionFactory().openSession();
												try{
													//session2.beginTransaction();
													diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
													//session2.getTransaction().commit();
												}catch(Exception e){
													util.printStackTraceMessage(e);
													log.error(e);
												}finally{
													if(session2.isOpen()){
														session2.close();
													}
												}
												if(diag!=null && diag.size()>0 ){
													float[] widthsDR={0.55f,0.3f,0.1f,0.08f,0.35f};
													PdfPTable table12 = new PdfPTable(widthsDR);
													table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table12.setWidthPercentage(100);
													String testDesc = resultVO.getMasterTestTbl().getTestDesc();
													if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
														testDesc = "*"+testDesc;
													}
													PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													PdfPCell h2=null;
													String resultUom =	"";
													if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
													PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);
													
													String methodName	=	"";
													if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
														methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
													}
													Iterator itd = diag.iterator();
													float[] widthsInner3={1f};
													PdfPTable table3 = new PdfPTable(widthsInner3);
													table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													table3.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
													
													while(itd.hasNext()){
														ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
														if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
															String val1	= "0",val2="0";
															if(paramObj.getValue1()!=null){
																val1	=	paramObj.getValue1().toString();
															}else{
																val1="";
															}
															if(paramObj.getValue2()!=null){
																val2	=	paramObj.getValue2().toString();
															}else{
																val2="";
															}
															String operator1="",operator2="",prefix="",sufix="";
															if(paramObj.getOperator3()!=null){
																operator1=paramObj.getOperator3();
															}
															if(paramObj.getOperator4()!=null){
																operator2=paramObj.getOperator4();
															}
															if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
																prefix=paramObj.getPrefixDesc();
															}
															if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
																sufix=paramObj.getSuffix();
															}
															PdfPCell i2=null;
															if(!val1.equals("") && !val2.equals("")){
																 i2 =	new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																 i2.disableBorderSide(Rectangle.BOX);
															}else{
																 i2 =	new PdfPCell( new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																 i2.disableBorderSide(Rectangle.BOX);
															}
															table3.addCell(i2);
														}
													} 
													
													if(resultVO.getManualResult() != null && resultVO.getPrefixType()!=null && resultVO.getPrefixType().equalsIgnoreCase("N")) {	
													h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}else {
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}
													h2.disableBorderSide(Rectangle.BOX);
													table1.addCell(h1);
													table1.addCell(h2);
													table1.addCell(h3);
													table1.addCell(table3);
													
													if(methodName!=null && !methodName.equalsIgnoreCase("")){	
														PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
														}
	
													diag.clear();
												}else{
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											}else if(resultType.equalsIgnoreCase("Fixed")){
												float[] widthsDR={0.55f,0.3f,0.12f,0.18f,0.25f};
												PdfPTable table13 = new PdfPTable(widthsDR);
												table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell h1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h1.disableBorderSide(Rectangle.BOX);
												PdfPCell h2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												h2.disableBorderSide(Rectangle.BOX);
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												
												table1.addCell(h1);
												table1.addCell(h2);
												table1.addCell("---");
												table1.addCell("---");
												if(methodName!=null && !methodName.equalsIgnoreCase("")){
													PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}
											}else{
												if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
													PdfPCell n2 = null;
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													String	finalManResult= removeHtmlTags(manulRes);
													if(resultVO.getManualResult()!=null){
														//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
														if(manulRes!=null) {
															String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
															for(String resVal:resArrayValues) {				
																resVal+="\n";
																n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
																n2.disableBorderSide(Rectangle.BOX);
																tableEditor.addCell(n2);
															}			
														}
													}else{
														n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														n2.disableBorderSide(Rectangle.BOX);
														tableEditor.addCell(n2);
													}
													//n2.disableBorderSide(Rectangle.BOX);
													//tableEditor.addCell(n2);
												}else{
												
												float[] widthsDR={0.55f,0.3f,0.12f,0.18f,0.25f};
												PdfPTable table4 = new PdfPTable(widthsDR);
												table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												PdfPCell n2 = null;
												if(resultVO.getManualResult()!=null){
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													String	finalManResult= removeHtmlTags(manulRes);
													//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													if(manulRes!=null) {
														String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
														for(String resVal:resArrayValues) {				
															resVal+="\n";
															n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															n2.disableBorderSide(Rectangle.BOX);
															table1.addCell(n2);
														}			
													}
												}else{
													n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													n2.disableBorderSide(Rectangle.BOX);
													table1.addCell(n2);
												}
												//n2.disableBorderSide(Rectangle.BOX);
												//table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												
													if(methodName!=null && !methodName.equalsIgnoreCase("")){
														PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
													}
												}
											}
										}else { //Direct Test
											//Department Name
											MasterDepartmentTbl masDepTbl4 = null;
													if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
														masDepTbl4=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
											if(masDepTbl4!=null && !masDepTbl4.equals("") && !deptNameFlag){
												PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl4.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
												deptName.setColspan(5);
												deptName.disableBorderSide(Rectangle.BOX);														
												if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl4.getDepartmentDesc()))){
													table1.addCell(deptName);
													deptNameCompare=masDepTbl4.getDepartmentDesc();
												}else{
													deptNameCompare=masDepTbl4.getDepartmentDesc();
												}
												deptNameFlag=true;
												
											}
											if(resultType.equalsIgnoreCase("Value")){
												Session session2	=	HibernateUtil.getSessionFactory().openSession();
												try{
													//session2.beginTransaction();
													diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
													//session2.getTransaction().commit();
												}catch(Exception e){
													util.printStackTraceMessage(e);
													log.error(e);
												}finally{
													if(session2.isOpen()){
														session2.close();
													}
												}
												if(diag!=null && diag.size()>0 ){
													float[] widthsDR={0.55f,0.1f,0.001f,0.55f};
													PdfPTable table12 = new PdfPTable(widthsDR);
													table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table12.setWidthPercentage(100);
													table12.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_LEFT);
													float[] widthsDRgg={1f};
													PdfPTable table4g = new PdfPTable(widthsDRgg);
													table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table4g.setWidthPercentage(100);
													String testDesc = resultVO.getMasterTestTbl().getTestDesc();
													
													if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
														testDesc = "*"+testDesc;
													}
													PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h1.disableBorderSide(Rectangle.BOX);
													String methodName	=	"";
													if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
														methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
													}
													PdfPCell h2		=null;
													String resultUom 	=	"";
													if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
													PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													h3.disableBorderSide(Rectangle.BOX);
												
													Iterator itd = diag.iterator();
													float[] widthsInner3={1f};
													PdfPTable table3 = new PdfPTable(widthsInner3);
													table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
													table3.setWidthPercentage(100);
													while(itd.hasNext()){
														ParametersValueTbl paramObj = (ParametersValueTbl) itd.next(); 
														if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
															//Double val1	=0.0d,val2=0.0d;
															String val1	= "0",val2="0";
															if(paramObj.getValue1()!=null){
																val1	=	paramObj.getValue1().toString();
															}else{
																val1="";
															}
															if(paramObj.getValue2()!=null){
																val2	=	paramObj.getValue2().toString();
															}else{
																val2="";
															}
															String operator1="",operator2="",prefix="",sufix="";
															if(paramObj.getOperator3()!=null){
																operator1=paramObj.getOperator3();
															}
															if(paramObj.getOperator4()!=null){
																operator2=paramObj.getOperator4();
															}
															if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
																prefix=paramObj.getPrefixDesc();
															}
															if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){
																sufix=paramObj.getSuffix();
															}
															PdfPCell i2 =null;
															if(!val1.equals("") && !val2.equals("")){
																i2 =	new PdfPCell(new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																i2.disableBorderSide(Rectangle.BOX);
															}else{
																i2 =	new PdfPCell(new Paragraph(prefix+operator1+val1+" "+operator2+val2+sufix,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																i2.disableBorderSide(Rectangle.BOX);
															}
															table3.addCell(i2);
														}
													} 
													if(resultVO.getManualResult() != null && resultVO.getPrefixType()!=null && resultVO.getPrefixType().equalsIgnoreCase("N")) {		
													h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}else {
														h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}
													h2.disableBorderSide(Rectangle.BOX);
		
													table1.addCell(h1);
													table1.addCell(h2);
													table1.addCell(h3);
													table1.addCell(table3);
													
													if(methodName!=null && !methodName.equalsIgnoreCase("")){
														PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
														}
													diag.clear();
													
												}else{
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
													table1.addCell("");
												}
											}else if(resultType.equalsIgnoreCase("Fixed")){
												float[] widthsDR={0.7f,0.15f,0.30f,0.30f};
												PdfPTable table13 = new PdfPTable(widthsDR);
												table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table13.setWidthPercentage(100);
												float[] widthsDRgg={1f};
												PdfPTable table4g = new PdfPTable(widthsDRgg);
												table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												
												PdfPCell n2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												n2.disableBorderSide(Rectangle.BOX);
												table1.addCell(n2);
												table1.addCell("---");
												table1.addCell("---");
												
												if(methodName!=null && !methodName.equalsIgnoreCase("")){
													PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
													meth1.setPaddingTop(0f);
													meth1.disableBorderSide(Rectangle.BOX);
													table1.addCell(meth1);
													table1.addCell(" ");
													table1.addCell(" ");
													table1.addCell(" ");
												}
												
											}else{
												if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
													PdfPCell n2 = null;
													if(resultVO.getManualResult()!=null){
														String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
																.replaceAll("<br>","\n")
																.replaceAll("&lt;", "<")
																.replaceAll("&gt;", ">")
																.replaceAll("<b>","")
																.replaceAll("</b>","")
																.replaceAll("<u>","")
																.replaceAll("</u>","")
																.replaceAll("<p>","\n")
																.replaceAll("</p>","\n")
																.replace("<p align=center>","")
																.replaceAll("<p align=left>","")
																.replaceAll("<p align=right>","")
																.replaceAll("<span>","")
																.replaceAll("</span>","")
																.replaceAll("</br>","\n");
														
														for(int ii=1;ii<manulRes.length();ii++){
														    if(manulRes.contains("<")){
																int a=manulRes.indexOf("<");
																int b=manulRes.indexOf(">"); 
																String ab="";
																if(b!=-1){
																    ab=manulRes.substring(a,b+1);
																    manulRes=manulRes.replace(ab, " ");
																}
															}
														}
														
														String	finalManResult= removeHtmlTags(manulRes);
														//n2 =	new PdfPCell( new Paragraph(manulRes,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
														if(manulRes!=null) {
															String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
															for(String resVal:resArrayValues) {				
																resVal+="\n";
																n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
																n2.disableBorderSide(Rectangle.BOX);
																tableEditor.addCell(n2);
															}			
														}
													}else{
														n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
														n2.disableBorderSide(Rectangle.BOX);
														tableEditor.addCell(n2);
													}
													
													//table1.addCell(n2);
												
												}else{
												float[] widthsDR={0.7f,0.15f,0.30f,0.30f};
												PdfPTable table4 = new PdfPTable(widthsDR);
												table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4.setWidthPercentage(100);
												float[] widthsDRgg={1f};
												PdfPTable table4g = new PdfPTable(widthsDRgg);
												table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
												table4g.setWidthPercentage(100);
												String testDesc = resultVO.getMasterTestTbl().getTestDesc();
												if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
													testDesc = "*"+testDesc;
												}
												PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												n1.disableBorderSide(Rectangle.BOX);
												table1.addCell(n1);
												String methodName	=	"";
												if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
													methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
												}
												
												PdfPCell n2 = null;
												
												if(resultVO.getManualResult()!=null){
													String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
															.replaceAll("<br>","\n")
															.replaceAll("&lt;", "<")
															.replaceAll("&gt;", ">")
															.replaceAll("<b>","")
															.replaceAll("</b>","")
															.replaceAll("<u>","")
															.replaceAll("</u>","")
															.replaceAll("<p>","\n")
															.replaceAll("</p>","\n")
															.replace("<p align=center>","")
															.replaceAll("<p align=left>","")
															.replaceAll("<p align=right>","")
															.replaceAll("<span>","")
															.replaceAll("</span>","")
															.replaceAll("</br>","\n");
													
													for(int ii=1;ii<manulRes.length();ii++){
													    if(manulRes.contains("<")){
															int a=manulRes.indexOf("<");
															int b=manulRes.indexOf(">"); 
															String ab="";
															if(b!=-1){
															    ab=manulRes.substring(a,b+1);
															    manulRes=manulRes.replace(ab, " ");
															}
														}
													}
													if(manulRes!=null) {
														String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
														for(String resVal:resArrayValues) {				
															resVal+="\n";
															n2 =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
															n2.disableBorderSide(Rectangle.BOX);
															table1.addCell(n2);
														}			
													}
													//n2 =	new PdfPCell( new Paragraph(resultVO.getManualResult().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;", "<").replace("&gt;", ">"),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}else{
													n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}
												//n2.disableBorderSide(Rectangle.BOX);
												//table1.addCell(n2);
												table1.addCell(" ");
												table1.addCell(" ");
													if(methodName!=null && !methodName.equalsIgnoreCase("")){
														PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",6,Font.NORMAL,Color.BLACK)));
														meth1.setPaddingTop(0f);
														meth1.disableBorderSide(Rectangle.BOX);
														table1.addCell(meth1);
														table1.addCell(" ");
														table1.addCell(" ");
														table1.addCell(" ");
													}
												}
											}
										}
							        } else {
							        	MasterDepartmentTbl masDepTbl3 = null;
										if(deptIDMiCro!=null && !deptIDMiCro.equals(""))
											masDepTbl3=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptIDMiCro.toString(), 0, 0);
										if(masDepTbl3!=null && !masDepTbl3.equals("") && !deptNameFlag){
											PdfPCell deptName   = new PdfPCell(new Paragraph(masDepTbl3.getDepartmentDesc().toUpperCase(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
											deptName.setColspan(5);
											deptName.disableBorderSide(Rectangle.BOX);														
											if(deptNameCompare.length()<=0 || (deptNameCompare!=null && !deptNameCompare.equals("") && !deptNameCompare.equals(masDepTbl3.getDepartmentDesc()))){
												table1.addCell(deptName);
												deptNameCompare=masDepTbl3.getDepartmentDesc();
											}else{
												deptNameCompare=masDepTbl3.getDepartmentDesc();
											}
											deptNameFlag=true;
										}
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && groupID.equals("") ){
											groupID	=	resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId();
											PdfPCell k2g =  new PdfPCell(new Paragraph(""+resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialDesc(),FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
											k2g.setColspan(5);
											k2g.setBorder(PdfPCell.NO_BORDER);
											k2g.disableBorderSide(Rectangle.BOX);
											k2g.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											table1.addCell(k2g);
											if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl()!=null && resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
											}	
										}
										//start sub head
										if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null && resultVO.getMasterTestTbl()!=null){
											groupSubHead = ldao.getGroupSubHeading(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId(), resultVO.getMasterTestTbl().getTestId());
										}
										if(groupSubHead!=null){
											if(groupSubHead.equals("") || groupSubHeadTemp.equalsIgnoreCase(groupSubHead)){
												groupSubHeadTemp	=	groupSubHead;
												if(groupSubHead.equals("")){ 
													PdfPCell k1tgg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
													k1tgg.disableBorderSide(Rectangle.BOX);
													table1.addCell(k1tgg);
												}
											}else{
												groupSubHeadTemp	=	groupSubHead;	
												PdfPCell k1tg   = new PdfPCell(new Paragraph(groupSubHead,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
												k1tg.setColspan(4);
												k1tg.disableBorderSide(Rectangle.BOX);
												table1.addCell(k1tg);
											}
										}else{
											groupSubHead	= "";
											groupSubHeadTemp = "";
										}
							        	
							        	Chunk c1MGS	=	new Chunk(""+resultVO.getMasterTestTbl().getTestDesc(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
							        	Paragraph chkPgh	=	new  Paragraph("",FontFactory.getFont("Calibri"));
							        	chkPgh.add(c1MGS);
										PdfPCell k2p 	= new PdfPCell(chkPgh);
										k2p.setColspan(3);
										k2p.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										k2p.disableBorderSide(Rectangle.TOP);
										k2p.disableBorderSide(Rectangle.LEFT);
										k2p.disableBorderSide(Rectangle.RIGHT);
										k2p.disableBorderSide(Rectangle.BOTTOM);
										table1MI.addCell(k2p);
										
										Chunk reMal1	=	new Chunk(""+"Oragnism Isolated : ",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
										Paragraph remalPgh	=	new  Paragraph();
							        	remalPgh.add(reMal1);
							        	String	manulRes = resultVO.getManualResult().toString().replaceAll("&nbsp;"," ")
												.replaceAll("<br>","\n")
												.replaceAll("&lt;", "<")
												.replaceAll("&gt;", ">")
												.replaceAll("<b>","")
												.replaceAll("</b>","")
												.replaceAll("<u>","")
												.replaceAll("</u>","")
												.replaceAll("<p>","\n")
												.replaceAll("</p>","\n")
												.replace("<p align=center>","")
												.replaceAll("<p align=left>","")
												.replaceAll("<p align=right>","")
												.replaceAll("<span>","")
												.replaceAll("</span>","")
												.replaceAll("</br>","\n");
										
										for(int ii=1;ii<manulRes.length();ii++){
										    if(manulRes.contains("<")){
												int a=manulRes.indexOf("<");
												int b=manulRes.indexOf(">"); 
												String ab="";
												if(b!=-1){
												    ab=manulRes.substring(a,b+1);
												    manulRes=manulRes.replace(ab, " ");
												}
											}
										}
										
										String	finalManResult= removeHtmlTags(manulRes);
										Chunk reMal2	=	new Chunk("");
										if(manulRes!=null) {
											String[] resArrayValues = manulRes.split("(?=\\d\\.)|(\\r?\\n|\\n)");
											for(String resVal:resArrayValues) {				
												resVal+="\n";
												reMal2	=	new Chunk(resVal,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
												remalPgh.add(reMal2);
											}			
										}
										//Chunk reMal2	=	new Chunk(resultVO.getManualResult(),FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK));
							        	//Paragraph remalPgh	=	new  Paragraph();
							        	//remalPgh.add(reMal1);
							        	//remalPgh.add(reMal2);
										PdfPCell n11k 	= new PdfPCell(remalPgh);
										
										n11k.setColspan(3);
										n11k.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										n11k.setBorder(PdfPCell.NO_BORDER);
										n11k.disableBorderSide(Rectangle.LEFT);
										n11k.disableBorderSide(Rectangle.RIGHT);
										table1MI.addCell(n11k);
										ArrayList<LabOrganResultTbl> labOrgList	=	util.tableDetailsOrderById("LabOrganResultTbl", "labResultMcTbl.resultId",resultVO.getResultId().toString(),"masterOrganismTbl.organismId");
										
										if(labOrgList!=null && labOrgList.size()>0){
											Iterator itLab	=	labOrgList.iterator();
											String organismName	=	"";
											while (itLab.hasNext()) {
												LabOrganResultTbl rLabOrg = (LabOrganResultTbl) itLab.next();
												if(organismName.equals("") || (!organismName.equals("") && !organismName.equals(rLabOrg.getMasterOrganismTbl().getOrganismDesc()))){
													organismName	=	rLabOrg.getMasterOrganismTbl().getOrganismDesc();
													PdfPCell n1M1 	= 	new PdfPCell(new Paragraph("Susceptibility report for  : "+rLabOrg.getMasterOrganismTbl().getOrganismDesc(),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
													n1M1.setColspan(3);
													n1M1.setBorder(PdfPCell.NO_BORDER);
													table1MI.addCell(n1M1);
													PdfPCell n1M1b 	= 	new PdfPCell();
													n1M1b.setColspan(3);
													n1M1b.setBorder(PdfPCell.NO_BORDER);
													table1MI.addCell(n1M1b);
													PdfPCell k1t1 = new PdfPCell(new Paragraph("Antibiotics",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													PdfPCell k1tM = new PdfPCell( new Paragraph("Susceptibility",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													PdfPCell k2t1 = new PdfPCell( new Paragraph("MIC Value (µg/ml)",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													k1t1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k1tM.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													k2t1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
													table1MI.addCell(k1t1);
													table1MI.addCell(k1tM);
													table1MI.addCell(k2t1);
												}
												//added by varshini for result dropdown 
												PdfPCell n3M = null;
												if(rLabOrg.getResult()!=null){
													if(rLabOrg.getResult().equalsIgnoreCase("S")){
														n3M =	new PdfPCell( new Paragraph("Sensitive",FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
													}else if(rLabOrg.getResult().equalsIgnoreCase("MS")){
														n3M =	new PdfPCell( new Paragraph("Moderately Sensitive",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}else if(rLabOrg.getResult().equalsIgnoreCase("R")){
														n3M =	new PdfPCell( new Paragraph("Resistant",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}else{
														n3M =	new PdfPCell( new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
													}
												}else{
													n3M =	new PdfPCell( new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												}
												PdfPCell n2M =	new PdfPCell( new Paragraph(rLabOrg.getMasterAntibioticsTbl().getAntibioticsDesc(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												PdfPCell n4M =	new PdfPCell( new Paragraph(rLabOrg.getMic(),FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
												table1MI.addCell(n2M);
												table1MI.addCell(n3M);
												table1MI.addCell(n4M);
											}
											PdfPCell staticData1 	= new PdfPCell(new  Paragraph("Test done by BD Phoenix/Kirby Bauer disc diffusion method ",FontFactory.getFont("italic",9,Font.BOLD,Color.BLACK)));
											staticData1.setColspan(3);
											staticData1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData1.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData1);
											Paragraph a1M = new Paragraph();
											PdfPCell staticData3 	= new PdfPCell(a1M);
											staticData3.setColspan(3);
											staticData3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData3.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData3);
											Paragraph a1M2 = new Paragraph();
											PdfPCell staticData4 	= new PdfPCell(a1M2);
											staticData4.setColspan(3);
											staticData4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData4.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData4);
											
											Paragraph a1M3 = new Paragraph();
											PdfPCell staticData5 	= new PdfPCell(a1M3);
											staticData5.setColspan(3);
											staticData5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											staticData5.setBorder(PdfPCell.NO_BORDER);
											table1MI.addCell(staticData5);
											labOrgList.clear();
										}
							        }
								index++;
						        }
								 /*if(microCheck.equals("Micro")){ 
							        	
									
								        PdfPCell p12H	=	new PdfPCell(table1Head);
								        p12H.disableBorderSide(Rectangle.LEFT);
								        p12H.disableBorderSide(Rectangle.RIGHT);
								        p12H.setBorderWidth(1f);
										htable.addCell(p12H);
										
								        PdfPCell p12	=	new PdfPCell(table1);
										p12.setPaddingTop(5);
										p12.setBorderWidth(0f);
										htable.addCell(p12);
										
										
										PdfPCell p12Editor	=	new PdfPCell(tableEditor);
										p12Editor.setPaddingTop(5);
										p12Editor.setBorderWidth(0f);
										htable.addCell(p12Editor);
										
										PdfPCell p12MH	=	new PdfPCell(table1MI);
							        	p12MH.setPadding(0);
							        	p12MH.setBorder(PdfPCell.NO_BORDER);
										p12MH.setBorderWidth(0f);
										htable.addCell(p12MH);
							        }*/
						        if (microCheck.equals("Micro")) {
									PdfPCell p12MH = new PdfPCell(table1MI);
									p12MH.setPadding(0);
									p12MH.setBorder(PdfPCell.NO_BORDER);
									p12MH.setBorderWidth(0f);
									htable.addCell(p12MH);

								} else {
									PdfPCell p12H = new PdfPCell(table1Head);
									p12H.disableBorderSide(Rectangle.LEFT);
									p12H.disableBorderSide(Rectangle.RIGHT);
									p12H.setBorderWidth(1f);
									htable.addCell(p12H);
									PdfPCell p12 = new PdfPCell(table1);
									p12.setPadding(5);
									p12.setBorderWidth(0f);
									htable.addCell(p12);
									PdfPCell p12Editor	=	new PdfPCell(tableEditor);
									p12Editor.setPaddingTop(5);
									p12Editor.setBorderWidth(0f);
									htable.addCell(p12Editor);
								}
								htable.setHeaderRows(2);
									
									float[] width={0.30f,0.35f,0.30f,0.30f};
									PdfPTable table4 = new PdfPTable(width);
									table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
									table4.setWidthPercentage(100);
									PdfPCell tt =  new PdfPCell(new Paragraph(""));
									tt.setColspan(4);
									tt.disableBorderSide(Rectangle.TOP);									
									tt.disableBorderSide(Rectangle.LEFT);
									tt.disableBorderSide(Rectangle.RIGHT);
									tt.disableBorderSide(Rectangle.BOTTOM);
									table4.addCell(tt);
									if(machineName!=null && !machineName.equals("")){
										PdfPCell j1g =  new PdfPCell(new Paragraph("This Test is Performed on "+machineName,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
										j1g.setColspan(4);
										j1g.setBorder(PdfPCell.NO_BORDER);
										table4.addCell(j1g);
									}
									if(finalComments!=null && !finalComments.equals("")){
										Paragraph cm1 =new  Paragraph("Comments ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
										PdfPCell cm2 = new PdfPCell(new Paragraph(": "+finalComments,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
										cm2.setColspan(3);
										cm2.setBorder(PdfPCell.NO_BORDER);
										table4.addCell(cm1);
										table4.addCell(cm2);
									}
									if(finalRemarks!=null && !finalRemarks.equals("")){
										Paragraph j1 =new  Paragraph("Remarks ",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK));
										PdfPCell j2 = new PdfPCell(new Paragraph(": "+finalRemarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.BOLD,Color.BLACK)));
										j2.setColspan(3);
										j2.setBorder(PdfPCell.NO_BORDER);
										table4.addCell(j1);
										table4.addCell(j2);
									}
									//test
									 PdfPCell p12L =	new PdfPCell(table4);
									 p12L.disableBorderSide(Rectangle.LEFT);
									 p12L.disableBorderSide(Rectangle.RIGHT);
									 p12L.disableBorderSide(Rectangle.BOTTOM);
									 p12L.disableBorderSide(Rectangle.TOP);
									 p12L.setLeading(0f, 0f);
									 htable.addCell(p12L);
							}
				        }
					}
						
				}
			}
			
			
			float[] widthsDR1={0.6f,0.4f};
			PdfPTable table41 = new PdfPTable(widthsDR1);
			table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table41.setWidthPercentage(100);
			
			if(user!=null && !user.getEmpDetailsTbl().equals("") && user.getEmpDetailsTbl().getDigitalSignature()!=null){
				hodSignature =user.getEmpDetailsTbl().getDigitalSignature();
			}
			float[] widthsDR1Digital={1f};
			PdfPTable table41Digi = new PdfPTable(widthsDR1Digital);
			table41Digi.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table41Digi.setWidthPercentage(100);
			if(hodSignature != null && hodSignature.length>0){
				Image qrimg	    					=	Image.getInstance(hodSignature);
				qrimg.scaleToFit(50, 30);
				qrimg.setAlignment(Image.ALIGN_RIGHT);
				PdfPCell n111HHImg = new PdfPCell();
				n111HHImg.setBorder(PdfPCell.NO_BORDER);
				n111HHImg.setFixedHeight(40f);
		    	n111HHImg.addElement(qrimg);
		    	n111HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		    	table41Digi.addCell(n111HHImg);
			}else{
				table41Digi.addCell("");
			}
			
			document.add(new Paragraph("\n"));
			PdfPCell NOTE0 = new PdfPCell(new Paragraph("Authorized Signature",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
			NOTE0.setColspan(2);
			NOTE0.setBorder(PdfPCell.NO_BORDER);
			NOTE0.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table41Digi.addCell(NOTE0);
			PdfPCell NOTE9 = new PdfPCell(new Paragraph("Note: Clinically correlate.Kindly discuss if necessary",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			NOTE9.setColspan(2);
			NOTE9.setBorder(PdfPCell.NO_BORDER);
			NOTE9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table41Digi.addCell(NOTE9);
			
			PdfPCell NOTE10 = new PdfPCell(new Paragraph("Typed By:"+checkedBy,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			NOTE10.setColspan(2);
			NOTE10.setBorder(PdfPCell.NO_BORDER);
			NOTE10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table41Digi.addCell(NOTE10);
			PdfPCell NOTE11 = new PdfPCell(new Paragraph("This report relates to the material submitted in the Lab",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			NOTE11.setColspan(2);
			NOTE11.setBorder(PdfPCell.NO_BORDER);
			NOTE11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table41Digi.addCell(NOTE11);
			PdfPCell NOTE12 = new PdfPCell(new Paragraph("TEST MARKED WITH * ARE OUTSIDE THE ACCREDITED SCOPE OF THE LABORATORY",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			NOTE12.setColspan(2);
			NOTE12.setBorder(PdfPCell.NO_BORDER);
			NOTE12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table41Digi.addCell("");
			PdfPCell n1GN1 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			n1GN1.setBorder(PdfPCell.NO_BORDER);
			n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table41Digi.addCell(n1GN1);
			
		//test 2
		 PdfPCell p12LH =	new PdfPCell(table41Digi);
		 p12LH.disableBorderSide(Rectangle.LEFT);
		 p12LH.disableBorderSide(Rectangle.RIGHT);
		 p12LH.disableBorderSide(Rectangle.BOTTOM);
		 p12LH.disableBorderSide(Rectangle.TOP);
		 p12LH.setLeading(0f, 0f);
		 htable.addCell(p12LH);
		 
		 
		  if(!ammendum.equals("")){
				float[] wg1	=	{1f};
				PdfPTable gg1 		= 	new PdfPTable(wg1);
				gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				gg1.setWidthPercentage(100);
				PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sgh.disableBorderSide(Rectangle.BOX);
				gg1.addCell(sgh);
				
				PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				sg1.disableBorderSide(Rectangle.BOX);
				gg1.addCell(sg1);
				
				if(ammendBySig != null && ammendBySig.length>0){
					Image qrimg	    					=	Image.getInstance(ammendBySig);
					qrimg.scaleToFit(80, 70);
					qrimg.setAlignment(Image.ALIGN_RIGHT);
					PdfPCell n111HHImg = new PdfPCell();
					n111HHImg.setBorder(PdfPCell.NO_BORDER);
					n111HHImg.setFixedHeight(70f);
					n111HHImg.addElement(qrimg);
					n111HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			    	gg1.addCell(n111HHImg);
				}else{
					gg1.addCell("");
				}
				PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				n21.setBorder(PdfPCell.NO_BORDER);
				n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				gg1.addCell(n21);
				PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				n1G.setBorder(PdfPCell.NO_BORDER);
				n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				gg1.addCell(n1G);
				PdfPCell n111g = new PdfPCell(new Paragraph(ammendByDesig,FontFactory.getFont("Calibri",7,Font.BOLD,Color.BLACK)));
				n111g.setBorder(PdfPCell.NO_BORDER);
				n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				gg1.addCell(n111g);
				PdfPCell slrg = new PdfPCell(new Paragraph(ammendByRegNum,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				slrg.setBorder(PdfPCell.NO_BORDER);
				slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				gg1.addCell(slrg);
				
				PdfPCell eor1 =	new PdfPCell(gg1);
				eor1.setPadding(0);
				eor1.setBorderWidth(0f);
				htable.addCell(eor1);
		    }
		  	//End of Report 
			float[] wg	=	{1f};
			PdfPTable gg 		= 	new PdfPTable(wg);
			gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			gg.setWidthPercentage(100);
			PdfPCell sg = new PdfPCell(new Paragraph("-----------: End of Report :------------",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.disableBorderSide(Rectangle.BOX);
			gg.addCell(sg);
			PdfPCell eor =	new PdfPCell(gg);
			eor.setPadding(0);
			eor.setBorderWidth(0f);
			htable.addCell(eor);
		  
		  document.add(htable);
		  if(deptList!=null && deptList.size()>0)
			  deptList.clear();
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/labPrint"+patientId+""+serRenId+"CHL"+".pdf";
			PdfStamper stamper	=	new PdfStamper(reader, new FileOutputStream(str1));
			PdfContentByte under = null;
			int totalPages = reader.getNumberOfPages();
			for (int page = 1; page <= totalPages; page++) {
				under = stamper.getUnderContent(page);
				String pageXofY = String.format("Page %d of %d", page,totalPages);
				Phrase explanation3 = new Phrase(pageXofY, new Font(Font.TIMES_ROMAN,10, Font.BOLD, Color.BLACK));
				ColumnText.showTextAligned(under, com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500, 55, 0);
			}
			reader.close();
			stamper.close(); 
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printFormId","labPrint"+patientId+""+serRenId+"CHL");
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	public boolean isNumber(String s) 
	{ 
	    for (int i = 0; i < s.length(); i++) 
	    if (Character.isDigit(s.charAt(i))== false) 
	        return false; 

	    return true; 
	}
	public static String removeHtmlTags(String htmlString){
	   Document document = Jsoup.parse(htmlString);
		return document.text();
	}
	public void directTestPrintPreview22(List<Integer> listObj ,String patientId,String episodeId,String orderId,String barcodeId,String serRenId,String issuedTo,HttpServletRequest request ,HttpServletResponse response) {

		log.info("-----------------getLabPrint--------------------");
		try{
		ArrayList<LabResultMcTbl> list 		=	null;
		SimpleDateFormat sdfH	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		String materialId		=	"";
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 15, 150, 20);
		document.setMarginMirroring(true);
		document.setMarginMirroringTopBottom(true);
		String str 				=	 request.getRealPath("/");
		str 					=	 str+"/Prints/labPrint"+patientId+""+serRenId+".pdf";
		FileOutputStream ouputstream1=new FileOutputStream(str);
		PdfWriter.getInstance(document,ouputstream1);
		document.open();
		
		 boolean blogBolt = false;
	     ArrayList<String> critList = new ArrayList<String>();
		if(listObj!=null && listObj.size()>0){
			list			=	getDirectServiceList11(listObj);
			float[] hwidths={1f};
	        PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
			if(list!=null && list.size()>0){
				try{
				LabResultMcTbl lr = (LabResultMcTbl)list.get(0);
				materialId	=	lr.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				if(lr.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("PA0023")&&list.size()>=8){
					double tot = 0.0;
					for(int t=4;t<=8;t++){
						LabResultMcTbl lrm = (LabResultMcTbl)list.get(t);
						if(lrm.getManualResult()!=null && !lrm.getManualResult().equalsIgnoreCase("") && lrm.getManualResult().matches("[0-9.]")){
						    tot = tot + Double.parseDouble(lrm.getManualResult().toString());
						}
					}
					if(tot<50){
						critList.add("PA0589");
						critList.add("PA0590");
						critList.add("PA0591");
						critList.add("PA0592");
						critList.add("PA0593");
					}
				}
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				int index	=	1;
			
				String groupID				=	"";
				String authorizedBy			=	"";
				String secLvlAuthBy			=	"";
				String checkedBy			=	"";
				String authorizedDate		=	"";
				String hodName				=	"";
				String machineName			=	"";
				byte[] hodSignature			=	null;
				byte[] secLvlAuthSig		=	null;
				
					String authQfn		=	"";
				String authDesig	=	"";
				String secLvlAuthDesig = "";
				String secLvlAuthQfn		=	"";
				String regNum      = "";
				String secAuthRegNum = "";
				String secLvlAuthDate  = "";
				String emerDateTime="";
				String ammendum  = "";
				String ammendumBy = "";
				String ammendByDesig = "";
				String ammendByQfn		=	"";
				String ammendByRegNum = "";
				byte[] ammendBySig		=	null;
				String ammendDate = "";
				String finalRemarks = "";
				String reportedDate = "";
		        PdfPTable table1 = null;
		        String userIdForUser	=	"";
		       
				if(materialId.equals("BC0012") || materialId.equals("BC0311")){
					 float[]  widthgs={0.35f,0.15f,0.40f,0.10f};
					 table1 = new PdfPTable(widthgs);
				}else{
					float[] widthgs={0.55f,0.30f,0.20f,0.10f};
					table1 = new PdfPTable(widthgs);
				}
		        table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
				table1.setWidthPercentage(100);
				
				float[] widthHead={0.55f,0.3f,0.15f,0.25f,0.15f};
				PdfPTable table1Head = new PdfPTable(widthHead);
				table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
				table1Head.setWidthPercentage(100);
				
				String testtemp="";
				Double temp=0.0;
				Double man=0.0;
				String materialTestId  =  "";
				String grpId  	="";
		        for (LabResultMcTbl resultVO	:list) {
		        	String matTestId = resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
		        	if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null){
		        	if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId()!=null){
		        	 grpId     =resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId();
		        	}
		        	}
					ArrayList<ParametersValueTbl> diag	= null;
					materialTestId  =  matTestId;
					String pId			=	"";
					String eId			=	"";
					String uniqueID      =   "";
					String pTitle		=	"";
					String dTitle		=	"";
					String fName		=	"";
					String lName		=	"";
					String patName		=	"";
					String age			=	"";
					String genderDesc	=	"";
					String genderSingleL=	"";
					String resultType	=	"";
					String specimanType	=	"";
					String specimanTypeFianl =	"";
					String consDr		=	"";
					String location		=	"";
					String bedName		=	"";
					
					String collectedDate=	"";
					String receivedDate =	"";
					String category = "";
					String sampleType ="";
					
					if(index==1){
						if(resultVO.getPatientDetailsTbl()!=null){
							pId=resultVO.getPatientDetailsTbl().getPatientId();
							if(resultVO.getPatientDetailsTbl().getMasterTitleTbl()!=null && resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								pTitle	=	resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(resultVO.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	resultVO.getPatientDetailsTbl().getFirstName();
								fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
							}if( resultVO.getPatientDetailsTbl().getLastName()!=null){
								lName	=	 resultVO.getPatientDetailsTbl().getLastName();
							}
							patName	=	pTitle+" "+fName+" "+lName;
							if(resultVO.getPatientDetailsTbl().getDob()!=null){
								String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(resultVO.getPatientDetailsTbl().getDob()));
								if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
									String[] splited = agefull.split("Y");//Split the string by spaces
									if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
										age	=	splited[0]+"Y";
									}
								}else{
									age	=	agefull;
								}
							}
							if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
								genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								if(genderDesc.equalsIgnoreCase("Male")){
									genderSingleL	=	"M";
								}else{
									genderSingleL	=	"F";
								}
							}
							
						}
						if(resultVO.getMachineName()!=null){
							machineName	=	resultVO.getMachineName();
						}
						if(resultVO.getGeneratedBy()!=null){
							checkedBy		=	resultVO.getGeneratedBy();	
						}
						String 	userName	=	"";
						if(checkedBy!=null && !checkedBy.equals("")){
					         String date1array[]=checkedBy.split("-");
					         userName=date1array[0];
					         if(userName!=null && !userName.equals("")){
					        	 UserProfilesTbl userEmpId=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userName", userName, 0, 0);
					        	 if(userEmpId!=null && !userEmpId.equals("")){
					        		 userIdForUser=userEmpId.getEmpDetailsTbl().getEmpCode();
					        	 }
					         }
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName().equals("") ){
							authorizedBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName().equals("")&& !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthBy	=	"Dr. "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName();
							}
					    }
						
						if(resultVO.getAuthTime()!=null){
							authorizedDate	=	sdfH.format(resultVO.getAuthTime());
							if(resultVO.getFinalRemarks()!=null){
								finalRemarks = resultVO.getFinalRemarks();
							}else{
								finalRemarks = resultVO.getRemarks();
							}
						}else{
							if(resultVO.getRemarks()!=null){
								finalRemarks = resultVO.getRemarks();
							}
						}
						
						if(resultVO.getEmerDateTime()!=null && !resultVO.getEmerDateTime().equals("")){
							emerDateTime	=	sdfH.format(resultVO.getEmerDateTime());
						}
						if(resultVO.getSecondAuthTime()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthDate	=	sdfH.format(resultVO.getSecondAuthTime());
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l && !resultVO.getSecondAuthBy().equals("") &&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature()!=null){
							secLvlAuthSig = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature();
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthDesig = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation();
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getQualification()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthQfn = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getQualification();
						}
						 
						if(resultVO.getAmmendumResult()!=null&&!resultVO.getAmmendumResult().equals("")){
							ammendum = resultVO.getAmmendumResult();
						}
						if(resultVO.getAmmendumTime()!=null){
							ammendDate = sdfH.format(resultVO.getAmmendumTime());
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName().equals("") ){
							ammendumBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation()!=null){
							ammendByDesig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getQualification()!=null){
							ammendByQfn = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getQualification();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum()!=null){
							ammendByRegNum = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature()!=null){
							ammendBySig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature();
						}
						
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum()!=null){
							regNum = "Regn.No."+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum()!=null && !resultVO.getSecondAuthBy().equals("")){
							secAuthRegNum = "Regn.No."+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserGeneratedBy()!=null){
							if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl()!=null){
								
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName();
									checkedBy	=	Character.toUpperCase(checkedBy.charAt(0)) + checkedBy.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName()!=null){
									checkedBy	=	checkedBy+" "+ resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+checkedBy;
								}
							}
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l){
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null){
								if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature()!=null){
									hodSignature	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null){
									hodName		=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
									hodName		=	Character.toUpperCase(hodName.charAt(0)) + hodName.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null){
									hodName	=	hodName+" "+ resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									hodName	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+hodName;
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation()!=null){
									authDesig	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null){
									authQfn	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification();
								}
							}
						}
						
						if(resultVO.getLabSampleMcTbl()!=null&&resultVO.getLabSampleMcTbl().getLabUniqueVal()!=null){
							uniqueID	=	resultVO.getLabSampleMcTbl().getLabUniqueVal();
						}
						if(resultVO.getGeneratedTime()!=null){
							reportedDate=sdfH.format(resultVO.getGeneratedTime());
						}
						
						if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl()!=null){
							specimanType 	=	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc();
							if(!specimanTypeFianl.contains(specimanType)){
						    	if(specimanTypeFianl.equals("")){
						    		specimanTypeFianl = specimanType;
						    	}else{
						    		specimanTypeFianl = specimanTypeFianl+","+specimanType;
						    	}
						    }
						}
						if(resultVO.getEpisodeDetailsTbl()!=null){
							eId		=	resultVO.getEpisodeDetailsTbl().getEpisodeId();
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								consDr	=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								dTitle		=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
								if(consDr!=null && !consDr.equals("")){
									consDr	=	dTitle+" "+consDr;
								}
							}
							
						}
						
						Integer serviceRenedId = 0;
						BookBedMultiLocationTbl bedMultiLoc = null; 	
						if(resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null && !resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId().equals("")){
							 serviceRenedId = resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId();
						}
						if(serviceRenedId!=null){
							bedMultiLoc 	=	(BookBedMultiLocationTbl) util.getObject("BookBedMultiLocationTbl", "episodeServiceRenderedTbl.serviceRenderedId",serviceRenedId.toString(),0,0);
						}
						if(bedMultiLoc!=null){
							if(bedMultiLoc.getMasterBedTbl()!=null && bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl()!=null && bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
								location	=	bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
								bedName		=	bedMultiLoc.getMasterBedTbl().getBedName();
							}
							category = util.getPatientPayerType(pId, eId);
						}else{
							if(!pId.equals("") && !eId.equals("")){
								BookBedTbl bed 	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", pId,"episodeDetailsTbl.episodeId",eId);
								if(bed!=null){
									if(bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
										location	=	bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
										bedName		=	bed.getMasterBedTbl().getBedName();
									}
								}
								category = util.getPatientPayerType(pId, eId);
							}
						}
						if(resultVO.getLabSampleMcTbl()!=null){
							collectedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getTimeOfCollection());
						}
						if(resultVO.getLabSampleMcTbl()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null){
							receivedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getDateOfAck());
						}
						//sample type
						if(resultVO.getSampleType()!=null){
							sampleType = resultVO.getSampleType();
						}

						
						float[] widths={0.25f,0.45f,0.25f,0.3f};
				        PdfPTable table = new PdfPTable(widths);
				        table.getDefaultCell().setBorder(Rectangle.BOX);
				        table.setWidthPercentage(100);
				        
				        if(!uniqueID.equals("")){
					        PdfPCell f1 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f2 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f3 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f4 =new PdfPCell(new  Paragraph(""+uniqueID,FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							f1.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f3.disableBorderSide(Rectangle.BOX);
							f4.disableBorderSide(Rectangle.BOX);
							table.addCell(f1);
							table.addCell(f2);
							table.addCell(f3);
							table.addCell(f4);
				        }
				        //document.add(new Paragraph("\n"));
				        PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a2 =	new PdfPCell(new  Paragraph(" "+patName,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a3 =	new PdfPCell(new  Paragraph("Age/Sex",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a4 =	new PdfPCell(new  Paragraph(" "+age+" / "+genderSingleL,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell b1 = new PdfPCell(new Paragraph("Patient ID" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b2 =new PdfPCell(new  Paragraph(" "+pId,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b3 = new PdfPCell(new Paragraph("Visit ID" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b4 =new PdfPCell(new  Paragraph(" "+eId,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						b1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						String epType	= "IP,ER,DC";	
						if(epType.contains(eId.substring(0, 2))) {
							PdfPCell c11 =new PdfPCell(new  Paragraph("Location",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c12 =new PdfPCell(new  Paragraph(" "+location,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c13 =new PdfPCell(new  Paragraph("Bed No",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c14 =new PdfPCell(new  Paragraph(" "+bedName,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							c11.disableBorderSide(Rectangle.BOX);
							c12.disableBorderSide(Rectangle.BOX);
							c13.disableBorderSide(Rectangle.BOX);
							c14.disableBorderSide(Rectangle.BOX);
							table.addCell(c11);
							table.addCell(c12);
							table.addCell(c13);
							table.addCell(c14);
						}
						
						PdfPCell d1 = new PdfPCell(new Paragraph("Ref.Doctor" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =new PdfPCell(new  Paragraph(" "+consDr,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =new PdfPCell(new  Paragraph("Category",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =new PdfPCell(new  Paragraph(" "+category,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						d1.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						d3.disableBorderSide(Rectangle.BOX);
						d4.disableBorderSide(Rectangle.BOX);
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						
						PdfPCell e1 =new PdfPCell(new  Paragraph("Sample Coll.On",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e2 =new PdfPCell(new  Paragraph(" "+collectedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e3 =new PdfPCell(new  Paragraph("Sample Received",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e4 =new PdfPCell(new  Paragraph(" "+receivedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						e1.disableBorderSide(Rectangle.BOX);
						e2.disableBorderSide(Rectangle.BOX);
						e3.disableBorderSide(Rectangle.BOX);
						e4.disableBorderSide(Rectangle.BOX);
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						PdfPCell f1 = new PdfPCell(new Paragraph("Reported On" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f2 =new PdfPCell(new  Paragraph(""+authorizedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f3 =new PdfPCell(new  Paragraph("SampleType",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f4 =new PdfPCell(new  Paragraph(" "+sampleType,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						f1.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f3.disableBorderSide(Rectangle.BOX);
						f4.disableBorderSide(Rectangle.BOX);
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(f4);
						
							PdfPCell p1	=	new PdfPCell(table);
						p1.setPadding(0);
						p1.setBorderWidth(1f);
						p1.setLeading(0f, 0f);
						htable.addCell(p1);
					}
					
					if(resultVO.getPatientDetailsTbl()!=null && resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
						resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
					}
					
					if( resultVO!=null){ 
						log.info("======================Direct Test===================");
						if(index==1){
							String deptname=resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
							float[] wg        =        {1f};
							PdfPTable gg                 =         new PdfPTable(wg);
							gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							gg.setWidthPercentage(100);
							PdfPCell sg = new PdfPCell(new Paragraph(deptname,FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.disableBorderSide(Rectangle.BOX);
							gg.addCell(sg);
							PdfPCell eor =        new PdfPCell(gg);
							eor.setPadding(0);
							eor.setBorderWidth(0f);
							htable.addCell(eor);                                                                              
							Phrase phrase = new Phrase();
							phrase.add(
							    new Chunk("Test Name",  new Font(FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)))
							);
							phrase.add(new Chunk(" (Method)", new Font(FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK))));
							PdfPCell k1t   = new PdfPCell(new Paragraph(phrase));
							PdfPCell k2t = new PdfPCell( new Paragraph("Results",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							PdfPCell k4t = new PdfPCell( new Paragraph("Ref.Range",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));	
							PdfPCell k3t = new PdfPCell( new Paragraph("Units",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							
							k1t.disableBorderSide(Rectangle.BOX);
							k2t.disableBorderSide(Rectangle.BOX);
							k4t.disableBorderSide(Rectangle.BOX);
							k3t.disableBorderSide(Rectangle.BOX);
							
							table1.addCell(k1t);
							table1.addCell(k2t);
							table1.addCell(k4t);
							table1.addCell(k3t);
						}
						if(resultType.equalsIgnoreCase("Value")){
							Session session2	=	HibernateUtil.getSessionFactory().openSession();
							try{
								//session2.beginTransaction();
								diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
								//session2.getTransaction().commit();
							}catch(Exception e){
								util.printStackTraceMessage(e);
								log.error(e);
							}finally{
								if(session2.isOpen()){
									session2.clear();
									session2.close();
								}
							}
							log.info("-------values --------------");
							
							if(diag!=null && diag.size()>0 ){
								float[] widthsDR={0.55f,0.12f,0.28f,0.15f};
								PdfPTable table12 = new PdfPTable(widthsDR);
								table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table12.setWidthPercentage(100);
								
								String testDesc = resultVO.getMasterTestTbl().getTestDesc();
								if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
									testDesc = "*"+testDesc;
								}
								PdfPCell h1  = null;
								String methodName	=	"";
								if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
									methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
									Phrase phrase = new Phrase();
									phrase.add(
									    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
									);
									phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
									 h1 =	new PdfPCell(new Paragraph(phrase));
								}else{
									 h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								}
								h1.disableBorderSide(Rectangle.BOX);
								
								String resultUom 	=	"";
								if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
									resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
								}
								PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								h3.disableBorderSide(Rectangle.BOX);
								Iterator itd = diag.iterator();
								float[] widthsInner3={1f};
								PdfPTable table3 = new PdfPTable(widthsInner3);
								table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table3.setWidthPercentage(100);
								if(grpId.equalsIgnoreCase("PA0023") && testDesc.equalsIgnoreCase("No of cells counted")){
								if(resultVO.getManualResult()!=null && !resultVO.getManualResult().equalsIgnoreCase("")){
								    man=Double.valueOf(resultVO.getManualResult());
								}
								else{
								    man=1.0;
								}
								 testtemp=testDesc;
								 temp=man;
								}
								PdfPCell h2=null;
								while(itd.hasNext()){
									ParametersValueTbl paramObj = (ParametersValueTbl) itd.next();
									if(resultVO.getCritical()!=null && !resultVO.getCritical().equals("")){
										if(resultVO.getCritical()==0){
											h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
										}else{
											h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											blogBolt=true;
										}
									}
									if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
										String val1	="",val2="";
								
										if(paramObj.getValue1()!=null){
											if(testtemp.equalsIgnoreCase("No of cells counted") && temp<100 && !testDesc.equalsIgnoreCase("PLATELET COUNT")){
												val1="";
											}
											else{
											val1	=	paramObj.getValue1().toString();
											}
										}
								
										if(paramObj.getValue2()!=null){
											if(testtemp.equalsIgnoreCase("No of cells counted") && temp<100 && !testDesc.equalsIgnoreCase("PLATELET COUNT")){
												val2="";
											}
											else{
											val2	=	paramObj.getValue2().toString();
										}
										}
										String prefix="",sufix="";
											
										if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
											if(materialId.equals("BC0012") || materialId.equals("BC0311")){
												prefix=paramObj.getPrefixDesc();
											}else{
												prefix=paramObj.getPrefixDesc()+": ";
											}
										}
										if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("NULL") && !paramObj.getSuffix().equals("")){
											if(materialId.equals("BC0012") || materialId.equals("BC0311")){
												sufix=paramObj.getSuffix();
											}else{
												sufix=": "+paramObj.getSuffix();
											}
										}
										Paragraph i2 = null;
										if(!val1.equals("") && !val2.equals("")){
											i2 = new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
										}else{
											i2=	new Paragraph(prefix+val1+" "+val2+sufix,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));

										}
										table3.addCell(i2);
									}
								} 
								table1.addCell(h1);
								if(h2!=null){table1.addCell(h2);}else{table1.addCell(" ");}
								
								table1.addCell(table3);
								table1.addCell(h3);
								diag.clear();	
							}else{
								table1.addCell("");
								table1.addCell("");
								table1.addCell("");
								table1.addCell("");
							}
						}else if(resultType.equalsIgnoreCase("Fixed")){
							log.info("------- Fixed--------------");
							float[] widthsDR={0.7f,0.15f,0.30f,0.30f};
							PdfPTable table13 = new PdfPTable(widthsDR);
							table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table13.setWidthPercentage(100);
							float[] widthsDRgg={1f};
							PdfPTable table4g = new PdfPTable(widthsDRgg);
							table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4g.setWidthPercentage(100);
							String testDesc = resultVO.getMasterTestTbl().getTestDesc();
							if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
								testDesc = "*"+testDesc;
							}
							String methodName	=	"";
							PdfPCell h1  = null;
							if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
								methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
								Phrase phrase = new Phrase();
								phrase.add(
								    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
								);
								phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
								 h1 =	new PdfPCell(new Paragraph(phrase));
							}else{
							 h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							}
							h1.disableBorderSide(Rectangle.BOX);
							table1.addCell(h1);
							
							PdfPCell h2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							h1.disableBorderSide(Rectangle.BOX);
							table1.addCell(h2);
							table1.addCell("---");
							table1.addCell("---");
							
						}else{
							log.info("----------tenp-----------");
							float[] widthsDR={0.7f,0.45f,0.15f,0.15f};
							PdfPTable table4 = new PdfPTable(widthsDR);
							table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4.setWidthPercentage(100);
							float[] widthsDRgg={1f};
							PdfPTable table4g = new PdfPTable(widthsDRgg);
							table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4g.setWidthPercentage(100);
							String testDesc = resultVO.getMasterTestTbl().getTestDesc();
							if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
								testDesc = "*"+testDesc;
							}
							PdfPCell n1  = null;
							String methodName	=	"";
							if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
								methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
								Phrase phrase = new Phrase();
								phrase.add(
								    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
								);
								phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
								 n1 =	new PdfPCell(new Paragraph(phrase));
							}else{
							     n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							}
							n1.disableBorderSide(Rectangle.BOX);
							table1.addCell(n1);
							
							PdfPCell n2 = null;
							if(resultVO.getManualResult()!=null){
								n2 =	new PdfPCell( new Paragraph(resultVO.getManualResult().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;", "<").replace("&gt;", ">"),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								
							}else{
								n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							}
							
							if(n2!=null){
								  n2.disableBorderSide(Rectangle.BOX);
							}
							table1.addCell(n2);
							table1.addCell(" ");
							table1.addCell(" ");
							
						}
					
						index++;	
					}
		        }
					 
		        PdfPCell p12H	=	new PdfPCell(table1Head);
		        p12H.disableBorderSide(Rectangle.LEFT);
		        p12H.disableBorderSide(Rectangle.RIGHT);
		        p12H.setBorderWidth(0f);
				htable.addCell(p12H);
		        PdfPCell p12	=	new PdfPCell(table1);
				p12.setPadding(4);
				p12.setBorderWidth(0f);
				htable.addCell(p12);
				htable.setHeaderRows(1);
				
				float[] width={0.3f,0.8f,0.3f};
				PdfPTable table4 = new PdfPTable(width);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				PdfPCell tt =  new PdfPCell(new Paragraph(""));
				tt.setColspan(3);
				tt.disableBorderSide(Rectangle.TOP);
				tt.disableBorderSide(Rectangle.LEFT);
				tt.disableBorderSide(Rectangle.RIGHT);
				tt.disableBorderSide(Rectangle.BOTTOM);
				table4.addCell(tt);
				if(machineName!=null && !machineName.equals("")){
					PdfPCell j1g =  new PdfPCell(new Paragraph("This Test is Performed on "+machineName,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
					j1g.setColspan(3);
					j1g.setBorder(PdfPCell.NO_BORDER);
					table4.addCell(j1g);
				}
				if(finalRemarks!=null && !finalRemarks.equals("")){
					PdfPCell j2 = new PdfPCell(new Paragraph(""+finalRemarks,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					j2.setColspan(3);
					j2.setBorder(PdfPCell.NO_BORDER);
					table4.addCell(j2);
				}
				
				 PdfPCell p12L =	new PdfPCell(table4);
				 p12L.disableBorderSide(Rectangle.LEFT);
				 p12L.disableBorderSide(Rectangle.RIGHT);
				 p12L.disableBorderSide(Rectangle.BOTTOM);
				 p12L.disableBorderSide(Rectangle.TOP);
				 p12L.setLeading(0f, 0f);
				 htable.addCell(p12L);
				 
				 if(materialTestId!=null || groupID!=null){
					 LabCommentsTbl comments=ldao.comments(materialTestId,grpId);	
					 if(comments!=null && !comments.equals("")){
					  if(comments.getComments()!=null && !comments.getComments().equals("")){
						float[] z1	=	{1f};
						PdfPTable yy1 		= 	new PdfPTable(z1);
						yy1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						yy1.setWidthPercentage(100);
						
						String comments1=comments.getComments();
						PdfPCell ttz = new PdfPCell(new Paragraph(""+comments1,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						ttz.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						ttz.disableBorderSide(Rectangle.BOX);
						yy1.addCell(ttz);
						
						PdfPCell xyz =	new PdfPCell(yy1);
						xyz.setPadding(0);
						xyz.setBorderWidth(0f);
						htable.addCell(xyz);
				    } 
					 }
				}												
				 	float[] wg	=	{1f};
					PdfPTable gg 		= 	new PdfPTable(wg);
					gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					gg.setWidthPercentage(100);
					PdfPCell sg = new PdfPCell(new Paragraph("-----------: End of Report :------------",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					sg.disableBorderSide(Rectangle.BOX);
					gg.addCell(sg);
					PdfPCell eor =	new PdfPCell(gg);
					eor.setPadding(0);
					eor.setBorderWidth(0f);
					htable.addCell(eor);
				
				float[] widthsDR1={0.5f,0.5f};
				PdfPTable table41 = new PdfPTable(widthsDR1);
				table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table41.setWidthPercentage(100);
				if(secLvlAuthSig != null && secLvlAuthSig.length>0){
					log.info("===================secLvlAuthSig============");
					Image qrimg	    					=	Image.getInstance(secLvlAuthSig);
					qrimg.scaleToFit(80, 70);
					qrimg.setAlignment(Image.ALIGN_LEFT);
					PdfPCell n11HHImg = new PdfPCell();
					n11HHImg.setBorder(PdfPCell.NO_BORDER);
			    	n11HHImg.setFixedHeight(70f);
			    	n11HHImg.addElement(qrimg);
			    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n11HHImg);
				}else{
					table41.addCell("");
				}
				if(hodSignature != null && hodSignature.length>0){
					log.info("======================Into Sign============"+hodSignature);
					Image qrimg	    					=	Image.getInstance(hodSignature);
					qrimg.scaleToFit(80, 70);
					qrimg.setAlignment(Image.ALIGN_RIGHT);
					PdfPCell n11HHImg = new PdfPCell();
					n11HHImg.setBorder(PdfPCell.NO_BORDER);
			    	n11HHImg.setFixedHeight(70f);
			    	n11HHImg.addElement(qrimg);
			    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n11HHImg);
				}else{
					table41.addCell("");
				}
				if(hodName!=null && !hodName.equals("")){
				PdfPCell n1GN1 = new PdfPCell(new Paragraph(secLvlAuthDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				n1GN1.setBorder(PdfPCell.NO_BORDER);
				n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n1GN1);
				PdfPCell n21g = new PdfPCell(new Paragraph("Dated : "+authorizedDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				n21g.setBorder(PdfPCell.NO_BORDER);
				n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n21g);
				
				PdfPCell n1GN = new PdfPCell(new Paragraph(secLvlAuthBy,FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
				n1GN.setBorder(PdfPCell.NO_BORDER);
				n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n1GN);

				PdfPCell n1GN11 = new PdfPCell(new Paragraph(authorizedBy,FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
				n1GN11.setBorder(PdfPCell.NO_BORDER);
				n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n1GN11);
				
				PdfPCell niQN = new PdfPCell(new Paragraph(secLvlAuthQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				niQN.setBorder(PdfPCell.NO_BORDER);
				niQN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(niQN);

				PdfPCell n1QN1 = new PdfPCell(new Paragraph(authQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				n1QN1.setBorder(PdfPCell.NO_BORDER);
				n1QN1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n1QN1);
				
				PdfPCell n111gn = new PdfPCell(new Paragraph(secLvlAuthDesig,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				n111gn.setBorder(PdfPCell.NO_BORDER);
				n111gn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n111gn);
				PdfPCell n111gn1 = new PdfPCell(new Paragraph(authDesig,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				n111gn1.setBorder(PdfPCell.NO_BORDER);
				n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n111gn1);
				PdfPCell slrgn = new PdfPCell(new Paragraph(secAuthRegNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				slrgn.setBorder(PdfPCell.NO_BORDER);
				slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(slrgn);
				PdfPCell slrgn1 = new PdfPCell(new Paragraph(regNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				slrgn1.setBorder(PdfPCell.NO_BORDER);
				slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(slrgn1);
				}else{
					table41.addCell("");
				}
				PdfPCell NOTE1 = new PdfPCell(new Paragraph("Note: Please correlate  Clinically .Kindly discuss if necessary",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				NOTE1.setColspan(2);
				NOTE1.setBorder(PdfPCell.NO_BORDER);
				NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE1);
				PdfPCell NOTE3 = new PdfPCell(new Paragraph("Typed By:"+userIdForUser+"  "+reportedDate+"  ",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				NOTE3.setColspan(2);
				NOTE3.setBorder(PdfPCell.NO_BORDER);
				NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE3);
				PdfPCell NOTE2 = new PdfPCell(new Paragraph("This report relates to the specimen/material submitted to the laboratory",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				NOTE2.setColspan(2);
				NOTE2.setBorder(PdfPCell.NO_BORDER);
				NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE2);
				PdfPCell NOTE4 = new PdfPCell(new Paragraph("Test/s marked with * is/are not in the NABL scope of accreditation",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				NOTE4.setColspan(2);
				NOTE4.setBorder(PdfPCell.NO_BORDER);
				NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE4);
				if(blogBolt){
                PdfPCell NOTE5 = new PdfPCell(new Paragraph("Bold Results Denote Critical Values",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
                NOTE5.setColspan(2);
                NOTE5.setBorder(PdfPCell.NO_BORDER);
                NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
                table41.addCell(NOTE5);
                blogBolt=false;
                }
				if(issuedTo!=null && !issuedTo.equals("")){
					PdfPCell NOTE5 = new PdfPCell(new Paragraph(""+issuedTo,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					NOTE5.setColspan(2);
					NOTE5.setBorder(PdfPCell.NO_BORDER);
					NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE5);
					
				if(emerDateTime!=null && !emerDateTime.equals("")){	
					PdfPCell NOTE6 = new PdfPCell(new Paragraph("Interim Report Date & Time:"+emerDateTime,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
					NOTE6.setColspan(2);
					NOTE6.setBorder(PdfPCell.NO_BORDER);
					NOTE6.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					table41.addCell(NOTE6);
					}	
				}
				
				 PdfPCell p12LH =	new PdfPCell(table41);
				 p12LH.disableBorderSide(Rectangle.LEFT);
				 p12LH.disableBorderSide(Rectangle.RIGHT);
				 p12LH.disableBorderSide(Rectangle.BOTTOM);
				 p12LH.disableBorderSide(Rectangle.TOP);
				 p12LH.setLeading(0f, 0f);
				 htable.addCell(p12LH);
				 
				 if(!ammendum.equals("")){
						float[] wg1	=	{1f};
						PdfPTable gg1 		= 	new PdfPTable(wg1);
						gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						gg1.setWidthPercentage(100);
						PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
						sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						sgh.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sgh);
						
						PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						sg1.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sg1);
						
						if(ammendBySig != null && ammendBySig.length>0){
							log.info("===================AmmendumSig============");
							Image qrimg	    					=	Image.getInstance(ammendBySig);
							qrimg.scaleToFit(80, 70);
							qrimg.setAlignment(Image.ALIGN_RIGHT);
							PdfPCell n11HHImg = new PdfPCell();
							n11HHImg.setBorder(PdfPCell.NO_BORDER);
					    	n11HHImg.setFixedHeight(70f);
					    	n11HHImg.addElement(qrimg);
					    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					    	gg1.addCell(n11HHImg);
						}else{
							gg1.addCell("");
						}
						PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						n21.setBorder(PdfPCell.NO_BORDER);
						n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n21);
						PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						n1G.setBorder(PdfPCell.NO_BORDER);
						n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1G);
						PdfPCell n1Qfn = new PdfPCell(new Paragraph(ammendByQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
						n1Qfn.setBorder(PdfPCell.NO_BORDER);
						n1Qfn.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1Qfn);
						PdfPCell n111g = new PdfPCell(new Paragraph(ammendByDesig,FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
						n111g.setBorder(PdfPCell.NO_BORDER);
						n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n111g);
						PdfPCell slrg = new PdfPCell(new Paragraph(ammendByRegNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						slrg.setBorder(PdfPCell.NO_BORDER);
						slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(slrg);
						
						PdfPCell eor1 =	new PdfPCell(gg1);
						eor1.setPadding(0);
						eor1.setBorderWidth(0f);
						htable.addCell(eor1);
				    } 
				 
				 list.clear();
			}
						
			document.add(htable);
					
		}
		document.close();
		PdfReader reader = new PdfReader(str);
		String	str1 	 					=	  request.getRealPath("/")+"/Prints/labPrint"+patientId+""+serRenId+"CHL"+".pdf";
		FileOutputStream outputStream2= new FileOutputStream(str1);
		PdfStamper stamper	=	new PdfStamper(reader,outputStream2);
		PdfContentByte under = null;
		int totalPages = reader.getNumberOfPages();
		log.info("$$$$$$$$$$$$$$$$$$$$$$$$$$$$---totalPages------"+totalPages); 
		for (int page = 1; page <= totalPages; page++) {
			under = stamper.getUnderContent(page);
			String pageXofY = String.format("Page %d of %d", page,totalPages);
			Phrase explanation3 = new Phrase(pageXofY, new Font(Font.TIMES_ROMAN,10, Font.BOLD, Color.BLACK));
			ColumnText.showTextAligned(under, com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500, 55, 0);
		}
		ouputstream1.flush();
		outputStream2.flush();
		reader.close();
		stamper.close(); 
		ouputstream1.close();
		outputStream2.close();
		response.setContentType("APPLICATION/pdf");
		log.info("++++++++++patId+++++++");
		request.setAttribute("printFormId","labPrint"+patientId+""+serRenId+"CHL");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
	}
	public ArrayList getDirectServiceList11(List<Integer> listSer) {
		ArrayList<LabResultMcTbl>	list		=	null;
		log.info("-----:  getDirectServiceList11 Method :-----");
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			synchronized(this){
			if(listSer!=null && listSer.size()>0 ){
				StringBuffer queryBuf  		= 	new StringBuffer("from LabResultMcTbl e where e.episodeServiceRenderedTbl.serviceRenderedId in (:groupIds)");
				list = (ArrayList<LabResultMcTbl>)session.createQuery(queryBuf.toString()).setParameterList("groupIds", listSer).list();
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
	}
	public void directTestPrint22(List<Integer> listObj ,String patientId,String episodeId,String orderId,String barcodeId,String serRenId,String issuedTo,String materialId,HttpServletRequest request ,HttpServletResponse response) {
		log.info("-----------------getLabPrint--------------------");
		try{
		ArrayList<LabResultMcTbl> list 		=	null;
		SimpleDateFormat sdfH	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 15, 150, 20);
		document.setMarginMirroring(true);
		document.setMarginMirroringTopBottom(true);
		String str 				=	 request.getRealPath("/");
		str 					=	 str+"/Prints/labPrint"+patientId+""+serRenId+".pdf";
		FileOutputStream outputStream1=new FileOutputStream(str);
		PdfWriter.getInstance(document,outputStream1);
		document.open();
		Long	printCount		=	1l;
		Boolean blogBolt 		=	false;
		int value = Collections.frequency(listObj, 0);
		if(listObj!=null && listObj.size()>0){
			list			=	getDirectServiceList11(listObj);
			float[] hwidths={1f};
	        PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
			if(list!=null && list.size()>0){
				
				int index	=	1;
				String groupID				=	"";
				String authorizedBy			=	"";
				String secLvlAuthBy			=	"";
				String checkedBy			=	"";
				String authorizedDate		=	"";
				String hodName				=	"";
				String machineName			=	"";
				byte[] hodSignature			=	null;
				byte[] secLvlAuthSig		=	null;
			
				String authQfn		=	"";
				String authDesig	=	"";
				String secLvlAuthDesig = "";
				String secLvlAuthQfn		=	"";
				String regNum      = "";
				String secAuthRegNum = "";
				String secLvlAuthDate  = "";
				String ammendum  = "";
				String ammendumBy = "";
				String ammendByDesig = "";
				String ammendByQfn		=	"";
				String ammendByRegNum = "";
				byte[] ammendBySig		=	null;
				String ammendDate = "";
				String resultType	=	"";
		        PdfPTable table1 = null;
		        String userIdForUser	=	"";
		    	String reportedDate 	= 	"";
				if(materialId.equals("BC0012") || materialId.equals("BC0311")){
					 float[]  widthgs={0.35f,0.15f,0.40f,0.10f};
					 table1 = new PdfPTable(widthgs);
				}else{
					float[] widthgs={0.45f,0.30f,0.15f,0.10f};
					table1 = new PdfPTable(widthgs);
				}
		        table1.getDefaultCell().setBorder(Rectangle.NO_BORDER);
				table1.setWidthPercentage(100);
				
				float[] widthHead={0.55f,0.3f,0.15f,0.25f,0.15f};
				PdfPTable table1Head = new PdfPTable(widthHead);
				table1Head.getDefaultCell().setBorder(Rectangle.NO_BORDER);
				table1Head.setWidthPercentage(100);
				
				int i=0;
				String testtemp="";
				Double temp=0.0;
				Double man=0.0;
				String materialTestId  =  "";
				String grpId           =  "";
		        for (LabResultMcTbl resultVO	:list) {
		        	if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
						resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
					}
		        	 if(!resultType.equals("Editor")){	
		        	String matTestId = resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
		        	if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId()!=null){
			        	if(resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId()!=null){
			        	grpId     =resultVO.getMsMatServiceHeaderSpTblByMatTestGroupSpId().getMaterialServiceSpId();
			        	}
		        	}
					log.info("=========================sampleID======================="+resultVO.getResultId());
					log.info("=========================result======================="+resultVO.getManualResult());
					ArrayList<ParametersValueTbl> diag	= null;
					materialTestId  =  matTestId;
					String pId			=	"";
					String eId			=	"";
					String uniqueID      =   "";
					String pTitle		=	"";
					String dTitle		=	"";
					String fName		=	"";
					String lName		=	"";
					String patName		=	"";
					String age			=	"";
					String genderDesc	=	"";
					String genderSingleL=	"";
					String specimanType	=	"";
					String specimanTypeFianl =	"";
					String consDr		=	"";
					String location		=	"";
					String bedName		=	"";
					
					String collectedDate=	"";
					String receivedDate =	"";
					Integer	servicRenId	=	null;
					String category = "";
					String sampleType ="";
					
					if(index==1){
						if(resultVO.getPatientDetailsTbl()!=null){
							pId=resultVO.getPatientDetailsTbl().getPatientId();
							if(resultVO.getPatientDetailsTbl().getMasterTitleTbl()!=null && resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								pTitle	=	resultVO.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(resultVO.getPatientDetailsTbl().getFirstName()!=null){
								fName	=	resultVO.getPatientDetailsTbl().getFirstName();
								fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
							}if( resultVO.getPatientDetailsTbl().getLastName()!=null){
								lName	=	 resultVO.getPatientDetailsTbl().getLastName();
							}
							patName	=	pTitle+" "+fName+" "+lName;
							if(resultVO.getPatientDetailsTbl().getDob()!=null){
								String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(resultVO.getPatientDetailsTbl().getDob()));
								if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
									String[] splited = agefull.split("Y");//Split the string by spaces
									if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
										age	=	splited[0]+"Y";
									}
								}else{
									age	=	agefull;
								}
							}
							if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
								genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
								if(genderDesc.equalsIgnoreCase("Male")){
									genderSingleL	=	"M";
								}else{
									genderSingleL	=	"F";
								}
							}
							
							
						}
						if(resultVO.getMachineName()!=null){
							machineName	=	resultVO.getMachineName();
						}
						if(resultVO.getGeneratedBy()!=null){
							checkedBy		=	resultVO.getGeneratedBy();	
						}
						String 	userName	=	"";
						if(checkedBy!=null && !checkedBy.equals("")){
					         String date1array[]=checkedBy.split("-");
					         userName=date1array[0];
					         if(userName!=null && !userName.equals("")){
					        	 UserProfilesTbl userEmpId=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userName", userName, 0, 0);
					        	 if(userEmpId!=null && !userEmpId.equals("")){
					        		 userIdForUser=userEmpId.getEmpDetailsTbl().getEmpCode();
					        	 }
					         }
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName().equals("") ){
							authorizedBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName().equals("")){
								authorizedBy	=	authorizedBy+" "+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName().equals("") && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthBy	=	"Dr. "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName().equals("")){
								secLvlAuthBy	=	secLvlAuthBy+" "+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getLastName();
							}
					    }
						
						if(resultVO.getAuthTime()!=null){
							authorizedDate	=	sdfH.format(resultVO.getAuthTime());
						}
						if(resultVO.getSecondAuthTime()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthDate	=	sdfH.format(resultVO.getSecondAuthTime());
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l && !resultVO.getSecondAuthBy().equals("") &&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature()!=null){
							secLvlAuthSig = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDigitalSignature();
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l && !resultVO.getSecondAuthBy().equals("") &&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthDesig = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getDesigation();
						}if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getQualification()!=null && !resultVO.getSecondAuthBy().equals("")){
							secLvlAuthQfn = resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getQualification();
						}
						 
						if(resultVO.getAmmendumResult()!=null&&!resultVO.getAmmendumResult().equals("")){
							ammendum = resultVO.getAmmendumResult();
						}
						if(resultVO.getAmmendumTime()!=null){
							ammendDate = sdfH.format(resultVO.getAmmendumTime());
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null && resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName().equals("") ){
							ammendumBy	=	"Dr. "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getFirstName();
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getMiddleName();
							}
							if(resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName()!=null && !resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName().equals("")){
								ammendumBy	=	ammendumBy+" "+resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getLastName();
							}
					    }
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation()!=null){
							ammendByDesig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDesigation();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getQualification()!=null){
							ammendByQfn = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getQualification();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum()!=null){
							ammendByRegNum = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserAmmendumBy()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature()!=null){
							ammendBySig = resultVO.getUserProfilesTblByUserAmmendumBy().getEmpDetailsTbl().getDigitalSignature();
						}
						
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum()!=null){
							regNum = "Regn.No."+resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserSecondAuthBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l && !resultVO.getSecondAuthBy().equals("") &&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum()!=null && !resultVO.getSecondAuthBy().equals("")){
							secAuthRegNum = "Regn.No."+resultVO.getUserProfilesTblByUserSecondAuthBy().getEmpDetailsTbl().getEmpRegNum().toString();
						}
						if(resultVO.getUserProfilesTblByUserGeneratedBy()!=null){
							if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl()!=null){
								
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getFirstName();
									checkedBy	=	Character.toUpperCase(checkedBy.charAt(0)) + checkedBy.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName()!=null){
									checkedBy	=	checkedBy+" "+ resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									checkedBy	=	resultVO.getUserProfilesTblByUserGeneratedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+checkedBy;
								}
							
							}
						}
						if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null && resultVO.getAuthorization()!=null && resultVO.getAuthorization()==1l){
							if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null){
								if(resultVO.getUserProfilesTblByUserAuthorizedBy()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl()!=null&&resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature()!=null){
									hodSignature	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDigitalSignature();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName()!=null){
									hodName		=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getFirstName();
									hodName		=	Character.toUpperCase(hodName.charAt(0)) + hodName.substring(1);
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName()!=null){
									hodName	=	hodName+" "+ resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getLastName();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl()!=null){
									hodName	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+hodName;
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation()!=null){
									authDesig	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getDesigation();
								}
								if(resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification()!=null){
									authQfn	=	resultVO.getUserProfilesTblByUserAuthorizedBy().getEmpDetailsTbl().getQualification();
								}
							}
						}
						
						if(resultVO.getLabSampleMcTbl()!=null&&resultVO.getLabSampleMcTbl().getLabUniqueVal()!=null){
							uniqueID	=	resultVO.getLabSampleMcTbl().getLabUniqueVal();
						}
						if(resultVO.getGeneratedTime()!=null){
							reportedDate=sdfH.format(resultVO.getGeneratedTime());
						}
						
						if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl()!=null){
							specimanType 	=	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterSpecimenSpTbl().getSpecimenSpDesc();
							if(!specimanTypeFianl.contains(specimanType)){
						    	if(specimanTypeFianl.equals("")){
						    		specimanTypeFianl = specimanType;
						    	}else{
						    		specimanTypeFianl = specimanTypeFianl+","+specimanType;
						    	}
						    }
						}
						if(resultVO.getEpisodeDetailsTbl()!=null){
							eId		=	resultVO.getEpisodeDetailsTbl().getEpisodeId();
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								consDr	=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if(resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
								dTitle		=	resultVO.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
								if(consDr!=null && !consDr.equals("")){
									consDr	=	dTitle+" "+consDr;
								}
							}
							
						}
						Integer serviceRenedId = 0;
						BookBedMultiLocationTbl bedMultiLoc = null; 	
						if(resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null && !resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId().equals("")){
							 serviceRenedId = resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId();
						}
						if(serviceRenedId!=null){
							bedMultiLoc 	=	(BookBedMultiLocationTbl) util.getObject("BookBedMultiLocationTbl", "episodeServiceRenderedTbl.serviceRenderedId",serviceRenedId.toString(),0,0);
						}
						if(bedMultiLoc!=null){
							if(bedMultiLoc.getMasterBedTbl()!=null && bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl()!=null && bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
								location	=	bedMultiLoc.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
								bedName		=	bedMultiLoc.getMasterBedTbl().getBedName();
							}
							category = util.getPatientPayerType(pId, eId);
						}else{
							if(!pId.equals("") && !eId.equals("")){
								BookBedTbl bed 	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", pId,"episodeDetailsTbl.episodeId",eId);
								if(bed!=null){
									if(bed.getMasterBedTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl()!=null && bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null){
										location	=	bed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
										bedName		=	bed.getMasterBedTbl().getBedName();
									}
								}
								category = util.getPatientPayerType(pId, eId);
							}
						}
						if(resultVO.getLabSampleMcTbl()!=null){
							collectedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getTimeOfCollection());
						}
						if(resultVO.getLabSampleMcTbl()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null && resultVO.getLabSampleMcTbl().getDateOfAck()!=null){
							receivedDate	=	sdfH.format(resultVO.getLabSampleMcTbl().getDateOfAck());
						}
						//sample type
						if(resultVO.getSampleType()!=null){
							sampleType = resultVO.getSampleType();
						}
						
						float[] widths={0.25f,0.45f,0.25f,0.3f};
				        PdfPTable table = new PdfPTable(widths);
				        table.getDefaultCell().setBorder(Rectangle.BOX);
				        table.setWidthPercentage(100);
				        
				        if(!uniqueID.equals("")){
					        PdfPCell f1 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f2 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f3 =new PdfPCell(new  Paragraph(" ",FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							PdfPCell f4 =new PdfPCell(new  Paragraph(""+uniqueID,FontFactory.getFont("Calibri",11,Font.NORMAL,Color.BLACK)));
							f1.disableBorderSide(Rectangle.BOX);
							f2.disableBorderSide(Rectangle.BOX);
							f3.disableBorderSide(Rectangle.BOX);
							f4.disableBorderSide(Rectangle.BOX);
							table.addCell(f1);
							table.addCell(f2);
							table.addCell(f3);
							table.addCell(f4);
				        }
				        //document.add(new Paragraph("\n"));
				        PdfPCell a1 =	new PdfPCell(new Paragraph("Patient Name" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a2 =	new PdfPCell(new  Paragraph(" "+patName,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a3 =	new PdfPCell(new  Paragraph("Age/Sex",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
				        PdfPCell a4 =	new PdfPCell(new  Paragraph(" "+age+" / "+genderSingleL,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell b1 = new PdfPCell(new Paragraph("Patient ID" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b2 =new PdfPCell(new  Paragraph(" "+pId,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b3 = new PdfPCell(new Paragraph("Visit ID" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell b4 =new PdfPCell(new  Paragraph(" "+eId,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						b1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						String epType	= "IP,ER,DC";	
						if(epType.contains(eId.substring(0, 2))) {
							PdfPCell c11 =new PdfPCell(new  Paragraph("Location",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c12 =new PdfPCell(new  Paragraph(" "+location,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c13 =new PdfPCell(new  Paragraph("Bed No",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							PdfPCell c14 =new PdfPCell(new  Paragraph(" "+bedName,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
							c11.disableBorderSide(Rectangle.BOX);
							c12.disableBorderSide(Rectangle.BOX);
							c13.disableBorderSide(Rectangle.BOX);
							c14.disableBorderSide(Rectangle.BOX);
							table.addCell(c11);
							table.addCell(c12);
							table.addCell(c13);
							table.addCell(c14);
						}
						
						PdfPCell d1 = new PdfPCell(new Paragraph("Ref.Doctor" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =new PdfPCell(new  Paragraph(" "+consDr,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =new PdfPCell(new  Paragraph("Category",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =new PdfPCell(new  Paragraph(" "+category,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						d1.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						d3.disableBorderSide(Rectangle.BOX);
						d4.disableBorderSide(Rectangle.BOX);
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						
						PdfPCell e1 =new PdfPCell(new  Paragraph("Sample Coll.On",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e2 =new PdfPCell(new  Paragraph(" "+collectedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e3 =new PdfPCell(new  Paragraph("Sample Received",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell e4 =new PdfPCell(new  Paragraph(" "+receivedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						e1.disableBorderSide(Rectangle.BOX);
						e2.disableBorderSide(Rectangle.BOX);
						e3.disableBorderSide(Rectangle.BOX);
						e4.disableBorderSide(Rectangle.BOX);
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						PdfPCell f1 = new PdfPCell(new Paragraph("Reported On" ,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f2 =new PdfPCell(new  Paragraph(""+authorizedDate,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f3 =new PdfPCell(new  Paragraph("SampleType",FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						PdfPCell f4 =new PdfPCell(new  Paragraph(" "+sampleType,FontFactory.getFont("TIMES_ROMAN",10,Font.NORMAL,Color.BLACK)));
						f1.disableBorderSide(Rectangle.BOX);
						f2.disableBorderSide(Rectangle.BOX);
						f3.disableBorderSide(Rectangle.BOX);
						f4.disableBorderSide(Rectangle.BOX);
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(f3);
						table.addCell(f4);
						
						PdfPCell p1	=	new PdfPCell(table);
						p1.setPadding(0);
						p1.setBorderWidth(1f);
						p1.setLeading(0f, 0f);
						htable.addCell(p1);
					}
					if(resultVO.getEpisodeServiceRenderedTbl()!=null){
						servicRenId	=	resultVO.getEpisodeServiceRenderedTbl().getServiceRenderedId();
					}
					
					if(resultVO.getPatientDetailsTbl()!=null && resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						genderDesc	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
						resultType	=	resultVO.getMasterTestParametersTbl().getResultType();
					}
					
					if(resultVO.getPrintCount()!=null && resultVO.getPrintCount()>0 && i==0){
						printCount	=	resultVO.getPrintCount()+1;
					}
					if(i==0){
						ldao.updatePrintCount(printCount, servicRenId,issuedTo);
					}
					
					if( resultVO!=null){ //Direct Test
						log.info("======================Direct Test===================");
						if(index==1){
							String deptname=resultVO.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
							float[] wg        =        {1f};
							PdfPTable gg                 =         new PdfPTable(wg);
							gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							gg.setWidthPercentage(100);
							PdfPCell sg = new PdfPCell(new Paragraph(deptname,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
							sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							sg.disableBorderSide(Rectangle.BOX);
							gg.addCell(sg);
							PdfPCell eor =        new PdfPCell(gg);
							eor.setPadding(0);
							eor.setBorderWidth(0f);
							htable.addCell(eor);                                                                              
							Phrase phrase = new Phrase();
							phrase.add(
							    new Chunk("Test Name",  new Font(FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)))
							);
							phrase.add(new Chunk(" (Method)", new Font(FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK))));
							PdfPCell k1t   = new PdfPCell(new Paragraph(phrase));
							//PdfPCell k1t = new PdfPCell(new Paragraph("Test Name",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							//PdfPCell k1tM = new PdfPCell( new Paragraph("Method",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							PdfPCell k2t = new PdfPCell( new Paragraph("Results",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							PdfPCell k4t = new PdfPCell( new Paragraph("Ref.Range",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));	
							//PdfPCell k4t = new PdfPCell( new Paragraph("Ref.Range",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							PdfPCell k3t = new PdfPCell( new Paragraph("Units",FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
							
							k1t.disableBorderSide(Rectangle.BOX);
							//k1tM.disableBorderSide(Rectangle.BOX);
							k2t.disableBorderSide(Rectangle.BOX);
							k4t.disableBorderSide(Rectangle.BOX);
							k3t.disableBorderSide(Rectangle.BOX);
							
							table1.addCell(k1t);
							//table1.addCell(k1tM);
							table1.addCell(k2t);
							table1.addCell(k4t);
							table1.addCell(k3t);
						}
						if(index==1){
							//document.add(new Paragraph("\n"));
						}
						if(resultType.equalsIgnoreCase("Value")){
							Session session2	=	HibernateUtil.getSessionFactory().openSession();
							try{
								//session2.beginTransaction();
								diag	=	ldao.getParameterValues(resultVO.getMasterTestParametersTbl().getTestParamId(),genderDesc,resultVO.getPatientDetailsTbl().getDob(),session2,resultVO.getEpisodeServiceRenderedTbl().getGeneratedDate());
								//session2.getTransaction().commit();
							}catch(Exception e){
								util.printStackTraceMessage(e);
								log.error(e);
							}finally{
								if(session2.isOpen()){
									session2.clear();
									session2.close();
								}
							}
							log.info("-------values --------------");
							if(diag!=null && diag.size()>0 ){
								float[] widthsDR={0.55f,0.12f,0.28f,0.15f};
								PdfPTable table12 = new PdfPTable(widthsDR);
								table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table12.setWidthPercentage(100);
								String testDesc = resultVO.getMasterTestTbl().getTestDesc();
								if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
									testDesc = "*"+testDesc;
								}
								/*PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								h1.disableBorderSide(Rectangle.BOX);*/
								 PdfPCell h1=null;
								String methodName	=	"";
								
							/*	if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
									methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
								}*/
								if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
									methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
									Phrase phrase = new Phrase();
									phrase.add(
									    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
									);
									phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
									 h1 =	new PdfPCell(new Paragraph(phrase));
								}else{
									 h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								}
								h1.disableBorderSide(Rectangle.BOX);
								    //PdfPCell h2=null;
									//h2 =	new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
									//h2.disableBorderSide(Rectangle.BOX);
								//}
								String resultUom 	=	"";
								if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
									resultUom	=	resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
								}
								PdfPCell h3 =	new PdfPCell(new Paragraph(resultUom,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								h3.disableBorderSide(Rectangle.BOX);
								Iterator itd = diag.iterator();
								float[] widthsInner3={1f};
								PdfPTable table3 = new PdfPTable(widthsInner3);
								table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table3.setWidthPercentage(100);
								if(grpId.equalsIgnoreCase("PA0023") && testDesc.equalsIgnoreCase("No of cells counted")){
								if(resultVO.getManualResult()!=null && !resultVO.getManualResult().equalsIgnoreCase("")){	
								       man=Double.valueOf(resultVO.getManualResult());										
								} else{
								    	man=1.0;
								}
								 testtemp=testDesc;
								 temp=man;
								}
								
								PdfPCell h2=null;
								while(itd.hasNext()){
									ParametersValueTbl paramObj = (ParametersValueTbl) itd.next();
									if(resultVO.getCritical()!=null && !resultVO.getCritical().equals("")){
										if(resultVO.getCritical()==0){
											h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
										}else{
											h2=new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.BOLD,Color.BLACK)));
											h2.disableBorderSide(Rectangle.BOX);
											blogBolt=true;
										}
									}
									if(paramObj.getPrefix()!=null && !paramObj.getPrefix().equals("critical")){
										String val1	="",val2="";
										/*if(paramObj.getValue1()!=null){
											val1	=	paramObj.getValue1().toString();
										}
										if(paramObj.getValue2()!=null){
											val2	=	paramObj.getValue2().toString();
										}*/
										if(paramObj.getValue1()!=null){
											if(testtemp.equalsIgnoreCase("No of cells counted") && temp<100 && !testDesc.equalsIgnoreCase("PLATELET COUNT")){
														val1="";
											}
											else{
													val1	=	paramObj.getValue1().toString();
											}
										}
												
										if(paramObj.getValue2()!=null){
										   if(testtemp.equalsIgnoreCase("No of cells counted") &&temp<100 && !testDesc.equalsIgnoreCase("PLATELET COUNT")){
											val2="";
										   }
										   else{
										val2	=	paramObj.getValue2().toString();
									       }
										}
										String prefix="",sufix="";
										
										if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){
											if(materialId.equals("BC0012") || materialId.equals("BC0311")){
												prefix=paramObj.getPrefixDesc();
											}else{
												prefix=paramObj.getPrefixDesc()+": ";
											}
										}
										if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("NULL") && !paramObj.getSuffix().equals("")){
											if(materialId.equals("BC0012") || materialId.equals("BC0311")){
												sufix=paramObj.getSuffix();
											}else{
												sufix=": "+paramObj.getSuffix();
											}
										}
										Paragraph i2 = null;
										if(!val1.equals("") && !val2.equals("")){
											i2 = new Paragraph(prefix+val1+" - "+val2+sufix,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
										}else{
											i2 = new Paragraph(prefix+val1+" "+val2+sufix,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
										}
										table3.addCell(i2);
									}
								} 
								table1.addCell(h1);
								//table1.addCell(meth1);
								if(h2!=null){table1.addCell(h2);}else{table1.addCell(" ");}
								table1.addCell(table3);
								table1.addCell(h3);
								
								/*if(methodName!=null && !methodName.equalsIgnoreCase("")){	
									PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
									meth1.setPaddingTop(0f);
									meth1.disableBorderSide(Rectangle.BOX);
									table1.addCell(meth1);
									table1.addCell(" ");
									table1.addCell(" ");
									table1.addCell(" ");
									}	*/											
								
								diag.clear();	
							}else{
								table1.addCell("");
								//	table1.addCell("");
								table1.addCell("");
								table1.addCell("");
								table1.addCell("");
							}
						}else if(resultType.equalsIgnoreCase("Fixed")){
							log.info("------- Fixed--------------");
							float[] widthsDR={0.7f,0.15f,0.30f,0.30f};
							PdfPTable table13 = new PdfPTable(widthsDR);
							table13.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table13.setWidthPercentage(100);
							float[] widthsDRgg={1f};
							PdfPTable table4g = new PdfPTable(widthsDRgg);
							table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4g.setWidthPercentage(100);
							String testDesc = resultVO.getMasterTestTbl().getTestDesc();
							if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
								testDesc = "*"+testDesc;
							}
							/*PdfPCell h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							h1.disableBorderSide(Rectangle.BOX);*/
							//Paragraph h1 = new Paragraph(resultVO.getMasterTestTbl().getTestDesc(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
							//table1.addCell(h1);
							String methodName	=	"";
							PdfPCell h1  = null;
							if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
								methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
								Phrase phrase = new Phrase();
								phrase.add(
								    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
								);
								phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
								 h1 =	new PdfPCell(new Paragraph(phrase));
							}else{
							 h1 =	new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							}
							h1.disableBorderSide(Rectangle.BOX);
							table1.addCell(h1);	
							
							/*if(resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
								methodName		=	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
							}*/
							//Paragraph meth1 = new Paragraph(methodName,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK));
							//table1.addCell(meth1);
							PdfPCell h2 = new PdfPCell(new Paragraph(resultVO.getManualResult(),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							h1.disableBorderSide(Rectangle.BOX);
							table1.addCell(h2);
							table1.addCell("---");
							table1.addCell("---");
							
							/*if(methodName!=null && !methodName.equalsIgnoreCase("")){	
								PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(" ");
								table1.addCell(" ");
								table1.addCell(" ");
								}*/
						}else{
							log.info("----------tenp-----------");
							float[] widthsDR={0.7f,0.45f,0.15f,0.15f};
							PdfPTable table4 = new PdfPTable(widthsDR);
							table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4.setWidthPercentage(100);
							float[] widthsDRgg={1f};
							PdfPTable table4g = new PdfPTable(widthsDRgg);
							table4g.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table4g.setWidthPercentage(100);
							String testDesc = resultVO.getMasterTestTbl().getTestDesc();
							if(resultVO.getMasterTestParametersTbl().getNablValue()==0){
								testDesc = "*"+testDesc;
							}
							/*PdfPCell n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							n1.disableBorderSide(Rectangle.BOX);
							table1.addCell(n1);*/
							PdfPCell n1 = null;
							String methodName	=	"";
							/*if(resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){
								methodName		=	resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
							}*/
							//Paragraph meth1 = new Paragraph(methodName,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK));
							//table1.addCell(meth1);
							if(resultVO.getMasterTestTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl()!=null && resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc()!=null){	
								methodName		=	resultVO.getMasterTestTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
								
								Phrase phrase = new Phrase();
								phrase.add(
								    new Chunk(testDesc,  new Font(FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)))
								);
								phrase.add(new Chunk(" ("+methodName+")", new Font(FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK))));
								 n1 =	new PdfPCell(new Paragraph(phrase));
								}else{
								     n1 = new PdfPCell(new Paragraph(testDesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								}
								n1.disableBorderSide(Rectangle.BOX);
								table1.addCell(n1);
							PdfPCell n2 = null;
							if(resultVO.getManualResult()!=null){
								n2 =	new PdfPCell( new Paragraph(resultVO.getManualResult().replace("&nbsp;","").replaceAll("<br>","\n").replace("&lt;", "<").replace("&gt;", ">"),FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
								
							}else{
								n2 = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
							}
							//n2.setColspan(3);
							if(n2!=null){
								  n2.disableBorderSide(Rectangle.BOX);
							}
							table1.addCell(n2);
							table1.addCell(" ");
							table1.addCell(" ");
						/*	if(methodName!=null && !methodName.equalsIgnoreCase("")){
								PdfPCell meth1 =	new PdfPCell(new Paragraph("Method    "+methodName,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
								meth1.setPaddingTop(0f);
								meth1.disableBorderSide(Rectangle.BOX);
								table1.addCell(meth1);
								table1.addCell(" ");
								table1.addCell(" ");
								table1.addCell(" ");
								}*/
						}
					//}
						index++;	
					}
		        	 }
		        }
		        if(value>=1){
					 //For
		   /*     PdfPCell p12H	=	new PdfPCell(table1Head);
		        p12H.disableBorderSide(Rectangle.LEFT);
		        p12H.disableBorderSide(Rectangle.RIGHT);
		        p12H.setBorderWidth(0f);
				htable.addCell(p12H);*/
		        PdfPCell p12	=	new PdfPCell(table1);
				p12.setPadding(4);
				p12.setBorderWidth(0f);
				htable.addCell(p12);
				htable.setHeaderRows(1);
				
				//document.add(new Paragraph("________________________________________________________________________________"));
				float[] width={0.3f,0.8f,0.3f};
				PdfPTable table4 = new PdfPTable(width);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				PdfPCell tt =  new PdfPCell(new Paragraph(""));
				tt.setColspan(3);
				tt.disableBorderSide(Rectangle.TOP);
				tt.disableBorderSide(Rectangle.LEFT);
				tt.disableBorderSide(Rectangle.RIGHT);
				tt.disableBorderSide(Rectangle.BOTTOM);
				table4.addCell(tt);
				if(machineName!=null && !machineName.equals("")){
					PdfPCell j1g =  new PdfPCell(new Paragraph("This Test is Performed on "+machineName,FontFactory.getFont("Calibri",9,Font.BOLD,Color.BLACK)));
					j1g.setColspan(3);
					j1g.setBorder(PdfPCell.NO_BORDER);
					table4.addCell(j1g);
				}
			
				 PdfPCell p12L =	new PdfPCell(table4);
				 p12L.disableBorderSide(Rectangle.LEFT);
				 p12L.disableBorderSide(Rectangle.RIGHT);
				 p12L.disableBorderSide(Rectangle.BOTTOM);
				 p12L.disableBorderSide(Rectangle.TOP);
				 p12L.setLeading(0f, 0f);
				 htable.addCell(p12L);
				
				if(materialTestId!=null || groupID!=null){
					 LabCommentsTbl comments=ldao.comments(materialTestId,grpId);	
					 if(comments!=null){
					  if(!comments.getComments().equals("")){
						float[] z1	=	{1f};
						PdfPTable yy1 		= 	new PdfPTable(z1);
						yy1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						yy1.setWidthPercentage(100);
						
						String comments1=comments.getComments();
						PdfPCell ttz = new PdfPCell(new Paragraph(""+comments1,FontFactory.getFont("Calibri",8,Font.BOLD,Color.BLACK)));
						ttz.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						ttz.disableBorderSide(Rectangle.BOX);
						yy1.addCell(ttz);
						
						PdfPCell xyz =	new PdfPCell(yy1);
						xyz.setPadding(0);
						xyz.setBorderWidth(0f);
						htable.addCell(xyz);
				    } 
					 }
				}
				
					float[] wg	=	{1f};
					PdfPTable gg 		= 	new PdfPTable(wg);
					gg.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					gg.setWidthPercentage(100);
					PdfPCell sg = new PdfPCell(new Paragraph("-----------: End of Report :------------",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					sg.disableBorderSide(Rectangle.BOX);
					gg.addCell(sg);
					PdfPCell eor =	new PdfPCell(gg);
					eor.setPadding(0);
					eor.setBorderWidth(0f);
					htable.addCell(eor);
				
				float[] widthsDR1={0.5f,0.5f};
				PdfPTable table41 = new PdfPTable(widthsDR1);
				table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table41.setWidthPercentage(100);
				if(secLvlAuthSig != null && secLvlAuthSig.length>0){
					log.info("===================secLvlAuthSig============");
					Image qrimg	    					=	Image.getInstance(secLvlAuthSig);
					qrimg.scaleToFit(80, 70);
					qrimg.setAlignment(Image.ALIGN_LEFT);
					PdfPCell n11HHImg = new PdfPCell();
					n11HHImg.setBorder(PdfPCell.NO_BORDER);
			    	n11HHImg.setFixedHeight(70f);
			    	n11HHImg.addElement(qrimg);
			    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n11HHImg);
				}else{
					table41.addCell("");
				}
				if(hodSignature != null && hodSignature.length>0){
					log.info("======================Into Sign============"+hodSignature);
					Image qrimg	    					=	Image.getInstance(hodSignature);
					qrimg.scaleToFit(80, 70);
					qrimg.setAlignment(Image.ALIGN_RIGHT);
					PdfPCell n11HHImg = new PdfPCell();
			    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
			    	n11HHImg.setFixedHeight(70f);
			    	n11HHImg.addElement(qrimg);
			    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table41.addCell(n11HHImg);
				}else{
					table41.addCell("");
				}
				if(hodName!=null && !hodName.equals("")){
				PdfPCell n1GN1 = new PdfPCell(new Paragraph(secLvlAuthDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				n1GN1.setBorder(PdfPCell.NO_BORDER);
				n1GN1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n1GN1);
				PdfPCell n21g = new PdfPCell(new Paragraph("Dated : "+authorizedDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				n21g.setBorder(PdfPCell.NO_BORDER);
				n21g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n21g);
				PdfPCell n1GN = new PdfPCell(new Paragraph(secLvlAuthBy,FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
				n1GN.setBorder(PdfPCell.NO_BORDER);
				n1GN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n1GN);
				PdfPCell n1GN11 = new PdfPCell(new Paragraph(authorizedBy,FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
				n1GN11.setBorder(PdfPCell.NO_BORDER);
				n1GN11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n1GN11);
				
				PdfPCell niQN = new PdfPCell(new Paragraph(secLvlAuthQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				niQN.setBorder(PdfPCell.NO_BORDER);
				niQN.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(niQN);

				PdfPCell n1QN1 = new PdfPCell(new Paragraph(authQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				n1QN1.setBorder(PdfPCell.NO_BORDER);
				n1QN1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n1QN1);
				
				PdfPCell n111gn = new PdfPCell(new Paragraph(secLvlAuthDesig,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				n111gn.setBorder(PdfPCell.NO_BORDER);
				n111gn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(n111gn);
				PdfPCell n111gn1 = new PdfPCell(new Paragraph(authDesig,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
				n111gn1.setBorder(PdfPCell.NO_BORDER);
				n111gn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(n111gn1);
				PdfPCell slrgn = new PdfPCell(new Paragraph(secAuthRegNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				slrgn.setBorder(PdfPCell.NO_BORDER);
				slrgn.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(slrgn);
				PdfPCell slrgn1 = new PdfPCell(new Paragraph(regNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				slrgn1.setBorder(PdfPCell.NO_BORDER);
				slrgn1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table41.addCell(slrgn1);
				}else{
					table41.addCell("");
				}
				
				PdfPCell NOTE1 = new PdfPCell(new Paragraph("Note: Please correlate  Clinically .Kindly discuss if necessary",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				NOTE1.setColspan(2);
				NOTE1.setBorder(PdfPCell.NO_BORDER);
				NOTE1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE1);
				PdfPCell NOTE3 = new PdfPCell(new Paragraph("Typed By:"+userIdForUser+"  "+reportedDate+"  ",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				NOTE3.setColspan(2);
				NOTE3.setBorder(PdfPCell.NO_BORDER);
				NOTE3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE3);
				PdfPCell NOTE2 = new PdfPCell(new Paragraph("This report relates to the specimen/material submitted to the laboratory",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
				NOTE2.setColspan(2);
				NOTE2.setBorder(PdfPCell.NO_BORDER);
				NOTE2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE2);
				PdfPCell NOTE4 = new PdfPCell(new Paragraph("Test/s marked with * is/are not in the NABL scope of accreditation",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
				NOTE4.setColspan(2);
				NOTE4.setBorder(PdfPCell.NO_BORDER);
				NOTE4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				table41.addCell(NOTE4);
				if(blogBolt){
                PdfPCell NOTE5 = new PdfPCell(new Paragraph("Bold Results Denote Critical Values",FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
                NOTE5.setColspan(2);
                NOTE5.setBorder(PdfPCell.NO_BORDER);
                NOTE5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
                table41.addCell(NOTE5);
                blogBolt=false;
                }
			
				 PdfPCell p12LH =	new PdfPCell(table41);
				 p12LH.disableBorderSide(Rectangle.LEFT);
				 p12LH.disableBorderSide(Rectangle.RIGHT);
				 p12LH.disableBorderSide(Rectangle.BOTTOM);
				 p12LH.disableBorderSide(Rectangle.TOP);
				 p12LH.setLeading(0f, 0f);
				 htable.addCell(p12LH);
				 
				 if(!ammendum.equals("")){
						float[] wg1	=	{1f};
						PdfPTable gg1 		= 	new PdfPTable(wg1);
						gg1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						gg1.setWidthPercentage(100);
						PdfPCell sgh = new PdfPCell(new Paragraph("AMMENDUM",FontFactory.getFont("Calibri",13,Font.BOLD,Color.BLACK)));
						sgh.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						sgh.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sgh);
						
						PdfPCell sg1 = new PdfPCell(new Paragraph(ammendum,FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
						sg1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						sg1.disableBorderSide(Rectangle.BOX);
						gg1.addCell(sg1);
						
						if(ammendBySig != null && ammendBySig.length>0){
							log.info("===================AmmendumSig============");
							Image qrimg	    					=	Image.getInstance(ammendBySig);
							qrimg.scaleToFit(80, 70);
							qrimg.setAlignment(Image.ALIGN_RIGHT);
							PdfPCell n11HHImg = new PdfPCell();
							n11HHImg.setBorder(PdfPCell.NO_BORDER);
					    	n11HHImg.setFixedHeight(70f);
					    	n11HHImg.addElement(qrimg);
					    	n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					    	gg1.addCell(n11HHImg);
						}else{
							gg1.addCell("");
						}
						PdfPCell n21 = new PdfPCell(new Paragraph(ammendDate,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						n21.setBorder(PdfPCell.NO_BORDER);
						n21.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n21);
						PdfPCell n1G = new PdfPCell(new Paragraph(ammendumBy,FontFactory.getFont("Calibri",12,Font.BOLD,Color.BLACK)));
						n1G.setBorder(PdfPCell.NO_BORDER);
						n1G.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1G);
						PdfPCell n1Qfn = new PdfPCell(new Paragraph(ammendByQfn,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
						n1Qfn.setBorder(PdfPCell.NO_BORDER);
						n1Qfn.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n1Qfn);
						PdfPCell n111g = new PdfPCell(new Paragraph(ammendByDesig,FontFactory.getFont("Calibri",11,Font.BOLD,Color.BLACK)));
						n111g.setBorder(PdfPCell.NO_BORDER);
						n111g.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(n111g);
						PdfPCell slrg = new PdfPCell(new Paragraph(ammendByRegNum,FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK)));
						slrg.setBorder(PdfPCell.NO_BORDER);
						slrg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						gg1.addCell(slrg);
						
						PdfPCell eor1 =	new PdfPCell(gg1);
						eor1.setPadding(0);
						eor1.setBorderWidth(0f);
						htable.addCell(eor1);
				    } 
				 
				 list.clear();
		        }
			}
			if(value>=1){
				document.add(htable);
			}
		}
		document.close();
		PdfReader reader = new PdfReader(str);
		String	str1 	 					=	  request.getRealPath("/")+"/Prints/labPrint"+patientId+""+serRenId+"CHL"+".pdf";
		FileOutputStream outputStream2=new FileOutputStream(str1);
		PdfStamper stamper	=	new PdfStamper(reader,outputStream2);
		PdfContentByte under = null;
		int totalPages = reader.getNumberOfPages();
		log.info("$$$$$$$$$$$$$$$$$$$$$$$$$$$$---totalPages------"+totalPages); 
		for (int page = 1; page <= totalPages; page++) {
			under = stamper.getUnderContent(page);
			String pageXofY = String.format("Page %d of %d", page,totalPages);
			Phrase explanation3 = new Phrase(pageXofY, new Font(Font.TIMES_ROMAN,10, Font.BOLD, Color.BLACK));
			ColumnText.showTextAligned(under, com.lowagie.text.Element.ALIGN_LEFT, explanation3, 500, 55, 0);
		}
		outputStream1.flush();
		outputStream2.flush();
		reader.close();
		stamper.close(); 
		outputStream1.close();
		outputStream2.close();
		response.setContentType("APPLICATION/pdf");
		log.info("++++++++++patId+++++++");
		request.setAttribute("printFormId","labPrint"+patientId+""+serRenId+"CHL");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}// added by anilkumar 
	public static void deletePDF(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Deleted the file: " + filePath);
            } else {
                System.out.println("Failed to delete the file: " + filePath);
            }
        } else {
            System.out.println("File does not exist: " + filePath);
        }
    }// added by anilkumar 
	 /*public static String findFilePathWithDetails(String directoryPath , String PatientID ,String EpisodeId) {
	        File directory = new File(directoryPath);
	        File[] files = directory.listFiles();
	        if (files != null) {
	            for (File file : files) {
	                if (file.isDirectory()) {
	                    String result = findFilePathWithDetails(file.getAbsolutePath(), PatientID, EpisodeId);
	                    if (result != null) {
	                        return result;
	                    }
	                } else {
	                	   if (file.getName().substring(11).contains(PatientID + "" + EpisodeId + "Detail.pdf")) {
	                           return file.getAbsolutePath();
	                       }
	                }
	            }
	        }
	        return null;
	    }*/
	
}