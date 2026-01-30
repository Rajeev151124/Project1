package com.cgsl.neura.administration;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentApportionmentWorkListVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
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
 * Dec 14, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class PayerAdjustmentDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PayerAdjustmentDAO.class);
	PaymentDAO payDao = new PaymentDAO();
	/**
	 * @param patId
	 * @return episode details
	 */
	public EpisodeDetailsTbl selectEpisode(String patientId,String episodeId) {
		EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			epd								=	(EpisodeDetailsTbl)session.createQuery(" from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId=:patId and e.episodeId=:epiId and e.status='open'")
												.setParameter("patId", patientId)
												.setParameter("epiId", episodeId).uniqueResult();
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
	
	//for episodeType
	public String getEpisodeType(String patientId, String episodeId){
		String eType	=	"";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			eType = (String)session.createQuery("select e.episodeType from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return eType;
		
	}
	
	
	/**
	 * @param PatientId, EpisodeId
	 * @return episodePayerPlan obj
	 * @author Uday Shankar
	 */
	//added method for episodePayerPlan obj
	public ArrayList getEpiosdePayerPlanDetails(String patientId, String episodeId){
		ArrayList list = new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String qry ="from EpisodePayerPlanTbl ep where ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.patientDetailsTbl.patientId='"+patientId+"' and activePayer=1";
			list = (ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
			}
		return list;
	}
	
	/**
	 * @param bean
	 * @return apportionment list
	 */
	public ArrayList getApportionList(EpisodeDetailsTbl bean,ArrayList ipPackSeList){
    	ArrayList<EpisodeServiceRenderedTbl> serList		=	new ArrayList<EpisodeServiceRenderedTbl>();
    	ArrayList<PatientPaymentApportionmentTbl> appList 	= 	new ArrayList<PatientPaymentApportionmentTbl>();
    	Session session 	=	HibernateUtil.getSessionFactory().openSession();
    	try{
    		session.beginTransaction();
    		if(ipPackSeList!=null && ipPackSeList.size()>0){
    			serList.addAll(ipPackSeList);
    		}else{
    			//serList						=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId=:patId and e.episodeDetailsTbl.episodeId=:epiId and e.episodeDetailsTbl.status='open' and e.servicePrice!=0 and e.serviceAvail=1 and e.deleteFlag=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId").setParameter("patId",bean.getPatientDetailsTbl().getPatientId()).setParameter("epiId", bean.getEpisodeId()).list();
    			serList						=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId=:patId and e.episodeDetailsTbl.episodeId=:epiId and e.episodeDetailsTbl.status='open' and e.serviceAvail=1 and e.deleteFlag=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.msMatServiceHeaderSpTbl.materialServiceSpId,e.generatedDate ").setParameter("patId",bean.getPatientDetailsTbl().getPatientId()).setParameter("epiId", bean.getEpisodeId()).list();
    		}
    		if(serList!=null && serList.size()>0){
    			Iterator it					=	serList.iterator();
    			while(it.hasNext()){
    				EpisodeServiceRenderedTbl epd			=	(EpisodeServiceRenderedTbl)it.next();
    				if(epd.getServiceAvail()!=null && epd.getServiceAvail()==1){
    					PatientPaymentApportionmentTbl patPay	=	null;
    					Double disc		=	0.00;
    					PatientPaymentApportionmentTbl pay				=	(PatientPaymentApportionmentTbl)session.createQuery("from PatientPaymentApportionmentTbl p where p.episodeServiceRenderedTbl.serviceRenderedId=:servRendId").setParameter("servRendId", epd.getServiceRenderedId()).uniqueResult();
        				if(pay!=null){
        					if(disc!=null && disc>0){
        						pay.setDiscountAmount(disc);
        					}else{
        						pay.setDiscountAmount(0.00);
        					}
        					appList.add(pay);
        				}else{
        					patPay	=	new PatientPaymentApportionmentTbl();
        					patPay.setEpisodeServiceRenderedTbl(epd);
        					if(disc!=null && disc>0){
        						patPay.setDiscountAmount(disc);
        						
        					}else{
        						patPay.setDiscountAmount(0.00);
        					}
        					appList.add(patPay);
        				}
    				}
    			}
    		}
    		session.getTransaction().commit();
    	}catch(Exception e){
    		session.getTransaction().rollback();
    		log.error(e);
    	}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return appList;
    }
	/**
	 * @param bean
	 * @return payers list
	 */
	public ArrayList selectFromDb2(EpisodeDetailsTbl bean) {
		ArrayList<EpisodePayerPlanTbl> 			  list		=	null;
		ArrayList<PatientPaymentApportionmentTbl> payerlist = 	new ArrayList<PatientPaymentApportionmentTbl>();
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list							=	(ArrayList<EpisodePayerPlanTbl>)session.createQuery("from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.episodeDetailsTbl.status='open' and e.activePayer='1'").list();
			if(list!=null && list.size()>0){
				Iterator it					=	list.iterator();
				while(it.hasNext()){
					EpisodePayerPlanTbl ep	=(	EpisodePayerPlanTbl)it.next();
					PatientPaymentApportionmentTbl pay	=	null;
					if(!ep.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
						pay=new PatientPaymentApportionmentTbl();
						pay.setPatientDetailsTbl(ep.getPatientDetailsTbl());
						pay.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
						pay.setMsCustomerSpTblByTpa1PayerPlanId(ep.getMsCustomerSpTbl());
						pay.setPayer1CapAmount(ep.getCreditLimit());
						pay.setRank(ep.getRank());
						if(ep.getMasterEligibilityPlanTbl()!=null){
							pay.setEligibility(ep.getMasterEligibilityPlanTbl().getEligibilityPlanDesc());
						}
						payerlist.add(pay);
					}
				}
			}
	        session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return payerlist;
	}
	/**
	 * @param payVO
	 * @return flag
	 */
	public boolean deleteApportionment(PatientPaymentApportionmentTbl payVO){
		boolean flag 						= 	false;
		Session session 				    =	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("delete from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+payVO.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+payVO.getEpisodeDetailsTbl().getEpisodeId()+"'").executeUpdate();
			flag 							= 	true;
		    session.getTransaction().commit();
    	}catch(Exception e){
    		session.getTransaction().rollback();
    		log.error(e);
    	}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return flag;
    }
	
	// Payment Apportionment WorkList
	
	/**
	 * Search Payment Apportionment WorkList Details
	 * @param bean
	 * @return
	 */
	public ArrayList searchPaymentApportionmentWorkList(PaymentApportionmentWorkListVO bean,String fromDate,String toDate) {
		Session session 		       						=	HibernateUtil.getSessionFactory().openSession();
		ArrayList<PaymentApportionmentWorkListVO> pawList	= 	new ArrayList<PaymentApportionmentWorkListVO>();
		try {
			session.beginTransaction();
			
			String qry				=	"select ep.patientDetailsTbl.patientId,ep.patientDetailsTbl.firstName,ep.episodeDetailsTbl.episodeType,ep.episodeDetailsTbl.episodeId from EpisodePayerPlanTbl ep where " +
										" ep.episodeDetailsTbl.status='open' and ep.msCustomerSpTbl.customerSpCode not in ('0110000006') and ep.episodeDetailsTbl.episodeType in('dac','ipd','emg','opd','proc','hlck','diag')" +
										" and "+util.getDateFunction()+"(ep.episodeDetailsTbl.generatedDate) between '"+fromDate+"' and '"+toDate+"'";
			Query queryobj 			= 	session.createQuery(qry);	
			Iterator it				=	queryobj.iterate();
			while(it.hasNext()) {
				Object[] obj		=	(Object[])it.next();
				PaymentApportionmentWorkListVO bean1	= 	new PaymentApportionmentWorkListVO();
				bean1.setPatientId(obj[0].toString());
				bean1.setPatientName(obj[1].toString());
				bean1.setEpisodeType(obj[2].toString());
				bean1.setEpisodeId(obj[3].toString());
				pawList.add(bean1);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return pawList;
	}
	
	//added method by uday:
	public ArrayList<EpisodeServiceRenderedTbl> getEpiosdeServiceRenderedList(String patId, String episodeId, List<Integer> serviceIds){
		ArrayList<EpisodeServiceRenderedTbl>	list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{	  
			 session.beginTransaction();
			 String sql =	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patId+"' "+
							"and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.serviceRenderedId in (:serviceIds) and e.deleteFlag=1 "+
							"and e.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.episodeServiceRenderedTbl.serviceRenderedId in (:serviceIds) and p.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"')";
			 list		=	(ArrayList)session.createQuery(sql).setParameterList("serviceIds", serviceIds).list();
			 session.getTransaction().commit();
	     }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;
	}
	
	//added method for patient_pay_apportionment_tbl list
		//@author: uday
		
		public ArrayList getPatientApportionmentList(String patientId, String episodeId, ArrayList idList){
			ArrayList list= null;
			Session session 				=	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				list = (ArrayList)session.createQuery("from PatientPaymentApportionmentTbl pa where pa.patientDetailsTbl.patientId='"+patientId+"' and pa.episodeDetailsTbl.episodeId='"+episodeId+"' and pa.episodeServiceRenderedTbl.serviceRenderedId in (:idList)").setParameterList("idList", idList).list();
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
		
	
	//added method: uday
	public List<EpisodeServiceRenderedTbl> getEpiosdeServiceRenderedListForOpd(String patId, String episodeId, List<Integer> serviceIds){
		List<EpisodeServiceRenderedTbl>	list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{	  
			 session.beginTransaction();
			
			 String sql =	"from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.patientDetailsTbl.patientId='"+patId+"' "+
							"and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.serviceRenderedId in (:serviceIds) and e.deleteFlag=1 and e.paymentFlag=0";
			 list		=	(ArrayList)session.createQuery(sql).setParameterList("serviceIds", serviceIds).list();
			 session.getTransaction().commit();
	     }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;
	}
	
	//Added By Divya
	/**
	 * @param bean
	 * @return apportionment list
	 */
	public ArrayList getApportionListForOPD(EpisodeDetailsTbl bean){
		
    	ArrayList<PatientPaymentApportionmentTbl> appList 	= 	new ArrayList<PatientPaymentApportionmentTbl>();
    	ArrayList<EpisodeServiceRenderedTbl> serList		=	null;
    	ArrayList<PatientPaymentApportionmentTbl> apporList = 	null;
    	Session session 									=	HibernateUtil.getSessionFactory().openSession();
    	try{
    		session.beginTransaction();
    		if(bean!=null){
    			serList						=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and e.episodeDetailsTbl.status='open' and e.servicePrice!=0 and e.deleteFlag=1 and e.paymentFlag=0 order by e.masterMaterialGroupSpTbl.materialGroupSpId").list();
    			//added one
    			if(serList!=null && serList.size()>0){
    				Iterator itr= serList.iterator();
        			ArrayList<Integer> renList1= new ArrayList<Integer>();
        			while(itr.hasNext()){
        				EpisodeServiceRenderedTbl ep =(EpisodeServiceRenderedTbl)itr.next();
        				renList1.add(ep.getServiceRenderedId());
        			}
        			String query	= "from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"'";
        			apporList 	= (ArrayList<PatientPaymentApportionmentTbl>)session.createQuery(query).list();
	    			if(apporList!= null && apporList.size()>0){
	    				ArrayList<Integer> renList2 			= 	new ArrayList<Integer>();
	    				Iterator itr2 = apporList.iterator();
	        			while(itr2.hasNext()){
	        				PatientPaymentApportionmentTbl patientPay = (PatientPaymentApportionmentTbl)itr2.next();
	        				renList2.add(patientPay.getEpisodeServiceRenderedTbl().getServiceRenderedId());
	        			}
	        			renList2.retainAll(renList1);
	        			serList.clear();
	        			if(renList2!=null && renList2.size()>0){
	        				String query1 	=	"from EpisodeServiceRenderedTbl ep where ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and ep.servicePrice!=0 and ep.deleteFlag=1 and ep.paymentFlag=0 and ep.serviceRenderedId not in (:renList2)";
	            			serList		=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(query1).setParameterList("renList2", renList2).list();
	        			}else{
	        				String query1 	=	"from EpisodeServiceRenderedTbl ep where ep.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and ep.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and ep.servicePrice!=0 and ep.deleteFlag=1 and ep.paymentFlag=0 and ep.serviceRenderedId in (:renList1)";
	            			serList		=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(query1).setParameterList("renList1", renList1).list();
	        			}
	    			}
    			}
    		}
    		if(serList!=null && serList.size()>0){
    			Iterator it					=	serList.iterator();
    			while(it.hasNext()){
    				EpisodeServiceRenderedTbl epd	=	(EpisodeServiceRenderedTbl)it.next();
    				
    				if(epd.getServiceAvail()!=null){
    					PatientPaymentApportionmentTbl pay	=	new PatientPaymentApportionmentTbl();
    					pay			=	(PatientPaymentApportionmentTbl)session.createQuery("from PatientPaymentApportionmentTbl p where p.episodeServiceRenderedTbl.serviceRenderedId=:servRendId ").setParameter("servRendId", epd.getServiceRenderedId()).uniqueResult();
    					Double disc	=	0.00;
    					if(pay!=null){
        					disc	=	(Double)session.createQuery(" select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId=:servRendId1").setParameter("servRendId1", epd.getServiceRenderedId()).uniqueResult();
        					if(disc!=null && disc>0){
        						pay.setDiscountAmount(disc);
        					}else{
        						pay.setDiscountAmount(0.00);
        					}
        					appList.add(pay);
        				}else{
        					PatientPaymentApportionmentTbl patPay	=	new PatientPaymentApportionmentTbl();
        					patPay.setEpisodeServiceRenderedTbl(epd);
        					disc=(Double)session.createQuery(" select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId=:servRendId1").setParameter("servRendId1", epd.getServiceRenderedId()).uniqueResult();
        					if(disc!=null && disc>0){
        						patPay.setDiscountAmount(disc);
        					}else{
        						patPay.setDiscountAmount(0.00);
        					}
        					appList.add(patPay);
        				}
    				}
    			}
    		}
    		session.getTransaction().commit();
    	}catch(Exception e){
    		session.getTransaction().rollback();
    		log.error(e);
    	}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return appList;
    }
	
	//method for generating OPCR for OP patients
	//@ uday: 18-08-2015
	
	public synchronized String getPayerReceiptId(String episodeType, UserProfilesTbl user, PatientPaymentHeaderTbl patientHeader){
		boolean flag				=	false;
		String id 				    = 	"";
		String creditId 			=	"";	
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
		
		try{
			int year = Calendar.getInstance().get(Calendar.YEAR);
			if(episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("proc") || episodeType.equalsIgnoreCase("diag") 
					|| episodeType.equalsIgnoreCase("hlck") || episodeType.equalsIgnoreCase("emg")){
				creditId 	=	util.getCurrentRunningNumberAndUpdateWithYear(1022,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");	
				if (creditId != null && !creditId.equals("")) {
					if(patientHeader!=null){
						patientHeader.setBillNo(creditId);
						flag		=	util.save(patientHeader);
					}
				}
				if(flag){
					id		=	creditId;
				}else{
					id="";
				}
				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			
		}
		
		return id;
	}
	
	//print method for OP credit Receipts
	
	public String printOpCreditReceipt(String receiptId, PatientDetailsTbl patientDetailsTbl, EpisodeDetailsTbl episodeDetailsTbl, ArrayList list, Double totalPatientContribution, Double totalPayerContribution, Double totalDiscountAmount, HttpServletRequest request){
		
		//here list gives EpisodeServicerRenderedTbl
		String	patientId		=	"";
		String	episodeId		=	"";
		String	receiptNo		=	receiptId;
		String	patientName		=	"";
		String	age				=	"";
		String	gender			=	"";
		String	consultingDr	=	"";
		String  department 		=	"";
		//String	title			=	"";
		//String	docTitle		=	"";
		String 	date			=	"";
		String 	time			=	"";
		//String 	caseNo			=	"";
		String 	symbol			=	"\u20B9";
		String 	header			=	"OUT PATIENT- CREDIT BILL";
		String 	payerName 		=	"";
		String	materialDesc	=	"";
		double 	servicePrice 	= 	0.00;
		double 	totalAmount 	= 	0.00;
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		double 	discVal 		= 	totalDiscountAmount ;
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		ArrayList payerList 	= 	new ArrayList();
		byte[] barcode1;
        String barCodeConvert   =   null;
        int deptId2					= 0;
		try{
			PaymentDAO 			pDao 	= 	new PaymentDAO();
			PatientDetailsTbl	pat		=	null;
			EpisodeDetailsTbl	epi		=	new EpisodeDetailsTbl();
			epi							=	(EpisodeDetailsTbl)pDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeDetailsTbl.getEpisodeId());
			if(epi!=null && epi.getPatientDetailsTbl()!=null){
				pat = epi.getPatientDetailsTbl();
			}
			SimpleDateFormat 	sdf2	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			
			if(patientDetailsTbl != null){
				patientId		=		patientDetailsTbl.getPatientId();
			}
			if(episodeDetailsTbl != null){
				episodeId		=		episodeDetailsTbl.getEpisodeId();
			}
			if(pat!=null ){
				patientName		=		util.getPatientFullName(pat);
				if(pat.getDob()!=null){
					age				=	    util.convertDatetoAge(sdf2.format(pat.getDob()));
				}
				if(pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
					gender			=		pat.getMasterGenderTbl().getGenderDesc();
				}
			}
			if(epi!=null && epi.getMasterDepartmentTbl()!=null ){
				department = epi.getMasterDepartmentTbl().getDepartmentDesc();
			}
			if(epi!=null && epi.getEmpDetailsTbl()!= null){
				consultingDr = util.getDoctorFullName(epi.getEmpDetailsTbl());
			}	
			if(epi.getMasterReferralSourceTbl() != null && epi.getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= epi.getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(epi.getRefDoctor()!=null && !epi.getRefDoctor().equals("")) {
				refSourceName		= epi.getRefDoctor();
			}
			
			//for payer and rank details
			payerList = getEpiosdePayerPlanDetails(patientId, episodeId);
			Iterator itr = payerList.iterator();
			while(itr.hasNext()){
				EpisodePayerPlanTbl episodePayer = (EpisodePayerPlanTbl)itr.next();
				if(episodePayer!=null){
					
					if(episodePayer.getMsCustomerSpTbl()!=null && episodePayer.getMsCustomerSpTbl().getName2()!=null && !episodePayer.getMsCustomerSpTbl().equals("")){
						payerName= episodePayer.getMsCustomerSpTbl().getName2();
					}
				}
			}
			
			java.util.Date	resultDate 	=	new java.util.Date(System.currentTimeMillis());
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm:ss");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/OPCreditPayment"+receiptId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl epi1 =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					if(epi1!=null){
						deptId2=epi1.getMasterDepartmentTbl().getDeptId();
					}
                   if(epi1.getPatientDetailsTbl().getBarcode()!=null && !epi1.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(epi1.getPatientDetailsTbl().getBarcode());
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
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+receiptNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			f1.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p29.disableBorderSide(Rectangle.BOX);
				p30.disableBorderSide(Rectangle.BOX);
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				p31.disableBorderSide(Rectangle.BOX);
				p32.disableBorderSide(Rectangle.BOX);
				table.addCell(p31);
				table.addCell(p32);
			}
			
			document.add(table);
			
			document.add(new Paragraph("_________________________________________________________________________"));
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			PdfPCell  k3  =new PdfPCell(new Paragraph("Amount ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
			k1.disableBorderSide(Rectangle.BOX);
			k3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			k3.disableBorderSide(Rectangle.BOX);
			k2.disableBorderSide(Rectangle.BOX);
			
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);
			
			//for serivceHeader
			PdfPTable table11 = new PdfPTable(widthsDR);
			table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table11.setWidthPercentage(100);
			
			Iterator epiItr = list.iterator();
			int sno=1;
			ArrayList materialList = new ArrayList();
			
			while(epiItr.hasNext()){
				String serviceName 	=	"";
				EpisodeServiceRenderedTbl eptbl  = (EpisodeServiceRenderedTbl)epiItr.next();
				materialDesc = eptbl.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
				servicePrice = eptbl.getServicePrice() * eptbl.getQuantity();
				totalAmount  = totalAmount + servicePrice;
				
				if(!materialList.contains(materialDesc))
				{
					PdfPCell  l11  =new PdfPCell(new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell  l12  =new PdfPCell(new Paragraph(""+materialDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  l13  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					l13.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					l13.disableBorderSide(Rectangle.BOX);
					l12.disableBorderSide(Rectangle.BOX);
					l11.disableBorderSide(Rectangle.BOX);
					table11.addCell(l11);
					table11.addCell(l12);
					table11.addCell(l13);
					materialList.add(materialDesc);
					sno++;
				}
				
				//for line items
				serviceName 	= 	eptbl.getServiceAlias();
				if(eptbl.getServiceCode()!=null && !eptbl.getServiceCode().equals("")){
					serviceName	=	serviceName+" - "+eptbl.getServiceCode();
				}
				PdfPCell  l1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  l2  =new PdfPCell(new Paragraph(""+serviceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell  l3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(servicePrice),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				l3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				l3.disableBorderSide(Rectangle.BOX);
				l2.disableBorderSide(Rectangle.BOX);
				l1.disableBorderSide(Rectangle.BOX);
				table11.addCell(l1);
				table11.addCell(l2);
				table11.addCell(l3);
			}
			document.add(table11);
			//for totalAmount
			document.add(new Paragraph("_________________________________________________________________________"));
			
			float[] widthsDR1={0.40f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Bill Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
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
			
			discVal = totalAmount - totalPayerContribution;
			table21.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
			PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  n3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(discVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			n3.disableBorderSide(Rectangle.BOX);
			n2.disableBorderSide(Rectangle.BOX);
			n1.disableBorderSide(Rectangle.BOX);
			table21.addCell(n1);
			table21.addCell(n2);
			table21.addCell(n3);
			
			PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  o3 =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalAmount	-	discVal),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			o3.disableBorderSide(Rectangle.BOX);
			o2.disableBorderSide(Rectangle.BOX);
			o1.disableBorderSide(Rectangle.BOX);
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
			
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Patient Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalPatientContribution),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			
			PdfPCell p11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell p21  =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell p31  =new PdfPCell(new Paragraph(""+symbol+""+df.format(totalPayerContribution),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			p31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p31.disableBorderSide(Rectangle.BOX);
			p21.disableBorderSide(Rectangle.BOX);
			p11.disableBorderSide(Rectangle.BOX);
			table21.addCell(p11);
			table21.addCell(p21);
			table21.addCell(p31);
			
			
			document.add(table21);
			
			Long  roundAmt		=			Math.round(totalAmount	-	discVal);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String  convert		=			"";
			convert				=			payDao.convertNumToWord(roundAmt1);
			
			convert				=	"Amount of "+symbol+" "+df.format(totalAmount	-	discVal)+"/- (Rupees "+convert+" only)";
			document.add(new Paragraph("_________________________________________________________________________"));
			document.add(new Paragraph("\n"));
			Paragraph pForm2 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			document.add(pForm2);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			
		}
		return receiptId;
		
	}
	public boolean updateCreditLimitAmount(Double amt,String episodeId){
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery(" update EpisodePayerPlanTbl set creditLimit='"+amt+"' where episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer='1' ").executeUpdate();
			flag = true;
		    session.getTransaction().commit();
    	}catch(Exception e){
    		session.getTransaction().rollback();
    		log.error(e);
    	}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return flag;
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
	
}
	

