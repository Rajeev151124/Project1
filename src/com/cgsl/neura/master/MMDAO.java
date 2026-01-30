package com.cgsl.neura.master;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ConversionFactorTbl;
import com.cgsl.neura.bean.MasterCssdsetTbl;
import com.cgsl.neura.bean.MasterMaterialGeneralTbl;
import com.cgsl.neura.bean.MasterMaterialMrpTbl;
import com.cgsl.neura.bean.MasterMaterialPharmacyTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MasterTestPanelTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

/**
 * @author phanikumar.p
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class MMDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialMasterDAO.class);
	Utility   util      = 	Utility.getInstance();

	/**
	 * To save Test groups
	 * @param bean
	 * @return
	 */
	public int saveTestGroup(MasterTestgroupTbl bean) {
		
		boolean flag 		 	= 	false;
		int testGroupId		 	=	0;
		ArrayList list 			= 	new ArrayList();
		Session session	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			session.save(bean);		
			flag 			 	= 	true;
			if(flag == true) {
				String qry 	 	= 	"select max(testgroupId) from MasterTestgroupTbl";
				Query objqry 	= 	session.createQuery(qry);
				list 		 	=	(ArrayList) objqry.list();
				testGroupId  	= 	Integer.parseInt(list.get(0).toString());				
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

		return testGroupId;
	}
	
	/**
	 * to get FilmSizes from Material Id
	 * @param matId
	 * @param ftypeId
	 * @param fsizeId
	 * @return
	 */
	public String FilmSizesFromMaterialId(int matId,int ftypeId,int fsizeId) {
		
		String noFims 			= 	"";
		ArrayList list 			= 	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String qry 	 		= 	"select m.noOfFilms from MasterMaterialServiceRadiologyTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId="+matId+" and m.masterFilmTypeTbl.filmTypeId="+ftypeId+" and m.masterFilmSizeTbl.filmSizeId="+fsizeId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 		 		=	(ArrayList) objqry.list();
			if(list.size() > 0) {
				noFims  		= 	list.get(0).toString();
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
		return noFims;
	}
	
	/**
	 * getting FilmSize Description From Id
	 * @param filmTypeId
	 * @return
	 */
	public ArrayList FilmSizeDescFromFilmType(int filmTypeId){
		ArrayList filmSizeList 	= 	new ArrayList();
		ArrayList list 			= 	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry 	 		= 	"select m.filmSizeId,m.filmSizeDesc,m.masterFilmTypeTbl.filmTypeId,m.masterFilmTypeTbl.filmTypeDesc from MasterFilmSizeTbl m where m.masterFilmTypeTbl.filmTypeId="+filmTypeId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList) objqry.list();
			Iterator itr		= 	list.iterator();
			while(itr.hasNext()) {
				Object[] obj	=	(Object[])itr.next();
				filmSizeList.add(Integer.parseInt(obj[0].toString()));
				filmSizeList.add(obj[1].toString());
				filmSizeList.add(Integer.parseInt(obj[2].toString()));
				filmSizeList.add(obj[3].toString());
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
		return filmSizeList;
	}
	
	/**
	 * Checking whether Material Exist Or not
	 * @param bean
	 * @return
	 */
	public ArrayList<MsMatServiceHeaderSpTbl> checkAvailableMaterial(MsMatServiceHeaderSpTbl bean) {
		
		ArrayList<MsMatServiceHeaderSpTbl> list 	= 	new ArrayList<MsMatServiceHeaderSpTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String matDesc 		= 	bean.getMaterialDesc().toUpperCase();
			String qry			=	"from MsMatServiceHeaderSpTbl where UPPER(materialDesc)='"+matDesc+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsMatServiceHeaderSpTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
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
	
	/**
	 * Saving Material Header
	 * @param bean
	 * @return
	 */
	public int saveMaterialHeader(MsMatServiceHeaderSpTbl bean) {
		
		boolean flag 		 	= 	false;
		int materialId			=	0;
		ArrayList list 		 	= 	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			session.save(bean);		
			flag 			 	= 	true;
			if(flag 		 == 	true) {
				String qry 	 	= 	"select max(materialServiceSpId) from MsMatServiceHeaderSpTbl";
				Query objqry 	= 	session.createQuery(qry);
				list 		 	=	(ArrayList) objqry.list();
				materialId 	 	= 	Integer.parseInt(list.get(0).toString());				
			}
			session.getTransaction().commit();	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		 return materialId;
	}
	
	/**
	 * To Display MaterialMaster based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterMaterialServiceHeaderTbl> displayMaterialMaster(String materialId)	{
		
		ArrayList<MasterMaterialServiceHeaderTbl> list 	=	new ArrayList<MasterMaterialServiceHeaderTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialServiceHeaderTbl where materialServiceId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialServiceHeaderTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return list;	
	}
	
	/**
	 * To Display General Data Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterMaterialGeneralTbl> displayGeneralDetails(String materialId)	{
		
		ArrayList<MasterMaterialGeneralTbl> list 	=	new ArrayList<MasterMaterialGeneralTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialGeneralTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialGeneralTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}

		return list;	
	}
	
	/**
	 * To Display CSSD Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterCssdsetTbl> displayCSSDDetails(String materialId)	{
		
		ArrayList<MasterCssdsetTbl> list 	=	new ArrayList<MasterCssdsetTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterCssdsetTbl where masterMaterialServiceHeaderTblByMaterialServiceId.materialServiceId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCssdsetTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;	
	}
	
	/**
	 * To Display MRP Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterMaterialMrpTbl> displayMRPDetails(String materialId)	{
		
		ArrayList<MasterMaterialMrpTbl> list 	=	new ArrayList<MasterMaterialMrpTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialMrpTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialMrpTbl>) objqry.list();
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
	
	/**
	 * To get Store Id's based on materialId
	 * @param materialId
	 * @return
	 */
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
	
	/**
	 * To get Store Id's based on materialId
	 * @param materialId
	 * @return
	 */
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
	
	/**
	 * To Display Conversion Factor based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<ConversionFactorTbl> displayConversionFactorDetails(String materialId)	{
		
		ArrayList<ConversionFactorTbl> list 	=	new ArrayList<ConversionFactorTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from ConversionFactorTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<ConversionFactorTbl>) objqry.list();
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
	
	/**
	 * To Display Radiology Details based on materialId
	 * @param materialId
	 * @return
	 */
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
	
	/**
	 * To Display Lab Test Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterTestTbl> displayLabTestDetails(String materialId) {
		
		ArrayList<MasterTestTbl> list 	=	new ArrayList<MasterTestTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterTestTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterTestTbl>) objqry.list();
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
	
	/**
	 * To Display Lab Test Group Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterTestgroupTbl> displayLabTestGroupDetails(String materialId) {
		
		ArrayList<MasterTestgroupTbl> list 	=	new ArrayList<MasterTestgroupTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterTestgroupTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterTestgroupTbl>) objqry.list();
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
	
	/**
	 * To Display Film Types based on materialId
	 * @param materialId
	 * @return
	 */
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
					   if(list.get(i) != null)
					   filmTypes=	list.get(i).toString();
				   } else {
					   if(list.get(i) != null)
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
	
	/**
	 * To Display Pharmacy Details based on materialId
	 * @param materialId
	 * @return
	 */
	public ArrayList<MasterMaterialPharmacyTbl> displayPharmacyDetails(String materialId) {
		
		ArrayList<MasterMaterialPharmacyTbl> list 	=	new ArrayList<MasterMaterialPharmacyTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry 			= 	"from MasterMaterialPharmacyTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialPharmacyTbl>) objqry.list();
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
	
	/**
	 * To Display Film Types based on materialId
	 * @param materialId
	 * @return
	 */
	public String displayMoleculeDetails(String materialId) {	
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String molecules 		= 	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select m.masterMoleculeTbl.moleculeId from MasterMaterialPharmacyMoleculeTbl m where m.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"'").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   molecules=	list.get(i).toString();
				   } else {
					   molecules= 	molecules+","+list.get(i).toString();  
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
		return molecules;
	}
	
	/**
	 * To Display Test Group Tests based on testGroupId
	 * @param testGroupId
	 * @return
	 */
	public String displayTestGroupTests(int testGroupId) {	
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String tests 			= 	"";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select m.masterTestTbl.testId from MasterTestgroupTestTbl m where m.masterTestgroupTbl.testgroupId='"+testGroupId+"'").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   tests	=	list.get(i).toString();
				   } else {
					   tests 	= 	tests+","+list.get(i).toString();  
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
		return tests;
	}
	
	/**
	 * Checking Material Exist or not for Update
	 * @param bean
	 * @return
	 */
	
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
	
	/**
	 * Deleting Values from tables using Material Id
	 * @param tbl
	 * @param materialId
	 * @return
	 */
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
	
	/**
	 * Deleting Values from tables using Material Id
	 * @param tbl
	 * @param materialId
	 * @return
	 */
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
	
	/**
	 * Deleting Values from tables using Material Id
	 * @param tbl
	 * @param materialId
	 * @return
	 */
	public boolean deleteCssdValues(String tbl,int materialId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry			=	"delete from "+tbl+" where masterMaterialServiceHeaderTblByMaterialServiceId.materialServiceId="+materialId+"";;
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
	
	/**
	 * to get TestGroupID from Material Id
	 * @param materialId
	 * @return
	 */
	public int getTestGroupId(int materialId) {
		int testGroupId 		= 	0;
		ArrayList list 			= 	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();	
			String qry			=	"select testgroupId from MasterTestgroupTbl where msMatServiceHeaderSpTbl.materialServiceSpId="+materialId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 		 		=	(ArrayList) objqry.list();
			testGroupId  		= 	Integer.parseInt(list.get(0).toString());
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return testGroupId;
	}
	
	/**
	 * deleting test group tests using Material testGroup Id
	 * @param tbl
	 * @param testGroupId
	 * @return
	 */
	public boolean deleteTestGroupTests(String tbl,int testGroupId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"delete from MasterTestgroupTestTbl where masterTestgroupTbl.testgroupId="+testGroupId+"";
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

	/**
	 * To Display Store Details based on materialId
	 * @param materialId
	 * @return
	 */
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
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.deleteFlag from MsMatServiceHeaderSpTbl e  ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%')  or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%'))");
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl e  ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" where ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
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
	
	public ArrayList stockLevelDiscardReportsearch() {
		ArrayList screeningList = 	new ArrayList();
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.deleteFlag from MsMatServiceHeaderSpTbl e  ");
			queryBuf.append(" order by e.materialServiceSpId desc ");
			
			String query			=	queryBuf.toString();
			Query qry = null;
			qry = session.createQuery(query);
			screeningList = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return screeningList;
	}
	
	public EntityWithPageCount searchSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String sfsType,String genericId) {
		
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			// added for Sum of Quantity in list
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId," +
					"e.materialDesc," +
					"e.msMaterialTypeSpTbl.materialTypeSpDesc," +
					"e.masterServiceEntityTbl.serviceEntityDesc," +
					"e.masterLocationTbl.locationDesc," +
					"e.masterMaterialGroupSpTbl.materialGroupSpDesc," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.masterCostCenterTbl.costCenterId," +
					"e.masterProfitCenterTbl.profitCenterId," +
					"e.standaredPrice," +
					"(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=e.materialServiceSpId and i.expDate >= today), " + 
					"e.hsnCode, e.masterHsnGroupTbl.hsnGrpId " +
					" from MsMatServiceHeaderSpTbl e where e.deleteFlag='0' and e.isStockable='1'  ");
			 if(genericId!=null && !genericId.equals("")){
	            	queryBuf.append(" and e.masterMoleculeTbl.moleculeId='"+genericId+"' ");
	            }
			 if(sfsType!=null && !sfsType.equals("") && sfsType.equals("allergy")){
	            	queryBuf.append(" and e.msMaterialTypeSpTbl.materialTypeSpCode='ZPHA' ");
	            }
			firstClause					=	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl e where e.deleteFlag='0' and e.isStockable='1'  ");
			 if(genericId!=null && !genericId.equals("")){
				 queryBuf1.append(" and e.masterMoleculeTbl.moleculeId='"+genericId+"' ");
	            }
			 if(sfsType!=null && !sfsType.equals("") && sfsType.equals("allergy")){
				 queryBuf1.append(" and e.msMaterialTypeSpTbl.materialTypeSpCode='ZPHA' ");
	            }
			firstClause1					=	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
				firstClause1 		= 	false;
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
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.masterCostCenterTbl.costCenterId "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.msProfitCenterSpTbl.profitCenterSpId "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.standaredPrice "+sortDirection+"");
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
	
	public boolean bomCheckAvailable(MasterCssdsetTbl bean) {
		boolean flag   	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			ArrayList list		=	new ArrayList();
			
			session.beginTransaction();	
			list 		 		=	(ArrayList)session.createQuery("from MasterCssdsetTbl b  where b.matServiceHeaderSpTblByPackage.materialServiceSpId='"+bean.getMatServiceHeaderSpTblByPackage().getMaterialServiceSpId()+"'").list();
			if(list!=null && list.size()>0){
				flag			=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public boolean panelCheckAvailable(MasterTestPanelTbl bean) {
		boolean flag   	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			ArrayList list		=	new ArrayList();
			
			session.beginTransaction();	
			list 		 		=	(ArrayList)session.createQuery("from MasterTestPanelTbl b  where b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTblByMaterialServicePanel().getMaterialServiceSpId()+"'").list();
			if(list!=null && list.size()>0){
				flag			=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public EntityWithPageCount searchBOM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList 			= 	null;
		List screeningListSize = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.matServiceHeaderSpTblByPackage.materialServiceSpId,b.matServiceHeaderSpTblByPackage.materialDesc from MasterCssdsetTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ((UPPER(b.matServiceHeaderSpTblByPackage.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.matServiceHeaderSpTblByPackage.materialDesc) like '%"+searchString+"%')) ");
			}
			queryBuf.append(" group by b.matServiceHeaderSpTblByPackage.materialServiceSpId,b.matServiceHeaderSpTblByPackage.materialDesc");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.matServiceHeaderSpTblByPackage.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.matServiceHeaderSpTblByPackage.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPanel(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List screeningList 			= 	null;
		List screeningListFinal 	=	new ArrayList(); 	
		List screeningListSize = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId,b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc from MasterTestPanelTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ((UPPER(b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc) like '%"+searchString+"%')) ");
			}
			queryBuf.append(" group by b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId,b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				MasterTestPanelTbl cssd			=	null;
				MsMatServiceHeaderSpTbl hdr		=	null;
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						cssd		=	new MasterTestPanelTbl();
						hdr			=	new MsMatServiceHeaderSpTbl();
						if(obj[0]!=null){
							hdr.setMaterialServiceSpId(obj[0].toString());
							cssd.setMsMatServiceHeaderSpTblByMaterialServicePanel(hdr);
						}
						if(obj[1]!=null){
							hdr.setMaterialDesc(obj[1].toString());
							cssd.setMsMatServiceHeaderSpTblByMaterialServiceTest(hdr);
						}
						screeningListFinal.add(cssd);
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
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	//For search of Test Group
	public EntityWithPageCount searchTestPanel(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList 			= 	null;
		List screeningListSize = 	null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.masterTestgroupTbl.testgroupId,b.masterTestgroupTbl.testGroupDesc from MasterTestgroupTestTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ((UPPER(b.masterTestgroupTbl.testgroupId) like '%"+searchString+"%') or (UPPER(b.masterTestgroupTbl.testGroupDesc) like '%"+searchString+"%')) ");
			}
			queryBuf.append(" group by b.masterTestgroupTbl.testgroupId,b.masterTestgroupTbl.testGroupDesc");
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.masterTestgroupTbl.testgroupId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.masterTestgroupTbl.testGroupDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public boolean testPanelCheckAvailable(MasterTestgroupTestTbl bean) {
		boolean flag   	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			ArrayList list		=	new ArrayList();			
			session.beginTransaction();	
			list 		 		=	(ArrayList)session.createQuery("from MasterTestgroupTestTbl b  where b.masterTestgroupTbl.testgroupId='"+bean.getMasterTestgroupTbl().getTestgroupId()+"'").list();
			if(list!=null && list.size()>0){
				flag			=	true;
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
	
	//subheading
	public boolean getSubHeadingduplicate(String subHead) {
		boolean flag   	=	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			ArrayList list		=	new ArrayList();
			
			session.beginTransaction();	
			list 		 		=	(ArrayList)session.createQuery("from MasterSubPanelTbl b  where UPPER(b.description)='"+subHead.toUpperCase()+"'").list();
			if(list!=null && list.size()>0){
				flag			=	true;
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
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberMM(int transactionId, int year, int serviceEntity){
		
		String nextNumber=null;
		try{
			nextNumber = getCurrentRunningNumberMM1(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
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
	public boolean updateCurrentRunningNumberMM(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = updateCurrentRunningNumberMM1(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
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
				}else if((Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())) || String.valueOf(nrange[1]).equals("CARD")){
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
	
	/** Anilkumar s
     * @param search the searchMaterialSfsDrugs .
     * @return boolean.
     */
	
	public EntityWithPageCount searchMaterialSfsDrugs(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String sfsType,String storeId,String locId,String genericId) {
		log.info("-----: searchSFS Material Master Method :-----");
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{{
            boolean firstClause = true;
            boolean firstClause2 = true;
            session.beginTransaction();
            //final StringBuffer queryBuf = new StringBuffer("select e.materialServiceSpId,e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,e.masterServiceEntityTbl.serviceEntityDesc,e.masterLocationTbl.locationDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.masterCostCenterTbl.costCenterId,e.masterProfitCenterTbl.profitCenterId,e.standaredPrice,(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=e.materialServiceSpId),e.hsnCode, e.masterHsnGroupTbl.hsnGrpId  from MsMatServiceHeaderSpTbl e where e.deleteFlag='0' and e.isStockable='1' ");
            final StringBuffer queryBuf = new StringBuffer("from MasterMoleculeTbl e");
            if(genericId!=null && !genericId.equals("")){
            	queryBuf.append(" where e.moleculeId='"+genericId+"' ");
            }
           /* if(sfsType!=null && !sfsType.equals("") && sfsType.equals("pharmacy")){
            	queryBuf.append(" and (UPPER(e.materialServiceSpId) like 'PHR%') ");
            }
            if(sfsType!=null && !sfsType.equals("") && sfsType.equals("allergy")){
            	queryBuf.append(" and e.msMaterialTypeSpTbl.materialTypeSpCode='ZPHA' ");
            }*/
            /*firstClause = false;
             */
            if (searchString != null && !searchString.equals("")) {
                queryBuf.append(firstClause ? " where " : " and ");
                queryBuf.append(" ((UPPER(e.moleculeId) like '%" + searchString + "%') or (UPPER(e.moleculeDesc) like '%" + searchString + "%')) )");
                firstClause = false;
            }
            final StringBuffer queryBuf2 = new StringBuffer("select count(e.moleculeId) from MasterMoleculeTbl e");
            /*if(genericId!=null && !genericId.equals("")){
            	queryBuf2.append(" and e.masterMoleculeTbl.moleculeId='"+genericId+"' ");
            }
            if(sfsType!=null && !sfsType.equals("") && sfsType.equals("pharmacy")){
            	queryBuf2.append(" and (UPPER(e.materialServiceSpId) like 'PHR%') ");
            }
            if(sfsType!=null && !sfsType.equals("") && sfsType.equals("allergy")){
            	queryBuf2.append(" and e.msMaterialTypeSpTbl.materialTypeSpCode='ZPHA' ");
            }
            firstClause2 = false;
            */
            if (searchString != null && !searchString.equals("")) {
                queryBuf2.append(firstClause2 ? " where " : " and ");
                queryBuf2.append(" ((UPPER(e.moleculeId) like '%" + searchString + "%') or (UPPER(e.moleculeDesc) like '%" + searchString + "%'))");
                firstClause2 = false;
            }
            switch (sortColumn) {
                case 0: {
                    queryBuf.append(" order by e.moleculeId " + sortDirection + "");
                    break;
                }
                case 1: {
                    queryBuf.append(" order by e.moleculeDesc " + sortDirection + "");
                    break;
                }
                /*case 2: {
                    queryBuf.append(" order by e.msMaterialTypeSpTbl.materialTypeSpDesc " + sortDirection + "");
                    break;
                }
                case 3: {
                    queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc " + sortDirection + "");
                    break;
                }
                case 4: {
                    queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc " + sortDirection + "");
                    break;
                }
                case 5: {
                    queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc " + sortDirection + "");
                    break;
                }
                case 6: {
                    queryBuf.append(" order by e.masterLocationTbl.locationDesc " + sortDirection + "");
                    break;
                }
                case 7: {
                    queryBuf.append(" order by e.masterCostCenterTbl.costCenterId " + sortDirection + "");
                    break;
                }
                case 8: {
                    queryBuf.append(" order by e.msProfitCenterSpTbl.profitCenterSpId " + sortDirection + "");
                    break;
                }
                case 9: {
                    queryBuf.append(" order by e.standaredPrice " + sortDirection + "");
                    break;
                }*/
            }
            final String query1 = queryBuf2.toString();
            final Long sizeOfList = (Long)session.createQuery(query1).uniqueResult();
            if (sizeOfList != null) {
                size = sizeOfList.intValue();
            }
            final String query2 = queryBuf.toString();
            final Query qry = session.createQuery(query2).setMaxResults(pageSize);
            qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
            screeningList = (List<Object[]>)qry.list();
            session.getTransaction().commit();
		}}catch(Exception e){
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