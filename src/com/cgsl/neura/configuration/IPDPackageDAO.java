package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.IpdPacServiceAssgnTbl;
import com.cgsl.neura.bean.IpdPackageHdrCustTbl;
import com.cgsl.neura.bean.IpdPackageHdrTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author Anil Kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class IPDPackageDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(IPDPackageDAO.class);
	Utility	util						=	Utility.getInstance();
	/**
	 * @param bean
	 * @return list
	 */
	public boolean updateMasters(MsMatServiceHeaderSpTbl bean) {
		
		boolean flag					=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("update MsMatServiceHeaderSpTbl set cardiacIn='"+bean.getCardiacIn()+"' where materialServiceSpId='"+bean.getMaterialServiceSpId()+"'").executeUpdate();
			flag						=	true;
			session.getTransaction().commit();
		} catch (Exception e) {	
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
	 * @param bean
	 * @return list
	 */
	public ArrayList<IpdPackageHdrTbl> checkIPDPackageDetails(IpdPackageHdrTbl bean) {
		
		ArrayList<IpdPackageHdrTbl> list= 	new ArrayList<IpdPackageHdrTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				queryBuf.append("from IpdPackageHdrTbl p  where  p.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
				
				if(bean.getIpdPackageHdrId()!=null){
					queryBuf.append("  and  p.ipdPackageHdrId!='"+bean.getIpdPackageHdrId()+"'");
				}
				list					=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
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
	 * @param bean
	 * @return list
	 */
	public ArrayList<IpdPackageHdrCustTbl> checkIPDPackagePayerRateDetails(IpdPackageHdrCustTbl bean) {
		
		ArrayList<IpdPackageHdrCustTbl> list= 	new ArrayList<IpdPackageHdrCustTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			StringBuffer queryBuf       = new StringBuffer();
			if(bean!=null){
				queryBuf.append("from IpdPackageHdrCustTbl p  where p.masterRateTypeTbl.rateTypeId="+bean.getMasterRateTypeTbl().getRateTypeId()+" and p.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"' and p.ipdPackageHdrTbl.ipdPackageHdrId='"+bean.getIpdPackageHdrTbl().getIpdPackageHdrId()+"'");
				if(bean.getIpdPackageHdrCustId()!=null){
					queryBuf.append("  and  p.ipdPackageHdrCustId!='"+bean.getIpdPackageHdrCustId()+"'");
				}
				list					=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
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
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from IpdPackageHdrTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(e.noOfDaysStay)) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");	
					break;
				case 2:
					queryBuf.append(" order by e.noOfDaysStay "+sortDirection+"");	
					break;
				case 3:
					queryBuf.append(" order by e.validityFrom "+sortDirection+"");	
					break;
				case 4:
					queryBuf.append(" order by e.validityTo "+sortDirection+"");	
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.ipdPackageHdrId) from IpdPackageHdrTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append("  (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(e.noOfDaysStay)) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<IpdPackageHdrTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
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
	 * @param pageNo
	 * @param pageSize
	 * @param searchString
	 * @param sortColumn
	 * @param sortDirection
	 * @param count
	 * @return EntityWithPageCount
	 */
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<IpdPackageHdrCustTbl> screeningList 		= 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from IpdPackageHdrCustTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(e.packageAmount)) like '%"+searchString+"%') or (UPPER(to_char(e.noOfDaysStay)) like '%"+searchString+"%')"); 
				firstClause 			= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.noOfDaysStay "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.packageAmount "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.validityFrom "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.validityTo "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.ipdPackageHdrCustId) from IpdPackageHdrCustTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(e.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(to_char(e.packageAmount)) like '%"+searchString+"%') or (UPPER(to_char(e.noOfDaysStay)) like '%"+searchString+"%'))");
				firstClause1 			= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<IpdPackageHdrCustTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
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
	 * @param ipdPacHdrId
	 * @param condition
	 * @return
	 */
	public ArrayList getBillHeadAndSubHeaddetails(String ipdPacHdrId,String condition){
		ArrayList list					=	null;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			if(condition.equalsIgnoreCase("billHeads")){
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsTbl where ipdPackageHdrTbl.ipdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsTbl where ipdPackageHdrTbl.ipdPackageHdrId='"+ipdPacHdrId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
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
		return list;
	}
	
	/**
	 * @param ipdPacHdrId
	 * @param condition
	 * @return
	 */
	public ArrayList getBillHeadAndSubHeaddetailsForPayerRate(String ipdPackageHdrCustId,String condition){
		ArrayList list					=	null;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			if(condition.equalsIgnoreCase("billHeads")){
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsCustTbl where ipdPackageHdrCustTbl.ipdPackageHdrCustId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Z%'").list();
			}else{
				list					=	(ArrayList)session.createQuery("from IpdPacBillHeadsCustTbl where ipdPackageHdrCustTbl.ipdPackageHdrCustId='"+ipdPackageHdrCustId+"' and masterBillHeadsTbl.billHeadsCode like 'Y%'").list();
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
		return list;
	}
	/**
	 * @param packId
	 * @return
	 */
	public boolean checkIsIPDPackageAssigned(String packId){
		IpdPacServiceAssgnTbl list					=	null;
		boolean flag = false;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			list					=	(IpdPacServiceAssgnTbl)session.createQuery("from IpdPacServiceAssgnTbl ip where ip.msMatServiceHeaderSpTblByMaterialPackageSpId.materialServiceSpId='"+packId+"'").uniqueResult();
			session.getTransaction().commit();
			if(list!=null){
			
			}else{
				flag = true;
			}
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
	 * @param packId
	 * @return
	 */
	public IpdPacServiceAssgnTbl getServByPackageId(String packId){
		IpdPacServiceAssgnTbl list					=	null;
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			list					=	(IpdPacServiceAssgnTbl)session.createQuery("from IpdPacServiceAssgnTbl ip where ip.msMatServiceHeaderSpTblByMaterialPackageSpId.materialServiceSpId='"+packId+"'").uniqueResult();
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
	
}