package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.DietPlanTbl;
import com.cgsl.neura.bean.DietServicePlanMaterialTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietServiceTimeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class DietPlanDao {
	org.apache.log4j.Logger log				=	Logger.getLogger(DietPlanDao.class);
	Utility util = Utility.getInstance();
	public DietPlanTbl getPatientDetails(DietPlanTbl dietVo, boolean flag) {
		
		try{
			String patId = dietVo.getPatientDetailsTbl().getPatientId();
			boolean patientExist = util.patientStatus(patId);
			boolean status = false;
			if(patientExist){
				dietVo.setPatientExist(true);
				status = util.getEpisodeStatus(patId);
				if(status){	
					EpisodeDetailsTbl episode	= new	EpisodeDetailsTbl();	
					PatientDetailsTbl patient=new PatientDetailsTbl();
					MasterGenderTbl gen = new MasterGenderTbl();
					List	list = getEpisodePatientDetaisl(patId);
					if(list!=null && list.size()>0){
						for (int i = 0; i < list.size(); i++) {
							Object[] obj=( Object[])list.get(i);
							patient.setPatientId(patId);
							patient.setFirstName(obj[0].toString());
							patient.setMiddleName(obj[1].toString());
							patient.setLastName(obj[2].toString());
							patient.setHeight(Integer.parseInt(obj[3].toString()));
							patient.setWeight(Integer.parseInt(obj[4].toString()));
							patient.setDob((Date)obj[5]);
							gen.setGenderDesc(obj[6].toString());
							patient.setMasterGenderTbl(gen);
							episode.setEpisodeId(obj[7].toString());
							episode.setGeneratedDate((Date)obj[8]);
						}
					}
					dietVo.setPatientDetailsTbl(patient);
					dietVo.setEpisodeDetailsTbl(episode);
					dietVo.setEpisodeOpenStatus(true);	
					String eId=episode.getEpisodeId();
					if(flag){
						Date todayDate=new Date();
						SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
						list = getBedDetails(patId,eId,sdf.format(todayDate))	;
						MasterDepartmentTbl dept=new MasterDepartmentTbl();
						MasterBedTbl bed = new MasterBedTbl();
						MasterWardTbl ward = new MasterWardTbl();
						if(list!=null && list.size()>0){
							for (int i = 0; i < list.size(); i++) {
								Object[] obj=( Object[])list.get(i);
								dept.setDepartmentDesc(obj[0].toString());
								dept.setDeptId(Integer.parseInt(obj[1].toString()));
								bed.setBedName(obj[2].toString());
								bed.setBedId(Integer.parseInt(obj[3].toString()));
								ward.setWardId(Integer.parseInt(obj[4].toString()));
								ward.setWardName(obj[5].toString());	
							}
							dietVo.setMasterDepartmentTbl(dept);
							dietVo.setMasterBedTbl(bed);
							dietVo.setMasterWardTbl(ward);
							dietVo.setBedStatus(true);
						}
						ArrayList al= util.getDiagnosisFromPatientID(patId);
						PatientDiagnosisTbl diagnosis = new PatientDiagnosisTbl();
						MasterIcdCodesTbl icd= new MasterIcdCodesTbl();
						for (int i = 0; i < al.size(); i++) {
							Object[] ob=(Object[])al.get(i);
							icd.setIcdCodeId(Integer.parseInt(ob[1].toString()));
							icd.setIcdCodeLongDesc(ob[2].toString());
							diagnosis.setId(Long.parseLong(ob[0].toString()));
							diagnosis.setMasterIcdCodesTbl(icd);
						}
						dietVo.setPatientDiagnosisTbl(diagnosis);
						String allergies	=	"";
						try{
							allergies	=	getAlleriesBasedOnPidEid(patId);
						}catch(Exception e){
							e.printStackTrace();
						}
						
						dietVo.setAllergies(allergies);
					}else{
						dietVo.setBedStatus(true);	
					}
				}else{
					dietVo.setEpisodeOpenStatus(false);
				}
			}else{
				dietVo.setPatientExist(false);
			}
		}catch(Exception e){e.printStackTrace();
				log.error(e);
		}
		return dietVo;
	}
	
	public String getAlleriesBasedOnPidEid(String pID) {	
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();		
		String alldesc						=	"";
		try {						
			session.beginTransaction();
			String qry       				= 	"from AllergyDetailsTbl e where  e.patientDetailsTbl.patientId='"+pID+"'";
			Query objqry 					= 	session.createQuery(qry);
			ArrayList list 					=	(ArrayList) objqry.list();
			Iterator it						=	list.iterator();
			int i=1;
			while (it.hasNext()) {
				AllergyDetailsTbl al = (AllergyDetailsTbl) it.next();
				if(al!=null && al.getMasterAllergyCategoryTbl()!=null && al.getMasterAllergyCategoryTbl().getAllergyCategoryDesc().equalsIgnoreCase("Food")){
					if(al.getMasterAllergenTbl()!=null && al.getMasterAllergyReactionsTbl()!=null){
						if(i==1){
							alldesc		=	al.getMasterAllergenTbl().getAllergenDesc()+" : "+al.getMasterAllergyReactionsTbl().getReactionDesc();
						}else{
							alldesc		=	alldesc+","+al.getMasterAllergenTbl().getAllergenDesc()+" : "+al.getMasterAllergyReactionsTbl().getReactionDesc();
						}
						i++;
					}
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return alldesc;
	}
	
	public List getBedDetails(String patientId, String episodeId, String todayDate) {
		
		List list = null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			list=session.createQuery("select b.masterDepartmentTbl.departmentDesc,b.masterDepartmentTbl.deptId,b.masterBedTbl.bedName,b.masterBedTbl.bedId,b.masterWardTbl.wardId,b.masterWardTbl.wardName from BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' and b.dateFrom<='"+todayDate+"' and b.dateTo>='"+todayDate+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list; 
	}
	
	public List getEpisodePatientDetaisl(String patientId) {
		
		List list =null;
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		try{						
			session.beginTransaction();
			list=session.createQuery("select e.patientDetailsTbl.firstName,e.patientDetailsTbl.middleName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.height,e.patientDetailsTbl.weight,e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeId,e.generatedDate from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list; 
	}
	
	public boolean checkExistRecord(DietPlanTbl dietVo){
		
		boolean flag=false;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		List list	=	null;
		Date fromDate	 =	 dietVo.getFromDate();
		Date toDate		 =	 dietVo.getToDate();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");		
		try{						
			session.beginTransaction();
			if(dietVo.getDietPlanId() != null && !dietVo.getDietPlanId().equals("")) {
				list=session.createQuery("from DietPlanTbl d where d.dietPlanId!='"+dietVo.getDietPlanId()+"' and d.episodeDetailsTbl.episodeId='"+ dietVo.getEpisodeDetailsTbl().getEpisodeId()+"' and d.patientDetailsTbl.patientId='"+dietVo.getPatientDetailsTbl().getPatientId()+"'  and d.fromDate <='"+sdf.format(toDate)+"'  and d.toDate >='"+sdf.format(fromDate)+"'").list();
			}else {
				list=session.createQuery("from DietPlanTbl d where  d.episodeDetailsTbl.episodeId='"+ dietVo.getEpisodeDetailsTbl().getEpisodeId()+"' and d.patientDetailsTbl.patientId='"+dietVo.getPatientDetailsTbl().getPatientId()+"'  and d.fromDate <='"+sdf.format(toDate)+"'  and d.toDate >='"+sdf.format(fromDate)+"'").list();
			}			
			if(list!=null && list.size()>0 ) {
				flag					=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	/**
	 * @param dietVo
	 */
	
	
	/**
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	public ArrayList<DietPlanTbl> search(Date fromDate,Date toDate){
		
		ArrayList<DietPlanTbl> list=new ArrayList<DietPlanTbl>();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		try{						
			session.beginTransaction();
			String qry="from DietPlanTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.fromDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.dietPlanId desc"; 
			list=(ArrayList<DietPlanTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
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
	 * getting episode payer details
	 * @param bean
	 * @return
	 */
	public ArrayList getDietServicePlanMatrl(DietPlanTbl bean) {
		
		ArrayList dierservice		=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try {					
			session.beginTransaction();
			dierservice			=	(ArrayList)session.createQuery("FROM DietServicePlanMaterialTbl d WHERE d.dietPlanTbl.dietPlanId='"+bean.getDietPlanId()+"'").list();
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
		return dierservice;
	}
	/**
	 * @param ht
	 */
	public void saveDietPlanMaterials(String dietPlanId, Hashtable ht,String serviceTime, DietPlanTbl dietVo, boolean isSave) {
		
		try{
			DietServicePlanMaterialTbl materialVo = new DietServicePlanMaterialTbl();
			DietPlanTbl dietP= new DietPlanTbl();
			dietP.setDietPlanId(dietPlanId);
			materialVo.setDietPlanTbl(dietP);
			MasterDietServiceTimeTbl serTime = new MasterDietServiceTimeTbl();			
			MasterMaterialServiceHeaderTbl header	=	new MasterMaterialServiceHeaderTbl();
			String food =ht.get("Food").toString();
			Integer materialid	=	getMaterialIDSerDietItemID(Integer.parseInt(food),Integer.parseInt(serviceTime));
			if(materialid!=null){
				header.setMaterialServiceId(materialid);
				materialVo.setMasterMaterialServiceHeaderTbl(header);
			}
			serTime.setServiceTimeId(new Integer(serviceTime.toString()).intValue());
			materialVo.setMasterDietServiceTimeTbl(serTime);
			food =ht.get("Qty").toString();
			materialVo.setQuantity(new Integer(food).intValue());
			food =ht.get("Calories").toString();
			materialVo.setCalories(new Integer(food).intValue());
			int  dietitemid = Integer.parseInt(ht.get("Food").toString());
			materialVo.setIsServiceGiven((byte) 0);
			getAmountDetails(materialVo,dietVo,dietitemid);
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
	}

	/**
	 * @param materialVo
	 * @param dietVo
	 * @param food
	 * @return
	 */
	private DietServicePlanMaterialTbl getAmountDetails(DietServicePlanMaterialTbl materialVo, DietPlanTbl dietVo, int food) {
				
		Session	session         =  HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer payerID	=	0;
			if(dietVo.getPatientDetailsTbl()!=null){
				payerID	=	util.getPayerPlanID(dietVo.getPatientDetailsTbl().getPatientId());
			}			
			String	qry="select c.price,c.minAmount,c.masterPayerPlanTbl.payerPlanId from ConditionRecordsServiceTbl c where c.masterMaterialServiceHeaderTbl.materialServiceId=(select d.masterMaterialServiceHeaderTbl.materialServiceId from MasterDietItemTbl d where d.dietItemId ="+food+" ) and c.masterPayerPlanTbl.payerPlanId in ("+payerID+") ";
			List listmat = session.createQuery(qry).list();
			MasterPayerPlanTbl payer = new MasterPayerPlanTbl();
			if(listmat!=null && listmat.size()>0){
				for (int i = 0; i < listmat.size(); i++) {
					Object[] obj = (Object[])listmat.get(i);
					if(obj[0]!=null){
						materialVo.setServiceAmount(Double.parseDouble(obj[0].toString()));
					}
					if(obj[1]!=null){
						materialVo.setMinAmount(Double.parseDouble(obj[1].toString()));
					}
					if(obj[2]!=null){
						payer.setPayerPlanId(Integer.parseInt(obj[2].toString()));
						materialVo.setMasterPayerPlanTbl(payer);
					}
				}
			}
			session.getTransaction().commit();
			util.save(materialVo);
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return materialVo;
	}
	
	public boolean deleteDietPlanMaterial(DietPlanTbl dietVo){
		
		boolean flag = true;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String usql							=	"delete from DietServicePlanMaterialTbl d where d.dietPlanTbl.dietPlanId='"+dietVo.getDietPlanId()+"'";
			session.createQuery(usql).executeUpdate(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
	public Integer getMaterialIDSerDietItemID(Integer id,Integer seId){
		
		int matid								=	0;		
		Session	 session 							= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String usql							=	"select m.masterMaterialServiceHeaderTbl.materialServiceId from MasterDietItemTbl m  where  m.dietItemId="+id+ " and m.masterDietServiceTimeTbl.serviceTimeId="+seId;
			matid								=	(Integer)session.createQuery(usql).uniqueResult(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return matid;
	}
	
	public EntityWithPageCount searchDiet(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		List<DietPlanTbl> screeningList		= 	null;
		List<DietPlanTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DietPlanTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where ((e.fromDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') or (e.toDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')  or (e.episodeDetailsTbl.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'))");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.dietPlanId) like '%"+searchString+"%') or(UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterWardTbl.wardName) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.patientDiagnosisTbl.masterIcdCodesTbl.icdCodeShortDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.dietPlanId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterWardTbl.wardName "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.fromDate "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.toDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DietPlanTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
}
