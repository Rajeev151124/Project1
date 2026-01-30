package com.cgsl.neura.administration;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.KinAddressTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPrivilegeCardRenewalTbl;
import com.cgsl.neura.bean.PermanentAddressTbl;
import com.cgsl.neura.bean.RegistrationPaymentTbl;
import com.cgsl.neura.bean.TemporaryAddressTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;


/**
 * Nov 3, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class PatientRegistrationDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(PatientRegistrationDAO.class);
	Utility 	util				=	Utility.getInstance();
	/**
	 * @param bean
	 * @return flag
	 */
	public boolean checkPatientAvailability(PatientDetailsTbl bean,String dateFunction,String dateFormat){
		boolean flag=false;
		Session session 					= 	null;
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			SimpleDateFormat sdf=new SimpleDateFormat(dateFormat);
			String qry			=	"select count(patientId) from PatientDetailsTbl p where p.masterGenderTbl.genderId='"+bean.getMasterGenderTbl().getGenderId()+"' ";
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
			if(bean.getPatientId() != null && !bean.getPatientId().equalsIgnoreCase("")) {
				qry				=	qry	+" and p.patientId!='"+bean.getPatientId()+"'";
			}	
			long patCount		=	(Long)session.createQuery(qry).uniqueResult();
			if(patCount > 0) {
		  		flag			=	false;
		  	}else{
		  		flag			=	true;
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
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
	
	public boolean updateTemporaryPatientDetails(String tempPatId){
		boolean flag			=	false;
		Session session			=	null;
		try{
			session				=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery("update TemporaryPatientTbl set convertedFlag=1 where tempPatientId='"+tempPatId+"'").executeUpdate();
			flag				=	true;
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
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	public ArrayList<PatientDetailsTbl> search(Date fromDate,Date toDate){
		ArrayList<PatientDetailsTbl> list=new ArrayList<PatientDetailsTbl>();
		Session session 					= 	null;
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		try{
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry="from PatientDetailsTbl p where patientId like 'REGN%' ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" and p.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.patientId desc"; 
			list=(ArrayList<PatientDetailsTbl>)session.createQuery(qry).list();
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
	 * @param bean
	 * @return patient details
	 */
	public PatientDetailsTbl getPatientDetails(PatientDetailsTbl bean) {
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean=(PatientDetailsTbl)session.createQuery("from PatientDetailsTbl p where p.patientId='"+bean.getPatientId()+"'").uniqueResult();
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
	 * @param bean
	 * @return permanent address
	 */
	public PermanentAddressTbl getPatientPerAddDetails(PatientDetailsTbl bean) {
		Session session 					= 	null;
		PermanentAddressTbl perDetailBean	=	new PermanentAddressTbl();
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			perDetailBean=(PermanentAddressTbl)session.createQuery("from PermanentAddressTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return perDetailBean;
	}
	/**
	 * @param bean
	 * @return temporary address
	 */
	public TemporaryAddressTbl getPatientTempAddDetails(PatientDetailsTbl bean) {
		Session session 					= 	null;
		TemporaryAddressTbl temDetailBean	=	new TemporaryAddressTbl();
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			temDetailBean=(TemporaryAddressTbl)session.createQuery("from TemporaryAddressTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return temDetailBean;
	}
	/**
	 * @param bean
	 * @return kin address
	 */
	public KinAddressTbl getPatientKinAddDetails(PatientDetailsTbl bean) {
		Session session 					= 	null;
		KinAddressTbl kinDetailBean	=	new KinAddressTbl();
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			kinDetailBean=(KinAddressTbl)session.createQuery("from KinAddressTbl p where p.patientDetailsTbl.patientId='"+bean.getPatientId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return kinDetailBean;
	}
	// Modified by Anilkumar .s
	public EntityWithPageCount searchPatient(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String PatientId, String MobileNumber) {
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList 	= 	null;
		int listSize							=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			boolean flage=true;
			StringBuffer queryBuf = null;
			boolean firstClause 		= 	true;

			if(PatientId!=null && !PatientId.equals("")) {
			queryBuf  		= 	new StringBuffer("select e.patientId,e.firstName,e.middleName,e.lastName,e.masterGenderTbl.genderDesc,e.dob,(select pa.masterBloodGroupTbl.bloodGroupDesc from PatientDetailsTbl pa where pa.patientId=e.patientId),e.mobile,e.corrCity, e.masterPatientcategoryTbl.patientCategoryDesc,e.generatedBy,e.depEmpId from PatientDetailsTbl e where e.patientId='"+PatientId+"' and e.patientId not like 'XT%'");
			}else if(MobileNumber!=null && !MobileNumber.equals("")) {
				queryBuf  		= 	new StringBuffer("select e.patientId,e.firstName,e.middleName,e.lastName,e.masterGenderTbl.genderDesc,e.dob,(select pa.masterBloodGroupTbl.bloodGroupDesc from PatientDetailsTbl pa where pa.patientId=e.patientId),e.mobile,e.corrCity, e.masterPatientcategoryTbl.patientCategoryDesc,e.generatedBy,e.depEmpId from PatientDetailsTbl e where e.mobile='"+MobileNumber+"' and e.patientId not like 'XT%'");
			}else {
				queryBuf  		= 	new StringBuffer("select e.patientId,e.firstName,e.middleName,e.lastName,e.masterGenderTbl.genderDesc,e.dob,(select pa.masterBloodGroupTbl.bloodGroupDesc from PatientDetailsTbl pa where pa.patientId=e.patientId),e.mobile,e.corrCity, e.masterPatientcategoryTbl.patientCategoryDesc,e.generatedBy,e.depEmpId from PatientDetailsTbl  e ");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where e.patientId not like 'XT%' and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause = false;
			}
			if((searchString != null && !searchString.equals(""))  || ( MobileNumber!=null && !MobileNumber.equals("") ) || (PatientId!=null  && !PatientId.equals(""))){
				flage =false;
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.middleName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.mobile) like '%"+searchString+"%') or (UPPER(e.corrCity) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
	
			if(searchString != null && !searchString.equals("") && "true".equals(flage)){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.middleName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.mobile) like '%"+searchString+"%') or (UPPER(e.corrCity) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedTime desc");
					break;
				case 1:
					queryBuf.append(" order by e.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterGenderTbl.genderDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.dob "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.mobile "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.corrCity "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterPatientcategoryTbl.patientCategoryDesc "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
			}
			boolean firstClause1 		= 	true;
			StringBuffer queryBuf1 =null;
			if(PatientId!=null && !PatientId.equals("")) {
			 queryBuf1  		= 	new StringBuffer("select count(e.patientId) from PatientDetailsTbl e where e.patientId='"+PatientId+"'and e.patientId not like 'XT%' ");
			}else if(MobileNumber!=null && !MobileNumber.equals("")) {
				 queryBuf1  		= 	new StringBuffer("select count(e.patientId) from PatientDetailsTbl e where e.mobile='"+MobileNumber+"' and e.patientId not like 'XT%'");
			}else {
				 queryBuf1  		= 	new StringBuffer("select count(e.patientId) from PatientDetailsTbl e");
			}

			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where e.patientId not like 'XT%' and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause1 = false;
			}
		
			if((searchString != null && !searchString.equals(""))  || ( MobileNumber!=null && !MobileNumber.equals("") ) || (PatientId!=null  && !PatientId.equals(""))){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.middleName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.mobile) like '%"+searchString+"%') or (UPPER(e.corrCity) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			if(searchString != null && !searchString.equals("") && "true".equals(flage) ){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.firstName) like '%"+searchString+"%') or (UPPER(e.middleName) like '%"+searchString+"%') or (UPPER(e.lastName) like '%"+searchString+"%') or (UPPER(e.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.mobile) like '%"+searchString+"%') or (UPPER(e.corrCity) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.masterPatientcategoryTbl.patientCategoryDesc) like '%"+searchString+"%'))");
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				listSize			=	size.intValue();
			}
			Query qry = session.createQuery(queryBuf.toString()).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, listSize);
	}
	
	public int getGlAccountFromPatientCateory(PatientDetailsTbl bean){
		int glAcNo=0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPatientcategoryTbl where patientCategoryId="+bean.getMasterPatientcategoryTbl().getPatientCategoryId()+"").uniqueResult();
			session.getTransaction().commit();
			if(glNo!=null){
				glAcNo					=	glNo;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return glAcNo;
	}
	
	public int getGlAccountFromPaymentMode(PatientDetailsTbl bean){
		int glAcNo=0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Integer glNo				=	(Integer)session.createQuery("select msGlAccountSpTbl.glAccountSpId from MasterPaymentModeTbl where paymentModeId="+bean.getMasterPaymentModeTbl().getPaymentModeId()+"").uniqueResult();
			session.getTransaction().commit();
			if(glNo!=null){
				glAcNo					=	glNo;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return glAcNo;
	}
	
	public EntityWithPageCount receiptSearch(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<RegistrationPaymentTbl> epdListList = 	null;
		Long rowCount 						=	0L;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query						=	"from RegistrationPaymentTbl e where e.paymentAmount!=0.00 ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query							= 	query+" and ("+util.getDateFunction()+"(e.paymentDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')";
			}
			if(searchString!=null && !searchString.equals("")){
				query							= 	query+" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(e.paymentAmount) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(e.registrationPaymentId) like '%"+searchString+"%'))";
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					query=query+" order by e.registrationPaymentId "+sortD+"";
					 break;
				case 1:
					 query=query+" order by e.patientDetailsTbl.patientId "+sortDirection+"";
					 break;
				case 2:
					 query=query+" order by e.patientDetailsTbl.firstName "+sortDirection+"";
					 break;
				case 3:
					query=query+" order by e.paymentAmount "+sortDirection+"";
					 break;
			}
			String query1						=	"select count(registrationPaymentId) from RegistrationPaymentTbl e where e.paymentAmount!=0.00";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query1							= 	query1+" and ("+util.getDateFunction()+"(e.paymentDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')";
			}
			if(searchString!=null && !searchString.equals("")){
				query1							= 	query1+" and ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(e.paymentAmount) like '%"+searchString+"%') or ("+util.getTimeFunction()+"(e.registrationPaymentId) like '%"+searchString+"%'))";
			}
			rowCount = (Long)session.createQuery(query1).uniqueResult();
		    Query qry = session.createQuery(query).setMaxResults(pageSize);
		    qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		    epdListList = (List<RegistrationPaymentTbl>) qry.list();
		    session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(epdListList, rowCount.intValue());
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
	public EntityWithPageCount privilegeCardRenewalSearch(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		List<Object[]> renewalList = 	null;
		Long rowCount 						=	0L;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query						=	"select p.patientId,concat(p.masterTitleTbl.titleDesc,concat(' ',concat(p.firstName,concat(' ',p.lastName)))),p.mobile,p.cardValidUpto from PatientDetailsTbl p where '"+util.getCurrentServerDate()+"' > date(p.cardValidUpto) ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query							= 	query+" and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')";
			}
			if(searchString!=null && !searchString.equals("")){
				query							= 	query+" and ((UPPER(p.patientId) like '%"+searchString+"%') or (UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.middleName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%') )";
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					query=query+" order by p.patientId "+sortD+"";
					 break;
				case 1:
					 query=query+" order by p.firstName "+sortDirection+"";
					 break;
			}
			String query1						=	"select count(patientId) from PatientDetailsTbl p where '"+util.getCurrentServerDate()+"' > date(p.cardValidUpto) ";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				query1							= 	query1+" and ("+util.getDateFunction()+"(p.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')";
			}
			if(searchString!=null && !searchString.equals("")){
				query1							= 	query1+" and ((UPPER(p.patientId) like '%"+searchString+"%') or (UPPER(p.firstName) like '%"+searchString+"%') or (UPPER(p.middleName) like '%"+searchString+"%') or (UPPER(p.lastName) like '%"+searchString+"%') )";
			}
			rowCount = (Long)session.createQuery(query1).uniqueResult();
		    Query qry = session.createQuery(query).setMaxResults(pageSize);
		    qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
		    renewalList = (List<Object[]>) qry.list();
		    session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(renewalList, rowCount.intValue());
	}
	public boolean savePrivilegeCardRenewal(PatientPrivilegeCardRenewalTbl bean) {
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			session.save(bean);
			session.createQuery("update PatientDetailsTbl set cardValidUpto='"+dateFormatter.format(bean.getValidUpto())+"' where patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' ").executeUpdate();
			flag = true;
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public boolean saveOrUpdate(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.saveOrUpdate(bean);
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