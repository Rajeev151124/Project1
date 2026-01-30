package com.cgsl.neura.utility;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.PmsDetailsTbl;
import com.cgsl.neura.complaintTrackingSystem.PMSDetailsDAO;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings("unchecked")
public class PmsSchedule {
	static Utility util										=	Utility.getInstance();
	static PMSDetailsDAO dao								=	new PMSDetailsDAO();
	static org.apache.log4j.Logger log								=	Logger.getLogger(PmsSchedule.class);
	public static boolean runBatchForPmsSchedule(){
		boolean parseFlag 									= 	false;
		try{
			Session session 								= 	HibernateUtil.getSessionFactory().openSession();
			List<PmsDetailsTbl> list							=	null;
			PmsDetailsTbl pms = null;
			
			try{
				session.beginTransaction();
				list							=	session.createQuery("from PmsDetailsTbl b where b.pmsStatus not in ('Cancel')").list();
				if(list!=null && list.size()>0){
					for (PmsDetailsTbl bean : list) {
						
						SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
						SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
						
						java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
						String scheduleDate=sdf.format(resultdate);
						
						String pmsStatus=bean.getPmsStatus();
						Date generatedDate=bean.getGeneratedDate();
						Date schedul=sdf1.parse(scheduleDate);
				
					 if(pmsStatus!=null && !pmsStatus.equals("") && pmsStatus.equals("Opened")){
									if(generatedDate!=null && !generatedDate.equals("") && generatedDate.compareTo(schedul)==0){
										pms = new PmsDetailsTbl();
										pms.setEquipmentCode(bean.getEquipmentCode());
										pms.setEquipmentDesc(bean.getEquipmentDesc());
										pms.setModel(bean.getModel());
										pms.setSerialNo(bean.getSerialNo());
										pms.setPmsSchedule(bean.getPmsSchedule());
										pms.setPmsRemarks(bean.getPmsRemarks());
										pms.setPmsStatus("Open");
										pms.setScheduleOpenDateTime(resultdate);
										pms.setManufacturer(bean.getManufacturer());
										pms.setDealer(bean.getDealer());
										pms.setPmsDate(resultdate);
										pms.setGeneratedDate(bean.getGeneratedDate());
										pms.setMaintainBy(bean.getMaintainBy());
										String mobileNumber="";
										String equpDesc=bean.getEquipmentDesc();
										String id=bean.getPmsId().toString();
										String dept="";
										PmsDetailsTbl pms1=(PmsDetailsTbl)util.getObject("PmsDetailsTbl", "pmsId",id, 0, 0l);
										if(pms1!=null){
											dept=pms1.getMaintainBy();
										}
										MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
										if(md1!=null){
											mobileNumber=md1.getMobileNumber();
										}
										boolean flag = util.save(pms);
										if(flag){
											String qry = "update PmsDetailsTbl a set a.pmsStatus='opened' where a.pmsId='"+bean.getPmsId()+ "' ";
			        						Query queryobj = session.createQuery(qry);
			        						queryobj.executeUpdate();
			        						try{
												String 	msg  =   "";
												
												msg  =   "Preventive Maintenance for the Equipment "+equpDesc+" has been scheduled today. Please attend. - BIACHRI";
												
												String tempId ="1407159870203436484";
				 								util.smsMethodWithTemplateId1(mobileNumber, msg, tempId);
												//util.smsMethod(mobileNumber, msg);
												}catch(Exception e){
													e.printStackTrace();
												}
										}
									}
								}
						}
					}
				
				session.getTransaction().commit();
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.clear();session.close();}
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
		log.info("*************getTransactions***************");
		log.info("-------Initializing the Pms Services--------");
		Runnable beeper = new Runnable() {
			public void run() {
				runBatchForPmsSchedule();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 1, 1, TimeUnit.MINUTES);
	}
	public static void stopTransactions(){
		log.info("*************stopTransactions***************");
		log.info("-------Stopping the  Pms Services--------");
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}

}
