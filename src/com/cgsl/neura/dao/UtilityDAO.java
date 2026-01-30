package com.cgsl.neura.dao;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.metadata.ClassMetadata;
import org.hibernate.persister.entity.AbstractEntityPersister;
import org.tempuri.IService1;
import org.tempuri.Service1Locator;

import com.cgsl.neura.administration.BookScheduleDAO;
import com.cgsl.neura.administration.OTBookingStatusDAO;
import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.AtidhiBookRoomTbl;
import com.cgsl.neura.bean.AuditDetailConfigTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.BedChargesVO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.ColumnDescriptionsTbl;
import com.cgsl.neura.bean.ConditionRecordsServiceTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.GeneralOrderConsumptionTbl;
import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.IpdPacBedTypePatTbl;
import com.cgsl.neura.bean.IpdPacBillHeadsPatTbl;
import com.cgsl.neura.bean.IpdPacServicePackPatTbl;
import com.cgsl.neura.bean.IpdPackageHdrCustTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.IpdPackageHdrTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.MasterAccountDeterminationTbl;
import com.cgsl.neura.bean.MasterAccountGroupTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCustomerAccountGroupTbl;
import com.cgsl.neura.bean.MasterDataTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterGeneralExaminationTbl;
import com.cgsl.neura.bean.MasterMaterialGeneralTbl;
import com.cgsl.neura.bean.MasterMaterialPharmacyMoleculeTbl;
import com.cgsl.neura.bean.MasterMaterialPharmacyTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.MasterPayerRtDtlsTbl;
import com.cgsl.neura.bean.MasterPayerRtStrucTbl;
import com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl;
import com.cgsl.neura.bean.MasterReviewSystemsTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterVendorAccountGroupTbl;
import com.cgsl.neura.bean.MaterialTransferIssueItemTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.MsUnitTbl;
import com.cgsl.neura.bean.NumberRangesTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PayerRankAssignmentTbl;
import com.cgsl.neura.bean.PharmacyDetailsVO;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.PharmacyVO;
import com.cgsl.neura.bean.PricingComparisionVO;
import com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.ReviewOfSystemsItemsTbl;
import com.cgsl.neura.bean.RosterDetailedTbl;
import com.cgsl.neura.bean.RtdPacBillHeadsPatTbl;
import com.cgsl.neura.bean.RtdPacServicePackPatTbl;
import com.cgsl.neura.bean.RtdPackageHdrCustTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.Stage2FoetusDetailsTbl;
import com.cgsl.neura.bean.Stage2MaternalDetailsTbl;
import com.cgsl.neura.bean.TableDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

/**
 * @author ADMIN
 *
 */
/**
 * @author anil.kumar
 *
 */
/**
 * @author anil.kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class UtilityDAO {
	SimpleDateFormat sdf 	= 		new SimpleDateFormat(getDateFormat());
	org.apache.log4j.Logger log				=	Logger.getLogger(UtilityDAO.class);
	DecimalFormat decimalFrt = new DecimalFormat("#.000");
	private static UtilityDAO dao = null;
	Utility util = Utility.getInstance();
	private static boolean isInstantiated=false;//added by sagar
	//inhance singleton by sagar
	private UtilityDAO(){
		if(isInstantiated==true)
			throw new IllegalArgumentException("We can not create multiple objs for singleton class");
		else
			isInstantiated=true;
	}
	public static UtilityDAO getInstance() {
		if (dao == null) {//ist level check
			synchronized (UtilityDAO.class) {
				if (dao == null) {//2nd level check
					dao = new UtilityDAO();
				}//if
			}//synchronized
			
		}//if
		return dao;
	}//method
	/**
     * @param To get Table and Column Metadata using Hibernate.Jayasree.Y
     * @return ArrayList.
     *  getting id From description .
     */	
	public ArrayList getTableDetails(String tableName,Object[] bean,ClassMetadata hibernateMetadata) {
		ArrayList noOfLine							=	new ArrayList();		
		try {						
			String col[]   							=   hibernateMetadata.getPropertyNames();
			if(hibernateMetadata instanceof AbstractEntityPersister) {
			    AbstractEntityPersister persister 	= 	(AbstractEntityPersister) hibernateMetadata;
			    String table 						= 	persister.getTableName();
			    ArrayList tableList					=	new ArrayList();
				for(int j=0;j<bean.length;j++){
					String column[] 				= 	persister.getPropertyColumnNames(col[j]);
					String desc						= 	table+"#"+column[0]+"#"+bean[j];
					tableList.add(desc);
					
				}
				noOfLine.add(tableList);
			}
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}		
		return noOfLine;		
	}	
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNames(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+", c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");  
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	//sohaib
	public Hashtable getMasterTableIdsAndNamesD(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+", c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by upper(c."+desc+")  asc");  
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//sohaib
	public Hashtable getMasterTableIdsAndNames11(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+id+"  asc");  //To show Groun floor on Top sohaib 
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public String getRTNo(String patientId) {
		
		String rtNO="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			rtNO 	=	(String)session.createQuery(" select p.rtNo from  PatientDetailsTbl p where p.patientId='"+patientId+"' ").uniqueResult();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return rtNO;
	}
	public Hashtable getMasterTableIdsAndNamesDiet(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//Aswini
	public List<UserProfilesTbl> getStoreUserTableIdsAndDesc(String id,String desc,String tableName,String columName,String columValue){
		ArrayList<UserProfilesTbl> list 				= 	new ArrayList<UserProfilesTbl>();		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" where "+columName+" ='"+columValue+"'");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				UserProfilesTbl bean		=	(UserProfilesTbl)it.next();
				
				list.add(bean);
			}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public Hashtable getMasterStoreTableIdsAndDesc(String id,String desc,String tableName){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			queryBuf.append(" order by c."+desc+"  asc");
			String hqlQuery 		= 	queryBuf.toString();
			
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//sagar
	public Hashtable getMasterTableEpisodepatientType(String id,String desc,String tableName,String column_name,String criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null ){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTable(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * author Vijay Kumar
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForFilmSizes(String id,String desc,String tableName,String column_name,String criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	
	/**
     * @param getting id and FullName using HashTable  method
     * @return List.
     */
	public Hashtable getEmployeeIdsAndFullName(){
		Hashtable ht 				= 	new Hashtable();
		  List listOfIds                         =         new ArrayList();
          Session session                 =         HibernateUtil.getSessionFactory().openSession();
          try {
                  session.beginTransaction();
                  List<Object[]> empList        =         session.createQuery("select e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.employementStatus='active' order by e.firstName asc").list();
                  String fullName = "";
                  for (Object[] bean : empList) {
                          
                          listOfIds.add(Integer.parseInt(bean[0].toString()));
                          
                          if(bean[1]!=null) {
                                  fullName = fullName+" "+bean[1].toString();
                          }
                          if(bean[2]!=null){
                                  fullName = fullName+" "+bean[2].toString();
                          }
                          if(bean[3]!=null){
                                  fullName = fullName+" "+bean[3].toString();
                          }
                          if(bean[4]!=null){
                                  fullName = fullName+" "+bean[4].toString();
                          }
                          
                          ht.put(Integer.parseInt(bean[0].toString()),fullName);
                          fullName = "";
                  }
                  ht.put("Ids", listOfIds);                
                  session.getTransaction().commit();
          } catch (Exception e) {
                  printStackTraceMessage(e);
                  log.error(e);
                  session.getTransaction().rollback();
          }finally{
                  if(session.isOpen()){session.clear();session.close();}
          }
          return ht;
  }
	
public Hashtable getUserIdAndFullName(){
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//List<UserProfilesTbl> empList	= 	session.createQuery("from UserProfilesTbl e order by e.empDetailsTbl.firstName asc where e.status='Active' ").list();
			List<UserProfilesTbl> empList = session.createQuery("from UserProfilesTbl e where e.status = 'Active' order by e.empDetailsTbl.firstName asc").list();
			
			for (UserProfilesTbl bean : empList) {
				listOfIds.add(bean.getUserId());
				String fullName = bean.getUserName()+"=>";
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getMasterTitleTbl()!=null && bean.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getFirstName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getFirstName();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getMiddleName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getMiddleName();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getLastName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getLastName();
				}
				ht.put(bean.getUserId(),fullName);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and FullName using HashTable  method
     * @return List.
     */
	public Hashtable getDoctorsIdsAndFullName(String purpose){
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		List<Object []> empList = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(!purpose.equals("") && purpose.equalsIgnoreCase("referralSource")){
				empList	= 	session.createQuery("select e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where (e.masterEmpTypeTbl.empTypeId=1109 and e.employementStatus='active') order by e.firstName asc").list();
			}else{
				empList	= 	session.createQuery("select e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where (e.masterEmpTypeTbl.empTypeId=1086 or  e.masterEmpTypeTbl.empTypeId=1106 or e.masterEmpTypeTbl.empTypeId=1001) and e.employementStatus='active' order by e.firstName asc").list();
			}
			if(empList!=null && empList.size()>0){
				for (Object[] bean : empList) {
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					String fullName = "";
					if(bean[1]!=null && bean[1] !=""){
						fullName = bean[1].toString();
					}
					if(bean[2]!=null && bean[2] !=""){
						fullName = fullName+" "+bean[2].toString();
					}
					if(bean[3]!=null && bean[3] !=""){
						fullName = fullName+" "+bean[3].toString();
					}
					if(bean[4]!=null && bean[4] !=""){
						fullName = fullName+" "+bean[4].toString();
					}
					  ht.put(Integer.parseInt(bean[0].toString()),fullName);
				}
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public Hashtable getMasterTableIdsAndNamesForIpd(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append("(c.episodeType='ipd' or c.episodeType='dac' or c.episodeType='emg')");
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/**For ICD Code in clinical
     * @param getting id and desc and code using HashTable mail method .
     * @return List.
     */
	public Hashtable getICDCodesListByDept(int deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterIcdCodesTbl.icdCodeId,c.masterIcdCodesTbl.icdCodeShortDesc,c.masterIcdCodesTbl.icdCodeLongDesc from IcdDeptAssgnTbl c where c.masterDepartmentTbl.deptId="+deptId+" order by c.masterIcdCodesTbl.icdCodeId asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+":"+String.valueOf(bean[2]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**For personal history list
     * @param getting id and desc and code using HashTable mail method .
     * @return List.
     */
	public Hashtable getPersonalHistoryList(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.personalHistoryId,c.personalHistoryDesc from MasterPersonalHistoryTbl c order by c.rank asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**For Favourite ICD Code in clinical
     * @param getting id and desc and code using HashTable mail method .
     * @return List.
     */
	public Hashtable getFavICDCodesListByUser(int userId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterIcdCodesDllTbl.icdCodeId,c.masterIcdCodesDllTbl.icdCodeShortDesc,c.masterIcdCodesDllTbl.icdCodeLongDesc from IcdFavoritesTbl c where c.userProfilesTbl.userId="+userId+" order by c.masterIcdCodesDllTbl.icdCodeId asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+":"+String.valueOf(bean[2]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesWithOneInt(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1 != null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			queryBuf.append(" group by c."+id+",c."+desc+"");
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
		
	}
	
	
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesOrderById(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+id+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForOrderByColumnDesc(String id,String desc,String tableName,String column_name,String column_name1 ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by case when c."+column_name+"='"+column_name1+"' then 1 else 2 end, c."+column_name+"");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForOT(String id,String desc,String tableName){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(id != null && !id.equals("")){
				if(tableName.equalsIgnoreCase("MasterBillHeadsTbl")){
					queryBuf.append(" where c.billHeadsCode in ('Z4') ");
				}else{
					queryBuf.append(" where c."+id+" in ('Z4') ");
				}
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(Integer.parseInt(bean[0].toString()), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	//newly added by ramu.s
	public Hashtable getMasterTableIdsAndNamesForOT1(String id,String desc,String tableName){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(id != null && !id.equals("")){
				if(tableName.equalsIgnoreCase("MasterBillHeadsTbl")){
					queryBuf.append(" where c.billHeadsCode in ('Z4') ");
				}else{
					queryBuf.append(" where c."+id+" in ('Z4') ");
				}
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				//ht.put(Integer.parseInt(bean[0].toString()), String.valueOf(bean[1]));
				ht.put(bean[0].toString(), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getMasterTableIdsAndNamesForServiceOT(String id,String desc,String tableName) {
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(id != null && !id.equals("")){
				queryBuf.append(" where c."+id+" in (1011,1012) ");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getProcedureFromDepartment(int deptId,String sgId) {
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.materialServiceSpId,c.materialDesc from MsMatServiceHeaderSpTbl c where c.masterDepartmentTbl.deptId="+deptId+" and c.deleteFlag='0' "); 
			if(!sgId .equals("")){
				queryBuf.append(" and c.masterBillHeadsTbl.billHeadsCode='"+sgId+"'");
			}
			if(deptId !=0){
				queryBuf.append(" order by c.materialDesc asc");
			}
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getActivityAreaListForOT(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.activityAreaId,c.activityAreaDesc from MasterActivityAreaTbl c where c.flag='OT'  order by c.activityAreaDesc asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForDistinct(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		StringBuffer queryBuf		=   null;
		try {
			session.beginTransaction();
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
			}else{
				 queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			}
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				queryBuf.append(" group by c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName");
				queryBuf.append("  order by c."+desc+" asc");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				String fullName = "";
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					if(bean.length>=2 && bean[1]!=null){
						fullName = bean[1].toString();
					}
					if(bean.length>=3 && bean[2]!=null){
						fullName = fullName+" "+bean[2].toString();
					}
					if(bean.length>=4 && bean[3]!=null){
						fullName = fullName+" "+bean[3].toString();
					}
					if(bean.length>=5 && bean[4]!=null){
						fullName = fullName+" "+bean[4].toString();
					}
					ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
				}
				ht.put("Ids", listOfIds);
			}else{
				queryBuf.append(" group by c."+id+",c."+desc+"");
				queryBuf.append("  order by c."+desc+" asc");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
			}
						
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}	
	
	
	/**Akshat
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForDistinctString(String id,String desc,String tableName,String column_name,String criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			queryBuf.append(" group by c."+id+",c."+desc+"");
			queryBuf.append("  order by c."+desc+" desc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNameStr(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(id.equals("vendorId") && desc.equals("vendorDesc") && tableName.equals("MasterVendorTbl") && column_name.equals("vendorFlag")) {
				queryBuf.append(" and c.vendorStatus='1' ");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]),String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNameStr1(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]),String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	
	
	public Hashtable getMasterTableIdsAndNameStrGroupBy(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" group by c."+id+",c."+desc+" ");
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}	
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNameStrAndInFun(String id,String desc,String tableName,String column_name,String criteria){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+" in ('"+criteria+"')");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getMasterTableIdsAndNameForBedBook(String id,String desc,String tableName,String column_name,String criteria){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				String criterias[] = null;
				if(criteria.contains("#")) {
					criterias = criteria.split("#");
				}
				if(criterias != null && criterias[0] != null && criterias[1] != null && criterias[2] != null) {
					queryBuf.append(" where c."+column_name+" in ('"+criterias[0]+"', '"+criterias[1]+"', '"+criterias[2]+"')");
				}
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNameByTwoStrAndInFun(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+" in ('"+criteria+"')");
			    firstClause 		= 	false;
			}
			if(column_name1!=null && !column_name1.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+" = '"+criteria1+"' ");
			    firstClause 		= 	false;
			}
			
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNameAndInFun(String id,String desc,String tableName,String column_name,String criteria,String column_name1,int criteria1,String status){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	null;
			
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
			}else{
				 queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			}
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+" in ("+criteria+")");
			    firstClause 		= 	false;
			}
			if(column_name1!=null && !column_name1.equals("") && criteria1 != 0 ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+" = "+criteria1+"");
			    firstClause 		= 	false;
			}
			if(status!=null && !status.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
               //  queryBuf.append(" c."+status+"='Active'" or  " c."+status+"='active'");
                 queryBuf.append(" (c." + status + " = 'Active' OR c." + status + " = 'active') ");
                 firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				String fullName = "";
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					if(bean.length>=2 && bean[1]!=null){
						fullName = bean[1].toString();
					}
					if(bean.length>=3 && bean[2]!=null){
						fullName = fullName+" "+bean[2].toString();
					}
					if(bean.length>=4 && bean[3]!=null){
						fullName = fullName+" "+bean[3].toString();
					}
					if(bean.length>=5 && bean[4]!=null){
						fullName = fullName+" "+bean[4].toString();
					}
					ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
				}
				ht.put("Ids", listOfIds);
			}else{
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
			}
						
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//new method
	public Hashtable getMasterTableIdsAndNameAndInFun1(String id,String desc,String tableName,String column_name,String criteria,String column_name1,int criteria1,String column_name2,String criteria2){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	null;
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
			}else{
				 queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			}
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+" in ("+criteria+")");
			    firstClause 		= 	false;
			}
			if(column_name1!=null && !column_name1.equals("") && criteria1 != 0 ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+" = "+criteria1+"");
			    firstClause 		= 	false;
			}
			if(column_name2!=null && !column_name2.equals("") && criteria2 != null && !criteria2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+" = '"+criteria2+"' ");
			    firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
				String fullName = "";
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					if(bean.length>=2 && bean[1]!=null){
						fullName = bean[1].toString();
					}
					if(bean.length>=3 && bean[2]!=null){
						fullName = fullName+" "+bean[2].toString();
					}
					if(bean.length>=4 && bean[3]!=null){
						fullName = fullName+" "+bean[3].toString();
					}
					if(bean.length>=5 && bean[4]!=null){
						fullName = fullName+" "+bean[4].toString();
					}
					ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
				}
				ht.put("Ids", listOfIds);
			}else{
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
			}
						
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public ArrayList getMasterListById(String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		ArrayList list		 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}			
			String hqlQuery 		= 	queryBuf.toString();
			list 					= 	(ArrayList)session.createQuery(hqlQuery).list();			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public ArrayList getMasterTableListByIdTypeString(String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		ArrayList list		 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equalsIgnoreCase("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}			
			String hqlQuery 		= 	queryBuf.toString();
			list 					= 	(ArrayList)session.createQuery(hqlQuery).list();			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	 
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getDescFromId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc!=null && !columnDesc.equals("") && tableName!=null && !tableName.equals("") && id!=null && !id.equals("") && criteriaId>0){
				if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmpDetailsTbl") || tableName.equalsIgnoreCase("PatientDetailsTbl") )){
					Object obj[] = (Object[])session.createQuery("select c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();
					if(obj.length>=1 && obj[0]!=null){
						desc = obj[0].toString();
					}
					if(obj.length>=2 && obj[1]!=null){
						desc = desc+" "+obj[1].toString();
					}
					if(obj.length>=3 && obj[2]!=null){
						desc = desc+" "+obj[2].toString();
					}
					if(obj.length>=4 && obj[3]!=null){
						desc = desc+" "+obj[3].toString();
					}
				}else{
					desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();	
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public Integer getDeptFromEmpId(int id) {		
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		Integer id1         					=   0;
		try {
			session.beginTransaction();
			id1							=	(Integer)session.createQuery("select c.masterDepartmentTblByDeptId.deptId from  EmpDetailsTbl c where c.employeeId="+id+"").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return id1;
	}
	
	public Integer getIdFromDescForInt(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		Integer desc         				=   null;
		try {
			session.beginTransaction();
			desc							=	(Integer)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	public String getDescFromId1(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	((Integer)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult()).toString();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	
	/**Get TableDetailsForAssignment into database using Hibernate.Jayasree.
     * @return None.
     */
	public ArrayList getTableDetailsForAssignment(String tableName,ArrayList objectList,ClassMetadata hibernateMetadata) {
		ArrayList noOfLine							=	new ArrayList();			
		Session session 							= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			Iterator it   = objectList.iterator();
			while(it.hasNext()) {
		    	Object[] obj    =  (Object[])it.next();				    
				for(int j=0;j<obj.length;j++) {
					ArrayList tableList					=	new ArrayList();
					String desc						= 	obj[j].toString();
					tableList.add(desc);
					noOfLine.add(tableList);
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return noOfLine;		
	}
	/**Inserting the values into database using Hibernate.Jayasree.
     * @return None.
     */		
	public void getupdateAudit(AuditHeaderConfigTbl audit, ArrayList auditList,HttpServletRequest request,String tbl){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();				
			session.save(audit);
			for(int loop=0;loop<auditList.size();loop++){
				String spliting[]				=	String.valueOf(auditList.get(loop)).split("#");
				ColumnDescriptionsTbl obj 		= 	(ColumnDescriptionsTbl) session.createQuery("from ColumnDescriptionsTbl c where c.columnName='"+spliting[1]+"' and c.tableDetailsTbl.tableName='"+tbl+"'").uniqueResult();
				AuditDetailConfigTbl details 	= 	new AuditDetailConfigTbl();
				ColumnDescriptionsTbl column 	= 	new ColumnDescriptionsTbl();
				TableDetailsTbl       table  	= 	new TableDetailsTbl();
				details.setAuditHeaderConfigTbl(audit);
				details.setDocumentId(spliting[4]);
				if(obj!=null&&obj.getColumnId()!=null)
				{
					column.setColumnId(obj.getColumnId());
				}
				if(obj!=null&& obj.getTableDetailsTbl().getTableId()!=null)
				{
					table.setTableId(obj.getTableDetailsTbl().getTableId());
				}
				details.setColumnDescriptionsTbl(column);
				details.setTableDetailsTbl(table);
				details.setIndicator(spliting[5]);
				details.setOldValue(spliting[2]);
				details.setNewValue(spliting[3]);
				long serverTime 				= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 				= 	new Date(serverTime);
				details.setGeneratedDate(resultdate);
				UserProfilesTbl user			=	null;
				HttpSession userSession			=	request.getSession(false);
				if(userSession.getAttribute("LoginUser")!=null){
					user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy					=	user.getUserName();
				}
				details.setUserProfilesTbl(user);
				session.save(details);
			}
			session.getTransaction().commit();	
		 }catch (Exception e) {	
			 printStackTraceMessage(e);
			 log.error(e);
			 session.getTransaction().rollback();
		 }finally{
			 if(session.isOpen()){session.close();}
		 }
	}
	
	/**Getting the list of Change History.
     * @return ArrayList.
     * @ Author Jayasree.Y
     */	
	public ArrayList getChangeDetail(String id,String tableName) {
		ArrayList list						=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
					
			String tableID =  dao.getIDFromDesc("tableName", "tableId", "TableDetailsTbl", tableName);			
			session.beginTransaction();	
			list 							= 	(ArrayList) session.createQuery(" from AuditDetailConfigTbl a where a.documentId='"+id+"' and a.tableDetailsTbl.tableId='"+tableID+"'").list();
			session.getTransaction().commit();				
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
	 return list;		
	}
	/**Getting the list of Assignment Change History.
     * @return ArrayList.
     * @ Author Jayasree.Y
     */	
	public ArrayList getChangeAssignDetail(String id,String columnName) {
		ArrayList list						=	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list 							= 	(ArrayList) session.createQuery(" from AuditHeaderAssignmentTbl a where a.documentId='"+id+"' and a.assigmentDesc='"+columnName+"'").list();
			session.getTransaction().commit();			
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
	 return list;		
	}
	/** getting id From description .
     * @return None.
     * @ Author Jayasree.Y
     */	
	public String getIDFromDesc(String desc,String id,String tableName,String value) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String idVal 						=	"";
		try {
			session.beginTransaction();
			
			String qry       				= 	"select "+id+" from "+tableName+" where "+desc+"='"+value+"'";
			ArrayList list 					= 	(ArrayList) session.createQuery(qry).list();
			
			if(list!=null && list.size()>0 && list.get(0)!=null){
				idVal 	 						= 	list.get(0).toString();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return idVal;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getLocationsNotinMaterialId(int materialId,int serviceEntityId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getTestListFromSampleId(String sampleType){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * @param id
	 * @param columnDesc
	 * @param tableName
	 * @param criteriaId
	 * @return
	 */
	public Double getDoubleValueFromIntegerId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Double val         				=   0.00;
		try {
			session.beginTransaction();
			val							=	(Double)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return val;
	}
	// ------------ Roaster methods starting --------------
	public String getEmpTypeFromDept(Integer ID) {
		
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		String desc         					=   "";
		try {
			session.beginTransaction();
			String qry       					= 	"select e.masterEmpTypeTbl.empTypeId,e.middleName from EmpDetailsTbl e where  e.masterDepartmentTblByDeptId.deptId='"+ID+"'";
			Query objqry 						= 	session.createQuery(qry);
			ArrayList list 						=	(ArrayList) objqry.list();
			desc 	 							= 	list.get(0).toString();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		
		return desc;
	}
	public String getResourceNameFromDept(Integer ID,Integer dept) {
		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			String qry       				= 	"select e.masterEmpTypeTbl.empTypeId,e.middleName from EmpDetailsTbl e where  e.masterDepartmentTblByDeptId.deptId='"+dept+"'"; 
			Query objqry 					= 	session.createQuery(qry);
			ArrayList list 					=	(ArrayList) objqry.list();
			desc 	 						= 	list.get(0).toString();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		
		return desc;
	}
	public String getWardListByEmployee(Long ID,Integer dept) {	
		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			String qry       				= 	"select e.masterWardTbl.wardId,e.masterWardTbl.wardName  from MasterDeptDocWardTbl e where  e.masterDepartmentTbl.deptId='"+dept+"'";
			Query objqry 					= 	session.createQuery(qry);
			ArrayList list 					=	(ArrayList) objqry.list();
			desc 	 						= 	list.get(0).toString();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		
		return desc;
	}
	public Hashtable getEmpTypeNameFromDept(Integer deptId ){
					
		Hashtable ht 						= 	new Hashtable();
		ArrayList listOfIds 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 				=  " select  e.masterEmpTypeTbl.empTypeId ,masterWardTbl.empDesc from EmpDetailsTbl e where  e.masterDepartmentTblByDeptId.deptId='"+deptId+"' and  masterEmpTypeTbl.isOt=1"	;
			Query queryobj 					= 	session.createQuery(hqlQuery);			
			Iterator it						=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean				=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return ht;
	}	
		
		
	/** this method in used for ajax in roastring 
	 * @param deptId
	 * @return
	 */
	public Hashtable getEmpTypesListByDept(Integer deptId ){
		
		Hashtable ht 					   = 	new Hashtable();
		ArrayList listOfIds 			   = 	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery                =   "";
			session.beginTransaction();
			if(deptId==1024){
			 hqlQuery 					   =  " select  e.masterEmpTypeTbl.empTypeId ,e.masterEmpTypeTbl.empDesc from EmpDetailsTbl e where e.masterEmpTypeTbl.isOt=1  order by  e.masterEmpTypeTbl.empDesc asc";
			}else{
				hqlQuery 			       =  " select  e.masterEmpTypeTbl.empTypeId ,e.masterEmpTypeTbl.empDesc from EmpDetailsTbl e where  e.masterDepartmentTblByDeptId.deptId='"+deptId+"'  order by e.masterEmpTypeTbl.empDesc asc";
			}
			Query queryobj 			       = 	session.createQuery(hqlQuery);			
			Iterator it				       =	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		       =	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return ht;
	}	
	
	
	
	
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     * Modified By Sandeep for
     */
	public String getDescFromId(String id,String columnDesc,String tableName,Long criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmpDetailsTbl") || tableName.equalsIgnoreCase("PatientDetailsTbl")) ){
				Object obj[] = (Object[])session.createQuery("select c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();
				if(obj.length>=1 && obj[0]!=null){
					desc = obj[0].toString();
				}
				if(obj.length>=2 && obj[1]!=null){
					desc = desc+" "+obj[1].toString();
				}
				if(obj.length>=3 && obj[2]!=null){
					desc = desc+" "+obj[2].toString();
				}
				if(obj.length>=4 && obj[3]!=null){
					desc = desc+" "+obj[3].toString();
				}
			}else{
				desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	
	
	
		
	// ---------- Roaster methods ending ------------
	


	/**
	 * @param id
	 * @param columnDesc
	 * @param tableName
	 * @param criteriaId
	 * @return
	 */
	public Byte getByteValueFromIntegerId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Byte val         				=   0;
		try {
			session.beginTransaction();
			val							=	(Byte)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return val;
	}
	

	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumber(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		SimpleDateFormat date = new SimpleDateFormat("yy");
		Session session = HibernateUtil.getSessionFactory().openSession();
		java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
		String curYear = date.format(resultdate);
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			  if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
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
	 * @return
	 */
	public String getCurrentRunningNumberForSheduling(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			  if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+nrange[2].toString();
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					/*nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);*/
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	public String getCurrentRunningNumberForNulear(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	
	
	public String getCurrentRunningNumberForRetailPatient(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("10000000")){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);
					
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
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
	public boolean updateCurrentRunningNumberForRetailPatient(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(2);
			session.beginTransaction();
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
			return isUpate;
	}
	
	public String getCurrentRunningNumberAndUpdateForRetailPatient(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("10000000")){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);
					
				}
			}
			
			String currentRunNo=nextNumber.substring(2);
			
			if(nextNumber!=null && !nextNumber.equals("")){
				Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
					qry.executeUpdate();
				
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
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
	 * @return document wise id
	 */
	public String getCurrentRunningNumberForPatientRegistration(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			if(nrange!=null){
				if (String.valueOf(nrange[0]).equals("1000000000")) 
                    nextNumber = nrange[1].toString() + nrange[2].toString();
                else if (Long.parseLong(nrange[0].toString()) < Long.parseLong(nrange[3].toString())) 
                    nextNumber = nrange[1].toString() + String.valueOf(Long.parseLong(nrange[0].toString())+1L);
			}
		
		}catch (Exception e) {	
			printStackTraceMessage(e);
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
	 * @return document wise id
	 */
	public String getCurrentRunningNumberForEpisodeCreation(int transactionId, int year, int serviceEntity) {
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
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	//added for temp patient by venky
		public String getCurrentRunningNumberForTempPatRegistration(int transactionId, int year, int serviceEntity) {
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
					if(String.valueOf(nrange[0]).equals("1000000")){
						
						nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
						
															   
					}
				}
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return nextNumber;
		}
	
		//added for temp patient
		public boolean updateCurrentRunningNumberForTempPatient(int transactionId, int year, int serviceEntity, String currentNumber) {
			
			boolean isUpate = false;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try{
				String currentRunNo=currentNumber.substring(4);
				
				session.beginTransaction();
				currentRunNo=1+currentRunNo;
				
				
				Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
				qry.executeUpdate();
				session.getTransaction().commit();
				isUpate = true;
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
				isUpate	=	false;
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return isUpate;
		}
	public String getCurrentRunningNumberForExternalPatRegistration(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1900000000")){
					nextNumber=nrange[1].toString()+Long.parseLong(nrange[2].toString())+1;
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberForCleftPatRegistration(int transactionId, int year, int serviceEntity) {
		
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
				if(String.valueOf(nrange[0]).equals("1000000")){
					
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					
														   
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	//sireesha 
	
	public String getCurrentRunningNumberForForeignNationalPatRegistration(int transactionId, int year, int serviceEntity) {
		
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
				if(String.valueOf(nrange[0]).equals("1000000")){
					
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					
														   
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	public String getCurrentRunningNumberForTemporaryPatRegistration(int transactionId, int year, int serviceEntity) {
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
				if(String.valueOf(nrange[0]).equals("1000000")){
					
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					
														   
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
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
	public boolean updateCurrentRunningNumberForExternalPatient(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(3);
			session.beginTransaction();
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
			return isUpate;
	}
	public boolean updateCurrentRunningNumberForCleftPatRegistration(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	//sireesha
	public boolean updateCurrentRunningNumberForForeignNationalPatRegistration(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	public boolean updateCurrentRunningNumberForTemporaryPatRegistration(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public boolean updateCurrentRunningNumber(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6);
			
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	 //added for service wise discount
	public boolean updateCurrentRunningNumberForServiceWiseDiscount(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(7);
			
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	 /**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return
	 */
	public boolean updateCurrentRunningNumberForSheduling(int transactionId, int year, int serviceEntity, String currentNumber) {
			
			boolean isUpate = false;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try{
				String currentRunNo=currentNumber.substring(4);
				
				session.beginTransaction();
				currentRunNo=1+currentRunNo;
				
				
				Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
				qry.executeUpdate();
				session.getTransaction().commit();
				isUpate = true;
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
				isUpate	=	false;
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return isUpate;
		}
	//For Roaster
	public boolean updateCurrentRunningNumberForRoaster(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4);
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	//for discount
	public boolean updateCurrentRunningNumberForDiscount(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6);
			
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public boolean updateCurrentRunningNumberForRefund(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(6);
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	
	public boolean updateCurrentRunningNumberForNuclear(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForEpisode(int transactionId, int year, int serviceEntity, String currentNumber) {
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
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}

	// start of phani methods
	
	/**
	 * getting id(int) and desc in Hashtable using String id
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getMasterTableIdsAndNamesByString(String id,String desc,String tableName,String column_name,String criteria) {
				
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && !criteria.equals("")) {
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");			    
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	/**
	 * getting id(String) and desc in Hashtable .
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getMasterTableIdsAndNames1(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1) {
		
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && criteria != 0) {
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 != null && !column_name1.equals("") && criteria1 != 0) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.'"+column_name1+"'="+criteria1+"");
				firstClause 		= 	false;
			}	
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	/** 
	 * getting sub stores from Location
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getSubStoresFromLocation(String id,String desc,String tableName,String column_name,Integer criteria) {
				
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && criteria != 0) {
				queryBuf.append(" where c."+column_name+"="+criteria+" and c.masterStoreTbl.centeralStore=0");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/** 
	 * getting Central store from Location
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getCentralStoreFromLocation(String id,String desc,String tableName,String column_name,Integer criteria) {
				
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && criteria != 0) {
				queryBuf.append(" where c."+column_name+"="+criteria+" and c.masterStoreTbl.centeralStore=1");			    
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append("  order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	/**
	 * getting Service Prices from Payer
	 * @param serviceId
	 * @param payerId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getServicePriceFromPayer(String customerId, String  materialId) {
		
		String serPrice			= 	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 		= 	session.createQuery("from MsServicePackRateTbl where msCustomerSpTbl.customerSpCode = '"+customerId+"' and msMatServiceHeaderSpTbl.materialServiceSpId ='"+materialId+"' validFrom");	
			
			Iterator it			=	queryobj.iterate();
			while (it.hasNext()) {
				ConditionRecordsServiceTbl con = 	(ConditionRecordsServiceTbl)it.next();
				if(serPrice.equals("")) {
					serPrice	=	con.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()
							 		+ "#" + con.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupDesc()
							 		+ "#" + con.getMasterDepartmentTbl().getDeptId()
							 		+ "#" + con.getMasterDepartmentTbl().getDepartmentDesc()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMasterBaseUnitTbl().getBaseUnitDesc()
							 		+ "#" + con.getPrice()
							 		+ "#" + con.getMinAmount();
				} else {
					serPrice	=	serPrice+"@"+con.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId()
							 		+ "#" + con.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupDesc()
							 		+ "#" + con.getMasterDepartmentTbl().getDeptId()
							 		+ "#" + con.getMasterDepartmentTbl().getDepartmentDesc()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()
							 		+ "#" + con.getMasterMaterialServiceHeaderTbl().getMasterBaseUnitTbl().getBaseUnitDesc()
							 		+ "#" + con.getPrice()
							 		+ "#" + con.getMinAmount();
				}
			}
		
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return serPrice;
	}
	
	/**
	 * getting Service Prices from Payer
	 * @param doctorId
	 * @param payerId
	 * @return
	 * author Govind
	 */
	public String getServicePriceFromPayer1(String customerId, String  matId) {
		
		String serPrice			= 	"";
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 		= 	session.createQuery("from MsServicePackRateTbl where msCustomerSpTbl.customerSpCode = '"+customerId+"' and msMatServiceHeaderSpTbl.materialServiceSpId ='"+matId+"' and "+getDateFunction()+"(validFrom)<='"+getCurrentServerDate()+"'");	
			Iterator it			=	queryobj.iterate();
			while (it.hasNext()) {
				MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
				
				
					Long grpId = null;
					String grpDesc		=	"";
					String deptId		=	"";
					String deptDesc		=	"";
					String matSerId		=	"";
					String matSerDesc	=	"";
					String uomDesc		=	"";
					String empId		=	"";
					String cusCode		=	"";
					if(con.getMsMatServiceHeaderSpTbl()!=null){
						matId			=	con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						matSerDesc		=	con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null){
							grpId		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
							grpDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
							
							
						}
						if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
							deptId		=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString();
							deptDesc	=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc();
							
							
						}
						if(con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl()!=null){
							uomDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc();
							
						}
						if(con.getEmpDetailsTbl()!=null){
							empId		=	con.getEmpDetailsTbl().getEmployeeId().toString();
							
						}
						if(con.getMsCustomerSpTbl()!=null){
							cusCode		=	con.getMsCustomerSpTbl().getCustomerSpCode();
							
						}
					}
					
					
					if(serPrice.equals("")) {	
						serPrice	=	grpId
										+ "#" + grpDesc 
										+ "#" + deptId 
										+ "#" + deptDesc
								 		+ "#" + matSerId
								 		+ "#" + matSerDesc
								 		+ "#" + uomDesc
								 		+ "#" + con.getCharge()
										+ "#" + empId
										+ "#" + cusCode;
					} else {
						serPrice	=	serPrice+"@"+	grpId
										+ "#" + grpDesc 
										+ "#" + deptId 
										+ "#" + deptDesc
								 		+ "#" + matSerId
								 		+ "#" + matSerDesc
								 		+ "#" + uomDesc
								 		+ "#" + con.getCharge()
								 		+ "#" + empId
										+ "#" + cusCode;
					}
			}
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return serPrice;
		
	}
	
	

	
	public String getProcedureService(String  matId) {
		
		String serPrice			= 	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 		= 	session.createQuery("from MsServicePackRateTbl where  msMatServiceHeaderSpTbl.materialServiceSpId ='"+matId+"' and "+getDateFunction()+"(validFrom)<='"+getCurrentServerDate()+"'");	
			Iterator it			=	queryobj.iterate();
			while (it.hasNext()) {
				MsServicePackRateTbl con = 	(MsServicePackRateTbl)it.next();
				
				
				Long grpId		=	null;
					String grpDesc		=	"";
					String deptId		=	"";
					String deptDesc		=	"";
					String matSerId		=	"";
					String matSerDesc	=	"";
					String uomDesc		=	"";
					String empId		=	"";
					String cusCode		=	"";
					if(con.getMsMatServiceHeaderSpTbl()!=null){
						matId			=	con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						matSerDesc		=	con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null){
							grpId		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
							grpDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
							
							
						}
						if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
							deptId		=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString();
							deptDesc	=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc();
							
							
						}
						if(con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl()!=null){
							uomDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc();
							
						}
						if(con.getEmpDetailsTbl()!=null){
							empId		=	con.getEmpDetailsTbl().getEmployeeId().toString();
							
						}
						if(con.getMsCustomerSpTbl()!=null){
							cusCode		=	con.getMsCustomerSpTbl().getCustomerSpCode();
							
						}
					}
					
					
					if(serPrice.equals("")) {	
						serPrice	=	grpId
										+ "#" + grpDesc 
										+ "#" + deptId 
										+ "#" + deptDesc
								 		+ "#" + matSerId
								 		+ "#" + matSerDesc
								 		+ "#" + uomDesc
								 		+ "#" + con.getCharge()
										+ "#" + empId
										+ "#" + cusCode;
					} else {
						serPrice	=	serPrice+"@"+	grpId
										+ "#" + grpDesc 
										+ "#" + deptId 
										+ "#" + deptDesc
								 		+ "#" + matSerId
								 		+ "#" + matSerDesc
								 		+ "#" + uomDesc
								 		+ "#" + con.getCharge()
								 		+ "#" + empId
										+ "#" + cusCode;
					}
			}
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return serPrice;
		
	}
	
	/**
	 * getting Departments having beds using ServiceGroup(1014/Room Rent)
	 * @param ServiceGroupId
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getDepartmentsHavingBeds(Integer ServiceGroupId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select deptId,departmentDesc from MasterDepartmentTbl where isBedAvaliable = 1 order by departmentDesc asc");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * getting Bed Details from Patient Id
	 * @param patientId
	 * @return
	 * author Phanikumar Pullabhatla 
	 * modified Anil
	 */
	public String getBedDetails(String patientId,String payer,String payerTarrif,String customerGrp,Double interPatCat) {
		
		String bedValue			= 	"0,0,0,0,0";
		String serPrice			=	"";
		int bedId = 0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList queryobjList 		= 	(ArrayList)session.createQuery("FROM BookBedTbl WHERE '"+getCurrentServerDate()+"' between date(dateFrom) and date(dateTo) AND patientDetailsTbl.patientId = '"+patientId+"' and cancelFlag='0' ").list();
			session.getTransaction().commit();
			Iterator it			=	queryobjList.iterator();
			ArrayList	alist	=	new ArrayList();
			Collections.synchronizedList(alist);
			while (it.hasNext()) {
				BookBedTbl bed 	= 	(BookBedTbl)it.next();
				if(bed.getEpisodeDetailsTbl()==null || (bed.getEpisodeDetailsTbl()!=null && bed.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("emg") && bed.getEpisodeDetailsTbl().getStatus().equalsIgnoreCase("open")) || (bed.getEpisodeDetailsTbl()!=null && bed.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("ipd") && bed.getEpisodeDetailsTbl().getStatus().equalsIgnoreCase("open")) || (bed.getEpisodeDetailsTbl()!=null && bed.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("dac") && bed.getEpisodeDetailsTbl().getStatus().equalsIgnoreCase("open"))){
					bedId = bed.getMasterBedTbl().getBedId();
					bedValue		=	bed.getMasterBedTbl().getBedName()+","+bed.getMasterRateTypeTbl().getRateTypeDesc()+","+bed.getBookingId()+","+bed.getMasterRateTypeTbl().getRateTypeId();
					
					if(bed.getMasterRateTypeTbl()!=null){
						if(customerGrp!=null && payerTarrif!=null && !customerGrp.equals("") && !payerTarrif.equals("") && payer!=null && !payer.equals("")){
							MsCustomerSpTbl custObj=(MsCustomerSpTbl)getObject("MsCustomerSpTbl", "customerSpCode", payer, 0, 0);
							alist	=	dao.getBedPriceForService(customerGrp, "BEDC000001",payer, payerTarrif, "",bed.getMasterRateTypeTbl().getRateTypeId(),interPatCat,custObj);
						}else{
							if(bed.getPatientDetailsTbl()!=null && bed.getEpisodeDetailsTbl()!=null){
								EpisodePayerPlanTbl plan	=	getActivePayerPlanForPatient(bed.getPatientDetailsTbl().getPatientId(), bed.getEpisodeDetailsTbl().getEpisodeId());
								if(plan!=null && plan.getMsCustomerSpTbl()!=null && plan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null){
									alist	=	dao.getBedPriceForService(plan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode(), "BEDC000001",plan.getMsCustomerSpTbl().getCustomerSpCode(), plan.getMsCustomerSpTblByTariff().getCustomerSpCode(), "",bed.getMasterRateTypeTbl().getRateTypeId(),interPatCat,plan.getMsCustomerSpTbl());
								}
							}
						}
						
						if(alist!=null && alist.size()>0){
							Iterator ita			=	alist.iterator();
							while (ita.hasNext()) {
								MsServicePackRateTbl con = 	(MsServicePackRateTbl)ita.next();
							
							 String serPackId	="";
							   if(con.getServicePackRateId()!=null){
								    serPackId	=	con.getServicePackRateId().toString();
							   }
								Long grpId		=	null;
								String grpDesc		=	"";
								String deptId		=	"";
								String deptDesc		=	"";
								String matSerDesc	=	"";
								String uomDesc		=	"";
								String empId		=	"";
								String cusCode		=	"";
								String matId		=	"";
								String serCode		=	"";
								String roomCharge				=	"";
								String nursingCare				=	"";
								String medicalSupportFacility	=	"";
								String addnlNursingCare			=	"";
								String addnlMedicalSupportFacility=	"";
								String luxuryTaxAmt		=	"";
								if(con.getMsMatServiceHeaderSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
									matId			=	con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
									if(con.getServiceCode()!=null ){
										serCode	=	con.getServiceCode();
									}
									if(con.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
										matSerDesc		=	con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									}
									if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null){
										if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
											grpId		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
											
										}
										if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()!=null){
											grpDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
											
										}
									}
									if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
										if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId()!=null){
											deptId		=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString();
											
										}
										if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null){
											deptDesc	=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc();
											
										}
									}
									if(con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl()!=null && con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc()!=null){
										uomDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc();
										
									}
									if(con.getEmpDetailsTbl()!=null && con.getEmpDetailsTbl().getEmployeeId()!=null){
										empId		=	con.getEmpDetailsTbl().getEmployeeId().toString();
										
									}
									if(con.getMsCustomerSpTbl()!=null &&  con.getMsCustomerSpTbl().getCustomerSpCode()!=null){
										cusCode		=	con.getMsCustomerSpTbl().getCustomerSpCode();
										
									}
									if(con.getRoomCharges()!=null){
										roomCharge=con.getRoomCharges().toString();
									}
									if(con.getNursingCare()!=null){
										nursingCare=con.getNursingCare().toString();
									}
									if(con.getMedicalSupportFacility()!=null){
										medicalSupportFacility=con.getMedicalSupportFacility().toString();
									}
									if(con.getAddnlNursingCare()!=null){
										addnlNursingCare=con.getAddnlNursingCare().toString();
									}
									if(con.getAddnlMedicalSupportFacility()!=null){
										addnlMedicalSupportFacility=con.getAddnlMedicalSupportFacility().toString();
									}
									if(con.getLuxuryTaxAmount()!=null){
										luxuryTaxAmt=con.getLuxuryTaxAmount().toString();
									}
								}
								if(serPrice.equals("")) {	
									serPrice	=	grpId
													+ "#" + grpDesc 
													+ "#" + deptId 
													+ "#" + deptDesc
											 		+ "#" + matId
											 		+ "#" + matSerDesc
											 		+ "#" + uomDesc
											 		+ "#" + con.getCharge()
													+ "#" + empId
													+ "#" + cusCode
													+ "#" + serCode
													+ "#" + serPackId
													+ "#" + roomCharge
													+ "#" +nursingCare
													+ "#" + medicalSupportFacility
													+ "#" + addnlNursingCare
													+ "#" + addnlMedicalSupportFacility
													+ "#" + luxuryTaxAmt
													+ "#" + bedId;
								} else {
									serPrice	=	serPrice+"@"+	grpId
													+ "#" + grpDesc 
													+ "#" + deptId 
													+ "#" + deptDesc
											 		+ "#" + matId
											 		+ "#" + matSerDesc
											 		+ "#" + uomDesc
											 		+ "#" + con.getCharge()
											 		+ "#" + empId
													+ "#" + cusCode
													+ "#" + serCode
													+ "#" + serPackId
													+ "#" + roomCharge
													+ "#" +nursingCare
													+ "#" + medicalSupportFacility
													+ "#" + addnlNursingCare
													+ "#" + addnlMedicalSupportFacility
													+ "#" + luxuryTaxAmt
													+ "#" + bedId;
								}
							}
						}
						
					}
				}//if
			}//while
			if(!serPrice.equals("")){
				bedValue=bedValue+","+serPrice;
			}else{
				bedValue=bedValue+","+"0";
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return bedValue;
	}
	/**
	 * getting Bed Details from Patient Id
	 * @param patientId
	 * @return
	 * author Phanikumar Pullabhatla 
	 * modified Anil
	 */
	public String getEmgBedDetails(String patientId,String payer,String customerGrp,Double interPatCat) {
		
		String bedValue			= 	"0,0,0,0";
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList queryobjList 		= 	(ArrayList)session.createQuery("FROM BookBedTbl WHERE '"+getCurrentServerDate()+"' between date(dateFrom) and date(dateTo)  AND patientDetailsTbl.patientId = '"+patientId+"' and episodeDetailsTbl.episodeId is null").list();
			session.getTransaction().commit();
			Iterator it			=	queryobjList.iterator();
			while (it.hasNext()) {
				BookBedTbl bed 	= 	(BookBedTbl)it.next();
				bedValue		=	bed.getMasterBedTbl().getBedName()+","+bed.getMasterRateTypeTbl().getRateTypeId()+","+bed.getBookingId()+","+bed.getMasterRateTypeTbl().getPriorityZone();
				
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return bedValue;
	}
	/**
	 * getting service Details through AJAX(Episode)
	 * @param serviceId
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public String getServiceListAjax(String service,String username) {
		
		String serv				= 	"";
		ArrayList list			=	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list				= 	(ArrayList)session.createQuery("SELECT materialServiceId,materialServiceDesc FROM MasterMaterialServiceHeaderTbl WHERE masterLocationTbl.locationId = (SELECT masterLocationTbl.locationId FROM UserProfilesTbl WHERE userName= '"+username+"') AND materialServiceDesc like '"+service+"%'").list();
			if(list != null && list.size() > 0) {
				Iterator it			=	list.iterator();
				while(it.hasNext()) {
					Object[] bean	=	(Object[])it.next();
					serv		=	serv+"<li style=\"border-bottom-color:#7F0000; line-height:20px;border-bottom:1px solid; list-style-type:none; text-align:left; cursor:pointer\" onclick=fill('"+String.valueOf(bean[0])+"');>&nbsp;"+String.valueOf(bean[1])+"</li>";
				}
			} else {
				serv			=	serv+"<li style=\"border-bottom-color:#7F0000; line-height:20px;border-bottom:1px solid; list-style-type:none; text-align:left; cursor:pointer\" onclick=fill('');>&nbsp; No service Details</li>";
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return serv;
	}
	
	/**
	 * getting Employees id and name in Hashtable by Emp Type(current Date Roaster employees)
	 * @param ServiceGroupId
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getEmpListByEmpType(String empType) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("SELECT rosterHeaderTbl.empDetailsTbl.employeeId,rosterHeaderTbl.empDetailsTbl.firstName FROM RosterDetailedTbl WHERE date=current_date AND rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empDesc like '%"+empType+"%' " +
										" AND rosterHeaderTbl.empDetailsTbl.employeeId NOT IN (SELECT empDetailsTblBySurgeonId.employeeId FROM OtShedulingTbl WHERE operationDate='"+getCurrentServerDate()+"')" +
										" AND rosterHeaderTbl.empDetailsTbl.employeeId NOT IN (SELECT empDetailsTblByAnesthetisticId.employeeId FROM OtShedulingTbl WHERE operationDate='"+getCurrentServerDate()+"')" +
										" AND rosterHeaderTbl.empDetailsTbl.employeeId NOT IN (SELECT empDetailsTblByTechnicianId.employeeId FROM OtShedulingTbl WHERE operationDate='"+getCurrentServerDate()+"')" +
										" AND rosterHeaderTbl.empDetailsTbl.employeeId NOT IN (SELECT empDetailsTblByNurseId.employeeId FROM OtShedulingTbl WHERE operationDate='"+getCurrentServerDate()+"')");
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Long.parseLong(String.valueOf(bean[0])));
				ht.put(Long.parseLong(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * getting Services id and name in Hashtable For OT (Service Group in 1011,1012 procedures,surgical procedures)
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getServiceListForOT() {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("SELECT materialServiceId,materialServiceDesc FROM MasterMaterialServiceHeaderTbl WHERE masterServiceMaterialGroupTbl.serviceMaterialGroupId  in (1011,1012) order by materialServiceDesc asc");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Long.parseLong(String.valueOf(bean[0])));
				ht.put(Long.parseLong(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * checking Drug Valid or Not
	 * @param drugId
	 * @return
	 */
	public boolean drugValid(int drugId) {
		
		boolean flag	 		= 	false;
		ArrayList list			=	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list				= 	(ArrayList)session.createQuery("from MasterMaterialServiceHeaderTbl where materialServiceId="+drugId+"").list();
			if(list != null && list.size() > 0) {
				flag 			= 	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			flag	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * getting Drug Details from DrugId
	 * @param drugId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getDrugDetails(Integer drugId,int locationId,int storeId) {
		
		String drug				= 	"no,";
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdfDB	=	new SimpleDateFormat("yyyy-MM-dd");
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery1 	=  " SELECT i.materialDocumentId,g.lineItemNo," +
			" g.masterMaterialServiceHeaderTbl.materialServiceId,g.masterMaterialServiceHeaderTbl.materialServiceDesc," +
			" m.manufacturerName,m.manufacturerPrefix,m.scheduled," +
			" (i.quantity-i.issueQuantity),g.batchNo,i.expDate,c.price," +
			" (select cr.rateAmount from ConditionRecordsServiceTbl cr where cr.masterConditionTypesTbl.conditionTypesId=1003 and cr.masterPayerPlanTbl.payerPlanId=1001 and cr.masterMaterialServiceHeaderTbl.materialServiceId="+drugId+"),i.masterLocationTbl.locationId,i.masterStoreTbl.storeId " +
			" FROM GoodsReceiveItemTbl g, InventoryBatchTbl i,ConditionRecordsServiceTbl c , MasterMaterialPharmacyTbl m" +
			" WHERE g.masterMaterialServiceHeaderTbl.materialServiceId = i.masterMaterialServiceHeaderTbl.materialServiceId " +
			" AND g.masterMaterialServiceHeaderTbl.materialServiceId = m.masterMaterialServiceHeaderTbl.materialServiceId" +
			" AND g.masterMaterialServiceHeaderTbl.materialServiceId = c.masterMaterialServiceHeaderTbl.materialServiceId " +
			" AND c.masterPayerPlanTbl.payerPlanId=1001 AND i.expDate > current_date " +
			" AND i.batchNo = g.batchNo AND i.quantity!=i.issueQuantity" +
			" AND c.price != 0.00" +
			" AND g.masterMaterialServiceHeaderTbl.materialServiceId="+drugId+"";
			if(locationId!=0){
				hqlQuery1		=	hqlQuery1+" and i.masterLocationTbl.locationId="+locationId+"";
			}
			if(storeId!=0){
				hqlQuery1		=	hqlQuery1+" and i.masterStoreTbl.storeId ="+storeId+"";
			}
			hqlQuery1=hqlQuery1+"group by i.materialDocumentId ";
			Query queryobj1 	= 	session.createQuery(hqlQuery1);	
			Iterator it1		=	queryobj1.iterate();
			while (it1.hasNext()) {
				String discount	=	"";
				Object[] obj1	=	(Object[])it1.next();
				if(obj1[11]!=null){
					discount	=	obj1[11].toString();
				}
				if(drug.equals("no,")) {
					drug		=	obj1[0].toString()+"#"+obj1[1].toString()+"#"+obj1[2].toString()+"#"+obj1[3].toString()+"#"+obj1[4].toString()+"#"+obj1[5].toString()+"#"+obj1[6].toString()+"#"+obj1[7].toString()+"#"+obj1[8].toString()+"#"+sdf.format(sdfDB.parse(obj1[9].toString()))+"#"+obj1[10].toString()+"#"+discount+"#"+obj1[12].toString()+"#"+obj1[13].toString();
				} else {
					drug		=	drug+","+obj1[0].toString()+"#"+obj1[1].toString()+"#"+obj1[2].toString()+"#"+obj1[3].toString()+"#"+obj1[4].toString()+"#"+obj1[5].toString()+"#"+obj1[6].toString()+"#"+obj1[7].toString()+"#"+obj1[8].toString()+"#"+sdf.format(sdfDB.parse(obj1[9].toString()))+"#"+obj1[10].toString()+"#"+discount+"#"+obj1[12].toString()+"#"+obj1[13].toString();
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return drug;
	}
	
	/**
	 * getting Vendor Account Group Current Running Number
	 * @param vagId
	 * @return
	 *  author Phanikumar Pullabhatla
	 */
	public String getVendorAGCurrentRunningNumber(int vagId) {
		
		String nextNumber		=	null;
		MasterVendorAccountGroupTbl vag	=	new MasterVendorAccountGroupTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			vag					=	(MasterVendorAccountGroupTbl)session.createQuery(" from MasterVendorAccountGroupTbl where vagId="+vagId+"").uniqueResult();	
			session.getTransaction().commit();
			if(vag != null) {
				if(vag.getCurrentNo() == 0) {
					nextNumber	=	vag.getPrefix()+vag.getFromNo();
				} else if(vag.getCurrentNo() < vag.getToNo()) {
					nextNumber	=	vag.getPrefix()+String.valueOf(vag.getCurrentNo()+1);
				}
			}
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}

	/**
	 * updating Vendor Account Group Current Running Number
	 * @param vagId
	 * @param currentNumber
	 * @return
	 */
	public boolean updateVendorAGCurrentRunningNumber(int vagId,String currentNumber) {
		
		boolean isUpdate 		= 	false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			long currentRunNo	=	Long.parseLong(currentNumber.substring(4));
			session.beginTransaction();
			Query qry 			= 	session.createQuery("update MasterVendorAccountGroupTbl set currentNo="+currentRunNo+" where vagId="+vagId+"");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpdate 			= 	true;
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpdate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpdate;
	}
	
	/**
	 * getting Customer Account Group Current Running Number
	 * @param cagId
	 * @return
	 *  author Phanikumar Pullabhatla
	 */
	public String getCustomerAGCurrentRunningNumber(int cagId) {
		
		String nextNumber		=	null;
		MasterCustomerAccountGroupTbl cag	=	new MasterCustomerAccountGroupTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			cag					=	(MasterCustomerAccountGroupTbl)session.createQuery(" from MasterCustomerAccountGroupTbl where cagId="+cagId+"").uniqueResult();	
			session.getTransaction().commit();
			if(cag != null) {
				if(cag.getCurrentNo() == 0) {
					nextNumber	=	cag.getPrefix()+cag.getFromNo();
				} else if(cag.getCurrentNo() < cag.getToNo()) {
					nextNumber	=	cag.getPrefix()+String.valueOf(cag.getCurrentNo()+1);
				}
			}
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}

	/**
	 * updating Customer Account Group Current Running Number
	 * @param cagId
	 * @param currentNumber
	 * @return
	 */
	public boolean updateCustomerAGCurrentRunningNumber(int cagId,String currentNumber) {
		
		boolean isUpdate 		= 	false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			long currentRunNo	=	Long.parseLong(currentNumber.substring(4));
			session.beginTransaction();
			Query qry 			= 	session.createQuery("update MasterCustomerAccountGroupTbl set currentNo="+currentRunNo+" where cagId="+cagId+"");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpdate 			= 	true;
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpdate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpdate;
	}

	public String getDocNumberFromDocType(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	((Byte)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult()).toString();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	
	// end of phani methods
	
	/**
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @return ht
	 */
	public Hashtable getMasterTableIdsAndNames(String id,String desc,String tableName,String column_name,Long criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}	
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");     
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	public ArrayList getBannerDetails(String patientId,String EpisodeId,String date){
		ArrayList list 				=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			String qry="select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName), "+
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeId,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterBedTbl.bedName,(select t.tagType from EpisodeTagTbl t where t.patientDetailsTbl.patientId = e.patientDetailsTbl.patientId),concat(e.empDetailsTbl.masterTitleTbl.titleDesc,' ',e.empDetailsTbl.firstName,' ',e.empDetailsTbl.middleName,' ',e.empDetailsTbl.lastName) from EpisodeDetailsTbl e ,BookBedTbl b where e.patientDetailsTbl.patientId=b.patientDetailsTbl.patientId and e.episodeId=b.episodeDetailsTbl.episodeId and "+
					" e.status='open' and date(b.dateTo)>='"+date+"' and date(b.dateFrom)<='"+date+"' and  e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+EpisodeId+"'";
			list=(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList getBannerRisks(String patId) {
		ArrayList list=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list = (ArrayList)session.createQuery("from PatientFamilyHistoryTbl p where p.patientDetailsTbl.patientId='"+patId+"'").list(); 
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
			return list;
	}
	public Hashtable getMasterTableIdsAndNamesByStringCriteria(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null ){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getMasterTableIdsAndNamesByStringAndStringCriteria(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null ){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getMasterTableIdsAndNamesByStringAndThreeStringCriteria(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1,String column_name2,String criteria2 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null ){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+"='"+criteria2+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getEpisodePayerPlanTableIdsAndNames(String patientId,String episodeId){
		
		Hashtable ht = new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String hqlQuery 		= 	" select episodePayerPlanId,msCustomerSpTbl.name1,msCustomerSpTblByTariff.name1 from EpisodePayerPlanTbl where patientDetailsTbl.patientId='"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer='0'";
			Query queryobj = session.createQuery(hqlQuery);
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(bean[0].toString());
				ht.put(bean[0].toString(), String.valueOf(bean[1])+"-->"+String.valueOf(bean[2]));
			}
			
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getMasterTableIdsAndNamesByStringAndStringCriteria1(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null ){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.activePayer='1'");

			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	public String isSlotsAvailableforGeneralSchedule(String slotDate,Long resourceid,Integer activityid,String rosterID){
		String statusFlag=" ";
		try{
			ArrayList scheduleList=new ArrayList();
			ArrayList timeList=new ArrayList();		
			BookScheduleDAO otDao = new BookScheduleDAO();
			scheduleList	=	otDao.scheduleTimeDetailsforGeneralSchedule(slotDate,resourceid,activityid,rosterID);
			Iterator it1 = scheduleList.iterator();
			while(it1.hasNext()){
				RosterDetailedTbl bookvo= (RosterDetailedTbl)it1.next(); 			
				int i=Integer.parseInt(bookvo.getRosterHeaderTbl().getMaxPatients().toString());				
				SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");				
				String frTime = sdf.format(bookvo.getFromTime());
				String tTime = sdf.format(bookvo.getToTime());
				timeList=otDao.slotListforGeneralSchedule(frTime,tTime,i);
					
				ArrayList statusList = new ArrayList();
				for(int ki=0;ki<timeList.size()-1;ki++){
					String status = "";
					String fromTime="",toTime="";
					String status1="";
					Iterator statusIt=scheduleList.iterator();
					if(statusIt.hasNext()){
						RosterDetailedTbl time=(RosterDetailedTbl)statusIt.next();
						fromTime=time.getFromTime().toString();
						toTime=time.getToTime().toString();
						status1=time.getStatus().toString();
						if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
							if(status1.equalsIgnoreCase("cancel")) {
								status="Available";
							}else {
								status=status1;
							}
							statusList.add(status);	
						}
						else{
							status="Available";
							statusList.add(status);
						}
					}
					else{
						status="Available";	
						statusList.add(status);
					}
				}
				for(int j=0;j<statusList.size();j++){
					if(statusList.get(j).toString().equalsIgnoreCase("Available")){
						statusFlag = "Available";		
						break;	
					}
					else
					statusFlag = "Booked";	
				}							
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
	    }
		return statusFlag; 
	}
	public String isSlotsAvailable(String slotDate) {
		String statusFlag="Booked";
		try{
			ArrayList scheduleList		=	new ArrayList();
			ArrayList timeList			=	new ArrayList();
			OTBookingStatusDAO otDao	=	new OTBookingStatusDAO();			
			timeList					=	otDao.slotList("06:00 am","10:00 pm");
			scheduleList				=	otDao.scheduleTimeDetails(slotDate,"");	
			ArrayList statusList = new ArrayList();
			for(int ki=0;ki<timeList.size()-1;ki++){
				String status = "";
				String fromTime="",toTime="";
				String status1="";
				Iterator statusIt=scheduleList.iterator();
				if(statusIt.hasNext()){
					OtShedulingTbl time=(OtShedulingTbl)statusIt.next();
					fromTime	=	time.getStartTime();
					toTime		=	time.getEndTime();
					status1=time.getStatus();
					if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
						if(status1.equalsIgnoreCase("cancel"))
							status="Available";
						else
							status=status1;
						//scheduleId	=	time.getOtShedulingId();
						statusList.add(status);						
					}
					else{
						status="Available";
						statusList.add(status);
					}
				}
				else{
					status="Available";	
					statusList.add(status);
				}
			}
			for(int i=0;i<statusList.size();i++){
				if(statusList.get(i).toString().equalsIgnoreCase("Available")){
					statusFlag = "Available";		
					break;	
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
	    }
		return statusFlag; 
	}
	
	public String isSlotsAvailableWith24HrsFormat(String slotDate) {
		String statusFlag="Booked";
		try{
			ArrayList scheduleList		=	new ArrayList();
			ArrayList timeList			=	new ArrayList();
			OTBookingStatusDAO otDao	=	new OTBookingStatusDAO();			
			timeList					=	otDao.slotListWith24HrsFormat("06:00 am","10:00 pm");
			scheduleList				=	otDao.scheduleTimeDetails(slotDate,"");	
			ArrayList statusList = new ArrayList();
			for(int ki=0;ki<timeList.size()-1;ki++){
				String status = "";
				String fromTime="",toTime="";
				String status1="";
				Iterator statusIt=scheduleList.iterator();
				if(statusIt.hasNext()){
					OtShedulingTbl time=(OtShedulingTbl)statusIt.next();
					fromTime	=	time.getStartTime();
					toTime		=	time.getEndTime();
					status1=time.getStatus();
					if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
						if(status1.equalsIgnoreCase("cancel"))
							status="Available";
						else
							status=status1;
						//scheduleId	=	time.getOtShedulingId();
						statusList.add(status);						
					}
					else{
						status="Available";
						statusList.add(status);
					}
				}
				else{
					status="Available";	
					statusList.add(status);
				}
			}
			for(int i=0;i<statusList.size();i++){
				if(statusList.get(i).toString().equalsIgnoreCase("Available")){
					statusFlag = "Available";		
					break;	
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
	    }
		return statusFlag; 
	}
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getDescFromId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmpDetailsTbl") || tableName.equalsIgnoreCase("PatientDetailsTbl") )){
				Object obj[] = (Object[])session.createQuery("select c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();
				if(obj.length>=1 && obj[0]!=null){
					desc = obj[0].toString();
				}
				if(obj.length>=2 && obj[1]!=null){
					desc = desc+" "+obj[1].toString();
				}
				if(obj.length>=3 && obj[2]!=null){
					desc = desc+" "+obj[2].toString();
				}
				if(obj.length>=4 && obj[3]!=null){
					desc = desc+" "+obj[3].toString();
				}
			}else{
				desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	/**
     * @param patientId. 
     * @return String episodeType .
     */
	public String getEpisodeTypeFromId(String id,String epiId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	(String)session.createQuery("select c.episodeType from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeId='"+epiId+"' and c.status='open'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @return services list
	 */
	public ArrayList getServiceList(String patid, String epiid){
		ArrayList list = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String sql ="select a.serviceRenderedId from EpisodeServiceRenderedTbl a where a.serviceRenderedId not in (select episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl where patientDetailsTbl.patientId='"+patid+"' and episodeDetailsTbl.episodeId='"+epiid+"') and a.patientDetailsTbl.patientId='"+patid+"' and a.episodeDetailsTbl.episodeId='"+epiid+"'";
			list=(ArrayList)session.createQuery(sql).list();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public Integer getDiscountIsMultiple(String patid, String epiid){
		Integer isMultiple = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			isMultiple=(Integer)session.createQuery("select e.isMultipleDiscount from DiscountHeaderTbl e where e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isMultiple;
	}
	
	public String getDiscountIDByPatientId(String patid, String epiid){
		String serviceID = "";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			 session.beginTransaction();
			 String sql = "select e.discountHeaderTbl.discountId FROM EpisodeServiceRenderedTbl e where e.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"') and  e.patientDetailsTbl.patientId='"+patid+"' and e.episodeDetailsTbl.episodeId='"+epiid+"'";
			 serviceID = (String)session.createQuery(sql).uniqueResult();
			 session.getTransaction().commit();
		 }catch (Exception e) {	
			 printStackTraceMessage(e);
			 log.error(e);
			 session.getTransaction().rollback();
		 }finally{
			 if(session.isOpen()){session.close();}
		 }
		 return serviceID;
	}
	
	/**Akshat
	 * getting diet Types
	 * @param patientId
	 * @return
	 * 
	 */
	public Hashtable getDietTypeByFlag(String id,String desc,String tableName,String column_name,String criteria,String column_name1,byte criteria1) {
				
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && !criteria.equals("") && column_name1 != null && !column_name1.equals("")  ) {
				queryBuf.append(" where c."+column_name+"='"+criteria+"' and c."+column_name1+"='"+criteria1+"' ");			    
			}else if(column_name != null && !column_name.equals("") && criteria != null && !criteria.equals("") && column_name1 != null && !column_name1.equals("") ) {
				queryBuf.append(" where c."+column_name+"='"+criteria+"' and c."+column_name1+"='"+criteria1+"' and c."+id+" not in ('1014','1015') ");//Removing normal and soft diet			    
			}
			
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	
	public Hashtable getDietTypeByFlagForDite(String id,String desc,String tableName,String column_name) {
				
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**Akshat
	 * getting Bed Details from Patient Id and episodeId in Dietitian Worklist
	 * @param patientId
	 * @return
	 * 
	 */
	public String getBedDetailsForDietitianWL(String patientId,String episodeId) {
		
		String bedValue="";
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			ArrayList queryobjList 		= 	(ArrayList)session.createQuery("from BookBedTbl where patientDetailsTbl.patientId = '"+patientId+"' and episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			session.getTransaction().commit();
			Iterator it			=	queryobjList.iterator();
			while (it.hasNext()) {
				BookBedTbl bed 	= 	(BookBedTbl)it.next();
				bedValue		=	bed.getMasterBedTbl().getBedName()+","+bed.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+","+bed.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc();
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return bedValue;
	}
	
	/**Akshat
     * @param  .
     * @return userList.
     */
	public ArrayList<String> getUsersListWhileLogin(){
		ArrayList<String> list		 		= 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList<String>)session.createQuery("select userName from UserProfilesTbl where UPPER(status)='ACTIVE' ").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**Akshat
	 * 
	 * @param patientId
	 * @return
	 * 
	 */
	public ArrayList searchMaterialsForSale(String patientId,String frmDate,String toDate,String matId) {
		
		ArrayList list  = new ArrayList();
		List<EpisodeServiceRenderedTbl> list1	=	null;
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId in ('1002','1005','1007','1008' ,'1009','1010','1011','1012','1014') and UPPER(e.captureFrom)='GENERALORDER' ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId = '"+patientId+"' ");
			}
			if(frmDate!=null && !frmDate.equals("") && toDate != null && !toDate.equals("")){
				queryBuf.append(" and  "+getDateFunction()+"(e.generatedDate) between '"+sdf.format(sdf1.parse(frmDate))+"' and '"+sdf.format(sdf1.parse(toDate))+"'");
			}
			if(matId!=null && !matId.equals("")){
				queryBuf.append(" and  e.msMatServiceHeaderSpTbl.materialServiceSpId= '"+matId+"'");
			}
			queryBuf.append(" order by e.generatedDate desc ");
			String hqlQuery 		= 	queryBuf.toString();
			
			list1					=	session.createQuery(hqlQuery).list();
			String patId = "";
			String bedValue = "";
			String bedName = "";
			String nursingStationName = "";
			String epType = "";
			for (EpisodeServiceRenderedTbl ep : list1) {
				epType = ep.getEpisodeDetailsTbl().getEpisodeType();
				if((epType.equals("ipd")||epType.equals("dac")||epType.equals("emg")) && ( patId.equals("") || !patId.equals(ep.getPatientDetailsTbl().getPatientId()))){
					bedValue = getBedDetailsForDietitianWL(ep.getPatientDetailsTbl().getPatientId(), ep.getEpisodeDetailsTbl().getEpisodeId());
					if(bedValue!=null && !bedValue.equals("")){
						String arr[]	=	bedValue.split(",");
						if(arr!=null && arr.length>0 && arr[0]!=null){
							bedName = arr[0];
						}
						if(arr!=null && arr.length>1 && arr[1]!=null){
							nursingStationName = arr[1];
						}
					}else{
						bedName = "";
						nursingStationName = "";
					}
					patId = ep.getPatientDetailsTbl().getPatientId();
				} else if(!epType.equalsIgnoreCase("ipd") ||!epType.equalsIgnoreCase("dac") ||!epType.equalsIgnoreCase("emg")){
					bedName = "";
					nursingStationName = "";
				}
				ep.setBedName(bedName);
				ep.setNursingStationName(nursingStationName);
				list.add(ep);
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	/**Akshat
	 * @param patid
	 * @param epiid
	 * @return services list
	 */
	public boolean getPreviousOTSlots(int activityArea,java.util.Date reqDate,String frmTime, String toTime,String patId){
		ArrayList list 			=	null;
		boolean flag			=	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(getDateFormat());
		try{
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("from OtRequestDetailsTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.reqDate)='"+sdf.format(reqDate)+"' and" +
					" a.status!='Cancel' and (('"+frmTime+"' between a.reqTime and a.estimatedTime) or ('"+toTime+"' between a.reqTime and a.estimatedTime) or (a.reqTime>='"+frmTime+"' and a.estimatedTime<='"+toTime+"')) ");
			
			if(patId!=null && !patId.equals("")){
				
				queryBuf.append(" and a.patientDetailsTbl.patientId!='"+patId+"'");
			}
			String sql	=	queryBuf.toString();
			
			list=(ArrayList)session.createQuery(sql).list();
			
			if(list.size()>0){
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	
	/**
	 * @param serID
	 * @return discountid
	 */
	public String getDiscountIDBySerRendID(int serID){
		  String serviceID = "";
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		  try{
			 session.beginTransaction();
			 String sql = "select discountHeaderTbl.discountId FROM EpisodeServiceRenderedTbl where serviceRenderedId="+serID+"";
			 serviceID = (String)session.createQuery(sql).uniqueResult();
			 session.getTransaction().commit();
		 }catch (Exception e) {	
			 printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		 }finally{
			if(session.isOpen()){session.close();}
		 }
		 return serviceID;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return paid amount
	 */
	public String getPaidAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		  String paidamt = "";
		  double amt=0;
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		  String sql = "select p.amountReceived from PatientPaymentHeaderTbl p where p.billNo='"+billno+"' and p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"'";
		  try{
			  session.beginTransaction();
			  Object uniqueResult = session.createQuery(sql).uniqueResult();
			  if(uniqueResult != null){
				  amt = (Double) uniqueResult;
				  
			  }
			  paidamt=String.valueOf(amt);
			  session.getTransaction().commit();
		  }catch (Exception e) {	
			  printStackTraceMessage(e);
			  log.error(e);
			  session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
		  return paidamt;
	}
	public String getPaidAmtByPatidEpidReceiptNo(String patid,String epiid,String billno){
		  String paidamt = "";
		  double amt=0;
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		   String  sql = "select p.totalAmount from PaymentDetailsTbl p where p.receiptId='"+billno+"' and p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"'";
		 
		  try{
			  session.beginTransaction();
			  amt=(Double)session.createQuery(sql).uniqueResult();
			  paidamt=String.valueOf(amt);
			  session.getTransaction().commit();
		  }catch (Exception e) {	
			  printStackTraceMessage(e);
			  log.error(e);
			  session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
		  return paidamt;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return diascount
	 */
	public String getDiscountAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Double disctamt = 0.00;
		String disAmt="";
		String sql = "select sum(a.discountAmount) from DiscountServiceDetailsTbl a where a.discountHeaderTbl.paymentDetailsTbl.receiptId='"+billno+"' and a.discountHeaderTbl.patientDetailsTbl.patientId='"+patid+"' and a.discountHeaderTbl.episodeDetailsTbl.episodeId='"+epiid+"' and a.episodeServiceRenderedTbl.paymentFlag='1'";
		try{
			session.beginTransaction();
			disctamt=(Double)session.createQuery(sql).uniqueResult();
			if(disctamt!=null){
				disAmt=disctamt.toString();
			}else{
				disAmt = "0.00";
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return disAmt;
	}
	public String getDiscountAmountByReceiptNo(String patid,String epiid,String receiptno){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Double disctamt = 0.00;
		String disAmt="";
		String sql = "select a.totalDiscountAmount from DiscountHeaderTbl a where a.paymentDetailsTbl.receiptId='"+receiptno+"' and a.patientDetailsTbl.patientId='"+patid+"' and a.episodeDetailsTbl.episodeId='"+epiid+"'";
		try{
			session.beginTransaction();
			disctamt=(Double)session.createQuery(sql).uniqueResult();
			if(disctamt!=null){
				disAmt=disctamt.toString();
			}else{
				disAmt = "0.00";
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return disAmt;
	}
	public String getDiscountAmountByAuthNo(String patid,String epiid,String authId){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Double disctamt = 0.00;
		String disAmt="";
		String sql = "select a.totalDiscountAmount from DiscountHeaderTbl a where a.authorizeHeaderTbl.authorizeHeaderId='"+authId+"' and a.patientDetailsTbl.patientId='"+patid+"' and a.episodeDetailsTbl.episodeId='"+epiid+"' and a.paymentDetailsTbl.receiptId is null";
		try{
			session.beginTransaction();
			disctamt=(Double)session.createQuery(sql).uniqueResult();
			if(disctamt!=null){
				disAmt=disctamt.toString();
			}else{
				disAmt = "0.00";
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return disAmt;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return total amount
	 */
	public String getTotalAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String totamt = "";
		ArrayList list=new ArrayList();
		String sql = "select sum(p.payAmount) from PaymentServiceDetailsTbl p where  p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' and p.patientPaymentHeaderTbl.billNo='"+billno+"'";
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery(sql).list();
			if(list!=null && list.size()>0){
				totamt=list.get(0).toString();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		return totamt;
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @return amount
	 */
	public double getSGAmt(String patid, String epiid,String billNo, long sgid ){
		double amt = 0.00;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double pAmt=0.00;
			pAmt=(Double)session.createQuery("select sum(p.episodeServiceRenderedTbl.quantity*p.episodeServiceRenderedTbl.servicePrice) from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' and p.episodeServiceRenderedTbl.masterServiceMaterialGroupTbl.serviceMaterialGroupId="+sgid+" and p.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			if(pAmt!=null){
				amt=pAmt;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return amt; 
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @param deptid
	 * @return amount
	 */
	public double getSGDeptAmt(String patid, String epiid,String billNo,int sgid,int deptid ){
		double amt = 0.00;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double pAmt=0.00;
			pAmt=(Double)session.createQuery("select sum(p.episodeServiceRenderedTbl.quantity*p.episodeServiceRenderedTbl.servicePrice) from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' and p.episodeServiceRenderedTbl.masterServiceMaterialGroupTbl.serviceMaterialGroupId="+sgid+" and p.episodeServiceRenderedTbl.masterDepartmentTbl.deptId="+deptid+" and p.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			if(pAmt!=null){
				amt=pAmt;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return amt; 
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @param deptid
	 * @param serID
	 * @return amount
	 */
	public double getSGDeptServiceAmt(String patid, String epiid,String billNo,int sgid,int deptid,int serID ){
		double amt = 0.00;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double pAmt=0.00;
			pAmt=(Double)session.createQuery("select sum(p.episodeServiceRenderedTbl.quantity*p.episodeServiceRenderedTbl.servicePrice) from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' and p.episodeServiceRenderedTbl.masterServiceMaterialGroupTbl.serviceMaterialGroupId="+sgid+" and p.episodeServiceRenderedTbl.masterDepartmentTbl.deptId="+deptid+" and p.episodeServiceRenderedTbl.masterMaterialServiceHeaderTbl.materialServiceId="+serID+" and p.patientPaymentHeaderTbl.billNo='"+billNo+"'").uniqueResult();
			if(pAmt!=null){
				amt=pAmt;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return amt; 
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return amount
	 */
	public double getTBAAmount(String patid,String epiid,String billno){
		double amt = 0.00;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Double pAmt=0.00;
			pAmt=(Double)session.createQuery("select sum(p.episodeServiceRenderedTbl.quantity*p.episodeServiceRenderedTbl.servicePrice) from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patid+"' and p.episodeDetailsTbl.episodeId='"+epiid+"' and  p.patientPaymentHeaderTbl.billNo='"+billno+"'").uniqueResult();
			if(pAmt!=null){
				amt=pAmt;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return amt;
	}
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getDescFromIdDate(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		java.util.Date desc         					=   null;
		String dob  = "";
		try {
			session.beginTransaction();
			desc							=	(java.util.Date)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			SimpleDateFormat sdf = new SimpleDateFormat(getDateFormat());
			if(desc != null) {
				dob = sdf.format(desc);
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return dob;
	}
	/**
	 * author Anil Kumar.T
	 * @param serviceID
	 * @return 
	 */
	public String[] getTestnLabNameFromServiceID(String serviceID){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		ArrayList list=new ArrayList();
		ArrayList tgList=new ArrayList();
		String arr[] = new String[9];
		try{
			session.beginTransaction();
		
			String qry =  " SELECT a.masterContainerTypeTbl.containerTypeId,a.masterContainerTypeTbl.containerTypeDesc," 
					+ " a.masterSpecimenVolSpTbl.specimenVolSpDesc,a.testId,a.testDesc,a.msMatServiceHeaderSpTbl.masterSpecimenSpTbl.specimenSpId," 
	   	            + "a.msMatServiceHeaderSpTbl.masterSpecimenSpTbl.specimenSpDesc FROM MasterTestTbl a" 
	   	            + " where a.msMatServiceHeaderSpTbl.materialServiceSpId = '"+serviceID+"' ";
			list=(ArrayList)session.createQuery(qry).list();
			
			
			Iterator it=list.iterator();
			while(it.hasNext()){
				Object[] obj=(Object[])it.next();
				if(obj[0]!=null){
					arr[0] = obj[0].toString();
				//	
				}
				if(obj[1]!=null){
					arr[1] = obj[1].toString();
				//	
				}
				if(obj[2]!=null){
					arr[2] = obj[2].toString();
				//	
				}
				if(obj[3]!=null){
					arr[3] = obj[3].toString();
					
				}
				if(obj[4]!=null){
					arr[4] = obj[4].toString();
					
				}
				if(obj[5]!=null){
					arr[5] = obj[5].toString();
				//	
				}
				if(obj[6]!=null){
					arr[6] = obj[6].toString();
				//	
				}
				
			}
			if(list.size()==0){
				
				String testGroupQuery="select a.masterContainerTypeTbl.containerTypeId,a.masterContainerTypeTbl.containerTypeDesc," 
		   	            + " a.masterSpecimenVolSpTbl.specimenVolSpDesc,a.testgroupId,a.testGroupDesc,a.msMatServiceHeaderSpTbl.masterSpecimenSpTbl.specimenSpId," 
		   	            + " a.msMatServiceHeaderSpTbl.masterSpecimenSpTbl.specimenSpDesc from  MasterTestgroupTbl a" 
		   	            + " where  a.msMatServiceHeaderSpTbl.materialServiceSpId ='"+serviceID+"'";
		   	     
				
				tgList=(ArrayList)session.createQuery(testGroupQuery).list();
				
				Iterator tit=tgList.iterator();
				while(tit.hasNext()){
					Object[] obj=(Object[])tit.next();
					if(obj[0]!=null){
						arr[0] = obj[0].toString();
				//		
					}
					if(obj[1]!=null){
						arr[1] = obj[1].toString();
				//		
					}
					if(obj[2]!=null){
						arr[2] = obj[2].toString();
				//		
					}
					if(obj[3]!=null){
						arr[3] = obj[3].toString();
						
					}
					if(obj[4]!=null){
						arr[4] = obj[4].toString();
						
					}
					if(obj[5]!=null){
						arr[5] = obj[5].toString();
				//		
					}
					if(obj[6]!=null){
						arr[6] = obj[6].toString();
				//		
					}
				}
				if(tgList.size()==0){
					arr[4] ="noValue";
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return arr;
	}
	
	public int getDepartment(String id){
		int deptId=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			deptId=(Integer)session.createQuery("select l.masterDepartmentTbl.deptId from MsLaboratorySpTbl l where l.laboratorySpId="+id+"").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return deptId; 
	  }
	
	/**
	 * getting serviceTimeId using Integer id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	
	public String getServiceTimeFromItemId(Integer ID) {
		
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		String desc         					=   "";
		try {
			session.beginTransaction();
			String qry       					= 	"select e.masterDietServiceTimeTbl.serviceTimeId from MasterDietItemTbl e where  e.dietItemId='"+ID+"'";
			Query objqry 						= 	session.createQuery(qry);
			ArrayList list 						=	(ArrayList) objqry.list();
			desc 	 							= 	list.get(0).toString();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		
		return desc;
	  }
	
	/**
	 * getting boolean using String id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	
	public boolean getEpisodeStatus(String patientId) {
		
		boolean isOpen = false;
		List list =null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list =session.createQuery("select episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.status='open'").list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				isOpen = true;
			}else{
				isOpen = false; 
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return isOpen;
	  }
	
	/**
	 * getting boolean using String id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	
	public boolean getPatientStatus(String patientId) {
		
		boolean isOpen = true;
		List list =null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			 list =session.createQuery(" from PatientDetailsTbl e where e.patientId='"+patientId+"'").list();
			 session.getTransaction().commit();
			 if(list!=null && list.size()!=0)
			  isOpen = true;
			 else
			  isOpen = false; 
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return isOpen;
	  }
	
	/**
	 * getting calories(int) using String id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	
	public int getCalFromDietItem1(String id) {	
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Integer desc         				=   null;
		int cal = 0;
		try {
			session.beginTransaction();
			desc							=	(Integer)session.createQuery("select calories from MasterMaterialGeneralTbl g where g.masterMaterialServiceHeaderTbl.materialServiceId=(select d.masterMaterialServiceHeaderTbl.materialServiceId from MasterDietItemTbl d where dietItemId="+id +")").uniqueResult();	
			if(desc!=0 && desc!=null){
				cal=(int)desc;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return cal;
	}
	
	/**
	 * getting id(int),icdCodeId  and  icdCodeLongDesc in ArrayList using String id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	
	public ArrayList getDiagnosisFromPatientIDD(String patid){
		
		ArrayList list = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String sql ="select a.id,a.masterIcdCodesTbl.icdCodeId,a.masterIcdCodesTbl.icdCodeLongDesc from PatientDiagnosisTbl a where  a.patientDetailsTbl.patientId='"+patid+"'";
			list=(ArrayList)session.createQuery(sql).list();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param pid
	 * @param eid
	 * @param sid
	 * @param tid
	 * @param testid
	 * @return list
	 */
	public ArrayList getImage(String pid, String eid, String sid,String tid,String testid) {
		ArrayList pathList=new ArrayList();
		ArrayList list=new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String pathQuery="select u.path from LabUploadImagesTbl u where u.patientDetailsTbl.patientId='"+pid+"' " +
							" and u.episodeDetailsTbl.episodeId='"+eid+"' and u.labSampleTbl.sampleId='"+sid+"'" +
							" and (u.masterTestgroupTbl.testgroupId="+tid+" or u.masterTestTbl.testId="+testid+")";
			pathList=(ArrayList)session.createQuery(pathQuery).list(); 
			Iterator it=pathList.iterator();
			while(it.hasNext()){
				String obj=(String)it.next();
				list.add(obj);									
			}	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public String getPaymentMode(String patientID,String epiid, String billno) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String paymentMode =    "";
		try {
			session.beginTransaction();
			paymentMode = (String)session.createQuery("select p.paymentMode from PaymentDetailsTbl p where p.patientPaymentHeaderTbl.billNo = '"+billno+"' and p.patientDetailsTbl.patientId ='"+patientID+"' and p.episodeDetailsTbl.episodeId='"+epiid+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return paymentMode; 		 
	}
	/**
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @param condition
	 * @return ht
	 */
	public Hashtable getMasterTableIdsAndNamesForGroupBy(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1,String condition ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(condition!=null && !condition.equals("")){
				queryBuf.append(" group by c."+condition+",c."+id+",c."+desc+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @param condition
	 * @return ht
	 * vijay kumar
	 * added for Radiology Test Name
	 */
	public Hashtable getRadMasterTableIdsAndNamesForGroupBy(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1,String condition ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(condition!=null && !condition.equals("")){
				queryBuf.append(" group by c."+condition+",c."+id+",c."+desc+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * author Vijay Kumar
	 * @param id
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @param condition
	 * @return ht
	 */
	public Hashtable getMasterTableIdsAndNamesForFilmTypes(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1,String condition ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(condition!=null && !condition.equals("")){
				queryBuf.append(" group by c."+condition+",c."+id+",c."+desc+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return no of images
	 */
	public ArrayList getNoImages(String id){
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		RadiologyPatientAcknowledgementTbl ack=new RadiologyPatientAcknowledgementTbl();
		try {
			session.beginTransaction();
			
			ack=(RadiologyPatientAcknowledgementTbl)session.createQuery("from RadiologyPatientAcknowledgementTbl r where r.patientAcknowledgementId='"+id+"'").uniqueResult();
			
			if(ack!=null){
				
				list=(ArrayList)session.createQuery("from RadiologyUploadImagesTbl u where u.patientDetailsTbl.patientId='"+ack.getPatientDetailsTbl().getPatientId()+"' and u.episodeDetailsTbl.episodeId='"+ack.getEpisodeDetailsTbl().getEpisodeId()+"' and u.msMatServiceHeaderSpTbl.materialServiceSpId='"+ack.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'").list();
			}
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return list;
	}
	
	/**
	 * author Govindaraju V
	 * @param id
	 * @return id,type
	 */
	
	public ArrayList getEpisodeTypeAndId(String patId) {
		ArrayList list=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list = (ArrayList)session.createQuery("select e.episodeId ,e.episodeType from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.status='open' and e.episodeType!='opd'").list(); 
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
			return list;
	}
	
	/**
	 * author Govindaraju V
	 * @param id
	 * @return list
	 */
	
	public List getBedDetailsWithDoctor(String patientId, String episodeId, String todayDate) {
		List list =null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				//list=session.createQuery("select b.masterDepartmentTbl.deptId,b.masterDepartmentTbl.departmentDesc,b.masterBedTbl.bedId,b.masterBedTbl.bedName,b.masterWardTbl.wardId,b.masterWardTbl.wardName ,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName,b.empDetailsTbl.middleName,b.empDetailsTbl.lastName  from BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' and b.dateFrom<='"+todayDate+"' and b.dateTo>='"+todayDate+"'").list();
				list=session.createQuery("select b.masterBedTbl.bedId,b.masterBedTbl.bedName,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationId,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc ,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName,b.empDetailsTbl.middleName,b.empDetailsTbl.lastName  from BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.episodeId='"+episodeId+"' and date(b.dateFrom)<='"+todayDate+"' and date(b.dateTo)>='"+todayDate+"' ").list();
				session.getTransaction().commit();
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
 	
		return list; 
	}

	
	public boolean getPatientGender(String patientId) {
		boolean isFemale = true;
		List list =null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery(" select b.patientId from PatientDetailsTbl b where b.patientId ='"+patientId+"' and b.masterGenderTbl.genderDesc='Female'" ).list();
			session.getTransaction().commit();
			if(list!=null && list.size()==1)
			isFemale = true;
			 else
			isFemale = false; 
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return isFemale;
	  }
	
	public Hashtable getDoctorsListByWard(Integer wardid ){
		
		Hashtable ht 						= 	new Hashtable();
		ArrayList listOfIds 				= 	new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 				=  " select  e.empDetailsTbl.employeeId,e.empDetailsTbl.firstName from MasterDeptDocWardTbl e where  e.masterWardTbl.wardId="+wardid;
			Query queryobj 					= 	session.createQuery(hqlQuery);			
			Iterator it						=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean				=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		
		return ht;
	}
	
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getDoseOrdered(String sugar, String insulin) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	(String)session.createQuery("select doseOrdered from MasterDiabeticSlidingScaleTbl where diabeticScaleDesc='"+insulin+"' and '"+sugar+"' between lowerLimit and upperLimit").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	/*Ani Start*/
	public EpisodePayerPlanTbl getActivePayerPlanForPatient(String patientId,String episodeId){
		
		EpisodePayerPlanTbl epd				=	null;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			epd								=	(EpisodePayerPlanTbl)session.createQuery("from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer=1").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return epd;
	}
	
	public ArrayList getReviewOfSystemsForClinicalRecordList(int deptId){
		ArrayList<MasterReviewSystemsTbl> list						=	new ArrayList<MasterReviewSystemsTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			//list						=	(ArrayList) session.createQuery("from MasterReviewSystemsTbl m where m.masterDepartmentTbl.deptId="+deptId+" order by rank asc").list();
			list						=	(ArrayList) session.createQuery("from MasterReviewSystemsTbl m  order by rank asc").list();
			
			if(list!=null && list.size()>0){
				Iterator it						=	list.iterator();
				while(it.hasNext()){
					MasterReviewSystemsTbl ros	=	(MasterReviewSystemsTbl)it.next();
					ArrayList<ReviewOfSystemsItemsTbl> itemList				=	(ArrayList<ReviewOfSystemsItemsTbl>)session.createQuery("from ReviewOfSystemsItemsTbl where masterReviewSystemsTbl.reviewSystemsId="+ros.getReviewSystemsId()+" order by description asc").list();
					ros.setReviewOfSystemsItemsTbl(itemList);
					Long	assigned			=	(Long)session.createQuery("select r.rosDeptAssgnId from RosDeptAssgnTbl r  where r.masterReviewSystemsTbl.reviewSystemsId="+ros.getReviewSystemsId()+" and r.masterDepartmentTbl.deptId="+deptId).uniqueResult();
				    if(assigned!=null){
				    	ros.setFlag(true);
				    	
				    }else{
				    	ros.setFlag(false);
				    	
				    }
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList getGeneralInstructionsForClinicalRecordList(int deptId){
		ArrayList<MasterGeneralExaminationTbl> list	=	new ArrayList<MasterGeneralExaminationTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list						=	(ArrayList<MasterGeneralExaminationTbl>) session.createQuery("from MasterGeneralExaminationTbl order by rank asc").list();
			if(list!=null && list.size()>0){
				Iterator it						=	list.iterator();
				while(it.hasNext()){
					MasterGeneralExaminationTbl gen	=	(MasterGeneralExaminationTbl)it.next();
					ArrayList itemList				=	(ArrayList)session.createQuery("from MasterGeneralExamItemsTbl where masterGeneralExaminationTbl.generalExaminationId="+gen.getGeneralExaminationId()+" order by generalExamItemsDesc asc ").list();
					gen.setMasterGeneralExamItemsTbl(itemList);
					Long	assigned			=	(Long)session.createQuery("select r.generalExamDeptAssgnId from GeneralExamDeptAssgnTbl r  where r.masterGeneralExaminationTbl.generalExaminationId="+gen.getGeneralExaminationId()+" and r.masterDepartmentTbl.deptId="+deptId).uniqueResult();
				    if(assigned!=null){
				    	gen.setFlag(true);
				    	
				    }else{
				    	gen.setFlag(false);
				    	
				    }
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	/*Anil End*/	
	/**
	 * author Anil Kumar.T
	 * @param patId
	 * @return list of alergens
	 */
	public String getListOfAllergens(String patId) {
		String name="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		ArrayList list						= 	new ArrayList();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from AllergyDetailsTbl a where a.patientDetailsTbl.patientId='"+patId+"' and a.status='open'").list();
			if(list!=null && list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					AllergyDetailsTbl algy=(AllergyDetailsTbl)it.next();
					if(name.equals("")){
						name=algy.getMasterAllergenTbl().getAllergenDesc();
					}else{
						name=name+","+algy.getMasterAllergenTbl().getAllergenDesc();
					}
				}
				
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return name;
	}
	
	public long getGenericIdFromMaterialId(int matServiceId) {
		long genericId						=	0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list						 =	session.createQuery("select genericId from MasterMaterialPharmacyTbl where masterMaterialServiceHeaderTbl.materialServiceId="+matServiceId+"").list();	
			for (int i = 0; i < list.size(); i++) {
				if(list.get(i)!=null){
					genericId		=	Long.parseLong(list.get(i).toString());
				}
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return genericId;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     * author Jayasree.Y
     */
	public Hashtable getSurgeonListByDept(Integer deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select m.employeeId,m.firstName from EmpDetailsTbl m where m.masterDepartmentTblByDeptId.deptId="+deptId+" and m.masterEmpTypeTbl.empFlag='Surgeon' group by m.employeeId,m.firstName");
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**Akshat
	 * @param deptId
	 * @return
	 */
	public Hashtable getAnesthesiologistListByDept(Integer deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry="select m.employeeId,m.firstName from EmpDetailsTbl m where m.masterEmpTypeTbl.empFlag='Anesthetist' ";
			if(deptId!=null && deptId!=0){
				qry=qry+" and  m.masterDepartmentTblByDeptId.deptId="+deptId+"";
			}
			qry=qry+" group by m.employeeId,m.firstName";
			Query queryobj 			= 	session.createQuery(qry);
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     * author Jayasree.Y
     */
	public Hashtable getSurgeonListForOT(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select m.employeeId,m.masterTitleTbl.titleDesc,m.firstName,m.middleName,m.lastName from EmpDetailsTbl m where m.masterEmpTypeTbl.empTypeId=1087 and lower(m.employementStatus) ='active' order by firstName asc ");//Modified by Sandeep for FullName
			Iterator it				=	queryobj.iterate();
			String fullname = "";
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>=2 && bean[1]!=null){
					fullname = bean[1].toString();
				}
				if(bean.length>=3 && bean[2]!=null){
					fullname = fullname+" "+bean[2].toString();
				}
				if(bean.length>=4 && bean[3]!=null){
					fullname = fullname+" "+bean[3].toString();
				}
				if(bean.length>=5 && bean[4]!=null){
					fullname = fullname+" "+bean[4].toString();
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullname);
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     * author Vijay Kumar.M
     */
	public Hashtable getAllEmployeeList(Integer deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select m.employeeId,m.masterTitleTbl.titleDesc,m.firstName,m.middleName,m.lastName from EmpDetailsTbl m where m.masterDepartmentTblByDeptId.deptId="+deptId+"  group by m.employeeId,m.masterTitleTbl.titleDesc,m.firstName,m.middleName,m.lastName");
			Iterator it				=	queryobj.iterate();
			String fullname = "";
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>=2 && bean[1]!=null){
					fullname = bean[1].toString();
				}
				if(bean.length>=3 && bean[2]!=null){
					fullname = fullname+" "+bean[2].toString();
				}
				if(bean.length>=4 && bean[3]!=null){
					fullname = fullname+" "+bean[3].toString();
				}
				if(bean.length>=5 && bean[4]!=null){
					fullname = fullname+" "+bean[4].toString();
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullname);
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     * author Vijay Kumar.M
     */
	public Hashtable getLabParamList(Integer testId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			Query queryobj 			= 	session.createQuery("select m.masterTestParametersTbl.testParamId,m.masterTestParametersTbl.parameterLongDesc from AssignParametersTbl m where m.masterTestTbl.testId="+testId+" ");
			Iterator it				=	queryobj.iterate();
			
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), bean[1].toString());
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	/**Akshat
	 * @param deptId
	 * @return
	 */
	public Hashtable getAnesthesiologistListForOT(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry="select  m.employeeId,m.masterTitleTbl.titleDesc,m.firstName,m.middleName,m.lastName from EmpDetailsTbl m where m.masterEmpTypeTbl.empFlag='Anesthetist' and lower(m.employementStatus) ='active' order by firstName asc ";
			Query queryobj 			= 	session.createQuery(qry);
			Iterator it				=	queryobj.iterate();
			String fullName = "";
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>=2 && bean[1]!=null){
					fullName = bean[1].toString();
				}
				if(bean.length>=3 && bean[2]!=null){
					fullName = fullName+" "+bean[2].toString();
				}
				if(bean.length>=4 && bean[3]!=null){
					fullName = fullName+" "+bean[3].toString();
				}
				if(bean.length>=5 && bean[4]!=null){
					fullName = fullName+" "+bean[4].toString();
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//In my sql you have change the format
	public Hashtable getOtSchSurgeonList(String aID,String date,String ft,String tt){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			//Added by aswini
			String qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.masterEmpTypeTbl.empFlag='Surgeon'"+					
		    	" and e.employeeId not in (select distinct s.empDetailsTblBySurgeonId.employeeId from OtShedulingTbl s where "+getDateFunction()+"(s.operationDate)='"+date+"' and " +
				"s.startTime<='"+ft+"' and s.endTime>='"+tt+"' and s.status!='cancel') order by e.firstName asc ";
			
			Query queryobj 			= 	session.createQuery(qry);			
			
			Iterator it				=	queryobj.iterate();
			
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return ht; 
	}
	public Hashtable getOtSchNurseList(String aID,String date,String ft,String tt){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
		
			//modified by sagar for remove filtr for ot nurse
			String qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.masterEmpTypeTbl.empFlag='Nurse' order by e.firstName asc ";
			Query queryobj 			= 	session.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}

			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return ht; 
	}
	public Hashtable getOtSchTechnicianList(String aID,String date,String ft,String tt){  
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			//modified by sagr for remove filter fro ot trechnician
			String qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.masterEmpTypeTbl.empFlag='OT Technician' order by e.firstName asc";
			Query queryobj 			= 	session.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht; 
	}
	public Hashtable getOtSchAnesthetisticList(String aID,String date,String ft,String tt){   
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			//Added by Aswini
			String qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.masterEmpTypeTbl.empFlag='Anesthetist' "+		    		
				"and e.employeeId not in (select distinct s.empDetailsTblByAnesthetisticId.employeeId from OtShedulingTbl s where "+getDateFunction()+"(s.operationDate)='"+date+"' and " +
				"s.startTime<='"+ft+"' and s.endTime>='"+tt+"' and s.status!='cancel') order by e.firstName asc";
			Query queryobj 			= 	session.createQuery(qry);			
			
			Iterator it				=	queryobj.iterate();
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return ht; 
	}
	
	/**
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getAntiDoseOrdered(String inr, String drug) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	(String)session.createQuery("select doseOrdered from MasterAnticoagulantSlidingScaleTbl where anticoagulantSlidingScaleDesc='"+drug+"' and '"+inr+"' between lowerLimit and upperLimit").uniqueResult();	
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return desc;
	}
	/** Anil Kumar T
     * @param getting Service Entity Desc from Id .
     * @return HashTable.
     */
	public Hashtable getServiceEntityByProfitHierarchy(int id ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"select s.masterServiceEntityTbl.serviceEntityId,s.masterServiceEntityTbl.serviceEntityDesc from SeGroupAssignmentTbl s,ProfitCenterHierarchyAssignmentTbl p where s.masterGroupTbl.groupId=p.masterGroupTbl.groupId and p.masterProfitCenterHierarchyTbl.profitCenterHierarchyId="+id+"";
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Cost Center Hierarchy Desc from Id .
     * @return HashTable.
     */
	public Hashtable getccHierarchyControlAreaId(int id ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		=	" select c.masterCostCenterHierarchyTbl.costCenterHierarchyId,c.masterCostCenterHierarchyTbl.costCenterHierarchyDesc from CcHierarchyGroupAssignmentTbl c,SeGroupAssignmentTbl s,MasterControlAssgnmtTbl m where "+
										" c.masterGroupTbl.groupId=s.masterGroupTbl.groupId and s.masterServiceEntityTbl.serviceEntityId=m.masterServiceEntityTbl.serviceEntityId and m.masterControlAreaTbl.controlAreaId="+id+""; 	
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Profit Center Desc from Id .
     * @return HashTable.
     */
	public Hashtable getprofitCenterControlAreaId(int id ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	null;
		try {
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hqlQuery 		=	"select p.masterProfitCenterTbl.profitCenterId,p.masterProfitCenterTbl.profitCenterShortDesc from ProfitCenterAssignmentTbl p,MasterControlAssgnmtTbl m where p.masterServiceEntityTbl.serviceEntityId=m.masterServiceEntityTbl.serviceEntityId and m.masterControlAreaTbl.controlAreaId="+id+""; 	
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Profit Center Desc from Id .
     * @return HashTable.
     */
	public Hashtable getCostCenterFromControlAreaId(int id ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		=	"select p.masterCostCenterTbl.costCenterId,p.masterCostCenterTbl.costCenterShortDesc from CostCenterAssignmentTbl p,MasterControlAssgnmtTbl m where p.masterServiceEntityTbl.serviceEntityId=m.masterServiceEntityTbl.serviceEntityId and m.masterControlAreaTbl.controlAreaId="+id+""; 	
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Service Entity Desc from Id .
     * @return HashTable.
     */
	public Hashtable getServiceEntityByCostHierarchy(int id ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"select s.masterServiceEntityTbl.serviceEntityId,s.masterServiceEntityTbl.serviceEntityDesc from SeGroupAssignmentTbl s,CcHierarchyGroupAssignmentTbl p where s.masterGroupTbl.groupId=p.masterGroupTbl.groupId and p.masterCostCenterHierarchyTbl.costCenterHierarchyId="+id+"";
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	public String getCurrentOTID(String patID) {
		Session session 		= 	null;
		String otID				=	"";
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			otID							=	(String)session.createQuery("select distinct p.otId from OtPoaTbl p where p.patientDetailsTbl.patientId = '"+patID+"' order by p.otId desc limit 1").uniqueResult();	
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return otID; 
	}
	/** Anil Kumar T
     * @param getting GlCode and Controlling Area Id .
     * @return list.
     */
	public ArrayList getPrimaryCostElementDesc(String glCode,int coAreaId ){
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"select g.glAccountLongDesc,g.accountType,g.glAccountId from MasterGlAccountTbl g,MasterControlAssgnmtTbl m where g.glAccountCode='"+glCode+"' and g.masterServiceEntityTbl.serviceEntityId=m.masterServiceEntityTbl.serviceEntityId and m.masterControlAreaTbl.controlAreaId="+coAreaId+"";
			list					=	(ArrayList)session.createQuery(qry).list();		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/** Anil Kumar T
     * @param getting id.
     * @return list.
     */
	public ArrayList getPrimaryCostElementDesc(long id){
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"from MasterAccountGroupTbl m where "+id+" between m.fromNo and m.toNo";
			list					=	(ArrayList)session.createQuery(qry).list();		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForCodeandDescDisplay(String id,String code,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+code+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}			
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				String value		=	String.valueOf(bean[2])+"("+String.valueOf(bean[1])+")";
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), value);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}	
	public ArrayList getOTDiagnosisInOTProcess(String patientId) {
		ArrayList list 				=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			 session.beginTransaction();
			 String qry 	= 	"from PatientDiagnosisTbl p where p.patientDetailsTbl.patientId='"+patientId+"'";
			 list 			= 	(ArrayList)session.createQuery(qry).list();	
			 session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list; 
	}
	/**
	 * @param id
	 * @param code
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria
	 * @param column_name1
	 * @param criteria1
	 * @return
	 */
	public Hashtable getMasterTableIdsCodeAndNamesForDistinct(String id,String code,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+code+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			queryBuf.append(" group by c."+id+",c."+code+",c."+desc+"");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				String value		=	String.valueOf(bean[1])+":"+String.valueOf(bean[2]);
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), value);
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesWithInCondition(String id,String desc,String tableName,String column_name,String condition ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && condition != null && condition !=""){
				queryBuf.append(" where c."+column_name+" in ("+condition+")");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/**
	 * @param id
	 * @return
	 */
	public Hashtable getCostCenterFromUser(int id){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"select a.costCenterId,a.costCenterShortDesc from MasterCostCenterTbl a,UserProfilesTbl u where a.masterProfitCenterTbl.masterServiceEntityTbl.serviceEntityId=u.masterServiceEntityTbl.serviceEntityId and u.userId="+id+"";
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	/**
	 * @param vendorId
	 * @param fromDate
	 * @param toDate
	 * @param detail
	 * @return list
	 */
	public ArrayList getProcessItems(String vendorId,String fromDate,String toDate,String detail) {
		ArrayList list 				=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			 session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from IncomingInvoiceHeaderTbl i where i.masterVendorTbl.vendorId='"+vendorId+"' and i.balance>0");
			if(detail.equalsIgnoreCase("Amount")){
				queryBuf.append(" and i.balance between "+fromDate+" and "+toDate+"");
			}
			if(detail.equalsIgnoreCase("DocumentNumber")){
				queryBuf.append("  and i.documentId between '"+fromDate+"' and '"+toDate+"'");
			}
			if(detail.equalsIgnoreCase("DocumentDate")){
				queryBuf.append("  and i.invoiceDate between '"+fromDate+"' and '"+toDate+"'");
				
			}
			String hqlQuery 		= 	queryBuf.toString();
			list=(ArrayList)session.createQuery(hqlQuery).list();
			 session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list; 
	}
	
	public Object checkPcPlantAssgnSpTbl(String materialId,String plant,String profitCenter){
		Object obj					=	new Object();
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from MsPcPlantAssgnSpTbl c");
			if(materialId!=null && !materialId.equals("") ){
				queryBuf.append(" where c.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'");
			    firstClause 		= 	false;
			}
			if(plant !=null && !plant.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.masterLocationTbl.locationCode='"+plant+"' ");
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public Object getObject(String tblName,String columnName,String id,Integer ids,long lId){
		
		Object obj					=	null;
        boolean firstClause 		= 	true;		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && ids!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+ids+"");
				firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && lId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+lId+"");
				firstClause 		= 	false;
			}
			if( (id != null &&  !id.equals("")) || ids!=0 || lId!=0 ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}

	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public Object getObjectWithOneResult(String tblName,String columnName,String id,Integer ids,long lId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && ids!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+ids+"");
				firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && lId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+lId+"");
				firstClause 		= 	false;
			}
			if( (id != null &&  !id.equals("")) || ids!=0 || lId!=0 ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public Object getObjectWithTwoConditions(String tblName,String columnName,String id,String columntwo ,String lId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public Object getObjectWithTwoConditionsGRN(String tblName,String columnName,String id,String columntwo ,String lId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(" order by c.lineItemNo desc");
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public List getListObjectWithTwoConditions(String tblName,String columnName,String id,String columntwo ,String lId){
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}

	/**
	 * @author venkateswararao.k
	 * @param Mid
	 * @return
	 */
	public ArrayList getAvailableMatrix(String Mid){
		ArrayList list=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			String hqlQuery 		= "select m.masterBloodGroupTblByBgId.bloodGroupId from MasterBloodGroupMatrixTbl m where m.masterBloodGroupTblByBgMatrixId.bloodGroupId="+Mid+"";
			list					= 	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	
	/**
	 * @author venkateswararao.k
	 * @param Mid
	 * BloodGroupDescBasedMatrix
	 * @return
	 */
	public ArrayList getBloodGroupDescBasedMatrix(String Mid){
		ArrayList list=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			String hqlQuery 		= "select m.bloodGroupDesc from MasterBloodGroupTbl m where m.bloodGroupId="+Mid+"";
			list					= 	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @author venkateswararao.k
	 * @param Mid
	 * BloodGroup Description based on bloodgroupId
	 * @return
	 */
	public Object getBloodGroupDesc(String Mid){
		
		Object obj=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			String hqlQuery 		= "select m.bloodGroupDesc from MasterBloodGroupTbl m where m.bloodGroupId="+Mid+"";
			obj				= 	session.createQuery(hqlQuery).uniqueResult();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public String getIdFromTbltWithTwoConditions(String id,String tblName,String columnOne,String columnValue1,String columnTwo ,String columnValue2){
		String primaryKey = "";
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+" from "+tblName+" c");
			if(columnOne!=null && !columnOne.equals("") && columnValue1 != null &&  !columnValue1.equals("")){
				queryBuf.append(" where c."+columnOne+"='"+columnValue1+"'");
			    firstClause 		= 	false;
			}
			if(columnTwo !=null && !columnTwo.equals("") && columnValue2!=null &&  !columnValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnTwo+"='"+columnValue2+"'");
				firstClause 		= 	false;
			}
			String hqlQuery = queryBuf.toString();
			if((columnValue1 != null &&  !columnValue1.equals("")) || (columnValue2!=null &&  !columnValue2.equals(""))){
				Object obj = (Object)session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
				if(obj!=null){
					primaryKey	=	obj.toString();
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return primaryKey;
	}
	
	public String getTwoColumnsFromTbltWithTwoConditions(String column1,String column2,String tblName,String condition1,String condValue1,String condition2 ,String condValue2){
		String columns = "";
		String firstColumn = "";
		String secondColumn = "";
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("");
			if(column1!=null && !column1.equals("") && column2!=null && !column2.equals("")){
				queryBuf.append("select c."+column1+",c."+column2+" ");
			}
			queryBuf.append("from "+tblName+" c ");
			if(condition1!=null && !condition1.equals("") && condValue1 != null &&  !condValue1.equals("")){
				queryBuf.append(" where c."+condition1+"='"+condValue1+"'");
			    firstClause 		= 	false;
			}
			if(condition2 !=null && !condition2.equals("") && condValue2!=null &&  !condValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+condition2+"='"+condValue2+"'");
				firstClause 		= 	false;
			}
			if((condValue1 != null &&  !condValue1.equals("")) || (condValue2!=null &&  !condValue2.equals(""))){
				String hqlQuery = queryBuf.toString();
				Object[] obj = (Object[])session.createQuery(hqlQuery).uniqueResult();
				if(obj!=null){
					if(obj.length>=1 && obj[0]!=null){
						firstColumn = obj[0].toString();
					}
					if(obj.length>=2 && obj[1]!=null){
						secondColumn = obj[1].toString();
					}
					columns	=	firstColumn+","+secondColumn;
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return columns;
	}
	
	public String getThreeColumnsFromTblWithTwoConditions(String column1,String column2,String column3,String tblName,String condition1,String condValue1,String condition2 ,String condValue2){
		String columns = "";
		String firstColumn = "";
		String secondColumn = "";
		String thirdColumn = "";
		boolean firstClause 		= 	true;
		boolean selectClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select ");
			if(column1!=null && !column1.equals("") ){
				queryBuf.append("c."+column1+" ");
				selectClause = false;
			}
			if(column2!=null && !column2.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column2+"");
				selectClause = false;
			}
			if(column3!=null && !column3.equals("")){
				queryBuf.append(selectClause ? " " : ",");
				queryBuf.append("c."+column3+" ");
			}
			queryBuf.append("from "+tblName+" c ");
			if(condition1!=null && !condition1.equals("") && condValue1 != null &&  !condValue1.equals("")){
				queryBuf.append(" where c."+condition1+"='"+condValue1+"'");
			    firstClause 		= 	false;
			}
			if(condition2 !=null && !condition2.equals("") && condValue2!=null &&  !condValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+condition2+"='"+condValue2+"'");
				firstClause 		= 	false;
			}
			if((condValue1 != null &&  !condValue1.equals("")) || (condValue2!=null &&  !condValue2.equals(""))){
				String hqlQuery = queryBuf.toString();
				Object[] obj = (Object[])session.createQuery(hqlQuery).uniqueResult();
				if(obj!=null){
					if(obj.length>=1 && obj[0]!=null){
						firstColumn = obj[0].toString();
					}
					if(obj.length>=2 && obj[1]!=null){
						secondColumn = obj[1].toString();
					}
					if(obj.length>=3 && obj[2]!=null){
						thirdColumn = obj[2].toString();
					}
					columns	=	firstColumn+","+secondColumn+","+thirdColumn;
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return columns;
	}
	
	/**author Govindaraju V
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public String getIDfromERtoIP(String patID,String erID,String orderID){
		
		String ipID	=	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			ipID	=	(String)session.createQuery("select a.episodeDetailsTbl.episodeId from EpisodeServiceRenderedTbl  a where a.patientDetailsTbl.patientId='"+patID+"' and a.orderId='"+orderID+"' and a.episodeDetailsTblForErEpisodeId.episodeId='"+erID+"'").setMaxResults(1).uniqueResult();
		    
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ipID;
	}
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public Object getObjectWithDate(String tblName,String columnName,String id,String dateColumn ,String dateVal){
		Object obj					=	new Object();
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(dateColumn !=null && !dateColumn.equals("") && dateVal!=null && !dateVal.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(getDateFunction()+"(c."+dateColumn+")='"+dateVal+"'");
				firstClause 		= 	false;
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public Object getObjectWithDateAndString(String tblName,String columnName,String id,String dateColumn ,String dateVal,String column2,String value2){
		Object obj					=	new Object();
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(dateColumn !=null && !dateColumn.equals("") && dateVal!=null && !dateVal.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("c."+dateColumn+" >= '"+dateVal+"'");
				firstClause 		= 	false;
			}
			if(column2 !=null && !column2.equals("") && value2!=null && !value2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("c."+column2+"= '"+value2+"'");
				firstClause 		= 	false;
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return object.
     */
	public boolean updateEditFlag(String tblName,String columnName,String id,Integer ids,long lId,int updateValue,String editBy){
		boolean flag				=	false;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" update "+tblName+" c set c.editFlag="+updateValue+",c.editingBy='"+editBy+"'" );
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && ids!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+ids+"");
				firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && lId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+lId+"");
				firstClause 		= 	false;
			}
			String hqlQuery 		= 	queryBuf.toString();
			int i 					= 	session.createQuery(hqlQuery).executeUpdate();
			if(i>0){
				flag=true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @return list
	 */
	public ArrayList getOpenClosePeriodStatus(UserProfilesTbl user,int accType,String postDate){
		ArrayList list=new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			ArrayList openCloseList=new ArrayList();
			ArrayList specialOpenCloseList=new ArrayList();
			session.beginTransaction();
			String todayDate="";
			String month="";
			String year1="";
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MMM-dd");
			if(postDate!=null && !postDate.equals("")){
				todayDate=postDate;
			}else{
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				todayDate=sdf.format(resultdate);
			}
			month	=	todayDate.substring(5,8).toLowerCase();//Last index is not included..
			year1	=	todayDate.substring(0,4);
			
			
			String qry= "select p.period,"+year1+"+p.yearShift from PostingPeriodTbl p where p.fiscalMonth='"+month+"'";
			list=(ArrayList)session.createQuery(qry).list();
			if(list!=null && list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					String query ="from OpenClosePostingPeriodsTbl p";
					openCloseList=(ArrayList)session.createQuery(query).list();
					String specialquery="from OpenClosePostingPeriodsTbl p";
					specialOpenCloseList=(ArrayList)session.createQuery(specialquery).list();
					if(openCloseList!=null && openCloseList.size()>0){
						
					}else if(specialOpenCloseList!=null && specialOpenCloseList.size()>0){
						
					}else{
					}
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			list	=	null;
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @return list
	 */
	public ArrayList getOpenClosePeriodStatusForVendor(String date,int serId){
		ArrayList list=new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat tsdf=new SimpleDateFormat("yyyy-MMM-dd");
			java.util.Date coDate=sdf.parse(date);
			date				=	tsdf.format(coDate);
			String month="";
			String year1="";
			month	=	date.substring(5,8).toLowerCase();//Last index is not included..
			year1	=	date.substring(0,4);
			String qry="select p.period,"+year1+"+p.yearShift,s.masterPostingPeriodVariantTbl.postingPeriodVariantId from PostingPeriodTbl p,ServiceEntityFiscalPostingVariantTbl s where p.fiscalMonth='"+month+"' and s.masterFyVariantTbl.fyVariantId=p.masterFyVariantTbl.fyVariantId and s.masterServiceEntityTbl.serviceEntityId="+serId;
			list=(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			list	=	null;
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @param patCatId
	 * @param transactionCode
	 * @return MasterAccountDeterminationTbl object
	 */
	public MasterAccountDeterminationTbl getTransactionDetails(UserProfilesTbl user,int patCatId,String transactionCode){
		
		MasterAccountDeterminationTbl account=new MasterAccountDeterminationTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			account=(MasterAccountDeterminationTbl)session.createQuery("from MasterAccountDeterminationTbl a where a.masterPatientcategoryTbl.patientCategoryId="+patCatId+" and a.masterLocationTbl.locationId="+user.getMasterLocationTbl().getLocationId()+" and a.masterServiceEntityTbl.serviceEntityId="+user.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterTransactionTypesTbl.transactionTypeCode='"+transactionCode+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return account;
	}
	public MasterAccountDeterminationTbl getTransactionDetailsForPayment(UserProfilesTbl user,String patId,String transactionCode){
		MasterAccountDeterminationTbl account=new MasterAccountDeterminationTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			account=(MasterAccountDeterminationTbl)session.createQuery("from MasterAccountDeterminationTbl a where a.masterLocationTbl.locationId="+user.getMasterLocationTbl().getLocationId()+" and a.masterServiceEntityTbl.serviceEntityId="+user.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterTransactionTypesTbl.transactionTypeCode='"+transactionCode+"' and a.masterPatientcategoryTbl.patientCategoryId=(select p.masterPatientcategoryTbl.patientCategoryId from PatientDetailsTbl p where p.patientId='"+patId+"')").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return account;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @param patCatId
	 * @param transactionCode
	 * @return MasterAccountDeterminationTbl object
	 */
	public MasterPaymentTermsLineitemTbl getPayTermsDetails(int id){
		MasterPaymentTermsLineitemTbl terms=new MasterPaymentTermsLineitemTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			terms=(MasterPaymentTermsLineitemTbl)session.createQuery("from MasterPaymentTermsLineitemTbl a where a.termsLineitemId="+id+"").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return terms;
	}
	/**
	 * @param matId
	 * @param poID
	 * @return qty
	 */
	public int getGRQuantityByPOID(int matId,String poID){
		int qty=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Long quantity=null;
		try{
			session.beginTransaction();
			quantity=(Long)session.createQuery("select sum(g.qtyDeliverd) from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.documentId='"+poID+"' and g.masterMaterialServiceHeaderTbl.materialServiceId="+matId+" group by g.masterMaterialServiceHeaderTbl.materialServiceId,g.poQuantity").uniqueResult();
			if(quantity!=null && !quantity.equals("")){
				qty=quantity.intValue();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return qty; 
	}
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getPaymentTermsFromVendor(String id){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery="select p.masterPaymentTermsHeaderTbl.paymentTermsId,p.paymentTermsDesc from MasterPaymentTermsLineitemTbl p,MasterVendorTbl v where p.masterPaymentTermsHeaderTbl.paymentTermsId=v.masterPaymentTermsHeaderTbl.paymentTermsId and v.vendorId='"+id+"'";
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public double getPriceFromMaterialId(String materialId){
		
		double d=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String s                        =   " from MsMatServiceHeaderSpTbl t where t.materialServiceSpId='"+materialId+"'"; //need to change:uday
			MsMatServiceHeaderSpTbl bean = (MsMatServiceHeaderSpTbl)session.createQuery(s).uniqueResult();				
				if(bean.getStandaredPrice() != 0.00){
					d						=	bean.getStandaredPrice();
				}else {					
					 d						=   bean.getMovingPrice();	
				}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	
	public String getMaterialGroupFromMaterialList(String materialId){
		  
			ArrayList list						=	new ArrayList();
			String name							=	"";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String s						=	"from MsMatServiceHeaderSpTbl p where p.materialServiceSpId='"+materialId+"'";
				list							=	(ArrayList)session.createQuery(s).list();
				Iterator it						=	list.iterator();
				while(it.hasNext()){
					MsMatServiceHeaderSpTbl mmsht	=	(MsMatServiceHeaderSpTbl)it.next();
					if(mmsht.getMasterMaterialGroupSpTbl()!=null){
						if(name==""){
							name                = mmsht.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString()+"-"+mmsht.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
						}else{
							name                =name+"-"+mmsht.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString()+"-"+mmsht.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
						}
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return name;
		}
	
	
	public String getUomFromMaterialId(String materialId){
		  
			ArrayList list						=	new ArrayList();
			String name							=	"";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String s						=	"from MsMatServiceHeaderSpTbl p where p.materialServiceSpId='"+materialId+"'" ;
				list							=	(ArrayList)session.createQuery(s).list();
				Iterator it						=	list.iterator();
				while(it.hasNext()){
					MsMatServiceHeaderSpTbl mmsht	=	(MsMatServiceHeaderSpTbl)it.next();
					if(mmsht.getMasterBaseUnitTbl() !=null){
						if(name==""){
							name                =  mmsht.getMasterBaseUnitTbl().getBaseUnitId().toString()+"-"+mmsht.getMasterBaseUnitTbl().getBaseUnitDesc();
						}else{
							name                =  name+"-"+mmsht.getMasterBaseUnitTbl().getBaseUnitId().toString()+"-"+mmsht.getMasterBaseUnitTbl().getBaseUnitDesc(); 
						}
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return name;
		}
	   
	public String getLocationsFromMaterialId(String materialId){
		  
			ArrayList list						=	new ArrayList();
			String name							=	"";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String s						=	"from MsMatServiceHeaderSpTbl p where p.materialServiceSpId='"+materialId+"'";
				list							=	(ArrayList)session.createQuery(s).list();
				Iterator it						=	list.iterator();
				while(it.hasNext()){
					MsMatServiceHeaderSpTbl mmsht	=	(MsMatServiceHeaderSpTbl)it.next();
					if(mmsht.getMasterLocationTbl() !=null){
						if(name==""){
							name                = mmsht.getMasterLocationTbl().getLocationId().toString()+"-"+mmsht.getMasterLocationTbl().getLocationDesc(); 
						}else{
							name                = name+"-"+mmsht.getMasterLocationTbl().getLocationId().toString()+"-"+mmsht.getMasterLocationTbl().getLocationDesc(); //  getMasterBaseUnitTbl().getBaseUnitDesc(); 
						}
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return name;
		}
	
	public int getcheckMaterialRecordExist(Integer storeid,String materialid,Integer locid){
		
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		int count                   =  0;
		try {
			session.beginTransaction();
			String hql              = " from  MsMatServiceHeaderSpTbl t where t.masterStoreTbl.storeId="+storeid+" and t.materialServiceSpId='"+materialid+"'"+" and t.masterLocationTbl.locationId="+locid;
			list					=	(ArrayList)session.createQuery(hql).list();		
			session.getTransaction().commit();
			if(list.size()>0){
				count =list.size();
			}
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}
	public Integer checkMaterialRecordExistWithoutLoc(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Integer quantity =0;
		try {
			session.beginTransaction();
			String qry       					= 	"select sum(quantity) from InventoryBatchTbl i where  i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.expDate>=today";
			Query objqry 						= 	session.createQuery(qry);
			ArrayList list 						=	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				if(list.get(0)!=null && list.get(0).toString()!=null && !list.get(0).toString().equals("")){
			       quantity 	 							= 	Integer.parseInt(list.get(0).toString());
				}
			}
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return quantity;
	}
	public Double checkMaterialRecordExistPRMRP(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Double mrp =0.0;
		try {
			session.beginTransaction();
			mrp							=	(Double)session.createQuery("select mrp from GoodsReceiveItemTbl i where  i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' order by goodsReceiveHeaderTbl.materialDocumentId desc").setMaxResults(1).uniqueResult();	
			if(mrp!=null){
			}else{
				mrp=0.0;
			}
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return mrp;
	}
	public String checkMaterialRecordExistPRVendor(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String vendorDesc ="";
		try {
			session.beginTransaction();
			 vendorDesc       					=	(String)session.createQuery("select masterVendorTbl.vendorDesc from GoodsReceiveItemTbl i where  i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"'  order by goodsReceiveHeaderTbl.materialDocumentId desc").setMaxResults(1).uniqueResult();
			 if(vendorDesc!=null){
			 }else{
				 vendorDesc="";
			 }
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vendorDesc;
	}
	/**
	 * @param matId
	 * @return
	 */
	public ArrayList getMaterialGroupListByMatId(int matId){
		ArrayList list=new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("select m.masterServiceMaterialGroupTbl.serviceMaterialGroupId,m.masterServiceMaterialGroupTbl.serviceMaterialGroupDesc,m.materialServiceDesc from  MasterMaterialServiceHeaderTbl m where m.materialServiceId="+matId+"").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @param matId
	 * @return list
	 */
	public ArrayList getLocAndStoreFromMaterial(String matId){
		ArrayList list=new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("select m.masterLocationTbl.locationId,m.masterStoreTbl.storeId from  MasterMaterialStoreTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"'").list();
			session.getTransaction().commit();
		} catch (Exception e) { 
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}

	/**
	 * @return Medical Discharge list
	 */
	public ArrayList getMedicalDeathList(){
		ArrayList list = null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from MedicalDischargeDetailsTbl where isConfirmDeath!=1 and isConfirmDeath!=null").list();	
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public int getcheckPurchaseUnitRecordExist(Integer purchaseID,Integer locid){
		
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		int count                   =  0;
		try {
			session.beginTransaction();
			String hql               = " from PurchaseUnitAssignmentTbl t where masterLocationTbl.locationId="+locid+" and t.masterPurchaseUnitTbl.purchaseUnitId="+purchaseID;
			list					=	(ArrayList)session.createQuery(hql).list();		
			session.getTransaction().commit();
			if(list.size()>0){
				count =list.size();
			}
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}
	
	public Hashtable getUOMListFromMaterialId(String materialID){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		ArrayList list =null;
		Hashtable ht 						= 	new Hashtable();
		ArrayList listOfIds 				= 	new ArrayList();
		try{
			session.beginTransaction();
			String hql1						=	"  from MsMatServiceHeaderSpTbl p where p.materialServiceSpId='"+materialID+"'";
			list							=	(ArrayList)session.createQuery(hql1).list();		
			Iterator it						=	list.iterator();
			while(it.hasNext()){
				//	MasterMaterialServiceHeaderTbl bean = (MasterMaterialServiceHeaderTbl) it.next();
				MsMatServiceHeaderSpTbl bean = (MsMatServiceHeaderSpTbl) it.next();
				int baseId                  =  bean.getMasterBaseUnitTbl().getBaseUnitId();
				String baseName             =  bean.getMasterBaseUnitTbl().getBaseUnitDesc();
				int orderId                 = 0;
				String orderName            = "";
				if(bean.getMasterOrderUnitTbl() != null) {
				   orderId              	=  bean.getMasterOrderUnitTbl().getOrderUnitId();
				   orderName           		=  bean.getMasterOrderUnitTbl().getOrderUnitDesc();
				}
				listOfIds.add(baseId);
				ht.put(baseId, baseName);
				if(orderId != 0) {
					if(baseId != orderId) {
						listOfIds.add(baseId);
						ht.put(orderId, orderName);
					}
				}
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
					
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	/**
	 * @param patId
	 * @return
	 */
	
	public String getMedicalDischargedPatientId(String patID,String epiId) {
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String patid				=	"";
		try {
			session.beginTransaction();
			patid							=	(String)session.createQuery("select m.patientDetailsTbl.patientId from MedicalDischargeDetailsTbl m where m.patientDetailsTbl.patientId = '"+patID+"' and m.episodeDetailsTbl.episodeId = '"+epiId+"' and m.episodeDetailsTbl.status='open' and m.cancelFlag=0").uniqueResult();	
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return patid; 
	}
	
	//patid and status open

	/**
	 * @param episodeId
	 * @return
	 */
	
	public String getEpisodeId(String patientId,String episodeId) {
		String id = "";
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(episodeId!=null && !episodeId.equalsIgnoreCase(""))
				id =(String)session.createQuery("select episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"' and e.status='open'").uniqueResult();
			else
				id =(String)session.createQuery("select episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"'  and e.status='open'").setMaxResults(1).uniqueResult();

			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return id;
	  }
	public String getEpisodeId1(String patientId) {
		String id = "";
		Session session 						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			id =(String)session.createQuery("select episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeType IN ('ipd','dac','emg') and e.status='open'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return id;
	  }
	
	/**Author Govindaraju
	 * @param Goods Issue and Transfer posting
	 * @return MovementType List
	 */
	
	public Hashtable getMovementTypeListTrsGods(){
		  Hashtable ht 				= 	new Hashtable();
		  ArrayList listOfIds 		= 	new ArrayList();
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry	=	"select m.movementTypeId,m.movementTypeDesc  from MasterMovementTypeTbl m where m.movementTypeDesc like '%Goods Issue %' or m.movementTypeDesc like '%Transfer Posting %'";
			  Query queryobj 			= 	session.createQuery(qry);			
			  Iterator it				=	queryobj.iterate();
			  while (it.hasNext()){
				  Object[] bean		=	(Object[])it.next();
				  listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				  ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			  }
			  ht.put("Ids", listOfIds);
			  session.getTransaction().commit();
		  } catch (Exception e) {
			  printStackTraceMessage(e);
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
			  if(session.isOpen()){
				  session.close();
			  }
		  }
		  return ht; 
	}	

	/**
	 * author Govindaraju V
	 * @param user
	 * @param transactionCode
	 * @return MasterMmfiIntegrationTbl object
	 */
	public MasterMmfiIntegrationTbl getTransactionDetailsMMFI(UserProfilesTbl user,String transactionCode,int id){
		MasterMmfiIntegrationTbl mmfi=new MasterMmfiIntegrationTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from MasterMmfiIntegrationTbl a where  a.masterServiceEntityTbl.serviceEntityId="+user.getMasterServiceEntityTbl().getServiceEntityId()+" and a.masterTransactionTypesTbl.transactionTypeCode='"+transactionCode+"'");
			if( id!=0){
				queryBuf.append(" and a.masterMovementTypeTbl.movementTypeCode='"+id+"'");
			}			
			String hqlQuery 		= 	queryBuf.toString();
			mmfi=(MasterMmfiIntegrationTbl)session.createQuery(hqlQuery).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return mmfi;
	}
	
	public int getserviceMaterialgroupServiceId(Integer materialId){
		
		int d=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String s                        =   " from MasterMaterialServiceHeaderTbl t where t.materialServiceId="+materialId;
			MasterMaterialServiceHeaderTbl bean = (MasterMaterialServiceHeaderTbl)session.createQuery(s).uniqueResult();				
				if(bean.getMasterServiceMaterialGroupTbl() != null){
					d						=	bean.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId();
				}			  
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	public int getDeptFromServiceId(Integer materialId){
		
		int d=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String s                        =   " from MasterMaterialServiceHeaderTbl t where t.materialServiceId="+materialId;
			MasterMaterialServiceHeaderTbl bean = (MasterMaterialServiceHeaderTbl)session.createQuery(s).uniqueResult();				
				if(bean.getMasterDepartmentTbl() != null){
					d						=	bean.getMasterDepartmentTbl().getDeptId();
				}			  
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	
	public double getMinAmtFromSerId(Integer materialId,String patientId,String episodeId){
		
		ArrayList list						=	new ArrayList();
		double d=0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String s                        =   " select c.minAmount from ConditionRecordsServiceTbl c ,EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterPayerPlanTbl.payerPlanId=c.masterPayerPlanTbl.payerPlanId and c.masterMaterialServiceHeaderTbl.materialServiceId="+ materialId +" and c.masterConditionTypesTbl.conditionTypesId=1001";
			list							= (ArrayList) session.createQuery(s).list();
			if(list!=null && list.size()>=0){
				for(int i=0 ; i<list.size() ; i++){
					d			 =  Double.parseDouble(list.get(i).toString());
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	
	@SuppressWarnings("unused")
	public double getSerPriceFromSerId(Integer materialId,String patientId,String episodeId){
		
		ArrayList list						=	new ArrayList();
		double d							= 	0;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String qry                      =  "from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'";
			list               				=  (ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return d;
	}
	
	public  String  getAccountTypeFromGroup(Integer groupId){
		
		String accountType					=	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			MasterAccountGroupTbl     bean   =	(MasterAccountGroupTbl) session.createQuery("from  MasterAccountGroupTbl t where t.accountGroupId ="+groupId).uniqueResult();
			if(bean.getAccountType() != null){
				accountType					=	bean.getAccountType();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		 return accountType;
	}
	
	/** Govindaraju V
	 * @param materialid,vendorid,fromfq,fromrfq,torfq.
	 * @return String.
	 */
	
	 public String getPrice(String MaterialID, String VendorID,String fromrfq, String torfq){
    	String price		=	"";
    	String qry			=	"";
    	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
    		if(!fromrfq.equals("") && !torfq.equals("")){
				qry = "select t.price from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId='"+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId >='"+fromrfq+"' and t.requestForQuotationTbl.rfqId <='"+torfq+"'";
    		}else{
    			if(!fromrfq.equals("")){
    				qry = "select t.price from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId="+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId ='"+fromrfq+"'";
    			}else{
    				if(!torfq.equals("")){
    					qry = "select t.price from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId='"+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and  t.requestForQuotationTbl.rfqId <='"+torfq+"'";
    				}
    			}
    		}
    	      List list=session.createQuery(qry).list();
    	      for (int i = 0; i < list.size(); i++) {
    	    	  if(list.get(i)!=null){
    	    		  price= list.get(i).toString();
    	    	  }
			  }
    	    session.getTransaction().commit();
    	} catch (Exception e) {
    		printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return price;
    }
	 
	 /** Govindaraju V
	  * @param materialid,vendorid,fromfq,fromrfq,torfq.
	  * @return String.
	  */
	 
	 public String getDeliveryDate(String MaterialID, String VendorID,String fromrfq, String torfq ){
    	String deliverydate="";
		String qry = "";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(!fromrfq.equals("") && !torfq.equals("")){
				qry = "select t.deliveryDate from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId='"+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId >='"+fromrfq+"' and t.requestForQuotationTbl.rfqId <='"+torfq+"'";
			}else{
				if(!fromrfq.equals("")){
					qry = "select t.deliveryDate from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId='"+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId ='"+fromrfq+"'";
				}else{
					if(!torfq.equals("")){
						qry = "select t.deliveryDate from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId='"+MaterialID+"' and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and  t.requestForQuotationTbl.rfqId <='"+torfq+"'";
					}
				}
			}
			List list=session.createQuery(qry).list();
    	    for (int i = 0; i < list.size(); i++) {
    	    	SimpleDateFormat sdf  = new SimpleDateFormat("dd/MM/yyyy");
    	    	deliverydate  = sdf.format(list.get(i));
			}
			
			
    	    session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
    	return deliverydate;
    }
	 
	 public PricingComparisionVO getPriceandDeliveryDate(String MaterialID, String VendorID,String fromrfq, String torfq){
		String qry = "";
		PricingComparisionVO prvo = new PricingComparisionVO();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(!fromrfq.equals("") && !torfq.equals("")){
				qry	=	"from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId="+MaterialID+" and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId >='"+fromrfq+"' and t.requestForQuotationTbl.rfqId <='"+torfq+"'";
			}else{
				if(!fromrfq.equals("")){
					qry="from RequestForQuotationItemTbl t where t.masterMaterialServiceHeaderTbl.materialServiceId="+MaterialID+" and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and t.requestForQuotationTbl.rfqId ='"+fromrfq+"'"; 
				}else{
					if(!torfq.equals("")){
						qry	=	"from RequestForQuotationItemTbl t where  t.masterMaterialServiceHeaderTbl.materialServiceId="+MaterialID+" and t.requestForQuotationTbl.masterVendorTbl.vendorId='"+VendorID+"' and  t.requestForQuotationTbl.rfqId <='"+torfq+"'";
					}
				}
			}
			List list=session.createQuery(qry).list();
			Iterator it =list.iterator();
			while (it.hasNext()) {
				RequestForQuotationItemTbl type = (RequestForQuotationItemTbl) it.next();
				if(type.getPrice()!=null ){
					prvo.setPrice(Double.parseDouble(type.getPrice().toString()));
				}
				prvo.setDeliveryDate(type.getDeliveryDate().toString());
				prvo.setMaterialID(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
				prvo.setVendorID(type.getRequestForQuotationTbl().getMasterVendorTbl().getVendorId().toString());
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return prvo;
	 }
	 
	 /**Author Govindaraju
	  * @param location id and serviceMaterialTypeCode
	  * @return MasterMaterialServiceHeaderTbl List
	  */
		
	  public Hashtable getMaterialListByLocation(Integer locid){
		  Hashtable ht 				= 	new Hashtable();
		  ArrayList listOfIds 		= 	new ArrayList();
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  session.beginTransaction();
			  String qry	=	"select m.materialServiceId,m.materialServiceDesc  from MasterMaterialServiceHeaderTbl m where m.masterServiceMaterialTypeTbl.serviceMaterialTypeCode in ('ASST','FERT') and m.masterLocationTbl.locationId="+locid;
			  Query queryobj 			= 	session.createQuery(qry);			
			  Iterator it				=	queryobj.iterate();
			  while (it.hasNext()){
				  Object[] bean		=	(Object[])it.next();
				  listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				  ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			  }
			  ht.put("Ids", listOfIds);
			  session.getTransaction().commit();
		  } catch (Exception e) {
			  printStackTraceMessage(e);
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
			  if(session.isOpen()){
				  session.close();
			  }
		  }
		  return ht; 
	  }	
	  
	  /**
	 * @param material id
	 * @return
	 * author Govindaraju V
	 */
	  public String getMasterPharmacyMedical(String Id) {
		  
		  String desc			= 	"";
		  Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		  try {
			  session.beginTransaction();
			  Query queryobj 		= 	session.createQuery("FROM MasterMaterialPharmacyTbl p WHERE p.msMatServiceHeaderSpTbl.materialServiceSpId="+Id);
			  Iterator it			=	queryobj.iterate();
			  String drug			=	" ";
			  String molecule		=	" ";
			  String route			=	" ";
			  String dosag			=	" ";
			  while (it.hasNext()) {
				  MasterMaterialPharmacyTbl mat 	= 	(MasterMaterialPharmacyTbl)it.next();
				  if(mat.getDrugName()!=null){
					  drug		=	mat.getDrugName();
				  }
				  if(mat.getDosage()!=null){
					  dosag		=	mat.getDosage();
				  }
			  }
			  desc	=	drug+","+dosag;
			  Query queryobjM 		= 	session.createQuery("FROM MasterMaterialPharmacyMoleculeTbl p WHERE p.msMatServiceHeaderSpTbl.materialServiceSpId="+Id);
			  Iterator it1			=	queryobjM.iterate();
			  while (it1.hasNext()) {
				  MasterMaterialPharmacyMoleculeTbl matM 	= 	(MasterMaterialPharmacyMoleculeTbl)it1.next();
				  if(matM.getMasterMoleculeTbl()!=null){
					  molecule		= 	matM.getMasterMoleculeTbl().getMoleculeDesc();
				  }
			  }
			  desc	=	desc+","+molecule;
			  Query queryobjR 		= 	session.createQuery("FROM MasterMaterialGeneralTbl p WHERE p.msMatServiceHeaderSpTbl.materialServiceSpId="+Id);
			  Iterator it2			=	queryobjR.iterate();
			  while (it2.hasNext()) {
				  MasterMaterialGeneralTbl matR 	= 	(MasterMaterialGeneralTbl)it2.next();
				  if(matR.getMasterExternalMaterialGroupTbl()!=null){
					  route		= 	matR.getMasterExternalMaterialGroupTbl().getExternalMaterialGroupDesc();
				  }
			  }
			  desc	=	desc+","+route;
			  session.getTransaction().commit();
		  } catch (Exception e) {
			  printStackTraceMessage(e);
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
			  if(session.isOpen()){
				  session.close();
			  }
		  }
		  return desc;
	  }
	  
	 /**
	 * getting serviceTimeId using Integer id
	 * @param id
	 * @return
	 * author Govindaraju 
	 */
	public Integer getDietItemID(Integer mID,Integer sID ) {
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Integer desc         					=   0;
		try {
			session.beginTransaction();
			String qry       					= 	"select dietItemId from MasterDietItemTbl e where  e.masterMaterialServiceHeaderTbl.materialServiceId='"+mID+"' and e.masterDietServiceTimeTbl.serviceTimeId='"+sID+"'";
			Query objqry 						= 	session.createQuery(qry);
			ArrayList list 						=	(ArrayList) objqry.list();
			desc 	 							= 	Integer.parseInt(list.get(0).toString());
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
		
		return desc;
	}
	public Integer getPayerPlanID(String id,String columnDesc,String tableName,String criteriaId) {	
		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		Integer desc         				=   null;
		ArrayList list						=	null;
		try {
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").list();	
			if(list!=null && list.size()>0){
				for (int i = 0; i < list.size(); i++) {
					desc		=	Integer.parseInt(list.get(i).toString());
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return desc;
	}
	public String getSerPriceMinPriceFromSerId(Integer materialId,String patientId,String episodeId){
		
		ArrayList list						=	new ArrayList();
		String str							= 	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String qry                      =  "from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'";
			list               				=  (ArrayList)session.createQuery(qry).list();
			Iterator it                     = list.iterator();
			while(it.hasNext()){
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return str;
	}
	public String getClinicalIDFromPatID(String id) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		ArrayList list						=	null;
		try {
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("select c.dcId from  PatientClinicalRecordTbl c where c.patientDetailsTbl.patientId ='"+id+"'").list();	
			for (int i = 0; i < list.size(); i++) {
				desc		=	list.get(i).toString();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return desc;
	}
	public ArrayList<PatientGeneralExaminationTbl>  getPatientGenExamCidPid(String patientId , String clinicalId) {		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		ArrayList<PatientGeneralExaminationTbl> list	=	null;
		try {
			session.beginTransaction();
			list							=	(ArrayList<PatientGeneralExaminationTbl>)session.createQuery("from  PatientGeneralExaminationTbl c where c.patientDetailsTbl.patientId ='"+patientId+"' and c.dcId='"+clinicalId+"'").list();	
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;
	}
	public String  getTransactionValues(String roleid,String loc,String serviceEntity) {	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		ArrayList list						=	null;
		try {
			session.beginTransaction();
			list							=	(ArrayList)session.createQuery("select i.masterTransactionTypesTbl.transactionTypeId,i.masterTransactionTypesTbl.transactionTypeDesc  from RoleAssignmentItemsTbl i where  i.roleAssignmentHeaderTbl.assignmentRoleId=(select r.assignmentRoleId from  RoleAssignmentHeaderTbl r where r.masterRoleTbl.roleId='"+roleid+"' and r.masterServiceEntityTbl.serviceEntityId='"+serviceEntity+"'  and  r.masterLocationTbl.locationId='"+loc+"')").list();
			for (int i = 0; i < list.size(); i++) {
				Object[] obj	= (Object[] )list.get(i);
				desc		=	obj[0]+","+obj[1];
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return desc;
	}
	/**
	 * @author anil.kumar
	 * @param id
	 * @return list
	 */
	public ArrayList getChangeHistory(String id,String tableName){
		ArrayList list						=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			String qry="";
				qry						=	"from AuditLogTbl a where a.primarykeyValue='"+id.trim()+"'";
				if(tableName!=null && !tableName.equals("")){
					qry							=	qry+" and tablename='"+tableName+"'";
				}
			session.beginTransaction();
			
			list							=	(ArrayList)session.createQuery(qry).list();	
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * getting current Running Number Based on Prefix
	 * @param prefix
	 * @param year
	 * @param serviceEntity
	 * @return
	 */
	public String getCurrentRunningNumber(String prefix, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		NumberRangesTbl nrange=new NumberRangesTbl();
		try{
			session.beginTransaction();
			nrange=(NumberRangesTbl)session.createQuery(" from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.prefix ='"+prefix+"'").uniqueResult();	
			session.getTransaction().commit();
			if(nrange!=null){
				if(nrange.getCurrentNo().equals("1000000")){
					nextNumber=year+nrange.getPrefix()+nrange.getFromNo();
				}else if(Long.parseLong(nrange.getCurrentNo())<Long.parseLong(nrange.getToNo())){
					nextNumber=year+nrange.getPrefix()+String.valueOf(Long.parseLong(nrange.getCurrentNo())+1).substring(1);
				}
			}
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	/**
	 * updating current Running Number Based on Prefix
	 * @param prefix
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return
	 */
	public boolean updateCurrentRunningNumber(String prefix, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			long currentRunNo=Long.parseLong(currentNumber.substring(8));
			session.beginTransaction();
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo="+currentRunNo+" where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.prefix ='"+prefix+"'");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return isUpate;
	}

	/**
	 * getting Services to order in clincial record
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public ArrayList searchClinicalServices() {
		ArrayList list						=	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list 							= 	(ArrayList) session.createQuery(" from MasterMaterialServiceHeaderTbl WHERE masterServiceMaterialGroupTbl.serviceMaterialGroupId  not in (1014,1003)").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getBirthRegDetails(String plurality,String patientId,String episodeId) {
		ArrayList list						=	null;
		ArrayList list1						=	null;
		ArrayList	finalList				=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//list 							= 	(ArrayList) session.createQuery(" select s2f.sage2FoetusId,s2f.recordNo,s2f.genderId,(select genderDesc from MasterGenderTbl where genderId = s2f.genderId),s2f.dateOfBirth,s2f.BHours,s2f.BMin,s2f.BSec,s2m.outcomeOfPregnancy from Stage2FoetusDetailsTbl s2f,Stage2HeaderTbl s2h WHERE s2f.stage2HeaderTbl.patientDetailsTbl.patientId='"+patientId+"' and s2f.stage2HeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and s2f.stage2HeaderTbl.stage2Id = s2m.stage2HeaderTbl.stage2Id").list();
			//list 							= 	(ArrayList) session.createQuery(" select s2f.stage2HeaderTbl.stage2Id ,s2f.recordNo,s2f.masterGenderTbl.genderId,s2f.masterGenderTbl.genderDesc,s2f.dateOfBirth,s2f.BHours,s2f.BMin,s2f.BSec from Stage2FoetusDetailsTbl s2f,Stage2HeaderTbl s2h WHERE s2f.stage2HeaderTbl.patientDetailsTbl.patientId='"+patientId+"' and s2f.stage2HeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and s2f.stage2HeaderTbl.stage2Id = s2m.stage2HeaderTbl.stage2Id").list();
			list 							= 	(ArrayList) session.createQuery("from Stage2FoetusDetailsTbl s2f WHERE s2f.stage2HeaderTbl.patientDetailsTbl.patientId='"+patientId+"' and s2f.stage2HeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
			list1							=	(ArrayList) session.createQuery("from Stage2MaternalDetailsTbl s2m WHERE s2m.stage2HeaderTbl.patientDetailsTbl.patientId='"+patientId+"' and s2m.stage2HeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
		    
		    
			if(list!=null && list1!=null && list.size()>0 && list1.size()>0){
				finalList	=	new ArrayList();
				for (int i = 0; i < list.size(); i++) {
					Stage2FoetusDetailsTbl	vo	=	(Stage2FoetusDetailsTbl)list.get(i);
					Stage2MaternalDetailsTbl mvo	=	(Stage2MaternalDetailsTbl)list1.get(i);
					vo.setDeliveryId(mvo.getMasterDeliveryMethodTbl().getDeliveryMethodId());
					vo.setDeliveryDesc(mvo.getMasterDeliveryMethodTbl().getDeliveryMethodDesc());
					vo.setOutcomeOfPregnancy(mvo.getOutcomeOfPregnancy());
					finalList.add(vo);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return finalList;
	}
	public String getDateFormat(){
		return  "yyyy-MM-dd"; 
	}
	public String getDatewithMilliSec() {
		return "yyyy-MM-dd HH:mm:ss.SSS";
	}
	
	/**
	 * @author Priyanka
	 * @purpose For getting Hospital Name from Mail Properties File.
	 * @return String
	 */
	public String getHospitalName(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("hospitalFullName");
	}
	/**
	 * @author Priyanka
	 * @purpose For getting Hospital Full Name from Mail Properties File.
	 * @return String
	 */
	public String getHospitalFullName(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("hospitalFullName");
	}
	
	public String getHospitalFooter(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("hospitalFooter");
	}
	public String getCurrentServerDate(){
		String todayDate="";
		SimpleDateFormat sdf=new SimpleDateFormat(getDateFormat());
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		todayDate=sdf.format(resultdate);
		return todayDate;
	}
	public String getCurrentServerDate1(){
		String todayDate="";
		SimpleDateFormat sdf=new SimpleDateFormat(getDatewithMilliSec());
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		todayDate=sdf.format(resultdate);
		return todayDate;
	}
	
	public String getCurrentServerTime(){
		String todayTime="";
		SimpleDateFormat sdf=new SimpleDateFormat("HH:mm:ss");
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		todayTime=sdf.format(resultdate);
		return todayTime;
	}
	
	/**
	 * @return String
	 */
	public String getTimeFunction(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("timeFunction");
	}
	/**
	 * @return String
	 */
	public String getTimeFormat(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("timeFormat");
	}
	/**
	 * @return String
	 */
	public String getDateFunction(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("dateFunction");
	}
	
	/**
	 * @return String
	 */
	public String getNumberFunction(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("numberFunction");
	}
	
	/**
	 * @return String
	 */
	public String getHourFormat(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("hourFormat");
	}
	
	
	
	public Hashtable getMasterSchemeStructureTableIdsAndNames(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String validityFrom			=	"";
		String validityTo 			=	"";
		
		SimpleDateFormat sdf 	=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select c.schemeDetailsId,c.masterSchemeTbl.schemeDesc,c.masterApplicabilityTbl.applicabilityDesc,c.masterCardTbl.cardDesc,c.masterRateTypeTbl.rateTypeDesc,c.validityFrom,c.validityTo from MasterSchemeDetailsTbl c");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean[5]!=null && bean[5]!=""){
					validityFrom	=	sdf.format(bean[5]);
				}
				if(bean[6]!=null && bean[6]!=""){
					validityTo  	=	sdf.format(bean[6]);
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+" => "+String.valueOf(bean[4])+" => "+validityFrom+" - "+validityTo);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	public Hashtable getIpdPackageHdrTableIdsAndNames(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf 	=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery(" from IpdPackageHdrTbl c");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				IpdPackageHdrTbl bean		=	(IpdPackageHdrTbl)it.next();
				listOfIds.add(bean.getIpdPackageHdrId());
				String dateFrvalue="";
				if(bean.getValidityFrom()!=null){
					dateFrvalue=sdf.format(bean.getValidityFrom());
				}
				String dateTovalue="";
				if(bean.getValidityTo()!=null){
					dateTovalue=sdf.format(bean.getValidityTo());
				}
				String materialDesc="";
				String materialId="";
				if(bean.getMsMatServiceHeaderSpTbl()!=null){
					materialDesc=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
					materialId=bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}
				ht.put(bean.getIpdPackageHdrId(),materialId+" => "+materialDesc+" => "+dateFrvalue+" - "+dateTovalue);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public Hashtable getIpdPackagesByPayerandRateType(String payer,String payerTarrif,int rateType){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause		=	true;
		try {
			session.beginTransaction();
			if(!payer.equalsIgnoreCase("") && !payer.equalsIgnoreCase("0110000006")){
				payer=payer+"','"+payerTarrif+"','"+"0110000006";
			}
			StringBuffer queryBuf  	= 	new StringBuffer("from IpdPackageHdrCustTbl c ");
			if(payer!=null && !payer.equals("")){
				queryBuf.append(" where c.msCustomerSpTbl.customerSpCode in ('"+payer+"')");
			    firstClause 		= 	false;
			}
			if(rateType!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("c.masterRateTypeTbl.rateTypeId="+rateType+"");
				firstClause 		= 	false;
			}
			queryBuf.append(" order by c.msCustomerSpTbl.customerSpCode");
			
			Query queryobj 			= 	session.createQuery(queryBuf.toString());			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				IpdPackageHdrCustTbl bean		=	(IpdPackageHdrCustTbl)it.next();
				listOfIds.add(bean.getIpdPackageHdrCustId());
				
				String materialDesc="";
				String materialId="";
				if(bean.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl()!=null){
					materialDesc=bean.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
					materialId=bean.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}
				String payerName="";
				if(bean.getMsCustomerSpTbl()!=null){
					payerName=bean.getMsCustomerSpTbl().getName1();
				}
				ht.put(bean.getIpdPackageHdrCustId(),materialDesc+" => "+payerName+" => "+materialId);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public ArrayList<IpdPackageHdrCustTbl> getIpdPackagesByPayerandRateTypeForAssign(String payer,String payerTarrif,String rateType,String term){
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause		=	true;
		try {
			session.beginTransaction();
			if(payer!=null && !payer.equalsIgnoreCase("") && !payer.equalsIgnoreCase("0110000006")){
				payer=payer+"','"+payerTarrif+"','"+"0110000006";
			}
			StringBuffer queryBuf  	= 	new StringBuffer("from IpdPackageHdrCustTbl c ");
			if(payer!=null && !payer.equals("")){
				queryBuf.append(" where c.msCustomerSpTbl.customerSpCode in ('"+payer+"')");
			    firstClause 		= 	false;
			}
			if(rateType!=null && !rateType.equalsIgnoreCase("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("c.masterRateTypeTbl.rateTypeId='"+rateType+"'");
				firstClause 		= 	false;
			}
			if(term!=null && !term.equalsIgnoreCase("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(c.ipdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%')");
				firstClause 		= 	false;
			}
			queryBuf.append(" order by c.msCustomerSpTbl.customerSpCode");
			list					=	(ArrayList)session.createQuery(queryBuf.toString()).list();	
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
     * @return List.
     */
	public Hashtable getMasterTableIdsAndNamesForZere(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria==0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	
	
	/**
	 * @param code
	 * @param desc
	 * @param tableName
	 * @param column_name
	 * @param criteria    for like% conditon
	 * @param column_name1 normal condtion
	 * @param criteria1
	 * @return
	 */
	public Hashtable getMasterTableIdsAndNameStrLike(String code,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+code+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")) {
				queryBuf.append(" where c."+column_name+" like '"+criteria+"%'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}	
	/**
	 * @param bean
	 * @return episode details
	 */
	public EpisodeDetailsTbl getEpisodeDetailsByPatientId(String patientId,String episodeId){
		EpisodeDetailsTbl epd=new EpisodeDetailsTbl();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list						=	session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"' ").setMaxResults(1).list();
			Iterator it			=	list.iterator();
			while(it.hasNext()){
				epd				=	(EpisodeDetailsTbl)it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return epd;
	}
	
	/**
	 * @param tblName
	 * @param columnName
	 * @param id
	 * @param updatedColumn
	 * @param updateString
	 * @return
	 * by: Akshat
	 */
	public boolean updateColumn(String tblName,String columnName,int id,String updatedColumn,String updateString){
		boolean flag				=	false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" update "+tblName+" c ");
			if(updatedColumn!=null && !updatedColumn.equals("") && updateString!=null && !updateString.equals("")){
				queryBuf.append(" set c."+updatedColumn+"='"+updateString+"'");
			}
			if(columnName!=null && !columnName.equals("") && id != 0){
				queryBuf.append(" where c."+columnName+"="+id);
			}
			String hqlQuery 		= 	queryBuf.toString();
			int i 					= 	session.createQuery(hqlQuery).executeUpdate();
			if(i>0){
				flag=true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param tblName
	 * @param columnName
	 * @param id
	 * @param updatedColumn
	 * @param updateString
	 * @return
	 * by: Akshat
	 */
	public boolean updateIntColumn(String tblName,String columnName,int id,String updatedColumn,int updateValue){
		boolean flag				=	false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" update "+tblName+" c ");
			if(updatedColumn!=null && !updatedColumn.equals("") && updateValue!=0){
				queryBuf.append(" set c."+updatedColumn+"="+updateValue);
			}
			if(columnName!=null && !columnName.equals("") && id != 0){
				queryBuf.append(" where c."+columnName+"="+id);
			}
			String hqlQuery 		= 	queryBuf.toString();
			int i 					= 	session.createQuery(hqlQuery).executeUpdate();
			if(i>0){
				flag=true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public boolean updateStringColumn(String tblName,String columnName,String columnid,String updatedColumn,String updateValue){
		boolean flag				=	false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" update "+tblName+" c ");
			if(updatedColumn!=null && !updatedColumn.equals("") && updateValue!=null && !updateValue.equalsIgnoreCase("")){
				queryBuf.append(" set c."+updatedColumn+"='"+updateValue+"'");
			}
			if(columnName!=null && !columnName.equals("") && columnid != null && !columnid.equalsIgnoreCase("")){
				queryBuf.append(" where c."+columnName+"='"+columnid+"'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			int i 					= 	session.createQuery(hqlQuery).executeUpdate();
			if(i>0){
				flag=true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	public Hashtable getMasterTableIdsAndDecs(String id,String tableName,String id1,String id2,String id3,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+id1+",c."+id2+",c."+id3+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(id1 !=null && !id1.equals("")){
				queryBuf.append(" order by c."+id1+"  asc");
			}
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+"-->"+String.valueOf(bean[2])+"-->"+String.valueOf(bean[3]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public Hashtable getMasterTableIdsAndDecsForEvalu(String id,String tableName,String id1,String id2,String id3,String column_name,Integer criteria,String column_name1,long criteria1,Integer locId ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+id1+",c."+id2+",c."+id3+" from "+tableName+" c where c.masterLocationTbl.locationId='"+locId+"' ");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			
			if(id1 !=null && !id1.equals("")){
				queryBuf.append(" order by c."+id1+"  asc");
			}
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+"-->"+String.valueOf(bean[2])+"-->"+String.valueOf(bean[3]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public void saveListOfObjects(ArrayList objList) {
		
		Iterator it	=	objList.iterator();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			while(it.hasNext()) {
				Object obj		=	it.next();
				session.save(obj);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	//Added Aswini
	public String getAssignedStoreDetails(Integer userId) {
		
		String storeName 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("select upt.masterStoreTbl.storeDesc from UserProfilesTbl upt,MasterStoreTbl mst where mst.storeId=upt.masterStoreTbl.storeId and upt.userId="+userId);
			String hqlQuery 		= 	queryBuf.toString();
			storeName 	=	(String)session.createQuery(hqlQuery).uniqueResult();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return storeName;
	}
	public ArrayList roasteredAvailableDoctorsList(Integer deptId) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("from RosterDetailedTbl r where  r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empTypeId in (1086,1106,1001) and r.fullLeave='0' and lower(r.rosterHeaderTbl.empDetailsTbl.employementStatus)='active' and "+getDateFunction()+"(r.date)='"+getCurrentServerDate()+"'");
			if(deptId!=null && deptId!=0){
				queryBuf.append(" and r.rosterHeaderTbl.masterDepartmentTbl.deptId="+deptId+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList roasteredAvailableDoctorsListForIPD(Integer deptId) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("from EmpDetailsTbl e where  e.masterEmpTypeTbl.empTypeId in (1086,1106)");
			if(deptId!=null && deptId!=0){
				queryBuf.append(" and e.masterDepartmentTblByDeptId.deptId="+deptId+" and e.employementStatus='active'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	//Aswini
	public ArrayList searchDoctorsForOrderingInClinicalRecord(Integer deptId) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from EmpDetailsTbl e where  e.masterEmpTypeTbl.empTypeId in (1086,1106,1001)  and employementStatus='active'");
			if(deptId!=null && deptId!=0){
				queryBuf.append(" and e.masterDepartmentTblByDeptId.deptId="+deptId+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}	
	
	public ArrayList getRateTypeForEpisodeType(String episodeType) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			list 	=	(ArrayList)session.createQuery("from MasterRateTypeTbl r where r.episodeType='"+episodeType+"'").list();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}	
	public ArrayList emergencyRatetypeList(String priority) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list 	=	(ArrayList)session.createQuery("from MasterRateTypeTbl r where r.priorityZone='"+priority+"'").list();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}	
	
	
	//sagar
	public ArrayList episodeTypePatientList(String priority) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(priority.equalsIgnoreCase("opd") || priority.equalsIgnoreCase("ipd")){
				list 	=	(ArrayList)session.createQuery("from MasterEpisodePatientTypeTbl r where r.encounterType='"+priority.toUpperCase()+"'").list();
			}else{
				list 	=	(ArrayList)session.createQuery("from MasterEpisodePatientTypeTbl r").list();
			}
			
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	/**
	 * @author Govindaraju V
	 * @param custActGroup
	 * @param doctorId
	 * @param customerId
	 * @param rateType
	 */
	public ArrayList getPriceForService(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		Date 	d		=	new Date(System.currentTimeMillis());
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		String value	=	"";
		
		
		
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			if(serviceId!=null && !serviceId.equals("")){
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+customerId+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
				
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				
				if(list.size()==0){
					if(custObj!=null &&  custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
							
							}
							filterlist	=	list;
						}
						if("Z003".equals(custActGroup)){ //TPA -- corporate
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
							
							}
							filterlist	=	list;
						}
						if("Z010".equals(custActGroup)){ //Self
							if(customerId.equalsIgnoreCase("0110000006")){	
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
								
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
								
							}
							filterlist	=	list;
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price	=	type.getCharge();
						
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							 
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//MAT000003
									if(!"MAT000003".equalsIgnoreCase(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
									//Modified by anil
									//From base tarrif to price picking payer
									value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
									
									if(value!=null &&  !value.equals("")){
										String[] incDis		=	value.split("@");
										if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
											price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
											
										}if(incDis.length>1 && incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
											price	=	price*((100+Double.parseDouble(incDis[1]))/100);
											
										}
										type.setCharge(Math.round(price*100.00)/100.00);
									}
									if(interPatCat>0){//increament for international patients 
										price	=	price*((100+interPatCat)/100);
										type.setCharge(Math.round(price*100.00)/100.00);
									}
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
							
						}else if (type.getValidTo()==null) {
							 
							if(!"MAT000003".equalsIgnoreCase(type.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
								//Modified by anil
								//From base tarrif to price picking payer
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis.length>1 && incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
			}	
			//session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return fianlList;
	}
	
	/**
	 * getting Service Prices from Payer
	 * @param doctorId
	 * @param payerId
	 * @return
	 * author Govind
	 */
	//pharmacy GLAccount Properties Method
	public String getPharmacyGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("pharmacyGlAccount");
	}
	
	public String getOpPharmacyGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("opPharmacyGlAccount");
	}
	
	public String getPharmacyDiscGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("pharmacyDiscGlAccount");
	}
	
	public String getPharmacyVATGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("pharmacyVATGlAccount");
	}
	
	//End pharmacy GLAccount Properties Methods
	

	public String getIpdCashGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdCashGlAccount");
	}
	
	public String getIpdCreditGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdCreditGlAccount");
	}
	
	public String getIpdAdvancePaymentGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdAdvancePaymentGlAccount");
	}
	
	public String getIpdAdvanceRefundGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdAdvanceRefundGlAccount");
	}
	
	public String getIpdDiscountGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdDiscountGlAccount");
	}
	
	public String getLuxuryGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("luxuryGlAccount");
	}
	
	public String getDmoChargesGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("dmoChargesGlAccount");
	}
	
	public String getAdmissionChargesGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("admissionChargesGlAccount");
	}
	
	public String getEmrChargesGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("emrChargesGlAccount");
	}
	
	public String getIpdPharmacyGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ipdPharmacyGlAccount");
	}
	
	public String getOpCashGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("opCashGlAccount");
	}
	
	public String getOpCreditGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("opCreditGlAccount");
	}
	
	public String getVatGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("vatGlAccount");
	}
	
	public String getOpDiscountGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("opDiscountGlAccount");
	}

	public String getTdsGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("tdsGlAccount");
	}
	
	public String getDudGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("dudGlAccount");
	}
	
	public String getCorporateDisGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("corporateDisGlAccount");
	}
	
	public String getDisAllowanceGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("disAllowanceGlAccount");
	}
	
	public String getProfitCenter(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("profitCenter");
	}
	
	public String getNetBankOrChequeGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("netBankOrChequeGlAccount");
	}
	
	public String getNeftGlAccount(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("neftGlAccount");
	}
	
	public String getCostCenter(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("glAccount.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("costCenter");
	}
	/**
	 * @author Govindaraju V
	 * @param custActGroup
	 * @param doctorId
	 * @param customerId
	 * @param rateType
	 */
	public ArrayList getPriceForDoctorService(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		
		String	value			=	 "";
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		Date 	d				=	new Date(System.currentTimeMillis());
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			
			if(doctorId!=null && !doctorId.equals("")){
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				
				if(list.size()==0){
					if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){//	Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							
						}
					}
				}
				if(list.size()==0){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
					
					if(list!=null && list.size()>0){
						filterlist	=	list;
					} 
					if(list.size()==0){
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){	//Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					//fianlList	=	new ArrayList();
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price	=	type.getCharge();
						
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								//From base tarrif to price picking payer
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}else if (type.getValidTo()==null) {
							//Modified by anil
							//From base tarrif to price picking payer
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							if(interPatCat>0){//increament for international patients 
								price	=	price*((100+interPatCat)/100);
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
							
			}
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return fianlList;
	}
	
	/**
	 * @author Govindaraju V
	 * @param custActGroup
	 * @param billHeadCode
	 * @param customerId
	 * @param rateType
	 */
	public String getPriceForServicesIncrement(String custActGroup,String customerId,String billHeadCode,Integer rateType) {
		
		String vaule			=	"";
		ArrayList list			=	new ArrayList();
		ArrayList listHeader	=	new ArrayList();
		ArrayList filterlist	=	new ArrayList();
		Date 	d				=	new Date(System.currentTimeMillis());
		Session session1		= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session1.beginTransaction();
			if(billHeadCode!=null && !billHeadCode.equals("")){
				/* This is to Check with Rate Type */
				list 	=	(ArrayList)session1.createQuery("from MasterPayerRtDtlsTbl c where "+getDateFunction()+"(c.masterPayerRtStrucTbl.validityFrom)<='"+getCurrentServerDate()+"'  and c.masterPayerRtStrucTbl.msCustomerSpTbl.customerSpCode='"+customerId+"'  and c.masterPayerRtStrucTbl.masterRateTypeTbl.rateTypeId="+rateType+" and c.masterBillHeadsTbl.billHeadsCode='"+billHeadCode+"'" ).list();
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				
				/* This is To without Rate Type */
				
				if(filterlist!=null && filterlist.size()==0){
					list 	=	(ArrayList)session1.createQuery("from MasterPayerRtDtlsTbl c where "+getDateFunction()+"(c.masterPayerRtStrucTbl.validityFrom)<='"+getCurrentServerDate()+"'  and c.masterPayerRtStrucTbl.msCustomerSpTbl.customerSpCode='"+customerId+"'  and c.masterPayerRtStrucTbl.masterRateTypeTbl.rateTypeId is null and c.masterBillHeadsTbl.billHeadsCode='"+billHeadCode+"'" ).list();
					if(list!=null && list.size()>0){
						filterlist	=	list;
					}
					
				}
				
				if(list!=null &&  filterlist!=null && filterlist.size()>0  && list.size()>0) {
					Iterator itr	=	filterlist.iterator();
					
					while (itr.hasNext()) {
						MasterPayerRtDtlsTbl type = (MasterPayerRtDtlsTbl) itr.next();
						if(type.getMasterPayerRtStrucTbl()!=null && type.getMasterPayerRtStrucTbl().getValidityTo()!=null  && (type.getMasterPayerRtStrucTbl().getValidityTo().after(d) || sdf.format(type.getMasterPayerRtStrucTbl().getValidityTo()).equals(getCurrentServerDate()))){
							
							if(type.getDiscountPer()!=null){
								vaule	=	vaule+type.getDiscountPer()+"@";
							}
							if(type.getIncrementPer()!=null){
								if(vaule.equals("")){
									vaule	=	"@"+type.getIncrementPer();
								}else {
									vaule	=	vaule+type.getIncrementPer();
								}
							}
							
						}else if (type.getMasterPayerRtStrucTbl()!=null && type.getMasterPayerRtStrucTbl().getValidityTo()==null) {
								if(type.getDiscountPer()!=null){
									vaule	=	vaule+type.getDiscountPer()+"@";
								}
								if(type.getIncrementPer()!=null){
									if(vaule.equals("")){
										vaule	=	"@"+type.getIncrementPer();
									}else {
										vaule	=	vaule+type.getIncrementPer();
									}
								}
						}
						
					}
				}else if (listHeader!=null && filterlist!=null && filterlist.size()>0 && listHeader.size()>0) {
					Iterator itr	=	filterlist.iterator();
					
					while (itr.hasNext()) {
						MasterPayerRtStrucTbl type = (MasterPayerRtStrucTbl) itr.next();
						if(type.getValidityTo()!=null  && (type.getValidityTo().after(d) || sdf.format(type.getValidityTo()).equals(getCurrentServerDate()))){
							if(type.getServiceCharge()!=null){
								vaule	=  "@@"+type.getServiceCharge();
							}
						}else if (type.getValidityTo()==null) {
							if(type.getServiceCharge()!=null){
								vaule	=  "@@"+type.getServiceCharge();
							}
						}
						
					}
				}
			}
			session1.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session1.getTransaction().rollback();
		}finally{
			if(session1.isOpen()){
				session1.close();
			}
		}
		
		return vaule;
	}

	public Hashtable getCountriesListForPatReg(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 			= 	session.createQuery("select countryId,countryDesc,countryFlag from MasterCountryTbl");			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+"@"+String.valueOf(bean[2]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	public Hashtable getStatesListForPatReg(String cID){
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List list			= 	session.createQuery("select stateId,stateDesc,stateFlag from MasterStateTbl where masterCountryTbl.countryId='"+cID+"' order by stateDesc").list();			
			Iterator it				=	list.iterator();
			while(it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				if(bean[2].equals("1")){
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+"@"+String.valueOf(bean[2]));
				}
			}
			it = list.iterator();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				if(!bean[2].equals("1")){
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1])+"@"+String.valueOf(bean[2]));
				}
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
		
	}
	public String  getRoasterDetailsByDoctor(Long emp ,String date){
		
		String roasterID	=	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			roasterID	=	(String)session.createQuery("select a.rosterHeaderTbl.rosterId from RosterDetailedTbl a where a.rosterHeaderTbl.empDetailsTbl.employeeId='"+emp+"' and a.fullLeave='0' and "+getDateFunction()+"(a.date)='"+date+"'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return roasterID;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningOrderNumberAndUpdate(int transactionId, int year, int serviceEntity,String currentNumber) {
		
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear						=	date.format(resultdate);
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					
				}
			}
			
			currentNumber	=	nextNumber;
			String currentRunNo=currentNumber.substring(4);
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
	
	public String getCurrentRunningHistoBarNumberAndUpdate(int transactionId, int year, int serviceEntity,String currentNumber) {
		
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear						=	date.format(resultdate);
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			if(nrange!=null){
				if(nrange[0].toString().equals("1000")){
					nextNumber=nrange[1].toString()+curYear+"-"+nrange[2].toString();
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+"-"+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					
				}
				
			}
			
			
			currentNumber	=	nextNumber;
			String currentRunNo=currentNumber.substring(4);
			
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
	
	
	public String getCurrentRunningNumberAndUpdateWithYear(int transactionId, int year, int serviceEntity,String emptyString) {
		
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear							=	date.format(resultdate);
			synchronized (this) {
				session.beginTransaction();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());
						
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
						
					}
					
				}				
				String currentRunNo=nextNumber.substring(6);
				currentRunNo=1+currentRunNo;
				
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
						qry.executeUpdate();
					
				}
				session.getTransaction().commit();
			}
			
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	
	
	public String getCurrentRunningNumberAndUpdateWithYearForERP(int transactionId, int year, int serviceEntity,String emptyString) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear						=	date.format(resultdate);
			synchronized (this) {
				session.beginTransaction();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
					
				}				
				String currentRunNo=nextNumber.substring(6);
				currentRunNo=1+currentRunNo;
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
					qry.executeUpdate();
				}
				session.getTransaction().commit();
			}
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	
	
	//Bed Service Price
	/**
	 * @author Govindaraju V
	 * @param custActGroup
	 * @param serviceId
	 * @param customerId
	 * @param doctorId
	 * @param rateType
	 * @return document wise id
	 * 
	 */
	public ArrayList getBedPriceForService(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		Date 	d		=	new Date(System.currentTimeMillis());
		String value	=	"";
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			if(serviceId!=null && !serviceId.equals("")){
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
				
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				
				if(list.size()==0){
					if(custObj!=null &&  custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
								
							}
							filterlist	=	list;
						}
						if("Z003".equals(custActGroup)){ //TPA
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
								
							}
							filterlist	=	list;
						}
						if("Z010".equals(custActGroup)){ //Self
							if(customerId.equalsIgnoreCase("0110000006")){	
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
								
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
								
							}
							filterlist	=	list;
						}
					}
				}
	
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price					=	type.getCharge();
						Double roomCharge				=	type.getRoomCharges();
						Double nursingCare				=	type.getNursingCare();
						Double medicalSupportFacility	=	type.getMedicalSupportFacility();
						Double addnlNursingCare			=	type.getAddnlNursingCare();
						Double addnlMedicalSupportFacility=	type.getAddnlMedicalSupportFacility();
						Double luxuryTaxPercentage		=	type.getLuxuryTaxPercentage();
						
						
						Double beforeLuxuryTaxPercentage		=	0.00;
						Double afterLuxuryTaxPercentage		    =	0.00;
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							 
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								//From base tarrif to price picking payer
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
							//room charges
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										roomCharge	=	roomCharge*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										roomCharge	=	roomCharge*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										roomCharge	=	roomCharge*((100+interPatCat)/100);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
									}else{
										type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
									}
									if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
										beforeLuxuryTaxPercentage	=	roomCharge;
										roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
										afterLuxuryTaxPercentage	=	roomCharge;
										
									}
							//nursingCare
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										nursingCare	=	nursingCare*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										nursingCare	=	nursingCare*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										nursingCare	=	nursingCare*((100+interPatCat)/100);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
									}else{
										type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
									}
							//medicalSupportFacility
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										medicalSupportFacility	=	medicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										medicalSupportFacility	=	medicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
									}else{
										type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
									}
									//type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
							//addnlNursingCare
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										addnlNursingCare	=	addnlNursingCare*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										addnlNursingCare	=	addnlNursingCare*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
									}else{
										type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
									}
							//addnlMedicalSupportFacility
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
									}else{
										type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
									}
							//Main charge		
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										price	=	price*((100+interPatCat)/100);
									}
									type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										price	=	price*(1.5);
										type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
									}else{
										type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
									}
								}else{
								//room charges
										if(interPatCat>0){//increament for international patients 
											roomCharge	=	roomCharge*((100+interPatCat)/100);
										}
										//for emg 50% increment on timebase 
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
										}else{
											type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
										}
										if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
											beforeLuxuryTaxPercentage	=	roomCharge;
											roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
											afterLuxuryTaxPercentage	=	roomCharge;
											
										}
								//nursingCare
										
										if(interPatCat>0){//increament for international patients 
											nursingCare	=	nursingCare*((100+interPatCat)/100);
										}
										//for emg 50% increment on timebase 
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
										}else{
											type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
										}
								//medicalSupportFacility
										
										if(interPatCat>0){//increament for international patients 
											medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
										}
										//for emg 50% increment on timebase 
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
										}else{
											type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
										}
								//addnlNursingCare
										
										if(interPatCat>0){//increament for international patients 
											addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
										}
										//for emg 50% increment on timebase 
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
										}else{
											type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
										}
								//addnlMedicalSupportFacility
										
										if(interPatCat>0){//increament for international patients 
											addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
										}
										//for emg 50% increment on timebase 
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
										}else{
											type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
										}
								//Main charge		
										
										if(interPatCat>0){//increament for international patients 
											price	=	price*((100+interPatCat)/100);
										}
										type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											price	=	price*(1.5);
											type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
										}else{
											type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
										}
								}
								
								fianlList.add(type);
							}
							
						}else if (type.getValidTo()==null) {
							
							//Modified by anil
							//From base tarrif to price picking payer
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
						//room charges
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									roomCharge	=	roomCharge*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									roomCharge	=	roomCharge*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									roomCharge	=	roomCharge*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
								}else{
									type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
								}
								if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
									beforeLuxuryTaxPercentage	=	roomCharge;
									roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
									afterLuxuryTaxPercentage	=	roomCharge;
									
								}
						//nursingCare
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									nursingCare	=	nursingCare*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									nursingCare	=	nursingCare*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									nursingCare	=	nursingCare*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
								}else{
									type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
								}
						//medicalSupportFacility
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									medicalSupportFacility	=	medicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									medicalSupportFacility	=	medicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
								}
						//addnlNursingCare
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									addnlNursingCare	=	addnlNursingCare*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									addnlNursingCare	=	addnlNursingCare*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
								}else{
									type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
								}
						//addnlMedicalSupportFacility
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
								}
						//Main charge		
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
								}
								type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}else{
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}
								
							}else{
								   
								   if(roomCharge==null){
									   roomCharge = 1.00;
								   }
								//room charges
								if(interPatCat>0){//increament for international patients 
									roomCharge	=	roomCharge*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
								}else{
									type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
								}
								if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
									beforeLuxuryTaxPercentage	=	roomCharge;
									roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
									afterLuxuryTaxPercentage	=	roomCharge;
									
								}
						//nursingCare
								if(interPatCat>0){//increament for international patients 
									nursingCare	=	nursingCare*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
								}else{
									type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
								}
						//medicalSupportFacility
								if(interPatCat>0){//increament for international patients 
									medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
								}
						//addnlNursingCare
								if(interPatCat>0){//increament for international patients 
									addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
								}else{
									type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
								}
						//addnlMedicalSupportFacility
								if(interPatCat>0){//increament for international patients 
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
								}
						//Main charge	
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
								}
								type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}else{
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}
							
							}
							fianlList.add(type);
						}
					}
				}
			}	
			//session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
		return fianlList;
	}
	public Hashtable getDepartmentListByCondition(){
		 Hashtable ht 				= 	new Hashtable();
		 ArrayList listOfIds 		= 	new ArrayList();
		 Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry	=	"select m.deptId,m.departmentDesc  from MasterDepartmentTbl m where m.departmentCode like 'SPE%' order by m.departmentDesc ";
				Query queryobj 			= 	session.createQuery(qry);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return ht; 
	}
	public Hashtable getDepartmentListForRoster(){
		 Hashtable ht 				= 	new Hashtable();
		 ArrayList listOfIds 		= 	new ArrayList();
		 Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry	=	"select m.deptId,m.departmentDesc  from MasterDepartmentTbl m where (m.departmentCode like 'SPE%' or m.departmentCode like 'OT%' )order by m.departmentDesc ";
				Query queryobj 			= 	session.createQuery(qry);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return ht; 
	}
	
	public ArrayList getGenericNameFromMaterials(){
		ArrayList list 				= 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry	=	"select m.basicMaterialDesc from MsMatServiceHeaderSpTbl m where m.basicMaterialDesc is not null " +
						" group by m.basicMaterialDesc" +
						" order by m.basicMaterialDesc";
				list 			= 	(ArrayList)session.createQuery(qry).list();
				
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return list; 
	}
	
	//only for doctor list
	public Hashtable getMasterTableIdsAndNamesOfDoctor(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public String getPropertyValueByPropertyFileAndPropertyName(String fileName,String property){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream(fileName);
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty(property);
	}
	//@Ramu
	//Web service call for the doctor avilability
	public String getDoctorStatuswithdate(String empCode,String fromTime,String toTime) {
		
		String status	=	"";
		
		try{
    		Service1Locator loc	=	new Service1Locator();
    		IService1 ser		=	loc.getBasicHttpBinding_IService1();
    		status 	=	ser.getDoctorStatuswithdatestring(empCode,fromTime,toTime);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return status;
	}
	
	/**
     * @return 
     * author Anil Kumar T
     */
	public ArrayList<EpisodeServiceRenderedTbl> getTotalIpdPackageService(ArrayList<IpdPackageHdrPatientTbl> ipdPackList){
		
		ArrayList<IpdPacBedTypePatTbl> bedTypeDetails		=	null;
		ArrayList<IpdPacBillHeadsPatTbl> billHDetails 		=	null;
		ArrayList<IpdPacServicePackPatTbl> serDetails 		=	null;
		ArrayList<String> excServiceIdsList 	=	null;
		ArrayList<EpisodeServiceRenderedTbl> serSubList=new ArrayList<EpisodeServiceRenderedTbl>();
		Session session = null;
		try{
			if(ipdPackList!=null && ipdPackList.size()>0){
				session 			= 	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				for (IpdPackageHdrPatientTbl ipdPack : ipdPackList) {
					if(serSubList!=null && serSubList.size()>0){//this block will execute when patient is having more than 1 package
						List<Integer> idsList = new ArrayList<Integer>();
						for (EpisodeServiceRenderedTbl epi : serSubList) {
							idsList.add(epi.getServiceRenderedId());
						}
						serSubList.clear();
						bedTypeDetails			=	tableDetails("IpdPacBedTypePatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());
						serDetails				=	tableDetails("IpdPacServicePackPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());
						billHDetails			=	tableDetails("IpdPacBillHeadsPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());//pdao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPack.getIpdPackageHdrPatientId().toString(), "billHeads");
						//Calculating bed amounts;
						excServiceIdsList =  getExcludeServicesForIPPackage(ipdPack.getIpdPackageHdrPatientId());
						String excServiceIds = "";
						if(excServiceIdsList!=null && excServiceIdsList.size()>0){
							for(String serviceId : excServiceIdsList){
								if(excServiceIds.equals("")){
									excServiceIds = serviceId;
								}else{
									excServiceIds = excServiceIds+"','"+serviceId;
								}
							}
						}else{
							excServiceIds = "000000";//Tempororly assign because in remainingList we are using BEDC000001 along with ServiceId in Qry Now if we have to use this excServiceIds along with BEDC000001 & ServiceId in qry level, So If excServidList is empty then we dint get any problem. 
						}
						//session.beginTransaction();
						ArrayList<EpisodeServiceRenderedTbl> serviceslist=new ArrayList<EpisodeServiceRenderedTbl>();//getting extra services which are not in the package
						//Govind Start
						String rateTypeIDs	=	"";
						if(bedTypeDetails!=null && bedTypeDetails.size()>0){
							for(IpdPacBedTypePatTbl ipBed:bedTypeDetails){
								if(rateTypeIDs.equals("")){
									rateTypeIDs	=	ipBed.getMasterRateTypeTbl().getRateTypeId().toString();
								}else {
									rateTypeIDs =	rateTypeIDs+","+ipBed.getMasterRateTypeTbl().getRateTypeId().toString();
								}
							}
							if(rateTypeIDs!=null && !rateTypeIDs.equalsIgnoreCase("")){
								String sql = "from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and serviceRenderedId in (:serviceRenderedIds)  and  msServicePackRateTbl.masterRateTypeTbl.rateTypeId  in ("+rateTypeIDs+") and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by msServicePackRateTbl.masterRateTypeTbl.rateTypeId";
								ArrayList<EpisodeServiceRenderedTbl> list = (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(sql).setParameterList("serviceRenderedIds", idsList).list();
								for(IpdPacBedTypePatTbl ipBed:bedTypeDetails){
									int bedTypeQty = ipBed.getQuantity();
									int quantity  = 1;
									for(EpisodeServiceRenderedTbl ep:list){
										if(ipBed.getMasterRateTypeTbl().getRateTypeId()==ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId()){
											if(quantity==bedTypeQty || quantity<bedTypeQty){
												//Nothing will do here
											}else {
												serviceslist.add(ep);
											}
											quantity++;
										}
									}//in for
								}//out for
							}
						}
						//in range not in ratetypes
						List<EpisodeServiceRenderedTbl> bedOtherList	=null;
						if(rateTypeIDs!=null && !rateTypeIDs.equalsIgnoreCase("")){
							bedOtherList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and serviceRenderedId in (:serviceRenderedIds) and msServicePackRateTbl.masterRateTypeTbl.rateTypeId not in ("+rateTypeIDs+") and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"'  order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).list();
						}else{
							bedOtherList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and serviceRenderedId in (:serviceRenderedIds) and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"'  order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).list();
						}
						
						for(EpisodeServiceRenderedTbl ep:bedOtherList){
							serviceslist.add(ep);
						}
						//Govind End
						String serviceId="";
						for(IpdPacServicePackPatTbl ser:serDetails){
							if(serviceId.equals("")){
								serviceId=ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							}else{
									serviceId=serviceId+"','"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							}
							Long serItemListCount=(Long)session.createQuery("select count(serviceRenderedId) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and serviceRenderedId in (:serviceRenderedIds) and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' ").setParameterList("serviceRenderedIds", idsList).uniqueResult();
							if(serItemListCount!=null && serItemListCount>ser.getQuantity()){
								int exService=serItemListCount.intValue()-ser.getQuantity();
								List<EpisodeServiceRenderedTbl> exSer=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and serviceRenderedId in (:serviceRenderedIds) and deleteFlag=1 and serviceAvail=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).setMaxResults(exService).list();
								for(EpisodeServiceRenderedTbl exS:exSer){
									serviceslist.add(exS);
								}
							}
						}
						List<EpisodeServiceRenderedTbl> remainingList=null;//services whcih are not in package
						if(!serviceId.equalsIgnoreCase("")){
							remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and serviceRenderedId in (:serviceRenderedIds) and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001','"+serviceId+"','"+excServiceIds+"') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).list();
						}else{
							remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and serviceRenderedId in (:serviceRenderedIds) and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001','"+excServiceIds+"') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).list();
						}
						
						for(EpisodeServiceRenderedTbl ep:remainingList){
							serviceslist.add(ep);
						}
						
						HashMap<String,ArrayList<EpisodeServiceRenderedTbl>> ht=new HashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();//segregating services based on bill head code wise
						for(EpisodeServiceRenderedTbl ep:serviceslist){
							if(ht.containsKey(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode())){
								ArrayList<EpisodeServiceRenderedTbl> esList=ht.get(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode());
								esList.add(ep);
								ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(), esList);
							}else{
								ArrayList<EpisodeServiceRenderedTbl> esList=new ArrayList<EpisodeServiceRenderedTbl>();
								esList.add(ep);
								ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(), esList);
							}
						}
						
						
						String billHeadCode="";
						ArrayList billHList=new ArrayList();
						for(IpdPacBillHeadsPatTbl billH:billHDetails){
							if(billHeadCode.equals("")){
								billHeadCode=billH.getMasterBillHeadsTbl().getBillHeadsCode();
							}else{
								billHeadCode=billHeadCode+"','"+billH.getMasterBillHeadsTbl().getBillHeadsCode();
							}
							billHList.add(billH.getMasterBillHeadsTbl().getBillHeadsCode());
							//Except investigations
							double totAmt= billH.getLimit();
							List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(billH.getMasterBillHeadsTbl().getBillHeadsCode());
							if(billHServiceList!=null && billHServiceList.size()>0){
								for(EpisodeServiceRenderedTbl e:billHServiceList){
									if(totAmt>=(e.getConfirmedQty()*e.getServicePrice())){
										totAmt=totAmt-(e.getConfirmedQty()*e.getServicePrice());
									}else if(totAmt>=0){
										serSubList.add(e);
									}
									if(totAmt<0){
										serSubList.add(e);
									}
								}
							}
						}
						Set<String> keys = ht.keySet();
				        for(String key: keys){
				            if(!billHList.contains(key)){
				            	List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(key);
								for(EpisodeServiceRenderedTbl e:billHServiceList){
									serSubList.add(e);
								}
				            }
				        }
						/* All the Services which are not in IPD package assignment date range*/
						List<EpisodeServiceRenderedTbl> notInList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and serviceRenderedId in (:serviceRenderedIds) and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) not between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").setParameterList("serviceRenderedIds", idsList).list();
						for(EpisodeServiceRenderedTbl ep:notInList){
							serSubList.add(ep);
						}
						/*Exclude services in Package Date Range*/
						if(excServiceIdsList!=null && excServiceIdsList.size()>0){
							String sql = "from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId in (:excServiceIds) and serviceRenderedId in (:serviceRenderedIds) and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId";
							List<EpisodeServiceRenderedTbl> excServList = session.createQuery(sql).setParameterList("excServiceIds", excServiceIdsList).setParameterList("serviceRenderedIds", idsList).list();
							for(EpisodeServiceRenderedTbl ep:excServList){
								serSubList.add(ep);
							}
						}
					}else{ 
						bedTypeDetails			=	tableDetails("IpdPacBedTypePatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());
						serDetails				=	tableDetails("IpdPacServicePackPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());
						billHDetails			=	tableDetails("IpdPacBillHeadsPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPack.getIpdPackageHdrPatientId().toString());//pdao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPack.getIpdPackageHdrPatientId().toString(), "billHeads");
						//Calculating bed amounts;
						excServiceIdsList =  getExcludeServicesForIPPackage(ipdPack.getIpdPackageHdrPatientId());
						String excServiceIds = "";
						if(excServiceIdsList!=null && excServiceIdsList.size()>0){
							for(String serviceId : excServiceIdsList){
								if(excServiceIds.equals("")){
									excServiceIds = serviceId;
								}else{
									excServiceIds = excServiceIds+"','"+serviceId;
								}
							}
						}else{
							excServiceIds = "000000";//Tempororly assign because in remainingList we are using BEDC000001 along with ServiceId in Qry Now if we have to use this excServiceIds along with BEDC000001 & ServiceId in qry level, So If excServidList is empty then we dint get any problem. 
						}
						session.beginTransaction();
						ArrayList<EpisodeServiceRenderedTbl> serviceslist=new ArrayList<EpisodeServiceRenderedTbl>();//getting extra services which are not in the package
						//Govind Start
						String rateTypeIDs	=	"";
						if(bedTypeDetails!=null && bedTypeDetails.size()>0){
							for(IpdPacBedTypePatTbl ipBed:bedTypeDetails){
								if(rateTypeIDs.equals("")){
									rateTypeIDs	=	ipBed.getMasterRateTypeTbl().getRateTypeId().toString();
								}else {
									rateTypeIDs =	rateTypeIDs+","+ipBed.getMasterRateTypeTbl().getRateTypeId().toString();
								}
							}
							if(rateTypeIDs!=null && !rateTypeIDs.equalsIgnoreCase("")){
								ArrayList<EpisodeServiceRenderedTbl> list	=(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'  and  msServicePackRateTbl.masterRateTypeTbl.rateTypeId  in ("+rateTypeIDs+") and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by msServicePackRateTbl.masterRateTypeTbl.rateTypeId ").list();
								for(IpdPacBedTypePatTbl ipBed:bedTypeDetails){
									int bedTypeQty = ipBed.getQuantity();
									int quantity  = 1;
									for(EpisodeServiceRenderedTbl ep:list){
										if(ipBed.getMasterRateTypeTbl().getRateTypeId()==ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId()){
											if(quantity==bedTypeQty || quantity<bedTypeQty){
												//Nothing will do here
											}else {
												serviceslist.add(ep);
											}
											quantity++;
										}
									}//in for
								}//out for
							}
						}
						//in range not in ratetypes
						List<EpisodeServiceRenderedTbl> bedOtherList	=null;
						if(rateTypeIDs!=null && !rateTypeIDs.equalsIgnoreCase("")){
							bedOtherList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and msServicePackRateTbl.masterRateTypeTbl.rateTypeId not in ("+rateTypeIDs+") and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"'  order by serviceRenderedId").list();
						}else{
							bedOtherList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"'  order by serviceRenderedId").list();
						}
						
						for(EpisodeServiceRenderedTbl ep:bedOtherList){
							serviceslist.add(ep);
						}
						//Govind End
						String serviceId="";
						for(IpdPacServicePackPatTbl ser:serDetails){
							if(serviceId.equals("")){
								serviceId=ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							}else{//sudhakar
									serviceId=serviceId+"','"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							}
							Long serItemListCount=(Long)session.createQuery("select count(serviceRenderedId) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' ").uniqueResult();
							if(serItemListCount!=null && serItemListCount>ser.getQuantity()){
								int exService=serItemListCount.intValue()-ser.getQuantity();
								List<EpisodeServiceRenderedTbl> exSer=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1 and serviceAvail=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").setMaxResults(exService).list();
								for(EpisodeServiceRenderedTbl exS:exSer){
									serviceslist.add(exS);
								}
							}
						}
						List<EpisodeServiceRenderedTbl> remainingList=null;//services whcih are not in package
						if(!serviceId.equalsIgnoreCase("")){
							remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001','"+serviceId+"','"+excServiceIds+"') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").list();
						}else{
							remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001','"+excServiceIds+"') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").list();
						}
						
						for(EpisodeServiceRenderedTbl ep:remainingList){
							serviceslist.add(ep);
						}
						
						HashMap<String,ArrayList<EpisodeServiceRenderedTbl>> ht=new HashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();//segregating services based on bill head code wise
						for(EpisodeServiceRenderedTbl ep:serviceslist){
							if(ht.containsKey(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode())){
								ArrayList<EpisodeServiceRenderedTbl> esList=ht.get(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode());
								esList.add(ep);
								ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(), esList);
							}else{
								ArrayList<EpisodeServiceRenderedTbl> esList=new ArrayList<EpisodeServiceRenderedTbl>();
								esList.add(ep);
								ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(), esList);
							}
						}
						
						
						String billHeadCode="";
						ArrayList billHList=new ArrayList();
						for(IpdPacBillHeadsPatTbl billH:billHDetails){
							if(billHeadCode.equals("")){
								billHeadCode=billH.getMasterBillHeadsTbl().getBillHeadsCode();
							}else{
								billHeadCode=billHeadCode+"','"+billH.getMasterBillHeadsTbl().getBillHeadsCode();
							}
							billHList.add(billH.getMasterBillHeadsTbl().getBillHeadsCode());
							//Except investigations
							double totAmt= billH.getLimit();
							List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(billH.getMasterBillHeadsTbl().getBillHeadsCode());
							if(billHServiceList!=null && billHServiceList.size()>0){
								for(EpisodeServiceRenderedTbl e:billHServiceList){
									
									if(totAmt>=(e.getConfirmedQty()*e.getServicePrice())){
										totAmt=totAmt-(e.getConfirmedQty()*e.getServicePrice());
									}else if(totAmt>=0){
										serSubList.add(e);
									}
									if(totAmt<0){
										serSubList.add(e);
									}
								}
							}
						}
						Set<String> keys = ht.keySet();
				        for(String key: keys){
				            if(!billHList.contains(key)){
				            	List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(key);
								for(EpisodeServiceRenderedTbl e:billHServiceList){
									serSubList.add(e);
								}
				            }
				        }
						/* All the Services which are not in IPD package assignment date range*/
						List<EpisodeServiceRenderedTbl> notInList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) not between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId").list();
						
						for(EpisodeServiceRenderedTbl ep:notInList){
							serSubList.add(ep);
						}
						/*Exclude services in Package Date Range*/
						if(excServiceIdsList!=null && excServiceIdsList.size()>0){
							String sql = "from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+ipdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and msMatServiceHeaderSpTbl.materialServiceSpId in (:excServiceIds) and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(ipdPack.getValidityFrom())+"' and '"+ sdf.format(ipdPack.getValidityTo())+"' order by serviceRenderedId";
							List<EpisodeServiceRenderedTbl> excServList = session.createQuery(sql).setParameterList("excServiceIds", excServiceIdsList).list();
							
							for(EpisodeServiceRenderedTbl ep:excServList){
								serSubList.add(ep);
							}
						}
						
					}
				}
				session.getTransaction().commit();
			}
			//session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}
		return serSubList;
	}
	
	public ArrayList<EpisodeServiceRenderedTbl> getTotalRtdPackageService(RtdPackageHdrPatientTbl rtdPack){
		
		ArrayList<RtdPacBillHeadsPatTbl> billHDetails 		=	null;
		ArrayList<RtdPacServicePackPatTbl> serDetails 		=	null;
		ArrayList<EpisodeServiceRenderedTbl> serSubList=new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			serDetails				=	tableDetails("RtdPacServicePackPatTbl", "rtdPackageHdrPatientTbl.rtdPackageHdrPatientId", rtdPack.getRtdPackageHdrPatientId().toString());
			billHDetails			=	tableDetails("RtdPacBillHeadsPatTbl", "rtdPackageHdrPatientTbl.rtdPackageHdrPatientId", rtdPack.getRtdPackageHdrPatientId().toString());//pdao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPack.getIpdPackageHdrPatientId().toString(), "billHeads");
			
			session.beginTransaction();
			ArrayList<EpisodeServiceRenderedTbl> serviceslist=new ArrayList<EpisodeServiceRenderedTbl>();//getting extra services which are not in the package
			
			List<EpisodeServiceRenderedTbl> doctorFeeList	=null;
			
			doctorFeeList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and deleteFlag=1 and serviceAvail=1   order by serviceRenderedId").list();
			
			for(EpisodeServiceRenderedTbl ep:doctorFeeList){
				serviceslist.add(ep);
			}
			String serviceId="";
			for(RtdPacServicePackPatTbl ser:serDetails){
				if(serviceId.equals("")){

					serviceId=ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}else{
						serviceId=serviceId+"','"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}
				Long serItemListCount=(Long)session.createQuery("select count(serviceRenderedId) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' ").uniqueResult();
				if(serItemListCount!=null && serItemListCount>ser.getQuantity()){
					int exService = serItemListCount.intValue()-ser.getQuantity().intValue();
					List<EpisodeServiceRenderedTbl> exSer=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1 and serviceAvail=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").setMaxResults(exService).list();
					for(EpisodeServiceRenderedTbl exS:exSer){
						serviceslist.add(exS);
					}
				}
			}
			List<EpisodeServiceRenderedTbl> remainingList=null;//services whcih are not in package
			if(!serviceId.equalsIgnoreCase("")){
				remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('DROP000021','"+serviceId+"') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			}else{
				remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('DROP000021') and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			}
			
			for(EpisodeServiceRenderedTbl ep:remainingList){
				serviceslist.add(ep);
			}
			
			HashMap<String,ArrayList<EpisodeServiceRenderedTbl>> ht=new HashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();//segregating services based on bill head code wise
			for(EpisodeServiceRenderedTbl ep:serviceslist){
				if(ht.containsKey(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString())){
					ArrayList<EpisodeServiceRenderedTbl> esList=ht.get(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString());
					esList.add(ep);
					ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString(), esList);
				}else{
					ArrayList<EpisodeServiceRenderedTbl> esList=new ArrayList<EpisodeServiceRenderedTbl>();
					esList.add(ep);
					ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString(), esList);
				}
			}
			
			
			String billHeadId="";
			ArrayList billHList=new ArrayList();
			for(RtdPacBillHeadsPatTbl billH:billHDetails){
				if(billHeadId.equals("")){
					billHeadId=billH.getMasterBillHeadsTbl().getBillHeadsId().toString();
				}else{
					billHeadId=billHeadId+"','"+billH.getMasterBillHeadsTbl().getBillHeadsId().toString();
				}
				billHList.add(billH.getMasterBillHeadsTbl().getBillHeadsId().toString());
				//Except investigations
				double totAmt= billH.getLimit();
				List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(billH.getMasterBillHeadsTbl().getBillHeadsId().toString());
				if(billHServiceList!=null && billHServiceList.size()>0){
					for(EpisodeServiceRenderedTbl e:billHServiceList){
						
						if(totAmt>=(e.getConfirmedQty()*e.getServicePrice())){
							totAmt=totAmt-(e.getConfirmedQty()*e.getServicePrice());
						}else if(totAmt>=0){
							serSubList.add(e);
						}
						if(totAmt<0){
							serSubList.add(e);
						}
					}
				}
			}
			Set<String> keys = ht.keySet();
	        for(String key: keys){
	            if(!billHList.contains(key)){
	            	List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(key);
					for(EpisodeServiceRenderedTbl e:billHServiceList){
						serSubList.add(e);
					}
	            }
	        }
			
			List<EpisodeServiceRenderedTbl> notInList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and deleteFlag=1 and serviceAvail=1 and  "+getDateFunction()+"(generatedDate) not between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			
			for(EpisodeServiceRenderedTbl ep:notInList){
				serSubList.add(ep);
			}
			//Govind End
			
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return serSubList;
	}
	
	
	/**
	 * Govind
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList tableDetails(String tableName, String columName, String columValue) {
		ArrayList list						  =	   null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			//Modified For CGSL Requirement/ validation Should be Must Gopi.ch
			if(columName!=null && !columName.equalsIgnoreCase("") && columValue!=null && !columValue.equalsIgnoreCase("")){
				list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"'" ).list();
			}else {
					list 						  =    (ArrayList)session.createQuery("from "+tableName+" ").list();
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;		
	}
	
	public Hashtable getCustomerListforAllTypesExceptGipsaPayer(String custGroup){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.customerSpCode,c.name1 from MsCustomerSpTbl c where c.customerSpCode!='RGIPSA'");
			if(custGroup!=null && !custGroup.equals("") ){
				queryBuf.append(" and c.msCustAcctGrpSpTbl.custAcctGrpSpCode='"+custGroup+"'");
			}
			queryBuf.append(" order by c.name1 asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	public Hashtable getCustomerListforCGHSPayer(String custGroup){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.customerSpCode,c.name1 from MsCustomerSpTbl c where c.customerSpCode='CGHS' and c.customerSpCode not in ('CH13000114','CH13000115','CH13000116','CH13000117') ");
			if(custGroup!=null && !custGroup.equals("") ){
				queryBuf.append(" and c.msCustAcctGrpSpTbl.custAcctGrpSpCode='"+custGroup+"'");
			}
			queryBuf.append(" order by c.name1 asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}	
	
	public Hashtable getMasterReportsIdsAndDesc(int userId,String reportsFlag){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterReportsTbl.reportsCode,c.masterReportsTbl.reportsDesc from ReportsUserAssgnTbl c where c.userProfilesTbl.userId='"+userId+"' and c.masterReportsTbl.reportsFlag='"+reportsFlag+"'  order by c.masterReportsTbl.reportsDesc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}	
	
	public void printStackTraceMessage(Exception e){
		e.printStackTrace();
	}
	
	public Hashtable getTPAListpayerForFinancialDischarge(String patId,String epdId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("select c.msCustomerSpTbl.customerSpCode,c.msCustomerSpTbl.name1 from EpisodePayerPlanTbl c where c.episodeDetailsTbl.episodeId='"+epdId+"'  and c.patientDetailsTbl.patientId='"+patId+"' and (c.msCustomerSpTbl.customerSpCode='0110000006' or c.activePayer=1)");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	 public int updateByQuery(Object obj){
		 int i = 0;
		 String sql = "";
		 Session session 			= 	null;
		 MasterDataTbl mdTbl = (MasterDataTbl)obj;
		 try{
			 session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			 session.beginTransaction();
			 sql = "update MasterDataTbl m set m.dataId='"+mdTbl.getDataId()+"',m.fieldName='"+mdTbl.getFieldName()+"',m.fieldValue='"+mdTbl.getFieldValue()+"' where m.episodeDetailsTbl.episodeId='"+mdTbl.getEpisodeDetailsTbl().getEpisodeId()+"' and m.patientDetailsTbl.patientId='"+mdTbl.getPatientDetailsTbl().getPatientId()+"' and m.masterTemplateTbl.templateId='"+mdTbl.getMasterTemplateTbl().getTemplateId()+"' and m.dataId='"+mdTbl.getDataId()+"'";
			 
			 i = (int)session.createQuery(sql).executeUpdate();
			 session.getTransaction().commit();
			 
		 }catch(Exception e){
			 printStackTraceMessage(e);
			 log.error(e);
		 }
		 
		 return i;
	 }
	 public int updateByQueryForNotesSignOff(Object obj){
		 int i = 0;
		 String sql = "";
		 Session session 			= 	null;
		 MasterDataTbl mdTbl = (MasterDataTbl)obj;
		 try{
			 session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			 session.beginTransaction();
			 sql = "update MasterDataTbl m set m.drafted='"+mdTbl.getDrafted()+"' where m.dataId='"+mdTbl.getDataId()+"'";
			 
			 i = (int)session.createQuery(sql).executeUpdate();
			 session.getTransaction().commit();
			 
		 }catch(Exception e){
			 printStackTraceMessage(e);
				log.error(e);
		 }
		 
		 return i;
	 }
	
	/**
	 * Govindaraju V
     * @param getting object from table .
     * @return HashTable.
     */
	 public LinkedHashMap<String, ArrayList> getDetailsForIPPrint(String episodeId){
			Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
			LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
			LinkedHashMap<String,EpisodeServiceRenderedTbl> htItr	    =	null;
			MasterStoreTbl  MasterStoreTbl = null;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				List<EpisodeServiceRenderedTbl> servicesList	=	session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedDate").list();
				
			    
				session.getTransaction().commit();
				String matGrpId="";
				for(EpisodeServiceRenderedTbl ep:servicesList){
					if(matGrpId==""){
						if(ep.getMasterMaterialGroupSpTbl()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
							matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						}
						htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
					
					}else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){						
						ht.put(matGrpId,new ArrayList(htItr.values()));
						matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
					}
					EpisodeServiceRenderedTbl epser	=	null;
					if("DROP000021,MAT16000812,MAT16000813".contains(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						String empCode	= "";
						if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
							empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
						}
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						} else {
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						}
					}else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						String rateCode	= "";
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
							rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
						}
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							//htItr.remove(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()));
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						} else {
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						}
					}else if(ep.getMasterMaterialGroupSpTbl()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("166")){
						String servicePrice = "";
						String storeDesc = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						if(ep.getMasterStoreTbl()!=null && ep.getBillDisplay()!=null){
							storeDesc =ep.getBillDisplay().toString();
							if(storeDesc!=null){
								MasterStoreTbl =(MasterStoreTbl)util.getObject("MasterStoreTbl","storeId", storeDesc, 0, 0L);
								storeDesc = MasterStoreTbl.getStoreDesc();
							}
						} else{
							storeDesc = "IP PHARMACY";
						}
						if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()))){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()));
							String epserKey = "";
							String epKey = "";
							if(epser != null){
								if(epser.getMsMatServiceHeaderSpTbl() != null & epser.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null && epser.getGeneratedDate() != null){
									epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(epser.getGeneratedDate());
									epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate());
								
								if(epserKey.equals(epKey)){ 
									if( epser.getQuantity() != null &&  ep.getQuantity() != null)
									epser.setQuantity(epser.getQuantity()+ep.getQuantity());
									if(epser.getConfirmedQty() != null && ep.getConfirmedQty() != null)
									epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
								}
								htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()),epser);
								}
							}							
						} else {
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()),ep);
						}
					}else {//For Normal services
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}	
						
						if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						} else {
							htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						}
					}
				}//main list
				if(htItr!=null && htItr.size()>0){
					ht.put(matGrpId,new ArrayList(htItr.values()));
				}
				if(ht!=null && ht.size()>0){
					if(ht.get("116")!=null){
						htFinal.put("116", ht.get("116"));//Bed Charges
					}
					if(ht.get("41")!=null){
						htFinal.put("41", ht.get("41"));//Doctor fee
					}
					if(ht.get("29")!=null){
						htFinal.put("29", ht.get("29"));//Laboratory
					}
					if(ht.get("38")!=null){
						htFinal.put("38", ht.get("38"));//Radiology
					}
					//added code for cardiology and etc...
					if(ht.get("20")!=null){
						htFinal.put("20", ht.get("20"));//cardiology
					}
					if(ht.get("215")!=null){
						htFinal.put("215", ht.get("215"));//Endoscopy
					}
					if(ht.get("24")!=null){
						htFinal.put("24", ht.get("24"));//ENT
					}
					if(ht.get("216")!=null){
						htFinal.put("216", ht.get("216"));//Nuclear Medicine
					}
					
					Enumeration entr	=	(Enumeration) ht.keys();
					ArrayList orderList = new ArrayList();
					orderList.add("116");
					orderList.add("41");
					orderList.add("29");
					orderList.add("38");
					orderList.add("166");
					orderList.add("174");
					orderList.add("117");
					//added code for cardiology and etc...
					orderList.add("20");
					orderList.add("215");
					orderList.add("24");
					orderList.add("216");
					
					String htKey = "";
					while (entr.hasMoreElements()) {
						 htKey = entr.nextElement().toString();
						if(!orderList.contains(htKey)){ 
							htFinal.put(htKey, ht.get(htKey));
						}
					}
					if(ht.get("166")!=null){
						htFinal.put("166", ht.get("166"));//Pharmacy
					}
					if(ht.get("174")!=null){
						htFinal.put("174", ht.get("174"));//Consumbles
					}
					if(ht.get("117")!=null){
						htFinal.put("117", ht.get("117"));//Common Services
					}
					//117
				}
			
			
				if(ht!=null && ht.size()>0){
					htItr.clear();
				}
			
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	 
	 public LinkedHashMap<String, ArrayList> getDetailsForIPPharmacyPrint(String episodeId){
			LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
			Hashtable<String,PharmacyDetailsVO> htItr	=	new Hashtable<String, PharmacyDetailsVO>();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				List<EpisodeServiceRenderedTbl> servicesList	=	session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1 and e.masterMaterialGroupSpTbl.materialGroupSpId in ('166','174') and e.expiryDate is not null ").list();
			    
				List<PharmacyStockIssueItemTbl> drugList		=	session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and p.episodeServiceRenderedTbl.deleteFlag=1 and p.episodeServiceRenderedTbl.serviceAvail=1").list();
			    session.getTransaction().commit();
				List<PharmacyDetailsVO> pharmacyList								=	new ArrayList<PharmacyDetailsVO>();
			    for(EpisodeServiceRenderedTbl e:servicesList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpiryDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpiryDate()));
					}
			    	if(e.getConfirmedQty()!=null){
			    		pVO.setQuantity(e.getConfirmedQty());
			    	}
			    	if(e.getServicePrice()!=null){
			    		pVO.setPrice(e.getServicePrice());
			    	}
			    	pharmacyList.add(pVO);
				}
			    
			    for(PharmacyStockIssueItemTbl e:drugList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getPharStockIssueHeaderTbl().getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getPharStockIssueHeaderTbl().getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpDate()));
					}
			    	if(e.getConfirmQuantity()!=null){
			    		int qty=0;
			    		if(e.getReturnQuantity()!=null){
			    			qty=e.getConfirmQuantity()-e.getReturnQuantity();
			    		}
			    		pVO.setQuantity(qty);
			    	}
			    	if(e.getMrp()!=null){
			    		pVO.setPrice(e.getMrp());
			    	}
			    	if(pVO.getQuantity()>0){
			    		pharmacyList.add(pVO);
			    	}
				}
			    
			    
			    for(PharmacyDetailsVO ep:pharmacyList){
			    	PharmacyDetailsVO epser	=	null;
					if(htItr.containsKey(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo())){
						epser	=	(PharmacyDetailsVO)htItr.get(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo()); 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),epser);
					} else {
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),ep);
					}
				}
			    
				if(htItr!=null && htItr.size()>0){
					htFinal.put("116",new ArrayList(htItr.values()));
				}
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	 public LinkedHashMap<String, ArrayList> getDetailsForRTPharmacyPrint(String episodeId){
			LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
			Hashtable<String,PharmacyDetailsVO> htItr	=	new Hashtable<String, PharmacyDetailsVO>();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				List<EpisodeServiceRenderedTbl> servicesList	=	session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1 and e.masterMaterialGroupSpTbl.materialGroupSpId in ('166','174') and e.expiryDate is not null ").list();
			    
				List<PharmacyStockIssueItemTbl> drugList		=	session.createQuery("from PharmacyStockIssueItemTbl p where p.pharStockIssueHeaderTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and p.episodeServiceRenderedTbl.deleteFlag=1 and p.episodeServiceRenderedTbl.serviceAvail=1").list();
			    session.getTransaction().commit();
				List<PharmacyDetailsVO> pharmacyList								=	new ArrayList<PharmacyDetailsVO>();
			    for(EpisodeServiceRenderedTbl e:servicesList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpiryDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpiryDate()));
					}
			    	if(e.getConfirmedQty()!=null){
			    		pVO.setQuantity(e.getConfirmedQty());
			    	}
			    	if(e.getServicePrice()!=null){
			    		pVO.setPrice(e.getServicePrice());
			    	}
			    	pharmacyList.add(pVO);
				}
			    
			    for(PharmacyStockIssueItemTbl e:drugList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getPharStockIssueHeaderTbl().getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getPharStockIssueHeaderTbl().getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpDate()));
					}
			    	if(e.getConfirmQuantity()!=null){
			    		int qty=0;
			    		if(e.getReturnQuantity()!=null){
			    			qty=e.getConfirmQuantity()-e.getReturnQuantity();
			    		}
			    		pVO.setQuantity(qty);
			    	}
			    	if(e.getMrp()!=null){
			    		pVO.setPrice(e.getMrp());
			    	}
			    	if(pVO.getQuantity()>0){
			    		pharmacyList.add(pVO);
			    	}
				}
			    
			    
			    for(PharmacyDetailsVO ep:pharmacyList){
			    	PharmacyDetailsVO epser	=	null;
			    	
					//For Normal services
					if(htItr.containsKey(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo())){
						epser	=	(PharmacyDetailsVO)htItr.get(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo()); 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),epser);
					} else {
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),ep);
					}
				}
			    
				if(htItr!=null && htItr.size()>0){
					htFinal.put("116",new ArrayList(htItr.values()));
				}
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	} 
	 public LinkedHashMap<String, ArrayList> getDetailsForIPPharmacyPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list){
			LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
			Hashtable<String,PharmacyDetailsVO> htItr	=	new Hashtable<String, PharmacyDetailsVO>();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			String serRenId				=	"";
			try{
				ArrayList<EpisodeServiceRenderedTbl> servicesList =new ArrayList<EpisodeServiceRenderedTbl>();
				for(EpisodeServiceRenderedTbl eps:list){
					if(eps.getExpiryDate()!=null){
						servicesList.add(eps);
					}else{
						if(serRenId.equalsIgnoreCase("")){
							serRenId=eps.getServiceRenderedId().toString();
						}else{
							serRenId=serRenId+","+eps.getServiceRenderedId().toString();
						}
					}
				}
				session.beginTransaction();
				List<PharmacyStockIssueItemTbl> drugList		=   new ArrayList<PharmacyStockIssueItemTbl>();
				if(!serRenId.equalsIgnoreCase("")){
					drugList		=	session.createQuery("from PharmacyStockIssueItemTbl p where p.episodeServiceRenderedTbl.serviceRenderedId in ("+serRenId+") and p.episodeServiceRenderedTbl.deleteFlag=1 and p.episodeServiceRenderedTbl.serviceAvail=1").list();
				}
			    session.getTransaction().commit();
				List<PharmacyDetailsVO> pharmacyList								=	new ArrayList<PharmacyDetailsVO>();
			    for(EpisodeServiceRenderedTbl e:servicesList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpiryDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpiryDate()));
					}
			    	if(e.getConfirmedQty()!=null){
			    		pVO.setQuantity(e.getConfirmedQty());
			    	}
			    	if(e.getServicePrice()!=null){
			    		pVO.setPrice(e.getServicePrice());
			    	}
			    	pharmacyList.add(pVO);
				}
			    
			    for(PharmacyStockIssueItemTbl e:drugList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getPharStockIssueHeaderTbl().getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getPharStockIssueHeaderTbl().getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpDate()));
					}
			    	if(e.getConfirmQuantity()!=null){
			    		int qty=0;
			    		if(e.getReturnQuantity()!=null){
			    			qty=e.getConfirmQuantity()-e.getReturnQuantity();
			    		}
			    		pVO.setQuantity(qty);
			    	}
			    	if(e.getMrp()!=null){
			    		pVO.setPrice(e.getMrp());
			    	}
			    	if(pVO.getQuantity()>0){
			    		pharmacyList.add(pVO);
			    	}
				}
			    
			    
			    for(PharmacyDetailsVO ep:pharmacyList){
			    	PharmacyDetailsVO epser	=	null;
			    	
					//For Normal services
					if(htItr.containsKey(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo())){
						epser	=	(PharmacyDetailsVO)htItr.get(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo()); 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),epser);
					} else {
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),ep);
					}
				}
			    
				if(htItr!=null && htItr.size()>0){
					htFinal.put("116",new ArrayList(htItr.values()));
				}
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	 
	//public LinkedHashMap<String, ArrayList> getDetailsForIPPackagePrint(ArrayList<EpisodeServiceRenderedTbl> servicesList,IpdPackageHdrPatientTbl ipPack){
	 public LinkedHashMap<String, ArrayList> getDetailsForIPPackagePrint(ArrayList<EpisodeServiceRenderedTbl> servicesList,ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList){
		 Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		 LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		 Hashtable<String,EpisodeServiceRenderedTbl> htItr	=	null;
		 try{
			 
			 LinkedHashMap<String,ArrayList<EpisodeServiceRenderedTbl>> sHT=new LinkedHashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();
			 LinkedHashMap<String,ArrayList<EpisodeServiceRenderedTbl>> spHT=new LinkedHashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();
			 HashMap<String, Date> hm = null;
			 if(ipPackHdrList!=null && ipPackHdrList.size()>0){
				 hm = new HashMap<String, Date>();
				 for (IpdPackageHdrPatientTbl ipPack : ipPackHdrList) {
					hm.put(ipPack.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), ipPack.getValidityFrom());
				 }
			 }
			 for(EpisodeServiceRenderedTbl ep:servicesList){
				 if(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode().equalsIgnoreCase("Z0")){
					 if(spHT.containsKey("Package Charges")){
						 ArrayList<EpisodeServiceRenderedTbl> sList=spHT.get("Package Charges");
						
						 sList.add(ep);
						 spHT.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<EpisodeServiceRenderedTbl> sList=new ArrayList<EpisodeServiceRenderedTbl>();
						
						 sList.add(ep);
						 spHT.put("Package Charges", sList);
					 }    
				 }else{
					 if(sHT.containsKey(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString())){
						 ArrayList<EpisodeServiceRenderedTbl> sList=sHT.get(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						 sList.add(ep);
						 sHT.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<EpisodeServiceRenderedTbl> sList=new ArrayList<EpisodeServiceRenderedTbl>();
						 sList.add(ep);
						 sHT.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }
				 }
			 }
			 String matGrpId="";
			 Iterator en			=	sHT.keySet().iterator();
			 while(en.hasNext()) {
				 ArrayList<EpisodeServiceRenderedTbl> epL=sHT.get(en.next().toString());
				 for(EpisodeServiceRenderedTbl ep:epL){
					 if(matGrpId==""){
						 matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						 htItr	    =	new Hashtable<String, EpisodeServiceRenderedTbl>();
					 }else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){
						 ht.put(matGrpId,new ArrayList(htItr.values()));
						 matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						 htItr	    =	new Hashtable<String, EpisodeServiceRenderedTbl>();
					 }
					 EpisodeServiceRenderedTbl epser	=	null;
					 if("DROP000021".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						 String empCode	= "";
						 if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
							 empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
						 }
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						 String rateCode	= "";
						 if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
							 rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
						 }
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }else {//For Normal services
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }	
						 
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }
				 
				 }
			 }
			 if(htItr!=null && htItr.size()>0){
				 ht.put(matGrpId,new ArrayList(htItr.values()));
			 }
			 if(spHT!=null && spHT.get("Package Charges")!=null){
				 htFinal.put("Package Charges",spHT.get("Package Charges"));//Package Charges
			 }
			 if(ht!=null && ht.size()>0){
				 
				 if(ht.get("178")!=null){
					 htFinal.put("178", ht.get("178"));//Implants and others
				 }
				 if(ht.get("116")!=null){
					 htFinal.put("116", ht.get("116"));//Bed Charges
				 }
				 if(ht.get("41")!=null){
					 htFinal.put("41", ht.get("41"));//Doctor fee
				 }
				 if(ht.get("29")!=null){
					 htFinal.put("29", ht.get("29"));//Laboratory
				 }
				 if(ht.get("38")!=null){
					 htFinal.put("38", ht.get("38"));//Radiology
				 }
				 Enumeration entr	=	(Enumeration) ht.keys();
				 ArrayList orderList = new ArrayList();
				 orderList.add("Package Charges");
				 orderList.add("178");
				 orderList.add("116");
				 orderList.add("41");
				 orderList.add("29");
				 orderList.add("38");
				 orderList.add("166");
				 orderList.add("174");
				 orderList.add("117");
				 String htKey = "";
				 while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					 if(!orderList.contains(htKey)){ 
						 htFinal.put(htKey, ht.get(htKey));
					 }
				 }
				 if(ht.get("166")!=null){
					 htFinal.put("166", ht.get("166"));//Pharmacy
				 }
				 if(ht.get("174")!=null){
					 htFinal.put("174", ht.get("174"));//Consumbles
				 }
				 if(ht.get("117")!=null){
					 htFinal.put("117", ht.get("117"));//Common Services
				 }
				 //117
			 }
			 
			 
		 }catch (Exception e) {
			 printStackTraceMessage(e);
			 log.error(e);
		 }
		 return htFinal;
	 }
	
	 
	 public LinkedHashMap<String, ArrayList> getDetailsForRTPackagePrint(ArrayList<EpisodeServiceRenderedTbl> servicesList){
		 Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		 LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		 Hashtable<String,EpisodeServiceRenderedTbl> htItr	=	null;
		 try{
			 
			 LinkedHashMap<String,ArrayList<EpisodeServiceRenderedTbl>> sHT=new LinkedHashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();
			 LinkedHashMap<String,ArrayList<EpisodeServiceRenderedTbl>> spHT=new LinkedHashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();
			 for(EpisodeServiceRenderedTbl ep:servicesList){
				 if(ep.getMsMatServiceHeaderSpTbl().getMtposMara()!=null && ep.getMsMatServiceHeaderSpTbl().getMtposMara().equalsIgnoreCase("ERLA") && ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode().equalsIgnoreCase("Z10")){
					 if(spHT.containsKey("Package Charges")){
						 ArrayList<EpisodeServiceRenderedTbl> sList=sHT.get("Package Charges");
						 sList.add(ep);
						 spHT.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<EpisodeServiceRenderedTbl> sList=new ArrayList<EpisodeServiceRenderedTbl>();
						 sList.add(ep);
						 spHT.put("Package Charges", sList);
					 }                                                                                       
				 }else{
					 if(sHT.containsKey(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
						 ArrayList<EpisodeServiceRenderedTbl> sList=sHT.get(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						 sList.add(ep);
						 sHT.put(""+ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId(), sList);
					 }else{
						 ArrayList<EpisodeServiceRenderedTbl> sList=new ArrayList<EpisodeServiceRenderedTbl>();
						 sList.add(ep);
						 sHT.put(""+ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId(), sList);
					 }
				 }
			 }
			 String matGrpId="";
			 Iterator en			=	sHT.keySet().iterator();
			 while(en.hasNext()) {
				 ArrayList<EpisodeServiceRenderedTbl> epL=sHT.get(en.next().toString());
				 for(EpisodeServiceRenderedTbl ep:epL){
					 if(matGrpId==""){
						 matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						 htItr	    =	new Hashtable<String, EpisodeServiceRenderedTbl>();
					 }else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals(matGrpId)){
						 ht.put(matGrpId,new ArrayList(htItr.values()));
						 matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						 htItr	    =	new Hashtable<String, EpisodeServiceRenderedTbl>();
					 }
					 EpisodeServiceRenderedTbl epser	=	null;
					 if("DROP000021".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						 String empCode	= "";
						 if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
							 empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
						 }
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						 String rateCode	= "";
						 if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
							 rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
						 }
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 //htItr.remove(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()));
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }else {//For Normal services
						 String servicePrice = "";
						 if(ep.getServicePrice()!=null){
							 servicePrice	=	ep.getServicePrice().toString();	
						 }	
						 
						 if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
							 epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							 String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							 String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							 if(epserKey.equals(epKey)){ 
								 epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								 epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							 }
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
						 } else {
							 htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
						 }
					 }
				 
				 }
			 }
			 if(htItr!=null && htItr.size()>0){
				 ht.put(matGrpId,new ArrayList(htItr.values()));
			 }
			 if(ht!=null && ht.size()>0){
				 if(spHT!=null && spHT.get("Package Charges")!=null){
					 htFinal.put("Package Charges",spHT.get("Package Charges"));//Package Charges
				 }
				 if(ht.get("178")!=null){
					 htFinal.put("178", ht.get("178"));//Implants and others
				 }
				 if(ht.get("116")!=null){
					 htFinal.put("116", ht.get("116"));//Bed Charges
				 }
				 if(ht.get("41")!=null){
					 htFinal.put("41", ht.get("41"));//Doctor fee
				 }
				 if(ht.get("29")!=null){
					 htFinal.put("29", ht.get("29"));//Laboratory
				 }
				 if(ht.get("38")!=null){
					 htFinal.put("38", ht.get("38"));//Radiology
				 }
				 Enumeration entr	=	(Enumeration) ht.keys();
				 ArrayList orderList = new ArrayList();
				 orderList.add("Package Charges");
				 orderList.add("178");
				 orderList.add("116");
				 orderList.add("41");
				 orderList.add("29");
				 orderList.add("38");
				 orderList.add("166");
				 orderList.add("174");
				 orderList.add("117");
				 String htKey = "";
				 while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					 if(!orderList.contains(htKey)){ 
						 htFinal.put(htKey, ht.get(htKey));
					 }
				 }
				 if(ht.get("166")!=null){
					 htFinal.put("166", ht.get("166"));//Pharmacy
				 }
				 if(ht.get("174")!=null){
					 htFinal.put("174", ht.get("174"));//Consumbles
				 }
				 if(ht.get("117")!=null){
					 htFinal.put("117", ht.get("117"));//Common Services
				 }
				 //117
			 }
			 
			 
			 //htItr.clear();
		 }catch (Exception e) {
			 printStackTraceMessage(e);
			 log.error(e);
		 }
		 return htFinal;
	 }
	
	 
	/**
	 * Govindaraju V
     * @param getting object from table .
     * @return HashTable.
     */
	 public LinkedHashMap<String, ArrayList> getDetailsForPatientApportion(String episodeId){
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		Hashtable<String,PatientPaymentApportionmentTbl> htItr	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<PatientPaymentApportionmentTbl> servicesList	=	session.createQuery("from PatientPaymentApportionmentTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' order by e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc,e.episodeServiceRenderedTbl.generatedDate").list();
		    
		    
			session.getTransaction().commit();
			String matGrpId="";
			String servicePrice = "";
			for(PatientPaymentApportionmentTbl ep:servicesList){
				if(matGrpId==""){
					matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
					htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
				}else if(!matGrpId.equals("") && !ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){
					ht.put(matGrpId,new ArrayList(htItr.values()));
					matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
					htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
				}
				PatientPaymentApportionmentTbl epser	=	null;
				if("DROP000021".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
					String empCode	= "";
					if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
						empCode	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
					}
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							
							
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						
						
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}else if("BEDC000001".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){
					//Added extra this else if block for Omega Requiremnt for PATIENT ROOMS
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+epser.getPatientContribution()+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						EpisodeServiceRenderedTbl epServBean = ep.getEpisodeServiceRenderedTbl();
						if(epServBean!=null){
							epServBean.setServicePrice(ep.getPatientContribution()/epServBean.getConfirmedQty());
							ep.setEpisodeServiceRenderedTbl(epServBean);
						}
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getPatientContribution()+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}else if("LUXT000001".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ 
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice())){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice()); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+epser.getEpisodeServiceRenderedTbl().getServicePrice();
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice();
						if(epserKey.equals(epKey)){ 
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice(),epser);
					} else {
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+ep.getEpisodeServiceRenderedTbl().getServicePrice(),ep);
					}
				}else {//For Normal services
					servicePrice = "";
					if(ep.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
						servicePrice  = ep.getEpisodeServiceRenderedTbl().getServicePrice().toString();
					}
					if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()))){
						epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate())); 
						String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getEpisodeServiceRenderedTbl().getGeneratedDate());
						String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							
							epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
							epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
							epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
						}
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),epser);
					} else {
						ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getEpisodeServiceRenderedTbl().getGeneratedDate()),ep);
					}
				}
			}//main list
			if(htItr!=null && htItr.size()>0){ //For loop last value 
				ht.put(matGrpId,new ArrayList(htItr.values()));
			}
			if(ht!=null && ht.size()>0){
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
			
			
			//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			if(session.isOpen()){
				session.getTransaction().rollback();
			}
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	
	public LinkedHashMap<String, ArrayList> getDetailsForIPPackagePatientApportion(String episodeId){
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		Hashtable<String,PatientPaymentApportionmentTbl> htItr	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<PatientPaymentApportionmentTbl> servicesList	=	session.createQuery("from PatientPaymentApportionmentTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' order by e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc,e.episodeServiceRenderedTbl.generatedDate").list();
		    
		    
			session.getTransaction().commit();
			
			LinkedHashMap<String,ArrayList<PatientPaymentApportionmentTbl>> sHT=new LinkedHashMap<String, ArrayList<PatientPaymentApportionmentTbl>>();
			 LinkedHashMap<String,ArrayList<PatientPaymentApportionmentTbl>> spHT=new LinkedHashMap<String, ArrayList<PatientPaymentApportionmentTbl>>();
			 for(PatientPaymentApportionmentTbl ep:servicesList){
				 if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode().equalsIgnoreCase("Z0")){
					 if(spHT.containsKey("Package Charges")){
						 ArrayList<PatientPaymentApportionmentTbl> sList=sHT.get(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						 ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						 ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						 sList.add(ep);
						 spHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<PatientPaymentApportionmentTbl> sList=new ArrayList<PatientPaymentApportionmentTbl>();
						 ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						 ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						 sList.add(ep);
						 spHT.put("Package Charges", sList);
					 }                                                                                       
				 }else{
					 if(sHT.containsKey(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
						 ArrayList<PatientPaymentApportionmentTbl> sList=sHT.get(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						 sList.add(ep);
						 sHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<PatientPaymentApportionmentTbl> sList=new ArrayList<PatientPaymentApportionmentTbl>();
						 sList.add(ep);
						 sHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }
				 }
			 }
			 String matGrpId="";
			 Iterator en			=	sHT.keySet().iterator();
			 while(en.hasNext()) {
				 ArrayList<PatientPaymentApportionmentTbl> epL=sHT.get(en.next().toString());
				 for(PatientPaymentApportionmentTbl ep:epL){
						if(matGrpId==""){
							matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
							htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
						}else if(!matGrpId.equals("") && !ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){
							ht.put(matGrpId,new ArrayList(htItr.values()));
							matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
							htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
						}
						PatientPaymentApportionmentTbl epser	=	null;
						if("DROP000021".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
							String empCode	= "";
							if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
								empCode	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
							}
							if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()))){
								epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate())); 
								String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(epser.getGeneratedDate());
								String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate());
								if(epserKey.equals(epKey)){ 
									
									
									epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
									epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
									epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
									epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
								}
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()),epser);
							} else {
								
								
								ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
								ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()),ep);
							}
						}else {//For Normal services
							if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()))){
								epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate())); 
								String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(epser.getGeneratedDate());
								String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate());
								if(epserKey.equals(epKey)){ 
									
									epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
									epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
									epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
									epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
								}
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()),epser);
							} else {
								
								
								ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
								ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()),ep);
							}
						}
					}
			 }
			//main list
			if(htItr!=null && htItr.size()>0){ //For loop last value 
				ht.put(matGrpId,new ArrayList(htItr.values()));
			}
			if(ht!=null && ht.size()>0){
				if(spHT!=null && spHT.get("Package Charges")!=null){
					 htFinal.put("Package Charges",spHT.get("Package Charges"));//Package Charges
				 }
				 if(ht.get("178")!=null){
					 htFinal.put("178", ht.get("178"));//Implants and others
				 }
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("Package Charges");
				 orderList.add("178");
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
			
			
			//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			if(session.isOpen()){
				session.getTransaction().rollback();
			}
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	public LinkedHashMap<String, ArrayList> getDetailsForRTPackagePatientApportion(String episodeId){
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		Hashtable<String,PatientPaymentApportionmentTbl> htItr	=	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<PatientPaymentApportionmentTbl> servicesList	=	session.createQuery("from PatientPaymentApportionmentTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' order by e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId,e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc,e.episodeServiceRenderedTbl.generatedDate").list();
		    
		    
			session.getTransaction().commit();
			
			LinkedHashMap<String,ArrayList<PatientPaymentApportionmentTbl>> sHT=new LinkedHashMap<String, ArrayList<PatientPaymentApportionmentTbl>>();
			 LinkedHashMap<String,ArrayList<PatientPaymentApportionmentTbl>> spHT=new LinkedHashMap<String, ArrayList<PatientPaymentApportionmentTbl>>();
			 for(PatientPaymentApportionmentTbl ep:servicesList){
				 if(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara()!=null && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMtposMara().equalsIgnoreCase("ERLA") && ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode().equalsIgnoreCase("Z10")){
					 if(spHT.containsKey("Package Charges")){
						 ArrayList<PatientPaymentApportionmentTbl> sList=sHT.get(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						 ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						 ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						 sList.add(ep);
						 spHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<PatientPaymentApportionmentTbl> sList=new ArrayList<PatientPaymentApportionmentTbl>();
						 ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
						 ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
						 sList.add(ep);
						 spHT.put("Package Charges", sList);
					 }                                                                                       
				 }else{
					 if(sHT.containsKey(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
						 ArrayList<PatientPaymentApportionmentTbl> sList=sHT.get(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						 sList.add(ep);
						 sHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }else{
						 ArrayList<PatientPaymentApportionmentTbl> sList=new ArrayList<PatientPaymentApportionmentTbl>();
						 sList.add(ep);
						 sHT.put(ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString(), sList);
					 }
				 }
			 }
			 String matGrpId="";
			 Iterator en			=	sHT.keySet().iterator();
			 while(en.hasNext()) {
				 ArrayList<PatientPaymentApportionmentTbl> epL=sHT.get(en.next().toString());
				 for(PatientPaymentApportionmentTbl ep:epL){
						if(matGrpId==""){
							matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
							htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
						}else if(!matGrpId.equals("") && !ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals(matGrpId)){
							ht.put(matGrpId,new ArrayList(htItr.values()));
							matGrpId	=	ep.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
							htItr	    =	new Hashtable<String, PatientPaymentApportionmentTbl>();
						}
						PatientPaymentApportionmentTbl epser	=	null;
						if("DROP000021".equals(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
							String empCode	= "";
							if(ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
								empCode	=	ep.getEpisodeServiceRenderedTbl().getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
							}
							if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()))){
								epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate())); 
								String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(epser.getGeneratedDate());
								String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate());
								if(epserKey.equals(epKey)){ 
									
									
									epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
									epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
									epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
									epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
								}
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()),epser);
							} else {
								
								
								ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
								ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()),ep);
							}
						}else {//For Normal services
							if(htItr.containsKey(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()))){
								epser	=	(PatientPaymentApportionmentTbl)htItr.get(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate())); 
								String epserKey = epser.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(epser.getGeneratedDate());
								String epKey = ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate());
								if(epserKey.equals(epKey)){ 
									
									epser.setQuantity(epser.getQuantity()+ep.getEpisodeServiceRenderedTbl().getQuantity());
									epser.setConfirmedQty(epser.getConfirmedQty()+ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
									epser.setPatientContribution(epser.getPatientContribution()+ep.getPatientContribution());
									epser.setTpa1Contribution(epser.getTpa1Contribution()+ep.getTpa1Contribution());
								}
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()),epser);
							} else {
								
								
								ep.setQuantity(ep.getEpisodeServiceRenderedTbl().getQuantity());
								ep.setConfirmedQty(ep.getEpisodeServiceRenderedTbl().getConfirmedQty());
								htItr.put(ep.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+sdf.format(ep.getGeneratedDate()),ep);
							}
						}
					}
			 }
			//main list
			if(htItr!=null && htItr.size()>0){ //For loop last value 
				ht.put(matGrpId,new ArrayList(htItr.values()));
			}
			if(ht!=null && ht.size()>0){
				if(spHT!=null && spHT.get("Package Charges")!=null){
					 htFinal.put("Package Charges",spHT.get("Package Charges"));//Package Charges
				 }
				 if(ht.get("178")!=null){
					 htFinal.put("178", ht.get("178"));//Implants and others
				 }
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("Package Charges");
				 orderList.add("178");
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
			
			
			//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			if(session.isOpen()){
				session.getTransaction().rollback();
			}
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	
	public Hashtable<String, ArrayList<BedChargesVO>> getRateTypeWiseBedChargesForSelf(ArrayList<EpisodeServiceRenderedTbl> list){
		Hashtable<String,ArrayList<BedChargesVO>>	ht	=	new Hashtable();
		try{
			
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			for(EpisodeServiceRenderedTbl bean:list){
				double roomCharges=0.00;
				double nursingCare=0.00;
				double medicalSupportFacility=0.00;
				double addNursingCare=0.00;
				double addMedicalSupport=0.00;
				double luxuryTax=0.00;
				String genDate = "";
				if(bean.getRoomCharges()!=null){
					roomCharges=bean.getRoomCharges();
				}
				if(bean.getNursingCare()!=null){// HOSPITALITY CHARGES
					nursingCare=bean.getNursingCare();
				}
				if(bean.getMedicalSupportFacility()!=null){//MEDICAL UTILITY CHARGES
					medicalSupportFacility=bean.getMedicalSupportFacility();
				}
				if(bean.getAddnlNursingCare()!=null){
					addNursingCare=bean.getAddnlNursingCare();
				}
				if(bean.getAddnlMedicalSupportFacility()!=null){
					addMedicalSupport=bean.getAddnlMedicalSupportFacility();
				}
				if(bean.getLuxuryTaxAmount()!=null){
					luxuryTax=bean.getLuxuryTaxAmount();
				}
				if(bean.getGeneratedDate()!=null){
					genDate = sdf1.format(bean.getGeneratedDate());
				}
				if(bean.getServicePrice()==(roomCharges+nursingCare+medicalSupportFacility+addNursingCare+addMedicalSupport+luxuryTax)){
					
					if(ht.containsKey(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString()+""+genDate)){
						
						
						ArrayList<BedChargesVO> bedList	=	new ArrayList<BedChargesVO>();
						bedList	=	ht.get(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString()+""+genDate);
						BedChargesVO	vo0		=	new BedChargesVO();
						BedChargesVO	vo1		=	new BedChargesVO();
						BedChargesVO	vo2		=	new BedChargesVO();
						BedChargesVO	vo3		=	new BedChargesVO();
						BedChargesVO	vo4		=	new BedChargesVO();
						BedChargesVO	vo5		=	new BedChargesVO();
						vo0	=	bedList.get(0);
						vo1	=	bedList.get(1);
						vo2	=	bedList.get(2);
						vo3	=	bedList.get(3);
						vo4	=	bedList.get(4);
						vo5	=	bedList.get(5);
						if(bean.getRoomCharges()!=null){//room charges
							Integer qauntity	=	vo0.getQuantity();
							vo0.setQuantity(qauntity+bean.getConfirmedQty());
							vo0.setGenDate(genDate);
						}
						if(bean.getNursingCare()!=null){
							Integer qauntity	=	vo1.getQuantity();
							vo1.setQuantity(qauntity+bean.getConfirmedQty());
							vo1.setGenDate(genDate);
						}
						if(bean.getMedicalSupportFacility()!=null){
							Integer qauntity	=	vo2.getQuantity();
							vo2.setQuantity(qauntity+bean.getConfirmedQty());
							vo2.setGenDate(genDate);
						}
						if(bean.getAddnlNursingCare()!=null){
							Integer qauntity	=	vo3.getQuantity();
							vo3.setQuantity(qauntity+bean.getConfirmedQty());
							vo3.setGenDate(genDate);
						}
						if(bean.getAddnlMedicalSupportFacility()!=null){
							Integer qauntity	=	vo4.getQuantity();
							vo4.setQuantity(qauntity+bean.getConfirmedQty());
							vo4.setGenDate(genDate);
						}
						if(bean.getLuxuryTaxAmount()!=null){
							Integer qauntity	=	vo5.getQuantity();
							vo5.setQuantity(qauntity+bean.getConfirmedQty());
							vo5.setGenDate(genDate);
						}
						bedList.removeAll(bedList);
						bedList.add(vo0);
						bedList.add(vo1);
						bedList.add(vo2);
						bedList.add(vo3);
						bedList.add(vo4);
						bedList.add(vo5);
						ht.remove(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString()+""+genDate);
						ht.put(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString()+""+genDate,bedList);
					}else{
						
						
						BedChargesVO	vo0	=	new BedChargesVO();
						BedChargesVO	vo1	=	new BedChargesVO();
						BedChargesVO	vo2	=	new BedChargesVO();
						BedChargesVO	vo3	=	new BedChargesVO();
						BedChargesVO	vo4	=	new BedChargesVO();
						BedChargesVO	vo5	=	new BedChargesVO();
						String serviceAlais="";
						if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase("")){
							serviceAlais=bean.getServiceAlias();
						}else{
							serviceAlais=bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc();
						}
						ArrayList<BedChargesVO>		bedList	=	new ArrayList<BedChargesVO>();
						if(bean.getRoomCharges()!=null && bean.getRoomCharges()>0){
							
							if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
								vo0.setName(bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+" ("+bean.getMasterBedTbl().getBedName()+") Bed Charges");
							}else{
								vo0.setName(serviceAlais);
							}
							vo0.setPrice(bean.getRoomCharges());
							vo0.setQuantity(bean.getQuantity());
							vo0.setGenDate(genDate);
						}else{
							
							if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null){
								vo0.setName(bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()+" ("+bean.getMasterBedTbl().getBedName()+") Bed Charges");
							}else{
								vo0.setName(serviceAlais);
							}
							vo0.setPrice(0.00);
							vo0.setQuantity(0);
							vo0.setGenDate(genDate);
						}
						if(bean.getNursingCare()!=null && bean.getNursingCare()>0){
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo1.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Hospitality Charges");//Changed For OMEGA(Just label change)
							}else{
								vo1.setName("Hospitality Charges");//Changed For OMEGA(Just label change)
							}
							vo1.setPrice(bean.getNursingCare());
							vo1.setQuantity(bean.getQuantity());
							vo1.setGenDate(genDate);
						}else{
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo1.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Hospitality Charges");//Changed For OMEGA(Just label change)
							}else{
								vo1.setName("Hospitality Charges");//Changed For OMEGA(Just label change)
							}
							vo1.setPrice(0.00);
							vo1.setQuantity(0);
							vo1.setGenDate(genDate);
						}
						if(bean.getMedicalSupportFacility()!=null && bean.getMedicalSupportFacility()>0){
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo2.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Medicalutility Charges");//Changed For OMEGA(Just label change)
							}else{
								vo2.setName("Medicalutility Charges");//Changed For OMEGA(Just label change)
							}
							vo2.setPrice(bean.getMedicalSupportFacility());
							vo2.setQuantity(bean.getQuantity());
							vo2.setGenDate(genDate);
						}else{
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo2.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Medicalutility Charges");//Changed For OMEGA(Just label change)
							}else{
								vo2.setName("Medicalutility Charges");//Changed For OMEGA(Just label change)
							}
							vo2.setPrice(0.00);
							vo2.setQuantity(0);
							vo2.setGenDate(genDate);
						}
						if(bean.getAddnlNursingCare()!=null && bean.getAddnlNursingCare()>0){
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo3.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Additional Nursing Care");
							}else{
								vo3.setName("Additional Nursing Care");
							}
							vo3.setPrice(bean.getAddnlNursingCare());
							vo3.setQuantity(bean.getQuantity());
							vo3.setGenDate(genDate);
						}else{
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo3.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Additional Nursing Care");
							}else{
								vo3.setName("Additional Nursing Care");
							}
							vo3.setPrice(0.00);
							vo3.setQuantity(0);
							vo3.setGenDate(genDate);
						}
						if(bean.getAddnlMedicalSupportFacility()!=null && bean.getAddnlMedicalSupportFacility()>0){
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo4.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Additional Medical Support Facility");
							}else{
								vo4.setName("Additional Medical Support Facility");
							}
							vo4.setPrice(bean.getAddnlMedicalSupportFacility());
							vo4.setQuantity(bean.getQuantity());
							vo4.setGenDate(genDate);
						}else{
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo4.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Additional Medical Support Facility");
							}else{
								vo4.setName("Additional Medical Support Facility");
							}
							vo4.setPrice(0.00);
							vo4.setQuantity(0);
							vo4.setGenDate(genDate);
						}
						if(bean.getLuxuryTaxAmount()!=null && bean.getLuxuryTaxAmount()>0){
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo5.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Luxury Tax");
							}else{
								vo5.setName("Luxury Tax");
							}
							vo5.setPrice(bean.getLuxuryTaxAmount());
							vo5.setQuantity(bean.getQuantity());
							vo5.setGenDate(genDate);
						}else{
							if(bean.getMsServicePackRateTbl()!=null && bean.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
								vo5.setName(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" "+"Luxury Tax");
							}else{
								vo5.setName("Luxury Tax");
							}
							vo5.setPrice(0.00);
							vo5.setQuantity(0);
							vo5.setGenDate(genDate);
						}
						bedList.add(0,vo0);
						bedList.add(1,vo1);
						bedList.add(2,vo2);
						bedList.add(3,vo3);
						bedList.add(4,vo4);
						bedList.add(5,vo5);
						ht.put(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString()+""+genDate,bedList);
					}
				}else{
					
					if(ht.containsKey(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+""+bean.getServicePrice()+""+genDate)){
						
						
						ArrayList<BedChargesVO> bedList	=	new ArrayList<BedChargesVO>();
						bedList	=	ht.get(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+""+bean.getServicePrice()+""+genDate);
						BedChargesVO	vo0		=	new BedChargesVO();
						vo0	=	bedList.get(0);
						if(bean.getServicePrice()!=null){//room charges
							Integer qauntity	=	vo0.getQuantity();
							vo0.setQuantity(qauntity+bean.getConfirmedQty());
							vo0.setGenDate(genDate);
						}
						bedList.removeAll(bedList);
						bedList.add(vo0);
						ht.remove(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+""+bean.getServicePrice()+""+genDate);
						ht.put(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+""+bean.getServicePrice()+""+genDate,bedList);
					}else{
						
						
						BedChargesVO	vo0	=	new BedChargesVO();
						ArrayList<BedChargesVO>		bedList	=	new ArrayList<BedChargesVO>();
						String serviceAlais="";
						if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase("")){
							serviceAlais=bean.getServiceAlias();
						}else{
							serviceAlais=bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc();
						}
						vo0.setName(serviceAlais);
						vo0.setPrice(bean.getServicePrice());
						vo0.setQuantity(bean.getQuantity());
						vo0.setGenDate(genDate);
						if(bean.getServiceCode()!=null){
							vo0.setServiceCode(bean.getServiceCode());
						}else{
							vo0.setServiceCode("");
						}
						bedList.add(0,vo0);
						ht.put(bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+""+bean.getServicePrice()+""+genDate,bedList);
					}
				}
			}
			//htItr.clear();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable<String, ArrayList<BedChargesVO>> getRateTypeWiseBedChargesForPayer(ArrayList<EpisodeServiceRenderedTbl> list){
		Hashtable<String,ArrayList<BedChargesVO>>	ht	=	new Hashtable();
		try{
			for(EpisodeServiceRenderedTbl bean:list){
				String rateType="";
				String rateTypeDesc="";
				String genDate="";
				SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
				if(bean.getGeneratedDate()!=null){
					genDate = sdf1.format(bean.getGeneratedDate());
				}
				if(bean.getMsServicePackRateTbl()!=null){
					rateType=bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
					rateTypeDesc=bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+" Bed Charges";
				}
				if(ht.containsKey(rateType+""+bean.getServicePrice())){
					
					
					ArrayList<BedChargesVO> bedList	=	new ArrayList<BedChargesVO>();
					bedList	=	ht.get(rateType+""+bean.getServicePrice());
					BedChargesVO	vo0		=	new BedChargesVO();
					BedChargesVO	vo1		=	new BedChargesVO();
					vo0	=	bedList.get(0);
					vo1	=	bedList.get(1);
					if(bean.getServicePrice()!=null){//room charges
						Integer qauntity	=	vo0.getQuantity();
						vo0.setQuantity(qauntity+bean.getConfirmedQty());
						vo0.setGenDate(genDate);
					}
					if(bean.getLuxuryTaxAmount()!=null){
						Integer qauntity	=	vo1.getQuantity();
						vo1.setQuantity(qauntity+bean.getConfirmedQty());
						vo1.setGenDate(genDate);
					}
					bedList.removeAll(bedList);
					bedList.add(vo0);
					bedList.add(vo1);
					ht.remove(rateType+""+bean.getServicePrice());
					ht.put(rateType+""+bean.getServicePrice(),bedList);
				}else{
					
					
					BedChargesVO	vo0	=	new BedChargesVO();
					BedChargesVO	vo1	=	new BedChargesVO();
					ArrayList<BedChargesVO>		bedList	=	new ArrayList<BedChargesVO>();
					if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase("")){
						vo0.setName(bean.getServiceAlias());
					}else{
						vo0.setName(rateTypeDesc);
					}
					vo0.setName(rateTypeDesc);
					double serviceprice=0.00;
					if(bean.getLuxuryTaxAmount()!=null){
						serviceprice=bean.getServicePrice()-bean.getLuxuryTaxAmount();
					}
					vo0.setPrice(serviceprice);
					vo0.setQuantity(bean.getQuantity());
					vo0.setGenDate(genDate);
					if(bean.getServiceCode()!=null){
						vo0.setServiceCode(bean.getServiceCode());
					}else{
						vo0.setServiceCode("");
					}
					if(bean.getLuxuryTaxAmount()!=null && bean.getLuxuryTaxAmount()>0){
						vo1.setName("Luxury Tax");
						vo1.setPrice(bean.getLuxuryTaxAmount());
						vo1.setQuantity(bean.getQuantity());
						vo1.setGenDate(genDate);
					}else{
						vo1.setName("");
						vo1.setPrice(0.00);
						vo1.setQuantity(0);
						vo1.setGenDate(genDate);
					}
					bedList.add(0,vo0);
					bedList.add(1,vo1);
					ht.put(rateType+""+bean.getServicePrice(),bedList);
				}
			}
			//htItr.clear();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public LinkedHashMap<String, PatientMainMenuVO> getSummaryDetailsForIPPrint(ArrayList<PatientMainMenuVO> list){
		Hashtable<String,PatientMainMenuVO> ht		=	new Hashtable<String, PatientMainMenuVO>();
		LinkedHashMap<String,PatientMainMenuVO> htFinal	=	new LinkedHashMap<String, PatientMainMenuVO>();
		try{
			
			
			for(PatientMainMenuVO ep:list){
				
				ht.put(String.valueOf(ep.getServiceGroupId()), ep);
			}//main list
			
			
			if(ht!=null && ht.size()>0){
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
			
			
			
			
			//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return htFinal;
	}
	public LinkedHashMap<String, PatientMainMenuVO> getSummaryDetailsForRTPrint(ArrayList<PatientMainMenuVO> list){
		Hashtable<String,PatientMainMenuVO> ht		=	new Hashtable<String, PatientMainMenuVO>();
		LinkedHashMap<String,PatientMainMenuVO> htFinal	=	new LinkedHashMap<String, PatientMainMenuVO>();
		try{
			
			
			for(PatientMainMenuVO ep:list){
				
				ht.put(String.valueOf(ep.getServiceGroupId()), ep);
			}//main list
			
			
			if(ht!=null && ht.size()>0){
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
			
			
			
			
			//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return htFinal;
	}
	
	
	
	public String getLastUpdatedBy(String episodeId){
		String prepareBy	=	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> list=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+episodeId+"' order by generatedDate").setMaxResults(1).list();
			session.getTransaction().commit();
			for(EpisodeServiceRenderedTbl ep:list){
				if(ep.getUpdatedBy() != null && !ep.getUpdatedBy().equals(""))
				prepareBy=ep.getUpdatedBy();
				else
					prepareBy=ep.getGeneratedBy();
			}
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			if(session.isOpen()){
				session.getTransaction().rollback();
			}
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return prepareBy;
	}
	
	public PatientMainMenuVO getCorporatePaymentDetailsByEpisode(String episodeId){
		PatientMainMenuVO bean = new PatientMainMenuVO();
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] obj=(Object[])session.createQuery("select sum(payAmount),sum(discount+disallowance+tds) from CorporatePartialPaymentTbl where episodeDetailsTbl.episodeId='"+episodeId+"'").uniqueResult();
			session.getTransaction().commit();
			if(obj!=null){
				if(obj[0]!=null && !obj[0].toString().equalsIgnoreCase("")){
					bean.setAmtReceived(Double.parseDouble(obj[0].toString()));
				}
				if(obj[1]!=null && !obj[1].toString().equalsIgnoreCase("")){
					bean.setDiscAmount(Double.parseDouble(obj[1].toString()));
				}
			}
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	public String getInvoiceNo(String episodeId,String condition){
		String invoiceNo="";
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String invNo="";
			if(condition.equalsIgnoreCase("payer")){
				invNo=(String)session.createQuery("select (payerInvoiceSpNo) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and payerInvoiceSpNo is not null group by payerInvoiceSpNo").uniqueResult();
			}else{
				invNo=(String)session.createQuery("select (invoiceSpNo) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and invoiceSpNo is not null group by invoiceSpNo").uniqueResult();
			}
			if(invNo!=null && !invNo.equalsIgnoreCase("")){
				String invN[]=invNo.split("_");
				invoiceNo=invN[1];
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return invoiceNo;
	}
	
	public boolean checkRouteForPharmacy(String materialId,String materialRoute){
		
		boolean availFlag		=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String route		=	(String)session.createQuery("select masterRouteTbl.routeCode from MatRouteAssgnTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and masterRouteTbl.routeCode='"+materialRoute+"'").uniqueResult();
			if(route!=null && !route.equalsIgnoreCase("")){
				availFlag		=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return availFlag;
	}
	
	
	public String getActivePayerPlanForPatientRank(String patientId,String episodeId){
		
		String epd				=	"";
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			epd								=	(String)session.createQuery("select rank from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer=1").uniqueResult();
		
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return epd;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	
	public Hashtable getMasterTableIdsLongAndNames(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Long.parseLong(String.valueOf(bean[0])));
				ht.put(Long.parseLong(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public boolean genericUpdate(String tableName ,String updateCol1,String val1,String updateCol2,String val2,String colWhere,String valWhere)throws Exception {
		  int i = 0;
		  boolean flag = false;
		  boolean checkFlag	=	true;
		  try{
			  Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();			
			  session.beginTransaction();
			  StringBuffer sb	=	new StringBuffer("update "+tableName+" t  ");
			  if(updateCol1!=null && !updateCol1.equals("") && val1 != null &&  !val1.equals("")){
					sb.append(checkFlag ? " set " : " , ");
					sb.append(" t."+updateCol1+" = '"+val1+"'");
					checkFlag 		= 	false;
			  }
			  if(updateCol2!=null && !updateCol2.equals("") && val2 != null &&  !val2.equals("")){
					sb.append(checkFlag ? " set " : " , ");
					sb.append(" t."+updateCol2+" = '"+val2+"'");
					checkFlag 		= 	false;
			  }
			  sb.append(" where t."+colWhere+"= '"+valWhere+"' ");
			  Query queryobj 					=	session.createQuery(sb.toString());
			  i 							=	queryobj.executeUpdate();
			  session.beginTransaction().commit();
			  if(i>0) {
				  flag 						=	true;
			  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return flag;		
	}	
	public long getglIdfromvenId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	null;
		long glId         				=   0;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			glId							=	(Long)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return glId;
	}
	
	public boolean getBooleanFromId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	null;
		boolean flag         				=   false;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			flag							=	(Boolean)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return flag;
	}
	public String getDownPayAdv(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	null;
		String glDesc         				=   "";
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			glDesc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return glDesc;
	}	
	
	public double getMovingPrice(int matId){
		Session session 					= 	null;
		double movingPrice         			=   0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			movingPrice						=	(Double)session.createQuery("select movingPrice from MasterMaterialServiceHeaderTbl t where t.materialServiceId='"+matId+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return movingPrice;
	}	
	public boolean updateCurrentRunningNumberforvendor(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(3); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public String getCurrentRunningNumberforvendor(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			
			if(nrange!=null){
				
				if(String.valueOf(nrange[0]).equals("1000000")){
					
					
					nextNumber=nrange[1].toString()+Long.parseLong(nrange[2].toString());
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberforcustadvance(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
			session.getTransaction().commit();
			
			if(nrange!=null){
				
				if(String.valueOf(nrange[0]).equals("1000000")){
					
					
					nextNumber=nrange[1].toString()+Long.parseLong(nrange[2].toString());
					
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					
					nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	
	public boolean updateCurrentRunningNumberforcustadvance(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public double getTaxPercent(Integer id) {		
		Session session 					= 	null;
		double desc         				=   0.00;
		try {
			session  						=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			desc							=	(Double)session.createQuery("select taxRate from MasterTaxTbl where taxId='"+id+"'").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }		
		return desc;
  }
	//added method: by uday:26-04-2015
		public Hashtable getMasterTableIdsAndNamesWithString(String id,String desc,String tableName,String column_name,String criteria,String column_name1,long criteria1 ){
			boolean firstClause 		= 	true;
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
				if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
					queryBuf.append(" where c."+column_name+"='"+criteria+"'");
				    firstClause 		= 	false;
				}
				if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
					firstClause 		= 	false;
				}
				if(desc !=null && !desc.equals("")){
					queryBuf.append(" order by c."+desc+"  asc");
				}	
				String hqlQuery 		= 	queryBuf.toString();
			
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}		
		/**
		 * @param matId
		 * @param poID
		 * @return qty
		 */
		public int getGRQuantityByPOID(String matId,String poID){
			int qty=0;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			Double quantity=null;
			try{
				session.beginTransaction();
				quantity=(Double)session.createQuery("select sum(g.qtyDeliverd) from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.documentId='"+poID+"' and g.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' group by g.msMatServiceHeaderSpTbl.materialServiceSpId,g.poQuantity").uniqueResult();
				if(quantity!=null && !quantity.equals("")){
					qty=quantity.intValue();
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return qty; 
		}
		
		public String getCurrentRunningNumbeOfOpInvoice(int transactionId, int year, int serviceEntity,String emptyString) {
		
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear							=	date.format(resultdate);
			synchronized (this) {
				session.beginTransaction();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());
						
						
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
						
						
					}
					
				}				
				String currentRunNo=nextNumber.substring(6);
				currentRunNo=1+currentRunNo;
				
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
					qry.executeUpdate();
				}
				session.getTransaction().commit();
			}
			
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	
		public String getRoomDetails(String patientId) {
			
			String bedValue			= 	"0,0,0,0,0";
			String serPrice			=	"";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				ArrayList queryobjList 		= 	(ArrayList)session.createQuery("FROM AtidhiBookRoomTbl WHERE '"+getCurrentServerDate()+"' between date(dateFrom) and date(dateTo) AND patientDetailsTbl.patientId = '"+patientId+"' and cancelledFlag!=1").list();
				session.getTransaction().commit();
				Iterator it			=	queryobjList.iterator();
				ArrayList	alist	=	null;
				while (it.hasNext()) {
					AtidhiBookRoomTbl bed 	= 	(AtidhiBookRoomTbl)it.next();
					 if(bed.getMasterBedTbl().getBedName()!=null){
						 bedValue		=	bed.getMasterBedTbl().getBedName()+","+bed.getMasterRateTypeTbl().getRateTypeDesc()+","+bed.getBookingId()+","+bed.getMasterRateTypeTbl().getRateTypeId()+","+bed.getNoOfDays();
					 }
						
						if(bed.getMasterRateTypeTbl()!=null){
							alist	=	getRoomPriceForAtidhi("Z010", "ATI000001","0110000006", "", "",bed.getMasterRateTypeTbl().getRateTypeId(),0.0,null);	
						}
						
						
						if(alist!=null && alist.size()>0){
							Iterator ita			=	alist.iterator();
							while (ita.hasNext()) {
								MsServicePackRateTbl con = 	(MsServicePackRateTbl)ita.next();
								
								String serPackId	=	con.getServicePackRateId().toString();
								Long grpId		=	null;
								String grpDesc		=	"";
								String deptId		=	"";
								String deptDesc		=	"";
								String matSerDesc	=	"";
								String uomDesc		=	"";
								String empId		=	"";
								String cusCode		=	"";
								String matId		=	"";
								String serCode		=	"";
								//Bed Components
								String roomCharge				=	"";
								String nursingCare				=	"";
								String medicalSupportFacility	=	"";
								String addnlNursingCare			=	"";
								String addnlMedicalSupportFacility=	"";
								String luxuryTaxAmt		=	"";
								if(con.getMsMatServiceHeaderSpTbl()!=null){
									matId			=	con.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
									if(con.getServiceCode()!=null ){
										serCode	=	con.getServiceCode();
									}
									matSerDesc		=	con.getMsMatServiceHeaderSpTbl().getMaterialDesc();
									if(con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl()!=null){
										grpId		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
										grpDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
										
										
									}
									if(con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){
										deptId		=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId().toString();
										deptDesc	=	con.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc();
										
										
									}
									if(con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl()!=null){
										uomDesc		=	con.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc();
										
									}
									if(con.getEmpDetailsTbl()!=null){
										empId		=	con.getEmpDetailsTbl().getEmployeeId().toString();
										
									}
									if(con.getMsCustomerSpTbl()!=null){
										cusCode		=	con.getMsCustomerSpTbl().getCustomerSpCode();
										
									}
									if(con.getRoomCharges()!=null){
										roomCharge=con.getRoomCharges().toString();
									}
									if(con.getNursingCare()!=null){
										nursingCare=con.getNursingCare().toString();
									}
									if(con.getMedicalSupportFacility()!=null){
										medicalSupportFacility=con.getMedicalSupportFacility().toString();
									}
									if(con.getAddnlNursingCare()!=null){
										addnlNursingCare=con.getAddnlNursingCare().toString();
									}
									if(con.getAddnlMedicalSupportFacility()!=null){
										addnlMedicalSupportFacility=con.getAddnlMedicalSupportFacility().toString();
									}
									if(con.getLuxuryTaxAmount()!=null){
										luxuryTaxAmt=con.getLuxuryTaxAmount().toString();
									}
								}
								if(serPrice.equals("")) {	
									serPrice	=	grpId
													+ "#" + grpDesc 
													+ "#" + deptId 
													+ "#" + deptDesc
											 		+ "#" + matId
											 		+ "#" + matSerDesc
											 		+ "#" + uomDesc
											 		+ "#" + con.getCharge()
													+ "#" + empId
													+ "#" + cusCode
													+ "#" + serCode
													+ "#" + serPackId
													+ "#" + roomCharge
													+ "#" +nursingCare
													+ "#" + medicalSupportFacility
													+ "#" + addnlNursingCare
													+ "#" + addnlMedicalSupportFacility
													+ "#" + luxuryTaxAmt;
								} else {
									serPrice	=	serPrice+"@"+	grpId
													+ "#" + grpDesc 
													+ "#" + deptId 
													+ "#" + deptDesc
											 		+ "#" + matId
											 		+ "#" + matSerDesc
											 		+ "#" + uomDesc
											 		+ "#" + con.getCharge()
											 		+ "#" + empId
													+ "#" + cusCode
													+ "#" + serCode
													+ "#" + serPackId
													+ "#" + roomCharge
													+ "#" +nursingCare
													+ "#" + medicalSupportFacility
													+ "#" + addnlNursingCare
													+ "#" + addnlMedicalSupportFacility
													+ "#" + luxuryTaxAmt;
								}
							}
						}
				}
				if(!serPrice.equals("")){
					bedValue=bedValue+","+serPrice;
				}else{
					bedValue=bedValue+","+"0";
				}
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
			 
			return bedValue;
		}
	
		//added by rajababu for atidhi module
		public ArrayList atidhiAvailableFloorsList(Integer deptId) {
			
			ArrayList list 	=	null;	
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("from MasterFloorTbl r");
				if(deptId!=null && deptId!=0){
					queryBuf.append(" where r.masterBuildingTbl.buildingId="+deptId+"");
				}
				String hqlQuery 		= 	queryBuf.toString();
				list 	=	(ArrayList)session.createQuery(hqlQuery).list();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}	
		//end by rajababu	
		//added by rajababu for atidhi
		public ArrayList getRoomPriceForAtidhi(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
			ArrayList list			=	new ArrayList();
			ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
			ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
			Date 	d		=	new Date(System.currentTimeMillis());
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(d);
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			
			try{
				session.beginTransaction();
				if(serviceId!=null && !serviceId.equals("")){
					if("Z010".equals(custActGroup)){ //Self
						list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
						if(list!=null && list.size()>0){
						   filterlist	=	list;
						}
					}else{
						list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
						
						if(list!=null && list.size()>0){
							filterlist	=	list;
						}
					}
				}
				if(filterlist!=null && filterlist.size()>0){
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price					=	type.getCharge();
						type.setCharge(price);
						fianlList.add(type);
					}
				}
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return fianlList;
		}
		public String getTimeFormatForOt(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("timeFormatForOt");
		}
		/**
	     * @param Added for Company details dropdown in registrtn.
	     * @return List.
	     */
		public Hashtable getMsCustomerSpTblList(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
			boolean firstClause 		= 	true;
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
				if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
					queryBuf.append(" where c."+column_name+"="+criteria+"");
				    firstClause 		= 	false;
				}
				if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+column_name1+"="+criteria1+"");
					firstClause 		= 	false;
				}
				if(desc !=null && !desc.equals("")){
					queryBuf.append(" order by c."+desc+"  asc");
				}	
				String hqlQuery 		= 	queryBuf.toString();
			
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			
			return ht;
		}
		
		
		public Hashtable getNMMasterTableIdsAndNamesForGroupBy(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1 ){
			boolean firstClause 		= 	true;
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
				if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
					queryBuf.append(" where c."+column_name+"="+criteria+"");
				    firstClause 		= 	false;
				}
				if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+column_name1+"="+criteria1+"");
					firstClause 		= 	false;
				}
				if(desc!=null && !desc.equals("")){
					queryBuf.append(" order by c."+desc+" asc");
				}
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(String.valueOf(bean[0]));
					ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);			
				session.getTransaction().commit();
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
		
		public ArrayList getMasterMaterialGroupSpTbl() {
			
			ArrayList list 	=	null;	
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				list 	=	(ArrayList)session.createQuery(" select materialGroupSpId from  MasterMaterialGroupSpTbl ").list();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		public ArrayList getMasterBaseUnitTable() {
			
			ArrayList list 	=	null;	
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				list 	=	(ArrayList)session.createQuery(" select BaseUnitDescription from  MasterBaseUnitTable ").list();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}	
		public String getMasterBaseUnitId(String UOM) {
			
			String BaseUntitId="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				BaseUntitId 	=	(String)session.createQuery(" select BaseUnitId from  MasterBaseUnitTable b where b.BaseUnitDescription='"+UOM+"' ").uniqueResult();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return BaseUntitId;
		}	
		public String getMaxBaseUnitId() {
			
			String BaseUntitId="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				BaseUntitId 	=	(String)session.createQuery(" select MAX(BaseUnitId) from  MasterBaseUnitTable ").uniqueResult();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return BaseUntitId;
		}	
		public ArrayList getMasterMolecule() {
			
			ArrayList list 	=	null;	
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				list 	=	(ArrayList)session.createQuery(" select MoleculeDescription from  MasterMoleculeTable ").list();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}	
		public String getMoleculeId(String molecule) {
			
			String moleculeId="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				moleculeId 	=	(String)session.createQuery(" select MoleculeId from  MasterMoleculeTable b where b.MoleculeDescription='"+molecule+"' ").uniqueResult();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return moleculeId;
		}	
		public String getMaxMoleculeId() {
			
			String MoleculeId="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				MoleculeId 	=	(String)session.createQuery(" select MAX(MoleculeId) from  MasterMoleculeTable ").uniqueResult();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return MoleculeId;
		}
		
		//added method
		public String getPatientPayerType(String patientId, String episodeId){
			
			String payerName	=	"";
			String qry			=	"";
			ArrayList list = new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				qry="select customer_sp_code,payer_insurance_code from episode_payer_plan_tbl where episode_id='"+episodeId+"' and patient_id='"+patientId+"' and active_payer=1";
				list = (ArrayList)session.createSQLQuery(qry).list();
				Iterator itr = list.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[]) itr.next();
					
					if(obj[0]!=null && !obj[0].equals("") && obj[0].equals("0110000006")){
						payerName = "CASH";	
					}else if(obj[1]!=null && !obj[1].equals("")){
							MasterPayerInsuranceTbl mp = (MasterPayerInsuranceTbl) util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode",obj[1].toString(), 0, 0l);
							if(mp!=null && !mp.equals("")){
								payerName = mp.getPayerInsuranceDesc();
							}
					}
					else{
							MsCustomerSpTbl mct = (MsCustomerSpTbl)util.getObject("MsCustomerSpTbl", "customerSpCode", obj[0].toString(), 0, 0l);
							if(mct!=null){
								payerName= mct.getName1();
							}
					}
				}
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return payerName;
		}

		//Added by Rama Krishna
		public ArrayList<RtdPackageHdrCustTbl> getRtdPackagesByPayerandRateTypeForAssign(String payer,String payerTarrif,String rateType,String term){
			ArrayList list 				= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			boolean firstClause		=	true;
			try {
				session.beginTransaction();
				if(payer!=null && !payer.equalsIgnoreCase("") && !payer.equalsIgnoreCase("0110000006")){
					payer=payer+"','"+payerTarrif+"','"+"0110000006";
				}
				StringBuffer queryBuf  	= 	new StringBuffer("from RtdPackageHdrCustTbl c ");
				if(payer!=null && !payer.equals("")){
					queryBuf.append(" where c.msCustomerSpTbl.customerSpCode in ('"+payer+"')");
				    firstClause 		= 	false;
				}
				if(rateType!=null && !rateType.equalsIgnoreCase("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("c.masterRateTypeTbl.rateTypeId='"+rateType+"'");
					firstClause 		= 	false;
				}
				if(term!=null && !term.equalsIgnoreCase("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("(UPPER(c.rtdPackageHdrTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%')");
					firstClause 		= 	false;
				}
				queryBuf.append(" order by c.msCustomerSpTbl.customerSpCode");
				list					=	(ArrayList)session.createQuery(queryBuf.toString()).list();	
				
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		public Hashtable getMasterTableIdsAndNamesForRtd(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
			boolean firstClause 		= 	true;
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
				if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
					queryBuf.append(" where c."+column_name+"="+criteria+"");
				    firstClause 		= 	false;
				}
				if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+column_name1+"="+criteria1+"");
					firstClause 		= 	false;
				}
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(c.episodeType='rtd' or c.episodeType='ipd' or c.episodeType='dac' or c.episodeType='emg')");
				if(desc !=null && !desc.equals("")){
					queryBuf.append(" order by c."+desc+"  asc");
				}	
				String hqlQuery 		= 	queryBuf.toString();
			
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return ht;
		}

		public Hashtable getMasterTableIdsAndNameForLab(){
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select distinct(c.masterDepartmentTbl.deptId),c.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl c where c.masterMaterialGroupSpTbl.materialGroupSpId='29' ");
				queryBuf.append(" order by c.masterDepartmentTbl.departmentDesc asc");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(String.valueOf(bean[0]));
					ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
		/**
	     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
	     * @return List.
	     */
		public Hashtable getMasterTableIdsAndNamesWithNotInConditon(String id,String desc,String tableName,String column_name,String criteria,String column_name1,long criteria1 ){
			boolean firstClause 		= 	true;
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
				if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=""){
					queryBuf.append(" where c."+column_name+" not in ("+criteria+")");
				    firstClause 		= 	false;
				}
				if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+column_name1+"="+criteria1+"");
					firstClause 		= 	false;
				}
				if(desc !=null && !desc.equals("")){
					queryBuf.append(" order by c."+desc+"  asc");
				}	
				String hqlQuery 		= 	queryBuf.toString();
			
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
		//Start Of Indent
		public Object getObjectForIndent(String tblName,String columnName,String id,Integer ids,long lId){
			Object obj					=	new Object();
			boolean firstClause 		= 	true;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
				if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
					queryBuf.append(" where c."+columnName+"='"+id+"'");
				    firstClause 		= 	false;
				}
				if(columnName !=null && !columnName.equals("") && ids!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+columnName+"="+ids+"");
					firstClause 		= 	false;
				}
				if(columnName !=null && !columnName.equals("") && lId!=0){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append(" c."+columnName+"="+lId+"");
					firstClause 		= 	false;
				}
				if( (id != null &&  !id.equals("")) || ids!=0 || lId!=0 ){
					String hqlQuery 		= 	queryBuf.toString();
					obj 					= 	session.createQuery(hqlQuery).uniqueResult();
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return obj;
		}
				public Hashtable getFromStore(String id,String desc,String tableName,String column_name,Byte criteria ){
					Hashtable ht 				= 	new Hashtable();
					ArrayList listOfIds 		= 	new ArrayList();
					Session session 			= 	HibernateUtil.getSessionFactory().openSession();
					try {
						session.beginTransaction();
						StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
						if(column_name!=null && !column_name.equals("") ){
							queryBuf.append(" where c."+column_name+" in (0,1)");
						}
						if(desc !=null && !desc.equals("")){
							queryBuf.append(" order by c."+desc+" asc");
						}	
						String hqlQuery 		= 	queryBuf.toString();
						Query queryobj 			= 	session.createQuery(hqlQuery);			
						Iterator it				=	queryobj.iterate();
						while (it.hasNext()){
							Object[] bean		=	(Object[])it.next();
							listOfIds.add(String.valueOf(bean[0]));
							ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
						}
						ht.put("Ids", listOfIds);
						session.getTransaction().commit();
					} catch (Exception e) {
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){session.close();}
					}
					return ht;
				}
				public Hashtable getToStore(String id,String desc,String tableName,String column_name,Byte criteria ){
					Hashtable ht 				= 	new Hashtable();
					ArrayList listOfIds 		= 	new ArrayList();
					Session session 			= 	HibernateUtil.getSessionFactory().openSession();
					try {
						session.beginTransaction();
						StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
						if(column_name!=null && !column_name.equals("") ){
							queryBuf.append(" where c."+column_name+"='"+criteria+"'");
						}
						
						if(desc !=null && !desc.equals("")){
							queryBuf.append(" order by c."+desc+" asc");
						}	
						String hqlQuery 		= 	queryBuf.toString();
						Query queryobj 			= 	session.createQuery(hqlQuery);			
						Iterator it				=	queryobj.iterate();
						while (it.hasNext()){
							Object[] bean		=	(Object[])it.next();
							listOfIds.add(String.valueOf(bean[0]));
							ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
						}
						ht.put("Ids", listOfIds);
						session.getTransaction().commit();
					} catch (Exception e) {
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){session.close();}
					}
					return ht;
				}
				public Hashtable getFromStoreBasedOnLoc(String id,String desc,String tableName,String column_name,Byte criteria,Integer locId ){
					Hashtable ht 				= 	new Hashtable();
					ArrayList listOfIds 		= 	new ArrayList();
					Session session 			= 	HibernateUtil.getSessionFactory().openSession();
					try {
						session.beginTransaction();
						StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c , StoreAssignmentTbl s where s.masterStoreTbl.storeId=c.storeId and s.masterLocationTbl.locationId='"+locId+"'");
						if(desc !=null && !desc.equals("")){
							queryBuf.append(" order by c."+desc+" asc");
						}	
						String hqlQuery 		= 	queryBuf.toString();
						Query queryobj 			= 	session.createQuery(hqlQuery);			
						Iterator it				=	queryobj.iterate();
						while (it.hasNext()){
							Object[] bean		=	(Object[])it.next();
							listOfIds.add(String.valueOf(bean[0]));
							ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
						}
						ht.put("Ids", listOfIds);
						session.getTransaction().commit();
					} catch (Exception e) {
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){session.close();}
					}
					return ht;
				}
		//Added For Indent
		public boolean stockIssue(String matId,String batchNo,long issueQty,String storeId,long updatedQty, Date expDate) {
			
			boolean flag 						= 	false;
			Session session					= 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();
				DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
				Query queryobj 					=	session.createQuery("update InventoryBatchTbl inv set inv.quantity='"+updatedQty+"' where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"' and inv.expDate='"+dateFormatter.format(expDate)+"' ");
				int i 							=	queryobj.executeUpdate();
				session.getTransaction().commit();
				if(i>0) {
					flag 						=	true;
				}
			} catch(Exception e){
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
		//Added For Indent
		public boolean checkAKBatchAvailability(IndentIssueItemTbl bean,String storeId) {
			
			Session session 			= 	null;
			Long count					=	0l;
			boolean checkBatchAvailable = false;
			DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				count						= 	(Long)session.createQuery("select count(i.materialDocumentId)  from InventoryBatchTbl i where msMatServiceHeaderSpTbl.materialServiceSpId='"+bean. getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() +"' and   batchNo = '"+bean.getBatchNum()+ "' and masterStoreTbl.storeId='"+storeId+ "' and date(expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").uniqueResult();
				if(count!=null && count>0){
					checkBatchAvailable= true;
				}
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
		    }finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return checkBatchAvailable;
		}
		public boolean checkAKBatchAvailabilityForStoreToStore(MaterialTransferIssueItemTbl bean,String storeId) {
			
			Session session 			= 	null;
			Long count					=	0l;
			boolean checkBatchAvailable =   false;
			DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				count						= 	(Long)session.createQuery("select count(i.materialDocumentId)  from InventoryBatchTbl i where msMatServiceHeaderSpTbl.materialServiceSpId='"+bean. getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() +"' and   batchNo = '"+bean.getBatchNo()+ "' and masterStoreTbl.storeId='"+storeId+ "' and date(expDate)='"+dateFormatter.format(bean.getExpiryDate())+"' ").uniqueResult();
				if(count!=null && count>0){
					checkBatchAvailable= true;
				}
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
		    }finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return checkBatchAvailable;
		}
		//added by rajababu for synchronize
		public String getCurrentRunningAndUpdateNumberGrnOthers(int transactionId, int year, int serviceEntity,String currentNumber) {
			
			String nextNumber=null;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String curYear						=	date.format(resultdate);
				session.beginTransaction();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());//With year appending
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
				}
				currentNumber	=	nextNumber;
				String currentRunNo=currentNumber.substring(6);
				currentRunNo=1+currentRunNo;
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
					qry.executeUpdate();
				}
				session.getTransaction().commit();
			} catch (Exception e) {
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
						//end by rajababu
		//Start Of General Order
		public ArrayList searchMaterialsForConsumption(String patientId,String storeId,String frmDate,String toDate,String matId,String checkValue) {
			
			
			ArrayList<GeneralOrderConsumptionTbl> list1	=	null;
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			boolean flag = false;
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("from GeneralOrderConsumptionTbl g  ");
				if(patientId!=null && !patientId.equals("")){
					queryBuf.append(flag ? " and " : " where ");
					queryBuf.append(" g.patientDetailsTbl.patientId ='"+patientId+"'");
					flag = true;
				}
				if(matId!=null && !matId.equals("")){
					queryBuf.append(flag ? " and " : " where ");
					queryBuf.append(" g.msMatServiceHeaderSpTblByMaterialServiceSpId.materialServiceSpId ='"+matId+"'");
					flag = true;
				}
				if(storeId!=null && !storeId.equals("")){
					queryBuf.append(flag ? " and " : " where ");
					queryBuf.append(" g.masterStoreTbl.storeId ='"+storeId+"'");
					flag = true;
				}
				if(frmDate!=null && !frmDate.equals("") && toDate != null && !toDate.equals("")){
					queryBuf.append(flag ? " and " : " where ");
					queryBuf.append(" "+getDateFunction()+"(g.generatedDate) between '"+sdf.format(sdf1.parse(frmDate))+"' and '"+sdf.format(sdf1.parse(toDate))+"'");
					flag = true;
				}
				if(checkValue.equalsIgnoreCase("yes")){
					queryBuf.append(flag ? " and " : " where ");
					queryBuf.append(" g.returnQty is not null or g.returnQty!=0");
				}
				queryBuf.append(" and g.movtype='Consumption' ");
				queryBuf.append(" order by g.generatedDate desc ");
				String hqlQuery 		= 	queryBuf.toString();
				
				list1					=	(ArrayList<GeneralOrderConsumptionTbl>)session.createQuery(hqlQuery).list();
				
				session.getTransaction().commit();
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return list1;
		}
		//For GeneralOrder
		public ArrayList searchMaterialsForSaleForGOReturn(String patientId,String frmDate,String toDate,String id,String matId,String checkValue) {
			
			ArrayList list  = new ArrayList();
			List<EpisodeServiceRenderedTbl> list1	=	null;
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId in ('1002','1005','1007','1008','1009','1010','1011','1012','1014') and UPPER(e.captureFrom)='GENERALORDER' ");
				if(patientId!=null && !patientId.equals("")){
					queryBuf.append(" and e.patientDetailsTbl.patientId = '"+patientId+"' ");
				}
				if(id!=null && !id.equals("")){
					queryBuf.append(" and e.masterStoreTbl.storeId = '"+id+"' ");
				}
				if(matId!=null && !matId.equals("")){
					queryBuf.append(" and e.msMatServiceHeaderSpTblByChangeMaterialServiceSpId.materialServiceSpId = '"+matId+"' ");
				}
				if(frmDate!=null && !frmDate.equals("") && toDate != null && !toDate.equals("")){
					queryBuf.append(" and  "+getDateFunction()+"(e.generatedDate) between '"+sdf.format(sdf1.parse(frmDate))+"' and '"+sdf.format(sdf1.parse(toDate))+"'");
				}
				if(checkValue.equalsIgnoreCase("yes")){
					queryBuf.append(" and e.returnQty is not null or e.returnQty!=0");
				}
				queryBuf.append(" order by e.generatedDate desc ");
				String hqlQuery 		= 	queryBuf.toString();
				
				list1					=	session.createQuery(hqlQuery).list();
				String patId = "";
				String bedValue = "";
				String bedName = "";
				String nursingStationName = "";
				String epType = "";
				for (EpisodeServiceRenderedTbl ep : list1) {
					epType = ep.getEpisodeDetailsTbl().getEpisodeType();
					if((epType.equals("ipd")||epType.equals("dac")||epType.equals("emg")) && ( patId.equals("") || !patId.equals(ep.getPatientDetailsTbl().getPatientId()))){
						bedValue = getBedDetailsForDietitianWL(ep.getPatientDetailsTbl().getPatientId(), ep.getEpisodeDetailsTbl().getEpisodeId());
						if(bedValue!=null && !bedValue.equals("")){
							String arr[]	=	bedValue.split(",");
							if(arr!=null && arr.length>0 && arr[0]!=null){
								bedName = arr[0];
							}
							if(arr!=null && arr.length>1 && arr[1]!=null){
								nursingStationName = arr[1];
							}
						}else{
							bedName = "";
							nursingStationName = "";
						}
						patId = ep.getPatientDetailsTbl().getPatientId();
					} else if(!epType.equalsIgnoreCase("ipd") ||!epType.equalsIgnoreCase("dac") ||!epType.equalsIgnoreCase("emg")){
						bedName = "";
						nursingStationName = "";
					}
					ep.setBedName(bedName);
					ep.setNursingStationName(nursingStationName);
					list.add(ep);
				}
				//list 	= 	(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId = '"+patientId+"' and "+getDateFunction()+"(e.generatedTime)='"+sdf.format(sdf1.parse(date))+"' and e.msMatServiceHeaderSpTbl.msMaterialTypeSpTbl.materialTypeSpId='ZCON'").list();	
				
				session.getTransaction().commit();
			}catch (Exception e) {	
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		//Added by Venky
		public String getGenderOPPharmacy(String patientId){
			
			Integer genderId =null;
			String gender ="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry ="select p.masterGenderTbl.genderId from PatientDetailsTbl p where  p.patientId='"+patientId+"'";
				genderId = (Integer)session.createQuery(qry).uniqueResult();
				String qry1 ="select m.genderDesc from MasterGenderTbl m where m.genderId='"+genderId+"'";
				gender = (String)session.createQuery(qry1).uniqueResult();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return gender;
		}
		//Added by Venky
		public String getDOBOPPharmacy(String patientId){
			
			java.util.Date dob =null;
			String dob2="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry ="select p.dob from PatientDetailsTbl p where  p.patientId='"+patientId+"'";
				dob = (java.util.Date)session.createQuery(qry).uniqueResult();
				dob2=new SimpleDateFormat(Utility.getInstance().getDateFormat()).format(dob);
				
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return dob2;
		}
		//Added by Venky
		public ArrayList getDROPPharmacy(String patientId){
			
			ArrayList<Object[]> list=null;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry ="select p.episodeDetailsTbl.empDetailsTblReferralSourceDoctor.firstName,p.episodeDetailsTbl.empDetailsTblReferralSourceDoctor.lastName from PaymentDetailsTbl p where  p.patientDetailsTbl.patientId='"+patientId+"'";
				list = (ArrayList<Object[]>)session.createQuery(qry).uniqueResult();
				
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		//Added by rajababu for ip floor list
		/**
	     * @param getting id and desc using HashTable mail method . getUOMListFromMaterialId
	     * @return List.
	     */
		public Hashtable getMasterTableIdsAndNamesWithOutAtidhi(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c where c.masterBuildingTbl.buildingId not in(1006,1007,1008) ");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
	//end by rajababu for ip floor list
	public ArrayList IndentList() {
		
		
		ArrayList IndentList 		= 	new ArrayList();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
				session.beginTransaction();
				String sql 	=	" select indentHeaderId  from IndentHeaderTbl i where i.status in ('pending','Partial Issued')";
				IndentList	=	(ArrayList)session.createQuery(sql).list();
				
				session.getTransaction().commit();
		}catch(Exception e){
			/*util.printStackTraceMessage(e);
			log.error(e);*/
			session.getTransaction().rollback();
		}
		finally{
		if(session.isOpen()){session.close();}
		}
		return IndentList;
		}					
	public ArrayList getRoutList(String id, String route) {
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		ArrayList  list = null;
		try {
			session.beginTransaction();
			list	=	(ArrayList)session.createQuery(" from MatRouteAssgnTbl r where r.masterRouteTbl.routeCode='"+route+"' and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+id+"' ").list(); 
			session.getTransaction().commit();
		}catch (Exception e) {
			
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public ArrayList getMatStoreList(Integer StoreId, String MatId) {
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		ArrayList  list = null;
		try {
			session.beginTransaction();
			
			list	=	(ArrayList)session.createQuery(" from MasterMaterialStoreTbl r where r.masterStoreTbl.storeId='"+StoreId+"' and r.msMatServiceHeaderSpTbl.materialServiceSpId='"+MatId+"' ").list(); 
			
			session.getTransaction().commit();
			
		}catch (Exception e) {
			
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public ArrayList getDocList(String DocEntry,String lineno,String batchNo,Long indentItemId,Long issueQty) {
		
		
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		ArrayList  list = null;
		try {
			
			session.beginTransaction();
			
			list	=	(ArrayList)session.createQuery(" from IndentIssueItemTbl r where r.docEntry='"+DocEntry+"' and  r.lineNo='"+lineno+"' and r.batchNum='"+batchNo+"' and r.indentItemTbl.indentItemId='"+indentItemId+"' and r.issueQty='"+issueQty+"' ").list(); 
			
			
			session.getTransaction().commit();
			
		}catch (Exception e) {
			
			
			e.printStackTrace();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public LinkedHashMap<String, ArrayList> getDetailsForRTPrint(String episodeId){
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		Hashtable<String,EpisodeServiceRenderedTbl> htItr	=	htItr	    =	new Hashtable<String, EpisodeServiceRenderedTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List<EpisodeServiceRenderedTbl> servicesList	=	session.createQuery("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1 order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.generatedDate,e.msMatServiceHeaderSpTbl.materialDesc").list();
		    
		    
			session.getTransaction().commit();
			String matGrpId="";
			for(EpisodeServiceRenderedTbl ep:servicesList){
				if(matGrpId==""){
					matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
				}else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals(matGrpId)){
					ht.put(matGrpId,new ArrayList(htItr.values()));
					matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
				}
				EpisodeServiceRenderedTbl epser	=	null;
				if("DROP000021".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
					String empCode	= "";
					if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
						empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
					}
					String servicePrice = "";
					if(ep.getServicePrice()!=null){
						servicePrice	=	ep.getServicePrice().toString();	
					}
					if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
						epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
						String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
						String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							epser.setQuantity(epser.getQuantity()+ep.getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
						}
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
					} else {
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
					}
				}else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
					String rateCode	= "";
					if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
						rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
					}
					String servicePrice = "";
					if(ep.getServicePrice()!=null){
						servicePrice	=	ep.getServicePrice().toString();	
					}
					if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
						epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
						String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
						String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							epser.setQuantity(epser.getQuantity()+ep.getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
						}
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
					} else {
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
					}
				}else {//For Normal services
					String servicePrice = "";
					if(ep.getServicePrice()!=null){
						servicePrice	=	ep.getServicePrice().toString();	
					}	
					
					if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
						epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
						String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
						String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
						if(epserKey.equals(epKey)){ 
							epser.setQuantity(epser.getQuantity()+ep.getQuantity());
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
						}
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
					} else {
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
					}
				}
			}//main list
			if(htItr!=null && htItr.size()>0){
				ht.put(matGrpId,new ArrayList(htItr.values()));
			}
			if(ht!=null && ht.size()>0){
				if(ht.get("116")!=null){
					htFinal.put("116", ht.get("116"));//Bed Charges
				}
				if(ht.get("41")!=null){
					htFinal.put("41", ht.get("41"));//Doctor fee
				}
				if(ht.get("29")!=null){
					htFinal.put("29", ht.get("29"));//Laboratory
				}
				if(ht.get("38")!=null){
					htFinal.put("38", ht.get("38"));//Radiology
				}
				//added code for cardiology and etc...
				if(ht.get("20")!=null){
					htFinal.put("20", ht.get("20"));//cardiology
				}
				if(ht.get("215")!=null){
					htFinal.put("215", ht.get("215"));//Endoscopy
				}
				if(ht.get("24")!=null){
					htFinal.put("24", ht.get("24"));//ENT
				}
				if(ht.get("216")!=null){
					htFinal.put("216", ht.get("216"));//Nuclear Medicine
				}
				
				Enumeration entr	=	(Enumeration) ht.keys();
				ArrayList orderList = new ArrayList();
				orderList.add("116");
				orderList.add("41");
				orderList.add("29");
				orderList.add("38");
				orderList.add("166");
				orderList.add("174");
				orderList.add("117");
				//added code for cardiology and etc...
				orderList.add("20");
				orderList.add("215");
				orderList.add("24");
				orderList.add("216");
				
				String htKey = "";
				while (entr.hasMoreElements()) {
					 htKey = entr.nextElement().toString();
					if(!orderList.contains(htKey)){ 
						htFinal.put(htKey, ht.get(htKey));
					}
				}
				if(ht.get("166")!=null){
					htFinal.put("166", ht.get("166"));//Pharmacy
				}
				if(ht.get("174")!=null){
					htFinal.put("174", ht.get("174"));//Consumbles
				}
				if(ht.get("117")!=null){
					htFinal.put("117", ht.get("117"));//Common Services
				}
				//117
			}
		
		
		//htItr.clear();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	 public LinkedHashMap<String, ArrayList> getDetailsForRTPharmacyPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list){
			LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
			Hashtable<String,PharmacyDetailsVO> htItr	=	new Hashtable<String, PharmacyDetailsVO>();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			String serRenId				=	"";
			try{
				ArrayList<EpisodeServiceRenderedTbl> servicesList =new ArrayList<EpisodeServiceRenderedTbl>();
				for(EpisodeServiceRenderedTbl eps:list){
					if(eps.getExpiryDate()!=null){
						servicesList.add(eps);
					}else{
						if(serRenId.equalsIgnoreCase("")){
							serRenId=eps.getServiceRenderedId().toString();
						}else{
							serRenId=serRenId+","+eps.getServiceRenderedId().toString();
						}
					}
				}
				session.beginTransaction();
				List<PharmacyStockIssueItemTbl> drugList		=   new ArrayList<PharmacyStockIssueItemTbl>();
				if(!serRenId.equalsIgnoreCase("")){
					drugList		=	session.createQuery("from PharmacyStockIssueItemTbl p where p.episodeServiceRenderedTbl.serviceRenderedId in ("+serRenId+") and p.episodeServiceRenderedTbl.deleteFlag=1 and p.episodeServiceRenderedTbl.serviceAvail=1").list();
				}
			    session.getTransaction().commit();
				List<PharmacyDetailsVO> pharmacyList								=	new ArrayList<PharmacyDetailsVO>();
			    for(EpisodeServiceRenderedTbl e:servicesList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpiryDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpiryDate()));
					}
			    	if(e.getConfirmedQty()!=null){
			    		pVO.setQuantity(e.getConfirmedQty());
			    	}
			    	if(e.getServicePrice()!=null){
			    		pVO.setPrice(e.getServicePrice());
			    	}
			    	pharmacyList.add(pVO);
				}
			    
			    for(PharmacyStockIssueItemTbl e:drugList){
			    	PharmacyDetailsVO pVO						=	new PharmacyDetailsVO();
			    	if(e.getMsMatServiceHeaderSpTbl()!=null){
			    		pVO.setMaterialName(e.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
			    	if(e.getPharStockIssueHeaderTbl().getGeneratedDate()!=null){
			    		pVO.setOrderDate(sdf.format(e.getPharStockIssueHeaderTbl().getGeneratedDate()));
					}
			    	if(e.getBatchNo()!=null){
			    		pVO.setBatchNo(e.getBatchNo());
			    	}
			    	if(e.getExpDate()!=null){
			    		pVO.setExpiryDate(sdf.format(e.getExpDate()));
					}
			    	if(e.getConfirmQuantity()!=null){
			    		int qty=0;
			    		if(e.getReturnQuantity()!=null){
			    			qty=e.getConfirmQuantity()-e.getReturnQuantity();
			    		}
			    		pVO.setQuantity(qty);
			    	}
			    	if(e.getMrp()!=null){
			    		pVO.setPrice(e.getMrp());
			    	}
			    	if(pVO.getQuantity()>0){
			    		pharmacyList.add(pVO);
			    	}
				}
			    
			    
			    for(PharmacyDetailsVO ep:pharmacyList){
			    	PharmacyDetailsVO epser	=	null;
			    	
					//For Normal services
					if(htItr.containsKey(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo())){
						epser	=	(PharmacyDetailsVO)htItr.get(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo()); 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),epser);
					} else {
						htItr.put(ep.getMaterialName()+""+ep.getPrice()+""+ep.getOrderDate()+""+ep.getBatchNo(),ep);
					}
				}
			    
				if(htItr!=null && htItr.size()>0){
					htFinal.put("116",new ArrayList(htItr.values()));
				}
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	
	public String getRoomName(String patientId) {
		
		String roomName="";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			roomName 	=	(String)session.createQuery(" select b.masterBedTbl.bedName from  BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.status='open' ").uniqueResult();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return roomName;
	}
	//sreevidya moved from hr
	
	public Hashtable getAllDepartmentsList(){
		 Hashtable ht 				= 	new Hashtable();
		 ArrayList listOfIds 		= 	new ArrayList();
		 Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry	=	"select m.deptId,m.departmentDesc  from MasterDepartmentTbl m order by m.departmentDesc";
				Query queryobj 			= 	session.createQuery(qry);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return ht; 
	}
	
	
	// for laundry
	
	public Object getObject1(String tblName,String columnName,int id,Integer ids,long lId){
		Object obj					=	new Object();
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != 0 ){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && ids!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+ids+"");
				firstClause 		= 	false;
			}
			if(columnName !=null && !columnName.equals("") && lId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnName+"="+lId+"");
				firstClause 		= 	false;
			}
			if( (id != 0 ) || ids!=0 || lId!=0 ){
				String hqlQuery 		= 	queryBuf.toString();
				obj 					= 	session.createQuery(hqlQuery).uniqueResult();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	public Hashtable getChiefComplaintsBasedOnSpeciality(String deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterCheifComplaintsNewTbl.chiefComplaintId,c.masterCheifComplaintsNewTbl.chiefComplaintDesc from AssgnChiefComplaintsDepartmentTbl c ");
			if(deptId!=null && !deptId.equals("") ){
				queryBuf.append(" where c.masterDepartmentTbl.deptId='"+deptId+"' ");
			}
			queryBuf.append(" order by c.masterCheifComplaintsNewTbl.chiefComplaintDesc asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	public Hashtable getExaminationBasedOnSpeciality(String deptId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterExaminationTbl.examinationId,c.masterExaminationTbl.examinationDesc from AssgnExaminationDepartmentTbl c ");
			if(deptId!=null && !deptId.equals("") ){
				queryBuf.append(" where c.masterDepartmentTbl.deptId='"+deptId+"' ");
			}
			queryBuf.append(" order by c.masterExaminationTbl.examinationId ");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	
	public LinkedHashMap<String, ArrayList> getDetailsForIPPrintCoBill(String episodeId){
		
		Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
		LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
		LinkedHashMap<String,EpisodeServiceRenderedTbl> htItr	    =	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			EpisodeServiceRenderedTbl ep = null;
			List<PatientPaymentApportionmentTbl> servicesList	=	session.createQuery("from PatientPaymentApportionmentTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.isNonPayer='0' order by e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId " ).list();
			
		    
			session.getTransaction().commit();
			String matGrpId="";
			String combKey = "";
			double roomCharges = 0;
			double nursingCare = 0;
			double medicalSupportFacility = 0;
			double addNursingCare = 0;
			double addMedicalSupport = 0;
			double luxuryTaxAmt = 0;
			double bedChargeAmt = 0;
			for(PatientPaymentApportionmentTbl ep1:servicesList){
				ep = ep1.getEpisodeServiceRenderedTbl();
				combKey = "";
					if(matGrpId==""){
						matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();						
						htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
					
					}else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){						
						ht.put(matGrpId,new ArrayList(htItr.values()));
						matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
						htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
					}
					EpisodeServiceRenderedTbl epser	=	null;
					if("DROP000021,MAT16000812,MAT16000813".contains(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
						String empCode	= "";
						if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
							empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
						}
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						combKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()); 
						if(htItr.containsKey(combKey)){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setServiceAlias(ep.getServiceAlias());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							htItr.put(combKey,epser);
						} else {
							htItr.put(combKey,ep);
						}
					}else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ 
						String rateCode	= "";
						if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
							rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
						}
						String servicePrice = "0";
					
						//Commented Above logic and write the below logic based on CNC Requirement. 
						String luxuryTax = "0";
						if(ep1.getTpa1Contribution()!=null){
							if(ep.getConfirmedQty()>1){//it means patient rooms ordered from modify service price screen with more than 1 qty.
								roomCharges = 0;
								nursingCare = 0;
								medicalSupportFacility = 0;
								addNursingCare = 0;
								addMedicalSupport = 0;
								luxuryTaxAmt = 0;
								bedChargeAmt = 0;
								if(ep.getRoomCharges()!=null){
									roomCharges=ep.getRoomCharges();
								}
								if(ep.getNursingCare()!=null){// HOSPITALITY CHARGES
									nursingCare=ep.getNursingCare();
								}
								if(ep.getMedicalSupportFacility()!=null){//MEDICAL UTILITY CHARGES
									medicalSupportFacility=ep.getMedicalSupportFacility();
								}
								if(ep.getAddnlNursingCare()!=null){
									addNursingCare=ep.getAddnlNursingCare();
								}
								if(ep.getAddnlMedicalSupportFacility()!=null){
									addMedicalSupport=ep.getAddnlMedicalSupportFacility();
								}
								if(ep.getLuxuryTaxAmount()!=null){
									luxuryTaxAmt=ep.getLuxuryTaxAmount();
								}
								if(ep.getServicePrice()==(roomCharges+nursingCare+medicalSupportFacility+addNursingCare+addMedicalSupport+luxuryTaxAmt)){
									bedChargeAmt = ep.getServicePrice()-ep.getLuxuryTaxAmount();
									servicePrice = String.valueOf(bedChargeAmt);
								}else{
									servicePrice = ep.getServicePrice().toString();	
								}
							}else{
								servicePrice = ep1.getTpa1Contribution().toString();	
							}
						}
						combKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
						if(htItr.containsKey(combKey)){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setServiceAlias(ep.getServiceAlias());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
								epser.setServicePrice(Double.parseDouble(servicePrice));
								epser.setLuxuryTaxAmount(Double.parseDouble(luxuryTax));
							}
							//htItr.remove(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()));
							htItr.put(combKey,epser);
						} else {
							ep.setServicePrice(Double.parseDouble(servicePrice));
							ep.setLuxuryTaxAmount(Double.parseDouble(luxuryTax));
							htItr.put(combKey,ep);
						}
					}else if("LUXT000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){//LUXURY TAX
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						combKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice;
						if(htItr.containsKey(combKey)){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice;
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice;
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setServiceAlias(ep.getServiceAlias());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							htItr.put(combKey,epser);
						} else {
							htItr.put(combKey,ep);
						}
					}else {//For Normal services
						String servicePrice = "";
						if(ep.getServicePrice()!=null){
							servicePrice	=	ep.getServicePrice().toString();	
						}
						
						combKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
						if(htItr.containsKey(combKey)){
							epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
							String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
							String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
							if(epserKey.equals(epKey)){ 
								epser.setQuantity(epser.getQuantity()+ep.getQuantity());
								epser.setServiceAlias(ep.getServiceAlias());
								epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
							}
							htItr.put(combKey,epser);
						} else {
							htItr.put(combKey,ep);
						}
					}
				}//main list
				if(htItr!=null && htItr.size()>0){
					ht.put(matGrpId,new ArrayList(htItr.values()));
				}
				if(ht!=null && ht.size()>0){
					if(ht.get("116")!=null){
						htFinal.put("116", ht.get("116"));//Bed Charges
					}
					if(ht.get("41")!=null){
						htFinal.put("41", ht.get("41"));//Doctor fee
					}
					if(ht.get("29")!=null){
						htFinal.put("29", ht.get("29"));//Laboratory
					}
					if(ht.get("38")!=null){
						htFinal.put("38", ht.get("38"));//Radiology
					}
					//added code for cardiology and etc...
					if(ht.get("20")!=null){
						htFinal.put("20", ht.get("20"));//cardiology
					}
					if(ht.get("215")!=null){
						htFinal.put("215", ht.get("215"));//Endoscopy
					}
					if(ht.get("24")!=null){
						htFinal.put("24", ht.get("24"));//ENT
					}
					if(ht.get("216")!=null){
						htFinal.put("216", ht.get("216"));//Nuclear Medicine
					}
					
					Enumeration entr	=	(Enumeration) ht.keys();
					ArrayList orderList = new ArrayList();
					orderList.add("116");
					orderList.add("41");
					orderList.add("29");
					orderList.add("38");
					orderList.add("166");
					orderList.add("174");
					orderList.add("117");
					//added code for cardiology and etc...
					orderList.add("20");
					orderList.add("215");
					orderList.add("24");
					orderList.add("216");
					
					String htKey = "";
					while (entr.hasMoreElements()) {
						 htKey = entr.nextElement().toString();
						if(!orderList.contains(htKey)){ 
							htFinal.put(htKey, ht.get(htKey));
						}
					}
					if(ht.get("166")!=null){
						htFinal.put("166", ht.get("166"));//Pharmacy
					}
					if(ht.get("174")!=null){
						htFinal.put("174", ht.get("174"));//Consumbles
					}
					if(ht.get("117")!=null){
						htFinal.put("117", ht.get("117"));//Common Services
					}
					//117
				}
			
			
				if(htItr!=null && htItr.size()>0){
					htItr.clear();
				}
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return htFinal;
	}
	 
	 public Hashtable<String, ArrayList<PharmacyVO>> getStoreWisePharmacy(ArrayList<EpisodeServiceRenderedTbl> list){
		
		Hashtable<String,ArrayList<PharmacyVO>>	ht	=	new Hashtable();
		ArrayList<PharmacyVO> pharmacyList	=	new ArrayList<PharmacyVO>();
		MasterStoreTbl MasterStoreTbl= null;
		PharmacyVO vo = null;
		String BillDisplay = "";
		String storeDesc = "";
		try{
			for(EpisodeServiceRenderedTbl bean:list){
				if(bean.getBillDisplay()!=null){
				BillDisplay= bean.getBillDisplay().toString();
				MasterStoreTbl =(MasterStoreTbl) util.getObject("MasterStoreTbl","storeId",BillDisplay,0,0L);
				if(MasterStoreTbl!=null){
					storeDesc = MasterStoreTbl.getStoreDesc();
				}
		}		
				if(bean.getMasterStoreTbl()!=null && storeDesc!=null ){
					if(ht.containsKey(storeDesc)){
						vo = new PharmacyVO();
						pharmacyList	=	ht.get(storeDesc);
						if(bean.getServiceAlias()!=null){
							vo.setMaterialDesc(bean.getServiceAlias());
						}else if(bean.getMsMatServiceHeaderSpTbl()!=null){
							vo.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						if(bean.getServiceCode()!=null){
							vo.setServiceCode(bean.getServiceCode());
						}
						if(bean.getGeneratedDate()!=null){
							vo.setGenDate(bean.getGeneratedDate());
						}
						if(bean.getConfirmedQty()!=null){
							vo.setQuantity(bean.getConfirmedQty());
						}
						if(bean.getServicePrice()!=null){
							vo.setPrice(bean.getServicePrice());
						}
						if(bean.getServicePrice()!=null && bean.getConfirmedQty()!=null){
							vo.setTotalAmount(bean.getServicePrice()*bean.getConfirmedQty());
						}
						pharmacyList.add(vo);
						ht.remove(storeDesc);
						ht.put(storeDesc,pharmacyList);
					}else{
						vo = new PharmacyVO();
						pharmacyList = new ArrayList<PharmacyVO>();
						if(bean.getServiceAlias()!=null){
							vo.setMaterialDesc(bean.getServiceAlias());
						}else if(bean.getMsMatServiceHeaderSpTbl()!=null){
							vo.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						if(bean.getServiceCode()!=null){
							vo.setServiceCode(bean.getServiceCode());
						}
						if(bean.getGeneratedDate()!=null){
							vo.setGenDate(bean.getGeneratedDate());
						}
						if(bean.getConfirmedQty()!=null){
							vo.setQuantity(bean.getConfirmedQty());
						}
						if(bean.getServicePrice()!=null){
							vo.setPrice(bean.getServicePrice());
						}
						if(bean.getServicePrice()!=null && bean.getConfirmedQty()!=null){
							vo.setTotalAmount(bean.getServicePrice()*bean.getConfirmedQty());
						}
						pharmacyList.add(vo);
						ht.put(storeDesc,pharmacyList);
					}
			}else{
				  if(ht.containsKey("IP PHARMACY")){
					vo = new PharmacyVO();
					pharmacyList	=	ht.get("IP PHARMACY");
					if(bean.getServiceAlias()!=null){
						vo.setMaterialDesc(bean.getServiceAlias());
					}else if(bean.getMsMatServiceHeaderSpTbl()!=null){
						vo.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					if(bean.getServiceCode()!=null){
						vo.setServiceCode(bean.getServiceCode());
					}
					if(bean.getGeneratedDate()!=null){
						vo.setGenDate(bean.getGeneratedDate());
					}
					if(bean.getConfirmedQty()!=null){
						vo.setQuantity(bean.getConfirmedQty());
					}
					if(bean.getServicePrice()!=null){
						vo.setPrice(bean.getServicePrice());
					}
					if(bean.getServicePrice()!=null && bean.getConfirmedQty()!=null){
						vo.setTotalAmount(bean.getServicePrice()*bean.getConfirmedQty());
					}
					pharmacyList.add(vo);
					ht.remove("IP PHARMACY");
					ht.put("IP PHARMACY",pharmacyList);
				}else{
					vo = new PharmacyVO();
					pharmacyList = new ArrayList<PharmacyVO>();
					if(bean.getServiceAlias()!=null){
						vo.setMaterialDesc(bean.getServiceAlias());
					}else if(bean.getMsMatServiceHeaderSpTbl()!=null){
						vo.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
					}
					if(bean.getServiceCode()!=null){
						vo.setServiceCode(bean.getServiceCode());
					}
					if(bean.getGeneratedDate()!=null){
						vo.setGenDate(bean.getGeneratedDate());
					}
					if(bean.getConfirmedQty()!=null){
						vo.setQuantity(bean.getConfirmedQty());
					}
					if(bean.getServicePrice()!=null){
						vo.setPrice(bean.getServicePrice());
					}
					if(bean.getServicePrice()!=null && bean.getConfirmedQty()!=null){
						vo.setTotalAmount(bean.getServicePrice()*bean.getConfirmedQty());
					}
					pharmacyList.add(vo);
					ht.put("IP PHARMACY",pharmacyList);
				}
			}
	}
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	 
	 public Hashtable<String, ArrayList<PharmacyVO>> getStoreWisePharmacyForPatientApportion(ArrayList<PatientPaymentApportionmentTbl> list){
			
			Hashtable<String,ArrayList<PharmacyVO>>	ht	=	new Hashtable();
			ArrayList<PharmacyVO> pharmacyList	=	new ArrayList<PharmacyVO>();
			PharmacyVO vo = null;
			try{
				for(PatientPaymentApportionmentTbl bean:list){
					if(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl()!=null){
						if(ht.containsKey(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl().getStoreDesc())){
							vo = new PharmacyVO();
							pharmacyList	=	ht.get(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl().getStoreDesc());
							if(bean.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getServiceAlias());
							}else if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								vo.setServiceCode(bean.getEpisodeServiceRenderedTbl().getServiceCode());
							}
							if(bean.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
								vo.setGenDate(bean.getEpisodeServiceRenderedTbl().getGeneratedDate());
							}
							if(bean.getConfirmedQty()!=null){
								vo.setQuantity(bean.getConfirmedQty());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
								vo.setPrice(bean.getEpisodeServiceRenderedTbl().getServicePrice());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null && bean.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
								vo.setTotalAmount(bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getConfirmedQty());
							}
							if(bean.getPatientContribution()!=null){
								vo.setPatientContribution(bean.getPatientContribution());
							}
							if(bean.getTpa1Contribution()!=null){
								vo.setPayerContribution(bean.getTpa1Contribution());
							}
							if(bean.getIsNonPayer()!=null) {
								vo.setIsNonPayer(bean.getIsNonPayer());
							}
							pharmacyList.add(vo);
							ht.remove(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl().getStoreDesc());
							ht.put(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl().getStoreDesc(),pharmacyList);
						}else{
							vo = new PharmacyVO();
							pharmacyList = new ArrayList<PharmacyVO>();
							if(bean.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getServiceAlias());
							}else if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								vo.setServiceCode(bean.getEpisodeServiceRenderedTbl().getServiceCode());
							}
							/*if(bean.getGeneratedDate()!=null){
								vo.setGenDate(bean.getGeneratedDate());
							}*/
							if(bean.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
								vo.setGenDate(bean.getEpisodeServiceRenderedTbl().getGeneratedDate());
							}
							/*if(bean.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
								vo.setQuantity(bean.getEpisodeServiceRenderedTbl().getConfirmedQty());
							}*/
							if(bean.getConfirmedQty()!=null){
								vo.setQuantity(bean.getConfirmedQty());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
								vo.setPrice(bean.getEpisodeServiceRenderedTbl().getServicePrice());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null && bean.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
								vo.setTotalAmount(bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getConfirmedQty());
							}
							if(bean.getPatientContribution()!=null){
								vo.setPatientContribution(bean.getPatientContribution());
							}
							if(bean.getTpa1Contribution()!=null){
								vo.setPayerContribution(bean.getTpa1Contribution());
							}
							if(bean.getIsNonPayer()!=null) {
								vo.setIsNonPayer(bean.getIsNonPayer());
							}
							pharmacyList.add(vo);
							ht.put(bean.getEpisodeServiceRenderedTbl().getMasterStoreTbl().getStoreDesc(),pharmacyList);
						}
					}else{
						if(ht.containsKey("IP PHARMACY")){
							vo = new PharmacyVO();
							pharmacyList	=	ht.get("IP PHARMACY");
							if(bean.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getServiceAlias());
							}else if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								vo.setServiceCode(bean.getEpisodeServiceRenderedTbl().getServiceCode());
							}
							if(bean.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
								vo.setGenDate(bean.getEpisodeServiceRenderedTbl().getGeneratedDate());
							}
							if(bean.getConfirmedQty()!=null){
								vo.setQuantity(bean.getConfirmedQty());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
								vo.setPrice(bean.getEpisodeServiceRenderedTbl().getServicePrice());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null && bean.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
								vo.setTotalAmount(bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getConfirmedQty());
							}
							if(bean.getPatientContribution()!=null){
								vo.setPatientContribution(bean.getPatientContribution());
							}
							if(bean.getTpa1Contribution()!=null){
								vo.setPayerContribution(bean.getTpa1Contribution());
							}
							if(bean.getIsNonPayer()!=null) {
								vo.setIsNonPayer(bean.getIsNonPayer());
							}
							pharmacyList.add(vo);
							ht.remove("IP PHARMACY");
							ht.put("IP PHARMACY",pharmacyList);
						}else{
							vo = new PharmacyVO();
							pharmacyList = new ArrayList<PharmacyVO>();
							if(bean.getEpisodeServiceRenderedTbl().getServiceAlias()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getServiceAlias());
							}else if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
								vo.setMaterialDesc(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServiceCode()!=null){
								vo.setServiceCode(bean.getEpisodeServiceRenderedTbl().getServiceCode());
							}
							if(bean.getEpisodeServiceRenderedTbl().getGeneratedDate()!=null){
								vo.setGenDate(bean.getEpisodeServiceRenderedTbl().getGeneratedDate());
							}
							if(bean.getConfirmedQty()!=null){
								vo.setQuantity(bean.getConfirmedQty());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null){
								vo.setPrice(bean.getEpisodeServiceRenderedTbl().getServicePrice());
							}
							if(bean.getEpisodeServiceRenderedTbl().getServicePrice()!=null && bean.getEpisodeServiceRenderedTbl().getConfirmedQty()!=null){
								vo.setTotalAmount(bean.getEpisodeServiceRenderedTbl().getServicePrice()*bean.getEpisodeServiceRenderedTbl().getConfirmedQty());
							}
							if(bean.getPatientContribution()!=null){
								vo.setPatientContribution(bean.getPatientContribution());
							}
							if(bean.getTpa1Contribution()!=null){
								vo.setPayerContribution(bean.getTpa1Contribution());
							}
							if(bean.getIsNonPayer()!=null) {
								vo.setIsNonPayer(bean.getIsNonPayer());
							}
							pharmacyList.add(vo);
							ht.put("IP PHARMACY",pharmacyList);
						}
					}
				}
				
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
	 
	 //added by sagr for getting doctor name without id and description
	 public Hashtable getEmployeeFullName(){
			
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				List<EmpDetailsTbl> empList	= 	session.createQuery("from EmpDetailsTbl e order by e.firstName asc").list();			
				for (EmpDetailsTbl bean : empList) {
					listOfIds.add(bean.getEmployeeId().intValue());
					String fullName = "";
					
					if(bean.getFirstName()!=null){
						fullName = fullName+" "+bean.getFirstName();
					}
					if(bean.getMiddleName()!=null){
						fullName = fullName+" "+bean.getMiddleName();
					}
					if(bean.getLastName()!=null){
						fullName = fullName+" "+bean.getLastName();
					}
					ht.put(bean.getEmployeeId().intValue(),fullName);
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
	
	 public ArrayList getPriceForDoctorService1(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
			
			String	value			=	 "";
			ArrayList list			=	new ArrayList();
			ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
			ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
			Date 	d				=	new Date(System.currentTimeMillis());
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(d);
			int hours = calendar.get(Calendar.HOUR_OF_DAY);
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				
				if(doctorId!=null && !doctorId.equals("")){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();
					if(list!=null && list.size()>0){
						filterlist	=	list;
					}
					
					if(list.size()==0){
						if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
							
							List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
							for(PayerRankAssignmentTbl cghs:cghsRankList){
								
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();
								if(list!=null && list.size()>0){
									filterlist	=	list;
									break;
								}
							}
						}else{
							if("Z004".equals(custActGroup)){ //PAYER
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
								
								if(list!=null && list.size()>0){
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								}
								filterlist	=	list;
								
							}
							if("Z003".equals(custActGroup)){ //TPA(Corporate)
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								
								if(list!=null && list.size()>0){
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
								}
								filterlist	=	list;
								
							}
							if("Z010".equals(custActGroup)){ //Rate
								if(customerId.equalsIgnoreCase("0110000006")){//	Self
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
									
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								}
								filterlist	=	list;
								
							}
						}
					}
					if(list.size()==0){
						list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();
						
						if(list!=null && list.size()>0){
							filterlist	=	list;
						} 
						if(list.size()==0){
							if("Z004".equals(custActGroup)){ //PAYER
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
								
								if(list!=null && list.size()>0){
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								}
								filterlist	=	list;
								
							}
							if("Z003".equals(custActGroup)){ //TPA(Corporate)
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								
								if(list!=null && list.size()>0){
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
								}
								filterlist	=	list;
								
							}
							if("Z010".equals(custActGroup)){ //Rate
								if(customerId.equalsIgnoreCase("0110000006")){	//Self
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//Self
									
								}else{
									list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000022'" ).list();//corporate
								}
								filterlist	=	list;
								
							}
						}
					}
					session.getTransaction().commit();
					if(filterlist!=null && filterlist.size()>0){
						Iterator itr	=	filterlist.iterator();
						while (itr.hasNext()) {
							MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
							Double price	=	type.getCharge();
							
							if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
								
								if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
									//Modified by anil
									//From base tarrif to price picking payer
									value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
									
									if(value!=null &&  !value.equals("")){
										String[] incDis		=	value.split("@");
										if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
											price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
											
										}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
											price	=	price*((100+Double.parseDouble(incDis[1]))/100);
											
										}
										type.setCharge(Math.round(price*100.00)/100.00);
									}
									if(interPatCat>0){//increament for international patients 
										price	=	price*((100+interPatCat)/100);
										type.setCharge(Math.round(price*100.00)/100.00);
									}
									//for emg 50% increment on timebase 
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										price	=	price*(1.5);
										type.setCharge(Math.round(price*100.00)/100.00);
										fianlList.add(type);
									}else{
										fianlList.add(type);
									}
								}
							}else if (type.getValidTo()==null) {
								//Modified by anil
								//From base tarrif to price picking payer
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}
					}
								
				}
				//session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			
			return fianlList;
		}
	 
	 /**
		 * @author Sagar
		 * @purpose For getting Hospital Cin No from Mail Properties File.
		 * @return String
		 */
		public String getCinNo(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("CIN");
		}
		/**
		 * @author Aswini
		 * @purpose For getting Hospital Cin No from Mail Properties File.
		 * @return String
		 */
		public String getStreetAddress(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("streetAddress");
		}
		/**
		 * @author Aswini
		 * @purpose For getting Hospital Cin No from Mail Properties File.
		 * @return String
		 */
		public String getMainAddress(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("mainAddress");
		}
		
		/**
		 * @author Sagar
		 * @purpose For getting Hospital Phone No from Mail Properties File.
		 * @return String
		 */
		public String getPhoneNo(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("Phone");
		}
		
		/**
		 * @author Sagar
		 * @purpose For getting Hospital Fax No from Mail Properties File.
		 * @return String
		 */
		public String getFaxNo(){
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
				printStackTraceMessage(e);
				log.error(e);
			}
			return imgProperty.getProperty("Fax");
		}
			//gst
		public Hashtable getMasterReportsIdsAndDesc(String reportsFlag){
			
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c.gstTaxId,c.taxRate from MasterGstTaxTbl c where  c.taxFlag='"+reportsFlag+"'");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return ht;
		}
		public ArrayList<String> getExcludeServicesForIPPackage(int packHdrId) {
			
			Session session = HibernateUtil.getSessionFactory().openSession();
			ArrayList<String> excServIds = null;
			try {
				session.beginTransaction();
				excServIds = (ArrayList<String>)session.createQuery("select msMatServiceHeaderSpTbl.materialServiceSpId from IpdPacExcludeServicesPatTbl where ipdPackageHdrPatientTbl.ipdPackageHdrPatientId='"+packHdrId+"'").list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return excServIds;
		}
	public ArrayList searchDoctorsForRecordFeeAtNotesIcon(String term) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select e.employeeId,concat(e.masterTitleTbl.titleDesc,concat(' ',concat(e.firstName,concat(' ',e.lastName)))) from EmpDetailsTbl e where  e.masterEmpTypeTbl.empTypeId in (1086,1106,1001,1033)  and e.employementStatus='active' and ((UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.middleName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%') ) ");
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public Hashtable getMastersForOTResources(String empTypeFlag){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry = "";
			if(empTypeFlag.equalsIgnoreCase("surgeonName")){
				qry = "select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empFlag='Surgeon' order by e.firstName asc";
			}else if(empTypeFlag.equalsIgnoreCase("nurseName")){
				qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empFlag='Nurse' order by e.firstName asc ";
			}else if(empTypeFlag.equalsIgnoreCase("technicianName")){
				qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empFlag='OT Technician' order by e.firstName asc";
			}else{
				qry="select distinct e.employeeId,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empFlag='Anesthetist' order by e.firstName asc";
			}
			Query queryobj 			= 	session.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return ht; 
	}
	
	public Hashtable getMastersForOTResourcess(String empTypeFlag){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry = "";
			if(empTypeFlag.equalsIgnoreCase("surgeonName")){
				qry = "select  e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where  lower(e.employementStatus)='active' and e.masterEmpTypeTbl.empTypeId=1087 order by e.firstName asc";
			}else if(empTypeFlag.equalsIgnoreCase("nurseName")){
				qry="select  e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where lower(e.employementStatus)='active' and e.masterEmpTypeTbl.empFlag='Nurse' order by e.firstName asc ";
			}else if(empTypeFlag.equalsIgnoreCase("technicianName")){
				qry="select  e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where lower(e.employementStatus)='active' and e.masterEmpTypeTbl.empFlag='OT Technician' order by e.firstName asc";
			}else{
				qry="select  e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e where lower(e.employementStatus)='active' and e.masterEmpTypeTbl.empFlag='Anesthetist' order by e.firstName asc";
			}
			Query queryobj 			= 	session.createQuery(qry);			
			Iterator it				=	queryobj.iterate();
			String fullName			=	null;
			while (it.hasNext()){
				fullName			=	"";
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>1 && bean[1]!=null){
					fullName		=	bean[1].toString();
				}
				if(bean.length>2 && bean[2]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[2].toString();
					}else{
						fullName	=	bean[2].toString();
					}
				}
				if(bean.length>3 && bean[3]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[3].toString();
					}else{
						fullName	=	bean[3].toString();
					}
				}
				if(bean.length>4 && bean[4]!=null){
					if(!fullName.equals("")){
						fullName	=	fullName+" "+bean[4].toString();
					}else{
						fullName	=	bean[4].toString();
					}
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
	  return ht; 
	}
	

////Gopi
	public Object getObjectWithFourConditions(String tblName,String columnName,String id,String columntwo ,String lId,String columnThree,String llId,String columnFour,String lllId){
		//Object obj					=	new Object();
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if(columnThree !=null && !columnThree.equals("") && llId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnThree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if(columnFour !=null && !columnFour.equals("") && lllId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnFour+"='"+lllId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId !=null && !lId.equals(""))  || (llId != null &&  !llId.equals("")) || (lllId != null &&  !lllId.equals(""))){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public String getMaterialLastPurchaseYear(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String vendorDesc ="";
		try {
			session.beginTransaction();
			 vendorDesc       					=	(String)session.createQuery("select masterVendorTbl.vendorDesc from GoodsReceiveItemTbl i where  i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"'  order by goodsReceiveHeaderTbl.materialDocumentId desc").setMaxResults(1).uniqueResult();
			 if(vendorDesc!=null){
			 }else{
				 vendorDesc="";
			 }
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return vendorDesc;
	}
	public String getMaterialLastPurchaseOnLastFiancialYear(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String lastYearPurchaseValue ="";
		try {
			session.beginTransaction();
			lastYearPurchaseValue	=	(String)session.createSQLQuery("( SELECT nvl(MAX(NVL(grit.po_amount/grit.total_qty_received,0)),0) as Last_Purchase_Price "
					+ "FROM (select max(grht.generated_date) as generated_date from "
					+ "goods_receive_header_tbl grht,goods_receive_item_tbl grit where "
					+ "grht.material_document_id = grit.material_document_id and grit.material_service_sp_id = '"+materialId+"' and grit.store_id = '"+storeId+"')a, "
					+ "goods_receive_header_tbl grht,goods_receive_item_tbl grit WHERE a.generated_date =  grht.generated_date and grht.material_document_id = grit.material_document_id "
					+ "and grit.material_service_sp_id = '"+materialId+"' and grit.store_id = '"+storeId+"' )").setMaxResults(1).uniqueResult().toString();
			 if(lastYearPurchaseValue!=null){
			 }else{
				 lastYearPurchaseValue="";
			 }
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return lastYearPurchaseValue;
	}
	public String getMaterialTotalSoldQtyLastFiancialYear(Integer storeId,String materialId){
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String lastYearMatSoldValue ="";
		try {
			session.beginTransaction();
			lastYearMatSoldValue	=	(String)session.createSQLQuery("select sum(Total_Sold_Quantity) from ((SELECT "
					+ "sum(psiit.confirm_quantity - NVL(psiit.returned_quantity,0)) as Total_Sold_Quantity FROM "
					+ "phar_stock_issue_header_tbl psiht,pharmacy_stock_issue_item_tbl psiit WHERE "
					+ "psiht.stock_issue_id = psiit.stock_issue_id and psiit.material_service_sp_id = '"+materialId+"' "
					+ "and psiht.store_id = '"+storeId+"' and psiht.generated_date between '2021-04-01' and '2022-03-31') union all "
					+ "(SELECT NVL(SUM((goct.required_qty - nvl(goct.return_qty,0))),0) FROM general_order_consumption_tbl goct WHERE "
					+ "goct.material_service_sp_id = '"+materialId+"' and goct.store_id = '"+storeId+"' and goct.generated_date between '2021-04-01' and '2022-03-31'))").setMaxResults(1).uniqueResult().toString();
			 if(lastYearMatSoldValue!=null){
			 }else{
				 lastYearMatSoldValue="";
			 }
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return lastYearMatSoldValue;
	}
	public List getListObjectWithThreeConditions(String tblName,String columnName,String id,String columntwo ,String lId,String columnthree ,String llId){
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				/*29Rad;38Lab;20Car;174Consu*/
				if(lId.toString().equalsIgnoreCase("29"))
					queryBuf.append(" c."+columntwo+" in ('29','38','20','174')");
				else
					queryBuf.append(" c."+columntwo+"='"+lId+"'");
				
				firstClause 		= 	false;
			}
			if(columnthree !=null && !columnthree.equals("") && llId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnthree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if(tblName.toString().equalsIgnoreCase("EpisodeServiceRenderedTbl")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("c.deleteFlag=1 and c.serviceAvail=1");
				firstClause 		= 	false;
			}
			
			
			
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) || (llId != null &&  !llId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	//update patient Id number genarate start here
public boolean updateCurrentRunningNumberForPatient(int transactionId, int year, int serviceEntity, String currentNumber) {
		
		boolean isUpate = false;

		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4);
			
			session.beginTransaction();
			//currentRunNo=1+currentRunNo;
			
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
//update patient Id number genarate end here
	
//Added by srikar
public Object getObjectWithTwoConditions1(String tblName,String columnName,String id,String columntwo ,String lId,String columnThree){
	Object obj					=	new Object();
	boolean firstClause 		= 	true;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
		if(columnName!=null && !columnName.equals("") && id!=null && !id.equals("")){
			queryBuf.append(" where c."+columnName+"='"+id+"'");
		    firstClause 		= 	false;
		}
		if(columntwo !=null && !columntwo.equals("") && lId!=null){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columntwo+"='"+lId+"'");
			firstClause 		= 	false;
		}
		if(columnThree !=null && !columnThree.equals("")){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columnThree+" is null");
			firstClause 		= 	false;
		}
		String hqlQuery 		= 	queryBuf.toString();
		obj 					= 	session.createQuery(hqlQuery).uniqueResult();			
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.clear();session.close();
		}
	}
	return obj;
}
public String getmedStatus(String patientId, String episodeId) {
	
	String medStatus = "";
	Session session = HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		medStatus = (String) session
				.createQuery(
						" select p.dischargeStatus from  MedicalDischargeDetailsTbl p where p.patientDetailsTbl.patientId='"
								+ patientId
								+ "' and p.episodeDetailsTbl.episodeId='"
								+ episodeId + "' and p.cancelFlag=0 ").uniqueResult();
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.clear();session.close();
		}
	}
	return medStatus;
}
//Added for visittype
public String getEpisodeType(String patientId){
	
	String visitType	=	"";
	ArrayList list = new ArrayList();
	
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try{
		session.beginTransaction();
		list = (ArrayList)session.createQuery("select e.episodeId,e.episodeType from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' ").list();
		if(list!=null && list.size()>0){
		visitType="2";
	}else{
		visitType="1";
	}
	session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return visitType;
}

public Hashtable getFromStoreBasedOnLoc2(String id,String desc,String tableName,String column_name,Byte criteria,Integer locId ){
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c , StoreAssignmentTbl s where s.masterStoreTbl.storeId=c.storeId and s.masterLocationTbl.locationId='"+locId+"'");
		
		if(desc !=null && !desc.equals("")){
			queryBuf.append(" order by c."+desc+" asc");
		}	
		String hqlQuery 		= 	queryBuf.toString();
		Query queryobj 			= 	session.createQuery(hqlQuery);			
		Iterator it				=	queryobj.iterate();
		while (it.hasNext()){
			Object[] bean		=	(Object[])it.next();
			listOfIds.add(String.valueOf(bean[0]));
			ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
		}
		ht.put("Ids", listOfIds);
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}


//Added by srikar for save opd registraion screen

public Hashtable getEmployeeIdsAndFullNameForEncounter(){
	
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		List<EmpDetailsTbl> empList	= 	session.createQuery("from EmpDetailsTbl e where e.masterEmpTypeTbl.empTypeId in('1086','1106','1001')and e.employementStatus='active' order by e.firstName asc").list();			
		for (EmpDetailsTbl bean : empList) {
			listOfIds.add(bean.getEmployeeId().intValue());
			String fullName = "";
			if(bean.getMasterTitleTbl()!=null && bean.getMasterTitleTbl().getTitleDesc()!=null){
				fullName = fullName+" "+bean.getMasterTitleTbl().getTitleDesc();
			}
			if(bean.getFirstName()!=null){
				fullName = fullName+" "+bean.getFirstName();
			}
			if(bean.getMiddleName()!=null){
				fullName = fullName+" "+bean.getMiddleName();
			}
			if(bean.getLastName()!=null){
				fullName = fullName+" "+bean.getLastName();
			}
			ht.put(bean.getEmployeeId().intValue(),fullName);
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}

public Hashtable getMasterTableIdsAndNames2(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
	boolean firstClause 		= 	true;

	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
		if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
			queryBuf.append(" where c."+column_name+"="+criteria+"");
		    firstClause 		= 	false;
		}
		if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+column_name1+"="+criteria1+"");
			firstClause 		= 	false;
		}
		if(desc !=null && !desc.equals("")){
			queryBuf.append(" order by c."+desc+"  asc");
		}	
		String hqlQuery 		= 	queryBuf.toString();
	
		Query queryobj 			= 	session.createQuery(hqlQuery);			
		Iterator it				=	queryobj.iterate();
		while (it.hasNext()){
			Object[] bean		=	(Object[])it.next();
			listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
			ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}

public Hashtable getNursingStationList(){
	
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		List<MasterNursingStationTbl> nursingList	= 	session.createQuery("from MasterNursingStationTbl e order by e.nursingStationId asc").list();			
		for (MasterNursingStationTbl bean : nursingList) {
			listOfIds.add(bean.getNursingStationId().intValue());
			String nursingStationDesc = "";
			if(bean.getNursingStationDesc()!=null){
				nursingStationDesc=bean.getNursingStationDesc();
			}
			
			ht.put(bean.getNursingStationId().intValue(),nursingStationDesc);
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}
public Hashtable getBedListHt(){
	
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		List<MasterBedTbl> bedList	= 	session.createQuery("from MasterBedTbl e where bedStatus='Active' order by e.bedId asc").list();			
		for (MasterBedTbl bean : bedList) {
			listOfIds.add(bean.getBedId().intValue());
			String bedDesc = "";
			if(bean.getBedName()!=null){
				bedDesc=bean.getBedName();
			}
			
			ht.put(bean.getBedId().intValue(),bedDesc);
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}

  public Hashtable getUnitsIdsAndFullName(){
	
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		List<MsUnitTbl> msList	= 	session.createQuery("from MsUnitTbl e order by e.unitId asc").list();			
		for (MsUnitTbl bean : msList) {
			listOfIds.add(bean.getUnitId().intValue());
		    String unitDesc="";
			if(bean.getUnitDesc()!=null){
				unitDesc=bean.getUnitDesc();
			}
			ht.put(bean.getUnitId().intValue(),unitDesc);
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
  }
  
  public Object getObjectWithThreeConditions(String tblName,String columnName,String id,String columntwo ,String lId,String columnThree,String llId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null && !llId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if(columnThree !=null && !columnThree.equals("") && llId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnThree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null)  || (llId != null &&  !llId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
  
  public Hashtable getMasterTableIdsAndNames1(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,String criteria1,String column_name2,String criteria2){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=null && !criteria1.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("") && criteria2!=null && !criteria2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+"='"+criteria2+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
// Added by Anil kumar 
  public Hashtable outSourceServiceDropdown(){
		Hashtable ht 				= 	null;
		ArrayList listOfIds 		= 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			ht						  =	   new Hashtable();
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select t.msMatServiceHeaderSpTbl.materialServiceSpId,t.msMatServiceHeaderSpTbl.materialDesc from MasterTestTbl t where outSourceSampled=1");
			
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			listOfIds     			=   new ArrayList();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.clear();session.close();}
		}
		return ht;
	}
  
  
  //Added by srikar 
  public List getObjectListWithTwoConditions(String tblName,String columnName,String id,String columntwo ,String lId){
		//Object obj					=	new Object();
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
  public List getObjectListWithThreeConditions(String tblName,String columnName,String id,String columntwo ,String lId,String columnthree ,String llId){
		//Object obj					=	new Object();
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if(columnthree !=null && !columnthree.equals("") && llId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnthree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
  public String getCurrentRunningNumberForEpisodeCreationMAMS(int id,int year) {
		String nextNumber=null;
		String currentRunNo=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Object[] nrange=(Object[])session.createQuery("select n.yearName,n.monthName,n.dateName,n.currentNo from EpisodeIdGenerationTbl n where n.id="+id+" ").uniqueResult();
			session.getTransaction().commit();
			if(id==1001){
			if(nrange!=null){
				String s=Integer.toString(year);
				String currYr=s.substring(2); 
				nextNumber=currYr+nrange[1].toString()+nrange[2].toString()+nrange[3].toString();
			}
  	  }else if(id==1002){
  		if(nrange!=null){
				String currYr=Integer.toString(year);
				nextNumber=currYr+nrange[1].toString()+nrange[2].toString()+nrange[3].toString();
			}
  	}else if(id==1003){
  		if(nrange!=null){
  			currentRunNo=nrange[3].toString();
  			Integer currentRunNum=0;
  			currentRunNum = Integer.parseInt(currentRunNo);
  			currentRunNum=currentRunNum+1;
				nextNumber=nrange[1].toString()+nrange[2].toString()+nrange[3].toString();
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update EpisodeIdGenerationTbl n set n.currentNo='"+currentRunNum+"' where n.id="+id+" ");
						qry.executeUpdate();
				}
				session.getTransaction().commit();
			}
  		
  	}
			
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
  
	public boolean updateCurrentRunningNumberForEpisodeMAMS(int id,String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			Integer currentRunNo=Integer.parseInt(currentNumber); 
			session.beginTransaction();
			currentRunNo=currentRunNo+1;
			Query qry = session.createQuery("update EpisodeIdGenerationTbl n set n.currentNo='"+currentRunNo+"' where n.id="+id+" ");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	public Hashtable getMasterTableIdsAndNames2(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,String criteria1,String column_name2,String criteria2){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=null && !criteria1.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("") && criteria2!=null && !criteria2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+"='"+criteria2+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public ArrayList getIPBedPriceForService(String custActGroup, String payer,String payerTarrif,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		Date 	d		=	new Date(System.currentTimeMillis());
		String value	=	"";
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String serviceId="BEDC000001";
		try{
			session.beginTransaction();
			if(serviceId!=null && !serviceId.equals("")){
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
				
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				
				if(list.size()==0){
					if(custObj!=null &&  custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
								
							}
							filterlist	=	list;
						}
						if("Z003".equals(custActGroup)){ //TPA
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
							
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
								
							}
							filterlist	=	list;
						}
						if("Z010".equals(custActGroup)){ //Self
							if(payer.equalsIgnoreCase("0110000006")){	
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//Self
								
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType).list();//corporate
								
							}
							filterlist	=	list;
						}
					}
				}
	
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price					=	type.getCharge();
						Double roomCharge				=	type.getRoomCharges();
						Double nursingCare				=	type.getNursingCare();
						Double medicalSupportFacility	=	type.getMedicalSupportFacility();
						Double addnlNursingCare			=	type.getAddnlNursingCare();
						Double addnlMedicalSupportFacility=	type.getAddnlMedicalSupportFacility();
						Double luxuryTaxPercentage		=	type.getLuxuryTaxPercentage();
						
						
						
						Double beforeLuxuryTaxPercentage		=	0.00;
						Double afterLuxuryTaxPercentage		    =	0.00;
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							 
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										roomCharge	=	roomCharge*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										roomCharge	=	roomCharge*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										roomCharge	=	roomCharge*((100+interPatCat)/100);
									}
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
									}else{
										type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
									}
									if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
										beforeLuxuryTaxPercentage	=	roomCharge;
										roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
										afterLuxuryTaxPercentage	=	roomCharge;
										
									}
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										nursingCare	=	nursingCare*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										nursingCare	=	nursingCare*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										nursingCare	=	nursingCare*((100+interPatCat)/100);
									}
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
									}else{
										type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
									}
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										medicalSupportFacility	=	medicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										medicalSupportFacility	=	medicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
									}
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
									}else{
										type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
									}
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										addnlNursingCare	=	addnlNursingCare*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										addnlNursingCare	=	addnlNursingCare*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
									}
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
									}else{
										type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
									}
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
									}
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
									}else{
										type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
									}
									if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										
									}
									if(interPatCat>0){//increament for international patients 
										price	=	price*((100+interPatCat)/100);
									}
									type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
									if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
										price	=	price*(1.5);
										type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
									}else{
										type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
									}
								}else{
										if(interPatCat>0){//increament for international patients 
											roomCharge	=	roomCharge*((100+interPatCat)/100);
										}
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
										}else{
											type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
										}
										if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
											beforeLuxuryTaxPercentage	=	roomCharge;
											roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
											afterLuxuryTaxPercentage	=	roomCharge;
											
										}
										
										if(interPatCat>0){//increament for international patients 
											nursingCare	=	nursingCare*((100+interPatCat)/100);
										}
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
										}else{
											type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
										}
										
										if(interPatCat>0){//increament for international patients 
											medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
										}
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
										}else{
											type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
										}
										if(interPatCat>0){//increament for international patients 
											addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
										}
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
										}else{
											type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
										}
										
										if(interPatCat>0){//increament for international patients 
											addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
										}
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
										}else{
											type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
										}
										
										if(interPatCat>0){//increament for international patients 
											price	=	price*((100+interPatCat)/100);
										}
										type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
										if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
											price	=	price*(1.5);
											type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
										}else{
											type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
										}
								}
								
								fianlList.add(type);
							}
							
						}else if (type.getValidTo()==null) {
							
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									roomCharge	=	roomCharge*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									roomCharge	=	roomCharge*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									roomCharge	=	roomCharge*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
								}else{
									type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
								}
								if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
									beforeLuxuryTaxPercentage	=	roomCharge;
									roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
									afterLuxuryTaxPercentage	=	roomCharge;
									
								}
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									nursingCare	=	nursingCare*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									nursingCare	=	nursingCare*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									nursingCare	=	nursingCare*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
								}else{
									type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
								}
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									medicalSupportFacility	=	medicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									medicalSupportFacility	=	medicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
								}
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									addnlNursingCare	=	addnlNursingCare*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									addnlNursingCare	=	addnlNursingCare*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
								}else{
									type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
								}
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
								}
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									
								}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
								}
								type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}else{
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}
								
							}else{
								   
								   if(roomCharge==null){
									   roomCharge = 1.00;
								   }
								if(interPatCat>0){//increament for international patients 
									roomCharge	=	roomCharge*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setRoomCharges(Math.round(roomCharge*1.5*100.00)/100.00);
								}else{
									type.setRoomCharges(Math.round(roomCharge*100.00)/100.00);
								}
								if(luxuryTaxPercentage!=null &&  luxuryTaxPercentage>0){//Increment
									beforeLuxuryTaxPercentage	=	roomCharge;
									roomCharge	=	roomCharge*((100+luxuryTaxPercentage)/100);
									afterLuxuryTaxPercentage	=	roomCharge;
									
								}
								if(interPatCat>0){//increament for international patients 
									nursingCare	=	nursingCare*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setNursingCare(Math.round(nursingCare*1.5*100.00)/100.00);
								}else{
									type.setNursingCare(Math.round(nursingCare*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									medicalSupportFacility	=	medicalSupportFacility*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setMedicalSupportFacility(Math.round(medicalSupportFacility*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									addnlNursingCare	=	addnlNursingCare*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlNursingCare(Math.round(addnlNursingCare*1.5*100.00)/100.00);
								}else{
									type.setAddnlNursingCare(Math.round(addnlNursingCare*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									addnlMedicalSupportFacility	=	addnlMedicalSupportFacility*((100+interPatCat)/100);
								}
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*1.5*100.00)/100.00);
								}else{
									type.setAddnlMedicalSupportFacility(Math.round(addnlMedicalSupportFacility*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
								}
								type.setLuxuryTaxAmount(afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage);
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}else{
									type.setCharge(Math.round((price + (afterLuxuryTaxPercentage-beforeLuxuryTaxPercentage))*100.00)/100.00);
								}
							}
							fianlList.add(type);
						}
					}
				}
			}	
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fianlList;
	}
	public Object getObjectWithTwoConditionsUniqueResult(String tblName,String columnName,String id,String columntwo ,String lId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && columntwo.equals("ANCNOTE")){
				queryBuf.append(" order by ancNoteItemId desc ");
				firstClause 		= 	false;
			}else if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	
	public Hashtable getMasterTableIds(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public ArrayList<EpisodeServiceRenderedTbl> getRtTotalRtdPackageService(RtdPackageHdrPatientTbl rtdPack){
		ArrayList<RtdPacBillHeadsPatTbl> billHDetails 		=	null;
		ArrayList<RtdPacServicePackPatTbl> serDetails 		=	null;
		ArrayList<EpisodeServiceRenderedTbl> serSubList=new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			serDetails				=	tableDetails("RtdPacServicePackPatTbl", "rtdPackageHdrPatientTbl.rtdPackageHdrPatientId", rtdPack.getRtdPackageHdrPatientId().toString());
			billHDetails			=	tableDetails("RtdPacBillHeadsPatTbl", "rtdPackageHdrPatientTbl.rtdPackageHdrPatientId", rtdPack.getRtdPackageHdrPatientId().toString());//pdao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPack.getIpdPackageHdrPatientId().toString(), "billHeads");
			session.beginTransaction();
			ArrayList<EpisodeServiceRenderedTbl> serviceslist=new ArrayList<EpisodeServiceRenderedTbl>();
			List<EpisodeServiceRenderedTbl> doctorFeeList	=null;
			doctorFeeList	=	session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and deleteFlag=1    order by serviceRenderedId").list();
			for(EpisodeServiceRenderedTbl ep:doctorFeeList){
				serviceslist.add(ep);
			}
			String serviceId="";
			for(RtdPacServicePackPatTbl ser:serDetails){
				if(serviceId.equals("")){
					serviceId=ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}else{
						serviceId=serviceId+"','"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				}
				Long serItemListCount=(Long)session.createQuery("select count(serviceRenderedId) from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' ").setMaxResults(1).uniqueResult();
				if(serItemListCount!=null && serItemListCount>ser.getQuantity()){
					int exService = serItemListCount.intValue()-ser.getQuantity().intValue();
					List<EpisodeServiceRenderedTbl> exSer=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId='"+ser.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and deleteFlag=1   and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").setMaxResults(exService).list();
					for(EpisodeServiceRenderedTbl exS:exSer){
						serviceslist.add(exS);
					}
				}
			}
			List<EpisodeServiceRenderedTbl> remainingList=null;//services whcih are not in package
			if(!serviceId.equalsIgnoreCase("")){
				remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('DROP000021','"+serviceId+"') and deleteFlag=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			}else{
				remainingList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and  msMatServiceHeaderSpTbl.materialServiceSpId not in ('DROP000021') and deleteFlag=1  and  "+getDateFunction()+"(generatedDate) between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			}
			for(EpisodeServiceRenderedTbl ep:remainingList){
				serviceslist.add(ep);
			}
			HashMap<String,ArrayList<EpisodeServiceRenderedTbl>> ht=new HashMap<String, ArrayList<EpisodeServiceRenderedTbl>>();//segregating services based on bill head code wise
			for(EpisodeServiceRenderedTbl ep:serviceslist){
				if(ht.containsKey(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString())){
					ArrayList<EpisodeServiceRenderedTbl> esList=ht.get(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString());
					esList.add(ep);
					ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString(), esList);
				}else{
					ArrayList<EpisodeServiceRenderedTbl> esList=new ArrayList<EpisodeServiceRenderedTbl>();
					esList.add(ep);
					ht.put(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsId().toString(), esList);
				}
			}
			String billHeadId="";
			ArrayList billHList=new ArrayList();
			for(RtdPacBillHeadsPatTbl billH:billHDetails){
				if(billHeadId.equals("")){
					billHeadId=billH.getMasterBillHeadsTbl().getBillHeadsId().toString();
				}else{
					billHeadId=billHeadId+"','"+billH.getMasterBillHeadsTbl().getBillHeadsId().toString();
				}
				billHList.add(billH.getMasterBillHeadsTbl().getBillHeadsId().toString());
				double totAmt= billH.getLimit();
				List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(billH.getMasterBillHeadsTbl().getBillHeadsId().toString());
				if(billHServiceList!=null && billHServiceList.size()>0){
					for(EpisodeServiceRenderedTbl e:billHServiceList){
						if(totAmt>=(e.getConfirmedQty()*e.getServicePrice())){
							totAmt=totAmt-(e.getConfirmedQty()*e.getServicePrice());
						}else if(totAmt>=0){
							serSubList.add(e);
						}
						if(totAmt<0){
							serSubList.add(e);
						}
					}
				}
			}
			Set<String> keys = ht.keySet();
	        for(String key: keys){
	            if(!billHList.contains(key)){
	            	List<EpisodeServiceRenderedTbl> billHServiceList=ht.get(key);
					for(EpisodeServiceRenderedTbl e:billHServiceList){
						serSubList.add(e);
					}
	            }
	        }
			List<EpisodeServiceRenderedTbl> notInList=session.createQuery("from EpisodeServiceRenderedTbl where episodeDetailsTbl.episodeId='"+rtdPack.getEpisodeDetailsTbl().getEpisodeId()+"' and deleteFlag=1  and  "+getDateFunction()+"(generatedDate) not between '"+sdf.format(rtdPack.getValidityFrom())+"' and '"+ sdf.format(rtdPack.getValidityTo())+"' order by serviceRenderedId").list();
			for(EpisodeServiceRenderedTbl ep:notInList){
				serSubList.add(ep);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return serSubList;
	}
	
	public String getCurrentRunningNumberForCertificate(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		//NumberRangesTbl nrange=new NumberRangesTbl();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear							=	date.format(resultdate);
			Object[] nrange =null;
			session.beginTransaction();
			if(transactionId==1001){
			nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and n.prefix='SC' and year="+year).uniqueResult();
			}
			session.getTransaction().commit();
			if(nrange!=null){
				if(String.valueOf(nrange[0]).equals("1000000")){
					nextNumber=nrange[1].toString()+curYear+nrange[2].toString();
				}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
					nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
				}
			}
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return nextNumber;
	}
	public boolean updateCurrentRunningNumberForCertificate(int transactionId, int year, int serviceEntity, String currentNumber) {
		boolean isUpate = false;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			Query qry=null;
			String currentRunNo=currentNumber.substring(4); 
			session.beginTransaction();
			currentRunNo=1+currentRunNo;
			if(transactionId==1001){
			 qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and n.prefix='SC' and year="+year);
			}			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	public String getCurrentRunningNumberAndUpdateWithYearForERP1(int transactionId, int year, int serviceEntity,String emptyString) {
		
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			String curYear						=	date.format(resultdate);
			
			SimpleDateFormat sdf 				= 	new SimpleDateFormat("dd/MM/yyyy");
			String currentDate						=	sdf.format(resultdate);
			
			String[] splitDate=currentDate.split("/");
			
			int month = Integer.parseInt(splitDate[1]);
			String splityear = splitDate[2];
			synchronized (this) {
				session.beginTransaction();
				Integer maxYear		=	(Integer)session.createQuery("select max(year) from NumberRangesTbl  where masterServiceEntityTbl.serviceEntityId="+serviceEntity+"  and masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+curYear+Long.parseLong(nrange[2].toString());
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+curYear+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
					}
					
					String currentRunNo="";
					
					currentRunNo=nextNumber.substring(6);
					currentRunNo=1+currentRunNo;
					if(nextNumber!=null && !nextNumber.equals("")){
						Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
						qry.executeUpdate();
					}
				}else if(maxYear == Integer.parseInt(splityear) && month >= 4){
					Object[] nrange2=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
					if(nrange2!=null){
						if(String.valueOf(nrange2[0]).equals("1000000")){
							nextNumber=nrange2[1].toString()+curYear+Long.parseLong(nrange2[2].toString());
						}else if(Long.parseLong(nrange2[0].toString())<Long.parseLong(nrange2[3].toString())){
							nextNumber=nrange2[1].toString()+curYear+String.valueOf(Long.parseLong(nrange2[0].toString())+1).substring(1);
						}
					}
					
					String currentRunNo=nextNumber.substring(8);
					currentRunNo=1+currentRunNo;
					if(nextNumber!=null && !nextNumber.equals("")){
						Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
						qry.executeUpdate();
					}
				}else{
					int financialYear = Integer.parseInt(splityear)-1;
					String finYr = Integer.toString(financialYear);
					int financialYear2Digit = Integer.parseInt(finYr.substring(finYr.length()-2));
					Object[] nrange1=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+financialYear+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();
					if(nrange1!=null){
						if(String.valueOf(nrange1[0]).equals("1000000")){
							nextNumber=nrange1[1].toString()+financialYear2Digit+Long.parseLong(nrange1[2].toString());
						}else if(Long.parseLong(nrange1[0].toString())<Long.parseLong(nrange1[3].toString())){
							nextNumber=nrange1[1].toString()+financialYear2Digit+String.valueOf(Long.parseLong(nrange1[0].toString())+1).substring(1);
						}
					}
					
					String currentRunNo=nextNumber.substring(6);
					currentRunNo=1+currentRunNo;
					if(nextNumber!=null && !nextNumber.equals("")){
						Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+financialYear+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
						qry.executeUpdate();
					}
				}
				session.getTransaction().commit();
			
			}
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return nextNumber;
	}
	public Hashtable getVenderListForPharmacy(String id,String desc,String tableName,String column_name,String criteria,String column_name1,String criteria1,String column_name2,String criteria2,String column_name3,String column_name4,String column_name5,Integer criteria5){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Calendar cal2					=	Calendar.getInstance();
		cal2.add(Calendar.DAY_OF_YEAR, 0);
		try {
			 session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				if(listOfIds!=bean[0] && !listOfIds.contains(bean[0]) ){
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
				}
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	//Added by srikar for deposite re-prints
	public String getGSTIN(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("GSTIN");
	}
	public Hashtable getMasterTableIdsAndNamesUpdate(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(firstClause){
			queryBuf.append(" where c.blocked!=1");
			firstClause 		= 	false;
			}else{
				queryBuf.append(" and  c.blocked=1");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
		
	//Added by srikar for ActiveDietTypes
	public Hashtable getActiveDietType(){
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
          try {
               session.beginTransaction();
          List<MasterDietTypeTbl> dietActiveList	= 	session.createQuery("from MasterDietTypeTbl mdt where activeStatus='1' order by mdt.dietTypeDesc asc").list();
           for (MasterDietTypeTbl bean : dietActiveList) {
          		listOfIds.add(bean.getDietTypeId().intValue());
          	    String diettypeDesc = "";
          		if(bean.getDietTypeDesc()!=null){
          		   diettypeDesc=bean.getDietTypeDesc();
          		}
          			ht.put(bean.getDietTypeId().intValue(),diettypeDesc);
          		}
          		ht.put("Ids", listOfIds);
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
          return ht;
  }
	//End here
	public String getAmbulanceNo(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("ambulance");
	}
	public List getObjectListWithTwoConditionsForPhyDoctorNotes(String tblName,String columnName,String id,String columntwo ,String lId){
		//Object obj					=	new Object();
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			queryBuf.append("order by c.patientPhysicianAdviceId desc");
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	//varshini
	public String getPatOldRecordsPath(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("patientOldRecords");
	}
	public String  getSchedulingDetails(String id,String date){
			
			String scheduleID	=	"";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
			
				StringBuffer queryBuf  		= 	new StringBuffer("select s.shedulingId from ShedulingDetailsTbl s where UPPER (s.shedulingStatus)!='CANCEL' ");
				   
				if(id!=null && !id.equals("")){
			    	if(id.contains("TP")){
			    		queryBuf.append(" and s.temporaryPatientTbl.tempPatientId='"+id+"'");
			    	}	
			    	//}else if(id.contains("TP")){
			    	else {
			    		queryBuf.append(" and s.patientDetailsTbl.patientId='"+id+"'");
			    	}
			    	List list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			    	if(list!=null && list.size()>0){
			    		for (int i = 0; i < list.size(); i++) {
			    			scheduleID	=	(String)list.get(i);
			    		}
			    	}
			    }
			    session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return scheduleID;
		}
	//varshini
public ArrayList roasteredAvailableDoctorsListforSechduling(Integer deptId) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("from RosterDetailedTbl r where  r.rosterHeaderTbl.empDetailsTbl.masterEmpTypeTbl.empTypeId in (1086,1106) and r.fullLeave='0' and r.rosterHeaderTbl.empDetailsTbl.employementStatus='Active' and "+getDateFunction()+"(r.date)='"+getCurrentServerDate()+"'");
			if(deptId!=null && deptId!=0){
				queryBuf.append(" and r.rosterHeaderTbl.masterDepartmentTbl.deptId="+deptId+" ");
			}
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	//added by vittal

public Hashtable getMasterTableIdsAndNamesForDistinct1(String id,String desc,String status,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
	boolean firstClause 		= 	true;
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	StringBuffer queryBuf		=   null;
	try {
		session.beginTransaction();
		if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
			 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
		}else{
			 queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
		}
		if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
			queryBuf.append(" where c."+column_name+"="+criteria+"");
		    firstClause 		= 	false;
		}
		if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+column_name1+"="+criteria1+"");
			firstClause 		= 	false;
		}
		if(status!=null && !status.equals("") && tableName.equalsIgnoreCase("EmpDetailsTbl") ) {
			queryBuf.append(firstClause ? " where " : " and ");
            queryBuf.append(" (c." + status + " = 'Active' OR c." + status + " = 'active') ");
			firstClause 		= 	false;
		}
		if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
			queryBuf.append(" group by c."+id+",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName,c.employementStatus");
			queryBuf.append("  order by c."+desc+" asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			String fullName = "";
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>=2 && bean[1]!=null){
					fullName = bean[1].toString();
				}
				if(bean.length>=3 && bean[2]!=null){
					fullName = fullName+" "+bean[2].toString();
				}
				if(bean.length>=4 && bean[3]!=null){
					fullName = fullName+" "+bean[3].toString();
				}
				if(bean.length>=5 && bean[4]!=null){
					fullName = fullName+" "+bean[4].toString();
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
			}
			ht.put("Ids", listOfIds);
		}else{
			queryBuf.append(" group by c."+id+",c."+desc+"");
			queryBuf.append("  order by c."+desc+" asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
		}
					
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}

//Added by srikar for Vaccination Char
public Integer getMaxId(String table, String column) {
	log.info("-----: MsPharmacyDoctorReferralsTbl :-----");
	Integer maxId=0;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		maxId 	=	(Integer)session.createQuery(" select MAX("+column+") from "+ table +")").uniqueResult();
		if(maxId == null){
			maxId=1;
		}
		session.getTransaction().commit();
	}  catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return maxId;
}
//End
//added by vittal for save roaster
public ArrayList getChangeHistorySaveRoaster(String id,String id2,String tableName,String tableName1){
	ArrayList list						=	null;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try{
		String qry="";
			qry						=	"from AuditLogTbl a where a.primarykeyValue in ('"+id.trim()+"','"+id2.trim()+"')";
			if(tableName!=null && !tableName.equals("")){
				qry							=	qry+" and tablename in ('"+tableName+"','"+tableName1+"')";
			}
		session.beginTransaction();
		
		list							=	(ArrayList)session.createQuery(qry).list();	
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}
//Added by Vittal
public String getTestDescFromdietGrp(String id,String columnDesc,String tableName,Integer criteriaId) {		
	Session session 					= 	HibernateUtil.getSessionFactory().openSession();
	String desc         				=   "";
	try {
		session.beginTransaction();
		if(columnDesc!=null && !columnDesc.equals("") && tableName!=null && !tableName.equals("") && id!=null && !id.equals("") && criteriaId>0){
			if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmpDetailsTbl") || tableName.equalsIgnoreCase("PatientDetailsTbl") )){
				Object obj[] = (Object[])session.createQuery("select c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();
				if(obj.length>=1 && obj[0]!=null){
					desc = obj[0].toString();
				}
				if(obj.length>=2 && obj[1]!=null){
					desc = desc+" "+obj[1].toString();
				}
				if(obj.length>=3 && obj[2]!=null){
					desc = desc+" "+obj[2].toString();
				}
				if(obj.length>=4 && obj[3]!=null){
					desc = desc+" "+obj[3].toString();
				}
			}else{
				desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();	
			}
		}
		session.getTransaction().commit();
	}catch (Exception e) {	
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
    }finally{
		if(session.isOpen()){session.close();}
	}		
	return desc;
}
public Hashtable getMasterTableIdsAndNameMedInst(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1 ){
	boolean firstClause 		= 	true;
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
		if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
			queryBuf.append(" where c."+column_name+"='"+criteria+"'");
		    firstClause 		= 	false;
		}
		if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+column_name1+"="+criteria1+"");
			firstClause 		= 	false;
		}
		if(desc !=null && !desc.equals("")){
			queryBuf.append(" order by c."+desc+" asc");
		}	
		String hqlQuery 		= 	queryBuf.toString();
		Query queryobj 			= 	session.createQuery(hqlQuery);			
		Iterator it				=	queryobj.iterate();
		while (it.hasNext()){
			Object[] bean		=	(Object[])it.next();
			listOfIds.add(String.valueOf(bean[0]));
			ht.put(String.valueOf(bean[0]),String.valueOf(bean[1]));
		}
		ht.put("Ids", listOfIds);
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return ht;
}
public Object getObjectforVilats(String tblName,String columnName,String id,Integer ids,long lId){
	
	Object obj					=	null;
    boolean firstClause 		= 	true;		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
		if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
			queryBuf.append(" where c."+columnName+"='"+id+"'");
		    firstClause 		= 	false;
		}if(id !=null && !id.equals("") ){
			queryBuf.append(" order by id DESC ");
			firstClause 		= 	false;
		}
		if(columnName !=null && !columnName.equals("") && ids!=0){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columnName+"="+ids+"");
			firstClause 		= 	false;
		}
		if(columnName !=null && !columnName.equals("") && lId!=0){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columnName+"="+lId+"");
			firstClause 		= 	false;
		}
		if( (id != null &&  !id.equals("")) || ids!=0 || lId!=0 ){
			String hqlQuery 		= 	queryBuf.toString();
			obj						=	new Object();
			obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return obj;
}

//added by varshini for retriving rosterids, depening on time slots
	public ArrayList<Object> getRoasterSlotDetailsByDoctor(Long emp ,String date) {
		ArrayList<Object> list			=	new ArrayList<Object>();
		Session session 				= 	null;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			String qry	=	"select a.rosterHeaderTbl.rosterId,fromTime,toTime from RosterDetailedTbl a where a.rosterHeaderTbl.empDetailsTbl.employeeId='"+emp+"' and a.fullLeave='0' and "+getDateFunction()+"(a.date)='"+date+"' ";
			list		=	(ArrayList<Object>)session.createQuery(qry).list();
			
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
	
public boolean getMedicalAdmissionServiceRenderedId(Integer id) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean serviceRenderedId 	= false;
	try {
		session.beginTransaction();
	
		listOfIds	= 	session.createQuery("select e.episodeServiceRenderedTbl.serviceRenderedId "
				+ "from MedicalAdmissionRecordTbl e where e.episodeServiceRenderedTbl.serviceRenderedId='"+id+"'").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			serviceRenderedId = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return serviceRenderedId;
}



public boolean isRecordPresentInPackageGroupTestTbl(PackageGroupTestTbl pgtTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean isRecordPresent 	= false;
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select p.packageGroupTestId "
				+ "from PackageGroupTestTbl p where p.patientDetailsTbl.patientId='"+pgtTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and p.episodeDetailsTbl.episodeId='"+pgtTbl.getEpisodeDetailsTbl().getEpisodeId()+"' "
				+ "and p.orderId='"+pgtTbl.getOrderId()+"' "
				+ "and p.masterContainerTypeTbl.containerTypeId='"+pgtTbl.getMasterContainerTypeTbl().getContainerTypeId()+"' "
				+ "and p.episodeServiceRenderedTbl.serviceRenderedId='"+pgtTbl.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"' "
				+ "and p.msMatServiceHeaderSpTblByMsTestId='"+pgtTbl.getMsMatServiceHeaderSpTblByMsTestId().getMaterialServiceSpId()+"' ").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}

//added by varshini
public ArrayList tableDetails1(String tableName, String columName, String columValue,String columName1) {
	ArrayList list						  =	   null;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						  =	   new ArrayList();
		session.beginTransaction();
		//Modified For CGSL Requirement/ validation Should be Must Gopi.ch
		if(columName!=null && !columName.equalsIgnoreCase("") && columValue!=null && !columValue.equalsIgnoreCase("") ){
			list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='1' " ).list();
		}else {
				list 						  =    (ArrayList)session.createQuery("from "+tableName+" ").list();
		}
		session.getTransaction().commit();
	}catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}		
	return list;		
  }

// added by anilkumar for path
public String getPathForPatientImages(){
	Properties imgProperty  = new Properties(); 
	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
	try {     
		imgProperty.load(inStream);   
	} catch (IOException e) {    
		printStackTraceMessage(e);
		log.error(e);
	}
	return imgProperty.getProperty("patientClinicalimages");

}
public boolean isRecordPresentInLabResultMcTbl(LabSampleMcTbl lsmTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean isRecordPresent 	= false;
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select r.resultId from LabResultMcTbl r "
				+ "where r.patientDetailsTbl.patientId= '"+lsmTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and r.episodeServiceRenderedTbl.serviceRenderedId='"+lsmTbl.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"' "
				+ "and r.isRecord='0'").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}
public Long getPrintCountInLabResultMcTbl(String patientId, String serviceRenderedId, String orderId) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	Long printCount = 0l;
	try {
		session.beginTransaction();
		printCount	= 	(Long)session.createQuery("select r.printCount from LabResultMcTbl r "
				+ "where r.patientDetailsTbl.patientId= '"+patientId+"' "
				+ "and r.episodeServiceRenderedTbl.serviceRenderedId='"+serviceRenderedId+"' "
				+ "and r.orderId='"+orderId+"' ").uniqueResult();
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return printCount;
}
public boolean isRecordPresentInLabSampleMcTbl(LabSampleMcTbl lsmTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean isRecordPresent 	= false;
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select r.sampleId from LabSampleMcTbl r "
				+ "where r.patientDetailsTbl.patientId= '"+lsmTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and r.episodeServiceRenderedTbl.serviceRenderedId='"+lsmTbl.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"' "
				+ "and r.episodeDetailsTbl.episodeId='"+lsmTbl.getEpisodeDetailsTbl().getEpisodeId()+"' "
				+ "and r.masterTestTbl.testId='"+lsmTbl.getMasterTestTbl().getTestId()+"' "
				+ "and r.orderID='"+lsmTbl.getOrderID()+"' "
				+ "and r.masterTestParametersTbl.testParamId='"+lsmTbl.getMasterTestParametersTbl().getTestParamId()+"' ").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}
public boolean isRecordPresentInRadiologyPatientAcknowledgementTbl(RadiologyPatientAcknowledgementTbl RadiologyPatientAckTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean isRecordPresent 	= false;
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select r.patientAcknowledgementId from RadiologyPatientAcknowledgementTbl r "
				+ "where r.patientDetailsTbl.patientId= '"+RadiologyPatientAckTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and r.episodeDetailsTbl.episodeId='"+RadiologyPatientAckTbl.getEpisodeDetailsTbl().getEpisodeId()+"' "
				+ "and r.episodeServiceRenderedTbl.serviceRenderedId='"+RadiologyPatientAckTbl.getEpisodeServiceRenderedTbl().getServiceRenderedId()+"' ").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}
public boolean isRecordPresentInRadiologyPatientResultTbl(RadiologyPatientResultTbl radiologyPatientResultTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	boolean isRecordPresent 	= false;
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select r.patientResultId from RadiologyPatientResultTbl r "
				+ "where r.patientDetailsTbl.patientId= '"+radiologyPatientResultTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and r.episodeDetailsTbl.episodeId='"+radiologyPatientResultTbl.getEpisodeDetailsTbl().getEpisodeId()+"' "
				+ "and r.status='"+radiologyPatientResultTbl.getStatus()+"' "
				+ "and r.radiologyPatientAcknowledgementTbl.patientAcknowledgementId='"+radiologyPatientResultTbl.getRadiologyPatientAcknowledgementTbl().getPatientAcknowledgementId()+"' ").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}
// added by anilkumar for the image.
public ArrayList checkImageList(String imageName , String episodeId) {
	
	ArrayList list 	=	null;	
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("from PatientClinicalImagesTbl p where  p.imageName='"+imageName+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"'");
		String hqlQuery 		= 	queryBuf.toString();
		list 	=	(ArrayList)session.createQuery(hqlQuery).list();
		
		session.getTransaction().commit();
	}  catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}

//added by varshini
public LinkedHashMap<String, ArrayList> getDetailsForIPPayerPrint(String episodeId){
	Hashtable<String,ArrayList> ht		=	new Hashtable<String, ArrayList>();
	LinkedHashMap<String,ArrayList> htFinal	=	new LinkedHashMap<String, ArrayList>();
	LinkedHashMap<String,EpisodeServiceRenderedTbl> htItr	    =	null;
	MasterStoreTbl  MasterStoreTbl = null;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try{
		session.beginTransaction();
		List<Object[]> servicesList	=	session.createQuery("from EpisodeServiceRenderedTbl e join e.patientPaymentApportionmentTbls ppa where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag=1 and e.serviceAvail=1 and (ppa.patientContribution>0 or (ppa.patientContribution>=0 and ppa.isNonPayer=1)) order by e.masterMaterialGroupSpTbl.materialGroupSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.generatedDate").list();
		
	    
		session.getTransaction().commit();
		String matGrpId="";
		for(Object[] eps:  servicesList){
			
			if(eps.length>0){
				EpisodeServiceRenderedTbl ep = (EpisodeServiceRenderedTbl)eps[0];
			if(matGrpId==""){
				if(ep.getMasterMaterialGroupSpTbl()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null){
					matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
				}
				htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
			
			}else if(!matGrpId.equals("") && !ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals(matGrpId)){						
				ht.put(matGrpId,new ArrayList(htItr.values()));
				matGrpId	=	ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
				htItr	    =	new LinkedHashMap<String, EpisodeServiceRenderedTbl>();
			}
			EpisodeServiceRenderedTbl epser	=	null;
			if("DROP000021,MAT16000812,MAT16000813".contains(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
				String empCode	= "";
				if(ep.getEmpDetailsTblOnBehalfOrderBy()!=null && ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode()!=null){
					empCode	=	ep.getEmpDetailsTblOnBehalfOrderBy().getEmpCode();
				}
				String servicePrice = "";
				if(ep.getServicePrice()!=null){
					servicePrice	=	ep.getServicePrice().toString();	
				}
				if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
					epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
					String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
					String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
					if(epserKey.equals(epKey)){ 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
					}
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
				} else {
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
				}
			}else if("BEDC000001".equals(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId())){ //This is for same Doctor service multiple times order
				String rateCode	= "";
				if(ep.getMsServicePackRateTbl()!=null && ep.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
					rateCode	=	ep.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeId().toString();
				}
				String servicePrice = "";
				if(ep.getServicePrice()!=null){
					servicePrice	=	ep.getServicePrice().toString();	
				}
				if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
					epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
					String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
					String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
					if(epserKey.equals(epKey)){ 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
					}
					//htItr.remove(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+empCode+""+sdf.format(ep.getGeneratedDate()));
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
				} else {
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+rateCode+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
				}
			}else if(ep.getMasterMaterialGroupSpTbl()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("166")){
				String servicePrice = "";
				String storeDesc = "";
				if(ep.getServicePrice()!=null){
					servicePrice	=	ep.getServicePrice().toString();	
				}
				if(ep.getMasterStoreTbl()!=null && ep.getBillDisplay()!=null){
					storeDesc =ep.getBillDisplay().toString();
					if(storeDesc!=null){
						MasterStoreTbl =(MasterStoreTbl)util.getObject("MasterStoreTbl","storeId", storeDesc, 0, 0L);
						storeDesc = MasterStoreTbl.getStoreDesc();
					}
				} else{
					storeDesc = "IP PHARMACY";
				}
				if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()))){
					epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()));
					String epserKey = "";
					String epKey = "";
					if(epser != null){
						if(epser.getMsMatServiceHeaderSpTbl() != null & epser.getMsMatServiceHeaderSpTbl().getMaterialDesc() != null && epser.getGeneratedDate() != null){
							epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(epser.getGeneratedDate());
							epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate());
						
						if(epserKey.equals(epKey)){ 
							if( epser.getQuantity() != null &&  ep.getQuantity() != null)
							epser.setQuantity(epser.getQuantity()+ep.getQuantity());
							if(epser.getConfirmedQty() != null && ep.getConfirmedQty() != null)
							epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
						}
						htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()),epser);
						}
					}							
				} else {
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+storeDesc+""+sdf.format(ep.getGeneratedDate()),ep);
				}
			}else {//For Normal services
				String servicePrice = "";
				if(ep.getServicePrice()!=null){
					servicePrice	=	ep.getServicePrice().toString();	
				}	
				
				if(htItr.containsKey(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()))){
					epser	=	(EpisodeServiceRenderedTbl)htItr.get(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate())); 
					String epserKey = epser.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(epser.getGeneratedDate());
					String epKey = ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate());
					if(epserKey.equals(epKey)){ 
						epser.setQuantity(epser.getQuantity()+ep.getQuantity());
						epser.setConfirmedQty(epser.getConfirmedQty()+ep.getConfirmedQty());
					}
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),epser);
				} else {
					htItr.put(ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()+""+servicePrice+""+sdf.format(ep.getGeneratedDate()),ep);
				}
			}
		  }
		}//main list
		if(htItr!=null && htItr.size()>0){
			ht.put(matGrpId,new ArrayList(htItr.values()));
		}
		if(ht!=null && ht.size()>0){
			if(ht.get("116")!=null){
				htFinal.put("116", ht.get("116"));//Bed Charges
			}
			if(ht.get("41")!=null){
				htFinal.put("41", ht.get("41"));//Doctor fee
			}
			if(ht.get("29")!=null){
				htFinal.put("29", ht.get("29"));//Laboratory
			}
			if(ht.get("38")!=null){
				htFinal.put("38", ht.get("38"));//Radiology
			}
			//added code for cardiology and etc...
			if(ht.get("20")!=null){
				htFinal.put("20", ht.get("20"));//cardiology
			}
			if(ht.get("215")!=null){
				htFinal.put("215", ht.get("215"));//Endoscopy
			}
			if(ht.get("24")!=null){
				htFinal.put("24", ht.get("24"));//ENT
			}
			if(ht.get("216")!=null){
				htFinal.put("216", ht.get("216"));//Nuclear Medicine
			}
			
			Enumeration entr	=	(Enumeration) ht.keys();
			ArrayList orderList = new ArrayList();
			orderList.add("116");
			orderList.add("41");
			orderList.add("29");
			orderList.add("38");
			orderList.add("166");
			orderList.add("174");
			orderList.add("117");
			//added code for cardiology and etc...
			orderList.add("20");
			orderList.add("215");
			orderList.add("24");
			orderList.add("216");
			
			String htKey = "";
			while (entr.hasMoreElements()) {
				 htKey = entr.nextElement().toString();
				if(!orderList.contains(htKey)){ 
					htFinal.put(htKey, ht.get(htKey));
				}
			}
			if(ht.get("166")!=null){
				htFinal.put("166", ht.get("166"));//Pharmacy
			}
			if(ht.get("174")!=null){
				htFinal.put("174", ht.get("174"));//Consumbles
			}
			if(ht.get("117")!=null){
				htFinal.put("117", ht.get("117"));//Common Services
			}
			//117
		}
	
	
		if(ht!=null && ht.size()>0){
			htItr.clear();
		}
	
}catch (Exception e) {
	printStackTraceMessage(e);
	log.error(e);
	session.getTransaction().rollback();
}finally{
	if(session.isOpen()){
		session.close();
	}
}
return htFinal;
}
public String isRecordPresentInPatientCheifComplaintsTbl(PatientCheifComplaintsTbl patientCheifComplaintsTbl) {
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	List listOfIds 		= 	new ArrayList();
	String isRecordPresent 	= "";
	try {
		session.beginTransaction();
		listOfIds	= 	session.createQuery("select p.generatedBy from PatientCheifComplaintsTbl p "
				+ "where p.patientDetailsTbl.patientId= '"+patientCheifComplaintsTbl.getPatientDetailsTbl().getPatientId()+"' "
				+ "and p.episodeDetailsTbl.episodeId='"+patientCheifComplaintsTbl.getEpisodeDetailsTbl().getEpisodeId()+"' "
				+ "and p.description='"+patientCheifComplaintsTbl.getDescription()+"' "
				+ "and p.masterCheifComplaintsTbl.chiefComplaintId='"+patientCheifComplaintsTbl.getMasterCheifComplaintsTbl().getChiefComplaintId()+"' ").list();
		if(listOfIds != null && listOfIds.size() > 0) {
			isRecordPresent = listOfIds.get(0).toString();
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.close();}
	}
	return isRecordPresent;
}	
public ArrayList<PatientGeneralExaminationTbl>  isRecordPresentInPatientGeneralExaminationTbl(String episodeId) {		
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	ArrayList<PatientGeneralExaminationTbl> list	=	null;
	try {
		session.beginTransaction();
		list							=	(ArrayList<PatientGeneralExaminationTbl>)session.createQuery("from  PatientGeneralExaminationTbl c where c.episodeDetailsTbl.episodeId ='"+episodeId+"'").list();	
		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}		
	return list;
}

public String getABDMHFRId(){
	Properties imgProperty  = new Properties(); 
	InputStream inStream = Thread.currentThread().getContextClassLoader()
            .getResourceAsStream("MailProperties.properties");
	try {     
		imgProperty.load(inStream);   
	} catch (IOException e) {    
		printStackTraceMessage(e);
		log.error(e);
	}
	return imgProperty.getProperty("wrapr_hfr");
}
public String getClientNo(){
	Properties imgProperty  = new Properties(); 
	InputStream inStream = Thread.currentThread().getContextClassLoader()
            .getResourceAsStream("MailProperties.properties");
	try {     
		imgProperty.load(inStream);   
	} catch (IOException e) {    
		printStackTraceMessage(e);
		log.error(e);
	}
	return imgProperty.getProperty("clientNo");
}

public boolean  getIssuedAndPartialRecords(String transHeaderId) {		
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	boolean isTransactionPartial = false;
	try {
		session.beginTransaction();
		Long totalOrderedQty = 0l;
		Long totalAcknowledgedQty = 0l;
		Long totalDisapprovedQty = 0l;
		Long sumOfApproveAndDisApprove = 0l;
		totalOrderedQty = (Long)session.createQuery("select sum(s.qty) from MaterialTransferItemTbl s where s.materialTransferHeaderTbl.transferHeaderId="+transHeaderId+" ").uniqueResult();
		totalAcknowledgedQty = (Long)session.createQuery("select sum(s.approvedQty) from MaterialTransferIssueItemTbl s where s.materialTransferIssueHeaderTbl.materialTransferHeaderTbl.transferHeaderId="+transHeaderId+" ").uniqueResult();
		totalDisapprovedQty = (Long)session.createQuery("select sum(issuedQty) from MaterialTransferIssueItemTbl where materialTransferItemTbl.materialTransferHeaderTbl.transferHeaderId="+transHeaderId+" and disApproveFlag=1 ").uniqueResult();
		if(totalAcknowledgedQty != null && totalAcknowledgedQty > 0 && totalDisapprovedQty != null && totalDisapprovedQty > 0)
			sumOfApproveAndDisApprove = totalAcknowledgedQty + totalDisapprovedQty;
		if(totalDisapprovedQty == null) {
			totalDisapprovedQty = 0l;
		}
		if(totalOrderedQty != null && totalOrderedQty > 0 && sumOfApproveAndDisApprove < totalOrderedQty) {
			isTransactionPartial = true;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}	
	return isTransactionPartial;
}

//for endoscopy
	public Hashtable getActivityAreaListForED(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//StringBuffer queryBuf  	= 	new StringBuffer("select c.masterActivityAreaTbl.activityAreaId,c.masterActivityAreaTbl.activityAreaDesc from ActivityAreaWardAssignmentTbl c where c.masterActivityAreaTbl.flag='OT'  order by c.masterActivityAreaTbl.activityAreaDesc asc");
			StringBuffer queryBuf  	= 	new StringBuffer("select c.activityAreaId,c.activityAreaDesc from MasterActivityAreaTbl c where c.flag='ED'  order by c.activityAreaDesc asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
//for cathlab
	public Hashtable getActivityAreaListForCATH(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//StringBuffer queryBuf  	= 	new StringBuffer("select c.masterActivityAreaTbl.activityAreaId,c.masterActivityAreaTbl.activityAreaDesc from ActivityAreaWardAssignmentTbl c where c.masterActivityAreaTbl.flag='OT'  order by c.masterActivityAreaTbl.activityAreaDesc asc");
			StringBuffer queryBuf  	= 	new StringBuffer("select c.activityAreaId,c.activityAreaDesc from MasterActivityAreaTbl c where c.flag='CT'  order by c.activityAreaDesc asc");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public boolean getPreviousEndoSlots(int activityArea,java.util.Date reqDate,String frmTime, String toTime,String patId){
		ArrayList list 			=	null;
		boolean flag			=	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(getDateFormat());
		try{
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select a.endoRequestId from EndoscopyRequestDetailsTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.reqDate)='"+sdf.format(reqDate)+"' and" +
					" a.status!='Cancel' and (('"+frmTime+"' between a.reqTime and a.estimatedTime) or ('"+toTime+"' between a.reqTime and a.estimatedTime) or (a.reqTime>='"+frmTime+"' and a.estimatedTime<='"+toTime+"')) ");
			
			/*StringBuffer queryBuf = new StringBuffer("from OtShedulingTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.operationDate)='"+sdf.format(reqDate)+"' and " +
					"(('"+frmTime+"' between a.startTime and a.endTime) or ('"+toTime+"' between a.startTime and a.endTime) or (a.startTime>='"+frmTime+"' and a.endTime<='"+toTime+"')) and a.status='Booked' ");
			*/
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and a.patientDetailsTbl.patientId!='"+patId+"'");
			}
			String sql	=	queryBuf.toString();
			list=(ArrayList)session.createQuery(sql).list();
			if(list!=null && list.size()>0){
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}

	//added by varshini
	public Hashtable getFromStoreUser(String id,String desc,String tableName,String column_name,Integer storeId ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") ){
				queryBuf.append(" where c."+column_name+"='"+storeId+"'");
			    firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.clear();session.close();}
		}
		return ht;
	}


	public Hashtable getSubStoresFromMultipleLocation(String id,String desc,String tableName,String column_name,Integer criteria,Integer criteria1) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name != null && !column_name.equals("") && criteria != null && criteria != 0) {
				queryBuf.append(" where c."+column_name+" in ("+criteria+","+criteria1+") ");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()) {
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		} catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	/*public Hashtable getUserIdAndFullNameLoc(Integer locIdd){//added for loc base user by saipriya
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List<UserProfilesTbl> empList	= 	session.createQuery("from UserProfilesTbl e where e.masterLocationTbl.locationId='"+locIdd+"' order by e.empDetailsTbl.firstName asc").list();
			
			for (UserProfilesTbl bean : empList) {
				listOfIds.add(bean.getUserId());
				String fullName = bean.getUserName()+"=>";
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getMasterTitleTbl()!=null && bean.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getFirstName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getFirstName();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getMiddleName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getMiddleName();
				}
				if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getLastName()!=null){
					fullName = fullName+" "+bean.getEmpDetailsTbl().getLastName();
				}
				ht.put(bean.getUserId(),fullName);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}*/
	
	//Modified logic by Srikar for loading page & performance issue.
	public Hashtable getUserIdAndFullNameLoc(Integer locIdd) {
	    Hashtable ht = new Hashtable();
	    ArrayList listOfIds = new ArrayList();
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    try {
	        session.beginTransaction();
	        
	        String hql = "SELECT u.userId, u.userName, e.firstName, e.middleName, e.lastName, t.titleDesc " +
	                     "FROM UserProfilesTbl u " +
	                     "JOIN u.empDetailsTbl e " +
	                     "JOIN e.masterTitleTbl t " +
	                     "WHERE u.masterLocationTbl.locationId = :locIdd " +
	                     "ORDER BY e.firstName ASC";
	        
	        List<Object[]> result = session.createQuery(hql).setParameter("locIdd", locIdd).list();
	        
	        for (Object[] row : result) {
	            Integer userId = (Integer) row[0];
	            String userName = (String) row[1];
	            String firstName = (String) row[2];
	            String middleName = (String) row[3];
	            String lastName = (String) row[4];
	            String titleDesc = (String) row[5];
	            
	            listOfIds.add(userId);
	            String fullName = userName + " =>";
	            
	            if (titleDesc != null) fullName += " " + titleDesc;
	            if (firstName != null) fullName += " " + firstName;
	            if (middleName != null) fullName += " " + middleName;
	            if (lastName != null) fullName += " " + lastName;
	            
	            ht.put(userId, fullName);
	        }

	        ht.put("Ids", listOfIds);
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return ht;
	}
	//End here
	
	//Modified logic by Srikar for loading page & performance issue using java 8 features.
	/*public Hashtable getUserIdAndFullNameLoc(Integer locIdd) {
	    Hashtable ht = new Hashtable();
	    ArrayList<Integer> listOfIds = new ArrayList<>();
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    
	    try {
	        session.beginTransaction();
	        
	        // Optimized HQL query using joins and projections
	        String hql = "SELECT u.userId, u.userName, e.firstName, e.middleName, e.lastName, t.titleDesc " +
	                     "FROM UserProfilesTbl u " +
	                     "JOIN u.empDetailsTbl e " +
	                     "JOIN e.masterTitleTbl t " +
	                     "WHERE u.masterLocationTbl.locationId = :locIdd " +
	                     "ORDER BY e.firstName ASC";
	        
	        List<Object[]> result = session.createQuery(hql)
	                                       .setParameter("locIdd", locIdd)
	                                       .list();

	        // Using Java 8 Stream to process the results and build the Hashtable
	        Map<Integer, String> userFullNames = result.stream()
	            .collect(Collectors.toMap(
	                row -> (Integer) row[0], // userId
	                row -> {
	                    String userName = (String) row[1];
	                    String firstName = (String) row[2];
	                    String middleName = (String) row[3];
	                    String lastName = (String) row[4];
	                    String titleDesc = (String) row[5];
	                    
	                    // Build full name using Optional to handle null values
	                    StringBuilder fullName = new StringBuilder(userName + " =>");
	                    
	                    Optional.ofNullable(titleDesc).ifPresent(t -> fullName.append(" ").append(t));
	                    Optional.ofNullable(firstName).ifPresent(f -> fullName.append(" ").append(f));
	                    Optional.ofNullable(middleName).ifPresent(m -> fullName.append(" ").append(m));
	                    Optional.ofNullable(lastName).ifPresent(l -> fullName.append(" ").append(l));
	                    
	                    return fullName.toString();
	                }
	            ));
	        
	        // Populate the Hashtable with the full names and list of IDs
	        ht.putAll(userFullNames);
	        listOfIds.addAll(userFullNames.keySet());
	        ht.put("Ids", listOfIds);

	        session.getTransaction().commit();
	    } catch (Exception e) {
	        printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return ht;
	}*/
	//End here
	
	public Object getObjectWithThreeConditions(String tblName,String columnName,String id,String columntwo ,int lId,String columnThree,String llId){
		//Object obj					=	new Object();
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			if(columnThree !=null && !columnThree.equals("") && llId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnThree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != 0)  || (llId != null &&  !llId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}

	public Hashtable getMasterTableIdsAndNamesBasedOnEpdType(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1,String epdType ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(epdType !=null && !epdType.equals("") && (epdType.equalsIgnoreCase("ipd") || epdType.equalsIgnoreCase("dac"))){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c.episodeType='ipd'");
				firstClause 		= 	false;
			}else{
				if(epdType !=null && !epdType.equals("") && (epdType.equalsIgnoreCase("proc") || epdType.equalsIgnoreCase("opd") || epdType.equalsIgnoreCase("hlck") || epdType.equalsIgnoreCase("tc"))){
				queryBuf.append(firstClause ? " where " : " and ");
				//queryBuf.append(" c.episodeType='"+epdType.toLowerCase()+"'");
				queryBuf.append(" c.episodeType='opd'");
				firstClause 		= 	false;
			 }
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getPharmacyListBasedOnFormOfDosage(){
		 Hashtable ht 				= 	new Hashtable();
		 ArrayList listOfIds 		= 	new ArrayList();
		 Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				String qry	=	"select r.materialServiceSpId,r.materialDesc from MsMatServiceHeaderSpTbl r where r.msFormOfDosageSpTbl.formOfDosageSpId ='INJ' order by r.materialDesc asc ";
				Query queryobj 			= 	session.createQuery(qry);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(String.valueOf(bean[0]));
					ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);
				session.getTransaction().commit();
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
		 return ht; 
	}

	public Long getMaxIdForIndent(String table, String column) {
		Long maxId=0l;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			maxId 	=	(Long)session.createQuery(" select MAX("+column+") from "+ table +")").uniqueResult();
			if(maxId == null){
				maxId=(long)1;
			}
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return maxId;
	}
	public Hashtable getFavItemsForCanteen(String productCategoryId){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select mic.itemId,mic.itemDesc,mic.price,mic.cgstAmt,mic.sgstAmt from MasterItemCreationTbl mic where mic.masterProductCategoryTbl.productCategoryId='"+productCategoryId+"' and mic.isFavorite=1 and mic.isActive=1 ");
			
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				if(bean[0]!=null && bean[1]!=null){
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[2])+"-"+String.valueOf(bean[1])+"-"+String.valueOf(bean[3])+"-"+String.valueOf(bean[4]));
				}
			}
			
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	//Added by Vittal
	public ArrayList getList(Integer deptId) {
		log.info("-----: getList Method :-----");
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			log.info("----------------------------");
			StringBuffer queryBuf  	= 	new StringBuffer("from IncidentTypeCatagoryTbl r where  r.masterIncidentTypeTbl.incidentTypeId='"+deptId+"' ");
			
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			log.info("------------------roaster list------------"+list.size());
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}

	//sohaib
	public int getcheckShiftTypeExist(String shiftType,String shiftDate){
		log.info("------------  getcheckShiftTypeExist ---------");
		ArrayList list 				= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		int count                   =  0;
		try {
			session.beginTransaction();
			//String qry			= "from MasterAccountGroupTbl m where "+id+" between m.fromNo and m.toNo";
			String hql              = " from  NurseShiftHandOverFormTbl t where t.shiftType='"+shiftType+"' and t.shiftDate='"+shiftDate+"'";
			list					=	(ArrayList)session.createQuery(hql).list();		
			session.getTransaction().commit();
			if(list.size()>0){
				count =list.size();
			}
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}

	//Added by Vittal
	public Hashtable getRateTypeWithPrice(String custGroup){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			System.out.println("******************************--");
			//StringBuffer queryBuf  	= 	new StringBuffer("select c.servicePackRateId,c.masterRateTypeTbl.rateTypeDesc,c.charge,c.masterRateTypeTbl.rateTypeId from MsServicePackRateTbl c where c.validTo is not null and  '"+getCurrentServerDate()+"' between c.validFrom and c.validTo and c.masterRateTypeTbl.episodeType='ipd' and c.msCustomerSpTbl.customerSpCode='"+custGroup+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' ");
			StringBuffer queryBuf          =         new StringBuffer("select c.servicePackRateId,c.masterRateTypeTbl.rateTypeDesc,c.charge,c.masterRateTypeTbl.rateTypeId from MsServicePackRateTbl c where c.validTo is null and  (c.validFrom)<='"+getCurrentServerDate()+"' and c.masterRateTypeTbl.episodeType in('ipd','opd') and c.msCustomerSpTbl.customerSpCode='"+custGroup+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'");
			System.out.println("--------------queryBuf------------------------"+queryBuf);
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0])+"---"+String.valueOf(bean[3]));
				ht.put(String.valueOf(bean[0])+"---"+String.valueOf(bean[3]), String.valueOf(bean[1])+"---"+String.valueOf(bean[2]));
			}
			System.out.println("------------ht------------"+ht.size());
			//StringBuffer queryBuf2  	= 	new StringBuffer("select c.servicePackRateId,c.masterRateTypeTbl.rateTypeDesc from MsServicePackRateTbl c where c.validTo is null and  'currentdate>=' c.validFrom  ");
			//StringBuffer queryBuf2  	= 	new StringBuffer("select c.servicePackRateId,c.masterRateTypeTbl.rateTypeDesc,c.charge,c.masterRateTypeTbl.rateTypeId from MsServicePackRateTbl c where c.validTo is null and  (c.validFrom)<='"+getCurrentServerDate()+"' and c.masterRateTypeTbl.episodeType='ipd' and c.msCustomerSpTbl.customerSpCode='"+custGroup+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'");
			StringBuffer queryBuf2          =         new StringBuffer("select c.servicePackRateId,c.masterRateTypeTbl.rateTypeDesc,c.charge,c.masterRateTypeTbl.rateTypeId from MsServicePackRateTbl c where c.validTo is null and  (c.validFrom)<='"+getCurrentServerDate()+"' and (c.masterRateTypeTbl.episodeType in('ipd') and c.msCustomerSpTbl.customerSpCode='"+custGroup+"' and c.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001')");
			System.out.println("--------------queryBuf2-----------------------"+queryBuf2);
			String hqlQuery2 		= 	queryBuf2.toString();
			Query queryobj2 			= 	session.createQuery(hqlQuery2);			
			Iterator it2				=	queryobj2.iterate();
			while (it2.hasNext()){
				Object[] bean		=	(Object[])it2.next();
				listOfIds.add(String.valueOf(bean[0])+"---"+String.valueOf(bean[3]));
				ht.put(String.valueOf(bean[0])+"---"+String.valueOf(bean[3]), String.valueOf(bean[1])+"---"+String.valueOf(bean[2]));
			}
			System.out.println("---------ht2--------------------"+ht.size());
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	public ArrayList getNurseIpInstructionTblList(String patientId, String careId) {
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from NurseIpInstructionTbl r where  r.patientDetailsTbl.patientId='"+patientId+"' "
					+ "and r.masterCareTypeTbl.careId='"+careId+"'");
			
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}

	public String getLatestAdviceAdmission(String patId) {
		String remarks   =   "";
		String episodeId =    "";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			if(patId!=null && !patId.equals("")){
				episodeId 	=	(String)session.createQuery(" select e.episodeId from  EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeType='opd' order by generatedDate desc ").setMaxResults(1).uniqueResult();
			}
			if(episodeId!=null && !episodeId.equals("")){
			    remarks 	=	(String)session.createQuery(" select p.admissionAdvice from  PatientPhysicianAdviceTbl p where p.episodeDetailsTbl.episodeId='"+episodeId+"' order by generatedDate desc ").setMaxResults(1).uniqueResult();
			}
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return remarks;
	}
	public String getDescFromStringId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc!=null && !columnDesc.equals("") && tableName!=null && !tableName.equals("") && id!=null && !id.equals("") && criteriaId!=null &&!criteriaId.equals("") ){
			
					desc							=	(String)session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"='"+criteriaId+"' ").setMaxResults(1).uniqueResult();	
				}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	public List getListObjectWithTwoConditionsLogin(String tblName,String columnName,String id,String columntwo ,String lId){
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+ " is null ");
				firstClause 		= 	false;
			}
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}

	public List getObjectListWithThreeConditionsAnc(String tblName,String columnName,String id,String columntwo ,String lId,String columnthree ,String llId){
		//Object obj					=	new Object();
		List obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columnthree !=null && !columnthree.equals("")  && llId!=null && !llId.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columnthree+"='"+llId+"'");
				firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && columntwo.equals("ANCNOTE")){
				queryBuf.append(" order by c.ancNoteItemId asc ");
				firstClause 		= 	false;
			}
			
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new ArrayList();
				obj 					= 	session.createQuery(hqlQuery).list();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public ArrayList tableDetailsOrderBy(String tableName, String columName, String columValue, String columName1, String columValue1,String column2) {
		ArrayList list						  =	   null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='"+columValue1+"' order by "+column2+" asc" ).list();
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;		
	}

	public Hashtable getFromComplaintDepartmentList(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append("(c.deptId='1208') or (c.deptId='1206') or (c.deptId='1216') or (c.deptId='1008') or (c.deptId='1121') or (c.deptId='1037') or (c.deptId='1038') or (c.deptId='1477') or (c.deptId='1040') or (c.deptId='1476') or (c.deptId='1077') or (c.deptId='1091')");
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
		
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.clear();session.close();}
		}
		return ht;
	}
	public Object getObjectWithTwoConditions1(String tblName,String columnName,Long id,String columntwo ,String lId){
		Object obj					=	new Object();
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			String hqlQuery 		= 	queryBuf.toString();
			obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return obj;
	}
	//added by varshini
	public Hashtable getEmpEndoCathLab(){
		System.out.println("------------------getEmpEndoCathLab------------------");
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//Query queryobj 			= 	session.createQuery("select m.empDetailsTbl.employeeId,m.empDetailsTbl.firstName from MasterDeptDocWardTbl m where m.masterDepartmentTbl.deptId="+deptId+" and m.empDetailsTbl.masterEmpTypeTbl.empFlag='Surgeon' group by m.empDetailsTbl.employeeId,m.empDetailsTbl.firstName");
			//Query queryobj 			= 	session.createQuery("select m.employeeId,m.firstName from EmpDetailsTbl m where m.masterEmpTypeTbl.empFlag='Surgeon' ");//group by m.employeeId,m.firstName
			System.out.println("----------*************************---------------");
			Query queryobj 			= 	session.createQuery("select m.employeeId,m.masterTitleTbl.titleDesc,m.firstName,m.middleName,m.lastName from EmpDetailsTbl m where m.masterEmpTypeTbl.empFlag in ('Surgeon','Physician','Doctor') and m.employementStatus='active' order by m.firstName ");//Modified by Sandeep for FullName
			Iterator it				=	queryobj.iterate();
			System.out.println("----------*************************--eeeeeeeeeeeee-------------");
			String fullname = "";
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				if(bean.length>=2 && bean[1]!=null){
					fullname = bean[1].toString();
				}
				if(bean.length>=3 && bean[2]!=null){
					fullname = fullname+" "+bean[2].toString();
				}
				if(bean.length>=4 && bean[3]!=null){
					fullname = fullname+" "+bean[3].toString();
				}
				if(bean.length>=5 && bean[4]!=null){
					fullname = fullname+" "+bean[4].toString();
				}
				ht.put(Integer.parseInt(String.valueOf(bean[0])), fullname);
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}

	//Added by Srikar for SignOffUser and DateTime
	public String getSignOffUserAndTime(String patientid,String episodeId) {
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		//String signOffTime 	= "";
		Date signOffTime	=	null;
		//String signOffUser 	= "";
		String signOffUserTime 	= "";
		String userFullName     = "";
		UserProfilesTbl userProfilesTbl =new UserProfilesTbl() ;
		try { 
			session.beginTransaction();
		//	signOffTime	= 	(String)session.createQuery("select e.signOftime from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId = '"+patientid+"'and e.episodeId = '"+episodeId+"'").uniqueResult();
			signOffTime = (Date)session.createQuery(" select e.signOfTime from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId = '"+patientid+"'and e.episodeId = '"+episodeId+"'").uniqueResult();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String SignOffTime ="";
			if(signOffTime!=null) 
				 SignOffTime = sdf.format(signOffTime);
			BigInteger signOffUserBigInt = (BigInteger) session.createSQLQuery("select sign_off_user from episode_details_tbl where patient_id = '"+patientid+"' and episode_id = '"+episodeId+"'").uniqueResult();
			String signOffUser = "";
			if(signOffUserBigInt!=null)
			 signOffUser = signOffUserBigInt.toString();
			userProfilesTbl = (UserProfilesTbl) util.getObject("UserProfilesTbl", "userId", signOffUser, 0, 0l);
			if(userProfilesTbl!=null) {
				if(userProfilesTbl.getEmpDetailsTbl()!=null && userProfilesTbl.getEmpDetailsTbl().getMasterTitleTbl()!=null && userProfilesTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null) {
					userFullName = userProfilesTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}if(userProfilesTbl.getEmpDetailsTbl()!=null && userProfilesTbl.getEmpDetailsTbl().getFatherName()!=null) {
					userFullName = userFullName +" "+ userProfilesTbl.getEmpDetailsTbl().getFirstName();
				}if(userProfilesTbl.getEmpDetailsTbl()!=null && userProfilesTbl.getEmpDetailsTbl().getMiddleName()!=null) {
					userFullName = userFullName +" "+userProfilesTbl.getEmpDetailsTbl().getMiddleName();
				}if(userProfilesTbl.getEmpDetailsTbl()!=null && userProfilesTbl.getEmpDetailsTbl().getLastName()!=null) {
					userFullName = userFullName+" "+ userProfilesTbl.getEmpDetailsTbl().getLastName();
				}
			//	userFullName = userProfilesTbl.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+userProfilesTbl.getEmpDetailsTbl().getFirstName()+" "+userProfilesTbl.getEmpDetailsTbl().getMiddleName()+" "+userProfilesTbl.getEmpDetailsTbl().getLastName();
			}
			if(userFullName != null)
				signOffUserTime = userFullName;
			if(SignOffTime != null)
				signOffUserTime = signOffUserTime+"#"+SignOffTime;
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return signOffUserTime;
	}	
	//End here

	//added by varshini
	
	public boolean getPreviousEndoSlotsWithSameDay(int activityArea,java.util.Date reqDate,String frmTime, String toTime,String patId){
		ArrayList list 			=	null;
		boolean flag			=	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(getDateFormat());
		try{
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select a.endoRequestId from EndoscopyRequestDetailsTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.reqDate)='"+sdf.format(reqDate)+"' and" +
					" a.status!='Cancel'  ");
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and a.patientDetailsTbl.patientId='"+patId+"'");
			}
			String sql	=	queryBuf.toString();
			list=(ArrayList)session.createQuery(sql).list();
			if(list!=null && list.size()>0){
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public String getTotalSalesAmtAndCountForCanteen() { //added by saipriya
		log.info("start  getTotalSalesAmtAndCountForCanteen Execution");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			Object obj[] = (Object[])session.createQuery("select sum(e.grandTotalAmt),sum(e.refundAmt),count(e.canteenMgmtHdrId) from CanteenMgmtHeaderTbl e where  e.paymentFlag=1 and e.isCancel=0 and (e.generatedDateTime) = '"+getCurrentServerDate1()+"' ").uniqueResult();
		
		Double grandTot=0.00;
			if(obj.length>=1 && obj[0]!=null){
				grandTot = Double.parseDouble(obj[0].toString());
			}
			if(obj.length>=2 && obj[1]!=null){
				grandTot = grandTot - Double.parseDouble(obj[1].toString());
			}
			if(obj.length>=3 && obj[2]!=null){
				desc = grandTot.toString()+","+obj[2].toString();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		log.info("Ending  getTotalSalesAmtAndCountForCanteen Execution");
		return desc;
	}
	public String getTotalDiscountAmtAndCountForCanteen() {
		log.info("start  getTotalDiscountAmtAndCountForCanteen Execution");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			Object obj[] = (Object[])session.createQuery("select sum(e.disAmt),count(e.canteenMgmtHdrId) from CanteenMgmtHeaderTbl e where  e.paymentFlag=1 and e.isDiscount=1 and e.isCancel=0 and (e.discountDateTime) = '"+getCurrentServerDate1()+"' ").uniqueResult();
			if(obj.length>=1 && obj[0]!=null){
				desc = obj[0].toString();
			}
			if(obj.length>=2 && obj[1]!=null){
				desc = desc+","+obj[1].toString();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		log.info("Ending  getTotalDiscountAmtAndCountForCanteen Execution");
		return desc;
	}
	public String getTotalRefundAmtAndCountForCanteen() {
		log.info("start  getTotalRefundAmtAndCountForCanteen Execution");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			Object obj[] = (Object[])session.createQuery("select sum(e.refundAmt),count(e.canteenMgmtHdrId) from CanteenMgmtHeaderTbl e where  e.isReturn=1  and (e.returnedDateTime) = '"+getCurrentServerDate1()+"' or e.isCancel=1 and  (e.cancelledDateTime) = '"+getCurrentServerDate1()+"' ").uniqueResult();
			if(obj.length>=1 && obj[0]!=null){
				desc = obj[0].toString();
			}
			if(obj.length>=2 && obj[1]!=null){
				desc = desc+","+obj[1].toString();
			}
			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		log.info("Ending  getTotalRefundAmtAndCountForCanteen Execution");
		return desc;
	}
	public String getTotalcreditAmtAndCountForCanteen() {
		log.info("start  getTotalcreditAmtAndCountForCanteen Execution");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			Object obj[] = (Object[])session.createQuery("select sum(e.grandTotalAmt),count(e.canteenMgmtHdrId) from CanteenMgmtHeaderTbl e where  e.paymentFlag=1 and e.payMode='credit' and custPayFlag=0 ").uniqueResult();
			if(obj.length>=1 && obj[0]!=null){
				desc = obj[0].toString();
			}
			if(obj.length>=2 && obj[1]!=null){
				desc = desc+","+obj[1].toString();
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}	
		log.info("Ending  getTotalcreditAmtAndCountForCanteen Execution");
		return desc;
	}

	// added for the Op Follow Up configuration 
	public Hashtable getEmployeeListForOPConfiguration(){
		Hashtable ht 				= 	new Hashtable();
		  List listOfIds                         =         new ArrayList();
          Session session                 =         HibernateUtil.getSessionFactory().openSession();
          try {
                  session.beginTransaction();
                  List<Object[]> empList        =         session.createQuery("select e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e  order by e.firstName asc").list();
                  String fullName = "";
                  for (Object[] bean : empList) {
                          
                          listOfIds.add(Integer.parseInt(bean[0].toString()));
                          
                          if(bean[1]!=null) {
                                  fullName = fullName+" "+bean[1].toString();
                          }
                          if(bean[2]!=null){
                                  fullName = fullName+" "+bean[2].toString();
                          }
                          if(bean[3]!=null){
                                  fullName = fullName+" "+bean[3].toString();
                          }
                          if(bean[4]!=null){
                                  fullName = fullName+" "+bean[4].toString();
                          }
                          
                          ht.put(Integer.parseInt(bean[0].toString()),fullName);
                          fullName = "";
                  }
                  ht.put("Ids", listOfIds);                
                  session.getTransaction().commit();
          } catch (Exception e) {
                  printStackTraceMessage(e);
                  log.error(e);
                  session.getTransaction().rollback();
          }finally{
                  if(session.isOpen()){session.clear();session.close();}
          }
          return ht;
  }

	public String getPatientClinicalImagesFilePath(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
	            .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("patientClinicalimages");
	}
	public Object getObjectWithTwoConditionsTen(String tblName,String columnName,String id,String columntwo ,String lId){
		Object obj					=	null;
		boolean firstClause 		= 	true;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			    firstClause 		= 	false;
			}
			if(columntwo !=null && !columntwo.equals("") && lId!=null){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+columntwo+"='"+lId+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(" and  c.nextAppointmentDate is not null");
			if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();	
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	public boolean getPreviousCathSlots(int activityArea,java.util.Date reqDate,String frmTime, String toTime,String patId){
		ArrayList list 			=	null;
		boolean flag			=	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf	=	new SimpleDateFormat(getDateFormat());
		try{
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select a.cathRequestId from CathLabRequestDetailsTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.reqDate)='"+sdf.format(reqDate)+"' and" +
					" a.status!='Cancel' and (('"+frmTime+"' between a.reqTime and a.estimatedTime) or ('"+toTime+"' between a.reqTime and a.estimatedTime) or (a.reqTime>='"+frmTime+"' and a.estimatedTime<='"+toTime+"')) ");
			
			/*StringBuffer queryBuf = new StringBuffer("from OtShedulingTbl a where a.masterActivityAreaTbl.activityAreaId="+activityArea+" and "+getDateFunction()+"(a.operationDate)='"+sdf.format(reqDate)+"' and " +
					"(('"+frmTime+"' between a.startTime and a.endTime) or ('"+toTime+"' between a.startTime and a.endTime) or (a.startTime>='"+frmTime+"' and a.endTime<='"+toTime+"')) and a.status='Booked' ");
			*/
			if(patId!=null && !patId.equals("")){
				queryBuf.append(" and a.patientDetailsTbl.patientId!='"+patId+"'");
			}
			String sql	=	queryBuf.toString();
			list=(ArrayList)session.createQuery(sql).list();
			if(list!=null && list.size()>0){
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public ArrayList tableDetailsWithTwoColumns(String tableName, String columName, String columValue, String columName1, String columValue1) {
		ArrayList list						  =	   null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			if(columName!=null && !columName.equalsIgnoreCase("") && columValue!=null && !columValue.equalsIgnoreCase("") && columName1!=null && !columName1.equalsIgnoreCase("") && columValue1!=null && !columValue1.equalsIgnoreCase("")){
				list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='"+columValue1+"'" ).list();
			}else {
					list 						  =    (ArrayList)session.createQuery("from "+tableName+" ").list();
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return list;		
	}	  
public Object getObjectWithOrderBy(String tblName,String columnName,String id,String orderByColumn){
		
		Object obj					=	null;
        Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
			if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
				queryBuf.append(" where c."+columnName+"='"+id+"'");
			}
			if(orderByColumn!=null && !orderByColumn.equals("")){
				queryBuf.append(" order by c."+orderByColumn+" desc");
			}
			if( id != null &&  !id.equals("")){
				String hqlQuery 		= 	queryBuf.toString();
				obj						=	new Object();
				obj 					= 	session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return obj;
	}
	//added by varshini
	public Long getEmployeeId(String column) {
		Long userId=0L;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			userId 	=	(Long)session.createQuery(" select e.empDetailsTbl.employeeId from UserProfilesTbl e where e.userName='"+column+"'").uniqueResult();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return userId;
	}
	
	//Added by Srikar for Active Allergen
	public Hashtable getMasterTableActiveIdsAndNameStr(String id,String desc,String tableName,String column_name,String criteria,String column_name1,Integer criteria1,String column_name2,String criteria2 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && !criteria.equals("")){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("") && criteria2!=null && !criteria2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+"="+criteria2+"");
				firstClause 		= 	false;
			}
			if(id.equals("vendorId") && desc.equals("vendorDesc") && tableName.equals("MasterVendorTbl") && column_name.equals("vendorFlag")) {
				queryBuf.append(" and c.vendorStatus='1' ");
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+" asc");
			}
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]),String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	// added by anil kumar
	public String getPatientReferalDoctorPath(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
	            .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("patientClinicalReferalDoctor");
	}
	// added by anilkumar 
	public Object getObjectWithThreeConditionsUniqueResult(String tblName, String columnName, String id, String columntwo, String lId, String columnthree, String thirdId) {
	    Object obj = null;
	    boolean firstClause = true;
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    
	    try {
	        session.beginTransaction();
	        StringBuffer queryBuf = new StringBuffer(" from " + tblName + " c");

	        if (columnName != null && !columnName.isEmpty() && id != null && !id.isEmpty()) {
	            queryBuf.append(" where c." + columnName + "='" + id + "'");
	            firstClause = false;
	        }
	        if (columntwo != null && !columntwo.isEmpty() && columntwo.equals("ANCNOTE")) {
	            queryBuf.append(" order by ancNoteItemId desc ");
	            firstClause = false;
	        } else if (columntwo != null && !columntwo.isEmpty() && lId != null) {
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" c." + columntwo + "='" + lId + "'");
	            firstClause = false;
	        }
	        if (columnthree != null && !columnthree.isEmpty() && thirdId != null && !thirdId.isEmpty()) {
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" c." + columnthree + "='" + thirdId + "'");
	            firstClause = false;
	        }

	        if ((id != null && !id.isEmpty()) || (lId != null && !lId.isEmpty()) || (thirdId != null && !thirdId.isEmpty())) {
	            String hqlQuery = queryBuf.toString();
	            obj = session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
	        }
	        
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return obj;
	}
	// added by anilkumar 
	public List getObjectWithThreeConditionsUniqueResult1(String tblName, String columnName, String id,String columnTwo, String lId, String columnThree, String thirdId) {

		List resultList = new ArrayList();
		boolean firstClause = true;
		Session session = HibernateUtil.getSessionFactory().openSession();

		try {
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(" from " + tblName + " c");

			if (columnName != null && !columnName.isEmpty() && id != null && !id.isEmpty()) {
				queryBuf.append(" where c." + columnName + "='" + id + "'");
				firstClause = false;
			}
			if (columnTwo != null && !columnTwo.isEmpty() && columnTwo.equals("ANCNOTE")) {
				queryBuf.append(" order by ancNoteItemId desc ");
				firstClause = false;
			} else if (columnTwo != null && !columnTwo.isEmpty() && lId != null) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c." + columnTwo + "='" + lId + "'");
				firstClause = false;
			}
			if (columnThree != null && !columnThree.isEmpty() && thirdId != null && !thirdId.isEmpty()) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c." + columnThree + "='" + thirdId + "'");
				firstClause = false;
			}

			if ((id != null && !id.isEmpty()) || (lId != null && !lId.isEmpty())
					|| (thirdId != null && !thirdId.isEmpty())) {
				String hqlQuery = queryBuf.toString();
				resultList = session.createQuery(hqlQuery).list(); // Fetches a list instead of a single object
			}

			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return resultList;
	}

//added by varshini
	public Hashtable getRadMasterTableIdsAndNamesForGroupByForMedical(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,String criteria1,String condition,String column_name2 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=""){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+" in('"+criteria1+"','Active')");//Ashok
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+" like 'SPE%'");
				firstClause 		= 	false;
			}
			if(condition!=null && !condition.equals("")){
				queryBuf.append(" group by c."+condition+",c."+id+",c."+desc+"");
			}
			String hqlQuery 		= 	queryBuf.toString();
			
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	// added By anilkumar 
	public ArrayList getPriceForDoctorServiceMedicalDiscipline(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj,Integer medicalDispId,Integer docDeptId,String patCatogory){
		log.info("-----: getPriceForDoctorServiceMedicalDiscipline Method :-----");
		String	value			=	 "";
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		MasterDepartmentTbl md = null;
		Date 	d				=	new Date(System.currentTimeMillis());
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		boolean isDisciplineAndEmployeeBased= false;
		boolean isDisciplineBased= false;
		boolean isEmployeeBased= false;
		if(medicalDispId!=0 && doctorId!=null && !doctorId.equals("")  ) {
			isDisciplineAndEmployeeBased= true;
		}
		if(doctorId!=null && !doctorId.equals("")) {
			isEmployeeBased =true;
		}
		if(medicalDispId!=0 ) {
			isDisciplineBased=true;
		}
		try{
			session.beginTransaction();
			log.info("----custActGroup--"+custActGroup+"--customerId--"+customerId+"--payerTarrif--"+payerTarrif+"---rateType--"+rateType+"--doctorId--"+doctorId);
			// Changed by Anil Kumar .S for the doctor and medical discipline as well.
			if(isDisciplineAndEmployeeBased ){ 
				if(medicalDispId!=0 && doctorId!=null && !doctorId.equals("") ) { 
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'  AND (c.validTo IS NULL OR c.validTo >= '" + getCurrentServerDate() + "')  and c.empDetailsTbl.employeeId='"+doctorId+"'  and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
				 } if(medicalDispId!=0 && list.size()==0) {
					List queryResult = session.createQuery(
						    "FROM MsServicePackRateTbl c " +
						    "WHERE (" + getDateFunction() + "(c.validFrom) <= '" + getCurrentServerDate() + "') " +
						    "AND (c.validTo IS NULL OR c.validTo = '" + getCurrentServerDate() + "') " +
						    "AND c.empDetailsTbl.employeeId IS NULL " +
						    "AND c.msCustomerSpTbl.customerSpCode = '" + payerTarrif + "' " +
						    "AND c.masterRateTypeTbl.rateTypeId = " + rateType + " " +
						    "AND c.msMatServiceHeaderSpTbl.materialServiceSpId = 'DROP000021' " +
						    "AND c.medicalDisciplineId.medicalDisciplineId = " + medicalDispId
						).list();

						list.addAll(queryResult);
					}
				if(list!=null && list.size()>0 ){
					filterlist	=	list;
				}
				log.info("------1-------------------"+list.size());
				if(list.size()==0){
					if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						log.info("----------in CGHS List----------");
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list(); //and c.empDetailsTbl.employeeId='"+doctorId+"'
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							log.info("----------in CGHS sub----------"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode());
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'  and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER 
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'  and c.msCustomerSpTbl.customerSpCode='0110000006' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							log.info("------1---1----------------"+list.size());
							if(list!=null && list.size()>0){ 
							}else if(list.size()==0){
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'  and c.empDetailsTbl.employeeId='"+doctorId+"'  and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}if(list.size()==0) {
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'   and c.msCustomerSpTbl.customerSpCode='"+customerId+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("------1--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate) 
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"'  and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							log.info("------2--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"'  and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							}
							filterlist	=	list;
							log.info("------2--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){//	Self  and c.empDetailsTbl.employeeId='"+doctorId+"'
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
								log.info("------3--1----------------"+list.size());
							}else{  //
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"'  and c.msCustomerSpTbl.customerSpCode='0110000006' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("----3----2----------------"+list.size());
						}
					}
				}
				if(list.size()==0){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
					log.info("-----4--4----------------"+list.size());
					if(list!=null && list.size()>0){
						filterlist	=	list;
					} 
					if(list.size()==0){
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							log.info("------4--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("-----4--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							log.info("------5--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
							list    =   (ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							}
							filterlist	=	list;
							log.info("------5--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){	//Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
								log.info("------6--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("------6--2----------------"+list.size());
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					//fianlList	=	new ArrayList();
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price=0.0;
						if(patCatogory.equalsIgnoreCase("Others")){
						if(medicalDispId!=0){
							 price	=	type.getCharge();
						}else{
							price=0.0;
							type.setCharge(price);
						}
						}else{
							price=0.0;
							type.setCharge(price);
						}
						md=new MasterDepartmentTbl();
						md.setDeptId(docDeptId);
						
						String deptCode="",deptDesc="";
						MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl","deptId","",docDeptId,0l);
						if(mdt!=null){
							 deptCode=mdt.getDepartmentCode();
							 deptDesc=mdt.getDepartmentDesc();
						}
						md.setDepartmentCode(deptCode);
						md.setDepartmentDesc(deptDesc);
						type.setMasterDepartmentTbl(md);
						log.info("^^^^^^Main price^^^^^^^^--"+price);
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							log.info("------------------------"+type.getValidTo().after(d));
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								log.info("----------value--------"+value);
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										log.info("^^^^^^^^^^^^^^^==="+price);
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										log.info("--------------after Incr----"+price);
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}else if (type.getValidTo()==null) {
							//Modified by anil
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							log.info("------else----value--------"+value);
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									log.info("^^^^^^^else^^^^^^^^==="+price);
								}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
									//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									log.info("--------else------after Incr----"+price);
								}
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							if(interPatCat>0){//increament for international patients 
								price	=	price*((100+interPatCat)/100);
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
							
			}else{
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				log.info("------1-------------------"+list.size());
				if(list.size()==0){
					if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						log.info("----------in CGHS List----------");
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							log.info("----------in CGHS sub----------"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode());
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							log.info("------1---1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("------1--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							log.info("------2--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							log.info("------2--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){//	Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								log.info("------3--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("----3----2----------------"+list.size());
						}
					}
				}
				if(list.size()==0){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
					log.info("-----4--4----------------"+list.size());
					if(list!=null && list.size()>0){
						filterlist	=	list;
					} 
					if(list.size()==0){
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							log.info("------4--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("-----4--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							log.info("------5--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
							list    =   (ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							log.info("------5--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){	//Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								log.info("------6--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("------6--2----------------"+list.size());
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					//fianlList	=	new ArrayList();
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price=0.0;
						if(patCatogory.equalsIgnoreCase("Others")){
							type.setCharge(price);
						}else{
							type.setCharge(price);
						}
						md=new MasterDepartmentTbl();
						md.setDeptId(docDeptId);
						
						String deptCode="",deptDesc="";
						MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl","deptId","",docDeptId,0l);
						if(mdt!=null){
							 deptCode=mdt.getDepartmentCode();
							 deptDesc=mdt.getDepartmentDesc();
						}
						md.setDepartmentCode(deptCode);
						md.setDepartmentDesc(deptDesc);
						type.setMasterDepartmentTbl(md);
						log.info("^^^^^^Main price^^^^^^^^--"+price);
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							log.info("------------------------"+type.getValidTo().after(d));
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								log.info("----------value--------"+value);
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										log.info("^^^^^^^^^^^^^^^==="+price);
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										log.info("--------------after Incr----"+price);
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}else if (type.getValidTo()==null) {
							//Modified by anil
							//From base tarrif to price picking payer
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							log.info("------else----value--------"+value);
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									log.info("^^^^^^^else^^^^^^^^==="+price);
								}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
									//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									log.info("--------else------after Incr----"+price);
								}
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							if(interPatCat>0){//increament for international patients 
								price	=	price*((100+interPatCat)/100);
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
							
			
			}
				
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fianlList;
	}
	// added by anilkumr for the cross referal.
	public ArrayList getPriceForCrossReferal(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj,Integer medicalDispId,Integer docDeptId,String patCatogory){
		log.info("-----: getPriceForDoctorServiceMedicalDiscipline Method :-----");
		String	value			=	 "";
		ArrayList list			=	new ArrayList();
		ArrayList<MsServicePackRateTbl> filterlist	=	new ArrayList();
		ArrayList<MsServicePackRateTbl> fianlList	=	new ArrayList();
		MasterDepartmentTbl md = null;
		Date 	d				=	new Date(System.currentTimeMillis());
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(d);
		int hours = calendar.get(Calendar.HOUR_OF_DAY);
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			log.info("----custActGroup--"+custActGroup+"--customerId--"+customerId+"--payerTarrif--"+payerTarrif+"---rateType--"+rateType+"--doctorId--"+doctorId);
			//log.info("-----------interPatCat-----------getPriceForDoctorService----------------"+interPatCat);
			
			if(medicalDispId!=0 && doctorId!=null && !doctorId.equals("")){
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				log.info("------1-------------------"+list.size());
				if(list.size()==0){
					if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						log.info("----------in CGHS List----------");
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							log.info("----------in CGHS sub----------"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode());
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							log.info("------1---1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("------1--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							log.info("------2--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							}
							filterlist	=	list;
							log.info("------2--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){//	Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
								log.info("------3--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("----3----2----------------"+list.size());
						}
					}
				}
				if(list.size()==0){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();
					log.info("-----4--4----------------"+list.size());
					if(list!=null && list.size()>0){
						filterlist	=	list;
					} 
					if(list.size()==0){
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							log.info("------4--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("-----4--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							log.info("------5--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
							list    =   (ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
							}
							filterlist	=	list;
							log.info("------5--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){	//Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//Self
								log.info("------6--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021' and c.medicalDisciplineId.medicalDisciplineId="+medicalDispId+" " ).list();//corporate
							}
							filterlist	=	list;
							log.info("------6--2----------------"+list.size());
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					//fianlList	=	new ArrayList();
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price=0.0;
						if(patCatogory.equalsIgnoreCase("Others")){
						if(medicalDispId!=0){
							 price	=	type.getCharge();
						}else{
							price=0.0;
							type.setCharge(price);
						}
						}else{
							price=0.0;
							type.setCharge(price);
						}
						md=new MasterDepartmentTbl();
						md.setDeptId(docDeptId);
						
						String deptCode="",deptDesc="";
						MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl","deptId","",docDeptId,0l);
						if(mdt!=null){
							 deptCode=mdt.getDepartmentCode();
							 deptDesc=mdt.getDepartmentDesc();
						}
						md.setDepartmentCode(deptCode);
						md.setDepartmentDesc(deptDesc);
						type.setMasterDepartmentTbl(md);
						log.info("^^^^^^Main price^^^^^^^^--"+price);
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							log.info("------------------------"+type.getValidTo().after(d));
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								log.info("----------value--------"+value);
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										log.info("^^^^^^^^^^^^^^^==="+price);
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										log.info("--------------after Incr----"+price);
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}else if (type.getValidTo()==null) {
							//Modified by anil
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							log.info("------else----value--------"+value);
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									log.info("^^^^^^^else^^^^^^^^==="+price);
								}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
									//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									log.info("--------else------after Incr----"+price);
								}
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							if(interPatCat>0){//increament for international patients 
								price	=	price*((100+interPatCat)/100);
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
							
			}else{
				list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
				if(list!=null && list.size()>0){
					filterlist	=	list;
				}
				log.info("------1-------------------"+list.size());
				if(list.size()==0){
					if(custObj!=null && custObj.getPayerCode()!=null && custObj.getPayerCode().equalsIgnoreCase("CGHS")){
						log.info("----------in CGHS List----------");
						List<PayerRankAssignmentTbl> cghsRankList	=	session.createQuery("from PayerRankAssignmentTbl p where p.msCustomerSpTblByMainCustomerSpCode.customerSpCode='"+custObj.getCustomerSpCode()+"' order by rank").list();
						for(PayerRankAssignmentTbl cghs:cghsRankList){
							log.info("----------in CGHS sub----------"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode());
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='"+cghs.getMsCustomerSpTblBySubCustomerSpCode().getCustomerSpCode()+"'  and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
							if(list!=null && list.size()>0){
								filterlist	=	list;
								break;
							}
						}
					}else{
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							log.info("------1---1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("------1--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							log.info("------2--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							log.info("------2--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){//	Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								log.info("------3--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId='"+doctorId+"' and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("----3----2----------------"+list.size());
						}
					}
				}
				if(list.size()==0){
					list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='"+payerTarrif+"' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();
					log.info("-----4--4----------------"+list.size());
					if(list!=null && list.size()>0){
						filterlist	=	list;
					} 
					if(list.size()==0){
						if("Z004".equals(custActGroup)){ //PAYER
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							log.info("------4--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("-----4--2----------------"+list.size());
						}
						if("Z003".equals(custActGroup)){ //TPA(Corporate)
							list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							log.info("------5--1----------------"+list.size());
							if(list!=null && list.size()>0){
							}else{
							list    =   (ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
							}
							filterlist	=	list;
							log.info("------5--2----------------"+list.size());
						}
						if("Z010".equals(custActGroup)){ //Rate
							if(customerId.equalsIgnoreCase("0110000006")){	//Self
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000007' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//Self
								log.info("------6--1----------------"+list.size());
							}else{
								list 	=	(ArrayList)session.createQuery("from MsServicePackRateTbl c where "+getDateFunction()+"(c.validFrom)<='"+getCurrentServerDate()+"' and c.empDetailsTbl.employeeId is null and c.msCustomerSpTbl.customerSpCode='0110000006' and c.masterRateTypeTbl.rateTypeId="+rateType+" and c.msMatServiceHeaderSpTbl.materialServiceSpId='DROP000021'" ).list();//corporate
							}
							filterlist	=	list;
							log.info("------6--2----------------"+list.size());
						}
					}
				}
				session.getTransaction().commit();
				if(filterlist!=null && filterlist.size()>0){
					//fianlList	=	new ArrayList();
					Iterator itr	=	filterlist.iterator();
					while (itr.hasNext()) {
						MsServicePackRateTbl type = (MsServicePackRateTbl) itr.next();
						Double price=0.0;
						if(patCatogory.equalsIgnoreCase("Others")){
							type.setCharge(price);
						}else{
							type.setCharge(price);
						}
						md=new MasterDepartmentTbl();
						md.setDeptId(docDeptId);
						
						String deptCode="",deptDesc="";
						MasterDepartmentTbl mdt=(MasterDepartmentTbl)util.getObject("MasterDepartmentTbl","deptId","",docDeptId,0l);
						if(mdt!=null){
							 deptCode=mdt.getDepartmentCode();
							 deptDesc=mdt.getDepartmentDesc();
						}
						md.setDepartmentCode(deptCode);
						md.setDepartmentDesc(deptDesc);
						type.setMasterDepartmentTbl(md);
						log.info("^^^^^^Main price^^^^^^^^--"+price);
						if(type.getValidTo()!=null && (type.getValidTo().after(d) || sdf.format(type.getValidTo()).equals(getCurrentServerDate()))){
							log.info("------------------------"+type.getValidTo().after(d));
							if(type.getMsMatServiceHeaderSpTbl()!=null && type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null ){
								//Modified by anil
								value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
								log.info("----------value--------"+value);
								if(value!=null &&  !value.equals("")){
									String[] incDis		=	value.split("@");
									if(incDis[0]!=null &&  !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
										price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
										log.info("^^^^^^^^^^^^^^^==="+price);
									}if(incDis[1]!=null && !incDis[1].equals("") && Double.parseDouble(incDis[1])>0){//Increment
										price	=	price*((100+Double.parseDouble(incDis[1]))/100);
										log.info("--------------after Incr----"+price);
									}
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								if(interPatCat>0){//increament for international patients 
									price	=	price*((100+interPatCat)/100);
									type.setCharge(Math.round(price*100.00)/100.00);
								}
								//for emg 50% increment on timebase 
								if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
									price	=	price*(1.5);
									type.setCharge(Math.round(price*100.00)/100.00);
									fianlList.add(type);
								}else{
									fianlList.add(type);
								}
							}
						}else if (type.getValidTo()==null) {
							//Modified by anil
							//From base tarrif to price picking payer
							value		=	getPriceForServicesIncrement(custActGroup, type.getMsCustomerSpTbl().getCustomerSpCode(), type.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode(),rateType);
							log.info("------else----value--------"+value);
							if(value!=null &&  !value.equals("")){
								String[] incDis		=	value.split("@");
								if(incDis[0]!=null && !incDis[0].equals("") && Double.parseDouble(incDis[0])>0){//Discount
									price	=	price*((100-Double.parseDouble(incDis[0]))/100);	
									log.info("^^^^^^^else^^^^^^^^==="+price);
								}if(incDis[1]!=null && !incDis[1].equals("")  && Double.parseDouble(incDis[1])>0){//Increment
									//price	=	price+(price*(Integer.parseInt(incDis[1])/100));
									price	=	price*((100+Double.parseDouble(incDis[1]))/100);
									log.info("--------else------after Incr----"+price);
								}
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							if(interPatCat>0){//increament for international patients 
								price	=	price*((100+interPatCat)/100);
								type.setCharge(Math.round(price*100.00)/100.00);
							}
							//for emg 50% increment on timebase 
							if(type!=null && type.getMasterRateTypeTbl()!=null && type.getMasterRateTypeTbl().getEpisodeType()!=null && type.getMasterRateTypeTbl().getEpisodeType().equals("emg") && (hours>19 || hours<8)){
								price	=	price*(1.5);
								type.setCharge(Math.round(price*100.00)/100.00);
								fianlList.add(type);
							}else{
								fianlList.add(type);
							}
						}
					}
				}
							
			
			}
				
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return fianlList;
	}
	public String getCurrentRunningNumberForEpisodeRegistration(int transactionId,int year,int serviceEntity) {
        String nextNumber = null;
         Session session = (Session)HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
             Object[] nrange = (Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId=" + serviceEntity + " and year=" + year + " and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId=" + transactionId + ")").uniqueResult();
            session.getTransaction().commit();
            if (nrange != null) {
                if (String.valueOf(nrange[0]).equals("1000000000")) {
                    nextNumber = nrange[1].toString() + nrange[2].toString();
                }
                else if (Long.parseLong(nrange[0].toString()) < Long.parseLong(nrange[3].toString())) {
                    nextNumber = nrange[1].toString() + String.valueOf(Long.parseLong(nrange[0].toString()));
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            this.log.error((Object)e);
            session.getTransaction().rollback();
        }
        finally {
            if (session.isOpen()) {
                session.close();
            }
        }
        return nextNumber;
    }


	public Hashtable getMasterTableIdsAndNamess(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+",c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"="+criteria+"");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"="+criteria1+"");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getEmployeeIdsAndFullNames(){
		log.info("----------: getEmployeeIdsAndFullName method :----------");
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List<EmpDetailsTbl> empList	= 	session.createQuery("from EmpDetailsTbl e order by e.firstName asc").list();			
			for (EmpDetailsTbl bean : empList) {
				listOfIds.add(bean.getEmployeeId().intValue());
				String fullName = "";
				if(bean.getMasterTitleTbl()!=null && bean.getMasterTitleTbl().getTitleDesc()!=null){
					fullName = fullName+" "+bean.getMasterTitleTbl().getTitleDesc();
				}
				if(bean.getFirstName()!=null){
					fullName = fullName+" "+bean.getFirstName();
				}
				if(bean.getMiddleName()!=null){
					fullName = fullName+" "+bean.getMiddleName();
				}
				if(bean.getLastName()!=null){
					fullName = fullName+" "+bean.getLastName();
				}
				ht.put(bean.getEmployeeId().intValue(),fullName);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getMasterTableIdsAndNamesForDeptAndMedDescId(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1, String column_name2,String criteria2,String column_name3) {
        System.out.println("-------getMasterTableIdsAndNamesForDeptAndMedDescId in utility dao ---------");
        boolean firstClause = true;
        Hashtable ht = new Hashtable();
        ArrayList listOfIds = new ArrayList();
       // Session session = null;
        try {
        	Session session  	=	HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();
            StringBuffer queryBuf = new StringBuffer("select c." + id + ",c." + desc + " from " + tableName + " c");
            if (column_name != null && !column_name.equals("") && criteria != null && criteria != 0) {
                queryBuf.append(" where c." + column_name + "=" + criteria + "");
                firstClause = false;
            }
            if (column_name1 != null && !column_name1.equals("") && criteria1 != null && criteria1 != 0) {
                queryBuf.append(firstClause ? " where " : " and ");
                queryBuf.append(" c." + column_name1 + "=" + criteria1 + "");
                firstClause = false;
            }
            if (column_name2 != null && !column_name2.equals("") && criteria2 != null && !criteria2.equals("")) {
                queryBuf.append(firstClause ? " where " : " and ");
            //    queryBuf.append(" c." + column_name2 + "='" + criteria2 + "'");
                queryBuf.append(" c."+column_name2+" in('"+criteria2+"','Active')");//Ashok
                firstClause = false;
            }
            if (column_name3 != null && !column_name3.equals("")) {
                queryBuf.append(firstClause ? " where " : " and ");
                queryBuf.append(" c." + column_name3 + " in ('1086','1087')");
                firstClause = false;
            }
            queryBuf.append(" group by c." + id + ",c." + desc +" ");
            queryBuf.append("  order by c." + desc + " asc");
            String hqlQuery = queryBuf.toString();
            //System.out.println("gggggggggggggggg"+hqlQuery);
             Query queryobj = session.createQuery(hqlQuery);
             Iterator it = queryobj.iterate();
            while (it.hasNext()) {
                 Object[] bean = (Object[]) it.next();
                listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
                ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
            }
            ht.put("Ids", listOfIds);
            session.getTransaction().commit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return ht;
    }
	public Hashtable getEmployeeIdsAndFullNameActive(){
		Hashtable ht 				= 	new Hashtable();
		  List listOfIds                         =         new ArrayList();
          Session session                 =         HibernateUtil.getSessionFactory().openSession();
          try {
                  session.beginTransaction();
                  List<Object[]> empList        =         session.createQuery("select e.employeeId,e.masterTitleTbl.titleDesc,e.firstName,e.middleName,e.lastName from EmpDetailsTbl e  where employementStatus='active' order by e.firstName asc").list();
                  String fullName = "";
                  for (Object[] bean : empList) {
                          
                          listOfIds.add(Integer.parseInt(bean[0].toString()));
                          
                          if(bean[1]!=null) {
                                  fullName = fullName+" "+bean[1].toString();
                          }
                          if(bean[2]!=null){
                                  fullName = fullName+" "+bean[2].toString();
                          }
                          if(bean[3]!=null){
                                  fullName = fullName+" "+bean[3].toString();
                          }
                          if(bean[4]!=null){
                                  fullName = fullName+" "+bean[4].toString();
                          }
                          
                          ht.put(Integer.parseInt(bean[0].toString()),fullName);
                          fullName = "";
                  }
                  ht.put("Ids", listOfIds);                
                  session.getTransaction().commit();
          } catch (Exception e) {
                  printStackTraceMessage(e);
                  log.error(e);
                  session.getTransaction().rollback();
          }finally{
                  if(session.isOpen()){session.clear();session.close();}
          }
          return ht;
  }
	public boolean updateCurrentRunningNumberEpisodeOped(int transactionId, int year, int serviceEntity, String currentNumber) {
		////System.out.println("-------------update---------currentNumber----------"+currentNumber);
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			String currentRunNo=currentNumber.substring(4);
			int curVal=Integer.parseInt(currentRunNo);
			////System.out.println("--------currentRunNo------------------"+currentRunNo);
			session.beginTransaction();
			curVal=1+curVal;
			Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+curVal+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}
	
	//sohaib
	public String getDescFromId2(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			desc							=	(String) session.createQuery("select c."+columnDesc+" from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();	
			session.getTransaction().commit();
		}catch (Exception e) {	
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}		
		return desc;
	}
	public Hashtable getDepartmentFromEmployeeConsultant( ){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			List<Object[]> empList	=	session.createQuery("select e.employeeId,"
					+ "e.masterDepartmentTblByDeptId.deptId,e.masterDepartmentTblByDeptId.departmentDesc,"
					+ "e.emergencyNo,e.firstName,e.middleName,e.lastName,e.qualification,"
					+ "e.masterTitleTbl.titleDesc,"
					+ "e.empRegNum from EmpDetailsTbl e where e.masterEmpTypeTbl.empTypeId in ('1106','1086','1087') ").list();
			for (Object[] object : empList) {
				String fullName	 	= "";
				String  mobileNo	 ="";
				 String departmentDesc = "";
				 String firstName      = "";
				 String middleName     = "";
				 String  lastName      = "";
				 String  qualification = "";
				 String   titleDesc    = "";
				 String empregNo=	"";
				
				if(object.length>=2 && object[2]!=null){
					departmentDesc = departmentDesc+""+object[2].toString();
				}
				if(object.length>=3 && object[3]!=null){
					mobileNo = mobileNo+""+object[3].toString();
				}
				if(object.length>=4 && object[4]!=null){
					firstName = object[4].toString();
				}
				if(object.length>=5 && object[5]!=null){
					middleName = firstName+" "+object[5].toString();
				}
				if(object.length>=6 && object[6]!=null){
					lastName = middleName+"-"+object[6].toString();
				}
				if(object.length>=7 && object[7]!=null){
					qualification = qualification+""+object[7].toString();
				}
				if(object.length>=8 && object[8]!=null){
					titleDesc = titleDesc+""+object[8].toString();
				}
				if(object.length>=9 && object[9]!=null){
					empregNo =object[9].toString();
				}
				fullName=titleDesc+"."+lastName+"-"+mobileNo+"-"+departmentDesc+"-"+qualification+"-"+empregNo;
				listOfIds.add(String.valueOf(object[0]));
				ht.put(Integer.parseInt(String.valueOf(object[0])), fullName);
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	public Hashtable getMasterTableIdsAndNamesForThreeIntegers(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,Integer criteria1,String column_name2,Integer criteria2){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c."+id+", c."+desc+" from "+tableName+" c");
			if(column_name!=null && !column_name.equals("") && criteria != null && criteria !=0){
				queryBuf.append(" where c."+column_name+"='"+criteria+"'");
			    firstClause 		= 	false;
			}
			if(column_name1 !=null && !column_name1.equals("") && criteria1!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name1+"='"+criteria1+"'");
				firstClause 		= 	false;
			}
			if(column_name2 !=null && !column_name2.equals("") && criteria2!=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" c."+column_name2+"='"+criteria2+"'");
				firstClause 		= 	false;
			}
			if(desc !=null && !desc.equals("")){
				queryBuf.append(" order by c."+desc+"  asc");  
			}	
			String hqlQuery 		= 	queryBuf.toString();
		
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	//varshini
public ArrayList deptwiseDoctorListBasedOnMedicalDescipline(Integer deptId,Integer medicalDesId) {
		
		ArrayList list 	=	null;	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			StringBuffer queryBuf  	= 	new StringBuffer("from EmpDetailsTbl e where  e.masterEmpTypeTbl.empTypeId in (1086,1106)");
			if(deptId!=null && deptId!=0){
				queryBuf.append(" and e.masterDepartmentTblByDeptId.deptId="+deptId+" and e.masterMedicalDisciplineTbl.medicalDisciplineId="+medicalDesId+" and e.employementStatus='active'");
			}
			String hqlQuery 		= 	queryBuf.toString();
			list 	=	(ArrayList)session.createQuery(hqlQuery).list();
			
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
public Hashtable getLabAmendmentReasonList(){
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("select amdmntResCode,amdmntReason from LabAmdmntResTbl  ");
		String hqlQuery 		= 	queryBuf.toString();
		Query queryobj 			= 	session.createQuery(hqlQuery);			
		Iterator it				=	queryobj.iterate();
		while (it.hasNext()){
			Object[] bean		=	(Object[])it.next();
			listOfIds.add(String.valueOf(bean[0]));
			ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
		}
		ht.put("Ids", listOfIds);
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){session.clear();session.close();}
	}
	return ht;
}
public List getObjectListWithThreeConditions(String tblName,String columnName,String id,String columntwo ,String lId,String columnthree ,String llId,String columnfour,String fourVal){
	//Object obj					=	new Object();
	List obj					=	null;
	boolean firstClause 		= 	true;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer(" from "+tblName+" c");
		if(columnName!=null && !columnName.equals("") && id != null &&  !id.equals("")){
			queryBuf.append(" where c."+columnName+"='"+id+"'");
		    firstClause 		= 	false;
		}
		if(columntwo !=null && !columntwo.equals("") && lId!=null){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columntwo+"='"+lId+"'");
			firstClause 		= 	false;
		}
		if(columnthree !=null && !columnthree.equals("") && llId!=null){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columnthree+"='"+llId+"'");
			firstClause 		= 	false;
		}
		if(columnfour !=null && !columnfour.equals("") && llId!=null){
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" c."+columnfour+"='"+fourVal+"'");
			firstClause 		= 	false;
		}
		if((id != null &&  !id.equals("")) || (lId != null &&  !lId.equals("")) ){
			String hqlQuery 		= 	queryBuf.toString();
			obj						=	new ArrayList();
			obj 					= 	session.createQuery(hqlQuery).list();	
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return obj;
}
public ArrayList getChangeHistoryCOA(String id,String tableName){
	ArrayList list						=	null;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try{
		String qry="";
			qry						=	"from AuditLogTbl a where a.primarykeyValue in ("+id.replace("[", "").replace("]", ")")+"";
			if(tableName!=null && !tableName.equals("")){
				qry							=	qry+" and tablename='"+tableName+"'";
			}
		session.beginTransaction();
		
		list							=	(ArrayList)session.createQuery(qry).list();	
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}

public Hashtable getMasterTableIdsAndNameAndInFunWithmedicalDiscipline( String id,String desc,  String tableName,String column_name,String criteria, String column_name1,int criteria1,String column_name2,int criteria2,String status){
	    boolean firstClause = true;
	    Hashtable ht = new Hashtable();
	    ArrayList listOfIds = new ArrayList();
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    try {
	        session.beginTransaction();
	        StringBuffer queryBuf = null;

	        if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
	            queryBuf = new StringBuffer("select c." + id + ",c.masterTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from " + tableName + " c");
	        } else {
	            queryBuf = new StringBuffer("select c." + id + ",c." + desc + " from " + tableName + " c");
	        }

	        if(column_name != null && !column_name.equals("") && criteria != null && !criteria.equals("")){
	            queryBuf.append(" where c." + column_name + " in (" + criteria + ")");
	            firstClause = false;
	        }

	        if(column_name1 != null && !column_name1.equals("") && criteria1 != 0){
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" c." + column_name1 + " = " + criteria1);
	            firstClause = false;
	        }

	        if(status != null && !status.equals("")){
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" (c." + status + " = 'Active' OR c." + status + " = 'active') ");
	            firstClause = false;
	        }

	        //  medicalDiscipline
	        if(column_name2 != null && !column_name2.equals("") && criteria2 != 0){
	            queryBuf.append(firstClause ? " where " : " and ");
	            queryBuf.append(" c." + column_name2 + " = " + criteria2);
	            firstClause = false;
	        }

	        if(desc != null && !desc.equals("")){
	            queryBuf.append(" order by c." + desc + " asc");
	        }

	        String hqlQuery = queryBuf.toString();
	        Query queryobj = session.createQuery(hqlQuery);
	        Iterator it = queryobj.iterate();

	        if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmpDetailsTbl")){
	            String fullName = "";
	            while (it.hasNext()){
	                Object[] bean = (Object[])it.next();
	                listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
	                fullName = "";
	                if(bean.length >= 2 && bean[1] != null){
	                    fullName = bean[1].toString();
	                }
	                if(bean.length >= 3 && bean[2] != null){
	                    fullName += " " + bean[2].toString();
	                }
	                if(bean.length >= 4 && bean[3] != null){
	                    fullName += " " + bean[3].toString();
	                }
	                if(bean.length >= 5 && bean[4] != null){
	                    fullName += " " + bean[4].toString();
	                }
	                ht.put(Integer.parseInt(String.valueOf(bean[0])), fullName);
	            }
	        } else {
	            while (it.hasNext()){
	                Object[] bean = (Object[])it.next();
	                listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
	                ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
	            }
	        }

	        ht.put("Ids", listOfIds);
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if(session.isOpen()){ session.close(); }
	    }
	    return ht;
	}

}
