package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class RadiotheraphyServiceWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 				= UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LaboratoryWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	public EntityWithPageCount searchRadiotheraphyhOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.msMatServiceHeaderSpTbl.materialDesc,e.episodeDetailsTbl.episodeId,e.orderId,e.quantity,(e.quantity-e.confirmedQty),e.confirmedQty,e.generatedBy,e.generatedTime,e.serviceRenderedId,e.patientDetailsTbl.rtNo from EpisodeServiceRenderedTbl e where e.paymentFlag='0' and e.deleteFlag='1' and e.cancelledRemarks is  null and e.episodeDetailsTbl.status='open' and e.masterMaterialGroupSpTbl.materialGroupSpId='17' and (e.quantity > e.confirmedQty)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.rtNo) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD	=	sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.patientDetailsTbl.rtNo "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	//Search for cancel Patient
	
	public EntityWithPageCount searchRadiotheraphyhForCancelPatient(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.msMatServiceHeaderSpTbl.materialDesc,e.episodeDetailsTbl.episodeId,e.orderId,e.quantity,(e.quantity-e.confirmedQty),e.confirmedQty,e.generatedBy,e.generatedTime,e.serviceRenderedId,e.patientDetailsTbl.rtNo, e.cancelledRemarks from EpisodeServiceRenderedTbl e where  (e.deleteFlag='0' or e.cancelledRemarks is not  null) and e.masterMaterialGroupSpTbl.materialGroupSpId='17' and (e.quantity > e.confirmedQty)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.rtNo) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD	=	sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.patientDetailsTbl.rtNo "+sortDirection+"");
					break;	
					
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	
	public boolean updateEpisodeServiceRenderedRadiotheraphy(String serviceRendId,int confiromQty, String remarks) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1', l.confirmedQty = " + confiromQty + ", l.remarks = '" + remarks + "' where l.serviceRenderedId = " + Integer.parseInt(serviceRendId) + " and l.deleteFlag = '1'";

			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public boolean updatePatientDetailForRadiotheraphy(String radiotherpahyId,String patientId) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update PatientDetailsTbl p set p.rtNo='"+radiotherpahyId+"'  where p.patientId='"+patientId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public PatientDetailsTbl getPatientDetails(String pat ) {
		PatientDetailsTbl	bean	=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try {						
			session.beginTransaction();
			bean							=	(PatientDetailsTbl)session.createQuery("FROM PatientDetailsTbl p WHERE p.patientId='"+pat+"'").uniqueResult();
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
	
	public boolean updateEpisodeServiceRenderedForCancelFractions(String serviceRendId,String cancelledBywhom,String cancelledDate,String cancelledRemarks,String cancelledAutorizedBy) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.cancelledByWhom='"+cancelledBywhom+"', l.cancelledDate='"+cancelledDate+
												"', l.cancelledRemarks='"+cancelledRemarks+"', l.canelAuthorizedBy='"+ cancelledAutorizedBy+"' where  l.serviceRenderedId="+Integer.parseInt(serviceRendId)+" and l.deleteFlag='1'";;
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
}
