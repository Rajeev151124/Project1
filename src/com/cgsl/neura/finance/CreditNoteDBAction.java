package com.cgsl.neura.finance;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpMultiModeRefundDetailsTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import org.hibernate.Session;
import com.cgsl.neura.utility.Utility;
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
 * @author anil.kumar
 *
 */
@SuppressWarnings({"unlikely-arg-type","deprecation"})

public class CreditNoteDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(CreditNoteDBAction.class);
	CreditNoteDAO dao 									= 	new CreditNoteDAO();
	Utility util 										= 	Utility.getInstance();
	//JCOUtility		jcoUtil						=	JCOUtility.getInstance();
	PaymentDAO		paymentDao		=	new PaymentDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return CreditNoteTbl object
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward fetchDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				PatientDetailsTbl pat					=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId", request.getParameter("patientId"), 0, 0);
				if(pat!=null){
					EpisodeDetailsTbl	 epd			=	dao.getEpisodeDetails1(request.getParameter("patientId"),request.getParameter("episodeId"));
					if(epd!=null){
						if(!epd.getEpisodeType().equalsIgnoreCase("opd")){
							boolean flag				=	dao.checkMedicalDischarge(epd);
							if(flag){
								ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(epd.getEpisodeId());
								ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
								if(ipPackHdrList!=null && ipPackHdrList.size()>0){
									ipPackSerList = util.getTotalIpdPackageService(ipPackHdrList);	
								}
								CreditNoteTbl vo 			= 	dao.search(epd,ipPackSerList);
								if(vo!=null){
									request.setAttribute("CreditNoteBean",vo);
								}else{
									request.setAttribute("status","No Records Found");
								}
							}else{
								request.setAttribute("status","Medical discharge not done for this patient");
							}
						}else{
							request.setAttribute("status","Patient is OPD Patient");	
						}	
					}else{
						request.setAttribute("status","No episode found for this patient");
					}
				}else{
					request.setAttribute("status","No record found with this PatientId");
				}
			}else{
				request.setAttribute("status","Please Select patient1");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return credit note details
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward fetchCreditNoteNoDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			CreditNoteTbl bean 									= 	(CreditNoteTbl)form;
			CreditNoteTbl vo 									= 	(CreditNoteTbl)util.getObject("CreditNoteTbl","creditNoteId",bean.getCreditNoteId(), 0,0);
			if(vo!=null){
				request.setAttribute("CreditNoteBean",vo);
			}else{
				request.setAttribute("status","No record found");				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction failed");
		}
		return mapping.findForward("success");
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
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		return mapping.findForward("success");
	}
	
	public String numberToword(int n, String ch) {
        String s="";
    	String one[] = {" ", " one", " two", " three", " four", " five", " six", " seven", " eight", " Nine", " ten", " eleven", " twelve", " thirteen", " fourteen", "fifteen", " sixteen", " seventeen", " eighteen", " nineteen"
        };
        String ten[] = {" ", " ", " twenty", " thirty", " forty", " fifty", " sixty", " seventy", " eighty", " ninety"};
        if (n > 19) {
        	s=s+ten[n / 10] +""+ one[n % 10];
        } else {
        	s=s+one[n];
        }
        if (n > 0) {
        	s=s+ch;
        }
        return s; 
    }
	
	 public  String convertNumToWord(Integer n) {
	    	String s ="";
	    	s=numberToword((n / 1000000000)," Hundred");
	    	s=s+numberToword((n / 10000000) % 100, " crore");
	    	s=s+numberToword(((n / 100000) % 100), " lakh");
	    	s=s+numberToword(((n / 1000) % 100), " thousand");
	    	s=s+numberToword(((n / 100) % 10), " hundred");
	    	s=s+numberToword((n % 100), " ");
	    	return s;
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
	public ActionForward print(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String creditId 									= 	request.getParameter("tempId");
			String	date		=	"";
			String	time		=	"";
			byte[] barcode1;
            String barCodeConvert =null;
            int deptId2					= 0;
            long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			// Getting the Credit note details
			CreditNoteTbl bean	 								= 	new CreditNoteTbl();
			bean.setCreditNoteId(creditId);
			CreditNoteTbl vo 									= 	(CreditNoteTbl)util.getObject("CreditNoteTbl","creditNoteId",bean.getCreditNoteId(),0,0);
			String patName										=	"";
			String patid = vo.getPatientDetailsTbl().getPatientId();
			String eptid =vo.getEpisodeDetailsTbl().getEpisodeId();
			
			if(vo.getPatientDetailsTbl().getFirstName()!=null){
				patName											=	vo.getPatientDetailsTbl().getFirstName();
			}
			if(vo.getPatientDetailsTbl().getLastName()!=null){
				patName											=	patName+" "+vo.getPatientDetailsTbl().getLastName();
			}
			Document document 									= 	new Document(PageSize.A4, 50, 50, 30, 30);
			String str 											= 	request.getRealPath("/");
			NumberFormat n										= 	NumberFormat.getInstance();
			n.setMaximumFractionDigits(2);
			n.setMinimumFractionDigits(2);
			str 												= 	str+"/Prints/CRNT"+creditId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", eptid, "patientDetailsTbl.patientId", patid);
			if(episodeDetailsTbl!=null){
				if(deptId2!=0){
      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
      				}
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patid,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
                  // document.add(tableBar);
               //barcode end here
			//added by sagar
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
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
			Paragraph pForm			=	new Paragraph("IPD REFUND BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
	        document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
		    float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			Paragraph a1 =	new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 =	new  Paragraph(patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("Credit Note No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =	new  Paragraph(""+creditId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph b1 =	new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b2 =	new  Paragraph(""+vo.getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b3 =	new Paragraph("Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b4 =	new  Paragraph(""+date+" & "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			Paragraph c1 =	new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =	new  Paragraph(""+vo.getEpisodeDetailsTbl().getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			
			Paragraph c3 =	new Paragraph("Reason :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =	new  Paragraph(""+vo.getReasonForCreditNote(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			Paragraph d1 =	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d2 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			
			Paragraph d3 =	new Paragraph("Phone No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d4 =	new  Paragraph(""+vo.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			
			document.add(table);
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			
			PdfPTable table1 = new PdfPTable(widths);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			Paragraph e1 =	new Paragraph("Amount :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =	new Paragraph(""+n.format(vo.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e4 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			d2.setAlignment(Paragraph.ALIGN_LEFT);
			table1.addCell(e1);
			table1.addCell(e2);
			table1.addCell(e3);
			table1.addCell(e4);
			document.add(table1);
			
			
			Long  roundAmt		=			Math.round(vo.getCreditNoteAmount());
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String	convert		=			convertNumToWord(roundAmt1);
			convert				=	"(Rupees "+convert+" only)";
			Paragraph pForm1	=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm1);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.50f,0.70f,0.50f};
			PdfPTable table2 = new PdfPTable(widths1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			Paragraph f1 =	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph f2 =	new  Paragraph("Created By:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph f3 =	new  Paragraph(""+vo.getReceivedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			e3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(f1);
			table2.addCell(f2);
			table2.addCell(f3);
			document.add(table2);
			
			document.close();
		   response.setContentType("APPLICATION/pdf");
		   request.setAttribute("printCrId",creditId);
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction failed");
		}
		return mapping.findForward("success");
	}	
	
	//IpRefund
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveCreditNote(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				CreditNoteTbl bean 									= 	(CreditNoteTbl)form;
				EpisodeDetailsTbl epd								=	new EpisodeDetailsTbl();
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					PatientDetailsTbl pat							=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId", request.getParameter("patientId"), 0, 0);
					if(pat!=null){
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							epd.setEpisodeId(request.getParameter("episodeId"));
							bean.setEpisodeDetailsTbl(epd);
						}
						bean.setPatientDetailsTbl(pat);
						boolean checkflag							=	dao.checkAvailability(bean);
						if(checkflag){
									long serverTime 				=	System.currentTimeMillis(); // Get current server time.
									Date resultdate 				=	new Date(serverTime);
									bean.setGeneratedBy(genBy);
									bean.setReceivedBy(genBy);
									bean.setGeneratedDate(resultdate);
									bean.setGeneratedTime(resultdate);
									Integer payModeTblLength	=	0;
									if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
										payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
									}
									String	holderName	=	"";
									String	cardNumber	=	"";
									String	batchNo		=	"";
									String  ifscCode	=	"";
									String branchName	=	"";
									MasterPaymentModeTbl mpmt=null;
									if(payModeTblLength >= 2){
										for(int i=2; i<=payModeTblLength;i++){
											if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("")){
												if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){
													bean.setPayMode("Cash");
													if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equals("")){
													mpmt=new MasterPaymentModeTbl ();
													mpmt.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
													bean.setMasterPaymentModeTbl(mpmt);
													}
													
													if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
														
														Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
														
														bean.setPaymodeDate(converteddate);
													}
													if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
														bean.setRemarks(request.getParameter("remarks"+i));	
													}
													
												}//end of cash
											
												if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1004")){
													bean.setPayMode("CHEQUE");
													if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equals("")){
													mpmt=new MasterPaymentModeTbl ();
													mpmt.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
													bean.setMasterPaymentModeTbl(mpmt);
													}
													
													MasterBankTbl bank1	= new MasterBankTbl();
													if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
														bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
														bean.setMasterBankTbl(bank1);
													}
													if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
														
														Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
														
														bean.setPaymodeDate(converteddate);
													}
													if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
														bean.setChequeNo(request.getParameter("chequeNeftRno"+i));	
													}
													
													if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
														bean.setRemarks(request.getParameter("remarks"+i));	
													}
												}//end of cheque
													
													if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1006")){
														bean.setPayMode("Online");
														if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equals("")){
														mpmt=new MasterPaymentModeTbl ();
														mpmt.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
														bean.setMasterPaymentModeTbl(mpmt);
														}
														
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);	
															bean.setAccountHolderName(holderName);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
															bean.setCardNo(cardNumber);
															
														}
														MasterBankTbl bank2	= new MasterBankTbl();
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank2.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															bean.setMasterBankTbl(bank2);
														}
														if(request.getParameter("branchName")!=null && !request.getParameter("branchName").equals("")){
															branchName		=	request.getParameter("branchName");
															bean.setBranchName(branchName);
														}
														if(request.getParameter("ifscCode")!=null && !request.getParameter("ifscCode").equals("")){
															ifscCode		=	request.getParameter("ifscCode");
															bean.setIfscCode(ifscCode);
														}
														
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
															bean.setBatchNo(batchNo);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															bean.setPaymodeDate(converteddate);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															bean.setRemarks(request.getParameter("remarks"+i));	
														}
													}//end of online
													
									}//end of paymentMode2
								}//end of for
							}//end of if 
									int year = Calendar.getInstance().get(Calendar.YEAR);
									String id 						= 	util.getCurrentRunningNumber(1079,year,user.getMasterServiceEntityTbl().getServiceEntityId());
									if(id!=null && !id.equalsIgnoreCase("")){
										bean.setCreditNoteId(id);
										bean.setDocumentRefNo(id+"DZ");
										
										boolean flag				=	util.save(bean);
										if(flag){
											util.updateCurrentRunningNumber(1079,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
											PaymentInvoiceVO vo=new PaymentInvoiceVO();
											vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
											vo.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											vo.setGenerateDate(resultdate);
											vo.setPayingAmount(bean.getCreditNoteAmount());
											vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
											vo.setUserName(userBy);

											request.setAttribute("status","IP Refund generated successfully with id:-"+id);
											request.setAttribute("creditId",id);
										}else{
											request.setAttribute("status","Failed to save details");
										}
									}else{
										request.setAttribute("status","Failed to generate Ip Refund id");
									}
						}else{
							request.setAttribute("status","Credit Note has been given to patient");
						}
					}else{
						request.setAttribute("status","Please enter valid patientId");
					}
				}else{
					request.setAttribute("status","Please enter patientId");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	public ActionForward saveAdvanceRefund(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				CreditNoteTbl bean 									= 	new CreditNoteTbl();
				EpisodeDetailsTbl epd								=	new EpisodeDetailsTbl();
				IpMultiModeRefundDetailsTbl ipMultiModeRefund		=	new IpMultiModeRefundDetailsTbl();
				long serverTime 					=	System.currentTimeMillis();
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String userBy			=	"";
				String pid="";
				String receiptId = "";
				String etype = "";
				Integer userId=0;	
				Calendar cal 			= 	Calendar.getInstance();
				genBy					=	user.getUserName()+"-";
				if((request.getParameter("userID")!=null) && !(request.getParameter("userID").equals(""))){
		    		userId		=	Integer.valueOf(request.getParameter("userID"));
		    		UserProfilesTbl user1 = selectUserBean(userId);
		    		genBy					=	user1.getUserName()+"-";
			    	if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
						genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
					}
					if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
						genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
					}
					if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
						genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
					}
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					PatientDetailsTbl pat							=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId", request.getParameter("patientId"), 0, 0);
					pid					=	request.getParameter("patientId");
					if(pat!=null){
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							epd.setEpisodeId(request.getParameter("episodeId"));
							bean.setEpisodeDetailsTbl(epd);
						}
						if(request.getParameter("etype")!=null && !request.getParameter("etype").equals("")){
							etype = request.getParameter("etype");
						}
						PaymentDetailsTbl ptbl = null;
						if(request.getParameter("receiptId")!=null && !request.getParameter("receiptId").equals("")){
							receiptId = request.getParameter("receiptId");
							ptbl =	(PaymentDetailsTbl)util.getObject("PaymentDetailsTbl","receiptId", receiptId, 0, 0);
						}
						String approvalNo	=	"";
						bean.setPatientDetailsTbl(pat);
							Double	totalrefundamt				=	Double.parseDouble(request.getParameter("rAmount"));
									bean.setGeneratedBy(genBy);
									bean.setReceivedBy(genBy);
									bean.setGeneratedDate(resultdate);
									bean.setGeneratedTime(cal.getTime());
									bean.setCreditNoteAmount(totalrefundamt);
									bean.setTotalRefundAmount(totalrefundamt);
									bean.setDocumentNo(receiptId);
									int year = Calendar.getInstance().get(Calendar.YEAR);
									String id  = "";
									if(etype.equals("ipd") || etype.equals("dac")){
										id 						= 	util.getCurrentRunningNumber(1079,year,user.getMasterServiceEntityTbl().getServiceEntityId());
										util.updateCurrentRunningNumber(1079,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}else if(etype.equals("rtd")){
										id 						= 	util.getCurrentRunningNumber(2450,year,user.getMasterServiceEntityTbl().getServiceEntityId());
										util.updateCurrentRunningNumber(2450,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
									if(id!=null && !id.equalsIgnoreCase("")){
										bean.setCreditNoteId(id);
										bean.setDocumentRefNo(id+"DZ");
										
										boolean flag				=	util.save(bean);
										if(flag){
											ptbl.setCancelflag((byte)0);
											util.update(ptbl);
											PaymentInvoiceVO vo=new PaymentInvoiceVO();
											vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
											vo.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											vo.setGenerateDate(resultdate);
											vo.setPayingAmount(bean.getCreditNoteAmount());
											vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
											vo.setUserName(userBy);
											Integer payModeTblLength		=	0;
											if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
												payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
											}
											
											Long    tidNo		=	0l;
										if(payModeTblLength >= 2){
											for(int i=2; i<=payModeTblLength;i++){
												PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
												MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
												Double	amt			=	0.0;
												paymentVO1.setPatientId(pid);
												paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
												paymentVO1.setGenerateDate(resultdate);
												paymentVO1.setIpNumber(util.getClientIpAddress(request));
											paymentVO1.setUserName(userBy);
											paymentVO1.setIpNumber(util.getClientIpAddress(request));
											if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("")){
											
											if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash
												amt				=	Double.parseDouble(request.getParameter("amt"+i));
												paymentVO1.setAmountByPayMode(amt);
												if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
													Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
													ipMultiModeRefund.setChequeDate(converteddate);
												}else{
													ipMultiModeRefund.setChequeDate(null);
												}
												ipMultiModeRefund.setRemarks(request.getParameter("remarks"+i));
											}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
												amt				=	Double.parseDouble(request.getParameter("amt"+i));
												paymentVO1.setAmountByPayMode(amt);
												
												if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
													approvalNo		=	request.getParameter("approvalNo"+i);
												}
												if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
													tidNo			=	Long.parseLong(request.getParameter("tid"+i));
													ipMultiModeRefund.setTidNo(tidNo);
												}
												else{
													ipMultiModeRefund.setTidNo(null);
												}
												if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
													Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
													ipMultiModeRefund.setChequeDate(converteddate);
												}else{
													ipMultiModeRefund.setChequeDate(null);
												}
												if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
													ipMultiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
												}
												else{
													ipMultiModeRefund.setChequeNeftRno(null);
												}
												if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
													ipMultiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
												}
												else{
													ipMultiModeRefund.setCardHolderName(null);
												}
												if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
													ipMultiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
												}
												else{
													ipMultiModeRefund.setCardNo(null);
													
												}
												if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
													ipMultiModeRefund.setCardType(request.getParameter("cardType"+i));
												}
												else{
													ipMultiModeRefund.setCardType(null);
												}
												if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
													ipMultiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
												}
												else{
													ipMultiModeRefund.setBatchNo(null);
												}
												if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
													approvalNo		=	request.getParameter("approvalNo"+i);
													ipMultiModeRefund.setApprovalNo(approvalNo);
												}
												else{
													ipMultiModeRefund.setApprovalNo(null);
												}
												if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
													ipMultiModeRefund.setRemarks(request.getParameter("remarks"+i));	
												}
												else{
													ipMultiModeRefund.setRemarks(null);
												}
												MasterBankTbl bank1	= new MasterBankTbl();
												if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
													bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
													ipMultiModeRefund.setMasterBankTbl(bank1);
												}
												else{
													ipMultiModeRefund.setMasterBankTbl(null);
												}
											}else{
												amt				=	Double.parseDouble(request.getParameter("amt"+i));
												paymentVO1.setAmountByPayMode(amt);
								
												
												if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
													approvalNo		=	request.getParameter("approvalNo"+i);
												}
												if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
													tidNo			=	Long.parseLong(request.getParameter("tid"+i));
													ipMultiModeRefund.setTidNo(tidNo);
												}
												else{
													ipMultiModeRefund.setTidNo(null);
												}
												if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
													Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
													ipMultiModeRefund.setChequeDate(converteddate);
												}else{
													ipMultiModeRefund.setChequeDate(null);
												}
												if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
													ipMultiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
												}
												else{
													ipMultiModeRefund.setChequeNeftRno(null);
												}
												if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
													ipMultiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
												}
												else{
													ipMultiModeRefund.setCardHolderName(null);
												}
												if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
													ipMultiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
												}
												else{
													ipMultiModeRefund.setCardNo(null);
													
												}
												if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
													ipMultiModeRefund.setCardType(request.getParameter("cardType"+i));
												}
												else{
													ipMultiModeRefund.setCardType(null);
												}
												if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
													ipMultiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
												}
												else{
													ipMultiModeRefund.setBatchNo(null);
												}
												if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
													approvalNo		=	request.getParameter("approvalNo"+i);
													ipMultiModeRefund.setApprovalNo(approvalNo);
												}
												else{
													ipMultiModeRefund.setApprovalNo(null);
												}
												if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
													ipMultiModeRefund.setRemarks(request.getParameter("remarks"+i));	
												}
												else{
													ipMultiModeRefund.setRemarks(null);
												}
												MasterBankTbl bank1	= null;
												if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
													bank1	= new MasterBankTbl();
													bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
													ipMultiModeRefund.setMasterBankTbl(bank1);
												}
												else{
													ipMultiModeRefund.setMasterBankTbl(null);
												}		
											}
											ipMultiModeRefund.setAmount(amt);
											ipMultiModeRefund.setGeneratedBy(genBy);
											ipMultiModeRefund.setGeneratedDate(resultdate);
											payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
											ipMultiModeRefund.setMasterPaymentModeTbl(payMode);
											CreditNoteTbl crbean = new CreditNoteTbl();
											crbean.setCreditNoteId(id);
											ipMultiModeRefund.setCreditNoteTbl(crbean);
											util.save(ipMultiModeRefund);
											}
											}
											request.setAttribute("status"," ADVANCE  Refund generated successfully with id:-"+id);
											request.setAttribute("creditId",id);
										}else{
											request.setAttribute("status","Failed to save details");
										}
									}else{
										request.setAttribute("status","Failed to generate Ip Refund id");
									}

						}else{
							request.setAttribute("status","Credit Note has been given to patient");
						}
					
					}
				}else{
						request.setAttribute("status","Please enter valid patientId");
					}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("advancesuccess");	
		}
	public UserProfilesTbl selectUserBean(Integer userId){
		UserProfilesTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			UserProfilesTbl head		=	(UserProfilesTbl)session.createQuery("from UserProfilesTbl u where u.userId='"+userId+"' ").setMaxResults(1).uniqueResult();
			if(head!=null){
				bean=new UserProfilesTbl();
				bean.setUserId(head.getUserId());
				bean.setUserName(head.getUserName());
				bean.setEmpDetailsTbl(head.getEmpDetailsTbl());
				}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.clear();session.close();}
		}
		return bean;
	}
	public ActionForward print1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String creditId 									= 	request.getParameter("tempId");
			CreditNoteTbl bean	 								= 	new CreditNoteTbl();
			
			bean.setCreditNoteId(creditId);
			CreditNoteTbl vo 									= 	(CreditNoteTbl)util.getObject("CreditNoteTbl","creditNoteId",bean.getCreditNoteId(),0,0);
			Document document 									= 	new Document(PageSize.A4, 50, 50, 30, 30);
			String str 											= 	request.getRealPath("/");
			NumberFormat n										= 	NumberFormat.getInstance();
			n.setMaximumFractionDigits(2);
			n.setMinimumFractionDigits(2);
			str 												= 	str+"/Prints/CRNT"+creditId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			if(request.getParameter("refundtype")!=null && !request.getParameter("refundtype").equals("")){
				document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t  " +	"ADVANCE CANCELLATION REFUND",FontFactory.getFont(FontFactory.COURIER_BOLD,14,Font.BOLD)));
			}else{
				document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t  " +	"BIACH IP CREDIT NOTE",FontFactory.getFont(FontFactory.COURIER_BOLD,14,Font.BOLD)));
			}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Credit Note No: "+creditId+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
								"Date:"+util.convertDateFormat(new Date()),FontFactory.getFont(FontFactory.COURIER_BOLD,12,Font.BOLD)));
			document.add(new Paragraph("\n"));
			if(vo!=null && !vo.equals("")){
					document.add(new Paragraph("Patient ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getPatientDetailsTbl().getPatientId()));
					String patName										=	"";
					String phNo                                         =   "";
					String reason                                       =   "";
					if(vo.getPatientDetailsTbl().getFirstName()!=null){
						patName											=	vo.getPatientDetailsTbl().getFirstName();
					}
					if(vo.getPatientDetailsTbl().getLastName()!=null){
						patName											=	patName+" "+vo.getPatientDetailsTbl().getLastName();
					}
					if(vo.getPhoneNo()!=null) {
						phNo                                            =   vo.getPhoneNo();
					}else {
						phNo                                            =   "";
					}
					if(vo.getReasonForCreditNote()!=null) {
						reason                                          =   vo.getReasonForCreditNote();
					}else {
						reason                                            =   "";
					}
					
					document.add(new Paragraph("Patient Name: \t\t\t\t\t\t\t\t\t\t\t"+patName));
					document.add(new Paragraph("Visit ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getEpisodeDetailsTbl().getEpisodeId()));
					document.add(new Paragraph("Credit Amount: \t\t\t\t\t\t\t\t\t\t"+n.format(vo.getCreditNoteAmount())));
					document.add(new Paragraph("Reason: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+reason));
					document.add(new Paragraph("Cash Received By: \t\t\t\t"+patName));
					document.add(new Paragraph("Phone No \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+phNo));
			}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Credited by: "+vo.getGeneratedBy(),FontFactory.getFont(FontFactory.COURIER_BOLD,12,Font.BOLD)));
			document.add(new Paragraph("Credited Date:"+util.convertDateFormat(vo.getGeneratedDate()),FontFactory.getFont(FontFactory.COURIER_BOLD,12,Font.BOLD)));
			Paragraph gst =new  Paragraph("GSTIN :"+util.getGSTIN(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			document.add(gst);
			document.close();
		   response.setContentType("APPLICATION/pdf");
		   request.setAttribute("printCrId",creditId);
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction failed");
		}if(request.getParameter("refundtype")!=null && !request.getParameter("refundtype").equals("")){
			return mapping.findForward("advancesuccess");
		}else{
			return mapping.findForward("success");
		}
		
	}	
}