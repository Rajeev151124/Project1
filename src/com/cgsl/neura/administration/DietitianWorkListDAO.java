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
import com.cgsl.neura.bean.MasterDietConfTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class DietitianWorkListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(DietitianWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	/**
	 * @param user
	 * @return
	 */
	
	public EntityWithPageCount searchDWL(int nursingId,int floorId,String patId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf1			=	new SimpleDateFormat(util.getDateFormat());
		List screeningList 				= 	null;
		List<DieticianWorklistTbl> screeningListSize = 	null;
		List<DieticianWorklistTbl> screeningListFinal 		=	new ArrayList();
		long serverTime 				=	System.currentTimeMillis(); // Get current server time.
		java.util.Date currdate 		=	new java.util.Date(serverTime);
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.dieticianWorklistId,e.selectedItems,e.remarks_rx,e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
											" e.episodeDetailsTbl.episodeId,e.masterDietTypeTbl.dietTypeDesc,e.mealType,e.episodeDetailsTbl.generatedDate," +
											" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
											" bb.masterBedTbl.bedName,e.reasonForChange,bb.masterRateTypeTbl.rateTypeDesc " +
											" from DieticianWorklistTbl e,BookBedTbl bb " +
											" where "+util.getDateFunction()+"(e.generatedDate)= '"+sdf1.format(currdate)+"' and e.isDelivered!='1' and e.episodeDetailsTbl.status='open'"+
											" and bb.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId ");
		
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf.append(" and bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf.append(" and  bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.clinicalId) like '%"+searchString+"%') or (UPPER(e.mealType) like '%"+searchString+"%') or (UPPER(e.masterDietTypeTbl.dietTypeDesc) like '%"+searchString+"%') " +
						" or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(bb.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.reasonForChange) like '%"+searchString+"%') )");
			}
			//queryBuf.append(" order by e.generatedDate asc");
			//sohaib
			switch(sortColumn) {
			case 0:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.generatedDate "+sortDirection+"");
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
				queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by e.masterDietTypeTbl.dietTypeDesc "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.mealType "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.selectedItems "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
				break;	
			case 9:
				queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by bb.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
				break;	
			case 11:
				queryBuf.append(" order by bb.masterBedTbl.bedName "+sortDirection+"");
				break;
			case 12:
				queryBuf.append(" order by e.remarks_rx "+sortDirection+"");
				break;
			case 13:
				queryBuf.append(" order by e.reasonForChange "+sortDirection+"");
				break;
			case 14:
				queryBuf.append(" order by e.remarks_rx "+sortDirection+"");
				break;		
		}
//			switch(sortColumn) {
//				case 0:
//					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
//					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
//				break;
//				case 1:
//					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
//					break;
//				case 2:
//					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
//					break;	
//				case 3:
//					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
//					break;
//				case 4:
//					queryBuf.append(" order by e.clinicalId "+sortDirection+"");
//					break;
//				case 5:
//					queryBuf.append(" order by e.masterDietTypeTbl.dietTypeDesc "+sortDirection+"");
//					break;
//				case 6:
//					queryBuf.append(" order by e.mealType "+sortDirection+"");
//					break;
//				case 7:
//					queryBuf.append(" order by e.selectedItems "+sortDirection+"");
//					break;
//				case 8:
//					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
//					break;	
//				case 9:
//					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
//					break;
//				case 10:
//					queryBuf.append(" order by bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
//					break;	
//				case 11:
//					queryBuf.append(" order by bb.masterBedTbl.bedName "+sortDirection+"");
//					break;	
//			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.dieticianWorklistId ) from DieticianWorklistTbl e,BookBedTbl bb " +
					" where "+util.getDateFunction()+"(e.generatedDate)= '"+sdf1.format(currdate)+"' and e.isDelivered!='1'" +
					" and bb.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId ");
			
			if(patId!=null && !patId.equals("")){
				queryBuf1.append(" and e.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=0){
				queryBuf1.append(" and bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=0){
				queryBuf1.append(" and  bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.clinicalId) like '%"+searchString+"%') or (UPPER(e.mealType) like '%"+searchString+"%') or (UPPER(e.masterDietTypeTbl.dietTypeDesc) like '%"+searchString+"%') " +
						" or (UPPER(bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') )");
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			screeningListSize=session.createQuery(query).list();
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
		    }try {
			if(screeningList!=null && screeningList.size()>0){
				PatientDetailsTbl patDet		=	null;
				EpisodeDetailsTbl ed			=	null;
				DieticianWorklistTbl diet		=	null;
				MasterDietTypeTbl dietType		=	null;
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						diet		=	new DieticianWorklistTbl();
						patDet		=	new PatientDetailsTbl();
						ed			=	new EpisodeDetailsTbl();
						dietType	=	new MasterDietTypeTbl();
						if(obj[0]!=null && !obj[0].equals("")){
							diet.setDieticianWorklistId(Integer.parseInt(obj[0].toString()));
						}
						if(obj[1]!=null && !obj[1].equals("")){
							diet.setSelectedItems(obj[1].toString());
						}
						if(obj[2]!=null && !obj[2].equals("")){
							diet.setRemarks_rx(obj[2].toString());
						}
						
						if(obj[3]!=null && !obj[3].equals("")){
							patDet.setPatientId(obj[3].toString());
							if(obj[4]!=null && !obj[4].equals("")){
								patDet.setFirstName(obj[4].toString());
							}
							if(obj[5]!=null && !obj[5].equals("")){
								patDet.setLastName(obj[5].toString());
							}
							diet.setPatientDetailsTbl(patDet);
						}
						if(obj[6]!=null && !obj[6].equals("")){
							ed.setEpisodeId(obj[6].toString());
							if(obj[9]!=null && !obj[9].equals("")){
								ed.setGeneratedDate(sdf1.parse(sdf1.format((Date)obj[9])));
							}
							diet.setEpisodeDetailsTbl(ed);
						}
						if(obj[7]!=null && !obj[7].equals("")){
							dietType.setDietTypeDesc(obj[7].toString());
							diet.setMasterDietTypeTbl(dietType);
						}
						if(obj[8]!=null && !obj[8].equals("")){
							diet.setMealType(obj[8].toString());
						}
						if(obj[10]!=null && !obj[10].equals("")){
							diet.setNursingStation(obj[10].toString());
						}
						if(obj[11]!=null && !obj[11].equals("")){
							diet.setRoom(obj[11].toString());
						}
						if(obj[12]!=null && !obj[12].equals("")){
							diet.setBed(obj[12].toString());
						}
						if(obj[13]!=null && !obj[13].equals("")){
							diet.setReasonForChange(obj[13].toString());
						}
						if(obj[14]!=null && !obj[14].equals("") && !obj[14].equals(obj[11])){
							diet.setReqRateType(obj[14].toString());
						}
						screeningListFinal.add(diet);
					}
				}
			}
			
		} catch(Exception e) { 			
			log.error(e);
		}
		return new EntityWithPageCount(screeningListFinal,screeningListSize.size());
	}
	
	public ArrayList<DieticianWorklistTbl> display(int dieticianWorklistId)	{
		ArrayList<DieticianWorklistTbl> list 	=	new ArrayList<DieticianWorklistTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from DieticianWorklistTbl e where e.dieticianWorklistId='"+dieticianWorklistId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<DieticianWorklistTbl>) objqry.list();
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
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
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
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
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
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		int size	=	0;
		try {
			session.beginTransaction();
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date currdate 	=	new java.util.Date(serverTime);			
			StringBuffer queryBuf  		= 	new StringBuffer("select e.dieticianWorklistOpdId,e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.episodeDetailsTbl.episodeId," +
					"concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName))," +
					"e.masterDepartmentTbl.departmentDesc,e.diagnosis,e.comments from DieticianWorklistOpdTbl e where "+util.getDateFunction()+"(e.generatedDate)= '"+sdf1.format(currdate)+"' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') )");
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
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.dieticianWorklistOpdId) from DieticianWorklistOpdTbl e where "+util.getDateFunction()+"(e.generatedDate)= '"+sdf1.format(currdate)+"' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') )");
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
	
	public ArrayList<DieticianWorklistOpdTbl> displayOPD(int dieticianWorklistId)	{
		ArrayList<DieticianWorklistOpdTbl> list 	=	new ArrayList<DieticianWorklistOpdTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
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
	
	
	//latest
	public ArrayList searchDWLLatest(Integer nursingId,Integer floorId,String patId){
		ArrayList list						=	new ArrayList();
		ArrayList screeningListFinal 		=	new ArrayList();
		SimpleDateFormat sdf1			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		long serverTime 				=	System.currentTimeMillis(); // Get current server time.
		java.util.Date currdate 		=	new java.util.Date(serverTime);
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.dieticianWorklistId,e.selectedItems,e.remarks_rx,e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
											" e.episodeDetailsTbl.episodeId,e.masterDietTypeTbl.dietTypeDesc,e.mealType,e.episodeDetailsTbl.generatedDate," +
											" bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
											" bb.masterBedTbl.bedName,e.reasonForChange,bb.masterRateTypeTbl.rateTypeDesc " +
											" from DieticianWorklistTbl e,BookBedTbl bb " +
											" where "+util.getDateFunction()+"(e.generatedDate)= '"+sdf1.format(currdate)+"' and e.isDelivered!='1'and e.episodeDetailsTbl.status='open'"+
											" and bb.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and bb.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId ");
			
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patId+"' ");
			}
			if(nursingId !=null && !nursingId.equals("")){
				queryBuf.append(" and bb.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+nursingId+" ");
			}
			if(floorId!=null && !floorId.equals("")){
				queryBuf.append(" and  bb.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+" ");
			}
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
			try{

				if(list!=null && list.size()>0){
					PatientDetailsTbl patDet		=	null;
					EpisodeDetailsTbl ed			=	null;
					DieticianWorklistTbl diet		=	null;
					MasterDietTypeTbl dietType		=	null;
					for (int i = 0; i < list.size(); i++) {
						Object[] obj	=	(Object[])list.get(i);
						if(obj!=null && obj.length >0){
							diet		=	new DieticianWorklistTbl();
							patDet		=	new PatientDetailsTbl();
							ed			=	new EpisodeDetailsTbl();
							dietType	=	new MasterDietTypeTbl();
							if(obj[0]!=null && !obj[0].equals("")){
								diet.setDieticianWorklistId(Integer.parseInt(obj[0].toString()));
							}
							if(obj[1]!=null && !obj[1].equals("")){
								diet.setSelectedItems(obj[1].toString());
							}
							if(obj[2]!=null && !obj[2].equals("")){
								diet.setRemarks_rx(obj[2].toString());
							}
							
							if(obj[3]!=null && !obj[3].equals("")){
								patDet.setPatientId(obj[3].toString());
								if(obj[4]!=null && !obj[4].equals("")){
									patDet.setFirstName(obj[4].toString());
								}
								if(obj[5]!=null && !obj[5].equals("")){
									patDet.setLastName(obj[5].toString());
								}
								diet.setPatientDetailsTbl(patDet);
							}
							if(obj[6]!=null && !obj[6].equals("")){
								ed.setEpisodeId(obj[6].toString());
								if(obj[9]!=null && !obj[9].equals("")){
									ed.setGeneratedDate(sdf1.parse(sdf1.format((Date)obj[9])));
								}
								diet.setEpisodeDetailsTbl(ed);
							}
							if(obj[7]!=null && !obj[7].equals("")){
								dietType.setDietTypeDesc(obj[7].toString());
								diet.setMasterDietTypeTbl(dietType);
							}
							if(obj[8]!=null && !obj[8].equals("")){
								diet.setMealType(obj[8].toString());
							}
							if(obj[10]!=null && !obj[10].equals("")){
								diet.setNursingStation(obj[10].toString());
							}
							if(obj[11]!=null && !obj[11].equals("")){
								diet.setRoom(obj[11].toString());
							}
							if(obj[12]!=null && !obj[12].equals("")){
								diet.setBed(obj[12].toString());
							}
							if(obj[13]!=null && !obj[13].equals("")){
								diet.setReasonForChange(obj[13].toString());
							}
							if(obj[14]!=null && !obj[14].equals("") && !obj[14].equals(obj[11])){
								diet.setReqRateType(obj[14].toString());
							}
							screeningListFinal.add(diet);
						}
					}
				}
				
			
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return screeningListFinal;
	}
	public ArrayList<Object[]> searchDailyDietSheet(Integer nursingId, Integer floorId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> list = null;
		try {
				session.beginTransaction();
				list	=	 (ArrayList) session.createSQLQuery("select * from table(fun_pat_diet_rpt("+floorId+","+nursingId+"))").list();
				session.getTransaction().commit();
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	}
