package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import java.util.LinkedHashMap;
import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PharmacyWorkListDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	/**
	 * @param user
	 * @return
	 */
	public ArrayList<PatientPrescribeDrugsTbl> search(String fromDate,String toDate){
		ArrayList<PatientPrescribeDrugsTbl> list	=	new ArrayList<PatientPrescribeDrugsTbl>();
		ArrayList<PatientPrescribeDrugsTbl> drugList=	new ArrayList<PatientPrescribeDrugsTbl>();
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String qry			=	"from PatientPrescribeDrugsTbl p where p.paymentFlag!=1";
			if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("")){
				qry				=	qry + "and p.generatedDate between '"+fromDate+"' and '"+toDate+"'";
			}
			qry					=	qry+ " order by p.generatedDate DESC";
			list				=	(ArrayList<PatientPrescribeDrugsTbl>)session.createQuery(qry).list();
			Hashtable ht			=	new Hashtable();
			Iterator it			=	list.iterator();
			while(it.hasNext()){
				PatientPrescribeDrugsTbl pat	=	(PatientPrescribeDrugsTbl)it.next();
				if(ht.containsKey(pat.getProcessId())){
					PatientPrescribeDrugsTbl r	=	(PatientPrescribeDrugsTbl)ht.get(pat.getProcessId()); 
					ht.remove(pat.getProcessId());

					String drugName	=	r.getDrugName()+","+pat.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					r.setDrugName(drugName);

					ht.put(r.getProcessId(),r);
				} else {
					pat.setDrugName(pat.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					ht.put(pat.getProcessId(),pat);
				}
			}
			Collection c 			= 	ht.values();
			Iterator weIt			= 	c.iterator();
			while(weIt.hasNext()){
				PatientPrescribeDrugsTbl rait		=	(PatientPrescribeDrugsTbl)weIt.next();
				drugList.add(rait);	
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
		return drugList;
	}
	
	/**
	 * @param PatientId, EpisodeId
	 * @return episodePayerPlan obj
	 * @author Uday Shankar
	 */
	//added method for episodePayerPlan obj
	public ArrayList getEpiosdePayerPlanDetails(String patientId, String episodeId){
		ArrayList list = new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String qry ="from EpisodePayerPlanTbl ep where ep.episodeDetailsTbl.episodeId='"+episodeId+"' and ep.patientDetailsTbl.patientId='"+patientId+"' and activePayer=1";
			list = (ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * @param episodeId
	 * @param remarks
	 * @return
	 */
	public boolean confirmdrugs(String episodeId,String processId,String remarks){
		boolean flag			=	false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer i			=	session.createQuery("update PatientPrescribeDrugsTbl e set e.paymentFlag=1,e.comments='"+remarks+"' where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.processId='"+processId+"'").executeUpdate();
			if(i!=null){
				flag			=	true;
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
		return flag;
	}
	
	public EntityWithPageCount searchPWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());		
		Date currDate						=	new Date();
		List screeningList 					= 	null;
		List screeningListFinal 			=	new ArrayList(); 	
		List<PatientPrescribeDrugsTbl> screeningListSize = 	null;
		Map<String, PatientPrescribeDrugsTbl>  patPresTblMap = new LinkedHashMap<String, PatientPrescribeDrugsTbl>();
		List screeningList1 					= 	null;
		List screeningListFinal1 			=	new ArrayList(); 	
		List<EpisodeServiceRenderedTbl> screeningListSize1 = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();			
			StringBuffer queryBuf			=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedDate,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.orderId,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.generatedTime, e.empDetailsTblOnBehalfOrderBy.employeeId from PatientPrescribeDrugsTbl e where  (e.quantity)>(e.changeQuantity)  and e.isDeleted='0' "); 
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedDate,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.orderId,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.generatedTime ,e.empDetailsTblOnBehalfOrderBy.employeeId ");
			
			boolean orderByGenTime = true;
			switch(sortColumn) {
			
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 6:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					orderByGenTime = false;
					break;	
				
			}
			if(orderByGenTime) {
				queryBuf.append(" order by e.generatedTime desc");
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			
			if(screeningList!=null && screeningList.size()>0){
				PatientDetailsTbl patDet		=	null;
				EpisodeDetailsTbl ed			=	null;
				EmpDetailsTbl empOrderBy		=	null;
				
				PatientPrescribeDrugsTbl	patPresTbl	=	null;				
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						patPresTbl	=	new PatientPrescribeDrugsTbl();
						patDet		=	new PatientDetailsTbl();
						ed			=	new EpisodeDetailsTbl();
						empOrderBy	=	new EmpDetailsTbl();
						if(obj[0]!=null && obj[0]!=""){
							patDet.setPatientId(obj[0].toString());
							if(obj[1]!=null && obj[1]!=""){
								patDet.setFirstName(obj[1].toString());
							}
							if(obj[2]!=null && obj[2]!=""){
								patDet.setLastName(obj[2].toString());
							}
							if(obj[9]!=null && obj[9]!=""){
								patDet.setPatientStatus(obj[9].toString());
							}
							if(obj[10]!=null && obj[10]!=""){
								patDet.setRemarks(obj[10].toString());
							}
							patPresTbl.setPatientDetailsTbl(patDet);
						}
						if(obj[3]!=null && obj[3]!=""){
							ed.setEpisodeId(obj[3].toString());
							patPresTbl.setEpisodeDetailsTbl(ed);
						}
						if(obj[4]!=null && obj[4]!=""){
							patPresTbl.setGeneratedBy(obj[4].toString());
						}
						if(obj[5]!=null && obj[5]!=""){
							patPresTbl.setGeneratedDate(sdf.parse(sdf.format((Date)obj[5])));
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							empOrderBy.setFirstName(obj[6].toString());
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							empOrderBy.setLastName(obj[7].toString());
						}patPresTbl.setEmpDetailsTblOnBehalfOrderBy(empOrderBy);
						
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							patPresTbl.setOrderId(obj[8].toString());
						}
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							patPresTbl.setGeneratedTime((Date)obj[11]);
						}if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							empOrderBy.setEmployeeId(Long.parseLong(obj[12].toString()));
							patPresTbl.setEmpDetailsTblOnBehalfOrderBy(empOrderBy);
						}
						String empOrderKey = patDet.getPatientId()+"-"+patPresTbl.getOrderId();
						patPresTblMap.put(empOrderKey, patPresTbl);
						screeningListFinal.add(patPresTbl);
					}
				}
			}
			
			StringBuffer queryBuf1			=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedDate,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.orderId,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.generatedTime, e.empDetailsTblOnBehalfOrderBy.employeeId,e.masterMaterialGroupSpTbl.materialGroupSpId from EpisodeServiceRenderedTbl e where (e.quantity)>(e.confirmedQty)  and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId='1002' and (e.deleteFlag)='1'  and e.episodeDetailsTbl.episodeType='opd' "); 
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf1.append(" group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.episodeId,e.generatedBy,e.generatedDate,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.orderId,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.generatedTime ,e.empDetailsTblOnBehalfOrderBy.employeeId,e.masterMaterialGroupSpTbl.materialGroupSpId ");
			
			
			switch(sortColumn) {
			
			case 1:
				String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf1.append(" order by e.generatedDate "+sortDirection+"");
				orderByGenTime = false;
				break;
			case 2:
				queryBuf1.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
				orderByGenTime = false;
				break;	
			case 3:
				queryBuf1.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
				orderByGenTime = false;
				break;
			case 4:
				queryBuf1.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
				orderByGenTime = false;
				break;	
			case 6:
				queryBuf1.append(" order by e.generatedBy "+sortDirection+"");
				orderByGenTime = false;
				break;	
		
	}
		if(orderByGenTime) {
			queryBuf.append(" order by e.generatedTime desc");
		}
		
		String query1			=	queryBuf1.toString();
		screeningListSize1=session.createQuery(query1).list();
		Query qry1 = session.createQuery(query1).setMaxResults(pageSize);
		qry1.setFirstResult(pageSize * (pageNo.intValue() - 1));
		screeningList1 = (List) qry1.list();
		if(screeningList1!=null && screeningList1.size()>0){
			PatientDetailsTbl patDet		=	null;
			EpisodeDetailsTbl ed			=	null;
			EmpDetailsTbl empOrderBy		=	null;
			MasterMaterialGroupSpTbl mgrpSp   = null;
			EpisodeServiceRenderedTbl	epsTbl	=	null;
			for (int i = 0; i < screeningList1.size(); i++) {
				Object[] obj	=	(Object[])screeningList1.get(i);
				if(obj!=null && obj.length >0){
					epsTbl	=	new EpisodeServiceRenderedTbl();
					patDet		=	new PatientDetailsTbl();
					ed			=	new EpisodeDetailsTbl();
					empOrderBy	=	new EmpDetailsTbl();
					mgrpSp      = new MasterMaterialGroupSpTbl();
					if(obj[0]!=null && obj[0]!=""){
						patDet.setPatientId(obj[0].toString());
						if(obj[1]!=null && obj[1]!=""){
							patDet.setFirstName(obj[1].toString());
						}
						if(obj[2]!=null && obj[2]!=""){
							patDet.setLastName(obj[2].toString());
						}
						if(obj[9]!=null && obj[9]!=""){
							patDet.setPatientStatus(obj[9].toString());
						}
						if(obj[10]!=null && obj[10]!=""){
							patDet.setRemarks(obj[10].toString());
						}
						epsTbl.setPatientDetailsTbl(patDet);
					}
					if(obj[3]!=null && obj[3]!=""){
						ed.setEpisodeId(obj[3].toString());
						epsTbl.setEpisodeDetailsTbl(ed);
					}
					if(obj[4]!=null && obj[4]!=""){
						epsTbl.setGeneratedBy(obj[4].toString());
					}
					if(obj[5]!=null && obj[5]!=""){
						epsTbl.setGeneratedDate(sdf.parse(sdf.format((Date)obj[5])));
					}
					if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
						empOrderBy.setFirstName(obj[6].toString());
					}
					if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
						empOrderBy.setLastName(obj[7].toString());
					}
					epsTbl.setEmpDetailsTblOnBehalfOrderBy(empOrderBy);
					
					if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
						epsTbl.setOrderId(obj[8].toString());
					}
					if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
						epsTbl.setGeneratedTime((Date)obj[11]);
					}if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
						empOrderBy.setEmployeeId(Long.parseLong(obj[12].toString()));
						epsTbl.setEmpDetailsTblOnBehalfOrderBy(empOrderBy);
					}
					if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
						mgrpSp.setMaterialGroupSpId(Long.parseLong(obj[13].toString()));
						epsTbl.setMasterMaterialGroupSpTbl(mgrpSp);
					}
					String orderKey = patDet.getPatientId()+"-"+epsTbl.getOrderId();
					if(patPresTblMap.containsKey(orderKey) && obj[13].toString() != "" ) {
						patPresTblMap.remove(orderKey);
					}
					screeningListFinal1.add(epsTbl);
				}
			}
		}
		screeningListFinal = new ArrayList(patPresTblMap.values());
		screeningListFinal.addAll(screeningListFinal1);
			session.getTransaction().commit();
		} catch(Exception e) { 
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	
	public EntityWithPageCount searchIPDPWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf2				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List screeningList 					= 	null;
		List screeningListFinal 			=	new ArrayList();
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		Date currDate						=	new Date();
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName ,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.orderId,e.generatedTime,SUM(e.quantity),SUM(e.confirmedQty),max(e.dosage),e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId from EpisodeServiceRenderedTbl e, BookBedTbl b where b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.episodeType in ('ipd','dac') and (e.quantity)<>(e.confirmedQty)+(e.pharmacyConfirmQuantity) and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId in('1014','1002') and (e.deleteFlag)='1' and e.episodeDetailsTbl.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')  or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.episodeDetailsTbl.episodeId, e.patientDetailsTbl.patientId, e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob, b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.orderId,e.generatedTime,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId");//,e.quantity,e.confirmedQty,e.pharmacyConfirmQuantity 
			String queryStr="";
			boolean orderByGenTime = true;
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					orderByGenTime = false;
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					orderByGenTime = false;
					break;	
					
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 4:
					queryBuf.append(" order by e.empDetailsTblOnBehalfOrderBy.firstName "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 6:
					queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 7:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 8:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 9:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					orderByGenTime = false;
					break;	
			}
			if(orderByGenTime) {
				queryBuf.append(" order by e.generatedTime desc");
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 					= 	(List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				IPDPharmacyWorkListVO workVo	=	null;
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					workVo						=	new IPDPharmacyWorkListVO();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							workVo.setPatientId(obj[0].toString());
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							workVo.setFirstName(obj[1].toString());
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							workVo.setLastName(obj[2].toString());
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							workVo.setEpisodeId(obj[4].toString());
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							workVo.setFloor(obj[5].toString());
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							workVo.setNursinStationName(obj[6].toString());
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							workVo.setRoomName(obj[7].toString());
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							workVo.setBedName(obj[8].toString());
						}
						
						String indentedBy	=	"";
						if(obj[9]!=null && obj[9]!="" && !obj[9].equals("")){
							indentedBy	=	obj[9].toString();
						}
						if(obj[10]!=null && obj[10]!="" && !obj[10].equals("")){
							indentedBy	=	indentedBy +" "+obj[10].toString();
						}
						workVo.setIndentedBy(indentedBy);
						
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							workVo.setGeneratedBy(obj[11].toString());
						}
						
						if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							workVo.setGeneratedDate(sdf.parse(sdf.format((Date)obj[12])));
						}
						if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
							workVo.setPatientCategory(obj[13].toString());
						}
						if(obj[14]!=null && obj[14]!="" && !obj[14].equals("")){
							workVo.setOrderId(obj[14].toString());
						}
						if(obj[15]!=null && obj[15]!="" && !obj[15].equals("")){
							workVo.setGeneratedTime((Date)obj[15]);
						}
						//Aswini Added
						if(obj[16]!=null && !obj[16].equals("")  && obj[17]!=null  && !obj[17].equals("")){
						if(Integer.valueOf(obj[17].toString())>0){
							if(Integer.valueOf(obj[17].toString())<Integer.valueOf(obj[16].toString())){
								workVo.setPharmacyIssueStatus("PARCIAL");								
							}else{
								workVo.setPharmacyIssueStatus("");
							}
						}else{
							workVo.setPharmacyIssueStatus("");
						}
						
						}
						
						if(obj[18]!=null && obj[18]!="" && !obj[18].equals("")){
							workVo.setDosage(obj[18].toString());
						}
						if(obj[19]!=null && obj[19]!="" && !obj[19].equals("")){
							workVo.setPatientCategoryId(obj[19].toString());
						}
						screeningListFinal.add(workVo);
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
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	

	public EntityWithPageCount searchEmgPWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf2				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdfTime			=	new SimpleDateFormat("HH:mm:ss");
		List screeningList 					= 	null;
		List screeningListFinal 			=	new ArrayList(); 		
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date currDate						=	new Date();
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName ,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.orderId,e.generatedTime,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId, SUM(e.quantity),SUM(e.confirmedQty) from EpisodeServiceRenderedTbl e, BookBedTbl b where b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.episodeType in ('emg') and (e.quantity)<>(e.confirmedQty)+(e.pharmacyConfirmQuantity) and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and (e.deleteFlag)='1' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')  or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.patientDetailsTbl.patientId, e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId, b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.orderId,e.generatedTime,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryId ");
			boolean orderByGenTime=true;
			switch(sortColumn) {
				case 0:
					String sortD	=	sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					orderByGenTime = false;
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 4:
					queryBuf.append(" order by e.empDetailsTblOnBehalfOrderBy.firstName "+sortDirection+"");
					orderByGenTime = false;
					break;
				case 5:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 6:
					queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 7:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 8:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					orderByGenTime = false;
					break;	
				case 9:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					orderByGenTime = false;
					break;	
			}
			if(orderByGenTime) {
				queryBuf.append(" order by e.generatedTime desc");
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 					= 	(List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				IPDPharmacyWorkListVO workVo	=	null;
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					workVo						=	new IPDPharmacyWorkListVO();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							workVo.setPatientId(obj[0].toString());
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							workVo.setFirstName(obj[1].toString());
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							workVo.setLastName(obj[2].toString());
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							workVo.setEpisodeId(obj[4].toString());
							
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							workVo.setFloor(obj[5].toString());
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							workVo.setNursinStationName(obj[6].toString());
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							workVo.setRoomName(obj[7].toString());
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							workVo.setBedName(obj[8].toString());
						}
						String indentedBy	=	"";
						
						if(obj[9]!=null && obj[9]!="" && !obj[9].equals("")){
							indentedBy	=	obj[9].toString();
						}
						if(obj[10]!=null && obj[10]!="" && !obj[10].equals("")){
							indentedBy	=	indentedBy +" "+obj[10].toString();
						}
						workVo.setIndentedBy(indentedBy);
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							workVo.setGeneratedBy(obj[11].toString());
						}
						
						if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							workVo.setGeneratedDate(sdf.parse(sdf.format((Date)obj[12])));
							//workVo.setGeneratedTime(sdfTime.parse(sdfTime.format((Date)obj[12])));
						}
						if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
							workVo.setPatientCategory(obj[13].toString());
						}
						if(obj[14]!=null && obj[14]!="" && !obj[14].equals("")){
							workVo.setOrderId(obj[14].toString());
						}
						if(obj[15]!=null && obj[15]!="" && !obj[15].equals("")){
							workVo.setGeneratedTime(sdfTime.parse(sdfTime.format((Date)obj[15])));
						}
						if(obj[16]!=null && obj[16]!="" && !obj[16].equals("")){
							workVo.setPatientCategoryId(obj[16].toString());
						}
						if(obj[17]!=null && !obj[17].equals("")  && obj[18]!=null  && !obj[18].equals("")){
							if(Integer.valueOf(obj[18].toString())>0){
								if(Integer.valueOf(obj[18].toString())<Integer.valueOf(obj[17].toString())){
									workVo.setPharmacyIssueStatus("PARCIAL");								
								}else{
									workVo.setPharmacyIssueStatus("");
								}
							}else{
								workVo.setPharmacyIssueStatus("");
							}
						}
						screeningListFinal.add(workVo);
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
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	
	public EntityWithPageCount searchIPConsumablesWL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf2				=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List screeningList 					= 	null;
		List screeningListFinal 			=	new ArrayList();
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		Date currDate						=	new Date();
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf		=	new StringBuffer("select e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.episodeDetailsTbl.episodeId,b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc, b.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName ,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.orderId,e.generatedTime,SUM(e.quantity),SUM(e.confirmedQty) from EpisodeServiceRenderedTbl e, BookBedTbl b where b.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId and b.episodeDetailsTbl.episodeId =  e.episodeDetailsTbl.episodeId and e.episodeDetailsTbl.episodeType in ('ipd','dac') and (e.quantity)<>(e.confirmedQty)+(e.pharmacyConfirmQuantity) and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId=1002 and (e.deleteFlag)='1' and e.episodeDetailsTbl.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) = '"+sdf.format(currDate)+"') ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblOnBehalfOrderBy.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')  or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') )");
			}
			queryBuf.append(" group by e.episodeDetailsTbl.episodeId, e.patientDetailsTbl.patientId, e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob, b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.bedName,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.generatedBy,e.generatedDate,e.orderId,e.generatedTime ");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;	
			}
			
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 					= 	(List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				Iterator it						=	screeningList.iterator();				
				IPDPharmacyWorkListVO workVo	=	null;
				String indentedBy	=	"";
				while(it.hasNext()){
					Object[] obj				=	(Object[])it.next();
					workVo						=	new IPDPharmacyWorkListVO();
					if(obj!=null && obj.length >0){
						if(obj[0]!=null && obj[0]!="" && !obj[0].equals("")){
							workVo.setPatientId(obj[0].toString());
						}
						if(obj[1]!=null && obj[1]!="" && !obj[1].equals("")){
							workVo.setFirstName(obj[1].toString());
						}
						if(obj[2]!=null && obj[2]!="" && !obj[2].equals("")){
							workVo.setLastName(obj[2].toString());
						}
						if(obj[3]!=null && obj[3]!="" && !obj[3].equals("")){
							workVo.setDob(util.convertDatetoAge(sdf1.format(sdf2.parse(obj[3].toString()))));
						}
						if(obj[4]!=null && obj[4]!="" && !obj[4].equals("")){
							workVo.setEpisodeId(obj[4].toString());
						}
						if(obj[5]!=null && obj[5]!="" && !obj[5].equals("")){
							workVo.setFloor(obj[5].toString());
						}
						if(obj[6]!=null && obj[6]!="" && !obj[6].equals("")){
							workVo.setNursinStationName(obj[6].toString());
						}
						if(obj[7]!=null && obj[7]!="" && !obj[7].equals("")){
							workVo.setRoomName(obj[7].toString());
						}
						if(obj[8]!=null && obj[8]!="" && !obj[8].equals("")){
							workVo.setBedName(obj[8].toString());
						}
						
						indentedBy	=	"";
						if(obj[9]!=null && obj[9]!="" && !obj[9].equals("")){
							indentedBy	=	obj[9].toString();
						}
						if(obj[10]!=null && obj[10]!="" && !obj[10].equals("")){
							indentedBy	=	indentedBy +" "+obj[10].toString();
						}
						workVo.setIndentedBy(indentedBy);
						if(obj[11]!=null && obj[11]!="" && !obj[11].equals("")){
							workVo.setGeneratedBy(obj[11].toString());
						}
						if(obj[12]!=null && obj[12]!="" && !obj[12].equals("")){
							workVo.setGeneratedDate(sdf.parse(sdf.format((Date)obj[12])));
						}
						if(obj[13]!=null && obj[13]!="" && !obj[13].equals("")){
							workVo.setPatientCategory(obj[13].toString());
						}
						if(obj[14]!=null && obj[14]!="" && !obj[14].equals("")){
							workVo.setOrderId(obj[14].toString());
						}
						if(obj[15]!=null && obj[15]!="" && !obj[15].equals("")){
							workVo.setGeneratedTime((Date)obj[15]);
						}
						//Aswini Added
						if(obj[16]!=null && !obj[16].equals("")  && obj[17]!=null  && !obj[17].equals("")){
						if(Integer.valueOf(obj[17].toString())>0){
							if(Integer.valueOf(obj[17].toString())<Integer.valueOf(obj[16].toString())){
								workVo.setPharmacyIssueStatus("PARCIAL");								
							}else{
								workVo.setPharmacyIssueStatus("");
							}
						}else{
							workVo.setPharmacyIssueStatus("");
						}
						
						}
						screeningListFinal.add(workVo);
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
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	
	
	public synchronized String insertIntoDb1(UserProfilesTbl user) {
		boolean saveFlag						=	false;
		String id 								= 	"";
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
			genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		try {
			int year = Calendar.getInstance().get(Calendar.YEAR);
			id 			=	util.getCurrentRunningNumberForEpisodeCreation(2621,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			if (id != null && !id.equals("") ) {
				AuthorizeHeaderTbl auth	=	 new AuthorizeHeaderTbl();
				auth.setAuthorizeHeaderId(id);
				boolean flag			=	save(auth);
				if(flag){
					saveFlag			=	true;
					util.updateCurrentRunningNumberForEpisode(2621,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id.substring(2));
				}
			}
			if(saveFlag){
				id			 =	id;
			}else{
				id="";
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return id;
	}
	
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

}