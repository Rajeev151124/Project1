package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.NurseActivityTbl;
import com.cgsl.neura.bean.NurseAssessmentFormTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class NurseAssessmentDAO {
	org.apache.log4j.Logger log							=	Logger.getLogger(NurseAssessmentDAO.class);	
	Utility util 										=	Utility.getInstance();
	public ArrayList getNurseAssessemntFetchValues(NurseAssessmentFormTbl nurseAssessmentBean){
				
		ArrayList list1								=	new ArrayList();
		ArrayList nurseAssessmentList				=	new ArrayList();
		Session session								=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();	
			String patientId                        =	nurseAssessmentBean.getPatientDetailsTbl().getPatientId();
			String hql                     			= " from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.dateTo>='"+util.getCurrentServerDate()+"' and  episodeDetailsTbl.episodeType not in (select l.episodeType  from EpisodeDetailsTbl l where l.episodeType='opd'  ) and  patientDetailsTbl.patientId='"+patientId+"'" ;
			list1  									=   (ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();
			Iterator it             				=	list1.iterator();
			if(list1.size()!=0){
				while(it.hasNext()){
					BookBedTbl bbt                      = (BookBedTbl) it.next();
					NurseAssessmentFormTbl naf          = new NurseAssessmentFormTbl();
					naf.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
					naf.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
					naf.setEmpDetailsTblByConsultantId(bbt.getEmpDetailsTbl());
					naf.setMasterBedTbl(bbt.getMasterBedTbl());
					nurseAssessmentList.add(naf);
					
				}
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return nurseAssessmentList;	 
	}
	
	public boolean getNurseAdmissionDoneOrNot(NurseAssessmentFormTbl nurseBean){
		 
		 boolean flag								=	false;
		 Session  session							=	HibernateUtil.getSessionFactory().openSession();
		 ArrayList list                             =   new ArrayList();
		try
		{
				session.beginTransaction();	
			  String hql                            = "select t.admissionCheckListId from  AdmissionCheckListTbl t where t.patientDetailsTbl.patientId='"+nurseBean.getPatientDetailsTbl().getPatientId()+"'";
			  list  								=   (ArrayList)session.createQuery(hql).list();
			  session.getTransaction().commit();
			  if(list!=null){
				  if(list.size()>0){
					  flag							=	false;	
				  }else{
					  flag                          =   true;
				  }
			  }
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
	public boolean getRecordAvailabilityOrNot(NurseAssessmentFormTbl nurseBean){
			
			
			boolean flag					=		false;
			Session session					=	HibernateUtil.getSessionFactory().openSession();
			ArrayList list                  =   new ArrayList();
		  try
		  {	
			  
			  session.beginTransaction();	
			  String hql                    = 	" from NurseAssessmentFormTbl t where t.patientDetailsTbl.patientId = '"+nurseBean.getPatientDetailsTbl().getPatientId()+"'";
			  list  						=   (ArrayList)session.createQuery(hql).list();
			  session.getTransaction().commit();
			  if(list!=null){
				  if(list.size()>0){
					  flag					=	false;	
				  }else{
					  flag					=	true;
				  }
			  }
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
			  if(list!=null){
				  if(list.size()>0){
					  if(list.get(0)!=null){
							nurseAssementid	=	list.get(0).toString();
						}
				  }
			  }
			  if(!nurseAssementid.equalsIgnoreCase("")){
				  nbean.setProcessId(nurseAssementid);
			  }
			  saveFlag	  =  util.save(nbean);
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return saveFlag;
	}	
	
	public ArrayList<NurseAssessmentFormTbl> search(Date fromDate,Date toDate){
		ArrayList<NurseAssessmentFormTbl> list=new ArrayList<NurseAssessmentFormTbl>();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();	
		SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
		try{
					
			session.beginTransaction();
			String qry="from NurseAssessmentFormTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where "+util.getDateFunction()+"(p.createdDate between) '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			list=(ArrayList<NurseAssessmentFormTbl>)session.createQuery(qry).list();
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
	public NurseAssessmentFormTbl getDisplayNurseAssessmentDetails(String Id){
		
		ArrayList<NurseAssessmentFormTbl> nurseAssessmentList		=	null;
		Session session						=	HibernateUtil.getSessionFactory().openSession();
		NurseAssessmentFormTbl  nurseaddVo  =   null;
		try{
			
			session.beginTransaction();
			String hql                      =  "from  NurseAssessmentFormTbl t where t.nurseAssessmentId = '"+Id+"'";             
			nurseAssessmentList 			=  (ArrayList<NurseAssessmentFormTbl>) session.createQuery(hql).list();
			if(nurseAssessmentList!=null){
				if(nurseAssessmentList.size()>0){
					Iterator it            =  nurseAssessmentList.iterator();
					while(it.hasNext()){
						nurseaddVo        	=    (NurseAssessmentFormTbl)it.next(); 
					}
				}
			}
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return nurseaddVo;
	} 
	
	public EntityWithPageCount searchNA(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<NurseAssessmentFormTbl> screeningList = 	null;
		List<NurseAssessmentFormTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from NurseAssessmentFormTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where "+util.getDateFunction()+"(e.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.nurseAssessmentId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterWardTbl.wardName) like '%"+searchString+"%') or (UPPER(e.createdTime) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.nurseAssessmentId "+sortDirection+"");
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
				case 6:
					queryBuf.append(" order by e.createdDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<NurseAssessmentFormTbl>) qry.list();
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
