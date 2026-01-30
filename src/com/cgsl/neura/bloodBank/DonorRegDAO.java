package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DonorRegTbl;
import com.cgsl.neura.bean.MasterMedicalInstructionTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;


/**
 * Nov 3, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class DonorRegDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(DonorRegDAO.class);
	Utility 	util				=	Utility.getInstance();
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkPatientAvailability(DonorRegTbl bean,String dateFunction,String dateFormat){
		boolean flag	=	false;
		Session session 					= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			SimpleDateFormat sdf			=	new SimpleDateFormat(dateFormat);
			String qry			=	"select count(donorId) from DonorRegTbl p where p.masterGenderTbl.genderId='"+bean.getMasterGenderTbl().getGenderId()+"' ";
			if(bean.getFirstName()!=null && !bean.getFirstName().equalsIgnoreCase("")){
				qry				=	qry+"and (UPPER(p.firstName)='"+bean.getFirstName().toUpperCase()+"') ";	
			}
			if(bean.getLastName()!=null && !bean.getLastName().equalsIgnoreCase("")){
				qry				=	qry+"and (UPPER(p.lastName)='"+bean.getLastName().toUpperCase()+"') ";
			}
			if(bean.getDob()!=null && !bean.getDob().equals("")){
				String date=sdf.format(bean.getDob());
				qry				=	qry+"and "+dateFunction+"(p.dob)='"+date+"' ";
			}
			if(bean.getDonorId() != null && !bean.getDonorId().equalsIgnoreCase("")) {
				qry				=	qry	+" and p.donorId!='"+bean.getDonorId()+"'";
			}	
			long donorCount		=	(Long)session.createQuery(qry).uniqueResult();
			if(donorCount > 0) {
		  		flag			=	false;
		  	}else{
		  		flag			=	true;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			flag					=	false;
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
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear							=	date.format(resultdate);
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("100000")){
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(5); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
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
	//Added by venky For DonorDetails
		public DonorRegTbl getDonorDetails(DonorRegTbl bean) {
			Session session 					= 	null;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				bean=(DonorRegTbl)session.createQuery("from DonorRegTbl d where d.donorId='"+bean.getDonorId()+"'").uniqueResult();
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
	public EntityWithPageCount searchDonorReg(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize							=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select d.donorId,d.firstName,d.lastName,d.dob,d.masterGenderTbl.genderDesc,(select b.bloodGroupDesc from MasterBloodGroupTbl b where b.bloodGroupId = d.masterBloodGroupTbl.bloodGroupId),d.phoneNo,d.telephoneNo,d.isNeedBlood,d.address1 from DonorRegTbl d ");			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where d.generatedDate >= '"+sdf.format(fromDate)+"' and d.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where d.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(d.donorId) like '%"+searchString+"%') or (UPPER(d.firstName) like '%"+searchString+"%') or (UPPER(d.lastName) like '%"+searchString+"%') or (UPPER(d.masterGenderTbl.genderDesc) like '%"+searchString+"%')  or (UPPER(d.address1) like '%"+searchString+"%') or (UPPER(d.phoneNo) like '%"+searchString+"%'))");
			}	
			
			switch(sortColumn) {
			
				case 0:
					queryBuf.append(" order by d.donorId DESC "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by d.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by d.dob "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by d.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by d.masterBloodGroupTbl.bloodGroupId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by d.phoneNo "+sortDirection+"");
					break;	
				default:
					queryBuf.append(" order by d.address1 "+sortDirection+"");
					break;	
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(d.donorId) from DonorRegTbl d ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where d.generatedDate >= '"+sdf.format(fromDate)+"' and d.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where d.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(d.donorId) like '%"+searchString+"%') or (UPPER(d.firstName) like '%"+searchString+"%') or (UPPER(d.lastName) like '%"+searchString+"%') or (UPPER(d.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(d.address1) like '%"+searchString+"%') or (UPPER(d.phoneNo) like '%"+searchString+"%'))");
			}
						
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	

}