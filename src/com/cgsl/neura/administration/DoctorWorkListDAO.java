package com.cgsl.neura.administration;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.PatientAccessTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","finally"})
public class DoctorWorkListDAO {
	Utility util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(DoctorWorkListDAO.class);	
	SimpleDateFormat sdf							=	new SimpleDateFormat(util.getDateFormat());
	
	public EntityWithPageCount searchPRAWL(UserProfilesTbl user,int deptId,int docId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date date 									=	new Date(serverTime);
		List<TurnAroundConsTbl> screeningList 		= 	null;
		int		size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer(" from TurnAroundConsTbl e " +
					 													 " where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  " +
																		 " and e.episodeServiceRenderedTbl.deleteFlag=1 and  " +
																		 "(((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or" +
																		 " ((e.episodeDetailsTbl.episodeType in ('opd')  and e.episodeServiceRenderedTbl.paymentFlag=1)) or" +
																		 " ((e.episodeDetailsTbl.episodeType in ('hlck')  and e.episodeServiceRenderedTbl.paymentFlag=1)))");
			if(deptId!=0){
				queryBuf.append(" and e.empDetailsTbl.masterDepartmentTblByDeptId.deptId="+deptId+" ");
			}
			if(docId!=0){
				queryBuf.append(" and e.empDetailsTbl.employeeId="+docId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.status "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.generatedTime desc");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.tatId) from TurnAroundConsTbl e " +
					" where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  " +
					" and e.episodeServiceRenderedTbl.deleteFlag=1 and  " +
					" (((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or" +
					" ((e.episodeDetailsTbl.episodeType in ('opd')  and e.episodeServiceRenderedTbl.paymentFlag=1)) or" +
						" ((e.episodeDetailsTbl.episodeType in ('hlck')  and e.episodeServiceRenderedTbl.paymentFlag=1))) ");
			if(deptId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.empDetailsTbl.masterDepartmentTblByDeptId.deptId="+deptId+"");
			}
			if(docId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.empDetailsTbl.employeeId="+docId+"");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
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
	
	public EntityWithPageCount searchRecentPRAWL(UserProfilesTbl user,int deptId,int docId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date date 									=	new Date(serverTime);
		List<TurnAroundConsTbl> screeningList 		= 	null;
		int		size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer("from PatientAccessTbl e where e.userProfilesTbl.userId="+user.getUserId()+" and e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  and e.turnAroundConsTbl.episodeServiceRenderedTbl.deleteFlag=1 and  (((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.turnAroundConsTbl.generatedDate)='"+sdf.format(date)+"')) or ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('opd') and "+util.getDateFunction()+"(e.turnAroundConsTbl.generatedDate)='"+sdf.format(date)+"' and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1)) or ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('hlck') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1)))");

			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.turnAroundConsTbl.tokenNo "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.turnAroundConsTbl.action "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.turnAroundConsTbl.status "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.patientAccessId) from PatientAccessTbl e where e.userProfilesTbl.userId="+user.getUserId()+" and e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  and e.turnAroundConsTbl.episodeServiceRenderedTbl.deleteFlag=1 and  (((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.turnAroundConsTbl.generatedDate)='"+sdf.format(date)+"')) or ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('opd') and "+util.getDateFunction()+"(e.turnAroundConsTbl.generatedDate)='"+sdf.format(date)+"' and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1)) or ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('hlck') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1)))");
			if(deptId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.turnAroundConsTbl.empDetailsTbl.masterDepartmentTblByDeptId.deptId="+deptId+"");
			}
			if(docId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.turnAroundConsTbl.empDetailsTbl.employeeId="+docId+"");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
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
	
	/**
	 * @param user
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> search(UserProfilesTbl user){
		ArrayList<EpisodeDetailsTbl> list			=	new ArrayList<EpisodeDetailsTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			long serverTime 						=	System.currentTimeMillis(); // Get current server time.
			Date date 								=	new Date(serverTime);
			session.beginTransaction();
			list									=	(ArrayList<EpisodeDetailsTbl>)session.createQuery("from EpisodeDetailsTbl e where e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' and e.status='open' and e.clinicalFlag=0 order by e.tokenNo").list();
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
	 * @return
	 */
	public EntityWithPageCount searchForAdmin(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count){
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date date 									=	new Date(serverTime);
		ArrayList list = new ArrayList();
		List rateList 		= 	null;
		List screeningListSize = 	null;
		int	size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String sql ="";
			
			 if(searchString!=null && !searchString.equals("")) {
				 sql = "SELECT distinct " + 
							"edt.patient_id,pdt.first_name,edt.episode_id,edt.episode_type,edt.status,pdt.middle_name,pdt.last_name " + 
							"FROM " + 
							"episode_details_tbl edt,patient_details_tbl pdt " + 
							"WHERE " + 
							"pdt.patient_id=edt.patient_id and  exists (select b.episode_id from book_bed_tbl b where b.cancel_flag != 1 and b.episode_id = edt.episode_id) " + 
							"and edt.episode_type IN ('ipd','dac','emg') " + 
							"and edt.generated_date = today and ( UPPER(edt.patient_id )like '%"+searchString+"%'  or UPPER(pdt.first_name) like '%"+searchString+"%' or UPPER(pdt.middle_name) like '%"+searchString+"%'  or UPPER(pdt.last_name) like '%"+searchString+"%'  or UPPER(edt.episode_id) like '%"+searchString+"%' or UPPER(edt.episode_type) like '%"+searchString+"%' or UPPER(edt.status) like '%"+searchString+"%' )" + 
							" " + 
							"UNION ALL" + 
							" " + 
							"SELECT distinct " + 
							"edt.patient_id,pdt.first_name,edt.episode_id,edt.episode_type,edt.status,pdt.middle_name,pdt.last_name " + 
							"FROM " + 
							"episode_details_tbl edt," + 
							"episode_service_rendered_tbl esrt,patient_details_tbl pdt " + 
							"WHERE " + 
							"edt.episode_id = esrt.episode_id and pdt.patient_id=edt.patient_id   " + 
							"and edt.episode_type IN ('opd','diag','hlck') " + 
							"and esrt.material_service_sp_id = 'DROP000021' " + 
							"and esrt.delete_flag = 1 " + 
							"and edt.generated_date = today and ( UPPER(edt.patient_id )like '%"+searchString+"%'   or UPPER(pdt.middle_name) like '%"+searchString+"%'  or UPPER(pdt.last_name) like '%"+searchString+"%' or UPPER(pdt.first_name) like '%"+searchString+"%'  or UPPER(edt.episode_id) like '%"+searchString+"%' or UPPER(edt.episode_type) like '%"+searchString+"%' or UPPER(edt.status) like '%"+searchString+"%' )";				
				 }else{
					 sql = "SELECT distinct " + 
								"edt.patient_id,pdt.first_name,edt.episode_id,edt.episode_type,edt.status,pdt.middle_name,pdt.last_name " + 
								"FROM " + 
								"episode_details_tbl edt,patient_details_tbl pdt " + 
								"WHERE " + 
								"pdt.patient_id=edt.patient_id and  exists (select b.episode_id from book_bed_tbl b where b.cancel_flag != 1 and b.episode_id = edt.episode_id) " + 
								"and edt.episode_type IN ('ipd','dac','emg') " + 
								"and edt.generated_date = today" + 
								" " + 
								"UNION ALL" + 
								" " + 
								"SELECT distinct " + 
								"edt.patient_id,pdt.first_name,edt.episode_id,edt.episode_type,edt.status,pdt.middle_name,pdt.last_name " + 
								"FROM " + 
								"episode_details_tbl edt," + 
								"episode_service_rendered_tbl esrt,patient_details_tbl pdt " + 
								"WHERE " + 
								"edt.episode_id = esrt.episode_id and pdt.patient_id=edt.patient_id   " + 
								"and edt.episode_type IN ('opd','diag','hlck') " + 
								"and esrt.material_service_sp_id = 'DROP000021' " + 
								"and esrt.delete_flag = 1 " + 
								"and edt.generated_date = today";
				}
			 String query			=	sql.toString();
			 Query qry = session.createSQLQuery(query).setMaxResults(pageSize);
			 screeningListSize=session.createSQLQuery(query).list();
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				rateList = (List) qry.list();
			
			/*StringBuffer queryBuf  					= 	new StringBuffer("from EpisodeDetailsTbl e where "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' and  (e.patientDetailsTbl.patientId like '"+prefix+"' or e.patientDetailsTbl.patientId like 'TMPB%' or e.patientDetailsTbl.patientId like 'FNPB%' ) and e.episodeId not like 'RTED%' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
			}*/
			/*String query						=	queryBuf.toString();
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(e.episodeId) from EpisodeDetailsTbl e where "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' and  (e.patientDetailsTbl.patientId like '"+prefix+"' or e.patientDetailsTbl.patientId like 'TMPB%' or e.patientDetailsTbl.patientId like 'FNPB%' ) and e.episodeId not like 'RTED%' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();*/
			
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(rateList, screeningListSize.size());
	}
	
	/**
	 * @ done by vijaykumar.t
	 */
	public EntityWithPageCount searchForRegistration(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count){
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date date 									=	new Date(serverTime);
		List<PatientDetailsTbl> screeningList 		= 	null;
		int	size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer("from PatientDetailsTbl p where "+util.getDateFunction()+"(p.generatedDate)='"+sdf.format(date)+"' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%') or (UPPER(p.pateintId) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%') or e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.patientId "+sortDirection+"");
					break;	
				case 1:
					queryBuf.append(" order by p.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by p.masterPatientCategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;	
			}
			String query						=	queryBuf.toString();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientDetailsTbl>) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	
	/**
	 * @param user
	 * @return
	 */
	public int	getClosedListSize(UserProfilesTbl user){
		int closedSize							=	0;
		ArrayList<EpisodeDetailsTbl> list		=	new ArrayList<EpisodeDetailsTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			Date date 							=	new Date(serverTime);			
			list								=	(ArrayList<EpisodeDetailsTbl>)session.createQuery("from EpisodeDetailsTbl e where e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' and e.status='close'").list();
			if(list!=null && list.size()>0){
				closedSize						=	list.size();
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
		return closedSize;
	}
	
	/**
	 * @param episodeId
	 * @param remarks
	 * @return
	 */
	public boolean closeEpisode(String episodeId,String remarks){
		boolean flag							=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer i							=	session.createQuery("update EpisodeDetailsTbl e set e.status='close',e.visitComments='"+remarks+"' where e.episodeId='"+episodeId+"'").executeUpdate();
			if(i!=null){
				flag							=	true;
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
	/**
	 * getting Episode Details
	 * @param bean
	 * @return
	 */
	public EpisodeDetailsTbl getEpisodeDetailsWithOutStatusCondition(EpisodeDetailsTbl bean) {
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bean								=	(EpisodeDetailsTbl)session.createQuery("FROM EpisodeDetailsTbl ed WHERE ed.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' AND ed.episodeId='"+bean.getEpisodeId()+"' ORDER BY ed.episodeId desc").uniqueResult();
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

	public EntityWithPageCount searchOpdDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		Date date 								=	new Date(serverTime);
		List<TurnAroundConsTbl> screeningList 	= 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("from TurnAroundConsTbl e where e.status!='pending' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  e.episodeDetailsTbl.status='open' and " +
					" (((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or " +
					"((e.episodeDetailsTbl.episodeType in ('opd') and e.episodeServiceRenderedTbl.paymentFlag=1)) or " +
					"((e.episodeDetailsTbl.episodeType in ('hlck') and e.episodeServiceRenderedTbl.paymentFlag=1)))");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.generatedTime "+sortD1+"");
					break;
				case 2:
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.episodeDetailsTbl.masterVisitTypeTbl.visitTypeDesc "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
					break;
			}
			String query					=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.tatId) from TurnAroundConsTbl e where e.status!='pending' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  e.episodeDetailsTbl.status='open' and  (((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or ((e.episodeDetailsTbl.episodeType in ('opd') and e.episodeServiceRenderedTbl.paymentFlag=1)) or ((e.episodeDetailsTbl.episodeType in ('hlck') and e.episodeServiceRenderedTbl.paymentFlag=1)))");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchRecentOpdDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<PatientAccessTbl> screeningList 	= 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("from PatientAccessTbl e where e.turnAroundConsTbl.status!='pending' and e.turnAroundConsTbl.episodeServiceRenderedTbl.deleteFlag=1 and e.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('proc')) or (e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('opd') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1) or (e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('hlck') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1))");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}

//e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status
			switch(sortColumn) {
			case 0:
				String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by e.generatedTime "+sortD1+"");
				break;
			case 2:
				queryBuf.append(" order by e.turnAroundConsTbl.patientDetailsTbl.firstName "+sortDirection+"");
				break;	
			case 3:
				queryBuf.append(" order by e.turnAroundConsTbl.patientDetailsTbl.lastName "+sortDirection+"");
				break;	
			case 4:
				queryBuf.append(" order by e.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by e.turnAroundConsTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
				break;	
			case 8:
				queryBuf.append(" order by e.turnAroundConsTbl.patientDetailsTbl.patientId "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by e.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by e.turnAroundConsTbl.action "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by e.turnAroundConsTbl.status  "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status "+sortDirection+"");
				break;
		}
			
			//	queryBuf.append(" order by e.generatedTime desc ");
		
			String query					=	queryBuf.toString();
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.patientAccessId) from PatientAccessTbl e where e.turnAroundConsTbl.status!='pending' and e.turnAroundConsTbl.episodeServiceRenderedTbl.deleteFlag=1 and e.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  ((e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('proc') ) or (e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('opd') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1) or (e.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('hlck') and e.turnAroundConsTbl.episodeServiceRenderedTbl.paymentFlag=1))");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientAccessTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchIpdDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 	= 	null;
		ArrayList finalList	=	null;
		String deptArr1	= "1282,1278,1010,1011,1012";
		int size	=	0;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1=new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String hql	= "select t.patientDetailsTbl.patientId,t.patientDetailsTbl.firstName,t.patientDetailsTbl.lastName,t.patientDetailsTbl.dob,t.episodeDetailsTbl.episodeId,"+
							"b.masterBedTbl.bedName,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,"+
							"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,t.patientDetailsTbl.masterGenderTbl.genderDesc,t.episodeDetailsTbl.generatedDate,t.tatId,t.patientDetailsTbl.masterTitleTbl.titleDesc,t.empDetailsTbl.employeeId,t.episodeDetailsTbl.empDetailsTbl.employeeId,t.episodeDetailsTbl.masterDepartmentTbl.deptId from TurnAroundConsTbl t,BookBedTbl b "+
							"where t.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.cancelFlag=0 and   t.episodeDetailsTbl.status='open' and "+
							"t.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.episodeDetailsTbl.episodeType in ('ipd','dac') and b.turnAroundNurseTbl.status = 'Arrived and Occupied' and t.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from DischargeCheckListTbl)"; 
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(t.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";	
					queryBuf.append(" order by t.episodeDetailsTbl.generatedTime "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by t.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by t.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by t.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				default:	
				queryBuf.append(" order by t.episodeDetailsTbl.generatedTime "+sortDirection+"");
			}
			String query					=	queryBuf.toString();
			String hql1	= "select count(t.tatId) from TurnAroundConsTbl t,BookBedTbl b "+
					"where t.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and   t.episodeDetailsTbl.status='open' and "+
					"t.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.episodeDetailsTbl.episodeType in ('ipd','dac') and t.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from DischargeCheckListTbl)"; 
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(t.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDWorkListVO();
				Integer departIdOfEncounter	=	0;
				if(obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj[3]!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(obj[3].toString())));
					if(obj[14]!=null){
						departIdOfEncounter	=	Integer.parseInt(obj[14].toString());
					}
					if(deptArr1.contains(departIdOfEncounter.toString())){
						workVo.setDob(str);
					}else{
						String[] splited = str.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							workVo.setDob(splited[0]+" "+splited[1]);
						}else {
							workVo.setDob("0 Yrs");
						}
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
					workVo.setGeneratedDate(sdf2.format(sdf.parse(obj[9].toString())));
				}
				if(obj[10]!=null){
					workVo.setTatId(Integer.parseInt(obj[10].toString()));
				}
				if(obj[11]!=null){
					workVo.setTitle(obj[11].toString());
				}
				if(obj[12]!=null && obj[13]!=null){	
					if(obj[12].toString().equalsIgnoreCase(obj[13].toString())){
						workVo.setDocFlag(false);
					}else{
						workVo.setDocFlag(true);
						long rCount = util.IsDoctorIdentifiedReferalPatient(obj[10].toString());
						if(rCount>0){
							workVo.setGreenFlag(true);
						}else{
							workVo.setGreenFlag(false);
						}
					}
				}
				finalList.add(workVo);
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(finalList, size);
	}
	
	public EntityWithPageCount searchRecentIpdDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 	= 	null;
		ArrayList finalList	=	null;
		int size	=	0;
		String deptArr1	= "1282,1278,1010,1011,1012";
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1=new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String hql	= "select t.turnAroundConsTbl.patientDetailsTbl.patientId,t.turnAroundConsTbl.patientDetailsTbl.firstName,t.turnAroundConsTbl.patientDetailsTbl.lastName,t.turnAroundConsTbl.patientDetailsTbl.dob,t.turnAroundConsTbl.episodeDetailsTbl.episodeId,"+
							" b.masterBedTbl.bedName,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,"+
							" b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc,t.turnAroundConsTbl.episodeDetailsTbl.generatedDate,t.turnAroundConsTbl.tatId,t.turnAroundConsTbl.patientDetailsTbl.masterTitleTbl.titleDesc,t.turnAroundConsTbl.episodeDetailsTbl.masterDepartmentTbl.deptId," +
							" t.turnAroundConsTbl.episodeDetailsTbl.status from PatientAccessTbl t,BookBedTbl b "+
							" where t.turnAroundConsTbl.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.cancelFlag=0 and t.turnAroundConsTbl.patientDetailsTbl.patientId like 'CH%' and "+
							" t.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('ipd','dac') "; 
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(t.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			queryBuf.append(" order by t.generatedTime desc ");
			
			String query					=	queryBuf.toString();
			String hql1	= "select count(t.patientAccessId) from PatientAccessTbl t,BookBedTbl b "+
					"where t.turnAroundConsTbl.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and "+
					"t.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.turnAroundConsTbl.episodeDetailsTbl.episodeType in ('ipd','dac') "; 
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(t.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDWorkListVO();
				Integer departIdOfEncounter	=	0;
				if(obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj[3]!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(obj[3].toString())));
					if(obj[12]!=null){
						departIdOfEncounter	=	Integer.parseInt(obj[12].toString());
					}
					if(deptArr1.contains(departIdOfEncounter.toString())){
						workVo.setDob(str);
					}else{
						String[] splited = str.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							workVo.setDob(splited[0]+" "+splited[1]);
						}else {
							workVo.setDob("0 Yrs");
						}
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
					workVo.setTatId(Integer.parseInt(obj[10].toString()));
				}
				if(obj[11]!=null){
					workVo.setTitle(obj[11].toString());
				}
				if(obj[13]!=null){
					workVo.setStatus(obj[13].toString());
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
	
	public EntityWithPageCount searchEmgDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 	= 	null;
		ArrayList finalList			=	null;
		String deptArr1	= "1282,1278,1010,1011,1012";
		int size	=	0;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1=new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String hql	= "select t.patientDetailsTbl.patientId,t.patientDetailsTbl.firstName,t.patientDetailsTbl.lastName,t.patientDetailsTbl.dob,t.episodeDetailsTbl.episodeId,"+
							"b.masterBedTbl.bedName,b.masterRateTypeTbl.priorityZone,"+
							"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,t.patientDetailsTbl.masterGenderTbl.genderDesc,t.episodeDetailsTbl.generatedDate,t.tatId,t.patientDetailsTbl.masterTitleTbl.titleDesc,b.turnAroundNurseTbl.status,t.empDetailsTbl.employeeId, " +
							"t.episodeDetailsTbl.empDetailsTbl.employeeId ,t.episodeDetailsTbl.masterDepartmentTbl.deptId from TurnAroundConsTbl t,BookBedTbl b "+
							"where t.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.cancelFlag=0 and t.episodeDetailsTbl.status='open' and "+
							"t.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.episodeDetailsTbl.episodeType='emg' and t.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from DischargeCheckListTbl)"; 
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.masterRateTypeTbl.priorityZone) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by t.episodeDetailsTbl.generatedDate "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by t.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by t.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by t.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by b.masterRateTypeTbl.priorityZone "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by b.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by b.masterBedTbl.bedName "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by t.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
			}
			String query					=	queryBuf.toString();
			String hql1	= "select count(t.tatId) from TurnAroundConsTbl t,BookBedTbl b "+
					"where t.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and t.episodeDetailsTbl.status='open' and "+
					"t.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.episodeDetailsTbl.episodeType='emg' and t.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from DischargeCheckListTbl)"; 
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(b.masterRateTypeTbl.priorityZone) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				workVo						=	new IPDWorkListVO();
				Integer	departIdOfEncounter	=	0;
				if(obj[0]!=null){
					workVo.setPatientId(obj[0].toString());
				}
				if(obj[1]!=null){
					workVo.setFirstName(obj[1].toString());
				}
				if(obj[2]!=null){
					workVo.setLastName(obj[2].toString());
				}
				if(obj[3]!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(obj[3].toString())));
					if(obj[15]!=null){
						departIdOfEncounter	=	Integer.parseInt(obj[15].toString());
					}
					if(deptArr1.contains(departIdOfEncounter.toString())){
						workVo.setDob(str);
					}else{
						String[] splited = str.split("\\s+");//Split the string by spaces
						if(splited.length>=2){
							workVo.setDob(splited[0]+" "+splited[1]);
						}else {
							workVo.setDob("0 Yrs");
						}
					}	
				}
				if(obj[4]!=null){
					workVo.setEpisodeId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setBedName(obj[5].toString());
				}
				if(obj[6]!=null){
					if(obj[6].toString().equalsIgnoreCase("R")){
						workVo.setPriorityZone("Red");
					}else if(obj[6].toString().equalsIgnoreCase("Y")){
						workVo.setPriorityZone("Yellow");
					}else if(obj[6].toString().equalsIgnoreCase("G")){
						workVo.setPriorityZone("Green");
					}
				}
				if(obj[7]!=null){
					workVo.setRoomName(obj[7].toString());
				}
				if(obj[8]!=null){
					workVo.setGender(obj[8].toString());
				}
				if(obj[9]!=null){
					workVo.setGeneratedDate(sdf2.format(sdf.parse(obj[9].toString())));
				}
				if(obj[10]!=null){
					workVo.setTatId(Integer.parseInt(obj[10].toString()));
				}
				if(obj[11]!=null){
					workVo.setTitle(obj[11].toString());
				}
				if(obj[12]!=null){
					workVo.setTatStatus(obj[12].toString());
				}				
				if(obj[13]!=null && obj[14]!=null){	
					if(obj[13].toString().equalsIgnoreCase(obj[14].toString())){
						workVo.setDocFlag(false);
					}else{
						workVo.setDocFlag(true);
					}
				}
				if(obj[13]!=null && obj[14]!=null){	
					if(obj[13].toString().equalsIgnoreCase(obj[14].toString())){
						workVo.setDocFlag(false);
					}else{
						workVo.setDocFlag(true);
						long rCount = util.IsDoctorIdentifiedReferalPatient(obj[10].toString());
						if(rCount>0){
							workVo.setGreenFlag(true);
						}else{
							workVo.setGreenFlag(false);
						}
					}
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
	
	public EntityWithPageCount searchRecentEmgDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 	= 	null;
		ArrayList finalList			=	null;
		int size	=	0;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1=new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		String deptArr1	= "1282,1278,1010,1011,1012";
		try{
			session.beginTransaction();
			String hql	= "select t.turnAroundConsTbl.patientDetailsTbl.patientId,t.turnAroundConsTbl.patientDetailsTbl.firstName,t.turnAroundConsTbl.patientDetailsTbl.lastName,t.turnAroundConsTbl.patientDetailsTbl.dob,t.turnAroundConsTbl.episodeDetailsTbl.episodeId,"+
							"b.masterBedTbl.bedName,b.masterRateTypeTbl.priorityZone,"+
							"b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc,t.turnAroundConsTbl.episodeDetailsTbl.generatedDate,t.turnAroundConsTbl.tatId,t.turnAroundConsTbl.patientDetailsTbl.masterTitleTbl.titleDesc,b.turnAroundNurseTbl.status,t.turnAroundConsTbl.episodeDetailsTbl.masterDepartmentTbl.deptId,t.turnAroundConsTbl.episodeDetailsTbl.status from PatientAccessTbl t,BookBedTbl b "+
							"where t.turnAroundConsTbl.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and b.cancelFlag=0 and t.turnAroundConsTbl.patientDetailsTbl.patientId like 'CH%' and "+
							"t.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.turnAroundConsTbl.episodeDetailsTbl.episodeType='emg' "; 
			StringBuffer queryBuf  				= 	new StringBuffer(hql);
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.masterRateTypeTbl.priorityZone) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			queryBuf.append(" order by t.generatedTime desc ");
			
			String query					=	queryBuf.toString();
			String hql1	= "select count(t.patientAccessId) from PatientAccessTbl t,BookBedTbl b "+
					"where t.turnAroundConsTbl.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and "+
					"t.userProfilesTbl.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and t.turnAroundConsTbl.episodeDetailsTbl.episodeType='emg' "; 
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(b.masterRateTypeTbl.priorityZone) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(b.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(t.turnAroundConsTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(t.turnAroundConsTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			Iterator it						=	screeningList.iterator();
			finalList						=	new ArrayList();
			IPDWorkListVO workVo			=	null;
			while(it.hasNext()){
				Object[] obj				=	(Object[])it.next();
				Integer departIdOfEncounter	=	0;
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
				if(obj[3]!=null){
					String str = util.convertDatetoAge(sdf1.format(sdf.parse(obj[3].toString())));
					if(obj[13]!=null){
						departIdOfEncounter	=	Integer.parseInt(obj[13].toString());
					}
					if(deptArr1.contains(departIdOfEncounter.toString())){
						workVo.setDob(str);
					}else{
						String[] splited = str.split("\\s+");//Split the string by spaces
						if(splited.length>=2){
							workVo.setDob(splited[0]+" "+splited[1]);
						}else {
							workVo.setDob("0 Yrs");
						}
					}	
				}
				if(obj[4]!=null){
					workVo.setEpisodeId(obj[4].toString());
				}
				if(obj[5]!=null){
					workVo.setBedName(obj[5].toString());
				}
				if(obj[6]!=null){
					if(obj[6].toString().equalsIgnoreCase("R")){
						workVo.setPriorityZone("Red");
					}else if(obj[6].toString().equalsIgnoreCase("Y")){
						workVo.setPriorityZone("Yellow");
					}else if(obj[6].toString().equalsIgnoreCase("G")){
						workVo.setPriorityZone("Green");
					}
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
					workVo.setTatId(Integer.parseInt(obj[10].toString()));
				}
				if(obj[11]!=null){
					workVo.setTitle(obj[11].toString());
				}
				if(obj[12]!=null){
					workVo.setTatStatus(obj[12].toString());
				}
				if(obj[14]!=null){
					workVo.setStatus(obj[14].toString());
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
	
	public ArrayList getServiceResults(String patientId){
		ArrayList list						=	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> serList	=	session.createQuery("from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patientId+"' and masterServiceMaterialGroupTbl.serviceMaterialGroupId in (1002,1004)").list();
			for(EpisodeServiceRenderedTbl ep:serList){
				
				list.add(ep);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public ArrayList getProceduresList(String patientId){
		ArrayList<EpisodeServiceRenderedTbl> list			=	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl where patientDetailsTbl.patientId='"+patientId+"' and masterServiceMaterialGroupTbl.serviceMaterialGroupId in (1011,1012)").list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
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
	/**
	 * @author Sandeep
	 * getting BookBed Details
	 * @param bean
	 * @return
	 */
	public BookBedTbl getBookBedDetails(PatientDetailsTbl bean) {
		BookBedTbl bedbean = new BookBedTbl();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bedbean					=	(BookBedTbl)session.createQuery("FROM BookBedTbl bd WHERE bd.patientDetailsTbl.patientId='"+bean.getPatientId()+"'and bd.episodeDetailsTbl.status='open'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return bedbean;
	}
	
	public ArrayList getDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			Date date				=	new Date(System.currentTimeMillis());
			String query      		= 	"select e.episodeType,(select concat(masterTitleTbl.titleDesc,concat(' ',concat(firstName,concat(' ',lastName)))) from EmpDetailsTbl where employeeId=e.empDetailsTbl.employeeId),"
					+ "count(e.episodeId),e.episodeType,e.empDetailsTbl.employeeId from EpisodeDetailsTbl e where e.episodeId not in(select b.episodeDetailsTbl.episodeId from BookBedTbl b,EpisodeDetailsTbl c where c.episodeId=b.episodeDetailsTbl.episodeId and  b.cancelFlag='1') and e.episodeId not in (select eps.episodeDetailsTbl.episodeId from EpisodeServiceRenderedTbl eps where eps.deleteFlag='0' and (eps.msMatServiceHeaderSpTbl.materialDesc like '%DOCTOR FEES%' or eps.msMatServiceHeaderSpTbl.materialDesc like '%CONSULTATION FEES%' or eps.msMatServiceHeaderSpTbl.materialDesc like '%PATIENT ROOMS%'))   and  "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' group by  e.episodeType,e.empDetailsTbl.employeeId";
			Query queryObject   	= 	session.createQuery(query);		
			list                    =   (ArrayList)queryObject.list();			
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public long getIPReferralEpisodeCount() {
		long count=0l;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			Date date				=	new Date(System.currentTimeMillis());
			Long liCount            =   (Long)session.createQuery("select count(e.episodeDetailsTbl.episodeId) from DocCrossReferralTbl e where "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"' and e.episodeDetailsTbl.episodeType in ('ipd','dac','emg') ").uniqueResult();
			if(liCount!=null){
				count=liCount;
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return count;
	}
	
	public long getOPReferralEpisodeCount() {
		long count=0l;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			Date date				=	new Date(System.currentTimeMillis());
			Long liCount            =   (Long)session.createQuery("select count(d.docCrossReferralId) from DocCrossReferralTbl d,TurnAroundConsTbl e where d.empDetailsTblByToDoctor.employeeId=e.empDetailsTbl.employeeId and d.episodeDetailsTbl.episodeId=e.episodeDetailsTbl.episodeId and "+util.getDateFunction()+"(d.generatedDate)='"+sdf.format(date)+"' and d.episodeDetailsTbl.episodeType in ('opd','hlck','proc')  and e.episodeServiceRenderedTbl.paymentFlag=1").uniqueResult();
			if(liCount!=null){
				count=liCount;
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return count;
	}
	
	/**
	 * getting serviceRenderedId 
	 * @param patientId,episodeId
	 * @return
	 */
	public ArrayList checkConsultingService(String pat ,String epId) {
		ArrayList	list	=	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery(" select serviceRenderedId FROM EpisodeServiceRenderedTbl ed WHERE ed.patientDetailsTbl.patientId='"+pat+"' AND ed.episodeDetailsTbl.episodeId='"+epId+"' and ed.episodeDetailsTbl.status='open' and ed.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public EntityWithPageCount searchFutureAppointment(Date fromDate,Date toDate,int deptId,int docId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		Date date 						=	new Date(System.currentTimeMillis());
		List<Object[]> screeningList 	= 	null;
		boolean firstClause 		= 	true;
		boolean countClause 		= 	true;
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  				= 	new StringBuffer("select SHEDULING_ID, PATIENT_ID, PATIENT_NAME, MOBILE, SHEDULING_DATE, FROM_TIME, TO_TIME, DOCTOR_NAME, SPECIALITY_NAME, GENERATED_DATE, GENERATED_BY from table(FUN_APONT_SERCH()) ");
			queryBuf.append(" tab (sheduling_id ,PATIENT_ID ,PATIENT_NAME ,MOBILE ,sheduling_date ,from_time, to_time ,doctor_name,speciality_name ,generated_by,generated_date ,doct_id,dept_id ) ");
			if(deptId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("dept_id="+deptId+"");
				firstClause = false;
			}
			if(docId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("doct_id="+docId+"");
				firstClause = false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("SHEDULING_DATE >= '"+sdf.format(fromDate)+"' and SHEDULING_DATE < '"+sdf.format(tDate)+"'");
				firstClause = false;
			}else{
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" SHEDULING_DATE >= '"+sdf.format(date)+"' ");
				firstClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ( (UPPER(SHEDULING_ID) like '%"+searchString+"%') or (UPPER(PATIENT_ID) like '%"+searchString+"%') or   (UPPER(PATIENT_NAME) like '%"+searchString+"%') or  (UPPER(DOCTOR_NAME) like '%"+searchString+"%')  or (UPPER(speciality_name) like '%"+searchString+"%') or (UPPER(generated_by) like '%"+searchString+"%') or (UPPER(MOBILE) like '%"+searchString+"%')  ) ");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by SHEDULING_ID "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by PATIENT_ID "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by PATIENT_NAME "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by MOBILE "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by SHEDULING_DATE "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by FROM_TIME "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by TO_TIME "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by DOCTOR_NAME "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by SPECIALITY_NAME "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by GENERATED_DATE "+sortDirection+"");
					break;	
				case 10:
					queryBuf.append(" order by GENERATED_BY "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(SHEDULING_ID) from table(FUN_APONT_SERCH())");
			//Added extra for Informix database
			queryBuf1.append(" tab (sheduling_id ,PATIENT_ID ,PATIENT_NAME ,MOBILE ,sheduling_date ,from_time, to_time ,doctor_name,speciality_name ,generated_by,generated_date ,doct_id,dept_id )");
			if(deptId!=0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("dept_id="+deptId+"");
				countClause = false;
			}
			if(docId!=0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("doct_id="+docId+"");
				countClause = false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("SHEDULING_DATE >= '"+sdf.format(fromDate)+"' and SHEDULING_DATE < '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" SHEDULING_DATE >= '"+sdf.format(date)+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" ( (UPPER(SHEDULING_ID) like '%"+searchString+"%') or (UPPER(PATIENT_ID) like '%"+searchString+"%') or   (UPPER(PATIENT_NAME) like '%"+searchString+"%') or  (UPPER(DOCTOR_NAME) like '%"+searchString+"%')  or (UPPER(speciality_name) like '%"+searchString+"%') or (UPPER(generated_by) like '%"+searchString+"%') or (UPPER(MOBILE) like '%"+searchString+"%')  ) ");
				countClause = false;
			}
			
			Query query = session.createSQLQuery(queryBuf1.toString());
			BigDecimal listSize = (BigDecimal)query.uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createSQLQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
			
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public boolean confirmService(int serId){
		boolean flag=false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=1 where serviceRenderedId="+serId+"").executeUpdate();
			flag=true;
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
	
	public String getOtDetails(String episodeId){
		String status="";
		String otStatus = "";
		String otAction = "";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			List otDetails =	session.createQuery("select status,action from OtWorklistTbl where otShedulingTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and (UPPER(otShedulingTbl.status) !='CANCEL' and "+util.getDateFunction()+"(otShedulingTbl.operationDate)='"+util.getCurrentServerDate()+"')").list();
			session.getTransaction().commit();
			if(otDetails!=null && otDetails.size()>0){
				Iterator itr = otDetails.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[])itr.next();
					
					if(obj.length>=1 && obj[0]!=null){
						otStatus = obj[0].toString();
					}else{
						otStatus = "";
					}
					if(obj.length>=2 && obj[1]!=null){
						otAction = obj[1].toString();
					}else{
						otAction = "";
					}
					if(otStatus.equalsIgnoreCase("Check Out/Document Complete")){
						status = otAction;
						break;
					}
				}
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return status;
	}
	
	/**
	 * @return
	 */
	public EntityWithPageCount searchOrderList(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count){
		List<EpisodeDetailsTbl> screeningList 		= 	null;
		int	size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer("from EpisodeServiceRenderedTbl e where "+util.getDateFunction()+"(e.generatedDate) = :currentServerDate and e.episodeDetailsTbl.status='open' and e.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId=29 and e.deleteFlag!=0");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
			}
			
			String query						=	queryBuf.toString();
			StringBuffer queryBuf1  			= 	new StringBuffer("select count(e.serviceRenderedId) from EpisodeServiceRenderedTbl e where  "+util.getDateFunction()+"(e.generatedDate) = :currentServerDate and e.episodeDetailsTbl.status='open' and e.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId=29 and e.deleteFlag!=0");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and  ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeType) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
			}
			Query	query1	=	session.createQuery(queryBuf1.toString());
			query1.setDate("currentServerDate", new Date(System.currentTimeMillis()));
			Long listSize	=	(Long)query1.uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			qry.setDate("currentServerDate", new Date(System.currentTimeMillis()));//named parameter for current date
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, size);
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
			//session.flush();
			session.save(bean);
			session.getTransaction().commit();
			//session.flush();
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
	
	public ArrayList getCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_pat_reg())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public ArrayList getIpCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_admi_rpt())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getdisCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_disch_rpt())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getbedCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_bed_occu_rpt())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getOpcCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_op_coll_rpt())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getIpcCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_ip_coll_rpt())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getPharmacyCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_phar_coll_rpt1())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getDoctorwiseCeoDashBoardValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select c.dept_id,c.department_desc,count(b.first_name||' '||b.last_name) from emp_details_tbl b,master_department_tbl c where b.dept_id=c.dept_id and c.department_code like 'SPE%' group by c.dept_id,c.department_desc;");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList<Object[]> getMonthlyCeoDashBoardValues(Date fromDate, Date toDate) {
		ArrayList<Object[]> list     	= 	new ArrayList<Object[]>();	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			}
			SQLQuery query			=	session.createSQLQuery("select e.fun_name,e.cust_name,sum(e.cus_cnt_amt) from ceo_dashboard_tbl e where e.generated_date between '"+S1+"' and '"+S2+"'  group by e.fun_name ,e.cust_name ");// this table does not contain current date
			list                    =   (ArrayList<Object[]>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public ArrayList getBedArrivalCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(Ceo_dash_board_cnt())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getIpArrivalCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(Ceo_dash_board_gen_arrive_cnt())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getOpArrivalCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table (Ceo_dash_board_gen_cons_tat_cnt())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}


	
	// *** Added getAtidhiCollectionsValues by Sunayana Mehar ***
	
	public ArrayList getAtidhiCollectionsValues() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			    =	session.createSQLQuery("select * from table(fun_ceo_atithi_coll_rpt())");
			list                        =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
		
	
	// ***  Added getMedicalDiscahrgeCount by Sunayana Mehar ***
	public ArrayList getMedicalDischargeCount() {
		ArrayList list     =  new ArrayList();
		Session session    =  HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
		    SQLQuery query               =  session.createSQLQuery("select * from table (fun_ceo_dash_board_medical_discharge_cnt())");
		    list       = (ArrayList)query.list();
		    session.getTransaction().commit();
		}catch (Exception e) {
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
			return list;
		}

	}
	// ***  Added getSurgeryCount by Sunayana Mehar ***
	
	public ArrayList getSurgeryCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(fun_ceo_surgery_coll_rpt())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	} 
	
	// ***  Added getDischargeTypeCount by Sunayana Mehar ***
	
	public ArrayList getDischargeTypeCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(fun_ceo_discharge_Type())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	

	// ***  Added getBloodBankCount by Sunayana Mehar ***
	
	public ArrayList getBloodBankCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(Discard_blood_count())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	// ***  Added getRegistrationCategoryCount by Sunayana Mehar ***
	
	public ArrayList getRegistrationCategoryCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(patient_catagory_count())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	
 // ***  Added getDeptRevenueCount by Sunayana Mehar ***

	public ArrayList getDeptRevenueCount() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(Dept_Count_Revenue())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	//*** Added for getCeoDashBoardTimeValues By Sunayana Mehar ***
	
	public ArrayList<Object[]> getCeoDashBoardTimeValues(Date fromDate, Date toDate) {
		ArrayList<Object[]> list     	= 	new ArrayList<Object[]>();	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			}
			SQLQuery query			        =	session.createSQLQuery("select e.patient_id,e.pat_count,e.time_diff,e.time_interval,e.fun_name from ceo_dashboard_time_diff_tbl e where e.generated_date between '"+S1+"' and '"+S2+"'  group by e.patient_id,e.pat_count,e.time_diff,e.time_interval,e.fun_name");// this table does not contain current date");
			list                    =   (ArrayList<Object[]>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}//*** End of Sunayana Mehar *** 
	//added from BIACH by venky
	public ArrayList getPharmRevenue() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
        try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(fun_ceo_pharmacy_value())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	//added from BIACH by venky
	public ArrayList getPharmRevenueExpired(Integer days) {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Integer n=24;
			if(n!=null){
				SQLQuery query			        =	session.createSQLQuery("select * from table(fun_ceo_phar_expiry_value('"+days+"'))");
				list                    =   (ArrayList)query.list();
				session.getTransaction().commit();
			}}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	//added from BIACH by venky
	
	public ArrayList getRTCollection() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			=	session.createSQLQuery("select * from table(fun_ceo_rt_coll_rpt())");		
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	public ArrayList getTatCollection() {
		ArrayList list     			= 	new ArrayList();		
		Session session 	        = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SQLQuery query			        =	session.createSQLQuery("select * from table(fun_ceo_tat_report())");
			list                    =   (ArrayList)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	//added by sagar
	public EntityWithPageCount searchPRAWL1(UserProfilesTbl user,int deptId,int docId,int medicalDisciplineId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		Date date 									=	new Date(serverTime);
		List<TurnAroundConsTbl> screeningList 		= 	null;
		int		size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer(" from TurnAroundConsTbl e " +
					 													 " where  e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  " +
																		 " and e.episodeServiceRenderedTbl.deleteFlag=1 and  e.episodeServiceRenderedTbl.paymentFlag=1 and " +
																		 "(((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or" +
																		 " ((e.episodeDetailsTbl.episodeType in ('opd'))) or" +
																		 " ((e.episodeDetailsTbl.episodeType in ('hlck'))) or ((e.episodeDetailsTbl.episodeType in ('tc'))))");
			
			if(deptId!=0){
				queryBuf.append(" and e.empDetailsTbl.masterDepartmentTblByDeptId.deptId="+deptId+" ");
			}
			if(docId!=0){
				queryBuf.append("and e.empDetailsTbl.employeeId="+docId+"");
				
			}
			if(patientId!="" && patientId!=null){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"' ");
			}
			if(medicalDisciplineId!=0){
				queryBuf.append(" and e.medicalDisciplineId.medicalDisciplineId="+medicalDisciplineId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or  (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')   or  (UPPER(e.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%')  or  (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
		//	queryBuf.append(" order by e.episodeDetailsTbl.generatedTime desc ");
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.tokenNo "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.status "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.generatedTime "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.episodeDetailsTbl.generatedTime desc");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.tatId) from TurnAroundConsTbl e " +
					" where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open'  " +
					" and e.episodeServiceRenderedTbl.deleteFlag=1 and  e.episodeServiceRenderedTbl.paymentFlag=1 and " +
					" (((e.episodeDetailsTbl.episodeType in ('proc') and "+util.getDateFunction()+"(e.generatedDate)='"+sdf.format(date)+"')) or" +
					" ((e.episodeDetailsTbl.episodeType in ('opd'))) or" +
						" ((e.episodeDetailsTbl.episodeType in ('hlck'))) or ((e.episodeDetailsTbl.episodeType in ('tc')))) ");
			if(deptId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.empDetailsTbl.masterDepartmentTblByDeptId.deptId="+deptId+"");
			}
			if(docId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.empDetailsTbl.employeeId="+docId+"");
				
			}
			if(patientId!="" && patientId!=null){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.patientDetailsTbl.patientId='"+patientId+"' ");
			}
			if(medicalDisciplineId!=0){
				queryBuf1.append(" and ");
				queryBuf1.append(" e.medicalDisciplineId.medicalDisciplineId="+medicalDisciplineId+" ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%')  or  (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%')  or  (UPPER(e.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%')  or  (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query							=	queryBuf.toString();
			Query qry = null;
			if(pageSize >= 10) {
			qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			}else if(pageSize == -1){
				qry = session.createQuery(query).setMaxResults(size);
				 qry.setFirstResult(size * (pageNo.intValue() - 1));
			}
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
	public EntityWithPageCount searchPATCLEARWL(UserProfilesTbl user,int deptId,int docId, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<TurnAroundConsTbl> screeningList 		= 	null;
		int		size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  					= 	new StringBuffer(" from TurnAroundConsTbl e " +
					 													 " where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open' and e.action not in ('Consultation in progress','Check out') " +
																		 " and e.episodeServiceRenderedTbl.deleteFlag=1 and  " +
																		 " (e.episodeDetailsTbl.episodeType in ('proc','opd','hlck') and e.episodeServiceRenderedTbl.paymentFlag=1 )  and e.generatedDate = '"+util.getCurrentServerDate()+"' " ); 
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') )");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.getPatientDetailsTbl().getMobile() "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.episodeServiceRenderedTbl.episodeDetailsTbl.generatedTime desc");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.tatId) from TurnAroundConsTbl e " +
					" where e.episodeServiceRenderedTbl.episodeDetailsTbl.status='open' and e.action not in ('Consultation in progress','Check out') " +
					" and e.episodeServiceRenderedTbl.deleteFlag=1 and  " +
					" (e.episodeDetailsTbl.episodeType in ('proc','opd','hlck')  and e.episodeServiceRenderedTbl.paymentFlag=1 ) and e.generatedDate = '"+util.getCurrentServerDate()+"' " );
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+searchString+"%') )");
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
	public EntityWithPageCount searchRtdDWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String unit) {
		List<TurnAroundConsTbl> screeningList 	= 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			StringBuffer queryBuf  					= 	new StringBuffer(" from TurnAroundConsTbl e " +
					 " where e.episodeDetailsTbl.status='open'  and e.episodeDetailsTbl.episodeType in ('rtd')" +
					 " and e.episodeServiceRenderedTbl.deleteFlag=1");
			
			if(unit.equals("N")){
				queryBuf.append(" and ");
				queryBuf.append("e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" ");
				
			}
			if(unit.equals("Y")){
				queryBuf.append(" and ");
				queryBuf.append("e.empDetailsTbl.unit='"+user.getEmpDetailsTbl().getUnit()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.tokenNo,e.episodeDetailsTbl.generatedDate "+sortD1+"");
					break;
				case 2:
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.action "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.episodeDetailsTbl.status "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				default:	
					queryBuf.append(" order by e.tokenNo "+sortDirection+"");
					break;
			}
			String query					=	queryBuf.toString();
			
			pageSize = 100;
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<TurnAroundConsTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	public  boolean getCaptureFrom(String episodeId) {
		ArrayList list     			= 	new ArrayList();
		boolean flag 		= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list								=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.captureFrom='RTD Package Assignment' and e.deleteFlag=1").list();
			session.getTransaction().commit();
			if(list.size()>0){
			flag 				= 	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){
				 session.clear();session.close();
				 }
		}
		
		return flag;
	}	
	//added by varshini
	 public ArrayList getJimsDashBoardValues() {
	        this.log.info((Object)"--------: getDashBoardValues method Started :-------");
	        ArrayList list = new ArrayList();
	         Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	        try {
	            session.beginTransaction();
	             String query = "select masterMedicalDisciplineTbl.medicalDisciplineDesc,(select concat(masterTitleTbl.titleDesc,concat(' ',concat(firstName))) from EmpDetailsTbl where employeeId=e.empDetailsTbl.employeeId),count(tokenNo) from EpisodeDetailsTbl e where e.episodeType='opd' and  generatedDate=today group by  masterMedicalDisciplineTbl.medicalDisciplineId,empDetailsTbl.employeeId,masterMedicalDisciplineTbl.medicalDisciplineDesc having count(token_no) != 0 ";
	             Query queryObject = session.createQuery(query);
	            list = (ArrayList)queryObject.list();
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            System.out.print(e);
	            e.printStackTrace();
	        }finally{
				if(session.isOpen()){
					session.close();
				}
		    }
	        return list;
	    }
	 public ArrayList<EpisodeDetailsTbl> searchForJimsAdmin() {
	        ArrayList<EpisodeDetailsTbl> list = new ArrayList<EpisodeDetailsTbl>();
	        try {
	             long serverTime = System.currentTimeMillis();
	             Date date = new Date(serverTime);
	             Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	            session.beginTransaction();
	            list = (ArrayList<EpisodeDetailsTbl>)session.createQuery("from EpisodeDetailsTbl e where e.episodeType='opd'  and e.generatedDate='" + this.sdf.format(date) + "' order by e.empDetailsTbl.employeeId,e.tokenNo").list();
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	 public ArrayList getDoctorList() {
	        this.log.info((Object)"--------: getDoctorList method Started :-------");
	        ArrayList list = new ArrayList();
	        Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	        try {
	             
	            session.beginTransaction();
	             String query = "select empDetailsTbl.employeeId,empDetailsTbl.firstName from EpisodeDetailsTbl where episodeType='opd' and  generatedDate=today group by  empDetailsTbl.employeeId,empDetailsTbl.firstName having count(token_no) != 0";
	             Query queryObject = session.createQuery(query);
	            list = (ArrayList)queryObject.list();
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            System.out.print(e);
	            e.printStackTrace();
	        }finally{
				if(session.isOpen())
				{
					session.close();
				}
			}
	        return list;
	    }
	 public long getTotalCountByDoctor( long docId) {
	        this.log.info((Object)"--------: getTotalCountByDoctor method Started :-------");
	        long count = 0L;
	         ArrayList list = new ArrayList();
	         Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	        try {
	            
	            session.beginTransaction();
	             Long epCount = (Long)session.createQuery("select count(tokenNo) from EpisodeDetailsTbl where episodeType='opd' and empDetailsTbl.employeeId=" + docId + " and  generatedDate=today group by  empDetailsTbl.employeeId,empDetailsTbl.firstName having count(token_no) != 0 ").uniqueResult();
	            if (epCount != null) {
	                count = epCount;
	            }
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            System.out.print(e);
	            e.printStackTrace();
	        }finally{
				if(session.isOpen())
				{
					session.close();
				}
			}
	        return count;
	    }
	    
	    public long getCompletedCountByDoctor( long docId) {
	        this.log.info((Object)"--------: getTotalCountByDoctor method Started :-------");
	        long count = 0L;
	         ArrayList list = new ArrayList();
	         Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	        try {
	            
	            session.beginTransaction();
	             Long epCount = (Long)session.createQuery("select count(tokenNo) from EpisodeDetailsTbl where episodeType='opd' and clinicalFlag=0 and empDetailsTbl.employeeId=" + docId + " and  generatedDate=today ").uniqueResult();
	            if (epCount != null) {
	                count = epCount;
	            }
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            System.out.print(e);
	            e.printStackTrace();
	        }finally{
				if(session.isOpen())
				{
					session.close();
				}
			}
	        return count;
	    }
	    
	    public long getPendingCountByDoctor( long docId) {
	        this.log.info((Object)"--------: getTotalCountByDoctor method Started :-------");
	        long count = 0L;
	        Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
	        try {
	             
	            session.beginTransaction();
	             Long epCount = (Long)session.createQuery("select count(tokenNo) from EpisodeDetailsTbl where episodeType='opd' and clinicalFlag=1 and empDetailsTbl.employeeId=" + docId + " and generatedDate=today ").uniqueResult();
	            if (epCount != null) {
	                count = epCount;
	            }
	            session.getTransaction().commit();
	        }
	        catch (Exception e) {
	            System.out.print(e);
	            e.printStackTrace();
	        }finally{
				if(session.isOpen())
				{
					session.close();
				}
			}
	        return count;
	    }
	    public EntityWithPageCount searchTCWL(UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
			long serverTime 						=	System.currentTimeMillis(); // Get current server time.
			Date date 								=	new Date(serverTime);
			List<TurnAroundConsTbl> screeningList 	= 	null;
			int size	=	0;
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				StringBuffer queryBuf  				= 	new StringBuffer("from TurnAroundConsTbl e where e.status!='pending' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeType in ('tc') and e.episodeServiceRenderedTbl.paymentFlag=1");
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ((UPPER(to_char(e.tokenNo)) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.masterVisitTypeTbl.visitTypeDesc) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.masterCampLocationTbl.campDescription) like '%"+searchString+"%')  or (UPPER(e.episodeDetailsTbl.generatedBy) like '%"+searchString+"%'))");
				}
				switch(sortColumn) {
					case 0:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedTime "+sortDirection+"");
						break;
					case 1:
						queryBuf.append(" order by e.tatId "+sortDirection+"");
						break;	
					case 2:
						queryBuf.append(" order by e.tokenNo "+sortDirection+"");
						break;	
					case 3:
						queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
						break;	
					case 4:
						queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
						break;
					case 6:
						queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
						break;
					case 7:
						queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
						break;	
					case 8:
						queryBuf.append(" order by e.episodeDetailsTbl.masterVisitTypeTbl.visitTypeDesc "+sortDirection+"");
						break;
					case 9:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedDate "+sortDirection+"");
						break;
					case 10:
						queryBuf.append(" order by e.episodeDetailsTbl.masterCampLocationTbl.campDescription "+sortDirection+"");
						break;
					case 11:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedBy "+sortDirection+"");
						break;
					default:
						queryBuf.append(" order by e.episodeDetailsTbl.generatedTime asc");
				}
				String query					=	queryBuf.toString();
				StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.tatId) from TurnAroundConsTbl e where e.status!='pending' and e.episodeServiceRenderedTbl.deleteFlag=1 and e.empDetailsTbl.employeeId="+user.getEmpDetailsTbl().getEmployeeId()+" and  e.episodeDetailsTbl.status='open' and e.episodeDetailsTbl.episodeType in ('tc') and e.episodeServiceRenderedTbl.paymentFlag=1");
				
				if(searchString!=null && !searchString.equals("")){
					queryBuf1.append(" and ");
					queryBuf1.append(" ((UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.masterCampLocationTbl.campDescription) like '%"+searchString+"%'))");
				}
				Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
				if(listSize!=null){
					size	=	listSize.intValue();
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<TurnAroundConsTbl>) qry.list();
				session.getTransaction().commit();
			}catch(Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return new EntityWithPageCount(screeningList, size);
		}
}