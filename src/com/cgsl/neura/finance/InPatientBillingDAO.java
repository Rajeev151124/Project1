package com.cgsl.neura.finance; 

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.administration.FinancialDischargeDAO;
import com.cgsl.neura.bean.BedChargesVO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CoPayerBillTbl;
import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MultiModeVO;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.PharmacyDetailsVO;
import com.cgsl.neura.bean.PharmacyVO;
import com.cgsl.neura.bean.PrintVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfCell;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfStamper;
import com.lowagie.text.pdf.PdfWriter;


/**
 * Dec 24, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})
public class InPatientBillingDAO {
	org.apache.log4j.Logger	log					=	Logger.getLogger(InPatientBillingDAO.class);
	Utility util								= 	Utility.getInstance();
	UtilityDAO	uDao							=	UtilityDAO.getInstance();
	FinancialDischargeDAO fdao                  =   new FinancialDischargeDAO();
	
	/*Start Of Methods*/
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList fetchPayers(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> ipPAckServiceList) {
		
		ArrayList payerlist						=	new ArrayList();
		ArrayList epdList						=	new ArrayList();
		ArrayList epsQueryList					=	new ArrayList();
		ArrayList disQueryList					=	new ArrayList();
		ArrayList payQueryList					=	new ArrayList();
		ArrayList authList						=	new ArrayList();
		Session session 					    = 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat sdfAD	=	new SimpleDateFormat("dd/MM/yyyy");
		try {	
			session.beginTransaction();
			PatientMainMenuVO pbill 			= 	new PatientMainMenuVO();
			pbill.setIsOnlyBillDetails(bean.getIsOnlyBillDetails());
			double count2						=	0;
			double count						=	0;
			double count1						=	0;
			double count3						=	0;
			double count8						=	0;
			String count4						=	"";
			String count5						=	"";
			String fdBy							=	"";
			String medicalDischageDate			=	"";
			String deathDateTime	 			=	"";
			String  maritalStatus    			=   "";
			String 	phone		     		    =	"";
			String  fatherName      	 	    =   "";
			String  spouseName     				=	"";
			String  referrelSource    			=   "";
			String  referrelSourceName			=   "";
			String query						=	"from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeId='"+bean.getEpisodeId()+"'";
			epdList								=	(ArrayList)session.createQuery(query).list();
			Iterator it							=	epdList.iterator();
			String episodeID = "";
			while(it.hasNext()){
				EpisodeDetailsTbl epd			=	(EpisodeDetailsTbl)it.next();
				episodeID 						=	epd.getEpisodeId();
				double cgstAmt=0.00;
				double sgstAmt=0.00;
				ArrayList al1					=	(ArrayList)util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId", bean.getPatientId(), "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "authorizeFlag", "1", "", "", "serviceRenderedId");
				if(al1!=null && !al1.equals("")){
					Iterator alIter					=	al1.iterator();
					while(alIter.hasNext()){
						EpisodeServiceRenderedTbl obj				=	(EpisodeServiceRenderedTbl)alIter.next();
						PatientServiceWiseGstTbl pswGstTbl			=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", obj.getServiceRenderedId(), 0);
						if(pswGstTbl!=null && !pswGstTbl.equals("")){
							cgstAmt=cgstAmt+pswGstTbl.getCgstPercentage();
							sgstAmt=sgstAmt+pswGstTbl.getSgstPercentage();
						}
					}
				}
				String authQuery				=	"select sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.authorizeFlag='1'" ;
				authList						=	(ArrayList)session.createQuery(authQuery).list();
				Iterator authIt					=	authList.iterator();
				Double authorizedAmt			=	0.0;	
				while(authIt.hasNext()){
					Double obj				=	(Double)authIt.next();
					if(obj!=null){
						if(obj!=null && cgstAmt>0 && sgstAmt>0){
							authorizedAmt					= 	Double.parseDouble(obj.toString())+cgstAmt+sgstAmt;
						}else{
							if(obj!=null && !obj.equals("")){
								authorizedAmt					= 	Double.parseDouble(obj.toString());
							}
						}
					}
				}
				pbill.setAuthAmt(authorizedAmt);
				
				String disQuery					=	"select sum(d.totalDiscountAmount) from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and d.episodeDetailsTbl.episodeId='"+episodeID+"'";
				disQueryList					=	(ArrayList)session.createQuery(disQuery).list();
				Iterator dit					=	disQueryList.iterator();
				if(dit.hasNext()){
					Double obj				=	(Double)dit.next();
					if(obj!=null){
						if(obj!=null){
							count2				=	obj;
						}
					}
				}
				
				if(ipPAckServiceList!=null && ipPAckServiceList.size()>0){
					double billAmt=0.00;
					for(EpisodeServiceRenderedTbl ep:ipPAckServiceList){
						billAmt=billAmt+(ep.getConfirmedQty()*ep.getServicePrice());
					}
					count8=billAmt;
				}else{
					double cgstAmt1=0.00;
					double sgstAmt1=0.00;
					ArrayList al11					=	(ArrayList)util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "patientDetailsTbl.patientId", bean.getPatientId(), "episodeDetailsTbl.episodeId", episodeID, "deleteFlag", "1", "", "", "serviceRenderedId");
					if(al11!=null && !al11.equals("")){
						Iterator alIter					=	al11.iterator();
						while(alIter.hasNext()){
							EpisodeServiceRenderedTbl obj				=	(EpisodeServiceRenderedTbl)alIter.next();
							PatientServiceWiseGstTbl pswGstTbl			=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", obj.getServiceRenderedId(), 0);
							if(pswGstTbl!=null && !pswGstTbl.equals("")){
								cgstAmt1=cgstAmt1+pswGstTbl.getCgstPercentage();
								sgstAmt1=sgstAmt1+pswGstTbl.getSgstPercentage();
							}
						}
					}
					
					String epsQuery					=	"select sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.deleteFlag=1";
					epsQueryList					=	(ArrayList)session.createQuery(epsQuery).list();
					Iterator eit					=	epsQueryList.iterator();
					if(eit.hasNext()){	
						Double obj				=	(Double)eit.next();
						if(obj!=null){
							if(obj!=null && !obj.equals("") && Double.parseDouble(obj.toString())!=count2 && cgstAmt1>0 && sgstAmt1>0){
								count8					= 	Double.parseDouble(obj.toString())+cgstAmt1+sgstAmt1;
							}else{
								if(obj!=null && !obj.equals("")){
									count8					= 	Double.parseDouble(obj.toString());
								}
							}
							
						}
					}
				}
				
				String payQuery					=	"select sum(p.totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+episodeID+"'";
				payQueryList					=	(ArrayList)session.createQuery(payQuery).list();
				Iterator payIt					=	payQueryList.iterator();
				if(payIt.hasNext()){
					Double obj					=	(Double)payIt.next();
					if(obj!=null){
						count3					=	obj;
					}
				}
				String  pBillQuery1				=	"select p.billNo,p.generatedDate from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+episodeID+"'";
				Query pBillQuery12						=	session.createQuery(pBillQuery1);
				Iterator payIt1					=	pBillQuery12.iterate();
				while (payIt1.hasNext()){
					Object[] bean12		=	(Object[])payIt1.next();
					count4 = String.valueOf(bean12[0]);
				}
				
				SimpleDateFormat sdfP			=	new SimpleDateFormat("HH:mm a");
				String fQuery					=	"select generatedTime,generatedBy from FinancialDischargeTbl f where f.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and f.episodeDetailsTbl.episodeId='"+episodeID+"'";
				Object[] obj					=	(Object[])session.createQuery(fQuery).uniqueResult();
				if(obj!=null){
					count5						=	sdf2.format((Date)obj[0]);
					fdBy						=	obj[1].toString();
				}
				String mQuery					=	"select f.generatedTime,f.deathDate,f.deathTime from MedicalDischargeDetailsTbl f where f.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and f.episodeDetailsTbl.episodeId='"+episodeID+"' and f.cancelFlag=0 ";
				Object[] objMed					    =	(Object[])session.createQuery(mQuery).uniqueResult();
				if(objMed!=null && objMed[0]!=null){
					medicalDischageDate		    =	sdf2.format((Date)objMed[0]);
				}
				if(objMed!=null && objMed[1]!=null){
					deathDateTime		    =	sdfAD.format((Date)objMed[1]);
				}
				if(objMed!=null && objMed[2]!=null){
					deathDateTime		    =	deathDateTime+" "+new SimpleDateFormat("HH:mm").format((Date)objMed[2]);
				}
				Double creditAmount				=	(Double)session.createQuery("select creditNoteAmount from CreditNoteTbl where patientDetailsTbl.patientId='"+bean.getPatientId()+"' and episodeDetailsTbl.episodeId='"+episodeID+"'").uniqueResult();
				if(creditAmount!=null){
					pbill.setLessRefund(creditAmount);
				}
				Object[] bedObj					=	(Object[])session.createQuery("select masterBedTbl.bedName,masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc from BookBedTbl b where b.episodeDetailsTbl.episodeId='"+episodeID+"'").uniqueResult();
				if(bedObj!=null){
					if(bedObj[0]!=null){
						pbill.setBedName(bedObj[0].toString());
					}
					if(bedObj[1]!=null){
						pbill.setRoomName(bedObj[1].toString());
					}
				}
				
				pbill.setPatientId(epd.getPatientDetailsTbl().getPatientId());
				pbill.setEpisodeId(epd.getEpisodeId());
				pbill.setEpisodeType(epd.getEpisodeType());
				if(epd.getPaymentMode()!=null){
					pbill.setPaymentMode(epd.getPaymentMode());
				}
				if(epd.getPatientDetailsTbl()!=null){
					pbill.setPatientName(util.getPatientFullName(epd.getPatientDetailsTbl()));
				}
				
				pbill.setGender(epd.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());	
				
				if(epd.getPatientDetailsTbl().getMaritalStatus()!=null){
					maritalStatus   =		epd.getPatientDetailsTbl().getMaritalStatus();
				}
				if(epd.getPatientDetailsTbl().getMobile()!=null ){
					phone			=		epd.getPatientDetailsTbl().getMobile();
				}
				if(epd.getPatientDetailsTbl().getFatherName()!=null ){
					fatherName		=		epd.getPatientDetailsTbl().getFatherName();
				}
				if(epd.getPatientDetailsTbl().getSpouseName()!=null ){
					spouseName		=		epd.getPatientDetailsTbl().getSpouseName();
				}
				if(epd.getMasterReferralSourceTbl() != null && epd.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
					referrelSource		=		epd.getMasterReferralSourceTbl().getReferralSourceDesc();
				}
				if(epd.getEmpDetailsTblReferralSourceDoctor() != null) {
					referrelSourceName		=		util.getDoctorFullName(epd.getEmpDetailsTblReferralSourceDoctor());
				}
				SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
				
				String deptArr1	= "1282,1278,1010,1011,1012";
				String age1		=	"";
				String age		=	"";
				String depId	=	"";
				if(epd.getMasterDepartmentTbl()!=null){
					depId=epd.getMasterDepartmentTbl().getDeptId().toString();
					pbill.setDepartmentName(epd.getMasterDepartmentTbl().getDepartmentDesc());
				}
				if(epd.getPatientDetailsTbl().getDob()!=null){
					if(deptArr1.contains(depId)){
						age			=	util.convertDatetoAge(sdfDate2.format(epd.getPatientDetailsTbl().getDob()));
					}else{
						String str1 = util.convertDatetoAge(sdfDate2.format(epd.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	
						age			=	age1;
					}
					pbill.setAge(age);
				}
				if(epd.getRefDoctor()!=null){
					if(epd.getMasterReferralSourceTbl()!=null && epd.getMasterReferralSourceTbl().getReferralSourceId()==1004){
						pbill.setRefDoctor(epd.getRefDoctor());
					}else {
					//pbill.setRefDoctor(epd.getRefDoctor());
					}
				}
				if(epd.getRefHospital()!=null){
					pbill.setRefHospital(epd.getRefHospital());
				}
				pbill.setHouseno(epd.getPatientDetailsTbl().getCorrHsno());
				pbill.setStreet(epd.getPatientDetailsTbl().getCorrStreet());
				pbill.setCity(epd.getPatientDetailsTbl().getCorrCity());
				String	consultingDr=	"";
				consultingDr = util.getDoctorFullName(epd.getEmpDetailsTbl());

				pbill.setConsultingDr(consultingDr);	
				pbill.setAdmitDate(sdfAD.format(epd.getGeneratedDate()));	
				
				pbill.setAdmitTime(sdfP.format(epd.getGeneratedTime()));	// for admit time	
				pbill.setBillAmount(count8);
				pbill.setMinAmt(count8);
				String isFD = fdao.getFinancialDischargedPatientId(bean.getPatientId(),bean.getEpisodeId());
				
				if(count2!=0){										
					pbill.setDiscAmount(count2);
				}else{
					pbill.setDiscAmount(0);	
				}
				if(count1!=0){									
					pbill.setDietminAmt(count1);	
				}else{
					pbill.setDietminAmt(0);					
				}
				if(count!=0){
					pbill.setDietbillAmount(count);										
				}else{
					pbill.setDietbillAmount(0);	
				}
				if(count3!=0){
					pbill.setAmtReceived(count3);										
				}else{
					pbill.setAmtReceived(0);	
				}
				if(isFD!=null && isFD!="" && count4!=null){
					pbill.setReceiptNo(count4);										
				}else{
					pbill.setReceiptNo("");	
				}
				if(count5!=null){
					pbill.setDischargeDate(count5);	
					pbill.setDischargeTime(count5);	
				}else{
					pbill.setDischargeDate("");	
					pbill.setDischargeTime("");
				}
				
				if(fdBy!=null){
					pbill.setDischargeBy(fdBy);										
				}else{
					pbill.setDischargeBy("");	
				}
				if(medicalDischageDate!=null){
					pbill.setMedicalDischargeDate(medicalDischageDate);										
				}else{
					pbill.setMedicalDischargeDate("");	
				}
				if(deathDateTime!=null && !deathDateTime.equals("")){
					pbill.setDeathDate(deathDateTime);
				}
				pbill.setMaritalStatus(maritalStatus);
				pbill.setSpouseName(spouseName);
				pbill.setFatherName(fatherName);
				pbill.setReferrelSourceName(referrelSourceName);
				pbill.setReferrelSource(referrelSource);
				pbill.setPhone(phone);
				payerlist.add(pbill);
				
			}																				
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
		return payerlist;			
	}
	
	/**
	 * @param bean
	 * @return list
	 */
	@SuppressWarnings("unused")
	public ArrayList Payers(PatientMainMenuVO bean) {
		
		ArrayList payer							=	new ArrayList();
		ArrayList patPayList					=	new ArrayList();
		ArrayList epList						=	 new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String payergroup					=	"";
			String payerId="";
			boolean flag		=	true;
			epList								=	(ArrayList)session.createQuery("select e.msCustomerSpTbl.customerSpCode,e.msCustomerSpTbl.msCustAcctGrpSpTbl.custAcctGrpSpDesc from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();
			Iterator it=epList.iterator();
			while(it.hasNext()){
				Object[] ep			=	(Object[])it.next();
				PatientMainMenuVO pbill 		= 	new PatientMainMenuVO();											
				payergroup						=	ep[0].toString();//rs12.getString("Customer_Group_Desc");
				pbill.setPayerGroupName(ep[1].toString());
				
				if(!payergroup.equalsIgnoreCase("0110000006") && flag){
					
					payerId						=	ep[0].toString();
					String patPayQuery			="from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and (p.msCustomerSpTblByTpa1PayerPlanId.customerSpCode='"+payerId+"' or "+
												" p.msCustomerSpTblByTpa2PayerPlanId.customerSpCode='"+payerId+"' or p.msCustomerSpTblByTpa3PayerPlanId.customerSpCode='"+payerId+"')";
					patPayList					=	(ArrayList)session.createQuery(patPayQuery).list();
					Iterator payIt				=	patPayList.iterator();
					double tpaCont1				=	0.00;
					double tpaCont2				=	0.00;
					double tpaCont3				=	0.00;
					PatientMainMenuVO tpbillOne = new PatientMainMenuVO();
					PatientMainMenuVO tpbillTwo = new PatientMainMenuVO();
					PatientMainMenuVO tpbillThree = 	new PatientMainMenuVO();
					
					while(payIt.hasNext()){	
						PatientPaymentApportionmentTbl pay	=	(PatientPaymentApportionmentTbl)payIt.next();
						if(pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null){
							PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", pay.getEpisodeServiceRenderedTbl().getServiceRenderedId(), 0);

							if(type1!=null && pay.getPatientContribution()<=0.00 && pay.getTpa1Contribution()!=null && pay.getTpa1Contribution()>0.0 && pay.getEpisodeServiceRenderedTbl()!=null && pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equalsIgnoreCase("116") &&  type1.getCgstPercentage()!=0 && type1.getCgstPercentage()>0){
								if(type1!=null){
									tpaCont1		=tpaCont1+pay.getTpa1Contribution()+type1.getCgstPercentage()+type1.getSgstPercentage();
								}else{
									tpaCont1		=tpaCont1+pay.getTpa1Contribution();
								}
							}else{
								tpaCont1		=tpaCont1+pay.getTpa1Contribution();
							}
							tpbillOne.setPayer1(tpaCont1);
							tpbillOne.setPayerName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());
							tpbillOne.setCustmerId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
							tpbillOne.setPayerGroupName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());		
						}
						if(pay.getMsCustomerSpTblByTpa2PayerPlanId()!=null){
							tpaCont2		=	tpaCont2+pay.getTpa2Contribution();
							tpbillTwo.setPayer1(tpaCont2);
							tpbillTwo.setPayerName(pay.getMsCustomerSpTblByTpa2PayerPlanId().getName1());
							tpbillTwo.setCustmerId(pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode());
							tpbillTwo.setPayerGroupName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());		
																								
						}
						if(pay.getMsCustomerSpTblByTpa3PayerPlanId()!=null){
							tpaCont3		=	tpaCont3+pay.getTpa3Contribution();
							tpbillThree.setPayer1(tpaCont3);
							tpbillThree.setPayerName(pay.getMsCustomerSpTblByTpa3PayerPlanId().getName1());
							tpbillThree.setCustmerId(pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode());
							tpbillThree.setPayerGroupName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());		
																								
						}
					}
					if(patPayList.size()>0){
						flag	=	 false;
						if(tpbillOne.getCustmerId()!=null && !tpbillOne.getCustmerId().equals("")){
							
							payer.add(tpbillOne);
						}
						if(tpbillTwo.getCustmerId()!=null && !tpbillTwo.getCustmerId().equals("")){
							payer.add(tpbillTwo);
						}
						if(tpbillThree.getCustmerId()!=null && !tpbillThree.getCustmerId().equals("")){
							payer.add(tpbillThree);
						}
					}
				}
			}
			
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
		return payer;			
	}
	
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList getPayerPlanIds(PatientMainMenuVO bean){
		
		ArrayList payerplanlist							=	new ArrayList();
		ArrayList list									=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();	
			String query								=	"";
			query										=	"select e.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'";
			list										=	(ArrayList)session.createQuery(query).list();
			Iterator it=list.iterator();
			while(it.hasNext()){
				String ep					=	(String)it.next();
				PatientMainMenuVO ebill					=	new PatientMainMenuVO();
				ebill.setPayerplanid(ep);										
				payerplanlist.add(ebill);	
			}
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
		return payerplanlist;			
	}
	
	/**
	 * @param ptype
	 * @return list
	 */
	public ArrayList getServicesList(PatientMainMenuVO ptype,ArrayList<EpisodeServiceRenderedTbl> ipdPAckServiceList){
		
		String s										=	"";
		ArrayList billlist								=	new ArrayList();
		ArrayList pepList								=	new ArrayList();
		ArrayList epList								=	new ArrayList();
		Session session		 							= 	HibernateUtil.getSessionFactory().openSession();
		try {				
			session.beginTransaction();	
			if(ptype.getPayerGroupName()!=null && !ptype.getPayerGroupName().equals("") && (!ptype.getPayerGroupName().equalsIgnoreCase("Self") || !ptype.getPayerGroupName().equalsIgnoreCase("CASH"))){
				s			="select p.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,p.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpDesc, "+
							"sum(p.patientContribution),sum(p.tpa1Contribution+p.tpa2Contribution+p.tpa3Contribution) "+
							" from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+ptype.getPatientId()+"' and p.episodeServiceRenderedTbl.deleteFlag=1 and p.episodeDetailsTbl.episodeId='"+ptype.getEpisodeId()+"' group by p.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,p.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpDesc";
				pepList=(ArrayList)session.createQuery(s).list();
				Iterator eit							=	pepList.iterator();
				while(eit.hasNext()){
					Object[] obj						=	(Object[])eit.next();
					PatientMainMenuVO ebill				=	new PatientMainMenuVO();	
					ebill.setServiceGroupId(Integer.parseInt(obj[0].toString()));
					ebill.setServiceGroup(obj[1].toString());
					ebill.setPatientContribution(Double.parseDouble(obj[2].toString()));
					ebill.setPayerContribution(Double.parseDouble(obj[3].toString()));
					ebill.setSelfPayerAmount(Double.parseDouble(obj[2].toString())+Double.parseDouble(obj[3].toString()));
					billlist.add(ebill);
				}
				if(pepList!=null && pepList.size()==0){
					if(ipdPAckServiceList!=null && ipdPAckServiceList.size()>0){
						ArrayList<PrintVO> serviceGroupList=util.getTotalIpdPackageGroupWise(ipdPAckServiceList);
						for(PrintVO p:serviceGroupList){
							PatientMainMenuVO ebill1			=	new PatientMainMenuVO();	
							ebill1.setServiceGroupId(Integer.parseInt(p.getServiceGroupId()));
							ebill1.setServiceGroup(p.getServiceGroupName());
							ebill1.setSelfPayerAmount(p.getAmount());
							billlist.add(ebill1);
						}
					}else{
						s		="select p.masterMaterialGroupSpTbl.materialGroupSpId,p.masterMaterialGroupSpTbl.materialGroupSpDesc, "+
								"sum(p.servicePrice*p.confirmedQty) from EpisodeServiceRenderedTbl p where p.deleteFlag=1 and p.serviceAvail=1 and p.patientDetailsTbl.patientId='"+ptype.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+ptype.getEpisodeId()+"' and ((nvl(p.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsCode,0)='Z4' and p.confirmedQty!=0) or (nvl(p.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsCode,0)!='Z4')) group by p.masterMaterialGroupSpTbl.materialGroupSpId,p.masterMaterialGroupSpTbl.materialGroupSpDesc ";
						epList									=	(ArrayList)session.createQuery(s).list();
						Iterator epit							=	epList.iterator();
						while(epit.hasNext()){
							Object[] obj						=	(Object[])epit.next();
							PatientMainMenuVO ebill1			=	new PatientMainMenuVO();	
							ebill1.setServiceGroupId(Integer.parseInt(obj[0].toString()));
							ebill1.setServiceGroup(obj[1].toString());
							ebill1.setSelfPayerAmount(Double.parseDouble(obj[2].toString()));
							billlist.add(ebill1);
						}	
					}
				}
				
			}else{	
				if(ipdPAckServiceList!=null && ipdPAckServiceList.size()>0){
					ArrayList<PrintVO> serviceGroupList=util.getTotalIpdPackageGroupWise(ipdPAckServiceList);
					for(PrintVO p:serviceGroupList){
						PatientMainMenuVO ebill1			=	new PatientMainMenuVO();	
						ebill1.setServiceGroupId(Integer.parseInt(p.getServiceGroupId()));
						ebill1.setServiceGroup(p.getServiceGroupName());
						ebill1.setSelfPayerAmount(p.getAmount());
						billlist.add(ebill1);
					}
				}else{
					s		="select p.masterMaterialGroupSpTbl.materialGroupSpId,p.masterMaterialGroupSpTbl.materialGroupSpDesc, "+
							"sum(p.servicePrice*p.confirmedQty) from EpisodeServiceRenderedTbl p where p.deleteFlag=1 and p.serviceAvail=1 and p.patientDetailsTbl.patientId='"+ptype.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+ptype.getEpisodeId()+"' and ((nvl(p.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsCode,0)='Z4' and p.confirmedQty!=0) or (nvl(p.msMatServiceHeaderSpTbl.masterBillHeadsTbl.billHeadsCode,0)!='Z4')) group by p.masterMaterialGroupSpTbl.materialGroupSpId,p.masterMaterialGroupSpTbl.materialGroupSpDesc ";
					epList									=	(ArrayList)session.createQuery(s).list();
					Iterator epit							=	epList.iterator();
					while(epit.hasNext()){
						Object[] obj						=	(Object[])epit.next();
						PatientMainMenuVO ebill1			=	new PatientMainMenuVO();	
						ebill1.setServiceGroupId(Integer.parseInt(obj[0].toString()));
						ebill1.setServiceGroup(obj[1].toString());
						ebill1.setSelfPayerAmount(Double.parseDouble(obj[2].toString()));
						billlist.add(ebill1);
					}	
				}
				
			}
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
		return billlist;			
	}
	
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList financialdischarge(PatientMainMenuVO bean) {
		
		ArrayList payerstatus							=	new ArrayList();
		ArrayList list									=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try {	
			session.beginTransaction();
			list										=	(ArrayList)session.createQuery("select p.isFinancialDischarge from FinancialDischargeTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();					
			Iterator it									=	list.iterator();
			int fdischarge=0;
			while(it.hasNext()){
				Boolean f 				=	(Boolean)it.next();
				if(f!=null && f){
					fdischarge							=	1;
				}
				PatientMainMenuVO pbean=new PatientMainMenuVO();
				if(fdischarge==0){
					pbean.setStatus(0);
				}else{
					pbean.setStatus(1);
				}
				payerstatus.add(pbean);
			}	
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
		return payerstatus;			
	}
	
	/**
	 * @param bean
	 * @return full pay
	 */
	public int checkfullpayment(PatientMainMenuVO bean){
		
		int fullpay=0;
		ArrayList list									=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction(); 			
			list										=	(ArrayList)session.createQuery("select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").list();
			if(list!=null && list.size()>0){
				fullpay									=	list.size();
			}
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
		return fullpay;
	} 
	
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean getAuthorizeList(PatientMainMenuVO bean) {
		boolean flag	=	false;
		
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String authQuery				=	"select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.authorizeFlag='1'" ;
			ArrayList	list				=	(ArrayList)session.createQuery(authQuery).list();
			if(list.size()>0){
				flag	=  false;
			}else{
				flag	=	true;
			}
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
		return flag;
	}
	/**
	 * @param bean
	 * @return
	 */
	public boolean checkFinancialDischarge(PatientMainMenuVO bean){
		
		boolean flag=false;
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Boolean fDisFlag							=	(Boolean)session.createQuery("select f.isFinancialDischarge from FinancialDischargeTbl f where f.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and f.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").uniqueResult();
			if(fDisFlag!=null ){
				flag									=	true;
			}else{
				flag									=	false;
			}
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
		return flag;
	}
	
	//added method updateBillNo
	/**
	 * @param patientId , episodeId ,billNo
	 * @return status
	 */
	public boolean updateBillNo(String patientId, String episodeId, String billNo){
		
		boolean status = false;
		int count = 0;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "update PaymentDetailsTbl pp set pp.patientPaymentHeaderTbl.billNo='"+billNo+"' where pp.patientDetailsTbl.patientId='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"'";
			count = session.createQuery(query).executeUpdate();
			if(count>0){
				status = true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			status=false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return status;
	}
	//method for getBreakUpList
	/**
	 * @param patientId episodeId
	 * @return ArrayList
	 * @author Uday Shankar
	 */
	public ArrayList getBreakUpList(String patientId , String episodeId){
		
		ArrayList bList = new ArrayList();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			//fun_discharge_bill_one
			 String query	=	"select * from table(fun_discharge_bill_one('"+patientId+"','"+episodeId+"')) as tab(v_service_group_description,v_sub_head_description,v_gross_amt)";
			bList	=	(ArrayList)session.createSQLQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bList;
	}
	
	public ArrayList getBreakUpListDetail(String patientId , String episodeId){
		
		ArrayList bList = new ArrayList();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			//fun_discharge_bill
			String query = "select * from table(fun_discharge_bill('"+patientId+"','"+episodeId+"')) as tab(material_service_sp_id,service_alias,patient_id,episode_id,service_group_description,sub_head_description,gross_amt,service_rendered_id,discount_amount,capture_from)";
			bList	=	(ArrayList)session.createSQLQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bList;
	}
	/**
	 * @param episodeId
	 * @return
	 */
	public String getInvoiceNumberForEpisode(String episodeId){
		
		String invNo="";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list=session.createQuery("select e.invoiceSpNo from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.serviceAvail=1 and e.deleteFlag=1 and e.invoiceSpNo is not null order by e.serviceRenderedId").setMaxResults(1).list();
			Iterator it=list.iterator();
			while(it.hasNext()){
				String invoiceSpNo=(String)it.next();
				if(invoiceSpNo!=null && !invoiceSpNo.equals("")){
					invNo=invoiceSpNo.substring(5);
				}
			}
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
		return invNo;
	}
	
	/**
	 * @param bean
	 * @param user
	 * @return id
	 */
	public String insertbill(PatientMainMenuVO bean,UserProfilesTbl user,ArrayList list){
		
		String id									=	"";
		
		try{
			PatientPaymentHeaderTbl payHead				=	new PatientPaymentHeaderTbl();
			PatientDetailsTbl pat						=	new PatientDetailsTbl();
			EpisodeDetailsTbl epd						=	new EpisodeDetailsTbl();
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
			pat.setPatientId(bean.getPatientId());
			epd.setEpisodeId(bean.getEpisodeId());
			payHead.setPatientDetailsTbl(pat);
			payHead.setEpisodeDetailsTbl(epd);
			payHead.setTotalBillAmount(bean.getTotalBillAmount());
			payHead.setAmountReceived(bean.getAmtReceived());
			payHead.setTotalPayerAmount(bean.getTotalPayerAmount());
			payHead.setTotalPatientAmount(bean.getTotalPatientAmount());
			payHead.setGeneratedDate(new Date());
			payHead.setGenerateTime(new Date());
			payHead.setGeneratedBy(genBy);
			int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
			if(list.size()>0){	
				id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(1041,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				String paid								=	util.getCurrentRunningNumberAndUpdateWithYear(2460,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!=null && id!=null){
					payHead.setBillNo(id);
					bean.setBillno(id);	
					if(paid!=null && paid!=null){
						payHead.setPbillNo(paid);
					}
					util.save(payHead); 
					if(!paid.equals("")){
						updateInvoiceNo(bean.getPatientId(), bean.getEpisodeId(),paid);
					}
				}
			}else{	
				id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(1042,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				if(id!=null && id!=""){
					payHead.setBillNo(id);
					bean.setBillno(id);	
					util.save(payHead); 
					if(!id.equals("")){
						updateInvoiceNo(bean.getPatientId(), bean.getEpisodeId(),id);
					}
				}		
			}
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
	}
	
	/**
	 * @param bean
	 */
	public void updateClearanceNumber(PatientMainMenuVO bean){
		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession(); 
		try{	
			session.beginTransaction(); 
			session.createQuery("update EpisodeServiceRenderedTbl set clearanceSpNo='"+bean.getClearanceNo()+"' where episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'").executeUpdate();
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
	}
	
	//IP Cash Summary Bill
	public void generatePrint(PatientMainMenuVO pbean,String receiptID,ArrayList serviceList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String receiptId		=	"";
		String encType			=	"";
		double billAmount		=	0.00;
		double dietAmount		=	0.00;
		double totalBillAmount	=	0.00;
		double balance			=	0.00;
		double refund			=	0.00;
		String patientId        =   "";
		String episodeId		=	"";
		int deptId2					= 0;
		String   empId=    "";
		 byte[] barcode1;
         String barCodeConvert =null;

		try{
			HttpSession session 	=	request.getSession(false);
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());
			ArrayList finalList						=	new ArrayList();
			
			if(pbean.getEpisodeId()!=null && !pbean.getEpisodeId().equals("")){ 
				episodeId = pbean.getEpisodeId();
			}
			if(pbean.getPatientId()!=null && !pbean.getPatientId().equals("")){ 
				patientId = pbean.getPatientId();
			}
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=pbean.getDischargeBy();
			}
			session.setAttribute("printPatientId", "IpBill"+pbean.getPatientId());
			if(pbean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(pbean.getDischargeDate()!=null){
				receiptId		=		util.getInvoiceNo(pbean.getEpisodeId(), "patient");
			}
			billAmount=pbean.getBillAmount();
			dietAmount=pbean.getDietbillAmount();
			totalBillAmount=(billAmount*1)+(dietAmount*1);
			if(pbean.getTotalBillAmount()!=0){
				totalBillAmount=pbean.getTotalBillAmount();
			}
			if(pbean.getLessRefund()!=0){
				refund=pbean.getLessRefund();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"CHL.pdf";

			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();

			document.add(new Paragraph("\n"));
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(100);
	        EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
		    if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
				//Added by spandana for print recorded by name in lab print
				if(episodeDetailsTbl.getEmpDetailsTbl() != null && episodeDetailsTbl.getEmpDetailsTbl().getMasterTitleTbl() != null && 
						episodeDetailsTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc() != null
						&& !episodeDetailsTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc().equals("")) {
					empId = empId + " " + episodeDetailsTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(episodeDetailsTbl.getEmpDetailsTbl() != null && episodeDetailsTbl.getEmpDetailsTbl().getFirstName() != null
						&& !episodeDetailsTbl.getEmpDetailsTbl().getFirstName().equals("")) {
					empId = empId + " " + episodeDetailsTbl.getEmpDetailsTbl().getFirstName();
				}
				if(episodeDetailsTbl.getEmpDetailsTbl() != null && episodeDetailsTbl.getEmpDetailsTbl().getLastName() != null
						&& !episodeDetailsTbl.getEmpDetailsTbl().getLastName().equals("")) {
					empId = empId + " " + episodeDetailsTbl.getEmpDetailsTbl().getLastName();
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
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
               //barcode end here
			
			
	        Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			
			Image qrimgH2;
			int dept=1525;
		    if(deptId2 == dept ) {    
		    	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.setPaddingLeft(10);
	    	n11HHImg2.setPaddingTop(11);
	    	n11HHImg2.addElement(qrimgH2);
	    	tableH.addCell(n11HHImg2);
			
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			//tableH.addCell(n11HHImg2);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			//tableH.addCell(n11HHImg2);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		    
			Paragraph pForm	;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+pbean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			String dischargeDate[] = null;//Added by spandana for bill date issue in lab print
			String disDate = "";
			if(pbean.getDischargeDate() != null && !pbean.getDischargeDate().equals("")) {
				dischargeDate = pbean.getDischargeDate().split(" ");
				disDate = dischargeDate[0];
			}
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("Episode Id",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+pbean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+disDate+" "+pbean.getDischargeTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+pbean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+pbean.getAge()+"/"+pbean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			
			String lable = "";
			String lableValue = "";
			if(pbean.getDeathDate()!=null && !pbean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = pbean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = pbean.getMedicalDischargeDate();
			}
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+pbean.getAdmitDate()+" "+pbean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+pbean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(pbean.getRoomName()+"/"+pbean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+pbean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( ""+pbean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(pbean.getReferrelSource()!=null && !pbean.getReferrelSource().equals("")){
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+pbean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(pbean.getRefDoctor()!=null && !pbean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+pbean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p7.disableBorderSide(Rectangle.BOX);
				p8.disableBorderSide(Rectangle.BOX);
				table.addCell(p7);
				table.addCell(p8);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.15f,0.3f,0.3f};
			int i	=	1;
			if(serviceList!=null && serviceList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  d1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d2  =new PdfPCell(new Paragraph("Particulars ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d2.disableBorderSide(Rectangle.LEFT);
				d2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.disableBorderSide(Rectangle.LEFT);
				table1.addCell(d1);
				table1.addCell(d2);
				table1.addCell(d3);
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForIPPrint(serviceList);
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					PatientMainMenuVO type				=	ht.get(groupId);
					/*if(type.getSelfPayerAmount()>0){*/
						PdfPCell  de1  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de2  =new PdfPCell(new Paragraph(type.getServiceGroup().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de3  =new PdfPCell(new Paragraph(""+df.format(type.getSelfPayerAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						de3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						de3.disableBorderSide(Rectangle.BOX);
						de2.disableBorderSide(Rectangle.BOX);
						de1.disableBorderSide(Rectangle.BOX);
						table1.addCell(de1);
						table1.addCell(de2);
						table1.addCell(de3);
						amount	=	amount	+ type.getSelfPayerAmount();
						i++;
					/*}*/
				}
				document.add(table1);
				document.add(new Paragraph("__________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(Math.round(amount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				//GST start here
				finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId, "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
				Iterator serIt	=	finalList.iterator();
				double cgst=0.00;
				double sgst=0.00;
				while (serIt.hasNext()) {
					EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
					PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

					if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
							&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
									type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
						!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
						&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
						!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
						cgst=cgst+type1.getCgstPercentage();
						sgst=sgst+type1.getSgstPercentage();
					}
				}
				
				if(cgst!=0.00 && cgst>0.00 && sgst!=0.00 && sgst>0.00){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("ON BED CHARGES ABOVE RS 5000/-",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("CGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  atC  =new PdfPCell(new Paragraph(""+df.format(cgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					atC.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					atC.disableBorderSide(Rectangle.BOX);
					table2.addCell(atC);
					
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("OTHER THAN ICU BED (HSN CODE: 94029010)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("SGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  atS  =new PdfPCell(new Paragraph(""+df.format(sgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					atS.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					atS.disableBorderSide(Rectangle.BOX);
					table2.addCell(atS);
				}
				
				
				if(pbean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(Math.round(pbean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((Math.round(totalBillAmount-pbean.getDiscAmount()))),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(Math.round(pbean.getAmtReceived())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(refund>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(Math.round(refund)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				
				balance	=	(totalBillAmount+refund)	-(pbean.getAmtReceived()+pbean.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(Math.round(balance)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			float[] widthsCo={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsCo);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",pbean.getEpisodeId(),"activeFlag","1");
			
			if(coPayBean != null){
				if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					copayAmt.disableBorderSide(Rectangle.BOX);
					copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(copayAmt);
					
				}
				if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					mouAmt.disableBorderSide(Rectangle.BOX);
					mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(mouAmt);
				}
				if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diffAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(diffAmt);
				}
				if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					splAmt.disableBorderSide(Rectangle.BOX);
					splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(splAmt);
				}				
				if(coPayBean.getOrganizationDueAmt()!= null ) {		
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("PAYER DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getOrganizationDueAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					orgAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(orgAmt);
				}
			}
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.35f,0.45f,0.40f,0.40f};
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			//if(prepareBy == null || prepareBy.equals("")) {
				HttpSession sessionhttp		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
				prepareBy				=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
					prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getEmpCode();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
				}
			//}
			table4.addCell(new Paragraph("PREPARED BY :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("AUTHENTICATED BY :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		//	table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(pbean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"Summary.pdf";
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
			request.setAttribute("generatePdfPrint", "Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"Summary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Cash Co Payer Contribution Summary
	public void generatePrintForPatContribution(PatientMainMenuVO pbean,String receiptID,ArrayList serviceList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String 	receiptId	=	"";
		String encType		=	"";
		String patientId		=	"";
		String episodeId		=	"";
		String   empId=    "";
		int deptId2					= 0;
		byte[] barcode1;
        String barCodeConvert =null;
		double refund		=	0.00;
		double balance		=	0.00;
		try{
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());	
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=pbean.getDischargeBy();
			}
			if(pbean.getEpisodeId()!=null && !pbean.getEpisodeId().equals("")){ 
				episodeId = pbean.getEpisodeId();
			}
			if(pbean.getPatientId()!=null && !pbean.getPatientId().equals("")){ 
				patientId = pbean.getPatientId();
			}
			if(pbean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(pbean.getDischargeDate()!=null && !pbean.getDischargeDate().equalsIgnoreCase("")){
				receiptId		=		util.getInvoiceNo(pbean.getEpisodeId(), "patient");
			}
			if(pbean.getLessRefund()!=0){
				refund=pbean.getLessRefund();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"CoPayerSummaryCHL.pdf";

			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			
			// logo and address by varshini 
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH2);
       	    	tableH.addCell(n11HHImg);
	    	
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
	    	
	    	
	    	PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			//tableH.addCell(n11HHImg2);
			
			
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
					    
			document.add(new Paragraph("\n"));
			
			Paragraph pForm	;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+"FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+pbean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("Episode ID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+pbean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+pbean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+pbean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+pbean.getAge()+"/"+pbean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			
			String lable = "";
			String lableValue = "";
		
			if(pbean.getDeathDate()!=null && !pbean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = pbean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = pbean.getMedicalDischargeDate();
			}
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+pbean.getAdmitDate()+" "+pbean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+pbean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(pbean.getRoomName()+"/"+pbean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+pbean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( ""+pbean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(pbean.getReferrelSource()!=null && !pbean.getReferrelSource().equals("")){
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+pbean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(pbean.getRefDoctor()!=null && !pbean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+pbean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p7.disableBorderSide(Rectangle.BOX);
				p8.disableBorderSide(Rectangle.BOX);
				table.addCell(p7);
				table.addCell(p8);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.15f,0.3f,0.3f};
			int i	=	1;
			if(serviceList!=null && serviceList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  d1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d2  =new PdfPCell(new Paragraph("Particulars ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d2.disableBorderSide(Rectangle.LEFT);
				d2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.disableBorderSide(Rectangle.LEFT);
				table1.addCell(d1);
				table1.addCell(d2);
				table1.addCell(d3);
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForIPPrint(serviceList);
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					PatientMainMenuVO type				=	ht.get(groupId);
					if(type.getPatientContribution()>0){
						PdfPCell  de1  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de2  =new PdfPCell(new Paragraph(type.getServiceGroup().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de3  =new PdfPCell(new Paragraph(""+df.format(type.getPatientContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						de3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						de3.disableBorderSide(Rectangle.BOX);
						de2.disableBorderSide(Rectangle.BOX);
						de1.disableBorderSide(Rectangle.BOX);
						table1.addCell(de1);
						table1.addCell(de2);
						table1.addCell(de3);
						amount	=	amount	+ type.getPatientContribution();
						i++;
					}
				}
				document.add(table1);
				document.add(new Paragraph("__________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				if(pbean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(pbean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((amount-pbean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(pbean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(refund>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(refund),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				
				balance	=	(amount+refund)	-(pbean.getAmtReceived()+pbean.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balance),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			
			float[] widthsCo={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsCo);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",pbean.getEpisodeId(),"activeFlag","1");
			
			if(coPayBean != null){
				if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					copayAmt.disableBorderSide(Rectangle.BOX);
					copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(copayAmt);
					
				}
				if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					mouAmt.disableBorderSide(Rectangle.BOX);
					mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(mouAmt);
				}
				if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diffAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(diffAmt);
				}
				if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					splAmt.disableBorderSide(Rectangle.BOX);
					splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(splAmt);
				}				
				if(coPayBean.getOrganizationDueAmt()!= null ) {		
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("PAYER DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getOrganizationDueAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					orgAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(orgAmt);
				}
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.35f,0.45f,0.45f,0.3f};
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			table4.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PREPARED BY :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("AUTHENTICATED BY :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		//	table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(pbean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"CoPayerSummary.pdf";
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
			request.setAttribute("generatePdfPrintForPatCon", "Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"CoPayerSummary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Package Cash Summary Print
	
	public void generatePackageSummaryPrintForSelf(PatientMainMenuVO bean,String receiptID,ArrayList finList,HttpServletRequest request) {
		
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String encType		=	"";
			String patientId		=	"";
			String episodeId		=	"";
			String   empId=    "";
			String 	receiptId	=	"";
			double balance		=	0.00;
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
	
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"SummaryCHL.pdf";
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			
			// logo and address by varshini
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	   
	        Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_RIGHT);

			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg2 = new PdfPCell();
       			n11HHImg2.setBorder(PdfPCell.NO_BORDER);
       			n11HHImg2.setFixedHeight(85f);
       			n11HHImg2.addElement(qrimgH2);
       	    	tableH.addCell(n11HHImg2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			//tableH.addCell(n11HHImg2);
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		
			Paragraph pForm	;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("Episode ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}    
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+bean.getReferrelSourceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p7.disableBorderSide(Rectangle.BOX);
				p8.disableBorderSide(Rectangle.BOX);
				table.addCell(p7);
				table.addCell(p8);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.15f,0.3f,0.3f};
			int i	=	1;
			
			if(finList!=null && finList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  d1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d2  =new PdfPCell(new Paragraph("Particulars ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d2.disableBorderSide(Rectangle.LEFT);
				d2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.disableBorderSide(Rectangle.LEFT);
				table1.addCell(d1);
				table1.addCell(d2);
				table1.addCell(d3);
				Iterator serIt	=	finList.iterator();
				while (serIt.hasNext()) {
					PrintVO  type = (PrintVO) serIt.next();
					PdfPCell  k1k  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k11  =new PdfPCell(new Paragraph(type.getHeaderName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k22  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					k22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					k22.disableBorderSide(Rectangle.BOX);
					k11.disableBorderSide(Rectangle.BOX);
					k1k.disableBorderSide(Rectangle.BOX);
					table1.addCell(k1k);
					table1.addCell(k11);
					table1.addCell(k22);
					for(PrintVO p:type.getItemList()){
						if(p.getAmount()>0){
							PdfPCell  pk1k  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk2k  =new PdfPCell(new Paragraph(p.getServiceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk3k  =new PdfPCell(new Paragraph(""+df.format(p.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							pk3k.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							pk3k.disableBorderSide(Rectangle.BOX);
							pk2k.disableBorderSide(Rectangle.BOX);
							pk1k.disableBorderSide(Rectangle.BOX);
							table1.addCell(pk1k);
							table1.addCell(pk2k);
							table1.addCell(pk3k);
							amount=amount+p.getAmount();
						}
					}
					i++;
				}
				document.add(table1);
				document.add(new Paragraph("___________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				if(bean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((amount-bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(bean.getLessRefund()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				
				balance	=	(amount+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balance),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			//sagar start
			float[] widthsCo={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsCo);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",bean.getEpisodeId(),"activeFlag","1");
			
			if(coPayBean != null){
				if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					copayAmt.disableBorderSide(Rectangle.BOX);
					copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(copayAmt);
					
				}
				if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					mouAmt.disableBorderSide(Rectangle.BOX);
					mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(mouAmt);
				}
				if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diffAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(diffAmt);
				}
				if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					splAmt.disableBorderSide(Rectangle.BOX);
					splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(splAmt);
				}				
				if(coPayBean.getOrganizationDueAmt()!= null ) {		
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("PAYER DUE AMT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getOrganizationDueAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					orgAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(orgAmt);
				}
			}
			document.add(table3);
			//sagar end
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.35f,0.45f,0.40f,0.40f};
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
	//		table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			document.add(new Paragraph("\n"));
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Summary.pdf";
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
			request.setAttribute("generatePdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Summary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		//return pbean.getReceiptId();
	}
	
	
	//IP Cash Package Co Payer Summary Print 
	public void generateCoPayerSummaryPrintForPackage(PatientMainMenuVO bean,String receiptID,ArrayList finList,HttpServletRequest request) {
		
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String episodeId	    =	"";
			String patientId	    =	"";
			String encType			=	"";
			String 	receiptId		=	"";
			String   empId          =    "";
			double balance			=	0.00;
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}	
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
		
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerSummaryCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
               //barcode end here
			document.add(new Paragraph("\n"));
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);
			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg2 = new PdfPCell();
       			n11HHImg2.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg2.setFixedHeight(85f);
       	    	n11HHImg2.addElement(qrimgH2);
       	    	tableH.addCell(n11HHImg2);
	    	
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			//tableH.addCell(n11HHImg2);
		    
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			
			Paragraph pForm;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("Episode ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
					String lable = "";
					String lableValue = "";
	               if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
					  lable = "Expired Date ";
				  lableValue = bean.getDeathDate();
					   }else{
					        lable = "Discharge Date ";
					   lableValue = bean.getMedicalDischargeDate();
					   }
			
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+bean.getReferrelSourceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p7.disableBorderSide(Rectangle.BOX);
				p8.disableBorderSide(Rectangle.BOX);
				table.addCell(p7);
				table.addCell(p8);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.1f,0.5f,0.2f};
			int i	=	1;
			
			if(finList!=null && finList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  k1a  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k1  =new PdfPCell(new Paragraph("Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				table1.addCell(k1a);
				table1.addCell(k1);
				table1.addCell(k2);
				Iterator serIt	=	finList.iterator();
				while (serIt.hasNext()) {
					PrintVO  type = (PrintVO) serIt.next();
					PdfPCell  k1k  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k11  =new PdfPCell(new Paragraph(type.getHeaderName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k22  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					k22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					k22.disableBorderSide(Rectangle.BOX);
					k11.disableBorderSide(Rectangle.BOX);
					k1k.disableBorderSide(Rectangle.BOX);
					table1.addCell(k1k);
					table1.addCell(k11);
					table1.addCell(k22);
					for(PrintVO p:type.getItemList()){
						if(p.getAmount()!=0){
							PdfPCell  pk1k  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk2k  =new PdfPCell(new Paragraph(p.getServiceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk3k  =new PdfPCell(new Paragraph(""+df.format(p.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							pk3k.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							pk3k.disableBorderSide(Rectangle.BOX);
							pk2k.disableBorderSide(Rectangle.BOX);
							pk1k.disableBorderSide(Rectangle.BOX);
							table1.addCell(pk1k);
							table1.addCell(pk2k);
							table1.addCell(pk3k);
							amount=amount+p.getAmount();
						}
					}		
					i++;
				}
				document.add(table1);
				document.add(new Paragraph("___________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				if(bean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((amount-bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(bean.getLessRefund()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				
				balance	=	(amount+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balance),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			
			//sagar123
			float[] widthsCo={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsCo);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",bean.getEpisodeId(),"activeFlag","1");
			
			if(coPayBean != null){
				if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					copayAmt.disableBorderSide(Rectangle.BOX);
					copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(copayAmt);
					
				}
				if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					mouAmt.disableBorderSide(Rectangle.BOX);
					mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(mouAmt);
				}
				if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diffAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(diffAmt);
				}
				if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					splAmt.disableBorderSide(Rectangle.BOX);
					splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(splAmt);
				}				
				if(coPayBean.getOrganizationDueAmt()!= null ) {		
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("PAYER DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getOrganizationDueAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					orgAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(orgAmt);
				}
			}
			document.add(table3);
			//end sagar
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.35f,0.45f,0.40f,0.40f};
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		//	table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerSummary.pdf";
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
			request.setAttribute("generatePdfPrintForPatCon", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerSummary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	
	/**
	 * @param ipdPack
	 * @param serSubList
	 * @return
	 */
	public ArrayList generateIPDPackCashBill(ArrayList<IpdPackageHdrPatientTbl> ipdPackList,ArrayList<EpisodeServiceRenderedTbl> serSubList){
		
		ArrayList finalList						=	new ArrayList();
		try{
			//tables used....
			HashMap<String, String> hm  = null;
			if(ipdPackList!=null && ipdPackList.size()>0){
				hm = new HashMap();
				PrintVO print = null;
				String desc = "";
				int j = 1;
				for (IpdPackageHdrPatientTbl ipdPack : ipdPackList) {
					if(ipdPack.getIpdPackageHdrCustTbl().getPackageAlias()!=null && !ipdPack.getIpdPackageHdrCustTbl().getPackageAlias().equals("") ){
						desc = ipdPack.getIpdPackageHdrCustTbl().getPackageAlias();
					}else{
						desc = ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					hm.put(ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), desc);
					
					print =	new PrintVO();
					print.setHeaderName(desc);
					print.setSerialNo(j);
					j++;
					ArrayList headList=new ArrayList();
					PrintVO headVO = null;
					for(EpisodeServiceRenderedTbl ep:serSubList){
						if(hm.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()) && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals(ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
							headVO			=	new PrintVO();
							if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
								headVO.setServiceName(ep.getServiceAlias());
							}else{
								headVO.setServiceName(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							headVO.setAmount(ep.getServicePrice()*ep.getQuantity());
							headList.add(headVO);
							print.setItemList(headList);
							finalList.add(print);
							break;
						}
					}
				}
				//Setting child package header and child details...
				PrintVO printSub			=	new PrintVO();
				printSub.setHeaderName("BEYOND PACKAGE CHARGES");
				printSub.setSerialNo(j);
				
				Hashtable<String,PrintVO> ht=new Hashtable<String, PrintVO>();
				for(EpisodeServiceRenderedTbl ep:serSubList){
					if(hm!=null && !hm.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
						PrintVO p=ht.get(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						if(p!=null){
							//seting group wise amount
							PrintVO np=new PrintVO();
							double totAMt=ep.getConfirmedQty()*ep.getServicePrice();
							np.setServiceName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
							np.setAmount(p.getAmount()+totAMt);
							ht.remove(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
							ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
						}else{
							PrintVO np=new PrintVO();
							np.setServiceName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
							np.setAmount(ep.getConfirmedQty()*ep.getServicePrice());
							ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
						}
					}
				}
				LinkedHashMap<String,PrintVO> htFinal=new LinkedHashMap<String, PrintVO>();
				if(ht!=null && ht.size()>0){
					if(ht.get("116")!=null){
						htFinal.put("116", ht.get("116"));//Bed Charges
					}
					if(ht.get("41")!=null){
						htFinal.put("41", ht.get("41"));//Doctor fee
					}
					if(ht.get("29")!=null){
						htFinal.put("29", ht.get("29"));//Laboratory
					}
					if(ht.get("38")!=null){
						htFinal.put("38", ht.get("38"));//Radiology
					}
					Enumeration entr	=	(Enumeration) ht.keys();
					ArrayList orderList = new ArrayList();
					orderList.add("116");
					orderList.add("41");
					orderList.add("29");
					orderList.add("38");
					orderList.add("166");
					orderList.add("174");
					orderList.add("117");
					String htKey = "";
					while (entr.hasMoreElements()) {
						 htKey = entr.nextElement().toString();
						if(!orderList.contains(htKey)){ 
							htFinal.put(htKey, ht.get(htKey));
						}
					}
					if(ht.get("166")!=null){
						htFinal.put("166", ht.get("166"));//Pharmacy
					}
					if(ht.get("174")!=null){
						htFinal.put("174", ht.get("174"));//Consumbles
					}
					if(ht.get("117")!=null){
						htFinal.put("117", ht.get("117"));//Common Services
					}
					//117
				}
				ArrayList sItemList=new ArrayList();
				
				Set<String> keys = htFinal.keySet();
		        for(String k:keys){
		            sItemList.add(htFinal.get(k));
		        }
				printSub.setItemList(sItemList);
				if(sItemList!=null && sItemList.size()>0){
					finalList.add(printSub);
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return finalList;
	}
	
	/**
	 * @param ipdPack
	 * @param pBean
	 * @param serSubList
	 * @return
	 */
	public ArrayList generateIPDPackCorporateSummaryBill(ArrayList<IpdPackageHdrPatientTbl> ipdPackList,PatientMainMenuVO pBean,ArrayList<PatientPaymentApportionmentTbl> serSubList){
		
		ArrayList finalList						=	new ArrayList();
		try{
			//Setting main package header and child details...
			HashMap<String, String> hm  = null;
			if(ipdPackList!=null && ipdPackList.size()>0){
			hm = new HashMap();
				String desc = "";
				for (IpdPackageHdrPatientTbl ipdPack : ipdPackList) {
					if(ipdPack.getIpdPackageHdrCustTbl().getPackageAlias()!=null && !ipdPack.getIpdPackageHdrCustTbl().getPackageAlias().equals("") ){
						desc = ipdPack.getIpdPackageHdrCustTbl().getPackageAlias();
					}else{
						desc = ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					hm.put(ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), desc);
				}
			}
			int k = 1;
			for(PatientPaymentApportionmentTbl ep:serSubList){
				if(hm!=null && hm.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					PrintVO print			=	new PrintVO();
					print.setHeaderName(hm.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
					
					print.setSerialNo(k);
					k++;
					ArrayList headList=new ArrayList();
					PrintVO headVO			=	new PrintVO();
					if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
						headVO.setServiceName(ep.getEpisodeServiceRenderedTbl().getServiceAlias());
					}else{
						headVO.setServiceName(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					
					headVO.setAmount(ep.getPatientContribution());
					double payAmt=0.00;
					if(ep.getMsCustomerSpTblByTpa1PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
						payAmt=ep.getTpa1Contribution();
					}else if(ep.getMsCustomerSpTblByTpa2PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
						payAmt=ep.getTpa2Contribution();
					}else if(ep.getMsCustomerSpTblByTpa3PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
						payAmt=ep.getTpa3Contribution();
					}
					headVO.setPayerAmount(payAmt);
					headList.add(headVO);
					print.setItemList(headList);
					if(pBean.getPayerplanid().equalsIgnoreCase("0110000006") && headVO.getAmount()!=0){
						finalList.add(print);
					}else if(headVO.getPayerAmount()!=0){
						finalList.add(print);
					}
				}
			}
			
			
			//Setting child package header and child details...
			double finalPatientAmt		=	0.00;
			double finalPayerAmt		=	0.00;
			PrintVO printSub			=	new PrintVO();
			printSub.setHeaderName("BEYOND PACKAGE CHARGES");
			printSub.setSerialNo(2);
			
			Hashtable<String,PrintVO> ht=new Hashtable<String, PrintVO>();
			for(PatientPaymentApportionmentTbl ep:serSubList){
				if(hm!=null && !hm.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					
					PrintVO p=ht.get(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					if(p!=null){
						//seting group wise amount
						PrintVO np=new PrintVO();
						double payAmt=0.00;
						if(ep.getMsCustomerSpTblByTpa1PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa1Contribution();
						}else if(ep.getMsCustomerSpTblByTpa2PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa2Contribution();
						}else if(ep.getMsCustomerSpTblByTpa3PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa3Contribution();
						}						
						np.setServiceName(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						double patCon=p.getAmount()+ep.getPatientContribution();
						np.setAmount(patCon);
						double payerAmount=0.00;
						payerAmount=p.getPayerAmount()+payAmt;
						np.setPayerAmount(payerAmount);
						finalPatientAmt=finalPatientAmt+np.getAmount();
						finalPayerAmt=finalPayerAmt+np.getPayerAmount();
						ht.remove(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						ht.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}else{
						PrintVO np=new PrintVO();
						if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
							np.setServiceName(ep.getEpisodeServiceRenderedTbl().getServiceAlias());
						}else{
							np.setServiceName(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						}
						double payAmt=0.00;
						if(ep.getMsCustomerSpTblByTpa1PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa1Contribution();
						}else if(ep.getMsCustomerSpTblByTpa2PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa2Contribution();
						}else if(ep.getMsCustomerSpTblByTpa3PayerPlanId()!=null && ep.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equals(pBean.getPayerplanid())){
							payAmt=ep.getTpa3Contribution();
						}
						
						np.setAmount(ep.getPatientContribution());
						np.setPayerAmount(payAmt);
						finalPatientAmt=finalPatientAmt+np.getAmount();
						finalPayerAmt=finalPayerAmt+np.getPayerAmount();
						ht.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}
				}
			}
			ArrayList sItemList=new ArrayList(ht.values());
			
			printSub.setItemList(sItemList);
			if(pBean.getPayerplanid().equalsIgnoreCase("0110000006") && finalPatientAmt!=0){
				finalList.add(printSub);
			}else if(finalPayerAmt!=0){
				finalList.add(printSub);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return finalList;
	}
	
	/**
	 * @param serviceList
	 * @return
	 */
	public ArrayList<PatientMainMenuVO> groupWiseServicesSplitForCorporate(ArrayList<PatientMainMenuVO> serviceList){
		
		ArrayList<PatientMainMenuVO> list	= new ArrayList<PatientMainMenuVO>();
		Hashtable<String, PatientMainMenuVO> ht	= new Hashtable<String, PatientMainMenuVO>();
		try{
			for(PatientMainMenuVO bean:serviceList){
				if(ht.containsKey(bean.getGroupID())){
					PatientMainMenuVO vo	=	ht.get(bean.getGroupID());
					Double patientAmt	=	vo.getPatientContribution();
					Double payerAmt		=	vo.getPayerContribution();
					if(bean.getPatientContribution()>0){;
						vo.setPatientContribution(patientAmt+bean.getPatientContribution());
					}
					if(bean.getPayerContribution()>0){
						vo.setPayerContribution(payerAmt+bean.getPayerContribution());
					}
					ht.remove(bean.getGroupID());
					ht.put(bean.getGroupID(), vo);
				}else{
					PatientMainMenuVO vo	= new PatientMainMenuVO();
					if(bean.getGroupID()!=null && !bean.getGroupID().equals("")){
						vo.setGroupID(bean.getGroupID());
						vo.setServiceGroupId(Integer.parseInt(bean.getGroupID()));
						vo.setServiceGroup(bean.getServiceGroup());
						if(bean.getPatientContribution()>0){
							vo.setPatientContribution(bean.getPatientContribution());
						}else{
							vo.setPatientContribution(0.00);
						}
						if(bean.getPayerContribution()>0){
							vo.setPayerContribution(bean.getPayerContribution());
						}else{
							vo.setPayerContribution(0.00);
						}
						ht.put(bean.getGroupID(), vo);
					}
					
				}
			}
			Iterator	it	=	ht.keySet().iterator();
			while(it.hasNext()){
				PatientMainMenuVO vo	=	(PatientMainMenuVO)ht.get(it.next().toString());
				list.add(vo);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	
	/**
	 * @param ptype
	 * @return
	 */
	public ArrayList selectbillForSelf(PatientMainMenuVO ptype){
		
		String s								=	"";
		ArrayList billlist						=	new ArrayList();
		ArrayList list 							=	new ArrayList();
		Double disAmtByService					=	0.0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {				
			session.beginTransaction();	
			s		="from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+ptype.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+ptype.getEpisodeId()+"'";
			if(s!=null && s.length()>0){
				list								=	(ArrayList)session.createQuery(s).list();
			}
			
			Iterator it 						=	list.iterator();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			while(it.hasNext()){
				PatientPaymentApportionmentTbl pay=	(PatientPaymentApportionmentTbl)it.next();
				PatientMainMenuVO ebill			=	new PatientMainMenuVO();
				if(pay!=null && !pay.equals("")){
				if(pay.getEpisodeServiceRenderedTbl()!=null){
					ebill.setEpisodeServiceRenderedTbl(pay.getEpisodeServiceRenderedTbl());
					
				}
				if(pay.getEpisodeServiceRenderedTbl()!=null && pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
					ebill.setServiceId(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());//(rstype.getInt("Service_Material_ID"));	
				}
				if(pay.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
					ebill.setQuantity(pay.getEpisodeServiceRenderedTbl().getConfirmedQty());//(rstype.getInt("Confirmed_Qty"));
					
				}
				if(pay.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getServiceAlias());
				}else{
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());//(rstype.getString("Material_Service_Desc"));
				}
				if(pay.getPatientContribution()!=null){
					ebill.setPatientContribution(pay.getPatientContribution());//(rstype.getDouble("Patient_Contribution"));
				}
				if(pay.getGeneratedDate()!=null){
					ebill.setGenDate(sdf.format(pay.getGeneratedDate()));//(rstype.getString("Generated_Date"));
				}
				if(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()!=null){
					ebill.setServiceGroup(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				}
				if(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
					ebill.setGroupID(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				}
				
				disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+pay.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
				if(disAmtByService!=null){
					ebill.setDiscAmount(disAmtByService);
				}else{
					ebill.setDiscAmount(0.00);
				}
				if(pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());//(rstype.getString("payer_plan_id"));
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}else if(pay.getMsCustomerSpTblByTpa2PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode());
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa2PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}else if(pay.getMsCustomerSpTblByTpa3PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode());
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa3PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}
				if(pay.getTpa1Contribution()!=null && pay.getTpa1Contribution()!=0 && pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa1Contribution());
				}else if(pay.getTpa2Contribution()!=null && pay.getTpa2Contribution()!=0 &&  pay.getMsCustomerSpTblByTpa2PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa2Contribution());
				}else if(pay.getTpa3Contribution()!=null && pay.getTpa3Contribution()!=0 &&  pay.getMsCustomerSpTblByTpa3PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa3Contribution());
				}
				billlist.add(ebill);
			}
			}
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
		return billlist;			
	}
	
	
	/**
	 * @param patientId
	 * @param episodeId
	 * @param serviceId
	 * @param mainmenu
	 * @return list
	 */
	public ArrayList serviceDetails(String patientId,String episodeId,String serviceId,PatientMainMenuVO mainmenu,ArrayList<EpisodeServiceRenderedTbl> ipdPackSerList){
		
		ArrayList payerlist								=	new ArrayList();
		ArrayList epList								=	new ArrayList();
		ArrayList payList								=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		int i=0;
		try {
			session.beginTransaction(); 
			if(!mainmenu.getPayerGroupName().equalsIgnoreCase("Self") && !mainmenu.getPayerGroupName().equalsIgnoreCase("")){											
				if(ipdPackSerList!=null && ipdPackSerList.size()>0){
					ArrayList<PrintVO> pList=util.getTotalIpdPackageGroupWise(ipdPackSerList);
					for(PrintVO p:pList){
						if(p.getServiceGroupId().equalsIgnoreCase(serviceId)){
							epList=p.getItemDetailList();
						}
					}
				}else{
					String query	=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId="+serviceId+"  and e.deleteFlag=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedDate";  //and e.confirmedQty>0
					epList									=	(ArrayList)session.createQuery(query).list();
				}
				Iterator it								=	epList.iterator();
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				while(it.hasNext()){
					EpisodeServiceRenderedTbl ep		=	(EpisodeServiceRenderedTbl)it.next();
					PatientMainMenuVO menu				=	new PatientMainMenuVO();
					payList								=	(ArrayList)session.createQuery("select p.patientContribution,(p.tpa2Contribution+p.tpa1Contribution+p.tpa3Contribution) from PatientPaymentApportionmentTbl p where p.episodeServiceRenderedTbl.serviceRenderedId="+ep.getServiceRenderedId()+"").list();
					if(payList!=null){
						Iterator pit						=	payList.iterator();
						while(pit.hasNext()){
							Object[] obj				=	(Object[])pit.next();
							menu.setPatientContribution(Double.parseDouble(obj[0].toString()));
							menu.setPayerContribution(Double.parseDouble(obj[1].toString()));
						}
					}
					menu.setServiceId(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					if(ep.getServiceAlias()!=null){
						menu.setSerName(ep.getServiceAlias());
					}else{
						menu.setSerName(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					menu.setSelfPayerAmount(ep.getServicePrice());
					menu.setSerprice(ep.getServicePrice());
					menu.setDate(sdf.format(ep.getGeneratedDate()));
					menu.setQuantity(ep.getConfirmedQty());
					menu.setServiceGroup(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					menu.setEpisodeServiceRenderedTbl(ep);
					if(ep.getServiceCode()!=null){
						menu.setServiceCode(ep.getServiceCode());
					}else{
						menu.setServiceCode("");
					}
					payerlist.add(i,menu);
					i++;																								
				}
			}else{
				if(ipdPackSerList!=null && ipdPackSerList.size()>0){
					ArrayList<PrintVO> pList=util.getTotalIpdPackageGroupWise(ipdPackSerList);
					for(PrintVO p:pList){
						if(p.getServiceGroupId().equalsIgnoreCase(serviceId)){
							epList=p.getItemDetailList();
						}
					}
				}else{
					String query					=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId="+serviceId+"   and e.deleteFlag=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedDate"; //e.confirmedQty>0
					epList							=	(ArrayList)session.createQuery(query).list();
				}
				Iterator it=epList.iterator();
				SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
				while(it.hasNext()){
					EpisodeServiceRenderedTbl ep=	(EpisodeServiceRenderedTbl)it.next();
					PatientMainMenuVO menu		=	new PatientMainMenuVO();														 
					menu.setServiceId(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					if(ep.getServiceAlias()!=null){
						menu.setSerName(ep.getServiceAlias());
					}else{
						menu.setSerName(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					menu.setSelfPayerAmount(ep.getServicePrice());
					menu.setSerprice(ep.getServicePrice());
					menu.setDate(sdf.format(ep.getGeneratedDate()));
					menu.setQuantity(ep.getConfirmedQty());
					menu.setServiceGroup(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					menu.setSerGroupId(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
					menu.setEpisodeServiceRenderedTbl(ep);
					if(ep.getServiceCode()!=null){
						menu.setServiceCode(ep.getServiceCode());
					}else{
						menu.setServiceCode("");
					}
					payerlist.add(i,menu);
					i++;
					/**/
				}
			}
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
		return payerlist;		
	}
	
	//IP Package Co Payer Detail Print
	/**
	 * @param bean
	 * @param request
	 */
		
	public void generatePackageDetailedPrintForCoPayer(PatientMainMenuVO bean,HttpServletRequest request){
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			byte[] barcode1;
            String barCodeConvert =null;
            int deptId2					= 0;
    		String   empId=    " ";
    		String patientId  =  "";
			String episodeId  =  "";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double billAmount	=	0.00;
			double balanceAmount=   0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			
			Paragraph pForm	;
			if(bean!=null && !receiptId.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p15 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(bean.getMedicalDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getReferrelSourceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPackagePatientApportion(bean.getEpisodeId());
			if(ht!=null && ht.size()>0){//If Payer Apportionment is done
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					ArrayList<PatientPaymentApportionmentTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<PatientPaymentApportionmentTbl>() {
					    public int compare(PatientPaymentApportionmentTbl ep1, PatientPaymentApportionmentTbl ep2) {
					    	return ep1.getEpisodeServiceRenderedTbl().getGeneratedDate().compareTo(ep2.getEpisodeServiceRenderedTbl().getGeneratedDate());
					    }
					});
					int serCount=0;
					for(PatientPaymentApportionmentTbl ep:serviceList){
						if(ep.getPatientContribution()>0 || (ep.getPatientContribution()>=0 && ep.getIsNonPayer()==1)){
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
									}else{
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
								}else{
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								serviceCode=ep.getEpisodeServiceRenderedTbl().getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getEpisodeServiceRenderedTbl().getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getPatientContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getPatientContribution());
						}
					}
					
					if(subTotal>0){
						PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						subTot.setColspan(5);
						subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTotAmt.disableBorderSide(Rectangle.LEFT);
						subTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(subTot);
						table1.addCell(subTotAmt);
						billAmount=billAmount+subTotal;
					}
				}
			}else{
				LinkedHashMap<String,ArrayList> sht		=	util.getDetailsForIPPrint(bean.getEpisodeId());
				Iterator en			=	sht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					if(groupId.equalsIgnoreCase("116")){
						ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	sht.get(groupId);
						Collections.sort(bedPriceList, new Comparator<EpisodeServiceRenderedTbl>() {
						    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
						    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
						    }
						});
						ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
						emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
						ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
						ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
						ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
						othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
						for(EpisodeServiceRenderedTbl ep:bedPriceList){
							if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
								emgBedList.add(ep);
							}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								ipBedList.add(ep);
							}else{
								othBedList.add(ep);
							}
						}
						int bedCount=0;
						//Except bed and other charges
						for(EpisodeServiceRenderedTbl ep:emgBedList){
							/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
								if(bedCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									table1.addCell(matGroupHead);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									bedCount++;
								}
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfPCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfPCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfPCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfPCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfPCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfPCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							/*}*/
						}
						//Except Emegency and other charges
						Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
						
						if(bean.getPayerGroupName().equalsIgnoreCase("SELF") || bean.getPayerGroupName().equalsIgnoreCase("CASH")){
							bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
						}else{
							bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
						}
						
						Iterator it=bedHt.keySet().iterator();
						while(it.hasNext()){
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PATIENT ROOMS".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								bedCount++;
							}
							ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
							for(BedChargesVO bedVO:bedList){
								/*if(bedVO.getQuantity()*bedVO.getPrice()>0){*/
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(bedVO.getGenDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(bedVO.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(bedVO.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(bedVO.getQuantity()*bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
								/*}*/
							}
						}
						
						//Except Emegency and bed charges
						for(EpisodeServiceRenderedTbl ep:othBedList){
							/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
								if(bedCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									table1.addCell(matGroupHead);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									bedCount++;
								}
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfPCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfPCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfPCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfPCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfPCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfPCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							/*}*/
						}
						
					}else{
						ArrayList<EpisodeServiceRenderedTbl> serviceList				=	sht.get(groupId);
						Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
						    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
						    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
						    }
						});
						int serCount=0;
						for(EpisodeServiceRenderedTbl ep:serviceList){
							/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
								if(serCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									table1.addCell(matGroupHead);
									serCount++;
								}
								String genDate="";
								String serviceAlias="";
								String serviceCode="";
								if(ep.getGeneratedDate()!=null){
									genDate=sdf1.format(ep.getGeneratedDate());
								}
								if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
											serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
										}
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
										}
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
										}
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
										}
										if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
											serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
										}
									}else{
										if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
											serviceAlias=ep.getServiceAlias();
										}else{
											serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}
								}else{
									if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
								if(ep.getServiceCode()!=null){
									serviceCode=ep.getServiceCode();
								}
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							/*}*/
						}
					}
					if(subTotal>0){
						PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						subTot.setColspan(5);
						subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTotAmt.disableBorderSide(Rectangle.LEFT);
						subTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(subTot);
						table1.addCell(subTotAmt);
						billAmount=billAmount+subTotal;
					}
				}
			}
			
			document.add(table1);
			document.add(new Paragraph("____________________________________________________________________________________"));
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			if(bean.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(billAmount-bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			if(bean.getLessRefund()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at5.disableBorderSide(Rectangle.BOX);
				table2.addCell(at5);
			}
			
			balanceAmount	=	(billAmount+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerDetail.pdf";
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
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerDetail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Package payer submission Prints
	/**
	 * @param bean
	 * @param ipdPackSerList
	 * @param request
	 */
	public void generatePackageDetailedPrintForPayerSubmission(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> ipdPackSerList,ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			byte[] barcode1;
            String barCodeConvert =null;
			int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String encType		=	"";
			String 	receiptId	=	"";
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId = bean.getReceiptNo();
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			double balanceAmount=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerSubmission.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			
			document.add(new Paragraph("\n"));
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);
			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			//tableH.addCell(n1M1);
			
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			
			tableH.addCell(n11HHImg2);
		    
			
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		  
		    Paragraph pForm	;
		    if(request.getParameter("billDetailsOnlyFlag")!=null && !request.getParameter("billDetailsOnlyFlag").equals("") && request.getParameter("billDetailsOnlyFlag").equals("1")){
		    	if(receiptId!=null && !receiptId.equals("")){
					 pForm			=	new Paragraph(encType+" BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
			}else{
				if(receiptId!=null && !receiptId.equals("")){
					 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
			}
			
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode ID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		    p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getReferrelSourceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPackagePrint(ipdPackSerList,ipPackHdrList);
			Iterator en			=	ht.keySet().iterator();
			double totalBillAmt = 0.00;
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				 if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					Collections.sort(pharmacyList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						double storeWiseTotalAmt = 0;
						if(serCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(6);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							serCount++;
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
							if(storeDesc!=null && !storeDesc.equals("")){
								PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								store.setColspan(6);
								store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								store.setBorder(PdfCell.NO_BORDER);
								table1.addCell(store);
							}
							for(PharmacyVO vo:pharmacyStoreWiseList){
								/*if(vo.getQuantity()*vo.getPrice()>0){*/
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getQuantity()*vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
									storeWiseTotalAmt = storeWiseTotalAmt+(vo.getQuantity()*vo.getPrice());
								/*}*/
							}
						}
						//Store wise sub total
						PdfPCell  storeWiseSubTot	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase()+" TOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						storeWiseSubTot.setColspan(5);
						storeWiseSubTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						storeWiseSubTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  StoreWiseSubTotAmt  	=	new PdfPCell(new Paragraph(df.format(storeWiseTotalAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						StoreWiseSubTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.LEFT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(storeWiseSubTot);
						table1.addCell(StoreWiseSubTotAmt);
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								
								}
							}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								if(ep.getMasterBedTbl()!=null && ep.getMasterBedTbl().getNursingCategoryTbl()!=null && ep.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
									serviceAlias = ep.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
									serviceAlias = serviceAlias+" ("+ep.getMasterBedTbl().getBedName()+")";
									serviceAlias = serviceAlias+" BED CHARGES";
								}else{
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getMsMatServiceHeaderSpTbl() != null && (ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS"))){
									serviceAlias = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"( "+util.getDoctorFullName(ep.getEmpDetailsTblOnBehalfOrderBy())+" )";
								}else{
									if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
				}
				
				if(subTotal>0){
					totalBillAmt = totalBillAmt+subTotal;
					PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					subTot.setColspan(5);
					subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTot.setBorder(PdfCell.NO_BORDER);
					PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTotAmt.disableBorderSide(Rectangle.LEFT);
					subTotAmt.disableBorderSide(Rectangle.RIGHT);
					table1.addCell(subTot);
					table1.addCell(subTotAmt);
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("____________________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.38f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(totalBillAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			//Commented previous logic and added format based on Charnocks requirement.
			if(bean.getIsOnlyBillDetails()==1){
				document.add(table2);
			}else{
				Object[] obj = getPayerAmount(bean.getEpisodeId());
				double patAmt = 0.00;
				double payerAmt = 0.00;
				if(obj!=null && obj.length>0 && obj[0]!=null){
					patAmt = Double.parseDouble(obj[0].toString());
				}
				if(obj!=null && obj.length>1 && obj[1]!=null){
					payerAmt = Double.parseDouble(obj[1].toString());
				}
				Double payerDueAmt = 0d;
				if(patAmt>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("SELF AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(patAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				if(bean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				if((patAmt-bean.getDiscAmount())>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("SELF PAYABLE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(patAmt-bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(bean.getLessRefund()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				balanceAmount	=	(patAmt+bean.getLessRefund())-(bean.getAmtReceived()+bean.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SELF BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  ba  =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				ba.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				ba.disableBorderSide(Rectangle.BOX);
				table2.addCell(ba);
				
				if(payerAmt>0){
					payerDueAmt = payerAmt;
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("PAYER DUE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(payerAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				document.add(table2);
				
				float[] widthsCo={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table3 = new PdfPTable(widthsCo);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table3.setWidthPercentage(100);
				CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",bean.getEpisodeId(),"activeFlag","1");
				
				if(coPayBean != null){
					if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						copayAmt.disableBorderSide(Rectangle.BOX);
						copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(copayAmt);
						
					}
					if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						mouAmt.disableBorderSide(Rectangle.BOX);
						mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(mouAmt);
					}
					if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						diffAmt.disableBorderSide(Rectangle.BOX);
						table3.addCell(diffAmt);
					}
					if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						splAmt.disableBorderSide(Rectangle.BOX);
						splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(splAmt);
					}				
					if(coPayBean.getOrganizationDueAmt()!= null ) {		
						payerDueAmt = coPayBean.getOrganizationDueAmt();
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("PAYER DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(payerDueAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						orgAmt.disableBorderSide(Rectangle.BOX);
						table3.addCell(orgAmt);
					}
				}
				Double corporateAdjAmt = getCorporatePaymentAmt(bean.getEpisodeId());
				if(corporateAdjAmt!=null && corporateAdjAmt>0){
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("CORPORATE ADJUSTMENT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  corporateAmt     = new PdfPCell(new Paragraph(df.format(corporateAdjAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					corporateAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					corporateAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(corporateAmt);
					//Net Balance
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("NET BALANCE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  netBal     = new PdfPCell(new Paragraph(df.format(Math.round(payerDueAmt-corporateAdjAmt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					netBal.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					netBal.disableBorderSide(Rectangle.BOX);
					table3.addCell(netBal);
				}
				document.add(table3);
				
				document.add(new Paragraph("\n"));
				if(bean.getAmtReceived()>0){
					/* Receipt Details Start */
					ArrayList<MultiModeVO> modeList = getReceiptDetails(bean.getEpisodeId());
					double totAmount = 0;
					if(modeList!=null && modeList.size()>0){
						
						Paragraph para1 =new  Paragraph("Receipt / Payment Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						document.add(new Paragraph("\n"));
						float[] widths1 = {0.13f,0.13f,0.13f,0.13f};
						 
						PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						table11.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
						PdfPCell  d11	=	new PdfPCell(new Paragraph("Receipt No.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d11.disableBorderSide(Rectangle.LEFT);
						d11.disableBorderSide(Rectangle.RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d22  	=	new PdfPCell(new Paragraph("Receipt Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d22.disableBorderSide(Rectangle.LEFT);
						d22.disableBorderSide(Rectangle.RIGHT);
						d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d33 	=	new PdfPCell(new Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d33.disableBorderSide(Rectangle.LEFT);
						d33.disableBorderSide(Rectangle.RIGHT);
						d33.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d44  	=	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d44.disableBorderSide(Rectangle.LEFT);
						d44.disableBorderSide(Rectangle.RIGHT);
						d44.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						table11.addCell(d11);
						table11.addCell(d22);
						table11.addCell(d33);
						table11.addCell(d44);
						
						for (MultiModeVO multiModeVO : modeList) {
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(multiModeVO.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(multiModeVO.getReceiptDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(multiModeVO.getMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(multiModeVO.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							totAmount = totAmount+multiModeVO.getAmount();
							table11.addCell(bed1);
							table11.addCell(bed2);
							table11.addCell(bed3);
							table11.addCell(bed4);
						}
						//Refund details
						if(bean.getLessRefund()>0){
							ArrayList<CreditNoteTbl> cList = util.tableDetails("CreditNoteTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId());
							if(cList!=null && cList.size()>0){
								for (CreditNoteTbl cBean : cList) {
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(cBean.getCreditNoteId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(cBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(cBean.getPayMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph("-"+df.format(cBean.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									totAmount = totAmount-cBean.getCreditNoteAmount();
									table11.addCell(bed1);
									table11.addCell(bed2);
									table11.addCell(bed3);
									table11.addCell(bed4);
								}
							}
						}
						document.add(table11);
						
						PdfPTable table111 = new PdfPTable(widths1);
						table111.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table111.setWidthPercentage(100);
						table111.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
						PdfPCell  d111	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d111.disableBorderSide(Rectangle.LEFT);
						d111.disableBorderSide(Rectangle.RIGHT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						PdfPCell  d222  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d222.disableBorderSide(Rectangle.LEFT);
						d222.disableBorderSide(Rectangle.RIGHT);
						d222.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						PdfPCell  d333 	=	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d333.disableBorderSide(Rectangle.LEFT);
						d333.disableBorderSide(Rectangle.RIGHT);
						d333.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						PdfPCell  d444  	=	new PdfPCell(new Paragraph(""+df.format(totAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d444.disableBorderSide(Rectangle.LEFT);
						d444.disableBorderSide(Rectangle.RIGHT);
						d444.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						table111.addCell(d111);
						table111.addCell(d222);
						table111.addCell(d333);
						table111.addCell(d444);
						
						document.add(table111);
					}
					/* Receipt Details & Refund Details END */
				}
			}//IsonlyBillDetails Else End
			
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.close();
			
			
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSubmission.pdf";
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
			request.setAttribute("payerSubmissionPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSubmission");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Package Cash Detail Print
	/**
	 * @param bean
	 * @param ipdPackSerList
	 * @param request
	 */
	public void generatePrintForPackageCash(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> ipdPackSerList,ArrayList<IpdPackageHdrPatientTbl> ipdPackHdrList,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			byte[] barcode1;
            String barCodeConvert =null;
			String   empId=    "";
	        int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double balanceAmount=   0.00;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			com.lowagie.text.Document document 		=	new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
	    	
	    	
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm	;
			if(receiptId!=null && !receiptId.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){	
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getReferrelSourceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPackagePrint(ipdPackSerList,ipdPackHdrList);
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
					Collections.sort(bedPriceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
					emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
					ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
					othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					for(EpisodeServiceRenderedTbl ep:bedPriceList){
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
							emgBedList.add(ep);
						}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							ipBedList.add(ep);
						}else{
							othBedList.add(ep);
						}
					}
					int bedCount=0;
					for(EpisodeServiceRenderedTbl ep:emgBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF") || bean.getPayerGroupName().equalsIgnoreCase("CASH")){
						bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
					}else{
						bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
					}
					
					Iterator it=bedHt.keySet().iterator();
					while(it.hasNext()){
						if(bedCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PATIENT ROOMS".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(6);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							bedCount++;
						}
						ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
						for(BedChargesVO bedVO:bedList){
							/*if(bedVO.getQuantity()*bedVO.getPrice()>0){*/
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(bedVO.getGenDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(bedVO.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(bedVO.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(bedVO.getQuantity()*bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
							/*}*/
						}
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					
				}else if(groupId.equalsIgnoreCase("Package Charges")){
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("Package Charges".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
					}
				}else if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					Collections.sort(pharmacyList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					boolean storeDisplay = false;
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						double storeWiseTotalAmt = 0;
						if(serCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(6);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							serCount++;
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
							if(storeDesc!=null && !storeDesc.equals("") && storeDisplay){
								storeDesc = "pharmacy";
								PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								store.setColspan(6);
								store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								store.setBorder(PdfCell.NO_BORDER);
								table1.addCell(store);
							}
							for(PharmacyVO vo:pharmacyStoreWiseList){
								/*if(vo.getQuantity()*vo.getPrice()>0){*/
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getQuantity()*vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
									storeWiseTotalAmt = storeWiseTotalAmt+(vo.getQuantity()*vo.getPrice());
								/*}*/
							}
						}
						//Store wise sub total
						PdfPCell  storeWiseSubTot	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase()+" TOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						storeWiseSubTot.setColspan(5);
						storeWiseSubTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						storeWiseSubTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  StoreWiseSubTotAmt  	=	new PdfPCell(new Paragraph(df.format(storeWiseTotalAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						StoreWiseSubTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.LEFT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(storeWiseSubTot);
						table1.addCell(StoreWiseSubTotAmt);
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					String surgeonName = "";
					for(EpisodeServiceRenderedTbl ep:serviceList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							
							
							surgeonName = "";
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ( ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000812") || ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("MAT16000813") )){//Surgeon Charges
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									surgeonName = util.getDoctorFullName(ep.getEmpDetailsTblOnBehalfOrderBy());
									serviceAlias = serviceAlias+" ("+surgeonName+" )";
								}
							}else{
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
				}
				if(subTotal>0){
					PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					subTot.setColspan(5);
					subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTot.setBorder(PdfCell.NO_BORDER);
					PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTotAmt.disableBorderSide(Rectangle.LEFT);
					subTotAmt.disableBorderSide(Rectangle.RIGHT);
					table1.addCell(subTot);
					table1.addCell(subTotAmt);
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("____________________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(bean.getBillAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			if(bean.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(bean.getBillAmount()-bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			if(bean.getLessRefund()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at5.disableBorderSide(Rectangle.BOX);
				table2.addCell(at5);
			}
			
			balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			
			/* Receipt Details Start */
			ArrayList<MultiModeVO> modeList = getReceiptDetails(bean.getEpisodeId());
			double totAmount = 0;
			if(modeList!=null && modeList.size()>0){
				
				Paragraph para1 =new  Paragraph("Receipt / Payment Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				document.add(new Paragraph("\n"));
				float[] widths1 = {0.13f,0.13f,0.13f,0.13f};
				 
				PdfPTable table11 = new PdfPTable(widths1);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				table11.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				PdfPCell  d11	=	new PdfPCell(new Paragraph("Receipt No.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d11.disableBorderSide(Rectangle.LEFT);
				d11.disableBorderSide(Rectangle.RIGHT);
				d11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d22  	=	new PdfPCell(new Paragraph("Receipt Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d22.disableBorderSide(Rectangle.LEFT);
				d22.disableBorderSide(Rectangle.RIGHT);
				d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d33 	=	new PdfPCell(new Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d33.disableBorderSide(Rectangle.LEFT);
				d33.disableBorderSide(Rectangle.RIGHT);
				d33.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d44  	=	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d44.disableBorderSide(Rectangle.LEFT);
				d44.disableBorderSide(Rectangle.RIGHT);
				d44.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table11.addCell(d11);
				table11.addCell(d22);
				table11.addCell(d33);
				table11.addCell(d44);
				
				for (MultiModeVO multiModeVO : modeList) {
					PdfPCell  bed1		=	new PdfPCell(new Paragraph(multiModeVO.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed1.setBorder(PdfCell.NO_BORDER);
					bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(multiModeVO.getReceiptDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed2.setBorder(PdfCell.NO_BORDER);
					bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed3 		=	new PdfPCell(new Paragraph(multiModeVO.getMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed3.setBorder(PdfCell.NO_BORDER);
					bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(multiModeVO.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed4.setBorder(PdfCell.NO_BORDER);
					bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					totAmount = totAmount+multiModeVO.getAmount();
					table11.addCell(bed1);
					table11.addCell(bed2);
					table11.addCell(bed3);
					table11.addCell(bed4);
				}
				//Refund details
				if(bean.getLessRefund()>0){
					ArrayList<CreditNoteTbl> cList = util.tableDetails("CreditNoteTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId());
					if(cList!=null && cList.size()>0){
						for (CreditNoteTbl cBean : cList) {
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(cBean.getCreditNoteId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(cBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(cBean.getPayMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph("-"+df.format(cBean.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							totAmount = totAmount-cBean.getCreditNoteAmount();
							table11.addCell(bed1);
							table11.addCell(bed2);
							table11.addCell(bed3);
							table11.addCell(bed4);
						}
					}
				}
				document.add(table11);
				
				PdfPTable table111 = new PdfPTable(widths1);
				table111.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table111.setWidthPercentage(100);
				table111.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				PdfPCell  d111	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d111.disableBorderSide(Rectangle.LEFT);
				d111.disableBorderSide(Rectangle.RIGHT);
				d111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				
				PdfPCell  d222  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d222.disableBorderSide(Rectangle.LEFT);
				d222.disableBorderSide(Rectangle.RIGHT);
				d222.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				
				PdfPCell  d333 	=	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d333.disableBorderSide(Rectangle.LEFT);
				d333.disableBorderSide(Rectangle.RIGHT);
				d333.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				PdfPCell  d444  	=	new PdfPCell(new Paragraph(""+df.format(totAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d444.disableBorderSide(Rectangle.LEFT);
				d444.disableBorderSide(Rectangle.RIGHT);
				d444.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table111.addCell(d111);
				table111.addCell(d222);
				table111.addCell(d333);
				table111.addCell(d444);
				
				document.add(table111);
			}
			/* Receipt Details & Refund Details END */
			document.add(new Paragraph("\n"));
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail.pdf";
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
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP CO Payer Detail Bill
	/**
	 * @param bean
	 * @param request
	 */
	public void generateDetailedPrintForCoPayer(PatientMainMenuVO bean,HttpServletRequest request,String logoStatus){
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			boolean apprtnFlag=false;
			boolean gstFlag=false;
			byte[] barcode1;
            String barCodeConvert =null;
			int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			double billAmount   =   0.00;
			double balanceAmount=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
			}else{
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/"+random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(100);
			document.add(new Paragraph("\n"));
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        }else{
	        
	        	Image qrimgH;
		    	int dept=1525;
			    if(deptId2 == dept ) {    
			 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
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
				
				Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa13.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				n1M1.addElement(pa13);
				PdfPCell n11HHImg1 = new PdfPCell();
                n11HHImg1.setBorder(PdfPCell.NO_BORDER);
	            tableH.addCell(n11HHImg1);
	            document.add(tableH);
			    document.add(new Paragraph("\n"));
	        }
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode Id ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){
				PdfPCell p41 =	new PdfPCell(new  Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p42 =	new PdfPCell(new  Paragraph(""+bean.getPaymentMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p43 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p44 =	new PdfPCell(new  Paragraph( "",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p41.disableBorderSide(Rectangle.BOX);
				p42.disableBorderSide(Rectangle.BOX);
				p43.disableBorderSide(Rectangle.BOX);
				p44.disableBorderSide(Rectangle.BOX);
				table.addCell(p41);
				table.addCell(p42);
				table.addCell(p43);
				table.addCell(p44);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			boolean storeDisplay = false;
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForPatientApportion(bean.getEpisodeId());
			if(ht!=null && ht.size()>0){//If Payer Apportionment is done
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					if(groupId.toString().equals("166")){
						ArrayList<PatientPaymentApportionmentTbl> pharmacyList =	ht.get(groupId);
						Collections.sort(pharmacyList, new Comparator<PatientPaymentApportionmentTbl>() {
						    public int compare(PatientPaymentApportionmentTbl ep1, PatientPaymentApportionmentTbl ep2) {
						    	return ep1.getEpisodeServiceRenderedTbl().getGeneratedDate().compareTo(ep2.getEpisodeServiceRenderedTbl().getGeneratedDate());
						    }
						});
						int serCount=0;
						Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
						pharHt = util.getStoreWisePharmacyForPatientApportion(pharmacyList);
						Iterator it = pharHt.keySet().iterator();
						while(it.hasNext()){
							String storeDesc = it.next().toString();
							ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
							if(serCount==0){
								for(PharmacyVO vo:pharmacyStoreWiseList){
									//if(vo.getPatientContribution()>0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
									//}
									break;
								}
							}
							
							if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
								if(storeDesc!=null && !storeDesc.equals("")){
									storeDesc="pharmacy";
									if(storeDisplay) {
									storeDisplay = true;
									PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
									store.setColspan(6);
									store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									store.setBorder(PdfCell.NO_BORDER);
									table1.addCell(store);
									}
								}
								for(PharmacyVO vo:pharmacyStoreWiseList){
									if(vo.getPatientContribution()>0 || (vo.getPatientContribution()>=0 && vo.getIsNonPayer()==1)){
										
										PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed1.setBorder(PdfCell.NO_BORDER);
										bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed2.setBorder(PdfCell.NO_BORDER);
										bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed3.setBorder(PdfCell.NO_BORDER);
										bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed4.setBorder(PdfCell.NO_BORDER);
										bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed5.setBorder(PdfCell.NO_BORDER);
										bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getPatientContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed6.setBorder(PdfCell.NO_BORDER);
										bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										table1.addCell(bed1);
										table1.addCell(bed2);
										table1.addCell(bed3);
										table1.addCell(bed4);
										table1.addCell(bed5);
										table1.addCell(bed6);
										subTotal=subTotal+(vo.getPatientContribution());
									}
								}
							}
							
						}
					}else{
						ArrayList<PatientPaymentApportionmentTbl> serviceList				=	ht.get(groupId);
						Collections.sort(serviceList, new Comparator<PatientPaymentApportionmentTbl>() {
						    public int compare(PatientPaymentApportionmentTbl ep1, PatientPaymentApportionmentTbl ep2) {
						    	return ep1.getEpisodeServiceRenderedTbl().getGeneratedDate().compareTo(ep2.getEpisodeServiceRenderedTbl().getGeneratedDate());
						    }
						});
						int serCount=0;
						String genDate="";
						String serviceAlias="";
						String serviceCode="";
						for(PatientPaymentApportionmentTbl ep:serviceList){
							if(ep.getPatientContribution()>0 || (ep.getPatientContribution()>=0 && ep.getIsNonPayer()==1)){
								if(serCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									table1.addCell(matGroupHead);
									serCount++;
								}
								genDate="";
								serviceAlias="";
								serviceCode="";
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("LUXT000001")){
									genDate = "";
								}else if(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
									genDate = sdf1.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
								}
								
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
											serviceAlias	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
											serviceAlias	=	serviceAlias+","+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
										}
									}else{
										if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
											serviceAlias = ep.getEpisodeServiceRenderedTbl().getServiceAlias();
										}else{
											serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}
								}else{
									if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
										if(serviceAlias.equalsIgnoreCase("Bed charges")){
											serviceAlias = ep.getEpisodeServiceRenderedTbl().getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+serviceAlias;
										}
								}else{
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
								if(ep.getEpisodeServiceRenderedTbl().getServiceCode()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceCode().equals("")){
									serviceCode=ep.getEpisodeServiceRenderedTbl().getServiceCode();
								}
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getEpisodeServiceRenderedTbl().getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getPatientContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(ep.getPatientContribution());
							}
						}
					}
					if(subTotal>0){
						PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						subTot.setColspan(5);
						subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTotAmt.disableBorderSide(Rectangle.LEFT);
						subTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(subTot);
						table1.addCell(subTotAmt);
						billAmount=billAmount+subTotal;
						gstFlag=true;
					}
				}
			}else{//If Payer Apportionment is not done
				apprtnFlag = checkApportionmentStatusForCoPayerBill(bean.getEpisodeId());
				if(!apprtnFlag){
					LinkedHashMap<String,ArrayList> sht		=	util.getDetailsForIPPrint(bean.getEpisodeId());
					Iterator en			=	sht.keySet().iterator();
					while(en.hasNext()) {
						String groupId=en.next().toString();
						
						double subTotal=0.00;
						if(groupId.equalsIgnoreCase("116")){
							ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	sht.get(groupId);
							Collections.sort(bedPriceList, new Comparator<EpisodeServiceRenderedTbl>() {
							    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
							    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
							    }
							});
							ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
							emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
							ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
							ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
							ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
							othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
							for(EpisodeServiceRenderedTbl ep:bedPriceList){
								if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
									emgBedList.add(ep);
								}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
									ipBedList.add(ep);
								}else{
									othBedList.add(ep);
								}
							}
							int bedCount=0;
							for(EpisodeServiceRenderedTbl ep:emgBedList){
									if(bedCount==0){
										PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
										matGroupHead.setColspan(6);
										matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										table1.addCell(matGroupHead);
										matGroupHead.setBorder(PdfCell.NO_BORDER);
										bedCount++;
									}
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfPCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfPCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfPCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfPCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfPCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfPCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							}
							Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
							
							if(bean.getPayerGroupName().equalsIgnoreCase("SELF") ||  bean.getPayerGroupName().equalsIgnoreCase("CASH")){
								bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
							}else{
								bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
							}
							
							Iterator it=bedHt.keySet().iterator();
							while(it.hasNext()){
								if(bedCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PATIENT ROOMS".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									table1.addCell(matGroupHead);
									bedCount++;
								}
								ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
								for(BedChargesVO bedVO:bedList){
										PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed1.setBorder(PdfCell.NO_BORDER);
										bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
										PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed2.setBorder(PdfCell.NO_BORDER);
										bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
										PdfPCell  bed3 		=	new PdfPCell(new Paragraph(bedVO.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed3.setBorder(PdfCell.NO_BORDER);
										bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
										PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed4.setBorder(PdfCell.NO_BORDER);
										bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										PdfPCell  bed5  	=	new PdfPCell(new Paragraph(bedVO.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed5.setBorder(PdfCell.NO_BORDER);
										bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
										PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(bedVO.getQuantity()*bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed6.setBorder(PdfCell.NO_BORDER);
										bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										table1.addCell(bed1);
										table1.addCell(bed2);
										table1.addCell(bed3);
										table1.addCell(bed4);
										table1.addCell(bed5);
										table1.addCell(bed6);
										subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
								}
							}
							
							for(EpisodeServiceRenderedTbl ep:othBedList){
									if(bedCount==0){
										PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
										matGroupHead.setColspan(6);
										matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										table1.addCell(matGroupHead);
										matGroupHead.setBorder(PdfCell.NO_BORDER);
										bedCount++;
									}
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfPCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfPCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfPCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfPCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfPCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfPCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							}
							
						}else if(groupId.equalsIgnoreCase("166")){
							ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	sht.get(groupId);
							Collections.sort(pharmacyList, new Comparator<EpisodeServiceRenderedTbl>() {
							    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
							    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
							    }
							});
							int serCount=0;
							Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
							pharHt = util.getStoreWisePharmacy(pharmacyList);
							Iterator it = pharHt.keySet().iterator();
							while(it.hasNext()){
								String storeDesc = it.next().toString();
								if(serCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									table1.addCell(matGroupHead);
									serCount++;
								}
								ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
								if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
									if(storeDesc!=null && !storeDesc.equals("") && !storeDisplay){
										PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
										store.setColspan(6);
										store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										store.setBorder(PdfCell.NO_BORDER);
										table1.addCell(store);
									}
									for(PharmacyVO vo:pharmacyStoreWiseList){
											PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed1.setBorder(PdfCell.NO_BORDER);
											bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
											PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed2.setBorder(PdfCell.NO_BORDER);
											bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed3.setBorder(PdfCell.NO_BORDER);
											bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed4.setBorder(PdfCell.NO_BORDER);
											bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
											PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed5.setBorder(PdfCell.NO_BORDER);
											bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
											PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getQuantity()*vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
											bed6.setBorder(PdfCell.NO_BORDER);
											bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
											table1.addCell(bed1);
											table1.addCell(bed2);
											table1.addCell(bed3);
											table1.addCell(bed4);
											table1.addCell(bed5);
											table1.addCell(bed6);
											subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
									}
								}
							}
						}else{
							ArrayList<EpisodeServiceRenderedTbl> serviceList				=	sht.get(groupId);
							Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
							    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
							    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
							    }
							});
							int serCount=0;
							for(EpisodeServiceRenderedTbl ep:serviceList){
									if(serCount==0){
										PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
										matGroupHead.setColspan(6);
										matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										matGroupHead.setBorder(PdfCell.NO_BORDER);
										table1.addCell(matGroupHead);
										serCount++;
									}
									String genDate="";
									String serviceAlias="";
									String serviceCode="";
									if(ep.getGeneratedDate()!=null){
										genDate=sdf1.format(ep.getGeneratedDate());
									}
									if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
										if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
											if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
												serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
											}
											if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
												serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
											}
											if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
												serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
											}
											if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
												serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
											}
											if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
												serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
											}
										}else{
											if(ep.getServiceAlias()!=null){
												serviceAlias=ep.getServiceAlias();
											}else{
												serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
											}
										}
									}else{
										if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
											serviceAlias=ep.getServiceAlias();
										}else{
											serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}
									if(ep.getServiceCode()!=null){
										serviceCode=ep.getServiceCode();
									}
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
							}
						}
						if(subTotal>0){
							PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							subTot.setColspan(5);
							subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							subTot.setBorder(PdfCell.NO_BORDER);
							PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							subTotAmt.disableBorderSide(Rectangle.LEFT);
							subTotAmt.disableBorderSide(Rectangle.RIGHT);
							table1.addCell(subTot);
							table1.addCell(subTotAmt);
							billAmount=billAmount+subTotal;
							gstFlag=true;
						}
					}//hash table 
					
					}//Apprtion Flag
			}
			
			document.add(table1);
			//GST start here
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			
				ArrayList finalList = new ArrayList();
				ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
				
				finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
				Iterator serIt	=	finalList.iterator();
					while (serIt.hasNext()) {
						EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
						PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

						if(patientPayAppMain!=null && !patientPayAppMain.equals("") && patientPayAppMain.size()>0){
						PatientPaymentApportionmentTbl patientPayApp=(PatientPaymentApportionmentTbl)util.getObject("PatientPaymentApportionmentTbl", "episodeServiceRenderedTbl.serviceRenderedId", type.getServiceRenderedId().toString(), 0, 0);
						if(patientPayApp!=null && !patientPayApp.equals("") && patientPayApp.getPatientContribution()>0.0 && gstFlag){
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
									&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
											type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								cgst=cgst+type1.getCgstPercentage();
								sgst=sgst+type1.getSgstPercentage();
								gst=cgst+sgst;
							}
						}
					}else{
						if(gstFlag){
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
									&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
											type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								cgst=cgst+type1.getCgstPercentage();
								sgst=sgst+type1.getSgstPercentage();
								gst=cgst+sgst;
							}
						}
					}
				}
			document.add(new Paragraph("___________________________________________________________________________"));
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			if(cgst!=0.00 && cgst>0.00 && sgst!=0.00 && sgst>0.00){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("ON BED CHARGES ABOVE RS 5000/-",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("CGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atC  =new PdfPCell(new Paragraph(""+df.format(cgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atC.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atC.disableBorderSide(Rectangle.BOX);
				table2.addCell(atC);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("OTHER THAN ICU BED (HSN CODE: 94029010)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atS  =new PdfPCell(new Paragraph(""+df.format(sgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atS.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atS.disableBorderSide(Rectangle.BOX);
				table2.addCell(atS);
			}
			
			if(bean.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(billAmount-bean.getDiscAmount()+gst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			if(bean.getLessRefund()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at5.disableBorderSide(Rectangle.BOX);
				table2.addCell(at5);
			}
			
			balanceAmount	=	(billAmount+bean.getLessRefund()+gst)-(bean.getAmtReceived()+bean.getDiscAmount());	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			/*  start of Receipt Payments by saipriya */
			if(bean.getAmtReceived()>0){
				/* Receipt Details Start */
				ArrayList<MultiModeVO> modeList = getReceiptDetails(bean.getEpisodeId());
				double totAmount = 0;
				if(modeList!=null && modeList.size()>0){
					
					Paragraph para1 =new  Paragraph("Receipt / Payment Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					para1.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para1);
					document.add(new Paragraph("\n"));
					float[] widths1 = {0.13f,0.13f,0.13f,0.13f};
					 
					PdfPTable table11 = new PdfPTable(widths1);
					table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table11.setWidthPercentage(100);
					table11.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
					PdfPCell  d11	=	new PdfPCell(new Paragraph("Receipt No.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d11.disableBorderSide(Rectangle.LEFT);
					d11.disableBorderSide(Rectangle.RIGHT);
					d11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  d22  	=	new PdfPCell(new Paragraph("Receipt Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d22.disableBorderSide(Rectangle.LEFT);
					d22.disableBorderSide(Rectangle.RIGHT);
					d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  d33 	=	new PdfPCell(new Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d33.disableBorderSide(Rectangle.LEFT);
					d33.disableBorderSide(Rectangle.RIGHT);
					d33.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  d44  	=	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d44.disableBorderSide(Rectangle.LEFT);
					d44.disableBorderSide(Rectangle.RIGHT);
					d44.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					
					table11.addCell(d11);
					table11.addCell(d22);
					table11.addCell(d33);
					table11.addCell(d44);
					
					for (MultiModeVO multiModeVO : modeList) {
						PdfPCell  bed1		=	new PdfPCell(new Paragraph(multiModeVO.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						bed1.setBorder(PdfCell.NO_BORDER);
						bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(multiModeVO.getReceiptDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						bed2.setBorder(PdfCell.NO_BORDER);
						bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  bed3 		=	new PdfPCell(new Paragraph(multiModeVO.getMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						bed3.setBorder(PdfCell.NO_BORDER);
						bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(multiModeVO.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						bed4.setBorder(PdfCell.NO_BORDER);
						bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						totAmount = totAmount+multiModeVO.getAmount();
						table11.addCell(bed1);
						table11.addCell(bed2);
						table11.addCell(bed3);
						table11.addCell(bed4);
					}
					//Refund details
					if(bean.getLessRefund()>0){
						ArrayList<CreditNoteTbl> cList = util.tableDetails("CreditNoteTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId());
						if(cList!=null && cList.size()>0){
							for (CreditNoteTbl cBean : cList) {
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(cBean.getCreditNoteId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(cBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(cBean.getPayMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph("-"+df.format(cBean.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								totAmount = totAmount-cBean.getCreditNoteAmount();
								table11.addCell(bed1);
								table11.addCell(bed2);
								table11.addCell(bed3);
								table11.addCell(bed4);
							}
						}
					}
					document.add(table11);
					
					PdfPTable table111 = new PdfPTable(widths1);
					table111.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table111.setWidthPercentage(100);
					table111.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
					PdfPCell  d111	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d111.disableBorderSide(Rectangle.LEFT);
					d111.disableBorderSide(Rectangle.RIGHT);
					d111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
					PdfPCell  d222  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d222.disableBorderSide(Rectangle.LEFT);
					d222.disableBorderSide(Rectangle.RIGHT);
					d222.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
					PdfPCell  d333 	=	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d333.disableBorderSide(Rectangle.LEFT);
					d333.disableBorderSide(Rectangle.RIGHT);
					d333.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					
					PdfPCell  d444  	=	new PdfPCell(new Paragraph(""+df.format(totAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					d444.disableBorderSide(Rectangle.LEFT);
					d444.disableBorderSide(Rectangle.RIGHT);
					d444.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					
					table111.addCell(d111);
					table111.addCell(d222);
					table111.addCell(d333);
					table111.addCell(d444);
					
					document.add(table111);
				}
				/* Receipt Details & Refund Details END */
			}
			/* Receipt Details  END */
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user1.getEmpDetailsTbl().getEmpCode();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getFirstName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(": "+prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(" "+bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String EmpCode = "";
			if(user!=null){
			EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				EmpCode				=	EmpCode+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PRINTED BY  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(": "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("PRINTED DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(" "+sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/"+random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerDetail.pdf";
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
			String detailedPdfPrint = random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerDetail";
			request.setAttribute("detailedPdfPrint", detailedPdfPrint);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//added method for generateDischargeCumBreakUpBill
	//added by uday
	public void generateDischargeCumBreakUpBill(PatientMainMenuVO pbean, String patientId, String episodeId, String billNo, ArrayList breakUpList, Double depositAmount ,HttpServletRequest request){
		
		try{
			String billId			=	billNo;
			Session hb_session 		= 	HibernateUtil.getSessionFactory().openSession();
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());
			String payerName		=	"";
			String patientName		=	"";
			String wardNo			=	"";
			String admDate 			= 	"";
			String discDate 		= 	"";
			String doctorName		=	"";
			String ageGender		=	"";
			String mainHeadDesc 	= 	"";
			String alias 			=	"";
			String bedName 			= 	"";
			Double price			=	0.00;
			Double totalBillPrice 	= 	0.00;
			Double payingAmount 	= 	0.00;
			Double discountAmount	= 	0.00;
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			ArrayList mainList 		= 	new ArrayList();
			ArrayList<String> alist = 	new ArrayList();
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=pbean.getDischargeBy();
			}
			
			if(depositAmount != null && !depositAmount.equals("")){
				
			}
			
			billId	=	billNo;
			String billHeadName = "BREAKUP";
			payerName = util.getPatientPayerType(patientId , episodeId);
			
			PatientDetailsTbl	pat	=	new PatientDetailsTbl();
			EpisodeDetailsTbl epi   =   new EpisodeDetailsTbl();
			
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			if(epi!=null){
				pat = epi.getPatientDetailsTbl();
			}
			if(epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		=		epi.getMasterReferralSourceTbl().getReferralSourceDesc();
				
			}
			if(epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor()		;
			}
			patientName =  util.getPatientFullName(pat);
			try{
				bedName = (String)hb_session.createQuery("select m.bedName from MasterBedTbl m where m.bedId in (select bb.masterBedTbl.bedId from BookBedTbl bb where bb.patientDetailsTbl.patientId='"+patientId+"' and bb.episodeDetailsTbl.episodeId='"+episodeId+"')").uniqueResult();
			}catch(Exception e){
				e.printStackTrace();//added
				util.printStackTraceMessage(e);
				log.error(e);
				hb_session.getTransaction().rollback();
			}finally{
				if(hb_session.isOpen()){hb_session.close();}
			}
			
			if(bedName!=null && !bedName.equals("")){
				wardNo = bedName;
			}
			if(epi.getGeneratedTime()!=null){
				admDate = sdf.format(epi.getGeneratedTime());
			}
			if(pat.getDob()!=null){
				ageGender			=	util.convertDatetoAge(sdf.format(pat.getDob()));
			}
			if(epi!=null){
				doctorName = util.getDoctorFullName(epi.getEmpDetailsTbl());
				
			}	
			
			long serverTime 						=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 				=	new java.util.Date(serverTime);
			discDate = sdf.format(resultdate);
			
			Hashtable<String, ArrayList<String>> ht = mainAndSubGroupWise(breakUpList);
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+patientId+""+episodeId+"DischargeAndBreakUpBill.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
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
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph("CIN:"+util.getCinNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			
			Paragraph pForm			=	new Paragraph(billHeadName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.UNDERLINE,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widths={0.10f,0.50f,0.10f,0.50f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			
			PdfPCell a1 =	new PdfPCell(new Paragraph("MR No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a3 =	new PdfPCell(new Paragraph("Inv No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+billId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a5 =	new PdfPCell(new Paragraph("IP No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a6 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a7 =	new PdfPCell(new Paragraph("Ward No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a8 =	new PdfPCell(new Paragraph(""+wardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a9 =	new PdfPCell(new Paragraph("Name:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a10 =	new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a11 =	new PdfPCell(new Paragraph("Adm Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a12 =	new PdfPCell(new Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a13 =	new PdfPCell(new Paragraph("Age/Sex:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a14 =	new PdfPCell(new Paragraph(""+ageGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a15 =	new PdfPCell(new Paragraph("Disc Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a16 =	new PdfPCell(new Paragraph(""+discDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a17 =	new PdfPCell(new Paragraph("Doctor:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a18 =	new PdfPCell(new Paragraph(""+doctorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			PdfPCell a19 =	new PdfPCell(new Paragraph("Category:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a20 =	new PdfPCell(new Paragraph(""+payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			a7.disableBorderSide(Rectangle.BOX);
			a8.disableBorderSide(Rectangle.BOX);
			a9.disableBorderSide(Rectangle.BOX);
			a10.disableBorderSide(Rectangle.BOX);
			a11.disableBorderSide(Rectangle.BOX);
			a12.disableBorderSide(Rectangle.BOX);
			a13.disableBorderSide(Rectangle.BOX);
			a14.disableBorderSide(Rectangle.BOX);
			a15.disableBorderSide(Rectangle.BOX);
			a16.disableBorderSide(Rectangle.BOX);
			a17.disableBorderSide(Rectangle.BOX);
			a18.disableBorderSide(Rectangle.BOX);
			a19.disableBorderSide(Rectangle.BOX);
			a20.disableBorderSide(Rectangle.BOX);
			
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			table.addCell(a7);
			table.addCell(a8);
			table.addCell(a9);
			table.addCell(a10);
			table.addCell(a11);
			table.addCell(a12);
			table.addCell(a13);
			table.addCell(a14);
			table.addCell(a15);
			table.addCell(a16);
			table.addCell(a17);
			table.addCell(a18);
			table.addCell(a19);
			table.addCell(a20);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR	=	{0.25f,0.35f,0.08f,0.15f,0.15f,0.20f,0.15f,0.25f};
			PdfPTable table1 	= 	new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			PdfPCell h1 =	new PdfPCell(new Paragraph("Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h2 =	new PdfPCell(new Paragraph("Description" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h3 =	new PdfPCell(new Paragraph("Code" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h4 =	new PdfPCell(new Paragraph("Days/Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h5 =	new PdfPCell(new Paragraph("Unit Rate" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h6 =	new PdfPCell(new Paragraph("Service Amt" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h7 =	new PdfPCell(new Paragraph(wardNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h8 =	new PdfPCell(new Paragraph("Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			h1.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h3.disableBorderSide(Rectangle.BOX);
			h4.disableBorderSide(Rectangle.BOX);
			h5.disableBorderSide(Rectangle.BOX);
			h6.disableBorderSide(Rectangle.BOX);
			h7.disableBorderSide(Rectangle.BOX);
			h8.disableBorderSide(Rectangle.BOX);
			table1.addCell(h1);
			table1.addCell(h2);
			table1.addCell(h3);
			table1.addCell(h4);
			table1.addCell(h5);
			table1.addCell(h6);
			table1.addCell(h7);
			table1.addCell(h8);
			document.add(table1);
			
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			PdfPTable table11 = new PdfPTable(widthsDR);
			table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table11.setWidthPercentage(100);
			
			//code for retriving hashTable
			if(ht!= null && !ht.equals("")){
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()){
					mainHeadDesc = en.next().toString();
					if(!mainList.contains(mainHeadDesc)){
						
						PdfPCell  p11 =  new PdfPCell(new Paragraph(""+mainHeadDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
						PdfPCell  p12  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p13  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p14  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p15  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p16  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p17  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell  p18  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						
						p11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						p12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						p13.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						p14.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						p15.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						p16.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						p17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						p18.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						
						p11.disableBorderSide(Rectangle.BOX);
						p12.disableBorderSide(Rectangle.BOX);
						p13.disableBorderSide(Rectangle.BOX);
						p13.disableBorderSide(Rectangle.BOX);
						p14.disableBorderSide(Rectangle.BOX);
						p15.disableBorderSide(Rectangle.BOX);
						p16.disableBorderSide(Rectangle.BOX);
						p17.disableBorderSide(Rectangle.BOX);
						p18.disableBorderSide(Rectangle.BOX);
						
						table11.addCell(p11);
						table11.addCell(p12);
						table11.addCell(p13);
						table11.addCell(p14);
						table11.addCell(p15);
						table11.addCell(p16);
						table11.addCell(p17);
						table11.addCell(p18);
						
						mainList.add(mainHeadDesc);
					}
					alist = ht.get(mainHeadDesc);
					totalBillPrice = 0.00;
					if(alist!= null && alist.size()>0){
					for(int i=0;i<alist.size();i++){
						String strToken= alist.get(i);
						String args[] = strToken.split("&&");
						alias = args[0].toString();
						price = Double.parseDouble(args[1].toString());
						discountAmount = Double.parseDouble(args[2].toString());
						payingAmount = price - discountAmount; 
						totalBillPrice = totalBillPrice + payingAmount;
						
						PdfPCell  l11  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//date
						PdfPCell  l12  = new PdfPCell(new Paragraph(""+alias,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//alias
						PdfPCell  l13  = new PdfPCell(new Paragraph("-",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//code
						PdfPCell  l14  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//days/qty
						PdfPCell  l15  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//unit rate
						PdfPCell  l16  = new PdfPCell(new Paragraph(""+df.format(price),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//service amt
						PdfPCell  l17  = new PdfPCell(new Paragraph(""+df.format(discountAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//ward
						PdfPCell  l18  = new PdfPCell(new Paragraph(""+df.format(payingAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));//Amount
						
						l11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						l12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						l13.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						l14.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						l15.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						l16.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						l17.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						l18.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
						
						l11.disableBorderSide(Rectangle.BOX);
						l12.disableBorderSide(Rectangle.BOX);
						l13.disableBorderSide(Rectangle.BOX);
						l13.disableBorderSide(Rectangle.BOX);
						l14.disableBorderSide(Rectangle.BOX);
						l15.disableBorderSide(Rectangle.BOX);
						l16.disableBorderSide(Rectangle.BOX);
						l17.disableBorderSide(Rectangle.BOX);
						l18.disableBorderSide(Rectangle.BOX);
						
						table11.addCell(l11);
						table11.addCell(l12);
						table11.addCell(l13);
						table11.addCell(l14);
						table11.addCell(l15);
						table11.addCell(l16);
						table11.addCell(l17);
						table11.addCell(l18);
						
					}
					}
					document.add(table11);
					//for total amount
					//table for totalAmount with all columns empty
					PdfPTable tableA 	= 	new PdfPTable(widthsDR);
					tableA.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					tableA.setWidthPercentage(100);
					PdfPCell  p1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p2  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p3  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p4  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p5  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p6  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p7  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					PdfPCell  p8  = new PdfPCell(new Paragraph(""+df.format(totalBillPrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));//Amount
					
					p1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					p2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					p3.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
					p4.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
					p5.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
					p6.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
					p7.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					p8.setHorizontalAlignment(PdfPCell.ALIGN_MIDDLE);
					
					p1.disableBorderSide(Rectangle.BOX);
					p2.disableBorderSide(Rectangle.BOX);
					p3.disableBorderSide(Rectangle.BOX);
					p4.disableBorderSide(Rectangle.BOX);
					p5.disableBorderSide(Rectangle.BOX);
					p6.disableBorderSide(Rectangle.BOX);
					p7.disableBorderSide(Rectangle.BOX);
					p8.disableBorderSide(Rectangle.BOX);
					
					tableA.addCell(p1);
					tableA.addCell(p2);
					tableA.addCell(p3);
					tableA.addCell(p4);
					tableA.addCell(p5);
					tableA.addCell(p6);
					tableA.addCell(p7);
					tableA.addCell(p8);
					
					document.add(new Paragraph("\n"));
					document.add(tableA);
				}
				
				document.add(new Paragraph("_________________________________________________________________________"));
			}
			
			document.close();
			request.setAttribute("dischargeBreakUpBillPdf", "Payment"+patientId+""+episodeId+"DischargeAndBreakUpBill");
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//added
		public Object getPatientDetails(String tblName,String columnName,String id) {		
			Object obj          		=   null;
			Session session 			= 	null;
			try {
				session  				=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
				if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
					queryBuf.append(" where c."+columnName+"='"+id+"'");
				}
				String hqlQuery 		= 	queryBuf.toString();
				obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();//added
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
			return obj;
		}
		
	public void generateCashBreakUpBill(PatientMainMenuVO pbean, String patientId, String episodeId, String billNo, ArrayList breakList, Double depositAmount ,HttpServletRequest request){
		
		String billId	=	"";
		try{
			Session hb_session 					= 	HibernateUtil.getSessionFactory().openSession();
			
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());
			String payerName		=	"";
			String consultingDr     =   "";
			String wardNo           =   "";
			String admDate 			= 	"";
			String discDate 		= 	"";
			String mainHead 		= 	"";
			String subHead			=	"";
			String age              =   "";
			String gender           =   "";
			String bedName 			= 	"";
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			Double price			=	0.00;
			Double totalBillPrice 	= 	0.00;
			Double payingAmount 	= 	0.00;
			ArrayList mainList 		= 	new ArrayList();
			Double amountDeposited 	= 	0.00;
			PatientDetailsTbl	pat	=	new PatientDetailsTbl();
			EpisodeDetailsTbl epi   =   new EpisodeDetailsTbl();
			
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", patientId);
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			
			try{
				bedName = (String)hb_session.createQuery("select m.bedName from MasterBedTbl m where m.bedId in (select bb.masterBedTbl.bedId from BookBedTbl bb where bb.patientDetailsTbl.patientId='"+patientId+"' and bb.episodeDetailsTbl.episodeId='"+episodeId+"')").uniqueResult();
			}catch(Exception e){
				e.printStackTrace();//added
				util.printStackTraceMessage(e);
				log.error(e);
				hb_session.getTransaction().rollback();
			}finally{
				if(hb_session.isOpen()){hb_session.close();}
			}
			
			String fullName = util.getPatientFullName(pat);
			
			long serverTime 						=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 				=	new java.util.Date(serverTime);
			
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
				prepareBy=pbean.getDischargeBy();
			}
			if(bedName!= null && !bedName.equals("")){
				wardNo = bedName;
			}
			if(epi.getGeneratedTime()!=null){
				admDate = sdf.format(epi.getGeneratedTime());
			}
			if(pat.getDob()!=null){
				age			=	util.convertDatetoAge(sdf.format(pat.getDob()));
			}
			if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
					gender			=		pat.getMasterGenderTbl().getGenderDesc();
			}
			if(epi!=null){
				consultingDr = util.getDoctorFullName(epi.getEmpDetailsTbl());
				
			}	
			if(epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		=		epi.getMasterReferralSourceTbl().getReferralSourceDesc();
				
			}
			if(epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor()		;
			}
			discDate = sdf.format(resultdate);
			if(depositAmount != null && !depositAmount.equals("")){
				amountDeposited	=	depositAmount;
				
			}
			
			billId	=	billNo;
			String billHeadName = "";
			payerName = util.getPatientPayerType(patientId , episodeId);
			billHeadName = "DISCHARGE BILL";
			
			// Header start
			
			float[] hwidths={1f};
	        PdfPTable htable = new PdfPTable(hwidths);
	        htable.getDefaultCell().setBorder(0);
	        htable.getDefaultCell().setBorderWidth(0f);
	        htable.setWidthPercentage(100);
	        
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+patientId+""+episodeId+"DischargeBill.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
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
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph("CIN:"+util.getCinNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		    
			Paragraph pForm			=	new Paragraph(billHeadName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.UNDERLINE,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("___________________________________________________________________________________"));
			
			float[] widths={0.10f,0.30f,0.10f,0.10f,0.10f,0.15f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("MR No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a5 =	new PdfPCell(new Paragraph("Inv No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a6 =	new PdfPCell(new  Paragraph(""+billId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			table.addCell(a5);
			table.addCell(a6);
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("IP No:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  b5 =	new PdfPCell(new  Paragraph("Ward No:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  b6 =	new PdfPCell(new  Paragraph(""+wardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			table.addCell(b5);
			table.addCell(b6);
			
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph(""+fullName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  c5 =	new PdfPCell(new  Paragraph("Adm Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  c6 =	new PdfPCell(new  Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			c5.disableBorderSide(Rectangle.BOX);
			c6.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			table.addCell(c5);
			table.addCell(c6);
			
			PdfPCell d1 =	new PdfPCell(new  Paragraph("Age/Gender:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell d5 =	new PdfPCell(new  Paragraph("Disc Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell d6 =	new PdfPCell(new  Paragraph(""+discDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			d5.disableBorderSide(Rectangle.BOX);
			d6.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			table.addCell(d5);
			table.addCell(d6);
			
			PdfPCell e1 =	new PdfPCell(new  Paragraph("Doctor:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new  Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell e3 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell e4 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell e5 =	new PdfPCell(new  Paragraph("Category:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell e6 =	new PdfPCell(new  Paragraph(""+payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
			e1.disableBorderSide(Rectangle.BOX);
			e2.disableBorderSide(Rectangle.BOX);
			e3.disableBorderSide(Rectangle.BOX);
			e4.disableBorderSide(Rectangle.BOX);
			e5.disableBorderSide(Rectangle.BOX);
			e6.disableBorderSide(Rectangle.BOX);
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			table.addCell(e5);
			table.addCell(e6);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			
			document.add(new Paragraph("___________________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR	=	{0.80f,0.10f,0.10f};
			PdfPTable table1 	= 	new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			PdfPCell h1 =	new PdfPCell(new Paragraph("Description" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h2 =	new PdfPCell(new Paragraph("Gross Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h3 =	new PdfPCell(new Paragraph("Net Amount" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			h1.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h3.disableBorderSide(Rectangle.BOX);
			table1.addCell(h1);
			table1.addCell(h2);
			table1.addCell(h3);
			document.add(table1);
			
			PdfPCell p1	=	new PdfPCell(table1);
			p1.setPadding(0);
			p1.setBorderWidth(1f);
			p1.setLeading(0f, 0f);
			htable.addCell(p1);
			
			htable.setHeaderRows(1);
			document.add(htable);
			
			document.add(new Paragraph("\n"));
			PdfPTable table11 = new PdfPTable(widthsDR);
			table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table11.setWidthPercentage(100);
			
			if(breakList != null && breakList.size()>0){
				Iterator itr = breakList.iterator();
				while(itr.hasNext()){
					Object obj[] = (Object[])itr.next();
					mainHead = obj[0].toString();
					subHead = obj[1].toString();
					price =	Double.parseDouble(obj[2].toString());
					totalBillPrice = totalBillPrice + price;
					
					if(!mainList.contains(mainHead)){
						//add main Bill head name
						PdfPCell  l11  = new PdfPCell(new Paragraph(""+mainHead,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  l12  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l13  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						l12.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l13.disableBorderSide(Rectangle.BOX);
						l12.disableBorderSide(Rectangle.BOX);
						l11.disableBorderSide(Rectangle.BOX);
						table11.addCell(l11);
						table11.addCell(l12);
						table11.addCell(l13);
						mainList.add(mainHead);
					}
					//add subHead and total price
					PdfPCell  l1  =	new PdfPCell(new Paragraph(""+subHead,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =	new PdfPCell(new Paragraph(""+df.format(price),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =	new PdfPCell(new Paragraph(""+df.format(price),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					l2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l1.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l3.disableBorderSide(Rectangle.BOX);
					table11.addCell(l1);
					table11.addCell(l2);
					table11.addCell(l3);
				}
				
				document.add(table11);
				document.add(new Paragraph("\n"));
			}
			if(totalBillPrice  > amountDeposited){
				payingAmount = Math.abs(amountDeposited - totalBillPrice);
			}else if(amountDeposited > totalBillPrice){
				payingAmount = 0.00;
			}else{
				payingAmount = totalBillPrice;
			}
			float[] tableDef = {0.60f,0.15f,0.15f};
			PdfPTable tableA1 = new PdfPTable(tableDef);
			tableA1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tableA1.setWidthPercentage(100);
			
			PdfPCell  A1  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  A2  =	new PdfPCell(new Paragraph(""+df.format(totalBillPrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  A3  =	new PdfPCell(new Paragraph(""+df.format(totalBillPrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			A1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			A2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			A3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			A3.setBorder(Rectangle.TOP);
			A2.setBorder(Rectangle.TOP);
			A1.disableBorderSide(Rectangle.BOX);
			tableA1.addCell(A1);
			tableA1.addCell(A2);
			tableA1.addCell(A3);
			document.add(tableA1);
			document.add(new Paragraph("\n"));
			
			float[] tableDef1 = {0.15f,0.15f,0.10f,0.15f,0.15f,0.15f};
			PdfPTable tableB1 = new PdfPTable(tableDef1);
			tableB1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tableB1.setWidthPercentage(100);
			
			PdfPCell  B1  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  B2  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  B3  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  B4  =	new PdfPCell(new Paragraph("Deposit",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  B5  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  B6  =	new PdfPCell(new Paragraph(""+df.format(amountDeposited),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			B1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			B2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			B3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			B4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			B5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			B6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			B6.setBorder(Rectangle.BOTTOM);
			B5.disableBorderSide(Rectangle.BOX);
			B4.disableBorderSide(Rectangle.BOX);
			B3.disableBorderSide(Rectangle.BOX);
			B2.disableBorderSide(Rectangle.BOX);
			B1.disableBorderSide(Rectangle.BOX);
			tableB1.addCell(B1);
			tableB1.addCell(B2);
			tableB1.addCell(B3);
			tableB1.addCell(B4);
			tableB1.addCell(B5);
			tableB1.addCell(B6);
			
			PdfPCell  C1  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  C2  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  C3  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  C4  =	new PdfPCell(new Paragraph("Amount To Be Paid",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  C5  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  C6  =	new PdfPCell(new Paragraph(""+df.format(payingAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			C1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			C2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			C3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			C4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			C5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			C6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			C6.setBorder(Rectangle.BOTTOM);
			C5.disableBorderSide(Rectangle.BOX);
			C4.disableBorderSide(Rectangle.BOX);
			C3.disableBorderSide(Rectangle.BOX);
			C2.disableBorderSide(Rectangle.BOX);
			C1.disableBorderSide(Rectangle.BOX);
			tableB1.addCell(C1);
			tableB1.addCell(C2);
			tableB1.addCell(C3);
			tableB1.addCell(C4);
			tableB1.addCell(C5);
			tableB1.addCell(C6);
			
			document.add(tableB1);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] hwidthss={1f};// Setting footer
	        PdfPTable htable9 = new PdfPTable(hwidthss);
	        htable9.getDefaultCell().setBorder(0);
	        htable9.getDefaultCell().setBorderWidth(0f);
	        htable9.setWidthPercentage(100);

	        float[] tableDef2 = {0.20f,0.20f,0.20f,0.5f,0.5f,0.25f};
			PdfPTable tableB2 = new PdfPTable(tableDef2);
			tableB2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tableB2.setWidthPercentage(100);
			
			PdfPCell  x1  =	new PdfPCell(new Paragraph("Prepared By",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  x2  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  x3  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  x4  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  x5  =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  x6  =	new PdfPCell(new Paragraph("Asst. / Billing Manager",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			x1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			x2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			x3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			x4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			x5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			x6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			x6.disableBorderSide(Rectangle.BOX);
			x5.disableBorderSide(Rectangle.BOX);
			x4.disableBorderSide(Rectangle.BOX);
			x3.disableBorderSide(Rectangle.BOX);
			x2.disableBorderSide(Rectangle.BOX);
			x1.disableBorderSide(Rectangle.BOX);
			tableB2.addCell(x1);
			tableB2.addCell(x2);
			tableB2.addCell(x3);
			tableB2.addCell(x4);
			tableB2.addCell(x5);
			tableB2.addCell(x6);
			document.add(tableB2);
			
			float[] wg	=	{1f};
			PdfPTable gg 		= 	new PdfPTable(wg);
			gg.setWidthPercentage(100);
			PdfPCell sg = new PdfPCell(new Paragraph("WISHING YOU A QUICK RECOVERY",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.disableBorderSide(Rectangle.BOX);	
			gg.addCell(sg);
			document.add(gg);
			
			htable9.setFooterRows(1);
			document.add(htable9);
			document.close();   // Setting footer
			
			request.setAttribute("dischargeBillPdf", "Payment"+patientId+""+episodeId+"DischargeBill");
			}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
		
	//added by uday
	public Hashtable<String, ArrayList<String>> mainAndSubGroupWise(ArrayList list){
		
		Hashtable<String, ArrayList<String>> ht  = new  Hashtable<String,ArrayList<String>>();
		try{
			
			if(list!= null && list.size()>0){
				Iterator itr = list.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[])itr.next();
						if(obj[5]!= null && obj[4]!= null){
							if(ht.containsKey(obj[5].toString())){
								ArrayList<String> al = ht.get(obj[5].toString());
								al.add(obj[1].toString()+"&&"+obj[6].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
								ht.put(obj[5].toString(), al);
							}else{
								ArrayList al =  new ArrayList<String>();
								al.add(obj[1].toString()+"&&"+obj[6].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
								ht.put(obj[5].toString(),al);
							}
						}
				}
			}		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	//IP Payer Submission Bill
	/**
	 * @param bean
	 * @param request
	 */
	//sagar1
	public void generateDetailedPrintForPayerSubmission(PatientMainMenuVO bean,HttpServletRequest request,String logoStatus){
		
		try{
			
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			String discPer 			= 	"";
			byte[] barcode1;
            String barCodeConvert =null;
			String EmpCode   = "";
	        int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			double totAmt           =   0;
			boolean gstFlag=false;
			
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			String 	receiptId	=	"";
			String encType					=	"";
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "payer");
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerSubmission.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
               PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
               tableBar2.disableBorderSide(Rectangle.BOX);
  				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
  				tableBar2.setPaddingTop(0);
  				tableBar2.setPaddingRight(60);
  				tableBar.addCell(tableBar2);
               }
              //barcode end here
			document.add(new Paragraph("\n"));
	        
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        }else{
	        	
	        	Image qrimgH;
		    	int dept=1525;
			    if(deptId2 == dept ) {    
			 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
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
				
				Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa13.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				//n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				n1M1.addElement(pa13);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
                n11HHImg1.setBorder(PdfPCell.NO_BORDER);
	            tableH.addCell(n11HHImg1);
	            document.add(tableH);
			    document.add(new Paragraph("\n"));
	        }
	        
			Paragraph pForm	;
			if(receiptId!=null && !receiptId.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				pForm			=	new Paragraph(encType+" BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode Id ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			PdfPCell  p51 =	new PdfPCell(new  Paragraph("Pan No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p61 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p71 =	new PdfPCell(new  Paragraph("ServiceTax No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p81 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p51.disableBorderSide(Rectangle.BOX);
			p61.disableBorderSide(Rectangle.BOX);
			p71.disableBorderSide(Rectangle.BOX);
			p81.disableBorderSide(Rectangle.BOX);
			table.addCell(p51);
			table.addCell(p61);
			table.addCell(p71);
			table.addCell(p81);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){
				PdfPCell p41 =	new PdfPCell(new  Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p42 =	new PdfPCell(new  Paragraph(""+bean.getPaymentMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p43 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p44 =	new PdfPCell(new  Paragraph( "",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p41.disableBorderSide(Rectangle.BOX);
				p42.disableBorderSide(Rectangle.BOX);
				p43.disableBorderSide(Rectangle.BOX);
				p44.disableBorderSide(Rectangle.BOX);
				table.addCell(p41);
				table.addCell(p42);
				table.addCell(p43);
				table.addCell(p44);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.65f,0.20f,0.12f,0.20f,0.18f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			//added code for discount percentage
			PdfPCell  d7 	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d7.disableBorderSide(Rectangle.LEFT);
			d7.disableBorderSide(Rectangle.RIGHT);
			d7.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			
			PdfPCell  d5  	=	new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d7);//for discount %
			table1.addCell(d5);
			table1.addCell(d6);
			
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPrintCoBill(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
					Collections.sort(bedPriceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
					emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
					ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
					othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					for(EpisodeServiceRenderedTbl ep:bedPriceList){
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
							emgBedList.add(ep);
						}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							ipBedList.add(ep);
						}else{
							othBedList.add(ep);
						}
					}
					int bedCount=0;
					for(EpisodeServiceRenderedTbl ep:emgBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(7);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							//for spliting
							String[] incDis		=	discPer.split("@");
							//end of the code for discount
							String serviceAlias = "";
							if(ep.getServiceAlias() != null && !ep.getServiceAlias().trim().equals("")) {
								serviceAlias = ep.getServiceAlias();
							}else if(ep.getMsServicePackRateTbl()!=null){
								serviceAlias=ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" BED CHARGES";
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							int qty = 0;
							if(ep.getConfirmedQty() != null && ep.getConfirmedQty() > 0) {
								qty = ep.getConfirmedQty();
							}else {
								qty = ep.getQuantity();
							}
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(qty+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							//for discount
							PdfPCell  bed7  	=	new PdfPCell(new Paragraph(incDis[0],FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed7.setBorder(PdfPCell.NO_BORDER);
							bed7.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
							//end for discount
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(qty*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed7);
							table1.addCell("");
							table1.addCell(bed6);
							
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF") ||  bean.getPayerGroupName().equalsIgnoreCase("CASH")){
						bedHt=util.getRateTypeWiseBedChargesForSelf(ipBedList);
					}else{
						bedHt=util.getRateTypeWiseBedChargesForPayer(ipBedList);
					}
					Iterator it=bedHt.keySet().iterator();
					while(it.hasNext()){
						if(bedCount==0){
						
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PATIENT ROOMS".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(7);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							bedCount++;
						}
						
						ArrayList<BedChargesVO> bedList= bedHt.get(it.next());
						for(BedChargesVO bedVO:bedList){
							if(!("").equals(bedVO.getName())) {
								/*if(bedVO.getQuantity()*bedVO.getPrice()>0){*/
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(bedVO.getGenDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(bedVO.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								//added for discount
								PdfPCell  bed7  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed7.setBorder(PdfCell.NO_BORDER);
								bed7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								//end
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(bedVO.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(bedVO.getQuantity()*bedVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed7);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(bedVO.getQuantity()*bedVO.getPrice());
							/*}*/
						
						}
					  }
					}
					
					for(EpisodeServiceRenderedTbl ep:othBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(7);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							//for spliting
							String[] incDis		=	discPer.split("@");
							//end of the code for discount
							
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							//PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							int qty = 0;
							if(ep.getConfirmedQty() != null && ep.getConfirmedQty() > 0) {
								qty = ep.getConfirmedQty();
							}else {
								qty = ep.getQuantity();
							}
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(qty+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							//added for discount
							PdfPCell  bed7  	=	new PdfPCell(new Paragraph(incDis[0],FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed7.setBorder(PdfPCell.NO_BORDER);
							bed7.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
							//end for discount
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(qty*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed7);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					
				}else if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					Collections.sort(pharmacyList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					boolean storeDisplay = false;
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						if(serCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(7);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							serCount++;
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
							if(storeDesc!=null && !storeDesc.equals("") && storeDisplay){
								storeDesc = "Pharmacy";
								PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								store.setColspan(7);
								store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								store.setBorder(PdfCell.NO_BORDER);
								table1.addCell(store);
							}
							for(PharmacyVO vo:pharmacyStoreWiseList){
								String[] incDis		=	discPer.split("@");
								/*if(vo.getQuantity()*vo.getPrice()>0){*/
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									//added for discount
									PdfPCell  bed7  	=	new PdfPCell(new Paragraph(incDis[0],FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed7.setBorder(PdfPCell.NO_BORDER);
									bed7.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
									
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getQuantity()*vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed7);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
								/*}*/
							}
						}
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(7);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getMsMatServiceHeaderSpTbl() != null && (ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS"))){
									serviceAlias = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"( "+util.getDoctorFullName(ep.getEmpDetailsTblOnBehalfOrderBy())+" )";
								}
								else{
								if(ep.getServiceAlias()!=null){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							//for spliting
							String[] incDis		=	discPer.split("@");
							//end of the code for discount
							
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							//added for discount
							PdfPCell  bed7  	=	new PdfPCell(new Paragraph(incDis[0],FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed7.setBorder(PdfPCell.NO_BORDER);
							bed7.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
							//end for discount
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed7);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
				}
				if(subTotal>0){
					PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					subTot.setColspan(6);
					subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTot.setBorder(PdfCell.NO_BORDER);
					PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTotAmt.disableBorderSide(Rectangle.LEFT);
					subTotAmt.disableBorderSide(Rectangle.RIGHT);
					table1.addCell(subTot);
					table1.addCell(subTotAmt);
					totAmt = totAmt+subTotal;
					gstFlag=true;
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("__________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.35f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(Math.round(totAmt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			double approvalAmount=bean.getPayerApprovalAmount();
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			ArrayList finalList = new ArrayList();
			ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
			finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
			Iterator serIt	=	finalList.iterator();
				while (serIt.hasNext()) {
					EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
					PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

					if(patientPayAppMain!=null && !patientPayAppMain.equals("") && patientPayAppMain.size()>0){
					PatientPaymentApportionmentTbl patientPayApp=(PatientPaymentApportionmentTbl)util.getObject("PatientPaymentApportionmentTbl", "episodeServiceRenderedTbl.serviceRenderedId", type.getServiceRenderedId().toString(), 0, 0);
					if(patientPayApp!=null && !patientPayApp.equals("") && patientPayApp.getPatientContribution()<=0.0 && gstFlag){
						if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
								&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
										type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
							!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
							&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
							!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
							cgst=cgst+type1.getCgstPercentage();
							sgst=sgst+type1.getSgstPercentage();
							gst=cgst+sgst;
						}
					}
				}else{

					if(gstFlag){
						if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
								&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
										type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
							!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
							&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
							!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
							cgst=cgst+type1.getCgstPercentage();
							sgst=sgst+type1.getSgstPercentage();
							gst=cgst+sgst;
						}
					}
				}
			}
			if(cgst!=0.00 && cgst>0.00 && sgst!=0.00 && sgst>0.00){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("ON BED CHARGES ABOVE RS 5000/-",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("CGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atC  =new PdfPCell(new Paragraph(""+df.format(cgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atC.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atC.disableBorderSide(Rectangle.BOX);
				table2.addCell(atC);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("OTHER THAN ICU BED (HSN CODE: 94029010)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atS  =new PdfPCell(new Paragraph(""+df.format(sgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atS.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atS.disableBorderSide(Rectangle.BOX);
				table2.addCell(atS);
			}
			
			if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				Object[] obj	=	getPayerAmount(bean.getEpisodeId());
				if(obj!=null && obj[1]!=null){
					approvalAmount=Double.parseDouble(obj[1].toString());
				}
				
				
				if(bean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(bean.getBillAmount()-bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				double neAmt=bean.getBillAmount()-bean.getDiscAmount()-gst;
				double bAmt=neAmt-approvalAmount;
				if(bean.getLessRefund()==0 && bAmt<bean.getAmtReceived()){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at3.disableBorderSide(Rectangle.BOX);
					table2.addCell(at3);
				}else{
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at3.disableBorderSide(Rectangle.BOX);
					table2.addCell(at3);
				}
				
				if(bean.getLessRefund()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				if(bean.getLessRefund()==0 && bAmt<bean.getAmtReceived()){
				}else{
				}
			}else{
			}
			
			document.add(table2);
			
			float[] widthsCo={0.20f,0.40f,0.35f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsCo);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",bean.getEpisodeId(),"activeFlag","1");
			
			if(coPayBean != null){
				if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					copayAmt.disableBorderSide(Rectangle.BOX);
					copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(copayAmt);
					
				}
				if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					mouAmt.disableBorderSide(Rectangle.BOX);
					mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(mouAmt);
				}
				if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					diffAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(diffAmt);
				}
				if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					splAmt.disableBorderSide(Rectangle.BOX);
					splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table3.addCell(splAmt);
				}				
				if(coPayBean.getOrganizationDueAmt()!= null ) {		
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("ORGANIZATION DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getOrganizationDueAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					orgAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(orgAmt);
				}
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));	
			Paragraph  authSign =new Paragraph("Authorised Signatory",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			authSign.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(authSign);
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			
			if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				EmpCode				=	EmpCode+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PRINTED BY  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(": "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("PRINTED DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(" "+sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+ bean.getEpisodeId()+"PayerSubmission.pdf";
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
			request.setAttribute("payerSubmissionPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSubmission");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//Pharmacy and consumable prints for CGHS
	public void generatePharmacyPrintForPayerSubmission(PatientMainMenuVO bean,HttpServletRequest request,String logoStatus){
		
		try{
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			String encType			=	"";
			double billAmount		=	0.00;
			byte[] barcode1;
            String barCodeConvert =null;
			int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerPharmacySubmission.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
               PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
               tableBar2.disableBorderSide(Rectangle.BOX);
  				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
  				tableBar2.setPaddingTop(0);
  				tableBar2.setPaddingRight(60);
  				tableBar.addCell(tableBar2);
               }
                
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	        
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        }else{
				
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
				n1M1.setPaddingLeft(150);
				
				Image qrimgH2;
				int dept=1525;
			 	if(deptId2 == dept ) {    
			 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			    }
				qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
				PdfPCell n11HHImg2 = new PdfPCell();
		    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
		    	n11HHImg2.setFixedHeight(85f);
		    	n11HHImg2.addElement(qrimgH2);
				
				
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
				
				
				PdfPCell n11HHImg22 = new PdfPCell();
				n11HHImg22.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg2);
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
	        }
	        
			Paragraph pForm	;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				 pForm			=	new Paragraph(encType+" PHARMACY FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" PHARMACY INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+bean.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode ID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p15 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(bean.getMedicalDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+" / "+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.20f,0.50f,0.20f,0.25f,0.10f,0.15f,0.18f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d3  	=	new PdfPCell(new Paragraph("BATCHNO ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d4 	=	new PdfPCell(new Paragraph("EXPIRY DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.disableBorderSide(Rectangle.RIGHT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d7  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d7.disableBorderSide(Rectangle.LEFT);
			d7.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			table1.addCell(d7);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPharmacyPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				ArrayList<PharmacyDetailsVO> serList				=	ht.get(groupId);
				
				for(PharmacyDetailsVO serVO:serList){
						PdfPCell  bed1		=	new PdfPCell(new Paragraph(serVO.getOrderDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed1.setBorder(PdfCell.NO_BORDER);
						bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
						PdfPCell  bed2  	=	new PdfPCell(new Paragraph(serVO.getMaterialName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed2.setBorder(PdfCell.NO_BORDER);
						bed2.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
						PdfPCell  bed3 		=	new PdfPCell(new Paragraph(serVO.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed3.setBorder(PdfCell.NO_BORDER);
						bed3.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
						PdfPCell  bed4  	=	new PdfPCell(new Paragraph(serVO.getExpiryDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed4.setBorder(PdfCell.NO_BORDER);
						bed4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						PdfPCell  bed5  	=	new PdfPCell(new Paragraph(""+serVO.getQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed5.setBorder(PdfCell.NO_BORDER);
						bed5.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
						PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(serVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed6.setBorder(PdfCell.NO_BORDER);
						bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						PdfPCell  bed7  	=	new PdfPCell(new Paragraph(df.format(serVO.getQuantity()*serVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed7.setBorder(PdfCell.NO_BORDER);
						bed7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table1.addCell(bed1);
						table1.addCell(bed2);
						table1.addCell(bed3);
						table1.addCell(bed4);
						table1.addCell(bed5);
						table1.addCell(bed6);
						table1.addCell(bed7);
						billAmount=billAmount+(serVO.getQuantity()*serVO.getPrice());
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("__________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			document.add(table2);
			
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerPharmacySubmission.pdf";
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
			if(ht!=null && ht.size()>0){
				request.setAttribute("payerPharmacySubmissionPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerPharmacySubmission");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//Pharmacy and consumable prints for CGHS for package
		public void generatePackagePharmacyPrintForPayerSubmission(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> ipSerList,HttpServletRequest request){
		
			try{
				SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
				DecimalFormat df     	= 	new DecimalFormat("#0.00");
				String encType			=	"";
				double billAmount		=	0.00;
				byte[] barcode1;
	            String barCodeConvert =null;
				int deptId2					= 0;
		        String patientId  =  "";
				String episodeId  =  "";
				if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
					encType="IN-PATIENT";
				}else{
					encType="DAY CARE";
				}
				if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
					episodeId = bean.getEpisodeId();
				}
				if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
					patientId = bean.getPatientId();
				}
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerPharmacySubmission.pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				
				HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
				footer.setBorder(0);
				footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
				document.setFooter(footer);
				document.open();
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				if(episodeDetailsTbl!=null){
					deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
	                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
	                tableBar2.disableBorderSide(Rectangle.BOX);
	   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
	   				tableBar2.setPaddingTop(0);
	   				tableBar2.setPaddingRight(60);
	   				tableBar.addCell(tableBar2);
	                }
	                 
				// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
		    	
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
				n1M1.setPaddingLeft(150);

				
				Image qrimgH2;
				int dept=1525;
			 	if(deptId2 == dept ) {    
			 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			    }
				qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
				PdfPCell n11HHImg2 = new PdfPCell();
		    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
		    	n11HHImg2.setFixedHeight(85f);
		    	n11HHImg2.addElement(qrimgH2);
				
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
				
				PdfPCell n11HHImg22 = new PdfPCell();
				n11HHImg22.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg2);
				
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
				
				Paragraph pForm	;
				if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
					 pForm			=	new Paragraph(encType+" PHARMACY FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" PHARMACY INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				document.add(tableBar);
		        document.add(new Paragraph("\n"));
				float[] widths={0.28f,0.35f,0.25f,0.35f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p4 =	new PdfPCell(new  Paragraph(""+bean.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p1.disableBorderSide(Rectangle.BOX);
				p2.disableBorderSide(Rectangle.BOX);
				p3.disableBorderSide(Rectangle.BOX);
				p4.disableBorderSide(Rectangle.BOX);
				table.addCell(p1);
				table.addCell(p2);
				table.addCell(p3);
				table.addCell(p4);
				
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				p7.disableBorderSide(Rectangle.BOX);
				p8.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
				table.addCell(p7);
				table.addCell(p8);
				
				PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p9.disableBorderSide(Rectangle.BOX);
				p10.disableBorderSide(Rectangle.BOX);
				p11.disableBorderSide(Rectangle.BOX);
				p12.disableBorderSide(Rectangle.BOX);
				table.addCell(p9);
				table.addCell(p10);
				table.addCell(p11);
				table.addCell(p12);
				
				PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				String lable = "";
				String lableValue = "";
				if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
					lable = "Expired Date ";
					lableValue = bean.getDeathDate();
				}else{
					lable = "Discharge Date ";
					lableValue = bean.getMedicalDischargeDate();
				}
				PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p13.disableBorderSide(Rectangle.BOX);
				p14.disableBorderSide(Rectangle.BOX);
				p15.disableBorderSide(Rectangle.BOX);
				p16.disableBorderSide(Rectangle.BOX);
				table.addCell(p13);
				table.addCell(p14);
				table.addCell(p15);
				table.addCell(p16);
				
				PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+" / "+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p17.disableBorderSide(Rectangle.BOX);
				p18.disableBorderSide(Rectangle.BOX);
				p19.disableBorderSide(Rectangle.BOX);
				p20.disableBorderSide(Rectangle.BOX);
				table.addCell(p17);
				table.addCell(p18);
				table.addCell(p19);
				table.addCell(p20);
				
				PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p21.disableBorderSide(Rectangle.BOX);
				p22.disableBorderSide(Rectangle.BOX);
				p23.disableBorderSide(Rectangle.BOX);
				p24.disableBorderSide(Rectangle.BOX);
				table.addCell(p21);
				table.addCell(p22);
				table.addCell(p23);
				table.addCell(p24);
				
				if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
					PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
					PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
					p29.disableBorderSide(Rectangle.BOX);
					p30.disableBorderSide(Rectangle.BOX);
					table.addCell(p29);
					table.addCell(p30);
				}
				if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
					PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
					PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
					p31.disableBorderSide(Rectangle.BOX);
					p32.disableBorderSide(Rectangle.BOX);
					table.addCell(p31);
					table.addCell(p32);
				}
				//end new code
				document.add(table);
				document.add(new Paragraph("\n"));
				
				float[] widthsDR={0.20f,0.50f,0.20f,0.25f,0.10f,0.15f,0.18f};
				 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  d1	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.RIGHT);
				d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
				PdfPCell  d2  	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d2.disableBorderSide(Rectangle.LEFT);
				d2.disableBorderSide(Rectangle.RIGHT);
				d2.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
				PdfPCell  d3  	=	new PdfPCell(new Paragraph("BATCHNO ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.disableBorderSide(Rectangle.LEFT);
				d3.disableBorderSide(Rectangle.RIGHT);
				d3.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
				PdfPCell  d4 	=	new PdfPCell(new Paragraph("EXPIRY DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d4.disableBorderSide(Rectangle.LEFT);
				d4.disableBorderSide(Rectangle.RIGHT);
				d4.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
				PdfPCell  d5  	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d5.disableBorderSide(Rectangle.LEFT);
				d5.disableBorderSide(Rectangle.RIGHT);
				d5.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
				PdfPCell  d6  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d6.disableBorderSide(Rectangle.LEFT);
				d6.disableBorderSide(Rectangle.RIGHT);
				d6.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
				PdfPCell  d7  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d7.disableBorderSide(Rectangle.LEFT);
				d7.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
				table1.addCell(d1);
				table1.addCell(d2);
				table1.addCell(d3);
				table1.addCell(d4);
				table1.addCell(d5);
				table1.addCell(d6);
				table1.addCell(d7);
				
				LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPharmacyPackagePrint(ipSerList);
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					ArrayList<PharmacyDetailsVO> serList				=	ht.get(groupId);
					
					for(PharmacyDetailsVO serVO:serList){
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serVO.getOrderDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(serVO.getMaterialName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(serVO.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(serVO.getExpiryDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(""+serVO.getQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(serVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed7  	=	new PdfPCell(new Paragraph(df.format(serVO.getQuantity()*serVO.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed7.setBorder(PdfCell.NO_BORDER);
							bed7.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							table1.addCell(bed7);
							billAmount=billAmount+(serVO.getQuantity()*serVO.getPrice());
					}
				}
				document.add(table1);
				
				document.add(new Paragraph("____________________________________________________________________________________"));
				
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				document.add(table2);
				
				PdfReader reader = new PdfReader(str);
				String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerPharmacySubmission.pdf";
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
				if(ht!=null && ht.size()>0){
					request.setAttribute("payerPharmacySubmissionPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerPharmacySubmission");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
		}
	
	//IP Cash Detail Bill
	/**
	 * @param bean
	 * @param request
	 */
	public void generatePrintForPharmacy(PatientMainMenuVO bean,HttpServletRequest request,String logoStatus){
		
		try{
			ArrayList  list	=null;
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			byte[] barcode1;
            String barCodeConvert =null;
			String EmpCode   = "";
	        String   empId=    "";
	        int deptId2					= 0;
	        String patientId  =  "";
			String episodeId  =  "";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				episodeId = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
                  
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        }else{
	        	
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
				n1M1.setPaddingLeft(150);

				Image qrimgH2;
				int dept=1525;
			 	if(deptId2 == dept ) {    
			 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			    }
				qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
				PdfPCell n11HHImg2 = new PdfPCell();
		    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
		    	n11HHImg2.setFixedHeight(85f);
		    	n11HHImg2.addElement(qrimgH2);
				
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
				
				PdfPCell n11HHImg22 = new PdfPCell();
				n11HHImg22.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg2);
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
	        }
			 Paragraph pForm			=	new Paragraph(encType+" PHARMACY BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode Id ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){
				PdfPCell p41 =	new PdfPCell(new  Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p42 =	new PdfPCell(new  Paragraph(""+bean.getPaymentMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p43 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p44 =	new PdfPCell(new  Paragraph( "",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p41.disableBorderSide(Rectangle.BOX);
				p42.disableBorderSide(Rectangle.BOX);
				p43.disableBorderSide(Rectangle.BOX);
				p44.disableBorderSide(Rectangle.BOX);
				table.addCell(p41);
				table.addCell(p42);
				table.addCell(p43);
				table.addCell(p44);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.40f,0.20f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d6);
			Session session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			
			try{
			
				Query query = session.createSQLQuery("select * from table(fun_pharmacy_req_ret_rpt('"+bean.getEpisodeId()+"')) as tab(v_mat_id,v_mat_desc,v_issue_date,v_request_qty,v_ser_price,v_tot_amount);");
				list=	(ArrayList)query.list();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
			}
			
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object[] obj = (Object[]) it.next();

				if(obj!=null && !obj.equals("")){
						PdfPCell  bed1		=	new PdfPCell(new Paragraph( obj[1].toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed1.setBorder(PdfCell.NO_BORDER);
						bed1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						PdfPCell  bed2  	=	new PdfPCell(new Paragraph(obj[2].toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed2.setBorder(PdfCell.NO_BORDER);
						bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						if(obj[0].equals("") && obj[1].equals("") && obj[2].equals("")){
							//document.add(new Paragraph("_________________________________________________________________________"));
							//document.add(new Paragraph("\n"));
						}
						PdfPCell  bed3 		=	new PdfPCell(new Paragraph(obj[3].toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed3.setBorder(PdfCell.NO_BORDER);
						bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						PdfPCell  bed4  	=	new PdfPCell(new Paragraph(obj[4].toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed4.setBorder(PdfCell.NO_BORDER);
						bed4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						PdfPCell  bed5  	=	new PdfPCell(new Paragraph(obj[5].toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed5.setBorder(PdfCell.NO_BORDER);
						bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					
						table1.addCell(bed1);
						table1.addCell(bed2);
						table1.addCell(bed3);
						table1.addCell(bed4);
						table1.addCell(bed5);
				}
				
			}
			document.add(table1);
			document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user1.getEmpDetailsTbl().getEmpCode();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getFirstName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(": "+prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(" "+bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(lableValue);
			document.add(table3);
			
			
		
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			
			if(user!=null){
			EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				EmpCode				=	EmpCode+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PRINTED BY  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(": "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("PRINTED DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(" "+sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail.pdf";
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
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	public String generatePrintForCash(PatientMainMenuVO bean,HttpServletRequest request,String logoStatus,String pat,String epi){
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			byte[] barcode1;
	        String barCodeConvert =null;
			String  EpisodeId			=	epi;
			String patientId  =  "";
			EpisodeDetailsTbl EpisodeDetailsTbl=null;
			String prepareBy="";
			String EmpCode   = "";
			String   empId=    "";
			int deptId2					= 0;
			EpisodeDetailsTbl							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId",EpisodeId);			
			if(EpisodeDetailsTbl!=null){
				empId=EpisodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
			}
			
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equalsIgnoreCase("") )
			 prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double balanceAmount=0.00;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){ 
				epi = bean.getEpisodeId();
			}
			if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){ 
				patientId = bean.getPatientId();
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", epi, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here

			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	        
	        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        	document.add(new Paragraph("\n"));
	        }else{
	        	Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa1.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				
				Image qrimgH2;
				int dept=1525;
			 	if(deptId2 == dept ) {    
			 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
	            }else{
	            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			    }
				qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
				PdfPCell n11HHImg2 = new PdfPCell();
		    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
		    	n11HHImg2.setFixedHeight(85f);
		    	n11HHImg2.addElement(qrimgH2);
				
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				
				PdfPCell n11HHImg22 = new PdfPCell();
				n11HHImg22.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg2);
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa1);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
				tableH.addCell(n11HHImg1);
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
	        }
			Paragraph pForm	;
			if(receiptId!=null && !receiptId.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode Id ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){
				PdfPCell p41 =	new PdfPCell(new  Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p42 =	new PdfPCell(new  Paragraph(""+bean.getPaymentMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p43 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p44 =	new PdfPCell(new  Paragraph( "",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p41.disableBorderSide(Rectangle.BOX);
				p42.disableBorderSide(Rectangle.BOX);
				p43.disableBorderSide(Rectangle.BOX);
				p44.disableBorderSide(Rectangle.BOX);
				table.addCell(p41);
				table.addCell(p42);
				table.addCell(p43);
				table.addCell(p44);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
					Collections.sort(bedPriceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					ArrayList<EpisodeServiceRenderedTbl> emgBedList=null;
					emgBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> ipBedList=null;
					ipBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					ArrayList<EpisodeServiceRenderedTbl> othBedList=null;
					othBedList	=new ArrayList<EpisodeServiceRenderedTbl>();
					for(EpisodeServiceRenderedTbl ep:bedPriceList){
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getEpisodeType().equalsIgnoreCase("emg")){
							emgBedList.add(ep);
						}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							ipBedList.add(ep);
						}else{
							othBedList.add(ep);
						}
					}
					int bedCount=0;String serviceAlaisemg=""; 
					for(EpisodeServiceRenderedTbl ep:emgBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							serviceAlaisemg = null;
							if(ep.getMasterBedTbl()!=null && ep.getMasterBedTbl().getNursingCategoryTbl()!=null && ep.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
								serviceAlaisemg = ep.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+" ("+ep.getMasterBedTbl().getBedName()+") Bed Charges";
							}else if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equalsIgnoreCase("")){
								serviceAlaisemg=ep.getServiceAlias();
							}else{
								serviceAlaisemg=ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc();
							}
							//PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlaisemg,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(ep.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					String serviceAlais = null;String bedName = "";String nursingStn="";
					for(EpisodeServiceRenderedTbl bedVO:ipBedList){
						/*if(bedVO.getConfirmedQty()*bedVO.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PATIENT ROOMS".toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								bedCount++;
							}
							serviceAlais = null;
							
							/*if(bedVO.getEpisodeDetailsTbl()!=null && bedVO.getEpisodeDetailsTbl().getBookBedTbls()!=null) {
								Set<BookBedTbl> BookBedTbls = bedVO.getEpisodeDetailsTbl().getBookBedTbls();
								for(BookBedTbl bookBed: BookBedTbls){
									if(bookBed.getMasterBedTbl()!=null)
									    bedName = bookBed.getMasterBedTbl().getBedName();
										nursingStn = bookBed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
								}
							}*/
							if(bedVO.getMasterBedTbl()!=null && bedVO.getMasterBedTbl().getNursingCategoryTbl()!=null && bedVO.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
								serviceAlais = bedVO.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+" ("+bedVO.getMasterBedTbl().getBedName()+") Bed Charges";
								//serviceAlais = nursingStn+" ("+bedName+") Bed Charges";
								
							}else if(bedVO.getServiceAlias()!=null && !bedVO.getServiceAlias().equalsIgnoreCase("")){
								serviceAlais=bedVO.getServiceAlias();
							}else{
								serviceAlais=bedVO.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlais.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(bedVO.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(bedVO.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(bedVO.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(bedVO.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(bedVO.getConfirmedQty()*bedVO.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(bedVO.getConfirmedQty()*bedVO.getServicePrice());
						/*}*/
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(bedCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								table1.addCell(matGroupHead);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								bedCount++;
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(ep.getServiceAlias(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfPCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfPCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfPCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfPCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(ep.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfPCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfPCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
					
				}else if(groupId.equalsIgnoreCase("166")){
					ArrayList<EpisodeServiceRenderedTbl> pharmacyList =	ht.get(groupId);
					Collections.sort(pharmacyList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					boolean storeDisplay = true;
					Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
					pharHt = util.getStoreWisePharmacy(pharmacyList);
					Iterator it = pharHt.keySet().iterator();
					while(it.hasNext()){
						String storeDesc = it.next().toString();
						double storeWiseTotalAmt = 0;
						if(serCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							storeDisplay = false;
							matGroupHead.setColspan(6);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							serCount++;
						}
						ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
						if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
							if(storeDesc!=null && !storeDesc.equals("")){
								//PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								if(storeDisplay) {
								storeDesc ="Pharmacy";
								PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								store.setColspan(6);
								store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								store.setBorder(PdfCell.NO_BORDER);
								table1.addCell(store);
								}
							}
							for(PharmacyVO vo:pharmacyStoreWiseList){
								/*if(vo.getQuantity()*vo.getPrice()>0){*/
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed5.setBorder(PdfCell.NO_BORDER);
									bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
									PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getQuantity()*vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
									bed6.setBorder(PdfCell.NO_BORDER);
									bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									table1.addCell(bed1);
									table1.addCell(bed2);
									table1.addCell(bed3);
									table1.addCell(bed4);
									table1.addCell(bed5);
									table1.addCell(bed6);
									subTotal=subTotal+(vo.getQuantity()*vo.getPrice());
									storeWiseTotalAmt = storeWiseTotalAmt+(vo.getQuantity()*vo.getPrice());
								/*}*/
							}
						}
						//Store wise sub total
						/*PdfPCell  storeWiseSubTot	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase()+" TOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						storeWiseSubTot.setColspan(5);
						storeWiseSubTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						storeWiseSubTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  StoreWiseSubTotAmt  	=	new PdfPCell(new Paragraph(df.format(storeWiseTotalAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						StoreWiseSubTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.LEFT);
						StoreWiseSubTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(storeWiseSubTot);
						table1.addCell(StoreWiseSubTotAmt);*/
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					Collections.sort(serviceList, new Comparator<EpisodeServiceRenderedTbl>() {
					    public int compare(EpisodeServiceRenderedTbl ep1, EpisodeServiceRenderedTbl ep2) {
					    	return ep1.getGeneratedDate().compareTo(ep2.getGeneratedDate());
					    }
					});
					int serCount=0;
					String surgeonName = "";
					for(EpisodeServiceRenderedTbl ep:serviceList){
						/*if(ep.getConfirmedQty()*ep.getServicePrice()>0){*/
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							surgeonName = "";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getMsMatServiceHeaderSpTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else if(ep.getMsMatServiceHeaderSpTbl()!=null && ( ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS") )){//Surgeon Charges for all grades
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null){
									surgeonName = util.getDoctorFullName(ep.getEmpDetailsTblOnBehalfOrderBy());
									serviceAlias = serviceAlias+" ("+surgeonName+" )";
								}
							}else{
								if(ep.getServiceAlias()!=null && !ep.getServiceAlias().equals("")){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getServiceCode()!=null){
								serviceCode=ep.getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getConfirmedQty()*ep.getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getConfirmedQty()*ep.getServicePrice());
						/*}*/
					}
				}
				if(subTotal>0){
					PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					subTot.setColspan(5);
					subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTot.setBorder(PdfCell.NO_BORDER);
					PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTotAmt.disableBorderSide(Rectangle.LEFT);
					subTotAmt.disableBorderSide(Rectangle.RIGHT);
					table1.addCell(subTot);
					table1.addCell(subTotAmt);
				}
			}
			document.add(table1);
			
		//	document.add(new Paragraph("_____________________________________________________________________________"));
			document.add(new Paragraph("__________________________________________________________________________"));	
			//GST start here
			ArrayList finalList = new ArrayList();
			finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
			Iterator serIt	=	finalList.iterator();
			double cgst=0.00;
			double sgst=0.00;
			double gst=0.00;
			while (serIt.hasNext()) {
				EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
				PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

				if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
						&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
								type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
					&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
					!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
					cgst=cgst+type1.getCgstPercentage();
					sgst=sgst+type1.getSgstPercentage();
					gst=cgst+sgst;
				}
			}
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(Math.round(bean.getBillAmount()-gst)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			
			
			if(cgst!=0.00 && cgst>0.00 && sgst!=0.00 && sgst>0.00){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("ON BED CHARGES ABOVE RS 5000/-",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("CGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atC  =new PdfPCell(new Paragraph(""+df.format(cgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atC.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atC.disableBorderSide(Rectangle.BOX);
				table2.addCell(atC);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("OTHER THAN ICU BED (HSN CODE: 94029010)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atS  =new PdfPCell(new Paragraph(""+df.format(sgst),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atS.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atS.disableBorderSide(Rectangle.BOX);
				table2.addCell(atS);
			}
			
			
			
			if(bean.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(Math.round(bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			ArrayList<MultiModeVO> modeList = getReceiptDetails(bean.getEpisodeId());
			double patPaidtotAmount = 0;
			double patAuthtotAmount = 0;
			if(modeList!=null && modeList.size()>0){
				for (MultiModeVO multiModeVOforPat : modeList) {
					patPaidtotAmount = patPaidtotAmount+multiModeVOforPat.getAmount();
				}
			}	
			patAuthtotAmount = bean.getAmtReceived()-patPaidtotAmount;
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(Math.round(bean.getBillAmount()-bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(Math.round(bean.getAmtReceived()-patAuthtotAmount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			if(bean.getLessRefund()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(Math.round(bean.getLessRefund())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at5.disableBorderSide(Rectangle.BOX);
				table2.addCell(at5);
			}
			
			balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount()-patAuthtotAmount);	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(Math.round(balanceAmount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			
			double totAmount = 0;
			if(modeList!=null && modeList.size()>0){
				
				Paragraph para1 =new  Paragraph("Receipt / Payment Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				document.add(new Paragraph("\n"));
				float[] widths1 = {0.13f,0.13f,0.13f,0.13f};
				 
				PdfPTable table11 = new PdfPTable(widths1);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				table11.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				PdfPCell  d11	=	new PdfPCell(new Paragraph("Receipt No.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d11.disableBorderSide(Rectangle.LEFT);
				d11.disableBorderSide(Rectangle.RIGHT);
				d11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d22  	=	new PdfPCell(new Paragraph("Receipt Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d22.disableBorderSide(Rectangle.LEFT);
				d22.disableBorderSide(Rectangle.RIGHT);
				d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d33 	=	new PdfPCell(new Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d33.disableBorderSide(Rectangle.LEFT);
				d33.disableBorderSide(Rectangle.RIGHT);
				d33.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				PdfPCell  d44  	=	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d44.disableBorderSide(Rectangle.LEFT);
				d44.disableBorderSide(Rectangle.RIGHT);
				d44.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table11.addCell(d11);
				table11.addCell(d22);
				table11.addCell(d33);
				table11.addCell(d44);
				
				for (MultiModeVO multiModeVO : modeList) {
					PdfPCell  bed1		=	new PdfPCell(new Paragraph(multiModeVO.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed1.setBorder(PdfCell.NO_BORDER);
					bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(multiModeVO.getReceiptDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed2.setBorder(PdfCell.NO_BORDER);
					bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed3 		=	new PdfPCell(new Paragraph(multiModeVO.getMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed3.setBorder(PdfCell.NO_BORDER);
					bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(multiModeVO.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					bed4.setBorder(PdfCell.NO_BORDER);
					bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					totAmount = totAmount+multiModeVO.getAmount();
					table11.addCell(bed1);
					table11.addCell(bed2);
					table11.addCell(bed3);
					table11.addCell(bed4);
				}
				//Refund details
				if(bean.getLessRefund()>0){
					ArrayList<CreditNoteTbl> cList = util.tableDetails("CreditNoteTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId());
					if(cList!=null && cList.size()>0){
						for (CreditNoteTbl cBean : cList) {
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(cBean.getCreditNoteId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(cBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(cBean.getPayMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph("-"+df.format(cBean.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							totAmount = totAmount-cBean.getCreditNoteAmount();
							table11.addCell(bed1);
							table11.addCell(bed2);
							table11.addCell(bed3);
							table11.addCell(bed4);
						}
					}
				}
				document.add(table11);
				
				PdfPTable table111 = new PdfPTable(widths1);
				table111.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table111.setWidthPercentage(100);
				table111.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				PdfPCell  d111	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d111.disableBorderSide(Rectangle.LEFT);
				d111.disableBorderSide(Rectangle.RIGHT);
				d111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				
				PdfPCell  d222  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d222.disableBorderSide(Rectangle.LEFT);
				d222.disableBorderSide(Rectangle.RIGHT);
				d222.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				
				PdfPCell  d333 	=	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d333.disableBorderSide(Rectangle.LEFT);
				d333.disableBorderSide(Rectangle.RIGHT);
				d333.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				PdfPCell  d444  	=	new PdfPCell(new Paragraph(""+df.format(totAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				d444.disableBorderSide(Rectangle.LEFT);
				d444.disableBorderSide(Rectangle.RIGHT);
				d444.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				
				table111.addCell(d111);
				table111.addCell(d222);
				table111.addCell(d333);
				table111.addCell(d444);
				
				document.add(table111);
			}
			/* Receipt Details & Refund Details END */
			
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession userSession1	=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)userSession1.getAttribute("LoginDetails");
			if(user1!=null){
				prepareBy=user1.getEmpDetailsTbl().getEmpCode();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getFirstName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(": "+prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(" "+bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			PdfPTable table4 = new PdfPTable(widthsDR1);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table4.setWidthPercentage(100);
			//Added by srikar
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				EmpCode				=	EmpCode+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getLastName();
			}
			table4.addCell(new Paragraph("PRINTED BY  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(": "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph("PRINTED DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			table4.addCell(new Paragraph(" "+sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			document.add(table4);
			
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.close();
			
	        String directoryPath = request.getRealPath("/") + "/Prints"; // Example directory path to search for files containing "details"
	        
	        String existingFilePath = findFilePathWithDetails(directoryPath,bean.getPatientId(), bean.getEpisodeId() );
	        if (existingFilePath != null) {
	            deletePDF(existingFilePath); // Delete the existing PDF file
	        }
	        PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/"+random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail.pdf";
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
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		 String detailedPdfPrint = random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail";
		return detailedPdfPrint ;
	}
	// added  for delete the pdf file in path  by anilkumar 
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
    }
	
	// added By Anilkumar
	 public static String findFilePathWithDetails(String directoryPath , String PatientID ,String EpisodeId) {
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
	    }
	
	
	/**
	 * @param ptype
	 * @return customer id
	 */
	public String getcustemer(PatientMainMenuVO ptype){
		
		String type								=	"";
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {				
			session.beginTransaction();	
			type								=	(String)session.createQuery("select p.customerSpCode from MsCustomerSpTbl p where p.customerSpCode='"+ptype.getPayerplanid()+"'").uniqueResult();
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
		return type;			
	}
	
	//IP Package Payer Summary
	/**
	 * @param pbean
	 * @param receiptID
	 * @param finList
	 * @param request
	 */
	public void generatePayerSummaryPrintForPackage(PatientMainMenuVO bean,String receiptID,ArrayList finList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String 	receiptId	=	"";
			String encType		=	"";
			double balance		=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummaryCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("EncounterID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph("Discharge Date :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(bean.getMedicalDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.1f,0.5f,0.2f};
			int i	=	1;
			
			if(finList!=null && finList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  k1a  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k1  =new PdfPCell(new Paragraph("Description ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				table1.addCell(k1a);
				table1.addCell(k1);
				table1.addCell(k2);
				Iterator serIt	=	finList.iterator();
				while (serIt.hasNext()) {
					PrintVO  type = (PrintVO) serIt.next();
					PdfPCell  k1k  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k11  =new PdfPCell(new Paragraph(type.getHeaderName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  k22  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					k22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					k22.disableBorderSide(Rectangle.BOX);
					k11.disableBorderSide(Rectangle.BOX);
					k1k.disableBorderSide(Rectangle.BOX);
					table1.addCell(k1k);
					table1.addCell(k11);
					table1.addCell(k22);
					for(PrintVO p:type.getItemList()){
						if(p.getPayerAmount()!=0){
							PdfPCell  pk1k  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk2k  =new PdfPCell(new Paragraph(p.getServiceName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  pk3k  =new PdfPCell(new Paragraph(""+df.format(p.getPayerAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							pk3k.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							pk3k.disableBorderSide(Rectangle.BOX);
							pk2k.disableBorderSide(Rectangle.BOX);
							pk1k.disableBorderSide(Rectangle.BOX);
							table1.addCell(pk1k);
							table1.addCell(pk2k);
							table1.addCell(pk3k);
							amount=amount+p.getPayerAmount();
						}
					}		
					i++;
				}
				document.add(table1);
				document.add(new Paragraph("____________________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				PatientMainMenuVO corporate=util.getCorporatePaymentDetailsByEpisode(bean.getEpisodeId());
				double paidAmt=corporate.getAmtReceived();
				if(corporate.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(corporate.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((amount-corporate.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(paidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				balance	=	(amount)	-(paidAmt+corporate.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balance),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummary.pdf";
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
			request.setAttribute("generatePdfPrintForPayerCon", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	
	//IP Package Payer Detail 
	/**
	 * @param bean
	 * @param request
	 */
	public void generatePackageDetailedPrintForPayer(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			String encType			=	"";
			String 	receiptId	=	"";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getPatientId(), "patient");
			}
			double billAmount=0.00;
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetailCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);
			
			Image qrimgH2;
			qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm	;
			if(receiptId!=null && !receiptId.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p15 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(bean.getMedicalDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForIPPackagePatientApportion(bean.getEpisodeId());
			if(ht!=null && ht.size()>0){//If Payer Apportionment is done
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					ArrayList<PatientPaymentApportionmentTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(PatientPaymentApportionmentTbl ep:serviceList){
						if(ep.getPatientContribution()>0){
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							String genDate="";
							String serviceAlias="";
							String serviceCode="";
							if(ep.getGeneratedDate()!=null){
								genDate=sdf1.format(ep.getGeneratedDate());
							}
							if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
										serviceAlias	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
										serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
										serviceAlias	=	serviceAlias+","+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
									}
								}else{
									if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
									}else{
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
								}else{
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
							if(ep.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								serviceCode=ep.getEpisodeServiceRenderedTbl().getServiceCode();
							}
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getEpisodeServiceRenderedTbl().getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed5.setBorder(PdfCell.NO_BORDER);
							bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
							PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getTpa1Contribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							bed6.setBorder(PdfCell.NO_BORDER);
							bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							table1.addCell(bed1);
							table1.addCell(bed2);
							table1.addCell(bed3);
							table1.addCell(bed4);
							table1.addCell(bed5);
							table1.addCell(bed6);
							subTotal=subTotal+(ep.getTpa1Contribution());
						}
					}
					
					if(subTotal>0){
						PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						subTot.setColspan(5);
						subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTotAmt.disableBorderSide(Rectangle.LEFT);
						subTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(subTot);
						table1.addCell(subTotAmt);
						billAmount=billAmount+subTotal;
					}
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("____________________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			PatientMainMenuVO corporate=util.getCorporatePaymentDetailsByEpisode(bean.getEpisodeId());
			double paidAmt=corporate.getAmtReceived();
			if(corporate.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(corporate.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(billAmount-corporate.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(paidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			
			
			double balanceAmount	=	(billAmount)	-(paidAmt+corporate.getDiscAmount());	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			/*table3.addCell(new Paragraph("DATE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));*/
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
		
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetail.pdf";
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
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	
	//IP Cash Payer Summary
	/**
	 * @param pbean
	 * @param receiptID
	 * @param serviceList
	 * @param request
	 */
	public void generatePrintForPayerContribution(PatientMainMenuVO bean,String receiptID,ArrayList serviceList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String encType					=	"";
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			String 	receiptId	=	"";
			if(receiptID!=null && !receiptID.equals("")){
				receiptId		=		receiptID;
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "payer");
			}
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
		
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummaryCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ), false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
		    document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph pForm	;
			if(receiptID!=null && !receiptID.equals("")){
				 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b21 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b31 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b41 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b11.disableBorderSide(Rectangle.BOX);
			b21.disableBorderSide(Rectangle.BOX);
			b31.disableBorderSide(Rectangle.BOX);
			b41.disableBorderSide(Rectangle.BOX);
			table.addCell(b11);
			table.addCell(b21);
			table.addCell(b31);
			table.addCell(b41);
			
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(bean.getMedicalDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			c31.disableBorderSide(Rectangle.BOX);
			c41.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c111.disableBorderSide(Rectangle.BOX);
			c121.disableBorderSide(Rectangle.BOX);
			c131.disableBorderSide(Rectangle.BOX);
			c141.disableBorderSide(Rectangle.BOX);
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.15f,0.3f,0.3f};
			int i	=	1;
			if(serviceList!=null && serviceList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  d1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d2  =new PdfPCell(new Paragraph("Particulars ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d2.disableBorderSide(Rectangle.LEFT);
				d2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  d3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				d3.disableBorderSide(Rectangle.LEFT);
				table1.addCell(d1);
				table1.addCell(d2);
				table1.addCell(d3);
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForIPPrint(serviceList);
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					PatientMainMenuVO type				=	ht.get(groupId);
					if(type.getPayerContribution()>0){
						PdfPCell  de1  =new PdfPCell(new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de2  =new PdfPCell(new Paragraph(type.getServiceGroup().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  de3  =new PdfPCell(new Paragraph(""+df.format(type.getPayerContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						de3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						de3.disableBorderSide(Rectangle.BOX);
						de2.disableBorderSide(Rectangle.BOX);
						de1.disableBorderSide(Rectangle.BOX);
						table1.addCell(de1);
						table1.addCell(de2);
						table1.addCell(de3);
						amount	=	amount	+ type.getPayerContribution();
						i++;
					}
				}
				document.add(table1);
				document.add(new Paragraph("____________________________________________________________________________________"));
				float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
				PdfPTable table2 = new PdfPTable(widthsDR1);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table2.setWidthPercentage(100);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(amount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at.disableBorderSide(Rectangle.BOX);
				table2.addCell(at);
				
				PatientMainMenuVO corporate=util.getCorporatePaymentDetailsByEpisode(bean.getEpisodeId());
				double paidAmt=corporate.getAmtReceived();
				if(corporate.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(corporate.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((amount-bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at2.disableBorderSide(Rectangle.BOX);
				table2.addCell(at2);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(paidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				double balance=amount-(paidAmt+corporate.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balance),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at4.disableBorderSide(Rectangle.BOX);
				table2.addCell(at4);
				document.add(table2);
			}
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummary.pdf";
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
			request.setAttribute("generatePdfPrintForPayerCon", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerSummary");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Payer Detail Bill
	/**
	 * @param bean
	 * @param request
	 */
	public void generateDetailedPrintForPayer(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			double billAmount		=	0.00;
			double paidAmount		=	0.00;
			double discountAmount	=	0.00;
			double balanceAmount	=	0.00;
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
			}else{
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
			}
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetailCHL.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	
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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH2.scaleToFit(520, 720);
			qrimgH2.setAbsolutePosition(10, 500); 
			qrimgH2.setLeft(0f);
			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
		    
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			 
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForPatientApportion(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				ArrayList<PatientPaymentApportionmentTbl> serviceList				=	ht.get(groupId);
				int serCount=0;
				for(PatientPaymentApportionmentTbl ep:serviceList){
					if(ep.getPatientContribution()>0){
						if(serCount==0){
							PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							matGroupHead.setColspan(6);
							matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							matGroupHead.setBorder(PdfCell.NO_BORDER);
							table1.addCell(matGroupHead);
							serCount++;
						}
						String genDate="";
						String serviceAlias="";
						String serviceCode="";
						if(ep.getGeneratedDate()!=null){
							genDate=sdf1.format(ep.getGeneratedDate());
						}
						if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
							if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
									serviceAlias	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
								}
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
									serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
								}
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
									serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
								}
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
									serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
								}
								if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
									serviceAlias	=	serviceAlias+","+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
								}
							}else{
								if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
								}else{
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
						}else{
							if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl() != null && (ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS"))){
								serviceAlias = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+"( "+util.getDoctorFullName(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy())+" )";
							}else{
								if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
								}else{
									serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
							}
						}
						
						if(ep.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
							serviceCode=ep.getEpisodeServiceRenderedTbl().getServiceCode();
						}
						PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed1.setBorder(PdfCell.NO_BORDER);
						PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed2.setBorder(PdfCell.NO_BORDER);
						PdfPCell  bed3 		=	new PdfPCell(new Paragraph(ep.getConfirmedQty().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed3.setBorder(PdfCell.NO_BORDER);
						PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getEpisodeServiceRenderedTbl().getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed4.setBorder(PdfCell.NO_BORDER);
						bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed5.setBorder(PdfCell.NO_BORDER);
						PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getTpa1Contribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						bed6.setBorder(PdfCell.NO_BORDER);
						bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table1.addCell(bed1);
						table1.addCell(bed2);
						table1.addCell(bed3);
						table1.addCell(bed4);
						table1.addCell(bed5);
						table1.addCell(bed6);
						subTotal=subTotal+(ep.getTpa1Contribution());
					}
				}
				
				if(subTotal>0){
					PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					subTot.setColspan(5);
					subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTot.setBorder(PdfCell.NO_BORDER);
					PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					subTotAmt.disableBorderSide(Rectangle.LEFT);
					subTotAmt.disableBorderSide(Rectangle.RIGHT);
					table1.addCell(subTot);
					table1.addCell(subTotAmt);
					billAmount=billAmount+subTotal;
				}
			}
			document.add(table1);
			
			document.add(new Paragraph("____________________________________________________________________________________"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			PatientMainMenuVO corporate=util.getCorporatePaymentDetailsByEpisode(bean.getEpisodeId());
			paidAmount=corporate.getAmtReceived();
			if(corporate.getDiscAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(discountAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				dt.disableBorderSide(Rectangle.BOX);
				table2.addCell(dt);
			}
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("NET PAYABLE  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format(billAmount-discountAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at2.disableBorderSide(Rectangle.BOX);
			table2.addCell(at2);
			
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(paidAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at3.disableBorderSide(Rectangle.BOX);
			table2.addCell(at3);
			
			
			balanceAmount	=	(billAmount)	-(paidAmount+discountAmount);	
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			document.add(table2);
			
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			HttpSession sessionhttp		=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
			prepareBy				=	"";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmpCode()!=null){
				prepareBy				=	prepareBy+""+user.getEmpDetailsTbl().getEmpCode();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				prepareBy				=	prepareBy+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				prepareBy				=	prepareBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(at4);
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetail.pdf";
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
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"PayerDetail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	/**
	 * @param pay
	 * @return
	 */
	public Double getServicesMinAmount(PatientPaymentHeaderTbl pay){
		
		Double minAmt=0.00;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			minAmt=(Double)session.createQuery("select sum(p.servicePrice) from EpisodeServiceRenderedTbl p where p.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"' and p.deleteFlag=1").uniqueResult();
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
		return minAmt;
	}
	
	/**
	 * @param pay
	 * @return
	 */
	public Object[] getBedDetails(PatientPaymentHeaderTbl pay){
		
		Object[] med=null;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			med=(Object[])session.createQuery("select masterBedTbl.bedName,masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc from BookBedTbl b where b.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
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
		return med;
	}
	
	/**
	 * @param pay
	 * @return
	 */
	public Object[] getMedicalDischargeDetails(PatientPaymentHeaderTbl pay){
		
		Object[] med=null;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			med=(Object[])session.createQuery("select m.generatedDate,m.generatedTime,m.generatedBy from MedicalDischargeDetailsTbl m where m.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and m.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"' and m.cancelFlag=0").uniqueResult();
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
		return med;
	}
	
	
	/**
	 * @param pay
	 * @return
	 */
	public Object[] getFinancialDischargeDetails(PatientPaymentHeaderTbl pay){
		
		Object[] fid=null;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			fid=(Object[])session.createQuery("select generatedDate,generatedTime,generatedBy from FinancialDischargeTbl f where f.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and f.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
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
		return fid;
	}
	
	/**
	 * @param pay
	 * @return
	 */
	public Double getDiscountAmtByPatidEpid(PatientPaymentHeaderTbl pay){
		
		Double disAmt=0.00;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			disAmt=(Double)session.createQuery("select sum(p.totalDiscountAmount) from DiscountHeaderTbl p where p.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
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
		return disAmt;
	}
	
	/**
	 * @param episodeId
	 * @return
	 */
	public Object[] getPayerAmount(String episodeId){
		Object[] obj	=	null;
		Session session	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			obj=(Object[])session.createQuery("select sum(patientContribution),sum(tpa1Contribution) from PatientPaymentApportionmentTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	/**
	 * @param pay
	 * @return
	 */
	public Double getRefundAmount(PatientPaymentHeaderTbl pay){
		
		Double refAmt=0.00;
		Session session =HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			refAmt=(Double)session.createQuery("select sum(p.creditNoteAmount) from CreditNoteTbl p where p.patientDetailsTbl.patientId='"+pay.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pay.getEpisodeDetailsTbl().getEpisodeId()+"'").uniqueResult();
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
		return refAmt;
	}
	
	/**
	 * @param ptype
	 * @return
	 */
	public ArrayList selectbill(PatientMainMenuVO ptype){
		
		String s								=	"";
		ArrayList billlist						=	new ArrayList();
		ArrayList list 							=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {				
			session.beginTransaction();	
			s		="from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+ptype.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+ptype.getEpisodeId()+"'"+
					" and (p.msCustomerSpTblByTpa1PayerPlanId.customerSpCode='"+ptype.getPayerplanid()+"' or p.msCustomerSpTblByTpa2PayerPlanId.customerSpCode='"+ptype.getPayerplanid()+"' or p.msCustomerSpTblByTpa3PayerPlanId.customerSpCode='"+ptype.getPayerplanid()+"')";
			list								=	(ArrayList)session.createQuery(s).list();
			Iterator it 						=	list.iterator();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			while(it.hasNext()){
				PatientPaymentApportionmentTbl pay=	(PatientPaymentApportionmentTbl)it.next();
				PatientMainMenuVO ebill			=	new PatientMainMenuVO();
				ebill.setEpisodeServiceRenderedTbl(pay.getEpisodeServiceRenderedTbl());
				ebill.setServiceId(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());//(rstype.getInt("Service_Material_ID"));
				ebill.setQuantity(pay.getEpisodeServiceRenderedTbl().getConfirmedQty());//(rstype.getInt("Confirmed_Qty"));
				if(pay.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
					ebill.setServiceCode(pay.getEpisodeServiceRenderedTbl().getServiceCode());
				}else{
					ebill.setServiceCode("");
				}
				if(pay.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getServiceAlias());//(rstype.getString("Material_Service_Desc"));
				}else{
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());//(rstype.getString("Material_Service_Desc"));
				}
				ebill.setPatientContribution(pay.getPatientContribution());//(rstype.getDouble("Patient_Contribution"));
				ebill.setGenDate(sdf.format(pay.getGeneratedDate()));//(rstype.getString("Generated_Date"));
				ebill.setServiceGroup(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				ebill.setGroupID(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				if(pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());//(rstype.getString("payer_plan_id"));
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa1PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}else if(pay.getMsCustomerSpTblByTpa2PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode());
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa2PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}else if(pay.getMsCustomerSpTblByTpa3PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode());
					ptype.setPayerName(pay.getMsCustomerSpTblByTpa3PayerPlanId().getName1());
					if(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo()!=null){
						ebill.setInvoiceNo(pay.getEpisodeServiceRenderedTbl().getPayerInvoiceSpNo());
					}
				}
				if(pay.getTpa1Contribution()!=null && pay.getTpa1Contribution()!=0 && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa1Contribution());
				}else if(pay.getTpa2Contribution()!=null && pay.getTpa2Contribution()!=0 && pay.getMsCustomerSpTblByTpa2PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa2Contribution());
				}else if(pay.getTpa3Contribution()!=null && pay.getTpa3Contribution()!=0 && pay.getMsCustomerSpTblByTpa3PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerContribution(pay.getTpa3Contribution());
				}
				billlist.add(ebill);
			}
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
		return billlist;			
	}
	
	/*End Of Methods*/
	
	public String getTotal(String patinetId,String episodeId){
		
		String amt	=	"0";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(patinetId!=null && !patinetId.equals("") && episodeId!=null && !episodeId.equals("")){
				Double tpa1Contribution = (Double)session.createQuery("select sum(e.tpa1Contribution) from PatientPaymentApportionmentTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.patientDetailsTbl.patientId='"+patinetId+"'").uniqueResult();
				if(tpa1Contribution!=null){
					amt = tpa1Contribution.toString();
				}
			}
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
		return amt;
	}
	
	public boolean updateInvoiceNo(String patientId, String episodeId, String billNo){
		
		boolean status = false;
		int count = 0;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "update PaymentDetailsTbl pp set pp.invoiceNo='"+billNo+"' where pp.patientDetailsTbl.patientId='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"'";
			count = session.createQuery(query).executeUpdate();
			if(count>0){
				status = true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			status=false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return status;		
	}
	public boolean checkIsFullApportionmentDone(String patientId,String episodeId ){
		
		boolean flag = false;
		Long servicesCount = 0l;
		Long apportionmentCount = 0l;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction(); 			
			servicesCount = (Long)session.createQuery("select count(ep.serviceRenderedId) from EpisodeServiceRenderedTbl ep where ep.patientDetailsTbl.patientId='"+patientId+"' and ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.deleteFlag=1 and ep.serviceAvail=1 ").uniqueResult();
			apportionmentCount = (Long)session.createQuery("select count(p.paymentApportionmentId) from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and isApportionment=1 ").uniqueResult();
			if(servicesCount!=null && apportionmentCount!=null){
				
				if(servicesCount.intValue()==apportionmentCount.intValue()){
					flag = true;
				}
			}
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
		return flag;
	} 
	
	public boolean checkApportionmentStatusForCoPayerBill(String episodeId ){
		
		boolean flag = false;
		Long servicesCount = 0l;
		Long apportionmentCount = 0l;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction(); 			
			servicesCount = (Long)session.createQuery("select count(ep.serviceRenderedId) from EpisodeServiceRenderedTbl ep where  ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.deleteFlag=1 and ep.serviceAvail=1 ").uniqueResult();
			apportionmentCount = (Long)session.createQuery("select count(p.paymentApportionmentId) from PatientPaymentApportionmentTbl p where p.patientContribution=0 and p.tpa1Contribution>0 and  p.episodeDetailsTbl.episodeId='"+episodeId+"' ").uniqueResult();
			if(servicesCount!=null && apportionmentCount!=null){
				if(servicesCount.intValue()==apportionmentCount.intValue()){
					flag = true;
				}
			}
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
		return flag;
	} 
	public void generateSelfAndPayerBillInSinglePrint(PatientMainMenuVO vo0,HttpServletRequest request,String patientId,String episodeId){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			EpisodePayerPlanTbl epdPlan = util.getActivePayerPlanForPatient(vo0.getPatientId(), vo0.getEpisodeId());
			ArrayList payerlist1 = fetchPayers(vo0,null);
			Iterator iterator =	payerlist1.iterator();
			PatientMainMenuVO bean = null;
			String prepareBy ="";
			byte[] barcode1;
            String barCodeConvert =null;
            int deptId2			  = 0;
            String EmpCode   = "";
        	String   empId=    "";
			while(iterator.hasNext()){
				bean = (PatientMainMenuVO)iterator.next();
			}
			if(bean != null ){
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
				bean.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
			}
			if(epdPlan!=null && epdPlan.getCreditLimit()!=null){
				bean.setPayerApprovalAmount(epdPlan.getCreditLimit());
			}
			if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equalsIgnoreCase("")){
				prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			}
			
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double billAmount   =   0.00;
			double balanceAmount=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("ipd")){
				encType="IN-PATIENT";
			}else{
				encType="DAY CARE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			com.lowagie.text.Document document 		=	new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"SelfAndPayerBill.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			HeaderFooter footer = new HeaderFooter(new Phrase("DATE  :  "+sdf2.format(new Date(System.currentTimeMillis())),new Font(Font.TIMES_ROMAN, 8,Font.BOLD,Color.BLACK) ),false);
			footer.setBorder(0);
			footer.setAlignment( com.lowagie.text.Element.ALIGN_LEFT);
			document.setFooter(footer);
			document.open();
			document.add(new Paragraph("\n"));
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
				empId=episodeDetailsTbl.getEmpDetailsTbl().getEmpCode();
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);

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
			n1M1.setPaddingLeft(150);

			
			Image qrimgH2;
			int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH2 = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
			qrimgH2.scaleToFit(520, 720);
       			qrimgH2.setAbsolutePosition(10, 500); 
       			qrimgH2.setLeft(0f);
       			qrimgH2.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg2 = new PdfPCell();
	    	n11HHImg2.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg2.setFixedHeight(85f);
	    	n11HHImg2.addElement(qrimgH2);
			
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			
			PdfPCell n11HHImg22 = new PdfPCell();
			n11HHImg22.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg2);
			
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
		    Paragraph pForm	;
		    if(request.getParameter("billDetailsOnlyFlag")!=null && !request.getParameter("billDetailsOnlyFlag").equals("") && request.getParameter("billDetailsOnlyFlag").equals("1")){
		    	if(receiptId!=null && !receiptId.equals("")){
					 pForm			=	new Paragraph(encType+" BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
			}else{
				if(receiptId!=null && !receiptId.equals("")){
					 pForm			=	new Paragraph(encType+" FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
			}
			
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.3f,0.30f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(Rectangle.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell p1 =	new PdfPCell(new Paragraph("Patient ID " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p3 =	new PdfPCell(new Paragraph("Bill No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p4 =	new PdfPCell(new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p1.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p3.disableBorderSide(Rectangle.BOX);
			p4.disableBorderSide(Rectangle.BOX);
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			PdfPCell  p5 =	new PdfPCell(new  Paragraph("Episode ID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getEpisodeId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p7 =	new PdfPCell(new  Paragraph("Bill Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p8 =	new PdfPCell(new  Paragraph(""+bean.getDischargeDate(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p5.disableBorderSide(Rectangle.BOX);
			p6.disableBorderSide(Rectangle.BOX);
			p7.disableBorderSide(Rectangle.BOX);
			p8.disableBorderSide(Rectangle.BOX);
			table.addCell(p5);
			table.addCell(p6);
			table.addCell(p7);
			table.addCell(p8);
			
			PdfPCell  p9 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p10 =	new PdfPCell(new  Paragraph(""+bean.getPatientName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p11=	new PdfPCell(new  Paragraph("Age/Gender ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  p12=	new PdfPCell(new  Paragraph(""+bean.getAge()+"/"+bean.getGender(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p9.disableBorderSide(Rectangle.BOX);
			p10.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			p12.disableBorderSide(Rectangle.BOX);
			table.addCell(p9);
			table.addCell(p10);
			table.addCell(p11);
			table.addCell(p12);
			
			PdfPCell p13 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p14 =	new PdfPCell(new  Paragraph(""+bean.getAdmitDate()+" "+bean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			String lable = "";
			String lableValue = "";
			if(bean.getDeathDate()!=null && !bean.getDeathDate().equals("")){
				lable = "Expired Date ";
				lableValue = bean.getDeathDate();
			}else{
				lable = "Discharge Date ";
				lableValue = bean.getMedicalDischargeDate();
			}
			PdfPCell p15 =	new PdfPCell(new  Paragraph(lable,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p16 =	new PdfPCell(new  Paragraph(lableValue,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p13.disableBorderSide(Rectangle.BOX);
			p14.disableBorderSide(Rectangle.BOX);
			p15.disableBorderSide(Rectangle.BOX);
			p16.disableBorderSide(Rectangle.BOX);
			table.addCell(p13);
			table.addCell(p14);
			table.addCell(p15);
			table.addCell(p16);
			
			PdfPCell p17 =	new PdfPCell(new  Paragraph("Doctor Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p18 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p19=	new PdfPCell(new  Paragraph("BedCat/Bed No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p20=	new PdfPCell(new  Paragraph(bean.getRoomName()+"/"+bean.getBedName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			p19.disableBorderSide(Rectangle.BOX);
			p20.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			table.addCell(p19);
			table.addCell(p20);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			p21.disableBorderSide(Rectangle.BOX);
			p22.disableBorderSide(Rectangle.BOX);
			p23.disableBorderSide(Rectangle.BOX);
			p24.disableBorderSide(Rectangle.BOX);
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){
				PdfPCell p41 =	new PdfPCell(new  Paragraph("Payment Mode ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p42 =	new PdfPCell(new  Paragraph(""+bean.getPaymentMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p43 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell p44 =	new PdfPCell(new  Paragraph( "",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				p41.disableBorderSide(Rectangle.BOX);
				p42.disableBorderSide(Rectangle.BOX);
				p43.disableBorderSide(Rectangle.BOX);
				p44.disableBorderSide(Rectangle.BOX);
				table.addCell(p41);
				table.addCell(p42);
				table.addCell(p43);
				table.addCell(p44);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.75f,0.20f,0.12f,0.20f,0.25f,0.25f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  d1	=	new PdfPCell(new Paragraph("DESCRIPTION ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d1.disableBorderSide(Rectangle.RIGHT);
			d1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
			PdfPCell  d2  	=	new PdfPCell(new Paragraph("DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d2.disableBorderSide(Rectangle.LEFT);
			d2.disableBorderSide(Rectangle.RIGHT);
			d2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d3 	=	new PdfPCell(new Paragraph("QTY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d3.disableBorderSide(Rectangle.LEFT);
			d3.disableBorderSide(Rectangle.RIGHT);
			d3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d4  	=	new PdfPCell(new Paragraph("RATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d4.disableBorderSide(Rectangle.LEFT);
			d4.disableBorderSide(Rectangle.RIGHT);
			d4.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			PdfPCell  d5  	=	new PdfPCell(new Paragraph("CODE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d5.disableBorderSide(Rectangle.LEFT);
			d5.disableBorderSide(Rectangle.RIGHT);
			d5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
			PdfPCell  d6  	=	new PdfPCell(new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			d6.disableBorderSide(Rectangle.LEFT);
			d6.setHorizontalAlignment(PdfCell.ALIGN_RIGHT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			table1.addCell(d5);
			table1.addCell(d6);
			boolean gstFlag=false;
			LinkedHashMap<String,ArrayList> ht		=	getDetailsForPatientAndPayerApportion(bean.getEpisodeId());
			if(ht!=null && ht.size()>0){//If Payer Apportionment is done
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					double subTotal=0.00;
					if(groupId.toString().equals("166")){
						ArrayList<PatientPaymentApportionmentTbl> pharmacyList =	ht.get(groupId);
						Collections.sort(pharmacyList, new Comparator<PatientPaymentApportionmentTbl>() {
						    public int compare(PatientPaymentApportionmentTbl ep1, PatientPaymentApportionmentTbl ep2) {
						    	return ep1.getEpisodeServiceRenderedTbl().getGeneratedDate().compareTo(ep2.getEpisodeServiceRenderedTbl().getGeneratedDate());
						    }
						});
						int serCount=0;
						Hashtable<String,ArrayList<PharmacyVO>> pharHt = null;
						pharHt = util.getStoreWisePharmacyForPatientApportion(pharmacyList);
						Iterator it = pharHt.keySet().iterator();
						boolean storeDisplay = false;
						while(it.hasNext()){
							String storeDesc = it.next().toString();
							double storeWiseTotalAmt = 0;
							if(serCount==0){
								PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph("PHARMACY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
								matGroupHead.setColspan(6);
								matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								matGroupHead.setBorder(PdfCell.NO_BORDER);
								table1.addCell(matGroupHead);
								serCount++;
							}
							ArrayList<PharmacyVO> pharmacyStoreWiseList = pharHt.get(storeDesc);
							if(pharmacyStoreWiseList!=null && pharmacyStoreWiseList.size()>0){
								if(storeDesc!=null && !storeDesc.equals("") && storeDisplay){
									PdfPCell  store	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
									store.setColspan(6);
									store.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									store.setBorder(PdfCell.NO_BORDER);
									table1.addCell(store);
								}
								for(PharmacyVO vo:pharmacyStoreWiseList){
										PdfPCell  bed1		=	new PdfPCell(new Paragraph(vo.getMaterialDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed1.setBorder(PdfCell.NO_BORDER);
										bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
										PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(vo.getGenDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed2.setBorder(PdfCell.NO_BORDER);
										bed2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed3 		=	new PdfPCell(new Paragraph(vo.getQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed3.setBorder(PdfCell.NO_BORDER);
										bed3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(vo.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed4.setBorder(PdfCell.NO_BORDER);
										bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										PdfPCell  bed5  	=	new PdfPCell(new Paragraph(vo.getServiceCode(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed5.setBorder(PdfCell.NO_BORDER);
										bed5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
										PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(vo.getPatientContribution()+vo.getPayerContribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
										bed6.setBorder(PdfCell.NO_BORDER);
										bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										table1.addCell(bed1);
										table1.addCell(bed2);
										table1.addCell(bed3);
										table1.addCell(bed4);
										table1.addCell(bed5);
										table1.addCell(bed6);
										subTotal=subTotal+(vo.getPatientContribution()+vo.getPayerContribution());
										storeWiseTotalAmt = storeWiseTotalAmt+(vo.getPatientContribution()+vo.getPayerContribution());
								}
								//Store wise sub total
								if(storeDisplay) {
								PdfPCell  storeWiseSubTot	=	new PdfPCell(new Paragraph(storeDesc.toUpperCase()+" TOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
								storeWiseSubTot.setColspan(5);
								storeWiseSubTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								storeWiseSubTot.setBorder(PdfCell.NO_BORDER);
								PdfPCell  StoreWiseSubTotAmt  	=	new PdfPCell(new Paragraph(df.format(storeWiseTotalAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								StoreWiseSubTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								StoreWiseSubTotAmt.disableBorderSide(Rectangle.LEFT);
								StoreWiseSubTotAmt.disableBorderSide(Rectangle.RIGHT);
								table1.addCell(storeWiseSubTot);
								table1.addCell(StoreWiseSubTotAmt);
								}
							}
						}
					}else{
						List<PatientPaymentApportionmentTbl> serviceList				=	ht.get(groupId);
						Collections.sort(serviceList, new Comparator<PatientPaymentApportionmentTbl>() {
						    public int compare(PatientPaymentApportionmentTbl ep1, PatientPaymentApportionmentTbl ep2) {
						    	return ep1.getEpisodeServiceRenderedTbl().getGeneratedDate().compareTo(ep2.getEpisodeServiceRenderedTbl().getGeneratedDate());
						    }
						});
						int serCount=0;
						String genDate="";
						String serviceAlias="";
						String serviceCode="";
						String surgeonName="";
						for(PatientPaymentApportionmentTbl ep:serviceList){
								if(serCount==0){
									PdfPCell  matGroupHead	=	new PdfPCell(new Paragraph(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
									matGroupHead.setColspan(6);
									matGroupHead.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									matGroupHead.setBorder(PdfCell.NO_BORDER);
									table1.addCell(matGroupHead);
									serCount++;
								}
								genDate="";
								serviceAlias="";
								serviceCode="";
								surgeonName = "";
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("LUXT000001")){
									genDate = "";
								}else if(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
									genDate = sdf1.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
								}
								
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DROP000021")){
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl()!=null){
											serviceAlias	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterTitleTbl().getTitleDesc();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getFirstName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMiddleName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName()!=null){
											serviceAlias	=	serviceAlias+" "+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getLastName();
										}
										if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId()!=null){
											serviceAlias	=	serviceAlias+","+ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getMasterDepartmentTblByDeptId().getDepartmentDesc();
										}
									}else{
										if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
											serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
										}else{
											serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}
								}else if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
									if(ep.getEpisodeServiceRenderedTbl().getMasterBedTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
										serviceAlias = ep.getEpisodeServiceRenderedTbl().getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
										serviceAlias = serviceAlias+" ("+ep.getEpisodeServiceRenderedTbl().getMasterBedTbl().getBedName()+")";
										serviceAlias = serviceAlias+" BED CHARGES";
									}else{
										if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
											serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
										}else{
											serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}
								}else if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl() != null && (ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS"))){
									if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
									}else{
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
									if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null){
										surgeonName = util.getDoctorFullName(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy());
										serviceAlias = serviceAlias+" ("+surgeonName+" )";
									}
								}else{
									if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !ep.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
									}else{
										serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
								if(ep.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
									serviceCode=ep.getEpisodeServiceRenderedTbl().getServiceCode();
								}
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(serviceAlias,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph(genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed2.setBorder(PdfCell.NO_BORDER);
								bed2.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								int qty = 0;
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("BEDC000001")) {
									if(ep.getConfirmedQty() != null && ep.getConfirmedQty() > 0)
										qty = ep.getConfirmedQty();
									else
										qty = ep.getQuantity();
								}else {
									qty = ep.getConfirmedQty();
								}
								PdfPCell  bed3 		=	new PdfPCell(new Paragraph(qty+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed3.setBorder(PdfCell.NO_BORDER);
								bed3.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed4 = null;
								if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("BEDC000001")){
									double price = 0;
									if(ep.getConfirmedQty() !=null && ep.getConfirmedQty() > 0 )
										price = (ep.getPatientContribution()+ep.getTpa1Contribution())/ep.getConfirmedQty();
									bed4  	=	new PdfPCell(new Paragraph(df.format(price),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								}else{
									bed4  	=	new PdfPCell(new Paragraph(df.format(ep.getEpisodeServiceRenderedTbl().getServicePrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								}
								bed4.setBorder(PdfCell.NO_BORDER);
								bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								PdfPCell  bed5  	=	new PdfPCell(new Paragraph(serviceCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed5.setBorder(PdfCell.NO_BORDER);
								bed5.setHorizontalAlignment(PdfCell.ALIGN_CENTER);
								PdfPCell  bed6  	=	new PdfPCell(new Paragraph(df.format(ep.getPatientContribution()+ep.getTpa1Contribution()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed6.setBorder(PdfCell.NO_BORDER);
								bed6.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								table1.addCell(bed1);
								table1.addCell(bed2);
								table1.addCell(bed3);
								table1.addCell(bed4);
								table1.addCell(bed5);
								table1.addCell(bed6);
								subTotal=subTotal+(ep.getPatientContribution()+ep.getTpa1Contribution());
						}
					}
					if(subTotal>0){
						PdfPCell  subTot	=	new PdfPCell(new Paragraph("SUBTOTAL",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						subTot.setColspan(5);
						subTot.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTot.setBorder(PdfCell.NO_BORDER);
						PdfPCell  subTotAmt  	=	new PdfPCell(new Paragraph(df.format(subTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						subTotAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						subTotAmt.disableBorderSide(Rectangle.LEFT);
						subTotAmt.disableBorderSide(Rectangle.RIGHT);
						table1.addCell(subTot);
						table1.addCell(subTotAmt);
						billAmount=billAmount+subTotal;
						gstFlag=true;
					}
				}
			}
			document.add(table1);
			document.add(new Paragraph("____________________________________________________________________________________"));
			Object[] obj = getPayerAmount(bean.getEpisodeId());
			double patAmt = 0.00;
			double payerAmt = 0.00;
			if(obj!=null && obj.length>0 && obj[0]!=null){
				patAmt = Double.parseDouble(obj[0].toString());
			}
			if(obj!=null && obj.length>1 && obj[1]!=null){
				payerAmt = Double.parseDouble(obj[1].toString());
			}
			Double payerDueAmt = 0d;
			float[] widthsDR1={0.20f,0.40f,0.38f,0.01f,0.28f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table2.setWidthPercentage(100);
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("TOTAL AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(billAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at.disableBorderSide(Rectangle.BOX);
			table2.addCell(at);
			
			double cgstCash=0.00;
			double sgstCash=0.00;
			double gstCash=0.00;
			
			double cgstPayer=0.00;
			double sgstPayer=0.00;
			double gstPayer=0.00;
			
				ArrayList finalList = new ArrayList();
				ArrayList patientPayAppMain =(ArrayList)util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId().toString());
				
				finalList = util.getTableDetailsOrderByFourConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId(), "msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId", "116", "serviceAvail", "1", "deleteFlag", "1", "serviceRenderedId");				
				Iterator serIt	=	finalList.iterator();
					while (serIt.hasNext()) {
						EpisodeServiceRenderedTbl  type = (EpisodeServiceRenderedTbl) serIt.next();
						PatientServiceWiseGstTbl type1		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", type.getServiceRenderedId(), 0);

						if(patientPayAppMain!=null && !patientPayAppMain.equals("") && patientPayAppMain.size()>0){
						PatientPaymentApportionmentTbl patientPayApp=(PatientPaymentApportionmentTbl)util.getObject("PatientPaymentApportionmentTbl", "episodeServiceRenderedTbl.serviceRenderedId", type.getServiceRenderedId().toString(), 0, 0);
						if(patientPayApp!=null && !patientPayApp.equals("") && patientPayApp.getPatientContribution()>0.0 && gstFlag){
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
									&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
											type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								
								cgstCash=cgstCash+type1.getCgstPercentage();
								sgstCash=sgstCash+type1.getSgstPercentage();
								gstCash=cgstCash+sgstCash;
								
							}
						}else{
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
									&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
											type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								
								cgstPayer=cgstPayer+type1.getCgstPercentage();
								sgstPayer=sgstPayer+type1.getSgstPercentage();
								gstPayer=cgstPayer+sgstPayer;
								
							}
						}
					}else{

						if(gstFlag){
							if(type1!=null && type1.getCgstPercentage()>0 && type1.getSgstPercentage()>0 && type.getServicePrice()>4999 && type.getMasterBedTbl().getNursingCategoryTbl()!=null 
									&& type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!=null && 
											type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode()!=null &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
								&& !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
								!type.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								
								cgstCash=cgstCash+type1.getCgstPercentage();
								sgstCash=sgstCash+type1.getSgstPercentage();
								gstCash=cgstCash+sgstCash;
							}
						}
					}
				}
			
			
			if((cgstCash!=0.00 && cgstCash>0.00) || (sgstPayer!=0.00 && sgstPayer>0.00)){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("ON BED CHARGES ABOVE RS 5000/-",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("CGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atC  =new PdfPCell(new Paragraph(""+df.format(cgstCash+cgstPayer),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atC.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atC.disableBorderSide(Rectangle.BOX);
				table2.addCell(atC);
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("OTHER THAN ICU BED (HSN CODE: 94029010)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SGST @ 2.5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  atS  =new PdfPCell(new Paragraph(""+df.format(sgstCash+sgstPayer),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				atS.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				atS.disableBorderSide(Rectangle.BOX);
				table2.addCell(atS);
			}
			
			if(vo0.getIsOnlyBillDetails()==1){
				document.add(table2);
			}else{
				if(patAmt>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("SELF AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(patAmt+gstCash),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				if(bean.getDiscAmount()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("DISCOUNT AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				if((patAmt-bean.getDiscAmount())>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("SELF PAYABLE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(patAmt+gstCash-bean.getDiscAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("RECEIPT   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  at3  =new PdfPCell(new Paragraph(""+df.format(bean.getAmtReceived()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				at3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				at3.disableBorderSide(Rectangle.BOX);
				table2.addCell(at3);
				
				if(bean.getLessRefund()>0){
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("REFUND   ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  at5  =new PdfPCell(new Paragraph(""+df.format(bean.getLessRefund()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					at5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					at5.disableBorderSide(Rectangle.BOX);
					table2.addCell(at5);
				}
				balanceAmount	=	(patAmt+bean.getLessRefund()+gstCash)-(bean.getAmtReceived()+bean.getDiscAmount());	
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("SELF BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  ba  =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				ba.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				ba.disableBorderSide(Rectangle.BOX);
				table2.addCell(ba);
				
				if(payerAmt>0){
					payerDueAmt = payerAmt;
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph("PAYER DUE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  dt  =new PdfPCell(new Paragraph(" "+df.format(payerAmt+gstPayer),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					dt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					dt.disableBorderSide(Rectangle.BOX);
					table2.addCell(dt);
				}
				document.add(table2);
				
				float[] widthsCo={0.20f,0.40f,0.38f,0.01f,0.28f};
				PdfPTable table3 = new PdfPTable(widthsCo);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table3.setWidthPercentage(100);
				CoPayerBillTbl coPayBean= (CoPayerBillTbl)util.getObjectWithTwoConditions("CoPayerBillTbl","episodeDetailsTbl.episodeId",bean.getEpisodeId(),"activeFlag","1");
				if(coPayBean != null){
					if(coPayBean.getCoPayLabel()!= null && !coPayBean.getCoPayLabel().equals("")) {
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getCoPayLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  copayAmt    = new PdfPCell(new Paragraph(df.format(coPayBean.getCoPayAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						copayAmt.disableBorderSide(Rectangle.BOX);
						copayAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(copayAmt);
						
					}
					if(coPayBean.getMouLabel()!= null && !coPayBean.getMouLabel().equals("")) { 
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getMouLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  mouAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getMouAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						mouAmt.disableBorderSide(Rectangle.BOX);
						mouAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(mouAmt);
					}
					if(coPayBean.getDiffAmtLabel()!= null && !coPayBean.getDiffAmtLabel().equals("")) {
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getDiffAmtLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  diffAmt     = new PdfPCell(new Paragraph(df.format(coPayBean.getDiffAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						diffAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						diffAmt.disableBorderSide(Rectangle.BOX);
						table3.addCell(diffAmt);
					}
					if(coPayBean.getSplConLabel()!= null && !coPayBean.getSplConLabel().equals("")) { 
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(coPayBean.getSplConLabel(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  splAmt      = new PdfPCell(new Paragraph(df.format(coPayBean.getSplConAmt()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						splAmt.disableBorderSide(Rectangle.BOX);
						splAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						table3.addCell(splAmt);
					}				
					if(coPayBean.getOrganizationDueAmt()!= null ) {		
						payerDueAmt = coPayBean.getOrganizationDueAmt();
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph("PAYER DUE AMT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  orgAmt     = new PdfPCell(new Paragraph(df.format(payerDueAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						orgAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						orgAmt.disableBorderSide(Rectangle.BOX);
						table3.addCell(orgAmt);
					}
				}
				
				Double corporateAdjAmt = getCorporatePaymentAmt(bean.getEpisodeId());
				if(corporateAdjAmt!=null && corporateAdjAmt>0){
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("CORPORATE ADJUSTMENT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  corporateAmt     = new PdfPCell(new Paragraph(df.format(corporateAdjAmt+gstPayer),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					corporateAmt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					corporateAmt.disableBorderSide(Rectangle.BOX);
					table3.addCell(corporateAmt);
					//Net Balance
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph("NET BALANCE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  netBal     = new PdfPCell(new Paragraph(df.format(Math.round(payerDueAmt+gstPayer-corporateAdjAmt)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					netBal.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					netBal.disableBorderSide(Rectangle.BOX);
					table3.addCell(netBal);
				}
				document.add(table3);
				document.add(new Paragraph("\n"));
				
				if(bean.getAmtReceived()>0){
					/* Receipt Details Start */
					ArrayList<MultiModeVO> modeList = getReceiptDetails(bean.getEpisodeId());
					double totAmount = 0;
					if(modeList!=null && modeList.size()>0){
						
						Paragraph para1 =new  Paragraph("Receipt / Payment Details",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
						para1.setAlignment(Paragraph.ALIGN_LEFT);
						document.add(para1);
						document.add(new Paragraph("\n"));
						float[] widths1 = {0.13f,0.13f,0.13f,0.13f};
						 
						PdfPTable table11 = new PdfPTable(widths1);
						table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table11.setWidthPercentage(100);
						table11.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
						PdfPCell  d11	=	new PdfPCell(new Paragraph("Receipt No.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d11.disableBorderSide(Rectangle.LEFT);
						d11.disableBorderSide(Rectangle.RIGHT);
						d11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d22  	=	new PdfPCell(new Paragraph("Receipt Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d22.disableBorderSide(Rectangle.LEFT);
						d22.disableBorderSide(Rectangle.RIGHT);
						d22.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d33 	=	new PdfPCell(new Paragraph("Payment Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d33.disableBorderSide(Rectangle.LEFT);
						d33.disableBorderSide(Rectangle.RIGHT);
						d33.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						
						PdfPCell  d44  	=	new PdfPCell(new Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d44.disableBorderSide(Rectangle.LEFT);
						d44.disableBorderSide(Rectangle.RIGHT);
						d44.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						table11.addCell(d11);
						table11.addCell(d22);
						table11.addCell(d33);
						table11.addCell(d44);
						
						for (MultiModeVO multiModeVO : modeList) {
							PdfPCell  bed1		=	new PdfPCell(new Paragraph(multiModeVO.getReceiptNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed1.setBorder(PdfCell.NO_BORDER);
							bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(multiModeVO.getReceiptDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed2.setBorder(PdfCell.NO_BORDER);
							bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed3 		=	new PdfPCell(new Paragraph(multiModeVO.getMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed3.setBorder(PdfCell.NO_BORDER);
							bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
							
							PdfPCell  bed4  	=	new PdfPCell(new Paragraph(df.format(multiModeVO.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							bed4.setBorder(PdfCell.NO_BORDER);
							bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							totAmount = totAmount+multiModeVO.getAmount();
							table11.addCell(bed1);
							table11.addCell(bed2);
							table11.addCell(bed3);
							table11.addCell(bed4);
						}
						//Refund details
						if(bean.getLessRefund()>0){
							ArrayList<CreditNoteTbl> cList = util.tableDetails("CreditNoteTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeId());
							if(cList!=null && cList.size()>0){
								for (CreditNoteTbl cBean : cList) {
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(cBean.getCreditNoteId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed1.setBorder(PdfCell.NO_BORDER);
									bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed2  	=	new PdfPCell(new Paragraph(sdf1.format(cBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed2.setBorder(PdfCell.NO_BORDER);
									bed2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed3 		=	new PdfPCell(new Paragraph(cBean.getPayMode().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed3.setBorder(PdfCell.NO_BORDER);
									bed3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
									
									PdfPCell  bed4  	=	new PdfPCell(new Paragraph("-"+df.format(cBean.getCreditNoteAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
									bed4.setBorder(PdfCell.NO_BORDER);
									bed4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
									totAmount = totAmount-cBean.getCreditNoteAmount();
									table11.addCell(bed1);
									table11.addCell(bed2);
									table11.addCell(bed3);
									table11.addCell(bed4);
								}
							}
						}
						document.add(table11);
						
						PdfPTable table111 = new PdfPTable(widths1);
						table111.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table111.setWidthPercentage(100);
						table111.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
						PdfPCell  d111	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d111.disableBorderSide(Rectangle.LEFT);
						d111.disableBorderSide(Rectangle.RIGHT);
						d111.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						PdfPCell  d222  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d222.disableBorderSide(Rectangle.LEFT);
						d222.disableBorderSide(Rectangle.RIGHT);
						d222.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						PdfPCell  d333 	=	new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d333.disableBorderSide(Rectangle.LEFT);
						d333.disableBorderSide(Rectangle.RIGHT);
						d333.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						PdfPCell  d444  	=	new PdfPCell(new Paragraph(""+df.format(totAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						d444.disableBorderSide(Rectangle.LEFT);
						d444.disableBorderSide(Rectangle.RIGHT);
						d444.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						
						table111.addCell(d111);
						table111.addCell(d222);
						table111.addCell(d333);
						table111.addCell(d444);
						
						document.add(table111);
					}
					/* Receipt Details & Refund Details END */
				}
				
				document.add(new Paragraph("\n"));
				
				PdfPTable table5 = new PdfPTable(widthsDR1);
				table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table5.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table5.setWidthPercentage(100);
				HttpSession sessionhttp		=	request.getSession(false);
				UserProfilesTbl user1	=	(UserProfilesTbl)sessionhttp.getAttribute("LoginDetails");
				prepareBy				=	"";
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getEmpCode()!=null){
					prepareBy				=	prepareBy+""+user1.getEmpDetailsTbl().getEmpCode();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					prepareBy				=	prepareBy+" - "+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
					prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getFirstName();
				}
				if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
					prepareBy				=	prepareBy+" "+user1.getEmpDetailsTbl().getLastName();
				}
				table5.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table5.addCell(new Paragraph(": "+prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table5.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table5.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table5.addCell(new Paragraph(" "+bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				document.add(table5);
				
				PdfPTable table4 = new PdfPTable(widthsDR1);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				table4.setWidthPercentage(100);
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					EmpCode				=	EmpCode+" - "+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					EmpCode				=	EmpCode+" "+user.getEmpDetailsTbl().getLastName();
				}
				table4.addCell(new Paragraph("PRINTED BY  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table4.addCell(new Paragraph(": "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table4.addCell(new Paragraph("PRINTED DATE ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table4.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				table4.addCell(new Paragraph(" "+sdf2.format(new Date(System.currentTimeMillis())),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				document.add(table4);
			}//OnlyBillDetails else
			
			document.add(new Paragraph("\n"));
			
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
            
			document.close();
			PdfReader reader = new PdfReader(str);
			String	str1 	 					=	  request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"TotalBill.pdf";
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
			request.setAttribute("detailedTotalPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"TotalBill");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	public LinkedHashMap<String, ArrayList> getDetailsForPatientAndPayerApportion(String episodeId){
		
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		Hashtable<String,PatientPaymentApportionmentTbl> htItr	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf 	= 		new SimpleDateFormat(util.getDateFormat());
		try{
			session.beginTransaction();
			List<PatientPaymentApportionmentTbl> servicesList	=	session.createQuery("from PatientPaymentApportionmentTbl e where  e.episodeDetailsTbl.episodeId='"+episodeId+"' order by e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc,e.episodeServiceRenderedTbl.generatedDate").list();
		    
		    
			session.getTransaction().commit();
			String matGrpId="";
			String servicePrice = "";
			int bedId = 0;
			for(PatientPaymentApportionmentTbl ep:servicesList){
				if(matGrpId==""){
					matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
					htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
				}else if(!matGrpId.equals("") && !ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){
					ht.put(matGrpId,new ArrayList(htItr.values()));
					matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
					htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
				}
				PatientPaymentApportionmentTbl epser	=	null;
				if("DROP000021".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
					String empCode	= "";
					if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
						empCode	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
					}
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							
							
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						
						
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}else if("BEDC000001".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					//Added extra this else if block for Omega Requiremnt for PATIENT ROOMS
					if(ep.getEpisodeServiceRenderedTbl().getMasterBedTbl()!=null){
						bedId = ep.getEpisodeServiceRenderedTbl().getMasterBedTbl().getBedId();
					}else{
						bedId = 0;
					}
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+epser.getPatientContribution()+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						EpisodeServiceRenderedTbl epServBean = ep.getEpisodeServiceRenderedTbl();
						if(epServBean!=null){
							double setServicePrice = 0;
							if(epServBean.getConfirmedQty() != null && epServBean.getConfirmedQty() > 0)
							setServicePrice = ep.getPatientContribution()/epServBean.getConfirmedQty();
							epServBean.setServicePrice(setServicePrice);							ep.setEpisodeServiceRenderedTbl(epServBean);
						}
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+bedId+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}else if("LUXT000001".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ 
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice())){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice()); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+epser.getEpisodeServiceRenderedTbl().getServicePrice();
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice();
						if(epserKey.equals(epKey)){ 
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice(),epser);
					} else {
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice(),ep);
					}
				}else {//For Normal services
					servicePrice = "";
					if(ep.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
						servicePrice  = ep.getEpisodeServiceRenderedTbl().getServicePrice().toString();
					}
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 	
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						//htItr.remove(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()));
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						//htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}
			}//main list
			if(htItr!=null && htItr.size()>0){ //For loop last value 
				ht.put(matGrpId,new ArrayList(htItr.values()));
			}
			if(ht!=null && ht.size()>0){
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			if(session.isOpen()){
				session.getTransaction().rollback();
			}
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	public ArrayList<MultiModeVO> getReceiptDetails(String episodeId){
 		
 		ArrayList<MultiModeVO> list = null;
 		MultiModeVO bean = null;
 		Session session = HibernateUtil.getSessionFactory().openSession();
 		try {
			session.beginTransaction();
			List<Object[]> objs = (List<Object[]>)session.createQuery("select paymentDetailsTbl.receiptId,paymentDetailsTbl.generatedDate,masterPaymentModeTbl.paymentModeDesc,amount from MultiModePaymentDetailsTbl where paymentDetailsTbl.episodeDetailsTbl.episodeId='"+episodeId+"' order by paymentDetailsTbl.generatedTime desc").list();
			if(objs!=null){
				list = new ArrayList<MultiModeVO>();
				for (Object[] objects : objs) {
					bean = new MultiModeVO();
					if(objects[0]!=null){
						bean.setReceiptNo(objects[0].toString());
					}
					if(objects[1]!=null){
						bean.setReceiptDate((Date)objects[1]);
					}
					if(objects[2]!=null){
						bean.setMode(objects[2].toString());
					}
					if(objects[3]!=null){
						bean.setAmount((Double)objects[3]);
					}
					list.add(bean);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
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
	/**
	 * @param episodeId
	 * @return
	 */
	public Double getCorporatePaymentAmt(String episodeId){
		
		Double corporateAmt	=	null;
		Session session	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			corporateAmt = (Double)session.createQuery("select  (tds+discount+disallowance+payAmount+deductions) from CorporatePaymentTbl where episodeDetailsTbl.episodeId=:episodeId").setParameter("episodeId", episodeId).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return corporateAmt;
	}
	
}