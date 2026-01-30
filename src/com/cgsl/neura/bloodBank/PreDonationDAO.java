package com.cgsl.neura.bloodBank;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class PreDonationDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(PreDonationDAO.class);
	Utility 	util				=	Utility.getInstance();
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberPreDonorReg(int transactionId, int year, int serviceEntity) {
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
	
	/**@author venkateswararao.k
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return
	 */
	public String getCurrentRunningNumberPreDonorRegistration(int transactionId, int year,int month, int serviceEntity,String currentNumber) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear						=	date.format(resultdate);
			String currentRunNo					="";
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			if(nrange!=null){
				if(nrange[0].toString().equals("1000000")){
					
					if(nrange[1].toString().toLowerCase().contains(("sd").toLowerCase())){
						nextNumber=nrange[1].toString()+curYear+month+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
					else{
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					if(nrange[1].toString().toLowerCase().contains(("sd").toLowerCase())){
						nextNumber=nrange[1].toString()+curYear+month+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
					else{
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
				}
				
			}
			currentNumber	=	nextNumber;
			if(nrange[1].toString().toLowerCase().contains(("sd").toLowerCase())){
				currentRunNo=currentNumber.substring(6);
				}
			else
				{
				currentRunNo=currentNumber.substring(4);
				}
			currentRunNo=1+currentRunNo;
			if(nextNumber!=null && !nextNumber.equals("")){
				Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
				qry.executeUpdate();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	
	private void printStackTraceMessage(Exception e) {
		// TODO Auto-generated method stub
		
	}

	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberPreDonorReg(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4); 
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
	public EntityWithPageCount searchPreDonor(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate = null;
		int listSize						=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.donorRegTbl.donorId,p.donorRegTbl.firstName,p.donorRegTbl.lastName,p.preDonorId,p.donorRegTbl.dob,p.donorRegTbl.masterGenderTbl.genderDesc,(select b.bloodGroupDesc from MasterBloodGroupTbl b,DonorRegTbl dr where b.bloodGroupId = dr.masterBloodGroupTbl.bloodGroupId and p.donorRegTbl.donorId=dr.donorId),p.generatedBy,p.generatedDate from PreDonorDetailsTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.preDonorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(to_char(p.donorRegTbl.dob)) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')   or (UPPER(p.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(p.generatedDate)) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by p.donorRegTbl.donorId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by UPPER(p.donorRegTbl.firstName) "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.preDonorId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.donorRegTbl.dob "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by p.donorRegTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by p.generatedBy "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by p.generatedDate "+sortDirection+"");
					break;
			
			}
			//StringBuffer queryBuf1 		= 	new StringBuffer("select p.donorRegTbl.donorId,p.donorRegTbl.firstName,p.donorRegTbl.lastName,p.preDonorId,p.donorRegTbl.dob,p.donorRegTbl.masterGenderTbl.genderDesc,p.preDonorDetailsTbl.preDonorId,p.MasterBloodGroupTbl.bloodGroupDesc");
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.preDonorId) from PreDonorDetailsTbl p ");

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%') or (UPPER(p.preDonorDetailsTbl.preDonorId) like '%"+searchString+"%')  or (UPPER(p.generatedBy) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(to_char(p.generatedDate)) like '%"+searchString+"%') or (UPPER(to_char(p.donorRegTbl.dob)) like '%"+searchString+"%'))");
				//queryBuf1.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(p.generatedBy) like '%"+searchString+"%')or (UPPER(p.generatedBy) like '%"+searchString+"%'))");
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
	
	public EntityWithPageCount searchPreDonorRegWl(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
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
			StringBuffer queryBuf  		= 	new StringBuffer("select p.donorId,p.firstName,p.lastName,p.dob,p.masterGenderTbl.genderDesc,(select b.bloodGroupDesc from MasterBloodGroupTbl b where b.bloodGroupId = p.masterBloodGroupTbl.bloodGroupId),p.generatedBy,p.generatedDate ,(select max(preDonorId) from PreDonorDetailsTbl pd where p.donorId = pd.donorRegTbl.donorId),(select max(generatedDate) from PreDonorDetailsTbl pd where p.donorId = pd.donorRegTbl.donorId) from DonorRegTbl p ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" where p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(p.donorId) like '%"+searchString+"%') or (UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%')   or (UPPER(p.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.generatedBy) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.donorId "+sortDirection+"");
					break;					
				case 1:
					queryBuf.append(" order by p.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.dob "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by p.generatedBy "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by p.generatedDate "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by p.donorId "+sortDirection+"");
					break;	
			}				
			StringBuffer queryBuf1 = new StringBuffer("select count(p.donorId) from DonorRegTbl p ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf1.append(" where p.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
			//	queryBuf1.append(" and ((UPPER(p.donorId) like '%"+searchString+"%') or (UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%') or (UPPER(p.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.bloodGroupDesc) like '%"+searchString+"%')  or (UPPER(pd.preDonorId) like '%"+searchString+"%') or (UPPER(p.generatedBy) like '%"+searchString+"%'))");
				queryBuf1.append(" and ((UPPER(p.donorRegTbl.donorId) like '%"+searchString+"%') or (UPPER(p.preDonorId) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.firstName) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.lastName) like '%"+searchString+"%') or (UPPER(to_char(p.donorRegTbl.dob)) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(p.donorRegTbl.masterBloodGroupTbl.bloodGroupDesc) like '%"+searchString+"%')   or (UPPER(p.generatedBy) like '%"+searchString+"%') or (UPPER(to_char(p.generatedDate)) like '%"+searchString+"%'))");
				//queryBuf1.append(" and ((UPPER(p.donorId) like '%"+searchString+"%') or (UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%') or (UPPER(p.masterGenderTbl.genderDesc) like '%"+searchString+"%')  or (UPPER(p.generatedBy) like '%"+searchString+"%'))");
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
	
	//Added By Divya
	public Object getDonorRegTbl(String tblName,String columnName,String id) {		
		Object obj          		=   null;
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			 //uday
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();//added
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return obj;
	}
	
}
