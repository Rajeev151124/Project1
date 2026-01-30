package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.CardiologyResultTbl;
import com.cgsl.neura.bean.IPDCardiologyWorkListVO;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class CardiologyWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 			= 	 UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(CardiologyWorkListDAO.class);	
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
					"from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open' and e.cancelledRemarks is  null and e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				/*case 6:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;*/
				case 10:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('opd','diag','hlck','proc') and e.episodeDetailsTbl.status='open' and e.cancelledRemarks is  null and e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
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
		SimpleDateFormat sdf1			=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2			=	new SimpleDateFormat("yyyy-MM-dd");
		List<IPDCardiologyWorkListVO> screeningList		= 	null;
		ArrayList finalList				=	null;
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
					"e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId,e.msMatServiceHeaderSpTbl.materialServiceSpId," +
					"e.msMatServiceHeaderSpTbl.materialDesc," +
					"e.generatedBy,e.generatedDate,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.serviceRenderedId,e.status " +
					"from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +					
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"e.cancelledRemarks is  null and "+
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"e.masterMaterialGroupSpTbl.materialGroupSpId='20' ");
			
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
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.dob  "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc  "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append("order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;	
				case 11:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
			}
			
			String query					=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where e.deleteFlag='1' and e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +					
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"e.cancelledRemarks is  null and "+
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"e.masterMaterialGroupSpTbl.materialGroupSpId='20' ");
			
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
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDCardiologyWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDCardiologyWorkListVO();
				if(obj.length>0 && obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj.length>1 && obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj.length>2 && obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj.length>3 && obj[3]!=null){
					workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
				}
				if(obj.length>4 && obj[4]!=null){
					workVo.setGender(obj[4].toString());
				}
				if(obj.length>5 && obj[5]!=null){
					workVo.setEpisodeId(obj[5].toString());
				}
				if(obj.length>6 && obj[6]!=null){
					workVo.setServiceId(obj[6].toString());
				}				
				if(obj.length>7 && obj[7]!=null){
					workVo.setServiceName(obj[7].toString());
				}
				if(obj.length>8 && obj[8]!=null){
					workVo.setPrescribedBy(obj[8].toString());
				}
				if(obj.length>9 && obj[9]!=null){
					workVo.setGeneratedDate((Date)obj[9]);
				}
				if(obj.length>10 && obj[10]!=null){
					workVo.setFloor(obj[10].toString());
				}
				if(obj.length>11 && obj[11]!=null){
					workVo.setNursingStation(obj[11].toString());
				}
				if(obj.length>12 && obj[12]!=null){
					workVo.setRoom(obj[12].toString());
				}
				if(obj.length>13 && obj[13]!=null){
					workVo.setBedName(obj[13].toString());
				}
				if(obj.length>14 && obj[14]!=null){
					workVo.setServiceRenderedId(obj[14].toString());
				}
				if(obj.length>15 && obj[15]!=null){
					workVo.setStatus(obj[15].toString());
				}
				finalList.add(workVo);
			}	
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);
	}
	
	public EntityWithPageCount searchCardiologyForCancelPatientIpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf			=	new SimpleDateFormat(datFormat);
		SimpleDateFormat sdf1			=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2			=	new SimpleDateFormat("yyyy-MM-dd");
		List<IPDCardiologyWorkListVO> screeningList		= 	null;
		ArrayList finalList				=	null;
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
					"e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId,e.msMatServiceHeaderSpTbl.materialServiceSpId," +
					"e.msMatServiceHeaderSpTbl.materialDesc," +
					"e.generatedBy,e.generatedDate,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc," +
					"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.serviceRenderedId,e.cancelledRemarks " +
					"from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where  e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +
					" (e.deleteFlag='0' or e.cancelledRemarks is not  null) and "+
					"b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
					"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
					"e.masterMaterialGroupSpTbl.materialGroupSpId='20' ");
			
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
						"(UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or " +
						"(UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;	
				case 11:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName "+sortDirection+"");
					break;	
					
			}
			
			String query					=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e,BookBedTbl b " +
					"where e.episodeDetailsTbl.episodeType in('ipd','emg','dac') and " +
			        " (e.deleteFlag='0' or e.cancelledRemarks is not  null) and "+
			        "b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId  and " +
		        	"b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and " +
			        "e.masterMaterialGroupSpTbl.materialGroupSpId='20' ");
			
	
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
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDCardiologyWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDCardiologyWorkListVO();
				if(obj.length>0 && obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj.length>1 && obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj.length>2 && obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj.length>3 && obj[3]!=null){
					workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
				}
				if(obj.length>4 && obj[4]!=null){
					workVo.setGender(obj[4].toString());
				}
				if(obj.length>5 && obj[5]!=null){
					workVo.setEpisodeId(obj[5].toString());
				}
				if(obj.length>6 && obj[6]!=null){
					workVo.setServiceId(obj[6].toString());
				}				
				if(obj.length>7 && obj[7]!=null){
					workVo.setServiceName(obj[7].toString());
				}
				if(obj.length>8 && obj[8]!=null){
					workVo.setPrescribedBy(obj[8].toString());
				}
				if(obj.length>9 && obj[9]!=null){
					workVo.setGeneratedDate((Date)obj[9]);
				}
				if(obj.length>10 && obj[10]!=null){
					workVo.setFloor(obj[10].toString());
				}
				if(obj.length>11 && obj[11]!=null){
					workVo.setNursingStation(obj[11].toString());
				}
				if(obj.length>12 && obj[12]!=null){
					workVo.setRoom(obj[12].toString());
				}
				if(obj.length>13 && obj[13]!=null){
					workVo.setBedName(obj[13].toString());
				}
				if(obj.length>14 && obj[14]!=null){
					workVo.setServiceRenderedId(obj[14].toString());
				}
				if(obj.length>15 && obj[15]!=null){
					workVo.setCancellRemarks(obj[15].toString());
				}
				finalList.add(workVo);
			}	
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);
	}
	
	public MasterTestParametersTbl display(MasterTestParametersTbl bean) {
		Session session 				= 	null;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			bean						=	(MasterTestParametersTbl)session.createQuery("from MasterTestParametersTbl m where m.testParamId='"+bean.getTestParamId()+"' ").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bean;
	}
	
	public String search(CardiologyResultTbl bean) {
		ArrayList list 					= 	null;
		Session session 				= 	null;
		String listOfParameters 		= 	"";
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 						= 	(ArrayList)session.createQuery("select a.masterTestParametersTbl.testParamId from AssignParametersTbl a where a.masterTestTbl.testId='"+bean.getMasterTestTbl().getTestId()+"'").list();
			if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters = list.get(i).toString();
					else
						listOfParameters = listOfParameters+","+list.get(i).toString();  
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
			return listOfParameters;
	}
	
	
	public ArrayList cardioPrintResultsearch(String patientId,String dateFrom,String dateTo) {
		ArrayList list 				= 	new ArrayList();
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		boolean firstClause 		= 	true;
		Session session				=	null;
		try {
			StringBuffer queryBuf  	= 	null;
			String fromDate			=	"";
			String toDate			=	"";
			if(dateFrom!=null && !dateFrom.equalsIgnoreCase("") && dateTo!=null && !dateTo.equalsIgnoreCase("")){
				fromDate				= 	sdf.format(sdf1.parse(dateFrom));
				toDate					= 	sdf.format(sdf1.parse(dateTo));
			}
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			queryBuf  	= new StringBuffer(" from CardiologyResultTbl ");
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				queryBuf.append(" where patientDetailsTbl.patientId='"+patientId+"' ");
			    firstClause 		= 	false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ("+util.getDateFunction()+"(generatedDate) between '"+ fromDate + "' and '" + toDate+ "')");
			}
			String hqlQuery 		= 	queryBuf.toString(); 
			list=(ArrayList)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public void updatePrintCount(String patId,String cardiologyResultId,int printCount){
		Session session 	= 	null;
		try{
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String usql					=	"update CardiologyResultTbl set printCount='"+printCount+"' where cardiologyResultId='"+cardiologyResultId+"' and patientDetailsTbl.patientId='"+patId+"'";
			session.createQuery(usql).executeUpdate(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	}
	
	public int getPrintCount(String patId,String cardiologyResultId,int printCount){
		Session session 	= 	null;
		int printCnt   		= 	0;  
		try{
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String usql					=	"select printCount from CardiologyResultTbl where cardiologyResultId='"+cardiologyResultId+"' and patientDetailsTbl.patientId='"+patId+"'";
			Integer prCnt     				=	(Integer) session.createQuery(usql).uniqueResult(); 
			if(prCnt!=null){
				printCnt	=	prCnt;
			}else{
				printCnt	=	0;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return printCnt;
	}
	
	public int updateServiceAvail(String patId,int serviceRenderedId){
		Session session 	= 	null;
		int  i              = 	0;    
		try{
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();			
			String usql					=	"update EpisodeServiceRenderedTbl set serviceAvail='1',confirmedQty=1 where serviceRenderedId='"+serviceRenderedId+"' and patientDetailsTbl.patientId='"+patId+"'";
			i							=	session.createQuery(usql).executeUpdate(); 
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
	
	public boolean updateEpisodeServiceRenderedForCanceCardiologyService(String serviceRendId,String cancelledBywhom,String cancelledDate,String cancelledRemarks,String cancelledAutorizedBy) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.cancelledByWhom='"+cancelledBywhom+"', l.cancelledDate='"+cancelledDate+
												"', l.cancelledRemarks='"+cancelledRemarks+"', l.canelAuthorizedBy='"+ cancelledAutorizedBy+"' ,l.deleteFlag='0' where  l.serviceRenderedId="+Integer.parseInt(serviceRendId)+" and l.deleteFlag='1'";;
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
	
	public EntityWithPageCount searchCardiologyForCancelPatientOpd(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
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
					"from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and (e.deleteFlag='0' or e.cancelledRemarks is not  null)  and e.episodeDetailsTbl.status='open'   and e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and e.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.dob "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.paymentFlag='1' and (e.deleteFlag='0' or e.cancelledRemarks is not  null)  and e.episodeDetailsTbl.status='open'   and e.masterMaterialGroupSpTbl.materialGroupSpId='20'");
		                                                                                                                             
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
	
	public boolean updateEpisodeServiceRenderedTblForStatus(String serviceRendId) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update EpisodeServiceRenderedTbl l set l.serviceAvail = '1',l.status='Arrived'  where  l.serviceRenderedId="+Integer.parseInt(serviceRendId)+" and l.deleteFlag='1'";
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
