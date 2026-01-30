package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class NursingDAO{
	
	Utility util 											= Utility.getInstance();
	org.apache.log4j.Logger log							=	Logger.getLogger(NursingDAO.class);	
	public AdmissionCheckListTbl selectFromPatAndEpisode(AdmissionCheckListTbl nurseVo){
		
		String patId = nurseVo.getPatientDetailsTbl().getPatientId();
		
		boolean status =false;
		status	 	=	 util.getEpisodeStatus(patId);
		if(status){
			ArrayList list = new ArrayList();
			list = util.getEpisodeTypeAndId(patId);
			EpisodeDetailsTbl episode	=	null;
			if(list!=null && list.size()>0){
				episode		=	 new	EpisodeDetailsTbl();
				for (int i = 0; i < list.size(); i++) {
					Object[] obj=(Object[])list.get(i);
					episode.setEpisodeId(obj[0].toString());
					episode.setEpisodeType(obj[1].toString());
					episode.setStatus("open");
				}
				nurseVo.setEpisodeDetailsTbl(episode);
				String eId	=	"";
				if(episode!=null && episode.getEpisodeId()!=null){
					eId	=	episode.getEpisodeId();
				}
				List list1 = new ArrayList();
				list1 = util.getBedDetailsWithDoctor(patId,eId,util.getCurrentServerDate());
				MasterBedTbl bed 	=	 null;
				EmpDetailsTbl emp	=	 null;
				
				if(list1!=null && list1.size()>0){
					bed		=	new MasterBedTbl();
					NursingCategoryAssgnTbl		ncat	=	new	NursingCategoryAssgnTbl();
					MasterNursingStationTbl		mnst	=	new MasterNursingStationTbl();
					emp		=	new EmpDetailsTbl();
					for (int i = 0; i < list1.size(); i++) {
						Object[] ob=( Object[])list1.get(i);
						bed.setBedId(Integer.parseInt(ob[0].toString()));
						bed.setBedName(ob[1].toString());
						mnst.setNursingStationId(Integer.parseInt(ob[2].toString()));
						mnst.setNursingStationDesc(ob[3].toString());
						ncat.setMasterNursingStationTbl(mnst);
						bed.setNursingCategoryTbl(ncat);
						emp.setEmployeeId(Long.parseLong(ob[4].toString()));
						if(ob[5]!=null){
							emp.setFirstName(ob[5].toString());
						}
						if(ob[6]!=null){
							emp.setMiddleName(ob[6].toString());
						}
						if(ob[7]!=null){
							emp.setLastName(ob[7].toString());
						}
					}
				}
				nurseVo.setMasterBedTbl(bed);
				nurseVo.setEmpDetailsTbl(emp);
			}else {
				EpisodeDetailsTbl episo	=  new EpisodeDetailsTbl();
				episo.setStatus("open");
				nurseVo.setEpisodeDetailsTbl(episo);
			}
		}
		return nurseVo;
	}
	
	public boolean checkAdmissionCheckListAvailability(AdmissionCheckListTbl bean){
		
		boolean flag		=	false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		ArrayList list		=	new ArrayList();
		try{
						
			session.beginTransaction();
			list			=	(ArrayList)session.createQuery("from AdmissionCheckListTbl a where  a.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").list();
			if(list!=null && list.size()>0) {
				flag		=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	public boolean checkAdmissionCheckListAvailabilityUP(AdmissionCheckListTbl bean){
		
		boolean flag=false;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		ArrayList list			=	new ArrayList();		
		try {						
			session.beginTransaction();
			if(bean.getAdmissionCheckListId() != null && !bean.getAdmissionCheckListId().equalsIgnoreCase("")) {
				list			=	(ArrayList)session.createQuery("from AdmissionCheckListTbl a where admissionCheckListId!='"+bean.getAdmissionCheckListId()+"'  and a.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"'").list();
			} 		
			if(list!=null && list.size()>0) {
				flag			=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	public void updateMasterBed(AdmissionCheckListTbl bean){  
				
		//int  i            = 	0; 
		Session session  			=	HibernateUtil.getSessionFactory().openSession();			  
		try{
			
			session.beginTransaction();
			String usql					=	"update MasterBedTbl set currentStatus='O' where bedId='"+bean.getMasterBedTbl().getBedId()+"'";
			session.createQuery(usql).executeUpdate(); 
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
	}
	
	public int conformService(AdmissionCheckListTbl bean,Date date,String invoice){  
		
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		int  i              = 	0;
		try{
					
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> list=session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag='1' and e.generatedDate=e.episodeDetailsTbl.generatedDate and e.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'").list();
			for(EpisodeServiceRenderedTbl epd:list){
				epd.setServiceAvail((byte)1);
				epd.setConfirmedQty(1);
			}
			session.getTransaction().commit();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return	i;
	}

	public Object[] getBedDetails(AdmissionCheckListTbl bean){  
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		Object	obj[]=null;
		try{
						
			session.beginTransaction();
			String usql					=	"select (e.servicePrice*e.quantity),e.serviceRenderedId from EpisodeServiceRenderedTbl e  where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag='1' and "+util.getDateFunction()+"(e.generatedDate)="+util.getDateFunction()+"(e.episodeDetailsTbl.generatedDate) and e.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'" ;
			Query query					=	session.createQuery(usql); 
			Iterator it 				=	query.iterate();
			while(it.hasNext()){
				obj		=	(Object[])it.next();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return	obj;
	}
	
	public Double getDiscountByService(Integer id){  
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();		
		Double   discount	= 	0.00;		
		try{
				
			session.beginTransaction();
			discount				=	(Double)session.createQuery("select d.discountAmount from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId='"+id+"'").uniqueResult();
			session.getTransaction().commit();
			if(discount!=null){
				
			}else{
				discount = 0.00;
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return	discount;
	}

		/**
		 * @param fromDate
		 * @param toDate
		 * @return list of patients
		 */
	public ArrayList<AdmissionCheckListTbl> search(Date fromDate,Date toDate){
		
		ArrayList<AdmissionCheckListTbl> list=new ArrayList<AdmissionCheckListTbl>();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		try{						
			session.beginTransaction();
			String qry="from AdmissionCheckListTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where "+util.getDateFunction()+"(p.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.admissionCheckListId desc"; 
			list=(ArrayList<AdmissionCheckListTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list;
	}
	  
		//************************ VITALS SCREEN***************************
		
	public PatientVitalsTbl selectPatientDetailsFromDb(PatientVitalsTbl vitalbean) {
		
		ArrayList list2						=	new ArrayList();
		ArrayList<BookBedTbl> list3         =   new ArrayList<BookBedTbl>();
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			if(vitalbean!=null && vitalbean.getPatientDetailsTbl()!=null){
				String hql 						=	" from  EpisodeDetailsTbl e where e.patientDetailsTbl.patientId = '"+vitalbean.getPatientDetailsTbl().getPatientId()+"' and e.status='open' and e.episodeId='"+vitalbean.getEpisodeDetailsTbl().getEpisodeId()+"' " ;
				list2  							=   (ArrayList)session.createQuery(hql).list();
				if(list2!=null && list2.size()>0){
					Iterator it             = list2.iterator();
					while(it.hasNext()){
						EpisodeDetailsTbl epi= (EpisodeDetailsTbl) it.next();
						vitalbean.setPatientDetailsTbl(epi.getPatientDetailsTbl());  
						vitalbean.setEpisodeDetailsTbl(epi);   
					}
				}
				
				if(vitalbean.getEpisodeDetailsTbl()!=null && vitalbean.getEpisodeDetailsTbl().getEpisodeType()!=null && "opd,rtd".contains(vitalbean.getEpisodeDetailsTbl().getEpisodeType())){
					
					list2.add(vitalbean);
				}else{
					String hql1              = "from BookBedTbl b where b.patientDetailsTbl.patientId='"+vitalbean.getPatientDetailsTbl().getPatientId()+"' and b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeId = '"+vitalbean.getEpisodeDetailsTbl().getEpisodeId()+"' ";
					
					list3  				   =   (ArrayList<BookBedTbl> )session.createQuery(hql1).list();
					session.getTransaction().commit();
					if(list3!=null && list3.size()>0){
						Iterator it1        = list3.iterator();
						while(it1.hasNext()){
							BookBedTbl bbt = (BookBedTbl) it1.next();
							vitalbean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
							vitalbean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
							vitalbean.setMasterBedTbl(bbt.getMasterBedTbl());
							vitalbean.setEmpDetailsTblByConsultantId(bbt.getEmpDetailsTbl());
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
		    }
		}
		return vitalbean;
	}		
			
	public ArrayList selectVitalDetailsFromDb(PatientVitalsTbl bean) {
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		ArrayList list						=	new ArrayList();
		try {					
			if(bean!=null && bean.getPatientDetailsTbl()!=null){
				session.beginTransaction();
				String hql                      =  " from  PatientVitalsTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and p.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' order by id asc";
				list  							=   (ArrayList)session.createQuery(hql).list();
				session.getTransaction().commit();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
		    }
		}
		return list;
	}	 
	 
	public boolean insertNurseActivityDetails(NurseActivityTbl nbean){
		
		boolean saveFlag 					= 	false;
		Session session						=	HibernateUtil.getSessionFactory().openSession();
		ArrayList list                  	=   new ArrayList();
		String nurseAssementid              =	"";
		try
			{			
			session.beginTransaction();	
			String hql                    =   " select max(nurseAssessmentId) from  NurseAssessmentFormTbl ";
			list  						=   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				if(list.get(0)!=null){
					nurseAssementid	=	list.get(0).toString();
				}
			}
			if(!nurseAssementid.equalsIgnoreCase("")){
				nbean.setProcessId(nurseAssementid);
			}
			saveFlag	  =  util.save(nbean);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		} 
		return saveFlag;
	}	
	
	public EntityWithPageCount searchACL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		int size					=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.admissionCheckListId,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.middleName),concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId,(select pa.episodeDetailsTbl.masterDepartmentTbl.departmentDesc from AdmissionCheckListTbl pa where pa.admissionCheckListId=e.admissionCheckListId),(select pa.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc from AdmissionCheckListTbl pa where pa.admissionCheckListId=e.admissionCheckListId),e.masterBedTbl.bedName,concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.middleName),concat(' ',e.empDetailsTbl.lastName)),e.createdDate,e.createdTime from AdmissionCheckListTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where "+util.getDateFunction()+"(e.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.admissionCheckListId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD = sortDirection.equals("asc") ? "desc" : "asc";	
					queryBuf.append(" order by e.admissionCheckListId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterBedTbl.bedName "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.createdDate "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.admissionCheckListId) from AdmissionCheckListTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where "+util.getDateFunction()+"(e.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
			    firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.admissionCheckListId) like '%"+searchString+"%'))");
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
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, size);
	}
  
}		