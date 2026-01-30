package com.cgsl.neura.bloodBank;


import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.administration.DoctorWorkListDAO;
import com.cgsl.neura.bean.BbComponentSplittingTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class BloodBankWorkListDAO {
	Utility util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(DoctorWorkListDAO.class);	
	SimpleDateFormat sdf							=	new SimpleDateFormat(util.getDateFormat());
	
	public EntityWithPageCount searchBloodBankWLForOp(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
					"e.episodeDetailsTbl.episodeId," +
					"concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"(select concat(' ',ep.empDetailsTbl.firstName,concat(' ',ep.empDetailsTbl.lastName)) from EpisodeDetailsTbl ep where ep.episodeId=e.episodeDetailsTbl.episodeId)," +
					"(select ep.masterDepartmentTbl.departmentDesc from EpisodeDetailsTbl ep where ep.episodeId=e.episodeDetailsTbl.episodeId)," +
					"(select e.patientDetailsTbl.masterBloodGroupTbl.bloodGroupDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId)," +
					"e.serviceAlias," +
					"e.quantity,e.quantity-e.confirmedQty,e.confirmedQty," +
					"e.requiredDate,e.requiredTime," +
					"e.serviceRenderedId," +
					"(select count(bc.bbCrossMatchId) from BloodBankCrossMatchTbl bc where bc.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and bc.episodeServiceRenderedTbl.serviceRenderedId=e.serviceRenderedId) " +
					"from EpisodeServiceRenderedTbl e  where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','proc','diag','hlck') and e.masterMaterialGroupSpTbl.materialGroupSpId='19' and e.quantity>0 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.serviceAlias) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				
				case 13:
					queryBuf.append(" order by e.serviceAlias "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.serviceRenderedId "+sortDirection+"");
					break;
			}
			String query = queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	//Added By Divya CH
	public EntityWithPageCount searchBloodBankWLForIp(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
					"e.episodeDetailsTbl.episodeId," +
					"concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"concat(' ',e.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',e.episodeDetailsTbl.empDetailsTbl.lastName))," +
					"e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"(select bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc from BookBedTbl bb where bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId)," +
					"(select bb.masterRateTypeTbl.rateTypeDesc from BookBedTbl bb where bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId)," +
					"(select bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc from BookBedTbl bb where bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId)," +
					"(select e.patientDetailsTbl.masterBloodGroupTbl.bloodGroupDesc from EpisodeServiceRenderedTbl ep where ep.serviceRenderedId=e.serviceRenderedId)," +
					"e.serviceAlias," +
					"e.quantity,e.quantity-e.confirmedQty,e.confirmedQty," +
					"e.requiredDate,e.requiredTime," +
					"e.serviceRenderedId," +
					"(select count(bc.bbCrossMatchId) from BloodBankCrossMatchTbl bc where bc.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and bc.episodeServiceRenderedTbl.serviceRenderedId=e.serviceRenderedId) " +
					"from EpisodeServiceRenderedTbl e  where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and e.masterMaterialGroupSpTbl.materialGroupSpId='19' and e.quantity>0 ");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate <= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.serviceAlias) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 13:
					queryBuf.append(" order by e.serviceAlias "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.serviceRenderedId "+sortDirection+"");
					break;
			}
			String query = queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public int updateCrossMatchFlag(String crossMatchIds,Session session) {
		int i = 0;
		try {
			i = (int)session.createQuery("update BloodBankCrossMatchTbl  b set b.issueFlag='1' where b.bbCrossMatchId in("+crossMatchIds+")").executeUpdate();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}
		return i;
	}
	
	//Start Of Divya
	public ArrayList checkAvailabiltyForBlood(String patBloodComponentId,String str1) {
		StringBuffer queryBuf =null;
		ArrayList<BbComponentSplittingTbl> list1	=	null;
		 LocalDate currentDate = LocalDate.now();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(patBloodComponentId.toLowerCase().contains(("RDP").toLowerCase())){	
			 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like '%RDP%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"' ");
			}
			else if(patBloodComponentId.toLowerCase().contains(("CRY").toLowerCase())){	
			 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like 'CRY%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"' ");
			}
			else if(patBloodComponentId.toLowerCase().contains(("PC").toLowerCase())){	
			 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like '%PC%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"' ");
			}
			else if(patBloodComponentId.toLowerCase().contains(("PPWOS").toLowerCase())){	
			 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like '%PPWOS%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"' ");
			}
			else if(patBloodComponentId.toLowerCase().contains(("Whole").toLowerCase())){	
				 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like '%WHOLE%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"'  ");
				}
			else if(patBloodComponentId.toLowerCase().contains(("FFP").toLowerCase())){	
				 queryBuf  	= 	new StringBuffer("from BbComponentSplittingTbl b where b.msMatServiceHeaderSpTbl.materialDesc like '%FFP%' and b.donationDetailsTbl.preDonorDetailsTbl.donorRegTbl.masterBloodGroupTbl.bloodGroupId in ("+str1+") and b.status='Screened' and b.quantity>0 and b.dateOfExpiry >= '"+currentDate+"' ");
				}
			queryBuf.append(" order by b.generatedDate desc ");
			String hqlQuery 		= 	queryBuf.toString();
			list1					=(ArrayList<BbComponentSplittingTbl>)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list1;
	}
	
	public boolean updateEpisodeServiceRendered(String patId,String epiId,String serviceRendId,int confty) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1',l.confirmedQty='"+confty+"' where l.patientDetailsTbl.patientId = '"+patId+"' and l.serviceRenderedId='"+serviceRendId+"' and l.deleteFlag='1'";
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
	public int updateQuantity(String componentSplitId) {
		int i = 0;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			i = (int)session.createQuery("update BbComponentSplittingTbl  b set b.quantity='0', b.status = 'Issued'  where b.compSplitId = '"+componentSplitId+"' ").executeUpdate();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		return i;
	}
	
	public int updateStatus(String componentSplitId) {
		int i = 0;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			i = (int)session.createQuery("update BbComponentSplittingTbl  b set b.status = 'Reserved' where b.compSplitId = '"+componentSplitId+"' ").executeUpdate();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
		}
		return i;
	}
	
}
