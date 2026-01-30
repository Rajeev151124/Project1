package com.cgsl.neura.finance;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.RtdPackageHdrTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class RTDPackagePatAssignDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(RTDPackagePatAssignDAO.class);
	Utility	util						=	Utility.getInstance();
	
	
	/**
	 * @param bean
	 * @return list
	 */
	public ArrayList<RtdPackageHdrPatientTbl> checkRTDPackagePatientDetails(RtdPackageHdrPatientTbl bean) {
		
		ArrayList<RtdPackageHdrPatientTbl> list= 	new ArrayList<RtdPackageHdrPatientTbl>();
		Session session				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				queryBuf.append("from RtdPackageHdrPatientTbl p  where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and  p.rtdPackageHdrCustTbl.rtdPackageHdrCustId='"+bean.getRtdPackageHdrCustTbl().getRtdPackageHdrCustId()+"' and p.cancelPackageFlag=0");
				list					=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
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
		return list;	
	}
	
	
	public ArrayList checkServiceOrder(RtdPackageHdrPatientTbl bean,String serviceId) {
		
		ArrayList list					= 	new ArrayList();
		Session session				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and e.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.deleteFlag=1 and e.serviceAvail=0").list();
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
		return list;	
	}
	
	/**
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return EntityWithPageCount
	 */
	public EntityWithPageCount searchRTDPackage(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<RtdPackageHdrTbl> screeningList = 	null;
		List<RtdPackageHdrTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from RtdPackageHdrTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')  or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");	
					break;
				case 2:
					queryBuf.append(" order by e.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize	=	session.createQuery(query).list();
			Query qry 			= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 		= 	(List<RtdPackageHdrTbl>) qry.list();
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
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	/**
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return EntityWithPageCount
	 */
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<RtdPackageHdrPatientTbl> screeningList 		= 	null;
		int size											=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from RtdPackageHdrPatientTbl e where e.episodeDetailsTbl.status='open'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.rtdPackageHdrCustTbl.rtdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') ");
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
					queryBuf.append(" order by e.rtdPackageHdrCustTbl.rtdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.rtdPackageHdrPatientId) from RtdPackageHdrPatientTbl e  where e.episodeDetailsTbl.status='open'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append( " and ");
				queryBuf1.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.rtdPackageHdrCustTbl.rtdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')  ");
			}
			String query				=	queryBuf.toString();
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry 					= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 				= 	(List<RtdPackageHdrPatientTbl>) qry.list();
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
	
	/**
	 * @param ipdPacHdrId
	 * @param condition
	 * @return
	 */
	public ArrayList getBillHeadAndSubHeaddetails(String ipdPacHdrId,String condition){
		
		ArrayList list					=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(condition.equalsIgnoreCase("billHeads")){
				list					=	(ArrayList)session.createQuery("from RtdPacBillHeadsTbl where rtdPackageHdrTbl.rtdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from RtdPacBillHeadsTbl where rtdPackageHdrTbl.rtdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
			}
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
		return list;
	}
	
	/**
	 * @param ipdPacHdrId
	 * @param condition
	 * @return
	 */
	public ArrayList getBillHeadAndSubHeaddetailsForPayerRate(String ipdPackageHdrCustId,String condition){
		
		ArrayList list					=	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(condition.equalsIgnoreCase("billHeads")){
				list					=	(ArrayList)session.createQuery("from RtdPacBillHeadsPatTbl where rtdPackageHdrPatientTbl.rtdPackageHdrPatientId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from RtdPacBillHeadsPatTbl where rtdPackageHdrPatientTbl.rtdPackageHdrPatientId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
			}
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
		return list;
	}
	
	public boolean deleteDiscountAntPaymentApportionmentItems(String episodeId){
		
		boolean flag=false;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<DiscountServiceDetailsTbl> list=session.createQuery("from DiscountServiceDetailsTbl where discountHeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			for(DiscountServiceDetailsTbl d:list){
				session.createQuery("delete DiscountServiceDetailsTbl where id="+d.getId()+"").executeUpdate();
			}
			session.createQuery("update EpisodeServiceRenderedTbl set discountFlag=0,discountHeaderTbl.discountId=null where episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			session.createQuery("delete DiscountHeaderTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			session.createQuery("delete PatientPaymentApportionmentTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate();
			flag=true;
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
		return flag;
	}
	
	public boolean deleteServiceFromEpisodeService(RtdPackageHdrPatientTbl rtdPack) {
		
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> list=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+rtdPack.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1").list();
			for(EpisodeServiceRenderedTbl ep:list){
				session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=0,deleteFlag=0,confirmedQty=0 where serviceRenderedId="+ep.getServiceRenderedId()+"").executeUpdate();
			}
			List<EpisodeServiceRenderedTbl> list1=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and confirmedQty=0 and captureFrom LIKE 'RTD Package Assignment% ' and deleteFlag=1").list();
			for(EpisodeServiceRenderedTbl ep:list1){
				session.createQuery("update EpisodeServiceRenderedTbl set serviceAvail=0,deleteFlag=0,confirmedQty=0 where serviceRenderedId="+ep.getServiceRenderedId()+"").executeUpdate();
			}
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
		return flag;
	}
	
	public ArrayList getServiceList(Long HeaderId){
		
		ArrayList list = null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from RtdPacServicePackageTbl r where r.rtdPackageHdrTbl.rtdPackageHdrId='"+HeaderId+"'";
			list = (ArrayList)session.createQuery(query).list();		session.getTransaction().commit();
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
		return list;
	}
	
	
	
	
	
}
