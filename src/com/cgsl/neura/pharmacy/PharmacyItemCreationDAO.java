package com.cgsl.neura.pharmacy;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})

public class PharmacyItemCreationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyItemCreationDAO.class);
	Utility   util      = 	Utility.getInstance();


	public boolean  checkAvailableMM(MsMatServiceHeaderSpTbl bean) {
		boolean checkFlag	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String matDesc 		= 	bean.getMaterialDesc().toUpperCase();
			String qry			=	"select materialDesc from MsMatServiceHeaderSpTbl where UPPER(materialDesc)='"+matDesc+"'";
			Query objqry 		= 	session.createQuery(qry);
			String matDescExt 		=	(String) objqry.uniqueResult();
			if(matDescExt!=null && !matDescExt.equals("")){
				checkFlag	=	false;
			}else{
				checkFlag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			checkFlag	=	false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return checkFlag;	
	}
	
	
	public String getCurrentRunningNumberMM(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = getCurrentRunningNumberMM1(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberMM1(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try{
			SimpleDateFormat date 				= 	new SimpleDateFormat("yy");
			java.util.Date resultdate 			=	new java.util.Date(System.currentTimeMillis());
			String curYear						=	date.format(resultdate);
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
	
	public boolean updateCurrentRunningNumberMM(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = updateCurrentRunningNumberMM1(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	public boolean updateCurrentRunningNumberMM1(int transactionId, int year, int serviceEntity, String currentNumber) {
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
	
	
	
	public boolean deleteValues(String tbl,String materialId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"delete from "+tbl+" where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return flag;
	}
	
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		int size	=	0;
		String materialType="GENERAL ITEMS";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.deleteFlag from MsMatServiceHeaderSpTbl e  where (e.materialServiceSpId like  'PH00%' or e.materialServiceSpId like  'PHR%'  )   ");*/
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc," +   
					"e.masterDepartmentTbl.departmentDesc," +
					"e.deleteFlag from MsMatServiceHeaderSpTbl e where e.msMaterialTypeSpTbl.materialTypeSpId in(1002,1005,1014) and e.msMaterialTypeSpTbl.materialTypeSpDesc!='"+materialType+"' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')  or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%'))");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl e  where (e.materialServiceSpId like  'PH00%' or e.materialServiceSpId like  'PHR%' )");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.msMaterialTypeSpTbl.materialTypeSpDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.deleteFlag "+sortDirection+"");
					break;	
			}
			String query1			=	queryBuf1.toString();
			Long sizeOfList			=	(Long)session.createQuery(query1).uniqueResult();
			if(sizeOfList!=null){
				size	=	sizeOfList.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = null;
			if(pageSize > 0) {
				qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			}else {
				qry = session.createQuery(query);
			}
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	public String displaySubStoreDetails(String materialId) {	
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String stores 			= 	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select s.masterStoreTbl.storeId from MasterMaterialStoreTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   stores	=	list.get(i).toString();
				   } else {
					   stores 	= 	stores+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return stores;
	}
	public ArrayList<MasterMaterialStoreTbl> displayStoreDetails(String materialId) {
		ArrayList<MasterMaterialStoreTbl> list 	=	new ArrayList<MasterMaterialStoreTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialStoreTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialStoreTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	public String displayRoutesDetails(String materialId) {	
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String stores 			= 	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select s.masterRouteTbl.routeCode from MatRouteAssgnTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   stores	=	list.get(i).toString();
				   } else {
					   stores 	= 	stores+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return stores;
	}
	public String displayFilmTypes(String materialId) {	
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String filmTypes 		= 	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select r.masterFilmTypeTbl.filmTypeId from MasterMaterialServiceRadiologyTbl r where r.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' group by r.masterFilmTypeTbl.filmTypeId").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   filmTypes=	list.get(i).toString();
				   } else {
					   filmTypes= 	filmTypes+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return filmTypes;
	}
	
	public ArrayList<MasterMaterialServiceRadiologyTbl> displayRadiologyDetails(String materialId) {
		ArrayList<MasterMaterialServiceRadiologyTbl> list 	=	new ArrayList<MasterMaterialServiceRadiologyTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialServiceRadiologyTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialServiceRadiologyTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return list;	
	}
	
	
	public boolean checkAvailableMaterialForUpdate(MsMatServiceHeaderSpTbl bean) {
		boolean flag = true;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();														
		try {			
			session.beginTransaction();
			Long count			=	(Long)session.createQuery("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl where UPPER(materialDesc)='"+bean.getMaterialDesc().toUpperCase()+"' and materialServiceSpId !='"+bean.getMaterialServiceSpId()+"'").uniqueResult();
			if(count!=null && count>0){
				flag = false;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return flag;	
	}
	
	public boolean deleteGrpTestAssignValues(String tbl,String materialId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"delete from "+tbl+"  e where e.masterTestTbl.testId in (select t.testId from MasterTestTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"')";
			Query objqry 		= 	session.createQuery(qry);
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return flag;
	}
	
	
	//
	public EntityWithPageCount searchMasterItem(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.deleteFlag from MsMatServiceHeaderSpTbl e  where e.masterMaterialGroupSpTbl.materialGroupSpId=237 ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')  or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%'))");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl e  where e.masterMaterialGroupSpTbl.materialGroupSpId=237  ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.msMaterialTypeSpTbl.materialTypeSpDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.deleteFlag "+sortDirection+"");
					break;	
			}
			String query1			=	queryBuf1.toString();
			Long sizeOfList			=	(Long)session.createQuery(query1).uniqueResult();
			if(sizeOfList!=null){
				size	=	sizeOfList.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
	
}
