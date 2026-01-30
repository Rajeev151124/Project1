package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.BedCountVO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * Nov 10, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class BookBedDAO{
	org.apache.log4j.Logger log			=	Logger.getLogger(BookBedDAO.class);
	UtilityDAO udao						=   UtilityDAO.getInstance();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * @param vo
	 * @return bed list
	 */
	public ArrayList searchBedView(SearchBedInputVO vo) {
		ArrayList mainList				=	new ArrayList();
		MasterBedTbl bed = null;
		MasterRateTypeTbl rateType = null;
		MasterFloorTbl floor = null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//List nurActivityList = session.createQuery("from MasterNursingStationTbl where masterFloorTbl.floorId="+vo.getFloorId()+"").list();
			List nurActivityList = session.createQuery("select nursingStationId,nursingStationDesc from MasterNursingStationTbl where masterFloorTbl.floorId="+vo.getFloorId()+" ").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterNursingStationTbl mNurse = new MasterNursingStationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mNurse.setNursingStationId(Integer.valueOf(nursingObj[0].toString()));
				mNurse.setNursingStationDesc(nursingObj[1].toString());
				List catList=session.createQuery("select n.masterRateTypeTbl.rateTypeId,n.masterRateTypeTbl.rateTypeDesc,n.masterNursingStationTbl.masterFloorTbl.floorId,n.masterNursingStationTbl.masterFloorTbl.floorDesc,n.masterRateTypeTbl.rateTypeCode from NursingCategoryAssgnTbl n where n.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+" ").list();
				Iterator catIt = catList.iterator();
				ArrayList finalList	= new ArrayList();
				while(catIt.hasNext()){
					NursingCategoryAssgnTbl nuCat = new NursingCategoryAssgnTbl();
					
					Object[] nurCatObj = (Object[])catIt.next();
					rateType = new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.valueOf(nurCatObj[0].toString()));
					rateType.setRateTypeDesc(nurCatObj[1].toString());
					rateType.setRateTypeCode(nurCatObj[4].toString());
					nuCat.setMasterRateTypeTbl(rateType);
					floor = new MasterFloorTbl();
					floor.setFloorId(Integer.valueOf(nurCatObj[2].toString()));
					floor.setFloorDesc(nurCatObj[3].toString());
					nuCat.setMasterFloorTbl(floor);
					List bedFList = new ArrayList();
					List bedList = session.createQuery("select bedId,bedName,currentStatus from MasterBedTbl where nursingCategoryTbl.masterRateTypeTbl.rateTypeId="+nuCat.getMasterRateTypeTbl().getRateTypeId()+" and nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"").list();
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bed  = new MasterBedTbl();
						Object[] bedObj = (Object[])bedIt.next();
						bed.setBedId(Integer.valueOf(bedObj[0].toString()));
						bed.setBedName(bedObj[1].toString());
						bed.setCurrentStatus(bedObj[2].toString());
						
						if(bed.getCurrentStatus().equalsIgnoreCase("B") || bed.getCurrentStatus().equalsIgnoreCase("O") || bed.getCurrentStatus().equalsIgnoreCase("MD")){
							BookBedTbl book = (BookBedTbl)session.createQuery("from BookBedTbl b where b.masterBedTbl.bedId='"+bed.getBedId()+"' and b.episodeDetailsTbl.status='open' and b.cancelFlag=0").setMaxResults(1).uniqueResult();
							if(book!=null && book.getPatientDetailsTbl()!=null){
								bed.setPat(book.getPatientDetailsTbl());
							}
							if(book!=null && book.getEpisodeDetailsTbl()!=null){
								bed.setEpisode(book.getEpisodeDetailsTbl());
							}
						}
						bedFList.add(bed);
					}
					ArrayList bedsList	=  	new ArrayList(bedFList);
					nuCat.setBed(bedsList);
					finalList.add(nuCat);
				}
				ArrayList nuCat = new ArrayList(finalList);
				mNurse.setNurseCat(nuCat);
				mainList.add(mNurse);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}
	
	/**
	 * @param treatmentId
	 * @return bed list
	 */
	public ArrayList searchEmergencyBedView(int treatmentId,String priorityZone) {
		ArrayList<Object[]> bedList				=	new ArrayList<Object[]>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bedList=(ArrayList) session.createQuery("select bedId,bedName,currentStatus from MasterBedTbl where nursingCategoryTbl.masterRateTypeTbl.rateTypeId='"+treatmentId+"' and nursingCategoryTbl.masterRateTypeTbl.priorityZone='"+priorityZone+"' ").list();
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bedList;
	}
	
	/**
	 * @param fdate
	 * @param tdate
	 * @param pid
	 * @param tblname
	 * @return list of booking bed or waiting bed
	 */
	public boolean checkingPatientID(String fdate,String tdate,String pid,String tblname) {
		boolean flag = false ;
		ArrayList list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(tblname.equalsIgnoreCase("BookBedTbl")){
				list = (ArrayList)session.createQuery("select b.bookingId from "+tblname+" b where b.patientDetailsTbl.patientId='"+pid+"' and '"+util.getCurrentServerDate()+"' between date(b.dateFrom) and date(b.dateTo) and episodeDetailsTbl.episodeId is null and b.cancelFlag='0'").list();
				//list							=	(ArrayList)session.createQuery("from "+tblname+" b where "+util.getDateFunction()+"(b.dateTo)>='"+sdf.format(sdf1.parse(fdate))+"' and "+util.getDateFunction()+"(b.dateFrom)<='"+sdf.format(sdf1.parse(tdate))+"' and b.patientDetailsTbl.patientId='"+pid+"' ").list();
			} else if(tblname.equalsIgnoreCase("WaitBedTbl")){
				list							=	(ArrayList)session.createQuery("from "+tblname+" b where "+util.getDateFunction()+"(b.dateTo)>='"+sdf.format(sdf1.parse(fdate))+"' and "+util.getDateFunction()+"(b.dateFrom)<='"+sdf.format(sdf1.parse(tdate))+"' and b.patientDetailsTbl.patientId='"+pid+"'").list();		
			}
		
			if(list!=null && list.size()>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.beginTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	/**
	 * @param bookBedBean
	 * @return void
	 */
	public int updateBookBed(BookBedTbl bookBedBean){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		int  i              = 	0;    
		try{
			session.beginTransaction();
			i							=	session.createQuery("update BookBedTbl b set b.masterBedTbl.bedId='"+bookBedBean.getMasterBedTbl().getBedId()+"' ,b.masterRateTypeTbl.rateTypeId='"+bookBedBean.getMasterRateTypeTbl().getRateTypeId()+"',b.lineId='"+bookBedBean.getLineId()+"'  where b.bookingId='"+bookBedBean.getBookingId()+"'").executeUpdate(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return i;
	}
	/**
	 * @param vo
	 * @return flag
	 *//*

	/**
	 * @param vo
	 * @return Book Bed list
	 */
	public ArrayList getBookingIDDetails(SearchBedInputVO vo) {
		ArrayList list							=	new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list								=	(ArrayList)session.createQuery("from BookBedTbl b where b.bookingId='"+vo.getBookingID()+"'").list();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	/**
	 * @param vo
	 * @return flag
	 */
	public boolean deleteBookingID(BookBedTbl vo){
		boolean flag 							= 	false;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.delete(vo);
			session.getTransaction().commit();
			flag 								= 	true;
		}catch(Exception e){
			flag 								= 	false;
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	/**
	 * @param patientID
	 * @return episode details
	 */
	public EpisodeDetailsTbl getepisodeID(String patientID) {
		EpisodeDetailsTbl epd					=	new EpisodeDetailsTbl();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			epd									=	(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.status='open' and e.episodeType!='opd' and e.patientDetailsTbl.patientId='"+patientID+"'").uniqueResult();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return epd;
	}
	/**
	 * @param bedID
	 * @return i
	 *//*
	
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status) {
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	
	public BookBedTbl getPatientBedDetails(String bedID, String patientID) {
		int bedId								=	Integer.parseInt(bedID);
		BookBedTbl bvo							=	new BookBedTbl();
		ArrayList list							=	new ArrayList();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list								=	(ArrayList)session.createQuery("from BookBedTbl b where b.masterBedTbl.bedId="+bedId+" and b.patientDetailsTbl.patientId='"+patientID+"'").list();
			for(int i=0;i<list.size();i++){
				bvo 							= 	(BookBedTbl)list.get(i);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bvo;
	}
	/**
	 * @param bedID
	 * @param patientID
	 * @return book bed details
	 */
	public AdmissionCheckListTbl getAdmissionDetails(String bedID, String patientID) {
		int bedId								=	Integer.parseInt(bedID);
		AdmissionCheckListTbl bvo				=	new AdmissionCheckListTbl();
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bvo=(AdmissionCheckListTbl)session.createQuery("from AdmissionCheckListTbl b where b.masterBedTbl.bedId="+bedId+" and b.patientDetailsTbl.patientId='"+patientID+"' and b.episodeDetailsTbl.status='open'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bvo;
	}
	/**
	 * @param patientId,episodeId,rateTypeId
	 * @return i
	 */
	public int updateEpisodePayerPlan(String patId,String episodeId,int rateType,Session currentSession){  	
		int  i = 0;  
		if(currentSession!=null){
			try{
				i =	currentSession.createQuery("update EpisodePayerPlanTbl e set e.masterRateTypeTbl.rateTypeId='"+rateType+"' where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate(); 
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			currentSession.beginTransaction();
			try{
				i =	currentSession.createQuery("update EpisodePayerPlanTbl e set e.masterRateTypeTbl.rateTypeId='"+rateType+"' where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate(); 
				currentSession.getTransaction().commit();
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
		    }
		}
		return i;
	}
	/**
	 * @param episodeId
	 * @return flag
	 */
	public boolean getLabDetails(String episodeId) {
		ArrayList labList = null;
		boolean flag = false;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			labList							= (ArrayList)session.createQuery("select l.sampleId from LabSampleMcTbl l  where l.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			if(labList!=null && labList.size()>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	/**
	 * @param episodeId
	 * @return flag
	 */
	public boolean getMedicalDischargeDetails(String episodeId) {
		ArrayList labList = null;
		boolean flag = false;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			labList							= (ArrayList)session.createQuery("select md.dischargeId from MedicalDischargeDetailsTbl md  where md.episodeDetailsTbl.episodeId='"+episodeId+"' and md.cancelFlag=0").list();
			if(labList!=null && labList.size()>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	/**
	 * @param episodeId
	 * @return flag
	 */
	public boolean checkMedicationOrder(String episodeId) {
		boolean flag = false;
		Long drugsCount = 0l;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			drugsCount = (Long)session.createQuery("select count(ed.serviceRenderedId) from EpisodeServiceRenderedTbl ed  where ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.msMatServiceHeaderSpTbl.mtposMara='NORM' and ed.deleteFlag=1 ").uniqueResult();
			if(drugsCount!=null && drugsCount>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	/**
	 * @param episodeId
	 * @return flag
	 */
	public boolean checkPendingServices(String episodeId) {
		boolean flag = false;
		Long pendingServCount = 0l;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			pendingServCount = (Long)session.createQuery("select count(ed.serviceRenderedId) from EpisodeServiceRenderedTbl ed  where ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.serviceAvail=0 and ed.deleteFlag=1 and ed.msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001','DROP000021') ").uniqueResult();
			if(pendingServCount!=null && pendingServCount>0){
				flag = true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return flag;
	}
	public ArrayList getBedsCount(){
		ArrayList finalList = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList<MasterFloorTbl> floorList = (ArrayList<MasterFloorTbl>)session.createQuery("from MasterFloorTbl").list();
			ArrayList<Object []> rateList = (ArrayList<Object []>)session.createSQLQuery(" select rate_type_id,rate_type_desc from master_rate_type_tbl where episode_Type in ('ipd','emg','dac') and  rate_type_id in(select distinct(rate_type_id) from nursing_category_assgn_tbl) order by rate_Type_Desc asc").list();
			HashMap<String,HashMap<String,BedCountVO>> floor = new HashMap();
			HashMap<String,BedCountVO> rateType = null;
			for (MasterFloorTbl mf : floorList) {
				rateType	= new HashMap();
				for (Object[] mr : rateList) {
					BedCountVO vo = new BedCountVO();
					Long availBeds=0l;
					Long bookedBeds=0l;
					//Long maintinenceBeds=0l;
					Long roomcleaningBeds=0l;
					availBeds = (Long)session.createQuery("select count(mb.bedId) from MasterBedTbl mb where mb.currentStatus='A' and mb.nursingCategoryTbl.masterFloorTbl.floorId='"+mf.getFloorId()+"' and mb.nursingCategoryTbl.masterRateTypeTbl.rateTypeId='"+mr[0]+"'").uniqueResult();
					bookedBeds = (Long)session.createQuery("select count(mb.bedId) from MasterBedTbl mb where mb.currentStatus in('B','O','MD','FD') and mb.nursingCategoryTbl.masterFloorTbl.floorId='"+mf.getFloorId()+"' and mb.nursingCategoryTbl.masterRateTypeTbl.rateTypeId='"+mr[0]+"'").uniqueResult();
					//maintinenceBeds = (Long)session.createQuery("select count(mb.bedId) from MasterBedTbl mb where mb.currentStatus='M' and mb.nursingCategoryTbl.masterFloorTbl.floorId='"+mf.getFloorId()+"' and mb.nursingCategoryTbl.masterRateTypeTbl.rateTypeId='"+mr[0]+"'").uniqueResult();
					roomcleaningBeds = (Long)session.createQuery("select count(mb.bedId) from MasterBedTbl mb where mb.currentStatus='RC' and mb.nursingCategoryTbl.masterFloorTbl.floorId='"+mf.getFloorId()+"' and mb.nursingCategoryTbl.masterRateTypeTbl.rateTypeId='"+mr[0]+"'").uniqueResult();
					if(availBeds!=null){
						vo.setAvailBeds(availBeds);
					}else{
						availBeds=0l;
					}
					if(bookedBeds!=null){
						vo.setBookedBeds(bookedBeds);
					}
					else{
						bookedBeds=0l;
					}
					/*if(maintinenceBeds!=null){
						vo.setMaintanenceBeds(maintinenceBeds);
					}else{
						maintinenceBeds=0l;
					}*/
					if(roomcleaningBeds!=null){
						vo.setRoomcleaningBeds(roomcleaningBeds);
					}else{
						roomcleaningBeds=0l;
					}
						
					rateType.put(mr[1].toString(), vo);
				}
				floor.put(mf.getFloorDesc(), rateType);
			}
			finalList.add(rateList);
			finalList.add(floor);
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return finalList;
	}
	public ArrayList getMedicationOrder(String episodeId) {
		ArrayList medicationList = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			medicationList = (ArrayList)session.createQuery(" select ed.msMatServiceHeaderSpTbl.materialDesc,ed.serviceAvail from EpisodeServiceRenderedTbl ed where ed.episodeDetailsTbl.episodeId='"+episodeId+"' and ed.msMatServiceHeaderSpTbl.mtposMara='NORM' and ed.deleteFlag=1 ").list();
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return medicationList;
	}
	public JsonArray getPendingServices(String episodeId) {
		JsonArray finArray = new JsonArray();
		Session session =	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list	=	session.createQuery("select e.masterMaterialGroupSpTbl.materialGroupSpId,e.masterMaterialGroupSpTbl.materialGroupSpDesc from EpisodeServiceRenderedTbl e where e.serviceAvail=0 and e.deleteFlag=1 and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.materialServiceSpId!='BEDC000001' and e.msMatServiceHeaderSpTbl.materialServiceSpId!='DROP000021' group by e.masterMaterialGroupSpTbl.materialGroupSpId,e.masterMaterialGroupSpTbl.materialGroupSpDesc").list();
			JsonObject row 		= null;
			Iterator it = list.iterator();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			while(it.hasNext()){
				row 				= 	new JsonObject();
				Object[] obj=(Object[])it.next();
				if(obj[1]!=null){
					row.addProperty("servGroupName", obj[1].toString());
				}
				if(obj[0]!=null){
					ArrayList chList = (ArrayList)session.createQuery("select e.msMatServiceHeaderSpTbl.materialDesc,e.generatedDate from EpisodeServiceRenderedTbl e where e.serviceAvail=0 and e.deleteFlag=1 and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId='"+obj[0].toString()+"' order by serviceRenderedId desc").list();
					Iterator chIt = chList.iterator();
					JsonArray chArray = new JsonArray();
					JsonObject chRow = null;
					while(chIt.hasNext()){
						chRow = new JsonObject();
						Object serObj[] = (Object[])chIt.next();
						if(serObj[0]!=null && serObj.length>=0){
							chRow.addProperty("serviceName", serObj[0].toString());
						}
						if(serObj[1]!=null && serObj.length>=1){
							chRow.addProperty("orderDate", sdf.format(serObj[1]));
						}
						chRow.addProperty("icon","");
						chArray.add(chRow);
					}
					row.add("servArray", chArray);
				}
				finArray.add(row);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return finArray;
	}
	public boolean checkBedStatus(int bedId){
		boolean flag = false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			String currentStatus = (String)session.createQuery("select currentStatus from MasterBedTbl where bedId='"+bedId+"' ").uniqueResult();
			if(currentStatus!=null && currentStatus.equalsIgnoreCase("A")){
				flag = true;
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public Object[] getIconsUnderBed(String episodeId){
		Object[] obj = new Object[6];
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(fun_epi_stat_summ(:episodeId))");
			query.setParameter("episodeId", episodeId);
			obj = (Object[])query.uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	//code added by varshini for cancel bed
	public int getCurrentFloorIdByPatientId(String patientId) {
		int floorId = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Object obj = session.createQuery("select b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId from BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.cancelFlag=0 and '"+util.getCurrentServerDate()+"' between "+util.getDateFunction()+"(b.dateFrom) and "+util.getDateFunction()+"(b.dateTo) and b.episodeDetailsTbl.episodeId is null ").uniqueResult();
			if(obj!=null){
				floorId = Integer.parseInt(obj.toString());
			}
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return floorId;
	}
	public BookBedTbl getBookBedDetailsByPatientId(String patientId) {
		BookBedTbl bookBed = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			bookBed = (BookBedTbl)session.createQuery("from BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.cancelFlag=0 and '"+util.getCurrentServerDate()+"' between "+util.getDateFunction()+"(b.dateFrom) and "+util.getDateFunction()+"(b.dateTo) and b.episodeDetailsTbl.episodeId is null").uniqueResult();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bookBed;
	}
	public ArrayList searchBedViewForEditBed(SearchBedInputVO vo) {
		ArrayList mainList				=	new ArrayList();
		MasterBedTbl bed = null;
		MasterRateTypeTbl rateType = null;
		MasterFloorTbl floor = null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List nurActivityList = session.createQuery("select nursingStationId,nursingStationDesc from MasterNursingStationTbl where masterFloorTbl.floorId="+vo.getFloorId()+" ").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterNursingStationTbl mNurse = new MasterNursingStationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mNurse.setNursingStationId(Integer.valueOf(nursingObj[0].toString()));
				mNurse.setNursingStationDesc(nursingObj[1].toString());
				List catList=session.createQuery("select n.masterRateTypeTbl.rateTypeId,n.masterRateTypeTbl.rateTypeDesc,n.masterNursingStationTbl.masterFloorTbl.floorId,n.masterNursingStationTbl.masterFloorTbl.floorDesc from NursingCategoryAssgnTbl n where n.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+" ").list();
				Iterator catIt = catList.iterator();
				ArrayList finalList	= new ArrayList();
				while(catIt.hasNext()){
					NursingCategoryAssgnTbl nuCat = new NursingCategoryAssgnTbl();
					Object[] nurCatObj = (Object[])catIt.next();
					rateType = new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.valueOf(nurCatObj[0].toString()));
					rateType.setRateTypeDesc(nurCatObj[1].toString());
					nuCat.setMasterRateTypeTbl(rateType);
					floor = new MasterFloorTbl();
					floor.setFloorId(Integer.valueOf(nurCatObj[2].toString()));
					floor.setFloorDesc(nurCatObj[3].toString());
					nuCat.setMasterFloorTbl(floor);
					List bedFList = new ArrayList();
					List bedList = session.createQuery("select bedId,bedName,currentStatus from MasterBedTbl where nursingCategoryTbl.masterRateTypeTbl.rateTypeId="+nuCat.getMasterRateTypeTbl().getRateTypeId()+" and nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"").list();
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bed  = new MasterBedTbl();
						Object[] bedObj = (Object[])bedIt.next();
						bed.setBedId(Integer.valueOf(bedObj[0].toString()));
						bed.setBedName(bedObj[1].toString());
						bed.setCurrentStatus(bedObj[2].toString());
						if(bed.getCurrentStatus().equalsIgnoreCase("B") || bed.getCurrentStatus().equalsIgnoreCase("O") || bed.getCurrentStatus().equalsIgnoreCase("MD")){
							BookBedTbl book = (BookBedTbl)session.createQuery("from BookBedTbl b where b.masterBedTbl.bedId='"+bed.getBedId()+"' and b.cancelFlag=0 and  b.episodeDetailsTbl.episodeId is null ").setMaxResults(1).uniqueResult();
							if(book!=null && book.getPatientDetailsTbl()!=null){
								bed.setPat(book.getPatientDetailsTbl());
							}
							if(book!=null && book.getEpisodeDetailsTbl()!=null){
								bed.setEpisode(book.getEpisodeDetailsTbl());
							}
						}
						bedFList.add(bed);
					}
					ArrayList bedsList	=  	new ArrayList(bedFList);
					nuCat.setBed(bedsList);
					finalList.add(nuCat);
				}
				ArrayList nuCat = new ArrayList(finalList);
				mNurse.setNurseCat(nuCat);
				mainList.add(mNurse);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}//end 
	
	//Added by vijaykumar.t for rateType wise bed
	/**
	 * @param vo
	 * @return bed list
	 */
	public ArrayList searchBed(SearchBedInputVO vo) {
		ArrayList mainList				=	new ArrayList();
		MasterBedTbl bed = null;
		MasterRateTypeTbl rateType = null;
		MasterFloorTbl floor = null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List nurActivityList = session.createQuery("select n.masterNursingStationTbl.nursingStationId,n.masterFloorTbl.floorId from NursingCategoryAssgnTbl n where n.masterRateTypeTbl.rateTypeId="+vo.getRateTypeId()+" ").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterNursingStationTbl mNurse = new MasterNursingStationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mNurse.setNursingStationId(Integer.valueOf(nursingObj[0].toString()));
				int i=(Integer)nursingObj[1];
				MasterFloorTbl mat=new MasterFloorTbl();
				mat.setFloorId(i);
				mNurse.setMasterFloorTbl(mat);
				List catList=session.createQuery("select n.masterRateTypeTbl.rateTypeId,n.masterRateTypeTbl.rateTypeDesc,n.masterNursingStationTbl.masterFloorTbl.floorId,n.masterNursingStationTbl.masterFloorTbl.floorDesc from NursingCategoryAssgnTbl n where n.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"and n.masterFloorTbl.floorId="+mNurse.getMasterFloorTbl().getFloorId()+"and n.masterRateTypeTbl.rateTypeId="+vo.getRateTypeId()+" ").list();
				Iterator catIt = catList.iterator();
				ArrayList finalList	= new ArrayList();
				while(catIt.hasNext()){
					NursingCategoryAssgnTbl nuCat = new NursingCategoryAssgnTbl();
					
					Object[] nurCatObj = (Object[])catIt.next();
					rateType = new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.valueOf(nurCatObj[0].toString()));
					rateType.setRateTypeDesc(nurCatObj[1].toString());
					nuCat.setMasterRateTypeTbl(rateType);
					floor = new MasterFloorTbl();
					floor.setFloorId(Integer.valueOf(nurCatObj[2].toString()));
					floor.setFloorDesc(nurCatObj[3].toString());
					nuCat.setMasterFloorTbl(floor);
					List bedFList = new ArrayList();
					List bedList = session.createQuery("select b.bedId,b.bedName,b.currentStatus from MasterBedTbl b where b.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"and b.nursingCategoryTbl.masterRateTypeTbl.rateTypeId="+vo.getRateTypeId()+" ").list();
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bed  = new MasterBedTbl();
						Object[] bedObj = (Object[])bedIt.next();
						bed.setBedId(Integer.valueOf(bedObj[0].toString()));
						bed.setBedName(bedObj[1].toString());
						bed.setCurrentStatus(bedObj[2].toString());
						
						if(bed.getCurrentStatus().equalsIgnoreCase("B") || bed.getCurrentStatus().equalsIgnoreCase("O") || bed.getCurrentStatus().equalsIgnoreCase("MD")){
							BookBedTbl book = (BookBedTbl)session.createQuery("from BookBedTbl b where b.masterBedTbl.bedId='"+bed.getBedId()+"' and b.episodeDetailsTbl.status='open' and b.cancelFlag=0").setMaxResults(1).uniqueResult();
							if(book!=null && book.getPatientDetailsTbl()!=null){
								bed.setPat(book.getPatientDetailsTbl());
							}
							if(book!=null && book.getEpisodeDetailsTbl()!=null){
								bed.setEpisode(book.getEpisodeDetailsTbl());
							}
						}
						bedFList.add(bed);
					}
					ArrayList bedsList	=  	new ArrayList(bedFList);
					nuCat.setBed(bedsList);
					finalList.add(nuCat);
				}
				ArrayList nuCat = new ArrayList(finalList);
				mNurse.setNurseCat(nuCat);
				mainList.add(mNurse);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}
	
}