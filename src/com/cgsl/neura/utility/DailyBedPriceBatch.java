package com.cgsl.neura.utility;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings("unchecked")
public class DailyBedPriceBatch {
	static Utility util										=	Utility.getInstance();
	static PaymentDAO payDao								=	new PaymentDAO();
	static org.apache.log4j.Logger log								=	Logger.getLogger(DailyBedPriceBatch.class);
	public static boolean runBatchForBedPrice(){
		boolean parseFlag 									= 	false;
		try{
			Session session 								= 	HibernateUtil.getSessionFactory().openSession();
			/*List<BookBedTbl> list							=	null;
			try{
				session.beginTransaction();
				//list							=	session.createQuery("from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeId not in (select f.episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl f where f.cancelFlag=0) order by b.bookingId desc").list();
				list							=	session.createQuery("from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeId not in (select f.episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl f where f.cancelFlag=0)").list();
				session.getTransaction().commit();
			} */
			List<BookBedTbl> list							=	null;
			try{
				session.beginTransaction();
				list							=	session.createQuery("from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.cancelFlag=0 and b.episodeDetailsTbl.episodeId not in (select f.episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl f where f.cancelFlag=0) order by b.bookingId desc").list();
				session.getTransaction().commit();
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			for(BookBedTbl b:list){
				//if(b.getPatientDetailsTbl().getPatientId().equals("CH14001744")){
					if(b.getEpisodeDetailsTbl()!=null){
						Calendar cal1								=	Calendar.getInstance();
						//cal1.setTime(b.getDateTo());
						cal1.setTime(b.getDateToDate());
						Calendar cal2								=	Calendar.getInstance();
						cal2.setTime(new Date(System.currentTimeMillis()));
						if(cal1.equals(cal2) || cal2.after(cal1)){
							Session session1 						= 	HibernateUtil.getSessionFactory().getCurrentSession();
							session1.beginTransaction();
							//List<EpisodeServiceRenderedTbl> epList	=	session1.createQuery("select count(ep.serviceRenderedId) from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+b.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' order by ep.generatedDate desc").setMaxResults(1).list();
							Long epList	=	(Long)session1.createQuery("select count(ep.serviceRenderedId) from EpisodeServiceRenderedTbl ep where ep.episodeDetailsTbl.episodeId='"+b.getEpisodeDetailsTbl().getEpisodeId()+"' and ep.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' ").uniqueResult();
							session1.getTransaction().commit();
							if(epList!=null && epList>0 && !b.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
								EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(b.getPatientDetailsTbl().getPatientId(),b.getEpisodeDetailsTbl().getEpisodeId());
								if(epPlan!=null && epPlan.getMsCustomerSpTblByTariff()!=null){
									byte isCommonServicesFeeApplicable = 0;
									if(epPlan.getMsCustomerSpTbl()!=null && epPlan.getMsCustomerSpTbl().getIsCommonServicesFeeApplicable()!=null){
										isCommonServicesFeeApplicable = epPlan.getMsCustomerSpTbl().getIsCommonServicesFeeApplicable();
									}
									double iterCat=0.00;
									if(epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null){
										iterCat=epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
									}
									else{
										iterCat=0.00;
									}
									ArrayList<MsServicePackRateTbl> msList=util.getPriceForBedService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), "BEDC000001", epPlan.getMsCustomerSpTbl().getCustomerSpCode(), epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(), "", epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat, epPlan.getMsCustomerSpTbl());
									for(MsServicePackRateTbl ep:msList){
											
										EpisodeServiceRenderedTbl ep1=new EpisodeServiceRenderedTbl();
										PatientServiceWiseGstTbl ep1Gst=new PatientServiceWiseGstTbl();
										ep1.setGeneratedDate(new Date(System.currentTimeMillis()));
										ep1.setGeneratedTime(new Date(System.currentTimeMillis()));
										ep1.setGeneratedBy("Auto System");
										ep1.setServiceAvail((byte)1);
										
										ep1Gst.setGeneratedDate(new Date(System.currentTimeMillis()));
										ep1Gst.setGeneratedTime(new Date(System.currentTimeMillis()));
										ep1Gst.setGeneratedBy("Auto System");
										
										ep1.setConfirmedQty(1);
										ep1.setQuantity(1);
										ep1.setDeleteFlag((byte)1);
										if(ep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
											ep1.setMasterDepartmentTbl(ep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
										}
										ep1.setMasterMaterialGroupSpTbl(ep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
										ep1.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
										ep1.setMsCustomerSpTbl(ep.getMsCustomerSpTbl());
										if(ep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && !ep.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU") && ep.getCharge()>4999
												&& !ep.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !ep.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
												!ep.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
											ep1.setServicePrice(ep.getCharge());
											ep1Gst.setCgstPercentage(ep.getCharge()*0.025);
											ep1Gst.setSgstPercentage(ep.getCharge()*0.025);
											
										}else{
											ep1Gst.setCgstPercentage(0d);
											ep1Gst.setSgstPercentage(0d);
											ep1.setServicePrice(ep.getCharge());
										}
										ep1.setServiceAlias(ep.getServicePackageAlias());
										ep1.setAuthorizeFlag((byte)0);
										ep1.setIsCompletelyPaid((byte)0);
										ep1.setProcessId(b.getEpisodeDetailsTbl().getEpisodeId());
										ep1.setPatientDetailsTbl(b.getPatientDetailsTbl());
										ep1.setEpisodeDetailsTbl(b.getEpisodeDetailsTbl());
										ep1.setMasterBedTbl(b.getMasterBedTbl());
										ep1.setServiceStatus((byte)0);
										ep1.setPaymentFlag((byte)0);
										ep1.setDiscountFlag((byte)0);
										ep1.setBomId(0);
										ep1.setCaptureFrom("Admission CheckList");
										ep1.setMsServicePackRateTbl(ep);
										ep1.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
										ep1.setRoomCharges(ep.getRoomCharges());
										ep1.setNursingCare(ep.getNursingCare());
										ep1.setMedicalSupportFacility(ep.getMedicalSupportFacility());
										ep1.setAddnlNursingCare(ep.getAddnlNursingCare());
										ep1.setAddnlMedicalSupportFacility(ep.getAddnlMedicalSupportFacility());
										ep1.setLuxuryTaxAmount(ep.getLuxuryTaxAmount());
										boolean flag					=	util.save(ep1);
										ep1Gst.setEpisodeServiceRenderedTbl(ep1);
										if(ep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116")){ 
											util.save(ep1Gst);
										}
										if(flag){
											if(!b.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
												Calendar calU				=	Calendar.getInstance();
												//calU.setTime(b.getDateTo());
												calU.setTime(b.getDateToDate());
												calU.add(Calendar.DAY_OF_YEAR, 1);
												b.setDateTo(calU.getTime());
												b.setDateToDate(calU.getTime());
												util.update(b);
											}else{
												Calendar calU				=	Calendar.getInstance();
												calU.setTime(b.getDateTo());
												calU.setTime(b.getDateToDate());
												calU.add(Calendar.HOUR_OF_DAY, 1);
												b.setDateTo(calU.getTime());
												b.setDateToDate(calU.getTime());
												util.update(b);
											}
											
											if(b.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd")){
												//ArrayList<MsServicePackRateTbl> dmList= util.getPriceForService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),"DMOC000001",epPlan.getMsCustomerSpTbl().getCustomerSpCode(),epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),"",epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat,epPlan.getMsCustomerSpTbl());
												//ICU COVID WARD COVID KIT
												if(epPlan!=null && epPlan.getMasterRateTypeTbl()!=null && epPlan.getMasterRateTypeTbl().getRateTypeCode()!=null && (epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("SUTE"))){
												ArrayList<MsServicePackRateTbl> covidKitCharge= util.getPriceForService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),"MAT20000046",epPlan.getMsCustomerSpTbl().getCustomerSpCode(),epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),"",epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat,epPlan.getMsCustomerSpTbl());
												if(covidKitCharge!=null && covidKitCharge.size()>0){
													for(MsServicePackRateTbl dep:covidKitCharge){
														EpisodeServiceRenderedTbl dp=new EpisodeServiceRenderedTbl();
														dp.setGeneratedDate(new Date(System.currentTimeMillis()));
														dp.setGeneratedTime(new Date(System.currentTimeMillis()));
														dp.setGeneratedBy("Auto System");
														dp.setServiceAvail((byte)1);
														dp.setConfirmedQty(1);
														dp.setQuantity(1);
														dp.setDeleteFlag((byte)1);
														if(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
															dp.setMasterDepartmentTbl(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
														}
														dp.setMasterMaterialGroupSpTbl(dep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
														dp.setMsMatServiceHeaderSpTbl(dep.getMsMatServiceHeaderSpTbl());
														dp.setMsCustomerSpTbl(dep.getMsCustomerSpTbl());
														dp.setServicePrice(dep.getCharge());
														dp.setServiceAlias(dep.getServicePackageAlias());
														dp.setAuthorizeFlag((byte)0);
														dp.setIsCompletelyPaid((byte)0);
														dp.setProcessId(b.getEpisodeDetailsTbl().getEpisodeId());
														dp.setPatientDetailsTbl(b.getPatientDetailsTbl());
														dp.setEpisodeDetailsTbl(b.getEpisodeDetailsTbl());
														dp.setServiceStatus((byte)0);
														dp.setPaymentFlag((byte)0);
														dp.setDiscountFlag((byte)0);
														dp.setBomId(0);
														dp.setCaptureFrom("Admission CheckList");
														dp.setMsServicePackRateTbl(dep);
														dp.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
														util.save(dp);
													}
												}
											}
												if(epPlan.getMasterRateTypeTbl().getRateTypeCode()!=null && (epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("SUTE") || epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU") || epPlan.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU NO COVID")) && isCommonServicesFeeApplicable==1){//ICU Patients only
													//ArrayList<MsServicePackRateTbl> dmList= util.getPriceForService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),"MAT000052",epPlan.getMsCustomerSpTbl().getCustomerSpCode(),epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),"",epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat,epPlan.getMsCustomerSpTbl());
													ArrayList<MsServicePackRateTbl> intvList= util.getPriceForService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),"INTV00001",epPlan.getMsCustomerSpTbl().getCustomerSpCode(),epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),"",epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat,epPlan.getMsCustomerSpTbl());
													if(intvList!=null && intvList.size()>0){
														for(MsServicePackRateTbl dep:intvList){
															EpisodeServiceRenderedTbl dp=new EpisodeServiceRenderedTbl();
															dp.setGeneratedDate(new Date(System.currentTimeMillis()));
															dp.setGeneratedTime(new Date(System.currentTimeMillis()));
															dp.setGeneratedBy("Auto System");
															dp.setServiceAvail((byte)1);
															dp.setConfirmedQty(1);
															dp.setQuantity(1);
															dp.setDeleteFlag((byte)1);
															if(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
																dp.setMasterDepartmentTbl(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
															}
															dp.setMasterMaterialGroupSpTbl(dep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
															dp.setMsMatServiceHeaderSpTbl(dep.getMsMatServiceHeaderSpTbl());
															dp.setMsCustomerSpTbl(dep.getMsCustomerSpTbl());
															dp.setServicePrice(dep.getCharge());
															dp.setServiceAlias(dep.getServicePackageAlias());
															dp.setAuthorizeFlag((byte)0);
															dp.setIsCompletelyPaid((byte)0);
															dp.setProcessId(b.getEpisodeDetailsTbl().getEpisodeId());
															dp.setPatientDetailsTbl(b.getPatientDetailsTbl());
															dp.setEpisodeDetailsTbl(b.getEpisodeDetailsTbl());
															dp.setServiceStatus((byte)0);
															dp.setPaymentFlag((byte)0);
															dp.setDiscountFlag((byte)0);
															dp.setBomId(0);
															dp.setCaptureFrom("Admission CheckList");
															dp.setMsServicePackRateTbl(dep);
															dp.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
															util.save(dp);
														}
													}
													ArrayList<MsServicePackRateTbl> electrodeList= util.getPriceForService(epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(),"FEES00055",epPlan.getMsCustomerSpTbl().getCustomerSpCode(),epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode(),"",epPlan.getMasterRateTypeTbl().getRateTypeId(),iterCat,epPlan.getMsCustomerSpTbl());
													if(electrodeList!=null && electrodeList.size()>0){
														for(MsServicePackRateTbl dep:electrodeList){
															EpisodeServiceRenderedTbl dp=new EpisodeServiceRenderedTbl();
															dp.setGeneratedDate(new Date(System.currentTimeMillis()));
															dp.setGeneratedTime(new Date(System.currentTimeMillis()));
															dp.setGeneratedBy("Auto System");
															dp.setServiceAvail((byte)1);
															dp.setConfirmedQty(1);
															dp.setQuantity(1);
															dp.setDeleteFlag((byte)1);
															if(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
																dp.setMasterDepartmentTbl(dep.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
															}
															dp.setMasterMaterialGroupSpTbl(dep.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
															dp.setMsMatServiceHeaderSpTbl(dep.getMsMatServiceHeaderSpTbl());
															dp.setMsCustomerSpTbl(dep.getMsCustomerSpTbl());
															dp.setServicePrice(dep.getCharge());
															dp.setServiceAlias(dep.getServicePackageAlias());
															dp.setAuthorizeFlag((byte)0);
															dp.setIsCompletelyPaid((byte)0);
															dp.setProcessId(b.getEpisodeDetailsTbl().getEpisodeId());
															dp.setPatientDetailsTbl(b.getPatientDetailsTbl());
															dp.setEpisodeDetailsTbl(b.getEpisodeDetailsTbl());
															dp.setServiceStatus((byte)0);
															dp.setPaymentFlag((byte)0);
															dp.setDiscountFlag((byte)0);
															dp.setBomId(0);
															dp.setCaptureFrom("Admission CheckList");
															dp.setMsServicePackRateTbl(dep);
															dp.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
															util.save(dp);
														}
													}
												}
											}//ipd
										}//bed charges auto posting true
									}
								}
							}else{
								if(b.getEpisodeDetailsTbl()!=null && b.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
									Calendar calU				=	Calendar.getInstance();
									calU.setTime(b.getDateTo());
									calU.add(Calendar.HOUR_OF_DAY, 1);
									b.setDateTo(calU.getTime());
									b.setDateToDate(calU.getTime());
									
									util.update(b);
								}
							}
						}
					}
				//}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return parseFlag;
	}
		
	
	final static ScheduledExecutorService scheduler =   Executors.newScheduledThreadPool(1);
	static ScheduledFuture<?> beeperHandle = null;
	public static void getTransactions(){	
		Runnable beeper = new Runnable() {
			public void run() {
				runBatchForBedPrice();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 10, 10, TimeUnit.MINUTES);
	}
	public static void stopTransactions(){
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}
	
	/*public static void main(String[] args) throws Exception {
		runBatchForBedPrice();
	}*/
}
