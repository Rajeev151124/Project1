package com.cgsl.neura.finance;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MaterialGroupAmountVO;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Chunk;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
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
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})

public class RtPaymentDAO {
	Utility util 							= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(RtPaymentDAO.class);
	/**
	 * @param pbean
	 * @return list
	 */
	public ArrayList selectFromDb(PaymentDetailsTbl pbean) {
		
		ArrayList list 						=	new ArrayList();
		ArrayList epServiceList				=	new ArrayList();		
		ArrayList discList					=	new ArrayList();
		ArrayList totAmtList				=	new ArrayList();
		double count 						= 	0;
		String count1 						= 	"";
		double count5 						= 	0;
		double count7 						= 	0;
		double count8 						= 	0;
		PaymentDetailsTbl pbill         	=   null;
		double sprice						=	0;	
		double count6 						= 	0;
		double minAmt 						= 	0;
		double patientConti 				= 	0.0;
		Double disAmtByService				=	0.0;
		Double totalAuthAmount				=	0.0;
		ArrayList payContList				=	new ArrayList();
		ArrayList totDiscList				=	new ArrayList();
		String consultingDr					=	"";
		SimpleDateFormat sdf				=	null;
		DiscountHeaderTbl disc				=	null;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//added code by : uday: 07-08-2015
			String patientId 				=	pbean.getPatientDetailsTbl().getPatientId();
			String episodeId				 = pbean.getEpisodeDetailsTbl().getEpisodeId();
			EpisodeDetailsTbl episodeObj 	=	selectEpisode(patientId,episodeId);
			String episodeType 				=	episodeObj.getEpisodeType();
			String sql						=	"";
			
			
			
			if(episodeType.equals("opd")  || episodeType.equals("proc") ||episodeType.equals("hlck")||episodeType.equals("diag")||episodeType.equals("rtd")){
				String payerId		=	(String)session.createQuery("select e.msCustomerSpTbl.customerSpCode from  EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.activePayer='1' ").uniqueResult();
				
				if(payerId!=null && !payerId.equalsIgnoreCase("0110000006")){
					
					payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
					if(payContList!=null && payContList.size()>0){
						sql =	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
								"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0 and paymentFlag=0 and partialFlag=1"
								+"and e.serviceRenderedId in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' )";
					}else{
						sql =	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
								"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0 and paymentFlag=0 "
								+"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"')";
					}
				}else{ //for cash
					sql =	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0 and paymentFlag=0 "
							+"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' )";
				}
				
				//for displaying the services which are not Apportionmented for OP payer
				
			}else{
				
				
				sql 	=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
						"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "
						+"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId= '"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"')";
			}
			
			epServiceList				=	(ArrayList)session.createQuery(sql).list();			
			
			totDiscList					=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totDiscList!=null && totDiscList.size()>0){
				if(totDiscList.get(0)!=null){
					count=Double.parseDouble(totDiscList.get(0).toString());
				}
			}
			totAmtList					=	(ArrayList)session.createQuery("select sum(e.totalAmount) from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totAmtList!=null && totAmtList.size()>0){
				if(totAmtList.get(0)!=null){
					count5=Double.parseDouble(totAmtList.get(0).toString());
				}
			}	
			Double totalServicesDiscAmount	=	(Double)session.createQuery("select e.totalDiscountAmount from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.authorizeHeaderTbl.authorizeHeaderId is null and e.patientPaymentHeaderTbl.billNo is null and e.paymentDetailsTbl.receiptId is null ").uniqueResult();
			
			double count10	=	0;
			Double authAmt				=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.authorizeFlag='1'").uniqueResult();
			if(authAmt!=null){
				count10					=	authAmt;
			}
			
			
			String qry	=	"";
			if(episodeType.equals("opd") || episodeType.equals("proc") ||episodeType.equals("hlck")||episodeType.equals("diag")||episodeType.equals("rtd")){
				qry = "select e.episodeDetailsTbl.episodeType,e.confirmedQty,e.servicePrice,e.quantity,e.deleteFlag,e.paymentFlag from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.paymentFlag=0 and e.episodeDetailsTbl.status='open'";
			}else{
				qry = "select e.episodeDetailsTbl.episodeType,e.confirmedQty,e.servicePrice,e.quantity,e.deleteFlag,e.paymentFlag from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.episodeDetailsTbl.status='open'";
			}
			
			Query queryobj 			= 	session.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			int payFlag = 0;
			int delFlag = 0;
			double conQty 	= 0.00;
			double qty 		= 0.00;
			double serPrice = 0.00;
				while (it.hasNext()) {
					Object[] bean		=	(Object[])it.next();
					if(bean[5] != null && !bean[5].equals("")) {
						payFlag = Integer.parseInt(String.valueOf(bean[5]));
					}
					if(bean[4] != null) {
						delFlag = Integer.parseInt(String.valueOf(bean[4]));
					}
					if(bean[1] != null) {
						conQty = Double.parseDouble(String.valueOf(bean[1]));
					}
					if(bean[3] != null) {
						qty = Double.parseDouble(String.valueOf(bean[3]));
					}
					if(bean[2] != null) {
						serPrice = Double.parseDouble(String.valueOf(bean[2]));
					}
					if("ipd,dac".contains(String.valueOf(bean[0]))){					
						if(payFlag == 1){
							sprice						=	sprice+(conQty*serPrice);
						}else if(delFlag == 1){
							sprice						=	sprice+(conQty*serPrice);
						}
					}else{
						if(payFlag == 1){
							sprice						=	sprice+(qty*serPrice);
						}else if(delFlag == 1){
							sprice						=	sprice+(qty*serPrice);
						}
					}	
				}	
				totalAuthAmount			=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.authorizeFlag='1'").uniqueResult();
									
				String payerId		=	(String)session.createQuery("select e.msCustomerSpTbl.customerSpCode from  EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.activePayer='1' ").uniqueResult();
				
				if(payerId!=null && !payerId.equalsIgnoreCase("0110000006")){
					payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
					if(payContList!=null && payContList.size()>0){
						Iterator pcit			=	payContList.iterator();
						while(pcit.hasNext()){
							PatientPaymentApportionmentTbl pat=(PatientPaymentApportionmentTbl)pcit.next();
							if(pat.getTpa1Contribution()!=null){
								count6			=	count6+pat.getTpa1Contribution();
							}
							if(pat.getTpa2Contribution()!=null){
								count6			=	count6+pat.getTpa2Contribution();
							}
							if(pat.getTpa3Contribution()!=null){
								count6			=	count6+pat.getTpa3Contribution();
							}
							//added now
							if(pat.getPatientContribution()!=null){
								patientConti    =  patientConti + pat.getPatientContribution();
							}
						}
					}
				}
				if(epServiceList != null) {
				Iterator it1 					 = 	epServiceList.iterator();
				while (it1.hasNext()) {				
					EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it1.next();
					if(eps.getDiscountHeaderTbl()!=null) {
						if(count1!=null) {
							discList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
							if(discList!=null && discList.size()>0){
								count1					=	discList.get(0).toString();
							}
						}
					}
					if(!"rtd,ipd,dac".contains(eps.getEpisodeDetailsTbl().getEpisodeType())){
						if(discList !=null && discList.size()>0){
							disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"'").uniqueResult();
						}else{
							disAmtByService		=	0.0;
						}
					}
					pbill 	= 	new PaymentDetailsTbl();
					pbill.setTotalMinAmount(minAmt);
					pbill.setQuantity(eps.getQuantity());
					pbill.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
					pbill.setPatientDetailsTbl(eps.getPatientDetailsTbl());
					
					pbill.setEpisodeType(episodeType);
					pbill.setGender(eps.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
					if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
						if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null){
							consultingDr	=	eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")){
							consultingDr	=	consultingDr+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
						}
						if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equalsIgnoreCase("")){
							consultingDr	=	consultingDr+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						pbill.setConsultingDr(consultingDr);
					}	
					if(eps.getServiceAlias()!=null){
						pbill.setSerName(eps.getServiceAlias());
					}else{
						pbill.setSerName(eps.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					sdf		=	new SimpleDateFormat(util.getDateFormat());
					if(eps.getPatientDetailsTbl().getDob()!=null) {
						String age					=	util.convertDatetoAge(sdf.format(eps.getPatientDetailsTbl().getDob()));
						pbill.setAge(age);
					}
					pbill.setServiceRender(eps.getServiceRenderedId());
					pbill.setSerprice(eps.getServicePrice()*eps.getQuantity());
					pbill.setAmount(sprice);
						
					/*Payer contribution amount*/				
					disc		=	new DiscountHeaderTbl();
					if(count1!=null) {
						disc.setDiscountId(count1);
						pbill.setDiscountHeaderTbl(disc);
					} else {
						disc.setDiscountId("");
						pbill.setDiscountHeaderTbl(disc);
					}
					if(count != 0) {
						pbill.setTotalDiscount(count);
					} else {
						pbill.setTotalDiscount(0);
					}
					if(count5 != 0) {
						pbill.setAmtPaid(count5);
					} else {
						pbill.setAmtPaid(0);
					}
					if(count6 != 0) {
						pbill.setUtilisedAmount(count6);
					} else {
						pbill.setUtilisedAmount(0);
					}
					if(count8 != 0) {
						pbill.setDietminAmt(count8);
					} else {
						pbill.setDietminAmt(0);
					}
					if(count7 != 0) {
						pbill.setDietbillAmount(count7);
					} else {
						pbill.setDietbillAmount(0);
					}
					if(count10 != 0){
						pbill.setAuthorizedAmt(count10);
					}else{
						pbill.setAuthorizedAmt(0.0);
					}
					if(eps.getMasterMaterialGroupSpTbl()!=null){
						pbill.setMaterialId(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						pbill.setMaterialDesc(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					}else{
						pbill.setMaterialId("");
						pbill.setMaterialDesc("");
					}
					if(disAmtByService!=null) {
						pbill.setDisByService(disAmtByService);
					}else {
						pbill.setDisByService(0.00);
					}
					if(totalServicesDiscAmount!=null){
						pbill.setDiscAmount(totalServicesDiscAmount);
					}
					else{
						pbill.setDiscAmount(0.0);
					}
					if(patientConti > 0.00){
						pbill.setTotalPatientContribution(patientConti);
					}else{
						pbill.setTotalPatientContribution(0.00);
					}
					
					pbill.setTotalAuthAmount(totalAuthAmount);
					pbill.setRenderId(eps.getServiceRenderedId());
					list.add(pbill);
				}
		  }
		  session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
     	return list;
	}
	
	//for patientType
	public  String getPatientType(String patientId, String episodeId) {
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		String  patType				=	"";
		String 	query 				=	"";
		try {
			session.beginTransaction();
			query = "select ep.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl ep where ep.patientDetailsTbl.patientId='"+patientId+"' and ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.activePayer=1";
			String payer = (String)session.createQuery(query).uniqueResult();
			
			if(!payer.equals("0110000006")){
				patType = "CREDIT";
			}else{
				patType="CASH";
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			 if(session.isOpen()){session.close();}
		}
		return patType;
	}
	
	public ArrayList selectFromDbForOutPatient(PaymentDetailsTbl pbean) {
		
		ArrayList list 						=	new ArrayList();
		PaymentDetailsTbl pbill         	=   null;
		
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry						=	"select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
				    							"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "
				    							+"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"')";
			Query queryobj 					= 	session.createQuery(qry);	
		
				if(queryobj != null) {
					Iterator it1				=	queryobj.iterate();	
					while (it1.hasNext()) {				
					Object[] eps=	(Object[])it1.next();
					
					pbill 	= 	new PaymentDetailsTbl();
					
					if(eps[0] != null) {
						pbill.setRenderId(Integer.parseInt(eps[0].toString()));
					}
					list.add(pbill);
				}
		  }
		  session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
     	return list;
	}
	
	public ArrayList getDetailsOfPaymentForSelf(ArrayList servicesList,PaymentDetailsTbl pbean) {
		
		ArrayList list 						=	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();					
			double count 					= 	0;
			String count1 					= 	"";
			double count5 					= 	0;
			double count7 					= 	0;
			double count8 					= 	0;
			double sprice					=	0;
			double count6 					= 	0;
			PaymentDetailsTbl pbill         =   null;
			ArrayList discList				=	new ArrayList();
			ArrayList totDiscList			=	new ArrayList();
			ArrayList payContList			=	new ArrayList();
			DiscountHeaderTbl disc			=	null; 
			totDiscList						=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totDiscList!=null && totDiscList.size()>0){
				if(totDiscList.get(0)!=null){
					count=Double.parseDouble(totDiscList.get(0).toString());
				}
			}
			ArrayList totAmtList		=	new ArrayList();
			totAmtList					=	(ArrayList)session.createQuery("select sum(e.totalAmount) from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totAmtList!=null && totAmtList.size()>0){
				if(totAmtList.get(0)!=null){
					count5=Double.parseDouble(totAmtList.get(0).toString());
				}
			}
			/*Payer contribution amount*/				
			payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(payContList!=null && payContList.size()>0){
				Iterator pcit			=	payContList.iterator();
				while(pcit.hasNext()){
					PatientPaymentApportionmentTbl pat=(PatientPaymentApportionmentTbl)pcit.next();
					if(pat.getTpa1Contribution()!=null){
						count6			=	count6+pat.getTpa1Contribution();
					}
					if(pat.getTpa2Contribution()!=null){
						count6			=	count6+pat.getTpa2Contribution();
					}
					if(pat.getTpa3Contribution()!=null){
						count6			=	count6+pat.getTpa3Contribution();
					}
				}
			}
			if(servicesList!=null){
				Iterator pit=servicesList.iterator();
				while(pit.hasNext()){
					EpisodeServiceRenderedTbl e=(EpisodeServiceRenderedTbl)pit.next();
					if(e.getPaymentFlag()==1){
						sprice						=	sprice+(e.getConfirmedQty()*e.getServicePrice());
					}else if(e.getDeleteFlag()==1){
						sprice						=	sprice+(e.getConfirmedQty()*e.getServicePrice());
					}
				}
			}
			Iterator it 					= 	servicesList.iterator();
			while (it.hasNext()) {				
				EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it.next();				
				if(eps.getDiscountHeaderTbl()!=null){
					discList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
					if(discList!=null && discList.size()>0){
						count1					=	discList.get(0).toString();
					}
			    }
				
				Double disAmtByService		=	0.0;
				if(!"ipd,dac".contains(eps.getEpisodeDetailsTbl().getEpisodeType())){
				if(discList !=null && discList.size()>0){
					disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"'").uniqueResult();
				}else{
					disAmtByService			=	0.0;
				}
				}
				pbill 	= 	new PaymentDetailsTbl();
				pbill.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
				pbill.setPatientDetailsTbl(eps.getPatientDetailsTbl());
				pbill.setEpisodeType(eps.getEpisodeDetailsTbl().getEpisodeType());
				pbill.setGender(eps.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
				double minAmt=0;
				pbill.setTotalMinAmount(minAmt);
				pbill.setQuantity(eps.getQuantity());
				if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					pbill.setConsultingDr(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
				}
				if(eps.getServiceAlias()!=null){
					pbill.setSerName(eps.getServiceAlias());
				}else{
					pbill.setSerName(eps.getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}
				pbill.setMaterialServiceId(eps.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
				if(eps.getPatientDetailsTbl().getDob()!=null){
					String age					=	util.convertDatetoAge(sdf.format(eps.getPatientDetailsTbl().getDob()));
					pbill.setAge(age);
				}
				pbill.setServiceRender(eps.getServiceRenderedId());
				pbill.setSerprice(eps.getServicePrice()*eps.getQuantity());
				pbill.setAmount(sprice);//total amount
				
				pbill.setAuthorizeFlag(eps.getAuthorizeFlag());
				
				disc		=	new DiscountHeaderTbl();
				if ( count1!=null) {
					disc.setDiscountId(count1);
					pbill.setDiscountHeaderTbl(disc);
				} else {
					disc.setDiscountId("");
					pbill.setDiscountHeaderTbl(disc);
				}
				if (count != 0) {
					pbill.setTotalDiscount(count);
				} else {
					pbill.setTotalDiscount(0);
				}
				if (count5 != 0) {
					pbill.setAmtPaid(count5);
				} else {
					pbill.setAmtPaid(0);
				}
				if (count6 != 0) {
					pbill.setUtilisedAmount(count6);
				} else {
					pbill.setUtilisedAmount(0);
				}
				if (count8 != 0) {
					pbill.setDietminAmt(count8);
				} else {
					pbill.setDietminAmt(0);
				}
				if (count7 != 0) {
					pbill.setDietbillAmount(count7);
				} else {
					pbill.setDietbillAmount(0);
				}
				//sudhakar material id
				pbill.setMaterialId(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				pbill.setMaterialDesc(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				if(eps.getEpisodeDetailsTbl()!=null && eps.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
					pbill.setDepartment(eps.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
					
				}				
				if(disAmtByService!=null){
					pbill.setDisByService(disAmtByService);
				}else{
					pbill.setDisByService(0.00);
				}
				if(eps.getMatServiceHeaderSpTblForBOM()!=null){
					pbill.setHealthCheckName(eps.getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				pbill.setRenderId(eps.getServiceRenderedId());
				list.add(pbill);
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
     	return list;
	}
	
	public ArrayList selectFromDbForPrint(PaymentDetailsTbl pbean, String patientType, boolean status) {
		
		ArrayList list 					=	new ArrayList();
		ArrayList epServiceList			=	new ArrayList();
		double sprice					=	0;		
		double count 					= 	0;
		String count1 					= 	"";
		double count5 					= 	0;
		double count7 					= 	0;
		double count8 					= 	0;
		Double disAmtByService			=	0.0;
		double count6 					= 	0;
		ArrayList discList				=	new ArrayList();
		PaymentDetailsTbl pbill         =   null;
		String sql="";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			
			if(patientType.equals("CREDIT")){
				if(status){
					sprice						=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1 and e.partialFlag=1").uniqueResult();
				}else{
					sprice						=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1").uniqueResult();
				}
				
			}else{
				sprice						=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1").uniqueResult();
			}
			ArrayList totDiscList		=	new ArrayList();
			totDiscList					=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totDiscList!=null && totDiscList.size()>0){
				if(totDiscList.get(0)!=null){
					count=Double.parseDouble(totDiscList.get(0).toString());
				}
			}			
			ArrayList totAmtList		=	new ArrayList();
			totAmtList					=	(ArrayList)session.createQuery("select sum(e.totalAmount) from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(totAmtList!=null && totAmtList.size()>0){
				if(totAmtList.get(0)!=null){
					count5=Double.parseDouble(totAmtList.get(0).toString());
				}
			}
			ArrayList payContList		=	new ArrayList();				
			/*Payer contribution amount*/				
			payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(payContList!=null && payContList.size()>0){
				Iterator pcit			=	payContList.iterator();
				while(pcit.hasNext()){
					PatientPaymentApportionmentTbl pat=(PatientPaymentApportionmentTbl)pcit.next();
					if(pat.getTpa1Contribution()!=null){
						count6			=	count6+pat.getTpa1Contribution();
					}
					if(pat.getTpa2Contribution()!=null){
						count6			=	count6+pat.getTpa2Contribution();
					}
					if(pat.getTpa3Contribution()!=null){
						count6			=	count6+pat.getTpa3Contribution();
					}
				}
			}
			
			if(patientType.equals("CREDIT")){
				if(status){
					sql    =	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
							"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=0 and e.paymentFlag=0"+
							"and e.serviceRenderedId in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' )";
				}else{
					sql    =	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' "+
							"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=0 "+
							"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"')";
				}
			}else{
				 sql 		=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"'and  e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'"+
						"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=0 "+
						"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' )";
			}
			epServiceList					=	(ArrayList)session.createQuery(sql).list();
			Iterator it 					= 	epServiceList.iterator();			
			discList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(discList!=null && discList.size()>0){
					count1					=	discList.get(0).toString();
			}			
			while(it.hasNext()) {				
				EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it.next();				
				if(!"ipd,dac".contains(eps.getEpisodeDetailsTbl().getEpisodeType())){
					if(discList !=null && discList.size()>0){
						disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"'").uniqueResult();
					}else{
						disAmtByService			=	0.0;
					}
				}
				pbill 	= 	new PaymentDetailsTbl();
				pbill.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
				pbill.setPatientDetailsTbl(eps.getPatientDetailsTbl());
				pbill.setEpisodeType(eps.getEpisodeDetailsTbl().getEpisodeType());
				pbill.setGender(eps.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
				double minAmt=0;
				pbill.setTotalMinAmount(minAmt);
				pbill.setQuantity(eps.getQuantity());
				if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					pbill.setConsultingDr(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
				}
				if(eps.getServiceAlias()!=null){
					pbill.setSerName(eps.getServiceAlias());
				}else{
					pbill.setSerName(eps.getMsMatServiceHeaderSpTbl().getMaterialDesc());
				}
				pbill.setMaterialServiceId(eps.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
				if(eps.getPatientDetailsTbl().getDob()!=null){
					String age					=	util.convertDatetoAge(sdf.format(eps.getPatientDetailsTbl().getDob()));
					pbill.setAge(age);
				}
				pbill.setServiceRender(eps.getServiceRenderedId());
				pbill.setSerprice(eps.getServicePrice()*eps.getQuantity());
				
				pbill.setAmount(sprice);//total amount
				
				pbill.setAuthorizeFlag(eps.getAuthorizeFlag());
						
				DiscountHeaderTbl disc		=	new DiscountHeaderTbl();
				if(count1!=null) {
					disc.setDiscountId(count1);
					pbill.setDiscountHeaderTbl(disc);
				} else {
					disc.setDiscountId("");
					pbill.setDiscountHeaderTbl(disc);
				}
				if (count != 0) {
					pbill.setTotalDiscount(count);
				} else {
					pbill.setTotalDiscount(0);
				}
				if (count5 != 0) {
					pbill.setAmtPaid(count5);
				} else {
					pbill.setAmtPaid(0);
				}
				if (count6 != 0) {
					pbill.setUtilisedAmount(count6);
				} else {
					pbill.setUtilisedAmount(0);
				}
				if (count8 != 0) {
					pbill.setDietminAmt(count8);
				} else {
					pbill.setDietminAmt(0);
				}
				if (count7 != 0) {
					pbill.setDietbillAmount(count7);
				} else {
					pbill.setDietbillAmount(0);
				}
				//sudhakar material id
				pbill.setMaterialId(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
				pbill.setMaterialDesc(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				if(eps.getEpisodeDetailsTbl()!=null && eps.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
					pbill.setDepartment(eps.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
					
				}	
				if(disAmtByService!=null){
					pbill.setDisByService(disAmtByService);
				}else{
					pbill.setDisByService(0.00);
				}
				if(eps.getMatServiceHeaderSpTblForBOM()!=null){
					pbill.setHealthCheckName(eps.getMatServiceHeaderSpTblForBOM().getMaterialDesc());
				}
				pbill.setRenderId(eps.getServiceRenderedId());
				list.add(pbill);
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
     	return list;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @return list
	 */
	public ArrayList selectFromDbForEpisodeRender(String patid, String epiid,String patientType, boolean status) {
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
		String sql ="";
			if(patientType.equals("CREDIT")){
				if(status){
					sql 	=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' "+
							"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0 and e.paymentFlag=0"+
							"and e.serviceRenderedId in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
				}else{
					sql 	=	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patid+"' "+
							"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "+
							"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
				}
			}else{
				 sql 	=	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patid+"' "+
						"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "+
						"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			}
			
			//commented on 3-9-2015
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
	}

	//added method for creditPayment for OP
	public ArrayList selectFromDbForEpisodeRenderForOPCreditPay(String patid, String epiid) {
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' "+
												"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "+
												"and e.serviceRenderedId in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
	}
	//added method for patient_pay_apportionment_tbl list
	//@author: uday
	
	public ArrayList getPatientApportionmentList(String patientId, String episodeId){
		ArrayList list= null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list = (ArrayList)session.createQuery("from PatientPaymentApportionmentTbl pa where pa.patientDetailsTbl.patientId='"+patientId+"' and pa.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//added method
	public boolean isApportionmentDone(String patientId, String episodeId){
		boolean status= false;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		String qry="";
		try{
			qry ="from PatientPaymentApportionmentTbl pa where pa.patientDetailsTbl.patientId='"+patientId+"' and pa.episodeDetailsTbl.episodeId='"+episodeId+"'";
			ArrayList list =(ArrayList)session.createQuery(qry).list();
			if(list != null && list.size()>0)
				status = true;
			else
				status = false;
		}catch(Exception e){
			status = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return status;
	}
	
	public ArrayList selectFromDbForEpisodeRenderForAutherization(String patid, String epiid) {
	
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patid+"' "+
												"and e.episodeDetailsTbl.episodeId='"+epiid+"'  and  authorizeFlag=1  ";
												
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
	}
	public ArrayList selectEpisodeRenders(String patid, String epiid) {
		
		
		ArrayList RenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+patid+"'"+
												"and e.episodeDetailsTbl.status='open' and e.paymentFlag=0   "+
												"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			RenderedList				=	(ArrayList)session.createQuery(sql).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return RenderedList;
	}
	public ArrayList selectPaymentServiceRenders(String patid, String epiid) {
		
		
		ArrayList PayRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String sql 						=	"from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' ";
												
			PayRenderedList				=	(ArrayList)session.createQuery(sql).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return PayRenderedList;
	}
	public ArrayList selectfromDiscountHeader(String patid, String epiid) {
		
		
		ArrayList DiscountList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String sql 						=	"from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl.receiptId is null and d.authorizeHeaderTbl.authorizeHeaderId is  null ";
												
			DiscountList				=	(ArrayList)session.createQuery(sql).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return DiscountList;
	}
	// Ramakrishna
public String getDiscountHeaderId(String patid, String epiid) {
		
		
		String discountId="";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			discountId					=	(String)session.createQuery("select d.discountId from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl.receiptId is null and d.patientPaymentHeaderTbl.billNo is  null ").uniqueResult();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return discountId;
	}
//Ramakrishna
public String getDiscountHeaderIdBasedOnBillNo(String patid, String epiid, String billNo) {
	
	
	String discountId="";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		
		session.beginTransaction();
		discountId					=	(String)session.createQuery("select d.discountId from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl.receiptId is null and d.patientPaymentHeaderTbl.billNo='"+billNo+"' ").uniqueResult();
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return discountId;
}
public String getAuthidByPatEpid(String patid, String epiid) {
	
	
	String AuthId="";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		
		session.beginTransaction();
		AuthId					=	(String)session.createQuery("select d.authorizeHeaderId from AuthorizeHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' and d.episodeDetailsTbl.episodeId='"+epiid+"'  ").uniqueResult();
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return AuthId;
}
public String getDischeaderId(String patid, String epiid, String discNo) {
	
	
	String discountId="";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		
		session.beginTransaction();
		discountId					=	(String)session.createQuery("select d.discountId from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl.receiptId is null and d.patientPaymentHeaderTbl.billNo is null ").uniqueResult();
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return discountId;
}
// ramakrishna

public PaymentDetailsTbl selectPaymenteBean(String receiptId){
	
	
	PaymentDetailsTbl	bean			=	null;
	Session session		=	null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		bean		=	(PaymentDetailsTbl)session.createQuery("from PaymentDetailsTbl p  where receiptId='"+receiptId+"' ").uniqueResult();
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
public String  getOpdBillNo(String PatientId,String epiosdeId){
	
	
	String OpdBillNo="";
	Session session		=	null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		OpdBillNo		=	(String)session.createQuery(" select billNo from PatientPaymentHeaderTbl p  where p.patientDetailsTbl.patientId='"+PatientId+"' and p.episodeDetailsTbl.episodeId='"+epiosdeId+"' ").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return OpdBillNo;
}
public String  getRtBillNo(String PatientId,String epiosdeId){
	
	
	String RtBillNo="";
	Session session		=	null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		RtBillNo		=	(String)session.createQuery(" select billNo from PatientPaymentHeaderTbl p  where p.patientDetailsTbl.patientId='"+PatientId+"' and p.episodeDetailsTbl.episodeId='"+epiosdeId+"' ").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return RtBillNo;
}	
	/**
	 * @param outbean1
	 * @param user
	 * @return id
	 */
	public String opiv(String episodeid,UserProfilesTbl user){
		
		
		
		String eisd = episodeid;
		String OpIvid = "";
		String genBy				=	user.getUserName()+"-";
		ArrayList<Object[]> list	= null;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		int year = Calendar.getInstance().get(Calendar.YEAR);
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
		try {
			
			session.beginTransaction();
			list	=	(ArrayList<Object[]>)session.createQuery(" select p.episodeDetailsTbl.episodeId from PatientPaymentHeaderTbl p ").list();
			
			if(!list.contains(eisd)){
				OpIvid 		=	util.getCurrentRunningNumbeOfOpInvoice(2408,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				
				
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
		return OpIvid;
	}
	
	//  OP INVOICE NO
public String getInvoiceNo( UserProfilesTbl user){
		
		
		String OpInvoice = "";
		String genBy				=	user.getUserName()+"-";
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		int year = Calendar.getInstance().get(Calendar.YEAR);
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
		try {
		        session.beginTransaction();
		        OpInvoice 		=	util.getCurrentRunningNumbeOfOpInvoice(2408,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				session.getTransaction().commit();
			}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return OpInvoice;
	}
// ramakrishna
public String opivid(String episodeid,UserProfilesTbl user){
		
		
		
		String eisd = episodeid;
		String OpIvid = "";
		String genBy				=	user.getUserName()+"-";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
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
		try {
			
			session.beginTransaction();
			OpIvid							=	(String)session.createQuery("select billNo  from PatientPaymentHeaderTbl p  where p.episodeDetailsTbl.episodeId='"+eisd+"'").uniqueResult();
			
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return OpIvid;
	}
// ramakrishna
public String getBiilNoFromAuthorizationTable(String billid){
	
	String billNo ="" ;
	
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		billNo							=	(String)session.createQuery("select billNo  from AuthorizeHeaderTbl p  where p.patientPaymentHeaderTbl.billNo='"+billid+"'").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return billNo;
}


public String AuthId(String patientId,String episodeid){
	
	
	
	String eisd = episodeid;
	String pid = patientId;
	String authenticatedid="";
	
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		authenticatedid							=	(String)session.createQuery("select p.authorizeHeaderId  from AuthorizeHeaderTbl p  where p.episodeDetailsTbl.episodeId='"+eisd+"' and p.patientDetailsTbl.patientId='"+pid+"' ").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return authenticatedid;
}
public Double TotalPayamount(String billid,UserProfilesTbl user){
	
	
	
	
	Double ToatlPaid = 0.0;
	String genBy				=	user.getUserName()+"-";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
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
	try {
		session.beginTransaction();
		ToatlPaid							=	(Double)session.createQuery("select p.amountReceived  from PatientPaymentHeaderTbl p  where p.billNo='"+billid+"'").uniqueResult();
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return ToatlPaid;
}
public Double TotalAuthAmount(String AuthenticatedId,UserProfilesTbl user){
	
	Double ToatlPaid = 0.0;
	String genBy				=	user.getUserName()+"-";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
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
	try {
		
		session.beginTransaction();
		ToatlPaid							=	(Double)session.createQuery("select a.authorizeAmount  from AuthorizeHeaderTbl a  where a.authorizeHeaderId='"+AuthenticatedId+"'").uniqueResult();
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return ToatlPaid;
}
public Double TotalAmountForPatientHeader(String billid,UserProfilesTbl user){
	
	
	
	String bilid = billid;
	Double ToatlPaid = 0.0;
	String genBy				=	user.getUserName()+"-";
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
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
	try {
		session.beginTransaction();
		ToatlPaid							=	(Double)session.createQuery("select h.amountReceived  from PatientPaymentHeaderTbl h  where h.billNo='"+bilid+"'").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return ToatlPaid;
}
public  String EpType(String episodeid) {
	
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	
	String EpiType="";
	try {
		session.beginTransaction();
		EpiType							=	(String)session.createQuery(" select e.episodeType  from EpisodeDetailsTbl e  where e.episodeId='"+episodeid+"'").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return EpiType;
	
	
}

public  String getDepositId(String patientId) {
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	String depositId="";
	try {
		session.beginTransaction();
		depositId							=	(String)session.createQuery(" select s.splDepHeaderId  from SplDepHeaderTbl s  where s.patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return depositId;
}


public  Double getDepositAmount(String depositId) {
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	Double depositamt=0.0 ;
	try {
		session.beginTransaction();
		depositamt							=	(Double)session.createQuery(" select s.availableAmount  from SplDepHeaderTbl s  where s.splDepHeaderId='"+depositId+"'").uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return depositamt;
}

public ArrayList selectDepositBean(String depositId){
	
	Session session		=	null;
	ArrayList depositList = null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		depositList		=	(ArrayList)session.createQuery("from SplDepHeaderTbl a where a.splDepHeaderId='"+depositId+"'").list();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally{
		 if(session.isOpen()){session.close();}
	}
	return depositList;
}
// ramakrishna
public DiscountHeaderTbl selectDiscountBean(String discountHeaderId){
	
	
	DiscountHeaderTbl	bean			=	null;
	Session session		=	null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		DiscountHeaderTbl head		=	(DiscountHeaderTbl)session.createQuery("from DiscountHeaderTbl a where a.discountId='"+discountHeaderId+"' ").uniqueResult();
		if(head!=null){
			bean=new DiscountHeaderTbl();
			bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
			bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
			bean.setPaymentDetailsTbl(head.getPaymentDetailsTbl());
			bean.setPatientPaymentHeaderTbl(head.getPatientPaymentHeaderTbl());
			bean.setTotalDiscountAmount(head.getTotalDiscountAmount());
			bean.setAuthorizeHeaderTbl(head.getAuthorizeHeaderTbl());
			bean.setBillFlag(head.getBillFlag());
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

	public synchronized String RtinsertIntoDb(PaymentDetailsTbl outbean1,UserProfilesTbl user) {
		
		boolean flag				=	false;
		String id 								= 	"";
		String genBy				=	user.getUserName()+"-";
		long serverTime				=	System.currentTimeMillis();
		Date resultDate				=	new	Date(serverTime);
		Calendar cal 			= 	Calendar.getInstance();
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
		try {
			String episodetype 					= 	outbean1.getEpisodeType();
			outbean1.setGeneratedDate(resultDate);
			outbean1.setGeneratedTime(cal.getTime());
			outbean1.setGeneratedBy(genBy);
			int year = Calendar.getInstance().get(Calendar.YEAR);
		if (episodetype.equalsIgnoreCase("rtd") ) {
				
				if (outbean1.getPaymentType().equalsIgnoreCase("RTRC")) {
					id 							=	util.getCurrentRunningNumberAndUpdateWithYear(2433,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					if (id != null && !id.equals("")) {
						outbean1.setReceiptId(id);
						flag			=	save(outbean1);
						
						if(flag){
							Double payingAmount=outbean1.getTotalAmount();
							String billNo=outbean1.getPatientPaymentHeaderTbl().getBillNo();
							String 	AuthenticatedId = getAuthIdBasedOnBillNo(outbean1.getPatientDetailsTbl().getPatientId(),outbean1.getEpisodeDetailsTbl().getEpisodeId(),outbean1.getPatientPaymentHeaderTbl().getBillNo());
							AuthorizeHeaderTbl autheader = new AuthorizeHeaderTbl();
							autheader =selectAuthBean(AuthenticatedId);
							autheader.setAuthorizeHeaderId(AuthenticatedId);
							if(autheader!=null && !autheader.equals("")){
								if(AuthenticatedId!=null && !AuthenticatedId.equals("")){
								Double TotalPayAmount = TotalAuthAmount(AuthenticatedId,user);
								Double FinalAuthAmount =0.0;
								if(TotalPayAmount>0){
										FinalAuthAmount = TotalPayAmount-payingAmount;
										autheader.setAuthorizeAmount(FinalAuthAmount);
								}
								else{
									autheader.setAuthorizeAmount(0.0);
								}
								}
							}
							PaymentDetailsTbl paymentTable = new PaymentDetailsTbl();
							paymentTable.setReceiptId(id);
							autheader.setPaymentDetailsTbl(paymentTable);
							PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
							if(billNo!=null && !billNo.equals("")){ 
								payHead.setBillNo(billNo);
							}
							else{//need to implement failed status
								payHead.setBillNo("0");
							}
							autheader.setPatientPaymentHeaderTbl(payHead);
							autheader.setAuthorizeDate(resultDate);
							autheader.setAuthorizeTime(cal.getTime());
							autheader.setAuthorizeBy(genBy);
							util.update(autheader);
								
					}
						}
				} else {
					if (outbean1.getPaymentType().equalsIgnoreCase("RTAR")) {
						id 							=	util.getCurrentRunningNumberAndUpdateWithYear(2434 ,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						if (id != null && !id.equals("")) {
							
							outbean1.setReceiptId(id);
							flag		=	save(outbean1);
							
						}
					}
				}

			}
			if(flag){
				id								=	id;
			}else{
				id="";
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
	}
	
	public synchronized String insertIntoDb1(UserProfilesTbl user) {
		
		boolean saveFlag						=	false;
		String id 								= 	"";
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
		try {
			int year = Calendar.getInstance().get(Calendar.YEAR);
			id 			=	util.getCurrentRunningNumberForEpisodeCreation(2294,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			
			if (id != null && !id.equals("") ) {
				AuthorizeHeaderTbl auth	=	 new AuthorizeHeaderTbl();
				auth.setAuthorizeHeaderId(id);
				boolean flag			=	save(auth);
				if(flag){
					saveFlag			=	true;
					util.updateCurrentRunningNumberForEpisode(2294,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				}
			}
			if(saveFlag){
				id			 =	id;
			}else{
				id="";
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
	}
	
	public boolean save(Object bean) {
		
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * @param billno
	 * @return no of rows effected
	 */
	public int updateBillno(String billno) {
		
		int effRows 							= 	0;
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			PaymentDetailsTbl pay				=	new PaymentDetailsTbl();
			pay									=	(PaymentDetailsTbl)session.createQuery("from PaymentDetailsTbl p where p.receiptId='"+billno+"'").uniqueResult();
			session.getTransaction().commit();
			PatientPaymentHeaderTbl patPay		=	new PatientPaymentHeaderTbl();
			patPay.setBillNo(pay.getReceiptId());
			pay.setPatientPaymentHeaderTbl(patPay);
			util.update(pay);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return effRows;
	}
	
	public ArrayList materialGroupAmount(PaymentDetailsTbl pbean) {
		
		
		MaterialGroupAmountVO amountVO			=	null;
		ArrayList				list			=	new	ArrayList();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query query								=	session.createQuery("select sum(e.quantity*e.servicePrice),e.masterMaterialGroupSpTbl.materialGroupSpId,m.materialGroupSpDesc from EpisodeServiceRenderedTbl e,MasterMaterialGroupSpTbl m where e.masterMaterialGroupSpTbl.materialGroupSpId=m.materialGroupSpId and e.patientDetailsTbl.patientId ='"+pbean.getPatientDetailsTbl().getPatientId()+"'and e.episodeDetailsTbl.episodeId ='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1 and e.paymentFlag=0  group by e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.masterMaterialGroupSpTbl.materialGroupSpId,m.materialGroupSpDesc");
			Iterator it			=	query.iterate();
			while(it.hasNext()){
				amountVO							=	new MaterialGroupAmountVO();
				Object[] bean		=	(Object[])it.next();
				amountVO.setTotalAmount(Double.parseDouble(String.valueOf(bean[0])));
				amountVO.setMaterialGroupSpId((String.valueOf(bean[1])));
				amountVO.setMaterialGroupSpDesc(String.valueOf(bean[2]));
				
				list.add(amountVO);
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
		return list;
	}
	
	public int getGlAccountFromPaymentMode(PaymentDetailsTbl bean){
		
		int glAcNo=0;
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+bean.getMasterPaymentModeTbl().getPaymentModeId()+"").uniqueResult();
			if(glNo!=null){
				glAcNo					=	glNo;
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
		
		return glAcNo;
	}
	
	public int getGlAccountFromPaymentMode(Integer paymentModeId){
		
		int glAcNo=0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+paymentModeId+"").uniqueResult();
			if(glNo!=null){
				glAcNo					=	glNo;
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
		
		return glAcNo;
	}
	
	public String getProfitCenter(String materialServiceId) {
		
		
		String profitCenter	=	"";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			profitCenter 	=	(String)session.createQuery("select e.msProfitCenterSpTbl.profitCenterSpId from MsPcPlantAssgnSpTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return profitCenter;
	}
	
	public String getDepartmentDesc(String materialServiceId) {
		
		String profitCenter	=	"";
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			profitCenter 	=	(String)session.createQuery("select e.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl e where e.materialServiceSpId='"+materialServiceId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return profitCenter;
	}
	
	public String getDescFromId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	null;
		String desc         				=   "";
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	
	public Integer getPatientCategory(String patientId) {		
		Session session 				= 	null;
		Integer id         				=   0;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			id							=	(Integer)session.createQuery("select p.masterPatientcategoryTbl.patientCategoryId from PatientDetailsTbl p where p.patientId='"+patientId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return id;
	}
	
	public Byte getRegistrationAuthorize(String patientId) {		
		Session session 					= 	null;
		Byte due         				=   0;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			due							=	(Byte)session.createQuery("select p.dueFlag from PatientDetailsTbl p where p.patientId='"+patientId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return due;
	}
	
	public Integer updateDiscount(String patientId ,String episodeId) {		
		Session session 					= 	null;
		Integer id         				=   0;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			id							=	session.createQuery("update DiscountHeaderTbl d set totalDiscountAmount='0' where d.patientDetailsTbl.patientId='"+patientId+"' and d.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();	
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return id;
	}
	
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
	
	public ArrayList selectAuthorizeListFromDb(PaymentDetailsTbl bean){
		
		ArrayList 	epServiceList	=	null;	
		ArrayList	list			=	new ArrayList();
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql 			=	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' " +
									"and e.deleteFlag=1  and authorizeFlag=1  "
									+"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"')";
			epServiceList		=	(ArrayList)session.createQuery(sql).list();
			
			Double authAmt		= null;
			authAmt				=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.authorizeFlag='1' and e.deleteFlag='1'").uniqueResult();
			if(authAmt == null){
				authAmt					=	0.0;
			}
			Iterator it 					= 	epServiceList.iterator();
			while(it.hasNext()){
				EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)it.next();
				PaymentDetailsTbl pbill 	= 	new PaymentDetailsTbl();
				pbill.setEpisodeDetailsTbl(epSer.getEpisodeDetailsTbl());
				pbill.setPatientDetailsTbl(epSer.getPatientDetailsTbl());
				pbill.setEpisodeType(epSer.getEpisodeDetailsTbl().getEpisodeType());
				pbill.setGender(epSer.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
				pbill.setQuantity(epSer.getQuantity());
				if(epSer.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					pbill.setConsultingDr(epSer.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+epSer.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
				}
				SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
				if(epSer.getPatientDetailsTbl().getDob()!=null)  {
					String age					=	util.convertDatetoAge(sdf.format(epSer.getPatientDetailsTbl().getDob()));
					pbill.setAge(age);
				}
				pbill.setServiceRender(epSer.getServiceRenderedId());
				pbill.setSerprice(epSer.getServicePrice()*epSer.getQuantity());
				pbill.setAuthorizedAmt(authAmt);
				pbill.setSerName(epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc());
				pbill.setMaterialServiceId(epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
				pbill.setMaterialId(epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().toString());
				pbill.setMaterialDesc(epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
				pbill.setInvoiceSpNo(epSer.getInvoiceSpNo());
				
				list.add(pbill);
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
		return list;
	}
	public Double selectopdAuthorizeListFromDb(PaymentDetailsTbl bean){
		
		Double outstandingAmount=0.0;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			outstandingAmount							=	(Double)session.createQuery("select authorizeAmount  from AuthorizeHeaderTbl a  where a.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and and a.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and a.authorizeAmount>0 ").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return outstandingAmount;
	}
	public String selectAuthHeader(String patientId, String episodeId){
		
		String AuthId="";
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthId			=	(String)session.createQuery("select authorizeHeaderId  from AuthorizeHeaderTbl a  where a.patientDetailsTbl.patientId='"+patientId+"' and a.episodeDetailsTbl.episodeId='"+episodeId+"' ").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return AuthId;
	}
	// ramakrishna
	public String getAuthIdBasedOnBillNo(String patientId, String episodeId,String billNo){
		
		String AuthId="";
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthId			=	(String)session.createQuery("select authorizeHeaderId  from AuthorizeHeaderTbl a  where a.patientDetailsTbl.patientId='"+patientId+"' and a.episodeDetailsTbl.episodeId='"+episodeId+"' and a.patientPaymentHeaderTbl.billNo='"+billNo+"' ").uniqueResult();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return AuthId;
	}
	public PaymentDetailsTbl selectAuthorizeListForRt(String episodeId){
		
		PaymentDetailsTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthorizeHeaderTbl head		=	(AuthorizeHeaderTbl)session.createQuery("from AuthorizeHeaderTbl a where a.episodeDetailsTbl.episodeId='"+episodeId+"' and a.episodeDetailsTbl.episodeId in (select e.episodeDetailsTbl.episodeId from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.authorizeFlag=1 group by e.episodeDetailsTbl.episodeId)").uniqueResult();
			if(head!=null){
				bean=new PaymentDetailsTbl();
				bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
				bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
				bean.setAuthorizeAmount(head.getAuthorizeAmount());
				if(head.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
					String age					=	util.convertDatetoAge(sdf.format(head.getPatientDetailsTbl().getDob()));
					bean.setAge(age);
				}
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
	public AuthorizeHeaderTbl selectAuthorizeListForop(String patientId, String episodeId){
		
		AuthorizeHeaderTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthorizeHeaderTbl head		=	(AuthorizeHeaderTbl)session.createQuery("from AuthorizeHeaderTbl a where a.episodeDetailsTbl.episodeId='"+episodeId+"' and a.patientDetailsTbl.patientId='"+patientId+"' and a.authorizeAmount>0 " ).uniqueResult();
			if(head!=null){
				bean=new AuthorizeHeaderTbl();
				bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
				bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
				bean.setAuthorizeAmount(head.getAuthorizeAmount());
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
	public AuthorizeHeaderTbl selectAuthorizeListForopNew(String patientId, String episodeId){
		AuthorizeHeaderTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthorizeHeaderTbl head		=	(AuthorizeHeaderTbl)session.createQuery("from AuthorizeHeaderTbl a where a.episodeDetailsTbl.episodeId='"+episodeId+"' and a.patientDetailsTbl.patientId='"+patientId+"'  and a.authorizeAmount>0 " ).uniqueResult();
			if(head!=null){
				bean=new AuthorizeHeaderTbl();
				bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
				bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
				bean.setAuthorizeAmount(head.getAuthorizeAmount());
				bean.setPatientPaymentHeaderTbl(head.getPatientPaymentHeaderTbl());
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
public AuthorizeHeaderTbl selectAuthorizeListForopNewd(String patientId, String episodeId){
	AuthorizeHeaderTbl	bean			=	null;
	Session session		=	null;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		AuthorizeHeaderTbl head		=	(AuthorizeHeaderTbl)session.createQuery("from AuthorizeHeaderTbl a where a.episodeDetailsTbl.episodeId='"+episodeId+"' and a.patientDetailsTbl.patientId='"+patientId+"'  and a.authorizeAmount>0 " ).uniqueResult();
		if(head!=null){
			bean=new AuthorizeHeaderTbl();
			bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
			bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
			bean.setAuthorizeAmount(head.getAuthorizeAmount());
			bean.setPatientPaymentHeaderTbl(head.getPatientPaymentHeaderTbl());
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
public AuthorizeHeaderTbl selectAuthBean(String AuthId){
		
		
		
		
		AuthorizeHeaderTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			AuthorizeHeaderTbl head		=	(AuthorizeHeaderTbl)session.createQuery("from AuthorizeHeaderTbl a where a.authorizeHeaderId='"+AuthId+"' ").uniqueResult();
			if(head!=null){
				bean=new AuthorizeHeaderTbl();
				bean.setEpisodeDetailsTbl(head.getEpisodeDetailsTbl());
				bean.setPatientDetailsTbl(head.getPatientDetailsTbl());
				bean.setAuthorizeAmount(head.getAuthorizeAmount());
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
public PatientPaymentHeaderTbl selectPaymentHeader(String billid){
		
		
		
		
		PatientPaymentHeaderTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			PatientPaymentHeaderTbl pbean		=	(PatientPaymentHeaderTbl)session.createQuery("from PatientPaymentHeaderTbl a where a.billNo='"+billid+"'" ).uniqueResult();
			if(pbean!=null){
				bean=new PatientPaymentHeaderTbl();
				bean.setEpisodeDetailsTbl(pbean.getEpisodeDetailsTbl());
				bean.setPatientDetailsTbl(pbean.getPatientDetailsTbl());
				bean.setTotalBillAmount(pbean.getTotalBillAmount());
				bean.setGeneratedBy(pbean.getGeneratedBy());
				bean.setGenerateTime(pbean.getGenerateTime());
				bean.setAmountReceived(pbean.getAmountReceived());
				bean.setGeneratedDate(pbean.getGeneratedDate());
				bean.setBillNo(pbean.getBillNo());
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

	public ArrayList invoiceGroupAmount(String patientId,String episodeId) {
		
		ArrayList				list		=	new	ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query query						=	session.createQuery("select sum(e.quantity*e.servicePrice),e.invoiceSpNo,e.episodeDetailsTbl.episodeId,e.invoiceSpNo,e.episodeDetailsTbl.episodeType from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.authorizeFlag=1 and e.deleteFlag=1 group by e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.invoiceSpNo,e.episodeDetailsTbl.episodeType");
			Iterator it						=	query.iterate();
			while(it.hasNext()){
				Object[] bean				=	(Object[])it.next();
				
				ArrayList list1				=	(ArrayList)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where  d.episodeServiceRenderedTbl.invoiceSpNo='"+bean[1].toString()+"' and d.episodeServiceRenderedTbl.deleteFlag=1").list();
				Iterator it1				=	list1.iterator();
				Double disAmt				=	0.00;
				while(it1.hasNext()){
					disAmt	=	disAmt	+	Double.parseDouble(it1.next().toString());
				}
				
				bean[3]	=	disAmt;//replace of invoiceNo
				
				list.add(bean);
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
		return list;
	}
	
	public ArrayList selectEpisodeRenderForInvoice(String patid, String epiid, String invoiceNo) {
		
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and  "+
												"and e.episodeDetailsTbl.episodeId='"+epiid+"' and e.invoiceSpNo='"+invoiceNo+"' and e.authorizeFlag=1 and e.deleteFlag=1"+
												"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
	}
	
	public Double getAuthorizeAmount(String patid, String epiid) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Double authAmt				=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' and e.authorizeFlag='1'").uniqueResult();
				if(authAmt!=null){
					count10					=	authAmt;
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
		return count10;
	}
	
	public Double getAuthorizeAmountByReceipt(String receiptId) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Double authAmt				=	(Double)session.createQuery("select sum(p.authorizeAmount) from PaymentDetailsTbl p where p.receiptId='"+receiptId+"'").uniqueResult();
				if(authAmt!=null){
					count10					=	authAmt;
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
		return count10;
	}
	public String getAuthorizeIdByReceipt(String receiptId) {
		
		String authId	="";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			 authId				=	(String)session.createQuery("select p.authorizeHeaderTbl.authorizeHeaderId from PaymentDetailsTbl p where p.receiptId='"+receiptId+"'").uniqueResult();
				
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return authId;
	}
	// ramakrishna
	public Double getAuthorizeAmountByReceiptId(String receiptId) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Double authAmt				=	(Double)session.createQuery("select sum(p.amount) from AuthorizeDetailsTbl p where p.paymentDetailsTbl.receiptId='"+receiptId+"'").uniqueResult();
				if(authAmt!=null){
					count10					=	authAmt;
				}
				else{
					
					Double secondAuthAmt				=	(Double)session.createQuery("select sum(p.secondamount) from AuthorizeDetailsTbl p where p.paymentDetailsTbl.receiptId='"+receiptId+"'").uniqueResult();
					if(secondAuthAmt!=null){
						count10 = secondAuthAmt;
					}
					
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
		return count10;
	}
	public Double getsecondAuthorizeAmountByReceiptId(String receiptId) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
					Double secondAuthAmt				=	(Double)session.createQuery("select sum(p.secondamount) from AuthorizeDetailsTbl p where p.paymentDetailsTbl.receiptId='"+receiptId+"'").uniqueResult();
					if(secondAuthAmt!=null){
						count10 = secondAuthAmt;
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
		return count10;
	}// ramakrishna
	public Double getTotalAuthorizeAmountByReceiptIdForPrint(String receiptId) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Double authAmt				=	(Double)session.createQuery("select sum(p.amount) from AuthorizeDetailsTbl p where p.paymentDetailsTbl.receiptId='"+receiptId+"'").uniqueResult();
				if(authAmt!=null){
					count10					=	authAmt;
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
		return count10;
	}
	public Double getReceiptAmountByReceiptId(String receiptId) {
		
		double count10	=	0.00;
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Double totAmount				=	(Double)session.createQuery("select p.totalAmount from PaymentDetailsTbl p where p.receiptId='"+receiptId+"'").uniqueResult();
				if(totAmount!=null){
					count10					=	totAmount;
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
		return count10;
	}
	public void updatePrintCount(String receiptId,Integer printCount) {
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.createQuery("update PaymentDetailsTbl p set p.printCount="+printCount+" where p.receiptId='"+receiptId+"'").executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	}
	
	public ArrayList getDiscountList(String patid, String epiid) {
		ArrayList discountList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' "+
												"and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl=null";
			discountList					=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return discountList;
	}
	
	public ArrayList getDiscountByServiceList(String patid, String epiid) {
		ArrayList discountList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from DiscountHeaderTbl d where d.patientDetailsTbl.patientId='"+patid+"' "+
												"and d.episodeDetailsTbl.episodeId='"+epiid+"' and d.paymentDetailsTbl=null";
			discountList					=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return discountList;
	}
	
	public void updateDisountTbl(PaymentDetailsTbl bean) {
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"update DiscountHeaderTbl d set d.paymentDetailsTbl.receiptId='"+bean.getReceiptId() +"' where d.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' "+
												"and d.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and d.paymentDetailsTbl=null";
			session.createQuery(sql).executeUpdate();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	}
	
	public ArrayList getPaymentModeWiseAmount(String receiptId) {
		ArrayList list	=	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"select m.masterPaymentModeTbl.paymentModeDesc,m.amount from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+receiptId+"'";
			list							=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList<MultiModePaymentDetailsTbl> getPaymentModeObject(String receiptId) {
		ArrayList<MultiModePaymentDetailsTbl> list		=	new ArrayList();
		Session session 	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from MultiModePaymentDetailsTbl m where m.paymentDetailsTbl.receiptId='"+receiptId+"'";
			list							=	(ArrayList<MultiModePaymentDetailsTbl>)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public String printOutPatientReceipt(PaymentDetailsTbl pbean,ArrayList list,ArrayList authList,Double payingAmount,Double dueAmount,Double authAmount,Double authDisAmt,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		String 	receiptId	=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String referrelSource = " ";
		String refSourceName = " ";
		String symbol	=	"\u20B9";
		Double finalTotalAmount = 0.00;
		String outstandingamount = authAmount.toString();
		String payingamount = payingAmount.toString();
		String  convert		=			"";
		
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pbean.getReceiptId());
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pbean.getReceiptId()!=null && !pbean.getReceiptId().equals("")){
				receiptId		=		pbean.getReceiptId();
			}
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	pat.getMasterTitleTbl().getTitleDesc();
			}
			
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			if(epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		=		epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi != null && epi.getRefDoctor() != null) {
				refSourceName		=		epi.getRefDoctor();
			}
			
			
			if(request.getParameter("totalBillAmount")!=null && !request.getParameter("totalBillAmount").equals("")){
				finalTotalAmount				=	Double.parseDouble(request.getParameter("totalBillAmount"));	
			}
			
			boolean status = isApportionmentDone(patientId, episodeId);
			
			discVal 					= 	util.getDiscountAmountByReceiptNo(patientId,episodeId,receiptId);
			if(discVal!=null && !discVal.equals("")){
				
			}else{
				discVal = "0.0";
			}
			if(pbean.getReceiptId().startsWith("OPCS")){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidReceiptNo(patientId,episodeId,receiptId);
			}else{
				netAmtVal	=	"0.00";
			}
			//totamt					=	Double.parseDouble(netAmtVal) + oustandAmt;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(list!=null){
				Iterator it=list.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
					PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
					if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						
						department	=	payBean.getDepartment();
					}
				}	
			}
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+pbean.getReceiptId()+".pdf";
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
			String header="";
			String	payerName=pbean.getPayerName();
			if(pbean.getPaymentType().equalsIgnoreCase("OPCS")){
				header="OUT PATIENT- CASH  RECEIPT";
			}else{
				header="OUT PATIENT- CASH  RECEIPT";
				
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+docTitle+" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,10,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,10,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,10,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,10,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			
			if(status){
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("__________________________________________________________________________"));
                //for op payer type
				float[] widthsDR1 = {0.40f,0.30f,0.15f};
				
				PdfPTable table2 = new PdfPTable(widthsDR1);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(finalTotalAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				m3.disableBorderSide(Rectangle.BOX);
				m2.disableBorderSide(Rectangle.BOX);
				m1.disableBorderSide(Rectangle.BOX);
				table2.addCell(m1);
				table2.addCell(m2);
				table2.addCell(m3);
				document.add(table2);
				PdfPTable table21 = new PdfPTable(widthsDR1);
				table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table21.setWidthPercentage(100);
				
					table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
					PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					n3.disableBorderSide(Rectangle.BOX);
					n2.disableBorderSide(Rectangle.BOX);
					n1.disableBorderSide(Rectangle.BOX);
					table21.addCell(n1);
					table21.addCell(n2);
					table21.addCell(n3);
					
				PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(finalTotalAmount	-	(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				o3.disableBorderSide(Rectangle.BOX);
				o2.disableBorderSide(Rectangle.BOX);
				o1.disableBorderSide(Rectangle.BOX);
				table21.addCell(o1);
				table21.addCell(o2);
				table21.addCell(o3);
				
				
				PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				p3.disableBorderSide(Rectangle.BOX);
				p2.disableBorderSide(Rectangle.BOX);
				p1.disableBorderSide(Rectangle.BOX);
				table21.addCell(p1);
				table21.addCell(p2);
				table21.addCell(p3);
				//cheque
				Double d			=			Double.parseDouble(netAmtVal);
				Long  roundAmt		=			Math.round(d);
				String st			=			String.valueOf(roundAmt);
				int roundAmt1		=			Integer.parseInt(st);
				if(pbean.getReceiptNo().startsWith("OPCS")){
					convert		=			convertNumToWord(roundAmt1);
					convert				=	"Amount of "+symbol+" "+df.format(Double.parseDouble(payingamount))+"/- (Rupees "+convert+" only)";
				}
				
				PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(finalTotalAmount	-	Double.parseDouble(discVal) - Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				q3.disableBorderSide(Rectangle.BOX);
				q2.disableBorderSide(Rectangle.BOX);
				q1.disableBorderSide(Rectangle.BOX);
				table21.addCell(q1);
				table21.addCell(q2);
				table21.addCell(q3);
				document.add(table21);
				
				document.add(new Paragraph("_________________________________________________________________________"));
				
			}else{
			//op for cash
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);
			
			if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				int sno=1;
				if(list!=null){
					Iterator it=list.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						if(netprice>0){
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table11.addCell(l1);
							table11.addCell(l2);
							table11.addCell(l3);
						}
					}
				}
				if(authList!=null){
					Iterator it=authList.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l11.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l13.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName()+"(A)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				}
				document.add(table11);
			}else{
				PdfPTable table12 = new PdfPTable(widthsDR);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				
				if(list!=null && list.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
						
					Iterator it=list.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
						if(payBean.getSerprice()>0){
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}
					}
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				
				if(authList!=null && authList.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
							
					Iterator it=authList.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
						if(payBean.getSerprice()>0){
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}
					}
					
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				document.add(table12);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR12);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total  Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt	-	(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(payingamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			//cheque
			Double d			=			Double.parseDouble(netAmtVal);
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
		
			if(pbean.getReceiptNo().startsWith("OPCS")){
				convert		=			convertNumToWord(roundAmt1);
				
				convert				=	"Amount of "+symbol+" "+df.format(Double.parseDouble(payingamount))+"/- (Rupees "+convert+" only)";
			}
			//cheque
			
			/*PdfPCell q1 =new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell q2 =new PdfPCell(new  Paragraph("Bill OutStanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell q3 =new PdfPCell(new Paragraph(""+df.format(totamt	-	(Double.parseDouble(discVal)+authDisAmt)	-	Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
			q3.setHorizontalAlignment(PdfPCell.NO_BORDER);
			q2.setHorizontalAlignment(PdfPCell.NO_BORDER);
			q1.setHorizontalAlignment(PdfPCell.NO_BORDER);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);*/
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(outstandingamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			document.add(new Paragraph("_________________________________________________________________________"));
		}
			Paragraph q11 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q11);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			document.add(pForm2);
			
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());

			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return pbean.getReceiptId();
	}

	public String printOutPatientReceiptAuthorize(PaymentDetailsTbl pbean,ArrayList list,ArrayList authList,Double authDisAmt,HttpServletRequest request,String invoiceNo) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		String	netAmtVal	=	"0.00";
		Double	totamt		=	0.00;
		String 	receiptId	=	"";
		String	location	=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String symbol	=	"\u20B9";
		
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pbean.getReceiptId());
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pbean.getReceiptId()!=null && !pbean.getReceiptId().equals("")){
				receiptId		=		pbean.getReceiptId();
			}
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	pat.getMasterTitleTbl().getTitleDesc();
			}
			
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			if(pat.getCorrStreet()!=null && !pat.getCorrStreet().equals("")){
				location		=		pat.getCorrStreet();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			discVal 					= 	util.getDiscountAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			if(discVal!=null && !discVal.equals("")){
				
			}else{
				discVal = "0.0";
			}
			if(pbean.getReceiptNo().startsWith("RTRC")){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
				if(netAmtVal==null || netAmtVal.equals("")){
					netAmtVal	=	"0.00";
				}
			}else{
				netAmtVal	=	"0.00";
			}
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(list!=null){
				Iterator it=list.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
					PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
					if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						department	=	payBean.getDepartment();
					}
				}	
			}
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+pbean.getReceiptNo()+".pdf";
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
			String header="";
			if(pbean.getPaymentType().equalsIgnoreCase("RTRC")){
				header="RT PATIENT BILL";
			}else{
				header="OUT PATIENT- CREDIT BILL";
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Sex :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+docTitle+" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);
			
			if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				int sno=1;
				if(list!=null){
					Iterator it=list.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				}
				if(authList!=null){
					Iterator it=authList.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							l11.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l13.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName()+"(A)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				}
				document.add(table11);
			}else{
				PdfPTable table12 = new PdfPTable(widthsDR);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				if(list!=null && list.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
						
					Iterator it=list.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
					}
					
					
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				
				if(authList!=null && authList.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
							
					Iterator it=authList.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
							serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
					}
					
					
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				document.add(table12);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			if(discVal != null && !discVal.equals("") && (Double.parseDouble(discVal))>0){
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			}
			
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt	-	(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			//cheque
			Double d			=			Double.parseDouble(netAmtVal);
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String  convert		=			"";
			if(pbean.getReceiptNo().startsWith("RTRC")){
				convert		=			convertNumToWord(roundAmt1);
				
				convert				=	"Amount of "+symbol+" "+netAmtVal+"/- (Rupees "+convert+" only)";
			}
			//cheque
			
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt	-	(Double.parseDouble(discVal))	-	Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			Paragraph q11 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q11);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			float[] widthsDR3={0.15f,0.25f,0.60f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeWiseAmount(receiptId);
			Iterator it		=	paymentModeAmt.iterator();
			while(it.hasNext()){
				String	mode		=	"";
				Double	amt			=	0.00;
				Object[] obj	=	(Object[])it.next();
				if(obj.length>0 && obj[0]!=null){
					mode		=	obj[0].toString();
				}
				if(obj.length>1 && obj[1]!=null){
					amt			=	(Double)obj[1];
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(":  "+symbol+""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			String st3="";
			Paragraph para3 =new  Paragraph(""+st3,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return pbean.getReceiptId();
	}
	
	public String printOutPatientReceiptAuthorize1(PaymentDetailsTbl pbean,ArrayList list,ArrayList authList,Double totAmount,Double payingAmount, Double authDisAmt,Double authAmount,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		Double	totamt		=	0.00;
		String 	receiptId	=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String symbol	=	"\u20B9";
		String totamount = totAmount.toString();
		String outstandingamount = authAmount.toString();
		String payingamount = payingAmount.toString();
		
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pbean.getReceiptId());
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getReceiptId()!=null && !pbean.getReceiptId().equals("")){
				receiptId		=		pbean.getReceiptId();
			}
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	pat.getMasterTitleTbl().getTitleDesc();
			}
			
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			
			if(authDisAmt!=null && !authDisAmt.equals("")){
				discVal=authDisAmt.toString();
				
			}else{
				discVal = "0.0";
			}
			
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(list!=null){
				Iterator it=list.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
					PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
					if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						
						department	=	payBean.getDepartment();
					}
				}	
			}
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+pbean.getReceiptId()+".pdf";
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
			String header="";
			String payerName="";
			if(pbean.getPaymentType().equalsIgnoreCase("OPCS"))
				header="OUT PATIENT- CASH BILL";
				payerName=pbean.getPayerName();
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			c11.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+docTitle+" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,10,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,10,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,10,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,10,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			document.add(table1);
			
			if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				int sno=1;
				if(list!=null){
					Iterator it=list.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				}
				if(authList!=null){
					Iterator it=authList.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
							l11.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l13.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName()+"(A)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
						l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l3.disableBorderSide(Rectangle.BOX);
						l2.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
					}
				}
				document.add(table11);
			}else{
				PdfPTable table12 = new PdfPTable(widthsDR);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				if(list!=null && list.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
						
					Iterator it=list.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
					}
					
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				
				if(authList!=null && authList.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
							
					Iterator it=authList.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();
							serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
						}else{
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
						}
					}
					PdfPCell  l1  =new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table12.addCell(l1);
					table12.addCell(l2);
					table12.addCell(l3);
					
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				document.add(table12);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(totamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			if(discVal != null && !discVal.equals("") && (Double.parseDouble(discVal))>0){
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			}
			
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(totamount)	-	(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(payingamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			//cheque
			Double d			=			Double.parseDouble(payingamount );
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String  convert		=			"";
			if(pbean.getReceiptNo().startsWith("OPCS")){
				convert		=			convertNumToWord(roundAmt1);
				
				convert				=	"Amount of "+symbol+" "+payingamount +"/- (Rupees "+convert+" only)";
			}
			//cheque
			
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(outstandingamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			document.add(new Paragraph("_________________________________________________________________________"));
			
			Paragraph q11 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q11);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			float[] widthsDR3={0.15f,0.25f,0.60f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeWiseAmount(receiptId);
			Iterator it		=	paymentModeAmt.iterator();
			while(it.hasNext()){
				String	mode		=	"";
				Double	amt			=	0.00;
				Object[] obj	=	(Object[])it.next();
				if(obj.length>0 && obj[0]!=null){
					mode		=	obj[0].toString();
				}
				if(obj.length>1 && obj[1]!=null){
					amt			=	(Double)obj[1];
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(":  "+symbol+""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
			}
			document.add(table3);
			
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r3);
			document.add(table22);
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return pbean.getReceiptId();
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
    	return s.trim();
    }
    
	public String opdAuthBillReprint(String patientId,String billno,String episodeId,String receiptId,Integer printCount,HttpServletRequest request,String invoiceNo){
		
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df     	= 	new DecimalFormat("##,###,##,##0.00");
		try{
			String	patientName	       =	"";
			String	age			       =	"";
			String	gender		       =	"";
			String	consultingDr       =	"";
			String	location	       =	"";
			String	title		       =	"";
			String	date		       =	"";
			String	time		       =	"";
			String	discVal		       =	"";
			String	department	       =	"";
			Double	totamt		       =	0.00;
			Double	authAmt		       =	0.00;
			String  referrelSource     =   "";
			String  refSourceName	   =   "";
			Double outstandingamount=0.0;
		
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			PaymentDetailsTbl bean=selectPaymenteBean(receiptId);
			session.getTransaction().commit();
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 		=	request.getRealPath("/");
			str 			=	str+"/Prints/Payment"+receiptId+".pdf";
			
			String path1 		=	request.getRealPath("/");
			path1			=	path1+"/images/rupee.jpg";
	        Image image1	=	Image.getInstance(path1);
	        image1.scaleToFit(13f, 13f);
	        Chunk ch =	 new Chunk(image1,3,-3);
	        double paidAmt=0.00; 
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
		//	tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			
			 if(bean!=null){
				  if(bean.getPatientDetailsTbl()!=null){
						if(bean.getPatientDetailsTbl().getFirstName()!=null && !bean.getPatientDetailsTbl().getFirstName().equals("")){
							patientName		=		bean.getPatientDetailsTbl().getFirstName();
						}
						if(bean.getPatientDetailsTbl().getLastName()!=null && !bean.getPatientDetailsTbl().getLastName().equals("")){
							patientName		=		patientName+" "+bean.getPatientDetailsTbl().getLastName();
						}
						if(bean.getPatientDetailsTbl().getMasterTitleTbl()!=null){
							title			=	bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(bean.getPatientDetailsTbl().getMasterGenderTbl()!=null ){
							gender			=		bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						if(bean.getPatientDetailsTbl().getDob()!=null){
							age					=	util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()));
						}
						if(bean.getPatientDetailsTbl().getCorrStreet()!=null && !bean.getPatientDetailsTbl().getCorrStreet().equals("")){
							location		=		bean.getPatientDetailsTbl().getCorrStreet();
						}
						
					}
					if(bean.getGeneratedDate()!=null){
						SimpleDateFormat sdf1 =	new SimpleDateFormat("HH:mm:ss");
						date				  =		sdf.format(bean.getGeneratedDate());
						time				  =		sdf1.format(bean.getGeneratedDate());
					}
					if(bean.getEpisodeDetailsTbl()!=null){
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
							department	=	bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
						}
						if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							consultingDr = util.getDoctorFullName(bean.getEpisodeDetailsTbl().getEmpDetailsTbl());
						}
						if(bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
							referrelSource		= bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
						}
						if(bean.getEpisodeDetailsTbl().getRefDoctor() != null) {
							refSourceName		=		bean.getEpisodeDetailsTbl().getRefDoctor();
						}
					 }
					
				}
			 	discVal 					= 	util.getDiscountAmountByReceiptNo(patientId,episodeId,receiptId);
			 	
				if(discVal!=null && !discVal.equals("")){
					
				}else{
					discVal = "0.0";
				}
				
				
				paidAmt	=	getReceiptAmountByReceiptId(receiptId);
				
				authAmt = getsecondAuthorizeAmountByReceiptId(receiptId);
				if(authAmt!=null && !authAmt.equals("") && authAmt>0){
					outstandingamount=authAmt;
				}
				
				
				String header="";
				if(receiptId.startsWith("OPCS")){
					header="OUT PATIENT- CASH BILL CUM RECEIPT";
				}else{
					header="OUT PATIENT- CREDIT BILL";
				}
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
		        document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				float[] widths={0.28f,0.35f,0.25f,0.35f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				a1.disableBorderSide(Rectangle.BOX);
				a2.disableBorderSide(Rectangle.BOX);
				a3.disableBorderSide(Rectangle.BOX);
				a4.disableBorderSide(Rectangle.BOX);
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				
				PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Sex :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				b1.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				b3.disableBorderSide(Rectangle.BOX);
				b4.disableBorderSide(Rectangle.BOX);
				table.addCell(b1);
				table.addCell(b2);
				table.addCell(b3);
				table.addCell(b4);
				
				
				
				PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f2 =	new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell f3 =	new PdfPCell(new Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f4 =	new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				table.addCell(f1);
				table.addCell(f2);
				table.addCell(f3);
				table.addCell(f4);
				
				PdfPCell c11 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c12 =	new PdfPCell(new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				c11.disableBorderSide(Rectangle.BOX);
				c12.disableBorderSide(Rectangle.BOX);
				c13.disableBorderSide(Rectangle.BOX);
				c14.disableBorderSide(Rectangle.BOX);
				table.addCell(c11);
				table.addCell(c12);
				table.addCell(c13);
				table.addCell(c14);
				if(referrelSource!=null&&!referrelSource.equals("")){
					PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
					PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
					p29.disableBorderSide(Rectangle.BOX);
					p30.disableBorderSide(Rectangle.BOX);
					table.addCell(p29);
					table.addCell(p30);
					PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
					PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
					p31.disableBorderSide(Rectangle.BOX);
					p32.disableBorderSide(Rectangle.BOX);
					table.addCell(p31);
					table.addCell(p32);
				}
				
				document.add(table);
			document.add(new Paragraph("\n"));
			
			
			totamt			=	getTotalAuthorizeAmountByReceiptIdForPrint(receiptId);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  = new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag1 = new Paragraph();
			parag1.add(ch);
			parag1.add(new Phrase(""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  m3  = new PdfPCell(parag1);
			
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 = new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				Paragraph parag2 = new Paragraph();
				parag2.add(ch);
				parag2.add(new Phrase(""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
				PdfPCell  n3  = new PdfPCell(parag2);
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			
			
			PdfPCell  o1 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 = new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag3 = new Paragraph();
			parag3.add(ch);
			parag3.add(new Phrase(""+df.format(totamt-(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  o3  = new PdfPCell(parag3);
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  = new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag4 = new Paragraph();
			parag4.add(ch);
			parag4.add(new Phrase(""+df.format(paidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  p3  = new PdfPCell(parag4);
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(outstandingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			String 	netAmtVal	=	String.valueOf(paidAmt);
			
			Double d			=	Double.parseDouble(netAmtVal);
			
			Long  roundAmt		=	Math.round(d);
			
			String st			=	String.valueOf(roundAmt);
			
			int roundAmt1		=	Integer.parseInt(st);
			
			String	convert		=	"";
			if(roundAmt1>=0){
				convert		=	convertNumToWord(roundAmt1);
			}
			
			convert				=	"Amount of Rs "+netAmtVal+"/- (Rupees "+convert+" only)";
			
			
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			PdfPTable table23 = new PdfPTable(widthsDR1);
			table23.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table23.setWidthPercentage(100);
			
			
			Paragraph q113 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q113);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl mbean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(mbean.getMasterPaymentModeTbl()!=null){
					mode	=	mbean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(mbean.getAmount()>0){
					amt	=	mbean.getAmount();
				}
				if(mbean.getCardHolderName()!=null && !mbean.getCardHolderName().equals("")){
					holderName	=	mbean.getCardHolderName();
				}
				if(mbean.getCardNo()!=null && !mbean.getCardNo().equals("")){
					cardNo		=	mbean.getCardNo();
				}
				if(mbean.getBatchNo()!=null && !mbean.getBatchNo().equals("")){
					batchNo		=	mbean.getBatchNo();
				}
				if(mbean.getApprovalNo()!=null && !mbean.getApprovalNo().equals("")){
					appNo		=	mbean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			
			
			Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
 	        
			if(episodeId!=null && episodeId.startsWith("OP")){
			
			}
			else if(episodeId!=null && episodeId.startsWith("ER"))
			{
				
			}
		    document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			e4.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(e4);
			
				
 	        document.close();
			PdfReader reader	=	new PdfReader(str);
            int numberOfPages	=	reader.getNumberOfPages();
            String	path 		=	 request.getRealPath("/");
			String	str1 		=	 path+"/Prints/PaymentWaterMark"+receiptId+".pdf";
            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
            int i = 0;
            
            String	str2			=	path+"/images/duplicate_watermark.jpg";
            Image waterMarkImage	=	Image.getInstance(str2);
            waterMarkImage.setAbsolutePosition(100f,250f);
            waterMarkImage.scalePercent(30f);
            PdfContentByte add_watermark;            
            while (i < numberOfPages) {
              i++;
              add_watermark = stamp.getUnderContent(i);
              add_watermark.addImage(waterMarkImage);
            }
            stamp.close();
            
            PdfWriter.getInstance(document,new FileOutputStream(str));
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return receiptId;
	}
	public String opdBillReprint(String patientId,String billno,String episodeId,String receiptId,Integer printCount,HttpServletRequest request,String invoiceNo){
		
		
		
		ArrayList<PaymentServiceDetailsTbl>	serList	=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df     	= 	new DecimalFormat("##,###,##,##0.00");
		try{
			String	patientName	       =	"";
			String	age			       =	"";
			String	gender		       =	"";
			String	consultingDr       =	"";
			String	location	       =	"";
			String	title		       =	"";
			String	date		       =	"";
			String	time		       =	"";
			String	discVal		       =	"";
			String	department	       =	"";
			Double	totamt		       =	0.00;
			Double	authAmt		       =	0.00;
			String  referrelSource     =   "";
			String  refSourceName	   =   "";
			Double outstandingamount=0.0;
		
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			serList		=	(ArrayList<PaymentServiceDetailsTbl>)session.createQuery("from PaymentServiceDetailsTbl pay where pay.patientPaymentHeaderTbl.billNo='"+billno+"' order by pay.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId").list();
			session.getTransaction().commit();
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 		=	request.getRealPath("/");
			str 			=	str+"/Prints/Payment"+receiptId+".pdf";
			
			String path1 		=	request.getRealPath("/");
			path1			=	path1+"/images/rupee.jpg";
	        Image image1	=	Image.getInstance(path1);
	        image1.scaleToFit(13f, 13f);
	        Chunk ch =	 new Chunk(image1,3,-3);
	        double paidAmt=0.00; 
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
			
		    if(serList!=null && serList.size()>0){
				PaymentServiceDetailsTbl	bean	=	serList.get(0);
			 if(bean!=null){
				paidAmt=bean.getPatientPaymentHeaderTbl().getAmountReceived();	
				  if(bean.getPatientDetailsTbl()!=null){
						if(bean.getPatientDetailsTbl().getFirstName()!=null && !bean.getPatientDetailsTbl().getFirstName().equals("")){
							patientName		=		bean.getPatientDetailsTbl().getFirstName();
						}
						if(bean.getPatientDetailsTbl().getLastName()!=null && !bean.getPatientDetailsTbl().getLastName().equals("")){
							patientName		=		patientName+" "+bean.getPatientDetailsTbl().getLastName();
						}
						if(bean.getPatientDetailsTbl().getMasterTitleTbl()!=null){
							title			=	bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}
						if(bean.getPatientDetailsTbl().getMasterGenderTbl()!=null ){
							gender			=		bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}
						if(bean.getPatientDetailsTbl().getDob()!=null){
							age					=	util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()));
						}
						if(bean.getPatientDetailsTbl().getCorrStreet()!=null && !bean.getPatientDetailsTbl().getCorrStreet().equals("")){
							location		=		bean.getPatientDetailsTbl().getCorrStreet();
						}
						
					}
					if(bean.getGeneratedDate()!=null){
						SimpleDateFormat sdf1 =	new SimpleDateFormat("HH:mm:ss");
						date				  =		sdf.format(bean.getGeneratedDate());
						time				  =		sdf1.format(bean.getGeneratedDate());
					}
					if(bean.getEpisodeDetailsTbl()!=null){
						if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
							department	=	bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
						}
						if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							consultingDr = util.getDoctorFullName(bean.getEpisodeDetailsTbl().getEmpDetailsTbl());
						}
						if(bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
							referrelSource		= bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
						}
						if(bean.getEpisodeDetailsTbl().getRefDoctor() != null) {
							refSourceName		=		bean.getEpisodeDetailsTbl().getRefDoctor();
						}
					 }
					
				}
			 	discVal 					= 	util.getDiscountAmountByReceiptNo(patientId,episodeId,receiptId);
			 	
				if(discVal!=null && !discVal.equals("")){
					
				}else{
					discVal = "0.0";
				}
				
				authAmt = getAuthorizeAmountByReceiptId(receiptId);
				if(authAmt!=null && !authAmt.equals("") && authAmt>0){
					outstandingamount=authAmt;
				}
				
				
				String header="";
				
				if(receiptId.startsWith("OPCS")){
					header="OUT PATIENT- CASH BILL CUM RECEIPT";
				}else{
					header="OUT PATIENT- CREDIT BILL";
				}
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
		        document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				float[] widths={0.28f,0.35f,0.25f,0.35f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				a1.disableBorderSide(Rectangle.BOX);
				a2.disableBorderSide(Rectangle.BOX);
				a3.disableBorderSide(Rectangle.BOX);
				a4.disableBorderSide(Rectangle.BOX);
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				
				PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Sex :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				b1.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				b3.disableBorderSide(Rectangle.BOX);
				b4.disableBorderSide(Rectangle.BOX);
				table.addCell(b1);
				table.addCell(b2);
				table.addCell(b3);
				table.addCell(b4);
				
				
				
				PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f2 =	new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell f3 =	new PdfPCell(new Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell f4 =	new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				f1.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f4.disableBorderSide(Rectangle.BOX);
				table.addCell(f1);
				table.addCell(f2);
				table.addCell(f3);
				table.addCell(f4);
				
				PdfPCell c11 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c12 =	new PdfPCell(new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				c11.disableBorderSide(Rectangle.BOX);
				c12.disableBorderSide(Rectangle.BOX);
				c13.disableBorderSide(Rectangle.BOX);
				c14.disableBorderSide(Rectangle.BOX);
				table.addCell(c11);
				table.addCell(c12);
				table.addCell(c13);
				table.addCell(c14);
				if(referrelSource!=null&&!referrelSource.equals("")){
					PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					p29.disableBorderSide(Rectangle.BOX);
					p30.disableBorderSide(Rectangle.BOX);
					table.addCell(p29);
					table.addCell(p30);
					PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					p31.disableBorderSide(Rectangle.BOX);
					p32.disableBorderSide(Rectangle.BOX);
					table.addCell(p31);
					table.addCell(p32);
				}
				document.add(table);
			}
			document.add(new Paragraph("\n"));
			
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  = new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  = new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  = new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);
			if(!episodeId.startsWith("HC")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				String materialTemp		=	"";
				int sno=1;
				for(PaymentServiceDetailsTbl pay:serList){
					if(materialTemp	!=	pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString()){
						materialTemp   =	pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						PdfPCell  l11  = new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  l12  = new PdfPCell(new Paragraph(""+pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  l13  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						l13.disableBorderSide(Rectangle.BOX);
						l12.disableBorderSide(Rectangle.BOX);
						l11.disableBorderSide(Rectangle.BOX);
						table11.addCell(l11);
						table11.addCell(l12);
						table11.addCell(l13);
						sno++;
					}
					double serviceprice=pay.getEpisodeServiceRenderedTbl().getServicePrice();
					Integer quantity=pay.getEpisodeServiceRenderedTbl().getQuantity();
					double netprice=serviceprice*quantity;
					totamt		=	totamt	+	netprice;
					String serviceName	=	"";
					if(pay.getEpisodeServiceRenderedTbl().getServiceAlias()!=null && !pay.getEpisodeServiceRenderedTbl().getServiceAlias().equals("")){
						serviceName	=	pay.getEpisodeServiceRenderedTbl().getServiceAlias();
					}else{
						serviceName	=	pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
					}
					PdfPCell  l1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  = new PdfPCell(new Paragraph(""+serviceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					Paragraph parag1 = new Paragraph();
					parag1.add(ch);
					parag1.add(new Phrase(""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
					PdfPCell  l3  = new PdfPCell(parag1);
					
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table11.addCell(l1);
					table11.addCell(l2);
					table11.addCell(l3);
				}
				document.add(table11);
			}else{
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				if(serList!=null && serList.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
					double servicePrice=0.00;
					Integer quantity=0;
					double netprice=0.00;
					for(PaymentServiceDetailsTbl pay:serList){
						
						if(pay.getEpisodeServiceRenderedTbl()!=null && pay.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null){
							
							if(pay.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialServiceSpId().equals(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
								
								healthPackageName	=	pay.getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
							}else{
								
								
								if(healthPackageItemNames.equalsIgnoreCase("")){
									healthPackageItemNames=pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}else{
									healthPackageItemNames=healthPackageItemNames+","+pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}
								
							}
						}else if(pay.getEpisodeServiceRenderedTbl()!=null && pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && !pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().equals("")){
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
							}
						}
						servicePrice	=	pay.getEpisodeServiceRenderedTbl().getServicePrice();
						quantity		=	pay.getEpisodeServiceRenderedTbl().getQuantity();
						netprice		=	servicePrice*quantity;
						totamt			=	totamt	+	netprice;
					}
					
					
					
					PdfPCell  l1  = new PdfPCell(new Paragraph(""+1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l2  = new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					Paragraph parag1 = new Paragraph();
					parag1.add(ch);
					parag1.add(new Phrase(""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
					PdfPCell  l3  = new PdfPCell(parag1);
					l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l3.disableBorderSide(Rectangle.BOX);
					l2.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					table11.addCell(l1);
					table11.addCell(l2);
					table11.addCell(l3);
					
					PdfPCell  l11  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  = new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table11.addCell(l11);
					table11.addCell(l22);
					table11.addCell(l33);
				}
				document.add(table11);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  = new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag1 = new Paragraph();
			parag1.add(ch);
			parag1.add(new Phrase(""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  m3  = new PdfPCell(parag1);
			
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 = new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				Paragraph parag2 = new Paragraph();
				parag2.add(ch);
				parag2.add(new Phrase(""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
				PdfPCell  n3  = new PdfPCell(parag2);
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			
			
			PdfPCell  o1 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 = new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag3 = new Paragraph();
			parag3.add(ch);
			parag3.add(new Phrase(""+df.format(totamt-(Double.parseDouble(discVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  o3  = new PdfPCell(parag3);
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  = new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			Paragraph parag4 = new Paragraph();
			parag4.add(ch);
			parag4.add(new Phrase(""+df.format(paidAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK))); 
			PdfPCell  p3  = new PdfPCell(parag4);
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(outstandingamount),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			Double paidAmount	=	getReceiptAmountByReceiptId(receiptId);
			String 	netAmtVal	=	paidAmount.toString();
			
			Double d			=	Double.parseDouble(netAmtVal);
			
			Long  roundAmt		=	Math.round(d);
			
			String st			=	String.valueOf(roundAmt);
			
			int roundAmt1		=	Integer.parseInt(st);
			
			String	convert		=	"";
			if(roundAmt1>=0){
				convert		=	convertNumToWord(roundAmt1);
			}
			
			convert				=	"Amount of Rs "+netAmtVal+"/- (Rupees "+convert+" only)";
			
			
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			PdfPTable table23 = new PdfPTable(widthsDR1);
			table23.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table23.setWidthPercentage(100);
			
			
			Paragraph q113 =new  Paragraph("Received with Thanks From "+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(q113);
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			
			
			Image image	    =	Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
 			image.setAlignment(Image.ALIGN_LEFT);
			image.scaleToFit(520, 720);
			image.setAbsolutePosition(10, 500); 
			image.setLeft(0f);
 	        
			if(episodeId!=null && episodeId.startsWith("OP")){
			
			}
			else if(episodeId!=null && episodeId.startsWith("ER"))
			{
				
			}
		    document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			e4.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(e4);
			
 	        document.close();
			PdfReader reader	=	new PdfReader(str);
            int numberOfPages	=	reader.getNumberOfPages();
            String	path 		=	 request.getRealPath("/");
			String	str1 		=	 path+"/Prints/PaymentWaterMark"+receiptId+".pdf";
            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
            int i = 0;
            
            String	str2			=	path+"/images/duplicate_watermark.jpg";
            Image waterMarkImage	=	Image.getInstance(str2);
            waterMarkImage.setAbsolutePosition(100f,250f);
            waterMarkImage.scalePercent(30f);
            PdfContentByte add_watermark;            
            while (i < numberOfPages) {
              i++;
              add_watermark = stamp.getUnderContent(i);
              add_watermark.addImage(waterMarkImage);
            }
            stamp.close();
            
            PdfWriter.getInstance(document,new FileOutputStream(str));

		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return receiptId;
	}
	public String rtdBillReprint(String patientId,String episodeId,String receiptId,Integer printCount,HttpServletRequest request) {
		
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		DecimalFormat df     	= 	new DecimalFormat("#0.00");	
		PaymentDetailsTbl		bean	=	null;
		try{
			String	patientName	       =	"";
			String	date		       =	"";
			String	time		       =	"";
			Double	payingAmt	       =	0.00;
			String	userName	       =	"";
			String  maritalStatus      =  "";
			String 	mobile		       =	"";
			String  fatherName         =   "";
			String  spouseName     	   =	"";
			String  referrelSource     =   "";
			String  refSourceName =   "";
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			Session session 	       =	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				bean		=	(PaymentDetailsTbl)session.createQuery("from PaymentDetailsTbl pay where pay.receiptId='"+receiptId+"'").uniqueResult();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally{
				if(session.isOpen()){session.close();}
			}
			if(bean!=null){
				if(bean.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(bean.getPatientDetailsTbl());
				}
				if(bean.getTotalAmount()!=null){
					payingAmt	=	bean.getTotalAmount();
				}
				if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){
					userName	=	bean.getGeneratedBy();
				}
				if(bean.getGeneratedDate()!=null){
					SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
					date				=		sdf.format(bean.getGeneratedDate());
					time				=		sdf1.format(bean.getGeneratedDate());
				}
				if(bean.getPatientDetailsTbl().getMaritalStatus()!=null)
				{
					maritalStatus=bean.getPatientDetailsTbl().getMaritalStatus();
				}
				if(bean.getPatientDetailsTbl().getFatherName()!=null)
				{
					fatherName=bean.getPatientDetailsTbl().getFatherName();
				}
				if(bean.getPatientDetailsTbl().getSpouseName()!=null)
				{
					spouseName=bean.getPatientDetailsTbl().getSpouseName();
				}
				if(bean.getPatientDetailsTbl().getMobile()!=null)
				{
					mobile=bean.getPatientDetailsTbl().getMobile();
				}
				if(bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
					referrelSource		= bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
				}
				if(bean.getEpisodeDetailsTbl().getRefDoctor() != null) {
					refSourceName		=		bean.getEpisodeDetailsTbl().getRefDoctor();
				}
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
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
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
			document.add(new Paragraph("\n"));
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
			
			Paragraph pForm			=	new Paragraph("AMOUNT DEPOSIT-RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell  a1 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  a2 = new PdfPCell(new Paragraph(patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  a3 = new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  a4 = new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph("Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph(""+date+" & "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			String	mode =	"";
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt = new ArrayList();
			paymentModeAmt	=	getPaymentModeObject(receiptId);
			if(paymentModeAmt!=null && paymentModeAmt.size()>0){
				for (MultiModePaymentDetailsTbl multiModePaymentDetailsTbl : paymentModeAmt) {
					if(multiModePaymentDetailsTbl.getMasterPaymentModeTbl()!=null){
						if(mode.equals("")){
							mode =	multiModePaymentDetailsTbl.getMasterPaymentModeTbl().getPaymentModeDesc();
						}else{
							mode		=	mode +","+multiModePaymentDetailsTbl.getMasterPaymentModeTbl().getPaymentModeDesc();
						}
						
					}
				}
			}
			PdfPCell  c1 = new PdfPCell(new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  c2 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 = new PdfPCell(new Paragraph("Payment Mode :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  c4 = new PdfPCell(new Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			//new code
			PdfPCell p25;
			PdfPCell p26;
			if(maritalStatus!=null && (maritalStatus.equalsIgnoreCase("Single") ||maritalStatus.equalsIgnoreCase("Divorced")) ){
				p25 =	new PdfPCell(new  Paragraph("Father Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				p26 =	new PdfPCell(new Paragraph(""+fatherName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
			} else {
				p25 =	new PdfPCell(new  Paragraph("Spouse Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				p26 =	new PdfPCell(new Paragraph(""+spouseName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
			}
			table.addCell(p25);
			table.addCell(p26);
			PdfPCell p27=new PdfPCell(new Paragraph("Patient Phone :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
			PdfPCell p28=new PdfPCell(new  Paragraph(""+mobile,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
			table.addCell(p27);
			table.addCell(p28);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			//end new code
			document.add(table);
			
			document.add(new Paragraph("\n"));
			PdfPTable table1 = new PdfPTable(widths);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			Paragraph d1 =	new Paragraph("Amount :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d2 =	new Paragraph(""+df.format(payingAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d3 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d4 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			d2.setAlignment(Paragraph.ALIGN_LEFT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			document.add(table1);
			
			Long  roundAmt		=			Math.round(payingAmt);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String	convert		=			convertNumToWord(roundAmt1);
			convert				=	"(Rupees "+convert+" only)";
			Paragraph pForm1	=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm1);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			convert				=		"Received with thanks from "+patientName+" a sum of rupees Rs. "+payingAmt+"/-  "+convert;
			Paragraph pForm2	=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("\n"));
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			if(paymentModeAmt!=null && paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			String	mode1		=	"";
			Double	amt			=	0.00;
			String holderName	=	"";
			String cardNo		=	"";
			String batchNo		=	"";
			String appNo		=	"";
			for(MultiModePaymentDetailsTbl multiModePayment : paymentModeAmt){
				mode1		=	"";
				amt			=	0.00;
				holderName	=	"";
				cardNo		=	"";
				batchNo		=	"";
				appNo		=	"";
				if(multiModePayment.getMasterPaymentModeTbl()!=null){
					mode1	=	multiModePayment.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(multiModePayment.getAmount()>0){
					amt	=	multiModePayment.getAmount();
				}
				if(multiModePayment.getCardHolderName()!=null && !multiModePayment.getCardHolderName().equals("")){
					holderName	=	multiModePayment.getCardHolderName();
				}
				if(multiModePayment.getCardNo()!=null && !multiModePayment.getCardNo().equals("")){
					cardNo		=	multiModePayment.getCardNo();
				}
				
				if(multiModePayment.getBatchNo()!=null && !multiModePayment.getBatchNo().equals("")){
					batchNo		=	multiModePayment.getBatchNo();
				}
				if(multiModePayment.getApprovalNo()!=null && !multiModePayment.getApprovalNo().equals("")){
					appNo		=	multiModePayment.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.50f,0.70f,0.50f};
			PdfPTable table2 = new PdfPTable(widths1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			//Paragraph e1 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e1 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =	new  Paragraph(""+userName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			e3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			document.add(table2);
			document.add(new Paragraph("\n"));
			
		    document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
			e4.setAlignment(Paragraph.ALIGN_RIGHT);
			document.add(e4);
				
			document.close();
			
			//water mark pdf generation
			
			PdfReader reader	=	new PdfReader(str);
            int numberOfPages	=	reader.getNumberOfPages();
            String	path 		=	 request.getRealPath("/");
			String	str1 				=	 path+"/Prints/PaymentWaterMark"+receiptId+".pdf";
            PdfStamper stamp = new PdfStamper(reader, new FileOutputStream(str1));
            int i = 0;
            
            String	str2			=	path+"/images/duplicate_watermark.jpg";
            Image waterMarkImage	=	Image.getInstance(str2);
            waterMarkImage.setAbsolutePosition(100f,250f);
            waterMarkImage.scalePercent(30f);
            PdfContentByte add_watermark;            
            while (i < numberOfPages) {
              i++;
              add_watermark = stamp.getUnderContent(i);
              add_watermark.addImage(waterMarkImage);
            }
            stamp.close();
            
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return receiptId;
	}
	
	public String getDiscountAmtByInvoiceNo(String invNo){
		
		String discountAmt	=	"0.00";
		Session session  				=	HibernateUtil.getSessionFactory().openSession();			
		try{
			session.beginTransaction();
			Double disAmt	=	(Double)session.createQuery("select sum(d.discountAmount) from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId in( select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.invoiceSpNo='"+invNo+"')").uniqueResult();
			if(disAmt!=null){
				discountAmt	=	disAmt.toString();
			}else{
				discountAmt	=	"0.00";
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		
		return discountAmt;
	}
	
	public ArrayList getServicesList(String patid,String epiid){
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"'"+
												"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=0  "+
												"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
	}
	// ramakrishna
	public Double getTotalDiscountAmountByEpisodeServices(String patid,String epiid){
		
		Double totalServicesDiscAmount=0.0;
		Double discAmount=0.0;
		ArrayList servicesList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			servicesList	=	(ArrayList)session.createQuery("  from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' and e.deleteFlag=1 and e.paymentFlag=0 and e.discountHeaderTbl.discountId is not null ").list();
			
			if(servicesList!=null && servicesList.size()>0){
				Iterator it 					 = 	servicesList.iterator();
				while (it.hasNext()) {	
					EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it.next();
					discAmount = (Double)session.createQuery( " select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"' ").uniqueResult();
					
					if(discAmount!=null && !discAmount.equals("null") && discAmount>0 ){
						totalServicesDiscAmount = totalServicesDiscAmount+discAmount;
					}
					else{
						
					}
				
				}
			}
			session.getTransaction().commit();
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return totalServicesDiscAmount;
	}
	// ramakrishna
	public Double getTotalPayAmountByEpisodeServices(String patid,String epiid){
		
		Double totalServicesPayAmount=0.0;
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			totalServicesPayAmount	=	(Double)session.createQuery("select sum(e.servicePrice) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' and  e.paymentFlag=0 and e.deleteFlag=1 ").uniqueResult();;
			
			session.getTransaction().commit();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return totalServicesPayAmount;
	}
	public Double getTotalOrderedAmount(String patid,String epiid){
		
		Double totalServicesPayAmount=0.0;
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			totalServicesPayAmount	=	(Double)session.createQuery("select sum(e.quantity*e.servicePrice) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' and  e.captureFrom NOT LIKE 'RTD%' ").uniqueResult();;
			
			session.getTransaction().commit();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return totalServicesPayAmount;
	}
	public String printOutPatientOutStandingReceipt(PaymentDetailsTbl pbean,String id,ArrayList list,Double payingAmount,Double dueAmount,Double authAmount,Double authDisAmt,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		Double	totamt		=	0.00;
		String 	phone		=	"";
		String 	email		=	"";
		String 	hsno		=	"";
		String	location	=	"";
		String	city		=	"";
		String	title		=	"";
		String	docTitle	=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String symbol	=	"\u20B9";
		String outstandingamount = authAmount.toString();
		try{
			HttpSession session 	=	request.getSession(false);
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	pat.getMasterTitleTbl().getTitleDesc();
			}
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			if(pat.getMobile()!=null && !pat.getMobile().equals("")){
				phone			=		pat.getMobile();
			}
			if(pat.getEmail()!=null && !pat.getEmail().equals("")){
				email			=		pat.getEmail();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			if(pat.getCorrHsno()!=null && !pat.getCorrHsno().equals("")){
				hsno			=		pat.getCorrHsno();
			}
			if(pat.getCorrStreet()!=null && !pat.getCorrStreet().equals("")){
				location		=		pat.getCorrStreet();
			}
			if(pat.getCorrCity()!=null && !pat.getCorrCity().equals("")){
				city			=		pat.getCorrCity();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			discVal 					= 	util.getDiscountAmountByAuthNo(patientId,episodeId,id);
			if(discVal!=null && !discVal.equals("")){
				
			}else{
				discVal = "0.0";
			}
			
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(list!=null){
				Iterator it=list.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
					PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
					if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						department	=	payBean.getDepartment();
					}
				}	
			}
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/AuthorizePayment"+id+".pdf";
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
			String header="";
			String payerName="";
			header="OUT PATIENT- CASH  RECEIPT";
			if(pbean.getPaymentType().equalsIgnoreCase("OPCS")){
				payerName="SELF";
			}else{
				payerName=pbean.getPayerName();
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Sex :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c1 =	new PdfPCell(new Paragraph("Patient Address :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+hsno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			if(city!=null && !city.equals("")){
				PdfPCell c21 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c22 =	new PdfPCell(new  Paragraph(""+city,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell c23 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c24 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(c21);
				table.addCell(c22);
				table.addCell(c23);
				table.addCell(c24);
			}
			PdfPCell d1 =	new PdfPCell(new Paragraph("Patient Phone :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d4 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			PdfPCell e1 =	new PdfPCell(new  Paragraph("Mail Id :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new  Paragraph(""+email,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell e3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e4 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+docTitle+" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);

			if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				int sno=1;
				if(list!=null){
					Iterator it=list.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						if(netprice>0){
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table11.addCell(l1);
							table11.addCell(l2);
							table11.addCell(l3);
						}
					}
				}
				document.add(table11);
			}else{
				PdfPTable table12 = new PdfPTable(widthsDR);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				
				if(list!=null && list.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
						
					Iterator it=list.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()) {
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
							
							
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();							
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
								
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table12.addCell(l1);
							table12.addCell(l2);
							table12.addCell(l3);
						} 						
						else if(payBean.getSerprice() == 0){							
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
															
						}
						else{							
							healthPackageName=payBean.getSerName();
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
																		
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table12.addCell(l1);
							table12.addCell(l2);
							table12.addCell(l3);
						}						
					}
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				document.add(table12);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt	-Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(0.00),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(Double.parseDouble(outstandingamount)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			Paragraph pForm2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			String st3="";
			Paragraph para3 =new  Paragraph(""+st3,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
	}
	
// added method for selectFromDbForEpisodeRender1 by : uday on 02-1-2015
public ArrayList selectFromDbForEpisodeRender1(String patid, String epiid) {
		
		ArrayList serviceRenderedList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"' "+
												"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and authorizeFlag=1  "+
												"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"')";
			serviceRenderedList				=	(ArrayList)session.createQuery(sql).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return serviceRenderedList;
}
	
// added method for printOutPatientOutStandingReceipt1  by : uday on 02-1-2015	
	
public String printOutPatientOutStandingReceipt1(PaymentDetailsTbl pbean,String id,ArrayList list,Double authDisAmt,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId		=	"";
		String	patientName		=	"";
		String	age				=	"";
		String	gender			=	"";
		String	consultingDr	=	"";
		Double	discVal			=	0.00;
		Double	totamt			=	0.00;
		String 	phone			=	"";
		String 	email			=	"";
		String 	hsno			=	"";
		String	location		=	"";
		String	city			=	"";
		String	title			=	"";
		String	docTitle		=	"";
		String	date			=	"";
		String	time			=	"";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		String department		=	"";
		String symbol			=	"\u20B9";
		
		try{
			HttpSession session 	=	request.getSession(false);
			PatientDetailsTbl	pat		=	null; //new PatientDetailsTbl();
			EpisodeDetailsTbl	epi		=	null; //new EpisodeDetailsTbl();
			pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			epi							=	(EpisodeDetailsTbl)getPatientDetails("EpisodeDetailsTbl", "episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pat.getMasterTitleTbl()!=null){
				title			=	pat.getMasterTitleTbl().getTitleDesc();
			}
			if(epi.getEmpDetailsTbl()!=null && epi.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				docTitle			=	epi.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			
			if(pat.getMobile()!=null && !pat.getMobile().equals("")){
				phone			=		pat.getMobile();
			}
			if(pat.getEmail()!=null && !pat.getEmail().equals("")){
				email			=		pat.getEmail();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			if(pat.getCorrHsno()!=null && !pat.getCorrHsno().equals("")){
				hsno			=		pat.getCorrHsno();
			}
			if(pat.getCorrStreet()!=null && !pat.getCorrStreet().equals("")){
				location		=		pat.getCorrStreet();
			}
			if(pat.getCorrCity()!=null && !pat.getCorrCity().equals("")){
				city			=		pat.getCorrCity();
			}
			if(epi!=null && epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi!=null && epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			if(authDisAmt!=null){
				discVal = authDisAmt;
			}
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(list!=null){
				Iterator it=list.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						department	=	payBean.getDepartment();
				  }//while
				}//while	
			}//if
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/AuthorizePayment"+id+".pdf";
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
			String header="";
			String payerName="";
			header="OUT PATIENT- CASH BILL CUM RECEIPT";
			if(pbean.getPaymentType().equalsIgnoreCase("OPCS")){
				payerName="SELF";
			}else{
				payerName=pbean.getPayerName();
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			PdfPCell c1 =	new PdfPCell(new Paragraph("Patient Address :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+hsno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c3 =	new PdfPCell(new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c4 =	new PdfPCell(new Paragraph(payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			PdfPCell c11 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Date &Time:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			if(city!=null && !city.equals("")){
				PdfPCell c21 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c22 =	new PdfPCell(new  Paragraph(""+city,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell c23 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell c24 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(c21);
				table.addCell(c22);
				table.addCell(c23);
				table.addCell(c24);
			}
			PdfPCell d1 =	new PdfPCell(new Paragraph("Patient Phone :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d2 =	new PdfPCell(new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell d3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell d4 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			PdfPCell e1 =	new PdfPCell(new  Paragraph("Mail Id :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e2 =	new PdfPCell(new  Paragraph(""+email,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell e3 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell e4 =	new PdfPCell(new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			PdfPCell f1 =	new PdfPCell(new Paragraph("Department :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+docTitle+" "+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.BOLD,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);

			if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
				PdfPTable table11 = new PdfPTable(widthsDR);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				int sno=1;
				if(list!=null){
					Iterator it=list.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						  PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						    if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l12  =new PdfPCell(new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
							l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l13.disableBorderSide(Rectangle.BOX);
							l12.disableBorderSide(Rectangle.BOX);
							l11.disableBorderSide(Rectangle.BOX);
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
							sno++;
						   }
					
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
						totamt		=	totamt	+	netprice;
						if(netprice>0){
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table11.addCell(l1);
							table11.addCell(l2);
							table11.addCell(l3);
						}
					}
				}
				document.add(table11);
			}else{
				PdfPTable table12 = new PdfPTable(widthsDR);
				table12.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table12.setWidthPercentage(100);
				if(list!=null && list.size()>0){
					String healthPackageName="";
					String healthPackageItemNames="";
						
					Iterator it=list.iterator();
					double serviceprice=0.00;
					double quantity=0.00;
					double netprice=0.00;
					while(it.hasNext()) {
						
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
							
							
						if(payBean.getHealthCheckName().equalsIgnoreCase(payBean.getSerName())){
							healthPackageName=payBean.getSerName();							
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
							
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table12.addCell(l1);
							table12.addCell(l2);
							table12.addCell(l3);
						} 	
						
						else if(payBean.getSerprice() == 0){							
							if(healthPackageItemNames.equalsIgnoreCase("")){
								healthPackageItemNames=payBean.getSerName();
							}else{
								healthPackageItemNames=healthPackageItemNames+","+payBean.getSerName();
							}
															
						}
						else{				
							healthPackageName=payBean.getSerName();
							serviceprice	=	payBean.getSerprice();
							quantity=payBean.getQuantity();
							netprice=serviceprice*quantity;
							totamt		=	totamt	+	netprice;
								
							PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l2  =new PdfPCell(new Paragraph(""+healthPackageName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
							l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
							l3.disableBorderSide(Rectangle.BOX);
							l2.disableBorderSide(Rectangle.BOX);
							l1.disableBorderSide(Rectangle.BOX);
							table12.addCell(l1);
							table12.addCell(l2);
							table12.addCell(l3);
						}						
					}
					PdfPCell  l11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l22  =new PdfPCell(new Paragraph(""+healthPackageItemNames,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  l33  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					l33.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l33.disableBorderSide(Rectangle.BOX);
					l22.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table12.addCell(l11);
					table12.addCell(l22);
					table12.addCell(l33);
				}
				document.add(table12);
			}
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			m3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			if(discVal>0){
				table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(discVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
				n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table21.addCell(n1);
				table21.addCell(n2);
				table21.addCell(n3);
			}
			
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt	-	discVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
		
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(0.00),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totamt-discVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			q3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			document.add(table21);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			
			Paragraph pForm2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.NORMAL,Color.BLACK));
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			String st3="";
			Paragraph para3 =new  Paragraph(""+st3,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
}

//added by :uday
public ArrayList selectFromDbForPrint1(PaymentDetailsTbl pbean) {
	
	ArrayList list 					=	new ArrayList();
	ArrayList epServiceList			=	new ArrayList();
	double sprice					=	0;		
	double count 					= 	0;
	String count1 					= 	"";
	double count5 					= 	0;
	double count7 					= 	0;
	double count8 					= 	0;
	Double disAmtByService			=	0.0;
	double count6 					= 	0;
	ArrayList discList				=	new ArrayList();
	PaymentDetailsTbl pbill         =   null;
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();	
		sprice						=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1").uniqueResult();
		ArrayList totDiscList		=	new ArrayList();
		totDiscList					=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(totDiscList!=null && totDiscList.size()>0){
			if(totDiscList.get(0)!=null){
				count=Double.parseDouble(totDiscList.get(0).toString());
			}
		}			
		ArrayList totAmtList		=	new ArrayList();
		totAmtList					=	(ArrayList)session.createQuery("select sum(e.totalAmount) from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(totAmtList!=null && totAmtList.size()>0){
			if(totAmtList.get(0)!=null){
				count5=Double.parseDouble(totAmtList.get(0).toString());
			}
		}
		ArrayList payContList		=	new ArrayList();				
		/*Payer contribution amount*/				
		payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(payContList!=null && payContList.size()>0){
			Iterator pcit			=	payContList.iterator();
			while(pcit.hasNext()){
				PatientPaymentApportionmentTbl pat=(PatientPaymentApportionmentTbl)pcit.next();
				if(pat.getTpa1Contribution()!=null){
					count6			=	count6+pat.getTpa1Contribution();
				}
				if(pat.getTpa2Contribution()!=null){
					count6			=	count6+pat.getTpa2Contribution();
				}
				if(pat.getTpa3Contribution()!=null){
					count6			=	count6+pat.getTpa3Contribution();
				}
			}
		}
		String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' "+
											"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=1 "+
											"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"')";
		epServiceList					=	(ArrayList)session.createQuery(sql).list();
		Iterator it 					= 	epServiceList.iterator();			
		discList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(discList!=null && discList.size()>0){
				count1					=	discList.get(0).toString();
		}			
		while(it.hasNext()) {				
			EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it.next();				
			if(!"ipd,dac".contains(eps.getEpisodeDetailsTbl().getEpisodeType())){
				if(discList !=null && discList.size()>0){
					disAmtByService		=	(Double)session.createQuery("select d.discountAmount,0 from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"'").uniqueResult();
				}else{
					disAmtByService			=	0.0;
				}
			}
			pbill 	= 	new PaymentDetailsTbl();
			pbill.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
			pbill.setPatientDetailsTbl(eps.getPatientDetailsTbl());
			pbill.setEpisodeType(eps.getEpisodeDetailsTbl().getEpisodeType());
			pbill.setGender(eps.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
			double minAmt=0;
			pbill.setTotalMinAmount(minAmt);
			pbill.setQuantity(eps.getQuantity());
			if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
				pbill.setConsultingDr(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
			}
			if(eps.getServiceAlias()!=null){
				pbill.setSerName(eps.getServiceAlias());
			}else{
				pbill.setSerName(eps.getMsMatServiceHeaderSpTbl().getMaterialDesc());
			}
			pbill.setMaterialServiceId(eps.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
			if(eps.getPatientDetailsTbl().getDob()!=null){
				String age					=	util.convertDatetoAge(sdf.format(eps.getPatientDetailsTbl().getDob()));
				pbill.setAge(age);
			}
			pbill.setServiceRender(eps.getServiceRenderedId());
			pbill.setSerprice(eps.getServicePrice()*eps.getQuantity());
			
			pbill.setAmount(sprice);//total amount
			
			pbill.setAuthorizeFlag(eps.getAuthorizeFlag());
					
			DiscountHeaderTbl disc		=	new DiscountHeaderTbl();
			if(count1!=null) {
				disc.setDiscountId(count1);
				pbill.setDiscountHeaderTbl(disc);
			} else {
				disc.setDiscountId("");
				pbill.setDiscountHeaderTbl(disc);
			}
			if (count != 0) {
				pbill.setTotalDiscount(count);
			} else {
				pbill.setTotalDiscount(0);
			}
			if (count5 != 0) {
				pbill.setAmtPaid(count5);
			} else {
				pbill.setAmtPaid(0);
			}
			if (count6 != 0) {
				pbill.setUtilisedAmount(count6);
			} else {
				pbill.setUtilisedAmount(0);
			}
			if (count8 != 0) {
				pbill.setDietminAmt(count8);
			} else {
				pbill.setDietminAmt(0);
			}
			if (count7 != 0) {
				pbill.setDietbillAmount(count7);
			} else {
				pbill.setDietbillAmount(0);
			}
			//sudhakar material id
			pbill.setMaterialId(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
			pbill.setMaterialDesc(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
			if(eps.getEpisodeDetailsTbl()!=null && eps.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
				pbill.setDepartment(eps.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
				
			}	
			if(disAmtByService!=null){
				pbill.setDisByService(disAmtByService);
			}else{
				pbill.setDisByService(0.00);
			}
			if(eps.getMatServiceHeaderSpTblForBOM()!=null){
				pbill.setHealthCheckName(eps.getMatServiceHeaderSpTblForBOM().getMaterialDesc());
			}
			pbill.setRenderId(eps.getServiceRenderedId());
			list.add(pbill);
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
 	return list;
}

//added method:
public EpisodeDetailsTbl selectEpisode(String patId,String epiId) {
	
	EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		epd								=	(EpisodeDetailsTbl)session.createQuery(" from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeId='"+epiId+"' and e.status='open'").uniqueResult();
		session.getTransaction().commit();
	} catch (Exception e) {
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return epd;
}

//added method for OP credit
public ArrayList selectFromDbForPrintForOpCredit(PaymentDetailsTbl pbean) {
	
	ArrayList list 					=	new ArrayList();
	ArrayList epServiceList			=	new ArrayList();
	double sprice					=	0;		
	double count 					= 	0;
	String count1 					= 	"";
	double count5 					= 	0;
	double count7 					= 	0;
	double count8 					= 	0;
	Double disAmtByService			=	0.0;
	double count6 					= 	0;
	ArrayList discList				=	new ArrayList();
	PaymentDetailsTbl pbill         =   null;
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();	
		sprice						=	(Double)session.createQuery("select sum(e.servicePrice*e.quantity) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1 and e.partialFlag=1").uniqueResult();
		ArrayList totDiscList		=	new ArrayList();
		totDiscList					=	(ArrayList)session.createQuery("select sum(e.totalDiscountAmount) from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(totDiscList!=null && totDiscList.size()>0){
			if(totDiscList.get(0)!=null){
				count=Double.parseDouble(totDiscList.get(0).toString());
			}
		}			
		ArrayList totAmtList		=	new ArrayList();
		totAmtList					=	(ArrayList)session.createQuery("select sum(e.totalAmount) from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(totAmtList!=null && totAmtList.size()>0){
			if(totAmtList.get(0)!=null){
				count5=Double.parseDouble(totAmtList.get(0).toString());
			}
		}
		ArrayList payContList		=	new ArrayList();				
		/*Payer contribution amount*/				
		payContList					=	(ArrayList)session.createQuery("from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(payContList!=null && payContList.size()>0){
			Iterator pcit			=	payContList.iterator();
			while(pcit.hasNext()){
				PatientPaymentApportionmentTbl pat=(PatientPaymentApportionmentTbl)pcit.next();
				if(pat.getTpa1Contribution()!=null){
					count6			=	count6+pat.getTpa1Contribution();
				}
				if(pat.getTpa2Contribution()!=null){
					count6			=	count6+pat.getTpa2Contribution();
				}
				if(pat.getTpa3Contribution()!=null){
					count6			=	count6+pat.getTpa3Contribution();
				}
			}
		}
		String sql 						=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'"+
											"and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=0 "+
											"and e.serviceRenderedId in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"' )";
		epServiceList					=	(ArrayList)session.createQuery(sql).list();
		Iterator it 					= 	epServiceList.iterator();			
		discList					=	(ArrayList)session.createQuery("select e.discountId from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+pbean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+pbean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
		if(discList!=null && discList.size()>0){
				count1					=	discList.get(0).toString();
		}			
		while(it.hasNext()) {				
			EpisodeServiceRenderedTbl eps=	(EpisodeServiceRenderedTbl)it.next();				
			if(!"ipd,dac".contains(eps.getEpisodeDetailsTbl().getEpisodeType())){
				if(discList !=null && discList.size()>0){
					disAmtByService		=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+eps.getServiceRenderedId()+"'").uniqueResult();
				}else{
					disAmtByService			=	0.0;
				}
			}
			pbill 	= 	new PaymentDetailsTbl();
			pbill.setEpisodeDetailsTbl(eps.getEpisodeDetailsTbl());
			pbill.setPatientDetailsTbl(eps.getPatientDetailsTbl());
			pbill.setEpisodeType(eps.getEpisodeDetailsTbl().getEpisodeType());
			pbill.setGender(eps.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
			double minAmt=0;
			pbill.setTotalMinAmount(minAmt);
			pbill.setQuantity(eps.getQuantity());
			if(eps.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
				pbill.setConsultingDr(eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
			}
			if(eps.getServiceAlias()!=null){
				pbill.setSerName(eps.getServiceAlias());
			}else{
				pbill.setSerName(eps.getMsMatServiceHeaderSpTbl().getMaterialDesc());
			}
			pbill.setMaterialServiceId(eps.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
			if(eps.getPatientDetailsTbl().getDob()!=null){
				String age					=	util.convertDatetoAge(sdf.format(eps.getPatientDetailsTbl().getDob()));
				pbill.setAge(age);
			}
			pbill.setServiceRender(eps.getServiceRenderedId());
			pbill.setSerprice(eps.getServicePrice()*eps.getQuantity());
			
			pbill.setAmount(sprice);//total amount
			
			pbill.setAuthorizeFlag(eps.getAuthorizeFlag());
					
			DiscountHeaderTbl disc		=	new DiscountHeaderTbl();
			if(count1!=null) {
				disc.setDiscountId(count1);
				pbill.setDiscountHeaderTbl(disc);
			} else {
				disc.setDiscountId("");
				pbill.setDiscountHeaderTbl(disc);
			}
			if (count != 0) {
				pbill.setTotalDiscount(count);
			} else {
				pbill.setTotalDiscount(0);
			}
			if (count5 != 0) {
				pbill.setAmtPaid(count5);
			} else {
				pbill.setAmtPaid(0);
			}
			if (count6 != 0) {
				pbill.setUtilisedAmount(count6);
			} else {
				pbill.setUtilisedAmount(0);
			}
			if (count8 != 0) {
				pbill.setDietminAmt(count8);
			} else {
				pbill.setDietminAmt(0);
			}
			if (count7 != 0) {
				pbill.setDietbillAmount(count7);
			} else {
				pbill.setDietbillAmount(0);
			}
			//sudhakar material id
			pbill.setMaterialId(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
			pbill.setMaterialDesc(eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
			if(eps.getEpisodeDetailsTbl()!=null && eps.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null ){
				pbill.setDepartment(eps.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
				
			}	
			if(disAmtByService!=null){
				pbill.setDisByService(disAmtByService);
			}else{
				pbill.setDisByService(0.00);
			}
			if(eps.getMatServiceHeaderSpTblForBOM()!=null){
				pbill.setHealthCheckName(eps.getMatServiceHeaderSpTblForBOM().getMaterialDesc());
			}
			pbill.setRenderId(eps.getServiceRenderedId());
			list.add(pbill);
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
 	return list;
}

public boolean updateAmountAndInvoice(String patientId,String episodeId,Double payingAmount){
	
	boolean status		=	false;
	Session session		=	null;
	String query 		= 	"";
	Double paidAmount 	= 	0.00;
	Double totalAmount 	= 	0.00;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		query = "select pp.amountReceived from PatientPaymentHeaderTbl pp where pp.patientDetailsTbl.patientId ='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"'";
		paidAmount =(Double)session.createQuery(query).uniqueResult();
		
		if(paidAmount != null && !paidAmount.equals("")){
			totalAmount = paidAmount + payingAmount;
			//updating total amount
			int result = session.createQuery("update PatientPaymentHeaderTbl pp  set pp.amountReceived="+totalAmount+" where pp.patientDetailsTbl.patientId ='"+patientId+"' and pp.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			if(result>0){
				status = true;
			}
		}
		
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
return status;	
}
public Double getCharge(Integer Id){
	
	Session session		=	null;
	String query 		= 	"";
	Double paidAmount 	= 	0.00;
	try{
		session			=	HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		query = "select pp.servicePrice from EpisodeServiceRenderedTbl pp where pp.serviceRenderedId ='"+Id+"' ";
		paidAmount =(Double)session.createQuery(query).uniqueResult();
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
return paidAmount;	
}


}