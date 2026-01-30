package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.cgsl.neura.bean.BirthRegistrationTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.EpisodeTagTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.LabResultTempTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEpisodeTimingsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.Stage1HeaderTbl;
import com.cgsl.neura.bean.Stage2HeaderTbl;
import com.cgsl.neura.bean.Stage3MaternalDetailsTbl;
import com.cgsl.neura.login.ExpiryDateCheck;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type","deprecation","static-access"})
public class EpisodeDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(EpisodeDAO.class);

	/**
	 * To Check Episode Available For Patient
	 * @param bean
	 * @return
	 */
	 String prefix = util.getPrefix();
	public ArrayList<EpisodeDetailsTbl> checkAvailableEpisode(EpisodeDetailsTbl bean) {
		
		ArrayList<EpisodeDetailsTbl> list 	= 	new ArrayList<EpisodeDetailsTbl>();
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String qry			=	"from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and status ='open'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<EpisodeDetailsTbl>) objqry.list();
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
			}else if(bean.getEpisodeType().equalsIgnoreCase("tc")){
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
	/**
	 * saving payer details
	 * @param payerList
	 */
	public void savePayer(ArrayList<EpisodePayerPlanTbl> payerList) {
		
		Iterator<EpisodePayerPlanTbl> it	=	payerList.iterator();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			while(it.hasNext()) {
				EpisodePayerPlanTbl epp		=	(EpisodePayerPlanTbl)it.next();
				session.save(epp);
				session.getTransaction().commit();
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
	}	

	/**
	 * getting service details 
	 * @param serID
	 * @return
	 */
	public ArrayList showServices(Integer serID) {
		
		ArrayList serList 					= 	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String hqlQuery 				= 	"from MasterCssdsetTbl where masterMaterialServiceHeaderTblByMaterialServiceId.materialServiceId="+serID+"";
			serList							=	(ArrayList)session.createQuery(hqlQuery).list();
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
		return serList;
	}
	/**
	 * @param epd
	 * @return current number
	 */ 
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
	/**
	 * getting service details 
	 * @param serID
	 * @return
	 */
	public ArrayList show_Services(Integer serID) {
		
		ArrayList serList 					= 	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String hqlQuery 				= 	"from MasterCssdsetTbl where masterMaterialServiceHeaderTblByMaterialServiceId.materialServiceId="+serID+"";
			serList							=	(ArrayList)session.createQuery(hqlQuery).list();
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
		return serList;
	}
	
	/**
	 * saving Service details
	 * @param serviceList
	 */
	public void saveServices(ArrayList<EpisodeServiceRenderedTbl> serviceList) {
		
		Iterator<EpisodeServiceRenderedTbl> it	=	serviceList.iterator();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			while(it.hasNext()) {
				EpisodeServiceRenderedTbl esr	=	(EpisodeServiceRenderedTbl)it.next();
				session.save(esr);
				session.getTransaction().commit();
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
	}
	
	/**
	 * to Update Bed Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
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
	
	/**
	 * getting Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchEpisode(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd-MMM-yyyy");
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" where e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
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
	
	/**
	 * getting Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchOpenEpisode(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e where e.status='open' ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" and e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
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
	
	/**
	 * getting OPD Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchOPDEpisode(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		boolean flag						=	true;	
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" where e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
				flag						=	false;
			}
			if(flag){
				qry							=	qry +" where e.episodeType = 'opd' and e.status='open' ";
			} else {
				qry							=	qry +" and e.episodeType = 'opd' and e.status='open' ";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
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
	
	/**
	 * getting IPD Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchEpisodeIPD(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e where e.episodeType != 'opd' and e.status ='open' ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" and e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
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
	/**
	 * getting IPD Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchPatientIPDOpenClose(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e where e.episodeType != 'opd'  ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" and e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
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
	/**
	 * getting Episode Details
	 * @param bean
	 * @return
	 */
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

	/**
	 * getting Episode Tag Details
	 * @param bean
	 * @return
	 */
	public EpisodeTagTbl getEpisodeTagDetails(String episodeId) {
		
		EpisodeTagTbl bean					=	new EpisodeTagTbl();
		Session session  				=	HibernateUtil.getSessionFactory().openSession();			
		try {			
			session.beginTransaction();
			bean							=	(EpisodeTagTbl)session.createQuery("FROM EpisodeTagTbl ed WHERE ed.episodeDetailsTbl.episodeId='"+episodeId+"'").uniqueResult();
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
	
	/**
	 * getting episode payer details
	 * @param bean
	 * @return
	 */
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

	/**
	 * getting episode Order details
	 * @param bean
	 * @return
	 */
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
	
	
	/**
	 * getting episode Order details
	 * @param bean
	 * @return
	 */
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
	
	/**
	 * getting episode Order details
	 * @param bean
	 * @return
	 */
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
	/**
	 * getting episode Order details
	 * @param bean
	 * @return
	 */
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
	/**
	 * getting episode Order details for Procedures
	 * @param bean
	 * @return
	 */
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
	
	/**
	 * getting episode Order details for Health Check
	 * @param bean
	 * @return
	 */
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
	
	/**
	 * getting episode Order details for Investigations
	 * @param bean
	 * @return
	 */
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
	
	/**
	 * getting episode Order details for Uploads
	 * @param bean
	 * @return
	 */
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
	/**
	 * getting episode Pharmacy details
	 * @param bean
	 * @return
	 */
	public ArrayList getEpisodePharmacyDetails(EpisodeDetailsTbl bean) {
		
		ArrayList pharmacyList				=	new ArrayList();
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try {				
			session.beginTransaction();
			pharmacyList					=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+bean.getEpisodeId()+"' and es.masterServiceMaterialGroupTbl.serviceMaterialGroupId = 1003 and es.deleteFlag>0 and es.bomId=0").list();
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
		return pharmacyList;
	}
	
	/**
	 * updating Payer details
	 * @param payerList
	 */
	public void updatePayer(ArrayList<EpisodePayerPlanTbl> payerList) {
		
		Iterator<EpisodePayerPlanTbl> it	=	payerList.iterator();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			while(it.hasNext()) {
				EpisodePayerPlanTbl epp		=	(EpisodePayerPlanTbl)it.next();	
				session.merge(epp);
				session.getTransaction().commit();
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
	}
	
	/**
	 * updating Service details
	 * @param serviceList
	 */
	public void updateServices(ArrayList<EpisodeServiceRenderedTbl> serviceList) {
		
		Iterator<EpisodeServiceRenderedTbl> it	=	serviceList.iterator();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			while(it.hasNext()) {
				EpisodeServiceRenderedTbl esr	=	(EpisodeServiceRenderedTbl)it.next();	
				session.merge(esr);
				session.getTransaction().commit();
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
	}
	/**
	 * updating Episode Closure Hour 
	 * @param hours
	 */
	public boolean closureHourConfig(int hours) {
		
		boolean flag 					= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			MasterEpisodeTimingsTbl met		=	new MasterEpisodeTimingsTbl();
			met.setEpisodeHours(hours);
			met.setEpisodeType("OP");
			met.setEpisodeTypeId(1002);	
			session.merge(met);
			session.getTransaction().commit();
			flag 							=	true;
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
	
	/**
	 * getting episode status
	 * @param episodeID
	 * @param radio
	 * @return
	 */
	public String opdEpisodeReOpen(String episodeId, String radio) {
		
		String status					=	"";
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {					
			session.beginTransaction();
			Long count 					=	(Long)session.createQuery("select count(*) from EpisodeDetailsTbl e where e.status='open' and e.patientDetailsTbl.patientId in (select m.patientDetailsTbl.patientId from EpisodeDetailsTbl m where m.episodeId ='"+episodeId+"') " ).uniqueResult();
			if(count!=null && count>0 && radio.equalsIgnoreCase("")){
				status						= 	"oneOpen";
			}else{
				Query queryobj 					=	session.createQuery("select status from EpisodeDetailsTbl where episodeId ='"+episodeId+"' and episodeType in ('opd','hlck','diag','emg','proc','tc')");
				Iterator it						=	queryobj.iterate();
				while (it.hasNext()) {
					status						=	(String)it.next();
				}
				if(status != null && status != "") {
					if((status.equalsIgnoreCase("close") && radio.equalsIgnoreCase("open"))) {
						Query queryobj1 		=	session.createQuery("update EpisodeDetailsTbl set status ='"+radio+"' where episodeId ='"+episodeId+"'");
						queryobj1.executeUpdate();
						status 					=	"update";
					} else if((status.equalsIgnoreCase("open") && radio.equalsIgnoreCase("close"))) {
						String hqlQuery2 		= 	"update EpisodeDetailsTbl e set e.status='"+radio+"' where episodeType in ('opd','hlck','diag','emg','proc','tc') and e.episodeId='"+episodeId+"'";
						Query queryobj2 		=	session.createQuery(hqlQuery2);
						int i 					=	queryobj2.executeUpdate();
						if(i>0){
							status 				=	"nowClose";
						} else {
							status 				=	"nowNotClose";
						}					
					} else if(status.equalsIgnoreCase("close") && radio.equalsIgnoreCase("close")){
						status					=	"close";
					} else {		 // status & radio both are Open
						status					=	"open";
					}
				} else {
					status						= 	"notExist";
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
		}		return status;
	}
	
	/**
	 * To Close Episodes greater then episode hour config
	 * @return
	 */
	public boolean opdEpisodeClosure() {
		
		String date					=	util.getCurrentServerDate();		
		String currHour				=	util.getCurrentServerTime().substring(0, 2);
		
		Integer	hourDiff			=	util.getClosureHour();
		boolean flag						=	false;
		Session session					=	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				=	"update EpisodeDetailsTbl e set e.status='close' where episodeType in ('opd','hlck','diag','emg','proc') and "+ util.getDateFunction() +"(e.generatedDate)<'"+date+"' and e.episodeId not in (select es.episodeDetailsTbl.episodeId from EpisodeServiceRenderedTbl es where es.serviceAvail=0 and es.deleteFlag=0)" ;
			Query queryobj					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			//For Sql
			//For Oracle
			String hqlQuery1 				=	"update EpisodeDetailsTbl e set e.status='close' where episodeType in ('opd','hlck','diag','emg','proc') and "+util.getDateFunction()+"(e.generatedDate)='"+date+"' and (("+currHour+" - extract(HOUR FROM e.generatedTime)) > "+hourDiff+") and e.episodeId not in (select es.episodeDetailsTbl.episodeId from EpisodeServiceRenderedTbl es where es.serviceAvail=0 and es.deleteFlag=0)";
			
			Query queryobj1					=	session.createQuery(hqlQuery1);
			int j 							=	queryobj1.executeUpdate();
			session.getTransaction().commit();
			if(i>0 || j>0) {
				flag						=	true;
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
	
	/**
	 * getting Bed Details from Patient Id and EpisodeId
	 * @param patientId,episodeId
	 * @return
	 * author Govindaraju V 
	 */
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
	
	public EntityWithPageCount searchOPD(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<EpisodeDetailsTbl> screeningList = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		int size = 0;
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.episodeType = 'opd' and e.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where e.episodeType = 'opd' and e.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<EpisodeDetailsTbl>) qry.list();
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
	
	public EntityWithPageCount searchOpenEP(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,HttpServletRequest request) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		int size	=	0;
		String stage=request.getParameter("stage").trim();
		List<EpisodeDetailsTbl> screeningList = 	null;
		List<Stage1HeaderTbl> screeningList1 = 	null;
		List<Stage2HeaderTbl> screeningList2 = 	null;
		List<BirthRegistrationTbl> screeningList3 = 	null;
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	null;
			StringBuffer queryBuf1  		= 	null;
			if(stage.equalsIgnoreCase("null") || stage.equalsIgnoreCase("vitals")){

				queryBuf=new StringBuffer("from EpisodeDetailsTbl e where  e.status='open'"
						+ "and e.episodeType='ipd'  and e.patientDetailsTbl.masterGenderTbl.genderId='1002' and e.episodeId in (select t.episodeDetailsTbl.episodeId from TurnAroundNurseTbl t where t.status in ('Arrived and Occupied','Discharge','Prepare Discharge Advices') ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				
				if(!stage.equalsIgnoreCase("vitals") && "maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf.append("  and e.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage1HeaderTbl s )");
				}
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.status "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.episodeId desc");
						break;
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeId) from EpisodeDetailsTbl e where  e.status='open' and e.episodeType='ipd'  and e.patientDetailsTbl.masterGenderTbl.genderId='1002' and e.episodeId in (select t.episodeDetailsTbl.episodeId from TurnAroundNurseTbl t where t.status in ('Arrived and Occupied','Discharge','Prepare Discharge Advices') ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if(!stage.equalsIgnoreCase("vitals") && "maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf1.append(" and e.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage1HeaderTbl s )  ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%')"
							+ " or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')"
							+ " or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
			}else if("stage2".equalsIgnoreCase(request.getParameter("stage").trim())){
				queryBuf=new StringBuffer("from Stage1HeaderTbl e where e.episodeDetailsTbl.status='open' "
						+ "and e.episodeDetailsTbl.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage2HeaderTbl s ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if("maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf.append(" and e.episodeDetailsTbl.episodeType='ipd'  and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%')"
							+ " or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') "
									+ "or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId desc");
						break;
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeDetailsTbl.episodeId) from Stage1HeaderTbl e, LaborCheckListTbl l where l.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage2HeaderTbl s ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if("maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf1.append(" and e.episodeDetailsTbl.episodeType='ipd'  and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') "
							+ " or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') "
									+ "or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
			}else if("stage3".equalsIgnoreCase(request.getParameter("stage").trim())){

				queryBuf=new StringBuffer("from Stage2HeaderTbl e where  e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage3MaternalDetailsTbl s ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if("maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf.append(" and e.episodeDetailsTbl.episodeType='ipd'  and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or "
							+ "(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') "
							+ "or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or"
											+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId desc");
						break;
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeDetailsTbl.episodeId) from Stage2HeaderTbl e, LaborCheckListTbl l where l.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeId not in (select s.episodeDetailsTbl.episodeId from Stage3MaternalDetailsTbl s ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if("maternity".equalsIgnoreCase(request.getParameter("maternity"))) {
					queryBuf1.append(" and e.episodeDetailsTbl.episodeType='ipd'  and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') "
							+ " or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') "
									+ "or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
			
			}else if("birthCertificate".equalsIgnoreCase(request.getParameter("stage").trim())){


				queryBuf=new StringBuffer("from BirthRegistrationTbl e where  e.episodeDetailsTbl.episodeType='ipd' ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				
					queryBuf.append(" and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				    if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or "
							+ "(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') "
							+ "or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or"
									+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or"
											+ " (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 1:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
						break;	
					case 5:
						queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId desc");
						break;
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeDetailsTbl.episodeId) from BirthRegistrationTbl e where e.episodeDetailsTbl.episodeType='ipd' ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				
					queryBuf1.append(" and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId='1002' ");
				    if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') "
							+ " or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') "
									+ "or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				}
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			if(stage.equalsIgnoreCase("null") || stage.equalsIgnoreCase("") || stage.equalsIgnoreCase("vitals")){
				screeningList 	= 	(List<EpisodeDetailsTbl>) qry.list();
			}else if("stage2".equalsIgnoreCase(request.getParameter("stage").trim())){
				screeningList1 	= 	(List<Stage1HeaderTbl>) qry.list();
			}else if("stage3".equalsIgnoreCase(request.getParameter("stage").trim())){
				screeningList2 	= 	(List<Stage2HeaderTbl>) qry.list();
			}else if("birthCertificate".equalsIgnoreCase(request.getParameter("stage").trim())){
				screeningList3 	= 	(List<BirthRegistrationTbl>) qry.list();
			}
			
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		if(stage.equalsIgnoreCase("null") || stage.equalsIgnoreCase(""))
			return new EntityWithPageCount(screeningList, size);
		else if("stage2".equalsIgnoreCase(stage))
			return new EntityWithPageCount(screeningList1, size);
		else if("stage3".equalsIgnoreCase(stage))
			return new EntityWithPageCount(screeningList2, size);
		else if("birthCertificate".equalsIgnoreCase(stage))
			return new EntityWithPageCount(screeningList3, size);
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchIPD(Date fromDate,Date toDate,Long pageNo,int pageSize,
			String searchString,int sortColumn,String sortDirection,String count,boolean genderCondition,String stage) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List screeningList = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		int size = 0;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf1  		= 	null;
			StringBuffer queryBuf  			= 	null;
			if(stage.equalsIgnoreCase("null") || stage.equalsIgnoreCase("")){
				queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.status ='open'  ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if(genderCondition) {
					queryBuf.append("and e.episodeType = 'ipd' and e.patientDetailsTbl.masterGenderTbl.genderId=1002 and e.episodeId not in (select s.episodeDetailsTbl.episodeId from LaborCheckListTbl s ) and e.episodeId in (select t.episodeDetailsTbl.episodeId from TurnAroundNurseTbl t where t.status in ('Arrived and Occupied','Discharge','Prepare Discharge Advices') ) ");
				}else{
					queryBuf.append(" and e.episodeType != 'opd' and e.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%' "
							+ "or UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%' "
									+ "or UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%'  "
											+ "or UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%' "
													+ "or UPPER(e.episodeId) like '%"+searchString+"%' "
															+ "or UPPER(e.episodeType) like '%"+searchString+"%' "
															+ "or UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
															+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
																	+ "or UPPER(e.status) like '%"+searchString+"%'))");
				}
				
				switch(sortColumn) {
					case 0:
						String sortId=sortDirection.equals("desc")?"asc":"desc";
						if(sortDirection.equals("asc")) {
							queryBuf.append(" order by e.generatedDate "+sortId+"");
						}else {
							queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortId+"");
						}
						break;
					case 1:
						queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.generatedDate "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by e.status "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
						break;	
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeId) from EpisodeDetailsTbl e where  e.status ='open' and e.episodeId not in (select s.episodeDetailsTbl.episodeId from LaborCheckListTbl s ) ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if(genderCondition) {
					queryBuf1.append("and e.episodeType = 'ipd' and e.patientDetailsTbl.masterGenderTbl.genderId=1002 and e.episodeId in (select t.episodeDetailsTbl.episodeId from TurnAroundNurseTbl t where t.status in ('Arrived and Occupied','Discharge','Prepare Discharge Advices')) ");
				}else{
					queryBuf1.append(" and e.episodeType != 'opd' and e.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') "
							+ "or UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
							+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
							+ "or (UPPER(e.status) like '%"+searchString+"%'))");
				}
			}else if(stage.equalsIgnoreCase("stage1")){

				queryBuf  		= 	new StringBuffer("from Stage1HeaderTbl e where e.episodeDetailsTbl.status ='open' ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if(genderCondition) {
					queryBuf.append("and e.episodeDetailsTbl.episodeType = 'ipd' "
							+ "and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}else{
					queryBuf.append(" and e.episodeDetailsTbl.episodeType != 'opd'"
							+ " and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'"
							+ " or UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%'"
									+ " or UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%'  "
											+ "or UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%' "
													+ "or UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%'"
													+ "or UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
															+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
															+ " or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%' or"
																	+ " UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
				}
				switch(sortColumn) {
					case 0:
						String sortD=sortDirection.equals("desc") ? "desc" : "asc";
						if(sortDirection.equals("asc")) {
							queryBuf.append(" order by e.episodeDetailsTbl.generatedDate desc ");
						}else {
							queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortD+"");
						}
						break;
					case 1:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
						break;	
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeDetailsTbl.episodeId) from Stage1HeaderTbl e where  "
						+ "e.episodeDetailsTbl.status ='open'  ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				}
				if(genderCondition) {
					queryBuf1.append("and e.episodeDetailsTbl.episodeType = 'ipd' and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}else{
					queryBuf1.append(" and e.episodeDetailsTbl.episodeType != 'opd' and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') "
							+ "or UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
							+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
							+ "or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
				}
			

			}else if(stage.equalsIgnoreCase("maternitySearch")){
				boolean firstClause 		= 	true;	
				boolean firstClause2 		= 	true;	
				queryBuf  		= 	new StringBuffer("from Stage1HeaderTbl e  ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
					firstClause 		= 	false;
				}
				if(genderCondition) {
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" e.episodeDetailsTbl.episodeType = 'ipd' "
							+ "and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
					firstClause 		= 	false;
				}else{
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  e.episodeDetailsTbl.episodeType != 'opd'"
							+ " and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
					firstClause 		= 	false;
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'"
							+ " or UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%'"
									+ " or UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%'  "
											+ "or UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%' "
													+ "or UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%'"
													+ "or UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
															+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
															+ " or UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%' or"
																	+ " UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
					firstClause 		= 	false;
				}
				switch(sortColumn) {
					case 0:
						String sortId=sortDirection.equals("asc")?"desc":"asc";
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortId+"");
						break;
					case 1:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 2:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
						break;
					case 4:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					case 5:
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 6:
						queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
						break;
				}
				queryBuf1  		= 	new StringBuffer(" select count(e.episodeDetailsTbl.episodeId) from Stage1HeaderTbl e  ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf1.append(firstClause2 ? " where " : " and ");
					queryBuf1.append("  (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
					firstClause2 		= 	false;
				}
				if(genderCondition) {
					queryBuf1.append(firstClause2 ? " where " : " and ");
					queryBuf1.append(" e.episodeDetailsTbl.episodeType = 'ipd' and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
					firstClause2 		= 	false;
				}else{
					queryBuf1.append(firstClause2 ? " where " : " and ");
					queryBuf1.append("  e.episodeDetailsTbl.episodeType != 'opd' and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderId=1002 ");
					firstClause2 		= 	false;
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(firstClause2 ? " where " : " and ");
					queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') "
							+ "or UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%' "
							+ "or UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%' "
							+ "or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
					firstClause2 		= 	false;
				}
			

			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			if(stage.equalsIgnoreCase("null") || stage.equalsIgnoreCase("")){
				screeningList 	= 	(List<EpisodeDetailsTbl>) qry.list();
			}else if(stage.equalsIgnoreCase("maternitySearch")){
				screeningList 	= 	(List<Stage1HeaderTbl>) qry.list();
			}else if(stage.equalsIgnoreCase("stage1")){
				screeningList 	= 	(List<Stage1HeaderTbl>) qry.list();
			}else if(stage.equalsIgnoreCase("stage2")){
				screeningList 	= 	(List<Stage1HeaderTbl>) qry.list();
			}
			
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}	
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchFemaleIPD(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<Stage3MaternalDetailsTbl> screeningList 		= 	null;
		int size = 0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from Stage3MaternalDetailsTbl e where e.episodeDetailsTbl.episodeType = 'ipd'"
					+ " and e.episodeDetailsTbl.status ='open' and e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc='Female' and e.episodeDetailsTbl.episodeId not in (select b.episodeDetailsTbl.episodeId from BirthRegistrationTbl b) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortId=sortDirection.equals("desc")?"asc":"desc";
					if(sortId.equals("desc")) {
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortId+"");
					}else {
						sortDirection=sortDirection.equals("asc")?"desc":"asc";
						queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.patientId "+sortDirection+"");
					}
					break;
				case 1:
					queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeDetailsTbl.episodeId) from Stage3MaternalDetailsTbl e "
					+ "where e.episodeDetailsTbl.episodeType = 'ipd' and e.episodeDetailsTbl.status ='open' and"
					+ " e.episodeDetailsTbl.patientDetailsTbl.masterGenderTbl.genderDesc='Female'  and e.episodeDetailsTbl.episodeId not in (select b.episodeDetailsTbl.episodeId from BirthRegistrationTbl b)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.episodeDetailsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') "
						+ "or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.middleName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') "
								+ "or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Stage3MaternalDetailsTbl>) qry.list();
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
	
	public EntityWithPageCount searchIPDOpenClose(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		List<EpisodeDetailsTbl> screeningList		= 	null;
		int size = 0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.episodeType != 'opd' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where e.episodeType != 'opd' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<EpisodeDetailsTbl>) qry.list();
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
	
	/*public EntityWithPageCount searchEpisode(Date fromDate,Date toDate,String patientId,String MobileNumber,String patidForSearch,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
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
			//StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.middleName),concat(' ',e.patientDetailsTbl.lastName)),e.episodeId,e.episodeType,e.generatedDate,e.status,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.remarks ,e.empDetailsTbl.employeeId,e.patientDetailsTbl.mobile from EpisodeDetailsTbl e where e.episodeType not in ('retail') ");
			StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.episodeId,e.episodeType,e.generatedDate,e.status,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.remarks,e.empDetailsTbl.employeeId,e.patientDetailsTbl.mobile from EpisodeDetailsTbl e where (e.patientDetailsTbl.patientId like '"+prefix+"' or e.patientDetailsTbl.patientId like 'EXT%')   and e.episodeType not in ('retail') ");
			boolean isMobileSearch = false;
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"' ");
				 isMobileSearch = true; // flag to skip date filter
				}
		
			if(patidForSearch!=null && !patidForSearch.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patidForSearch+"' ");
				 isMobileSearch = true; // flag to skip date filter
				}
		
			if (MobileNumber != null && !MobileNumber.equals("")) {
			    queryBuf.append(" and e.patientDetailsTbl.mobile='").append(MobileNumber).append("' ");
			    isMobileSearch = true; // flag to skip date filter
			}
			if (!isMobileSearch && fromDate != null && !fromDate.equals("") &&  toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
			if(searchString!=null && !searchString.equals("")){
				String epdType ="";
				if(searchString.toUpperCase().contains("HE") || searchString.toUpperCase().contains("H")) {
					epdType = "hlck";
				}else {
					epdType = searchString;
				}
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%')) or (UPPER(e.patientDetailsTbl.mobile) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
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
				case 7:
					queryBuf.append(" order by e.patientDetailsTbl.mobile "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where (e.patientDetailsTbl.patientId like '"+prefix+"' or e.patientDetailsTbl.patientId like 'EXT%')   and e.episodeType not in ('retail') ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf1.append(" and e.patientDetailsTbl.patientId='"+patientId+"' ");
				 isMobileSearch = true; // flag to skip date filter
				}
		
			if(patidForSearch!=null && !patidForSearch.equals("")){
				queryBuf1.append(" and e.patientDetailsTbl.patientId='"+patidForSearch+"' ");
				 isMobileSearch = true; // flag to skip date filter
				}
		
			if (MobileNumber != null && !MobileNumber.equals("")) {
				queryBuf1.append(" and e.patientDetailsTbl.mobile='").append(MobileNumber).append("' ");
			    isMobileSearch = true; // flag to skip date filter
			}
			if (!isMobileSearch && fromDate != null && !fromDate.equals("") &&  toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}
			if(searchString!=null && !searchString.equals("")){
				String epdType ="";
				if(searchString.contains("he")) {
					epdType = "hlck";
				}else {
					epdType = searchString;
				}
				queryBuf1.append(" and ");
				//queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+epdType.toUpperCase()+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%'))");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%')) or (UPPER(e.patientDetailsTbl.mobile) like '%"+searchString+"%'))");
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
	}*/
	// added by anil
	public EntityWithPageCount searchEpisode(Date fromDate, Date toDate, String patientId, String mobileNumber, String patidForSearch, Long pageNo, int pageSize, String searchString, int sortColumn, String sortDirection, String count, String datFormat) {
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    List<Object[]> screeningList = new ArrayList<>();
	    int size = 0;

	    try {
	        session.beginTransaction();

	        String baseQuery = "from EpisodeDetailsTbl e where  e.episodeType not in ('retail')";

	        StringBuilder filterQuery = new StringBuilder(baseQuery);
	        Map<String, Object> parameters = new HashMap<>();
	        boolean isMobileSearch = false;
	        if (patientId != null && !patientId.isEmpty()) {
	            filterQuery.append(" and e.patientDetailsTbl.patientId = :patientId");
	            parameters.put("patientId", patientId);
	            isMobileSearch = true;
	        }

	        if (patidForSearch != null && !patidForSearch.isEmpty()) {
	            filterQuery.append(" and e.patientDetailsTbl.patientId = :patidForSearch");
	            parameters.put("patidForSearch", patidForSearch);
	            isMobileSearch = true;
	        }

	        if (mobileNumber != null && !mobileNumber.isEmpty()) {
	            filterQuery.append(" and e.patientDetailsTbl.mobile = :mobile");
	            parameters.put("mobile", mobileNumber);
	            isMobileSearch = true;
	        }

	        if (!isMobileSearch && fromDate != null && !fromDate.equals("") &&  toDate != null && !toDate.equals("")) {
	        	filterQuery.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				}

	        
	        if (searchString != null && !searchString.isEmpty()) {
	            filterQuery.append(" and (");
	            filterQuery.append(" UPPER(e.patientDetailsTbl.patientId) like :searchString");
	            filterQuery.append(" or UPPER(e.patientDetailsTbl.firstName) like :searchString");
	            filterQuery.append(" or UPPER(e.patientDetailsTbl.lastName) like :searchString");
	            filterQuery.append(" or UPPER(e.episodeId) like :searchString");
	            filterQuery.append(" or UPPER(e.episodeType) like :searchString");
	            filterQuery.append(" or UPPER( e.status) like :searchString");
	            filterQuery.append(")");
	            parameters.put("searchString", "%" + searchString.toUpperCase() + "%");
	        }

	        String orderByClause = "";
	        switch (sortColumn) {
	            case 0:
	                orderByClause = " order by e.generatedTime desc";
	                break;
	            case 1:
	                orderByClause = " order by e.patientDetailsTbl.patientId " + sortDirection;
	                break;
	            case 2:
	                orderByClause = " order by e.patientDetailsTbl.firstName " + sortDirection;
	                break;
	            case 3:
	                orderByClause = " order by e.episodeId " + sortDirection;
	                break;
	            case 4:
	                orderByClause = " order by e.episodeType " + sortDirection;
	                break;
	            case 5:
	                orderByClause = " order by e.generatedDate " + sortDirection;
	                break;
	            case 6:
	                orderByClause = " order by e.status " + sortDirection;
	                break;
	            case 7:
	                orderByClause = " order by e.patientDetailsTbl.mobile " + sortDirection;
	                break;
	            default:
	                orderByClause = " order by e.generatedTime desc";
	                break;
	        }

	        String selectFields = "select e.generatedDate, e.patientDetailsTbl.patientId, concat(e.patientDetailsTbl.masterTitleTbl.titleDesc, ' ', e.patientDetailsTbl.firstName, ' ', e.patientDetailsTbl.middleName, ' ', e.patientDetailsTbl.lastName), e.episodeId, e.episodeType, e.generatedDate, e.status, e.patientDetailsTbl.masterGenderTbl.genderDesc, e.patientDetailsTbl.dob, e.remarks, e.empDetailsTbl.employeeId, e.patientDetailsTbl.mobile ";

	        Query query = session.createQuery(selectFields + filterQuery + orderByClause);
	        parameters.forEach(query::setParameter);
	        query.setFirstResult((pageNo.intValue() - 1) * pageSize);
	        query.setMaxResults(pageSize);
	        screeningList = query.list();

	        Query countQuery = session.createQuery("select count(e.episodeId) " + filterQuery);
	        parameters.forEach(countQuery::setParameter);
	        size = ((Long) countQuery.uniqueResult()).intValue();

	        session.getTransaction().commit();
	    } catch (Exception e) {
	        session.getTransaction().rollback();
	        e.printStackTrace();
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }
	    return new EntityWithPageCount(screeningList, size);
	}
	public static Date truncateTime(Date date) {
	    Calendar cal = Calendar.getInstance();
	    cal.setTime(date);
	    cal.set(Calendar.HOUR_OF_DAY, 0);
	    cal.set(Calendar.MINUTE, 0);
	    cal.set(Calendar.SECOND, 0);
	    cal.set(Calendar.MILLISECOND, 0);
	    return cal.getTime();
	}

	public long getNoOfDaysWithPreviousSameConsultation(long empId,String patientId,String episodeId){
		
		long noOfDays=0;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		ExpiryDateCheck  edc  		=  new   ExpiryDateCheck();
		try{
			session.beginTransaction();
			long serverTime			=	System.currentTimeMillis();
			Date resultDate			=	new Date(serverTime);
			Calendar currCal 			=	Calendar.getInstance();
			currCal.setTime(resultDate);
			currCal.add( Calendar.DAY_OF_YEAR, 1);
			Date nextDay 		= 	currCal.getTime();
			StringBuffer query = new StringBuffer("");
			if(episodeId!=null && !episodeId.equals("")){
				query.append("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"' and episodeDetailsTbl.episodeType='opd' and fullDoctorFee ='1' order by generatedDate desc");
			}else{
				query.append("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"'  and episodeDetailsTbl.episodeType='opd' and fullDoctorFee ='1' and episodeServiceRenderedTbl.serviceAlias='CONSULTATION FEES' and episodeServiceRenderedTbl.refundFlag!='1'   order by generatedDate desc");
			}
			ArrayList list			=	(ArrayList)session.createQuery(query.toString()).setMaxResults(1).list();
			Date fullFeeDate		=	null;
			if(list!=null && list.size()>0){
				fullFeeDate			=	(Date)list.get(0);
			}
			
			if(fullFeeDate!=null && !fullFeeDate.equals("")){
				Calendar currCalf 			=	Calendar.getInstance();
				currCalf.setTime(fullFeeDate);
				currCalf.add( Calendar.DAY_OF_YEAR, -1);
				Long diffDays  = edc.dateDifferenceWithOrderDate(currCalf.getTime(), nextDay);
				
				String doctorFeeForSevenDay		=	util.getPropertyValueByPropertyFileAndPropertyName("MailProperties.properties","doctorFeeForSevenDay");
				String doctorFeeForSevenDay1		=	util.getPropertyValueByPropertyFileAndPropertyName("MailProperties.properties","doctorFeeForSevenDay1");
				long doctorFeeForSeven3 = Long.valueOf(doctorFeeForSevenDay).longValue();
				long doctorFeeForSeven31 = Long.valueOf(doctorFeeForSevenDay1).longValue();
				if(diffDays!=null && diffDays>=0 && diffDays<=7){
					if( (diffDays >= 7) && ( empId==2184l || empId == 2652l || empId == doctorFeeForSeven3 || empId == doctorFeeForSeven31 ) ) {
						noOfDays=7; // for these 3 doctors fee should be credited for 7 days .
					}else {
						noOfDays=14;//it means full fee free	
					}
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
		return noOfDays;
	}
	
	public long getNoOfDaysWithPreviousSameConsultation1(long empId,String patientId,String episodeId, int numberOfVisits){
		log.info("-------------getNoOfDaysWithPreviousSameConsultation--------------------");
		long noOfDays=0;
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		ExpiryDateCheck  edc  		=  new   ExpiryDateCheck();
		try{
			session.beginTransaction();
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			long serverTime			=	System.currentTimeMillis();
			Date resultDate			=	new Date(serverTime);
			Calendar currCal 			=	Calendar.getInstance();
			currCal.setTime(resultDate);
			currCal.add( Calendar.DAY_OF_YEAR, 1);
			Date nextDay 		= 	currCal.getTime();
			StringBuffer query = new StringBuffer("");
			if(episodeId!=null && !episodeId.equals("")){
				query.append("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"' and episodeDetailsTbl.episodeType='opd' and fullDoctorFee ='1' order by generatedDate desc");
			}else{
				query.append("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"'  and episodeDetailsTbl.episodeType='opd' and fullDoctorFee ='1' order by generatedDate desc");
			}
			ArrayList list			=	(ArrayList)session.createQuery(query.toString()).setMaxResults(1).list();
			ArrayList list2 = new ArrayList();
			
			Query query2 = session.createSQLQuery(" select service_price from episode_service_rendered_tbl  where generated_time in(SELECT max(generated_time)  FROM episode_service_rendered_tbl where patient_id='"+patientId+"' and service_alias='DOCTOR FEES') order by service_rendered_id desc ");
			list2=(ArrayList)query2.setMaxResults(1).list();
			Double values=0.0;
			if(list2!=null && list2.size()!=0){
				 Iterator iter = list2.iterator();
			      while (iter.hasNext()) {
			    	  values=Double.parseDouble(iter.next().toString());
			      }
			}
			ArrayList list3 = new ArrayList();
			Query query3 = session.createSQLQuery(" select delete_flag from episode_service_rendered_tbl  where generated_time in(SELECT max(generated_time)  FROM episode_service_rendered_tbl where patient_id='"+patientId+"' and service_alias='DOCTOR FEES') order by service_rendered_id desc ");
			list3=(ArrayList)query3.setMaxResults(1).list();
			short deleteFlag=1;
			if(list3!=null && list3.size()!=0){
				 Iterator iter1 = list3.iterator();
			      while (iter1.hasNext()) {
			    	  deleteFlag=(short)(iter1.next());
			      }
			}
			Date fullFeeDate		=	null;
			if(list!=null && list.size()>0){
				fullFeeDate			=	(Date)list.get(0);
			}
			
			log.info("===============fullFeeDate========================"+fullFeeDate+"-----patientId----"+patientId);
			//log.info("current date----"+resultDate+"----fifteenDaysAgo----"+fifteenDaysAgo);
			if(fullFeeDate!=null && !fullFeeDate.equals("")){
				Calendar currCalf 			=	Calendar.getInstance();
				currCalf.setTime(fullFeeDate);
				currCalf.add( Calendar.DAY_OF_YEAR, -1);
				Long diffDays  = edc.dateDifferenceWithOrderDate(currCalf.getTime(), nextDay);
				log.info("===============diffDays==================="+diffDays+"-----patientId----"+patientId);
				String doctorFeeForSevenDay		=	util.getPropertyValueByPropertyFileAndPropertyName("MailProperties.properties","doctorFeeForSevenDay");
				long doctorFeeForSeven3 = Long.valueOf(doctorFeeForSevenDay).longValue();
				if((diffDays!=null)){
						noOfDays=diffDays;
				}else {
						noOfDays=0; //it means full fee free	
				}
				
}
			log.info("No Of Days--------"+noOfDays+"-----patientId----"+patientId);
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return noOfDays;
	}
	
	
	
	/**
	 * to Update Service Details
	 * @param patId
	 * @param epiId
	 * @param bookId
	 * @return
	 */
	public boolean cancelServiceDetails(Integer episodeServiceId,String cancelReason,String refNo) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update EpisodeServiceRenderedTbl set deleteFlag = '0' ,reasonForServiceCancel ='"+cancelReason+"',creditMemoRefNo='"+refNo+"' where serviceRenderedId = '"+episodeServiceId+"'";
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
	
	public boolean updateCreditMemoServiceDetails(Integer episodeServiceId,String refNo) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update EpisodeServiceRenderedTbl set creditMemoNo='"+refNo+"' where serviceRenderedId = '"+episodeServiceId+"'";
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
	
	public boolean cancelServiceForHlthCheck(String patientId,String episodeId,String bomId,String refNo,String genBy) {
		
		DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);

		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update EpisodeServiceRenderedTbl ed set ed.deleteFlag = '0',creditMemoRefNo='"+refNo+"',cancelledByWhom='"+genBy+"', cancelledDate='"+dateFormatter.format(resultdate)+"' where ed.patientDetailsTbl.patientId='"+patientId+"' and ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.matServiceHeaderSpTblForBOM.materialServiceSpId='"+bomId+"'";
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
	
	public boolean updateCreditServiceForHlthCheck(String patientId,String episodeId,String bomId,String refNo) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update EpisodeServiceRenderedTbl ed set ed.creditMemoNo = '"+refNo+"' where ed.patientDetailsTbl.patientId='"+patientId+"' and ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.matServiceHeaderSpTblForBOM.materialServiceSpId='"+bomId+"'";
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
	
	public double getDoctorOldPriceForConsultation(String patientId) {
		
		double consulSerPrice = 0;
		ArrayList list		=	null;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();			
			list	=	(ArrayList)session.createQuery("select e.servicePrice from EpisodeServiceRenderedTbl e  where e.patientDetailsTbl.patientId ='"+patientId+"'  and e.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' order by e.serviceRenderedId").list();
			if (list!=null && list.size()>0) { 
				for (int j = 0; j < list.size(); j++) {
					consulSerPrice 	=	(Double) list.get(j);
				}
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
		return consulSerPrice;
	}
	
	public double getDoctorOldPriceForConsultationNew(String patientId,long empId,String epiId) {
		
		Double consulSerPrice = 0.00;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();			
			consulSerPrice	=	(Double)session.createQuery("select e.episodeServiceRenderedTbl.servicePrice from TurnAroundConsTbl e  where e.patientDetailsTbl.patientId ='"+patientId+"' and e.episodeId ='"+epiId+"' and e.empDetailsTbl.employeeId="+empId+" and e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and (e.fullDoctorFee,'0')='1' order by e.tatId desc").setMaxResults(1).uniqueResult();
			if(consulSerPrice!=null){
			}else{
				consulSerPrice = 0.00;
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
		return consulSerPrice;
	}
	public Long checkPaymentForErCheckOut(String pat ,String epId) {
		
		Long servCount = 0L;
		Session session = HibernateUtil.getSessionFactory().openSession();		
		try {				
			session.beginTransaction();
			servCount = (Long)session.createQuery("select count(ed.serviceRenderedId) FROM EpisodeServiceRenderedTbl ed WHERE ed.patientDetailsTbl.patientId='"+pat+"' AND ed.episodeDetailsTbl.episodeId='"+epId+"' and ed.deleteFlag=1 and ed.paymentFlag=0 " ).uniqueResult();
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
		return servCount;
	}
	/**
	 * Update Episode Status
	 * @param patId
	 * @param epiId
	 * @param status
	 * @return
	 */
	public boolean updateEpisodeStatus(String patId,String epiId,String status ) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update EpisodeDetailsTbl set status = '"+status+"' where patientDetailsTbl.patientId = '"+patId+"' and episodeId = '"+epiId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.beginTransaction().commit();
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
	
	public boolean createRadiologyXMLFileForCancellation(EpisodeServiceRenderedTbl episode) {
		
		Date currDate	=	new Date();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("yyyyMMddHHmmss");
		SimpleDateFormat sdf2	=	new SimpleDateFormat("yyyyMMdd-HHmmssSSS");
		
		try {
			DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
		
			Document doc = docBuilder.newDocument();
			Element HL7Message= doc.createElement("HL7Message");
			doc.appendChild(HL7Message);
			
			Element MSH = doc.createElement("MSH");
			HL7Message.appendChild(MSH);
			
			Element Fieldsaperator = doc.createElement("MSH.1");
			Fieldsaperator.appendChild(doc.createTextNode("|"));
			MSH.appendChild(Fieldsaperator);
 
		
			Element Encodingcharacters = doc.createElement("MSH.2");
			Encodingcharacters.appendChild(doc.createTextNode("^~\\&"));//Anil
			MSH.appendChild(Encodingcharacters);
	 
			Element SendingApplications = doc.createElement("MSH.3");
			MSH.appendChild(SendingApplications);
		
			Element SendingApplication = doc.createElement("MSH.3.1");
			SendingApplication.appendChild(doc.createTextNode("CGSL-NueraHMIS"));
			SendingApplications.appendChild(SendingApplication);
	 
			
			Element SendingFacilities = doc.createElement("MSH.4");
			MSH.appendChild(SendingFacilities);
	
			Element SendingFacility = doc.createElement("MSH.4.1");
			SendingFacility.appendChild(doc.createTextNode("CH"));
			SendingFacilities.appendChild(SendingFacility);
			
			Element RecivingApplications = doc.createElement("MSH.5");
			MSH.appendChild(RecivingApplications);
	 
			Element RecivingApplication = doc.createElement("MSH.5.1");
			RecivingApplication.appendChild(doc.createTextNode("GERIS"));
			RecivingApplications.appendChild(RecivingApplication);
			
			Element RecivingFacilities= doc.createElement("MSH.6");
			MSH.appendChild(RecivingFacilities);
			
			Element RecivingFacility = doc.createElement("MSH.6.1");
			RecivingFacility.appendChild(doc.createTextNode("CH"));
			RecivingFacilities.appendChild(RecivingFacility);
			
			Element Dateandtimeofmessage= doc.createElement("MSH.7");
			MSH.appendChild(Dateandtimeofmessage);
			
			Element Datetimeofmessage = doc.createElement("MSH.7.1");
			Datetimeofmessage.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic //
			Dateandtimeofmessage.appendChild(Datetimeofmessage);
			
			Element security = doc.createElement("MSH.8");
			MSH.appendChild(security);
			
			Element MessageType = doc.createElement("MSH.9");
			MSH.appendChild(MessageType);
		
			Element Type = doc.createElement("MSH.9.1");
			Type.appendChild(doc.createTextNode("ORM"));//dynamic name:MSHEVENTTYPE eg:ADT//
			MessageType.appendChild(Type);
			
			Element MessageEventType = doc.createElement("MSH.9.2");
			MessageEventType.appendChild(doc.createTextNode("001"));//sub field of MSHEVENTTYPE ^A01/
			MessageType.appendChild(MessageEventType);
					
			Element MessagecontrolID = doc.createElement("MSH.10");
			MSH.appendChild(MessagecontrolID);
			Element MessagecontrolID1 = doc.createElement("MSH.10.1");
			MessagecontrolID1.appendChild(doc.createTextNode(episode.getServiceRenderedId().toString()));//dynamic length:20 eg:YK003000P1//service Render Id
			MessagecontrolID.appendChild(MessagecontrolID1);
			
			Element ProcessingID = doc.createElement("MSH.11");
			MSH.appendChild(ProcessingID);
			Element ProcessingID1 = doc.createElement("MSH.11.1");
			ProcessingID1.appendChild(doc.createTextNode("p"));
			ProcessingID.appendChild(ProcessingID1);
			
			Element VersionID = doc.createElement("MSH.12");
			MSH.appendChild(VersionID);
			Element VersionID1 = doc.createElement("MSH.12.1");
			VersionID1.appendChild(doc.createTextNode("2.3.1"));
			VersionID.appendChild(VersionID1);
			
			Element Sequencenumber = doc.createElement("MSH.13");
			MSH.appendChild(Sequencenumber);
			
			Element Continuationpointer = doc.createElement("MSH.14");
			MSH.appendChild(Continuationpointer);
			
			
			Element Acceptacknowledgementtype = doc.createElement("MSH.15");
			MSH.appendChild(Acceptacknowledgementtype);
			Element Acceptacknowledgementtype1 = doc.createElement("MSH.15.1");
			Acceptacknowledgementtype1.appendChild(doc.createTextNode("NE"));
			Acceptacknowledgementtype.appendChild(Acceptacknowledgementtype1);
	
			Element Event = doc.createElement("EVN");
			HL7Message.appendChild(Event);
			
			Element Eventtypecode = doc.createElement("EVN.1");
			Event.appendChild(Eventtypecode);
	
			Element Eventtypecode1 = doc.createElement("EVN.1.1");
			Eventtypecode1.appendChild(doc.createTextNode("001"));//Event type code length:3//
			Eventtypecode.appendChild(Eventtypecode1);
			
			Element pid = doc.createElement("PID");
			HL7Message.appendChild(pid);
			
			Element setid = doc.createElement("PID.1");
			pid.appendChild(setid);
					
			Element Patientid = doc.createElement("PID.2");
			pid.appendChild(Patientid);
			
	
			Element HISID = doc.createElement("PID.3");
			pid.appendChild(HISID);
			
			Element HISIDOFPATIENT = doc.createElement("PID.3.1");
			String patId	=	episode.getPatientDetailsTbl().getPatientId();
			HISIDOFPATIENT.appendChild(doc.createTextNode(patId));//dynamic length=80//
			HISID.appendChild(HISIDOFPATIENT);
			
			Element AlternatepatientID = doc.createElement("PID.4");
			pid.appendChild(AlternatepatientID);
			
			Element Patientname = doc.createElement("PID.5");
			pid.appendChild(Patientname);//lngth:255 upto degree//
			
			Element Familyname = doc.createElement("PID.5.1");
			if(episode.getPatientDetailsTbl().getLastName()!=null && !episode.getPatientDetailsTbl().getLastName().equals("") ){
				Familyname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getLastName()));//dynamic Sur Name Initials//
			}else{
				Familyname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(Familyname);
			
			
			Element givenname = doc.createElement("PID.5.2");
			if(episode.getPatientDetailsTbl().getFirstName()!=null && !episode.getPatientDetailsTbl().getFirstName().equals("") ){
				givenname.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getFirstName()));//dynamic First Name//
			}else{
				givenname.appendChild(doc.createTextNode(""));
			}
			Patientname.appendChild(givenname);
			
			Element PID3 = doc.createElement("PID.5.3");
			Patientname.appendChild(PID3);
			
			Element suffix = doc.createElement("PID.5.4");//If captured from front End,then we need to include
			Patientname.appendChild(suffix);
			
			Element patEmpty = doc.createElement("PID.5.5");//If captured from front End,then we need to include
			Patientname.appendChild(patEmpty);
			
			Element degree = doc.createElement("PID.5.6");
			if(episode.getPatientDetailsTbl().getMasterTitleTbl()!=null && episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null ){
				degree.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()));//dynamic First Name//
			}else{
				degree.appendChild(doc.createTextNode(""));//dynamic Initials
			}
			Patientname.appendChild(degree);
			
			Element PID5 = doc.createElement("PID.6");//or mothers medain name lngth//
			pid.appendChild(PID5);
			
			Element DOB = doc.createElement("PID.7");
			pid.appendChild(DOB);
			
			Element Dateofbirth = doc.createElement("PID.7.1");//yyyyMMdd
			if(episode.getPatientDetailsTbl().getDob()!=null && !episode.getPatientDetailsTbl().getDob().equals("") ){
				Dateofbirth.appendChild(doc.createTextNode(sdf.format(episode.getPatientDetailsTbl().getDob())));
			}else{
				Dateofbirth.appendChild(doc.createTextNode(""));
			}
			DOB.appendChild(Dateofbirth);
			
			Element Sex = doc.createElement("PID.8");
			pid.appendChild(Sex);
			
			Element SEX = doc.createElement("PID.8.1");
			if(episode.getPatientDetailsTbl().getMasterGenderTbl()!=null && episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null ){
				if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){
					SEX.appendChild(doc.createTextNode("F"));
				}else if(episode.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
					SEX.appendChild(doc.createTextNode("M"));
				}
			}else{
				SEX.appendChild(doc.createTextNode("U"));//dynamic lngth:1 values:f,m,u//
			}
			Sex.appendChild(SEX);
			
			
			Element Patientalias = doc.createElement("PID.9");//Patient alias
			pid.appendChild(Patientalias);
			
			Element Race = doc.createElement("PID.10");//Race
			pid.appendChild(Race);
		
			
			Element Patientaddress= doc.createElement("PID.11");
			pid.appendChild(Patientaddress);
			
			Element Streetandnumber = doc.createElement("PID.11.1");
			if(episode.getPatientDetailsTbl().getCorrHsno()!=null){
				Streetandnumber.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrHsno()));
			}else{
				Streetandnumber.appendChild(doc.createTextNode(""));//dynamic lnth:255,//
			}
			Patientaddress.appendChild(Streetandnumber);
			
			Element Patient= doc.createElement("PID.11.2");
			Patientaddress.appendChild(Patient);
			
			Element city = doc.createElement("PID.11.3");
			
			Patientaddress.appendChild(city);
			
			Element Patient1= doc.createElement("PID.11.4");//Town
			if(episode.getPatientDetailsTbl().getCorrCity()!=null){
				Patient1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrCity()));
			}else{
				Patient1.appendChild(doc.createTextNode(""));//dynamic lngth:44,//
			}
			Patientaddress.appendChild(Patient1);
			
			Element ZIP = doc.createElement("PID.11.5");
			if(episode.getPatientDetailsTbl().getCorrPincode()!=null){
				ZIP.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getCorrPincode()));
			}else{
				ZIP.appendChild(doc.createTextNode(""));//dynamic lngth:15//
			}
			Patientaddress.appendChild(ZIP);
			
			Element countrycodev = doc.createElement("PID.11.6");
			if(episode.getPatientDetailsTbl().getMasterCountryTbl()!=null && episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()!=null){
				countrycodev.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterCountryTbl().getCountryCode()));
			}else{
				countrycodev.appendChild(doc.createTextNode(""));//dynamic lngth:3 char//
			}
			Patientaddress.appendChild(countrycodev);
				
			Element Countycode2 = doc.createElement("PID.12");//Additional Country Code
			pid.appendChild(Countycode2);
			
			Element Phonenumberhome = doc.createElement("PID.13");
			pid.appendChild(Phonenumberhome);
			
			Element Homephone = doc.createElement("PID.13.1");
			if(episode.getPatientDetailsTbl().getMobile()!=null){
				Homephone.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMobile()));
			}else{
				Homephone.appendChild(doc.createTextNode(""));//dynamic lngth:40 eg:(07348)9861-44//
			}
			Phonenumberhome.appendChild(Homephone);
			
			Element Phonenumberbusiness = doc.createElement("PID.14");//Bussiness Phone number
			pid.appendChild(Phonenumberbusiness);
			
			Element Languagepatient= doc.createElement("PID.15");
			if(episode.getPatientDetailsTbl().getMasterLanguageTbl()!=null && episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()!=null){
				Languagepatient.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterLanguageTbl().getLanguageCode()));
			}else{
				Languagepatient.appendChild(doc.createTextNode(""));//dynamic lngth:10,eg:it for Italian//
			}
			pid.appendChild(Languagepatient);
			
			Element Maritalstatus = doc.createElement("PID.16");
			if(episode.getPatientDetailsTbl().getMaritalStatus()!=null && episode.getPatientDetailsTbl().getMaritalStatus().equalsIgnoreCase("Married")){
				Maritalstatus.appendChild(doc.createTextNode("v"));
			}else{
				Maritalstatus.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(Maritalstatus);
			
			Element religion = doc.createElement("PID.17");
			if(episode.getPatientDetailsTbl().getMasterReligionTbl()!=null && episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null){
				religion.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()));
			}else{
				religion.appendChild(doc.createTextNode(""));
			}
			pid.appendChild(religion);
			
			Element Patientaccountnumber = doc.createElement("PID.18");
			pid.appendChild(Patientaccountnumber );
			
			Element Patientaccountnumberv = doc.createElement("PID.18.1");
			Patientaccountnumberv.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Patientaccountnumber .appendChild(Patientaccountnumberv);
			
			Element Socialsecuritynumberpatient = doc.createElement("PID.19");
			pid.appendChild(Socialsecuritynumberpatient);
			
			Element Driverslicensenumberpatient = doc.createElement("PID.20");
			pid.appendChild(Driverslicensenumberpatient);
			
			Element Mothersidentifier = doc.createElement("PID.21");
			pid.appendChild(Mothersidentifier);
			Element Ethnicgroup = doc.createElement("PID.22");
			pid.appendChild(Ethnicgroup);
			Element Birthplace = doc.createElement("PID.23");
			pid.appendChild(Birthplace);
			Element Multiplebirthindicator= doc.createElement("PID.24");
			pid.appendChild(Multiplebirthindicator);
			Element Birthorder= doc.createElement("PID.25");
			pid.appendChild(Birthorder);
				
			Element Citizenship= doc.createElement("PID.26");
			pid.appendChild(Citizenship);
			
			Element Citizenshipv = doc.createElement("PID.26.1");
			Citizenshipv.appendChild(doc.createTextNode(""));//dynamic lnth:3,eg:D//Not Required(D)
			Citizenship.appendChild(Citizenshipv);
			
			Element Veteransmilitarystatus= doc.createElement("PID.27");
			pid.appendChild(Veteransmilitarystatus);
	
			Element Nationality= doc.createElement("PID.28");
			pid.appendChild(Nationality);
			
			Element Nationality1= doc.createElement("PID.28.1");
			if(episode.getPatientDetailsTbl().getMasterNationalityTbl()!=null && episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null){
				Nationality1.appendChild(doc.createTextNode(episode.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()));
			}else{
				Nationality1.appendChild(doc.createTextNode(""));
			}
			Nationality.appendChild(Nationality1);
			
			Element PatientDeathDateandTime= doc.createElement("PID.29");
			pid.appendChild(PatientDeathDateandTime);		
	
					
			Element PatientDeathIndicator = doc.createElement("PID.30");
			pid.appendChild(PatientDeathIndicator);
			
			Element PatientDeathIndicatorv = doc.createElement("PID.30.1");
			PatientDeathIndicatorv.appendChild(doc.createTextNode(""));//lngth=1//Not Req(N)
			PatientDeathIndicator.appendChild(PatientDeathIndicatorv);
					
	
			Element pv1 = doc.createElement("PV1");
			HL7Message.appendChild(pv1);
	
			
			Element SetIDpatientvisit = doc.createElement("PV1.1");
			pv1.appendChild(SetIDpatientvisit);
	
			Element Patientclass = doc.createElement("PV1.2");
			pv1.appendChild(Patientclass);
			
			Element Patientclassv = doc.createElement("PV1.2.1");
			
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeType()!=null){
				if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("IPD")){
					Patientclassv.appendChild(doc.createTextNode("I"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("DAC")){
					Patientclassv.appendChild(doc.createTextNode("D"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("OPD")){
					Patientclassv.appendChild(doc.createTextNode("O"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("hlck")){
					Patientclassv.appendChild(doc.createTextNode("H"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("proc")){
					Patientclassv.appendChild(doc.createTextNode("P"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg")){
					Patientclassv.appendChild(doc.createTextNode("E"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else if(episode.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("diag")){
					Patientclassv.appendChild(doc.createTextNode("G"));//dynamic (inpatient I,Outpatient O, External X,Emergency E,Daycare D)
				}else{
					Patientclassv.appendChild(doc.createTextNode(""));
				}
			}else{
				Patientclassv.appendChild(doc.createTextNode(""));
			}
			Patientclass.appendChild(Patientclassv);
	
			Element Assignedpatientlocation = doc.createElement("PV1.3");
			pv1.appendChild(Assignedpatientlocation);
			
			Element Referralsource = doc.createElement("PV1.3.1");
			BookBedTbl book	=	null;
			if(episode.getEpisodeDetailsTbl()!=null ){
				book	=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", episode.getEpisodeDetailsTbl().getEpisodeId(), "patientDetailsTbl.patientId", episode.getPatientDetailsTbl().getPatientId());
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Referralsource.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Referralsource.appendChild(doc.createTextNode(""));
				}
			}else{
				Referralsource.appendChild(doc.createTextNode(""));
			}
			Assignedpatientlocation.appendChild(Referralsource);
	
			Element Assignedpatientlocation1 = doc.createElement("PV1.3.2");
			Assignedpatientlocation.appendChild(Assignedpatientlocation1);
	
			Element Assignedpatientlocation2 = doc.createElement("PV1.3.3");
			Assignedpatientlocation.appendChild(Assignedpatientlocation2);
			Element Assignedpatientlocation3 = doc.createElement("PV1.3.4");
			Assignedpatientlocation.appendChild(Assignedpatientlocation3);
	
			Element Medicallocation = doc.createElement("PV1.3.5");//Dynamic Empty
			Medicallocation.appendChild(doc.createTextNode(""));
			Assignedpatientlocation.appendChild(Medicallocation);
	
			Element Admissiontype = doc.createElement("PV1.4");
			pv1.appendChild(Admissiontype);
			
			Element Admissiontypev = doc.createElement("PV1.4.1");
			Admissiontypev.appendChild(doc.createTextNode(""));//dynamic lngth=2// Not Required
			Admissiontype.appendChild(Admissiontypev);
	
			Element Preadmitnumber = doc.createElement("PV1.5");
			pv1.appendChild(Preadmitnumber);
	
			Element Priorpatientlocation = doc.createElement("PV1.6");
			pv1.appendChild(Priorpatientlocation);
			
			Element Priorpatientlocationv = doc.createElement("PV1.6.1");
			if(episode.getEpisodeDetailsTbl()!=null ){
				if(book!=null && book.getMasterBedTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl()!=null && book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
					Priorpatientlocationv.appendChild(doc.createTextNode(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationCode()));//dynamic lngth:5 eg:NCH01//Not Required(NCH01)
				}else{
					Priorpatientlocationv.appendChild(doc.createTextNode(""));
				}
			}else{
				Priorpatientlocationv.appendChild(doc.createTextNode(""));
			}
			Priorpatientlocation.appendChild(Priorpatientlocationv);
	
			Element Attendingdoctor = doc.createElement("PV1.7");
			pv1.appendChild(Attendingdoctor);
			
			Element Referringdoctor = doc.createElement("PV1.8");
			pv1.appendChild(Referringdoctor);
			
			Element Referringdoctorv = doc.createElement("PV1.8.1");//Dynamic
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getRefDoctor()!=null){
				Referringdoctorv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getRefDoctor()));
			}else{
				Referringdoctorv.appendChild(doc.createTextNode(""));
			}
			Referringdoctor.appendChild(Referringdoctorv);
	
	
			Element Consultingdoctor = doc.createElement("PV1.9");
			pv1.appendChild(Consultingdoctor);
			
			Element Hospitalservice = doc.createElement("PV1.10");
			pv1.appendChild(Hospitalservice);
	
	
			Element Hospitalservicev = doc.createElement("PV1.10.1");
			Hospitalservicev.appendChild(doc.createTextNode("y"));
			Hospitalservice.appendChild(Hospitalservicev);
	
			Element Temporarylocation = doc.createElement("PV1.11");
			pv1.appendChild(Temporarylocation);
	
			Element Preadmittestindicator = doc.createElement("PV1.12");
			pv1.appendChild(Preadmittestindicator);
	
			Element Readmissionindicator = doc.createElement("PV1.13");
			pv1.appendChild(Readmissionindicator);
	
			Element Admitsource = doc.createElement("PV1.14");
			pv1.appendChild(Admitsource);
	
			Element Ambulatorystatus = doc.createElement("PV1.15");
			pv1.appendChild(Ambulatorystatus);
			Element structuredprocedurerisks = doc.createElement("PV1.15.1");
			structuredprocedurerisks.appendChild(doc.createTextNode("secure"));
			Ambulatorystatus.appendChild(structuredprocedurerisks);
			
			Element VIPindicator = doc.createElement("PV1.16");
			pv1.appendChild(VIPindicator);
	
			Element Admittingdoctor = doc.createElement("PV1.17");
			pv1.appendChild(Admittingdoctor);
	
			Element AdmittingdoctorID = doc.createElement("PV1.17.1");//Not Required For Out patient(CP0026)
			AdmittingdoctorID.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorID);
	
			Element AdmittingdoctorName = doc.createElement("PV1.17.2");//NA(srikanth)
			AdmittingdoctorName.appendChild(doc.createTextNode(""));
			Admittingdoctor.appendChild(AdmittingdoctorName);	
		
			Element Patienttype = doc.createElement("PV1.18");
			pv1.appendChild(Patienttype);
	
			Element Visitnumber = doc.createElement("PV1.19");
			pv1.appendChild(Visitnumber);
			
			Element Visitnumberv = doc.createElement("PV1.19.1");//Encounter/Episode Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEpisodeId()!=null){
				Visitnumberv.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEpisodeId()));
			}else{
				Visitnumberv.appendChild(doc.createTextNode(""));//lngth:20//
			}
			Visitnumber.appendChild(Visitnumberv);
	
			Element Financialclass = doc.createElement("PV1.20");
			pv1.appendChild(Financialclass);
			Element Financialclassv = doc.createElement("PV1.20.1");
			Financialclassv.appendChild(doc.createTextNode("INSU"));
			Financialclass.appendChild(Financialclassv);
	
			Element Courtesycode = doc.createElement("PV1.21");
			pv1.appendChild(Courtesycode);
	
			Element Creditrating = doc.createElement("PV1.22");
			pv1.appendChild(Creditrating);
	
			Element Contractcode = doc.createElement("PV1.23");
			pv1.appendChild(Contractcode);
	
			Element Contracteffectivedate = doc.createElement("PV1.24");
			pv1.appendChild(Contracteffectivedate);
	
			Element Contractamount= doc.createElement("PV1.25");
			pv1.appendChild(Contractamount);
	
			Element Contractperiod = doc.createElement("PV1.26");
			pv1.appendChild(Contractperiod);
	
			Element Interestcode = doc.createElement("PV1.27");
			pv1.appendChild(Interestcode);
			Element Transfertobaddebtcode = doc.createElement("PV1.28");
			pv1.appendChild(Transfertobaddebtcode);
			Element Transfertobaddebtdate = doc.createElement("PV1.29");
			pv1.appendChild(Transfertobaddebtdate);
		
		
			Element Baddebtagencycode = doc.createElement("PV1.30");
			pv1.appendChild(Baddebtagencycode);
				
			Element Baddebttransferamount = doc.createElement("PV1.31");
			pv1.appendChild(Baddebttransferamount);
				
			Element Baddebtrecoveryamount = doc.createElement("PV1.32");
			pv1.appendChild(Baddebtrecoveryamount);
				
			Element Deleteaccountindicator = doc.createElement("PV1.33");
			pv1.appendChild(Deleteaccountindicator);
				
			Element Deleteaccountdate = doc.createElement("PV1.34");
			pv1.appendChild(Deleteaccountdate);
			
			Element Dischargedisposition = doc.createElement("PV1.35");
			pv1.appendChild(Dischargedisposition);
			
			Element Dischargedtolocation= doc.createElement("PV1.36");
			pv1.appendChild(Dischargedtolocation);
			
			Element Diettype = doc.createElement("PV1.37");//Discharge Location
			pv1.appendChild(Diettype);
			Element Diettypev = doc.createElement("PV1.37.1");
			Diettypev.appendChild(doc.createTextNode("CH"));
			Diettype.appendChild(Diettypev);
			

			Element Servicingfacility= doc.createElement("PV1.38");//Diet Element...
			pv1.appendChild(Servicingfacility);
			Element Servicingfacilityv = doc.createElement("PV1.38.1");
			Servicingfacilityv.appendChild(doc.createTextNode(""));//(CH)
			Servicingfacility.appendChild(Servicingfacilityv);
			
			
			Element Bedstatus = doc.createElement("PV1.39");
			pv1.appendChild(Bedstatus);
			
			Element Accountstatus = doc.createElement("PV1.40");
			pv1.appendChild(Accountstatus);
			
			Element Priortemporarylocation = doc.createElement("PV1.41");
			pv1.appendChild(Priortemporarylocation);
			
			Element temp = doc.createElement("PV1.42");
			pv1.appendChild(temp);
			
			Element temp1 = doc.createElement("PV1.43");
			pv1.appendChild(temp1);
			
			Element Admitdatetime= doc.createElement("PV1.44");
			pv1.appendChild(Admitdatetime);
			Element Admitdatetimev = doc.createElement("PV1.44.1");
			Admitdatetimev.appendChild(doc.createTextNode(""));//dynamic//NA for Out Patient
			Admitdatetime.appendChild(Admitdatetimev);
			
			
			Element Dischargedatetime = doc.createElement("PV1.45");
			pv1.appendChild(Dischargedatetime );
			
			Element Dischargedatetime1 = doc.createElement("PV1.45.1");
			Dischargedatetime1.appendChild(doc.createTextNode(""));//lngth:20 //Not required(1990834)
			Dischargedatetime .appendChild(Dischargedatetime1);
			
			Element ORC = doc.createElement("ORC");
			HL7Message.appendChild(ORC);

			Element Ordercontrol= doc.createElement("ORC.1");
			ORC.appendChild(Ordercontrol);
			
			Element ORDERCODE = doc.createElement("ORC.1.1");
			ORDERCODE.appendChild(doc.createTextNode("CA"));
			Ordercontrol.appendChild(ORDERCODE);
			
			
			Element Placerordernumber = doc.createElement("ORC.2");
			ORC.appendChild(Placerordernumber);
			Element Placerordernumberv = doc.createElement("ORC.2.1");//RDB+service render Id
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Placerordernumberv.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Placerordernumberv.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			Placerordernumber.appendChild(Placerordernumberv);
			
			Element Fillerordernumber= doc.createElement("ORC.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Fillerordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Fillerordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			ORC.appendChild(Fillerordernumber);
			
			Element Placergroupnumber= doc.createElement("ORC.4");
			ORC.appendChild(Placergroupnumber);

			Element Orderstatus= doc.createElement("ORC.5");
			ORC.appendChild(Orderstatus);
			Element Orderstatusv = doc.createElement("ORC.5.1");
			Orderstatusv.appendChild(doc.createTextNode("REG"));//have to change depends on status//
			Orderstatus.appendChild(Orderstatusv);
			
			Element Responseflag= doc.createElement("ORC.6");
			ORC.appendChild(Responseflag);
			Element Responseflagv = doc.createElement("ORC.6.1");
			Responseflagv.appendChild(doc.createTextNode("D"));
			Responseflag.appendChild(Responseflagv);
			
			Element Quantitytiming= doc.createElement("ORC.7");
			ORC.appendChild(Quantitytiming);
			
			Element Quantitytiming1= doc.createElement("ORC.7.1");
			Quantitytiming.appendChild(Quantitytiming1);
			
			Element Quantitytiming2= doc.createElement("ORC.7.2");
			Quantitytiming.appendChild(Quantitytiming2);
			
			Element Quantitytiming3= doc.createElement("ORC.7.3");
			Quantitytiming.appendChild(Quantitytiming3);
			
			Element Desiredappointmentdate = doc.createElement("ORC.7.4");
			Desiredappointmentdate.appendChild(doc.createTextNode(""));//dynamic//NA(20140212105500)
			Quantitytiming.appendChild(Desiredappointmentdate);
							
			Element Quantitytiming5= doc.createElement("ORC.7.5");
			Quantitytiming.appendChild(Quantitytiming5);
			
			Element Quantitytiming6= doc.createElement("ORC.7.6");
			Quantitytiming.appendChild(Quantitytiming6);
			
			Element Priority = doc.createElement("ORC.7.7");
			if(episode.getPriority()!=null && episode.getPriority().equals((byte)1)){
				Priority.appendChild(doc.createTextNode("S"));
			}else{
				Priority.appendChild(doc.createTextNode("R"));//dynamic//((1)S-Stat ,U-Urgent,(0)R-Routine)
			}
			Quantitytiming.appendChild(Priority);

			
			Element Datetimeoftransaction= doc.createElement("ORC.9");
			ORC.appendChild(Datetimeoftransaction);
			Element Datetimeoftransactionv = doc.createElement("ORC.9.1");
			if(episode.getGeneratedDate()!=null){
				Datetimeoftransactionv.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//epi genrtd date(20140212095500)
			}else{
				Datetimeoftransactionv.appendChild(doc.createTextNode(""));
			}
			Datetimeoftransaction.appendChild(Datetimeoftransactionv);
			
			Element Enteredby= doc.createElement("ORC.10");
			ORC.appendChild(Enteredby);
			
			Element Verifiedby= doc.createElement("ORC.11");
			ORC.appendChild(Verifiedby);
			
			
			Element Orderingprovider= doc.createElement("ORC.12");
			ORC.appendChild(Orderingprovider);
			
			Element StaffIDoftherequestor = doc.createElement("ORC.12.1");//Attending Dr Id
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode()!=null){
				StaffIDoftherequestor.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmpCode().toString()));
			}else{
				StaffIDoftherequestor.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(StaffIDoftherequestor);
			
			Element familyname = doc.createElement("ORC.12.2");//Na
			if(episode.getEpisodeDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				familyname.appendChild(doc.createTextNode(episode.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().toString()));
			}else{
				familyname.appendChild(doc.createTextNode(""));
			}
			Orderingprovider.appendChild(familyname);
			
			Element Entererslocation= doc.createElement("ORC.13");
			ORC.appendChild(Entererslocation);
			
			Element Callbackphonenumber= doc.createElement("ORC.14");
			ORC.appendChild(Callbackphonenumber);
			
			
			Element Ordereffectivedatetime= doc.createElement("ORC.15");
			ORC.appendChild(Ordereffectivedatetime);
			
			Element Ordercontrolcodereason= doc.createElement("ORC.16");
			ORC.appendChild(Ordercontrolcodereason);
			Element Ordercontrolcodereasonv = doc.createElement("ORC.16.1");
			if(episode.getReasonForProcedures()!=null){
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(episode.getReasonForProcedures()));//dynamic//Reasn for procedure
			}else{
				Ordercontrolcodereasonv.appendChild(doc.createTextNode(""));
			}
			Ordercontrolcodereason.appendChild(Ordercontrolcodereasonv);
			
			
			Element Enteringorganization= doc.createElement("ORC.17");
			ORC.appendChild(Enteringorganization);
			Element Enteringorganizationv = doc.createElement("ORC.17.1");
			Enteringorganizationv.appendChild(doc.createTextNode("CH"));
			Enteringorganization.appendChild(Enteringorganizationv);
			
			Element Enteringdevice= doc.createElement("ORC.18");
			ORC.appendChild(Enteringdevice);
			Element Enteringdevicev = doc.createElement("ORC.18.1");
			Enteringdevicev.appendChild(doc.createTextNode("CHL-TRAIN-02"));
			Enteringdevice.appendChild(Enteringdevicev);
			

			Element OBR = doc.createElement("OBR");
			HL7Message.appendChild(OBR);

			Element SetIDobservationrequest= doc.createElement("OBR.1");
			OBR.appendChild(SetIDobservationrequest);
			Element SetIDobservationrequestv = doc.createElement("OBR.1.1");
			SetIDobservationrequestv.appendChild(doc.createTextNode("1"));
			SetIDobservationrequest.appendChild(SetIDobservationrequestv);

			Element Placeordernumber= doc.createElement("OBR.2");
			OBR.appendChild(Placeordernumber);
			
			
			Element HISprocedureID = doc.createElement("OBR.2.1");//RDB+service renderId
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				HISprocedureID.appendChild(doc.createTextNode(orderNo));
			}else{
				HISprocedureID.appendChild(doc.createTextNode(""));
			}
			Placeordernumber.appendChild(HISprocedureID);
			
											
			Element Filleordernumber= doc.createElement("OBR.3");
			if(episode.getServiceRenderedId()!=null){
				String orderNo	=	"RDB"+episode.getServiceRenderedId();
				Filleordernumber.appendChild(doc.createTextNode(orderNo));//dynamic lnth:HIS orderid//
			}else{
				Filleordernumber.appendChild(doc.createTextNode(""));//dynamic lnth:HIS orderid//
			}
			OBR.appendChild(Filleordernumber);
			
			
			Element UniversalserviceID= doc.createElement("OBR.4");
			OBR.appendChild(UniversalserviceID);
			Element Procedurecode = doc.createElement("OBR.4.1");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
				Procedurecode.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));//dynamic//material id
			}else{
				Procedurecode.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Procedurecode);
			Element Proceduredescription = doc.createElement("OBR.4.2");
			if(episode.getMsMatServiceHeaderSpTbl()!=null && episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
				Proceduredescription.appendChild(doc.createTextNode(episode.getMsMatServiceHeaderSpTbl().getMaterialDesc()));//dynamic//material id
			}else{
				Proceduredescription.appendChild(doc.createTextNode(""));
			}
			UniversalserviceID.appendChild(Proceduredescription);
			
			
			
			Element Priority5= doc.createElement("OBR.5");
			OBR.appendChild(Priority5);
			
							
			Element Requesteddatetime= doc.createElement("OBR.6");
			OBR.appendChild(Requesteddatetime);	
			
			Element Requesteddatetimev = doc.createElement("OBR.6.1");
			Requesteddatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//Empty(20140211218000)
			Requesteddatetime.appendChild(Requesteddatetimev);
			
			
			
			Element observationdatetime= doc.createElement("OBR.7");
			OBR.appendChild(observationdatetime);	
			
			Element observationdatetimev = doc.createElement("OBR.7.1");
			observationdatetimev.appendChild(doc.createTextNode(sdf1.format(currDate)));//dynamic//empty(20140211218000)
			observationdatetime.appendChild(observationdatetimev);
			
			
			
			Element observationenddatetime= doc.createElement("OBR.8");
			OBR.appendChild(observationenddatetime);
			
			Element Collectionvolume= doc.createElement("OBR.9");
			OBR.appendChild(Collectionvolume);
			
			Element Collectoridentifier= doc.createElement("OBR.10");
			OBR.appendChild(Collectoridentifier);
			
			
			Element Specimenactioncode= doc.createElement("OBR.11");
			OBR.appendChild(Specimenactioncode);
			
			Element Dangercode= doc.createElement("OBR.12");
			OBR.appendChild(Dangercode);	
			
			Element RISKS = doc.createElement("OBR.12.1");
			if(episode.getRemarks()!=null){
				RISKS.appendChild(doc.createTextNode(episode.getRemarks()));//dynamic//remarks
			}else{
				RISKS.appendChild(doc.createTextNode(""));
			}
			Dangercode.appendChild(RISKS);
			
			
			List<PatientDiagnosisTbl> diag	=	util.tableDetailsOrderByIdForString("PatientDiagnosisTbl","episodeDetailsTbl.episodeId",episode.getEpisodeDetailsTbl().getEpisodeId(),"diagnosisType","Provisional","","","generatedDate","desc");
			String diagnosis				=	"";
			if(diag!=null){
				for(PatientDiagnosisTbl diagObj : diag){
					if(diagObj.getMasterIcdCodesTbl()!=null && diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc()!=null && !diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}else{
							diagnosis	=	diagnosis+","+diagObj.getMasterIcdCodesTbl().getIcdCodeLongDesc();
						}
					}
					if(diagObj.getDescription()!=null && !diagObj.getDescription().equals("")){
						if(diagnosis.equals("")){
							diagnosis	=	diagObj.getDescription();
						}else{
							diagnosis	=	diagnosis+";"+diagObj.getDescription();
						}
					}
				}
			}
			Element Relevantclinicalinformation= doc.createElement("OBR.13");
			OBR.appendChild(Relevantclinicalinformation);	
			Element suspecteddiagnosis = doc.createElement("OBR.13.1");
			if(!diagnosis.equals("")){
				
				suspecteddiagnosis.appendChild(doc.createTextNode(diagnosis));
			}else{
				suspecteddiagnosis.appendChild(doc.createTextNode(""));
			}
			Relevantclinicalinformation.appendChild(suspecteddiagnosis);
			
			
			Element Specimenreceiveddatetime= doc.createElement("OBR.14");
			OBR.appendChild(Specimenreceiveddatetime);
			
			Element Specimensource= doc.createElement("OBR.15");
			OBR.appendChild(Specimensource);
			
			Element Orderingprovider1= doc.createElement("OBR.16");
			OBR.appendChild(Orderingprovider1);
			
			Element Ordercallbackphonenumber= doc.createElement("OBR.17");
			OBR.appendChild(Ordercallbackphonenumber);
			
			Element Placerfield1= doc.createElement("OBR.18");
			OBR.appendChild(Placerfield1);
			
			Element Placerfield2= doc.createElement("OBR.19");
			OBR.appendChild(Placerfield2);
			
			Element Fillerfield1= doc.createElement("OBR.20");
			OBR.appendChild(Fillerfield1);
			
			Element Fillerfield2= doc.createElement("OBR.21");
			OBR.appendChild(Fillerfield2);
			
			Element Resultsreport= doc.createElement("OBR.22");
			OBR.appendChild(Resultsreport);
			
			Element Chargetopractice= doc.createElement("OBR.23");
			OBR.appendChild(Chargetopractice);
			
			Element DiagnosticservicesectionID= doc.createElement("OBR.24");
			OBR.appendChild(DiagnosticservicesectionID);
			
			Element Resultstatus= doc.createElement("OBR.25");
			OBR.appendChild(Resultstatus);
			
			Element Parentresult= doc.createElement("OBR.26");
			OBR.appendChild(Parentresult);
			
			Element Quantityortiming= doc.createElement("OBR.27");//dynamic//empty
			OBR.appendChild(Quantityortiming);
				
			// write the content into xml file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			DOMSource source = new DOMSource(doc);
			
			
			
			String path1			=	System.getProperty("java.io.tmpdir");//Getting System Temp Folder Location
			String uploadFileName	=	"RAD".concat(sdf2.format(currDate).concat(".txt"));//cuurdate.txt
			StreamResult result 	= new StreamResult(new File(path1,uploadFileName));

	        transformer.transform(source, result);
			
			/*
			 * Transfer To FTP Sender Folder
			 */
			FTPClient client = new FTPClient();
	        FileInputStream fis = null;
	        try {
	        	String ipAddress	=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpURL");
	        	String userName		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","userName");
	        	String password		=	util.getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties","ftpPassword");
	            
	            client.connect(ipAddress);//FTP URL
	            boolean login	=	client.login(userName, password);//FTP loginId,Password
	            if(login){
	            	
	            	//
	                // Create an InputStream of the file to be uploaded
	                //
	            	String OS = System.getProperty("os.name", "generic").toLowerCase();
	            	String filePath="";
	            	if(OS.indexOf("nux") >= 0){
	            		filePath = System.getProperty("java.io.tmpdir")+"/"+uploadFileName;
	            	}else{
	            		filePath = System.getProperty("java.io.tmpdir")+uploadFileName;
	            	}
	            	
	                fis = new FileInputStream(filePath);
	                //
	                // Store file to server
	                //
	                boolean uploaded	=	client.storeFile(uploadFileName, fis);
	                if (uploaded) {  
	                	  
	                	fis.close();
	                	File del	=	new File(System.getProperty("java.io.tmpdir"),uploadFileName);
	                	boolean delFlag	=	del.delete();
	                	if(delFlag){
	                		
	                	}else{
	                		
	                	}
	                } else {  
	                	  
	                }
	            }
	            client.logout();
	        } catch (IOException e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	                client.disconnect();
	            } catch (IOException e) {
	                e.printStackTrace();
	                log.error(e);
	            }
	        }
 
		 } catch (Exception pce) {
			pce.printStackTrace();
			log.error(pce);
		 } 
		 return true;
	}
	/**
	 * @param episodeServiceId
	 * @return
	 */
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
	/**
	 * @param episodeServiceId
	 * @return
	 */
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
	/**
	 * to Update TurnAroundNurse table
	 * @param patId
	 * @param epiId
	 * @param tatId
	 * @param status
	 * @return
	 */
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
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status) {
		
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"" ).executeUpdate();
			session.getTransaction().commit();
		} 
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return i;
	}
	
	//search close episode dao
	
	public EntityWithPageCount searchClosedEpisode(Date fromDate,Date toDate,String patientId,String deptId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.status = 'close' and e.episodeType!='diag'");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"' ");
			}
			if(deptId!=null && !deptId.equals("") ){
				queryBuf.append(" and e.empDetailsTbl.masterDepartmentTblByDeptId.deptId='"+deptId+"' ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%'))");
			}//  modifed for change based on the column sorting.(BY Anil kumar). 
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
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+""); 
					break;	
				case 7:
					queryBuf.append(" order by e.generatedDate "+sortDirection+""); 
					break;	
				case 8:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where e.status = 'close' and e.episodeType!='diag'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(patientId!=null && !patientId.equals("")){
				queryBuf1.append(" and e.patientDetailsTbl.patientId='"+patientId+"' ");
			}
			if(deptId!=null && !deptId.equals("")){
				queryBuf1.append(" and e.empDetailsTbl.masterDepartmentTblByDeptId.deptId='"+deptId+"' ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ( (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, size);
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
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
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
	
	//for token payer
	public long getTokenProcessCp(Long empId,String date,String episodeType){
		Session session = HibernateUtil.getSessionFactory().openSession();
		long values1=0;
		ArrayList list = null;
		try {
			session.beginTransaction();
			Query query = (Query) session.createSQLQuery("select count(tat_id) from turn_around_cons_tbl tact,episode_details_tbl edt,episode_payer_plan_tbl eppt where tact.episode_id = edt.episode_id and edt.episode_type = '"+episodeType+"'  and tact.doctor_id = '"+empId+"' and edt.episode_id = eppt.episode_id and eppt.active_payer = 1 and  "+util.getDateFunction()+"(tact.generated_date)='"+date+"'  ");
			
			list =  (ArrayList)query.list();
			
			if(list!=null && list.size()!=0){
				 Iterator iter = list.iterator();
			      while (iter.hasNext()) {
			    	  values1=Long.parseLong(iter.next().toString());
			      }
			}
			
			}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
			}finally{
				if(session.isOpen()){session.close();}
			}
			return values1;
		}
	
	//CASH
	public long getTokenProcess(Long empId,String date,String episodeType){
		Session session = HibernateUtil.getSessionFactory().openSession();
		long values1=0; 
		ArrayList list = null;
		try {
			session.beginTransaction();
			Query query = (Query) session.createSQLQuery("select count(tat_id) from turn_around_cons_tbl tact,episode_details_tbl edt,episode_payer_plan_tbl eppt where tact.episode_id = edt.episode_id and edt.episode_type = '"+episodeType+"'  and tact.doctor_id = '"+empId+"' and edt.episode_id = eppt.episode_id and eppt.active_payer = 1 and  "+util.getDateFunction()+"(tact.generated_date)='"+date+"'  ");
			list =  (ArrayList)query.list();
			
			if(list!=null && list.size()!=0){
				 Iterator iter = list.iterator();
			      while (iter.hasNext()) {
			    	  values1=Long.parseLong(iter.next().toString());
			      }
			}
			}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
			}finally{
				if(session.isOpen()){session.close();}
			}
			return values1;
		}
	
	//Added By Ashok for doctor count 
	public long getTokenProcess1(Long empId,String date,String episodeType){
		Session session = HibernateUtil.getSessionFactory().openSession();
		long values1=0; 
		ArrayList list = null;
		try {
			session.beginTransaction();
//			Query query = (Query) session.createSQLQuery("select count(doctor_id) from turn_around_cons_tbl tact,episode_details_tbl edt, emp_details_tbl emdt  where tact.episode_id = emdt.employee_id  and edt.episode_type = '"+episodeType+"'  and tact.doctor_id = '"+empId+"' and eppt.active_payer = 1 and  "+util.getDateFunction()+"(tact.generated_date)='"+date+"'  ");
			list				=	(ArrayList)session.createQuery("select count(e.empDetailsTbl.employeeId) from TurnAroundConsTbl e where e.empDetailsTbl.employeeId="+empId+" and e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeType='"+episodeType+"' and "+util.getDateFunction()+"(e.generatedDate)='"+date+"'").list();
			
			if(list!=null && list.size()!=0){
				 Iterator iter = list.iterator();
			      while (iter.hasNext()) {
			    	  values1=Long.parseLong(iter.next().toString());
			      }
			}
			}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
			}finally{
				if(session.isOpen()){session.close();}
			}
			return values1;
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
		String	Unit	=	"";
		String 	hsno		=	"";
		String	location	=	"";
		String	city		=	"";
		String	date		=	"";
		String	time		=	"";
		String referrelSource = "";
		String refSourceName = "";
		String doctorRegNo		="";
		String roomNo = "";
		byte[] barcode1;
		String barCodeConvert =null;
		try{
			PatientDetailsTbl	pat		=	null;
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getEpisodeId()!=null){
				episodeId		=		pbean.getEpisodeId();
			}
			
			
			//Added Unit start here 
			EpisodeDetailsTbl edt=(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",episodeId,0,0l);
			
			//Added Unit end here 
			
			EpisodePayerPlanTbl ept=(EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId", episodeId, "activePayer", "1");
		
			if(ept!=null){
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
				EmpDetailsTbl emp =(EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", "", 0, pbean.getEmpDetailsTbl().getEmployeeId());
				consultingDr	=		util.getDoctorFullName(emp);
			}
          
			if(pbean!=null && pbean.getEmpDetailsTbl()!=null && pbean.getEmpDetailsTbl().getEmpRegNum()!=null){
				doctorRegNo	=	pbean.getEmpDetailsTbl().getEmpRegNum();
			}
			if(pbean!=null && pbean.getEmpDetailsTbl()!=null && pbean.getEmpDetailsTbl().getRoomNumber()!=null){
				roomNo	=	pbean.getEmpDetailsTbl().getRoomNumber();
			}
			//added for Issue_111
			if(edt!=null && edt.getBarcode()!=null){
				barcode1=Base64.encodeBase64(edt.getBarcode());
				//barcode1.toString();
	        	barCodeConvert = new String(barcode1);    
			}
			//End for Issue_111
			java.util.Date	resultDate 	=	new java.util.Date(System.currentTimeMillis());
			SimpleDateFormat	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			
			com.lowagie.text.Document document 		=	new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 					=	 request.getRealPath("/")+"/Prints/Prescription"+pbean.getEpisodeId()+".pdf";

			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			///header logo part
			float[] headWidthsAdd={1f};
				        	PdfPTable taAdd = new PdfPTable(headWidthsAdd); // main table
				        	taAdd.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        	taAdd.setWidthPercentage(100);
				        	Paragraph paPara			=	new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
				        	Paragraph paPara1			=	new Paragraph(util.getStreetAddress()+" "+util.getMainAddress()+" "+util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
				        	paPara.setAlignment(Paragraph.ALIGN_CENTER);
				        	paPara1.setAlignment(Paragraph.ALIGN_CENTER);
				        	PdfPCell pa =	new PdfPCell(paPara);
							PdfPCell pa1 =	new PdfPCell(paPara1);
							pa.disableBorderSide(Rectangle.BOX);pa.setHorizontalAlignment(Paragraph.ALIGN_MIDDLE);
							pa1.disableBorderSide(Rectangle.BOX);pa1.setHorizontalAlignment(Paragraph.ALIGN_MIDDLE);
							pa.setPaddingTop(10);pa.setPaddingLeft(5);
							pa1.setPaddingLeft(33);
							pa1.setPaddingBottom(5);
							//taAdd.addCell(pa);
							//taAdd.addCell(pa1);
							

							
				        	float[] headWidthsLogo={1f};
				        	PdfPTable taLogo = new PdfPTable(headWidthsLogo); // main table
				        	taLogo.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        	taLogo.setWidthPercentage(100);
				        
				        	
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
					    	
					    	Image qrimgHN;
					    	qrimgHN = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
							qrimgHN.scaleToFit(50, 50);
							qrimgHN.setAlignment(Image.RIGHT);
							PdfPCell n11HHImgN = new PdfPCell();
					    	n11HHImgN.setBorder(PdfPCell.NO_BORDER);
					    	n11HHImgN.setFixedHeight(60f);
					    	n11HHImgN.addElement(qrimgHN);
					    	
					    	taLogo.addCell(n11HHImg);
					    	//taLogo.addCell(taAdd);
					    	//taLogo.addCell(n11HHImgN);
					    	
				        	document.add(taLogo);
				        	
							//barcode start here 
					            float[] widthBar={1f};
								PdfPTable tableBar = new PdfPTable(widthBar);
								tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								tableBar.setWidthPercentage(100);//barCodeConvert.getBytes()
								byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
								Image barCodeImage =Image.getInstance(imgCodeDecode);
								barCodeImage.scaleToFit(150, 100);
								PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
								PdfPCell  tableBar2  =new PdfPCell(new Paragraph(episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
								tableBar1.setFixedHeight(25);
								tableBar1.setPaddingTop(2);
								tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								tableBar1.disableBorderSide(Rectangle.BOX);
								tableBar2.disableBorderSide(Rectangle.BOX);
								tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
								tableBar2.setPaddingTop(0);
								tableBar2.setPaddingRight(60);
								tableBar.addCell(tableBar1);
								tableBar.addCell(tableBar2);
								document.add(tableBar);
								
					          //barcode end here 
				        	
				        	///header logo part
			String header ="OUT PATIENT CARD";
			Paragraph pForm			=	new Paragraph(header,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);

			float[] widthsBanner={1f};
			PdfPTable tableBanner = new PdfPTable(widthsBanner);
			tableBanner.setWidthPercentage(100);
			
			float[] widths={0.20f,0.05f,0.5f,0.20f,0.05f,0.5f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			PdfPCell a3 =	new PdfPCell(new Paragraph("OP No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell a6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			a1.disableBorderSide(Rectangle.BOX);
			a5.disableBorderSide(Rectangle.BOX);
			a2.disableBorderSide(Rectangle.BOX);
			a3.disableBorderSide(Rectangle.BOX);
			a6.disableBorderSide(Rectangle.BOX);
			a4.disableBorderSide(Rectangle.BOX);
			
			
			PdfPCell h1 =	new PdfPCell(new Paragraph("Age/Gender",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h2 =	new PdfPCell(new  Paragraph(""+age+" / "+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h3 =	new PdfPCell(new  Paragraph("Patient Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell h6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell h4 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			h1.disableBorderSide(Rectangle.BOX);
			h5.disableBorderSide(Rectangle.BOX);
			h2.disableBorderSide(Rectangle.BOX);
			h3.disableBorderSide(Rectangle.BOX);
			h6.disableBorderSide(Rectangle.BOX);
			h4.disableBorderSide(Rectangle.BOX);
			
			
			
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Date & Time  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b3 =	new PdfPCell(new  Paragraph("Unit",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell b6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell b4 =	new PdfPCell(new  Paragraph(""+Unit,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			b1.disableBorderSide(Rectangle.BOX);
			b5.disableBorderSide(Rectangle.BOX);
			b2.disableBorderSide(Rectangle.BOX);
			b3.disableBorderSide(Rectangle.BOX);
			b6.disableBorderSide(Rectangle.BOX);
			b4.disableBorderSide(Rectangle.BOX);
			
			
			PdfPCell f1 =	new PdfPCell(new Paragraph("Phone No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f5 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f2 =	new PdfPCell(new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f3 =	new PdfPCell(new  Paragraph("Address ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell f6 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell f4 =	new PdfPCell(new  Paragraph(""+hsno+""+location+""+city,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			
			f1.disableBorderSide(Rectangle.BOX);
			f5.disableBorderSide(Rectangle.BOX);
			f2.disableBorderSide(Rectangle.BOX);
			f3.disableBorderSide(Rectangle.BOX);
			f6.disableBorderSide(Rectangle.BOX);
			f4.disableBorderSide(Rectangle.BOX);
			
			PdfPCell c11 =	new PdfPCell(new  Paragraph("Consultant",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c15 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c12 =	new PdfPCell(new Paragraph(""+consultingDr.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c13 =	new PdfPCell(new  Paragraph("Department ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell c16 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell c14 =	new PdfPCell(new  Paragraph(""+hlckDept.toUpperCase(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			
			c11.disableBorderSide(Rectangle.BOX);
			c15.disableBorderSide(Rectangle.BOX);
			c12.disableBorderSide(Rectangle.BOX);
			c13.disableBorderSide(Rectangle.BOX);
			c16.disableBorderSide(Rectangle.BOX);
			c14.disableBorderSide(Rectangle.BOX);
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
			
			d11.disableBorderSide(Rectangle.BOX);
			d15.disableBorderSide(Rectangle.BOX);
			d12.disableBorderSide(Rectangle.BOX);
			d13.disableBorderSide(Rectangle.BOX);
			d16.disableBorderSide(Rectangle.BOX);
			d14.disableBorderSide(Rectangle.BOX);
			
			
			
			
			table.addCell(h3);//Patient name
			table.addCell(h6);
			table.addCell(h4);
			
			table.addCell(a3);//Episode id
			table.addCell(a6);
			table.addCell(a4);
			
			table.addCell(a1); //Patient ID
			table.addCell(a5);
			table.addCell(a2);
			
			table.addCell(h1);//gender age
			table.addCell(h5);
			table.addCell(h2);
			

			table.addCell(b1);// date time
			table.addCell(b5);
			table.addCell(b2);
			
			table.addCell(f1);//Phone
			table.addCell(f5);
			table.addCell(f2);
			
			table.addCell(f3);//address
			table.addCell(f6);
			table.addCell(f4);
			
			table.addCell(c13);//department
			table.addCell(c16);
			table.addCell(c14);
			
			table.addCell(b3);//Unit
			table.addCell(b6);
			table.addCell(b4);

			
			

			table.addCell(c11);// doctor
			table.addCell(c15);
			table.addCell(c12);
			
			if(referrelSource!= null && !referrelSource.equals("")){
				PdfPCell f11 =	new PdfPCell(new Paragraph("Ref",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell f51 =	new PdfPCell(new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f21 =	new PdfPCell(new  Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f31 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell f61 =	new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				PdfPCell f41 =	new PdfPCell(new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				
				f11.disableBorderSide(Rectangle.BOX);
				f11.disableBorderSide(Rectangle.BOX);
				f51.disableBorderSide(Rectangle.BOX);
				f21.disableBorderSide(Rectangle.BOX);
				f31.disableBorderSide(Rectangle.BOX);
				f61.disableBorderSide(Rectangle.BOX);
				f41.disableBorderSide(Rectangle.BOX);
				f41.disableBorderSide(Rectangle.BOX);
				
				table.addCell(f11);table.addCell(f51);
				table.addCell(f21);
				table.addCell(f31);table.addCell(f61);
				table.addCell(f41);
			}
			tableBanner.addCell(table);
			document.add(tableBanner);
			
			float[] widthss={0.75f};
			PdfPTable table2 = new PdfPTable(widthss);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			
			document.add(table2);
					float[] widthsDR={0.15f,0.85f};
					PdfPTable table1 = new PdfPTable(widthsDR);
					table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table1.setWidthPercentage(100);
					PdfPCell  k2  =new PdfPCell(new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  k3  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					k3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					table1.addCell(k2);
					table1.addCell(k3);
					
					//Rahiman added code start here
					PdfPCell  R1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					PdfPCell  R2  =new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
					R1.setPaddingTop(400);
					
					table1.addCell(R1);
					table1.addCell(R2);
					
				document.add(table1);
				
				float[] headWidthsLogoCutting={1f};
	        	PdfPTable taLogoCutting = new PdfPTable(headWidthsLogoCutting); // main table
	        	taLogo.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        	taLogo.setWidthPercentage(100);
	        
	        	Image qrimgHCutting;
				qrimgHCutting = Image.getInstance(request.getRealPath("/")+"/images/pdf/cuttingImage.jpg");
				qrimgHCutting.scaleToFit(600, 25);
				qrimgHCutting.setAlignment(Image.MIDDLE);
				PdfPCell n11HHImgCutting = new PdfPCell();
		    	n11HHImgCutting.setBorder(PdfPCell.NO_BORDER);
		    	n11HHImgCutting.setFixedHeight(30f);
		    	n11HHImgCutting.addElement(qrimgHCutting);
		    	
		    	taLogoCutting.addCell(n11HHImgCutting);
		    	document.add(taLogoCutting);
				
				document.add(taLogo);
				document.add(tableBanner); 
				//removed
				document.add(tableBar); 
				
				float[] widthSign={0.15f,0.85f};
				PdfPTable table11 = new PdfPTable(widthSign);
				table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table11.setWidthPercentage(100);
				PdfPCell  sign1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				PdfPCell  sign2  =new PdfPCell(new Paragraph("SIGNATURE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				sign1.disableBorderSide(Rectangle.BOX);
				sign2.disableBorderSide(Rectangle.BOX);
				table11.addCell(sign1);
				table11.addCell(sign2);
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
	public Integer getCountofPreviousEpisodes(String patientId) {
		int count =0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf  		= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' ");
			
			Long listSize	=	(Long)session.createQuery(queryBuf.toString()).uniqueResult();
			if(listSize!=null){
				count	=	listSize.intValue();
			}
			session.getTransaction().commit();
			//flag 				= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.clear();session.close();}
		}
		return count;
	}
	public Object getpaymentflag(String patientId,long empId){
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		Object[] obj			=	null;
		try{
			session.beginTransaction();
			obj = (Object[])session.createQuery("select paymentFlag,refundFlag,deleteFlag,msCustomerSpTbl.customerSpCode from EpisodeServiceRenderedTbl r where r.patientDetailsTbl.patientId='"+patientId+"'and r.episodeDetailsTbl.episodeType='opd' and r.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and r.empDetailsTblOnBehalfOrderBy="+empId+" and r.episodeDetailsTbl.masterVisitTypeTbl!='3' and serviceRenderedId in (select max(serviceRenderedId) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeType='opd' and e.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and e.empDetailsTblOnBehalfOrderBy="+empId+" and e.episodeDetailsTbl.masterVisitTypeTbl!='3') " ).setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.clear();session.close();}
		}
		return obj;
	}
//     department 
		public long getNoOfDaysWithDoctorAndSpecility(String deptId, String patientId, long  employee, int numberOfVisits) {
		    long noOfDays = 0;
		   Session session 			=	HibernateUtil.getSessionFactory().openSession();
		    try {
		    	 String hql = 
				            "SELECT COUNT(*) FROM ( " +
				            "    SELECT esrt.patient_id, " +
				            "           MAX(esrt.generated_time) AS generated_time, " +
				            "           esrt.payment_flag, " +
				            "           esrt.opfollow_up_flag " +
				            "    FROM episode_details_tbl edt " +
				            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
				            "    WHERE esrt.payment_flag = '1' " +
				            "    AND esrt.delete_flag = '1' " +
				            "    AND edt.episode_type = 'opd' " +
				            "    AND esrt.material_service_sp_id = 'DROP000021' " +
				            "    AND esrt.patient_id = :patientId " +
				            "    AND edt.consulting_dept_id = :deptId " +
				            "    AND edt.consulting_doctor_id = :employee " +
				            "    AND esrt.opfollow_up_flag = 1 " +
				            "    GROUP BY esrt.patient_id, esrt.payment_flag, esrt.opfollow_up_flag " +
				            "    UNION ALL " +
				            "    SELECT esrt.patient_id, " +
				            "           esrt.generated_time, " +
				            "           esrt.payment_flag, " +
				            "           esrt.opfollow_up_flag " +
				            "    FROM episode_details_tbl edt " +
				            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
				            "    WHERE esrt.payment_flag = '1' " +
				            "    AND esrt.delete_flag = '1' " +
				            "    AND esrt.opfollow_up_flag = 0 " +
				            "    AND edt.episode_type = 'opd' " +
				            "    AND edt.consulting_doctor_id = :employee " +
				            "    AND esrt.material_service_sp_id = 'DROP000021' " +
				            "    AND esrt.patient_id = :patientId " +
				            "    AND edt.consulting_dept_id = :deptId " +
				            "    AND esrt.generated_time > ( " +
				            "        SELECT MAX(a.generated_time) " +
				            "        FROM episode_service_rendered_tbl a " +
				            "        WHERE a.patient_id = esrt.patient_id " +
				            "        AND a.opfollow_up_flag = 1 " +
				            "         and a.delete_flag ='1'   "    +                    
				            "    ) " +
				            ") a";
		   Query query = session.createSQLQuery(hql);
		   query.setParameter("deptId", Integer.valueOf(deptId));
		   query.setParameter("patientId", patientId);
		   query.setParameter("employee", employee);
		   
		   List<Object> resultList = query.list();
		   if (!resultList.isEmpty()) {
		       noOfDays = ((Number) resultList.get(0)).longValue();
		   }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return noOfDays;
		}
//     employee with department . 
		public long getNoOfDaysWithDoctorAndSpecility(String consultingDoctorId, String patientId, String consultingDeptId) {
		    long patientCount = 0;
		    Session session = HibernateUtil.getSessionFactory().openSession();
		    try {
		    	String hql = 
				            "SELECT COUNT(*) FROM ( " +
				            "    SELECT esrt.patient_id, " +
				            "           MAX(esrt.generated_time) AS generated_time, " +
				            "           esrt.payment_flag, " +
				            "           esrt.opfollow_up_flag " +
				            "    FROM episode_details_tbl edt " +
				            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
				            "    WHERE esrt.payment_flag = '1' " +
				            "    AND esrt.delete_flag = '1' " +
				            "    AND edt.episode_type = 'opd' " +
				            "    AND esrt.material_service_sp_id = 'DROP000021' " +
				            "    AND esrt.patient_id = :patientId " +
				            "    AND edt.consulting_dept_id = :deptId " +
				            "    AND edt.consulting_doctor_id = :doctorId " +
				            "    AND esrt.opfollow_up_flag = 1 " +
				            "    GROUP BY esrt.patient_id, esrt.payment_flag, esrt.opfollow_up_flag " +
				            "    UNION ALL " +
				            "    SELECT esrt.patient_id, " +
				            "           esrt.generated_time, " +
				            "           esrt.payment_flag, " +
				            "           esrt.opfollow_up_flag " +
				            "    FROM episode_details_tbl edt " +
				            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
				            "    WHERE esrt.payment_flag = '1' " +
				            "    AND esrt.delete_flag = '1' " +
				            "    AND esrt.opfollow_up_flag = 0 " +
				            "    AND edt.episode_type = 'opd' " +
				            "    AND edt.consulting_doctor_id = :doctorId " +
				            "    AND esrt.material_service_sp_id = 'DROP000021' " +
				            "    AND esrt.patient_id = :patientId " +
				            "    AND edt.consulting_dept_id = :deptId " +
				            "    AND esrt.generated_time > ( " +
				            "        SELECT MAX(a.generated_time) " +
				            "        FROM episode_service_rendered_tbl a " +
				            "        WHERE a.patient_id = esrt.patient_id " +
				            "        AND a.opfollow_up_flag = 1 " +
				            "         and a.delete_flag ='1'   "    +   
				            "    ) " +
				            ") a";

		    	 Query query = session.createSQLQuery(hql);
		        query.setParameter("patientId", patientId);
		        query.setParameter("doctorId", Long.valueOf(consultingDoctorId)); // Cast to Long
		        query.setParameter("deptId", Integer.valueOf(consultingDeptId)); // Cast to Long
                 
		        List<Object> resultList = query.list();
				   if (!resultList.isEmpty()) {
					   patientCount = ((Number) resultList.get(0)).longValue();
				   }
		    } catch (Exception e) {
		        e.printStackTrace();
		      
		    }

		    return patientCount;
		}

//         service group
		public long getNoOfDaysWithPatient(String patientId , long employee ) {
		    long patientCount = 0;
		    Session session = HibernateUtil.getSessionFactory().openSession();
		    try {
		      String hql = 
			            "SELECT COUNT(*) FROM ( " +
			            "    SELECT esrt.patient_id, " +
			            "           MAX(esrt.generated_time) AS generated_time, " +
			            "           esrt.payment_flag, " +
			            "           esrt.opfollow_up_flag " +
			            "    FROM episode_details_tbl edt " +
			            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
			            "    WHERE esrt.payment_flag = '1' " +
			            "    AND esrt.delete_flag = '1' " +
			            "    AND edt.episode_type = 'opd' " +
			            "    AND esrt.material_service_sp_id = 'DROP000021' " +
			            "    AND esrt.patient_id = :patientId " +
			         
			            "    AND edt.consulting_doctor_id = :employee " +
			            "    AND esrt.opfollow_up_flag = 1 " +
			            "    GROUP BY esrt.patient_id, esrt.payment_flag, esrt.opfollow_up_flag " +
			            "    UNION ALL " +
			            "    SELECT esrt.patient_id, " +
			            "           esrt.generated_time, " +
			            "           esrt.payment_flag, " +
			            "           esrt.opfollow_up_flag " +
			            "    FROM episode_details_tbl edt " +
			            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
			            "    WHERE esrt.payment_flag = '1' " +
			            "    AND esrt.delete_flag = '1' " +
			            "    AND esrt.opfollow_up_flag = 0 " +
			            "    AND edt.episode_type = 'opd' " +
			            "    AND edt.consulting_doctor_id = :employee " +
			            "    AND esrt.material_service_sp_id = 'DROP000021' " +
			            "    AND esrt.patient_id = :patientId " +
			          
			            "    AND esrt.generated_time > ( " +
			            "        SELECT MAX(a.generated_time) " +
			            "        FROM episode_service_rendered_tbl a " +
			            "        WHERE a.patient_id = esrt.patient_id " +
			            "        AND a.opfollow_up_flag = 1 " +
			            "         and a.delete_flag ='1'   "    +   
			            "    ) " +
			            ") a";
		      Query query = session.createSQLQuery(hql);
		        query.setParameter("patientId", patientId);
		        query.setParameter("employee", employee);

		        List<Object> resultList = query.list();
				   if (!resultList.isEmpty()) {
					   patientCount = ((Number) resultList.get(0)).longValue();
				   }
		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return patientCount;
		}

		public String getMinGeneratedDate(String patientId) {
		    String minGeneratedDate = null;
		    Session session = HibernateUtil.getSessionFactory().openSession();
              // max date 
		    try {
		        String hql = "SELECT MIN(edt.generatedDate) " +
		                     "FROM EpisodeDetailsTbl edt " +
		                     "WHERE edt.patientDetailsTbl.patientId = :patientId";

		        Query query = session.createQuery(hql);
		        query.setParameter("patientId", patientId);
		        java.sql.Timestamp timestamp = (java.sql.Timestamp) query.uniqueResult();
		        if (timestamp != null) {
		            minGeneratedDate = timestamp.toLocalDateTime().toLocalDate().toString(); // Convert to LocalDate and format as String
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }
		    return minGeneratedDate;
		}
			// added  for the payment details ...
		public List<Object[]> getServicePackDetails(String materialServiceSpId, String rateTypeId, Long doctorId,Integer Department) {
			List<Object[]> resultList = null;

		    Session session = HibernateUtil.getSessionFactory().openSession();
		    try {
		        session.beginTransaction();
		        String hql = "select a.empDetailsTbl.employeeId, "
		                 + "a.charge, "
		                + "(select dept.departmentDesc from MasterDepartmentTbl dept where dept.deptId = a.masterDepartmentTbl.deptId) as departmentDesc, "
		                + "(select rate.rateTypeDesc from MasterRateTypeTbl rate where rate.rateTypeId = a.masterRateTypeTbl.rateTypeId ) as rateTypeDesc "
		                + "from MsServicePackRateTbl a "
		                + "where a.msMatServiceHeaderSpTbl.materialServiceSpId = :materialServiceSpId "
		                + "and a.validTo is null "
		                + "and a.masterRateTypeTbl.rateTypeId = 1 "
		                + "and a.empDetailsTbl.employeeId = :doctorId  " 
		        	    + "and a.masterDepartmentTbl.deptId = :Department";

		        Query query = session.createQuery(hql);
		        query.setParameter("materialServiceSpId", materialServiceSpId);
		        query.setParameter("doctorId", doctorId);
		        query.setParameter("Department", Department);
		        
		        resultList = query.list();

		        session.getTransaction().commit();
		    } catch (Exception e) {
		    	 e.printStackTrace();
		        session.getTransaction().rollback();
		    } finally {
		        if (session.isOpen()) {
		            session.close();
		        }
		    }
		    return resultList;
		}	//payment condition 
		public long getPatientFollowUpCount(String patientId, long empId1) {
		    long count = 0;
		    Session session = HibernateUtil.getSessionFactory().openSession();

		    try {
		        String sql = 
		            "SELECT COUNT(*) FROM ( " +
		            "    SELECT esrt.patient_id, " +
		            "           MAX(esrt.generated_time) AS generated_time, " +
		            "           esrt.payment_flag, " +
		            "           esrt.opfollow_up_flag " +
		            "    FROM episode_details_tbl edt " +
		            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
		            "    WHERE esrt.payment_flag = '1' " +
		            "    AND esrt.delete_flag = '1' " +
		            "    AND edt.episode_type = 'opd' " +
		            "    AND esrt.material_service_sp_id = 'DROP000021' " +
		            "    AND esrt.patient_id = :patientId " +
		            "    AND esrt.opfollow_up_flag = 1 " +
		            "    GROUP BY esrt.patient_id, esrt.payment_flag, esrt.opfollow_up_flag " +
		            "    UNION ALL " +
		            "    SELECT esrt.patient_id, " +
		            "           esrt.generated_time, " +
		            "           esrt.payment_flag, " +
		            "           esrt.opfollow_up_flag " +
		            "    FROM episode_details_tbl edt " +
		            "    JOIN episode_service_rendered_tbl esrt ON edt.episode_id = esrt.episode_id " +
		            "    WHERE esrt.payment_flag = '1' " +
		            "    AND esrt.delete_flag = '1' " +
		            "    AND esrt.opfollow_up_flag = 0 " +
		            "    AND edt.episode_type = 'opd' " +
		            "    AND esrt.on_behalf_ordered_by = :employee " +
		            "    AND esrt.material_service_sp_id = 'DROP000021' " +
		            "    AND esrt.patient_id = :patientId " +
		            "    AND esrt.generated_time > ( " +
		            "        SELECT MAX(a.generated_time) " +
		            "        FROM episode_service_rendered_tbl a " +
		            "        WHERE a.patient_id = esrt.patient_id " +
		            "        AND a.opfollow_up_flag = 1 " +
		            "    ) " +
		            ") a";

		        Query query = session.createSQLQuery(sql);
		        query.setParameter("patientId", patientId);
		        query.setParameter("employee", empId1);
		        Object result = query.uniqueResult();
		        if (result != null) {
		            count = ((Number) result).longValue(); // Convert to long
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return count;
		}
		public long getNoOfDaysWithPreviousSameConsultation1(long empId,String patientId,int validityLimitIndays,int noOfConsultationLinit,String customerSpCode){
			log.info("-------------getNoOfDaysWithPreviousSameConsultation--------------------");
			long noOfDays=0;
			Session session 			=	HibernateUtil.getSessionFactory().openSession();
			ExpiryDateCheck  edc  		=  new   ExpiryDateCheck();
			try{
				session.beginTransaction();
				SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
				long serverTime			=	System.currentTimeMillis();
				Date resultDate			=	new Date(serverTime);
				Calendar currCal 			=	Calendar.getInstance();
				currCal.setTime(resultDate);
				currCal.add(Calendar.DAY_OF_YEAR, 1);
				Date nextDay 		= 	currCal.getTime();
				ArrayList list			=	(ArrayList)session.createQuery("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeType='opd' and episodeServiceRenderedTbl.msCustomerSpTbl.customerSpCode='"+customerSpCode+"' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and NVL(fullDoctorFee,'0')='1' order by generatedDate desc").setMaxResults(1).list();
				Date fullFeeDate		=	null;
				if(list!=null && list.size()>0){
					fullFeeDate			=	(Date)list.get(0);
				}
				if(fullFeeDate!=null && !fullFeeDate.equals("")){
					Calendar currCalf 			=	Calendar.getInstance();
					currCalf.setTime(fullFeeDate);
					Long diffDays  = edc.dateDifferenceWithOrderDate2(currCalf.getTime(), nextDay);
					if(diffDays<0){
	                	diffDays=Math.abs(diffDays);
	                }
					if(diffDays!=null && diffDays>=0 &&  diffDays<=21){
						Long noOfVisits	=	(Long)session.createQuery("select count(tatId) from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and episodeDetailsTbl.episodeType='opd' and episodeServiceRenderedTbl.msCustomerSpTbl.customerSpCode='"+customerSpCode+"' and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and generatedDate >= '"+sdf.format(fullFeeDate)+"' and generatedDate < '"+sdf.format(nextDay)+"' and patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
						if(noOfVisits.intValue()>0 ){ // && noOfVisits.intValue() <= noOfConsultationLinit
							noOfDays=21;
						}else{
							noOfDays=0;
						}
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
			return noOfDays;
		}
		public long getNoOfDaysWithPreviousSameConsultation2(long empId,String patientId,int validityLimitIndays,int a,String customerSpCode,int medicalDispId){
			log.info("-------------getNoOfDaysWithPreviousSameConsultation--------------------");
			long noOfDays=0;
			Session session 			=	HibernateUtil.getSessionFactory().openSession();
			ExpiryDateCheck  edc  		=  new   ExpiryDateCheck();
			try{
				session.beginTransaction();
				SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
				long serverTime			=	System.currentTimeMillis();
				Date resultDate			=	new Date(serverTime);
				Calendar currCal 			=	Calendar.getInstance();
				currCal.setTime(resultDate);
				currCal.add(Calendar.DAY_OF_YEAR, 1);
				Date nextDay 		= 	currCal.getTime();
				
				/*Calendar cal = Calendar.getInstance();
		        cal.setTime(nextDay);
		        cal.set(Calendar.HOUR_OF_DAY, 0);
		        cal.set(Calendar.MINUTE, 0);
		        cal.set(Calendar.SECOND, 0);
		        cal.set(Calendar.MILLISECOND, 0);*/
				//cal7.add( Calendar.DAY_OF_YEAR, -7);
				//Date sevenDaysAgo 		= 	cal7.getTime();
				//log.info("current date----"+resultDate+"----sevenDaysAgo----"+sevenDaysAgo);
				//Calendar cal15 			= 	Calendar.getInstance();
				//cal15.setTime(resultDate);
				//cal15.add( Calendar.DAY_OF_YEAR, -15);
				//Date fifteenDaysAgo 	= 	cal15.getTime();
				
				//ArrayList list			=	(ArrayList)session.createQuery("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeType='opd' and NVL(fullDoctorFee,'0')='1' order by generatedDate desc").setMaxResults(1).list();
				//ArrayList list			=	(ArrayList)session.createQuery("select generatedDate from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeType='opd' and episodeServiceRenderedTbl.msCustomerSpTbl.customerSpCode='"+customerSpCode+"' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and NVL(fullDoctorFee,'0')='1' order by generatedDate desc").setMaxResults(1).list();
				
				//ArrayList list			=	(ArrayList)session.createQuery("select generatedDate from TurnAroundConsTbl where medicalDisciplineId.medicalDisciplineId="+medicalDispId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeType='opd' and episodeServiceRenderedTbl.msCustomerSpTbl.customerSpCode='"+customerSpCode+"' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and NVL(fullDoctorFee,'0')='1' order by generatedDate desc").setMaxResults(1).list();
				ArrayList list			=	(ArrayList)session.createQuery("select generatedDate from TurnAroundConsTbl where medicalDisciplineId.medicalDisciplineId="+medicalDispId+" and patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeType='opd'  and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and NVL(fullDoctorFee,'0')='1' order by generatedDate desc").setMaxResults(1).list();
				
				Date fullFeeDate		=	null;
				if(list!=null && list.size()>0){
					fullFeeDate			=	(Date)list.get(0);
				}
				log.info("===============fullFeeDate========================"+fullFeeDate+"-----patientId----"+patientId);
				//log.info("current date----"+resultDate+"----fifteenDaysAgo----"+fifteenDaysAgo);
				if(fullFeeDate!=null && !fullFeeDate.equals("")){
					Calendar currCalf 			=	Calendar.getInstance();
					currCalf.setTime(fullFeeDate);
					
					/*Calendar cal1 = Calendar.getInstance();
			        cal1.setTime(fullFeeDate);
			        cal1.set(Calendar.HOUR_OF_DAY, 0);
			        cal1.set(Calendar.MINUTE, 0);
			        cal1.set(Calendar.SECOND, 0);
			        cal1.set(Calendar.MILLISECOND, 0);*/
					//currCalf.add( Calendar.DAY_OF_YEAR, -1);
					//Long diffDays  = edc.dateDifferenceWithOrderDate2(cal1.getTime(), cal.getTime());
					Long diffDays  = edc.dateDifferenceWithOrderDate2(currCalf.getTime(), nextDay);
					if(diffDays<0){
	                	diffDays=Math.abs(diffDays);
	                }
					log.info("===============diffDays==================="+diffDays+"-----patientId----"+patientId);
					if(diffDays!=null && diffDays>=0 && diffDays<=21){
						/*Calendar cal1 = Calendar.getInstance();
				        cal1.setTime(nextDay);
				        cal1.add( Calendar.DAY_OF_YEAR, -1);*/
						//from full date to current date
						//Long noOfVisits	=	(Long)session.createQuery("select count(tatId) from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and episodeDetailsTbl.episodeType='opd' and generatedDate >= '"+sdf.format(fullFeeDate)+"' and generatedDate < '"+sdf.format(nextDay)+"' and patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
						//Long noOfVisits	=	(Long)session.createQuery("select count(tatId) from TurnAroundConsTbl where medicalDisciplineId.medicalDisciplineId="+medicalDispId+" and episodeDetailsTbl.episodeType='opd' and episodeServiceRenderedTbl.msCustomerSpTbl.customerSpCode='"+customerSpCode+"' and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and generatedDate >= '"+sdf.format(fullFeeDate)+"' and generatedDate < '"+sdf.format(nextDay)+"' and patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
						Long noOfVisits	=	(Long)session.createQuery("select count(tatId) from TurnAroundConsTbl where medicalDisciplineId.medicalDisciplineId="+medicalDispId+" and episodeDetailsTbl.episodeType='opd'  and episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and episodeServiceRenderedTbl.paymentFlag=1  and episodeServiceRenderedTbl.deleteFlag=1 and generatedDate >= '"+sdf.format(fullFeeDate)+"' and generatedDate < '"+sdf.format(nextDay)+"' and patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
						log.info("==============noOfVisits================="+noOfVisits+"-----patientId----"+patientId);
				if(noOfVisits.intValue()>0 ){ // && noOfVisits.intValue() <= noOfConsultationLinit
							noOfDays=21;
						}else{
							noOfDays=0;
						}
					}/*else if(diffDays!=null && diffDays>7 && diffDays<=15){
						//fullFeeDate + 8 days to current date
						Calendar currCal1 			=	Calendar.getInstance();
						currCal1.setTime(fullFeeDate);
						currCal1.add( Calendar.DAY_OF_YEAR, 8);
						Date eighthDay 		= 	currCal1.getTime();
						Long noOfVisits		=	(Long)session.createQuery("select count(tatId) from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and episodeDetailsTbl.episodeType='opd' and generatedDate >= '"+sdf.format(eighthDay)+"' and generatedDate < '"+sdf.format(nextDay)+"'  and patientDetailsTbl.patientId='"+patientId+"'").uniqueResult();
						System.out.println("==============noOfVisits in 15================="+noOfVisits);
						if(noOfVisits.intValue()==0 ){
							noOfDays=15;
						}else{
							noOfDays=0;
						}
						log.info("==================15 days======================----patientId----"+patientId);
						noOfDays=15;
					}*/
					/*List list7=session.createQuery("from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and "+util.getDateFunction()+"(generatedDate) between '"+sdf.format(sevenDaysAgo)+"' and '"+sdf.format(resultDate)+"' and patientDetailsTbl.patientId='"+patientId+"'").list();
					if(list7.size()>0 && list7.size()<=3){
						noOfDays=7;
					}else{
						List list15=session.createQuery("from TurnAroundConsTbl where empDetailsTbl.employeeId="+empId+" and "+util.getDateFunction()+"(generatedDate) between '"+sdf.format(fifteenDaysAgo )+"' and '"+sdf.format(sevenDaysAgo)+"' and patientDetailsTbl.patientId='"+patientId+"'").list();
						if(list15.size()>0 && list15.size()<2){
							noOfDays=15;
						}
					}*/
				}
				log.info("No Of Days--------"+noOfDays+"-----patientId----"+patientId);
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
			return noOfDays;
		}
		public ArrayList getEpisodeTypeTcDetails(String pat ,String epId) {
			
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag>0 and es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='tc'").list();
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
}