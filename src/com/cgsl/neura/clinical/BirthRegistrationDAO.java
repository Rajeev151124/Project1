
package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BirthRegistrationTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})

public class BirthRegistrationDAO {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(BirthRegistrationDAO.class);
	public BirthRegistrationTbl fetchDetails(BirthRegistrationTbl bean1) {
				
		BirthRegistrationTbl bean	=	null;
		EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			episode =(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean1.getPatientDetailsTbl().getPatientId()+"' and e.episodeId='"+bean1.getEpisodeDetailsTbl().getEpisodeId()+"' and e.status='open' and e.patientDetailsTbl.masterGenderTbl.genderDesc='Female'").uniqueResult();
			if(episode!=null){
				bean	=	new BirthRegistrationTbl();
				if(episode.getPatientDetailsTbl()!=null){
					bean.setPatientDetailsTbl(episode.getPatientDetailsTbl());
				}
				bean.setEpisodeDetailsTbl(episode);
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
		return bean;
	}
	public String  getPlurality(BirthRegistrationTbl bean) {
		
		String plurality 	=	"";	
		Session session		=	HibernateUtil.getSessionFactory().openSession();
		try{					
			session.beginTransaction();
			plurality =(String)session.createQuery("select s2h.plurality from   Stage2HeaderTbl s2h ,Stage3MaternalDetailsTbl s3m where s2h.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and s2h.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and s2h.patientDetailsTbl.patientId=s3m.patientDetailsTbl.patientId order by s2h.generatedDate DESC").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
		  if(session.isOpen()){
			session.close();
		  }
		}
		return plurality;
	}
	
		
	public boolean checkRecordAvailable(String patientId,String episodeId,short recordNo) {
		  
		boolean status = false;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			ArrayList list =(ArrayList)session.createQuery("from BirthRegistrationTbl br where br.patientDetailsTbl.patientId='"+patientId+"' and br.episodeDetailsTbl.episodeId='"+episodeId+"' ").list();
			if(list!=null && list.size()>0){
				status	=	true;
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
		return status;
	}	
	
	public EntityWithPageCount searchBirthRegistration(Date fromDate,Date toDate,String patientId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat("yyyy-MM-dd");
		List<BirthRegistrationTbl> screeningList		= 	null;		
		List<BirthRegistrationTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;		
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from BirthRegistrationTbl b");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("   ((b.dateOfBirth between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') or (b.dateBirthDeath between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'))");
			    firstClause 		= 	false;
			}
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("b.patientDetailsTbl.patientId='"+patientId+"' ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  ((UPPER(b.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(b.masterDeliveryMethodTbl.deliveryMethodDesc) like '%"+searchString+"%')  or (UPPER(b.birthRegistrationId) like '%"+searchString+"%')  or (UPPER(b.birthRegistrationId) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  "
						+ "or (UPPER(b.masterGenderTbl.genderDesc) like '%"+searchString+"%')) ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortId=sortDirection.equals("asc")?"desc":"asc";
					queryBuf.append(" order by b.birthRegistrationId "+sortId+"");
					break;
				case 1:
					queryBuf.append(" order by b.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by b.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.masterDeliveryMethodTbl.deliveryMethodDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.dateOfBirth "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.timeOfBirth "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by b.isStillBirth "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<BirthRegistrationTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public ArrayList<BirthRegistrationTbl> display(int babyId)	{
		
		ArrayList<BirthRegistrationTbl> list 	=	new ArrayList<BirthRegistrationTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry 			= 	"from BirthRegistrationTbl e where e.birthRegistrationId='"+babyId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<BirthRegistrationTbl>) objqry.list();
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
		return list;	
	}
	
	public ArrayList<BirthRegistrationTbl> display(String babyId)	{
		
		ArrayList<BirthRegistrationTbl> list 	=	new ArrayList<BirthRegistrationTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry 			= 	"from BirthRegistrationTbl e where e.birthRegistrationId='"+babyId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<BirthRegistrationTbl>) objqry.list();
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
		return list;	
	}

}
