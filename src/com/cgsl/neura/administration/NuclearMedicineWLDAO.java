package com.cgsl.neura.administration;



import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.NuclearMedPatAckTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class NuclearMedicineWLDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 			= 	 UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(NuclearMedicineWLDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	public EntityWithPageCount searchOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.serviceRenderedId,e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId," +
					"(select ep.matServiceHeaderSpTblForBOM.materialDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId)," +
					"e.msMatServiceHeaderSpTbl.materialServiceSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedBy,e.generatedDate,e.status " +
					"from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open'  and e.cancelledRemarks is  null and e.masterMaterialGroupSpTbl.materialGroupSpId='216'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			
			switch(sortColumn) {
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
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open'  and e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchIpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf			=	new SimpleDateFormat(datFormat);
		List<Object> screeningList		= 	null;
		int	size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId,e.msMatServiceHeaderSpTbl.materialServiceSpId," +
					"e.msMatServiceHeaderSpTbl.materialDesc," +
					"e.generatedBy,e.generatedDate,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.serviceRenderedId,e.status " +
					"from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"e.cancelledRemarks is  null and "+
					"e.masterMaterialGroupSpTbl.materialGroupSpId='216' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%') or " +
						"(UPPER(e.generatedBy) like '%"+searchString+"%') or " +
						"(UPPER(e.generatedDate) like '%"+searchString+"%') or " +
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
			
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
			}
			
			String query					=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"e.cancelledRemarks is  null and "+
					"e.masterMaterialGroupSpTbl.materialGroupSpId='216' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%') or " +
						"(UPPER(e.generatedBy) like '%"+searchString+"%') or " +
						"(UPPER(e.generatedDate) like '%"+searchString+"%') or " +
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	public boolean updateEpisodeServiceRenderedForCancelNMService(String serviceRendId,String cancelledBywhom,String cancelledDate,String cancelledRemarks,String cancelledAutorizedBy) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.cancelledByWhom='"+cancelledBywhom+"', l.cancelledDate='"+cancelledDate+
												"', l.cancelledRemarks='"+cancelledRemarks+"', l.canelAuthorizedBy='"+ cancelledAutorizedBy+"',l.deleteFlag='0' where  l.serviceRenderedId="+Integer.parseInt(serviceRendId)+" and l.deleteFlag='1'";;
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
	public EntityWithPageCount searchNMForCancelPatientOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.serviceRenderedId,e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId," +
					"(select ep.matServiceHeaderSpTblForBOM.materialDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId)," +
					"e.msMatServiceHeaderSpTbl.materialServiceSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedBy,e.generatedDate,e.cancelledRemarks " +
					"from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and (e.deleteFlag='0' or e.cancelledRemarks is not  null) and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open'   and e.masterMaterialGroupSpTbl.materialGroupSpId='216'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			
			switch(sortColumn) {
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
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and (e.deleteFlag='0' or e.cancelledRemarks is not  null) and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open'  and e.masterMaterialGroupSpTbl.materialGroupSpId='216'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchNMForCancelPatientIpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf			=	new SimpleDateFormat(datFormat);
		List<Object> screeningList		= 	null;
		int	size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId,e.msMatServiceHeaderSpTbl.materialServiceSpId," +
					"e.msMatServiceHeaderSpTbl.materialDesc," +
					"e.generatedBy,e.generatedDate,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.serviceRenderedId,e.cancelledRemarks " +
					"from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where  e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +					
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"(e.deleteFlag='0' or e.cancelledRemarks is not  null) and "+
					"e.masterMaterialGroupSpTbl.materialGroupSpId='216' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%') or " +
						"(UPPER(e.generatedBy) like '%"+searchString+"%') or " +
						"(UPPER(e.generatedDate) like '%"+searchString+"%') or " +
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
			}
			
			String query					=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where  e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +					
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"(e.deleteFlag='0' or e.cancelledRemarks is not  null) and "+
					"e.masterMaterialGroupSpTbl.materialGroupSpId='216' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						"(UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or " +
						"(UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%') or " +
						"(UPPER(e.generatedBy) like '%"+searchString+"%') or " +
						"(UPPER(e.generatedDate) like '%"+searchString+"%') or " +
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	public ArrayList searchPendingNM(String patientID,String episodeID) {
		ArrayList<NuclearMedPatAckTbl>	sampleList	=	new ArrayList<NuclearMedPatAckTbl>();
		ArrayList<EpisodeServiceRenderedTbl>	list		=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.cancelledRemarks is null and  " );
			
			if(patientID!=null && !patientID.equals("")) {
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientID+"'  and ");
			}
			
			if(episodeID!=null && !episodeID.equals("")) {
				queryBuf.append(" e.episodeDetailsTbl.episodeId='"+episodeID+"'  and ");
			}
			queryBuf.append(" e.masterMaterialGroupSpTbl.materialGroupSpId='216' and ");
			queryBuf.append(" e.serviceRenderedId not in(select nm.episodeServiceRenderedTbl.serviceRenderedId from NuclearMedPatAckTbl nm ) ");
			Query query = session.createQuery(queryBuf.toString());
			list = (ArrayList)query.list();
			
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep :list){
				NuclearMedPatAckTbl nuclearMedVO = new NuclearMedPatAckTbl();
				nuclearMedVO.setPatientDetailsTbl(ep.getPatientDetailsTbl());
				nuclearMedVO.setEpisodeDetailsTbl(ep.getEpisodeDetailsTbl());
				nuclearMedVO.setEpisodeServiceRenderedTbl(ep);
				nuclearMedVO.setMsMatServiceHeaderSpTbl(ep.getMsMatServiceHeaderSpTbl());
				
				sampleList.add(nuclearMedVO);
			}
		}catch(Exception e){
			
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return sampleList;
	}
	
}
	
	


