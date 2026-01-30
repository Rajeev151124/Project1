package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.administration.BookBedDAO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.LabResultTempTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})

public class IPAdmissionDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(IPAdmissionDAO.class);
	BookBedDAO bdao     			=   new BookBedDAO();

	  public ArrayList getPreviousEmgEncounterPaymentList(EpisodeDetailsTbl bean){
			ArrayList<Integer> list		=	null;
			Session session			=	HibernateUtil.getSessionFactory().openSession();		
			try{						
				session.beginTransaction();
				list			=	new ArrayList();
				List<String> encounterList = (ArrayList<String>)session.createQuery("select episodeId from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeType in ('emg') order by episodeId desc").setMaxResults(1).list();
				
				for(String ep:encounterList){
					list		=	(ArrayList<Integer>)session.createQuery("select serviceRenderedId from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+ep+"' and e.paymentFlag=0 and e.deleteFlag=1").list();
					
				}
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
		        	 session.close();
		         }
			}
			return list;
		}
	  public boolean checkAvailableEpisodeLatest(EpisodeDetailsTbl bean) {
			
			Long  episodeCunt	=	0l;
			boolean flag        =   false;
			Session session		=	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				if(bean.getEpisodeType().equalsIgnoreCase("rtd") ){
					  episodeCunt 		= 	(Long) session.createQuery("select count(*) from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeType='"+bean.getEpisodeType()+"' and  status ='open'").uniqueResult();
				}else if(bean.getEpisodeType().equalsIgnoreCase("opd")){
					episodeCunt 		= 	(Long) session.createQuery("select count(*) from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeType='"+bean.getEpisodeType()+"' and e.empDetailsTbl.employeeId='"+bean.getEmpDetailsTbl().getEmployeeId()+"'  and  status ='open'").uniqueResult();
				}else if(bean.getEpisodeType().equalsIgnoreCase("ipd") || bean.getEpisodeType().equalsIgnoreCase("dac") || bean.getEpisodeType().equalsIgnoreCase("emg")){
				  episodeCunt 		= 	(Long) session.createQuery("select count(*) from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeType in ('ipd','dac','emg') and  status ='open'").uniqueResult();
				}
				if(episodeCunt!=null && episodeCunt.intValue()==0){
					flag        =   true;
				}
				session.getTransaction().commit();
			} catch(Exception e){
				flag        =   false;
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.close();
				}
			}
			return flag;	
		}
	  public EmpDetailsTbl getPreviousEncounterDoctor(EpisodeDetailsTbl bean) {
			
			Session session = HibernateUtil.getSessionFactory().openSession();
			EmpDetailsTbl emp = null;
			EpisodeDetailsTbl episode = null;
			try {
				session.beginTransaction();
				episode =  (EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeId!='"+bean.getEpisodeId()+"' and e.empDetailsTbl.employeeId is not null and e.empDetailsTbl.employeeId!=2382 order by e.generatedTime desc ").setMaxResults(1).uniqueResult();
				if(episode!=null && episode.getEmpDetailsTbl()!=null){
					emp = episode.getEmpDetailsTbl();
					if(episode.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){
						emp.setMasterDepartmentTblByDeptId(episode.getEmpDetailsTbl().getMasterDepartmentTblByDeptId());
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				e.printStackTrace();
			}finally {
		         if(session.isOpen()){
		        	 session.close();
		         }
			}
			return emp;
		}
	  public String bookbedInEpisode(Integer bedId,String patientID,String payer,String payerTariff,String customerGrp,Long consultingDoctor,String epiId,HttpServletRequest request)throws IOException, ServletException {
			
			String bookingId 					= 	"";
			try{
				SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy =	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				int year = 	Calendar.getInstance().get(Calendar.YEAR);
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(new Date(System.currentTimeMillis()));
				cal.add(Calendar.DAY_OF_YEAR, 1);
				java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
				BookBedTbl bed 				= 	new BookBedTbl();
				TurnAroundNurseTbl	tn		=	new TurnAroundNurseTbl();		
				EpisodeDetailsTbl edt       =   new EpisodeDetailsTbl();
				PatientDetailsTbl pat 		= 	null;
				EmpDetailsTbl emp 			= 	null;
				MasterBedTbl mbt 			= 	null;
				MasterRateTypeTbl	mrt		=	null;
				String patId = "";
				Integer rateTypeId = 0;
				if(bedId!=null && bedId!=0){
					mbt = new MasterBedTbl();
					mbt.setBedId(bedId);
					MasterBedTbl mb=(MasterBedTbl)util.getObject("MasterBedTbl", "bedId", "",bedId, 0l);
					if(mb!=null){
						rateTypeId = mb.getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeId();
					}
				}
				String fromDate=sdf.format(new Date(System.currentTimeMillis()));
				String toDate=sdf.format(cal.getTime());
				boolean bedFlag = bdao.checkBedStatus(bedId);
				
				if(bedFlag){
					if((patientID)!=null && !patientID.equals("")){
						pat 	=	new PatientDetailsTbl();
						pat.setPatientId(patientID);
					}
					tn.setPatientDetailsTbl(pat);
					tn.setBedAssignedTime(genDate);
					tn.setStatus("Bed Assigned");
					bed.setPatientDetailsTbl(pat);
					if(fromDate!=null && !fromDate.equals("")){
						bed.setDateFrom(sdf.parse(fromDate));
					}
					if(toDate!=null && !toDate.equals("")){
						bed.setDateTo(sdf.parse(toDate));
					}
					if(epiId!=null && !epiId.equals("")){
						edt.setEpisodeId(epiId);
						bed.setEpisodeDetailsTbl(edt);
						tn.setEpisodeDetailsTbl(edt);
					}
					if(consultingDoctor!=null && consultingDoctor!=0l){
						emp = new EmpDetailsTbl();
						emp.setEmployeeId(consultingDoctor);
					}
					bed.setEmpDetailsTbl(emp);
					bed.setMasterBedTbl(mbt);
					if(request.getParameter("treatmentId")!=null && !request.getParameter("treatmentId").equals("")){
						bed.setCheckUnAvailability("0");
						mrt = new MasterRateTypeTbl();
						mrt.setRateTypeId(rateTypeId);
						bed.setMasterRateTypeTbl(mrt);
						
					}else{
						if(request.getParameter("checkUnAvailability")!=null && !request.getParameter("checkUnAvailability").equals("")){
							bed.setCheckUnAvailability("1");
							if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
								bed.setRemarks(request.getParameter("remarks"));
							}
							if(rateTypeId!=null && rateTypeId!=0){
								mrt = new MasterRateTypeTbl();
								mrt.setRateTypeId(rateTypeId);
								bed.setMasterRateTypeTbl(mrt);
							}
						}else{
							bed.setCheckUnAvailability("0");
							mrt = new MasterRateTypeTbl();
							mrt.setRateTypeId(rateTypeId);
							bed.setMasterRateTypeTbl(mrt);
						}
					}
					bed.setLineId(1);
					bed.setCancelFlag((byte)0);// for cancel bed
					bed.setGeneratedBy(genBy);
					bed.setGeneratedDate(genDate);
					bed.setGeneratedTime(genDate);
					boolean flag = bdao.checkingPatientID(fromDate,toDate,patId,"BookBedTbl");
					if(flag){
						request.setAttribute("status","For this patient bed is already booked in this range");
					}else{	
							util.save(tn);
							String id = util.getCurrentRunningNumber(1010,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							boolean saveflag = false;
							if(id!=null && !id.equals("")){
								bed.setTurnAroundNurseTbl(tn);
								bed.setBookingId(id);
								saveflag = util.save(bed);
								if(saveflag){
									util.updateCurrentRunningNumber(1010,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					    			request.setAttribute("status","Bed booked successfully with id:-"+id);
					    			request.setAttribute("bookingID",id);
					    			bdao.updateBedStatus(bedId,"B"); 
					    			BookBedTbl smsObj 	=	(BookBedTbl)util.getObject("BookBedTbl", "bookingId", id, 0, 0);
					    		
					    			if(smsObj!=null && smsObj.getPatientDetailsTbl()!=null && smsObj.getPatientDetailsTbl().getMobile()!=null){
					    			}
					    			if(smsObj!=null && smsObj.getGeneratedTime()!=null ){
					    			}
									if(smsObj!=null){
										if(smsObj.getPatientDetailsTbl()!=null && smsObj.getEmpDetailsTbl()!=null){
											String empName = "";
											String patientId= "";
											if(smsObj.getEmpDetailsTbl().getMasterTitleTbl()!=null){
												empName = smsObj.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
											}
											if(smsObj.getEmpDetailsTbl().getFirstName()!=null){
												empName = empName+" "+smsObj.getEmpDetailsTbl().getFirstName();
											}
											if(smsObj.getEmpDetailsTbl().getLastName()!=null){
												empName = empName+" "+smsObj.getEmpDetailsTbl().getLastName();
											}
											if(smsObj.getPatientDetailsTbl().getPatientId()!=null){
												patientId = patientId+" "+smsObj.getPatientDetailsTbl().getPatientId();
											}
												if(smsObj!=null && smsObj.getMasterBedTbl()!=null && smsObj.getMasterBedTbl().getNursingCategoryTbl()!=null && smsObj.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && smsObj.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null){
											}
										}
										
									}
								}else{
									request.setAttribute("status","Bed booking failed");
					    		}
							}	
					}
				}else{
					request.setAttribute("status","Bed is already booked by another person");
				}
			}catch(Exception e){
				log.error(e);
				request.setAttribute("status","Transaction Failed");
			}
			return bookingId;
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
	  public long getCurrentDayRunningNumberForConDoc(Long empId,String date,String episodeType){
			
			long currentNo			=	0;
			ArrayList list			=	new ArrayList();
			Session session  	=	HibernateUtil.getSessionFactory().openSession();	
			try{					
				session.beginTransaction();
				list				=	(ArrayList)session.createQuery("from TurnAroundConsTbl e where e.empDetailsTbl.employeeId="+empId+" and e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeType='"+episodeType+"' and "+util.getDateFunction()+"(e.generatedDate)='"+date+"'").list();
				if(list.size()>0){
					currentNo		=	list.size();
				}
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return currentNo;
		}
	  public PatientDetailsTbl getRTNumber(String pat) {
			
			PatientDetailsTbl	bean	=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();
			try {						
				session.beginTransaction();
				bean							=	(PatientDetailsTbl)session.createQuery("FROM PatientDetailsTbl p WHERE p.patientId='"+pat+"' ").uniqueResult();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return bean;
		}
	  public boolean updateBedDetails(String patId,String epiId,String bookId ) {
			
			boolean flag 						= 	false;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				String hqlQuery 				= 	"update BookBedTbl set episodeDetailsTbl.episodeId = '"+epiId+"' where patientDetailsTbl.patientId = '"+patId+"' and bookingId = '"+bookId+"'";
				Query queryobj 					=	session.createQuery(hqlQuery);
				int i 							=	queryobj.executeUpdate();
				session.getTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return flag;
		}
	  public ArrayList getErServicesForConvert(String erEpisodeId){
			ArrayList list 	=	null;
			Session session	=	null;
			session		=	HibernateUtil.getSessionFactory().openSession();
			try{			
				session.beginTransaction();
				list		=	(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl e where e.paymentFlag=0 and e.episodeDetailsTbl.episodeId='"+erEpisodeId+"'").list();		
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return list;
		}
	  public boolean updateLabWithNewEncounterId(EpisodeServiceRenderedTbl ep){
			boolean flag=false;
			Session session	=	null;
			session		=	HibernateUtil.getSessionFactory().openSession();
			try{			
				session.beginTransaction();
				List<LabSampleMcTbl> acklist=session.createQuery("from LabSampleMcTbl l where episodeServiceRenderedTbl.serviceRenderedId="+ep.getServiceRenderedId()+"").list();
				
				EpisodeDetailsTbl episode= null;
				for(LabSampleMcTbl lSam:acklist){
					episode	=	new EpisodeDetailsTbl();
					episode.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
					lSam.setEpisodeDetailsTbl(episode);
					session.update(lSam);
				}
				List<LabResultMcTbl> reslist=session.createQuery("from LabResultMcTbl l where episodeServiceRenderedTbl.serviceRenderedId="+ep.getServiceRenderedId()+"").list();
				
				for(LabResultMcTbl lres:reslist){
					episode	=	new EpisodeDetailsTbl();
					episode.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
					lres.setEpisodeDetailsTbl(episode);
					session.update(lres);
				}
				List<LabResultTempTbl> resTemplist=session.createQuery("from LabResultTempTbl l where serviceRenderedId="+ep.getServiceRenderedId()+"").list();
				
				for(LabResultTempTbl lresTemp:resTemplist){
					lresTemp.setEpisodeId(ep.getEpisodeDetailsTbl().getEpisodeId());
					session.update(lresTemp);
				}
				session.getTransaction().commit();
				flag=true;
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return flag;
		}
	  public boolean updateTurnAroundStatus(String patId,String epiId,String status,long tatId ) {
			
			boolean flag 						= 	false;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				String hqlQuery 				= 	"update TurnAroundNurseTbl t set t.status='"+status+"' where t.patientDetailsTbl.patientId = '"+patId+"' and t.tatNurseId = '"+tatId+"'";
				Query queryobj 					=	session.createQuery(hqlQuery);
				int i 							=	queryobj.executeUpdate();
				session.getTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return flag;
		}
	  public boolean updateStatWhileUpdate(int serviceRenId,byte priority){
			boolean flag		=	false;
			Session session		=	null;
			session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				session.createQuery("update EpisodeServiceRenderedTbl e set e.priority='"+priority+"' where e.serviceRenderedId="+serviceRenId+"").executeUpdate();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return flag;
		}
	  public ArrayList getAuthorisedDetails(Integer episodeServiceId) {
			
			ArrayList list = null;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				list							=	(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl ed WHERE ed.authorizeFlag='1' and ed.paymentFlag='1' and ed.servicePrice!=0 and ed.serviceRenderedId='"+episodeServiceId+"'" ).list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return list;
		}
	  public Double getDiscountAmt(Integer episodeServiceId) {
			
			Double discAmt = 0.00;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				discAmt					=	(Double)session.createQuery("select  d.discountAmount from DiscountServiceDetailsTbl d WHERE d.episodeServiceRenderedTbl.serviceRenderedId='"+episodeServiceId+"'" ).uniqueResult();
				if(discAmt!=null){
					
				}else{
					discAmt = 0.00;
				}
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return discAmt;
		}
	  public void updateServiceAsCancelled(int serviceRenderenderedId, String cancelReason,String cancelBy,Date genDate){
			EpisodeServiceRenderedTbl eps = (EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", serviceRenderenderedId, 0l);
			if(eps!=null){
				eps.setDeleteFlag((byte)0);
				eps.setCancelledByWhom(cancelBy);
				eps.setCancelledDate(genDate);
				eps.setCancelledRemarks(cancelReason);
				util.update(eps);
			}
		}
	  public boolean cancelServiceForHlthCheck(String patientId,String episodeId,String bomId,String refNo,String genBy) {
			
			boolean flag 						= 	false;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				String hqlQuery 				= 	"update EpisodeServiceRenderedTbl ed set ed.deleteFlag = '0',creditMemoRefNo='"+refNo+"',cancelledByWhom='"+genBy+"' where ed.patientDetailsTbl.patientId='"+patientId+"' and ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.matServiceHeaderSpTblForBOM.materialServiceSpId='"+bomId+"'";
				Query queryobj 					=	session.createQuery(hqlQuery);
				int i 							=	queryobj.executeUpdate();
				session.getTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return flag;
		}
	  public String printDoctorPrescription(EpisodeDetailsTbl pbean,HttpServletRequest request) {
			
			String	patientId	=	"";
			String	episodeId	=	"";
			String	patientName	=	"";
			String	age			=	"";
			String	gender		=	"";
			String	consultingDr=	"";
			String hlckDept="";
			String 	phone		=	"";
			String 	hsno		=	"";
			String	location	=	"";
			String	city		=	"";
			String	date		=	"";
			String	time		=	"";
			String referrelSource = "";
			String refSourceName = "";
			String doctorRegNo		="";
			String roomNo = "";
			String payerName ="";
				
			try{
				PatientDetailsTbl	pat		=	null;
				if(pbean.getPatientDetailsTbl()!=null){
					patientId		=		pbean.getPatientDetailsTbl().getPatientId();
				}
				if(pbean.getEpisodeId()!=null){
					episodeId		=		pbean.getEpisodeId();
				}
				EpisodePayerPlanTbl ept=(EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId", episodeId, "activePayer", "1");
			
				if(ept!=null){
					payerName=ept.getMsCustomerSpTbl().getName1();
				}
				pat							=	(PatientDetailsTbl)getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
				if (pat!=null){
					patientName		= util.getPatientFullName(pat);
					if(pat.getDob()!=null && !pat.getDob().equals("")){
						age				=		util.convertDatetoAge(pat.getDob().toString());
						if(age.length()>6){
							age = age.substring(0, 6);
						}
					}
					if(pat.getMasterGenderTbl().getGenderId()!=null && !pat.getMasterGenderTbl().getGenderId().equals("")){
						gender			=		pat.getMasterGenderTbl().getGenderDesc();
					}
					if(pat.getMobile()!=null && !pat.getMobile().equals("")){
						phone			=		pat.getMobile();
					}
					if(pat.getEmail()!=null && !pat.getEmail().equals("")){
					}
					if(pat.getCorrHsno()!=null && !pat.getCorrHsno().equals("")){
						hsno			=		pat.getCorrHsno()+", ";
					}
					if(pat.getCorrStreet()!=null && !pat.getCorrStreet().equals("")){
						location		=		pat.getCorrStreet()+", ";
					}
					if(pat.getCorrCity()!=null && !pat.getCorrCity().equals("")){
						city			=		pat.getCorrCity();
					}
					if(pat.getFatherName()!=null && !pat.getFatherName().equals("")){
					}	
					if(pat.getMaritalStatus()!=null && !pat.getMaritalStatus().equals("")){			
					}
					if(pat.getSpouseName()!=null && !pat.getSpouseName().equals("")){
					}
				}
				
				if(pbean.getMasterDepartmentTbl()!=null && pbean.getMasterDepartmentTbl().getDeptId()!=null){
					Integer deptId=pbean.getMasterDepartmentTbl().getDeptId();
					MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl", "deptId", "", deptId, 0l);
					if(mdt!=null){
						hlckDept=mdt.getDepartmentDesc();
					}
					
				}
				if(pbean.getEmpDetailsTbl()!=null){
					consultingDr	=		util.getDoctorFullName(pbean.getEmpDetailsTbl());
				}
	          
				if(pbean!=null && pbean.getEmpDetailsTbl()!=null && pbean.getEmpDetailsTbl().getEmpRegNum()!=null){
					doctorRegNo	=	pbean.getEmpDetailsTbl().getEmpRegNum();
				}
				if(pbean!=null && pbean.getEmpDetailsTbl()!=null && pbean.getEmpDetailsTbl().getRoomNumber()!=null){
					roomNo	=	pbean.getEmpDetailsTbl().getRoomNumber();
				}
				
				java.util.Date	resultDate 	=	new java.util.Date(System.currentTimeMillis());
				SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
				date				=		sdf.format(resultDate);
				time				=		sdf1.format(resultDate);
				
				com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
				String str 					=	 request.getRealPath("/")+"/Prints/Prescription"+pbean.getEpisodeId()+".pdf";

				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				
				String header="OUT PATIENT PRESCRIPTION";
				
				
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(pForm);
				
				document.add(new Paragraph("\n"));
				float[] widths={0.20f,0.05f,0.40f,0.20f,0.05f,0.5f};
				PdfPTable table = new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(100);
				PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell a5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				PdfPCell a3 =	new PdfPCell(new Paragraph("Episode Id " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell a6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell a4 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				a1.disableBorderSide(Rectangle.BOTTOM);a1.disableBorderSide(Rectangle.RIGHT);
				a5.disableBorderSide(Rectangle.BOTTOM);a5.disableBorderSide(Rectangle.RIGHT);a5.disableBorderSide(Rectangle.LEFT);
				a2.disableBorderSide(Rectangle.BOTTOM);a2.disableBorderSide(Rectangle.RIGHT);a2.disableBorderSide(Rectangle.LEFT);
				a3.disableBorderSide(Rectangle.BOTTOM);a3.disableBorderSide(Rectangle.RIGHT);a3.disableBorderSide(Rectangle.LEFT);
				a6.disableBorderSide(Rectangle.BOTTOM);a6.disableBorderSide(Rectangle.RIGHT);a6.disableBorderSide(Rectangle.LEFT);
				a4.disableBorderSide(Rectangle.BOTTOM);a4.disableBorderSide(Rectangle.LEFT);
				table.addCell(a1);table.addCell(a5);
				table.addCell(a2);
				table.addCell(a3);table.addCell(a6);
				table.addCell(a4);
				
				PdfPCell h1 =	new PdfPCell(new Paragraph("Age/Gender",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell h5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell h2 =	new PdfPCell(new  Paragraph(""+age+" / "+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell h3 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell h6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell h4 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				h1.disableBorderSide(Rectangle.TOP);h1.disableBorderSide(Rectangle.RIGHT);h1.disableBorderSide(Rectangle.BOTTOM);
				h5.disableBorderSide(Rectangle.BOX);
				h2.disableBorderSide(Rectangle.BOX);
				h3.disableBorderSide(Rectangle.BOX);
				h6.disableBorderSide(Rectangle.BOX);
				h4.disableBorderSide(Rectangle.TOP);h4.disableBorderSide(Rectangle.LEFT);h4.disableBorderSide(Rectangle.BOTTOM);
				table.addCell(h1);table.addCell(h5);
				table.addCell(h2);
				table.addCell(h3);table.addCell(h6);
				table.addCell(h4);
				
				
				PdfPCell b1 =	new PdfPCell(new  Paragraph("Date & Time  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell b5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell b2 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell b3 =	new PdfPCell(new  Paragraph("Category",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell b6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell b4 =	new PdfPCell(new  Paragraph(""+payerName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				b1.enableBorderSide(Rectangle.LEFT);b1.disableBorderSide(Rectangle.TOP);b1.disableBorderSide(Rectangle.RIGHT);b1.disableBorderSide(Rectangle.BOTTOM);
				b5.disableBorderSide(Rectangle.BOX);
				b2.disableBorderSide(Rectangle.BOX);
				b3.disableBorderSide(Rectangle.BOX);
				b6.disableBorderSide(Rectangle.BOX);
				b4.enableBorderSide(Rectangle.RIGHT);b4.disableBorderSide(Rectangle.TOP);b4.disableBorderSide(Rectangle.LEFT);b4.disableBorderSide(Rectangle.BOTTOM);
				table.addCell(b1);table.addCell(b5);
				table.addCell(b2);
				table.addCell(b3);table.addCell(b6);
				table.addCell(b4);
				
				PdfPCell f1 =	new PdfPCell(new Paragraph("Phone No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell f5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f2 =	new PdfPCell(new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f3 =	new PdfPCell(new  Paragraph("Address ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell f6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f4 =	new PdfPCell(new  Paragraph(""+hsno+""+location+""+city,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				f1.enableBorderSide(Rectangle.LEFT);f1.disableBorderSide(Rectangle.TOP);f1.disableBorderSide(Rectangle.RIGHT);f1.disableBorderSide(Rectangle.BOTTOM);
				f5.disableBorderSide(Rectangle.BOX);
				f2.disableBorderSide(Rectangle.BOX);
				f3.disableBorderSide(Rectangle.BOX);
				f6.disableBorderSide(Rectangle.BOX);
				f4.enableBorderSide(Rectangle.RIGHT);f4.disableBorderSide(Rectangle.TOP);f4.disableBorderSide(Rectangle.LEFT);f4.disableBorderSide(Rectangle.BOTTOM);
				
				table.addCell(f1);table.addCell(f5);
				table.addCell(f2);
				table.addCell(f3);table.addCell(f6);
				table.addCell(f4);
				
				
				PdfPCell c11 =	new PdfPCell(new  Paragraph("Consultant",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell c15 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell c12 =	new PdfPCell(new Paragraph(""+consultingDr.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell c13 =	new PdfPCell(new  Paragraph("Department ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell c16 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell c14 =	new PdfPCell(new  Paragraph(""+hlckDept.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				
				c11.enableBorderSide(Rectangle.LEFT);c11.disableBorderSide(Rectangle.TOP);c11.disableBorderSide(Rectangle.RIGHT);c11.disableBorderSide(Rectangle.BOTTOM);
				c15.disableBorderSide(Rectangle.BOX);
				c12.disableBorderSide(Rectangle.BOX);
				c13.disableBorderSide(Rectangle.BOX);
				c16.disableBorderSide(Rectangle.BOX);
				c14.enableBorderSide(Rectangle.RIGHT);c14.disableBorderSide(Rectangle.TOP);c14.disableBorderSide(Rectangle.LEFT);c14.disableBorderSide(Rectangle.BOTTOM);
				
				table.addCell(c11);table.addCell(c15);
				table.addCell(c12);
				table.addCell(c13);table.addCell(c16);
				table.addCell(c14);
				PdfPCell d12;
				PdfPCell d14;
				PdfPCell d11 =	new PdfPCell(new  Paragraph("RegNo.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell d15 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				if(doctorRegNo!=null && !doctorRegNo.equals("")){
					d12 =	new PdfPCell(new Paragraph(""+doctorRegNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				}
				else{
					d12 =	new PdfPCell(new Paragraph("N/A",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				}
				PdfPCell d13 =	new PdfPCell(new  Paragraph("Room No. ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell d16 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					d14 =	new PdfPCell(new  Paragraph(""+roomNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				d11.enableBorderSide(Rectangle.LEFT);d11.disableBorderSide(Rectangle.TOP);d11.disableBorderSide(Rectangle.RIGHT);d11.enableBorderSide(Rectangle.BOTTOM);
				d15.disableBorderSide(Rectangle.LEFT);d15.disableBorderSide(Rectangle.TOP);d15.disableBorderSide(Rectangle.RIGHT);d15.enableBorderSide(Rectangle.BOTTOM);
				d12.disableBorderSide(Rectangle.LEFT);d12.disableBorderSide(Rectangle.TOP);d12.disableBorderSide(Rectangle.RIGHT);d12.enableBorderSide(Rectangle.BOTTOM);
				d13.disableBorderSide(Rectangle.LEFT);d13.disableBorderSide(Rectangle.TOP);d13.disableBorderSide(Rectangle.RIGHT);d13.enableBorderSide(Rectangle.BOTTOM);
				d16.disableBorderSide(Rectangle.LEFT);d16.disableBorderSide(Rectangle.TOP);d16.disableBorderSide(Rectangle.RIGHT);d16.enableBorderSide(Rectangle.BOTTOM);
				d14.enableBorderSide(Rectangle.RIGHT);d14.disableBorderSide(Rectangle.TOP);d14.disableBorderSide(Rectangle.LEFT);d14.enableBorderSide(Rectangle.BOTTOM);
				
				table.addCell(d11);table.addCell(d15);
				table.addCell(d12);
				table.addCell(d13);table.addCell(d16);
				table.addCell(d14);
				 
				if(referrelSource!= null && !referrelSource.equals("")){
					PdfPCell f11 =	new PdfPCell(new Paragraph("Ref",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell f51 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell f21 =	new PdfPCell(new  Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell f31 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell f61 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					PdfPCell f41 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					
					f11.enableBorderSide(Rectangle.LEFT);f11.disableBorderSide(Rectangle.TOP);
					f11.disableBorderSide(Rectangle.RIGHT);f11.disableBorderSide(Rectangle.BOTTOM);
					f51.disableBorderSide(Rectangle.BOX);
					f21.disableBorderSide(Rectangle.BOX);
					f31.disableBorderSide(Rectangle.BOX);
					f61.disableBorderSide(Rectangle.BOX);
					f41.enableBorderSide(Rectangle.RIGHT);f41.disableBorderSide(Rectangle.TOP);
					f41.disableBorderSide(Rectangle.LEFT);f41.disableBorderSide(Rectangle.BOTTOM);
					
					table.addCell(f11);table.addCell(f51);
					table.addCell(f21);
					table.addCell(f31);table.addCell(f61);
					table.addCell(f41);
				}
				document.add(table);
				float[] widthss={0.75f};
				PdfPTable table2 = new PdfPTable(widthss);
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				
				document.add(table2);
				document.add(new Paragraph("\n")); 
						float[] widthsDR={0.80f,0.2f};
						PdfPTable table1 = new PdfPTable(widthsDR);
						table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table1.setWidthPercentage(100);
						PdfPCell  k2  =new PdfPCell(new Paragraph("CLINICAL NOTES",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k3  =new PdfPCell(new Paragraph("Investigation(s) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						k3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						table1.addCell(k2);
						table1.addCell(k3);
						
						for (int i=0;i<=3;i++) {
						PdfPCell  k4  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k5  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k6  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						
						PdfPCell  k7  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k8  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k9  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						
						PdfPCell  k10 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k11 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k12 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						
						PdfPCell  k13 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k14 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k15 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						
						PdfPCell  k16 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k18 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						PdfPCell  k19 =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
						
						k4.disableBorderSide(Rectangle.TOP);
						k4.disableBorderSide(Rectangle.BOTTOM);	
						k4.disableBorderSide(Rectangle.RIGHT);	
						
						k5.disableBorderSide(Rectangle.TOP);
						k5.disableBorderSide(Rectangle.BOTTOM);	
						k5.disableBorderSide(Rectangle.RIGHT);	
						
						k6.disableBorderSide(Rectangle.TOP);
						k6.disableBorderSide(Rectangle.BOTTOM);	
						k6.disableBorderSide(Rectangle.RIGHT);	
						
						k7.disableBorderSide(Rectangle.TOP);
						k7.disableBorderSide(Rectangle.BOTTOM);	
						k7.disableBorderSide(Rectangle.RIGHT);	
						
						k8.disableBorderSide(Rectangle.TOP);
						k8.disableBorderSide(Rectangle.BOTTOM);	
						k8.disableBorderSide(Rectangle.RIGHT);	
						
						k9.disableBorderSide(Rectangle.TOP);
						k9.disableBorderSide(Rectangle.BOTTOM);	
						k9.disableBorderSide(Rectangle.RIGHT);	
						
						k10.disableBorderSide(Rectangle.TOP);
						k10.disableBorderSide(Rectangle.BOTTOM);
						k10.disableBorderSide(Rectangle.RIGHT);	
						
						k12.disableBorderSide(Rectangle.TOP);
						k12.disableBorderSide(Rectangle.BOTTOM);
						k12.disableBorderSide(Rectangle.RIGHT);	
						
						k11.disableBorderSide(Rectangle.TOP);
						k11.disableBorderSide(Rectangle.BOTTOM);
						k11.disableBorderSide(Rectangle.RIGHT);	
						
						k13.disableBorderSide(Rectangle.TOP);
						k13.disableBorderSide(Rectangle.BOTTOM);
						k13.disableBorderSide(Rectangle.RIGHT);	
						
						k14.disableBorderSide(Rectangle.TOP);
						k14.disableBorderSide(Rectangle.BOTTOM);	
						k14.disableBorderSide(Rectangle.RIGHT);	
						
						k15.disableBorderSide(Rectangle.TOP);				
						k15.disableBorderSide(Rectangle.BOTTOM);	
						k15.disableBorderSide(Rectangle.RIGHT);	
						
						k16.disableBorderSide(Rectangle.TOP);
						k16.disableBorderSide(Rectangle.BOTTOM);
						k16.disableBorderSide(Rectangle.RIGHT);	
						k18.disableBorderSide(Rectangle.TOP);
						k18.disableBorderSide(Rectangle.BOTTOM);
						k18.disableBorderSide(Rectangle.RIGHT);
						
						k19.disableBorderSide(Rectangle.TOP);
						k19.disableBorderSide(Rectangle.BOTTOM);
						k19.disableBorderSide(Rectangle.RIGHT);	
						
						table1.addCell(k4);
						table1.addCell(k5);
						table1.addCell(k6);
						table1.addCell(k7);
						table1.addCell(k8);
						table1.addCell(k9);
						table1.addCell(k10);
						table1.addCell(k11);
						table1.addCell(k12);
						table1.addCell(k13);
						table1.addCell(k14);
						table1.addCell(k15);
						table1.addCell(k16);				
						table1.addCell(k18);
						table1.addCell(k19);
					}	
					document.add(table1);
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					float[] widthSign={0.80f,0.20f};
					PdfPTable table11 = new PdfPTable(widthSign);
					table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table11.setWidthPercentage(100);
					PdfPCell  sign1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  sign2  =new PdfPCell(new Paragraph("SIGNATURE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					sign1.disableBorderSide(Rectangle.BOX);
					sign2.disableBorderSide(Rectangle.BOX);
					table11.addCell(sign1);
					table11.addCell(sign2);
					document.add(table11);
					document.add(new Paragraph("Serial Nos. for Consultation might change due to Emergency condition of any patient/s.",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				document.close();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return pbean.getEpisodeId();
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
		public ArrayList getEpisodeTypeOpdDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0 and es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='opd'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeIpdDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0 and es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='ipd'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeEmgDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();
			try {						
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0 and es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='emg'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeDacDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0 and es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='dac'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeProcedureOrderServicesDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0  and es.msMatServiceHeaderSpTbl.mtposMara!='NORM'  and es.episodeDetailsTbl.episodeType='proc'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeHealthCheckOrderServicesDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0  and  es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='hlck'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeTypeInvestigationsOrderServicesDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();		
			try {				
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0  and es.msMatServiceHeaderSpTbl.mtposMara!='NORM'  and es.episodeDetailsTbl.episodeType='diag'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodeUploadsFile(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();
			try {						
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeDocumentsUploadTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.patientDetailsTbl.patientId = '"+pat+"'").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return orderList;
		}
		public ArrayList getEpisodePayerDetails(String pat ,String epId) {
			
			ArrayList payerList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();			
			try {					
				session.beginTransaction();
				payerList						=	(ArrayList)session.createQuery("FROM EpisodePayerPlanTbl ep WHERE ep.patientDetailsTbl.patientId='"+pat+"' AND ep.episodeDetailsTbl.episodeId='"+epId+"' order By episodePayerPlanId").list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return payerList;
		}
		public BookBedTbl getBedDetailsWithPatIdEpId(String patientId, String episodeId,String date) {
			
			BookBedTbl 	bookBed	=	null;
			List 		list	=	null;
			Session session  	=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				if(date!=null && !date.equals("")){
					list 		= 	session.createQuery("FROM BookBedTbl b WHERE '"+date+"' between "+util.getDateFunction()+"(b.dateFrom) and "+util.getDateFunction()+"(b.dateTo) and b.patientDetailsTbl.patientId = '"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' and b.episodeDetailsTbl.status='open'").list();	
				}else{
					list 		= 	session.createQuery("FROM BookBedTbl b WHERE  b.patientDetailsTbl.patientId = '"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' ").list();
				}
				if(list!=null && list.size()>0){
					Iterator it		=	list.iterator();
					while (it.hasNext()) {
						bookBed 	= 	(BookBedTbl)it.next();
					}	
				}
				
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return bookBed;
		}
		public EpisodeDetailsTbl getEpisodeDetails(String pat ,String epId) {
			
			EpisodeDetailsTbl	bean	=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();
			try {						
				session.beginTransaction();
				bean							=	(EpisodeDetailsTbl)session.createQuery("FROM EpisodeDetailsTbl ed WHERE ed.patientDetailsTbl.patientId='"+pat+"' AND ed.episodeId='"+epId+"' and ed.status='open' ORDER BY ed.episodeId desc").uniqueResult();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
			return bean;
		}
		public EntityWithPageCount searchEpisode(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int size									=	0;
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
				StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.middleName),concat(' ',e.patientDetailsTbl.lastName)),e.episodeId,e.episodeType,e.generatedDate,e.status,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.remarks from EpisodeDetailsTbl e where episodeType='ipd' and e.episodeType not in ('retail') ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("asc") ? "desc" : "asc";
						queryBuf.append(" order by e.generatedDate "+sortD+"");
						break;
					case 1:
						queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeId "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeType "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.status "+sortDirection+"");
						break;	
				}
				String query			=	queryBuf.toString();
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where episodeType='ipd'  and e.episodeType not in ('retail') ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList, size);
		}
		public void updateOpEpisodeOpID(String epiOpId) {
			
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				String hqlQuery 				= 	"update EpisodeDetailsTbl set opId = '"+epiOpId+"' where episodeId = '"+epiOpId+"'";
				Query queryobj 					=	session.createQuery(hqlQuery);
				queryobj.executeUpdate();
				session.getTransaction().commit();
				
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			}
		}
		
}