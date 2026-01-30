package com.cgsl.neura.administration;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class MedicalDischargeDAO{
	org.apache.log4j.Logger log=Logger.getLogger(MedicalDischargeDAO.class);
	Utility util = Utility.getInstance();
	
	public EntityWithPageCount searchInitiatePatients(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 	= 	null;
		ArrayList finalList	=	null;
		int size	=	0;
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			String hql	= "select b.patientDetailsTbl.patientId," +
					"b.patientDetailsTbl.firstName," +
					"b.patientDetailsTbl.lastName," +
					"b.patientDetailsTbl.dob," +
					"b.episodeDetailsTbl.episodeId,"+
					"b.masterBedTbl.bedName," +
					"b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,"+
					"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc," +
					"b.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"b.episodeDetailsTbl.generatedDate," +
					"b.episodeDetailsTbl.empDetailsTbl.firstName," +
					"b.episodeDetailsTbl.empDetailsTbl.lastName," +
					"b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"(select m.dischargeId from MedicalDischargeDetailsTbl m where m.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and m.cancelFlag=0)," +
					"(select md.generatedTime from MedicalDischargeDetailsTbl md where md.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and md.cancelFlag=0)" +
					" from BookBedTbl b where b.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and   b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from FinancialDischargeTbl where b.episodeDetailsTbl.episodeId = episodeDetailsTbl.episodeId)"; 

			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";	
					queryBuf.append(" order by b.episodeDetailsTbl.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				
			}
			String hql1	= "select count(bookingId) from BookBedTbl b "+
					"where b.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and   b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from FinancialDischargeTbl where episodeDetailsTbl.episodeId is not null) "; 
				
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDWorkListVO();
				if(obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj[3]!=null && !obj[3].equals("") && !!obj[3].toString().equals("")){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(obj[3].toString())));
					String[] splited = str.split("\\s+");//Split the string by Spaces
					if(splited.length>=2){
						workVo.setDob(splited[0]+" "+splited[1]);
					}else {
						workVo.setDob("0 Yrs");
					}
				}
				if(obj[4]!=null){
					workVo.setEpisodeId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setBedName(obj[5].toString());
				}
				if(obj[6]!=null){
					workVo.setNursinStationName(obj[6].toString());
				}
				if(obj[7]!=null){
					workVo.setRoomName(obj[7].toString());
				}
				if(obj[8]!=null){
					workVo.setGender(obj[8].toString());
				}
				if(obj[9]!=null){
					workVo.setGeneratedDate(sdf1.format(sdf.parse(obj[9].toString())));
				}
				if(obj[10]!=null){
					workVo.setDoctorFirstName(obj[10].toString());
				}
				if(obj[11]!=null){
					workVo.setDoctorLastName(obj[11].toString());
				}
				if(obj[12]!=null){
					workVo.setDepartmentDesc(obj[12].toString());
				}
				if(obj[13]!=null){
					workVo.setMedicalDischargeId(obj[13].toString());
				}
				if(obj[14]!=null){
					Date date = (Date)obj[14];
					workVo.setDischargeDate(date);
				}
				finalList.add(workVo);
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(finalList, size);
	}
	
	public ArrayList selectFromDb1(String pid , String epid) {
		   ArrayList list1=new ArrayList();
		   
		   MedicalDischargeDetailsTbl medicaVo = new MedicalDischargeDetailsTbl();
		   Session session  					=	HibernateUtil.getSessionFactory().openSession();
		   try {			   
				session.beginTransaction();	
				
				Object[] obj	=	(Object[])session.createQuery("select e.patientDetailsTbl.patientId," +
						"e.generatedDate," +
						"e.episodeId," +
						"e.empDetailsTbl.employeeId," +
						"e.empDetailsTbl.firstName from EpisodeDetailsTbl e  " +
						" where  e.patientDetailsTbl.patientId='"+pid+"' and e.episodeId='"+epid+"'").uniqueResult();
				
				PatientDetailsTbl patient	= 	new PatientDetailsTbl();
			    EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
			    EmpDetailsTbl consul	=	new EmpDetailsTbl();
					for (int i = 0; i < obj.length; i++) {
						patient.setPatientId(obj[0].toString());
						medicaVo.setAdmissionDate((Date)obj[1]);
						episode.setEpisodeId(obj[2].toString());
						consul.setEmployeeId(Long.parseLong(obj[3].toString()));
						consul.setFirstName(obj[4].toString());
						medicaVo.setEmpDetailsTblByPrimaryConsultantId(consul);
						medicaVo.setPatientDetailsTbl(patient);
						medicaVo.setEpisodeDetailsTbl(episode);
					}
					list1.add(medicaVo);
			    session.getTransaction().commit();
				
		  }	catch (Exception e) {
			  util.printStackTraceMessage(e);
				log.error(e);
			  session.getTransaction().rollback();

		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		return list1;
	}					
	
	public EpisodeDetailsTbl getEpisodeId(String patientId) {
		 EpisodeDetailsTbl epd = new EpisodeDetailsTbl();
		Session session 						= 	null;
		try{
			session  							=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			epd =(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.status='open'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return epd;
	  }
	// for multiple encounters 
	public EpisodeDetailsTbl getEpisodeIdForMd(String patientId, String episodeId) {
		 EpisodeDetailsTbl epd = new EpisodeDetailsTbl();
		Session session 						= 	null;
		try{
			session  							=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			epd =(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"' and e.status='open' ").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return epd;
	}
	public MedicalDischargeDetailsTbl getMedicalDischareDetails(String medicalDischargeId) {
		 MedicalDischargeDetailsTbl epd = new MedicalDischargeDetailsTbl();
		 Session session 						= 	null;
		 try{
			 session  							=	HibernateUtil.getSessionFactory().openSession();			
			 session.beginTransaction();
			 epd =(MedicalDischargeDetailsTbl)session.createQuery("from MedicalDischargeDetailsTbl e where e.dischargeId='"+medicalDischargeId+"'").uniqueResult();
			 session.getTransaction().commit();
		 }catch(Exception e){
			 util.printStackTraceMessage(e);
				log.error(e);
			 session.getTransaction().rollback();

		 }finally{
				if(session.isOpen()){
					session.close();
				}
		 }
		 return epd;
	}
	
	
	public boolean getDischateStatus(String pid, String epid) {
		  boolean 	flag 	= 	false;
		  Session	ses		=	null;
		  List 		list	=	null;
		  try {
			  ses = HibernateUtil.getSessionFactory().openSession();
			  ses.beginTransaction();
			  list=ses.createQuery("from MedicalDischargeDetailsTbl m where m.episodeDetailsTbl.episodeId ='"+epid +"' and m.patientDetailsTbl.patientId='"+pid+"'").list();
			  if(list!=null && list.size()>0){
					 flag	 	 =		true;
				  }
			  ses.getTransaction().commit(); 		  
			  }catch(Exception e){
				  util.printStackTraceMessage(e);
					log.error(e);
			 	   ses.getTransaction().rollback();
			 	  
			  }finally{
					if(ses.isOpen()){
						ses.close();
					}
			  }
			  return flag;
	}
	
	public Vector checkServiceCofirmation(String pid, String epid) {
		Vector		vecDept   	=	  	 new Vector();
		Integer 	deptId	  	=		 null;
		List 		list	  	=		 null;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
	    try{
			session.beginTransaction();
		    list	=session.createQuery("select distinct e.masterDepartmentTbl.deptId from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId ='"+epid +"' and e.patientDetailsTbl.patientId='"+pid+"' and e.serviceAvail=0 and e.deleteFlag=1").list();
		    if(list!=null && list.size()>0){
		    	for (int i = 0; i < list.size(); i++) {
					deptId	=	Integer.parseInt(list.get(i).toString());
					vecDept.add(deptId);
				}
		    }
		   session.getTransaction().commit(); 	
	    }  catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
	    	session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	    return vecDept;
	}
	
	
	
	public ArrayList checkAndGetUnConfirmedServices(String pid, String epid) {
		ArrayList finalList 		=	new ArrayList();
		String serviceDesc 			= "";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
	    try{
			session.beginTransaction();
			ArrayList list	= (ArrayList)session.createSQLQuery("select mdt.department_desc, mmsht.material_desc from episode_service_rendered_tbl esrt, master_department_tbl mdt, ms_mat_service_header_sp_tbl mmsht where esrt.dept_id=mdt.dept_id and esrt.material_service_sp_id =mmsht.material_service_sp_id and esrt.episode_id='"+epid+"' and esrt.patient_id='"+pid+"' and esrt.service_avail=0 and esrt.delete_flag=1 union all select 'Pharmacy',mmsht.material_desc from pharmacy_stock_issue_item_tbl psitt,phar_stock_issue_header_tbl psiht,ms_mat_service_header_sp_tbl mmsht,episode_details_tbl edt where psiht.stock_issue_id = psitt.stock_issue_id and psitt.material_service_sp_id = mmsht.material_service_sp_id and psiht.episode_id = edt.episode_id and mmsht.material_group_sp_id = 166 and psitt.return_flag = 0 and psitt.returned_quantity is null and edt.episode_Type in ('ipd','dac','emg') and edt.status = 'open' and edt.episode_id='"+epid+"' and edt.patient_id='"+pid+"'").list();
		    if(list!=null && list.size()>0){
		    	Iterator it = list.iterator();
		    	while(it.hasNext()){
		    		Object obj[] = (Object[])it.next();
		    		if(obj.length>1 && obj[0]!=null){
		    			serviceDesc = obj[0].toString();
		    		}
		    		if(obj.length>=2 && obj[1]!=null){
		    			serviceDesc = serviceDesc+"-->"+obj[1].toString();
		    		}
		    		finalList.add(serviceDesc);
		    	}
		    }
		   session.getTransaction().commit(); 	
	    }  catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
	    	session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	    return finalList;
	}public ArrayList checkAndGetReturnUnConfirmedServices(String pid, String epid) {
		ArrayList finalList 		=	new ArrayList();
		String serviceDesc 			= "";
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
	    try{
			session.beginTransaction();
			ArrayList list	= (ArrayList)session.createSQLQuery("select 'Pharmacy',mmsht.material_desc from pharmacy_stock_issue_item_tbl psitt,phar_stock_issue_header_tbl psiht,ms_mat_service_header_sp_tbl mmsht,episode_details_tbl edt where psiht.stock_issue_id = psitt.stock_issue_id and psitt.material_service_sp_id = mmsht.material_service_sp_id and psiht.episode_id = edt.episode_id and mmsht.material_group_sp_id = 166 and psitt.returned_quantity > 0 and psitt.return_flag != '1' and edt.episode_Type in ('ipd','dac','emg') and edt.status = 'open' and edt.episode_id='"+epid+"' and edt.patient_id='"+pid+"'").list();			if(list!=null && list.size()>0){
		    	Iterator it = list.iterator();
		    	while(it.hasNext()){
		    		Object obj[] = (Object[])it.next();
		    		if(obj.length>1){
		    			serviceDesc = "Pharmacy";
		    		}
		    		if(obj.length>=2 && obj[1]!=null){
		    			serviceDesc = serviceDesc+"-->"+obj[1].toString();
		    		}
		    		finalList.add(serviceDesc);
		    	}
		    }
		   session.getTransaction().commit(); 	
	    }  catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
	    	session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
	    return finalList;
	}
	
	
	  /**
	   * @param fromDate
	   * @param toDate
	   * @return list of patients
	   */
	public ArrayList<MedicalDischargeDetailsTbl> search(Date fromDate,Date toDate){
		ArrayList<MedicalDischargeDetailsTbl> list=new ArrayList<MedicalDischargeDetailsTbl>();
		Session session 					= 	null;
		SimpleDateFormat sdf				=	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session  					=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry="from MedicalDischargeDetailsTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where p.dischargeDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"' or p.deathDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.dischargeId desc"; 
			list=(ArrayList<MedicalDischargeDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	} 
	
	public boolean checkAdmissionCheckList(String pid, String epid) {
		boolean 	flag 	= 	false;
		Session	ses		=	null;
		List 		list	=	null;
		try {
			ses = HibernateUtil.getSessionFactory().openSession();
			ses.beginTransaction();
			list=ses.createQuery("from AdmissionCheckListTbl a where a.episodeDetailsTbl.episodeId ='"+epid +"' and a.patientDetailsTbl.patientId='"+pid+"'").list();
			if(list!=null && list.size()>0){
				flag	 	 =		true;
			}
			ses.getTransaction().commit(); 		  
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			ses.getTransaction().rollback();
		}finally{
			if(ses.isOpen()){
				ses.close();
			}
	    }
		return flag;
	}
	public Object getAnyObject(String  tableName,String paid, String epid){
		Object		 obj		=	null;
		Session		 session 	= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(paid!=null && !paid.equals("") && epid!=null && !epid.equals("")){
				obj	=	session.createQuery("from "+tableName+" b where b.episodeDetailsTbl.episodeId ='"+epid +"' and b.patientDetailsTbl.patientId='"+paid+"'").uniqueResult();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return obj;
	}
	public ArrayList getObjectList(String  tableName,String paid, String epid){
		ArrayList list				=	null;
		Session		 session 		= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(paid!=null && !paid.equals("") && epid!=null && !epid.equals("")){
				list	=	(ArrayList)session.createQuery("from "+tableName+" b where b.episodeDetailsTbl.episodeId ='"+epid +"' and b.patientDetailsTbl.patientId='"+paid+"'").list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public EntityWithPageCount searchMedDischarge(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf1				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.dischargeId,e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.admissionDate,e.dischargeDate,e.dischargeTime,e.deathDate,e.deathTime from MedicalDischargeDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where ("+util.getDateFunction()+"(e.dischargeDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"') or ("+util.getDateFunction()+"(e.deathDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"') ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.deathDate) like '%"+searchString+"%') or (UPPER(e.deathTime) like '%"+searchString+"%') or (UPPER(e.dischargeId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.dischargeId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.admissionDate "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.dischargeDate "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.dischargeTime "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.deathDate "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.deathTime "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.dischargeId) from MedicalDischargeDetailsTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where ("+util.getDateFunction()+"(e.dischargeDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"') or ("+util.getDateFunction()+"(e.deathDate) between '"+sdf1.format(fromDate)+"' and '"+sdf1.format(toDate)+"') ");
				firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.deathDate) like '%"+searchString+"%') or (UPPER(e.deathTime) like '%"+searchString+"%') or (UPPER(e.dischargeId) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			//log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	public boolean checkMedicalDischarge(String pid, String epid) {
		boolean 	flag 	= 	true;
		Session	ses		=	null;
		List 		list	=	null;
		
		try {
			ses = HibernateUtil.getSessionFactory().openSession();
			ses.beginTransaction();
			list=ses.createQuery("from MedicalDischargeDetailsTbl a where a.episodeDetailsTbl.episodeId ='"+epid +"' and a.patientDetailsTbl.patientId='"+pid+"' and cancelFlag=0").list();
			if(list!=null && list.size()>0){
				flag	 	 =		false;
			}
			ses.getTransaction().commit(); 		  
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			ses.getTransaction().rollback();
		}finally{
			if(ses.isOpen()){
				ses.close();
			}
	    }
		return flag;
	}
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status) {
		int i = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i =	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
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
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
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
