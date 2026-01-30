package com.cgsl.neura.hrutility;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
/*
 * author rajababu
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class HrUtilityDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(HrUtilityDAO.class);
	private static HrUtilityDAO dao = null;
	java.util.Date resultdate 		=	new java.util.Date(System.currentTimeMillis());
	SimpleDateFormat sdf1			=	new SimpleDateFormat("yyyy-MM-dd");
	public static HrUtilityDAO getInstance() {
		if (dao == null) {
			dao = new HrUtilityDAO();
		}
		return dao;
	}
	public void printStackTraceMessage(Exception e){
		e.printStackTrace();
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
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmployeeProfDetailsTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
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
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmployeeProfDetailsTbl")){
				queryBuf.append(" group by c."+id+",c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName");
				queryBuf.append("  order by c."+desc+" asc");
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				String fullName = "";
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(bean[0].toString());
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
					ht.put(bean[0], fullName);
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
					listOfIds.add(bean[0]);
					ht.put(bean[0], String.valueOf(bean[1]));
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
     * @param questionId - questionId id.
     * @return String security describe .
     */
	public String getDescFromId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc!=null && !columnDesc.equals("") && tableName!=null && !tableName.equals("") && id!=null && !id.equals("") && criteriaId>0){
				if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmployeeProfDetailsTbl"))){
					Object obj[] = (Object[])session.createQuery("select c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"="+criteriaId+"").uniqueResult();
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
	public String getEmpDescFromEmpId(String id,String columnDesc,String tableName,String criteriaId) {		
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String desc         				=   "";
		try {
			session.beginTransaction();
			if(columnDesc!=null && !columnDesc.equals("") && tableName!=null && !tableName.equals("") && id!=null && !id.equals("") && !criteriaId.equals("")){
				if(columnDesc.equalsIgnoreCase("firstName") && (tableName.equalsIgnoreCase("EmployeeProfDetailsTbl"))){
					Object obj[] = (Object[])session.createQuery("select c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from  "+tableName+" c where c."+id+"='"+criteriaId+"'").uniqueResult();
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

	
	public String getDateFormat(){
		Properties imgProperty  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
			imgProperty.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);
		}
		return imgProperty.getProperty("dateFormat");
	}
	

	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getShiftIdForDept(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		StringBuffer queryBuf		=   null;
		try {
			session.beginTransaction();
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("HrEmpRoasterHeaderTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.employeeProfDetailsTbl.masterHrTitleTbl.titleDesc,c.employeeProfDetailsTbl.firstName,c.employeeProfDetailsTbl.middleName,c.employeeProfDetailsTbl.lastName,c.masterShiftTimingTbl.shiftName from "+tableName+" c");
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
			queryBuf.append(" and c.fromDate >= '"+sdf1.format(resultdate)+"'");
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("HrEmpRoasterHeaderTbl")){
				queryBuf.append(" group by c."+id+",c.employeeProfDetailsTbl.masterHrTitleTbl.titleDesc,c.employeeProfDetailsTbl.firstName,c.employeeProfDetailsTbl.middleName,c.employeeProfDetailsTbl.lastName,c.masterShiftTimingTbl.shiftName");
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
	/**
     * @param getting id and desc using HashTable mail method .
     * @return List.
     */
	public Hashtable getEmployeesList(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
		boolean firstClause 		= 	true;
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		StringBuffer queryBuf		=   null;
		try {
			session.beginTransaction();
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("HrEmpRoasterHeaderTbl")){
				 queryBuf  	= 	new StringBuffer("select c."+id+",c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName from "+tableName+" c");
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
			queryBuf.append(" and c.fromDate >= '"+sdf1.format(resultdate)+"'");
			if(desc.equalsIgnoreCase("firstName") && tableName.equalsIgnoreCase("EmployeeProfDetailsTbl")){
				queryBuf.append(" group by c."+id+",c.masterHrTitleTbl.titleDesc,c.firstName,c.middleName,c.lastName");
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
					listOfIds.add(String.valueOf(bean[0]));
					ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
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
	public Hashtable getMasterHrCompanyTbl(String id,String desc,String tableName,String column_name,Integer criteria,String column_name1,long criteria1 ){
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
		
	public Hashtable getReportMangerNames(){
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select e.employeeId,concat(e.firstName,concat(' ',e.lastName)) from EmployeeProfDetailsTbl e where rm = 1 order by e.firstName asc");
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
}
