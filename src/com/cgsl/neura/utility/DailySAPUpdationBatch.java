package com.cgsl.neura.utility;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.CreditNoteTbl;
import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.RetServiceDrugsItemTbl;
import com.cgsl.neura.bean.ReturnedServiceDrugsHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.EpisodeDAO;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.finance.RefundDao;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.operations.PharmacyStockDAO;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class DailySAPUpdationBatch {
	static Utility util										=	Utility.getInstance();
	static PaymentDAO payDao								=	new PaymentDAO();
	static EpisodeDAO epdDao								=	new EpisodeDAO();
	static PharmacyStockDAO pharmacyDao						=	new PharmacyStockDAO();
	static SimpleDateFormat sdf								=	new SimpleDateFormat("dd/MM/yyyy");
	static org.apache.log4j.Logger log						=	Logger.getLogger(DailySAPUpdationBatch.class);
	
	public static boolean runBatchForRegistration(){
		boolean parseFlag 									= 	false;
		Session session 								= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 			=	new Date(System.currentTimeMillis());
			List<PatientDetailsTbl> list							=	session.createQuery("from PatientDetailsTbl b where b.generatedDate>'02-SEP-2014' and (b.patientRefNo is null or b.invoiceNo is null or b.paymentNo is null or b.clearanceNo is null ) and ( b.patientId not in (select p.patientId from PatientDetailsTbl p where (p.patientId like '%CH0%' or p.patientId like 'XT%')))").list();
			for(PatientDetailsTbl p:list){
				UserProfilesTbl user=null;
				if(p.getGeneratedBy()!=null){
					String userBy[]=p.getGeneratedBy().split("-");
					user=(UserProfilesTbl)session.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"'").uniqueResult();
				}else{
					user=(UserProfilesTbl)session.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
				}
				String patId="";
        		if(p.getMasterPatientcategoryTbl().getPatientCategoryId()!=1009){
        			patId="00"+p.getPatientId().substring(2);
        		}else{
        			patId=p.getPatientId().substring(3);
        		}
				if(p.getPatientRefNo()==null){
				/*	EntityWithMessage cusEntity=jcoUtil.checkCustomerByReferenceNo(patId);
					if(cusEntity.getBillNo()!=null && !cusEntity.getBillNo().equalsIgnoreCase("")){
						p.setPatientRefNo(p.getPatientId());
					}else{
						String stCode="";
						if(p.getMasterStateTbl()!=null){
							stCode=p.getMasterStateTbl().getStateCode();
						}
						String message					=	jcoUtil.savePatientRFC(p,user,p.getMasterPatientcategoryTbl().getPatientCategoryCode(),p.getMasterTitleTbl().getTitleDesc(),p.getMasterCountryTbl().getCountryCode(),stCode,p.getMasterPatientcategoryTbl().getMsGlAccountSpTbl().getGlAccountSpId());
						if(message.equalsIgnoreCase("")){
							p.setPatientRefNo(p.getPatientId());
						}
					}*/
					
				}
				if(p.getPatientRefNo()!=null && !p.getPatientRefNo().equalsIgnoreCase("")){
					if(p.getInvoiceNo()==null){
						/*EntityWithMessage invEntity=jcoUtil.getSAPDocumentNoByReferenceNo(p.getInvoiceRefNo());//Calling invoice no by invoice ref No
						if(invEntity.getBillNo()!=null && !invEntity.getBillNo().equalsIgnoreCase("") && !invEntity.getBillNo().equalsIgnoreCase("$")){
							p.setInvoiceNo(year+"_"+invEntity.getBillNo());
						}else{
							String invGlAcc=util.getPropertyValueByPropertyFileAndPropertyName("glAccount.properties", "patientRegistrationInvoice");
		            		EntityWithMessage actInvEntity=jcoUtil.savePatientInvoiceandPaymentRFC(user,patId,p.getRegistrationFee(),p.getGeneratedDate(),"DR",Integer.parseInt(invGlAcc),p.getInvoiceRefNo());
		            		if(actInvEntity.getBillNo()!=null && !actInvEntity.getBillNo().equalsIgnoreCase("")  && !actInvEntity.getBillNo().equalsIgnoreCase("$")){
		            			p.setInvoiceNo(year+"_"+actInvEntity.getBillNo());
							}
						}*/
					}
					if(p.getPaymentNo()==null){
						/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(p.getPaymentRefNo());
						 if(payEntity.getBillNo()!=null && !payEntity.getBillNo().equalsIgnoreCase("") && !payEntity.getBillNo().equalsIgnoreCase("$")){
							p.setPaymentNo(year+"_"+payEntity.getBillNo());
						}else if(p.getDueFlag()!=1 && p.getRegistrationFee()!=0){//Submitting DZ if not there
							EntityWithMessage acPayEntity=jcoUtil.savePatientInvoiceandPaymentRFC(user,patId,p.getRegistrationFee(),p.getGeneratedDate(),"DZ",p.getMasterPaymentModeTbl().getMsGlAccountSpTbl().getGlAccountNo(),p.getPaymentRefNo());
							if(acPayEntity.getBillNo()!=null  && !acPayEntity.getBillNo().equalsIgnoreCase("") && !acPayEntity.getBillNo().equalsIgnoreCase("$")){
	        					p.setPaymentNo(year+"_"+acPayEntity.getBillNo());
	        				}
						}*/
					}
					if(p.getClearanceNo()==null && p.getInvoiceNo()!=null && p.getPaymentNo()!=null){
						/*String clearanceNo		=	jcoUtil.getClearanceNumber(patId,"DA",resultdate,user.getMasterServiceEntityTbl().getServiceEntityCode(),p.getInvoiceNo().substring(5),p.getPaymentNo().substring(5));
						if(clearanceNo!=null && !clearanceNo.equalsIgnoreCase("") && !clearanceNo.equalsIgnoreCase("$")){
							p.setClearanceNo(year+"_"+clearanceNo);
						}*/
					}
				}
				session.update(p);
			}
			session.getTransaction().commit();
			
		 } catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return parseFlag;
	}
	
	//For IP refund
	public static boolean runBatchForIPRefund(){
		boolean parseFlag		=	false;
		Session session			=	null;
		try{
			session				=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			List<CreditNoteTbl> list							=	session.createQuery("from CreditNoteTbl b where b.generatedDate>'02-SEP-2014' and b.documentNo is null").list();
			session.getTransaction().commit();
			
			int year = Calendar.getInstance().get(Calendar.YEAR);
			for(CreditNoteTbl bean:list){
				UserProfilesTbl user=null;
				if(bean.getGeneratedBy()!=null){
					String userBy[]=bean.getGeneratedBy().split("-");
					user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userName", userBy[0], 0, 0); //session.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"'").uniqueResult();
				}else{
					user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userId","",1001, 0);//session.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
				}
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(bean.getDocumentRefNo()!=null){
					/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(bean.getDocumentRefNo());
					if(payEntity.getBillNo()!=null && !payEntity.getBillNo().equalsIgnoreCase("") && !payEntity.getBillNo().equalsIgnoreCase("$")){
						bean.setDocumentNo(year+"_"+payEntity.getBillNo());
					}else{
						PaymentInvoiceVO vo=new PaymentInvoiceVO();
						int patPayGlAccCode = payDao.getGlAccountFromPaymentMode(1001);//cash payment mode
						vo.setPatientId(bean.getPatientDetailsTbl().getPatientId());
						vo.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
						vo.setGenerateDate(bean.getGeneratedDate());
						vo.setPayingAmount(bean.getCreditNoteAmount());
						vo.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						vo.setUserName(userBy);
						String no=jcoUtil.saveInPatientRefundRFC(vo, "DZ", ""+patPayGlAccCode,0,bean.getDocumentRefNo());
						if(no!=null && !no.equalsIgnoreCase("") && !no.equalsIgnoreCase("$")){
							bean.setDocumentNo(year+"_"+no);
							Boolean updateflag	=	util.update(bean);
						}
					}*/
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return parseFlag;
	}
	//For op refund
	public static boolean runBatchForOPRefundWithSAP(){
		boolean parseFlag		=	false;
		Session session			=	null;
		try{
			session				=	HibernateUtil.getSessionFactory().openSession();
			List<RefundHeaderTbl> list							= null;
			try{
				session.beginTransaction();
				list							=	session.createQuery("from RefundHeaderTbl b where b.generatedDate>'02-SEP-2014' and b.completeFlag=0").list();
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			String opdGlAccount				=	"";
			String discountGlAccount		=	"";
			PaymentDAO paymentDao	 =	new PaymentDAO();
			RefundDao dao		=	new RefundDao();
			for(RefundHeaderTbl ref:list){
				EpisodePayerPlanTbl payer=util.getActivePayerPlanForPatient(ref.getPatientDetailsTbl().getPatientId(), ref.getEpisodeDetailsTbl().getEpisodeId());
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					opdGlAccount			=	util.getOpCashGlAccount();
					discountGlAccount		=	util.getOpDiscountGlAccount();
				}else{
					opdGlAccount			=	util.getOpCreditGlAccount();
					discountGlAccount		=	util.getOpDiscountGlAccount();
				}
				boolean completeFlag=false;
				double amtPaid=0.00;
				amtPaid=ref.getPatientPaymentHeaderTbl().getAmountReceived();
				double totDiscount=0.00;
				UserProfilesTbl user=null;
				if(ref.getGeneratedBy()!=null){
					String userBy[]=ref.getGeneratedBy().split("-");
					user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userName", userBy[0], 0, 0); //session.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"'").uniqueResult();
				}else{
					user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userId","",1001, 0);//session.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
				}
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				String companyCode		=	user.getMasterServiceEntityTbl().getServiceEntityCode();
				Integer patCategoryId = paymentDao.getPatientCategory(ref.getPatientDetailsTbl().getPatientId());
				ArrayList cancelServList = dao.getCanceldServiceInfo(ref.getPatientPaymentHeaderTbl().getBillNo());
				if(cancelServList!=null && cancelServList.size()>0){
					Iterator it = cancelServList.iterator();
					double dis = 0.00;
					double servPrice = 0.00;
					String invoiceNo = "";
					String clearenceNo = "";
					String payNo		=	"";
					ArrayList	dgList	=	new ArrayList();
					while(it.hasNext()){
						Object[] obj	=	(Object[])it.next();
						if(obj.length > 6){
							servPrice = servPrice+Double.parseDouble(obj[0].toString());
							dis = dis+Double.parseDouble(obj[2].toString());
							clearenceNo = obj[4].toString();
							invoiceNo = obj[5].toString();
							payNo = obj[6].toString();
						}else{
							servPrice = servPrice+Double.parseDouble(obj[0].toString());
							clearenceNo = obj[3].toString();
							invoiceNo = obj[4].toString();
							payNo = obj[5].toString();
						}
					}
					if(servPrice	!=	(totDiscount+amtPaid)){
						//cancelld services are less than ordered services[Ex.when cancel the n serv Outof (m+n) services] 
						Iterator it1 = cancelServList.iterator();
						int patPayGlAccCode = paymentDao.getGlAccountFromPaymentMode(1001);//cash
						while(it1.hasNext()){
							PaymentInvoiceVO bean = new PaymentInvoiceVO();
							String materialId = "";
							bean.setPatientId(ref.getPatientDetailsTbl().getPatientId());
							bean.setCompanyCode(companyCode);
							bean.setGenerateDate(new Date(System.currentTimeMillis()));
							bean.setUnAuthAmount(servPrice-dis);
							bean.setDisAmount(dis);
							Object[] obj	=	(Object[])it1.next();
							if(obj.length > 6){
								bean.setItemAmount(Double.parseDouble(obj[0].toString()));
								bean.setDisByService(Double.parseDouble(obj[2].toString()));
								materialId	=	obj[3].toString();
							}else{
								bean.setItemAmount(Double.parseDouble(obj[0].toString()));
								bean.setDisByService(0.00);
								materialId	=	obj[2].toString();
							}
							String pcenter				=	paymentDao.getProfitCenter(materialId);
							String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
							bean.setProfitCenterByItem(pcenter);
							bean.setDeptDesc(deptDesc);
							bean.setGlAccount(patPayGlAccCode);
							bean.setPatientCategoryCode(patCategoryId);
							bean.setPayingAmount(servPrice-dis);
							bean.setAmountByPayMode(servPrice-dis);//cash
							bean.setUserName(userBy);
							bean.setMaterialId(materialId);
							bean.setEpisodeId(ref.getEpisodeDetailsTbl().getEpisodeId());
							dgList.add(bean);
						}
						//SAP hitting
						String creditMemoNo	=	"";
						if(ref.getCreditMemoNo()==null){
							/*EntityWithMessage entity=jcoUtil.getSAPDocumentNoByReferenceNo(ref.getCreditMemoRefNo());
							if(entity.getBillNo()!=null && !entity.getBillNo().equalsIgnoreCase("")){
								creditMemoNo	=	entity.getBillNo();
							}else{
								creditMemoNo	=	jcoUtil.saveRefundRFC(dgList, "DG", opdGlAccount, discountGlAccount,"",ref.getCreditMemoRefNo());
							}*/
						}
						String billSpNdclearanceNo	="";
						if(ref.getBillSpNo()==null){
							/*EntityWithMessage entity=jcoUtil.getSAPDocumentNoByReferenceNo(ref.getBillRefNo());
							if(entity.getBillNo()!=null && !entity.getBillNo().equalsIgnoreCase("")){
								billSpNdclearanceNo	=	entity.getBillNo();
							}else{
								billSpNdclearanceNo	=	jcoUtil.saveRefundRFC(dgList, "DZ", "","0","",ref.getBillRefNo());
							}*/
						}
						if(creditMemoNo!=null && !creditMemoNo.equals("") && creditMemoNo.length()>=10){
							ref.setCreditMemoNo("2014_"+creditMemoNo.substring(0,10));
							completeFlag=true;
						}
						boolean billFlag=false;
						if(billSpNdclearanceNo!=null && !billSpNdclearanceNo.equals("") && billSpNdclearanceNo.length()>=10){
							ref.setBillSpNo("2014_"+billSpNdclearanceNo.substring(0,10));
						 billFlag=true;
						 if(billSpNdclearanceNo.length()>=20){
							 ref.setClearanceNo("2014_"+billSpNdclearanceNo.substring(11));
						 }
						 billFlag=true;
						}
						if(completeFlag && billFlag){
							ref.setCompleteFlag((byte)1);
						}
					}else{
						//when cancel all the ordered services scenerio..
						/*boolean sapFlag = false;
						if(clearenceNo!=null && !clearenceNo.equals("")){
							sapFlag = jcoUtil.OpenClearedAccount(companyCode,clearenceNo.substring(5),clearenceNo.substring(0,4),payNo.substring(5),"03");
							if(sapFlag){
								ref.setCompleteClearanceRefNo(ref.getRefundId());
								completeFlag=true;
							}
						}else if(invoiceNo!=null && !invoiceNo.equals("")){
							sapFlag = jcoUtil.OpenClearedAccount(companyCode,"",invoiceNo.substring(0,4),invoiceNo.substring(5),"03");
							if(sapFlag){
								ref.setCompleteClearanceRefNo(ref.getRefundId());
								completeFlag=true;
							}
						}else{
						}*/
						if(completeFlag){
							ref.setCompleteFlag((byte)1);
						}
					}
					util.update(ref);
				 }
			}
		}catch(Exception e){
			 util.printStackTraceMessage(e);
			log.error(e);
		}
		return parseFlag;
	}
	
	//For authorize cancelled services
	public static boolean runBatchForAuthorizedCancelledServices(){
		boolean parseFlag		=	false;
		Session session			=	null;
		try{
			session				=	HibernateUtil.getSessionFactory().openSession();
			List<EpisodeServiceRenderedTbl> list		= null;
			try{
				session.beginTransaction();
				list		=	session.createQuery("from EpisodeServiceRenderedTbl b where b.generatedDate>'02-SEP-2014' and b.authorizeFlag=1 and b.deleteFlag=0 and b.creditMemoNo is null and b.episodeDetailsTbl.episodeType not in ('ipd','dac')").list();
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			for(EpisodeServiceRenderedTbl ep:list){
				if(ep.getInvoiceSpNo()!=null){
					int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
					UserProfilesTbl user=null;
					if(ep.getGeneratedBy()!=null){
						String userBy[]=ep.getGeneratedBy().split("-");
						user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userName", userBy[0], 0, 0); //session.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"'").uniqueResult();
					}else{
						user=(UserProfilesTbl)util.getObject("UserProfilesTbl", "userId","",1001, 0);//session.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
					}
					String userBy			=	"";
					
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
						userBy				=	user.getEmpDetailsTbl().getFirstName();
					}
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
						userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
					}
					ArrayList dgList = new ArrayList();
					Integer patCategoryId = ep.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId();
					String invoiceNo = "";
					String creditMemoNo = "";
					String opdGlAccount				=	"";
				 	String discountGlAccount		=	"";
				 	EpisodePayerPlanTbl payer=util.getActivePayerPlanForPatient(ep.getPatientDetailsTbl().getPatientId(), ep.getEpisodeDetailsTbl().getEpisodeId());
				 	if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				 		opdGlAccount			=	util.getOpCashGlAccount();
				 		discountGlAccount		=	util.getOpDiscountGlAccount();
				 	}else{
				 		opdGlAccount			=	util.getOpCreditGlAccount();
				 		discountGlAccount		=	util.getOpDiscountGlAccount();
				 	}
				 	
				 	//For HealthCheck
					if(ep.getMatServiceHeaderSpTblForBOM()!=null){
						/*EntityWithMessage entity=jcoUtil.getSAPDocumentNoByReferenceNo(ep.getCreditMemoRefNo());
						if(entity!=null && entity.getBillNo()!=null && !entity.getBillNo().equalsIgnoreCase("") && !entity.getBillNo().equalsIgnoreCase("$")){
							creditMemoNo= entity.getBillNo();
						}else{
							PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
							if(ep.getInvoiceSpNo()!=null){
								invoiceNo = ep.getInvoiceSpNo();
							}
							int patPayGlAccCode = payDao.getGlAccountFromPaymentMode(1001);
							String materialId = "";
							paymentBean.setPatientId(ep.getPatientDetailsTbl().getPatientId());
							paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentBean.setGenerateDate(ep.getGeneratedDate());
							paymentBean.setUnAuthAmount(ep.getServicePrice()*ep.getQuantity());
							paymentBean.setDisAmount(0.00);
							paymentBean.setItemAmount(ep.getServicePrice()*ep.getQuantity());
							paymentBean.setDisByService(0.00);
							materialId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter				=	payDao.getProfitCenter(materialId);
							String deptDesc				=	payDao.getDepartmentDesc(materialId);
							paymentBean.setProfitCenterByItem(pcenter);
							paymentBean.setDeptDesc(deptDesc);
							paymentBean.setGlAccount(patPayGlAccCode);
							paymentBean.setPatientCategoryCode(patCategoryId);
							paymentBean.setUserName(userBy);
							paymentBean.setMaterialId(materialId);
							paymentBean.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
							dgList.add(paymentBean);
							creditMemoNo	=	jcoUtil.saveRefundRFC(dgList, "DG", opdGlAccount, discountGlAccount,invoiceNo,ep.getServiceRenderedId()+"DG");
						}*/
						if(creditMemoNo!=null && !creditMemoNo.equals("")  && creditMemoNo.length()>2){	
							epdDao.updateCreditServiceForHlthCheck(ep.getPatientDetailsTbl().getPatientId(),ep.getEpisodeDetailsTbl().getEpisodeId(),ep.getMatServiceHeaderSpTblForBOM().getMaterialServiceSpId(),year+"_"+creditMemoNo.substring(0,10));
						}
					}else{//For normar encounters of OPD type
						/*EntityWithMessage entity=jcoUtil.getSAPDocumentNoByReferenceNo(ep.getCreditMemoRefNo());
						if(entity!=null && entity.getBillNo()!=null && !entity.getBillNo().equalsIgnoreCase("") && !entity.getBillNo().equalsIgnoreCase("$")){
							creditMemoNo= entity.getBillNo();
						}else{
							PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
							if(ep.getInvoiceSpNo()!=null){
								invoiceNo = ep.getInvoiceSpNo();
							}
							int patPayGlAccCode = payDao.getGlAccountFromPaymentMode(1001);
							String materialId = "";
							paymentBean.setPatientId(ep.getPatientDetailsTbl().getPatientId());
							paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentBean.setGenerateDate(ep.getGeneratedDate());
							paymentBean.setUnAuthAmount(ep.getServicePrice()*ep.getQuantity());
							paymentBean.setDisAmount(0.00);
							paymentBean.setItemAmount(ep.getServicePrice()*ep.getQuantity());
							paymentBean.setDisByService(0.00);
							materialId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter				=	payDao.getProfitCenter(materialId);
							String deptDesc				=	payDao.getDepartmentDesc(materialId);
							paymentBean.setProfitCenterByItem(pcenter);
							paymentBean.setDeptDesc(deptDesc);
							paymentBean.setGlAccount(patPayGlAccCode);
							paymentBean.setPatientCategoryCode(patCategoryId);
							paymentBean.setUserName(userBy);
							paymentBean.setMaterialId(materialId);
							paymentBean.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
							dgList.add(paymentBean);
							creditMemoNo	=	jcoUtil.saveRefundRFC(dgList, "DG", opdGlAccount, discountGlAccount,invoiceNo,ep.getServiceRenderedId()+"DG");
						}*/
						if(creditMemoNo!=null && !creditMemoNo.equals("")  && creditMemoNo.length()>2){	
							epdDao.updateCreditMemoServiceDetails(ep.getServiceRenderedId(),year+"_"+creditMemoNo.substring(0,10));
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return parseFlag;
	}
	
	//For Retail Pharmacy
	//For Retail/OPD Pharmacy

	public static boolean runBatchForRetailPharmacyInteractionWithSAP(){
		boolean parseFlag 									= 	false;
		Session batchSession 								= 	HibernateUtil.getSessionFactory().openSession();
		try{
			batchSession.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 			=	new Date(System.currentTimeMillis());
			List<PharStockIssueHeaderTbl> list					=	batchSession.createQuery("from PharStockIssueHeaderTbl b where b.generatedDate>'02-SEP-2014' and b.customerType in ('retail','opd') and (b.patientRefNo is null or b.invoiceNo is null or b.paymentNo is null or b.stockReductionNo is null ) order by stockIssueId asc ").list();
			// or b.clearanceNo is null
			for(PharStockIssueHeaderTbl pharHead:list){
				UserProfilesTbl user					=	null;
				PaymentDetailsTbl pdBean				=	null;
				MultiModePaymentDetailsTbl	multiBean	=	null;
				ArrayList<MultiModePaymentDetailsTbl> mutliModePayList	=	null;
				if(pharHead.getGeneratedBy()!=null){
					String userBy[]=pharHead.getGeneratedBy().split("-");
					user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
				}else{
					user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
				}
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(pharHead.getPaymentDetailsTbl()!=null){
					pdBean				=	pharHead.getPaymentDetailsTbl();
				}
				
				String patId="";
        		if(pharHead.getPatientDetailsTbl()!=null && pharHead.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId()!=1009){
        			patId="00"+pharHead.getPatientDetailsTbl().getPatientId().substring(2);
        		}else{
        			patId=pharHead.getPatientDetailsTbl().getPatientId().substring(3);
        		}
				
				// ===============================Checking for patient Registration==================
				if(pharHead.getPatientRefNo()==null && pharHead.getCustomerType()!=null && pharHead.getCustomerType().equals("retail")){
					/*EntityWithMessage cusEntity=jcoUtil.checkCustomerByReferenceNo(patId);
					if(cusEntity.getBillNo()!=null && !cusEntity.getBillNo().equalsIgnoreCase("")){
						pharHead.setPatientRefNo(pharHead.getPatientDetailsTbl().getPatientId());
					}else{
						String stCode="";
						if(pharHead.getPatientDetailsTbl().getMasterStateTbl()!=null){
							stCode=pharHead.getPatientDetailsTbl().getMasterStateTbl().getStateCode();
						}
						String message					=	jcoUtil.savePatientRFC(pharHead.getPatientDetailsTbl(),user,pharHead.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryCode(),pharHead.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc(),"IN","",pharHead.getPatientDetailsTbl().getMasterPatientcategoryTbl().getMsGlAccountSpTbl().getGlAccountSpId());
						if(message.equalsIgnoreCase("")){
							pharHead.setPatientRefNo(pharHead.getPatientDetailsTbl().getPatientId());
						}
					}*/
				}
				
				// ===============================Checking for Stock Reduction and payment==================
				if(((pharHead.getPatientRefNo()!=null && !pharHead.getPatientRefNo().equalsIgnoreCase("")) || pharHead.getCustomerType().equals("opd")) && (pharHead.getStockReductionNo()==null || pharHead.getInvoiceNo()==null || pharHead.getPaymentNo()==null || pharHead.getClearanceNo()==null)){
					ArrayList<PharmacyStockIssueItemTbl> itemList	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", pharHead.getStockIssueId());
					ArrayList stockList	=	null;
					if(itemList!=null){
						stockList		=	new ArrayList();
						for(PharmacyStockIssueItemTbl obj:itemList){
							DrugsVo bean	=	new DrugsVo();
							
							if(obj.getAmount()!=null){
								bean.setItemAmount(obj.getAmount());
							}
							bean.setMovementType("251");//for sale
							bean.setStorageLoc(pharHead.getMasterStoreTbl().getStoreCode());
							bean.setPlant(pharHead.getMasterLocationTbl().getLocationCode());
							if(obj.getMsMatServiceHeaderSpTbl()!=null){
								bean.setMaterialNo(obj.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
								bean.setMaterialDesc(obj.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(obj.getBatchNo()!=null && !obj.getBatchNo().equals("")){
								bean.setBatchNo(obj.getBatchNo());
							}
							if(obj.getExpDate()!=null){
								bean.setExpDate(sdf.format(obj.getExpDate()));
							}
							if(obj.getConfirmQuantity()!=null){
								bean.setQuantityOrdered(obj.getConfirmQuantity());
							}
							/*if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
								bean.setUom(request.getParameter("UOM"+i));
							}*/
							if(obj.getVatPer()!=null ){
								bean.setVatPer(obj.getVatPer().toString());
							}
							if(obj.getVatAmt()!=null){
								bean.setVatAmt(obj.getVatAmt().toString());
							}else{
								bean.setVatAmt("0");
							}
							if(obj.getDiscPer()!=null){
								bean.setDiscPer(obj.getDiscPer().toString());
							}
							if(obj.getDiscAmt()!=null){
								bean.setDiscAmt(obj.getDiscAmt().toString());
							}
							if(pharHead!=null && pharHead.getPatientDetailsTbl()!=null && pharHead.getPatientDetailsTbl().getPatientId()!=null && !pharHead.getPatientDetailsTbl().getPatientId().equals("")){
								bean.setPatientId(pharHead.getPatientDetailsTbl().getPatientId());
							}
							if(pharHead.getGeneratedDate()!=null && !pharHead.getGeneratedDate().equals("")){
								bean.setGeneratedDate(pharHead.getGeneratedDate());
							}
							if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("")){
								bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							}
							if(bean.getMaterialNo()!=null && !bean.getMaterialNo().equals("")){
								String pcenter			=	pharmacyDao.getProfitCenter(bean.getMaterialNo());
								if(pcenter!=null && !pcenter.equals("")){
									bean.setProfitCenter(pcenter);
								}
							}
							bean.setGeneratedBy(pharHead.getGeneratedBy());
							if(pharHead.getEpisodeDetailsTbl()!=null){
								bean.setEpisodeId(pharHead.getEpisodeDetailsTbl().getEpisodeId());
							}
							if(pharHead.getStockReductionRefNo()!=null){
								bean.setStockReductionRefNo(pharHead.getStockReductionRefNo());
							}
							stockList.add(bean);
						}//end of for loop
					}	
					String vatGlAccount			=	null;
					String retailGlAccount		=	null;
					String discountGlAccount	=	null;
					String roundOffGlAccount	=	null;
					if(pharHead.getCustomerType()!=null && pharHead.getCustomerType().equals("retail")){
						vatGlAccount		=	util.getPharmacyVATGLAccount();
						retailGlAccount		=	util.getPharmacyGLAccount();
						discountGlAccount	=	util.getPharmacyDiscGLAccount();
						roundOffGlAccount	=	util.getPropertyValueByPropertyFileAndPropertyName("glAccount.properties", "pharmacyRoundOffGlAccount");
					}else{
						vatGlAccount		=	util.getPharmacyVATGLAccount();;
						retailGlAccount		=	util.getOpPharmacyGLAccount();
						discountGlAccount	=	util.getPharmacyDiscGLAccount();
						roundOffGlAccount	=	util.getPropertyValueByPropertyFileAndPropertyName("glAccount.properties", "pharmacyRoundOffGlAccount");
					}
					
					// ===========================Reducing of material Stocks==============================
					if(pharHead.getStockReductionNo()==null){
						/*EntityWithMessage stockEntity=jcoUtil.checkStockReductionDocumentNoByReferenceNo(pharHead.getStockReductionRefNo());
						if(stockEntity.getBillNo()!=null && !stockEntity.getBillNo().equalsIgnoreCase("")){
							pharHead.setStockReductionNo(stockEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								String materialNo	=	jcoUtil.saveDrugsReduction(stockList);
								if(materialNo!=null && !materialNo.equals("")){
									pharHead.setStockReductionNo(materialNo);
								}
							}
						}*/	
					}//End of material reduction
					
					// ===========================Checking on invoice==============================
					if(pharHead.getInvoiceNo()==null){
						/*EntityWithMessage invEntity=jcoUtil.getSAPDocumentNoByReferenceNo(pharHead.getInvoiceRefNo());//Calling invoice no by invoice ref No
						if(invEntity.getBillNo()!=null && !invEntity.getBillNo().equalsIgnoreCase("") && !invEntity.getBillNo().equalsIgnoreCase("$")){
							pharHead.setInvoiceNo(invEntity.getBillNo());
							pdBean.setInvoiceSpNo(invEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								Double netAmount	=	0.0;
								Double totDiscAmnt	=	0.0;
								Double totVatAmnt	=	0.0;
								Double totAmount	=	0.0;
								String invoiceRefNo	=	"";
								if(pharHead.getTotalAmount()!=null){
									totAmount		=	pharHead.getTotalAmount();
								}
								if(pharHead.getNetAmt()!=null){
									netAmount		=	pharHead.getNetAmt();
								}
								if(pharHead.getDiscountAmount()!=null){
									totDiscAmnt		=	pharHead.getDiscountAmount();
								}
								if(pharHead.getVatAmount()!=null){
									totVatAmnt		=	pharHead.getVatAmount();
								}
								if(pharHead.getInvoiceRefNo()!=null){
									invoiceRefNo	=	pharHead.getInvoiceRefNo();
								}
								
								
								String invNo1	=	jcoUtil.savePharmacyInvoiceandPaymentForOPD(stockList,null,totAmount,netAmount,totDiscAmnt,totVatAmnt,"DR",retailGlAccount,discountGlAccount,vatGlAccount,roundOffGlAccount,invoiceRefNo);
								if(invNo1!=null && !invNo1.equals("$") && !invNo1.equals("$&")){
									String concatNumber[]	=	invNo1.split("&");
									if(concatNumber.length>0 && concatNumber[0]!=null && !concatNumber[0].equals("") && !concatNumber.equals("$") && !concatNumber.equals("$&")){
										pdBean.setInvoiceSpNo(concatNumber[0]);
										pharHead.setInvoiceNo(concatNumber[0]);
									}
								}
							}//end of if condition
						}*/
					}//end of invoice
					
					// ===========================Checking on payment No==============================
					if(pharHead.getPaymentNo()==null){
						/*EntityWithMessage invEntity=jcoUtil.getSAPDocumentNoByReferenceNo(pharHead.getPaymentRefNo());//Calling invoice no by invoice ref No
						if(invEntity.getBillNo()!=null && !invEntity.getBillNo().equalsIgnoreCase("") && !invEntity.getBillNo().equalsIgnoreCase("$")){
							pharHead.setPaymentNo(year+"_"+invEntity.getBillNo());
							pdBean.setBillSpNo(year+"_"+invEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								Double netAmount	=	0.0;
								Double totDiscAmnt	=	0.0;
								Double totVatAmnt	=	0.0;
								Double totAmount	=	0.0;
								String paymentRefNo	=	"";
								String billNo		=	null;
								String clearanceNo	=	null;
								
								if(pharHead.getTotalAmount()!=null){
									totAmount		=	pharHead.getTotalAmount();
								}
								if(pharHead.getNetAmt()!=null){
									netAmount		=	pharHead.getNetAmt();
								}
								if(pharHead.getDiscountAmount()!=null){
									totDiscAmnt		=	pharHead.getDiscountAmount();
								}
								if(pharHead.getVatAmount()!=null){
									totVatAmnt		=	pharHead.getVatAmount();
								}
								if(pharHead.getPaymentRefNo()!=null){
									paymentRefNo	=	pharHead.getPaymentRefNo();
								}
								
								if(pharHead.getPaymentDetailsTbl()!=null){
									mutliModePayList	=	(ArrayList<MultiModePaymentDetailsTbl>)batchSession.createQuery("from MultiModePaymentDetailsTbl where paymentDetailsTbl.receiptId='"+pharHead.getPaymentDetailsTbl().getReceiptId()+"' ").list();
								}
								
								if(mutliModePayList!=null && mutliModePayList.size()>0){
									ArrayList payModeAmtList	=	new ArrayList();
									Iterator it					=	mutliModePayList.iterator();
									while(it.hasNext()){
										multiBean	=	(MultiModePaymentDetailsTbl)it.next();
										PaymentInvoiceVO	paymentVO2				=	new PaymentInvoiceVO();
										paymentVO2.setAmountByPayMode(multiBean.getAmount());
										paymentVO2.setGlAccount(multiBean.getMasterPaymentModeTbl().getMsGlAccountSpTbl().getGlAccountSpId());
										payModeAmtList.add(paymentVO2);
									}
									String InvoiceNumber	=	jcoUtil.savePharmacyInvoiceandPaymentForOPD(stockList,payModeAmtList,totAmount,netAmount,totDiscAmnt,totVatAmnt,"DZ",retailGlAccount,discountGlAccount,vatGlAccount,roundOffGlAccount,paymentRefNo);
									if(InvoiceNumber!=null && !InvoiceNumber.equals("") && !InvoiceNumber.equals("$") && !InvoiceNumber.equals("$&")){
										String concatNo[]		=	InvoiceNumber.split("&");
										if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
											billNo			=	year+"_"+concatNo[0];
											pdBean.setBillSpNo(billNo);
											pharHead.setPaymentNo(billNo);
										}
										if(concatNo.length > 1 && concatNo[1]!=null && !concatNo[1].equals("") ){
											clearanceNo		=	year+"_"+concatNo[1];
											pdBean.setClearanceSpNo(clearanceNo);
											pharHead.setClearanceNo(clearanceNo);
										}
									}	
								}//end of multimode payment if condition
							}//end of if condition
						}*/
					}//end of payment no
					
					// ===========================Checking on payment No==============================
					if(pharHead.getClearanceNo()==null && pharHead.getInvoiceNo()!=null && pharHead.getPaymentNo()!=null){
						/*String clearanceNo	=	jcoUtil.getClearanceNumber(patId, "DA", resultdate, user.getMasterServiceEntityTbl().getServiceEntityCode(), pharHead.getInvoiceNo(), pharHead.getPaymentNo().substring(5));
						if(clearanceNo!=null && !clearanceNo.equalsIgnoreCase("") && !clearanceNo.equalsIgnoreCase("$")){
							pdBean.setClearanceSpNo(year+"_"+clearanceNo);
							pharHead.setClearanceNo(year+"_"+clearanceNo);
						}*/
					}
				}
				batchSession.update(pdBean);
				batchSession.update(pharHead);
			}//end of for loop
			batchSession.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e); 
			log.error(e);
		}finally{
			if(batchSession.isOpen()){
				batchSession.close();
			}
		}
		return parseFlag;
	}

	//For Retail/OPD Return Pharmacy
	public static boolean runBatchForRetailPharmacyReturnInteractionWithSAP(){
		boolean parseFlag 									= 	false;
		Session batchSession 								= 	HibernateUtil.getSessionFactory().openSession();
		try{
			batchSession.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 			=	new Date(System.currentTimeMillis());
			List<ReturnedServiceDrugsHeaderTbl> list			=	batchSession.createQuery("from ReturnedServiceDrugsHeaderTbl b where b.generatedDate>'02-SEP-2014' and (b.cancellationId is null or b.billSpNo is null or b.stockCancelRefNo is null ) order by returnedId asc ").list();
			//or b.clearanceSpNo is null 
			for(ReturnedServiceDrugsHeaderTbl retHead:list){
				UserProfilesTbl user					=	null;
				if(retHead.getGeneratedBy()!=null){
					String userBy[]=retHead.getGeneratedBy().split("-");
					user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
				}else{
					user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
				}
				
				String patId="";
        		if(retHead.getPatientDetailsTbl()!=null && retHead.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId()!=1009){
        			patId="00"+retHead.getPatientDetailsTbl().getPatientId().substring(2);
        		}else{
        			patId=retHead.getPatientDetailsTbl().getPatientId().substring(3);
        		}
				
				// ===============================Checking for Stock Reduction and payment==================
				if(retHead.getStockCancelNo()==null || retHead.getCancellationId()==null || retHead.getBillSpNo()==null || retHead.getClearanceSpNo()==null){
					ArrayList<RetServiceDrugsItemTbl> itemList	=	util.tableDetails("RetServiceDrugsItemTbl", "returnedServiceDrugsHeaderTbl.returnedId", retHead.getReturnedId());
					ArrayList stockList	=	null;
					if(itemList!=null){
						stockList		=	new ArrayList();
						for(RetServiceDrugsItemTbl obj:itemList){
							DrugsReturnVO drugsVO	=	new DrugsReturnVO();
							
							if(obj.getMsMatServiceHeaderSpTbl()!=null) {
								drugsVO.setMaterialDocumentId(obj.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
								drugsVO.setMaterialNo(obj.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
								drugsVO.setDrugsName(obj.getMsMatServiceHeaderSpTbl().getMaterialDesc());
								drugsVO.setMaterialDesc(obj.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							
							if(obj.getMasterLocationTbl()!=null && obj.getMasterLocationTbl().getLocationCode()!=null){
								drugsVO.setPlant(obj.getMasterLocationTbl().getLocationCode());
							}
							if(obj.getMasterStoreTbl()!=null && obj.getMasterStoreTbl().getStoreCode()!=null){
								drugsVO.setStorageLoc(obj.getMasterStoreTbl().getStoreCode());
							}
							if(obj.getBatchNo()!=null && !obj.getBatchNo().equals("")) {
								drugsVO.setBatchNo(obj.getBatchNo());
							}
							String costCenter	=	util.getCostCenter().trim();
							drugsVO.setCostCenter(costCenter);
							if(obj.getExpDate()!=null) {
								drugsVO.setExpDate(sdf.format(obj.getExpDate()));
							}
							if(obj.getUnitPrice()!=null) {
								drugsVO.setMrp(obj.getUnitPrice().doubleValue());
							} 
							if(obj.getConfirmedQty()!=null) {
								drugsVO.setOrderedQuantity(obj.getConfirmedQty());
								drugsVO.setQuantityOrdered(obj.getConfirmedQty());
							}
							if(obj.getReturnedQuantity()!=null) {
								drugsVO.setReturningQuantity(obj.getReturnedQuantity());
							}
							if(obj.getReturnAmount()!=null) {
								drugsVO.setPrice(obj.getReturnAmount());
							}
							if(obj.getDiscountAmount()!=null) {
								drugsVO.setDiscAmt(obj.getDiscountAmount().toString());
							}
							if(obj.getVatAmount()!=null) {
								drugsVO.setVatAmt(obj.getVatAmount().toString());
							}else{
								drugsVO.setVatAmt("0");
							}
							if(retHead.getTotalVatAmount()!=null){
								drugsVO.setTotlLineItemRetVatAmt(retHead.getTotalVatAmount());
							}else{
								drugsVO.setTotlLineItemRetVatAmt(0d);
							}
							if(retHead.getTotalAmount()!=null) {
								drugsVO.setItemTotalAmount(retHead.getTotalAmount());
							}
							if(retHead.getReturnedAmount()!=null) {
								drugsVO.setNetAmount(retHead.getReturnedAmount());
							}
							if(retHead.getTotalDiscountAmount()!=null) {
								drugsVO.setTotlLineItemRetDiscAmt(retHead.getTotalDiscountAmount());
							}
							
							if(retHead!=null && retHead.getPatientDetailsTbl()!=null && retHead.getPatientDetailsTbl().getPatientId()!=null && !retHead.getPatientDetailsTbl().getPatientId().equals("")){
								drugsVO.setPatientId(retHead.getPatientDetailsTbl().getPatientId());
							}
							
							if(retHead.getGeneratedDate()!=null && !retHead.getGeneratedDate().equals("")){
								drugsVO.setGeneratedDate(retHead.getGeneratedDate());
							}
							if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("")){
								drugsVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							}
							if(drugsVO.getMaterialNo()!=null && !drugsVO.getMaterialNo().equals("")){
								String pcenter			=	pharmacyDao.getProfitCenter(drugsVO.getMaterialNo());
								if(pcenter!=null && !pcenter.equals("")){
									drugsVO.setProfitCenter(pcenter);
								}
							}
							drugsVO.setGeneratedBy(retHead.getGeneratedBy());
							if(retHead.getEpisodeDetailsTbl()!=null){
								drugsVO.setEpisodeId(retHead.getEpisodeDetailsTbl().getEpisodeId());
							}
							drugsVO.setStockReductionRefNo(retHead.getStockCancelRefNo());
							stockList.add(drugsVO);
						}//end of for loop
					}	
					String vatGlAccount			=	null;
					String retailGlAccount		=	null;
					String discountGlAccount	=	null;
					String roundOffGlAccount	=	null;
					
					if(retHead!=null && retHead.getPharStockIssueHeaderTbl()!=null && retHead.getPharStockIssueHeaderTbl().getCustomerType()!=null && retHead.getPharStockIssueHeaderTbl().getCustomerType().equals("opd")){
						vatGlAccount		=	util.getPharmacyVATGLAccount();;
						retailGlAccount		=	util.getOpPharmacyGLAccount();
						discountGlAccount	=	util.getPharmacyDiscGLAccount();
						roundOffGlAccount	=	util.getPropertyValueByPropertyFileAndPropertyName("glAccount.properties", "pharmacyRoundOffGlAccount");
					}else{
						vatGlAccount		=	util.getPharmacyVATGLAccount();
						retailGlAccount		=	util.getPharmacyGLAccount();
						discountGlAccount	=	util.getPharmacyDiscGLAccount();
						roundOffGlAccount	=	util.getPropertyValueByPropertyFileAndPropertyName("glAccount.properties", "pharmacyRoundOffGlAccount");
					}
					
					// ===========================Reducing of material Stocks==============================
					if(retHead.getStockCancelNo()==null){
						/*EntityWithMessage stockEntity=jcoUtil.checkStockReductionDocumentNoByReferenceNo(retHead.getStockCancelRefNo());
						if(stockEntity.getBillNo()!=null && !stockEntity.getBillNo().equalsIgnoreCase("")){
							retHead.setStockCancelNo(stockEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								String materialNo	=	jcoUtil.saveDrugsStockReturn(stockList);
								if(materialNo!=null && !materialNo.equals("")){
									retHead.setStockCancelNo(materialNo);
								}
							}
						}*/	
					}//End of material reduction
					
					// ===========================Checking on invoice==============================
					if(retHead.getCancellationId()==null){
						/*EntityWithMessage invEntity=jcoUtil.getSAPDocumentNoByReferenceNo(retHead.getInvoiceRefNo());//Calling invoice no by invoice ref No
						if(invEntity.getBillNo()!=null && !invEntity.getBillNo().equalsIgnoreCase("") && !invEntity.getBillNo().equalsIgnoreCase("$")){
							retHead.setCancellationId(invEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								Double totLineItemDiscAmt	=	0.0;
								String invoiceRefNo	=	"";
								if(retHead.getTotalDiscountAmount()!=null){
									totLineItemDiscAmt		=	retHead.getTotalDiscountAmount();
								}
								if(retHead.getInvoiceRefNo()!=null){
									invoiceRefNo	=	retHead.getInvoiceRefNo();
								}
								
								String cancellationId	=	jcoUtil.saveDrugsStockReturnWithVat(stockList,null,totLineItemDiscAmt,"DG",retailGlAccount,discountGlAccount,vatGlAccount,roundOffGlAccount,invoiceRefNo);
								if(cancellationId!=null && !cancellationId.equals("")){
									String cancelId[]	=	cancellationId.split("&");
									if(cancelId.length>0 && cancelId[0]!=null && !cancelId[0].equalsIgnoreCase("") && !cancelId[0].equalsIgnoreCase("$")){
										retHead.setCancellationId(cancelId[0]);
									}
								}
							}//end of if condition
						}*/
					}//end of invoice
					
					// ===========================Checking on payment No==============================
					if(retHead.getBillSpNo()==null){
						/*EntityWithMessage invEntity=jcoUtil.getSAPDocumentNoByReferenceNo(retHead.getPaymentRefNo());//Calling invoice no by invoice ref No
						if(invEntity.getBillNo()!=null && !invEntity.getBillNo().equalsIgnoreCase("") && !invEntity.getBillNo().equalsIgnoreCase("$")){
							retHead.setBillSpNo(year+"_"+invEntity.getBillNo());
						}else{
							if(stockList!=null && stockList.size()>0){
								Double totLineItemDiscAmt	=	0.0;
								String paymentRefNo	=	"";
								if(retHead.getTotalDiscountAmount()!=null){
									totLineItemDiscAmt		=	retHead.getTotalDiscountAmount();
								}
								if(retHead.getPaymentRefNo()!=null){
									paymentRefNo			=	retHead.getPaymentRefNo();
								}
								Integer patPayGlAccCode		=	pharmacyDao.getGlAccountFromPaymentMode(1001);//for cash 
								String paymntNo				=	jcoUtil.saveDrugsStockReturnWithVat(stockList,null,totLineItemDiscAmt,"DZ",patPayGlAccCode.toString(),"0","0",roundOffGlAccount,paymentRefNo);
								if(paymntNo!=null && !paymntNo.equals("") && !paymntNo.equals("$&") && !paymntNo.equals("$")){
									String concatNo[]		=	paymntNo.split("&");
									if(concatNo.length>0 && concatNo[0]!=null && !concatNo[0].equals("")){
										String paymentRetNo	=	year+"_"+concatNo[0];
										retHead.setBillSpNo(paymentRetNo);
									}
									if(concatNo.length>1 && concatNo[1]!=null && !concatNo[1].equals("")){
										String clearanceRetNo	=	year+"_"+concatNo[1];
										retHead.setClearanceSpNo(clearanceRetNo);
									}
								}
							}//end of if condition
						}*/
					}//end of payment no
					
					// ===========================Checking on payment No==============================
					if(retHead.getClearanceSpNo()==null && retHead.getCancellationId()!=null && retHead.getBillSpNo()!=null){
						/*String clearanceNo	=	jcoUtil.getClearanceNumber(patId, "DA", resultdate, user.getMasterServiceEntityTbl().getServiceEntityCode(), retHead.getCancellationId(), retHead.getBillSpNo().substring(5));
						if(clearanceNo!=null && !clearanceNo.equalsIgnoreCase("") && !clearanceNo.equalsIgnoreCase("$")){
							retHead.setClearanceSpNo(year+"_"+clearanceNo);
						}*/
					}
				}
				batchSession.update(retHead);
			}//end of for loop
			batchSession.getTransaction().commit();
		}catch(Exception e){
			 util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			batchSession.close();
		}
		return parseFlag;
	}
	
	
	//sudhakar
	//ipd advance payment and incoming payment
	public static boolean runBatchProcessForIPDPayment(){
		boolean parseFlag 									= 	false;
		Session batchSession 								= 	HibernateUtil.getSessionFactory().openSession();
		PaymentDAO		dao		=	 new PaymentDAO();
		UserProfilesTbl	user	=	 new UserProfilesTbl();
		try{
			batchSession.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 			=	new Date(System.currentTimeMillis());
			ArrayList<PaymentDetailsTbl> payList	=	(ArrayList<PaymentDetailsTbl>)batchSession.createQuery("from PaymentDetailsTbl pay where (pay.paymentType='IPAR' or pay.paymentType='IPRC') and pay.billSpNo is null and pay.generatedDate>'02-SEP-2014'").list();
			//ArrayList<PaymentDetailsTbl> payList	=	(ArrayList<PaymentDetailsTbl>)batchSession.createQuery("from PaymentDetailsTbl pay where (pay.paymentType='IPAR' or pay.paymentType='IPRC') and pay.billSpNo is null ").list();
			for(PaymentDetailsTbl bean : payList){
				
				if(bean.getPaymentDzRefNo()!=null){
					/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(bean.getPaymentDzRefNo());
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						bean.setBillSpNo(year+"_"+payEntity.getBillNo());
						util.update(bean);
					}else{
						ArrayList	dzList	=	 new ArrayList();
						String paymentNo	=	"";
						String patientId	=	"";
						String episodeId	=	"";
						if(bean.getGeneratedBy()!=null){
							String userBy[]=bean.getGeneratedBy().split("-");
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
						}else{
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
						}
						Integer patCategoryId=0;
						if(bean.getPatientDetailsTbl()!=null){
							patientId	=	bean.getPatientDetailsTbl().getPatientId();
							patCategoryId	=	dao.getPatientCategory(patientId);
						}
						if(bean.getEpisodeDetailsTbl()!=null){
							episodeId	=	bean.getEpisodeDetailsTbl().getEpisodeId();
						}
						ArrayList<MultiModePaymentDetailsTbl> multiMode	=	(ArrayList<MultiModePaymentDetailsTbl>)batchSession.createQuery("from MultiModePaymentDetailsTbl mode where mode.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
						for(MultiModePaymentDetailsTbl modeBean:multiMode){
							PaymentInvoiceVO	paymentVO	=	new PaymentInvoiceVO();
							paymentVO.setPatientCategoryCode(patCategoryId);
							paymentVO.setPatientId(patientId);
							paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentVO.setGenerateDate(bean.getGeneratedTime());
							paymentVO.setPayingAmount(bean.getTotalAmount());
							paymentVO.setDisAmount(0.0);//discount is zero in dz
							paymentVO.setUniqueId(bean.getPaymentDzRefNo());
							paymentVO.setDisByService(0.0);
							//paymentVO2.setMaterialId(materialServiceId);
							paymentVO.setEpisodeId(episodeId);
							paymentVO.setUserName(bean.getGeneratedBy());
							int patPayGlAccCode	=	dao.getGlAccountFromPaymentMode(modeBean.getMasterPaymentModeTbl().getPaymentModeId()); 
							Double amt			=	modeBean.getAmount();
							paymentVO.setAmountByPayMode(amt);
							paymentVO.setGlAccount(patPayGlAccCode);
							dzList.add(paymentVO);
						}
						if(bean.getPaymentType().equals("IPAR")){
							paymentNo	=	jcoUtil.saveInPatientAdvancePaymentBillRFC(dzList,"DZ",0,0);
						}else if(bean.getPaymentType().equals("IPRC")){
							paymentNo	=	jcoUtil.saveInpatientIncomingPaymentRFC(dzList,"DZ","","0");
							//paymentNo	=	paymentNo.substring(0, 10);
						}
						if(paymentNo!=null && !paymentNo.equals("") &&  paymentNo.length()>=10){
							if(bean.getPaymentType().equals("IPRC")){
								paymentNo			=	paymentNo.substring(0, 10);
							}
							bean.setBillSpNo(year+"_"+paymentNo);
							util.update(bean);
						}
					}*/
				}
			}
			batchSession.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			batchSession.close();
		}
		return parseFlag;
	}
	
	public static boolean runBatchProcessForOPDPayment(){
		boolean parseFlag 			= 	false;
		Session batchSession 		= 	HibernateUtil.getSessionFactory().openSession();
		UserProfilesTbl		user	=  null;
		PaymentDAO			dao		=	new PaymentDAO();
		try{
			batchSession.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 		=	new Date(System.currentTimeMillis());
			ArrayList<PaymentDetailsTbl> payList	=	(ArrayList<PaymentDetailsTbl>)batchSession.createQuery("from PaymentDetailsTbl pay where (pay.paymentType='OPCS' or pay.paymentType='OPCR') and  (pay.invoiceSpNo is null or pay.billSpNo is null) and pay.generatedDate>'02-SEP-2014'").list();
			//ArrayList<PaymentDetailsTbl> payList	=	(ArrayList<PaymentDetailsTbl>)batchSession.createQuery("from PaymentDetailsTbl pay where (pay.paymentType='OPCS' or pay.paymentType='OPCR') and  (pay.invoiceSpNo is null or pay.billSpNo is null) ").list();
			//ArrayList<PaymentDetailsTbl> payList	=	(ArrayList<PaymentDetailsTbl>)batchSession.createQuery("from PaymentDetailsTbl pay where (pay.paymentType='OPCS' or pay.paymentType='OPCR') and pay.invoiceNo is null and (pay.invoiceSpNo is null or pay.billSpNo is null) ").list();
			for(PaymentDetailsTbl bean:payList){
				if(bean.getPaymentType().equals("OPCS")){//opd cash patients
					if(bean.getPaymentRefNo()!=null && (bean.getInvoiceSpNo()==null || bean.getInvoiceSpNo().equals(""))){//dr unique id
						/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(bean.getPaymentRefNo());
						if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
							bean.setInvoiceSpNo(year+"_"+payEntity.getBillNo());
							util.update(bean);
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").executeUpdate();
						}else{
							//dr hitting
							String paymentNo	=	"";
							String patientId	=	"";
							String episodeId	=	"";
							ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
							if(bean.getGeneratedBy()!=null){
								String userBy[]=bean.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							Integer patCategoryId=0;
							if(bean.getPatientDetailsTbl()!=null){
								patientId		=	bean.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(bean.getEpisodeDetailsTbl()!=null){
								episodeId	=	bean.getEpisodeDetailsTbl().getEpisodeId();
							}
							Double totalAmt		=	0.00;
							Double totalDisAmt	=	0.00;
							ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").list();
							for(EpisodeServiceRenderedTbl epSer:epSerList){
								PaymentInvoiceVO paymentVO	=	new PaymentInvoiceVO();
								Double disAmount	=	(Double)batchSession.createQuery("select nvl(sum(dis.discountAmount),0) from DiscountServiceDetailsTbl dis where dis.episodeServiceRenderedTbl.serviceRenderedId="+epSer.getServiceRenderedId()+"").uniqueResult();	
								paymentVO.setPatientId(patientId);
								paymentVO.setEpisodeId(episodeId);
								paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO.setGenerateDate(bean.getGeneratedTime());
								paymentVO.setUserName(bean.getGeneratedBy());
								paymentVO.setPatientCategoryCode(patCategoryId);
								paymentVO.setUniqueId(bean.getPaymentRefNo());
								paymentVO.setUnAuthAmount(0.00);//sum all authorized line items
								paymentVO.setDisAmount(0.00);
								String materialServiceId	=   "";
								if(epSer.getMsMatServiceHeaderSpTbl()!=null ){
									materialServiceId	=	epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								}
								String pcenter				=	dao.getProfitCenter(materialServiceId);
								String deptDesc				=	dao.getDepartmentDesc(materialServiceId);
								paymentVO.setProfitCenterByItem(pcenter);
								paymentVO.setDeptDesc(deptDesc);
								paymentVO.setItemAmount(epSer.getServicePrice()*epSer.getQuantity());
								if(disAmount!=null){
									paymentVO.setDisByService(disAmount);
									totalDisAmt	=	totalDisAmt	+	disAmount;
								}else{
									paymentVO.setDisByService(0.00);
								}
								paymentVO.setMaterialId(materialServiceId);
								totalAmt	=	totalAmt	+	(epSer.getServicePrice()*epSer.getQuantity());
								drList.add(paymentVO);
							}
							for(PaymentInvoiceVO vo:drList){
								vo.setUnAuthAmount(totalAmt);
								vo.setDisAmount(totalDisAmt);
							}
							String opdGlAccount			=	util.getOpCashGlAccount();
					 		String discountGlAccount	=	util.getOpDiscountGlAccount();
					 		String invoiceNo			=	"";
					 		String invNo				=	"";
					 		if(drList.size()>0){
					 			invoiceNo				=	jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(drList,"DR",opdGlAccount,discountGlAccount);
					 		}
					 		if(invoiceNo!=null && !invoiceNo.equals("")){
								String	concatNo[]		=	invoiceNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
									invNo			=	concatNo[0];
								}
							}
					 		if(invNo!=null && !invNo.equals("")){
					 			bean.setInvoiceSpNo(year+"_"+invNo);
					 			util.update(bean);
					 			batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+invNo+"' where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").executeUpdate();
					 		}
						}*/
					}
					if(bean.getPaymentDzRefNo()!=null && (bean.getBillSpNo()==null || bean.getBillSpNo().equals(""))){//dz unique id
						/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(bean.getPaymentDzRefNo());
						if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
							bean.setBillSpNo(year+"_"+payEntity.getBillNo());
							util.update(bean);
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.billSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.paymentDzRefNo='"+bean.getPaymentDzRefNo()+"'").executeUpdate();
						}else{
							ArrayList	dzList	=	 new ArrayList();
							String paymentNo	=	"";
							String patientId	=	"";
							String episodeId	=	"";
							if(bean.getGeneratedBy()!=null){
								String userBy[]=bean.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							Integer patCategoryId=0;
							if(bean.getPatientDetailsTbl()!=null){
								patientId	=	bean.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(bean.getEpisodeDetailsTbl()!=null){
								episodeId	=	bean.getEpisodeDetailsTbl().getEpisodeId();
							}
							ArrayList<MultiModePaymentDetailsTbl> multiMode	=	(ArrayList<MultiModePaymentDetailsTbl>)batchSession.createQuery("from MultiModePaymentDetailsTbl mode where mode.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
							for(MultiModePaymentDetailsTbl modeBean:multiMode){
								PaymentInvoiceVO	paymentVO	=	new PaymentInvoiceVO();
								paymentVO.setPatientCategoryCode(patCategoryId);
								paymentVO.setPatientId(patientId);
								paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO.setGenerateDate(bean.getGeneratedTime());
								paymentVO.setPayingAmount(bean.getTotalAmount());
								paymentVO.setDisAmount(0.0);//discount is zero in dz
								paymentVO.setUniqueId(bean.getPaymentDzRefNo());
								paymentVO.setDisByService(0.0);
								//paymentVO2.setMaterialId(materialServiceId);
								paymentVO.setEpisodeId(episodeId);
								paymentVO.setUserName(bean.getGeneratedBy());
								int patPayGlAccCode	=	dao.getGlAccountFromPaymentMode(modeBean.getMasterPaymentModeTbl().getPaymentModeId()); 
								Double amt			=	modeBean.getAmount();
								paymentVO.setAmountByPayMode(amt);
								paymentVO.setGlAccount(patPayGlAccCode);
								dzList.add(paymentVO);
							}
							if(dzList.size()>0){
								paymentNo	=	jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(dzList,"DZ","","0");
							}
							String billNo		=	"";
							String clearanceNo	=	"";
							if(paymentNo!=null && !paymentNo.equals("")){
								String	concatNo[]		=	paymentNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
									billNo			=	concatNo[0];
								}
								if(concatNo.length > 1 && concatNo[1]!=null && !concatNo[1].equals("") ){
									clearanceNo		=	concatNo[1];
								}
							}
							if(clearanceNo==null || clearanceNo.equals("")){
								String patId	=	"";
								if(patientId.contains("CH")){	
				        			patId	=	"00"+patientId.substring(2);
				        		}else{
				        			patId	=	patientId.substring(3);
				        		}
								String invoiceStr	= year+"_"+unAuthInvNo +"@"+ year+"_"+unAuthPayNo;
								unAuthClrNo	=	jcoUtil.corporatePatientsCleranceNumber(patId,user.getMasterServiceEntityTbl().getServiceEntityCode(),"DA",resultdate,invoiceStr);
							}
							if(billNo!=null && !billNo.equals("")){
								bean.setBillSpNo(year+"_"+billNo);
							}
							if(clearanceNo!=null && !clearanceNo.equals("")){
								bean.setClearanceSpNo(year+"_"+clearanceNo);
							}
							util.update(bean);
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.billSpNo='"+year+"_"+billNo+"' where ep.paymentDzRefNo='"+bean.getPaymentDzRefNo()+"'").executeUpdate();
						}*/
					}
				}else if(bean.getPaymentType().equals("OPCR")){//for corporate patients
					if(bean.getPaymentRefNo()!=null && (bean.getInvoiceSpNo()==null || bean.getInvoiceSpNo().equals(""))){//dr unique id
						/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(bean.getPaymentRefNo());
						if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
							bean.setInvoiceSpNo(year+"_"+payEntity.getBillNo());
							util.update(bean);
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").executeUpdate();
						}else{
							//dr hitting
							String paymentNo	=	"";
							String patientId	=	"";
							String episodeId	=	"";
							ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
							if(bean.getGeneratedBy()!=null){
								String userBy[]=bean.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							Integer patCategoryId=0;
							if(bean.getPatientDetailsTbl()!=null){
								patientId		=	bean.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(bean.getEpisodeDetailsTbl()!=null){
								episodeId	=	bean.getEpisodeDetailsTbl().getEpisodeId();
							}
							String payerId		=	(String)batchSession.createQuery("select c.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"'  and c.patientDetailsTbl.patientId='"+patientId+"' and  c.activePayer=1)").uniqueResult();
							Double totalAmt		=	0.00;
							Double totalDisAmt	=	0.00;
							ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").list();
							for(EpisodeServiceRenderedTbl epSer:epSerList){
								PaymentInvoiceVO paymentVO	=	new PaymentInvoiceVO();
								Double disAmount	=	(Double)batchSession.createQuery("select nvl(sum(dis.discountAmount),0) from DiscountServiceDetailsTbl dis where dis.episodeServiceRenderedTbl.serviceRenderedId="+epSer.getServiceRenderedId()+"").uniqueResult();	
								paymentVO.setPatientId(patientId);
								paymentVO.setEpisodeId(episodeId);
								//for corporate employees
								paymentVO.setCorporateId(payerId);
								paymentVO.setPaymentType("OPCR");
								
								paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO.setGenerateDate(bean.getGeneratedTime());
								paymentVO.setUserName(bean.getGeneratedBy());
								paymentVO.setPatientCategoryCode(patCategoryId);
								paymentVO.setUniqueId(bean.getPaymentRefNo());
								paymentVO.setUnAuthAmount(0.00);//sum all authorized line items
								paymentVO.setDisAmount(0.00);
								String materialServiceId	=   "";
								if(epSer.getMsMatServiceHeaderSpTbl()!=null ){
									materialServiceId	=	epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								}
								String pcenter				=	dao.getProfitCenter(materialServiceId);
								String deptDesc				=	dao.getDepartmentDesc(materialServiceId);
								paymentVO.setProfitCenterByItem(pcenter);
								paymentVO.setDeptDesc(deptDesc);
								paymentVO.setItemAmount(epSer.getServicePrice()*epSer.getQuantity());
								if(disAmount!=null){
									paymentVO.setDisByService(disAmount);
									totalDisAmt	=	totalDisAmt	+	disAmount;
								}else{
									paymentVO.setDisByService(0.00);
								}
								paymentVO.setMaterialId(materialServiceId);
								totalAmt	=	totalAmt	+	(epSer.getServicePrice()*epSer.getQuantity());
								drList.add(paymentVO);
							}
							for(PaymentInvoiceVO vo:drList){
								vo.setUnAuthAmount(totalAmt);
								vo.setDisAmount(totalDisAmt);
							}
							String opdGlAccount			=	util.getOpCreditGlAccount();
					 		String discountGlAccount	=	util.getOpDiscountGlAccount();
					 		String invoiceNo			=	"";
					 		String invNo				=	"";
					 		if(drList.size()>0){
					 			invoiceNo				=	jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(drList,"DR",opdGlAccount,discountGlAccount);
					 		}
					 		if(invoiceNo!=null && !invoiceNo.equals("")){
								String	concatNo[]		=	invoiceNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
									invNo			=	concatNo[0];
								}
							}
					 		if(invNo!=null && !invNo.equals("")){
					 			bean.setInvoiceSpNo(year+"_"+invNo);
					 			util.update(bean);
					 			batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+invNo+"' where ep.paymentDrRefNo='"+bean.getPaymentRefNo()+"'").executeUpdate();
					 		}
						}*/
					}
				}
			}
			
			//authorize invoices list
			//ArrayList<String> authList	=	(ArrayList<String>)batchSession.createQuery("select au.episodeServiceRenderedTbl.paymentDrRefNo from AuthorizeDetailsTbl au where au.episodeServiceRenderedTbl.paymentDrRefNo=au.authorizeHeaderTbl.authorizeRefNo and au.episodeServiceRenderedTbl.invoiceSpNo is null group by au.episodeServiceRenderedTbl.paymentDrRefNo").list();
			ArrayList<String> authList	=	(ArrayList<String>)batchSession.createQuery("select au.episodeServiceRenderedTbl.paymentDrRefNo from AuthorizeDetailsTbl au where au.episodeServiceRenderedTbl.paymentDrRefNo=au.authorizeHeaderTbl.authorizeRefNo and au.episodeServiceRenderedTbl.invoiceSpNo is null and au.authorizeHeaderTbl.authorizeDate>'02-SEP-2014' group by au.episodeServiceRenderedTbl.paymentDrRefNo").list();
			for(String authRef:authList){
				if(authRef!=null && !authRef.equals("")){
					/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(authRef);
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDrRefNo='"+authRef+"'").list();
						for(EpisodeServiceRenderedTbl epSer:epSerList){
							epSer.setInvoiceSpNo(year+"_"+payEntity.getBillNo());
							util.update(epSer);
						}
					}else{
						//dr hitting
						AuthorizeHeaderTbl authHeaderObj	=	(AuthorizeHeaderTbl)batchSession.createQuery("from AuthorizeHeaderTbl ah where ah.authorizeRefNo='"+authRef+"'").uniqueResult();
						String paymentNo	=	"";
						String patientId	=	"";
						String episodeId	=	"";
						ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
						if(authHeaderObj!=null && authHeaderObj.getAuthorizeBy()!=null){
							String userBy[]=authHeaderObj.getAuthorizeBy().split("-");
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
						}else{
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
						}
						Integer patCategoryId=0;
						if(authHeaderObj.getPatientDetailsTbl()!=null){
							patientId		=	authHeaderObj.getPatientDetailsTbl().getPatientId();
							patCategoryId	=	dao.getPatientCategory(patientId);
						}
						if(authHeaderObj.getEpisodeDetailsTbl()!=null){
							episodeId	=	authHeaderObj.getEpisodeDetailsTbl().getEpisodeId();
						}
						Double totalAmt		=	0.00;
						Double totalDisAmt	=	0.00;
						ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDrRefNo='"+authRef+"'").list();
						for(EpisodeServiceRenderedTbl epSer:epSerList){
							PaymentInvoiceVO paymentVO	=	new PaymentInvoiceVO();
							Double disAmount	=	(Double)batchSession.createQuery("select nvl(sum(dis.discountAmount),0) from DiscountServiceDetailsTbl dis where dis.episodeServiceRenderedTbl.serviceRenderedId="+epSer.getServiceRenderedId()+"").uniqueResult();	
							paymentVO.setPatientId(patientId);
							paymentVO.setEpisodeId(episodeId);
							paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentVO.setGenerateDate(authHeaderObj.getAuthorizeTime());
							paymentVO.setUserName(authHeaderObj.getAuthorizeBy());
							paymentVO.setPatientCategoryCode(patCategoryId);
							paymentVO.setUniqueId(authHeaderObj.getAuthorizeRefNo());
							paymentVO.setUnAuthAmount(0.00);//sum all authorized line items
							paymentVO.setDisAmount(0.00);
							String materialServiceId	=   "";
							if(epSer.getMsMatServiceHeaderSpTbl()!=null ){
								materialServiceId	=	epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							}
							String pcenter				=	dao.getProfitCenter(materialServiceId);
							String deptDesc				=	dao.getDepartmentDesc(materialServiceId);
							paymentVO.setProfitCenterByItem(pcenter);
							paymentVO.setDeptDesc(deptDesc);
							paymentVO.setItemAmount(epSer.getServicePrice()*epSer.getQuantity());
							if(disAmount!=null){
								paymentVO.setDisByService(disAmount);
								totalDisAmt	=	totalDisAmt	+	disAmount;
							}else{
								paymentVO.setDisByService(0.00);
							}
							paymentVO.setMaterialId(materialServiceId);
							totalAmt	=	totalAmt	+	(epSer.getServicePrice()*epSer.getQuantity());
							drList.add(paymentVO);
						}
						for(PaymentInvoiceVO vo:drList){
							vo.setUnAuthAmount(totalAmt);
							vo.setDisAmount(totalDisAmt);
						}
						String opdGlAccount			=	util.getOpCashGlAccount();
				 		String discountGlAccount	=	util.getOpDiscountGlAccount();
				 		String invoiceNo			=	"";
				 		String invNo				=	"";
				 		if(drList.size()>0){
				 			invoiceNo				=	jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(drList,"DR",opdGlAccount,discountGlAccount);
				 		}
				 		if(invoiceNo!=null && !invoiceNo.equals("")){
							String	concatNo[]		=	invoiceNo.split("&");
							if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
								invNo			=	concatNo[0];
							}
						}
				 		for(EpisodeServiceRenderedTbl epSer:epSerList){
							epSer.setInvoiceSpNo(year+"_"+invNo);
							util.update(epSer);
						}
					}*/
				}
			}
			batchSession.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			batchSession.close();
		}
		return parseFlag;
	}
	
	public static boolean runBatchProcessForIpdInvoice(){
		boolean parseFlag 			= 	false;
		Session batchSession 		= 	HibernateUtil.getSessionFactory().openSession();
		batchSession.beginTransaction();
		UserProfilesTbl		user	=  null;
		PaymentDAO			dao		=	new PaymentDAO();
		int year = Calendar.getInstance().get(Calendar.YEAR);
		try{
			//ipd self patients
			//ArrayList<String> invselfRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.paymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId not in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f) and ep.invoiceSpNo is null group by ep.paymentDrRefNo").list();
			ArrayList<String> invselfRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.paymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId not in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f where f.generatedDate>'02-SEP-2014') and ep.invoiceSpNo is null group by ep.paymentDrRefNo").list();
			for(String drRefNo:invselfRefList){
				if(drRefNo!=null && !drRefNo.equals("")){
					/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(drRefNo);
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.paymentDrRefNo='"+drRefNo+"'").executeUpdate();
					}else{	
						Double	totalAmount	=	0.00;
						Double	totalDisAmt	=	0.00;
						ArrayList<EpisodeServiceRenderedTbl> servList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl eps where eps.paymentDrRefNo='"+drRefNo+"'").list();
						for(EpisodeServiceRenderedTbl bean:servList){
							Double disAmtByService		=	0.0;
							if(bean.getServicePrice()>0){
								totalAmount	=	totalAmount	+ (bean.getServicePrice()*bean.getConfirmedQty());
							}
							if(bean.getDiscountHeaderTbl()!=null){
								disAmtByService		=	(Double)batchSession.createQuery("select nvl(d.discountAmount,0) from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+bean.getServiceRenderedId()+"'").uniqueResult();
								if(disAmtByService!=null){
									bean.setDisByService(disAmtByService);
									totalDisAmt	=	totalDisAmt	+ disAmtByService;
								}else{
									bean.setDisByService(0.00);
								}
							}else{
								bean.setDisByService(0.00);
							}
						}
						String patientId	=	"";
						String episodeId	=	"";
						Integer patCategoryId=0;
						FinancialDischargeTbl object	=	(FinancialDischargeTbl)batchSession.createQuery("from FinancialDischargeTbl f where f.financialDischargeId='"+drRefNo.split("DR")[0]+"'").uniqueResult();
						if(object!=null){
							if(object.getGeneratedBy()!=null){
								String userBy[]=object.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							if(object.getPatientDetailsTbl()!=null){
								patientId		=	object.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(object.getEpisodeDetailsTbl()!=null){
								episodeId	=	object.getEpisodeDetailsTbl().getEpisodeId();
							}
						}
						ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
						for(EpisodeServiceRenderedTbl ep:servList){
							PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
							PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
							double serviceprice	=	ep.getServicePrice();
							double quantity		=	ep.getConfirmedQty();
							double netprice		=	serviceprice*quantity;
							if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){//for bed charges
								paymentVO1.setPatientId(ep.getPatientDetailsTbl().getPatientId());
								paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO1.setGenerateDate(object.getGeneratedTime());
								paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
								paymentVO1.setDisAmount(totalDisAmt);
								paymentVO1.setPatientCategoryCode(patCategoryId);
								paymentVO1.setUniqueId(ep.getPaymentDrRefNo());
								paymentVO1.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
								paymentVO1.setUserName(object.getGeneratedBy());
								//table items
								String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								String pcenter		=	payDao.getProfitCenter(materialServiceId);
								String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
								paymentVO1.setProfitCenterByItem(pcenter);
								paymentVO1.setDeptDesc(deptDesc);
								if(ep.getLuxuryTaxAmount()!=null){
									paymentVO1.setItemAmount(netprice-ep.getLuxuryTaxAmount());//bed charges without luxury amount
								}else{
									paymentVO1.setItemAmount(netprice);//luxury tax zero
								}
								paymentVO1.setDisByService(ep.getDisByService());
								paymentVO1.setMaterialId(materialServiceId);
								drList.add(paymentVO1);
								
								//luxury tax
								if(ep.getLuxuryTaxAmount()!=null && ep.getLuxuryTaxAmount() > 0){
									paymentVO2.setPatientId(patientId);
									paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									paymentVO2.setGenerateDate(object.getGeneratedTime());
									paymentVO2.setUnAuthAmount(totalAmount);//sum all unauthorized line items
									paymentVO2.setDisAmount(totalDisAmt);
									paymentVO2.setPatientCategoryCode(patCategoryId);
									paymentVO2.setUniqueId(ep.getPaymentDrRefNo());
									paymentVO2.setEpisodeId(episodeId);
									paymentVO2.setUserName(object.getGeneratedBy());
									//table items
									String materialServiceId1	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
									String pcenter1		=	payDao.getProfitCenter(materialServiceId);
									String deptDesc1		=	payDao.getDepartmentDesc(materialServiceId);
									paymentVO2.setProfitCenterByItem(pcenter1);
									paymentVO2.setDeptDesc(deptDesc1);
									paymentVO2.setItemAmount(ep.getLuxuryTaxAmount());//luxury tax amount
									paymentVO2.setDisByService(0.00);//discount zero for luxury tax
									paymentVO2.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									paymentVO2.setMaterialId(materialServiceId);
									drList.add(paymentVO2);
								}
							}else{
								paymentVO1.setPatientId(patientId);
								paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO1.setGenerateDate(object.getGeneratedTime());
								paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
								paymentVO1.setDisAmount(totalDisAmt);
								paymentVO1.setPatientCategoryCode(patCategoryId);
								paymentVO1.setUniqueId(ep.getPaymentDrRefNo());
								paymentVO1.setEpisodeId(episodeId);
								paymentVO1.setUserName(object.getGeneratedBy());
								//table items
								String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								String pcenter		=	payDao.getProfitCenter(materialServiceId);
								String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
								paymentVO1.setProfitCenterByItem(pcenter);
								paymentVO1.setDeptDesc(deptDesc);
								paymentVO1.setItemAmount(netprice);
								paymentVO1.setDisByService(ep.getDisByService());
								paymentVO1.setMaterialId(materialServiceId);
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									paymentVO1.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
								}
								drList.add(paymentVO1);
							}
						}
						
						String ipdGlAccount			=	util.getIpdCashGlAccount();
						String discountGlAccount	=	util.getIpdDiscountGlAccount();
						String invoiceNo		=	"";
						if(drList.size()>0){
							invoiceNo	= jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(drList,"DR",ipdGlAccount,discountGlAccount);	
							if(invoiceNo!=null && invoiceNo.length()>=10){
								String	concatNo[]		=	invoiceNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("") && !concatNo[0].equals("$")){
									invoiceNo			=	concatNo[0];
								}
							}
						}
						for(EpisodeServiceRenderedTbl ep:servList){
							if(invoiceNo!=null && !invoiceNo.equals("")){
								ep.setInvoiceSpNo(year+"_"+invoiceNo);
								util.update(ep);
							}
						}
						if(invoiceNo!=null  && invoiceNo.length()>=10 ){
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+invoiceNo+"' where ep.paymentDrRefNo='"+drRefNo+"'").executeUpdate();
						}
					}*/
				}		
			}
			
			//ipd Corporate  patients-- self contribution
			//ArrayList<String> invSlefConRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.paymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f) and ep.invoiceSpNo is null  group by ep.paymentDrRefNo").list();
			ArrayList<String> invSlefConRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.paymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f where f.generatedDate>'02-SEP-2014') and ep.invoiceSpNo is null  group by ep.paymentDrRefNo").list();
			for(String drSelfCRefNo:invSlefConRefList){
				if(drSelfCRefNo!=null && !drSelfCRefNo.equals("")){
			/*		EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(drSelfCRefNo);
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.paymentDrRefNo='"+drSelfCRefNo+"'").executeUpdate();
					}else{
						Double	patConTotalAmount	=	0.00;
						Double	totalDisAmt	=	0.00;
						ArrayList<PatientPaymentApportionmentTbl> appList	=	(ArrayList<PatientPaymentApportionmentTbl>)batchSession.createQuery("from PatientPaymentApportionmentTbl app where app.episodeServiceRenderedTbl.paymentDrRefNo='"+drSelfCRefNo+"'").list();
						for(PatientPaymentApportionmentTbl app:appList){
							Double disAmtByService		=	0.0;
							if(app.getPatientContribution()>0){
								patConTotalAmount	=	patConTotalAmount	+ (app.getPatientContribution());
							}
							if(app.getEpisodeServiceRenderedTbl()!=null && app.getEpisodeServiceRenderedTbl().getDiscountHeaderTbl()!=null){
								disAmtByService		=	(Double)batchSession.createQuery("select nvl(d.discountAmount,0) from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+app.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"'").uniqueResult();
								if(disAmtByService!=null){
									app.setDiscountAmount(disAmtByService);
									totalDisAmt	=	totalDisAmt	+ disAmtByService;
								}else{
									app.setDiscountAmount(0.00);
								}
							}else{
								app.setDiscountAmount(0.00);
							}
						}
						
						String patientId	=	"";
						String episodeId	=	"";
						Integer patCategoryId	=	0;
						FinancialDischargeTbl object	=	(FinancialDischargeTbl)batchSession.createQuery("from FinancialDischargeTbl f where f.financialDischargeId='"+drSelfCRefNo.split("DR")[0]+"'").uniqueResult();
						if(object!=null){
							if(object.getGeneratedBy()!=null){
								String userBy[]=object.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							if(object.getPatientDetailsTbl()!=null){
								patientId		=	object.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(object.getEpisodeDetailsTbl()!=null){
								episodeId	=	object.getEpisodeDetailsTbl().getEpisodeId();
							}
						}
						ArrayList patientList	=	new ArrayList();
						PaymentInvoiceVO patientVO=null;
						PaymentInvoiceVO patientVO1=null;
						for(PatientPaymentApportionmentTbl pay:appList){
							String materialServiceId=	pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter		=	payDao.getProfitCenter(materialServiceId);
							String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
							//added for patient
							patientVO 	=	new PaymentInvoiceVO();
							patientVO1	=	new PaymentInvoiceVO();
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								Double netAmount	=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getConfirmedQty();
								Double percentage	=	(pay.getPatientContribution()/netAmount);
								Double patLuxuryAmt	=	0.00;
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
									 patLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage;
								}
								patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								patientVO.setGenerateDate(object.getGeneratedTime());
								patientVO.setUnAuthAmount(patConTotalAmount);//sum all unauthorized line items
								patientVO.setDisAmount(totalDisAmt);
								patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								patientVO.setUniqueId(object.getFinancialDischargeId()+"DR");
								patientVO.setEpisodeId(episodeId);
								patientVO.setUserName(object.getGeneratedBy());
								//table items
								patientVO.setProfitCenterByItem(pcenter);
								patientVO.setDeptDesc(deptDesc);
								patientVO.setItemAmount(pay.getPatientContribution() - patLuxuryAmt);//bed charges without luxury amount
								patientVO.setDisByService(pay.getDiscountAmount());
								patientVO.setMaterialId(materialServiceId);
								patientList.add(patientVO);
								//luxury tax
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
									patientVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
									patientVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									patientVO1.setUserName(object.getGeneratedBy());
									patientVO1.setUnAuthAmount(patConTotalAmount);//sum all unauthorized line items
									patientVO1.setDisAmount(totalDisAmt);
									patientVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
									patientVO1.setUniqueId(object.getFinancialDischargeId()+"DR");
									patientVO1.setEpisodeId(episodeId);
									patientVO1.setUserName(object.getGeneratedBy());
									//table items
									patientVO1.setProfitCenterByItem(pcenter);
									patientVO1.setDeptDesc(deptDesc);
									patientVO1.setDisByService(0.00);//discount zero for luxury tax
									patientVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									patientVO1.setItemAmount(patLuxuryAmt);//luxury tax amount for patient contribution
									patientVO1.setMaterialId(materialServiceId);
									patientList.add(patientVO1);
								}
							}else{
								Double discountByService	=	0.00;
								//discountByService	=	dao.getDiscountByService(pay.getEpisodeServiceRenderedTbl().getServiceRenderedId());
								patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								patientVO.setGenerateDate(object.getGeneratedTime());
								patientVO.setUnAuthAmount(patConTotalAmount);//sum all unauthorized line items
								patientVO.setDisAmount(totalDisAmt);
								patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								patientVO.setUniqueId(object.getFinancialDischargeId()+"DR");
								patientVO.setEpisodeId(episodeId);
								patientVO.setUserName(object.getGeneratedBy());
								//table items
								patientVO.setProfitCenterByItem(pcenter);
								patientVO.setDeptDesc(deptDesc);
								patientVO.setItemAmount(pay.getPatientContribution());
								patientVO.setDisByService(pay.getDiscountAmount());
								patientVO.setMaterialId(materialServiceId);
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									patientVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									patientVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									patientVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
									patientVO.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
								}
								patientList.add(patientVO);
							}
						}	
						
						String patienInvoiceNo="";
						String payerInvoiceNo="";
						String ipdGlAccount			=	util.getIpdCashGlAccount();
						String discountGlAccount	=	util.getIpdDiscountGlAccount();
						if(patientList.size()>0 && patConTotalAmount>0){
							String patInvoiceNo	= jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(patientList,"DR",ipdGlAccount,discountGlAccount);	
							if(patInvoiceNo!=null && patInvoiceNo.length()>=10){
								String	concatNo[]		=	patInvoiceNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("") && !concatNo[0].equals("$")){
									patienInvoiceNo			=	concatNo[0];
								}
							}
						}
						if(patienInvoiceNo!=null && patienInvoiceNo.length()>=10){
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.invoiceSpNo='"+year+"_"+patienInvoiceNo+"' where ep.paymentDrRefNo='"+drSelfCRefNo+"'").executeUpdate();
						}
					}*/
				}	
			}	
			
			//ipd Corporate  patients-- corporate contribution
			//ArrayList<String> invCorRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.payerPaymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f) and ep.payerInvoiceSpNo is null group by ep.payerPaymentDrRefNo").list();
			ArrayList<String> invCorRefList	=	(ArrayList<String>)batchSession.createQuery("select ep.payerPaymentDrRefNo from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId in (select pat.episodeDetailsTbl.episodeId from PatientPaymentApportionmentTbl pat) and ep.episodeDetailsTbl.episodeId in (select f.episodeDetailsTbl.episodeId from FinancialDischargeTbl f where f.generatedDate>'02-SEP-2014') and ep.payerInvoiceSpNo is null group by ep.payerPaymentDrRefNo").list();
			for(String drCorRefNo:invCorRefList){
				if(drCorRefNo!=null && !drCorRefNo.equals("")){
			/*		EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(drCorRefNo);
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.payerInvoiceSpNo='"+year+"_"+payEntity.getBillNo()+"' where ep.payerPaymentDrRefNo='"+drCorRefNo+"'").executeUpdate();
					}else{
						Double	corConTotalAmount	=	0.00;
						ArrayList<PatientPaymentApportionmentTbl> appList	=	(ArrayList<PatientPaymentApportionmentTbl>)batchSession.createQuery("from PatientPaymentApportionmentTbl app where app.episodeServiceRenderedTbl.payerPaymentDrRefNo='"+drCorRefNo+"'").list();
						for(PatientPaymentApportionmentTbl app:appList){
							Double disAmtByService		=	0.0;
							if(app.getTpa1Contribution()>0){
								corConTotalAmount	=	corConTotalAmount	+ (app.getTpa1Contribution());
							}
						}
						
						String patientId	=	"";
						String episodeId	=	"";
						Integer patCategoryId	=	0;
						FinancialDischargeTbl object	=	(FinancialDischargeTbl)batchSession.createQuery("from FinancialDischargeTbl f where f.financialDischargeId='"+drCorRefNo.split("PayerDR")[0]+"'").uniqueResult();
						if(object!=null){
							if(object.getGeneratedBy()!=null){
								String userBy[]=object.getGeneratedBy().split("-");
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
							}else{
								user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
							}
							if(object.getPatientDetailsTbl()!=null){
								patientId		=	object.getPatientDetailsTbl().getPatientId();
								patCategoryId	=	dao.getPatientCategory(patientId);
							}
							if(object.getEpisodeDetailsTbl()!=null){
								episodeId	=	object.getEpisodeDetailsTbl().getEpisodeId();
							}
						}
						
						ArrayList payerList	=	new ArrayList();
						PaymentInvoiceVO payerVO=null;
						PaymentInvoiceVO payerVO1=null;
						for(PatientPaymentApportionmentTbl pay:appList){
							payerVO=new PaymentInvoiceVO();
							payerVO1=new PaymentInvoiceVO();
							String materialServiceId=	pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter		=	payDao.getProfitCenter(materialServiceId);
							String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								Double netAmount1		=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getQuantity();
								Double percentage1		=	(pay.getTpa1Contribution()/netAmount1);
								Double payerLuxuryAmt	=	0.00;
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
									payerLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage1;
								}
								payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
								payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								payerVO.setGenerateDate(object.getGeneratedTime());
								payerVO.setUnAuthAmount(corConTotalAmount);//sum all unauthorized line items
								payerVO.setDisAmount(0.00);
								payerVO.setPaymentType("IPCR");
								payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								payerVO.setUniqueId(object.getFinancialDischargeId()+"PayerDR");
								payerVO.setEpisodeId(episodeId);
								payerVO.setUserName(object.getGeneratedBy());
								//table items
								payerVO.setProfitCenterByItem(pcenter);
								payerVO.setDeptDesc(deptDesc);
								payerVO.setItemAmount(pay.getTpa1Contribution() - payerLuxuryAmt);//bed charges without luxury amount
								payerVO.setDisByService(0.00);
								payerVO.setMaterialId(materialServiceId);
								payerList.add(payerVO);
								//luxury tax
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
									payerVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
									payerVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									payerVO1.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
									payerVO1.setGenerateDate(object.getGeneratedTime());
									payerVO1.setUnAuthAmount(corConTotalAmount);
									payerVO1.setDisAmount(0.00);
									payerVO1.setPaymentType("IPCR");
									payerVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
									payerVO1.setUniqueId(object.getFinancialDischargeId()+"PayerDR");
									payerVO1.setEpisodeId(episodeId);
									payerVO1.setUserName(object.getGeneratedBy());
									//table items
									payerVO1.setProfitCenterByItem(pcenter);
									payerVO1.setDeptDesc(deptDesc);
									payerVO1.setItemAmount(payerLuxuryAmt);//luxury tax amount
									payerVO1.setDisByService(0.00);//discount zero for luxury tax
									payerVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									payerVO1.setMaterialId(materialServiceId);
									payerList.add(payerVO1);
								}
							}else{
								payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
								payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								payerVO.setGenerateDate(object.getGeneratedDate());
								payerVO.setUnAuthAmount(corConTotalAmount);//sum all unauthorized line items
								payerVO.setDisAmount(0.00);
								payerVO.setPaymentType("IPCR");
								payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								payerVO.setUniqueId(object.getFinancialDischargeId()+"PayerDR");
								payerVO.setEpisodeId(episodeId);
								payerVO.setUserName(object.getGeneratedBy());
								//table items
								payerVO.setProfitCenterByItem(pcenter);
								payerVO.setDeptDesc(deptDesc);
								payerVO.setItemAmount(pay.getTpa1Contribution());
								payerVO.setDisByService(0.00);
								payerVO.setMaterialId(materialServiceId);
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									payerVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									payerVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									payerVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								payerList.add(payerVO);
							}
						}
						
						String payerInvoiceNo="";
						String ipdGlAccount			=	util.getIpdCashGlAccount();
						String discountGlAccount	=	util.getIpdDiscountGlAccount();
						if(payerList.size()>0 && corConTotalAmount>0){
							String payInvoiceNo	= jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(payerList,"DR",util.getIpdCreditGlAccount(),"");	
							if(payInvoiceNo!=null && payInvoiceNo.length()>=10){
								String	concatNo[]		=	payInvoiceNo.split("&");
								if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("") && !concatNo[0].equals("$")){
									payerInvoiceNo			=	concatNo[0];
								}
							}
						}
						if(payerInvoiceNo!=null && payerInvoiceNo.length()>=10){
							batchSession.createQuery("update EpisodeServiceRenderedTbl ep set ep.payerInvoiceSpNo='"+year+"_"+payerInvoiceNo+"' where ep.payerPaymentDrRefNo='"+drCorRefNo+"'").executeUpdate();
						}
					}*/
				}
			}	
			batchSession.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			batchSession.close();
		}
		return parseFlag;
	}
	
	
	public static boolean runBatchProcessForAuthorizePayment(){
		boolean parseFlag 			= 	false;
		Session batchSession 		= 	HibernateUtil.getSessionFactory().openSession();
		UserProfilesTbl		user	=  null;
		PaymentDAO			dao		=	new PaymentDAO();
		try{
			batchSession.beginTransaction();
			int year = Calendar.getInstance().get(Calendar.YEAR);
			Date resultdate 		=	new Date(System.currentTimeMillis());
			//authorize payment list
			ArrayList<String> authList	=	(ArrayList<String>)batchSession.createQuery("select e.paymentDzRefNo from EpisodeServiceRenderedTbl e where e.authorizeFlag='0' and e.billSpNo is null and "+util.getDateFunction()+"(e.generatedDate)='28-AUG-2014' group by e.paymentDzRefNo").list();
			for(String authRef:authList){
				if(authRef!=null && !authRef.equals("")){
					PaymentDetailsTbl bean	=	(PaymentDetailsTbl)batchSession.createQuery("from PaymentDetailsTbl pay where pay.paymentDzRefNo='"+authRef+"' ").uniqueResult();
					/*EntityWithMessage payEntity=jcoUtil.getSAPDocumentNoByReferenceNo(authRef);
					if(payEntity!=null && payEntity.getBillNo()!=null && !payEntity.getBillNo().equals("") && !payEntity.getBillNo().equals("$")){
						ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDzRefNo='"+authRef+"'").list();
						for(EpisodeServiceRenderedTbl epSer:epSerList){
					 		epSer.setBillSpNo(year+"_"+payEntity.getBillNo());
					    	util.update(epSer);
						}
						String patientId=bean.getPatientDetailsTbl().getPatientId();
						String patId	=	"";
						if(patientId.contains("CH")){	
							patId	=	"00"+patientId.substring(2);
						}else{
							patId	=	patientId.substring(3);
						}
						String clearanceNo="";
						String	companyCode		=	user.getMasterServiceEntityTbl().getServiceEntityCode();
						clearanceNo		=	jcoUtil.getClearanceNumber(patId,"DA",bean.getGeneratedDate(),companyCode,bean.getInvoiceSpNo().substring(5),payEntity.getBillNo());
						bean.setBillSpNo(year+"_"+payEntity.getBillNo());
						if(clearanceNo!=null && !clearanceNo.equals("")){
							bean.setClearanceSpNo(year+"_"+clearanceNo);
						}
						util.update(bean);
					}else{
						//dz hitting
						ArrayList	dzList	=	 new ArrayList();
						String paymentNo	=	"";
						String patientId	=	"";
						String episodeId	=	"";						
						if(bean.getGeneratedBy()!=null){
							String userBy[]=bean.getGeneratedBy().split("-");
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userName='"+userBy[0]+"' ").uniqueResult();
						}else{
							user=(UserProfilesTbl)batchSession.createQuery("from UserProfilesTbl where userId=1001").uniqueResult();
						}
						Integer patCategoryId=0;
						if(bean.getPatientDetailsTbl()!=null){
							patientId	=	bean.getPatientDetailsTbl().getPatientId();
							patCategoryId	=	dao.getPatientCategory(patientId);
						}
						if(bean.getEpisodeDetailsTbl()!=null){
							episodeId	=	bean.getEpisodeDetailsTbl().getEpisodeId();
						}
						ArrayList<MultiModePaymentDetailsTbl> multiMode	=	(ArrayList<MultiModePaymentDetailsTbl>)batchSession.createQuery("from MultiModePaymentDetailsTbl mode where mode.paymentDetailsTbl.receiptId='"+bean.getReceiptId()+"'").list();
						for(MultiModePaymentDetailsTbl modeBean:multiMode){
							PaymentInvoiceVO	paymentVO	=	new PaymentInvoiceVO();
							paymentVO.setPatientCategoryCode(patCategoryId);
							paymentVO.setPatientId(patientId);
							paymentVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
					    	paymentVO.setGenerateDate(bean.getGeneratedTime());
							paymentVO.setPayingAmount(bean.getTotalAmount());
							paymentVO.setDisAmount(0.0);//discount is zero in dz
							paymentVO.setUniqueId(bean.getPaymentDzRefNo());
							paymentVO.setDisByService(0.0);
							paymentVO2.setMaterialId(materialServiceId);
							paymentVO.setEpisodeId(episodeId);
							paymentVO.setUserName(bean.getGeneratedBy());
							int patPayGlAccCode	=	dao.getGlAccountFromPaymentMode(modeBean.getMasterPaymentModeTbl().getPaymentModeId()); 
							Double amt			=	modeBean.getAmount();
							paymentVO.setAmountByPayMode(amt);
							paymentVO.setGlAccount(patPayGlAccCode);
							dzList.add(paymentVO);
						}
						if(dzList.size()>0){
							paymentNo	=	jcoUtil.savePaymentByServiceWiseDiscountInvoiceRFC(dzList,"DZ","","0");
						}
						String billNo		=	"";
						String clearanceNo	=	"";
						if(paymentNo!=null && !paymentNo.equals("")){
							String	concatNo[]		=	paymentNo.split("&");
							if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
								billNo			=	concatNo[0];
							}
							if(concatNo.length > 1 && concatNo[1]!=null && !concatNo[1].equals("") ){
								clearanceNo		=	concatNo[1];
							}
						}
						if(billNo!=null && !billNo.equals("")){
							bean.setBillSpNo(year+"_"+billNo);
						}
						if(clearanceNo!=null && !clearanceNo.equals("")){
							bean.setClearanceSpNo(year+"_"+clearanceNo);
						}
						String authRefNo="";
						ArrayList<EpisodeServiceRenderedTbl> epSerList	=	(ArrayList<EpisodeServiceRenderedTbl>)batchSession.createQuery("from EpisodeServiceRenderedTbl ep where ep.paymentDzRefNo='"+authRef+"'").list();
						for(EpisodeServiceRenderedTbl epSer:epSerList){
							epSer.setBillSpNo(year+"_"+billNo);
							authRefNo=epSer.getPaymentDrRefNo();
						util.update(epSer);
						}
						bean.setPaymentRefNo(authRefNo);
						util.update(bean);
						
					}*/
				}
			}
	
			batchSession.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(batchSession.isOpen()){
				batchSession.close();
			}
		}
		return parseFlag;
	}
	
	//sudhakar
	
	final static ScheduledExecutorService scheduler =   Executors.newScheduledThreadPool(1);
	static ScheduledFuture<?> beeperHandle = null;
	public static void getTransactions(){	
		Runnable beeper = new Runnable() {
			public void run() {
				runBatchForRegistration();
				runBatchForIPRefund();
				runBatchForOPRefundWithSAP();
				runBatchForAuthorizedCancelledServices();
				runBatchForRetailPharmacyInteractionWithSAP();
				runBatchForRetailPharmacyReturnInteractionWithSAP();
				runBatchProcessForIPDPayment();
				runBatchProcessForOPDPayment();
				runBatchProcessForIpdInvoice();
				runBatchProcessForAuthorizePayment();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 12, 12, TimeUnit.HOURS);
	}
	public static void stopTransactions(){
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}
	
	/*public static void main(String[] args) throws Exception {
		runBatchForRegistration();
	}*/
}
