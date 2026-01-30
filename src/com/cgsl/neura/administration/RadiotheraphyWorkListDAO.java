package com.cgsl.neura.administration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unchecked"})
public class RadiotheraphyWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 				= 	UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LaboratoryWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	public EntityWithPageCount searchPRAWL(UserProfilesTbl user,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<TurnAroundConsTbl> screeningList 		= 	null;
		int		size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			StringBuffer queryBuf  					= 	new StringBuffer(" from TurnAroundConsTbl e " +
					 " where e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeType in ('rtd')" +
					 " and e.episodeServiceRenderedTbl.deleteFlag=1");

			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			// modifed for sorting columns(BY Anil kumar).
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
				queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
				break;
				case 6:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
					break;
				 case 11:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.tatId) from TurnAroundConsTbl e where e.episodeDetailsTbl.status='open' and e.episodeServiceRenderedTbl.deleteFlag=1 and (e.episodeDetailsTbl.episodeType in ('rtd') and e.episodeServiceRenderedTbl.paymentFlag=0)");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query							=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen())
			{
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public boolean updateDoctor(int tatId,long docId){
		boolean flag=false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		String episodeId= "";
		try{
			EmpDetailsTbl emp	=	new EmpDetailsTbl();
			TurnAroundConsTbl turn=	(TurnAroundConsTbl)util.getObject("TurnAroundConsTbl", "tatId", "", tatId, 0);
			emp.setEmployeeId(docId);
			episodeId			=	turn.getEpisodeDetailsTbl().getEpisodeId();
		}catch(Exception e){			
			log.error(e);
		}
		try{
			session.beginTransaction();
			session.createQuery("update TurnAroundConsTbl set empDetailsTbl.employeeId="+docId+" where tatId="+tatId+"").executeUpdate();
			session.createQuery("update EpisodeDetailsTbl set empDetailsTbl.employeeId="+docId+" where episodeId='"+episodeId+"'").executeUpdate();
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
	/**
	 * getting Episode Details
	 * @param bean
	 * @return
	 */
	public EpisodeDetailsTbl getEpisodeDetails(EpisodeDetailsTbl bean) {
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bean								=	(EpisodeDetailsTbl)session.createQuery("FROM EpisodeDetailsTbl ed WHERE ed.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' AND ed.episodeId='"+bean.getEpisodeId()+"' and ed.status='open' ORDER BY ed.episodeId desc").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bean;
	}
	public ArrayList getClinicalRecordLinks(UserProfilesTbl user){
		ArrayList list=new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from ClinicalMenusUserAssgnTbl where userProfilesTbl.userId="+user.getUserId()+"").list();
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

