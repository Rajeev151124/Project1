
package com.cgsl.neura.reports;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.servlet.ServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BedOccupiedDaysVO;
import com.cgsl.neura.bean.BillOutStandingReportVO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CorporatePaymentTbl;
import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.DailyCollectionVO;
import com.cgsl.neura.bean.DepositDailyCollectionVO;
import com.cgsl.neura.bean.DepositRefundDetailsTbl;
import com.cgsl.neura.bean.DepositRefundTbl;
import com.cgsl.neura.bean.DoctorWiseDailyRevenueReportVO;
import com.cgsl.neura.bean.DoctorWiseDailyRevenueVO;
import com.cgsl.neura.bean.DsRefundScrollVO;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.FinancialReportVO;
import com.cgsl.neura.bean.GenericVO;
import com.cgsl.neura.bean.IPCashBillReportVO;
import com.cgsl.neura.bean.IPDischagePendingReportVO;
import com.cgsl.neura.bean.IpRefundScrollVO;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.IpdRefundDailyCollectionVO;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.MultiModeRefundDetailsTbl;
import com.cgsl.neura.bean.OpBillDueVO;
import com.cgsl.neura.bean.OpRefundScrollVO;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PatientPrivilegeCardRenewalTbl;
import com.cgsl.neura.bean.PayerWiseVO;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.PhRefundScrollVO;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyDailyCollectionVO;
import com.cgsl.neura.bean.PharmacyMultiModeRefundDetailsTbl;
import com.cgsl.neura.bean.PharmacyRefundHeaderTbl;
import com.cgsl.neura.bean.RefundDailyCollectionVO;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.RegistrationPaymentTbl;
import com.cgsl.neura.bean.RetServiceDrugsItemTbl;
import com.cgsl.neura.bean.ReturnedServiceDrugsHeaderTbl;
import com.cgsl.neura.bean.RtRefundScrollVO;
import com.cgsl.neura.bean.RtdRefundDailyCollectionVO;
import com.cgsl.neura.bean.SalesReportVO;
import com.cgsl.neura.bean.ScrollDSVO;
import com.cgsl.neura.bean.ScrollIPVO;
import com.cgsl.neura.bean.ScrollPHVO;
import com.cgsl.neura.bean.ScrollRTVO;
import com.cgsl.neura.bean.ScrollVO;
import com.cgsl.neura.bean.ServiceWiseSumVO;
import com.cgsl.neura.bean.SpecialDepositVO;
import com.cgsl.neura.bean.SpecialityWiseSummaryVO;
import com.cgsl.neura.bean.SplDepModeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.UserwiseReportVO;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class FinanceReportsDao {
	org.apache.log4j.Logger log			=	Logger.getLogger(FinanceReportsDao.class);
	Utility util						=	Utility.getInstance();

	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	//dailyCollectionReport  sudhakar
	public ArrayList dailyCollectionReport(Date fromDate,Date toDate){
		
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<CorporatePaymentTbl>	list1		=	new ArrayList();
		ArrayList<RegistrationPaymentTbl> list2		=	new ArrayList();
		ArrayList<ReturnedServiceDrugsHeaderTbl> list3	=	 new ArrayList();
		ArrayList<RefundHeaderTbl>	list4		=	new ArrayList();
		ArrayList<CreditNoteTbl>	list5		=	new ArrayList();
		ArrayList<DailyCollectionVO> finalList	=	new ArrayList();
		SimpleDateFormat 	sdf		=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
						
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'OPCS%' or p.receiptId like 'IPAR%' or p.receiptId like 'IPRC%')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				vo.setBillNO(bean.getReceiptId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName = util.getPatientFullName(bean.getPatientDetailsTbl());
				
					vo.setPatName(patName);
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
					}
				}
				if(bean.getReceiptId().contains("OPCS") || bean.getReceiptId().contains("IPRC")){
					
					vo.setInComingPay(bean.getTotalAmount());
					vo.setDeposit(0.00);
					vo.setCreditPay(0.00);
				}else if(bean.getReceiptId().contains("IPAR")){
					
					vo.setDeposit(bean.getTotalAmount());
					vo.setInComingPay(0.00);
					vo.setCreditPay(0.00);
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				if(bean.getBillSpNo()!=null){
					vo.setInvoiceBillNo(bean.getBillSpNo().substring(5));
				}else{
					vo.setInvoiceBillNo("");
				}
				ArrayList paymentModeAmt	= 		new ArrayList();
				String sql 						=	"select m.masterPaymentModeTbl.paymentModeDesc,m.amount,m.masterPaymentModeTbl.paymentModeId from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'";
				paymentModeAmt					=	(ArrayList)session.createQuery(sql).list();
				Iterator it			=	paymentModeAmt.iterator();
				while(it.hasNext()){
					Object obj[]	=	(Object[])it.next();
					Integer id	=0;
					if(obj!=null){
						if(obj.length>2 && obj[2]!=null){
							DailyCollectionVO cloneObject	=	(DailyCollectionVO)vo.clone();
							id	=	Integer.parseInt(obj[2].toString());
							switch(id){
								case 1001://cash
									if(obj.length>0 && obj[0]!=null){
										cloneObject.setPaymentMode(obj[0].toString());
									}
									if(obj.length>1 && obj[1]!=null){
										cloneObject.setPaidAmount(Double.parseDouble(obj[1].toString()));
									}
									break;
								case 1002://Credit Card
									if(obj.length>0 && obj[0]!=null){
										cloneObject.setPaymentMode(obj[0].toString());
									}
									if(obj.length>1 && obj[1]!=null){
										cloneObject.setPaidAmount(Double.parseDouble(obj[1].toString()));
									}
									break;
								case 1003://Debit Card
									if(obj.length>0 && obj[0]!=null){
										cloneObject.setPaymentMode(obj[0].toString());
									}
									if(obj.length>1 && obj[1]!=null){
										cloneObject.setPaidAmount(Double.parseDouble(obj[1].toString()));
									}
									break;
								case 1004://CHEQUE
									if(obj.length>0 && obj[0]!=null){
										cloneObject.setPaymentMode(obj[0].toString());
									}
									if(obj.length>1 && obj[1]!=null){
										cloneObject.setPaidAmount(Double.parseDouble(obj[1].toString()));
									}
									break;
								case 1005://NEFT Payment
									if(obj.length>0 && obj[0]!=null){
										cloneObject.setPaymentMode(obj[0].toString());
									}
									if(obj.length>1 && obj[1]!=null){
										cloneObject.setPaidAmount(Double.parseDouble(obj[1].toString()));
									}
									break;	
							}
							finalList.add(cloneObject);
						}
					}
				}
			}
			//corporate payment
			StringBuffer queryBuf1  		= 	new StringBuffer("from CorporatePaymentTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where c.generateDate >= '"+sdf.format(fromDate)+"' and c.generateDate < '"+sdf.format(tDate)+"'");
			}
			list1	=	(ArrayList<CorporatePaymentTbl>)session.createQuery(queryBuf1.toString()).list();
			for(CorporatePaymentTbl bean : list1){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getCorporatePaymentId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName	=	util.getPatientFullName(bean.getPatientDetailsTbl());
					
					vo.setPatName(patName);
					if(bean.getEpisodeDetailsTbl()!=null){ 
						vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
							vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
						}
					}
					vo.setDeposit(0.00);
					vo.setInComingPay(0.00);
					vo.setCreditPay(bean.getPayAmount());
					vo.setPaidAmount(bean.getPayAmount());
					vo.setUserName(bean.getGeneratedBy());
					vo.setPaymentMode(bean.getPaymentMode());
					vo.setBillDate(sdf.format(bean.getGenerateDate()));
					if(bean.getBillNo()!=null){
						vo.setInvoiceBillNo(bean.getBillNo().substring(5));
					}else{
						vo.setInvoiceBillNo("");
					}
					finalList.add(vo);
				}
			}
			
			StringBuffer queryBuf2	=	 new StringBuffer("from RegistrationPaymentTbl reg");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf2.append(" where reg.paymentDate >= '"+sdf.format(fromDate)+"' and reg.paymentDate < '"+sdf.format(tDate)+"'");
			}
			list2	=	(ArrayList<RegistrationPaymentTbl>)session.createQuery(queryBuf2.toString()).list();
			for(RegistrationPaymentTbl bean:list2){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				Double paidAmt	=	0.00;
				String patName	=	"";
				if(bean.getPaymentAmount()!=null){
					paidAmt =	bean.getPaymentAmount();
				}
				vo.setBillNO(bean.getRegistrationPaymentId().toString());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					patName	=	util.getPatientFullName(bean.getPatientDetailsTbl());
					vo.setPatName(patName);
				}if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
				}
				vo.setDeposit(0.00);
				vo.setInComingPay(paidAmt);
				vo.setCreditPay(0.00);
				vo.setUserName(bean.getGeneratedBy());
				if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeDesc()!=null &&!bean.getMasterPaymentModeTbl().getPaymentModeDesc().equals("")){
					vo.setPaymentMode(bean.getMasterPaymentModeTbl().getPaymentModeDesc());
				}
				vo.setPaidAmount(paidAmt);
				vo.setBillDate(sdf.format(bean.getPaymentDate()));
				if(bean.getPatientDetailsTbl().getPaymentNo()!=null){
					vo.setInvoiceBillNo(bean.getPatientDetailsTbl().getPaymentNo().substring(5));
				}else{
					vo.setInvoiceBillNo("");
				}
				finalList.add(vo);
			}
			
			//pharmacy refund 
			StringBuffer queryBuf3  		= 	new StringBuffer("from ReturnedServiceDrugsHeaderTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" where c.generatedDate >= '"+sdf.format(fromDate)+"' and c.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list3	=	(ArrayList<ReturnedServiceDrugsHeaderTbl>)session.createQuery(queryBuf3.toString()).list();
			for(ReturnedServiceDrugsHeaderTbl bean : list3){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getReturnedId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName	=	util.getPatientFullName(bean.getPatientDetailsTbl());
				
					vo.setPatName(patName);
					if(bean.getEpisodeDetailsTbl()!=null){ 
						vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
							vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
						}
					}
					vo.setDeposit(0.00);
					if(bean.getReturnedAmount()!=null){
						vo.setInComingPay(-bean.getReturnedAmount());
						vo.setPaidAmount(-bean.getReturnedAmount());
					}else{
						vo.setInComingPay(0.00);
						vo.setPaidAmount(0.00);
					}
					vo.setCreditPay(0.00);
					vo.setUserName(bean.getGeneratedBy());
					vo.setPaymentMode("Cash");
					vo.setBillDate(sdf.format(bean.getGeneratedDate()));
					if(bean.getBillSpNo()!=null){
						vo.setInvoiceBillNo(bean.getBillSpNo().substring(5));
					}else{
						vo.setInvoiceBillNo("");
					}
					finalList.add(vo);
				}
			}
			
			//opd refund 
			StringBuffer queryBuf4  		= 	new StringBuffer("from RefundHeaderTbl f");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" where f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list4	=	(ArrayList<RefundHeaderTbl>)session.createQuery(queryBuf4.toString()).list();
			
			for(RefundHeaderTbl bean : list4){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getRefundId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName	=	util.getPatientFullName(bean.getPatientDetailsTbl());
					vo.setPatName(patName);
					if(bean.getEpisodeDetailsTbl()!=null){ 
						vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
							vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
						}
					}
					vo.setDeposit(0.00);
					if(bean.getTotalRefundAmount()!=null){
						vo.setInComingPay(-bean.getTotalRefundAmount());
						vo.setPaidAmount(-bean.getTotalRefundAmount());
					}else{
						vo.setInComingPay(0.00);
						vo.setPaidAmount(0.00);
					}
					vo.setCreditPay(0.00);
					vo.setUserName(bean.getGeneratedBy());
					vo.setPaymentMode("Cash");
					vo.setBillDate(sdf.format(bean.getGeneratedDate()));
					if(bean.getBillSpNo()!=null){
						vo.setInvoiceBillNo(bean.getBillSpNo().substring(5));
					}else{
						vo.setInvoiceBillNo("");
					}
					finalList.add(vo);
				}
			}
			
			//ipd refund
			StringBuffer queryBuf5	=	 new StringBuffer("from CreditNoteTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" where c.generatedDate >= '"+sdf.format(fromDate)+"' and c.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list5	=	(ArrayList<CreditNoteTbl>)session.createQuery(queryBuf5.toString()).list();
			for(CreditNoteTbl bean : list5){
				DailyCollectionVO vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getCreditNoteId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName	=	util.getPatientFullName(bean.getPatientDetailsTbl());
					vo.setPatName(patName);
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
					}
				}
				if(bean.getCreditNoteAmount()!=null){
					vo.setInComingPay(-bean.getCreditNoteAmount());
					vo.setPaidAmount(-bean.getCreditNoteAmount());
				}else{
					vo.setInComingPay(0.00);
					vo.setPaidAmount(0.00);
				}
				vo.setCreditPay(0.00);
				vo.setUserName(bean.getGeneratedBy());
				vo.setPaymentMode("Cash");
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				if(bean.getDocumentNo()!=null){
					vo.setInvoiceBillNo(bean.getDocumentNo().substring(5));
				}else{
					vo.setInvoiceBillNo("");
				}
				finalList.add(vo);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	
	//Scroll report for current login user
	public ArrayList getScrollReport(Date fromDate,Date toDate,String userName){
		
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<CorporatePaymentTbl>	list1		=	new ArrayList();
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat	sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'OPCS%' or p.receiptId like 'IPAR%' or p.receiptId like 'IPRC%') and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				vo.setBillNO(bean.getReceiptId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName = util.getPatientFullName(bean.getPatientDetailsTbl());
					
					vo.setPatName(patName);
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
					}
				}
				if(bean.getReceiptId().contains("OPCS") || bean.getReceiptId().contains("IPRC")){
					
					vo.setInComingPay(bean.getTotalAmount());
					vo.setDeposit(0.00);
					vo.setCreditPay(0.00);
				}else if(bean.getReceiptId().contains("IPAR")){
					
					vo.setDeposit(bean.getTotalAmount());
					vo.setInComingPay(0.00);
					vo.setCreditPay(0.00);
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay.getMasterPaymentModeTbl()!=null){
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								vo.setCash(pay.getAmount());
								break;
							case 1002://credit card
								vo.setCreditCard(pay.getAmount());
								break;
							case 1003://debit card
								vo.setDebitCard(pay.getAmount());
								break;
							case 1004://cheque
								vo.setCheque(pay.getAmount());
								break;
							case 1005://neft
								vo.setNeft(pay.getAmount());
								break;	
						}
					}
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			//corporate payment
			StringBuffer queryBuf1  		= 	new StringBuffer("from CorporatePaymentTbl c where c.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf1.append(" and  ("+util.getDateFunction()+"(c.generateDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				queryBuf1.append(" and c.generateDate >= '"+sdf.format(fromDate)+"' and c.generateDate < '"+sdf.format(tDate)+"'");
			}
			list1	=	(ArrayList<CorporatePaymentTbl>)session.createQuery(queryBuf1.toString()).list();
			for(CorporatePaymentTbl bean : list1){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getCorporatePaymentId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					String patName	= util.getPatientFullName(bean.getPatientDetailsTbl());
					
					vo.setPatName(patName);
					if(bean.getEpisodeDetailsTbl()!=null){ 
						vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
							vo.setSpeciality(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
						}
					}
					vo.setDeposit(0.00);
					vo.setInComingPay(0.00);
					vo.setCreditPay(bean.getPayAmount());
					vo.setUserName(bean.getGeneratedBy());
					finalList.add(vo);
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	
	//daily refund report
	
	public ArrayList dailyRefundReport(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		ArrayList list1	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			//For OP Patients Refund header tbl
			StringBuffer queryBuf  		= 	new StringBuffer("select r.patientDetailsTbl.patientId,r.episodeDetailsTbl.episodeId,r.patientDetailsTbl.firstName" +
					",r.patientDetailsTbl.lastName,r.patientPaymentHeaderTbl.billNo," +
					"r.refundId,r.totalRefundAmount,r.generatedBy,r.authorisedBy  from RefundHeaderTbl r ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where r.generatedDate >= '"+sdf.format(fromDate)+"' and r.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by r.refundId ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			//For IP Patients Credit note tbl
			StringBuffer queryBuf1	=	 new StringBuffer("select c.patientDetailsTbl.patientId,c.episodeDetailsTbl.episodeId,c.patientDetailsTbl.firstName,c.patientDetailsTbl.lastName,'',c.creditNoteId,c.creditNoteAmount,c.generatedBy,'' from CreditNoteTbl c ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where c.generatedDate >= '"+sdf.format(fromDate)+"' and c.generatedDate < '"+sdf.format(tDate)+"' order by c.creditNoteId ");
			}
			Query qry1 = session.createQuery(queryBuf1.toString());
			list1 = (ArrayList) qry1.list();
			list.addAll(list1);
			
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Daily Summary
	
	public ArrayList dailySummary(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
				
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select m.masterPaymentModeTbl.paymentModeId,m.masterPaymentModeTbl.paymentModeDesc,sum(amount) from MultiModePaymentDetailsTbl m ");
			
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where date(m.generatedDate) >= '"+sdf.format(fromDate)+"' and date(m.generatedDate) < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by m.masterPaymentModeTbl.paymentModeId,m.masterPaymentModeTbl.paymentModeDesc order by m.masterPaymentModeTbl.paymentModeId ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public Map userWiseDailyCollections(Date fromDate,Date toDate){
		
		
		Object[] ob=null;
		Map<String, ArrayList<FinancialReportVO>> froMap	= null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf1  		= 	new StringBuffer("select m.generatedBy,sum(m.amount),count(m.paymentDetailsTbl.receiptId),m.masterPaymentModeTbl.paymentModeDesc,m.masterPaymentModeTbl.paymentModeId from MultiModePaymentDetailsTbl m ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where m.generatedDate >= '"+sdf.format(fromDate)+"' and m.generatedDate < '"+sdf.format(tDate)+"' ");
			}
			queryBuf1.append(" group by m.masterPaymentModeTbl.paymentModeDesc,m.masterPaymentModeTbl.paymentModeId,m.generatedBy order by m.generatedBy");
			Query qry1 = session.createQuery(queryBuf1.toString());
			froMap=new HashMap<String, ArrayList<FinancialReportVO>>();
			String previousGeneratedByName="";
			for(int i=0;i<qry1.list().size();i++){
				Double refundSum	=	0.00;
				Long receiptCount	=	0l;
				ob=(Object[]) qry1.list().get(i);
				StringBuffer queryBuf  		= 	new StringBuffer("select sum(r.totalRefundAmount) from RefundHeaderTbl r ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" where generatedBy='"+ob[0].toString()+"' and  r.generatedDate >= '"+sdf.format(fromDate)+"' and r.generatedDate < '"+sdf.format(tDate)+"' ");
				}
				refundSum = (Double)session.createQuery(queryBuf.toString()).uniqueResult();
				
				StringBuffer queryBufCount  		= 	new StringBuffer("select count(p.receiptId) from PaymentDetailsTbl p ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBufCount.append(" where generatedBy='"+ob[0].toString()+"' and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				}
				receiptCount = (Long)session.createQuery(queryBufCount.toString()).uniqueResult();
				if(!previousGeneratedByName.equals(ob[0].toString())){
					froMap.put(ob[0].toString(),new ArrayList<FinancialReportVO>());
				}
				FinancialReportVO fro=new FinancialReportVO(Double.valueOf(ob[1].toString()),receiptCount.intValue(),ob[3].toString(),Integer.valueOf(ob[4].toString()),refundSum);
				froMap.get(ob[0].toString()).add(fro);
				previousGeneratedByName=ob[0].toString();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return froMap;
	}
	
	// Rk 27-03-2015
	public ArrayList userWiseDailyCollectionsSummeryReport(Date fromDate,Date toDate){
		//Map<String, ArrayList<FinancialReportVO>> map	= null;
		
		ArrayList list = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
		session.beginTransaction();
		
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate!=null && toDate!=null){
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
			Query query = session.createSQLQuery("select * from table(Daily_coll_User_sumary('"+S1+"','"+S2+"'))");

		
		Calendar cal 	= 	Calendar.getInstance();
		cal.setTime(toDate);
		cal.add(Calendar.DAY_OF_YEAR, 1);
		list =  (ArrayList)query.list();
		
		}}catch(Exception e){;
		util.printStackTraceMessage(e);
		log.error(e);
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	//Userwise Daily Collections Procedure	
	// Rk 27-03-2015
		public ArrayList userWiseDailyCollectionsProcedure(Date fromDate,Date toDate,String episodeType) {
			
			ArrayList<UserwiseReportVO> finalList	=	 new ArrayList<UserwiseReportVO>();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(daily_collection_user_wise_episode_type('"+S1+"','"+S2+"','"+episodeType+"'))");

				
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				ArrayList	list	=	(ArrayList)query.list();
				
				Iterator it	=	list.iterator();
				while(it.hasNext()){
					Object obj[]	=	(Object[])it.next();
					if(obj!=null){
						UserwiseReportVO vo	=	 new UserwiseReportVO();
						if(obj.length>0 && obj[0]!=null){
							vo.setUserName(obj[0].toString());
						}else{
							vo.setUserName("");
						}
						if(obj.length>1 && obj[1]!=null){
							vo.setCountInvoice(Integer.parseInt(obj[1].toString()));
						}else{
							vo.setCountInvoice(0);
						}
						if(obj.length>2 && obj[2]!=null){
							vo.setTotalCollection(Double.parseDouble((obj[2].toString())));
						}else{
							vo.setTotalCollection(0);
						}
						if(obj.length>3 && obj[3]!=null){
							vo.setCash(Double.parseDouble(obj[3].toString()));
						}else{
							vo.setCash(0);
						}
						if(obj.length>12 && obj[12]!=null){
							vo.setQRCODE(Double.parseDouble(obj[12].toString()));
						}else{
							vo.setQRCODE(0);
						}
						if(obj.length>4 && obj[4]!=null){
							vo.setCreditCard(Double.parseDouble(obj[4].toString()));
						}else{
							vo.setCreditCard(0);
						}
						if(obj.length>5 && obj[5]!=null){
							vo.setDebitCard(Double.parseDouble(obj[5].toString()));
						}else{
							vo.setDebitCard(0);
						}
						if(obj.length>6 && obj[6]!=null){
							vo.setCheque(Double.parseDouble(obj[6].toString()));
						}else{
							vo.setCheque(0);
						}
						if(obj.length>7 && obj[7]!=null){
							vo.setNeft(Double.parseDouble(obj[7].toString()));
						}else{
							vo.setNeft(0);
						}
						if(obj.length>8 && obj[8]!=null){
							vo.setDeposit(Double.parseDouble(obj[8].toString()));
						}else{
							vo.setDeposit(0);
						}
						if(obj.length>9 && obj[9]!=null){
							vo.setCashRefund(Double.parseDouble(obj[9].toString()));
						}else{
							vo.setCashRefund(0);
						}
						if(obj.length>10 && obj[10]!=null){
							vo.setChequeRefund(Double.parseDouble(obj[10].toString()));
						}else{
							vo.setChequeRefund(0);
						}	
						if(obj.length>11 && obj[11]!=null){
							vo.setNetCollection(Double.parseDouble(obj[11].toString()));
						}else{
							vo.setNetCollection(0);
						}	
						
						finalList.add(vo);
					}
				}
				session.getTransaction().commit();
			}}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
		         if(session.isOpen()){
		        	 session.close();
		         }               
			}
			return finalList;
		}
	
	
	
	//RegistrationOverDue
	
	public ArrayList registrationOverDue(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.patientId,p.firstName,p.lastName,p.dob,p.mobile,p.email,p.generatedDate from PatientDetailsTbl p  ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append("   and p.patientId  like 'CGSL%'  and p.dueFlag=1 order by p.patientId desc ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Rk 27-03-2015
	
	public ArrayList doctorsWiseDailyRevenueReport(Date fromDate,Date toDate){
		
		ArrayList list = new ArrayList();	
		ArrayList<DoctorWiseDailyRevenueReportVO> finalList = new ArrayList<DoctorWiseDailyRevenueReportVO>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
		session.beginTransaction();		
		Calendar cal 	= 	Calendar.getInstance();
		cal.setTime(toDate);
		cal.add(Calendar.DAY_OF_YEAR, 1);
		Date toDate1	=	cal.getTime();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate!=null && toDate!=null){
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate1);
			
			
			Query query = session.createSQLQuery("select * from table(doctor_wise_revenue_report('"+S1+"','"+S2+"'))");
			list =  (ArrayList)query.list();
			
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					DoctorWiseDailyRevenueReportVO vo	=	 new DoctorWiseDailyRevenueReportVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setDoctorName(obj[0].toString());
					}else{
						vo.setDoctorName("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setDoctorId(obj[1].toString());
					}else{
						vo.setDoctorId("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setSpeciality(obj[2].toString());
					}else{
						vo.setSpeciality("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setSpltyCode(obj[3].toString());
					}else{
						vo.setSpltyCode("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setPatientId(obj[4].toString());
					}else{
						vo.setPatientId("");
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setPatientName(obj[5].toString());
					}else{
						vo.setPatientName("");
					}
					if(obj.length>6 && obj[6]!=null){
						vo.setInvoiceNo(obj[6].toString());
					}else{
						vo.setInvoiceNo("");
					}
					if(obj.length>7 && obj[7]!=null){
						Date d	=	(Date)obj[7];
						vo.setInvoiceDate1(d);
					}else{
						vo.setInvoiceDate1(null);
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setGrossBillAmt(Double.parseDouble((obj[8].toString())));
					}else{
						vo.setGrossBillAmt(0.00);
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setDiscount(Double.parseDouble(obj[9].toString()));
					}else{
						vo.setDiscount(0.00);
					}
					if(obj.length>10 && obj[10]!=null){
						vo.setCancelledAmt(Double.parseDouble(obj[10].toString()));
					}else{
						vo.setCancelledAmt(0.00);
					}	
					if(obj.length>11 && obj[11]!=null){
						vo.setNetAmt(Double.parseDouble(obj[11].toString()));
					}else{
						vo.setNetAmt(0.00);
					}
					if(obj.length>12 && obj[12]!=null){
						vo.setDiscntAuthBy(obj[12].toString());
					}else{
						vo.setDiscntAuthBy("");
					}
					if(obj.length>13 && obj[13]!=null){
						vo.setRemarks(obj[13].toString());
					}else{
						vo.setRemarks("");
					}
					finalList.add(vo);
				}
			}
			session.getTransaction().commit();		
			}
		}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
			if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	
	
	//Akshat
	public ArrayList doctorsWiseDailyRevenue(Date fromDate,Date toDate,String docID){
		
		ArrayList<PaymentServiceDetailsTbl> list	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<PaymentServiceDetailsTbl> serList	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<DoctorWiseDailyRevenueVO> finList	=	new ArrayList<DoctorWiseDailyRevenueVO>();
		SimpleDateFormat dateFrmt					=	new SimpleDateFormat("dd/MM/yyyy");
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{							
			session.beginTransaction();
			//For OP Cash
			StringBuffer queryBuf		=	new StringBuffer("from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo like 'OPCS%' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList<PaymentServiceDetailsTbl>) qry.list();
			for(PaymentServiceDetailsTbl bean : list){
				serList.add(bean);
			}
			
			//For OP Credit
			StringBuffer queryBufCr  		= 	new StringBuffer("from PaymentServiceDetailsTbl ps where "+
												"ps.patientPaymentHeaderTbl.billNo in ( select paymentDetailsTbl.receiptId from CorporatePaymentTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufCr.append(" where p.generateDate >= '"+sdf.format(fromDate)+"' and p.generateDate < '"+sdf.format(tDate)+"'");
			}
			queryBufCr.append(")");
			
			
			List<PaymentServiceDetailsTbl> opCreditlist=session.createQuery(queryBufCr.toString()).list();
			for(PaymentServiceDetailsTbl p:opCreditlist){
				serList.add(p);
			}
			ArrayList<EpisodeServiceRenderedTbl> eSerList=new ArrayList<EpisodeServiceRenderedTbl>();
			for(PaymentServiceDetailsTbl ep:serList){
				EpisodeServiceRenderedTbl eps=ep.getEpisodeServiceRenderedTbl();
				Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
				if(disAmtByService!=null){
					eps.setDisByService(disAmtByService);
				}else{
					eps.setDisByService(0.00);
				}
				eps.setReceiptId(ep.getPatientPaymentHeaderTbl().getBillNo());
				eps.setReceiptDate(dateFrmt.format(ep.getPatientPaymentHeaderTbl().getGeneratedDate()));
				eSerList.add(eps);
			}
			//For IPD and DAYCare
			
			
			//ipd self patients
			StringBuffer queryBuf3  	= 	new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId " +
										"not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			List<PatientPaymentHeaderTbl> list3 = session.createQuery(queryBuf3.toString()).list();
			for(PatientPaymentHeaderTbl bean:list3){
				List<EpisodeServiceRenderedTbl>	subList=null;
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					subList=util.getTotalIpdPackageService(ipPackHdrList);
				}else{
					subList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.deleteFlag=1").list();
				}
				for(EpisodeServiceRenderedTbl epBean:subList){
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+epBean.getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						epBean.setDisByService(disAmtByService);
					}else{
						epBean.setDisByService(0.00);
					}
							epBean.setReceiptId(bean.getBillNo());
							epBean.setReceiptDate(dateFrmt.format(bean.getGeneratedDate()));
							eSerList.add(epBean);
				}
			}
			
			//ipd corporate patient(self contribution)
			StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf4.append(")");
			
			List<PatientPaymentApportionmentTbl> list4 = session.createQuery(queryBuf4.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list4){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+bean.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getPatientContribution());//service wise patient contribution 
					eSerList.add(ep);
			}
			
			//ipd corporate patient(payer contribution)
			StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where  pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" where c.generateDate >= '"+sdf.format(fromDate)+"' and c.generateDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf5.append(")");
			
			List<PatientPaymentApportionmentTbl> list5 =session.createQuery(queryBuf5.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list5){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+bean.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getTpa1Contribution());//service wise payer contribution
					eSerList.add(ep);
			}
			DoctorWiseDailyRevenueVO	dailyRev	=	null;
			Hashtable<String,DoctorWiseDailyRevenueVO > ht	=	new Hashtable<String, DoctorWiseDailyRevenueVO>();
			for(EpisodeServiceRenderedTbl opdPay	:	eSerList){
				if(opdPay.getReceiptId()!=null){
					dailyRev	=	ht.get(opdPay.getReceiptId());
					if(dailyRev==null){
						dailyRev	=	new DoctorWiseDailyRevenueVO();
						dailyRev.setBillNo(opdPay.getReceiptId());
						
						if(opdPay.getPatientDetailsTbl()!=null){
							dailyRev.setPatientId(opdPay.getPatientDetailsTbl().getPatientId());
						}
						
						String name	= util.getPatientFullName(opdPay.getPatientDetailsTbl());
						
						dailyRev.setPatName(name);
						if(opdPay.getEpisodeDetailsTbl()!=null){
							dailyRev.setEpisodeId(opdPay.getEpisodeDetailsTbl().getEpisodeId());
							dailyRev.setEpisodeType(opdPay.getEpisodeDetailsTbl().getEpisodeType());
						}
						if(opdPay.getReceiptDate()!=null ){
							dailyRev.setBillDate(opdPay.getReceiptDate());
						}
						
						String docName	= util.getDoctorFullName(opdPay.getEmpDetailsTblOnBehalfOrderBy());
						dailyRev.setDoctorName(docName);
						if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null){
							dailyRev.setDoctorId(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId().toString());
							if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null && opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
								dailyRev.setSpeciality(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc());
								dailyRev.setSpecialityCode(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentCode());
							}
						}else{
							dailyRev.setDoctorId("");
							dailyRev.setSpeciality("");
							dailyRev.setSpecialityCode("");
						}
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setCancAmnt(opdPay.getServicePrice());
								dailyRev.setBillAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setCancAmnt(0.0);
								dailyRev.setBillAmnt(0.0);
							}
						}else{
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setBillAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setBillAmnt(0.0);
							}
						}
						dailyRev.setDiscAmnt(opdPay.getDisByService());
						
						ht.put(opdPay.getReceiptId(), dailyRev);
					}else{
						Double midCancAmnt=0.00,	midBillAmnt=0.00,midDiscAmnt=0.00;
						
						if(dailyRev.getCancAmnt()!=null){
							midCancAmnt	=	dailyRev.getCancAmnt();
						}
						if(dailyRev.getBillAmnt()!=null){
							midBillAmnt	=	dailyRev.getBillAmnt();
						}
						if(dailyRev.getDiscAmnt()!=null){
							midDiscAmnt	=	dailyRev.getDiscAmnt();
						}
						
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								Double fCancAmnt	=	midCancAmnt+opdPay.getServicePrice();
								dailyRev.setCancAmnt(fCancAmnt);
							}
						}else{
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setBillAmnt(midBillAmnt+opdPay.getServicePrice());
							}
						}
						double disAmt=0.00;
						disAmt=midDiscAmnt+opdPay.getDisByService();
						dailyRev.setDiscAmnt(disAmt);
						ht.put(opdPay.getReceiptId(),dailyRev);
					}
				}
			}//end of for loop
			finList.addAll(ht.values());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finList;
	}
	
	public ArrayList doctorWiseSummerRevenue(Date fromDate,Date toDate){
		
		
		ArrayList<PaymentServiceDetailsTbl> list	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<PaymentServiceDetailsTbl> serList	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<DoctorWiseDailyRevenueVO> finList	=	new ArrayList<DoctorWiseDailyRevenueVO>();
		SimpleDateFormat dateFrmt					=	new SimpleDateFormat("dd/MM/yyyy");
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{									
			session.beginTransaction();
			//For OP Cash
			StringBuffer queryBuf		=	new StringBuffer("from PaymentServiceDetailsTbl p where  p.patientPaymentHeaderTbl.billNo like 'OPCS%' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList<PaymentServiceDetailsTbl>) qry.list();
			for(PaymentServiceDetailsTbl bean : list){
				serList.add(bean);
			}
			
			//For OP Credit
			StringBuffer queryBufCr  		= 	new StringBuffer("from PaymentServiceDetailsTbl ps where " +
												" ps.patientPaymentHeaderTbl.billNo in ( select paymentDetailsTbl.receiptId from CorporatePaymentTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufCr.append(" where p.generateDate >='"+sdf.format(fromDate)+"' and p.generateDate < '"+sdf.format(tDate)+"'");
			}
			queryBufCr.append(")");
			List<PaymentServiceDetailsTbl> opCreditlist=session.createQuery(queryBufCr.toString()).list();
			for(PaymentServiceDetailsTbl p:opCreditlist){
				serList.add(p);
			}
			ArrayList<EpisodeServiceRenderedTbl> eSerList=new ArrayList<EpisodeServiceRenderedTbl>();
			for(PaymentServiceDetailsTbl ep:serList){
				EpisodeServiceRenderedTbl eps=ep.getEpisodeServiceRenderedTbl();
				Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
				if(disAmtByService!=null){
					eps.setDisByService(disAmtByService);
				}else{
					eps.setDisByService(0.00);
				}
				eps.setReceiptId(ep.getPatientPaymentHeaderTbl().getBillNo());
				eps.setReceiptDate(dateFrmt.format(ep.getPatientPaymentHeaderTbl().getGeneratedDate()));
				eSerList.add(eps);
			}
			//For IPD and DAYCare
			
			//ipd self patients
			StringBuffer queryBuf3  	= 	new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId " +
										"not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			List<PatientPaymentHeaderTbl> list3 = session.createQuery(queryBuf3.toString()).list();
			for(PatientPaymentHeaderTbl bean:list3){
				List<EpisodeServiceRenderedTbl>	subList=null;
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					subList=util.getTotalIpdPackageService(ipPackHdrList);
				}else{
					subList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.deleteFlag=1").list();
				}
				for(EpisodeServiceRenderedTbl epBean:subList){
					if(epBean.getEmpDetailsTblOnBehalfOrderBy()!=null){
							epBean.setReceiptId(bean.getBillNo());
							epBean.setReceiptDate(dateFrmt.format(bean.getGeneratedDate()));
							eSerList.add(epBean);
					}
				}
			}
			
			//ipd corporate patient(self contribution)
			StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf4.append(")");
			List<PatientPaymentApportionmentTbl> list4 = session.createQuery(queryBuf4.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list4){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getPatientContribution());//service wise patient contribution 
					eSerList.add(ep);
			}
			
			//ipd corporate patient(payer contribution)
			StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where  pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" where c.generateDate >= '"+sdf.format(fromDate)+"' and c.generateDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf5.append(")");
			List<PatientPaymentApportionmentTbl> list5 =session.createQuery(queryBuf5.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list5){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getTpa1Contribution());//service wise payer contribution
					eSerList.add(ep);
			}
			
			Hashtable<Long,DoctorWiseDailyRevenueVO > ht	=	new Hashtable<Long, DoctorWiseDailyRevenueVO>();
			for(EpisodeServiceRenderedTbl opdPay	:	eSerList){
				if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null){
					if(ht.containsKey(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId())){
						DoctorWiseDailyRevenueVO dailyRev	=	new DoctorWiseDailyRevenueVO();
						dailyRev	=	ht.get(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId());
						Double disAmt		=	0.00;
						Double canAmt		=	0.00;
						Double billAmt		=	0.00;
						Double authAmt		=	0.00;
						Integer	count		=	0;
						if(dailyRev.getBillAmnt()!=null){
							billAmt		=	dailyRev.getBillAmnt();
						}
						if(dailyRev.getDiscAmnt()!=null){
							disAmt		=	dailyRev.getDiscAmnt();
						}
						if(dailyRev.getCancAmnt()!=null){
							canAmt		=	dailyRev.getCancAmnt();
						}
						if(dailyRev.getAuthAmt()!=null){
							authAmt		=	dailyRev.getAuthAmt();
						}
						if(dailyRev.getReceiptCount()!=null){
							count		=	dailyRev.getReceiptCount();
						}
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								canAmt	=	canAmt + opdPay.getServicePrice();
								dailyRev.setCancAmnt(canAmt);
							}else{
								dailyRev.setCancAmnt(canAmt);
							}
						}else{
							if(opdPay.getServicePrice()!=null ){
								billAmt	=	billAmt + opdPay.getServicePrice();
								dailyRev.setBillAmnt(billAmt);
							}else{
								dailyRev.setBillAmnt(billAmt);
							}
						}
						if(dailyRev.getDiscAmnt()!=null){
							disAmt	=	disAmt	+ opdPay.getDisByService();
							dailyRev.setDiscAmnt(disAmt);
						}else{
							dailyRev.setDiscAmnt(disAmt);
						}
						if(opdPay.getAuthorizeFlag()==(byte)1){
							authAmt	=	authAmt	+ opdPay.getServicePrice();
							dailyRev.setAuthAmt(opdPay.getServicePrice());
						}else{
							dailyRev.setAuthAmt(authAmt);
						}
						ArrayList<String>	receiptIdList	=	new ArrayList<String>();
						if(opdPay.getReceiptId()!=null && !opdPay.getReceiptId().equals("")){
							if(dailyRev.getReceiptIdList()!=null){
								receiptIdList	=	dailyRev.getReceiptIdList();
								if(!receiptIdList.contains(opdPay.getReceiptId())){
									receiptIdList.add(opdPay.getReceiptId());
									count	=	count	+ 1;
									dailyRev.setReceiptCount(count);
								}
							}else{
								receiptIdList.add(opdPay.getReceiptId());
								count	=	count	+ 1;
								dailyRev.setReceiptCount(count);
							}
						}else{
							dailyRev.setReceiptCount(count);
						}
						ht.remove(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId());
						ht.put(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), dailyRev);
					}else{
						DoctorWiseDailyRevenueVO dailyRev	=	new DoctorWiseDailyRevenueVO();
						String docName	= util.getDoctorFullName(opdPay.getEmpDetailsTblOnBehalfOrderBy());
						
						dailyRev.setDoctorName(docName);
						dailyRev.setDoctorId(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId().toString());
						
						if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null && opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
							dailyRev.setSpeciality(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc());
						}
						if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null && opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
							dailyRev.setSpecialityCode(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentCode());
						}
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setCancAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setCancAmnt(0.0);
							}
							dailyRev.setBillAmnt(0.0);
						}else{
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setBillAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setBillAmnt(0.0);
							}
							dailyRev.setCancAmnt(0.0);
						}
						dailyRev.setDiscAmnt(opdPay.getDisByService());
						if(opdPay.getAuthorizeFlag()==(byte)1){
							dailyRev.setAuthAmt(opdPay.getServicePrice());
						}else{
							dailyRev.setAuthAmt(0.00);
						}
						ArrayList<String>	receiptIdList	=	new ArrayList<String>();	
						if(opdPay.getReceiptId()!=null && !opdPay.getReceiptId().equalsIgnoreCase("")){
							receiptIdList.add(opdPay.getReceiptId());
							dailyRev.setReceiptIdList(receiptIdList);
							dailyRev.setReceiptCount(1);
							
						}else{
							dailyRev.setReceiptCount(0);
						}
						ht.put(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), dailyRev);
					}
				}
			}//end of for loop
			finList.addAll(ht.values());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finList;
	}
		
		//All Doctors Wise Daily Revenue For Opd
		public ArrayList allDoctorsWiseDailyRevenueForOpd(Date fromDate,Date toDate){
			
			ArrayList list	=	new ArrayList();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{					
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select pay.patientDetailsTbl.patientId,pay.episodeDetailsTbl.episodeId," +
																"pay.patientDetailsTbl.firstName,pay.patientDetailsTbl.lastName," +
																"pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.employeeId, " +
																"pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.firstName," +
																"pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.lastName," +
																"pay.patientPaymentHeaderTbl.billNo, " +
																"sum(pay.payAmount),sum(pay.payAmount) as disAmount ,sum(pay.payAmount)," +
																"pay.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc as refundAmount," +
																"pay.generatedBy from PaymentServiceDetailsTbl pay ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" where pay.generatedDate >= '"+sdf.format(fromDate)+"' and pay.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" and pay.patientPaymentHeaderTbl.billNo like 'OPIV%' and  pay.patientPaymentHeaderTbl.billNo in (select pt.patientPaymentHeaderTbl.billNo from PaymentDetailsTbl pt where pt.receiptId like 'OPCS%' ) ");
				queryBuf.append("  group by pay.patientDetailsTbl.patientId,pay.episodeDetailsTbl.episodeId,pay.patientDetailsTbl.firstName," +
								" pay.patientDetailsTbl.lastName," +
								" pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.employeeId," +
								" pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.firstName," +
								" pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.lastName," +
								" pay.patientPaymentHeaderTbl.billNo,pay.generatedBy," +
								" pay.episodeServiceRenderedTbl.masterDepartmentTbl.departmentDesc " +
								" order by pay.episodeServiceRenderedTbl.empDetailsTblOnBehalfOrderBy.employeeId" );
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				
				if(list!=null && list.size()>0){
					for(int i=0;i<list.size();i++){
						Double refundAmount	=	0.00;
						Double discountAmount	=	0.00;
						Object[] data = (Object[])list.get(i);
						if(data!=null && data.length>7){
							String recepitId	=	"";
							if(data[7]!=null){
								recepitId 	=	data[7].toString();
								if(recepitId!=null && !recepitId.equals("")){
									String queryForSumOfRefund	=	"";
									queryForSumOfRefund	=	" select sum(rf.totalRefundAmount) from RefundHeaderTbl rf where " +
																	"rf.patientPaymentHeaderTbl.billNo='"+recepitId+"' ";
									if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
										queryForSumOfRefund	=	queryForSumOfRefund + " and ("+util.getDateFunction()+"(rf.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ";
										Query qry1 = session.createQuery(queryForSumOfRefund);
										refundAmount	= (Double) qry1.uniqueResult();
										if(refundAmount!=null){
											data[10]	=	refundAmount;
										}else{
											data[10]	=	0.00;
										}
									}
								}
								if(recepitId!=null && !recepitId.equals("")){
									String queryForSumOfDiscount	=	"";
									queryForSumOfDiscount	=	" select sum(dis.totalDiscountAmount) from DiscountHeaderTbl dis where " +
																	"dis.patientPaymentHeaderTbl.billNo='"+recepitId+"' ";
									if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
										queryForSumOfDiscount	=	queryForSumOfDiscount + " and ("+util.getDateFunction()+"(dis.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ";
										Query qry1 = session.createQuery(queryForSumOfDiscount);
										discountAmount	= (Double) qry1.uniqueResult();
										if(discountAmount!=null){
											data[9]	=	discountAmount;
										}else{
											data[9]	=	0.00;
										}
									}
								}
							}
						}
					}
				}	
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		// All Doctors Wise Daily Revenue For Ipd
			public ArrayList allDoctorsWiseDailyRevenueForIpd(Date fromDate,Date toDate){
					
					ArrayList list	=	new ArrayList();
					Session session 	= 	HibernateUtil.getSessionFactory().openSession();
					try{
									
						session.beginTransaction();
						
						List<PatientPaymentHeaderTbl> billList=session.createQuery("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeType in ('ipd','dac') and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ").list();
						for(PatientPaymentHeaderTbl pay:billList){
							ArrayList<EpisodeServiceRenderedTbl> subList=null;
							ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(pay.getEpisodeDetailsTbl().getEpisodeId());
							if(ipPackHdrList!=null && ipPackHdrList.size()>0){
								subList=util.getTotalIpdPackageService(ipPackHdrList);
							}else{
								subList=(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and deleteFlag=1").list();
							}
							for(EpisodeServiceRenderedTbl ep:subList){
								Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
								if(disAmtByService!=null){
									ep.setDisByService(disAmtByService);
								}else{
									ep.setDisByService(0.00);
								}
							}
							Hashtable<Long,BedOccupiedDaysVO> ht=null;
							ht=new Hashtable<Long,BedOccupiedDaysVO>();
							for(EpisodeServiceRenderedTbl ep:subList){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									BedOccupiedDaysVO  vo=ht.get(ep.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId());
									if(vo!=null){
										BedOccupiedDaysVO bdVo=new BedOccupiedDaysVO();
										bdVo.setPatientName(vo.getPatientName());
										bdVo.setPatientId(vo.getPatientId());
										bdVo.setDoctorName(vo.getDoctorName());
										bdVo.setEpisodeId(vo.getEpisodeId());
										bdVo.setSpeciality(vo.getSpeciality());
										bdVo.setFinalBillNo(pay.getBillNo());
										double billAmt=vo.getFinalAmount()+(ep.getServicePrice()*ep.getConfirmedQty());
										bdVo.setFinalAmount(billAmt);
										double disAmt=vo.getDiscount()+ep.getDisByService();
										bdVo.setDiscount(disAmt);
										bdVo.setUserName(ep.getGeneratedBy());
										ht.put(ep.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), bdVo);
									}else{
										BedOccupiedDaysVO bdVo=new BedOccupiedDaysVO();
										if(ep.getPatientDetailsTbl()!=null){
											String patientName = util.getPatientFullName(ep.getPatientDetailsTbl());
										
											bdVo.setPatientName(patientName);
											bdVo.setPatientId(ep.getPatientDetailsTbl().getPatientId());
										}
										String docName = util.getDoctorFullName(ep.getEmpDetailsTblOnBehalfOrderBy());
										
										bdVo.setDoctorName(docName);
										bdVo.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
										bdVo.setSpeciality(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc());
										bdVo.setFinalBillNo(pay.getBillNo());
										bdVo.setFinalAmount(ep.getServicePrice()*ep.getConfirmedQty());
										bdVo.setDiscount(ep.getDisByService());
										bdVo.setUserName(ep.getGeneratedBy());
										ht.put(ep.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), bdVo);
									}
								}
							}
							list.addAll(ht.values());
						}
					}catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
					}
					finally {
			         if(session.isOpen()){session.close();}
					}
					return list;
				}
			
			//All Doctors Wise Daily For Corporate
			public ArrayList allDoctorsWiseDailyForOpdCorporate(Date fromDate,Date toDate){
				
				ArrayList list	=	new ArrayList();
				Date   tDate = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				try{							
					session.beginTransaction();
					StringBuffer queryBuf  		= 	new StringBuffer(" select c.patientDetailsTbl.patientId,c.episodeDetailsTbl.episodeId," +
																	 " es.empDetailsTblOnBehalfOrderBy.employeeId," +
																	 " c.patientDetailsTbl.firstName,c.patientDetailsTbl.lastName," +
																	 " es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName," +
																	 " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc,c.paymentDetailsTbl.receiptId," +
																	 " c.paymentDetailsTbl.generatedBy,sum(c.amount) as billAmount,sum(c.amount) as discAmt,sum(c.amount) as refundAmt " +
																	 " from CorporatePaymentTbl c,EpisodeServiceRenderedTbl es where c.paymentDetailsTbl.receiptId like 'OPCR%'  and c.episodeDetailsTbl.episodeId=es.episodeDetailsTbl.episodeId ");
					
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(" and c.generateDate >= '"+sdf.format(fromDate)+"' and c.generateDate < '"+sdf.format(tDate)+"'");
					}
					queryBuf.append(" group by c.patientDetailsTbl.patientId,c.episodeDetailsTbl.episodeId,es.empDetailsTblOnBehalfOrderBy.employeeId,c.patientDetailsTbl.firstName,c.patientDetailsTbl.lastName,es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName,es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc,c.paymentDetailsTbl.receiptId,c.paymentDetailsTbl.generatedBy  order by  es.empDetailsTblOnBehalfOrderBy.employeeId " );
					Query qry = session.createQuery(queryBuf.toString());
					list = (ArrayList) qry.list();
					if(list!=null && list.size()>0){
						for(int i=0;i<list.size();i++){
							Double refundAmount	=	0.00;
							Double discountAmount	=	0.00;
							Object[] data = (Object[])list.get(i);
							if(data!=null && data.length>8){
								String recepitId	=	"";
								if(data[8]!=null){
									recepitId 	=	data[8].toString();
									if(recepitId!=null && !recepitId.equals("")){
										String queryForSumOfRefund	=	"";
										queryForSumOfRefund	=	" select sum(rf.totalRefundAmount) from RefundHeaderTbl rf where " +
																" rf.patientPaymentHeaderTbl.billNo='"+recepitId+"' ";
										if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
											queryForSumOfRefund	=	queryForSumOfRefund + " and ("+util.getDateFunction()+"(rf.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ";
											Query qry1 = session.createQuery(queryForSumOfRefund);
											refundAmount	= (Double) qry1.uniqueResult();
											if(refundAmount!=null){
												data[12]	=	refundAmount;
											}else{
												data[12]	=	0.00;
											}
										}
									}
									if(recepitId!=null && !recepitId.equals("")){
										String queryForSumOfDiscount	=	"";
										queryForSumOfDiscount	=	" select sum(dis.totalDiscountAmount) from DiscountHeaderTbl dis where " +
																	" dis.paymentDetailsTbl.receiptId='"+recepitId+"' ";
										if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
											queryForSumOfDiscount	=	queryForSumOfDiscount + " and ("+util.getDateFunction()+"(dis.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ";
											Query qry1 = session.createQuery(queryForSumOfDiscount);
											discountAmount	= (Double) qry1.uniqueResult();
											if(discountAmount!=null){
												data[11]	=	discountAmount;
											}else{
												data[11]	=	0.00;
											}
										}
									}
								}
							}
						}
					}
					
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}
		
		//All Doctors Wise Daily Revenue For OutStanding
		
		public ArrayList allDoctorsWiseDailyRevenueForOpdOutStanding(Date fromDate,Date toDate){
			
			ArrayList list	=	new ArrayList();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
							
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("  select es.patientDetailsTbl.patientId,es.episodeDetailsTbl.episodeId," +
																 "  es.patientDetailsTbl.firstName,es.patientDetailsTbl.lastName," +
																 "	es.empDetailsTblOnBehalfOrderBy.firstName,empDetailsTblOnBehalfOrderBy.lastName, " +
																 "  es.masterDepartmentTbl.departmentDesc,sum(es.servicePrice*es.quantity)," +
																 "  es.authorizeBy,es.empDetailsTblOnBehalfOrderBy.employeeId from EpisodeServiceRenderedTbl es where authorizeFlag=1 ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and es.generatedDate >= '"+sdf.format(fromDate)+"' and es.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" group by es.patientDetailsTbl.patientId,es.episodeDetailsTbl.episodeId," +
								" es.patientDetailsTbl.firstName,es.patientDetailsTbl.lastName," +
								" es.empDetailsTblOnBehalfOrderBy.firstName,empDetailsTblOnBehalfOrderBy.lastName," +
								" es.masterDepartmentTbl.departmentDesc,es.authorizeBy,es.empDetailsTblOnBehalfOrderBy.employeeId order by es.empDetailsTblOnBehalfOrderBy.employeeId " );
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//Doctor wise daily OPD - Detailed Report
		public ArrayList doctorsWiseDailyReport(Date fromDate,Date toDate,String docID){
			
			ArrayList list	=	new ArrayList();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select ed.firstName,ed.lastName,ed.employeeId,d.departmentDesc," +
						"d.departmentCode,pd.patientDetailsTbl.patientId,p.firstName," +
						"p.lastName,pd.receiptId,pd.generatedDate,pd.masterPaymentModeTbl.paymentModeId,pd.totalAmount," +
						"pd.discountHeaderTbl.discountId,pd.discountHeaderTbl.discountId as totalRefund,pd.discountHeaderTbl.discountId as authorizedby ,pd.discountHeaderTbl.discountId as remarks ," +
						"pd.refundHeaderTbl.refundId,pd.refundHeaderTbl.refundId as totalrefund,es.empDetailsTblOnBehalfOrderBy.employeeId " +
						" from PaymentDetailsTbl pd," +
						" EpisodeDetailsTbl e," +
						" EmpDetailsTbl ed," +
						" MasterDepartmentTbl d," +
						" PatientDetailsTbl p," +
						" EpisodeServiceRenderedTbl es where " +
						" pd.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and " +
						 " p.patientId=pd.patientDetailsTbl.patientId and" +
						 " ed.employeeId=es.empDetailsTblOnBehalfOrderBy.employeeId and " +
						 " pd.episodeDetailsTbl.episodeId=e.episodeId and " +
						 " es.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and " +
						 " es.patientDetailsTbl.patientId=p.patientId and " +
						 " es.episodeDetailsTbl.episodeId=e.episodeId and " +					 
						 " d.deptId=ed.masterDepartmentTblByDeptId.deptId and " +
						 " es.patientDetailsTbl.patientId=pd.patientDetailsTbl.patientId ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and pd.generatedDate >= '"+sdf.format(fromDate)+"' and pd.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf.append(" and  ed.employeeId='"+docID+"' group by ed.firstName,ed.lastName,ed.employeeId,d.departmentDesc," +
						"d.departmentCode,pd.patientDetailsTbl.patientId,p.firstName," +
						"p.lastName,pd.receiptId,pd.generatedDate,pd.masterPaymentModeTbl.paymentModeId,pd.totalAmount," +
						"pd.discountHeaderTbl.discountId,pd.refundHeaderTbl.refundId,es.empDetailsTblOnBehalfOrderBy.employeeId order by pd.generatedDate asc,pd.patientDetailsTbl.patientId desc");
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
				if(list!=null && list.size()>0){
					for(int i=0;i<list.size();i++){
						Object[] data = (Object[])list.get(i);
						String disCountID	=	"";
						String refundID		=	"";
						if(data[12]!=null){
							disCountID	=	data[12].toString();
						}
						if(data[16]!=null){
							refundID	=	data[16].toString();
						}
						Double refundSum	=	0.00;
						ArrayList discountList =	new ArrayList();
						if(disCountID!=null && !disCountID.equals("")){
							String discountQuery="select totalDiscountAmount,authorisedBy,remarks from DiscountHeaderTbl where discountId='"+disCountID+"'";	
							discountList = (ArrayList)session.createQuery(discountQuery).list();
							if(discountList.size()>0){
								for(int j=0;j<discountList.size();j++){
									Object[] data1	=	(Object[])discountList.get(j);
									if(data1!=null && data1.length>0){
										Double totalRefund	=	0.00;
										String authorizedBy =	"";
										String remarks		=	"";
										totalRefund			=	(Double)data1[0];
										if(data1[1]!=null){
											authorizedBy		=	data1[1].toString();
										}
										if(data1[2]!=null){
											remarks				=	data1[2].toString();
										}
										data[13]			=	totalRefund;
										data[14]			=	authorizedBy;
										data[15]			=	remarks;
									}	
								}
							}
						}
						if(refundID!=null && !refundID.equals("")){
							String refundQuery="select totalRefundAmount from RefundHeaderTbl where refundId='"+refundID+"'";
							Query refundQry = session.createQuery(queryBuf.toString());
							refundSum = (Double)session.createQuery(refundQuery).uniqueResult();
							if(refundSum!=null){
								data[17]	=	refundSum;
							}else{
								data[17]	=	0.00;
							}
						}
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		public ArrayList SalesReport(Date fromDate,Date toDate){
			
			ArrayList list	=	new ArrayList();
			ArrayList<EpisodeServiceRenderedTbl> list1	=	new ArrayList();
			ArrayList<EpisodeServiceRenderedTbl> list2	=	new ArrayList();
			ArrayList<PatientDetailsTbl>		 list3	=	new ArrayList();
			ArrayList<PharStockIssueHeaderTbl>	 list4	=	new ArrayList();
			ArrayList<RefundHeaderTbl>	 list5	=	new ArrayList();
			ArrayList<RetServiceDrugsItemTbl>	 list6	=	new ArrayList();
			ArrayList<EpisodeServiceRenderedTbl>	 list7	=	new ArrayList();
			ArrayList<PatientPaymentApportionmentTbl>	 list8	=	new ArrayList();
			ArrayList<EpisodeServiceRenderedTbl> finalList	=	new ArrayList();
			Hashtable<String, ArrayList>	ht	=	new Hashtable<String, ArrayList>();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
						
				session.beginTransaction();
				//opd 
				Double totalAmt = 0.00;	
				StringBuffer queryBuf1  	= 	new StringBuffer("from EpisodeServiceRenderedTbl ep where ep.invoiceSpNo is not null and ep.authorizeDate is null and ep.episodeDetailsTbl.episodeType in ('diag','emg','hlck','opd','proc') " +
						"and  ep.serviceRenderedId in(select pay.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl pay");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" where pay.generatedDate >= '"+sdf.format(fromDate)+"' and pay.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list1 = (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(queryBuf1.toString()).list();
				for(EpisodeServiceRenderedTbl bean:list1){
					if(bean.getServicePrice()!=0){
						EpisodeServiceRenderedTbl ep	=	new EpisodeServiceRenderedTbl();
						ep	=	bean;
						totalAmt	=	totalAmt +	(bean.getServicePrice()*ep.getQuantity());
						ep.setPrice(bean.getServicePrice()*bean.getQuantity());
						if(bean.getInvoiceSpNo()!=null){
							ep.setInvoiceNo(bean.getInvoiceSpNo().substring(5));
						}else{
							ep.setInvoiceNo("");
						}
						if(bean.getGeneratedDate()!=null){
							ep.setReceiptDate(sdf.format(bean.getGeneratedDate()));
						}else{
							ep.setReceiptDate("");
						}
						finalList.add(ep);
					}
				}
				
				//authorize items
				StringBuffer queryBuf7  	= 	new StringBuffer("from EpisodeServiceRenderedTbl ep where ep.invoiceSpNo is not null  and ep.episodeDetailsTbl.episodeType in ('diag','emg','hlck','opd','proc') " +
						"and ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf7.append(" ep.authorizeDate >= '"+sdf.format(fromDate)+"' and ep.authorizeDate < '"+sdf.format(tDate)+"'");
				}
				list7 = (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(queryBuf7.toString()).list();
				for(EpisodeServiceRenderedTbl bean:list7){
					if(bean.getServicePrice()!=0){
						EpisodeServiceRenderedTbl ep	=	 new EpisodeServiceRenderedTbl();
						ep=bean;
						totalAmt	=	totalAmt +	(bean.getServicePrice()*bean.getQuantity());
						ep.setPrice(bean.getServicePrice()*bean.getQuantity());
						if(bean.getInvoiceSpNo()!=null){
							ep.setInvoiceNo(bean.getInvoiceSpNo().substring(5));
						}else{
							ep.setInvoiceNo("");
						}
						ep.setReceiptDate(sdf.format(bean.getAuthorizeDate()));
						finalList.add(ep);
					}
				}
				
				//ipd self
				StringBuffer queryBuf2  	= 	new StringBuffer("from EpisodeServiceRenderedTbl ep where ep.invoiceSpNo is not null  and ep.episodeDetailsTbl.episodeType in ('ipd','dac') and ep.episodeDetailsTbl.episodeId not in (select app.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl app) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf2.append(" where f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list2 = (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(queryBuf2.toString()).list();
				
				for(EpisodeServiceRenderedTbl bean:list2){
					Date invoiceDate=(Date)session.createQuery("select fi.generatedDate from FinancialDischargeTbl fi where fi.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and fi.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					if(bean.getServicePrice()!=0){
						EpisodeServiceRenderedTbl ep	=	new EpisodeServiceRenderedTbl();
						ep	=	bean;
						Double luxuryTax	=	0.0;
						if(bean.getLuxuryTaxAmount()!=null){
							luxuryTax	=	bean.getLuxuryTaxAmount();
						}
						Double price	=	(bean.getServicePrice()*bean.getConfirmedQty())-luxuryTax;
						totalAmt		=	totalAmt +	price;
						ep.setPrice(price);
						if(bean.getInvoiceSpNo()!=null){
							ep.setInvoiceNo(bean.getInvoiceSpNo().substring(5));
						}else{
							ep.setInvoiceNo("");
						}
						if(invoiceDate!=null){
							ep.setReceiptDate(sdf.format(invoiceDate));
						}else{
							ep.setReceiptDate("");
						}
						finalList.add(ep);
					}
				}
				
				//ipd corporate
				StringBuffer queryBuf8  	= 	new StringBuffer("from PatientPaymentApportionmentTbl pat where pat.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf8.append(" where f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list8 = (ArrayList<PatientPaymentApportionmentTbl>)session.createQuery(queryBuf8.toString()).list();
				for(PatientPaymentApportionmentTbl bean:list8){
					if(bean.getEpisodeServiceRenderedTbl()!=null){
						Date invoiceDate=(Date)session.createQuery("select fi.generatedDate from FinancialDischargeTbl fi where fi.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and fi.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
						
						EpisodeServiceRenderedTbl patEp	=	new EpisodeServiceRenderedTbl();
						Double netAmount	=	bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getConfirmedQty();
						Double percentage	=	(bean.getPatientContribution()/netAmount);
						Double patLuxuryAmt	=	0.00;
						if(bean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
							 patLuxuryAmt	=	bean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage;
						}
						
						EpisodeServiceRenderedTbl payerEp	=	new EpisodeServiceRenderedTbl();
						Double netAmount1		=	bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getQuantity();
						Double percentage1		=	(bean.getTpa1Contribution()/netAmount1);
						Double payerLuxuryAmt	=	0.00;
						if(bean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
							payerLuxuryAmt	=	bean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage1;
						}
						
						if(bean.getPatientContribution()!=null && bean.getPatientContribution()>0){
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){
								patEp.setMasterMaterialGroupSpTbl(bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								patEp.setMsMatServiceHeaderSpTbl(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null ){
								patEp.setPatientDetailsTbl(bean.getEpisodeServiceRenderedTbl().getPatientDetailsTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null ){
								patEp.setEpisodeDetailsTbl(bean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
								patEp.setEmpDetailsTblOnBehalfOrderBy(bean.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy());
							}
							
							patEp.setPrice(bean.getPatientContribution()-patLuxuryAmt);
							if(bean.getEpisodeServiceRenderedTbl().getInvoiceSpNo()!=null){
								patEp.setInvoiceNo(bean.getEpisodeServiceRenderedTbl().getInvoiceSpNo().substring(5));
							}else{
								patEp.setInvoiceNo("");
							}
							if(invoiceDate!=null){
								patEp.setReceiptDate(sdf.format(invoiceDate));
							}else{
								patEp.setReceiptDate("");
							}
							finalList.add(patEp);
						}
						if(bean.getTpa1Contribution()!=null && bean.getTpa1Contribution()>0){
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){
								payerEp.setMasterMaterialGroupSpTbl(bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								payerEp.setMsMatServiceHeaderSpTbl(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null ){
								payerEp.setPatientDetailsTbl(bean.getEpisodeServiceRenderedTbl().getPatientDetailsTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null ){
								payerEp.setEpisodeDetailsTbl(bean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl());
							}
							if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
								payerEp.setEmpDetailsTblOnBehalfOrderBy(bean.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy());
							}
							
							payerEp.setPrice(bean.getTpa1Contribution()-payerLuxuryAmt);
							if(bean.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
								payerEp.setInvoiceNo(bean.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo().substring(5));
							}else{
								payerEp.setInvoiceNo("");
							}
							if(invoiceDate!=null){
								payerEp.setReceiptDate(sdf.format(invoiceDate));
							}else{
								payerEp.setReceiptDate("");
							}
							finalList.add(payerEp);
						}
					}
				}
				
				//patient registraction
				StringBuffer queryBuf3  	= 	new StringBuffer("from PatientDetailsTbl p where p.registrationFee is not null");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list3 = (ArrayList<PatientDetailsTbl>)session.createQuery(queryBuf3.toString()).list();
				for(PatientDetailsTbl pat:list3){
					if(pat.getRegistrationFee()!=null && pat.getRegistrationFee()>0){
						MasterMaterialGroupSpTbl mat	=	 new MasterMaterialGroupSpTbl();
						EpisodeServiceRenderedTbl ep	=	 new EpisodeServiceRenderedTbl();
						mat.setMaterialGroupSpId(100l);
						mat.setMaterialGroupSpDesc("Patient Registraction Fee");
						totalAmt	=	totalAmt +	pat.getRegistrationFee();
						ep.setPatientDetailsTbl(pat);
						ep.setPrice(pat.getRegistrationFee());
						ep.setMasterMaterialGroupSpTbl(mat);
						if(pat.getInvoiceNo()!=null){
							ep.setInvoiceNo(pat.getInvoiceNo().substring(5));
						}else{
							ep.setInvoiceNo("");
						}
						if(pat.getGeneratedDate()!=null){
							ep.setReceiptDate(sdf.format(pat.getGeneratedDate()));
						}else{
							ep.setReceiptDate("");
						}
						finalList.add(ep);
					}
				}
				StringBuffer queryBuf4  	= 	new StringBuffer("from PharStockIssueHeaderTbl ph ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf4.append(" where ph.generatedDate >= '"+sdf.format(fromDate)+"' and ph.generatedDate < '"+sdf.format(tDate)+"' and (ph.customerType in ('retail','opd')) ");
				}
				list4 = (ArrayList<PharStockIssueHeaderTbl>)session.createQuery(queryBuf4.toString()).list();
				for(PharStockIssueHeaderTbl ph:list4){
					if(ph.getTotalAmount()>0){
						EpisodeServiceRenderedTbl ep	= new EpisodeServiceRenderedTbl();
						MasterMaterialGroupSpTbl mat	= new MasterMaterialGroupSpTbl();
						mat.setMaterialGroupSpId(166l);//166
						ep.setMasterMaterialGroupSpTbl(mat);
						PatientDetailsTbl	pat	= new PatientDetailsTbl();	 
						EpisodeDetailsTbl   epi	= new EpisodeDetailsTbl();
						if(ph.getPatientDetailsTbl()!=null && !ph.getPatientDetailsTbl().equals("")){
							pat.setPatientId(ph.getPatientDetailsTbl().getPatientId());
							ep.setPatientDetailsTbl(pat);
						}
						if(ph.getEpisodeDetailsTbl()!=null && !ph.getEpisodeDetailsTbl().equals("")){
							epi.setEpisodeId(ph.getEpisodeDetailsTbl().getEpisodeId());
							ep.setEpisodeDetailsTbl(epi);
						}
						Double vatAmt	=	0.00;
						if(ph.getVatAmount()!=null && ph.getVatAmount()>0){
							vatAmt	=	ph.getVatAmount();
						}
						if(ph.getTotalAmount()!=null && ph.getTotalAmount()>0){
							ep.setPrice(ph.getTotalAmount()-vatAmt);
						}
						if(ph.getInvoiceNo()!=null && !ph.getInvoiceNo().equals("")){
							ep.setInvoiceNo(ph.getInvoiceNo());
						}else{
							ep.setInvoiceNo("");
						}
						if(ph.getGeneratedDate()!=null){
							ep.setReceiptDate(sdf.format(ph.getGeneratedDate()));
						}else{
							ep.setReceiptDate("");
						}
						finalList.add(ep);
					}
				}
				
				StringBuffer queryBuf5	=	 new StringBuffer("from RefundHeaderTbl f ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf5.append(" where f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list5	=	(ArrayList<RefundHeaderTbl>)session.createQuery(queryBuf5.toString()).list();
				for(RefundHeaderTbl bean : list5){
					if(bean.getPatientPaymentHeaderTbl()!=null){
						PatientPaymentHeaderTbl pat	=bean.getPatientPaymentHeaderTbl();
						
						ArrayList<PaymentServiceDetailsTbl> servList=(ArrayList<PaymentServiceDetailsTbl>)session.createQuery("from PaymentServiceDetailsTbl pay where pay.patientPaymentHeaderTbl.billNo='"+pat.getBillNo()+"'").list();
						for(PaymentServiceDetailsTbl serv:servList){
							
							if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getServicePrice()!=null && serv.getEpisodeServiceRenderedTbl().getServicePrice()>0){
								EpisodeServiceRenderedTbl ep	=	 new EpisodeServiceRenderedTbl();
								if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){
									ep.setMasterMaterialGroupSpTbl(serv.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl());
								}
								if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
									ep.setMsMatServiceHeaderSpTbl(serv.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl());
								}
								if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getPatientDetailsTbl()!=null ){
									ep.setPatientDetailsTbl(serv.getEpisodeServiceRenderedTbl().getPatientDetailsTbl());
								}
								if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl()!=null ){
									ep.setEpisodeDetailsTbl(serv.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl());
								}
								if(serv.getEpisodeServiceRenderedTbl()!=null && serv.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null ){
									ep.setEmpDetailsTblOnBehalfOrderBy(serv.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy());
								}
								Double temp	=	serv.getEpisodeServiceRenderedTbl().getServicePrice()*serv.getEpisodeServiceRenderedTbl().getQuantity();
								ep.setPrice(-temp);
								totalAmt	=	totalAmt +	(-(serv.getEpisodeServiceRenderedTbl().getServicePrice()*serv.getEpisodeServiceRenderedTbl().getQuantity()));
								if(bean.getCreditMemoNo()!=null){
									ep.setInvoiceNo(bean.getCreditMemoNo().substring(5));
								}else{
									ep.setInvoiceNo("");
								}
								if(bean.getGeneratedDate()!=null){
									ep.setReceiptDate(sdf.format(bean.getGeneratedDate()));
								}else{
									ep.setReceiptDate("");
								}
								finalList.add(ep);
							}
						}
						
					}
				}
				
				StringBuffer queryBuf6  	= 	new StringBuffer("from RetServiceDrugsItemTbl ret");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf6.append(" where ret.returnedServiceDrugsHeaderTbl.generatedDate >= '"+sdf.format(fromDate)+"' and ret.returnedServiceDrugsHeaderTbl.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list6 = (ArrayList<RetServiceDrugsItemTbl>)session.createQuery(queryBuf6.toString()).list();
				for(RetServiceDrugsItemTbl ret:list6){
						if(ret.getUnitPrice()!=null && ret.getUnitPrice()>0){
							EpisodeServiceRenderedTbl ep	=	 new EpisodeServiceRenderedTbl();
							Double vatAmnt	=	0.0;
							if(ret.getVatAmount()!=null){
								vatAmnt	=	ret.getVatAmount();
							}
							totalAmt	=	totalAmt +	(-((ret.getUnitPrice()*ret.getReturnedQuantity())-vatAmnt));
							MasterMaterialGroupSpTbl mat	= new MasterMaterialGroupSpTbl();
							mat.setMaterialGroupSpId(166l);
							ep.setMasterMaterialGroupSpTbl(mat);
							if(ret.getMsMatServiceHeaderSpTbl()!=null){
								ep.setMsMatServiceHeaderSpTbl(ret.getMsMatServiceHeaderSpTbl());
							}
							if(ret.getReturnedServiceDrugsHeaderTbl()!=null){
								if(ret.getReturnedServiceDrugsHeaderTbl()!=null){
									ret.getReturnedServiceDrugsHeaderTbl().setPatientDetailsTbl(ret.getReturnedServiceDrugsHeaderTbl().getPatientDetailsTbl());
								}
								if(ret.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl()!=null){
									ret.getReturnedServiceDrugsHeaderTbl().setEpisodeDetailsTbl(ret.getReturnedServiceDrugsHeaderTbl().getEpisodeDetailsTbl());
								}
							}
							Float temp=	(ret.getUnitPrice()*ret.getReturnedQuantity());
							Double temp1	=	Double.parseDouble(temp.toString())-vatAmnt;
							ep.setPrice(-temp1);
							if(ret.getReturnedServiceDrugsHeaderTbl()!=null && ret.getReturnedServiceDrugsHeaderTbl().getCancellationId()!=null){
								ep.setInvoiceNo(ret.getReturnedServiceDrugsHeaderTbl().getCancellationId());
							}else{
								ep.setInvoiceNo("");
							}
							if(ret.getReturnedServiceDrugsHeaderTbl()!=null && ret.getReturnedServiceDrugsHeaderTbl().getGeneratedDate()!=null){
								ep.setReceiptDate(sdf.format(ret.getReturnedServiceDrugsHeaderTbl().getGeneratedDate()));
							}else{
								ep.setReceiptDate("");
							}
							finalList.add(ep);
						}
				}
				
				for(EpisodeServiceRenderedTbl bean:finalList){
					if(ht.containsKey(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
						ArrayList<EpisodeServiceRenderedTbl> temp	=	ht.get(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						temp.add(bean);
						ht.remove(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						ht.put(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), temp);
					}else{
						ArrayList<EpisodeServiceRenderedTbl> temp	=	new ArrayList();
						temp.add(bean);
						ht.put(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), temp);
					}
				}
				list.add(ht);
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		//serviceWiseReport modified by-- pallavi
		public ArrayList serviceWiseReport(Date fromDate,Date toDate){
			
			ArrayList finalList	=	 new ArrayList ();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(FUN_SER_WSE_NEW('"+S1+"','"+S2+"'))");
					finalList	=	(ArrayList)query.list();
					
				}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
	         if(session.isOpen()){session.close();}               
			}
			return finalList;
		}
		//End of serviceWiseReport modified by-- pallavi
	
		//serviceWiseSumReport-- sudhakar
		public ArrayList serviceWiseSumReport(Date fromDate,Date toDate){
			
			ArrayList list	=	new ArrayList();
			ArrayList<PaymentServiceDetailsTbl> list1	=	new ArrayList();
			ArrayList<PaymentServiceDetailsTbl> list2	=	new ArrayList();
			ArrayList<PatientPaymentHeaderTbl> list3	=	new ArrayList();
			ArrayList<PatientPaymentApportionmentTbl> list4	=	new ArrayList();
			ArrayList<PatientPaymentApportionmentTbl> list5	=	new ArrayList();
			ArrayList<EpisodeServiceRenderedTbl> finalList	=	new ArrayList();
			Hashtable<String, ServiceWiseSumVO>	ht	=	new Hashtable<String, ServiceWiseSumVO>();
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{
							
				session.beginTransaction();
				//opd self list
				StringBuffer queryBuf1  	= 	new StringBuffer("from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo like 'OPCS%'");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list1 = (ArrayList<PaymentServiceDetailsTbl>)session.createQuery(queryBuf1.toString()).list();
				for(PaymentServiceDetailsTbl bean:list1){
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					ep.setPrice(bean.getPayAmount());
					finalList.add(ep);
				}
				//opd corporate list
				StringBuffer queryBuf2  	= 	new StringBuffer("from PaymentServiceDetailsTbl p where p.patientPaymentHeaderTbl.billNo " +
											"like 'OPCR%' and  p.patientPaymentHeaderTbl.billNo in (select c.paymentDetailsTbl.receiptId " +
											"from CorporatePaymentTbl c ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf2.append(" where date(c.generateDate) >= '"+sdf.format(fromDate)+"' and date(c.generateDate) < '"+sdf.format(tDate)+"'");
				}
				queryBuf2.append(")");
				list2 = (ArrayList<PaymentServiceDetailsTbl>)session.createQuery(queryBuf2.toString()).list();
				for(PaymentServiceDetailsTbl bean:list2){
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					ep.setPrice(bean.getPayAmount());
					finalList.add(ep);
				}
				
				//ipd self patients
				StringBuffer queryBuf3  	= 	new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId " +
											"not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac') ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				list3 = (ArrayList<PatientPaymentHeaderTbl>)session.createQuery(queryBuf3.toString()).list();
				for(PatientPaymentHeaderTbl bean:list3){
					ArrayList<EpisodeServiceRenderedTbl>	subList=null;
					ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
					if(ipPackHdrList!=null && ipPackHdrList.size()>0){
						subList=util.getTotalIpdPackageService(ipPackHdrList);
					}else{
						subList=(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").list();
					}
					for(EpisodeServiceRenderedTbl epBean:subList){
						Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+epBean.getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							epBean.setDisByService(disAmtByService);
						}else{
							epBean.setDisByService(0.00);
						}
						epBean.setPrice(epBean.getServicePrice()*epBean.getConfirmedQty());
						finalList.add(epBean);
					}
				}
				
				//ipd corporate patient(self contribution)
				StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf4.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				queryBuf4.append(")");
				list4 = (ArrayList<PatientPaymentApportionmentTbl>)session.createQuery(queryBuf4.toString()).list();
					for(PatientPaymentApportionmentTbl bean:list4){
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					if(bean!=null){
						ep.setPrice(bean.getPatientContribution());//service wise patient contribution 
					}
					finalList.add(ep);
				}
				
				//ipd corporate patient(payer contribution)
				StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf5.append(" where date(c.generateDate) >= '"+sdf.format(fromDate)+"' and date(c.generateDate) < '"+sdf.format(tDate)+"'");
				}
				queryBuf5.append(")");
				list5 = (ArrayList<PatientPaymentApportionmentTbl>)session.createQuery(queryBuf5.toString()).list();
				for(PatientPaymentApportionmentTbl bean:list5){
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
					if(disAmtByService!=null){
						ep.setDisByService(disAmtByService);
					}else{
						ep.setDisByService(0.00);
					}
					if(bean!=null){
						ep.setPrice(bean.getTpa1Contribution());//service wise payer contribution
					}
					finalList.add(ep);
				}
				
				for(EpisodeServiceRenderedTbl bean:finalList){
					if(ht.containsKey(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
						ServiceWiseSumVO vo	=	ht.get(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						Integer	qty		=	vo.getQuantity()+1;
						Double finalAmt	=	vo.getFinalBillAmt() + bean.getPrice();
						Double dicount	=	vo.getDiscount()+bean.getDisByService();
						if(bean.getDeleteFlag()!=1){
							Double refund	=	vo.getRefund()+bean.getPrice();
							vo.setRefund(refund);
						}
						vo.setQuantity(qty);
						vo.setFinalBillAmt(finalAmt);
						vo.setDiscount(dicount);
						ht.remove(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						ht.put(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), vo);
					}else{
						ServiceWiseSumVO  vo	=	new ServiceWiseSumVO();
						if(bean.getMasterMaterialGroupSpTbl()!=null){
							vo.setDeptCode(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
							vo.setDeptName(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						}
						if(bean.getMasterDepartmentTbl()!=null){
							vo.setSubDeptCode(bean.getMasterDepartmentTbl().getDepartmentCode());
							vo.setSubDeptName(bean.getMasterDepartmentTbl().getDepartmentDesc());
						}
						if(bean.getMsMatServiceHeaderSpTbl()!=null){
							vo.setServiceCode(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							vo.setServiceName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						vo.setQuantity(1);
						vo.setFinalBillAmt(bean.getPrice());
						vo.setDiscount(bean.getDisByService());
						if(bean.getDeleteFlag()!=1){
							vo.setRefund(bean.getPrice());
						}else{
							vo.setRefund(0.00);
						}
						ht.put(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), vo);
					}
				}
				list.add(ht);
				
				//session.getTransaction().commit();
			}catch(Exception e){
				//session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}
			}
			return list;
		}
		//doctorsWiseOutPatientsSum report-- pallavi
		public ArrayList doctorsWiseOutPatientsSum(Date fromDate,Date toDate){
			
			ArrayList finalList	=	 new ArrayList ();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(DOC_WISE_OUTPATIENTS_REPORT('"+S1+"','"+S2+"'))");
					
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}               
			}
			return finalList;
			}
		
	public ArrayList doctorsWiseDailyRevenueSum(Date fromDate,Date toDate){
		
		ArrayList<PaymentServiceDetailsTbl> list	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<PaymentServiceDetailsTbl> serList	=	new ArrayList<PaymentServiceDetailsTbl>();
		ArrayList<DoctorWiseDailyRevenueVO> finList	=	new ArrayList<DoctorWiseDailyRevenueVO>();
		SimpleDateFormat dateFrmt					=	new SimpleDateFormat("dd/MM/yyyy");
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
	
			//For OP Cash
			StringBuffer queryBuf		=	new StringBuffer("from PaymentServiceDetailsTbl p where  p.patientPaymentHeaderTbl.billNo like 'OPCS%' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList<PaymentServiceDetailsTbl>) qry.list();
			for(PaymentServiceDetailsTbl bean : list){
				serList.add(bean);
			}
			
			//For OP Credit
			StringBuffer queryBufCr  		= 	new StringBuffer("from PaymentServiceDetailsTbl ps where " +
												" ps.patientPaymentHeaderTbl.billNo in ( select paymentDetailsTbl.receiptId from CorporatePaymentTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufCr.append(" where date(p.generateDate) >= '"+sdf.format(fromDate)+"' and date(p.generateDate) < '"+sdf.format(tDate)+"'");
			}
			queryBufCr.append(")");
			List<PaymentServiceDetailsTbl> opCreditlist=session.createQuery(queryBufCr.toString()).list();
			for(PaymentServiceDetailsTbl p:opCreditlist){
				serList.add(p);
			}
			ArrayList<EpisodeServiceRenderedTbl> eSerList=new ArrayList<EpisodeServiceRenderedTbl>();
			for(PaymentServiceDetailsTbl ep:serList){
				EpisodeServiceRenderedTbl eps=ep.getEpisodeServiceRenderedTbl();
				Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
				if(disAmtByService!=null){
					eps.setDisByService(disAmtByService);
				}else{
					eps.setDisByService(0.00);
				}
				eps.setReceiptId(ep.getPatientPaymentHeaderTbl().getBillNo());
				eps.setReceiptDate(dateFrmt.format(ep.getPatientPaymentHeaderTbl().getGeneratedDate()));
				eSerList.add(eps);
			}
			//For IPD and DAYCare
			
			//ipd self patients
			StringBuffer queryBuf3  	= 	new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId " +
										"not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			List<PatientPaymentHeaderTbl> list3 = session.createQuery(queryBuf3.toString()).list();
			for(PatientPaymentHeaderTbl bean:list3){
				List<EpisodeServiceRenderedTbl>	subList=null;
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					subList=util.getTotalIpdPackageService(ipPackHdrList);
				}else{
					subList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.deleteFlag=1").list();
				}
				for(EpisodeServiceRenderedTbl epBean:subList){
					if(epBean.getEmpDetailsTblOnBehalfOrderBy()!=null){
							epBean.setReceiptId(bean.getBillNo());
							epBean.setReceiptDate(dateFrmt.format(bean.getGeneratedDate()));
							eSerList.add(epBean);
					}
				}
			}
			
			//ipd corporate patient(self contribution)
			StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf4.append(")");
			List<PatientPaymentApportionmentTbl> list4 = session.createQuery(queryBuf4.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list4){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").setMaxResults(1).uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getPatientContribution());//service wise patient contribution 
					eSerList.add(ep);
			}
			
			//ipd corporate patient(payer contribution)
			StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where  pa.episodeServiceRenderedTbl.deleteFlag=1 and pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" where date(c.generateDate) >= '"+sdf.format(fromDate)+"' and date(c.generateDate) < '"+sdf.format(tDate)+"'");
			}
			queryBuf5.append(")");
			List<PatientPaymentApportionmentTbl> list5 =session.createQuery(queryBuf5.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list5){
					String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
					EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
					if(billNo!=null){
						ep.setReceiptId(billNo);
					}else{
						ep.setReceiptId("");
					}
					ep.setPrice(bean.getTpa1Contribution());//service wise payer contribution
					eSerList.add(ep);
			}
			
			Hashtable<Long,DoctorWiseDailyRevenueVO > ht	=	new Hashtable<Long, DoctorWiseDailyRevenueVO>();
			for(EpisodeServiceRenderedTbl opdPay	:	eSerList){
				if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null){
					if(ht.containsKey(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId())){
						DoctorWiseDailyRevenueVO dailyRev	=	new DoctorWiseDailyRevenueVO();
						dailyRev	=	ht.get(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId());
						Double disAmt		=	0.00;
						Double canAmt	=	0.00;
						Double billAmt		=	0.00;
						if(dailyRev.getBillAmnt()!=null){
							billAmt		=	dailyRev.getBillAmnt();
						}
						if(dailyRev.getDiscAmnt()!=null){
							disAmt		=	dailyRev.getDiscAmnt();
						}
						if(dailyRev.getCancAmnt()!=null){
							canAmt		=	dailyRev.getCancAmnt();
						}
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								canAmt	=	canAmt + opdPay.getServicePrice();
								dailyRev.setCancAmnt(canAmt);
							}else{
								dailyRev.setCancAmnt(canAmt);
							}
						}else{
							if(opdPay.getServicePrice()!=null ){
								billAmt	=	billAmt + opdPay.getServicePrice();
								dailyRev.setBillAmnt(billAmt);
							}else{
								dailyRev.setBillAmnt(billAmt);
							}
						}
						if(dailyRev.getDiscAmnt()!=null){
							disAmt	=	disAmt	+ opdPay.getDisByService();
							dailyRev.setDiscAmnt(disAmt);
						}else{
							dailyRev.setDiscAmnt(disAmt);
						}
						ht.remove(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId());
						ht.put(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), dailyRev);
					}else{
						DoctorWiseDailyRevenueVO dailyRev	=	new DoctorWiseDailyRevenueVO();
						String docName	= util.getDoctorFullName(opdPay.getEmpDetailsTblOnBehalfOrderBy());
						
						dailyRev.setDoctorId(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId().toString());
						dailyRev.setDoctorName(docName);
						if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null && opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
							dailyRev.setSpeciality(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc());
						}
						if(opdPay.getEmpDetailsTblOnBehalfOrderBy()!=null && opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
							dailyRev.setSpecialityCode(opdPay.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentCode());
						}
						if(opdPay.getDeleteFlag()==(byte)0){
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setCancAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setCancAmnt(0.0);
							}
							dailyRev.setBillAmnt(0.0);
						}else{
							if(opdPay.getServicePrice()!=null ){
								dailyRev.setBillAmnt(opdPay.getServicePrice());
							}else{
								dailyRev.setBillAmnt(0.0);
							}
							dailyRev.setCancAmnt(0.0);
						}
						dailyRev.setDiscAmnt(opdPay.getDisByService());
						ht.put(opdPay.getEmpDetailsTblOnBehalfOrderBy().getEmployeeId(), dailyRev);
					}
				}
			}//end of for loop
			finList.addAll(ht.values());
			}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finList;
	}	
		
	//Start of Anil Methods
	
	public ArrayList getSpecialityWiseRevenueSummaryReport(Date fromDate,Date toDate){
		ArrayList<SpecialityWiseSummaryVO> list=null;
		ArrayList<PaymentServiceDetailsTbl> serList=new ArrayList<PaymentServiceDetailsTbl>();
		Session session=null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			//For OP Cash
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentServiceDetailsTbl p where patientPaymentHeaderTbl.billNo like 'OPCS%' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			
			List<PaymentServiceDetailsTbl> opCashlist=session.createQuery(queryBuf.toString()).list();
			for(PaymentServiceDetailsTbl p:opCashlist){
				serList.add(p);
			}
			
			//For OP Credit
			StringBuffer queryBufCr  		= 	new StringBuffer("from PaymentServiceDetailsTbl  where patientPaymentHeaderTbl.billNo in ( select paymentDetailsTbl.receiptId from CorporatePaymentTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufCr.append(" where date(p.generateDate) >= '"+sdf.format(fromDate)+"' and date(p.generateDate) < '"+sdf.format(tDate)+"'");
			}
			queryBufCr.append(")");
			List<PaymentServiceDetailsTbl> opCreditlist=session.createQuery(queryBufCr.toString()).list();
			for(PaymentServiceDetailsTbl p:opCreditlist){
				serList.add(p);
			}
			//OP Grouping
			Hashtable<String, SpecialityWiseSummaryVO> opht=new Hashtable<String, SpecialityWiseSummaryVO>();
			for(PaymentServiceDetailsTbl sp:serList){
				if(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){
					SpecialityWiseSummaryVO oldOpSum=opht.get(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					if(oldOpSum!=null){	
						SpecialityWiseSummaryVO opSum=new SpecialityWiseSummaryVO();
						opSum.setServiceGroupName(oldOpSum.getServiceGroupName());
						opSum.setServiceGroupCode(oldOpSum.getServiceGroupCode());
						if(sp.getEpisodeServiceRenderedTbl().getDeleteFlag()==1){
							double billAmt=sp.getEpisodeServiceRenderedTbl().getServicePrice()*sp.getEpisodeServiceRenderedTbl().getQuantity();
							opSum.setOpBillAmt(oldOpSum.getOpBillAmt()+billAmt);
						}else{
							double cancelAmt=oldOpSum.getOpCancelledAmount()+(sp.getEpisodeServiceRenderedTbl().getServicePrice()*sp.getEpisodeServiceRenderedTbl().getQuantity());
							opSum.setOpCancelledAmount(cancelAmt);
						}
						Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+sp.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							double discAmt=oldOpSum.getOpDiscountAmount()+disAmtByService;
							opSum.setOpDiscountAmount(discAmt);
						}else{
							opSum.setOpDiscountAmount(oldOpSum.getOpDiscountAmount());
						}
						ArrayList countList=oldOpSum.getOpBillCountList();
						if(!countList.contains(sp.getPatientPaymentHeaderTbl().getBillNo())){
							countList.add(sp.getPatientPaymentHeaderTbl().getBillNo());
						}
						opSum.setOpBillCountList(countList);
						opht.put(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(), opSum);
					}else{
						SpecialityWiseSummaryVO opSum=new SpecialityWiseSummaryVO();
						opSum.setServiceGroupName(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						opSum.setServiceGroupCode(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						if(sp.getEpisodeServiceRenderedTbl().getDeleteFlag()==1){
							opSum.setOpBillAmt(sp.getEpisodeServiceRenderedTbl().getServicePrice()*sp.getEpisodeServiceRenderedTbl().getQuantity());
						}else{
							opSum.setOpCancelledAmount(sp.getEpisodeServiceRenderedTbl().getServicePrice()*sp.getEpisodeServiceRenderedTbl().getQuantity());
						}
						Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+sp.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							opSum.setOpDiscountAmount(disAmtByService);
						}else{
							opSum.setOpDiscountAmount(0.00);
						}
						ArrayList opBillCount=new ArrayList();
						opBillCount.add(sp.getPatientPaymentHeaderTbl().getBillNo());
						opSum.setOpBillCountList(opBillCount);
						opht.put(sp.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(), opSum);
					}
				}
			}
			ArrayList<EpisodeServiceRenderedTbl> finalList=new ArrayList<EpisodeServiceRenderedTbl>();
			//ipd self patients
			StringBuffer queryBuf3  	= 	new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId " +
										"not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			List<PatientPaymentHeaderTbl> list3 = session.createQuery(queryBuf3.toString()).list();
			for(PatientPaymentHeaderTbl bean:list3){
				List<EpisodeServiceRenderedTbl>	subList=null;
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					subList=util.getTotalIpdPackageService(ipPackHdrList);
				}else{
					subList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").list();
				}
				for(EpisodeServiceRenderedTbl epBean:subList){
					epBean.setReceiptId(bean.getBillNo());
					epBean.setPrice(epBean.getServicePrice()*epBean.getConfirmedQty());
					finalList.add(epBean);
				}
			}
			
			//ipd corporate patient(self contribution)
			StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf4.append(")");
			List<PatientPaymentApportionmentTbl> list4 = session.createQuery(queryBuf4.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list4){
				String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").setMaxResults(1).uniqueResult();
				EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
				if(billNo!=null){
					ep.setReceiptId(billNo);
				}else{
					ep.setReceiptId("");
				}
				ep.setPrice(bean.getPatientContribution());//service wise patient contribution 
				finalList.add(ep);
			}
			
			//ipd corporate patient(payer contribution)
			StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" where date(c.generateDate) >= '"+sdf.format(fromDate)+"' and date(c.generateDate) < '"+sdf.format(tDate)+"'");
			}
			queryBuf5.append(")");
			List<PatientPaymentApportionmentTbl> list5 =session.createQuery(queryBuf5.toString()).list();
			for(PatientPaymentApportionmentTbl	bean:list5){
				String billNo = (String)session.createQuery("select pay.billNo from PatientPaymentHeaderTbl pay where pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").uniqueResult();
				EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
				if(billNo!=null){
					ep.setReceiptId(billNo);
				}else{
					ep.setReceiptId("");
				}
				ep.setPrice(bean.getTpa1Contribution());//service wise payer contribution
				finalList.add(ep);
			}
			
			//IP Grouping
			Hashtable<String, SpecialityWiseSummaryVO> ipht=new Hashtable<String, SpecialityWiseSummaryVO>();
			for(EpisodeServiceRenderedTbl sp:finalList){
				if(sp.getMasterMaterialGroupSpTbl()!=null){
					SpecialityWiseSummaryVO oldIpSum=ipht.get(sp.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					if(oldIpSum!=null){
						SpecialityWiseSummaryVO ipSum=new SpecialityWiseSummaryVO();
						ipSum.setServiceGroupName(oldIpSum.getServiceGroupName());
						ipSum.setServiceGroupCode(oldIpSum.getServiceGroupCode());
						if(sp.getDeleteFlag()==1){
							double billAmt=oldIpSum.getOpBillAmt()+(sp.getServicePrice()*sp.getConfirmedQty());
							ipSum.setIpBillAmt(billAmt);
						}else{
							double cancelAmt=oldIpSum.getOpCancelledAmount()+(sp.getServicePrice()*sp.getConfirmedQty());
							ipSum.setIpCancelledAmount(cancelAmt);
						}
						
						Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+sp.getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							double discAmt=oldIpSum.getOpDiscountAmount()+disAmtByService;
							ipSum.setIpDiscountAmount(discAmt);
						}else{
							ipSum.setIpDiscountAmount(oldIpSum.getOpDiscountAmount());
						}
						ArrayList countList=oldIpSum.getIpBillCountList();
						if(!countList.contains(sp.getReceiptId())){
							countList.add(sp.getReceiptId());
						}
						ipSum.setIpBillCountList(countList);
						ipht.put(sp.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(), ipSum);
					}else{
						SpecialityWiseSummaryVO ipSum=new SpecialityWiseSummaryVO();
						ipSum.setServiceGroupName(sp.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						ipSum.setServiceGroupCode(sp.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						if(sp.getDeleteFlag()==1){
							ipSum.setIpBillAmt(sp.getServicePrice()*sp.getConfirmedQty());
						}else{
							ipSum.setIpCancelledAmount(sp.getServicePrice()*sp.getConfirmedQty());
						}
						Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+sp.getServiceRenderedId()+"'").uniqueResult();
						if(disAmtByService!=null){
							ipSum.setIpDiscountAmount(disAmtByService);
						}else{
							ipSum.setIpDiscountAmount(0.00);
						}
						ArrayList ipBillCount=new ArrayList();
						ipBillCount.add(sp.getReceiptId());
						ipSum.setIpBillCountList(ipBillCount);
						ipht.put(sp.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(), ipSum);
					}
				}
			}
			ArrayList<SpecialityWiseSummaryVO> spOPList=new ArrayList<SpecialityWiseSummaryVO>(opht.values());
			Hashtable<String,SpecialityWiseSummaryVO> oht=new Hashtable<String,SpecialityWiseSummaryVO>();
			for(SpecialityWiseSummaryVO sp:spOPList){
				SpecialityWiseSummaryVO ip=ipht.get(sp.getServiceGroupName());
				if(ip!=null){
					sp.setIpBillAmt(ip.getIpBillAmt());
					sp.setIpBillCountList(ip.getIpBillCountList());
					sp.setIpCancelledAmount(ip.getIpCancelledAmount());
					sp.setIpDiscountAmount(ip.getIpDiscountAmount());
				}
				oht.put(sp.getServiceGroupName(),sp);
			}
			
			ArrayList<SpecialityWiseSummaryVO> spIPList=new ArrayList<SpecialityWiseSummaryVO>(ipht.values());
			for(SpecialityWiseSummaryVO sp:spIPList){
				SpecialityWiseSummaryVO ip=oht.get(sp.getServiceGroupName());
				if(ip==null){
					oht.put(sp.getServiceGroupName(),sp);
				}
			}
			list=new ArrayList<SpecialityWiseSummaryVO>(oht.values());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList getIpCashBillReport(Date fromDate,Date toDate){
		ArrayList finalList=new ArrayList();
		Session session=null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");	
			
			session.beginTransaction();
			List<FinancialDischargeTbl> finDisList=session.createQuery("from FinancialDischargeTbl f where f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate < '"+sdf.format(tDate)+"'").list();
			IPCashBillReportVO ip= null;
			for(FinancialDischargeTbl fi:finDisList){
				ip=new IPCashBillReportVO();
				
				ip.setPatientId(fi.getPatientDetailsTbl().getPatientId());
				
				String patName = util.getPatientFullName(fi.getPatientDetailsTbl());
				ip.setPatientName(patName);
				
				ip.setEpisodeId(fi.getEpisodeDetailsTbl().getEpisodeId());
				
				ip.setAdmissionDate(sdf1.format(fi.getEpisodeDetailsTbl().getGeneratedDate()));
				
				ip.setDischargeDate(sdf1.format(fi.getGeneratedDate()));
				
				String docName="";
				
				if(fi.getEpisodeDetailsTbl()!=null && fi.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null ){
					docName = util.getDoctorFullName(fi.getEpisodeDetailsTbl().getEmpDetailsTbl());
				}
				ip.setConsDocName(docName);
				
				if(fi.getEpisodeDetailsTbl()!=null && fi.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					ip.setDepartmentName(fi.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
				}
				
				String finalBillNo=(String)session.createQuery("select p.billNo from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
				if(finalBillNo!=null){
					ip.setFinalBillNo(finalBillNo);
				}
				
				String compName=(String)session.createQuery("select p.msCustomerSpTbl.name1 from EpisodePayerPlanTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and activePayer='1'").uniqueResult();
				if(compName!=null){
					ip.setCompName(compName);
				}
				double dBillAmt=0.00;
				double dPaidAmt=0.00;
				double dDiscAmt=0.00;
				double dRefAmt=0.00;
				
				Double billAmt=null;
				List serList=session.createQuery("select count(p.episodeDetailsTbl.episodeId) from PatientPaymentApportionmentTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
				if(serList!=null && serList.size()>0){
					billAmt=(Double)session.createQuery("select sum(p.patientContribution) from PatientPaymentApportionmentTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and p.episodeServiceRenderedTbl.deleteFlag=1").uniqueResult();
					ip.setFinalBillType("CASH");
				}else{
					ip.setFinalBillType("CORPORATE");
					ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(fi.getEpisodeDetailsTbl().getEpisodeId());
					if(ipPackHdrList!=null && ipPackHdrList.size()>0){
						ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
						ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);
						double packBillAmt=0.00;
						for(EpisodeServiceRenderedTbl ep:ipPackSerList){
							packBillAmt=packBillAmt+(ep.getServicePrice()*ep.getConfirmedQty());
						}
						billAmt=packBillAmt;
					}else{
						billAmt=(Double)session.createQuery("select sum(p.servicePrice*p.confirmedQty) from EpisodeServiceRenderedTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and p.deleteFlag=1").uniqueResult();
					}
				}
				if(billAmt!=null){
					dBillAmt=billAmt;
					ip.setFinalBillAmount(billAmt);
				}
				Double paidAmount=(Double)session.createQuery("select sum(p.totalAmount) from PaymentDetailsTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
				if(paidAmount!=null){
					dPaidAmt=paidAmount;
					ip.setPaidAmount(paidAmount);
				}
				Double discAmt=(Double)session.createQuery("select sum(p.discountAmount) from DiscountServiceDetailsTbl p where p.discountHeaderTbl.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and p.episodeServiceRenderedTbl.serviceAvail=1").uniqueResult();
				if(discAmt!=null){
					dDiscAmt=discAmt;
					ip.setDiscountAmount(discAmt);
				}
				Double refAmt=(Double)session.createQuery("select sum(p.creditNoteAmount) from CreditNoteTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
				if(refAmt!=null){
					dRefAmt=refAmt;
					ip.setRefundAmount(refAmt);
				}
				double netAmount=dBillAmt-dDiscAmt;
				if(netAmount>0){
					ip.setNetBillAmount(netAmount);
				}
				double dueAmt=(netAmount+dRefAmt)-dPaidAmt;
				if(dueAmt>0){
					ip.setDueAmount(dueAmt);
				}
				ip.setUserName(fi.getGeneratedBy());
				String authBy=(String)session.createQuery("select p.authorizeBy from EpisodeServiceRenderedTbl p where p.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and p.authorizeFlag=1 group by p.authorizeBy").uniqueResult();
				if(authBy!=null){
					ip.setAuthorizeUserName(authBy);
				}
				finalList.add(ip);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	//End of Anil Methods
	//start of ramu method
	//OP Bill Due Report
	
	public ArrayList searchOPBillDueReport(Date fromDate,Date toDate){
		
		ArrayList<PaymentDetailsTbl> list	=	new ArrayList<PaymentDetailsTbl>();
		ArrayList					 list1	=	new ArrayList();
		ArrayList 					 listAuth	=	new ArrayList();
		ArrayList<OpBillDueVO>		 finalList	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//for corporate
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p  where p.receiptId like 'OPCR%' " +
											" and p.receiptId not in (select c.paymentDetailsTbl.receiptId from CorporatePaymentTbl c) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			
			list = (ArrayList<PaymentDetailsTbl>) qry.list();
			
			for(PaymentDetailsTbl pay:list){
				OpBillDueVO			vo	= new OpBillDueVO();
				Double dueAmount	=	0.00;
				Double finalAmount	=	0.00;
				Double discountAmount	=	0.00;
				Double disAmount	=	0.00;
				Double 	disSum		=	0.00;
				StringBuffer queryBuf1  		= 	new StringBuffer("select es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName, " +
													" es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc from EpisodeServiceRenderedTbl es where" +
													" es.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' " +
													" and es.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				queryBuf1.append(" group by es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName," +
								 " es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc");
				Query qry1	=	session.createQuery(queryBuf1.toString());
				list1	=	(ArrayList)qry1.list();
				
				
				StringBuffer queryBuf2	=	new StringBuffer(" select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep " +
															 " where ep.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"'" +
															 " and ep.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.activePayer=1 ");
				Query qry2	=	session.createQuery(queryBuf2.toString());
				String payerName	=	(String)qry2.uniqueResult();
				
				
				StringBuffer queryBuf3	=	new StringBuffer(" select SUM(d.totalDiscountAmount) from DiscountHeaderTbl d where d.paymentDetailsTbl.receiptId='"+pay.getReceiptId()+"'");
				disSum	=	(Double) session.createQuery(queryBuf3.toString()).uniqueResult();
				if(disSum!=null){
					disAmount	=	disSum;
				}
				
				String patName	=	"";
				if(pay!=null && pay.getPatientDetailsTbl()!=null){
					vo.setPatientId(pay.getPatientDetailsTbl().getPatientId());
					
					patName = util.getPatientFullName(pay.getPatientDetailsTbl());
				}	
					vo.setPatientName(patName);
					
					vo.setDate(pay.getGeneratedDate());
					if(list1!=null && list1.size()>0){
						Iterator i=list1.iterator();
						while(i.hasNext()){
							String docName	=	"";
							Object[] obj = (Object[])	i.next();
							if(obj[0]!=null){
								docName = obj[0].toString();
							}
							if(obj[1]!=null){
								docName = docName+" "+obj[1].toString();
							}
							vo.setDoctorName(docName);
							if(obj[2]!=null){
								vo.setSplty(obj[2].toString());
							}
						}
					}
					if(pay.getReceiptId()!=null){
						vo.setOpBillNo(pay.getReceiptId());
					}
					if(payerName!=null && !payerName.equals("")){
						vo.setPayerName(payerName);
					}
					if(pay.getTotalAmount()!=null && pay.getTotalAmount()!=0.00){
						vo.setFinalBillAmt(pay.getTotalAmount());
						finalAmount	=	pay.getTotalAmount();
					}
					if(disAmount!=null){
						vo.setDiscountAmt(disAmount);
						discountAmount	=	disAmount;
					}
					dueAmount	=	finalAmount-discountAmount;
					vo.setDueAmt(dueAmount);
					if(pay.getGeneratedBy()!=null && !pay.getGeneratedBy().equals("") ){
						vo.setUserName(pay.getGeneratedBy());
					}
					finalList.add(vo);
			}
			//for authorized
			StringBuffer queryBufAuth  		= 	new StringBuffer(" select ep.patientDetailsTbl.patientId," +
					"ep.episodeDetailsTbl.episodeId," +
					"ep.patientDetailsTbl.firstName,"+
					"ep.patientDetailsTbl.lastName,"+
					"ep.patientPaymentHeaderTbl.billNo," +
					"ep.episodeDetailsTbl.generatedTime," +
					"ep.empDetailsTblOnBehalfOrderBy.firstName,"+
					"ep.empDetailsTblOnBehalfOrderBy.lastName,"+
					"ep.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"sum(ep.servicePrice*ep.quantity) from EpisodeServiceRenderedTbl ep where ep.authorizeFlag=1 and ep.paymentFlag=1 and ep.refundFlag=0 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufAuth.append(" and ep.generatedDate >= '"+sdf.format(fromDate)+"' and ep.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBufAuth.append(" group by ep.patientDetailsTbl.patientId,ep.episodeDetailsTbl.episodeId,ep.patientDetailsTbl.firstName,ep.patientDetailsTbl.lastName,ep.patientPaymentHeaderTbl.billNo,ep.episodeDetailsTbl.generatedTime,ep.empDetailsTblOnBehalfOrderBy.firstName,ep.empDetailsTblOnBehalfOrderBy.lastName,ep.episodeDetailsTbl.masterDepartmentTbl.departmentDesc ");
			Query qryAuth = session.createQuery(queryBufAuth.toString());
			listAuth = (ArrayList) qryAuth.list();
			if(listAuth!=null && listAuth.size()>0){
				Iterator iAuth	=	listAuth.iterator();
				Double disSum = 0.00;
				String status = "";
				String payerName = "";
				Double amtReceived = 0.00;
				while(iAuth.hasNext()){
					Object[] obj	=	(Object[])iAuth.next();
					payerName = "";
					if(obj[3]!=null && obj[4]!=null){
						status = (String)session.createQuery("select billstatus from PatientPaymentHeaderTbl where billNo='"+obj[4].toString()+"' ").uniqueResult();
						if(status!=null && !status.equals("") && status.equalsIgnoreCase("closed")){
							
						}else{
							OpBillDueVO		vo1	= new OpBillDueVO();
							if(obj[0]!=null){
								vo1.setPatientId(obj[0].toString());
							}
							if(obj[1]!=null){
								vo1.setEpisodeId(obj[1].toString());
							}
							if(obj[2]!=null && obj[3]!=null){
								vo1.setPatientName(obj[2].toString()+" "+obj[3].toString());
							}
							vo1.setOpBillNo(obj[4].toString());
							if(obj[5]!=null){
								vo1.setDate((Date)obj[5]);
							}
							if(obj[6]!=null && obj[7]!=null){
								vo1.setDoctorName(obj[6].toString()+" "+obj[7].toString() );
							}
							if(obj[8]!=null){
								vo1.setSplty(obj[8].toString());
							}
							if(obj[9]!=null){
								vo1.setFinalBillAmt((Double)obj[9]);
							}else{
								vo1.setFinalBillAmt(0.00);
							}
							payerName = (String)session.createQuery("select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep where ep.episodeDetailsTbl.episodeId='"+obj[1].toString()+"' and ep.activePayer=1").uniqueResult();
							if(payerName!=null){
								vo1.setPayerName(payerName);
							}
							disSum = (Double)session.createQuery("select SUM(totalDiscountAmount) from DiscountHeaderTbl where patientPaymentHeaderTbl.billNo='"+obj[4].toString()+"' and episodeDetailsTbl.episodeId='"+obj[1].toString()+"' ").uniqueResult();
							if(disSum!=null){
								vo1.setDiscountAmt(disSum);
							}else{
								vo1.setDiscountAmt(0.00);
							}
							amtReceived = (Double)session.createQuery("select SUM(amountReceived) from PatientPaymentHeaderTbl where billNo='"+obj[4].toString()+"' and episodeDetailsTbl.episodeId='"+obj[1].toString()+"' ").uniqueResult();
							if(amtReceived!=null){
								vo1.setAmtReceived(amtReceived);
							}else{
								vo1.setAmtReceived(0.00);
							}
							Object objects[] = (Object[])session.createQuery("select authorizeBy,authorizeTime from AuthorizeHeaderTbl where patientPaymentHeaderTbl.billNo='"+obj[4].toString()+"' and episodeDetailsTbl.episodeId='"+obj[1].toString()+"' ").uniqueResult();
							if(objects!=null && objects[0]!=null){
								vo1.setUserName(objects[0].toString());
							}
							if(objects!=null && objects[1]!=null){
								vo1.setAuthorizeTime((Date)objects[1]);
							}
							vo1.setDueAmt(vo1.getFinalBillAmt()-(vo1.getDiscountAmt()+vo1.getAmtReceived()));
							finalList.add(vo1);
						}
					}
				}
			}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	//end of ramu method
	//start of shravani
	public ArrayList getOPBillRegisterReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();
		Calendar cal 	= 	Calendar.getInstance();
		cal.setTime(toDate);
		cal.add(Calendar.DAY_OF_YEAR, 1);
		Date toDate1	=	cal.getTime();	
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(FUN_OPD_BILL_REGIST_DTLS('"+sdf.format(fromDate)+"','"+sdf.format(toDate1)+"'))");
			
			
			finalList	=	(ArrayList)query.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	//start of shravani
	// Rk 27-03-2015
		public ArrayList getCancelledBillRegisterReport(Date fromDate,Date toDate){
			
			ArrayList finalList	=	 new ArrayList ();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(FUN_OP_BIL_REGST_CANCEL_DTLS('"+S1+"','"+S2+"'))");

				
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				finalList	=	(ArrayList)query.list();
			}}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
	         if(session.isOpen()){session.close();}               
			}
			return finalList;
			}
	//Payer Wise Revenue and Outstanding Report-Sandeep
	public ArrayList getPayerWiseRevAndOutStanding(Date fromDate,Date toDate){
		ArrayList list1	= new ArrayList();
		ArrayList list2	= new ArrayList();
		ArrayList list3	= new ArrayList();
		ArrayList list4	= new ArrayList();
		ArrayList finalList	= new ArrayList();
		Session session	= null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		session = HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select ed.empDetailsTbl.employeeId,ep.msCustomerSpTbl.customerSpCode,ed.masterDepartmentTbl.departmentDesc,ep.msCustomerSpTbl.name1 " +
					" from EpisodeDetailsTbl ed,EpisodePayerPlanTbl ep where " +
					"ed.episodeId=ep.episodeDetailsTbl.episodeId" +
					" and ep.msCustomerSpTbl.customerSpCode!='0110000006' " +
					"and ep.activePayer='1' and ed.empDetailsTbl.employeeId is not null group by" +
					" ed.empDetailsTbl.employeeId,ep.msCustomerSpTbl.customerSpCode,ed.masterDepartmentTbl.departmentDesc,ep.msCustomerSpTbl.name1");
			List<Object[]> docList = session.createQuery(queryBuf.toString()).list();
			for(Object[] obj : docList){
				String docId = "";
				String custSpCode = "";
				String payerName = "";
				String deptDesc = "";
				Double finalAmt	=0.00;
				Double patientAmt=0.00;
				Double selftDisAmt=0.00;
				Double payerAmt	=0.00;
				Double payerDisAmt=0.00;
				Integer dischrageCount=0;
				if(obj[0]!=null && obj[1]!=null && obj[2]!=null && obj[3]!=null){
					docId = obj[0].toString();
					custSpCode = obj[1].toString();
					deptDesc = obj[2].toString();
					payerName = obj[3].toString();
					StringBuffer queryBuf2 = new StringBuffer("select ed.patientDetailsTbl.patientId,ed.episodeId from " +
											" EpisodePayerPlanTbl ep, EpisodeDetailsTbl ed where ed.episodeType in ('ipd','dac') and" +
											" ed.episodeId = ep.episodeDetailsTbl.episodeId and " +
											"ep.msCustomerSpTbl.customerSpCode='"+custSpCode+"' and " +
											"ed.empDetailsTbl.employeeId='"+docId+"'");
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf2.append(" and ed.generatedDate >= '"+sdf.format(fromDate)+"' and ed.generatedDate < '"+sdf.format(tDate)+"'");
					}
					List<Object[]> payerList = session.createQuery(queryBuf2.toString()).list();
					for(Object[] obj1 : payerList){
						String episodeId = "";
						if(obj1[0]!=null && obj1[1]!=null){
							episodeId	=	obj1[1].toString();
							//ipd self patients
							StringBuffer queryBuf3 = new StringBuffer("from PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId='"+episodeId+"' " +
														"and p.episodeDetailsTbl.episodeId not in (select pa.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pa) and p.episodeDetailsTbl.episodeType in ('ipd','dac') ");
							list1 = (ArrayList)session.createQuery(queryBuf3.toString()).list();
							Iterator it3 = list1.iterator();
							while(it3.hasNext()){
								PatientPaymentHeaderTbl	bean = (PatientPaymentHeaderTbl)it3.next();
								List<EpisodeServiceRenderedTbl>	subList=null;
								ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(bean.getEpisodeDetailsTbl().getEpisodeId());
								if(ipPackHdrList!=null && ipPackHdrList.size()>0){
									subList=util.getTotalIpdPackageService(ipPackHdrList);
								}else{
									subList=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").list();
								}
								Iterator	subIt	=	subList.iterator();
								while(subIt.hasNext()){
									EpisodeServiceRenderedTbl epBean = (EpisodeServiceRenderedTbl)subIt.next();
									Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+epBean.getServiceRenderedId()+"'").uniqueResult();
									finalAmt	=	finalAmt+epBean.getServicePrice()*epBean.getConfirmedQty();
									patientAmt	=	patientAmt+ epBean.getServicePrice()*epBean.getConfirmedQty();
									if(disAmtByService!=null){
										selftDisAmt	=	selftDisAmt + disAmtByService;
									}else{
										selftDisAmt	=	selftDisAmt;
									}
								}
							}
							if(list1.size()>0){
								dischrageCount++;
							}
							//ipd corporate patient(self contribution)
							StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where pa.episodeDetailsTbl.episodeId='"+episodeId+"' and pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p)");
							list2 = (ArrayList)session.createQuery(queryBuf4.toString()).list();
							Iterator it4		=	list2.iterator();
							while(it4.hasNext()){
								PatientPaymentApportionmentTbl	bean =(PatientPaymentApportionmentTbl)it4.next();
								EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
								Double disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+ep.getServiceRenderedId()+"'").uniqueResult();
								finalAmt	=	finalAmt+bean.getPatientContribution();
								patientAmt	=	patientAmt+ bean.getPatientContribution();
								if(disAmtByService!=null){
									selftDisAmt	=	selftDisAmt + disAmtByService;
								}else{
									selftDisAmt	=	selftDisAmt;
								}
							}
							if(list2.size()>0){
								dischrageCount++;
							}
							//ipd corporate patient(payer contribution)
							StringBuffer queryBuf5  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId='"+episodeId+"' and pa.episodeDetailsTbl.episodeId in (select c.episodeDetailsTbl.episodeId from CorporatePaymentTbl c)");
							list3  = (ArrayList)session.createQuery(queryBuf5.toString()).list();
							Iterator it5		=	list3.iterator();
							while(it5.hasNext()){
								PatientPaymentApportionmentTbl	bean =(PatientPaymentApportionmentTbl)it5.next();
								EpisodeServiceRenderedTbl	ep	=	bean.getEpisodeServiceRenderedTbl();
								Object[] disAmtByService = (Object[])session.createQuery("select sum(c.disallowance),sum(c.discount),(c.tds) from CorporatePaymentTbl c where c.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' group by c.tds").uniqueResult();//sum of(disallowance,discount,tds)
								finalAmt	=	finalAmt+bean.getTpa1Contribution();
								payerAmt	=	payerAmt+ bean.getTpa1Contribution();
								if(disAmtByService[0]!=null && disAmtByService[1]!=null && disAmtByService[2]!=null){
									Double totDisc = Double.parseDouble(disAmtByService[0].toString())+Double.parseDouble(disAmtByService[1].toString())+Double.parseDouble(disAmtByService[2].toString());
									payerDisAmt	=	payerDisAmt+totDisc ;
								}else{
									payerDisAmt	=	payerDisAmt;
								}
							}
							if(list3.size()==0){
								StringBuffer queryBuf7  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa where pa.episodeDetailsTbl.episodeId='"+episodeId+"' and pa.episodeDetailsTbl.episodeId in (select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p)");
								list4 = (ArrayList)session.createQuery(queryBuf7.toString()).list();
								Iterator itr1		=	list4.iterator();
								while(itr1.hasNext()){
									PatientPaymentApportionmentTbl	bean =(PatientPaymentApportionmentTbl)itr1.next();
									finalAmt	=	finalAmt+bean.getTpa1Contribution();
								}
							}
						}//if()
					}//for each-payer
				}//if
				if(dischrageCount!=0){
					PayerWiseVO vo = new PayerWiseVO();
					vo.setSpeciality(deptDesc);
					vo.setPayerName(payerName);
					vo.setNoOfDischarges(dischrageCount);
					vo.setFinalAmount(finalAmt);
					vo.setAmtByPayer(payerAmt);
					vo.setPayerDisc(payerDisAmt);
					vo.setAmtByPatient(patientAmt);
					vo.setPatDisc(selftDisAmt);
					vo.setNetDue(finalAmt-(patientAmt+selftDisAmt+payerAmt+payerDisAmt));
					finalList.add(vo);
				}
			}//for each
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
              
		}
		return finalList;
	}
	
	//start of ramu
	public ArrayList searchCorpWiseDischargeRevenueReport(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select ep.msCustomerSpTbl.customerSpCode,ep.msCustomerSpTbl.name1,count(cp.episodeDetailsTbl.episodeId), " +
											" SUM(cp.amount), SUM(cp.disallowance), SUM(cp.discount), SUM(cp.tds) " +
											" from CorporatePaymentTbl cp, EpisodePayerPlanTbl ep " +
											" where cp.episodeDetailsTbl.episodeId=ep.episodeDetailsTbl.episodeId and ep.activePayer=1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(cp.generateDate) >= '"+sdf.format(fromDate)+"' and date(cp.generateDate) < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by ep.msCustomerSpTbl.customerSpCode,ep.msCustomerSpTbl.name1 " );
			Query qry = session.createQuery(queryBuf.toString());
			
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	//inpatientsAdmittedReports -- sudhakar
	
	// Rk 27-03-2015
	
	public ArrayList inpatientsAdmittedReports(Date fromDate,Date toDate){
		
		ArrayList<GenericVO>	finalList	=	new ArrayList();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query	query	=	 session.createSQLQuery("select * from TABLE(inpatient_admited('"+S1+"','"+S2+"'))");
				

			ArrayList	list	=	(ArrayList)query.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					GenericVO	vo	=	 new GenericVO();
					//Date
					if(obj.length>0 && obj[0]!=null){
						vo.setColumn1(obj[0].toString());
					}else{
						vo.setColumn1("");
					}
					//Doctor Name
					if(obj.length>1 && obj[1]!=null){
						vo.setColumn3(obj[1].toString());
					}else{
						vo.setColumn3("");
					}
					//Doctor Id
					if(obj.length>2 && obj[2]!=null){
						vo.setColumn2(obj[2].toString());
					}else{
						vo.setColumn2("");
					}
					//Speciality Name
					if(obj.length>3 && obj[3]!=null){
						vo.setColumn5(obj[3].toString());
					}else{
						vo.setColumn5("");
					}
					//Speciality Code
					if(obj.length>4 && obj[4]!=null){
						vo.setColumn4(obj[4].toString());
					}else{
						vo.setColumn4("");
					}
					//Ward
					if(obj.length>5 && obj[5]!=null){
						vo.setColumn6(obj[5].toString());
					}else{
						vo.setColumn6("");
					}
					//Room
					if(obj.length>6 && obj[6]!=null){
						vo.setColumn7(obj[6].toString());
					}else{
						vo.setColumn7("");
					}
					//Encounter Id
					if(obj.length>7 && obj[7]!=null){
						vo.setColumn11(obj[7].toString());
					}else{
						vo.setColumn11("");
					}
					//Patient Id
					if(obj.length>8 && obj[8]!=null){
						vo.setColumn8(obj[8].toString());
					}else{
						vo.setColumn8("");
					}
					//Patient Name
					if(obj.length>9 && obj[9]!=null){
						vo.setColumn9(obj[9].toString());
					}else{
						vo.setColumn9("");
					}
					//Paid Amt
					if(obj.length>10 && obj[10]!=null){
						vo.setColumn10(obj[10].toString());
					}else{
						vo.setColumn10("");
					}
					//Payer
					if(obj.length>11 && obj[11]!=null){
						vo.setColumn12(obj[11].toString());
					}else{
						vo.setColumn12("");
					}
					//patient_contribution
					if(obj.length>12 && obj[12]!=null){
						vo.setColumn13(obj[12].toString());
					}else{
						vo.setColumn13("");
					}
					//Payer_contribution
					if(obj.length>13 && obj[13]!=null){
						vo.setColumn14(obj[13].toString());
					}else{
						vo.setColumn14("");
					}
					finalList.add(vo);
				}
			}
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	
	}
	public ArrayList searchPayerWiseRevenue(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		ArrayList list1	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select cp.patientDetailsTbl.patientId,cp.episodeDetailsTbl.episodeId," +
											" cp.msCustomerSpTbl.name1, cp.patientDetailsTbl.firstName, cp.patientDetailsTbl.lastName, cp.patientDetailsTbl.lastName as docFname, " +
											" cp.patientDetailsTbl.lastName as docLName , cp.patientDetailsTbl.lastName as docSplty, " +
											" cp.corporatePaymentId, cp.generateDate, cp.amount, cp.disallowance, cp.discount, cp.tds from CorporatePaymentTbl cp ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where date(cp.generateDate) >= '"+sdf.format(fromDate)+"' and date(cp.generateDate) < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			
			list = (ArrayList) qry.list();
			if(list!=null && list.size()>0){
				for(int i=0;i<list.size();i++){
					Object[] obj	=	(Object[])list.get(i);
					if( obj!=null && obj.length>0){
						if(obj[0]!=null && obj[1]!=null){
							ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(obj[1].toString());
							if(ipPackHdrList!=null && ipPackHdrList.size()>0){
								ArrayList<EpisodeServiceRenderedTbl> subList=util.getTotalIpdPackageService(ipPackHdrList);
								if(subList!=null && subList.size()>0){
									for(EpisodeServiceRenderedTbl ep:subList){
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
											obj[5]=ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
											obj[6]=ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
											if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
												obj[7]	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
											}else{
												obj[7]	=	"";
											}
										}else{
											obj[5]	=	"";
											obj[6]	=	"";
											obj[7]	=	"";
										}
									}
								}else{
									obj[5]	=	"";
									obj[6]	=	"";
									obj[7]	=	"";
								}
							}else{
								StringBuffer queryBuf1	=	new StringBuffer(" select es.empDetailsTblOnBehalfOrderBy.firstName,es.empDetailsTblOnBehalfOrderBy.lastName," +
															" es.empDetailsTblOnBehalfOrderBy.masterDepartmentTblByDeptId.departmentDesc from EpisodeServiceRenderedTbl es " +
															" where es.patientDetailsTbl.patientId='"+obj[0].toString()+"' and es.episodeDetailsTbl.episodeId='"+obj[1].toString()+"'");
								Query	qry1	=	session.createQuery(queryBuf1.toString());
								list1	=	(ArrayList)qry1.list();
								if(list1!=null && list1.size()>0){
									for(int j=0;j<list1.size();j++){
										Object[] obj1	=	(Object[])list1.get(j);
										if(obj1!=null && obj1.length>0){
											if(obj1[0]!=null && !obj1[0].toString().equals("")){
												obj[5]	=	obj1[0];
											}else{
												obj[5]	=	" ";
											}
											if(obj1[1]!=null && !obj1[1].toString().equals("")){
												obj[6]	=	obj1[1];
											}else{
												obj[6]	=	" ";
											}
											if(obj1[2]!=null && !obj1[2].toString().equals("")){
												
												obj[7]	=	obj1[2];
											}else{
												obj[7]	=	" ";
											}
										}
									}
								}else{
									obj[5]	=	"";
									obj[6]	=	"";
									obj[7]	=	"";
								}
							}
						}    
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//end of ramu
	//Bed Occupied Days/Avg Los Report- modified by pallavi
	// Rk 27-03-2015
	public ArrayList getBedOccupiedDays(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_bed_occp_dtls('"+S1+"','"+S2+"'))");

			
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	//IP Credit Bill Report--Sandeep
	public ArrayList getIPCreditBillReport(Date fromDate,Date toDate){
		
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");	
		ArrayList finalList = new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{ 
			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("from FinancialDischargeTbl fd where fd.episodeDetailsTbl.episodeId in(select e.episodeDetailsTbl.episodeId from EpisodePayerPlanTbl e where e.episodeDetailsTbl.episodeId=fd.episodeDetailsTbl.episodeId and e.activePayer='1' and e.msCustomerSpTbl.customerSpCode!='0110000006')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and fd.generatedDate >= '"+sdf.format(fromDate)+"' and fd.generatedDate < '"+sdf.format(tDate)+"'");
			}
			List<FinancialDischargeTbl> finDisList = session.createQuery(queryBuf.toString()).list();
			IPCashBillReportVO ip = null;
			for(FinancialDischargeTbl fi:finDisList){
				ip = new IPCashBillReportVO();
				ip.setPatientId(fi.getPatientDetailsTbl().getPatientId());
				String patName="";
				
				if(fi.getPatientDetailsTbl()!=null){
					patName = util.getPatientFullName(fi.getPatientDetailsTbl());
				}
				ip.setPatientName(patName);
				ip.setEpisodeId(fi.getEpisodeDetailsTbl().getEpisodeId());
				ip.setAdmissionDate(sdf1.format(fi.getEpisodeDetailsTbl().getGeneratedDate()));
				ip.setDischargeDate(sdf1.format(fi.getGeneratedDate()));
				String docName="";
				if(fi.getEpisodeDetailsTbl()!=null && fi.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					docName = util.getDoctorFullName(fi.getEpisodeDetailsTbl().getEmpDetailsTbl());
				}
				
				ip.setConsDocName(docName);
				if(fi.getEpisodeDetailsTbl()!=null && fi.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					ip.setDepartmentName(fi.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
				}
				String payerName = (String)session.createQuery("select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep where ep.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.activePayer='1'").uniqueResult();
				if(payerName!=null){
					ip.setPayerName(payerName);
				}
				ip.setFinalBillType("CREDIT");
				double dDiscAmt=0.00;
				double dFinalAmt=0.00;
				double dNetDueAmt=0.00;
				List<CorporatePaymentTbl> corpList = session.createQuery("from CorporatePaymentTbl cp where cp.episodeDetailsTbl.episodeId='"+fi.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
				for (CorporatePaymentTbl cp : corpList) {
					if(cp.getBillNo()!=null){
						ip.setFinalBillNo(cp.getCorporatePaymentId());
					}
					if(cp.getAmount()!=null){
						dFinalAmt = cp.getAmount();
						ip.setFinalBillAmount(cp.getAmount());
					}
					if(cp.getPayAmount()!=null){
						ip.setPaidAmount(cp.getPayAmount());
					}
					if(cp.getTds()!=null && cp.getDisallowance()!=null && cp.getDiscount()!=null){
						dDiscAmt = (cp.getTds()+cp.getDisallowance()+cp.getDiscount());
					}
					ip.setDiscountAmount(dDiscAmt);
					dNetDueAmt = dFinalAmt-dDiscAmt;
					ip.setNetBillAmount(dNetDueAmt);
					ip.setUserName(cp.getGeneratedBy());
				}
				if(corpList.size()>0){
					finalList.add(ip);	
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}

	public ArrayList getPaymentModeWiseAmount(String receiptId) {
		ArrayList list	=	new ArrayList();
		Session session1 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session1.beginTransaction();
			String sql 						=	"select m.masterPaymentModeTbl.paymentModeDesc from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+receiptId+"'";
			list							=	(ArrayList)session1.createQuery(sql).list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session1.isOpen()){session1.close();}               
		}
		return list;
	}
	
	public ArrayList getDocAppttknButNtComeReport(Date fromDate,Date toDate){
		
		ArrayList finalList = null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{ 
			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(" select s.patientDetailsTbl.patientId, s.patientDetailsTbl.firstName, s.patientDetailsTbl.lastName," +
													 " s.patientDetailsTbl.firstName, s.patientDetailsTbl.lastName," +
													 " s.empDetailsTbl.employeeId, s.shedulingDate, s.shedulingStatus," +
													 " s.generatedBy, s.reasonForCancellation from ShedulingDetailsTbl s" +
													 " where s.shedulingStatus!='Booked' " +
													 " and s.shedulingId not in (select e.shedulingDetailsTbl.shedulingId from EpisodeDetailsTbl e )");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and s.generatedDate >= '"+sdf.format(fromDate)+"' and s.generatedDate < '"+sdf.format(tDate)+"'");
			}
			finalList = (ArrayList) session.createQuery(queryBuf.toString()).list();
			if(finalList!=null && finalList.size()>0){
				Iterator sheList	=	finalList.iterator();
				while(sheList.hasNext()){
					Object[] obj	=	(Object[])sheList.next();
					if(obj!=null && obj.length>5){
						if(obj[5]!=null){
							StringBuffer queryBuf1	=	new StringBuffer(" select e.firstName, e.lastName from EmpDetailsTbl e where e.employeeId='"+obj[5]+"'");
							ArrayList<Object[]> listFL	=	(ArrayList<Object[]>)session.createQuery(queryBuf1.toString()).list();
							if(listFL!=null && listFL.size()>0){
								for(Object[] obj1:listFL){
									if(obj1!=null && obj1.length>1){
										if(obj1[0]!=null && !obj1[0].toString().equals("")){
											obj[3]	=	obj1[0];
										}
										if(obj1[1]!=null && !obj1[1].toString().equals("")){
											obj[4]	=	obj1[1];
										}
									}
									
								}
							}
						}
					
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	public ArrayList getIpPatientDischargePendingReport(Date fromDate,Date toDate){
		
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		ArrayList finalList = null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session1 = HibernateUtil.getSessionFactory().openSession();
		try{ 
			finalList=new ArrayList();
			session1.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(" from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and b.episodeDetailsTbl.generatedDate >= '"+sdf.format(fromDate)+"' and b.episodeDetailsTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by b.episodeDetailsTbl.generatedDate desc");
			List<BookBedTbl> patList=session1.createQuery(queryBuf.toString()).list();
			IPDischagePendingReportVO vo=null;
			for(BookBedTbl book:patList){
				if(book.getEpisodeDetailsTbl()!=null){
					vo = new IPDischagePendingReportVO();
					if(book.getPatientDetailsTbl()!=null){
						vo.setPatientId(book.getPatientDetailsTbl().getPatientId());
						String patName = util.getPatientFullName(book.getPatientDetailsTbl());
						
						if(book.getPatientDetailsTbl().getDob()!=null){
							vo.setAge(util.convertDatetoAge(sdf.format(book.getPatientDetailsTbl().getDob())));
						}
						vo.setPatientName(patName);
					}
					if(book.getEmpDetailsTbl()!=null){
						String docName = util.getDoctorFullName(book.getEmpDetailsTbl());
						
						vo.setDoctorName(docName);
					}
					vo.setAdmitDate(sdf1.format(book.getEpisodeDetailsTbl().getGeneratedDate()));
					vo.setDays(ExpiryDateCheck.dateDifference(book.getEpisodeDetailsTbl().getGeneratedDate()));
					if(book.getMasterBedTbl()!=null){
						vo.setNursingStation(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode());
						vo.setRoomType(book.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc());
						vo.setBedName(book.getMasterBedTbl().getBedName());
					}
					double patAmount=0.00;
					double payerAmount=0.00;
					double totPaidAmt=0.00;
					double discountAmount=0.00;
					Double paidAmount=(Double)session1.createQuery("select sum(p.totalAmount) from PaymentDetailsTbl p where p.episodeDetailsTbl.episodeId='"+book.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
					if(paidAmount!=null){
						vo.setPaidAmount(paidAmount);
						totPaidAmt=paidAmount;
					}else{
						vo.setPaidAmount(0);
						totPaidAmt=0;
					}
					EpisodePayerPlanTbl epdPlan=null;
					if(book.getPatientDetailsTbl()!=null && book.getEpisodeDetailsTbl()!=null){
						epdPlan=(EpisodePayerPlanTbl)session1.createQuery("from EpisodePayerPlanTbl p where p.episodeDetailsTbl.episodeId='"+book.getEpisodeDetailsTbl().getEpisodeId()+"' and activePayer='1'").uniqueResult();
						vo.setPayerName(epdPlan.getMsCustomerSpTbl().getName2());
					}
					
					Double disAmt		=	(Double)session1.createQuery("select sum(d.totalDiscountAmount) from DiscountHeaderTbl d where d.episodeDetailsTbl.episodeId='"+book.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
					if(disAmt!=null){
						vo.setDiscountAmount(disAmt);
						discountAmount=disAmt;
					}else{
						vo.setDiscountAmount(0.00);
						discountAmount=0.00;
					}
					StringBuffer queryBuf4  	= 	new StringBuffer(" from PatientPaymentApportionmentTbl pa	where pa.episodeDetailsTbl.episodeId ='"+book.getEpisodeDetailsTbl().getEpisodeId()+"'");
					List<PatientPaymentApportionmentTbl> patPayApptList			=	session1.createQuery(queryBuf4.toString()).list();
					
					if(patPayApptList!=null && patPayApptList.size()>0){
						for(PatientPaymentApportionmentTbl pay:patPayApptList){
							patAmount=patAmount+pay.getPatientContribution();
							
							if(pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null && epdPlan!=null && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(epdPlan.getMsCustomerSpTbl().getCustomerSpCode())){
								payerAmount=payerAmount+pay.getTpa1Contribution();
							}
							if(pay.getMsCustomerSpTblByTpa2PayerPlanId()!=null && epdPlan!=null && pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equalsIgnoreCase(epdPlan.getMsCustomerSpTbl().getCustomerSpCode())){
								payerAmount=payerAmount+pay.getTpa2Contribution();
							}
							if(pay.getMsCustomerSpTblByTpa3PayerPlanId()!=null && epdPlan!=null && pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equalsIgnoreCase(epdPlan.getMsCustomerSpTbl().getCustomerSpCode())){
								payerAmount=payerAmount+pay.getTpa3Contribution();
							}
						}
						vo.setPatientAmount(patAmount);
						vo.setPayerAmount(payerAmount);
						
					}else{
						ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = getIpdPackageHdrList(book.getEpisodeDetailsTbl().getEpisodeId());
						if(ipPackHdrList!=null && ipPackHdrList.size()>0){
							ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
							ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);	
							for(EpisodeServiceRenderedTbl ep:ipPackSerList){
								patAmount=patAmount+(ep.getServicePrice()*ep.getConfirmedQty());
							}
							vo.setPatientAmount(patAmount);
						}else{
							
							List<EpisodeServiceRenderedTbl> serList=session1.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId ='"+book.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1 and e.serviceAvail=1").list();
							for(EpisodeServiceRenderedTbl ep:serList){
								patAmount=patAmount+(ep.getServicePrice()*ep.getConfirmedQty());
							}
							vo.setPatientAmount(patAmount);
						}
					}
					double balanceAmount=(patAmount+payerAmount)-(discountAmount+totPaidAmt);
					vo.setBalanceAmount(balanceAmount);
					finalList.add(vo);
				}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session1.isOpen()){session1.close();}               
		}
		return finalList;
	}
	
	//Modify IP discharge Method by Pallavi
	public ArrayList getIpPatientDischargeReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(FUN_IP_DISCH_RPT('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//end of Method

	public boolean PrintScrollReport(Date fromDate, Date toDate, String userName, ServletRequest request,
			Date fromDateAndTime, Date toDateAndTime) {
		Random random = new Random();
		int randomDigits = random.nextInt(9000)+1000;
		ArrayList<DailyCollectionVO> list = new ArrayList();

		ArrayList<DailyCollectionVO> ipdList = new ArrayList();
		ArrayList<DailyCollectionVO> opdList = new ArrayList();
		ArrayList<DailyCollectionVO> emgList = new ArrayList();
		ArrayList<DailyCollectionVO> dacList = new ArrayList();
		ArrayList<DailyCollectionVO> procList = new ArrayList();
		ArrayList<DailyCollectionVO> diagList = new ArrayList();
		ArrayList<DailyCollectionVO> hlckList = new ArrayList();
		ArrayList<DailyCollectionVO> retailPharmacyList = new ArrayList();
		ArrayList<DailyCollectionVO> regList = new ArrayList();
		ArrayList<DailyCollectionVO> privilegeCardRenewalList = new ArrayList();
		ArrayList<DailyCollectionVO> depositList = new ArrayList();

		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df = new DecimalFormat("#0.00");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yy hh:mm:ss aa");
		boolean flag = false;
		try {
			long serverTime = System.currentTimeMillis(); // Get current server time.
			java.util.Date currentDate = new java.util.Date(serverTime);
			list = getScrollReportData(fromDate, toDate, userName, fromDateAndTime, toDateAndTime);
			if (list != null && list.size() > 0) {
				for (DailyCollectionVO vo : list) {
					if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("opd")) {
						opdList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("ipd")) {
						ipdList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("dac")) {
						dacList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("emg")) {
						emgList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("hlck")) {
						hlckList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("proc")) {
						procList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("diag")) {
						diagList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("retail")) {
						retailPharmacyList.add(vo);
					} else if (vo.getEpisodeType() != null && vo.getEpisodeType().equalsIgnoreCase("SPECIALDEPOSIT")) {
						depositList.add(vo);
					} else if (vo.getEpisodeType() != null
							&& vo.getEpisodeType().equalsIgnoreCase("Privilege Card Renewal")) {
						privilegeCardRenewalList.add(vo);
					} else {
						regList.add(vo);
					}

				}
			}

			if (list.size() > 0) {
				flag = true;
				// scroll report detailed
				com.lowagie.text.Document document = new com.lowagie.text.Document(PageSize.A4.rotate(), 50, 50, 30,
						30);
				String str = request.getRealPath("/");
				String Path = "";
				str = str + "/Prints/"+randomDigits+"Payment1.pdf";
				Path = "/Prints/"+randomDigits+"Payment1.pdf";
				PdfWriter.getInstance(document, new FileOutputStream(str));
				document.open();
				document.add(new Paragraph("\n"));
				
				String header	=	util.getHospitalFullName();
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				request.setAttribute("scrollreport", randomDigits);
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				String subHeader = "Scroll-Report";
				Paragraph pForm1 = new Paragraph(subHeader,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
				pForm1.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm1);
				document.add(new Paragraph("\n"));
				float[] widths = { 0.10f, 0.10f, 0.60f, 0.10f, 0.10f };
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				String userName1 = userName.substring(0, userName.length() - 1);// Remove last character from username
																				// means '%'
				PdfPCell a1 = new PdfPCell(new Paragraph("Cashier Id",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell a2 = new PdfPCell(new Paragraph("" + userName1,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				PdfPCell a3 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell a4 = new PdfPCell(new Paragraph("Report Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell a5 = new PdfPCell(new Paragraph("" + sdf1.format(currentDate),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a1.disableBorderSide(Rectangle.BOX);
				a2.disableBorderSide(Rectangle.BOX);
				a3.disableBorderSide(Rectangle.BOX);
				a4.disableBorderSide(Rectangle.BOX);
				a5.disableBorderSide(Rectangle.BOX);
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				table.addCell(a5);
				document.add(new Paragraph("\n"));

				PdfPCell b1 = new PdfPCell(new Paragraph("From Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell b2 = new PdfPCell(new Paragraph("" + sdf.format(fromDate),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				PdfPCell b3 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell b4 = new PdfPCell(new Paragraph("To Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell b5 = new PdfPCell(new Paragraph("" + sdf.format(toDate),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				b1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b1.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				b3.disableBorderSide(Rectangle.BOX);
				b4.disableBorderSide(Rectangle.BOX);
				b5.disableBorderSide(Rectangle.BOX);
				table.addCell(b1);
				table.addCell(b2);
				table.addCell(b3);
				table.addCell(b4);
				table.addCell(b5);
				document.add(table);
				float[] widths2 = { 0.3015f, 0.0625f, 0.05f, 0.05f, 0.05f, 0.05f, 0.0625f, 0.0625f, 0.05f, 0.05f, 0.05f,
						0.05f, 0.05f, 0.05f, 0.05f, 0.05f, 0.0625f };
				float[] widths1 = { 0.0640f, 0.0625f, 0.0625f, 0.0625f, 0.05f, 0.0625f, 0.05f, 0.05f, 0.05f, 0.05f,
						0.0625f, 0.0625f, 0.05f, 0.05f, 0.05f, 0.05f, 0.05f, 0.05f, 0.05f, 0.05f, 0.0625f };

				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell c1 = new PdfPCell(new Paragraph("PatientId",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c111 = new PdfPCell(new Paragraph("Patient Name",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c112 = new PdfPCell(new Paragraph("Father/Spouse Name",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c2 = new PdfPCell(new Paragraph("BillNO",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c3 = new PdfPCell(new Paragraph("BillDate",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c4 = new PdfPCell(new Paragraph("Gross Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c5 = new PdfPCell(new Paragraph("Discount",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c6 = new PdfPCell(new Paragraph("Net Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c7 = new PdfPCell(new Paragraph("Deposit",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c16 = new PdfPCell(new Paragraph("Prev Deposit",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c8 = new PdfPCell(new Paragraph("Bill Pay Amount",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c9 = new PdfPCell(new Paragraph("Refund Ref",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c10 = new PdfPCell(new Paragraph("Cash Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c11 = new PdfPCell(new Paragraph("Debit Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c12 = new PdfPCell(new Paragraph("Credit Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c13 = new PdfPCell(new Paragraph("Cheque",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c14 = new PdfPCell(new Paragraph("NEFT/Online",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c141 = new PdfPCell(
						new Paragraph("UPI", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c1411 = new PdfPCell(new Paragraph("BharatPe",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c17 = new PdfPCell(new Paragraph("From Deposit",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell c15 = new PdfPCell(new Paragraph("Due Bill Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				c1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c112.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c141.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c1411.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(c1);
				table1.addCell(c111);
				table1.addCell(c112);
				table1.addCell(c2);
				table1.addCell(c3);
				table1.addCell(c4);
				table1.addCell(c5);
				table1.addCell(c6);
				table1.addCell(c7);
				table1.addCell(c16);
				table1.addCell(c8);
				table1.addCell(c9);
				table1.addCell(c10);
				table1.addCell(c11);
				table1.addCell(c12);
				table1.addCell(c13);
				table1.addCell(c14);
				table1.addCell(c141);
				table1.addCell(c1411);

				table1.addCell(c17);
				table1.addCell(c15);

				Double GrossAmt = 0.00;
				Double discountAmt = 0.00;
				Double PreDisAmt = 0.00;
				Double netAmt = 0.00;
				Double depositAmt = 0.00;
				Double billPayAmt = 0.00;
				Double cashAmt = 0.00;
				Double debitAmt = 0.00;
				Double creditAmt = 0.00;
				Double chequeAmt = 0.00;
				Double neftAmt = 0.00;
				Double fromDepositAmt = 0.00;
				Double dueAmt = 0.00;
				Double cash1Amt = 0.00;
				Double debit1Amt = 0.00;
				Double credit1Amt = 0.00;
				Double cheque1Amt = 0.00;
				Double neft1Amt = 0.00;
				Double fromDeposit1Amt = 0.00;
				Double due1Amt = 0.00;

				Double bharatPayAmt = 0.00;
				Double bharatPay1Amt = 0.00;

				Double QrcodeAmt = 0.00;
				Double QrcodeAmt1Amt = 0.00;

				Double indVidualFromBhartPayAmt = 0.00;
				Double indVidualFromBhartPay1Amt = 0.00;

				Double indVidualFromqrPayAmt = 0.00;
				Double indVidualFromqrPay1Amt = 0.00;

				Double indVidualGrossAmt = 0.00;
				Double indVidualDiscountAmt = 0.00;
				Double indVidualPreDisAmt = 0.00;
				Double indVidualNetAmt = 0.00;
				Double indVidualDepositAmt = 0.00;
				Double indVidualBillPayAmt = 0.00;
				Double indVidualCashAmt = 0.00;
				Double indVidualDebitAmt = 0.00;
				Double indVidualCreditAmt = 0.00;
				Double indVidualChequeAmt = 0.00;
				Double indVidualNeftAmt = 0.00;
				Double indVidualFromDepositAmt = 0.00;
				Double indVidualDueAmt = 0.00;
				Double indVidualCash1Amt = 0.00;
				Double indVidualDebit1Amt = 0.00;
				Double indVidualCredit1Amt = 0.00;
				Double indVidualCheque1Amt = 0.00;
				Double indVidualNeft1Amt = 0.00;
				Double indVidualFromDeposit1Amt = 0.00;
				Double indVidualDue1Amt = 0.00;

				// Modified by Sandeep for Encounter wise

				// 8Registration List
				if (regList != null && regList.size() > 0) {

					PdfPTable regTable = new PdfPTable(widths1);
					regTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					regTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;
					indVidualDue1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : regList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d10 = new PdfPCell(new Paragraph(""));
						if (vo.getCash() != null && vo.getCash() != 0.00) {
							d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setCash(0.00);
						}
						// PdfPCell d10 = new PdfPCell(new
						// Paragraph(""+df.format(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph(""));
						if (vo.getDebitCard() != null && vo.getDebitCard() != 0.00) {
							d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setDebitCard(0.00);
						}

						// PdfPCell d11 = new PdfPCell(new
						// Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph(""));
						if (vo.getCreditCard() != null && vo.getCreditCard() != 0.00) {
							d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setCreditCard(0.00);
						}
						// PdfPCell d12 = new PdfPCell(new
						// Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph(""));
						if (vo.getCheque() != null && vo.getCheque() != 0.00) {
							d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setCheque(0.00);
						}
						// PdfPCell d13 = new PdfPCell(new
						// Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph(""));
						if (vo.getNeft() != null && vo.getNeft() != 0.00) {
							d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setNeft(0.00);
						}

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals("")) {
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setQrCode(0.00);
						}
						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals("")) {
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setBharatPay(0.00);
						}
						PdfPCell d17 = new PdfPCell(new Paragraph(""));
						if (vo.getDepositAmt() != null && vo.getDepositAmt() != 0.00) {
							d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setDepositAmt(0.00);
						}
						PdfPCell d15 = new PdfPCell(new Paragraph(""));
						if (vo.getAuthAmt() != null && vo.getAuthAmt() != 0.00) {
							d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							vo.setAuthAmt(0.00);
						}
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						regTable.addCell(d1);
						regTable.addCell(d111);
						regTable.addCell(d112);
						regTable.addCell(d2);
						regTable.addCell(d3);
						regTable.addCell(d4);
						regTable.addCell(d5);
						regTable.addCell(d6);
						regTable.addCell(d7);
						regTable.addCell(d16);
						regTable.addCell(d8);
						regTable.addCell(d9);
						regTable.addCell(d10);
						regTable.addCell(d11);
						regTable.addCell(d12);
						regTable.addCell(d13);
						regTable.addCell(d14);
						regTable.addCell(d141);
						regTable.addCell(d1411);
						regTable.addCell(d17);
						regTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}

					Paragraph regForm = new Paragraph("Registration Fee:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					regForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(regForm);
					document.add(table1);
					document.add(regTable);

					PdfPTable regTable2 = new PdfPTable(widths2);
					regTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					regTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					regTable2.addCell(e3);
					regTable2.addCell(e4);
					regTable2.addCell(e5);
					regTable2.addCell(e6);
					regTable2.addCell(e7);
					regTable2.addCell(e16);
					regTable2.addCell(e8);
					regTable2.addCell(e9);
					regTable2.addCell(e10);
					regTable2.addCell(e11);
					regTable2.addCell(e12);
					regTable2.addCell(e13);
					regTable2.addCell(e14);
					regTable2.addCell(e141);
					regTable2.addCell(e1411);
					regTable2.addCell(e17);
					regTable2.addCell(e15);
					document.add(regTable2);
					document.add(new Paragraph("\n"));
				}
				// Privilege Card Renewal
				if (privilegeCardRenewalList != null && privilegeCardRenewalList.size() > 0) {

					PdfPTable privilegeCardRenewalTable = new PdfPTable(widths1);
					privilegeCardRenewalTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					privilegeCardRenewalTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					for (DailyCollectionVO vo : privilegeCardRenewalList) {
						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						privilegeCardRenewalTable.addCell(d1);
						privilegeCardRenewalTable.addCell(d111);
						privilegeCardRenewalTable.addCell(d112);
						privilegeCardRenewalTable.addCell(d2);
						privilegeCardRenewalTable.addCell(d3);
						privilegeCardRenewalTable.addCell(d4);
						privilegeCardRenewalTable.addCell(d5);
						privilegeCardRenewalTable.addCell(d6);
						privilegeCardRenewalTable.addCell(d7);
						privilegeCardRenewalTable.addCell(d16);
						privilegeCardRenewalTable.addCell(d8);
						privilegeCardRenewalTable.addCell(d9);
						privilegeCardRenewalTable.addCell(d10);
						privilegeCardRenewalTable.addCell(d11);
						privilegeCardRenewalTable.addCell(d12);
						privilegeCardRenewalTable.addCell(d13);
						privilegeCardRenewalTable.addCell(d14);
						privilegeCardRenewalTable.addCell(d141);
						privilegeCardRenewalTable.addCell(d1411);

						privilegeCardRenewalTable.addCell(d17);
						privilegeCardRenewalTable.addCell(d15);

						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();
						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}

					Paragraph privilegeCardForm = new Paragraph("Privilege Card Renewal:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					privilegeCardForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(privilegeCardForm);
					document.add(table1);
					document.add(privilegeCardRenewalTable);

					PdfPTable privilegeCardRenewalTable2 = new PdfPTable(widths2);
					privilegeCardRenewalTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					privilegeCardRenewalTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					privilegeCardRenewalTable2.addCell(e3);
					privilegeCardRenewalTable2.addCell(e4);
					privilegeCardRenewalTable2.addCell(e5);
					privilegeCardRenewalTable2.addCell(e6);
					privilegeCardRenewalTable2.addCell(e7);
					privilegeCardRenewalTable2.addCell(e16);
					privilegeCardRenewalTable2.addCell(e8);
					privilegeCardRenewalTable2.addCell(e9);
					privilegeCardRenewalTable2.addCell(e10);
					privilegeCardRenewalTable2.addCell(e11);
					privilegeCardRenewalTable2.addCell(e12);
					privilegeCardRenewalTable2.addCell(e13);
					privilegeCardRenewalTable2.addCell(e14);
					privilegeCardRenewalTable2.addCell(e17);
					privilegeCardRenewalTable2.addCell(e15);
					document.add(privilegeCardRenewalTable2);
					document.add(new Paragraph("\n"));
				}
				// Pharmacy Retail
				if (retailPharmacyList != null && retailPharmacyList.size() > 0) {

					PdfPTable retailPharmacyTable = new PdfPTable(widths1);
					retailPharmacyTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					retailPharmacyTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					for (DailyCollectionVO vo : retailPharmacyList) {

						String cash = "0.0";
						if (vo != null) {
							if (vo.getCash() != null && vo.getCash() instanceof Double && vo.getCash() > 0) {
								cash = df.format(vo.getCash());
							} else if (vo.getCash() != null && vo.getCash() < 0) {
								cash = "" + vo.getCash();
							}
						}
						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + cash,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						retailPharmacyTable.addCell(d1);
						retailPharmacyTable.addCell(d111);
						retailPharmacyTable.addCell(d112);
						retailPharmacyTable.addCell(d2);
						retailPharmacyTable.addCell(d3);
						retailPharmacyTable.addCell(d4);
						retailPharmacyTable.addCell(d5);
						retailPharmacyTable.addCell(d6);
						retailPharmacyTable.addCell(d7);
						retailPharmacyTable.addCell(d16);
						retailPharmacyTable.addCell(d8);
						retailPharmacyTable.addCell(d9);
						retailPharmacyTable.addCell(d10);
						retailPharmacyTable.addCell(d11);
						retailPharmacyTable.addCell(d12);
						retailPharmacyTable.addCell(d13);
						retailPharmacyTable.addCell(d14);
						retailPharmacyTable.addCell(d141);
						retailPharmacyTable.addCell(d1411);
						retailPharmacyTable.addCell(d17);
						retailPharmacyTable.addCell(d15);

						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}

					Paragraph retailPharmacyForm = new Paragraph("Pharmacy:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					retailPharmacyForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(retailPharmacyForm);
					document.add(table1);
					document.add(retailPharmacyTable);

					PdfPTable retailPharmacyTable2 = new PdfPTable(widths2);
					retailPharmacyTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					retailPharmacyTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					retailPharmacyTable2.addCell(e3);
					retailPharmacyTable2.addCell(e4);
					retailPharmacyTable2.addCell(e5);
					retailPharmacyTable2.addCell(e6);
					retailPharmacyTable2.addCell(e7);
					retailPharmacyTable2.addCell(e16);
					retailPharmacyTable2.addCell(e8);
					retailPharmacyTable2.addCell(e9);
					retailPharmacyTable2.addCell(e10);
					retailPharmacyTable2.addCell(e11);
					retailPharmacyTable2.addCell(e12);
					retailPharmacyTable2.addCell(e13);
					retailPharmacyTable2.addCell(e14);

					retailPharmacyTable2.addCell(e141);
					retailPharmacyTable2.addCell(e1411);

					retailPharmacyTable2.addCell(e17);
					retailPharmacyTable2.addCell(e15);
					document.add(retailPharmacyTable2);
					document.add(new Paragraph("\n"));
				}

				// Special Deposit
				if (depositList != null && depositList.size() > 0) {

					PdfPTable depositTable = new PdfPTable(widths1);
					depositTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					depositTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : depositList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						depositTable.addCell(d1);
						depositTable.addCell(d111);
						depositTable.addCell(d112);
						depositTable.addCell(d2);
						depositTable.addCell(d3);
						depositTable.addCell(d4);
						depositTable.addCell(d5);
						depositTable.addCell(d6);
						depositTable.addCell(d7);
						depositTable.addCell(d16);
						depositTable.addCell(d8);
						depositTable.addCell(d9);
						depositTable.addCell(d10);
						depositTable.addCell(d11);
						depositTable.addCell(d12);
						depositTable.addCell(d13);
						depositTable.addCell(d14);
						depositTable.addCell(d141);
						depositTable.addCell(d1411);

						depositTable.addCell(d17);
						depositTable.addCell(d15);

						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}

					Paragraph depositForm = new Paragraph("Deposit:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					depositForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(depositForm);
					document.add(table1);
					document.add(depositTable);

					PdfPTable depositTable2 = new PdfPTable(widths2);
					depositTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					depositTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					depositTable2.addCell(e3);
					depositTable2.addCell(e4);
					depositTable2.addCell(e5);
					depositTable2.addCell(e6);
					depositTable2.addCell(e7);
					depositTable2.addCell(e16);
					depositTable2.addCell(e8);
					depositTable2.addCell(e9);
					depositTable2.addCell(e10);
					depositTable2.addCell(e11);
					depositTable2.addCell(e12);
					depositTable2.addCell(e13);
					depositTable2.addCell(e14);
					depositTable2.addCell(e141);
					depositTable2.addCell(e1411);
					depositTable2.addCell(e17);
					depositTable2.addCell(e15);
					document.add(depositTable2);
					document.add(new Paragraph("\n"));
				}

				if (opdList != null && opdList.size() > 0) {

					PdfPTable opdTable = new PdfPTable(widths1);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : opdList) {
						String cash = "0.0";
						if (vo != null) {
							if (vo.getCash() != null && vo.getCash() instanceof Double && vo.getCash() > 0) {
								cash = df.format(vo.getCash());
							} else if (vo.getCash() != null && vo.getCash() < 0) {
								cash = "" + vo.getCash();
							}
						}

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = null;
						PdfPCell d5 = null;
						PdfPCell d6 = null;
						PdfPCell d7 = null;
						PdfPCell d8 = null;
						PdfPCell d9 = null;
						PdfPCell d16 = null;
						if (vo.getGrossAmt() != null) {
							d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d4 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						if (vo.getDiscount() != null) {
							d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d5 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						if (vo.getNetAmt() != null) {
							d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d6 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						if (vo.getDeposit() != null) {
							d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d7 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						if (vo.getPreviousDeposit() != null) {
							d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d16 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						if (vo.getBillPayAmt() != null) {
							d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d8 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}

						if (vo.getRefundRef() != null && !vo.getRefundRef().equals("")) {
							d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d9 = new PdfPCell(new Paragraph("",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}

						PdfPCell d10 = new PdfPCell(new Paragraph("" + cash,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = null;
						if (vo.getAuthAmt() != null) {
							d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						} else {
							d15 = new PdfPCell(new Paragraph("0.00",
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						}
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						opdTable.addCell(d3);
						opdTable.addCell(d4);
						opdTable.addCell(d5);
						opdTable.addCell(d6);
						opdTable.addCell(d7);
						opdTable.addCell(d16);
						opdTable.addCell(d8);
						opdTable.addCell(d9);
						opdTable.addCell(d10);
						opdTable.addCell(d11);
						opdTable.addCell(d12);
						opdTable.addCell(d13);
						opdTable.addCell(d14);

						opdTable.addCell(d141);
						opdTable.addCell(d1411);

						opdTable.addCell(d17);
						opdTable.addCell(d15);

						if (vo.getGrossAmt() != null) {
							GrossAmt += vo.getGrossAmt();
							indVidualGrossAmt += vo.getGrossAmt();
						}
						if (vo.getDiscount() != null) {
							discountAmt += vo.getDiscount();
							indVidualDiscountAmt += vo.getDiscount();
						}
						if (vo.getPreviousDeposit() != null) {
							PreDisAmt += vo.getPreviousDeposit();
							indVidualPreDisAmt += vo.getPreviousDeposit();
						}
						if (vo.getNetAmt() != null) {
							netAmt += vo.getNetAmt();
							indVidualNetAmt += vo.getNetAmt();
						}
						if (vo.getDeposit() != null) {
							depositAmt += vo.getDeposit();
							indVidualDepositAmt += vo.getDeposit();
						}
						if (vo.getBillPayAmt() != null) {
							billPayAmt += vo.getBillPayAmt();
							indVidualBillPayAmt += vo.getBillPayAmt();
						}
						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}
						if (vo.getAuthAmt() != null) {
							dueAmt += vo.getAuthAmt();
							indVidualDueAmt += vo.getAuthAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}
					}

					Paragraph opdForm = new Paragraph("OPD:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(opdForm);
					document.add(table1);
					document.add(opdTable);
					PdfPTable opdTable2 = new PdfPTable(widths2);
					opdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					opdTable2.addCell(e3);
					opdTable2.addCell(e4);
					opdTable2.addCell(e5);
					opdTable2.addCell(e6);
					opdTable2.addCell(e7);
					opdTable2.addCell(e16);
					opdTable2.addCell(e8);
					opdTable2.addCell(e9);
					opdTable2.addCell(e10);
					opdTable2.addCell(e11);
					opdTable2.addCell(e12);
					opdTable2.addCell(e13);
					opdTable2.addCell(e14);

					opdTable2.addCell(e141);
					opdTable2.addCell(e1411);

					opdTable2.addCell(e17);
					opdTable2.addCell(e15);
					document.add(opdTable2);
					document.add(new Paragraph("\n"));
				}

				// 2
				if (ipdList != null && ipdList.size() > 0) {
					PdfPTable ipdTable = new PdfPTable(widths1);
					ipdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					ipdTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : ipdList) {
						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						ipdTable.addCell(d1);
						ipdTable.addCell(d111);
						ipdTable.addCell(d112);
						ipdTable.addCell(d2);
						ipdTable.addCell(d3);
						ipdTable.addCell(d4);
						ipdTable.addCell(d5);
						ipdTable.addCell(d6);
						ipdTable.addCell(d7);
						ipdTable.addCell(d16);
						ipdTable.addCell(d8);
						ipdTable.addCell(d9);
						ipdTable.addCell(d10);
						ipdTable.addCell(d11);
						ipdTable.addCell(d12);
						ipdTable.addCell(d13);
						ipdTable.addCell(d14);

						ipdTable.addCell(d141);
						ipdTable.addCell(d1411);

						ipdTable.addCell(d17);
						ipdTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph ipdForm = new Paragraph("IPD:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					ipdForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(ipdForm);
					document.add(table1);
					document.add(ipdTable);
					PdfPTable ipdTable2 = new PdfPTable(widths2);
					ipdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					ipdTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					ipdTable2.addCell(e3);
					ipdTable2.addCell(e4);
					ipdTable2.addCell(e5);
					ipdTable2.addCell(e6);
					ipdTable2.addCell(e7);
					ipdTable2.addCell(e16);
					ipdTable2.addCell(e8);
					ipdTable2.addCell(e9);
					ipdTable2.addCell(e10);
					ipdTable2.addCell(e11);
					ipdTable2.addCell(e12);
					ipdTable2.addCell(e13);
					ipdTable2.addCell(e14);
					ipdTable2.addCell(e141);
					ipdTable2.addCell(e1411);

					ipdTable2.addCell(e17);
					ipdTable2.addCell(e15);
					document.add(ipdTable2);
					document.add(new Paragraph("\n"));
				}
				// 3
				if (emgList != null && emgList.size() > 0) {
					PdfPTable emgTable = new PdfPTable(widths1);
					emgTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					emgTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : emgList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						emgTable.addCell(d1);
						emgTable.addCell(d111);
						emgTable.addCell(d112);
						emgTable.addCell(d2);
						emgTable.addCell(d3);
						emgTable.addCell(d4);
						emgTable.addCell(d5);
						emgTable.addCell(d6);
						emgTable.addCell(d7);
						emgTable.addCell(d16);
						emgTable.addCell(d8);
						emgTable.addCell(d9);
						emgTable.addCell(d10);
						emgTable.addCell(d11);
						emgTable.addCell(d12);
						emgTable.addCell(d13);
						emgTable.addCell(d14);

						emgTable.addCell(d141);
						emgTable.addCell(d1411);

						emgTable.addCell(d17);
						emgTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph emgForm = new Paragraph("Emergency:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					emgForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(emgForm);
					document.add(table1);
					document.add(emgTable);
					PdfPTable emgTable2 = new PdfPTable(widths2);
					emgTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					emgTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					emgTable2.addCell(e3);
					emgTable2.addCell(e4);
					emgTable2.addCell(e5);
					emgTable2.addCell(e6);
					emgTable2.addCell(e7);
					emgTable2.addCell(e16);
					emgTable2.addCell(e8);
					emgTable2.addCell(e9);
					emgTable2.addCell(e10);
					emgTable2.addCell(e11);
					emgTable2.addCell(e12);
					emgTable2.addCell(e13);
					emgTable2.addCell(e14);

					emgTable2.addCell(e141);
					emgTable2.addCell(e1411);

					emgTable2.addCell(e17);
					emgTable2.addCell(e15);
					document.add(emgTable2);
					document.add(new Paragraph("\n"));
				}
				// 4

				if (dacList != null && dacList.size() > 0) {
					PdfPTable dacTable = new PdfPTable(widths1);
					dacTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					dacTable.setWidthPercentage(100);

					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : dacList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						dacTable.addCell(d1);
						dacTable.addCell(d111);
						dacTable.addCell(d112);
						dacTable.addCell(d2);
						dacTable.addCell(d3);
						dacTable.addCell(d4);
						dacTable.addCell(d5);
						dacTable.addCell(d6);
						dacTable.addCell(d7);
						dacTable.addCell(d16);
						dacTable.addCell(d8);
						dacTable.addCell(d9);
						dacTable.addCell(d10);
						dacTable.addCell(d11);
						dacTable.addCell(d12);
						dacTable.addCell(d13);
						dacTable.addCell(d14);

						dacTable.addCell(d141);
						dacTable.addCell(d1411);

						dacTable.addCell(d17);
						dacTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();
						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph dacForm = new Paragraph("DayCare:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					dacForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(dacForm);
					document.add(table1);
					document.add(dacTable);
					PdfPTable dacTable2 = new PdfPTable(widths2);
					dacTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					dacTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dacTable2.addCell(e3);
					dacTable2.addCell(e4);
					dacTable2.addCell(e5);
					dacTable2.addCell(e6);
					dacTable2.addCell(e7);
					dacTable2.addCell(e16);
					dacTable2.addCell(e8);
					dacTable2.addCell(e9);
					dacTable2.addCell(e10);
					dacTable2.addCell(e11);
					dacTable2.addCell(e12);
					dacTable2.addCell(e13);
					dacTable2.addCell(e14);
					dacTable2.addCell(e141);
					dacTable2.addCell(e1411);

					dacTable2.addCell(e17);
					dacTable2.addCell(e15);
					document.add(dacTable2);
					document.add(new Paragraph("\n"));
				}
				// 5
				if (diagList != null && diagList.size() > 0) {
					PdfPTable diagTable = new PdfPTable(widths1);
					diagTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					diagTable.setWidthPercentage(100);
					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : diagList) {
						String discount = "0.0";
						if (vo != null) {
							if (vo.getDiscount() != null && vo.getDiscount() instanceof Double
									&& vo.getDiscount() > 0) {
								discount = df.format(vo.getDiscount());
							}
						}

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + discount,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						diagTable.addCell(d1);
						diagTable.addCell(d111);
						diagTable.addCell(d112);
						diagTable.addCell(d2);
						diagTable.addCell(d3);
						diagTable.addCell(d4);
						diagTable.addCell(d5);
						diagTable.addCell(d6);
						diagTable.addCell(d7);
						diagTable.addCell(d16);
						diagTable.addCell(d8);
						diagTable.addCell(d9);
						diagTable.addCell(d10);
						diagTable.addCell(d11);
						diagTable.addCell(d12);
						diagTable.addCell(d13);
						diagTable.addCell(d14);

						diagTable.addCell(d141);
						diagTable.addCell(d1411);

						diagTable.addCell(d17);
						diagTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();
						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph diagForm = new Paragraph("Diagnostics:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					diagForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(diagForm);
					document.add(table1);
					document.add(diagTable);
					PdfPTable diagTable2 = new PdfPTable(widths2);
					diagTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					diagTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diagTable2.addCell(e3);
					diagTable2.addCell(e4);
					diagTable2.addCell(e5);
					diagTable2.addCell(e6);
					diagTable2.addCell(e7);
					diagTable2.addCell(e16);
					diagTable2.addCell(e8);
					diagTable2.addCell(e9);
					diagTable2.addCell(e10);
					diagTable2.addCell(e11);
					diagTable2.addCell(e12);
					diagTable2.addCell(e13);
					diagTable2.addCell(e14);
					diagTable2.addCell(e141);
					diagTable2.addCell(e1411);

					diagTable2.addCell(e17);
					diagTable2.addCell(e15);
					document.add(diagTable2);
					document.add(new Paragraph("\n"));
				}
				// 6
				if (procList != null && procList.size() > 0) {
					PdfPTable procTable = new PdfPTable(widths1);
					procTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					procTable.setWidthPercentage(100);
					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : procList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						procTable.addCell(d1);
						procTable.addCell(d111);
						procTable.addCell(d112);
						procTable.addCell(d2);
						procTable.addCell(d3);
						procTable.addCell(d4);
						procTable.addCell(d5);
						procTable.addCell(d6);
						procTable.addCell(d7);
						procTable.addCell(d16);
						procTable.addCell(d8);
						procTable.addCell(d9);
						procTable.addCell(d10);
						procTable.addCell(d11);
						procTable.addCell(d12);
						procTable.addCell(d13);
						procTable.addCell(d14);

						procTable.addCell(d141);
						procTable.addCell(d1411);

						procTable.addCell(d17);
						procTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph procForm = new Paragraph("Procedure:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					procForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(procForm);
					document.add(table1);
					document.add(procTable);
					PdfPTable procTable2 = new PdfPTable(widths2);
					procTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					procTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					procTable2.addCell(e3);
					procTable2.addCell(e4);
					procTable2.addCell(e5);
					procTable2.addCell(e6);
					procTable2.addCell(e7);
					procTable2.addCell(e16);
					procTable2.addCell(e8);
					procTable2.addCell(e9);
					procTable2.addCell(e10);
					procTable2.addCell(e11);
					procTable2.addCell(e12);
					procTable2.addCell(e13);
					procTable2.addCell(e14);
					procTable2.addCell(e141);
					procTable2.addCell(e1411);

					procTable2.addCell(e17);
					procTable2.addCell(e15);
					document.add(procTable2);
					document.add(new Paragraph("\n"));
				}
				// 7
				if (hlckList != null && hlckList.size() > 0) {
					PdfPTable hlckTable = new PdfPTable(widths1);
					hlckTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable.setWidthPercentage(100);
					indVidualGrossAmt = 0.00;
					indVidualDiscountAmt = 0.00;
					indVidualPreDisAmt = 0.00;
					indVidualNetAmt = 0.00;
					indVidualDepositAmt = 0.00;
					indVidualBillPayAmt = 0.00;
					indVidualCashAmt = 0.00;
					indVidualDebitAmt = 0.00;
					indVidualCreditAmt = 0.00;
					indVidualChequeAmt = 0.00;
					indVidualNeftAmt = 0.00;
					indVidualDueAmt = 0.00;
					indVidualCash1Amt = 0.00;
					indVidualDebit1Amt = 0.00;
					indVidualCredit1Amt = 0.00;
					indVidualCheque1Amt = 0.00;
					indVidualNeft1Amt = 0.00;
					indVidualDue1Amt = 0.00;
					indVidualFromDepositAmt = 0.00;
					indVidualFromDeposit1Amt = 0.00;

					indVidualFromBhartPayAmt = 0.00;
					indVidualFromBhartPay1Amt = 0.00;

					indVidualFromqrPayAmt = 0.00;
					indVidualFromqrPay1Amt = 0.00;

					for (DailyCollectionVO vo : hlckList) {

						PdfPCell d1 = new PdfPCell(new Paragraph("" + vo.getPatientId(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d111 = new PdfPCell(new Paragraph("" + vo.getPatName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d112 = new PdfPCell(new Paragraph("" + vo.getFatherOrSpouseName(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d2 = new PdfPCell(new Paragraph("" + vo.getBillNO(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d3 = new PdfPCell(new Paragraph("" + vo.getBillDate(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d4 = new PdfPCell(new Paragraph("" + df.format(vo.getGrossAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d5 = new PdfPCell(new Paragraph("" + df.format(vo.getDiscount()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d6 = new PdfPCell(new Paragraph("" + df.format(vo.getNetAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d7 = new PdfPCell(new Paragraph("" + df.format(vo.getDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d16 = new PdfPCell(new Paragraph("" + df.format(vo.getPreviousDeposit()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d8 = new PdfPCell(new Paragraph("" + df.format(vo.getBillPayAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d9 = new PdfPCell(new Paragraph("" + vo.getRefundRef(),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d10 = new PdfPCell(new Paragraph("" + df.format(vo.getCash()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d11 = new PdfPCell(new Paragraph("" + df.format(vo.getDebitCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d12 = new PdfPCell(new Paragraph("" + df.format(vo.getCreditCard()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d13 = new PdfPCell(new Paragraph("" + df.format(vo.getCheque()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d14 = new PdfPCell(new Paragraph("" + df.format(vo.getNeft()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d141 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getQrCode() != null && !vo.getQrCode().equals(""))
							d141 = new PdfPCell(new Paragraph("" + df.format(vo.getQrCode()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d1411 = new PdfPCell(new Paragraph("",
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						if (vo.getBharatPay() != null && !vo.getBharatPay().equals(""))
							d1411 = new PdfPCell(new Paragraph("" + df.format(vo.getBharatPay()),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));

						PdfPCell d17 = new PdfPCell(new Paragraph("" + df.format(vo.getDepositAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						PdfPCell d15 = new PdfPCell(new Paragraph("" + df.format(vo.getAuthAmt()),
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						hlckTable.addCell(d1);
						hlckTable.addCell(d111);
						hlckTable.addCell(d112);
						hlckTable.addCell(d2);
						hlckTable.addCell(d3);
						hlckTable.addCell(d4);
						hlckTable.addCell(d5);
						hlckTable.addCell(d6);
						hlckTable.addCell(d7);
						hlckTable.addCell(d16);
						hlckTable.addCell(d8);
						hlckTable.addCell(d9);
						hlckTable.addCell(d10);
						hlckTable.addCell(d11);
						hlckTable.addCell(d12);
						hlckTable.addCell(d13);
						hlckTable.addCell(d14);

						hlckTable.addCell(d141);
						hlckTable.addCell(d1411);

						hlckTable.addCell(d17);
						hlckTable.addCell(d15);
						GrossAmt += vo.getGrossAmt();
						indVidualGrossAmt += vo.getGrossAmt();

						discountAmt += vo.getDiscount();
						indVidualDiscountAmt += vo.getDiscount();

						PreDisAmt += vo.getPreviousDeposit();
						indVidualPreDisAmt += vo.getPreviousDeposit();

						netAmt += vo.getNetAmt();
						indVidualNetAmt += vo.getNetAmt();

						depositAmt += vo.getDeposit();
						indVidualDepositAmt += vo.getDeposit();

						billPayAmt += vo.getBillPayAmt();
						indVidualBillPayAmt += vo.getBillPayAmt();

						if (vo.getCash() < 0.00) {
							cash1Amt += vo.getCash();
							indVidualCash1Amt += vo.getCash();

						} else {
							cashAmt += vo.getCash();
							indVidualCashAmt += vo.getCash();
						}
						if (vo.getDebitCard() < 0.00) {
							debit1Amt += vo.getDebitCard();
							indVidualDebit1Amt += vo.getDebitCard();
						} else {
							debitAmt += vo.getDebitCard();
							indVidualDebitAmt += vo.getDebitCard();
						}
						if (vo.getCreditCard() < 0.00) {
							credit1Amt += vo.getCreditCard();
							indVidualCredit1Amt += vo.getCreditCard();
						} else {
							creditAmt += vo.getCreditCard();
							indVidualCreditAmt += vo.getCreditCard();
						}
						if (vo.getCheque() < 0.00) {
							cheque1Amt += vo.getCheque();
							indVidualCheque1Amt += vo.getCheque();
						} else {
							chequeAmt += vo.getCheque();
							indVidualChequeAmt += vo.getCheque();
						}
						if (vo.getNeft() < 0.00) {
							neft1Amt += vo.getNeft();
							indVidualNeft1Amt += vo.getNeft();
						} else {
							neftAmt += vo.getNeft();
							indVidualNeftAmt += vo.getNeft();
						}
						if (vo.getDepositAmt() < 0.00) {
							fromDeposit1Amt += vo.getDepositAmt();
							indVidualFromDeposit1Amt += vo.getDepositAmt();
						} else {
							fromDepositAmt += vo.getDepositAmt();
							indVidualFromDepositAmt += vo.getDepositAmt();
						}

						if (vo.getQrCode() != null) {
							if (vo.getQrCode() < 0.00) {
								QrcodeAmt1Amt += vo.getQrCode();
								indVidualFromqrPay1Amt += vo.getQrCode();
							} else {
								QrcodeAmt += vo.getQrCode();
								indVidualFromqrPayAmt += vo.getQrCode();
							}
						}

						if (vo.getBharatPay() != null) {
							if (vo.getBharatPay() < 0.00) {
								bharatPay1Amt += vo.getBharatPay();
								indVidualFromBhartPay1Amt += vo.getBharatPay();
							} else {
								bharatPayAmt += vo.getBharatPay();
								indVidualFromBhartPayAmt += vo.getBharatPay();
							}
						}

						dueAmt += vo.getAuthAmt();
						indVidualDueAmt += vo.getAuthAmt();
					}
					Paragraph hlckForm = new Paragraph("HealthCheks:-",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
					hlckForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(hlckForm);
					document.add(table1);
					document.add(hlckTable);

					PdfPTable hlckTable2 = new PdfPTable(widths2);
					hlckTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable2.setWidthPercentage(100);

					PdfPCell e3 = new PdfPCell(new Paragraph("Total",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e4 = new PdfPCell(new Paragraph("" + df.format(indVidualGrossAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e5 = new PdfPCell(new Paragraph("" + df.format(indVidualDiscountAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e6 = new PdfPCell(new Paragraph("" + df.format(indVidualNetAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e7 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e16 = new PdfPCell(new Paragraph("" + df.format(indVidualDepositAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e8 = new PdfPCell(new Paragraph("" + df.format(indVidualBillPayAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e9 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e10 = new PdfPCell(new Paragraph("" + df.format(indVidualCashAmt + indVidualCash1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e11 = new PdfPCell(new Paragraph("" + df.format(indVidualDebitAmt + indVidualDebit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e12 = new PdfPCell(new Paragraph("" + df.format(indVidualCreditAmt + indVidualCredit1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e13 = new PdfPCell(new Paragraph("" + df.format(indVidualChequeAmt + indVidualCheque1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e14 = new PdfPCell(new Paragraph("" + df.format(indVidualNeftAmt + indVidualNeft1Amt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e141 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromqrPayAmt + indVidualFromqrPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e1411 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromBhartPayAmt + indVidualFromBhartPay1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));

					PdfPCell e17 = new PdfPCell(
							new Paragraph("" + df.format(indVidualFromDepositAmt + indVidualFromDeposit1Amt),
									FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell e15 = new PdfPCell(new Paragraph("" + df.format(indVidualDueAmt),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e141.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e1411.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					hlckTable2.addCell(e3);
					hlckTable2.addCell(e4);
					hlckTable2.addCell(e5);
					hlckTable2.addCell(e6);
					hlckTable2.addCell(e7);
					hlckTable2.addCell(e16);
					hlckTable2.addCell(e8);
					hlckTable2.addCell(e9);
					hlckTable2.addCell(e10);
					hlckTable2.addCell(e11);
					hlckTable2.addCell(e12);
					hlckTable2.addCell(e13);
					hlckTable2.addCell(e14);
					hlckTable2.addCell(e141);
					hlckTable2.addCell(e1411);
					hlckTable2.addCell(e17);
					hlckTable2.addCell(e15);
					document.add(hlckTable2);
					document.add(new Paragraph("\n"));
				}
				document.newPage();
				document.add(new Paragraph("\n"));
				Paragraph pForm2 = new Paragraph(header,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				pForm2.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm2);
				Paragraph pForm3 = new Paragraph(subHeader,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, Color.BLACK));
				pForm3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm3);
				document.add(new Paragraph("\n"));
				float[] widths3 = { 0.10f, 0.10f, 0.60f, 0.10f, 0.10f };
				PdfPTable table3 = new PdfPTable(widths3);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				PdfPCell f1 = new PdfPCell(new Paragraph("Cashier Id",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell f2 = new PdfPCell(new Paragraph("" + userName1,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				PdfPCell f3 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell f4 = new PdfPCell(new Paragraph("Report Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell f5 = new PdfPCell(new Paragraph("" + currentDate,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				f1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				f5.disableBorderSide(Rectangle.BOX);
				table3.addCell(f1);
				table3.addCell(f2);
				table3.addCell(f3);
				table3.addCell(f4);
				table3.addCell(f5);
				document.add(new Paragraph("\n"));

				PdfPCell g1 = new PdfPCell(new Paragraph("From Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell g2 = new PdfPCell(new Paragraph("" + sdf.format(fromDate),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				PdfPCell g3 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell g4 = new PdfPCell(new Paragraph("To Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell g5 = new PdfPCell(new Paragraph("" + sdf.format(toDate),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				g1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g1.disableBorderSide(Rectangle.BOX);
				g2.disableBorderSide(Rectangle.BOX);
				g3.disableBorderSide(Rectangle.BOX);
				g4.disableBorderSide(Rectangle.BOX);
				g5.disableBorderSide(Rectangle.BOX);
				table3.addCell(g1);
				table3.addCell(g2);
				table3.addCell(g3);
				table3.addCell(g4);
				table3.addCell(g5);
				document.add(table3);

				float[] widths4 = { 0.142f, 0.142f, 0.142f, 0.142f, 0.142f, 0.142f, 0.142f, 0.142f, 0.142f, 0.142f };
				PdfPTable table4 = new PdfPTable(widths4);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);

				PdfPCell h1 = new PdfPCell(new Paragraph("Description",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h2 = new PdfPCell(
						new Paragraph("Cash", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h3 = new PdfPCell(new Paragraph("Debit Card",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h4 = new PdfPCell(new Paragraph("Credit Card",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h5 = new PdfPCell(new Paragraph("Cheque",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h6 = new PdfPCell(
						new Paragraph("NEFT", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h61 = new PdfPCell(new Paragraph("QRCODE",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h611 = new PdfPCell(new Paragraph("BharatPe",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h8 = new PdfPCell(new Paragraph("From Deposit",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell h7 = new PdfPCell(new Paragraph("Total",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				h1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h61.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h611.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(h1);
				table4.addCell(h2);
				table4.addCell(h3);
				table4.addCell(h4);
				table4.addCell(h5);
				table4.addCell(h6);
				table4.addCell(h61);
				table4.addCell(h611);

				table4.addCell(h8);
				table4.addCell(h7);

				Double totalPaidAmt = cashAmt + debitAmt + creditAmt + chequeAmt + neftAmt + QrcodeAmt + bharatPayAmt;
				PdfPCell i1 = new PdfPCell(new Paragraph("Bills/Receipts",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i2 = new PdfPCell(new Paragraph("" + df.format(cashAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i3 = new PdfPCell(new Paragraph("" + df.format(debitAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i4 = new PdfPCell(new Paragraph("" + df.format(creditAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i5 = new PdfPCell(new Paragraph("" + df.format(chequeAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i6 = new PdfPCell(new Paragraph("" + df.format(neftAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i61 = new PdfPCell(new Paragraph("" + df.format(QrcodeAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i611 = new PdfPCell(new Paragraph("" + df.format(bharatPayAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i8 = new PdfPCell(new Paragraph("" + df.format(fromDepositAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell i7 = new PdfPCell(new Paragraph("" + df.format(totalPaidAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				i1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				i2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i61.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i611.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(i1);
				table4.addCell(i2);
				table4.addCell(i3);
				table4.addCell(i4);
				table4.addCell(i5);
				table4.addCell(i6);
				table4.addCell(i61);
				table4.addCell(i611);

				table4.addCell(i8);
				table4.addCell(i7);

				Double refundAmt = cash1Amt + debit1Amt + credit1Amt + cheque1Amt + neft1Amt + QrcodeAmt1Amt
						+ bharatPay1Amt;
				PdfPCell j1 = new PdfPCell(new Paragraph("Cancelled Bills/Receipts",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j2 = new PdfPCell(new Paragraph("" + df.format(cash1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j3 = new PdfPCell(new Paragraph("" + df.format(debit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j4 = new PdfPCell(new Paragraph("" + df.format(credit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j5 = new PdfPCell(new Paragraph("" + df.format(cheque1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j6 = new PdfPCell(new Paragraph("" + df.format(neft1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j61 = new PdfPCell(new Paragraph("" + df.format(QrcodeAmt1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j611 = new PdfPCell(new Paragraph("" + df.format(bharatPay1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j8 = new PdfPCell(new Paragraph("" + df.format(fromDeposit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell j7 = new PdfPCell(new Paragraph("" + df.format(refundAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				j1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				j2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j61.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j611.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(j1);
				table4.addCell(j2);
				table4.addCell(j3);
				table4.addCell(j4);
				table4.addCell(j5);
				table4.addCell(j6);
				table4.addCell(j61);
				table4.addCell(j611);
				table4.addCell(j8);
				table4.addCell(j7);

				Double PaidAmtWthRefund = cashAmt + debitAmt + creditAmt + chequeAmt + neftAmt + QrcodeAmt
						+ bharatPayAmt
						+ (cash1Amt + debit1Amt + credit1Amt + cheque1Amt + neft1Amt + QrcodeAmt1Amt + bharatPay1Amt);
				PdfPCell k1 = new PdfPCell(new Paragraph("Total",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k2 = new PdfPCell(new Paragraph("" + df.format(cashAmt + cash1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k3 = new PdfPCell(new Paragraph("" + df.format(debitAmt + debit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k4 = new PdfPCell(new Paragraph("" + df.format(creditAmt + credit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k5 = new PdfPCell(new Paragraph("" + df.format(chequeAmt + cheque1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k6 = new PdfPCell(new Paragraph("" + df.format(neftAmt + neft1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k61 = new PdfPCell(new Paragraph("" + df.format(QrcodeAmt + QrcodeAmt1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k611 = new PdfPCell(new Paragraph("" + df.format(bharatPayAmt + bharatPay1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k8 = new PdfPCell(new Paragraph("" + df.format(fromDepositAmt + fromDeposit1Amt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell k7 = new PdfPCell(new Paragraph("" + df.format(PaidAmtWthRefund),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				k1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k61.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k611.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(k1);
				table4.addCell(k2);
				table4.addCell(k3);
				table4.addCell(k4);
				table4.addCell(k5);
				table4.addCell(k6);
				table4.addCell(k61);
				table4.addCell(k611);
				table4.addCell(k8);
				table4.addCell(k7);
				document.add(table4);
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));

				float[] widths5 = { 0.30f, 0.10f, 0.10f, 0.10f, 0.30f };
				PdfPTable table5 = new PdfPTable(widths5);
				table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table5.setWidthPercentage(100);

				PdfPCell l1 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell l2 = new PdfPCell(new Paragraph("Denomination",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell l3 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell l4 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell l5 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				l1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				l2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l1.disableBorderSide(Rectangle.BOX);
				l2.disableBorderSide(Rectangle.RIGHT);
				l3.disableBorderSide(Rectangle.LEFT);
				l3.disableBorderSide(Rectangle.RIGHT);
				l4.disableBorderSide(Rectangle.LEFT);
				l5.disableBorderSide(Rectangle.BOX);
				table5.addCell(l1);
				table5.addCell(l2);
				table5.addCell(l3);
				table5.addCell(l4);
				table5.addCell(l5);

				PdfPCell m1 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell m2 = new PdfPCell(new Paragraph("Particular",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell m3 = new PdfPCell(new Paragraph("Count",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell m4 = new PdfPCell(new Paragraph("Total",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell m5 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				m1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m1.disableBorderSide(Rectangle.BOX);
				m5.disableBorderSide(Rectangle.BOX);
				table5.addCell(m1);
				table5.addCell(m2);
				table5.addCell(m3);
				table5.addCell(m4);
				table5.addCell(m5);

				int a[] = new int[] { 2000, 500, 100, 50, 20, 10, 5, 2, 1 };
				for (int ii = 0; ii < a.length; ii++) {
					PdfPCell n1 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell n2 = new PdfPCell(new Paragraph("" + a[ii] + "*",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
					PdfPCell n3 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell n4 = new PdfPCell(
							new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
					PdfPCell n5 = new PdfPCell(new Paragraph("",
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
					n1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n1.disableBorderSide(Rectangle.BOX);
					n5.disableBorderSide(Rectangle.BOX);
					table5.addCell(n1);
					table5.addCell(n2);
					table5.addCell(n3);
					table5.addCell(n4);
					table5.addCell(n5);
				}

				PdfPCell o1 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell o2 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				PdfPCell o3 = new PdfPCell(new Paragraph("Total",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell o4 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, Color.BLACK)));
				PdfPCell o5 = new PdfPCell(
						new Paragraph("", FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, Color.BLACK)));
				o1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o1.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o5.disableBorderSide(Rectangle.BOX);
				table5.addCell(o1);
				table5.addCell(o2);
				table5.addCell(o3);
				table5.addCell(o4);
				table5.addCell(o5);
				document.add(table5);
				document.close();
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
	}
	
	public ArrayList getScrollReportData(Date fromDate,Date toDate,String userName,Date fromDateAndTime,Date toDateAndTime){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<CorporatePaymentTbl>	list1		=	new ArrayList();
		ArrayList<RefundHeaderTbl>		list2		=	new ArrayList();
		ArrayList<CreditNoteTbl>		list3		=	new ArrayList();
		ArrayList<RegistrationPaymentTbl>	list4	=	new ArrayList();
		ArrayList<ReturnedServiceDrugsHeaderTbl>	list5	=	new ArrayList();
		ArrayList<SplDepModeTbl>	list6	=	new ArrayList();
		ArrayList<DepositRefundTbl>	list7	=	new ArrayList();
		ArrayList<PatientPrivilegeCardRenewalTbl>	list8	=	new ArrayList();
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat		sdf2=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		
		
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'OPCS%' or p.receiptId like 'IPAR%' or p.receiptId like 'IPRC%' or p.receiptId like 'PHCS%' or p.receiptId like 'IPPH%') and p.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and p.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				vo.setBillNO(bean.getReceiptId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				Double discount	=	0.00;
				Double paidAmt	=	0.00;
				Double authAmt	=	0.00;
				if(bean.getReceiptId().contains("OPCS") || bean.getReceiptId().contains("PHCS")){
					Double dis	=	(Double)session.createQuery("select sum(d.totalDiscountAmount) from  DiscountHeaderTbl d where d.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").uniqueResult();
					if(dis==null || dis==0){
						dis	=	(Double)session.createQuery("select sum(ph.discountAmount) from  PharStockIssueHeaderTbl ph where ph.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").uniqueResult();
					}
					
					if(dis!=null){
						discount	=	dis;
					}if(bean.getTotalAmount()!=null){
						paidAmt	=	bean.getTotalAmount();
					}
					if(bean.getAuthorizeAmount()!=null){
						authAmt	=	bean.getAuthorizeAmount();
					}
					
					vo.setGrossAmt(paidAmt+authAmt+discount);
					vo.setDiscount(discount);
					vo.setNetAmt(paidAmt+authAmt);
					vo.setPreviousDeposit(0.00);
					vo.setDeposit(0.00);
					vo.setBillPayAmt(paidAmt+authAmt);
					vo.setInComingPay(0.00);
					vo.setAuthAmt(authAmt);
					vo.setRefundRef("");
				}else if(bean.getReceiptId().contains("IPRC")){
					
					Double gAmt		=	(Double)session.createQuery("select sum(ep.confirmedQty*ep.servicePrice) from  EpisodeServiceRenderedTbl ep where ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.generatedTime <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					Double dis		=	(Double)session.createQuery("select sum(d.totalDiscountAmount) from  DiscountHeaderTbl d where d.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"' and (d.generatedTime) <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					Double preDepst	=	(Double)session.createQuery("select sum(pay.totalAmount) from  PaymentDetailsTbl pay where pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and (pay.generatedTime) <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					if(gAmt!=null){
						vo.setGrossAmt(gAmt);
					}else{
						vo.setGrossAmt(0.00);
					}
					if(dis!=null){
						vo.setDiscount(dis);
					}else{
						vo.setDiscount(0.00);
					}
					if(preDepst!=null){
						vo.setPreviousDeposit(preDepst);
					}else{
						vo.setPreviousDeposit(0.00);
					}
					vo.setDeposit(0.00);
					vo.setNetAmt(vo.getGrossAmt()-vo.getDiscount());
					vo.setBillPayAmt(vo.getNetAmt()-vo.getPreviousDeposit());
					vo.setInComingPay(0.00);
					vo.setAuthAmt(vo.getNetAmt()-vo.getBillPayAmt());
					vo.setRefundRef("");
				}else if(bean.getReceiptId().contains("IPAR") || bean.getReceiptId().contains("IPPH")){
					
					
					Double gAmt		=	(Double)session.createQuery("select sum(ep.confirmedQty*ep.servicePrice) from  EpisodeServiceRenderedTbl ep where ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and (ep.generatedTime) <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					Double dis		=	(Double)session.createQuery("select sum(d.totalDiscountAmount) from  DiscountHeaderTbl d where d.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"' and (d.generatedTime) <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					Double preDepst	=	(Double)session.createQuery("select sum(pay.totalAmount) from  PaymentDetailsTbl pay where pay.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and pay.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and (pay.generatedTime) <='"+sdf2.format(bean.getGeneratedTime())+"'").uniqueResult();
					if(gAmt!=null){
						vo.setGrossAmt(gAmt);
					}else{
						vo.setGrossAmt(0.00);
					}
					if(dis!=null){
						vo.setDiscount(dis);
					}else{
						vo.setDiscount(0.00);
					}
					if(preDepst!=null){
						vo.setPreviousDeposit(preDepst);
					}else{
						vo.setPreviousDeposit(0.00);
					}
					vo.setDeposit(bean.getTotalAmount());
					
					vo.setNetAmt(vo.getGrossAmt()-vo.getDiscount());
					vo.setBillPayAmt(vo.getNetAmt()-vo.getPreviousDeposit());
					vo.setInComingPay(0.00);
					vo.setAuthAmt(vo.getNetAmt()-vo.getBillPayAmt());
					vo.setRefundRef("");
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									vo.setCash(pay.getAmount());
								}else{
									Double	cash	=	vo.getCash();
									vo.setCash(cash+pay.getAmount());
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1002://credit card
								if(vo.getCreditCard()==null){
									vo.setCreditCard(pay.getAmount());
								}else{
									Double	credit	=	vo.getCreditCard();
									vo.setCreditCard(credit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(pay.getAmount());
								}else{
									Double	debit	=	vo.getDebitCard();
									vo.setDebitCard(debit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(pay.getAmount());
								}else{
									Double	cheque	=	vo.getCheque();
									vo.setCheque(cheque+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								
								vo.setDepositAmt(0.00);
								break;
							case 1006://Online
								if(vo.getNeft()==null){
									vo.setNeft(pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								
								vo.setDepositAmt(0.00);
								break;
							case 1007://Deposit
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getDepositAmt()==null){
									vo.setDepositAmt(pay.getAmount());
								}else{
									Double	deposit	=	vo.getDepositAmt();
									vo.setDepositAmt(deposit+pay.getAmount());
								}
								break;	
								
							case 1008://BharatPay
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								vo.setDepositAmt(0.00);
								if(vo.getQrCode()==null){
									vo.setQrCode(pay.getAmount());
								}else{
									Double	bhPay	=	vo.getQrCode();
									vo.setQrCode(bhPay+pay.getAmount());
								}
								break;	
								
							case 1009://BharatPay
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								vo.setDepositAmt(0.00);
								if(vo.getBharatPay()==null){
									vo.setBharatPay(pay.getAmount());
								}else{
									Double	bhPay	=	vo.getBharatPay();
									vo.setBharatPay(bhPay+pay.getAmount());
								}
								break;	
						}
					}
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			//corporate payment
			StringBuffer queryBuf1  		= 	new StringBuffer("from CorporatePaymentTbl c where c.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and c.generateDate >= '"+sdf2.format(fromDateAndTime)+"' and c.generateDate < '"+sdf2.format(toDateAndTime)+"'");
			}
			list1	=	(ArrayList<CorporatePaymentTbl>)session.createQuery(queryBuf1.toString()).list();
			for(CorporatePaymentTbl bean : list1){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getCorporatePaymentId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}	
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				Double corDiscount	=	0.00;
				Double paidAmt	=	0.00;
				if(bean.getDisallowance()!=null){
					corDiscount	=	corDiscount + bean.getDisallowance();
				}
				if(bean.getDiscount()!=null){
					corDiscount	=	corDiscount + bean.getDiscount();
				}
				if(bean.getTds()!=null){
					corDiscount	=	corDiscount + bean.getTds();
				}
				if(bean.getNetAmount()!=null){
					paidAmt	=	bean.getNetAmount();
				}
				if(bean.getAmount()!=null){
					vo.setGrossAmt(bean.getAmount());
				}
				vo.setDiscount(corDiscount);
				vo.setNetAmt(bean.getAmount() - corDiscount);
				vo.setDeposit(0.00);
				vo.setPreviousDeposit(0.00);
				vo.setBillPayAmt(bean.getAmount() - corDiscount);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				vo.setRefundRef("");
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGenerateDate()));
				if(bean.getPaymentMode().equalsIgnoreCase("cheque")){
					vo.setCheque(paidAmt);
					vo.setNeft(0.00);
				}else if(bean.getPaymentMode().equalsIgnoreCase("onlineTrn")){
					vo.setNeft(paidAmt);
					vo.setCheque(0.00);
				}else{
					vo.setNeft(0.00);
					vo.setCheque(0.00);
				}
				vo.setCash(0.00);
				vo.setDepositAmt(0.00);
				vo.setCreditCard(0.00);
				vo.setDebitCard(0.00);
				finalList.add(vo);
			}
			//opd refund
			StringBuffer queryBuf2	=	 new StringBuffer("from RefundHeaderTbl f where f.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf2.append(" and f.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and f.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list2	=	(ArrayList<RefundHeaderTbl>)session.createQuery(queryBuf2.toString()).list();
			for(RefundHeaderTbl bean : list2){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getRefundId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getPatientPaymentHeaderTbl()!=null){
					vo.setRefundRef(bean.getPatientPaymentHeaderTbl().getBillNo());
				}
				vo.setGrossAmt(0.00);
				vo.setDiscount(0.00);
				vo.setNetAmt(0.00);
				vo.setDeposit(0.00);
				vo.setPreviousDeposit(0.000);
				vo.setBillPayAmt(0.00);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				
				
				ArrayList<MultiModeRefundDetailsTbl> refundMode	= 		new ArrayList<MultiModeRefundDetailsTbl>();
				refundMode			=	(ArrayList<MultiModeRefundDetailsTbl>)session.createQuery("from MultiModeRefundDetailsTbl r where r.refundHeaderTbl.refundId='"+bean.getRefundId()+"'").list();
				for(MultiModeRefundDetailsTbl pay : refundMode){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									vo.setCash(-pay.getAmount());
								}else{
									Double	cash	=	vo.getCash();
									vo.setCash(cash-pay.getAmount());
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
							case 1002://credit card
								if(vo.getCreditCard()==null){
									vo.setCreditCard(-pay.getAmount());
								}else{
									Double	credit	=	vo.getCreditCard();
									vo.setCreditCard(credit-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(-pay.getAmount());
								}else{
									Double	debit	=	vo.getDebitCard();
									vo.setDebitCard(debit-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(-pay.getAmount());
								}else{
									Double	cheque	=	vo.getCheque();
									vo.setCheque(cheque-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(-pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1006://online
								if(vo.getNeft()==null){
									vo.setNeft(-pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
						}
					}
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
			StringBuffer queryBuf3	=	 new StringBuffer("from CreditNoteTbl c where c.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf3.append(" and c.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and c.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list3	=	(ArrayList<CreditNoteTbl>)session.createQuery(queryBuf3.toString()).list();
			for(CreditNoteTbl bean : list3){
				DailyCollectionVO vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getCreditNoteId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				vo.setRefundRef("");
				vo.setGrossAmt(0.00);
				vo.setDiscount(0.00);
				vo.setNetAmt(0.00);
				vo.setDeposit(0.00);
				vo.setPreviousDeposit(0.00);
				vo.setBillPayAmt(0.00);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeId()==1001){
					vo.setCash(-bean.getCreditNoteAmount());
					vo.setCheque(0.00);
					vo.setNeft(0.00);
				}else if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeId()==1004){
					vo.setCheque(-bean.getCreditNoteAmount());
					vo.setCash(0.00);
					vo.setNeft(0.00);
				}else if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeId()==1006){
					vo.setNeft(-bean.getCreditNoteAmount());
					vo.setCash(0.00);
					vo.setCheque(0.00);
				}else{
					vo.setCash(-bean.getCreditNoteAmount());
					vo.setCheque(0.00);
					vo.setNeft(0.00);
				}
				vo.setCreditCard(0.00);
				vo.setDebitCard(0.00);
				vo.setDepositAmt(0.00);
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
			//Registration Amount
			StringBuffer queryBuf4	=	 new StringBuffer("from RegistrationPaymentTbl reg where reg.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" and reg.paymentTime >= '"+sdf2.format(fromDateAndTime)+"' and reg.paymentTime < '"+sdf2.format(toDateAndTime)+"'");
				
			}
			list4	=	(ArrayList<RegistrationPaymentTbl>)session.createQuery(queryBuf4.toString()).list();
			Double grossAmt	=	0.00;
			Double discAmt	=	0.00;
			Double netAmt	=	0.00;
			Double UPIPayment = 0.00;
			for(RegistrationPaymentTbl bean:list4){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				grossAmt	=	0.00;
				//Double paidAmt	=	0.00;
				if(bean.getPaymentAmount()!=null){
					grossAmt =	bean.getPaymentAmount();
				}
				discAmt	=	0.00;
				if(bean.getDiscAmount()!=null){
					discAmt =	bean.getDiscAmount();
				}else{
					discAmt	=	0.00;
				}
				if(bean.getNetAmount()!=null){
					netAmt =	bean.getNetAmount();
				}else{
					netAmt	=	0.00;
				}
				if(bean.getMasterPaymentModeTbl()!=null){
					UPIPayment= bean.getPaymentAmount();
					
				}
				
				netAmt = grossAmt-discAmt;
			
				vo.setBillNO(bean.getRegistrationPaymentId().toString());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				vo.setGrossAmt(grossAmt);
				vo.setDiscount(discAmt);
				vo.setNetAmt(netAmt);
				vo.setPreviousDeposit(0.00);
				vo.setDeposit(0.00);
				vo.setBillPayAmt(netAmt);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				vo.setRefundRef("");
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getPaymentDate()));
				if(bean.getMasterPaymentModeTbl()!=null){
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Cash")){
						vo.setCash(netAmt);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Credit Card")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(netAmt);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Debit Card")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(netAmt);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("CHEQUE")){
						vo.setCash(0.00);
						vo.setCheque(netAmt);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Online")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("NEFT Payment")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(netAmt);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Deposit")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(netAmt);
						vo.setBharatPay(0.00);
					}
					
					
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("BharatPe")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(netAmt);
					}
					
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("UPI Payment")){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(UPIPayment);
					}
					
					
				}
				finalList.add(vo);
			}
			
			//Special Deposit Amount
			StringBuffer queryBuf6	=	 new StringBuffer("from SplDepModeTbl spl where ( spl.generatedBy like '"+userName+"' or spl.updatedBy like '"+userName+"' ) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf6.append(" and spl.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and spl.generatedTime < '"+sdf2.format(toDateAndTime)+"' order by splDepModeId desc");
			}
			list6	=	(ArrayList<SplDepModeTbl>)session.createQuery(queryBuf6.toString()).list();
			Double netAmt1	=	0.00;
			for(SplDepModeTbl bean:list6){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				if(bean.getAmount()!=null){
					netAmt1 = bean.getAmount();
					vo.setGrossAmt(netAmt1);
					vo.setNetAmt(netAmt1);
					vo.setBillPayAmt(netAmt1);
				}else{
					vo.setGrossAmt(0.00);
					vo.setNetAmt(0.00);
					vo.setBillPayAmt(0.00);
				}
				vo.setBillNO(bean.getSplDepHeaderTbl().getSplDepHeaderId().toString());
				if(bean.getSplDepHeaderTbl().getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getSplDepHeaderTbl().getPatientDetailsTbl()));
					if(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName()!=null && !bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName());
					}else if(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName()!=null && !bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName());
					}
				}
				vo.setEpisodeType("SPECIALDEPOSIT");
				vo.setDiscount(0.00);
				vo.setPreviousDeposit(0.00);
				vo.setDeposit(0.00);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				vo.setRefundRef("");
				if(bean.getGeneratedBy()!=null){
					vo.setUserName(bean.getGeneratedBy());
				}else if(bean.getUpdatedBy()!=null){
					vo.setUserName(bean.getUpdatedBy());
				}
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				if(bean.getMasterPaymentModeTbl()!=null){
					if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1001){
						vo.setCash(netAmt1);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1002){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(netAmt1);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1003){
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(netAmt1);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1004){//Cheque
						vo.setCash(0.00);
						vo.setCheque(netAmt1);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1005){//Neft
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(netAmt1);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1006){//Online
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(netAmt1);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1007){//Deposit
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
						vo.setDepositAmt(netAmt1);
					}
					else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1008){//Bharat Pay
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
						vo.setQrCode(netAmt1);
					}
					
					else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1009){//Bharat Pay
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
						vo.setQrCode(0.00);
						vo.setBharatPay(0.00);
						vo.setQrCode(0.00);
						vo.setBharatPay(netAmt1);
					}
				}
				finalList.add(vo);
			}
			
			//Special Deposit Refund Amount
			
			StringBuffer queryBuf7	=	 new StringBuffer("from DepositRefundTbl f where f.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf7.append(" and f.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and f.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list7	=	(ArrayList<DepositRefundTbl>)session.createQuery(queryBuf7.toString()).list();
			for(DepositRefundTbl bean : list7){
				DailyCollectionVO	vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getRefundId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
				}
				vo.setEpisodeType("SPECIALDEPOSIT");
				
				vo.setRefundRef("");
				vo.setGrossAmt(0.00);
				vo.setDiscount(0.00);
				vo.setNetAmt(0.00);
				vo.setDeposit(0.00);
				vo.setPreviousDeposit(0.000);
				vo.setBillPayAmt(0.00);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
				ArrayList<DepositRefundDetailsTbl> depositRefund	= 		new ArrayList<DepositRefundDetailsTbl>();
				depositRefund			=	(ArrayList<DepositRefundDetailsTbl>)session.createQuery("from DepositRefundDetailsTbl r where r.depositRefundTbl.refundId='"+bean.getRefundId()+"'").list();
				for(DepositRefundDetailsTbl pay : depositRefund){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									vo.setCash(-pay.getAmount());
								}else{
									Double	cash	=	vo.getCash();
									vo.setCash(cash-pay.getAmount());
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
							case 1002://credit card
								//vo.setCreditCard(pay.getAmount());
								if(vo.getCreditCard()==null){
									vo.setCreditCard(-pay.getAmount());
								}else{
									Double	credit	=	vo.getCreditCard();
									vo.setCreditCard(credit-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(-pay.getAmount());
								}else{
									Double	debit	=	vo.getDebitCard();
									vo.setDebitCard(debit-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(-pay.getAmount());
								}else{
									Double	cheque	=	vo.getCheque();
									vo.setCheque(cheque-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								
								vo.setDepositAmt(0.00);
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(-pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;	
							case 1006://Online
								if(vo.getNeft()==null){
									vo.setNeft(-pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft-pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getQrCode()==null){
									vo.setQrCode(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								break;
								
							case 1008://BharatPay
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								
								if(vo.getBharatPay()==null){
									vo.setBharatPay(0.00);
								}
								vo.setDepositAmt(0.00);
								if(vo.getQrCode()==null){
									vo.setQrCode(pay.getAmount());
								}else{
									Double	bhPay	=	vo.getQrCode();
									vo.setQrCode(bhPay+pay.getAmount());
								}
								break;	
								
							case 1009://BharatPay
								//vo.setNeft(pay.getAmount());
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								vo.setDepositAmt(0.00);
								if(vo.getBharatPay()==null){
									vo.setBharatPay(pay.getAmount());
								}else{
									Double	bhPay	=	vo.getBharatPay();
									vo.setBharatPay(bhPay+pay.getAmount());
								}
								break;	
						}
					}
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
			StringBuffer queryBuf5	=	 new StringBuffer("from ReturnedServiceDrugsHeaderTbl c where c.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf5.append(" and c.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and c.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list5	=	(ArrayList<ReturnedServiceDrugsHeaderTbl>)session.createQuery(queryBuf5.toString()).list();
			for(ReturnedServiceDrugsHeaderTbl bean : list5){
				DailyCollectionVO vo	=	new DailyCollectionVO();
				vo.setBillNO(bean.getReturnedId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getInvoiceNo()!=null && !bean.getPatientDetailsTbl().getInvoiceNo().equals("")){
					vo.setRefundRef(bean.getPatientDetailsTbl().getInvoiceNo());
				}else{
					vo.setRefundRef("");
				}
				if(bean.getMasterPaymentModeTbl()!=null){
					if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1001){//Cash
						vo.setCash(-bean.getReturnedAmount());
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1002){//C.Card
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(-bean.getReturnedAmount());
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1003){//Debit Card
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(-bean.getReturnedAmount());
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1004){//Cheque
						vo.setCash(0.00);
						vo.setCheque(-bean.getReturnedAmount());
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1005){//Neft
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(-bean.getReturnedAmount());
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1006){//Online
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(-bean.getReturnedAmount());
						vo.setDepositAmt(0.00);
					}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1007){//Deposit
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDepositAmt(-bean.getReturnedAmount());
					}
				vo.setGrossAmt(0.00);
				vo.setDiscount(0.00);
				vo.setNetAmt(0.00);
				vo.setDeposit(0.00);
				vo.setPreviousDeposit(0.00);
				vo.setBillPayAmt(0.00);
				vo.setInComingPay(0.00);
				vo.setAuthAmt(0.00);
			
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			//Privilege Card Renewal
			StringBuffer queryBuf8	=	 new StringBuffer("from PatientPrivilegeCardRenewalTbl reg where reg.generatedBy like '"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf8.append(" and reg.generatedTime >= '"+sdf2.format(fromDateAndTime)+"' and reg.generatedTime < '"+sdf2.format(toDateAndTime)+"'");
			}
			list8	=	(ArrayList<PatientPrivilegeCardRenewalTbl>)session.createQuery(queryBuf8.toString()).list();
			netAmt	=	0.00;
			if(list8!=null && list8.size()>0){
				for(PatientPrivilegeCardRenewalTbl bean1:list8){
					DailyCollectionVO vo1	=	 new DailyCollectionVO();
					if(bean1.getRenewalCharge()!=null){
						netAmt = bean1.getRenewalCharge();
						vo1.setGrossAmt(bean1.getRenewalCharge());
					}else{
						vo1.setGrossAmt(0.00);
					}
					vo1.setDiscount(0.00);
					vo1.setNetAmt(netAmt);
					vo1.setBillNO(bean1.getPrivilegeCardRenewalId().toString());
					if(bean1.getPatientDetailsTbl()!=null){
						vo1.setPatientId(bean1.getPatientDetailsTbl().getPatientId());
						vo1.setPatName(util.getPatientFullName(bean1.getPatientDetailsTbl()));
						if(bean1.getPatientDetailsTbl().getSpouseName()!=null && !bean1.getPatientDetailsTbl().getSpouseName().equals("")){
							vo1.setFatherOrSpouseName(bean1.getPatientDetailsTbl().getSpouseName());
						}else if(bean1.getPatientDetailsTbl().getFatherName()!=null && !bean1.getPatientDetailsTbl().getFatherName().equals("")){
							vo1.setFatherOrSpouseName(bean1.getPatientDetailsTbl().getFatherName());
						}
					}
					vo1.setEpisodeType("Privilege Card Renewal");
					vo1.setPreviousDeposit(0.00);
					vo1.setDeposit(0.00);
					vo1.setBillPayAmt(vo1.getNetAmt());
					vo1.setInComingPay(0.00);
					vo1.setAuthAmt(0.00);
					vo1.setRefundRef("");
					vo1.setUserName(bean1.getGeneratedBy());
					vo1.setBillDate(sdf.format(bean1.getGeneratedDate()));
					if(bean1.getMasterPaymentModeTbl()!=null){
						if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1001){//Cash
							vo1.setCash(netAmt);
							vo1.setCheque(0.00);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(0.00);
							vo1.setNeft(0.00);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1002){//C.Card
							vo1.setCash(0.00);
							vo1.setCheque(0.00);
							vo1.setCreditCard(netAmt);
							vo1.setDebitCard(0.00);
							vo1.setNeft(0.00);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1003){//Debit Card
							vo1.setCash(0.00);
							vo1.setCheque(0.00);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(netAmt);
							vo1.setNeft(0.00);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1004){//Cheque
							vo1.setCash(0.00);
							vo1.setCheque(netAmt);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(0.00);
							vo1.setNeft(0.00);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1005){//Neft
							vo1.setCash(0.00);
							vo1.setCheque(0.00);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(0.00);
							vo1.setNeft(netAmt);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1006){//Online
							vo1.setCash(0.00);
							vo1.setCheque(0.00);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(0.00);
							vo1.setNeft(netAmt);
							vo1.setDepositAmt(0.00);
						}else if(bean1.getMasterPaymentModeTbl().getPaymentModeId()==1007){//Deposit
							vo1.setCash(0.00);
							vo1.setCheque(0.00);
							vo1.setCreditCard(0.00);
							vo1.setDebitCard(0.00);
							vo1.setNeft(0.00);
							vo1.setDepositAmt(netAmt);
						}
					}
					finalList.add(vo1);
				}
			}
			//session.getTransaction().commit();
		}
		}catch(Exception e){
			//session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	/*public ArrayList dailyCollectionReportUsingProcedure(Date fromDate,Date toDate){
		
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList<DailyCollectionVO>();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				StringBuffer queryBuf = new StringBuffer("select * from table(daily_collection_report('"+S1+"','"+S2+"'))");
				queryBuf.append(" tab (patient_id,encouter_id,patient_name,splty,bill_no,deposit,setteled_against_bill,paid_against_credit_bill,paid_amount,payment_mode,bill_date,user_name,v_epi_type,v_building_desc,v_floor_desc )");
				
				queryBuf.append("where  payment_mode != 'Deposit'");
				
				Query query = session.createSQLQuery(queryBuf.toString());
				ArrayList	list	=	(ArrayList)query.list();
				Iterator it	=	list.iterator();
				Map<String, Double> paidAmountMap = new HashMap();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					DailyCollectionVO vo	=	 new DailyCollectionVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setPatientId(obj[0].toString());
					}else{
						vo.setPatientId("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setEpisodeId(obj[1].toString());
					}else{
						vo.setEpisodeId("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setPatName(obj[2].toString());
					}else{
						vo.setPatName("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setSpeciality(obj[3].toString());
					}else{
						vo.setSpeciality("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setBillNO(obj[4].toString());
					}else{
						vo.setBillNO("");
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setDeposit(Double.parseDouble(obj[5].toString()));
					}else{
						vo.setDeposit(0.00);
					}
					
					if(obj.length>7 && obj[7]!=null){
						vo.setCreditPay(Double.parseDouble(obj[7].toString()));
					}else{
						vo.setCreditPay(0.00);
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setPaidAmount(Double.parseDouble(obj[8].toString()));
					}else{
						vo.setPaidAmount(0.00);
					}
					if(obj.length>6 && obj[6]!=null){
						if(!paidAmountMap.containsKey(vo.getBillNO())){
							Double depositAmount = Double.parseDouble(obj[6].toString());
							Double paidAmount = Double.parseDouble(obj[8].toString());
							Double remainAmount = depositAmount - paidAmount;
							paidAmountMap.put(vo.getBillNO(), remainAmount);
							vo.setInComingPay(depositAmount);
						}else{
							Double depositAmount = paidAmountMap.get(vo.getBillNO());
							Double paidAmount = Double.parseDouble(obj[8].toString());
							Double remainAmt = depositAmount - paidAmount;
							vo.setInComingPay(0.00);
							paidAmountMap.put(vo.getBillNO(), remainAmt);
						}
					}else{
						vo.setInComingPay(0.00);
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setPaymentMode(obj[9].toString());
					}else{
						vo.setPaymentMode("");
					}
					
					if(obj.length>10 && obj[10]!=null){
						vo.setBillDate(obj[10].toString());
					}else{
						vo.setBillDate("");
					}
					if(obj.length>11 && obj[11]!=null){
						vo.setUserName(obj[11].toString());
					}else{
						vo.setUserName("");
					}
					if(obj.length>12 && obj[12]!=null){
						vo.setEpisodeType(obj[12].toString());
					}else{
						vo.setEpisodeType("");
					}
					
					
					if(obj.length>13 && obj[13]!=null){
						vo.setBuilding(obj[13].toString());
					}else{
						vo.setBuilding("");
					}
					
					if(obj.length>14 && obj[14]!=null){
						vo.setFloor(obj[14].toString());
					}else{
						vo.setFloor("");
					}
					finalList.add(vo);
					
				}
				
				
			}
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}*/
	public ArrayList dailyCollectionReportUsingProcedure(Date fromDate,Date toDate){
		log.info("----------------------:callProcedure method:------------------------");
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList<DailyCollectionVO>();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			//Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			//Query query = session.getNamedQuery("daily_collection_report").setParameter("25-AUG-14", "'28-AUG-14");
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(daily_collection_report('"+S1+"','"+S2+"'))");
			
			//Query	query	=	 session.createSQLQuery("select * from TABLE(daily_collection_report(:fromDate,:toDate))");
				
			/*Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			Date toDate1	=	cal.getTime();*/
			/*query.setParameter("fromDate", fromDate);
			query.setParameter("toDate", toDate1);*/
			ArrayList	list	=	(ArrayList)query.list();
			
			////System.out.println("----------listsize----"+list.size());
			
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					DailyCollectionVO vo	=	 new DailyCollectionVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setPatientId(obj[0].toString());
					}else{
						vo.setPatientId("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setEpisodeId(obj[1].toString());
					}else{
						vo.setEpisodeId("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setPatName(obj[2].toString());
					}else{
						vo.setPatName("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setSpeciality(obj[3].toString());
					}else{
						vo.setSpeciality("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setBillNO(obj[4].toString());
					}else{
						vo.setBillNO("");
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setDeposit(Double.parseDouble(obj[5].toString()));
					}else{
						vo.setDeposit(0.00);
					}
					if(obj.length>6 && obj[6]!=null){
						vo.setInComingPay(Double.parseDouble(obj[6].toString()));
					}else{
						vo.setInComingPay(0.00);
					}
					if(obj.length>7 && obj[7]!=null){
						vo.setCreditPay(Double.parseDouble(obj[7].toString()));
					}else{
						vo.setCreditPay(0.00);
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setPaidAmount(Double.parseDouble(obj[8].toString()));
					}else{
						vo.setPaidAmount(0.00);
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setPaymentMode(obj[9].toString());
					}else{
						vo.setPaymentMode("");
					}
					if(obj.length>10 && obj[10]!=null){
						vo.setBillDate(obj[10].toString());
					}else{
						vo.setBillDate("");
					}
					if(obj.length>11 && obj[11]!=null){
						vo.setUserName(obj[11].toString());
					}else{
						vo.setUserName("");
					}
					if(obj.length>12 && obj[12]!=null){
						vo.setInvoiceBillNo(obj[12].toString());
					}else{
						vo.setInvoiceBillNo("");
					}
					finalList.add(vo);
					
				}
				
			}
			}
			// session.getTransaction().commit();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	
	public ArrayList salesReportUsingProcedure(Date fromDate,Date toDate){
		
		ArrayList<SalesReportVO> finalList	=	 new ArrayList<SalesReportVO>();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(sales_report('"+S1+"','"+S2+"'))");
			
			
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			ArrayList	list	=	(ArrayList)query.list();
			
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					SalesReportVO vo	=	 new SalesReportVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setInvoiceNo(obj[0].toString());
					}else{
						vo.setInvoiceNo("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setGeneratedDate(obj[1].toString());
					}else{
						vo.setGeneratedDate("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setPatientId(obj[2].toString());
					}else{
						vo.setPatientId("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setPatientName(obj[3].toString());
					}else{
						vo.setPatientName("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setEpisodeId(obj[4].toString());
					}else{
						vo.setEpisodeId("");
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setSpecialityName(obj[5].toString());
					}else{
						vo.setSpecialityName("");
					}
					if(obj.length>6 && obj[6]!=null){
						vo.setSpecialityCode(obj[6].toString());
					}else{
						vo.setSpecialityCode("");
					}
					if(obj.length>7 && obj[7]!=null){
						vo.setServiceName(obj[7].toString());
					}else{
						vo.setServiceName("");
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setServiceCode(obj[8].toString());
					}else{
						vo.setServiceCode("");
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setDoctorName(obj[9].toString());
					}else{
						vo.setDoctorName("");
					}
					if(obj.length>10 && obj[10]!=null){
						vo.setDoctorId(obj[10].toString());
					}else{
						vo.setDoctorId("");
					}
					if(obj.length>11 && obj[11]!=null){
						vo.setAmount(Double.parseDouble(obj[11].toString()));
					}else{
						vo.setAmount(0.0);
					}
					if(obj.length>12 && obj[12]!=null){
						vo.setDepartmentName(obj[12].toString());
					}else{
						vo.setDepartmentName("");
					}
					if(obj.length>13 && obj[13]!=null){
						vo.setDepartmentCode(obj[13].toString());
					}else{
						vo.setDepartmentCode("");
					}
					finalList.add(vo);
				}
			}
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	//Doctor wise revenue Summery Report
	// Rk 27-03-2015
	
	public ArrayList docWiseRevSummeryReportUsingProc(Date fromDate,Date toDate){
		
		ArrayList<SalesReportVO> finalList	=	 new ArrayList<SalesReportVO>();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
					Query	query	=	 session.createSQLQuery("select Doctor_name1, Doctor_id1, Splty1, splty_code1, No_of_bills, Gross_Bill, Paid, Discount1, Cancelled_Amount1, Outstanding from table(doc_wise_revenue_summary('"+S1+"','"+S2+"'))as tab(Doctor_name1,Doctor_id1,Splty1,splty_code1,No_of_bills,Gross_Bill,Paid,Discount1,Cancelled_Amount1,Outstanding)");
				
			
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			ArrayList	list	=	(ArrayList)query.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					SalesReportVO vo	=	 new SalesReportVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setDoctorName(obj[0].toString());
					}else{
						vo.setDoctorName("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setDoctorId(obj[1].toString());
					}else{
						vo.setDoctorId("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setSpecialityName(obj[2].toString());
					}else{
						vo.setSpecialityName("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setSpecialityCode(obj[3].toString());
					}else{
						vo.setSpecialityCode("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setNoOfBills(Integer.parseInt(obj[4].toString()));
					}else{
						vo.setNoOfBills(0);
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setGrossBill(Double.parseDouble(obj[5].toString()));
					}else{
						vo.setGrossBill(0.0);
					}
					if(obj.length>6 && obj[6]!=null){
						vo.setPaidAmount(Double.parseDouble(obj[6].toString()));
					}else{
						vo.setPaidAmount(0.0);
					}
					if(obj.length>7 && obj[7]!=null){
						vo.setDiscountAmount(Double.parseDouble(obj[7].toString()));
					}else{
						vo.setDiscountAmount(0.0);
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setCancelledAmount(Double.parseDouble(obj[8].toString()));
					}else{
						vo.setCancelledAmount(0.0);
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setOutstandingAmount(Double.parseDouble(obj[9].toString()));
					}else{
						vo.setOutstandingAmount(0.0);
					}
					
					finalList.add(vo);
				}
			}
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	
	//Total sales report
	public ArrayList getTotalSalesReportUsingProcedure(Date fromDate,Date toDate){
		
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList<DailyCollectionVO>();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			
			if(fromDate!=null && toDate!=null)
			{
				
				S1	= sdf.format(fromDate);
				
				S2	=	sdf.format(toDate);
				
				
			
			Query	query	=	 session.createSQLQuery("select * from table(sales_coll_out_rep('"+S1+"','"+S2+"'))");
				
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			ArrayList	list	=	(ArrayList)query.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					DailyCollectionVO vo	=	 new DailyCollectionVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setBillNO(obj[0].toString());
					}else{
						vo.setBillNO("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setBillDate(obj[1].toString());
					}else{
						vo.setBillDate("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setPatientId(obj[2].toString());
					}else{
						vo.setPatientId("");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setPatName(obj[3].toString());
					}else{
						vo.setPatName("");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setEpisodeId(obj[4].toString());
					}else{
						vo.setEpisodeId("");
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setPayerType(obj[5].toString());
					}else{
						vo.setPayerType("");
					}
					if(obj.length>6 && obj[6]!=null){
						vo.setBillType(obj[6].toString());
					}else{
						vo.setBillType("");
					}
					if(obj.length>7 && obj[7]!=null){
						vo.setBillAmount(Double.parseDouble(obj[7].toString()));
					}else{
						vo.setBillAmount(0.00);
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setDiscount(Double.parseDouble(obj[8].toString()));
					}else{
						vo.setDiscount(0.00);
					}					
					if(obj.length>10 && obj[10]!=null){
						vo.setNetAmt(Double.parseDouble(obj[10].toString()));
					}else{
						vo.setNetAmt(0.00);
					}
					if(obj.length>11 && obj[11]!=null){
						vo.setPaidAmt(Double.parseDouble(obj[11].toString()));
					}else{
						vo.setPaidAmt(0.00);
					}
					if(obj.length>12 && obj[12]!=null){
						vo.setOutStandAmt(Double.parseDouble(obj[12].toString()));
					}else{
						vo.setOutStandAmt(0.00);
					}
					if(obj.length>13 && obj[13]!=null){
						vo.setPatientContribution(Double.parseDouble(obj[13].toString()));
					}else{
						vo.setPatientContribution(0.00);
					}
					if(obj.length>14 && obj[14]!=null){
						vo.setPayerContribution(Double.parseDouble(obj[14].toString()));
					}else{
						vo.setPayerContribution(0.00);
					}
					if(obj.length>15 && obj[15]!=null){
						vo.setRefundAmt(Double.parseDouble(obj[15].toString()));
					}else{
						vo.setRefundAmt(0.00);
					}
					if(obj.length>16 && obj[16]!=null){
						vo.setRemarks(obj[16].toString());
					}else{
						vo.setRemarks("");
					}
					finalList.add(vo);
				}
			}
			//session.getTransaction().commit();
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	
	public ArrayList AvgOperatingRevenueReprtPerBed(Date fromDate, Date toDate){
		ArrayList bedRevenueList	=	 new ArrayList();
		ArrayList <EpisodeServiceRenderedTbl>list = new ArrayList<EpisodeServiceRenderedTbl>();
		Session session	=	null;
		
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String sql = "select patient_id,episode_id,sum(service_price*confirmed_qty) as total from episode_service_rendered_tbl where material_service_sp_id='BEDC000001' and (invoice_sp_no is not null or payer_invoice_sp_no is not null) group by patient_id,episode_id,material_service_sp_id";
			bedRevenueList = (ArrayList)session.createSQLQuery(sql).list();
			Iterator it = bedRevenueList.iterator();
			while(it.hasNext()){
				Object obj[] =(Object[])it.next();
				EpisodeServiceRenderedTbl e = new EpisodeServiceRenderedTbl();
				PatientDetailsTbl p = new PatientDetailsTbl();
				EpisodeDetailsTbl ep = new EpisodeDetailsTbl();
				if(obj.length>0 && obj[0]!=null){
					p.setPatientId(obj[0].toString());
					e.setPatientDetailsTbl(p);
				}
				if(obj.length>1 && obj[1]!=null){
					ep.setEpisodeId(obj[1].toString());
					e.setEpisodeDetailsTbl(ep);
				}
				if(obj.length>2 && obj[2]!=null){
					e.setPrice(Double.parseDouble(obj[2].toString()));
				}
				list.add(e);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		 return list;
	}
	// Rk 27-03-2015
	public ArrayList segmentWiseSalesReportUsingProcedure(Date fromDate,Date toDate){
		
		ArrayList<SalesReportVO> finalList	=	 new ArrayList<SalesReportVO>();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			
			if(fromDate!=null && toDate!=null){
				Query	query	=	 session.createSQLQuery("select dept_name,dept_code,sum(bill_amount),count(*)from TABLE(sales_report(today -100,today))as tab(V_invoice_no,V_generated_date,patient_id,patient_name,encouter_id,dept_name,dept_code,service_code,service_name,doctor_name,doctor_id,bill_amount,sub_dept_code,sub_dept_desc)group by dept_name,dept_code");
				
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			ArrayList	list	=	(ArrayList)query.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					SalesReportVO vo	=	 new SalesReportVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setSpecialityName(obj[0].toString().toString());
					}else{
						vo.setSpecialityName("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setSpecialityCode(obj[1].toString());
					}else{
						vo.setSpecialityCode("");
					}
					if(obj.length>2 && obj[3]!=null){
						vo.setNoOfBills(Integer.parseInt(obj[3].toString()));
					}else{
						vo.setNoOfBills(0);
					}
					if(obj.length>3 && obj[2]!=null){
						vo.setAmount(Double.parseDouble(obj[2].toString()));
					}else{
						vo.setAmount(0.00);
					}
					finalList.add(vo);
				}
			}
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	//subSegmentWiseSalesReport
	
	// Rk 27-03-2015
	public ArrayList subSegmentWiseSalesReportUsingProcedure(Date fromDate,Date toDate){
		
		ArrayList<SalesReportVO> finalList	=	 new ArrayList<SalesReportVO>();
		Session session	=	null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
			Query	query	=	 session.createSQLQuery("select DEPT_CODE,DEPT_NAME,SUB_DEPT_CODE, SUB_DEPT_DESC,count(*),sum(bill_amount) from TABLE(sales_report('"+S1+"','"+S2+"')) as tab(V_invoice_no,V_generated_date,patient_id,patient_name,encouter_id,dept_name,dept_code,service_code,service_name,doctor_name,doctor_id,bill_amount,sub_dept_code,sub_dept_desc)group by DEPT_CODE,DEPT_NAME,SUB_DEPT_CODE, SUB_DEPT_DESC order by DEPT_CODE,DEPT_NAME,SUB_DEPT_CODE, SUB_DEPT_DESC");
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			ArrayList	list	=	(ArrayList)query.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					SalesReportVO vo	=	 new SalesReportVO();
					if(obj.length>0 && obj[0]!=null){
						vo.setSpecialityCode(obj[0].toString());
					}else{
						vo.setSpecialityCode("");
					}
					if(obj.length>1 && obj[1]!=null){
						vo.setSpecialityName(obj[1].toString());
					}else{
						vo.setSpecialityName("");
					}
					if(obj.length>2 && obj[2]!=null){
						vo.setSubSpecialityCode(obj[2].toString());
					}else{
						vo.setSubSpecialityCode("100");
					}
					if(obj.length>3 && obj[3]!=null){
						vo.setSubSpecialityName(obj[3].toString());
					}else{
						vo.setSubSpecialityName("REGISTRATION FEE");
					}
					if(obj.length>4 && obj[4]!=null){
						vo.setNoOfBills(Integer.parseInt(obj[4].toString()));
					}else{
						vo.setNoOfBills(0);
					}
					if(obj.length>5 && obj[5]!=null){
						vo.setAmount(Double.parseDouble(obj[5].toString()));
					}else{
						vo.setAmount(0.00);
					}
					finalList.add(vo);
				}
			}
			}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 session.close();
	         }               
		}
		return finalList;
	}
	//Doctor wise revenue Summery Report  //  Rk // discountcancelrefundreport
		public ArrayList discountCancelRefundReport(Date fromDate,Date toDate){
			
			ArrayList<SalesReportVO> finalList	=	 new ArrayList<SalesReportVO>();
			Session session	=	null;
			try{
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				SimpleDateFormat sdf =	 new SimpleDateFormat("yyyy-MM-dd");
				 String S1			= 	"";
				 String S2			=  "";
				 ArrayList	list = null;
				 if(fromDate!=null && toDate!=null){
					 S1	=	sdf.format(fromDate);
					 S2	=	sdf.format(toDate);
					 Query	query	=	 session.createSQLQuery("select * from table(Dis_Canc_Refund('"+S1+"','"+S2+"'))");
					 list	=	(ArrayList)query.list();
				 }
				 if(list!=null && list.size()>0){
					 Iterator it	=	list.iterator();
					 while(it.hasNext()){
						Object obj[]	=	(Object[])it.next();
						if(obj!=null){
							SalesReportVO vo	=	 new SalesReportVO();
							if(obj.length>0 && obj[0]!=null){
								vo.setPatientId(obj[0].toString());
							}else{
								vo.setPatientId("");
							}
							if(obj.length>1 && obj[1]!=null){
								vo.setPatientName(obj[1].toString());
							}else{
								vo.setPatientName("");
							}
							if(obj.length>2 && obj[2]!=null){
								vo.setAge(obj[2].toString());
	       					}else{
								vo.setAge("");
							}
							if(obj.length>3 && obj[3]!=null){
								vo.setEpisodeId(obj[3].toString());
							}else{
								vo.setEpisodeId("");
							}
							if(obj.length>4 && obj[4]!=null){
								vo.setType(obj[4].toString());
							}else{
								vo.setType("");
							}
							if(obj.length>5 && obj[5]!=null){
								vo.setAmount(Double.parseDouble(obj[5].toString()));
							}else{
								vo.setAmount(0.0);
							}
							if(obj.length>6 && obj[6]!=null){
								vo.setGeneratedDate(obj[6].toString());
							}else{
								vo.setGeneratedDate("");
							}
							if(obj.length>7 && obj[7]!=null){
								vo.setGeneratedBy(obj[7].toString());
							}else{
								vo.setGeneratedBy("");
							}
							if(obj.length>8 && obj[8]!=null){
								vo.setRemarks(obj[8].toString());
							}else{
								vo.setRemarks("");
							}
							finalList.add(vo);
						}
					}
				 }
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
		         if(session.isOpen()){
		        	 session.close();
		         }               
			}
			return finalList;
		}
	
		public ArrayList getBillOutstandingReport(Date fromDate,Date toDate){
			
			ArrayList<BillOutStandingReportVO> billList	=	 new ArrayList<BillOutStandingReportVO>();
			Session session	=	null;
			try{
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String S1 = "";
				String S2 = "";
				ArrayList list = null;
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bill_otstanding_report('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
				}
				 
				if(list!=null && list.size()>0){
					Iterator it	=	list.iterator();
			        while(it.hasNext()){
			        	Object obj[]	=	(Object[])it.next();
						if(obj!=null){
							BillOutStandingReportVO vo	=	 new BillOutStandingReportVO();
							if(obj.length>0 && obj[0]!=null){
								Date d = (Date)obj[0];
								vo.setGeneratedDate1(d);
							}else{
								vo.setGeneratedDate1(null);
							}
							if(obj.length>1 && obj[1]!=null){
								vo.setPatientId(obj[1].toString());
							}else{
								vo.setPatientId("");
							}
							if(obj.length>2 && obj[2]!=null){
								vo.setPatientName(obj[2].toString());
							}else{
								vo.setPatientName("");
							}
							if(obj.length>3 && obj[3]!=null){
								vo.setSponsor(obj[3].toString());
							}else{
								vo.setSponsor("");
							}
							if(obj.length>4 && obj[4]!=null){
								vo.setBillNo(obj[4].toString());							
							}else{
								vo.setBillNo("");
							}						
							if(obj.length>5 && obj[5]!=null){
								vo.setBillAmt(Double.parseDouble(obj[5].toString()));
							}else{
								vo.setBillAmt(0.0);
							}						
							if(obj.length>6 && obj[6]!=null){
								vo.setDiscount(Double.parseDouble(obj[6].toString()));
							}else{
								vo.setDiscount(0.0);
							}
							if(obj.length>7 && obj[7]!=null){
								vo.setCanceledAmt(Double.parseDouble(obj[7].toString()));
							}else{
								vo.setCanceledAmt(0.0);
							}
							if(obj.length>8 && obj[8]!=null){
								vo.setPaidAmt(Double.parseDouble(obj[8].toString()));
							}else{
								vo.setPaidAmt(0.0);
							}
							if(obj.length>9 && obj[9]!=null){
								vo.setNetAmt(Double.parseDouble(obj[9].toString()));
							}else{
								vo.setNetAmt(0.0);
							}
							if(obj.length>10 && obj[10]!=null){
								vo.setOutStandingAmt(Double.parseDouble(obj[10].toString()));
							}else{
								vo.setOutStandingAmt(0.0);
							}
							if(obj.length>11 && obj[11]!=null){
								vo.setRemark(obj[11].toString());
							}else{
								vo.setRemark("");
							}
							billList.add(vo);
						}
			        }
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
		         if(session.isOpen()){
		        	 session.close();
		         }               
			}
			return billList;
		}
		//Ip Discharge List
		
	public ArrayList getipDischargeList(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select f.patientDetailsTbl.patientId,f.patientDetailsTbl.firstName,f.patientDetailsTbl.lastName,f.episodeDetailsTbl.episodeId," +
															 " f.patientDetailsTbl.masterGenderTbl.genderDesc,f.patientDetailsTbl.dob,f.episodeDetailsTbl.generatedTime," +
															 " f.generatedTime,f.episodeDetailsTbl.episodeType,f.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,f.episodeDetailsTbl.empDetailsTbl.firstName,f.episodeDetailsTbl.empDetailsTbl.lastName," +
															 " bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode,bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
															 " bb.masterBedTbl.bedName  from FinancialDischargeTbl f,BookBedTbl bb where f.patientDetailsTbl.patientId=bb.patientDetailsTbl.patientId " +
															 " and f.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and f.generatedDate >= '"+sdf.format(fromDate)+"' and f.generatedDate <= '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by f.generatedDate desc ");
			Query qry = session.createQuery(queryBuf.toString());
			list	=	(ArrayList)qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList getTATReport(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer 	queryBuf	=	new StringBuffer(" select f.patientDetailsTbl.patientId,f.patientDetailsTbl.firstName,f.patientDetailsTbl.lastName," +
															 " f.episodeDetailsTbl.episodeId,f.patientDetailsTbl.masterGenderTbl.genderDesc," +
															 " f.patientDetailsTbl.dob,f.msCustomerSpTbl.name1,f.billSubmittedBy,f.billSubmitedTime," +
															 " f.claimedBy,f.claimedTime,f.status,f.financialDischargeTbl.generatedDate,f.amount from TurnArndPayrBillSubmitTbl f ");											 
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where f.financialDischargeTbl.generatedDate >= '"+sdf.format(fromDate)+"' and f.financialDischargeTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by f.financialDischargeTbl.generatedDate desc ");
			Query qry = session.createQuery(queryBuf.toString());
			list	=	(ArrayList)qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	// Starting of PaymentModeDetailsReport by Pallavi
	
	public ArrayList getPaymentModeDetailsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(fun_pay_mod_dtls('"+S1+"','"+S2+"'))");
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	public ArrayList getCorporatePayment(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(fun_pyr_pay_dtls('"+S1+"','"+S2+"')) ");
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//end of Method
	//start of FINANCE REPORTS DETAILED
	public ArrayList getPatientLedgerReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_patient_ledger_rpt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getARSDuesReport(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_ars_dues_output('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCompanyWiseDisallowanceReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_company_wise_disallowence('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCashDuesIP(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_cash_dues_ip_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getAllCompanySummaryReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_all_company_consolited_Rpt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getServiceWiseCollectionReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_service_wise_collection_report ('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	
	public ArrayList payerPatientDueReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(payer_due_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	public ArrayList dayCareFinalBillReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(daycare_final_rpt ('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getSpecialDepositLedgerReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_special_deposite_ledger ('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getRadiotherapyFractionsConsolidatedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_service_wise_rt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getDoctorWiseRadiotherapyConsolidatedReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_doctor_wise_rt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getRTDuesReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_rt_dues_rpt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getScrollReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_scroll_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCreditCardCollectionReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_credit_scroll_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getChequeCollectionsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_cheque_scroll_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCashBookReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_cash_scroll_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getDepartmentWiseCollectionsDetailReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_department_wise_collec_rpt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getDepartmentWiseserviceCollectionsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_service_wise_consolidate('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getDepartmentWiseCollectionsConsolidated(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_dept_wise_consolidate('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getDiscountsperiodreport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discounts_btwn_period_second ('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getRtservicefraction(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_rt_service_fraction('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getRtdoctorfraction(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_rt_doctor_fraction ('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCashDuesOP(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_op_cash_dues('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getIPDepartmentWiseCollectionsDetailReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_dept_ip_wise_collec_rpt('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getIPDepartmentWiseServiceCollectionsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_service_wise_consolidate_ip('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getIPDepartmentWiseCollectionsConsolidated(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_finance_dept_wise_consolidate_ip('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCreditDuesReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_CREDIT_DUES_REPORT('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getCompanyWiseOutstandingReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
	
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_COMPANYWISE_OUTSTANDING_REPORT('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList getOPCreditBillsList(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_OP_CREDIT_BILLS_LIST('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//added for scroll Report by venky from BIACH
	public boolean PrintScrollReport(Date fromDate,Date toDate,String userName,ServletRequest request){
		
		ArrayList<DailyCollectionVO> list	=	 new ArrayList();
		ArrayList<RefundDailyCollectionVO> list1	=	 new ArrayList();
		ArrayList<IpdRefundDailyCollectionVO> list2	=	 new ArrayList();
		ArrayList<RtdRefundDailyCollectionVO> list3	=	 new ArrayList();
		ArrayList<DepositDailyCollectionVO> list4	=	 new ArrayList();
		ArrayList<PharmacyDailyCollectionVO> list5	=	 new ArrayList();
		
		ArrayList<DailyCollectionVO> ipdList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> opdList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> emgList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> dacList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> procList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> diagList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> hlckList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> regList	=	 new ArrayList();
		ArrayList<DailyCollectionVO> rtdList	=	 new ArrayList();
		ArrayList<RefundDailyCollectionVO> refundList	=	 new ArrayList();
		ArrayList<IpdRefundDailyCollectionVO> ipdrefundList	=	 new ArrayList();
		ArrayList<RtdRefundDailyCollectionVO> rtdrefundList	=	 new ArrayList();
		ArrayList<DepositDailyCollectionVO> dptList	=	 new ArrayList();
		ArrayList<PharmacyDailyCollectionVO> phList	=	 new ArrayList();
		
		
		SimpleDateFormat	sdf	=	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		SimpleDateFormat	sdf1=	new SimpleDateFormat("dd-MMM-yy hh:mm:ss aa");
		boolean	 flag	=	false;
		try{
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date currentDate 			=	new java.util.Date(serverTime);
			list	=	getScrollReportData(fromDate,toDate,userName);
			list1	=	getScrollReportDatar(fromDate,toDate,userName);
			list2	=	getScrollReportDataripd(fromDate,toDate,userName);
			list3	=	getScrollReportDatarrtd(fromDate,toDate,userName);
			list4	=	getScrollReportDatadpt(fromDate,toDate,userName);
			list5	=	getScrollReportDataPharmacy(fromDate,toDate,userName);
			
			if(list!=null && list.size()>0){
				for (DailyCollectionVO vo : list) {
					if(vo.getEpisodeType()!=null && ((vo.getEpisodeType().equalsIgnoreCase("opd"))|| (vo.getEpisodeType().equalsIgnoreCase("hlck"))||(vo.getEpisodeType().equalsIgnoreCase("proc"))||(vo.getEpisodeType().equalsIgnoreCase("diag")))){
						opdList.add(vo);
					}else if(vo.getEpisodeType()!=null &&  ((vo.getEpisodeType().equalsIgnoreCase("ipd"))||(vo.getEpisodeType().equalsIgnoreCase("dac"))||(vo.getEpisodeType().equalsIgnoreCase("emg")))){
						ipdList.add(vo);
					}else if(vo.getEpisodeType()!=null &&  vo.getEpisodeType().equalsIgnoreCase("rtd")){
						rtdList.add(vo);
					}
					else{
						regList.add(vo);
						
					}
					
				}
			}
			if(list1!=null && list1.size()>0){
				for (RefundDailyCollectionVO vor : list1) {
					if(vor.getEpisodeType()!=null && vor.getEpisodeType().equalsIgnoreCase("opd")){
						refundList.add(vor);
					}
				}
			}
			if(list2!=null && list2.size()>0){
				for (IpdRefundDailyCollectionVO vor : list2) {
					if(vor.getEpisodeType()!=null && ((vor.getEpisodeType().equalsIgnoreCase("ipd"))|| (vor.getEpisodeType().equalsIgnoreCase("emg"))||(vor.getEpisodeType().equalsIgnoreCase("dac")))){
						ipdrefundList.add(vor);
					}
				}
			}
			if(list3!=null && list3.size()>0){
				for (RtdRefundDailyCollectionVO vor : list3) {
					if(vor.getEpisodeType()!=null && ((vor.getEpisodeType().equalsIgnoreCase("ipd")))){
						rtdrefundList.add(vor);
					}
				}
			}
			if(list4!=null && list4.size()>0){
				for (DepositDailyCollectionVO vor : list4) {
					if(vor.getPatientId()!=null){
						dptList.add(vor);
					}
				}
			}
			if(list5!=null && list5.size()>0){
				for (PharmacyDailyCollectionVO vor : list5) {
					if(vor.getEpisodeType()!=null){
						phList.add(vor);
					}
				}
			}
			if(list.size()>0){
				flag	=	true;
				//scroll report detailed
				com.lowagie.text.Document document 	=	 new com.lowagie.text.Document(PageSize.A4.rotate(), 50, 50, 30, 30);
				String str 		=	 request.getRealPath("/");
				str 			=	 str+"/Prints/Scroll1.pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				document.add(new Paragraph("\n"));
				String header	=	util.getHospitals();
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				String subHeader	=	"Scroll-Report";
				Paragraph pForm1			=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
				pForm1.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm1);
				document.add(new Paragraph("\n"));
				float[] widths={0.10f,0.10f,0.60f,0.10f,0.10f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell a1 =	new PdfPCell(new Paragraph("Cashier Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell a3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell a4 =	new PdfPCell(new Paragraph("Report Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell a5 =	new PdfPCell(new Paragraph(""+sdf1.format(currentDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				a1.disableBorderSide(Rectangle.BOX);
				a2.disableBorderSide(Rectangle.BOX);
				a3.disableBorderSide(Rectangle.BOX);
				a4.disableBorderSide(Rectangle.BOX);
				a5.disableBorderSide(Rectangle.BOX);
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				table.addCell(a5);
				document.add(new Paragraph("\n"));
				
				PdfPCell b1 =	new PdfPCell(new  Paragraph("From Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new  Paragraph(""+sdf.format(fromDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell b3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell b4 =	new PdfPCell(new  Paragraph("To Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell b5 =	new PdfPCell(new  Paragraph(""+sdf.format(toDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				b1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				b1.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				b3.disableBorderSide(Rectangle.BOX);
				b4.disableBorderSide(Rectangle.BOX);
				b5.disableBorderSide(Rectangle.BOX);
				table.addCell(b1);
				table.addCell(b2);
				table.addCell(b3);
				table.addCell(b4);
				table.addCell(b5);
				document.add(table);
				float[] widths2={0.3125f,0.0625f,0.05f,0.05f,0.05f,0.0625f,0.0625f,0.0625f,0.05f,0.05f,0.05f,0.05f,0.05f,0.0625f};
				float[] widths1={0.0625f,0.0625f,0.0625f,0.0625f,0.0625f,0.0625f,0.05f,0.05f,0.05f,0.0625f,0.0625f,0.0625f,0.05f,0.05f};
				
				PdfPTable table1 = new PdfPTable(widths1);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell c1 =	new PdfPCell(new  Paragraph("PatientId",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c111 =	new PdfPCell(new  Paragraph("EpisodeId",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c112 =	new PdfPCell(new  Paragraph("Patient Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c2 =	new PdfPCell(new  Paragraph("Father/Spouse Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c3 =	new PdfPCell(new  Paragraph("ReceiptNo",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c4 =	new PdfPCell(new  Paragraph("BillNO",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c5 =	new PdfPCell(new  Paragraph("BillDate",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c6 =	new PdfPCell(new  Paragraph("TotAmt",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c7 =	new PdfPCell(new  Paragraph("Cash Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c16 =	new PdfPCell(new  Paragraph("Debit Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c8 =	new PdfPCell(new  Paragraph("Credit Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c9 =	new PdfPCell(new  Paragraph("Cheque",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c14 =	new PdfPCell(new  Paragraph("NEFT",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell c15 =	new PdfPCell(new  Paragraph("Deposit",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				c1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c112.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				c15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(c1);
				table1.addCell(c111);
				table1.addCell(c112);
				table1.addCell(c2);
				table1.addCell(c3);
				table1.addCell(c4);
				table1.addCell(c5);
				table1.addCell(c6);
				table1.addCell(c7);
				table1.addCell(c16);
				table1.addCell(c8);
				table1.addCell(c9);
				table1.addCell(c14);
				table1.addCell(c15);
				
				Double GrossAmt		=	0.00;
				Double discountAmt	=	0.00;
				Double PreDisAmt	=	0.00;
				Double netAmt		=	0.00;
				Double depositAmt	=	0.00;
				Double billPayAmt	=	0.00;
				Double cashAmt		=	0.00;
				Double debitAmt		=	0.00;
				Double creditAmt	=	0.00;
				Double chequeAmt	=	0.00;
				Double neftAmt		=	0.00;
				Double dueAmt		=	0.00;
				Double cash1Amt		=	0.00;
				Double debit1Amt	=	0.00;
				Double credit1Amt	=	0.00;
				Double cheque1Amt	=	0.00;
				Double neft1Amt		=	0.00;
				Double due1Amt		=	0.00;
				Double deposit		=	0.00;
				Double deposit1		=	0.00;
				
				Double rGrossAmt		=	0.00;
				Double rdiscountAmt	=	0.00;
				Double rPreDisAmt	=	0.00;
				Double rnetAmt		=	0.00;
				Double rdepositAmt	=	0.00;
				Double rbillPayAmt	=	0.00;
				Double rcashAmt		=	0.00;
				Double rdebitAmt		=	0.00;
				Double rcreditAmt	=	0.00;
				Double rchequeAmt	=	0.00;
				Double rneftAmt		=	0.00;
				Double rdueAmt		=	0.00;
				Double rcash1Amt		=	0.00;
				Double rdebit1Amt	=	0.00;
				Double rcredit1Amt	=	0.00;
				Double rcheque1Amt	=	0.00;
				Double rneft1Amt		=	0.00;
				Double rdue1Amt		=	0.00;
				Double rdeposit		=	0.00;
				Double rdeposit1		=	0.00;
				
				Double indVidualGrossAmt		=	0.00;
				Double indVidualDiscountAmt	=	0.00;
				Double indVidualPreDisAmt	=	0.00;
				Double indVidualNetAmt		=	0.00;
				Double indVidualDepositAmt	=	0.00;
				Double indVidualBillPayAmt	=	0.00;
				Double indVidualCashAmt		=	0.00;
				Double indVidualDebitAmt		=	0.00;
				Double indVidualCreditAmt	=	0.00;
				Double indVidualChequeAmt	=	0.00;
				Double indVidualNeftAmt		=	0.00;
				Double indVidualDueAmt		=	0.00;
				Double indVidualCash1Amt		=	0.00;
				Double indVidualDebit1Amt	=	0.00;
				Double indVidualCredit1Amt	=	0.00;
				Double indVidualCheque1Amt	=	0.00;
				Double indVidualNeft1Amt		=	0.00;
				Double indVidualDue1Amt		=	0.00;
				Double indVidualdeposit		=	0.00;
				Double indVidualdeposit1		=	0.00;
				
				Double rindVidualGrossAmt		=	0.00;
				Double rindVidualDiscountAmt	=	0.00;
				Double rindVidualPreDisAmt	=	0.00;
				Double rindVidualNetAmt		=	0.00;
				Double rindVidualDepositAmt	=	0.00;
				Double rindVidualBillPayAmt	=	0.00;
				Double rindVidualCashAmt		=	0.00;
				Double rindVidualDebitAmt		=	0.00;
				Double rindVidualCreditAmt	=	0.00;
				Double rindVidualChequeAmt	=	0.00;
				Double rindVidualNeftAmt		=	0.00;
				Double rindVidualDueAmt		=	0.00;
				Double rindVidualCash1Amt		=	0.00;
				Double rindVidualDebit1Amt	=	0.00;
				Double rindVidualCredit1Amt	=	0.00;
				Double rindVidualCheque1Amt	=	0.00;
				Double rindVidualNeft1Amt		=	0.00;
				Double rindVidualDue1Amt		=	0.00;
				Double rindVidualdeposit		=	0.00;
				Double rindVidualdeposit1		=	0.00;
				
				//Modified by Sandeep for Encounter wise
				
				//8Registration List
				if(regList!=null && regList.size()>0){
					
					PdfPTable regTable = new PdfPTable(widths1);
					regTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					regTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					indVidualdeposit		=	0.00;
					
					for(DailyCollectionVO vo : regList){
							
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						regTable.addCell(d1);
						regTable.addCell(d111);
						regTable.addCell(d112);
						regTable.addCell(d2);
						regTable.addCell(d3);
						regTable.addCell(d4);
						regTable.addCell(d5);
						regTable.addCell(d6);
						regTable.addCell(d10);
						regTable.addCell(d11);
						regTable.addCell(d12);
						regTable.addCell(d13);
						regTable.addCell(d14);
						regTable.addCell(d15);
						
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
					}
					
					Paragraph regForm			=	new Paragraph("Registration Fee:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					regForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(regForm);
					document.add(table1);
					document.add(regTable);
					
					PdfPTable regTable2 = new PdfPTable(widths2);
					regTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					regTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					regTable2.addCell(e3);
					regTable2.addCell(e4);
					regTable2.addCell(e5);
					regTable2.addCell(e6);
					regTable2.addCell(e7);
					regTable2.addCell(e16);
					regTable2.addCell(e8);
					regTable2.addCell(e9);
					regTable2.addCell(e10);
					regTable2.addCell(e11);
					regTable2.addCell(e12);
					regTable2.addCell(e13);
					regTable2.addCell(e14);
					regTable2.addCell(e15);
					document.add(regTable2);
					document.add(new Paragraph("\n"));
				}
				
				if(opdList!=null && opdList.size()>0){
					
					PdfPTable opdTable = new PdfPTable(widths1);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					
					for(DailyCollectionVO vo : opdList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						opdTable.addCell(d3);
						opdTable.addCell(d4);
						opdTable.addCell(d5);
						opdTable.addCell(d6);
						opdTable.addCell(d10);
						opdTable.addCell(d11);
						opdTable.addCell(d12);
						opdTable.addCell(d13);
						opdTable.addCell(d14);
						opdTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					
					Paragraph opdForm			=	new Paragraph("OPD:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(opdForm);
					document.add(table1);
					document.add(opdTable);
					PdfPTable opdTable2 = new PdfPTable(widths2);
					opdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					opdTable2.addCell(e3);
					opdTable2.addCell(e4);
					opdTable2.addCell(e5);
					opdTable2.addCell(e6);
					opdTable2.addCell(e7);
					opdTable2.addCell(e16);
					opdTable2.addCell(e8);
					opdTable2.addCell(e9);
					opdTable2.addCell(e10);
					opdTable2.addCell(e11);
					opdTable2.addCell(e12);
					opdTable2.addCell(e13);
					opdTable2.addCell(e14);
					opdTable2.addCell(e15);
					document.add(opdTable2);
					document.add(new Paragraph("\n"));
				}
				
				//2
				if(ipdList!=null && ipdList.size()>0){
					PdfPTable ipdTable = new PdfPTable(widths1);
					ipdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					ipdTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					
					for(DailyCollectionVO vo : ipdList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						ipdTable.addCell(d1);
						ipdTable.addCell(d111);
						ipdTable.addCell(d112);
						ipdTable.addCell(d2);
						ipdTable.addCell(d3);
						ipdTable.addCell(d4);
						ipdTable.addCell(d5);
						ipdTable.addCell(d6);
						ipdTable.addCell(d10);
						ipdTable.addCell(d11);
						ipdTable.addCell(d12);
						ipdTable.addCell(d13);
						ipdTable.addCell(d14);
						ipdTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph ipdForm			=	new Paragraph("IPD:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					ipdForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(ipdForm);
					document.add(table1);
					document.add(ipdTable);
					PdfPTable ipdTable2 = new PdfPTable(widths2);
					ipdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					ipdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					ipdTable2.addCell(e3);
					ipdTable2.addCell(e4);
					ipdTable2.addCell(e5);
					ipdTable2.addCell(e6);
					ipdTable2.addCell(e7);
					ipdTable2.addCell(e16);
					ipdTable2.addCell(e8);
					ipdTable2.addCell(e9);
					ipdTable2.addCell(e10);
					ipdTable2.addCell(e11);
					ipdTable2.addCell(e12);
					ipdTable2.addCell(e13);
					ipdTable2.addCell(e14);
					ipdTable2.addCell(e15);
					document.add(ipdTable2);
					document.add(new Paragraph("\n"));
				}
				//3
				if(emgList!=null && emgList.size()>0){
					PdfPTable emgTable = new PdfPTable(widths1);
					emgTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					emgTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					
					for(DailyCollectionVO vo : emgList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						emgTable.addCell(d1);
						emgTable.addCell(d111);
						emgTable.addCell(d112);
						emgTable.addCell(d2);
						emgTable.addCell(d3);
						emgTable.addCell(d4);
						emgTable.addCell(d5);
						emgTable.addCell(d6);
						emgTable.addCell(d10);
						emgTable.addCell(d11);
						emgTable.addCell(d12);
						emgTable.addCell(d13);
						emgTable.addCell(d14);
						emgTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph emgForm			=	new Paragraph("Emergency:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					emgForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(emgForm);
					document.add(table1);
					document.add(emgTable);
					PdfPTable emgTable2 = new PdfPTable(widths2);
					emgTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					emgTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					emgTable2.addCell(e3);
					emgTable2.addCell(e4);
					emgTable2.addCell(e5);
					emgTable2.addCell(e6);
					emgTable2.addCell(e7);
					emgTable2.addCell(e16);
					emgTable2.addCell(e8);
					emgTable2.addCell(e9);
					emgTable2.addCell(e10);
					emgTable2.addCell(e11);
					emgTable2.addCell(e12);
					emgTable2.addCell(e13);
					emgTable2.addCell(e14);
					emgTable2.addCell(e15);
					document.add(emgTable2);
					document.add(new Paragraph("\n"));
				}
				//4
				
				if(dacList!=null && dacList.size()>0){
					PdfPTable dacTable = new PdfPTable(widths1);
					dacTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					dacTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					for(DailyCollectionVO vo : dacList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						dacTable.addCell(d1);
						dacTable.addCell(d111);
						dacTable.addCell(d112);
						dacTable.addCell(d2);
						dacTable.addCell(d3);
						dacTable.addCell(d4);
						dacTable.addCell(d5);
						dacTable.addCell(d6);
						dacTable.addCell(d10);
						dacTable.addCell(d11);
						dacTable.addCell(d12);
						dacTable.addCell(d13);
						dacTable.addCell(d14);
						dacTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph dacForm			=	new Paragraph("DayCare:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					dacForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(dacForm);
					document.add(table1);
					document.add(dacTable);
					PdfPTable dacTable2 = new PdfPTable(widths2);
					dacTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					dacTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dacTable2.addCell(e3);
					dacTable2.addCell(e4);
					dacTable2.addCell(e5);
					dacTable2.addCell(e6);
					dacTable2.addCell(e7);
					dacTable2.addCell(e16);
					dacTable2.addCell(e8);
					dacTable2.addCell(e9);
					dacTable2.addCell(e10);
					dacTable2.addCell(e11);
					dacTable2.addCell(e12);
					dacTable2.addCell(e13);
					dacTable2.addCell(e14);
					dacTable2.addCell(e15);
					document.add(dacTable2);
					document.add(new Paragraph("\n"));
				}
				//5
				
				if(diagList!=null && diagList.size()>0){
					PdfPTable diagTable = new PdfPTable(widths1);
					diagTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					diagTable.setWidthPercentage(100);
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					for(DailyCollectionVO vo : diagList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						diagTable.addCell(d1);
						diagTable.addCell(d111);
						diagTable.addCell(d112);
						diagTable.addCell(d2);
						diagTable.addCell(d3);
						diagTable.addCell(d4);
						diagTable.addCell(d5);
						diagTable.addCell(d6);
						diagTable.addCell(d10);
						diagTable.addCell(d11);
						diagTable.addCell(d12);
						diagTable.addCell(d13);
						diagTable.addCell(d14);
						diagTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph diagForm			=	new Paragraph("Diagnostics:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					diagForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(diagForm);
					document.add(table1);
					document.add(diagTable);
					PdfPTable diagTable2 = new PdfPTable(widths2);
					diagTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					diagTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diagTable2.addCell(e3);
					diagTable2.addCell(e4);
					diagTable2.addCell(e5);
					diagTable2.addCell(e6);
					diagTable2.addCell(e7);
					diagTable2.addCell(e16);
					diagTable2.addCell(e8);
					diagTable2.addCell(e9);
					diagTable2.addCell(e10);
					diagTable2.addCell(e11);
					diagTable2.addCell(e12);
					diagTable2.addCell(e13);
					diagTable2.addCell(e14);
					diagTable2.addCell(e15);
					document.add(diagTable2);
					document.add(new Paragraph("\n"));
				}
				//6
				
				if(procList!=null && procList.size()>0){
					PdfPTable procTable = new PdfPTable(widths1);
					procTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					procTable.setWidthPercentage(100);
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					for(DailyCollectionVO vo : procList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						procTable.addCell(d1);
						procTable.addCell(d111);
						procTable.addCell(d112);
						procTable.addCell(d2);
						procTable.addCell(d3);
						procTable.addCell(d4);
						procTable.addCell(d5);
						procTable.addCell(d6);
						procTable.addCell(d10);
						procTable.addCell(d11);
						procTable.addCell(d12);
						procTable.addCell(d13);
						procTable.addCell(d14);
						procTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph procForm			=	new Paragraph("Procedure:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					procForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(procForm);
					document.add(table1);
					document.add(procTable);
					PdfPTable procTable2 = new PdfPTable(widths2);
					procTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					procTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					procTable2.addCell(e3);
					procTable2.addCell(e4);
					procTable2.addCell(e5);
					procTable2.addCell(e6);
					procTable2.addCell(e7);
					procTable2.addCell(e16);
					procTable2.addCell(e8);
					procTable2.addCell(e9);
					procTable2.addCell(e10);
					procTable2.addCell(e11);
					procTable2.addCell(e12);
					procTable2.addCell(e13);
					procTable2.addCell(e14);
					procTable2.addCell(e15);
					document.add(procTable2);
					document.add(new Paragraph("\n"));
				}
				//7
				
				if(hlckList!=null && hlckList.size()>0){
					PdfPTable hlckTable = new PdfPTable(widths1);
					hlckTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable.setWidthPercentage(100);
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					for(DailyCollectionVO vo : hlckList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						hlckTable.addCell(d1);
						hlckTable.addCell(d111);
						hlckTable.addCell(d112);
						hlckTable.addCell(d2);
						hlckTable.addCell(d3);
						hlckTable.addCell(d4);
						hlckTable.addCell(d5);
						hlckTable.addCell(d6);
						hlckTable.addCell(d10);
						hlckTable.addCell(d11);
						hlckTable.addCell(d12);
						hlckTable.addCell(d13);
						hlckTable.addCell(d14);
						hlckTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph hlckForm			=	new Paragraph("HealthCheks:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					hlckForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(hlckForm);
					document.add(table1);
					document.add(hlckTable);
					
					PdfPTable hlckTable2 = new PdfPTable(widths2);
					hlckTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					hlckTable2.addCell(e3);
					hlckTable2.addCell(e4);
					hlckTable2.addCell(e5);
					hlckTable2.addCell(e6);
					hlckTable2.addCell(e7);
					hlckTable2.addCell(e16);
					hlckTable2.addCell(e8);
					hlckTable2.addCell(e9);
					hlckTable2.addCell(e10);
					hlckTable2.addCell(e11);
					hlckTable2.addCell(e12);
					hlckTable2.addCell(e13);
					hlckTable2.addCell(e14);
					hlckTable2.addCell(e15);
					document.add(hlckTable2);
					document.add(new Paragraph("\n"));
				}
				
				// 8 RT Encounter
				if(rtdList!=null && rtdList.size()>0){
					
					PdfPTable rtdTable = new PdfPTable(widths1);
					rtdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					rtdTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					
					for(DailyCollectionVO vo : rtdList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						rtdTable.addCell(d1);
						rtdTable.addCell(d111);
						rtdTable.addCell(d112);
						rtdTable.addCell(d2);
						rtdTable.addCell(d3);
						rtdTable.addCell(d4);
						rtdTable.addCell(d5);
						rtdTable.addCell(d6);
						rtdTable.addCell(d10);
						rtdTable.addCell(d11);
						rtdTable.addCell(d12);
						rtdTable.addCell(d13);
						rtdTable.addCell(d14);
						rtdTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					
					Paragraph rtdForm			=	new Paragraph("Radiotherapy:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(rtdForm);
					document.add(table1);
					document.add(rtdTable);
					PdfPTable rtdTable2 = new PdfPTable(widths2);
					rtdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					rtdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					rtdTable2.addCell(e3);
					rtdTable2.addCell(e4);
					rtdTable2.addCell(e5);
					rtdTable2.addCell(e6);
					rtdTable2.addCell(e7);
					rtdTable2.addCell(e16);
					rtdTable2.addCell(e8);
					rtdTable2.addCell(e9);
					rtdTable2.addCell(e10);
					rtdTable2.addCell(e11);
					rtdTable2.addCell(e12);
					rtdTable2.addCell(e13);
					rtdTable2.addCell(e14);
					rtdTable2.addCell(e15);
					document.add(rtdTable2);
					document.add(new Paragraph("\n"));
				}
				if(dptList!=null && dptList.size()>0){
					PdfPTable hlckTable = new PdfPTable(widths1);
					hlckTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable.setWidthPercentage(100);
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					for(DepositDailyCollectionVO vo : dptList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						hlckTable.addCell(d1);
						hlckTable.addCell(d111);
						hlckTable.addCell(d112);
						hlckTable.addCell(d2);
						hlckTable.addCell(d3);
						hlckTable.addCell(d4);
						hlckTable.addCell(d5);
						hlckTable.addCell(d6);
						hlckTable.addCell(d10);
						hlckTable.addCell(d11);
						hlckTable.addCell(d12);
						hlckTable.addCell(d13);
						hlckTable.addCell(d14);
						hlckTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					Paragraph hlckForm			=	new Paragraph("Deposit:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					hlckForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(hlckForm);
					document.add(table1);
					document.add(hlckTable);
					
					PdfPTable hlckTable2 = new PdfPTable(widths2);
					hlckTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					hlckTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					hlckTable2.addCell(e3);
					hlckTable2.addCell(e4);
					hlckTable2.addCell(e5);
					hlckTable2.addCell(e6);
					hlckTable2.addCell(e7);
					hlckTable2.addCell(e16);
					hlckTable2.addCell(e8);
					hlckTable2.addCell(e9);
					hlckTable2.addCell(e10);
					hlckTable2.addCell(e11);
					hlckTable2.addCell(e12);
					hlckTable2.addCell(e13);
					hlckTable2.addCell(e14);
					hlckTable2.addCell(e15);
					document.add(hlckTable2);
					document.add(new Paragraph("\n"));
				}
				if(phList!=null && phList.size()>0){
					
					PdfPTable opdTable = new PdfPTable(widths1);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
					
					indVidualGrossAmt		=	0.00;
					indVidualDiscountAmt	=	0.00;
					indVidualPreDisAmt	=	0.00;
					indVidualNetAmt		=	0.00;
					indVidualDepositAmt	=	0.00;
					indVidualBillPayAmt	=	0.00;
					indVidualCashAmt		=	0.00;
					indVidualDebitAmt		=	0.00;
					indVidualCreditAmt	=	0.00;
					indVidualChequeAmt	=	0.00;
					indVidualNeftAmt		=	0.00;
					indVidualDueAmt		=	0.00;
					indVidualCash1Amt		=	0.00;
					indVidualDebit1Amt	=	0.00;
					indVidualCredit1Amt	=	0.00;
					indVidualCheque1Amt	=	0.00;
					indVidualNeft1Amt		=	0.00;
					indVidualDue1Amt		=	0.00;
					
					for(PharmacyDailyCollectionVO vo : phList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vo.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vo.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vo.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vo.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vo.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vo.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vo.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						opdTable.addCell(d3);
						opdTable.addCell(d4);
						opdTable.addCell(d5);
						opdTable.addCell(d6);
						opdTable.addCell(d10);
						opdTable.addCell(d11);
						opdTable.addCell(d12);
						opdTable.addCell(d13);
						opdTable.addCell(d14);
						opdTable.addCell(d15);
						GrossAmt	+= vo.getTotAmt();
						indVidualGrossAmt	+= vo.getTotAmt();
						
						
						
						if(vo.getCash()<0.00){
							cash1Amt		+= vo.getCash();
							indVidualCash1Amt	+= vo.getCash();
							
						}else{
							cashAmt		+= vo.getCash();
							indVidualCashAmt		+= vo.getCash();
						}
						if(vo.getDebitCard()<0.00){
							debit1Amt		+= vo.getDebitCard();
							indVidualDebit1Amt		+= vo.getDebitCard();
						}else{
							debitAmt	+= vo.getDebitCard();
							indVidualDebitAmt	+= vo.getDebitCard();
						}
						if(vo.getCreditCard()<0.00){
							credit1Amt		+= vo.getCreditCard();
							indVidualCredit1Amt		+= vo.getCreditCard();
						}else{
							creditAmt	+= vo.getCreditCard();
							indVidualCreditAmt	+= vo.getCreditCard();
						}
						if(vo.getCheque()<0.00){
							cheque1Amt		+= vo.getCheque();
							indVidualCheque1Amt		+= vo.getCheque();
						}else{
							chequeAmt	+= vo.getCheque();
							indVidualChequeAmt	+= vo.getCheque();
						}
						if(vo.getNeft()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							neftAmt		+= vo.getNeft();
							indVidualNeftAmt		+= vo.getNeft();
						}
						if(vo.getDpst()<0.00){
							neft1Amt		+= vo.getNeft();
							indVidualNeft1Amt		+= vo.getNeft();
						}else{
							deposit	+= vo.getDpst();
							indVidualdeposit += vo.getDpst();
						}
						
					}
					
					Paragraph opdForm			=	new Paragraph("Pharmacy:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(opdForm);
					document.add(table1);
					document.add(opdTable);
					PdfPTable opdTable2 = new PdfPTable(widths2);
					opdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(indVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCashAmt+indVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(indVidualDebitAmt+indVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(indVidualCreditAmt+indVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(indVidualChequeAmt+indVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(indVidualNeftAmt+indVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(indVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					opdTable2.addCell(e3);
					opdTable2.addCell(e4);
					opdTable2.addCell(e5);
					opdTable2.addCell(e6);
					opdTable2.addCell(e7);
					opdTable2.addCell(e16);
					opdTable2.addCell(e8);
					opdTable2.addCell(e9);
					opdTable2.addCell(e10);
					opdTable2.addCell(e11);
					opdTable2.addCell(e12);
					opdTable2.addCell(e13);
					opdTable2.addCell(e14);
					opdTable2.addCell(e15);
					document.add(opdTable2);
					document.add(new Paragraph("\n"));
				}
				if(refundList!=null && refundList.size()>0){

					
					PdfPTable refundTable = new PdfPTable(widths1);
					refundTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					refundTable.setWidthPercentage(100);
					
					rindVidualGrossAmt		=	0.00;
					rindVidualDiscountAmt	=	0.00;
					rindVidualPreDisAmt	=	0.00;
					rindVidualNetAmt		=	0.00;
					rindVidualDepositAmt	=	0.00;
					rindVidualBillPayAmt	=	0.00;
					rindVidualCashAmt		=	0.00;
					rindVidualDebitAmt		=	0.00;
					rindVidualCreditAmt	=	0.00;
					rindVidualChequeAmt	=	0.00;
					rindVidualNeftAmt		=	0.00;
					rindVidualDueAmt		=	0.00;
					rindVidualCash1Amt		=	0.00;
					rindVidualDebit1Amt	=	0.00;
					rindVidualCredit1Amt	=	0.00;
					rindVidualCheque1Amt	=	0.00;
					rindVidualNeft1Amt		=	0.00;
					rindVidualDue1Amt		=	0.00;
					
					for(RefundDailyCollectionVO vor : refundList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vor.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vor.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vor.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vor.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vor.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vor.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vor.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vor.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vor.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vor.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						refundTable.addCell(d1);
						refundTable.addCell(d111);
						refundTable.addCell(d112);
						refundTable.addCell(d2);
						refundTable.addCell(d3);
						refundTable.addCell(d4);
						refundTable.addCell(d5);
						refundTable.addCell(d6);
						refundTable.addCell(d10);
						refundTable.addCell(d11);
						refundTable.addCell(d12);
						refundTable.addCell(d13);
						refundTable.addCell(d14);
						refundTable.addCell(d15);
						GrossAmt	+= vor.getTotAmt();
						rindVidualGrossAmt	+= vor.getTotAmt();
						
						
						if(vor.getCash()<0.00){
							rcash1Amt		+= vor.getCash();
							rindVidualCash1Amt	+= vor.getCash();
							
						}else{
							rcashAmt		+= vor.getCash();
							rindVidualCashAmt		+= vor.getCash();
						}
						if(vor.getDebitCard()<0.00){
							rdebit1Amt		+= vor.getDebitCard();
							rindVidualDebit1Amt		+= vor.getDebitCard();
						}else{
							rdebitAmt	+= vor.getDebitCard();
							rindVidualDebitAmt	+= vor.getDebitCard();
						}
						if(vor.getCreditCard()<0.00){
							rcredit1Amt		+= vor.getCreditCard();
							rindVidualCredit1Amt		+= vor.getCreditCard();
						}else{
							rcreditAmt	+= vor.getCreditCard();
							rindVidualCreditAmt	+= vor.getCreditCard();
						}
						if(vor.getCheque()<0.00){
							rcheque1Amt		+= vor.getCheque();
							rindVidualCheque1Amt		+= vor.getCheque();
						}else{
							rchequeAmt	+= vor.getCheque();
							rindVidualChequeAmt	+= vor.getCheque();
						}
						if(vor.getNeft()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rneftAmt		+= vor.getNeft();
							rindVidualNeftAmt		+= vor.getNeft();
						}
						if(vor.getDpst()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rdeposit	+= vor.getDpst();
							rindVidualdeposit += vor.getDpst();
						}
						
					}
					
					Paragraph rtdForm			=	new Paragraph("OPD Refund:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(rtdForm);
					document.add(table1);
					document.add(refundTable);
					PdfPTable rtdTable2 = new PdfPTable(widths2);
					rtdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					rtdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCashAmt+rindVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualDebitAmt+rindVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCreditAmt+rindVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualChequeAmt+rindVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualNeftAmt+rindVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					rtdTable2.addCell(e3);
					rtdTable2.addCell(e4);
					rtdTable2.addCell(e5);
					rtdTable2.addCell(e6);
					rtdTable2.addCell(e7);
					rtdTable2.addCell(e16);
					rtdTable2.addCell(e8);
					rtdTable2.addCell(e9);
					rtdTable2.addCell(e10);
					rtdTable2.addCell(e11);
					rtdTable2.addCell(e12);
					rtdTable2.addCell(e13);
					rtdTable2.addCell(e14);
					rtdTable2.addCell(e15);
					document.add(rtdTable2);
					document.add(new Paragraph("\n"));
				}
				if(ipdrefundList!=null && ipdrefundList.size()>0){
					PdfPTable refundTable = new PdfPTable(widths1);
					refundTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					refundTable.setWidthPercentage(100);
					
					rindVidualGrossAmt		=	0.00;
					rindVidualDiscountAmt	=	0.00;
					rindVidualPreDisAmt	=	0.00;
					rindVidualNetAmt		=	0.00;
					rindVidualDepositAmt	=	0.00;
					rindVidualBillPayAmt	=	0.00;
					rindVidualCashAmt		=	0.00;
					rindVidualDebitAmt		=	0.00;
					rindVidualCreditAmt	=	0.00;
					rindVidualChequeAmt	=	0.00;
					rindVidualNeftAmt		=	0.00;
					rindVidualDueAmt		=	0.00;
					rindVidualCash1Amt		=	0.00;
					rindVidualDebit1Amt	=	0.00;
					rindVidualCredit1Amt	=	0.00;
					rindVidualCheque1Amt	=	0.00;
					rindVidualNeft1Amt		=	0.00;
					rindVidualDue1Amt		=	0.00;
					
					for(IpdRefundDailyCollectionVO vor : ipdrefundList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vor.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vor.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vor.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vor.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vor.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vor.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vor.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vor.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vor.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vor.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						refundTable.addCell(d1);
						refundTable.addCell(d111);
						refundTable.addCell(d112);
						refundTable.addCell(d2);
						refundTable.addCell(d3);
						refundTable.addCell(d4);
						refundTable.addCell(d5);
						refundTable.addCell(d6);
						refundTable.addCell(d10);
						refundTable.addCell(d11);
						refundTable.addCell(d12);
						refundTable.addCell(d13);
						refundTable.addCell(d14);
						refundTable.addCell(d15);
						GrossAmt	+= vor.getTotAmt();
						rindVidualGrossAmt	+= vor.getTotAmt();
						
						
						if(vor.getCash()<0.00){
							rcash1Amt		+= vor.getCash();
							rindVidualCash1Amt	+= vor.getCash();
							
						}else{
							rcashAmt		+= vor.getCash();
							rindVidualCashAmt		+= vor.getCash();
						}
						if(vor.getDebitCard()<0.00){
							rdebit1Amt		+= vor.getDebitCard();
							rindVidualDebit1Amt		+= vor.getDebitCard();
						}else{
							rdebitAmt	+= vor.getDebitCard();
							rindVidualDebitAmt	+= vor.getDebitCard();
						}
						if(vor.getCreditCard()<0.00){
							rcredit1Amt		+= vor.getCreditCard();
							rindVidualCredit1Amt		+= vor.getCreditCard();
						}else{
							rcreditAmt	+= vor.getCreditCard();
							rindVidualCreditAmt	+= vor.getCreditCard();
						}
						if(vor.getCheque()<0.00){
							rcheque1Amt		+= vor.getCheque();
							rindVidualCheque1Amt		+= vor.getCheque();
						}else{
							rchequeAmt	+= vor.getCheque();
							rindVidualChequeAmt	+= vor.getCheque();
						}
						if(vor.getNeft()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rneftAmt		+= vor.getNeft();
							rindVidualNeftAmt		+= vor.getNeft();
						}
						if(vor.getDpst()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rdeposit	+= vor.getDpst();
							rindVidualdeposit += vor.getDpst();
						}
						
					}
					
					Paragraph rtdForm			=	new Paragraph("IPD Refund:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(rtdForm);
					document.add(table1);
					document.add(refundTable);
					PdfPTable rtdTable2 = new PdfPTable(widths2);
					rtdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					rtdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCashAmt+rindVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualDebitAmt+rindVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCreditAmt+rindVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualChequeAmt+rindVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualNeftAmt+rindVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					rtdTable2.addCell(e3);
					rtdTable2.addCell(e4);
					rtdTable2.addCell(e5);
					rtdTable2.addCell(e6);
					rtdTable2.addCell(e7);
					rtdTable2.addCell(e16);
					rtdTable2.addCell(e8);
					rtdTable2.addCell(e9);
					rtdTable2.addCell(e10);
					rtdTable2.addCell(e11);
					rtdTable2.addCell(e12);
					rtdTable2.addCell(e13);
					rtdTable2.addCell(e14);
					rtdTable2.addCell(e15);
					document.add(rtdTable2);
					document.add(new Paragraph("\n"));
				}
				if(rtdrefundList!=null && rtdrefundList.size()>0){
					PdfPTable refundTable = new PdfPTable(widths1);
					refundTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					refundTable.setWidthPercentage(100);
					
					rindVidualGrossAmt		=	0.00;
					rindVidualDiscountAmt	=	0.00;
					rindVidualPreDisAmt	=	0.00;
					rindVidualNetAmt		=	0.00;
					rindVidualDepositAmt	=	0.00;
					rindVidualBillPayAmt	=	0.00;
					rindVidualCashAmt		=	0.00;
					rindVidualDebitAmt		=	0.00;
					rindVidualCreditAmt	=	0.00;
					rindVidualChequeAmt	=	0.00;
					rindVidualNeftAmt		=	0.00;
					rindVidualDueAmt		=	0.00;
					rindVidualCash1Amt		=	0.00;
					rindVidualDebit1Amt	=	0.00;
					rindVidualCredit1Amt	=	0.00;
					rindVidualCheque1Amt	=	0.00;
					rindVidualNeft1Amt		=	0.00;
					rindVidualDue1Amt		=	0.00;
					
					for(RtdRefundDailyCollectionVO vor : rtdrefundList){
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vor.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vor.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vor.getPatName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vor.getFatherOrSpouseName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d3 =	new PdfPCell(new  Paragraph(""+vor.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d4 =	new PdfPCell(new  Paragraph(""+vor.getBillNO(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d5 =	new PdfPCell(new  Paragraph(""+vor.getBillDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d6 =	new PdfPCell(new  Paragraph(""+df.format(vor.getTotAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d10 =	new PdfPCell(new  Paragraph(""+Math.round(vor.getCash()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d11 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDebitCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d12 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCreditCard()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d13 =	new PdfPCell(new  Paragraph(""+df.format(vor.getCheque()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d14 =	new PdfPCell(new  Paragraph(""+df.format(vor.getNeft()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						PdfPCell d15 =	new PdfPCell(new  Paragraph(""+df.format(vor.getDpst()),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						d15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						refundTable.addCell(d1);
						refundTable.addCell(d111);
						refundTable.addCell(d112);
						refundTable.addCell(d2);
						refundTable.addCell(d3);
						refundTable.addCell(d4);
						refundTable.addCell(d5);
						refundTable.addCell(d6);
						refundTable.addCell(d10);
						refundTable.addCell(d11);
						refundTable.addCell(d12);
						refundTable.addCell(d13);
						refundTable.addCell(d14);
						refundTable.addCell(d15);
						GrossAmt	+= vor.getTotAmt();
						rindVidualGrossAmt	+= vor.getTotAmt();
						
						
						if(vor.getCash()<0.00){
							rcash1Amt		+= vor.getCash();
							rindVidualCash1Amt	+= vor.getCash();
							
						}else{
							rcashAmt		+= vor.getCash();
							rindVidualCashAmt		+= vor.getCash();
						}
						if(vor.getDebitCard()<0.00){
							rdebit1Amt		+= vor.getDebitCard();
							rindVidualDebit1Amt		+= vor.getDebitCard();
						}else{
							rdebitAmt	+= vor.getDebitCard();
							rindVidualDebitAmt	+= vor.getDebitCard();
						}
						if(vor.getCreditCard()<0.00){
							rcredit1Amt		+= vor.getCreditCard();
							rindVidualCredit1Amt		+= vor.getCreditCard();
						}else{
							rcreditAmt	+= vor.getCreditCard();
							rindVidualCreditAmt	+= vor.getCreditCard();
						}
						if(vor.getCheque()<0.00){
							rcheque1Amt		+= vor.getCheque();
							rindVidualCheque1Amt		+= vor.getCheque();
						}else{
							rchequeAmt	+= vor.getCheque();
							rindVidualChequeAmt	+= vor.getCheque();
						}
						if(vor.getNeft()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rneftAmt		+= vor.getNeft();
							rindVidualNeftAmt		+= vor.getNeft();
						}
						if(vor.getDpst()<0.00){
							rneft1Amt		+= vor.getNeft();
							rindVidualNeft1Amt		+= vor.getNeft();
						}else{
							rdeposit	+= vor.getDpst();
							rindVidualdeposit += vor.getDpst();
						}
						
					}
					
					Paragraph rtdForm			=	new Paragraph("RTD Refund:-" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
					pForm.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(rtdForm);
					document.add(table1);
					document.add(refundTable);
					PdfPTable rtdTable2 = new PdfPTable(widths2);
					rtdTable2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					rtdTable2.setWidthPercentage(100);
					
					PdfPCell e3 =	new PdfPCell(new  Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e5 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e6 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e7 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e16 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e8 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e9 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualGrossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e10 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCashAmt+rindVidualCash1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e11 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualDebitAmt+rindVidualDebit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e12 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualCreditAmt+rindVidualCredit1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e13 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualChequeAmt+rindVidualCheque1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e14 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualNeftAmt+rindVidualNeft1Amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell e15 =	new PdfPCell(new  Paragraph(""+df.format(rindVidualdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e9.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e10.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					rtdTable2.addCell(e3);
					rtdTable2.addCell(e4);
					rtdTable2.addCell(e5);
					rtdTable2.addCell(e6);
					rtdTable2.addCell(e7);
					rtdTable2.addCell(e16);
					rtdTable2.addCell(e8);
					rtdTable2.addCell(e9);
					rtdTable2.addCell(e10);
					rtdTable2.addCell(e11);
					rtdTable2.addCell(e12);
					rtdTable2.addCell(e13);
					rtdTable2.addCell(e14);
					rtdTable2.addCell(e15);
					document.add(rtdTable2);
					document.add(new Paragraph("\n"));
				}
				document.newPage();
				document.add(new Paragraph("\n"));
				Paragraph pForm2			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				pForm2.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm2);
				Paragraph pForm3			=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
				pForm3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm3);
				document.add(new Paragraph("\n"));
				float[] widths3={0.10f,0.10f,0.60f,0.10f,0.10f};
				PdfPTable table3 = new PdfPTable(widths3);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				PdfPCell f1 =	new PdfPCell(new Paragraph("Cashier Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell f2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell f3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell f4 =	new PdfPCell(new Paragraph("Report Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell f5 =	new PdfPCell(new Paragraph(""+currentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				f1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				f5.disableBorderSide(Rectangle.BOX);
				table3.addCell(f1);
				table3.addCell(f2);
				table3.addCell(f3);
				table3.addCell(f4);
				table3.addCell(f5);
				document.add(new Paragraph("\n"));
				
				PdfPCell g1 =	new PdfPCell(new  Paragraph("From Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell g2 =	new PdfPCell(new  Paragraph(""+sdf.format(fromDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell g3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell g4 =	new PdfPCell(new  Paragraph("To Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell g5 =	new PdfPCell(new  Paragraph(""+sdf.format(toDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				g1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				g1.disableBorderSide(Rectangle.BOX);
				g2.disableBorderSide(Rectangle.BOX);
				g3.disableBorderSide(Rectangle.BOX);
				g4.disableBorderSide(Rectangle.BOX);
				g5.disableBorderSide(Rectangle.BOX);
				table3.addCell(g1);
				table3.addCell(g2);
				table3.addCell(g3);
				table3.addCell(g4);
				table3.addCell(g5);
				document.add(table3);
				
				float[] widths4={0.124f,0.124f,0.124f,0.124f,0.124f,0.124f,0.124f,0.124f};
				PdfPTable table4 = new PdfPTable(widths4);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				
				PdfPCell h1 =	new PdfPCell(new Paragraph("Description" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell h2 =	new PdfPCell(new Paragraph("Cash",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell h3 =	new PdfPCell(new Paragraph("Debit Card" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell h4 =	new PdfPCell(new Paragraph("Credit Card",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell h5 =	new PdfPCell(new Paragraph("Cheque",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell h6 =	new PdfPCell(new Paragraph("NEFT",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell h7 =	new PdfPCell(new Paragraph("Deposit",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell h8 =	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				h1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				h8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(h1);
				table4.addCell(h2);
				table4.addCell(h3);
				table4.addCell(h4);
				table4.addCell(h5);
				table4.addCell(h6);
				table4.addCell(h7);
				table4.addCell(h8);
				
				//Double	totalPaidAmt	=	cashAmt+(-cash1Amt)+debitAmt+creditAmt+chequeAmt+neftAmt;
				Double	totalPaidAmt	=	cashAmt+debitAmt+creditAmt+chequeAmt+neftAmt+deposit;
				PdfPCell i1 =	new PdfPCell(new Paragraph("Bills/Receipts" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell i2 =	new PdfPCell(new Paragraph(""+df.format(cashAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell i3 =	new PdfPCell(new Paragraph(""+df.format(debitAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell i4 =	new PdfPCell(new Paragraph(""+df.format(creditAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell i5 =	new PdfPCell(new Paragraph(""+df.format(chequeAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell i6 =	new PdfPCell(new Paragraph(""+df.format(neftAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell i7 =	new PdfPCell(new Paragraph(""+df.format(deposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell i8 =	new PdfPCell(new Paragraph(""+df.format(totalPaidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				i1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				i2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				i8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(i1);
				table4.addCell(i2);
				table4.addCell(i3);
				table4.addCell(i4);
				table4.addCell(i5);
				table4.addCell(i6);
				table4.addCell(i7);
				table4.addCell(i8);
				
				Double refundAmt	=	rcashAmt+rdebitAmt+rcreditAmt+rchequeAmt+rneftAmt+rdeposit;
				PdfPCell j1 =	new PdfPCell(new Paragraph("Cancelled Bills/Receipts" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell j2 =	new PdfPCell(new Paragraph(""+df.format(rcashAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell j3 =	new PdfPCell(new Paragraph(""+df.format(rdebitAmt) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell j4 =	new PdfPCell(new Paragraph(""+df.format(rcreditAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell j5 =	new PdfPCell(new Paragraph(""+df.format(rchequeAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell j6 =	new PdfPCell(new Paragraph(""+df.format(rneftAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell j7 =	new PdfPCell(new Paragraph(""+df.format(rdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell j8 =	new PdfPCell(new Paragraph(""+df.format(refundAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				j1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				j2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				j8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(j1);
				table4.addCell(j2);
				table4.addCell(j3);
				table4.addCell(j4);
				table4.addCell(j5);
				table4.addCell(j6);
				table4.addCell(j7);
				table4.addCell(j8);
				
				Double	PaidAmtWthRefund	=	cashAmt+debitAmt+creditAmt+chequeAmt+neftAmt+deposit-(rcashAmt+rdebitAmt+rcreditAmt+rchequeAmt+rneftAmt+rdeposit);
				PdfPCell k1 =	new PdfPCell(new Paragraph("Total" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell k2 =	new PdfPCell(new Paragraph(""+df.format(cashAmt-rcashAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell k3 =	new PdfPCell(new Paragraph(""+df.format(debitAmt-rdebitAmt) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell k4 =	new PdfPCell(new Paragraph(""+df.format(creditAmt-rcreditAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell k5 =	new PdfPCell(new Paragraph(""+df.format(chequeAmt-rchequeAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell k6 =	new PdfPCell(new Paragraph(""+df.format(neftAmt-rneftAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell k7 =	new PdfPCell(new Paragraph(""+df.format(deposit-rdeposit),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell k8 =	new PdfPCell(new Paragraph(""+df.format(PaidAmtWthRefund),FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				
				k1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				k8.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.addCell(k1);
				table4.addCell(k2);
				table4.addCell(k3);
				table4.addCell(k4);
				table4.addCell(k5);
				table4.addCell(k6);
				table4.addCell(k7);
				table4.addCell(k8);
				document.add(table4);
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				
				float[] widths5={0.30f,0.10f,0.10f,0.10f,0.30f};
				PdfPTable table5 = new PdfPTable(widths5);
				table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table5.setWidthPercentage(100);
				
				PdfPCell l1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell l2 =	new PdfPCell(new Paragraph("Denomination",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell l3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell l4 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell l5 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				l1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				l2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l1.disableBorderSide(Rectangle.BOX);
				l2.disableBorderSide(Rectangle.RIGHT);
				l3.disableBorderSide(Rectangle.LEFT);
				l3.disableBorderSide(Rectangle.RIGHT);
				l4.disableBorderSide(Rectangle.LEFT);
				l5.disableBorderSide(Rectangle.BOX);
				table5.addCell(l1);
				table5.addCell(l2);
				table5.addCell(l3);
				table5.addCell(l4);
				table5.addCell(l5);
				
				PdfPCell m1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell m2 =	new PdfPCell(new Paragraph("Particular",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell m3 =	new PdfPCell(new Paragraph("Count",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell m4 =	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell m5 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				m1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				m1.disableBorderSide(Rectangle.BOX);
				m5.disableBorderSide(Rectangle.BOX);
				table5.addCell(m1);
				table5.addCell(m2);
				table5.addCell(m3);
				table5.addCell(m4);
				table5.addCell(m5);
				
				int	a[]	=new int[]{2000,500,100,50,20,10,5,2,1};
				for(int	ii=0;ii<a.length;ii++){
					PdfPCell n1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell n2 =	new PdfPCell(new Paragraph(""+a[ii]+"*",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
					PdfPCell n3 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell n4 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
					PdfPCell n5 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
					n1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					n1.disableBorderSide(Rectangle.BOX);
					n5.disableBorderSide(Rectangle.BOX);
					table5.addCell(n1);
					table5.addCell(n2);
					table5.addCell(n3);
					table5.addCell(n4);
					table5.addCell(n5);
				}
				
				PdfPCell o1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell o2 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				PdfPCell o3 =	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell o4 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
				PdfPCell o5 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.NORMAL,Color.BLACK)));
				o1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				o1.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o5.disableBorderSide(Rectangle.BOX);
				table5.addCell(o1);
				table5.addCell(o2);
				table5.addCell(o3);
				table5.addCell(o4);
				table5.addCell(o5);
				document.add(table5);
				document.close();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
	}
	public UserProfilesTbl selectUserBean(Integer userId){
		UserProfilesTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			UserProfilesTbl head		=	(UserProfilesTbl)session.createQuery("from UserProfilesTbl u where u.userId='"+userId+"' ").uniqueResult();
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
			 if(session.isOpen()){session.close();}
		}
		return bean;
	}
	public boolean PrintConsolidatedScrollReport(Date fromDate,Date toDate,ServletRequest request){
		
		String userName="";
		SimpleDateFormat	sdf	=	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		boolean	 flag	=	false;
		Date   tDate = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			ScrollVO vo = new ScrollVO();
			ScrollIPVO IPVO = new ScrollIPVO();
			ScrollRTVO RTVO = new ScrollRTVO();
			ScrollPHVO PHVO = new ScrollPHVO();
			OpRefundScrollVO OPRVO = new OpRefundScrollVO();
			IpRefundScrollVO IPRVO = new IpRefundScrollVO();
			RtRefundScrollVO RTRVO = new RtRefundScrollVO();
			PhRefundScrollVO PHRVO = new PhRefundScrollVO();
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			
			ArrayList userList = new ArrayList();
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(p.generatedBy) from PaymentDetailsTbl p where  p.totalAmount>0 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			userList	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			session.close();
			flag	=	true;
			//scroll report detailed
			com.lowagie.text.Document document 	=	 new com.lowagie.text.Document(PageSize.A4.rotate(), 50, 50, 30, 30);
			String str 		=	 request.getRealPath("/");
			str 			=	 str+"/Prints/Scroll1.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			String header	=	util.getHospitals();
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			String subHeader	=	"Scroll-Report";
			Paragraph pForm1			=	new Paragraph(subHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm1);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.10f,0.10f,0.60f,0.10f,0.10f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("From Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+sdf.format(fromDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph("To Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b5 =	new PdfPCell(new  Paragraph(""+sdf.format(toDate),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			b2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			b3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			b4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			b5.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsMAIN={0.30f,0.20f,0.20f,0.20f};
			PdfPTable tableR = new PdfPTable(widthsMAIN);
			tableR.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tableR.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Cash",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Card",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k4  =new PdfPCell(new Paragraph("Cheque",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			k1.disableBorderSide(Rectangle.BOX);
			k2.disableBorderSide(Rectangle.BOX);
			k3.disableBorderSide(Rectangle.BOX);
			k4.disableBorderSide(Rectangle.BOX);
			tableR.addCell(k1);
			tableR.addCell(k2);
			tableR.addCell(k3);
			tableR.addCell(k4);
			document.add(tableR);
			document.add(new Paragraph("\n"));
			
			Double totCash1=0.00;
			Double totCredit1=0.00;
			Double totCheque1=0.00;
			Double rtotCash1=0.00;
			Double rtotCredit1=0.00;
			Double rtotCheque1=0.00;
			for(int i=0;i<userList.size();i++){
				userName = userList.get(i).toString();
				vo		=	getScrollReportOpd(fromDate,toDate,userName);
				IPVO	=   getScrollReportIpd(fromDate,toDate,userName);
				RTVO	=   getScrollReportRtd(fromDate,toDate,userName);
				PHVO	= 	getScrollReportPh(fromDate,toDate,userName);
				OPRVO   =   getScrollReportRefundOpd(fromDate, toDate, userName);
				IPRVO   =   getScrollReportRefundIpd(fromDate, toDate, userName);
				RTRVO   =   getScrollReportRefundRt(fromDate, toDate, userName);
				PHRVO	=   getScrollReportRefundPh(fromDate, toDate, userName);
				
				Double totCash=0.00;
				Double totCredit=0.00;
				Double totCheque=0.00;
				Double rtotCash=0.00;
				Double rtotCredit=0.00;
				Double rtotCheque=0.00;
				Double finalTotCash=0.00;
				Double finalTotCredit=0.00;
				Double finalTotCheque=0.00;
				
				if(vo.getGrosstotAmt()!=null && !vo.getGrosstotAmt().equals("")){
					Double tot=vo.getGrosstotAmt();
					if(tot>0){
						float[] widths3={0.50f,050f};
						PdfPTable table2 = new PdfPTable(widths3);
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,20,Font.BOLD,Color.BLACK)));
						a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						table2.addCell(a1);
						table2.addCell(a2);
						document.add(table2);
					}
				}else if(IPVO.getGrosstotAmt()!=null && !IPVO.getGrosstotAmt().equals("")){
					Double tot=IPVO.getGrosstotAmt();
					if(tot>0){
						float[] widths3={0.50f,050f};
						PdfPTable table2 = new PdfPTable(widths3);
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,20,Font.BOLD,Color.BLACK)));
						a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						table2.addCell(a1);
						table2.addCell(a2);
						document.add(table2);
					}
				}else if(RTVO.getGrosstotAmt()!=null && !RTVO.getGrosstotAmt().equals("")){
					Double tot=RTVO.getGrosstotAmt();
					if(tot>0){
						float[] widths3={0.50f,050f};
						PdfPTable table2 = new PdfPTable(widths3);
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,20,Font.BOLD,Color.BLACK)));
						a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						table2.addCell(a1);
						table2.addCell(a2);
						document.add(table2);
					}
				}else if(PHVO.getGrosstotAmt()!=null && !PHVO.getGrosstotAmt().equals("")){
					Double tot=PHVO.getGrosstotAmt();
					if(tot>0){
						float[] widths3={0.50f,050f};
						PdfPTable table2 = new PdfPTable(widths3);
						table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table2.setWidthPercentage(100);
						PdfPCell a1 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD,Color.BLACK)));
						PdfPCell a2 =	new PdfPCell(new Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,20,Font.BOLD,Color.BLACK)));
						a1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						table2.addCell(a1);
						table2.addCell(a2);
						document.add(table2);
					}
				}
			if(vo.getGrosstotAmt()!=null && !vo.getGrosstotAmt().equals("")){
				Double tot=vo.getGrosstotAmt();
				if(tot>0){
				if(vo!=null){
					float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+vo.getOpd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+vo.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+vo.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+vo.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						totCash=totCash+vo.getGrandCash();
						totCredit=totCredit+vo.getGrandCard();
						totCheque=totCheque+vo.getGrandChque();
						totCash1=totCash1+totCash;
						totCredit1=totCredit1+totCredit;
						totCheque1=totCheque1+totCheque;
				}
				}
			
			}
			if(IPVO.getGrosstotAmt()!=null && !IPVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=IPVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+IPVO.getIpd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+IPVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+IPVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+IPVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						totCash=totCash+IPVO.getGrandCash();
						totCredit=totCredit+IPVO.getGrandCard();
						totCheque=totCheque+IPVO.getGrandChque();
						totCash1=totCash1+totCash;
						totCredit1=totCredit1+totCredit;
						totCheque1=totCheque1+totCheque;
			}
			}
			if(RTVO.getGrosstotAmt()!=null && !RTVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=RTVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+RTVO.getRtd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+RTVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+RTVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+RTVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						totCash=totCash+RTVO.getGrandCash();
						totCredit=totCredit+RTVO.getGrandCard();
						totCheque=totCheque+RTVO.getGrandChque();
						totCash1=totCash1+totCash;
						totCredit1=totCredit1+totCredit;
						totCheque1=totCheque1+totCheque;
			}
			}
			if(PHVO.getGrosstotAmt()!=null && !PHVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=PHVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+PHVO.getPh(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+PHVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+PHVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+PHVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						totCash=totCash+PHVO.getGrandCash();
						totCredit=totCredit+PHVO.getGrandCard();
						totCheque=totCheque+PHVO.getGrandChque();
						totCash1=totCash1+totCash;
						totCredit1=totCredit1+totCredit;
						totCheque1=totCheque1+totCheque;
			}
			}
			if(totCash>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+totCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+totCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+totCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));	
			}else if(totCredit>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+totCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+totCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+totCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));	
			}else if(totCheque>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+totCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+totCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+totCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));	
			}
			if(OPRVO.getGrosstotAmt()!=null && !OPRVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=OPRVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+OPRVO.getOpd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+OPRVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+OPRVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+OPRVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						rtotCash=rtotCash+OPRVO.getGrandCash();
						rtotCredit=rtotCredit+OPRVO.getGrandCard();
						rtotCheque=rtotCheque+OPRVO.getGrandChque();
						rtotCash1=rtotCash1+rtotCash;
						rtotCredit1=rtotCredit1+rtotCredit;
						rtotCheque1=rtotCheque1+rtotCheque;
			}
			}
			if(IPRVO.getGrosstotAmt()!=null && !IPRVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=IPRVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+IPRVO.getIpd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+IPRVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+IPRVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+IPRVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						rtotCash=rtotCash+IPRVO.getGrandCash();
						rtotCredit=rtotCredit+IPRVO.getGrandCard();
						rtotCheque=rtotCheque+IPRVO.getGrandChque();
						rtotCash1=rtotCash1+rtotCash;
						rtotCredit1=rtotCredit1+rtotCredit;
						rtotCheque1=rtotCheque1+rtotCheque;
			}
			}
			if(RTRVO.getGrosstotAmt()!=null && !RTRVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=RTRVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+RTRVO.getRtd(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+RTRVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+RTRVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+RTRVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						rtotCash=rtotCash+RTRVO.getGrandCash();
						rtotCredit=rtotCredit+RTRVO.getGrandCard();
						rtotCheque=rtotCheque+RTRVO.getGrandChque();
						rtotCash1=rtotCash1+rtotCash;
						rtotCredit1=rtotCredit1+rtotCredit;
						rtotCheque1=rtotCheque1+rtotCheque;
			}
			}
			if(PHRVO.getGrosstotAmt()!=null && !PHRVO.getGrosstotAmt().equals("")){
				float[] widthsOPD={0.30f,0.20f,0.20f,0.20f};
				Double tot=PHRVO.getGrosstotAmt();
				if(tot>0){
					PdfPTable opdTable = new PdfPTable(widthsOPD);
					opdTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					opdTable.setWidthPercentage(100);
						PdfPCell d1 =	new PdfPCell(new  Paragraph(""+PHRVO.getPh(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d111 =	new PdfPCell(new  Paragraph(""+PHRVO.getGrandCash(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d112 =	new PdfPCell(new  Paragraph(""+PHRVO.getGrandCard(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell d2 =	new PdfPCell(new  Paragraph(""+PHRVO.getGrandChque(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						d1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						d1.disableBorderSide(Rectangle.BOX);
						d111.disableBorderSide(Rectangle.BOX);
						d112.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						opdTable.addCell(d1);
						opdTable.addCell(d111);
						opdTable.addCell(d112);
						opdTable.addCell(d2);
						document.add(opdTable);
						rtotCash=rtotCash+PHRVO.getGrandCash();
						rtotCredit=rtotCredit+PHRVO.getGrandCard();
						rtotCheque=rtotCheque+PHRVO.getGrandChque();
						rtotCash1=rtotCash1+rtotCash;
						rtotCredit1=rtotCredit1+rtotCredit;
						rtotCheque1=rtotCheque1+rtotCheque;
			}
			}
			if(rtotCash>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalRefunds",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+rtotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+rtotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+rtotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				
				finalTotCash 	= totCash-rtotCash;
				finalTotCredit  = totCredit-rtotCredit; 
				finalTotCheque	= totCheque-rtotCheque;
				
				//document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN2={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR2 = new PdfPTable(widthsMAIN2);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				PdfPCell  k12  =new PdfPCell(new Paragraph("NetCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k22  =new PdfPCell(new Paragraph(""+finalTotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k32  =new PdfPCell(new Paragraph(""+finalTotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k42  =new PdfPCell(new Paragraph(""+finalTotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k12.disableBorderSide(Rectangle.BOX);
				k22.disableBorderSide(Rectangle.BOX);
				k32.disableBorderSide(Rectangle.BOX);
				k42.disableBorderSide(Rectangle.BOX);
				tableR2.addCell(k12);
				tableR2.addCell(k22);
				tableR2.addCell(k32);
				tableR2.addCell(k42);
				document.add(tableR2);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
			}
			else if(rtotCredit>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+rtotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+rtotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+rtotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				
				finalTotCash 	= totCash-rtotCash;
				finalTotCredit  = totCredit-rtotCredit; 
				finalTotCheque	= totCheque-rtotCheque;
				
				//document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN2={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR2 = new PdfPTable(widthsMAIN2);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				PdfPCell  k12  =new PdfPCell(new Paragraph("NetCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k22  =new PdfPCell(new Paragraph(""+finalTotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k32  =new PdfPCell(new Paragraph(""+finalTotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k42  =new PdfPCell(new Paragraph(""+finalTotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k12.disableBorderSide(Rectangle.BOX);
				k22.disableBorderSide(Rectangle.BOX);
				k32.disableBorderSide(Rectangle.BOX);
				k42.disableBorderSide(Rectangle.BOX);
				tableR2.addCell(k12);
				tableR2.addCell(k22);
				tableR2.addCell(k32);
				tableR2.addCell(k42);
				document.add(tableR2);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
			}else if(rtotCheque>0){
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				float[] widthsMAIN1={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR1 = new PdfPTable(widthsMAIN1);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				tableR1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR1.setWidthPercentage(100);
				PdfPCell  k11  =new PdfPCell(new Paragraph("TotalRefunds",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k21  =new PdfPCell(new Paragraph(""+rtotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k31  =new PdfPCell(new Paragraph(""+rtotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k41  =new PdfPCell(new Paragraph(""+rtotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k11.disableBorderSide(Rectangle.BOX);
				k21.disableBorderSide(Rectangle.BOX);
				k31.disableBorderSide(Rectangle.BOX);
				k41.disableBorderSide(Rectangle.BOX);
				tableR1.addCell(k11);
				tableR1.addCell(k21);
				tableR1.addCell(k31);
				tableR1.addCell(k41);
				document.add(tableR1);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
				
				finalTotCash 	= totCash-rtotCash;
				finalTotCredit  = totCredit-rtotCredit; 
				finalTotCheque	= totCheque-rtotCheque;
				
				float[] widthsMAIN2={0.30f,0.20f,0.20f,0.20f};
				PdfPTable tableR2 = new PdfPTable(widthsMAIN2);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				tableR2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				tableR2.setWidthPercentage(100);
				PdfPCell  k12  =new PdfPCell(new Paragraph("NetCollections",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k22  =new PdfPCell(new Paragraph(""+finalTotCash,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k32  =new PdfPCell(new Paragraph(""+finalTotCredit,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k42  =new PdfPCell(new Paragraph(""+finalTotCheque,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				k12.disableBorderSide(Rectangle.BOX);
				k22.disableBorderSide(Rectangle.BOX);
				k32.disableBorderSide(Rectangle.BOX);
				k42.disableBorderSide(Rectangle.BOX);
				tableR2.addCell(k12);
				tableR2.addCell(k22);
				tableR2.addCell(k32);
				tableR2.addCell(k42);
				document.add(tableR2);
				document.add(new Paragraph("__________________________________________________________________________________________________"));
			}
			
		}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths4={0.25f,0.25f,0.25f,0.25f};
			PdfPTable table4 = new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			
			PdfPCell h1 =	new PdfPCell(new Paragraph("Description" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell h2 =	new PdfPCell(new Paragraph("Cash",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell h3 =	new PdfPCell(new Paragraph("DebitCredit Card" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell h4 =	new PdfPCell(new Paragraph("Cheque/NEFT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			h1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			h2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			h3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			h4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.addCell(h1);
			table4.addCell(h2);
			table4.addCell(h3);
			table4.addCell(h4);
			
			PdfPCell i1 =	new PdfPCell(new Paragraph("Bills/Receipts" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell i2 =	new PdfPCell(new Paragraph(""+df.format(totCash1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell i3 =	new PdfPCell(new Paragraph(""+df.format(totCredit1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell i4 =	new PdfPCell(new Paragraph(""+df.format(totCheque1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			i1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			i2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			i3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			i4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.addCell(i1);
			table4.addCell(i2);
			table4.addCell(i3);
			table4.addCell(i4);
			
			PdfPCell j1 =	new PdfPCell(new Paragraph("Cancelled Bills/Receipts" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell j2 =	new PdfPCell(new Paragraph(""+df.format(rtotCash1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell j3 =	new PdfPCell(new Paragraph(""+df.format(rtotCredit1) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell j4 =	new PdfPCell(new Paragraph(""+df.format(rtotCheque1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			j1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			j2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			j3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			j4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.addCell(j1);
			table4.addCell(j2);
			table4.addCell(j3);
			table4.addCell(j4);
			
			PdfPCell s1 =	new PdfPCell(new Paragraph("Total" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell s2 =	new PdfPCell(new Paragraph(""+df.format(totCash1-rtotCash1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell s3 =	new PdfPCell(new Paragraph(""+df.format(totCredit1-rtotCredit1) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell s4 =	new PdfPCell(new Paragraph(""+df.format(totCheque1-rtotCheque1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			s1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			s2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			s3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			s4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.addCell(s1);
			table4.addCell(s2);
			table4.addCell(s3);
			table4.addCell(s4);
			document.add(table4);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
	}
	public ArrayList getScrollReportData(Date fromDate,Date toDate,String userName){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<RegistrationPaymentTbl>	list4	=	new ArrayList();
		ArrayList<DailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'OPCS%' or p.receiptId like 'IPAR%' or p.receiptId like 'IPRC%' or p.receiptId like 'RTRC%' or p.receiptId like 'RTAR%') and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				vo.setReceiptNo(bean.getReceiptId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getReceiptId().contains("OPCS")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}else if(bean.getReceiptId().contains("IPAR")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}else if(bean.getReceiptId().contains("IPRC")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
					vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
					vo.setBillNO("");
					}
				}else if(bean.getReceiptId().contains("RTRC")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
					vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
					vo.setBillNO("");
					}
				}else if(bean.getReceiptId().contains("RTAR")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
					vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
					vo.setBillNO("");
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									
									vo.setCash(pay.getAmount());
								}else{
									
									Double	cash	=	vo.getCash();
									vo.setCash(cash+pay.getAmount());
									
									
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1002://credit card
								if(vo.getCreditCard()==null){
									vo.setCreditCard(pay.getAmount());
								}else{
									Double	credit	=	vo.getCreditCard();
									vo.setCreditCard(credit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(pay.getAmount());
								}else{
									Double	debit	=	vo.getDebitCard();
									vo.setDebitCard(debit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(pay.getAmount());
								}else{
									Double	cheque	=	vo.getCheque();
									vo.setCheque(cheque+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1007://deposit
								if(vo.getDpst()==null){
									vo.setDpst(pay.getAmount());
								}else{
									Double	dpst	=	vo.getNeft();
									vo.setDpst(dpst+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								break;	
						}
					}
				}
				}
			}else{
				vo.setCash(0.00);
				vo.setDebitCard(0.00);
				vo.setCreditCard(0.00);
				vo.setCheque(0.00);
				vo.setNeft(0.00);
				vo.setDpst(0.00);
			}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
			StringBuffer queryBuf4	=	 new StringBuffer("from RegistrationPaymentTbl reg where reg.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf4.append(" and reg.paymentDate >= '"+sdf.format(fromDate)+"' and reg.paymentDate < '"+sdf.format(tDate)+"'");
			}
			list4	=	(ArrayList<RegistrationPaymentTbl>)session.createQuery(queryBuf4.toString()).list();
			for(RegistrationPaymentTbl bean:list4){
				DailyCollectionVO vo	=	 new DailyCollectionVO();
				Double paidAmt	=	0.00;
				if(bean.getPaymentAmount()!=null && !bean.getPaymentAmount().equals("") && bean.getPaymentAmount()>0){
					paidAmt =	bean.getPaymentAmount();
				}
				vo.setBillNO(bean.getRegistrationPaymentId().toString());
				vo.setReceiptNo(bean.getRegistrationPaymentId().toString());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setEpisodeId("");
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				vo.setTotAmt(paidAmt);
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getPaymentDate()));
				if(bean.getMasterPaymentModeTbl()!=null){
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Cash")){
						if(paidAmt!=null && !paidAmt.equals("") && paidAmt>0){
							vo.setCash(paidAmt);
						}
						else{
							vo.setCash(0.00);
						}
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDpst(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Credit Card")){
						if(paidAmt!=null && !paidAmt.equals("") && paidAmt>0){
							vo.setCreditCard(paidAmt);
						}
						else{
							vo.setCreditCard(0.00);
						}
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDpst(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("Debit Card")){
						if(paidAmt!=null && !paidAmt.equals("") && paidAmt>0){
							vo.setDebitCard(paidAmt);
						}
						else{
							vo.setDebitCard(0.00);
						}
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setNeft(0.00);
						vo.setDpst(0.00);
					}
					if(bean.getMasterPaymentModeTbl().getPaymentModeDesc().equalsIgnoreCase("CHEQUE")){
						if(paidAmt!=null && !paidAmt.equals("") && paidAmt>0){
							vo.setCheque(paidAmt);
						}
						else{
							vo.setCheque(0.00);
						}
						vo.setCash(0.00);
						vo.setCheque(0.00);
						vo.setCreditCard(0.00);
						vo.setDebitCard(0.00);
						vo.setNeft(0.00);
						vo.setDpst(0.00);
					}
				}else{
					vo.setCash(0.00);
					vo.setCheque(0.00);
					vo.setCreditCard(0.00);
					vo.setDebitCard(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}
				finalList.add(vo);
			}
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getScrollReportDatar(Date fromDate,Date toDate,String userName){
		
		ArrayList<RefundHeaderTbl>		list1		=	new ArrayList();
		ArrayList<RefundDailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from RefundHeaderTbl p where (p.refundId like 'OPTR%' ) and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list1	 =	(ArrayList<RefundHeaderTbl>) session.createQuery(queryBuf.toString()).list();
			for(RefundHeaderTbl bean : list1){
				RefundDailyCollectionVO vo	=	 new RefundDailyCollectionVO();
				vo.setReceiptNo(bean.getRefundId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getRefundId().contains("OPTR")){
					
					vo.setTotAmt(bean.getTotalRefundAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}
				ArrayList<MultiModeRefundDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModeRefundDetailsTbl>)session.createQuery("from MultiModeRefundDetailsTbl m where m.refundHeaderTbl.refundId='"+bean.getRefundId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModeRefundDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									vo.setCash(pay.getAmount());
								}else{
									if((vo.getCash()==null) || (vo.getCash().equals(""))){
										Double	cash	=	0.0;
										vo.setCash(cash);
									}
									else{
										Double	cash	=	vo.getCash();
										vo.setCash(cash+pay.getAmount());
									}
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1002://credit card
								if(vo.getCreditCard()==null){
									vo.setCreditCard(pay.getAmount());
								}else{
									if((vo.getCreditCard()==null)||(vo.getCreditCard().equals(""))){
										Double	credit	=	0.0;
										vo.setCreditCard(credit);
									}
									else{
										Double	credit	=	vo.getCreditCard();
										vo.setCreditCard(credit+pay.getAmount());
									}
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(pay.getAmount());
								}else{
									if((vo.getDebitCard()==null)||(vo.getDebitCard().equals(""))){
										Double	debit	=	0.0;
										vo.setDebitCard(debit);
									}else{
										Double	debit	=	vo.getDebitCard();
										vo.setDebitCard(debit+pay.getAmount());
									}
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(pay.getAmount());
								}else{
									if((vo.getCheque()==null)||(vo.getCheque().equals(""))){
										Double	cheque	=	0.0;
										vo.setCheque(cheque);
									}else{
										Double	cheque	=	vo.getCheque();
										vo.setCheque(cheque+pay.getAmount());
									}
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(pay.getAmount());
								}else{
									if((vo.getNeft()==null)||(vo.getNeft().equals(""))){
										Double	neft	=	0.0;
										vo.setNeft(neft);
									}
									else{
										Double	neft	=	vo.getNeft();
										vo.setNeft(neft+pay.getAmount());
									}
									
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1007://deposit
								if(vo.getDpst()==null){
									vo.setDpst(pay.getAmount());
								}else{
									if((vo.getDpst()==null)||(vo.getDpst().equals(""))){
										Double	dpst	=	0.0;
										vo.setDpst(dpst);
									}else{
										Double	dpst	=	vo.getNeft();
										vo.setDpst(dpst+pay.getAmount());
									}
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								break;	
						}
					}
				}
				}
			}
				else{
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getScrollReportDataripd(Date fromDate,Date toDate,String userName){
		
		ArrayList<CreditNoteTbl>		list3		=	new ArrayList();
		ArrayList<IpdRefundDailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from CreditNoteTbl p where (p.creditNoteId like 'CRNT%' ) and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list3	 =	(ArrayList<CreditNoteTbl>) session.createQuery(queryBuf.toString()).list();
			for(CreditNoteTbl bean : list3){
				IpdRefundDailyCollectionVO vo	=	 new IpdRefundDailyCollectionVO();
				vo.setReceiptNo(bean.getCreditNoteId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getCreditNoteId().contains("CRNT")){
					
					vo.setTotAmt(bean.getTotalRefundAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}
				if(bean.getCreditNoteAmount()!=null && bean.getCreditNoteAmount()>0 ){
					vo.setTotAmt(bean.getCreditNoteAmount());
					vo.setCash(bean.getCreditNoteAmount());
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else{
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getScrollReportDatarrtd(Date fromDate,Date toDate,String userName){
		
		ArrayList<CreditNoteTbl>		list3		=	new ArrayList();
		ArrayList<RtdRefundDailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from CreditNoteTbl p where (p.creditNoteId like 'RTNT%' ) and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list3	 =	(ArrayList<CreditNoteTbl>) session.createQuery(queryBuf.toString()).list();
			for(CreditNoteTbl bean : list3){
				RtdRefundDailyCollectionVO vo	=	 new RtdRefundDailyCollectionVO();
				vo.setReceiptNo(bean.getCreditNoteId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getCreditNoteId().contains("RTNT")){
					
					vo.setTotAmt(bean.getTotalRefundAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}
				if(bean.getCreditNoteAmount()!=null && bean.getCreditNoteAmount()>0 ){
					vo.setTotAmt(bean.getCreditNoteAmount());
					vo.setCash(bean.getCreditNoteAmount());
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else{
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}	
	public ArrayList getScrollReportDatadpt(Date fromDate,Date toDate,String userName){
		
		
		ArrayList<SplDepModeTbl> 	list		=	new ArrayList();
		ArrayList<DepositDailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from SplDepModeTbl p where p.amount>0  and p.splDepHeaderTbl.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<SplDepModeTbl>) session.createQuery(queryBuf.toString()).list();
			for(SplDepModeTbl bean : list){
				DepositDailyCollectionVO vo	=	 new DepositDailyCollectionVO();
				vo.setReceiptNo(bean.getSplDepModeId().toString());
				if(bean.getSplDepHeaderTbl().getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getSplDepHeaderTbl().getPatientDetailsTbl()));
					if(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName()!=null && !bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getSpouseName());
					}else if(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName()!=null && !bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getSplDepHeaderTbl().getPatientDetailsTbl().getFatherName());
					}
				}
				vo.setEpisodeId("");
				vo.setEpisodeType("");
				vo.setBillNO(bean.getSplDepHeaderTbl().getSplDepHeaderId());
				if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1001){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(bean.getAmount());
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1002){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(0.00);
					vo.setDebitCard(bean.getAmount());
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1003){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(bean.getAmount());
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1004){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(bean.getAmount());
					vo.setNeft(0.00);
					vo.setDpst(0.00);
				}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1005){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(bean.getAmount());
					vo.setDpst(0.00);
				}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1007){
					vo.setTotAmt(bean.getAmount());
					vo.setCash(0.00);
					vo.setDebitCard(0.00);
					vo.setCreditCard(0.00);
					vo.setCheque(0.00);
					vo.setNeft(0.00);
					vo.setDpst(bean.getAmount());
				}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getScrollReportDataPharmacy(Date fromDate,Date toDate,String userName){
		
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<PharmacyDailyCollectionVO> finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'PHCS%') and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				PharmacyDailyCollectionVO vo	=	 new PharmacyDailyCollectionVO();
				vo.setReceiptNo(bean.getReceiptId());
				if(bean.getPatientDetailsTbl()!=null){
					vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					vo.setPatName(util.getPatientFullName(bean.getPatientDetailsTbl()));
					if(bean.getPatientDetailsTbl().getSpouseName()!=null && !bean.getPatientDetailsTbl().getSpouseName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getSpouseName());
					}else if(bean.getPatientDetailsTbl().getFatherName()!=null && !bean.getPatientDetailsTbl().getFatherName().equals("")){
						vo.setFatherOrSpouseName(bean.getPatientDetailsTbl().getFatherName());
					}
				}
				if(bean.getEpisodeDetailsTbl()!=null){ 
					vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
					
					vo.setEpisodeType(bean.getEpisodeDetailsTbl().getEpisodeType());
				}
				if(bean.getReceiptId().contains("PHCS")){
					
					vo.setTotAmt(bean.getTotalAmount());
					if(bean.getPatientPaymentHeaderTbl()!=null){
						vo.setBillNO(bean.getPatientPaymentHeaderTbl().getBillNo());
					}
					else{
						vo.setBillNO("");
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(vo.getCash()==null){
									
									vo.setCash(pay.getAmount());
								}else{
									
									Double	cash	=	vo.getCash();
									vo.setCash(cash+pay.getAmount());
									
									
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1002://credit card
								if(vo.getCreditCard()==null){
									vo.setCreditCard(pay.getAmount());
								}else{
									Double	credit	=	vo.getCreditCard();
									vo.setCreditCard(credit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1003://debit card
								if(vo.getDebitCard()==null){
									vo.setDebitCard(pay.getAmount());
								}else{
									Double	debit	=	vo.getDebitCard();
									vo.setDebitCard(debit+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1004://cheque
								if(vo.getCheque()==null){
									vo.setCheque(pay.getAmount());
								}else{
									Double	cheque	=	vo.getCheque();
									vo.setCheque(cheque+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1005://neft
								if(vo.getNeft()==null){
									vo.setNeft(pay.getAmount());
								}else{
									Double	neft	=	vo.getNeft();
									vo.setNeft(neft+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getDpst()==null){
									vo.setDpst(0.00);
								}
								break;
							case 1007://deposit
								if(vo.getDpst()==null){
									vo.setDpst(pay.getAmount());
								}else{
									Double	dpst	=	vo.getNeft();
									vo.setDpst(dpst+pay.getAmount());
								}
								if(vo.getCash()==null){
									vo.setCash(0.00);
								}
								if(vo.getCreditCard()==null){
									vo.setCreditCard(0.00);
								}
								if(vo.getDebitCard()==null){
									vo.setDebitCard(0.00);
								}
								if(vo.getCheque()==null){
									vo.setCheque(0.00);
								}
								if(vo.getNeft()==null){
									vo.setNeft(0.00);
								}
								break;	
						}
					}
				}
				}
			}else{
				vo.setCash(0.00);
				vo.setDebitCard(0.00);
				vo.setCreditCard(0.00);
				vo.setCheque(0.00);
				vo.setNeft(0.00);
				vo.setDpst(0.00);
			}
				vo.setUserName(bean.getGeneratedBy());
				vo.setBillDate(sdf.format(bean.getGeneratedDate()));
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ScrollVO getScrollReportOpd(Date fromDate,Date toDate,String userName){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<ScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		ScrollVO vo	=	 new ScrollVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'OPCS%' ) and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
					vo.setOpd("OP-Collections");
					if(bean.getReceiptId().contains("OPCS")){
					
					if(bean.getTotalAmount()!=null && bean.getTotalAmount()>0){
						totAmt=totAmt+bean.getTotalAmount();
						
					}
					}
					
				vo.setGrosstotAmt(totAmt);	
				vo.setUserName(userName);
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public ScrollIPVO getScrollReportIpd(Date fromDate,Date toDate,String userName){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<ScrollIPVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		ScrollIPVO vo		=	 new ScrollIPVO();
		Double totAmt		=	0.00;
		Double totAmt1		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'IPAR%'or p.receiptId like 'IPRC%' ) and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				if(bean.getReceiptId().contains("IPAR")){
					
					vo.setTotAmt(bean.getTotalAmount());
					totAmt=totAmt+bean.getTotalAmount();
				}
				if(bean.getReceiptId().contains("IPRC")){
					
					vo.setTotAmt(bean.getTotalAmount());
					totAmt1=totAmt+bean.getTotalAmount();
				}
				Double abctot=totAmt+totAmt1;
				vo.setGrosstotAmt(abctot);
				vo.setUserName(userName);
				vo.setIpd("IP-Collections");
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public ScrollRTVO getScrollReportRtd(Date fromDate,Date toDate,String userName){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<ScrollRTVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		ScrollRTVO vo		=	 new ScrollRTVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Double totAmt1		=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'RTAR%'or p.receiptId like 'RTRC%' ) and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
				if(bean.getReceiptId().contains("RTAR")){
					
					vo.setTotAmt(bean.getTotalAmount());
					totAmt=totAmt+bean.getTotalAmount();
				}
				if(bean.getReceiptId().contains("RTRC")){
					
					vo.setTotAmt(bean.getTotalAmount());
					totAmt1=totAmt+bean.getTotalAmount();
				}
				vo.setRtd("RT-Collections");
				Double abctot=totAmt+totAmt1;
				vo.setGrosstotAmt(abctot);
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public ScrollPHVO getScrollReportPh(Date fromDate,Date toDate,String userName){
		
		ArrayList<PaymentDetailsTbl> 	list		=	new ArrayList();
		ArrayList<ScrollPHVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		ScrollPHVO vo		=	 new ScrollPHVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PaymentDetailsTbl p where (p.receiptId like 'PHCS%' ) and p.totalAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PaymentDetailsTbl>) session.createQuery(queryBuf.toString()).list();
			for(PaymentDetailsTbl bean : list){
					vo.setPh("PHARMACY-Collections");
					if(bean.getReceiptId().contains("PHCS")){
						
						vo.setTotAmt(bean.getTotalAmount());
						totAmt=totAmt+bean.getTotalAmount();
					}
					vo.setGrosstotAmt(totAmt);
				ArrayList<MultiModePaymentDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery("from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModePaymentDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public OpRefundScrollVO getScrollReportRefundOpd(Date fromDate,Date toDate,String userName){
		
		ArrayList<RefundHeaderTbl> 	list		=	new ArrayList();
		ArrayList<OpRefundScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		OpRefundScrollVO vo	=	 new OpRefundScrollVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from RefundHeaderTbl p where (p.refundId like 'OPTR%' ) and p.totalRefundAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<RefundHeaderTbl>) session.createQuery(queryBuf.toString()).list();
			for(RefundHeaderTbl bean : list){
					vo.setOpd("OPRefund-Collections");
					if(bean.getRefundId().contains("OPTR")){
					
					if(bean.getTotalRefundAmount()!=null && bean.getTotalRefundAmount()>0){
						totAmt=totAmt+bean.getTotalRefundAmount();
						
					}
					}
					
				vo.setGrosstotAmt(totAmt);	
				vo.setUserName(userName);
				ArrayList<MultiModeRefundDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<MultiModeRefundDetailsTbl>)session.createQuery("from MultiModeRefundDetailsTbl m where m.refundHeaderTbl.refundId='"+bean.getRefundId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(MultiModeRefundDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			//session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public IpRefundScrollVO getScrollReportRefundIpd(Date fromDate,Date toDate,String userName){
		
		ArrayList<CreditNoteTbl> 	list		=	new ArrayList();
		ArrayList<IpRefundScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		IpRefundScrollVO vo	=	 new IpRefundScrollVO();
		Double totAmt		=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from CreditNoteTbl p where (p.creditNoteId like 'CRNT%' ) and p.creditNoteAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<CreditNoteTbl>) session.createQuery(queryBuf.toString()).list();
			for(CreditNoteTbl bean : list){
					vo.setIpd("IPRefund-Collections");
					if(bean.getCreditNoteId().contains("CRNT")){
					
					if(bean.getCreditNoteAmount()!=null && bean.getCreditNoteAmount()>0){
						totAmt=totAmt+bean.getCreditNoteAmount();
						
					}
					}
					
					vo.setGrosstotAmt(totAmt);
					vo.setGrandCash(totAmt);
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setUserName(userName);
					finalList.add(vo);
			};
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public RtRefundScrollVO getScrollReportRefundRt(Date fromDate,Date toDate,String userName){
		
		ArrayList<CreditNoteTbl> 	list		=	new ArrayList();
		ArrayList<RtRefundScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		RtRefundScrollVO vo	=	 new RtRefundScrollVO();
		Double totAmt		=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from CreditNoteTbl p where (p.creditNoteId like 'RTNT%' ) and p.creditNoteAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<CreditNoteTbl>) session.createQuery(queryBuf.toString()).list();
			for(CreditNoteTbl bean : list){
					vo.setRtd("RTRefund-Collections");
					if(bean.getCreditNoteId().contains("RTNT")){
					
					if(bean.getCreditNoteAmount()!=null && bean.getCreditNoteAmount()>0){
						totAmt=totAmt+bean.getCreditNoteAmount();
						
					}
					}
					
					vo.setGrosstotAmt(totAmt);
					vo.setGrandCash(totAmt);
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setUserName(userName);
					finalList.add(vo);
			};
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public PhRefundScrollVO getScrollReportRefundPh(Date fromDate,Date toDate,String userName){
		
		ArrayList<PharmacyRefundHeaderTbl> 	list		=	new ArrayList();
		ArrayList<PhRefundScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		PhRefundScrollVO vo	=	 new PhRefundScrollVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//self payment
			StringBuffer queryBuf  		= 	new StringBuffer("from PharmacyRefundHeaderTbl p where (p.pharmacyRefundId like 'PHRT%' ) and p.totalRefundAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<PharmacyRefundHeaderTbl>) session.createQuery(queryBuf.toString()).list();
			for(PharmacyRefundHeaderTbl bean : list){
					vo.setPh("PharmacyRefund-Collections");
					if(bean.getPharmacyRefundId().contains("PHRT")){
					
					if(bean.getTotalRefundAmount()!=null && bean.getTotalRefundAmount()>0){
						totAmt=totAmt+bean.getTotalRefundAmount();
						
					}
					}
					
				vo.setGrosstotAmt(totAmt);	
				vo.setUserName(userName);
				ArrayList<PharmacyMultiModeRefundDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<PharmacyMultiModeRefundDetailsTbl>)session.createQuery("from PharmacyMultiModeRefundDetailsTbl m where m.pharmacyRefundHeaderTbl.pharmacyRefundId='"+bean.getPharmacyRefundId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(PharmacyMultiModeRefundDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = credit+pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = debit+pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = cheque+pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = neft+pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = dpst+pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	
	public ScrollDSVO getScrollReportDpst(Date fromDate,Date toDate,String userName){
		
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		ScrollDSVO vo		=	 new ScrollDSVO();
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
				session.beginTransaction();
				vo.setUserName(userName);
				ArrayList<SplDepModeTbl> paymentMode	= 		new ArrayList();
				StringBuffer queryBuf  		= 	new StringBuffer("from SplDepModeTbl p where  p.amount>0  and p.splDepHeaderTbl.generatedBy='"+userName+"'");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				paymentMode			=	(ArrayList<SplDepModeTbl>)session.createQuery(queryBuf.toString()).list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(SplDepModeTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	public DsRefundScrollVO getScrollReportRefundDs(Date fromDate,Date toDate,String userName){
		
		ArrayList<DepositRefundTbl> 	list		=	new ArrayList();
		ArrayList<DsRefundScrollVO> 	finalList	=	 new ArrayList();
		SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
		DsRefundScrollVO vo	=	 new DsRefundScrollVO();
		Double totAmt		=	0.00;
		Double cash			=	0.00;
		Double credit		=	0.00;
		Double debit		=	0.00;
		Double cheque		=	0.00;
		Double neft			=	0.00;
		Double dpst			=	0.00;
		Double grandCard	=	0.00;
		Double grandChque	=	0.00;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			
			StringBuffer queryBuf  		= 	new StringBuffer("from DepositRefundTbl p where (p.refundId like 'DPTR%' ) and p.totalRefundAmount>0 and p.generatedBy='"+userName+"'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			list	 =	(ArrayList<DepositRefundTbl>) session.createQuery(queryBuf.toString()).list();
			for(DepositRefundTbl bean : list){
					vo.setDspt("DepositRefund-Collections");
					if(bean.getRefundId().contains("DPTR")){
					
					if(bean.getTotalRefundAmount()!=null && bean.getTotalRefundAmount()>0){
						totAmt=totAmt+bean.getTotalRefundAmount();
					}
					}
				vo.setGrosstotAmt(totAmt);	
				vo.setUserName(userName);
				ArrayList<DepositRefundDetailsTbl> paymentMode	= 		new ArrayList();
				paymentMode			=	(ArrayList<DepositRefundDetailsTbl>)session.createQuery("from DepositRefundDetailsTbl m where m.pharmacyRefundHeaderTbl.pharmacyRefundId='"+bean.getRefundId()+"'").list();
				if(paymentMode!=null && paymentMode.size()>0){
				for(DepositRefundDetailsTbl pay : paymentMode){
					if(pay!=null && !pay.equals("")){
					if(pay.getMasterPaymentModeTbl()!=null){
						
						switch(pay.getMasterPaymentModeTbl().getPaymentModeId()){
							case 1001://cash
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cash = cash+pay.getAmount();
								}
								break;
							case 1002:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									credit = pay.getAmount();
								}
								break;
							case 1003:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									debit = pay.getAmount(); 
								}
								break;
							case 1004:
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									cheque = pay.getAmount(); 
								}
								break;
							case 1005://neft
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									neft = pay.getAmount(); 
								}
								break;
							case 1007://deposit
								if(pay.getAmount()!=null && pay.getAmount()>0 ){
									dpst = pay.getAmount(); 
									vo.setGrossDpst(dpst);
								}
								break;	
						}
					}
				}
					grandCard=credit+debit;
					grandChque=cheque+neft;
					vo.setGrandCard(grandCard);
					vo.setGrandChque(grandChque);
					vo.setGrandCash(cash);
					
				}
			}
				finalList.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return vo;
	}
	
	public ArrayList getAllDoctorAndSpecialityWiseDetailedRevForOPD(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(op_consultant_bill_wise_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				 
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getAllDoctorAndSpecialityWiseDetailedRevForIPD(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(ip_consultant_bill_wise_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				 
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	public ArrayList getItemWiseReport(Date fromDate,Date toDate,String materialId,String materialGroupSpId,String deptId){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select eps.patientDetailsTbl.patientId," +
														"concat(eps.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(eps.patientDetailsTbl.firstName,concat(' ',eps.patientDetailsTbl.lastName))))," +
															"eps.episodeDetailsTbl.episodeId," +
															"(select concat(ep.empDetailsTblOnBehalfOrderBy.masterTitleTbl.titleDesc,concat(' ',concat(ep.empDetailsTblOnBehalfOrderBy.firstName,concat(' ',ep.empDetailsTblOnBehalfOrderBy.lastName)))) from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=eps.serviceRenderedId),"+
															"eps.episodeDetailsTbl.refDoctor,"+
															"eps.masterMaterialGroupSpTbl.materialGroupSpDesc,"+
															"eps.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc,"+
															"eps.msMatServiceHeaderSpTbl.materialDesc," +
															"eps.servicePrice,eps.paymentFlag,eps.episodeDetailsTbl.episodeType," +
															"eps.episodeDetailsTbl.remarks,"+
															"eps.generatedBy,eps.generatedTime,eps.patientDetailsTbl.dob from EpisodeServiceRenderedTbl eps where eps.deleteFlag=1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append("  and eps.generatedDate >= '"+sdf.format(fromDate)+"' and eps.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(materialId!=null && !materialId.equals("")){
				queryBuf.append(" and eps.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' ");
			}
			if(materialGroupSpId!=null && !materialGroupSpId.equals("")){
				queryBuf.append(" and eps.masterMaterialGroupSpTbl.materialGroupSpId='"+materialGroupSpId+"' ");
			}
			if(deptId!=null && !deptId.equals("")){
				queryBuf.append(" and eps.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId='"+deptId+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList getAllDoctorAndSpecialityWiseRevForOPD(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(op_consultant_wise_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				 
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	public ArrayList getAllDoctorAndSpecialityWiseRevForIPD(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(ip_consultant_wise_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	public ArrayList getDoctorAndSpecialityWiseTotalRevenue(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(ip_op_revenue_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	//Ipd Bill due Report
	public ArrayList searchIPBillDueReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(ip_bill_due_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	
	//newly added by sagar for previlage card
	public ArrayList getPreviliegeCardReport(Date fromDate,Date toDate){
		
		ArrayList list	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.patientDetailsTbl.patientId,concat(p.patientDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName)))),"+
															"p.patientDetailsTbl.masterGenderTbl.genderDesc,p.cardExpiredOn,p.generatedDate,p.renewalCharge,p.validUpto,p.generatedBy from PatientPrivilegeCardRenewalTbl p");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append("  where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList<IpdPackageHdrPatientTbl> getIpdPackageHdrList(String episodeId) {
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<IpdPackageHdrPatientTbl>	list = null;
		try {
			session.beginTransaction();
			list =	(ArrayList<IpdPackageHdrPatientTbl>)session.createQuery("from IpdPackageHdrPatientTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelPackageFlag=0 ").list();
			session.getTransaction().commit();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public ArrayList getPackageAnalysisReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_pack_analysis_rpt('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getPatientCashDueReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_cash_due_rpt('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	
	
	//hari
	
	public ArrayList emergencypatient(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(emergency_final_rpt('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList searchOpPharmacyBillDueReport(Date fromDate,Date toDate){
		
		ArrayList 					 listAuth	=	new ArrayList();
		ArrayList<OpBillDueVO>		 finalList	=	new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			//for authorized
			StringBuffer queryBufAuth  		= 	new StringBuffer(" select ep.patientDetailsTbl.patientId," +
					"ep.episodeDetailsTbl.episodeId," +
					"ep.patientDetailsTbl.firstName,"+
					"ep.patientDetailsTbl.lastName,"+
					"ep.authorizeHeaderTbl.patientPaymentHeaderTbl.billNo," +
					"ep.episodeDetailsTbl.generatedTime," +
					"ep.prescribedBy,"+
					"ep.discountAmount,"+
					"ep.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"ep.totalAmount,"+ 
					"ep.episodeDetailsTbl.empDetailsTbl.firstName from PharStockIssueHeaderTbl ep where ep.authorizeHeaderTbl.authorizeHeaderId is not null ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBufAuth.append(" and ep.generatedDate >= '"+sdf.format(fromDate)+"' and ep.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBufAuth.append(" group by ep.patientDetailsTbl.patientId,ep.episodeDetailsTbl.episodeId,ep.patientDetailsTbl.firstName,ep.patientDetailsTbl.lastName,ep.episodeDetailsTbl.generatedTime,ep.prescribedBy,ep.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,ep.episodeDetailsTbl.empDetailsTbl.firstName,ep.authorizeHeaderTbl.patientPaymentHeaderTbl.billNo,ep.discountAmount,ep.totalAmount ");
			Query qryAuth = session.createQuery(queryBufAuth.toString());
			listAuth = (ArrayList) qryAuth.list();
			if(listAuth!=null && listAuth.size()>0){
				Iterator iAuth	=	listAuth.iterator();
				String status = "";
				String payerName = "";
				Double amtReceived = 0.00;
				while(iAuth.hasNext()){
					Object[] obj	=	(Object[])iAuth.next();
					payerName = "";
					if(obj[3]!=null){
						status = (String)session.createQuery("select billstatus from PatientPaymentHeaderTbl where billNo='"+obj[4].toString()+"' ").uniqueResult();
						if(status!=null && !status.equals("") && status.equalsIgnoreCase("closed")){
							
						}else{
							OpBillDueVO		vo1	= new OpBillDueVO();
							if(obj[0]!=null){
								vo1.setPatientId(obj[0].toString());
							}
							if(obj[1]!=null){
								vo1.setEpisodeId(obj[1].toString());
							}
							if(obj[2]!=null && obj[3]!=null){
								vo1.setPatientName(obj[2].toString()+" "+obj[3].toString());
							}
							vo1.setOpBillNo(obj[4].toString());
							if(obj[5]!=null){
								vo1.setDate((Date)obj[5]);
							}
							if(obj[6]!=null){
								vo1.setDoctorName(obj[6].toString());
							}else{
								if(obj[10]!=null){
									vo1.setDoctorName(obj[10].toString());
								}
							}
							if(obj[8]!=null){
								vo1.setSplty(obj[8].toString());
							}
							if(obj[9]!=null){
								vo1.setFinalBillAmt((Double)obj[9]);
							}else{
								vo1.setFinalBillAmt(0.00);
							}
							payerName = (String)session.createQuery("select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep where ep.episodeDetailsTbl.episodeId='"+obj[1].toString()+"' and ep.activePayer=1").uniqueResult();
							if(payerName!=null){
								vo1.setPayerName(payerName);
							}
							if( obj[7]!=null){
								vo1.setDiscountAmt(Double.parseDouble(obj[7].toString()));
							}else{
								vo1.setDiscountAmt(0.00);
							}
							amtReceived = (Double)session.createQuery("select SUM(amountReceived) from PatientPaymentHeaderTbl where billNo='"+obj[4].toString()+"' and episodeDetailsTbl.episodeId='"+obj[1].toString()+"' ").uniqueResult();
							if(amtReceived!=null){
								vo1.setAmtReceived(amtReceived);
							}else{
								vo1.setAmtReceived(0.00);
							}
							Object objects[] = (Object[])session.createQuery("select authorizeBy,authorizeTime from AuthorizeHeaderTbl where patientPaymentHeaderTbl.billNo='"+obj[4].toString()+"' and episodeDetailsTbl.episodeId='"+obj[1].toString()+"' ").uniqueResult();
							if(objects!=null && objects[0]!=null){
								vo1.setUserName(objects[0].toString());
							}
							if(objects!=null && objects[1]!=null){
								vo1.setAuthorizeTime((Date)objects[1]);
							}
							vo1.setDueAmt(vo1.getFinalBillAmt()-(vo1.getDiscountAmt()+vo1.getAmtReceived()));
							finalList.add(vo1);
						}
					}
				}
			}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	public ArrayList searchSpecialDepositsReport(Date fromDate,Date toDate){ //added by saipriya for special deposit report
		log.info("-----: DAO searchSpecialDepositsReport Method :-----");
		ArrayList list	=	new ArrayList<>();
		ArrayList list1	=	new ArrayList<>();
		SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		ArrayList<SpecialDepositVO> finalList	=	 new ArrayList<SpecialDepositVO>();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.splDepHeaderTbl.patientDetailsTbl.patientId,p.splDepHeaderTbl.patientDetailsTbl.firstName,p.splDepHeaderTbl.patientDetailsTbl.middleName,p.splDepHeaderTbl.patientDetailsTbl.lastName,"
					+ "p.splDepHeaderTbl.transactonType,p.splDepHeaderTbl.splDepHeaderId,p.amount,"
					+ "p.masterPaymentModeTbl.paymentModeDesc,p.generatedBy,p.generatedTime from SplDepModeTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"' ");
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select max(p.splDepHeaderTbl.patientDetailsTbl.patientId),max(p.splDepHeaderTbl.patientDetailsTbl.firstName),max(p.splDepHeaderTbl.patientDetailsTbl.middleName),max(p.splDepHeaderTbl.patientDetailsTbl.lastName),"
					+ "max(p.splDepHeaderTbl.transactonType),max(p.splDepHeaderTbl.splDepHeaderId),dr.refundId, max(drd.amount), "
					+ "max(drd.masterPaymentModeTbl.paymentModeDesc),max(dr.generatedBy),max(dr.generatedTime) from SplDepModeTbl p,DepositRefundTbl dr, DepositRefundDetailsTbl drd "
					+ " where p.splDepHeaderTbl.splDepHeaderId = dr.splDepHeaderTbl.splDepHeaderId and dr.refundId = drd.depositRefundTbl.refundId ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"' group by dr.refundId ");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			Iterator it	=	list.iterator();
			while(it.hasNext()){
				Object obj[]	=	(Object[])it.next();
				if(obj!=null){
					SpecialDepositVO vo	=	 new SpecialDepositVO();
					if(obj.length>0 && obj[0]!=null){ //patient id
						vo.setPatientId(obj[0].toString());
					}else{
						vo.setPatientId("");
					}
					String name="";
					if(obj.length>1 && obj[1]!=null){ //first name
						name = obj[1].toString();
					}else{
						vo.setPatName("");
					}
					if(obj.length>2 && obj[2]!=null){ //middle name
						name = name + " " + obj[2].toString();
						vo.setPatName(name);
					}else{
						vo.setPatName("");
					}
					if(obj.length>3 && obj[3]!=null){ //last name
						name = name + " " + obj[3].toString();
						vo.setPatName(name);
					}else{
						vo.setPatName("");
					}
					if(obj.length>4 && obj[4]!=null){//transaction type
						vo.setTransactionType(obj[4].toString());
					}else{
						vo.setTransactionType("");
					}
					if(obj.length>5 && obj[5]!=null){ //deposit id
						vo.setDepositId(obj[5].toString());
					}else{
						vo.setDepositId("");
					}
					if(obj.length>6 && obj[6]!=null){ //amount
						vo.setAmount(Double.parseDouble(obj[6].toString()));
					}else{
						vo.setAmount(0.00);
					}
					if(obj.length>7 && obj[7]!=null){ // payment mode
						vo.setPaymentMode(obj[7].toString());
					}else{
						vo.setPaymentMode("");
					}
					if(obj.length>8 && obj[8]!=null){
						vo.setGeneratedBy(obj[8].toString());
					}else{
						vo.setGeneratedBy("");
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setGeneratedDate(sdfDate.format(obj[9]).toString());
					}else{
						vo.setGeneratedDate("");
					}
					finalList.add(vo);
				}
				
			}
			
			Query qry1 = session.createQuery(queryBuf1.toString());
			list1 = (ArrayList) qry1.list();
			//newly added
			Iterator it1	=	list1.iterator();
			while(it1.hasNext()){
				Object obj[]	=	(Object[])it1.next();
				if(obj!=null){
					SpecialDepositVO vo	=	 new SpecialDepositVO();
					if(obj.length>0 && obj[0]!=null){ //patient id
						vo.setPatientId(obj[0].toString());
					}else{
						vo.setPatientId("");
					}
					String name="";
					if(obj.length>1 && obj[1]!=null){ //first name
						name = obj[1].toString();
					}else{
						vo.setPatName("");
					}
					if(obj.length>2 && obj[2]!=null){ //middle name
						name = name + " " + obj[2].toString();
						vo.setPatName(name);
					}else{
						vo.setPatName("");
					}
					if(obj.length>3 && obj[3]!=null){ //last name
						name = name + " " + obj[3].toString();
						vo.setPatName(name);
					}else{
						vo.setPatName("");
					}
					if(obj.length>4 && obj[4]!=null){//transaction type
						vo.setTransactionType(obj[4].toString());
					}else{
						vo.setTransactionType("");
					}
					if(obj.length>5 && obj[5]!=null){ //deposit id
						vo.setDepositId(obj[5].toString());
					}else{
						vo.setDepositId("");
					}
					if(obj.length>6 && obj[6]!=null){ //refund id
						vo.setRefundId(obj[6].toString());
					}else{
						vo.setRefundId("");
					}
					if(obj.length>7 && obj[7]!=null){ //refund amount
						vo.setAmount(-Double.parseDouble(obj[7].toString()));
					}else{
						vo.setAmount(0.00);
					}
				
					if(obj.length>8 && obj[8]!=null){ // payment mode
						vo.setPaymentMode(obj[8].toString());
					}else{
						vo.setPaymentMode("");
					}
					if(obj.length>9 && obj[9]!=null){
						vo.setGeneratedBy(obj[9].toString());
					}else{
						vo.setGeneratedBy("");
					}
					if(obj.length>10 && obj[10]!=null){
						vo.setGeneratedDate(sdfDate.format(obj[10]).toString());
					}else{
						vo.setGeneratedDate("");
					}
					finalList.add(vo);
					
				}
				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}

	public ArrayList searchOPPaymentDetailsReport(Date fromDate,Date toDate){
		log.info("-----: DAO searchOPPaymentDetailsReport Method :-----");
		ArrayList finalList	=	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(op_payment_details_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}

		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}

	
}