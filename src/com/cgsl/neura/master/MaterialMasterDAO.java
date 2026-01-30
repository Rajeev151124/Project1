package com.cgsl.neura.master;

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
public class MaterialMasterDAO {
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
			String qry 	 		= 	"select m.noOfFilms from MasterMaterialServiceRadiologyTbl m where m.masterMaterialServiceHeaderTbl.materialServiceId="+matId+" and m.masterFilmTypeTbl.filmTypeId="+ftypeId+" and m.masterFilmSizeTbl.filmSizeId="+fsizeId+"";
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
	public ArrayList<MasterMaterialServiceHeaderTbl> checkAvailableMaterial(MasterMaterialServiceHeaderTbl bean) {
		
		ArrayList<MasterMaterialServiceHeaderTbl> list 	= 	new ArrayList<MasterMaterialServiceHeaderTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			String matDesc 		= 	bean.getMaterialServiceDesc().toUpperCase();
			String qry			=	"from MasterMaterialServiceHeaderTbl where UPPER(materialServiceDesc)='"+matDesc+"'";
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
	 * Saving Material Header
	 * @param bean
	 * @return
	 */
	public int saveMaterialHeader(MasterMaterialServiceHeaderTbl bean) {
		
		boolean flag 		 	= 	false;
		int materialId			=	0;
		ArrayList list 		 	= 	new ArrayList();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			session.save(bean);		
			flag 			 	= 	true;
			if(flag 		 == 	true) {
				String qry 	 	= 	"select max(materialServiceId) from MasterMaterialServiceHeaderTbl";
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
			String qry 			= 	"from MasterMaterialGeneralTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			String qry 			= 	"from MasterMaterialMrpTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			list				=	(ArrayList<Object>)session.createQuery("select s.masterStoreTbl.storeId from MasterMaterialStoreTbl s where s.masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'").list();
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
			String qry 			= 	"from ConversionFactorTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			String qry 			= 	"from MasterMaterialServiceRadiologyTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			String qry 			= 	"from MasterTestTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			String qry 			= 	"from MasterTestgroupTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			list				=	(ArrayList<Object>)session.createQuery("select r.masterFilmTypeTbl.filmTypeId from MasterMaterialServiceRadiologyTbl r where r.masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"' group by r.masterFilmTypeTbl.filmTypeId").list();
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
			String qry 			= 	"from MasterMaterialPharmacyTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			list				=	(ArrayList<Object>)session.createQuery("select m.masterMoleculeTbl.moleculeId from MasterMaterialPharmacyMoleculeTbl m where m.masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'").list();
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
	public ArrayList<MasterMaterialServiceHeaderTbl> checkAvailableMaterialForUpdate(MasterMaterialServiceHeaderTbl bean) {
		
		ArrayList<MasterMaterialServiceHeaderTbl> list 	= 	new ArrayList<MasterMaterialServiceHeaderTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String matDesc 		= 	bean.getMaterialServiceDesc().toUpperCase();
			String qry			=	"from MasterMaterialServiceHeaderTbl where UPPER(materialServiceDesc)='"+matDesc+"' and materialServiceId !="+bean.getMaterialServiceId()+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterMaterialServiceHeaderTbl>) objqry.list();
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
	 * Deleting Values from tables using Material Id
	 * @param tbl
	 * @param materialId
	 * @return
	 */
	public boolean deleteValues(String tbl,int materialId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"delete from "+tbl+" where masterMaterialServiceHeaderTbl.materialServiceId="+materialId+"";;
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
			String qry			=	"select testgroupId from MasterTestgroupTbl where masterMaterialServiceHeaderTbl.materialServiceId="+materialId+"";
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
			String qry 			= 	"from MasterMaterialStoreTbl where masterMaterialServiceHeaderTbl.materialServiceId='"+materialId+"'";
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
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.materialServiceSpId,e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpDesc,(select g.materialGroupSpDesc from MasterMaterialGroupSpTbl g where g.materialGroupSpId=e.masterMaterialGroupSpTbl.materialGroupSpId),e.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl e where e.deleteFlag='0' ");
			firstClause					=	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.materialServiceSpId) like '%"+searchString+"%') or (UPPER(e.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(materialServiceSpId) from MsMatServiceHeaderSpTbl e where e.deleteFlag='0'  ");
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
		
		List<Object[]> screeningList = null ;
		List screeningListFinal 	=	new ArrayList(); 	
		List screeningListSize 		= 	null;
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		
		
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId),b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc,b.generatedBy,b.generatedTime,b.updatedBy,b.updatedDatetime from MasterTestPanelTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where  ((UPPER(b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc) like '%"+searchString+"%')) ");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTblByMaterialServicePanel.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.generatedBy "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by b.generatedTime "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by b.updatedBy "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by b.updatedDatetime "+sortDirection+"");
					break;	
			}
			/*String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();*/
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
						}
					
						if(obj[1]!=null){
							hdr.setMaterialDesc(obj[1].toString());
						}
						cssd.setMsMatServiceHeaderSpTblByMaterialServicePanel(hdr);
						if(obj[2]!=null){
							cssd.setGeneratedBy(obj[2].toString());
						}
						if(obj[3]!=null){
							cssd.setGeneratedTime((Date)obj[3]);
						}
						if(obj[4]!=null){
							cssd.setUpdatedBy(obj[4].toString());
						}
						if(obj[5]!=null){
							cssd.setUpdatedDatetime((Date)obj[5]);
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
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(b.masterTestgroupTbl.testgroupId),b.masterTestgroupTbl.testGroupDesc,b.generatedBy,b.generatedTime,b.updatedBy,b.updatedDateTime from MasterTestgroupTestTbl b ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where UPPER(b.masterTestgroupTbl.testGroupDesc) like '%"+searchString+"%' ");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.masterTestgroupTbl.testgroupId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.masterTestgroupTbl.testGroupDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.generatedBy"+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by b.generatedTime"+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.updatedBy"+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by b.updatedDateTime"+sortDirection+"");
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
			Integer id=bean.getMasterTestgroupTbl().getTestgroupId();
			ArrayList list		=	new ArrayList();			
			session.beginTransaction();	
			list 		 		=	(ArrayList)session.createQuery("from MasterTestgroupTestTbl b  where b.masterTestgroupTbl.testgroupId='"+id+"'").list();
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
	

}