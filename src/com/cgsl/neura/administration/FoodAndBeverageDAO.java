package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DieticianWorklistOpdTbl;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FoodBeveragesTbl;
import com.cgsl.neura.bean.MasterDietConfTbl;
import com.cgsl.neura.bean.MasterDietModifierTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class FoodAndBeverageDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(FoodAndBeverageDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	/**
	 * @param user
	 * @return
	 */
	
	public EntityWithPageCount searchFWL(int nursingId,int floorId,String patId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf1					=	new SimpleDateFormat(util.getDateFormat());
		List screeningList 						= 	null;
		int size	=	0;
		List<FoodBeveragesTbl> screeningListFinal 	= 	new ArrayList();
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.foodBeveragesId,e.dieticianWorklistTbl.patientDetailsTbl.patientId,e.dieticianWorklistTbl.patientDetailsTbl.firstName,e.dieticianWorklistTbl.patientDetailsTbl.lastName," +
					" e.dieticianWorklistTbl.episodeDetailsTbl.episodeId,e.dieticianWorklistTbl.masterDietTypeTbl.dietTypeDesc,e.dieticianWorklistTbl.selectedItems,e.dieticianWorklistTbl.mealType,e.dieticianWorklistTbl.episodeDetailsTbl.generatedDate," +
					" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
					" bb.masterBedTbl.bedName,e.dieticianWorklistTbl.reasonForChange,e.dieticianWorklistTbl.masterDietModifierTbl.dietModifierDesc,e.dieticianWorklistTbl.updatedTime,e.dieticianWorklistTbl.feedFlag,e.dieticianWorklistTbl.remarks_rx,e.dieticianWorklistTbl.remarks," +
					" bb.masterRateTypeTbl.rateTypeDesc,e.dieticianWorklistTbl.updatedBy " +
					" from FoodBeveragesTbl e,BookBedTbl bb " +
					" where e.status='Undelivered' and e.dieticianWorklistTbl.episodeDetailsTbl.status='open'"+
					" and bb.patientDetailsTbl.patientId=e.dieticianWorklistTbl.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=e.dieticianWorklistTbl.episodeDetailsTbl.episodeId ");
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and e.dieticianWorklistTbl.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf.append(" and bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf.append(" and  bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.dieticianWorklistTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.clinicalId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.mealType) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.masterDietTypeTbl.dietTypeDesc) like '%"+searchString+"%') " +
						" or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.remarks) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.masterDietModifierTbl.dietModifierDesc) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.updatedBy) like '%"+searchString+"%') )");
			}
			//queryBuf.append(" order by e.dieticianWorklistTbl.generatedDate desc ");
			//sohaib
			switch(sortColumn) {
			case 0:
//				queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.patientId "+sortDirection+"");
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.dieticianWorklistTbl.updatedTime desc");
				break;
		    case 1:
				queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.patientId "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.firstName "+sortDirection+"");
				break;	
			case 4:
				queryBuf.append(" order by e.dieticianWorklistTbl.masterDietTypeTbl.dietTypeDesc "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.dieticianWorklistTbl.mealType "+sortDirection+"");
				break;	
			case 6:
				queryBuf.append(" order by e.dieticianWorklistTbl.masterDietModifierTbl.dietModifierDesc "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.dieticianWorklistTbl.selectedItems "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by e.dieticianWorklistTbl.episodeDetailsTbl.generatedDate "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by  bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by bb.masterBedTbl.bedName "+sortDirection+"");
				break;	
			case 12:
				queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by e.dieticianWorklistTbl.remarks "+sortDirection+"");
				break;	
			case 14:
				queryBuf.append(" order by e.dieticianWorklistTbl.reasonForChange "+sortDirection+"");
				break;
			case 15:
				queryBuf.append(" order by e.dieticianWorklistTbl.reasonForChange "+sortDirection+"");
				break;
			case 16:
				queryBuf.append(" order by e.dieticianWorklistTbl.remarks_rx "+sortDirection+"");
				break;	
		}
//			switch(sortColumn) {
//				case 0:
//					queryBuf.append(" order by e.dieticianWorklistTbl.generatedDate "+sortDirection+"");
//					break;
//			    case 1:
//					queryBuf.append(" order by e.foodBeveragesId "+sortDirection+"");
//					break;
//				case 2:
//					queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.patientId "+sortDirection+"");
//					break;
//				case 3:
//					queryBuf.append(" order by e.dieticianWorklistTbl.patientDetailsTbl.firstName "+sortDirection+"");
//					break;	
//				case 4:
//					queryBuf.append(" order by e.dieticianWorklistTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
//					break;
//				case 5:
//					queryBuf.append(" order by e.dieticianWorklistTbl.clinicalId "+sortDirection+"");
//					break;	
//				case 6:
//					queryBuf.append(" order by e.dieticianWorklistTbl.mealType "+sortDirection+"");
//					break;
//				case 7:
//					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
//					break;
//				case 8:
//					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc"+sortDirection+"");
//					break;
//				case 9:
//					queryBuf.append(" order by e.dieticianWorklistTbl.remarks"+sortDirection+"");
//					break;
//				case 10:
//					queryBuf.append(" order by e.dieticianWorklistTbl.reasonForChange"+sortDirection+"");
//					break;
//				case 11:
//					queryBuf.append(" order by bb.masterBedTbl.bedName "+sortDirection+"");
//					break;	
//				case 12:
//					queryBuf.append(" order e.dieticianWorklistTbl.updatedBy "+sortDirection+"");
//					break;
//				case 13:
//					queryBuf.append(" order by e.dieticianWorklistTbl.remarks_rx "+sortDirection+"");
//					break;	
//				case 14:
//					queryBuf.append(" order by bb.masterBedTbl.bedName "+sortDirection+"");
//					break;	
//			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.foodBeveragesId) from FoodBeveragesTbl e,BookBedTbl bb " +
					" where e.status='Undelivered' and e.dieticianWorklistTbl.episodeDetailsTbl.status='open'"+
					" and bb.patientDetailsTbl.patientId=e.dieticianWorklistTbl.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=e.dieticianWorklistTbl.episodeDetailsTbl.episodeId ");
			if(patId!=null && !patId.equals("")){
				queryBuf1.append(" and e.dieticianWorklistTbl.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf1.append(" and bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf1.append(" and  bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.dieticianWorklistTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.clinicalId) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.mealType) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.masterDietTypeTbl.dietTypeDesc) like '%"+searchString+"%') " +
						" or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.remarks) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.masterDietModifierTbl.dietModifierDesc) like '%"+searchString+"%') or (UPPER(e.dieticianWorklistTbl.updatedBy) like '%"+searchString+"%') )");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			log.info("------------------- "+query);
			Query qry 	= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FoodBeveragesTbl>) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				PatientDetailsTbl patDet		=	null;
				EpisodeDetailsTbl ed			=	null;
				DieticianWorklistTbl diet		=	null;
				MasterDietTypeTbl dietType		=	null;
				MasterDietModifierTbl dietMod	=	null;
				FoodBeveragesTbl food			=	null;
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						diet		=	new DieticianWorklistTbl();
						patDet		=	new PatientDetailsTbl();
						ed			=	new EpisodeDetailsTbl();
						dietMod		=	new MasterDietModifierTbl();
						dietType	=	new MasterDietTypeTbl();
						food		=	new FoodBeveragesTbl();
						if(obj[0]!=null && !obj[0].equals("")){
							food.setFoodBeveragesId(Integer.parseInt(obj[0].toString()));
						}
						if(obj[1]!=null && !obj[1].equals("")){
							patDet.setPatientId(obj[1].toString());
							if(obj[2]!=null && !obj[2].equals("")){
								patDet.setFirstName(obj[2].toString());
							}
							if(obj[3]!=null && !obj[3].equals("")){
								patDet.setLastName(obj[3].toString());
							}
							diet.setPatientDetailsTbl(patDet);
						}
						if(obj[4]!=null && !obj[4].equals("")){
							ed.setEpisodeId(obj[4].toString());
							if(obj[8]!=null && !obj[8].equals("")){
								ed.setGeneratedDate(sdf1.parse(sdf1.format((Date)obj[8])));
							}
							diet.setEpisodeDetailsTbl(ed);
						}
						if(obj[5]!=null && !obj[5].equals("")){
							dietType.setDietTypeDesc(obj[5].toString());
							diet.setMasterDietTypeTbl(dietType);
						}
						
						if(obj[6]!=null && !obj[6].equals("")){
							diet.setSelectedItems(obj[6].toString());
							
						}
						if(obj[7]!=null && !obj[7].equals("")){
							diet.setMealType(obj[7].toString());
						}
						if(obj[9]!=null && !obj[9].equals("")){
							diet.setNursingStation(obj[9].toString());
						}
						if(obj[10]!=null && !obj[10].equals("")){
							diet.setRoom(obj[10].toString());
						}
						if(obj[11]!=null && !obj[11].equals("")){
							diet.setBed(obj[11].toString());
						}
						if(obj[12]!=null && !obj[12].equals("")){
							diet.setReasonForChange(obj[12].toString());
						}
						if(obj[13]!=null && !obj[13].equals("")){
							dietMod.setDietModifierDesc(obj[13].toString());
							diet.setMasterDietModifierTbl(dietMod);
						}
						if(obj[14]!=null && !obj[14].equals("")){
							diet.setUpdatedTime((Date)obj[14]);
						}
						if(obj[15]!=null && !obj[15].equals("")){
							diet.setFeedFlag(obj[15].toString());
						}
						if(obj[16]!=null && !obj[16].equals("")){
							diet.setRemarks_rx(obj[16].toString());
						}
						if(obj[17]!=null && !obj[17].equals("")){
							diet.setRemarks(obj[17].toString());
						}
						if(obj[18]!=null && !obj[18].equals("") && !obj[18].equals(obj[11])){
							diet.setReqRateType(obj[18].toString());
						}
						if(obj[19]!=null && !obj[19].equals("")){
							diet.setUpdatedBy(obj[19].toString());
						}
						
						food.setDieticianWorklistTbl(diet);
						screeningListFinal.add(food);
					}
				}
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
		return new EntityWithPageCount(screeningListFinal, size);
	}
	
	public ArrayList<FoodBeveragesTbl> display(int foodBeveragesId)	{
		ArrayList<FoodBeveragesTbl> list 	=	new ArrayList<FoodBeveragesTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from FoodBeveragesTbl e where e.foodBeveragesId='"+foodBeveragesId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<FoodBeveragesTbl>) objqry.list();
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
	
	public ArrayList<MasterDietConfTbl> getDietItems(int dietTypeId)	{
		ArrayList<MasterDietConfTbl> list 	=	new ArrayList<MasterDietConfTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from MasterDietConfTbl e where e.masterDietTypeTbl.dietTypeId='"+dietTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietConfTbl>) objqry.list();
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
	
	public ArrayList checkFoodId(int id)	{
		ArrayList list 	=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"select e.foodBeveragesId from FoodBeveragesTbl e where e.dieticianWorklistTbl.dieticianWorklistId='"+id+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList) objqry.list();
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
	
	/*----Dietitian OPD Worklist-----------------*/
	public EntityWithPageCount searchOPD(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<DieticianWorklistOpdTbl> screeningList = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		int size					=	0;
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		try{		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DieticianWorklistOpdTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') )");
				firstClause 		= 	false;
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
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.dieticianWorklistOpdId) from DieticianWorklistOpdTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') )");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DieticianWorklistOpdTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,size);
	}
	
	public ArrayList<DieticianWorklistOpdTbl> displayOPD(int dieticianWorklistId)	{
		ArrayList<DieticianWorklistOpdTbl> list 	=	new ArrayList<DieticianWorklistOpdTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from DieticianWorklistOpdTbl e where e.dieticianWorklistOpdId='"+dieticianWorklistId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<DieticianWorklistOpdTbl>) objqry.list();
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
	
	
}