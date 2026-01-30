package com.cgsl.neura.InformationSystem;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PatientFeedbackOutputTbl;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class ReportsDao {

	org.apache.log4j.Logger log				=	Logger.getLogger(ReportsDao.class);
	
	/*author Govind
	 * calling procedure for PatientSatisfaction()
	 */
		
	public boolean callProcedurePatSatisfaction(String fdate, String tdate) {
		boolean flag 						= 	false;
		Query query = 	null;
		try {
			Session session					= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			query = (Query)session.getNamedQuery("callPatientSatisfaction");
			query.setParameter("fDate", fdate);
			query.setParameter("tDate", tdate);
			query.executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			flag	=	false;
		}
		return flag;
	}
	
	public ArrayList<PatientFeedbackOutputTbl> getPatientSatisfactionList() {
		ArrayList<PatientFeedbackOutputTbl> list	=	new ArrayList<PatientFeedbackOutputTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			Query queryobj 		= 	session.createQuery(" from PatientFeedbackOutputTbl");			
			list 				=	(ArrayList<PatientFeedbackOutputTbl>)queryobj.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	public ArrayList getWardwiseBedOccupancy(String sDate , String tDate) {
		ArrayList list	=	null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			Query queryobj 		= 	session.createQuery("select count(distinct baa.masterBedTbl.bedId), baa.masterWardTbl.wardId,baa.masterWardTbl.wardName,baa.masterWardTbl.noOfBeds,(baa.masterWardTbl.noOfBeds-count(distinct baa.masterBedTbl.bedId)) from BedActivityAreaAssignmentTbl baa ,BookBedTbl bk where baa.masterBedTbl.bedId=bk.masterBedTbl.bedId and baa.masterWardTbl.wardId=bk.masterWardTbl.wardId and baa.masterBedTbl.currentStatus='B' and  bk.generatedDate between '"+sDate+"' and '"+tDate+"' group by baa.masterWardTbl.wardId");			
			list 				=	(ArrayList) queryobj.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	public Integer getTotalBedOccupancy(String sDate , String tDate) {
		Integer bookval	=	null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			Long val 		= 	(Long)session.createQuery("select count(distinct mb.bedId) from MasterBedTbl mb, BedActivityAreaAssignmentTbl baa ,BookBedTbl bk where baa.masterBedTbl.bedId=mb.bedId and mb.bedId=bk.masterBedTbl.bedId and baa.masterWardTbl.wardId=bk.masterWardTbl.wardId and mb.currentStatus='B' and  bk.generatedDate between '"+sDate+"' and '"+tDate+"'").uniqueResult();			
			if(val!=null){
				bookval = val.intValue();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return bookval;
	}
	
	public Integer getTotalBedAvailable(String sDate , String tDate) {
		Integer availableval	=	null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			Long val 		= 	(Long)session.createQuery("select count(distinct mb.bedId) from MasterBedTbl mb where mb.bedId not in (select bk.masterBedTbl.bedId from BookBedTbl bk) and  mb.currentStatus='A'").uniqueResult();			
			if(val!=null){
				availableval = val.intValue();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return availableval;
	}
	
	public Integer getAvgLengthStayLessFour(String sDate , String tDate) {
		int patientCount	=	0;
		List list               =   null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list 		= 	(List)session.createQuery("select count(distinct a.patientDetailsTbl.patientId)  from AdmissionCheckListTbl a,DischargeCheckListTbl d where a.patientDetailsTbl.patientId=d.patientDetailsTbl.patientId and a.episodeDetailsTbl.episodeId=d.episodeDetailsTbl.episodeId and (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1) <=4 and DATE_FORMAT(a.createdDate,'%Y-%m-%d') between '"+sDate+"' and '"+tDate+"' group by (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1)").list();			
		    if(list!=null && list.size()>0){
		    	for (int i = 0; i < list.size(); i++) {
		    		patientCount	=	patientCount+Integer.parseInt(list.get(i).toString());
				}
		    }
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return patientCount;
	}
	
	public Integer getAvgLengthStayGreaterFour(String sDate , String tDate) {
		int patientCount	=	0;
		List list               =   null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list 		= 	(List)session.createQuery("select count(distinct a.patientDetailsTbl.patientId)  from AdmissionCheckListTbl a,DischargeCheckListTbl d where a.patientDetailsTbl.patientId=d.patientDetailsTbl.patientId and a.episodeDetailsTbl.episodeId=d.episodeDetailsTbl.episodeId and (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1) >4 and DATE_FORMAT(a.createdDate,'%Y-%m-%d') between '"+sDate+"' and '"+tDate+"' group by (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1)").list();			
			if(list!=null && list.size()>0){
		    	for (int i = 0; i < list.size(); i++) {
		    		patientCount	=	patientCount+Integer.parseInt(list.get(i).toString());
				}
		    }
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return patientCount;
	}
	
	public ArrayList getDeptwisePatientCount(String sDate , String tDate) {
		ArrayList list               =   null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list 		= 	(ArrayList)session.createQuery("select count(distinct a.patientDetailsTbl.patientId),a.masterDepartmentTbl.deptId,a.masterDepartmentTbl.departmentDesc  from AdmissionCheckListTbl a,DischargeCheckListTbl d where a.patientDetailsTbl.patientId=d.patientDetailsTbl.patientId and a.episodeDetailsTbl.episodeId=d.episodeDetailsTbl.episodeId and a.masterDepartmentTbl.deptId=d.masterDepartmentTbl.deptId  and (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1) >4 and DATE_FORMAT(a.createdDate,'%Y-%m-%d') between '"+sDate+"' and '"+tDate+"' group by a.masterDepartmentTbl.deptId").list();			
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList getDeptwisePatientDetails(String sDate , String tDate) {
		ArrayList list               =   null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list 		= 	(ArrayList)session.createQuery("select a.patientDetailsTbl.patientId,a.episodeDetailsTbl.episodeId,a.masterDepartmentTbl.deptId,a.masterDepartmentTbl.departmentDesc,a.createdDate,d.dischargeDate,(DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1),d.dischargeCheckListId  from AdmissionCheckListTbl a,DischargeCheckListTbl d where a.patientDetailsTbl.patientId=d.patientDetailsTbl.patientId and a.episodeDetailsTbl.episodeId=d.episodeDetailsTbl.episodeId and a.masterDepartmentTbl.deptId=d.masterDepartmentTbl.deptId  and (DATEDIFF(DATE_FORMAT(d.dischargeDate,'%Y-%m-%d'),DATE_FORMAT(a.createdDate,'%Y-%m-%d')) + 1) >4 and DATE_FORMAT(a.createdDate,'%Y-%m-%d') between '"+sDate+"' and '"+tDate+"'").list();			
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	/*This is for getting total beds and ward wise beds in reports */
	
	public ArrayList getAssignedWardsTotalAvailableBed() {
		ArrayList list              			 =   null;
		ArrayList<BedOccupancyRateVo> listFinal  =   new ArrayList<BedOccupancyRateVo>();
		try{
			Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
		    list			    =   (ArrayList)session.createQuery("select baa.masterWardTbl.wardId,baa.masterWardTbl.wardName,count(distinct baa.masterBedTbl.bedId) from  BedActivityAreaAssignmentTbl baa  group by baa.masterWardTbl.wardId ").list();
		    BedOccupancyRateVo vo		= null;
		    for (int i = 0; i < list.size(); i++) {
		    	vo	=	new BedOccupancyRateVo();
		    	Object[] obj	=	(Object[])list.get(i);
		    	vo.setWardID(obj[0].toString());
				vo.setWardName(obj[1].toString());
				vo.setTotalbeds(Integer.parseInt(obj[2].toString()));
				Long val 		= 	(Long)session.createQuery("select count(distinct bk.masterBedTbl.bedId) from BookBedTbl bk where bk.dateTo=current_date and bk.masterWardTbl.wardId='"+obj[0]+"'  group by bk.masterWardTbl.wardId").uniqueResult();
				if(val!=null && !val.equals("")){
		        	vo.setOccupiedbeds(val.intValue());
		        	  vo.setAvailabeds(vo.getTotalbeds()-vo.getOccupiedbeds());
		        }else{
		        	vo.setOccupiedbeds(0);
		        	vo.setAvailabeds(vo.getTotalbeds()-vo.getOccupiedbeds());
		        }
		        listFinal.add(vo);
		    }
 			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return listFinal;
	}
	
	public ArrayList getPatientCountList(String sDate, String tDate, String episodeType) {
		ArrayList list               =   null;
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			list				=	(ArrayList)session.createQuery("from EpisodeDetailsTbl e where e.generatedDate between '"+sDate+"' and '"+tDate+"' and e.episodeType='"+episodeType+"'").list();			
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
}