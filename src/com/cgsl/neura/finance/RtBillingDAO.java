package com.cgsl.neura.finance; 

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.BedChargesVO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PharmacyDetailsVO;
import com.cgsl.neura.bean.PrintVO;
import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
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
 * 
 * @author RAMAKRISHNA REDDY
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","unused","deprecation"})
public class RtBillingDAO {
	org.apache.log4j.Logger	log					=	Logger.getLogger(RtBillingDAO.class);
	Utility util								= 	Utility.getInstance();
	String patId	=	null;
	String stockId	=	null;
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
			double count2						=	0;
			double count						=	0;
			double count1						=	0;
			double count3						=	0;
			double count8						=	0;
			String count4						=	"";
			String count5						=	"";
			String count6						=	"";
			String fdBy							=	"";
			String medicalDischageDate			=	"";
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
				String authQuery				=	"select sum(e.servicePrice) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.authorizeFlag='1'" ;
				authList						=	(ArrayList)session.createQuery(authQuery).list();
				Iterator authIt					=	authList.iterator();
				Double authorizedAmt			=	0.0;	
				while(authIt.hasNext()){
					authorizedAmt				=	(Double)authIt.next();
				}
				
				pbill.setAuthAmt(authorizedAmt);
				if(ipPAckServiceList!=null && ipPAckServiceList.size()>0){
					double billAmt=0.00;
					for(EpisodeServiceRenderedTbl ep:ipPAckServiceList){
						billAmt=billAmt+(ep.getConfirmedQty()*ep.getServicePrice());
					}
					count8=billAmt;
				}else{
					String epsQuery					=	"select sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+episodeID+"' and e.deleteFlag=1";
					epsQueryList					=	(ArrayList)session.createQuery(epsQuery).list();
					Iterator eit					=	epsQueryList.iterator();
					if(eit.hasNext()){	
						Double obj				=	(Double)eit.next();
						if(obj!=null){
							count8					= 	Double.parseDouble(obj.toString());
							
						}
					}
				}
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
				String payQuery					=	"select sum(p.totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+episodeID+"'";
				payQueryList					=	(ArrayList)session.createQuery(payQuery).list();
				Iterator payIt					=	payQueryList.iterator();
				if(payIt.hasNext()){
					Double obj					=	(Double)payIt.next();
					if(obj!=null){
						count3					=	obj;
					}
				}
				String pBillQuery				=	"select p.billNo,p.generatedDate from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+episodeID+"'";
				Object[] pObj					=	(Object[])session.createQuery(pBillQuery).uniqueResult();
				if(pObj!=null){
					count4						=	pObj[0].toString();
					pbill.setReceiptDate(sdf2.format((Date)pObj[1]));
				}
				SimpleDateFormat sdfP			=	new SimpleDateFormat("HH:mm a");
				String fQuery					=	"select generatedDate,generatedTime,generatedBy from FinancialDischargeTbl f where f.patientDetailsTbl.patientId='"+bean.getPatientId()+"' and f.episodeDetailsTbl.episodeId='"+episodeID+"'";
				Object[] obj					=	(Object[])session.createQuery(fQuery).uniqueResult();
				if(obj!=null){
					count5						=	sdf2.format((Date)obj[0]);
					count6						=	sdfP.format((Date)obj[1]);
					fdBy						=	obj[2].toString();
				}
				Double creditAmount				=	(Double)session.createQuery("select creditNoteAmount from CreditNoteTbl where patientDetailsTbl.patientId='"+bean.getPatientId()+"' and episodeDetailsTbl.episodeId='"+episodeID+"'").uniqueResult();
				if(creditAmount!=null){
					pbill.setLessRefund(creditAmount);
				}
				pbill.setPatientId(epd.getPatientDetailsTbl().getPatientId());
				pbill.setEpisodeId(epd.getEpisodeId());
				pbill.setEpisodeType(epd.getEpisodeType());
				String patientName="";
				if(epd.getPatientDetailsTbl().getMasterTitleTbl()!=null){
					patientName =	epd.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(epd.getPatientDetailsTbl().getFirstName()!=null){
					patientName	=	patientName+" "+epd.getPatientDetailsTbl().getFirstName();
				}
				if(epd.getPatientDetailsTbl().getMiddleName()!=null){
					patientName	=	patientName+" "+epd.getPatientDetailsTbl().getMiddleName();
				}
				if(epd.getPatientDetailsTbl().getLastName()!=null){
					patientName	=	patientName+" "+epd.getPatientDetailsTbl().getLastName();
				}
				pbill.setPatientName(patientName);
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
					pbill.setRefDoctor(epd.getRefDoctor());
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
				if(count4!=null){
					pbill.setReceiptNo(count4);										
				}else{
					pbill.setReceiptNo("");	
				}
				if(count5!=null){
					pbill.setDischargeDate(count5);										
				}else{
					pbill.setDischargeDate("");	
				}
				if(count6!=null){
					pbill.setDischargeTime(count6);										
				}else{
					pbill.setDischargeTime("");	
				}	
				if(fdBy!=null){
					pbill.setDischargeBy(fdBy);										
				}else{
					pbill.setDischargeBy("");	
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
							tpaCont1		=tpaCont1+pay.getTpa1Contribution();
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
	public ArrayList getServicesList(PatientMainMenuVO ptype,ArrayList<EpisodeServiceRenderedTbl> rtPackSerList){
		
		
		String s										=	"";
		ArrayList billlist								=	new ArrayList();
		ArrayList pepList								=	new ArrayList();
		ArrayList epList								=	new ArrayList();
		Session session		 							= 	HibernateUtil.getSessionFactory().openSession();
		try {				
			session.beginTransaction();	
			if(!ptype.getPayerGroupName().equalsIgnoreCase("Self")&& !ptype.getPayerGroupName().equalsIgnoreCase("")){	
				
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
					
					if(rtPackSerList!=null && rtPackSerList.size()>0){
						ArrayList<PrintVO> serviceGroupList=util.getTotalRtdPackageGroupWise(rtPackSerList);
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
				if(rtPackSerList!=null && rtPackSerList.size()>0){
					ArrayList<PrintVO> serviceGroupList=util.getTotalRtdPackageGroupWise(rtPackSerList);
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
			payHead.setTotalPatientAmount(bean.getTotalPatientAmount());
			payHead.setGeneratedDate(new Date());
			payHead.setGenerateTime(new Date());
			payHead.setGeneratedBy(genBy);
			int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
			
				if(list.size()>0){	
					id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(2444,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					String paid								=	util.getCurrentRunningNumberAndUpdateWithYear(2461,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					if(id!=null && id!=null){
						payHead.setBillNo(id);
						bean.setBillno(id);	
						if(paid!=null && paid!=null){
							payHead.setPbillNo(paid);
						}
						util.save(payHead); 
						if(!paid.equals("")){
							boolean updateStatus = updateInvoiceNo(bean.getPatientId(), bean.getEpisodeId(), paid);
						}
					}
				}else{	
					id 										= 	util.getCurrentRunningNumberAndUpdateWithYear(2435,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					if(id!=null && id!=""){
						payHead.setBillNo(id);
						bean.setBillno(id);	
						util.save(payHead); 
						if(!id.equals("")){
							boolean updateStatus = updateInvoiceNo(bean.getPatientId(), bean.getEpisodeId(),id);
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
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String 	receiptId	=	"";
		String encType		=	"";
		double billAmount=0.00;
		double dietAmount=0.00;
		double totalBillAmount=0.00;
		double balance=0.00;
		double refund=0.00;
		try{
			HttpSession session 	=	request.getSession(false);
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=pbean.getDischargeBy();
			}
			session.setAttribute("printPatientId", "RtBill"+pbean.getPatientId());
			if(pbean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RADIOTHERAPY PATIENT";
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
		//	tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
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
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+pbean.getAdmitDate()+" "+pbean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(pbean.getDischargeTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			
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
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+pbean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(pbean.getRefDoctor()!=null && !pbean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+pbean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForRTPrint(serviceList);
				Iterator en			=	ht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					PatientMainMenuVO type				=	ht.get(groupId);
					if(type.getSelfPayerAmount()>0){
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
				PdfPCell  at  =new PdfPCell(new Paragraph(""+df.format(totalBillAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((totalBillAmount-pbean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
				
				balance	=	(totalBillAmount+refund)	-(pbean.getAmtReceived()+pbean.getDiscAmount());	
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
			
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(pbean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] wg	=	{1f};
			PdfPTable gg 		= 	new PdfPTable(wg);
			gg.setWidthPercentage(100);
			PdfPCell sg = new PdfPCell(new Paragraph("************* Thank you for Choosing "+util.getHospitals()+"  *************",FontFactory.getFont("Calibri",9,Font.BOLDITALIC,Color.BLACK)));
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.setBackgroundColor(Color.LIGHT_GRAY);
			gg.addCell(sg);
			document.add(gg);
			
			document.close();
			request.setAttribute("generatePdfPrint", "Payment"+pbean.getPatientId()+""+pbean.getEpisodeId()+"CHL");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	//IP Cash Co Payer Contribution Summary
	public void generatePrintForPatContribution(PatientMainMenuVO pbean,String receiptID,ArrayList serviceList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String 	receiptId	=	"";
		String encType		=	"";
		double refund		=	0.00;
		double balance		=	0.00;
		try{
			String prepareBy		=	util.getLastUpdatedBy(pbean.getEpisodeId());	
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=pbean.getDischargeBy();
			}
			if(pbean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RADIOTHERAPY PATIENT";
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
			
			PdfPCell  b11 =	new PdfPCell(new  Paragraph("EncounterID ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Admission Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c21 =	new PdfPCell(new  Paragraph(""+pbean.getAdmitDate()+" "+pbean.getAdmitTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c31 =	new PdfPCell(new  Paragraph("Discharge Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c41 =	new PdfPCell(new  Paragraph(pbean.getDischargeTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
		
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
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+pbean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
		    }
			if(pbean.getRefDoctor()!=null && !pbean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+pbean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForRTPrint(serviceList);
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
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(pbean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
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
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String encType		=	"";
			String 	receiptId	=	"";
			double balance		=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RADIOTHERAPY PATIENT PACKAGE";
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
			Paragraph pForm	;
			if(receiptID!=null && !receiptID.equals("")){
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
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+bean.getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+receiptID,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			c11.disableBorderSide(Rectangle.BOX);
			c21.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c21);
			
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Doctor Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+bean.getConsultingDr(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			
			PdfPCell c111 =	new PdfPCell(new  Paragraph("Speciality :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c121 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c131 =	new PdfPCell(new  Paragraph("Payer:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c141 =	new PdfPCell(new  Paragraph( bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c111);
			table.addCell(c121);
			table.addCell(c131);
			table.addCell(c141);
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
				d3.disableBorderSide(Rectangle.ALIGN_CENTER);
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
				PdfPCell  at2  =new PdfPCell(new Paragraph(" "+df.format((bean.getBillAmount()-bean.getDiscAmount())),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
				
				balance	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount());	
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
			
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
			document.add(new Paragraph("\n"));
			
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
	}
	
	
	//IP Cash Package Co Payer Summary Print 
	public void generateCoPayerSummaryPrintForPackage(PatientMainMenuVO bean,String receiptID,ArrayList finList,HttpServletRequest request) {
		
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String userBy			=	"";
			String encType			=	"";
			String 	receiptId		=	"";
			double balance			=	0.00;
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}	
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RADIOTHERAPY PATIENT PACKAGE";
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
			PdfPCell c41 =	new PdfPCell(new  Paragraph(bean.getDischargeTime(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			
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
				PdfPCell  p5 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p6 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p5.disableBorderSide(Rectangle.BOX);
				p6.disableBorderSide(Rectangle.BOX);
				table.addCell(p5);
				table.addCell(p6);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p7 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p8 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widthsDR1={0.20f,0.40f,0.3f,0.01f,0.3f};
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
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
	public ArrayList generateRTDPackCashBill(RtdPackageHdrPatientTbl rtPack,ArrayList<EpisodeServiceRenderedTbl> serSubList){
		
		ArrayList finalList						=	new ArrayList();
		try{
			//tables used....
			PrintVO print			=	new PrintVO();
			if(rtPack.getRtdPackageHdrCustTbl().getPackageAlias()!=null){
				print.setHeaderName(rtPack.getRtdPackageHdrCustTbl().getPackageAlias());
			}else{
				print.setHeaderName(rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
			}
			print.setSerialNo(1);
			ArrayList headList=new ArrayList();
			PrintVO headVO			=	new PrintVO();
			for(EpisodeServiceRenderedTbl ep:serSubList){
				if(rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					if(ep.getServiceAlias()!=null){
						headVO.setServiceName(ep.getServiceAlias());
					}else{
						headVO.setServiceName(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					headVO.setAmount(ep.getServicePrice()*ep.getQuantity());
				}
			}
			if(headVO!=null){
				headList.add(headVO);
				print.setItemList(headList);
				finalList.add(print);
			}
			//Setting child package header and child details...
			PrintVO printSub			=	new PrintVO();
			printSub.setHeaderName("BEYOND PACKAGE CHARGES");
			printSub.setSerialNo(2);
			
			
			Hashtable<String,PrintVO> ht=new Hashtable<String, PrintVO>();
			for(EpisodeServiceRenderedTbl ep:serSubList){
				if(!rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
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
	public ArrayList generateRTDPackCorporateSummaryBill(RtdPackageHdrPatientTbl rtPack,PatientMainMenuVO pBean,ArrayList<PatientPaymentApportionmentTbl> serSubList){
		
		ArrayList finalList						=	new ArrayList();
		try{
			
			//Setting main package header and child details...
			for(PatientPaymentApportionmentTbl ep:serSubList){
				if(rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					PrintVO print			=	new PrintVO();
					if(rtPack.getRtdPackageHdrCustTbl().getPackageAlias()!=null){
						print.setHeaderName(rtPack.getRtdPackageHdrCustTbl().getPackageAlias());
					}else{
						print.setHeaderName(rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					print.setSerialNo(1);
					ArrayList headList=new ArrayList();
					PrintVO headVO			=	new PrintVO();
					if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
						headVO.setServiceName(ep.getEpisodeServiceRenderedTbl().getServiceAlias());
					}else{
						headVO.setServiceName(rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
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
				if(!rtPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					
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
			list								=	(ArrayList)session.createQuery(s).list();
			Iterator it 						=	list.iterator();
			SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
			while(it.hasNext()){
				PatientPaymentApportionmentTbl pay=	(PatientPaymentApportionmentTbl)it.next();
				PatientMainMenuVO ebill			=	new PatientMainMenuVO();
				ebill.setEpisodeServiceRenderedTbl(pay.getEpisodeServiceRenderedTbl());
				ebill.setServiceId(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				ebill.setQuantity(pay.getEpisodeServiceRenderedTbl().getConfirmedQty());
				if(pay.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getServiceAlias());
				}else{
					ebill.setSerName(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());;
				}
				ebill.setPatientContribution(pay.getPatientContribution());
				ebill.setGenDate(sdf.format(pay.getGeneratedDate()));
				ebill.setServiceGroup(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				ebill.setGroupID(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+pay.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
				if(disAmtByService!=null){
					ebill.setDiscAmount(disAmtByService);
				}else{
					ebill.setDiscAmount(0.00);
				}
				if(pay.getMsCustomerSpTblByTpa1PayerPlanId()!=null && pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode().equalsIgnoreCase(ptype.getPayerplanid())){
					ebill.setPayerplanid(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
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
	
	
	/**
	 * @param patientId
	 * @param episodeId
	 * @param serviceId
	 * @param mainmenu
	 * @return list
	 */
	public ArrayList serviceDetails(String patientId,String episodeId,String serviceId,PatientMainMenuVO mainmenu,ArrayList<EpisodeServiceRenderedTbl> rtPackSerList){
		
		ArrayList payerlist								=	new ArrayList();
		ArrayList epList								=	new ArrayList();
		ArrayList payList								=	new ArrayList();
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		int i=0;
		try {
			session.beginTransaction(); 
			if(!mainmenu.getPayerGroupName().equalsIgnoreCase("Self") && !mainmenu.getPayerGroupName().equalsIgnoreCase("")){											
				if(rtPackSerList!=null && rtPackSerList.size()>0){
					ArrayList<PrintVO> pList=util.getTotalRtdPackageGroupWise(rtPackSerList);
					for(PrintVO p:pList){
						if(p.getServiceGroupId().equalsIgnoreCase(serviceId)){
							epList=p.getItemDetailList();
						}
					}
				}else{
					String query	=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId="+serviceId+" and e.confirmedQty>0 and e.deleteFlag=1";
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
				if(rtPackSerList!=null && rtPackSerList.size()>0){
					ArrayList<PrintVO> pList=util.getTotalRtdPackageGroupWise(rtPackSerList);
					for(PrintVO p:pList){
						if(p.getServiceGroupId().equalsIgnoreCase(serviceId)){
							epList=p.getItemDetailList();
						}
					}
				}else{
					String query					=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId="+serviceId+" and e.confirmedQty>0 and e.deleteFlag=1";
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
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double billAmount	=	0.00;
			double balanceAmount=   0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerCHL.pdf";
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
		
			Paragraph pForm	;
			if(bean!=null && !receiptId.equals("")){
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
			
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPackagePatientApportion(bean.getEpisodeId());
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
				LinkedHashMap<String,ArrayList> sht		=	util.getDetailsForRTPrint(bean.getEpisodeId());
				Iterator en			=	sht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					if(groupId.equalsIgnoreCase("116")){
						ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	sht.get(groupId);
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
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
						//Except Emegency and other charges
						Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
						
						if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
								if(bedVO.getQuantity()*bedVO.getPrice()>0){
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
						}
						
						//Except Emegency and bed charges
						for(EpisodeServiceRenderedTbl ep:othBedList){
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
							}
						}
						
					}else{
						ArrayList<EpisodeServiceRenderedTbl> serviceList				=	sht.get(groupId);
						int serCount=0;
						for(EpisodeServiceRenderedTbl ep:serviceList){
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
									if(ep.getServiceAlias()!=null){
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
	public void generatePackageDetailedPrintForPayerSubmission(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> rtdPackSerList,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String encType		=	"";
			String 	receiptId	=	"";
			double balanceAmount=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT PACKAGE";
			}else{
				encType="DAY CARE PACKAGE";
			}
			com.lowagie.text.Document document 		=	new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerSubmission.pdf";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
			}
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPackagePrint(rtdPackSerList);
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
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
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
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
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
								if(ep.getServiceAlias()!=null){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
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
			
			double approvalAmount=bean.getPayerApprovalAmount();
			String approvalText="";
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
				
				double neAmt=bean.getBillAmount()-bean.getDiscAmount();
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
					balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bAmt+bean.getDiscAmount()+approvalAmount);
				}else{
					balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount()+approvalAmount);
				}
				
				approvalText	=	"CLAIMED AMOUNT ";
			}else{
				balanceAmount	=	bean.getBillAmount()-approvalAmount;
				approvalText	=	"APPROVAL AMOUNT ";
			}
			
			
			if(bean.getPayerApprovalAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(approvalText,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  pt  =new PdfPCell(new Paragraph(""+df.format(bean.getPayerApprovalAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				pt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				pt.disableBorderSide(Rectangle.BOX);
				table2.addCell(pt);
			}
			
				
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
	public void generatePrintForPackageCash(PatientMainMenuVO bean,ArrayList rtPackSerList,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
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
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
		     }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			d1.disableBorderSide(Rectangle.LEFT);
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
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPackagePrint(rtPackSerList);
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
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
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
							}
						}
					}
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					
				}else if(groupId.equalsIgnoreCase("Package Charges")){
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
									if(ep.getServiceAlias()!=null){
										serviceAlias=ep.getServiceAlias();
									}else{
										serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
								}
							}else{
								if(ep.getServiceAlias()!=null){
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
					}
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
								if(ep.getServiceAlias()!=null){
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
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			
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
	public void generateDetailedPrintForCoPayer(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType		=	"";
			double billAmount   =   0.00;
			double balanceAmount=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
			}else{
				encType="DAY CARE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "patient");
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CoPayerCHL.pdf";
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
			
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForPatientApportion(bean.getEpisodeId());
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
				LinkedHashMap<String,ArrayList> sht		=	util.getDetailsForRTPrint(bean.getEpisodeId());
				Iterator en			=	sht.keySet().iterator();
				while(en.hasNext()) {
					String groupId=en.next().toString();
					
					double subTotal=0.00;
					if(groupId.equalsIgnoreCase("116")){
						ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	sht.get(groupId);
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
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
						Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
						
						if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
								if(bedVO.getQuantity()*bedVO.getPrice()>0){
									PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
						}
						
						for(EpisodeServiceRenderedTbl ep:othBedList){
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
							}
						}
						
					}else{
						ArrayList<EpisodeServiceRenderedTbl> serviceList				=	sht.get(groupId);
						int serCount=0;
						for(EpisodeServiceRenderedTbl ep:serviceList){
							if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
									if(ep.getServiceAlias()!=null){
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
			
			balanceAmount	=	(billAmount+bean.getLessRefund())-(bean.getAmtReceived()+bean.getDiscAmount());	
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
	
	//IP Payer Submission Bill
	/**
	 * @param bean
	 * @param request
	 */
	public void generateDetailedPrintForPayerSubmission(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			String 	receiptId	=	"";
			String encType					=	"";
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "payer");
			}
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
			}else{
				encType="DAY CARE";
			}
			double balanceAmount=0.00;
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHLPayerSubmission.pdf";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			
			while(en.hasNext()) {
				String groupId=en.next().toString();
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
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
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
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
					}
					
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
								if(ep.getServiceAlias()!=null){
									serviceAlias=ep.getServiceAlias();
								}else{
									serviceAlias=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc();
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
			
			double approvalAmount=bean.getPayerApprovalAmount();
			String approvalText="";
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
				
				double neAmt=bean.getBillAmount()-bean.getDiscAmount();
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
					balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bAmt+bean.getDiscAmount()+approvalAmount);
				}else{
					balanceAmount	=	(bean.getBillAmount()+bean.getLessRefund())	-(bean.getAmtReceived()+bean.getDiscAmount()+approvalAmount);
				}
				
				approvalText	=	"CLAIMED AMOUNT ";
			}else{
				balanceAmount	=	bean.getDiscAmount()	-approvalAmount;
				approvalText	=	"APPROVAL AMOUNT ";
			}
			
			
			if(bean.getPayerApprovalAmount()>0){
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(approvalText,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  pt  =new PdfPCell(new Paragraph(""+df.format(bean.getPayerApprovalAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				pt.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				pt.disableBorderSide(Rectangle.BOX);
				table2.addCell(pt);
			}
			
				
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph("BALANCE AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table2.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  at4 =new PdfPCell(new Paragraph(" "+df.format(balanceAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			at4.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			at4.disableBorderSide(Rectangle.BOX);
			table2.addCell(at4);
			
			document.add(table2);
		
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
	public void generatePharmacyPrintForPayerSubmission(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			String encType			=	"";
			double billAmount		=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
			}else{
				encType="DAY CARE";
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

			Paragraph pForm	;
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				 pForm			=	new Paragraph(encType+" PHARMACY FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				 pForm			=	new Paragraph(encType+" PHARMACY INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPharmacyPrint(bean.getEpisodeId());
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
		
			document.close();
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
		public void generatePackagePharmacyPrintForPayerSubmission(PatientMainMenuVO bean,ArrayList<EpisodeServiceRenderedTbl> rtPackSerList,HttpServletRequest request){
			
			try{
				SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
				DecimalFormat df     	= 	new DecimalFormat("#0.00");
				String encType			=	"";
				double billAmount		=	0.00;
				if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
					encType="RT-PATIENT";
				}else{
					encType="DAY CARE";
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
				Paragraph pForm	;
				if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
					 pForm			=	new Paragraph(encType+" PHARMACY FINAL BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}else{
					 pForm			=	new Paragraph(encType+" PHARMACY INTERIM BILL" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				}
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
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
					PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
					PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
					p29.disableBorderSide(Rectangle.BOX);
					p30.disableBorderSide(Rectangle.BOX);
					table.addCell(p29);
					table.addCell(p30);
					
			    }
				if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
					PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
					PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
				
				LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPharmacyPackagePrint(rtPackSerList);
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
				
				document.close();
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
	public void generatePrintForCash(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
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
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
			}else{
				encType="RT-PATIENT";
			}
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/")+"/Prints/Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"CHL.pdf";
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
			p17.disableBorderSide(Rectangle.BOX);
			p18.disableBorderSide(Rectangle.BOX);
			table.addCell(p17);
			table.addCell(p18);
			
			PdfPCell p21 =	new PdfPCell(new  Paragraph("Speciality ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p22 =	new PdfPCell(new  Paragraph(""+bean.getDepartmentName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p23 =	new PdfPCell(new  Paragraph("Payer",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p24 =	new PdfPCell(new  Paragraph( ""+bean.getPayerGroupName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(p21);
			table.addCell(p22);
			table.addCell(p23);
			table.addCell(p24);
			
			if(bean.getReferrelSource()!=null && !bean.getReferrelSource().equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			d1.disableBorderSide(Rectangle.LEFT);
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
			
			LinkedHashMap<String,ArrayList> ht		=	util.getDetailsForRTPrint(bean.getEpisodeId());
			Iterator en			=	ht.keySet().iterator();
			while(en.hasNext()) {
				String groupId=en.next().toString();
				
				double subTotal=0.00;
				if(groupId.equalsIgnoreCase("116")){
					ArrayList<EpisodeServiceRenderedTbl> bedPriceList				=	ht.get(groupId);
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
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					Hashtable<String,ArrayList< BedChargesVO>> bedHt=null;
					
					if(bean.getPayerGroupName().equalsIgnoreCase("SELF")){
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
							if(bedVO.getQuantity()*bedVO.getPrice()>0){
								PdfPCell  bed1		=	new PdfPCell(new Paragraph(bedVO.getName().toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
								bed1.setBorder(PdfCell.NO_BORDER);
								bed1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
								PdfPCell  bed2  	=	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
							}
						}
					}
					
					for(EpisodeServiceRenderedTbl ep:othBedList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
						}
					}
					
				}else{
					ArrayList<EpisodeServiceRenderedTbl> serviceList				=	ht.get(groupId);
					int serCount=0;
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(ep.getConfirmedQty()*ep.getServicePrice()>0){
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
								if(ep.getServiceAlias()!=null){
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
			document.add(new Paragraph("\n"));
			
			PdfPTable table3 = new PdfPTable(widthsDR1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table3.setWidthPercentage(100);
			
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
			document.close();
			request.setAttribute("detailedPdfPrint", "Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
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
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String 	receiptId	=	"";
			String encType		=	"";
			double balance		=	0.00;
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT PACKAGE";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
			table3.addCell(new Paragraph("PREPARED BY",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(prepareBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph("AUTHENTICATED BY ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table3.addCell(new Paragraph(bean.getDischargeBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			document.add(table3);
			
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
	
	
	//IP Package Payer Detail 
	/**
	 * @param bean
	 * @param request
	 */
	public void generatePackageDetailedPrintForPayer(PatientMainMenuVO bean,HttpServletRequest request){
		
		try{
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String encType			=	"";
			String 	receiptId	=	"";
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT PACKAGE";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
	
	
	//IP Cash Payer Summary
	/**
	 * @param pbean
	 * @param receiptID
	 * @param serviceList
	 * @param request
	 */
	public void generatePrintForPayerContribution(PatientMainMenuVO bean,String receiptID,ArrayList serviceList,HttpServletRequest request) {
		SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String encType					=	"";
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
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
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+bean.getReferrelSource(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				
		    }
			if(bean.getRefDoctor()!=null && !bean.getRefDoctor().equals("")){
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+bean.getRefDoctor(),FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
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
				LinkedHashMap<String,PatientMainMenuVO> ht		=	util.getSummaryDetailsForRTPrint(serviceList);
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
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
			String encType			=	"";
			String 	receiptId		=	"";
			double billAmount		=	0.00;
			double paidAmount		=	0.00;
			double discountAmount	=	0.00;
			double balanceAmount	=	0.00;
			String prepareBy		=	util.getLastUpdatedBy(bean.getEpisodeId());
			if(prepareBy!=null && !prepareBy.equalsIgnoreCase("")){
			}else{
				prepareBy=bean.getDischargeBy();
			}
			if(bean.getEpisodeType().equalsIgnoreCase("rtd")){
				encType="RT-PATIENT";
			}else{
				encType="DAY CARE";
			}
			if(bean.getReceiptNo()!=null && !bean.getReceiptNo().equals("")){
				receiptId		=		bean.getReceiptNo();
			}else if(bean.getDischargeTime()!=null && !bean.getDischargeTime().equals("")){
				receiptId		=		util.getInvoiceNo(bean.getEpisodeId(), "payer");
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
							if(ep.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
								serviceAlias=ep.getEpisodeServiceRenderedTbl().getServiceAlias();
							}else{
								serviceAlias=ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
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
	
	
// Added for Service Breakup by raunak	
	public String generatePrintForRTService(String patientId, String episodeId, String receiptId,ArrayList<RtFractionIssueDetalisTbl> serviceList,HttpServletRequest request) {
		
		
		
		String	receiptNo		=	receiptId;
		String	patientName		=	"";
		String 	date			=	"";
		String	age				=	"";
		String	gender			=	"";
		String	consultingDr	=	"";
		String	title			=	"";
		String	docTitle		=	"";
		String referrelSource   =   "";
		String 	st123		=	"\u20B9";
		String 	header			=	"Radiotherapy Details";
		String refSource        =   "";
		String rtDate           =   "";
		String admDate = "";
		String dispDate="";
		String matSpId          =   "";
		String matSpdesc        =   "";
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
	
		try{
			HttpSession session 		=	request.getSession(false);
			PaymentDAO 			pDao 	= 	new PaymentDAO();
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();	
			BookBedTbl          book    =   new BookBedTbl();
			RtFractionIssueDetalisTbl rtfractid = new RtFractionIssueDetalisTbl();
			pat							=	(PatientDetailsTbl)pDao.getPatientDetails("PatientDetailsTbl", "patientId", patientId);
			epi							=	(EpisodeDetailsTbl)pDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			SimpleDateFormat sdf		=	new SimpleDateFormat("dd:MM:yyyy");
			SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
			session.setAttribute("printPatientId", "RtService"+patientId);
			
			if(pat.getFirstName()!=null && !pat.getFirstName().equals("")){
				patientName		=		pat.getFirstName();
			}
			if(pat.getDob()!=null){
				age			=	util.convertDatetoAge(sdfDate2.format(pat.getDob()));
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	    pat.getMasterTitleTbl().getTitleDesc();
			}
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
				gender			=		pat.getMasterGenderTbl().getGenderDesc();
			}
			if(epi!=null){
				consultingDr = util.getDoctorFullName(epi.getEmpDetailsTbl());
				
			if(epi.getGeneratedTime()!=null){
				admDate = sdf.format(epi.getGeneratedTime());
			}
			if(epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				refSource		=		epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			dispDate = sdf.format(resultdate);
			Iterator itr= serviceList.iterator();
				
			}
			
			
			
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails"); 
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			date				=		sdf.format(resultDate);
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			if(receiptNo!=null && !receiptNo.equals("") ){
				
				str 					=	 str+"/Prints/ServiceBreakup"+receiptId+".pdf";
			}else{
				
				str 					=	 str+"/Prints/ServiceBreakup"+patientId+".pdf";
			}
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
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
			
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.25f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("MR No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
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
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("D.O.S :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+admDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("D.O.C :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph(""+dispDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell d1 =	new PdfPCell(new  Paragraph("Doctor :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new  Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d3 =	new PdfPCell(new  Paragraph("Referred By :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
			PdfPCell d4 =	new PdfPCell(new  Paragraph(""+refSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Color.BLACK)));
			d1.disableBorderSide(Rectangle.BOX);
			d2.disableBorderSide(Rectangle.BOX);
			d3.disableBorderSide(Rectangle.BOX);
			d4.disableBorderSide(Rectangle.BOX);
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			document.add(table);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.10f,0.20f,0.30f,0.20f};
			if(serviceList!=null && serviceList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  de1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de2  =new PdfPCell(new Paragraph("Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de2.disableBorderSide(Rectangle.LEFT);
				de2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de3  =new PdfPCell(new Paragraph("Particulars ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de3.disableBorderSide(Rectangle.LEFT);
				de3.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de4  =new PdfPCell(new Paragraph("Code ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de4.disableBorderSide(Rectangle.LEFT);
				table1.addCell(de1);
				table1.addCell(de2);
				table1.addCell(de3);
				table1.addCell(de4);
				int sNo=0;
				if(serviceList!=null && serviceList.size()>0){
					for (RtFractionIssueDetalisTbl rt : serviceList) {
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						rtDate="";
						if(rt.getGeneratedDate() != null && rt.getGeneratedDate() != null) {
							rtDate	=		sdf.format(rt.getGeneratedDate());
						}
						
						PdfPCell  e11 = new PdfPCell(new Paragraph(""+rtDate ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						matSpdesc="";
						if(rt.getEpisodeServiceRenderedTbl()!= null && rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc() != null) {
							matSpdesc	=		rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
						
						PdfPCell  e12 = new PdfPCell(new Paragraph(""+matSpdesc,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						matSpId="";
						if(rt.getEpisodeServiceRenderedTbl()!=null && rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl() != null && rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() != null) {
							matSpId	=		rt.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						}
						
						PdfPCell  e13 = new PdfPCell(new Paragraph(""+matSpId,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e10.disableBorderSide(Rectangle.BOX);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.disableBorderSide(Rectangle.BOX);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.disableBorderSide(Rectangle.BOX);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e13.disableBorderSide(Rectangle.BOX);
						table1.addCell(e10);
						table1.addCell(e11);
						table1.addCell(e12);
						table1.addCell(e13);	
					}
				}
				document.add(table1);	
			}	
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] wg	=	{1f};
			PdfPTable gg 		= 	new PdfPTable(wg);
			gg.setWidthPercentage(100);
			PdfPCell sg = new PdfPCell(new Paragraph("****** Thank you for Choosing "+util.getHospitals()+"******",FontFactory.getFont("Calibri",9,Font.BOLDITALIC,Color.BLACK)));
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.setBackgroundColor(Color.LIGHT_GRAY);
			gg.addCell(sg);
			document.add(gg);
			document.close();
			}
			catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);	
				}
			//patId	=	request.getParameter("patientId");
			request.setAttribute("patientId",patientId);
			if(receiptNo!=null && !receiptNo.equals("") ){
				
				request.setAttribute("serviceBreakUp", "ServiceBreakup"+receiptId+"");
			}else{
				
				request.setAttribute("serviceBreakUp","ServiceBreakup"+patientId+"");
			}
			
			return receiptId;
		}
	
	//Added for Cash Breakup by raunak
	public String generatePrintForRTCash(String patientId, String episodeId, String receiptId,ArrayList<PaymentDetailsTbl> cashList,Double BillAmount,Double DiscAmount,Double NetAmount,HttpServletRequest request) {
		
		
		
		String	receiptNo		=	receiptId;
		String	patientName		=	"";
		String 	header			=	"Collections";
		String rtDate           =   "";
		String  rId             =   "";
		Double payDisc          =   0.0;
		String dispDate         =   "";
		Double payTotal         =   0.0;
		Double creditAmt        =   0.0;
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		long serverTime 		=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	=	new java.util.Date(serverTime);
	
		try{
			HttpSession session 		=	request.getSession(false);
			PaymentDAO 			pDao 	= 	new PaymentDAO();
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();	
			BookBedTbl          book    =   new BookBedTbl();
			PaymentDetailsTbl   pay     =   new PaymentDetailsTbl();
			RtFractionIssueDetalisTbl rtfractid = new RtFractionIssueDetalisTbl();
			pat							=	(PatientDetailsTbl)pDao.getPatientDetails("PatientDetailsTbl", "patientId", patientId);
			epi							=	(EpisodeDetailsTbl)pDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			SimpleDateFormat sdf		=	new SimpleDateFormat("dd:MM:yyyy");
			SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
			session.setAttribute("printPatientId", "RtService"+patientId);
			
			if(pat.getFirstName()!=null && !pat.getFirstName().equals("")){
				patientName		=		pat.getFirstName();
			}
			if(pay!= null && pay.getTotalAmount()!= null) {
				payTotal		=		pay.getTotalAmount();
			}
			rId="";
			
			if(pay!= null) {
				payDisc		=	pay.getDiscAmount();
			}
			dispDate = sdf.format(resultdate);
			Iterator itr= cashList.iterator();
			
			
			
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails"); 
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			//date				=		sdf.format(resultDate);
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			if(receiptNo!=null && !receiptNo.equals("") ){
				
				str 					=	 str+"/Prints/CashBreakup"+receiptNo+".pdf";
			}else{
				
				str 					=	 str+"/Prints/CashBreakup"+patientId+".pdf";
			}
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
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
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			//n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));

			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			
			document.add(new Paragraph("\n"));
			
			float[] widths={0.20f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("MR No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill Amount :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new  Paragraph(""+BillAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell  b1 =	new PdfPCell(new  Paragraph("Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 =	new PdfPCell(new  Paragraph("Discount :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b4 =	new PdfPCell(new  Paragraph(""+DiscAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("Bill No :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph(""+receiptNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("Net Amount :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph(""+NetAmount,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			c1.disableBorderSide(Rectangle.BOX);
			c2.disableBorderSide(Rectangle.BOX);
			c3.disableBorderSide(Rectangle.BOX);
			c4.disableBorderSide(Rectangle.BOX);
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			document.add(table);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR={0.10f,0.15f,0.20f,0.20f,0.20f};
			if(cashList!=null && cashList.size()>0){
				double amount	=	0.0; 
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				PdfPCell  de1  =new PdfPCell(new Paragraph("S.No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de1.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de2  =new PdfPCell(new Paragraph("Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de2.disableBorderSide(Rectangle.LEFT);
				de2.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de3  =new PdfPCell(new Paragraph("Receipt no",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de3.disableBorderSide(Rectangle.LEFT);
				de3.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de4  =new PdfPCell(new Paragraph("Amount Paid",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de4.disableBorderSide(Rectangle.LEFT);
				de4.disableBorderSide(Rectangle.RIGHT);
				PdfPCell  de5  =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				de5.disableBorderSide(Rectangle.LEFT);
				table1.addCell(de1);
				table1.addCell(de2);
				table1.addCell(de3);
				table1.addCell(de4);
				table1.addCell(de5);
				int sNo=0;
				if(cashList!=null && cashList.size()>0){
					
					for (PaymentDetailsTbl rtd : cashList) {
						sNo = sNo+1;
						PdfPCell  e10 = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						rtDate="";
						if(rtd.getGeneratedDate() != null && rtd.getGeneratedDate() != null) {
							rtDate	=		sdf.format(rtd.getGeneratedDate());
						}
						PdfPCell  e11 = new PdfPCell(new Paragraph(""+rtDate ,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						receiptId="";
						if(rtd.getReceiptId() != null && rtd.getReceiptId() != null) {
							receiptId	=		rtd.getReceiptId();
						}
						PdfPCell  e12 = new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						if(rtd!= null && rtd.getTotalAmount()!= null) {
							payTotal		=		rtd.getTotalAmount();
						}
						
						PdfPCell  e13 = new PdfPCell(new Paragraph(""+payTotal,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						PdfPCell  e14 = new PdfPCell(new Paragraph(""+creditAmt,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e10.disableBorderSide(Rectangle.BOX);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.disableBorderSide(Rectangle.BOX);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.disableBorderSide(Rectangle.BOX);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e13.disableBorderSide(Rectangle.BOX);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e14.disableBorderSide(Rectangle.BOX);
						table1.addCell(e10);
						table1.addCell(e11);
						table1.addCell(e12);
						table1.addCell(e13);	
						table1.addCell(e14);	
					}
				}
				document.add(table1);	
			}	
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] wg	=	{1f};
			PdfPTable gg 		= 	new PdfPTable(wg);
			gg.setWidthPercentage(100);
			PdfPCell sg = new PdfPCell(new Paragraph("****** Thank you for Choosing "+util.getHospitals()+"******",FontFactory.getFont("Calibri",9,Font.BOLDITALIC,Color.BLACK)));
			sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			sg.setBackgroundColor(Color.LIGHT_GRAY);
			gg.addCell(sg);
			document.add(gg);
			document.close();
			}
			catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);	
				}
			request.setAttribute("patientId",patientId);
			if(receiptNo!=null && !receiptNo.equals("") ){
				
				request.setAttribute("CashBreakup", "CashBreakup"+receiptNo+"");
			}else{
				
				request.setAttribute("CashBreakup","CashBreakup"+patientId+"");
			}
			return receiptId;
		}
	
	//added method for Service Breakup by raunak
	public ArrayList getFractionServiceList(String patientId, String episodeId){
		
		
		ArrayList list = new ArrayList();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from RtFractionIssueDetalisTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'";
			list = (ArrayList)session.createQuery(query).list();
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
		return list;
		
	}
	//added method getCashListForAmt by raunak
	public ArrayList getCashListForAmt(String patientId, String episodeId){
		
		
		ArrayList list = new ArrayList();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'";
			list = (ArrayList)session.createQuery(query).list();
			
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
		return list;
		
	}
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
	
	public String getBillNo( String patientId, String episodeId){
		
		String billNo="";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			billNo	=	(String)session.createQuery("select billNo from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' )").uniqueResult();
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
		return billNo;
		
	}
	
	public Double getTotAmount( String patientId, String episodeId){
		
		Double TotAmount=0.00;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double	TotAmounts	=	(Double)session.createQuery("select totalBillAmount from PatientPaymentHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"'  )").uniqueResult();
			if(TotAmounts!=null && !TotAmounts.equals("")){
				TotAmount=TotAmounts;
			}
			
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
		return TotAmount;
		
	}
	public Double getTotDiscAmount( String patientId, String episodeId){
		
		Double TotAmount=0.00;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double TotAmounts	=	(Double)session.createQuery("select sum(totalDiscountAmount) from DiscountHeaderTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"'  )").uniqueResult();
			if(TotAmounts!=null && !TotAmounts.equals("")){
				TotAmount=TotAmounts;
			}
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
		return TotAmount;
		
	}
	
	public Double getNetAmount( String patientId, String episodeId){
		
		Double NetAmount=0.00;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			NetAmount	=	(Double)session.createQuery("select sum(totalAmount) from PaymentDetailsTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"'  )").uniqueResult();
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
		return NetAmount;
		
	}
}
