package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.IpdPackageHdrTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author Anil Kumar
 *
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class IPDPackagePatAssignDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(IPDPackagePatAssignDAO.class);
	Utility	util						=	Utility.getInstance();
	
	
	/**
	 * @param bean
	 * @return list
	 */
	public boolean checkIPDPackagePatientDetails(IpdPackageHdrPatientTbl bean) {
		
		SimpleDateFormat sdf 			=	new SimpleDateFormat(util.getDateFormat());
		Session session				=	HibernateUtil.getSessionFactory().openSession();
		boolean flag = true;
		try {
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				queryBuf.append("select count(ipdPackageHdrPatientId) from IpdPackageHdrPatientTbl p  where p.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and  p.cancelPackageFlag=0 ");
				if(bean.getValidityFrom()!=null && !bean.getValidityFrom().equals("")){
					queryBuf.append(" and (p.validityFrom between '"+sdf.format(bean.getValidityFrom())+"' and '"+sdf.format(bean.getValidityTo())+"'");
				}if(bean.getValidityTo()!=null && !bean.getValidityTo().equals("")){
					queryBuf.append(" or p.validityTo between '"+sdf.format(bean.getValidityFrom())+"' and '"+sdf.format(bean.getValidityTo())+"')");
				}
				Long count = (Long)session.createQuery(queryBuf.toString()).uniqueResult();
				if(count!=null && count>0){
					flag = false;
				}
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
	
	
	public ArrayList checkServiceOrder(IpdPackageHdrPatientTbl bean,String serviceId) {
		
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
	public EntityWithPageCount searchIPDPackage(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<IpdPackageHdrTbl> screeningList = 	null;
		List<IpdPackageHdrTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from IpdPackageHdrTbl e ");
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
			screeningList 		= 	(List<IpdPackageHdrTbl>) qry.list();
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
		
		List<IpdPackageHdrPatientTbl> screeningList 		= 	null;
		int size											=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from IpdPackageHdrPatientTbl e where e.episodeDetailsTbl.status='open'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.ipdPackageHdrCustTbl.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') ");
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
					queryBuf.append(" order by e.ipdPackageHdrCustTbl.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.ipdPackageHdrPatientId) from IpdPackageHdrPatientTbl e  where e.episodeDetailsTbl.status='open'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append( " and ");
				queryBuf1.append(" (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.ipdPackageHdrCustTbl.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%')  ");
			}
			String query				=	queryBuf.toString();
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry 					= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 				= 	(List<IpdPackageHdrPatientTbl>) qry.list();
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
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsTbl where ipdPackageHdrTbl.ipdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsTbl where ipdPackageHdrTbl.ipdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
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
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsPatTbl where ipdPackageHdrPatientTbl.ipdPackageHdrPatientId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsPatTbl where ipdPackageHdrPatientTbl.ipdPackageHdrPatientId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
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
	
	public boolean deleteServiceFromEpisodeService(IpdPackageHdrPatientTbl ipdPack) {
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> list=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId='"+ipdPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1").list();
			for(EpisodeServiceRenderedTbl ep:list){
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
	
}