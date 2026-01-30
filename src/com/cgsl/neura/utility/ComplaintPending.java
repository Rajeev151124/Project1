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

import com.cgsl.neura.bean.ComplaintRecordingTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.complaintTrackingSystem.ComplaintTrackingDAO;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings("unchecked")
public class ComplaintPending {
	static Utility util										=	Utility.getInstance();
	static ComplaintTrackingDAO dao								=	new ComplaintTrackingDAO();
	static org.apache.log4j.Logger log								=	Logger.getLogger(ComplaintPending.class);
	public static boolean runBatchForComplaintPending(){
		boolean parseFlag 									= 	false;
		try{
			Session session 								= 	HibernateUtil.getSessionFactory().openSession();
			List<ComplaintRecordingTbl> list							=	null;
			ComplaintRecordingTbl crt = null;
			Calendar cal 			= 	Calendar.getInstance();
			try{
				session.beginTransaction();
				list							=	session.createQuery("from ComplaintRecordingTbl b where (b.status='Pending' or b.status='Pending With Vendor') ").list();
				if(list!=null && list.size()>0){
					for (ComplaintRecordingTbl bean : list) {
						Date presentTime = cal.getTime();
					
						String status=bean.getStatus();
						
						Calendar call = Calendar.getInstance(); 
					    Integer hour = call.get(Calendar.HOUR_OF_DAY);
					    Integer min  = call.get(Calendar.MINUTE);
					    String hr=hour.toString()+":";
					    String mn=min.toString();
					    String time=hr.concat(mn);
					    
                        String desiredHour="9:0";
        				
                  	  SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");
          			  String ptime = format.format(presentTime);
          			  String month="";
          							
          if(time.compareTo(desiredHour)==0){	 
					if(status!=null && status.equals("Pending")){
							if(bean.getPendingFlag().equals("P")){  
								Date pendingDate=bean.getPendingDate();
							    Calendar c2 = Calendar.getInstance();
							    c2.setTime(pendingDate);
							    c2.add(Calendar.DATE, 30);
							    pendingDate=c2.getTime();
							     month=format.format(pendingDate);
							      
							if(month.compareTo(ptime)==0){
									    	 crt=new ComplaintRecordingTbl();
									    	 String complaintDesc=bean.getComplaintDesc();
												String cutCompDescString="";
												if(complaintDesc.length()>50){
													cutCompDescString = complaintDesc.substring(0, 50);	
													cutCompDescString=cutCompDescString+"....";
												}else{
													cutCompDescString=complaintDesc;
												}
											
									    	 Long complaintNo=bean.getComplaintNo();
									    	 String dept=bean.getFromDeptId().getDepartmentDesc();
									    	 String deptId=bean.getToDeptId().getDeptId().toString();
									    	 String mobileNumber="";
									          MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptId, 0, 0l);
									          if(mdt!=null){
									    	        mobileNumber=mdt.getMobileNumber();
									            }
									    	 try{
													String 	msg  =   "";
													//Template: Complaint {#var#} with Complaint no. {#var#} from {#var#} is pending for more than 30 days. Please attend immediately. - BIACHR
				                                    msg  =   "Complaint : "+" "+cutCompDescString+" "+" with Complaint no. "+" "+complaintNo+" "+" from "+" "+dept+" "+"is pending for more than 30 days. Please attend immediately. - BIACHR";
				                                    String tempId ="1407162158931772458";
					 								util.smsMethodWithTemplateId1(mobileNumber, msg, tempId);
													//util.smsMethod(mobileNumber, msg);
												    String qry = "update ComplaintRecordingTbl a set a.pendingFlag='Y' where a.complaintNo='"+bean.getComplaintNo()+ "' ";
						        					Query queryobj = session.createQuery(qry);
						        					queryobj.executeUpdate();
												}catch(Exception e){
														e.printStackTrace();
													}
							}
						}
					}
					else if(status!=null && status.equals("Pending With Vendor")){
								if(bean.getPendingVendorFlag().equals("P")){
								Date pendingVendorDate=bean.getPendingVendorDate();
							    Calendar c3 = Calendar.getInstance();
							    c3.setTime(pendingVendorDate);
							    c3.add(Calendar.DATE, 30);
							    pendingVendorDate=c3.getTime();
							     month=format.format(pendingVendorDate);
							    
						     
							     
							     if(month.compareTo(ptime)==0){
							    	 crt=new ComplaintRecordingTbl();
							    	 String complaintDesc=bean.getComplaintDesc();
							    	 String cutCompDescString="";
										if(complaintDesc.length()>50){
											cutCompDescString = complaintDesc.substring(0, 50);	
											cutCompDescString=cutCompDescString+"....";
										}else{
											cutCompDescString=complaintDesc;
										}
							    	 Long complaintNo=bean.getComplaintNo();
							    	 String dept=bean.getFromDeptId().getDepartmentDesc();
							    	 String deptId=bean.getToDeptId().getDeptId().toString();
							    	 String mobileNumber="";
							          MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", deptId, 0, 0l);
							          if(mdt!=null){
							    	        mobileNumber=mdt.getMobileNumber();
							            }
							            String qry = "update ComplaintRecordingTbl a set a.pendingVendorFlag='Y' where a.complaintNo='"+bean.getComplaintNo()+ "' ";
		        						Query queryobj = session.createQuery(qry);
		        						queryobj.executeUpdate();
							    	 try{
											String 	msg  =   "";
		                                    msg  =   "Complaint : "+" "+cutCompDescString+" "+" with Complaint no. "+" "+complaintNo+" "+" from "+" "+dept+" "+"is "+status+" for more than 30 days. Please attend immediately. - BIACHR";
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
		log.info("-------Initializing the Complaint Pending--------");
		Runnable beeper = new Runnable() {
			public void run() {
				runBatchForComplaintPending();
			}
		};
		beeperHandle =	scheduler.scheduleAtFixedRate(beeper, 1, 1, TimeUnit.MINUTES);  
	}
	public static void stopTransactions(){
		log.info("*************stopTransactions***************");
		log.info("-------Stopping the  Complaint Pending--------");
		scheduler.schedule(new Runnable() { public void run() { beeperHandle.cancel(true); } }, 0,TimeUnit.SECONDS);
	}

}
