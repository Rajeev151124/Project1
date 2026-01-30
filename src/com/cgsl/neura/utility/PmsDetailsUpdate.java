package com.cgsl.neura.utility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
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
public class PmsDetailsUpdate {
	static Utility util										=	Utility.getInstance();
	static PMSDetailsDAO dao								=	new PMSDetailsDAO();
	static org.apache.log4j.Logger log								=	Logger.getLogger(PmsDetailsUpdate.class);
	public static boolean runBatchForPms(){
		boolean parseFlag 									= 	false;
		try{
			Session session 								= 	HibernateUtil.getSessionFactory().openSession();
			List<PmsDetailsTbl> list							=	null;
			PmsDetailsTbl pms = null;
			Calendar cal 			= 	Calendar.getInstance();
			
			try{
				session.beginTransaction();
				list							=	session.createQuery("from PmsDetailsTbl b where b.pmsStatus not in ('Cancel')").list();
				if(list!=null && list.size()>0){
					for (PmsDetailsTbl bean : list) {
						
						Date presentTime = cal.getTime();
						
						java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
						
						Date lastTime =bean.getPmsScheduleDate();
						Date lastTime1 =bean.getPmsScheduleDate();
						Date lastTime2 =bean.getPmsScheduleDate();
						Date lastTime3 =bean.getPmsScheduleDate();
						Date lastTime4 =bean.getPmsScheduleDate();
						Date lastTime5 =bean.getPmsScheduleDate();
						Date lastTime6 =bean.getPmsScheduleDate();
						String pmsSchedule=bean.getPmsSchedule();
						
						  Calendar call = Calendar.getInstance(); 
						    Integer hour = call.get(Calendar.HOUR_OF_DAY);
						    Integer min  = call.get(Calendar.MINUTE);
						    String hr=hour.toString()+":";
						    String mn=min.toString();
						    String time=hr.concat(mn);
						    
                            String desiredHour="9:0";
						
						if(lastTime!=null && !lastTime.equals(""))	{
							SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");

							String ptime = format.format(presentTime);
							String weekly="";
							String day="";
							String month="";
							String twoWeeks="";
							String querterly="";
							String hlfYearly="";
							String yearly="";
						if(pmsSchedule.equals("Weekly")){
						    Calendar c = Calendar.getInstance(); 
						    c.setTime(lastTime); 
						    c.add(Calendar.DAY_OF_WEEK, 7);
						    lastTime = c.getTime();
						      weekly = format.format(lastTime);
						}
						if(pmsSchedule.equals("Daily")){
						    Calendar c1 = Calendar.getInstance();
						    c1.setTime(lastTime1);
							c1.add(Calendar.DATE, 1);
							lastTime1=c1.getTime();
							 day = format.format(lastTime1);
						} 
						if(pmsSchedule.equals("15 Days")){
						    Calendar c2 = Calendar.getInstance();
						    c2.setTime(lastTime2);
						    c2.add(Calendar.DAY_OF_WEEK, 15);
						    lastTime2=c2.getTime();
						     twoWeeks=format.format(lastTime2);
						}
						if(pmsSchedule.equals("Monthly")){
							Calendar c3=Calendar.getInstance();
						    c3.setTime(lastTime3);
						    c3.add(Calendar.MONTH, 1);
						    lastTime3=c3.getTime();
						       month=format.format(lastTime3);
						}
						if(pmsSchedule.equals("Quarterly")){
						    Calendar c4=Calendar.getInstance();
						    c4.setTime(lastTime4);
						    c4.add(Calendar.MONTH, 3);
						    lastTime4=c4.getTime();
						     querterly=format.format(lastTime4);
						}
						if(pmsSchedule.equals("Half Yearly")){
						    Calendar c5=Calendar.getInstance();
						    c5.setTime(lastTime5);
						    c5.add(Calendar.MONTH, 6);
						    lastTime5=c5.getTime();
						     hlfYearly=format.format(lastTime5);
						}
						if(pmsSchedule.equals("Yearly")){
						    Calendar c6=Calendar.getInstance();
						    c6.setTime(lastTime6);
						    c6.add(Calendar.YEAR, 1);
						    lastTime6=c6.getTime();
						     yearly=format.format(lastTime6);
						}
						
				if(time.compareTo(desiredHour)==0){
						if(weekly.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(day.compareTo(ptime)==0){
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
								pms.setGeneratedDate(null);
								pms.setGeneratedDate(bean.getGeneratedDate());
								pms.setMaintainBy(bean.getMaintainBy());
								String mobileNumber="";
								String equpDesc=bean.getEquipmentDesc();
								String id=bean.getPmsId().toString();
								String dept="";
								PmsDetailsTbl pms1=(PmsDetailsTbl)util.getObject("PmsDetailsTbl", "pmsId",id, 0, 0l);
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(twoWeeks.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(month.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(querterly.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(hlfYearly.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
							}else if(yearly.compareTo(ptime)==0){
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
								if(pms!=null){
									dept=pms1.getMaintainBy();
								}
								MasterDepartmentTbl md1=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "departmentDesc",dept , 0, 0l);
								if(md1!=null){
									mobileNumber=md1.getMobileNumber();
								}
								boolean flag = util.save(pms);
								if(flag){
									String qry = "update PmsDetailsTbl a set a.pmsScheduleDate='"+util.getCurrentServerDate()+"' where a.pmsId='"+bean.getPmsId()+ "' ";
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
				runBatchForPms();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 5, 5, TimeUnit.SECONDS);  
	}
	public static void stopTransactions(){
		log.info("*************stopTransactions***************");
		log.info("-------Stopping the  Pms Services--------");
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}

}
