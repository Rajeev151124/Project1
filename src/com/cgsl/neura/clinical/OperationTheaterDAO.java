package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AnesthesiaIntraOpTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IntraOpCheckListTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.NursingIntraOpTbl;
import com.cgsl.neura.bean.NursingPostOpTbl;
import com.cgsl.neura.bean.NursingPreOpTbl;
import com.cgsl.neura.bean.OtPoaTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.PacuDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PatientSurgicalHistoryTbl;
import com.cgsl.neura.bean.PreAnesthesiaCheckupTbl;
import com.cgsl.neura.bean.PreOpChecklistTbl;
import com.cgsl.neura.bean.SurgeonNotesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class OperationTheaterDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(OperationTheaterDAO.class);

	/**
	 * Getting OT Scheduled Patient In patientOTSFS
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<OtShedulingTbl> searchOTPatient(Date fromDate,Date toDate) {
		
		ArrayList<OtShedulingTbl> list			=	new ArrayList<OtShedulingTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session =null;
		try {
			 session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"from OtShedulingTbl e where e.status='Booked' ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry				= 	qry+" and e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry					=	qry+ " order by e.otShedulingId desc"; 
			list				=	(ArrayList<OtShedulingTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return list;
	}
	
	public EntityWithPageCount searchOT(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		List<OtShedulingTbl> screeningList		= 	null;
		List<OtShedulingTbl> screeningListSize 	= 	null;
		Session session=null;
		try{
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from OtShedulingTbl e where e.status='Booked' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.dob) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OtShedulingTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	/**
	 * To Check Anesthesia CheckUp done for patient Today
	 * @param patId
	 * @return
	 */
	public int checkAnesthesiaCheckUp(String patId,String currentDate,String dateFunction) {
		
		int count				=	0;
		ArrayList<PreAnesthesiaCheckupTbl> list	= 	new ArrayList<PreAnesthesiaCheckupTbl>();
		Session session=null;
		try {
		    session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'");
			list 				=	(ArrayList<PreAnesthesiaCheckupTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting PreAnesthesia CheckUp Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public PreAnesthesiaCheckupTbl getPreAnesthesiaDetails(String patId,String epiId,String currentDate,String dateFunction) {
		
		PreAnesthesiaCheckupTbl bean			=	new PreAnesthesiaCheckupTbl();
		Session session=null;
		try {
			 session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(PreAnesthesiaCheckupTbl)session.createQuery("from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"' and "+dateFunction+"(operationDate) ='"+currentDate+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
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
	 * getting Review Of System Details for patient 
	 * @param patId
	 * @return
	 */
	public ArrayList getROSDetails(String patId) {
		
		ArrayList<PatientReviewOfSystemsTbl> list	= 	new ArrayList<PatientReviewOfSystemsTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientReviewOfSystemsTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId = (select episodeId from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patId+"' and status='open') ");
			list 				=	(ArrayList<PatientReviewOfSystemsTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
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
	 * getting General Examination Details for patient 
	 * @param patId
	 * @return
	 */
	public ArrayList getGEDetails(String patId) {
		
		ArrayList<PatientGeneralExaminationTbl> list= 	new ArrayList<PatientGeneralExaminationTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientGeneralExaminationTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId = (select episodeId from EpisodeDetailsTbl where patientDetailsTbl.patientId='"+patId+"' and status='open') ");
			list 				=	(ArrayList<PatientGeneralExaminationTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return list;	
	}
	
	/**
	 * getting Patient Details from OT Scheduling 
	 * @param patId
	 * @return
	 */
	public OtShedulingTbl getPatientOTScheduleDetails(String patId,String epiId,String currentDate,String dateFunction) {
		
		OtShedulingTbl bean		=	new OtShedulingTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(OtShedulingTbl)session.createQuery("from OtShedulingTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"' and "+dateFunction+"(operationDate) = '"+currentDate+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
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
	 * getting Patient Details from OT Scheduling 
	 * @param bean
	 * @return
	 */
	public ArrayList getOTSchedulePatientDetails(PreAnesthesiaCheckupTbl bean,String currentDate,String dateFunction) {
		
		ArrayList<OtShedulingTbl> list			= 	new ArrayList<OtShedulingTbl>();
		Session session=null;
		try {
			 session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from OtShedulingTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and otShedulingId not in (Select DISTINCT otShedulingTbl.otShedulingId from PreAnesthesiaCheckupTbl) and status='Booked' and "+dateFunction+"(operationDate) = '"+currentDate+"' ORDER BY operationDate").setMaxResults(1);
			list 				=	(ArrayList<OtShedulingTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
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
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(PreAnesthesiaCheckupTbl bean) {
		
		ArrayList<PreAnesthesiaCheckupTbl> list	= 	new ArrayList<PreAnesthesiaCheckupTbl>();
		Session session	=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		
		return list;
	}

	/**
	 * getting Past Surgery Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPastSurgeryDetails(PreAnesthesiaCheckupTbl bean) {
		
		ArrayList<PreAnesthesiaCheckupTbl> list	= 	new ArrayList<PreAnesthesiaCheckupTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry			=	"from PatientSurgicalHistoryTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'";
			Query objqry 		= 	session.createQuery(qry);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientSurgicalHistoryTbl surg	=	(PatientSurgicalHistoryTbl)it.next();
				bean.setPatientDetailsTbl(surg.getPatientDetailsTbl());
				bean.setSurgeryId(surg.getMasterPastMedicalSurgicalHistoryTbl().getPastMedicalSurgicalHistoryId());
				bean.setSurgeryDesc(surg.getMasterPastMedicalSurgicalHistoryTbl().getPastMedicalSurgicalHistoryDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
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
	 * To Save General Examination Values
	 * @param genList
	 */
	public void saveGEValues(ArrayList genList) {
		
		Session session=null;
		try {
			if(genList != null) {
				for(int i=0;i<genList.size();i++) {
					PatientGeneralExaminationTbl gen=	(PatientGeneralExaminationTbl)genList.get(i);
					session 				= 	HibernateUtil.getSessionFactory().openSession();
					session.beginTransaction();
					session.save(gen);
					session.getTransaction().commit();
				}
			}
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
	}
	
	/**
	 * To Save Review Of Systems Values
	 * @param rosList
	 */
	public void saveROSValues(ArrayList rosList) {
		
		Session session=null;
		try {
			if(rosList != null) {
				for(int i=0;i<rosList.size();i++) {
					PatientReviewOfSystemsTbl ros 	= 	(PatientReviewOfSystemsTbl)rosList.get(i);
					session 				=	HibernateUtil.getSessionFactory().openSession();
					session.beginTransaction();
					session.save(ros);
					session.getTransaction().commit();
				}
			}
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
	}
	
	/**
	 * getting PreAnesthesiaCheckup Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<PreAnesthesiaCheckupTbl> searchPreAnesthesiaCheckup(Date fromDate,Date toDate) {
		
		ArrayList<PreAnesthesiaCheckupTbl> list	=	new ArrayList<PreAnesthesiaCheckupTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session=null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"from PreAnesthesiaCheckupTbl p ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry				= 	qry+" where p.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry					=	qry+ " order by p.pacId desc"; 
			list				=	(ArrayList<PreAnesthesiaCheckupTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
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
	 * getting PreAnesthesia CheckUp Details for patient(current Date) 
	 * @param bean
	 * @return
	 */
	public PreAnesthesiaCheckupTbl getPreAnesthesiaDetailsForDisplay(PreAnesthesiaCheckupTbl bean) {
		
		PreAnesthesiaCheckupTbl bean1			=	new PreAnesthesiaCheckupTbl();
		Session session	=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			//bean1				= 	(PreAnesthesiaCheckupTbl)session.createQuery("from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and pacId ='"+bean.getPacId()+"'").uniqueResult();
			bean1				= 	(PreAnesthesiaCheckupTbl)session.createQuery("from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.getEpisodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and pacId ='"+bean.getPacId()+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean1;	
	}
	
	/**
	 * getting Patient Details from OT Scheduling 
	 * @param bean
	 * @return
	 */
	public OtShedulingTbl getPatientOTScheduleDetailsForDisplay(PreAnesthesiaCheckupTbl bean) {
		
		ArrayList<OtShedulingTbl> list			= 	new ArrayList<OtShedulingTbl>();
		OtShedulingTbl bean1	=	new OtShedulingTbl();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session	=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from OtShedulingTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and operationDate='"+sdf.format(bean.getOperationDate())+"'").setMaxResults(1);
			list 				=	(ArrayList<OtShedulingTbl>) objqry.list();
			Iterator itr		=	list.iterator();
			while(itr.hasNext()) {
				bean1			=	(OtShedulingTbl)itr.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean1;	
	}
	
	/**
	 * Deleting GE Values from tables using PatientId, EpisodeId
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public boolean deleteGEValues(String patId,String epiId) {
		
		boolean flag 			= 	false;
		Session session =null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("delete from PatientGeneralExaminationTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"' ");
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
		
	/**
	 * Deleting ROS Values from tables using PatientId, EpisodeId
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public boolean deleteROSValues(String patId,String epiId) {
		
		boolean flag 			= 	false;
		Session session =null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("delete from PatientReviewOfSystemsTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
	
	// Nursing PreOP
	
	/**
	 * To Check Nursing PreOP done for patient Today
	 * @param patId
	 * @return
	 */
	public int checkNursingPreOP(String patId,String currentDate,String dateFunction) {
		
		int count				=	0;
		ArrayList<NursingPreOpTbl> list			= 	new ArrayList<NursingPreOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingPreOpTbl where patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'");
			list 				=	(ArrayList<NursingPreOpTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting Nursing PreOP Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public NursingPreOpTbl getNursingPreOPDetails(String patId,String epiId,String currentDate,String dateFunction) {
		
		NursingPreOpTbl bean	=	new NursingPreOpTbl();
		Session session =null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(NursingPreOpTbl)session.createQuery("from NursingPreOpTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"' and "+dateFunction+"(operationDate) ='"+currentDate+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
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
	 * To get PAC Proceed Status
	 * @param patId
	 * @return
	 */
	public boolean getPACProceedStatus(String patId,String currentDate,String dateFunction) {
		
		boolean pacProceed		=	false;
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("select proceedFlag from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'");
			pacProceed 			=	(Boolean)objqry.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return pacProceed;	
	}
	
	/**
	 * getting NursingPreOP Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<NursingPreOpTbl> searchNursingPreOP(Date fromDate,Date toDate) {
		
		ArrayList<NursingPreOpTbl> list			=	new ArrayList<NursingPreOpTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session=null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"from NursingPreOpTbl n ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry				= 	qry+" where n.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry					=	qry+ " order by n.preOpId desc"; 
			list				=	(ArrayList<NursingPreOpTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Nursing PreOP Details for patient
	 * @param bean
	 * @return
	 */
	public NursingPreOpTbl getNursingPreOPDetailsForDisplay(NursingPreOpTbl bean) {
		
		NursingPreOpTbl bean1	=	new NursingPreOpTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean1				=	(NursingPreOpTbl)session.createQuery("from NursingPreOpTbl where preOpId='"+bean.getPreOpId()+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean1;	
	}
	
	// Nursing PreOP CheckList
	
	/**
	 * To Check Nursing PreOP done for patient Today
	 * @param patId
	 * @return
	 */
	/*Modified by Akshat*/
	public int checkNursingPreOPCheckList(String patId,String currentDate,String dateFunction) {
		
		int count				=	0;
		ArrayList<PreOpChecklistTbl> list		= 	new ArrayList<PreOpChecklistTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PreOpChecklistTbl where otWorklistTbl.otShedulingTbl.patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'");
			list 				=	(ArrayList<PreOpChecklistTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting Nursing PreOP Details for patient(current Date) 
	 * @param patId
	 * @return
	 *//*modified*/
	public PreOpChecklistTbl getNursingPreOPCheckListDetails(String patId) {
		
		PreOpChecklistTbl bean	=	new PreOpChecklistTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(PreOpChecklistTbl)session.createQuery("from PreOpChecklistTbl where patientDetailsTbl.patientId='"+patId+"' and operationDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
	
	/**
	 * getting NursingPreOP Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<PreOpChecklistTbl> searchNursingPreOPCheckList(Date fromDate,Date toDate) {
		
		ArrayList<PreOpChecklistTbl> list		=	new ArrayList<PreOpChecklistTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session=null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"from PreOpChecklistTbl n ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry				= 	qry+" where n.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry					=	qry+ " order by n.opCheckListId desc"; 
			list				=	(ArrayList<PreOpChecklistTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Nursing PreOP Details for patient
	 * @param bean
	 * @return
	 */
	public PreOpChecklistTbl getNursingPreOPCheckListDetailsForDisplay(PreOpChecklistTbl bean) {
		
		PreOpChecklistTbl bean1	=	new PreOpChecklistTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean1;	
	}
	
	// PreOperativeAssessment(POA)
	
	/**
	 * To Check PreOperativeAssessment done for patient
	 * @param patId
	 * @return
	 */
	public int checkPOADone(String patId,String currentDate,String dateFunction) {
		
		int count				=	0;
		ArrayList<OtPoaTbl> list= 	new ArrayList<OtPoaTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from OtPoaTbl where patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'");
			list 				=	(ArrayList<OtPoaTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting PreOperativeAssessment Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public OtPoaTbl getPOADetails(String patId,String currentDate,String dateFunction) {
		
		OtPoaTbl bean			=	new OtPoaTbl();
		OtShedulingTbl shedBean	=	new OtShedulingTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(OtPoaTbl)session.createQuery("from OtPoaTbl where patientDetailsTbl.patientId='"+patId+"' and "+dateFunction+"(generatedDate) ='"+currentDate+"'").uniqueResult();
			shedBean			=	(OtShedulingTbl)session.createQuery("from OtShedulingTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and operationDate =current_date").uniqueResult();
			bean.setStartTime(shedBean.getStartTime());
			bean.setEndTime(shedBean.getEndTime());
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}	
	
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(OtPoaTbl bean) {
		
		ArrayList<OtPoaTbl> list= 	new ArrayList<OtPoaTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Past Surgery Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPastSurgeryDetails(OtPoaTbl bean) {
		
		ArrayList<OtPoaTbl> list= 	new ArrayList<OtPoaTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry			=	"from PatientSurgicalHistoryTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'";
			Query objqry 		= 	session.createQuery(qry);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientSurgicalHistoryTbl surg	=	(PatientSurgicalHistoryTbl)it.next();
				bean.setPatientDetailsTbl(surg.getPatientDetailsTbl());
				bean.setSurgeryId(surg.getMasterPastMedicalSurgicalHistoryTbl().getPastMedicalSurgicalHistoryId());
				bean.setSurgeryDesc(surg.getMasterPastMedicalSurgicalHistoryTbl().getPastMedicalSurgicalHistoryDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting PreOperativeAssessment Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<OtPoaTbl> searchPreOperativeAssessment(Date fromDate,Date toDate) {
		
		ArrayList<OtPoaTbl> list=	new ArrayList<OtPoaTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session=null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry			=	"from OtPoaTbl o ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry				= 	qry+" where o.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry					=	qry+ " order by o.otId desc"; 
			list				=	(ArrayList<OtPoaTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting PreOperativeAssessment Details for patient(current Date) for Display
	 * @param patId
	 * @return
	 */
	public OtPoaTbl getPOADetailsForDisplay(String patId,String otId) {
		
		OtPoaTbl bean			=	new OtPoaTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(OtPoaTbl)session.createQuery("from OtPoaTbl where patientDetailsTbl.patientId='"+patId+"' and otId ='"+otId+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
	
	/**
	 * getting Nursing PreOPCheckList Details for patient(current Date) for Display
	 * @param patId
	 * @return
	 */
	/*changed by Akshat*/
	public PreOpChecklistTbl getNursingPreOPCheckListDetailsForDisplay(String patId) {
		
		PreOpChecklistTbl bean	=	new PreOpChecklistTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(PreOpChecklistTbl)session.createQuery("from PreOpChecklistTbl where patientDetailsTbl.patientId='"+patId+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return bean;	
	}
	
	/**
	 * getting PreAnesthesia CheckUp Details for patient(current Date) 
	 * @param bean
	 * @return
	 */
	public PreAnesthesiaCheckupTbl getPreAnesthesiaDetailsForDisplay(String patId,String epiId) {
		
		PreAnesthesiaCheckupTbl bean1			=	new PreAnesthesiaCheckupTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		=	session.createQuery("from PreAnesthesiaCheckupTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId ='"+epiId+"' order by pacId").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				bean1			=	(PreAnesthesiaCheckupTbl)it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean1;	
	}
	
	// Nursing IntraOP CheckList

	/**
	 * To Check Nursing IntraOP CheckList done for patient Today
	 * @param patId
	 * @return
	 */
	public int checkNursingIntraOPCheckList(String patId) {
		
		int count				=	0;
		ArrayList<IntraOpCheckListTbl> list		= 	new ArrayList<IntraOpCheckListTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from IntraOpCheckListTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<IntraOpCheckListTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting Nursing IntraOP Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public IntraOpCheckListTbl getNursingIntraOPCheckListDetails(String patId) {
		
		IntraOpCheckListTbl bean=	new IntraOpCheckListTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(IntraOpCheckListTbl)session.createQuery("from IntraOpCheckListTbl where patientDetailsTbl.patientId='"+patId+"' and operationDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
	
	/**
	 * To get POA Patient Status
	 * @param patId
	 * @return
	 */
	public boolean getPOAPatientStatus(String patId) {
		
		boolean patStatus		=	false;
		String status			=	"";
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("select poaStatus from OtPoaTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			status 				=	(String)objqry.uniqueResult();
			if(status.equalsIgnoreCase("Fit")) {
				patStatus		=	true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return patStatus;	
	}
	
	/**
	 * getting Nursing IntraOP CheckList Details for patient
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getNursingIntraOPCheckListDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<IntraOpCheckListTbl> nioList	= 	new ArrayList<IntraOpCheckListTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from IntraOpCheckListTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			nioList 			=	(ArrayList<IntraOpCheckListTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return nioList;	
	}
	
	// Nursing IntraOP Task
	
	/**
	 * To Check Nursing IntraOP Task done for patient
	 * @param patId
	 * @return
	 */
	public int checkNursingIntraOPTaskDone(String patId) {
		
		int count				=	0;
		ArrayList<NursingIntraOpTbl> list		= 	new ArrayList<NursingIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<NursingIntraOpTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * To get Additional Procedures
	 * @param id
	 * @return
	 */
	public String getAdditionalProcedures(String id) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfAddtionalProcs = 	"";
		Session session=null;
		try {	
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select a.masterMaterialServiceHeaderTbl.materialServiceId from EpisodeServiceRenderedTbl a where a.processId = '"+id+"'").list();
			if(list.size() > 0) {
				for(int i=0;i<list.size();i++) {
					if(i == 0) {
						listOfAddtionalProcs	= 	list.get(i).toString();
					} else {
						listOfAddtionalProcs 	= 	listOfAddtionalProcs+","+list.get(i).toString();  
					}
				}
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return listOfAddtionalProcs;
	}
	
	/**
	 * getting Nursing IntraOP Task Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public NursingIntraOpTbl getNursingIntraOPDetails(String patId) {
		
		NursingIntraOpTbl bean	=	new NursingIntraOpTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(NursingIntraOpTbl)session.createQuery("from NursingIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
		
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(NursingIntraOpTbl bean) {
		
		ArrayList<NursingIntraOpTbl> list		= 	new ArrayList<NursingIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Additional procedure Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getAdditionalProcDetails(String patId,String epiId,int serId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list	= 	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("select price,minAmount,masterPayerPlanTbl.payerPlanId,masterDepartmentTbl.deptId,masterServiceMaterialGroupTbl.serviceMaterialGroupId from ConditionRecordsServiceTbl" +
									" where masterPayerPlanTbl.payerPlanId=(select masterPayerPlanTbl.payerPlanId from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'" +
									" and serviceRenderedId = (select max(serviceRenderedId) from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"')) and masterMaterialServiceHeaderTbl.materialServiceId="+serId+" and masterConditionTypesTbl.conditionTypesId=1001");                               
			Iterator it			=	objqry.iterate();
			session.getTransaction().commit();
			while (it.hasNext()) {
				Object obj[]	=	(Object[])it.next();
				EpisodeServiceRenderedTbl serv 	= 	new EpisodeServiceRenderedTbl();
				serv.setServicePrice(Double.parseDouble(obj[0].toString()));
				MasterPayerPlanTbl payer		=	new MasterPayerPlanTbl();
				payer.setPayerPlanId(Integer.parseInt(obj[2].toString()));
				MasterDepartmentTbl dept		=	 new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(obj[3].toString()));
				serv.setMasterDepartmentTbl(dept);
				MasterServiceMaterialGroupTbl mg=	new MasterServiceMaterialGroupTbl();
				mg.setServiceMaterialGroupId(Integer.parseInt(obj[4].toString()));
				list.add(serv);
			}
			
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Nursing IntraOP Task Details for patient(current Date) 
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getNursingIntraOPDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<NursingIntraOpTbl> nioList	= 	new ArrayList<NursingIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			nioList 			=	(ArrayList<NursingIntraOpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return nioList;	
	}
	
	/**
	 * Deleting OTProcedure Performed For update
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public boolean deleteOTProcedurePerformed(String nursingIntraOpId) {
		
		boolean flag 			= 	false;
		Session session=null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("delete from OtProcedurePerformedTbl where processId='"+nursingIntraOpId+"'");
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
	
	/**
	 * Deleting Additional Services For update
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public boolean deleteAdditionalServices(String nursingIntraOpId) {
		
		boolean flag 			= 	false;
		Session session=null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("delete from EpisodeServiceRenderedTbl where processId='"+nursingIntraOpId+"'");
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
	
	// Anesthesia IntraOP
	
	/**
	 * To Check Anesthesia IntraOP done for patient
	 * @param patId
	 * @return
	 */
	public int checkAnesthesiaIntraOPDone(String patId) {
		
		int count				=	0;
		ArrayList<AnesthesiaIntraOpTbl> list	= 	new ArrayList<AnesthesiaIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from AnesthesiaIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<AnesthesiaIntraOpTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return count;	
	}
	
	/**
	 * getting Anesthesia IntraOP Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public AnesthesiaIntraOpTbl getAnesthesiaIntraOPDetails(String patId) {
		
		AnesthesiaIntraOpTbl bean=	new AnesthesiaIntraOpTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(AnesthesiaIntraOpTbl)session.createQuery("from AnesthesiaIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
		
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(AnesthesiaIntraOpTbl bean) {
		
		ArrayList<AnesthesiaIntraOpTbl> list	= 	new ArrayList<AnesthesiaIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Anesthesia IntraOP Details for patient(current Date) 
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getAnesthesiaIntraOPDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<AnesthesiaIntraOpTbl> aioList	= 	new ArrayList<AnesthesiaIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from AnesthesiaIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			aioList 			=	(ArrayList<AnesthesiaIntraOpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return aioList;	
	}
	
	// Surgeon Notes
	
	/**
	 * To Check Surgeon Notes done for patient
	 * @param patId
	 * @return
	 */
	public int checkSurgeonNotesDone(String patId) {
		
		int count				=	0;
		ArrayList<SurgeonNotesTbl> list			= 	new ArrayList<SurgeonNotesTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from SurgeonNotesTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<SurgeonNotesTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting Surgeon Notes Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public SurgeonNotesTbl getSurgeonNotesDetails(String patId) {
		
		SurgeonNotesTbl bean	=	new SurgeonNotesTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(SurgeonNotesTbl)session.createQuery("from SurgeonNotesTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
		
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(SurgeonNotesTbl bean) {
		
		ArrayList<SurgeonNotesTbl> list			= 	new ArrayList<SurgeonNotesTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting  Additional Procedure Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getAdditionalProcDetails(SurgeonNotesTbl bean) {
		
		ArrayList<SurgeonNotesTbl> list			= 	new ArrayList<SurgeonNotesTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and captureFrom = 'Nursing Intra OP' or captureFrom = 'Anesthesia Intra OP'");
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				EpisodeServiceRenderedTbl serv	=	(EpisodeServiceRenderedTbl)it.next();
				bean.setPatientDetailsTbl(serv.getPatientDetailsTbl());
				bean.setDeptName(serv.getMasterDepartmentTbl().getDepartmentDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * To Check Nursing IntraOP done for patient
	 * @param patId
	 * @return
	 */
	public int checkNursingIntraOPDone(String patId) {
		
		int count				=	0;
		ArrayList<NursingIntraOpTbl> list		= 	new ArrayList<NursingIntraOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingIntraOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<NursingIntraOpTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}

	/**
	 * getting Surgeon Notes Details for Display
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getSurgeonNotesDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<SurgeonNotesTbl> snList		= 	new ArrayList<SurgeonNotesTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from SurgeonNotesTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			snList 				= 	(ArrayList<SurgeonNotesTbl>) objqry.list();;
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return snList;	
	}
	
	/**
	 * Deleting OTProcedure Performed For update
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public boolean deleteDiagnosisValues(String surgeonNotesId) {
		
		boolean flag 			= 	false;
		Session session=null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query objqry 		= 	session.createQuery("delete from PatientDiagnosisTbl where processId='"+surgeonNotesId+"'");
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return flag;
	}
	
	// PACU
	
	/**
	 * To Check PACU done for patient
	 * @param patId
	 * @return
	 */
	public int checkPACUDone(String patId) {
		
		int count				=	0;
		ArrayList<PacuDetailsTbl> list			= 	new ArrayList<PacuDetailsTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PacuDetailsTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<PacuDetailsTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting PACU Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public PacuDetailsTbl getPACUDetails(String patId) {
		
		PacuDetailsTbl bean		=	new PacuDetailsTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(PacuDetailsTbl)session.createQuery("from PacuDetailsTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
		
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(PacuDetailsTbl bean) {
		
		ArrayList<PacuDetailsTbl> list			= 	new ArrayList<PacuDetailsTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting  Additional Procedure Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getAdditionalProcDetails(PacuDetailsTbl bean) {
		
		ArrayList<PacuDetailsTbl> list			= 	new ArrayList<PacuDetailsTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and captureFrom = 'Nursing Intra OP' or captureFrom = 'Anesthesia Intra OP'");
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				EpisodeServiceRenderedTbl serv	=	(EpisodeServiceRenderedTbl)it.next();
				bean.setPatientDetailsTbl(serv.getPatientDetailsTbl());
				bean.setDeptName(serv.getMasterDepartmentTbl().getDepartmentDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting PACU Details for Display
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getPACUDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<PacuDetailsTbl> pacuList		= 	new ArrayList<PacuDetailsTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PacuDetailsTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			pacuList 			= 	(ArrayList<PacuDetailsTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return pacuList;	
	}
	
	// Nursing PostOP Care
	
	/**
	 * To Check NursingPostOPCare done for patient
	 * @param patId
	 * @return
	 */
	public int checkNursingPostOPCareDone(String patId) {
		
		int count				=	0;
		ArrayList<NursingPostOpTbl> list		= 	new ArrayList<NursingPostOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingPostOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date");
			list 				=	(ArrayList<NursingPostOpTbl>) objqry.list();
			count	 			= 	list.size();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return count;	
	}
	
	/**
	 * getting NursingPostOPCare Details for patient(current Date) 
	 * @param patId
	 * @return
	 */
	public NursingPostOpTbl getNursingPostOPCareDetails(String patId) {
		
		NursingPostOpTbl bean	=	new NursingPostOpTbl();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean 				= 	(NursingPostOpTbl)session.createQuery("from NursingPostOpTbl where patientDetailsTbl.patientId='"+patId+"' and generatedDate =current_date").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return bean;	
	}
		
	/**
	 * getting PreOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPreOPDiagnosisDetails(NursingPostOpTbl bean) {
		
		ArrayList<NursingPostOpTbl> list		= 	new ArrayList<NursingPostOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting Additional Procedure Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getAdditionalProcDetails(NursingPostOpTbl bean) {
		
		ArrayList<NursingPostOpTbl> list		= 	new ArrayList<NursingPostOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and captureFrom = 'Nursing Intra OP' or captureFrom = 'Anesthesia Intra OP'");
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				EpisodeServiceRenderedTbl serv	=	(EpisodeServiceRenderedTbl)it.next();
				bean.setPatientDetailsTbl(serv.getPatientDetailsTbl());
				bean.setDeptName(serv.getMasterDepartmentTbl().getDepartmentDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting PostOperative Diagnosis Details 
	 * @param bean
	 * @return
	 */
	public ArrayList getPostOPDiagnosisDetails(NursingPostOpTbl bean) {
		
		ArrayList<NursingPostOpTbl> list		= 	new ArrayList<NursingPostOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from PatientDiagnosisTbl where patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and diagnosisType ='Final' order by id desc").setMaxResults(1);
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				PatientDiagnosisTbl diag		=	(PatientDiagnosisTbl)it.next();
				bean.setPatientDetailsTbl(diag.getPatientDetailsTbl());
				bean.setIcdCodeId(diag.getMasterIcdCodesTbl().getIcdCodeId());
				bean.setIcdCodeShortDesc(diag.getMasterIcdCodesTbl().getIcdCodeShortDesc());
				bean.setIcdCodeDesc(diag.getMasterIcdCodesTbl().getIcdCodeLongDesc());
				list.add(bean);
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return list;
	}
	
	/**
	 * getting IntraOPComplications Details 
	 * @param bean
	 * @return
	 */
	public String getIntraOPComplications(NursingPostOpTbl bean) {
		
		String	complications	= 	"";
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("Select masterIntraOpComplicationsTbl.intraOpComplicationsDesc from AnesthesiaIntraOpTbl where otPoaTbl.otId='"+bean.getOtPoaTbl().getOtId()+"'");
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				complications 	=	(String)it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return complications;
	}
	
	/**
	 * getting NursingPostOPCare Details for Display
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public ArrayList getNursingPostOPCareDetailsForDisplay(String patId,String epiId) {
		
		ArrayList<NursingPostOpTbl> postOPList	= 	new ArrayList<NursingPostOpTbl>();
		Session session=null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("from NursingPostOpTbl where patientDetailsTbl.patientId='"+patId+"' and episodeDetailsTbl.episodeId='"+epiId+"'");
			postOPList 			= 	(ArrayList<NursingPostOpTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return postOPList;	
	}
	
	public EntityWithPageCount searchPAC(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<PreAnesthesiaCheckupTbl> screeningList = 	null;
		List<PreAnesthesiaCheckupTbl> screeningListSize = 	null;
		Session session=null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PreAnesthesiaCheckupTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterMaterialServiceHeaderTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByAnesthetistId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.pacId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.pacId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterMaterialServiceHeaderTbl.materialServiceDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.empDetailsTblByAnesthetistId.firstName "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.operationDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PreAnesthesiaCheckupTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPOA(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<OtPoaTbl> screeningList = 	null;
		List<OtPoaTbl> screeningListSize = 	null;
		Session session=null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from OtPoaTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterMaterialServiceHeaderTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByAnesthetistId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.otId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.otId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterMaterialServiceHeaderTbl.materialServiceDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.empDetailsTblByAnesthetistId.firstName "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.operationDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OtPoaTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchNPO(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<NursingPreOpTbl> screeningList = 	null;
		List<NursingPreOpTbl> screeningListSize = 	null;
		Session session=null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from NursingPreOpTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterMaterialServiceHeaderTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByAnesthetistId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.preOpId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.preOpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterMaterialServiceHeaderTbl.materialServiceDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.empDetailsTblByAnesthetistId.firstName "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.operationDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<NursingPreOpTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchNPOCL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		List<PreOpChecklistTbl> screeningList = 	null;
		List<PreOpChecklistTbl> screeningListSize = 	null;
		Session session=null;
		try{
			boolean firstClause 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PreOpChecklistTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where (e.operationDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterMaterialServiceHeaderTbl.materialServiceDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByAnesthetistId.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblBySurgeonId.firstName) like '%"+searchString+"%') or (UPPER(e.opCheckListId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.opCheckListId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterMaterialServiceHeaderTbl.materialServiceDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.empDetailsTblBySurgeonId.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.empDetailsTblByAnesthetistId.firstName "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.operationDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PreOpChecklistTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally {
	         if(session.isOpen()){
	        	 	session.close();
	         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
}