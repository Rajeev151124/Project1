package com.cgsl.neura.finance;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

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

import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;


/**
 * @author RAMAKRISHNA REDDY
 *
 */
@SuppressWarnings({"deprecation"})
public class RtCreditNoteDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(RtCreditNoteDBAction.class);
	RtCreditNoteDAO dao 									= 	new RtCreditNoteDAO();
	Utility util 										= 	Utility.getInstance();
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
						if(epd.getEpisodeType().equalsIgnoreCase("rtd")){
							
							
								RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(), "cancelPackageFlag","0");
								ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
								if(rtPack!=null){
									rtPackSerList=util.getTotalRtdPackageService(rtPack);	
								}	
								CreditNoteTbl vo 			= 	dao.search(epd,rtPackSerList);
								if(vo!=null){
									request.setAttribute("CreditNoteBean",vo);
								}else{
									request.setAttribute("status","No Records Found");
								}
							
						}else{
							request.setAttribute("status","Patient is not RTD Patient");	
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
			document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t  " +
						"INDO-AMERICA CREDIT NOTE",FontFactory.getFont(FontFactory.COURIER_BOLD,14,Font.BOLD)));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Credit Note No: "+creditId+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
								"Date:"+util.convertDateFormat(new Date()),FontFactory.getFont(FontFactory.COURIER_BOLD,12,Font.BOLD)));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("Patient ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getPatientDetailsTbl().getPatientId()));
			String patName										=	"";
			if(vo.getPatientDetailsTbl().getFirstName()!=null){
				patName											=	vo.getPatientDetailsTbl().getFirstName();
			}
			if(vo.getPatientDetailsTbl().getLastName()!=null){
				patName											=	patName+" "+vo.getPatientDetailsTbl().getLastName();
			}
			document.add(new Paragraph("Patient Name: \t\t\t\t\t\t\t\t\t\t\t"+patName));
			document.add(new Paragraph("Episode ID: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getEpisodeDetailsTbl().getEpisodeId()));
			document.add(new Paragraph("Credit Amount: \t\t\t\t\t\t\t\t\t\t"+n.format(vo.getCreditNoteAmount())));
			document.add(new Paragraph("Reason: \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getReasonForCreditNote()));
			document.add(new Paragraph("Cash Received By: \t\t\t\t"+vo.getReceivedBy()));
			document.add(new Paragraph("Phone No \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vo.getPhoneNo()));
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
				String pid="";
				String eid="";
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pid=request.getParameter("patientId");
					PatientDetailsTbl pat							=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId", request.getParameter("patientId"), 0, 0);
					if(pat!=null){
						if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
							epd.setEpisodeId(request.getParameter("episodeId"));
							bean.setEpisodeDetailsTbl(epd);
							eid=request.getParameter("episodeId");
						}
						String billno=dao.getBillNo(pid,eid);
						PatientPaymentHeaderTbl phbean = new PatientPaymentHeaderTbl();
						phbean.setBillNo(billno);
						bean.setPatientPaymentHeaderTbl(phbean);
						bean.setPatientDetailsTbl(pat);
						boolean checkflag							=	dao.checkAvailability(bean);
						if(checkflag){
									long serverTime 				=	System.currentTimeMillis(); // Get current server time.
									Date resultdate 				=	new Date(serverTime);
									bean.setPayMode("Cash");
									bean.setGeneratedBy(genBy);
									bean.setReceivedBy(genBy);
									bean.setGeneratedDate(resultdate);
									bean.setGeneratedTime(resultdate);
									//bean.setPaymodeDate(resultdate);
									int year = Calendar.getInstance().get(Calendar.YEAR);
									String id 						= 	util.getCurrentRunningNumber(2450,year,user.getMasterServiceEntityTbl().getServiceEntityId());
									if(id!=null && !id.equalsIgnoreCase("")){
										bean.setCreditNoteId(id);
										bean.setDocumentRefNo(id+"DZ");
										
										boolean flag				=	util.save(bean);
										if(flag){
											util.updateCurrentRunningNumber(2450,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
											PaymentInvoiceVO vo=new PaymentInvoiceVO();
											vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
											vo.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											vo.setGenerateDate(resultdate);
											vo.setPayingAmount(bean.getCreditNoteAmount());
											vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
											vo.setUserName(userBy);
											request.setAttribute("status","RT Refund generated successfully with id:-"+id);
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
}